/**
 *
 */
package jp.co.groony.hm.web.hmms;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.groony.hm.HmPage;

/**
 * ページクラスのサブシステム階層スーパークラス
 * [Hmmsサブシステム]
 * @author t.ootsubo
 *
 */
public abstract class HmmsPage extends HmPage {

	/**
	 * HttpServletRequest
	 */
	public HttpServletRequest request;
	/**
	 * HttpServletResponse
	 */
	public HttpServletResponse response;

	/**
	 * コンストラクタ
	 */
	public HmmsPage() {
		super();
	}
}
