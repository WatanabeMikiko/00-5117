package jp.co.groony.hm.batch.statical.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.NotSupportedException;
import javax.transaction.RollbackException;
import javax.transaction.Status;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.batch.statical.hmma.hmma021.hmma02184.Hmma02184Logic;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.CreateCsvFileTaskDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.dto.CreateCsvFileTaskDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.dto.SalesResultsDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.CsvLogic;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.logic.HmCsvByAllStoreAccountGoodsGroupImpl;
import jp.co.groony.hm.logic.HmCsvByAllStoreAccountGoodsSectionImpl;
import jp.co.groony.hm.logic.HmCsvByAllStoreAccountImpl;
import jp.co.groony.hm.logic.HmCsvInterface;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 会計別予算実績(月別)をcsv出力
 *
 * @author ikemoto
 */
public abstract class Hmma02184STask extends HmSTask {

	private static Logger clog = Logger.getLogger(Hmma02184STask.class);

	/**
	 * パラメータマスタ（会社単位）Dao
	 */
	private CParamMastDao cParamMastDao;

	/**
	 * パラメータマスタ（会社単位）Dao
	 */
	private TenpoGroupDao tenpoGroupDao;

	/**
	 * 画面ロジック
	 */
	private transient Hmma02184Logic hmma02184Logic;

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	private static HmProp hmProp = new HmProp();

	/**
	 * 会計期間(基準会計期間)
	 */
	private Integer accountingPeriod;

	/**
	 * ECサイトの契約有無
	 */
	private boolean ecSiteAble;

	/**
	 * 売上実績リスト
	 */
	private List<SalesResultsDto> srItems;

	/**
	 * 商品グループリスト
	 */
	private List<GoodsGroupDto> ggItems;

	/**
	 * 合計値格納
	 */
	private SalesResultsDto totalSrDto;

	/**
	 * 選択店舗グループ名
	 */
	private String selectTenpoGroupName;

	/**
	 * 基準日
	 */
	private Date kijyunDate;

	/**
	 * 税抜表示判定
	 */
	private boolean dispZeinuki;

	/**
	 * 部門リスト
	 */
	private List<GoodsSectionDto> gsItems;

	/**
	 * 検索条件店舗グループコード ［詳細（会計）以外］
	 */
	private String schTenpoGroup;

	/**
	 * システム共通ロジック
	 */
	private transient HmCommonLogic hmCommonLogic;

	/**
	 * 税込税抜パラメータ
	 */
	private static final boolean[] ZEIKOMI_ZEINUKI_ARRAY = { true, false };

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * バッチ起動前日日付
	 */
	private Date yesterday;

	/**
	 * CSV作成バッチ制御Dao
	 */
	private CreateCsvFileTaskDao createCsvFileTaskDao;

	/**
	 * ユーザートランザクション
	 */
	public UserTransaction userTransaction;

	/**
	 * 更新ユーザー
	 */
	private static final String UPD_USER = "Hmma02184STask";

	/**
	 * バッチ処理の実行
	 * 
	 * @throws IOException
	 */
	public void executeTask() throws IOException {

		clog.info("■■■■■会計別予算実績(月別)CSVバッチSTART■■■■■");

		boolean wBootFlg = false;

		String dir = hmProp.rPropStr("stask.wbootfile.path");
		// String wbootFilePath =
		// "/var/www/default/hm-batch/hm-hmtl/stask/Hmma02184STaskWBoot.ctl";
		String wbootFilePath = dir + "Hmma02184STaskWBoot.ctl";

		// 会計別予算実績(月別)CSVバッチの２重起動制御ファイルの確認
		if (true == GrFile.isExistFile(wbootFilePath)) {
			clog.error("会計別予算実績(月別)CSVバッチの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了");
			wBootFlg = true;
			clog.info("■■■■■会計別予算実績(月別)CSVバッチEND■■■■■");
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

			clog.info("■■■■■会計別予算実績(月別)をcsv出力 START■■■■■");

			// バッチの実行時刻は早朝。前日分の売上に対して処理を実行する
			Timestamp yesterday = GrDate.addDate(GrDate.getSysTimestamp(), -1);
			this.yesterday = GrDate.timestampToDate(yesterday);
			this.kijyunDate = GrDate.timestampToDate(yesterday);

			List<CParamMastDto> cParamMastDtoList = cParamMastDao.selectByParamCd("Hmma02184STask");
			if (cParamMastDtoList != null) {
				for (CParamMastDto cParamMastDto : cParamMastDtoList) {
					if (!GrStr.isBlank(cParamMastDto.getParamValue())) {

						// 会社コード保持
						this.companyCd = cParamMastDto.getCompanyCd();

						// 現会計期間分
						List<TenpoGroupDto> tenpoGroupDtoList = this.tenpoGroupDao
								.selectByCompanyCd(cParamMastDto.getCompanyCd());

						this.accountingPeriod = this.hmma02184Logic.getAccountingPeriodByDate(this.companyCd,
								this.yesterday);

						for (TenpoGroupDto tenpoGroupDto : tenpoGroupDtoList) {

							clog.info("■■■■■[今期分]会計別予算実績(月別)をcsv出力 " + " 会社コード：" + cParamMastDto.getCompanyCd()
									+ " 店舗グループNO：" + tenpoGroupDto.getTenpoGroupNo() + " ■■■■■");

							// 店舗情報の設定
							this.schTenpoGroup = String.valueOf(tenpoGroupDto.getTenpoGroupNo());
							this.selectTenpoGroupName = tenpoGroupDto.getTenpoGroupName();

							// 税込用、税抜用の2回分回す
							for (boolean zeikomiZeinuki : ZEIKOMI_ZEINUKI_ARRAY) {
								// 税込税抜情報の設定
								this.dispZeinuki = zeikomiZeinuki;
								// 帳票出力
								doExport();
							}
							doExportGoodsGroup();
							doExportGoodsSection();
						}

						// 過去会計期間分
						CParamMastDto pastDateDto = cParamMastDao.selectById(cParamMastDto.getCompanyCd(),
								"Hmma02184STask_past");
						if (pastDateDto != null && !GrStr.isBlank(pastDateDto.getParamValue())) {
							try {
								// パラメータマスタに出力対象の会計期間NOをカンマ区切りで保持
								String[] apNoAry = pastDateDto.getParamValue().split(",");

								if (apNoAry != null && apNoAry.length > 0) {
									for (String apNo : apNoAry) {
										// 会計期間NO
										this.accountingPeriod = Integer.parseInt(apNo);
										for (TenpoGroupDto tenpoGroupDto : tenpoGroupDtoList) {
											clog.info("■■■■■[前期分]会計別予算実績(月別)をcsv出力 " + "会計期間NO" + ":" + apNo + " 会社コード："
													+ cParamMastDto.getCompanyCd() + " 店舗グループNO："
													+ tenpoGroupDto.getTenpoGroupNo() + " ■■■■■");

											// 店舗情報の設定
											this.schTenpoGroup = String.valueOf(tenpoGroupDto.getTenpoGroupNo());
											this.selectTenpoGroupName = tenpoGroupDto.getTenpoGroupName();

											// 税込用、税抜用の2回分回す
											for (boolean zeikomiZeinuki : ZEIKOMI_ZEINUKI_ARRAY) {
												// 税込税抜情報の設定
												this.dispZeinuki = zeikomiZeinuki;
												// 帳票出力
												doExport();
											}
											doExportGoodsGroup();
											doExportGoodsSection();
										}
									}
								}

							} catch (Exception e) {
								this.exceptionPrint(e);
							}
						}

						// 変更分最大取得件数
						Integer limit = null;
						try {
							limit = hmCommonLogic.getIntegerParam(this.companyCd, null, "hmma02184stask.limit");
						} catch (Exception e) {
							limit = 200;
						}

						// 売上変更分出力
						List<CreateCsvFileTaskDto> taskList = createCsvFileTaskDao
								.selectTask(cParamMastDto.getCompanyCd(), "0", "Hmma02184STask", limit);
						if (taskList != null && taskList.size() > 0) {
							for (CreateCsvFileTaskDto createCsvFileTaskDto : taskList) {
								// トランザクション開始前コミット
								if (Status.STATUS_ACTIVE == this.userTransaction.getStatus()) {
									this.userTransaction.commit();
								}

								// 処理前ステータス更新(別トランザクションの開始)
								statUpdate(createCsvFileTaskDto, HmConst.SALES_DAILY_SUMMARY_PROC_STAT_PROCESSING, null,
										UPD_USER);

								try {
									// 会計期間NO設定
									this.accountingPeriod = Integer.parseInt(createCsvFileTaskDto.getParamValue());
									// 店舗グループNO設定
									this.schTenpoGroup = String.valueOf(createCsvFileTaskDto.getTenpoGroupNo());
									// 店舗部ループ名称設定
									this.selectTenpoGroupName = this.tenpoGroupDao
											.selectById(createCsvFileTaskDto.getTenpoGroupNo()).getTenpoGroupName();

									clog.info("■■■■■[変更分]会計別予算実績(月別)をcsv出力 " + "会計期間NO" + ":" + this.accountingPeriod
											+ " 会社コード：" + cParamMastDto.getCompanyCd() + " 店舗グループNO："
											+ this.schTenpoGroup + " ■■■■■");

									// 税込用、税抜用の2回分回す
									for (boolean zeikomiZeinuki : ZEIKOMI_ZEINUKI_ARRAY) {
										// 税込税抜情報の設定
										this.dispZeinuki = zeikomiZeinuki;
										// 帳票出力
										doExport();
									}
									doExportGoodsGroup();
									doExportGoodsSection();
									// 処理後ステータス更新(別トランザクションの開始)
									statUpdate(createCsvFileTaskDto, HmConst.SALES_DAILY_SUMMARY_PROC_STAT_PROCESSED,
											null, UPD_USER);
								} catch (Exception e) {
									// エラー時ステータス更新(別トランザクションの開始)
									statUpdate(createCsvFileTaskDto, HmConst.SALES_DAILY_SUMMARY_PROC_STAT_ERROR,
											e.getMessage(), UPD_USER);
								}
							}
						}
					}
				}
			}

			clog.info("■■■■■会計別予算実績(月別)をcsv出力 END■■■■■");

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
	 * ステータス更新処理
	 * 
	 * @param createCsvFileTaskDto
	 * @param salesDailySummaryProcStatProcessed
	 * @param errMsg
	 * @param updUser
	 * @throws NotSupportedException
	 * @throws SystemException
	 * @throws HeuristicMixedException
	 * @throws HeuristicRollbackException
	 * @throws RollbackException
	 * @throws InterruptedException
	 */
	private void statUpdate(CreateCsvFileTaskDto createCsvFileTaskDto, String salesDailySummaryProcStatProcessed,
			String errMsg, String updUser) throws NotSupportedException, SystemException, HeuristicMixedException,
			HeuristicRollbackException, RollbackException, InterruptedException {
		this.userTransaction.begin();
		// 処理ステータス
		createCsvFileTaskDto.setProcStat(salesDailySummaryProcStatProcessed);
		// 処理日付
		createCsvFileTaskDto.setProcDate(GrDate.getSysTimestamp());
		// 更新日付
		// createCsvFileTaskDto.setTimestamp(GrDate.getSysTimestamp());
		// 更新者
		createCsvFileTaskDto.setUpdUser(updUser);
		String msg = errMsg;
		if (!GrStr.isBlank(msg) && msg.length() > 200)
			msg = msg.substring(0, 200);
		// エラーメッセージ
		createCsvFileTaskDto.setProcResultMsg(msg);
		this.createCsvFileTaskDao.update(createCsvFileTaskDto);
		this.userTransaction.commit();
		Thread.sleep(100);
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

	/**
	 * 昨日の日付を"yyyy/MM/dd"のフォーマットの文字列で返す
	 * 
	 * @return
	 */
	public String getYesterdayStr() {
		return GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyy/MM/dd");
	}

	/**
	 * CSV出力
	 * 
	 * @throws Exception
	 */
	public void doExport() throws Exception {

		// ECサイトの契約有無
		this.ecSiteAble = this.hmma02184Logic.isEcSiteAble(this.companyCd, HmConst.SERVICE_CD_EC);

		// 売上実績作成
		this.createSalesResults();

		if (this.srItems != null && !this.srItems.isEmpty()) {

			HmCsvInterface impl = new HmCsvByAllStoreAccountImpl(this.ggItems, this.srItems, this.totalSrDto,
					this.selectTenpoGroupName, null, null, this.dispZeinuki,
					HmCsvByAllStoreAccountImpl.SelectType.TYPE_MONTH, this.kijyunDate, this.isPosKbn(), this.ecSiteAble,
					this.gsItems);

			String tmpFolder = this.companyCd + File.separator + "Hmma02184STask" + File.separator + this.schTenpoGroup;

			String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

			dir += HmConst.COMPANY_FOLDER_NAME + File.separator + tmpFolder;
			String filename = dir + File.separator + "expdata_" + accountingPeriod + "_"
					+ (this.dispZeinuki ? "zeinuki" : "zeikomi") + ".csv";

			// CSV出力ロジックのインスタンス
			CsvLogic csvLogic = new CsvLogic(impl);

			// CSV出力
			csvLogic.execute(dir, filename);
		}

	}

	/**
	 * CSV出力
	 * 
	 * @throws Exception
	 */
	public void doExportGoodsGroup() throws Exception {

		// 商品グループ取得（表の項目名部分で使用と月間売上実績に設定時のエラーチェックに使用）
		this.ggItems = this.hmma02184Logic.selectGoodsGroup(this.companyCd, Integer.valueOf(this.schTenpoGroup));

		if (this.ggItems != null && !this.ggItems.isEmpty()) {

			HmCsvInterface impl = new HmCsvByAllStoreAccountGoodsGroupImpl(this.ggItems,
					HmCsvByAllStoreAccountImpl.SelectType.TYPE_MONTH, this.kijyunDate, this.isPosKbn(),
					this.ecSiteAble);

			String tmpFolder = this.companyCd + File.separator + "Hmma02184STask" + File.separator + this.schTenpoGroup;

			String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

			dir += HmConst.COMPANY_FOLDER_NAME + File.separator + tmpFolder;
			String filename = dir + File.separator + "expdata_" + accountingPeriod + "_" + "goodsGroup.csv";

			// CSV出力ロジックのインスタンス
			CsvLogic csvLogic = new CsvLogic(impl);

			// CSV出力
			csvLogic.execute(dir, filename);

		}

	}

	/**
	 * CSV出力
	 * 
	 * @throws Exception
	 */
	public void doExportGoodsSection() throws Exception {

		// 部門を取得する
		this.gsItems = this.hmma02184Logic.selectGoodsSection(this.companyCd);

		if (this.gsItems != null && !this.gsItems.isEmpty()) {

			HmCsvInterface impl = new HmCsvByAllStoreAccountGoodsSectionImpl(this.gsItems,
					HmCsvByAllStoreAccountImpl.SelectType.TYPE_MONTH, this.kijyunDate, this.isPosKbn(),
					this.ecSiteAble);

			String tmpFolder = this.companyCd + File.separator + "Hmma02184STask" + File.separator + this.schTenpoGroup;

			String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

			dir += HmConst.COMPANY_FOLDER_NAME + File.separator + tmpFolder;
			String filename = dir + File.separator + "expdata_" + accountingPeriod + "_" + "goodsSection.csv";

			// CSV出力ロジックのインスタンス
			CsvLogic csvLogic = new CsvLogic(impl);

			// CSV出力
			csvLogic.execute(dir, filename);

		}

	}

	/**
	 * 売上実績作成
	 */
	public void createSalesResults() throws ParseException {

		// 商品グループ取得（表の項目名部分で使用と月間売上実績に設定時のエラーチェックに使用）
		this.ggItems = this.hmma02184Logic.selectGoodsGroup(this.companyCd, Integer.valueOf(this.schTenpoGroup));

		// 部門を取得する
		this.gsItems = this.hmma02184Logic.selectGoodsSection(this.companyCd);

		// 年間売上実績取得
		this.srItems = this.hmma02184Logic.selectYearlySalesResults(this.companyCd, Integer.valueOf(this.schTenpoGroup),
				this.accountingPeriod, this.ggItems, this.dispZeinuki, this.gsItems);

		// 月間売上実績の合計行取得
		this.totalSrDto = this.srItems.get(this.srItems.size() - 1);
		// 達成度が0%の場合、"-"表示に
		this.totalSrDto.setSrAchievement(
				totalSrDto.getSrAchievement() == BigDecimal.ZERO ? null : totalSrDto.getSrAchievement());
		this.srItems.remove(this.srItems.size() - 1);

	}

	/**
	 * POS区分 なければfalseを返す。 理美はfalse 飲食はtrue
	 * 
	 * @author shimajiri;2010/11/05
	 * @return
	 */
	public boolean isPosKbn() {
		String posKbn = this.hmCommonLogic.getPosKbn(this.companyCd);

		if (GrStr.isBlank(posKbn)) {
			return false;
		}
		if (posKbn.equals(HmConst.POS_SERVICE_RESTRANT)) {
			return true;
		} else {
			return false;
		}
	}

	public static String leftB(String str, Integer len, String charset) {
		if (str == null) {
			return null;
		}
		StringBuffer sb = new StringBuffer();
		int cnt = 0;

		try {
			for (int i = 0; i < str.length(); i++) {
				String tmpStr = str.substring(i, i + 1);
				byte[] b = tmpStr.getBytes(charset);
				if (cnt + b.length > len) {
					return sb.toString();
				} else {
					sb.append(tmpStr);
					cnt += b.length;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sb.toString();
	}

	public CParamMastDao getcParamMastDao() {
		return cParamMastDao;
	}

	public void setcParamMastDao(CParamMastDao cParamMastDao) {
		this.cParamMastDao = cParamMastDao;
	}

	public TenpoGroupDao getTenpoGroupDao() {
		return tenpoGroupDao;
	}

	public void setTenpoGroupDao(TenpoGroupDao tenpoGroupDao) {
		this.tenpoGroupDao = tenpoGroupDao;
	}

	public Hmma02184Logic getHmma02184Logic() {
		return hmma02184Logic;
	}

	public void setHmma02184Logic(Hmma02184Logic hmma02184Logic) {
		this.hmma02184Logic = hmma02184Logic;
	}

	public HmCommonLogic getHmCommonLogic() {
		return hmCommonLogic;
	}

	public void setHmCommonLogic(HmCommonLogic hmCommonLogic) {
		this.hmCommonLogic = hmCommonLogic;
	}

	public CreateCsvFileTaskDao getCreateCsvFileTaskDao() {
		return createCsvFileTaskDao;
	}

	public void setCreateCsvFileTaskDao(CreateCsvFileTaskDao createCsvFileTaskDao) {
		this.createCsvFileTaskDao = createCsvFileTaskDao;
	}

}
