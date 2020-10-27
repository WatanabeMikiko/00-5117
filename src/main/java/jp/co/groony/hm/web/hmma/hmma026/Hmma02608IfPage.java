/**
 * @author shimajiri;2011/03/02
 */
package jp.co.groony.hm.web.hmma.hmma026;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * @author shimajiri
 *
 */
public class Hmma02608IfPage extends Hmma026Page{

	/**
	 * 
	 * @author shimajiri;2011/03/02
	 */
	@SubapplicationScope
	public String nlText;
	/**
	 * 
	 * @author shimajiri;2011/03/02
	 */
	@SubapplicationScope
	public String nlSign;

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
