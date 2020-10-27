/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma029;

import java.io.IOException;

import jp.co.groony.hm.web.hmma.HmmaPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 印刷形式選択ウィンドウ
 * @author kubota
 */
public class Hmma02905Page extends HmmaPage {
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
	public String dialogTitle;
	/**
	 * 帳票名
	 */
	@PageScope
	public String sheetName;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * オード番号
	 */
	@PageScope
	public String orderNo;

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
	public transient Hmma02905Logic hmma02905Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.dialogTitle	= "印刷形式" ;

		if (invoker.equals("hmma02446")) {
			this.sheetName		= "注文リスト" ;
		} else if (invoker.equals("hmma02440")) {
			this.sheetName		= "在庫管理一覧" ;
		} else if (invoker.equals("hmma02441") || invoker.equals("hmma02442")) {
			this.sheetName		= "棚卸用リスト" ;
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
