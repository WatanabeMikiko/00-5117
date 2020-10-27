/**
 * @author shimajiri;2011/03/08
 */
package jp.co.groony.hm.web.hmma.hmma013;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * @author shimajiri
 *
 */
public class Hmma01314IfPage {

	/**
	 *
	 * @author shimajiri;2011/03/02
	 */
	@SubapplicationScope
	public String enqtText;
	/**
	 *
	 * @author shimajiri;2011/03/02
	 */
	@SubapplicationScope
	public String enqtFooter;

	/**
	 * 一時メール内容（書式HTML用）
	 */
	@SubapplicationScope
	public String senqTextHtml;

	/**
	 * 一時フッター内容（書式HTML用）
	 */
	@SubapplicationScope
	public String senqFooterHtml;

	/**
	 * @author shimajiri;2011/03/08
	 * @return
	 */
	public Class initialize() {
		return null;
	}

	/**
	 * @author shimajiri;2011/03/08
	 * @return
	 */
	public Class prerender() {
		return null;
	}

}
