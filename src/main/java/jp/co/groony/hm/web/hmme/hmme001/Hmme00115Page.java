/**
 * 会員規約 画面
 */
package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;

import jp.co.groony.hm.web.hmme.HmmePage;

import org.seasar.teeda.extension.annotation.scope.PageScope;


/**
 * PC用会員ページ － ユーザ登録案内メール送信完了画面
 *
 *  @author ikemoto
 *
 */
public class Hmme00115Page extends HmmePage {

	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmme00115Logic hmme00115Logic;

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

		officeName = hmme00115Logic.getOfficeName(eOfficeCd);

    	//タイトル
    	titleValue = "新規会員登録│" + officeName;

    	//画像の取得
    	hmme00115Logic.setEcProperty(this);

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

}

