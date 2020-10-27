/**
 * 
 */
package jp.co.groony.hm.web.hmma;

import javax.servlet.http.HttpServletResponse;

import jp.co.groony.hm.HmLogic;

/**
 * 画面ロジッククラスのサブシステム階層スーパークラス
 * [Hmmaサブシステム]
 * @author T.Anzawa
 *
 */
public abstract class HmmaLogic extends HmLogic {

	/**
	 *  HttpServletResponse
	 */
	public HttpServletResponse response;
}
