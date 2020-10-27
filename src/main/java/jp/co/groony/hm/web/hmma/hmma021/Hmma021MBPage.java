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
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 【RINX様向け専用帳票】月報画面用ページクラス
 * @author t.kitagawa
 */
public class Hmma021MBPage extends Hmma021Page {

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
	 * 集計表出力パターンコンボボックス
	 */
	@PageScope
	public List<FormListDto> summaryPatternItems;

	/**
	 * 集計表出力パターンコンボボックス選択値
	 */
	@PageScope
	@Required
	public String summaryPattern;

	/**
	 * 帳票タイトル
	 */
	@PageScope
	public String tableTitle;

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	/**
	 * 画面に表示する集計値（リスト）
	 */
	@PageScope
	public List<RinxReportDto> summaryItems;

	/**
	 * 画面に表示する集計値（リスト）
	 */
	@PageScope
	public List<RinxReportDto> subSummaryItems;

	/**
	 * 契約日
	 * （パターン１）
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date contractDate;

	/**
	 * 月/日
	 * （パターン２・３・４）
	 */
	@PageScope
	@DateTimeConverter(pattern="MM/dd")
	public Date openDate;

	/**
	 * No.
	 * （全パターン）
	 */
	@PageScope
	public Integer rowNo;

	/**
	 * お客様名
	 * （全パターン）
	 */
	@PageScope
	public String kyaName;

	/**
	 * 契約内容
	 * （パターン１）
	 */
	@PageScope
	public String goodsName;

	/**
	 * 入金区分名（パターン１）
	 */
	@PageScope
	public String paymentTypeName;

	/**
	 * 入金区分名（パターン３）
	 */
	@PageScope
	public String paymentKbnName;

	/**
	 * パターン１：返金額
	 * パターン２：金額
	 * パターン３：売上
	 * パターン４：金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer saleProceeds;

	/**
	 * 入金・クーリングオフ（パターン３）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer payment;

	/**
	 * 合計行
	 * （パターン２・３・４）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer totalSales;

	/**
	 * 合計金額（パターン３）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer totalSaleProceeds;

	/**
	 * 集計対象店舗
	 */
	@PageScope
	public Integer targetOfficeCd;

	/**
	 * 集計期間開始日
	 */
	@PageScope
	public String summaryStartDate;

	/**
	 * 集計期間終了日
	 */
	@PageScope
	public String summaryEndDate;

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
	public transient Hmma021MBLogic hmma021MBLogic;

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
		this.yearItems = this.hmma021MBLogic.getYearFormList(this.hansokuUserDto.getCompanyCd());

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

		this.selMinDate = this.hmma021MBLogic.getFirstOpenDateYear(this.hansokuUserDto.getCompanyCd());

		// テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		// 集計パターンコンボボックスの作成と初期値設定
		this.summaryPatternItems = this.hmma021MBLogic.createSummaryPatternList(this.hansokuUserDto.getCompanyCd());
		this.summaryPattern = this.summaryPatternItems.get(0).getValue();

		// データ検索処理
		this.doSearch(false);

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
	private void doSearch(boolean dateSelectedFlag) throws ParseException {
		// 画面表示項目を初期化する
		initDisp(dateSelectedFlag);
	}

	/**
	 * 画面項目の初期設定
	 */
	private void initDisp(boolean dateSelectedFlag) throws ParseException {
		// 選択店舗グループ名取得
		if (!GrStr.isBlank(this.schTenpoGroup)) this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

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
				edCal.set(Calendar.DATE, Integer.parseInt(GrDate.dateToStr(GrDate.getSysDate(), "dd"))); // 今日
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

		this.targetOfficeCd   = officeCd;
		this.summaryStartDate = GrDate.timestampToStr(this.startTs, "yyyyMMdd");
		this.summaryEndDate   = GrDate.timestampToStr(this.endTs  , "yyyyMMdd");

		// データ検索の本処理を実施
		search();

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

	/**
	 * データ検索の本処理を実施
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param targetDate 検索対象日
	 */
	public void search() {
		String selectedPatternCd    = this.summaryPattern.substring(0, 1);
		String selectedSubPatternCd = this.summaryPattern.substring(2);

		// 帳票タイトルを取得
		for (FormListDto item : this.summaryPatternItems) {
			if (this.summaryPattern.equals(item.getValue())) {
				this.tableTitle = item.getLabel();
				break;
			}
		}

		// 返品・クーリングオフの場合
		if ("1".equals(selectedPatternCd))      selectReturnCancelSummary();
		// 項目区分による集計の場合
		else if ("2".equals(selectedPatternCd)) selectKoumokuKbnSummary(selectedSubPatternCd);
		// 売掛金の場合
		else if ("3".equals(selectedPatternCd)) selectReceivableSummary();
		// 入金区分による集計の場合
		else if ("4".equals(selectedPatternCd)) selectPaymentKbnSummary(selectedSubPatternCd);

		return ;
	}

	/**
	 * 集計パターンコンボボックス変更時の処理
	 * @return
	 */
	public Class<?> doChangePattern() {
		// 表示する内容を切り替える
		search();
		return null;
	}

	/**
	 * 返品・クーリングオフの集計を行う
	 */
	private void selectReturnCancelSummary() {
		List<RinxReportDto> result = this.hmma021MBLogic.selectReturnCancelSummary(this.hansokuUserDto.getCompanyCd(), this.targetOfficeCd, this.summaryStartDate, this.summaryEndDate);
		int rowNo = 0;
		for (RinxReportDto row : result) row.setRowNo(++rowNo);
		this.summaryItems    = result;
		this.subSummaryItems = null;
		this.totalSales      = null;
		return;
	}

	/**
	 * 項目区分による集計を行う
	 * @param koumokuKbn
	 */
	private void selectKoumokuKbnSummary(String koumokuKbn) {
		this.summaryItems    = this.hmma021MBLogic.selectKoumokuKbnSummary(this.hansokuUserDto.getCompanyCd(), this.targetOfficeCd, this.summaryStartDate, this.summaryEndDate, koumokuKbn);
		this.subSummaryItems = null;
		this.totalSales      = 0;
		for (RinxReportDto dto : this.summaryItems) this.totalSales += dto.getSaleProceeds();
		return;
	}

	/**
	 * 売掛金の集計を行う
	 */
	private void selectReceivableSummary() {
		this.summaryItems    = this.hmma021MBLogic.selectReceivableSummary(this.hansokuUserDto.getCompanyCd(), this.targetOfficeCd, this.summaryStartDate, this.summaryEndDate);
		this.subSummaryItems = this.hmma021MBLogic.selectReceivableTypeSummary(this.hansokuUserDto.getCompanyCd(), this.targetOfficeCd, this.summaryStartDate, this.summaryEndDate);
		this.totalSales      = 0;
		for (RinxReportDto dto : this.summaryItems) this.totalSales += dto.getSaleProceeds() - dto.getPayment();
		return;
	}

	/**
	 * 入金区分による集計を行う
	 * @param paymentKbn
	 */
	private void selectPaymentKbnSummary(String paymentKbn) {
		this.summaryItems    = this.hmma021MBLogic.selectPaymentKbnSummary(this.hansokuUserDto.getCompanyCd(), this.targetOfficeCd, this.summaryStartDate, this.summaryEndDate, paymentKbn);
		this.subSummaryItems = null;
		this.totalSales      = 0;
		for (RinxReportDto dto : this.summaryItems) this.totalSales += dto.getSaleProceeds();
		return;
	}

	/**
	 * CSVデータのエクスポート
	 *
	 * @throws IOException
	 */
	public Class<?> doExport() throws IOException {

		this.hmma021MBLogic.createExportFile(this);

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
		this.hmma021MBLogic.createPdf("集計表\n（" + outputDate + "）", this.tmpFolder, this.selectTenpoGroupName,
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
		return "selectMonthlyCalendar('hmma021MBForm'," + this.label + ",1)";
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
		return "selectMonthlyCalendar('hmma021MBForm'," + this.label + ",2)";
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
		return "selectMonthlyCalendar('hmma021MBForm'," + this.label + ",3)";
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
		return "selectMonthlyCalendar('hmma021MBForm'," + this.label + ",4)";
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
		return "selectMonthlyCalendar('hmma021MBForm'," + this.label + ",5)";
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
		return "selectMonthlyCalendar('hmma021MBForm'," + this.label + ",6)";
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
		return "selectMonthlyCalendar('hmma021MBForm'," + this.label + ",7)";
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
		return "selectMonthlyCalendar('hmma021MBForm'," + this.label + ",8)";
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
		return "selectMonthlyCalendar('hmma021MBForm'," + this.label + ",9)";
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
		return "selectMonthlyCalendar('hmma021MBForm'," + this.label + ",10)";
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
		return "selectMonthlyCalendar('hmma021MBForm'," + this.label + ",11)";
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
		return "selectMonthlyCalendar('hmma021MBForm'," + this.label + ",12)";
	}

	public boolean isSummaryPattern1() {return "1".equals(this.summaryPattern.subSequence(0, 1));}
	public boolean isSummaryPattern2() {return "2".equals(this.summaryPattern.subSequence(0, 1));}
	public boolean isSummaryPattern3() {return "3".equals(this.summaryPattern.subSequence(0, 1));}
	public boolean isSummaryPattern4() {return "4".equals(this.summaryPattern.subSequence(0, 1));}
}
