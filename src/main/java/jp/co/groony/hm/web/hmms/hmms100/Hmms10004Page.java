/**
 *
 */
package jp.co.groony.hm.web.hmms.hmms100;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmSyncConst;

/**
 * 
 * @author Amit
 *
 */
public class Hmms10004Page extends Hmms100Page {

	/*----------------------------------------------*/
	/* 変数 */
	/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms10004Page.class);

	/*----------------------------------------------*/
	/* ロジック */
	/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms10004Logic hmms10004Logic;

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
	public Class<Hmms10004Page> prerender() throws Exception {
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

				this.appLogUpload();
			}
		} catch (Exception e) {
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

	private void appLogUpload() throws Exception {

		long startTime = System.currentTimeMillis();

		// requestパラメータより、対象の端末の会社コードを取得。
		final String companyCd = ((null != this.request.getParameter("company_cd")) ? this.request.getParameter("company_cd") : "0");
		// requestパラメータより、対象の端末の営業所コードを取得。
		final String officeCd = ((null != this.request.getParameter("office_cd")) ? this.request.getParameter("office_cd") : "0");
		// requestパラメータより、対象の端末番号を取得。
		final String termId = ((null != this.request.getParameter("term_id")) ? this.request.getParameter("term_id") : HmConst.POS_SERVER_TERM_ID);
		// requestパラメータより、対象のシステム日時文字列を取得。
		Date currentDate = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String dateStr = formatter.format(currentDate);
		formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		String logDate = formatter.format(currentDate);
		// requestパラメータより、ログの内容を取得。
		String url = this.request.getParameter("url");
		String result = this.request.getParameter("result");
		String reqType = this.request.getParameter("req_type");

		Map<Object, Object> data = this.request.getParameterMap();
		StringBuffer log = new StringBuffer();
		log.append(logDate + " ");
		log.append("[" + reqType + "]");
		log.append("-");
		log.append("[" + result + "]");
		log.append("-");
		log.append("[" + url + "]");
		for (Map.Entry<Object, Object> entry : data.entrySet()) {
			Object key = entry.getKey();
			Object val = entry.getValue();

			if (!"company_cd".equals(key) && !"office_cd".equals(key) && !"term_id".equals(key) && !"url".equals(key)
					&& !"result".equals(key) && !"req_type".equals(key) && null != val) {
				log.append("-");
				log.append("[" + key);
				log.append(":");
				if (val instanceof String) {
					log.append(String.valueOf(val) + "]");
				} else if (val instanceof String[]) {
					Object[] vals = (Object[]) val;
					for (int i = 0; i < vals.length; i++) {
						log.append(String.valueOf(vals[0]));
						if (vals.length > 1)
							log.append(",");
					}
					log.append("]");
				} else {
					log.append(String.valueOf(val) + "]");
				}
			}
		}

		log.append(System.getProperty("line.separator"));
		
		// 開始ログ
		logger.debug("hmms10004 (HPB WEB EXT 同期処理（アプリケーションログ アップロード）) 開始 "
				+ this.getErrorTermInfo(Integer.valueOf(companyCd), Integer.valueOf(officeCd), termId));

		// アプリケーションログ アップロード
		String status;
		try {
			this.hmms10004Logic.appLogUpload(companyCd, officeCd, termId, dateStr, log.toString());
			status = HmSyncConst.LOG_UPLOAD_STATUS_COMP;
		} catch (Exception e) {
			status = HmSyncConst.LOG_UPLOAD_STATUS_ERROR;
			logger.error(this.getErrorInfo(e, Integer.valueOf(companyCd), Integer.valueOf(officeCd), termId));
		}

		// 処理結果出力。
		this.responseWrite(status);

		// レスポンス出力が完了したことを通知する。
		this.responseComplete();

		// 完了ログ
		logger.debug("hmms10004(HPB WEB EXT 同期処理（アプリケーションログ アップロード）) 完了 "
				+ this.getErrorTermInfo(Integer.valueOf(companyCd), Integer.valueOf(officeCd), termId) + " 処理時間:"
				+ Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");

	}
}
