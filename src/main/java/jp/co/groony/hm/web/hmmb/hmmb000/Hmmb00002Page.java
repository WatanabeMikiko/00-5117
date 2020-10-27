/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb000;

import java.io.IOException;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmmb.HmmbPage;

/**
 * 簡単ログイン設定画面
 * @author shimajiri
 * Date:2010/04/08
 */
public class Hmmb00002Page extends HmmbPage {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 簡単ログイン情報の登録あるなしフラグ
	 */
	public boolean simpleLoginFlg;
	/**
	 * 
	 */
	public boolean insMobFlg;
	/**
	 * 
	 */
	public boolean delMobFlg;


	/*----------------------------------------------*/
	/* 画面ロジック									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public Hmmb00002Logic hmmb00002Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri
	 * @return
	 */
	public Class initialize() {
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri
	 * @return
	 */
	public Class prerender() {
		// 登録
		this.insMobFlg = 
			this.hmmb00002Logic.simpleLoginFlg( this.request, this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getCompanyCd() );
		// 
		this.delMobFlg = !this.insMobFlg;

		return null;
	}

	/**
	 * 削除
	 * @author shimajiri
	 * @return
	 */
	public Class doDelMobNo() {
		this.hmmb00002Logic.delMobNo(this);
		//メッセージ表示
		FacesMessageUtil.addInfoMessage("Iapp000c");
		
		return null;
	}
	/**
	 * 登録
	 * @author shimajiri
	 * @return
	 */
	public Class doInsMobNo() {
		
		this.hmmb00002Logic.delMobNo(this);
		this.hmmb00002Logic.insMobNo(this);
		//メッセージ表示
		FacesMessageUtil.addInfoMessage( "Iapp000a" );
		return null;
	}
	
	/*----------------------------------------------*/
	/* ページ遷移									*/
	/*----------------------------------------------*/
//	/**
//	 * 戻る
//	 * @author shimajiri
//	 * @return
//	 */
//	public Class doHmmb00001() {
//		return Hmmb00001Page.class;
//	}
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
//	/**
//	 * 簡単ログインあれば非表示
//	 * @author shimajiri
//	 * @return
//	 */
//	public String getinsMobNoStyle(){
//
//		if( this.simpleLoginFlg ){
//			
//			return  "display:none;";
//		}else{
//			
//			return "display:inline;";
//		}
//	}
//	/**
//	 * 簡単ログインあれば表示
//	 * @author shimajiri
//	 * @return
//	 */
//	public String getdelMobNoStyle(){
//		if(!this.simpleLoginFlg ){
//			
//			return  "display:none;";
//		}else{
//			
//			return "display:inline;";
//		}
//	}
	/**
	 * メインメニュー
	 * @author shimajiri
	 * @return
	 * @throws IOException
	 */
	public String getdoHmmb00001Href()throws IOException{
		
//		return this.hmCommonLogic.getViewUrl() + "hmmb/hmmb000/hmmb00001.html;jsessionid=" + sessionid + "?sessionCompanyCd=" + this.getHansokuUserDto().getCompanyCd()
		return this.hmCommonLogic.getViewUrl() + "hmmb/hmmb016/hmmb01600.html"
		+ this.getUrlDefaultParamHmmb();
	}

	/**
	 * HMMB用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMB_LAYOUT_HTML;
	}

	
}
