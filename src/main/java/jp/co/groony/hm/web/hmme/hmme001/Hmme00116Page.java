/**
 * 会員規約 画面
 */
package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.web.hmme.HmmePage;
import jp.co.groony.hm.web.hmme.hmme000.Hmme00000Page;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;


/**
 * PC用会員ページ － ユーザ登録プライバシーポリシー画面
 *
 *  @author ikemoto
 *
 */
public class Hmme00116Page extends HmmePage {

	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

	/**
	 * URLパラメータ
	 */
	@PageScope
	public String p1;

	/**
	 * 顧客メールアドレス
	 */
	@SubapplicationScope
	public String kyaMailAddress;

	/**
	 * メールアドレス区分
	 */
	@SubapplicationScope
	public String makKbn;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * URLエラーフラグ
	 */
	@PageScope
	public boolean urlErrFlg;


	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmme00116Logic hmme00116Logic;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 */
	public Class<? extends HmmePage> initialize() throws IOException {

    	//会社コード、オフィスコードをセッションから取得
    	getCompanyParamFromSession();

		if (!this.previewLayoutFlg) {
    		try{
    			// p1を復号化してページクラス変数に設定
    			this.hmme00116Logic.setPageParam(this);
    		} catch(Exception e){

    			this.urlErrFlg = true;
    			// URLのパラメータを復号化できなければエラーにする
    			FacesMessageUtil.addErrorMessage("Eapp5001");
    			return null;
    		}
		}

		this.urlErrFlg = false;

		officeName = hmme00116Logic.getOfficeName(eOfficeCd);

    	//タイトル
    	titleValue = "新規会員登録│" + officeName;

    	//画像の取得
    	hmme00116Logic.setEcProperty(this);

		// メールアドレスの重複チェック
		if (!this.previewLayoutFlg) {
    		if(this.hmme00116Logic.isNotUniqueMailAddress(this.eCompanyCd, this.kyaMailAddress)) {

        		if (eCompanyCd != null) {
            		this.session.setAttribute(SESSION_COMPANY_CD_NAME, eCompanyCd);
        		}
        		if (eOfficeCd != null) {
        			this.session.setAttribute(SESSION_OFFICE_CD_NAME, eOfficeCd);
        		}
        		if (kyaMailAddress != null) {
        			this.session.setAttribute(SESSION_NOT_UNIQUE_MAIL_ADDRESS, kyaMailAddress);
        		}
        		//ログイン画面へ遷移
    			return Hmme00000Page.class;
    		}
		}

		return null;
	}


	/**
	 * 描画前処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmePage> prerender() {

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 同意する
	 * @return
	 */
	public Class<? extends HmmePage> doHmme00117() {

		return Hmme00117Page.class;
	}

}

