/**
 * @author shimajiri;2011/03/08
 */
package jp.co.groony.hm.web.hmma.hmma013;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * @author shimajiri
 *
 */
public class Hmma01312IfPage {

	/**
	 * 
	 * @author shimajiri;2011/03/08
	 */
	@SubapplicationScope
	public String senqText;
	/**
	 * 
	 * @author shimajiri;2011/03/08
	 */
	@SubapplicationScope
	public String senqFooter;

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
