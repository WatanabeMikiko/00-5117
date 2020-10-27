package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.logic.HmCsvBase;
import jp.co.groony.hm.logic.HmCsvInterface;
import jp.co.groony.hm.web.hmma.hmma021.HikakuDto.DayCntTotal;
import jp.co.groony.util.GrDate;

/**
 * 各種売上-商品別CSV出力クラス
 * <p/>
 * 各種売上-客層別CSV出力クラス
 * <p/>
 * 使用クラス
 * <p/>
 *
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma02113Page
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma02115Page
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma02117Page
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma02133Page
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma02135Page
 * @see jp.co.groony.hm.web.hmma.hmma021.Hmma02137Page
 */
public class HmCsvByVariousSalesImpl extends HmCsvBase implements
		HmCsvInterface {

	/**
	 * 商品別CSV出力ヘッダ部（日別）
	 */
	private static final String[] CSV_HEADER_GOODS_DAILY = { "商品日別一覧（%7$s）", "%1$s",
			"%2$s", CRLF, "%s", "当日販売数(%3$s)", "当日売上高合計(%3$s)", "前日販売数(%4$s)",
			"前日売上高合計(%4$s)", "当日／比較日(%4$s)", "前週販売数(%5$s)", "前週売上高合計(%5$s)",
			"当日／比較日(%5$s)", "前年販売数(%6$s)", "前年売上高合計(%6$s)", "当日／比較日(%6$s)" };

	/**
	 * 商品別CSV出力ヘッダ部（月別） TODO 固定部と可変部を上手に切り分けて表示しなければならない
	 */
	private static final String[] CSV_HEADER_GOODS_MONTHLY = { "商品月別一覧（%7$s）",
			"%1$s", "%2$s", CRLF, "%s", "当月販売数(%3$s)", "当月売上高合計(%3$s)",
			"前月販売数(%4$s)", "前月売上高合計(%4$s)", "当月／比較月(%4$s)", "前年販売数(%5$s)",
			"前年売上高合計(%5$s)", "当月／比較月(%5$s)" };

	/**
	 * 商品別CSV出力ヘッダ部（月別） TODO 固定部と可変部を上手に切り分けて表示しなければならない
	 */
	private static final String[] CSV_HEADER_GOODS_MONTHLY_DOUZIKI = { "商品月別一覧（%7$s）",
			"%1$s", "%2$s", CRLF, "%s", "当月販売数(%3$s)", "当月売上高合計(%3$s)",
			"前月販売数(%4$s)", "前月売上高合計(%4$s)", "当月／比較月(%4$s)",
			"前月同時期販売数(%6$s)", "前月同時期売上高合計(%6$s)", "当月／比較月(%6$s)",
			"前年販売数(%5$s)", "前年売上高合計(%5$s)", "当月／比較月(%5$s)",
			"前年同時期販売数(%8$s)", "前年同時期売上高合計(%8$s)", "当月／比較月(%8$s)"};

	/**
	 * 商品別CSV出力ヘッダ部（会計期間別）
	 */
	private static final String[] CSV_HEADER_GOODS_TERM = { "商品会計期間別一覧（%7$s）",
			"%1$s", "%2$s", CRLF, "%s", "今期販売数(%3$s)", "今期売上高合計(%3$s)",
			"前期販売数(%4$s)", "前期売上高合計(%4$s)", "今期／比較期(%4$s)", "前々期販売数(%5$s)",
			"前々期売上高合計(%5$s)", "今期／比較期(%5$s)" };

	/**
	 * 商品別CSV出力ヘッダ部（会計期間別）
	 */
	private static final String[] CSV_HEADER_GOODS_TERM_DOUZIKI = { "商品会計期間別一覧（%7$s）",
			"%1$s", "%2$s", CRLF, "%s", "今期販売数(%3$s)", "今期売上高合計(%3$s)",
			"前期販売数(%4$s)", "前期売上高合計(%4$s)", "今期／比較期(%4$s)",
			"前期同時期販売数(%6$s)", "前期同時期売上高合計(%6$s)", "今期／比較期(%6$s)",
			"前々期販売数(%5$s)", "前々期売上高合計(%5$s)", "今期／比較期(%5$s)",
			"前々期同時期販売数(%8$s)", "前々期同時期売上高合計(%8$s)", "今期／比較期(%8$s)"};

	/**
	 * 客層別CSV出力ヘッダ部（日別）
	 */
	private static final String[] CSV_HEADER_CUSTOMER_FOOD_DAILY = { "客層日別一覧（%7$s）",
			"%1$s", "%2$s", CRLF, "客層種別", "当日組数(%3$s)", "当日客数(%3$s)",
			"当日客単価(%3$s)", "当日売上高合計(%3$s)", "前日組数(%4$s)", "前日客数(%4$s)",
			"前日客単価(%4$s)", "前日売上高合計(%4$s)", "当日／比較日(%4$s)", "前週組数(%5$s)",
			"前週客数(%5$s)", "前週客単価(%5$s)", "前週売上高合計(%5$s)", "当日／比較日(%5$s)",
			"前年組数(%6$s)", "前年客数(%6$s)", "前年客単価(%6$s)", "前年売上高合計(%6$s)",
			"当日／比較日(%6$s)" };

	/**
	 * 客層別CSV出力ヘッダ部（月別）
	 */
	private static final String[] CSV_HEADER_CUSTOMER_FOOD_MONTHLY = {
			"客層月別一覧（%7$s）", "%1$s", "%2$s", CRLF, "客層種別", "当月組数(%3$s)", "当月客数(%3$s)",
			"当月客単価(%3$s)", "当月売上高合計(%3$s)", "前月組数(%4$s)", "前月客数(%4$s)",
			"前月客単価(%4$s)", "前月売上高合計(%4$s)", "当月／比較月(%4$s)", "前年組数(%5$s)",
			"前年客数(%5$s)", "前年客単価(%5$s)", "前年売上高合計(%5$s)", "当月／比較月(%5$s)" };

	/**
	 * 客層別CSV出力ヘッダ部（月別同時期）
	 */
	private static final String[] CSV_HEADER_CUSTOMER_FOOD_MONTHLY_DOUZIKI = {
			"客層月別一覧（%7$s）", "%1$s", "%2$s", CRLF, "客層種別",
			"当月組数(%3$s)", "当月客数(%3$s)", "当月客単価(%3$s)", "当月売上高合計(%3$s)",
			"前月組数(%4$s)", "前月客数(%4$s)", "前月客単価(%4$s)", "前月売上高合計(%4$s)", "当月／比較月(%4$s)",
			"前月同時期組数(%6$s)", "前月同時期客数(%6$s)", "前月同時期客単価(%6$s)", "前月同時期売上高合計(%6$s)", "当月／比較月(%6$s)",
			"前年組数(%5$s)", "前年客数(%5$s)", "前年客単価(%5$s)", "前年売上高合計(%5$s)", "当月／比較月(%5$s)",
			"前年同時期組数(%8$s)", "前年同時期客数(%8$s)", "前年同時期客単価(%8$s)", "前年同時期売上高合計(%8$s)", "当月／比較月(%8$s)"};

	/**
	 * 客層別CSV出力ヘッダ部（会計期間別）
	 */
	private static final String[] CSV_HEADER_CUSTOMER_FOOD_TERM = {
			"客層会計期間別一覧（%7$s）", "%1$s", "%2$s", CRLF, "客層種別",
			"今期組数(%3$s)", "今期客数(%3$s)", "今期客単価(%3$s)", "今期売上高合計(%3$s)",
			"前期組数(%4$s)", "前期客数(%4$s)", "前期客単価(%4$s)", "前期売上高合計(%4$s)", "当年／比較年(%4$s)",
			"前々期組数(%s)", "前々期客数(%s)", "前々期客単価(%s)", "前々期売上高合計(%s)", "当年／比較年(%s)" };

	/**
	 * 客層別CSV出力ヘッダ部（会計期間別同時期）
	 */
	private static final String[] CSV_HEADER_CUSTOMER_FOOD_TERM_DOUZIKI = {
			"客層会計期間別一覧（%7$s）", "%1$s", "%2$s", CRLF, "客層種別",
			"今期組数(%3$s)", "今期客数(%3$s)", "今期客単価(%3$s)", "今期売上高合計(%3$s)",
			"前期組数(%4$s)", "前期客数(%4$s)", "前期客単価(%4$s)", "前期売上高合計(%4$s)", "当年／比較年(%4$s)",
			"前期同時期組数(%6$s)", "前期同時期客数(%6$s)", "前期同時期客単価(%6$s)", "前期同時期売上高合計(%6$s)", "当年／比較年(%6$s)",
			"前々期組数(%5$s)", "前々期客数(%5$s)", "前々期客単価(%5$s)", "前々期売上高合計(%5$s)", "当年／比較年(%5$s)",
			"前々期同時期組数(%8$s)", "前々期同時期客数(%8$s)", "前々期同時期客単価(%8$s)", "前々期同時期売上高合計(%8$s)", "当年／比較年(%8$s)"};

	/**
	 * 客層別CSV出力ヘッダ部（日別）
	 */
	private static final String[] CSV_HEADER_CUSTOMER_SALON_DAILY = { "客層日別一覧（%7$s）",
			"%1$s", "%2$s", CRLF, "客層種別", "当日客数(%3$s)", "当日客単価(%3$s)",
			"当日売上高合計(%3$s)", "前日客数(%4$s)", "前日客単価(%4$s)", "前日売上高合計(%4$s)",
			"当日／比較日(%4$s)", "前週客数(%5$s)", "前週客単価(%5$s)", "前週売上高合計(%5$s)",
			"当日／比較日(%5$s)", "前年客数(%6$s)", "前年客単価(%6$s)", "前年売上高合計(%6$s)",
			"当日／比較日(%6$s)" };

	/**
	 * 客層別CSV出力ヘッダ部（月別）
	 */
	private static final String[] CSV_HEADER_CUSTOMER_SALON_MONTHLY = {
			"客層月別一覧（%7$s）", "%1$s", "%2$s", CRLF, "客層種別", "当月客数(%3$s)",
			"当月客単価(%3$s)", "当月売上高合計(%3$s)", "前月客数(%4$s)", "前月客単価(%4$s)",
			"前月売上高合計(%4$s)", "当月／比較月(%4$s)", "前年客数(%5$s)", "前年客単価(%5$s)",
			"前年売上高合計(%5$s)", "当月／比較月(%5$s)" };

	/**
	 * 客層別CSV出力ヘッダ部（月別同時期）
	 */
	private static final String[] CSV_HEADER_CUSTOMER_SALON_MONTHLY_DOUZIKI = {
			"客層月別一覧（%7$s）", "%1$s", "%2$s", CRLF, "客層種別",
			"当月客数(%3$s)", "当月客単価(%3$s)", "当月売上高合計(%3$s)",
			"前月客数(%4$s)", "前月客単価(%4$s)", "前月売上高合計(%4$s)", "当月／比較月(%4$s)",
			"前月同時期客数(%6$s)", "前月同時期客単価(%6$s)", "前月同時期売上高合計(%6$s)", "当月／比較月(%6$s)",
			"前年客数(%5$s)", "前年客単価(%5$s)", "前年売上高合計(%5$s)", "当月／比較月(%5$s)",
			"前年同時期客数(%8$s)", "前年同時期客単価(%8$s)", "前年同時期売上高合計(%8$s)", "当月／比較月(%8$s)"};

	/**
	 * 客層別CSV出力ヘッダ部（会計期間別）
	 */
	private static final String[] CSV_HEADER_CUSTOMER_SALON_TERM = {
			"客層会計期間別一覧（%7$s）", "%1$s", "%2$s", CRLF, "客層種別", "今期客数(%3$s)",
			"今期客単価(%3$s)", "今期売上高合計(%3$s)", "前期客数(%4$s)", "前期客単価(%4$s)",
			"前期売上高合計(%4$s)", "当年／比較年(%4$s)", "前々期客数(%5$s)", "前々期客単価(%5$s)",
			"前々期売上高合計(%5$s)", "当年／比較年(%5$s)" };

	/**
	 * 客層別CSV出力ヘッダ部（会計期間別同時期）
	 */
	private static final String[] CSV_HEADER_CUSTOMER_SALON_TERM_DOUZIKI = {
			"客層会計期間別一覧（%7$s）", "%1$s", "%2$s", CRLF, "客層種別",
			"今期客数(%3$s)", "今期客単価(%3$s)", "今期売上高合計(%3$s)",
			"前期客数(%4$s)", "前期客単価(%4$s)", "前期売上高合計(%4$s)", "当年／比較年(%4$s)",
			"前期同時期客数(%6$s)", "前期同時期客単価(%6$s)", "前期同時期売上高合計(%6$s)", "当年／比較年(%6$s)",
			"前々期客数(%5$s)", "前々期客単価(%5$s)", "前々期売上高合計(%5$s)", "当年／比較年(%5$s)",
			"前々期同時期客数(%8$s)", "前々期同時期客単価(%8$s)", "前々期同時期売上高合計(%8$s)", "当年／比較年(%8$s)"};

	/**
	 * ボディ部
	 */
	private List<HikakuDto> bodyInfo;

	/**
	 * 日付1
	 */
	private String date1;

	/**
	 * 日付2
	 */
	private String date2;

	/**
	 * 日付3
	 */
	private String date3;

	/**
	 * 日付4
	 */
	private String date4;

	/**
	 * 日付5
	 */
	private String date5;

	/**
	 * 税抜フラグ
	 */
	private boolean isZeinuki;

	/**
	 * 子画面
	 */
	private boolean isSubWindow;

	/**
	 * 選択店舗名
	 */
	private String selectTenpoGroupName;

	/**
	 * 選択期間名
	 */
	private String selectDate;

	/**
	 * 同時期フラグ
	 */
	private boolean douzikiFlag;

	/**
	 * コンストラクタ
	 *
	 * @param bodyInfo
	 * @param selectType
	 * @param date1
	 * @param date2
	 * @param date3
	 * @param date4
	 * @param baseDate
	 * @param isPosTerm
	 * @param isEcsite
	 * @param isSubWindow
	 */
	public HmCsvByVariousSalesImpl(List<HikakuDto> bodyInfo,
			SelectType selectType, String date1, String date2, String date3,
			String date4, boolean isZeinuki, String selectTenpoGroupName, String selectDate,
			Date baseDate, boolean isPosTerm, boolean isEcsite,
			boolean isSubWindow) {
		super(selectType, baseDate, isPosTerm, isEcsite);
		this.bodyInfo = bodyInfo;
		this.date1 = date1;
		this.date2 = date2;
		this.date3 = date3;
		this.date4 = date4;
		this.date5 = null;
		this.isZeinuki = isZeinuki;
		this.isSubWindow = isSubWindow;
		this.selectTenpoGroupName = selectTenpoGroupName;
		this.selectDate = selectDate;
		this.douzikiFlag = false;
	}

	/**
	 * コンストラクタ
	 *
	 * @param bodyInfo
	 * @param selectType
	 * @param date1
	 * @param date2
	 * @param date3
	 * @param date4
	 * @param date5
	 * @param baseDate
	 * @param isPosTerm
	 * @param isEcsite
	 * @param isSubWindow
	 */
	public HmCsvByVariousSalesImpl(List<HikakuDto> bodyInfo,
			SelectType selectType, String date1, String date2, String date3,
			String date4, String date5, boolean isZeinuki, String selectTenpoGroupName, String selectDate,
			Date baseDate, boolean isPosTerm, boolean isEcsite,
			boolean isSubWindow, boolean douzikiFlag) {
		super(selectType, baseDate, isPosTerm, isEcsite);
		this.bodyInfo = bodyInfo;
		this.date1 = date1;
		this.date2 = date2;
		this.date3 = date3;
		this.date4 = date4;
		this.date5 = date5;
		this.isZeinuki = isZeinuki;
		this.isSubWindow = isSubWindow;
		this.selectTenpoGroupName = selectTenpoGroupName;
		this.selectDate = selectDate;
		this.douzikiFlag = douzikiFlag;
	}

	private class FlexibleCreateHead {

		private String format1;
		private String format2;
		private int loopCount;
		private String yyyyMM;
		public FlexibleCreateHead setFormat1(String format1) {
			this.format1 = format1;
			return this;
		}

		public FlexibleCreateHead setFormat2(String format2) {
			this.format2 = format2;
			return this;
		}

		public FlexibleCreateHead setLoopCount(int loopCount) {
			this.loopCount = loopCount;
			return this;
		}

		public FlexibleCreateHead setTargetYYYYMM(String yyyyMM) {
			this.yyyyMM = yyyyMM;
			return this;
		}

		public List<String> build() {
			List<String> result = new ArrayList<String>();
			for(int i = 0; i < loopCount; i++) {
				int day = i + 1;
				result.add(String.format(format1, yyyyMM + String.format("/%02d", day)));
				result.add(String.format(format2, yyyyMM + String.format("/%02d", day)));
			}
			return result;
		}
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
		case TYPE_DATE:
			fixHeader = CSV_HEADER_GOODS_DAILY;
			break;
		case TYPE_MONTH:
			fixHeader = this.douzikiFlag ? CSV_HEADER_GOODS_MONTHLY_DOUZIKI : CSV_HEADER_GOODS_MONTHLY;
			break;
		case TYPE_MONTH_ADD_DAILY:
			fixHeader = this.douzikiFlag ? CSV_HEADER_GOODS_MONTHLY_DOUZIKI : CSV_HEADER_GOODS_MONTHLY;

			ArrayList<String> work = new ArrayList<String>();
			for(int i = 0; i < fixHeader.length; i++) {
				work.add(fixHeader[i]);
			}

			// 対象月を取得し日数分タイトルを作成する
			int endDay = GrDate.getManthEnd(Integer.valueOf(date1.substring(0, 4)), Integer.valueOf(date1.substring(5, 7)));
			FlexibleCreateHead flexibleCreateHead = new FlexibleCreateHead();
			work.addAll(flexibleCreateHead
					.setFormat1("販売数（%s）")
					.setFormat2("売上高合計(%s)")
					.setLoopCount(endDay)
					.setTargetYYYYMM(date1).build());

			fixHeader = (String[]) work.toArray(new String[work.size()]);
			break;
		case TYPE_TERM:
			fixHeader = this.douzikiFlag ? CSV_HEADER_GOODS_TERM_DOUZIKI : CSV_HEADER_GOODS_TERM;
			break;
		case TYPE_DATE_CUSTOMER:
			fixHeader = isPosTerm() ? CSV_HEADER_CUSTOMER_FOOD_DAILY
					: CSV_HEADER_CUSTOMER_SALON_DAILY;
			break;
		case TYPE_MONTH_CUSTOMER:
			fixHeader = isPosTerm() ? (this.douzikiFlag ? CSV_HEADER_CUSTOMER_FOOD_MONTHLY_DOUZIKI : CSV_HEADER_CUSTOMER_FOOD_MONTHLY)
					: (this.douzikiFlag ? CSV_HEADER_CUSTOMER_SALON_MONTHLY_DOUZIKI : CSV_HEADER_CUSTOMER_SALON_MONTHLY);
			break;
		case TYPE_TERM_CUSTOMER:
			fixHeader = isPosTerm() ? (this.douzikiFlag ? CSV_HEADER_CUSTOMER_FOOD_TERM_DOUZIKI : CSV_HEADER_CUSTOMER_FOOD_TERM)
					: (this.douzikiFlag ? CSV_HEADER_CUSTOMER_SALON_TERM_DOUZIKI : CSV_HEADER_CUSTOMER_SALON_TERM);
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

		if (isSubWindow) {
			// 客層別リンクからきた場合
			header[4] = String.format(header[4], "客層別");
		} else {
			// 通常リンクからきた場合
			header[4] = String.format(header[4], "商品名");
		}

		// 出力項目に日付を設定
		for (int index = 0; index < printLength; index++) {
			header[index] = String.format(header[index], selectTenpoGroupName,
					FormatCsvDateFormat(selectDate), date1, date2, date3, date4, (this.isZeinuki ? "税抜" : "税込"), date5);
		}

		return header;
	}

	@Override
	public List<String[]> printBody() {

		List<String[]> nLine = new ArrayList<String[]>();

		for (HikakuDto dto : bodyInfo) {

			List<String> line = new ArrayList<String>();

			// リスト区分名
			line.add(dto.getKbnName());

			switch (getSelectType()) {
			case TYPE_DATE:
			case TYPE_MONTH:
			case TYPE_MONTH_ADD_DAILY:
			case TYPE_TERM:

				// 基準１列目（販売数）
				line.add(String.valueOf(dto.getSalCnt1()));

				// 基準１列目（売上合計）
				line.add(String.valueOf(dto.getSalTotal1()));

				// ２列目（販売数）
				line.add(String.valueOf(dto.getSalCnt2()));

				// ２列目（売上合計）
				line.add(String.valueOf(dto.getSalTotal2()));

				// ２列目（比較割合）
				line.add(FormatPercent(dto.getSalPercent2()));

				if((getSelectType() == SelectType.TYPE_MONTH || getSelectType() == SelectType.TYPE_MONTH_ADD_DAILY || getSelectType() == SelectType.TYPE_TERM) && this.douzikiFlag){
					// ４列目（販売数）
					line.add(String.valueOf(dto.getSalCnt4()));

					// ４列目（売上合計）
					line.add(String.valueOf(dto.getSalTotal4()));

					// ４列目（比較割合）
					line.add(FormatPercent(dto.getSalPercent4()));
				}

				// ３列目（販売数）
				line.add(String.valueOf(dto.getSalCnt3()));

				// ３列目（売上合計）
				line.add(String.valueOf(dto.getSalTotal3()));

				// ３列目（比較割合）
				line.add(FormatPercent(dto.getSalPercent3()));

				if (getSelectType() == SelectType.TYPE_DATE) {

					// ５列目（販売数）
					line.add(String.valueOf(dto.getSalCnt5()));

					// ５列目（売上合計）
					line.add(String.valueOf(dto.getSalTotal5()));

					// ５列目（比較割合）
					line.add(FormatPercent(dto.getSalPercent5()));
				}

				if((getSelectType() == SelectType.TYPE_MONTH || getSelectType() == SelectType.TYPE_MONTH_ADD_DAILY || getSelectType() == SelectType.TYPE_TERM) && this.douzikiFlag){
					// ５列目（販売数）
					line.add(String.valueOf(dto.getSalCnt5()));

					// ５列目（売上合計）
					line.add(String.valueOf(dto.getSalTotal5()));

					// ５列目（比較割合）
					line.add(FormatPercent(dto.getSalPercent5()));
				}

				if (getSelectType() == SelectType.TYPE_MONTH_ADD_DAILY) {
					int endDay = GrDate.getManthEnd(Integer.valueOf(date1.substring(0, 4)), Integer.valueOf(date1.substring(5, 7)));
					List<DayCntTotal> work = dto.getListFromDaysOfMonth();
					for(int i = 0; i < endDay; i++) {
						line.add(work.get(i).getCnt());
						line.add(work.get(i).getTotal());
					}
				}


				break;

			case TYPE_DATE_CUSTOMER:
			case TYPE_MONTH_CUSTOMER:
			case TYPE_TERM_CUSTOMER:

				if (isPosTerm()) {
					// 基準１列目（来店組数）
					line.add(String.valueOf(dto.getGroupCount1()));
				}

				// 基準１列目（来店人数）
				line.add(String.valueOf(dto.getHeadCount1()));

				// 基準１列目（客単価）
				line.add(RoundOne(String.valueOf(dto.getSalTotalPerHeadCnt1())));

				// 基準１列目（売上合計）
				line.add(String.valueOf(dto.getSalTotal1()));

				if (isPosTerm()) {
					// 基準２列目（来店組数）
					line.add(String.valueOf(dto.getGroupCount2()));
				}

				// 基準２列目（来店人数）
				line.add(String.valueOf(dto.getHeadCount2()));

				// 基準２列目（客単価）
				line.add(RoundOne(String.valueOf(dto.getSalTotalPerHeadCnt2())));

				// 基準２列目（売上合計）
				line.add(String.valueOf(dto.getSalTotal2()));

				// 基準２列目（比較割合）
				line.add(FormatPercent(dto.getSalPercent2()));

				if((this.getSelectType() == SelectType.TYPE_MONTH_CUSTOMER || this.getSelectType() == SelectType.TYPE_TERM_CUSTOMER) && this.douzikiFlag){

					if (isPosTerm()) {
						// 基準４列目（来店組数）
						line.add(String.valueOf(dto.getGroupCount4()));
					}

					// 基準４列目（来店人数）
					line.add(String.valueOf(dto.getHeadCount4()));

					// 基準４列目（客単価）
					line.add(RoundOne(String.valueOf(dto.getSalTotalPerHeadCnt4())));

					// 基準４列目（売上合計）
					line.add(String.valueOf(dto.getSalTotal4()));

					// 基準４列目（比較割合）
					line.add(FormatPercent(dto.getSalPercent4()));

				}

				if (isPosTerm()) {
					// 基準３列目（来店組数）
					line.add(String.valueOf(dto.getGroupCount3()));
				}

				// 基準３列目（来店人数）
				line.add(String.valueOf(dto.getHeadCount3()));

				// 基準３列目（客単価）
				line.add(RoundOne(String.valueOf(dto.getSalTotalPerHeadCnt3())));

				// 基準３列目（売上合計）
				line.add(String.valueOf(dto.getSalTotal3()));

				// 基準３列目（比較割合）
				line.add(FormatPercent(dto.getSalPercent3()));

				if (this.getSelectType() == SelectType.TYPE_DATE_CUSTOMER) {

					if (isPosTerm()) {
						// 基準５列目（来店組数）
						line.add(String.valueOf(dto.getGroupCount5()));
					}

					// 基準５列目（来店人数）
					line.add(String.valueOf(dto.getHeadCount5()));

					// 基準５列目（客単価）
					line.add(RoundOne(String.valueOf(dto.getSalTotalPerHeadCnt5())));

					// 基準５列目（売上合計）
					line.add(String.valueOf(dto.getSalTotal5()));

					// 基準５列目（比較割合）
					line.add(FormatPercent(dto.getSalPercent5()));

				}

				if((this.getSelectType() == SelectType.TYPE_MONTH_CUSTOMER || this.getSelectType() == SelectType.TYPE_TERM_CUSTOMER) && this.douzikiFlag){

					if (isPosTerm()) {
						// 基準５列目（来店組数）
						line.add(String.valueOf(dto.getGroupCount5()));
					}

					// 基準５列目（来店人数）
					line.add(String.valueOf(dto.getHeadCount5()));

					// 基準５列目（客単価）
					line.add(RoundOne(String.valueOf(dto.getSalTotalPerHeadCnt5())));

					// 基準５列目（売上合計）
					line.add(String.valueOf(dto.getSalTotal5()));

					// 基準５列目（比較割合）
					line.add(FormatPercent(dto.getSalPercent5()));

				}

				break;

			default:
				break;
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
