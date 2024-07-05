/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms100;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;

/**
 * 
 * @author Amit
 *
 */
public class Hmms10001Page extends Hmms100Page {

	/*----------------------------------------------*/
	/* 変数 */
	/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms10001Page.class);

	/*----------------------------------------------*/
	/* ロジック */
	/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms10001Logic hmms10001Logic;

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
	public Class<Hmms10001Page> prerender() throws Exception {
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

				this.updateHPBReservationId();
			}
		} catch (Exception e) {
			logger.error(this.getParameterLog(), e);
			throw e;
		}
		return null;
	}

	private void updateHPBReservationId() throws Exception {
		String jsonSyncDataString = this.request.getParameter("sync_data");
		String storeType = this.request.getParameter("store_type");

		if (storeType == null || storeType.isEmpty() || HmConst.HPB_PURPLE.equals(storeType)
				|| HmConst.HPB_PINK.equals(storeType)) {
			int errCnt = this.hmms10001Logic.updateHpbReservationId(jsonSyncDataString, storeType);
			if (errCnt <= 0) {
				this.responseWrite("success");
			} else {
				logger.error("Failed to update HPB Reservation Details; Error Count: " + errCnt);
				this.responseWrite("failure");
			}
		} else {
			logger.error(this.getParameterLog() + " 拡張機能から指定されていない「ストア タイプ」を受け取りました。");
			this.responseWrite("failure");
		}

		this.responseComplete();
	}
}
