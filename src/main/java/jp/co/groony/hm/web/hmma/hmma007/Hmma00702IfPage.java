/**
 * @author shimajiri;2011/03/02
 */
package jp.co.groony.hm.web.hmma.hmma007;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * メルマガ本文（iframe）
 * @author shimajiri
 *
 */
public class Hmma00702IfPage {

	/**
	 * メルマガ本文
	 * @author shimajiri;2011/03/02
	 */
	@SubapplicationScope
	public String mgtText;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2011/03/02
	 * @return
	 */
	public Class initialize() {
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2011/03/02
	 * @return
	 */
	public Class prerender() {
		return null;
	}

}
