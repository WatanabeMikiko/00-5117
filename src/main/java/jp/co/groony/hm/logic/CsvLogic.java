package jp.co.groony.hm.logic;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.util.GrFile;
import au.com.bytecode.opencsv.CSVWriter;

/**
 * CSV出力共通ロジック
 */
public class CsvLogic {

	/**
	 * CSV出力用のインタフェース
	 */
	protected HmCsvInterface hmCsvInterface;

	/**
	 * コンストラクタ
	 *
	 * @param context
	 * @param response
	 * @param hmCsvInterface
	 */
	public CsvLogic(HmCsvInterface hmCsvInterface) {
		this.hmCsvInterface = hmCsvInterface;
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

	/**
	 * ヘッダー印字
	 *
	 * @param csvWriter
	 * @param header
	 */
	protected void printHeader(CSVWriter csvWriter, String[] header) {

		List<String> line = new ArrayList<String>();

		for (String head : header) {

			if (HmCsvBase.CRLF.equals(head)) {
				// 改行コードがあれば改行する
				csvWriter.writeNext((String[]) line.toArray(new String[0]));
				line = new ArrayList<String>();
				continue;
			}

			line.add(head);
		}

		// CSV出力
		csvWriter.writeNext((String[]) line.toArray(new String[0]));
	}

	/**
	 * フッター印字
	 *
	 * @param csvWriter
	 * @param footer
	 */
	protected void printFooter(CSVWriter csvWriter, String[] footer) {

		if (footer != null && footer.length > 0) {

			List<String> line = new ArrayList<String>();

			for (String head : footer) {

				if (HmCsvBase.CRLF.equals(head)) {
					// 改行コードがあれば改行する
					csvWriter.writeNext((String[]) line.toArray(new String[0]));
					line = new ArrayList<String>();
					continue;
				}

				line.add(head);
			}

			// CSV出力
			csvWriter.writeNext((String[]) line.toArray(new String[0]));
		}
	}

}
