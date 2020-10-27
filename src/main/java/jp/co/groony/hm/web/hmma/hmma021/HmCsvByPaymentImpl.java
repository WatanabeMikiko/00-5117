package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesReportMoneyTypesDto;
import jp.co.groony.hm.dto.SalesReportMoneyTypesTicketDto;
import jp.co.groony.hm.logic.HmCsvBase;
import jp.co.groony.hm.logic.HmCsvInterface;
import jp.co.groony.util.GrDate;

/**
 * 店舗別集計-現金／クレジット／商品券CSV出力クラス
 * <p/>
 * 担当別集計-現金／クレジット／商品券CSV出力クラス
 * <p/>
 * 使用クラス
 * <p/>
 *
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma021C3Page
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma021C7Page
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma021C8Page
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma021D3Page
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma021D7Page
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma021D8Page
 */
public class HmCsvByPaymentImpl extends HmCsvBase implements HmCsvInterface {

	/**
	 * CSV出力ヘッダ部（固定部）
	 */
	private static final String[] CSV_FIX_HEADER = { "日付", "総売上", "総来客数",
			"%1$s売上", "指名技術", "指名客数", "指名料", "フリー技術", "フリー客数", "入会金", "店販",
			"店販客数", "社販", "社販客数" };

	/**
	 * 変動部
	 */
	private static final String[] CSV_COLUM = { "商品名(%s)", "客数(%s)" };

	/**
	 * ヘッダ部
	 */
	private List<SalesReportMoneyTypesTicketDto> headerInfo;

	/**
	 * ボディ部
	 */
	private List<SalesReportMoneyTypesDto> bodyInfo;

	/**
	 * フッタ部
	 */
	private SalesReportMoneyTypesDto footerInfo;

	/**
	 * 売上有無
	 */
	private boolean isSales;

	/**
	 * コンストラクタ
	 *
	 * @param headerInfo
	 * @param bodyInfo
	 * @param footerInfo
	 * @param selectType
	 * @param baseDate
	 * @param isPosTerm
	 * @param isEcsite
	 * @param isSales
	 */
	public HmCsvByPaymentImpl(List<SalesReportMoneyTypesTicketDto> headerInfo,
			List<SalesReportMoneyTypesDto> bodyInfo,
			SalesReportMoneyTypesDto footerInfo, SelectType selectType,
			Date baseDate, boolean isPosTerm, boolean isEcsite, boolean isSales) {
		super(selectType, baseDate, isPosTerm, isEcsite);
		this.headerInfo = headerInfo == null ? new ArrayList<SalesReportMoneyTypesTicketDto>()
				: headerInfo;
		this.bodyInfo = bodyInfo;
		this.footerInfo = footerInfo;
		this.isSales = isSales;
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
				+ (headerInfo.size() * CSV_COLUM.length)
				+ (isEcsite() ? EC_COLUM.length : 0)];

		// 固定部を複写
		System.arraycopy(fixHeader, 0, header, 0, printLength);

		// ヘッダ部の売上区分を指定
		switch (getSelectType()) {
		case TYPE_CASH:
			header[3] = String.format(header[3], "現金");
			break;
		case TYPE_CARD:
			header[3] = String.format(header[3], "クレジット");
			break;
		case TYPE_CERTIFICATE:
			header[3] = String.format(header[3], "商品券");
			break;

		default:
			break;
		}

		if (isSales) {

			// 可変部の変動部を設定
			for (SalesReportMoneyTypesTicketDto dto : headerInfo) {
				header[printLength] = String.format(CSV_COLUM[0],
						dto.getGoodsName());
				header[printLength] = String.format(CSV_COLUM[1],
						dto.getGoodsName());
				printLength += CSV_COLUM.length;
			}
		}

		// ECサイト用のヘッダ部を追加
		if (isEcsite()) {
			System.arraycopy(EC_COLUM, 0, header, printLength, EC_COLUM.length);
			printLength += EC_COLUM.length;
		}

		return header;
	}

	@Override
	public List<String[]> printBody() {

		List<String[]> nLine = new ArrayList<String[]>();

		for (SalesReportMoneyTypesDto dto : bodyInfo) {

			List<String> line = new ArrayList<String>();

			// 集計日
			line.add(GrDate.dateToStr(dto.getSalOpenDate(),
					HmConst.FORMAT_YYYYMMDD));
			// 総売上
			line.add(String.valueOf(dto.getTotal_sales()));
			// 総来客数
			line.add(String.valueOf(dto.getTotal_head()));
			// 金種別売上
			line.add(String.valueOf(dto.getTotal_money()));
			// 指名技術
			line.add(String.valueOf(dto.getNominate_tech()));
			// 指名客数
			line.add(String.valueOf(dto.getNominate_count()));
			// 指名料
			line.add(String.valueOf(dto.getNominate_price()));
			// フリー技術
			line.add(String.valueOf(dto.getFree_tech()));
			// フリー客数
			line.add(String.valueOf(dto.getFree_count()));
			// 入会金
			line.add(String.valueOf(dto.getEntrance_price()));
			// 店販金額
			line.add(String.valueOf(dto.getSell_sales()));
			// 店販客数
			line.add(String.valueOf(dto.getSell_count()));
			// 社販金額
			line.add(String.valueOf(dto.getCompany_sales()));
			// 社販客数
			line.add(String.valueOf(dto.getCompany_count()));

			// チケットごと売上
			if (dto.getTicketSalesItems() != null
					&& !dto.getTicketSalesItems().isEmpty()) {
				for (SalesReportMoneyTypesTicketDto sto : dto
						.getTicketSalesItems()) {
					line.add(String.valueOf(sto.getGoodsSales()));
					line.add(String.valueOf(sto.getGoodsHeadCount()));
				}
			}

			// ECサイト契約
			if (isEcsite()) {
				// 送料
				line.add(String.valueOf(dto.getSalPostage()));
				// 手数料
				line.add(String.valueOf(dto.getSalSettlementFee()));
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
		// 総売上
		line.add(String.valueOf(footerInfo.getTotal_sales()));
		// 総来客数
		line.add(String.valueOf(footerInfo.getTotal_head()));
		// 金種別売上
		line.add(String.valueOf(footerInfo.getTotal_money()));
		// 指名技術
		line.add(String.valueOf(footerInfo.getNominate_tech()));
		// 指名客数
		line.add(String.valueOf(footerInfo.getNominate_count()));
		// 指名料
		line.add(String.valueOf(footerInfo.getNominate_price()));
		// フリー技術
		line.add(String.valueOf(footerInfo.getFree_tech()));
		// フリー客数
		line.add(String.valueOf(footerInfo.getFree_count()));
		// 入会金
		line.add(String.valueOf(footerInfo.getEntrance_price()));
		// 店販金額
		line.add(String.valueOf(footerInfo.getSell_sales()));
		// 店販客数
		line.add(String.valueOf(footerInfo.getSell_count()));
		// 社販金額
		line.add(String.valueOf(footerInfo.getCompany_sales()));
		// 社販客数
		line.add(String.valueOf(footerInfo.getCompany_count()));

		// チケットごと売上
		if (footerInfo.getTicketSalesItems() != null
				&& !footerInfo.getTicketSalesItems().isEmpty()) {

			for (SalesReportMoneyTypesTicketDto sto : footerInfo
					.getTicketSalesItems()) {
				line.add(String.valueOf(sto.getGoodsSales()));
				line.add(String.valueOf(sto.getGoodsHeadCount()));
			}
		}

		// ECサイト契約
		if (isEcsite()) {
			// 送料
			line.add(String.valueOf(footerInfo.getSalPostage()));
			// 手数料
			line.add(String.valueOf(footerInfo.getSalSettlementFee()));
		}

		return line.toArray(new String[0]);
	}

}
