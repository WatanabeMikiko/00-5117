package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.RinxReportDto;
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
 * 【RINX様向け専用帳票】追加表画面用ロジッククラス
 * @author t.kitagawa
 */
public class Hmma021M8Logic extends Hmma021MLogic {

	/**
	 * 追加分売上（月単位）取得(データが存在しない場合はnullを返す)
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 開始日付
	 * @param 終了日付
	 * @return
	 */
	public List<RinxReportDto> getMonthlyAddProceeds(Integer companyCd, Integer officeCd, String stdate, String eddate, String[] koumokuKbnArray) {

		return rinxReportDao.selectForAddReport(companyCd, officeCd, stdate, eddate, koumokuKbnArray);
	}

	/**
	 * 追加入金取得(データが存在しない場合はnullを返す)
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 開始日付
	 * @param 終了日付
	 */
	public List<RinxReportDto> getAddPayment(Integer companyCd, Integer officeCd, String stdate, String eddate, String[] koumokuKbnArray) {

		return rinxReportDao.selectForAddPaymentReport(companyCd, officeCd, stdate, eddate, koumokuKbnArray);
	}

	/**
	 * 担当者別追加表取得(データが存在しない場合はnullを返す)
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 開始日付
	 * @param 終了日付
	 */
	public List<RinxReportDto> getAddStaff(Integer companyCd, Integer officeCd, String stdate, String eddate,boolean dateSelectedFlag) {

		if(dateSelectedFlag){
			return rinxReportDao.selectForAddStaff2(companyCd, officeCd, stdate, eddate, new String[]{"20", "21", "22", "23"});
		}
		return rinxReportDao.selectForAddStaff(companyCd, officeCd, stdate, eddate, new String[]{"20", "21", "22", "23"});
	}

	/**
	 * 担当者別追加表追加件数取得(データが存在しない場合はnullを返す)
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 開始日付
	 * @param 終了日付
	 */
	public List<RinxReportDto> getAddStaffAddCount(Integer companyCd, Integer officeCd, String stdate, String eddate) {

		return rinxReportDao.selectForAddCount(companyCd, officeCd, stdate, eddate, new String[]{"20", "21", "22", "23"});
	}

	/**
	 * 担当者別追加表合計取得(データが存在しない場合はnullを返す)
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 開始日付
	 * @param 終了日付
	 */
	public RinxReportDto getAddStaffTotal(Integer companyCd, Integer officeCd, String stdate, String eddate, boolean dateSelectedFlag) {
		if(dateSelectedFlag){
			return rinxReportDao.selectForAddStaffTotal2(companyCd, officeCd, stdate, eddate, new String[]{"20", "21", "22", "23"});
		}

		return rinxReportDao.selectForAddStaffTotal(companyCd, officeCd, stdate, eddate, new String[]{"20", "21", "22", "23"});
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
	public String createPdf(String title, String tmpFolder, String tenpoName, String outputDate, String userName,
			String reportDate, Hmma021M8Page page, boolean ecSiteAble) throws Exception {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator
				+ HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		// ディレクトリの作成
		GrFile.makeDirectory(dir);

		Document doc = new Document(PageSize.A4, DOC_MARGIN_LEFT, DOC_MARGIN_RIGHT, DOC_MARGIN_TOP + 1,
				DOC_MARGIN_BOTTOM);

		PdfWriter pdfwriter = PdfWriter.getInstance(doc,
				new FileOutputStream(dir + File.separator + "sales_total.pdf"));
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
		BaseColor titleColor = new BaseColor(0x9b, 0x9b, 0x9b);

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

		// ------------------------------------------------------------------------------------
		// 追加
		PdfPTable tableLeft = new PdfPTable(6);
		int tableLeft_width[] = { 1, 2, 2, 2, 2, 2 };
		tableLeft.setWidths(tableLeft_width);

		PdfPCell topTitle = new PdfPCell(new Phrase("追加", font_gm));
		topTitle.setColspan(6);
		topTitle.setBackgroundColor(titleColor);
		tableLeft.addCell(topTitle);

		PdfPCell hCell1 = createTitleCell("No.");
		tableLeft.addCell(hCell1);
		PdfPCell hCell2 = createTitleCell("名前");
		tableLeft.addCell(hCell2);
		PdfPCell hCell3 = createTitleCell("金額");
		tableLeft.addCell(hCell3);
		PdfPCell hCell4 = createTitleCell("入金");
		tableLeft.addCell(hCell4);
		PdfPCell hCell5 = createTitleCell("売掛金");
		tableLeft.addCell(hCell5);
		PdfPCell hCell6 = createTitleCell("担当者");
		tableLeft.addCell(hCell6);

		for (RinxReportDto addDto : page.addItems) {
			PdfPCell dR1C1 = createDataNumberCell(addDto.getRowNo());
			tableLeft.addCell(dR1C1);
			PdfPCell dR1C2 = createDataCell(addDto.getKyaName());
			tableLeft.addCell(dR1C2);
			PdfPCell dR1C3 = createDataAmountCell(addDto.getSaleProceeds());
			tableLeft.addCell(dR1C3);
			PdfPCell dR1C4 = createDataAmountCell(addDto.getPayment());
			tableLeft.addCell(dR1C4);
			PdfPCell dR1C5 = createDataAmountCell(addDto.getSaleProceedsReceivable());
			tableLeft.addCell(dR1C5);
			PdfPCell dR1C6 = createDataCell(addDto.getHaUserName());
			tableLeft.addCell(dR1C6);
		}

		PdfPCell topTitle2 = new PdfPCell(new Phrase("都度", font_gm));
		topTitle2.setColspan(6);
		topTitle2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		topTitle2.setBackgroundColor(titleColor);
		tableLeft.addCell(topTitle2);
		for (RinxReportDto addDto : page.addEachItems) {
			PdfPCell dR1C1 = createDataNumberCell(addDto.getRowNo());
			tableLeft.addCell(dR1C1);
			PdfPCell dR1C2 = createDataCell(addDto.getKyaName());
			tableLeft.addCell(dR1C2);
			PdfPCell dR1C3 = createDataAmountCell(addDto.getSaleProceeds());
			tableLeft.addCell(dR1C3);
			PdfPCell dR1C4 = createDataAmountCell(addDto.getPayment());
			tableLeft.addCell(dR1C4);
			PdfPCell dR1C5 = createDataAmountCell(addDto.getSaleProceedsReceivable());
			tableLeft.addCell(dR1C5);
			PdfPCell dR1C6 = createDataCell(addDto.getHaUserName());
			tableLeft.addCell(dR1C6);
		}

		PdfPCell topTitle3 = new PdfPCell(new Phrase("翌月以降ＣＡ戻り", font_gm));
		topTitle3.setColspan(6);
		topTitle3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		topTitle3.setBackgroundColor(titleColor);
		tableLeft.addCell(topTitle3);
		for (RinxReportDto addDto : page.addReturnedItems) {
			PdfPCell dR1C1 = createDataNumberCell(addDto.getRowNo());
			tableLeft.addCell(dR1C1);
			PdfPCell dR1C2 = createDataCell(addDto.getKyaName());
			tableLeft.addCell(dR1C2);
			PdfPCell dR1C3 = createDataAmountCell(addDto.getSaleProceeds());
			tableLeft.addCell(dR1C3);
			PdfPCell dR1C4 = createDataAmountCell(addDto.getPayment());
			tableLeft.addCell(dR1C4);
			PdfPCell dR1C5 = createDataAmountCell(addDto.getSaleProceedsReceivable());
			tableLeft.addCell(dR1C5);
			PdfPCell dR1C6 = createDataCell(addDto.getHaUserName());
			tableLeft.addCell(dR1C6);
		}

		tableLeft.setTotalWidth(REPORT_TABLE_WIDTH);
		tableLeft.setLockedWidth(true);
		tableLeft.setSpacingAfter(TABLE_SPACING_AFTER);

		// 追加お役立ち・都度・翌月以降ＣＡ戻り
		PdfPTable summaryTbl = new PdfPTable(3);
		int summaryTbl_width[] = { 1, 1, 1 };
		summaryTbl.setWidths(summaryTbl_width);

		PdfPCell sTitle1 = createTitleCell("追加お役立ち");
		summaryTbl.addCell(sTitle1);
		PdfPCell sTitle2 = createTitleCell("都度");
		summaryTbl.addCell(sTitle2);
		PdfPCell sTitle3 = createTitleCell("翌月以降ＣＡ戻り");
		summaryTbl.addCell(sTitle3);

		PdfPCell sData1 = createDataAmountCell(page.totalAddUsefulAmount);
		summaryTbl.addCell(sData1);
		PdfPCell sData2 = createDataAmountCell(page.totalAddEachAmount);
		summaryTbl.addCell(sData2);
		PdfPCell sData3 = createDataAmountCell(page.totalAddReturnedAmount);
		summaryTbl.addCell(sData3);

		summaryTbl.setTotalWidth(240f);
		summaryTbl.setLockedWidth(true);
		summaryTbl.setSpacingAfter(TABLE_SPACING_AFTER);
		summaryTbl.setHorizontalAlignment(Element.ALIGN_LEFT);

		// 担当者
		PdfPTable staffTbl = new PdfPTable(5);
		int staffTbl_width[] = { 1, 1, 1, 1, 1 };
		staffTbl.setWidths(staffTbl_width);

		PdfPCell rTitle = new PdfPCell(new Phrase("担当者", font_gm));
		rTitle.setColspan(5);
		rTitle.setBackgroundColor(titleColor);
		staffTbl.addCell(rTitle);

		hCell1 = createTitleCell("担当者名");
		staffTbl.addCell(hCell1);
		hCell2 = createTitleCell("追加お役立ち");
		staffTbl.addCell(hCell2);
		hCell3 = createTitleCell("追加件数");
		staffTbl.addCell(hCell3);
		hCell4 = createTitleCell("目標");
		staffTbl.addCell(hCell4);
		hCell5 = createTitleCell("目標まで");
		staffTbl.addCell(hCell5);

		List<RinxReportDto> staffList = page.staffItems;

		for (RinxReportDto staffDto : staffList) {
			PdfPCell dR1C1 = createDataCell(staffDto.getHaUserName());
			staffTbl.addCell(dR1C1);
			PdfPCell dR1C2 = createDataAmountCell(staffDto.getAddAmount());
			staffTbl.addCell(dR1C2);
			PdfPCell dR1C3 = createDataCountCell(staffDto.getAddCount());
			staffTbl.addCell(dR1C3);
			PdfPCell dR1C4 = createDataAmountCell(staffDto.getObjectivesProceeds());
			staffTbl.addCell(dR1C4);
			PdfPCell dR1C5 = createDataAmountCell(staffDto.getUntilObjectivesProceeds());
			staffTbl.addCell(dR1C5);
		}
		//担当別合計値
		if (!(staffList == null || staffList.size() == 0)) {
			PdfPCell dR1C1 = createDataCell("合計");
			staffTbl.addCell(dR1C1);
			PdfPCell dR1C2 = createDataAmountCell(page.addAmountTotal);
			staffTbl.addCell(dR1C2);
			PdfPCell dR1C3 = createDataCountCell(page.addCountTotal);
			staffTbl.addCell(dR1C3);
			PdfPCell dR1C4 = createDataAmountCell(page.objectivesProceedsTotal);
			staffTbl.addCell(dR1C4);
			PdfPCell dR1C5 = createDataAmountCell(page.untilObjectivesProceedsTotal);
			staffTbl.addCell(dR1C5);
		}
		staffTbl.setTotalWidth(REPORT_TABLE_WIDTH);
		staffTbl.setLockedWidth(true);
		staffTbl.setSpacingAfter(TABLE_SPACING_AFTER);

		// 追加入金
		PdfPTable addPaymentTbl = new PdfPTable(4);
		int addPaymentTbl_width[] = { 1, 2, 2, 2 };
		addPaymentTbl.setWidths(addPaymentTbl_width);

		PdfPCell pTitle = new PdfPCell(new Phrase("追加入金", font_gm));
		pTitle.setColspan(4);
		pTitle.setBackgroundColor(titleColor);
		addPaymentTbl.addCell(pTitle);

		hCell1 = createTitleCell("No.");
		addPaymentTbl.addCell(hCell1);
		hCell2 = createTitleCell("名前");
		addPaymentTbl.addCell(hCell2);
		hCell3 = createTitleCell("売掛入金");
		addPaymentTbl.addCell(hCell3);
		hCell4 = createTitleCell("担当者");
		addPaymentTbl.addCell(hCell4);

		for (RinxReportDto addPaymentDto : page.addPaymentItems) {
			PdfPCell dR1C1 = createDataNumberCell(addPaymentDto.getRowNo());
			addPaymentTbl.addCell(dR1C1);
			PdfPCell dR1C2 = createDataCell(addPaymentDto.getKyaName());
			addPaymentTbl.addCell(dR1C2);
			PdfPCell dR1C3 = createDataAmountCell(addPaymentDto.getReceivablePayment());
			addPaymentTbl.addCell(dR1C3);
			PdfPCell dR1C4 = createDataCell(addPaymentDto.getHaUserName());
			addPaymentTbl.addCell(dR1C4);
		}

		PdfPCell pTitle2 = new PdfPCell(new Phrase("都度", font_gm));
		pTitle2.setColspan(4);
		pTitle2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		pTitle2.setBackgroundColor(titleColor);
		addPaymentTbl.addCell(pTitle2);
		for (RinxReportDto addPaymentDto : page.addEachPaymentItems) {
			PdfPCell dR1C1 = createDataNumberCell(addPaymentDto.getRowNo());
			addPaymentTbl.addCell(dR1C1);
			PdfPCell dR1C2 = createDataCell(addPaymentDto.getKyaName());
			addPaymentTbl.addCell(dR1C2);
			PdfPCell dR1C3 = createDataAmountCell(addPaymentDto.getReceivablePayment());
			addPaymentTbl.addCell(dR1C3);
			PdfPCell dR1C4 = createDataCell(addPaymentDto.getHaUserName());
			addPaymentTbl.addCell(dR1C4);
		}

		PdfPCell pTitle3 = new PdfPCell(new Phrase("翌月以降ＣＡ戻り", font_gm));
		pTitle3.setColspan(4);
		pTitle3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		pTitle3.setBackgroundColor(titleColor);
		addPaymentTbl.addCell(pTitle3);
		for (RinxReportDto addPaymentDto : page.addReturnedPaymentItems) {
			PdfPCell dR1C1 = createDataNumberCell(addPaymentDto.getRowNo());
			addPaymentTbl.addCell(dR1C1);
			PdfPCell dR1C2 = createDataCell(addPaymentDto.getKyaName());
			addPaymentTbl.addCell(dR1C2);
			PdfPCell dR1C3 = createDataAmountCell(addPaymentDto.getReceivablePayment());
			addPaymentTbl.addCell(dR1C3);
			PdfPCell dR1C4 = createDataCell(addPaymentDto.getHaUserName());
			addPaymentTbl.addCell(dR1C4);
		}

		addPaymentTbl.setTotalWidth(REPORT_TABLE_WIDTH);
		addPaymentTbl.setLockedWidth(true);
		addPaymentTbl.setSpacingAfter(TABLE_SPACING_AFTER);

		// -----------------------------------------------------------------

		ColumnText columnText = new ColumnText(pdfwriter.getDirectContent());
		// Column definition
		float[][] x = { { doc.left(), doc.left() + TABLE_COLUMN_WIDTH },
				{ doc.right() - TABLE_COLUMN_WIDTH, doc.right() } };

		columnText.addElement(tableLeft); // 追加
		columnText.addElement(summaryTbl); // 追加お役立ち・都度・翌月以降ＣＡ戻り
		columnText.addElement(staffTbl); // 担当者
		columnText.addElement(addPaymentTbl); // 追加入金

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
	 * エクスポートするCSVデータ作成
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param salReportTotalUpDtoItems 集計データ
	 * @param totalReportDto 合計値データ
	 * @throws IOException
	 */
	public void createExportFile(Hmma021M8Page page) throws IOException {

		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + page.tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
				new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J"), ',');

		//タイトル行(追加)
		List<String> addTitleLine = new ArrayList<String>();
		addTitleLine.add("追加");
		csvWriter.writeNext((String[]) addTitleLine.toArray(new String[0]));

		// 項目行(追加)
		List<String> addHeadLine = new ArrayList<String>();
		addHeadLine.add("No.");
		addHeadLine.add("名前");
		addHeadLine.add("金額");
		addHeadLine.add("入金");
		addHeadLine.add("売掛金");
		addHeadLine.add("担当者");
		csvWriter.writeNext((String[]) addHeadLine.toArray(new String[0]));

		for (RinxReportDto addDto : page.addItems) {
			List<String> addLine = new ArrayList<String>();
			//No.
			addLine.add(String.valueOf(addDto.getRowNo()));
			//名前
			addLine.add(addDto.getKyaName());
			//金額
			addLine.add(String.valueOf(addDto.getSaleProceeds()));
			//入金
			addLine.add(String.valueOf(addDto.getPayment()));
			//売掛金
			addLine.add(String.valueOf(addDto.getSaleProceedsReceivable()));
			//担当者
			addLine.add(String.valueOf(addDto.getHaUserName()));
			// CSV出力
			csvWriter.writeNext((String[]) addLine.toArray(new String[0]));
		}

		//タイトル行(追加(都度))
		List<String> addEachTitleLine = new ArrayList<String>();
		addEachTitleLine.add("追加（都度）");
		csvWriter.writeNext((String[]) addEachTitleLine.toArray(new String[0]));

		// 項目行(追加(都度))
		List<String> addEachHeadLine = new ArrayList<String>();
		addEachHeadLine.add("No.");
		addEachHeadLine.add("名前");
		addEachHeadLine.add("金額");
		addEachHeadLine.add("入金");
		addEachHeadLine.add("売掛金");
		addEachHeadLine.add("担当者");
		csvWriter.writeNext((String[]) addEachHeadLine.toArray(new String[0]));

		for (RinxReportDto addDto : page.addEachItems) {
			List<String> addLine = new ArrayList<String>();
			//No.
			addLine.add(String.valueOf(addDto.getRowNo()));
			//名前
			addLine.add(addDto.getKyaName());
			//金額
			addLine.add(String.valueOf(addDto.getSaleProceeds()));
			//入金
			addLine.add(String.valueOf(addDto.getPayment()));
			//売掛金
			addLine.add(String.valueOf(addDto.getSaleProceedsReceivable()));
			//担当者
			addLine.add(String.valueOf(addDto.getHaUserName()));
			// CSV出力
			csvWriter.writeNext((String[]) addLine.toArray(new String[0]));
		}

		//タイトル行(追加(翌月CA戻り))
		List<String> addReturnedTitleLine = new ArrayList<String>();
		addReturnedTitleLine.add("追加（翌月ＣＡ戻り）");
		csvWriter.writeNext((String[]) addReturnedTitleLine.toArray(new String[0]));

		// 項目行(追加(翌月CA戻り))
		List<String> addReturnedHeadLine = new ArrayList<String>();
		addReturnedHeadLine.add("No.");
		addReturnedHeadLine.add("名前");
		addReturnedHeadLine.add("金額");
		addReturnedHeadLine.add("入金");
		addReturnedHeadLine.add("売掛金");
		addReturnedHeadLine.add("担当者");
		csvWriter.writeNext((String[]) addReturnedHeadLine.toArray(new String[0]));

		for (RinxReportDto addDto : page.addReturnedItems) {
			List<String> addLine = new ArrayList<String>();
			//No.
			addLine.add(String.valueOf(addDto.getRowNo()));
			//名前
			addLine.add(addDto.getKyaName());
			//金額
			addLine.add(String.valueOf(addDto.getSaleProceeds()));
			//入金
			addLine.add(String.valueOf(addDto.getPayment()));
			//売掛金
			addLine.add(String.valueOf(addDto.getSaleProceedsReceivable()));
			//担当者
			addLine.add(String.valueOf(addDto.getHaUserName()));
			// CSV出力
			csvWriter.writeNext((String[]) addLine.toArray(new String[0]));
		}

		csvWriter.writeNext(new String[0]);

		//タイトル行(追加お役立ち・都度・翌月以降ＣＡ戻り)
		List<String> totalTitleLine = new ArrayList<String>();
		totalTitleLine.add("追加お役立ち");
		totalTitleLine.add("都度");
		totalTitleLine.add("翌月以降ＣＡ戻り");
		csvWriter.writeNext((String[]) totalTitleLine.toArray(new String[0]));

		List<String> totalDataLine = new ArrayList<String>();
		totalDataLine.add(String.valueOf(page.totalAddUsefulAmount));
		totalDataLine.add(String.valueOf(page.totalAddEachAmount));
		totalDataLine.add(String.valueOf(page.totalAddReturnedAmount));
		csvWriter.writeNext((String[]) totalDataLine.toArray(new String[0]));

		csvWriter.writeNext(new String[0]);

		//タイトル行(担当者)
		List<String> staffTitleLine = new ArrayList<String>();
		staffTitleLine.add("担当者");
		csvWriter.writeNext((String[]) staffTitleLine.toArray(new String[0]));

		// 項目行(担当者)
		List<String> staffHeadLine = new ArrayList<String>();
		staffHeadLine.add("担当者");
		staffHeadLine.add("追加お役立ち");
		staffHeadLine.add("追加件数");
		staffHeadLine.add("目標");
		staffHeadLine.add("目標まで");
		csvWriter.writeNext((String[]) staffHeadLine.toArray(new String[0]));
		List<String> staffLine = null;

		for (RinxReportDto staffDto : page.staffItems) {
			staffLine = new ArrayList<String>();
			//担当者
			staffLine.add(staffDto.getHaUserName());
			//追加総額
			staffLine.add(String.valueOf(staffDto.getAddAmount()));
			//追加件数
			staffLine.add(String.valueOf(staffDto.getAddCount()));
			//目標
			if(staffDto.getObjectivesProceeds()!=null){
				staffLine.add(String.valueOf(staffDto.getObjectivesProceeds()));
			} else {
				staffLine.add("");
			}

			//目標まで
			if(staffDto.getUntilObjectivesProceeds()!=null){
				staffLine.add(String.valueOf(staffDto.getUntilObjectivesProceeds()));
			} else {
				staffLine.add("");
			}

			// CSV出力
			csvWriter.writeNext((String[]) staffLine.toArray(new String[0]));
		}

		//担当者合計
		List<String> staffTotalLine = new ArrayList<String>();
		//合計
		staffTotalLine.add("合計");
		//追加総額合計
		staffTotalLine.add(String.valueOf(page.addAmountTotal));
		//追加件数合計
		staffTotalLine.add(String.valueOf(page.addCountTotal));
		//目標合計
		if(page.objectivesProceedsTotal!=null){
			staffTotalLine.add(String.valueOf(page.objectivesProceedsTotal));
		} else {
			staffTotalLine.add("");
		}

		//目標まで合計
		if(page.untilObjectivesProceedsTotal!=null){
			staffTotalLine.add(String.valueOf(page.untilObjectivesProceedsTotal));
		} else {
			staffTotalLine.add("");
		}

		// CSV出力
		csvWriter.writeNext((String[]) staffTotalLine.toArray(new String[0]));

		csvWriter.writeNext(new String[0]);

		//タイトル行(追加入金)
		List<String> addPaymentTitleLine = new ArrayList<String>();
		addPaymentTitleLine.add("追加入金");
		csvWriter.writeNext((String[]) addPaymentTitleLine.toArray(new String[0]));

		// 項目行(追加入金)
		List<String> addPaymentHeadLine = new ArrayList<String>();
		addPaymentHeadLine.add("No.");
		addPaymentHeadLine.add("名前");
		addPaymentHeadLine.add("売掛入金");
		addPaymentHeadLine.add("担当者");
		csvWriter.writeNext((String[]) addPaymentHeadLine.toArray(new String[0]));

		for (RinxReportDto addPaymentDto : page.addPaymentItems) {
			List<String> addPaymentLine = new ArrayList<String>();
			//No.
			addPaymentLine.add(String.valueOf(addPaymentDto.getRowNo()));
			//名前
			addPaymentLine.add(addPaymentDto.getKyaName());
			//売掛入金
			addPaymentLine.add(String.valueOf(addPaymentDto.getReceivablePayment()));
			//担当者
			addPaymentLine.add(String.valueOf(addPaymentDto.getHaUserName()));
			// CSV出力
			csvWriter.writeNext((String[]) addPaymentLine.toArray(new String[0]));
		}

		//タイトル行(追加入金)
		List<String> addEachPaymentTitleLine = new ArrayList<String>();
		addEachPaymentTitleLine.add("追加入金（都度）");
		csvWriter.writeNext((String[]) addEachPaymentTitleLine.toArray(new String[0]));

		// 項目行(追加入金)
		List<String> addEachPaymentHeadLine = new ArrayList<String>();
		addEachPaymentHeadLine.add("No.");
		addEachPaymentHeadLine.add("名前");
		addEachPaymentHeadLine.add("売掛入金");
		addEachPaymentHeadLine.add("担当者");
		csvWriter.writeNext((String[]) addEachPaymentHeadLine.toArray(new String[0]));

		for (RinxReportDto addPaymentDto : page.addEachPaymentItems) {
			List<String> addPaymentLine = new ArrayList<String>();
			//No.
			addPaymentLine.add(String.valueOf(addPaymentDto.getRowNo()));
			//名前
			addPaymentLine.add(addPaymentDto.getKyaName());
			//売掛入金
			addPaymentLine.add(String.valueOf(addPaymentDto.getReceivablePayment()));
			//担当者
			addPaymentLine.add(String.valueOf(addPaymentDto.getHaUserName()));
			// CSV出力
			csvWriter.writeNext((String[]) addPaymentLine.toArray(new String[0]));
		}

		//タイトル行(追加入金)
		List<String> addReturnedPaymentTitleLine = new ArrayList<String>();
		addReturnedPaymentTitleLine.add("追加入金（翌月以降ＣＡ戻り）");
		csvWriter.writeNext((String[]) addReturnedPaymentTitleLine.toArray(new String[0]));

		// 項目行(追加入金)
		List<String> addReturnedPaymentHeadLine = new ArrayList<String>();
		addReturnedPaymentHeadLine.add("No.");
		addReturnedPaymentHeadLine.add("名前");
		addReturnedPaymentHeadLine.add("売掛入金");
		addReturnedPaymentHeadLine.add("担当者");
		csvWriter.writeNext((String[]) addReturnedPaymentHeadLine.toArray(new String[0]));

		for (RinxReportDto addPaymentDto : page.addReturnedPaymentItems) {
			List<String> addPaymentLine = new ArrayList<String>();
			//No.
			addPaymentLine.add(String.valueOf(addPaymentDto.getRowNo()));
			//名前
			addPaymentLine.add(addPaymentDto.getKyaName());
			//売掛入金
			addPaymentLine.add(String.valueOf(addPaymentDto.getReceivablePayment()));
			//担当者
			addPaymentLine.add(String.valueOf(addPaymentDto.getHaUserName()));
			// CSV出力
			csvWriter.writeNext((String[]) addPaymentLine.toArray(new String[0]));
		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}

	}

}
