/**
 * @author shimajiri;2011/03/02
 */
package jp.co.groony.hm.web.hmma.hmma013;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * アンケート通知メールテンプレート詳細(iframe)
 * @author shimajiri
 *
 */
public class Hmma013116IfPage {

	/**
	 * メール本文
	 */
	@SubapplicationScope
	public String senqText;
	/**
	 * フッター
	 */
	@SubapplicationScope
	public String senqFooter;

	/**
	 * @author shimajiri;2011/03/02
	 * @return
	 */
	public Class initialize() {
		return null;
	}

	/**
	 * @author shimajiri;2011/03/02
	 * @return
	 */
	public Class prerender() {
		return null;
	}

}
