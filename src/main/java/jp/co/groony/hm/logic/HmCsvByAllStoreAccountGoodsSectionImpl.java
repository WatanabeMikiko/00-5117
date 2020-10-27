package jp.co.groony.hm.logic;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.dto.SalesResultsDto;
import jp.co.groony.util.GrDate;

/**
 * 部門別CSV出力クラス
 * <p/>
 * 使用クラス
 * <p/>
 *
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma02180Page
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma02181Page
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma02184Page
 */
public class HmCsvByAllStoreAccountGoodsSectionImpl extends HmCsvBase implements
		HmCsvInterface {

	/**
	 * 部門別CSV出力ヘッダ部
	 */
	private static final String[] CSV_HEADER = { "部門コード", "会社コード", "部門名", "略称名", "表示順序",
			"同期日時", "登録ユーザ", "登録日付", "更新ユーザ", "更新日付"};

	/**
	 * ボディ部
	 */
	private List<GoodsSectionDto> bodyInfo;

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
	public HmCsvByAllStoreAccountGoodsSectionImpl(
			List<GoodsSectionDto> bodyInfo,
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

		for (GoodsSectionDto dto : bodyInfo) {

			List<String> line = new ArrayList<String>();

			// 部門コード
			line.add(String.valueOf(dto.getSectionCd()));

			// 会社コード
			line.add(String.valueOf(dto.getCompanyCd()));

			// 部門名
			line.add(String.valueOf(dto.getSectionName()));

			// 略称名
			line.add(String.valueOf(dto.getSectionNameShort()));

			// 表示順序
			line.add(String.valueOf(dto.getDspOrder()));

			// 同期日時
			line.add(GrDate.timestampToStr(dto.getSyncKeyDate(), FORMAT_YYYYMMDDHHMM));

			// 登録ユーザー
			line.add(String.valueOf(dto.getRegUser()));

			// 登録日付
			line.add(GrDate.timestampToStr(dto.getRegDate(), FORMAT_YYYYMMDDHHMM));

			// 更新ユーザー
			line.add(String.valueOf(dto.getUpdUser()));

			// 更新日付
			line.add(GrDate.timestampToStr(dto.getUpdDate(), FORMAT_YYYYMMDDHHMM));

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
