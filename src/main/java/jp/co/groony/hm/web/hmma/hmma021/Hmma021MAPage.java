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
import jp.co.groony.hm.dto.RinxMonthlyReportDto;
import jp.co.groony.hm.dto.RinxReportDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;

/**
 * 【RINX様向け専用帳票】月報画面用ページクラス
 * @author t.kitagawa
 */
public class Hmma021MAPage extends Hmma021Page {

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

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/
	/**
	 *《売上》の一覧
	 */
	@PageScope
	public List<RinxReportDto> salesItems;

	/**
	 *《売上》のインデックス
	 */
	@PageScope
	public Integer salesIndex;

	/**
	 * 《売上》の合計金額
	 */
	@NumberConverter(pattern="#,##0;▲#,##0")
	@PageScope
	public Integer totalSales;

	/**
	 *《売掛金入金》の一覧
	 */
	@PageScope
	public List<RinxReportDto> hirePurchaseItems;

	/**
	 *《売掛金入金》のインデックス
	 */
	@PageScope
	public Integer hirePurchaseIndex;

	/**
	 * 《売掛金入金》の合計金額
	 */
	@NumberConverter(pattern="#,##0;▲#,##0")
	@PageScope
	public Integer totalHirePurchase;

	/**
	 *《現金支出》の一覧
	 */
	@PageScope
	public List<RinxReportDto> cashbookItems;

	/**
	 *《現金支出》のインデックス
	 */
	@PageScope
	public Integer cashbookIndex;

	/**
	 *《クーリングオフ、中途解約》（新規）の一覧
	 */
	@PageScope
	public List<RinxReportDto> cancelItems;

	/**
	 *《クーリングオフ、中途解約》（追加）の一覧
	 */
	@PageScope
	public List<RinxReportDto> addCancelItems;

	/**
	 *《クーリングオフ、中途解約》（返品）の一覧
	 */
	@PageScope
	public List<RinxReportDto> returnedItems;

	/**
	 * クレジット計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer totalCredit;

	/**
	 * ローン計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer totalLoan;

	/**
	 * 振込計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer totalTransfer;

	/**
	 * 売掛金計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer totalReceivable;

	/**
	 * 現金計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer totalCash;

	/**
	 * ファクタリング計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer totalFactoring;

	/**
	 * 現金支出計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer totalCashOut;

	/**
	 * 前日の現金残高
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer cashBalanceOfYesterday;

	/**
	 * 現金残高
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer cashBalance;

	/**
	 * 当日お役立ち計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer totalUsefulSaleOfToday;

	/**
	 * 当月お役立ち計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer totalUsefulSaleOfThisMonth;

	/**
	 * 前日の売掛金残高
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer remainReceivableOfYesterday;

	/**
	 * 売掛金残高
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer remainReceivable;

	/**
	 * 解約による売掛金残高変動
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer receivableCancelFluctuation;

	/**
	 * 目標までの差額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer differenceToGoal;

	/**
	 * 自店舗紹介数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer introductionMyShop;

	/**
	 * アビリティ実来店数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer abilityCount;

	/**
	 * アビリティ単価
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer abilityAmount;

	/**
	 * No.
	 */
	@PageScope
	public Integer rowNo;

	/**
	 * お客様名
	 */
	@PageScope
	public String kyaName;

	/**
	 * お役立ちフラグ
	 */
	@PageScope
	public Integer usefulFlagDisp;

	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 項目
	 */
	@PageScope
	public String koumokuKbnName;

	/**
	 * 入金区分
	 */
	@PageScope
	public String paymentTypeName;

	/**
	 * 入金区分：種別
	 */
	@PageScope
	public String paymentKbnName;

	/**
	 * 契約日
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date openDate;

	/**
	 * 金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer saleProceeds;

	/**
	 * 備考
	 */
	@PageScope
	@Length(maximum=2000, target="doUpdate")
	public String remarks;

	/**
	 * RINX専用月報DTO
	 */
	@PageScope
	public RinxMonthlyReportDto rinxMonthlyReportDto;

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

	/**
	 *
	 */
	@PageScope
	public boolean registableRemarks;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma021MALogic hmma021MALogic;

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
	 * 画面表示の初期処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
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
		this.yearItems = this.hmma021MALogic.getYearFormList(this.hansokuUserDto.getCompanyCd());

		if (this.analyzeSta == null) this.analyzeSta = GrDate.getSysTimestamp();

		// 初期年取得(現年)
		if (null == this.year)  this.year  = Integer.valueOf(GrDate.timestampToStr(this.analyzeSta, "yyyy"));

		// 初期月取得(現月)
		if (null == this.month) this.month = Integer.valueOf(GrDate.timestampToStr(this.analyzeSta, "MM"));

		// 店舗グループセット
		this.initTenpoGroup(false);

		// カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		this.selMinDate = this.hmma021MALogic.getFirstOpenDateYear(this.hansokuUserDto.getCompanyCd());

		// テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		this.dateSelected = false;
		this.dateSelectedFlag = false;

		// データ検索処理
		this.initDisp();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() throws ParseException {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// カレンダー日付選択時処理
		if (true == this.monthlySelected) {
			this.initDisp();
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}

		// 日付選択時処理
		if (true == this.dateSelected) {
			this.initDisp();
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}

		// 店舗切替時処理
		if (true == this.listSelected) {
			this.initDisp();
			// PDF表示フラグ初期化(PDF印刷)
			this.pdfPrintFlg = false;
		}

		this.registableRemarks = !this.dateSelected;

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


	public Class<?> doUpdate() {
		this.rinxMonthlyReportDto.setRemarks(this.remarks);
		this.rinxMonthlyReportDto.setUpdUser(this.hansokuUserDto.getHaUserId());
		this.rinxMonthlyReportDto.setUpdDate(GrDate.getSysTimestamp());
		this.hmma021MALogic.registRemarks(this.rinxMonthlyReportDto);
		return null;
	}

	/**
	 * 画面項目の初期設定
	 */
	private void initDisp() throws ParseException {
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
		if (null == this.kijyunDate) {
			this.kijyunDate = GrDate.getSysDate();
		}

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
				edCal.set(Calendar.DATE,
						Integer.parseInt(GrDate.dateToStr(GrDate.getSysDate(), "dd"))); // 今日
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

		String startDate = GrDate.timestampToStr(this.startTs, "yyyyMMdd");
		String endDate   = GrDate.timestampToStr(this.endTs  , "yyyyMMdd");

		// データ検索の本処理を実施
		search(this.hansokuUserDto.getCompanyCd(), officeCd, startDate, endDate);

		return;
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
		if (analyzeSta == null) throw new SRuntimeException("Eapp1214");

		// 終了日入力チェック
		if (analyzeEnd == null) throw new SRuntimeException("Eapp1215");

		// 開始日が終了日より未来日の場合は入力エラー
		final String staStr = GrDate.timestampToStr(analyzeSta, "yyyyMMdd");
		final long staLong = Long.valueOf(staStr);
		final String endStr = GrDate.timestampToStr(analyzeEnd, "yyyyMMdd");
		final long endLong = Long.valueOf(endStr);
		if (staLong > endLong) throw new SRuntimeException("Iapp1215");

		// 終了日に当日又は未来日が入力された場合はエラー
		final String nowtimeStr = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyyMMdd");
		final long nowtimeLong = Long.valueOf(nowtimeStr);
		if (endLong > nowtimeLong) throw new SRuntimeException("Iapp1220");

		// param_mastのデータ検索
		int limitDays = 31; // Defaultでは最大31日
		String daysValue = this.hmCommonLogic.getStrParam(null, null, "hmma021C2.report.limit.days");
		if (null != daysValue) limitDays = Integer.parseInt(daysValue);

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

	/**
	 * データ検索の本処理を実施
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param targetDate 検索対象日
	 */
	public void search(Integer companyCd, Integer officeCd, String startDate, String endDate) throws ParseException {
//		// 初回来店営業日を設定する
//		this.hmma021MALogic.setFirstVisitOpenDate(companyCd, startDate, endDate);

		//《売上》の一覧を取得
		this.salesItems = this.hmma021MALogic.selectSales(companyCd, officeCd, startDate, endDate);
		this.totalSales = addRowNo(this.salesItems);

		//《売掛金入金》の一覧を取得
		this.hirePurchaseItems = this.hmma021MALogic.selectHirePurchase(companyCd, officeCd, startDate, endDate);
		this.totalHirePurchase = addRowNo(this.hirePurchaseItems);

		//《現金支出》の一覧を取得
		this.cashbookItems = this.hmma021MALogic.selectCashbook(companyCd, officeCd, startDate, endDate);

		//《クーリングオフ、中途解約》の新規一覧を取得
		this.cancelItems = this.hmma021MALogic.selectCancel(companyCd, officeCd, startDate, endDate, new String[]{"11", "12", "13", "14", "15", "30"}, false);
		Integer totalCancel = addRowNo(this.cancelItems);

		//《クーリングオフ、中途解約》の追加一覧を取得
		this.addCancelItems = this.hmma021MALogic.selectCancel(companyCd, officeCd, startDate, endDate, new String[]{"20", "21", "22", "23", "24", "31"}, true);
		totalCancel += addRowNo(this.addCancelItems);

		//《クーリングオフ、中途解約》の返品一覧を取得
		this.returnedItems = this.hmma021MALogic.selectReturn(companyCd, officeCd, startDate, endDate);
		totalCancel += addRowNo(this.returnedItems);

		//《備考》を取得
		this.rinxMonthlyReportDto = this.hmma021MALogic.selectRemarks(companyCd, officeCd, startDate.substring(0, 6));
		this.remarks = this.rinxMonthlyReportDto.getRemarks();

		this.totalCredit     = 0; // クレジット計を初期化
		this.totalLoan       = 0; // ローン計を初期化
		this.totalTransfer   = 0; // 振込計を初期化
		this.totalReceivable = 0; // 売掛金計を初期化
		this.totalCash       = 0; // 現金計を初期化
		this.totalFactoring  = 0; // ファクタリング計を初期化

		// 《売上》《売掛金入金》の一覧から金種ごとの合計金額を算出
		List<RinxReportDto> salesList = new ArrayList<RinxReportDto>();
		salesList.addAll(this.salesItems);
		salesList.addAll(this.hirePurchaseItems);
		for (RinxReportDto row : salesList) {
			switch (row.getDispOrder()) {
			case 0 : // 現金の場合
				this.totalCash += row.getSaleProceeds();
				break;
			case 1 : // クリジットカード・電子マネーの場合
				String paymentType = row.getPaymentKbn();
				if (HmConst.CARD_KBN_CREDIT_CARD.equals(paymentType))    this.totalCredit    += row.getSaleProceeds(); // 電子マネー・クレジットカード種類=1(クレジットカード)
				else if (HmConst.CARD_KBN_LOAN.equals(paymentType))      this.totalLoan      += row.getSaleProceeds(); // 電子マネー・クレジットカード種類=3(ローン)
				else if (HmConst.CARD_KBN_TRANSFER.equals(paymentType))  this.totalTransfer  += row.getSaleProceeds(); // 電子マネー・クレジットカード種類=4(振込)
				else if (HmConst.CARD_KBN_FACTALING.equals(paymentType)) this.totalFactoring += row.getSaleProceeds(); // 電子マネー・クレジットカード種類=5(ファクタリング)
				else continue;
				break;
			case 3 : // 売掛金の場合
				this.totalReceivable += row.getSaleProceeds();
				break;
			case 4 : // 「売掛入金処理」送金の場合
			case 5 : // 「売掛入金処理」振込の場合
			case 6 : // 「売掛入金処理」振替の場合
				this.totalTransfer  += row.getSaleProceeds(); // 電子マネー・クレジットカード種類=4(振込)
				break;
			default : continue; // 上記以外：無視
			}
		}

		// 《クーリングオフ、中途解約、返品》の一覧から金種ごとの合計金額を算出
		List<RinxReportDto> cancelList = new ArrayList<RinxReportDto>();
		cancelList.addAll(this.cancelItems);
		cancelList.addAll(this.addCancelItems);
		cancelList.addAll(this.returnedItems);
		for (RinxReportDto row : cancelList) {
			switch (row.getDispOrder()) {
			case 0 : // 現金の場合
				this.totalCash -= row.getSaleProceeds();
				break;
			case 1 : // クリジットカード・電子マネーの場合
				String paymentType = row.getPaymentKbn();
				if (HmConst.CARD_KBN_CREDIT_CARD.equals(paymentType))    this.totalCredit    -= row.getSaleProceeds(); // 電子マネー・クレジットカード種類=1(クレジットカード)
				else if (HmConst.CARD_KBN_LOAN.equals(paymentType))      this.totalLoan      -= row.getSaleProceeds(); // 電子マネー・クレジットカード種類=3(ローン)
				else if (HmConst.CARD_KBN_TRANSFER.equals(paymentType))  this.totalTransfer  -= row.getSaleProceeds(); // 電子マネー・クレジットカード種類=4(振込)
				else if (HmConst.CARD_KBN_FACTALING.equals(paymentType)) this.totalFactoring -= row.getSaleProceeds(); // 電子マネー・クレジットカード種類=5(ファクタリング)
				else continue;
				break;
			default : continue; // 上記以外：無視
			}
		}

		// 現金支出計を算出する
		this.totalCashOut = 0;
		for (RinxReportDto row : this.cashbookItems) this.totalCashOut += row.getSaleProceeds();

		// 前月の現金残高を取得する
		Date today = GrDate.strToDate3(startDate, "yyyyMMdd");
		String yesterday = GrDate.dateToStr(GrDate.addDate(today, -1), "yyyyMMdd");
		this.cashBalanceOfYesterday = this.hmma021MALogic.selectCashBalance(companyCd, officeCd, yesterday);

		// 本日時点の現金残高を取得する
		this.cashBalance = this.cashBalanceOfYesterday + this.totalCash - this.totalCashOut;

		// 今月のお役立ち計を取得する
		this.totalUsefulSaleOfToday = this.hmma021MALogic.selectUsefulSales(companyCd, officeCd, startDate, endDate) - totalCancel;

		// 前月の売掛金残高を取得する
		this.remainReceivableOfYesterday = this.hmma021MALogic.selectRemainRecievable(companyCd, officeCd, yesterday);

		// 解約による売掛金残高変動
		this.receivableCancelFluctuation = this.hmma021MALogic.selectReceivableCancelFluctuation(companyCd, officeCd, startDate, endDate);

		// 売掛金残高を取得する
		this.remainReceivable = this.remainReceivableOfYesterday + this.totalReceivable - this.totalHirePurchase - this.receivableCancelFluctuation;

		// 目標までの差額
		this.differenceToGoal = this.hmma021MALogic.selectGoalOfThisMonth(companyCd, officeCd, startDate) - this.totalUsefulSaleOfToday;

		// 自店舗紹介数
		this.introductionMyShop = this.hmma021MALogic.selectIntroductionMyShop(companyCd, officeCd, startDate, endDate);

		// アビリティ実来店数
		this.abilityCount = this.hmma021MALogic.selectAbilityVisitorCount(companyCd, officeCd, startDate, endDate, startDate, endDate);

		// アビリティ単価
		this.abilityAmount = 0;
		if (this.abilityCount > 0) this.abilityAmount = Math.round((float) this.totalUsefulSaleOfToday / (float) this.abilityCount);

		return ;
	}

	/**
	 * CSVデータのエクスポート
	 *
	 * @throws IOException
	 */
	public Class<?> doExport() throws IOException {

		this.hmma021MALogic.createExportFile(this);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder + File.separator + HmConst.EXPDATA_CSV_PATH;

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

	/**
	 * PDF印刷
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.NEVER)
	public Class<?> doPdfPrint() throws Exception {

		this.pdfPrintFlg = false;

		// tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		String outputDate;
		if (this.dateSelectedFlag) {
			outputDate = GrDate.timestampToStr(this.startTs, "yyyy/MM/dd") + "～" + GrDate.timestampToStr(this.endTs, "yyyy/MM/dd");
		} else {
			outputDate = this.outputMonth;
		}

		// pdfデータ生成
		this.hmma021MALogic.createPdf("月報（" + outputDate + "）", this.tmpFolder, this.selectTenpoGroupName,
				outputDate, this.reportUserName,
				GrDate.dateToStr(this.reportDate, "yyyy/MM/dd") + "(" + this.reportWeekDsp + ")",
				this, this.ecSiteAble);

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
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
		if (GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM).compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMM)) <= 0) {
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

			if (GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM).compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMM)) >= 0) {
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
	 * 出力ボタン押下
	 * @return
	 */
	public Class<?> doDateSelected() {
		this.dateSelected = true;
		this.dateSelectedFlag = true;
		return null;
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
		return "selectMonthlyCalendar('hmma021MAForm'," + this.label + ",1)";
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
		return "selectMonthlyCalendar('hmma021MAForm'," + this.label + ",2)";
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
		return "selectMonthlyCalendar('hmma021MAForm'," + this.label + ",3)";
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
		return "selectMonthlyCalendar('hmma021MAForm'," + this.label + ",4)";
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
		return "selectMonthlyCalendar('hmma021MAForm'," + this.label + ",5)";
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
		return "selectMonthlyCalendar('hmma021MAForm'," + this.label + ",6)";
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
		return "selectMonthlyCalendar('hmma021MAForm'," + this.label + ",7)";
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
		return "selectMonthlyCalendar('hmma021MAForm'," + this.label + ",8)";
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
		return "selectMonthlyCalendar('hmma021MAForm'," + this.label + ",9)";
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
		return "selectMonthlyCalendar('hmma021MAForm'," + this.label + ",10)";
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
		return "selectMonthlyCalendar('hmma021MAForm'," + this.label + ",11)";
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
		return "selectMonthlyCalendar('hmma021MAForm'," + this.label + ",12)";
	}

	/**
	 * 行番号を採番しつつリスト内の売上金額の合計を計算する
	 * @param list
	 */
	private Integer addRowNo(List<RinxReportDto> list) {
		if (list == null || list.size() == 0) return 0;
		Integer rowNo = 0;
		Integer result = 0;
		for (RinxReportDto row : list) {
			row.setRowNo(++rowNo);
			result += (row.getSaleProceeds() == null) ? 0 : row.getSaleProceeds();
		}
		return result;
	}

	public boolean isRegistableRemarks() {
		return this.registableRemarks;
	}
}
