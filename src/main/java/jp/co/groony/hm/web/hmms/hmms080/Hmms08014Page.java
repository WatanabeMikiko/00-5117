package jp.co.groony.hm.web.hmms.hmms080;

import jp.co.groony.hm.HmSyncConst;

import org.apache.log4j.Logger;

/**
 * ALOHA 顧客情報取得 ページクラス
 *
 * @author m.utaka
 *
 */
public class Hmms08014Page extends Hmms080Page {

	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08014Page.class);

	/**
	 * ロジッククラス
	 */
	public transient Hmms08014Logic hmms08014Logic;

	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderが開始メソッド
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08014Page> prerender() throws Exception {
		try {
			// JSONデータ出力処理
			this.outPutJsonData();
		} catch (Exception e) {
			logger.error(this.getParameterLog(), e);
			throw e;
		}
		return null;
	}

	/**
	 * JSONデータ出力処理
	 */
	private void outPutJsonData() throws Exception {
		long startTime = System.currentTimeMillis();

		// requestパラメータより、検索条件を取得
		final Integer companyCd = Integer.valueOf(this.request.getParameter("companyCd"));
		final String kyaTel = getParamString("kyaTel");

		// 開始ログ
		logger.debug("hmms08014(ALOHA 顧客情報取得) 開始 " + this.getErrorTermInfo(companyCd, 0, "0"));

		// POS端末に反映する対象データを取得
		String ret = null;
		try {
			ret = this.hmms08014Logic.createJsonData(companyCd, kyaTel);
		} catch (Exception e) {
			logger.error(this.getErrorInfo(e, companyCd, 0, "0"));
			ret = HmSyncConst.SRV_COMMIT_STATUS_ERROR;
		}

		// 同期対象データ出力
		this.responseWrite(ret);

		// レスポンス出力が完了したことを通知
		this.responseComplete();

		// 完了ログ
		logger.debug("hmms08014(ALOHA 顧客情報取得) 完了 "
				+ this.getErrorTermInfo(companyCd, 0, "0")
				+ " 処理時間:" + Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");
	}
}
