/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import org.seasar.teeda.extension.annotation.scope.PageScope;



/**
 * 顧客管理－グループ企業追加ウインドウ（親） ページ
 * @author matuda
 *
 */
public class Hmmn00150PfPage {

/*----------------------------------------------*/
/* 親画面からの入力パラメータ					*/
/*----------------------------------------------*/	
	/**
	 * サブウインドウの戻り先
	 */
	@PageScope
	public Class windowRetPage;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {
		
		return null;
	}
	
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		
		return null;
	}

	/**
	 * 決定ボタン処理
	 */
	public Class doDecide() {

		return this.windowRetPage;
	}
	
}
