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
public class Hmms10002Page extends Hmms100Page {

	/*----------------------------------------------*/
	/* 変数 */
	/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms10002Page.class);

	/*----------------------------------------------*/
	/* ロジック */
	/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms10002Logic hmms10002Logic;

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
	public Class<Hmms10002Page> prerender() throws Exception {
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

				this.updateHPBErrorMessages();
			}
		} catch (Exception e) {
			logger.error(this.getParameterLog(), e);
			throw e;
		}
		return null;
	}

	private void updateHPBErrorMessages() throws Exception {
		String reservationId = this.request.getParameter("reservation_id").equals("") ? null
				: this.request.getParameter("reservation_id");
		String errorMessage = this.request.getParameter("error_message");
		Integer companyCd = this.request.getParameter("company_cd") == null ? null
				: Integer.parseInt(this.request.getParameter("company_cd"));
		Integer officeCd = this.request.getParameter("office_cd") == null ? null
				: Integer.parseInt(this.request.getParameter("office_cd"));
		Integer termId = this.request.getParameter("term_id") == null ? null
				: Integer.parseInt(this.request.getParameter("term_id"));
		Integer reservationCd = this.request.getParameter("reservation_cd") == null ? null
				: Integer.parseInt(this.request.getParameter("reservation_cd"));
		String haUserId = this.request.getParameter("ha_user_id") == null ? null
				: this.request.getParameter("ha_user_id");
		int res = this.hmms10002Logic.updateHpbReservationErrorMessage(companyCd, officeCd, termId, reservationCd,
				reservationId, haUserId, errorMessage);
		if (res > 0)
			this.responseWrite("success");
		else {
			this.responseWrite("failure");
		}
		this.responseComplete();
	}

}
