/**
 * 売上管理
 * 担当-金種別売上[金券] ロジック
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.sql.Timestamp;
import java.text.NumberFormat;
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
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfWriter;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesReportMoneyTypesDao;
import jp.co.groony.hm.dao.SalesReportTantouDao;
import jp.co.groony.hm.dao.SalesStaffDailySummaryDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.SalesReportMoneyTypesDto;
import jp.co.groony.hm.dto.SalesReportMoneyTypesTicketDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 担当-金種別売上[金券]
 *
 * @author abe
 */
public class Hmma021D8Logic extends Hmma021Logic {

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

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 担当ごと帳票出力用Dao
	 */
	public SalesReportTantouDao salesReportTantouDao;

    /**
	 * 店舗、担当ごと金種別帳票 Dao
	 */
	public SalesReportMoneyTypesDao salesReportMoneyTypesDao;

	/**
	 * 日別担当別売上集計DAO
	 */
	public SalesStaffDailySummaryDao salesStaffDailySummaryDao;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
//	/**
//	 * ユーザリストをフォーム用リストで作成
//	 * @param 会社コード
//	 * @param オフィスコード
//	 * @param 対象 開始日付(月初日付)
//	 * @param 対象 終了日付(月末日付)
//	 * @return フォーム用リスト
//	 */
//	public List<FormListDto> getHaUserNameFormList(final Integer companyCd, final Integer officeCd, Timestamp startMonth, Timestamp endMonth) {
//
//		/* Change start n.shinki 担当別営業報告スタッフ表示 */
////		List<HansokuUserDto> hansokuUserDtoList = hansokuUserDao.selectByOfficeCd(companyCd, officeCd, 0, 99999999);
////		hansokuUserDtoList.addAll(hansokuUserDao.selectHelpUserExistSales(companyCd, officeCd, startMonth, endMonth));
//		List<HansokuUserDto> hansokuUserDtoList = hansokuUserDao.selectByOfficeCdAndSales(companyCd, officeCd, startMonth, endMonth, 0, 99999999);
//		/* Change end n.shinki 担当別営業報告スタッフ表示 */
//
//		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
//		for(HansokuUserDto hansokuUserDto : (List<HansokuUserDto>) hansokuUserDtoList)
//		{
//			final FormListDto fldto = new FormListDto(hansokuUserDto.getHaUserName(), hansokuUserDto.getHaUserId());
//			formList.add(fldto);
//		}
//
//		return formList;
//	}


	/**
	 * ユーザ職種名 取得
	 * @param 会社コード
	 * @param ユーザID
	 * @return 職種名
	 */
	public String selectUserRoleName( Integer companyCd, String haUserId ) {

		String userRoleName = this.salesReportTantouDao.selectUserRoleName( companyCd, haUserId );

		return userRoleName;
	}


	/**
	 * 指定された担当の月別 コースチケット名称 取得
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @param 対象日付
	 * @return 商品ID と 商品(コースチケット)名称
	 */
	public List<GoodsDto> selectTantouSalesCourseTicketName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth, String haUserId ) {

		List<GoodsDto> goodsDtoList = this.salesReportMoneyTypesDao.selectTantouSalesCourseTicketName(companyCd, officeCd, startMonth, endMonth, haUserId );

		return goodsDtoList;
	}

	/**
	 * 指定された担当の月別 チャージチケット名称 取得
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 商品ID と 商品(チャージチケット)名称
	 */
	public List<GoodsDto> selectTantouSalesChargeTicketName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth, String haUserId ) {

		List<GoodsDto>  goodsDtoList = this.salesReportMoneyTypesDao.selectTantouSalesChargeTicketName(companyCd, officeCd, startMonth, endMonth, haUserId);

		return goodsDtoList;
	}


// ### 9.3  金券売上
	/**
	 * 指定された担当の日別 金種別売上[金券] 取得
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象日付
	 * @param 担当ユーザID
	 * @return 売上[金券]
	 */
	public SalesReportMoneyTypesDto selectTantouSalesProceedsTicketDays( Integer companyCd, Integer officeCd, Timestamp date, String haUserId ) {

		SalesReportMoneyTypesDto salesReportMoneyTypesDto = new SalesReportMoneyTypesDto();

//		if(this.isRealTimeSummary(GrDate.timestampToStr(date, "yyyyMMdd"))){

			salesReportMoneyTypesDto = this.salesReportMoneyTypesDao.selectTantouSalesProceedsTicketDays(companyCd, officeCd, date, haUserId);

//		}else{
//
//			SalesStaffDailySummaryDto salesStaffDailySummaryDto = this.salesStaffDailySummaryDao.selectByPKey(companyCd, officeCd, GrDate.timestampToStr(date, "yyyyMMdd"), haUserId);
//
//			if(salesStaffDailySummaryDto == null)return salesReportMoneyTypesDto;
//
//			salesReportMoneyTypesDto.setTotal_sales(salesStaffDailySummaryDto.getTotalSales());
//			salesReportMoneyTypesDto.setTotal_head(salesStaffDailySummaryDto.getTotalVisitorCount());
//			salesReportMoneyTypesDto.setTotal_money(salesStaffDailySummaryDto.getTicketSellSales());
//			salesReportMoneyTypesDto.setNominate_tech(salesStaffDailySummaryDto.getNominateTechTicketSellSales());
//			salesReportMoneyTypesDto.setNominate_price(salesStaffDailySummaryDto.getNominateTicketSellSales());
//			salesReportMoneyTypesDto.setNominate_count(salesStaffDailySummaryDto.getNominateTechTicketSellCount());
//			salesReportMoneyTypesDto.setFree_tech(salesStaffDailySummaryDto.getFreeTechTicketSellSales());
//			salesReportMoneyTypesDto.setFree_count(salesStaffDailySummaryDto.getFreeTechTicketSellCount());
//			salesReportMoneyTypesDto.setEntrance_price(salesStaffDailySummaryDto.getEntrancePriceTicketSellSales());
//			salesReportMoneyTypesDto.setSell_sales(salesStaffDailySummaryDto.getStoreSellTicketSellSales());
//			salesReportMoneyTypesDto.setSell_count(salesStaffDailySummaryDto.getStoreSellTicketSellCount());
//			salesReportMoneyTypesDto.setCompany_sales(salesStaffDailySummaryDto.getCompanyTicketSellSales());
//			salesReportMoneyTypesDto.setCompany_count(salesStaffDailySummaryDto.getCompanySalesTicketSellCount());
//
//		}

		return salesReportMoneyTypesDto;
	}

	/**
	 * 指定された担当の日別 金種別売上[金券] 取得（営業日範囲指定版）
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象日付
	 * @param 担当ユーザID
	 * @return 売上[金券]
	 */
	public List<SalesReportMoneyTypesDto> selectTantouSalesProceedsTicketDays2( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId ) {
		return this.salesReportMoneyTypesDao.selectTantouSalesProceedsTicketDays2(companyCd, officeCd, startDate, endDate, haUserId);
	}

	/**
	 * 指定された担当の日別 コースチケットごと売上[金券] 取得
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象日付
	 * @param 担当ユーザID
	 * @param 商品ID
	 * @return コースチケットごと売上[金券]金額
	 */
	public SalesReportMoneyTypesTicketDto selectTantouSalesCourseTicketTicketDays( Integer companyCd, Integer officeCd, Timestamp date, String haUserId, String goodsId ) {

		SalesReportMoneyTypesTicketDto courseSales = this.salesReportMoneyTypesDao.selectTantouSalesCourseTicketDays(
				companyCd, officeCd, date, haUserId, goodsId, HmConst.MONEY_TYPE_KBN_TICKET);

		return courseSales;
	}


	/**
	 * 指定された担当の日別 チャージチケットごと売上[金券] 取得
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象日付
	 * @param 担当ユーザID
	 * @param 商品ID
	 * @return チャージチケットごと売上[金券]金額
	 */
	public SalesReportMoneyTypesTicketDto selectTantouSalesChargeTicketTicketDays( Integer companyCd, Integer officeCd, Timestamp date, String haUserId, String goodsId ) {

		SalesReportMoneyTypesTicketDto chargeSales = this.salesReportMoneyTypesDao.selectTantouSalesChargeTicketDays(
				companyCd, officeCd, date, haUserId, goodsId, HmConst.MONEY_TYPE_KBN_TICKET);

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
	 * PDFファイルの作成(PDFの原点は左下、単位は pixel、解像度は 72dpi(1 inch = 25.4mm)
	 *
	 * @param 帳票タイトル
	 * @param テンプフォルダ
	 * @param 氏名
	 * @param 職種
	 * @param 日付
	 * @param 報告者
	 * @param 作成日
	 * @param 売上[金券] 月別データ
	 * @param 売上[金券] 合計値データ
	 *
	 * @return テンプフォルダ(絶対パス)
	 * @throws Exception
	 */
	public String createPdf(String title, String tmpFolder , String userName, String userRoleName, String outputDate, String reportUserName, String reportDate,
					List<SalesReportMoneyTypesDto> salesTicketItems, SalesReportMoneyTypesDto totalTicketDto) throws Exception {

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
		PdfPCell hcell4 = new PdfPCell(new Phrase("　" + GrStr.trim( reportUserName ), font_m15));
		htable.addCell(hcell4);
		// 担当者名
		PdfPCell hcell5 = new PdfPCell(new Phrase("担当者名", font_g15));
		hcell5.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable.addCell(hcell5);
		PdfPCell hcell6 = new PdfPCell(new Phrase("　" + GrStr.trim( userName ) , font_m15));
		htable.addCell(hcell6);
		// 職種
		PdfPCell hcell7 = new PdfPCell(new Phrase("職種", font_g15));
		hcell7.setHorizontalAlignment(Element.ALIGN_CENTER);
		htable.addCell(hcell7);
		PdfPCell hcell8 = new PdfPCell(new Phrase("　" + GrStr.trim( userRoleName ) , font_m15));
		htable.addCell(hcell8);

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
		PdfPTable titleTable = new PdfPTable(10);
		// カラム幅(相対比率 全て同じサイズ)
		int titleTable_width[] = {1,1,1,1,1,1,1,1,1,1};
		titleTable.setWidths(titleTable_width);

		// 背景色
		BaseColor fieldColor = new BaseColor(0xd5,0xd5,0xd5);

		// 担当者名
		PdfPCell tCell_1 = new PdfPCell(new Phrase("担当者名", font_gm));
		tCell_1.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_1.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_1);
		PdfPCell tCell_2 = new PdfPCell(new Phrase(GrStr.trim( userName ), font_gm));
		tCell_2.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_2);
		// 職種
		PdfPCell tCell_3 = new PdfPCell(new Phrase("職種", font_gm));
		tCell_3.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_3.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_3);
		PdfPCell tCell_4 = new PdfPCell(new Phrase(GrStr.trim( userRoleName ), font_gm));
		tCell_4.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_4);
		// 年月
		PdfPCell tCell_5 = new PdfPCell(new Phrase("年月", font_gm));
		tCell_5.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_5.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_5);
		PdfPCell tCell_6 = new PdfPCell(new Phrase(GrStr.trim( outputDate ), font_gm));
		tCell_6.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_6);
		// 報告者
		PdfPCell tCell_7 = new PdfPCell(new Phrase("報告者", font_gm));
		tCell_7.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_7.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_7);
		PdfPCell tCell_8 = new PdfPCell(new Phrase(GrStr.trim( reportUserName ), font_gm));
		tCell_8.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_8);
		// 作成日
		PdfPCell tCell_9 = new PdfPCell(new Phrase("作成日", font_gm));
		tCell_9.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_9.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_9);
		PdfPCell tCell_10 = new PdfPCell(new Phrase(GrStr.trim( reportDate ), font_gm));
		tCell_10.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_10);

		// 表の幅
		titleTable.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
		titleTable.setLockedWidth(true);
		titleTable.setSpacingAfter(TABLE_SPACING_AFTER);

		doc.add(titleTable);

		int ticketCount = 0;				// チケット販売数
		if(0 < salesTicketItems.size()) {
			ticketCount = salesTicketItems.get(0).getTicketSalesCount();
		}

		// ----- 売上[金券] -----
		PdfPTable ticketTable = new PdfPTable(14);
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
		PdfPCell thR1c4 = createTitleCell("金券売上");	// 金券売上
		thR1c4.setRowspan(2);
		ticketTable.addCell(thR1c4);
		PdfPCell thR1c5 = createTitleCell("技術売上");
		thR1c5.setColspan(6);
		ticketTable.addCell(thR1c5);
		PdfPCell thR1c11 = createTitleCell("店販売上");
		thR1c11.setColspan(2);
		ticketTable.addCell(thR1c11);
		PdfPCell thR1c13 = createTitleCell("社販売上");
		thR1c13.setColspan(2);
		ticketTable.addCell(thR1c13);

		// 2
		PdfPCell thR2c5 = createTitleCell("指名技術");	// 指名技術
		ticketTable.addCell(thR2c5);
		PdfPCell thR2c6 = createTitleCell("指名客数");	// 指名客数
		ticketTable.addCell(thR2c6);
		PdfPCell thR2c7 = createTitleCell("指名料");	// 指名料
		ticketTable.addCell(thR2c7);
		PdfPCell thR2c8 = createTitleCell("フリー技術");	// フリー技術
		ticketTable.addCell(thR2c8);
		PdfPCell thR2c9 = createTitleCell("フリー客数");	// フリー客数
		ticketTable.addCell(thR2c9);
		PdfPCell thR2c10 = createTitleCell("入会金");	// 入会金
		ticketTable.addCell(thR2c10);
		PdfPCell thR2c11 = createTitleCell("店販");	// 店販
		ticketTable.addCell(thR2c11);
		PdfPCell thR2c12 = createTitleCell("店販客数");	// 店販客数
		ticketTable.addCell(thR2c12);
		PdfPCell thR2c13 = createTitleCell("社販");	// 社販
		ticketTable.addCell(thR2c13);
		PdfPCell thR2c14 = createTitleCell("社販客数");	// 社販客数
		ticketTable.addCell(thR2c14);

		// データ
		for(SalesReportMoneyTypesDto saDto : salesTicketItems) {
			PdfPCell tdR1c1 = createDataDateCell(saDto.getSalOpenDate());	// 日付
			ticketTable.addCell(tdR1c1);
			PdfPCell tdR1c2 = createDataAmountCell(saDto.getTotal_sales());	// 総売上
			ticketTable.addCell(tdR1c2);
			PdfPCell tdR1c3 = createDataPersonCell(saDto.getTotal_head());	// 総来客数
			ticketTable.addCell(tdR1c3);
			PdfPCell tdR1c4 = createDataAmountCell(saDto.getTotal_money());	// 現金売上
			ticketTable.addCell(tdR1c4);
			PdfPCell tdR1c5 = createDataAmountCell(saDto.getNominate_tech());	// 指名技術
			ticketTable.addCell(tdR1c5);
			PdfPCell tdR1c6 = createDataPersonCell(saDto.getNominate_count());	// 指名客数
			ticketTable.addCell(tdR1c6);
			PdfPCell tdR1c7 = createDataAmountCell(saDto.getNominate_price());	// 指名料
			ticketTable.addCell(tdR1c7);
			PdfPCell tdR1c8 = createDataAmountCell(saDto.getFree_tech());	// フリー技術
			ticketTable.addCell(tdR1c8);
			PdfPCell tdR1c9 = createDataPersonCell(saDto.getFree_count());	// フリー客数
			ticketTable.addCell(tdR1c9);
			PdfPCell tdR1c10 = createDataAmountCell(saDto.getEntrance_price());	// 入会金
			ticketTable.addCell(tdR1c10);
			PdfPCell tdR1c11 = createDataAmountCell(saDto.getSell_sales());	// 店販
			ticketTable.addCell(tdR1c11);
			PdfPCell tdR1c12 = createDataPersonCell(saDto.getSell_count());	// 店販客数
			ticketTable.addCell(tdR1c12);
			PdfPCell tdR1c13 = createDataAmountCell(saDto.getCompany_sales());	// 社販
			ticketTable.addCell(tdR1c13);
			PdfPCell tdR1c14 = createDataPersonCell(saDto.getCompany_count());	// 社販客数
			ticketTable.addCell(tdR1c14);
		}	// End of for

		// 合計
		PdfPCell tdR1c1 = createDataCell( "合計" );
		tdR1c1.setHorizontalAlignment(Element.ALIGN_LEFT);
		ticketTable.addCell(tdR1c1);
		PdfPCell tdR1c2 = createDataAmountCell(totalTicketDto.getTotal_sales());	// 総売上
		ticketTable.addCell(tdR1c2);
		PdfPCell tdR1c3 = createDataPersonCell(totalTicketDto.getTotal_head());	// 総来客数
		ticketTable.addCell(tdR1c3);
		PdfPCell tdR1c4 = createDataAmountCell(totalTicketDto.getTotal_money());	// 現金売上
		ticketTable.addCell(tdR1c4);
		PdfPCell tdR1c5 = createDataAmountCell(totalTicketDto.getNominate_tech());	// 指名技術
		ticketTable.addCell(tdR1c5);
		PdfPCell tdR1c6 = createDataPersonCell(totalTicketDto.getNominate_count());	// 指名客数
		ticketTable.addCell(tdR1c6);
		PdfPCell tdR1c7 = createDataAmountCell(totalTicketDto.getNominate_price());	// 指名料
		ticketTable.addCell(tdR1c7);
		PdfPCell tdR1c8 = createDataAmountCell(totalTicketDto.getFree_tech());	// フリー技術
		ticketTable.addCell(tdR1c8);
		PdfPCell tdR1c9 = createDataPersonCell(totalTicketDto.getFree_count());	// フリー客数
		ticketTable.addCell(tdR1c9);
		PdfPCell tdR1c10 = createDataAmountCell(totalTicketDto.getEntrance_price());	// 入会金
		ticketTable.addCell(tdR1c10);
		PdfPCell tdR1c11 = createDataAmountCell(totalTicketDto.getSell_sales());	// 店販
		ticketTable.addCell(tdR1c11);
		PdfPCell tdR1c12 = createDataPersonCell(totalTicketDto.getSell_count());	// 店販客数
		ticketTable.addCell(tdR1c12);
		PdfPCell tdR1c13 = createDataAmountCell(totalTicketDto.getCompany_sales());	// 社販
		ticketTable.addCell(tdR1c13);
		PdfPCell tdR1c14 = createDataPersonCell(totalTicketDto.getCompany_count());	// 社販客数
		ticketTable.addCell(tdR1c14);

		ticketTable.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
		ticketTable.setLockedWidth(true);
		ticketTable.setSpacingAfter(TABLE_SPACING_AFTER);
		ticketTable.setHeaderRows(2);

		doc.add(ticketTable);

		for(int i = 0 ; i < ticketCount; i = i + MAX_TICKET_COUNT) {
			// チケット販売が存在する場合
			int max_ticket = i + MAX_TICKET_COUNT;
			if(ticketCount < max_ticket)
				max_ticket = ticketCount;

			int max_ticket_column = (max_ticket - i) * 2;

			// 改ページ
			doc.newPage();

			PdfPTable ticketItemTable = new PdfPTable(max_ticket_column + 4);
			// 1
			PdfPCell tihR1c1 = createTitleCell(" ");
			tihR1c1.setRowspan(2);
			ticketItemTable.addCell(tihR1c1);
			PdfPCell tihR1c2 = createTitleCell("総売上");	// 総売上
			tihR1c2.setRowspan(2);
			ticketItemTable.addCell(tihR1c2);
			PdfPCell tihR1c3 = createTitleCell("総来客数");	// 総来客数
			tihR1c3.setRowspan(2);
			ticketItemTable.addCell(tihR1c3);
			PdfPCell tihR1c4 = createTitleCell("金券売上");	// 金券売上
			tihR1c4.setRowspan(2);
			ticketItemTable.addCell(tihR1c4);

			PdfPCell tihR1c5 = createTitleCell("チケット販売");
			tihR1c5.setColspan(max_ticket_column);
			ticketItemTable.addCell(tihR1c5);

			// 2
			List<SalesReportMoneyTypesTicketDto> ticketItemList = salesTicketItems.get(0).getTicketSalesItems();
			for(int j=i ; j < max_ticket; j++) {
				SalesReportMoneyTypesTicketDto ticketItem = ticketItemList.get(j);
				PdfPCell ticketName = createTitleCell(ticketItem.getGoodsName());	// チケット名称
				ticketItemTable.addCell(ticketName);
				PdfPCell ticketHeadCntName = createTitleCell(ticketItem.getGoodsName()+"客数");	// チケット名称 + [客数]
				ticketItemTable.addCell(ticketHeadCntName);
			}

			// データ
			for(SalesReportMoneyTypesDto saDto : salesTicketItems) {
				PdfPCell tidR1c1 = createDataDateCell(saDto.getSalOpenDate());	// 日付
				ticketItemTable.addCell(tidR1c1);
				PdfPCell tidR1c2 = createDataAmountCell(saDto.getTotal_sales());	// 総売上
				ticketItemTable.addCell(tidR1c2);
				PdfPCell tidR1c3 = createDataPersonCell(saDto.getTotal_head());	// 総来客数
				ticketItemTable.addCell(tidR1c3);
				PdfPCell tidR1c4 = createDataAmountCell(saDto.getTotal_money());	// 金券売上
				ticketItemTable.addCell(tidR1c4);

				List<SalesReportMoneyTypesTicketDto> tcktItems = saDto.getTicketSalesItems();
				for(int j=i ; j < max_ticket; j++) {
					SalesReportMoneyTypesTicketDto ticketItem = tcktItems.get(j);
					PdfPCell ticketSales = createDataAmountCell(ticketItem.getGoodsSales());		// チケット売上
					ticketItemTable.addCell(ticketSales);
					PdfPCell ticketHeadCnt = createDataPersonCell(ticketItem.getGoodsHeadCount());	// チケット客数
					ticketItemTable.addCell(ticketHeadCnt);
				}
			}	// End of for

			// 合計
			PdfPCell tkdR1c1 = createDataCell( "合計" );
			tkdR1c1.setHorizontalAlignment(Element.ALIGN_LEFT);
			ticketItemTable.addCell(tkdR1c1);
			PdfPCell tkdR1c2 = createDataAmountCell(totalTicketDto.getTotal_sales());	// 総売上
			ticketItemTable.addCell(tkdR1c2);
			PdfPCell tkdR1c3 = createDataPersonCell(totalTicketDto.getTotal_head());	// 総来客数
			ticketItemTable.addCell(tkdR1c3);
			PdfPCell tkdR1c4 = createDataAmountCell(totalTicketDto.getTotal_money());	// 現金売上
			ticketItemTable.addCell(tkdR1c4);

			List<SalesReportMoneyTypesTicketDto> totalItemList = totalTicketDto.getTicketSalesItems();
			for(int j=i ; j < max_ticket; j++) {
				SalesReportMoneyTypesTicketDto ticketItem = totalItemList.get(j);
				PdfPCell ticketName = createDataAmountCell(ticketItem.getGoodsSales());			// チケット売上
				ticketItemTable.addCell(ticketName);
				PdfPCell ticketHeadCnt = createDataPersonCell(ticketItem.getGoodsHeadCount());	// チケット客数
				ticketItemTable.addCell(ticketHeadCnt);
			}

			ticketItemTable.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
			ticketItemTable.setLockedWidth(true);
			ticketItemTable.setSpacingAfter(TABLE_SPACING_AFTER);
			ticketItemTable.setHeaderRows(2);

			doc.add(ticketItemTable);
		}	// End of for

		doc.close();

		return dir;
	}

}

