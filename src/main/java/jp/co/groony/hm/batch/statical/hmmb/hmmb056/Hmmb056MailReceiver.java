/**
 * 
 */
package jp.co.groony.hm.batch.statical.hmmb.hmmb056;

import java.io.File;
import java.io.IOException;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.internet.ParseException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.BbsWriteDataDao;
import jp.co.groony.hm.dto.BbsWriteDataDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.mail.GrMailReceiver;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;

/**
 * メール受信クラスのシステム階層スーパークラス
 * ※ジョイントメール機能での受信処理に特化しているので、他機能では使えません。
 * @author ootsubo
 *
 */
public class Hmmb056MailReceiver extends GrMailReceiver {

	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;
	
	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public HmProp hmProp;
	/**
	 * メール送信クラス(S2コンポーネント)
	 */
	public HmMailSender hmMailSender;
	/**
	 * 掲示板コード
	 */
	public long bbsThreadCd; 
	/**
	 * カテゴリーコード
	 */
	public long bbsCategoryCd; 
	/**
	 * 会社コード
	 */
	public Integer companyCd;
	/**
	 * 投稿コード
	 */
	public long bbsWriteDataCd;
	/**
	 * 販促ユーザID
	 */
	public String haUserId;
	/**
	 * 掲示板投稿TBL DAO
	 */
	public BbsWriteDataDao bbsWriteDataDao;
	
	/**
	 * コンストラクタ
	 * @param hmProp
	 */
	public Hmmb056MailReceiver() {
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
		this.pop3Account = this.hmCommonLogic.getStrParam( null, null, "bbs.mail.img.account" );		// POP3アカウント
		this.pop3Password = this.hmCommonLogic.getStrParam( null, null, "bbs.mail.img.pass" );		// POP3パスワード
		this.pop3ConnectionTimeout = 
			this.hmCommonLogic.getStrParam( null, null, "pop3.connection.timeout" );		// POP3コネクションタイムアウト
		this.pop3Timeout = this.hmCommonLogic.getStrParam( null, null, "pop3.timeout" );	// POP3タイムアウト
		this.authFlg = "true";																// 認証必要の有無
		this.debugFlg = "false";															// デバッグの有無
		this.rcvFolderName = 
			this.hmCommonLogic.getStrParam( null, null, "pop3.rcv.folder.name" );			// POP3受信フォルダ名
		this.mailEncode = this.hmCommonLogic.getStrParam( null, null, "mail.encode" );	// 文字エンコード
		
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
		String sub[] =subj.split("/");
		
		
		// 掲示板コードの取得
		try {
			this.bbsThreadCd = Integer.parseInt(sub[0]);
		}catch (Exception e) {
			return;
		}
		// カテゴリーコードの取得
		try {
			this.bbsCategoryCd = Integer.parseInt(sub[1]);
		}catch (Exception e) {
			return;
		}
		// 会社コードの取得
		try {
			this.companyCd = Integer.parseInt(sub[2]);
		}catch (Exception e) {
			return;
		}
		// 投稿コードの取得
		try {
			this.bbsWriteDataCd = Integer.parseInt(sub[3]);
		}catch (Exception e) {
			return;
		}
		// 販促ユーザID
		this.haUserId = sub[4];
		
		
	}

	/**
	 *　添付ファイルフォルダ編集
	 *  ※業務子クラスで実装する。
	 */
	protected String editAttachFolder( String cid ) throws IOException {
        // 業務子クラスで実装する。
		this.attachfFolder =
			hmProp.rPropStr( "hm.data.rootdir" ) + 
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			this.companyCd + 
			File.separator +
			HmConst.USER_FOLDER_NAME + 
			File.separator +
			this.haUserId + 
			File.separator +
			HmConst.BBS_DATA_TEMP_FOLDER_NAME +
			File.separator +
			this.bbsCategoryCd + 
			File.separator +
			this.bbsThreadCd ; 
		return this.attachfFolder;
	}
	
	/**
	 *　添付ファイル名編集
	 *  ※業務子クラスで実装する。
	 */
	protected String editAttachFilename( String attachFileName ) 
	throws IOException, ParseException {
		String fileName = "fn" + GrStr.getRandomStr() + "image." + GrFile.getExtention(attachFileName);
		// 掲示板update
		this.updBbsWrite(fileName);
		return fileName;
	}
	
	/**
	 * 投稿の画像パスを更新
	 * @author shimajiri;2010/06/01
	 * @param fileName
	 */
	public void updBbsWrite(String fileName){
		
		BbsWriteDataDto bbsWriteDataDto = 
			this.bbsWriteDataDao.selectById(this.companyCd, this.bbsCategoryCd, this.bbsThreadCd, this.bbsWriteDataCd);

		bbsWriteDataDto.setBbsUploadImgPath(fileName);
		try{
			// 更新
			this.bbsWriteDataDao.update(bbsWriteDataDto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			this.exceptionPrint(e);
		}
	}
	
}
