package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.RinxReportDto;
import jp.co.groony.hm.dto.SalesCreditDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;
import au.com.bytecode.opencsv.CSVWriter;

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

/**
 * 【RINX様向け専用帳票】集計表出力画面用ロジッククラス
 * @author t.kitagawa
 */
public class Hmma021MBLogic extends Hmma021MLogic {

	/**
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> createSummaryPatternList(Integer companyCd) {
		List<FormListDto> result = new ArrayList<FormListDto>();

		// 返品・クーリングオフ
		result.add(new FormListDto("返品・クーリングオフ", "1,0"));

		// 項目区分
		List<HanyouMastDto> koumokuKbnList = this.rinxReportDao.selectKoumokuKbnForSummaryReport();
		for (HanyouMastDto koumokuKbn : koumokuKbnList) result.add(new FormListDto(koumokuKbn.getItemName(), "2," + koumokuKbn.getItemCd()));

		// 売掛金
		result.add(new FormListDto("売掛金", "3,0"));

		// 入金区分
		List<SalesCreditDto> cardTypeList = this.rinxReportDao.selectCardTypeForSummaryReport(companyCd);
		for (SalesCreditDto cardType : cardTypeList) result.add(new FormListDto(cardType.getCardName(), "4,C" + cardType.getCardTypeCd()));

		// 現金
		result.add(new FormListDto("現金", "4,A0"));

		// 商品券
		result.add(new FormListDto("商品券", "4,B0"));

		return result;
	}

	/**
	 * 返品・チケット解約を抽出
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始
	 * @param endDate 集計期間終了
	 * @return
	 */
	public List<RinxReportDto> selectReturnCancelSummary(Integer companyCd, Integer officeCd, String startDate, String endDate) {
		return returnList(this.rinxReportDao.selectReturnCancelSummaryForSummaryReport(companyCd, officeCd, startDate, endDate));
	}

	/**
	 * 項目区分単位で抽出
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始
	 * @param endDate 集計期間終了
	 * @return
	 */
	public List<RinxReportDto> selectKoumokuKbnSummary(Integer companyCd, Integer officeCd, String startDate, String endDate, String koumokuKbn) {
		return this.rinxReportDao.selectKoumokuKbnSummaryForSummaryReport(companyCd, officeCd, startDate, endDate, koumokuKbn);
	}

	/**
	 * 売掛金を抽出
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始
	 * @param endDate 集計期間終了
	 * @return
	 */
	public List<RinxReportDto> selectReceivableSummary(Integer companyCd, Integer officeCd, String startDate, String endDate) {
		return this.rinxReportDao.selectReceivableSummaryForSummaryReport(companyCd, officeCd, startDate, endDate);
	}

	/**
	 * 売掛金を金種ごとに集計して抽出
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始
	 * @param endDate 集計期間終了
	 * @return
	 */
	public List<RinxReportDto> selectReceivableTypeSummary(Integer companyCd, Integer officeCd, String startDate, String endDate) {
		return this.rinxReportDao.selectReceivableTypeSummaryForSummaryReport(companyCd, officeCd, startDate, endDate);
	}

	/**
	 * 入金区分単位で抽出
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始
	 * @param endDate 集計期間終了
	 * @return
	 */
	public List<RinxReportDto> selectPaymentKbnSummary(Integer companyCd, Integer officeCd, String startDate, String endDate, String paymentKbn) {
		return this.rinxReportDao.selectPaymentKbnSummaryForSummaryReport(companyCd, officeCd, startDate, endDate, paymentKbn);
	}

	/**
	 * エクスポートするCSVデータ作成
	 * @param page 日報画面の表示内容
	 * @throws IOException
	 */
	public void createExportFile(Hmma021MBPage page) throws IOException {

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
		reportTitle.add("集計表（" + page.tableTitle + "）");
		csvWriter.writeNext((String[]) reportTitle.toArray(new String[0]));
		csvWriter.writeNext(new String[]{""}); // 空行を追加

		String summaryPatternCd = page.summaryPattern.substring(0, 1);

		if ("1".equals(summaryPatternCd)) {
			// 返品・クーリングオフの場合
			List<String> summaryHeader = new ArrayList<String>();
			summaryHeader.add("No");
			summaryHeader.add("お客様名");
			summaryHeader.add("契約日");
			summaryHeader.add("入金区分");
			summaryHeader.add("契約内容");
			summaryHeader.add("返金額");
			csvWriter.writeNext((String[]) summaryHeader.toArray(new String[0]));

			for (RinxReportDto dto : page.summaryItems) {
				List<String> dataColumns = new ArrayList<String>();
				// No
				dataColumns.add(String.valueOf(dto.getRowNo()));
				// お客様名
				dataColumns.add(dto.getKyaName());
				// 契約日
				dataColumns.add(GrDate.dateToStr(dto.getContractDate(), "yyyy/MM/dd"));
				// 入金区分
				dataColumns.add(dto.getPaymentKbnName());
				// 契約内容
				dataColumns.add(dto.getGoodsName());
				// 返金額
				dataColumns.add(String.valueOf(dto.getSaleProceeds()));

				// CSV出力
				csvWriter.writeNext((String[]) dataColumns.toArray(new String[0]));
			}
		} else if ("2".equals(summaryPatternCd)) {
			// 項目区分による集計の場合
			List<String> summaryHeader = new ArrayList<String>();
			summaryHeader.add("月/日");
			summaryHeader.add("No");
			summaryHeader.add("お客様名");
			summaryHeader.add("金額");
			csvWriter.writeNext((String[]) summaryHeader.toArray(new String[0]));

			for (RinxReportDto dto : page.summaryItems) {
				List<String> dataColumns = new ArrayList<String>();
				// 月/日
				dataColumns.add(GrDate.dateToStr(dto.getOpenDate(), "MM/dd"));
				// No
				dataColumns.add(String.valueOf(dto.getRowNo()));
				// お客様名
				dataColumns.add(dto.getKyaName());
				// 金額
				dataColumns.add(String.valueOf(dto.getSaleProceeds()));

				// CSV出力
				csvWriter.writeNext((String[]) dataColumns.toArray(new String[0]));
			}
			// 合計出力
			csvWriter.writeNext(new String[]{"月計", String.valueOf(page.totalSales)});
		} else if ("3".equals(summaryPatternCd)) {
			// 売掛金の場合
			List<String> summaryHeader = new ArrayList<String>();
			summaryHeader.add("月/日");
			summaryHeader.add("No");
			summaryHeader.add("お客様名");
			summaryHeader.add("売上");
			summaryHeader.add("入金・クーリングオフ");
			csvWriter.writeNext((String[]) summaryHeader.toArray(new String[0]));

			for (RinxReportDto dto : page.summaryItems) {
				List<String> dataColumns = new ArrayList<String>();
				// 月/日
				dataColumns.add(GrDate.dateToStr(dto.getOpenDate(), "MM/dd"));
				// No
				dataColumns.add(String.valueOf(dto.getRowNo()));
				// お客様名
				dataColumns.add(dto.getKyaName());
				// 売上
				dataColumns.add(String.valueOf(dto.getSaleProceeds()));
				// 入金・クーリングオフ
				dataColumns.add(String.valueOf(dto.getPayment()));

				// CSV出力
				csvWriter.writeNext((String[]) dataColumns.toArray(new String[0]));
			}
			// 合計出力
			csvWriter.writeNext(new String[]{"残高", String.valueOf(page.totalSales)});

			csvWriter.writeNext(new String[]{""}); // 空行を追加
			List<String> subSummaryHeader = new ArrayList<String>();
			subSummaryHeader.add("入金区分");
			subSummaryHeader.add("合計金額");
			csvWriter.writeNext((String[]) subSummaryHeader.toArray(new String[0]));

			for (RinxReportDto dto : page.subSummaryItems) {
				List<String> dataColumns = new ArrayList<String>();
				// 入金区分
				dataColumns.add(dto.getPaymentKbnName());
				// 売上
				dataColumns.add(String.valueOf(dto.getTotalSaleProceeds()));

				// CSV出力
				csvWriter.writeNext((String[]) dataColumns.toArray(new String[0]));
			}
		} else if ("4".equals(summaryPatternCd)) {
			// 入金区分による集計の場合
			List<String> summaryHeader = new ArrayList<String>();
			summaryHeader.add("月/日");
			summaryHeader.add("No");
			summaryHeader.add("お客様名");
			summaryHeader.add("金額");
			csvWriter.writeNext((String[]) summaryHeader.toArray(new String[0]));

			for (RinxReportDto dto : page.summaryItems) {
				List<String> dataColumns = new ArrayList<String>();
				// 月/日
				dataColumns.add(GrDate.dateToStr(dto.getOpenDate(), "MM/dd"));
				// No
				dataColumns.add(String.valueOf(dto.getRowNo()));
				// お客様名
				dataColumns.add(dto.getKyaName());
				// 金額
				dataColumns.add(String.valueOf(dto.getSaleProceeds()));

				// CSV出力
				csvWriter.writeNext((String[]) dataColumns.toArray(new String[0]));
			}
			// 合計出力
			csvWriter.writeNext(new String[]{"月計", String.valueOf(page.totalSales)});
		}

		if( null != csvWriter ) csvWriter.close();	//エクスポートCSVファイルのクローズ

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
	 * @param 店舗ごと営業日報データ
	 *
	 * @return テンプフォルダパス(絶対パス)
	 * @throws IOException
	 */
	public String createPdf(String title, String tmpFolder, String tenpoName, String outputDate, String userName, String reportDate, Hmma021MBPage page, boolean ecSiteAble) throws Exception {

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
		PdfPCell htCell1 = new PdfPCell(new Phrase(GrStr.trim(title) + "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n", font_title));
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

		doc.add(titleTable);

		String summaryPatternCd = page.summaryPattern.substring(0, 1);
		List<PdfPTable> tableList = new ArrayList<PdfPTable>();

		if ("1".equals(summaryPatternCd)) {
			// 返品・クーリングオフの場合
			int table1Widths[] = { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }; // 等間隔に33列
			PdfPTable table1 = new PdfPTable(table1Widths.length);
			table1.setWidths(table1Widths);

			// 表題
			PdfPCell table1Title = new PdfPCell(new Phrase(page.tableTitle, font_gm));
			table1Title.setColspan(table1Widths.length);
			table1Title.setBorderWidth(0f);
			table1.addCell(table1Title);

			// ヘッダ
			PdfPCell hCell1 = createTitleCell("No.");
			hCell1.setColspan(2);
			table1.addCell(hCell1);
			PdfPCell hCell2 = createTitleCell("お客様名");
			hCell2.setColspan(7);
			table1.addCell(hCell2);
			PdfPCell hCell3 = createTitleCell("契約日");
			hCell3.setColspan(3);
			table1.addCell(hCell3);
			PdfPCell hCell4 = createTitleCell("入金区分");
			hCell4.setColspan(6);
			table1.addCell(hCell4);
			PdfPCell hCell5 = createTitleCell("契約内容");
			hCell5.setColspan(10);
			table1.addCell(hCell5);
			PdfPCell hCell6 = createTitleCell("返金額");
			hCell6.setColspan(5);
			table1.addCell(hCell6);

			// 明細
			for (RinxReportDto dto : page.summaryItems) {
				// No.
				PdfPCell rCell1 = createDataNumberCell(dto.getRowNo());
				rCell1.setColspan(hCell1.getColspan());
				table1.addCell(rCell1);
				// お客様名
				PdfPCell rCell2 = createDataCell(dto.getKyaName());
				rCell2.setColspan(hCell2.getColspan());
				table1.addCell(rCell2);
				// 契約日
				PdfPCell rCell3 = createDataCell(GrDate.dateToStr(dto.getContractDate(), "yyyy/MM/dd"));
				rCell3.setColspan(hCell3.getColspan());
				table1.addCell(rCell3);
				// 入金区分
				PdfPCell rCell4 = createDataCell(dto.getPaymentKbnName());
				rCell4.setColspan(hCell4.getColspan());
				table1.addCell(rCell4);
				// 契約内容
				PdfPCell rCell5 = createDataCell(dto.getGoodsName());
				rCell5.setColspan(hCell5.getColspan());
				table1.addCell(rCell5);
				// 返金額
				PdfPCell rCell6 = createDataAmountCell(dto.getSaleProceeds());
				rCell6.setColspan(hCell6.getColspan());
				table1.addCell(rCell6);
			}

			table1.setTotalWidth(table1Widths.length * 15f);
			table1.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
			table1.setLockedWidth(true);
			table1.setSpacingAfter(TABLE_SPACING_AFTER);
			tableList.add(table1);

		} else if ("2".equals(summaryPatternCd)) {
			// 項目区分による集計の場合
			int table1Widths[] = { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }; // 等間隔に16列
			PdfPTable table1 = new PdfPTable(table1Widths.length);
			table1.setWidths(table1Widths);

			// 表題
			PdfPCell table1Title = new PdfPCell(new Phrase(page.tableTitle, font_gm));
			table1Title.setColspan(table1Widths.length);
			table1Title.setBorderWidth(0f);
			table1.addCell(table1Title);

			// ヘッダ
			PdfPCell hCell1 = createTitleCell("月/日");
			hCell1.setColspan(2);
			table1.addCell(hCell1);
			PdfPCell hCell2 = createTitleCell("No.");
			hCell2.setColspan(2);
			table1.addCell(hCell2);
			PdfPCell hCell3 = createTitleCell("お客様名");
			hCell3.setColspan(7);
			table1.addCell(hCell3);
			PdfPCell hCell4 = createTitleCell("金額");
			hCell4.setColspan(5);
			table1.addCell(hCell4);

			// 明細
			for (RinxReportDto dto : page.summaryItems) {
				// 月/日
				PdfPCell rCell1 = createDataCell(GrDate.dateToStr(dto.getOpenDate(), "MM/dd"));
				rCell1.setColspan(hCell1.getColspan());
				table1.addCell(rCell1);
				// No.
				PdfPCell rCell2 = createDataNumberCell(dto.getRowNo());
				rCell2.setColspan(hCell2.getColspan());
				table1.addCell(rCell2);
				// お客様名
				PdfPCell rCell3 = createDataCell(dto.getKyaName());
				rCell3.setColspan(hCell3.getColspan());
				table1.addCell(rCell3);
				// 金額
				PdfPCell rCell4 = createDataAmountCell(dto.getSaleProceeds());
				rCell4.setColspan(hCell4.getColspan());
				table1.addCell(rCell4);
			}

			// フッタ（合計）
			PdfPCell fCell1 = createTitleCell("月計");
			fCell1.setColspan(table1Widths.length - hCell4.getColspan());
			table1.addCell(fCell1);
			PdfPCell fCell2 = createDataAmountCell(page.totalSales);
			fCell2.setColspan(hCell4.getColspan());
			table1.addCell(fCell2);

			table1.setTotalWidth(table1Widths.length * 15f);
			table1.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
			table1.setLockedWidth(true);
			table1.setSpacingAfter(TABLE_SPACING_AFTER);
			tableList.add(table1);

		} else if ("3".equals(summaryPatternCd)) {
			// 売掛金の場合
			// メイン表
			int table1Widths[] = { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }; // 等間隔に25列
			PdfPTable table1 = new PdfPTable(table1Widths.length);
			table1.setWidths(table1Widths);

			// 表題
			PdfPCell table1Title = new PdfPCell(new Phrase(page.tableTitle, font_gm));
			table1Title.setColspan(table1Widths.length);
			table1Title.setBorderWidth(0f);
			table1.addCell(table1Title);

			// ヘッダ
			PdfPCell hCell11 = createTitleCell("月/日");
			hCell11.setColspan(2);
			table1.addCell(hCell11);
			PdfPCell hCell12 = createTitleCell("No.");
			hCell12.setColspan(2);
			table1.addCell(hCell12);
			PdfPCell hCell13 = createTitleCell("お客様名");
			hCell13.setColspan(7);
			table1.addCell(hCell13);
			PdfPCell hCell14 = createTitleCell("売上");
			hCell14.setColspan(7);
			table1.addCell(hCell14);
			PdfPCell hCell15 = createTitleCell("入金・クーリングオフ");
			hCell15.setColspan(7);
			table1.addCell(hCell15);

			// 明細
			for (RinxReportDto dto : page.summaryItems) {
				// 月/日
				PdfPCell rCell1 = createDataCell(GrDate.dateToStr(dto.getOpenDate(), "MM/dd"));
				rCell1.setColspan(hCell11.getColspan());
				table1.addCell(rCell1);
				// No.
				PdfPCell rCell2 = createDataNumberCell(dto.getRowNo());
				rCell2.setColspan(hCell12.getColspan());
				table1.addCell(rCell2);
				// お客様名
				PdfPCell rCell3 = createDataCell(dto.getKyaName());
				rCell3.setColspan(hCell13.getColspan());
				table1.addCell(rCell3);
				// 売上
				PdfPCell rCell4 = createDataAmountCell(dto.getSaleProceeds());
				rCell4.setColspan(hCell14.getColspan());
				table1.addCell(rCell4);
				// 入金・クーリングオフ
				PdfPCell rCell5 = createDataAmountCell(dto.getPayment());
				rCell5.setColspan(hCell15.getColspan());
				table1.addCell(rCell5);
			}

			// フッタ（合計）
			PdfPCell fCell11 = createTitleCell("残高");
			fCell11.setColspan(table1Widths.length - hCell15.getColspan());
			table1.addCell(fCell11);
			PdfPCell fCell12 = createDataAmountCell(page.totalSales);
			fCell12.setColspan(hCell15.getColspan());
			table1.addCell(fCell12);

			table1.setTotalWidth(table1Widths.length * 15f);
			table1.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
			table1.setLockedWidth(true);
			table1.setSpacingAfter(TABLE_SPACING_AFTER);
			tableList.add(table1);

			// サブ表
			int table2Widths[] = { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }; // 等間隔に11列
			PdfPTable table2 = new PdfPTable(table2Widths.length);
			table2.setWidths(table2Widths);

			// 表題
			PdfPCell table2Title = new PdfPCell(new Phrase("入金区分別合計", font_gm));
			table2Title.setColspan(table2Widths.length);
			table2Title.setBorderWidth(0f);
			table2.addCell(table2Title);

			// ヘッダ
			PdfPCell hCell21 = createTitleCell("入金区分");
			hCell21.setColspan(6);
			table2.addCell(hCell21);
			PdfPCell hCell22 = createTitleCell("合計金額");
			hCell22.setColspan(5);
			table2.addCell(hCell22);

			// 明細
			for (RinxReportDto dto : page.subSummaryItems) {
				// 入金区分
				PdfPCell rCell1 = createDataCell(dto.getPaymentKbnName());
				rCell1.setColspan(hCell21.getColspan());
				table2.addCell(rCell1);
				// 合計金額
				PdfPCell rCell2 = createDataAmountCell(dto.getTotalSaleProceeds());
				rCell2.setColspan(hCell22.getColspan());
				table2.addCell(rCell2);
			}

			table2.setTotalWidth(table2Widths.length * 15f);
			table2.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
			table2.setLockedWidth(true);
			table2.setSpacingAfter(TABLE_SPACING_AFTER);
			tableList.add(table2);

		} else if ("4".equals(summaryPatternCd)) {
			// 入金区分による集計の場合
			int table1Widths[] = { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }; // 等間隔に16列
			PdfPTable table1 = new PdfPTable(table1Widths.length);
			table1.setWidths(table1Widths);

			// 表題
			PdfPCell table1Title = new PdfPCell(new Phrase(page.tableTitle, font_gm));
			table1Title.setColspan(table1Widths.length);
			table1Title.setBorderWidth(0f);
			table1.addCell(table1Title);

			// ヘッダ
			PdfPCell hCell1 = createTitleCell("月/日");
			hCell1.setColspan(2);
			table1.addCell(hCell1);
			PdfPCell hCell2 = createTitleCell("No.");
			hCell2.setColspan(2);
			table1.addCell(hCell2);
			PdfPCell hCell3 = createTitleCell("お客様名");
			hCell3.setColspan(7);
			table1.addCell(hCell3);
			PdfPCell hCell4 = createTitleCell("金額");
			hCell4.setColspan(5);
			table1.addCell(hCell4);

			// 明細
			for (RinxReportDto dto : page.summaryItems) {
				// 月/日
				PdfPCell rCell1 = createDataCell(GrDate.dateToStr(dto.getOpenDate(), "MM/dd"));
				rCell1.setColspan(hCell1.getColspan());
				table1.addCell(rCell1);
				// No.
				PdfPCell rCell2 = createDataNumberCell(dto.getRowNo());
				rCell2.setColspan(hCell2.getColspan());
				table1.addCell(rCell2);
				// お客様名
				PdfPCell rCell3 = createDataCell(dto.getKyaName());
				rCell3.setColspan(hCell3.getColspan());
				table1.addCell(rCell3);
				// 金額
				PdfPCell rCell4 = createDataAmountCell(dto.getSaleProceeds());
				rCell4.setColspan(hCell4.getColspan());
				table1.addCell(rCell4);
			}

			// フッタ（合計）
			PdfPCell fCell1 = createTitleCell("月計");
			fCell1.setColspan(table1Widths.length - hCell4.getColspan());
			table1.addCell(fCell1);
			PdfPCell fCell2 = createDataAmountCell(page.totalSales);
			fCell2.setColspan(hCell4.getColspan());
			table1.addCell(fCell2);

			table1.setTotalWidth(table1Widths.length * 15f);
			table1.setHorizontalAlignment(PdfPTable.ALIGN_LEFT);
			table1.setLockedWidth(true);
			table1.setSpacingAfter(TABLE_SPACING_AFTER);
			tableList.add(table1);

		}

		// -----------------------------------------------------------------

		ColumnText columnText = new ColumnText(pdfwriter.getDirectContent());
		// Column definition
		float[][] x = { { doc.left(), doc.left() + TABLE_COLUMN_WIDTH },
				{ doc.right() - TABLE_COLUMN_WIDTH, doc.right() } };

		for (PdfPTable table : tableList) columnText.addElement(table);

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
