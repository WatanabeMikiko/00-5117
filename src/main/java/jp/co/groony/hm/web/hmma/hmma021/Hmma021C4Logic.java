/**
 * 売上管理
 * 店舗-割引 ロジック
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.sql.Timestamp;
import java.text.NumberFormat;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesDiscountTicketDailySummaryDao;
import jp.co.groony.hm.dao.SalesReportDiscountDao;
import jp.co.groony.hm.dao.SalesSpecialDiscountDailySummaryDao;
import jp.co.groony.hm.dto.DiscountTicketDto;
import jp.co.groony.hm.dto.SalesDailySummaryDto;
import jp.co.groony.hm.dto.SalesDiscountTicketDailySummaryDto;
import jp.co.groony.hm.dto.SalesReportDiscountDto;
import jp.co.groony.hm.dto.SalesReportDiscountGoodsDto;
import jp.co.groony.hm.dto.SalesReportDiscountTicketGoodsDto;
import jp.co.groony.hm.dto.SalesReportDiscountTicketTotalDto;
import jp.co.groony.hm.dto.SalesReportDiscountTotalDto;
import jp.co.groony.hm.dto.SalesSpecialDiscountDailySummaryDto;
import jp.co.groony.hm.dto.SpecialDiscountDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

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

/**
 * 店舗-割引 ロジック
 *
 * @author abe
 */
public class Hmma021C4Logic extends Hmma021Logic {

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
	 * 店舗、担当ごと割引帳票出力用 Dao
	 */
	public SalesReportDiscountDao salesReportDiscountDao;

	/**
	 * 日別特別割引集計Dao
	 */
	public SalesSpecialDiscountDailySummaryDao salesSpecialDiscountDailySummaryDao;

	/**
	 * 日別割引券割引集計Dao
	 */
	public SalesDiscountTicketDailySummaryDao salesDiscountTicketDailySummaryDao;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 店舗ごと日別 割引 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 割引金額
	 */
	public SalesReportDiscountDto selectSalesDiscountDays( Integer companyCd, Integer officeCd, Timestamp date) {

		SalesReportDiscountDto salesReportDiscountDto = new SalesReportDiscountDto();

		SalesDailySummaryDto salesDailySummaryDto = this.salesDailySummaryDao.selectByPKey(companyCd, officeCd, GrDate.timestampToStr(date, "yyyyMMdd"));

		if(salesDailySummaryDto != null){
			salesReportDiscountDto.setDiscount_all(salesDailySummaryDto.getDiscountAll());
			salesReportDiscountDto.setTotal_head(salesDailySummaryDto.getDiscountAllCount());
			salesReportDiscountDto.setDiscount_tech(salesDailySummaryDto.getTechDiscount());
			salesReportDiscountDto.setDiscount_sell(salesDailySummaryDto.getStoreSellDiscount());
			salesReportDiscountDto.setDiscount_ticket(salesDailySummaryDto.getTicketDiscount());
			salesReportDiscountDto.setDiscount_total(salesDailySummaryDto.getDiscount());
			salesReportDiscountDto.setDiscount_coupon_tech(salesDailySummaryDto.getTechDiscountCoupon());
			salesReportDiscountDto.setDiscount_coupon_sell(salesDailySummaryDto.getStoreSellDiscountCoupon());
			salesReportDiscountDto.setDiscount_coupon_ticket(salesDailySummaryDto.getTicketDiscountCoupon());
			salesReportDiscountDto.setCoupon_total(salesDailySummaryDto.getDiscountCoupon());
			salesReportDiscountDto.setUse_point(salesDailySummaryDto.getDiscountPoint());
			salesReportDiscountDto.setDiscount_company(salesDailySummaryDto.getDiscountCompany());
			salesReportDiscountDto.setDiscount_kokyaku_mileage(salesDailySummaryDto.getDiscountKokyakuMileage());
		}else{
			salesReportDiscountDto.setDiscount_all(0L);
			salesReportDiscountDto.setTotal_head(0L);
			salesReportDiscountDto.setDiscount_tech(0L);
			salesReportDiscountDto.setDiscount_sell(0L);
			salesReportDiscountDto.setDiscount_ticket(0L);
			salesReportDiscountDto.setDiscount_total(0L);
			salesReportDiscountDto.setDiscount_coupon_tech(0L);
			salesReportDiscountDto.setDiscount_coupon_sell(0L);
			salesReportDiscountDto.setDiscount_coupon_ticket(0L);
			salesReportDiscountDto.setCoupon_total(0L);
			salesReportDiscountDto.setUse_point(0L);
			salesReportDiscountDto.setDiscount_company(0L);
			salesReportDiscountDto.setDiscount_kokyaku_mileage(0L);
		}

		// このページで「一般割引 合計割引」は合計割引のみに限定する（通常は一般割引の合計が入ってる）
		salesReportDiscountDto.setDiscount_total(
				salesReportDiscountDto.getDiscount_total()
				- salesReportDiscountDto.getDiscount_tech()
				- salesReportDiscountDto.getDiscount_sell()
				- salesReportDiscountDto.getDiscount_ticket()
		);
		return salesReportDiscountDto;
	}

	/**
	 * 店舗ごと月別 特別クーポン割引(商品割引) 名称取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @return 特別クーポン割引ID と 特別クーポン割引名称
	 */
	public List<SpecialDiscountDto> selectSalesGoodsSpecialDiscountName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth ) {

		List<SpecialDiscountDto> specialDiscountDtoList = null;
/*
		if(this.isRealTimeSummary(companyCd, GrDate.timestampToStr(startMonth, "yyyyMMdd"))){
			specialDiscountDtoList = this.salesReportDiscountDao.selectSalesGoodsSpecialDiscountName(companyCd, officeCd, startMonth, endMonth);
		}else{
*/
			specialDiscountDtoList = this.salesSpecialDiscountDailySummaryDao.selectSalesGoodsSpecialDiscountName(companyCd, officeCd, GrDate.timestampToStr(startMonth, "yyyyMMdd"), GrDate.timestampToStr(endMonth, "yyyyMMdd"));
//		}

		return specialDiscountDtoList;
	}

	/**
	 * 店舗ごと日別 特別クーポン割引(商品割引) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 特別クーポン割引ID
	 * @return 特別クーポン割引(商品割引)金額
	 */
	public SalesReportDiscountGoodsDto selectSalesGoodsSpecialDiscountDays( Integer companyCd, Integer officeCd, Timestamp date, Integer sadSpecialDiscountId) {

		SalesReportDiscountGoodsDto specialGoodsItem = new SalesReportDiscountGoodsDto();
/*
		if(realTimeSummaryFlg){
			specialGoodsItem = this.salesReportDiscountDao.selectSalesGoodsSpecialDiscountDays(companyCd, officeCd, date, sadSpecialDiscountId);
		}else{
		*/
			SalesSpecialDiscountDailySummaryDto salesSpecialDiscountDailySummaryDto = this.salesSpecialDiscountDailySummaryDao.selectByPKey(companyCd, officeCd, GrDate.timestampToStr(date, "yyyyMMdd"), sadSpecialDiscountId, HmConst.SPECIAL_DISCOUNT_RANGE_BY_GOODS);
			if(salesSpecialDiscountDailySummaryDto != null){
				specialGoodsItem.setSpDiscountTech(salesSpecialDiscountDailySummaryDto.getSpecialDiscountTechPrice());
				specialGoodsItem.setSpDiscountSell(salesSpecialDiscountDailySummaryDto.getSpecialDiscountStoreSellPrice());
				specialGoodsItem.setSpDiscountTicket(salesSpecialDiscountDailySummaryDto.getSpecialDiscountTicketPrice());
			}else{
				specialGoodsItem.setSpDiscountTech(0L);
				specialGoodsItem.setSpDiscountSell(0L);
				specialGoodsItem.setSpDiscountTicket(0L);
			}
		//}

		return specialGoodsItem;
	}

	/**
	 * 店舗ごと月別 特別クーポン割引(合計割引) 名称取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @return 特別クーポン割引ID と 特別クーポン割引名称
	 */
	public List<SpecialDiscountDto> selectSalesTotalSpecialDiscountName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth ) {

		List<SpecialDiscountDto> specialDiscountDtoList = null;
/*
		if(this.isRealTimeSummary(companyCd, GrDate.timestampToStr(startMonth, "yyyyMMdd"))){
			specialDiscountDtoList = this.salesReportDiscountDao.selectSalesTotalSpecialDiscountName(companyCd, officeCd, startMonth, endMonth);
		}else{
*/
			specialDiscountDtoList = this.salesSpecialDiscountDailySummaryDao.selectSalesTotalSpecialDiscountName(companyCd, officeCd, GrDate.timestampToStr(startMonth, "yyyyMMdd"), GrDate.timestampToStr(endMonth, "yyyyMMdd"));
//		}

		return specialDiscountDtoList;
	}

	/**
	 * 店舗ごと日別 特別クーポン割引(合計割引) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return 特別クーポン割引(合計割引)金額
	 */
	public SalesReportDiscountTotalDto selectSalesTotalSpecialDiscountDays( Integer companyCd, Integer officeCd, Timestamp date, Integer salSpecialDiscountId) {

		SalesReportDiscountTotalDto discount = new SalesReportDiscountTotalDto();
/*
		if(realTimeSummaryFlg){
			discount = this.salesReportDiscountDao.selectSalesTotalSpecialDiscountDays( companyCd, officeCd, date, salSpecialDiscountId );
		}else{
		*/
			SalesSpecialDiscountDailySummaryDto salesSpecialDiscountDailySummaryDto = this.salesSpecialDiscountDailySummaryDao.selectByPKey(companyCd, officeCd, GrDate.timestampToStr(date, "yyyyMMdd"), salSpecialDiscountId, HmConst.SPECIAL_DISCOUNT_RANGE_BY_TOTAL);
			if(salesSpecialDiscountDailySummaryDto != null){
				discount.setSpDiscount(salesSpecialDiscountDailySummaryDto.getSpecialDiscountPrice());
			}else{
				discount.setSpDiscount(0L);
			}
		//}

		return discount;
	}


	/**
	 * 店舗ごと月別 割引券割引(商品割引) 名称取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @return 割引券ID と 割引券名称
	 */
	public List<DiscountTicketDto> selectSalesGoodsDiscountTicketTitle( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth ) {

		List<DiscountTicketDto> discountTicketDtoList = null;

		/*
		if(this.isRealTimeSummary(companyCd, GrDate.timestampToStr(startMonth, "yyyyMMdd"))){
			discountTicketDtoList = this.salesReportDiscountDao.selectSalesGoodsDiscountTicketTitle(companyCd, officeCd, startMonth, endMonth);
		}else{
		*/
			discountTicketDtoList = this.salesDiscountTicketDailySummaryDao.selectSalesGoodsDiscountTicketTitle(companyCd, officeCd, GrDate.timestampToStr(startMonth, "yyyyMMdd"), GrDate.timestampToStr(endMonth, "yyyyMMdd"));
		//}
		return discountTicketDtoList;
	}

	/**
	 * 店舗ごと日別 割引券割引(商品割引) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 割引券ID
	 * @return 割引券割引(商品割引)金額
	 */
	public SalesReportDiscountTicketGoodsDto selectSalesGoodsDiscountTicketDays( Integer companyCd, Integer officeCd, Timestamp date, Integer sadDiscountTicketId) {

		SalesReportDiscountTicketGoodsDto discountTicketGoodsItem = new SalesReportDiscountTicketGoodsDto();
/*
		if(realTimeSummaryFlg){
			discountTicketGoodsItem = this.salesReportDiscountDao.selectSalesGoodsDiscountTicketDays(companyCd, officeCd, date, sadDiscountTicketId);
		}else{
		*/
			SalesDiscountTicketDailySummaryDto salesDiscountTicketDailySummaryDto = this.salesDiscountTicketDailySummaryDao.selectByPKey(companyCd, officeCd, GrDate.timestampToStr(date, "yyyyMMdd"), sadDiscountTicketId, HmConst.DISCOUNT_TICKET_SYU_BY_GOODS);
			if(salesDiscountTicketDailySummaryDto != null){
				discountTicketGoodsItem.setDiscountTicketTech(salesDiscountTicketDailySummaryDto.getDiscountTicketTechPrice());
				discountTicketGoodsItem.setDiscountTicketSell(salesDiscountTicketDailySummaryDto.getDiscountTicketStoreSellPrice());
				discountTicketGoodsItem.setDiscountTicketTicket(salesDiscountTicketDailySummaryDto.getDiscountTicketTicketPrice());
			}else{
				discountTicketGoodsItem.setDiscountTicketTech(0L);
				discountTicketGoodsItem.setDiscountTicketSell(0L);
				discountTicketGoodsItem.setDiscountTicketTicket(0L);
			}
		//}

		return discountTicketGoodsItem;
	}

	/**
	 * 店舗ごと月別 割引券割引(合計割引) 名称取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @return 割引券ID と 割引券名称
	 */
	public List<DiscountTicketDto> selectSalesTotalDiscountTicketTitle( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth ) {

		List<DiscountTicketDto> discountTicketDtoList = null;

		/*
		if(this.isRealTimeSummary(companyCd, GrDate.timestampToStr(startMonth, "yyyyMMdd"))){
			discountTicketDtoList = this.salesReportDiscountDao.selectSalesTotalDiscountTicketTitle(companyCd, officeCd, startMonth, endMonth);
		}else{
		*/
			discountTicketDtoList = this.salesDiscountTicketDailySummaryDao.selectSalesTotalDiscountTicketTitle(companyCd, officeCd, GrDate.timestampToStr(startMonth, "yyyyMMdd"), GrDate.timestampToStr(endMonth, "yyyyMMdd"));
		//}

		return discountTicketDtoList;
	}

	/**
	 * 店舗ごと日別 割引券割引(合計割引) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return 割引券割引(合計割引)金額
	 */
	public SalesReportDiscountTicketTotalDto selectSalesTotalDiscountTicketDays( Integer companyCd, Integer officeCd, Timestamp date, Integer salDiscountTicketId) {

		SalesReportDiscountTicketTotalDto discount = new SalesReportDiscountTicketTotalDto();
/*
		if(realTimeSummaryFlg){
			discount = this.salesReportDiscountDao.selectSalesTotalDiscountTicketDays( companyCd, officeCd, date, salDiscountTicketId );
		}else{
		*/
			SalesDiscountTicketDailySummaryDto salesDiscountTicketDailySummaryDto = this.salesDiscountTicketDailySummaryDao.selectByPKey(companyCd, officeCd, GrDate.timestampToStr(date, "yyyyMMdd"), salDiscountTicketId, HmConst.DISCOUNT_TICKET_SYU_BY_TOTAL);
			if(salesDiscountTicketDailySummaryDto != null){
				discount.setDiscountTicketAll(salesDiscountTicketDailySummaryDto.getDiscountTicketPrice());
			}else{
				discount.setDiscountTicketAll(0L);
			}
		//}
		return discount;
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
	 * PDF 特別クーポン割引(商品、合計)表作成
	 * @param 特別クーポン(商品割引) 出力済み件数
	 * @param 特別クーポン(商品割引) 出力する件数
	 * @param 特別クーポン(会計割引) 出力済み件数
	 * @param 特別クーポン(会計割引) 出力する件数
	 * @param 割引 月別データ
	 * @param 割引 合計値データ
	 * @return PdfPTable
	 */
	private PdfPTable createDiscountTable(int outputCol, int outputGoodsCnt, int tmpGoodsCnt, int outputTotalCnt, int tmpTotalCnt,
								List<SalesReportDiscountDto> salesDiscountItems, SalesReportDiscountDto totalDiscountDto) {

		int outputColumn = 3 + outputCol;

		// 特別クーポン割引(商品、合計)表
		PdfPTable discountTable = new PdfPTable(outputColumn);

		// 1
		PdfPCell hR1c1 = createTitleCell(" ");
		hR1c1.setRowspan(2);
		discountTable.addCell(hR1c1);
		PdfPCell hR1c2 = createTitleCell("総割引");	// 総割引
		hR1c2.setRowspan(2);
		discountTable.addCell(hR1c2);
		PdfPCell hR1c3 = createTitleCell("総来客数");	// 総来客数
		hR1c3.setRowspan(2);
		discountTable.addCell(hR1c3);

		if(0 < tmpGoodsCnt) {
			List<SalesReportDiscountGoodsDto> goodsItemList = salesDiscountItems.get(0).getSpecialGoodsItems(); // 商品割引
			for(int i = outputGoodsCnt; i < outputGoodsCnt + tmpGoodsCnt ; i++) {
				SalesReportDiscountGoodsDto gdsItem = goodsItemList.get(i);
				PdfPCell discountName = createTitleCell(gdsItem.getSpecialDiscountName());	// 割引名称
				discountName.setColspan(3);
				discountTable.addCell(discountName);
			}
		}

		if(0 < tmpTotalCnt) {
			List<SalesReportDiscountTotalDto> totalItemList = salesDiscountItems.get(0).getSpecialTotalItems(); // 合計割引
			for(int i = outputTotalCnt; i < outputTotalCnt + tmpTotalCnt ; i++) {
				SalesReportDiscountTotalDto totalItem = totalItemList.get(i);
				PdfPCell discountName = createTitleCell(totalItem.getSpecialDiscountName());	// 割引名称
				discountTable.addCell(discountName);
			}
		}

		// 2
		if(0 < tmpGoodsCnt) {
			for(int i = 0; i < tmpGoodsCnt ; i++) {
				PdfPCell techName = createTitleCell("技術割引");
				discountTable.addCell(techName);
				PdfPCell sellName = createTitleCell("店販割引");
				discountTable.addCell(sellName);
				PdfPCell ticketName = createTitleCell("チケット割引");
				discountTable.addCell(ticketName);
			}
		}

		if(0 < tmpTotalCnt) {
			for(int i = 0; i < tmpTotalCnt ; i++) {
				PdfPCell totalName = createTitleCell("合計割引");
				discountTable.addCell(totalName);
			}
		}


		// データ
		for(SalesReportDiscountDto saDto : salesDiscountItems) {
			PdfPCell dR1c1 = createDataDateCell(saDto.getSalOpenDate());	// 売上営業日
			discountTable.addCell(dR1c1);
			PdfPCell dR1c2 = createDataAmountCell(saDto.getDiscount_all());	// 総割引
			discountTable.addCell(dR1c2);
			PdfPCell dR1c3 = createDataPersonCell(saDto.getTotal_head());	// 総来客数
			discountTable.addCell(dR1c3);

			if(0 < tmpGoodsCnt) {
				List<SalesReportDiscountGoodsDto> goodsItemList = saDto.getSpecialGoodsItems(); // 商品割引
				for(int i = outputGoodsCnt; i < outputGoodsCnt + tmpGoodsCnt ; i++) {
					SalesReportDiscountGoodsDto gdsItem = goodsItemList.get(i);
					PdfPCell techData = createDataAmountCell(gdsItem.getSpDiscountTech());	// 技術割引
					discountTable.addCell(techData);
					PdfPCell sellData = createDataAmountCell(gdsItem.getSpDiscountSell());	// 店販割引
					discountTable.addCell(sellData);
					PdfPCell ticketData = createDataAmountCell(gdsItem.getSpDiscountTicket());	// チケット割引
					discountTable.addCell(ticketData);
				}
			}

			if(0 < tmpTotalCnt) {
				List<SalesReportDiscountTotalDto> totalItemList = saDto.getSpecialTotalItems(); // 合計割引
				for(int i = outputTotalCnt; i < outputTotalCnt + tmpTotalCnt ; i++) {
					SalesReportDiscountTotalDto totalItem = totalItemList.get(i);
					PdfPCell totalData = createDataAmountCell(totalItem.getSpDiscount());		// 合計割引
					discountTable.addCell(totalData);
				}
			}
		}	// End of for


		// 合計
		PdfPCell dR1c1 = createDataCell( "合計" );
		dR1c1.setHorizontalAlignment(Element.ALIGN_LEFT);
		discountTable.addCell(dR1c1);
		PdfPCell dR1c2 = createDataAmountCell(totalDiscountDto.getDiscount_all());	// 総割引
		discountTable.addCell(dR1c2);
		PdfPCell dR1c3 = createDataPersonCell(totalDiscountDto.getTotal_head());	// 総来客数
		discountTable.addCell(dR1c3);
		if(0 < tmpGoodsCnt) {
			List<SalesReportDiscountGoodsDto> goodsItemList = totalDiscountDto.getSpecialGoodsItems(); // 商品割引
			for(int i = outputGoodsCnt; i < outputGoodsCnt + tmpGoodsCnt ; i++) {
				SalesReportDiscountGoodsDto gdsItem = goodsItemList.get(i);
				PdfPCell techData = createDataAmountCell(gdsItem.getSpDiscountTech());	// 技術割引
				discountTable.addCell(techData);
				PdfPCell sellData = createDataAmountCell(gdsItem.getSpDiscountSell());	// 店販割引
				discountTable.addCell(sellData);
				PdfPCell ticketData = createDataAmountCell(gdsItem.getSpDiscountTicket());	// チケット割引
				discountTable.addCell(ticketData);
			}
		}

		if(0 < tmpTotalCnt) {
			List<SalesReportDiscountTotalDto> totalItemList = totalDiscountDto.getSpecialTotalItems(); // 合計割引
			for(int i = outputTotalCnt; i < outputTotalCnt + tmpTotalCnt ; i++) {
				SalesReportDiscountTotalDto totalItem = totalItemList.get(i);
				PdfPCell totalData = createDataAmountCell(totalItem.getSpDiscount());		// 合計割引
				discountTable.addCell(totalData);
			}
		}

		discountTable.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
		discountTable.setLockedWidth(true);
		discountTable.setSpacingAfter(TABLE_SPACING_AFTER);
		discountTable.setHeaderRows(2);


		return discountTable;
	}


	/**
	 * PDF 割引券割引(商品、合計)表作成
	 * @param 割引券(商品割引) 出力済み件数
	 * @param 割引券(商品割引) 出力する件数
	 * @param 割引券(会計割引) 出力済み件数
	 * @param 割引券(会計割引) 出力する件数
	 * @param 割引 月別データ
	 * @param 割引 合計値データ
	 * @return PdfPTable
	 */
	private PdfPTable createDiscountTicketTable(int outputCol, int outputGoodsCnt, int tmpGoodsCnt, int outputTotalCnt, int tmpTotalCnt,
								List<SalesReportDiscountDto> salesDiscountItems, SalesReportDiscountDto totalDiscountDto) {

		int outputColumn = 3 + outputCol;

		// 割引券割引(商品、合計)表
		PdfPTable discountTable = new PdfPTable(outputColumn);

		// 1
		PdfPCell hR1c1 = createTitleCell(" ");
		hR1c1.setRowspan(2);
		discountTable.addCell(hR1c1);
		PdfPCell hR1c2 = createTitleCell("総割引");	// 総割引
		hR1c2.setRowspan(2);
		discountTable.addCell(hR1c2);
		PdfPCell hR1c3 = createTitleCell("総来客数");	// 総来客数
		hR1c3.setRowspan(2);
		discountTable.addCell(hR1c3);

		if(0 < tmpGoodsCnt) {
			List<SalesReportDiscountTicketGoodsDto> goodsItemList = salesDiscountItems.get(0).getDiscountTicketGoodsItems(); // 商品割引
			for(int i = outputGoodsCnt; i < outputGoodsCnt + tmpGoodsCnt ; i++) {
				SalesReportDiscountTicketGoodsDto gdsItem = goodsItemList.get(i);
				PdfPCell discountTitle = createTitleCell(gdsItem.getDiscountTicketTitle());	// 割引名称
				discountTitle.setColspan(3);
				discountTable.addCell(discountTitle);
			}
		}

		if(0 < tmpTotalCnt) {
			List<SalesReportDiscountTicketTotalDto> totalItemList = salesDiscountItems.get(0).getDiscountTicketTotalItems(); // 合計割引
			for(int i = outputTotalCnt; i < outputTotalCnt + tmpTotalCnt ; i++) {
				SalesReportDiscountTicketTotalDto totalItem = totalItemList.get(i);
				PdfPCell discountTitle = createTitleCell(totalItem.getDiscountTicketTitle());	// 割引名称
				discountTable.addCell(discountTitle);
			}
		}

		// 2
		if(0 < tmpGoodsCnt) {
			for(int i = 0; i < tmpGoodsCnt ; i++) {
				PdfPCell techName = createTitleCell("技術割引");
				discountTable.addCell(techName);
				PdfPCell sellName = createTitleCell("店販割引");
				discountTable.addCell(sellName);
				PdfPCell ticketName = createTitleCell("チケット割引");
				discountTable.addCell(ticketName);
			}
		}

		if(0 < tmpTotalCnt) {
			for(int i = 0; i < tmpTotalCnt ; i++) {
				PdfPCell totalName = createTitleCell("合計割引");
				discountTable.addCell(totalName);
			}
		}


		// データ
		for(SalesReportDiscountDto saDto : salesDiscountItems) {
			PdfPCell dR1c1 = createDataDateCell(saDto.getSalOpenDate());	// 売上営業日
			discountTable.addCell(dR1c1);
			PdfPCell dR1c2 = createDataAmountCell(saDto.getDiscount_all());	// 総割引
			discountTable.addCell(dR1c2);
			PdfPCell dR1c3 = createDataPersonCell(saDto.getTotal_head());	// 総来客数
			discountTable.addCell(dR1c3);

			if(0 < tmpGoodsCnt) {
				List<SalesReportDiscountTicketGoodsDto> goodsItemList = saDto.getDiscountTicketGoodsItems(); // 商品割引
				for(int i = outputGoodsCnt; i < outputGoodsCnt + tmpGoodsCnt ; i++) {
					SalesReportDiscountTicketGoodsDto gdsItem = goodsItemList.get(i);
					PdfPCell techData = createDataAmountCell(gdsItem.getDiscountTicketTech());	// 技術割引
					discountTable.addCell(techData);
					PdfPCell sellData = createDataAmountCell(gdsItem.getDiscountTicketSell());	// 店販割引
					discountTable.addCell(sellData);
					PdfPCell ticketData = createDataAmountCell(gdsItem.getDiscountTicketTicket());	// チケット割引
					discountTable.addCell(ticketData);
				}
			}

			if(0 < tmpTotalCnt) {
				List<SalesReportDiscountTicketTotalDto> totalItemList = saDto.getDiscountTicketTotalItems(); // 合計割引
				for(int i = outputTotalCnt; i < outputTotalCnt + tmpTotalCnt ; i++) {
					SalesReportDiscountTicketTotalDto totalItem = totalItemList.get(i);
					PdfPCell totalData = createDataAmountCell(totalItem.getDiscountTicketAll());		// 合計割引
					discountTable.addCell(totalData);
				}
			}
		}	// End of for


		// 合計
		PdfPCell dR1c1 = createDataCell( "合計" );
		dR1c1.setHorizontalAlignment(Element.ALIGN_LEFT);
		discountTable.addCell(dR1c1);
		PdfPCell dR1c2 = createDataAmountCell(totalDiscountDto.getDiscount_all());	// 総割引
		discountTable.addCell(dR1c2);
		PdfPCell dR1c3 = createDataPersonCell(totalDiscountDto.getTotal_head());	// 総来客数
		discountTable.addCell(dR1c3);
		if(0 < tmpGoodsCnt) {
			List<SalesReportDiscountGoodsDto> goodsItemList = totalDiscountDto.getSpecialGoodsItems(); // 商品割引
			if (goodsItemList.size() > 0) {
				for(int i = outputGoodsCnt; i < outputGoodsCnt + tmpGoodsCnt ; i++) {
					SalesReportDiscountGoodsDto gdsItem = goodsItemList.get(i);
					PdfPCell techData = createDataAmountCell(gdsItem.getSpDiscountTech());	// 技術割引
					discountTable.addCell(techData);
					PdfPCell sellData = createDataAmountCell(gdsItem.getSpDiscountSell());	// 店販割引
					discountTable.addCell(sellData);
					PdfPCell ticketData = createDataAmountCell(gdsItem.getSpDiscountTicket());	// チケット割引
					discountTable.addCell(ticketData);
				}
			}
		}

		if(0 < tmpTotalCnt) {
			List<SalesReportDiscountTotalDto> totalItemList = totalDiscountDto.getSpecialTotalItems(); // 合計割引
			if (totalItemList.size() > 0) {
				for(int i = outputTotalCnt; i < outputTotalCnt + tmpTotalCnt ; i++) {
					SalesReportDiscountTotalDto totalItem = totalItemList.get(i);
					PdfPCell totalData = createDataAmountCell(totalItem.getSpDiscount());		// 合計割引
					discountTable.addCell(totalData);
				}
			}
		}

		discountTable.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
		discountTable.setLockedWidth(true);
		discountTable.setSpacingAfter(TABLE_SPACING_AFTER);
		discountTable.setHeaderRows(2);


		return discountTable;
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
	 * @param 割引 月別データ
	 * @param 割引 合計値データ
	 *
	 * @return テンプフォルダ(絶対パス)
	 * @throws Exception
	 */
	public String createPdf(String title, String tmpFolder , String tenpoName, String outputDate, String userName, String reportDate,
					List<SalesReportDiscountDto> salesDiscountItems, SalesReportDiscountDto totalDiscountDto) throws Exception {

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

		doc.add(titleTable);

		// 特定クーポン(商品割引)件数
		int discountGoodsCnt = salesDiscountItems.get(0).getSpecialGoodsCount();

		// 特定クーポン(合計割引)件数
		int discountTotalCnt = salesDiscountItems.get(0).getSpecialTotalCount();

		// 割引券(商品割引)件数
		int discountTicketGoodsCnt = salesDiscountItems.get(0).getDiscountTicketGoodsCount();

		// 割引券(合計割引)件数
		int discountTicketTotalCnt = salesDiscountItems.get(0).getDiscountTicketTotalCount();

		PdfPTable discountTable = new PdfPTable(14);
		// 1
		PdfPCell hR1c1 = createTitleCell(" ");
		hR1c1.setRowspan(2);
		discountTable.addCell(hR1c1);
		PdfPCell hR1c2 = createTitleCell("総割引額");	// 総割引額
		hR1c2.setRowspan(2);
		discountTable.addCell(hR1c2);
		PdfPCell hR1c3 = createTitleCell("総割引客数");	// 総割引客数
		hR1c3.setRowspan(2);
		discountTable.addCell(hR1c3);
		PdfPCell hR1c4 = createTitleCell("一般割引");
		hR1c4.setColspan(4);
		discountTable.addCell(hR1c4);
		PdfPCell hR1c8 = createTitleCell("POSクーポン割引");
		hR1c8.setColspan(4);
		discountTable.addCell(hR1c8);
		PdfPCell hR1c12 = createTitleCell("ポイント割引");
		discountTable.addCell(hR1c12);
		PdfPCell hR1c13 = createTitleCell("社販割引");
		discountTable.addCell(hR1c13);
		PdfPCell hR1c14 = createTitleCell("マイレージ割引");
		discountTable.addCell(hR1c14);

		// 2
		PdfPCell hR2c4 = createTitleCell("技術割引");	// 一般割引
		discountTable.addCell(hR2c4);
		PdfPCell hR2c5 = createTitleCell("店販割引");
		discountTable.addCell(hR2c5);
		PdfPCell hR2c6 = createTitleCell("チケット割引");
		discountTable.addCell(hR2c6);
		PdfPCell hR2c7 = createTitleCell("合計割引");
		discountTable.addCell(hR2c7);
		PdfPCell hR2c8 = createTitleCell("技術割引");	// POSクーポン割引
		discountTable.addCell(hR2c8);
		PdfPCell hR2c9 = createTitleCell("店販割引");
		discountTable.addCell(hR2c9);
		PdfPCell hR2c10 = createTitleCell("チケット割引");
		discountTable.addCell(hR2c10);
		PdfPCell hR2c11 = createTitleCell("合計割引");
		discountTable.addCell(hR2c11);
		PdfPCell hR2c12 = createTitleCell("合計割引");	// ポイント割引
		discountTable.addCell(hR2c12);
		PdfPCell hR2c13 = createTitleCell("割引");		// 社販割引
		discountTable.addCell(hR2c13);
		PdfPCell hR2c14 = createTitleCell("割引");		// 社販割引
		discountTable.addCell(hR2c14);

		// データ
		for(SalesReportDiscountDto saDto : salesDiscountItems) {
			PdfPCell dR1c1 = createDataDateCell(saDto.getSalOpenDate());	// 売上営業日
			discountTable.addCell(dR1c1);
			PdfPCell dR1c2 = createDataAmountCell(saDto.getDiscount_all());	// 総割引
			discountTable.addCell(dR1c2);
			PdfPCell dR1c3 = createDataPersonCell(saDto.getTotal_head());	// 総来客数
			discountTable.addCell(dR1c3);
			PdfPCell dR1c4 = createDataAmountCell(saDto.getDiscount_tech());	// 一般割引 技術割引
			discountTable.addCell(dR1c4);
			PdfPCell dR1c5 = createDataAmountCell(saDto.getDiscount_sell());	// 一般割引 店販割引
			discountTable.addCell(dR1c5);
			PdfPCell dR1c6 = createDataAmountCell(saDto.getDiscount_ticket());	// 一般割引 チケット割引
			discountTable.addCell(dR1c6);
			PdfPCell dR1c7 = createDataAmountCell(saDto.getDiscount_total());	// 一般割引 合計割引
			discountTable.addCell(dR1c7);
			PdfPCell dR1c8 = createDataAmountCell(saDto.getDiscount_coupon_tech());	// POSクーポン割引 技術割引
			discountTable.addCell(dR1c8);
			PdfPCell dR1c9 = createDataAmountCell(saDto.getDiscount_coupon_sell());	// POSクーポン割引 店販割引
			discountTable.addCell(dR1c9);
			PdfPCell dR1c10 = createDataAmountCell(saDto.getDiscount_coupon_ticket());	// POSクーポン割引 チケット割引
			discountTable.addCell(dR1c10);
			PdfPCell dR1c11 = createDataAmountCell(saDto.getCoupon_total());	// POSクーポン割引 合計割引
			discountTable.addCell(dR1c11);
			PdfPCell dR1c12 = createDataAmountCell(saDto.getUse_point());	// ポイント割引 合計割引
			discountTable.addCell(dR1c12);
			PdfPCell dR1c13 = createDataAmountCell(saDto.getDiscount_company());	// 社販割引 合計割引
			discountTable.addCell(dR1c13);
			PdfPCell dR1c14 = createDataAmountCell(saDto.getDiscount_kokyaku_mileage());	// マイレージ割引 合計割引
			discountTable.addCell(dR1c14);

		}	// End of for

		// 合計
		PdfPCell dR1c1 = createDataCell( "合計" );
		dR1c1.setHorizontalAlignment(Element.ALIGN_LEFT);
		discountTable.addCell(dR1c1);
		PdfPCell dR1c2 = createDataAmountCell(totalDiscountDto.getDiscount_all());	// 総割引
		discountTable.addCell(dR1c2);
		PdfPCell dR1c3 = createDataPersonCell(totalDiscountDto.getTotal_head());	// 総来客数
		discountTable.addCell(dR1c3);
		PdfPCell dR1c4 = createDataAmountCell(totalDiscountDto.getDiscount_tech());	// 一般割引 技術割引
		discountTable.addCell(dR1c4);
		PdfPCell dR1c5 = createDataAmountCell(totalDiscountDto.getDiscount_sell());	// 一般割引 店販割引
		discountTable.addCell(dR1c5);
		PdfPCell dR1c6 = createDataAmountCell(totalDiscountDto.getDiscount_ticket());	// 一般割引 チケット割引
		discountTable.addCell(dR1c6);
		PdfPCell dR1c7 = createDataAmountCell(totalDiscountDto.getDiscount_total());	// 一般割引 合計割引
		discountTable.addCell(dR1c7);
		PdfPCell dR1c8 = createDataAmountCell(totalDiscountDto.getDiscount_coupon_tech());	// POSクーポン割引 技術割引
		discountTable.addCell(dR1c8);
		PdfPCell dR1c9 = createDataAmountCell(totalDiscountDto.getDiscount_coupon_sell());	// POSクーポン割引 店販割引
		discountTable.addCell(dR1c9);
		PdfPCell dR1c10 = createDataAmountCell(totalDiscountDto.getDiscount_coupon_ticket());	// POSクーポン割引 チケット割引
		discountTable.addCell(dR1c10);
		PdfPCell dR1c11 = createDataAmountCell(totalDiscountDto.getCoupon_total());		// POSクーポン割引 合計割引
		discountTable.addCell(dR1c11);
		PdfPCell dR1c12 = createDataAmountCell(totalDiscountDto.getUse_point());		// ポイント割引 合計割引
		discountTable.addCell(dR1c12);
		PdfPCell dR1c13 = createDataAmountCell(totalDiscountDto.getDiscount_company());	// 社販割引 合計割引
		discountTable.addCell(dR1c13);
		PdfPCell dR1c14 = createDataAmountCell(totalDiscountDto.getDiscount_kokyaku_mileage());	// マイレージ割引 合計割引
		discountTable.addCell(dR1c14);

		discountTable.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
		discountTable.setLockedWidth(true);
		discountTable.setSpacingAfter(TABLE_SPACING_AFTER);
		discountTable.setHeaderRows(2);

		doc.add(discountTable);


		int outputGoodsCnt = 0;		// 特定クーポン(商品割引)出力済み件数
		int outputTotalCnt = 0;		// 特定クーポン(会計割引)出力済み件数

		int MAX_COLUMN_COUNT = 10;	// 1ページあたりの最大出力件数
		int MAX_GOODS_PAGE = 3;		// 特定クーポン(商品割引) 1ページあたりの最大出力数
		int GOODS_COLUMN = 3;		// 特定クーポン(商品割引) 1件あたりの出力列数

		while(discountGoodsCnt > outputGoodsCnt || discountTotalCnt > outputTotalCnt) {

			// 改ページ
			doc.newPage();

			int outputCol = 0;		// 出力列数

			int tmpGoodsCnt = 0;	// 特定(商品割引) 出力件数
			int tmpTotalCnt = 0;	// 特定(合計割引) 出力件数

			for(int ii = 0 ; ii < MAX_GOODS_PAGE; ii++) {

				if(discountGoodsCnt <= outputGoodsCnt + tmpGoodsCnt)
					break;	// 全件数 出力済み

				tmpGoodsCnt++;
				outputCol += GOODS_COLUMN;
			}	// End of for

			if(outputCol != MAX_COLUMN_COUNT && discountGoodsCnt <= outputGoodsCnt + tmpGoodsCnt ) {
				int remainderCol = MAX_COLUMN_COUNT - outputCol;
				for(int jj=0; jj < remainderCol; jj++) {

					if(discountTotalCnt <= outputTotalCnt + tmpTotalCnt)
						break;	// 全件数 出力済み

					tmpTotalCnt++;
					outputCol++;
				}	// End of for
			}

			// PDF出力
			doc.add(createDiscountTable(outputCol, outputGoodsCnt, tmpGoodsCnt, outputTotalCnt, tmpTotalCnt, salesDiscountItems, totalDiscountDto));

			outputGoodsCnt += tmpGoodsCnt;
			outputTotalCnt += tmpTotalCnt;

		}	// End of while


		int outputDiscountTicketGoodsCnt = 0;		// 割引券(商品割引)出力済み件数
		int outputDiscountTicketTotalCnt = 0;		// 割引券(会計割引)出力済み件数

		int DT_MAX_COLUMN_COUNT = 10;	// 1ページあたりの最大出力件数
		int DT_MAX_GOODS_PAGE = 3;		// 割引券(商品割引) 1ページあたりの最大出力数
		int DT_GOODS_COLUMN = 3;		// 割引券(商品割引) 1件あたりの出力列数

		while(discountTicketGoodsCnt > outputDiscountTicketGoodsCnt || discountTicketTotalCnt > outputDiscountTicketTotalCnt) {

			// 改ページ
			doc.newPage();

			int outputCol = 0;		// 出力列数

			int tmpGoodsCnt = 0;	// 割引券(商品割引) 出力件数
			int tmpTotalCnt = 0;	// 割引券(合計割引) 出力件数

			for(int ii = 0 ; ii < DT_MAX_GOODS_PAGE; ii++) {

				if(discountTicketGoodsCnt <= outputDiscountTicketGoodsCnt + tmpGoodsCnt)
					break;	// 全件数 出力済み

				tmpGoodsCnt++;
				outputCol += DT_GOODS_COLUMN;
			}	// End of for

			if(outputCol != DT_MAX_COLUMN_COUNT && discountTicketGoodsCnt <= outputDiscountTicketGoodsCnt + tmpGoodsCnt ) {
				int remainderCol = DT_MAX_COLUMN_COUNT - outputCol;
				for(int jj=0; jj < remainderCol; jj++) {

					if(discountTicketTotalCnt <= outputDiscountTicketTotalCnt + tmpTotalCnt)
						break;	// 全件数 出力済み

					tmpTotalCnt++;
					outputCol++;
				}	// End of for
			}

			// PDF出力
			doc.add(createDiscountTicketTable(outputCol, outputDiscountTicketGoodsCnt, tmpGoodsCnt, outputDiscountTicketTotalCnt, tmpTotalCnt, salesDiscountItems, totalDiscountDto));

			outputDiscountTicketGoodsCnt += tmpGoodsCnt;
			outputDiscountTicketTotalCnt += tmpTotalCnt;

		}	// End of while



		doc.close();

		return dir;
	}

}

