package jp.co.groony.hm.web.hmms.hmms083;

import java.sql.Date;

import org.apache.log4j.Logger;

/**
 * 電子カルテ ファイルアップロード ページクラス
 * <p/>
 * 画像ファイルをアップロードするだけ
 */
public class Hmms08304Page extends Hmms083Page<Hmms08304Page> {

	/*----------------------------------------------*/
	/* 変数 */
	/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08304Page.class);

	/*----------------------------------------------*/
	/* ロジック */
	/*----------------------------------------------*/

	/**
	 * ファイルアップロード
	 */
	public transient Hmms08304Logic hmms08304Logic;

	/**
	 * コンストラクタでロガーを設定する
	 */
	public Hmms08304Page() {
		super(logger);
	}

	/**
	 * ファイルアップロード
	 *
	 * @throws Exception
	 */
	@Override
	protected void main(final Integer companyCd, final Integer officeCd, final Long termId, final Date baseDate)
			throws Exception {

		long startTime = System.currentTimeMillis();

		boolean isSuccess = false;

		// 開始ログ
		logger.debug("Hmms08304(android 電子カルテ ファイルアップロード 開始 "
				+ this.getErrorTermInfo(companyCd, officeCd, String.valueOf(termId)));

		isSuccess = hmms08304Logic.upload(companyCd, officeCd, termId, (String) super.property.get("fileupload"), (String) super.property.get("uptype"));

		// 完了ログ
		logger.debug("Hmms08304(android 電子カルテ ファイルアップロード 完了 "
				+ this.getErrorTermInfo(companyCd, officeCd, String.valueOf(termId)) + " 処理時間:"
				+ Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");

		if (isSuccess) {
			this.responseWrite(STATUS_COMP);
		} else {
			this.responseWrite(STATUS_ERROR);
		}

		// レスポンス出力が完了したことを通知する。
		this.responseComplete();

		// 完了ログ
		logger.debug("Hmms08304(android 電子カルテ ファイルアップロード 完了 "
				+ this.getErrorTermInfo(companyCd, officeCd, String.valueOf(termId)) + " 処理時間:"
				+ Long.valueOf(System.currentTimeMillis() - startTime).toString() + "ms");
	}
}
