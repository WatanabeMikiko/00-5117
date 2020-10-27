package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.SalesReportUsedTicketDto;
import jp.co.groony.hm.dto.SalesReportUsedTicketItemDto;
import jp.co.groony.hm.logic.HmCsvBase;
import jp.co.groony.hm.logic.HmCsvInterface;
import jp.co.groony.util.GrDate;

/**
 * 店舗別集計-チケット利用CSV出力クラス
 * <p/>
 * 担当別集計-チケット利用CSV出力クラス
 * <p/>
 * 使用クラス
 * <p/>
 *
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma021C5Page
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma021D5Page
 */
public class HmCsvByUsedTicketImpl extends HmCsvBase implements HmCsvInterface {

	/**
	 * CSV出力ヘッダ部（固定部）
	 */
	private static final String[] CSV_FIX_HEADER = { "日付", "総利用額", "総利用客数" };

	/**
	 * 利用コースチケットヘッダ
	 */
	private static final String[] CSV_COLUM_1 = { "施術時間(%s)", "チケット利用額(%s)",
			"客数(%s)" };

	/**
	 * 利用チャージチケットヘッダ
	 */
	private static final String[] CSV_COLUM_2 = { "チケット利用額(%s)", "客数(%s)" };

	/**
	 * ヘッダ部1
	 */
	private List<GoodsDto> headerInfo1;

	/**
	 * ヘッダ部2
	 */
	private List<GoodsDto> headerInfo2;

	/**
	 * ボディ部
	 */
	private List<SalesReportUsedTicketDto> bodyInfo;

	/**
	 * フッタ部
	 */
	private SalesReportUsedTicketDto footerInfo;

	/**
	 * Hmma021D5Pageモード
	 */
	private boolean hmma021D5PageMode;

	/**
	 * コンストラクタ
	 *
	 * @param headerInfo1
	 * @param headerInfo2
	 * @param bodyInfo
	 * @param footerInfo
	 * @param selectType
	 * @param baseDate
	 * @param isPosTerm
	 * @param isEcsite
	 */
	public HmCsvByUsedTicketImpl(List<GoodsDto> headerInfo1,
			List<GoodsDto> headerInfo2,
			List<SalesReportUsedTicketDto> bodyInfo,
			SalesReportUsedTicketDto footerInfo, SelectType selectType,
			Date baseDate, boolean isPosTerm, boolean isEcsite) {
		super(selectType, baseDate, isPosTerm, isEcsite);
		this.headerInfo1 = headerInfo1 == null ? new ArrayList<GoodsDto>()
				: headerInfo1;
		this.headerInfo2 = headerInfo2 == null ? new ArrayList<GoodsDto>()
				: headerInfo2;
		this.bodyInfo = bodyInfo;
		this.footerInfo = footerInfo;
		this.hmma021D5PageMode = false;
	}

	/**
	 * コンストラクタ
	 *
	 * @param headerInfo1
	 * @param headerInfo2
	 * @param bodyInfo
	 * @param footerInfo
	 * @param selectType
	 * @param baseDate
	 * @param isPosTerm
	 * @param isEcsite
	 */
	public HmCsvByUsedTicketImpl(List<GoodsDto> headerInfo1,
			List<GoodsDto> headerInfo2,
			List<SalesReportUsedTicketDto> bodyInfo,
			SalesReportUsedTicketDto footerInfo, SelectType selectType,
			Date baseDate, boolean isPosTerm, boolean isEcsite, boolean hmma021D5PageMode) {
		this(headerInfo1, headerInfo2, bodyInfo, footerInfo, selectType, baseDate, isPosTerm, isEcsite);
		this.hmma021D5PageMode = hmma021D5PageMode;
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
				+ (headerInfo2.size() * CSV_COLUM_2.length)];

		// 固定部を複写
		System.arraycopy(fixHeader, 0, header, 0, printLength);

		int idx = 0;

		// 利用コースチケット
		for (GoodsDto dto : headerInfo1) {
			header[idx + printLength] = String.format(CSV_COLUM_1[0],
					dto.getGdsGoodsName());

			header[idx + printLength + 1] = String.format(CSV_COLUM_1[1],
					dto.getGdsGoodsName());

			header[idx + printLength + 2] = String.format(CSV_COLUM_1[2],
					dto.getGdsGoodsName());
			idx += CSV_COLUM_1.length;
		}

		// 利用チャージチケット
		for (GoodsDto dto : headerInfo2) {
			header[idx + printLength] = String.format(CSV_COLUM_2[0],
					dto.getGdsGoodsName());

			header[idx + printLength +1] = String.format(CSV_COLUM_2[1],
					dto.getGdsGoodsName());

			idx += CSV_COLUM_2.length;
		}

		return header;
	}

	@Override
	public List<String[]> printBody() {

		List<String[]> nLine = new ArrayList<String[]>();

		for (SalesReportUsedTicketDto dto : bodyInfo) {

			List<String> line = new ArrayList<String>();

			// 売上営業日
			line.add(GrDate.dateToStr(dto.getSalOpenDate(),
					HmConst.FORMAT_YYYYMMDD));

			// 総利用額
			if(this.hmma021D5PageMode) {
				line.add(this.bigDecimalToString0(dto.getTotal_used_price_dec()));
			}else {
				line.add(String.valueOf(dto.getTotal_used_price()));
			}

			// 総来客数
			line.add(String.valueOf(dto.getTotal_head()));

			// 利用コースチケット
			if (dto.getCourseTicketItems() != null
					&& !dto.getCourseTicketItems().isEmpty()) {
				for (SalesReportUsedTicketItemDto sto : dto
						.getCourseTicketItems()) {
					line.add(String.valueOf(sto.getWorking_mins()));
					line.add(String.valueOf(sto.getSale_proceeds()));
					line.add(String.valueOf(sto.getHead_count()));
				}
			}

			// 利用チャージチケット
			if (dto.getChargeTicketItems() != null
					&& !dto.getChargeTicketItems().isEmpty()) {
				for (SalesReportUsedTicketItemDto sto : dto
						.getChargeTicketItems()) {
					if(this.hmma021D5PageMode) {
						line.add(this.bigDecimalToString1(sto.getUsed_price_dec()));
					}else {
						line.add(String.valueOf(sto.getUsed_price()));
					}
					line.add(String.valueOf(sto.getHead_count()));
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

		// 総利用額
		if(this.hmma021D5PageMode) {
			line.add(this.bigDecimalToString0(footerInfo.getTotal_used_price_dec()));
		}else {
			line.add(String.valueOf(footerInfo.getTotal_used_price()));
		}

		// 総来客数
		line.add(String.valueOf(footerInfo.getTotal_head()));

		// 利用コースチケット
		if (footerInfo.getCourseTicketItems() != null
				&& !footerInfo.getCourseTicketItems().isEmpty()) {
			for (SalesReportUsedTicketItemDto sto : footerInfo
					.getCourseTicketItems()) {
				line.add(String.valueOf(sto.getWorking_mins()));
				line.add(String.valueOf(sto.getSale_proceeds()));
				line.add(String.valueOf(sto.getHead_count()));
			}
		}

		// 利用チャージチケット
		if (footerInfo.getChargeTicketItems() != null
				&& !footerInfo.getChargeTicketItems().isEmpty()) {
			for (SalesReportUsedTicketItemDto sto : footerInfo
					.getChargeTicketItems()) {
				if(this.hmma021D5PageMode) {
					line.add(this.bigDecimalToString1(sto.getUsed_price_dec()));
				}else {
					line.add(String.valueOf(sto.getUsed_price()));
				}
				line.add(String.valueOf(sto.getHead_count()));
			}
		}

		return line.toArray(new String[0]);
	}

	/**
	 * BigDecimalをStringにする（小数第一位を四捨五入）
	 * @param val
	 * @return
	 */
	private String bigDecimalToString0(BigDecimal val) {
		if(val == null)return "";
		return val.setScale(0, BigDecimal.ROUND_HALF_UP).toPlainString();
	}

	/**
	 * BigDecimalをStringにする（小数第二位を四捨五入）
	 * @param val
	 * @return
	 */
	private String bigDecimalToString1(BigDecimal val) {
		if(val == null)return "";
		return val.setScale(1, BigDecimal.ROUND_HALF_UP).toPlainString();
	}

}
