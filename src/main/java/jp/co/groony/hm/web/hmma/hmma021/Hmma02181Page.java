/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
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

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 会計別予算実績－時間別
 *
 * @author shirokawa
 */
public class Hmma02181Page extends Hmma021Page {
	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * 基準日曜日
	 */
	@PageScope
	public String kijyunWeekDsp;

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
	 * 時間帯
	 */
	@PageScope
	@TimestampConverter(pattern = "H")
	public Timestamp srTimely;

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
	 * 今日売上営業日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp srhSalOpenDate;

	/**
	 * 今日売上営業日の曜日
	 */
	@PageScope
	public String srhSalOpenDateWeek;

	/**
	 * 今日売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long srhSalTotal;

	/**
	 * 今日客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer srhHeadCount;

	/**
	 * 今日組数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer srhGroupCount;

	/**
	 * 今日客単価
	 */
	@PageScope
	public String srhSalTotalPerHeadCntDisp;

	/**
	 * 今日組単価
	 */
	@PageScope
	public String srhSalTotalPerGroupCntDisp;

	/**
	 * 前日売上営業日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp srhSalOpenDatePrevious;

	/**
	 * 前日売上営業日の曜日
	 */
	@PageScope
	public String srhSalOpenDateWeekPrevious;

	/**
	 * 前日売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long srhSalTotalPrevious;

	/**
	 * 前日入客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer srhHeadCountPrevious;

	/**
	 * 前日組数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer srhGroupCountPrevious;

	/**
	 * 前日客単価
	 */
	@PageScope
	public String srhSalTotalPerHeadCntPreviousDisp;

	/**
	 * 前日組単価
	 */
	@PageScope
	public String srhSalTotalPerGroupCntPreviousDisp;

	/**
	 * 前日売上比
	 */
	@PageScope
	public String srhSalTotalPreviousPercentDisp;

	/**
	 * 前日入客数比
	 */
	@PageScope
	public String srhHeadCountPreviousPercentDisp;

	/**
	 * 前日組数比
	 */
	@PageScope
	public String srhGroupCountPreviousPercentDisp;

	/**
	 * 前日客単価比
	 */
	@PageScope
	public String srhSalTotalPerHeadCntPreviousPercentDisp;

	/**
	 * 前日組単価比
	 */
	@PageScope
	public String srhSalTotalPerGroupCntPreviousPercentDisp;

	/**
	 * 前年同日売上営業日
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp srhSalOpenDatePreviousYear;

	/**
	 * 前年同日売上営業日の曜日
	 */
	@PageScope
	public String srhSalOpenDateWeekPreviousYear;

	/**
	 * 前年同日売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long srhSalTotalPreviousYear;

	/**
	 * 前年同日入客数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Integer srhHeadCountPreviousYear;

	/**
	 * 前年同日組数
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer srhGroupCountPreviousYear;

	/**
	 * 前年同日客単価
	 */
	@PageScope
	public String srhSalTotalPerHeadCntPreviousYearDisp;

	/**
	 * 前年同日組単価
	 */
	@PageScope
	public String srhSalTotalPerGroupCntPreviousYearDisp;

	/**
	 * 前年同日売上比
	 */
	@PageScope
	public String srhSalTotalPreviousYearPercentDisp;

	/**
	 * 前年同日入客数比
	 */
	@PageScope
	public String srhHeadCountPreviousYearPercentDisp;

	/**
	 * 前年同日組数比
	 */
	@PageScope
	public String srhGroupCountPreviousYearPercentDisp;

	/**
	 * 前年同日客単価比
	 */
	@PageScope
	public String srhSalTotalPerHeadCntPreviousYearPercentDisp;

	/**
	 * 前年同日組単価比
	 */
	@PageScope
	public String srhSalTotalPerGroupCntPreviousYearPercentDisp;

	/**
	 * 営業店舗数
	 */
	@PageScope
	public Integer openTenpoCnt;

	/**
	 * 店舗数
	 */
	@PageScope
	public Integer tenpoCnt;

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
	 * カレンダー選択した事を示すフラグ
	 */
	@PageScope
	public boolean calendarSelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ(表示件数)
	 */
	@PageScope
	public boolean listSelected;

	/**
	 * 利用会社DTO
	 */
	public KounyuServiceDto kounyuServiceDto;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	// ---------カレンダー表示用--------
	/**
	 * 選択可能最終日
	 */
	@PageScope
	public Date selMaxDate;

	/**
	 * 売上実績テーブル表示フラグ
	 */
	@PageScope
	public boolean salesResultsTableDispFlg;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma02181";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02181Logic hmma02181Logic;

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

		// 店舗登録なしの時対応
		if (!this.isTenpo()) {
			throw new SRuntimeException("Wapp0015");
		}

		// 店舗グループセット
		this.initTenpoGroup(true);

		// 日付が設定されていない場合設定
		if (this.kijyunDate == null) {
			this.kijyunDate = GrDate.getSysDate();
		}

		// 曜日設定
		this.kijyunWeekDsp = GrDate.getDayOfWeek(this.kijyunDate);

		// ECサイトの契約有無
		this.ecSiteAble = this.hmma02181Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_EC);

		// 売上実績作成
		this.createSalesResults();

		// 比較表作成
		this.createHikaku();

		// 店舗数・営業店舗数設定
		this.setTenpoCnt();

		// カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		// テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * 描画前処理
	 *
	 * @return
	 */
	public Class<?> prerender() {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// カレンダー日付選択時処理
		if (true == this.calendarSelected) {
			this.doSelectOpenDate();
		}
		// 表示件数リスト選択時処理
		if (true == this.listSelected) {
			this.doCreate();
		}
		// 消費税表示変更時処理
		if (true == this.dispZeinukiChanged) {
			this.doCreate();
		}
		this.calendarSelected = false;
		this.listSelected = false;

		return null;
	}

	/**
	 * 売上実績作成
	 */
	public void createSalesResults() {

		// 商品グループ取得（表の項目名部分で使用と月間売上実績に設定時のエラーチェックに使用）
		this.ggItems = this.hmma02181Logic.selectGoodsGroup(this.hansokuUserDto.getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup));

		// 部門を取得する
		this.gsItems = this.hmma02181Logic.selectGoodsSection(this.hansokuUserDto.getCompanyCd());

		// 月間売上実績取得
		this.srItems = this.hmma02181Logic.selectDailySalesResults(this.hansokuUserDto.getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup), GrDate.dateToTimestamp(this.kijyunDate), this.ggItems,
				this.dispZeinuki, this.gsItems);

		// 売上実績が取得されなかった場合表を表示せずメッセージを表示
		if (this.srItems == null || this.srItems.size() == 0) {
			FacesMessageUtil.addInfoMessage("Iapp1212");
			this.salesResultsTableDispFlg = false;
			return;
		}

		// 月間売上実績の合計行取得
		this.totalSrDto = this.srItems.get(this.srItems.size() - 1);
		this.srItems.remove(this.srItems.size() - 1);

		// 月間売上実績の合計行設定
		this.totalSrSalGoodsSubtotal = this.totalSrDto.getSrSalGoodsSubtotal();
		this.totalSrDiscount = this.totalSrDto.getSrDiscount();
		this.totalSrSalTotal = this.totalSrDto.getSrSalTotal();
		this.totalChargeTicketsUsed = this.totalSrDto.getChargeTicketsUsed(); // 合計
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

		// 売上実績表表示フラグオン
		this.salesResultsTableDispFlg = true;

	}

	/**
	 * 比較表作成
	 */
	public void createHikaku() {

		// 月間比較表取得
		SalesResultsHikakuDto srhDto = this.hmma02181Logic.selectDailyHikaku(this.hansokuUserDto.getCompanyCd(),
				Integer.valueOf(this.schTenpoGroup), GrDate.dateToTimestamp(this.kijyunDate), this.dispZeinuki);

		// 月間比較表の設定
		// 当日
		this.srhSalOpenDate = srhDto.getSrhSalOpenDate(); // 比較日
		this.srhSalOpenDateWeek = GrDate.getDayOfWeek(this.srhSalOpenDate); // 比較日の曜日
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

		// 前日
		this.srhSalOpenDatePrevious = srhDto.getSrhSalOpenDatePrevious(); // 比較日
		this.srhSalOpenDateWeekPrevious = GrDate.getDayOfWeek(this.srhSalOpenDatePrevious); // 比較日の曜日
		this.srhSalTotalPrevious = srhDto.getSrhSalTotalPrevious(); // 売上
		this.srhHeadCountPrevious = srhDto.getSrhHeadCountPrevious(); // 客数
		this.srhGroupCountPrevious = srhDto.getSrhGroupCountPrevious();
		this.srhSalTotalPerHeadCntPreviousDisp = srhDto.getSrhSalTotalPerHeadCntPreviousDisp(); // 客単価
		this.srhSalTotalPerGroupCntPreviousDisp = srhDto.getSrhSalTotalPerGroupCntPreviousDisp();

		// 返品(負数)対応
		if (0 > this.srhSalTotal || 0 > this.srhSalTotalPrevious) {
			srhDto.setSrhSalTotalPreviousPercent(null); // 売上 当日/比較日
		}
		if (0 > this.srhHeadCount || 0 > this.srhHeadCountPrevious) {
			srhDto.setSrhHeadCountPreviousPercent(null); // 客数 当日/比較日
		}
		if (0 > this.srhSalTotalPrevious || 0 > this.srhHeadCountPrevious) {
			srhDto.setSrhSalTotalPerHeadCntPrevious(BigDecimal.ZERO); // 客単価
			this.srhSalTotalPerHeadCntPreviousDisp = srhDto.getSrhSalTotalPerHeadCntPreviousDisp(); // 客単価
			srhDto.setSrhSalTotalPerHeadCntPreviousPercent(null); // 客単価 当日/比較日
		}

		this.srhSalTotalPreviousPercentDisp = srhDto.getSrhSalTotalPreviousPercentDisp(); // 売上
																							// 当日/比較日
		this.srhHeadCountPreviousPercentDisp = srhDto.getSrhHeadCountPreviousPercentDisp(); // 客数
																							// 当日/比較日
		this.srhGroupCountPreviousPercentDisp = srhDto.getSrhGroupCountPreviousPercentDisp();
		this.srhSalTotalPerHeadCntPreviousPercentDisp = srhDto.getSrhSalTotalPerHeadCntPreviousPercentDisp(); // 客単価
																												// 当日/比較日
		this.srhSalTotalPerGroupCntPreviousPercentDisp = srhDto.getSrhSalTotalPerGroupCntPreviousPercentDisp();

		// 前年同日
		this.srhSalOpenDatePreviousYear = srhDto.getSrhSalOpenDatePreviousYear(); // 比較日
		this.srhSalOpenDateWeekPreviousYear = GrDate.getDayOfWeek(this.srhSalOpenDatePreviousYear); // 比較日の曜日
		this.srhSalTotalPreviousYear = srhDto.getSrhSalTotalPreviousYear(); // 売上
		this.srhHeadCountPreviousYear = srhDto.getSrhHeadCountPreviousYear(); // 客数
		this.srhGroupCountPreviousYear = srhDto.getSrhGroupCountPreviousYear();
		this.srhSalTotalPerHeadCntPreviousYearDisp = srhDto.getSrhSalTotalPerHeadCntPreviousYearDisp(); // 客単価
		this.srhSalTotalPerGroupCntPreviousYearDisp = srhDto.getSrhSalTotalPerGroupCntPreviousYearDisp();

		// 返品(負数)対応
		if (0 > this.srhSalTotal || 0 > this.srhSalTotalPreviousYear) {
			srhDto.setSrhSalTotalPreviousYear(null); // 売上 当日/比較日
		}
		if (0 > this.srhHeadCount || 0 > this.srhHeadCountPreviousYear) {
			srhDto.setSrhHeadCountPreviousYear(null); // 客数 当日/比較日
		}
		if (0 > this.srhSalTotalPreviousYear || 0 > this.srhHeadCountPreviousYear) {
			srhDto.setSrhSalTotalPerHeadCntPreviousYear(BigDecimal.ZERO); // 客単価
			this.srhSalTotalPerHeadCntPreviousYearDisp = srhDto.getSrhSalTotalPerHeadCntPreviousYearDisp(); // 客単価
			srhDto.setSrhSalTotalPerHeadCntPreviousYearPercent(null); // 客単価
																		// 当日/比較日
		}

		this.srhSalTotalPreviousYearPercentDisp = srhDto.getSrhSalTotalPreviousYearPercentDisp(); // 売上
																									// 当日/比較日
		this.srhHeadCountPreviousYearPercentDisp = srhDto.getSrhHeadCountPreviousYearPercentDisp(); // 客数
																									// 当日/比較日
		this.srhGroupCountPreviousYearPercentDisp = srhDto.getSrhGroupCountPreviousYearPercentDisp();
		this.srhSalTotalPerHeadCntPreviousYearPercentDisp = srhDto.getSrhSalTotalPerHeadCntPreviousYearPercentDisp(); // 客単価
																														// 当日/比較日
		this.srhSalTotalPerGroupCntPreviousYearPercentDisp = srhDto.getSrhSalTotalPerGroupCntPreviousYearPercentDisp();

	}

	/**
	 * 店舗数・営業店舗数設定
	 */
	public void setTenpoCnt() {
		this.tenpoCnt = this.hmma02181Logic.selectTenpoCnt(Integer.valueOf(this.schTenpoGroup));
		this.openTenpoCnt = this.tenpoCnt
				- this.hmma02181Logic.selectHolidayTenpoCnt(this.hansokuUserDto.getCompanyCd(),
						Integer.valueOf(this.schTenpoGroup), GrDate.dateToTimestamp(this.kijyunDate));
		return;
	}

	/**
	 * 日付選択（カレンダー選択時）
	 *
	 * @return
	 */
	private void doSelectOpenDate() {

		// 曜日設定
		this.kijyunWeekDsp = GrDate.getDayOfWeek(this.kijyunDate);

		// 売上実績作成
		this.createSalesResults();

		// 比較表作成
		this.createHikaku();

		// 店舗数・営業店舗数設定
		this.setTenpoCnt();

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
					this.selectTenpoGroupName, this.openTenpoCnt, this.openTenpoCnt, this.dispZeinuki,
					HmCsvByAllStoreAccountImpl.SelectType.TYPE_TERM, this.kijyunDate, this.isPosKbn(), this.ecSiteAble,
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
	 * 表作成（店舗変更時）
	 *
	 * @return
	 */
	private void doCreate() {

		// 選択店舗グループ名取得
		this.setTenpoGroupName();

		// 売上実績作成
		this.createSalesResults();

		// 比較表作成
		this.createHikaku();

		// 店舗数・営業店舗数設定
		this.setTenpoCnt();

	}

	// /**
	// * 売上実績会計別－日別 画面遷移
	// * @return
	// */
	// public Class doHmma02181(){
	// //売上実績会計別－日別 画面に遷移
	// return Hmma02181Page.class;
	// }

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

	// /**
	// * メニュー画面遷移
	// * @return
	// */
	// @TakeOver(type=TakeOverType.NEVER)
	// public Class doHmma02100() {
	// //メニュー画面に遷移
	// return Hmma02100Page.class;
	// }

	// /**
	// * 会計別売上画面遷移
	// * @return
	// */
	// @TakeOver(type=TakeOverType.INCLUDE,properties="schTenpoGroup")
	// public Class doHmma02103() {
	// return Hmma02103Page.class;
	// }
	//
	// /**
	// * 商品別売上画面遷移
	// * @return
	// */
	// @TakeOver(type=TakeOverType.INCLUDE,properties="schTenpoGroup")
	// public Class doHmma02113() {
	// return Hmma02113Page.class;
	// }
	//
	// /**
	// * 担当別売上画面遷移
	// * @return
	// */
	// @TakeOver(type=TakeOverType.INCLUDE,properties="schTenpoGroup")
	// public Class doHmma02123() {
	// return Hmma02123Page.class;
	// }
	//
	// /**
	// * 客層別売上画面遷移
	// * @return
	// */
	// @TakeOver(type=TakeOverType.INCLUDE,properties="schTenpoGroup")
	// public Class doHmma02133() {
	// return Hmma02133Page.class;
	// }
	//
	// /**
	// * 店舗比較表画面遷移
	// * @return
	// */
	// @TakeOver(type=TakeOverType.NEVER)
	// public Class doHmma021A0() {
	// return Hmma021A0Page.class;
	// }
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

		// 偶数行
		if ((this.srIndex + 1) % 2 == 0)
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
	 * 割引額の文字色
	 */
	public String getsrDiscountFontStyleClass() {
		if (this.srItems.get(this.srIndex).getSrDiscount() >= 0) {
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

		this.kijyunDate = GrDate.addDate(this.kijyunDate, -1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		this.kijyunDate = GrDate.addDate(this.kijyunDate, 1);
		this.calendarSelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 *
	 * @return 使用可否
	 */
	public boolean isPrevDate() {

		// if(GrDate.dateToStr(this.kijyunDate,
		// HmConst.FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(this.selMinDate,
		// HmConst.FORMAT_YYYYMMDD)) <= 0){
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

		if (GrDate.dateToStr(this.kijyunDate, HmConst.FORMAT_YYYYMMDD)
				.compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD)) >= 0) {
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
