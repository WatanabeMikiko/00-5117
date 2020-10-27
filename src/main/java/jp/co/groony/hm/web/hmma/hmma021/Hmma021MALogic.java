package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.RinxMonthlyReportDao;
import jp.co.groony.hm.dao.SalesObjectivesMonthlyDao;
import jp.co.groony.hm.dto.RinxMonthlyReportDto;
import jp.co.groony.hm.dto.RinxReportDto;
import jp.co.groony.hm.dto.SalesObjectivesMonthlyDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;


/**
 * 【RINX様向け専用帳票】月報画面用ロジッククラス
 * @author t.kitagawa
 */
public class Hmma021MALogic extends Hmma021MLogic {
	/** Rinx専用月報Dao */
	public RinxMonthlyReportDao rinxMonthlyReportDao;

	/** 月別売上目標 */
	public SalesObjectivesMonthlyDao salesObjectivesMonthlyDao;

//	/** 初回来店営業日Dao */
//	public FirstVisitOpenDateDao firstVisitOpenDateDao;

//	/** 店舗ごと帳票出力用Dao */
//	public SalesReportTenpoDao salesReportTenpoDao;

	/** PDF出力時における１ページの最大出力行数 */
	private static final int PDF_MAX_ROW_COUNT_PER_PAGE = 40;

//	/**
//	 * 初回来店日を設定する
//	 * @param companyCd 会社コード
//	 * @param targetDate 対象日
//	 * @throws ParseException
//	 */
//	public void setFirstVisitOpenDate(Integer companyCd, String startDate, String endDate) throws ParseException {
//		Date d1 = GrDate.strToDate3(startDate, "yyyyMMdd");
//		Date d2 = GrDate.strToDate3(endDate, "yyyyMMdd");
//
//		try {
//
//			//テンポラリテーブル作成
//			this.salesDailySummaryDao.createHmma02103STaskSalesTemp(companyCd, null, startDate, endDate);
//			this.salesDailySummaryDao.createHmma02103STaskSalesTempPkey();
//			this.salesDailySummaryDao.createIdxHmma02103StaskSalesTempOpenDate();
//			this.salesDailySummaryDao.createVacuumAnalyzeHmma02103StaskSalesTemp();
//
//			firstVisitOpenDateDao.insertOpenDateRange(companyCd, null, d1, d2);
//		} finally {
//
//			//テンポラリテーブル削除
//			this.salesDailySummaryDao.deleteHmma02103STaskSalesTemp();
//		}
//
//		return;
//	}

	/**
	 * 月報の《売上》の一覧を取得
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始日
	 * @param endDate 集計期間終了日
	 * @return
	 */
	public List<RinxReportDto> selectSales(Integer companyCd, Integer officeCd, String startDate, String endDate) {
		return summaryList(this.rinxReportDao.selectSalesForDailyReport(companyCd, officeCd, startDate, endDate));
	}

	/**
	 * 月報の《売掛金入金》の一覧を取得
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始日
	 * @param endDate 集計期間終了日
	 * @return
	 */
	public List<RinxReportDto> selectHirePurchase(Integer companyCd, Integer officeCd, String startDate, String endDate) {
		return summaryList(this.rinxReportDao.selectReceivableForDailyReport(companyCd, officeCd, startDate, endDate));
	}

	/**
	 * 月報の《現金支出》の一覧を取得
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始日
	 * @param endDate 集計期間終了日
	 * @return
	 */
	public List<RinxReportDto> selectCashbook(Integer companyCd, Integer officeCd, String startDate, String endDate) {
		return this.rinxReportDao.selectCashbookForDailyReport(companyCd, officeCd, startDate, endDate);
	}

	/**
	 * 月報の《クーリングオフ、中途解約》の一覧を取得
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始日
	 * @param endDate 集計期間終了日
	 * @param koumokuKbnArray 項目区分
	 * @return
	 */
	public List<RinxReportDto> selectCancel(Integer companyCd, Integer officeCd, String startDate, String endDate, String[] koumokuKbnArray, boolean isIncludeNull) {
		return this.rinxReportDao.selectCancelForDailyReport(companyCd, officeCd, startDate, endDate, koumokuKbnArray, isIncludeNull);
	}

	/**
	 * 月報の《クーリングオフ、中途解約》の返品一覧を取得
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始日
	 * @param endDate 集計期間終了日
	 * @return
	 */
	public List<RinxReportDto> selectReturn(Integer companyCd, Integer officeCd, String startDate, String endDate) {
		return returnList(this.rinxReportDao.selectReturnForDailyReport(companyCd, officeCd, startDate, endDate));
	}

	/**
	 * 対象日時点での現金残高を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param targetDate 対象日
	 * @return
	 */
	public Integer selectCashBalance(Integer companyCd, Integer officeCd, String targetDate) {
		return this.rinxReportDao.selectCashBalanceForDailyReport(companyCd, officeCd, targetDate);
	}

	/**
	 * 対象期間のお役立ち合計金額を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始日
	 * @param endDate 集計期間終了日
	 * @return
	 */
	public Integer selectUsefulSales(Integer companyCd, Integer officeCd, String startDate, String endDate) {
		return this.rinxReportDao.selectUsefulSalesForDailyReport(companyCd, officeCd, startDate, endDate);
	}

	/**
	 * 対象日時点の売掛金残高を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param targetDate 対象日
	 * @return
	 */
	public Integer selectRemainRecievable(Integer companyCd, Integer officeCd, String targetDate) {
		Integer result = this.rinxReportDao.selectRemainRecievableForDailyReport(companyCd, officeCd, targetDate);
		if (result == null) result = 0;
		return result;
	}

	/**
	 * 解約による売掛金残高変動を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始日
	 * @param endDate 集計期間終了日
	 * @return
	 */
	public Integer selectReceivableCancelFluctuation(Integer companyCd, Integer officeCd, String startDate, String endDate) {
		return this.rinxReportDao.selectReceivableCancelFluctuationForDailyReport(companyCd, officeCd, startDate, endDate);
	}

	/**
	 * 対象日の目標金額を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始日
	 * @param endDate 集計期間終了日
	 * @return
	 */
	public Integer selectGoalOfThisMonth(Integer companyCd, Integer officeCd, String targetDate) {
		SalesObjectivesMonthlyDto result = this.salesObjectivesMonthlyDao.selectById(companyCd, officeCd, GrDate.strToTimestamp(targetDate, "yyyyMMdd"));
		return (result == null) ? 0 : result.getObjectivesProceeds();
	}

	/**
	 * 自店舗紹介数を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始日
	 * @param endDate 集計期間終了日
	 * @return
	 */
	public Integer selectIntroductionMyShop(Integer companyCd, Integer officeCd, String startDate, String endDate) {
		return this.rinxReportDao.selectIntroductionCountForDailyReport(companyCd, officeCd, startDate, endDate);
	}

	/**
	 * アビリティ実来店数を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始日
	 * @param endDate 集計期間終了日
	 * @return
	 */
	public Integer selectAbilityVisitorCount(Integer companyCd, Integer officeCd, String startDate, String endDate, String monthStartDate, String monthEndDate) {
		return this.rinxReportDao.selectAbilityVisitorCountForDailyReport(companyCd, officeCd, startDate, endDate, monthStartDate, monthEndDate);
	}

	/**
	 * 月報の《備考》を取得
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param targetMonth 月報出力月
	 * @return
	 */
	public RinxMonthlyReportDto selectRemarks(Integer companyCd, Integer officeCd, String targetMonth) {
		RinxMonthlyReportDto dto = this.rinxMonthlyReportDao.selectById(companyCd, officeCd, targetMonth);

		if (dto == null) {
			dto = new RinxMonthlyReportDto();
			dto.setCompanyCd(companyCd);
			dto.setOfficeCd(officeCd);
			dto.setOpenMonth(targetMonth);
			dto.setRemarks("");
		}

		return dto;
	}

	/**
	 * 備考を更新する
	 * @param dto
	 */
	public void registRemarks(RinxMonthlyReportDto dto) {
		if (dto == null) return;
		if (dto.getRegUser() != null) this.rinxMonthlyReportDao.update(dto);
		else {
			dto.setRegUser(dto.getUpdUser());
			dto.setRegDate(dto.getUpdDate());
			this.rinxMonthlyReportDao.insert(dto);
		}
		return;
	}

	/**
	 * エクスポートするCSVデータ作成
	 * @param page 月報画面の表示内容
	 * @throws IOException
	 */
	public void createExportFile(Hmma021MAPage page) throws IOException {

		// ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + page.tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		// ディレクトリの作成
		GrFile.makeDirectory(dir);

		// エクスポートCSVファイルライターの生成
		CSVWriter csvWriter = new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J"), ',');

		// 帳票タイトル
		List<String> reportTitle = new ArrayList<String>();
		reportTitle.add("月報");
		csvWriter.writeNext((String[]) reportTitle.toArray(new String[0]));

		// 《売上》の出力
		csvWriter.writeNext(new String[]{""}); // 空行を追加
		csvWriter.writeNext(new String[]{"売上"});
		// ヘッダー出力
		List<String> salesItemsHeader = new ArrayList<String>();
		salesItemsHeader.add("No.");
		salesItemsHeader.add("名前");
		salesItemsHeader.add("項目");
		salesItemsHeader.add("入金区分：種別");
		salesItemsHeader.add("お役立ちフラグ");
		salesItemsHeader.add("入金区分");
		salesItemsHeader.add("金額");
		csvWriter.writeNext((String[]) salesItemsHeader.toArray(new String[0]));
		// 明細出力
		for (RinxReportDto sales : page.salesItems) {
			List<String> salesItems = new ArrayList<String>();
			// No.
			salesItems.add(String.valueOf(sales.getRowNo()));
			// 名前
			salesItems.add(sales.getKyaName());
			// 項目
			salesItems.add(sales.getKoumokuKbnName());
			// 入金区分：種別
			salesItems.add(sales.getPaymentKbnName());
			// お役立ちフラグ
			salesItems.add(String.valueOf(sales.getUsefulFlagDisp()));
			// 入金区分
			salesItems.add(sales.getPaymentTypeName());
			// 金額
			salesItems.add(String.valueOf(sales.getSaleProceeds()));
			// CSV出力
			csvWriter.writeNext((String[]) salesItems.toArray(new String[0]));
		}
		// 合計出力
		csvWriter.writeNext(new String[]{"合計", String.valueOf(page.totalSales)});

		// 《売掛金入金》の出力
		csvWriter.writeNext(new String[]{""}); // 空行を追加
		csvWriter.writeNext(new String[]{"売掛金入金"});
		// ヘッダー出力
		List<String> hirePurchaseItemsHeader = new ArrayList<String>();
		hirePurchaseItemsHeader.add("No.");
		hirePurchaseItemsHeader.add("名前");
		hirePurchaseItemsHeader.add("項目");
		hirePurchaseItemsHeader.add("入金区分：種別");
		hirePurchaseItemsHeader.add("入金区分");
		hirePurchaseItemsHeader.add("金額");
		csvWriter.writeNext((String[]) hirePurchaseItemsHeader.toArray(new String[0]));
		// 明細出力
		for (RinxReportDto hirePurchase : page.hirePurchaseItems) {
			List<String> hirePurchaseItems = new ArrayList<String>();
			// No.
			hirePurchaseItems.add(String.valueOf(hirePurchase.getRowNo()));
			// 名前
			hirePurchaseItems.add(hirePurchase.getKyaName());
			// 項目
			hirePurchaseItems.add(hirePurchase.getKoumokuKbnName());
			// 入金区分：種別
			hirePurchaseItems.add(hirePurchase.getPaymentKbnName());
			// 入金区分
			hirePurchaseItems.add(hirePurchase.getPaymentTypeName());
			// 金額
			hirePurchaseItems.add(String.valueOf(hirePurchase.getSaleProceeds()));
			// CSV出力
			csvWriter.writeNext((String[]) hirePurchaseItems.toArray(new String[0]));
		}
		// 合計出力
		csvWriter.writeNext(new String[]{"合計", String.valueOf(page.totalHirePurchase)});

		// 《現金支出》の出力
		csvWriter.writeNext(new String[]{""}); // 空行を追加
		csvWriter.writeNext(new String[]{"現金支出"});
		// ヘッダー出力
		List<String> cashbookItemsHeader = new ArrayList<String>();
		cashbookItemsHeader.add("領収書の会社名");
		cashbookItemsHeader.add("商品名");
		cashbookItemsHeader.add("金額");
		csvWriter.writeNext((String[]) cashbookItemsHeader.toArray(new String[0]));
		// 明細出力
		for (RinxReportDto cashbook : page.cashbookItems) {
			List<String> cashbookItems = new ArrayList<String>();
			// 領収書の会社名
			cashbookItems.add(cashbook.getKyaName());
			// 商品名
			cashbookItems.add(cashbook.getGoodsName());
			// 金額
			cashbookItems.add(String.valueOf(cashbook.getSaleProceeds()));
			// CSV出力
			csvWriter.writeNext((String[]) cashbookItems.toArray(new String[0]));
		}

		// 《クーリングオフ、中途解約、返品》の出力
		csvWriter.writeNext(new String[]{""}); // 空行を追加
		csvWriter.writeNext(new String[]{"クーリングオフ、中途解約、返品"});
		// ヘッダー出力
		List<String> cancelItemsHeader = new ArrayList<String>();
		cancelItemsHeader.add("No.");
		cancelItemsHeader.add("名前");
		cancelItemsHeader.add("契約日");
		cancelItemsHeader.add("入金区分");
		cancelItemsHeader.add("契約内容");
		cancelItemsHeader.add("返金額");
		csvWriter.writeNext((String[]) cancelItemsHeader.toArray(new String[0]));
		// 明細出力
		csvWriter.writeNext(new String[]{"新規"});
		for (RinxReportDto cancel : page.cancelItems) {
			List<String> cancelItems = new ArrayList<String>();
			// No.
			cancelItems.add(String.valueOf(cancel.getRowNo()));
			// 名前
			cancelItems.add(cancel.getKyaName());
			// 契約日
			cancelItems.add(GrDate.dateToStr(cancel.getOpenDate(), "yyyy/MM/dd"));
			// 入金区分
			cancelItems.add(cancel.getPaymentTypeName());
			// 契約内容
			cancelItems.add(cancel.getGoodsName());
			// 金額
			cancelItems.add(String.valueOf(cancel.getSaleProceeds()));
			// CSV出力
			csvWriter.writeNext((String[]) cancelItems.toArray(new String[0]));
		}
		// 明細出力
		csvWriter.writeNext(new String[]{"追加"});
		for (RinxReportDto cancel : page.addCancelItems) {
			List<String> addCancelItems = new ArrayList<String>();
			// No.
			addCancelItems.add(String.valueOf(cancel.getRowNo()));
			// 名前
			addCancelItems.add(cancel.getKyaName());
			// 契約日
			addCancelItems.add(GrDate.dateToStr(cancel.getOpenDate(), "yyyy/MM/dd"));
			// 入金区分
			addCancelItems.add(cancel.getPaymentTypeName());
			// 契約内容
			addCancelItems.add(cancel.getGoodsName());
			// 金額
			addCancelItems.add(String.valueOf(cancel.getSaleProceeds()));
			// CSV出力
			csvWriter.writeNext((String[]) addCancelItems.toArray(new String[0]));
		}
		// 明細出力
		csvWriter.writeNext(new String[]{"返品"});
		for (RinxReportDto cancel : page.returnedItems) {
			List<String> addCancelItems = new ArrayList<String>();
			// No.
			addCancelItems.add(String.valueOf(cancel.getRowNo()));
			// 名前
			addCancelItems.add(cancel.getKyaName());
			// 契約日
			addCancelItems.add(GrDate.dateToStr(cancel.getOpenDate(), "yyyy/MM/dd"));
			// 入金区分
			addCancelItems.add(cancel.getPaymentTypeName());
			// 契約内容
			addCancelItems.add(cancel.getGoodsName());
			// 金額
			addCancelItems.add(String.valueOf(cancel.getSaleProceeds()));
			// CSV出力
			csvWriter.writeNext((String[]) addCancelItems.toArray(new String[0]));
		}

		// 《日計》の出力
		csvWriter.writeNext(new String[]{""}); // 空行を追加
		csvWriter.writeNext(new String[]{"月計"});
		csvWriter.writeNext(new String[]{"クレジット計"    , String.valueOf(page.totalCredit)});
		csvWriter.writeNext(new String[]{"ローン計"        , String.valueOf(page.totalLoan)});
		csvWriter.writeNext(new String[]{"振込計"          , String.valueOf(page.totalTransfer)});
		csvWriter.writeNext(new String[]{"売掛金計"        , String.valueOf(page.totalReceivable)});
		csvWriter.writeNext(new String[]{"現金計"          , String.valueOf(page.totalCash)});
		csvWriter.writeNext(new String[]{"ファクタリング計", String.valueOf(page.totalFactoring)});

		csvWriter.writeNext(new String[]{"現金支出計"      , String.valueOf(page.totalCashOut)});
		csvWriter.writeNext(new String[]{"先月の現金残高"  , String.valueOf(page.cashBalanceOfYesterday)});
		csvWriter.writeNext(new String[]{"現金残高"        , String.valueOf(page.cashBalance)});

		csvWriter.writeNext(new String[]{"今月お役立ち計"  , String.valueOf(page.totalUsefulSaleOfToday)});

		csvWriter.writeNext(new String[]{"先月の売掛金残高"        , String.valueOf(page.remainReceivableOfYesterday)});
		csvWriter.writeNext(new String[]{"解約による売掛金残高変動", String.valueOf(page.receivableCancelFluctuation)});
		csvWriter.writeNext(new String[]{"売掛金残高"              , String.valueOf(page.remainReceivable)});

		if (page.isRegistableRemarks()) {
			csvWriter.writeNext(new String[]{"目標までの差額"          , "-"});
		} else {
			csvWriter.writeNext(new String[]{"目標までの差額"          , String.valueOf(page.differenceToGoal)});
		}

		csvWriter.writeNext(new String[]{"自店舗紹介数"            , String.valueOf(page.introductionMyShop)});

		csvWriter.writeNext(new String[]{"アビリティ実来店数"      , String.valueOf(page.abilityCount)});
		csvWriter.writeNext(new String[]{"アビリティ単価"          , String.valueOf(page.abilityAmount)});

		// 《備考》の出力
		if (page.isRegistableRemarks()) {
			csvWriter.writeNext(new String[]{""}); // 空行を追加
			csvWriter.writeNext(new String[]{"備考"});
			csvWriter.writeNext(new String[]{page.rinxMonthlyReportDto.getRemarks()});
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}

		return;
	}

	/**
	 * PDFファイルの作成(PDFの原点は左下、単位は pixel、解像度は 72dpi(1 inch = 25.4mm)
	 *
	 * @param 帳票タイトル
	 * @param テンプフォルダ
	 * @param 店舗名
	 * @param 出力対象日
	 * @param 報告者名
	 * @param 作成日
	 * @param 店舗ごと営業月報データ
	 *
	 * @return テンプフォルダパス(絶対パス)
	 * @throws IOException
	 */
	public String createPdf(String title, String tmpFolder, String tenpoName, String outputDate, String userName, String reportDate, Hmma021MAPage page, boolean ecSiteAble) throws Exception {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		// ディレクトリの作成
		GrFile.makeDirectory(dir);

		Document doc = new Document(PageSize.A4, DOC_MARGIN_LEFT, DOC_MARGIN_RIGHT, DOC_MARGIN_TOP + 1, DOC_MARGIN_BOTTOM);

		PdfWriter pdfwriter = PdfWriter.getInstance(doc, new FileOutputStream(dir + File.separator + "sales_total.pdf"));
		pdfwriter.setBoxSize("art", new Rectangle(DOC_A4_WIDTH, DOC_A4_HEIGHT));

		// (ゴシック25pt(太字)
		font_title = new Font(BaseFont.createFont("HeiseiKakuGo-W5", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED), 25,
				Font.BOLD);
		// (ゴシック15pt(太字)
		font_header = new Font(BaseFont.createFont("HeiseiKakuGo-W5", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED), 15,
				Font.BOLD);
		// ゴシックマスターサイズ
		font_gm = new Font(BaseFont.createFont("HeiseiKakuGo-W5", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED), 8);
		// ゴシック15pt
		font_g15 = new Font(BaseFont.createFont("HeiseiKakuGo-W5", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED), 15);
		// 明朝15pt
		font_m15 = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED), 15);

		// 文章出力開始。
		doc.open();

		// ヘッダー設定
		HeaderFooter headerFooter = new HeaderFooter();
		pdfwriter.setPageEvent(headerFooter);
		headerFooter.setHeader(title);

		// 表紙
		PdfPTable htable = new PdfPTable(2);
		int htable1_width[] = { 30, 70 };
		htable.setWidths(htable1_width);
		// 表紙タイトル
		// PdfPCell htCell1 = new PdfPCell(new Phrase(GrStr.trim(title) +
		// "\n\n\n\n\n\n\n\n\n\n", font_title));
		PdfPCell htCell1 = new PdfPCell(
				new Phrase(GrStr.trim(title) + "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n", font_title));
		htCell1.setHorizontalAlignment(Element.ALIGN_CENTER);
		htCell1.setColspan(2);
		htCell1.setBorderColor(new BaseColor(255, 255, 255));
		htable.addCell(htCell1);
		// 作成日
		PdfPCell hcell1 = new PdfPCell(new Phrase("作成日", font_g15));
		hcell1.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable.addCell(hcell1);
		PdfPCell hcell2 = new PdfPCell(new Phrase("　" + GrStr.trim(reportDate), font_m15));
		htable.addCell(hcell2);
		// 作成者
		PdfPCell hcell3 = new PdfPCell(new Phrase("作成者", font_g15));
		hcell3.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable.addCell(hcell3);
		PdfPCell hcell4 = new PdfPCell(new Phrase("　" + GrStr.trim(userName), font_m15));
		htable.addCell(hcell4);
		// 参照店(選択店舗グループ名)
		PdfPCell hcell5 = new PdfPCell(new Phrase("参照店舗", font_g15));
		hcell5.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable.addCell(hcell5);
		PdfPCell hcell6 = new PdfPCell(new Phrase("　" + GrStr.trim(tenpoName), font_m15));
		htable.addCell(hcell6);

		// 表の幅
		htable.setTotalWidth(COVER_TITLE_WIDTH);
		// rowStart - 書き始める0から始まる行目
		// rowEnd - 最後の行目+1。-1のときは、最後の行までかかれます
		// xPos - 書かれるテーブルの左上の x 座標
		// yPos - 書かれるテーブルの左上の y 座標
		// htable.writeSelectedRows(0, -1, (DOC_A4_WIDTH - COVER_TITLE_WIDTH) /
		// 2 , 450, pdfwriter.getDirectContent());
		htable.writeSelectedRows(0, -1, (DOC_A4_WIDTH - COVER_TITLE_WIDTH) / 2, 600, pdfwriter.getDirectContent());

		doc.resetPageCount();

		// 改ページ
		doc.newPage();

		// タイトル
		PdfPTable titleTable = new PdfPTable(8);
		// カラム幅(相対比率 全て同じサイズ)
		int titleTable_width[] = { 1, 1, 1, 1, 1, 1, 1, 1 };
		titleTable.setWidths(titleTable_width);

		// 背景色
		BaseColor fieldColor = new BaseColor(0xd5, 0xd5, 0xd5);

		// 店舗名
		PdfPCell tCell_1 = new PdfPCell(new Phrase("店舗名", font_gm));
		tCell_1.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_1.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_1);
		PdfPCell tCell_2 = new PdfPCell(new Phrase(GrStr.trim(tenpoName), font_gm));
		tCell_2.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_2);
		// 年月日
		PdfPCell tCell_3 = new PdfPCell(new Phrase("年月", font_gm));
		tCell_3.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_3.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_3);
		PdfPCell tCell_4 = new PdfPCell(new Phrase(GrStr.trim(outputDate), font_gm));
		tCell_4.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_4);
		// 報告者
		PdfPCell tCell_5 = new PdfPCell(new Phrase("報告者", font_gm));
		tCell_5.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_5.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_5);
		PdfPCell tCell_6 = new PdfPCell(new Phrase(GrStr.trim(userName), font_gm));
		tCell_6.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_6);
		// 作成日
		PdfPCell tCell_7 = new PdfPCell(new Phrase("作成日", font_gm));
		tCell_7.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_7.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_7);
		PdfPCell tCell_8 = new PdfPCell(new Phrase(GrStr.trim(reportDate), font_gm));
		tCell_8.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_8);

		// 表の幅
		titleTable.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
		titleTable.setLockedWidth(true);
		titleTable.setSpacingAfter(TABLE_SPACING_AFTER);

		int startIndex = 0;

		// ------------------------------------------------------------------------------------
		// 《売上》
		while (true) {
			int salesTableWidths[] = { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }; // 等間隔に33列
			PdfPTable salesTable = new PdfPTable(salesTableWidths.length);
			salesTable.setWidths(salesTableWidths);

			// 表題
			PdfPCell salesTitle = new PdfPCell(new Phrase("売上", font_gm));
			salesTitle.setColspan(salesTableWidths.length);
			salesTitle.setBorderWidth(0f);
			salesTable.addCell(salesTitle);

			// ヘッダ
			PdfPCell hCell1 = createTitleCell("No.");
			hCell1.setColspan(2);
			salesTable.addCell(hCell1);
			PdfPCell hCell2 = createTitleCell("名前");
			hCell2.setColspan(6);
			salesTable.addCell(hCell2);
			PdfPCell hCell3 = createTitleCell("項目");
			hCell3.setColspan(5);
			salesTable.addCell(hCell3);
			PdfPCell hCell4 = createTitleCell("入金区分：種別");
			hCell4.setColspan(5);
			salesTable.addCell(hCell4);
			PdfPCell hCell5 = createTitleCell("お役立ちフラグ");
			hCell5.setColspan(4);
			salesTable.addCell(hCell5);
			PdfPCell hCell6 = createTitleCell("入金区分");
			hCell6.setColspan(6);
			salesTable.addCell(hCell6);
			PdfPCell hCell7 = createTitleCell("金額");
			hCell7.setColspan(5);
			salesTable.addCell(hCell7);

			// 明細
			int outputCount = 0;
			for (int i = startIndex ; i < page.salesItems.size() ; ++i) {
				RinxReportDto sales = page.salesItems.get(i);
				PdfPCell dR1C1 = createDataNumberCell(sales.getRowNo());
				dR1C1.setColspan(hCell1.getColspan());
				salesTable.addCell(dR1C1);
				PdfPCell dR1C2 = createDataCell(sales.getKyaName());
				dR1C2.setColspan(hCell2.getColspan());
				salesTable.addCell(dR1C2);
				PdfPCell dR1C3 = createDataCell(sales.getKoumokuKbnName());
				dR1C3.setColspan(hCell3.getColspan());
				salesTable.addCell(dR1C3);
				PdfPCell dR1C4 = createDataCell(sales.getPaymentKbnName());
				dR1C4.setColspan(hCell4.getColspan());
				salesTable.addCell(dR1C4);
				PdfPCell dR1C5 = createDataCell(String.valueOf(sales.getUsefulFlagDisp()));
				dR1C5.setColspan(hCell5.getColspan());
				salesTable.addCell(dR1C5);
				PdfPCell dR1C6 = createDataCell(sales.getPaymentTypeName());
				dR1C6.setColspan(hCell6.getColspan());
				salesTable.addCell(dR1C6);
				PdfPCell dR1C7 = createDataAmountCell(sales.getSaleProceeds());
				dR1C7.setColspan(hCell7.getColspan());
				salesTable.addCell(dR1C7);
				if (++outputCount == PDF_MAX_ROW_COUNT_PER_PAGE) break;
			}

			if (page.salesItems.size() == startIndex + outputCount) {
				// フッタ（合計）
				PdfPCell fCell1 = createTitleCell("合計");
				fCell1.setColspan(salesTableWidths.length - hCell7.getColspan());
				salesTable.addCell(fCell1);
				PdfPCell fCell2 = createDataAmountCell(page.totalSales);
				fCell2.setColspan(hCell7.getColspan());
				salesTable.addCell(fCell2);

				// 改ページ
				salesTable.setTotalWidth(salesTableWidths.length * 15f);
				salesTable.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
				salesTable.setLockedWidth(true);
				doc.add(titleTable);
				doc.add(salesTable);
				doc.newPage();
				break;
			}

			// 改ページ
			salesTable.setTotalWidth(salesTableWidths.length * 15f);
			salesTable.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
			salesTable.setLockedWidth(true);
			doc.add(titleTable);
			doc.add(salesTable);
			doc.newPage();
			startIndex += outputCount;
		}

		// ------------------------------------------------------------------------------------
		// 《売掛金入金》
		startIndex = 0;
		while (true) {
			int hirePurchaseWidths[] = { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }; // 等間隔に29列（売上の表から「お役立ちフラグ」の列数を削除）
			PdfPTable hirePurchaseTable = new PdfPTable(hirePurchaseWidths.length);
			hirePurchaseTable.setWidths(hirePurchaseWidths);

			// 表題
			PdfPCell hirePurchaseTitle = new PdfPCell(new Phrase("売掛金入金", font_gm));
			hirePurchaseTitle.setColspan(hirePurchaseWidths.length);
			hirePurchaseTitle.setBorderWidth(0f);
			hirePurchaseTable.addCell(hirePurchaseTitle);

			// ヘッダ
			PdfPCell hCell1 = createTitleCell("No.");
			hCell1.setColspan(2);
			hirePurchaseTable.addCell(hCell1);
			PdfPCell hCell2 = createTitleCell("名前");
			hCell2.setColspan(6);
			hirePurchaseTable.addCell(hCell2);
			PdfPCell hCell3 = createTitleCell("項目");
			hCell3.setColspan(5);
			hirePurchaseTable.addCell(hCell3);
			PdfPCell hCell4 = createTitleCell("入金区分：種別");
			hCell4.setColspan(5);
			hirePurchaseTable.addCell(hCell4);
			PdfPCell hCell5 = createTitleCell("入金区分");
			hCell5.setColspan(6);
			hirePurchaseTable.addCell(hCell5);
			PdfPCell hCell6 = createTitleCell("金額");
			hCell6.setColspan(5);
			hirePurchaseTable.addCell(hCell6);

			// 明細
			int outputCount = 0;
			for (int i = startIndex ; i < page.hirePurchaseItems.size() ; ++i) {
				RinxReportDto hirePurchase = page.hirePurchaseItems.get(i);
				PdfPCell dR1C1 = createDataNumberCell(hirePurchase.getRowNo());
				dR1C1.setColspan(hCell1.getColspan());
				hirePurchaseTable.addCell(dR1C1);
				PdfPCell dR1C2 = createDataCell(hirePurchase.getKyaName());
				dR1C2.setColspan(hCell2.getColspan());
				hirePurchaseTable.addCell(dR1C2);
				PdfPCell dR1C3 = createDataCell(hirePurchase.getKoumokuKbnName());
				dR1C3.setColspan(hCell3.getColspan());
				hirePurchaseTable.addCell(dR1C3);
				PdfPCell dR1C4 = createDataCell(hirePurchase.getPaymentKbnName());
				dR1C4.setColspan(hCell4.getColspan());
				hirePurchaseTable.addCell(dR1C4);
				PdfPCell dR1C5 = createDataCell(hirePurchase.getPaymentTypeName());
				dR1C5.setColspan(hCell5.getColspan());
				hirePurchaseTable.addCell(dR1C5);
				PdfPCell dR1C6 = createDataAmountCell(hirePurchase.getSaleProceeds());
				dR1C6.setColspan(hCell6.getColspan());
				hirePurchaseTable.addCell(dR1C6);
				if (++outputCount == PDF_MAX_ROW_COUNT_PER_PAGE) break;
			}

			if (page.hirePurchaseItems.size() == startIndex + outputCount) {
				// フッタ（合計）
				PdfPCell fCell1 = createTitleCell("合計");
				fCell1.setColspan(hirePurchaseWidths.length - hCell6.getColspan());
				hirePurchaseTable.addCell(fCell1);
				PdfPCell fCell2 = createDataAmountCell(page.totalHirePurchase);
				fCell2.setColspan(hCell6.getColspan());
				hirePurchaseTable.addCell(fCell2);

				// 改ページ
				hirePurchaseTable.setTotalWidth(hirePurchaseWidths.length * 15f);
				hirePurchaseTable.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
				hirePurchaseTable.setLockedWidth(true);
				doc.add(titleTable);
				doc.add(hirePurchaseTable);
				doc.newPage();
				break;
			}

			// 改ページ
			hirePurchaseTable.setTotalWidth(hirePurchaseWidths.length * 15f);
			hirePurchaseTable.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
			hirePurchaseTable.setLockedWidth(true);
			doc.add(titleTable);
			doc.add(hirePurchaseTable);
			doc.newPage();
			startIndex += outputCount;
		}

		// ------------------------------------------------------------------------------------
		// 《現金支出》
		startIndex = 0;
		while (true) {
			int cashbookWidths[] = { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }; // 等間隔に29列（売上の表から「お役立ちフラグ」の列数を削除）
			PdfPTable cashbookTable = new PdfPTable(cashbookWidths.length);
			cashbookTable.setWidths(cashbookWidths);

			// 表題
			PdfPCell cashbookTitle = new PdfPCell(new Phrase("現金支出", font_gm));
			cashbookTitle.setColspan(cashbookWidths.length);
			cashbookTitle.setBorderWidth(0f);
			cashbookTable.addCell(cashbookTitle);

			// ヘッダ
			PdfPCell hCell1 = createTitleCell("領収書の会社名");
			hCell1.setColspan(8);
			cashbookTable.addCell(hCell1);
			PdfPCell hCell2 = createTitleCell("商品名");
			hCell2.setColspan(16);
			cashbookTable.addCell(hCell2);
			PdfPCell hCell3 = createTitleCell("金額");
			hCell3.setColspan(5);
			cashbookTable.addCell(hCell3);

			// 明細
			int outputCount = 0;
			for (int i = startIndex ; i < page.cashbookItems.size() ; ++i) {
				RinxReportDto cashbook = page.cashbookItems.get(i);
				PdfPCell dR1C1 = createDataCell(cashbook.getKyaName());
				dR1C1.setColspan(hCell1.getColspan());
				cashbookTable.addCell(dR1C1);
				PdfPCell dR1C2 = createDataCell(cashbook.getGoodsName());
				dR1C2.setColspan(hCell2.getColspan());
				cashbookTable.addCell(dR1C2);
				PdfPCell dR1C3 = createDataAmountCell(cashbook.getSaleProceeds());
				dR1C3.setColspan(hCell3.getColspan());
				cashbookTable.addCell(dR1C3);
				if (++outputCount == PDF_MAX_ROW_COUNT_PER_PAGE) break;
			}

			if (page.cashbookItems.size() == startIndex + outputCount) {
				// 改ページ
				cashbookTable.setTotalWidth(cashbookWidths.length * 15f);
				cashbookTable.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
				cashbookTable.setLockedWidth(true);
				doc.add(titleTable);
				doc.add(cashbookTable);
				doc.newPage();
				break;
			}

			// 改ページ
			cashbookTable.setTotalWidth(cashbookWidths.length * 15f);
			cashbookTable.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
			cashbookTable.setLockedWidth(true);
			doc.add(titleTable);
			doc.add(cashbookTable);
			doc.newPage();
			startIndex += outputCount;
		}

		// ------------------------------------------------------------------------------------
		// 《クーリングオフ、中途解約、返品》
		startIndex = 0;
		int totalOutputCount = 0;
		while (true) {
			int cancelWidths[] = { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }; // 等間隔に33列
			PdfPTable cancelTable = new PdfPTable(cancelWidths.length);
			cancelTable.setWidths(cancelWidths);

			// 表題
			PdfPCell cancelTitle = new PdfPCell(new Phrase("クーリングオフ、中途解約、返品", font_gm));
			cancelTitle.setColspan(cancelWidths.length);
			cancelTitle.setBorderWidth(0f);
			cancelTable.addCell(cancelTitle);

			// ヘッダ
			PdfPCell hCell1 = createTitleCell("No.");
			hCell1.setColspan(2);
			cancelTable.addCell(hCell1);
			PdfPCell hCell2 = createTitleCell("名前");
			hCell2.setColspan(6);
			cancelTable.addCell(hCell2);
			PdfPCell hCell3 = createTitleCell("契約日");
			hCell3.setColspan(4);
			cancelTable.addCell(hCell3);
			PdfPCell hCell4 = createTitleCell("入金区分");
			hCell4.setColspan(6);
			cancelTable.addCell(hCell4);
			PdfPCell hCell5 = createTitleCell("契約内容");
			hCell5.setColspan(10);
			cancelTable.addCell(hCell5);
			PdfPCell hCell6 = createTitleCell("返金額");
			hCell6.setColspan(5);
			cancelTable.addCell(hCell6);

			// 明細
			int outputCount = 0;
			if (totalOutputCount < page.cancelItems.size()) {
				PdfPCell gCell1 = createTitleCell("新規");
				gCell1.setColspan(cancelWidths.length);
				gCell1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				cancelTable.addCell(gCell1);
				for (int i = startIndex ; i < page.cancelItems.size() ; ++i) {
					RinxReportDto cancel = page.cancelItems.get(i);
					PdfPCell dR1C1 = createDataNumberCell(cancel.getRowNo());
					dR1C1.setColspan(hCell1.getColspan());
					cancelTable.addCell(dR1C1);
					PdfPCell dR1C2 = createDataCell(cancel.getKyaName());
					dR1C2.setColspan(hCell2.getColspan());
					cancelTable.addCell(dR1C2);
					PdfPCell dR1C3 = createDataCell(GrDate.dateToStr(cancel.getOpenDate(), "yyyy/MM/dd"));
					dR1C3.setColspan(hCell3.getColspan());
					cancelTable.addCell(dR1C3);
					PdfPCell dR1C4 = createDataCell(cancel.getPaymentTypeName());
					dR1C4.setColspan(hCell4.getColspan());
					cancelTable.addCell(dR1C4);
					PdfPCell dR1C5 = createDataCell(cancel.getGoodsName());
					dR1C5.setColspan(hCell5.getColspan());
					cancelTable.addCell(dR1C5);
					PdfPCell dR1C6 = createDataAmountCell(cancel.getSaleProceeds());
					dR1C6.setColspan(hCell6.getColspan());
					cancelTable.addCell(dR1C6);
					++totalOutputCount;
					if (++outputCount == PDF_MAX_ROW_COUNT_PER_PAGE) break;
				}

				if (outputCount == PDF_MAX_ROW_COUNT_PER_PAGE) {
					// 改ページ
					cancelTable.setTotalWidth(cancelWidths.length * 15f);
					cancelTable.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
					cancelTable.setLockedWidth(true);
					doc.add(titleTable);
					doc.add(cancelTable);
					doc.newPage();
					startIndex += outputCount;
					continue;
				}

				startIndex = 0;
				PdfPCell gCell2 = createTitleCell("追加");
				gCell2.setColspan(cancelWidths.length);
				gCell2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				cancelTable.addCell(gCell2);
				for (int i = startIndex ; i < page.addCancelItems.size() ; ++i) {
					RinxReportDto cancel = page.addCancelItems.get(i);
					PdfPCell dR1C1 = createDataNumberCell(cancel.getRowNo());
					dR1C1.setColspan(hCell1.getColspan());
					cancelTable.addCell(dR1C1);
					PdfPCell dR1C2 = createDataCell(cancel.getKyaName());
					dR1C2.setColspan(hCell2.getColspan());
					cancelTable.addCell(dR1C2);
					PdfPCell dR1C3 = createDataCell(GrDate.dateToStr(cancel.getOpenDate(), "yyyy/MM/dd"));
					dR1C3.setColspan(hCell3.getColspan());
					cancelTable.addCell(dR1C3);
					PdfPCell dR1C4 = createDataCell(cancel.getPaymentTypeName());
					dR1C4.setColspan(hCell4.getColspan());
					cancelTable.addCell(dR1C4);
					PdfPCell dR1C5 = createDataCell(cancel.getGoodsName());
					dR1C5.setColspan(hCell5.getColspan());
					cancelTable.addCell(dR1C5);
					PdfPCell dR1C6 = createDataAmountCell(cancel.getSaleProceeds());
					dR1C6.setColspan(hCell6.getColspan());
					cancelTable.addCell(dR1C6);
					++totalOutputCount;
					if (++outputCount == PDF_MAX_ROW_COUNT_PER_PAGE) break;
				}

				if (outputCount == PDF_MAX_ROW_COUNT_PER_PAGE) {
					// 改ページ
					cancelTable.setTotalWidth(cancelWidths.length * 15f);
					cancelTable.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
					cancelTable.setLockedWidth(true);
					doc.add(titleTable);
					doc.add(cancelTable);
					doc.newPage();
					startIndex += outputCount;
					continue;
				}

				startIndex = 0;
				PdfPCell gCell3 = createTitleCell("返品");
				gCell3.setColspan(cancelWidths.length);
				gCell3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				cancelTable.addCell(gCell3);
				for (int i = startIndex ; i < page.returnedItems.size() ; ++i) {
					RinxReportDto cancel = page.returnedItems.get(i);
					PdfPCell dR1C1 = createDataNumberCell(cancel.getRowNo());
					dR1C1.setColspan(hCell1.getColspan());
					cancelTable.addCell(dR1C1);
					PdfPCell dR1C2 = createDataCell(cancel.getKyaName());
					dR1C2.setColspan(hCell2.getColspan());
					cancelTable.addCell(dR1C2);
					PdfPCell dR1C3 = createDataCell(GrDate.dateToStr(cancel.getOpenDate(), "yyyy/MM/dd"));
					dR1C3.setColspan(hCell3.getColspan());
					cancelTable.addCell(dR1C3);
					PdfPCell dR1C4 = createDataCell(cancel.getPaymentTypeName());
					dR1C4.setColspan(hCell4.getColspan());
					cancelTable.addCell(dR1C4);
					PdfPCell dR1C5 = createDataCell(cancel.getGoodsName());
					dR1C5.setColspan(hCell5.getColspan());
					cancelTable.addCell(dR1C5);
					PdfPCell dR1C6 = createDataAmountCell(cancel.getSaleProceeds());
					dR1C6.setColspan(hCell6.getColspan());
					cancelTable.addCell(dR1C6);
					++totalOutputCount;
					if (++outputCount == PDF_MAX_ROW_COUNT_PER_PAGE) break;
				}
			} else if (totalOutputCount < page.cancelItems.size() + page.addCancelItems.size()) {
				PdfPCell gCell2 = createTitleCell("追加");
				gCell2.setColspan(cancelWidths.length);
				gCell2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				cancelTable.addCell(gCell2);
				for (int i = startIndex ; i < page.addCancelItems.size() ; ++i) {
					RinxReportDto cancel = page.addCancelItems.get(i);
					PdfPCell dR1C1 = createDataNumberCell(cancel.getRowNo());
					dR1C1.setColspan(hCell1.getColspan());
					cancelTable.addCell(dR1C1);
					PdfPCell dR1C2 = createDataCell(cancel.getKyaName());
					dR1C2.setColspan(hCell2.getColspan());
					cancelTable.addCell(dR1C2);
					PdfPCell dR1C3 = createDataCell(GrDate.dateToStr(cancel.getOpenDate(), "yyyy/MM/dd"));
					dR1C3.setColspan(hCell3.getColspan());
					cancelTable.addCell(dR1C3);
					PdfPCell dR1C4 = createDataCell(cancel.getPaymentTypeName());
					dR1C4.setColspan(hCell4.getColspan());
					cancelTable.addCell(dR1C4);
					PdfPCell dR1C5 = createDataCell(cancel.getGoodsName());
					dR1C5.setColspan(hCell5.getColspan());
					cancelTable.addCell(dR1C5);
					PdfPCell dR1C6 = createDataAmountCell(cancel.getSaleProceeds());
					dR1C6.setColspan(hCell6.getColspan());
					cancelTable.addCell(dR1C6);
					++totalOutputCount;
					if (++outputCount == PDF_MAX_ROW_COUNT_PER_PAGE) break;
				}

				if (outputCount == PDF_MAX_ROW_COUNT_PER_PAGE) {
					// 改ページ
					cancelTable.setTotalWidth(cancelWidths.length * 15f);
					cancelTable.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
					cancelTable.setLockedWidth(true);
					doc.add(titleTable);
					doc.add(cancelTable);
					doc.newPage();
					startIndex += outputCount;
					continue;
				}

				startIndex = 0;
				PdfPCell gCell3 = createTitleCell("返品");
				gCell3.setColspan(cancelWidths.length);
				gCell3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				cancelTable.addCell(gCell3);
				for (int i = startIndex ; i < page.returnedItems.size() ; ++i) {
					RinxReportDto cancel = page.returnedItems.get(i);
					PdfPCell dR1C1 = createDataNumberCell(cancel.getRowNo());
					dR1C1.setColspan(hCell1.getColspan());
					cancelTable.addCell(dR1C1);
					PdfPCell dR1C2 = createDataCell(cancel.getKyaName());
					dR1C2.setColspan(hCell2.getColspan());
					cancelTable.addCell(dR1C2);
					PdfPCell dR1C3 = createDataCell(GrDate.dateToStr(cancel.getOpenDate(), "yyyy/MM/dd"));
					dR1C3.setColspan(hCell3.getColspan());
					cancelTable.addCell(dR1C3);
					PdfPCell dR1C4 = createDataCell(cancel.getPaymentTypeName());
					dR1C4.setColspan(hCell4.getColspan());
					cancelTable.addCell(dR1C4);
					PdfPCell dR1C5 = createDataCell(cancel.getGoodsName());
					dR1C5.setColspan(hCell5.getColspan());
					cancelTable.addCell(dR1C5);
					PdfPCell dR1C6 = createDataAmountCell(cancel.getSaleProceeds());
					dR1C6.setColspan(hCell6.getColspan());
					cancelTable.addCell(dR1C6);
					++totalOutputCount;
					if (++outputCount == PDF_MAX_ROW_COUNT_PER_PAGE) break;
				}
			} else {
				PdfPCell gCell3 = createTitleCell("返品");
				gCell3.setColspan(cancelWidths.length);
				gCell3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				cancelTable.addCell(gCell3);
				for (int i = startIndex ; i < page.returnedItems.size() ; ++i) {
					RinxReportDto cancel = page.returnedItems.get(i);
					PdfPCell dR1C1 = createDataNumberCell(cancel.getRowNo());
					dR1C1.setColspan(hCell1.getColspan());
					cancelTable.addCell(dR1C1);
					PdfPCell dR1C2 = createDataCell(cancel.getKyaName());
					dR1C2.setColspan(hCell2.getColspan());
					cancelTable.addCell(dR1C2);
					PdfPCell dR1C3 = createDataCell(GrDate.dateToStr(cancel.getOpenDate(), "yyyy/MM/dd"));
					dR1C3.setColspan(hCell3.getColspan());
					cancelTable.addCell(dR1C3);
					PdfPCell dR1C4 = createDataCell(cancel.getPaymentTypeName());
					dR1C4.setColspan(hCell4.getColspan());
					cancelTable.addCell(dR1C4);
					PdfPCell dR1C5 = createDataCell(cancel.getGoodsName());
					dR1C5.setColspan(hCell5.getColspan());
					cancelTable.addCell(dR1C5);
					PdfPCell dR1C6 = createDataAmountCell(cancel.getSaleProceeds());
					dR1C6.setColspan(hCell6.getColspan());
					cancelTable.addCell(dR1C6);
					++totalOutputCount;
					if (++outputCount == PDF_MAX_ROW_COUNT_PER_PAGE) break;
				}
			}

			if (page.cancelItems.size() + page.addCancelItems.size() + page.returnedItems.size() == totalOutputCount) {
				// 改ページ
				cancelTable.setTotalWidth(cancelWidths.length * 15f);
				cancelTable.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
				cancelTable.setLockedWidth(true);
				doc.add(titleTable);
				doc.add(cancelTable);
				doc.newPage();
				break;
			}

			// 改ページ
			cancelTable.setTotalWidth(cancelWidths.length * 15f);
			cancelTable.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
			cancelTable.setLockedWidth(true);
			doc.add(titleTable);
			doc.add(cancelTable);
			doc.newPage();
			startIndex += outputCount;
		}

		// ------------------------------------------------------------------------------------
		// 《日計》
		int summaryWidths[] = { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }; // 等間隔に14列
		PdfPTable summaryTable = new PdfPTable(summaryWidths.length);
		summaryTable.setWidths(summaryWidths);
		{
			// 空行用のセルをあらかじめ作成しておく
			PdfPCell hBlankCell = new PdfPCell(new Phrase("", font_gm));
			hBlankCell.setColspan(summaryWidths.length);
			hBlankCell.setBorderWidth(0);

			// 表題
			PdfPCell summaryTitle = new PdfPCell(new Phrase("月計", font_gm));
			summaryTitle.setColspan(summaryWidths.length);
			summaryTitle.setBorderWidth(0f);
			summaryTable.addCell(summaryTitle);

			{ // クレジット計
				PdfPCell hCell1 = createTitleCell("クレジット計");
				hCell1.setColspan(9);
				hCell1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				summaryTable.addCell(hCell1);
				PdfPCell hCell2 = createDataAmountCell(page.totalCredit);
				hCell2.setColspan(5);
				summaryTable.addCell(hCell2);
			}

			{ // ローン計
				PdfPCell hCell1 = createTitleCell("ローン計");
				hCell1.setColspan(9);
				hCell1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				summaryTable.addCell(hCell1);
				PdfPCell hCell2 = createDataAmountCell(page.totalLoan);
				hCell2.setColspan(5);
				summaryTable.addCell(hCell2);
			}

			{ // 振込計
				PdfPCell hCell1 = createTitleCell("振込計");
				hCell1.setColspan(9);
				hCell1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				summaryTable.addCell(hCell1);
				PdfPCell hCell2 = createDataAmountCell(page.totalTransfer);
				hCell2.setColspan(5);
				summaryTable.addCell(hCell2);
			}

			{ // 売掛金計
				PdfPCell hCell1 = createTitleCell("売掛金計");
				hCell1.setColspan(9);
				hCell1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				summaryTable.addCell(hCell1);
				PdfPCell hCell2 = createDataAmountCell(page.totalReceivable);
				hCell2.setColspan(5);
				summaryTable.addCell(hCell2);
			}

			{ // 現金計
				PdfPCell hCell1 = createTitleCell("現金計");
				hCell1.setColspan(9);
				hCell1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				summaryTable.addCell(hCell1);
				PdfPCell hCell2 = createDataAmountCell(page.totalCash);
				hCell2.setColspan(5);
				summaryTable.addCell(hCell2);
			}

			{ // ファクタリング計
				PdfPCell hCell1 = createTitleCell("ファクタリング計");
				hCell1.setColspan(9);
				hCell1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				summaryTable.addCell(hCell1);
				PdfPCell hCell2 = createDataAmountCell(page.totalFactoring);
				hCell2.setColspan(5);
				summaryTable.addCell(hCell2);
			}

			// 空行を追加
			summaryTable.addCell(hBlankCell);

			{ // 現金支出計
				PdfPCell hCell1 = createTitleCell("現金支出計");
				hCell1.setColspan(9);
				hCell1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				summaryTable.addCell(hCell1);
				PdfPCell hCell2 = createDataAmountCell(page.totalCashOut);
				hCell2.setColspan(5);
				summaryTable.addCell(hCell2);
			}

			{ // 先月の現金残高
				PdfPCell hCell1 = createTitleCell("先月の現金残高");
				hCell1.setColspan(9);
				hCell1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				summaryTable.addCell(hCell1);
				PdfPCell hCell2 = createDataAmountCell(page.cashBalanceOfYesterday);
				hCell2.setColspan(5);
				summaryTable.addCell(hCell2);
			}

			{ // 現金残高
				PdfPCell hCell1 = createTitleCell("現金残高");
				hCell1.setColspan(9);
				hCell1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				summaryTable.addCell(hCell1);
				PdfPCell hCell2 = createDataAmountCell(page.cashBalance);
				hCell2.setColspan(5);
				summaryTable.addCell(hCell2);
			}

			// 空行を追加
			summaryTable.addCell(hBlankCell);

			{ // 当日お役立ち計
				PdfPCell hCell1 = createTitleCell("今月お役立ち計");
				hCell1.setColspan(9);
				hCell1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				summaryTable.addCell(hCell1);
				PdfPCell hCell2 = createDataAmountCell(page.totalUsefulSaleOfToday);
				hCell2.setColspan(5);
				summaryTable.addCell(hCell2);
			}

			// 空行を追加
			summaryTable.addCell(hBlankCell);

			{ // 前日の売掛金残高
				PdfPCell hCell1 = createTitleCell("先月の売掛金残高");
				hCell1.setColspan(9);
				hCell1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				summaryTable.addCell(hCell1);
				PdfPCell hCell2 = createDataAmountCell(page.remainReceivableOfYesterday);
				hCell2.setColspan(5);
				summaryTable.addCell(hCell2);
			}

			{ // 解約による売掛金残高変動
				PdfPCell hCell1 = createTitleCell("解約による売掛金残高変動");
				hCell1.setColspan(9);
				hCell1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				summaryTable.addCell(hCell1);
				PdfPCell hCell2 = createDataAmountCell(page.receivableCancelFluctuation);
				hCell2.setColspan(5);
				summaryTable.addCell(hCell2);
			}

			{ // 売掛金残高
				PdfPCell hCell1 = createTitleCell("売掛金残高");
				hCell1.setColspan(9);
				hCell1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				summaryTable.addCell(hCell1);
				PdfPCell hCell2 = createDataAmountCell(page.remainReceivable);
				hCell2.setColspan(5);
				summaryTable.addCell(hCell2);
			}

			// 空行を追加
			summaryTable.addCell(hBlankCell);

			{ // 目標までの差額
				PdfPCell hCell1 = createTitleCell("目標までの差額");
				hCell1.setColspan(9);
				hCell1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				summaryTable.addCell(hCell1);
				PdfPCell hCell2 = null;
				if (page.isRegistableRemarks()) {
					hCell2 = createDataAmountCell(page.differenceToGoal);
				} else {
					hCell2 = createDataCell("-");
				}
				hCell2.setColspan(5);
				summaryTable.addCell(hCell2);
			}

			// 空行を追加
			summaryTable.addCell(hBlankCell);

			{ // 自店舗紹介数
				PdfPCell hCell1 = createTitleCell("自店舗紹介数");
				hCell1.setColspan(9);
				hCell1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				summaryTable.addCell(hCell1);
				PdfPCell hCell2 = createDataPersonCell((long) page.introductionMyShop);
				hCell2.setColspan(5);
				summaryTable.addCell(hCell2);
			}

			// 空行を追加
			summaryTable.addCell(hBlankCell);

			{ // アビリティ実来店数
				PdfPCell hCell1 = createTitleCell("アビリティ実来店数");
				hCell1.setColspan(9);
				hCell1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				summaryTable.addCell(hCell1);
				PdfPCell hCell2 = createDataPersonCell((long) page.abilityCount);
				hCell2.setColspan(5);
				summaryTable.addCell(hCell2);
			}

			{ // アビリティ単価
				PdfPCell hCell1 = createTitleCell("アビリティ単価");
				hCell1.setColspan(9);
				hCell1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				summaryTable.addCell(hCell1);
				PdfPCell hCell2 = createDataAmountCell(page.abilityAmount);
				hCell2.setColspan(5);
				summaryTable.addCell(hCell2);
			}
		}
		summaryTable.setTotalWidth(summaryWidths.length * 15f);
		summaryTable.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
		summaryTable.setLockedWidth(true);
		summaryTable.setSpacingAfter(TABLE_SPACING_AFTER);

		doc.add(titleTable);
		doc.add(summaryTable);

		// ------------------------------------------------------------------------------------
		// 《備考》
		int remarksWidths[] = { 1 };
		PdfPTable remarksTable = new PdfPTable(remarksWidths.length);
		remarksTable.setWidths(remarksWidths);
		{
			// 表題
			PdfPCell remarksTitle = new PdfPCell(new Phrase("備考", font_gm));
			remarksTitle.setColspan(remarksWidths.length);
			remarksTitle.setBorderWidth(0f);
			remarksTable.addCell(remarksTitle);

			{ // 備考
				String remarks = page.rinxMonthlyReportDto.getRemarks();
				if (page.isRegistableRemarks() || page.remarks == null || "".equals(remarks)) remarks = " ";
				PdfPCell hCell1 = createDataCell(remarks);
				hCell1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				remarksTable.addCell(hCell1);
			}
		}
		remarksTable.setTotalWidth(REPORT_TABLE_WIDTH);
		remarksTable.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
		remarksTable.setLockedWidth(true);
		remarksTable.setSpacingAfter(TABLE_SPACING_AFTER);

		doc.add(remarksTable);

		// -----------------------------------------------------------------

		ColumnText columnText = new ColumnText(pdfwriter.getDirectContent());
		// Column definition
		float[][] x = { { doc.left(), doc.left() + TABLE_COLUMN_WIDTH },
				{ doc.right() - TABLE_COLUMN_WIDTH, doc.right() } };

		int count = 0;
		float height = titleTable.getTotalHeight();

		int status = ColumnText.START_COLUMN;
		// render the column as long as it has content
		while (ColumnText.hasMoreText(status)) {
			// set the dimensions of the current column
			columnText.setSimpleColumn(x[count][0], doc.bottom(), x[count][1],
					doc.top() - height - TABLE_SPACING_AFTER);

			// render as much content as possible
			status = columnText.go();

			// go to a new page if you've reached the last column
			if (++count > 1) {
				count = 0;
				doc.newPage();
			}
		}
		doc.newPage();

		doc.close();

		return dir;
	}
}
