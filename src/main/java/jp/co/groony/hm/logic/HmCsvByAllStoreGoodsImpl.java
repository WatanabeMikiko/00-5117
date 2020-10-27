package jp.co.groony.hm.logic;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.HikakuJissekiDto;
import jp.co.groony.hm.dto.HikakuJissekiSubDto;
import jp.co.groony.util.GrDate;

/**
 * 全店売上-商品別CSV出力クラス
 * <p/>
 * 使用クラス
 * <p/>
 *
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma021F1Page
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma021F2Page
 */
public class HmCsvByAllStoreGoodsImpl extends HmCsvBase implements
		HmCsvInterface {

	/**
	 * 商品日別売上集計表CSV出力ヘッダ部（日別）
	 */
	private static final String[] CSV_HEADER_DAILY = { "商品日別売上集計表(%4$s)", "%1$s",
			"%2$s(%3$s)", CRLF, "商品名", "販売数(総売上)", "売上高合計(総売上)" };

	/**
	 * 商品月別売上集計表CSV出力ヘッダ部（月別）
	 */
	private static final String[] CSV_HEADER_MONTHLY = { "商品月別売上集計表(%4$s)", "%1$s",
			"%2$s", CRLF, "商品名", "販売数(総売上)", "売上高合計(総売上)" };

	/**
	 * 変動部
	 */
	private static final String[] CSV_COLUM = { "販売数(%s)", "売上高合計(%s)" };

	/**
	 * ヘッダ部
	 */
	private List<HikakuJissekiDto> headerInfo;

	/**
	 * ボディ部
	 */
	private List<HikakuJissekiDto> bodyInfo;

	/**
	 * 選択店舗名
	 */
	private String selectTenpoGroupName;

	/**
	 * 税抜フラグ
	 */
	private boolean isZeinuki;

	/**
	 * コンストラクタ
	 *
	 * @param headerInfo
	 * @param bodyInfo
	 * @param selectTenpoGroupName
	 * @param selectType
	 * @param baseDate
	 * @param isPosTerm
	 * @param isEcsite
	 */
	public HmCsvByAllStoreGoodsImpl(List<HikakuJissekiDto> headerInfo,
			List<HikakuJissekiDto> bodyInfo, String selectTenpoGroupName,
			SelectType selectType, Date baseDate, boolean isPosTerm,
			boolean isEcsite, boolean isZeinuki) {
		super(selectType, baseDate, isPosTerm, isEcsite);
		this.headerInfo = headerInfo == null ? new ArrayList<HikakuJissekiDto>()
				: headerInfo;
		this.bodyInfo = bodyInfo;
		this.selectTenpoGroupName = selectTenpoGroupName;
		this.isZeinuki = isZeinuki;
	}

	@Override
	public String[] printHeader() {

		// 出力する列幅
		int printLength = 0;

		// ヘッダ部
		String[] header = null;

		// ヘッダ固定部
		String[] fixHeader = null;

		String format1 = null;
		String format2 = GrDate.getDayOfWeek(getBaseDate());

		switch (getSelectType()) {
		case TYPE_DATE:
			fixHeader = CSV_HEADER_DAILY;
			format1 = GrDate.dateToStr(getBaseDate(), "yyyy/MM/dd");
			break;
		case TYPE_MONTH:
			fixHeader = CSV_HEADER_MONTHLY;
			format1 = FormatCsvDateFormat(GrDate.dateToStr(getBaseDate(), "yyyy/MM"));
			break;
		default:
			return null;
		}

		// 固定部長さ
		printLength = fixHeader.length;

		// 出力用ヘッダ部長さ
		header = new String[printLength
				+ (headerInfo.size() * CSV_COLUM.length)];

		// 固定部を複写
		System.arraycopy(fixHeader, 0, header, 0, printLength);

		// 固定部の変動部を設定
		for (int index = 0; index < printLength; index++) {
			header[index] = String.format(header[index], selectTenpoGroupName,
					format1, format2, (this.isZeinuki ? "税抜" : "税込"));
		}

		int idx = 0;

		// 可変部の変動部を設定
		for (HikakuJissekiDto dto : headerInfo) {
			header[idx + printLength] = String.format(CSV_COLUM[0],
					dto.getThTenpoGroupName());
			header[idx + printLength + 1] = String.format(CSV_COLUM[1],
					dto.getThTenpoGroupName());
			idx += CSV_COLUM.length;
		}

		return header;
	}

	@Override
	public List<String[]> printBody() {

		List<String[]> nLine = new ArrayList<String[]>();

		for (HikakuJissekiDto dto : bodyInfo) {

			List<String> line = new ArrayList<String>();

			// 商品名
			line.add(dto.getKbnName());

			// 販売数（総計）
			line.add(String.valueOf(dto.getSalCnt1()));

			// 売上高合計（総計）
			line.add(String.valueOf(dto.getSalTotal1()));

			for (HikakuJissekiSubDto sub : dto.getSrSalesTotalCntsItems()) {

				// 販売数（店舗）
				line.add(String.valueOf(sub.getSalCnt2()));

				// 売上高合計（店舗）
				line.add(String.valueOf(sub.getSalTotal2()));

			}

			nLine.add(line.toArray(new String[0]));
		}

		return nLine;
	}

	@Override
	public String[] printFooter() {
		return null;
	}

}
