/**
 * 売上管理
 * 集計帳票 ロジック
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.NumberFormat;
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
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfWriter;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesReportTotalUpDao;
import jp.co.groony.hm.dto.SalesReportTotalUpDataDto;
import jp.co.groony.hm.dto.SalesReportTotalUpDto;
import jp.co.groony.hm.dto.SalesReportTotalUpGoodsDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 集計帳票 担当別 ロジック
 *
 * @author abe
 *
 */
public class Hmma021D9Logic extends Hmma021Logic {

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
	 * 集計帳票 Dao
	 */
	public SalesReportTotalUpDao salesReportTotalUpDao;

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
//	 * @param 対象 開始日付
//	 * @param 対象 終了日付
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

		String userRoleName = this.salesReportTotalUpDao.selectUserRoleName( companyCd, haUserId );

		return userRoleName;
	}

	/**
	 * 指定された期間の集計データを担当者ごとに取得する
	 * @param 会社コード
	 * @param 店舗グループ番号
	 * @param 期間の開始日
	 * @param 期間の終了日
	 * @return 店舗別集計データ
	 */
	public List<SalesReportTotalUpDataDto> selectSalesReportTotalUpData( Integer companyCd, Integer officeCd, String haUserId, Timestamp startDate, Timestamp endDate ) {

		// 経過日数
		long daysCount = ((endDate.getTime() - startDate.getTime()) / 86400000) + 1;	// 86400000 = 1000 * 60 * 60 * 24

		List<SalesReportTotalUpDto> srcDtoItems = this.salesReportTotalUpDao.selectSalesReportTotalUpTantouData( companyCd, officeCd, haUserId, startDate, daysCount );

		List<SalesReportTotalUpDataDto> dstDtoItems = new ArrayList<SalesReportTotalUpDataDto>();

		// 前受け機能として、消費時売上計上型を判断する
		boolean deposit_flag = false;
		String ret_param = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HM_MAEUKE_SERVICE_ON);
		if (ret_param != null) {
			if (ret_param.equals("on")) {
				deposit_flag = true;
			}
		}

		// データの詰め替え
		Integer beforeSalesNo = null;
		SalesReportTotalUpDataDto dstDto;
		List<SalesReportTotalUpGoodsDto>  gdsDtoItems;
		SalesReportTotalUpGoodsDto gdsDto;
		for(SalesReportTotalUpDto srcDto : srcDtoItems) {
			if(null == beforeSalesNo || false == beforeSalesNo.equals(srcDto.getSales_no())) {
				// 別の会計データの場合
				dstDto = new SalesReportTotalUpDataDto();
				// 会計データコピー
				dstDto.setCompany_cd(srcDto.getCompany_cd());
				dstDto.setOffice_cd(srcDto.getOffice_cd());
				dstDto.setSal_term_id(srcDto.getSal_term_id());
				dstDto.setSales_no(srcDto.getSales_no());
				dstDto.setSal_sales_date(srcDto.getSal_sales_date());
				dstDto.setOf_name(srcDto.getOf_name());
				dstDto.setSal_kaiin_no(srcDto.getSal_kaiin_no());
				dstDto.setKya_name(srcDto.getKya_name());
				dstDto.setSal_company_sales_flag(srcDto.getSal_company_sales_flag());
				dstDto.setSal_ha_user_name(srcDto.getSal_ha_user_name());
				dstDto.setSal_nominate_flg(srcDto.getSal_nominate_flg());

				dstDto.setSal_consumption_tax(0L);

				dstDto.setSal_nominate_flg(false);	// 指名フラグ Default フリー
				dstDto.setSal_nominate_flg_name(SalesReportTotalUpDataDto.SAL_NOMINATE_FREE);	// フリー

				dstDto.setSal_goods_discount_subtotal((long)srcDto.getSad_goods_price() - srcDto.getSad_discount_all());	// 小計 = 売上 - 割引
				dstDto.setSal_discount_all((long)srcDto.getSad_discount_all());		// 割引
				dstDto.setSal_sale_proceeds((long)srcDto.getSad_goods_price() - srcDto.getSale_proceeds_charge());		// 売上
				dstDto.setSal_working_mins(srcDto.getSad_working_mins());			// 施術時間

				dstDto.setSal_course_used((long)srcDto.getSad_course_used());		// チケット利用
				
				dstDto.setSal_monthly_used((long)srcDto.getSad_monthly_used());		// 月会費利用

				dstDto.setSal_group_sales_no(srcDto.getSal_group_sales_no());

				if(true == dstDto.getSal_company_sales_flag()) {
					dstDto.setKya_name("社販");
					dstDto.setSal_nominate_flg_name(SalesReportTotalUpDataDto.SAL_NOMINATE_OTHER);
				}

				dstDto.setSale_proceeds_charge((long)srcDto.getSale_proceeds_charge());	// 利用チャージ

				gdsDto = new SalesReportTotalUpGoodsDto();
				// 商品データコピー
				gdsDto.setSales_details_no(srcDto.getSales_details_no());
				gdsDto.setSad_goods_name(srcDto.getSad_goods_name());
				gdsDto.setSales_round_no_ctd_name(srcDto.getSales_round_no_ctd_name());	//回目 + ". " + 販売時施術名称
				gdsDto.setSad_amount(srcDto.getSad_amount());
				gdsDto.setSad_goods_price(srcDto.getSad_goods_price());
				gdsDto.setSad_discount_all(srcDto.getSad_discount_all());
				gdsDto.setSad_course_used(srcDto.getSad_course_used());
				gdsDto.setSad_monthly_used(srcDto.getSad_monthly_used());
				gdsDto.setSad_goods_total(srcDto.getSad_goods_price() - srcDto.getSad_discount_all());	// 小計 = 売上 - 割引
				gdsDto.setSad_working_mins(srcDto.getSad_working_mins());
				gdsDto.setGds_sales_kbn(srcDto.getGds_sales_kbn());
				if(HmConst.GOODS_SALES_KBN_TECH.equals(srcDto.getGds_sales_kbn())) {
					gdsDto.setGds_sales_kbn_name(SalesReportTotalUpGoodsDto.GDS_SALES_TECH);	// 技術
				}
				else {
					gdsDto.setGds_sales_kbn_name(SalesReportTotalUpGoodsDto.GDS_SALES_SELL);	// 店販
				}

				BigDecimal tmpUnitPrice = BigDecimal.valueOf(gdsDto.getSad_goods_total() / gdsDto.getSad_amount());
				gdsDto.setGds_unit_price(GrStr.fractionSpace(tmpUnitPrice.toString(), 1, "", true));

				if(srcDto.getSad_nominate_flg()) {
					dstDto.setSal_nominate_flg(true);	// 指名あり
					dstDto.setSal_nominate_flg_name(SalesReportTotalUpDataDto.SAL_NOMINATE);	// 指名
				}

				// 前受け機能
//				gdsDto.setSad_discount(srcDto.getSad_discount());
//				gdsDto.setSad_proceeds(srcDto.getSad_proceeds() - srcDto.getSale_proceeds_charge());	// 商品売上
				gdsDto.setSad_discount(srcDto.getSad_discount_all());
				gdsDto.setSad_proceeds(srcDto.getSad_goods_price() - srcDto.getSale_proceeds_charge());	// 商品売上
				gdsDto.setSad_use_prem(srcDto.getSad_use_prem());
				gdsDto.setSad_ded_prem(srcDto.getSad_ded_prem());

				gdsDtoItems = new ArrayList<SalesReportTotalUpGoodsDto>();
				gdsDtoItems.add(gdsDto);

				dstDto.setSalReportTotalUpGoodsDtoItems(gdsDtoItems);
				dstDtoItems.add(dstDto);
			}
			else {
				// 同一会計(別商品)の場合
				gdsDto = new SalesReportTotalUpGoodsDto();
				// 商品データコピー
				gdsDto.setSales_details_no(srcDto.getSales_details_no());
				gdsDto.setSad_goods_name(srcDto.getSad_goods_name());
				gdsDto.setSales_round_no_ctd_name(srcDto.getSales_round_no_ctd_name());	//回目 + ". " + 販売時施術名称
				gdsDto.setSad_amount(srcDto.getSad_amount());
				gdsDto.setSad_goods_price(srcDto.getSad_goods_price());
				gdsDto.setSad_discount_all(srcDto.getSad_discount_all());
				gdsDto.setSad_goods_total(srcDto.getSad_goods_price() - srcDto.getSad_discount_all());	// 小計 = 売上 - 割引
				gdsDto.setSad_course_used(srcDto.getSad_course_used());
				gdsDto.setSad_monthly_used(srcDto.getSad_monthly_used());
				gdsDto.setSad_working_mins(srcDto.getSad_working_mins());
				gdsDto.setGds_sales_kbn(srcDto.getGds_sales_kbn());
				if(HmConst.GOODS_SALES_KBN_TECH.equals(srcDto.getGds_sales_kbn())) {
					gdsDto.setGds_sales_kbn_name(SalesReportTotalUpGoodsDto.GDS_SALES_TECH);	// 技術
				}
				else {
					gdsDto.setGds_sales_kbn_name(SalesReportTotalUpGoodsDto.GDS_SALES_SELL);	// 店販
				}

				BigDecimal tmpUnitPrice = BigDecimal.valueOf(gdsDto.getSad_goods_total() / gdsDto.getSad_amount());
				gdsDto.setGds_unit_price(GrStr.fractionSpace(tmpUnitPrice.toString(), 1, "", true));

				dstDto = dstDtoItems.get(dstDtoItems.size()-1);

				dstDto.setSal_working_mins(dstDto.getSal_working_mins() + srcDto.getSad_working_mins());	// 施術時間
				dstDto.setSal_goods_discount_subtotal(dstDto.getSal_goods_discount_subtotal() + gdsDto.getSad_goods_total());	// 小計
				dstDto.setSal_discount_all(dstDto.getSal_discount_all() + srcDto.getSad_discount_all());	// 割引
				dstDto.setSal_sale_proceeds(dstDto.getSal_sale_proceeds() + (srcDto.getSad_goods_price() - srcDto.getSale_proceeds_charge()));	// 売上

				dstDto.setSal_course_used(dstDto.getSal_course_used() + srcDto.getSad_course_used());		// チケット利用
				
				dstDto.setSal_monthly_used(dstDto.getSal_monthly_used() + srcDto.getSad_monthly_used());		// 月会費利用
				
				dstDto.setSale_proceeds_charge(dstDto.getSale_proceeds_charge() + srcDto.getSale_proceeds_charge());	// 利用チャージ

				if(srcDto.getSad_nominate_flg()) {
					dstDto.setSal_nominate_flg(true);	// 指名あり
					dstDto.setSal_nominate_flg_name(SalesReportTotalUpDataDto.SAL_NOMINATE);	// 指名
				}

				// 前受け機能
//				gdsDto.setSad_discount(srcDto.getSad_discount());
//				gdsDto.setSad_proceeds(srcDto.getSad_proceeds() - srcDto.getSale_proceeds_charge());	// 商品売上
				gdsDto.setSad_discount(srcDto.getSad_discount_all());
				gdsDto.setSad_proceeds(srcDto.getSad_goods_price() - srcDto.getSale_proceeds_charge());	// 商品売上
				gdsDto.setSad_use_prem(srcDto.getSad_use_prem());
				gdsDto.setSad_ded_prem(srcDto.getSad_ded_prem());

				gdsDtoItems = dstDto.getSalReportTotalUpGoodsDtoItems();
				gdsDtoItems.add(gdsDto);
			}

			// 売上計上型に応じた処理を行う（前受け機能）【消費時売上計上型のみ】
			if (deposit_flag == true) {

				// コースチケット利用を売上に計上する
				if (srcDto.getSad_course_used() != 0) {
					Integer use_cource = srcDto.getSad_course_used();
					dstDto.setSal_sale_proceeds(dstDto.getSal_sale_proceeds() + use_cource);
				}
				
				// 月会費利用を売上に計上する
				if (srcDto.getSad_monthly_used() != 0) {
					Integer use_monthly = srcDto.getSad_monthly_used();
					dstDto.setSal_sale_proceeds(dstDto.getSal_sale_proceeds() + use_monthly);
				}

				// チャージ支払を売上に計上する
				if (srcDto.getSal_use_charge() != 0) {
					// 現行の帳票でチャージ支払時にもスタッフの売上として計上されている<BR>
					// よって、「未計上 -> プレミア除いた額の計上」では二重計上になる<BR>
					// Long use_charge = srcDto.getSad_ded_prem().longValue();
					Long use_charge = srcDto.getSad_ded_prem().longValue()
									- srcDto.getSad_goods_price()
									+ srcDto.getSad_proceeds();
					dstDto.setSal_sale_proceeds(dstDto.getSal_sale_proceeds() + use_charge);
				}

				// チケットの売上調整（計上を取り消す -> 前受け金に加算する）
				if (srcDto.getSad_tckt_kbn().equals(HmConst.GDS_TICKET_KBN_COURSE_TICKET)) {
					// コースチケット：チケット購入分を減額
					Integer buy_cource = srcDto.getSad_proceeds();
					dstDto.setSal_sale_proceeds(dstDto.getSal_sale_proceeds() - buy_cource);
				} else if (srcDto.getSad_tckt_kbn().equals(HmConst.GDS_TICKET_KBN_MONTHLY_SUBSCRIPTION_TICKET)) {
					// 月会費：チケット購入分を減額
					Integer buy_monthly = srcDto.getSad_proceeds();
					dstDto.setSal_sale_proceeds(dstDto.getSal_sale_proceeds() - buy_monthly);
				} else if (srcDto.getSad_tckt_kbn().equals(HmConst.GDS_TICKET_KBN_CHARGE_TICKET)) {
					// チャージチケット：全額除外
					dstDto.setSal_sale_proceeds(0L);
				}
			}

			beforeSalesNo = srcDto.getSales_no();

        	//組番号
			dstDto.setSalGroupNo(srcDto.getSalGroupNo());
        	//組客支払者会員番号
			dstDto.setSalKumikyakuPayerKaiinNo(srcDto.getSalKumikyakuPayerKaiinNo());
        	//合算回数
			dstDto.setSalCombineAddCount(srcDto.getSalCombineAddCount());
        	//クレジット合算回数
			dstDto.setSalCombineRenewCount(srcDto.getSalCombineRenewCount());
        	//合算会計回数（予約テーブル）
			dstDto.setRsvSalesCombineCnt(srcDto.getRsvSalesCombineCnt());

        	//返品元レシート番号
			dstDto.setSalReturnedResheetNo(srcDto.getSalReturnedResheetNo());
        	//返品元オフィスコード
			dstDto.setSalReturnedOfficeCd(srcDto.getSalReturnedOfficeCd());
        	//返品元端末ID
			dstDto.setSalReturnedTermId(srcDto.getSalReturnedTermId());

        	//解約販売済コースチケット番号
			dstDto.setCancelSalesCourseTicketsNo(srcDto.getCancelSalesCourseTicketsNo());
        	//解約販売済チャージチケット番号
			dstDto.setCancelSalesChargeTicketsNo(srcDto.getCancelSalesChargeTicketsNo());
		}
		return dstDtoItems;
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
		dstDto.setSal_kaiin_no(null);				// 会員番号
		dstDto.setKya_name(null);					// 顧客名
		dstDto.setSal_company_sales_flag(false);	// 社販フラグ
		dstDto.setSal_ha_user_name(null);			// 担当者名
		dstDto.setSal_working_mins(0L);				// 施術時間
		dstDto.setSal_goods_discount_subtotal(0L);	// 商品割引
		dstDto.setSal_discount_all(0L);				// 会計割引
		dstDto.setSale_proceeds_charge(0L);			// 売上金額[利用チャージ]
		dstDto.setSal_sale_proceeds(0L);			// 売上金額 - 売上金額[利用チャージ]
		dstDto.setSal_consumption_tax(0L);			// 消費税
		dstDto.setSal_course_used(0L);				// コース利用
		dstDto.setSal_monthly_used(0L);				// 毎月の使用

		for(SalesReportTotalUpDataDto srcDto : srcDtoItems) {

			dstDto.setSal_working_mins(dstDto.getSal_working_mins() + srcDto.getSal_working_mins());				// 施術時間
			dstDto.setSal_goods_discount_subtotal(dstDto.getSal_goods_discount_subtotal() + srcDto.getSal_goods_discount_subtotal());	// 商品割引
			dstDto.setSal_discount_all(dstDto.getSal_discount_all() + srcDto.getSal_discount_all());				// 会計割引
			dstDto.setSale_proceeds_charge(dstDto.getSale_proceeds_charge() + srcDto.getSale_proceeds_charge());	// 売上金額[利用チャージ]
			dstDto.setSal_sale_proceeds(dstDto.getSal_sale_proceeds() + srcDto.getSal_sale_proceeds());				// 売上金額 - 売上金額[利用チャージ]
			dstDto.setSal_consumption_tax(dstDto.getSal_consumption_tax() + srcDto.getSal_consumption_tax());		// 消費税
			dstDto.setSal_course_used(dstDto.getSal_course_used() + srcDto.getSal_course_used());					// コース利用
			dstDto.setSal_monthly_used(dstDto.getSal_monthly_used() + srcDto.getSal_monthly_used());				// コース利用
		}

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

		String outputStr = convNumberFormat(outputNum);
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

		String outputStr = convNumberFormat(outputNum) + "円";
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}


	/**
	 * データ項目セル(金額)作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力文字列(数値)
	 * @return PdfPCell
	 */
	private PdfPCell createDataPriceCell(String numStr) {
		String outputNumStr = numStr;
		if(null == outputNumStr || 0 == outputNumStr.length())
			outputNumStr = "0";

		PdfPCell cell = createDataCell(outputNumStr + "円");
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

		String outputStr = convNumberFormat(outputNum) + "分";
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}


	/**
	 * データ項目セル(日付)作成(createPdfにてPdfWriterが作成されていること)
	 * @param 日付
	 * @return PdfPCell
	 */
	private PdfPCell createDataDateCell(Timestamp date) {
		String outputStr = GrDate.timestampToStr(date, "yyyy/MM/dd HH:mm");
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
	 * @param 出力対象日
	 * @param 報告者名
	 * @param 作成日
	 * @param 店舗ごと日別売上データ Dto
	 *
	 * @return テンプフォルダ(絶対パス)
	 * @throws Exception
	 */
	public String createPdf(String title, String tmpFolder , String userName, String userRoleName, String outputDate, String reportUserName, String reportDate,
								List<SalesReportTotalUpDataDto> salReportTotalUpDtoItems, SalesReportTotalUpDataDto totalReportDto) throws Exception {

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
		PdfPTable titleTable = new PdfPTable(8);
		// カラム幅(相対比率 全て同じサイズ)
		int titleTable_width[] = {1,2,1,2,1,2,1,1};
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
		PdfPCell tCell_6 = new PdfPCell(new Phrase(GrStr.trim( reportUserName ), font_gm));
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
			PdfPTable totalUpTable = new PdfPTable(11);
			totalUpTable.setWidths(new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1});

			PdfPCell tuT9 = createTitleCell("ﾚｼｰﾄ番号");
			totalUpTable.addCell(tuT9);
			PdfPCell tuT1 = createTitleCell("会計日時");
			totalUpTable.addCell(tuT1);
			PdfPCell tuT2 = createTitleCell("顧客名");
			totalUpTable.addCell(tuT2);
			PdfPCell tuT3 = createTitleCell("小計");
			totalUpTable.addCell(tuT3);
			PdfPCell tuT4 = createTitleCell("割引");
			totalUpTable.addCell(tuT4);
			PdfPCell tuT10 = createTitleCell("ﾁｬｰｼﾞ利用");
			totalUpTable.addCell(tuT10);
			PdfPCell tuT5 = createTitleCell("売上合計");
			totalUpTable.addCell(tuT5);
			PdfPCell tuT6 = createTitleCell("ｺｰｽﾁｹｯﾄ利用");
			totalUpTable.addCell(tuT6);
			PdfPCell tuT11 = createTitleCell("月会費利用");
			totalUpTable.addCell(tuT11);
			PdfPCell tuT7 = createTitleCell("施術時間");
			totalUpTable.addCell(tuT7);
			PdfPCell tuT8 = createTitleCell("ﾌﾘｰ／指名");
			totalUpTable.addCell(tuT8);

			// レシート番号
			String receiptNo;
			try {
    			// 組客のレシート番号は同じレシート番号（実レシート番号でなく）を使用する
    			if (srcDto.getSal_group_sales_no() != null) {
    				receiptNo = srcDto.getOffice_cd().toString() + "-" + srcDto.getSal_term_id() + "-" + srcDto.getSal_group_sales_no().toString();
    			} else {
    				receiptNo = srcDto.getOffice_cd().toString() + "-" + srcDto.getSal_term_id() + "-" + srcDto.getSales_no().toString();
    			}
			} catch (Exception e) {
				receiptNo = "";
			}
			PdfPCell tuDataC9 = createDataFieldCell(receiptNo);
			totalUpTable.addCell(tuDataC9);
			// 会計日時
			PdfPCell tuDataC1 = createDataDateCell(srcDto.getSal_sales_date());
			totalUpTable.addCell(tuDataC1);
			// 顧客名
			PdfPCell tuDataC2 = createDataFieldCell(srcDto.getKya_name());
			totalUpTable.addCell(tuDataC2);
			// 小計
			PdfPCell tuDataC3 = createDataPriceCell(srcDto.getSal_goods_discount_subtotal());
			totalUpTable.addCell(tuDataC3);
			// 割引
			PdfPCell tuDataC4 = createDataPriceCell(srcDto.getSal_discount_all());
			totalUpTable.addCell(tuDataC4);
			// チャージ利用
			PdfPCell tuDataC10 = createDataPriceCell(srcDto.getSale_proceeds_charge());
			totalUpTable.addCell(tuDataC10);
			// 売上合計
			PdfPCell tuDataC5 = createDataPriceCell(srcDto.getSal_sale_proceeds());
			totalUpTable.addCell(tuDataC5);
			// チケット利用
			PdfPCell tuDataC6 = createDataPriceCell(srcDto.getSal_course_used());
			totalUpTable.addCell(tuDataC6);
			// 月会費利用
			PdfPCell tuDataC11 = createDataPriceCell(srcDto.getSal_monthly_used());
			totalUpTable.addCell(tuDataC11);
			// 施術時間
			PdfPCell tuDataC7 = createDataTimeCell(srcDto.getSal_working_mins());
			totalUpTable.addCell(tuDataC7);
			// フリー／指名
			PdfPCell tuDataC8 = createDataFieldCell(srcDto.getSal_nominate_flg_name());
			totalUpTable.addCell(tuDataC8);

			// 商品ごと
			PdfPCell gdsT1 = createTitleCell("購入商品");
			gdsT1.setColspan(3);
			totalUpTable.addCell(gdsT1);
			PdfPCell gdsT2 = createTitleCell("区分");
			totalUpTable.addCell(gdsT2);
//			PdfPCell gdsT3 = createTitleCell("施術時間");
//			totalUpTable.addCell(gdsT3);
			PdfPCell gdsT4 = createTitleCell("単価");
			totalUpTable.addCell(gdsT4);
			PdfPCell gdsT5 = createTitleCell("数量");
			totalUpTable.addCell(gdsT5);
			PdfPCell gdsT6 = createTitleCell("小計");
			totalUpTable.addCell(gdsT6);
			PdfPCell gdsT8 = createTitleCell("割引");
			totalUpTable.addCell(gdsT8);
			PdfPCell gdsT9 = createTitleCell("商品売上");
			totalUpTable.addCell(gdsT9);
			PdfPCell gdsT7 = createTitleCell("ｺｰｽﾁｹｯﾄ利用");
			totalUpTable.addCell(gdsT7);
			PdfPCell gdsT11 = createTitleCell("月会費利用");
			totalUpTable.addCell(gdsT11);

			List<SalesReportTotalUpGoodsDto> gdsDtoItems = srcDto.getSalReportTotalUpGoodsDtoItems();
			for(SalesReportTotalUpGoodsDto gdsDto : gdsDtoItems) {

				// 購入商品
				PdfPCell gdsDataC1 = null;
				if (gdsDto.getSales_round_no_ctd_name() != null) {
					gdsDataC1 = createDataFieldCell(gdsDto.getSad_goods_name() + "\n " + gdsDto.getSales_round_no_ctd_name());
				} else {
					gdsDataC1 = createDataFieldCell(gdsDto.getSad_goods_name());
				}
				gdsDataC1.setColspan(3);
				totalUpTable.addCell(gdsDataC1);
				// 区分
				PdfPCell gdsDataC2 = createDataFieldCell(gdsDto.getGds_sales_kbn_name());
				totalUpTable.addCell(gdsDataC2);
//				// 施術時間
//				PdfPCell gdsDataC3 = createDataTimeCell((long)gdsDto.getSad_working_mins());
//				totalUpTable.addCell(gdsDataC3);
				// 単価
				PdfPCell gdsDataC4 = createDataPriceCell(gdsDto.getGds_unit_price());
				totalUpTable.addCell(gdsDataC4);
				// 数量
				PdfPCell gdsDataC5 = createDataNumberCell((long)gdsDto.getSad_amount());
				totalUpTable.addCell(gdsDataC5);
				// 小計
				PdfPCell gdsDataC6 = createDataPriceCell((long)gdsDto.getSad_goods_total());
				totalUpTable.addCell(gdsDataC6);
				// 割引
				PdfPCell gdsDataC8 = createDataPriceCell((long)gdsDto.getSad_discount());
				totalUpTable.addCell(gdsDataC8);
				// 商品売上
				PdfPCell gdsDataC9 = createDataPriceCell((long)gdsDto.getSad_proceeds());
				totalUpTable.addCell(gdsDataC9);
				// チケット利用
				PdfPCell gdsDataC7 = createDataPriceCell((long)gdsDto.getSad_course_used());
				totalUpTable.addCell(gdsDataC7);
				// 月会費利用
				PdfPCell gdsDataC11 = createDataPriceCell((long)gdsDto.getSad_monthly_used());
				totalUpTable.addCell(gdsDataC11);
			}	// End of for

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
		PdfPTable ttlTable = new PdfPTable(8);
		ttlTable.setWidths(new int[]{1, 1, 1, 1, 1, 1, 1,1});

		PdfPCell ttlT1 = createTitleCell("");
		ttlTable.addCell(ttlT1);
		PdfPCell ttlT2 = createTitleCell("小計");
		ttlTable.addCell(ttlT2);
		PdfPCell ttlT3 = createTitleCell("割引");
		ttlTable.addCell(ttlT3);
		PdfPCell ttlT7 = createTitleCell("ﾁｬｰｼﾞ利用");
		ttlTable.addCell(ttlT7);
		PdfPCell ttlT4 = createTitleCell("売上合計");
		ttlTable.addCell(ttlT4);
		PdfPCell ttlT5 = createTitleCell("ｺｰｽﾁｹｯﾄ利用");
		ttlTable.addCell(ttlT5);
		PdfPCell ttlT8 = createTitleCell("月会費利用");
		ttlTable.addCell(ttlT8);
		PdfPCell ttlT6 = createTitleCell("施術時間");
		ttlTable.addCell(ttlT6);

		// 合計金額
		PdfPCell ttlDataC1 = createDataFieldCell("合計");
		ttlDataC1.setHorizontalAlignment(Element.ALIGN_RIGHT);
		ttlTable.addCell(ttlDataC1);

		// 小計
		PdfPCell ttlDataC2 = createDataPriceCell(totalReportDto.getSal_goods_discount_subtotal());
		ttlTable.addCell(ttlDataC2);
		// 割引
		PdfPCell ttlDataC3 = createDataPriceCell(totalReportDto.getSal_discount_all());
		ttlTable.addCell(ttlDataC3);
		// チャージ利用
		PdfPCell ttlDataC7= createDataPriceCell(totalReportDto.getSale_proceeds_charge());
		ttlTable.addCell(ttlDataC7);
		// 売上合計
		PdfPCell ttlDataC4 = createDataPriceCell(totalReportDto.getSal_sale_proceeds());
		ttlTable.addCell(ttlDataC4);
		// チケット利用
		PdfPCell ttlDataC5 = createDataPriceCell(totalReportDto.getSal_course_used());
		ttlTable.addCell(ttlDataC5);
		// 月会費利用
		PdfPCell ttlDataC8 = createDataPriceCell(totalReportDto.getSal_monthly_used());
		ttlTable.addCell(ttlDataC8);
		// 施術時間
		PdfPCell ttlDataC6 = createDataTimeCell(totalReportDto.getSal_working_mins());
		ttlTable.addCell(ttlDataC6);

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
	public void createExportFile(String tmpFolder, List<SalesReportTotalUpDataDto> salReportTotalUpDtoItems, SalesReportTotalUpDataDto totalReportDto) throws IOException {

		// ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		// ディレクトリの作成
		GrFile.makeDirectory(dir);

		// エクスポートCSVファイルライターの生成
		CSVWriter csvWriter = new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		// タイトルデータ
		List<String> titleLine = new ArrayList<String>();
		// 会計ごとタイトル
		titleLine.add( "レシート番号" );
		titleLine.add( "会計日時" );
		titleLine.add( "顧客名" );
		titleLine.add( "小計" );
		titleLine.add( "割引" );
		titleLine.add( "チャージ利用" );
		titleLine.add( "売上合計" );
		titleLine.add( "コースチケット利用" );
		titleLine.add( "月会費利用" );
		titleLine.add( "施術時間" );
		titleLine.add( "フリー／指名" );

		titleLine.add( "" );

		// 商品ごとタイトル
		titleLine.add( "購入商品" );
		titleLine.add( "区分" );
		titleLine.add( "単価" );
		titleLine.add( "数量" );
		titleLine.add( "小計" );
		titleLine.add( "割引" );
		titleLine.add( "商品売上" );
		titleLine.add( "コースチケット利用" );
		titleLine.add( "月会費利用" );

		// 合計値タイトル
		List<String> totalTitleLine = new ArrayList<String>();
		totalTitleLine.add( "" );
		totalTitleLine.add( "小計" );
		totalTitleLine.add( "割引" );
		totalTitleLine.add( "チャージ利用" );
		totalTitleLine.add( "売上合計" );
		totalTitleLine.add( "コースチケット利用" );
		totalTitleLine.add( "月会費利用" );
		totalTitleLine.add( "施術時間" );

		// 会計ごとデータ
		List<String>  oneLineData = new ArrayList<String>();

		int cnt = 0;
		for( SalesReportTotalUpDataDto srcDto : salReportTotalUpDtoItems ) {

			if(0 == cnt) {
				// 会計ごとタイトル出力
				csvWriter.writeNext( (String[])titleLine.toArray( new String[0] ) );
			}

			String receiptNo;
			try {
    			// 組客のレシート番号は同じレシート番号（実レシート番号でなく）を使用する
    			if (srcDto.getSal_group_sales_no() != null) {
    				receiptNo = srcDto.getOffice_cd().toString() + "-" + srcDto.getSal_term_id() + "-" + srcDto.getSal_group_sales_no().toString();
    			} else {
    				receiptNo = srcDto.getOffice_cd().toString() + "-" + srcDto.getSal_term_id() + "-" + srcDto.getSales_no().toString();
    			}
			} catch (Exception e) {
				receiptNo = "";
			}

			// レシート番号
			oneLineData.add( receiptNo );
			// 1.会計日時
			oneLineData.add( GrDate.dateToStr(srcDto.getSal_sales_date(), "yyyy/MM/dd HH:mm") );
			// 2.顧客名
			oneLineData.add( srcDto.getKya_name() );
			// 3.小計
			oneLineData.add( String.valueOf(srcDto.getSal_goods_discount_subtotal()) );
			// 4.割引
			oneLineData.add( String.valueOf(srcDto.getSal_discount_all()) );
			// チャージ利用
			oneLineData.add( String.valueOf(srcDto.getSale_proceeds_charge()) );
			// 5.売上合計
			oneLineData.add( String.valueOf(srcDto.getSal_sale_proceeds()) );
			// 6.チケット利用
			oneLineData.add( String.valueOf(srcDto.getSal_course_used()) );
			// 9.月会費利用
			oneLineData.add( String.valueOf(srcDto.getSal_monthly_used()) );
			// 7.施術時間
			oneLineData.add( String.valueOf(srcDto.getSal_working_mins()) );
			// 8.フリー／指名
			oneLineData.add( srcDto.getSal_nominate_flg_name() );

			// CSV出力
			csvWriter.writeNext( (String[])oneLineData.toArray( new String[0] ) );
			oneLineData.clear();

			List<SalesReportTotalUpGoodsDto> gdsDtoItems = srcDto.getSalReportTotalUpGoodsDtoItems();

			for(SalesReportTotalUpGoodsDto gdsDto : gdsDtoItems) {

				oneLineData.add( "" );
				oneLineData.add( "" );
				oneLineData.add( "" );
				oneLineData.add( "" );
				oneLineData.add( "" );
				oneLineData.add( "" );
				oneLineData.add( "" );
				oneLineData.add( "" );
				oneLineData.add( "" );
				oneLineData.add( "" );
				oneLineData.add( "" );
				oneLineData.add( "" );

				// 購入商品
				if (gdsDto.getSales_round_no_ctd_name() != null) {
					oneLineData.add( gdsDto.getSad_goods_name() + " " + gdsDto.getSales_round_no_ctd_name());
				} else {
					oneLineData.add( gdsDto.getSad_goods_name() );
				}
				// 区分
				oneLineData.add( gdsDto.getGds_sales_kbn_name() );
				// 単価
				oneLineData.add( String.valueOf(gdsDto.getGds_unit_price()) );
				// 数量
				oneLineData.add( String.valueOf(gdsDto.getSad_amount()) );
				// 小計
				oneLineData.add( String.valueOf(gdsDto.getSad_goods_total()) );
				// 割引
				oneLineData.add( String.valueOf(gdsDto.getSad_discount()) );
				// 商品売上
				oneLineData.add( String.valueOf(gdsDto.getSad_proceeds()) );
				// チケット利用
				oneLineData.add( String.valueOf(gdsDto.getSad_course_used()) );
				// 月会費利用
				oneLineData.add( String.valueOf(gdsDto.getSad_monthly_used()) );

				// CSV出力
				csvWriter.writeNext( (String[])oneLineData.toArray( new String[0] ) );
				oneLineData.clear();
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

		// 小計
		oneLineData.add( String.valueOf(totalReportDto.getSal_goods_discount_subtotal()) );
		// 割引
		oneLineData.add( String.valueOf(totalReportDto.getSal_discount_all()) );
		// チャージ利用
		oneLineData.add( String.valueOf(totalReportDto.getSale_proceeds_charge()) );
		// 売上合計
		oneLineData.add( String.valueOf(totalReportDto.getSal_sale_proceeds()) );
		// チケット利用
		oneLineData.add( String.valueOf(totalReportDto.getSal_course_used()) );
		// 月会費利用
		oneLineData.add( String.valueOf(totalReportDto.getSal_monthly_used()) );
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

}
