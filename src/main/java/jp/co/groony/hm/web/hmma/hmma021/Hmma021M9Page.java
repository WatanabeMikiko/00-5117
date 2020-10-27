package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.RinxDailyReportDto;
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
import org.seasar.teeda.extension.annotation.validator.Length;

/**
 * 【RINX様向け専用帳票】日報画面用ページクラス
 * @author t.kitagawa
 */
public class Hmma021M9Page extends Hmma021Page {

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	/**
	 * 自画面ID（専用帳票トップ画面が表示できれば利用権限ありとする）
	 */
	private final String PAGE_ID = "hmma_hmma021_hmma021M0";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma021M9Logic hmma021M9Logic;

/*----------------------------------------------*/
/* 画面表示項目 */
/*----------------------------------------------*/
	/**
	 * 出力開始年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp analyzeSta;

	/**
	 * 出力開始年月日2
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp analyzeSta_2;

	/**
	 * 出力開始年月日3
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp analyzeSta_3;

	/**
	 * 出力終了年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp analyzeEnd;

	/**
	 * 出力終了年月日2
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp analyzeEnd_2;

	/**
	 * 出力終了年月日3
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp analyzeEnd_3;

	/**
	 * 出力対象開始日
	 */
	@PageScope
	public Date outputDateStart;

	/**
	 * 出力対象日
	 */
	@PageScope
	public Date outputDate;

	/**
	 * 出力対象日の曜日
	 */
	@PageScope
	public String outputWeekDsp;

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
	 * RINX専用日報DTO
	 */
	@PageScope
	public RinxDailyReportDto rinxDailyReportDto;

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

		// 基準日初期値セット
		if (null == this.kijyunDate) {
			this.kijyunDate = GrDate.getSysDate();
		}

		// 出力開始日・終了日が変更時
		if (this.kijyunDateStart != null) {
			if (this.kijyunDateStart != this.kijyunDateEnd) {
				if (this.analyzeSta != this.analyzeEnd) {
					this.analyzeSta = new Timestamp(this.kijyunDateStart.getTime());
					this.analyzeEnd = new Timestamp(this.kijyunDateEnd.getTime());
					this.analyzeEnd_3 = this.analyzeEnd;
					this.kijyunDate = new Date(this.analyzeSta.getTime());
				} else {
					this.kijyunDate = new Date(this.analyzeSta.getTime());
				}
			}
		}

		// 店舗グループセット
		this.initTenpoGroup(false);

		// カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		this.selMinDate = this.hmma021M9Logic.getFirstOpenDateYear(this.hansokuUserDto.getCompanyCd());

		// テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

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

		if (this.analyzeEnd_3 == null) {
			this.analyzeSta = new Timestamp(this.kijyunDate.getTime());
		}

		// 日付引継ぎ処理
		if (null == this.analyzeSta || null == this.analyzeEnd) {
			if (this.analyzeSta_2 == null && this.analyzeEnd_3 == null) {
				if (this.kijyunDate == this.kijyunDateStart) {
					this.analyzeSta = new Timestamp(this.kijyunDateStart.getTime());
					this.analyzeEnd = new Timestamp(this.kijyunDateEnd.getTime());
				} else {
					this.analyzeSta = new Timestamp(this.kijyunDate.getTime());
					this.analyzeEnd = new Timestamp(this.kijyunDate.getTime());

					if (this.analyzeEnd_2 == null) {
						if (this.kijyunDateEnd != null) {
							this.analyzeEnd_3 = new Timestamp(this.kijyunDateEnd.getTime());
						} else {
							this.analyzeEnd_3 = this.analyzeEnd;
						}
					}
				}
			} else {
				this.analyzeSta = new Timestamp(this.kijyunDate.getTime());
				this.analyzeEnd = new Timestamp(this.kijyunDate.getTime());
			}
		}
		if (this.analyzeEnd_2 != this.analyzeEnd_3 && this.analyzeSta == this.analyzeEnd) {
			this.analyzeSta = new Timestamp(this.kijyunDate.getTime());
			this.analyzeEnd = this.analyzeSta;
			this.analyzeEnd_2 = this.analyzeEnd;
		} else if (this.analyzeEnd_2 == null) {
			this.analyzeEnd_2 = new Timestamp(this.kijyunDate.getTime());
		} else if (this.analyzeEnd_3 == this.analyzeEnd) {
			this.analyzeSta = new Timestamp(this.kijyunDate.getTime());
			this.analyzeEnd = this.analyzeSta;
		} else {
			this.analyzeSta = new Timestamp(this.kijyunDate.getTime());
			this.analyzeEnd = this.analyzeSta;
		}
		// カレンダー日付選択時処理
		if (true == this.calendarSelected) {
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

		this.calendarSelected = false;
		this.listSelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 備考欄を更新する
	 * @return
	 */
	public Class<?> doUpdate() {
		this.rinxDailyReportDto.setRemarks(this.remarks);
		this.rinxDailyReportDto.setUpdUser(this.hansokuUserDto.getHaUserId());
		this.rinxDailyReportDto.setUpdDate(GrDate.getSysTimestamp());
		this.hmma021M9Logic.registRemarks(this.rinxDailyReportDto);
		return null;
	}

	/**
	 * 画面項目の初期設定
	 */
	private void initDisp() throws ParseException {
		// 選択店舗グループ名取得
		if (!GrStr.isBlank(this.schTenpoGroup)) this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		// 日付変更無しの時のため出力開始年月日をセット
		this.analyzeSta_2 = this.analyzeSta;
		this.analyzeSta_3 = this.analyzeSta;

		// 出力対象開始日をセット
		if (this.analyzeSta == null) {
			this.analyzeSta = new Timestamp(this.kijyunDate.getTime());
			this.analyzeEnd = new Timestamp(this.kijyunDate.getTime());
		}
		if (this.analyzeSta != this.analyzeEnd) {
			if (this.analyzeEnd_3 != this.analyzeEnd) {
				this.analyzeEnd = this.analyzeSta;
			}
		} else if (this.analyzeEnd_3 != this.analyzeEnd_2) {
			this.analyzeEnd_3 = this.analyzeSta;
			this.kijyunDateEnd = new Date(this.analyzeEnd.getTime());
		} else if (this.analyzeEnd_3 != this.analyzeEnd) {
			this.analyzeSta = new Timestamp(this.kijyunDate.getTime());
			this.analyzeEnd = this.analyzeSta;
			this.analyzeEnd_3 = this.analyzeEnd;
			this.kijyunDateEnd = new Date(this.analyzeEnd.getTime());
		} else {
			this.kijyunDate = new Date(this.analyzeSta.getTime());
		}

		// 出力対象日
		this.outputDate = this.kijyunDate;
		// 出力対象日の曜日
		this.outputWeekDsp = GrDate.getDayOfWeek(this.outputDate);
		// 報告者名
		this.reportUserName = this.hansokuUserDto.getHaUserName();
		// 作成日
		this.reportDate = GrDate.getSysDate();
		// 曜日取得
		this.reportWeekDsp = GrDate.getDayOfWeek(this.reportDate);
		// 店舗コード
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// 店舗名
		this.salesReportDataTenpoDto.setTenpoName(this.selectTenpoGroupName);
		// 年月日
		this.salesReportDataTenpoDto.setTargetDate(this.outputDate);
		// 年月日の曜日
		this.salesReportDataTenpoDto.setTargetDateWeek(this.outputWeekDsp);
		// 報告者
		this.salesReportDataTenpoDto.setReportUserName(this.reportUserName);
		// 作成日
		this.salesReportDataTenpoDto.setReportDate(this.reportDate);
		// 作成日の曜日
		this.salesReportDataTenpoDto.setReportWeekDsp(this.reportWeekDsp);

		// データ検索の本処理を実施
		search(this.hansokuUserDto.getCompanyCd(), officeCd, GrDate.dateToStr(this.kijyunDate, "yyyyMMdd"));

		return;
	}

	/**
	 * データ検索の本処理を実施
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param targetDate 検索対象日
	 */
	public void search(Integer companyCd, Integer officeCd, String targetDate) throws ParseException {
//		// 初回来店営業日を設定する
//		this.hmma021M9Logic.setFirstVisitOpenDate(companyCd, targetDate);

		//《売上》の一覧を取得
		this.salesItems = this.hmma021M9Logic.selectSales(companyCd, officeCd, targetDate);
		this.totalSales = addRowNo(this.salesItems);

		//《売掛金入金》の一覧を取得
		this.hirePurchaseItems = this.hmma021M9Logic.selectHirePurchase(companyCd, officeCd, targetDate);
		this.totalHirePurchase = addRowNo(this.hirePurchaseItems);

		//《現金支出》の一覧を取得
		this.cashbookItems = this.hmma021M9Logic.selectCashbook(companyCd, officeCd, targetDate);

		//《クーリングオフ、中途解約》の新規一覧を取得
		this.cancelItems = this.hmma021M9Logic.selectCancel(companyCd, officeCd, targetDate, null, new String[]{"11", "12", "13", "15", "15", "30"}, false);
		Integer totalCancel = addRowNo(this.cancelItems);

		//《クーリングオフ、中途解約》の追加一覧を取得
		this.addCancelItems = this.hmma021M9Logic.selectCancel(companyCd, officeCd, targetDate, null, new String[]{"20", "21", "22", "23", "24", "31"}, true);
		totalCancel += addRowNo(this.addCancelItems);

		//《クーリングオフ、中途解約》の返品一覧を取得
		this.returnedItems = this.hmma021M9Logic.selectReturn(companyCd, officeCd, targetDate, null);
		totalCancel += addRowNo(this.returnedItems);

		//《備考》を取得
		this.rinxDailyReportDto = this.hmma021M9Logic.selectRemarks(companyCd, officeCd, targetDate);
		this.remarks = this.rinxDailyReportDto.getRemarks();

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

		String monthStartDate = targetDate.substring(0, 6) + "01";
		String monthEndDate   = GrDate.dateToStr(GrDate.endMonth(GrDate.strToDate3(monthStartDate, "yyyyMMdd")), "yyyyMMdd");

		// 現金支出計を算出する
		this.totalCashOut = 0;
		for (RinxReportDto row : this.cashbookItems) this.totalCashOut += row.getSaleProceeds();

		// 前日の現金残高を取得する
		Date today = GrDate.strToDate3(targetDate, "yyyyMMdd");
		String yesterday = GrDate.dateToStr(GrDate.addDate(today, -1), "yyyyMMdd");
		this.cashBalanceOfYesterday = this.hmma021M9Logic.selectCashBalance(companyCd, officeCd, yesterday);

		// 本日時点の現金残高を取得する
		this.cashBalance = this.cashBalanceOfYesterday + this.totalCash - this.totalCashOut;

		// 当日のお役立ち計を取得する
		this.totalUsefulSaleOfToday = this.hmma021M9Logic.selectUsefulSales(companyCd, officeCd, targetDate, null) - totalCancel;

		// 当月のクーリングオフ・中途解約を全件取得する
		Integer totalCancelOfThisMonth = addRowNo(this.hmma021M9Logic.selectCancel(companyCd, officeCd, monthStartDate, targetDate, new String[]{"11", "12", "13", "14", "15", "20", "21", "22", "23", "24", "30", "31"}, true));
		// 当月の返品を全件取得する
		List<RinxReportDto> returnListOfThisMonth = this.hmma021M9Logic.selectReturn(companyCd, officeCd, monthStartDate, targetDate);
		totalCancelOfThisMonth += addRowNo(returnListOfThisMonth);
		// 今月のお役立ち計を取得する
		this.totalUsefulSaleOfThisMonth = this.hmma021M9Logic.selectUsefulSales(companyCd, officeCd, monthStartDate, targetDate) - totalCancelOfThisMonth;

		// 前日の売掛金残高を取得する
		this.remainReceivableOfYesterday = this.hmma021M9Logic.selectRemainRecievable(companyCd, officeCd, yesterday);

		// 解約による売掛金残高変動
		this.receivableCancelFluctuation = this.hmma021M9Logic.selectReceivableCancelFluctuation(companyCd, officeCd, targetDate);

		// 売掛金残高を取得する
		this.remainReceivable = this.remainReceivableOfYesterday + this.totalReceivable - this.totalHirePurchase - this.receivableCancelFluctuation;

		// 目標までの差額
		this.differenceToGoal = this.hmma021M9Logic.selectGoalOfToday(companyCd, officeCd, targetDate) - this.totalUsefulSaleOfThisMonth;

		// 自店舗紹介数
		this.introductionMyShop = this.hmma021M9Logic.selectIntroductionMyShop(companyCd, officeCd, targetDate);

		// アビリティ実来店数

		this.abilityCount = this.hmma021M9Logic.selectAbilityVisitorCount(companyCd, officeCd, targetDate, monthStartDate, monthEndDate);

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

		this.hmma021M9Logic.createExportFile(this);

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
		outputDate = GrDate.dateToStr(this.kijyunDate, "yyyy/MM/dd");

		// pdfデータ生成
		this.hmma021M9Logic.createPdf("日報（" + outputDate + "）", this.tmpFolder, this.selectTenpoGroupName,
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
		this.kijyunDate = GrDate.addDate(this.kijyunDate, -1);
		this.calendarSelected = true;
		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {
		this.kijyunDate = GrDate.addDate(this.kijyunDate, 1);
		this.calendarSelected = true;
		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 *
	 * @return 使用可否
	 */
	public boolean isPrevDate() {
		if (this.selMinDate == null || GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMMDD)) <= 0) {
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
		if (GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD)) >= 0) {
			return false;
		} else {
			return true;
		}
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
}
