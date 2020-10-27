package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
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
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 【RINX様向け専用帳票】追加表画面用ページクラス
 * @author t.kitagawa
 */
public class Hmma021M8Page extends Hmma021Page {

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
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp analyzeSta;
	/**
	 * 出力終了年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp analyzeEnd;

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
	 * 追加リスト
	 */
	@PageScope
	public List<RinxReportDto> addItems;

	/**
	 * 追加リスト（都度）
	 */
	@PageScope
	public List<RinxReportDto> addEachItems;

	/**
	 * 追加リスト（翌月以降CA戻り）
	 */
	@PageScope
	public List<RinxReportDto> addReturnedItems;

	/**
	 * 追加入金リスト
	 */
	@PageScope
	public List<RinxReportDto> addPaymentItems;

	/**
	 * 追加入金リスト（都度）
	 */
	@PageScope
	public List<RinxReportDto> addEachPaymentItems;

	/**
	 * 追加入金リスト（翌月以降CA戻り）
	 */
	@PageScope
	public List<RinxReportDto> addReturnedPaymentItems;

	/**
	 * 担当者別リスト
	 */
	@PageScope
	public List<RinxReportDto> staffItems;

	/**
	 * 追加お役立ち
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer totalAddUsefulAmount;

	/**
	 * 都度
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer totalAddEachAmount;

	/**
	 * 翌月以降ＣＡ戻り
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer totalAddReturnedAmount;

	/**
	 * 連番
	 */
	@PageScope
	public Integer rowNo;
	/**
	 * 名前
	 */
	@PageScope
	public String kyaName;
	/**
	 * 金額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer saleProceeds;
	/**
	 * 入金
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer payment;
	/**
	 * 売掛金
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer saleProceedsReceivable;
	/**
	 * 担当者
	 */
	@PageScope
	public String haUserName;
	/**
	 * 売掛入金
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer receivablePayment;
	/**
	 * 追加総額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer addAmount;
	/**
	 * 追加件数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer addCount;
	/**
	 * 目標金額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer objectivesProceeds;
	/**
	 * 目標まで
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer untilObjectivesProceeds;
	/**
	 * 追加総額合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long addAmountTotal;
	/**
	 * 追加件数合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer addCountTotal;
	/**
	 * 目標金額合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long objectivesProceedsTotal;
	/**
	 * 目標まで合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long untilObjectivesProceedsTotal;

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
	public transient Hmma021M8Logic hmma021M8Logic;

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
		this.yearItems = this.hmma021M8Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());

		if (this.analyzeSta == null) this.analyzeSta = GrDate.getSysTimestamp();

		// 初期年取得(現年)
		if (null == this.year)
			this.year = Integer.valueOf(GrDate.timestampToStr(this.analyzeSta, "yyyy"));
		// 初期月取得(現月)
		if (null == this.month)
			this.month = Integer.valueOf(GrDate.timestampToStr(this.analyzeSta, "MM"));

		// 店舗グループセット
		this.initTenpoGroup(false);

		// カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		this.selMinDate = this.hmma021M8Logic.getFirstOpenDateYear(this.hansokuUserDto.getCompanyCd());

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
	public Class<?> prerender() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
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
		this.dateSelectedFlag = false;

		// レイアウト情報設定
		this.setInfoForLayout();

		// カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}

	/**
	 * 検索処理本体
	 * @throws ParseException
	 */
	private void doSearch(boolean dateSelectedFlag) throws ParseException {
		this.initDisp(dateSelectedFlag);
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

	private void initDisp(boolean dateSelectedFlag) throws ParseException {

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
		// オフィスコード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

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
			}
		}

		// ----- 追加 -----
		// 売上目標(売上)
		this.addItems = this.hmma021M8Logic.getMonthlyAddProceeds(this.hansokuUserDto.getCompanyCd(), officeCd,
				GrDate.dateToStr(GrDate.timestampToDate(this.startTs), "yyyyMMdd"),
				GrDate.dateToStr(GrDate.timestampToDate(this.endTs), "yyyyMMdd"), new String[]{"20", "21", "22", "23"});
		// 売上目標(都度)
		this.addEachItems = this.hmma021M8Logic.getMonthlyAddProceeds(this.hansokuUserDto.getCompanyCd(), officeCd,
				GrDate.dateToStr(GrDate.timestampToDate(this.startTs), "yyyyMMdd"),
				GrDate.dateToStr(GrDate.timestampToDate(this.endTs), "yyyyMMdd"), new String[]{"31"});
		// 売上目標(翌月以降CA戻り)
		this.addReturnedItems = this.hmma021M8Logic.getMonthlyAddProceeds(this.hansokuUserDto.getCompanyCd(), officeCd,
				GrDate.dateToStr(GrDate.timestampToDate(this.startTs), "yyyyMMdd"),
				GrDate.dateToStr(GrDate.timestampToDate(this.endTs), "yyyyMMdd"), new String[]{"24"});

		//追加入金(売上)
		this.addPaymentItems = this.hmma021M8Logic.getAddPayment(this.hansokuUserDto.getCompanyCd(), officeCd,
				GrDate.dateToStr(GrDate.timestampToDate(this.startTs), "yyyyMMdd"),
				GrDate.dateToStr(GrDate.timestampToDate(this.endTs), "yyyyMMdd"), new String[]{"20", "21", "22", "23"});
		//追加入金(都度)
		this.addEachPaymentItems = this.hmma021M8Logic.getAddPayment(this.hansokuUserDto.getCompanyCd(), officeCd,
				GrDate.dateToStr(GrDate.timestampToDate(this.startTs), "yyyyMMdd"),
				GrDate.dateToStr(GrDate.timestampToDate(this.endTs), "yyyyMMdd"), new String[]{"31"});
		//追加入金(翌月以降CA戻り)
		this.addReturnedPaymentItems = this.hmma021M8Logic.getAddPayment(this.hansokuUserDto.getCompanyCd(), officeCd,
				GrDate.dateToStr(GrDate.timestampToDate(this.startTs), "yyyyMMdd"),
				GrDate.dateToStr(GrDate.timestampToDate(this.endTs), "yyyyMMdd"), new String[]{"24"});

		//担当者別
		this.staffItems = this.hmma021M8Logic.getAddStaff(this.hansokuUserDto.getCompanyCd(), officeCd,
				GrDate.dateToStr(GrDate.timestampToDate(this.startTs), "yyyyMMdd"),
				GrDate.dateToStr(GrDate.timestampToDate(this.endTs), "yyyyMMdd"),this.dateSelectedFlag);

		//担当者別追加件数
		List<RinxReportDto> addCountList = this.hmma021M8Logic.getAddStaffAddCount(this.hansokuUserDto.getCompanyCd(),
				officeCd,
				GrDate.dateToStr(GrDate.timestampToDate(this.startTs), "yyyyMMdd"),
				GrDate.dateToStr(GrDate.timestampToDate(this.endTs), "yyyyMMdd"));

		this.addCountTotal = 0;
		for (RinxReportDto staff : staffItems) {
			for (RinxReportDto addCount : addCountList) {
				if (staff.getHaUserId() != null && addCount.getHaUserId() != null && staff.getHaUserId().equals(addCount.getHaUserId())) {
					staff.setAddCount(addCount.getAddCount());
					this.addCountTotal = this.addCountTotal + addCount.getAddCount();
				}
			}
		}

		//担当者別合計
		RinxReportDto rinxReportDto = this.hmma021M8Logic.getAddStaffTotal(this.hansokuUserDto.getCompanyCd(),
				officeCd,
				GrDate.dateToStr(GrDate.timestampToDate(this.startTs), "yyyyMMdd"),
				GrDate.dateToStr(GrDate.timestampToDate(this.endTs), "yyyyMMdd"),this.dateSelectedFlag);

		this.addAmountTotal = rinxReportDto.getaddAmountTotal();
		this.objectivesProceedsTotal = rinxReportDto.getObjectivesProceedsTotal();
		this.untilObjectivesProceedsTotal = rinxReportDto.getUntilObjectivesProceedsTotal();

		// 追加お役立ち
		this.totalAddUsefulAmount = 0;
		if (this.addItems        != null && this.addItems.size()        > 0) for (RinxReportDto row : this.addItems) this.totalAddUsefulAmount += row.getPayment();
		if (this.addPaymentItems != null && this.addPaymentItems.size() > 0) for (RinxReportDto row : this.addPaymentItems) this.totalAddUsefulAmount += row.getReceivablePayment();

		// 都度
		this.totalAddEachAmount = 0;
		if (this.addEachItems        != null && this.addEachItems.size()        > 0) for (RinxReportDto row : this.addEachItems) this.totalAddEachAmount += row.getPayment();
		if (this.addEachPaymentItems != null && this.addEachPaymentItems.size() > 0) for (RinxReportDto row : this.addEachPaymentItems) this.totalAddEachAmount += row.getReceivablePayment();

		// 翌月以降ＣＡ戻り
		this.totalAddReturnedAmount = 0;
		if (this.addReturnedItems        != null && this.addReturnedItems.size()        > 0) for (RinxReportDto row : this.addReturnedItems) this.totalAddReturnedAmount += row.getPayment();
		if (this.addReturnedPaymentItems != null && this.addReturnedPaymentItems.size() > 0) for (RinxReportDto row : this.addReturnedPaymentItems) this.totalAddReturnedAmount += row.getReceivablePayment();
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
		return "selectMonthlyCalendar('hmma021M8Form'," + this.label + ",1)";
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
		return "selectMonthlyCalendar('hmma021M8Form'," + this.label + ",2)";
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
		return "selectMonthlyCalendar('hmma021M8Form'," + this.label + ",3)";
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
		return "selectMonthlyCalendar('hmma021M8Form'," + this.label + ",4)";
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
		return "selectMonthlyCalendar('hmma021M8Form'," + this.label + ",5)";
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
		return "selectMonthlyCalendar('hmma021M8Form'," + this.label + ",6)";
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
		return "selectMonthlyCalendar('hmma021M8Form'," + this.label + ",7)";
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
		return "selectMonthlyCalendar('hmma021M8Form'," + this.label + ",8)";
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
		return "selectMonthlyCalendar('hmma021M8Form'," + this.label + ",9)";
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
		return "selectMonthlyCalendar('hmma021M8Form'," + this.label + ",10)";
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
		return "selectMonthlyCalendar('hmma021M8Form'," + this.label + ",11)";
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
		return "selectMonthlyCalendar('hmma021M8Form'," + this.label + ",12)";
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
			} else if (GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMMDD).equals(
					GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD))) {
				return false;
			} else {
				return true;
			}
		} else {
			//現在日付が1日の場合次へボタン不可
			if (GrDate.dateToStr(nextDate, HmConst.FORMAT_YYYYMMDD).equals(
					GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD))) {
				return false;
			} else {
				return true;
			}
		}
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
	 * PDF印刷
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.NEVER)
	public Class<?> doPdfPrint() throws Exception {

		this.pdfPrintFlg = false;

		// tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator
				+ HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		String outputDate;
		if (this.dateSelectedFlag) {
			outputDate = GrDate.timestampToStr(this.startTs, "yyyy/MM/dd") + "～"
					+ GrDate.timestampToStr(this.endTs, "yyyy/MM/dd");
		} else {
			outputDate = this.outputMonth;
		}

		// pdfデータ生成
		this.hmma021M8Logic.createPdf("追加表（" + outputDate + "）", this.tmpFolder, this.selectTenpoGroupName,
				outputDate, this.reportUserName,
				GrDate.dateToStr(this.reportDate, "yyyy/MM/dd") + "(" + this.reportWeekDsp + ")",
				this, this.ecSiteAble);

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	public boolean isGetStaff() {
		if (this.staffItems == null || this.staffItems.size() == 0) {
			return false;
		}
		return true;
	}

	/**
	 * CSVデータのエクスポート
	 *
	 * @throws IOException
	 */
	public Class<?> doExport() throws IOException {

		this.hmma021M8Logic.createExportFile(this);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
				File.separator + HmConst.EXPDATA_CSV_PATH;

		final File file = new File(filename);
		this.response.setContentType("binary/octet-stream");

		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser(file.getName());
		if (false == GrStr.isBlank(ret)) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader("Content-Disposition", disHeader);
		OutputStream os = null;
		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
		return null;
	}

	public boolean isEmptyObjectivesProceeds() {
		return (this.objectivesProceeds == null) ? true : false;
	}

	public boolean isEmptyObjectivesProceedsTotal() {
		return (this.objectivesProceedsTotal == null) ? true : false;
	}

	/**
	 * 出力ボタン押下
	 *
	 * @return
	 */
	public Class<?> doDateSelected() throws Exception {
		this.dateSelected = true;
		this.dateSelectedFlag = true;
		return null;
	}
}
