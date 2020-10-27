package jp.co.groony.hm.web.hmms.hmms083;

import java.sql.Date;

import jp.co.groony.hm.HmDynamicResponse;
import jp.co.groony.hm.HmSyncConst;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;

/**
 * 電子カルテ 同期処理 （SQLiteダウンロード） ページクラス
 */
public class Hmms08300Page extends Hmms083Page<Hmms08300Page> {

	/*----------------------------------------------*/
	/* 変数 */
	/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08300Page.class);

	/*----------------------------------------------*/
	/* ロジック */
	/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08300Logic hmms08300Logic;

	/**
	 * コンストラクタでロガーを設定する
	 */
	public Hmms08300Page() {
		super(logger);
	}

	/**
	 * SQLiteダウンロード
	 *
	 * @throws Exception
	 */
	@Override
	protected void main(final Integer companyCd, final Integer officeCd, final Long termId, final Date baseDate) throws Exception {

		long startTime = System.currentTimeMillis();

		// 開始ログ
		logger.debug("Hmms08300(android 電子カルテ 同期処理（SQLiteダウンロード）) 開始 "
				+ this.getErrorTermInfo(companyCd, officeCd, String.valueOf(termId)));

		// ロゴファイルパス
		String filePath = null;

		try {

			filePath = this.hmms08300Logic.zipSqlite(companyCd, officeCd, termId);

			// ファイルが存在しない場合
			if (GrStr.isBlank(filePath)) {
				// レスポンス結果出力。
				this.responseWrite(HmSyncConst.SQLITE_DOWNLOAD_STATUS_NOT_FOUND);
				// レスポンス出力が完了したことを通知する。
				this.responseComplete();
				return;
			}

		} catch (Exception e) {
			logger.error(this.getErrorInfo(e, companyCd, officeCd, String.valueOf(termId)));
			// レスポンス結果出力。
			this.responseWrite(HmSyncConst.SQLITE_DOWNLOAD_STATUS_ERROR);
			// レスポンス出力が完了したことを通知する。
			this.responseComplete();
			return;
		}

		HmDynamicResponse hmDynamicResponse = new HmDynamicResponse();
		hmDynamicResponse.setHmProp(this.hmProp);
		hmDynamicResponse.setRequest(this.request);
		hmDynamicResponse.setResponse(this.response);
		hmDynamicResponse.outBinaryData(filePath);

		// レスポンス出力が完了したことを通知する
		this.responseComplete();

		// 完了ログ
		logger.debug("Hmms08300(android 電子カルテ 同期処理（SQLiteダウンロード）) 完了 "
				+ this.getErrorTermInfo(companyCd, officeCd, String.valueOf(termId)) + " 処理時間:"
				+ Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");
	}
}
