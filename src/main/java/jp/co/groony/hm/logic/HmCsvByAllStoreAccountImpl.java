package jp.co.groony.hm.logic;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsGroupExpDto;
import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.dto.SalesResultsDto;
import jp.co.groony.util.GrDate;

/**
 * 全店売上-会計別予算CSV出力クラス
 * <p/>
 * 使用クラス
 * <p/>
 *
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma02180Page
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma02181Page
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma02184Page
 */
public class HmCsvByAllStoreAccountImpl extends HmCsvBase implements HmCsvInterface {

	/**
	 * 会計別予算実績CSV出力ヘッダ部（時間別）
	 */
	private static final String[] CSV_HEADER_TIMELY = { "会計別予算実績(%5$s)", "%1$s(%2$s)", "営業店舗数／店舗数", " %3$s／%4$s", CRLF,
			"時間", "売上実績", "売上実績累計", "チャージチケット利用", "割引額", "客数", "客数累計", "新規", "リピート", "客単価", "現金売上", "クレジット売上", "商品券売上",
			"売掛売上", "現金売上累計", "クレジット売上累計", "商品券売上累計", "売掛売上累計", "売掛入金", "売掛入金累計" };

	/**
	 * 会計別予算実績CSV出力ヘッダ部（日別）
	 */
	private static final String[] CSV_HEADER_DAILY = { "会計別予算実績(%5$s)", "%1$s", CRLF, "日", "営業店舗数／店舗数", "売上実績",
			"売上実績累計", "チャージチケット利用", "割引額", "目標", "達成度", "客数", "客数累計", "新規", "リピート", "客単価", "現金売上", "クレジット売上", "商品券売上",
			"売掛売上", "現金売上累計", "クレジット売上累計", "商品券売上累計", "売掛売上累計", "売掛入金", "売掛入金累計" };

	/**
	 * 会計別予算実績CSV出力ヘッダ部（月別）
	 */
	private static final String[] CSV_HEADER_MONTHLY = { "会計別予算実績(%5$s)", "%1$s(%2$s)", CRLF, "月", "売上実績", "売上実績累計",
			"チャージチケット利用", "割引額", "目標", "達成度", "客数", "客数累計", "新規", "リピート", "客単価", "現金売上", "クレジット売上", "商品券売上", "売掛売上",
			"現金売上累計", "クレジット売上累計", "商品券売上累計", "売掛売上累計", "売掛入金", "売掛入金累計" };

	/**
	 * 変動部
	 */
	private static final String CSV_COLUM = "%1$s(%2$s)";

	/**
	 * ヘッダ部
	 */
	private List<GoodsGroupDto> headerInfo;

	/**
	 * ヘッダ部（部門）
	 */
	private List<GoodsSectionDto> headerSectionInfo;

	/**
	 * ボディ部
	 */
	private List<SalesResultsDto> bodyInfo;

	/**
	 * フッタ部
	 */
	private SalesResultsDto footerInfo;

	// /**
	// * 選択店舗名
	// */
	// private String selectTenpoGroupName;

	/**
	 * 営業店舗数
	 */
	private Integer openTenpoCnt;

	/**
	 * 店舗数
	 */
	private Integer tenpoCnt;

	/**
	 * 税抜フラグ
	 */
	private boolean isZeinuki;

	/**
	 * コンストラクタ
	 *
	 * @param headerInfo
	 * @param bodyInfo
	 * @param footerInfo
	 * @param selectTenpoGroupName
	 * @param openTenpoCnt
	 * @param tenpoCnt
	 * @param selectType
	 * @param baseDate
	 * @param isPosTerm
	 * @param isEcsite
	 * @param headerSectionInfo
	 */
	public HmCsvByAllStoreAccountImpl(List<GoodsGroupDto> headerInfo, List<SalesResultsDto> bodyInfo,
			SalesResultsDto footerInfo, String selectTenpoGroupName, Integer openTenpoCnt, Integer tenpoCnt,
			boolean isZeinuki, SelectType selectType, Date baseDate, boolean isPosTerm, boolean isEcsite,
			List<GoodsSectionDto> headerSectionInfo) {
		super(selectType, baseDate, isPosTerm, isEcsite);
		this.headerInfo = headerInfo == null ? new ArrayList<GoodsGroupDto>() : headerInfo;
		this.bodyInfo = bodyInfo;
		this.footerInfo = footerInfo;
		// this.selectTenpoGroupName = selectTenpoGroupName;
		this.openTenpoCnt = openTenpoCnt;
		this.tenpoCnt = tenpoCnt;
		this.isZeinuki = isZeinuki;
		this.headerSectionInfo = headerSectionInfo == null ? new ArrayList<GoodsSectionDto>() : headerSectionInfo;
	}

	@Override
	public String[] printHeader() {

		// 出力する列幅
		int printLength = 0;

		// ヘッダ部
		String[] header = null;

		// ヘッダ固定部
		String[] fixHeader = null;

		switch (getSelectType()) {
		case TYPE_TERM:
			fixHeader = CSV_HEADER_TIMELY;
			break;
		case TYPE_DATE:
			fixHeader = CSV_HEADER_DAILY;
			break;
		case TYPE_MONTH:
			fixHeader = CSV_HEADER_MONTHLY;
			break;
		default:
			return null;
		}

		// 固定部長さ
		printLength = fixHeader.length;

		// 出力用ヘッダ部長さ
		header = new String[printLength + (headerInfo.size() * 2) + headerSectionInfo.size()
				+ (isPosTerm() ? POS_COLUM.length : 0) + (isEcsite() ? EC_COLUM.length : 0)];

		// 固定部を複写
		System.arraycopy(fixHeader, 0, header, 0, printLength);

		// POS使用有無の固定部追加
		if (isPosTerm()) {
			System.arraycopy(POS_COLUM, 0, header, printLength, POS_COLUM.length);
			printLength += POS_COLUM.length;
		}

		String dateFormat1 = GrDate.dateToStr(getBaseDate(), "yyyy/MM/dd");
		String dateFormat2 = GrDate.getDayOfWeek(getBaseDate());

		// 固定部の変動部を設定
		for (int index = 0; index < printLength; index++) {
			header[index] = String.format(header[index], dateFormat1, dateFormat2, openTenpoCnt, tenpoCnt,
					(this.isZeinuki ? "税抜" : "税込"));
		}

		// 可変部の変動部を設定
		for (GoodsSectionDto dto : headerSectionInfo) {
			header[printLength] = String.format("%1$s", dto.getSectionName());
			printLength++;
		}

		for (GoodsGroupDto dto : headerInfo) {
			// header[printLength] = String.format(CSV_COLUM,
			// dto.getGoodsGroupName(), selectTenpoGroupName);
			header[printLength] = String.format(CSV_COLUM, dto.getGoodsGroupName(), dto.getTenpoGroupName());
			printLength++;
			header[printLength] = "チャージチケット利用";
			printLength++;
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

		for (SalesResultsDto dto : bodyInfo) {

			List<String> line = new ArrayList<String>();

			switch (getSelectType()) {
			case TYPE_TERM:
				// リスト区分名
				line.add(String.format("%1$tY/%1$tm/%1$td %1$tH時台", dto.getSrTimely()));
				break;
			case TYPE_DATE:
				// リスト区分名
				line.add(FormatCsvDateFormat(GrDate.dateToStr(dto.getSrOpenDate(), "yyyy/MM/dd")));
				// 店舗
				line.add(FormatCsvDateFormat(String.valueOf(dto.getSrOpenTenpoCnt() + "/" + dto.getSrTenpoCnt())));
				break;
			case TYPE_MONTH:
				// リスト区分名
				line.add(FormatCsvDateFormat(GrDate.dateToStr(dto.getSrOpenDate(), "yyyy/MM")));
				break;
			default:
				continue;
			}

			// 売上実績
			line.add(String.valueOf(dto.getSrSalTotal()));

			// 売上実績累計
			line.add(String.valueOf(dto.getSrSalTotalCumulative()));

			// チャージチケット利用
			line.add(String.valueOf(dto.getChargeTicketsUsed()));

			// 割引額
			line.add(String.valueOf(dto.getSrDiscount()));

			if (getSelectType() != SelectType.TYPE_TERM) {

				// 目標
				line.add(String.valueOf(dto.getSrObjectivesProceeds() == null ? "-" : dto.getSrObjectivesProceeds()));

				// 達成度
				// line.add(FormatPercent(dto.getSrAchievement()));
				line.add(dto.getSrAchievementCsvDisp() + "%");
			}

			// 客数
			line.add(String.valueOf(dto.getSrHeadCount()));

			// 客数累計
			line.add(String.valueOf(dto.getSrHeadCountCumulative()));

			// 新規
			line.add(String.valueOf(dto.getSrFirstHeadCount()));

			// リピート
			line.add(String.valueOf(dto.getSrRepeaterHeadCount()));

			// 客単価
			line.add(RoundOne(String.valueOf(dto.getSrSalTotalPerHeadCnt())));

			// 現金売上
			line.add(String.valueOf(dto.getSalSaleProceedsCash()));

			// クレジット売上
			line.add(String.valueOf(dto.getSalSaleProceedsCredit()));

			// 商品券売上
			line.add(String.valueOf(dto.getSalSaleProceedsTicket()));

			// 売掛売上
			line.add(String.valueOf(dto.getSalSaleProceedsReceivable()));

			// 現金売上累計
			line.add(String.valueOf(dto.getSalSaleProceedsCashCumulative()));

			// クレジット売上累計
			line.add(String.valueOf(dto.getSalSaleProceedsCreditCumulative()));

			// 商品券売上累計
			line.add(String.valueOf(dto.getSalSaleProceedsTicketCumulative()));

			// 売掛売上累計
			line.add(String.valueOf(dto.getSalSaleProceedsReceivableCumulative()));

			// 売掛入金
			line.add(String.valueOf(dto.getReceivablePayment()));

			// 売掛入金累計
			line.add(String.valueOf(dto.getReceivablePaymentCumulative()));

			if (isPosTerm()) {
				// 組
				line.add(String.valueOf(dto.getSrGroupCount()));
				// 組単価
				line.add(RoundOne(String.valueOf(dto.getSrSalTotalPerGroupCnt())));
			}

			if (dto.getSrGoodsSectionSalesItems() != null && !dto.getSrGoodsSectionSalesItems().isEmpty()) {
				// 部門別売上
				for (Integer number : dto.getSrGoodsSectionSalesItems()) {
					line.add(String.valueOf(number));
				}
			}

			if (dto.getSrGoodsGroupSalesItems() != null && !dto.getSrGoodsGroupSalesItems().isEmpty()) {
				for (GoodsGroupExpDto number : dto.getSrGoodsGroupSalesItems()) {
					// 商品グループ別割引前売上
					line.add(String.valueOf(number.getGgeSalTotal()));
					// 商品グループ別チャージチケット利用
					line.add(String.valueOf(number.getGoodsGroupChargeTicketsUsed()));
				}
			}

			// ECサイト使用有無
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

		if (footerInfo == null) {
			return null;
		}

		List<String> footer = new ArrayList<String>();

		switch (getSelectType()) {
		case TYPE_TERM:
			footer.add("当日合計");
			break;
		case TYPE_DATE:
		case TYPE_MONTH:
			footer.add("合計");
			break;
		default:
			return null;
		}

		if (getSelectType() == SelectType.TYPE_DATE) {
			footer.add("");
		}

		// 売上実績
		footer.add(String.valueOf(footerInfo.getSrSalTotal()));

		// 売上実績累計
		footer.add("");

		// チャージチケット利用
		footer.add(String.valueOf(footerInfo.getChargeTicketsUsed()));

		// 割引額
		footer.add(String.valueOf(footerInfo.getSrDiscount()));

		if (getSelectType() != SelectType.TYPE_TERM) {

			// 目標
			footer.add(String.valueOf(
					footerInfo.getSrObjectivesProceeds() == null ? "-" : footerInfo.getSrObjectivesProceeds()));

			// 達成度
			// footer.add(FormatPercent(footerInfo.getSrAchievement()));
			footer.add(footerInfo.getSrAchievementCsvDisp() + "%");

		}

		// 客数
		footer.add(String.valueOf(footerInfo.getSrHeadCount()));

		// 客数累計
		footer.add("");

		// 新規
		footer.add(String.valueOf(footerInfo.getSrFirstHeadCount()));

		// リピート
		footer.add(String.valueOf(footerInfo.getSrRepeaterHeadCount()));

		// 客単価
		footer.add(RoundOne(String.valueOf(footerInfo.getSrSalTotalPerHeadCnt())));

		// 現金売上
		footer.add(String.valueOf(footerInfo.getSalSaleProceedsCash()));

		// クレジット売上
		footer.add(String.valueOf(footerInfo.getSalSaleProceedsCredit()));

		// 商品券売上
		footer.add(String.valueOf(footerInfo.getSalSaleProceedsTicket()));

		// 売掛売上
		footer.add(String.valueOf(footerInfo.getSalSaleProceedsReceivable()));

		// 現金売上累計
		footer.add("");

		// クレジット売上累計
		footer.add("");

		// 商品券売上累計
		footer.add("");

		// 売掛売上累計
		footer.add("");

		// 売掛入金
		footer.add(String.valueOf(footerInfo.getReceivablePayment()));

		// 売掛入金累計
		footer.add("");

		// POS端末使用有無
		if (isPosTerm()) {
			footer.add(String.valueOf(footerInfo.getSrSalTotalPerHeadCnt()));
			footer.add(RoundOne(String.valueOf(footerInfo.getSrSalTotalPerGroupCnt())));
		}

		// 合計値の設定
		for (Integer arg : footerInfo.getSrGoodsSectionSalesItems()) {
			footer.add(String.valueOf(arg));
		}

		for (GoodsGroupExpDto arg : footerInfo.getSrGoodsGroupSalesItems()) {
			// 売上
			footer.add(String.valueOf(arg.getGgeSalTotal()));
			// チャージチケット利用
			footer.add(String.valueOf(arg.getGoodsGroupChargeTicketsUsed()));
		}

		// ECサイト使用有無
		if (isEcsite()) {
			// 送料
			footer.add(String.valueOf(footerInfo.getSalPostage()));
			// 手数料
			footer.add(String.valueOf(footerInfo.getSalSettlementFee()));
		}

		return footer.toArray(new String[0]);
	}

}
