/**
 * 売上管理
 * 担当-担当日報 画面
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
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
import jp.co.groony.hm.dto.SalesStaffDailySummaryDto;
import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonLogic.Maeuke;
import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonTantoLogic.Create;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 担当-担当日報
 *
 * @author abe
 */
public class Hmma021D1Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021D1";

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

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * 出力対象開始日
	 */
	@PageScope
	public Date outputDateStart;

	/**
	 * 出力対象開始日の曜日
	 */
	@PageScope
	public String outputWeekDspStart;

	/**
	 * 出力対象終了日
	 */
	@PageScope
	public Date outputDateEnd;

	/**
	 * 出力対象終了日の曜日
	 */
	@PageScope
	public String outputWeekDspEnd;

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

	// ----- スコア合計 -----
	/**
	 * スコア合計
	 */
	@PageScope
	public Float workPointTotal;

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

	/**
	 * 選択可能最終日
	 */
	@PageScope
	public Date selMaxDate;
	/**
	 * 選択可能最小日
	 */
	@PageScope
	public Date selMinDate;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	// /**
	// * 選択可能最終日
	// */
	// @PageScope
	// public Date selMaxDate;

	/**
	 * カレンダー選択した事を示すフラグ
	 */
	@PageScope
	public boolean calendarSelected;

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

	/**
	 * 売上集計(パーティショニング)タスク処理中
	 */
	@PageScope
	public boolean salesDailySummaryDtaskProcessing = false;
	/**
	 * 売上集計(パーティショニング)タスク終了
	 */
	@PageScope
	public boolean salesDailySummaryDtaskProcessed = false;
	/**
	 * 売上集計(パーティショニング)タスクのタスクID
	 */
	@PageScope
	public Integer salesDailySummaryDtaskId;

	/**
	 * ajax 売上集計(パーティショニング)タスクのタスクID
	 */
	@PageScope
	public Integer ajaxSalesDailySummaryDtaskId;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma021D1Logic hmma021D1Logic;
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

		// 店舗グループセット
		this.initTenpoGroup(false);

		// カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		this.selMinDate = this.hmma021D1Logic.getFirstOpenDateYear(this.hansokuUserDto.getCompanyCd());

		if (null == this.analyzeSta || null == this.analyzeEnd) {
			Timestamp defaultDate = this.isCustomizeDefaultToday() ? GrDate.getSysTimestamp()
					: GrDate.addDate(GrDate.getSysTimestamp(), -1);
			this.analyzeSta = GrDate.rdownTimestamp(defaultDate, "HOUR");
			this.analyzeEnd = GrDate.rdownTimestamp(defaultDate, "HOUR");
		}

		// 出力月の確認
		if (this.month == Integer.valueOf(GrDate.timestampToStr(this.analyzeEnd, "MM"))) {
			this.analyzeEnd_3 = this.analyzeEnd_2;
		}

		// 日付引継ぎ処理
		if (this.analyzeEnd_3 != null) {

			// 日付変更あり
			if (this.analyzeSta_2 == this.analyzeSta_3 && this.analyzeEnd == this.analyzeEnd_3) {
				this.analyzeEnd = this.analyzeSta;
			} else if (this.analyzeSta_2 != this.analyzeSta) {
				this.analyzeEnd = this.analyzeSta;
			}

			if (this.analyzeEnd_2 != this.analyzeEnd_3 && this.analyzeSta == this.analyzeEnd) {
				if (this.analyzeSta_2 != this.analyzeSta_3) {
					this.analyzeEnd = this.analyzeEnd_2;
				} else if (this.analyzeSta_2 == this.analyzeSta && this.analyzeEnd_2 == this.analyzeEnd_3) {
					this.analyzeEnd = this.analyzeSta;
				} else {
					this.analyzeEnd = this.analyzeEnd_3;
				}
			} else {
				this.analyzeEnd = this.analyzeEnd_3;
			}
		}
		if (GrDate.compareToTimestamp(this.analyzeSta, this.analyzeEnd) > 0) {
			this.analyzeEnd = this.analyzeSta;
		}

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

		// 出力開始日・終了日が変更時のため
		this.kijyunDateStart = new Date(this.analyzeSta.getTime());
		this.kijyunDateEnd = new Date(this.analyzeEnd.getTime());
		this.analyzeEnd_3 = this.analyzeEnd;
		if (this.analyzeSta_2 == null && this.analyzeSta_3 == null) {
			this.analyzeEnd_2 = new Timestamp(this.kijyunDateEnd.getTime());
		} else {
			this.analyzeEnd_2 = new Timestamp(this.kijyunDateEnd.getTime());
		}

		// 出力対象開始日
		this.outputDateStart = GrDate.timestampToDate(this.analyzeSta);
		// 出力対象開始日の曜日
		this.outputWeekDspStart = GrDate.getDayOfWeek(this.outputDateStart);
		// 出力対象終了日
		this.outputDateEnd = GrDate.timestampToDate(this.analyzeEnd);
		// 出力対象終了日の曜日
		this.outputWeekDspEnd = GrDate.getDayOfWeek(this.outputDateEnd);

		this.searchDataFlag = false; // データ検索フラグ

		// カレンダー日付選択時処理
		if (true == this.calendarSelected) {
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

		// 売上集計(パーティショニング)タスク終了時
		if (this.salesDailySummaryDtaskProcessed) {
			this.doSerch();
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}

		this.calendarSelected = false;
		this.listSelected = false;
		this.haUserListSelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();

		// 担当者リスト作成
		if (null == this.schHaUserIdItems) {
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			this.schHaUserIdItems = this.hmma021D1Logic.getHaUserNameFormList(this.getHansokuUserDto().getCompanyCd(),
					officeCd, this.analyzeSta, this.analyzeEnd);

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

		this.salesDailySummaryDtaskId = null;
		this.salesDailySummaryDtaskProcessing = false;

		this.doSummarySerch();

		this.salesDailySummaryDtaskProcessed = false;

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

		// 出力対象開始日
		this.outputDateStart = GrDate.timestampToDate(this.analyzeSta);
		// 出力対象開始日の曜日
		this.outputWeekDspStart = GrDate.getDayOfWeek(this.outputDateStart);
		// 出力対象終了日
		this.outputDateEnd = GrDate.timestampToDate(this.analyzeEnd);
		// 出力対象終了日の曜日
		this.outputWeekDspEnd = GrDate.getDayOfWeek(this.outputDateEnd);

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

		// 出力期間チェック
		this.analyzeValidation(this.analyzeSta, this.analyzeEnd);

		// 集計実行
		if (!hmCommonLogic.isReadOnlySite()) { // 参照専用環境では実行しない
			if (!hmma21CommonLogic.isNoExecuteWebSalesDailySummary(this.hansokuUserDto.getCompanyCd())) {
				// 店舗が指定されていて、1営業日の場合のみ再集計する
				String openDateStart = GrDate.timestampToStr(this.analyzeSta, "yyyyMMdd");
				String openDateEnd = GrDate.timestampToStr(this.analyzeEnd, "yyyyMMdd");
				if (!this.salesDailySummaryDtaskProcessed && companyCd != null && officeCd != null
						&& !GrStr.isBlank(openDateStart) && !GrStr.isBlank(openDateEnd)
						&& GrStr.compareString(openDateStart, openDateEnd)) {
					// 未処理データがある場合、集計する
					if (this.hmma21CommonLogic.isSalesUnattended(companyCd, officeCd, openDateStart, openDateEnd,
							this.hansokuUserDto.getHaUserId())) {
						this.salesDailySummaryDtaskId = this.hmma021D1Logic.registSalesDailySummaryDTask(companyCd,
								officeCd, openDateStart);
						this.salesDailySummaryDtaskProcessing = true;
						this.salesDailySummaryDtaskProcessed = false;
						return;
					}
				}
				// その場実行はやめる
				// 売上集計作成
				// this.hmma021D1Logic.createSalesDailySummary(companyCd,
				// officeCd, GrDate.timestampToStr(this.analyzeSta, "yyyyMMdd"),
				// GrDate.timestampToStr(this.analyzeEnd, "yyyyMMdd"),
				// this.getHansokuUserDto().getHaUserId());
			} else {
				// 集計実行しない場合は未集計データの有無を確認
				this.salesUnattended = this.hmma21CommonLogic.isSalesUnattended(companyCd, officeCd,
						GrDate.timestampToStr(this.analyzeSta, "yyyyMMdd"),
						GrDate.timestampToStr(this.analyzeEnd, "yyyyMMdd"), this.hansokuUserDto.getHaUserId());
			}
		}

		// 担当者リスト作成
		if (null == this.schHaUserIdItems) {
			this.schHaUserIdItems = this.hmma021D1Logic.getHaUserNameFormList(companyCd, officeCd, this.analyzeSta,
					this.analyzeEnd);
		}

		// 職種
		this.haUserRoleName = this.hmma021D1Logic.selectUserRoleName(companyCd, this.schHaUserId);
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

		// TODO 「Hmma21CommonDto」の「openDateStart」「openDateEnd」を設定する
		String openDateStart = GrDate.dateToStr(outputDateStart, "yyyyMMdd");
		String openDateEnd = GrDate.dateToStr(outputDateEnd, "yyyyMMdd");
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

		// 勤怠時間の取得
		if (isHaUserAttendanceEnable()) {
			this.haUserAttendanceDto = this.hmma021D1Logic.selectTotalAttendanceTimeByTerm(companyCd, this.schHaUserId,
					officeCd, GrDate.dateToStr(this.outputDateStart, HmConst.FORMAT_YYYYMMDD),
					GrDate.dateToStr(this.outputDateEnd, HmConst.FORMAT_YYYYMMDD));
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

		String title = null;
		String outputMonth = null;

		if (this.outputDateStart.equals(this.outputDateEnd)) {
			title = GrDate.dateToStr(this.outputDateStart, "yyyy/MM/dd");
			outputMonth = GrDate.dateToStr(this.outputDateStart, "yyyy/MM/dd") + "(" + this.outputWeekDspStart + ")";
		} else {
			title = GrDate.dateToStr(this.outputDateStart, "yyyy/MM/dd") + "～"
					+ GrDate.dateToStr(this.outputDateEnd, "yyyy/MM/dd");
			outputMonth = GrDate.dateToStr(this.outputDateStart, "yyyy/MM/dd") + "(" + this.outputWeekDspStart + ")"
					+ "\n～\n" + GrDate.dateToStr(this.outputDateEnd, "yyyy/MM/dd") + "(" + this.outputWeekDspEnd + ")";
		}

		// pdfデータ生成
		this.hmma021D1Logic.createPdf("担当売上報告－担当日報 (" + title + ")", this.tmpFolder, this.haUserName, // 氏名
				this.haUserRoleName, // 職種
				outputMonth, this.reportUserName, // 報告者
				GrDate.dateToStr(this.reportDate, "yyyy/MM/dd") + "(" + this.reportWeekDsp + ")", // 作成日
				this.salesReportDataTantouDto, this.haUserAttendanceDto, isHaUserAttendanceEnable());

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/**
	 * 出力期間チェック
	 *
	 * @param 期間開始日付
	 * @param 期間終了日付
	 *
	 */
	protected void analyzeValidation(final Timestamp analyzeSta, final Timestamp analyzeEnd) {
		// 開始日入力チェック
		if (analyzeSta == null) {
			throw new SRuntimeException("Eapp1214");
		}

		// 終了日入力チェック
		if (analyzeEnd == null) {
			throw new SRuntimeException("Eapp1215");
		}

		// 開始日が終了日より未来日の場合は入力エラー
		final String staStr = GrDate.timestampToStr(analyzeSta, "yyyyMMdd");
		final long staLong = Long.valueOf(staStr);
		final String endStr = GrDate.timestampToStr(analyzeEnd, "yyyyMMdd");
		final long endLong = Long.valueOf(endStr);
		if (staLong > endLong) {
			throw new SRuntimeException("Iapp1215");
		}

		// 終了日に未来日が入力された場合はエラー
		final String nowtimeStr = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyyMMdd");
		final long nowtimeLong = Long.valueOf(nowtimeStr);
		if (endLong > nowtimeLong) {
			throw new SRuntimeException("Iapp1216");
		}

		// param_mastのデータ検索
		int limitDays = 31; // Defaultでは最大31日
		String daysValue = this.hmCommonLogic.getStrParam(null, null, "hmma021D9.report.limit.days");
		if (null != daysValue) {
			limitDays = Integer.parseInt(daysValue);
		}

		// 開始日付から出力期間の限界の日付を取得
		final Calendar staCal = Calendar.getInstance();
		staCal.setTime(analyzeSta);
		staCal.add(Calendar.DATE, limitDays);
		java.util.Date limitDate = staCal.getTime();
		String limitDateStr = GrDate.dateToStr(limitDate, "yyyyMMdd");
		long limitDateLong = Long.valueOf(limitDateStr);
		// 出力最大期間を超過している場合は入力エラー
		if (limitDateLong <= endLong) {
			final List<Integer> li = new ArrayList<Integer>();
			li.add(limitDays);
			throw new SRuntimeException("Iapp1217", li.toArray());
		}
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
	 * HMMA用のレイアウトHTML指定
	 *
	 * @return レイアウトファイル名
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 時間を分に変換
	 *
	 * @return 分
	 */
	public String getDispMinute(String dbTime) {
		String th[] = null;
		Integer h = 0;
		Integer m = 0;

		if (dbTime == null)
			return null;

		th = dbTime.split(":");
		h = Integer.parseInt(th[0]);
		m = Integer.parseInt(th[1]);
		m += h * 60;

		return m.toString();
	}

	/**
	 * 滞在時間と目安時間の差分をを分に変換
	 *
	 * @return 差分時間
	 */
	public String getDiffMinute(String taizai, String meyasu) {

		String th[] = null;
		String mh[] = null;
		Integer h = 0;
		Integer m = 0;

		if (taizai == null || meyasu == null)
			return null;

		th = taizai.split(":");
		mh = meyasu.split(":");
		h = Integer.parseInt(th[0]) - Integer.parseInt(mh[0]);
		m = Integer.parseInt(th[1]) - Integer.parseInt(mh[1]);
		m += h * 60;

		return m.toString();
	}

	/**
	 * 開始日と終了日が同じ場合はtrue、それ以外はfalse
	 *
	 * @author kakuta
	 *
	 * @return
	 */
	public boolean isEqualsOutputDate() {

		if (this.outputDateStart == null || this.outputDateEnd == null)
			return false;

		if (this.outputDateStart.equals(this.outputDateEnd)) {
			return true;
		}
		return false;
	}

	/**
	 * 施術担当が未選択の場合はtrue、それ以外はfalse
	 *
	 * @author kakuta
	 *
	 * @return
	 */
	public boolean isBlankSchHaUserId() {

		if (GrStr.isBlank(this.schHaUserId)) {
			return true;
		}
		return false;
	}

	/**
	 * ajax売上集計(パーティショニング)タスク終了確認
	 *
	 * @return
	 */
	public boolean ajaxIsEndSalesDailySummaryDTaskStatus() {

		return this.hmma021D1Logic.isEndSalesDailySummaryDTaskStatus(this.ajaxSalesDailySummaryDtaskId);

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
//	 */
//	private void setCustomerCount(Integer companyCd, Integer officeCd) {
//		// 客数集計検索
//		Map<String, Object> map = this.hmma021D1Logic.selectCustomerCount(companyCd,
//				officeCd, this.schHaUserId, GrDate.dateToTimestamp(this.outputDateStart),
//				GrDate.dateToTimestamp(this.outputDateEnd));
//
//		setCustomerCount(companyCd, officeCd, map, hmma21CommonLogic);
//
//	}
}
