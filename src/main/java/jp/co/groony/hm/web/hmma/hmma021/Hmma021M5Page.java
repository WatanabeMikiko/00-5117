/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.TreeMap;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.RaitenDoukiMonthlySummaryDto;
import jp.co.groony.hm.dto.SalesResultsSummaryDto;
import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonLogic.Maeuke;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 売上管理－専用帳票出力－数値管理シート
 * @author a.satou
 */
public class Hmma021M5Page extends Hmma021Page {
	/*----------------------------------------------*/
	/* 遷移元との連携項目（パラメータ）				*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 子画面との連携項目							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021M5";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 出力開始年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM")
	public Timestamp analyzeSta;

	/**
	 * 出力開始年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM")
	public Timestamp analyzeEnd;

	/**
	 * 出力開始年月日 ※analyzeStaが使用されていたため別に定義 datepicker.jsが使えないのでdatepicker2.jsを使用
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp startTs;
	/**
	 * 出力終了年月日 ※analyzeEndが使用されていたため別に定義 datepicker.jsが使えないのでdatepicker2.jsを使用
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp endTs;

	/**
	 * 基準月
	 */
	@PageScope
	public String kijyuntuki;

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
	public int accountingPeriodItemIndex;
	
	/**
	 * リスト番号
	 */
	@PageScope
	public Integer listNo;

	/**
	 * 会計期間(基準会計期間)
	 */
	@PageScope
	public Integer periodNo;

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
	 * 内訳選択会計期間
	 */
	@PageScope
	public Integer selApNo;

	/**
	 * 選択可能最終日
	 */
	@PageScope
	public Date selMaxDate;

	// ↑↑↑↑↑↑↑内訳一覧↑↑↑↑↑↑↑

	/**
	 * 最大値
	 */
	@PageScope
	public Long max1;

	// ----- 売上集計 -----

	/**
	 * 営業月
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM")
	public String openMonth;

	// ----- 全社売上 -----
	/**
	 * 売上目標金額(月単位)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long allObjectsProceeds;

	/**
	 * 売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long allMonthlySales;

	/**
	 * 1人あたりの生産性
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public BigDecimal allFecundity;

	// ----- 店舗売上 -----
	/**
	 * 店舗売上目標(月単位)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long tenpoObjectsProceeds;

	/**
	 * 売上金額[保険]
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountInsurance;

	/**
	 * 矯正売上（現金）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long techSalesAmountFreeCash;

	/**
	 * 矯正売上（クレジット）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long techSalesAmountFreeCredit;

	/**
	 * 物販（現金）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long storeSellSalesAmountFreeCash;

	/**
	 * 物販（クレジット）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long storeSellSalesAmountFreeCredit;
	/**
	 * 自費治療売上合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long selfCareSalesTotal;

	/**
	 * 合計売上高
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long tenpoTotalSales;

	/**
	 * （前年）合計売上高
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long zennenTenpoTotalSales;

	/**
	 * （前年）対比
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal zennenContrast;

	/**
	 * 累積売上合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long cumulativeSalesTotal;

	/**
	 * 単月売上目標差異
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long monthlySalesObjectsProceeds;

	/**
	 * 年間売上目標差異
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long yearSalesDifference;

	/**
	 * １ヶ月継続来院率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal oneMonthContinuousVisitRate;

	/**
	 * ２ヶ月継続来院率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal twoMonthContinuousVisitRate;

	/**
	 * ３ヶ月継続来院率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal threeMonthContinuousVisitRate;

	// ----- 客数 -----
	/**
	 * 延べ来院数(保険＋自由)
	 */
	@PageScope
	public Long dailyVisitorCountCaliOther;

	/**
	 * 延べ来院数（交通事故）
	 */
	@PageScope
	public Long dailyVisitorCountCali;
	/**
	 * 稼働日数
	 */
	@PageScope
	public BigDecimal operatingDate;

	/**
	 * 全患者様一日平均売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public BigDecimal averageSalesAllPatients;

	/**
	 * 一般一日平均来院者数
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal averageSalesDailyVisit;

	/**
	 * 一般通院平均回数
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal averageSalesOutVisit;

	/**
	 * 交通事故一日平均人数
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal accidentDailyAverage;

	/**
	 * 紹介率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal newDiseaseIntroductionRate;

	/**
	 * 回数券購入率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal newDiseaseCourseTicketsRate;

	/**
	 * 2回目リピート率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal secondRepeatRate;

	/**
	 * 3回目リピート率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal thirdRepeatRate;

	/**
	 * 4回目リピート率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal fourthRepeatRate;

	/**
	 * 5回目リピート率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal fifthRepeatRate;

	/**
	 * 6回目リピート率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal sixthRepeatRate;

	/**
	 * 7回目リピート率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal seventhRepeatRate;

	/**
	 * レセプト枚数
	 */
	@PageScope
	public Long monthlyVisitorCountFree;

	/**
	 * 窓口単価（円）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountInsurancePrice;

	/**
	 * 自賠責枚数
	 */
	@PageScope
	public Long monthlyVisitorCountCali;

	/**
	 * 回数券購入単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public BigDecimal unitPriceCaliOtherNewDiseaseCourseTickets;

	// ----- 新患数 -----
	/**
	 * 新患比率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public float visitorCountNewDiseaseRate;

	/**
	 * 新患総人数
	 */
	@PageScope
	public Long visitorCountNewDisease;

	/**
	 * 再診人数
	 */
	@PageScope
	public Long visitorCountRepeatedAgain;

	/**
	 * 再患者２回目リピート率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public float secondCountRepeatedAgainRate;

	/**
	 * 2回目数
	 */
	@PageScope
	public Long secondCountRepeatedAgain;

	/**
	 * 3回目数
	 */
	@PageScope
	public Long thirdCountRepeatedAgain;

	/**
	 * 4回目数
	 */
	@PageScope
	public Long fourthCountRepeatedAgain;
	/**
	 * 5回目数
	 */
	@PageScope
	public Long fifthCountRepeatedAgain;

	/**
	 * 6回目数
	 */
	@PageScope
	public Long sixthCountRepeatedAgain;

	/**
	 * 7回目数
	 */
	@PageScope
	public Long seventhCountRepeatedAgain;

	/**
	 * 新患数 月別来店動機
	 */
	@PageScope
	public Long visitCountNewDisease;

	// ----- 自賠責新規 -----
	/**
	 * 自賠責新患数合計
	 */
	@PageScope
	public Long visitorCountCaliNewDisease;

	/**
	 * 自賠責新規 月別来店動機
	 */
	@PageScope
	public Long visitCountCaliOnewDisease;

	/**
	 * 数値管理	 帳票リスト
	 */
	@PageScope
	public List<SalesResultsSummaryDto> salesResultsSummaryItems;

	/**
	 * 数値管理	 帳票リストINDEX
	 */
	@PageScope
	public Integer salesResultsSummaryIndex;

	/**
	 * 新患数 月別来店動機リスト
	 */
	@PageScope
	public List<RaitenDoukiMonthlySummaryDto> visitCountNewDiseaseItems;

	public int visitCountNewDiseaseIndex;

	/**
	 * 自賠責新規 月別来店動機リスト
	 */
	@PageScope
	public List<RaitenDoukiMonthlySummaryDto> visitCountCaliOnewDiseaseItems;

	public int visitCountCaliOnewDiseaseIndex;

	/**
	 * 来店動機
	 */
	@PageScope
	public String itemName;

	/**
	 * 新患数 月別来店動機名リスト
	 */
	@PageScope
	public List<RaitenDoukiMonthlySummaryDto> visitCountNewDiseaseNameItems;

	public int visitCountNewDiseaseNameIndex;

	/**
	 * 自賠責新規 月別来店動機名リスト
	 */
	@PageScope
	public List<RaitenDoukiMonthlySummaryDto> visitCountCaliOnewDiseaseNameItems;

	public int visitCountCaliOnewDiseaseNameIndex;

	// ----- 売上合計集計 -----
	// ----- 売上集計 -----
	// ----- 全社売上 -----
	/**
	 * 売上目標金額(月単位)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long allObjectsProceedsTotal;

	/**
	 * 売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long allMonthlySalesTotal;

	/**
	 * 1人あたりの生産性
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public BigDecimal allFecundityTotal;

	// ----- 店舗売上 -----
	/**
	 * 店舗売上目標(月単位)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long tenpoObjectsProceedsTotal;

	/**
	 * 売上金額[保険]
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountInsuranceTotal;

	/**
	 * 矯正売上（現金）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long techSalesAmountFreeCashTotal;

	/**
	 * 矯正売上（クレジット）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long techSalesAmountFreeCreditTotal;

	/**
	 * 物販（現金）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long storeSellSalesAmountFreeCashTotal;

	/**
	 * 物販（クレジット）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long storeSellSalesAmountFreeCreditTotal;
	/**
	 * 自費治療売上合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long selfCareSalesTotalTotal;

	/**
	 * 合計売上高
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long tenpoTotalSalesTotal;

	/**
	 * （前年）合計売上高
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long zennenTenpoTotalSalesTotal;

	/**
	 * （前年）対比
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal zennenContrastTotal;

	/**
	 * 累積売上合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long cumulativeSalesTotalTotal;

	/**
	 * 単月売上目標差異
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long monthlySalesObjectsProceedsTotal;

	/**
	 * 年間売上目標差異
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long yearSalesDifferenceTotal;

	/**
	 * １ヶ月継続来院率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public String oneMonthContinuousVisitRateTotal;

	/**
	 * ２ヶ月継続来院率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public String twoMonthContinuousVisitRateTotal;

	/**
	 * ３ヶ月継続来院率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public String threeMonthContinuousVisitRateTotal;

	// ----- 客数 -----
	/**
	 * 延べ来院数(保険＋自由)
	 */
	@PageScope
	public Long dailyVisitorCountCaliOtherTotal;

	/**
	 * 延べ来院数（交通事故）
	 */
	@PageScope
	public Long dailyVisitorCountCaliTotal;
	/**
	 * 稼働日数
	 */
	@PageScope
	public BigDecimal operatingDateTotal;

	/**
	 * 全患者様一日平均売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public BigDecimal averageSalesAllPatientsTotal;

	/**
	 * 一般一日平均来院者数
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal averageSalesDailyVisitTotal;

	/**
	 * 一般通院平均回数
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal averageSalesOutVisitTotal;

	/**
	 * 交通事故一日平均人数
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal accidentDailyAverageTotal;

	/**
	 * 紹介率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public String newDiseaseIntroductionRateTotal;

	/**
	 * 回数券購入率
	 */
	@PageScope
	public String newDiseaseCourseTicketsRateTotal;

	/**
	 * 2回目リピート率
	 */
	@PageScope
	public String secondRepeatRateTotal;

	/**
	 * 3回目リピート率
	 */
	@PageScope
	public String thirdRepeatRateTotal;

	/**
	 * 4回目リピート率
	 */
	@PageScope
	public String fourthRepeatRateTotal;

	/**
	 * 5回目リピート率
	 */
	@PageScope
	public String fifthRepeatRateTotal;

	/**
	 * 6回目リピート率
	 */
	@PageScope
	public String sixthRepeatRateTotal;

	/**
	 * 7回目リピート率
	 */
	@PageScope
	public String seventhRepeatRateTotal;

	/**
	 * レセプト枚数
	 */
	@PageScope
	public Long monthlyVisitorCountFreeTotal;

	/**
	 * 窓口単価（円）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountInsurancePriceTotal;

	/**
	 * 自賠責枚数
	 */
	@PageScope
	public Long monthlyVisitorCountCaliTotal;

	/**
	 * 回数券購入単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public String unitPriceCaliOtherNewDiseaseCourseTicketsTotal;

	// ----- 新患数 -----
	/**
	 * 新患比率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public float visitorCountNewDiseaseRateTotal;

	/**
	 * 新患総人数
	 */
	@PageScope
	public Long visitorCountNewDiseaseTotal;

	/**
	 * 再診人数
	 */
	@PageScope
	public Long visitorCountRepeatedAgainTotal;

	/**
	 * 再患者２回目リピート率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public float secondCountRepeatedAgainRateTotal;

	/**
	 * 2回目数
	 */
	@PageScope
	public Long secondCountRepeatedAgainTotal;

	/**
	 * 3回目数
	 */
	@PageScope
	public Long thirdCountRepeatedAgainTotal;

	/**
	 * 4回目数
	 */
	@PageScope
	public Long fourthCountRepeatedAgainTotal;
	/**
	 * 5回目数
	 */
	@PageScope
	public Long fifthCountRepeatedAgainTotal;

	/**
	 * 6回目数
	 */
	@PageScope
	public Long sixthCountRepeatedAgainTotal;

	/**
	 * 7回目数
	 */
	@PageScope
	public Long seventhCountRepeatedAgainTotal;

	// ----- 自賠責新規 -----
	/**
	 * 自賠責新患数合計
	 */
	@PageScope
	public Long visitorCountCaliNewDiseaseTotal;

	/**
	 * 新患数 月別来店動機合計リスト
	 */
	@PageScope
	public List<RaitenDoukiMonthlySummaryDto> visitCountNewDiseaseTotalItems;

	public int visitCountNewDiseaseTotalIndex;

	/**
	 * 自賠責新規 月別来店動機合計リスト
	 */
	@PageScope
	public List<RaitenDoukiMonthlySummaryDto> visitCountCaliOnewDiseaseTotalItems;

	public int visitCountCaliOnewDiseaseTotalIndex;

	/**
	 * 新患数 月別来店動機合計
	 */
	@PageScope
	public Long values;

	/**
	 * 自賠責新規 月別来店動機合計
	 */
	@PageScope
	public Long values2;

	/**
	 * 月別 来店客数[交通事故(自賠責)以外]
	 */
	public Long monthlyVisitorCountCaliOther;

	/**
	 * 月別 来店客数[交通事故(自賠責)以外]合計
	 */
	public Long monthlyVisitorCountCaliOtherTotal;
	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 売上集計(パーティショニング)タスク処理中
	 */
	@PageScope
	public boolean salesDailySummaryDtaskProcessing = false;
	/**
	 * 売上集計(パーティショニング)タスク終了
	 */
	@PageScope
	public boolean salesDailySummaryDtaskProcessed = false;
	/**
	 * 売上集計(パーティショニング)タスクのタスクID
	 */
	@PageScope
	public Integer salesDailySummaryDtaskId;

	/**
	 * ajax 売上集計(パーティショニング)タスクのタスクID
	 */
	@PageScope
	public Integer ajaxSalesDailySummaryDtaskId;

	/**
	 * 基準会計期間
	 */
	@PageScope
	public Integer kijyunnen;
	/**
	 * 基準会計期間（表示用）
	 */
	@PageScope
	public String kijyunnenDsp;

	/**
	 * カレンダー選択した事を示すフラグ
	 */
	@PageScope
	public boolean calendarSelected;

	/**
	 * 内訳基準年選択フラグ
	 */
	@PageScope
	public boolean kijyunFlg;

	/**
	 * 内訳前年選択フラグ
	 */
	@PageScope
	public boolean zennenFlg;

	/**
	 * 出力月選択した事を示すフラグ
	 */
	@PageScope
	public boolean monthSelected;
	/**
	 * 出力月選択した事を示すフラグ（月表示切替用）
	 */
	@PageScope
	public boolean monthSelectedFlag;

	/**
	 * 次へ前へボタン選択した事を示すフラグ
	 */
	@PageScope
	public boolean monthBtnSelected;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 年間リスト選択した事を示すフラグ（年リスト）
	 */
	@PageScope
	public boolean monthlySelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ(表示件数)
	 */
	@PageScope
	public boolean listSelected;

	/**
	 * 日付選択した事を示すフラグ（日付表示切替用）
	 */
	@PageScope
	public boolean dateSelectedFlag;
	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma021M5Logic hmma021M5Logic;

	public transient Hmma21CommonLogic hmma21CommonLogic;
	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

//		// 画面権限のチェック
//		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
//			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
//		}
		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd())
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		// 基準日初期値セット
		if (null == this.kijyunDate) {
			if (this.isCustomizeDefaultToday()) {
				this.kijyunDate = GrDate.getSysDate();
			} else {
				this.kijyunDate = GrDate.addDate(GrDate.getSysDate(), 0);
			}
		}

		if (this.analyzeSta == null) {
			this.analyzeSta = new Timestamp(this.kijyunDate.getTime());

		}

		//基準日(start)初期値セット
		if( null == this.kijyunDateStart )this.kijyunDateStart = GrDate.getSysDate();
		//基準日(end)初期値セット
		if( null == this.kijyunDateEnd )this.kijyunDateEnd = GrDate.getSysDate();

		// 初期年取得(現年)
		if (null == this.year)
			this.year = Integer.valueOf(GrDate.timestampToStr(this.analyzeSta, "yyyy"));
		// 初期月取得(現月)
		if (null == this.month)
			this.month = Integer.valueOf(GrDate.timestampToStr(this.analyzeSta, "MM"));

		//年リスト取得
		this.accountingPeriodItemsItems = this.hmma021M5Logic.getAccountingPeriodFormList(this.hansokuUserDto.getCompanyCd());
		//初期会計期間取得(今期)
		if( null == this.accountingPeriod )this.accountingPeriod = this.hmma021M5Logic.getNowAccountingPeriod(this.hansokuUserDto.getCompanyCd());

		Date yesterday = GrDate.addDate(GrDate.getSysDate(), -1);
		if (null == this.accountingPeriod)
			this.accountingPeriod = this.hmma021M5Logic.getAccountingPeriodByDate(this.hansokuUserDto.getCompanyCd(),
					yesterday);
		// 表示会計期間設定
		this.selAccountingPeriodDsp = this.hmma021M5Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(),
				this.accountingPeriod);
		String analyzeS = this.hmma021M5Logic.getAccountingStartDsp(this.hansokuUserDto.getCompanyCd(),
				this.accountingPeriod);
		this.analyzeSta = GrDate.strToTimestamp(analyzeS, HmConst.FORMAT_YYYYMMDD);

		String analyzeE = this.hmma021M5Logic.getAccountingEndDsp(this.hansokuUserDto.getCompanyCd(),
				this.accountingPeriod);
		this.analyzeEnd = GrDate.strToTimestamp(analyzeE, HmConst.FORMAT_YYYYMMDD);
		//店舗グループセット
		this.initTenpoGroup(false);

		//内訳選択日付フラグセット
		this.dateFlgSet();

		// データ検索処理
		this.doSerch();

		//カレンダー最終日セット
		this.selMaxDate = GrDate.getSysDate();

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		this.listNo = this.accountingPeriodItemsItems.size() - 1;
		this.accountingPeriodItemIndex = this.accountingPeriodItemsItems.get(this.listNo).size() - 1;
		if (this.accountingPeriodItemIndex >= 0) {
			this.periodNo = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex)
					.getPeriod();
		}
		return null;

	}

	/**
	 * 描画前処理
	 * @return
	 * @throws ParseException
	 * @throws InterruptedException
	 */
	public Class<?> prerender() throws ParseException, InterruptedException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//カレンダー日付選択時処理
		if( true == this.monthlySelected ) {
			int cnt = 0;
			for (AccountingPeriodDto apDto: this.accountingPeriodItems) {
				if(this.accountingPeriod.equals(apDto.getApNo())) {
					this.accountingPeriodItemIndex = cnt;
					break;
				}
				cnt++;
			}
			this.dateSelectedFlag = false;
			this.doSerch();
		}
		//表示件数リスト選択時処理
		if( true == this.listSelected ){
			this.doSerch();
		}
		// 月選択時処理
		if (true == this.monthSelected) {
			//会計期間を出さないためtrue
			this.dateSelectedFlag = true;
			this.doSerch();
		}
		//次へ前へボタン選択時処理
		if( true == this.monthBtnSelected ){
			this.doSerch();
		}

		// 売上集計(パーティショニング)タスク終了時
		if (this.salesDailySummaryDtaskProcessed) {
			if(true != this.monthSelected){
				this.doSerch();
			}
		}

		this.calendarSelected = false;
		this.monthSelectedFlag = false;
		this.monthlySelected = false;
		this.monthBtnSelected = false;
		this.listSelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();

		//カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}

	/**
	 * 再表示ボタン処理
	 * @throws ParseException
	 * @throws InterruptedException
	 */
	public Class<?> doSerch() throws ParseException, InterruptedException {

		//選択店舗グループ名取得
		if( !GrStr.isBlank(this.schTenpoGroup) )this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		if(!this.monthSelected){
			// 表示会計期間月設定
			String analyzeS = this.hmma021M5Logic.getAccountingStartDsp(this.hansokuUserDto.getCompanyCd(),
					this.accountingPeriod);
			this.analyzeSta = GrDate.strToTimestamp(analyzeS, HmConst.FORMAT_YYYYMMDD);

			String analyzeE = this.hmma021M5Logic.getAccountingEndDsp(this.hansokuUserDto.getCompanyCd(),
					this.accountingPeriod);
			this.analyzeEnd = GrDate.strToTimestamp(analyzeE, HmConst.FORMAT_YYYYMMDD);
			//会計期間セット
			this.kijyunnen = this.accountingPeriod;
			//会計期間が有る場合のみ設定、無い場合は初期化
			if(this.kijyunnen != null){
				//表示用会計期間セット
				this.kijyunnenDsp = this.hmma021M5Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(), this.kijyunnen);
			}else{
				//表示用会計期間セット
				this.kijyunnenDsp = null;
			}
		}

		this.salesDailySummaryDtaskId = null;
		this.salesDailySummaryDtaskProcessing = false;

		//内訳選択日付フラグセット
		this.dateFlgSet();
		this.serch();

		this.salesDailySummaryDtaskProcessed = false;

		return null;
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @throws ParseException
	 * @throws InterruptedException
	 */
	private void serch() throws ParseException, InterruptedException{

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// 検索対象月の日付を生成
		Calendar stCal = Calendar.getInstance();
		stCal.clear();
		stCal.set(this.year, this.month - 1, 1); // 当月始
		Calendar edCal = (Calendar) stCal.clone();
		if (this.isThisMonth()) {
			edCal.set(Calendar.DATE,
					Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"))); // 昨日
		} else {
			edCal.set(Calendar.DATE, edCal.getActualMaximum(Calendar.DAY_OF_MONTH)); // 当月末
		}

		this.startTs = GrDate.calendarToTimestamp(stCal);
		this.endTs = GrDate.calendarToTimestamp(edCal);
		this.kijyuntuki = Integer.toString(this.year) + Integer.toString(this.month);

		// 前受機能
		Maeuke maeuke = Maeuke.getMaeukeValue(
				Maeuke.getMaeukeValue(hmma21CommonLogic.isMaeukeAble(this.hansokuUserDto.getCompanyCd())));
		salesReportDataTenpoDto.setMaeuke(maeuke);

		// 検索条件VO作成
		Hmma21CommonDto inputVo = new Hmma21CommonDto(this.hansokuUserDto.getCompanyCd(), officeCd,
				GrDate.dateToStr(this.kijyunDate, "yyyyMMdd"), GrDate.dateToStr(this.kijyunDate, "yyyyMMdd"),
				this.kijyunDate, maeuke, this.hansokuUserDto.getHaUserName());

		// 検索条件VO作成
		Hmma21CommonDto inputVo2 = new Hmma21CommonDto(this.hansokuUserDto.getCompanyCd(), officeCd,
				GrDate.dateToStr(this.kijyunDate, "yyyyMM"), GrDate.dateToStr(this.kijyunDate, "yyyyMM"),
				this.kijyunDate, maeuke, this.hansokuUserDto.getHaUserName());

		// 集計実行
		if (!hmCommonLogic.isReadOnlySite()) { // 参照専用環境では実行しない
			if (!hmma21CommonLogic.isNoExecuteWebSalesDailySummary(this.hansokuUserDto.getCompanyCd())) {
				// 店舗が指定されていて、1営業日の場合のみ再集計する
				if (!this.salesDailySummaryDtaskProcessed && inputVo.companyCd != null && officeCd != null
						&& !GrStr.isBlank(inputVo.openDateStart) && !GrStr.isBlank(inputVo.openDateEnd)
						&& GrStr.compareString(inputVo.openDateStart, inputVo.openDateEnd)) {
					// 未処理データがある場合、集計する
					if (this.hmma21CommonLogic.isSalesUnattended(inputVo.companyCd, officeCd, inputVo.openDateStart,
							inputVo.openDateEnd, this.hansokuUserDto.getHaUserId())) {
							this.salesDailySummaryDtaskId = this.hmma021M5Logic
									.registSalesDailySummaryDTask(inputVo.companyCd, officeCd, inputVo.openDateStart);
							this.salesDailySummaryDtaskProcessing = true;
							this.salesDailySummaryDtaskProcessed = false;
							return;
					} else if (this.hmma21CommonLogic.isSalesUnattended2(inputVo.companyCd, officeCd, inputVo2.openDateStart,
							inputVo2.openDateEnd, this.hansokuUserDto.getHaUserId())) {
						this.salesDailySummaryDtaskId = this.hmma021M5Logic
								.registSalesDailySummaryDTask(inputVo.companyCd, officeCd, inputVo2.openDateStart);
						this.salesDailySummaryDtaskProcessing = true;
						this.salesDailySummaryDtaskProcessed = false;
						return;
					}
				}
			} else {
				// 集計実行しない場合は未集計データの有無を確認
				this.salesUnattended = this.hmma21CommonLogic.isSalesUnattended(inputVo.companyCd, officeCd,
						inputVo.openDateStart, inputVo.openDateEnd, this.hansokuUserDto.getHaUserId());
			}
		}

//		List<SalesDailySummaryDto> salesDailySummaryList = hmma21CommonLogic.salesDailySummarySelectById(
//				inputVo.companyCd, Integer.valueOf(this.schTenpoGroup), inputVo.openDateStart, inputVo.openDateEnd, 0,
//				1);
//
//		List<SalesMonthlySummaryDto> salesMonthlySummaryList = hmma21CommonLogic.salesMonthlySummarySelectById(
//				inputVo.companyCd, Integer.valueOf(this.schTenpoGroup), inputVo2.openDateStart, inputVo2.openDateEnd, 0,
//				1);
//
//		List<RaitenDoukiMonthlySummaryDto> raitenDoukiMonthlySummaryList = hmma21CommonLogic.raitenDoukiMonthlySummarySelectById(
//				inputVo.companyCd, Integer.valueOf(this.schTenpoGroup), inputVo2.openDateStart, inputVo2.openDateEnd, 0,
//				1);
//
//		if (salesDailySummaryList == null || salesDailySummaryList.size() == 0) {
//
//			SalesDailySummaryDto salesDailySummary = new SalesDailySummaryDto();
//			// 会社コード
//			salesDailySummary.setCompanyCd(0);
//			// 店舗コード
//			salesDailySummary.setOfficeCd(0);
//			// 営業日
//			salesDailySummary.setOpenDate(null);
//			// 総売上
//			salesDailySummary.setTotalSales(0L);
//
//			Create create = hmma21CommonLogic.create(inputVo, salesDailySummary).execute();
//			// 画面表示プロパティ＆PDFプロパティに値セット
//			salesReportDataTenpoMappingToPageAndPdf(create, this, salesReportDataTenpoDto);
//			 ----- ドロア内現金集計 ----------
//					setCashDrawerData(officeCd);
//
//			return;
//		}
//
//		// データ取得
//		SalesDailySummaryDto salesDailySummary = salesDailySummaryList.get(0);
//
//		if(salesMonthlySummaryList.size() != 0 ){
//			SalesMonthlySummaryDto salesMonthlySummary = salesMonthlySummaryList.get(0);
//		}
//
//		if(raitenDoukiMonthlySummaryList.size() != 0 ){
//			RaitenDoukiMonthlySummaryDto raitenDoukiMonthlySummary = raitenDoukiMonthlySummaryList.get(0);
//		}
//		Create create = hmma21CommonLogic.create(inputVo, salesDailySummary).execute();
//
//		// 画面表示プロパティ＆PDFプロパティに値セット
//		salesReportDataTenpoMappingToPageAndPdf(create, this, salesReportDataTenpoDto);
//
//		// ↑の処理で入らないので入れる
//		salesReportDataTenpoDto.setNominateTechSalesRate(create.proceedsItems.nominateTechRate);
//	AccountingPeriodDto apDto = this.accountingPeriodDao.selectById(companyCd, apNo);


		// 出力期間チェック
		this.analyzeValidation(this.analyzeSta, this.analyzeEnd);

		String anzSta1 = GrDate.timestampToStr(this.analyzeSta, "yyyyMMdd");
		String anzEnd2 = GrDate.timestampToStr(this.analyzeEnd, "yyyyMMdd");

		if(!this.monthSelected){
			//選択月表示
			this.salesResultsSummaryItems = this.hmma021M5Logic.getSalesResultsSummaryDtoYear(this.getHansokuUserDto().getCompanyCd(), officeCd, this.accountingPeriod, this.dispZeinuki,
					this.kijyunDate, this.monthSelected, null, null);
		} else {
			this.salesResultsSummaryItems = this.hmma021M5Logic.getSalesResultsSummaryDtoYear(this.getHansokuUserDto().getCompanyCd(), officeCd, this.accountingPeriod, this.dispZeinuki,
					this.kijyunDate, this.monthSelected, anzSta1, anzEnd2);
		}
		//新患数 月別来店動機名リスト取得
		this.visitCountNewDiseaseNameItems = this.hmma021M5Logic.getVisitCountNewDiseaseNameList(this.getHansokuUserDto().getCompanyCd(), officeCd, inputVo2.openDateStart );
		//自賠責新規 月別来店動機名リスト
		this.visitCountCaliOnewDiseaseNameItems = this.hmma021M5Logic.getVisitCountCaliOnewDiseaseNameList(this.getHansokuUserDto().getCompanyCd(), officeCd, inputVo2.openDateStart );

		// ----- 合計値算出 -----
		//売上
		this.allMonthlySalesTotal = 0L;
		//売上目標金額(月単位)
		this.allObjectsProceedsTotal = 0L;
		//1人あたりの生産性
		this.allFecundityTotal =  BigDecimal.ZERO;
		//店舗売上目標(月単位)
		this.tenpoObjectsProceedsTotal = 0L;
		//売上金額[保険]
		this.salesAmountInsuranceTotal = 0L;
		//矯正売上（現金）
		this.techSalesAmountFreeCashTotal = 0L;
		//矯正売上（クレジット）
		this.techSalesAmountFreeCreditTotal = 0L;
		//物販（現金）
		this.storeSellSalesAmountFreeCashTotal = 0L;
		//物販（クレジット）
		this.storeSellSalesAmountFreeCreditTotal = 0L;
		//自費治療売上合計
		this.selfCareSalesTotalTotal = 0L;
		//合計売上高
		this.tenpoTotalSalesTotal = 0L;
		//（前年）合計売上高
		this.zennenTenpoTotalSalesTotal = 0L;
		//（前年）対比
		this.zennenContrastTotal = BigDecimal.ZERO;
		//累積売上合計
		this.cumulativeSalesTotalTotal = 0L;
		//単月売上目標差異
		this.monthlySalesObjectsProceedsTotal = 0L;
		//年間売上目標差異
		this.yearSalesDifferenceTotal = 0L;
		//１ヶ月継続来院率
		this.oneMonthContinuousVisitRateTotal = null;
		//２ヶ月継続来院率
		this.twoMonthContinuousVisitRateTotal = null;
		//３ヶ月継続来院率
		this.threeMonthContinuousVisitRateTotal = null;

		// ----- 客数 -----
		//延べ来院数(保険＋自由)
		this.dailyVisitorCountCaliOtherTotal = 0L;
		//延べ来院数（交通事故）
		this.dailyVisitorCountCaliTotal = 0L;
		//稼働日数
		this.operatingDateTotal = BigDecimal.ZERO;
		//全患者様一日平均売上
		this.averageSalesAllPatientsTotal = BigDecimal.ZERO;
		//一般一日平均来院者数
		this.averageSalesDailyVisitTotal = BigDecimal.ZERO;
		//一般通院平均回数
		this.averageSalesOutVisitTotal = BigDecimal.ZERO;
		//交通事故一日平均人数
		this.accidentDailyAverageTotal = BigDecimal.ZERO;
		//紹介率
		this.newDiseaseIntroductionRateTotal = null;
		//回数券購入率
		this.newDiseaseCourseTicketsRateTotal = null;
		//2回目リピート率
		this.secondRepeatRateTotal = null;
		//3回目リピート率
		this.thirdRepeatRateTotal = null;
		//4回目リピート率
		this.fourthRepeatRateTotal = null;
		//5回目リピート率
		this.fifthRepeatRateTotal = null;
		//6回目リピート率
		this.sixthRepeatRateTotal = null;
		//7回目リピート率
		this.seventhRepeatRateTotal = null;
		//レセプト枚数
		this.monthlyVisitorCountFreeTotal = 0L;
		//窓口単価（円）
		this.salesAmountInsurancePriceTotal = 0L;
		//自賠責枚数
		this.monthlyVisitorCountCaliTotal = 0L;
		//回数券購入単価
		this.unitPriceCaliOtherNewDiseaseCourseTicketsTotal = null;

		// ----- 新患数 -----
		//新患比率
		this.visitorCountNewDiseaseRateTotal = 0;
		//新患総人数
		this.visitorCountNewDiseaseTotal = 0L;
		//再診人数
		this.visitorCountRepeatedAgainTotal = 0L;
		//再患者２回目リピート率
		this.secondCountRepeatedAgainRateTotal = 0;
		//2回目数
		this.secondCountRepeatedAgainTotal = 0L;
		//3回目数
		this.thirdCountRepeatedAgainTotal = 0L;
		//4回目数
		this.fourthCountRepeatedAgainTotal = 0L;
		//5回目数
		this.fifthCountRepeatedAgainTotal = 0L;
		//6回目数
		this.sixthCountRepeatedAgainTotal = 0L;
		//7回目数
		this.seventhCountRepeatedAgainTotal = 0L;
		//自賠責新患数合計
		this.visitorCountCaliNewDiseaseTotal = 0L;
		//月別 来店客数[交通事故(自賠責)以外]合計
		this.monthlyVisitorCountCaliOtherTotal = 0L;

		this.visitCountNewDiseaseTotalItems = new ArrayList<RaitenDoukiMonthlySummaryDto>();

		this.visitCountCaliOnewDiseaseTotalItems = new ArrayList<RaitenDoukiMonthlySummaryDto>();

		TreeMap<String, Long> vTotal = new TreeMap<String, Long>();
		TreeMap<String, Long> vOnewTotal = new TreeMap<String, Long>();

		for(SalesResultsSummaryDto sDto : this.salesResultsSummaryItems){
			//売上
			this.allMonthlySalesTotal += sDto.getAllMonthlySales();
			//売上目標金額(月単位)
			this.allObjectsProceedsTotal += sDto.getAllObjectsProceeds();
			//1人あたりの生産性
//			this.allFecundityTotal = this.allFecundityTotal.add(sDto.getAllFecundity());
			//店舗売上目標(月単位)
			this.tenpoObjectsProceedsTotal += sDto.getTenpoObjectsProceeds();
			//売上金額[保険]
			this.salesAmountInsuranceTotal += sDto.getSalesAmountInsurance();
			//矯正売上（現金）
			this.techSalesAmountFreeCashTotal += sDto.getTechSalesAmountFreeCash();
			//矯正売上（クレジット）
			this.techSalesAmountFreeCreditTotal += sDto.getTechSalesAmountFreeCredit();
			//物販（現金）
			this.storeSellSalesAmountFreeCashTotal += sDto.getStoreSellSalesAmountFreeCash();
			//物販（クレジット）
			this.storeSellSalesAmountFreeCreditTotal += sDto.getStoreSellSalesAmountFreeCredit();
			//自費治療売上合計
			this.selfCareSalesTotalTotal += sDto.getSelfCareSalesTotal();
			//合計売上高
			this.tenpoTotalSalesTotal += sDto.getTenpoTotalSales();
			//（前年）合計売上高
			this.zennenTenpoTotalSalesTotal += sDto.getZennenTenpoTotalSales();
			//（前年）対比
			this.zennenContrastTotal = this.zennenContrastTotal.add(sDto.getZennenContrast());
			//累積売上合計
			this.cumulativeSalesTotalTotal = sDto.getCumulativeSalesTotal();
			//単月売上目標差異
			this.monthlySalesObjectsProceedsTotal += sDto.getMonthlySalesObjectsProceeds();
			//年間売上目標差異
			this.yearSalesDifferenceTotal = sDto.getYearSalesDifference();
			//１ヶ月継続来院率
			this.oneMonthContinuousVisitRateTotal = String.valueOf("-");
			//２ヶ月継続来院率
			this.twoMonthContinuousVisitRateTotal = String.valueOf("-");
			//３ヶ月継続来院率
			this.threeMonthContinuousVisitRateTotal = String.valueOf("-");

			// ----- 客数 -----
			//延べ来院数(保険＋自由)
			this.dailyVisitorCountCaliOtherTotal += sDto.getDailyVisitorCountCaliOther();
			//延べ来院数（交通事故）
			this.dailyVisitorCountCaliTotal += sDto.getDailyVisitorCountCali();
			//稼働日数
			if(sDto.getOperatingDate() != null) {
				this.operatingDateTotal = this.operatingDateTotal.add(sDto.getOperatingDate());
			} else {
				this.operatingDateTotal = BigDecimal.ZERO;
			}
			//全患者様一日平均売上
			this.averageSalesAllPatientsTotal = this.averageSalesAllPatientsTotal.add(sDto.getAverageSalesAllPatients());
			//一般一日平均来院者数
			this.averageSalesDailyVisitTotal = this.averageSalesDailyVisitTotal.add(sDto.getAverageSalesDailyVisit());
			//一般通院平均回数
			this.averageSalesOutVisitTotal = this.averageSalesOutVisitTotal.add(sDto.getAverageSalesOutVisit());;
			//交通事故一日平均人数
			this.accidentDailyAverageTotal = this.accidentDailyAverageTotal.add(sDto.getAccidentDailyAverage());
			//紹介率
			this.newDiseaseIntroductionRateTotal = String.valueOf("-");
			//回数券購入率
			this.newDiseaseCourseTicketsRateTotal = String.valueOf("-");
			//2回目リピート率
			this.secondRepeatRateTotal = String.valueOf("-");
			//3回目リピート率
			this.thirdRepeatRateTotal = String.valueOf("-");
			//4回目リピート率
			this.fourthRepeatRateTotal = String.valueOf("-");
			//5回目リピート率
			this.fifthRepeatRateTotal = String.valueOf("-");
			//6回目リピート率
			this.sixthRepeatRateTotal = String.valueOf("-");
			//7回目リピート率
			this.seventhRepeatRateTotal = String.valueOf("-");
			//レセプト枚数
			this.monthlyVisitorCountFreeTotal += sDto.getMonthlyVisitorCountFree();
			//窓口単価（円）
			this.salesAmountInsurancePriceTotal += sDto.getSalesAmountInsurancePrice();
			//自賠責枚数
			this.monthlyVisitorCountCaliTotal += sDto.getMonthlyVisitorCountCali();
			//回数券購入単価
			this.unitPriceCaliOtherNewDiseaseCourseTicketsTotal = String.valueOf("-");

			// ----- 新患数 -----
			//新患比率
			this.visitorCountNewDiseaseRateTotal += sDto.getVisitorCountNewDiseaseRate();
			//新患総人数
			this.visitorCountNewDiseaseTotal += sDto.getVisitorCountNewDisease();
			//再診人数
			this.visitorCountRepeatedAgainTotal += sDto.getVisitorCountRepeatedAgain();
			//再患者２回目リピート率
			this.secondCountRepeatedAgainRateTotal += sDto.getSecondCountRepeatedAgainRate();
			//2回目数
			this.secondCountRepeatedAgainTotal += sDto.getSecondCountRepeatedAgain();
			//3回目数
			this.thirdCountRepeatedAgainTotal += sDto.getThirdCountRepeatedAgain();
			//4回目数
			this.fourthCountRepeatedAgainTotal += sDto.getFourthCountRepeatedAgain();
			//5回目数
			this.fifthCountRepeatedAgainTotal += sDto.getFifthCountRepeatedAgain();
			//6回目数
			this.sixthCountRepeatedAgainTotal += sDto.getSixthCountRepeatedAgain();
			//7回目数
			this.seventhCountRepeatedAgainTotal += sDto.getSeventhCountRepeatedAgain();
			//自賠責新患数合計
			this.visitorCountCaliNewDiseaseTotal += sDto.getVisitorCountCaliNewDisease();
			//月別 来店客数[交通事故(自賠責)以外]合計
			this.monthlyVisitorCountCaliOtherTotal += sDto.getMonthlyVisitorCountCaliOther();

			//新患数 月別来店動機合計値算出
			if(sDto.getVisitCountNewDiseaseItems().size() != 0) {
				for(RaitenDoukiMonthlySummaryDto visitCountNewDiseaseDto : sDto.getVisitCountNewDiseaseItems()){

					Long visitCount = vTotal.get(visitCountNewDiseaseDto.getItemCd());
					if(visitCount == null) visitCount = 0L;
					vTotal.put(visitCountNewDiseaseDto.getItemCd(), visitCountNewDiseaseDto.getVisitCountNewDisease() + visitCount);

				}
			}

			//自賠責新規 月別来店動機合計値算出
			if(sDto.getVisitCountCaliOnewDiseaseItems().size() != 0) {
				for(RaitenDoukiMonthlySummaryDto visitCountCaliOnewDiseaseDto : sDto.getVisitCountCaliOnewDiseaseItems()){

					Long visitCountCaliOnew = vOnewTotal.get(visitCountCaliOnewDiseaseDto.getItemCd());
					if(visitCountCaliOnew == null) visitCountCaliOnew = 0L;
					vOnewTotal.put(visitCountCaliOnewDiseaseDto.getItemCd(), visitCountCaliOnewDiseaseDto.getVisitCountCaliOnewDisease() + visitCountCaliOnew);
				}
			}
		}

		//------- 小数点計算用 --------
		//1人あたりの生産性
		if(this.tenpoTotalSalesTotal != 0) {
			Long staffCount = this.hmma021M5Logic.getAllFecundityStaff(this.hansokuUserDto.getCompanyCd(), officeCd);
			if (staffCount == 0L) {
				this.allFecundityTotal = BigDecimal.ZERO;
			} else {
				double fecundityCount = ((double) this.tenpoTotalSalesTotal / staffCount);
				BigDecimal fecundity = new BigDecimal(fecundityCount);
				this.allFecundityTotal = fecundity.setScale(0, BigDecimal.ROUND_HALF_UP);
			}
		} else {
			this.allFecundityTotal = BigDecimal.ZERO;
		}

		//（前年）対比
		if(this.tenpoTotalSalesTotal != 0 && this.zennenTenpoTotalSalesTotal != 0) {
			double a = ((double) this.tenpoTotalSalesTotal * 100 / this.zennenTenpoTotalSalesTotal);
			BigDecimal b = new BigDecimal(a);
			this.zennenContrastTotal = b.setScale(1, BigDecimal.ROUND_HALF_UP);
		} else {
			this.zennenContrastTotal = BigDecimal.ZERO;
		}
		//全患者様一日平均売上
		if(this.tenpoTotalSalesTotal != 0 && this.operatingDateTotal != BigDecimal.ZERO) {
			BigDecimal a = new BigDecimal(this.tenpoTotalSalesTotal);
			BigDecimal b = operatingDateTotal;
			BigDecimal c = a.divide(b, 0, BigDecimal.ROUND_HALF_UP);
			this.averageSalesAllPatientsTotal = c;
		} else {
			this.averageSalesAllPatientsTotal = BigDecimal.ZERO;
		}
		//一般一日平均来院者数
		if(this.dailyVisitorCountCaliOtherTotal != 0 && this.operatingDateTotal != BigDecimal.ZERO) {
			BigDecimal a = new BigDecimal(this.dailyVisitorCountCaliOtherTotal);
			BigDecimal b = operatingDateTotal;
			BigDecimal c = a.divide(b, 1, BigDecimal.ROUND_HALF_UP);
			this.averageSalesDailyVisitTotal = c;
		} else {
			this.averageSalesDailyVisitTotal = BigDecimal.ZERO;
		}
		//交通事故一日平均人数
		if(this.dailyVisitorCountCaliTotal != 0 && this.operatingDateTotal != BigDecimal.ZERO) {
			BigDecimal a = new BigDecimal(this.dailyVisitorCountCaliTotal);
			BigDecimal b = operatingDateTotal;
			BigDecimal c = a.divide(b, 1, BigDecimal.ROUND_HALF_UP);
			this.accidentDailyAverageTotal = c;
		} else {
			this.accidentDailyAverageTotal = BigDecimal.ZERO;
		}
		//一般通院平均回数
		if(this.dailyVisitorCountCaliOtherTotal != 0 && this.monthlyVisitorCountCaliOtherTotal != 0) {
			BigDecimal a = new BigDecimal(this.dailyVisitorCountCaliOtherTotal);
			BigDecimal b = new BigDecimal(this.monthlyVisitorCountCaliOtherTotal);
			BigDecimal c = a.divide(b, 1, BigDecimal.ROUND_HALF_UP);
			this.averageSalesOutVisitTotal = c;
		} else {
			this.averageSalesOutVisitTotal = BigDecimal.ZERO;
		}

		//再患者２回目リピート率
		if(this.secondCountRepeatedAgainTotal != 0 && this.visitorCountRepeatedAgainTotal != 0) {
			BigDecimal a = new BigDecimal(this.secondCountRepeatedAgainTotal);
			BigDecimal b = new BigDecimal(this.visitorCountRepeatedAgainTotal);
			BigDecimal c = a.multiply(new BigDecimal(100)).divide(b, 1, BigDecimal.ROUND_HALF_UP);
			this.secondCountRepeatedAgainRateTotal = c.floatValue();
		} else {
			this.secondCountRepeatedAgainRateTotal = 0F;
		}

		//新患比率
		if(this.visitorCountNewDiseaseTotal != 0 && this.monthlyVisitorCountFreeTotal != 0) {
			BigDecimal a = new BigDecimal(this.visitorCountNewDiseaseTotal);
			BigDecimal b = new BigDecimal(this.monthlyVisitorCountFreeTotal);
			BigDecimal c = a.multiply(new BigDecimal(100)).divide(b, 1, BigDecimal.ROUND_HALF_UP);
			this.visitorCountNewDiseaseRateTotal = c.floatValue();
		} else {
			this.visitorCountNewDiseaseRateTotal = 0F;
		}
		//Mapの値をリスト化
		List<Long> visitCountNewDiseaseTotalMapItems = new ArrayList<Long>(vTotal.values());

		for(Long vi : visitCountNewDiseaseTotalMapItems){
			RaitenDoukiMonthlySummaryDto vNewDiseaseDto = new RaitenDoukiMonthlySummaryDto();
			vNewDiseaseDto.setValues(vi);
			this.visitCountNewDiseaseTotalItems.add(vNewDiseaseDto);
		}

		//Mapの値をリスト化
		List<Long> visitCountOnewDiseaseTotalMapItems = new ArrayList<Long>(vOnewTotal.values());

		for(Long vi : visitCountOnewDiseaseTotalMapItems){
			RaitenDoukiMonthlySummaryDto vOnewDiseaseDto = new RaitenDoukiMonthlySummaryDto();
			vOnewDiseaseDto.setValues2(vi);
			this.visitCountCaliOnewDiseaseTotalItems.add(vOnewDiseaseDto);
		}

		//出力月選択フラグをリセット
		this.monthSelected= false;
	}

	/**
	 * CSVエクスポート
	 * @throws IOException
	 */
	public void doExport() throws IOException {
		this.exportVisitCountNewDiseaseCSV(
				this.tmpFolder,
				this.salesResultsSummaryItems,
				this.visitCountNewDiseaseTotalItems,
				this.visitCountCaliOnewDiseaseTotalItems,
				this);
	}

	/**
	 * 年別画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021M5() {

		return Hmma021M5Page.class;
	}

	/**
	 * 売上データ画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021M6() {

		return Hmma021M6Page.class;
	}

	/**
	 * 内訳表示日付セット
	 */
	private void dateFlgSet(){
		this.selAccountingPeriodDsp = this.hmma021M5Logic.getAccountingPeriodDsp(this.hansokuUserDto.getCompanyCd(),this.kijyunnen, this.analyzeSta, this.analyzeEnd);
		this.selApNo = this.kijyunnen;
		this.kijyunFlg = true;
	}

	/**
	 * カレンダーの初期表示位置
	 * @return
	 */
	private void setCalendarDispIndex() {
		if(this.accountingPeriodItemsItems.size() <= 3){
			this.calendarDispIndex = 0;
			return;
		}
		for(int index = 0 ; index < this.accountingPeriodItemsItems.size() ; index++){
			if(isSelectAccountingPeriod(accountingPeriodItemsItems.get(index))){
				Integer retIndex = index -1;
				if(retIndex < 0){
					this.calendarDispIndex = 0;
					return;
				}else if(retIndex > this.accountingPeriodItemsItems.size() - 3){
					this.calendarDispIndex = this.accountingPeriodItemsItems.size() - 3;
					return;
				}else{
					this.calendarDispIndex = retIndex;
					return;
				}
			}
		}
		this.calendarDispIndex = 0;
	}

	/**
	 * 会計期間リストに選択中の会計期間が含まれているか判定
	 * @param apItems
	 * @return
	 */
	private boolean isSelectAccountingPeriod(List<AccountingPeriodDto> apItems){
		for(AccountingPeriodDto apDto : apItems){
			if(apDto.getApNo().equals(this.accountingPeriod))return true;
		}
		return false;
	}

	/**
	 * 出力期間チェック
	 *
	 * @param 期間開始日付
	 * @param 期間終了日付
	 *
	 */
	protected void analyzeValidation(final Timestamp analyzeSta, final Timestamp analyzeEnd) {

		if(this.monthSelected){
			// 開始日入力チェック
			if (analyzeSta == null) {
				throw new SRuntimeException("Eapp1214");
			}

			// 終了日入力チェック
			if (analyzeEnd == null) {
				throw new SRuntimeException("Eapp1215");
			}

			// 開始日が終了日より未来日の場合は入力エラー
			final String staStr = GrDate.timestampToStr(analyzeSta, "yyyyMMdd");
			final long staLong = Long.valueOf(staStr);
			final String endStr = GrDate.timestampToStr(analyzeEnd, "yyyyMMdd");
			final long endLong = Long.valueOf(endStr);
			if (staLong > endLong) {
				throw new SRuntimeException("Iapp1215");
			}

			// 終了日に未来日が入力された場合はエラー
			final String nowtimeStr = GrDate.timestampToStr(analyzeEnd, "yyyyMMdd");
			final long nowtimeLong = Long.valueOf(nowtimeStr);
			if (endLong > nowtimeLong) {
				throw new SRuntimeException("Iapp1216");
			}

			String mm = GrDate.dateToStr(analyzeSta, "yyyyMM").substring(5,6);
			String ya = GrDate.dateToStr(analyzeSta, "yyyyMM").substring(0,4);
			int year = Integer.parseInt(ya);
			int oneMonthAgo = Integer.parseInt(mm);
			int oneDayAgo = GrDate.getManthEnd(year, oneMonthAgo-1);
			Date monthAgo = GrDate.changeDate(year+1, oneMonthAgo-1, oneDayAgo);

			final String staMonthAgo = GrDate.dateToStr(monthAgo, "yyyyMMdd");
			final long staLongMonthAgo = Long.valueOf(staMonthAgo);
			if (staLongMonthAgo < endLong) {
			// 出力最大期間を超過している場合は入力エラー
				throw new SRuntimeException("Iapp1228");
			}
		}
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getSaleMonthrowStyleClass() {

		String ret = "";

		//最大値
		if( !new Long( 0 ).equals( 1 ) && this.allMonthlySales.equals(1) )ret += HmConst.CLASS_TR_MAX;
		//偶数行
		else if(( this.salesResultsSummaryIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		//右揃え
		ret += HmConst.CLASS_CELL_RIGHT;

		return ret;
	}

	/**
	 * 店舗切り替えボタン表示可否
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup(){

		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * カレンダーのマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarLiStyleClass() {
		String ret = "";
		if(this.apNo.equals(this.accountingPeriod)) ret += "nowday";
		else if(GrDate.getSysDate().compareTo(this.beginning) >= 0 && GrDate.getSysDate().compareTo(this.ending) <= 0) ret += "today";
		return ret;
	}

	/**
	 * カレンダーのオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAOnclick() {
		return "selectAccountingPeriodCalendar1('hmma021M5Form'," + this.apNo + "," + this.period + ","
		+ this.apItemIndex + "," + this.apListNo + ")";
	}

	/**
	 * ajax売上集計(パーティショニング)タスク終了確認
	 *
	 * @return
	 */
	public boolean ajaxIsEndSalesDailySummaryDTaskStatus() {

		return this.hmma021M5Logic.isEndSalesDailySummaryDTaskStatus(this.ajaxSalesDailySummaryDtaskId);

	}

	/**
	 *  新患数の名前ダイナミックプロパティ
	 * @return
	 */
	public String getvisitCountNewDiseaseNameTpTitle() {
		return this.visitCountNewDiseaseNameItems.get(this.visitCountNewDiseaseNameIndex).getItemName();
	}

	/**
	 *  自賠責新規の名前ダイナミックプロパティ
	 * @return
	 */
	public String getvisitCountCaliOnewDiseaseNameTpTitle() {
		return this.visitCountCaliOnewDiseaseNameItems.get(this.visitCountCaliOnewDiseaseNameIndex).getItemName();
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
			accountingPeriodItemIndex = this.accountingPeriodItemsItems.get(this.listNo).size() - 1;
		}

		this.periodNo = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex)
				.getPeriod();
		this.accountingPeriod = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex)
				.getApNo();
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
		if (accountingPeriodItemIndex >= 5) {
			this.listNo += 1;
			accountingPeriodItemIndex = 0;
		}
		this.periodNo = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex)
				.getPeriod();
		this.accountingPeriod = this.accountingPeriodItemsItems.get(this.listNo).get(this.accountingPeriodItemIndex)
				.getApNo();
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate(){

		if (this.periodNo == null || this.periodNo <= this.accountingPeriodItemsItems.get(0).get(0).getPeriod()) {
			return false;
		} else {
			return true;
		}

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isNextDate(){

		if (this.periodNo == null
				|| this.periodNo >= this.accountingPeriodItemsItems.get(this.accountingPeriodItemsItems.size() - 1)
						.get(this.accountingPeriodItemsItems.get(this.accountingPeriodItemsItems.size() - 1).size() - 1)
						.getPeriod()) {
			return false;
		} else {
			return true;
		}

	}

	/**
	 * 新患数結合数
	 * @return
	 */
	public String getvisitCountNewDiseaseColumnColspan() {
		return String.valueOf(this.visitCountNewDiseaseNameItems.size() + 10);
	}

	/**
	 * 自賠責新規結合数
	 * @return
	 */
	public String getvisitCountCaliOnewDiseaseColumnColspan() {
		return String.valueOf(this.visitCountCaliOnewDiseaseNameItems.size() + 1);
	}
}
