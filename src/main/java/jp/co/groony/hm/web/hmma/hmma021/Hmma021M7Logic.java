package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.RinxReportDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;
import au.com.bytecode.opencsv.CSVWriter;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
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

/**
 * 【RINX様向け専用帳票】新規管理表画面用ロジッククラス
 * @author t.kitagawa
 */
public class Hmma021M7Logic extends Hmma021MLogic {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * @param hmma021m7Page
	 * @return
	 */
	public List<RinxReportDto> getNewSalesItems(Hmma021M7Page hmma021m7Page) {
		List<RinxReportDto> newSalesItems = new ArrayList<RinxReportDto>();

		// 抽出範囲日付の作成
		String fromDate = "";
		String toDate = "";
		fromDate = GrDate.timestampToStr(hmma021m7Page.startTs, "yyyyMMdd");
		toDate = GrDate.timestampToStr(hmma021m7Page.endTs, "yyyyMMdd");

		// 初回来店動機の条件区作成
		String[] raitenDoukiArray = {""};
		if (null != hmma021m7Page.raitenDouki) {
			raitenDoukiArray = hmma021m7Page.raitenDouki.split(",");
		}
		// 店舗コード取得
		int officeCd = hmma021m7Page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(hmma021m7Page.schTenpoGroup));

		// 新規データ取得
		newSalesItems = rinxReportDao.selectForNewReport(hmma021m7Page.getHansokuUserDto().getCompanyCd(), officeCd, fromDate, toDate, new String[]{"11", "12", "13", "14", "15"}, raitenDoukiArray, false);

		return newSalesItems;
	}

	/**
	 * @param hmma021m7Page
	 * @return
	 */
	public List<RinxReportDto> getNewSalesEachItems(Hmma021M7Page hmma021m7Page) {
		List<RinxReportDto> newSalesItems = new ArrayList<RinxReportDto>();

		// 抽出範囲日付の作成
		String fromDate = "";
		String toDate = "";
		fromDate = GrDate.timestampToStr(hmma021m7Page.startTs, "yyyyMMdd");
		toDate = GrDate.timestampToStr(hmma021m7Page.endTs, "yyyyMMdd");

		// 初回来店動機の条件区作成
		String[] raitenDoukiArray = {""};
		if (null != hmma021m7Page.raitenDouki) {
			raitenDoukiArray = hmma021m7Page.raitenDouki.split(",");
		}
		// 店舗コード取得
		int officeCd = hmma021m7Page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(hmma021m7Page.schTenpoGroup));

		// 新規データ取得
		newSalesItems = rinxReportDao.selectForNewReport(hmma021m7Page.getHansokuUserDto().getCompanyCd(), officeCd, fromDate, toDate, new String[]{"30"}, raitenDoukiArray, false);

		return newSalesItems;
	}

	/**
	 * @param hmma021m7Page
	 * @return
	 */
	public List<RinxReportDto> getNewHirePurchaseItems(Hmma021M7Page hmma021m7Page) {
		List<RinxReportDto> newSalesItems = new ArrayList<RinxReportDto>();

		// 抽出範囲日付の作成
		String fromDate = "";
		String toDate = "";
		fromDate = GrDate.timestampToStr(hmma021m7Page.startTs, "yyyyMMdd");
		toDate = GrDate.timestampToStr(hmma021m7Page.endTs, "yyyyMMdd");

		// 店舗コード取得
		int officeCd = hmma021m7Page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(hmma021m7Page.schTenpoGroup));

		// 新規データ取得
		newSalesItems = rinxReportDao.selectHirePurchaseForNewReport(hmma021m7Page.getHansokuUserDto().getCompanyCd(), officeCd, fromDate, toDate, new String[]{"11", "12", "13", "14", "15"});

		return newSalesItems;
	}

	/**
	 * @param hmma021m7Page
	 * @return
	 */
	public List<RinxReportDto> getNewHirePurchaseEachItems(Hmma021M7Page hmma021m7Page) {
		List<RinxReportDto> newSalesItems = new ArrayList<RinxReportDto>();

		// 抽出範囲日付の作成
		String fromDate = "";
		String toDate = "";
		fromDate = GrDate.timestampToStr(hmma021m7Page.startTs, "yyyyMMdd");
		toDate = GrDate.timestampToStr(hmma021m7Page.endTs, "yyyyMMdd");

		// 店舗コード取得
		int officeCd = hmma021m7Page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(hmma021m7Page.schTenpoGroup));

		// 新規データ取得
		newSalesItems = rinxReportDao.selectHirePurchaseForNewReport(hmma021m7Page.getHansokuUserDto().getCompanyCd(), officeCd, fromDate, toDate, new String[]{"30"});

		return newSalesItems;
	}

	/**
	 * @param hmma021m7Page
	 * @return
	 */
	public List<RinxReportDto> getNewSales2Items(Hmma021M7Page hmma021m7Page) {
		List<RinxReportDto> newSalesItems = new ArrayList<RinxReportDto>();

		// 抽出範囲日付の作成
		String fromDate = "";
		String toDate = "";
		if (hmma021m7Page.dateSelectedFlag) {
			fromDate = GrDate.timestampToStr(hmma021m7Page.startTs, "yyyyMMdd");
			toDate = GrDate.timestampToStr(hmma021m7Page.endTs, "yyyyMMdd");
		} else {
			fromDate = String.format("%04d", hmma021m7Page.year) + String.format("%02d", hmma021m7Page.month) + String.format("%02d", 1);
			toDate = String.format("%04d", hmma021m7Page.year) + String.format("%02d", hmma021m7Page.month) + String.format("%02d", GrDate.getManthEnd(hmma021m7Page.year, hmma021m7Page.month));
		}
		// 初回来店動機の条件区作成
		String[] raitenDoukiArray = {""};
		if (null != hmma021m7Page.raitenDouki) {
			raitenDoukiArray = hmma021m7Page.raitenDouki.split(",");
		}
		// 店舗コード取得
		int officeCd = hmma021m7Page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(hmma021m7Page.schTenpoGroup));
		// 新規データ取得
		newSalesItems = rinxReportDao.selectForNewReport(hmma021m7Page.getHansokuUserDto().getCompanyCd(), officeCd, fromDate, toDate, new String[]{"11", "12", "13", "14", "15", "30"}, raitenDoukiArray, true);

		return newSalesItems;
	}

	/**
	 * @param hmma021m7Page
	 * @return
	 */
	public List<RinxReportDto> getHaUserNewUnitPriceItems(Hmma021M7Page hmma021m7Page) {
		List<RinxReportDto> newSalesItems = new ArrayList<RinxReportDto>();

		// 抽出範囲日付の作成
		String fromDate = "";
		String toDate = "";
		if (hmma021m7Page.dateSelectedFlag) {
			fromDate = GrDate.timestampToStr(hmma021m7Page.startTs, "yyyyMMdd");
			toDate = GrDate.timestampToStr(hmma021m7Page.endTs, "yyyyMMdd");
		} else {
			fromDate = String.format("%04d", hmma021m7Page.year) + String.format("%02d", hmma021m7Page.month) + String.format("%02d", 1);
			toDate = String.format("%04d", hmma021m7Page.year) + String.format("%02d", hmma021m7Page.month) + String.format("%02d", GrDate.getManthEnd(hmma021m7Page.year, hmma021m7Page.month));
		}
		// 初回来店動機の条件区作成
		String[] raitenDoukiArray = {""};
		if (null != hmma021m7Page.raitenDouki) {
			raitenDoukiArray = hmma021m7Page.raitenDouki.split(",");
		}
		// 店舗コード取得
		int officeCd = hmma021m7Page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(hmma021m7Page.schTenpoGroup));
		// 新規データ取得
		newSalesItems = rinxReportDao.selectForNewTantouReport(hmma021m7Page.getHansokuUserDto().getCompanyCd(), officeCd, fromDate, toDate, new String[]{"11", "12", "13", "14", "15", "30"}, raitenDoukiArray, false);

		return newSalesItems;
	}

	/**
	 * PDFファイルの作成(PDFの原点は左下、単位は pixel、解像度は 72dpi(1 inch = 25.4mm)
	 * @param paramMap
	 * @param dateSelectedFlag
	 *
	 * @param 帳票タイトル
	 * @param テンプフォルダ
	 * @param 店舗名
	 * @param 出力対象日
	 * @param 報告者名
	 * @param 作成日
	 * @param 店舗ごと営業日報データ
	 *            Dto
	 *
	 * @return テンプフォルダパス(絶対パス)
	 * @throws IOException
	 */
	@SuppressWarnings("unchecked")
	public String createPdf(String title, String tmpFolder, String tenpoName, String outputDate, String userName,
			String reportDate, Map<String, Object> paramMap, boolean dateSelectedFlag) throws Exception {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator
				+ HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		// ディレクトリの作成
		GrFile.makeDirectory(dir);

		Document doc = new Document(PageSize.A4, DOC_MARGIN_LEFT, DOC_MARGIN_RIGHT, DOC_MARGIN_TOP + 1,
				DOC_MARGIN_BOTTOM);

		PdfWriter pdfwriter = PdfWriter.getInstance(doc,
				new FileOutputStream(dir + File.separator + "sales_total.pdf"));
		pdfwriter.setBoxSize("art", new Rectangle(DOC_A4_WIDTH, DOC_A4_HEIGHT));

		// フォント初期化
		initFont();

		// 文章出力開始。
		doc.open();

		// ヘッダー設定
		HeaderFooter headerFooter = new HeaderFooter();
		pdfwriter.setPageEvent(headerFooter);
		headerFooter.setHeader(title);

		// 表紙作成
		createCover(title, tenpoName, userName, reportDate, pdfwriter);

		doc.resetPageCount();

		// 改ページ
		doc.newPage();

		// 背景色
		BaseColor fieldColor = new BaseColor(0xd5, 0xd5, 0xd5);
		BaseColor titleColor = new BaseColor(0x9b, 0x9b, 0x9b);

		// 帳票情報テーブル作成
		PdfPTable titleTable = createReportInfoTable(tenpoName, outputDate, userName, reportDate, dateSelectedFlag, fieldColor);

		doc.add(titleTable);

		// 各種パラメータ取得
		List<RinxReportDto> newSalesItems = (List<RinxReportDto>) paramMap.get("newSalesItems");
		List<RinxReportDto> newSales2Items = (List<RinxReportDto>) paramMap.get("newSales2Items");
		Integer newUnitPrice = (Integer) paramMap.get("newUnitPrice");
		Integer newTotalAmount = (Integer) paramMap.get("newTotalAmount");
		List<RinxReportDto> haUserNewUnitPriceItems = (List<RinxReportDto>) paramMap.get("haUserNewUnitPriceItems");
		Integer totalNumberOfVisitsCnt = (Integer) paramMap.get("totalNumberOfVisitsCnt");
		Integer internetNewCnt = (Integer) paramMap.get("internetNewCnt");
		Integer otherCnt = (Integer) paramMap.get("otherCnt");
		Integer otherUnitPrice = (Integer) paramMap.get("otherUnitPrice");
		Integer totalAmount = (Integer) paramMap.get("totalAmount");
		Integer totalSaleProceedsReceivable = (Integer) paramMap.get("totalSaleProceedsReceivable");
		List<RinxReportDto> newSalesEachItems = (List<RinxReportDto>) paramMap.get("newSalesEachItems");
		List<RinxReportDto> newHirePurchaseItems = (List<RinxReportDto>) paramMap.get("newHirePurchaseItems");
		List<RinxReportDto> newHirePurchaseEachItems = (List<RinxReportDto>) paramMap.get("newHirePurchaseEachItems");

		// ------------------------------------------------------------------------------------
		// 新規テーブル作成
		PdfPTable newTable = createNewTable(titleColor, "新規", newSalesItems, newSalesEachItems);
		// 売掛金入金テーブル作成
		PdfPTable hirePurchaseTable = createNewTable(titleColor, "売掛金入金", newHirePurchaseItems, newHirePurchaseEachItems);
		// 総額テーブル作成
		PdfPTable tableTotal = createTotalTable(titleColor, newUnitPrice, newTotalAmount);
		// 担当者別新規単価テーブル作成
		PdfPTable haUserNewUnitPriceTable = createHaUserNewUnitPriceTable(titleColor, haUserNewUnitPriceItems);
		// 集計テーブル作成
		PdfPTable summaryTable = createSummaryTable(titleColor, totalNumberOfVisitsCnt, internetNewCnt, otherCnt, otherUnitPrice, totalAmount, totalSaleProceedsReceivable);
		// 紹介・看板・その他テーブル作成
		PdfPTable newTable2 = createNewTable2(titleColor, newSales2Items);

		ColumnText columnText = new ColumnText(pdfwriter.getDirectContent());
		// Column definition
//		float[][] x = { { doc.left(), doc.left() + TABLE_COLUMN_WIDTH },
//				{ doc.right() - TABLE_COLUMN_WIDTH, doc.right() } };
		float[][] x = { { doc.left(), doc.left() + TABLE_COLUMN_WIDTH },
				{ doc.right() - TABLE_COLUMN_WIDTH, doc.right() } };

		columnText.addElement(newTable);					// 新規テーブル
		columnText.addElement(hirePurchaseTable);			// 売掛金入金テーブル
		columnText.addElement(tableTotal);					// 総額テーブル
		columnText.addElement(haUserNewUnitPriceTable);		// 担当者別新規単価テーブル
		columnText.addElement(summaryTable);				// 集計テーブル
		columnText.addElement(newTable2);					// 紹介・看板・その他テーブル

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

	/**
	 * フォント初期化
	 * @throws DocumentException
	 * @throws IOException
	 */
	private void initFont() throws DocumentException, IOException {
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
	}

	/**
	 * 表紙作成
	 * @param title
	 * @param tenpoName
	 * @param userName
	 * @param reportDate
	 * @param pdfwriter
	 * @throws DocumentException
	 */
	private void createCover(String title, String tenpoName, String userName, String reportDate, PdfWriter pdfwriter)
			throws DocumentException {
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
	}

	/**
	 * 帳票情報テーブル作成
	 * @param tenpoName
	 * @param outputDate
	 * @param userName
	 * @param reportDate
	 * @param dateSelectedFlag
	 * @param fieldColor
	 * @return
	 * @throws DocumentException
	 */
	private PdfPTable createReportInfoTable(String tenpoName, String outputDate, String userName, String reportDate,
			boolean dateSelectedFlag, BaseColor fieldColor) throws DocumentException {
		// タイトル
		PdfPTable titleTable = new PdfPTable(8);
		// カラム幅(相対比率 全て同じサイズ)
		int titleTable_width[] = { 1, 1, 1, 1, 1, 1, 1, 1 };
		titleTable.setWidths(titleTable_width);

		// 店舗名
		PdfPCell tCell_1 = new PdfPCell(new Phrase("店舗名", font_gm));
		tCell_1.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_1.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_1);
		PdfPCell tCell_2 = new PdfPCell(new Phrase(GrStr.trim(tenpoName), font_gm));
		tCell_2.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_2);
		// 年月
		PdfPCell tCell_3 = new PdfPCell(new Phrase(dateSelectedFlag ? "年月日" : "年月", font_gm));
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
		return titleTable;
	}

	/**
	 * 新規テーブル作成
	 * @param titleColor
	 * @param newSalesItems
	 * @return
	 * @throws DocumentException
	 */
	private PdfPTable createNewTable(BaseColor titleColor, String tableName, List<RinxReportDto> newSalesItems, List<RinxReportDto> newSalesEachItems) throws DocumentException {
		// 新規
		PdfPTable table = new PdfPTable(6);
		int tableWidth[] = { 1, 1, 1, 1, 1, 1 };
		table.setWidths(tableWidth);

		// 大項目(濃いグレー)
		PdfPCell pdfCell = null;

		pdfCell = new PdfPCell(new Phrase(tableName, font_gm));
		pdfCell.setColspan(6);
		pdfCell.setBackgroundColor(titleColor);
		pdfCell.setHorizontalAlignment(Element.ALIGN_CENTER);
		table.addCell(pdfCell);

		// 中項目(薄いグレー)
		pdfCell = createTitleCell("No");
		table.addCell(pdfCell);
		pdfCell = createTitleCell("名前");
		table.addCell(pdfCell);
		pdfCell = createTitleCell("金額");
		table.addCell(pdfCell);
		pdfCell = createTitleCell("入金");
		table.addCell(pdfCell);
		pdfCell = createTitleCell("売掛金");
		table.addCell(pdfCell);
		pdfCell = createTitleCell("担当者");
		table.addCell(pdfCell);

		for (int i = 0; i < newSalesItems.size(); i++) {
			RinxReportDto rinxReportDto = newSalesItems.get(i);

			PdfPCell dataCell = null;
			// No
			dataCell = createDataNumberCell(rinxReportDto.getRowNo());
			table.addCell(dataCell);
			// 名前
			dataCell = createDataCell(rinxReportDto.getKyaName());
			table.addCell(dataCell);
			// 金額
			dataCell = createDataAmountCell(rinxReportDto.getSaleProceeds().longValue());
			table.addCell(dataCell);
			// 入金
			dataCell = createDataAmountCell(rinxReportDto.getPayment().longValue());
			table.addCell(dataCell);
			// 売掛金
			dataCell = createDataAmountCell(rinxReportDto.getSaleProceedsReceivable().longValue());
			table.addCell(dataCell);
			// 担当者
			dataCell = createDataCell(rinxReportDto.getHaUserName());
			table.addCell(dataCell);
		}

		pdfCell = createTitleCell("都度");
		pdfCell.setColspan(tableWidth.length);
		pdfCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		table.addCell(pdfCell);

		for (int i = 0; i < newSalesEachItems.size(); i++) {
			RinxReportDto rinxReportDto = newSalesEachItems.get(i);

			PdfPCell dataCell = null;
			// No
			dataCell = createDataNumberCell(rinxReportDto.getRowNo());
			table.addCell(dataCell);
			// 名前
			dataCell = createDataCell(rinxReportDto.getKyaName());
			table.addCell(dataCell);
			// 金額
			dataCell = createDataAmountCell(rinxReportDto.getSaleProceeds().longValue());
			table.addCell(dataCell);
			// 入金
			dataCell = createDataAmountCell(rinxReportDto.getPayment().longValue());
			table.addCell(dataCell);
			// 売掛金
			dataCell = createDataAmountCell(rinxReportDto.getSaleProceedsReceivable().longValue());
			table.addCell(dataCell);
			// 担当者
			dataCell = createDataCell(rinxReportDto.getHaUserName());
			table.addCell(dataCell);
		}

		table.setHeaderRows(2);
		table.setTotalWidth(REPORT_TABLE_WIDTH);
		table.setLockedWidth(true);
		table.setSpacingAfter(TABLE_SPACING_AFTER);
		table.setHorizontalAlignment(Element.ALIGN_LEFT);
		return table;
	}

	/**
	 * 総額テーブル作成
	 * @param titleColor
	 * @param newUnitPrice
	 * @param newTotalAmount
	 * @return
	 * @throws DocumentException
	 */
	private PdfPTable createTotalTable(BaseColor titleColor, Integer newUnitPrice, Integer newTotalAmount) throws DocumentException {
		// 総額
		PdfPTable table = new PdfPTable(2);
		int tableWidth[] = { 1, 1 };
		table.setWidths(tableWidth);

		PdfPCell pdfCell = null;

		// 中項目(薄いグレー)
		pdfCell = createTitleCell("新規単価");
		table.addCell(pdfCell);
		pdfCell = createTitleCell("新規総額");
		table.addCell(pdfCell);

		// データ部
		PdfPCell dataCell = null;
		// 新規単価
		dataCell = createDataAmountCell(newUnitPrice.longValue());
		table.addCell(dataCell);
		// 新規総額
		dataCell = createDataAmountCell(newTotalAmount.longValue());
		table.addCell(dataCell);

		table.setHeaderRows(1);
		table.setTotalWidth(120f);
		table.setLockedWidth(true);
		table.setSpacingAfter(TABLE_SPACING_AFTER);
		table.setHorizontalAlignment(Element.ALIGN_LEFT);

		return table;
	}

	/**
	 * 担当者別新規単価テーブル作成
	 * @param titleColor
	 * @param haUserNewUnitPriceItems
	 * @return
	 * @throws DocumentException
	 */
	private PdfPTable createHaUserNewUnitPriceTable(BaseColor titleColor, List<RinxReportDto> haUserNewUnitPriceItems) throws DocumentException {
		// 新規
		PdfPTable table = new PdfPTable(2);
		int tableWidth[] = { 1, 1 };
		table.setWidths(tableWidth);

		// 大項目(濃いグレー)
		PdfPCell pdfCell = null;

		pdfCell = new PdfPCell(new Phrase("担当者別新規単価", font_gm));
		pdfCell.setColspan(2);
		pdfCell.setBackgroundColor(titleColor);
		pdfCell.setHorizontalAlignment(Element.ALIGN_CENTER);
		table.addCell(pdfCell);

		// 中項目(薄いグレー)
		pdfCell = createTitleCell("担当者");
		table.addCell(pdfCell);
		pdfCell = createTitleCell("新規単価");
		table.addCell(pdfCell);

		for (int i = 0; i < haUserNewUnitPriceItems.size(); i++) {
			RinxReportDto rinxReportDto = haUserNewUnitPriceItems.get(i);

			PdfPCell dataCell = null;
			// 担当者
			dataCell = createDataCell(rinxReportDto.getHaUserName());
			table.addCell(dataCell);
			// 新規単価
			dataCell = createDataAmountCell(rinxReportDto.getHaUserNewUnitPrice().longValue());
			table.addCell(dataCell);
		}

		table.setHeaderRows(2);
		table.setTotalWidth(120f);
		table.setLockedWidth(true);
		table.setSpacingAfter(TABLE_SPACING_AFTER);
		table.setHorizontalAlignment(Element.ALIGN_LEFT);
		return table;
	}

	/**
	 * 集計テーブル作成
	 * @param titleColor
	 * @param totalNumberOfVisitsCnt
	 * @param internetNewCnt
	 * @param otherCnt
	 * @param otherUnitPrice
	 * @param totalAmount
	 * @param totalSaleProceedsReceivable
	 * @return
	 * @throws DocumentException
	 */
	private PdfPTable createSummaryTable(BaseColor titleColor, Integer totalNumberOfVisitsCnt, Integer internetNewCnt, Integer otherCnt, Integer otherUnitPrice, Integer totalAmount, Integer totalSaleProceedsReceivable) throws DocumentException {
		// 総額
		PdfPTable table = new PdfPTable(6);
		int tableWidth[] = { 1, 1, 1, 1, 1, 1 };
		table.setWidths(tableWidth);

		PdfPCell pdfCell = null;

		// 中項目(薄いグレー)
		pdfCell = createTitleCell("総来店")	;
		table.addCell(pdfCell);
		pdfCell = createTitleCell("ネット新規");
		table.addCell(pdfCell);
		pdfCell = createTitleCell("その他");
		table.addCell(pdfCell);
		pdfCell = createTitleCell("その他単価");
		table.addCell(pdfCell);
		pdfCell = createTitleCell("総額");
		table.addCell(pdfCell);
		pdfCell = createTitleCell("売掛金");
		table.addCell(pdfCell);

		// データ部
		PdfPCell dataCell = null;
		// 総来店
		dataCell = createDataPersonCell(totalNumberOfVisitsCnt.longValue());
		table.addCell(dataCell);
		// ネット新規
		dataCell = createDataPersonCell(internetNewCnt.longValue());
		table.addCell(dataCell);
		// その他
		dataCell = createDataPersonCell(otherCnt.longValue());
		table.addCell(dataCell);
		// その他単価
		dataCell = createDataAmountCell(otherUnitPrice.longValue());
		table.addCell(dataCell);
		// 総額
		dataCell = createDataAmountCell(totalAmount.longValue());
		table.addCell(dataCell);
		// 売掛金
		dataCell = createDataAmountCell(totalSaleProceedsReceivable.longValue());
		table.addCell(dataCell);

		table.setHeaderRows(1);
		table.setTotalWidth(REPORT_TABLE_WIDTH);
		table.setLockedWidth(true);
		table.setSpacingAfter(TABLE_SPACING_AFTER);
		table.setHorizontalAlignment(Element.ALIGN_LEFT);
		return table;
	}

	/**
	 * 紹介・看板・その他テーブル作成
	 * @param titleColor
	 * @param newSales2Items
	 * @return
	 * @throws DocumentException
	 */
	private PdfPTable createNewTable2(BaseColor titleColor, List<RinxReportDto> newSales2Items) throws DocumentException {
		// 新規
		PdfPTable table = new PdfPTable(6);
		int tableWidth[] = { 1, 1, 1, 1, 1, 1 };
		table.setWidths(tableWidth);

		// 大項目(濃いグレー)
		PdfPCell pdfCell = null;

		pdfCell = new PdfPCell(new Phrase("紹介・看板・その他", font_gm));
		pdfCell.setColspan(6);
		pdfCell.setBackgroundColor(titleColor);
		pdfCell.setHorizontalAlignment(Element.ALIGN_CENTER);
		table.addCell(pdfCell);

		// 中項目(薄いグレー)
		pdfCell = createTitleCell("No");
		table.addCell(pdfCell);
		pdfCell = createTitleCell("名前");
		table.addCell(pdfCell);
		pdfCell = createTitleCell("金額");
		table.addCell(pdfCell);
		pdfCell = createTitleCell("入金");
		table.addCell(pdfCell);
		pdfCell = createTitleCell("売掛金");
		table.addCell(pdfCell);
		pdfCell = createTitleCell("担当者");
		table.addCell(pdfCell);

		for (int i = 0; i < newSales2Items.size(); i++) {
			RinxReportDto rinxReportDto = newSales2Items.get(i);

			PdfPCell dataCell = null;
			// No
			dataCell = createDataNumberCell(rinxReportDto.getRowNo());
			table.addCell(dataCell);
			// 名前
			dataCell = createDataCell(rinxReportDto.getKyaName());
			table.addCell(dataCell);
			// 金額
			dataCell = createDataAmountCell(rinxReportDto.getSaleProceeds().longValue());
			table.addCell(dataCell);
			// 入金
			dataCell = createDataAmountCell(rinxReportDto.getPayment().longValue());
			table.addCell(dataCell);
			// 売掛金
			dataCell = createDataAmountCell(rinxReportDto.getSaleProceedsReceivable().longValue());
			table.addCell(dataCell);
			// 担当者
			dataCell = createDataCell(rinxReportDto.getHaUserName());
			table.addCell(dataCell);
		}

		table.setHeaderRows(2);
		table.setTotalWidth(REPORT_TABLE_WIDTH);
		table.setLockedWidth(true);
		table.setSpacingAfter(TABLE_SPACING_AFTER);
		table.setHorizontalAlignment(Element.ALIGN_LEFT);
		return table;
	}

	/**
	 * エクスポートするCSVデータ作成
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param salReportTotalUpDtoItems 集計データ
	 * @param totalReportDto 合計値データ
	 * @throws IOException
	 */
	@SuppressWarnings("unchecked")
	public void createExportFile(String tmpFolder,  Integer companyCd, Integer tenpoGroupNo, Map<String, Object> paramMap) throws IOException {

		// 各種パラメータ取得
		List<RinxReportDto> newSalesItems = (List<RinxReportDto>) paramMap.get("newSalesItems");
		List<RinxReportDto> newSales2Items = (List<RinxReportDto>) paramMap.get("newSales2Items");
		Integer newUnitPrice = (Integer) paramMap.get("newUnitPrice");
		Integer newTotalAmount = (Integer) paramMap.get("newTotalAmount");
		List<RinxReportDto> haUserNewUnitPriceItems = (List<RinxReportDto>) paramMap.get("haUserNewUnitPriceItems");
		Integer totalNumberOfVisitsCnt = (Integer) paramMap.get("totalNumberOfVisitsCnt");
		Integer internetNewCnt = (Integer) paramMap.get("internetNewCnt");
		Integer otherCnt = (Integer) paramMap.get("otherCnt");
		Integer otherUnitPrice = (Integer) paramMap.get("otherUnitPrice");
		Integer totalAmount = (Integer) paramMap.get("totalAmount");
		Integer totalSaleProceedsReceivable = (Integer) paramMap.get("totalSaleProceedsReceivable");
		List<RinxReportDto> newSalesEachItems = (List<RinxReportDto>) paramMap.get("newSalesEachItems");
		List<RinxReportDto> newHirePurchaseItems = (List<RinxReportDto>) paramMap.get("newHirePurchaseItems");
		List<RinxReportDto> newHirePurchaseEachItems = (List<RinxReportDto>) paramMap.get("newHirePurchaseEachItems");

		// ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		// ディレクトリの作成
		GrFile.makeDirectory(dir);

		// エクスポートCSVファイルライターの生成
		CSVWriter csvWriter = new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		// タイトル行初期化
		List<String> titleLine = new ArrayList<String>();
		// データ行初期化
		List<String> dataLine = new ArrayList<String>();

		// 新規----------------------------------------
		writeNewCsvData("新規", newSalesItems, csvWriter, titleLine, dataLine);
		writeNewCsvData("新規（都度）", newSalesEachItems, csvWriter, titleLine, dataLine);
		writeNewCsvData("売掛金入金", newHirePurchaseItems, csvWriter, titleLine, dataLine);
		writeNewCsvData("売掛金入金（都度）", newHirePurchaseEachItems, csvWriter, titleLine, dataLine);
		// 合計----------------------------------------
		writeTotalCsvData(newUnitPrice, newTotalAmount, csvWriter, titleLine, dataLine);
		// 担当者別----------------------------------------
		writeHaUserNewUnitPriceCsvData(haUserNewUnitPriceItems, csvWriter, titleLine, dataLine);
		// 集計----------------------------------------
		writeSummaryCsvData(totalNumberOfVisitsCnt, internetNewCnt, otherCnt, otherUnitPrice, totalAmount, totalSaleProceedsReceivable, csvWriter, titleLine, dataLine);
		// 紹介・看板・その他----------------------------------------
		writeNewCsvData2(newSales2Items, csvWriter, titleLine, dataLine);

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

	/**
	 * 新規レコード出力
	 * @param newSalesItems
	 * @param csvWriter
	 * @param titleLine
	 * @param dataLine
	 */
	private void writeNewCsvData(String tableName, List<RinxReportDto> newSalesItems, CSVWriter csvWriter, List<String> titleLine, List<String> dataLine) {
		titleLine.clear();
		titleLine.add(tableName);
		csvWriter.writeNext( (String[])titleLine.toArray( new String[0] ) );

		titleLine.clear();
		titleLine.add("No");
		titleLine.add("名前");
		titleLine.add("金額");
		titleLine.add("入金");
		titleLine.add("売掛金");
		titleLine.add("担当者");
		csvWriter.writeNext( (String[])titleLine.toArray( new String[0] ) );

		for (int i = 0; i < newSalesItems.size(); i++) {
			RinxReportDto rinxReportDto = newSalesItems.get(i);
			dataLine.clear();
			// No
			dataLine.add(rinxReportDto.getRowNo().toString());
			// 名前
			dataLine.add(rinxReportDto.getKyaName());
			// 金額
			dataLine.add(convertNumberFormat(rinxReportDto.getSaleProceeds(), UNIT_YEN));
			// 入金
			dataLine.add(convertNumberFormat(rinxReportDto.getPayment(), UNIT_YEN));
			// 売掛金
			dataLine.add(convertNumberFormat(rinxReportDto.getSaleProceedsReceivable(), UNIT_YEN));
			// 担当者
			dataLine.add(rinxReportDto.getHaUserName());
			csvWriter.writeNext( (String[])dataLine.toArray( new String[0] ) );
		}
	}

	/**
	 * 総額レコード出力
	 * @param newUnitPrice
	 * @param newTotalAmount
	 * @param csvWriter
	 * @param titleLine
	 * @param dataLine
	 */
	private void writeTotalCsvData(Integer newUnitPrice, Integer newTotalAmount, CSVWriter csvWriter,
			List<String> titleLine, List<String> dataLine) {
		csvWriter.writeNext( new String[0] );
		titleLine.clear();
		titleLine.add("新規単価");
		titleLine.add("新規総額");
		csvWriter.writeNext( (String[])titleLine.toArray( new String[0] ) );

		// データ部
		dataLine.clear();
		// 新規単価
		dataLine.add(convertNumberFormat(newUnitPrice, UNIT_YEN));
		// 新規総額
		dataLine.add(convertNumberFormat(newTotalAmount, UNIT_YEN));
		csvWriter.writeNext( (String[])dataLine.toArray( new String[0] ) );
	}

	/**
	 * 担当者別新規単価レコード出力
	 * @param haUserNewUnitPriceItems
	 * @param csvWriter
	 * @param titleLine
	 * @param dataLine
	 */
	private void writeHaUserNewUnitPriceCsvData(List<RinxReportDto> haUserNewUnitPriceItems, CSVWriter csvWriter,
			List<String> titleLine, List<String> dataLine) {
		csvWriter.writeNext( new String[0] );
		titleLine.clear();
		titleLine.add("担当者別新規単価");
		csvWriter.writeNext( (String[])titleLine.toArray( new String[0] ) );

		titleLine.clear();
		titleLine.add("担当者");
		titleLine.add("新規単価");
		csvWriter.writeNext( (String[])titleLine.toArray( new String[0] ) );

		// データ部
		for (int i = 0; i < haUserNewUnitPriceItems.size(); i++) {
			RinxReportDto rinxReportDto = haUserNewUnitPriceItems.get(i);

			dataLine.clear();
			// 担当者
			dataLine.add(rinxReportDto.getHaUserName());
			// 新規単価
			dataLine.add(convertNumberFormat(rinxReportDto.getHaUserNewUnitPrice(), UNIT_YEN));

			csvWriter.writeNext( (String[])dataLine.toArray( new String[0] ) );
		}
	}

	/**
	 * 集計レコード出力
	 * @param totalNumberOfVisitsCnt
	 * @param internetNewCnt
	 * @param otherCnt
	 * @param otherUnitPrice
	 * @param totalAmount
	 * @param totalSaleProceedsReceivable
	 * @param csvWriter
	 * @param titleLine
	 * @param dataLine
	 */
	private void writeSummaryCsvData(Integer totalNumberOfVisitsCnt, Integer internetNewCnt, Integer otherCnt,
			Integer otherUnitPrice, Integer totalAmount, Integer totalSaleProceedsReceivable, CSVWriter csvWriter,
			List<String> titleLine, List<String> dataLine) {
		csvWriter.writeNext( new String[0] );
		titleLine.clear();
		titleLine.add("総来店");
		titleLine.add("ネット新規");
		titleLine.add("その他");
		titleLine.add("その他単価");
		titleLine.add("総額");
		titleLine.add("売掛金");
		csvWriter.writeNext( (String[])titleLine.toArray( new String[0] ) );

		// データ部
		dataLine.clear();
		// 総来店
		dataLine.add(convertNumberFormat(totalNumberOfVisitsCnt, UNIT_PERSON));
		// ネット新規
		dataLine.add(convertNumberFormat(internetNewCnt, UNIT_PERSON));
		// その他
		dataLine.add(convertNumberFormat(otherCnt, UNIT_PERSON));
		// その他単価
		dataLine.add(convertNumberFormat(otherUnitPrice, UNIT_YEN));
		// 総額
		dataLine.add(convertNumberFormat(totalAmount, UNIT_YEN));
		// 売掛金
		dataLine.add(convertNumberFormat(totalSaleProceedsReceivable, UNIT_YEN));
		csvWriter.writeNext( (String[])dataLine.toArray( new String[0] ) );
	}


	/**
	 * 紹介・看板・その他レコード出力
	 * @param newSales2Items
	 * @param csvWriter
	 * @param titleLine
	 * @param dataLine
	 */
	private void writeNewCsvData2(List<RinxReportDto> newSales2Items, CSVWriter csvWriter, List<String> titleLine,
			List<String> dataLine) {
		csvWriter.writeNext( new String[0] );
		titleLine.clear();
		titleLine.add("紹介・看板・その他");
		csvWriter.writeNext( (String[])titleLine.toArray( new String[0] ) );

		titleLine.clear();
		titleLine.add("No");
		titleLine.add("名前");
		titleLine.add("金額");
		titleLine.add("入金");
		titleLine.add("売掛金");
		titleLine.add("担当者");
		csvWriter.writeNext( (String[])titleLine.toArray( new String[0] ) );

		for (int i = 0; i < newSales2Items.size(); i++) {
			RinxReportDto rinxReportDto = newSales2Items.get(i);
			dataLine.clear();
			// No
			dataLine.add(rinxReportDto.getRowNo().toString());
			// 名前
			dataLine.add(rinxReportDto.getKyaName());
			// 金額
			dataLine.add(convertNumberFormat(rinxReportDto.getSaleProceeds(), UNIT_YEN));
			// 入金
			dataLine.add(convertNumberFormat(rinxReportDto.getPayment(), UNIT_YEN));
			// 売掛金
			dataLine.add(convertNumberFormat(rinxReportDto.getSaleProceedsReceivable(), UNIT_YEN));
			// 担当者
			dataLine.add(rinxReportDto.getHaUserName());
			csvWriter.writeNext( (String[])dataLine.toArray( new String[0] ) );
		}
	}

	/**
	 * 数値編集とサフィックスの付加
	 * @param num
	 * @param suffix
	 * @return
	 */
	private String convertNumberFormat(Integer num, String suffix) {
		Long formatNum = 0L;
		if (null != num) {
			formatNum = num.longValue();
		}
		return convNumberFormat(formatNum) + suffix;
	}

}
