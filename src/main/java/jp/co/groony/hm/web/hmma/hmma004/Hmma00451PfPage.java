/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma004;

import org.seasar.teeda.extension.annotation.scope.PageScope;


/**
 * メルマガ管理－メルマガ個別指定顧客設定ウインドウ（親） ページ
 * @author T.Anzawa
 *
 */
public class Hmma00451PfPage {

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
