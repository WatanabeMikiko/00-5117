/**
 * 売上管理
 * 店舗-金種別売上[クレジット] ロジック
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.sql.Timestamp;
import java.text.NumberFormat;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesReportMoneyTypesDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.SalesReportMoneyTypesDto;
import jp.co.groony.hm.dto.SalesReportMoneyTypesTicketDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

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
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfWriter;

/**
 * 店舗-金種別売上[クレジット] ロジック
 *
 * @author abe
 */
public class Hmma021C7Logic extends Hmma021Logic {

//	private static final float DOC_A4_WIDTH 		= 595f;		// A4用紙 幅
//	private static final float DOC_A4_HEIGHT 		= 842f;		// A4用紙 高さ
	private static final float DOC_A4_WIDTH 		= 842f;		// A4用紙 幅
	private static final float DOC_A4_HEIGHT 		= 595f;		// A4用紙 高さ
	private static final float DOC_MARGIN_LEFT		= 50f;		// Document Margin Left
	private static final float DOC_MARGIN_RIGHT		= 50f;		// Document Margin Right
	private static final float DOC_MARGIN_TOP		= 50f;		// Document Margin Top
	private static final float DOC_MARGIN_BOTTOM	= 50f;		// Document Margin Bottom
	private static final float HEADER_HEIGTH		= 22f;		// Header 高さ
	private static final float COVER_TITLE_WIDTH	= 650f;		// 表紙 テーブル幅
	private static final float TABLE_SPACING_AFTER	= 5f;		// TABLE後のスペースサイズ
	private static final int   MAX_TICKET_COUNT		= 5;		// 1ページ内へ出力可能なチケット販売数(チケットの種類数)

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * ゴシック25pt(太字)
	 */
	private Font font_title;
	/**
	 * ゴシック15pt(太字)
	 */
	private Font font_header;
	/**
	 * ゴシック15pt
	 */
	private Font font_g15;
	/**
	 * ゴシック8pt
	 */
	private Font font_gm;

	/**
	 * 明朝15pt
	 */
	private Font font_m15;

    /**
	 * 店舗、担当ごと金種別帳票 Dao
	 */
	public SalesReportMoneyTypesDao salesReportMoneyTypesDao;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 店舗ごと月別 コースチケット名称 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @return 商品ID と 商品(コースチケット)名称
	 */
	public List<GoodsDto> selectTenpoSalesCourseTicketName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth ) {

		List<GoodsDto>  goodsDtoList = this.salesReportMoneyTypesDao.selectTenpoSalesCourseTicketName(companyCd, officeCd, startMonth, endMonth);

		return goodsDtoList;
	}

	/**
	 * 店舗ごと月別 チャージチケット名称 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @return 商品ID と 商品(チャージチケット)名称
	 */
	public List<GoodsDto> selectTenpoSalesChargeTicketName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth ) {

		List<GoodsDto>  goodsDtoList = this.salesReportMoneyTypesDao.selectTenpoSalesChargeTicketName(companyCd, officeCd, startMonth, endMonth);

		return goodsDtoList;
	}


	/**
	 * 指定された店舗の日別 金種別売上[クレジット] 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売上[クレジット]
	 */
	public SalesReportMoneyTypesDto selectTenpoSalesProceedsCreditDays( Integer companyCd, Integer officeCd, Timestamp date ) {

		SalesReportMoneyTypesDto salesReportMoneyTypesDto = new SalesReportMoneyTypesDto();

//		if(this.isRealTimeSummary(GrDate.timestampToStr(date, "yyyyMMdd"))){

			salesReportMoneyTypesDto = this.salesReportMoneyTypesDao.selectTenpoSalesProceedsCreditDays(companyCd, officeCd, date);

//		}else{
//
//			SalesDailySummaryDto salesDailySummaryDto = this.salesDailySummaryDao.selectByPKey(companyCd, officeCd, GrDate.timestampToStr(date, "yyyyMMdd"));
//
//			if(salesDailySummaryDto == null)return salesReportMoneyTypesDto;
//
//			salesReportMoneyTypesDto.setTotal_sales(salesDailySummaryDto.getTotalSales());					//総売上
//			salesReportMoneyTypesDto.setTotal_head(salesDailySummaryDto.getTotalVisitorCount());			//総来客数
//			salesReportMoneyTypesDto.setTotal_money(salesDailySummaryDto.getCreditSales());					//クレジット売上
//			salesReportMoneyTypesDto.setNominate_tech(salesDailySummaryDto.getNominateTechCreditSales());	//指名技術
//			salesReportMoneyTypesDto.setNominate_price(salesDailySummaryDto.getNominateCreditSales());		//指名料
//			salesReportMoneyTypesDto.setNominate_count(salesDailySummaryDto.getNominateTechCreditCount());	//指名客数
//			salesReportMoneyTypesDto.setFree_tech(salesDailySummaryDto.getFreeTechCreditSales());			//フリー技術
//			salesReportMoneyTypesDto.setFree_count(salesDailySummaryDto.getFreeTechCreditCount());			//フリー客数
//			salesReportMoneyTypesDto.setEntrance_price(salesDailySummaryDto.getEntrancePriceCreditSales());	//入会金
//			salesReportMoneyTypesDto.setSell_sales(salesDailySummaryDto.getStoreSellCreditSales());			//店販金額
//			salesReportMoneyTypesDto.setSell_count(salesDailySummaryDto.getStoreSellCreditCount());			//店販客数
//			salesReportMoneyTypesDto.setCompany_sales(salesDailySummaryDto.getCompanyCreditSales());		//社販金額
//			salesReportMoneyTypesDto.setCompany_count(salesDailySummaryDto.getCompanySalesCreditCount());	//社販客数
//			salesReportMoneyTypesDto.setSalSettlementFee(salesDailySummaryDto.getTotalSettlementFee());		//手数料
//			salesReportMoneyTypesDto.setSalPostage(salesDailySummaryDto.getTotalPostage());					//送料
//
//		}

		return salesReportMoneyTypesDto;
	}


	/**
	 * 指定された店舗の日別 コースチケットごと売上[クレジット] 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return コースチケットごと売上[クレジット]金額
	 */
	public SalesReportMoneyTypesTicketDto selectTenpoSalesCourseTicketCreditDays( Integer companyCd, Integer officeCd, Timestamp date, String goodsId ) {

		SalesReportMoneyTypesTicketDto courseSales = this.salesReportMoneyTypesDao.selectTenpoSalesCourseTicketCreditDays(companyCd, officeCd, date, goodsId);

		return courseSales;
	}

	/**
	 * 指定された店舗の日別 チャージチケットごと売上[クレジット] 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return チャージチケットごと売上[クレジット]金額
	 */
	public SalesReportMoneyTypesTicketDto selectTenpoSalesChargeTicketCreditDays( Integer companyCd, Integer officeCd, Timestamp date, String goodsId ) {

		SalesReportMoneyTypesTicketDto chargeSales = this.salesReportMoneyTypesDao.selectTenpoSalesChargeTicketCreditDays(companyCd, officeCd, date, goodsId);

		return chargeSales;
	}


	/**
	 * HeaderFooter
	 *
	 */
	class HeaderFooter extends PdfPageEventHelper {

		int pagenumber = -1;
		Phrase header = null;

		public void setHeader(String h) {
			pagenumber = -1;
			header = new Phrase(h, font_header);
		}

		@Override
		public void onEndPage(PdfWriter writer, Document document) {

			pagenumber++;

			if (pagenumber < 1)
				return;

			PdfPTable table = new PdfPTable(1);
			table.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
			table.setLockedWidth(true);
			table.getDefaultCell().setFixedHeight(HEADER_HEIGTH);
			table.getDefaultCell().setBorder(Rectangle.TOP + Rectangle.BOTTOM);
			table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(header);
			table.writeSelectedRows(0, -1, DOC_MARGIN_LEFT, DOC_A4_HEIGHT - (DOC_MARGIN_TOP / 2), writer.getDirectContent());

			Phrase page = new Phrase(String.format("-- %d --", writer.getPageNumber()));

			ColumnText.showTextAligned(writer.getDirectContent(), Element.ALIGN_CENTER, page, DOC_A4_WIDTH / 2, DOC_MARGIN_BOTTOM / 2, 0);
		}
	}


	/**
	 * 数値フォーマット(負数記号は▲を使用)
	 * @param 変換元数値
	 * @return フォーマット後の文字列
	 */
	private String convNumberFormat(Long val) {

		boolean minusFlg = false;

		if(0 > val) {
			minusFlg = true;
			val = val * -1;
		}

		NumberFormat numFormat = NumberFormat.getNumberInstance();

		String outputStr;

		if(minusFlg)
			outputStr = "▲" + numFormat.format(val);
		else
			outputStr = numFormat.format(val);

		return outputStr;
	}


	/**
	 * 表タイトル用セル作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	private PdfPCell createTitleCell(String outputStr) {
		PdfPCell cell = new PdfPCell(new Phrase( outputStr, font_gm));
//		BaseColor fieldColor = new BaseColor(255,204,153);
		BaseColor fieldColor = new BaseColor(0xd5,0xd5,0xd5);
		cell.setBackgroundColor(fieldColor);
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		return cell;
	}

	/**
	 * データ項目セル作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	private PdfPCell createDataCell(String outputStr) {
		PdfPCell cell = new PdfPCell(new Phrase( outputStr, font_gm));
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	/**
	 * データ項目セル(金額)作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力数値
	 * @return PdfPCell
	 */
	private PdfPCell createDataAmountCell(Long num) {
		Long outputNum = num;
		if(null == outputNum)
			outputNum = 0L;

		String outputStr = convNumberFormat(outputNum) + "円";
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}

	/**
	 * データ項目セル(人数)作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力数値
	 * @return PdfPCell
	 */
	private PdfPCell createDataPersonCell(Long num) {
		Long outputNum = num;
		if(null == outputNum)
			outputNum = 0L;

		String outputStr = convNumberFormat(outputNum) + "人";
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}

	/**
	 * データ項目セル(日付)作成(createPdfにてPdfWriterが作成されていること)
	 * @param 日付
	 * @return PdfPCell
	 */
	private PdfPCell createDataDateCell(Timestamp date) {
		String outputStr = GrDate.timestampToStr(date, "d") + "日";
		PdfPCell cell = createDataCell(outputStr);
		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		return cell;
	}

	/**
	 * PDF タイトル表
	 * @param tenpoName
	 * @param outputDate
	 * @param userName
	 * @param reportDate
	 * @return PdfPTable
	 * @throws DocumentException
	 */
	private PdfPTable createTitleTable(String tenpoName, String outputDate, String userName, String reportDate) throws DocumentException {

		// タイトル
		PdfPTable titleTable = new PdfPTable(8);
		// カラム幅(相対比率 全て同じサイズ)
		int titleTable_width[] = {1,1,1,1,1,1,1,1};
		titleTable.setWidths(titleTable_width);

		// 背景色
		BaseColor fieldColor = new BaseColor(0xd5,0xd5,0xd5);

		// 店舗名
		PdfPCell tCell_1 = new PdfPCell(new Phrase("店舗名", font_gm));
		tCell_1.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_1.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_1);
		PdfPCell tCell_2 = new PdfPCell(new Phrase(GrStr.trim( tenpoName ), font_gm));
		tCell_2.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_2);
		// 年月日
		PdfPCell tCell_3 = new PdfPCell(new Phrase("年月", font_gm));
		tCell_3.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_3.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_3);
		PdfPCell tCell_4 = new PdfPCell(new Phrase(GrStr.trim( outputDate ), font_gm));
		tCell_4.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_4);
		// 報告者
		PdfPCell tCell_5 = new PdfPCell(new Phrase("報告者", font_gm));
		tCell_5.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_5.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_5);
		PdfPCell tCell_6 = new PdfPCell(new Phrase(GrStr.trim( userName ), font_gm));
		tCell_6.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_6);
		// 作成日
		PdfPCell tCell_7 = new PdfPCell(new Phrase("作成日", font_gm));
		tCell_7.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_7.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_7);
		PdfPCell tCell_8 = new PdfPCell(new Phrase(GrStr.trim( reportDate ), font_gm));
		tCell_8.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_8);

		// 表の幅
		titleTable.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
		titleTable.setLockedWidth(true);
		titleTable.setSpacingAfter(TABLE_SPACING_AFTER);

		return titleTable;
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
	 * @param 売上[クレジット] 月別データ
	 * @param 売上[クレジット] 合計値データ
	 *
	 * @return テンプフォルダ(絶対パス)
	 * @throws Exception
	 */
	public String createPdf(String title, String tmpFolder , String tenpoName, String outputDate, String userName, String reportDate,
					List<SalesReportMoneyTypesDto> salesCreditItems, SalesReportMoneyTypesDto totalCreditDto, boolean ecSiteAble) throws Exception {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		// ディレクトリの作成
		GrFile.makeDirectory(dir);

		Document doc = new Document(PageSize.A4.rotate(), DOC_MARGIN_LEFT, DOC_MARGIN_RIGHT, DOC_MARGIN_TOP + 1, DOC_MARGIN_BOTTOM);

		PdfWriter pdfwriter = PdfWriter.getInstance(doc, new FileOutputStream(dir + File.separator + "sales_total.pdf"));
		pdfwriter.setBoxSize("art", new Rectangle(DOC_A4_WIDTH, DOC_A4_HEIGHT));

		//(ゴシック25pt(太字)
		font_title = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),25,Font.BOLD);
		//(ゴシック15pt(太字)
		font_header = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),15,Font.BOLD);
		//ゴシックマスターサイズ
		font_gm = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),8);
		//ゴシック15pt
		font_g15 = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),15);
		//明朝15pt
		font_m15 = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),15);

		// 文章出力開始。
		doc.open();

		// ヘッダー設定
		HeaderFooter headerFooter = new HeaderFooter();
		pdfwriter.setPageEvent(headerFooter);
		headerFooter.setHeader(title);

		// 表紙
		PdfPTable htable = new PdfPTable(2);
		int htable_width[] = {30,70};
		htable.setWidths(htable_width);
		// 表紙タイトル
		PdfPCell htCell1 = new PdfPCell(new Phrase(GrStr.trim(title) + "\n\n\n\n\n\n\n\n\n\n", font_title));
		htCell1.setHorizontalAlignment(Element.ALIGN_CENTER);
		htCell1.setColspan(2);
		htCell1.setBorderColor(new BaseColor(255, 255, 255));
		htable.addCell(htCell1);
		// 作成日
		PdfPCell hcell1 = new PdfPCell(new Phrase("作成日", font_g15));
		hcell1.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable.addCell(hcell1);
		PdfPCell hcell2 = new PdfPCell(new Phrase("　" + GrStr.trim( reportDate ), font_m15));
		htable.addCell(hcell2);
		// 作成者
		PdfPCell hcell3 = new PdfPCell(new Phrase("作成者", font_g15));
		hcell3.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable.addCell(hcell3);
		PdfPCell hcell4 = new PdfPCell(new Phrase("　" + GrStr.trim( userName ), font_m15));
		htable.addCell(hcell4);
		// 参照店(選択店舗グループ名)
		PdfPCell hcell5 = new PdfPCell(new Phrase("参照店舗", font_g15));
		hcell5.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable.addCell(hcell5);
		PdfPCell hcell6 = new PdfPCell(new Phrase("　" + GrStr.trim( tenpoName ), font_m15));
		htable.addCell(hcell6);

		// 表の幅
		htable.setTotalWidth(COVER_TITLE_WIDTH);
		// rowStart - 書き始める0から始まる行目
		// rowEnd - 最後の行目+1。-1のときは、最後の行までかかれます
		// xPos - 書かれるテーブルの左上の x 座標
		// yPos - 書かれるテーブルの左上の y 座標
		htable.writeSelectedRows(0, -1, (DOC_A4_WIDTH - COVER_TITLE_WIDTH) / 2 , 450, pdfwriter.getDirectContent());

		doc.resetPageCount();

		// 改ページ
		doc.newPage();

		// タイトル出力
		PdfPTable titleTable = createTitleTable(tenpoName, outputDate, userName, reportDate);
		doc.add(titleTable);

		int ticketCount = 0;				// チケット販売数
		if(0 < salesCreditItems.size()) {
			ticketCount = salesCreditItems.get(0).getTicketSalesCount();
		}

		// ----- 売上[クレジット] -----
		PdfPTable creditTable;
		//EC有り
		if (ecSiteAble) {
			creditTable = new PdfPTable(16);
		} else {
			creditTable = new PdfPTable(14);
		}
		// 1
		PdfPCell chR1c1 = createTitleCell(" ");
		chR1c1.setRowspan(2);
		creditTable.addCell(chR1c1);
		PdfPCell chR1c2 = createTitleCell("総売上");	// 総売上
		chR1c2.setRowspan(2);
		creditTable.addCell(chR1c2);
		PdfPCell chR1c3 = createTitleCell("総来客数");	// 総来客数
		chR1c3.setRowspan(2);
		creditTable.addCell(chR1c3);
		PdfPCell chR1c4 = createTitleCell("クレジット売上");	// クレジット売上
		chR1c4.setRowspan(2);
		creditTable.addCell(chR1c4);
		PdfPCell chR1c5 = createTitleCell("技術売上");
		chR1c5.setColspan(6);
		creditTable.addCell(chR1c5);
		PdfPCell chR1c11 = createTitleCell("店販売上");
		chR1c11.setColspan(2);
		creditTable.addCell(chR1c11);
		PdfPCell chR1c13 = createTitleCell("社販売上");
		chR1c13.setColspan(2);
		creditTable.addCell(chR1c13);

		if (ecSiteAble) {
    		PdfPCell chR1c14 = createTitleCell("送料");	// 送料
    		chR1c14.setRowspan(2);
    		creditTable.addCell(chR1c14);
    		PdfPCell chR1c15 = createTitleCell("手数料");	// 手数料
    		chR1c15.setRowspan(2);
    		creditTable.addCell(chR1c15);
		}

		// 2
		PdfPCell chR2c5 = createTitleCell("指名技術");	// 指名技術
		creditTable.addCell(chR2c5);
		PdfPCell chR2c6 = createTitleCell("指名客数");	// 指名客数
		creditTable.addCell(chR2c6);
		PdfPCell chR2c7 = createTitleCell("指名料");	// 指名料
		creditTable.addCell(chR2c7);
		PdfPCell chR2c8 = createTitleCell("フリー技術");	// フリー技術
		creditTable.addCell(chR2c8);
		PdfPCell chR2c9 = createTitleCell("フリー客数");	// フリー客数
		creditTable.addCell(chR2c9);
		PdfPCell chR2c10 = createTitleCell("入会金");	// 入会金
		creditTable.addCell(chR2c10);
		PdfPCell chR2c11 = createTitleCell("店販");	// 店販
		creditTable.addCell(chR2c11);
		PdfPCell chR2c12 = createTitleCell("店販客数");	// 店販客数
		creditTable.addCell(chR2c12);
		PdfPCell chR2c13 = createTitleCell("社販");	// 社販
		creditTable.addCell(chR2c13);
		PdfPCell chR2c14 = createTitleCell("社販客数");	// 社販客数
		creditTable.addCell(chR2c14);

		// データ
		for(SalesReportMoneyTypesDto saDto : salesCreditItems) {
			PdfPCell cdR1c1 = createDataDateCell(saDto.getSalOpenDate());	// 日付
			creditTable.addCell(cdR1c1);
			PdfPCell cdR1c2 = createDataAmountCell(saDto.getTotal_sales());	// 総売上
			creditTable.addCell(cdR1c2);
			PdfPCell cdR1c3 = createDataPersonCell(saDto.getTotal_head());	// 総来客数
			creditTable.addCell(cdR1c3);
			PdfPCell cdR1c4 = createDataAmountCell(saDto.getTotal_money());	// 現金売上
			creditTable.addCell(cdR1c4);
			PdfPCell cdR1c5 = createDataAmountCell(saDto.getNominate_tech());	// 指名技術
			creditTable.addCell(cdR1c5);
			PdfPCell cdR1c6 = createDataPersonCell(saDto.getNominate_count());	// 指名客数
			creditTable.addCell(cdR1c6);
			PdfPCell cdR1c7 = createDataAmountCell(saDto.getNominate_price());	// 指名料
			creditTable.addCell(cdR1c7);
			PdfPCell cdR1c8 = createDataAmountCell(saDto.getFree_tech());	// フリー技術
			creditTable.addCell(cdR1c8);
			PdfPCell cdR1c9 = createDataPersonCell(saDto.getFree_count());	// フリー客数
			creditTable.addCell(cdR1c9);
			PdfPCell cdR1c10 = createDataAmountCell(saDto.getEntrance_price());	// 入会金
			creditTable.addCell(cdR1c10);
			PdfPCell cdR1c11 = createDataAmountCell(saDto.getSell_sales());	// 店販
			creditTable.addCell(cdR1c11);
			PdfPCell cdR1c12 = createDataPersonCell(saDto.getSell_count());	// 店販客数
			creditTable.addCell(cdR1c12);
			PdfPCell cdR1c13 = createDataAmountCell(saDto.getCompany_sales());	// 社販
			creditTable.addCell(cdR1c13);
			PdfPCell cdR1c14 = createDataPersonCell(saDto.getCompany_count());	// 社販客数
			creditTable.addCell(cdR1c14);

			if (ecSiteAble) {
    			PdfPCell cdR1c15 = createDataAmountCell(saDto.getSalPostage());	// 送料
    			creditTable.addCell(cdR1c15);
    			PdfPCell cdR1c16 = createDataAmountCell(saDto.getSalSettlementFee());	// 手数料
    			creditTable.addCell(cdR1c16);
			}

		}	// End of for

		// 合計
		PdfPCell cdR1c1 = createDataCell( "合計" );
		cdR1c1.setHorizontalAlignment(Element.ALIGN_LEFT);
		creditTable.addCell(cdR1c1);
		PdfPCell cdR1c2 = createDataAmountCell(totalCreditDto.getTotal_sales());	// 総売上
		creditTable.addCell(cdR1c2);
		PdfPCell cdR1c3 = createDataPersonCell(totalCreditDto.getTotal_head());	// 総来客数
		creditTable.addCell(cdR1c3);
		PdfPCell cdR1c4 = createDataAmountCell(totalCreditDto.getTotal_money());	// 現金売上
		creditTable.addCell(cdR1c4);
		PdfPCell cdR1c5 = createDataAmountCell(totalCreditDto.getNominate_tech());	// 指名技術
		creditTable.addCell(cdR1c5);
		PdfPCell cdR1c6 = createDataPersonCell(totalCreditDto.getNominate_count());	// 指名客数
		creditTable.addCell(cdR1c6);
		PdfPCell cdR1c7 = createDataAmountCell(totalCreditDto.getNominate_price());	// 指名料
		creditTable.addCell(cdR1c7);
		PdfPCell cdR1c8 = createDataAmountCell(totalCreditDto.getFree_tech());	// フリー技術
		creditTable.addCell(cdR1c8);
		PdfPCell cdR1c9 = createDataPersonCell(totalCreditDto.getFree_count());	// フリー客数
		creditTable.addCell(cdR1c9);
		PdfPCell cdR1c10 = createDataAmountCell(totalCreditDto.getEntrance_price());	// 入会金
		creditTable.addCell(cdR1c10);
		PdfPCell cdR1c11 = createDataAmountCell(totalCreditDto.getSell_sales());	// 店販
		creditTable.addCell(cdR1c11);
		PdfPCell cdR1c12 = createDataPersonCell(totalCreditDto.getSell_count());	// 店販客数
		creditTable.addCell(cdR1c12);
		PdfPCell cdR1c13 = createDataAmountCell(totalCreditDto.getCompany_sales());	// 社販
		creditTable.addCell(cdR1c13);
		PdfPCell cdR1c14 = createDataPersonCell(totalCreditDto.getCompany_count());	// 社販客数
		creditTable.addCell(cdR1c14);

		if (ecSiteAble) {
    		PdfPCell cdR1c15 = createDataAmountCell(totalCreditDto.getSalPostage());	// 送料
    		creditTable.addCell(cdR1c15);
    		PdfPCell cdR1c16 = createDataAmountCell(totalCreditDto.getSalSettlementFee());	// 手数料
    		creditTable.addCell(cdR1c16);
		}

		creditTable.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
		creditTable.setLockedWidth(true);
		creditTable.setSpacingAfter(TABLE_SPACING_AFTER);
		creditTable.setHeaderRows(2);

		doc.add(creditTable);

		for(int i = 0 ; i < ticketCount; i = i + MAX_TICKET_COUNT) {
			// チケット販売が存在する場合
			int max_ticket = i + MAX_TICKET_COUNT;
			if(ticketCount < max_ticket)
				max_ticket = ticketCount;

			int max_ticket_column = (max_ticket - i) * 2;

			// 改ページ
			doc.newPage();

			PdfPTable ticketTable = new PdfPTable(max_ticket_column + 4);
			// 1
			PdfPCell thR1c1 = createTitleCell(" ");
			thR1c1.setRowspan(2);
			ticketTable.addCell(thR1c1);
			PdfPCell thR1c2 = createTitleCell("総売上");	// 総売上
			thR1c2.setRowspan(2);
			ticketTable.addCell(thR1c2);
			PdfPCell thR1c3 = createTitleCell("総来客数");	// 総来客数
			thR1c3.setRowspan(2);
			ticketTable.addCell(thR1c3);
			PdfPCell thR1c4 = createTitleCell("クレジット売上");	// クレジット売上
			thR1c4.setRowspan(2);
			ticketTable.addCell(thR1c4);

			PdfPCell thR1c5 = createTitleCell("チケット販売");
			thR1c5.setColspan(max_ticket_column);
			ticketTable.addCell(thR1c5);

			// 2
			List<SalesReportMoneyTypesTicketDto> ticketItemList = salesCreditItems.get(0).getTicketSalesItems();
			for(int j=i ; j < max_ticket; j++) {
				SalesReportMoneyTypesTicketDto ticketItem = ticketItemList.get(j);
				PdfPCell ticketName = createTitleCell(ticketItem.getGoodsName());	// チケット名称
				ticketTable.addCell(ticketName);
				PdfPCell ticketHeadCntName = createTitleCell(ticketItem.getGoodsName()+"客数");	// チケット名称 + [客数]
				ticketTable.addCell(ticketHeadCntName);
			}

			// データ
			for(SalesReportMoneyTypesDto saDto : salesCreditItems) {
				PdfPCell tdR1c1 = createDataDateCell(saDto.getSalOpenDate());	// 日付
				ticketTable.addCell(tdR1c1);
				PdfPCell tdR1c2 = createDataAmountCell(saDto.getTotal_sales());	// 総売上
				ticketTable.addCell(tdR1c2);
				PdfPCell tdR1c3 = createDataPersonCell(saDto.getTotal_head());	// 総来客数
				ticketTable.addCell(tdR1c3);
				PdfPCell tdR1c4 = createDataAmountCell(saDto.getTotal_money());	// クレジット売上
				ticketTable.addCell(tdR1c4);

				List<SalesReportMoneyTypesTicketDto> tcktItems = saDto.getTicketSalesItems();
				for(int j=i ; j < max_ticket; j++) {
					SalesReportMoneyTypesTicketDto ticketItem = tcktItems.get(j);
					PdfPCell ticketSales = createDataAmountCell(ticketItem.getGoodsSales());		// チケット売上
					ticketTable.addCell(ticketSales);
					PdfPCell ticketHeadCnt = createDataPersonCell(ticketItem.getGoodsHeadCount());	// チケット客数
					ticketTable.addCell(ticketHeadCnt);
				}

			}	// End of for

			// 合計
			PdfPCell tkdR1c1 = createDataCell( "合計" );
			tkdR1c1.setHorizontalAlignment(Element.ALIGN_LEFT);
			ticketTable.addCell(tkdR1c1);
			PdfPCell tkdR1c2 = createDataAmountCell(totalCreditDto.getTotal_sales());	// 総売上
			ticketTable.addCell(tkdR1c2);
			PdfPCell tkdR1c3 = createDataPersonCell(totalCreditDto.getTotal_head());	// 総来客数
			ticketTable.addCell(tkdR1c3);
			PdfPCell tkdR1c4 = createDataAmountCell(totalCreditDto.getTotal_money());	// 現金売上
			ticketTable.addCell(tkdR1c4);

			List<SalesReportMoneyTypesTicketDto> totalItemList = totalCreditDto.getTicketSalesItems();
			for(int j=i ; j < max_ticket; j++) {
				SalesReportMoneyTypesTicketDto ticketItem = totalItemList.get(j);
				PdfPCell ticketName = createDataAmountCell(ticketItem.getGoodsSales());			// チケット売上
				ticketTable.addCell(ticketName);
				PdfPCell ticketHeadCnt = createDataPersonCell(ticketItem.getGoodsHeadCount());	// チケット客数
				ticketTable.addCell(ticketHeadCnt);
			}

			ticketTable.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
			ticketTable.setLockedWidth(true);
			ticketTable.setSpacingAfter(TABLE_SPACING_AFTER);
			ticketTable.setHeaderRows(2);

			doc.add(ticketTable);
		}	// End of for

		doc.close();

		return dir;
	}

	/**
	 * テンポラリテーブル作成
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param startDate YYYYMMDD
	 * @param endDate YYYYMMDD
	 * @throws InterruptedException
	 */
	public void createTemporaryTable(Integer companyCd, Integer officeCd, String startDate, String endDate) throws InterruptedException {

		//テンポラリテーブル作成
		this.salesDailySummaryDao.createHmma02103STaskSalesTemp(companyCd, officeCd, startDate, endDate);
		this.salesDailySummaryDao.createHmma02103STaskSalesTempPkey();
		this.salesDailySummaryDao.createIdxHmma02103StaskSalesTempOpenDate();
		this.salesDailySummaryDao.createVacuumAnalyzeHmma02103StaskSalesTemp();

		//Thread.sleep(100);
		this.salesDailySummaryDao.createHmma02103STaskSalesDetailsTemp(companyCd, officeCd);
		this.salesDailySummaryDao.createHmma02103STaskSalesDetailsTempPkey();
		this.salesDailySummaryDao.createIdxHmma02103StaskSalesDetailsTempSalesNo();
		this.salesDailySummaryDao.createVacuumAnalyzeHmma02103StaskSalesDetailsTemp();

		//Thread.sleep(100);
		this.salesDailySummaryDao.createHmma02103STaskSalesStaffTemp(companyCd, officeCd);
		this.salesDailySummaryDao.createHmma02103STaskSalesStaffTempPkey();
		this.salesDailySummaryDao.createIdxHmma02103StaskSalesStaffTempSalesHaUserId();
		this.salesDailySummaryDao.createVacuumAnalyzeHmma02103StaskSalesStaffTemp();

		Thread.sleep(100);
		this.salesDailySummaryDao.createHmma02103STaskReservationTemp(companyCd, officeCd);
		this.salesDailySummaryDao.createHmma02103STaskReservationTempPkey();
		this.salesDailySummaryDao.createIdxHmma02103StaskReservationTempSalesNo();
		this.salesDailySummaryDao.createVacuumAnalyzeHmma02103StaskReservationTemp();

		//Thread.sleep(100);
		this.salesDailySummaryDao.createHmma02103STaskReservationStaffTemp(companyCd);
		this.salesDailySummaryDao.createHmma02103STaskReservationStaffTempPkey();
		this.salesDailySummaryDao.createIdxHmma02103StaskReservationStaffTempReservationUserId();
		this.salesDailySummaryDao.createVacuumAnalyzeHmma02103StaskReservationStaffTemp();

		//Thread.sleep(100);
	}

	/**
	 * テンポラリテーブル削除
	 *
	 * @throws InterruptedException
	 */
	public void dropTemporaryTable() throws InterruptedException {

		//テンポラリテーブル削除
		this.salesDailySummaryDao.deleteHmma02103STaskSalesTemp();
		this.salesDailySummaryDao.deleteHmma02103STaskSalesDetailsTemp();
		this.salesDailySummaryDao.deleteHmma02103STaskSalesStaffTemp();
		this.salesDailySummaryDao.deleteHmma02103STaskReservationTemp();
		this.salesDailySummaryDao.deleteHmma02103STaskReservationStaffTemp();
		//Thread.sleep(100);
	}



}
