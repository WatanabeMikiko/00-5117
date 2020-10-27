package jp.co.groony.hm.logic;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;

import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletResponse;

import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * CSV出力共通ロジック
 */
public class HmCsvLogic extends CsvLogic {

	/**
	 * HttpServletResponse
	 */
	public HttpServletResponse response;

	/**
	 * FacesContext
	 */
	public FacesContext facesContext;

	/**
	 * コンストラクタ
	 *
	 * @param context
	 * @param response
	 * @param hmCsvInterface
	 */
	public HmCsvLogic(FacesContext context, HttpServletResponse response,
			HmCsvInterface hmCsvInterface) {
		super(hmCsvInterface);
		this.facesContext = context;
		this.response = response;
	}

	/**
	 * CSVファイルをブラウザに出力する
	 *
	 * @param csvDir
	 *            CSV出力ディレクトリパス
	 * @param csvPath
	 *            CSV出力ファイルパス
	 * @param browser
	 *            ブラウザ出力ファイル
	 * @throws IOException
	 */
	public void execute(String csvDir, String csvPath, String browser)
			throws IOException {

		FileOutputStream fileStream = null;

		OutputStreamWriter streamWriter = null;

		CSVWriter csvWriter = null;

		OutputStream outputStream = null;

		// ファイル削除
		GrFile.del(csvPath);

		// ディレクトリの作成
		GrFile.makeDirectory(csvDir);

		try {

			fileStream = new FileOutputStream(csvPath);

			streamWriter = new OutputStreamWriter(fileStream, "windows-31J");

			csvWriter = new CSVWriter(streamWriter, ',');

			// ヘッダー部印字
			printHeader(csvWriter, hmCsvInterface.printHeader());

			// ボディ部印字
			for (String[] exportItem : hmCsvInterface.printBody()) {

				// 1行分印字
				csvWriter.writeNext(exportItem);
			}

			// フッター部印字
			printFooter(csvWriter, hmCsvInterface.printFooter());

		} finally {

			if (csvWriter != null) {
				csvWriter.close();
			}

			if (streamWriter != null) {
				streamWriter.close();
			}

			if (fileStream != null) {
				fileStream.close();
			}

		}

		File file = new File(csvPath);

		String disHeader = "Attachment;Filename=\"" + file.getName();

		if (!GrStr.isBlank(browser)) {
			disHeader = "Attachment;Filename=\"" + browser + "\"";
		}

		response.setContentType("binary/octet-stream");
		response.setHeader("Content-Disposition", disHeader);

		try {

			outputStream = response.getOutputStream();
			outputStream.write(FileUtil.getBytes(file));

		} catch (IOException e) {

			Throwable cause = e.getCause();

			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			}

		} finally {

			if (outputStream != null) {
				outputStream.close();
			}
		}

		// レスポンス出力完了
		this.facesContext.responseComplete();
	}

	/**
	 * CSVファイルをブラウザに出力する
	 *
	 * @param csvDir
	 *            CSV出力ディレクトリパス
	 * @param csvPath
	 *            CSV出力ファイルパス
	 * @param browser
	 *            ブラウザ出力ファイル
	 * @throws IOException
	 */
	public void execute(String csvDir, String csvPath) throws IOException {

		FileOutputStream fileStream = null;

		OutputStreamWriter streamWriter = null;

		CSVWriter csvWriter = null;

		// ファイル削除
		GrFile.del(csvPath);

		// ディレクトリの作成
		GrFile.makeDirectory(csvDir);

		try {

			fileStream = new FileOutputStream(csvPath);

			streamWriter = new OutputStreamWriter(fileStream, "windows-31J");

			csvWriter = new CSVWriter(streamWriter, ',');

			// ヘッダー部印字
			printHeader(csvWriter, hmCsvInterface.printHeader());

			// ボディ部印字
			for (String[] exportItem : hmCsvInterface.printBody()) {

				// 1行分印字
				csvWriter.writeNext(exportItem);
			}

			// フッター部印字
			printFooter(csvWriter, hmCsvInterface.printFooter());

		} finally {

			if (csvWriter != null) {
				csvWriter.close();
			}

			if (streamWriter != null) {
				streamWriter.close();
			}

			if (fileStream != null) {
				fileStream.close();
			}

		}

	}

}
