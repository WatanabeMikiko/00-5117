/**
 * 
 */
package jp.co.groony.hm.web.hmmk.hmmk005;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * モバイル－ご意見ご要望送信　ページ
 * 
 * 
 * @author fukuie
 *
 */
public class Hmmk00501Page extends HmmkPage {
	
	
/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/	
    
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
		
	/**
	 * 本文
	 */
	@SubapplicationScope
	public String smgText;
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * セッションID
	 */
	@PageScope
	public String sessionid;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmmk00501Logic hmmk00501Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 * @throws Exception 
	 */
	public Class initialize() throws Exception {
	
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		this.addUrlParam();
		
		return null;
	}
	
	/**
	 * メール送信
	 * @throws IOException 
	 */
	@TakeOver(type = TakeOverType.NEVER)
	public Class doSmgSend() throws IOException{
		
		//送信
		this.hmmk00501Logic.sendMail(this);
		
		return Hmmk00502Page.class;
	}
	
	/**
	 * メール修正
	 * @throws IOException 
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgText")
	public Class doChange() throws IOException{
		
		return Hmmk00500Page.class;
	}

	/**
	 * 改行コードを<BR/>に置換して表示
	 * @return
	 */
	public String getSmgTextDisp(){
		return GrStr.newlineToBrtag(this.smgText);
	}
	
	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMK_LAYOUT_HTML;
	}
	
}
