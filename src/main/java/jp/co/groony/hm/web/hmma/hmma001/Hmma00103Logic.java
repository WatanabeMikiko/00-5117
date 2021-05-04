/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.Hashtable;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.DeviceInfoDao;
import jp.co.groony.hm.dao.HaUserHolidayTimeDao;
import jp.co.groony.hm.dao.HaUserNotGoodsDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.ReceiptMailDataDao;
import jp.co.groony.hm.dao.SendMailDataDao;
import jp.co.groony.hm.dto.HaUserDeemedOvertimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ServiceDto;
import jp.co.groony.hm.dto.ServiceFuncMapDto;
import jp.co.groony.hm.dto.UserGrpServicePartDto;
import jp.co.groony.hm.dto.UserServiceDto;
import jp.co.groony.hm.dto.UserServicePartDto;
import jp.co.groony.hm.dto.UserSrvGroupDto;
import jp.co.groony.util.GrDate;

/**
 * ユーザ情報編集
 * @author ootsubo
 *
 */
public class Hmma00103Logic extends Hmma001Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 送信メールデータテーブルDAO
	 */
	public SendMailDataDao sendMailDataDao;

	/**
	 * 受信メールデータテーブルDAO
	 */
	public ReceiptMailDataDao receiptMailDataDao;

	/**
	 * メール送信処理クラス
	 */
	public HmMailSender hmMailSender;

	/**
	 * 宛先格納DAOクラス
	 */
	public MailProAppDao mailProAppDao;

	/**
	 * スタッフ対応不可能商品Dao
	 */
	public HaUserNotGoodsDao haUserNotGoodsDao;

	/**
	 * 店員休日時間DAO
	 */
	public HaUserHolidayTimeDao haUserHolidayTimeDao;

	/**
	 * デバイス情報DAO
	 */
	public DeviceInfoDao deviceInfoDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * ユーザ情報更新
	 */
	public int doUpdate( final Hmma00103Page page, final HansokuUserDto loginHaUserDto ) throws IOException {

		// 販促ユーザテーブル更新
		int cnt = this.updateHaUser( page, loginHaUserDto );

		// ユーザIDが変更された場合
		if( false == page.haUserIdReg.equals( page.haUserIdOld ) ) {
			// ユーザ個別使用サービスに関する情報更新
			this.updateHaUserService( page );

			// メールデータに関する情報更新
			this.updateMailData( page );

			// 以下コメント部分のサービスは廃案となった 09/03/11 ootsubo
			// 売上テーブル更新
//			this.updateUriage( page );

			// パラメータマスタ更新
			this.updateUParamMast( page );

			// 顧客テーブルの担当者コード修正
			this.updateKokyaku( page );
		}

		// 画像に関する処理
		this.setHaUserImage( page, loginHaUserDto );

		// グループに属する場合は権限設定を更新
		if( null != page.haUserGrpCd ) {
			// 権限を設定するサービスリスト取得
			List<ServiceFuncInfoDto> funcItems =
				this.getSrvFuncList( loginHaUserDto.getCompanyCd() );
			funcItems =
				this.setHaUserFunc( Integer.valueOf(page.haUserGrpCd), loginHaUserDto.getCompanyCd(), funcItems );

			this.updateHaUserAboutFunc( page, loginHaUserDto, funcItems );
		}

		//所属店舗グループが変更された場合
		if(!page.tenpoGroupNo.equals(page.tenpoGroupNoOld)){
			//対応不可商品を削除する
			this.haUserNotGoodsDao.deleteByHaUserId(loginHaUserDto.getCompanyCd(), page.haUserIdReg);
		}

		//RINXの場合
		if (page.isCustomizeRinx()) {
			//Gentle表示フラグがfalseの場合
			if(!page.gentleDispFlg){
				//デバイス情報を削除する
				this.deviceInfoDao.deleteByHaUserId(loginHaUserDto.getCompanyCd(), page.haUserIdReg);
			}
		}

		return cnt;
	}

	//Update HaUserDeemedOverTime Dto
	public int updateHaUserDeemedOvertime( final Hmma00103Page page) throws ParseException{

		int cnt = 0;


		this.validateHauserDeemed(page.yearOfApplication,page.monthOfApplication,page.deemedOverTimeHours,
					page.deemedOverTimeMinutes);
		cnt = this.updateHaUserDeemed(page);


		return cnt;
	}

	/**
	 * 画面情報をユーザテーブルDTOに設定
	 * @param  ページクラス
	 * @return ユーザテーブルDTO
	 */
	private HansokuUserDto setHaUserTableDto( final Hmma00103Page page, final HansokuUserDto haUserDto ) {

		//********************************************************************************
		//hmma00301(一般ユーザ用)にも同じユーザ編集の処理があります！！
		//ここを更新する場合はhmma00301も確認すること！！
		//********************************************************************************

//		HansokuUserDto dto = new HansokuUserDto();
		HansokuUserDto dto = this.hansokuUserDao.selectById(haUserDto.getCompanyCd(), page.haUserIdOld);
		if (dto == null) dto = new HansokuUserDto();

		dto.setCompanyCd( haUserDto.getCompanyCd() );
		dto.setHaUserId( page.haUserIdReg );
		dto.setHaUserName( page.haUserName );
		dto.setHaUserFurigana(page.haUserFurigana);
		dto.setHaPass( page.haPassReg );
		dto.setHaUserMail( page.haUserMail );
		if( false == page.haUserImgDel ) {
			if( null != page.haUserTempImage ) {
				dto.setHaUserImage( page.haUserTempImage );
			} else {
				dto.setHaUserImage( page.haUserImage );
			}
		} else {
			page.haUserImage = null;
			dto.setHaUserImage( page.haUserImage );
		}
		dto.setHaUserBikou( page.haUserBikou );
		dto.setRoleKbn( page.roleKbn );
		dto.setTenpoGroupNo( page.tenpoGroupNo );
		dto.setRinxFeedTenpoGroupNo( page.rinxFeedTenpoGroupNo );
		dto.setExecutiveFlg( page.executiveFlg );
		dto.setGentleDispFlg( page.gentleDispFlg );
		dto.setInitServiceCd( page.initServiceCd );
		//ジョイントメールの場合
		if (HmConst.SERVICE_CD_PRO.equals(page.initServiceCd)) {
			dto.setInitPartId("hmma_hmma016_hmma01600");
			int hIdx = page.initPartId.indexOf("-");
			if (hIdx > 0) {
				dto.setInitMailApp(new Integer(page.initPartId.substring(0, hIdx)));
				dto.setInitMailFolder(new Integer(page.initPartId.substring(hIdx+1, page.initPartId.length())));
			}
		} else {
    		//最初に表示する画面
    		dto.setInitPartId(page.initPartId);
		}
		dto.setInitMailApp( page.initMailApp );
		dto.setInitMailFolder( page.initMailFolder );
		dto.setInitKokyakuYoutoKbn( page.initKokyakuYoutoKbn );
		dto.setRegUser( page.regUser );
		dto.setRegDate( Timestamp.valueOf( page.regDateStr ) );
		dto.setUpdUser( haUserDto.getHaUserId() );
		dto.setTimestamp( Timestamp.valueOf( page.timestampStr ) );
		//パスワード変更日付の設定
		if(!page.oldPassword.equals(page.haPassReg)){
			//パスワードが変更されていれば現在日時で更新
			dto.setHaPassUpdDate(GrDate.getSysTimestamp());
		}else{
			if (page.haPassUpdDate == null) {
				page.haPassUpdDate = GrDate.getSysTimestamp();
			}
			//パスワードが変更されていなければそのまま
			dto.setHaPassUpdDate(page.haPassUpdDate);
		}
		dto.setHaUserGrpCd( null == page.haUserGrpCd ? null : Integer.valueOf( page.haUserGrpCd ) );
		dto.setHaAdminUserFlg( page.haAdminUserFlg );
		dto.setHaUserDataDir( page.haUserDataDir );
		dto.setHaUserSex( page.haUserSex );	//09-09-29 POSで使用する為追加matuda

		if (!hmCommonLogic.isReadOnlySite()) {
			dto.setHaLoginInfoCookieStr( page.haLoginInfoCookieStr );
		}
		dto.setHaTodoTakeOverKbn( page.haTodoTakeOverKbn );
		dto.setHaTodoAlertTime( page.haTodoAlertTime );
		dto.setHaTodoTakeoverConfirmDate( page.haTodoTakeoverConfirmDate );
		dto.setTenpoGroupNo(page.tenpoGroupNo);
		dto.setHaJmlistDispKbn( page.haJmlistDispKbn );
		dto.setHaLoginLockFlg(page.haLoginLockFlg);

		dto.setHaUserProfile( page.haUserProfile );

		dto.setHaUserNameShort( page.haUserNameShort );

		dto.setTantouNonPriorityFlag( page.tantouNonPriorityFlag );

		return dto;
	}

	/**
	 * 販促ユーザテーブル更新
	 * @param page
	 * @param loginHaUserDto
	 * @return
	 */
	private int updateHaUser( final Hmma00103Page page, final HansokuUserDto loginHaUserDto ) {

		// 画面情報をテーブルDTOにセット
		final HansokuUserDto dto = setHaUserTableDto( page, loginHaUserDto );

		// 更新
		int cnt = 0;
		try {
			// ユーザIDが変更された場合
			if( false == page.haUserIdReg.equals( page.haUserIdOld ) ) {

				// IDのみ先に更新
				this.hansokuUserDao.updateHaUserId(
						loginHaUserDto.getCompanyCd(),
						page.haUserIdReg,
						page.haUserIdOld,
						Timestamp.valueOf( page.timestampStr ) );
			}

			cnt = this.hansokuUserDao.update(dto);
		} catch (NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		// ログイン者の情報を更新した場合、ログイン情報を更新
		if( true == page.getHansokuUserDto().getCompanyCd().equals( dto.getCompanyCd() )
				&& true == page.getHansokuUserDto().getHaUserId().equals( page.haUserIdOld ) ) {
			page.getHansokuUserDto().setCompanyCd( dto.getCompanyCd() );
			page.getHansokuUserDto().setHaUserId( dto.getHaUserId() );
			page.getHansokuUserDto().setHaUserName( dto.getHaUserName() );
			page.getHansokuUserDto().setHaUserFurigana( dto.getHaUserFurigana() );
			page.getHansokuUserDto().setHaUserNameShort( dto.getHaUserNameShort() );
			page.getHansokuUserDto().setHaPass( dto.getHaPass() );
			page.getHansokuUserDto().setHaUserMail( dto.getHaUserMail() );
			page.getHansokuUserDto().setHaUserImage( dto.getHaUserImage() );
			page.getHansokuUserDto().setHaUserBikou( dto.getHaUserBikou() );
			page.getHansokuUserDto().setRoleKbn( dto.getRoleKbn() );
//			page.getHansokuUserDto().setInitServiceCd(dto.getInitServiceCd());
//			page.getHansokuUserDto().setInitPartId(dto.getInitPartId());
//			page.getHansokuUserDto().setInitKokyakuYoutoKbn(dto.getInitKokyakuYoutoKbn());
//			page.getHansokuUserDto().setRegUser(dto.getRegUser());
//			page.getHansokuUserDto().setRegDate(dto.getRegDate());
			page.getHansokuUserDto().setUpdUser( dto.getUpdUser() );
			page.getHansokuUserDto().setTimestamp( dto.getTimestamp() );
//			page.getHansokuUserDto().setInitMailApp( dto.getInitMailApp() );
//			page.getHansokuUserDto().setInitMailFolder( dto.getInitMailFolder() );
//			page.getHansokuUserDto().setGroonyAdminFlg( false );
			page.getHansokuUserDto().setHaPassUpdDate( dto.getHaPassUpdDate() );
//			page.getHansokuUserDto().setHaAdminUserFlg(dto.isHaAdminUserFlg());
//			page.getHansokuUserDto().setInitJmSettingTab( dto.getInitJmSettingTab() );
			page.getHansokuUserDto().setHaUserSex( dto.getHaUserSex() );	//09-09-29 POSで使用する為追加matuda
			page.getHansokuUserDto().setTenpoGroupNo( dto.getTenpoGroupNo() );

			page.getHansokuUserDto().setHaUserProfile( dto.getHaUserProfile() );
		}

		return cnt;
	}

	//Update HaUserDeemedOvertime Dto
	public int updateHaUserDeemed(final Hmma00103Page page)
	{
		if (page.yearOfApplication != null || page.monthOfApplication != null
				|| page.deemedOverTimeHours != null || page.deemedOverTimeMinutes != null) {

			HaUserDeemedOvertimeDto haUserDeemedOvertimeDto = haUserDeemedOvertimeDao.selectById(page.companyCd,
					page.haUserIdOld, page.yearOfApplication, page.monthOfApplication);

			if (haUserDeemedOvertimeDto != null) {

				haUserDeemedOvertimeDto.setDeemedOvertimeHours(page.deemedOverTimeHours);
				haUserDeemedOvertimeDto.setDeemedOvertimeMinutes(page.deemedOverTimeMinutes);
				return this.haUserDeemedOvertimeDao.update(haUserDeemedOvertimeDto);

			} else {
				haUserDeemedOvertimeDto = new HaUserDeemedOvertimeDto();
				haUserDeemedOvertimeDto.setCompanyCd(page.companyCd);
				haUserDeemedOvertimeDto.setHaUserId(page.haUserIdReg);
				haUserDeemedOvertimeDto.setDeemedOvertimeHours(page.deemedOverTimeHours);
				haUserDeemedOvertimeDto.setDeemedOvertimeMinutes(page.deemedOverTimeMinutes);
				haUserDeemedOvertimeDto.setMonthOfApplication(page.monthOfApplication);
				haUserDeemedOvertimeDto.setYearOfApplication(page.yearOfApplication);

				haUserDeemedOvertimeDto.setRegUser(page.regUser);
				haUserDeemedOvertimeDto.setRegDate(Timestamp.valueOf(page.regDateStr));
				haUserDeemedOvertimeDto.setUpdUser(page.regUser);
				haUserDeemedOvertimeDto.setTimestamp(Timestamp.valueOf(page.timestampStr));

				return this.haUserDeemedOvertimeDao.insert(haUserDeemedOvertimeDto);
			}
		}

		return 0;
	}

	/**
	 * ユーザ個別使用サービスに関する情報更新
	 * @param page
	 * @param loginHaUserDto
	 * @return
	 */
	private void updateHaUserService( final Hmma00103Page page ) {

		// 更新
		try {
			// ユーザ個別使用サービス更新
			// (カスケードによりユーザ個別使用サービス権限も更新される)
			this.userServiceDao.updateHaUserId(
					page.companyCd,
					page.haUserIdReg,
					page.haUserIdOld);

			// ユーザ個別使用サービスグループ更新
			this.userSrvGroupDao.updateHaUserId(
					page.companyCd,
					page.haUserIdReg,
					page.haUserIdOld);

		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
	}

	/**
	 * メールデータに関する情報更新
	 * @param page
	 * @param loginHaUserDto
	 * @return
	 */
	private void updateMailData( final Hmma00103Page page ) {

		// 更新
		try {
			// 送信メールデータ更新
			this.sendMailDataDao.updateHaUserId(
					page.companyCd,
					page.haUserIdReg,
					page.haUserIdOld);

			// 受信メールデータ更新
			this.receiptMailDataDao.updateHaUserId(
					page.companyCd,
					page.haUserIdReg,
					page.haUserIdOld);

		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
	}

	// 以下コメント部分のサービスは廃案となった 09/03/11 ootsubo
//	/**
//	 * 売上テーブル更新
//	 * @param page
//	 * @param loginHaUserDto
//	 * @return
//	 */
//	private void updateUriage( final Hmma00103Page page ) {
//
//		// 更新
//		try {
//			this.uriageDao.updateHaUserId(
//					page.companyCd,
//					page.haUserId,
//					page.haUserIdOld);
//
//		} catch (NotSingleRowUpdatedRuntimeException e) {
//			// 排他エラー
//			throw new SRuntimeException("Wapp0001");
//		}
//	}

	/**
	 * パラメータマスタ更新
	 * @param page
	 * @param loginHaUserDto
	 * @return
	 */
	private void updateUParamMast( final Hmma00103Page page ) {

		// 更新
		try {
			this.uParamMastDao.updateHaUserId(
					page.companyCd,
					page.haUserIdReg,
					page.haUserIdOld);

		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
	}

	/**
	 * 顧客データ更新
	 * @param page
	 */
	private void updateKokyaku( final Hmma00103Page page ) {

		// 更新
		try {
			this.kyaDao.updateHaUserId(
					page.companyCd,
					page.haUserIdReg,
					page.haUserIdOld);

		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
	}

	/**
	 * 画像ファイルに関する処理
	 * @param page
	 * @param loginHaUserDto
	 * @throws IOException
	 */
	private void setHaUserImage( final Hmma00103Page page, final HansokuUserDto loginHaUserDto )
	throws IOException {

		//　画像があれば、ユーザ画像テンポラリフォルダからユーザ画像フォルダにコピーする
		if( true == page.haUserTempImageFlg && false == page.haUserImgDel )  {

			this.copyHaUserImage( loginHaUserDto, page.haUserIdReg, page.haUserDataDir );

			// ユーザIDが変更されている場合、旧ユーザIDのディレクトリを削除
			// 09/07/29 ootsubo ユーザディレクトリ名にユーザIDを使用しないよう変更となった。
//			if( false == page.haUserId.equals( page.haUserIdOld ) ) {
//				this.delHaUserFolder( loginHaUserDto.getCompanyCd(), page.haUserIdOld );
//			}

		// 画像削除時
		} else if( true == page.haUserImgDel ) {

			// ユーザIDが変更されている場合
			// 09/07/29 ootsubo ユーザディレクトリ名にユーザIDを使用しないよう変更となった。
//			if( false == page.haUserId.equals( page.haUserIdOld ) ) {
//
//				this.changeHaUserFolderName(
//						loginHaUserDto.getCompanyCd(),
//						page.haUserId,
//						page.haUserIdOld);
//			}

			this.delHaUserImage( loginHaUserDto, page.haUserDataDir );

		} else {

			// ユーザIDが変更されている場合、ユーザディレクトリ名を変更
			if( false == page.haUserIdReg.equals( page.haUserIdOld ) ) {
				this.changeHaUserFolderName(
						loginHaUserDto.getCompanyCd(),
						page.haUserIdReg,
						page.haUserIdOld);
			}
		}
	}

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
	 * 販促ユーザ権限に関する情報登録
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	private void updateHaUserAboutFunc( final Hmma00103Page page, final HansokuUserDto haUserDto, final List<ServiceFuncInfoDto> funcItems ) {

		// 登録対象サービスグループリスト
		Hashtable<String, String> htSrvGrp = new Hashtable<String, String>();

		// 登録対象サービスリスト
		Hashtable<String, String> htService = new Hashtable<String, String>();

		// 登録対象権限リスト
		Hashtable<String, String> htFunc = new Hashtable<String, String>();

		// サービス単位でループ
		for( ServiceFuncInfoDto srvFuncInfoDto : funcItems ) {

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

		/**
		 * ユーザ個別使用サービステーブル登録
		 * @param page
		 * @param haUserDto
		 * @return
		 */
		private int insertUserService
		( final Hmma00103Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd ) {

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
		( final Hmma00103Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd ) {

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
		( final Hmma00103Page page, final HansokuUserDto haUserDto, final String serviceCd, final String funcCd ) {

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
		( final Hmma00103Page page, final HansokuUserDto haUserDto, final Hashtable<String, String> htService ) {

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
		( final Hmma00103Page page, final HansokuUserDto haUserDto, final Hashtable<String, String> htSrvGrp ) {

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
		( final Hmma00103Page page, final HansokuUserDto haUserDto, final Hashtable<String, String> htFunc ) {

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
	( final Hmma00103Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd, final int dispOrder ) {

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
	( final Hmma00103Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd, final int dispOrder ) {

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
	( final Hmma00103Page page, final HansokuUserDto haUserDto, final String serviceCd, final String funcCd ) {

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

//	/**
//	 * メール送信
//	 *
//	 */
//	public void mailSend( HansokuUserDto preUserDto, HansokuUserDto userDto ) throws IOException {
//
//		// サーバ情報設定
//		this.hmMailSender.setSmtpSvrInfo();
//
//		//会社名の取得
//		CompanyDto companyDto = this.companyDao.selectById(userDto.getCompanyCd());
//		String tel = "";
//		if (!GrStr.isBlank(companyDto.getCoTel1())) {
//			tel = companyDto.getCoTel1();
//		}
//		if (!GrStr.isBlank(companyDto.getCoTel2())) {
//			tel += "-" + companyDto.getCoTel2();
//		}
//		if (!GrStr.isBlank(companyDto.getCoTel3())) {
//			tel += "-" + companyDto.getCoTel3();
//		}
//
//		MailProAppDto proAppDto =
//			this.mailProAppDao.selectById( HmConst.GROONY_COMPANY_CD, HmConst.MAIL_PRO_UPD_ADMIN_APP_NO );
//		if( proAppDto == null ) {
//			return;
//		}
//		List<String> mailRecList = new ArrayList<String>();
//		//宛先
//		mailRecList.add( proAppDto.getMpaMailAddress() );
//		// 本文設定
//		String text =
//			String.format(
//					this.hmCommonLogic.getStrParam(null, null, "hmma00206.upd.admin.mail.text"),
//					companyDto.getCoSyaMei(), tel, userDto.getHaUserName(),
//					preUserDto.getHaUserId(), userDto.getHaUserId(),
//					preUserDto.getHaPass(), userDto.getHaPass(),
//					preUserDto.getHaUserMail(), userDto.getHaUserMail());
//		// 送信情報を設定
//		this.hmMailSender.setSendMailInfo(
//				this.hmCommonLogic.getStrParam(null, null, "hmma00206.upd.admin.mail.subject"),	// 件名
//				text,																				// 内容
//				mailRecList, 																		// 宛先
//				hmCommonLogic.getStrParam(null, null, "webmaster.address"), 		// 送信者アドレス
//				companyDto.getCoSyaMei() + "-" + userDto.getHaUserName(), 							// 送信者名
//				null,																				// 添付ファイル
//				null,
//				null
//				);
//		// 送信
//		this.hmMailSender.send();
//	}

	/**
	 * ユーザの店員休日時間が存在するか？
	 * @param companyCd
	 * @param userId
	 * @return
	 */
	public boolean isHaUserHolidayTimeExists(Integer companyCd, String userId){
		return this.haUserHolidayTimeDao.isExistsByUserId(companyCd, userId);
	}

	/**
	 * ユーザの店員休日時間を全て削除
	 * @param companyCd
	 * @param userId
	 * @return
	 */
	public int deleteHaUserHolidayTimeByUserId(Integer companyCd, String userId){
		return this.haUserHolidayTimeDao.deleteByUserId(companyCd, userId);
	}
}
