package jp.co.groony.hm.logic;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.SalesResultsDto;
import jp.co.groony.util.GrDate;

/**
 * 商品グループCSV出力クラス
 * <p/>
 * 使用クラス
 * <p/>
 *
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma02180Page
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma02181Page
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma02184Page
 */
public class HmCsvByAllStoreAccountGoodsGroupImpl extends HmCsvBase implements
		HmCsvInterface {

	/**
	 * 商品グループCSV出力ヘッダ部
	 */
	private static final String[] CSV_HEADER = { "会社コード", "商品グループ", "店舗グループ", "商品グループ名", "表示順序",
			"作業時間", "売上分類CD", "領収書区分CD", "登録ユーザ", "登録日付", "更新ユーザ", "更新日付", "部門コード", "店舗グループネーム",
			"表示用店舗グループ名", "部門名"};

	/**
	 * ボディ部
	 */
	private List<GoodsGroupDto> bodyInfo;

	/**
	 * フッタ部
	 */
	private SalesResultsDto footerInfo;

//	/**
//	 * 選択店舗名
//	 */
//	private String selectTenpoGroupName;

	/**
	 * 日付時刻フォーマット文字列
	 */
	private static final String FORMAT_YYYYMMDDHHMM = "yyyyMMddHHmm";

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
	public HmCsvByAllStoreAccountGoodsGroupImpl(
			List<GoodsGroupDto> bodyInfo,
			SelectType selectType, Date baseDate,
			boolean isPosTerm, boolean isEcsite) {
		super(selectType, baseDate, isPosTerm, isEcsite);
		this.bodyInfo = bodyInfo;
	}

	@Override
	public String[] printHeader() {

		// 出力する列幅
		int printLength = 0;

		// ヘッダ部
		String[] header = null;

		// ヘッダ固定部
		String[] fixHeader = null;

		fixHeader = CSV_HEADER;

		// 固定部長さ
		printLength = fixHeader.length;

		// 出力用ヘッダ部長さ
		header = new String[printLength];

		// 固定部を複写
		System.arraycopy(fixHeader, 0, header, 0, printLength);

		return header;
	}

	@Override
	public List<String[]> printBody() {

		List<String[]> nLine = new ArrayList<String[]>();

		for (GoodsGroupDto dto : bodyInfo) {

			List<String> line = new ArrayList<String>();

			// 会社コード
			line.add(String.valueOf(dto.getCompanyCd()));

			// 商品グループ
			line.add(String.valueOf(dto.getGoodsGroup()));

			// 店舗グループ
			line.add(String.valueOf(dto.getTenpoGroupNo()));

			// 商品グループ名
			line.add(String.valueOf(dto.getGoodsGroupName()));

			// 表示順序
			line.add(String.valueOf(dto.getDspOrder()));

			// 作業時間
			line.add(GrDate.timestampToStr(dto.getWorkingHours(), FORMAT_YYYYMMDDHHMM));

			// 売上分類CD
			line.add(String.valueOf(dto.getSalesGroupingCd()));

			// 領収書区分CD
			line.add(String.valueOf(dto.getReceiptGroupingCd()));

			// 登録ユーザー
			line.add(String.valueOf(dto.getRegUser()));

			// 登録日付
			line.add(GrDate.timestampToStr(dto.getRegDate(), FORMAT_YYYYMMDDHHMM));

			// 更新ユーザー
			line.add(String.valueOf(dto.getUpdUser()));

			// 登録日付
			line.add(GrDate.timestampToStr(dto.getTimestamp(), FORMAT_YYYYMMDDHHMM));

			// 部門コード
			line.add(String.valueOf(dto.getSectionCd()));

			// 店舗グループネーム
			line.add(String.valueOf(dto.getTenpoGroupName()));

			// 表示用店舗グループ名
			line.add(String.valueOf(dto.getTenpoGroupNameDisp()));

			// 部門名
			line.add(String.valueOf(dto.getSectionName()));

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

		return footer.toArray(new String[0]);
	}

}
