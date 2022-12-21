package jp.co.groony.hm.batch.dynamic.hmma.hmma017;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.crypto.NoSuchPaddingException;

import org.apache.log4j.Logger;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.BeautyDiagnosisTitleDao;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KarteFeatureBeautyDiagnosisDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dto.BeautyDiagnosisTitleDto;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import net.arnx.jsonic.JSON;

/**
 * Beauty診断のエクスポートタスク
 *
 * ※HmTaskを継承する。 ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 */

public class Hmma017E4DTask extends HmDTask {

	// 子クラス用のロガー
	private static Logger clog = Logger.getLogger(Hmma017E4DTask.class);

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public HmProp hmProp;

	// 会社コード（パラメータ）
	private Integer companyCd;

	private String fromDate;

	private String toDate;

	// アプリ利用会社情報（タスク開始時の情報）
	private CompanyDto coDto;

	private BeautyDiagnosisTitleDao quesDao;

	private KarteFeatureBeautyDiagnosisDao ansDao;

	// キャンセル有無
	private boolean cancelFlg;

	// 予期しない例外有無
	private boolean exceptionFlg;

	/**
	 * 会社DAO(S2コンポーネント)
	 */
	private CompanyDao companyDao;

	/**
	 * 顧客DAO(S2コンポーネント)
	 */
	private ReservationDao rDao;

	/**
	 * 汎用マスタテーブルDAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 処理結果ファイルのライター
	 */
	private BufferedWriter resultWriter;

	/**
	 * 他社レセコン連携の種別
	 */
	public String outsideRezeptCd;

	private List<ReservationDto> beautyDiagnosisAnswers;

	// this is for the export percentage
	final private String EXPORT_PERCENTAGE_COLUMN_NAME = "kfbd_ex_percent";

	// this is for the export status text
	final private String EXPORT_STATUS_COLUMN_NAME = "kfbd_ex_percent";
	
	// this is for the export status text
	final private String EXPORT_DATE_TIME_COLUMN_NAME = "kfbd_export_datetime";
	
	// this is for the export status text
	final private String EXPORT_ERR_CNT_COLUMN_NAME = "kfbd_export_errcnt";

	/**
	 * コンストラクタ ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name      ：スレッド名称
	 * @param companyCd ： 会社コード
	 */
	public Hmma017E4DTask(String name) {

		// スレッド名称を設定
		super(name);
	}

	/**
	 * Beauty診断のエクスポートタスク処理
	 *
	 * @return 本タスクではtrue（正常終了）のみ
	 * @throws 本タスクでは例外はすべて内部でキャッチします。（漏れがなければ・・）
	 */
	public boolean executeTask() throws Exception {

		clog.info("[executeTask]Beauty診断のエクスポートタスクを開始します。---------------------------------------------");

		// 初期化
		this.cancelFlg = false;
		this.exceptionFlg = false;

		try {
			if (this.initProc()) { // タスク初期処理

				writeResultFile("Beauty診断のエクスポート処理開始");

				clog.info("Beauty診断データ取得");

				int allCnt = this.ansDao.getAllKokyakuDiagnosisAnswerCount(this.companyCd, this.fromDate, this.toDate);

				writeResultFile("エクスポート予定件数 = " + allCnt + "件");

				clog.info("[csvFileControl]csvファイル作成開始");
				this.csvFileControl(allCnt);

			} else {
				// タスク初期化でfalse
				this.cancelFlg = true;
			}

		} catch (Exception e) {

			this.exceptionPrint(e);
			clog.error("[executeTask]予期しない例外発生");
			this.exceptionFlg = true;

		} finally {
			try {
				// タスク終了処理
				this.endProc();
			} catch (Exception e) {
				this.exceptionPrint(e);
				clog.error("[executeTask]タスク終了処理で例外発生");
				this.exceptionFlg = true;
			}

			if (this.exceptionFlg) {
				writeResultFile("Beauty診断のエクスポート処理完了（予期しない例外）");
				clog.error("[executeTask]Beauty診断のエクスポートタスクを終了します。（予期しない例外）--------------------------");
			} else if (this.cancelFlg) {
				writeResultFile("Beauty診断のエクスポート処理完了（キャンセル）");
				clog.warn("[executeTask]Beauty診断のエクスポートタスクを終了します。（キャンセル）-------------------------------");
			} else {
				writeResultFile("Beauty診断のエクスポート処理完了（正常）");
				clog.info("[executeTask]Beauty診断のエクスポートタスクを終了します。（正常）-------------------------------------");
			}
		}

		return true;
	}

	/**
	 * タスク初期処理 ※トランザクション
	 *
	 * @return true : 正常 false : タスクキャンセル（配信データなしまたは削除フラグ=trueまたは配信ステータス論理エラーのため）
	 * @throws NoSuchPaddingException
	 * @throws NoSuchAlgorithmException
	 */
	public boolean initProc() throws NoSuchAlgorithmException, NoSuchPaddingException {

		// タスクパラメータの会社コードを設定
		this.companyCd = this.getDtParamInteger(1);
		this.fromDate = this.getDtParamString(2);
		this.toDate = this.getDtParamString(3);

		// アプリ利用会社情報の取得
		this.coDto = this.companyDao.selectById(this.companyCd);

		// アプリ利用会社情報のチェック
		if (null == this.coDto) {
			clog.warn("[initProc]会社情報なし");
			return false;
		}

		// Beauty診断のエクスポートステータスの更新
		if (HmConst.EXPORT_STATUS_EXPECTED.equals(this.coDto.getKfbdExportStatus())) {
			// [処理予定] → [処理中]に更新
			this.companyDao.updateKfbdExportStatus(this.companyCd, HmConst.EXPORT_STATUS_IN, HmConst.BATCH_SYSTEM_USERID);
		} else {
			// [処理予定]でなければタスク終了（データ論理エラー）
			clog.error("[initProc]Beauty診断データステータス不正[" + this.coDto.getKfbdExportStatus() + "]");
			return false;
		}

		// Beauty診断のエクスポート日時の更新
		this.companyDao.updateKfbdExportDatetime(this.companyCd, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID);

		// Beauty診断のエクスポートエラー件数を初期化
		this.companyDao.updateKfbdExportErrCnt(this.companyCd, 0, HmConst.BATCH_SYSTEM_USERID);
		clog.info("[initProc]Beauty診断のエクスポートタスク初期処理完了[会社コード=" + this.companyCd + "]");
		return true;
	}

	/**
	 * csvファイル出力
	 *
	 * @param args
	 */
	@SuppressWarnings("unchecked")
	public void csvFileControl(int allCnt) {
		FileOutputStream fos = null;
		OutputStreamWriter osw = null;
		CSVWriter writer = null;

		FileOutputStream sFos = null;
		OutputStreamWriter sOsw = null;
		BufferedWriter sBw = null;

		// CVSファイル作成
		clog.info("[csvFileControl]csvファイル作成開始");

		try {
			int syoriCnt = 1;

			String path = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator
					+ HmConst.COMPANY_FOLDER_NAME + File.separator + this.companyCd + File.separator
					+ HmConst.BEAUTY_DIAGNOSIS_FOLDER_NAME + File.separator + HmConst.EXPORT_DATA_FOLDER_NAME;

			if (!GrFile.isExistFile(path)) {
				GrFile.makeDirectory(path);
			}

			path = path + File.separator + HmConst.EXPDATA_CSV_PATH;
			// 前回のファイル削除09-07-12matuad
			GrFile.del(path);

			fos = new FileOutputStream(path, true);
			osw = new OutputStreamWriter(fos, "windows-31J");
			writer = new CSVWriter(osw, ',');

			String sPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator
					+ HmConst.COMPANY_FOLDER_NAME + File.separator + this.companyCd + File.separator
					+ HmConst.BEAUTY_DIAGNOSIS_FOLDER_NAME + File.separator + HmConst.EXPORT_DATA_FOLDER_NAME
					+ File.separator + HmConst.RESULT_TXT_PATH;

			sFos = new FileOutputStream(sPath, true);
			sOsw = new OutputStreamWriter(sFos, "UTF-8");
			sBw = new BufferedWriter(sOsw);

			// populate the headers of the csv file here
			List<String> tcolumn = new ArrayList<String>();

			// 店舗CD、返答は複数になる可能性がある、その場合は「/」区切りにする。 CSV
			tcolumn.add("店舗CD");// 店舗CD office cds
			tcolumn.add("店舗名");// 店舗名 Office Names separated by slash '/' if more than one
			tcolumn.add("顧客名");// 顧客名 customer name
			tcolumn.add("顧客ID");// 顧客ID customer ID
			tcolumn.add("最終入力日時");// 最終入力日時 last input date and time
			tcolumn.add("予約日時");// 最終入力日時 last input date and time
			// get the questions and answers first
			List<BeautyDiagnosisTitleDto> headers = this.quesDao.getBeautyDiagnosisQuestionsWIthChoices(companyCd,
					HmConst.HASH_SEPARATOR);

			for (int i = 1; i <= headers.size(); i++) {
				tcolumn.add("設問" + i); // Question Text
				tcolumn.add("返答" + i); // Answer(s)
			}
			for (int i = 1; i <= headers.size(); i++) {
				tcolumn.add("設問CD" + i); // Question CD
				tcolumn.add("返答CD" + i); // Answer CD(s)
			}

			String[] tentries = (String[]) tcolumn.toArray(new String[0]);
			writer.writeNext(tentries);

			int currentCnt = 0;
			int dispCntFrom = 0;
			int dispCnt = 10;
			int loopCnt = 0;
			// JSONParser parser = new JSONParser();
			do {

				this.beautyDiagnosisAnswers = this.rDao.getBeautyDiagnosisAnswersForCSVExport(this.companyCd,
						this.fromDate, this.toDate, HmConst.HASH_SEPARATOR, dispCntFrom, dispCnt);
				for (ReservationDto x : this.beautyDiagnosisAnswers) {

					// get the json answers and populate in the CSV

					List<String> column = new ArrayList<String>();
					// now populate the questions and answers
					try {

						column.add(x.getOfficeCds()); // 店舗CD
						column.add(x.getOfficeNames()); // 店舗名
						column.add(x.getKyaName()); // 顧客名
						column.add(x.getKokyakuCd().toString()); // 顧客ID
						column.add(x.getLastInputDateString()); // 最終入力日時
						column.add(x.getReservationDateString() + " ( reservation cd : " + x.getReservationCd() + ")"); // 予約日時

						ArrayList<Object> diagnosisAnsArr = JSON.decode(x.getDiagnosisAnswerJSON());
						Map<String, String> map = new HashMap<String, String>();
						for (int i = 0; i < diagnosisAnsArr.size(); i++) {
							Map<String, String> objX = (Map<String, String>) diagnosisAnsArr.get(i);
							String qcdStr = objX.get("q_cd").toString();
							map.put(qcdStr + "_q_text", objX.get("q_text").toString());
							map.put(qcdStr + "_a_choice_cds", objX.get("answerchoicecds").toString());
							map.put(qcdStr + "_a_choices_text", objX.get("answerchoicetexts").toString());
						}

						for (BeautyDiagnosisTitleDto y : headers) {
							String q_cd = y.getTitleCategoryCd().toString();
							column.add(y.getTitleCategoryName()); // Question CD
							column.add(map.get(q_cd + "_a_choices_text")); // Answer CD(s)
						}

						for (BeautyDiagnosisTitleDto y : headers) {
							String q_cd = y.getTitleCategoryCd().toString();
							column.add(q_cd); // Question Text
							column.add(map.get(q_cd + "_a_choice_cds")); // Answer(s)
						}

					} catch (Exception e) {
						this.exceptionPrint(e);
						clog.error("[executeTask]予期せぬ例外が発生する。JSONのパース");
						this.exceptionFlg = true;
					}

					String[] entries = (String[]) column.toArray(new String[0]);
					writer.writeNext(entries);
					if ((0 != syoriCnt && 0 == syoriCnt % 100) || (allCnt == syoriCnt)) {
						// 処理パーセントセット
						this.companyDao.updateKfbdExPercent(this.companyCd, syoriCnt * 100 / allCnt,
								HmConst.BATCH_SYSTEM_USERID);
						writeResultFile("エクスポート中 ： " + syoriCnt + "件完了");
					}
					++syoriCnt;
				}
				currentCnt += this.beautyDiagnosisAnswers.size();
				loopCnt++;
				dispCntFrom = dispCnt * loopCnt;
				this.beautyDiagnosisAnswers.clear();
				this.beautyDiagnosisAnswers = null;
				try {
					Thread.sleep(100);
				} catch (InterruptedException e) {
					this.exceptionPrint(e);
					clog.error("[executeTask]スレッドスリープエラー");
					this.exceptionFlg = true;
				}

			} while (currentCnt < allCnt);

			// 2010/07/21 ikemoto 顧客が0件の場合
			if (allCnt == 0) {
				// 処理パーセントセット
				this.companyDao.updateKfbdExPercent(this.companyCd, 100, HmConst.BATCH_SYSTEM_USERID);
				writeResultFile("エクスポート中 ： " + 0 + "件完了");
			}

			// CSVファイル閉じる
			osw.close();
			fos.close();
			writer.close();

			// 処理結果ファイル
			sBw.write("出力指示顧客件数：" + allCnt + "件　CSV出力済み顧客件数：" + (syoriCnt - 1) + "件");

			// 処理状況テキストファイル閉じる
			sBw.close();
			sOsw.close();
			sFos.close();

		} catch (Exception ex) {
			clog.info("[csvFileControl]***************エラー***************");
			clog.info(ex);
			clog.info("[csvFileControl]************************************");
		}

		finally {
			try {
				osw.close();
				fos.close();
				writer.close();

				sBw.close();
				sOsw.close();
				sFos.close();
			} catch (Exception e) {
				clog.info("[csvFileControl]***************エラー***************");
				clog.info(e);
				clog.info("[csvFileControl]************************************");
			}
		}
	}

	/**
	 * タスク終了処理 ※トランザクション
	 */
	public void endProc() {

		// 配信ステータスを更新
		if (this.exceptionFlg) {
			// [処理完了（エラー有り）]に更新
			this.companyDao.updateKfbdExportStatus(this.companyCd, HmConst.EXPORT_STATUS_ERREND,
					HmConst.BATCH_SYSTEM_USERID);
		} else if (this.cancelFlg) {
			// [キャンセル]に更新
			this.companyDao.updateKfbdExportStatus(this.companyCd, HmConst.EXPORT_STATUS_CANCEL,
					HmConst.BATCH_SYSTEM_USERID);
		} else {
			// [処理完了]に更新
			this.companyDao.updateKfbdExportStatus(this.companyCd, HmConst.EXPORT_STATUS_END, HmConst.BATCH_SYSTEM_USERID);
		}
	}

	/**
	 * 処理結果ファイルの書き込み
	 *
	 * @throws IOException
	 * @throws FileNotFoundException
	 * @throws UnsupportedEncodingException
	 */
	private void writeResultFile(final String text) throws IOException {

		if (null == this.resultWriter) {
			if (!GrFile.isExistFile(this.getRetFilePath() + "result.txt")) {
				// ディレクトリ生成
				GrFile.makeDirectory(this.getRetFilePath());
				// 空ファイル生成
				GrFile.createFile(this.getRetFilePath() + "result.txt");
			}
			// 11/03/18 ootsubo ファイル作成と同期を取るよう修正
			this.resultWriter = GrFile.getBufferedWriter(this.getRetFilePath() + "result.txt", "UTF-8", true);
		}

		String now = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyy/MM/dd HH:mm:ss");

		this.resultWriter.write("[" + now + "]" + text);
		this.resultWriter.newLine();
		this.resultWriter.flush();
	}

	/**
	 * 処理結果ファイル格納フォルダパス取得
	 *
	 * @param companyCd
	 * @return
	 */
	private String getRetFilePath() throws IOException {
		String retFilePath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator
				+ HmConst.COMPANY_FOLDER_NAME + File.separator + this.companyCd + File.separator
				+ HmConst.BEAUTY_DIAGNOSIS_FOLDER_NAME + File.separator + HmConst.EXPORT_DATA_FOLDER_NAME
				+ File.separator;

		return retFilePath;
	}

	public void setCompanyDao(CompanyDao companyDao) {
		this.companyDao = companyDao;
	}

	public void setReservationDao(ReservationDao rDao) {
		this.rDao = rDao;
	}

	public void setBeautyDiagnosisTitleDao(BeautyDiagnosisTitleDao quesDao) {
		this.quesDao = quesDao;
	}

	public void setKarteFeatureBeautyDiagnosisDao(KarteFeatureBeautyDiagnosisDao ansDao) {
		this.ansDao = ansDao;
	}
}
