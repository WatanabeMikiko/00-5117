/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma003;



import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.hmma001.Hmma00100Page;
import jp.co.groony.hm.web.hmma.hmma002.Hmma00200Page;
import jp.co.groony.hm.web.hmma.hmma002.Hmma00221Page;

import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;


/**
 * ページクラスの機能階層スーパークラス
 * [DNユーザ用紙設定機能]
 * @author ikemoto
 *
 */
public abstract class Hmma003Page extends HmmaPage{
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	
	/**
	 * ユーザ情報の編集画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma00301() {
	
		return Hmma00301Page.class;
	}
	
	/**
	 * 表示の設定画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma00300() {
	
		return Hmma00300Page.class;
	}
	
	/**
	 * ユーザ情報の登録・編集画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma00100() {
	
		return Hmma00100Page.class;
	}
	
	/**
	 * 各種設定画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma00200() {
	
		return Hmma00200Page.class;
	}
	
	/**
	 * 自社情報の編集画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma00221() {
	
		return Hmma00221Page.class;
	}
}
