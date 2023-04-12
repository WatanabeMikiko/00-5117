package jp.co.groony.hm.batch.dynamic.hmma.hmma021;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.crypto.NoSuchPaddingException;

import org.apache.log4j.Logger;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesReportTotalUpDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.SalesReportTotalUpDataDto;
import jp.co.groony.hm.dto.SalesReportTotalUpGoodsDto;
import jp.co.groony.hm.logic.SalesReportTotalUpLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

/**
 * 会計詳細のエクスポートタスク
 *
 * ※HmTaskを継承する。 ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 */

public class Hmma021P1DTask extends HmDTask {

	// 子クラス用のロガー
	private static Logger clog = Logger.getLogger(Hmma021P1DTask.class);

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public HmProp hmProp;

	// 会社コード（パラメータ）
	private Integer companyCd;

	private Timestamp startDate;

	private Timestamp endDate;

	private Integer tenpoGroupNo;

	private String showAccountReceivable;

	private String salesNo;

	// アプリ利用会社情報（タスク開始時の情報）
	private CompanyDto coDto;

	/**
	 * 集計帳票 店舗別 Dao
	 */
	public SalesReportTotalUpDao salesReportTotalUpDao;

	/**
	 * 顧客 Dao
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 売上テーブルDAO
	 */
	public SalesDao salesDao;

	// キャンセル有無
	private boolean cancelFlg;

	// 予期しない例外有無
	private boolean exceptionFlg;

	/**
	 * 会社DAO(S2コンポーネント)
	 */
	private CompanyDao companyDao;


	/**
	 * 汎用マスタテーブルDAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 処理結果ファイルのライター
	 */
	private BufferedWriter resultWriter;


	private List<SalesReportTotalUpDataDto> salReportTotalUpDtoItems;

	/**
	 * 会計詳細ロジック
	 */
	public SalesReportTotalUpLogic salesReportTotalUpLogic;

	/**
	 * コンストラクタ ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name      ：スレッド名称
	 * @param companyCd ： 会社コード
	 */
	public Hmma021P1DTask(String name) {

		// スレッド名称を設定
		super(name);
	}

	/**
	 * 会計詳細のエクスポートタスク処理
	 *
	 * @return 本タスクではtrue（正常終了）のみ
	 * @throws 本タスクでは例外はすべて内部でキャッチします。（漏れがなければ・・）
	 */
	public boolean executeTask() throws Exception {

		clog.info("[executeTask]会計詳細のエクスポートタスクを開始します。---------------------------------------------");

		// 初期化
		this.cancelFlg = false;
		this.exceptionFlg = false;

		try {
			if (this.initProc()) { // タスク初期処理

				writeResultFile("会計詳細のエクスポート処理開始");

				clog.info("会計詳細データ取得");

				int allCnt = this.selectCountSalesReportTotalUpData(companyCd, tenpoGroupNo, startDate, endDate, showAccountReceivable, salesNo);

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
				writeResultFile("会計詳細のエクスポート処理完了（予期しない例外）");
				clog.error("[executeTask]会計詳細のエクスポートタスクを終了します。（予期しない例外）--------------------------");
			} else if (this.cancelFlg) {
				writeResultFile("会計詳細のエクスポート処理完了（キャンセル）");
				clog.warn("[executeTask]会計詳細のエクスポートタスクを終了します。（キャンセル）-------------------------------");
			} else {
				writeResultFile("会計詳細のエクスポート処理完了（正常）");
				clog.info("[executeTask]会計詳細のエクスポートタスクを終了します。（正常）-------------------------------------");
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
		if(this.getDtParamString(2) != null)
			this.startDate = Timestamp.valueOf(this.getDtParamString(2) + " 00:00:00.000000000");
		else
			this.startDate = null;
		if(this.getDtParamString(3) != null)
			this.endDate = Timestamp.valueOf(this.getDtParamString(3) + " 00:00:00.000000000");
		else
			this.endDate = null;
		this.tenpoGroupNo = Integer.parseInt(this.getDtParamString(4));
		this.salesNo = this.getDtParamString(5);
		this.showAccountReceivable = this.getDtParamString(6);

		// アプリ利用会社情報の取得
		this.coDto = this.companyDao.selectById(this.companyCd);

		// アプリ利用会社情報のチェック
		if (null == this.coDto) {
			clog.warn("[initProc]会社情報なし");
			return false;
		}

		// 会計詳細のエクスポートステータスの更新
		if (HmConst.EXPORT_STATUS_EXPECTED.equals(this.coDto.getSalesExportStatus())) {
			// [処理予定] → [処理中]に更新
			this.companyDao.updateSalesExportStatus(this.companyCd, HmConst.EXPORT_STATUS_IN, HmConst.BATCH_SYSTEM_USERID);
		} else {
			// [処理予定]でなければタスク終了（データ論理エラー）
			clog.error("[initProc]会計詳細データステータス不正[" + this.coDto.getSalesExportStatus() + "]");
			return false;
		}

		// 会計詳細のエクスポート日時の更新
		this.companyDao.updateSalesExportDatetime(this.companyCd, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID);

		// 会計詳細のエクスポートエラー件数を初期化
		this.companyDao.updateSalesExportErrCnt(this.companyCd, 0, HmConst.BATCH_SYSTEM_USERID);
		clog.info("[initProc]会計詳細のエクスポートタスク初期処理完了[会社コード=" + this.companyCd + "]");
		return true;
	}

	/**
	 * csvファイル出力
	 *
	 * @param args
	 */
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
					+ HmConst.SALES_FOLDER_NAME + File.separator + HmConst.EXPORT_DATA_FOLDER_NAME;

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
					+ HmConst.SALES_FOLDER_NAME + File.separator + HmConst.EXPORT_DATA_FOLDER_NAME
					+ File.separator + HmConst.RESULT_TXT_PATH;

			sFos = new FileOutputStream(sPath, true);
			sOsw = new OutputStreamWriter(sFos, "UTF-8");
			sBw = new BufferedWriter(sOsw);

			// タイトル
			List<String> titleLine = new ArrayList<String>();
			// 会計ごとタイトル
			titleLine.add("店舗名");
			titleLine.add("レシート番号");
			titleLine.add("売上営業日");
			titleLine.add("時間");
			titleLine.add("レジ担当");
			titleLine.add("顧客名");
			titleLine.add("顧客コード");
			titleLine.add("初回来院日");
			titleLine.add("最終来院日");

			// EC有り
//			if (ecSiteAble) {
//	    		titleLine.add( "送料" );
//	    		titleLine.add( "手数料" );
//			}

			titleLine.add("小計");
			titleLine.add("割引");
			titleLine.add("ポイント利用");
			titleLine.add("売上合計");
			titleLine.add("内消費税(10%)");
			titleLine.add("内消費税(8%)");
			titleLine.add("内消費税(0%)");
			titleLine.add("コースチケット");
			titleLine.add("月会費");
			titleLine.add("預り金");
			titleLine.add("売掛金");
			titleLine.add("現金支払");
			titleLine.add("クレジット支払");
			titleLine.add("金券支払");
			titleLine.add("チャージ支払");
			titleLine.add("非課税商品券売上");
			titleLine.add("施術担当者");
			titleLine.add("施術時間");
			titleLine.add("フリー／指名");

			// 商品ごとタイトル
			titleLine.add("購入商品");
			titleLine.add("区分");
			titleLine.add("単価");
			titleLine.add("数量");
			titleLine.add("小計");
			titleLine.add("割引");
			titleLine.add("商品売上");
			titleLine.add("コースチケット");
			titleLine.add("月会費");
			titleLine.add("担当名");
			titleLine.add("施術担当時間");
			titleLine.add("フリー／指名");

			// this is to write the headers into the csv
			String[] tentries = (String[]) titleLine.toArray(new String[0]);
			writer.writeNext(tentries);

			// if total data count is more than 5000, then show the export percentage in
			// units of 1000.
			// if total data count is less than 5000, then show the export percentage in
			// units of 100.
			int percentageDivision = 100;
			if (allCnt > 25000)
				percentageDivision = 5000;
			else if (allCnt > 5000)
				percentageDivision = 1000;

			int currentCnt = 0;
			int dispCntFrom = 1;
			int dispCnt = this.hmCommonLogic.getIntegerParam(this.companyCd, null, HmConst.SYNERGY_JAPAN_CSV_DISP_CNT);
			int loopCnt = 1;
			if (allCnt != 0) {
				List<SalesDto> lastOpenDateList = this.salesDao.selectLastOpenDate(companyCd, tenpoGroupNo, startDate, endDate);
				do {
					this.salReportTotalUpDtoItems = this.selectSalesReportTotalUpData(companyCd, tenpoGroupNo,
							startDate, endDate, dispCntFrom, dispCnt * loopCnt, showAccountReceivable, salesNo);

					List<String> kyaKaiinNoList = new ArrayList<String>(salReportTotalUpDtoItems.size());
					for (SalesReportTotalUpDataDto srcDto : salReportTotalUpDtoItems) {
						if (!kyaKaiinNoList.contains(srcDto.getSal_kaiin_no())) {
							kyaKaiinNoList.add(srcDto.getSal_kaiin_no());
						}
					}
					List<KokyakuDto> kokyakuDtoList = kokyakuDao.selectBySalKaiinNoList(companyCd, kyaKaiinNoList);
					HashMap<String, KokyakuDto> kokyakuDtoMap = new HashMap<String, KokyakuDto>();
					for (KokyakuDto ko : kokyakuDtoList) {
						kokyakuDtoMap.put(ko.getKyaKaiinNo(), ko);
					}
//				List<SalesDto> onePrevSalesList = this.salesDao.selectOnePreviousSales2(companyCd, kyaKaiinNoList, isDbVerUnder9());
					// 売上データは店舗毎のデータになるので、会員番号とDtoListのMapに詰める
					// データを使うときにリストから店舗コードで該当レコードを探す
					HashMap<String, List<SalesDto>> onePrevSalesMap = new HashMap<String, List<SalesDto>>();
					for (SalesDto sa : lastOpenDateList) {
						List<SalesDto> sl = null;
						String skn = sa.getSalKaiinNo();
						if (onePrevSalesMap.containsKey(skn)) {
							sl = onePrevSalesMap.get(skn);
						} else {
							sl = new ArrayList<SalesDto>();
							onePrevSalesMap.put(skn, sl);
						}
						sl.add(sa);
					}

					List<String> oneLineData = new ArrayList<String>();
					for (SalesReportTotalUpDataDto srcDto : salReportTotalUpDtoItems) {

						// 1.店舗名
						oneLineData.add(srcDto.getOf_name());

						// レシート番号
						String receiptNo;
						try {
							receiptNo = srcDto.getOffice_cd().toString() + "-" + srcDto.getSal_term_id() + "-"
									+ srcDto.getSales_no().toString();
						} catch (Exception e) {
							receiptNo = "";
						}
						oneLineData.add(receiptNo);
						// 2.会計日
						oneLineData.add(GrDate.dateToStr(srcDto.getSal_open_date(), "yyyy/MM/dd"));
						// 会計時間
						oneLineData.add(GrDate.dateToStr(srcDto.getSal_sales_date(), "HH:mm"));
						// レジ担当
						oneLineData.add(srcDto.getReg_user_name());
						// 3.顧客名
						oneLineData.add(srcDto.getKya_name());
						// 3-1. 顧客コード
						KokyakuDto kyaDto = kokyakuDtoMap.get(srcDto.getSal_kaiin_no());
						String kokyakuCd = null;
						kokyakuCd = null != kyaDto ? kyaDto.getKokyakuCd().toString() : "";
						oneLineData.add(kokyakuCd);
						// 初回来院日
						Date fvOpenDate = srcDto.getFv_open_date();
						String fvOpenDateStr = null != fvOpenDate ? GrDate.dateToStr(fvOpenDate, "yyyy/MM/dd") : "";
						oneLineData.add(fvOpenDateStr);
						// 最終来院日(最新の1つ前の来院日)
						List<SalesDto> salDtoList = onePrevSalesMap.get(srcDto.getSal_kaiin_no());
						SalesDto salDto = null;
						if (null != salDtoList) {
							for (SalesDto sd : salDtoList) {
								if (srcDto.getSal_group_sales_no() != null) {
									if (sd.getCompanyCd().equals(srcDto.getCompany_cd())
											&& sd.getOfficeCd().equals(srcDto.getOffice_cd())
											&& sd.getSalTermId().equals(srcDto.getSal_term_id())
											&& sd.getSalGroupNo().equals(srcDto.getSalGroupNo())) {
										salDto = sd;
										break;
									}
								}
								if (sd.getCompanyCd().equals(srcDto.getCompany_cd())
										&& sd.getOfficeCd().equals(srcDto.getOffice_cd())
										&& sd.getSalTermId().equals(srcDto.getSal_term_id())
										&& sd.getSalesNo().equals(srcDto.getSales_no())) {
									salDto = sd;
									break;
								}
							}
						}
						String kyaOnePreviousPurchaseDate2 = null != salDto
								? GrDate.dateToStr(salDto.getSalOpenDate(), "yyyy/MM/dd")
								: "";
						oneLineData.add(kyaOnePreviousPurchaseDate2);

//					if (ecSiteAble) {
//		    			// 送料
//		    			oneLineData.add( String.valueOf(srcDto.getSalPostage()) );
//		    			// 手数料
//		    			oneLineData.add( String.valueOf(srcDto.getSalSettlementFee()) );
//					}

						// 4.小計
						oneLineData.add(String.valueOf(srcDto.getSal_subtotal()));
						// 5.割引
						oneLineData.add(String.valueOf(srcDto.getSal_discount_all()));
						// ﾎﾟｲﾝﾄ利用
						oneLineData.add(String.valueOf(srcDto.getSal_use_point()));
						// 6.売上合計
						oneLineData.add(srcDto.getSal_sale_proceeds().toString());
						// 7.内消費税(10%/8%/0%)
						// 税率を決め打つのは筋がよくないが今回は実装に時間を割けないのでやむなしとする
						List<SalesReportTotalUpDataDto.TaxGroupDataDto> taxGroupItems = srcDto
								.getTaxGroupDataDtoItems();
						Integer salesTax_10 = 0;
						Integer salesTax_8 = 0;
						Integer salesTax_0 = 0;
						for (SalesReportTotalUpDataDto.TaxGroupDataDto taxGroupItem : taxGroupItems) {
							String taxRate = taxGroupItem.getTaxRate().toString();
							if ("10.0".equals(taxRate)) {
								salesTax_10 += taxGroupItem.getSalesTax().intValue();
							} else if ("8.0".equals(taxRate)) {
								salesTax_8 += taxGroupItem.getSalesTax().intValue();
							} else if ("0.0".equals(taxRate)) {
								salesTax_0 += taxGroupItem.getSalesTax().intValue();
							} else {
								// skip
							}
						}
						oneLineData.add(salesTax_10.toString());
						oneLineData.add(salesTax_8.toString());
						oneLineData.add(salesTax_0.toString());
						// 8.チケット利用
						oneLineData.add(String.valueOf(srcDto.getSal_course_used()));
						// 8.月会費利用
						oneLineData.add(String.valueOf(srcDto.getSal_monthly_used()));
						// 預り金
						oneLineData.add(String.valueOf(srcDto.getSal_deposit()));
						// 売掛金
						oneLineData.add(String.valueOf(srcDto.getSal_sale_proceeds_receivable()));
						// 9.現金支払
						oneLineData.add(String.valueOf(srcDto.getSal_sale_proceeds_cash()));
						// 10.クレジット支払
						oneLineData.add(String.valueOf(srcDto.getSal_sale_proceeds_credit()));
						// 金券支払
						oneLineData.add(String.valueOf(srcDto.getSal_sale_proceeds_ticket()));
						// チャージ支払
						oneLineData.add(String.valueOf(srcDto.getSal_use_charge()));
						// 非課税商品券売上
						oneLineData.add(String.valueOf(srcDto.getSal_sale_proceeds_taxfree()));
						// 12.施術担当者
						oneLineData.add(srcDto.getSal_ha_user_name());
						// 13.施術時間
						oneLineData.add(String.valueOf(srcDto.getSal_working_mins()));
						// 13.フリー／指名
						oneLineData.add(srcDto.getSal_nominate_flg_name());

						// CSV出力
						List<String> commonParam = new ArrayList<String>();
						commonParam.addAll(oneLineData); // 会計データの前に共通データを入れる
						oneLineData.clear();

						// 商品ごとデータ出力
						List<SalesReportTotalUpGoodsDto> gdsDtoItems = srcDto.getSalReportTotalUpGoodsDtoItems();
						int gdsDataCnt = gdsDtoItems.size();

						int itemIndex = 0;
						int rowSpan = 0;
						for (SalesReportTotalUpGoodsDto gdsDto : gdsDtoItems) {
							oneLineData.addAll(commonParam);

							Integer salesDetailsNo = gdsDto.getSales_details_no();
							String sadGoodsName = gdsDto.getSad_goods_name();
							String salesRoundNoCtdName = gdsDto.getSales_round_no_ctd_name();

							if (0 == rowSpan) {
								for (int i = itemIndex + 1; i < gdsDataCnt; i++) {
									SalesReportTotalUpGoodsDto tmpDto = gdsDtoItems.get(i);
									if ((salesDetailsNo != null && !salesDetailsNo.equals(tmpDto.getSales_details_no()))
											|| !GrStr.compareString(sadGoodsName, tmpDto.getSad_goods_name())
											|| !GrStr.compareString(salesRoundNoCtdName,
													tmpDto.getSales_round_no_ctd_name())) {
										break;
									}
									rowSpan++;
								}
								if (0 < rowSpan)
									rowSpan++;

								// 購入商品
								if (gdsDto.getSales_round_no_ctd_name() != null) {
									oneLineData.add(
											gdsDto.getSad_goods_name() + " " + gdsDto.getSales_round_no_ctd_name());
								} else {
									if (gdsDto.getVatReliefFlag()) {
										oneLineData.add(gdsDto.getSad_goods_name() + "※");
									} else {
										oneLineData.add(gdsDto.getSad_goods_name());
									}
								}
								// 区分
								oneLineData.add(String.valueOf(gdsDto.getGds_sales_kbn_name()));
								// 単価
								oneLineData.add(String.valueOf(gdsDto.getSad_goods_price()));
								// 数量
								oneLineData.add(String.valueOf(gdsDto.getSad_amount()));
								// 小計
								oneLineData.add(String.valueOf(gdsDto.getSad_goods_total()));
								// 割引
								oneLineData.add(String.valueOf(gdsDto.getSad_discount()));
								// 商品売上
								oneLineData.add(String.valueOf(gdsDto.getSad_proceeds()));
								// チケット
								oneLineData.add(String.valueOf(gdsDto.getSad_course_used()));
								// 月会費
								oneLineData.add(String.valueOf(gdsDto.getSad_monthly_used()));
							} else {
								// 購入商品
								oneLineData.add("");
								// 区分
								oneLineData.add("");
								// 単価
								oneLineData.add("");
								// 数量
								oneLineData.add("");
								// 小計
								oneLineData.add("");
								// 割引
								oneLineData.add("");
								// 商品売上
								oneLineData.add("");
								// チケット
								oneLineData.add("");
								// 月会費
								oneLineData.add("");
							}

							// 担当名
							oneLineData.add(gdsDto.getSad_ha_user_name());
							// 施術担当時間
							oneLineData.add(String.valueOf(gdsDto.getSad_working_mins()));
							// フリー／指名
							oneLineData.add(gdsDto.getSad_nominate_flg_name());

							// CSV出力
							writer.writeNext((String[]) oneLineData.toArray(new String[0]));
							oneLineData.clear();
							if (0 < rowSpan)
								rowSpan--;
							itemIndex++;
						} // End of for

						if ((0 != syoriCnt && 0 == syoriCnt % percentageDivision) || (allCnt == syoriCnt)) {
							// 処理パーセントセット
							this.companyDao.updateSalesExPercent(this.companyCd, syoriCnt * 100 / allCnt,
									HmConst.BATCH_SYSTEM_USERID);
							writeResultFile("エクスポート中 ： " + syoriCnt + "件完了");
						}
						++syoriCnt;
					}
					currentCnt += this.salReportTotalUpDtoItems.size();
					if(this.salReportTotalUpDtoItems.size() == 0) {
						currentCnt = allCnt;
						syoriCnt = allCnt + 1;
						// 処理パーセントセット
						this.companyDao.updateSalesExPercent(this.companyCd, 100,
								HmConst.BATCH_SYSTEM_USERID);
						writeResultFile("エクスポート中 ： " + allCnt + "件完了");
					}
					loopCnt++;
					dispCntFrom = dispCntFrom + dispCnt;
					this.salReportTotalUpDtoItems.clear();
					this.salReportTotalUpDtoItems = null;
					try {
						Thread.sleep(100);
					} catch (InterruptedException e) {
						this.exceptionPrint(e);
						clog.error("[executeTask]スレッドスリープエラー");
						this.exceptionFlg = true;
					}

				} while (currentCnt < allCnt);
			}

			// 顧客が0件の場合
			if (allCnt == 0) {
				// 処理パーセントセット
				this.companyDao.updateSalesExPercent(this.companyCd, 100, HmConst.BATCH_SYSTEM_USERID);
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
			clog.error("[csvFileControl]", ex);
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
				clog.error("[csvFileControl]", e);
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
			this.companyDao.updateSalesExportStatus(this.companyCd, HmConst.EXPORT_STATUS_ERREND,
					HmConst.BATCH_SYSTEM_USERID);
		} else if (this.cancelFlg) {
			// [キャンセル]に更新
			this.companyDao.updateSalesExportStatus(this.companyCd, HmConst.EXPORT_STATUS_CANCEL,
					HmConst.BATCH_SYSTEM_USERID);
		} else {
			// [処理完了]に更新
			this.companyDao.updateSalesExportStatus(this.companyCd, HmConst.EXPORT_STATUS_END,
					HmConst.BATCH_SYSTEM_USERID);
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
				+ HmConst.SALES_FOLDER_NAME + File.separator + HmConst.EXPORT_DATA_FOLDER_NAME + File.separator;

		return retFilePath;
	}

	public void setCompanyDao(CompanyDao companyDao) {
		this.companyDao = companyDao;
	}

	/**
	 * 指定された期間の件数を取得する
	 *
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startDate
	 * @param targetSalesNo
	 * @return
	 */
	public Integer selectCountSalesReportTotalUpData(Integer companyCd, Integer tenpoGroupNo, Timestamp startDate,
			Timestamp endDate, String showAccountReceivable, String targetSalesNo) {
		Integer officeCd = null;
		String termId = null;
		Integer salesNo = null;
		if (targetSalesNo != null) {
			List<String> targetSalesNoList = Arrays.asList(targetSalesNo.split("-"));
			if (targetSalesNoList != null) {
				if (targetSalesNoList.size() >= 3) {
					officeCd = GrNumeric.n2z(targetSalesNoList.get(0));
					termId = targetSalesNoList.get(1);
					salesNo = GrNumeric.n2z(targetSalesNoList.get(2));
				} else if (targetSalesNoList.size() == 2) {
					termId = targetSalesNoList.get(0);
					salesNo = GrNumeric.n2z(targetSalesNoList.get(1));
				} else if (targetSalesNoList.size() == 1) {
					salesNo = GrNumeric.n2z(targetSalesNoList.get(0));
				}
			}
		}
		long daysCount = 0;
		if (startDate != null && endDate != null) {
			daysCount = ((endDate.getTime() - startDate.getTime()) / 86400000) + 1; // 86400000 = 1000 * 60 * 60 * 24
		}
		return this.salesReportTotalUpDao.selectSalesReportTotalUpDataCount(companyCd, tenpoGroupNo, startDate,
				daysCount, null, null, showAccountReceivable, officeCd, termId, salesNo);
	}

	/**
	 * 指定された期間の集計データを店舗グループごとに取得する
	 *
	 * @param 会社コード
	 * @param 店舗グループ番号
	 * @param 期間の開始日
	 * @param 期間の終了日
	 * @param
	 * @return 店舗別集計データ
	 */
	public List<SalesReportTotalUpDataDto> selectSalesReportTotalUpData(Integer companyCd, Integer tenpoGroupNo,
			Timestamp startDate, Timestamp endDate, Integer dispCntFrom, Integer dispCntTo,
			String showAccountReceivable, String targetSalesNo) {
		Integer officeCd = null;
		String termId = null;
		Integer salesNo = null;
		if (targetSalesNo != null) {
			List<String> targetSalesNoList = Arrays.asList(targetSalesNo.split("-"));
			if (targetSalesNoList != null) {
				if (targetSalesNoList.size() >= 3) {
					officeCd = GrNumeric.n2z(targetSalesNoList.get(0));
					termId = targetSalesNoList.get(1);
					salesNo = GrNumeric.n2z(targetSalesNoList.get(2));
				} else if (targetSalesNoList.size() == 2) {
					termId = targetSalesNoList.get(0);
					salesNo = GrNumeric.n2z(targetSalesNoList.get(1));
				} else if (targetSalesNoList.size() == 1) {
					salesNo = GrNumeric.n2z(targetSalesNoList.get(0));
				}
			}
		}
		return this.salesReportTotalUpLogic.selectSalesReportTotalUpData(companyCd, tenpoGroupNo, startDate, endDate,
				dispCntFrom, dispCntTo, showAccountReceivable, officeCd, termId, salesNo);
	}
}
