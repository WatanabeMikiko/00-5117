package jp.co.groony.hm.web.hmms.hmms083;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.faces.context.FacesContext;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.util.FileUtil;
import jp.co.groony.hm.web.hmms.HmmsPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.commons.io.FilenameUtils;
import org.apache.log4j.Logger;

/**
 * 電子カルテ 同期処理 ページ スーパークラス
 */
public abstract class Hmms083Page<T> extends HmmsPage {

	/**
	 * バッファサイズ
	 */
	private static final int BUFFER_SIZE = 1024;

	/**
	 * 処理ステータス（成功）
	 */
	protected static final String STATUS_COMP = "1";

	/**
	 * 処理ステータス（システム例外）
	 */
	protected static final String STATUS_ERROR = "2";

	/**
	 * 処理ステータス（ファイル操作失敗）
	 */
	protected static final String STATUS_FILE_ERROR = "3";

	/**
	 * 処理ステータス（他端末が同期中）
	 */
	protected static final String STATUS_SYNC = "4";

	/**
	 * 処理ステータス（アップロードのみ成功）
	 */
	protected static final String STATUS_UPONLY = "5";

	/**
	 * 処理ステータス（ダウンロードファイル解凍に失敗）
	 */
	protected static final String STATUS_FILE_ERROR_ZIP = "6";

	/**
	 * 処理ステータス（ダウンロードファイル無し）
	 */
	protected static final String STATUS_DOWN_FILE_NONE = "7";

	/**
	 * logger
	 */
	private Logger logger = null;

	/**
	 * ロジッククラス
	 */
	public transient Hmms08399Logic hmms08399Logic;

	/**
	 * コンストラクタ サブクラスから使用するロガーを設定する。
	 *
	 * @param logger
	 */
	public Hmms083Page(Logger logger) {
		this.logger = logger;
	}

	/**
	 * パラメタマップ
	 */
	protected final Map<String, Object> property = new HashMap<String, Object>();

	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	public Class<T> prerender() throws Exception {

		if (ServletFileUpload.isMultipartContent(this.request)) {
			// ファイルアップロードする場合
			DiskFileItemFactory factory = new DiskFileItemFactory();
			ServletFileUpload upload = new ServletFileUpload(factory);
			factory.setSizeThreshold(1024);
			upload.setSizeMax(-1);
			upload.setHeaderEncoding(FileUtil.PASS_WORD);
			List<FileItem> items = upload.parseRequest(this.request);
			for (FileItem item : items) {
				if (item.isFormField()) {
					property.put(item.getFieldName(), item.getString());
				} else {
					String fieldname = item.getFieldName();
					String filename = FilenameUtils.getName(item.getName());
					StringBuffer out = new StringBuffer();
					out.append(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
					out.append(File.separator);
					out.append(HmConst.PUT_TABLET_DIRECTORY);
					out.append(File.separator);
					out.append(HmConst.TEMP_FOLDER_NAME);
					out.append(File.separator);
					out.append(filename);
					// 一時ファイルを作成
					File temp = new File(out.toString());
					// 入力用のストリームを作成
					InputStream filecontent = new BufferedInputStream(item.getInputStream());
					// 一時ファイルにストリームを出力する。
					createFileWithInputStream(filecontent, temp);
					// プロパティに出力先のパスを指定する
					property.put(fieldname, temp.getAbsolutePath());
				}
			}
		} else {
			// 通常リクエストの場合
			Enumeration<String> enume = this.request.getParameterNames();
			while (enume.hasMoreElements()) {
				String key = enume.nextElement();
				property.put(key, this.request.getParameter(key));
			}
		}

		boolean isSync = false;

		Integer companyCd = 0;
		Integer officeCd = 0;
		Long termId = 0L;
		Date baseDate = null;

		try {

			// requestパラメータより、対象の端末の会社コードを取得。
			companyCd = Integer.valueOf((String) property.get("companyCd"));
			// requestパラメータより、対象の端末の営業所コードを取得。
			officeCd = Integer.valueOf((String) property.get("officeCd"));
			// requestパラメータより、対象の端末IDを取得。
			termId = Long.valueOf((String) property.get("termId"));
			// requestパラメータより、検索日付を取得。
			baseDate = GrStr.isBlank((String) property.get("baseDate")) ? null : GrDate.strToDate((String) property
					.get("baseDate"));

			// 同期状態を検証
			isSync = this.hmms08399Logic.checkSync(companyCd, officeCd, termId);

			if (isSync) {

				// レスポンス結果出力
				this.responseWrite(STATUS_SYNC);

				// レスポンス出力が完了したことを通知する。
				this.responseComplete();
			} else {

				// 同期管理にレコードを登録して同期中にする
				this.hmms08399Logic.syncUsing(companyCd, officeCd, termId);

				// メイン処理起動
				this.main(companyCd, officeCd, termId, baseDate);
			}

		} catch (Exception ez) {
			logger.error(this.getParameterLog(), ez);
			throw ez;
		} finally {
			try {
				if (property != null && property.size() > 0) {
					// 同期管理テーブルからレコードを削除
					this.hmms08399Logic.syncRelease(companyCd, officeCd, termId);
				}
			} catch (Exception ex) {
				logger.error("タブレット端末の同期管理テーブルの削除に失敗しました。"
						+ getErrorTermInfo(companyCd, officeCd, String.valueOf(termId)));
				logger.error(this.getParameterLog(), ex);
				throw ex;
			}
		}

		return null;
	}

	/**
	 * 処理をサブクラスで実装する
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @throws Exception
	 */
	protected abstract void main(final Integer companyCd, final Integer officeCd, final Long termId, final Date baseDate)
			throws Exception;

	/**
	 * レスポンス結果出力
	 */
	protected void responseWrite(Object ret) throws Exception {
		// 処理結果出力。
		PrintWriter printWriter = this.response.getWriter();
		printWriter.print(ret);
	}

	/**
	 * レスポンス出力完了通知
	 */
	protected void responseComplete() {
		// レスポンス出力が完了したことを通知する。
		final FacesContext context = FacesContext.getCurrentInstance();
		context.responseComplete();
	}

	/**
	 * ログ出力エラー情報取得
	 *
	 * @param e
	 * @return
	 */
	protected String getErrorInfo(Exception e, Integer companyCd, Integer officeCd, String termId) {

		String ret = "";
		ret += this.getErrorTermInfo(companyCd, officeCd, termId) + "\n";
		ret += this.getStackTrace(e);
		return ret;
	}

	/**
	 * エラー発生端末情報取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @return
	 */
	protected String getErrorTermInfo(Integer companyCd, Integer officeCd, String termId) {

		String ret = "";
		ret += "会社コード：" + companyCd + "、" + "オフィスコード：" + officeCd + "、" + "端末番号：" + termId;
		return ret;
	}

	/**
	 * スタックトレース文字列取得
	 *
	 * @param e
	 * @return
	 */
	private String getStackTrace(Exception e) {
		StackTraceElement[] list = e.getStackTrace();
		String ret = e.getClass() + ":" + e.getMessage() + "\n";
		for (StackTraceElement StackTraceElement : list) {
			ret += StackTraceElement.toString() + "\n";
		}
		return ret;
	}

	/**
	 * 全パラメータをログ出力用にStringにする
	 *
	 * @return
	 */
	protected String getParameterLog() {

		String log = "request parameter\n";

		Map<?, ?> map = this.request.getParameterMap();
		Iterator<?> iterator = map.keySet().iterator();
		while (iterator.hasNext()) {
			String name = (String) iterator.next();
			log += name + ":";
			String[] valArray = (String[]) map.get(name);
			for (String val : valArray) {
				log += val + ",";
			}
			log += "\n";
		}

		return log;
	}

	/**
	 * ファイルにストリームを出力する
	 *
	 * @param inputStream
	 * @param destFile
	 * @throws IOException
	 */
	private void createFileWithInputStream(InputStream inputStream, File destFile) throws IOException {

		FileOutputStream fos = null;
		BufferedOutputStream bos = null;
		byte[] buffer = new byte[BUFFER_SIZE];

		try {

			fos = new FileOutputStream(destFile);
			bos = new BufferedOutputStream(fos, BUFFER_SIZE);

			while (inputStream.read(buffer) != -1) {
				bos.write(buffer);
			}

			bos.flush();

		} finally {
			if (bos != null) {
				try {
					bos.close();
				} catch (IOException e) {
				}
			}
			if (fos != null) {
				try {
					fos.close();
				} catch (IOException e) {
				}
			}
			if (inputStream != null) {
				try {
					inputStream.close();
				} catch (IOException e) {
				}
			}
		}
	}
}
