/**
 *
 */
package jp.co.groony.hm;

import java.io.IOException;
import java.net.InetAddress;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

import javax.mail.Address;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.SendFailedException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import jp.co.groony.hm.dao.SendMailHistoryDao;
import jp.co.groony.hm.dto.ListUnsubscribeParameterDto;
import jp.co.groony.hm.dto.SendMailHistoryDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.mail.GrAuthentication;
import jp.co.groony.mail.GrMailSender;
import jp.co.groony.util.GrAes;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.framework.exception.SRuntimeException;

/**
 * メール送信クラスのシステム階層スーパークラス
 * @author ootsubo
 *
 */
public class HmMailSender extends GrMailSender {

	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * SendFailedをthrowするか否か
	 */
	private boolean notThrowSendFailed;

	/**
	 * コンストラクタ
	 * @param hmProp
	 */
	public HmMailSender() {
		super();
	}

	/**
	 * 送信内容設定(List-Unsubscribeヘッダ情報付与版)
	 * @param subject			件名
	 * @param body				内容
	 * @param sendTo			宛先(TO)※1件だけのアドレスを指定する。このアドレスでList-Unsubscribeヘッダ用の個人特定情報も作成する。
	 * @param sendFrom			送信者アドレス
	 * @param sendName			送信者名
	 * @param attachFileList	添付ファイルパスリスト[絶対パス]
	 * @param htmlImgFileList	HTMLで使用する画像ファイルパスリスト[絶対パス]
	 * @param envelopeFrom		envelope-fromアドレス
	 * @param lupCompanyCd		会社コード(List-Unsubscribeヘッダ個人特定情報用)
	 * @param lupKokyakuCd		顧客コード(List-Unsubscribeヘッダ個人特定情報用)
	 * @param mailType			メール種別(英小文字2文字、HmConst.LIST_UNSUBSCRIBE_MAILTYPE_XXを使用する)
	 * @param aesKey			AES暗号化キー文字列
	 * @throws Exception
	 */
	public void setSendMailInfoWithListUnsubscribe(
			String subject,
			String body,
			String sendTo,
			String sendFrom,
			String sendName,
			List<String> attachFileList,
			List<String> htmlImgFileList,
			String envelopeFrom,
			Integer lupCompanyCd,
			Integer lupKokyakuCd,
			String mailType,
			String aesKey) throws Exception {
		// メールヘッダ情報は既存のGrMailSender.setSendMailInfo(Cc/Bcc指定なし)で設定する
		List<String> localSendToList = new ArrayList<String>();
		localSendToList.add(sendTo);
		super.setSendMailInfo(subject, body, localSendToList, null, null, sendFrom, sendName, attachFileList, htmlImgFileList, envelopeFrom);

		// sendToで指定した宛先専用のList-Unsubscribeヘッダ情報を作成し設定する
		ListUnsubscribeParameterDto lupDto = ListUnsubscribeParameterDto.createLupDtoWithParameters(lupCompanyCd, lupKokyakuCd, mailType, sendTo);
		String plainParam = lupDto.getSubscriberIdentificationParamaterString();
		String encryptedParam = GrAes.encrypt(plainParam, GrAes.createKey(aesKey));
		// 暗号化文字列はBase64Encoderによって改行文字が付与されてしまうので除去する
		encryptedParam = encryptedParam.replaceAll("\\r|\\n", "");
		// Base64エンコード後の文字列には、"+"、"/"、"="が含まれるためURLエンコードする
		encryptedParam = URLEncoder.encode(encryptedParam, "UTF-8");
		String listUnsubscribeHeaderString = this.hmCommonLogic.buildListUnsubscribeHeaderString(encryptedParam);
		setListUnsubscribeHeaderParam(listUnsubscribeHeaderString);
	}

	/**
	 * メール送信実行メソッド（携帯メール送信用メソッド）
	 * @throws Exception
	 *
	 */
	public void sendSimpleMail() {

		try {

			// 現在のシステムプロパティを決定
			// 11/02/08 Systemプロパティを書き換えると、
			// 複数のアカウントを処理するJVMではメールの設定が上書きされる為、newするよう修正。
//			Properties props = System.getProperties();
			Properties props = new Properties( System.getProperties() );

			// SMTPサーバーのアドレスを指定
			props.setProperty( "mail.smtp.host", this.smtpAddress );
			// SMTPポート
			props.setProperty( "mail.smtp.port" , GrStr.isBlank( this.smtpPort ) == true ? SMTP_PORT_DEFAULT : this.smtpPort );
			// デバッグの有無
			props.setProperty( "mail.debug", this.debugFlg );
			// 認証を行うかどうか
			props.setProperty( "mail.smtp.auth", this.authFlg );
			if( true == this.smtpsFlg ) {
				props.setProperty( "mail.smtp.starttls.enable", "true" );
				//証明書の検証をスキップ
				props.put("mail.smtp.socketFactory.class", "jp.co.groony.mail.CustomSocketFactory");
			} else {
				props.setProperty( "mail.smtp.starttls.enable", "" );
			}
			// MAILコマンドのパラメタ(envelope-from)に使われるアドレス。JavaMail 1.1.2以前は"mail.smtp.user"。
			if( false == GrStr.isBlank( this.envelopeFrom ) ) {
				props.setProperty( "mail.smtp.from", this.envelopeFrom );
			} else {
				props.setProperty( "mail.smtp.from", "" );
			}
			// セッションオブジェクトの取得
			Session session;
			if( "true".equals( this.authFlg ) ) {
			    session = Session.getInstance(
			    		props,
			    		new GrAuthentication( this.smtpId, this.smtpPass ) );
			} else {
				session = Session.getDefaultInstance( props, null );
			}

			// タイムアウト時間設定
			if( true == GrStr.isBlank( this.smtpTimeout ) ) {
				props.setProperty("mail.smtp.connectiontimeout", "30000");
			} else {
				props.setProperty("mail.smtp.connectiontimeout", this.smtpConnectionTimeout);
			}
			if( true == GrStr.isBlank( this.smtpTimeout ) ) {
				props.setProperty("mail.smtp.timeout", "30000");
			} else {
				props.setProperty("mail.smtp.timeout", this.smtpTimeout);
			}

			// メッセージオブジェクト
			MimeMessage mimeMessage = new MimeMessage( session );

			// 送信元メールアドレスを指定
			mimeMessage.setFrom( new InternetAddress( this.sendFrom, encodeWordJIS( this.sendName ), this.mailEncode ) );
			// 送信先メールアドレスを指定
			// TO
			if( null != this.sendToList ) {
				mimeMessage.setRecipients(
						Message.RecipientType.TO,
						this.sendToList
						);
			}

			// 送信日付を指定
			mimeMessage.setSentDate( GrDate.getSysDate() );

			// メールのタイトルを指定
			mimeMessage.setSubject( encodeWordJIS( this.subject ), this.mailEncode );

			setTextContent( mimeMessage, this.body );

			// 送信
			Transport.send(mimeMessage);

		} catch( SendFailedException e ) {
			this.errorSendFailed(e);
		} catch( MessagingException me ) {
			this.error(me);
		} catch( Exception ex ) {
			this.error(ex);
		}

	}

	/**
	 * 送信内容設定
	 * @param subject		件名
	 * @param body			内容
	 * @param sendToList	宛先(TO)
	 * @param sendCcList	宛先(CC)
	 * @param sendBccList	宛先(BCC)
	 * @param sendFrom		送信者アドレス
	 * @param sendName		送信者名
	 * @param attachFile	添付ファイルパス[絶対パス]
	 * @param debugFlg		デバッグの有無
	 * @param authFlg		認証必要の有無
	 * @param inReplyTo		返信情報()
	 * @param references	返信情報()
	 */
	public void setSendMailInfo
	( String subject, String body, List<String> sendToList, List<String> sendCcList, List<String> sendBccList,
			String sendFrom, String sendName, List<String> attachFileList, List<String> htmlImgFileList, boolean confirmOpenFlg,
			String inReplyTo, String references) {

		//メールをShift_JIS, EUC_JP, ISO-2022-jpで送信する場合は、convForUni2Sjis()をかます必要があります。
		// 09/06/15 ootsubo 特殊記号対応のコード変換を行うタイミングを変更
//		this.subject = GrStr.convForUni2Sjis(subject);
		this.subject = subject;
		// ↓javamailのバグで本文の終りが2バイト文字だと、余計な文字が勝手に付加されてしまう場合があるので、
		// 　末尾に半角スペースを入れて回避する。
		// 09/06/15 ootsubo 特殊記号対応のコード変換を行うタイミングを変更
//		this.body = GrStr.convForUni2Sjis(body) + " ";
		this.body = body + " ";
		if( null != sendToList ) {
			this.sendToList = this.getAddressArray( sendToList );
		}
		if( null != sendCcList ) {
			this.sendCcList = this.getAddressArray( sendCcList );
		}
		if( null != sendBccList ) {
			this.sendBccList = this.getAddressArray( sendBccList );
		}
		this.sendFrom = sendFrom;
		// 09/06/15 ootsubo 特殊記号対応のコード変換を行うタイミングを変更
//		this.sendName = GrStr.convForUni2Sjis(sendName);
		this.sendName = sendName;
		this.attachFileList = attachFileList;
		this.htmlImgFileList = htmlImgFileList;
		this.confirmOpenFlg = confirmOpenFlg;

		// 2010/08/20 shimajiri 返信時のヘッダ情報
		this.inReplyTo = inReplyTo;
		this.references = references;
	}

	/**
	 * SMTPサーバ情報設定
	 *
	 */
	public void setSmtpSvrInfo() {
		// デフォルト値としてプロパティからサーバ情報を取得
		try {
			InetAddress local = InetAddress.getLocalHost();
			this.hostName = local.getHostName();	// 自ホスト名 10/09/29 ootsubo 追加
		} catch( UnknownHostException e ) {
			this.exceptionPrint( e );
		}
		this.smtpAddress = this.hmCommonLogic.getStrParam(null, null, "smtp.address");	// SMTPサーバアドレス
		this.smtpId = this.hmCommonLogic.getStrParam(null, null, "smtp.id");				// サーバ認証ID
		this.smtpPass = this.hmCommonLogic.getStrParam(null, null, "smtp.pass");			// サーバ認証パスワード
		this.mailEncode = this.hmCommonLogic.getStrParam(null, null, "mail.encode");		// 文字エンコード
		// 10/01/28 ootsubo ↓変更
		this.authFlg = this.hmCommonLogic.getStrParam(null, null, "smtp.auth");			// 認証必要の有無
		this.debugFlg = "false";															// デバッグの有無
		this.contentType = HmConst.CONTENT_TYPE_PLAIN;
		this.smtpTimeout = this.hmCommonLogic.getStrParam(null, null, "smtp.timeout");
		this.smtpConnectionTimeout = this.hmCommonLogic.getStrParam(null, null, "smtp.connection.timeout");
		this.smtpPort = this.hmCommonLogic.getStrParam(null, null, "smtp.port");			// ポート番号
		// STARTTLS
		String starttls = this.hmCommonLogic.getStrParam(null, null, "smtp.starttls");
		if (starttls == null || "false".equals(starttls)) {
			this.smtpsFlg = false;
		} else {
			this.smtpsFlg = true;
		}

		return;
	}

	/**
	 * SMTPサーバ情報設定
	 *
	 */
	public void setSmtpSvrInfo( String smtpAddress, String smtpId, String smtpPass, String smtpPort, String authFlg, String contentType, boolean smtpsFlg ) {
		// デフォルト値としてプロパティからサーバ情報を取得
		try {
			InetAddress local = InetAddress.getLocalHost();
			this.hostName = local.getHostName();	// 自ホスト名 10/09/29 ootsubo 追加
		} catch( UnknownHostException e ) {
			this.exceptionPrint( e );
		}
		if( true == GrStr.isBlank( this.hostName ) ) {
			try {
				HmProp hmProp = new HmProp();
				this.hostName = hmProp.rPropStr( HmConst.HM_HOST_NAME );
			} catch( IOException e ) {
				this.exceptionPrint( e );
			}
		}
		if( null == smtpAddress ) {
			this.smtpAddress = this.hmCommonLogic.getStrParam(null, null, "smtp.address");	// SMTPサーバアドレス
		} else {
			this.smtpAddress = smtpAddress;
		}
		if( null == smtpId ) {
			this.smtpId = this.hmCommonLogic.getStrParam(null, null, "smtp.id");				// サーバ認証ID
		} else {
			this.smtpId = smtpId;
		}
		if( null == smtpPass ) {
			this.smtpPass = this.hmCommonLogic.getStrParam(null, null, "smtp.pass");			// サーバ認証パスワード
		} else {
			this.smtpPass = smtpPass;
		}
		if( null == smtpPort ) {
			this.smtpPort = this.hmCommonLogic.getStrParam(null, null, "smtp.port");			// SMTPポート
		} else {
			this.smtpPort = smtpPort;
		}
		this.mailEncode = this.hmCommonLogic.getStrParam(null, null, "mail.encode");			// 文字エンコード
		this.authFlg = authFlg;																	// 認証必要の有無
		this.debugFlg = "false";																// デバッグの有無
		this.contentType = contentType;
		this.smtpsFlg = smtpsFlg;

		return;
	}



	/**
	 * SMTPサーバ情報設定
	 * @param smtpAddress	SMTPサーバアドレス
	 * @param smtpId		SMTPサーバ認証ID
	 * @param smtpPass		SMTPサーバ認証パスワード
	 * @param mailEncode	文字エンコード
	 */
	public void setSmtpSvrInfo
	( String smtpAddress, String smtpId, String smtpPass, String mailEncode, String authFlg, String debugFlg, String contentType, String smtpPort, boolean smtpsFlg) {

		super.setSmtpSvrInfo(smtpAddress, smtpId, smtpPass, mailEncode, authFlg, debugFlg, contentType, smtpPort, smtpsFlg);

		this.smtpTimeout = this.hmCommonLogic.getStrParam(null, null, "smtp.timeout");
		this.smtpConnectionTimeout = this.hmCommonLogic.getStrParam(null, null, "smtp.connection.timeout");

	}

	/**
	 * エラーメッセージ表示
	 * @throws
	 *
	 */
	private static Logger logger = Logger.getLogger(HmMailSender.class);
	protected void error(Exception e) {
		this.exceptionPrint( e );
		Object[] args = { "アカウント情報が正しく設定されているか確認してください。" };
		throw new SRuntimeException("Eapp0011",args);
	}

	/**
	 * エラーメッセージ表示
	 *
	 */
	protected void errorSendFailed( SendFailedException e  ) {
		this.exceptionPrint( e );

		if( true == this.notThrowSendFailed ) {
			return;
		}

		//552 Too much mail data.
		String errMsg = e.getMessage();
		//552は他のエラーでも使われているからメッセージで判断
		if (errMsg != null && errMsg.indexOf("Too much mail data.") > 0) {
			throw new SRuntimeException("Eapp0043");
		}

		// 無効なアドレス
		String invalidAddress = "";
		if( null != e.getInvalidAddresses() && 0 < e.getInvalidAddresses().length ) {
			for( Address address : e.getInvalidAddresses() ) {
				InternetAddress internetAddress = (InternetAddress)address;
				invalidAddress += true == GrStr.isBlank( invalidAddress ) ? internetAddress.getAddress() : "、" + internetAddress.getAddress();
			}
		}
		// 有効だけど送信できなかったアドレス。
		String validUnsentAddress = "";
		if( null != e.getValidUnsentAddresses() && 0 < e.getValidUnsentAddresses().length ) {
			for( Address address : e.getValidUnsentAddresses() ) {
				InternetAddress internetAddress = (InternetAddress)address;
				validUnsentAddress += true == GrStr.isBlank( validUnsentAddress ) ? internetAddress.getAddress() : "、" + internetAddress.getAddress();
			}
		}
		// 送信出来たアドレス
		String validSentAddress = "";
		if( null != e.getValidSentAddresses() && 0 < e.getValidSentAddresses().length ) {
			for( Address address : e.getValidSentAddresses() ) {
				InternetAddress internetAddress = (InternetAddress)address;
				validSentAddress += true == GrStr.isBlank( validSentAddress ) ? internetAddress.getAddress() : "、" + internetAddress.getAddress();
			}
		}

		String errorMessage = "";
		if( false == GrStr.isBlank( invalidAddress ) ) {
			errorMessage = "<br/>無効なアドレス：[" + invalidAddress + "]";
		}
		if( false == GrStr.isBlank( validUnsentAddress ) ) {
			errorMessage += "<br/>有効だが送信できなかったアドレス：[" + validUnsentAddress + "]";
		}
		if( false == GrStr.isBlank( validSentAddress ) ) {
			errorMessage += "<br/>送信に成功したアドレス：[" + validSentAddress + "]";
		}
		Object[] args = { errorMessage };
		throw new SRuntimeException("Eapp0030",args);
	}

	/**
     * 例外ログ出力
     */
    private void exceptionPrint( Exception e ){
    	logger.error("############################################################");
    	logger.error(e);
        StackTraceElement elements[] = e.getStackTrace();
        for (int i=0, n=elements.length; i<n; i++) {
        	logger.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                elements[i].getMethodName()+"()");
        }
        logger.error("############################################################");
    }

	/**
	 * @param notThrowSendFailed 設定する notThrowSendFailed
	 */
	public void setNotThrowSendFailed(boolean notThrowSendFailed) {
		this.notThrowSendFailed = notThrowSendFailed;
	}

	/**
	 * メール送信履歴登録
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param user
	 * @param smhDao
	 */
	public void addHistory(String className, Integer companyCd, Integer officeCd, String user, SendMailHistoryDao smhDao) {
		try {
			SendMailHistoryDto smhDto = new SendMailHistoryDto();

			//会社コード
			smhDto.setCompanyCd(companyCd);
			//店舗コード
			smhDto.setOfficeCd(officeCd);
			//件名
			if(this.subject!=null)smhDto.setSubject(GrStr.headStrings(this.subject,200));
			//内容
			if(this.body!=null)smhDto.setBody(GrStr.headStrings(this.body,22000));
			//宛先(TO)
			if(this.sendToList!=null)smhDto.setSendToList(GrStr.headStrings(Arrays.toString(this.sendToList),1000));
			//宛先(CC)
			if(this.sendCcList!=null)smhDto.setSendCcList(GrStr.headStrings(Arrays.toString(this.sendCcList),1000));
			//宛先(BCC)
			if(this.sendBccList!=null)smhDto.setSendBccList(GrStr.headStrings(Arrays.toString(this.sendBccList),1000));
			//送信者アドレス
			if(this.sendFrom!=null)smhDto.setSendFrom(GrStr.headStrings(this.sendFrom,200));
			//送信者名
			if(this.sendName!=null)smhDto.setSendName(GrStr.headStrings(this.sendName,200));
			//添付ファイルパスリスト
			if(this.attachFileList != null)smhDto.setAttachFileList(GrStr.headStrings(this.attachFileList.toString(),1000));
			//envelope-from アドレス
			if(this.envelopeFrom != null)smhDto.setEnvelopeFrom(GrStr.headStrings(this.envelopeFrom,200));
			//クラス名
			if(className != null)smhDto.setClassName(GrStr.headStrings(className,200));
			//登録ユーザ
			smhDto.setRegUser(user);
			//更新ユーザ
			smhDto.setRegDate(GrDate.getSysTimestamp());
			//更新ユーザ
			smhDto.setUpdUser(user);
			//更新日付
			smhDto.setTimestamp(GrDate.getSysTimestamp());

			smhDao.insert(smhDto);

		} catch(Exception e) {
			HmMailSender.logger.warn("メール送信履歴登録", e);
		}
	}
}
