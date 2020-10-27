/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.io.IOException;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;

/**
 * 予約取消完了
 *
 * @author kakuta
 *
 */
public class Hmmk01007Page extends Hmmk010Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	@PageScope
	public String reservationCompletePageText;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 予約登録後、メール送信中の例外発生通知フラグ
	 */
	@PageScope
	public boolean mailSendFailFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmmk01007Logic hmmk01007Logic;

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
		// メール送信失敗時用の文言を取得する
		if (true == this.mailSendFailFlg) {
			this.reservationCompletePageText = FacesMessageUtil.getSummary("Wapp0026", null);
		}

		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMK_LAYOUT_HTML;
	}

	/**
	 * 予約受付リンク
	 * @return
	 */
	public String getdoHmmk01013Href()throws IOException {
		// リンク先ページID
		return this.hmCommonLogic.getViewUrl() + "hmmk/hmmk010/hmmk01013.html" + this.getUrlParam();
	}
}
