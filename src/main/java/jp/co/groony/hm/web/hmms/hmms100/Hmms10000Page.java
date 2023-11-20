/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms100;

import java.util.HashMap;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HPBReservationDto;
import net.arnx.jsonic.JSON;

/**
 * 
 * @author Amit
 *
 */
public class Hmms10000Page extends Hmms100Page {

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
	public transient Hmms10000Logic hmms10000Logic;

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
			if (!request.getMethod().equals("OPTIONS")) {

//				 this checks if the request is GET or POST or it is a simple preflight request. 
//				 If it is preflight request signified by the OPTIONS metod then there is no need to execute the API

				this.syncReservationData(Integer.valueOf(companyCd),Integer.valueOf(officeCd));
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
	private void syncReservationData(Integer companyCd, Integer officeCd) throws Exception {

		Integer hpbRsvSyncMaxRetryCount = null;
		String jsonDataString = null;
		HashMap<String, String> data = new HashMap<String, String>();

		try {
			hpbRsvSyncMaxRetryCount = this.hmCommonLogic.getIntegerParam(companyCd, null,
					HmConst.HPB_RESERVATION_SYNC_MAX_RETRY_CNT);
		} catch (NumberFormatException e) {
			logger.error(this.getParameterLog(), e);

			// error message=システムエラー（{0}パラメータ未設定）。
			data.put("errorMessage", this.hmCommonLogic.getStrParam(null, null, HmConst.HPB_MAX_SYNC_RETRY_CNT_ERROR_MSG));

			jsonDataString = JSON.encode(data);
		}

		if (null != hpbRsvSyncMaxRetryCount) {
			List<HPBReservationDto> unsyncedRsvs = this.hmms10000Logic.getUnsyncedReservations(companyCd, officeCd,
					hpbRsvSyncMaxRetryCount);
			String jsonStringUsyncedRsvs = JSON.encode(unsyncedRsvs);

			List<HPBReservationDto> modifiedRsvs = this.hmms10000Logic.getModifiedReservations(companyCd, officeCd,
					hpbRsvSyncMaxRetryCount);
			String jsonStringModifiedRsvs = JSON.encode(modifiedRsvs);

			List<HPBReservationDto> cancelledRsvs = this.hmms10000Logic.getCancelledReservations(companyCd,
					officeCd, hpbRsvSyncMaxRetryCount);
			String jsonStringCancelledRsvs = JSON.encode(cancelledRsvs);

			data.put("unsyncedReservations", jsonStringUsyncedRsvs);
			data.put("modifiedReservations", jsonStringModifiedRsvs);
			data.put("cancelledReservations", jsonStringCancelledRsvs);

			jsonDataString = JSON.encode(data);
		}

		this.responseWrite(jsonDataString);
		this.responseComplete();
	}
}
