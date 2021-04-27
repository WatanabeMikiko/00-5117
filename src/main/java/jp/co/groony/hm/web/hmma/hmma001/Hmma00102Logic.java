/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HaUserDeemedOvertimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ServiceDto;
import jp.co.groony.hm.dto.ServiceFuncMapDto;
import jp.co.groony.hm.dto.UserGrpServicePartDto;
import jp.co.groony.hm.dto.UserServiceDto;
import jp.co.groony.hm.dto.UserServicePartDto;
import jp.co.groony.hm.dto.UserSrvGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;




/**
 * ユーザ権限設定画面
 * @author ootsubo
 *
 */
public class Hmma00102Logic extends Hmma001Logic {

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 画面初期値を設定
	 */
	public List<ServiceFuncInfoDto> setHaUserFunc( final Integer haUserGrpCd, final Integer companyCd, final List<ServiceFuncInfoDto> srvFuncInfoList ) {

		List<UserGrpServicePartDto> userGrpServicePartList =
			this.userGrpServicePartDao.selectByGrpCd( haUserGrpCd );

		// サービス単位でループ
		for( ServiceFuncInfoDto srvFuncInfoDto : srvFuncInfoList ) {

			// 権限単位でループ
			for( ServiceFuncMapDto srvFuncMapDto : srvFuncInfoDto.getSrvFuncMapItems() ) {

				// 現在登録されている権限リスト
				for( UserGrpServicePartDto userGrpServicePartDto : userGrpServicePartList ) {

					// その権限が登録されている場合はチェックボックスを選択状態とする
					if( true == srvFuncMapDto.getServiceCd().equals( userGrpServicePartDto.getServiceCd() )
							&& true == srvFuncMapDto.getFuncCd().equals( userGrpServicePartDto.getFuncCd() ) ) {

						srvFuncMapDto.setSelected( true );
					}
				}
			}
		}

		return srvFuncInfoList;
	}

	/**
	 * DB登録処理
	 * @param  ページクラス
	 * @return 登録件数
	 * @throws ParseException
	 */
	public int doInsert( final Hmma00102Page page )
	throws SRuntimeException, IOException, ParseException {

		// 販促ユーザテーブル登録
		int cnt = 0;
		cnt = this.insertHaUser( page, page.getHansokuUserDto() );

		if (page.isDisplayBreakTimeFlg) {
	        //Insert HauserDeemedOverTime Dto
			if(page.deemedOverTimeHours != null || page.deemedOverTimeMinutes != null) {
				validateHauserDeemed(page.yearOfApplication,page.monthOfApplication,page.deemedOverTimeHours,page.deemedOverTimeMinutes);
				HaUserDeemedOvertimeDto haUserDeemedOvertimeDto = this.setHaUserDeemedOvertime(page);
				cnt = this.haUserDeemedOvertimeDao.insert(haUserDeemedOvertimeDto);
			}
		}

		if( null != page.haUserGrpCd ) {
			page.funcItems =
				this.setHaUserFunc( Integer.valueOf( page.haUserGrpCd ), page.getHansokuUserDto().getCompanyCd(), page.funcItems );
		}

		// 販促ユーザ権限に関する情報登録
		this.insertHaUserAboutFunc( page, page.getHansokuUserDto() );

		// 添付画像があれば、ユーザ画像テンポラリフォルダからユーザ画像フォルダにコピーする
		if( true == page.haUserTempImageFlg)  {
			this.copyHaUserImage( page.getHansokuUserDto(), page.haUserIdReg, page.haUserDataDir );
		}

		return cnt;
	}

	/**
	 * 販促ユーザテーブル登録
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	private int insertHaUser( final Hmma00102Page page, final HansokuUserDto haUserDto ) {

		// テーブルDTOに登録情報を設定
		HansokuUserDto hansokuUserDto =
			this.setHaUserTableDto( page, haUserDto );

		// 2018/10/4 追加(start)
		// c_param_mast、またはparam_mastに指定あれば設定
		// 設定パラメータ
		// hmma.reservation.capacity.default
		// hmma.reservation.capacity.web.default

		String reservationCapacityDefault = this.hmCommonLogic.getStrParam(haUserDto.getCompanyCd(), haUserDto.getHaUserId(), HmConst.HMMA_RESERVATION_CAPACITY_DEFAULT);
		if(reservationCapacityDefault != null && !reservationCapacityDefault.equals("")){
			// 対応可能人数パラメータが存在する場合
			// ※ここで設定しない場合は従来通りなので、何も設定しない
			hansokuUserDto.setReservationCapacity(Integer.parseInt(reservationCapacityDefault));
		}

		String reservationCapacityWebDefault = this.hmCommonLogic.getStrParam(haUserDto.getCompanyCd(), haUserDto.getHaUserId(), HmConst.HMMA_RESERVATION_CAPACITY_WEB_DEFAULT);
		if(reservationCapacityWebDefault != null && !reservationCapacityWebDefault.equals("")
				&& !reservationCapacityWebDefault.equals(HmConst.RESERVATION_CAPACITY_WEB_NONE)){
			// LiveMemvers予約対応可能人数パラメータが存在する場合
			// ※ここで設定しない場合は従来通りなので、何も設定しない
			// なお、LiveMemvers予約対応可能人数設定が「none」指定の場合も設定しない(2018/10/16 条件追加)
			hansokuUserDto.setReservationCapacityWeb(Integer.parseInt(reservationCapacityWebDefault));
		}
		// 2018/10/4 追加(end)

		int cnt = 0;
		HansokuUserDto dto =
			this.hansokuUserDao.selectById( hansokuUserDto.getCompanyCd(), hansokuUserDto.getHaUserId() );
		if( null != dto ) {
			throw new SRuntimeException( "Wapp1015" );
		}

		//WEB予約優先順位設定
		hansokuUserDto.setReservationWebPriority(this.hansokuUserDao.selectMaxReservationWebPriorityByCompanyCd(haUserDto.getCompanyCd()) + 1);

		// 登録
		if(dto == null)
		{
			cnt = this.hansokuUserDao.insert( hansokuUserDto );
		}


		return cnt;
	}

	/**
	 * 画面情報を販促ユーザテーブルDTOに設定
	 * @param  ページクラス
	 * @return 販促ユーザテーブルDTO
	 */
	private HansokuUserDto setHaUserTableDto( final Hmma00102Page page, final HansokuUserDto haUserDto ) {

		HansokuUserDto hansokuUserDto = new HansokuUserDto();

		hansokuUserDto.setCompanyCd( haUserDto.getCompanyCd() );
		hansokuUserDto.setHaUserId( page.haUserIdReg );
		hansokuUserDto.setHaUserName( page.haUserName );
		hansokuUserDto.setHaUserFurigana(page.haUserFurigana);
		hansokuUserDto.setHaPass( page.haPassReg );
		hansokuUserDto.setHaUserMail( page.haUserMail );
		hansokuUserDto.setHaUserImage( page.haUserTempImage );
		hansokuUserDto.setHaUserBikou( page.haUserBikou );
		hansokuUserDto.setHaUserSex( page.haUserSex );
		hansokuUserDto.setRoleKbn( page.roleKbn );
		hansokuUserDto.setTenpoGroupNo( page.tenpoGroupNo );					//店舗グループNO
		hansokuUserDto.setRinxFeedTenpoGroupNo( page.rinxFeedTenpoGroupNo );	//RINXフィード投稿閲覧範囲（店舗グループNO）
		hansokuUserDto.setExecutiveFlg( page.executiveFlg );	//幹部フラグ
		hansokuUserDto.setGentleDispFlg( page.gentleDispFlg );	//Gentle表示フラグ
//		2008/12/30 ikemoto ログインで初期画面が設定されていない場合の遷移を入れたので変更
		hansokuUserDto.setInitServiceCd( null );
		//hansokuUserDto.setInitPartId( HMMA01700_VIEWID );
		hansokuUserDto.setInitPartId( null );
		hansokuUserDto.setInitKokyakuYoutoKbn( null );
		hansokuUserDto.setRegUser( haUserDto.getHaUserId() );
		hansokuUserDto.setRegDate( GrDate.getSysTimestamp() );
		hansokuUserDto.setUpdUser( haUserDto.getHaUserId() );
		hansokuUserDto.setTimestamp( GrDate.getSysTimestamp() );
		hansokuUserDto.setHaPassUpdDate(GrDate.getSysTimestamp());
		hansokuUserDto.setHaUserGrpCd( null == page.haUserGrpCd ? null : Integer.valueOf( page.haUserGrpCd ) );
		hansokuUserDto.setHaUserDataDir( page.haUserDataDir == null ? GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr() : page.haUserDataDir );
		hansokuUserDto.setHaTodoTakeOverKbn( HmConst.TI_TAKE_OVER_KBN_AUTO );
		hansokuUserDto.setHaUserProfile( page.haUserProfile );

		hansokuUserDto.setHaUserNameShort( page.haUserNameShort );

		hansokuUserDto.setTantouNonPriorityFlag( page.tantouNonPriorityFlag );

		return hansokuUserDto;
	}

	//Set HaUserDeemedOverTime Dto
	private HaUserDeemedOvertimeDto setHaUserDeemedOvertime(final Hmma00102Page page) {

		HaUserDeemedOvertimeDto haUserDeemedOvertimeDto = new HaUserDeemedOvertimeDto();
		haUserDeemedOvertimeDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		haUserDeemedOvertimeDto.setHaUserId(page.haUserIdReg);
		haUserDeemedOvertimeDto.setDeemedOvertimeHours(page.deemedOverTimeHours);
		haUserDeemedOvertimeDto.setDeemedOvertimeMinutes(page.deemedOverTimeMinutes);
		haUserDeemedOvertimeDto.setMonthOfApplication(page.monthOfApplication);
		haUserDeemedOvertimeDto.setYearOfApplication(page.yearOfApplication);
		haUserDeemedOvertimeDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		haUserDeemedOvertimeDto.setRegDate(GrDate.getSysTimestamp());
		haUserDeemedOvertimeDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		haUserDeemedOvertimeDto.setTimestamp(GrDate.getSysTimestamp());
		return haUserDeemedOvertimeDto;
	}

	/**
	 * 販促ユーザ権限に関する情報登録
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	private void insertHaUserAboutFunc( final Hmma00102Page page, final HansokuUserDto haUserDto ) {

		//POSポータル-閲覧が選択されていた場合最初に追加（メニューの先頭にするため）
		// サービス単位でループ
		for( ServiceFuncInfoDto srvFuncInfoDto : page.funcItems ) {
			//サービスがPOSポータルの場合
			if(srvFuncInfoDto.getServiceCd().equals(HmConst.SERVICE_CD_POS_PORTAL)){
				// 権限単位でループ
				for( ServiceFuncMapDto srvFuncMapDto : srvFuncInfoDto.getSrvFuncMapItems() ) {
					//サービス権限がPOSポータル-閲覧の場合
					if(srvFuncMapDto.isSelected() && srvFuncMapDto.getFuncCd().equals(HmConst.FUNC_CD_POS_PORTAL_READ)){
						// サービスグループ取得
						ServiceDto serviceDto =
							this.serviceDao.selectById( srvFuncInfoDto.getServiceCd() );
						if( null == serviceDto ) {
							continue;
						}
						String srvGrpCd = serviceDto.getSrvGrpCd();
						// ユーザ個別サービス登録
						this.insertUserService( page, haUserDto, srvFuncInfoDto.getServiceCd(), srvGrpCd );
						// ユーザ個別サービスグループ登録
						this.insertUserSrvGroup( page, haUserDto, srvFuncInfoDto.getServiceCd(), srvGrpCd );
						// ユーザ個別サービス権限登録
						this.insertUserSrvPart( page, haUserDto, srvFuncInfoDto.getServiceCd(), srvFuncMapDto.getFuncCd() );
						//2重登録させないため削除する
						srvFuncInfoDto.getSrvFuncMapItems().remove(srvFuncInfoDto);

						//初期表示画面をPOSポータルにする
						HansokuUserDto huDto = this.hansokuUserDao.selectById(haUserDto.getCompanyCd(),page.haUserIdReg);
						huDto.setInitServiceCd(HmConst.SERVICE_CD_POS_PORTAL);
						huDto.setInitPartId(HmConst.INIT_PART_POS_PORTAL);
						this.hansokuUserDao.update(huDto);
					}
				}
			}
		}

		// サービス単位でループ
		for( ServiceFuncInfoDto srvFuncInfoDto : page.funcItems ) {

			// 権限単位でループ
			for( ServiceFuncMapDto srvFuncMapDto : srvFuncInfoDto.getSrvFuncMapItems() ) {

				// チェックされている権限を登録する
				if( true == srvFuncMapDto.isSelected() ) {

					// サービスグループ取得
					ServiceDto serviceDto =
						this.serviceDao.selectById( srvFuncInfoDto.getServiceCd() );
					if( null == serviceDto ) {
						continue;
					}
					String srvGrpCd = serviceDto.getSrvGrpCd();

					// ユーザ個別サービス登録
					this.insertUserService( page, haUserDto, srvFuncInfoDto.getServiceCd(), srvGrpCd );

					// ユーザ個別サービスグループ登録
					this.insertUserSrvGroup( page, haUserDto, srvFuncInfoDto.getServiceCd(), srvGrpCd );

					// ユーザ個別サービス権限登録
					this.insertUserSrvPart( page, haUserDto, srvFuncInfoDto.getServiceCd(), srvFuncMapDto.getFuncCd() );

					// 09/03/04 ootsubo 画面上で関連する機能にもチェックが入ることになったので、
					// 以下の処理は不要となった。
//					// 関連する機能を自動登録
//					// 　例：顧客管理の『追加・編集・削除』が選択された場合、
//					// 　　　画面で選択されていなくても『閲覧』は行える。
//					String funcCd = null;
//					// 顧客管理-追加・編集・削除の場合
//					if( true == HmConst.SERVICE_CD_KOKYAKU.equals( srvFuncInfoDto.getServiceCd() )
//							&& true == HmConst.FUNC_CD_KOKYAKU_EDIT.equals( srvFuncMapDto.getFuncCd() ) ) {
//
//						funcCd = HmConst.FUNC_CD_KOKYAKU_READ;
//
//					// 商品・サービス管理-追加・編集・削除の場合
//					} else if( true == HmConst.SERVICE_CD_SHOUHIN.equals( srvFuncInfoDto.getServiceCd() )
//							&& true == HmConst.FUNC_CD_SHOUHIN_EDIT.equals( srvFuncMapDto.getFuncCd() ) ) {
//
//						funcCd = HmConst.FUNC_CD_SHOUHIN_READ;
//
//					// 取引先管理-追加・編集・削除の場合
//					} else if( true == HmConst.SERVICE_CD_TORIHIKISAKI.equals( srvFuncInfoDto.getServiceCd() )
//							&& true == HmConst.FUNC_CD_TORIHIKISAKI_EDIT.equals( srvFuncMapDto.getFuncCd() ) ) {
//
//						funcCd = HmConst.FUNC_CD_TORIHIKISAKI_READ;
//
//					// 売上管理-追加・編集・削除の場合
//					} else if( true == HmConst.SERVICE_CD_URIAGE.equals( srvFuncInfoDto.getServiceCd() )
//							&& true == HmConst.FUNC_CD_URIAGE_INPUT.equals( srvFuncMapDto.getFuncCd() ) ) {
//
//						funcCd = HmConst.FUNC_CD_URIAGE_READ;
//
//					// ジョイントメール-メールグループの追加・編集・削除の場合
//					} else if( true == HmConst.SERVICE_CD_PRO.equals( srvFuncInfoDto.getServiceCd() )
//							&& true == HmConst.FUNC_CD_PRO_GRPEDIT.equals( srvFuncMapDto.getFuncCd() ) ) {
//
//						funcCd = HmConst.FUNC_CD_PRO_USE;
//					}
//
//					if( null != funcCd ) {
//						// ユーザ個別サービス権限登録
//						this.insertUserSrvPart( page, haUserDto, srvFuncInfoDto.getServiceCd(), funcCd );
//					}
				}
			}
		}
	}

	/**
	 * ユーザ個別使用サービステーブル登録
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	private int insertUserService
	( final Hmma00102Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd ) {

		UserServiceDto dto =
			this.userServiceDao.selectById( page.haUserIdReg, haUserDto.getCompanyCd(), serviceCd );
		// 既に登録されている場合は何もしない
		if( null != dto ) {
			return 0;
		}

		// 一番優先度が低い表示順序を取得
		int dispOrder =
			this.userServiceDao.selectMaxDispOrderByCompanyCd( page.haUserIdReg, haUserDto.getCompanyCd(), srvGrpCd);

		UserServiceDto userSrvDto =
			this.setUserSrvTableDto( page, haUserDto, serviceCd, srvGrpCd, dispOrder );

		int cnt = this.userServiceDao.insert( userSrvDto );

		return cnt;
	}

	/**
	 * ユーザ個別使用サービスグループテーブル登録
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	private int insertUserSrvGroup
	( final Hmma00102Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd ) {

		UserSrvGroupDto dto =
			this.userSrvGroupDao.selectById( page.haUserIdReg, haUserDto.getCompanyCd(), srvGrpCd );
		// 既に登録されている場合は何もしない
		if( null != dto ) {
			return 0;
		}

		// 一番優先度が低い表示順序を取得
		int dispOrder =
			this.userSrvGroupDao.selectMaxDispOrderByCompanyCd( page.haUserIdReg, haUserDto.getCompanyCd() );

		UserSrvGroupDto userSrvGroupDto =
			this.setUserSrvGrpTableDto( page, haUserDto, serviceCd, srvGrpCd, dispOrder );

		int cnt = this.userSrvGroupDao.insert( userSrvGroupDto );

		return cnt;
	}

	/**
	 * ユーザ個別使用サービス権限テーブル登録
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	private int insertUserSrvPart
	( final Hmma00102Page page, final HansokuUserDto haUserDto, final String serviceCd, final String funcCd ) {

		UserServicePartDto dto =
			this.userServicePartDao.selectById( page.haUserIdReg, haUserDto.getCompanyCd(), serviceCd, funcCd );
		// 既に登録されている場合は何もしない
		if( null != dto ) {
			return 0;
		}

		// テーブルDTOに登録情報を設定
		UserServicePartDto userSrvPartDto =
			this.setUserSrvPartTableDto(
					page,
					haUserDto,
					serviceCd,
					funcCd );
		// 登録
		int cnt = this.userServicePartDao.insert( userSrvPartDto );

		return cnt;
	}

	/**
	 * 登録情報をユーザ個別使用サービステーブルDTOに設定
	 * @param  ページクラス
	 * @return ユーザ個別使用サービステーブルDTO
	 */
	private UserServiceDto setUserSrvTableDto
	( final Hmma00102Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd, final int dispOrder ) {

		UserServiceDto userSrvDto = new UserServiceDto();

		userSrvDto.setHaUserId( page.haUserIdReg );
		userSrvDto.setCompanyCd( haUserDto.getCompanyCd() );
		userSrvDto.setServiceCd( serviceCd );
		userSrvDto.setSrvGrpCd( srvGrpCd );
		userSrvDto.setActive( true );
		userSrvDto.setUsDispOrder( dispOrder + 1 );
		userSrvDto.setRegUser( haUserDto.getHaUserId() );
		userSrvDto.setRegDate( GrDate.getSysTimestamp() );
		userSrvDto.setUpdUser( haUserDto.getHaUserId() );
		userSrvDto.setTimestamp( GrDate.getSysTimestamp() );

		return userSrvDto;
	}

	/**
	 * 登録情報をユーザ個別使用サービスグループテーブルDTOに設定
	 * @param  ページクラス
	 * @return ユーザ個別使用サービスグループテーブルDTO
	 */
	private UserSrvGroupDto setUserSrvGrpTableDto
	( final Hmma00102Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd, final int dispOrder ) {

		UserSrvGroupDto userSrvGroupDto = new UserSrvGroupDto();

		userSrvGroupDto.setHaUserId( page.haUserIdReg );
		userSrvGroupDto.setCompanyCd( haUserDto.getCompanyCd() );
		userSrvGroupDto.setSrvGrpCd( srvGrpCd );
		userSrvGroupDto.setDispOrder( dispOrder + 1 );
		userSrvGroupDto.setRegUser( haUserDto.getHaUserId() );
		userSrvGroupDto.setRegDate( GrDate.getSysTimestamp() );
		userSrvGroupDto.setUpdUser( haUserDto.getHaUserId() );
		userSrvGroupDto.setTimestamp( GrDate.getSysTimestamp() );

		return userSrvGroupDto;
	}

	/**
	 * 登録情報をユーザ個別使用サービス権限テーブルDTOに設定
	 * @param  ページクラス
	 * @return ユーザ個別使用サービス権限テーブルDTO
	 */
	private UserServicePartDto setUserSrvPartTableDto
	( final Hmma00102Page page, final HansokuUserDto haUserDto, final String serviceCd, final String funcCd ) {

		UserServicePartDto userSrvPartDto = new UserServicePartDto();

		userSrvPartDto.setHaUserId( page.haUserIdReg );
		userSrvPartDto.setCompanyCd( haUserDto.getCompanyCd() );
		userSrvPartDto.setServiceCd( serviceCd );
		userSrvPartDto.setFuncCd( funcCd );
		userSrvPartDto.setRegUser( haUserDto.getHaUserId() );
		userSrvPartDto.setRegDate( GrDate.getSysTimestamp() );
		userSrvPartDto.setUpdUser( haUserDto.getHaUserId() );
		userSrvPartDto.setTimestamp( GrDate.getSysTimestamp() );

		return userSrvPartDto;
	}
}
