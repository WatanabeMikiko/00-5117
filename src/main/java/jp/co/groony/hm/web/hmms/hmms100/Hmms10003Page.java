/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms100;

import org.apache.log4j.Logger;

/**
 * 
 * @author Amit
 *
 */
public class Hmms10003Page extends Hmms100Page {

	/*----------------------------------------------*/
	/* 変数 */
	/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms10003Page.class);

	/*----------------------------------------------*/
	/* ロジック */
	/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms10003Logic hmms10003Logic;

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
	public Class<Hmms10003Page> prerender() throws Exception {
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
//				 If it is preflight request signified by the OPTIONS metod then there is no need to execute the API

				this.saveHPBStaffId();
			}
		} catch (Exception e) {
			logger.error(this.getParameterLog(), e);
			throw e;
		}
		return null;
	}

	private void saveHPBStaffId() throws Exception {
		String haUserId = this.request.getParameter("ha_user_id");
		String hpbStaffId = this.request.getParameter("hpb_staff_id");
		Integer companyCd = this.request.getParameter("company_cd") == "" ? null
				: Integer.parseInt(this.request.getParameter("company_cd"));
		Integer officeCd = this.request.getParameter("office_cd") == "" ? null
				: Integer.parseInt(this.request.getParameter("office_cd"));
		int res = this.hmms10003Logic.saveHPBStaffId(hpbStaffId, haUserId, companyCd, officeCd);
		if (res == 1)
			this.responseWrite("success");
		else {
			this.responseWrite("failure");
		}
		this.responseComplete();
	}
}
