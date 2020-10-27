/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.File;
import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * メール ヘッダ情報表示画面
 * @author ootsubo
 *
 */
public class Hmma01629Page extends Hmma016Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01629Logic hmma01629Logic;
	
	/**
	 * ヘッダ情報
	 */
	@PageScope
	public String headText;
	
	/**
	 * 受信・送信データ毎のディレクトリ名
	 * rec or send 
	 */
	@PageScope
	public String rsDir;
	
/*----------------------------------------------*/
/* 前画面保持項目								*/
/*----------------------------------------------*/
	/**
	 * 日時
	 */
	@SubapplicationScope
	public String mdDateDisp;
	
	/**
	 * 件名
	 */
	@SubapplicationScope
	public String subjectDisp;
	
	/**
	 * 宛先(TO)情報
	 * (「アドレス【名称】」の形式)
	 */
	@SubapplicationScope
	public String toInfoDisp;
	
	/**
	 * 宛先(CC)情報
	 * (「アドレス【名称】」の形式)
	 */
	@SubapplicationScope
	public String ccInfoDisp;
	
	/**
	 * 宛先(BCC)情報
	 * (「アドレス【名称】」の形式)
	 */
	@SubapplicationScope
	public String bccInfoDisp;
	
	/**
	 * 差出人名
	 */
	@SubapplicationScope
	public String fromNameDisp;

	/**
	 * 差出人アドレス
	 */
	@SubapplicationScope
	public String fromAddressDisp;
	
	/**
	 * 添付ファイル名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileNameItems;
	
	/**
	 * 添付ファイル名
	 */
	@SubapplicationScope
	public String attachFileName;
	
	/**
	 * 本文(表示用)
	 */
	@SubapplicationScope
	public String bodyDisp;
	
	/**
	 * 本文(元の文字列)
	 */
	@SubapplicationScope
	public String body;
	
	/**
	 * 送信者のアプリNO
	 * 返信・転送時に送信画面で使用する
	 */
	@SubapplicationScope
	public Integer initSendMpaNo;
	
	/**
	 * TO
	 * 返信・転送時に送信画面で使用する
	 */
	@SubapplicationScope
	public String mtToAddress;
	
	/**
	 * 件名
	 * 返信・転送時に送信画面で使用する
	 */
	@SubapplicationScope
	public String subject;
	
	/**
	 * 本文
	 * 返信・転送時に送信画面で使用する
	 */
	@SubapplicationScope
	public String smdText;
	
	/**
	 * 転送フラグ
	 * 転送時に送信画面で使用する
	 */
	@SubapplicationScope
	public boolean fwFlg;
	
	/**
	 * 返信フラグ
	 * 返信時に送信画面で使用する
	 */
	@SubapplicationScope
	public boolean reFlg;
	
	/**
	 * 画面に表示するメッセージID
	 */
	@SubapplicationScope
	public String messageId;
	
	/**
	 * ヘッダ情報ファイル パス
	 */
	@SubapplicationScope
	public String headTextPath;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws IOException {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		Integer mailNoTemp = (Integer)this.session.getAttribute( MAIL_NO_SAVE_01600 );
		if( null != mailNoTemp ) {
			this.mailNo = mailNoTemp;
		}
		
		MailDataDto mdDto = null;
		
		if( 0 <= this.rsDir.indexOf( HmConst.RECV_MAIL_FOLDER_NAME ) ) {
			 
			mdDto = 
				this.hmma01629Logic.getMailData(
					this.hansokuUserDto.getCompanyCd(), this.mailNo, false );
			
		} else if( 0 <= this.rsDir.indexOf( HmConst.SEND_MAIL_FOLDER_NAME ) ) {
			
			mdDto = 
				this.hmma01629Logic.getMailData( 
						this.hansokuUserDto.getCompanyCd(), this.mailNo, true );
		}
		
		if( null == mdDto ) {
			return null;
		}
		
		String headerFilePath = 
    		this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator + 
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			mdDto.getMpaNo() +
    		File.separator +
    		mdDto.getMpfNo() +
    		File.separator + 
    		this.rsDir + 
    		File.separator + 
    		this.mailNo +
    		File.separator +
    		HmConst.RECV_MAIL_HEADER_FILE_NAME + this.mailNo + ".txt";
		
		this.headText = GrFile.getTextFile( headerFilePath, "utf-8" );
		
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		return null;
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		return null;
	}
		
}
