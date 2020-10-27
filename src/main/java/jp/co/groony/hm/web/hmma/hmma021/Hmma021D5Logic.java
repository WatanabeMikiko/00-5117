/**
 * 売上管理
 * 担当-チケット利用 ロジック
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.DecimalFormat;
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
import jp.co.groony.hm.dao.SalesReportTantouDao;
import jp.co.groony.hm.dao.SalesReportUsedTicketDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.SalesReportUsedTicketDto;
import jp.co.groony.hm.dto.SalesReportUsedTicketItemDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 担当-チケット利用 ロジック
 *
 * @author abe
 *
 */
public class Hmma021D5Logic extends Hmma021Logic {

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

    /*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 担当ごと帳票出力用Dao
	 */
	public SalesReportTantouDao salesReportTantouDao;

	/**
	 * 店舗、担当ごと利用チケット帳票 Dao
	 */
	public SalesReportUsedTicketDao salesReportUsedTicketDao;

//	/**
//	 * 店舗グループ用Dao
//	 */
//	public TenpoGroupDao tenpoGroupDao;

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
//			TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectById(hansokuUserDto.getTenpoGroupNo());
//			if(tenpoGroupDto != null && tenpoGroupDto.getOyaTenpoGroupNo() == null) {
//				// ユーザーの所属店舗が店舗グループでない場合
//				final FormListDto fldto = new FormListDto(hansokuUserDto.getHaUserName(), hansokuUserDto.getHaUserId());
//				formList.add(fldto);
//			}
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
	 * 指定された担当の月別 コースチケット名取得(利用されたチケット名)
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return コースチケット名 他
	 */
	public List<GoodsDto> selectTantouSalesUsedCourseTicketName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth, String haUserId ) {

		List<GoodsDto> gdsList = this.salesReportUsedTicketDao.selectTantouSalesUsedCourseTicketName(
				companyCd, officeCd, startMonth, endMonth, haUserId);

		return gdsList;
	}

	/**
	 * 指定された担当の日別 コースチケット別 施術時間、利用額、客数 取得
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象日付
	 * @param 担当ユーザID
	 * @param 商品ID
	 * @return コースチケット別 施術時間、利用額、客数 取得
	 */
	public SalesReportUsedTicketItemDto selectTantouSalesUsedCourseTicketDays( Integer companyCd, Integer officeCd, Timestamp date, String haUserId, String goodsId ) {

		SalesReportUsedTicketItemDto usedTicketItem = this.salesReportUsedTicketDao.selectTantouSalesUsedCourseTicketDays(
				companyCd, officeCd, date, haUserId, goodsId);

		return usedTicketItem;
	}


	/**
	 * 指定された担当の月別 チャージチケット名取得(利用されたチケット名)
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return チャージチケット名 他
	 */
	public List<GoodsDto> selectTantouSalesUsedChargeTicketName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth, String haUserId ) {

		List<GoodsDto> gdsList = this.salesReportUsedTicketDao.selectTantouSalesUsedChargeTicketName(
				companyCd, officeCd, startMonth, endMonth, haUserId);

		return gdsList;
	}


	/**
	 * 指定された担当の日別 チャージチケット別 利用額、客数 取得
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象日付
	 * @param 担当ユーザID
	 * @param 商品ID
	 * @return チャージチケット別 利用額、客数 取得
	 */
	public SalesReportUsedTicketItemDto selectTantouSalesUsedChargeTicketDays( Integer companyCd, Integer officeCd, Timestamp date, String haUserId, String goodsId ) {

		SalesReportUsedTicketItemDto usedTicketItem = this.salesReportUsedTicketDao.selectTantouSalesUsedChargeTicketDays(
				companyCd, officeCd, date, haUserId, goodsId);

		return usedTicketItem;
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
	 * 数値フォーマット(負数記号は▲を使用)
	 * @param 変換元数値
	 * @return フォーマット後の文字列
	 */
	private String convNumberFormat1(BigDecimal val) {

		boolean minusFlg = false;

		if(BigDecimal.ZERO.compareTo(val) > 0) {
			minusFlg = true;
			val = val.multiply(new BigDecimal(-1));
		}

		val = val.setScale(1, BigDecimal.ROUND_HALF_UP);

		DecimalFormat numFormat = new DecimalFormat("#,##0.0");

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
	 * データ項目セル(金額)作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力数値
	 * @return PdfPCell
	 */
	private PdfPCell createDataAmountCell1(BigDecimal num) {
		BigDecimal outputNum = num;
		if(null == outputNum)
			outputNum = BigDecimal.ZERO;

		String outputStr = convNumberFormat1(outputNum) + "円";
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
	 * データ項目セル(分)作成(createPdfにてPdfWriterが作成されていること)
	 * @param 日付
	 * @return PdfPCell
	 */
	private PdfPCell createDataTimeCell(Long workTime) {
//		String outputStr = GrDate.timestampToStr(workTime, "m") + "分";

		Long outputNum = workTime;
		if(null == outputNum)
			outputNum = 0L;

		String outputStr = convNumberFormat(outputNum) + "分";
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}


	/**
	 * PDF チケット(コース、チャージ)なしの表作成
	 * @param 利用チケット 月別データ
	 * @param 利用チケット 合計値データ
	 * @return PdfPTable
	 */
	private PdfPTable createNousedTable(List<SalesReportUsedTicketDto> salesUsedTicketItems, SalesReportUsedTicketDto totalUsedTicketDto) {

		PdfPTable usedTicketTable = new PdfPTable(3);

		// 1
		PdfPCell hR1c1 = createTitleCell(" ");
		hR1c1.setRowspan(2);
		usedTicketTable.addCell(hR1c1);
		PdfPCell hR1c2 = createTitleCell("総利用額");	// 総利用額
		hR1c2.setRowspan(2);
		usedTicketTable.addCell(hR1c2);
		PdfPCell hR1c3 = createTitleCell("総来客数");	// 総来客数
		hR1c3.setRowspan(2);
		usedTicketTable.addCell(hR1c3);

		// データ
		for(SalesReportUsedTicketDto utDto : salesUsedTicketItems) {
			PdfPCell dR1c1 = createDataDateCell(utDto.getSalOpenDate());	// 売上営業日
			usedTicketTable.addCell(dR1c1);
			PdfPCell dR1c2 = createDataAmountCell(utDto.getTotal_head());	// 総利用額
			usedTicketTable.addCell(dR1c2);
			PdfPCell dR1c3 = createDataPersonCell(utDto.getTotal_head());	// 総来客数
			usedTicketTable.addCell(dR1c3);
		}

		// 合計
		PdfPCell dR1c1 = createDataCell( "合計" );
		dR1c1.setHorizontalAlignment(Element.ALIGN_LEFT);
		usedTicketTable.addCell(dR1c1);
		PdfPCell dR1c2 = createDataAmountCell(totalUsedTicketDto.getTotal_used_price());	// 総利用額
		usedTicketTable.addCell(dR1c2);
		PdfPCell dR1c3 = createDataPersonCell(totalUsedTicketDto.getTotal_head());	// 総来客数
		usedTicketTable.addCell(dR1c3);


		// 表の幅
		usedTicketTable.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
		usedTicketTable.setLockedWidth(true);
		usedTicketTable.setSpacingAfter(TABLE_SPACING_AFTER);
		usedTicketTable.setHeaderRows(2);

		return usedTicketTable;
	}


	/**
	 * PDF 利用チケット(コース、チャージ)表作成
	 * @param コースチケット 出力済み件数
	 * @param コースチケット 出力する件数
	 * @param チャージチケット 出力済み件数
	 * @param チャージチケット 出力する件数
	 * @param 利用チケット 月別データ
	 * @param 利用チケット 合計値データ
	 * @return PdfPTable
	 */
	private PdfPTable createTicketTable(int outputCol, int outputCourseCnt, int tmpCourseCnt, int outputChargeCnt, int tmpChargeCnt,
										List<SalesReportUsedTicketDto> salesUsedTicketItems, SalesReportUsedTicketDto totalUsedTicketDto) {

		int outputColumn = 3 + outputCol;

		PdfPTable usedTicketTable = new PdfPTable(outputColumn);

		// 1
		PdfPCell hR1c1 = createTitleCell(" ");
		hR1c1.setRowspan(2);
		usedTicketTable.addCell(hR1c1);
		PdfPCell hR1c2 = createTitleCell("総利用額");	// 総利用額
		hR1c2.setRowspan(2);
		usedTicketTable.addCell(hR1c2);
		PdfPCell hR1c3 = createTitleCell("総利用客数");	// 総利用客数
		hR1c3.setRowspan(2);
		usedTicketTable.addCell(hR1c3);

		if(0 < tmpCourseCnt) {
			// コースチケット
			List<SalesReportUsedTicketItemDto> courseTicketItems = salesUsedTicketItems.get(0).getCourseTicketItems();
			for(int i = outputCourseCnt; i < outputCourseCnt + tmpCourseCnt ; i++) {
				SalesReportUsedTicketItemDto corsItem = courseTicketItems.get(i);
				PdfPCell ticketName = createTitleCell(corsItem.getGoodsName());	// チケット名称
				ticketName.setColspan(3);
				usedTicketTable.addCell(ticketName);
			}
		}

		if(0 < tmpChargeCnt) {
			// チャージチケット
			List<SalesReportUsedTicketItemDto> chargeTicketItems = salesUsedTicketItems.get(0).getChargeTicketItems();
			for(int i = outputChargeCnt; i < outputChargeCnt + tmpChargeCnt ; i++) {
				SalesReportUsedTicketItemDto chrgItem = chargeTicketItems.get(i);
				PdfPCell ticketName = createTitleCell(chrgItem.getGoodsName());	// チケット名称
				ticketName.setColspan(2);
				usedTicketTable.addCell(ticketName);
			}
		}

		// 2
		if(0 < tmpCourseCnt) {
			// コースチケット
			for(int i = 0; i < tmpCourseCnt ; i++) {
				PdfPCell workTimeName = createTitleCell("施術時間");
				usedTicketTable.addCell(workTimeName);
				PdfPCell usedPriceName = createTitleCell("チケット利用額");
				usedTicketTable.addCell(usedPriceName);
				PdfPCell headCntName = createTitleCell("客数");
				usedTicketTable.addCell(headCntName);
			}
		}

		if(0 < tmpChargeCnt) {
			// チャージチケット
			for(int i = 0; i < tmpChargeCnt ; i++) {
				PdfPCell usedPriceName = createTitleCell("チケット利用額");
				usedTicketTable.addCell(usedPriceName);
				PdfPCell headCntName = createTitleCell("客数");
				usedTicketTable.addCell(headCntName);
			}
		}

		// データ
		for(SalesReportUsedTicketDto utDto : salesUsedTicketItems) {
			PdfPCell dR1c1 = createDataDateCell(utDto.getSalOpenDate());	// 売上営業日
			usedTicketTable.addCell(dR1c1);
			PdfPCell dR1c2 = createDataAmountCell(utDto.getTotal_used_price_dec().setScale(0, BigDecimal.ROUND_HALF_UP).longValue());	// 総利用額
			usedTicketTable.addCell(dR1c2);
			PdfPCell dR1c3 = createDataPersonCell(utDto.getTotal_head());	// 総利用客数
			usedTicketTable.addCell(dR1c3);
			if(0 < tmpCourseCnt) {
				// コースチケット
				List<SalesReportUsedTicketItemDto> courseTicketItems = utDto.getCourseTicketItems();
				for(int i = outputCourseCnt; i < outputCourseCnt + tmpCourseCnt ; i++) {
					SalesReportUsedTicketItemDto corsItem = courseTicketItems.get(i);
					PdfPCell workTimeCell = createDataTimeCell(corsItem.getWorking_mins());
					usedTicketTable.addCell(workTimeCell);
					PdfPCell usedPriceCell = createDataAmountCell(corsItem.getSale_proceeds());
					usedTicketTable.addCell(usedPriceCell);
					PdfPCell headCntCell = createDataPersonCell(corsItem.getHead_count());
					usedTicketTable.addCell(headCntCell);
				}
			}

			if(0 < tmpChargeCnt) {
				// チャージチケット
				List<SalesReportUsedTicketItemDto> chargeTicketItems = utDto.getChargeTicketItems();
				for(int i = outputChargeCnt; i < outputChargeCnt + tmpChargeCnt ; i++) {
					SalesReportUsedTicketItemDto chrgItem = chargeTicketItems.get(i);
					PdfPCell usedPriceCell = createDataAmountCell1(chrgItem.getUsed_price_dec());
					usedTicketTable.addCell(usedPriceCell);
					PdfPCell headCntCell = createDataPersonCell(chrgItem.getHead_count());
					usedTicketTable.addCell(headCntCell);
				}
			}
		}

		// 合計
		PdfPCell dR1c1 = createDataCell( "合計" );
		dR1c1.setHorizontalAlignment(Element.ALIGN_LEFT);
		usedTicketTable.addCell(dR1c1);
		PdfPCell dR1c2 = createDataAmountCell(totalUsedTicketDto.getTotal_used_price_dec().setScale(0, BigDecimal.ROUND_HALF_UP).longValue());	// 総利用額
		usedTicketTable.addCell(dR1c2);
		PdfPCell dR1c3 = createDataPersonCell(totalUsedTicketDto.getTotal_head());	// 総利用客数
		usedTicketTable.addCell(dR1c3);
		if(0 < tmpCourseCnt) {
			// コースチケット
			List<SalesReportUsedTicketItemDto> courseTicketItems = totalUsedTicketDto.getCourseTicketItems();
			for(int i = outputCourseCnt; i < outputCourseCnt + tmpCourseCnt ; i++) {
				SalesReportUsedTicketItemDto corsItem = courseTicketItems.get(i);
				PdfPCell workTimeCell = createDataTimeCell(corsItem.getWorking_mins());
				usedTicketTable.addCell(workTimeCell);
				PdfPCell usedPriceCell = createDataAmountCell(corsItem.getSale_proceeds());
				usedTicketTable.addCell(usedPriceCell);
				PdfPCell headCntCell = createDataPersonCell(corsItem.getHead_count());
				usedTicketTable.addCell(headCntCell);
			}
		}

		if(0 < tmpChargeCnt) {
			// チャージチケット
			List<SalesReportUsedTicketItemDto> chargeTicketItems = totalUsedTicketDto.getChargeTicketItems();
			for(int i = outputChargeCnt; i < outputChargeCnt + tmpChargeCnt ; i++) {
				SalesReportUsedTicketItemDto chrgItem = chargeTicketItems.get(i);
				PdfPCell usedPriceCell = createDataAmountCell1(chrgItem.getUsed_price_dec());
				usedTicketTable.addCell(usedPriceCell);
				PdfPCell headCntCell = createDataPersonCell(chrgItem.getHead_count());
				usedTicketTable.addCell(headCntCell);
			}
		}


		// 表の幅
		usedTicketTable.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
		usedTicketTable.setLockedWidth(true);
		usedTicketTable.setSpacingAfter(TABLE_SPACING_AFTER);
		usedTicketTable.setHeaderRows(2);

		return usedTicketTable;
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
	 * @param 利用チケット 月別データ
	 * @param 利用チケット 合計値データ
	 *
	 * @return テンプフォルダ(絶対パス)
	 * @throws Exception
	 */
	public String createPdf(String title, String tmpFolder , String userName, String userRoleName, String outputDate, String reportUserName, String reportDate,
					List<SalesReportUsedTicketDto> salesUsedTicketItems, SalesReportUsedTicketDto totalUsedTicketDto ) throws Exception {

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


		// コースチケット件数
		int courseTicketCnt = salesUsedTicketItems.get(0).getCourseTicketItems().size();

		// チャージチケット件数
		int chargeTicketCnt = salesUsedTicketItems.get(0).getChargeTicketItems().size();


		if(0 == courseTicketCnt + chargeTicketCnt) {
			// 利用チケットがない場合
			doc.add(createNousedTable(salesUsedTicketItems, totalUsedTicketDto));
			doc.close();
			return dir;
		}

		int outputCourseCnt = 0;		// コースチケット出力済み件数
		int outputChargeCnt = 0;		// チャージチケット出力済み件数

		int MAX_COLUMN_COUNT = 10;		// 1ページあたりの最大出力件数
		int MAX_COURSE_PAGE = 3;		// コースチケット 1ページあたりの最大出力数
		int COURSE_COLUMN = 3;			// コースチケット 1件あたりの出力列数
		int CHARGE_COLUMN = 2;			// チャージチケット 1件あたりの出力列数

		while(courseTicketCnt > outputCourseCnt || chargeTicketCnt > outputChargeCnt) {

			int outputCol = 0;		// 出力列数

			int tmpCourseCnt = 0;	// コースチケット 出力件数
			int tmpChargeCnt = 0;	// チャージチケット 出力件数

			for(int ii = 0 ; ii < MAX_COURSE_PAGE; ii++) {

				if(courseTicketCnt <= outputCourseCnt + tmpCourseCnt)
					break;	// 全件数 出力済み

				tmpCourseCnt++;
				outputCol += COURSE_COLUMN;
			}	// End of for

			if(CHARGE_COLUMN <= MAX_COLUMN_COUNT - outputCol && courseTicketCnt <= outputCourseCnt + tmpCourseCnt ) {
				int remainderCnt = (MAX_COLUMN_COUNT - outputCol) / CHARGE_COLUMN;
				for(int jj=0; jj < remainderCnt; jj++) {

					if(chargeTicketCnt <= outputChargeCnt + tmpChargeCnt)
						break;	// 全件数 出力済み

					tmpChargeCnt++;
					outputCol += CHARGE_COLUMN;
				}	// End of for
			}

			// PDF出力
			doc.add(createTicketTable(outputCol, outputCourseCnt, tmpCourseCnt, outputChargeCnt, tmpChargeCnt, salesUsedTicketItems, totalUsedTicketDto));

			// 改ページ
			doc.newPage();

			outputCourseCnt += tmpCourseCnt;
			outputChargeCnt += tmpChargeCnt;

		}	// End of while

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
		this.salesDailySummaryDao.createHmma02103STaskSalesStaffTemp(companyCd, officeCd);
		this.salesDailySummaryDao.createHmma02103STaskSalesStaffTempPkey();
		this.salesDailySummaryDao.createIdxHmma02103StaskSalesStaffTempSalesHaUserId();
		this.salesDailySummaryDao.createVacuumAnalyzeHmma02103StaskSalesStaffTemp();

		Thread.sleep(100);
	}

	/**
	 * テンポラリテーブル削除
	 *
	 * @throws InterruptedException
	 */
	public void dropTemporaryTable() throws InterruptedException {

		//テンポラリテーブル削除
		this.salesDailySummaryDao.deleteHmma02103STaskSalesTemp();
		this.salesDailySummaryDao.deleteHmma02103STaskSalesStaffTemp();
		//Thread.sleep(100);
	}
}
