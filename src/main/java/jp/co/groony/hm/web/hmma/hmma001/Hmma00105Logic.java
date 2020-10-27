/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.IOException;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ServiceDto;
import jp.co.groony.hm.dto.ServiceFuncMapDto;
import jp.co.groony.hm.dto.UserServiceDto;
import jp.co.groony.hm.dto.UserServicePartDto;
import jp.co.groony.hm.dto.UserSrvGroupDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;




/**
 * ユーザ権限設定画面
 * @author ootsubo
 *
 */
public class Hmma00105Logic extends Hmma001Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 契約しているサービスの機能の
	 * 全ての権限を持つ事を示すフラグ
	 */
	private boolean allFuncAuth;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 画面初期値を設定
	 */
	public List<ServiceFuncInfoDto> setHaUserFunc( final String haUserId, final Integer companyCd, final List<ServiceFuncInfoDto> srvFuncInfoList ) {

		List<UserServicePartDto> userSrvPartList =
			this.userServicePartDao.selectByUserIdCompanyCd(haUserId, companyCd);

		int allCnt = 0;
		int selCnt = 0;
		// サービス単位でループ
		for( ServiceFuncInfoDto srvFuncInfoDto : srvFuncInfoList ) {

			// 権限単位でループ
			for( ServiceFuncMapDto srvFuncMapDto : srvFuncInfoDto.getSrvFuncMapItems() ) {

				// 現在登録されている権限リスト
				for( UserServicePartDto userSrvPartDto : userSrvPartList ) {

					// その権限が登録されている場合はチェックボックスを選択状態とする
					if( true == srvFuncMapDto.getServiceCd().equals( userSrvPartDto.getServiceCd() )
							&& true == srvFuncMapDto.getFuncCd().equals( userSrvPartDto.getFuncCd() ) ) {

						srvFuncMapDto.setSelected( true );
						selCnt++;
					}
				}
				allCnt++;
			}
		}

		// 契約しているサービスの全ての権限を保持している場合
		if( allCnt == selCnt ) {
			this.allFuncAuth = true;
		}

		return srvFuncInfoList;
	}

	/**
	 * DB登録処理
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public void doUpdate( final Hmma00105Page page, final HansokuUserDto haUserDto )
	throws SRuntimeException, IOException {

		// 販促ユーザ権限に関する情報登録
		this.updateHaUserAboutFunc( page, haUserDto );
	}

	/**
	 * 販促ユーザ権限に関する情報登録
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	private void updateHaUserAboutFunc( final Hmma00105Page page, final HansokuUserDto haUserDto ) {

		// 登録対象サービスグループリスト
		Hashtable<String, String> htSrvGrp = new Hashtable<String, String>();

		// 登録対象サービスリスト
		Hashtable<String, String> htService = new Hashtable<String, String>();

		// 登録対象権限リスト
		Hashtable<String, String> htFunc = new Hashtable<String, String>();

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

					// 選択されているサービス・サービスグループ・権限を保持
					if( null == htService.get( srvFuncInfoDto.getServiceCd() ) ) {
						htService.put( srvFuncInfoDto.getServiceCd(), srvFuncInfoDto.getServiceCd() );
					}
					if( null == htSrvGrp.get( srvGrpCd ) ) {
						htSrvGrp.put( srvGrpCd, srvGrpCd );
					}
					if( null == htFunc.get( srvFuncMapDto.getFuncCd() ) ) {
						htFunc.put( srvFuncMapDto.getServiceCd() + "," + srvFuncMapDto.getFuncCd(), "" );
					}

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
//
//						if( null == htFunc.get( funcCd ) ) {
//							htFunc.put( srvFuncInfoDto.getServiceCd() + "," + funcCd, "" );
//						}
//					}
				}
			}
		}

		// ユーザ個別サービス削除
		this.deleteUserService( page, haUserDto, htService );

		// ユーザ個別サービスグループ削除
		this.deleteUserSrvGroup( page, haUserDto, htSrvGrp );

		// ユーザ個別サービス権限削除
		this.deleteUserSrvPart( page, haUserDto, htFunc );

		//ユーザ情報の取得
		if (!hmCommonLogic.isReadOnlySite()) { // 参照専用環境では実行しない
			HansokuUserDto userInfoDto = this.hansokuUserDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.haUserIdReg);
			List<UserServicePartDto> uspList;
			//初期表示画面の権限が外された場合は初期表示画面をNULLで更新
			uspList = this.userServicePartDao.selectByServicePage(
				userInfoDto.getHaUserId(), userInfoDto.getCompanyCd(), userInfoDto.getInitServiceCd(), userInfoDto.getInitPartId());
			if (uspList == null || uspList.size() == 0) {
				this.hansokuUserDao.updateNullInitPage(userInfoDto.getCompanyCd(), userInfoDto.getHaUserId());
			}
			//初期表示する顧客VIEWの権限が外された場合は顧客用途をNULLで更新
			uspList = this.userServicePartDao.selectByService(
				userInfoDto.getHaUserId(), userInfoDto.getCompanyCd(), userInfoDto.getInitKokyakuYoutoKbn());
			if (uspList == null || uspList.size() == 0) {
				this.hansokuUserDao.updateNullKokyakuYouto(userInfoDto.getCompanyCd(), userInfoDto.getHaUserId());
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
		( final Hmma00105Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd ) {

			UserServiceDto dto =
				this.userServiceDao.selectById( page.haUserIdReg, haUserDto.getCompanyCd(), serviceCd );
			// 既に登録されている場合は何もしない
			if( null != dto ) {
				return 0;
			}

			// 一番優先度が低い表示順序を取得
			int dispOrder =
				this.userServiceDao.selectMaxDispOrderByCompanyCd( page.haUserIdReg, haUserDto.getCompanyCd(), srvGrpCd );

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
		( final Hmma00105Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd ) {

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
		( final Hmma00105Page page, final HansokuUserDto haUserDto, final String serviceCd, final String funcCd ) {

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
		 * ユーザ個別使用サービステーブル削除
		 * @param page
		 * @param haUserDto
		 * @return
		 */
		private void deleteUserService
		( final Hmma00105Page page, final HansokuUserDto haUserDto, final Hashtable<String, String> htService ) {

			List<UserServiceDto> usrSrvList =
				this.userServiceDao.selectByUserIdCompnayCd( page.haUserIdReg, haUserDto.getCompanyCd() );

			for( UserServiceDto usrSrvDto : usrSrvList ) {

				// 画面で選択されていないサービスを削除
				if( null == htService.get( usrSrvDto.getServiceCd() ) ) {

					this.userServiceDao.delete( usrSrvDto );
				}
			}
		}

		/**
		 * ユーザ個別使用サービスグループテーブル削除
		 * @param page
		 * @param haUserDto
		 * @return
		 */
		private void deleteUserSrvGroup
		( final Hmma00105Page page, final HansokuUserDto haUserDto, final Hashtable<String, String> htSrvGrp ) {

			List<UserSrvGroupDto> usrSrvGrpList =
				this.userSrvGroupDao.selectByHUserId( page.haUserIdReg, haUserDto.getCompanyCd() );

			for( UserSrvGroupDto usrSrvGrpDto : usrSrvGrpList ) {

				// 画面で選択されていないサービスグループを削除
				if( null == htSrvGrp.get( usrSrvGrpDto.getSrvGrpCd() ) ) {

					this.userSrvGroupDao.delete( usrSrvGrpDto );
				}
			}
		}

		/**
		 * ユーザ個別使用サービス権限テーブル削除
		 * @param page
		 * @param haUserDto
		 * @return
		 */
		private void deleteUserSrvPart
		( final Hmma00105Page page, final HansokuUserDto haUserDto, final Hashtable<String, String> htFunc ) {

			List<UserServicePartDto> usrSrvPartList =
				this.userServicePartDao.selectByUserIdCompanyCd( page.haUserIdReg, haUserDto.getCompanyCd() );

			for( UserServicePartDto usrSrvPartDto : usrSrvPartList ) {

				// 画面で選択されていないサービス権限を削除
				if( null == htFunc.get( usrSrvPartDto.getServiceCd() + "," + usrSrvPartDto.getFuncCd() ) ) {

					this.userServicePartDao.delete( usrSrvPartDto );
				}
			}
		}

	/**
	 * 登録情報をユーザ個別使用サービステーブルDTOに設定
	 * @param  ページクラス
	 * @return ユーザ個別使用サービステーブルDTO
	 */
	private UserServiceDto setUserSrvTableDto
	( final Hmma00105Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd, final int dispOrder ) {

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
	( final Hmma00105Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd, final int dispOrder ) {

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
	( final Hmma00105Page page, final HansokuUserDto haUserDto, final String serviceCd, final String funcCd ) {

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

	/**
	 * @return allFuncAuth
	 */
	public boolean isAllFuncAuth() {
		return allFuncAuth;
	}
}
