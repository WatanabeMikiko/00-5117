/**
 *
 */
package jp.co.groony.hm.batch.statical.hmma.hmma006;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeUtility;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.AfterFollowMailDao;
import jp.co.groony.hm.dao.AfterFollowMailSendDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.SendEnqControlDao;
import jp.co.groony.hm.dao.SendEnqueteDao;
import jp.co.groony.hm.dao.SendMailErrorInfoDao;
import jp.co.groony.hm.dao.SendMailMagazineDao;
import jp.co.groony.hm.dao.SendMgControlDao;
import jp.co.groony.hm.dao.StepSendMailMagazineDao;
import jp.co.groony.hm.dao.StepSendMailMagazineHistoryDao;
import jp.co.groony.hm.dao.StepSendMgControlHistoryDao;
import jp.co.groony.hm.dto.AfterFollowMailSendDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.SendEnqControlDto;
import jp.co.groony.hm.dto.SendMailErrorInfoDto;
import jp.co.groony.hm.dto.SendMgControlDto;
import jp.co.groony.hm.dto.StepSendMailMagazineDto;
import jp.co.groony.hm.dto.StepSendMgControlHistoryDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.mail.GrMailReceiver;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;

/**
 * メール受信クラスのシステム階層スーパークラス
 * ※ジョイントメール機能での受信処理に特化しているので、他機能では使えません。
 * @author ootsubo
 *
 */
public class Hmma006ErrMailReceiver extends GrMailReceiver {

    private static Logger logger = Logger.getLogger(Hmma00601STask.class);

	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public HmProp hmProp;

	/**
	 * 顧客テーブルDAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * ステップメール配信先履歴テーブルDAO
	 */
	public StepSendMgControlHistoryDao stepSendMgControlHistoryDao;

	/**
	 * メルマガ配信管理テーブルDAO
	 */
	public SendMgControlDao sendMgControlDao;

	/**
	 * メルマガ配信メルマガDAO(S2コンポーネント)
	 */
	public SendMailMagazineDao sendMailMagazineDao;

	/**
	 * ステップメールDAO(S2コンポーネント)
	 */
	public StepSendMailMagazineDao stepSendMailMagazineDao;

	/**
	 * ステップメール履歴DAO(S2コンポーネント)
	 */
	public StepSendMailMagazineHistoryDao stepSendMailMagazineHistoryDao;

	/**
	 * アンケート配信管理テーブルDAO
	 */
	public SendEnqControlDao sendEnqControlDao;

	/**
	 * アンケート配信メルマガDAO(S2コンポーネント)
	 */
	public SendEnqueteDao sendEnqueteDao;

	/**
	 * アフターフォローメールDAO(S2コンポーネント)
	 */
	public AfterFollowMailDao afterFollowMailDao;

	/**
	 * アフターフォローメール送信リストDAO(S2コンポーネント)
	 */
	public AfterFollowMailSendDao afterFollowMailSendDao;

	/**
	 * 配信メールエラー情報DAO(S2コンポーネント)
	 */
	public SendMailErrorInfoDao sendMailErrorInfoDao;

	/**
	 * メール送信クラス(S2コンポーネント)
	 */
	public HmMailSender hmMailSender;

	/**
	 * 送信エラー内容
	 */
	private String deliveryStatus;

	/**
	 * コンストラクタ
	 * @param hmProp
	 */
	public Hmma006ErrMailReceiver() {
		super();

		// システム共通プロパティファイルのインスタンス生成
		this.hmProp = new HmProp();

	}

	/**
	 * 初期処理
	 *
	 */
	public void init() {

		this.smtpHost = this.hmCommonLogic.getStrParam( null, null, "smtp.address" );		// SMTPサーバアドレス
		this.pop3Host = this.hmCommonLogic.getStrParam( null, null, "pop3.address" );		// POP3サーバアドレス
		this.pop3Port = this.hmCommonLogic.getStrParam( null, null, "pop3.port" );		// POP3ポート
		this.pop3Account = this.hmCommonLogic.getStrParam( null, null, HmConst.HMMA006_ERR_MAIL_RECIVER_ACOUNT ); 										// POP3アカウント
		this.pop3Password = this.hmCommonLogic.getStrParam( null, null, HmConst.HMMA006_ERR_MAIL_RECIVER_ACOUNT_PASS );									// POP3パスワード
		this.pop3ConnectionTimeout =
			this.hmCommonLogic.getStrParam( null, null, "pop3.connection.timeout" );		// POP3コネクションタイムアウト
		this.pop3Timeout = this.hmCommonLogic.getStrParam( null, null, "pop3.timeout" );	// POP3タイムアウト
		this.authFlg = "true";																// 認証必要の有無
		this.rcvFolderName =
			this.hmCommonLogic.getStrParam( null, null, "pop3.rcv.folder.name" );			// POP3受信フォルダ名
		this.mailEncode = this.hmCommonLogic.getStrParam( null, null, "mail.encode" );	// 文字エンコード

		this.pop3sFlg = HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam( null, null, "pop3.using.pop3s"));	// POP3Sフラグ
		this.debugFlg = HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam( null, null, "Hmmk010HtbMailReceiver.debugflg" )) ? "true" : "false";	// デバッグの有無

		//本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

	}

	/**
	 *　添付ファイルの保存処理
	 * @throws MessagingException
	 * @throws IOException
	 *  ※「public」指定は、外部公開関数としてではなく、トランザクション単位とするため。
	 */
	public void attachmentPartProc( InputStream inputStream, String fileName, String cid )
	throws MessagingException, IOException {

		if( null != cid ) {
			cid = cid.toLowerCase();
		}

		String attachFileName = GrStr.convForSomeEncode( MimeUtility.decodeText( fileName ) );

		// 添付ファイルの保存処理　
		// ※同名ファイルがある場合は上書きされる。(上書きさせたくない場合は、editAttachFilename()を子クラスでオーバーライドで)
		InputStream inBuffer = null;
		String attachPath = "";
		if( true == GrStr.isBlank( cid ) ) {
			attachPath = this.editAttachFilename( attachFileName );
		} else {
			if( null != this.cidKeyFileHt ) {
				attachPath = this.cidKeyFileHt.get( cid );
			} else {
				attachPath = cid;
			}
		}

		//添付ファイルの内、以下のファイルのみ解析対象
		if (attachPath.indexOf(".eml") > 0) {

    		try{
    			inBuffer = new BufferedInputStream( inputStream );
    			MimeMessage message = new MimeMessage( null, inBuffer );
    			String[] mailAddress = message.getHeader( "To" );
    			String[] messageId = message.getHeader( "Message-ID" );

    			if (mailAddress != null && messageId != null
    					&& mailAddress.length > 0 && messageId.length > 0) {

					String serviceKbn = HmConst.SMEI_SERVICE_KBN_OTHER;

            	   	//配信エラーの許容数（この回数を超えた場合はメールを配信しない）
            	   	int limitErrCnt = this.hmCommonLogic.getIntegerParam( null, null, "err.mail.limit.count" );

            	   	boolean hitFlg = false;
            	   	//ステップメールの場合
            	   	StepSendMgControlHistoryDto stmcDto = stepSendMgControlHistoryDao.selectByMessageId(mailAddress[0], messageId[0]);
            	   	if (stmcDto != null) {
                		//メールアドレスごとにメール配信エラー回数を更新
                		kokyakuDao.updateErrCount(stmcDto.getCompanyCd(), mailAddress[0]);

                	   	KokyakuDto kDto = kokyakuDao.selectById( stmcDto.getCompanyCd(), stmcDto.getKokyakuCd() );
        				//配信ステータスの更新
        				//sendMgControlDao.updateSmcSendStatusByMessageId(HmConst.SMC_SEND_STATUS_UNKNOWN, mailAddress[0], messageId[0], HmConst.BATCH_SYSTEM_USERID);
        				stepSendMgControlHistoryDao.updateSmcSendStatusByMessageId(HmConst.SMC_SEND_STATUS_ERROR, mailAddress[0], messageId[0], HmConst.BATCH_SYSTEM_USERID);

            			//配信エラー回数が許容数を超えている
            			if (kDto != null && kDto.getKyaMailSendErrorCount() > limitErrCnt) {
            				kokyakuDao.updateMailFlg(kDto.getCompanyCd(), kDto.getKokyakuCd());
            			}

            			StepSendMailMagazineDto stepSendMailMagazineDto = this.stepSendMailMagazineDao.selectById(stmcDto.getCompanyCd(), stmcDto.getStmgNo());
            			//配信日時が最新のものなら、ステップメールのステータス、エラーカウントの更新
            			if (stmcDto.getStmgSendDatetime().equals(stepSendMailMagazineDto.getStmgSendDatetime())) {

                			//エラーカウントの更新
                			this.stepSendMailMagazineDao.updateInclimentSmgSendErrCnt(stmcDto.getCompanyCd(), stmcDto.getStmgNo());

            				//配信停止中で無ければステータス更新
            				if (!HmConst.SMG_SEND_STATUS_STOP.equals(stepSendMailMagazineDto.getStmgSendStatus())) {

                    			//[配信済み（エラーあり）]に更新
                    			this.stepSendMailMagazineDao.updateStmgSendStatus(stmcDto.getCompanyCd(), stmcDto.getStmgNo(), HmConst.SMG_SEND_STATUS_ERREND);
            				}
            			}

            			stepSendMailMagazineDto = null;

            			//対象履歴のステータス、エラーカウントの更新
            			this.stepSendMailMagazineHistoryDao.updateStatusStmgSendErrCnt(stmcDto.getCompanyCd(), stmcDto.getStmgNo(),
            					GrDate.timestampToStr(stmcDto.getStmgSendDatetime(), "yyyy/MM/dd HH:mm:ss" ),
            					HmConst.SMG_SEND_STATUS_ERREND, HmConst.BATCH_SYSTEM_USERID);

            			serviceKbn = HmConst.SMEI_SERVICE_KBN_STEP;
            			hitFlg = true;
            	   	}

            	   	//メルマガの場合
            	   	if (!hitFlg) {
                	   	SendMgControlDto smcDto = sendMgControlDao.selectByMessageId(mailAddress[0], messageId[0]);
                	   	if (smcDto != null) {
                    		//メールアドレスごとにメール配信エラー回数を更新
                    		kokyakuDao.updateErrCount(smcDto.getCompanyCd(), mailAddress[0]);

                    	   	KokyakuDto kDto = kokyakuDao.selectById( smcDto.getCompanyCd(), smcDto.getKokyakuCd() );
            				//配信ステータスの更新
            				//sendMgControlDao.updateSmcSendStatusByMessageId(HmConst.SMC_SEND_STATUS_UNKNOWN, mailAddress[0], messageId[0], HmConst.BATCH_SYSTEM_USERID);
            				sendMgControlDao.updateSmcSendStatusByMessageId(HmConst.SMC_SEND_STATUS_ERROR, mailAddress[0], messageId[0], HmConst.BATCH_SYSTEM_USERID);

                			//配信エラー回数が許容数を超えている
                			if (kDto != null && kDto.getKyaMailSendErrorCount() > limitErrCnt) {
                				kokyakuDao.updateMailFlg(kDto.getCompanyCd(), kDto.getKokyakuCd());
                			}

                			//[配信済み（エラーあり）]に更新
                			this.sendMailMagazineDao.updateSmgSendStatus(smcDto.getCompanyCd(), smcDto.getSmgNo(), HmConst.SMG_SEND_STATUS_ERREND);
                			//エラーカウントの更新
                			this.sendMailMagazineDao.updateInclimentSmgSendErrCnt(smcDto.getCompanyCd(), smcDto.getSmgNo());

                			serviceKbn = HmConst.SMEI_SERVICE_KBN_MG;
                			hitFlg = true;
                	   	}
            	   	}
            	   	//アンケートの場合
            	   	if (!hitFlg) {
                	   	SendEnqControlDto secDto = sendEnqControlDao.selectByMessageId(mailAddress[0], messageId[0]);
                	   	if (secDto != null) {
                    		//メールアドレスごとにメール配信エラー回数を更新
                    		kokyakuDao.updateErrCount(secDto.getCompanyCd(), mailAddress[0]);

                    	   	KokyakuDto kDto = kokyakuDao.selectById( secDto.getCompanyCd(), secDto.getKokyakuCd() );
            				//配信ステータスの更新
            				//sendEnqControlDao.updateSecSendStatusByMessageId(HmConst.SEC_SEND_STATUS_UNKNOWN, mailAddress[0], messageId[0], HmConst.BATCH_SYSTEM_USERID);
            				sendEnqControlDao.updateSecSendStatusByMessageId(HmConst.SEC_SEND_STATUS_ERROR, mailAddress[0], messageId[0], HmConst.BATCH_SYSTEM_USERID);

                			//配信エラー回数が許容数を超えている
                			if (kDto != null && kDto.getKyaMailSendErrorCount() > limitErrCnt) {
                				kokyakuDao.updateMailFlg(kDto.getCompanyCd(), kDto.getKokyakuCd());
                			}

                			//[配信済み（エラーあり）]に更新
                			this.sendEnqueteDao.updateSenqSendStatus(secDto.getCompanyCd(), secDto.getEnqNo(), HmConst.SMG_SEND_STATUS_ERREND);
                			//エラーカウントの更新
                			this.sendEnqueteDao.updateInclimentSenqSendErrCnt(secDto.getCompanyCd(), secDto.getEnqNo());

                			serviceKbn = HmConst.SMEI_SERVICE_KBN_ENQ;
                			hitFlg = true;
                	   	}
            	   	}
					//アフターフォローメールの場合
            	   	if (!hitFlg) {
    					AfterFollowMailSendDto afmsDto = this.afterFollowMailSendDao.selectByMessageId(mailAddress[0], messageId[0]);
    					if (afmsDto != null) {
    						//配信ステータスの更新
    						this.afterFollowMailSendDao.updateSendStatusByMessageId(HmConst.AFMS_SEND_STATUS_ERROR, mailAddress[0], messageId[0], HmConst.BATCH_SYSTEM_USERID);
    						//[配信済み（エラーあり）]に更新
    						this.afterFollowMailDao.updateSendStatus2(afmsDto.getCompanyCd(), afmsDto.getAfmNo(), HmConst.AFM_SEND_STATUS_ERREND, HmConst.BATCH_SYSTEM_USERID);
    						//エラーカウントの更新
    						this.afterFollowMailDao.updateInclimentSendErrCnt(afmsDto.getCompanyCd(), afmsDto.getAfmNo(), HmConst.BATCH_SYSTEM_USERID);

                			serviceKbn = HmConst.SMEI_SERVICE_KBN_AFM;
                			hitFlg = true;
    					}
            	   	}
					SendMailErrorInfoDto smeiDto = new SendMailErrorInfoDto();
					smeiDto.setMailAddress(mailAddress[0]);
					smeiDto.setMessageId(messageId[0]);
					smeiDto.setDeliveryStatusInfo(this.deliveryStatus);
					smeiDto.setServiceKbn(serviceKbn);
					smeiDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
					smeiDto.setRegDate(GrDate.getSysTimestamp());
					smeiDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
					smeiDto.setTimestamp(GrDate.getSysTimestamp());
					this.sendMailErrorInfoDao.insert(smeiDto);
					this.deliveryStatus = null;

    			} else {
					if (message.getContent() instanceof String ) this.deliveryStatus = (String)message.getContent();
				}

    			try {
					Thread.sleep(300);
				} catch (InterruptedException e) {
				}

    		} finally {
    			// BufferedInputStreamのクローズ
    			if( null != inBuffer ) {
    				inBuffer.close();
    			}
    		}
		}
	}

}
