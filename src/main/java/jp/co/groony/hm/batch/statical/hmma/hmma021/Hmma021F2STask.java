package jp.co.groony.hm.batch.statical.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Calendar;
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
import jp.co.groony.hm.batch.statical.hmma.hmma021.hmma021F2.Hmma021F2Logic;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.CreateCsvFileTaskDao;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.dto.CreateCsvFileTaskDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.HikakuJissekiDto;
import jp.co.groony.hm.dto.HikakuJissekiSubDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.CsvLogic;
import jp.co.groony.hm.logic.GoodsGroupLogic;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.logic.HmCsvByAllStoreAccountGoodsGroupImpl;
import jp.co.groony.hm.logic.HmCsvByAllStoreAccountImpl;
import jp.co.groony.hm.logic.HmCsvByAllStoreGoodsImpl;
import jp.co.groony.hm.logic.HmCsvInterface;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 商品別売上集計表(月別)をcsv出力
 *
 * @author ikemoto
 */
public abstract class Hmma021F2STask extends HmSTask {

	private static Logger clog = Logger.getLogger(Hmma021F2STask.class);

	/**
	 * パラメータマスタ（会社単位）Dao
	 */
	public CParamMastDao cParamMastDao;

	/**
	 * パラメータマスタ（会社単位）Dao
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 画面ロジック
	 */
	public transient Hmma021F2Logic hmma021F2Logic;

	// TODO:dicon追加
	/**
	 * 商品グループ共通ロジック
	 */
	public transient GoodsGroupLogic goodsGroupLogic;

	/**
	 * 検索条件項目（商品グループリスト）
	 */
	private List<GoodsGroupDto> schGoodsGroupItems;

	/**
	 * 一覧絞込みキー（商品グループ）
	 */
	private String schGoodsGroup;

	/**
	 * 比較月１検索キー
	 */
	private SalesSKey skey1;

	/**
	 * 商品名カットサイズ
	 */
	private Integer cutGdsGoodsNameSize;

	/**
	 * 比較表リスト
	 */
	private List<HikakuJissekiDto> hikakuItems;

//	private HikakuJissekiDto hikaku;
//
//	private List<HikakuJissekiSubDto> srSalesTotalCntsItems;
//
//	private HikakuJissekiSubDto srSalesTotalCnts;

	/**
	 * 基準期間
	 */
	private String hikakuDate1;

	/**
	 * 店舗グループ共通ロジック
	 */
	private TenpoGroupLogic tenpoGroupLogic;

//	/**
//	 * 内訳選択表示月('yyyy-MM')
//	 */
//	private String selMonthlyDsp;

	/**
	 * 店舗グループリスト
	 */
	private List<HikakuJissekiDto> tenpoGroup021F2Items;

	/**
	 * 店舗グループリスト タイトル
	 */
	private List<HikakuJissekiDto> title021F2Items;

	// TODO:ここまで

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	private static HmProp hmProp = new HmProp();

	/**
	 * ECサイトの契約有無
	 */
	private boolean ecSiteAble;

	/**
	 * 選択店舗グループ名
	 */
	private String selectTenpoGroupName;

	/**
	 * 税抜表示判定
	 */
	private boolean dispZeinuki;

	/**
	 * 検索条件店舗グループコード ［詳細（会計）以外］
	 */
	private String schTenpoGroup;

	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * 税込税抜パラメータ
	 */
	private static final boolean[] ZEIKOMI_ZEINUKI_ARRAY = { true, false };

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 年(基準年)
	 */
	private Integer year;

	/**
	 * 月(基準月)
	 */
	private Integer month;

	/**
	 * CSV作成バッチ制御Dao
	 */
	public CreateCsvFileTaskDao createCsvFileTaskDao;

	/**
	 * ユーザートランザクション
	 */
	public UserTransaction userTransaction;

	/**
	 * 更新ユーザー
	 */
	private static final String UPD_USER = "Hmma021F2STask";

	/**
	 * バッチ処理の実行
	 * 
	 * @throws IOException
	 */
	public void executeTask() throws IOException {

		clog.info("■■■■■商品別売上集計表(月別)CSVバッチSTART■■■■■");

		boolean wBootFlg = false;

		String dir = hmProp.rPropStr("stask.wbootfile.path");
		// String wbootFilePath =
		// "/var/www/default/hm-batch/hm-hmtl/stask/Hmma021F2STaskWBoot.ctl";
		String wbootFilePath = dir + "Hmma021F2STaskWBoot.ctl";

		// 商品別売上集計表(月別)CSVバッチの２重起動制御ファイルの確認
		if (true == GrFile.isExistFile(wbootFilePath)) {
			clog.error("商品別売上集計表(月別)CSVバッチの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了");
			wBootFlg = true;
			clog.info("■■■■■商品別売上集計表(月別)CSVバッチEND■■■■■");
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

			clog.info("■■■■■商品別売上集計表(月別)をcsv出力 START■■■■■");

			// バッチの実行時刻は早朝。前日分の売上に対して処理を実行する
			Timestamp yesterday = GrDate.addDate(GrDate.getSysTimestamp(), -1);

			List<CParamMastDto> cParamMastDtoList = cParamMastDao.selectByParamCd("Hmma021F2STask");
			if (cParamMastDtoList != null) {
				for (CParamMastDto cParamMastDto : cParamMastDtoList) {
					if (!GrStr.isBlank(cParamMastDto.getParamValue())) {

						// 会社コード保持
						this.companyCd = cParamMastDto.getCompanyCd();

						// 現会計期間分
						List<TenpoGroupDto> tenpoGroupDtoList = this.tenpoGroupDao
								.selectByCompanyCd(cParamMastDto.getCompanyCd());

						this.year = Integer.valueOf(GrDate.timestampToStr(yesterday, "yyyy"));
						this.month = Integer.valueOf(GrDate.timestampToStr(yesterday, "MM"));

						for (TenpoGroupDto tenpoGroupDto : tenpoGroupDtoList) {

							// 店舗情報の設定
							this.schTenpoGroup = String.valueOf(tenpoGroupDto.getTenpoGroupNo());
							this.selectTenpoGroupName = tenpoGroupDto.getTenpoGroupName();

							// 商品グループ取得
							this.doExportGoodsGroup();
//							this.schGoodsGroupItems = this.goodsGroupLogic.selectGoodsGroup(cParamMastDto.getCompanyCd(),
//									tenpoGroupDto.getTenpoGroupNo());

							for (GoodsGroupDto ggDto : this.schGoodsGroupItems) {

								// 商品グループ設定
								this.schGoodsGroup = ggDto.getGoodsGroup();

								clog.info("■■■■■[今月分]商品別売上集計表(月別)をcsv出力 " + " 会社コード：" + cParamMastDto.getCompanyCd()
										+ " 店舗グループNO：" + tenpoGroupDto.getTenpoGroupNo() + " 商品グループ："
										+ ggDto.getGoodsGroup() + " ■■■■■");

								// 税込用、税抜用の2回分回す
								for (boolean zeikomiZeinuki : ZEIKOMI_ZEINUKI_ARRAY) {
									// 税込税抜情報の設定
									this.dispZeinuki = zeikomiZeinuki;
									// 帳票出力
									doExport();
								}
							}

						}

						// 過去会計期間分
						CParamMastDto pastDateDto = cParamMastDao.selectById(cParamMastDto.getCompanyCd(),
								"Hmma021F2STask_past");
						if (pastDateDto != null && !GrStr.isBlank(pastDateDto.getParamValue())) {
							try {
								// パラメータマスタに出力対象の年月をハイフン区切りで保持
								String[] periodArray = pastDateDto.getParamValue().split("-");

								if (periodArray != null) {
									if (periodArray.length == 1) {
										// YYYYMM指定
										this.year = Integer.parseInt(GrStr.substring(periodArray[0], 0, 4));
										this.month = Integer.parseInt(GrStr.substring(periodArray[0], 4, 6));

										for (TenpoGroupDto tenpoGroupDto : tenpoGroupDtoList) {

											// 店舗情報の設定
											this.schTenpoGroup = String.valueOf(tenpoGroupDto.getTenpoGroupNo());
											this.selectTenpoGroupName = tenpoGroupDto.getTenpoGroupName();

											// 商品グループ取得
//											this.schGoodsGroupItems = this.goodsGroupLogic.getFormList2(
//													cParamMastDto.getCompanyCd(), tenpoGroupDto.getTenpoGroupNo());
											this.doExportGoodsGroup();

											for (GoodsGroupDto ggDto : this.schGoodsGroupItems) {
												clog.info("■■■■■[過去月分]商品別売上集計表(月別)をcsv出力 " + "対象年月：" + ":" + this.year
														+ "" + this.month + " 会社コード：" + cParamMastDto.getCompanyCd()
														+ " 店舗グループNO：" + tenpoGroupDto.getTenpoGroupNo() + " ■■■■■");

												// 商品グループ設定
												this.schGoodsGroup = ggDto.getGoodsGroup();

												// 税込用、税抜用の2回分回す
												for (boolean zeikomiZeinuki : ZEIKOMI_ZEINUKI_ARRAY) {
													// 税込税抜情報の設定
													this.dispZeinuki = zeikomiZeinuki;
													// 帳票出力
													doExport();
												}
											}

										}
									} else {
										// YYYYMM-YYYYMM指定
										String currentMonth = "";
										Timestamp currentTimestamp = GrDate.strToTimestamp(periodArray[0] + "01",
												"yyyyMMdd");
										do {
											currentMonth = GrDate.timestampToStr(currentTimestamp, "yyyyMM");

											this.year = new Integer(GrStr.substring(currentMonth, 0, 4));
											this.month = new Integer(GrStr.substring(currentMonth, 4, 6));

											for (TenpoGroupDto tenpoGroupDto : tenpoGroupDtoList) {

												// 店舗情報の設定
												this.schTenpoGroup = String.valueOf(tenpoGroupDto.getTenpoGroupNo());
												this.selectTenpoGroupName = tenpoGroupDto.getTenpoGroupName();

												// 商品グループ取得
//												this.schGoodsGroupItems = this.goodsGroupLogic.getFormList2(
//														cParamMastDto.getCompanyCd(), tenpoGroupDto.getTenpoGroupNo());
												this.doExportGoodsGroup();

												for (GoodsGroupDto ggDto : this.schGoodsGroupItems) {

													// 商品グループ設定
													this.schGoodsGroup = ggDto.getGoodsGroup();

													clog.info("■■■■■[過去月分]商品別売上集計表(月別)をcsv出力 " + "対象年月：" + this.year
															+ "" + this.month + " 会社コード：" + cParamMastDto.getCompanyCd()
															+ " 店舗グループNO：" + tenpoGroupDto.getTenpoGroupNo()
															+ " ■■■■■");

													for (boolean zeikomiZeinuki : ZEIKOMI_ZEINUKI_ARRAY) {
														// 税込税抜情報の設定
														this.dispZeinuki = zeikomiZeinuki;
														// 帳票出力
														doExport();
													}
												}
											}

											currentTimestamp = GrDate.addMonthTs(currentTimestamp, 1);

										} while (!periodArray[1].equals(currentMonth));

									}
								}

							} catch (Exception e) {
								this.exceptionPrint(e);
							}
						}

						// 変更分最大取得件数
						Integer limit = hmCommonLogic.getIntegerParam(this.companyCd, null, "Hmma021F2stask.limit");
						if (limit == null)
							limit = 200;

						// 売上変更分出力
						List<CreateCsvFileTaskDto> taskList = createCsvFileTaskDao
								.selectTask(cParamMastDto.getCompanyCd(), "0", "Hmma021F2STask", limit);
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
									// YYYYMM指定
									this.year = Integer
											.parseInt(GrStr.substring(createCsvFileTaskDto.getParamValue(), 0, 4));
									this.month = Integer
											.parseInt(GrStr.substring(createCsvFileTaskDto.getParamValue(), 4, 6));
									// 店舗グループNO設定
									this.schTenpoGroup = String.valueOf(createCsvFileTaskDto.getTenpoGroupNo());
									// 店舗部ループ名称設定
									this.selectTenpoGroupName = this.tenpoGroupDao
											.selectById(createCsvFileTaskDto.getTenpoGroupNo()).getTenpoGroupName();

									// 商品グループ取得
//									this.schGoodsGroupItems = this.goodsGroupLogic.getFormList2(
//											cParamMastDto.getCompanyCd(), createCsvFileTaskDto.getTenpoGroupNo());
									this.doExportGoodsGroup();

									for (GoodsGroupDto ggDto : this.schGoodsGroupItems) {

										// 商品グループ設定
										this.schGoodsGroup = ggDto.getGoodsGroup();

										clog.info("■■■■■[変更分]商品別売上集計表(月別)をcsv出力 " + "対象年月：" + this.year + ""
												+ this.month + " 会社コード：" + cParamMastDto.getCompanyCd() + " 店舗グループNO："
												+ this.schTenpoGroup + " ■■■■■");

										// 税込用、税抜用の2回分回す
										for (boolean zeikomiZeinuki : ZEIKOMI_ZEINUKI_ARRAY) {
											// 税込税抜情報の設定
											this.dispZeinuki = zeikomiZeinuki;
											// 帳票出力
											doExport();
										}
									}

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

			clog.info("■■■■■商品別売上集計表(月別)をcsv出力 END■■■■■");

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

		hikakuSet();

		outputCsv();

		// //ECサイトの契約有無
		// this.ecSiteAble = this.hmma021F2Logic.isEcSiteAble(this.companyCd,
		// HmConst.SERVICE_CD_EC);
		//
		// //売上実績作成
		// this.createSalesResults();
		//
		// if (this.srItems != null && !this.srItems.isEmpty()) {
		//
		// HmCsvInterface impl = new HmCsvByAllStoreAccountImpl(this.ggItems,
		// this.srItems, this.totalSrDto, this.selectTenpoGroupName,
		// null, null, this.dispZeinuki,
		// HmCsvByAllStoreAccountImpl.SelectType.TYPE_DATE,
		// this.kijyunDate, this.isPosKbn(), this.ecSiteAble, this.gsItems);
		//
		// String tmpFolder = this.companyCd + File.separator + "Hmma021F2STask"
		// + File.separator + this.schTenpoGroup;
		//
		// String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
		// File.separator;
		//
		// dir += HmConst.COMPANY_FOLDER_NAME + File.separator + tmpFolder;
		// String filename = dir + File.separator + "expdata_" +
		// String.valueOf(this.year) + GrStr.fixStr(String.valueOf(this.month),
		// 2, "0") + "_" + (this.dispZeinuki ? "zeinuki" : "zeikomi") + ".csv";
		//
		// // CSV出力ロジックのインスタンス
		// CsvLogic csvLogic = new CsvLogic(impl);
		//
		// // CSV出力
		// csvLogic.execute(dir, filename);
		// }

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

	/**
	 * 比較一覧をセット
	 * 
	 * @throws IOException
	 */
	private void hikakuSet() throws IOException {

		// 商品別月別のリアルタイム集計
		hmma021F2Logic.goodsMonthlySalesTotal(this.companyCd);

		// 選択店舗グループ名取得
		if (!GrStr.isBlank(this.schTenpoGroup))
			this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup))
					.getTenpoGroupName();

		// 選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// 商品名カットサイズセット（比較表区分名）
		this.cutGdsGoodsNameSize = this.hmCommonLogic.getIntegerParam(null, null, "hmma021F2.KbnName.cutsize");

		// ---------基準月----------
		// 年リスト+月リストから基準月セット
		if (this.month <= 9) {
//			this.selMonthlyDsp = this.hikakuDate1 = Integer.toString(this.year) + "/0" + Integer.toString(this.month);
			this.hikakuDate1 = Integer.toString(this.year) + "/0" + Integer.toString(this.month);
		} else {
//			this.selMonthlyDsp = this.hikakuDate1 = Integer.toString(this.year) + "/" + Integer.toString(this.month);
			this.hikakuDate1 = Integer.toString(this.year) + "/" + Integer.toString(this.month);
		}
		// 集計
		this.skey1 = this.hmma021F2Logic.getMonthlySkey(this.companyCd, officeCd, this.hikakuDate1, false, false,
				this.dispZeinuki);

		Integer tenpoGroupNo = new Integer(Integer.valueOf(this.schTenpoGroup));
		Integer compCd = this.companyCd;

		// ---------比較表対象店舗グループ名称セット-----------
		this.tenpoGroup021F2Items = this.hmma021F2Logic.getTenpoGroup021F2Items(compCd, officeCd, schGoodsGroup,
				cutGdsGoodsNameSize, skey1, tenpoGroupNo);

		List<HikakuJissekiDto> itemsTmp = new ArrayList<HikakuJissekiDto>();
		this.hikakuItems = null;
		this.hikakuItems = new ArrayList<HikakuJissekiDto>();
		List<Long> data = new ArrayList<Long>();
		data.add(0L);

		itemsTmp = this.hmma021F2Logic.goodsHikakuListDataSet(compCd, officeCd, schGoodsGroup, cutGdsGoodsNameSize,
				skey1, tenpoGroupNo, null, this.dispZeinuki);

		int index = 0;
		int loopcount = 0;
		Long salesTotal = new Long(0L);
		Long salesCnt = new Long(0L);
		// 総計行 編集
		for (HikakuJissekiDto itDto : itemsTmp) {
			String kbnCdBase = null;
			String kbnCdNext = null;
			if (itemsTmp.size() > index) {
				// 商品コード
				kbnCdBase = itemsTmp.get(index).getKbnCd();
				if (index + 1 < itemsTmp.size())
					kbnCdNext = itemsTmp.get(index + 1).getKbnCd();
				else
					kbnCdNext = itemsTmp.get(index).getKbnCd();

				if (kbnCdBase.toString().equals(kbnCdNext.toString())) {
					if (0 == loopcount) {
						this.hikakuItems.add(itDto); // 総計行開始
						loopcount++;
					}
					// 売上総計
					salesTotal = salesTotal + itDto.getSalTotal1();
					salesCnt = salesCnt + itDto.getSalCnt1();

					if (index + 1 == itemsTmp.size()) {
						// 最終データ処理
						int i = this.hikakuItems.size();

						this.hikakuItems.get(i - 1).setSalCnt1(salesCnt);
						this.hikakuItems.get(i - 1).setSalTotal1(salesTotal);
					}
				} else {
					// 店舗選択時（単独）
					if (0 == loopcount) {
						this.hikakuItems.add(itDto); // 総計行開始
					}
					// 売上総計
					salesTotal = salesTotal + itDto.getSalTotal1();
					salesCnt = salesCnt + itDto.getSalCnt1();

					if (0 < this.hikakuItems.size()) {
						int i = this.hikakuItems.size();

						this.hikakuItems.get(i - 1).setSalCnt1(salesCnt);
						this.hikakuItems.get(i - 1).setSalTotal1(salesTotal);
					}
					loopcount = 0;
					salesTotal = new Long(0L);
					salesCnt = new Long(0L);

				}
			}
			index++;

		}

		int dataIdx = 0;
		index = 0;
		loopcount = 0;
		List<HikakuJissekiSubDto> totalSubItems = new ArrayList<HikakuJissekiSubDto>();
		HikakuJissekiSubDto totalItems = new HikakuJissekiSubDto();
		salesTotal = new Long(0L);
		salesCnt = new Long(0L);
		// 店舗行開始 編集
		for (HikakuJissekiDto itListDto : itemsTmp) {
			String kbnCdBase = null;
			String kbnCdNext = null;
			if (itemsTmp.size() > index) {
				// 商品コード
				kbnCdBase = itemsTmp.get(index).getKbnCd();
				if (index + 1 < itemsTmp.size())
					kbnCdNext = itemsTmp.get(index + 1).getKbnCd();
				else
					kbnCdNext = itemsTmp.get(index).getKbnCd();

				if (kbnCdBase.toString().equals(kbnCdNext.toString())) {
					if (0 == loopcount) {
						loopcount++;
					}
					// 商品グループ別売上設定
					totalItems.setSalCnt2(itListDto.getSalCnt2());
					totalItems.setSalTotal2(itListDto.getSalTotal2());
					totalSubItems.add(totalItems);

					if (index + 1 == itemsTmp.size()) {
						// 最終データ処理
						this.hikakuItems.get(dataIdx).setSrSalesTotalCntsItems(totalSubItems);
					}

				} else {

					// 店舗選択時（単独）
					// 商品グループ別売上設定
					totalItems.setSalCnt2(itListDto.getSalCnt2());
					totalItems.setSalTotal2(itListDto.getSalTotal2());
					totalSubItems.add(totalItems);

					if (0 < this.hikakuItems.size()) {

						if (dataIdx < this.hikakuItems.size()) {
							this.hikakuItems.get(dataIdx).setSrSalesTotalCntsItems(totalSubItems);
						}
					}
					// 商品コードが変わったタイミング
					dataIdx++;

					loopcount = 0;
					totalSubItems = null;
					totalSubItems = new ArrayList<HikakuJissekiSubDto>();

				}
				totalItems = null;
				totalItems = new HikakuJissekiSubDto();
			}
			index++;

		}

		// 重複店舗情報の削除
		if (1 < this.tenpoGroup021F2Items.size()) {
			List<Integer> indexList = new ArrayList<Integer>();
			Integer oldThOfficeCd = this.tenpoGroup021F2Items.get(0).getThOfficeCd();
			for (int i = 1; i < this.tenpoGroup021F2Items.size(); i++) {
				Integer newThOfficeCd = this.tenpoGroup021F2Items.get(i).getThOfficeCd();
				if (oldThOfficeCd.equals(newThOfficeCd)) {
					indexList.add(i);
				}
				oldThOfficeCd = newThOfficeCd;
			}

			for (int i = indexList.size() - 1; 0 <= i; i--) {
				int no = indexList.get(i);
				this.tenpoGroup021F2Items.remove(no);
				for (HikakuJissekiDto hikakuJissekiDto : this.hikakuItems) {
					Long salCnt1 = hikakuJissekiDto.getSalCnt1();
					Long salCnt2 = hikakuJissekiDto.getSrSalesTotalCntsItems().get(no).getSalCnt2();
					hikakuJissekiDto.setSalCnt1(salCnt1 - salCnt2);

					Long salTotal1 = hikakuJissekiDto.getSalTotal1();
					Long salTotal2 = hikakuJissekiDto.getSrSalesTotalCntsItems().get(no).getSalTotal2();
					hikakuJissekiDto.setSalTotal1(salTotal1 - salTotal2);

					hikakuJissekiDto.getSrSalesTotalCntsItems().remove(no);
				}
			}
		}

		// 一覧タイトル情報
		if (null != this.tenpoGroup021F2Items) {
			this.title021F2Items = new ArrayList<HikakuJissekiDto>();
			for (HikakuJissekiDto jissekiDto : this.tenpoGroup021F2Items) {
				this.title021F2Items.add(jissekiDto);
			}
		}

		// this.max1 = this.hmma021F2Logic.getMax1();
		// this.max2 = this.hmma021F2Logic.getMax2();

	}

	/**
	 * CSV出力
	 *
	 * @return
	 */
	public void outputCsv() throws Exception {

		if (this.hikakuItems != null) {
			String kijyndate = null;
			java.sql.Date sqlDate = GrDate.getSysDate();
			if (7 == this.hikakuDate1.length()) {
				kijyndate = this.hikakuDate1 + "/01";
				java.util.Date utilDate = DateFormat.getDateInstance().parse(kijyndate);
				Calendar datetime = Calendar.getInstance();
				datetime.setTime(utilDate);
				datetime.set(Calendar.HOUR_OF_DAY, 0);
				datetime.set(Calendar.MINUTE, 0);
				datetime.set(Calendar.SECOND, 0);
				datetime.set(Calendar.MILLISECOND, 0);
				sqlDate = new java.sql.Date(datetime.getTimeInMillis());
			}

			HmCsvInterface impl = new HmCsvByAllStoreGoodsImpl(this.tenpoGroup021F2Items, this.hikakuItems,
					this.selectTenpoGroupName, HmCsvByAllStoreGoodsImpl.SelectType.TYPE_MONTH, sqlDate, this.isPosKbn(),
					this.ecSiteAble, this.dispZeinuki);
			// this.kijyunDate, this.isPosKbn(), this.ecSiteAble);

			// // CSVファイル出力パスの作成
			// StringBuilder builder = new StringBuilder(
			// this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
			// builder.append(File.separator);
			// builder.append(HmConst.SALES_TOTAL_CHART_FOLDER_NAME);
			// builder.append(File.separator);
			// builder.append(this.tmpFolder);
			//
			// // ディレクトリパス
			// String dir = builder.toString();
			//
			// builder.append(File.separator);
			// builder.append(HmConst.EXPDATA_CSV_PATH);

			String tmpFolder = this.companyCd + File.separator + "Hmma021F2STask" + File.separator + this.schTenpoGroup
					+ File.separator + this.schGoodsGroup;

			String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

			dir += HmConst.COMPANY_FOLDER_NAME + File.separator + tmpFolder;
			String filename = dir + File.separator + "expdata_" + String.valueOf(this.year)
					+ GrStr.fixStr(String.valueOf(this.month), 2, "0") + "_"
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
		this.schGoodsGroupItems = this.hmma021F2Logic.selectGoodsGroup(this.companyCd, Integer.valueOf(this.schTenpoGroup));

		if (this.schGoodsGroupItems != null && !this.schGoodsGroupItems.isEmpty()) {

			// ---------基準月----------
			// 年リスト+月リストから基準月セット
			if (this.month <= 9) {
				this.hikakuDate1 = Integer.toString(this.year) + "/0" + Integer.toString(this.month);
			} else {
				this.hikakuDate1 = Integer.toString(this.year) + "/" + Integer.toString(this.month);
			}

			String kijyndate = null;
			java.sql.Date sqlDate = GrDate.getSysDate();
			if (7 == this.hikakuDate1.length()) {
				kijyndate = this.hikakuDate1 + "/01";
				java.util.Date utilDate = DateFormat.getDateInstance().parse(kijyndate);
				Calendar datetime = Calendar.getInstance();
				datetime.setTime(utilDate);
				datetime.set(Calendar.HOUR_OF_DAY, 0);
				datetime.set(Calendar.MINUTE, 0);
				datetime.set(Calendar.SECOND, 0);
				datetime.set(Calendar.MILLISECOND, 0);
				sqlDate = new java.sql.Date(datetime.getTimeInMillis());
			}

			HmCsvInterface impl = new HmCsvByAllStoreAccountGoodsGroupImpl(this.schGoodsGroupItems,
					HmCsvByAllStoreAccountImpl.SelectType.TYPE_MONTH, sqlDate, this.isPosKbn(),
					this.ecSiteAble);

			String tmpFolder = this.companyCd + File.separator + "Hmma021F2STask" + File.separator + this.schTenpoGroup;

			String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

			dir += HmConst.COMPANY_FOLDER_NAME + File.separator + tmpFolder;
			String filename = dir + File.separator + "expdata_" + String.valueOf(this.year)
					+ GrStr.fixStr(String.valueOf(this.month), 2, "0") + "_" + "goodsGroup.csv";

			// CSV出力ロジックのインスタンス
			CsvLogic csvLogic = new CsvLogic(impl);

			// CSV出力
			csvLogic.execute(dir, filename);

		}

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

	public Hmma021F2Logic getHmma021F2Logic() {
		return hmma021F2Logic;
	}

	public void setHmma021F2Logic(Hmma021F2Logic hmma021f2Logic) {
		hmma021F2Logic = hmma021f2Logic;
	}

	public GoodsGroupLogic getGoodsGroupLogic() {
		return goodsGroupLogic;
	}

	public void setGoodsGroupLogic(GoodsGroupLogic goodsGroupLogic) {
		this.goodsGroupLogic = goodsGroupLogic;
	}

	public TenpoGroupLogic getTenpoGroupLogic() {
		return tenpoGroupLogic;
	}

	public void setTenpoGroupLogic(TenpoGroupLogic tenpoGroupLogic) {
		this.tenpoGroupLogic = tenpoGroupLogic;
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

	// public CParamMastDao getcParamMastDao() {
	// return cParamMastDao;
	// }
	//
	// public void setcParamMastDao(CParamMastDao cParamMastDao) {
	// this.cParamMastDao = cParamMastDao;
	// }
	//
	// public TenpoGroupDao getTenpoGroupDao() {
	// return tenpoGroupDao;
	// }
	//
	// public void setTenpoGroupDao(TenpoGroupDao tenpoGroupDao) {
	// this.tenpoGroupDao = tenpoGroupDao;
	// }
	//
	// public Hmma021F2Logic getHmma02184Logic() {
	// return hmma021F2Logic;
	// }
	//
	// public void setHmma021F2Logic(Hmma021F2Logic Hmma021F2Logic) {
	// this.hmma021F2Logic = Hmma021F2Logic;
	// }
	// public HmCommonLogic getHmCommonLogic() {
	// return hmCommonLogic;
	// }
	//
	// public void setHmCommonLogic(HmCommonLogic hmCommonLogic) {
	// this.hmCommonLogic = hmCommonLogic;
	// }
	//
	// public CreateCsvFileTaskDao getCreateCsvFileTaskDao() {
	// return createCsvFileTaskDao;
	// }
	//
	// public void setCreateCsvFileTaskDao(CreateCsvFileTaskDao
	// createCsvFileTaskDao) {
	// this.createCsvFileTaskDao = createCsvFileTaskDao;
	// }
	//
	// public GoodsGroupLogic getGoodsGroupLogic() {
	// return goodsGroupLogic;
	// }
	//
	// public void setGoodsGroupLogic(GoodsGroupLogic goodsGroupLogic) {
	// this.goodsGroupLogic = goodsGroupLogic;
	// }
	//
	// public TenpoGroupLogic getTenpoGroupLogic() {
	// return tenpoGroupLogic;
	// }
	//
	// public void setTenpoGroupLogic(TenpoGroupLogic tenpoGroupLogic) {
	// this.tenpoGroupLogic = tenpoGroupLogic;
	// }
	//
	// public Hmma021F2Logic getHmma021F2Logic() {
	// return hmma021F2Logic;
	// }

}
