package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesReportDiscountDto;
import jp.co.groony.hm.dto.SalesReportDiscountGoodsDto;
import jp.co.groony.hm.dto.SalesReportDiscountTotalDto;
import jp.co.groony.hm.dto.SalesReportDiscountTicketGoodsDto;
import jp.co.groony.hm.dto.SalesReportDiscountTicketTotalDto;
import jp.co.groony.hm.logic.HmCsvBase;
import jp.co.groony.hm.logic.HmCsvInterface;
import jp.co.groony.util.GrDate;

/**
 * 店舗別集計-割引CSV出力クラス
 * <p/>
 * 担当別集計-割引CSV出力クラス
 * <p/>
 * 使用クラス
 * <p/>
 *
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma021C4Page
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma021D4Page
 */
public class HmCsvByDiscountImpl extends HmCsvBase implements
		HmCsvInterface {

	/**
	 * CSV出力ヘッダ部（固定部）
	 */
	private static final String[] CSV_FIX_HEADER = { "日付", "総割引額", "総割引客数",
			"技術割引(一般)", "店販割引(一般)", "チケット割引(一般)", "合計割引(一般)", "技術割引(POSクーポン)",
			"店販割引(POSクーポン)", "チケット割引(POSクーポン)", "合計割引(POSクーポン)", "合計割引(ポイント)",
			"割引(社販割引)" };

	/**
	 * 商品割引ヘッダ(特定クーポン)
	 */
	private static final String[] CSV_COLUM_1 = { "技術割引(%s)", "店販割引(%s)",
			"チケット割引(%s)" };

	/**
	 * 合計割引ヘッダ(特定クーポン)
	 */
	private static final String[] CSV_COLUM_2 = { "合計割引(%s)" };

	/**
	 * ヘッダ部1
	 */
	private List<SalesReportDiscountGoodsDto> headerInfo1;

	/**
	 * ヘッダ部2
	 */
	private List<SalesReportDiscountTotalDto> headerInfo2;

	/**
	 * 商品割引ヘッダ(割引券)
	 */
	private static final String[] CSV_COLUM_3 = { "技術割引(%s)", "店販割引(%s)",
			"チケット割引(%s)" };

	/**
	 * 合計割引ヘッダ(割引券)
	 */
	private static final String[] CSV_COLUM_4 = { "合計割引(%s)" };

	/**
	 * ヘッダ部3
	 */
	private List<SalesReportDiscountTicketGoodsDto> headerInfo3;

	/**
	 * ヘッダ部4
	 */
	private List<SalesReportDiscountTicketTotalDto> headerInfo4;

	/**
	 * ボディ部
	 */
	private List<SalesReportDiscountDto> bodyInfo;

	/**
	 * フッタ部
	 */
	private SalesReportDiscountDto footerInfo;

	/**
	 * コンストラクタ
	 *
	 * @param headerInfo1
	 * @param headerInfo2
	 * @param headerInfo3
	 * @param headerInfo4
	 * @param bodyInfo
	 * @param footerInfo
	 * @param selectType
	 * @param baseDate
	 * @param isPosTerm
	 * @param isEcsite
	 */
	public HmCsvByDiscountImpl(
			List<SalesReportDiscountGoodsDto> headerInfo1,
			List<SalesReportDiscountTotalDto> headerInfo2,
			List<SalesReportDiscountTicketGoodsDto> headerInfo3,
			List<SalesReportDiscountTicketTotalDto> headerInfo4,
			List<SalesReportDiscountDto> bodyInfo,
			SalesReportDiscountDto footerInfo, SelectType selectType,
			Date baseDate, boolean isPosTerm, boolean isEcsite) {
		super(selectType, baseDate, isPosTerm, isEcsite);
		this.headerInfo1 = headerInfo1 == null ? new ArrayList<SalesReportDiscountGoodsDto>() : headerInfo1;
		this.headerInfo2 = headerInfo2 == null ? new ArrayList<SalesReportDiscountTotalDto>() : headerInfo2;
		this.headerInfo3 = headerInfo3 == null ? new ArrayList<SalesReportDiscountTicketGoodsDto>() : headerInfo3;
		this.headerInfo4 = headerInfo4 == null ? new ArrayList<SalesReportDiscountTicketTotalDto>() : headerInfo4;
		this.bodyInfo = bodyInfo;
		this.footerInfo = footerInfo;
	}

	@Override
	public String[] printHeader() {

		// 出力する列幅
		int printLength = 0;

		// ヘッダ部
		String[] header = null;

		// ヘッダ固定部
		String[] fixHeader = CSV_FIX_HEADER;

		// 固定部長さ
		printLength = fixHeader.length;

		// 出力用ヘッダ部長さ
		header = new String[printLength
				+ (headerInfo1.size() * CSV_COLUM_1.length)
				+ (headerInfo2.size() * CSV_COLUM_2.length)
				+ (headerInfo3.size() * CSV_COLUM_3.length)
				+ (headerInfo4.size() * CSV_COLUM_4.length)];

		// 固定部を複写
		System.arraycopy(fixHeader, 0, header, 0, printLength);

		int idx = 0;

		// 商品割引(特定クーポン)
		for (SalesReportDiscountGoodsDto dto : headerInfo1) {
			header[idx + printLength] = String.format(CSV_COLUM_1[0],
					dto.getSpecialDiscountName());
			header[idx + printLength + 1] = String.format(CSV_COLUM_1[1],
					dto.getSpecialDiscountName());
			header[idx + printLength + 2] = String.format(CSV_COLUM_1[2],
					dto.getSpecialDiscountName());
			idx += CSV_COLUM_1.length;
		}

		// 合計割引(特定クーポン)
		for (SalesReportDiscountTotalDto dto : headerInfo2) {
			header[idx + printLength] = String.format(CSV_COLUM_2[0],
					dto.getSpecialDiscountName());
			idx += CSV_COLUM_2.length;
		}



		// 商品割引(割引券)
		for (SalesReportDiscountTicketGoodsDto dto : headerInfo3) {
			header[idx + printLength] = String.format(CSV_COLUM_3[0],
					dto.getDiscountTicketTitle());
			header[idx + printLength + 1] = String.format(CSV_COLUM_3[1],
					dto.getDiscountTicketTitle());
			header[idx + printLength + 2] = String.format(CSV_COLUM_3[2],
					dto.getDiscountTicketTitle());
			idx += CSV_COLUM_3.length;
		}

		// 合計割引(割引券)
		for (SalesReportDiscountTicketTotalDto dto : headerInfo4) {
			header[idx + printLength] = String.format(CSV_COLUM_4[0],
					dto.getDiscountTicketTitle());
			idx += CSV_COLUM_4.length;
		}

		return header;
	}

	@Override
	public List<String[]> printBody() {

		List<String[]> nLine = new ArrayList<String[]>();

		for (SalesReportDiscountDto dto : bodyInfo) {

			List<String> line = new ArrayList<String>();

			// 集計日
			line.add(GrDate.dateToStr(dto.getSalOpenDate(),
					HmConst.FORMAT_YYYYMMDD));
			// 総割引
			line.add(String.valueOf(dto.getDiscount_all()));
			// 総来客数
			line.add(String.valueOf(dto.getTotal_head()));
			// 一般割引 技術割引
			line.add(String.valueOf(dto.getDiscount_tech()));
			// 一般割引 店販割引
			line.add(String.valueOf(dto.getDiscount_sell()));
			// 一般割引 チケット割引
			line.add(String.valueOf(dto.getDiscount_ticket()));
			// 一般割引 合計割引
			line.add(String.valueOf(dto.getDiscount_total()));
			// POSクーポン割引 技術割引
			line.add(String.valueOf(dto.getDiscount_coupon_tech()));
			// POSクーポン割引 店販割引
			line.add(String.valueOf(dto.getDiscount_coupon_sell()));
			// POSクーポン割引 チケット割引
			line.add(String.valueOf(dto.getDiscount_coupon_ticket()));
			// POSクーポン割引 合計割引
			line.add(String.valueOf(dto.getCoupon_total()));
			// ポイント割引 合計割引
			line.add(String.valueOf(dto.getUse_point()));
			// 社販割引 合計割引
			line.add(String.valueOf(dto.getDiscount_company()));

			// 特定名目(商品割引)割引
			if (dto.getSpecialGoodsItems() != null
					&& !dto.getSpecialGoodsItems().isEmpty()) {
				for (SalesReportDiscountGoodsDto sto : dto
						.getSpecialGoodsItems()) {
					line.add(String.valueOf(sto.getSpDiscountTech()));
					line.add(String.valueOf(sto.getSpDiscountSell()));
					line.add(String.valueOf(sto.getSpDiscountTicket()));
				}
			}

			// 特定名目(合計割引)割引
			if (dto.getSpecialTotalItems() != null
					&& !dto.getSpecialTotalItems().isEmpty()) {
				for (SalesReportDiscountTotalDto sto : dto
						.getSpecialTotalItems()) {
					line.add(String.valueOf(sto.getSpDiscount()));
				}
			}


			// 割引券(商品割引)割引
			if (dto.getDiscountTicketGoodsItems() != null
					&& !dto.getDiscountTicketGoodsItems().isEmpty()) {
				for (SalesReportDiscountTicketGoodsDto sto : dto
						.getDiscountTicketGoodsItems()) {
					line.add(String.valueOf(sto.getDiscountTicketTech()));
					line.add(String.valueOf(sto.getDiscountTicketSell()));
					line.add(String.valueOf(sto.getDiscountTicketTicket()));
				}
			}

			// 割引券(合計割引)割引
			if (dto.getDiscountTicketTotalItems() != null
					&& !dto.getDiscountTicketTotalItems().isEmpty()) {
				for (SalesReportDiscountTicketTotalDto sto : dto
						.getDiscountTicketTotalItems()) {
					line.add(String.valueOf(sto.getDiscountTicketAll()));
				}
			}

			nLine.add(line.toArray(new String[0]));
		}

		return nLine;
	}

	@Override
	public String[] printFooter() {

		List<String> line = new ArrayList<String>();

		// 固定部
		line.add("合計");
		// 総割引
		line.add(String.valueOf(footerInfo.getDiscount_all()));
		// 総来客数
		line.add(String.valueOf(footerInfo.getTotal_head()));
		// 一般割引 技術割引
		line.add(String.valueOf(footerInfo.getDiscount_tech()));
		// 一般割引 店販割引
		line.add(String.valueOf(footerInfo.getDiscount_sell()));
		// 一般割引 チケット割引
		line.add(String.valueOf(footerInfo.getDiscount_ticket()));
		// 一般割引 合計割引
		line.add(String.valueOf(footerInfo.getDiscount_total()));
		// POSクーポン割引 技術割引
		line.add(String.valueOf(footerInfo.getDiscount_coupon_tech()));
		// POSクーポン割引 店販割引
		line.add(String.valueOf(footerInfo.getDiscount_coupon_sell()));
		// POSクーポン割引 チケット割引
		line.add(String.valueOf(footerInfo.getDiscount_coupon_ticket()));
		// POSクーポン割引 合計割引
		line.add(String.valueOf(footerInfo.getCoupon_total()));
		// ポイント割引 合計割引
		line.add(String.valueOf(footerInfo.getUse_point()));
		// 社販割引 合計割引
		line.add(String.valueOf(footerInfo.getDiscount_company()));

		// 特定名目(商品割引)割引
		if (footerInfo.getSpecialGoodsItems() != null
				&& !footerInfo.getSpecialGoodsItems().isEmpty()) {
			for (SalesReportDiscountGoodsDto sto : footerInfo
					.getSpecialGoodsItems()) {
				line.add(String.valueOf(sto.getSpDiscountTech()));
				line.add(String.valueOf(sto.getSpDiscountSell()));
				line.add(String.valueOf(sto.getSpDiscountTicket()));
			}
		}

		// 特定名目(合計割引)割引
		if (footerInfo.getSpecialTotalItems() != null
				&& !footerInfo.getSpecialTotalItems().isEmpty()) {
			for (SalesReportDiscountTotalDto sto : footerInfo
					.getSpecialTotalItems()) {
				line.add(String.valueOf(sto.getSpDiscount()));
			}
		}


		// 割引券(商品割引)割引
		if (footerInfo.getDiscountTicketGoodsItems() != null
				&& !footerInfo.getDiscountTicketGoodsItems().isEmpty()) {
			for (SalesReportDiscountTicketGoodsDto sto : footerInfo
					.getDiscountTicketGoodsItems()) {
				line.add(String.valueOf(sto.getDiscountTicketTech()));
				line.add(String.valueOf(sto.getDiscountTicketSell()));
				line.add(String.valueOf(sto.getDiscountTicketTicket()));
			}
		}

		// 割引券(合計割引)割引
		if (footerInfo.getDiscountTicketTotalItems() != null
				&& !footerInfo.getDiscountTicketTotalItems().isEmpty()) {
			for (SalesReportDiscountTicketTotalDto sto : footerInfo
					.getDiscountTicketTotalItems()) {
				line.add(String.valueOf(sto.getDiscountTicketAll()));
			}
		}

		return line.toArray(new String[0]);
	}

}
