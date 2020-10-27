/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma055;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 送信内容確認画面
 * @author shimajiri;2010/07/09
 *
 */
public class Hmma05506Page extends Hmma055Page{

	/*----------------------------------------------*/
	/* 画面遷移用変数								*/
	/*----------------------------------------------*/
	/**
	 * 新規ウィンドウパラメータ
	 * @author shimajiri;2010/07/09
	 */
	@SubapplicationScope
	public String newWinPara;
	
	/**
	 * メール返信＆送信先
	 * @author shimajiri;2010/07/08
	 */
	@SubapplicationScope
	public String goToAddress;
	
	/**
	 * 投稿日付
	 * @author shimajiri;2010/06/22
	 */
	@SubapplicationScope
	public String postingDate;

	/**
	 * 件名
	 * @author shimajiri;2010/06/22
	 */
	@SubapplicationScope
	public String subjectDisp;

	/**
	 * 本文
	 * @author shimajiri;2010/06/22
	 */
	@SubapplicationScope
	public String body;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 送信先
	 * @author shimajiri;2010/07/09
	 */
	@SubapplicationScope
	public String mailSenderAdd;

	/**
	 * Cc
	 * @author shimajiri;2010/07/15
	 */
	@SubapplicationScope
	public String carbonCopyAdd;

	/**
	 * Bcc
	 * @author shimajiri;2010/07/15
	 */
	@SubapplicationScope
	public String brankCarbonCopyAdd;

	/**
	 * 件名
	 * @author shimajiri;2010/07/09
	 */
	@PageScope
	public String sendSubject;

	/**
	 * 本文
	 * @author shimajiri;2010/07/09
	 */
	@PageScope
	public String smdBodyText;

	/**
	 * 添付ファイル名リストインデックス
	 * @author shimajiri;2010/07/09
	 */
	public int attachFileNameIndex;

	/**
	 * 添付ファイル名リスト
	 * @author shimajiri;2010/07/09
	 */
	@PageScope
	public List<String> attachFileNameItems;

	/**
	 * 添付ファイル名
	 * @author shimajiri;2010/07/09
	 */
	public String attachFileName;

	
	/**
	 * 選択された添付ファイルのリスト内インデックス
	 */
	public int selAttachIdx;
	
	/**
	 * 添付ファイル名ハッシュテーブル
	 */
	@SubapplicationScope
	public Hashtable<String, Integer> attachFileNameHt;

	/**
	 * 画面閉じるフラグ
	 * @author shimajiri;2010/07/10
	 */
	public boolean closeFlg;
	
	/*----------------------------------------------*/
	/* 本文（ＨＴＭＬ形式）							*/
	/*----------------------------------------------*/
	/**
	 * 一時メール内容（書式HTML用）
	 * @author shimajiri;2010/07/14
	 */
	@SubapplicationScope
	public String smdBodyHtml;
	
	/**
	 * HTMLで使用している画像ファイルの物理パス
	 */
	@PageScope
	public List<String> htmlImgFileList;

	/*----------------------------------------------*/
	/* 画面遷移用パラメータ							*/
	/*----------------------------------------------*/
	/**
	 * 送信先
	 * @author shimajiri;2010/07/10
	 */
	@SubapplicationScope
	public String mailSenderAddPara;
	
	/**
	 * 返信元のMessageId(複数になっている時あり\nで区切られている)
	 * @author shimajiri;2010/07/11
	 */
	@SubapplicationScope
	public String referencesId;

	/**
	 * 送信形式パラメータ
	 * @author shimajiri;2010/07/14
	 */
	@SubapplicationScope
	public String bodyTypePara;

	/**
	 * 返信元のInReplyTo(必ず1個)
	 * @author shimajiri;2010/08/20
	 */
	@SubapplicationScope
	public String inReplyTo;

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public Hmma05506Logic hmma05506Logic;
	
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/07/09
	 * @return
	 */
	public Class initialize() {
		this.closeFlg = false;
		this.mailSenderAdd = this.mailSenderAddPara;
		this.smdBodyText = this.smdBodyText != null ? "<pre>" + this.smdBodyText + "</pre>" :"";
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/07/09
	 * @return
	 */
	public Class prerender() {
		return null;
	}
	
	/**
	 * 送信
	 * @author shimajiri;2010/07/09
	 * @return
	 */
	public Class doSendingMail() throws IOException{
		if(this.bodyTypePara.equals("1")){
			this.hmma05506Logic.senderMailText(this);
		}else{
			
			this.hmma05506Logic.senderMailHtml(this);
		}
		
		this.bodyTypePara = "1";
		this.closeFlg = true;
		return null;
	}
	
	/**
	 * 戻る
	 * @author shimajiri;2010/07/10
	 * @return
	 */
	public Class doHmma05505(){
		return Hmma05505Page.class;
	}
	
	
	/**
	 * 添付ファイルダウンロード処理
	 * @throws IOException
	 */
	public Class doAttachProc() throws IOException {
		
		this.selAttachIdx = this.attachFileNameIndex;
		
		if( null == this.attachFileNameItems ||
				0 >= this.attachFileNameItems.size() ) {
			throw new SRuntimeException( "Iapp1168" );
		}
		
		String fileName = this.attachFileNameItems.get( this.selAttachIdx );
		
		if( null == this.attachFileNameHt || 0 == this.attachFileNameHt.size() ) {
			throw new SRuntimeException( "Iapp1168" );
		}
		
		Integer idx = this.attachFileNameHt.get( fileName );
		
		String attachFilePath = 
    		this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + 
    		File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			this.hansokuUserDto.getCompanyCd() + 
			File.separator +
			HmConst.USER_FOLDER_NAME + 
			File.separator +
			this.hansokuUserDto.getHaUserDataDir() + 
			File.separator +
			HmConst.SMD_TEMP_FOLDER_NAME + 
			File.separator +
			idx;
		
		try {
			File fileToDownload = new File( attachFilePath + File.separator + fileName );
			new FileInputStream( fileToDownload );
		} catch( FileNotFoundException e ) {
			throw new SRuntimeException( "Iapp1168" );
		}
		
		this.dlFile( fileName, attachFilePath );
		
		return null;
	}
	
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 添付ファイル一覧のオンクリックイベント
	 * @author shimajiri;2010/07/09
	 * @return
	 */
	public String getattachProcLinksOnclick() {
		return 	"linkSubmit('hmma05505Form:attachFileNameItems:" + this.attachFileNameIndex + ":doAttachProc');";
	}

	/**
	 * 添付ファイル削除ボタンクリックイベント
	 * @author shimajiri;2010/07/063
	 * @return
	 */
	public String getDoDelAttachLinksOnclick() {
		
		return 	"linkSubmit('hmma05505Form:attachFileNameItems:" + this.attachFileNameIndex + ":doDelAttach');";
	}
	
	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/
	/**
	* HMMA用のレイアウトHTML指定
	* @author shimajiri;2010/06/05
	* @return
	*/
	public String getLayout(){
		return HmConst.HMMA_LAYOUT_HTML;
//		return null;
	}

}
