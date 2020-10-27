/**
 * 
 */
package jp.co.groony.hm.web.hmmk.hmmk005;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmmk.HmmkPage;

/**
 * モバイル－ご意見ご要望完了　ページ
 * 
 * 
 * @author fukuie
 *
 */
public class Hmmk00502Page extends HmmkPage {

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

	/**
	 * 画面ロジック
	 */
	public transient Hmmk00502Logic hmmk00502Logic;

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
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMK_LAYOUT_HTML;
	}

}
