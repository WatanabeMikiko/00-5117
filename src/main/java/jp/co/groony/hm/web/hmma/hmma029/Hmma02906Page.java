/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma029;

import java.io.IOException;

import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.web.hmma.HmmaPage;

/**
 * 明細出力条件入力ダイアログ
 * @author n.shinki
 */
public class Hmma02906Page extends HmmaPage {
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 画面のタイトル
	 */
	@PageScope
	public String csvTitle;
	/**
	 * 帳票名
	 */
	@PageScope
	public String targetYMD;

	/**
	 * １行目の通し番号
	 */
	@PageScope
	public Integer startNo;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 呼び出し元
	 */
	@PageScope
	public String invoker;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02906Logic hmma02906Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		if (invoker.equals("hmma021F1")) {
			this.csvTitle = "日次明細出力" ;
		} else if (invoker.equals("hmma02440")) {
			this.csvTitle = "月次棚卸出力" ;
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
}
