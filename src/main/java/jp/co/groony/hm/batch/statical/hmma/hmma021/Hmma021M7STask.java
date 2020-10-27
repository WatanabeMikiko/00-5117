package jp.co.groony.hm.batch.statical.hmma.hmma021;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import javax.transaction.UserTransaction;

import org.apache.log4j.Logger;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.SalesStaffDao;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

/**
 * MUSEスタッフ別売上集計バッチ
 *
 * @author k.nishikawa
 */
public abstract class Hmma021M7STask extends HmSTask {

	/**
	 * ロガー
	 */
	private static Logger clog = Logger.getLogger(Hmma021M7STask.class);

	/**
	 * パラメータマスタ（会社単位）Dao
	 */
	public CParamMastDao cParamMastDao;

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	private static HmProp hmProp = new HmProp();

	/**
	 * ユーザートランザクション
	 */
	public UserTransaction userTransaction;

	/**
	 * スタッフ売上DAO
	 */
	public SalesStaffDao salesStaffDao;

	/**
	 * 年月フォーマット
	 */
	private static final String FORMAT_YYYY_MM = "yyyyMM";

	/**
	 * バッチ処理の実行
	 *
	 * @throws IOException
	 */
	public void executeTask() throws IOException {

		clog.info("■■■■■MUSEスタッフ別売上集計バッチSTART■■■■■");

		boolean wBootFlg = false;

		String dir = hmProp.rPropStr("stask.wbootfile.path");
		String wbootFilePath = dir + "Hmma021M7STaskWBoot.ctl";

		// 会計別予算実績(月別)CSVバッチの２重起動制御ファイルの確認
		if (true == GrFile.isExistFile(wbootFilePath)) {
			clog.error("MUSEスタッフ別売上集計バッチの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了");
			wBootFlg = true;
			clog.info("■■■■■MUSEスタッフ別売上集計バッチEND■■■■■");
			return; // プロセス終了
		} else {
			// ２重起動制御ファイルの生成
			Writer fw = new OutputStreamWriter(new FileOutputStream(wbootFilePath), "UTF-8");
			fw.write(GrDate.getSysDateTimeStr("yyyy/MM/dd HH:mm"));
			fw.close();
			clog.info("２重起動制御ファイル[" + wbootFilePath + "]を生成しました。");
		}

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {

			clog.info("■■■■■MUSEスタッフ別売上集計をcsv出力 START■■■■■");

			// バッチの実行時刻は毎月4日。前月分の売上に対して処理を実行する

			// 対象月を求める(バッチ実行日の前月)
			Calendar targetMonthStart = Calendar.getInstance();
			targetMonthStart.clear();
			targetMonthStart.setTime(GrDate.getSysDate());
			targetMonthStart.add(Calendar.MONTH, -1);	// 前月を設定
			targetMonthStart.set(Calendar.DATE, 1);		// 当月始を設定

			// 対象月の月末を求める
			Calendar targetMonthEnd = (Calendar)targetMonthStart.clone();
			targetMonthEnd.set(Calendar.DATE, targetMonthEnd.getActualMaximum(Calendar.DAY_OF_MONTH));	// 当月末

			// パラメータマスタからMUSEカスタマイズ対象の会社を取得
			List<CParamMastDto> cParamMastDtoList = cParamMastDao.selectByParamCd(HmConst.HMMA021_CUSTOMIZE_MUSE);

			if (cParamMastDtoList != null) {
				for (CParamMastDto cParamMastDto : cParamMastDtoList) {
					// MUSEカスタマイズパラメターがONの会社のみCSV出力
					if (null != cParamMastDto && !GrStr.isBlank(cParamMastDto.getParamValue()) && HmConst.PARAM_ON.equals(cParamMastDto.getParamValue())) {

						// 会社コード保持
						int companyCd = cParamMastDto.getCompanyCd();

						// 出力対象の指定月数を取得(YYYYMM形式)
						CParamMastDto cParamMastDtoTargetMonth = cParamMastDao.selectById(cParamMastDto.getCompanyCd(), HmConst.HMMA021_CUSTOMIZE_MUSE_TARGET_MONTH);

						// 対象月(月初め) 初期化
						Timestamp startTs = null;
						// 対象月(月末) 初期化
						Timestamp endTs = null;
						// 対象月より4ヶ月前 初期化
						Timestamp fourMonthsAgo = null;

						// 対象月設定
						if (null != cParamMastDtoTargetMonth && !GrStr.isBlank(cParamMastDtoTargetMonth.getParamValue())) {
							// パラメータマスタに年月(YYYYMM)が設定されていれば、設定値が対象月

							// パラメータマスタの年月範囲指定(YYYYMM-YYYYMM)に対応
							String[] paramTargetMonthArray = cParamMastDtoTargetMonth.getParamValue().split("-");

							// 開始年月 初期化
							int fromYm = 0;
							// 終了年月 初期化
							int toYm = 0;
							if (paramTargetMonthArray.length == 1) {
								// 年月の指定が(YYYYMM)の場合、開始と終了に同じ値を設定
								fromYm = Integer.parseInt(paramTargetMonthArray[0]);
								toYm = fromYm;
							} else if (paramTargetMonthArray.length == 2) {
								// 年月の指定が(YYYYMM-YYYYMM)の場合、開始と終了にパラメータマスタの値をそれぞれ設定
								fromYm = Integer.parseInt(paramTargetMonthArray[0]);
								toYm = Integer.parseInt(paramTargetMonthArray[1]);

								// fromToが逆の場合、入れ替える
								if (toYm < fromYm) {
									int tmpYm = fromYm;
									fromYm = toYm;
									toYm = tmpYm;
								}
							} else {
								// 形式不正の場合、次の会社に移る
								continue;
							}

							// パラメータマスタの年月に範囲指定(YYYYMM-YYYYMM)がある場合、その分CSVファイルを作成
							Calendar targetCalYm = Calendar.getInstance();
							targetCalYm.setTime(GrDate.strToDate3(String.valueOf(fromYm), FORMAT_YYYY_MM));
							Calendar calToYm = Calendar.getInstance();
							calToYm.setTime(GrDate.strToDate3(String.valueOf(toYm), FORMAT_YYYY_MM));

							do {
								Calendar paramTargetMonthStart = Calendar.getInstance();
								paramTargetMonthStart.clear();
								paramTargetMonthStart.setTime(targetCalYm.getTime());
								paramTargetMonthStart.set(Calendar.DATE, 1);	// 当月始を設定

								Calendar paramTargetMonthEnd = (Calendar) paramTargetMonthStart.clone();
								paramTargetMonthEnd.set(Calendar.DATE, paramTargetMonthStart.getActualMaximum(Calendar.DAY_OF_MONTH));	// 当月末

								startTs = GrDate.calendarToTimestamp(paramTargetMonthStart);
								endTs = GrDate.calendarToTimestamp(paramTargetMonthEnd);
								fourMonthsAgo = GrDate.addMonthTs(startTs, -4);
								// CSV出力
								createCsv(companyCd, startTs, endTs, fourMonthsAgo);

								// 次の対象年月へ
								targetCalYm.add(Calendar.MONTH, 1);
							} while (targetCalYm.before(calToYm) || targetCalYm.equals(calToYm));

						} else {
							// パラメータマスタに年月が設定されていなければ、バッチ実行日の前月が対象月
							startTs = GrDate.calendarToTimestamp(targetMonthStart);
							endTs = GrDate.calendarToTimestamp(targetMonthEnd);
							fourMonthsAgo = GrDate.addMonthTs(startTs, -4);
							// CSV出力
							createCsv(companyCd, startTs, endTs, fourMonthsAgo);
						}
					}
				}
			}

			clog.info("■■■■■MUSEスタッフ別売上集計をcsv出力 END■■■■■");

		} catch (Exception e) {
			this.exceptionPrint(e);
		} finally {

			// ２重起動制御ファイルの削除
			if (false == wBootFlg) {
				try {
					GrFile.del(wbootFilePath);
					clog.info("２重起動制御ファイルを削除しました。");
				} catch (IOException e) {
					exceptionPrint(e);
				}
			}
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
	}

	/**
	 * スタッフ別売上集計CSV作成
	 * @param companyCd 会社コード
	 * @param startTs 出力対象月(月初め)
	 * @param endTs 出力対象月(月末)
	 * @param fourMonthsAgo 出力対象月(月初め)の4ヶ月前
	 * @throws IOException
	 * @throws UnsupportedEncodingException
	 * @throws FileNotFoundException
	 */
	private void createCsv(int companyCd, Timestamp startTs, Timestamp endTs, Timestamp fourMonthsAgo)
			throws IOException, UnsupportedEncodingException, FileNotFoundException {
		// 出力ファイル設定
		String tmpFolder = companyCd + File.separator + "Hmma021M7STask";
		String outputDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME + File.separator + tmpFolder;
		String fileName = "expdata_" + GrDate.timestampToStr(startTs, FORMAT_YYYY_MM);
		String fileNameWithExtention = fileName +  ".csv";
		String filePath = outputDir + File.separator + fileNameWithExtention;

		// 指定月のファイル削除(再作成するため)
		GrFile.del(filePath);

		//ディレクトリの作成
		GrFile.makeDirectory(outputDir);

		// 過去ファイル削除(当月から指定した月数より前のファイルを削除)
		deletePastFiles(startTs, -12, outputDir);

		clog.info("■■■■■MUSEスタッフ別売上集計をcsv出力 " + " 会社コード：" + companyCd + " 対象年月：" + GrDate.timestampToStr(startTs, FORMAT_YYYY_MM) + " ■■■■■");

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filePath), "windows-31J" ), ',');

		List<Map<String, String>> dataList = this.salesStaffDao.selectStaffSales(
				companyCd						,						// 企業コード
				GrDate.timestampToStr(startTs, FORMAT_YYYY_MM),				// カレンダー指定月
				GrDate.timestampToStr(endTs, "yyyyMMdd"),				// カレンダー指定月(月末)
				GrDate.timestampToStr(fourMonthsAgo, "yyyyMMdd"));		// カレンダー指定月より4ヶ月前の1日

		// 出力行初期化
		List<String> tmpLine = new ArrayList<String>();

		// ヘッダー部作成
		createStaffSalesHeader(csvWriter, tmpLine);

		// データ部作成
		createStaffSalesData(csvWriter, tmpLine, dataList);

		if( null != csvWriter ) {
			csvWriter.flush();
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

	/**
	 * 過去ファイルの削除(スタッフ別売上専用集計)
	 * @param startTs
	 * @param pastMonths
	 * @param dir
	 * @throws IOException
	 */
	private void deletePastFiles(Timestamp startTs, int pastMonths, String dir) throws IOException {
		// 指定した月数前の日付を取得
		Timestamp aYearAgo = GrDate.addMonthTs(startTs, pastMonths);

		// 削除対象のファイルが格納されているディレクトリ
		File rootDir = new File(dir);
		// 対象ディレクトリからファイルの一覧を取得
		File[] files = rootDir.listFiles();

		for (File tmpFile : files) {
			// ファイル名に設定されているYYYYMMが指定月数より前だったら削除する
			String fileNameYearMonth = tmpFile.getName().split("_")[1]; // 拡張子付き
			fileNameYearMonth = GrStr.substring(fileNameYearMonth, 0, fileNameYearMonth.lastIndexOf("."));

			if (Integer.parseInt(fileNameYearMonth) < Integer.parseInt(GrDate.timestampToStr(aYearAgo, FORMAT_YYYY_MM))) {
				GrFile.del(tmpFile.getAbsolutePath());
			}
		}
	}

	/**
	 * ヘッダー部作成(スタッフ別売上専用集計)
	 * @param csvWriter
	 * @param tmpLine
	 */
	private void createStaffSalesHeader(CSVWriter csvWriter, List<String> tmpLine) {
		// 1行分初期化
		tmpLine.clear();
		// 1行データ作成
		tmpLine.add("店舗名");
		tmpLine.add("スタッフ名");
		tmpLine.add("売上金額");
		// 1行出力
		csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
	}

	/**
	 * データ部作成(スタッフ別売上専用集計)
	 * @param csvWriter
	 * @param tmpLine
	 * @param dataList
	 */
	private void createStaffSalesData(CSVWriter csvWriter, List<String> tmpLine, List<Map<String, String>> dataList) {
		for (Map<String, String> map : dataList) {
			// 1行分初期化
			tmpLine.clear();
			// 1行データ作成
			tmpLine.add(map.get("officename"));
			tmpLine.add(map.get("hauserid"));
			tmpLine.add(String.valueOf(GrNumeric.n2z(map.get("proceeds"))));
			// 1行出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
		}
	}

	/**
	 * 例外ログ出力
	 */
	protected void exceptionPrint(Exception e) {
		clog.error("############################################################");
		clog.error(e);
		StackTraceElement elements[] = e.getStackTrace();
		for (int i = 0, n = elements.length; i < n; i++) {
			clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> "
					+ elements[i].getMethodName() + "()");
		}
		clog.error("############################################################");
	}

}
