package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.RinxReportDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 【RINX様向け専用帳票】新規管理表画面用ページクラス
 * @author t.kitagawa
 */
public class Hmma021M7Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 自画面ID（専用帳票トップ画面が表示できれば利用権限ありとする）
	 */
	private final String PAGE_ID = "hmma_hmma021_hmma021M0";

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * 出力開始年月日 ※analyzeStaが使用されていたため別に定義 datepicker.jsが使えないのでdatepicker2.jsを使用
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp startTs;
	/**
	 * 出力終了年月日 ※analyzeEndが使用されていたため別に定義 datepicker.jsが使えないのでdatepicker2.jsを使用
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp endTs;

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

	/**
	 * 出力対象月
	 */
	@PageScope
	public String outputMonth;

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
	 * 選択可能最終日
	 */
	@PageScope
	public Date selMaxDate;
	/**
	 * 選択可能最小日
	 */
	@PageScope
	public Date selMinDate;

	/**
	 * 利用会社DTO
	 */
	public KounyuServiceDto kounyuServiceDto;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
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
	 * 日付選択した事を示すフラグ
	 */
	@PageScope
	public boolean dateSelected;
	/**
	 * 日付選択した事を示すフラグ（日付表示切替用）
	 */
	@PageScope
	public boolean dateSelectedFlag;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma021M7Logic hmma021M7Logic;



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
	 * 新規リスト
	 */
	@PageScope
	public List<RinxReportDto> newSalesItems;

	/**
	 * 新規リスト（都度）
	 */
	@PageScope
	public List<RinxReportDto> newSalesEachItems;

	/**
	 * 新規リスト（売掛金）
	 */
	@PageScope
	public List<RinxReportDto> newHirePurchaseItems;

	/**
	 * 新規リスト（売掛金：都度）
	 */
	@PageScope
	public List<RinxReportDto> newHirePurchaseEachItems;

	/**
	 * 紹介・看板・その他リスト
	 */
	@PageScope
	public List<RinxReportDto> newSales2Items;

	/**
	 * 担当者別新規単価リスト
	 */
	@PageScope
	public List<RinxReportDto> haUserNewUnitPriceItems;

	/** 連番 */
	@PageScope
	public Integer rowNo;

	/** 顧客名 */
	@PageScope
	public String kyaName;

	/** 金額 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer saleProceeds;

	/** 入金 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer payment;

	/** 売掛金 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer saleProceedsReceivable;

	/** 担当者名 */
	@PageScope
	public String haUserName;

	/** 総来店数 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer totalNumberOfVisitsCnt;

	/** ネット新規 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer internetNewCnt;

	/** その他 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer otherCnt;

	/** その他単価 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer otherUnitPrice;

	/** 総額 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer totalAmount;

	/** 売掛金 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer totalSaleProceedsReceivable;

	/** 担当者別新規単価 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer haUserNewUnitPrice;

	/** 新規単価 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer newUnitPrice;

	/** 新規総額 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer newTotalAmount;

	/** 来店動機 */
	@PageScope
	public String raitenDouki;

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
		this.yearItems = this.hmma021M7Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());

		if (this.analyzeSta == null) this.analyzeSta = GrDate.getSysTimestamp();

		// 初期年取得(現年)
		if (null == this.year) this.year = Integer.valueOf(GrDate.timestampToStr(this.analyzeSta, "yyyy"));
		// 初期月取得(現月)
		if (null == this.month) this.month = Integer.valueOf(GrDate.timestampToStr(this.analyzeSta, "MM"));

		// 店舗グループセット
		this.initTenpoGroup(false);

		// カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		this.selMinDate = this.hmma021M7Logic.getFirstOpenDateYear(this.hansokuUserDto.getCompanyCd());

		// テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		// データ検索処理
		this.doSearch(false);

		return null;
	}

	/**
	 * 描画前処理
	 *
	 * @return Class
	 */
		// たまに取れないときがあるのでセッションオブジェクトの再設定
	public Class<?> prerender() throws Exception {
		this.setSessionObjects();

		// カレンダー日付選択時処理
		if (true == this.monthlySelected) {
			this.doSearch(false);
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}

		// 日付選択時処理
		if (true == this.dateSelected) {
			this.doSearch(true);
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}

		// 店舗切替時処理
		if (true == this.listSelected) {
			this.doSearch(this.dateSelectedFlag);
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}

		this.listSelected = false;
		this.monthlySelected = false;
		this.dateSelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();

		// カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}

	/**
	 * 検索処理本体
	 */
	private void doSearch(boolean dateSelectedFlag) {
		// 画面表示項目を初期化する
		initDisp(dateSelectedFlag);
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

		// 終了日に当日又は未来日が入力された場合はエラー
		final String nowtimeStr = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyyMMdd");
		final long nowtimeLong = Long.valueOf(nowtimeStr);
		if (endLong > nowtimeLong) {
			throw new SRuntimeException("Iapp1220");
		}

		// param_mastのデータ検索
		int limitDays = 31; // Defaultでは最大31日
		String daysValue = this.hmCommonLogic.getStrParam(null, null, "hmma021C2.report.limit.days");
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

		return;
	}

	private void initDisp(boolean dateSelectedFlag) {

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
		// 作成日の曜日
		this.reportWeekDsp = GrDate.getDayOfWeek(this.reportDate);
//		// オフィスコード取得
//		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// 店舗名
		this.salesReportDataTenpoDto.setTenpoName(this.selectTenpoGroupName);
		// 報告者
		this.salesReportDataTenpoDto.setReportUserName(this.reportUserName);
		// 作成日
		this.salesReportDataTenpoDto.setReportDate(this.reportDate);
		// 作成日の曜日
		this.salesReportDataTenpoDto.setReportWeekDsp(this.reportWeekDsp);

		// 基準日初期値セット
		if (null == this.kijyunDate) this.kijyunDate = GrDate.getSysDate();

		// 出力開始日・終了日をセット
		if (this.analyzeSta == null) {
			if (this.kijyunDateStart != null) {
				this.analyzeSta = new Timestamp(this.kijyunDateStart.getTime());
				this.analyzeEnd = new Timestamp(this.kijyunDateEnd.getTime());
			} else {
				if (this.month != Integer.valueOf(GrDate.timestampToStr(this.endTs, "MM"))) {
					this.analyzeSta = this.endTs;
					this.analyzeEnd = this.endTs;
				} else {
					this.analyzeSta = this.endTs;
					this.analyzeEnd = this.endTs;
				}
			}
		}

		// 当月末日を表示するためセット
		if (dateSelectedFlag) {
			this.analyzeValidation(this.startTs, this.endTs);
			this.analyzeSta = this.endTs;
		} else {
			// 検索対象月の日付を生成
			Calendar stCal = Calendar.getInstance();
			stCal.clear();
			stCal.set(this.year, this.month - 1, 1); // 当月始
			Calendar edCal = (Calendar) stCal.clone();
			if (this.isThisMonth()) {
				edCal.set(Calendar.DATE, Integer.parseInt(GrDate.dateToStr(GrDate.getSysDate(), "dd"))); // 本日
			} else {
				edCal.set(Calendar.DATE, edCal.getActualMaximum(Calendar.DAY_OF_MONTH)); // 当月末
			}

			this.startTs = GrDate.calendarToTimestamp(stCal);
			this.endTs = GrDate.calendarToTimestamp(edCal);
			this.kijyuntuki = Integer.toString(this.year) + "/" + Integer.toString(this.month);
			// 出力対象月
			this.outputMonth = this.kijyuntuki;

			if (this.month != Integer.valueOf(GrDate.timestampToStr(this.analyzeSta, "MM"))) {
				this.analyzeSta = this.endTs;
				this.analyzeSta_2 = this.endTs;
				this.analyzeSta_3 = this.endTs;
			}
		}

		this.dateSelectedFlag = dateSelectedFlag;

		// 新規管理表出力データ検索
		searchNewSalesItems();

		return;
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
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth)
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
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth)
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
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth)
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
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth)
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
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth)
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
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth)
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
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth)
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
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth)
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
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth)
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
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth)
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
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth)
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
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth)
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
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth) return "";
		return "selectMonthlyCalendar('hmma021M7Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth) return "";
		return "selectMonthlyCalendar('hmma021M7Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth) return "";
		return "selectMonthlyCalendar('hmma021M7Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth) return "";
		return "selectMonthlyCalendar('hmma021M7Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth) return "";
		return "selectMonthlyCalendar('hmma021M7Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth) return "";
		return "selectMonthlyCalendar('hmma021M7Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth) return "";
		return "selectMonthlyCalendar('hmma021M7Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth) return "";
		return "selectMonthlyCalendar('hmma021M7Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth) return "";
		return "selectMonthlyCalendar('hmma021M7Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth) return "";
		return "selectMonthlyCalendar('hmma021M7Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth) return "";
		return "selectMonthlyCalendar('hmma021M7Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int thisMonth = Integer.valueOf(GrDate.dateToStr(GrDate.getSysDate(), "yyyyMM"));
		if (calMonth > thisMonth) return "";
		return "selectMonthlyCalendar('hmma021M7Form'," + this.label + ",12)";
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

		Date workDate = GrDate.changeDate(this.year, this.month, 1);
		if (GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM)
				.compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMM)) <= 0) {
			return false;
		} else {
			return true;
		}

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
	 * 新規データ検索
	 */
	private void searchNewSalesItems() {

		// 来店動機が未取得の場合、再取得する
		if (null == this.raitenDouki) {
			this.raitenDouki = this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, "hmma021.rinx.douki");
//			this.raitenDouki = "100, 200, 300";
		}

		// 新規リスト取得
		this.newSalesItems = this.hmma021M7Logic.getNewSalesItems(this);
		this.newSalesEachItems = this.hmma021M7Logic.getNewSalesEachItems(this);
		this.newHirePurchaseItems = this.hmma021M7Logic.getNewHirePurchaseItems(this);
		this.newHirePurchaseEachItems = this.hmma021M7Logic.getNewHirePurchaseEachItems(this);
		// 紹介・看板・その他リスト取得
		this.newSales2Items = this.hmma021M7Logic.getNewSales2Items(this);

		// 〈新規〉売上金額合計
		Integer totalSaleProceeds1 = 0;
		// 〈新規〉売掛金合計
		Integer totalSaleProceedsReceivable1 = 0;
		// 〈紹介・看板・その他〉売上金額合計
		Integer totalSaleProceeds2 = 0;
		// 〈紹介・看板・その他〉売掛金合計
		Integer totalSaleProceedsReceivable2 = 0;
		// 〈新規・都度〉売上金額合計
		Integer totalSaleProceeds3 = 0;

		// 新規来店客数
		Set<String> newKaiinNoSet = new HashSet<String>();
		// その他来店客数
		Set<String> otherKaiinNoSet = new HashSet<String>();
		// 総来店客数
		Set<String> totalKaiinNoSet = new HashSet<String>();
		// 新規単価計算用客数
		Set<String> newKaiinNoSet2 = new HashSet<String>();


		List<RinxReportDto> allData = new ArrayList<RinxReportDto>();

		// 〈新規〉の売上金額合計、件数、売掛金合計を取得する
		if (null != this.newSalesItems && this.newSalesItems.size() > 0) {
			totalSaleProceeds1 = this.newSalesItems.get(0).getTotalSaleProceeds();
			totalSaleProceedsReceivable1 = this.newSalesItems.get(0).getTotalSaleProceedsReceivable();
			for (RinxReportDto row : this.newSalesItems) {
				newKaiinNoSet.add(row.getKaiinNo());
				newKaiinNoSet2.add(row.getKaiinNo());
				totalKaiinNoSet.add(row.getKaiinNo());
			}
			allData.addAll(this.newSalesItems);
		}

		// 〈新規：都度〉の売上金額合計、件数、売掛金合計を取得する
		if (null != this.newSalesEachItems && this.newSalesEachItems.size() > 0) {
			totalSaleProceeds3 += this.newSalesEachItems.get(0).getTotalSaleProceeds();
			totalSaleProceedsReceivable1 += this.newSalesEachItems.get(0).getTotalSaleProceedsReceivable();
			for (RinxReportDto row : this.newSalesEachItems) {
				newKaiinNoSet.add(row.getKaiinNo());
				totalKaiinNoSet.add(row.getKaiinNo());
			}
			allData.addAll(this.newSalesEachItems);
		}

		// 〈紹介・看板・その他〉の売上金額合計、件数、売掛金合計を取得する
		if (null != this.newSales2Items && this.newSales2Items.size() > 0) {
			totalSaleProceeds2 = this.newSales2Items.get(0).getTotalSaleProceeds();
			totalSaleProceedsReceivable2 = this.newSales2Items.get(0).getTotalSaleProceedsReceivable();
			for (RinxReportDto row : this.newSales2Items) {
				otherKaiinNoSet.add(row.getKaiinNo());
				totalKaiinNoSet.add(row.getKaiinNo());
				newKaiinNoSet2.add(row.getKaiinNo());
			}
			allData.addAll(this.newSales2Items);
		}

		if (null != this.newHirePurchaseItems && this.newHirePurchaseItems.size() > 0) {
			for (RinxReportDto row : this.newHirePurchaseItems) {
				totalSaleProceedsReceivable2 += row.getSaleProceedsReceivable();
//				totalKaiinNoSet.add(row.getKaiinNo());
			}
			allData.addAll(this.newHirePurchaseItems);
		}

		if (null != this.newHirePurchaseEachItems && this.newHirePurchaseEachItems.size() > 0) {
			for (RinxReportDto row : this.newHirePurchaseEachItems) {
				totalSaleProceedsReceivable2 += row.getSaleProceedsReceivable();
//				totalKaiinNoSet.add(row.getKaiinNo());
			}
			allData.addAll(this.newHirePurchaseEachItems);
		}

		// 新規単価
		if (0 != newKaiinNoSet2.size()) {
			this.newUnitPrice = Math.round((float) (totalSaleProceeds1 + totalSaleProceeds2) / (float) newKaiinNoSet2.size());
		} else {
			this.newUnitPrice = 0;
		}

		// 新規総額
		this.newTotalAmount = 0;
		for (RinxReportDto row : allData) this.newTotalAmount += row.getPayment();

		// 担当者別新規単価
		this.haUserNewUnitPriceItems = this.hmma021M7Logic.getHaUserNewUnitPriceItems(this);

		// 総来店数
		this.totalNumberOfVisitsCnt = totalKaiinNoSet.size();
		// ネット新規
		this.internetNewCnt = newKaiinNoSet.size();
		// その他
		this.otherCnt = otherKaiinNoSet.size();
		// その他単価
		if (0 != otherKaiinNoSet.size()) {
			this.otherUnitPrice = Math.round((float) totalSaleProceeds2 / (float) otherKaiinNoSet.size());
		} else {
			this.otherUnitPrice = 0;
		}
		// 総額
		this.totalAmount = totalSaleProceeds2;
		// 売掛金
		this.totalSaleProceedsReceivable = totalSaleProceedsReceivable1 + totalSaleProceedsReceivable2;
	}

	/**
	 * PDF印刷
	 *
	 * @return
	 */
	public Class<?> doPdfPrint() throws Exception {

		this.pdfPrintFlg = false;

		// tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator
				+ HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		Map<String, Object> paramMap = createParam();

		 String outputDate;
		 if (this.dateSelectedFlag) {
			  outputDate = GrDate.timestampToStr(this.startTs, "yyyy/MM/dd") + "～" + GrDate.timestampToStr(this.endTs, "yyyy/MM/dd");
		} else {
			  outputDate = this.outputMonth;
		}

		// pdfデータ生成
		this.hmma021M7Logic.createPdf("新規管理表（" + outputDate + "）",
				this.tmpFolder, this.selectTenpoGroupName,
				outputDate, this.reportUserName,
				GrDate.dateToStr(this.reportDate, "yyyy/MM/dd") + "(" + this.reportWeekDsp + ")",
				paramMap, this.dateSelectedFlag);

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/**
	 * CSVデータのエクスポート
	 *
	 * @throws IOException
	 */
	public void doExport() throws IOException {

		// パラメータ作成
		Map<String, Object> paramMap = createParam();

		// CSVファイル作成
		this.hmma021M7Logic.createExportFile(this.tmpFolder, this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup), paramMap);

		// 出力CSVファイルの絶対パスを取得
		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder +
			File.separator + HmConst.EXPDATA_CSV_PATH;

		final File file = new File(filename);

		// 作成したCSVファイルをダウンロード
		downloadFile(file);

	}

	/**
	 * パラメータ作成
	 * @return
	 */
	private Map<String, Object> createParam() {
		Map<String, Object> paramMap = new HashMap<String, Object>();
		paramMap.put("newSalesItems", this.newSalesItems);
		paramMap.put("newSales2Items", this.newSales2Items);
		paramMap.put("newUnitPrice", this.newUnitPrice);
		paramMap.put("newTotalAmount", this.newTotalAmount);
		paramMap.put("haUserNewUnitPriceItems", this.haUserNewUnitPriceItems);
		paramMap.put("totalNumberOfVisitsCnt", this.totalNumberOfVisitsCnt);
		paramMap.put("internetNewCnt", this.internetNewCnt);
		paramMap.put("otherCnt", this.otherCnt);
		paramMap.put("otherUnitPrice", this.otherUnitPrice);
		paramMap.put("totalAmount", this.totalAmount);
		paramMap.put("totalSaleProceedsReceivable", this.totalSaleProceedsReceivable);
		paramMap.put("newSalesEachItems", this.newSalesEachItems);
		paramMap.put("newHirePurchaseItems", this.newHirePurchaseItems);
		paramMap.put("newHirePurchaseEachItems", this.newHirePurchaseEachItems);
		return paramMap;
	}

	/**
	 * ファイルダウンロード
	 * @param file
	 */
	private void downloadFile(final File file) {
		this.response.setContentType( "binary/octet-stream" );

		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser( file.getName() );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );
		OutputStream os = null;
		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			} else {
//					System.out.println("user cancelled....");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}
}
