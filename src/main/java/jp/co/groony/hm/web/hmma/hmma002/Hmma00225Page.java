/**
 * @author shimajiri;2011/02/04
 */
package jp.co.groony.hm.web.hmma.hmma002;

import jp.co.groony.hm.HmConst;

import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * DMユーザ定義用紙選択
 * @author shimajiri
 *
 */
public class Hmma00225Page extends Hmma002Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @author shimajiri;2011/02/04
	 * @return
	 */
	public Class initialize() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		return null;
	}

	/**
	 * @author shimajiri;2011/02/04
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
        //レイアウト情報設定
        this.setInfoForLayout();
		return null;
	}

	/**
	 * 戻る
	 * @author shimajiri;2011/02/04
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma00208() {
		return Hmma00208Page.class;
	}

	/**
	 * POST CARD
	 * @author shimajiri;2011/02/04
	 * @return
	 */
	public Class doHmma00209(){
		return Hmma00209Page.class;
	}

	/**
	 * シール
	 * @author shimajiri;2011/02/04
	 * @return
	 */
	public Class doHmma00226(){
		return Hmma00226Page.class;
	}
	
	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
