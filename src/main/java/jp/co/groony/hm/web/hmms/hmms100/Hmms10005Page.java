/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms100;

import java.util.HashMap;
import java.util.List;

import org.apache.log4j.Logger;

import net.arnx.jsonic.JSON;

/**
 * 
 * @author Amit
 *
 */
public class Hmms10005Page extends Hmms100Page {

	/*----------------------------------------------*/
	/* 変数 */
	/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms10000Page.class);

	/*----------------------------------------------*/
	/* ロジック */
	/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms10005Logic hmms10005Logic;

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
	public Class<Hmms10000Page> prerender() throws Exception {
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
			final String date = this.request.getParameter("date");
			if (!request.getMethod().equals("OPTIONS")) {

//				 this checks if the request is GET or POST or it is a simple preflight request. 
//				 If it is preflight request signified by the OPTIONS metod then there is no need to execute the API

				this.getAlreadySyncedReservationIds(Integer.valueOf(companyCd),Integer.valueOf(officeCd), date);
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
	private void getAlreadySyncedReservationIds(Integer companyCd, Integer officeCd, String date) throws Exception {

		List<String> allSyncedHPBReservationIds = this.hmms10005Logic.getAlreadySyncedReservationIds(companyCd, officeCd, date);
		String jsonAllSyncedHPBReservationIds = JSON.encode(allSyncedHPBReservationIds);
		HashMap<String, String> syncData = new HashMap<String, String>();
		syncData.put("allSyncedReservationIds", jsonAllSyncedHPBReservationIds);
		String jsonDataString = JSON.encode(syncData);
		this.responseWrite(jsonDataString);
		this.responseComplete();
	}
}
