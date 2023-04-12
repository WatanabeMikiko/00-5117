/**
 * 売上管理
 * 集計帳票 ロジック
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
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

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesReportTotalUpDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.SalesReportTotalUpDataDto;
import jp.co.groony.hm.dto.SalesReportTotalUpGoodsDto;
import jp.co.groony.hm.logic.SalesReportTotalUpLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

/**
 * 集計帳票 店舗別 ロジック
 *
 * @author abe
 *
 */
public class Hmma021C9Logic extends Hmma021Logic {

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
	 * ゴシック8pt
	 */
	private Font font_gm;
	/**
	 * ゴシック15pt
	 */
	private Font font_g15;
	/**
	 * 明朝15pt
	 */
	private Font font_m15;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 集計帳票 店舗別 Dao
	 */
	public SalesReportTotalUpDao salesReportTotalUpDao;

	/**
	 * 顧客 Dao
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 売上テーブルDAO
	 */
	public SalesDao salesDao;

	/**
	 * 会計詳細ロジック
	 */
	public SalesReportTotalUpLogic salesReportTotalUpLogic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 指定された期間の集計データを店舗グループごとに取得する
	 * @param 会社コード
	 * @param 店舗グループ番号
	 * @param 期間の開始日
	 * @param 期間の終了日
	 * @param
	 * @return 店舗別集計データ
	 */
	public List<SalesReportTotalUpDataDto> selectSalesReportTotalUpData( Integer companyCd, Integer tenpoGroupNo, Timestamp startDate, Timestamp endDate,
			Integer dispCntFrom, Integer dispCntTo, String showAccountReceivable, String targetSalesNo ) {
		Integer officeCd = null;
		String termId = null;
		Integer salesNo = null;
		if (targetSalesNo != null) {
			List<String> targetSalesNoList = Arrays.asList(targetSalesNo.split("-"));
			if (targetSalesNoList != null) {
				if (targetSalesNoList.size() >= 3) {
					officeCd = GrNumeric.n2z(targetSalesNoList.get(0));
					termId = targetSalesNoList.get(1);
					salesNo = GrNumeric.n2z(targetSalesNoList.get(2));
				} else if (targetSalesNoList.size() == 2) {
					termId = targetSalesNoList.get(0);
					salesNo = GrNumeric.n2z(targetSalesNoList.get(1));
				} else if (targetSalesNoList.size() == 1) {
					salesNo = GrNumeric.n2z(targetSalesNoList.get(0));
				}
			}
		}
		return this.salesReportTotalUpLogic.selectSalesReportTotalUpData(companyCd, tenpoGroupNo, startDate, endDate, dispCntFrom, dispCntTo,
				showAccountReceivable, officeCd, termId, salesNo);
	}

	/**
	 * 指定された期間の件数を取得する
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startDate
	 * @param targetSalesNo
	 * @return
	 */
	public Integer selectCountSalesReportTotalUpData(Integer companyCd, Integer tenpoGroupNo, Timestamp startDate, Timestamp endDate,
			String showAccountReceivable, String targetSalesNo) {
		// 経過日数
		long daysCount = 0;
		if (startDate != null && endDate != null) {
			daysCount = ((endDate.getTime() - startDate.getTime()) / 86400000) + 1;	// 86400000 = 1000 * 60 * 60 * 24
		}
		Integer officeCd = null;
		String termId = null;
		Integer salesNo = null;
		if (targetSalesNo != null) {
			List<String> targetSalesNoList = Arrays.asList(targetSalesNo.split("-"));
			if (targetSalesNoList != null) {
				if (targetSalesNoList.size() >= 3) {
					officeCd = GrNumeric.n2z(targetSalesNoList.get(0));
					termId = targetSalesNoList.get(1);
					salesNo = GrNumeric.n2z(targetSalesNoList.get(2));
				} else if (targetSalesNoList.size() == 2) {
					termId = targetSalesNoList.get(0);
					salesNo = GrNumeric.n2z(targetSalesNoList.get(1));
				} else if (targetSalesNoList.size() == 1) {
					salesNo = GrNumeric.n2z(targetSalesNoList.get(0));
				}
			}
		}
		return this.salesReportTotalUpDao.selectCountSalesReportTotalUpData( companyCd, tenpoGroupNo, startDate, daysCount,
				showAccountReceivable, officeCd, termId, salesNo );
	}

	/**
	 * 指定された集計データの合計値を算出する
	 * @param 集計データ
	 * @return 合計値データ
	 */
	public SalesReportTotalUpDataDto calcTotalUpData(List<SalesReportTotalUpDataDto> srcDtoItems) {

		SalesReportTotalUpDataDto dstDto = new SalesReportTotalUpDataDto();
		dstDto.setOf_name(null);					// 店舗名
		dstDto.setSal_sales_date(null);				// 販売日時
		dstDto.setSal_open_date(null);				// 売上営業日
		dstDto.setSal_kaiin_no(null);				// 会員番号
		dstDto.setKya_name(null);					// 顧客名
		dstDto.setSal_company_sales_flag(false);	// 社販フラグ
		dstDto.setSal_ha_user_name(null);			// 担当者名
		dstDto.setSal_working_mins(0L);				// 施術時間
//		dstDto.setSal_goods_discount_subtotal(0L);	// 商品割引
		dstDto.setSal_subtotal(0L);					// 小計
		dstDto.setSal_discount_all(0L);				// 会計割引
		dstDto.setSal_sale_proceeds(0L);			// 売上金額
		dstDto.setSal_consumption_tax(0L);			// 消費税
		dstDto.setSal_course_used(0L);				// コース利用
		dstDto.setSal_monthly_used(0L);				// 月会費利用
		dstDto.setSalPostage(0L);				// 送料
		dstDto.setSalSettlementFee(0L);				// 手数料
		dstDto.setSal_sale_proceeds_taxfree(0L);	// 非課税商品券売上

		for(SalesReportTotalUpDataDto srcDto : srcDtoItems) {

			dstDto.setSal_working_mins(dstDto.getSal_working_mins() + srcDto.getSal_working_mins());			// 施術時間
//			dstDto.setSal_goods_discount_subtotal(dstDto.getSal_goods_discount_subtotal() + srcDto.getSal_goods_discount_subtotal());	// 商品割引
			dstDto.setSal_subtotal(dstDto.getSal_subtotal() + srcDto.getSal_subtotal());						// 小計
			dstDto.setSal_discount_all(dstDto.getSal_discount_all() + srcDto.getSal_discount_all());			// 会計割引
			dstDto.setSal_sale_proceeds(dstDto.getSal_sale_proceeds() + srcDto.getSal_sale_proceeds());			// 売上金額
			dstDto.setSal_consumption_tax(dstDto.getSal_consumption_tax() + srcDto.getSal_consumption_tax());	// 消費税
			dstDto.setSal_course_used(dstDto.getSal_course_used() + srcDto.getSal_course_used());					// コース利用
			dstDto.setSal_monthly_used(dstDto.getSal_monthly_used() + srcDto.getSal_monthly_used());					// 月会費利用
			dstDto.setSalPostage(dstDto.getSalPostage() + srcDto.getSalPostage());					// 送料
			dstDto.setSalSettlementFee(dstDto.getSalSettlementFee() + srcDto.getSalSettlementFee());					// 手数料
			dstDto.setSal_sale_proceeds_taxfree(dstDto.getSal_sale_proceeds_taxfree() + srcDto.getSal_sale_proceeds_taxfree());	// 非課税商品券売上
			// 税金詳細合計
			for(String key : srcDto.getTaxGroupSales().keySet()) {
				dstDto.addTaxGroupSalesTax(key, srcDto.getTaxGroupSales().get(key).get(0));
				dstDto.addTaxGroupSalesProceeds(key, srcDto.getTaxGroupSales().get(key).get(1));
			}
		}

		// Mapから、データをdtoに入れて、ソートする
		dstDto.sortTaxGroupDataDtoItemsByTaxRate();

		return dstDto;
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
	 * データ項目用セル作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	private PdfPCell createDataFieldCell(String outputStr) {
		PdfPCell cell = new PdfPCell(new Phrase( outputStr, font_gm));
		return cell;
	}

//	/**
//	 * データ項目用セル作成(createPdfにてPdfWriterが作成されていること)
//	 * @param Boolean
//	 * @return PdfPCell
//	 */
//	private PdfPCell createDataFieldBoolCell(Boolean flag) {
//		String outputStr = "";
//		if(true == flag) {
//			outputStr = "○";
//		}
//		PdfPCell cell = new PdfPCell(new Phrase( outputStr, font_gm));
//		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//		return cell;
//	}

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
	 * データ項目数値作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力数値
	 * @return PdfPCell
	 */
	private PdfPCell createDataNumberCell(Long num) {
		Long outputNum = num;
		if(null == outputNum)
			outputNum = 0L;

		String outputStr = GrNumeric.convNumberFormat(outputNum);
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}


	/**
	 * データ項目セル(金額)作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力数値
	 * @return PdfPCell
	 */
	private PdfPCell createDataPriceCell(Long num) {
		Long outputNum = num;
		if(null == outputNum)
			outputNum = 0L;

		String outputStr = GrNumeric.convNumberFormat(outputNum) + "円";
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}


	/**
	 * データ項目セル(消費税金額)作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力数値
	 * @return PdfPCell
	 */
	private PdfPCell createDataTaxCell(Long num) {
		Long outputNum = num;
		if(null == outputNum)
			outputNum = 0L;

		String outputStr = "(" + GrNumeric.convNumberFormat(outputNum) + "円)";
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}


	/**
	 * データ項目セル(分)作成(createPdfにてPdfWriterが作成されていること)
	 * @param 日付
	 * @return PdfPCell
	 */
	private PdfPCell createDataTimeCell(Long workTime) {
		Long outputNum = workTime;
		if(null == outputNum)
			outputNum = 0L;

		String outputStr = GrNumeric.convNumberFormat(outputNum) + "分";
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}


//	/**
//	 * データ項目セル(日付)作成(createPdfにてPdfWriterが作成されていること)
//	 * @param 日付
//	 * @return PdfPCell
//	 */
//	private PdfPCell createDataDateCell(Timestamp date) {
//		String outputStr = GrDate.timestampToStr(date, "yyyy/MM/dd HH:mm");
//		PdfPCell cell = createDataCell(outputStr);
//		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
//		return cell;
//	}

	/**
	 * データ項目セル(日付)作成(createPdfにてPdfWriterが作成されていること)
	 * @param 日付
	 * @return PdfPCell
	 */
	private PdfPCell createDataSalesOpenDateCell(Timestamp salesDate, Date openDate) {
		String outputStr =
			GrDate.timestampToStr(salesDate, "yyyy/MM/dd HH:mm") + "\n" +
			"(" + GrDate.dateToStr(openDate, "yyyy/MM/dd") + ")";
		PdfPCell cell = createDataCell(outputStr);
		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		return cell;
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
	 * @param 店舗ごと日別売上データ Dto
	 *
	 * @return テンプフォルダ(絶対パス)
	 * @throws Exception
	 */
	public String createPdf(String title, String tmpFolder , String tenpoName, String outputDate, String userName, String reportDate, boolean ecSiteAble,
			Integer companyCd, Integer tenpoGroupNo, Timestamp startDate, Timestamp endDate, String showAccountReceivable, String salesNo) throws Exception {

		List<SalesReportTotalUpDataDto> salReportTotalUpDtoItems = this.selectSalesReportTotalUpData(companyCd, tenpoGroupNo, startDate, endDate, null, null, showAccountReceivable, salesNo);

		SalesReportTotalUpDataDto totalReportDto = this.calcTotalUpData(salReportTotalUpDtoItems);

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
		font_gm = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),6);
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
		PdfPTable titleTable = new PdfPTable(9);
		// カラム幅(相対比率 全て同じサイズ)
		int titleTable_width[] = {2,2,1,2,1,2,2,1,1};
		titleTable.setWidths(titleTable_width);

		// 背景色
		BaseColor fieldColor = new BaseColor(0xd5,0xd5,0xd5);

		// 店舗名
		PdfPCell tCell_1 = new PdfPCell(new Phrase("店舗・店舗グループ名", font_gm));
		tCell_1.setHorizontalAlignment(Element.ALIGN_CENTER);
		tCell_1.setBackgroundColor(fieldColor);
		titleTable.addCell(tCell_1);
		PdfPCell tCell_2 = new PdfPCell(new Phrase(GrStr.trim( tenpoName ), font_gm));
		tCell_2.setHorizontalAlignment(Element.ALIGN_CENTER);
		titleTable.addCell(tCell_2);
		// 年月日
		PdfPCell tCell_3 = new PdfPCell(new Phrase("年月日", font_gm));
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

		doc.add(titleTable);

		// 外枠用テーブル(外枠無し)
		PdfPTable outerTable = new PdfPTable(1);
		outerTable.getDefaultCell().setPadding(0f);
		outerTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);

		for(SalesReportTotalUpDataDto srcDto : salReportTotalUpDtoItems) {

			// 会計スタイル用テーブル(外枠有り)
			PdfPTable styleTable = new PdfPTable(1);
			styleTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			styleTable.getDefaultCell().setPadding(3f);

			// 会計テーブル(外枠無し 会計ごと、商品をまとめるテーブル)
			PdfPTable accountsTable = new PdfPTable(1);
			accountsTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			accountsTable.getDefaultCell().setPadding(0f);

			//組客、合算、返品、チケット解約のラベル表示
			List<String> kbnLabelList = new ArrayList<String>();

        	//組客会計
        	if (this.isSalesKumikyaku(srcDto)) {
        		kbnLabelList.add("組客会計:" + srcDto.getSalGroupNo());
        	}
        	//合算会計
        	if (this.isSalesCombine(srcDto)) {
        		kbnLabelList.add("合算会計");
        	}
        	//返品
        	if (this.isReturnedSales(srcDto)) {
        		kbnLabelList.add("返品:" + this.getReturnedSalesResheetNo(srcDto));
        	}
        	//コースチケット解約
        	if (this.isCancelCourseTicketsSales(srcDto)) {
        		kbnLabelList.add("解約:" + this.getReturnedSalesResheetNo(srcDto));
        	}
        	//チャージチケット解約
        	if (this.isCancelChargeTicketsSales(srcDto)) {
        		kbnLabelList.add("解約:" + this.getReturnedSalesResheetNo(srcDto));
        	}
        	//売掛金入金
            if (this.isAccountsReceivable(srcDto)) {
                kbnLabelList.add("売掛金入金:" + this.getAccountsReceivableResheetNo(srcDto));
            }

			// 組客、合算、解約、返品ラベルの表示
        	if (kbnLabelList.size() > 0) {
    			//外枠
    			PdfPTable kbnLabelFrame = new PdfPTable(1);
    			kbnLabelFrame.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
    			kbnLabelFrame.getDefaultCell().setPaddingTop(3f);
    			kbnLabelFrame.getDefaultCell().setPaddingBottom(3f);
    			kbnLabelFrame.getDefaultCell().setPaddingLeft(-1f);

    			//行（4列固定。1,2,3列目にラベルが入る。4列目は空白）
    			PdfPTable kbnLabelTable = new PdfPTable(4);
    			kbnLabelTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
    			kbnLabelTable.getDefaultCell().setPaddingRight(5f);
    			//ラベルの横幅は4列目の数値で調整
       			kbnLabelTable.setWidths(new int[]{1, 1, 1, 5});

       			//1列目
    			PdfPTable kbnFrame1 = new PdfPTable(1);
    			PdfPCell kbnCell1 = null;
				kbnCell1 = createTitleCell(kbnLabelList.get(0));
    			kbnCell1.setPaddingBottom(4f);
    			kbnFrame1.addCell(kbnCell1);
    			kbnLabelTable.addCell(kbnFrame1);

    			//2列目
    			PdfPTable kbnFrame2 = new PdfPTable(1);
    			PdfPCell kbnCell2 = null;
    			if (kbnLabelList.size() >= 2) {
    				kbnCell2 = createTitleCell(kbnLabelList.get(1));
    			} else {
        			kbnCell2 = new PdfPCell(new Phrase( "", font_gm));
        			kbnCell2.setBorder(PdfPCell.NO_BORDER);
    			}
    			kbnCell2.setPaddingBottom(4f);
    			kbnFrame2.addCell(kbnCell2);
    			kbnLabelTable.addCell(kbnFrame2);

    			//3列目
    			PdfPTable kbnFrame3 = new PdfPTable(1);
    			PdfPCell kbnCell3 = null;
    			if (kbnLabelList.size() >= 3) {
    				kbnCell3 = createTitleCell(kbnLabelList.get(2));
    			} else {
        			kbnCell3 = new PdfPCell(new Phrase( "", font_gm));
        			kbnCell3.setBorder(PdfPCell.NO_BORDER);
    			}
    			kbnCell3.setPaddingBottom(4f);
    			kbnFrame3.addCell(kbnCell3);
    			kbnLabelTable.addCell(kbnFrame3);

    			//4列目
    			PdfPCell spaceCell = new PdfPCell(new Phrase( "", font_gm));
    			spaceCell.setBorder(PdfPCell.NO_BORDER);
    			kbnLabelTable.addCell(spaceCell);
    			kbnLabelFrame.addCell(kbnLabelTable);

    			//行追加
    			accountsTable.addCell(kbnLabelFrame);
        	}

			// 会計ごとテーブル
			PdfPTable totalUpTable;

			//EC有り
			if (ecSiteAble) {

    			totalUpTable = new PdfPTable(45);
    			totalUpTable.setWidths(new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1});
			} else {

    			totalUpTable = new PdfPTable(41);
    			totalUpTable.setWidths(new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1});
			}



			PdfPCell tuT1 = createTitleCell("店舗名");
			tuT1.setColspan(2);
			totalUpTable.addCell(tuT1);
			PdfPCell tuT17 = createTitleCell("ﾚｼｰﾄ番号");
			tuT17.setColspan(2);
			totalUpTable.addCell(tuT17);
			PdfPCell tuT2 = createTitleCell("会計日時(売上営業日)");
			tuT2.setColspan(4);
			totalUpTable.addCell(tuT2);
			PdfPCell tuT18 = createTitleCell("レジ担当");
			tuT18.setColspan(2);
			totalUpTable.addCell(tuT18);
			PdfPCell tuT3 = createTitleCell("顧客名");
			tuT3.setColspan(6);
			totalUpTable.addCell(tuT3);
			if (ecSiteAble) {
    			PdfPCell tuT15 = createTitleCell("送料");
    			tuT15.setColspan(2);
    			totalUpTable.addCell(tuT15);
    			PdfPCell tuT16 = createTitleCell("手数料");
    			tuT16.setColspan(2);
    			totalUpTable.addCell(tuT16);
			}
			PdfPCell tuT4 = createTitleCell("小計");
			tuT4.setColspan(4);
			totalUpTable.addCell(tuT4);
			PdfPCell tuT5 = createTitleCell("割引");
			tuT5.setColspan(2);
			totalUpTable.addCell(tuT5);
			PdfPCell tuT15 = createTitleCell("利用ﾎﾟｲﾝﾄ");
			tuT15.setColspan(2);
			totalUpTable.addCell(tuT15);
			PdfPCell tuT6 = createTitleCell("売上合計(内税)");
			tuT6.setColspan(4);
			totalUpTable.addCell(tuT6);
			//PdfPCell tuT7 = createTitleCell("内消費税");
			//tuT7.setColspan(2);
			//totalUpTable.addCell(tuT7);
			PdfPCell tuT8 = createTitleCell("コースチケット");
			tuT8.setColspan(3);
			totalUpTable.addCell(tuT8);
			PdfPCell tuT25 = createTitleCell("月会費");
			tuT25.setColspan(3);
			totalUpTable.addCell(tuT25);
			PdfPCell tuT12 = createTitleCell("施術担当者");
			tuT12.setColspan(2);
			totalUpTable.addCell(tuT12);
			PdfPCell tuT13 = createTitleCell("施術時間");
			tuT13.setColspan(3);
			totalUpTable.addCell(tuT13);
			PdfPCell tuT14 = createTitleCell("ﾌﾘｰ／指名");
			tuT14.setColspan(2);
			totalUpTable.addCell(tuT14);

			// 店舗名
			PdfPCell tuDataC1 = createDataFieldCell(srcDto.getOf_name());
			tuDataC1.setColspan(2);
			totalUpTable.addCell(tuDataC1);
			// レシート番号
			String receiptNo;
			try {
				receiptNo = srcDto.getOffice_cd().toString() + "-" + srcDto.getSal_term_id() + "-" + srcDto.getSales_no().toString();
			} catch (Exception e) {
				receiptNo = "";
			}
			PdfPCell tuDataC17 = createDataFieldCell(receiptNo);
			tuDataC17.setColspan(2);
			totalUpTable.addCell(tuDataC17);
			// 会計日時
			PdfPCell tuDataC2 = createDataSalesOpenDateCell(srcDto.getSal_sales_date(), srcDto.getSal_open_date());
			tuDataC2.setColspan(4);
			totalUpTable.addCell(tuDataC2);
			// レジ担当
			PdfPCell tuDataC18 = createDataFieldCell(srcDto.getReg_user_name());
			tuDataC18.setColspan(2);
			totalUpTable.addCell(tuDataC18);
			// 顧客名
			PdfPCell tuDataC3 = createDataFieldCell(srcDto.getKya_name());
			tuDataC3.setColspan(6);
			totalUpTable.addCell(tuDataC3);

			if (ecSiteAble) {
    			// 送料
    			PdfPCell tuDataC15 = createDataPriceCell(srcDto.getSalPostage());
    			tuDataC15.setColspan(2);
    			totalUpTable.addCell(tuDataC15);
    			// 手数料
    			PdfPCell tuDataC16 = createDataPriceCell(srcDto.getSalSettlementFee());
    			tuDataC16.setColspan(2);
    			totalUpTable.addCell(tuDataC16);
			}

			// 小計
//			PdfPCell tuDataC4 = createDataPriceCell(srcDto.getSal_goods_discount_subtotal());
			PdfPCell tuDataC4 = createDataPriceCell(srcDto.getSal_subtotal());
			tuDataC4.setColspan(4);
			totalUpTable.addCell(tuDataC4);
			// 割引
			PdfPCell tuDataC5 = createDataPriceCell(srcDto.getSal_discount_all());
			tuDataC5.setColspan(2);
			totalUpTable.addCell(tuDataC5);
			// 利用ポイント
			PdfPCell tuDataC15 = createDataPriceCell(srcDto.getSal_use_point());
			tuDataC15.setColspan(2);
			totalUpTable.addCell(tuDataC15);
			// 売上合計(内税)
			List<SalesReportTotalUpDataDto.TaxGroupDataDto> taxGroupItems = srcDto.getTaxGroupDataDtoItems();
			String tuDataC6Str = "";
			for(SalesReportTotalUpDataDto.TaxGroupDataDto taxGroupItem : taxGroupItems) {
				tuDataC6Str += taxGroupItem.getTaxName();
				tuDataC6Str += " ";
				tuDataC6Str += taxGroupItem.getSalesProceeds() + "円\n";
				tuDataC6Str += "(" + taxGroupItem.getSalesTax() + "円)";
				tuDataC6Str += "\n";
			}
			tuDataC6Str += "合計";
			tuDataC6Str += " ";
			tuDataC6Str += srcDto.getSal_sale_proceeds() + "円\n" ;
			tuDataC6Str += "(" + srcDto.getSal_consumption_tax() + "円)";
			tuDataC6Str += "";
			PdfPCell tuDataC6 = createDataCell(tuDataC6Str);
			tuDataC6.setColspan(4);
			totalUpTable.addCell(tuDataC6);
			// 内消費税
			//PdfPCell tuDataC7 = createDataTaxCell(srcDto.getSal_consumption_tax());
			//tuDataC7.setColspan(2);
			//totalUpTable.addCell(tuDataC7);
			// チケット利用
			PdfPCell tuDataC8 = createDataPriceCell(srcDto.getSal_course_used());
			tuDataC8.setColspan(3);
			totalUpTable.addCell(tuDataC8);
			// 月会費利用
			PdfPCell tuData25 = createDataPriceCell(srcDto.getSal_monthly_used());
			tuData25.setColspan(3);
			totalUpTable.addCell(tuData25);
			
			// 施術担当者
			PdfPCell tuDataC12 = createDataFieldCell(srcDto.getSal_ha_user_name());
			tuDataC12.setColspan(2);
			totalUpTable.addCell(tuDataC12);
			// 施術時間
			PdfPCell tuDataC13 = createDataTimeCell(srcDto.getSal_working_mins());
			tuDataC13.setColspan(3);
			totalUpTable.addCell(tuDataC13);
			// フリー／指名
			PdfPCell tuDataC14 = createDataFieldCell(srcDto.getSal_nominate_flg_name());
			tuDataC14.setColspan(6);
			totalUpTable.addCell(tuDataC14);

			// 商品ごと
			List<SalesReportTotalUpGoodsDto> gdsDtoItems = srcDto.getSalReportTotalUpGoodsDtoItems();
			int gdsDataCnt = gdsDtoItems.size();

			PdfPCell gdsT1 = createTitleCell("会計内訳");
			gdsT1.setColspan(2);
			gdsT1.setRowspan(gdsDataCnt+1);
			totalUpTable.addCell(gdsT1);
			PdfPCell gdsT2 = createTitleCell("購入商品");
			if (ecSiteAble) {
				gdsT2.setColspan(12);
			} else {
			gdsT2.setColspan(8);
			}
			totalUpTable.addCell(gdsT2);
			PdfPCell gdsT3 = createTitleCell("区分");
			gdsT3.setColspan(2);
			totalUpTable.addCell(gdsT3);
			PdfPCell gdsT4 = createTitleCell("単価");
			gdsT4.setColspan(2);
			totalUpTable.addCell(gdsT4);
			PdfPCell gdsT5 = createTitleCell("数量");
			gdsT5.setColspan(2);
			totalUpTable.addCell(gdsT5);
			PdfPCell gdsT6 = createTitleCell("小計");
			gdsT6.setColspan(4);
			totalUpTable.addCell(gdsT6);
			PdfPCell gdsT13 = createTitleCell("割引");
			gdsT13.setColspan(4);
			totalUpTable.addCell(gdsT13);
			PdfPCell gdsT14 = createTitleCell("商品売上");
			gdsT14.setColspan(4);
			totalUpTable.addCell(gdsT14);
			PdfPCell gdsT7 = createTitleCell("コースチケット");
			gdsT7.setColspan(3);
			totalUpTable.addCell(gdsT7);
			PdfPCell gdsT24 = createTitleCell("月会費");
			gdsT24.setColspan(3);
			totalUpTable.addCell(gdsT24);
//			PdfPCell gdsT8 = createTitleCell("施術者");
//			gdsT8.setRowspan(gdsDataCnt+1);
//			totalUpTable.addCell(gdsT8);
			PdfPCell gdsT9 = createTitleCell("担当名");
			gdsT9.setColspan(2);
			totalUpTable.addCell(gdsT9);
			PdfPCell gdsT10 = createTitleCell("施術担当時間");
			gdsT10.setColspan(3);
			totalUpTable.addCell(gdsT10);
			PdfPCell gdsT11 = createTitleCell("ﾌﾘｰ／指名");
			gdsT11.setColspan(2);
			totalUpTable.addCell(gdsT11);

			int itemIndex = 0;
			int rowSpan = 0;
			for(SalesReportTotalUpGoodsDto gdsDto : gdsDtoItems) {
				Integer salesDetailsNo = gdsDto.getSales_details_no();
				String sadGoodsName = gdsDto.getSad_goods_name();
				String salesRoundNoCtdName = gdsDto.getSales_round_no_ctd_name();

				if(0 == rowSpan) {
					for(int i=itemIndex+1; i < gdsDataCnt; i++){
						SalesReportTotalUpGoodsDto tmpDto = gdsDtoItems.get(i);
						if(!salesDetailsNo.equals(tmpDto.getSales_details_no()) || !GrStr.compareString(sadGoodsName, tmpDto.getSad_goods_name()) || !GrStr.compareString(salesRoundNoCtdName, tmpDto.getSales_round_no_ctd_name())) {
							break;
						}
						rowSpan++;
					}
					if(0 < rowSpan)
						rowSpan++;

					// 購入商品
					PdfPCell gdsDataC2 = null;
					if (gdsDto.getSales_round_no_ctd_name() != null) {
						gdsDataC2 = createDataFieldCell(gdsDto.getSad_goods_name() + "\n " + gdsDto.getSales_round_no_ctd_name());
					} else {
						if (gdsDto.getVatReliefFlag()) {
							gdsDataC2 = createDataFieldCell(gdsDto.getSad_goods_name() + "※");
						} else {
							gdsDataC2 = createDataFieldCell(gdsDto.getSad_goods_name());
						}
					}
					if (ecSiteAble) {
						gdsDataC2.setColspan(12);
					} else {
					gdsDataC2.setColspan(8);
					}
					if(0 < rowSpan)
						gdsDataC2.setRowspan(rowSpan);
					totalUpTable.addCell(gdsDataC2);
					// 区分
					PdfPCell gdsDataC3 = createDataFieldCell(gdsDto.getGds_sales_kbn_name());
					gdsDataC3.setColspan(2);
					if(0 < rowSpan)
						gdsDataC3.setRowspan(rowSpan);
					totalUpTable.addCell(gdsDataC3);
					// 単価
					PdfPCell gdsDataC4 = createDataPriceCell((long)gdsDto.getSad_goods_price());
					gdsDataC4.setColspan(2);
					if(0 < rowSpan)
						gdsDataC4.setRowspan(rowSpan);
					totalUpTable.addCell(gdsDataC4);
					// 数量
					PdfPCell gdsDataC5 = createDataNumberCell((long)gdsDto.getSad_amount());
					gdsDataC5.setColspan(2);
					if(0 < rowSpan)
						gdsDataC5.setRowspan(rowSpan);
					totalUpTable.addCell(gdsDataC5);
					// 小計
					PdfPCell gdsDataC6 = createDataPriceCell((long)gdsDto.getSad_goods_total());
					gdsDataC6.setColspan(4);
					if(0 < rowSpan)
						gdsDataC6.setRowspan(rowSpan);
					totalUpTable.addCell(gdsDataC6);
					// 割引
					PdfPCell gdsDataC9 = createDataPriceCell((long)gdsDto.getSad_discount());
					gdsDataC9.setColspan(4);
					if(0 < rowSpan)
						gdsDataC9.setRowspan(rowSpan);
					totalUpTable.addCell(gdsDataC9);
					// 商品売上
					PdfPCell gdsDataC10 = createDataPriceCell((long)gdsDto.getSad_proceeds());
					gdsDataC10.setColspan(4);
					if(0 < rowSpan)
						gdsDataC10.setRowspan(rowSpan);
					totalUpTable.addCell(gdsDataC10);
					// コースチケット
					PdfPCell gdsDataC7 = createDataPriceCell((long)gdsDto.getSad_course_used());
					gdsDataC7.setColspan(3);
					if(0 < rowSpan)
						gdsDataC7.setRowspan(rowSpan);
					totalUpTable.addCell(gdsDataC7);
					//月会費
					PdfPCell gdsDataC24 = createDataPriceCell((long)gdsDto.getSad_monthly_used());
					gdsDataC24.setColspan(3);			
					if(0 < rowSpan)
						gdsDataC24.setRowspan(rowSpan);
					totalUpTable.addCell(gdsDataC24);
				}

				// 担当名
				PdfPCell gdsDataC9 = createDataFieldCell(gdsDto.getSad_ha_user_name());
				gdsDataC9.setColspan(2);
				totalUpTable.addCell(gdsDataC9);
				// 施術担当時間
				PdfPCell gdsDataC10 = createDataTimeCell((long)gdsDto.getSad_working_mins());
				gdsDataC10.setColspan(3);
				totalUpTable.addCell(gdsDataC10);
				// フリー／指名
				PdfPCell gdsDataC11 = createDataFieldCell(gdsDto.getSad_nominate_flg_name());
				gdsDataC11.setColspan(2);
				totalUpTable.addCell(gdsDataC11);

				if(0 < rowSpan)
					rowSpan--;

				itemIndex++;
			}	// End of for

			PdfPCell tuT21 = createTitleCell("預り金");
			tuT21.setColspan(4);
			totalUpTable.addCell(tuT21);
			PdfPCell tuT22 = createTitleCell("売掛金");
			tuT22.setColspan(6);
			totalUpTable.addCell(tuT22);
			PdfPCell tuT9 = createTitleCell("現金支払");
			tuT9.setColspan(6);
			totalUpTable.addCell(tuT9);
			PdfPCell tuT10 = createTitleCell("クレジット支払");
			if (ecSiteAble) {
				tuT10.setColspan(10);
			} else {
				tuT10.setColspan(6);
			}
			totalUpTable.addCell(tuT10);
			PdfPCell tuT11 = createTitleCell("商品券支払");
			tuT11.setColspan(7);
			totalUpTable.addCell(tuT11);
			PdfPCell tuT19 = createTitleCell("チャージ支払");
			tuT19.setColspan(6);
			totalUpTable.addCell(tuT19);
			PdfPCell tuT20 = createTitleCell("非課税商品券売上");
			tuT20.setColspan(8);
			totalUpTable.addCell(tuT20);

			// 預かり金
			PdfPCell tuDataC21 = createDataPriceCell(srcDto.getSal_deposit().longValue());
			tuDataC21.setColspan(4);
			totalUpTable.addCell(tuDataC21);
			// 売掛金
			PdfPCell tuDataC22 = createDataPriceCell(srcDto.getSal_sale_proceeds_receivable().longValue());
			tuDataC22.setColspan(6);
			totalUpTable.addCell(tuDataC22);
			// 現金支払
			PdfPCell tuDataC9 = createDataPriceCell(srcDto.getSal_sale_proceeds_cash());
			tuDataC9.setColspan(6);
			totalUpTable.addCell(tuDataC9);
			// クレジット支払
			PdfPCell tuDataC10 = createDataPriceCell(srcDto.getSal_sale_proceeds_credit());
			if (ecSiteAble) {
				tuDataC10.setColspan(10);
			} else {
				tuDataC10.setColspan(6);
			}
			totalUpTable.addCell(tuDataC10);
			// 金券支払
			PdfPCell tuDataC11 = createDataPriceCell(srcDto.getSal_sale_proceeds_ticket());
			tuDataC11.setColspan(7);
			totalUpTable.addCell(tuDataC11);
			// チャージ支払
			PdfPCell tuDataC19 = createDataPriceCell(srcDto.getSal_use_charge());
			tuDataC19.setColspan(6);
			totalUpTable.addCell(tuDataC19);
			// 非課税商品券売上
			PdfPCell tuDataC20 = createDataPriceCell(srcDto.getSal_sale_proceeds_taxfree());
			tuDataC20.setColspan(8);
			totalUpTable.addCell(tuDataC20);

			totalUpTable.setTotalWidth((DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT) * 99 / 100);
			totalUpTable.setLockedWidth(true);
			totalUpTable.setHorizontalAlignment(Element.ALIGN_CENTER);

			// 会計へ会計ごとテーブル追加
			accountsTable.addCell(totalUpTable);

			// 会計スタイル用テーブル(外枠有り)
			styleTable.addCell(accountsTable);

			// 外枠用テーブル(外枠無し)
			outerTable.addCell(styleTable);
		}	// End of for


		// 合計金額 スタイル用テーブル
		PdfPTable ttlStyleTable = new PdfPTable(1);
		ttlStyleTable.getDefaultCell().setPadding(0f);

		// 合計金額テーブル
		PdfPTable ttlTable;

		if (ecSiteAble) {

    		ttlTable = new PdfPTable(11);
    		ttlTable.setWidths(new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1,1});
		} else {

    		ttlTable = new PdfPTable(9);
    		ttlTable.setWidths(new int[]{1, 1, 1, 1, 1, 1, 1, 1,1});
		}

		PdfPCell ttlT1 = createTitleCell("");
		ttlTable.addCell(ttlT1);
		PdfPCell ttlT8 = createTitleCell("小計");
		ttlTable.addCell(ttlT8);

		if (ecSiteAble) {
    		PdfPCell ttlT14 = createTitleCell("送料");
    		ttlTable.addCell(ttlT14);
    		PdfPCell ttlT15 = createTitleCell("手数料");
    		ttlTable.addCell(ttlT15);
		}
		PdfPCell ttlT9 = createTitleCell("割引");
		ttlTable.addCell(ttlT9);
		PdfPCell ttlT10 = createTitleCell("売上合計");
		ttlTable.addCell(ttlT10);
		PdfPCell ttlT11 = createTitleCell("内消費税");
		ttlTable.addCell(ttlT11);
		PdfPCell ttlT12 = createTitleCell("コースチケット利用");
		ttlTable.addCell(ttlT12);
		PdfPCell ttlT26 = createTitleCell("月会費利用");
		ttlTable.addCell(ttlT26);
		PdfPCell ttlT14 = createTitleCell("非課税商品券売上");
		ttlTable.addCell(ttlT14);
		PdfPCell ttlT13 = createTitleCell("施術時間");
		ttlTable.addCell(ttlT13);

		// 合計
		PdfPCell ttlDataC1 = createDataFieldCell("合計");
		ttlDataC1.setHorizontalAlignment(Element.ALIGN_RIGHT);
		ttlTable.addCell(ttlDataC1);

		// 小計
//		PdfPCell ttlDataC8 = createDataPriceCell(totalReportDto.getSal_goods_discount_subtotal());
		PdfPCell ttlDataC8 = createDataPriceCell(totalReportDto.getSal_subtotal());
		ttlTable.addCell(ttlDataC8);

		if (ecSiteAble) {
    		// 送料
    		PdfPCell ttlDataC14 = createDataPriceCell(totalReportDto.getSalPostage());
    		ttlTable.addCell(ttlDataC14);
    		// 手数料
    		PdfPCell ttlDataC15 = createDataPriceCell(totalReportDto.getSalSettlementFee());
    		ttlTable.addCell(ttlDataC15);
		}
		// 割引
		PdfPCell ttlDataC9 = createDataPriceCell(totalReportDto.getSal_discount_all());
		ttlTable.addCell(ttlDataC9);
		// 売上合計
		List<SalesReportTotalUpDataDto.TaxGroupDataDto> taxGroupItems = totalReportDto.getTaxGroupDataDtoItems();
		String ttlDataC10Str = "";
		for(SalesReportTotalUpDataDto.TaxGroupDataDto taxGroupItem : taxGroupItems) {
			ttlDataC10Str += taxGroupItem.getTaxName();
			ttlDataC10Str += " ";
			ttlDataC10Str += taxGroupItem.getSalesProceeds() + "円";
			ttlDataC10Str += "\n";
		}
		ttlDataC10Str += "合計";
		ttlDataC10Str += " ";
		ttlDataC10Str += totalReportDto.getSal_sale_proceeds() + "円" ;
		ttlDataC10Str += "";
		PdfPCell ttlDataC10 = createDataCell(ttlDataC10Str);
		ttlTable.addCell(ttlDataC10);
		// 内消費税
		String ttlDataC11Str = "";
		for(SalesReportTotalUpDataDto.TaxGroupDataDto taxGroupItem : taxGroupItems) {
			ttlDataC11Str += taxGroupItem.getTaxName();
			ttlDataC11Str += " ";
			ttlDataC11Str += taxGroupItem.getSalesTax() + "円";
			ttlDataC11Str += "\n";
		}
		ttlDataC11Str += "合計";
		ttlDataC11Str += " ";
		ttlDataC11Str += totalReportDto.getSal_consumption_tax() + "円" ;
		ttlDataC11Str += "";
		PdfPCell ttlDataC11 = createDataCell(ttlDataC11Str);
		ttlTable.addCell(ttlDataC11);
		// チケット利用
		PdfPCell ttlDataC12 = createDataPriceCell(totalReportDto.getSal_course_used());
		ttlTable.addCell(ttlDataC12);
		// 月会費利用
		PdfPCell ttlDataC26 = createDataPriceCell(totalReportDto.getSal_monthly_used());
		ttlTable.addCell(ttlDataC26);
		// 非課税商品券売上
		PdfPCell ttlDataC14 = createDataPriceCell(totalReportDto.getSal_sale_proceeds_taxfree());
		ttlTable.addCell(ttlDataC14);
		// 施術時間
		PdfPCell ttlDataC13 = createDataTimeCell(totalReportDto.getSal_working_mins());
		ttlTable.addCell(ttlDataC13);

		// スタイル用テーブルへ追加
		ttlStyleTable.addCell(ttlTable);
//		ttlStyleTable.setSpacingAfter(TABLE_SPACING_AFTER);
		ttlStyleTable.setSpacingBefore(TABLE_SPACING_AFTER);

		// 外枠へ商品ごとテーブル追加
		outerTable.addCell(ttlStyleTable);

		// 表の幅
		outerTable.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
		outerTable.setLockedWidth(true);
		outerTable.setSpacingAfter(TABLE_SPACING_AFTER);

		doc.add(outerTable);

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
	public void createExportFile(String tmpFolder, boolean ecSiteAble,
			Integer companyCd, Integer tenpoGroupNo, Timestamp startDate, Timestamp endDate, String showAccountReceivable, String salesNo) throws IOException {

		List<SalesReportTotalUpDataDto> salReportTotalUpDtoItems = this.selectSalesReportTotalUpData(companyCd, tenpoGroupNo, startDate, endDate,
				null, null, showAccountReceivable, salesNo);

		SalesReportTotalUpDataDto totalReportDto = this.calcTotalUpData(salReportTotalUpDtoItems);

		// ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		// ディレクトリの作成
		GrFile.makeDirectory(dir);

		// エクスポートCSVファイルライターの生成
		CSVWriter csvWriter = new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		// タイトル
		List<String> titleLine = new ArrayList<String>();
		// 会計ごとタイトル
		titleLine.add( "店舗名" );
		titleLine.add( "レシート番号" );
		titleLine.add( "会計日時(売上営業日)" );
		titleLine.add( "レジ担当" );
		titleLine.add( "顧客名" );

		//EC有り
		if (ecSiteAble) {
    		titleLine.add( "送料" );
    		titleLine.add( "手数料" );
		}

		titleLine.add( "小計" );
		titleLine.add( "割引" );
		titleLine.add( "ﾎﾟｲﾝﾄ利用" );
		titleLine.add( "売上合計" );
		titleLine.add( "内消費税" );
		titleLine.add( "コースチケット" );
		titleLine.add( "月会費" );
		titleLine.add( "預り金" );
		titleLine.add( "売掛金" );
		titleLine.add( "現金支払" );
		titleLine.add( "クレジット支払" );
		titleLine.add( "金券支払" );
		titleLine.add( "チャージ支払" );
		titleLine.add( "非課税商品券売上" );
		titleLine.add( "施術担当者" );
		titleLine.add( "施術時間" );
		titleLine.add( "フリー／指名" );

		// 商品ごとタイトル
		titleLine.add( "" );
		titleLine.add( "購入商品" );
		titleLine.add( "区分" );
		titleLine.add( "単価" );
		titleLine.add( "数量" );
		titleLine.add( "小計" );
		titleLine.add( "割引" );
		titleLine.add( "商品売上" );
		titleLine.add( "コースチケット" );
		titleLine.add( "月会費" );
		titleLine.add( "担当名" );
		titleLine.add( "施術担当時間" );
		titleLine.add( "フリー／指名" );

		// 合計値タイトル
		List<String> totalTitleLine = new ArrayList<String>();
		totalTitleLine.add( "" );

		if (ecSiteAble) {
    		totalTitleLine.add( "送料" );
    		totalTitleLine.add( "手数料" );
		}

		totalTitleLine.add( "小計" );
		totalTitleLine.add( "割引" );
		totalTitleLine.add( "売上合計" );
		totalTitleLine.add( "内消費税" );
		totalTitleLine.add( "コースチケット利用" );
		totalTitleLine.add( "月会費利用" );
		totalTitleLine.add( "非課税商品券売上" );
		totalTitleLine.add( "施術時間" );

		// 会計ごとデータ
		List<String>  oneLineData = new ArrayList<String>();

		int cnt = 0;
		for( SalesReportTotalUpDataDto srcDto : salReportTotalUpDtoItems ) {

			if(0 == cnt) {
				// タイトル出力
				csvWriter.writeNext( (String[])titleLine.toArray( new String[0] ) );
			}

			// 1.店舗名
			oneLineData.add( srcDto.getOf_name() );

			String receiptNo;
			try {
				receiptNo = srcDto.getOffice_cd().toString() + "-" + srcDto.getSal_term_id() + "-" + srcDto.getSales_no().toString();
			} catch (Exception e) {
				receiptNo = "";
			}

			// レシート番号
			oneLineData.add( receiptNo );
			// 2.会計日時
			oneLineData.add( GrDate.dateToStr(srcDto.getSal_sales_date(), "yyyy/MM/dd HH:mm") + "(" + GrDate.dateToStr(srcDto.getSal_open_date(), "yyyy/MM/dd") + ")" );
			// レジ担当
			oneLineData.add( srcDto.getReg_user_name() );
			// 3.顧客名
			oneLineData.add( srcDto.getKya_name() );

			if (ecSiteAble) {
    			// 送料
    			oneLineData.add( String.valueOf(srcDto.getSalPostage()) );
    			// 手数料
    			oneLineData.add( String.valueOf(srcDto.getSalSettlementFee()) );
			}

			// 4.小計
//			oneLineData.add( String.valueOf(srcDto.getSal_goods_discount_subtotal()) );
			oneLineData.add( String.valueOf(srcDto.getSal_subtotal()) );
			// 5.割引
			oneLineData.add( String.valueOf(srcDto.getSal_discount_all()) );
			// ﾎﾟｲﾝﾄ利用
			oneLineData.add( String.valueOf(srcDto.getSal_use_point()) );
			// 6.売上合計
			List<SalesReportTotalUpDataDto.TaxGroupDataDto> taxGroupItems = srcDto.getTaxGroupDataDtoItems();
			String salesProceedsStr = "";
			for(SalesReportTotalUpDataDto.TaxGroupDataDto taxGroupItem : taxGroupItems) {
				salesProceedsStr += taxGroupItem.getTaxName();
				salesProceedsStr += " ";
				salesProceedsStr += taxGroupItem.getSalesProceeds() + "円";
				salesProceedsStr += "\n";
			}
			salesProceedsStr += "合計";
			salesProceedsStr += " ";
			salesProceedsStr += srcDto.getSal_sale_proceeds() + "円" ;
			salesProceedsStr += "";
			oneLineData.add( salesProceedsStr );
			// 7.内消費税
			String salesTaxStr = "";
			for(SalesReportTotalUpDataDto.TaxGroupDataDto taxGroupItem : taxGroupItems) {
				salesTaxStr += taxGroupItem.getTaxName();
				salesTaxStr += " ";
				salesTaxStr += taxGroupItem.getSalesTax() + "円";
				salesTaxStr += "\n";
			}
			salesTaxStr += "合計";
			salesTaxStr += " ";
			salesTaxStr += srcDto.getSal_consumption_tax() + "円" ;
			salesTaxStr += "";
			oneLineData.add( salesTaxStr );
			// 8.チケット利用
			oneLineData.add( String.valueOf(srcDto.getSal_course_used()) );
			// 月会費利用
			oneLineData.add( String.valueOf(srcDto.getSal_monthly_used()) );
			// 預り金
			oneLineData.add( String.valueOf(srcDto.getSal_deposit()) );
			// 売掛金
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_receivable()) );
			// 9.現金支払
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_cash()) );
			// 10.クレジット支払
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_credit()) );
			// 金券支払
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_ticket()) );
			// チャージ支払
			oneLineData.add( String.valueOf(srcDto.getSal_use_charge()) );
			// 非課税商品券売上
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_taxfree()) );
			// 12.施術担当者
			oneLineData.add( srcDto.getSal_ha_user_name() );
			// 13.施術時間
			oneLineData.add( String.valueOf(srcDto.getSal_working_mins()) );
			// 13.フリー／指名
			oneLineData.add( srcDto.getSal_nominate_flg_name() );

			// CSV出力
			csvWriter.writeNext( (String[])oneLineData.toArray( new String[0] ) );
			oneLineData.clear();


			// 商品ごとデータ出力
			List<SalesReportTotalUpGoodsDto> gdsDtoItems = srcDto.getSalReportTotalUpGoodsDtoItems();
			int gdsDataCnt = gdsDtoItems.size();

			int itemIndex = 0;
			int rowSpan = 0;
			for(SalesReportTotalUpGoodsDto gdsDto : gdsDtoItems) {

				// 会計毎データ分の空白
				oneLineData.add( "" );	//店舗名
				oneLineData.add( "" );	//レシート番号
				oneLineData.add( "" );	//会計日時(売上営業日)
				oneLineData.add( "" );	//レジ担当
				oneLineData.add( "" );	//顧客名

				if (ecSiteAble) {
    				oneLineData.add( "" );	//送料
    				oneLineData.add( "" );	//手数料
				}

				oneLineData.add( "" );	//小計
				oneLineData.add( "" );	//割引
				oneLineData.add( "" );	//ﾎﾟｲﾝﾄ利用
				oneLineData.add( "" );	//売上合計
				oneLineData.add( "" );	//内消費税
				oneLineData.add( "" );	//チケット利用
				oneLineData.add( "" );	//月会費利用
				oneLineData.add( "" );	//預り金
				oneLineData.add( "" );	//売掛金
				oneLineData.add( "" );	//現金支払
				oneLineData.add( "" );	//クレジット支払
				oneLineData.add( "" );	//金券支払
				oneLineData.add( "" );	//チャージ支払
				oneLineData.add( "" );	//非課税商品券売上
				oneLineData.add( "" );	//施術担当者
				oneLineData.add( "" );	//施術時間
				oneLineData.add( "" );	//フリー／指名

				// スペース
				oneLineData.add( "" );	//

				Integer salesDetailsNo = gdsDto.getSales_details_no();
				String sadGoodsName = gdsDto.getSad_goods_name();
				String salesRoundNoCtdName = gdsDto.getSales_round_no_ctd_name();

				if(0 == rowSpan) {
					for(int i=itemIndex+1; i < gdsDataCnt; i++){
						SalesReportTotalUpGoodsDto tmpDto = gdsDtoItems.get(i);
						if(!salesDetailsNo.equals(tmpDto.getSales_details_no()) || !GrStr.compareString(sadGoodsName, tmpDto.getSad_goods_name()) || !GrStr.compareString(salesRoundNoCtdName, tmpDto.getSales_round_no_ctd_name())) {
							break;
						}
						rowSpan++;
					}
					if(0 < rowSpan)
						rowSpan++;

					// 購入商品
					if (gdsDto.getSales_round_no_ctd_name() != null) {
						oneLineData.add( gdsDto.getSad_goods_name() + " " + gdsDto.getSales_round_no_ctd_name());
					} else {
						if (gdsDto.getVatReliefFlag()) {
							oneLineData.add( gdsDto.getSad_goods_name() + "※");
						} else {
							oneLineData.add( gdsDto.getSad_goods_name() );
						}
					}
					// 区分
					oneLineData.add( String.valueOf(gdsDto.getGds_sales_kbn_name()) );
					// 単価
					oneLineData.add( String.valueOf(gdsDto.getSad_goods_price()) );
					// 数量
					oneLineData.add( String.valueOf(gdsDto.getSad_amount()) );
					// 小計
					oneLineData.add( String.valueOf(gdsDto.getSad_goods_total()) );
					// 割引
					oneLineData.add( String.valueOf(gdsDto.getSad_discount()) );
					// 商品売上
					oneLineData.add( String.valueOf(gdsDto.getSad_proceeds()) );
					// チケット
					oneLineData.add( String.valueOf(gdsDto.getSad_course_used()) );
					// 月会費
					oneLineData.add( String.valueOf(gdsDto.getSad_monthly_used()) );
				}
				else {
					// 購入商品
					oneLineData.add( "" );
					// 区分
					oneLineData.add( "" );
					// 単価
					oneLineData.add( "" );
					// 数量
					oneLineData.add( "" );
					// 小計
					oneLineData.add( "" );
					// 割引
					oneLineData.add( "" );
					// 商品売上
					oneLineData.add( "" );
					// チケット
					oneLineData.add( "" );
					// 月会費
					oneLineData.add( "" );
				}

				// 担当名
				oneLineData.add( gdsDto.getSad_ha_user_name() );
				// 施術担当時間
				oneLineData.add( String.valueOf(gdsDto.getSad_working_mins()) );
				// フリー／指名
				oneLineData.add( gdsDto.getSad_nominate_flg_name() );

				// CSV出力
				csvWriter.writeNext( (String[])oneLineData.toArray( new String[0] ) );
				oneLineData.clear();

				if(0 < rowSpan)
					rowSpan--;

				itemIndex++;
			}	// End of for

			cnt++;
		}	// End of for

		// 3行送り
		csvWriter.writeNext( new String[0] );
		csvWriter.writeNext( new String[0] );
		csvWriter.writeNext( new String[0] );

		// 合計値タイトル出力
		csvWriter.writeNext( (String[])totalTitleLine.toArray( new String[0] ) );

		oneLineData.add( "合計" );

		if (ecSiteAble) {
    		// 送料
    		oneLineData.add( String.valueOf(totalReportDto.getSalPostage()) );
    		// 手数料
    		oneLineData.add( String.valueOf(totalReportDto.getSalSettlementFee()) );
		}

		// 商品合計
//		oneLineData.add( String.valueOf(totalReportDto.getSal_goods_discount_subtotal()) );
		oneLineData.add( String.valueOf(totalReportDto.getSal_subtotal()) );
		// 会計割引
		oneLineData.add( String.valueOf(totalReportDto.getSal_discount_all()) );
		// 売上金額
		List<SalesReportTotalUpDataDto.TaxGroupDataDto> taxGroupItems = totalReportDto.getTaxGroupDataDtoItems();
		String totalSalesProceedsStr = "";
		for(SalesReportTotalUpDataDto.TaxGroupDataDto taxGroupItem : taxGroupItems) {
			totalSalesProceedsStr += taxGroupItem.getTaxName();
			totalSalesProceedsStr += " ";
			totalSalesProceedsStr += taxGroupItem.getSalesProceeds() + "円";
			totalSalesProceedsStr += "\n";
		}
		totalSalesProceedsStr += "合計";
		totalSalesProceedsStr += " ";
		totalSalesProceedsStr += totalReportDto.getSal_sale_proceeds() + "円" ;
		totalSalesProceedsStr += "";
		oneLineData.add( totalSalesProceedsStr );
		// 消費税
		String totalSalesTaxStr = "";
		for(SalesReportTotalUpDataDto.TaxGroupDataDto taxGroupItem : taxGroupItems) {
			totalSalesTaxStr += taxGroupItem.getTaxName();
			totalSalesTaxStr += " ";
			totalSalesTaxStr += taxGroupItem.getSalesTax() + "円";
			totalSalesTaxStr += "\n";
		}
		totalSalesTaxStr += "合計";
		totalSalesTaxStr += " ";
		totalSalesTaxStr += totalReportDto.getSal_consumption_tax() + "円" ;
		totalSalesTaxStr += "";
		oneLineData.add( totalSalesTaxStr );
		// コースチケット利用
		oneLineData.add( String.valueOf(totalReportDto.getSal_course_used()) );
		// 月会費
		oneLineData.add( String.valueOf(totalReportDto.getSal_monthly_used()) );
		// 非課税商品券売上
		oneLineData.add( String.valueOf(totalReportDto.getSal_sale_proceeds_taxfree()) );
		// 施術時間
		oneLineData.add( String.valueOf(totalReportDto.getSal_working_mins()) );

		// CSV出力
		csvWriter.writeNext( (String[])oneLineData.toArray( new String[0] ) );
		oneLineData.clear();

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}


	/**
	 * エクスポートするCSVデータ作成(サンパティックLTV対応版)
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param salReportTotalUpDtoItems 集計データ
	 * @param totalReportDto 合計値データ
	 * @throws IOException
	 */
	public void createExportFileLtv(String tmpFolder, boolean ecSiteAble,
			Integer companyCd, Integer tenpoGroupNo, Timestamp startDate, Timestamp endDate, String showAccountReceivable, String salesNo) throws IOException {

		List<SalesReportTotalUpDataDto> salReportTotalUpDtoItems = this.selectSalesReportTotalUpData(companyCd, tenpoGroupNo, startDate, endDate,
				null, null, showAccountReceivable, salesNo);

		SalesReportTotalUpDataDto totalReportDto = this.calcTotalUpData(salReportTotalUpDtoItems);

		// ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		// ディレクトリの作成
		GrFile.makeDirectory(dir);

		// エクスポートCSVファイルライターの生成
		CSVWriter csvWriter = new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		// タイトル
		List<String> titleLine = new ArrayList<String>();
		// 会計ごとタイトル
		titleLine.add( "店舗名" );
		titleLine.add( "レシート番号" );
//		titleLine.add( "会計日時(売上営業日)" );
		titleLine.add( "売上営業日" );
		titleLine.add( "レジ担当" );
		titleLine.add( "顧客名" );
		titleLine.add( "顧客コード" );

		//EC有り
		if (ecSiteAble) {
    		titleLine.add( "送料" );
    		titleLine.add( "手数料" );
		}

		titleLine.add( "小計" );
		titleLine.add( "割引" );
		titleLine.add( "ﾎﾟｲﾝﾄ利用" );
		titleLine.add( "売上合計" );
		titleLine.add( "内消費税" );
		titleLine.add( "コースチケット" );
		titleLine.add( "月会費" );
		titleLine.add( "預り金" );
		titleLine.add( "売掛金" );
		titleLine.add( "現金支払" );
		titleLine.add( "クレジット支払" );
		titleLine.add( "金券支払" );
		titleLine.add( "チャージ支払" );
		titleLine.add( "非課税商品券売上" );
		titleLine.add( "施術担当者" );
		titleLine.add( "施術時間" );
		titleLine.add( "フリー／指名" );

		// 商品ごとタイトル
		titleLine.add( "" );
		titleLine.add( "購入商品" );
		titleLine.add( "区分" );
		titleLine.add( "単価" );
		titleLine.add( "数量" );
		titleLine.add( "小計" );
		titleLine.add( "割引" );
		titleLine.add( "商品売上" );
		titleLine.add( "コースチケット" );
		titleLine.add( "月会費" );
		titleLine.add( "担当名" );
		titleLine.add( "施術担当時間" );
		titleLine.add( "フリー／指名" );

		// 合計値タイトル
		List<String> totalTitleLine = new ArrayList<String>();
		totalTitleLine.add( "" );

		if (ecSiteAble) {
    		totalTitleLine.add( "送料" );
    		totalTitleLine.add( "手数料" );
		}

		totalTitleLine.add( "小計" );
		totalTitleLine.add( "割引" );
		totalTitleLine.add( "売上合計" );
		totalTitleLine.add( "内消費税" );
		totalTitleLine.add( "コースチケット利用" );
		totalTitleLine.add( "月会費利用" );
		totalTitleLine.add( "非課税商品券売上" );
		totalTitleLine.add( "施術時間" );

		// 会計ごとデータ
		List<String>  oneLineData = new ArrayList<String>();

		int cnt = 0;
		for( SalesReportTotalUpDataDto srcDto : salReportTotalUpDtoItems ) {

			if(0 == cnt) {
				// タイトル出力
				csvWriter.writeNext( (String[])titleLine.toArray( new String[0] ) );
			}

			// 1.店舗名
			oneLineData.add( srcDto.getOf_name() );

			String receiptNo;
			try {
				receiptNo = srcDto.getOffice_cd().toString() + "-" + srcDto.getSal_term_id() + "-" + srcDto.getSales_no().toString();
			} catch (Exception e) {
				receiptNo = "";
			}

			// レシート番号
			oneLineData.add( receiptNo );
			// 2.会計日時
//			oneLineData.add( GrDate.dateToStr(srcDto.getSal_sales_date(), "yyyy/MM/dd HH:mm") + "(" + GrDate.dateToStr(srcDto.getSal_open_date(), "yyyy/MM/dd") + ")" );
			oneLineData.add( GrDate.dateToStr(srcDto.getSal_open_date(), "yyyy/MM/dd") );
			// レジ担当
			oneLineData.add( srcDto.getReg_user_name() );
			// 3.顧客名
			oneLineData.add( srcDto.getKya_name() );
			// 3-1. 顧客コード
			KokyakuDto kyaDto = kokyakuDao.selectByCoKyaNo(companyCd, srcDto.getSal_kaiin_no());
			String kokyakuCd = kyaDto != null ? Integer.toString(kyaDto.getKokyakuCd()) : "";
			oneLineData.add( kokyakuCd );

			if (ecSiteAble) {
    			// 送料
    			oneLineData.add( String.valueOf(srcDto.getSalPostage()) );
    			// 手数料
    			oneLineData.add( String.valueOf(srcDto.getSalSettlementFee()) );
			}

			// 4.小計
//			oneLineData.add( String.valueOf(srcDto.getSal_goods_discount_subtotal()) );
			oneLineData.add( String.valueOf(srcDto.getSal_subtotal()) );
			// 5.割引
			oneLineData.add( String.valueOf(srcDto.getSal_discount_all()) );
			// ﾎﾟｲﾝﾄ利用
			oneLineData.add( String.valueOf(srcDto.getSal_use_point()) );
			// 6.売上合計
			List<SalesReportTotalUpDataDto.TaxGroupDataDto> taxGroupItems = srcDto.getTaxGroupDataDtoItems();
			String salesProceedsStr = "";
			for(SalesReportTotalUpDataDto.TaxGroupDataDto taxGroupItem : taxGroupItems) {
				salesProceedsStr += taxGroupItem.getTaxName();
				salesProceedsStr += " ";
				salesProceedsStr += taxGroupItem.getSalesProceeds() + "円";
				salesProceedsStr += "\n";
			}
			salesProceedsStr += "合計";
			salesProceedsStr += " ";
			salesProceedsStr += srcDto.getSal_sale_proceeds() + "円" ;
			salesProceedsStr += "";
			oneLineData.add( salesProceedsStr );
			// 7.内消費税
			String salesTaxStr = "";
			for(SalesReportTotalUpDataDto.TaxGroupDataDto taxGroupItem : taxGroupItems) {
				salesTaxStr += taxGroupItem.getTaxName();
				salesTaxStr += " ";
				salesTaxStr += taxGroupItem.getSalesTax() + "円";
				salesTaxStr += "\n";
			}
			salesTaxStr += "合計";
			salesTaxStr += " ";
			salesTaxStr += srcDto.getSal_consumption_tax() + "円" ;
			salesTaxStr += "";
			oneLineData.add( salesTaxStr );
			// 8.チケット利用
			oneLineData.add( String.valueOf(srcDto.getSal_course_used()) );
			// 月会費利用
			oneLineData.add( String.valueOf(srcDto.getSal_monthly_used()) );
			// 預り金
			oneLineData.add( String.valueOf(srcDto.getSal_deposit()) );
			// 売掛金
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_receivable()) );
			// 9.現金支払
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_cash()) );
			// 10.クレジット支払
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_credit()) );
			// 金券支払
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_ticket()) );
			// チャージ支払
			oneLineData.add( String.valueOf(srcDto.getSal_use_charge()) );
			// 非課税商品券売上
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_taxfree()) );
			// 12.施術担当者
			oneLineData.add( srcDto.getSal_ha_user_name() );
			// 13.施術時間
			oneLineData.add( String.valueOf(srcDto.getSal_working_mins()) );
			// 13.フリー／指名
			oneLineData.add( srcDto.getSal_nominate_flg_name() );

			// CSV出力
			//csvWriter.writeNext( (String[])oneLineData.toArray( new String[0] ) );	//会計毎の行は出力しない
			// サンパティックカスタマイズ start
			List<String> commonParam = new ArrayList<String>();
			commonParam.addAll(oneLineData);	// 会計データの前に共通データを入れる
			// サンパティックカスタマイズ end
			oneLineData.clear();


			// 商品ごとデータ出力
			List<SalesReportTotalUpGoodsDto> gdsDtoItems = srcDto.getSalReportTotalUpGoodsDtoItems();
			int gdsDataCnt = gdsDtoItems.size();

			int itemIndex = 0;
			int rowSpan = 0;
			for(SalesReportTotalUpGoodsDto gdsDto : gdsDtoItems) {
				// サンパティックカスタマイズ start
/*
				// 会計毎データ分の空白
				oneLineData.add( "" );	//店舗名
				oneLineData.add( "" );	//レシート番号
				oneLineData.add( "" );	//会計日時(売上営業日)
				oneLineData.add( "" );	//レジ担当
				oneLineData.add( "" );	//顧客名

				if (ecSiteAble) {
    				oneLineData.add( "" );	//送料
    				oneLineData.add( "" );	//手数料
				}

				oneLineData.add( "" );	//小計
				oneLineData.add( "" );	//割引
				oneLineData.add( "" );	//ﾎﾟｲﾝﾄ利用
				oneLineData.add( "" );	//売上合計
				oneLineData.add( "" );	//内消費税
				oneLineData.add( "" );	//チケット利用
				oneLineData.add( "" );	//預り金
				oneLineData.add( "" );	//売掛金
				oneLineData.add( "" );	//現金支払
				oneLineData.add( "" );	//クレジット支払
				oneLineData.add( "" );	//金券支払
				oneLineData.add( "" );	//チャージ支払
				oneLineData.add( "" );	//非課税商品券売上
				oneLineData.add( "" );	//施術担当者
				oneLineData.add( "" );	//施術時間
				oneLineData.add( "" );	//フリー／指名
*/
				oneLineData.addAll(commonParam);
				// サンパティックカスタマイズ
				// スペース
				oneLineData.add( "" );	//

				Integer salesDetailsNo = gdsDto.getSales_details_no();
				String sadGoodsName = gdsDto.getSad_goods_name();
				String salesRoundNoCtdName = gdsDto.getSales_round_no_ctd_name();

				if(0 == rowSpan) {
					for(int i=itemIndex+1; i < gdsDataCnt; i++){
						SalesReportTotalUpGoodsDto tmpDto = gdsDtoItems.get(i);
						if(!salesDetailsNo.equals(tmpDto.getSales_details_no()) || !GrStr.compareString(sadGoodsName, tmpDto.getSad_goods_name()) || !GrStr.compareString(salesRoundNoCtdName, tmpDto.getSales_round_no_ctd_name())) {
							break;
						}
						rowSpan++;
					}
					if(0 < rowSpan)
						rowSpan++;

					// 購入商品
					if (gdsDto.getSales_round_no_ctd_name() != null) {
						oneLineData.add( gdsDto.getSad_goods_name() + " " + gdsDto.getSales_round_no_ctd_name());
					} else {
						if (gdsDto.getVatReliefFlag()) {
							oneLineData.add( gdsDto.getSad_goods_name() + "※");
						} else {
							oneLineData.add( gdsDto.getSad_goods_name() );
						}
					}
					// 区分
					oneLineData.add( String.valueOf(gdsDto.getGds_sales_kbn_name()) );
					// 単価
					oneLineData.add( String.valueOf(gdsDto.getSad_goods_price()) );
					// 数量
					oneLineData.add( String.valueOf(gdsDto.getSad_amount()) );
					// 小計
					oneLineData.add( String.valueOf(gdsDto.getSad_goods_total()) );
					// 割引
					oneLineData.add( String.valueOf(gdsDto.getSad_discount()) );
					// 商品売上
					oneLineData.add( String.valueOf(gdsDto.getSad_proceeds()) );
					// チケット
					oneLineData.add( String.valueOf(gdsDto.getSad_course_used()) );
					// 月会費 	
					oneLineData.add( String.valueOf(gdsDto.getSad_monthly_used()) );
				}
				else {
					// 購入商品
					oneLineData.add( "" );
					// 区分
					oneLineData.add( "" );
					// 単価
					oneLineData.add( "" );
					// 数量
					oneLineData.add( "" );
					// 小計
					oneLineData.add( "" );
					// 割引
					oneLineData.add( "" );
					// 商品売上
					oneLineData.add( "" );
					// チケット
					oneLineData.add( "" );
					// 月会費
					oneLineData.add( "" );
				}

				// 担当名
				oneLineData.add( gdsDto.getSad_ha_user_name() );
				// 施術担当時間
				oneLineData.add( String.valueOf(gdsDto.getSad_working_mins()) );
				// フリー／指名
				oneLineData.add( gdsDto.getSad_nominate_flg_name() );

				// CSV出力
				csvWriter.writeNext( (String[])oneLineData.toArray( new String[0] ) );
				oneLineData.clear();

				if(0 < rowSpan)
					rowSpan--;

				itemIndex++;
			}	// End of for

			cnt++;
		}	// End of for

//		// 3行送り
//		csvWriter.writeNext( new String[0] );
//		csvWriter.writeNext( new String[0] );
//		csvWriter.writeNext( new String[0] );
//
//		// 合計値タイトル出力
//		csvWriter.writeNext( (String[])totalTitleLine.toArray( new String[0] ) );
//
//		oneLineData.add( "合計" );
//
//		if (ecSiteAble) {
//    		// 送料
//    		oneLineData.add( String.valueOf(totalReportDto.getSalPostage()) );
//    		// 手数料
//    		oneLineData.add( String.valueOf(totalReportDto.getSalSettlementFee()) );
//		}
//
//		// 商品合計
////		oneLineData.add( String.valueOf(totalReportDto.getSal_goods_discount_subtotal()) );
//		oneLineData.add( String.valueOf(totalReportDto.getSal_subtotal()) );
//		// 会計割引
//		oneLineData.add( String.valueOf(totalReportDto.getSal_discount_all()) );
//		// 売上金額
//		List<SalesReportTotalUpDataDto.TaxGroupDataDto> taxGroupItems = totalReportDto.getTaxGroupDataDtoItems();
//		String totalSalesProceedsStr = "";
//		for(SalesReportTotalUpDataDto.TaxGroupDataDto taxGroupItem : taxGroupItems) {
//			totalSalesProceedsStr += taxGroupItem.getTaxName();
//			totalSalesProceedsStr += " ";
//			totalSalesProceedsStr += taxGroupItem.getSalesProceeds() + "円";
//			totalSalesProceedsStr += "\n";
//		}
//		totalSalesProceedsStr += "合計";
//		totalSalesProceedsStr += " ";
//		totalSalesProceedsStr += totalReportDto.getSal_sale_proceeds() + "円" ;
//		totalSalesProceedsStr += "";
//		oneLineData.add( totalSalesProceedsStr );
//		// 消費税
//		String totalSalesTaxStr = "";
//		for(SalesReportTotalUpDataDto.TaxGroupDataDto taxGroupItem : taxGroupItems) {
//			totalSalesTaxStr += taxGroupItem.getTaxName();
//			totalSalesTaxStr += " ";
//			totalSalesTaxStr += taxGroupItem.getSalesTax() + "円";
//			totalSalesTaxStr += "\n";
//		}
//		totalSalesTaxStr += "合計";
//		totalSalesTaxStr += " ";
//		totalSalesTaxStr += totalReportDto.getSal_consumption_tax() + "円" ;
//		totalSalesTaxStr += "";
//		oneLineData.add( totalSalesTaxStr );
//		// コースチケット利用
//		oneLineData.add( String.valueOf(totalReportDto.getSal_course_used()) );
//		// 非課税商品券売上
//		oneLineData.add( String.valueOf(totalReportDto.getSal_sale_proceeds_taxfree()) );
//		// 施術時間
//		oneLineData.add( String.valueOf(totalReportDto.getSal_working_mins()) );
//
//		// CSV出力
//		csvWriter.writeNext( (String[])oneLineData.toArray( new String[0] ) );
//		oneLineData.clear();

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

	/**
	 * エクスポートするCSVデータ作成(シナジージャパンカスタマイズ)
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param salReportTotalUpDtoItems 集計データ
	 * @param totalReportDto 合計値データ
	 * @throws IOException
	 */
	public void createExportFileSynergyJapan(String tmpFolder, boolean ecSiteAble,
			Integer companyCd, Integer tenpoGroupNo, Timestamp startDate, Timestamp endDate, String showAccountReceivable, String salesNo) throws IOException {

		List<SalesReportTotalUpDataDto> salReportTotalUpDtoItems = this.selectSalesReportTotalUpData(companyCd, tenpoGroupNo, startDate, endDate,
				null, null, showAccountReceivable, salesNo);

		//売上ごとの最終来院日取得
		List<SalesDto> lastOpenDateList = this.salesDao.selectLastOpenDate(companyCd, tenpoGroupNo, startDate, endDate);

		List<String> kyaKaiinNoList = new ArrayList<String>(salReportTotalUpDtoItems.size());
		for (SalesReportTotalUpDataDto srcDto : salReportTotalUpDtoItems ) {
			if (!kyaKaiinNoList.contains(srcDto.getSal_kaiin_no())) {
				kyaKaiinNoList.add(srcDto.getSal_kaiin_no());
			}
		}
		List<KokyakuDto> kokyakuDtoList = kokyakuDao.selectBySalKaiinNoList(companyCd, kyaKaiinNoList);
		HashMap<String, KokyakuDto> kokyakuDtoMap = new HashMap<String, KokyakuDto>();
		for (KokyakuDto ko : kokyakuDtoList) {
			kokyakuDtoMap.put(ko.getKyaKaiinNo(), ko);
		}
		List<SalesDto> onePrevSalesList = this.salesDao.selectOnePreviousSales2(companyCd, kyaKaiinNoList, isDbVerUnder9());
		// 売上データは店舗毎のデータになるので、会員番号とDtoListのMapに詰める
		// データを使うときにリストから店舗コードで該当レコードを探す
		HashMap<String, List<SalesDto>> onePrevSalesMap = new HashMap<String, List<SalesDto>>();
		for (SalesDto sa : lastOpenDateList) {
			List<SalesDto> sl = null;
			String skn = sa.getSalKaiinNo();
			if (onePrevSalesMap.containsKey(skn)) {
				sl = onePrevSalesMap.get(skn);
			} else {
				sl = new ArrayList<SalesDto>();
				onePrevSalesMap.put(skn, sl);
			}
			sl.add(sa);
		}

		// ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		// ディレクトリの作成
		GrFile.makeDirectory(dir);

		// エクスポートCSVファイルライターの生成
		CSVWriter csvWriter = new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		// タイトル
		List<String> titleLine = new ArrayList<String>();
		// 会計ごとタイトル
		titleLine.add( "店舗名" );
		titleLine.add( "レシート番号" );
		titleLine.add( "売上営業日" );
		titleLine.add( "時間" );
		titleLine.add( "レジ担当" );
		titleLine.add( "顧客名" );
		titleLine.add( "顧客コード" );
		titleLine.add( "初回来院日" );
		titleLine.add( "最終来院日" );

		//EC有り
//		if (ecSiteAble) {
//    		titleLine.add( "送料" );
//    		titleLine.add( "手数料" );
//		}

		titleLine.add( "小計" );
		titleLine.add( "割引" );
		titleLine.add( "ポイント利用" );
		titleLine.add( "売上合計" );
		titleLine.add( "内消費税(10%)" );
		titleLine.add( "内消費税(8%)" );
		titleLine.add( "内消費税(0%)" );
		titleLine.add( "コースチケット" );
		titleLine.add( "月会費" );
		titleLine.add( "預り金" );
		titleLine.add( "売掛金" );
		titleLine.add( "現金支払" );
		titleLine.add( "クレジット支払" );
		titleLine.add( "金券支払" );
		titleLine.add( "チャージ支払" );
		titleLine.add( "非課税商品券売上" );
		titleLine.add( "施術担当者" );
		titleLine.add( "施術時間" );
		titleLine.add( "フリー／指名" );

		// 商品ごとタイトル
		titleLine.add( "購入商品" );
		titleLine.add( "区分" );
		titleLine.add( "単価" );
		titleLine.add( "数量" );
		titleLine.add( "小計" );
		titleLine.add( "割引" );
		titleLine.add( "商品売上" );
		titleLine.add( "コースチケット" );
		titleLine.add( "月会費" );
		titleLine.add( "担当名" );
		titleLine.add( "施術担当時間" );
		titleLine.add( "フリー／指名" );

		// 会計ごとデータ
		List<String>  oneLineData = new ArrayList<String>();

		int cnt = 0;
		for( SalesReportTotalUpDataDto srcDto : salReportTotalUpDtoItems ) {

			if(0 == cnt) {
				// タイトル出力
				csvWriter.writeNext( (String[])titleLine.toArray( new String[0] ) );
			}

			// 1.店舗名
			oneLineData.add( srcDto.getOf_name() );

			// レシート番号
			String receiptNo;
			try {
				receiptNo = srcDto.getOffice_cd().toString() + "-" + srcDto.getSal_term_id() + "-" + srcDto.getSales_no().toString();
			} catch (Exception e) {
				receiptNo = "";
			}
			oneLineData.add( receiptNo );
			// 2.会計日
			oneLineData.add( GrDate.dateToStr(srcDto.getSal_open_date(), "yyyy/MM/dd") );
			// 会計時間
			oneLineData.add( GrDate.dateToStr(srcDto.getSal_sales_date(), "HH:mm") );
			// レジ担当
			oneLineData.add( srcDto.getReg_user_name() );
			// 3.顧客名
			oneLineData.add( srcDto.getKya_name() );
			// 3-1. 顧客コード
			KokyakuDto kyaDto = kokyakuDtoMap.get(srcDto.getSal_kaiin_no());
			String kokyakuCd = null;
			kokyakuCd = null != kyaDto ? kyaDto.getKokyakuCd().toString() : "";
			oneLineData.add( kokyakuCd );
			// 初回来院日
			Date fvOpenDate = srcDto.getFv_open_date();
			String fvOpenDateStr = null != fvOpenDate ? GrDate.dateToStr(fvOpenDate, "yyyy/MM/dd") : "";
			oneLineData.add( fvOpenDateStr );
			// 最終来院日(最新の1つ前の来院日)
			List<SalesDto> salDtoList = onePrevSalesMap.get(srcDto.getSal_kaiin_no());
			SalesDto salDto = null;
			if (null != salDtoList) {
				for (SalesDto sd : salDtoList) {
					if (srcDto.getSal_group_sales_no() != null) {
						if (sd.getCompanyCd().equals(srcDto.getCompany_cd()) && sd.getOfficeCd().equals(srcDto.getOffice_cd()) &&
								sd.getSalTermId().equals(srcDto.getSal_term_id()) && sd.getSalGroupNo().equals(srcDto.getSalGroupNo())
						) {
							salDto = sd;
							break;
						}
					}
					if (sd.getCompanyCd().equals(srcDto.getCompany_cd()) && sd.getOfficeCd().equals(srcDto.getOffice_cd()) &&
							sd.getSalTermId().equals(srcDto.getSal_term_id()) && sd.getSalesNo().equals(srcDto.getSales_no())
					) {
						salDto = sd;
						break;
					}
				}
			}
			String kyaOnePreviousPurchaseDate2 = null != salDto ? GrDate.dateToStr(salDto.getSalOpenDate(), "yyyy/MM/dd") : "";
			oneLineData.add( kyaOnePreviousPurchaseDate2 );

//			if (ecSiteAble) {
//    			// 送料
//    			oneLineData.add( String.valueOf(srcDto.getSalPostage()) );
//    			// 手数料
//    			oneLineData.add( String.valueOf(srcDto.getSalSettlementFee()) );
//			}

			// 4.小計
			oneLineData.add( String.valueOf(srcDto.getSal_subtotal()) );
			// 5.割引
			oneLineData.add( String.valueOf(srcDto.getSal_discount_all()) );
			// ﾎﾟｲﾝﾄ利用
			oneLineData.add( String.valueOf(srcDto.getSal_use_point()) );
			// 6.売上合計
			oneLineData.add( srcDto.getSal_sale_proceeds().toString() );
			// 7.内消費税(10%/8%/0%)
			// 税率を決め打つのは筋がよくないが今回は実装に時間を割けないのでやむなしとする
			List<SalesReportTotalUpDataDto.TaxGroupDataDto> taxGroupItems = srcDto.getTaxGroupDataDtoItems();
			Integer salesTax_10 = 0;
			Integer salesTax_8 = 0;
			Integer salesTax_0 = 0;
			for(SalesReportTotalUpDataDto.TaxGroupDataDto taxGroupItem : taxGroupItems) {
				String taxRate = taxGroupItem.getTaxRate().toString();
				if ("10.0".equals(taxRate)) {
					salesTax_10 += taxGroupItem.getSalesTax().intValue();
				} else if ("8.0".equals(taxRate)) {
					salesTax_8 += taxGroupItem.getSalesTax().intValue();
				} else if ("0.0".equals(taxRate)) {
					salesTax_0 += taxGroupItem.getSalesTax().intValue();
				} else {
					// skip
				}
			}
			oneLineData.add( salesTax_10.toString() );
			oneLineData.add( salesTax_8.toString() );
			oneLineData.add( salesTax_0.toString() );
			// 8.チケット利用
			oneLineData.add( String.valueOf(srcDto.getSal_course_used()) );
			// 月会費利用
			oneLineData.add( String.valueOf(srcDto.getSal_monthly_used()) );
			// 預り金
			oneLineData.add( String.valueOf(srcDto.getSal_deposit()) );
			// 売掛金
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_receivable()) );
			// 9.現金支払
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_cash()) );
			// 10.クレジット支払
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_credit()) );
			// 金券支払
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_ticket()) );
			// チャージ支払
			oneLineData.add( String.valueOf(srcDto.getSal_use_charge()) );
			// 非課税商品券売上
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_taxfree()) );
			// 12.施術担当者
			oneLineData.add( srcDto.getSal_ha_user_name() );
			// 13.施術時間
			oneLineData.add( String.valueOf(srcDto.getSal_working_mins()) );
			// 13.フリー／指名
			oneLineData.add( srcDto.getSal_nominate_flg_name() );

			// CSV出力
			List<String> commonParam = new ArrayList<String>();
			commonParam.addAll(oneLineData);	// 会計データの前に共通データを入れる
			oneLineData.clear();


			// 商品ごとデータ出力
			List<SalesReportTotalUpGoodsDto> gdsDtoItems = srcDto.getSalReportTotalUpGoodsDtoItems();
			int gdsDataCnt = gdsDtoItems.size();

			int itemIndex = 0;
			int rowSpan = 0;
			for(SalesReportTotalUpGoodsDto gdsDto : gdsDtoItems) {
				oneLineData.addAll(commonParam);

				Integer salesDetailsNo = gdsDto.getSales_details_no();
				String sadGoodsName = gdsDto.getSad_goods_name();
				String salesRoundNoCtdName = gdsDto.getSales_round_no_ctd_name();

				if(0 == rowSpan) {
					for(int i=itemIndex+1; i < gdsDataCnt; i++){
						SalesReportTotalUpGoodsDto tmpDto = gdsDtoItems.get(i);
						if(!salesDetailsNo.equals(tmpDto.getSales_details_no()) || !GrStr.compareString(sadGoodsName, tmpDto.getSad_goods_name()) || !GrStr.compareString(salesRoundNoCtdName, tmpDto.getSales_round_no_ctd_name())) {
							break;
						}
						rowSpan++;
					}
					if(0 < rowSpan)
						rowSpan++;

					// 購入商品
					if (gdsDto.getSales_round_no_ctd_name() != null) {
						oneLineData.add( gdsDto.getSad_goods_name() + " " + gdsDto.getSales_round_no_ctd_name());
					} else {
						if (gdsDto.getVatReliefFlag()) {
							oneLineData.add( gdsDto.getSad_goods_name() + "※");
						} else {
							oneLineData.add( gdsDto.getSad_goods_name() );
						}
					}
					// 区分
					oneLineData.add( String.valueOf(gdsDto.getGds_sales_kbn_name()) );
					// 単価
					oneLineData.add( String.valueOf(gdsDto.getSad_goods_price()) );
					// 数量
					oneLineData.add( String.valueOf(gdsDto.getSad_amount()) );
					// 小計
					oneLineData.add( String.valueOf(gdsDto.getSad_goods_total()) );
					// 割引
					oneLineData.add( String.valueOf(gdsDto.getSad_discount()) );
					// 商品売上
					oneLineData.add( String.valueOf(gdsDto.getSad_proceeds()) );
					// チケット
					oneLineData.add( String.valueOf(gdsDto.getSad_course_used()) );
					// 月会費
					oneLineData.add( String.valueOf(gdsDto.getSad_monthly_used()) );
				}
				else {
					// 購入商品
					oneLineData.add( "" );
					// 区分
					oneLineData.add( "" );
					// 単価
					oneLineData.add( "" );
					// 数量
					oneLineData.add( "" );
					// 小計
					oneLineData.add( "" );
					// 割引
					oneLineData.add( "" );
					// 商品売上
					oneLineData.add( "" );
					// チケット
					oneLineData.add( "" );
					// 月会費
					oneLineData.add( "" );
				}

				// 担当名
				oneLineData.add( gdsDto.getSad_ha_user_name() );
				// 施術担当時間
				oneLineData.add( String.valueOf(gdsDto.getSad_working_mins()) );
				// フリー／指名
				oneLineData.add( gdsDto.getSad_nominate_flg_name() );

				// CSV出力
				csvWriter.writeNext( (String[])oneLineData.toArray( new String[0] ) );
				oneLineData.clear();

				if(0 < rowSpan)
					rowSpan--;

				itemIndex++;
			}	// End of for

			cnt++;
		}	// End of for

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

	/**
	 * エクスポートするCSVデータ作成(ベンチャーバンク対応版)
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param salReportTotalUpDtoItems 集計データ
	 * @param totalReportDto 合計値データ
	 * @throws IOException
	 */
	public void createExportFileVentureBank(String tmpFolder, boolean ecSiteAble,
			Integer companyCd, Integer tenpoGroupNo, Timestamp startDate, Timestamp endDate, String showAccountReceivable, String salesNo) throws IOException {

		List<SalesReportTotalUpDataDto> salReportTotalUpDtoItems = this.selectSalesReportTotalUpData(companyCd, tenpoGroupNo, startDate, endDate,
				null, null, showAccountReceivable, salesNo);

		SalesReportTotalUpDataDto totalReportDto = this.calcTotalUpData(salReportTotalUpDtoItems);

		// ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		// ディレクトリの作成
		GrFile.makeDirectory(dir);

		// エクスポートCSVファイルライターの生成
		CSVWriter csvWriter = new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		// タイトル
		List<String> titleLine = new ArrayList<String>();
		// 会計ごとタイトル
		titleLine.add( "店舗名" );
		titleLine.add( "レシート番号" );
		titleLine.add( "会計日時(売上営業日)" );
		titleLine.add( "レジ担当" );
		titleLine.add( "顧客名" );

		//EC有り
		if (ecSiteAble) {
    		titleLine.add( "送料" );
    		titleLine.add( "手数料" );
		}

		titleLine.add( "小計" );
		titleLine.add( "割引" );
		titleLine.add( "ﾎﾟｲﾝﾄ利用" );
		titleLine.add( "売上合計" );
		titleLine.add( "内消費税" );
		titleLine.add( "コースチケット" );
		titleLine.add( "月会費" );
		titleLine.add( "預り金" );
		titleLine.add( "売掛金" );
		titleLine.add( "現金支払" );
		titleLine.add( "クレジット支払" );
		titleLine.add( "金券支払" );
		titleLine.add( "チャージ支払" );
		titleLine.add( "非課税商品券売上" );
		titleLine.add( "施術担当者" );
		titleLine.add( "施術時間" );
		titleLine.add( "フリー／指名" );

		// 商品ごとタイトル
		titleLine.add( "明細番号" );
		titleLine.add( "会員番号" );
		titleLine.add( "商品コード" );
		titleLine.add( "購入商品" );
		titleLine.add( "区分" );
		titleLine.add( "単価" );
		titleLine.add( "数量" );
		titleLine.add( "小計" );
		titleLine.add( "割引" );
		titleLine.add( "商品売上" );
		titleLine.add( "コースチケット" );
		titleLine.add( "月会費" );
		titleLine.add( "担当名" );
		titleLine.add( "施術担当時間" );
		titleLine.add( "フリー／指名" );

		// 合計値タイトル
		List<String> totalTitleLine = new ArrayList<String>();
		totalTitleLine.add( "" );

		if (ecSiteAble) {
    		totalTitleLine.add( "送料" );
    		totalTitleLine.add( "手数料" );
		}

		totalTitleLine.add( "小計" );
		totalTitleLine.add( "割引" );
		totalTitleLine.add( "売上合計" );
		totalTitleLine.add( "内消費税" );
		totalTitleLine.add( "コースチケット利用" );
		totalTitleLine.add( "月会費利用" );
		totalTitleLine.add( "非課税商品券売上" );
		totalTitleLine.add( "施術時間" );

		// 会計ごとデータ
		List<String>  oneLineData = new ArrayList<String>();

		int cnt = 0;
		for( SalesReportTotalUpDataDto srcDto : salReportTotalUpDtoItems ) {

			if(0 == cnt) {
				// タイトル出力
				csvWriter.writeNext( (String[])titleLine.toArray( new String[0] ) );
			}

			// 1.店舗名
			oneLineData.add( srcDto.getOf_name() );

			String receiptNo;
			try {
				receiptNo = srcDto.getOffice_cd().toString() + "-" + srcDto.getSal_term_id() + "-" + srcDto.getSales_no().toString();
			} catch (Exception e) {
				receiptNo = "";
			}

			// レシート番号
			oneLineData.add( receiptNo );
			// 2.会計日時
			oneLineData.add( GrDate.dateToStr(srcDto.getSal_sales_date(), "yyyy/MM/dd HH:mm") + "(" + GrDate.dateToStr(srcDto.getSal_open_date(), "yyyy/MM/dd") + ")" );
			// レジ担当
			oneLineData.add( srcDto.getReg_user_name() );
			// 3.顧客名
			oneLineData.add( srcDto.getKya_name() );

			if (ecSiteAble) {
    			// 送料
    			oneLineData.add( String.valueOf(srcDto.getSalPostage()) );
    			// 手数料
    			oneLineData.add( String.valueOf(srcDto.getSalSettlementFee()) );
			}

			// 4.小計
			oneLineData.add( String.valueOf(srcDto.getSal_subtotal()) );
			// 5.割引
			oneLineData.add( String.valueOf(srcDto.getSal_discount_all()) );
			// ﾎﾟｲﾝﾄ利用
			oneLineData.add( String.valueOf(srcDto.getSal_use_point()) );
			// 6.売上合計
			List<SalesReportTotalUpDataDto.TaxGroupDataDto> taxGroupItems = srcDto.getTaxGroupDataDtoItems();
			String salesProceedsStr = "";
			for(SalesReportTotalUpDataDto.TaxGroupDataDto taxGroupItem : taxGroupItems) {
				salesProceedsStr += taxGroupItem.getTaxName();
				salesProceedsStr += " ";
				salesProceedsStr += taxGroupItem.getSalesProceeds() + "円";
				salesProceedsStr += " ";
			}
			salesProceedsStr += "合計";
			salesProceedsStr += " ";
			salesProceedsStr += srcDto.getSal_sale_proceeds() + "円" ;
			salesProceedsStr += "";
			oneLineData.add( salesProceedsStr );
			// 7.内消費税
			String salesTaxStr = "";
			for(SalesReportTotalUpDataDto.TaxGroupDataDto taxGroupItem : taxGroupItems) {
				salesTaxStr += taxGroupItem.getTaxName();
				salesTaxStr += " ";
				salesTaxStr += taxGroupItem.getSalesTax() + "円";
				salesTaxStr += " ";
			}
			salesTaxStr += "合計";
			salesTaxStr += " ";
			salesTaxStr += srcDto.getSal_consumption_tax() + "円" ;
			salesTaxStr += "";
			oneLineData.add( salesTaxStr );
			// 8.チケット利用
			oneLineData.add( String.valueOf(srcDto.getSal_course_used()) );
			// 月会費利用
			oneLineData.add( String.valueOf(srcDto.getSal_monthly_used()) );
			// 預り金
			oneLineData.add( String.valueOf(srcDto.getSal_deposit()) );
			// 売掛金
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_receivable()) );
			// 9.現金支払
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_cash()) );
			// 10.クレジット支払
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_credit()) );
			// 金券支払
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_ticket()) );
			// チャージ支払
			oneLineData.add( String.valueOf(srcDto.getSal_use_charge()) );
			// 非課税商品券売上
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds_taxfree()) );
			// 12.施術担当者
			oneLineData.add( srcDto.getSal_ha_user_name() );
			// 13.施術時間
			oneLineData.add( String.valueOf(srcDto.getSal_working_mins()) );
			// 13.フリー／指名
			oneLineData.add( srcDto.getSal_nominate_flg_name() );

			List<String> commonParam = new ArrayList<String>();
			commonParam.addAll(oneLineData);	// 会計データの前に共通データを入れる
			oneLineData.clear();


			// 商品ごとデータ出力
			List<SalesReportTotalUpGoodsDto> gdsDtoItems = srcDto.getSalReportTotalUpGoodsDtoItems();
			int gdsDataCnt = gdsDtoItems.size();

			int itemIndex = 0;
			int rowSpan = 0;
			if (gdsDataCnt == 0) {
				// 会計詳細が0行のデータは空データを挿入する
				oneLineData.addAll(commonParam);
				// 明細番号
				oneLineData.add( "1" );
				// 会員番号
				oneLineData.add( srcDto.getKya_public_kaiin_no() );
				// 商品コード
				oneLineData.add( "" );	// 明細がない＝商品を買い上げたわけではない ので商品コードは入らない
				// 購入商品
				oneLineData.add( "" );
				// 区分
				oneLineData.add( "" );
				// 単価
				oneLineData.add( "" );
				// 数量
				oneLineData.add( "" );
				// 小計
				oneLineData.add( "" );
				// 割引
				oneLineData.add( "" );
				// 商品売上
				oneLineData.add( "" );
				// コースチケット
				oneLineData.add( "" );
				// 月会費
				oneLineData.add( "" );
				// 担当名
				oneLineData.add( "" );
				// 施術担当時間
				oneLineData.add( "" );
				// フリー／指名
				oneLineData.add( "" );

				// CSV出力
				csvWriter.writeNext( (String[])oneLineData.toArray( new String[0] ) );
				oneLineData.clear();

				// gdsDtoItems が0件なのでforループには入らない
			}
			else {
				for(SalesReportTotalUpGoodsDto gdsDto : gdsDtoItems) {
					oneLineData.addAll(commonParam);

					Integer salesDetailsNo = gdsDto.getSales_details_no();
					String sadGoodsName = gdsDto.getSad_goods_name();
					String salesRoundNoCtdName = gdsDto.getSales_round_no_ctd_name();

					for(int i=itemIndex+1; i < gdsDataCnt; i++){
						SalesReportTotalUpGoodsDto tmpDto = gdsDtoItems.get(i);
						if(!salesDetailsNo.equals(tmpDto.getSales_details_no()) || !GrStr.compareString(sadGoodsName, tmpDto.getSad_goods_name()) || !GrStr.compareString(salesRoundNoCtdName, tmpDto.getSales_round_no_ctd_name())) {
							break;
						}
						rowSpan++;
					}
					if(0 < rowSpan)
						rowSpan++;

					// 明細番号
					oneLineData.add( String.valueOf(gdsDto.getMeisaiBango()) );
					// 会員番号
					oneLineData.add( srcDto.getKya_public_kaiin_no() );
					// 商品コード
					oneLineData.add( gdsDto.getGds_public_goods_cd());
					// 購入商品
					if (gdsDto.getSales_round_no_ctd_name() != null) {
						oneLineData.add( gdsDto.getSad_goods_name() + " " + gdsDto.getSales_round_no_ctd_name());
					} else {
						if (gdsDto.getVatReliefFlag()) {
							oneLineData.add( gdsDto.getSad_goods_name() + "※");
						} else {
							oneLineData.add( gdsDto.getSad_goods_name() );
						}
					}
					// 区分
					oneLineData.add( String.valueOf(gdsDto.getGds_sales_kbn_name()) );
					// 単価
					oneLineData.add( String.valueOf(gdsDto.getSad_goods_price()) );
					// 数量
					oneLineData.add( String.valueOf(gdsDto.getSad_amount()) );
					// 小計
					oneLineData.add( String.valueOf(gdsDto.getSad_goods_total()) );
					// 割引
					oneLineData.add( String.valueOf(gdsDto.getSad_discount()) );
					// 商品売上
					oneLineData.add( String.valueOf(gdsDto.getSad_proceeds()) );
					// チケット
					oneLineData.add( String.valueOf(gdsDto.getSad_course_used()) );
					// 月会費
					oneLineData.add( String.valueOf(gdsDto.getSad_monthly_used()) );

					// 担当名
					oneLineData.add( gdsDto.getSad_ha_user_name() );
					// 施術担当時間
					oneLineData.add( String.valueOf(gdsDto.getSad_working_mins()) );
					// フリー／指名
					oneLineData.add( gdsDto.getSad_nominate_flg_name() );

					// CSV出力
					csvWriter.writeNext( (String[])oneLineData.toArray( new String[0] ) );
					oneLineData.clear();

					if(0 < rowSpan)
						rowSpan--;

					itemIndex++;
				}	// End of for
			}	// End if

			cnt++;
		}	// End of for

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

	/**
	 * 組客会計
	 * @return
	 */
	public boolean isSalesKumikyaku(SalesReportTotalUpDataDto salesReportTotalUpDataDto) {

		if (!GrStr.isBlank(salesReportTotalUpDataDto.getSalKumikyakuPayerKaiinNo())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 合算会計
	 *
	 * @return
	 */
	public boolean isSalesCombine(SalesReportTotalUpDataDto salesReportTotalUpDataDto) {

		if ((salesReportTotalUpDataDto.getSalCombineAddCount() != null && salesReportTotalUpDataDto.getSalCombineAddCount() > 0) ||
				(salesReportTotalUpDataDto.getSalCombineRenewCount() != null && salesReportTotalUpDataDto.getSalCombineRenewCount() > 0) ||
				(salesReportTotalUpDataDto.getRsvSalesCombineCnt() != null && salesReportTotalUpDataDto.getRsvSalesCombineCnt() > 0)) {
			return true;
		} else {
			return false;
		}
	}


	/**
	 * 返品
	 *
	 * @param salReturnedResheetNo
	 * @param cancelSalesCourseTicketsNo
	 * @param cancelSalesChargeTicketsNo
	 * @return
	 */
	public boolean isReturnedSales(SalesReportTotalUpDataDto salesReportTotalUpDataDto) {

		if (salesReportTotalUpDataDto.getSalReturnedResheetNo() != null && salesReportTotalUpDataDto.getSalReturnedResheetNo() > 0) {

			//コースチケット解約なら返品では無い
    		if (salesReportTotalUpDataDto.getCancelSalesCourseTicketsNo() != null || salesReportTotalUpDataDto.getCancelSalesChargeTicketsNo() != null) {
    			return false;
    		} else {
    			return true;
    		}
		} else {
			return false;
		}
	}

	/**
	 * コースチケット解約
	 *
	 * @param salReturnedResheetNo
	 * @param cancelSalesCourseTicketsNo
	 * @return
	 */
	public boolean isCancelCourseTicketsSales(SalesReportTotalUpDataDto salesReportTotalUpDataDto) {

		if (salesReportTotalUpDataDto.getSalReturnedResheetNo() != null && salesReportTotalUpDataDto.getSalReturnedResheetNo() > 0 && salesReportTotalUpDataDto.getCancelSalesCourseTicketsNo() != null) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * チャージチケット解約
	 *
	 * @param salReturnedResheetNo
	 * @param cancelSalesCourseTicketsNo
	 * @return
	 */
	public boolean isCancelChargeTicketsSales(SalesReportTotalUpDataDto salesReportTotalUpDataDto) {

		if (salesReportTotalUpDataDto.getSalReturnedResheetNo() != null && salesReportTotalUpDataDto.getSalReturnedResheetNo() > 0 && salesReportTotalUpDataDto.getCancelSalesChargeTicketsNo() != null) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * 返品レシート番号
	 *
	 * @return
	 */
	public String getReturnedSalesResheetNo(SalesReportTotalUpDataDto salesReportTotalUpDataDto) {

		return salesReportTotalUpDataDto.getSalReturnedOfficeCd() + "-" +
		salesReportTotalUpDataDto.getSalReturnedTermId() + "-" +
		salesReportTotalUpDataDto.getSalReturnedResheetNo();
	}

	/**
	 * 売掛金入金
	 *
	 * @param salesReportTotalUpDataDto
	 * @return
	 */
	public boolean isAccountsReceivable(SalesReportTotalUpDataDto salesReportTotalUpDataDto) {

		if (salesReportTotalUpDataDto.getAccountsReceivableResheetNo() != null) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * 売掛金レシート番号
	 * @param salesReportTotalUpDataDto
	 * @return
	 */
	public String getAccountsReceivableResheetNo(SalesReportTotalUpDataDto salesReportTotalUpDataDto) {
		return salesReportTotalUpDataDto.getAccountsReceivableResheetNo();
	}
}

