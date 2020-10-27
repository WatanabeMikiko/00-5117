package jp.co.groony.hm.web.hmms.hmms083;

import java.sql.Date;

import jp.co.groony.hm.HmDynamicResponse;

import org.apache.log4j.Logger;

/**
 * 電子カルテ 同期処理 （APKダウンロード） ページクラス
 */
public class Hmms08303Page extends Hmms083Page<Hmms08303Page> {

	/*----------------------------------------------*/
	/* 変数 */
	/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08303Page.class);

	/*----------------------------------------------*/
	/* ロジック */
	/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08303Logic Hmms08303Logic;

	/**
	 * コンストラクタでロガーを設定する
	 */
	public Hmms08303Page() {
		super(logger);
	}

	/**
	 * APKダウンロード
	 *
	 * @throws Exception
	 */
	@Override
	protected void main(final Integer companyCd, final Integer officeCd, final Long termId, final Date baseDate)
			throws Exception {

		long startTime = System.currentTimeMillis();

		// 開始ログ
		logger.debug("Hmms08303(android 電子カルテ 同期処理 （APKダウンロード）) 開始 "
				+ this.getErrorTermInfo(companyCd, officeCd, String.valueOf(termId)));

		// ロゴファイルパス
		String filePath = null;

		try {

			filePath = this.Hmms08303Logic.zipApkFile(companyCd, officeCd, termId, baseDate);

			// ファイルが存在しない場合
			if (filePath == null) {
				// レスポンス結果出力。
				this.responseWrite(STATUS_FILE_ERROR);
				// レスポンス出力が完了したことを通知する。
				this.responseComplete();
				return;
			} else if (filePath.equals("")) {
				// レスポンス結果出力。
				this.responseWrite(STATUS_DOWN_FILE_NONE);
				// レスポンス出力が完了したことを通知する。
				this.responseComplete();
				return;
			}

		} catch (Exception e) {
			logger.error(this.getErrorInfo(e, companyCd, officeCd, String.valueOf(termId)));
			// レスポンス結果出力。
			this.responseWrite(STATUS_ERROR);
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
		logger.debug("Hmms08303(android 電子カルテ 同期処理 （APKダウンロード）) 完了 "
				+ this.getErrorTermInfo(companyCd, officeCd, String.valueOf(termId)) + " 処理時間:"
				+ Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");
	}
}
