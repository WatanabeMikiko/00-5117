/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.AccountingPeriodDto;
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
 * 会計別予算実績－月別
 *
 * @author shirokawa
 */
public class Hmma02184Page extends Hmma021Page {
	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * 会計期間リストのリスト
	 */
	@PageScope
	public List<List<AccountingPeriodDto>> accountingPeriodItemsItems;

	/**
	 * 会計期間リスト
	 */
	@PageScope
	public List<AccountingPeriodDto> accountingPeriodItems;

	/**
	 * 会計期間リストインデックス
	 */
	@PageScope
	public Integer accountingPeriodItemIndex;

	/**
	 * 会計期間(基準会計期間)
	 */
	@PageScope
	public Integer periodNo;

	/**
	 * List #
	 */
	@PageScope
	public Integer listNo;

	/**
	 * 会計期間NO
	 */
	@PageScope
	public Integer apNo;

	/**
	 * 期
	 */
	@PageScope
	public Integer period;

	/**
	 * 会計期間リストインデックス
	 */
	@PageScope
	public Integer apItemIndex;

	/**
	 * Accounting Period List #
	 */
	@PageScope
	public Integer apListNo;

	/**
	 * 期首
	 */
	@PageScope
	@TimestampConverter(pattern = HmConst.FORMAT_YYYYMM)
	public Date beginning;

	/**
	 * 期末
	 */
	@PageScope
	@TimestampConverter(pattern = HmConst.FORMAT_YYYYMM)
	public Date ending;

	/**
	 * 会計期間リスト 表示開始位置
	 */
	@PageScope
	public Integer calendarDispIndex;

	/**
	 * 会計期間(基準会計期間)
	 */
	@SubapplicationScope
	@Required
	public Integer accountingPeriod;

	/**
	 * 内訳選択表示会計期間
	 */
	@PageScope
	public String selAccountingPeriodDsp;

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
	@TimestampConverter(pattern = "yyyy/MM")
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
	 * 年間表示フラグ
	 */
	@PageScope
	public boolean srYearlyFlg;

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
	 * 今期会計期間NO
	 */
	@PageScope
	public String srhApNo;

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
	 * 前期会計期間NO
	 */
	@PageScope
	public String srhApNoPrevious;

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
	 * 前期同時期同時期営業日（表示用）
	 */
	@PageScope
	public String srhOpenDateDispPreviousDouziki;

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
	public transient Hmma02184Logic hmma02184Logic;

	/**
	 * 売上実績リスト(前期)
	 */
	public List<SalesResultsDto> srItemsPrevious;

	/**
	 * 合計値格納(前期)
	 */
	@PageScope
	public SalesResultsDto totalSrDtoPrevious;

	/**
	 * 合計値格納(前期同時期)
	 */
	@PageScope
	public SalesResultsDto totalSrDtoPreviousDouziki;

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
		this.accountingPeriodItemsItems = this.hmma02184Logic
				.getAccountingPeriodFormList(this.hansokuUserDto.getCompanyCd());
		// 初期会計期間取得(今期)
		// if( null == this.accountingPeriod )this.accountingPeriod =
		// this.hmma02184Logic.getNowAccountingPeriod(this.hansokuUserDto.getCompanyCd());
		Date yesterday = GrDate.addDate(GrDate.getSysDate(), -1);
		if (null == this.accountingPeriod)
			this.accountingPeriod = this.hmma02184Logic.getAccountingPeriodByDate(this.hansokuUserDto.getCompanyCd(),
					yesterday);
		// 表示会計期間設定
		this.selAccountingPeriodDsp = this.hmma02184Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(),
				this.accountingPeriod);

		// ECサイトの契約有無
		this.ecSiteAble = this.hmma02184Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_EC);

		// 店舗グループセット
		this.initTenpoGroup(true);

		if (this.accountingPeriod == null || this.accountingPeriod == 0) {
			this.accountingPeriod = 0;
			FacesMessageUtil.addInfoMessage("Iapp1213");
		} else {

			// 売上実績作成
			this.createSalesResults();

			// 比較表作成
			this.createHikaku();
		}

		// テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		this.listNo = this.accountingPeriodItemsItems.size()-1;
		this.accountingPeriodItemIndex = this.accountingPeriodItemsItems.get(this.listNo).size()-1;
		if (this.accountingPeriodItemIndex >= 0) {
			this.periodNo = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex).getPeriod();
		}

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
			// 表示会計期間設定
			this.selAccountingPeriodDsp = this.hmma02184Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(),
					this.accountingPeriod);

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

		//現在の会計期間選択時は同時期フラグtrue
		this.douzikiFlag = this.accountingPeriod.equals(this.hmma02184Logic.getNowAccountingPeriod(this.hansokuUserDto.getCompanyCd()));

		// //商品グループ取得（表の項目名部分で使用と月間売上実績に設定時のエラーチェックに使用）
		// this.ggItems =
		// this.hmma02184Logic.selectGoodsGroup(this.hansokuUserDto.getCompanyCd(),
		// Integer.valueOf(this.schTenpoGroup));
		//
		// // 部門を取得する
		// this.gsItems =
		// this.hmma02184Logic.selectGoodsSection(this.hansokuUserDto.getCompanyCd());

		// 年間売上実績取得
		if (this.isHmma02184CSV()) {
			// 商品グループ取得（表の項目名部分で使用と月間売上実績に設定時のエラーチェックに使用）
			this.ggItems = readCSVFileGoodsGroup(this.accountingPeriod);

			// 部門を取得する
			this.gsItems = readCSVFileGoodsSection(this.accountingPeriod);

			// 前期の会計期間NOを取得する
			Integer apNoPrevious = this.hmma02184Logic.getPrecedingPeriod(this.hansokuUserDto.getCompanyCd(),
					this.accountingPeriod);
			// 今期のデータをCSVより取得する
			this.srItems = readCSVFile(this.accountingPeriod);
			if (apNoPrevious != null) {
				// 前期のデータをCSVより取得する
				this.srItemsPrevious = readCSVFile(apNoPrevious);
				if (this.srItemsPrevious != null) {
					// 前期の合計情報を設定する
					this.totalSrDtoPrevious = this.srItemsPrevious.get(this.srItemsPrevious.size() - 1);
					this.srItemsPrevious.remove(this.srItemsPrevious.size() - 1);
				}
				if(this.douzikiFlag){
					// 前期同時期の合計情報を設定する
					this.totalSrDtoPreviousDouziki = this.hmma02184Logic.getDouzikiTotal(
							this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup), this.srItemsPrevious, apNoPrevious, this.dispZeinuki);
				}else{
					// 前期同時期データの初期化
					this.totalSrDtoPreviousDouziki = null;
				}
			} else {
				// 前期データの初期化
				this.srItemsPrevious = null;
				this.totalSrDtoPrevious = null;
				// 前期同時期データの初期化
				this.totalSrDtoPreviousDouziki = null;
			}
		} else {
			// 商品グループ取得（表の項目名部分で使用と月間売上実績に設定時のエラーチェックに使用）
			this.ggItems = this.hmma02184Logic.selectGoodsGroup(this.hansokuUserDto.getCompanyCd(),
					Integer.valueOf(this.schTenpoGroup));

			// 部門を取得する
			this.gsItems = this.hmma02184Logic.selectGoodsSection(this.hansokuUserDto.getCompanyCd());

			this.srItems = this.hmma02184Logic.selectYearlySalesResults(this.hansokuUserDto.getCompanyCd(),
					Integer.valueOf(this.schTenpoGroup), this.accountingPeriod, this.ggItems, this.dispZeinuki,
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

		// 年間売上実績の合計行設定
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

		if (this.totalSrDto != null && isHmma02184CSV()) {
			// 前期の会計期間NOを取得する
			Integer apNoPrevious = this.hmma02184Logic.getPrecedingPeriod(this.hansokuUserDto.getCompanyCd(),
					this.accountingPeriod);

			// 年間比較表の設定

			// 今期の情報を設定する
			this.srhApNo = this.hmma02184Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(),
					this.accountingPeriod); // 期
			this.srhSalTotal = totalSrDto.getSrSalTotal(); // 売上
			this.srhHeadCount = totalSrDto.getSrHeadCount(); // 客数
			this.srhSalTotalPerHeadCntDisp = GrStr.fractionSpace(String.valueOf(totalSrDto.getSrSalTotalPerHeadCnt()),
					1, "&nbsp;", true); // 客単価
			this.srhGroupCount = totalSrDto.getSrGroupCount(); // 今月（年）組数
			this.srhSalTotalPerGroupCntDisp = String.valueOf(totalSrDto.getSrSalTotalPerGroupCnt()); // 今月（年）組単価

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

			if (totalSrDtoPrevious != null) {
				// 前期の情報を設定する
				this.srhApNoPrevious = this.hmma02184Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(),
						apNoPrevious); // 期
				this.srhSalTotalPrevious = totalSrDtoPrevious.getSrSalTotal(); // 売上
				this.srhHeadCountPrevious = totalSrDtoPrevious.getSrHeadCount(); // 客数
				this.srhGroupCountPrevious = totalSrDtoPrevious.getSrGroupCount();
				this.srhSalTotalPerHeadCntPreviousDisp = GrStr
						.fractionSpace(String.valueOf(totalSrDtoPrevious.getSrSalTotalPerHeadCnt()), 1, "&nbsp;", true); // 客単価
				this.srhSalTotalPerGroupCntPreviousDisp = String.valueOf(totalSrDtoPrevious.getSrSalTotalPerGroupCnt());

				// 今期、前期の情報から比率を計算する

				// 売上比
				srhSalTotal = new BigDecimal(this.srhSalTotal);
				srhSalTotalPrevious = new BigDecimal(this.srhSalTotalPrevious);
				srhSalTotalPreviousPercent = multiply(srhSalTotal, new BigDecimal("100"));
				srhSalTotalPreviousPercent = divide(srhSalTotalPreviousPercent, srhSalTotalPrevious, 1,
						BigDecimal.ROUND_HALF_UP);

				// 客数比
				srhHeadCount = new BigDecimal(totalSrDto.getSrHeadCount());
				srhHeadCountPrevious = new BigDecimal(totalSrDtoPrevious.getSrHeadCount());
				srhHeadCountPreviousPercent = multiply(srhHeadCount, new BigDecimal("100"));
				srhHeadCountPreviousPercent = divide(srhHeadCountPreviousPercent, srhHeadCountPrevious, 1,
						BigDecimal.ROUND_HALF_UP);

				// 客単価比
				srhSalTotalPerHeadCnt = totalSrDto.getSrSalTotalPerHeadCnt();
				srhSalTotalPerHeadCntPrevious = totalSrDtoPrevious.getSrSalTotalPerHeadCnt();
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
				srhSalTotalPerGroupCntPrevious = totalSrDtoPrevious.getSrSalTotalPerGroupCnt();
				srhSalTotalPerGroupCntPreviousPercent = multiply(srhSalTotalPerGroupCnt, new BigDecimal("100"));
				srhSalTotalPerGroupCntPreviousPercent = divide(srhSalTotalPerGroupCntPreviousPercent,
						srhSalTotalPerGroupCntPrevious, 1, BigDecimal.ROUND_HALF_UP);

				this.srhSalTotalPreviousPercentDisp = srhSalTotalPreviousPercent.toString(); // 売上
																								// 今期/比較期
				this.srhHeadCountPreviousPercentDisp = srhHeadCountPreviousPercent.toString(); // 客数
																								// 今期/比較期
				this.srhSalTotalPerHeadCntPreviousPercentDisp = srhSalTotalPerHeadCntPreviousPercent.toString(); // 客単価
																													// 今期/比較期
				this.srhGroupCountPreviousPercentDisp = srhGroupCountPreviousPercent.toString();
				this.srhSalTotalPerGroupCntPreviousPercentDisp = srhSalTotalPerGroupCntPreviousPercent.toString();
			} else {
				// 前期の情報を初期化する
				this.srhApNoPrevious = null;
				this.srhSalTotalPrevious = null;
				this.srhHeadCountPrevious = null;
				this.srhGroupCountPrevious = null;
				this.srhSalTotalPerHeadCntPreviousDisp = null;
				this.srhSalTotalPerGroupCntPreviousDisp = null;

				this.srhSalTotalPreviousPercentDisp = null;
				this.srhHeadCountPreviousPercentDisp = null;
				this.srhGroupCountPreviousPercentDisp = null;
				this.srhSalTotalPerHeadCntPreviousPercentDisp = null;
				this.srhSalTotalPerGroupCntPreviousPercentDisp = null;
			}

			if(this.douzikiFlag && this.totalSrDtoPrevious != null && this.totalSrDtoPreviousDouziki != null){

				// 前期の情報を設定する
				this.srhOpenDateDispPreviousDouziki = this.hmma02184Logic.getAccountingPeriodDouzikiDsp(this.hansokuUserDto.getCompanyCd(), apNoPrevious); // 期
				this.srhSalTotalPreviousDouziki = totalSrDtoPreviousDouziki.getSrSalTotal(); // 売上
				this.srhHeadCountPreviousDouziki = totalSrDtoPreviousDouziki.getSrHeadCount(); // 客数
				this.srhGroupCountPreviousDouziki = totalSrDtoPreviousDouziki.getSrGroupCount();
				this.srhSalTotalPerHeadCntPreviousDouzikiDisp = GrStr
						.fractionSpace(String.valueOf(totalSrDtoPreviousDouziki.getSrSalTotalPerHeadCnt()), 1, "&nbsp;", true); // 客単価
				this.srhSalTotalPerGroupCntPreviousDouzikiDisp = String.valueOf(totalSrDtoPreviousDouziki.getSrSalTotalPerGroupCnt());

				// 今期、前期の情報から比率を計算する

				// 売上比
				srhSalTotal = new BigDecimal(this.srhSalTotal);
				srhSalTotalPrevious = new BigDecimal(this.srhSalTotalPreviousDouziki);
				srhSalTotalPreviousPercent = multiply(srhSalTotal, new BigDecimal("100"));
				srhSalTotalPreviousPercent = divide(srhSalTotalPreviousPercent, srhSalTotalPrevious, 1,
						BigDecimal.ROUND_HALF_UP);

				// 客数比
				srhHeadCount = new BigDecimal(totalSrDto.getSrHeadCount());
				srhHeadCountPrevious = new BigDecimal(totalSrDtoPreviousDouziki.getSrHeadCount());
				srhHeadCountPreviousPercent = multiply(srhHeadCount, new BigDecimal("100"));
				srhHeadCountPreviousPercent = divide(srhHeadCountPreviousPercent, srhHeadCountPrevious, 1,
						BigDecimal.ROUND_HALF_UP);

				// 客単価比
				srhSalTotalPerHeadCnt = totalSrDto.getSrSalTotalPerHeadCnt();
				srhSalTotalPerHeadCntPrevious = totalSrDtoPreviousDouziki.getSrSalTotalPerHeadCnt();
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
				srhSalTotalPerGroupCntPrevious = totalSrDtoPreviousDouziki.getSrSalTotalPerGroupCnt();
				srhSalTotalPerGroupCntPreviousPercent = multiply(srhSalTotalPerGroupCnt, new BigDecimal("100"));
				srhSalTotalPerGroupCntPreviousPercent = divide(srhSalTotalPerGroupCntPreviousPercent,
						srhSalTotalPerGroupCntPrevious, 1, BigDecimal.ROUND_HALF_UP);

				this.srhSalTotalPreviousDouzikiPercentDisp = srhSalTotalPreviousPercent.toString(); // 売上
																								// 今期/比較期
				this.srhHeadCountPreviousDouzikiPercentDisp = srhHeadCountPreviousPercent.toString(); // 客数
																								// 今期/比較期
				this.srhSalTotalPerHeadCntPreviousDouzikiPercentDisp = srhSalTotalPerHeadCntPreviousPercent.toString(); // 客単価
																													// 今期/比較期
				this.srhGroupCountPreviousDouzikiPercentDisp = srhGroupCountPreviousPercent.toString();
				this.srhSalTotalPerGroupCntPreviousDouzikiPercentDisp = srhSalTotalPerGroupCntPreviousPercent.toString();

			}else{
				// 前期同時期の情報を初期化する
				this.srhOpenDateDispPreviousDouziki = null;
				this.srhSalTotalPreviousDouziki = null;
				this.srhHeadCountPreviousDouziki = null;
				this.srhGroupCountPreviousDouziki = null;
				this.srhSalTotalPerHeadCntPreviousDouzikiDisp = null;
				this.srhSalTotalPerGroupCntPreviousDouzikiDisp = null;

				this.srhSalTotalPreviousDouzikiPercentDisp = null;
				this.srhHeadCountPreviousDouzikiPercentDisp = null;
				this.srhGroupCountPreviousDouzikiPercentDisp = null;
				this.srhSalTotalPerHeadCntPreviousDouzikiPercentDisp = null;
				this.srhSalTotalPerGroupCntPreviousDouzikiPercentDisp = null;
			}

		} else {
			// 年間比較表取得
			SalesResultsHikakuDto srhDto = this.hmma02184Logic.selectYearlyHikaku(this.hansokuUserDto.getCompanyCd(),
					Integer.valueOf(this.schTenpoGroup), this.accountingPeriod, this.dispZeinuki);

			// 年間比較表の設定
			// 今期
			this.srhApNo = this.hmma02184Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(),
					srhDto.getSrhApNo()); // 期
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

			// 前期
			this.srhApNoPrevious = this.hmma02184Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(),
					srhDto.getSrhApNoPrevious()); // 期
			this.srhSalTotalPrevious = srhDto.getSrhSalTotalPrevious(); // 売上
			this.srhHeadCountPrevious = srhDto.getSrhHeadCountPrevious(); // 客数
			this.srhGroupCountPrevious = srhDto.getSrhGroupCountPrevious();
			this.srhSalTotalPerHeadCntPreviousDisp = srhDto.getSrhSalTotalPerHeadCntPreviousDisp(); // 客単価
			this.srhSalTotalPerGroupCntPreviousDisp = srhDto.getSrhSalTotalPerGroupCntPreviousDisp();

			// 返品(負数)対応
			if (null != this.srhSalTotal && null != this.srhSalTotalPrevious
					&& (0 > this.srhSalTotal || 0 > this.srhSalTotalPrevious)) {
				srhDto.setSrhSalTotalPreviousPercent(null); // 売上 当日/比較月
			}
			if (null != this.srhHeadCount && null != this.srhHeadCountPrevious
					&& (0 > this.srhHeadCount || 0 > this.srhHeadCountPrevious)) {
				srhDto.setSrhHeadCountPreviousPercent(null); // 客数 当日/比較月
			}
			if (null != this.srhSalTotalPrevious && null != this.srhHeadCountPrevious
					&& (0 > this.srhSalTotalPrevious || 0 > this.srhHeadCountPrevious)) {
				srhDto.setSrhSalTotalPerHeadCntPrevious(BigDecimal.ZERO); // 客単価
				this.srhSalTotalPerHeadCntPreviousDisp = srhDto.getSrhSalTotalPerHeadCntPreviousDisp(); // 客単価
				srhDto.setSrhSalTotalPerHeadCntPreviousPercent(null); // 客単価
																		// 当日/比較月
			}

			this.srhSalTotalPreviousPercentDisp = srhDto.getSrhSalTotalPreviousPercentDisp(); // 売上
																								// 今期/比較期
			this.srhHeadCountPreviousPercentDisp = srhDto.getSrhHeadCountPreviousPercentDisp(); // 客数
																								// 今期/比較期
			this.srhGroupCountPreviousPercentDisp = srhDto.getSrhGroupCountPreviousPercentDisp();
			this.srhSalTotalPerHeadCntPreviousPercentDisp = srhDto.getSrhSalTotalPerHeadCntPreviousPercentDisp(); // 客単価
																													// 今期/比較期
			this.srhSalTotalPerGroupCntPreviousPercentDisp = srhDto.getSrhSalTotalPerGroupCntPreviousPercentDisp();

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

				this.totalSrDtoPreviousDouziki = this.hmma02184Logic.getSalesResultsHikakuDouziki(this.hansokuUserDto.getCompanyCd(), Integer.valueOf(this.schTenpoGroup), this.dispZeinuki, srhDto.getSrhApNoPrevious());

				if(this.totalSrDtoPreviousDouziki != null){

					// 前期の情報を設定する
					this.srhOpenDateDispPreviousDouziki = this.hmma02184Logic.getAccountingPeriodDouzikiDsp(this.hansokuUserDto.getCompanyCd(), srhDto.getSrhApNoPrevious()); // 期
					this.srhSalTotalPreviousDouziki = totalSrDtoPreviousDouziki.getSrSalTotal(); // 売上
					this.srhHeadCountPreviousDouziki = totalSrDtoPreviousDouziki.getSrHeadCount(); // 客数
					this.srhGroupCountPreviousDouziki = totalSrDtoPreviousDouziki.getSrGroupCount();
					this.srhSalTotalPerHeadCntPreviousDouzikiDisp = GrStr
							.fractionSpace(String.valueOf(totalSrDtoPreviousDouziki.getSrSalTotalPerHeadCnt()), 1, "&nbsp;", true); // 客単価
					this.srhSalTotalPerGroupCntPreviousDouzikiDisp = String.valueOf(totalSrDtoPreviousDouziki.getSrSalTotalPerGroupCnt());

					// 今期、前期の情報から比率を計算する

					// 売上比
					srhSalTotal = new BigDecimal(this.srhSalTotal);
					srhSalTotalPrevious = new BigDecimal(this.srhSalTotalPreviousDouziki);
					srhSalTotalPreviousPercent = multiply(srhSalTotal, new BigDecimal("100"));
					srhSalTotalPreviousPercent = divide(srhSalTotalPreviousPercent, srhSalTotalPrevious, 1,
							BigDecimal.ROUND_HALF_UP);

					// 客数比
					srhHeadCount = new BigDecimal(totalSrDto.getSrHeadCount());
					srhHeadCountPrevious = new BigDecimal(totalSrDtoPreviousDouziki.getSrHeadCount());
					srhHeadCountPreviousPercent = multiply(srhHeadCount, new BigDecimal("100"));
					srhHeadCountPreviousPercent = divide(srhHeadCountPreviousPercent, srhHeadCountPrevious, 1,
							BigDecimal.ROUND_HALF_UP);

					// 客単価比
					srhSalTotalPerHeadCnt = totalSrDto.getSrSalTotalPerHeadCnt();
					srhSalTotalPerHeadCntPrevious = totalSrDtoPreviousDouziki.getSrSalTotalPerHeadCnt();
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
					srhSalTotalPerGroupCntPrevious = totalSrDtoPreviousDouziki.getSrSalTotalPerGroupCnt();
					srhSalTotalPerGroupCntPreviousPercent = multiply(srhSalTotalPerGroupCnt, new BigDecimal("100"));
					srhSalTotalPerGroupCntPreviousPercent = divide(srhSalTotalPerGroupCntPreviousPercent,
							srhSalTotalPerGroupCntPrevious, 1, BigDecimal.ROUND_HALF_UP);

					this.srhSalTotalPreviousDouzikiPercentDisp = srhSalTotalPreviousPercent.toString(); // 売上
																									// 今期/比較期
					this.srhHeadCountPreviousDouzikiPercentDisp = srhHeadCountPreviousPercent.toString(); // 客数
																									// 今期/比較期
					this.srhSalTotalPerHeadCntPreviousDouzikiPercentDisp = srhSalTotalPerHeadCntPreviousPercent.toString(); // 客単価
																														// 今期/比較期
					this.srhGroupCountPreviousDouzikiPercentDisp = srhGroupCountPreviousPercent.toString();
					this.srhSalTotalPerGroupCntPreviousDouzikiPercentDisp = srhSalTotalPerGroupCntPreviousPercent.toString();

				}else{
					// 前期同時期の情報を初期化する
					this.srhOpenDateDispPreviousDouziki = null;
					this.srhSalTotalPreviousDouziki = null;
					this.srhHeadCountPreviousDouziki = null;
					this.srhGroupCountPreviousDouziki = null;
					this.srhSalTotalPerHeadCntPreviousDouzikiDisp = null;
					this.srhSalTotalPerGroupCntPreviousDouzikiDisp = null;

					this.srhSalTotalPreviousDouzikiPercentDisp = null;
					this.srhHeadCountPreviousDouzikiPercentDisp = null;
					this.srhGroupCountPreviousDouzikiPercentDisp = null;
					this.srhSalTotalPerHeadCntPreviousDouzikiPercentDisp = null;
					this.srhSalTotalPerGroupCntPreviousDouzikiPercentDisp = null;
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
					HmCsvByAllStoreAccountImpl.SelectType.TYPE_MONTH, this.kijyunDate, this.isPosKbn(), this.ecSiteAble,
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
	public Class<?> doSelectMonth() {

		Timestamp openDate = this.srItems.get(this.srIndex).getSrOpenDate();
		this.year = Integer.valueOf(GrDate.timestampToStr(openDate, "yyyy"));
		this.month = Integer.valueOf(GrDate.timestampToStr(openDate, "MM"));

		// 売上実績会計別－月別 画面に遷移
		return Hmma02180Page.class;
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
		if (this.accountingPeriodItemsItems.size() <= 3) {
			this.calendarDispIndex = 0;
			return;
		}
		for (int index = 0; index < this.accountingPeriodItemsItems.size(); index++) {
			if (isSelectAccountingPeriod(accountingPeriodItemsItems.get(index))) {
				Integer retIndex = index - 1;
				if (retIndex < 0) {
					this.calendarDispIndex = 0;
					return;
				} else if (retIndex > this.accountingPeriodItemsItems.size() - 3) {
					this.calendarDispIndex = this.accountingPeriodItemsItems.size() - 3;
					return;
				} else {
					this.calendarDispIndex = retIndex;
					return;
				}
			}
		}
		this.calendarDispIndex = 0;
	}

	/**
	 * 会計期間リストに選択中の会計期間が含まれているか判定
	 *
	 * @param apItems
	 * @return
	 */
	private boolean isSelectAccountingPeriod(List<AccountingPeriodDto> apItems) {
		for (AccountingPeriodDto apDto : apItems) {
			if (apDto.getApNo().equals(this.accountingPeriod))
				return true;
		}
		return false;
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

		// 偶数行
		if ((this.srIndex + 1) % 2 == 0)
			ret += HmConst.CLASS_TABLE_ALT;

		// 右揃え
		ret += HmConst.CLASS_CELL_RIGHT;

		return ret;

	}

	/**
	 * 商品グループの有無
	 *
	 * @return
	 */
	public boolean isExistGoodsGroup() {
		if (this.ggItems != null && this.ggItems.size() > 0) return true;
		return false;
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
	 * 月リンクのonclick設定
	 *
	 * @return
	 */
	public String getmonthLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma02184Form:srItems:" + this.srIndex + ":doSelectMonth');";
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
	 * カレンダーのマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarLiStyleClass() {
		String ret = "";
		if (this.apNo.equals(this.accountingPeriod))
			ret += "nowday";
		else if (GrDate.getSysDate().compareTo(this.beginning) >= 0 && GrDate.getSysDate().compareTo(this.ending) <= 0)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーのオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAOnclick() {
		return "selectAccountingPeriodCalendar1('hmma02184Form'," + this.apNo + "," + this.period + "," + this.apItemIndex	+ "," + this.apListNo	+ ")";
		// return "selectAccountingPeriodCalendar('hmma02184Form'," + this.apNo + ")";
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
		if (this.gsItems != null && this.gsItems.size() > 0) return true;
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

		this.accountingPeriodItemIndex -= 1;
		if (accountingPeriodItemIndex < 0) {
			this.listNo -= 1;
			accountingPeriodItemIndex = this.accountingPeriodItemsItems.get(this.listNo).size() -1;
		}

		this.periodNo = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex).getPeriod();
		this.accountingPeriod = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex).getApNo();
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		this.accountingPeriodItemIndex += 1;
		if (accountingPeriodItemIndex >=5) {
			this.listNo += 1;
			accountingPeriodItemIndex = 0;
		}
		this.periodNo = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex).getPeriod();
		this.accountingPeriod = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex).getApNo();
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 *
	 * @return 使用可否
	 */
	public boolean isPrevDate() {

		if (this.periodNo ==null || this.periodNo <= this.accountingPeriodItemsItems.get(0).get(0).getPeriod()) {
			return false;
		} else {
			return true;
		}

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 *
	 * @return 使用可否
	 */
	public boolean isNextDate() {

		if (this.periodNo ==null || this.periodNo >= this.accountingPeriodItemsItems.get(this.accountingPeriodItemsItems.size() - 1)
				.get(this.accountingPeriodItemsItems.get(this.accountingPeriodItemsItems.size() - 1).size() - 1).getPeriod()) {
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
	private List<SalesResultsDto> readCSVFile(int apNo) throws IOException {
		// CSVから取得
		return this.hmma02184Logic.readYearlySalesResults(this.hansokuUserDto.getCompanyCd(),
				this.getBatchCsvFilePath(this.schTenpoGroup, apNo), this.ggItems, this.gsItems);
	}

	/**
	 * csvからリスト取得
	 *
	 * @param apNo
	 * @return
	 * @throws IOException
	 */
	private List<GoodsSectionDto> readCSVFileGoodsSection(int apNo) throws IOException {
		// CSVから取得
		return this.hmma02184Logic.readGoodsSection(this.hansokuUserDto.getCompanyCd(),
				this.getBatchCsvFilePathGoodsSection(this.schTenpoGroup, apNo));
	}

	/**
	 * csvからリスト取得
	 *
	 * @param apNo
	 * @return
	 * @throws IOException
	 */
	private List<GoodsGroupDto> readCSVFileGoodsGroup(int apNo) throws IOException {
		// CSVから取得
		return this.hmma02184Logic.readGoodsGroup(this.hansokuUserDto.getCompanyCd(),
				this.getBatchCsvFilePathGoodsGroup(this.schTenpoGroup, apNo));
	}

	/**
	 * バッチで作成したCSVファイルパス
	 *
	 * @param apNo
	 *
	 * @return
	 * @throws IOException
	 */
	private String getBatchCsvFilePath(String tenpoGroupNo, int apNo) throws IOException {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

		// 所属店舗グループ
		dir += HmConst.COMPANY_FOLDER_NAME + File.separator + this.hansokuUserDto.getCompanyCd() + File.separator
				+ "Hmma02184STask" + File.separator + tenpoGroupNo;
		// String filename = dir + File.separator + "expdata_" +
		// String.format("%1$04d", this.year) + String.format("%1$02d",
		// this.month) + ".csv";
		String filename = dir + File.separator + "expdata_" + apNo + "_" + (this.dispZeinuki ? "zeinuki" : "zeikomi")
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
	private String getBatchCsvFilePathGoodsGroup(String tenpoGroupNo, int apNo) throws IOException {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

		// 所属店舗グループ
		dir += HmConst.COMPANY_FOLDER_NAME + File.separator + this.hansokuUserDto.getCompanyCd() + File.separator
				+ "Hmma02184STask" + File.separator + tenpoGroupNo;
		// String filename = dir + File.separator + "expdata_" +
		// String.format("%1$04d", this.year) + String.format("%1$02d",
		// this.month) + ".csv";
		String filename = dir + File.separator + "expdata_" + apNo + "_" + "goodsGroup.csv";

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
	private String getBatchCsvFilePathGoodsSection(String tenpoGroupNo, int apNo) throws IOException {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

		// 所属店舗グループ
		dir += HmConst.COMPANY_FOLDER_NAME + File.separator + this.hansokuUserDto.getCompanyCd() + File.separator
				+ "Hmma02184STask" + File.separator + tenpoGroupNo;
		// String filename = dir + File.separator + "expdata_" +
		// String.format("%1$04d", this.year) + String.format("%1$02d",
		// this.month) + ".csv";
		String filename = dir + File.separator + "expdata_" + apNo + "_" + "goodsSection.csv";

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
	 * 会計別予算実績－月別をCSVの内容で表示する判定
	 *
	 * @return
	 */
	public boolean isHmma02184CSV() {

		String hmma021CustomizeImagine = this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null,
				"Hmma02184STask");

		if (!GrStr.isBlank(hmma021CustomizeImagine) && HmConst.PARAM_ON.equals(hmma021CustomizeImagine)) {
			return true;
		}

		return false;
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
