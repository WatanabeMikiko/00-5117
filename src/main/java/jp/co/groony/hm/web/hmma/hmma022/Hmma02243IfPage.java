/**
 * @author shimajiri;2011/03/02
 */
package jp.co.groony.hm.web.hmma.hmma022;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 本文（iframe）
 * @author kakuta
 *
 */
public class Hmma02243IfPage {

	/**
	 * メルマガ本文
	 */
	@SubapplicationScope
	public String afmtText;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		return null;
	}

}
