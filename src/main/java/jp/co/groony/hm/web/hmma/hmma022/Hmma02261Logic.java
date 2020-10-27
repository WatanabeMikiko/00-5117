package jp.co.groony.hm.web.hmma.hmma022;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.HeaderFooter;
import com.lowagie.text.PageSize;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.FirstVisitOpenDateDao;
import jp.co.groony.hm.dao.SalesDailySummaryDao;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 継続率表－週別ロジッククラス
 */
public class Hmma02261Logic extends Hmma022Logic {

	protected static final float DOC_A4_WIDTH = 595f; // A4用紙 幅
	protected static final float DOC_A4_HEIGHT = 842f; // A4用紙 高さ
	protected static final float DOC_MARGIN_LEFT = 50f; // Document Margin Left
	protected static final float DOC_MARGIN_RIGHT = 50f; // Document Margin Right
	protected static final float DOC_MARGIN_TOP = 50f; // Document Margin Top
	protected static final float DOC_MARGIN_BOTTOM = 50f; // Document Margin

	/**
	 * 継続率表日別 継続来店者DAO
	 */
	public Hmma02261Dao hmma02261Dao;
	/**
	 * 初回来店営業日DAO
	 */
	public FirstVisitOpenDateDao firstVisitOpenDateDao;
	/**
	 * 日別売上集計DAO
	 */
	public SalesDailySummaryDao salesDailySummaryDao;

	/**
	 * 初来店者テーブル・ 継続来店者テーブル作成
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	public void createContinuationTemp(Integer companyCd, Integer officeCd, Date startDate, Date endDate) {
//		try {
//			//テンポラリテーブル作成
//			this.salesDailySummaryDao.createHmma02103STaskSalesTemp(companyCd, officeCd, GrDate.dateToStr(startDate, "yyyyMMdd"), GrDate.dateToStr(endDate, "yyyyMMdd"));
//			this.salesDailySummaryDao.createHmma02103STaskSalesTempPkey();
//
//			this.firstVisitOpenDateDao.insertOpenDateRange(companyCd, officeCd, startDate, endDate);
//			this.firstVisitOpenDateDao.deleteOpenDateRange(companyCd, officeCd, startDate, endDate);
//			this.firstVisitOpenDateDao.updateOpenDateRange(companyCd, officeCd, startDate, endDate);
//		} finally {
//			//テンポラリテーブル削除
//			this.salesDailySummaryDao.deleteHmma02103STaskSalesTemp();
//		}
		//継続来店者(hmma02260_continuation_temp)テーブル作成
		this.hmma02261Dao.selectCreateHmma02261ContinuationTemp(companyCd, officeCd, startDate);
	}

	/**
	 * 初来店者リスト取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<Hmma02261FirstVisitorsTempDto> getFirstVisitorsTempList(Integer companyCd, Integer officeCd) {
		return this.hmma02261Dao.selectHmma02261FirstVisitorsTempList(companyCd, officeCd);
	}

	/**
	 * 継続来店者リスト取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<Hmma02261ContinueVisitorsTempDto> getContinueVisitorsTempList(Integer companyCd, Integer officeCd) {
		return this.hmma02261Dao.selectHmma02261ContinueVisitorsTempList(companyCd, officeCd);
	}	

	/**
	 * 初来店者テーブル削除
	 * @return
	 */
	public void deleteFirstVisitorsTempList() {
		this.hmma02261Dao.deleteHmma02261FirstVisitorsTemp();
	}

	/**
	 * 継続来店者テーブル削除
	 * @return
	 */
	public void deleteContinueVisitorsTempList() {
		this.hmma02261Dao.deleteHmma02261ContinueVisitorsTemp();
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
	 * @param 継続率年月日リスト
	 * @param 継続率表リスト
	 * @throws IOException 
	 * @throws DocumentException 
	 */
	public void createPdf(String title, String tmpFolder, String selectTenpoGroupName, String outputDate, String haUserName, String reportDate,
			List<Hmma02261WeeksDto> continueVisitDateItems, List<Hmma02261Dto> continueRateTableItems) throws IOException, DocumentException {

		//A4縦で指定　A4横PageSize.A4.rotate()
		Document doc = new Document(PageSize.A4, 50, 50, 50, 50);

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

        PdfWriter pdfwriter = PdfWriter.getInstance(doc, new FileOutputStream(dir + File.separator + "expdata.pdf"));

        //(ゴシック20pt(太字)
        font_title = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),20,Font.BOLD);
        //(ゴシック8pt(太字)
        font_header = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),8,Font.BOLD);
        //ゴシック5pt
        Font font_g5 = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),5);
        //ゴシック15pt
        font_g15 = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),15);
        //明朝15pt
        font_m15 = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED),15);

        //文章の出力を開始。
        doc.open();

        //ヘッダーの設定
        HeaderFooter header = new HeaderFooter(
            new Phrase(title, font_header), false);
        header.setAlignment(Element.ALIGN_CENTER);
        doc.setHeader(header);

        //フッターの設定
        HeaderFooter footer = new HeaderFooter(
            new Phrase("--", font_header), new Phrase("--", font_header));
        footer.setAlignment(Element.ALIGN_CENTER);
        footer.setBorder(Rectangle.NO_BORDER);
        doc.setFooter(footer);

        //表紙
        PdfPTable htable1 = new PdfPTable(2);
        int htable1_width[] = {30,70};
        htable1.setWidths(htable1_width);
        //表紙タイトル
        PdfPCell htCell1 = new PdfPCell(new Phrase(GrStr.trim(title) + "\n\n\n\n\n\n\n\n\n\n\n", font_title));
        htCell1.setHorizontalAlignment(Element.ALIGN_CENTER);
        htCell1.setColspan(2);
        htCell1.setBorderColor(new Color(255, 255, 255));
        htable1.addCell(htCell1);
		//作成日
        PdfPCell hcell1 = new PdfPCell(new Phrase("作成日", font_g15));
        hcell1.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell1);
        PdfPCell hcell2 = new PdfPCell(new Phrase("　" + GrDate.getSysDateTimeStr("yyyy/MM/dd"), font_m15));
        htable1.addCell(hcell2);
		//作成者
        PdfPCell hcell3 = new PdfPCell(new Phrase("作成者", font_g15));
        hcell3.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell3);
        PdfPCell hcell4 = new PdfPCell(new Phrase("　" + GrStr.trim( haUserName ), font_m15));
        htable1.addCell(hcell4);
		//参照店(選択店舗グループ名)
        PdfPCell hcell5 = new PdfPCell(new Phrase("参照店舗", font_g15));
        hcell5.setHorizontalAlignment(Element.ALIGN_CENTER);
        htable1.addCell(hcell5);
        PdfPCell hcell6 = new PdfPCell(new Phrase("　" + GrStr.trim( selectTenpoGroupName ), font_m15));
        htable1.addCell(hcell6);
		//表の幅
        htable1.setTotalWidth(500f);
        //rowStart - 書き始める0から始まる行目
        //rowEnd - 最後の行目+1。-1のときは、最後の行までかかれます
        //xPos - 書かれるテーブルの左上の x 座標
        //yPos - 書かれるテーブルの左上の y 座標
        htable1.writeSelectedRows(0, -1, 50, 450, pdfwriter.getDirectContent());

        doc.resetPageCount();
        doc.setPageSize(PageSize.A4.rotate());
        //改ページ
        doc.newPage();
        //表の出力
        PdfPTable table = new PdfPTable(3 + continueVisitDateItems.size());
		//表の幅
        table.setTotalWidth(760f);
        int table_width[] = new int[3+continueVisitDateItems.size()];
        table_width[0] = 8;
        table_width[1] = 15;
        table_width[2] = 8;
        for (int i=3; i<(3 + continueVisitDateItems.size()); i++) {
            table_width[i] = 15;        	
        }
        table.setWidths(table_width);
        Color titleColor = new Color(255,204,153);
        table.setHeaderRows(1);
        PdfPCell cell0 = new PdfPCell(new Phrase("期間", font_g5));
        cell0.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell0.setBackgroundColor(titleColor);
        table.addCell(cell0);
        PdfPCell cell1 = new PdfPCell(new Phrase("初来店週", font_g5));
        cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell1.setBackgroundColor(titleColor);
        table.addCell(cell1);
        PdfPCell cell2 = new PdfPCell(new Phrase("初来店者", font_g5));
        cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell2.setBackgroundColor(titleColor);
        table.addCell(cell2);
        
        //継続来店日
        PdfPCell cellx = null;
        for (int i=0; i<continueVisitDateItems.size(); i++) {
        	Hmma02261WeeksDto dto = continueVisitDateItems.get(i);
        	cellx = new PdfPCell(new Phrase(GrDate.dateToStr(dto.getContinueVisitStartDate(), "yyyy年\nMM月dd日(E)") + "\n　～"
        			+ GrDate.dateToStr(dto.getContinueVisitEndDate(), "yyyy年\n　　MM月dd日（E）"), font_g5));
        	cellx.setHorizontalAlignment(Element.ALIGN_LEFT);
        	cellx.setBackgroundColor(titleColor);
            table.addCell(cellx);
        }

		int tableRow = 0;

		Color evenColor = Color.LIGHT_GRAY;	//偶数行の色
		Color lineColor = null;
		//テーブル内データ作成
		for( Hmma02261Dto dto : continueRateTableItems ){

			//改ページ処理
			if (tableRow >= 30) {
				//表の表示
				table.writeSelectedRows(0, -1, 45, PageSize.A4.rotate().getHeight() - 80, pdfwriter.getDirectContent());
				//改ページ
				doc.newPage();
				//テーブルのクリア
				table.deleteBodyRows();

				tableRow = 0;
			}

			lineColor = null;
			if ((tableRow + 1) % 2 == 0) {
				lineColor = evenColor;
			}
			//期間
			cellx = new PdfPCell(new Phrase(getWeekDisp(dto.getFirstVisitStartDate(), dto.getFirstVisitEndDate(),
					continueRateTableItems, tableRow, "\n"), font_g5));
			cellx.setHorizontalAlignment(Element.ALIGN_RIGHT);
        	cellx.setBackgroundColor(titleColor);
			table.addCell(cellx);
			//初来店日
			cellx = new PdfPCell(new Phrase(GrDate.dateToStr(dto.getFirstVisitStartDate(), "yyyy年\nMM月dd日(E)")
						+ "\n　～" + GrDate.dateToStr(dto.getFirstVisitEndDate(), "yyyy年\n　　MM月dd日（E）"), font_g5));
			cellx.setHorizontalAlignment(Element.ALIGN_LEFT);
        	cellx.setBackgroundColor(titleColor);
			table.addCell(cellx);
			//初来店者
			cellx = new PdfPCell(new Phrase(String.valueOf(dto.getFirstVisitors()) + "人", font_g5));
			cellx.setHorizontalAlignment(Element.ALIGN_RIGHT);
        	cellx.setBackgroundColor(lineColor);
			table.addCell(cellx);
			//継続率
	        for (int i=0; i<dto.getContinueRateItems().size(); i++) {
	        	Hmma02261WeeksDto dto2 = dto.getContinueRateItems().get(i);
				if (dto2.getContinueRate() == null) {
					cellx = new PdfPCell(new Phrase("－", font_g5));
				} else {
					cellx = new PdfPCell(new Phrase(String.format("%.1f", dto2.getContinueRate()) + "%", font_g5));
				}
				cellx.setHorizontalAlignment(Element.ALIGN_RIGHT);
	        	cellx.setBackgroundColor(lineColor);
				table.addCell(cellx);
			}
			tableRow++;
        }
   		//表の表示
        table.writeSelectedRows(0, -1, 45, PageSize.A4.rotate().getHeight() - 80, pdfwriter.getDirectContent());
		//改ページ
		doc.newPage();
		//テーブルのクリア
		table.deleteBodyRows();
		table.deleteRow(0);
        doc.close();
	}

	public String getWeekDisp(Date firstVisitStartDate, Date firstVisitEndDate,
			List<Hmma02261Dto> continueRateTableItems, Integer continueRateTableIndex, String punctuation) {
		String str = "";
		if (firstVisitStartDate != null) {
			if (continueRateTableIndex > 0) {
				Hmma02261Dto hmma02261Dto = continueRateTableItems.get(continueRateTableIndex - 1);
				if (!GrDate.dateToStr(hmma02261Dto.getFirstVisitEndDate(), "yyyyMM").equals(GrDate.dateToStr(firstVisitStartDate, "yyyyMM"))) {
					str += GrDate.dateToStr(firstVisitStartDate, "MM月");
				}
			} else {
				str += GrDate.dateToStr(firstVisitStartDate, "MM月");					
			}
			str += GrDate.dateToStr(firstVisitStartDate, "W週");					
			if (firstVisitEndDate != null) {
				if (!GrDate.dateToStr(firstVisitStartDate, "yyyyMM").equals(GrDate.dateToStr(firstVisitEndDate, "yyyyMM"))) {
					str += punctuation;					
					str += GrDate.dateToStr(firstVisitEndDate, "MM月");	
					if ("".equals(GrDate.dateToStr(firstVisitEndDate, "d"))) {
						str += GrDate.dateToStr(firstVisitEndDate, "W週");
					} else {
						str += GrDate.dateToStr(GrDate.addDate(firstVisitEndDate, -1), "W週");	//Wは日～土で1週間なので-1日して判定する。
					}
				}
			}
		}
		return str;
	}
}
