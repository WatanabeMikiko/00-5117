/**
 * 売上管理
 * 担当-担当月報 画面
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesStaffDailySummaryDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.SalesReportTantouDto;
import jp.co.groony.hm.dto.SalesStaffDailySummaryDto;
import jp.co.groony.hm.dto.SalesStaffHelpDailySummaryDto;
import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonLogic.Maeuke;
import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonTantoLogic.Create;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 担当-担当月報
 *
 * @author abe
 */
public class Hmma021D2Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021D2";

	/*----------------------------------------------*/
	/* 検索条件 */
	/*----------------------------------------------*/

	/**
	 * 出力開始年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doCreate")
	public Timestamp analyzeSta;

	/**
	 * 出力開始年月日2
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doCreate")
	public Timestamp analyzeSta_2;

	/**
	 * 出力開始年月日3
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doCreate")
	public Timestamp analyzeSta_3;

	/**
	 * 出力終了年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doCreate")
	public Timestamp analyzeEnd;

	/**
	 * 出力終了年月日2
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doCreate")
	public Timestamp analyzeEnd_2;

	/**
	 * 出力終了年月日3
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd", target = "doCreate")
	public Timestamp analyzeEnd_3;

	/*----------------------------------------------*/
	/* PDF印刷 */
	/*----------------------------------------------*/
	/**
	 * pdfのプリント時にtrue、画面のonloadでpdfを表示する（PDF印刷）
	 */
	@PageScope
	public boolean pdfPrintFlg = false;
	/**
	 * ユーザデータURL（PDF印刷）
	 */
	@PageScope
	public String hmDataUrl = "";

	/**
	 * 出力対象月
	 */
	@PageScope
	public String outputMonth;

	/**
	 * 氏名
	 */
	@PageScope
	public String haUserName;

	/**
	 * 職種
	 */
	@PageScope
	public String haUserRoleName;

	/**
	 * 報告者名
	 */
	@PageScope
	public String reportUserName;

	/**
	 * 作成日(現在日付)
	 */
	@PageScope
	public Date reportDate;

	/**
	 * 作成日の曜日
	 */
	@PageScope
	public String reportWeekDsp;

	// ----- 売上データ -----
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalSales; // 総売上

	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalCount; // 総客数

	@PageScope
	public Float totalCustomerUnitPrice; // 客単価
	@PageScope
	public String totalCustomerUnitPriceDisp; // 客単価 表示用

	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalDiscount; // 総割引

	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalReceivable; // 売掛金残

	// ----- チケット利用 -----
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long ticketSaleUsed; // 総チケット利用額

	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long ticketHeadCount; // 総チケット利用客数

	@PageScope
	public Float ticketUsedUnitPrice; // 総チケット利用客単価
	@PageScope
	public String ticketUsedUnitPriceDisp; // 総チケット利用客単価 表示用

	// ----- 店頭販売 -----
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalSell; // 総店販売上

	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalSellCount; // 店販客数

	@PageScope
	public Float totalSellUnitPrice; // 店販客単価
	@PageScope
	public String totalSellUnitPriceDisp; // 店販客単価 表示用

	/**
	 * 社販売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long companySales;

	// ----- 技術売上 -----
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalTech; // 総技術売上

	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalTechCount; // 技術客数

	@PageScope
	public Float totalTechUnitPrice; // 技術客単価
	@PageScope
	public String totalTechUnitPriceDisp; // 技術客単価 表示用

	// ----- 指名技術売上 -----
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalNominate; // 総指名技術売上

	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalNominatePrice; // 指名料金売上

	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalNominateCount; // 指名技術客数

	@PageScope
	public Float totalNominateUnitPrice; // 指名技術客単価
	@PageScope
	public String totalNominateUnitPriceDisp; // 指名技術客単価 表示用

	/**
	 * 入会金売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long nyukaikinUriage;

	/**
	 * 解約料
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long cancellationFee;

	// ----- フリー売上 -----
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalFree; // 総フリー売上

	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalFreeCount; // フリー客数

	@PageScope
	public Float totalFreeUnitPrice; // フリー客単価
	@PageScope
	public String totalFreeUnitPriceDisp; // フリー客単価 表示用

	// ----- チケット売上 -----
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalTicket; // 総チケット売上

	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalTicketCount; // チケット客数

	@PageScope
	public Float totalTicketUnitPrice; // チケット客単価
	@PageScope
	public String totalTicketUnitPriceDisp; // チケット客単価 表示用

	/**
	 * 部門ごとの売上クラス
	 */
	@PageScope
	public List<SalesReportDataTantouDto.GroupSectionSalesItem> goodsSectionItems;

	/**
	 * 部門ごとの売上 有無
	 */
	@PageScope
	public boolean existGoodsSectionItems;

	/*----------------------------------------------*/
	/* Teeda用(GroupSectionSalesItemメンバ) */
	/*----------------------------------------------*/
	// ----- 部門別内訳 -----
	/**
	 * 部門名
	 */
	@PageScope
	public String sectionName;
	/**
	 * 売上額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long goodsSectionSales;

	/**
	 * 商品グループごとの売上クラス
	 */
	@PageScope
	public List<SalesReportDataTantouDto.GroupSalesItem> goodsGroupItems;
	/**
	 * 商品グループごとの売上クラス index
	 */
	@PageScope
	public int goodsGroupIndex;

	/**
	 * 商品グループごとの売上 有無
	 */
	@PageScope
	public boolean existGoodsGroupItems;

	// ----- 社販 商品グループ別内訳 -----
	/**
	 * 社販 商品グループごとの売上クラス
	 */
	@PageScope
	public List<SalesReportDataTantouDto.GroupSalesItem> companyGoodsGroupItems;

	/**
	 * 社販 商品グループごとの売上 有無
	 */
	@PageScope
	public boolean existCoGoodsGroupItems;

	/*----------------------------------------------*/
	/* Teeda用(GroupSalesItemメンバ) */
	/*----------------------------------------------*/
	// ----- 商品グループ別内訳 -----
	/**
	 * (社販)商品グループ名
	 */
	@PageScope
	public String sellGroupName;
	/**
	 * 売上額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long sellGroupSales;

	/**
	 * 商品グループチャージチケット利用額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long sellGroupChargeTicketsUsed;

	/**
	 * 客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long customersCount;

	/**
	 * 客単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long perCustomer;

	// ----- 次回予約管理 -----
	/**
	 * 次回予約 有無
	 *
	 * @author css m.fujiwara
	 * @since 2014.05.27
	 */
	@PageScope
	public boolean existNextReserveItems;

	/*----------------------------------------------*/
	/* Teeda用(NextReserveItemメンバ) */
	/*----------------------------------------------*/
	/**
	 * 次回予約受付数
	 *
	 * @author css m.fujiwara
	 * @since 2014.05.27
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer nextReserveCount;
	/**
	 * 次回予約率
	 *
	 * @author css m.fujiwara
	 * @since 2014.05.27
	 */
	public BigDecimal nextReservePercent;
	@PageScope
	public String nextReservePercentDisp;

	// ----- 再来店率データ -----
	// 3ヶ月
	public BigDecimal visitFirst3Month; // 新規

	public BigDecimal visitSecond3Month; // 2回目

	public BigDecimal visitThird3Month; // 3回目

	public BigDecimal visitFourth3Month; // 4回目以降

	// 画面表示用
	// 3ヶ月
	@PageScope
	public String visitFirst3MonthDisp; // 新規

	@PageScope
	public String visitSecond3MonthDisp; // 2回目

	@PageScope
	public String visitThird3MonthDisp; // 3回目

	@PageScope
	public String visitFourth3MonthDisp; // 4回目以降

	// ----- アプローチ管理 -----
	/**
	 * アプローチ管理クラス
	 */
	@PageScope
	public List<SalesReportDataTantouDto.ApproachItem> approachItems;

	/**
	 * アプローチ 有無
	 */
	@PageScope
	public boolean existApproachItems;

	/*----------------------------------------------*/
	/* Teeda用(ApproachItemメンバ) */
	/*----------------------------------------------*/
	/**
	 * 商品名
	 */
	@PageScope
	public String approachGoodsName;
	/**
	 * 成約件数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long approachContractCount;
	/**
	 * 未成約件数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long approachNocontractCount;
	/**
	 * アプローチ件数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long approachTotalCount;

	// ----- 滞在時間管理 -----
	/**
	 * 滞在時間 有無
	 */
	@PageScope
	public boolean existStayTimeItems;

	/*----------------------------------------------*/
	/* Teeda用(StayTimeItemメンバ) */
	/*----------------------------------------------*/
	/**
	 * お客様滞在時間合計
	 */
	@PageScope
	public String stayTimeTotal;
	/**
	 * 施術目安時間合計
	 */
	@PageScope
	public String stayTimeStandard;
	/**
	 * 滞在時間合計－施術目安時間合計
	 */
	@PageScope
	public String stayTimeDiff;

	// ----- スコア合計 -----
	/**
	 * スコア合計
	 */
	@PageScope
	public Float workPointTotal;

	// ----- ヘルプ売上 -----
	/**
	 * ヘルプ売上管理クラス
	 */
	@PageScope
	public List<SalesReportDataTantouDto.HelpItem> helpItems;

	/**
	 * 自店舗担当者判定
	 */
	@PageScope
	public boolean existUserForSelfOffice;

	/**
	 * ヘルプ 有無
	 */
	@PageScope
	public boolean existHelpItems;

	// ----- 勤怠管理 -------
	/**
	 * 勤怠管理：稼動時間(時)
	 */
	@PageScope
	@NumberConverter(pattern = "#0")
	public Integer workTimeHourDisp;

	/**
	 * 勤怠管理：稼動時間(分)
	 */
	@PageScope
	@NumberConverter(pattern = "00")
	public Integer workTimeMinuteDisp;

	/**
	 * 勤怠管理：休憩時間(時)
	 */
	@PageScope
	@NumberConverter(pattern = "#0")
	public Integer restTimeHourDisp;

	/**
	 * 勤怠管理：休憩時間(分)
	 */
	@PageScope
	@NumberConverter(pattern = "00")
	public Integer restTimeMinuteDisp;

	/**
	 * 勤怠管理：残業時間(時)
	 */
	@PageScope
	@NumberConverter(pattern = "#0")
	public Integer overtimeWorkHourDisp;

	/**
	 * 勤怠管理：残業時間(分)
	 */
	@PageScope
	@NumberConverter(pattern = "00")
	public Integer overtimeWorkMinuteDisp;

	/**
	 * 勤怠管理：折衝・その他時間(時)
	 */
	@PageScope
	@NumberConverter(pattern = "#0")
	public Integer otherTimeHourDisp;

	/**
	 * 勤怠管理：折衝・その他時間(分)
	 */
	@PageScope
	@NumberConverter(pattern = "00")
	public Integer otherTimeMinuteDisp;

	/*----------------------------------------------*/
	/* Teeda用(HelpItemsメンバ) */
	/*----------------------------------------------*/
	/**
	 * ヘルプ日
	 */
	@PageScope
	public String helpDate;
	/**
	 * 店舗名
	 */
	@PageScope
	public String helpOfficeName;
	/**
	 * 売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long helpSubTotal;
	/**
	 * ヘルプ売上合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long helpTotalDisp;

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/
	/**
	 * 年リスト（売上データ初年度～現年度まで）
	 */
	@PageScope
	public List<FormListDto> yearItems;

	/**
	 * 年リスト 表示ラベル
	 */
	@PageScope
	public String label;

	/**
	 * 年リスト 表示開始位置
	 */
	@PageScope
	public Integer calendarDispIndex;

	/**
	 * 基準月
	 */
	@PageScope
	public String kijyuntuki;

	/**
	 * 担当者リスト
	 */
	@PageScope
	public List<FormListDto> schHaUserIdItems;

	/**
	 * 担当者
	 */
	@SubapplicationScope
	public String schHaUserId;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 月間リスト選択した事を示すフラグ（年リストOR月リスト）
	 */
	@PageScope
	public boolean monthlySelected;

	/**
	 * 店舗グループ選択フラグ
	 */
	@PageScope
	public boolean listSelected;

	/**
	 * 担当者選択フラグ
	 */
	@PageScope
	public boolean haUserListSelected;

	/**
	 * データ検索フラグ(検索を行っていない場合は false)
	 */
	@PageScope
	public boolean searchDataFlag;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma021D2Logic Hmma021D2Logic;
	public transient Hmma21CommonLogic hmma21CommonLogic;
	public transient Hmma21CommonTantoLogic hmma21CommonTantoLogic;

	/**
	 * 日別担当別売上集計DAO
	 */
	public SalesStaffDailySummaryDao salesStaffDailySummaryDao;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 初期処理
	 *
	 * @return Class
	 * @throws IOException,
	 *             Exception
	 */
	public Class<?> initialize() throws IOException, Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd())
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		// 店舗登録なしの時対応
		if (!this.isTenpo()) {
			throw new SRuntimeException("Wapp0015");
		}

		// 年リスト取得
		this.yearItems = this.Hmma021D2Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());

		if (this.analyzeSta == null)
			this.analyzeSta = GrDate.addDate(GrDate.getSysTimestamp(), -1);
		// 当日は含めないので－1日する。(1日のとき前月にする為)
		if (GrDate.timestampToStr(this.analyzeSta, "yyyyMMdd").equals(GrDate.getSysDateTimeStr("yyyyMMdd"))) {
			this.analyzeSta = GrDate.addDate(this.analyzeSta, -1);
		}
		// 初期年取得(現年)
		if (null == this.year)
			this.year = Integer.valueOf(GrDate.timestampToStr(this.analyzeSta, "yyyy"));
		// 初期月取得(現月)
		if (null == this.month)
			this.month = Integer.valueOf(GrDate.timestampToStr(this.analyzeSta, "MM"));
		// // 出力年取得
		// if(this.year !=
		// Integer.valueOf(GrDate.timestampToStr(this.analyzeSta,"yyyy"))){
		// this.year =
		// Integer.valueOf(GrDate.timestampToStr(GrDate.addDate(this.analyzeSta,
		// 0),"yyyy"));
		// }
		// // 出力月取得
		// if( this.month !=
		// Integer.valueOf(GrDate.timestampToStr(this.analyzeSta,"MM")))
		// this.month =
		// Integer.valueOf(GrDate.timestampToStr(GrDate.addDate(this.analyzeSta,
		// 0),"MM"));

		// 店舗グループセット
		this.initTenpoGroup(false);

		// テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		// データ検索処理
		this.doSerch();

		//予約変更履歴カスタマイズ判定
		this.reservationChangeLogFlg = this.hmCommonLogic.isCustomizeReservationChangeLog(this.hansokuUserDto.getCompanyCd());

		return null;
	}

	/**
	 * 描画前処理
	 *
	 * @return Class
	 */
	public Class<?> prerender() throws ParseException {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.searchDataFlag = false; // データ検索フラグ

		// カレンダー日付選択時処理
		if (true == this.monthlySelected) {
			this.doSerch();
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
			/* Add start n.shinki 担当別営業報告スタッフ表示 */
			this.schHaUserIdItems = null;
			/* Add end n.shinki 担当別営業報告スタッフ表示 */
		}

		// 店舗切替時処理
		if (true == this.listSelected) {
			// 選択店舗グループ名取得
			if (!GrStr.isBlank(this.schTenpoGroup))
				this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup))
						.getTenpoGroupName();

			this.schHaUserId = null;
			this.schHaUserIdItems = null;
		}

		// 担当者選択
		if (true == this.haUserListSelected) {
			this.doSerch();
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}

		this.monthlySelected = false;
		this.listSelected = false;
		this.haUserListSelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();

		// カレンダー初期位置設定
		this.setCalendarDispIndex();

		// 検索対象月の日付を生成
		Calendar stCal = Calendar.getInstance();
		stCal.clear();
		stCal.set(this.year, this.month - 1, 1); // 当月始
		Calendar edCal = (Calendar) stCal.clone();
		if (this.isThisMonth()) {
			edCal.set(Calendar.DATE, Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"))); // 昨日
		} else {
			edCal.set(Calendar.DATE, edCal.getActualMaximum(Calendar.DAY_OF_MONTH)); // 当月末
		}

		Timestamp tsDate = GrDate.calendarToTimestamp(stCal);
		Timestamp edData = GrDate.calendarToTimestamp(edCal);

		// 基準日初期値セット
		if (null == this.kijyunDate) {
			if (this.isCustomizeDefaultToday()) {
				this.kijyunDate = GrDate.getSysDate();
			} else {
				this.kijyunDate = GrDate.addDate(GrDate.getSysDate(), -1);
			}
		}

		// 出力開始日・終了日をセット
		if (this.analyzeSta == null) {
			if (this.analyzeSta_2 == null && this.analyzeEnd_3 == null) {
				if (this.kijyunDateStart != null) {
					this.analyzeSta = new Timestamp(this.kijyunDateStart.getTime());
					this.analyzeEnd = new Timestamp(this.kijyunDateEnd.getTime());
				} else {
					if (this.month != Integer.valueOf(GrDate.timestampToStr(edData, "MM"))) {
						this.analyzeSta = edData;
						this.analyzeEnd = edData;
					} else {
						this.analyzeSta = edData;
						this.analyzeEnd = edData;
					}
				}
			}
		}
		// 当月末を表示するためセット
		if (this.month != Integer.valueOf(GrDate.timestampToStr(this.analyzeSta, "MM"))) {
			this.analyzeSta = edData;
			this.analyzeSta_2 = edData;
			this.analyzeSta_3 = edData;
		}

		if (this.month != Integer.valueOf(GrDate.timestampToStr(this.analyzeEnd, "MM"))) {
			this.analyzeEnd = edData;
			this.analyzeEnd_2 = edData;
			this.analyzeEnd_3 = edData;
		}

		// 担当者リスト作成
		if (null == this.schHaUserIdItems) {
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			this.schHaUserIdItems = this.Hmma021D2Logic.getHaUserNameFormList(this.getHansokuUserDto().getCompanyCd(),
					officeCd, tsDate, GrDate.calendarToTimestamp(edCal));

			/* Add start n.shinki 担当別営業報告スタッフ表示 */
			int exist = 0;
			for (int i = 0; i < this.schHaUserIdItems.size(); ++i) {
				// 選択されている担当者がリストに存在する場合
				if (this.schHaUserIdItems.get(i).getValue().equals(this.schHaUserId)) {
					exist++;
					break;
				}
			}
			if (exist == 0) {
				this.schHaUserId = null;
			}
			/* Add start n.shinki 担当別営業報告スタッフ表示 */

		}

		if (null != this.schHaUserId)
			this.searchDataFlag = true; // データ検索フラグ

		return null;
	}

	/**
	 * データ検索処理
	 *
	 * @throws NumberFormatException
	 * @throws ParseException
	 */
	private void doSerch() throws NumberFormatException, ParseException {

		// 検索対象月の日付を生成
		Calendar stCal = Calendar.getInstance();
		stCal.clear();
		stCal.set(this.year, this.month - 1, 1); // 当月始
//		Timestamp tsDate = GrDate.calendarToTimestamp(stCal);

		this.doSummarySerch();

	}


	/**
	 * データ検索処理
	 *
	 * @return
	 * @throws ParseException
	 * @throws NumberFormatException
	 */
	private void doSummarySerch() throws NumberFormatException, ParseException {

		if (null == this.schHaUserId)
			return;

		// 選択店舗グループ名取得
		if (!GrStr.isBlank(this.schTenpoGroup))
			this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup))
					.getTenpoGroupName();

		// 年リスト+月リストから基準月セット
		if (this.month <= 9) {
			this.kijyuntuki = Integer.toString(this.year) + "/0" + Integer.toString(this.month);
		} else {
			this.kijyuntuki = Integer.toString(this.year) + "/" + Integer.toString(this.month);
		}

		// 出力対象月
		this.outputMonth = this.kijyuntuki;
		// 報告者名
		this.reportUserName = this.hansokuUserDto.getHaUserName();
		// 作成日
		this.reportDate = GrDate.getSysDate();
		// 曜日取得
		this.reportWeekDsp = GrDate.getDayOfWeek(this.reportDate);
		// 会社コード
		Integer companyCd = this.hansokuUserDto.getCompanyCd();
		// 店舗コード
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// 検索対象月の日付を生成
		Calendar stCal = Calendar.getInstance();
		stCal.clear();
		stCal.set(this.year, this.month - 1, 1); // 当月始
		Calendar edCal = (Calendar) stCal.clone();
		if (this.isThisMonth()) {
			edCal.set(Calendar.DATE, Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"))); // 昨日
		} else {
			edCal.set(Calendar.DATE, edCal.getActualMaximum(Calendar.DAY_OF_MONTH)); // 当月末
		}

		Timestamp tsDate = GrDate.calendarToTimestamp(stCal);
		Timestamp edData = GrDate.calendarToTimestamp(edCal);

		// 基準日初期値セット
		if (null == this.kijyunDate) {
			if (this.isCustomizeDefaultToday()) {
				this.kijyunDate = GrDate.getSysDate();
			} else {
				this.kijyunDate = GrDate.addDate(GrDate.getSysDate(), -1);
			}
		}

		// 出力開始日・終了日をセット
		if (this.analyzeSta == null) {
			if (this.analyzeSta_2 == null && this.analyzeEnd_3 == null) {
				if (this.kijyunDateStart != null) {
					this.analyzeSta = new Timestamp(this.kijyunDateStart.getTime());
					this.analyzeEnd = new Timestamp(this.kijyunDateEnd.getTime());
				} else {
					if (this.month != Integer.valueOf(GrDate.timestampToStr(edData, "MM"))) {
						this.analyzeSta = edData;
						this.analyzeEnd = edData;
					} else {
						this.analyzeSta = edData;
						this.analyzeEnd = edData;
					}
				}
			}
		}
		// 当月末日を表示するためセット
		if (this.month != Integer.valueOf(GrDate.timestampToStr(this.analyzeSta, "MM"))) {
			this.analyzeSta = edData;
			this.analyzeSta_2 = edData;
			this.analyzeSta_3 = edData;
		} else {
			this.analyzeSta_2 = edData;
			this.analyzeSta_3 = edData;
		}

		if (this.month != Integer.valueOf(GrDate.timestampToStr(this.analyzeEnd, "MM"))) {
			this.analyzeEnd = this.analyzeSta;
			this.analyzeEnd_2 = this.analyzeEnd;
			this.analyzeEnd_3 = this.analyzeEnd;
		} else {
			this.analyzeEnd_2 = edData;
			this.analyzeEnd_3 = edData;
		}

		// 売上集計作成
		// this.Hmma021D2Logic.createSalesDailySummary(companyCd, officeCd,
		// GrDate.timestampToStr(tsDate, "yyyyMMdd"),
		// GrDate.timestampToStr(edData, "yyyyMMdd"),
		// this.getHansokuUserDto().getHaUserId());

		if (hmma21CommonLogic.isNoExecuteWebSalesDailySummary(this.hansokuUserDto.getCompanyCd())) {
			// 未集計データの有無を確認
			this.salesUnattended = this.hmma21CommonLogic.isSalesUnattended(companyCd, officeCd,
					GrDate.timestampToStr(tsDate, "yyyyMMdd"), GrDate.timestampToStr(edData, "yyyyMMdd"),
					this.hansokuUserDto.getHaUserId());
		}

		// 担当者リスト作成
		if (null == this.schHaUserIdItems) {
			this.schHaUserIdItems = this.Hmma021D2Logic.getHaUserNameFormList(companyCd, officeCd, tsDate,
					GrDate.calendarToTimestamp(edCal));
		}

		// 職種
		this.haUserRoleName = this.Hmma021D2Logic.selectUserRoleName(companyCd, this.schHaUserId);
		if (null == this.haUserRoleName)
			this.haUserRoleName = "－";

		// 氏名(担当者の氏名)
		this.haUserName = null;
		for (FormListDto userDto : this.schHaUserIdItems) {
			if (this.schHaUserId.equals(userDto.getValue())) {
				this.haUserName = userDto.getLabel();
				break;
			}
		}
		if (null == this.haUserName)
			return;

		// 前受機能
		Maeuke maeuke = Maeuke.getMaeukeValue(
				Maeuke.getMaeukeValue(hmma21CommonLogic.isMaeukeAble(this.hansokuUserDto.getCompanyCd())));

		// TODO 「Hmma21CommonDto」の「openDateStart」「openDateEnd」に設定する
		String openDateStart = GrDate.timestampToStr(tsDate, "yyyyMMdd");
		String openDateEnd = GrDate.timestampToStr(edData, "yyyyMMdd");

		Hmma21CommonDto inputVo = new Hmma21CommonDto(companyCd, officeCd, openDateStart, openDateEnd, this.kijyunDate,
				this.schHaUserId, maeuke, this.haUserName);

		SalesStaffDailySummaryDto eigyohokoku = salesStaffDailySummaryDao.selectById(inputVo.companyCd,
				Integer.valueOf(this.schTenpoGroup), inputVo.openDateStart, inputVo.openDateEnd, inputVo.haUserId);

		if (eigyohokoku.getTotalSales() == null) {

			SalesStaffDailySummaryDto salesStaffDailySummaryDto = new SalesStaffDailySummaryDto();

			// 会社コード
			salesStaffDailySummaryDto.setCompanyCd(0);
			// 店舗コード
			salesStaffDailySummaryDto.setOfficeCd(0);
			// 営業日
			salesStaffDailySummaryDto.setOpenDate(null);
			// 施術担当者ID
			salesStaffDailySummaryDto.setHaUserId(null);
			// ユーザグループ
			salesStaffDailySummaryDto.setHaUserGroup(0);
			// 総売上
			salesStaffDailySummaryDto.setTotalSales(0L);
			// 現金売上
			salesStaffDailySummaryDto.setCashSales(0L);
			// クレジット売上
			salesStaffDailySummaryDto.setCreditSales(0L);
			// 商品券売上
			salesStaffDailySummaryDto.setTicketSellSales(0L);
			// 指名技術売上(チケット別)
			salesStaffDailySummaryDto.setNominateTechSales(0L);
			// 指名技術現金売上(チケット別)
			salesStaffDailySummaryDto.setNominateTechCashSales(0L);
			// 指名技術クレジット売上(チケット別)
			salesStaffDailySummaryDto.setNominateTechCreditSales(0L);
			// 指名技術商品券売上(チケット別)
			salesStaffDailySummaryDto.setNominateTechTicketSellSales(0L);
			// フリー技術売上(チケット別)
			salesStaffDailySummaryDto.setFreeTechSales(0L);
			// フリー技術現金売上(チケット別)
			salesStaffDailySummaryDto.setFreeTechCashSales(0L);
			// フリー技術クレジット売上(チケット別)
			salesStaffDailySummaryDto.setFreeTechCreditSales(0L);
			// フリー技術商品券売上(チケット別)
			salesStaffDailySummaryDto.setFreeTechTicketSellSales(0L);
			// チケット販売売上
			salesStaffDailySummaryDto.setTicketSales(0L);
			// チケット販売現金売上
			salesStaffDailySummaryDto.setTicketCashSales(0L);
			// チケット販売クレジット売上
			salesStaffDailySummaryDto.setTicketCreditSales(0L);
			// チケット販売商品券売上
			salesStaffDailySummaryDto.setTicketTicketSellSales(0L);
			// チケット利用額
			salesStaffDailySummaryDto.setUseTicket(0L);
			// 店販売上
			salesStaffDailySummaryDto.setStoreSellSales(0L);
			// 店販現金売上
			salesStaffDailySummaryDto.setStoreSellCashSales(0L);
			// 店販クレジット売上
			salesStaffDailySummaryDto.setStoreSellCreditSales(0L);
			// 店販商品券売上
			salesStaffDailySummaryDto.setStoreSellTicketSellSales(0L);
			// 社販売上
			salesStaffDailySummaryDto.setCompanySales(0L);
			// 社販現金売上
			salesStaffDailySummaryDto.setCompanyCashSales(0L);
			// 社販クレジット売上
			salesStaffDailySummaryDto.setCompanyCreditSales(0L);
			// 社販商品券売上
			salesStaffDailySummaryDto.setCompanyTicketSellSales(0L);
			// 指名料金売上
			salesStaffDailySummaryDto.setNominateSales(0L);
			// 指名料金現金売上
			salesStaffDailySummaryDto.setNominateCashSales(0L);
			// 指名料金クレジット売上
			salesStaffDailySummaryDto.setNominateCreditSales(0L);
			// 指名料金商品券売上
			salesStaffDailySummaryDto.setNominateTicketSellSales(0L);
			// 入会金売上
			salesStaffDailySummaryDto.setEntrancePriceSales(0L);
			// 入会金現金売上
			salesStaffDailySummaryDto.setEntrancePriceCashSales(0L);
			// 入会金クレジット売上
			salesStaffDailySummaryDto.setEntrancePriceCreditSales(0L);
			// 入会金商品券売上
			salesStaffDailySummaryDto.setEntrancePriceTicketSellSales(0L);
			// 解約料売上
			salesStaffDailySummaryDto.setCancellationPriceSales(0L);
			// 解約料現金売上
			salesStaffDailySummaryDto.setCancellationPriceCashSales(0L);
			// 解約料クレジット売上
			salesStaffDailySummaryDto.setCancellationPriceCreditSales(0L);
			// 解約料商品券売上
			salesStaffDailySummaryDto.setCancellationPriceTicketSellSales(0L);
			// 売掛金
			salesStaffDailySummaryDto.setReceivable(0L);
			// 総割引額
			salesStaffDailySummaryDto.setDiscountAll(0L);
			// 総割引客数
			salesStaffDailySummaryDto.setDiscountAllCount(0L);
			// 一般割引
			salesStaffDailySummaryDto.setDiscount(0L);
			// 一般技術割引(チケット別)
			salesStaffDailySummaryDto.setTechDiscount(0L);
			// 一般店販割引
			salesStaffDailySummaryDto.setStoreSellDiscount(0L);
			// 一般チケット割引
			salesStaffDailySummaryDto.setTicketDiscount(0L);
			// 一般割引(件数)
			salesStaffDailySummaryDto.setDiscountCount(0L);
			// POSクーポン割引
			salesStaffDailySummaryDto.setDiscountCoupon(0L);
			// POSクーポン技術割引(チケット別)
			salesStaffDailySummaryDto.setTechDiscountCoupon(0L);
			// POSクーポン店販割引
			salesStaffDailySummaryDto.setStoreSellDiscountCoupon(0L);
			// POSクーポンチケット割引
			salesStaffDailySummaryDto.setTicketDiscountCoupon(0L);
			// POSクーポン割引(件数)
			salesStaffDailySummaryDto.setDiscountCouponCount(0L);
			// ポイント割引
			salesStaffDailySummaryDto.setDiscountPoint(0L);
			// ポイント割引(件数)
			salesStaffDailySummaryDto.setDiscountPointCount(0L);
			// 社販割引
			salesStaffDailySummaryDto.setDiscountCompany(0L);
			// 社販割引(件数)
			salesStaffDailySummaryDto.setDiscountCompanyCount(0L);
			// 総来店客数
			salesStaffDailySummaryDto.setTotalVisitorCount(0L);
			// 売上客数
			salesStaffDailySummaryDto.setSalesVisitorCount(0L);
			// 技術売上(チケット込み)(客数)
			salesStaffDailySummaryDto.setTechTicketSellCount(0L);
			// 指名技術客数(チケット別)(客数)
			salesStaffDailySummaryDto.setNominateTechCount(0L);
			// 指名技術現金客数(チケット別)(客数)
			salesStaffDailySummaryDto.setNominateTechCashCount(0L);
			// 指名技術クレジット客数(チケット別)(客数)
			salesStaffDailySummaryDto.setNominateTechCreditCount(0L);
			// 指名技術商品券客数(チケット別)(客数)
			salesStaffDailySummaryDto.setNominateTechTicketSellCount(0L);
			// フリー技術客数(チケット別)(客数)
			salesStaffDailySummaryDto.setFreeTechCount(0L);
			// フリー技術現金客数(チケット別)(客数)
			salesStaffDailySummaryDto.setFreeTechCashCount(0L);
			// フリー技術クレジット客数(チケット別)(客数)
			salesStaffDailySummaryDto.setFreeTechCreditCount(0L);
			// フリー技術商品券客数(チケット別)(客数)
			salesStaffDailySummaryDto.setFreeTechTicketSellCount(0L);
			// チケット販売客数(客数)
			salesStaffDailySummaryDto.setTicketSalesCount(0L);
			// 店販客数(客数)
			salesStaffDailySummaryDto.setStoreSellCount(0L);
			// 店販現金客数(客数)
			salesStaffDailySummaryDto.setStoreSellCashCount(0L);
			// 店販クレジット客数(客数)
			salesStaffDailySummaryDto.setStoreSellCreditCount(0L);
			// 店販商品券客数(客数)
			salesStaffDailySummaryDto.setStoreSellTicketSellCount(0L);
			// 社販利用スタッフ数(客数)
			salesStaffDailySummaryDto.setCompanySalesCount(0L);
			// 社販現金利用スタッフ数(客数)
			salesStaffDailySummaryDto.setCompanySalesCashCount(0L);
			// 社販クレジット利用スタッフ数(客数)
			salesStaffDailySummaryDto.setCompanySalesCreditCount(0L);
			// 社販商品券利用スタッフ数(客数)
			salesStaffDailySummaryDto.setCompanySalesTicketSellCount(0L);
			// 次回予約受付数
			salesStaffDailySummaryDto.setNextReserveCount(0L);
			// 会計済予約受付数
			salesStaffDailySummaryDto.setCompletedReserveCount(0L);
			// お客様滞在時間合計
			salesStaffDailySummaryDto.setStayTimeTotal(0L);
			// 施術目安時間合計
			salesStaffDailySummaryDto.setStayTimeStandard(0L);
			// スコア
			salesStaffDailySummaryDto.setWorkPointTotal(0F);
			// 主担当者数
			salesStaffDailySummaryDto.setMainTantouCount(0L);
			// 指名客数
			salesStaffDailySummaryDto.setNominateCount(0L);
			// 登録ユーザ
			salesStaffDailySummaryDto.setRegUser(null);
			// 登録日時
			salesStaffDailySummaryDto.setRegDate(null);
			// 更新ユーザ
			salesStaffDailySummaryDto.setUpdUser(null);
			// 更新日時
			salesStaffDailySummaryDto.setTimestamp(null);
			// 総売上消費税額
			salesStaffDailySummaryDto.setTotalSalesTax(0L);
			// チケット販売売上消費税額
			salesStaffDailySummaryDto.setTicketSalesTax(0L);
			// 指名技術売上（チケット別）消費税額
			salesStaffDailySummaryDto.setNominateTechSalesTax(0L);
			// フリー技術売上（チケット別）消費税額
			salesStaffDailySummaryDto.setFreeTechSalesTax(0L);
			// 店販売上（社販抜き）消費税額
			salesStaffDailySummaryDto.setStoreSellSalesTax(0L);
			// 社販売上消費税額
			salesStaffDailySummaryDto.setCompanySalesTax(0L);
			// 指名料売上消費税額
			salesStaffDailySummaryDto.setNominateSalesTax(0L);
			// 入会金売上消費税額
			salesStaffDailySummaryDto.setEntrancePriceSalesTax(0L);
			// 解約料売上消費税額
			salesStaffDailySummaryDto.setCancellationPriceSalesTax(0L);
			// 男性客売上
			salesStaffDailySummaryDto.setManSales(0L);
			// 男性客数
			salesStaffDailySummaryDto.setManCount(0L);
			// 男性客売上消費税
			salesStaffDailySummaryDto.setManSalesTax(0L);
			// 女性客売上
			salesStaffDailySummaryDto.setWomanSales(0L);
			// 女性客数
			salesStaffDailySummaryDto.setWomanCount(0L);
			// 女性客売上消費税
			salesStaffDailySummaryDto.setWomanSalesTax(0L);
			// 性別不明客売上
			salesStaffDailySummaryDto.setOtherSales(0L);
			// 性別不明客数
			salesStaffDailySummaryDto.setOtherCount(0L);
			// 性別不明客売上消費税
			salesStaffDailySummaryDto.setOtherSalesTax(0L);
			// 新規客売上
			salesStaffDailySummaryDto.setVisitFirstSales(0L);
			// 新規客数
			salesStaffDailySummaryDto.setVisitFirstCount(0L);
			// 新規客売上消費税
			salesStaffDailySummaryDto.setVisitFirstSalesTax(0L);
			// 再来店客売上
			salesStaffDailySummaryDto.setVisitSecondSales(0L);
			// 再来店客数
			salesStaffDailySummaryDto.setVisitSecondCount(0L);
			// 再来店客売上消費税
			salesStaffDailySummaryDto.setVisitSecondSalesTax(0L);
			// 固定客売上
			salesStaffDailySummaryDto.setVisitFixSales(0L);
			// 固定客数
			salesStaffDailySummaryDto.setVisitFixCount(0L);
			// 固定客売上消費税
			salesStaffDailySummaryDto.setVisitFixSalesTax(0L);
			// ごぶさた客売上
			salesStaffDailySummaryDto.setVisitSilenceSales(0L);
			// ごぶさた客数
			salesStaffDailySummaryDto.setVisitSilenceCount(0L);
			// ごぶさた客売上消費税
			salesStaffDailySummaryDto.setVisitSilenceSalesTax(0L);

			// 総来店客数
			salesStaffDailySummaryDto.setPastTotalVisitorCount(0L);
			// 売上客数
			salesStaffDailySummaryDto.setPastSalesVisitorCount(0L);
			// 指名客数
			salesStaffDailySummaryDto.setPastNominateCount(0L);
			// フリー客数
			salesStaffDailySummaryDto.setPastFreeCount(0L);
			// 女性客数
			salesStaffDailySummaryDto.setPastFemaleCount(0L);
			// 男性客数
			salesStaffDailySummaryDto.setPastMaleCount(0L);
			// 性別不明客数
			salesStaffDailySummaryDto.setPastOtherCount(0L);

			// 画面表示プロパティ＆PDFプロパティに値セット
			Create create = hmma21CommonTantoLogic.create(inputVo, salesStaffDailySummaryDto).execute();
			salesReportDataTantoMappingToPageAndPdf(create, this, salesReportDataTantouDto);

		} else {

			// 画面表示プロパティ＆PDFプロパティに値セット
			Create create = hmma21CommonTantoLogic.create(inputVo, eigyohokoku).execute();
			salesReportDataTantoMappingToPageAndPdf(create, this, salesReportDataTantouDto);
		}

		// TicketItems ticketItems =
		// hmma21CommonTantoLogic.createTicketItems(inputVo).execute();
		//
		// ProceedsSummary proceedsSummary =
		// hmma21CommonTantoLogic.createProceedsSummary(eigyohokoku,
		// ticketItems)
		// .execute();
		// Beans.copy(proceedsSummary, this).execute();
		// Beans.copy(proceedsSummary, this.salesReportDataTantouDto).execute();
		//
		// GoodsGroupItems items =
		// hmma21CommonTantoLogic.createGoodsGroupItems(inputVo).execute();
		// this.existGoodsGroupItems = items.existGoodsGroupItems;
		// this.goodsGroupItems = items.goodsGroupItems;
		// this.salesReportDataTantouDto.setGoodsGroupItems(items.goodsGroupItems);
		//
		// ApproachItems approachItems =
		// hmma21CommonTantoLogic.createApproachItems(inputVo).execute();
		// this.existApproachItems = approachItems.existApproachItems;
		// this.approachItems = approachItems.approachItems;
		// this.salesReportDataTantouDto.setApproachItems(approachItems.approachItems);
		//
		// StayTime stayTime =
		// hmma21CommonTantoLogic.createStayTime(eigyohokoku).execute();
		// Beans.copy(stayTime, this).execute();
		// Beans.copy(stayTime, this.salesReportDataTantouDto).execute();
		//
		// Score score =
		// hmma21CommonTantoLogic.createScore(eigyohokoku).execute();
		// Beans.copy(score, this).execute();
		// Beans.copy(score, this.salesReportDataTantouDto).execute();

		if (!this.isRestartRateDisable()) {
			// 再来店率データ
			Calendar cal0m = Calendar.getInstance();
			cal0m.clear();
			cal0m.set(this.year, this.month - 1, 1); // 当月の月始
			cal0m.set(Calendar.DATE, cal0m.getActualMaximum(Calendar.DAY_OF_MONTH)); // 当月の月末
	
			Calendar cal2m = Calendar.getInstance();
			cal2m.clear();
			cal2m.set(this.year, this.month - 3, 1); // 2ヵ月前の月始
	
			// 3ヶ月
			List<SalesReportTantouDto> revisit3MonthsDtoList = this.Hmma021D2Logic.selectRivisitMonths(companyCd, officeCd,
					GrDate.calendarToTimestamp(cal2m), GrDate.calendarToTimestamp(cal0m), this.schHaUserId);
			// 新規
			this.visitFirst3Month = revisit3MonthsDtoList.get(0).getRevisitTotalPercent();
			this.salesReportDataTantouDto.setVisitFirst3Month(this.visitFirst3Month);
	
			this.visitFirst3MonthDisp = this.Hmma021D2Logic
					.roundHalfUp(String.valueOf(this.visitFirst3Month.multiply(new BigDecimal(100)).floatValue()), 1);
			this.salesReportDataTantouDto.setVisitFirst3MonthDisp(this.visitFirst3MonthDisp);
			// 2回目
			this.visitSecond3Month = revisit3MonthsDtoList.get(1).getRevisitTotalPercent();
			this.salesReportDataTantouDto.setVisitSecond3Month(this.visitSecond3Month);
	
			this.visitSecond3MonthDisp = this.Hmma021D2Logic
					.roundHalfUp(String.valueOf(this.visitSecond3Month.multiply(new BigDecimal(100)).floatValue()), 1);
			this.salesReportDataTantouDto.setVisitSecond3MonthDisp(this.visitSecond3MonthDisp);
			// 3回目
			this.visitThird3Month = revisit3MonthsDtoList.get(2).getRevisitTotalPercent();
			this.salesReportDataTantouDto.setVisitThird3Month(this.visitThird3Month);
	
			this.visitThird3MonthDisp = this.Hmma021D2Logic
					.roundHalfUp(String.valueOf(this.visitThird3Month.multiply(new BigDecimal(100)).floatValue()), 1);
			this.salesReportDataTantouDto.setVisitThird3MonthDisp(this.visitThird3MonthDisp);
			// 4回目以降
			this.visitFourth3Month = revisit3MonthsDtoList.get(3).getRevisitTotalPercent();
			this.salesReportDataTantouDto.setVisitFourth3Month(this.visitFourth3Month);
	
			this.visitFourth3MonthDisp = this.Hmma021D2Logic
					.roundHalfUp(String.valueOf(this.visitFourth3Month.multiply(new BigDecimal(100)).floatValue()), 1);
			this.salesReportDataTantouDto.setVisitFourth3MonthDisp(this.visitFourth3MonthDisp);
		}

		// ----- ヘルプ売上 -----
		this.existUserForSelfOffice = this.Hmma021D2Logic.getExistUserForSelfOffice(companyCd, officeCd,
				this.schHaUserId);
		// 自店舗の担当の場合のみヘルプ売上を取得表示する
		if (this.existUserForSelfOffice) {
			Long helpSalesTotal = 0L;
			List<SalesReportDataTantouDto.HelpItem> helpSalesItemList = new ArrayList<SalesReportDataTantouDto.HelpItem>();
			List<SalesStaffHelpDailySummaryDto> sshdsList = this.Hmma021D2Logic.selectHelpSalesList(companyCd, officeCd,
					openDateStart, openDateEnd, this.schHaUserId);
			if (null != sshdsList && 0 < sshdsList.size())
				this.existHelpItems = true;
			else
				this.existHelpItems = false;

			for (SalesStaffHelpDailySummaryDto sshdsDto : sshdsList) {
				SalesReportDataTantouDto.HelpItem helpItem = new SalesReportDataTantouDto().new HelpItem();
				helpItem.setHelpDate(sshdsDto.getHelpDate()); // ヘルプ日
				helpItem.setHelpOfficeName(sshdsDto.getHelpOfficeName()); // オフィス名
				helpItem.setHelpSubTotal(sshdsDto.getHelpSales()); // 売上
				helpSalesTotal += sshdsDto.getHelpSales(); // 売上合計

				helpSalesItemList.add(helpItem);
			}
			this.salesReportDataTantouDto.setIsHelpDisp(true);
			this.salesReportDataTantouDto.setHelpList(helpSalesItemList);
			this.salesReportDataTantouDto.setHelpTotal(helpSalesTotal);
			this.helpItems = helpSalesItemList;
			this.helpTotalDisp = helpSalesTotal;
		} else {
			this.salesReportDataTantouDto.setIsHelpDisp(false);
		}

		// 勤怠時間の取得
		if (isHaUserAttendanceEnable()) {
			this.haUserAttendanceDto = this.Hmma021D2Logic.selectTotalAttendanceTimeByTerm(companyCd, this.schHaUserId,
					officeCd, GrDate.dateToStr(stCal.getTime(), HmConst.FORMAT_YYYYMMDD),
					GrDate.dateToStr(edCal.getTime(), HmConst.FORMAT_YYYYMMDD));
			if (this.haUserAttendanceDto == null) {
				setDefaultAttendanceTime();
			}
			this.workTimeHourDisp = setDispAttendanceHourTime(this.haUserAttendanceDto.getWorkTime());
			this.workTimeMinuteDisp = setDispAttendanceMinitusTime(this.haUserAttendanceDto.getWorkTime());
			this.restTimeHourDisp = setDispAttendanceHourTime(this.haUserAttendanceDto.getRestTime());
			this.restTimeMinuteDisp = setDispAttendanceMinitusTime(this.haUserAttendanceDto.getRestTime());
			this.otherTimeHourDisp = setDispAttendanceHourTime(this.haUserAttendanceDto.getOtherTime());
			this.otherTimeMinuteDisp = setDispAttendanceMinitusTime(this.haUserAttendanceDto.getOtherTime());
			this.overtimeWorkHourDisp = setDispAttendanceHourTime(this.haUserAttendanceDto.getOvertimeWork());
			this.overtimeWorkMinuteDisp = setDispAttendanceMinitusTime(this.haUserAttendanceDto.getOvertimeWork());
		}
	}

	/**
	 * カレンダーの初期表示位置
	 *
	 * @return
	 */
	private void setCalendarDispIndex() {
		if (this.yearItems.size() <= 5) {
			this.calendarDispIndex = 0;
			return;
		}
		for (int index = 0; index < this.yearItems.size(); index++) {
			if (Integer.valueOf(this.yearItems.get(index).getLabel()).equals(this.year)) {
				Integer retIndex = index - 2;
				if (retIndex < 0) {
					this.calendarDispIndex = 0;
					return;
				} else if (retIndex > this.yearItems.size() - 5) {
					this.calendarDispIndex = this.yearItems.size() - 5;
					return;
				} else {
					this.calendarDispIndex = retIndex;
					return;
				}
			}
		}
		this.calendarDispIndex = 0;

	}

	/**
	 * PDF印刷
	 *
	 * @return なし
	 */
	@TakeOver(type = TakeOverType.NEVER)
	public Class<?> doPdfPrint() throws Exception {

		if (true != this.searchDataFlag)
			return null;

		this.pdfPrintFlg = false;

		// tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator
				+ HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		// pdfデータ生成
		this.Hmma021D2Logic.createPdf("担当売上報告－担当月報 (" + this.outputMonth + ")", this.tmpFolder, this.haUserName, // 氏名
				this.haUserRoleName, // 職種
				this.outputMonth, // 年月
				this.reportUserName, // 報告者
				GrDate.dateToStr(this.reportDate, "yyyy/MM/dd") + "(" + this.reportWeekDsp + ")", // 作成日
				this.salesReportDataTantouDto, this.haUserAttendanceDto, this.isHaUserAttendanceEnable(), this.isRestartRateDisable());

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/
	/**
	 * 店舗切り替えボタン表示可否判定
	 *
	 * @return true:表示、false:非表示
	 */
	public boolean getTenpoGroup() {

		if (!HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn)) {
			// 表示
			return true;
		} else {
			// 非表示
			return false;
		}

	}

	/**
	 * カレンダーの年のタイトルの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarTitleStyleClass() {
		if (this.year.equals(Integer.valueOf(this.label)))
			return "titleNow";
		else
			return "title";
	}

	/**
	 * カレンダーの１月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJanLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "01");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの２月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarFebLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの３月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMarLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの４月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAprLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの５月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMayLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの６月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJunLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの７月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJulLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの８月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAugLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの９月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarSepLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１０月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarOctLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１１月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarNovLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１２月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarDecLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJanAOnclick() {
		int calMonth = Integer.valueOf(this.label + "01");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021D2Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021D2Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021D2Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021D2Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021D2Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021D2Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021D2Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021D2Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021D2Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021D2Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021D2Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021D2Form'," + this.label + ",12)";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 *
	 * @return レイアウトファイル名
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month - 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month + 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 *
	 * @return 使用可否
	 */
	public boolean isPrevDate() {

		// Date workDate = GrDate.changeDate(this.year, this.month, 1);
		// if(GrDate.dateToStr(workDate,
		// HmConst.FORMAT_YYYYMM).compareTo(GrDate.dateToStr(this.selMinDate,
		// HmConst.FORMAT_YYYYMM)) <= 0){
		// return false;
		// }else{
		// return true;
		// }

		return true;

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 *
	 * @return 使用可否
	 */
	public boolean isNextDate() {

		//対象日が1日の場合、前月表示になるため月に+ 1した日付
		Date nextDate = GrDate.changeDate(this.year, this.month + 1, 1);

		Date workDate = GrDate.changeDate(this.year, this.month, 1);
		//基準年月が今月か？
		if (this.isThisMonth()) {

			if (GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM)
					.compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMM)) >= 0) {
				return false;
			//現在日付が1日の場合次へボタン不可
			} else if(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMMDD).equals(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD))) {
				return false;
			} else {
				return true;
			}
		} else {
			//現在日付が1日の場合次へボタン不可
			if(GrDate.dateToStr(nextDate, HmConst.FORMAT_YYYYMMDD).equals(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD))) {
				return false;
			} else {
				return true;
			}
		}

	}

	/**
	 * 商品グループ別売上リストの最後
	 * @return
	 */
	public boolean isGoodsGroupItemsLast() {
		if (this.goodsGroupItems != null && this.goodsGroupItems.size() > 0) {
    		if (this.goodsGroupIndex == this.goodsGroupItems.size()-1 ) {
    			return true;
    		} else {
    			return false;
    		}
		} else {
			return true;
		}
	}

//	/**
//	 * 客数集計情報設定
//	 * @param companyCd
//	 * @param officeCd
//	 * @param endDate
//	 * @param startDate
//	 */
//	private void setCustomerCount(Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate) {
//		// 客数集計検索
//		Map<String, Object> map = this.Hmma021D2Logic.selectCustomerCount(companyCd,
//				officeCd, this.schHaUserId, startDate, endDate);
//
//		setCustomerCount(companyCd, officeCd, map, hmma21CommonLogic);
//
//	}
}
