/**
 * 
 */
package jp.co.groony.hm.web.hmmk.hmmk006;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.logic.HmMobileLogic;
import jp.co.groony.hm.web.hmmk.HmmkPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * モバイル－簡単ログイン設定　ページ
 * 
 * 
 * @author fukuie
 *
 */
public class Hmmk00600Page extends HmmkPage {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/	
	/**
	 * 簡単ログイン情報の登録あるなしフラグ
	 */
	public boolean simpleLoginFlg;
	/**
	 * 
	 */
	public boolean insMobFlg;
	public boolean delMobFlg;
	
	/**
	 * エラーフラグ
	 */
	@PageScope
	public boolean errorFlg;

	/**
	 * セッションID
	 */
	@PageScope
	public String sessionid;

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/	

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/	

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/	

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmmk00600Logic hmmk00600Logic;
	
	/**
	 * 携帯用ロジック
	 */
	public transient HmMobileLogic hmMobileLogic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/	
	/**
	 * @return
	 * @throws Exception 
	 */
	public Class initialize() throws Exception {

		if (this.isUrlRedirect()) {
			this.replaceUrlRedirect();
			return null;
		}

		//エラーフラグ初期化
		this.errorFlg = false;

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		if (this.replaceUrlRedirectFlg) return null;
		
		this.addUrlParam();

		// 登録
		this.insMobFlg = this.hmmk00600Logic.simpleLoginFlg(this.kokyakuLoginDto.getKokyakuCd());
		// 
		this.delMobFlg = !this.insMobFlg;

		return null;
	}

	/**
	 * 削除
	 * @author fukuie
	 * @return
	 */
	public Class doDelMobNo() {
		this.hmmk00600Logic.delMobNo(this.getKokyakuLoginDto().getKokyakuCd());
		//メッセージ表示
		FacesMessageUtil.addInfoMessage("Iapp000c");

		return null;
	}
	/**
	 * 登録
	 * @author fukuie
	 * @return
	 */
	public Class doInsMobNo() {
		
		//エラーフラグ初期化
		this.errorFlg = false;
		
		// 端末NO取得
		String mobileNo = this.hmMobileLogic.getMobileSerialNo(this.request);
		
		//取れなかった時メッセージを表示する
		if(mobileNo == null){
			FacesMessageUtil.addInfoMessage(this.hmMobileLogic.getMobileSerialNoErrorMessage(this.request));
			this.errorFlg = true;
			return null;
		}
		
		this.hmmk00600Logic.delMobNo(this.getKokyakuLoginDto().getKokyakuCd());
		this.hmmk00600Logic.insMobNo(this.getKokyakuLoginDto().getCompanyCd(),this.getKokyakuLoginDto().getKokyakuCd(),mobileNo);
		//メッセージ表示
		FacesMessageUtil.addInfoMessage( "Iapp000a" );
		return null;
	}
	
	/**
	 * メッセージの色
	 * @return
	 */
	public String getMessageFontColor(){
		return this.errorFlg ? "#ff0000" : "#000000";
	}

	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMK_LAYOUT_HTML;
	}

}
