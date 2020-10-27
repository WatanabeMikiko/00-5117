/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma011;



import java.util.List;

import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.hmma012.Hmma01200Page;
import jp.co.groony.hm.web.hmma.hmma014.Hmma01400Page;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * ページクラスの機能階層スーパークラス
 * [POP機能]
 * @author ikemoto
 *
 */
public abstract class Hmma011Page extends HmmaPage{

	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	
	/**
	 * 削除フラグ
	 */
	@SubapplicationScope
	public boolean popDeleteFlag = false;
	
	/**
	 * メッセージ用
	 */
	@SubapplicationScope
	public List<Object> olist;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	/**
	 * POPカテゴリ画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma01100() {
	
		return Hmma01100Page.class;
	}
	
	/**
	 * POPカテゴリ画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="pcNo, pcName, pdNo, pcDesignCol")
	public Class doHmma01101() {
	
		return Hmma01101Page.class;
	}
	
	/**
	 * 業者検索
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma01200() {
	
		return Hmma01200Page.class;
	}
	
	/**
	 * ユーザー要望画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma01400() {
	
		return Hmma01400Page.class;
	}
}
