/**
 * @author shimajiri;2011/03/11
 */
package jp.co.groony.hm.web.hmma.hmma004;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * @author shimajiri
 *
 */
public class Hmma00473IfPage extends Hmma004Page{

	/**
	 * 
	 * @author shimajiri;2011/03/11
	 */
	@SubapplicationScope
	public String mgCouponHtml;

	/**
	 * @author shimajiri;2011/03/11
	 * @return
	 */
	public Class initialize() {
		return null;
	}

	/**
	 * @author shimajiri;2011/03/11
	 * @return
	 */
	public Class prerender() {
		return null;
	}

}
