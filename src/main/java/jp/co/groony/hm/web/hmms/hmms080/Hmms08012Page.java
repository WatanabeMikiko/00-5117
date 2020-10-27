package jp.co.groony.hm.web.hmms.hmms080;

import jp.co.groony.hm.HmSyncConst;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;

/**
 * android POS 同期処理（下り - kokyaku取得） ページクラス
 *
 * @author m.utaka
 *
 */
public class Hmms08012Page extends Hmms080Page {

	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08012Page.class);

	/**
	 * ロジッククラス
	 */
	public transient Hmms08012Logic hmms08012Logic;

	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderが開始メソッド
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08012Page> prerender() throws Exception {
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
		final int officeCd = Integer.valueOf(this.request.getParameter("officeCd"));
		final String termId = this.request.getParameter("termId");
		final String kyaName = getParamString("kyaName");
		final String kyaKaiinNo = getParamString("kyaKaiinNo");
		final String kyaTel = getParamString("kyaTel");
		final String haUserId = getParamString("haUserId");
		//[RINX] 顧客の参照範囲を店舗グループに限定
		boolean limitedDisplayKokyaku1Flg = false;
		if (!GrStr.isBlank(getParamString("limitedDisplayKokyaku1Flg")) && "1".equals(getParamString("limitedDisplayKokyaku1Flg"))) {
			limitedDisplayKokyaku1Flg = true;
		}

		// 開始ログ
		logger.debug("hmms08012(android POS 同期処理（下り - kokyaku取得）) 開始 " + this.getErrorTermInfo(companyCd, officeCd, termId));

		// POS端末に反映する対象データを取得
		String ret = null;
		try {
			ret = this.hmms08012Logic.createJsonData(companyCd, kyaName, kyaKaiinNo, kyaTel, haUserId, limitedDisplayKokyaku1Flg);
		} catch (Exception e) {
			logger.error(this.getErrorInfo(e, companyCd, officeCd, termId));
			ret = HmSyncConst.SRV_COMMIT_STATUS_ERROR;
		}

		// 同期対象データ出力
		this.responseWrite(ret);

		// レスポンス出力が完了したことを通知
		this.responseComplete();

		// 完了ログ
		logger.debug("hmms08012(android POS 同期処理（下り - kokyaku取得）) 完了 "
				+ this.getErrorTermInfo(companyCd, officeCd, termId)
				+ " 処理時間:" + Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");
	}
}
