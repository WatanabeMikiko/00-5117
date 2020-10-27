/**
 * @author shimajiri;2011/03/23
 */
package jp.co.groony.hm.web.hmma.hmma005;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * メルマガ - 詳細
 * 内容表示(iframe)
 * @author shimajiri
 *
 */
public class Hmma00503IfPage extends Hmma005Page{

	/**
	 * 
	 * @author shimajiri;2011/03/23
	 */
	@SubapplicationScope
	public String smgText;
	/**
	 * 
	 * @author shimajiri;2011/03/23
	 */
	@SubapplicationScope
	public String smgFooter;

	/**
	 * @author shimajiri;2011/03/23
	 * @return
	 */
	public Class initialize() {
		return null;
	}

	/**
	 * @author shimajiri;2011/03/23
	 * @return
	 */
	public Class prerender() {
		return null;
	}

}
