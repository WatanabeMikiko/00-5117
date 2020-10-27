/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.Calendar;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsGroupExpDto;
import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.SalesResultsDto;
import jp.co.groony.hm.logic.HmCsvByAllStoreAccountImpl;
import jp.co.groony.hm.logic.HmCsvInterface;
import jp.co.groony.hm.logic.HmCsvLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

/**
 * 会計別予算実績－日別
 *
 * @author shirokawa
 */
public class Hmma02180Page extends Hmma021Page {
	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * 年リスト（売上データ初年度～現年度まで）
	 */
	@PageScope
	public List<FormListDto> yearItems;

	/**
	 * 年リスト 表示ラベル
	 */
	@PageScope
	public String label;

	/**
	 * 年リスト 表示開始位置
	 */
	@PageScope
	public Integer calendarDispIndex;

	/**
	 * 売上実績リスト
	 */
	@PageScope
	public List<SalesResultsDto> srItems;

	/**
	 * 売上実績リストインデックス
	 */
	@PageScope
	public Integer srIndex;

	/**
	 * 日付
	 */
	@PageScope
	@TimestampConverter(pattern = HmConst.FORMAT_YYYYMMDD)
	public Timestamp srOpenDate;

	/**
	 * 曜日コード
	 */
	@PageScope
	public String srWeekCd;

	/**
	 * 曜日テキスト
	 */
	@PageScope
	public String srWeekText;

	/**
	 * 営業店舗数
	 */
	@PageScope
	public Integer srOpenTenpoCnt;

	/**
	 * 店舗数
	 */
	@PageScope
	public Integer srTenpoCnt;

	/**
	 * 割引前売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long srSalGoodsSubtotal;

	/**
	 * 割引額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer srDiscount;

	/**
	 * 売上実績
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long srSalTotal;

	/**
	 * 売上実績累計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long srSalTotalCumulative;

	/**
	 * チャージチケット利用
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long chargeTicketsUsed;

	/**
	 * 現金売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salSaleProceedsCash;

	/**
	 * クレジット売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salSaleProceedsCredit;

	/**
	 * 商品券売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salSaleProceedsTicket;

	/**
	 * 売掛金売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salSaleProceedsReceivable;

	/**
	 * 現金売上累計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salSaleProceedsCashCumulative;

	/**
	 * クレジット売上累計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salSaleProceedsCreditCumulative;

	/**
	 * 商品券売上累計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salSaleProceedsTicketCumulative;

	/**
	 * 売掛金売上累計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salSaleProceedsReceivableCumulative;

	/**
	 * 売掛金入金
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long receivablePayment;

	/**
	 * 売掛入金累計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long receivablePaymentCumulative;

	/**
	 * 目標（表示用）
	 */
	@PageScope
	public String srObjectivesProceedsDisp;

	/**
	 * 達成度
	 */
	@PageScope
	public BigDecimal srAchievement;

	/**
	 * 達成度（表示用）
	 */
	@PageScope
	public String srAchievementDisp;

	/**
	 * 客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer srHeadCount;

	/**
	 * 客数累計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer srHeadCountCumulative;

	/**
	 * 組数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer srGroupCount;

	/**
	 * 新規
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer srFirstHeadCount;

	/**
	 * リピート
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer srRepeaterHeadCount;

	/**
	 * 客単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public String srSalTotalPerHeadCntDisp;

	/**
	 * 組単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public String srSalTotalPerGroupCntDisp;

	/**
	 * 部門リスト
	 */
	@PageScope
	public List<GoodsSectionDto> gsItems;

	/**
	 * 部門インデックス
	 */
	@PageScope
	public Integer gsIndex;

	/**
	 * 部門名
	 */
	@PageScope
	public String sectionName;

	/**
	 * 部門売上リスト
	 */
	@PageScope
	public List<Integer> srGoodsSectionSalesItems;

	/**
	 * 部門売上インデックス
	 */
	@PageScope
	public Integer srGoodsSectionSalesIndex;

	/**
	 * 部門売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer srGoodsSectionSales;

	/**
	 * 商品グループ売上リスト
	 */
	@PageScope
	public List<GoodsGroupExpDto> srGoodsGroupSalesItems;

	/**
	 * 商品グループ売上インデックス
	 */
	@PageScope
	public Integer srGoodsGroupSalesIndex;

	/**
	 * 商品グループ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer ggeSalTotal;

	/**
	 * 商品グループチャージチケット利用
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long goodsGroupChargeTicketsUsed;

	/**
	 * 商品グループリスト
	 */
	@PageScope
	public List<GoodsGroupDto> ggItems;

	/**
	 * 商品グループインデックス
	 */
	@PageScope
	public Integer ggIndex;

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;

	/**
	 * 合計 割引前売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalSrSalGoodsSubtotal;

	/**
	 * 合計 割引額
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer totalSrDiscount;

	/**
	 * 合計 売上実績
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalSrSalTotal;

	/**
	 * 合計 チャージチケット利用
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalChargeTicketsUsed;

	/**
	 * 合計 現金売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalSalSaleProceedsCash;

	/**
	 * 合計 クレジット売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalSalSaleProceedsCredit;

	/**
	 * 合計 商品券売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalSalSaleProceedsTicket;

	/**
	 * 合計 売掛金売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalSalSaleProceedsReceivable;

	/**
	 * 合計 売掛金入金
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalReceivablePayment;

	/**
	 * 合計 目標（表示用）
	 */
	@PageScope
	public String totalSrObjectivesProceedsDisp;

	/**
	 * 合計 達成度（表示用）
	 */
	@PageScope
	public String totalSrAchievementDisp;

	/**
	 * 合計 達成度
	 */
	@PageScope
	public BigDecimal totalSrAchievement;

	/**
	 * 合計 入客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer totalSrHeadCount;

	/**
	 * 合計 組数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer totalSrGroupCount;

	/**
	 * 合計 新規
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer totalSrFirstHeadCount;

	/**
	 * 合計 リピート
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer totalSrRepeaterHeadCount;

	/**
	 * 合計 客単価
	 */
	@PageScope
	public String totalSrSalTotalPerHeadCntDisp;

	/**
	 * 合計 組単価
	 */
	@PageScope
	public String totalSrSalTotalPerGroupCntDisp;

	/**
	 * 合計 部門売上リスト
	 */
	@PageScope
	public List<Integer> totalSrGoodsSectionSalesItems;

	/**
	 * 合計 部門売上インデックス
	 */
	@PageScope
	public Integer totalSrGoodsSectionSalesIndex;

	/**
	 * 合計 部門売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer totalSrGoodsSectionSales;

	/**
	 * 合計 商品グループ売上リスト
	 */
	@PageScope
	public List<GoodsGroupExpDto> totalSrGoodsGroupSalesItems;

	/**
	 * 合計 商品グループ売上インデックス
	 */
	@PageScope
	public Integer totalSrGoodsGroupSalesIndex;

	/**
	 * 今月（年）売上営業日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM")
	public Timestamp srhSalOpenDate;

	/**
	 * 今月（年）売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long srhSalTotal;

	/**
	 * 今月（年）客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer srhHeadCount;

	/**
	 * 今月（年）組数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer srhGroupCount;

	/**
	 * 今月（年）客単価
	 */
	@PageScope
	public String srhSalTotalPerHeadCntDisp;

	/**
	 * 今月（年）組単価
	 */
	@PageScope
	public String srhSalTotalPerGroupCntDisp;

	/**
	 * 前月（年）売上営業日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM")
	public Timestamp srhSalOpenDatePrevious;

	/**
	 * 前月（年）売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long srhSalTotalPrevious;

	/**
	 * 前月（年）入客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer srhHeadCountPrevious;

	/**
	 * 前月（年）組数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer srhGroupCountPrevious;

	/**
	 * 前月（年）客単価
	 */
	@PageScope
	public String srhSalTotalPerHeadCntPreviousDisp;

	/**
	 * 前月（年）組単価
	 */
	@PageScope
	public String srhSalTotalPerGroupCntPreviousDisp;

	/**
	 * 前月（年）売上比
	 */
	@PageScope
	public String srhSalTotalPreviousPercentDisp;

	/**
	 * 前月（年）入客数比
	 */
	@PageScope
	public String srhHeadCountPreviousPercentDisp;

	/**
	 * 前月（年）組数比
	 */
	@PageScope
	public String srhGroupCountPreviousPercentDisp;

	/**
	 * 前月（年）客単価比
	 */
	@PageScope
	public String srhSalTotalPerHeadCntPreviousPercentDisp;

	/**
	 * 前月（年）組単価比
	 */
	@PageScope
	public String srhSalTotalPerGroupCntPreviousPercentDisp;

	/**
	 * 前月（年）同時期売上営業日（表示用）
	 */
	@PageScope
	public String srhSalOpenDateDispPreviousDouziki;

	/**
	 * 前月（年）同時期売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long srhSalTotalPreviousDouziki;

	/**
	 * 前月（年）同時期入客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer srhHeadCountPreviousDouziki;

	/**
	 * 前月（年）同時期組数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer srhGroupCountPreviousDouziki;

	/**
	 * 前月（年）同時期客単価
	 */
	@PageScope
	public String srhSalTotalPerHeadCntPreviousDouzikiDisp;

	/**
	 * 前月（年）同時期組単価
	 */
	@PageScope
	public String srhSalTotalPerGroupCntPreviousDouzikiDisp;

	/**
	 * 前月（年）同時期売上比
	 */
	@PageScope
	public String srhSalTotalPreviousDouzikiPercentDisp;

	/**
	 * 前月（年）同時期入客数比
	 */
	@PageScope
	public String srhHeadCountPreviousDouzikiPercentDisp;

	/**
	 * 前月（年）同時期組数比
	 */
	@PageScope
	public String srhGroupCountPreviousDouzikiPercentDisp;

	/**
	 * 前月（年）同時期客単価比
	 */
	@PageScope
	public String srhSalTotalPerHeadCntPreviousDouzikiPercentDisp;

	/**
	 * 前月（年）同時期組単価比
	 */
	@PageScope
	public String srhSalTotalPerGroupCntPreviousDouzikiPercentDisp;

	/**
	 * 前年同月売上営業日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM")
	public Timestamp srhSalOpenDatePreviousYear;

	/**
	 * 前年同月売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long srhSalTotalPreviousYear;

	/**
	 * 前年同月入客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer srhHeadCountPreviousYear;

	/**
	 * 前年同月組数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer srhGroupCountPreviousYear;

	/**
	 * 前年同月客単価
	 */
	@PageScope
	public String srhSalTotalPerHeadCntPreviousYearDisp;

	/**
	 * 前年同月組単価
	 */
	@PageScope
	public String srhSalTotalPerGroupCntPreviousYearDisp;

	/**
	 * 前年同月売上比
	 */
	@PageScope
	public String srhSalTotalPreviousYearPercentDisp;

	/**
	 * 前年同月入客数比
	 */
	@PageScope
	public String srhHeadCountPreviousYearPercentDisp;

	/**
	 * 前年同月組数比
	 */
	@PageScope
	public String srhGroupCountPreviousYearPercentDisp;

	/**
	 * 前年同月客単価比
	 */
	@PageScope
	public String srhSalTotalPerHeadCntPreviousYearPercentDisp;

	/**
	 * 前年同月組単価比
	 */
	@PageScope
	public String srhSalTotalPerGroupCntPreviousYearPercentDisp;

	/**
	 * 前年同月同時期売上営業日（表示用）
	 */
	@PageScope
	public String srhSalOpenDateDispPreviousYearDouziki;

	/**
	 * 前年同月売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long srhSalTotalPreviousYearDouziki;

	/**
	 * 前年同月入客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer srhHeadCountPreviousYearDouziki;

	/**
	 * 前年同月組数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer srhGroupCountPreviousYearDouziki;

	/**
	 * 前年同月客単価
	 */
	@PageScope
	public String srhSalTotalPerHeadCntPreviousYearDouzikiDisp;

	/**
	 * 前年同月組単価
	 */
	@PageScope
	public String srhSalTotalPerGroupCntPreviousYearDouzikiDisp;

	/**
	 * 前年同月売上比
	 */
	@PageScope
	public String srhSalTotalPreviousYearDouzikiPercentDisp;

	/**
	 * 前年同月入客数比
	 */
	@PageScope
	public String srhHeadCountPreviousYearDouzikiPercentDisp;

	/**
	 * 前年同月組数比
	 */
	@PageScope
	public String srhGroupCountPreviousYearDouzikiPercentDisp;

	/**
	 * 前年同月客単価比
	 */
	@PageScope
	public String srhSalTotalPerHeadCntPreviousYearDouzikiPercentDisp;

	/**
	 * 前年同月組単価比
	 */
	@PageScope
	public String srhSalTotalPerGroupCntPreviousYearDouzikiPercentDisp;

	/**
	 * 手数料
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salSettlementFee;

	/**
	 * 送料
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salPostage;

	/**
	 * 合計 手数料
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalSalSettlementFee;

	/**
	 * 合計 送料
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalSalPostage;

	/**
	 * 合計値格納
	 */
	@PageScope
	public SalesResultsDto totalSrDto;

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	/**
	 * 月間リスト選択した事を示すフラグ（年リストOR月リスト）
	 */
	@PageScope
	public boolean monthlySelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ(表示件数)
	 */
	@PageScope
	public boolean listSelected;

	/**
	 * 利用会社DTO
	 */
	public KounyuServiceDto kounyuServiceDto;

	/**
	 * 売上実績リスト(前月)
	 */
	@PageScope
	public List<SalesResultsDto> srItemsPreviousMonth;

	/**
	 * 売上実績リスト(前年同月)
	 */
	@PageScope
	public List<SalesResultsDto> srItemsPreviousYearMonth;

	/**
	 * 合計値格納(前月)
	 */
	@PageScope
	public SalesResultsDto totalSrDtoPreviousMonth;

	/**
	 * 合計値格納(前月同時期)
	 */
	@PageScope
	public SalesResultsDto totalSrDtoPreviousDouzikiMonth;

	/**
	 * 合計値格納(前年同月)
	 */
	@PageScope
	public SalesResultsDto totalSrDtoPreviousYearMonth;

	/**
	 * 合計値格納(前年同月同時期)
	 */
	@PageScope
	public SalesResultsDto totalSrDtoPreviousYearDouzikiMonth;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 同時期フラグ
	 */
	@PageScope
	public boolean douzikiFlag;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02180";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02180Logic hmma02180Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 年リスト取得
		this.yearItems = this.hmma02180Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());

		Timestamp yesterday = GrDate.addDate(GrDate.getSysTimestamp(), -1);
		// 初期年取得(現年)
		if (null == this.year)
			this.year = Integer.valueOf(GrDate.timestampToStr(yesterday, "yyyy"));
		// 初期月取得(現月)
		if (null == this.month)
			this.month = Integer.valueOf(GrDate.timestampToStr(yesterday, "MM"));

		// ECサイトの契約有無
		this.ecSiteAble = this.hmma02180Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_EC);

		// 店舗グループセット
		this.initTenpoGroup(true);

		// 売上実績作成
		this.createSalesResults();

		// 比較表作成
		this.createHikaku();

		// テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * 描画前処理
	 *
	 * @return
	 * @throws IOException
	 */
	public Class<?> prerender() throws ParseException, IOException {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// カレンダー日付選択時処理
		if (true == this.monthlySelected) {
			this.doCreate();
		}
		// 表示件数リスト選択時処理
		if (true == this.listSelected) {
			this.doCreate();
		}
		// 消費税表示変更時処理
		if (true == this.dispZeinukiChanged) {
			this.doCreate();
		}
		this.monthlySelected = false;
		this.listSelected = false;

		// カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}

	/**
	 * 売上実績作成
	 *
	 * @throws IOException
	 */
	public void createSalesResults() throws ParseException, IOException {

		//今月選択時は同時期フラグtrue
		this.douzikiFlag = (this.year == GrDate.getNowYear() && this.month == GrDate.getNowMonth());

		// //商品グループ取得（表の項目名部分で使用と月間売上実績に設定時のエラーチェックに使用）
		// this.ggItems =
		// this.hmma02180Logic.selectGoodsGroup(this.hansokuUserDto.getCompanyCd(),
		// Integer.valueOf(this.schTenpoGroup));
		//
		// // 部門を取得する
		// this.gsItems =
		// this.hmma02180Logic.selectGoodsSection(this.hansokuUserDto.getCompanyCd());

		if (this.isHmma02180CSV()) {
			// 2018/5/15 added(start)

			// 商品グループ
			// 当月分
			List<GoodsGroupDto> ggItemsNow = null;
			// 前月分
			List<GoodsGroupDto> ggItemsPreviousMonth = null;
			// 前年同月分
			List<GoodsGroupDto> ggItemsPreviousYearMonth = null;

			// 部門リスト
			// 当月分
			List<GoodsSectionDto> gsItemsNow = null;
			// 前月分
			List<GoodsSectionDto> gsItemsPreviousMonth = null;
			// 前年同月分
			List<GoodsSectionDto> gsItemsPreviousYearMonth = null;

			// 2018/5/15 added(end)


			Calendar currentDate = Calendar.getInstance();
			// 当月
			currentDate.setTime(GrDate.changeDate(this.year, this.month, 1));
			Integer thisYear = currentDate.get(Calendar.YEAR);
			Integer thisMonth = currentDate.get(Calendar.MONTH) + 1;

			// 前月
			currentDate.add(Calendar.MONTH, -1);
			Integer previousYear = currentDate.get(Calendar.YEAR);
			Integer prebiousMonth = currentDate.get(Calendar.MONTH) + 1;

			// 前年同月
			currentDate.add(Calendar.YEAR, -1);
			currentDate.add(Calendar.MONTH, 1);
			Integer pastYear = currentDate.get(Calendar.YEAR);
			Integer pastMonth = currentDate.get(Calendar.MONTH) + 1;


			// 2018/5/14 deleted
			// 商品グループ取得（表の項目名部分で使用と月間売上実績に設定時のエラーチェックに使用）
			// this.ggItems = readCSVFileGoodsGroup(thisYear, thisMonth);

			// 2018/5/14 deleted
			// 部門取得
			// this.gsItems = readCSVFileGoodsSection(thisYear, thisMonth);

			// 2018/5/14 added
			// 商品グループ取得
			// 当月
			ggItemsNow = readCSVFileGoodsGroup(thisYear, thisMonth);
			// 前月
			ggItemsPreviousMonth = readCSVFileGoodsGroup(previousYear, prebiousMonth);
			// 前年同月
			ggItemsPreviousYearMonth = readCSVFileGoodsGroup(pastYear, pastMonth);

			// 部門取得
			// 当月分
			gsItemsNow = readCSVFileGoodsSection(thisYear, thisMonth);
			// 前月分
			gsItemsPreviousMonth = readCSVFileGoodsSection(previousYear, prebiousMonth);
			// 前年同月
			gsItemsPreviousYearMonth = readCSVFileGoodsSection(pastYear, pastMonth);

			// 2018/5/14 added(end)

			// 2018/5/15 added(start)
			// CSVファイル読み込みのため、部門、商品グループ、それぞれを当月に設定
			ggItems = this.hmma02180Logic.AryDpCopyGgItems(ggItemsNow);
			gsItems = this.hmma02180Logic.AryDpCopyGsItems(gsItemsNow);
			// 2018/5/15 added(end)

			// CSVから読み込み
			// 当月データをCSVから読み込み
			this.srItems = readCSVFile(thisYear, thisMonth);

			// 2018/5/15 added(start)
			// CSVファイル読み込みのため、部門、商品グループ、それぞれを前月に設定
			ggItems = this.hmma02180Logic.AryDpCopyGgItems(ggItemsPreviousMonth);
			gsItems = this.hmma02180Logic.AryDpCopyGsItems(gsItemsPreviousMonth);
			// 2018/5/15 added(end)

			// 前月データをCSVから読み込み
			this.srItemsPreviousMonth = readCSVFile(previousYear, prebiousMonth);
			if (this.srItemsPreviousMonth != null) {
				// 前月データの合計値を保持
				this.totalSrDtoPreviousMonth = this.srItemsPreviousMonth.get(this.srItemsPreviousMonth.size() - 1);
				if(this.douzikiFlag){
					// 前月同時期データの合計値を保持
					this.totalSrDtoPreviousDouzikiMonth = this.hmma02180Logic.getDouzikiTotal(this.srItemsPreviousMonth, previousYear, prebiousMonth);
				}else{
					// 前月同時期データの初期化
					this.totalSrDtoPreviousDouzikiMonth = null;
				}
			} else {
				// 前月データの初期化
				this.totalSrDtoPreviousMonth = null;
				// 前月同時期データの初期化
				this.totalSrDtoPreviousDouzikiMonth = null;
			}

			// 2018/5/15 added(start)
			// CSVファイル読み込みのため、部門、商品グループ、それぞれを前年同月に設定
			ggItems = this.hmma02180Logic.AryDpCopyGgItems(ggItemsPreviousYearMonth);
			gsItems = this.hmma02180Logic.AryDpCopyGsItems(gsItemsPreviousYearMonth);
			// 2018/5/15 added(end)

			// 前年同月データをCSVから読み込み
			this.srItemsPreviousYearMonth = readCSVFile(pastYear, pastMonth);

			// 最新表形式にするため（指定年月）
			// 2018/5/15 added(start)
			// 部門、商品グループ、それぞれを当月に設定
			ggItems = this.hmma02180Logic.AryDpCopyGgItems(ggItemsNow);
			gsItems = this.hmma02180Logic.AryDpCopyGsItems(gsItemsNow);
			// 2018/5/15 added(end)


			if (this.srItemsPreviousYearMonth != null) {
				// 前年同月データの合計値を保持
				this.totalSrDtoPreviousYearMonth = this.srItemsPreviousYearMonth
						.get(this.srItemsPreviousYearMonth.size() - 1);
				if(this.douzikiFlag){
					// 前年同月同時期データの合計値を保持
					this.totalSrDtoPreviousYearDouzikiMonth = this.hmma02180Logic.getDouzikiTotal(this.srItemsPreviousYearMonth, pastYear, pastMonth);
				}else{
					// 前年同月同時期データの初期化
					this.totalSrDtoPreviousYearDouzikiMonth = null;
				}
			} else {
				// 前年同月データの初期化
				this.totalSrDtoPreviousYearMonth = null;
				// 前年同月同時期データの初期化
				this.totalSrDtoPreviousYearDouzikiMonth = null;
			}
		} else {
			// 商品グループ取得（表の項目名部分で使用と月間売上実績に設定時のエラーチェックに使用）
			this.ggItems = this.hmma02180Logic.selectGoodsGroup(this.hansokuUserDto.getCompanyCd(),
					Integer.valueOf(this.schTenpoGroup));

			// 部門を取得する
			this.gsItems = this.hmma02180Logic.selectGoodsSection(this.hansokuUserDto.getCompanyCd());

			// 月間売上実績取得
			this.srItems = this.hmma02180Logic.selectMonthlySalesResults(this.hansokuUserDto.getCompanyCd(),
					Integer.valueOf(this.schTenpoGroup), this.year, this.month, this.ggItems, this.dispZeinuki,
					this.gsItems);
		}

		// 会計別予算実績取得チェック
		if (this.srItems == null || this.srItems.size() == 0) {
			throw new SRuntimeException("Eapp1216");
		}

		// 月間売上実績の合計行取得
		this.totalSrDto = this.srItems.get(this.srItems.size() - 1);
		// 達成度が0%の場合、"-"表示に
		this.totalSrDto.setSrAchievement(
				totalSrDto.getSrAchievement() == BigDecimal.ZERO ? null : totalSrDto.getSrAchievement());
		this.srItems.remove(this.srItems.size() - 1);

		// 月間売上実績の合計行設定
		this.totalSrSalGoodsSubtotal = this.totalSrDto.getSrSalGoodsSubtotal();
		this.totalSrDiscount = this.totalSrDto.getSrDiscount();
		this.totalSrSalTotal = this.totalSrDto.getSrSalTotal();
		this.totalChargeTicketsUsed = this.totalSrDto.getChargeTicketsUsed(); // 合計
																				// チャージチケット利用
		this.totalSrObjectivesProceedsDisp = this.totalSrDto.getSrObjectivesProceedsDisp();
		this.totalSrAchievement = this.totalSrDto.getSrAchievement();// 文字色設定用
		this.totalSrAchievementDisp = this.totalSrDto.getSrAchievementDisp();
		this.totalSrHeadCount = this.totalSrDto.getSrHeadCount();
		this.totalSrGroupCount = this.totalSrDto.getSrGroupCount();
		this.totalSrFirstHeadCount = this.totalSrDto.getSrFirstHeadCount();
		this.totalSrRepeaterHeadCount = this.totalSrDto.getSrRepeaterHeadCount();
		this.totalSrSalTotalPerHeadCntDisp = this.totalSrDto.getSrSalTotalPerHeadCntDisp();
		this.totalSrSalTotalPerGroupCntDisp = this.totalSrDto.getSrSalTotalPerGroupCntDisp();
		this.totalSrGoodsGroupSalesItems = this.totalSrDto.getSrGoodsGroupSalesItems(); // 合計
																						// 商品グループ売上リスト
		this.totalSalSettlementFee = this.totalSrDto.getSalSettlementFee();
		this.totalSalPostage = this.totalSrDto.getSalPostage();
		this.totalSalSaleProceedsCash = this.totalSrDto.getSalSaleProceedsCash();
		this.totalSalSaleProceedsCredit = this.totalSrDto.getSalSaleProceedsCredit();
		this.totalSalSaleProceedsTicket = this.totalSrDto.getSalSaleProceedsTicket();
		this.totalSalSaleProceedsReceivable = this.totalSrDto.getSalSaleProceedsReceivable();
		this.totalReceivablePayment = this.totalSrDto.getReceivablePayment();
		this.totalSrGoodsSectionSalesItems = this.totalSrDto.getSrGoodsSectionSalesItems();
	}

	/**
	 * 比較表作成
	 */
	private void createHikaku() throws ParseException {

		if (this.totalSrDto != null && isHmma02180CSV()) {
			// 月間比較表の設定
			// 当月
			Timestamp currentMonth = GrDate.strToTimestamp(
					String.valueOf(this.year) + GrStr.fixStr(String.valueOf(this.month), 2, "0") + "01", "yyyyMMdd");
			this.srhSalOpenDate = currentMonth; // 比較月
			this.srhSalTotal = totalSrDto.getSrSalTotal(); // 売上
			this.srhHeadCount = totalSrDto.getSrHeadCount(); // 客数
			this.srhGroupCount = totalSrDto.getSrGroupCount();
			this.srhSalTotalPerHeadCntDisp = totalSrDto.getSrSalTotalPerHeadCntDisp(); // 客単価
			this.srhSalTotalPerGroupCntDisp = totalSrDto.getSrSalTotalPerGroupCntDisp();

			BigDecimal srhSalTotal = null;
			BigDecimal srhSalTotalPrevious = null;
			BigDecimal srhSalTotalPreviousPercent = null;

			BigDecimal srhHeadCount = null;
			BigDecimal srhHeadCountPrevious = null;
			BigDecimal srhHeadCountPreviousPercent = null;

			BigDecimal srhSalTotalPerHeadCnt = null;
			BigDecimal srhSalTotalPerHeadCntPrevious = null;
			BigDecimal srhSalTotalPerHeadCntPreviousPercent = null;

			BigDecimal srhGroupCount = null;
			BigDecimal srhGroupCountPrevious = null;
			BigDecimal srhGroupCountPreviousPercent = null;

			BigDecimal srhSalTotalPerGroupCnt = null;
			BigDecimal srhSalTotalPerGroupCntPrevious = null;
			BigDecimal srhSalTotalPerGroupCntPreviousPercent = null;

			if (totalSrDtoPreviousMonth != null) {
				// 前月
				this.srhSalOpenDatePrevious = GrDate.dateToTimestamp(GrDate.addMonth(currentMonth, -1)); // 比較月
				this.srhSalTotalPrevious = totalSrDtoPreviousMonth.getSrSalTotal(); // 売上
				this.srhHeadCountPrevious = totalSrDtoPreviousMonth.getSrHeadCount(); // 客数
				this.srhGroupCountPrevious = totalSrDtoPreviousMonth.getSrGroupCount();
				this.srhSalTotalPerHeadCntPreviousDisp = totalSrDtoPreviousMonth.getSrSalTotalPerHeadCntDisp(); // 客単価
				this.srhSalTotalPerGroupCntPreviousDisp = totalSrDtoPreviousMonth.getSrSalTotalPerGroupCntDisp();

				// 売上比
				srhSalTotal = new BigDecimal(this.srhSalTotal);
				srhSalTotalPrevious = new BigDecimal(this.srhSalTotalPrevious);
				srhSalTotalPreviousPercent = multiply(srhSalTotal, new BigDecimal("100"));
				srhSalTotalPreviousPercent = divide(srhSalTotalPreviousPercent, srhSalTotalPrevious, 1,
						BigDecimal.ROUND_HALF_UP);

				// 客数比
				srhHeadCount = new BigDecimal(totalSrDto.getSrHeadCount());
				srhHeadCountPrevious = new BigDecimal(totalSrDtoPreviousMonth.getSrHeadCount());
				srhHeadCountPreviousPercent = multiply(srhHeadCount, new BigDecimal("100"));
				srhHeadCountPreviousPercent = divide(srhHeadCountPreviousPercent, srhHeadCountPrevious, 1,
						BigDecimal.ROUND_HALF_UP);

				// 客単価比
				srhSalTotalPerHeadCnt = totalSrDto.getSrSalTotalPerHeadCnt();
				srhSalTotalPerHeadCntPrevious = totalSrDtoPreviousMonth.getSrSalTotalPerHeadCnt();
				srhSalTotalPerHeadCntPreviousPercent = multiply(srhSalTotalPerHeadCnt, new BigDecimal("100"));
				srhSalTotalPerHeadCntPreviousPercent = divide(srhSalTotalPerHeadCntPreviousPercent,
						srhSalTotalPerHeadCntPrevious, 1, BigDecimal.ROUND_HALF_UP);

				// 組数比
				srhGroupCount = new BigDecimal(this.srhGroupCount != null ? this.srhGroupCount : 0);
				srhGroupCountPrevious = new BigDecimal(
						this.srhGroupCountPrevious != null ? this.srhGroupCountPrevious : 0);
				srhGroupCountPreviousPercent = multiply(srhGroupCount, new BigDecimal("100"));
				srhGroupCountPreviousPercent = divide(srhGroupCountPreviousPercent, srhGroupCountPrevious, 1,
						BigDecimal.ROUND_HALF_UP);

				// 組単価比
				srhSalTotalPerGroupCnt = totalSrDto.getSrSalTotalPerGroupCnt();
				srhSalTotalPerGroupCntPrevious = totalSrDtoPreviousMonth.getSrSalTotalPerGroupCnt();
				srhSalTotalPerGroupCntPreviousPercent = multiply(srhSalTotalPerGroupCnt, new BigDecimal("100"));
				srhSalTotalPerGroupCntPreviousPercent = divide(srhSalTotalPerGroupCntPreviousPercent,
						srhSalTotalPerGroupCntPrevious, 1, BigDecimal.ROUND_HALF_UP);

				// 前月比
				this.srhSalTotalPreviousPercentDisp = totalSrDtoPreviousMonth.getSrSalTotal() == null
						|| totalSrDtoPreviousMonth.getSrSalTotal() == 0L ? "-"
								: GrStr.fractionSpace(srhSalTotalPreviousPercent.toString(), 1, "&nbsp;", true);
				this.srhHeadCountPreviousPercentDisp = totalSrDtoPreviousMonth.getSrHeadCount() == null
						|| totalSrDtoPreviousMonth.getSrHeadCount() == 0L ? "-"
								: GrStr.fractionSpace(srhHeadCountPreviousPercent.toString(), 1, "&nbsp;", true);
				this.srhSalTotalPerHeadCntPreviousPercentDisp = isZero(
						totalSrDtoPreviousMonth.getSrSalTotalPerHeadCnt()) ? "-"
								: GrStr.fractionSpace(srhSalTotalPerHeadCntPreviousPercent.toString(), 1, "&nbsp;",
										true);
				this.srhGroupCountPreviousPercentDisp = totalSrDtoPreviousMonth.getSrGroupCount() == null
						|| totalSrDtoPreviousMonth.getSrGroupCount() == 0L ? "-"
								: GrStr.fractionSpace(srhGroupCountPreviousPercent.toString(), 1, "&nbsp;", true);
				this.srhSalTotalPerGroupCntPreviousPercentDisp = isZero(
						totalSrDtoPreviousMonth.getSrSalTotalPerGroupCnt()) ? "-"
								: GrStr.fractionSpace(srhSalTotalPerGroupCntPreviousPercent.toString(), 1, "&nbsp;",
										true);
			} else {
				// 前月
				this.srhSalOpenDatePrevious = null;
				this.srhSalTotalPrevious = null;
				this.srhHeadCountPrevious = null;
				this.srhGroupCountPrevious = null;
				this.srhSalTotalPerHeadCntPreviousDisp = null;
				this.srhSalTotalPerGroupCntPreviousDisp = null;

				// 前月比
				this.srhSalTotalPreviousPercentDisp = null;
				this.srhHeadCountPreviousPercentDisp = null;
				this.srhGroupCountPreviousPercentDisp = null;
				this.srhSalTotalPerHeadCntPreviousPercentDisp = null;
				this.srhSalTotalPerGroupCntPreviousPercentDisp = null;
			}

			if(this.douzikiFlag && this.totalSrDtoPreviousMonth != null && this.totalSrDtoPreviousDouzikiMonth != null){
				//前月同時期
				this.srhSalOpenDateDispPreviousDouziki = this.hmma02180Logic.getMonthlyDouzikiDsp(GrDate.timestampToStr(this.srhSalOpenDatePrevious, HmConst.FORMAT_YYYYMM)); // 比較月
				this.srhSalTotalPreviousDouziki = this.totalSrDtoPreviousDouzikiMonth.getSrSalTotal(); // 売上
				this.srhHeadCountPreviousDouziki = this.totalSrDtoPreviousDouzikiMonth.getSrHeadCount(); // 客数
				this.srhGroupCountPreviousDouziki = this.totalSrDtoPreviousDouzikiMonth.getSrGroupCount();
				this.srhSalTotalPerHeadCntPreviousDouzikiDisp = this.totalSrDtoPreviousDouzikiMonth.getSrSalTotalPerHeadCntDisp(); // 客単価
				this.srhSalTotalPerGroupCntPreviousDouzikiDisp = this.totalSrDtoPreviousDouzikiMonth.getSrSalTotalPerGroupCntDisp();

				// 売上比
				srhSalTotal = new BigDecimal(this.srhSalTotal);
				srhSalTotalPrevious = new BigDecimal(this.srhSalTotalPreviousDouziki);
				srhSalTotalPreviousPercent = multiply(srhSalTotal, new BigDecimal("100"));
				srhSalTotalPreviousPercent = divide(srhSalTotalPreviousPercent, srhSalTotalPrevious, 1,
						BigDecimal.ROUND_HALF_UP);

				// 客数比
				srhHeadCount = new BigDecimal(this.totalSrDto.getSrHeadCount());
				srhHeadCountPrevious = new BigDecimal(this.totalSrDtoPreviousDouzikiMonth.getSrHeadCount());
				srhHeadCountPreviousPercent = multiply(srhHeadCount, new BigDecimal("100"));
				srhHeadCountPreviousPercent = divide(srhHeadCountPreviousPercent, srhHeadCountPrevious, 1,
						BigDecimal.ROUND_HALF_UP);

				// 客単価比
				srhSalTotalPerHeadCnt = this.totalSrDto.getSrSalTotalPerHeadCnt();
				srhSalTotalPerHeadCntPrevious = this.totalSrDtoPreviousDouzikiMonth.getSrSalTotalPerHeadCnt();
				srhSalTotalPerHeadCntPreviousPercent = multiply(srhSalTotalPerHeadCnt, new BigDecimal("100"));
				srhSalTotalPerHeadCntPreviousPercent = divide(srhSalTotalPerHeadCntPreviousPercent,
						srhSalTotalPerHeadCntPrevious, 1, BigDecimal.ROUND_HALF_UP);

				// 組数比
				srhGroupCount = new BigDecimal(this.srhGroupCount != null ? this.srhGroupCount : 0);
				srhGroupCountPrevious = new BigDecimal(
						this.srhGroupCountPreviousDouziki != null ? this.srhGroupCountPreviousDouziki : 0);
				srhGroupCountPreviousPercent = multiply(srhGroupCount, new BigDecimal("100"));
				srhGroupCountPreviousPercent = divide(srhGroupCountPreviousPercent, srhGroupCountPrevious, 1,
						BigDecimal.ROUND_HALF_UP);

				// 組単価比
				srhSalTotalPerGroupCnt = this.totalSrDto.getSrSalTotalPerGroupCnt();
				srhSalTotalPerGroupCntPrevious = this.totalSrDtoPreviousDouzikiMonth.getSrSalTotalPerGroupCnt();
				srhSalTotalPerGroupCntPreviousPercent = multiply(srhSalTotalPerGroupCnt, new BigDecimal("100"));
				srhSalTotalPerGroupCntPreviousPercent = divide(srhSalTotalPerGroupCntPreviousPercent,
						srhSalTotalPerGroupCntPrevious, 1, BigDecimal.ROUND_HALF_UP);

				// 前月比
				this.srhSalTotalPreviousDouzikiPercentDisp = this.totalSrDtoPreviousDouzikiMonth.getSrSalTotal() == null
						|| this.totalSrDtoPreviousDouzikiMonth.getSrSalTotal() == 0L ? "-"
								: GrStr.fractionSpace(srhSalTotalPreviousPercent.toString(), 1, "&nbsp;", true);
				this.srhHeadCountPreviousDouzikiPercentDisp = this.totalSrDtoPreviousDouzikiMonth.getSrHeadCount() == null
						|| this.totalSrDtoPreviousDouzikiMonth.getSrHeadCount() == 0L ? "-"
								: GrStr.fractionSpace(srhHeadCountPreviousPercent.toString(), 1, "&nbsp;", true);
				this.srhSalTotalPerHeadCntPreviousDouzikiPercentDisp = isZero(
						this.totalSrDtoPreviousDouzikiMonth.getSrSalTotalPerHeadCnt()) ? "-"
								: GrStr.fractionSpace(srhSalTotalPerHeadCntPreviousPercent.toString(), 1, "&nbsp;",
										true);
				this.srhGroupCountPreviousDouzikiPercentDisp = this.totalSrDtoPreviousDouzikiMonth.getSrGroupCount() == null
						|| this.totalSrDtoPreviousDouzikiMonth.getSrGroupCount() == 0L ? "-"
								: GrStr.fractionSpace(srhGroupCountPreviousPercent.toString(), 1, "&nbsp;", true);
				this.srhSalTotalPerGroupCntPreviousDouzikiPercentDisp = isZero(
						this.totalSrDtoPreviousDouzikiMonth.getSrSalTotalPerGroupCnt()) ? "-"
								: GrStr.fractionSpace(srhSalTotalPerGroupCntPreviousPercent.toString(), 1, "&nbsp;",
										true);

			}else{
				// 前月同時期
				this.srhSalOpenDateDispPreviousDouziki = null;
				this.srhSalTotalPreviousDouziki = null;
				this.srhHeadCountPreviousDouziki = null;
				this.srhGroupCountPreviousDouziki = null;
				this.srhSalTotalPerHeadCntPreviousDouzikiDisp = null;
				this.srhSalTotalPerGroupCntPreviousDouzikiDisp = null;

				// 前月同時期比
				this.srhSalTotalPreviousDouzikiPercentDisp = null;
				this.srhHeadCountPreviousDouzikiPercentDisp = null;
				this.srhGroupCountPreviousDouzikiPercentDisp = null;
				this.srhSalTotalPerHeadCntPreviousDouzikiPercentDisp = null;
				this.srhSalTotalPerGroupCntPreviousDouzikiPercentDisp = null;
			}

			if (totalSrDtoPreviousYearMonth != null) {
				// 前年同月
				this.srhSalOpenDatePreviousYear = GrDate.dateToTimestamp(GrDate.addMonth(currentMonth, -12)); // 比較月
				this.srhSalTotalPreviousYear = totalSrDtoPreviousYearMonth.getSrSalTotal(); // 売上
				this.srhHeadCountPreviousYear = totalSrDtoPreviousYearMonth.getSrHeadCount(); // 客数
				this.srhGroupCountPreviousYear = totalSrDtoPreviousYearMonth.getSrGroupCount();
				this.srhSalTotalPerHeadCntPreviousYearDisp = totalSrDtoPreviousYearMonth.getSrSalTotalPerHeadCntDisp(); // 客単価
				this.srhSalTotalPerGroupCntPreviousYearDisp = totalSrDtoPreviousYearMonth
						.getSrSalTotalPerGroupCntDisp();

				// 売上比
				srhSalTotal = new BigDecimal(this.srhSalTotal);
				srhSalTotalPrevious = new BigDecimal(this.srhSalTotalPreviousYear);
				srhSalTotalPreviousPercent = multiply(srhSalTotal, new BigDecimal("100"));
				srhSalTotalPreviousPercent = divide(srhSalTotalPreviousPercent, srhSalTotalPrevious, 1,
						BigDecimal.ROUND_HALF_UP);

				// 客数比
				srhHeadCount = new BigDecimal(totalSrDto.getSrHeadCount());
				srhHeadCountPrevious = new BigDecimal(totalSrDtoPreviousYearMonth.getSrHeadCount());
				srhHeadCountPreviousPercent = multiply(srhHeadCount, new BigDecimal("100"));
				srhHeadCountPreviousPercent = divide(srhHeadCountPreviousPercent, srhHeadCountPrevious, 1,
						BigDecimal.ROUND_HALF_UP);

				// 客単価比
				srhSalTotalPerHeadCnt = totalSrDto.getSrSalTotalPerHeadCnt();
				srhSalTotalPerHeadCntPrevious = totalSrDtoPreviousYearMonth.getSrSalTotalPerHeadCnt();
				srhSalTotalPerHeadCntPreviousPercent = multiply(srhSalTotalPerHeadCnt, new BigDecimal("100"));
				srhSalTotalPerHeadCntPreviousPercent = divide(srhSalTotalPerHeadCntPreviousPercent,
						srhSalTotalPerHeadCntPrevious, 1, BigDecimal.ROUND_HALF_UP);

				// 組数比
				srhGroupCount = new BigDecimal(this.srhGroupCount != null ? this.srhGroupCount : 0);
				srhGroupCountPrevious = new BigDecimal(
						this.srhGroupCountPrevious != null ? this.srhGroupCountPrevious : 0);
				srhGroupCountPreviousPercent = multiply(srhGroupCount, new BigDecimal("100"));
				srhGroupCountPreviousPercent = divide(srhGroupCountPreviousPercent, srhGroupCountPrevious, 1,
						BigDecimal.ROUND_HALF_UP);

				// 組単価比
				srhSalTotalPerGroupCnt = totalSrDto.getSrSalTotalPerGroupCnt();
				srhSalTotalPerGroupCntPrevious = totalSrDtoPreviousYearMonth.getSrSalTotalPerGroupCnt();
				srhSalTotalPerGroupCntPreviousPercent = multiply(srhSalTotalPerGroupCnt, new BigDecimal("100"));
				srhSalTotalPerGroupCntPreviousPercent = divide(srhSalTotalPerGroupCntPreviousPercent,
						srhSalTotalPerGroupCntPrevious, 1, BigDecimal.ROUND_HALF_UP);

				// 前年同月比
				this.srhSalTotalPreviousYearPercentDisp = totalSrDtoPreviousYearMonth.getSrSalTotal() == null
						|| totalSrDtoPreviousYearMonth.getSrSalTotal() == 0L ? "-"
								: GrStr.fractionSpace(srhSalTotalPreviousPercent.toString(), 1, "&nbsp;", true);
				this.srhHeadCountPreviousYearPercentDisp = totalSrDtoPreviousYearMonth.getSrHeadCount() == null
						|| totalSrDtoPreviousYearMonth.getSrHeadCount() == 0L ? "-"
								: GrStr.fractionSpace(srhHeadCountPreviousPercent.toString(), 1, "&nbsp;", true);
				this.srhSalTotalPerHeadCntPreviousYearPercentDisp = isZero(
						totalSrDtoPreviousYearMonth.getSrSalTotalPerHeadCnt()) ? "-"
								: GrStr.fractionSpace(srhSalTotalPerHeadCntPreviousPercent.toString(), 1, "&nbsp;",
										true);
				this.srhGroupCountPreviousYearPercentDisp = totalSrDtoPreviousYearMonth.getSrGroupCount() == null
						|| totalSrDtoPreviousYearMonth.getSrGroupCount() == 0L ? "-"
								: GrStr.fractionSpace(srhGroupCountPreviousPercent.toString(), 1, "&nbsp;", true);
				this.srhSalTotalPerGroupCntPreviousYearPercentDisp = isZero(
						totalSrDtoPreviousYearMonth.getSrSalTotalPerGroupCnt()) ? "-"
								: GrStr.fractionSpace(srhSalTotalPerGroupCntPreviousPercent.toString(), 1, "&nbsp;",
										true);
			} else {
				// 前年同月
				this.srhSalOpenDatePreviousYear = null;
				this.srhSalTotalPreviousYear = null;
				this.srhHeadCountPreviousYear = null;
				this.srhGroupCountPreviousYear = null;
				this.srhSalTotalPerHeadCntPreviousYearDisp = null;
				this.srhSalTotalPerGroupCntPreviousYearDisp = null;

				// 前年同月比
				this.srhSalTotalPreviousYearPercentDisp = null;
				this.srhHeadCountPreviousYearPercentDisp = null;
				this.srhGroupCountPreviousYearPercentDisp = null;
				this.srhSalTotalPerHeadCntPreviousYearPercentDisp = null;
				this.srhSalTotalPerGroupCntPreviousYearPercentDisp = null;
			}

			if (this.douzikiFlag && this.totalSrDtoPreviousYearMonth != null && this.totalSrDtoPreviousYearDouzikiMonth != null) {
				// 前年同月同時期
				this.srhSalOpenDateDispPreviousYearDouziki = this.hmma02180Logic.getMonthlyDouzikiDsp(GrDate.timestampToStr(this.srhSalOpenDatePreviousYear, HmConst.FORMAT_YYYYMM)); // 比較月
				this.srhSalTotalPreviousYearDouziki = this.totalSrDtoPreviousYearDouzikiMonth.getSrSalTotal(); // 売上
				this.srhHeadCountPreviousYearDouziki = this.totalSrDtoPreviousYearDouzikiMonth.getSrHeadCount(); // 客数
				this.srhGroupCountPreviousYearDouziki = this.totalSrDtoPreviousYearDouzikiMonth.getSrGroupCount();
				this.srhSalTotalPerHeadCntPreviousYearDouzikiDisp = this.totalSrDtoPreviousYearDouzikiMonth.getSrSalTotalPerHeadCntDisp(); // 客単価
				this.srhSalTotalPerGroupCntPreviousYearDouzikiDisp = this.totalSrDtoPreviousYearDouzikiMonth
						.getSrSalTotalPerGroupCntDisp();

				// 売上比
				srhSalTotal = new BigDecimal(this.srhSalTotal);
				srhSalTotalPrevious = new BigDecimal(this.srhSalTotalPreviousYearDouziki);
				srhSalTotalPreviousPercent = multiply(srhSalTotal, new BigDecimal("100"));
				srhSalTotalPreviousPercent = divide(srhSalTotalPreviousPercent, srhSalTotalPrevious, 1,
						BigDecimal.ROUND_HALF_UP);

				// 客数比
				srhHeadCount = new BigDecimal(totalSrDto.getSrHeadCount());
				srhHeadCountPrevious = new BigDecimal(totalSrDtoPreviousYearDouzikiMonth.getSrHeadCount());
				srhHeadCountPreviousPercent = multiply(srhHeadCount, new BigDecimal("100"));
				srhHeadCountPreviousPercent = divide(srhHeadCountPreviousPercent, srhHeadCountPrevious, 1,
						BigDecimal.ROUND_HALF_UP);

				// 客単価比
				srhSalTotalPerHeadCnt = totalSrDto.getSrSalTotalPerHeadCnt();
				srhSalTotalPerHeadCntPrevious = totalSrDtoPreviousYearDouzikiMonth.getSrSalTotalPerHeadCnt();
				srhSalTotalPerHeadCntPreviousPercent = multiply(srhSalTotalPerHeadCnt, new BigDecimal("100"));
				srhSalTotalPerHeadCntPreviousPercent = divide(srhSalTotalPerHeadCntPreviousPercent,
						srhSalTotalPerHeadCntPrevious, 1, BigDecimal.ROUND_HALF_UP);

				// 組数比
				srhGroupCount = new BigDecimal(this.srhGroupCount != null ? this.srhGroupCount : 0);
				srhGroupCountPrevious = new BigDecimal(
						this.srhGroupCountPreviousDouziki != null ? this.srhGroupCountPreviousDouziki : 0);
				srhGroupCountPreviousPercent = multiply(srhGroupCount, new BigDecimal("100"));
				srhGroupCountPreviousPercent = divide(srhGroupCountPreviousPercent, srhGroupCountPrevious, 1,
						BigDecimal.ROUND_HALF_UP);

				// 組単価比
				srhSalTotalPerGroupCnt = totalSrDto.getSrSalTotalPerGroupCnt();
				srhSalTotalPerGroupCntPrevious = totalSrDtoPreviousYearDouzikiMonth.getSrSalTotalPerGroupCnt();
				srhSalTotalPerGroupCntPreviousPercent = multiply(srhSalTotalPerGroupCnt, new BigDecimal("100"));
				srhSalTotalPerGroupCntPreviousPercent = divide(srhSalTotalPerGroupCntPreviousPercent,
						srhSalTotalPerGroupCntPrevious, 1, BigDecimal.ROUND_HALF_UP);

				// 前年同月同時期比
				this.srhSalTotalPreviousYearDouzikiPercentDisp = totalSrDtoPreviousYearDouzikiMonth.getSrSalTotal() == null
						|| totalSrDtoPreviousYearDouzikiMonth.getSrSalTotal() == 0L ? "-"
								: GrStr.fractionSpace(srhSalTotalPreviousPercent.toString(), 1, "&nbsp;", true);
				this.srhHeadCountPreviousYearDouzikiPercentDisp = totalSrDtoPreviousYearDouzikiMonth.getSrHeadCount() == null
						|| totalSrDtoPreviousYearDouzikiMonth.getSrHeadCount() == 0L ? "-"
								: GrStr.fractionSpace(srhHeadCountPreviousPercent.toString(), 1, "&nbsp;", true);
				this.srhSalTotalPerHeadCntPreviousYearDouzikiPercentDisp = isZero(
						totalSrDtoPreviousYearDouzikiMonth.getSrSalTotalPerHeadCnt()) ? "-"
								: GrStr.fractionSpace(srhSalTotalPerHeadCntPreviousPercent.toString(), 1, "&nbsp;",
										true);
				this.srhGroupCountPreviousYearDouzikiPercentDisp = totalSrDtoPreviousYearDouzikiMonth.getSrGroupCount() == null
						|| totalSrDtoPreviousYearDouzikiMonth.getSrGroupCount() == 0L ? "-"
								: GrStr.fractionSpace(srhGroupCountPreviousPercent.toString(), 1, "&nbsp;", true);
				this.srhSalTotalPerGroupCntPreviousYearDouzikiPercentDisp = isZero(
						totalSrDtoPreviousYearDouzikiMonth.getSrSalTotalPerGroupCnt()) ? "-"
								: GrStr.fractionSpace(srhSalTotalPerGroupCntPreviousPercent.toString(), 1, "&nbsp;",
										true);

			} else {
				// 前年同月同時期
				this.srhSalOpenDateDispPreviousYearDouziki = null;
				this.srhSalTotalPreviousYearDouziki = null;
				this.srhHeadCountPreviousYearDouziki = null;
				this.srhGroupCountPreviousYearDouziki = null;
				this.srhSalTotalPerHeadCntPreviousYearDouzikiDisp = null;
				this.srhSalTotalPerGroupCntPreviousYearDouzikiDisp = null;

				// 前年同月同時期比
				this.srhSalTotalPreviousYearDouzikiPercentDisp = null;
				this.srhHeadCountPreviousYearDouzikiPercentDisp = null;
				this.srhGroupCountPreviousYearDouzikiPercentDisp = null;
				this.srhSalTotalPerHeadCntPreviousYearDouzikiPercentDisp = null;
				this.srhSalTotalPerGroupCntPreviousYearDouzikiPercentDisp = null;
			}

		} else {
			// 月間比較表取得
			SalesResultsHikakuDto srhDto = this.hmma02180Logic.selectMonthlyHikaku(this.hansokuUserDto.getCompanyCd(),
					Integer.valueOf(this.schTenpoGroup), this.year, this.month, this.dispZeinuki);

			// 月間比較表の設定
			// 当月
			this.srhSalOpenDate = srhDto.getSrhSalOpenDate(); // 比較月
			this.srhSalTotal = srhDto.getSrhSalTotal(); // 売上
			this.srhHeadCount = srhDto.getSrhHeadCount(); // 客数
			this.srhGroupCount = srhDto.getSrhGroupCount();
			this.srhSalTotalPerHeadCntDisp = srhDto.getSrhSalTotalPerHeadCntDisp(); // 客単価
			this.srhSalTotalPerGroupCntDisp = srhDto.getSrhSalTotalPerGroupCntDisp();

			// 返品(負数)対応
			if (0 > this.srhSalTotal || 0 > this.srhHeadCount) {
				srhDto.setSrhSalTotalPerHeadCnt(BigDecimal.ZERO); // 客単価
				this.srhSalTotalPerHeadCntDisp = srhDto.getSrhSalTotalPerHeadCntDisp(); // 客単価
			}

			// 前月
			this.srhSalOpenDatePrevious = srhDto.getSrhSalOpenDatePrevious(); // 比較月
			this.srhSalTotalPrevious = srhDto.getSrhSalTotalPrevious(); // 売上
			this.srhHeadCountPrevious = srhDto.getSrhHeadCountPrevious(); // 客数
			this.srhGroupCountPrevious = srhDto.getSrhGroupCountPrevious();
			this.srhSalTotalPerHeadCntPreviousDisp = srhDto.getSrhSalTotalPerHeadCntPreviousDisp(); // 客単価
			this.srhSalTotalPerGroupCntPreviousDisp = srhDto.getSrhSalTotalPerGroupCntPreviousDisp();

			// 返品(負数)対応
			if (0 > this.srhSalTotal || 0 > this.srhSalTotalPrevious) {
				srhDto.setSrhSalTotalPreviousPercent(null); // 売上 当日/比較月
			}
			if (0 > this.srhHeadCount || 0 > this.srhHeadCountPrevious) {
				srhDto.setSrhHeadCountPreviousPercent(null); // 客数 当日/比較月
			}
			if (0 > this.srhSalTotalPrevious || 0 > this.srhHeadCountPrevious) {
				srhDto.setSrhSalTotalPerHeadCntPrevious(BigDecimal.ZERO); // 客単価
				this.srhSalTotalPerHeadCntPreviousDisp = srhDto.getSrhSalTotalPerHeadCntPreviousDisp(); // 客単価
				srhDto.setSrhSalTotalPerHeadCntPreviousPercent(null); // 客単価
																		// 当日/比較月
			}

			this.srhSalTotalPreviousPercentDisp = srhDto.getSrhSalTotalPreviousPercentDisp(); // 売上
																								// 当日/比較月
			this.srhHeadCountPreviousPercentDisp = srhDto.getSrhHeadCountPreviousPercentDisp(); // 客数
																								// 当日/比較月
			this.srhGroupCountPreviousPercentDisp = srhDto.getSrhGroupCountPreviousPercentDisp();
			this.srhSalTotalPerHeadCntPreviousPercentDisp = srhDto.getSrhSalTotalPerHeadCntPreviousPercentDisp(); // 客単価
																													// 当日/比較月
			this.srhSalTotalPerGroupCntPreviousPercentDisp = srhDto.getSrhSalTotalPerGroupCntPreviousPercentDisp();

			// 前年同月
			this.srhSalOpenDatePreviousYear = srhDto.getSrhSalOpenDatePreviousYear(); // 比較月
			this.srhSalTotalPreviousYear = srhDto.getSrhSalTotalPreviousYear(); // 売上
			this.srhHeadCountPreviousYear = srhDto.getSrhHeadCountPreviousYear(); // 客数
			this.srhGroupCountPreviousYear = srhDto.getSrhGroupCountPreviousYear();
			this.srhSalTotalPerHeadCntPreviousYearDisp = srhDto.getSrhSalTotalPerHeadCntPreviousYearDisp(); // 客単価
			this.srhSalTotalPerGroupCntPreviousYearDisp = srhDto.getSrhSalTotalPerGroupCntPreviousYearDisp();

			// 返品(負数)対応
			if (0 > this.srhSalTotal || 0 > this.srhSalTotalPreviousYear) {
				srhDto.setSrhSalTotalPreviousYear(null); // 売上 当日/比較月
			}
			if (0 > this.srhHeadCount || 0 > this.srhHeadCountPreviousYear) {
				srhDto.setSrhHeadCountPreviousYear(null); // 客数 当日/比較月
			}
			if (0 > this.srhSalTotalPreviousYear || 0 > this.srhHeadCountPreviousYear) {
				srhDto.setSrhSalTotalPerHeadCntPreviousYear(BigDecimal.ZERO); // 客単価
				this.srhSalTotalPerHeadCntPreviousYearDisp = srhDto.getSrhSalTotalPerHeadCntPreviousYearDisp(); // 客単価
				srhDto.setSrhSalTotalPerHeadCntPreviousYearPercent(null); // 客単価
																			// 当日/比較月
			}

			this.srhSalTotalPreviousYearPercentDisp = srhDto.getSrhSalTotalPreviousYearPercentDisp(); // 売上
																										// 当日/比較月
			this.srhHeadCountPreviousYearPercentDisp = srhDto.getSrhHeadCountPreviousYearPercentDisp(); // 客数
																										// 当日/比較月
			this.srhGroupCountPreviousYearPercentDisp = srhDto.getSrhGroupCountPreviousYearPercentDisp();
			this.srhSalTotalPerHeadCntPreviousYearPercentDisp = srhDto
					.getSrhSalTotalPerHeadCntPreviousYearPercentDisp(); // 客単価
																		// 当日/比較月
			this.srhSalTotalPerGroupCntPreviousYearPercentDisp = srhDto
					.getSrhSalTotalPerGroupCntPreviousYearPercentDisp();

			//同時期
			if(this.douzikiFlag){

				BigDecimal srhSalTotal = null;
				BigDecimal srhSalTotalPrevious = null;
				BigDecimal srhSalTotalPreviousPercent = null;

				BigDecimal srhHeadCount = null;
				BigDecimal srhHeadCountPrevious = null;
				BigDecimal srhHeadCountPreviousPercent = null;

				BigDecimal srhSalTotalPerHeadCnt = null;
				BigDecimal srhSalTotalPerHeadCntPrevious = null;
				BigDecimal srhSalTotalPerHeadCntPreviousPercent = null;

				BigDecimal srhGroupCount = null;
				BigDecimal srhGroupCountPrevious = null;
				BigDecimal srhGroupCountPreviousPercent = null;

				BigDecimal srhSalTotalPerGroupCnt = null;
				BigDecimal srhSalTotalPerGroupCntPrevious = null;
				BigDecimal srhSalTotalPerGroupCntPreviousPercent = null;

				//前月同時期
				this.totalSrDtoPreviousDouzikiMonth = this.hmma02180Logic.getSalesResultsHikakuDouziki(this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup), this.dispZeinuki, this.srhSalOpenDatePrevious);

				if(this.totalSrDtoPreviousDouzikiMonth != null){
					//前月同時期
					this.srhSalOpenDateDispPreviousDouziki = this.hmma02180Logic.getMonthlyDouzikiDsp(GrDate.timestampToStr(this.srhSalOpenDatePrevious, HmConst.FORMAT_YYYYMM)); // 比較月
					this.srhSalTotalPreviousDouziki = this.totalSrDtoPreviousDouzikiMonth.getSrSalTotal(); // 売上
					this.srhHeadCountPreviousDouziki = this.totalSrDtoPreviousDouzikiMonth.getSrHeadCount(); // 客数
					this.srhGroupCountPreviousDouziki = this.totalSrDtoPreviousDouzikiMonth.getSrGroupCount();
					this.srhSalTotalPerHeadCntPreviousDouzikiDisp = this.totalSrDtoPreviousDouzikiMonth.getSrSalTotalPerHeadCntDisp(); // 客単価
					this.srhSalTotalPerGroupCntPreviousDouzikiDisp = this.totalSrDtoPreviousDouzikiMonth.getSrSalTotalPerGroupCntDisp();

					// 売上比
					srhSalTotal = new BigDecimal(this.srhSalTotal);
					srhSalTotalPrevious = new BigDecimal(this.srhSalTotalPreviousDouziki);
					srhSalTotalPreviousPercent = multiply(srhSalTotal, new BigDecimal("100"));
					srhSalTotalPreviousPercent = divide(srhSalTotalPreviousPercent, srhSalTotalPrevious, 1,
							BigDecimal.ROUND_HALF_UP);

					// 客数比
					srhHeadCount = new BigDecimal(this.srhHeadCount);
					srhHeadCountPrevious = new BigDecimal(this.totalSrDtoPreviousDouzikiMonth.getSrHeadCount());
					srhHeadCountPreviousPercent = multiply(srhHeadCount, new BigDecimal("100"));
					srhHeadCountPreviousPercent = divide(srhHeadCountPreviousPercent, srhHeadCountPrevious, 1,
							BigDecimal.ROUND_HALF_UP);

					// 客単価比
					srhSalTotalPerHeadCnt = srhDto.getSrhSalTotalPerHeadCnt();
					srhSalTotalPerHeadCntPrevious = this.totalSrDtoPreviousDouzikiMonth.getSrSalTotalPerHeadCnt();
					srhSalTotalPerHeadCntPreviousPercent = multiply(srhSalTotalPerHeadCnt, new BigDecimal("100"));
					srhSalTotalPerHeadCntPreviousPercent = divide(srhSalTotalPerHeadCntPreviousPercent,
							srhSalTotalPerHeadCntPrevious, 1, BigDecimal.ROUND_HALF_UP);

					// 組数比
					srhGroupCount = new BigDecimal(this.srhGroupCount != null ? this.srhGroupCount : 0);
					srhGroupCountPrevious = new BigDecimal(
							this.srhGroupCountPreviousDouziki != null ? this.srhGroupCountPreviousDouziki : 0);
					srhGroupCountPreviousPercent = multiply(srhGroupCount, new BigDecimal("100"));
					srhGroupCountPreviousPercent = divide(srhGroupCountPreviousPercent, srhGroupCountPrevious, 1,
							BigDecimal.ROUND_HALF_UP);

					// 組単価比
					srhSalTotalPerGroupCnt = srhDto.getSrhSalTotalPerGroupCnt();
					srhSalTotalPerGroupCntPrevious = this.totalSrDtoPreviousDouzikiMonth.getSrSalTotalPerGroupCnt();
					srhSalTotalPerGroupCntPreviousPercent = multiply(srhSalTotalPerGroupCnt, new BigDecimal("100"));
					srhSalTotalPerGroupCntPreviousPercent = divide(srhSalTotalPerGroupCntPreviousPercent,
							srhSalTotalPerGroupCntPrevious, 1, BigDecimal.ROUND_HALF_UP);

					// 前月比
					this.srhSalTotalPreviousDouzikiPercentDisp = this.totalSrDtoPreviousDouzikiMonth.getSrSalTotal() == null
							|| this.totalSrDtoPreviousDouzikiMonth.getSrSalTotal() == 0L ? "-"
									: GrStr.fractionSpace(srhSalTotalPreviousPercent.toString(), 1, "&nbsp;", true);
					this.srhHeadCountPreviousDouzikiPercentDisp = this.totalSrDtoPreviousDouzikiMonth.getSrHeadCount() == null
							|| this.totalSrDtoPreviousDouzikiMonth.getSrHeadCount() == 0L ? "-"
									: GrStr.fractionSpace(srhHeadCountPreviousPercent.toString(), 1, "&nbsp;", true);
					this.srhSalTotalPerHeadCntPreviousDouzikiPercentDisp = isZero(
							this.totalSrDtoPreviousDouzikiMonth.getSrSalTotalPerHeadCnt()) ? "-"
									: GrStr.fractionSpace(srhSalTotalPerHeadCntPreviousPercent.toString(), 1, "&nbsp;",
											true);
					this.srhGroupCountPreviousDouzikiPercentDisp = this.totalSrDtoPreviousDouzikiMonth.getSrGroupCount() == null
							|| this.totalSrDtoPreviousDouzikiMonth.getSrGroupCount() == 0L ? "-"
									: GrStr.fractionSpace(srhGroupCountPreviousPercent.toString(), 1, "&nbsp;", true);
					this.srhSalTotalPerGroupCntPreviousDouzikiPercentDisp = isZero(
							this.totalSrDtoPreviousDouzikiMonth.getSrSalTotalPerGroupCnt()) ? "-"
									: GrStr.fractionSpace(srhSalTotalPerGroupCntPreviousPercent.toString(), 1, "&nbsp;",
											true);

				}else{
					// 前月同時期
					this.srhSalOpenDateDispPreviousDouziki = null;
					this.srhSalTotalPreviousDouziki = null;
					this.srhHeadCountPreviousDouziki = null;
					this.srhGroupCountPreviousDouziki = null;
					this.srhSalTotalPerHeadCntPreviousDouzikiDisp = null;
					this.srhSalTotalPerGroupCntPreviousDouzikiDisp = null;

					// 前月同時期比
					this.srhSalTotalPreviousDouzikiPercentDisp = null;
					this.srhHeadCountPreviousDouzikiPercentDisp = null;
					this.srhGroupCountPreviousDouzikiPercentDisp = null;
					this.srhSalTotalPerHeadCntPreviousDouzikiPercentDisp = null;
					this.srhSalTotalPerGroupCntPreviousDouzikiPercentDisp = null;
				}

				// 前年同月同時期
				this.totalSrDtoPreviousYearDouzikiMonth = this.hmma02180Logic.getSalesResultsHikakuDouziki(this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup), this.dispZeinuki, this.srhSalOpenDatePreviousYear);

				if (this.totalSrDtoPreviousYearDouzikiMonth != null) {
					// 前年同月同時期
					this.srhSalOpenDateDispPreviousYearDouziki = this.hmma02180Logic.getMonthlyDouzikiDsp(GrDate.timestampToStr(this.srhSalOpenDatePreviousYear, HmConst.FORMAT_YYYYMM)); // 比較月
					this.srhSalTotalPreviousYearDouziki = this.totalSrDtoPreviousYearDouzikiMonth.getSrSalTotal(); // 売上
					this.srhHeadCountPreviousYearDouziki = this.totalSrDtoPreviousYearDouzikiMonth.getSrHeadCount(); // 客数
					this.srhGroupCountPreviousYearDouziki = this.totalSrDtoPreviousYearDouzikiMonth.getSrGroupCount();
					this.srhSalTotalPerHeadCntPreviousYearDouzikiDisp = this.totalSrDtoPreviousYearDouzikiMonth.getSrSalTotalPerHeadCntDisp(); // 客単価
					this.srhSalTotalPerGroupCntPreviousYearDouzikiDisp = this.totalSrDtoPreviousYearDouzikiMonth
							.getSrSalTotalPerGroupCntDisp();

					// 売上比
					srhSalTotal = new BigDecimal(this.srhSalTotal);
					srhSalTotalPrevious = new BigDecimal(this.srhSalTotalPreviousYearDouziki);
					srhSalTotalPreviousPercent = multiply(srhSalTotal, new BigDecimal("100"));
					srhSalTotalPreviousPercent = divide(srhSalTotalPreviousPercent, srhSalTotalPrevious, 1,
							BigDecimal.ROUND_HALF_UP);

					// 客数比
					srhHeadCount = new BigDecimal(totalSrDto.getSrHeadCount());
					srhHeadCountPrevious = new BigDecimal(totalSrDtoPreviousYearDouzikiMonth.getSrHeadCount());
					srhHeadCountPreviousPercent = multiply(srhHeadCount, new BigDecimal("100"));
					srhHeadCountPreviousPercent = divide(srhHeadCountPreviousPercent, srhHeadCountPrevious, 1,
							BigDecimal.ROUND_HALF_UP);

					// 客単価比
					srhSalTotalPerHeadCnt = totalSrDto.getSrSalTotalPerHeadCnt();
					srhSalTotalPerHeadCntPrevious = totalSrDtoPreviousYearDouzikiMonth.getSrSalTotalPerHeadCnt();
					srhSalTotalPerHeadCntPreviousPercent = multiply(srhSalTotalPerHeadCnt, new BigDecimal("100"));
					srhSalTotalPerHeadCntPreviousPercent = divide(srhSalTotalPerHeadCntPreviousPercent,
							srhSalTotalPerHeadCntPrevious, 1, BigDecimal.ROUND_HALF_UP);

					// 組数比
					srhGroupCount = new BigDecimal(this.srhGroupCount != null ? this.srhGroupCount : 0);
					srhGroupCountPrevious = new BigDecimal(
							this.srhGroupCountPreviousDouziki != null ? this.srhGroupCountPreviousDouziki : 0);
					srhGroupCountPreviousPercent = multiply(srhGroupCount, new BigDecimal("100"));
					srhGroupCountPreviousPercent = divide(srhGroupCountPreviousPercent, srhGroupCountPrevious, 1,
							BigDecimal.ROUND_HALF_UP);

					// 組単価比
					srhSalTotalPerGroupCnt = totalSrDto.getSrSalTotalPerGroupCnt();
					srhSalTotalPerGroupCntPrevious = totalSrDtoPreviousYearDouzikiMonth.getSrSalTotalPerGroupCnt();
					srhSalTotalPerGroupCntPreviousPercent = multiply(srhSalTotalPerGroupCnt, new BigDecimal("100"));
					srhSalTotalPerGroupCntPreviousPercent = divide(srhSalTotalPerGroupCntPreviousPercent,
							srhSalTotalPerGroupCntPrevious, 1, BigDecimal.ROUND_HALF_UP);

					// 前年同月同時期比
					this.srhSalTotalPreviousYearDouzikiPercentDisp = totalSrDtoPreviousYearDouzikiMonth.getSrSalTotal() == null
							|| totalSrDtoPreviousYearDouzikiMonth.getSrSalTotal() == 0L ? "-"
									: GrStr.fractionSpace(srhSalTotalPreviousPercent.toString(), 1, "&nbsp;", true);
					this.srhHeadCountPreviousYearDouzikiPercentDisp = totalSrDtoPreviousYearDouzikiMonth.getSrHeadCount() == null
							|| totalSrDtoPreviousYearDouzikiMonth.getSrHeadCount() == 0L ? "-"
									: GrStr.fractionSpace(srhHeadCountPreviousPercent.toString(), 1, "&nbsp;", true);
					this.srhSalTotalPerHeadCntPreviousYearDouzikiPercentDisp = isZero(
							totalSrDtoPreviousYearDouzikiMonth.getSrSalTotalPerHeadCnt()) ? "-"
									: GrStr.fractionSpace(srhSalTotalPerHeadCntPreviousPercent.toString(), 1, "&nbsp;",
											true);
					this.srhGroupCountPreviousYearDouzikiPercentDisp = totalSrDtoPreviousYearDouzikiMonth.getSrGroupCount() == null
							|| totalSrDtoPreviousYearDouzikiMonth.getSrGroupCount() == 0L ? "-"
									: GrStr.fractionSpace(srhGroupCountPreviousPercent.toString(), 1, "&nbsp;", true);
					this.srhSalTotalPerGroupCntPreviousYearDouzikiPercentDisp = isZero(
							totalSrDtoPreviousYearDouzikiMonth.getSrSalTotalPerGroupCnt()) ? "-"
									: GrStr.fractionSpace(srhSalTotalPerGroupCntPreviousPercent.toString(), 1, "&nbsp;",
											true);

				} else {
					// 前年同月同時期
					this.srhSalOpenDateDispPreviousYearDouziki = null;
					this.srhSalTotalPreviousYearDouziki = null;
					this.srhHeadCountPreviousYearDouziki = null;
					this.srhGroupCountPreviousYearDouziki = null;
					this.srhSalTotalPerHeadCntPreviousYearDouzikiDisp = null;
					this.srhSalTotalPerGroupCntPreviousYearDouzikiDisp = null;

					// 前年同月同時期比
					this.srhSalTotalPreviousYearDouzikiPercentDisp = null;
					this.srhHeadCountPreviousYearDouzikiPercentDisp = null;
					this.srhGroupCountPreviousYearDouzikiPercentDisp = null;
					this.srhSalTotalPerHeadCntPreviousYearDouzikiPercentDisp = null;
					this.srhSalTotalPerGroupCntPreviousYearDouzikiPercentDisp = null;
				}

			}

		}

	}

	/**
	 * CSV出力
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.NEVER)
	public void doExport() throws Exception {

		if (this.srItems != null && !this.srItems.isEmpty()) {

			HmCsvInterface impl = new HmCsvByAllStoreAccountImpl(this.ggItems, this.srItems, this.totalSrDto,
					this.selectTenpoGroupName, null, null, this.dispZeinuki,
					HmCsvByAllStoreAccountImpl.SelectType.TYPE_DATE, this.kijyunDate, this.isPosKbn(), this.ecSiteAble,
					this.gsItems);

			// CSVファイル出力パスの作成
			StringBuilder builder = new StringBuilder(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
			builder.append(File.separator);
			builder.append(HmConst.SALES_TOTAL_CHART_FOLDER_NAME);
			builder.append(File.separator);
			builder.append(this.tmpFolder);

			// ディレクトリパス
			String dir = builder.toString();

			builder.append(File.separator);
			builder.append(HmConst.EXPDATA_CSV_PATH);

			// ブラウザ用ファイル名
			String browser = getEncodedStringByBrowser(HmConst.EXPDATA_CSV_PATH);

			// CSV出力ロジックのインスタンス
			HmCsvLogic csvLogic = new HmCsvLogic(this.facesContext, this.response, impl);

			// CSV出力
			csvLogic.execute(dir, builder.toString(), browser);
		}

	}

	/**
	 * 表作成
	 *
	 * @return
	 * @throws IOException
	 */
	private void doCreate() throws ParseException, IOException {

		// 選択店舗グループ名取得
		this.setTenpoGroupName();

		// 売上実績作成
		this.createSalesResults();

		// 比較表作成
		this.createHikaku();

	}

	/**
	 * 詳細ボタン
	 *
	 * @return
	 */
	public Class<?> doSelectDay() throws ParseException {

		this.kijyunDate = GrDate.timestampToDate(this.srItems.get(this.srIndex).getSrOpenDate());

		// 売上実績会計別－日別 画面に遷移
		return Hmma02181Page.class;
	}

	/**
	 * 売上実績会計別－月別 画面遷移
	 *
	 * @return
	 */
	public Class<?> doHmma02180() {
		// 売上実績会計別－月別 画面に遷移
		return Hmma02180Page.class;
	}

	/**
	 * 売上実績会計別－会計期間別 画面遷移
	 *
	 * @return
	 */
	public Class<?> doHmma02184() {
		// 売上実績会計別－会計期間別 画面に遷移
		return Hmma02184Page.class;
	}

	/**
	 * カレンダーの初期表示位置
	 *
	 * @return
	 */
	private void setCalendarDispIndex() {
		if (this.yearItems.size() <= 5) {
			this.calendarDispIndex = 0;
			return;
		}
		for (int index = 0; index < this.yearItems.size(); index++) {
			if (Integer.valueOf(this.yearItems.get(index).getLabel()).equals(this.year)) {
				Integer retIndex = index - 2;
				if (retIndex < 0) {
					this.calendarDispIndex = 0;
					return;
				} else if (retIndex > this.yearItems.size() - 5) {
					this.calendarDispIndex = this.yearItems.size() - 5;
					return;
				} else {
					this.calendarDispIndex = retIndex;
					return;
				}
			}
		}
		this.calendarDispIndex = 0;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * HMMN用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getsrRowStyleClass() {

		String ret = "";

		// 全店舗休業日
		if (this.srOpenTenpoCnt == 0)
			ret += HmConst.CLASS_TABLE_HOLIDAY;
		// 一部店舗休業日
		else if (this.srOpenTenpoCnt < this.srTenpoCnt)
			ret += HmConst.CLASS_TR_HILIGHT_BLUE;
		// 土曜日
		else if (this.srWeekCd.endsWith(HmConst.WEEK_SATURDAY))
			ret += HmConst.CLASS_TABLE_SAT;
		// 日曜日
		else if (this.srWeekCd.endsWith(HmConst.WEEK_SUNDAY))
			ret += HmConst.CLASS_TABLE_SUN;
		// 偶数行
		else if ((this.srIndex + 1) % 2 == 0)
			ret += HmConst.CLASS_TABLE_ALT;

		// 右揃え
		ret += HmConst.CLASS_CELL_RIGHT;

		return ret;

	}

	/**
	 * 商品グループ別売上のColspan数設定
	 *
	 * @return
	 */
	public String getgoodsGroupSalesColumnColspan() {
		return Integer.toString(this.ggItems.size());
	}

	/**
	 * 日リンクの表示可否設定 （未来日は表示しない）
	 *
	 * @return
	 */
	public boolean getsrOpenDateLinkDisp() {
		// return !GrDate.checkTime(this.srOpenDate, GrDate.getSysTimestamp());
		return !GrDate.checkTime(this.srOpenDate, GrDate.addDate(GrDate.getSysTimestamp(), -1));
	}

	/**
	 * 日リンクのonclick設定
	 *
	 * @return
	 */
	public String getsrOpenDateLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma02180Form:srItems:" + this.srIndex + ":doSelectDay');";
	}

	/**
	 * 達成率の文字色
	 */
	public String getsrAchievementFontStyleClass() {
		if (this.srAchievement == null || this.srAchievement.compareTo(new BigDecimal(1)) >= 0) {
			return "";
		} else {
			return HmConst.CLASS_F_RED;
		}
	}

	/**
	 * 割引額の文字色
	 */
	public String getsrDiscountFontStyleClass() {
		if (GrNumeric.n2z(this.srDiscount) >= 0) {
			return "";
		} else {
			return HmConst.CLASS_F_RED;
		}
	}

	/**
	 * 合計の達成率の文字色
	 */
	public String gettotalSrAchievementFontStyleClass() {
		if (this.totalSrAchievement == null || this.totalSrAchievement.compareTo(new BigDecimal(1)) >= 0) {
			return "";
		} else {
			return HmConst.CLASS_F_RED;
		}
	}

	/**
	 * 合計の割引額の文字色
	 */
	public String gettotalSrDiscountFontStyleClass() {
		if (GrNumeric.n2z(this.totalSrDiscount) >= 0) {
			return "";
		} else {
			return HmConst.CLASS_F_RED;
		}
	}

	/**
	 * 店舗切り替えボタン表示可否
	 *
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup() {

		if (!HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn)) {
			// 表示
			return true;
		} else {
			// 非表示
			return false;
		}

	}

	/**
	 * 店舗グループアイコン設定
	 *
	 * @return
	 */
	public String gettenpoGroupIconStyleClass() {
		return HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn) ? HmConst.CLASS_ICO_SHOP
				: HmConst.CLASS_ICO_GROUP;
	}

	/**
	 * 商品グループ店舗グループ設定
	 *
	 * @return
	 */
	public String getggTenpoGroupName() {
		return this.tenpoGroupLogic.getTenpoGroupDto(this.ggItems.get(this.ggIndex).getTenpoGroupNo())
				.getTenpoGroupName();
	}

	/**
	 * カレンダーの年のタイトルの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarTitleStyleClass() {
		if (this.year.equals(Integer.valueOf(this.label)))
			return "titleNow";
		else
			return "title";
	}

	/**
	 * カレンダーの１月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJanLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "01");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		if (calMonth > nowMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの２月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarFebLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		if (calMonth > nowMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの３月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMarLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		if (calMonth > nowMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの４月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAprLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		if (calMonth > nowMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの５月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMayLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		if (calMonth > nowMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの６月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJunLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		if (calMonth > nowMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの７月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJulLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		if (calMonth > nowMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの８月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAugLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		if (calMonth > nowMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの９月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarSepLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		if (calMonth > nowMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１０月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarOctLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		if (calMonth > nowMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１１月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarNovLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		if (calMonth > nowMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１２月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarDecLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		if (calMonth > nowMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJanAOnclick() {
		int calMonth = Integer.valueOf(this.label + "01");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if (calMonth > nowMonth)
			return "";
		return "selectMonthlyCalendar('hmma02180Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if (calMonth > nowMonth)
			return "";
		return "selectMonthlyCalendar('hmma02180Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if (calMonth > nowMonth)
			return "";
		return "selectMonthlyCalendar('hmma02180Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if (calMonth > nowMonth)
			return "";
		return "selectMonthlyCalendar('hmma02180Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if (calMonth > nowMonth)
			return "";
		return "selectMonthlyCalendar('hmma02180Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if (calMonth > nowMonth)
			return "";
		return "selectMonthlyCalendar('hmma02180Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if (calMonth > nowMonth)
			return "";
		return "selectMonthlyCalendar('hmma02180Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if (calMonth > nowMonth)
			return "";
		return "selectMonthlyCalendar('hmma02180Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if (calMonth > nowMonth)
			return "";
		return "selectMonthlyCalendar('hmma02180Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if (calMonth > nowMonth)
			return "";
		return "selectMonthlyCalendar('hmma02180Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if (calMonth > nowMonth)
			return "";
		return "selectMonthlyCalendar('hmma02180Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if (calMonth > nowMonth)
			return "";
		return "selectMonthlyCalendar('hmma02180Form'," + this.label + ",12)";
	}

	/**
	 * タブ列結合数
	 *
	 * @return
	 */
	public String getChangeTabColspan() {
		if (getTenpoGroup())
			return "3";
		return "2";
	}

	/**
	 * 部門の有無
	 *
	 * @return
	 */
	public boolean isExistGoodsSection() {
		if (this.gsItems.size() > 0)
			return true;
		return false;
	}

	/**
	 * 部門列結合数
	 *
	 * @return
	 */
	public String getgoodsSectionSalesColumnColspan() {
		return String.valueOf(this.gsItems.size());
	}

	/**
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month - 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month + 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 *
	 * @return 使用可否
	 */
	public boolean isPrevDate() {

		// Date workDate = GrDate.changeDate(this.year, this.month, 1);
		// if(GrDate.dateToStr(workDate,
		// HmConst.FORMAT_YYYYMM).compareTo(GrDate.dateToStr(this.selMinDate,
		// HmConst.FORMAT_YYYYMM)) <= 0){
		// return false;
		// }else{
		// return true;
		// }

		return true;

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 *
	 * @return 使用可否
	 */
	public boolean isNextDate() {

		Date workDate = GrDate.changeDate(this.year, this.month, 1);
		if (GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM)
				.compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMM)) >= 0) {
			return false;
		} else {
			return true;
		}

	}

	/**
	 * 部門売上class設定
	 *
	 * @return
	 */
	public String getTdSrGoodsSectionSalesStyleClass() {
		if (this.srGoodsSectionSalesItems != null
				&& this.srGoodsSectionSalesItems.size() == this.srGoodsSectionSalesIndex + 1) {
			return "rightBorder";
		}
		return null;
	}

	/**
	 * 商品グループclass設定
	 *
	 * @return
	 */
	public String getSrGoodsGroupSalesItemsStyleClass() {
		if (this.srGoodsGroupSalesItems != null
				&& this.srGoodsGroupSalesItems.size() == this.srGoodsGroupSalesIndex + 1) {
			return "rightBorder";
		}
		return null;
	}

	/**
	 * 当月合計 部門売上class設定
	 *
	 * @return
	 */
	public String getTdTotalSrGoodsSectionSalesStyleClass() {
		if (this.totalSrGoodsSectionSalesItems != null
				&& this.totalSrGoodsSectionSalesItems.size() == this.totalSrGoodsSectionSalesIndex + 1) {
			return "rightBorder";
		}
		return null;
	}

	/**
	 * 当月合計 商品グループclass設定
	 *
	 * @return
	 */
	public String getTdGoodsGroupChargeTicketsUsedStyleClass() {
		if (this.totalSrGoodsGroupSalesItems != null
				&& this.totalSrGoodsGroupSalesItems.size() == this.totalSrGoodsGroupSalesIndex + 1) {
			return "rightBorder";
		}
		return null;
	}

	/**
	 * csvからリスト取得
	 *
	 * @param apNo
	 * @return
	 * @throws IOException
	 */
	private List<SalesResultsDto> readCSVFile(Integer year, Integer month) throws IOException {
		// CSVから取得
		return this.hmma02180Logic.readMonthlySalesResults(this.hansokuUserDto.getCompanyCd(),
				this.getBatchCsvFilePath(this.schTenpoGroup, year, month), this.ggItems, this.gsItems);
	}

	/**
	 * csvからリスト取得
	 *
	 * @param apNo
	 * @return
	 * @throws IOException
	 */
	private List<GoodsSectionDto> readCSVFileGoodsSection(Integer year, Integer month) throws IOException {
		// CSVから取得
		return this.hmma02180Logic.readGoodsSection(this.hansokuUserDto.getCompanyCd(),
				this.getBatchCsvFilePathGoodsSection(this.schTenpoGroup, year, month));
	}

	/**
	 * csvからリスト取得
	 *
	 * @param apNo
	 * @return
	 * @throws IOException
	 */
	private List<GoodsGroupDto> readCSVFileGoodsGroup(Integer year, Integer month) throws IOException {
		// CSVから取得
		return this.hmma02180Logic.readGoodsGroup(this.hansokuUserDto.getCompanyCd(),
				this.getBatchCsvFilePathGoodsGroup(this.schTenpoGroup, year, month));
	}

	/**
	 * バッチで作成したCSVファイルパス
	 *
	 * @param year
	 *
	 * @return
	 * @throws IOException
	 */
	private String getBatchCsvFilePath(String tenpoGroupNo, Integer year, Integer month) throws IOException {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

		// 所属店舗グループ
		dir += HmConst.COMPANY_FOLDER_NAME + File.separator + this.hansokuUserDto.getCompanyCd() + File.separator
				+ "Hmma02180STask" + File.separator + tenpoGroupNo;
		// String filename = dir + File.separator + "expdata_" +
		// String.format("%1$04d", this.year) + String.format("%1$02d",
		// this.month) + ".csv";
		String filename = dir + File.separator + "expdata_" + String.valueOf(year)
				+ GrStr.fixStr(String.valueOf(month), 2, "0") + "_" + (this.dispZeinuki ? "zeinuki" : "zeikomi")
				+ ".csv";

		return filename;
	}

	/**
	 * バッチで作成したCSVファイルパス
	 *
	 * @param apNo
	 *
	 * @return
	 * @throws IOException
	 */
	private String getBatchCsvFilePathGoodsGroup(String tenpoGroupNo, Integer year, Integer month) throws IOException {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

		// 所属店舗グループ
		dir += HmConst.COMPANY_FOLDER_NAME + File.separator + this.hansokuUserDto.getCompanyCd() + File.separator
				+ "Hmma02180STask" + File.separator + tenpoGroupNo;
		// String filename = dir + File.separator + "expdata_" +
		// String.format("%1$04d", this.year) + String.format("%1$02d",
		// this.month) + ".csv";
		String filename = dir + File.separator + "expdata_" + String.valueOf(year)
				+ GrStr.fixStr(String.valueOf(month), 2, "0") + "_" + "goodsGroup.csv";

		return filename;
	}

	/**
	 * バッチで作成したCSVファイルパス
	 *
	 * @param apNo
	 *
	 * @return
	 * @throws IOException
	 */
	private String getBatchCsvFilePathGoodsSection(String tenpoGroupNo, Integer year, Integer month)
			throws IOException {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

		// 所属店舗グループ
		dir += HmConst.COMPANY_FOLDER_NAME + File.separator + this.hansokuUserDto.getCompanyCd() + File.separator
				+ "Hmma02180STask" + File.separator + tenpoGroupNo;
		// String filename = dir + File.separator + "expdata_" +
		// String.format("%1$04d", this.year) + String.format("%1$02d",
		// this.month) + ".csv";
		String filename = dir + File.separator + "expdata_" + String.valueOf(year)
				+ GrStr.fixStr(String.valueOf(month), 2, "0") + "_" + "goodsSection.csv";

		return filename;
	}

	private BigDecimal divide(BigDecimal bd1, BigDecimal bd2, int scale, int roundingMode) {
		BigDecimal result = BigDecimal.ZERO;
		if (bd1 != null && bd2 != null) {
			if (bd2.compareTo(BigDecimal.ZERO) != 0) {
				result = bd1.divide(bd2, scale, roundingMode);
			}
		}
		return result;
	}

	private BigDecimal multiply(BigDecimal bd1, BigDecimal bd2) {
		BigDecimal result = BigDecimal.ZERO;
		if (bd1 != null && bd2 != null) {
			result = bd1.multiply(bd2);
		}
		return result;
	}

	/**
	 * 会計別予算実績－日別をCSVの内容で表示する判定
	 *
	 * @return
	 */
	public boolean isHmma02180CSV() {

		String hmma021CustomizeImagine = this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null,
				"Hmma02180STask");

		if (!GrStr.isBlank(hmma021CustomizeImagine) && HmConst.PARAM_ON.equals(hmma021CustomizeImagine)) {
			return true;
		}

		return false;
	}

	public boolean isZero(BigDecimal bd) {
		return bd != null && (bd == BigDecimal.ZERO || bd.toString().equals("0"));
	}

	/**
	 * チャージチケット利用表示・非表示判定 0円のとき表示しない
	 *
	 * @author kakuta
	 *
	 * @return
	 */
	public boolean isChargeTicketsUsedDisp() {
		if (this.srItems == null || this.srIndex == null || this.srItems.size() == 0
				|| this.srItems.get(this.srIndex).getChargeTicketsUsed() == null
				|| this.srItems.get(this.srIndex).getChargeTicketsUsed() == 0)
			return false;
		return true;
	}

	/**
	 * 商品グループチャージチケット利用表示・非表示判定 0円のとき表示しない
	 *
	 * @author kakuta
	 *
	 * @return
	 */
	private boolean isGoodsGroupChargeTicketsUsedDisp() {
		if (this.srGoodsGroupSalesItems == null || this.srGoodsGroupSalesIndex == null
				|| this.srGoodsGroupSalesItems.size() == 0
				|| this.srGoodsGroupSalesItems.get(this.srGoodsGroupSalesIndex).getGoodsGroupChargeTicketsUsed() == null
				|| this.srGoodsGroupSalesItems.get(this.srGoodsGroupSalesIndex).getGoodsGroupChargeTicketsUsed() == 0)
			return false;
		return true;
	}
	//te-conditionsが肥大化するのでダイナミックプロパティにしないでタグを直接書き出す。
	//上記、isGoodsGroupChargeTicketsUsedDisp()はprivateにしてhtmlからは呼び出さない
	public String getGoodsGroupChargeTicketsUsedVal() {

		if (this.isGoodsGroupChargeTicketsUsedDisp()) {
			return "<p class=\"nowrap\">チャージチケット利用 " + this.goodsGroupChargeTicketsUsed + "<span class=\"mTani\">円</span></p>";
		} else {
			return "";
		}
	}

	/**
	 * 合計 チャージチケット利用表示・非表示判定 0円のとき表示しない
	 *
	 * @author kakuta
	 *
	 * @return
	 */
	public boolean isTotalChargeTicketsUsedDisp() {
		if (this.totalChargeTicketsUsed == null || this.totalChargeTicketsUsed == 0)
			return false;
		return true;
	}

	/**
	 * 商品グループチャージチケット利用表示・非表示判定 0円のとき表示しない
	 *
	 * @author kakuta
	 *
	 * @return
	 */
	private boolean isTotalGoodsGroupChargeTicketsUsedDisp() {
		if (this.totalSrGoodsGroupSalesItems == null || this.totalSrGoodsGroupSalesIndex == null
				|| this.totalSrGoodsGroupSalesItems.size() == 0
				|| this.totalSrGoodsGroupSalesItems.get(this.totalSrGoodsGroupSalesIndex)
						.getGoodsGroupChargeTicketsUsed() == null
				|| this.totalSrGoodsGroupSalesItems.get(this.totalSrGoodsGroupSalesIndex)
						.getGoodsGroupChargeTicketsUsed() == 0)
			return false;
		return true;
	}
	//te-conditionsが肥大化するのでダイナミックプロパティにしないでタグを直接書き出す。
	//上記、isTotalGoodsGroupChargeTicketsUsedDisp()はprivateにしてhtmlからは呼び出さない
	public String getTotalGoodsGroupChargeTicketsUsedVal() {

		if (this.isTotalGoodsGroupChargeTicketsUsedDisp()) {
			return "<p class=\"nowrap\"><span style=\"font-size: 12px;\">チャージチケット利用</span>" + this.goodsGroupChargeTicketsUsed + "<span class=\"mTani\">円</span></p>";
		} else {
			return "";
		}
	}

}
