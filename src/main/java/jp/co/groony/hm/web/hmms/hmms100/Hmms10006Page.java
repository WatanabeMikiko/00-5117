package jp.co.groony.hm.web.hmms.hmms100;

import java.util.HashMap;

import org.apache.log4j.Logger;

import net.arnx.jsonic.JSON;

/**
 * 
 * @author Amit
 *
 */
public class Hmms10006Page extends Hmms100Page {

	/*----------------------------------------------*/
	/* 変数 */
	/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms10006Page.class);

	/*----------------------------------------------*/
	/* ロジック */
	/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms10006Logic hmms10006Logic;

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
	public Class<Hmms10006Page> prerender() throws Exception {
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
			final String companyCd = this.request.getParameter("company_cd");
			final String officeCd = this.request.getParameter("office_cd");
			if (!request.getMethod().equals("OPTIONS")) {

//				 this checks if the request is GET or POST or it is a simple preflight request. 
//				 If it is preflight request signified by the OPTIONS metod then there is no need to execute the API

				this.insertFutureReservationsToSync(Integer.valueOf(companyCd), officeCd);
			}
		} catch (Exception e) {
			logger.error(this.getParameterLog(), e);
			throw e;
		}
		return null;
	}

	/**
	 * POS端末データ反映処理
	 */
	private void insertFutureReservationsToSync(Integer companyCd, String officeCd) throws Exception {
		int res = this.hmms10006Logic.insertFutureReservationsToSync(companyCd, officeCd);
		HashMap<String, String> responseData = new HashMap<String, String>();
		if (res != -1){
			responseData.put("status", "success");
			responseData.put("insert_count", String.valueOf(res));
		}
		else {
			responseData.put("status", "failure");
		}
		String responseDataString = JSON.encode(responseData);
		this.responseWrite(responseDataString);
		this.responseComplete();
	}
}
