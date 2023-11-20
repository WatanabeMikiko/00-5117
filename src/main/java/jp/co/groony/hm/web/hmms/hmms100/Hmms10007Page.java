/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms100;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 
 * @author Sumukha
 *
 */
public class Hmms10007Page extends Hmms100Page {

	/*----------------------------------------------*/
	/* 変数 */
	/*----------------------------------------------*/

	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms10007Page.class);

	/*----------------------------------------------*/
	/* ロジック */
	/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms10007Logic hmms10007Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 * 
	 * @return
	 * 
	 * @throws Exception
	 */
	public Class<Hmms10007Page> prerender() throws Exception {
		// this block of code is to allow cross origin request from salon board to this
		// API or else by default it will be blocked by the browser
		response.setHeader("Access-Control-Allow-Origin", "https://salonboard.com");
		response.setHeader("Access-Control-Allow-Methods", "GET, POST");
		response.setHeader("Access-Control-Allow-Headers", "Content-Type");
		// this block of code is to allow cross origin request from salon board to this
		// API or else by default it will be blocked by the browser

		// this line of code is so that the Error messages are saved properly in
		// Japanese characters
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		try {
			if (!request.getMethod().equals("OPTIONS")) {

//				 this checks if the request is GET or POST or it is a simple preflight request. 
//				 If it is preflight request signified by the OPTIONS method then there is no need to execute the API

				this.hpbWatchdogLastPingDate();
			}
		} catch (Exception e) {
			logger.error(this.getParameterLog(), e);
			throw e;
		}
		return null;
	}

	private void hpbWatchdogLastPingDate() throws Exception {
		int res = 0;
		try {
			this.companyCd = this.request.getParameter("company_cd") == null ? null
					: Integer.parseInt(this.request.getParameter("company_cd"));
			this.officeCd = this.request.getParameter("office_cd") == null ? null
					: Integer.parseInt(this.request.getParameter("office_cd"));
			res = this.hmms10007Logic.hpbWatchdogLastPingDate(this);
		} catch (Exception e) {
			logger.error(this.getParameterLog(), e);
			throw e;
		}
		if (res == 1)
			this.responseWrite("success");
		else {
			this.responseWrite("failure");
		}
		this.responseComplete();
	}
}
