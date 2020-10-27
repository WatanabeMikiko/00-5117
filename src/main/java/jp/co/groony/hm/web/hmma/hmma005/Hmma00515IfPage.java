/**
 * @author shimajiri;2011/03/02
 */
package jp.co.groony.hm.web.hmma.hmma005;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * メルマガ作成
 * メルマガ内容の確認画面(iframe)
 * @author shimajiri
 *
 */
public class Hmma00515IfPage extends Hmma005Page{

	/**
	 * 
	 * @author shimajiri;2011/03/02
	 */
	@SubapplicationScope
	public String smgTextHtml;
	/**
	 * 
	 * @author shimajiri;2011/03/02
	 */
	@SubapplicationScope
	public String smgFooterHtml;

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
