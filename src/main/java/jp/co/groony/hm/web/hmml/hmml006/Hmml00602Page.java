/**
 *
 */
package jp.co.groony.hm.web.hmml.hmml006;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmml.HmmlPage;

/**
 * モバイル－ご意見ご要望完了　ページ
 *
 *
 * @author fukuie
 *
 */
public class Hmml00602Page extends HmmlPage {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

//	/**
//	 * 画面ロジック
//	 */
//	public transient Hmml00602Logic hmml00602Logic;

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

//		this.addUrlParam();

		return null;
	}

	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

}
