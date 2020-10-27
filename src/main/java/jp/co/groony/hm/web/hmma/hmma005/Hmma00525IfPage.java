/**
 * @author shimajiri;2011/03/02
 */
package jp.co.groony.hm.web.hmma.hmma005;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * @author shimajiri
 *
 */
public class Hmma00525IfPage extends Hmma005Page{

	/**
	 * メルマガ本文
	 * @author shimajiri;2011/03/02
	 */
	@SubapplicationScope
	public String mgtText;
	/**
	 * メルマガフッター
	 * @author shimajiri;2011/03/02
	 */
	@SubapplicationScope
	public String mgtFooter;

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
