package jp.co.groony.hm.web.hmms.hmms083;

import java.sql.Date;

import jp.co.groony.hm.HmDynamicResponse;
import jp.co.groony.hm.HmSyncConst;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;

/**
 * 電子カルテ 画像アップリンク ページクラス
 * <p/>
 * 画像ファイルをアップロードし、下りで更新されたファイルをダウンロードする
 */
public class Hmms08302Page extends Hmms083Page<Hmms08302Page> {

	/*----------------------------------------------*/
	/* 変数 */
	/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08302Page.class);

	/*----------------------------------------------*/
	/* ロジック */
	/*----------------------------------------------*/
	/**
	 * 画像ダウンロード
	 */
	public transient Hmms08301Logic hmms08301Logic;

	/**
	 * 画像アップロード
	 */
	public transient Hmms08302Logic hmms08302Logic;

	/**
	 * コンストラクタでロガーを設定する
	 */
	public Hmms08302Page() {
		super(logger);
	}

	/**
	 * 画像アップロードとダウンロード
	 *
	 * @throws Exception
	 */
	@Override
	protected void main(final Integer companyCd, final Integer officeCd, final Long termId, final Date baseDate)
			throws Exception {

		long startTime = System.currentTimeMillis();

		boolean isSuccess = false;

		// 開始ログ
		logger.debug("Hmms08302(android 電子カルテ 画像アップリンク 開始 "
				+ this.getErrorTermInfo(companyCd, officeCd, String.valueOf(termId)));

		isSuccess = hmms08302Logic.upload(companyCd, officeCd, termId, (String) super.property.get("fileupload"));

		if (!isSuccess) {
			logger.warn(this.getErrorTermInfo(companyCd, officeCd, String.valueOf(termId)) + "ファイルアップロード失敗");
		}

		// 完了ログ
		logger.debug("Hmms08302(android 電子カルテ 画像アップリンク 完了 "
				+ this.getErrorTermInfo(companyCd, officeCd, String.valueOf(termId)) + " 処理時間:"
				+ Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");

		// 開始ログ
		logger.debug("Hmms08302(android 電子カルテ 画像ダウンロード 開始 "
				+ this.getErrorTermInfo(companyCd, officeCd, String.valueOf(termId)));

		// ロゴファイルパス
		String filePath = null;

		try {

			filePath = this.hmms08301Logic.zipImageFile(companyCd, officeCd, termId, baseDate);

		} catch (Exception e) {
			logger.error(this.getErrorInfo(e, companyCd, officeCd, String.valueOf(termId)));
			// レスポンス結果出力。
			this.responseWrite(HmSyncConst.SQLITE_DOWNLOAD_STATUS_ERROR);
			// レスポンス出力が完了したことを通知する。
			this.responseComplete();
			return;
		}

		// アップロードのみ成功
		if (isSuccess && GrStr.isBlank(filePath)) {
			// レスポンス結果出力
			this.responseWrite(STATUS_UPONLY);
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
		logger.debug("Hmms08302(android 電子カルテ 画像ダウンロード 完了 "
				+ this.getErrorTermInfo(companyCd, officeCd, String.valueOf(termId)) + " 処理時間:"
				+ Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");
	}
}
