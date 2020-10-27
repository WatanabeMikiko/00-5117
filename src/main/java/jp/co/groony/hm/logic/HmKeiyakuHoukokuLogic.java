/**
 * 
 */
package jp.co.groony.hm.logic;

import java.io.File;
import java.io.IOException;
import java.util.Hashtable;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.DmSenderDao;
import jp.co.groony.hm.dao.EnqueteDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.MailMagazineDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.MailProTemplateDao;
import jp.co.groony.hm.dao.MgTemplateDao;
import jp.co.groony.hm.dao.ReceiptMailDao;
import jp.co.groony.hm.dao.ServiceDao;
import jp.co.groony.hm.dao.ServiceFuncMapDao;
import jp.co.groony.hm.dao.UserServiceDao;
import jp.co.groony.hm.dao.UserServicePartDao;
import jp.co.groony.hm.dao.UserSrvGroupDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KeiyakuServiceDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.KounyuServiceHistoryDto;
import jp.co.groony.hm.dto.ServiceDto;
import jp.co.groony.hm.dto.ServiceFuncMapDto;
import jp.co.groony.hm.dto.UserServiceDto;
import jp.co.groony.hm.dto.UserServicePartDto;
import jp.co.groony.hm.dto.UserSrvGroupDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;



/**
 * 契約報告に関する共通ロジック
 * @author ootsubo
 *
 */
public class HmKeiyakuHoukokuLogic {
	
	private static Logger clog = Logger.getLogger(HmKeiyakuHoukokuLogic.class);
	
	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();
	
	/**
	 * アプリサービステーブル共通DAO
	 */
	public ServiceDao serviceDao;
	
	/**
	 * 販促ユーザテーブルDAO
	 */
	public HansokuUserDao hansokuUserDao;
	
	/**
	 * 購入サービステーブルDAO
	 */
	public KounyuServiceDao kounyuServiceDao;
	
	/**
	 * アプリサービス機能テーブル共通DAO
	 */
	public ServiceFuncMapDao serviceFuncMapDao;
	
	/**
	 * ユーザサービステーブル共通DAO
	 */
	public UserServiceDao userServiceDao;
	
	/**
	 * ユーザサービスグループテーブル共通DAO
	 */
	public UserSrvGroupDao userSrvGroupDao;
	
	/**
	 * ユーザサービスパートテーブル共通DAO
	 */
	public UserServicePartDao userServicePartDao;
	

	/**
	 * メールマガジンテーブルDAO
	 */
	public MailMagazineDao mailMagazineDao;

	/**
	 * メルマガテンプレートテーブルDAO
	 */
	public MgTemplateDao mgTemplateDao;

	/**
	 * DM送信テーブルDAO
	 */
	public DmSenderDao dmSenderDao;

	/**
	 * アンケートテーブルDAO
	 */
	public EnqueteDao enqueteDao;

	/**
	 * ジョイントメールテンプレートテーブルDAO
	 */
	public MailProTemplateDao mailProTemplateDao;

	/**
	 * ジョイントメールアプリテーブルDAO
	 */
	public MailProAppDao mailProAppDao;
	
	/**
	 * 送信メールデータに関する共通ロジック
	 */
	public HmSendMailDataLogic hmSendMailDataLogic;
	
	/**
	 * メール送信ロジック
	 */
	public HmMailSender hmMailSender;
	
	/**
	 * 契約情報受信者TBL DAO
	 */
	public ReceiptMailDao receiptMailDao;

	
	/**
	 * 購入アプリ登録情報設定１
	 * (契約サービスのデータを参照する)
	 * @param keiSrvDto
	 * @param taDto
	 * @return
	 */
	public KounyuServiceDto setKounyuServiceDto
	( final KeiyakuServiceDto keiSrvDto, final String updUser ) {

		// 購入アプリ登録情報設定
		KounyuServiceDto kouSrvDto = new KounyuServiceDto();
		kouSrvDto.setCompanyCd( keiSrvDto.getCompanyCd() );				// 会社コード
		kouSrvDto.setServiceCd( keiSrvDto.getServiceCd() );				// サービスコード
		ServiceDto serviceDto =
			this.serviceDao.selectById( keiSrvDto.getServiceCd() );
		kouSrvDto.setSrvGrpCd( serviceDto.getSrvGrpCd() );				// サービスグループコード
		kouSrvDto.setRegUser( updUser );								// 登録ユーザ
		kouSrvDto.setRegDate( GrDate.getSysTimestamp() );				// 登録日付
		kouSrvDto.setUpdUser( updUser );								// 更新ユーザ
		kouSrvDto.setTimestamp( GrDate.getSysTimestamp() );				// 更新日付
		kouSrvDto.setKosSyoriDate( GrDate.getSysTimestamp() );			// 処理済日付

		return kouSrvDto;
	}
	
	/**
	 * 購入アプリ履歴登録情報設定１
	 * (契約サービスのデータを参照する)
	 * @param keiSrvDto
	 * @param taDto
	 * @return
	 */
	public KounyuServiceHistoryDto setKounyuServiceHistoryDto
	( final Integer khCd, final KeiyakuServiceDto keiSrvDto, final String updUser ) {

		// 購入アプリ履歴登録情報設定
		KounyuServiceHistoryDto kouSrvHDto = new KounyuServiceHistoryDto();
		kouSrvHDto.setKhCd( khCd );										// 契約コード
		kouSrvHDto.setServiceCd( keiSrvDto.getServiceCd() );			// サービスコード
		kouSrvHDto.setCompanyCd( keiSrvDto.getCompanyCd() );			// 会社コード
		ServiceDto serviceDto =
			this.serviceDao.selectById( keiSrvDto.getServiceCd() );
		kouSrvHDto.setSrvGrpCd( serviceDto.getSrvGrpCd() );				// サービスグループコード
		kouSrvHDto.setRegUser( updUser );								// 登録ユーザ
		kouSrvHDto.setRegDate( GrDate.getSysTimestamp() );				// 登録日付
		kouSrvHDto.setUpdUser( updUser );								// 更新ユーザ
		kouSrvHDto.setTimestamp( GrDate.getSysTimestamp() );			// 更新日付
		kouSrvHDto.setKshSyoriDate( GrDate.getSysTimestamp() );			// 処理済日付

		return kouSrvHDto;
	}
	
	/**
	 * 購入アプリ履歴登録情報設定２
	 * (購入サービスのデータを参照する)
	 * @param kouSrvDto
	 * @param taDto
	 * @return
	 */
	public KounyuServiceHistoryDto setKounyuServiceHistoryDto
	( final Integer khCd, final KounyuServiceDto kouSrvDto, final String updUser ) {

		// 購入アプリ履歴登録情報設定
		KounyuServiceHistoryDto kouSrvHDto = new KounyuServiceHistoryDto();
		kouSrvHDto.setKhCd( khCd );									// 契約コード
		kouSrvHDto.setServiceCd( kouSrvDto.getServiceCd() );		// サービスコード
		kouSrvHDto.setCompanyCd( kouSrvDto.getCompanyCd() );		// 会社コード
		kouSrvHDto.setSrvGrpCd( kouSrvDto.getSrvGrpCd() );			// サービスグループコード
		kouSrvHDto.setRegUser( updUser );							// 登録ユーザ
		kouSrvHDto.setRegDate( GrDate.getSysTimestamp() );			// 登録日付
		kouSrvHDto.setUpdUser( updUser );							// 更新ユーザ
		kouSrvHDto.setTimestamp( GrDate.getSysTimestamp() );		// 更新日付
		kouSrvHDto.setKshSyoriDate( GrDate.getSysTimestamp() );		// 処理済日付

		return kouSrvHDto;
	}
	
	/**
	 * 契約会社の管理者に購入サービスに対する全権限を登録する
	 * @param companyCd
	 * @param serviceCd
	 */
	public void insUserService( final Integer companyCd, final String updUser ) {

		// 会社の管理者取得
		List<HansokuUserDto> haUserList =
			this.hansokuUserDao.selectByRoleKbn( companyCd, HmConst.USER_ROLE_ADMIN, true );
		// 購入サービス取得
		List<KounyuServiceDto> kouSrvList =
			this.kounyuServiceDao.selectByCompanyCd( companyCd );

		// 管理者数分ループ（通常1会社に管理者は一人しか存在しない仕様だが、仕変等で増えたら困るのでループ）
		for( HansokuUserDto haUserDto : haUserList ) {

			// 購入サービス分ループ
			for( KounyuServiceDto kouSrvDto : kouSrvList ) {

				// サービスグループ取得
				ServiceDto serviceDto =
					this.serviceDao.selectById( kouSrvDto.getServiceCd() );
				if( null == serviceDto ) {
					continue;
				}
				String srvGrpCd = serviceDto.getSrvGrpCd();

				// ユーザ個別サービス登録
				this.insertUserService(
						haUserDto.getHaUserId(),
						companyCd,
						kouSrvDto.getServiceCd(),
						srvGrpCd,
						updUser );
				// ユーザ個別サービスグループ登録
				this.insertUserSrvGroup(
						haUserDto.getHaUserId(),
						companyCd,
						kouSrvDto.getServiceCd(),
						srvGrpCd,
						updUser );

				// 権限リスト取得
				List<ServiceFuncMapDto> srvFuncMapList =
					this.serviceFuncMapDao.selectByServiceCd( kouSrvDto.getServiceCd() );

				// サービス権限数分ループ
				for( ServiceFuncMapDto sfmDto : srvFuncMapList ) {

					// ユーザ個別サービス権限登録
					this.insertUserSrvPart(
							haUserDto.getHaUserId(),
							companyCd,
							kouSrvDto.getServiceCd(),
							sfmDto.getFuncCd(),
							updUser );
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
	public int insertUserService
	( final String haUserId, final Integer companyCd, final String serviceCd, final String srvGrpCd, final String updUser ) {

		UserServiceDto dto =
			this.userServiceDao.selectById( haUserId, companyCd, serviceCd );
		// 既に登録されている場合は何もしない
		if( null != dto ) {
			return 0;
		}

		// 一番優先度が低い表示順序を取得
		int dispOrder =
			this.userServiceDao.selectMaxDispOrderByCompanyCd( haUserId, companyCd, srvGrpCd );

		UserServiceDto userSrvDto =
			this.setUserSrvTableDto( haUserId, companyCd, serviceCd, srvGrpCd, dispOrder, updUser );

		int cnt = this.userServiceDao.insert( userSrvDto );

		return cnt;
	}

	/**
	 * ユーザ個別使用サービスグループテーブル登録
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	public int insertUserSrvGroup
	( final String haUserId, final Integer companyCd, final String serviceCd, final String srvGrpCd, final String updUser ) {

		UserSrvGroupDto dto =
			this.userSrvGroupDao.selectById( haUserId, companyCd, srvGrpCd );
		// 既に登録されている場合は何もしない
		if( null != dto ) {
			return 0;
		}

		// 一番優先度が低い表示順序を取得
		int dispOrder =
			this.userSrvGroupDao.selectMaxDispOrderByCompanyCd( haUserId, companyCd );

		UserSrvGroupDto userSrvGroupDto =
			this.setUserSrvGrpTableDto( haUserId, companyCd, serviceCd, srvGrpCd, dispOrder, updUser );

		int cnt = this.userSrvGroupDao.insert( userSrvGroupDto );

		return cnt;
	}

	/**
	 * ユーザ個別使用サービス権限テーブル登録
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	public int insertUserSrvPart
	( final String haUserId, final Integer companyCd, final String serviceCd, final String funcCd, final String updUser ) {

		UserServicePartDto dto =
			this.userServicePartDao.selectById( haUserId, companyCd, serviceCd, funcCd );
		// 既に登録されている場合は何もしない
		if( null != dto ) {
			return 0;
		}

		// テーブルDTOに登録情報を設定
		UserServicePartDto userSrvPartDto =
			this.setUserSrvPartTableDto(
					haUserId,
					companyCd,
					serviceCd,
					funcCd,
					updUser );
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
	( final String haUserId, final Integer companyCd,
			final String serviceCd, final String srvGrpCd, final int dispOrder, final String updUser ) {

		UserServiceDto userSrvDto = new UserServiceDto();

		userSrvDto.setHaUserId( haUserId );
		userSrvDto.setCompanyCd( companyCd );
		userSrvDto.setServiceCd( serviceCd );
		userSrvDto.setSrvGrpCd( srvGrpCd );
		userSrvDto.setActive( true );
		userSrvDto.setUsDispOrder( dispOrder + 1 );
		userSrvDto.setRegUser( updUser );
		userSrvDto.setRegDate( GrDate.getSysTimestamp() );
		userSrvDto.setUpdUser( updUser );
		userSrvDto.setTimestamp( GrDate.getSysTimestamp() );

		return userSrvDto;
	}

	/**
	 * 登録情報をユーザ個別使用サービスグループテーブルDTOに設定
	 * @param  ページクラス
	 * @return ユーザ個別使用サービスグループテーブルDTO
	 */
	private UserSrvGroupDto setUserSrvGrpTableDto
	( final String haUserId, final Integer companyCd,
			final String serviceCd, final String srvGrpCd, final int dispOrder, final String updUser ) {

		UserSrvGroupDto userSrvGroupDto = new UserSrvGroupDto();

		userSrvGroupDto.setHaUserId( haUserId );
		userSrvGroupDto.setCompanyCd( companyCd );
		userSrvGroupDto.setSrvGrpCd( srvGrpCd );
		userSrvGroupDto.setDispOrder( dispOrder + 1 );
		userSrvGroupDto.setRegUser( updUser );
		userSrvGroupDto.setRegDate( GrDate.getSysTimestamp() );
		userSrvGroupDto.setUpdUser( updUser );
		userSrvGroupDto.setTimestamp( GrDate.getSysTimestamp() );

		return userSrvGroupDto;
	}

	/**
	 * 登録情報をユーザ個別使用サービス権限テーブルDTOに設定
	 * @param  ページクラス
	 * @return ユーザ個別使用サービス権限テーブルDTO
	 */
	private UserServicePartDto setUserSrvPartTableDto
	( final String haUserId, final Integer companyCd,
			final String serviceCd, final String funcCd, final String updUser ) {

		UserServicePartDto userSrvPartDto = new UserServicePartDto();

		userSrvPartDto.setHaUserId( haUserId );
		userSrvPartDto.setCompanyCd( companyCd );
		userSrvPartDto.setServiceCd( serviceCd );
		userSrvPartDto.setFuncCd( funcCd );
		userSrvPartDto.setRegUser( updUser );
		userSrvPartDto.setRegDate( GrDate.getSysTimestamp() );
		userSrvPartDto.setUpdUser( updUser );
		userSrvPartDto.setTimestamp( GrDate.getSysTimestamp() );

		return userSrvPartDto;
	}
	
	/**
     * アプリの関連DBデータを削除する
     * @param keiSrvDto
     */
    public  Hashtable<String, Integer> delAppRelateDBData
    ( final Integer companyCd, final String serviceCd, final Hashtable<String, Integer> htDelSrvCd ) throws IOException {

		// メルマガ
		if( HmConst.SERVICE_CD_MM.equals( serviceCd ) ) {

			if( null == htDelSrvCd.get(serviceCd) ) {
				htDelSrvCd.put( serviceCd, companyCd );
			}

			// DBデータ削除
			clog.info("■■■■■メルマガテーブル削除START■■■■■");
			this.mailMagazineDao.deleteByCompanyCd( companyCd );
			clog.info("■■■■■メルマガテーブル削除END■■■■■");
			clog.info("■■■■■メルマガテンプレートテーブル削除START■■■■■");
			this.mgTemplateDao.deleteByCompanyCd( companyCd );

		// DM差出人
		} else if( HmConst.SERVICE_CD_DM.equals( serviceCd ) ) {

			// DBデータ削除
			clog.info("■■■■■DM差出人テーブル削除START■■■■■");
			this.dmSenderDao.deleteByCompanyCd( companyCd );
			clog.info("■■■■■DM差出人テーブル削除END■■■■■");

		// POP作成
		} else if( HmConst.SERVICE_CD_POP.equals( serviceCd ) ) {

			// no operation

		// アンケート
		} else if( HmConst.SERVICE_CD_ENQ.equals( serviceCd ) ) {

			// DBデータ削除
			clog.info("■■■■■アンケートテーブル削除START■■■■■");
			this.enqueteDao.deleteByCompanyCd( companyCd );
			clog.info("■■■■■アンケートテーブル削除END■■■■■");

		// ジョイントメール
		} else if( HmConst.SERVICE_CD_PRO.equals( serviceCd ) ) {

			if( null == htDelSrvCd.get(serviceCd) ) {
				htDelSrvCd.put( serviceCd, companyCd );
			}

			// DBデータ削除
			clog.info("■■■■■ジョイントメールテンプレートテーブル削除START■■■■■");
			this.mailProTemplateDao.deleteByCompanyCd( companyCd );
			clog.info("■■■■■ジョイントメールテンプレートテーブル削除END■■■■■");
			clog.info("■■■■■ジョイントメールアプリテーブル削除START■■■■■");
			this.mailProAppDao.deleteByCompanyCd( companyCd );
			clog.info("■■■■■ジョイントメールアプリテーブル削除END■■■■■");

			// 販促ユーザ JMに関する情報を初期化
			this.hansokuUserDao.updateClearJMData( companyCd );

			// 10/09/27 ootsubo 送信メール番号・未送信メール番号シーケンス削除
			this.hmSendMailDataLogic.removeSmdNoSeq( companyCd );
			this.hmSendMailDataLogic.removeSsmNoSeq( companyCd );

    	// 顧客管理　08/10/03現在 解約されることは無い
		// 08/12/30 解約できるように変更されたが、
		// ジョイントメールのアドレス帳として顧客TBLを使用する為、削除はしない
		} else if( HmConst.SERVICE_CD_KOKYAKU.equals( serviceCd ) ) {

			// 顧客管理は解約される事が無いので何もしない

			if( null == htDelSrvCd.get(serviceCd) ) {
				htDelSrvCd.put( serviceCd, companyCd );
			}

		// POS
		} else if( HmConst.SERVICE_CD_POS.equals( serviceCd ) ) {

			if( null == htDelSrvCd.get(serviceCd) ) {
				htDelSrvCd.put( serviceCd, companyCd );
			}
		}
		
		return htDelSrvCd;
    }
    
    /**
     * アプリの関連ファイルを削除する
     * @param keiSrvDto
     */
    public void delAppRelateFile( final Hashtable<String, Integer> htDelSrvCd ) throws IOException {

		// メルマガ
    	if( null != htDelSrvCd.get( HmConst.SERVICE_CD_MM ) ) {

    		Integer companyCd =
    			htDelSrvCd.get( HmConst.SERVICE_CD_MM );

			// 関連ファイル保管ディレクトリ削除
			String mmtDir =
				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY)
				+ File.separator
				+ HmConst.COMPANY_FOLDER_NAME
				+ File.separator
				+ companyCd
				+ File.separator
				+ HmConst.MGT_FOLDER_NAME;
			GrFile.del( mmtDir );

			String mgDir =
				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY)
				+ File.separator
				+ HmConst.COMPANY_FOLDER_NAME
				+ File.separator
				+ companyCd
				+ File.separator
				+ HmConst.MG_FOLDER_NAME;
			GrFile.del( mgDir );
		}

    	// ジョイントメール
    	if( null != htDelSrvCd.get( HmConst.SERVICE_CD_PRO ) ) {

    		Integer companyCd =
    			htDelSrvCd.get( HmConst.SERVICE_CD_PRO );

			// 関連ファイル保管ディレクトリ削除
			String mailDir =
				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY)
				+ File.separator
				+ HmConst.COMPANY_FOLDER_NAME
				+ File.separator
				+ companyCd
				+ File.separator
				+ HmConst.MAIL_FOLDER_NAME;
			GrFile.del( mailDir );
    	}

    	// 顧客管理　08/10/03現在 解約されることは無い
		// 08/12/30 解約できるように変更されたが、
		// ジョイントメールのアドレス帳として顧客TBLを使用する為、削除はしない
//    	if( null != this.htDelSrvCd.get( HmConst.SERVICE_CD_KOKYAKU ) ) {
//
//    		Integer companyCd =
//    			this.htDelSrvCd.get( HmConst.SERVICE_CD_MM );
//
//    		// 関連ファイル保管ディレクトリ削除
//			String mailDir =
//				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY)
//				+ File.separator
//				+ companyCd
//				+ File.separator
//				+ HmConst.KKANRI_FOLDER_NAME;
//			GrFile.del( mailDir );
//    	}
    }
    
	/**
	 * 契約情報通知メール送信
	 */
	public void mailSendKeiyakuInfo
	( final List<String> mailRecList, final String coSyaMei, final String coLoginUrl, final String haUserId, final String haPass, final String date,
			final String subjectKey, final String bodyKey, final List<String> appList, final Integer companyCd ) 
	throws IOException {
		
		// 10/11/10 ootsubo メールの宛先が一件もない場合は何もしない。
		// 当仕様変更(担当者へのメール送信ではなく、
		// 契約通知の宛先専用アドレスに送信するよう変更)後に登録・更新された会社データについては、
		// 宛先が設定されていない事は無い。
		if( null == mailRecList || 0 == mailRecList.size() ) {
			return;
		}
		
		// 追加・解約時、アプリの変更はなく、オプションの変更のみの場合はメールは送信しない。
		if( true == HmConst.KEIYAKU_ADD_MAIL_SUBJECT.equals( subjectKey ) 
				|| true == HmConst.KEIYAKU_KAIYAKU_MAIL_SUBJECT.equals( subjectKey ) ) {
			if( null == appList || 0 == appList.size() ) {
				return;
			}
		}

		// サーバ情報設定
		this.hmMailSender.setSmtpSvrInfo();
		
		// 本文設定
		String text = 
			this.getKeiyakuMailBody(
					this.hmMailSender.hmCommonLogic.getStrParam( null, null, bodyKey ),
					coSyaMei, date, this.makeLoginUrl( coLoginUrl, companyCd ), 
					haUserId, haPass, appList, null, null );
		
		// 送信情報を設定
		this.hmMailSender.setSendMailInfo(
				this.hmMailSender.hmCommonLogic.getStrParam(null, null, subjectKey),		// 件名
				text,																				// 内容
				mailRecList, 																		// 宛先(TO)
				null,																				// 宛先(CC)
				null,																				// 宛先(BCC)
				this.hmMailSender.hmCommonLogic.getStrParam(null, null, "webmaster.address"), 					// 送信者アドレス
				this.hmMailSender.hmCommonLogic.getStrParam(null, null, "webmaster.address"), 					// 送信者名
				null,																				// 添付ファイル
				null,
				false,
				null,
				null
				);	
		
		// 送信
		this.hmMailSender.send();
		
		// Groony社内への通知メール
		// 宛先となるアドレスを取得
		List<String> mailRecGroonyList = 
			this.receiptMailDao.selectByRecMailApp( HmConst.TA_MAIL_KBN_KEIYAKU );
		
		//契約報告先が設定されていないときはメール送信しない。
		if (mailRecGroonyList == null || mailRecGroonyList.size() == 0) return;

		// 本文設定
		String contents = 
			this.getKeiyakuMailBody(
					this.hmMailSender.hmCommonLogic.getStrParam( null, null, HmConst.KEIYAKU_GROONY_MAIL_BODY ),
					coSyaMei, null, null, null, null, null, 
					GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyy年MM月dd日 HH時mm分" ), text );
		
		// 送信情報を設定
		this.hmMailSender.setSendMailInfo(
				this.hmMailSender.hmCommonLogic.getStrParam(null, null, HmConst.KEIYAKU_GROONY_MAIL_SUBJECT),	// 件名
				contents,																			// 内容
				mailRecGroonyList, 																	// 宛先(TO)
				null,																				// 宛先(CC)
				null,																				// 宛先(BCC)
				this.hmMailSender.hmCommonLogic.getStrParam(null, null, "webmaster.address"), 					// 送信者アドレス
				this.hmMailSender.hmCommonLogic.getStrParam(null, null, "webmaster.address"), 					// 送信者名
				null,																				// 添付ファイル
				null,
				false,
				null,
				null
				);	
		
		// 送信
		this.hmMailSender.send();
		
	}
	
	/**
	 * 契約情報通知メール本文編集
	 * @return
	 */
	public String getKeiyakuMailBody
	( final String body, final String client, final String date, final String url, 
			final String id, final String pass, final List<String> appList,
			final String sendDate, final String contents ) {
		
		String ret = body;
		// クライアント名
		if( false == GrStr.isBlank( client ) ) {
			ret = ret.replace( HmConst.KEIYAKU_MAIL_REPLACE_CLIENT, client );
		}
		// 利用開始・停止日付
		if( false == GrStr.isBlank( date ) ) {
			ret = ret.replace( HmConst.KEIYAKU_MAIL_REPLACE_DATE, date );
		}
		// PKログインページURL
		if( false == GrStr.isBlank( url ) ) {
			ret = ret.replace( HmConst.KEIYAKU_MAIL_REPLACE_URL, url );
		}
		// ユーザID
		if( false == GrStr.isBlank( id ) ) {
			ret = ret.replace( HmConst.KEIYAKU_MAIL_REPLACE_ID, id );
		}
		// パスワード
		if( false == GrStr.isBlank( pass ) ) {
			ret = ret.replace( HmConst.KEIYAKU_MAIL_REPLACE_PASS, pass );
		}
		// アプリケーション
		if( null != appList ) {
			StringBuilder sb = new StringBuilder();
			for( String app : appList ) {
				if( false == GrStr.isBlank( sb.toString() ) ) {
					sb.append( "・" + app );
				} else {
					sb.append( app );
				}
			}
			ret = ret.replace( HmConst.KEIYAKU_MAIL_REPLACE_APP, sb.toString() );
		}
		// 送信日時
		if( false == GrStr.isBlank( sendDate ) ) {
			ret = ret.replace( HmConst.KEIYAKU_MAIL_REPLACE_SEND_DATE, sendDate );
		}
		// 送信内容本文
		if( false == GrStr.isBlank( contents ) ) {
			ret = ret.replace( HmConst.KEIYAKU_MAIL_REPLACE_CONTENTS, contents );
		}
		
		return ret;
	}
	
	/**
	 * 会社別ログイン画面URL生成
	 * @param companyCd
	 * @return
	 */
	public String makeLoginUrl( final String coLoginUrl, final Integer companyCd ) throws IOException {
		
		if( false == GrStr.isBlank( coLoginUrl ) ) {
			return hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + coLoginUrl;
		}
		
		String ret = 
			hmProp.rPropStr("hmma.webapp.view.url") +
			"hmma/hmma000/hmma00000.html?companyCd=" +
			companyCd
			;
		return ret;
	}
}
