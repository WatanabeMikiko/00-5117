/**
 * 
 */
package jp.co.groony.hm.logic;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.StaffSalesListDto;
import jp.co.groony.util.GrDate;

/**
 * スタッフ別売上一覧CSV出力クラス
 * @author kakuta
 *
 */
public class HmCsvByStaffSalesListImpl extends HmCsvBase implements HmCsvInterface {

	/**
	 * 店舗別売上一覧CSV出力ヘッダ部（日別）
	 */
	private static final String[] CSV_HEADER_DAILY = { "スタッフ別売上一覧", "基準日:%1$s", "作成日:%2$s", "作成者:%3$s", CRLF,
			"店舗名", "スタッフ名", "入金ベース売上", "販売金額", "解約・返品", "売掛金（預かり金種売上）", "売掛入金金額", "ポイント割引" };

	/**
	 * 店舗別売上一覧CSV出力ヘッダ部（月別）
	 */
	private static final String[] CSV_HEADER_MONTHLY = { "スタッフ別売上一覧", "基準月:%1$s", "作成日:%2$s", "作成者:%3$s", CRLF,
			"店舗名", "スタッフ名", "入金ベース売上", "販売金額", "解約・返品", "売掛金（預かり金種売上）", "売掛入金金額", "ポイント割引" };

	/**
	 * スタッフ別売上一覧DTOリスト
	 */
	private List<StaffSalesListDto> sslList;

	/**
	 * 作成日
	 */
	private Date createdDate;

	/**
	 * 作成者
	 */
	private String authorName;

	/**
	 * コンストラクタ
	 * @param selectType	CSV出力区分
	 * @param baseDate		ヘッダ基準日
	 * @param isPosTerm	POS端末使用有無
	 * @param isEcsite		ECサイト契約有無
	 * @param sslList		スタッフ別売上一覧DTOリスト
	 * @param createdDate	作成日
	 * @param authorName	作成者
	 */
	public HmCsvByStaffSalesListImpl(SelectType selectType, Date baseDate, boolean isPosTerm, boolean isEcsite, List<StaffSalesListDto> sslList, Date createdDate, String authorName) {
		super(selectType, baseDate, isPosTerm, isEcsite);
		this.sslList = sslList;
		this.createdDate = createdDate;
		this.authorName = authorName;
	}

	@Override
	public String[] printHeader() {
		// 出力する列幅
		int printLength = 0;

		// ヘッダ部
		String[] header = null;

		// ヘッダ固定部
		String[] fixHeader = null;

		String dateFormat1 = null;
		switch (getSelectType()) {
		case TYPE_DATE:
			fixHeader = CSV_HEADER_DAILY;
			dateFormat1 = GrDate.dateToStr(getBaseDate(), "yyyy/MM/dd(E)");
			break;
		case TYPE_MONTH:
			fixHeader = CSV_HEADER_MONTHLY;
			dateFormat1 = GrDate.dateToStr(getBaseDate(), "yyyy/MM");
			break;
		default:
			return null;
		}

		// 固定部長さ
		printLength = fixHeader.length;

		// 出力用ヘッダ部長さ
		header = new String[printLength];

		// 固定部を複写
		System.arraycopy(fixHeader, 0, header, 0, printLength);

		String dateFormat2 = GrDate.dateToStr(this.createdDate, "yyyy/MM/dd(E)");

		// 固定部の変動部を設定
		for (int index = 0; index < printLength; index++) {
			header[index] = String.format(header[index], dateFormat1, dateFormat2, this.authorName);
		}

		return header;
	}

	@Override
	public List<String[]> printBody() {
		List<String[]> nLine = new ArrayList<String[]>();

		for (StaffSalesListDto dto : sslList) {

			List<String> line = new ArrayList<String>();

			// 店舗名
			line.add(dto.getOfName());

			// スタッフ名
			line.add(dto.getHaUserName());

			// 入金ベース売上
			line.add(String.valueOf(dto.getNyukinBase()));

			// 販売金額
			line.add(String.valueOf(dto.getHanbaiKingaku()));

			// 解約・返品
			line.add(String.valueOf(dto.getKaiyakuHenpin()));

			// 売掛金（預かり金種売上）
			line.add(String.valueOf(dto.getUrikake()));

			// 売掛入金金額
			line.add(String.valueOf(dto.getUrikakeNyukin()));

			// ポイント割引
			line.add(String.valueOf(dto.getPointWaribiki()));

			nLine.add(line.toArray(new String[0]));
		}

		return nLine;
	}

	@Override
	public String[] printFooter() {

		//入金ベース売上
		Integer nyukinBaseSum = 0;
		//販売金額
		Integer hanbaiKingakuSum = 0;
		//解約・返品
		Integer kaiyakuHenpinSum = 0;
		//売掛金（預かり金種売上）
		Integer urikakeSum = 0;
		//売掛入金金額
		Integer urikakeNyukinSum = 0;
		//ポイント割引
		Integer pointWaribikiSum = 0;

		for (StaffSalesListDto tslDto : sslList) {
			// 入金ベース売上
			nyukinBaseSum += tslDto.getNyukinBase();
			// 販売金額
			hanbaiKingakuSum += tslDto.getHanbaiKingaku();
			// 解約・返品
			kaiyakuHenpinSum += tslDto.getKaiyakuHenpin();
			// 売掛金（預かり金種売上）
			urikakeSum += tslDto.getUrikake();
			// 売掛入金金額
			urikakeNyukinSum += tslDto.getUrikakeNyukin();
			// ポイント割引
			pointWaribikiSum += tslDto.getPointWaribiki();
		}

		List<String> footer = new ArrayList<String>();

		// 合計
		footer.add("合計");
		footer.add("");
		// 入金ベース売上
		footer.add(String.valueOf(nyukinBaseSum));
		// 販売金額
		footer.add(String.valueOf(hanbaiKingakuSum));
		// 解約・返品
		footer.add(String.valueOf(kaiyakuHenpinSum));
		// 売掛金（預かり金種売上）
		footer.add(String.valueOf(urikakeSum));
		// 売掛入金金額
		footer.add(String.valueOf(urikakeNyukinSum));
		// ポイント割引
		footer.add(String.valueOf(pointWaribikiSum));

		return footer.toArray(new String[0]);
	}

}
