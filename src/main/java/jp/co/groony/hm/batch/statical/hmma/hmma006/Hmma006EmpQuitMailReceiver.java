/**
 *
 */
package jp.co.groony.hm.batch.statical.hmma.hmma006;

import java.io.IOException;

import javax.mail.Message;
import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.MgKariKokyakuDao;
import jp.co.groony.hm.dao.MgReaderByformDao;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.mail.GrMailReceiver;

/**
 * メール受信クラスのシステム階層スーパークラス
 * ※ジョイントメール機能での受信処理に特化しているので、他機能では使えません。
 * @author ootsubo
 *
 */
public class Hmma006EmpQuitMailReceiver extends GrMailReceiver {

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
	 * メルマガ購読顧客TBL DAO
	 */
	public MgReaderByformDao mgReaderByformDao;

	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;
	/**
	 *
	 */
	public MgKariKokyakuDao mgKariKokyakuDao;
	/**
	 * メール送信クラス(S2コンポーネント)
	 */
	public HmMailSender hmMailSender;

	/**
	 * コンストラクタ
	 * @param hmProp
	 */
	public Hmma006EmpQuitMailReceiver() {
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
		this.pop3Account = this.hmCommonLogic.getStrParam( null, null, HmConst.HMMA006_EMP_QUIT_MAIL_RECIVER_ACOUNT ); 										// POP3アカウント
		this.pop3Password = this.hmCommonLogic.getStrParam( null, null, HmConst.HMMA006_EMP_QUIT_MAIL_RECIVER_ACOUNT_PASS );									// POP3パスワード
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
	 *　メッセージ処理
	 *  ※業務子クラスで実装する。
	 *  (メッセージコンテンツ処理メソッド事足りるので必要ないと思われるメソッド)
	 */
	protected void messageProc( Message message )
	throws MessagingException, IOException {

		this.subjectInfo( message );
		String subj = this.getSubject();
		Integer companyCd;
		Integer mgNo;

		//会社コードの取得
		try {
			companyCd = Integer.parseInt(subj.substring(0, subj.indexOf("-")));
		}catch (Exception e) {
			return;
		}
		//メルマガＮｏの取得
		try {
			mgNo = Integer.parseInt(subj.substring(subj.indexOf("-")+1, subj.length()));
		}catch (Exception e) {
			return;
		}

	   	this.fromInfo( message );
	   	String rmdFromAdd = this.getFromAdd();

		//宛先メールアドレスが取れなければ終了
		if ("no address".equals(rmdFromAdd)) {
			return;
		}

		//本登録済みかチェックする
		if(!this.mailMagazineLogic.isMgHonRegist(companyCd, mgNo, rmdFromAdd)){
			return;
		}

		//購読解除
		this.mailMagazineLogic.mgRegistCancel(companyCd, mgNo, rmdFromAdd);

		//購読解除メール送信
		this.mailMagazineLogic.sendRegistCancelMail(companyCd, mgNo, rmdFromAdd);

	}

}
