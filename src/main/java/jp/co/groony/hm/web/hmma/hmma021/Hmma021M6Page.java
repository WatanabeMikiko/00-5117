/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.RaitenDoukiDailySummaryDto;
import jp.co.groony.hm.dto.SalesDataSummaryDto;
import jp.co.groony.hm.dto.SalesGoodsWorkDailySummaryDto;
import jp.co.groony.hm.dto.SalesStaffDailySummarySecondDto;
import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonLogic.Maeuke;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 売上管理－専用帳票出力－売上データ
 * @author a.satou
 */
public class Hmma021M6Page extends Hmma021Page {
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
	private static final String PAGE_ID = "hmma_hmma021_hmma021M6";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 出力開始年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp analyzeSta;
	/**
	 * 基準年月日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp startTs;

	/**
	 * 集計時基準日
	 */
	@PageScope
	public Date kijyunDay;

	/**
	 * 会計期間NO
	 */
	@PageScope
	public Integer apNo;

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
	 * 来店動機名
	 */
	@PageScope
	public String itemName;

	/**
	 * 担当者ID
	 */
	@PageScope
	public String haUserId;

	/**
	 * 担当者ID
	 */
	@PageScope
	public String haUserName;

	/**
	 * 業務商品名
	 */
	@PageScope
	public String goodsWorkName;

	/**
	 * 使用人数
	 */
	@PageScope
	public Integer headCount;

	/**
	 * 出庫数
	 */
	@PageScope
	public Integer goodsOutCnt;

	/**
	 * 累積稼働日数(表示用)
	 */
	@PageScope
	public BigDecimal operatingDayAccumulationDisp;

	/**
	 * 保険来院経路 日別来店動機合計合計値用
	 */
	@PageScope
	public Long values;

	/**
	 * 自賠責来院経路 日別来店動機合計値用
	 */
	@PageScope
	public Long values2;

	/**
	 * 院内回数券ＭＡＸ購入率 合計値用
	 */
	@PageScope
	public BigDecimal maxValues;

	/**
	 * 新規２回目リピート率（院）合計値用
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal repeatValues;

	/**
	 * 男性比率合計値用
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal maleValues;

	/**
	 * 女性比率合計値用
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal femaleValues;

	/**
	 * 再患２回目リピート率（院）合計値用
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal repeatAgainValues;

	/**
	 * 出庫数合計値用
	 */
	@PageScope
	public Integer goodsOutCntValues;

	/**
	 * 治療時間合計値用
	 */
	@PageScope
	public Long treatmentTimeValues;

	// ↑↑↑↑↑↑↑内訳一覧↑↑↑↑↑↑↑

	/**
	 * 最大値
	 */
	@PageScope
	public Long max1;

	// ----- 売上集計 -----

	/**
	 * 営業日(表示用)
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public String openDate;

	/**
	 * 営業日(計算用)
	 */
	@PageScope
	public String openDateSt;
	//------ 目標/9月稼働日数29.5日 -------
	/**
	 * 稼働日数
	 */
	@PageScope
	public BigDecimal operatingDay;

	/**
	 * 累積稼働日数
	 */
	@PageScope
	public BigDecimal operatingDayAccumulation;

	/**
	 * 自賠責を除いた1人あたりの総単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public BigDecimal cailOtherAllFecundity;

	/**
	 * 回数券購入単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public BigDecimal unitPriceCaliOtherNewDiseaseCourseTickets;

	// ----- 売上目標 -----
	/**
	 * 売上目標 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long tenpoObjectsProceeds;

	/**
	 * 売上目標 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long tenpoObjectsProceedsAccumulation;

	// ----- 売上実績 -----
	/**
	 * 売上実績 当日売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long tenpoTotalSales;

	/**
	 * 売上実績 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long tenpoTotalSalesAccumulation;

	// ----- 達成率 -----
	/**
	 * 達成率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal achievementRate;

	/**
	 * 差
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long achievementRateDifference;

	// ----- 回数券 -----
	/**
	 * 当日(新規)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountNewDiseaseCourseTicketsCash;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountNewDiseaseCourseTicketsCashAccumulation;

	/**
	 * 当日(従来)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountRepeatedCourseTicketsCash;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountRepeatedCourseTicketsCashAccumulation;

	/**
	 * 総延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long courseTicketsCashAccumulation;

	// ----- 回数券(クレジット) -----
	/**
	 * 当日(新規)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountNewDiseaseCourseTicketsCredit;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountNewDiseaseCourseTicketsCreditAccumulation;

	/**
	 * 当日(従来)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountRepeatedCourseTicketsCredit;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountRepeatedCourseTicketsCreditAccumulation;

	/**
	 * 総延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long courseTicketsCreditAccumulation;

	// ----- 回数券目標 -----
	/**
	 * 一日目標
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long objectsProceedsCourseTickets;

	/**
	 * 一日達成率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal achievementRateCourseTickets;

	/**
	 * 延べ目標
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long objectsProceedsCourseTicketsAccumulation;

	/**
	 * 延べ実績
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long courseTicketsAccumulation;

	/**
	 * 延べ達成率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal achievementRateCourseTicketsAccumulation;

	/**
	 * 差
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long achievementRateCourseTicketsDifference;

	// ----- 窓口 -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountInsurance;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountInsuranceAccumulation;

	// ----- 実費合計（現金） -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalActualExpensesCash;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalActualExpensesCashAccumulation;

	// ----- 初検料（現金） -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountCash;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountCashAccumulation;

	// ----- マッサージ（現金） -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long massageCash;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long massageCashAccumulation;

	// ----- MPF（現金） -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long mpfCash;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long mpfCashAccumulation;

	// ----- 鍼灸（現金） -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long acupunctureMoxibustionCash;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long acupunctureMoxibustionCashAccumulation;

	// ----- 円皮鍼 -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long circularSkinAcupuncture;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long circularSkinAcupunctureAccumulation;

	// ----- 産後矯正（現金） -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long postpartumCorrectionCash;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long postpartumCorrectionCashAccumulation;

	// ----- マタニティー -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long maternitySales;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long maternitySalesAccumulation;

	// ----- オスグット（現金） -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long osgutSalesCash;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long osgutSalesCashAccumulation;

	// ----- 楽トレ -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long rakuTrainSales;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long rakuTrainSalesAccumulation;

	// ----- 物販 -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long storeSales;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long storeSalesAccumulation;

	// ----- アティーボハイソックス -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long atiboHighSocksSales;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long atiboHighSocksSalesAccumulation;

	/**
	 * クレジット
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long atiboHighSocksCredit;

	// ----- ドレナージュスパッツ -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long drainageSpatsSales;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long drainageSpatsSalesAccumulation;

	// ----- パンプ -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long pumpSales;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long pumpSalesAccumulation;

	// ----- その他（3つの商品以外） -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long otherNotThreeSales;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long otherNotThreeSalesAccumulation;

	// ----- グラント以外 -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long otherGrantSales;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long otherGrantSalesAccumulation;

	// ----- 枕 -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long pillowSales;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long pillowSalesAccumulation;

	// ----- 患者内訳数 -----
	/**
	 * レセ数（保険・実費）
	 */
	@PageScope
	public Long visitorCountCaliOtherNewDisease;

	/**
	 * レセ数（自賠責）
	 */
	@PageScope
	public Long visitorCountCaliNewDisease;

	/**
	 * 計
	 */
	@PageScope
	public Long visitorCountCaliTotal;

	// ----- 総患者数 -----
	// ----- 総患者 -----
	/**
	 * 当日(日別売上集計.来店客数[ユニーク])
	 */
	@PageScope
	public Long salesDailyVisitorCountUnique;

	/**
	 * 合計
	 */
	@PageScope
	public Long visitorCountUniqueTotal;

	/**
	 * 平均
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal visitorCountUniqueAverage;

	// ----- 新患内訳 -----
	/**
	 * AM
	 */
	@PageScope
	public Long visitorCountNewDiseaseAm;

	/**
	 * PM
	 */
	@PageScope
	public Long visitorCountNewDiseasePm;

	// ----- 新患 -----
	/**
	 * 当日
	 */
	@PageScope
	public Long visitorCountNewDisease;

	/**
	 * 合計
	 */
	@PageScope
	public Long visitorCountNewDiseaseTotal;

	// ----- 再患 -----
	/**
	 * 当日
	 */
	@PageScope
	public Long visitorCountRepeatedAgain;

	/**
	 * 合計
	 */
	@PageScope
	public Long visitorCountRepeatedAgainTotal;

	// ----- 回数券購入者 -----
	/**
	 * 当日
	 */
	@PageScope
	public Long visitorCountNewDiseaseCourseTickets;

	/**
	 * 延べ
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long visitorCountNewDiseaseCourseTicketsAccumulation;

	// ----- 保険来院経路 -----
	// ----- 来院経路 -----
	/**
	 * 保険来院経路 日別来店動機リスト
	 */
	@PageScope
	public List<RaitenDoukiDailySummaryDto> visitCountNewDiseaseItems;

	public int visitCountNewDiseaseIndex;

	/**
	 * 日別初回来店動機集計 来店客数[交通事故(自賠責)]
	 */
	@PageScope
	public Long visitCountCali;

	/**
	 * 合計
	 */
	@PageScope
	public Long visitCountNewDiseaseTotal;

	// ----- 交通事故・労災患者数 -----
	// ----- 来院数 -----
	/**
	 * 当日
	 */
	@PageScope
	public Long visitorCountCaliWorkersAccident;

	/**
	 * 合計
	 */
	@PageScope
	public Long visitorCountCaliWorkersAccidentTotal;

	/**
	 * 平均
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal visitorCountCaliWorkersAccidentAverage;

	// ----- 新患 -----
	/**
	 * 当日
	 */
	@PageScope
	public Long visitorCountCaliWorkersAccidentNewDisease;

	/**
	 * 合計
	 */
	@PageScope
	public Long visitorCountCaliWorkersAccidentNewDiseaseTotal;

	// ----- 再患 -----
	/**
	 * 当日
	 */
	@PageScope
	public Long visitorCountCaliWorkersAccidentRepeatedAgain;

	/**
	 * 合計
	 */
	@PageScope
	public Long visitorCountCaliWorkersAccidentRepeatedAgainTotal;

	// ----- 自賠責来院経路 -----
	// ----- 来院経路 -----
	/**
	 * 自賠責来院経路 日別来店動機リスト
	 */
	@PageScope
	public List<RaitenDoukiDailySummaryDto> visitCountCaliOnewDiseaseItems;

	public int visitCountCaliOnewDiseaseIndex;

	/**
	 * 日別初回来店動機集計.来店客数[交通事故(自賠責)以外]
	 */
	@PageScope
	public Long visitCountCaliOther;

	/**
	 * 合計
	 */
	@PageScope
	public Long visitCountCaliOnewDiseaseTotal;

	// ----- 院内回数券購入率 -----
	/**
	 * 院内回数券購入率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal visitorCountNewDiseaseCourseTicketsRate;

	/**
	 * 院内回数券ＭＡＸ購入率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal visitorCountNewDiseaseCourseTicketsMaxRate;

	// ----- 担当者ループ -----
	/**
	 * 担当別 院内回数券ＭＡＸ購入率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal visitorCountNewDiseaseCourseTicketsMaxRate_Tantou;

	/**
	 * 担当別 院内回数券ＭＡＸ購入率 リスト
	 */
	@PageScope
	public List<SalesStaffDailySummarySecondDto> visitorCountNewDiseaseCourseTicketsMaxItems;

	/**
	 * 新規２回目リピート率（院）
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal newSecondRepeatRate_Hospital;

	/**
	 * 担当別 新規２回目リピート率（院）
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal newSecondRepeatRate_Tantou;

	/**
	 * 担当別 リピート率（院）リスト
	 */
	@PageScope
	public List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondRepeatRateItems;

	/**
	 * 男性比率(院)
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal dailyVisitorCountMale;

	/**
	 * 女性比率(院)
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal dailyVisitorCountFemale;

	/**
	 * 担当別売上集計.来店客数[ユニーク]
	 */
	public Long staffVisitorCountUnique;

	// ----- 客数 -----
	/**
	 * 担当別 男性比率 リスト
	 */
	@PageScope
	public List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondMaleItems;

	/**
	 * 担当別 女性比率 リスト
	 */
	@PageScope
	public List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondFemaleItems;

	/**
	 * 担当別 来店客数[男性]
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal visitorCountMaleRate;
	/**
	 * 担当別 来店客数[女性]
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal visitorCountFemaleRate;

	/**
	 * 再患２回目リピート率（院）
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal secondCountRepeatedAgainRate_Hospital;

	/**
	 * 担当別 再患２回目リピート率（院）
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal secondRepeatRate_Tantou;

	// ----- 業務商品 -----
	/**
	 * 業務商品 日別業務商品集計リスト
	 */
	@PageScope
	public List<SalesGoodsWorkDailySummaryDto> salesGoodsWorkDailySummaryDtoListItems;

	public Integer salesGoodsWorkDailySummaryDtoListIndex;

	// ----- 治療時間　（１５分） -----
	/**
	 * 治療時間
	 */
	@PageScope
	public Long treatmentTime;

	/**
	 * 治療時間 担当別治療時間リスト
	 */
	@PageScope
	public List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondItems;

	/**
	 * 数値管理	 帳票リスト
	 */
	@PageScope
	public List<SalesDataSummaryDto> salesDataSummaryItems;

	public int salesDataSummaryIndex;

	/**
	 * 保険来院経路 日別来店動機名リスト
	 */
	@PageScope
	public List<RaitenDoukiDailySummaryDto> visitCountNewDiseaseNameItems;

	public int visitCountNewDiseaseNameIndex;

	/**
	 * 自賠責来院経路 日別来店動機名リスト
	 */
	@PageScope
	public List<RaitenDoukiDailySummaryDto> visitCountCaliOnewDiseaseNameItems;

	public int visitCountCaliOnewDiseaseNameIndex;

	/**
	 * 担当名 院内回数券ＭＡＸ購入率 リスト
	 */
	@PageScope
	public List<SalesStaffDailySummarySecondDto> visitorCountNewDiseaseCourseTicketsMaxNameItems;

	/**
	 * 担当名 新規２回目リピート率（院）リスト
	 */
	@PageScope
	public List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondNewRepeatRateNameItems;

	/**
	 * 担当名 男性比率 リスト
	 */
	@PageScope
	public List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondMaleNameItems;

	/**
	 * 担当名 女性比率 リスト
	 */
	@PageScope
	public List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondFemaleNameItems;

	/**
	 * 担当名 再患２回目リピート率（院）リスト
	 */
	@PageScope

	public List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondRepeatAgainRateNameItems;
	// ----- 業務商品 -----
	/**
	 * 業務商品名 リスト
	 */
	@PageScope
	public List<SalesGoodsWorkDailySummaryDto> salesGoodsWorkDailySummaryDtoListNameItems;

	public Integer salesGoodsWorkDailySummaryDtoListNameIndex;
	/**
	 * 治療時間 担当名リスト
	 */
	@PageScope
	public List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondNameItems;

	// ----- 合計 -----
	/**
	 * 累積稼働日数
	 */
	@PageScope
	public BigDecimal operatingDayAccumulationTotal;

	/**
	 * 自賠責を除いた1人あたりの総単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public BigDecimal cailOtherAllFecundityTotal;

	/**
	 * 回数券購入単価
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public BigDecimal unitPriceCaliOtherNewDiseaseCourseTicketsTotal;

	// ----- 売上目標 -----
	/**
	 * 売上目標 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long tenpoObjectsProceedsTotal;

	/**
	 * 売上目標 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long tenpoObjectsProceedsAccumulationTotal;

	// ----- 売上実績 -----
	/**
	 * 売上実績 当日売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long tenpoTotalSalesTotal;

	/**
	 * 売上実績 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long tenpoTotalSalesAccumulationTotal;
	// ----- 達成率 -----
	/**
	 * 達成率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal achievementRateTotal;

	/**
	 * 差
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long achievementRateDifferenceTotal;

	// ----- 回数券 -----
	/**
	 * 当日(新規)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountNewDiseaseCourseTicketsCashTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountNewDiseaseCourseTicketsCashAccumulationTotal;

	/**
	 * 当日(従来)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountRepeatedCourseTicketsCashTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountRepeatedCourseTicketsCashAccumulationTotal;

	/**
	 * 総延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long courseTicketsCashAccumulationTotal;

	// ----- 回数券(クレジット) -----
	/**
	 * 当日(新規)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountNewDiseaseCourseTicketsCreditTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountNewDiseaseCourseTicketsCreditAccumulationTotal;

	/**
	 * 当日(従来)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountRepeatedCourseTicketsCreditTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountRepeatedCourseTicketsCreditAccumulationTotal;

	/**
	 * 総延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long courseTicketsCreditAccumulationTotal;

	// ----- 回数券目標 -----
	/**
	 * 一日目標
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long objectsProceedsCourseTicketsTotal;

	/**
	 * 一日達成率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal achievementRateCourseTicketsTotal;

	/**
	 * 延べ目標
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long objectsProceedsCourseTicketsAccumulationTotal;

	/**
	 * 延べ実績
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long courseTicketsAccumulationTotal;

	/**
	 * 延べ達成率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal achievementRateCourseTicketsAccumulationTotal;

	/**
	 * 差
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long achievementRateCourseTicketsDifferenceTotal;

	// ----- 窓口 -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountInsuranceTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountInsuranceAccumulationTotal;

	// ----- 実費合計（現金） -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalActualExpensesCashTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long totalActualExpensesCashAccumulationTotal;

	// ----- 初検料（現金） -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountCashTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountCashAccumulationTotal;

	// ----- マッサージ（現金） -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long massageCashTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long massageCashAccumulationTotal;

	// ----- MPF（現金） -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long mpfCashTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long mpfCashAccumulationTotal;

	// ----- 鍼灸（現金） -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long acupunctureMoxibustionCashTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long acupunctureMoxibustionCashAccumulationTotal;

	// ----- 円皮鍼 -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long circularSkinAcupunctureTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long circularSkinAcupunctureAccumulationTotal;

	// ----- 産後矯正（現金） -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long postpartumCorrectionCashTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long postpartumCorrectionCashAccumulationTotal;

	// ----- マタニティー -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long maternitySalesTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long maternitySalesAccumulationTotal;

	// ----- オスグット（現金） -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long osgutSalesCashTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long osgutSalesCashAccumulationTotal;

	// ----- 楽トレ -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long rakuTrainSalesTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long rakuTrainSalesAccumulationTotal;

	// ----- 物販 -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long storeSalesTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long storeSalesAccumulationTotal;

	// ----- アティーボハイソックス -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long atiboHighSocksSalesTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long atiboHighSocksSalesAccumulationTotal;

	/**
	 * クレジット
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long atiboHighSocksCreditTotal;

	// ----- ドレナージュスパッツ -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long drainageSpatsSalesTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long drainageSpatsSalesAccumulationTotal;

	// ----- パンプ -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long pumpSalesTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long pumpSalesAccumulationTotal;

	// ----- その他（3つの商品以外） -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long otherNotThreeSalesTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long otherNotThreeSalesAccumulationTotal;

	// ----- グラント以外 -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long otherGrantSalesTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long otherGrantSalesAccumulationTotal;

	// ----- 枕 -----
	/**
	 * 当日
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long pillowSalesTotal;

	/**
	 * 延べ売上
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long pillowSalesAccumulationTotal;

	// ----- 患者内訳数 -----
	/**
	 * レセ数（保険・実費）
	 */
	@PageScope
	public Long visitorCountCaliOtherNewDiseaseTotal;

	/**
	 * レセ数（自賠責）
	 */
	@PageScope
	public Long totalVisitorCountCaliNewDisease;

	/**
	 * 計
	 */
	@PageScope
	public Long totalVisitorCountCaliTotal;

	// ----- 総患者数 -----
	// ----- 総患者 -----
	/**
	 * 当日
	 */
	@PageScope
	public Long visitorCountUniqueAllTotal;

	/**
	 * 合計
	 */
	@PageScope
	public Long visitorCountUniqueTotal_Total;

	/**
	 * 平均
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal visitorCountUniqueAverageTotal;

	// ----- 新患内訳 -----
	/**
	 * AM
	 */
	@PageScope
	public Long visitorCountNewDiseaseAmTotal;

	/**
	 * PM
	 */
	@PageScope
	public Long visitorCountNewDiseasePmTotal;

	// ----- 新患 -----
	/**
	 * 当日
	 */
	@PageScope
	public Long visitorCountNewDiseaseAllTotal;

	/**
	 * 合計
	 */
	@PageScope
	public Long totalisitorCountNewDiseaseTotal_Total;

	// ----- 再患 -----
	/**
	 * 当日
	 */
	@PageScope
	public Long visitorCountRepeatedAgainAllTotal;

	/**
	 * 合計
	 */
	@PageScope
	public Long visitorCountRepeatedAgainTotal_Total;

	// ----- 回数券購入者 -----
	/**
	 * 当日
	 */
	@PageScope
	public Long visitorCountNewDiseaseCourseTicketsTotal;

	/**
	 * 延べ
	 */
	@PageScope
	public Long visitorCountNewDiseaseCourseTicketsAccumulationTotal;

	// ----- 保険来院経路 -----
	// ----- 来院経路 -----
	/**
	 * 保険来院経路 日別来店動機合計リスト
	 */
	@PageScope
	public List<RaitenDoukiDailySummaryDto> visitCountNewDiseaseTotalItems;

	public int visitCountNewDiseaseTotalIndex;

	/**
	 * 合計
	 */
	@PageScope
	public Long visitCountNewDiseaseTotal_Total;

	// ----- 交通事故・労災患者数 -----
	// ----- 来院数 -----
	/**
	 * 当日
	 */
	@PageScope
	public Long visitorCountCaliWorkersAccidentAllTotal;

	/**
	 * 合計
	 */
	@PageScope
	public Long visitorCountCaliWorkersAccidentTotal_Total;

	/**
	 * 平均
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal visitorCountCaliWorkersAccidentAverageTotal;

	// ----- 新患 -----
	/**
	 * 当日
	 */
	@PageScope
	public Long visitorCountCaliWorkersAccidentNewDiseaseAllTotal;

	/**
	 * 合計
	 */
	@PageScope
	public Long visitorCountCaliWorkersAccidentNewDiseaseTotal_Total;

	// ----- 再患 -----
	/**
	 * 当日
	 */
	@PageScope
	public Long visitorCountCaliWorkersAccidentRepeatedAgainAllTotal;

	/**
	 * 合計
	 */
	@PageScope
	public Long visitorCountCaliWorkersAccidentRepeatedAgainTotal_Total;

	// ----- 自賠責来院経路 -----
	// ----- 来院経路 -----
	/**
	 * 自賠責来院経路 日別来店動機合計リスト
	 */
	@PageScope
	public List<RaitenDoukiDailySummaryDto> visitCountCaliOnewDiseaseTotalItems;

	public int visitCountCaliOnewDiseaseTotalIndex;

	/**
	 * 合計
	 */
	@PageScope
	public Long visitCountCaliOnewDiseaseTotal_Total;

	// ----- 院内回数券購入率 -----
	/**
	 * 院内回数券購入率 合計
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal visitorCountNewDiseaseCourseTicketsRateTotal;

	/**
	 * 院内回数券ＭＡＸ購入率 合計
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal visitorCountNewDiseaseCourseTicketsMaxRateTotal;

	/**
	 * 院内回数券ＭＡＸ購入率
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal visitorCountNewDiseaseCourseTicketsMaxTotal;

	/**
	 * 新規２回目リピート率（院）
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal newSecondRepeatRate_HospitalTotal;

	/**
	 * 担当別 新規２回目リピート率（院）
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal newSecondRepeatRate_TantouTotal;

	/**
	 * 男性比率(院)
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal dailyVisitorCountMaleTotal;

	/**
	 * 女性比率(院)
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal dailyVisitorCountFemaleTotal;

	/**
	 * 担当別 来店客数[男性]
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal visitorCountMaleRateTotal;
	/**
	 * 担当別 来店客数[女性]
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal visitorCountFemaleRateTotal;

	/**
	 * 再患２回目リピート率（院）
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal secondCountRepeatedAgainRate_HospitalTotal;

	/**
	 * 担当別 再患２回目リピート率（院）
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal secondRepeatRate_TantouTotal;

	/**
	 * 担当別 院内回数券ＭＡＸ購入率合計リスト
	 */
	@PageScope
	public List<SalesStaffDailySummarySecondDto> visitorCountNewDiseaseCourseTicketsMaxTotalItems;

	/**
	 * 担当別 新規２回目リピート率（院）合計リスト
	 */
	@PageScope
	public List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondNewRepeatRateTotalItems;

	/**
	 * 担当別 男性比率合計リスト
	 */
	@PageScope
	public List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondMaleTotalItems;

	/**
	 * 担当別 女性比率合計リスト
	 */
	@PageScope
	public List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondFemaleTotalItems;

	/**
	 * 担当別 再患２回目リピート率（院）合計リスト
	 */
	@PageScope
	public List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondRepeatAgainRateTotalItems;

	// ----- 業務商品 -----
	/**
	 * 業務商品 日別業務商品集計合計リスト
	 */
	@PageScope
	public List<SalesGoodsWorkDailySummaryDto> salesGoodsWorkDailySummaryDtoListTotalItems;

	public Integer salesGoodsWorkDailySummaryDtoListTotalIndex;
	// ----- 治療時間　（１５分） -----
	/**
	 * 治療時間 担当別治療時間合計リスト
	 */
	@PageScope
	public List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondTotalItems;

	//--------- 計算用 ----------
	/**
	 * 日別売上集計.2回目数[新患]
	 */
	@PageScope
	public Long secondCountNewDisease;

	/**
	 * 日別担当 売上集計.来店客数[新患]
	 */
	@PageScope
	public Long visitorCountNewDisease_staff;

	/**
	 * 日別担当別 売上集計.2回目数[再診・再来]
	 */
	@PageScope
	public Long secondCountRepeatedAgain;

	/**
	 * 日別担当別 売上集計.来店客数[再診・再来]
	 */
	@PageScope
	public Long visitorCountRepeatedAgain_staff;

	/**
	 * 日別売上集計.来店客数[男性]
	 */
	@PageScope
	public Long visitorCountMale;

	/**
	 * 日別売上集計.来店客数[男性]
	 */
	@PageScope
	public Long visitorCountFemale;

	/**
	 * 男性比率(院)
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal dailyVisitorCountMale_rate;

	/**
	 * 女性比率(院)
	 */
	@PageScope
	@NumberConverter(pattern = "0.0")
	public BigDecimal dailyVisitorCountFemale_rate;

	/**
	 * 日別売上集計.来店客数[新患][コースチケット購入]
	 */
	@PageScope
	public Long visitorCountNewDiseaseCourseTicketsMax;

	/**
	 * 日別売上集計.来店客数[新患][コースチケット購入]
	 */
	@PageScope
	public Long staffVisitorCountNewDisease;

	/**
	 * 日別売上集計.売上金額[交通事故(自賠責)]
	 */
	@PageScope
	public Long salesAmountCali;

	/**
	 * 日別売上集計.来店客数[交通事故(自賠責)]
	 */
	@PageScope
	public Long visitorCountCali;

	/**
	 * 日別売上集計.売上金額[交通事故(自賠責)以外][新患][コースチケット購入]
	 */
	@PageScope
	public Long salesAmountCaliOtherNewDiseaseCourseTickets;

	/**
	 *  来店客数[交通事故(自賠責)以外][新患][コースチケット購入]()
	 */
	@PageScope
	public Long visitorCountCaliOtherNewDiseaseCourseTickets;

	/**
	 * 当日(従来)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountCourseTicketsCash;

	/**
	 * 当日(従来)
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salesAmountCourseTicketsCashTotal;
	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 内訳選択区分[1:基準年 2:前年 ]
	 */
	@SubapplicationScope
	public String selYearKbn;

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
	 * カレンダー選択した事を示すフラグ
	 */
	@PageScope
	public boolean calendarSelected;

	/**
	 * 業務商品 日別業務商品集計リスト 使用人数有無フラグ
	 */
	@PageScope
	public boolean goodsWorkHeadCntFlg;

	/**
	 * 休日フラグ
	 */
	@PageScope
	public boolean holidayFlg;

	/**
	 * 休業日項目名
	 */
	@PageScope
	public String holidayColumnName;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 年間リスト選択した事を示すフラグ（年リスト）
	 */
	@PageScope
	public boolean monthlySelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ(店舗切替)
	 */
	@PageScope
	public boolean listSelected;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma021M6Logic hmma021M6Logic;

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

		// 年リスト取得
		this.yearItems = this.hmma021M6Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());

		if (this.analyzeSta == null) {
			this.analyzeSta = new Timestamp(this.kijyunDate.getTime());

		}
		// 初期年取得(現年)
		if (null == this.year)
			this.year = Integer.valueOf(GrDate.timestampToStr(this.analyzeSta, "yyyy"));
		// 初期月取得(現月)
		if (null == this.month)
			this.month = Integer.valueOf(GrDate.timestampToStr(this.analyzeSta, "MM"));

		//内訳表示月初期値セット
		if( GrStr.isBlank(this.selYearKbn) ){
			this.selYearKbn = "1";
		}
		//店舗グループセット
		this.initTenpoGroup(false);

		this.goodsWorkHeadCntFlg = false;

		// データ検索処理
		this.doSerch();

		//休業日表示項目取得
		this.holidayColumnName = this.hmCommonLogic.getStrParam( null, null, "holiday.Column.name");

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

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
			//基準日の詳細表示に設定
			this.selYearKbn = "1";
			this.doSerch();
		}

		//店舗切替時処理
		if( true == this.listSelected ){
			this.doSerch();
		}
		// 売上集計(パーティショニング)タスク終了時
		if (this.salesDailySummaryDtaskProcessed) {
			this.doSerch();
		}

		this.calendarSelected = false;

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

		//休業日表示項目取得　ﾌﾞﾗｳｻﾞｰ戻る対応
		this.holidayColumnName = this.hmCommonLogic.getStrParam( null, null, "holiday.Column.name");

		this.salesDailySummaryDtaskId = null;
		this.salesDailySummaryDtaskProcessing = false;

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
			edCal.set(Calendar.DATE, Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"))); // 昨日
		} else {
			edCal.set(Calendar.DATE, edCal.getActualMaximum(Calendar.DAY_OF_MONTH)); // 当月末
		}

		this.startTs = GrDate.calendarToTimestamp(stCal);
		//月初日をセット
		this.kijyunDate = GrDate.timestampToDate(this.startTs);
		//基準日を固定
		this.kijyunDay = this.kijyunDate;
		String mm = GrDate.timestampToStr(this.startTs, "yyyyMM").substring(4,6);

		int yyyy = this.year;
	    int MM = this.month;
		int day = GrDate.getManthEnd(yyyy, MM);

		String eDay = String.valueOf(day);
		String oDate = yyyy + mm + "01";
		String eDate = yyyy + mm + eDay;

		// 前受機能
		Maeuke maeuke = Maeuke.getMaeukeValue(Maeuke.getMaeukeValue(hmma21CommonLogic.isMaeukeAble(this.hansokuUserDto.getCompanyCd())));
		salesReportDataTenpoDto.setMaeuke(maeuke);

		// 検索条件VO作成
		Hmma21CommonDto inputVo = new Hmma21CommonDto(this.hansokuUserDto.getCompanyCd(), officeCd,
				GrDate.dateToStr(this.kijyunDay, "yyyyMMdd"), GrDate.dateToStr(this.kijyunDay, "yyyyMMdd"),
				this.kijyunDate, maeuke, this.hansokuUserDto.getHaUserName());

		// 集計実行
		if (!hmCommonLogic.isReadOnlySite()) { // 参照専用環境では実行しない
			if (!hmma21CommonLogic.isNoExecuteWebSalesDailySummary(this.hansokuUserDto.getCompanyCd())) {
				// 店舗が指定されていて、1営業日の場合のみ再集計する
				boolean isProcSummaryTask = true;
				isProcSummaryTask &= inputVo.companyCd != null;                                       // 会社コードが設定されている
				isProcSummaryTask &= officeCd != null;                                                // 店舗コードが設定されている
				isProcSummaryTask &= !GrStr.isBlank(inputVo.openDateStart);                           // 集計対象日（開始）が特定できている
				isProcSummaryTask &= !GrStr.isBlank(inputVo.openDateEnd);                             // 集計対象日（終了）が特定できている
				isProcSummaryTask &= GrStr.compareString(inputVo.openDateStart, inputVo.openDateEnd); // 集計対象日（開始）と（終了）が一致している
				isProcSummaryTask &= !this.salesDailySummaryDtaskProcessed;                           // 集計バッチ未実行

				if (isProcSummaryTask) {
					// 未処理データがある場合、集計する
					if (this.hmma21CommonLogic.isSalesUnattended(inputVo.companyCd, officeCd, inputVo.openDateStart, inputVo.openDateEnd, this.hansokuUserDto.getHaUserId())) {
						this.salesDailySummaryDtaskId = this.hmma021M6Logic.registSalesDailySummaryDTask(inputVo.companyCd, officeCd, inputVo.openDateStart);
						this.salesDailySummaryDtaskProcessing = true;
						this.salesDailySummaryDtaskProcessed = false;
						return;
					}
				}
			} else {
				// 集計実行しない場合は未集計データの有無を確認
				this.salesUnattended = this.hmma21CommonLogic.isSalesUnattended(inputVo.companyCd, officeCd, inputVo.openDateStart, inputVo.openDateEnd, this.hansokuUserDto.getHaUserId());
			}
		}

		//日別売上データリスト表示
		this.salesDataSummaryItems = this.hmma021M6Logic.getSalesDataSummaryDtoDaily(this.getHansokuUserDto().getCompanyCd(), officeCd, this.dispZeinuki, this.kijyunDate);

		//新患数 月別来店動機名リスト取得
		this.visitCountNewDiseaseNameItems = this.hmma021M6Logic.getVisitCountNewDiseaseNameList(this.getHansokuUserDto().getCompanyCd(), officeCd, inputVo.openDateStart );
		//自賠責新規 月別来店動機名リスト
		this.visitCountCaliOnewDiseaseNameItems = this.hmma021M6Logic.getVisitCountCaliOnewDiseaseNameList(this.getHansokuUserDto().getCompanyCd(), officeCd, inputVo.openDateStart );
		//担当名 院内回数券ＭＡＸ購入率 リスト
		this.visitorCountNewDiseaseCourseTicketsMaxNameItems = this.hmma021M6Logic.getSalesStaffNameList(this.getHansokuUserDto().getCompanyCd(), officeCd);
		//担当名 新規２回目リピート率（院）リスト
		this.salesStaffDailySummarySecondNewRepeatRateNameItems = this.hmma021M6Logic.getSalesStaffNameList(this.getHansokuUserDto().getCompanyCd(), officeCd);
		//担当名 男性比率 リスト
		this.salesStaffDailySummarySecondMaleNameItems = this.hmma021M6Logic.getSalesStaffNameList(this.getHansokuUserDto().getCompanyCd(), officeCd);
		//担当名 女性比率 リスト
		this.salesStaffDailySummarySecondFemaleNameItems = this.hmma021M6Logic.getSalesStaffNameList(this.getHansokuUserDto().getCompanyCd(), officeCd);
		//担当名 再患２回目リピート率（院）リスト
		this.salesStaffDailySummarySecondRepeatAgainRateNameItems = this.hmma021M6Logic.getSalesStaffNameList(this.getHansokuUserDto().getCompanyCd(), officeCd);
		//業務商品名 リスト
		this.salesGoodsWorkDailySummaryDtoListNameItems = this.hmma021M6Logic.getGoodsWorkNameList(this.getHansokuUserDto().getCompanyCd(), officeCd, oDate, eDate);
		//治療時間 担当名リスト
		this.salesStaffDailySummarySecondNameItems = this.hmma021M6Logic.getSalesStaffNameList(this.getHansokuUserDto().getCompanyCd(), officeCd);

		// ----- 合計値算出 -----
		//累積稼働日数
		this.operatingDayAccumulationTotal = BigDecimal.ZERO;

		//自賠責を除いた1人あたりの総単価
		this.visitorCountCali = 0L;
		this.salesAmountCali = 0L;
		this.cailOtherAllFecundityTotal = BigDecimal.ZERO;

		//回数券購入単価
		this.salesAmountCaliOtherNewDiseaseCourseTickets = 0L;
		this.visitorCountCaliOtherNewDiseaseCourseTickets = 0L;
		this.unitPriceCaliOtherNewDiseaseCourseTicketsTotal = BigDecimal.ZERO;

		// ----- 売上目標 -----
		//売上目標 当日
		this.tenpoObjectsProceedsTotal = 0L;

		//売上目標 延べ売上
		this.tenpoObjectsProceedsAccumulationTotal = 0L;

		// ----- 売上実績 -----
		//売上実績 当日売上
		this.tenpoTotalSalesTotal = 0L;

		//売上実績 延べ売上
		this.tenpoTotalSalesAccumulationTotal = 0L;

		// ----- 達成率 -----
		//達成率
		this.achievementRateTotal = BigDecimal.ZERO;

		//差
		this.achievementRateDifferenceTotal = 0L;

		// ----- 回数券 -----
		//当日(新規)
		this.salesAmountNewDiseaseCourseTicketsCashTotal = 0L;

		//延べ売上
		this.salesAmountNewDiseaseCourseTicketsCashAccumulationTotal = 0L;

		//当日(従来)
		this.salesAmountRepeatedCourseTicketsCashTotal = 0L;

		//当日(従来)
		this.salesAmountCourseTicketsCashTotal = 0L;

		//延べ売上
		this.salesAmountRepeatedCourseTicketsCashAccumulationTotal = 0L;

		//総延べ売上
		this.courseTicketsCashAccumulationTotal = 0L;

		// ----- 回数券(クレジット) -----
		//当日(新規)
		this.salesAmountNewDiseaseCourseTicketsCreditTotal = 0L;

		//延べ売上
		this.salesAmountNewDiseaseCourseTicketsCreditAccumulationTotal = 0L;

		//当日(従来)
		this.salesAmountRepeatedCourseTicketsCreditTotal = 0L;

		//延べ売上
		this.salesAmountRepeatedCourseTicketsCreditAccumulationTotal = 0L;

		//総延べ売上
		this.courseTicketsCreditAccumulationTotal = 0L;

		// ----- 回数券目標 -----
		//一日目標
		this.objectsProceedsCourseTicketsTotal = 0L;

		//一日達成率
		this.achievementRateCourseTicketsTotal = BigDecimal.ZERO;

		//延べ目標
		this.objectsProceedsCourseTicketsAccumulationTotal = 0L;

		//延べ実績
		this.courseTicketsAccumulationTotal = 0L;

		//延べ達成率
		this.achievementRateCourseTicketsAccumulationTotal = BigDecimal.ZERO;

		//差
		this.achievementRateCourseTicketsDifferenceTotal = 0L;

		// ----- 窓口 -----
		//当日
		this.salesAmountInsuranceTotal = 0L;

		//延べ売上
		this.salesAmountInsuranceAccumulationTotal = 0L;

		// ----- 実費合計（現金） -----
		//当日
		this.totalActualExpensesCashTotal = 0L;

		//延べ売上
		this.totalActualExpensesCashAccumulationTotal = 0L;

		// ----- 初検料（現金） -----
		//当日
		this.salesAmountCashTotal = 0L;

		//延べ売上
		this.salesAmountCashAccumulationTotal = 0L;

		// ----- マッサージ（現金） -----
		//当日
		this.massageCashTotal = 0L;

		//延べ売上
		this.massageCashAccumulationTotal = 0L;

		// ----- MPF（現金） -----
		//当日
		this.mpfCashTotal = 0L;

		//延べ売上
		this.mpfCashAccumulationTotal = 0L;

		// ----- 鍼灸（現金） -----
		//当日
		this.acupunctureMoxibustionCashTotal = 0L;

		//延べ売上
		this.acupunctureMoxibustionCashAccumulationTotal = 0L;

		// ----- 円皮鍼 -----
		//当日
		this.circularSkinAcupunctureTotal = 0L;

		//延べ売上
		this.circularSkinAcupunctureAccumulationTotal = 0L;

		// ----- 産後矯正（現金） -----
		//当日
		this.postpartumCorrectionCashTotal = 0L;

		//延べ売上
		this.postpartumCorrectionCashAccumulationTotal = 0L;

		// ----- マタニティー -----
		//当日
		this.maternitySalesTotal = 0L;

		//延べ売上
		this.maternitySalesAccumulationTotal = 0L;

		// ----- オスグット（現金） -----
		//当日
		this.osgutSalesCashTotal = 0L;

		//延べ売上
		this.osgutSalesCashAccumulationTotal = 0L;

		// ----- 楽トレ -----
		//当日
		this.rakuTrainSalesTotal = 0L;

		//延べ売上
		this.rakuTrainSalesAccumulationTotal = 0L;

		// ----- 物販 -----
		//当日
		this.storeSalesTotal = 0L;

		//延べ売上
		this.storeSalesAccumulationTotal = 0L;

		// ----- アティーボハイソックス -----
		//当日
		this.atiboHighSocksSalesTotal = 0L;

		//延べ売上
		this.atiboHighSocksSalesAccumulationTotal = 0L;

		//クレジット
		this.atiboHighSocksCreditTotal = 0L;

		// ----- ドレナージュスパッツ -----
		//当日
		this.drainageSpatsSalesTotal = 0L;

		//延べ売上
		this.drainageSpatsSalesAccumulationTotal = 0L;

		// ----- パンプ -----
		//当日
		this.pumpSalesTotal = 0L;

		//延べ売上
		this.pumpSalesAccumulationTotal = 0L;

		// ----- その他（3つの商品以外） -----
		//当日
		this.otherNotThreeSalesTotal = 0L;

		//延べ売上
		this.otherNotThreeSalesAccumulationTotal = 0L;

		// ----- グラント以外 -----
		//当日
		this.otherGrantSalesTotal = 0L;

		//延べ売上
		this.otherGrantSalesAccumulationTotal = 0L;

		// ----- 枕 -----
		//当日
		this.pillowSalesTotal = 0L;

		//延べ売上
		this.pillowSalesAccumulationTotal = 0L;

		// ----- 患者内訳数 -----
		//レセ数（保険・実費）
		this.visitorCountCaliOtherNewDiseaseTotal = 0L;

		//レセ数（自賠責）
		this.totalVisitorCountCaliNewDisease = 0L;

		//計
		this.totalVisitorCountCaliTotal = 0L;

		// ----- 総患者数 -----
		// ----- 総患者 -----
		//当日
		this.visitorCountUniqueAllTotal = 0L;

		//合計
		this.visitorCountUniqueTotal_Total = 0L;

		//平均
		this.visitorCountUniqueAverageTotal = BigDecimal.ZERO;

		// ----- 新患内訳 -----
		//AM
		this.visitorCountNewDiseaseAmTotal = 0L;

		//PM
		this.visitorCountNewDiseasePmTotal = 0L;

		// ----- 新患 -----
		//当日
		this.visitorCountNewDiseaseAllTotal = 0L;

		//合計
		this.totalisitorCountNewDiseaseTotal_Total = 0L;

		// ----- 再患 -----
		//当日
		this.visitorCountRepeatedAgainAllTotal = 0L;

		//合計
		this.visitorCountRepeatedAgainTotal_Total = 0L;

		// ----- 回数券購入者 -----
		//当日
		this.visitorCountNewDiseaseCourseTicketsTotal = 0L;

		//延べ
		this.visitorCountNewDiseaseCourseTicketsAccumulationTotal = 0L;

		// ----- 保険来院経路 -----
		// ----- 来院経路 -----
		this.visitCountNewDiseaseTotalItems = new ArrayList<RaitenDoukiDailySummaryDto>();

		//合計
		this.visitCountNewDiseaseTotal_Total = 0L;

		// ----- 交通事故・労災患者数 -----
		// ----- 来院数 -----
		//当日
		this.visitorCountCaliWorkersAccidentAllTotal = 0L;

		//合計
		this.visitorCountCaliWorkersAccidentTotal_Total = 0L;

		//平均
		this.visitorCountCaliWorkersAccidentAverageTotal = BigDecimal.ZERO;

		// ----- 新患 -----
		//当日
		this.visitorCountCaliWorkersAccidentNewDiseaseAllTotal = 0L;

		//合計
		this.visitorCountCaliWorkersAccidentNewDiseaseTotal_Total = 0L;

		// ----- 再患 -----
		//当日
		this.visitorCountCaliWorkersAccidentRepeatedAgainAllTotal = 0L;

		//合計
		this.visitorCountCaliWorkersAccidentRepeatedAgainTotal_Total = 0L;

		// ----- 自賠責来院経路 -----
		// ----- 来院経路 -----
		//自賠責来院経路 日別来店動機合計リスト
		this.visitCountCaliOnewDiseaseTotalItems = new ArrayList<RaitenDoukiDailySummaryDto>();

		//合計
		this.visitCountCaliOnewDiseaseTotal_Total = 0L;

		// ----- 院内回数券購入率 -----
		//院内回数券購入率
		this.visitorCountNewDisease = 0L;
		visitorCountNewDiseaseCourseTickets = 0L;
		this.visitorCountNewDiseaseCourseTicketsRateTotal = BigDecimal.ZERO;

		//院内回数券ＭＡＸ購入率
		this.visitorCountNewDiseaseCourseTicketsMax = 0L;
		this.visitorCountNewDiseaseCourseTicketsMaxRateTotal = BigDecimal.ZERO;

		//院内回数券ＭＡＸ購入率
		this.staffVisitorCountNewDisease = 0L;
		this.visitorCountNewDiseaseCourseTicketsMaxTotal = BigDecimal.ZERO;

		//担当別 院内回数券ＭＡＸ購入率合計リスト
		this.visitorCountNewDiseaseCourseTicketsMaxTotalItems = new ArrayList<SalesStaffDailySummarySecondDto>();

		//新規２回目リピート率（院）
		this.secondCountNewDisease = 0L;
		this.visitorCountNewDisease_staff = 0L;
		this.newSecondRepeatRate_HospitalTotal = BigDecimal.ZERO;

		//担当別 新規２回目リピート率（院）
		this.newSecondRepeatRate_TantouTotal = BigDecimal.ZERO;

		//担当別 新規２回目リピート率（院）合計リスト
		this.salesStaffDailySummarySecondNewRepeatRateTotalItems = new ArrayList<SalesStaffDailySummarySecondDto>();

		//男性比率(院)
		this.salesDailyVisitorCountUnique = 0L;
		this.visitorCountMale = 0L;
		this.dailyVisitorCountMaleTotal = BigDecimal.ZERO;

		//女性比率(院)
		this.visitorCountFemale = 0L;
		this.dailyVisitorCountFemaleTotal = BigDecimal.ZERO;

		//担当別 来店客数[男性]
		this.staffVisitorCountUnique = 0L;
		this.visitorCountMaleRateTotal = BigDecimal.ZERO;

		//担当別 来店客数[女性]
		this.visitorCountFemaleRateTotal = BigDecimal.ZERO;

		//担当別 男性比率合計リスト
		this.salesStaffDailySummarySecondMaleTotalItems = new ArrayList<SalesStaffDailySummarySecondDto>();

		//担当別 女性比率合計リスト
		this.salesStaffDailySummarySecondFemaleTotalItems = new ArrayList<SalesStaffDailySummarySecondDto>();

		//再患２回目リピート率（院）
		this.secondCountRepeatedAgain = 0L;
		this.visitorCountRepeatedAgain_staff = 0L;
		this.secondCountRepeatedAgainRate_HospitalTotal = BigDecimal.ZERO;

		//担当別 再患２回目リピート率（院）
		this.secondRepeatRate_TantouTotal = BigDecimal.ZERO;

		//担当別 再患２回目リピート率（院）合計リスト
		this.salesStaffDailySummarySecondRepeatAgainRateTotalItems = new ArrayList<SalesStaffDailySummarySecondDto>();

		//業務商品 日別業務商品集計合計リスト
		this.salesGoodsWorkDailySummaryDtoListTotalItems = new ArrayList<SalesGoodsWorkDailySummaryDto>();

		//治療時間 担当別治療時間合計リスト
		this.salesStaffDailySummarySecondTotalItems = new ArrayList<SalesStaffDailySummarySecondDto>();

		//保険来院経路 日別来店動機合計リストMAP
		Map<String, Long> vTotal = new LinkedHashMap<String, Long>();
		//自賠責来院経路 日別来店動機合計リストMAP
		Map<String, Long> vOnewTotal = new LinkedHashMap<String, Long>();
		//担当別 院内回数券ＭＡＸ購入率合計リストMAP
		Map<String, Long> maxTotal = new LinkedHashMap<String, Long>();
		//担当別 新規２回目リピート率（院）合計リストMAP
		Map<String, BigDecimal> newRepeatedTotal = new LinkedHashMap<String, BigDecimal>();
		//担当別 男性比率合計リストMAP
		Map<String, BigDecimal> maleTotal = new LinkedHashMap<String, BigDecimal>();
		//担当別 女性比率合計リストMAP
		Map<String, BigDecimal> femaleTotal = new LinkedHashMap<String, BigDecimal>();
		//担当別 再患２回目リピート率（院）合計リストMAP
		Map<String, BigDecimal> repeatedAgainTotal = new LinkedHashMap<String, BigDecimal>();
		//業務商品 日別業務商品集計合計リストMAP
		Map<String, Integer> goodsWorkTotal = new LinkedHashMap<String, Integer>();
		//業務商品 日別業務商品集計合計リストMAP
		Map<String, Integer> headCntTotal = new LinkedHashMap<String, Integer>();
		//治療時間 担当別治療時間合計リストMAP
		Map<String, Long> treatmentTimeTotal = new LinkedHashMap<String, Long>();

		for(SalesDataSummaryDto sDto : this.salesDataSummaryItems){
//			//累積稼働日数
//			this.operatingDayAccumulationTotal = this.operatingDayAccumulationTotal.add(sDto.getOperatingDayAccumulation());
			//自賠責を除いた1人あたりの総単価
			this.salesAmountCali += sDto.getSalesAmountCali();
			this.visitorCountCali += sDto.getVisitorCountCali();
			//回数券購入単価
			this.salesAmountCaliOtherNewDiseaseCourseTickets += sDto.getSalesAmountCaliOtherNewDiseaseCourseTickets();
			this.visitorCountCaliOtherNewDiseaseCourseTickets += sDto.getVisitorCountCaliOtherNewDiseaseCourseTickets();
			// ----- 売上目標 -----
			//売上目標 当日
			this.tenpoObjectsProceedsTotal += sDto.getTenpoObjectsProceeds();
			//売上目標 延べ売上
			this.tenpoObjectsProceedsAccumulationTotal = sDto.getTenpoObjectsProceedsAccumulation();
			// ----- 売上実績 -----
			//売上実績 当日売上
			this.tenpoTotalSalesTotal += sDto.getTenpoTotalSales();
			//売上実績 延べ売上
			this.tenpoTotalSalesAccumulationTotal = sDto.getTenpoTotalSalesAccumulation();
			// ----- 達成率 -----
			//達成率
//			this.achievementRateTotal = this.achievementRateTotal.add(sDto.getAchievementRate());
			//差
			this.achievementRateDifferenceTotal += sDto.getAchievementRateDifference();
			// ----- 回数券 -----
			//当日(新規)
			this.salesAmountNewDiseaseCourseTicketsCashTotal += sDto.getSalesAmountNewDiseaseCourseTicketsCash();
			//延べ売上
			this.salesAmountNewDiseaseCourseTicketsCashAccumulationTotal = sDto.getSalesAmountNewDiseaseCourseTicketsCashAccumulation();
			//当日(従来)
			this.salesAmountCourseTicketsCashTotal += sDto.getSalesAmountCourseTicketsCash();
			//延べ売上
			this.salesAmountRepeatedCourseTicketsCashAccumulationTotal = sDto.getSalesAmountRepeatedCourseTicketsCashAccumulation();
			//総延べ売上
			this.courseTicketsCashAccumulationTotal = sDto.getCourseTicketsCashAccumulation();
			// ----- 回数券(クレジット) -----
			//当日(新規)
			this.salesAmountNewDiseaseCourseTicketsCreditTotal += sDto.getSalesAmountNewDiseaseCourseTicketsCredit();
			//延べ売上
			this.salesAmountNewDiseaseCourseTicketsCreditAccumulationTotal = sDto.getSalesAmountNewDiseaseCourseTicketsCreditAccumulation();
			//当日(従来)
			this.salesAmountRepeatedCourseTicketsCreditTotal += sDto.getSalesAmountRepeatedCourseTicketsCredit();
			//延べ売上
			this.salesAmountRepeatedCourseTicketsCreditAccumulationTotal = sDto.getSalesAmountRepeatedCourseTicketsCreditAccumulation();
			//総延べ売上
			this.courseTicketsCreditAccumulationTotal = sDto.getCourseTicketsCreditAccumulation();
			// ----- 回数券目標 -----
			//一日目標
			this.objectsProceedsCourseTicketsTotal += sDto.getObjectsProceedsCourseTickets();
//			//一日達成率
//			this.achievementRateCourseTicketsTotal = this.achievementRateCourseTicketsTotal.add(sDto.getAchievementRateCourseTickets());
			//延べ目標
			this.objectsProceedsCourseTicketsAccumulationTotal = sDto.getObjectsProceedsCourseTicketsAccumulation();
			//延べ実績
			this.courseTicketsAccumulationTotal = sDto.getCourseTicketsAccumulation();
//			//延べ達成率
//			this.achievementRateCourseTicketsAccumulationTotal = this.achievementRateCourseTicketsAccumulationTotal.add(sDto.getAchievementRateCourseTicketsAccumulation());
			//差
			this.achievementRateCourseTicketsDifferenceTotal += sDto.getAchievementRateCourseTicketsDifference();
			// ----- 窓口 -----
			//窓口　当日
			this.salesAmountInsuranceTotal += sDto.getSalesAmountInsurance();
			//窓口 延べ売上
			this.salesAmountInsuranceAccumulationTotal = sDto.getSalesAmountInsuranceAccumulation();
			// ----- 実費合計 -----
			//実費合計　当日
			this.totalActualExpensesCashTotal += sDto.getTotalActualExpensesCash();
			//実費合計　延べ売上
			this.totalActualExpensesCashAccumulationTotal = sDto.getTotalActualExpensesCashAccumulation();
			// ----- 初検料（現金） -----
			//当日
			this.salesAmountCashTotal += sDto.getSalesAmountCash();
			//延べ売上
			this.salesAmountCashAccumulationTotal = sDto.getSalesAmountCashAccumulation();
			// ----- マッサージ（現金） -----
			//当日
			this.massageCashTotal += sDto.getMassageCash();
			//延べ売上
			this.massageCashAccumulationTotal = sDto.getMassageCashAccumulation();
			// ----- MPF（現金） -----
			//当日
			this.mpfCashTotal += sDto.getMpfCash();
			//延べ売上
			this.mpfCashAccumulationTotal = sDto.getMpfCashAccumulation();
			// ----- 鍼灸（現金） -----
			//当日
			this.acupunctureMoxibustionCashTotal += sDto.getAcupunctureMoxibustionCash();
			//延べ売上
			this.acupunctureMoxibustionCashAccumulationTotal = sDto.getAcupunctureMoxibustionCashAccumulation();
			// ----- 円皮鍼 -----
			//当日
			this.circularSkinAcupunctureTotal += sDto.getCircularSkinAcupuncture();
			//延べ売上
			this.circularSkinAcupunctureAccumulationTotal = sDto.getCircularSkinAcupunctureAccumulation();
			// ----- 産後矯正（現金） -----
			//当日
			this.postpartumCorrectionCashTotal += sDto.getPostpartumCorrectionCash();
			//延べ売上
			this.postpartumCorrectionCashAccumulationTotal = sDto.getPostpartumCorrectionCashAccumulation();
			// ----- マタニティー -----
			//当日
			this.maternitySalesTotal += sDto.getMaternitySales();
			//延べ売上
			this.maternitySalesAccumulationTotal = sDto.getMaternitySalesAccumulation();
			// ----- オスグット（現金） -----
			//当日
			this.osgutSalesCashTotal += sDto.getOsgutSalesCash();
			//延べ売上
			this.osgutSalesCashAccumulationTotal = sDto.getOsgutSalesCashAccumulation();
			// ----- 楽トレ -----
			//当日
			this.rakuTrainSalesTotal += sDto.getRakuTrainSales();
			//延べ売上
			this.rakuTrainSalesAccumulationTotal = sDto.getRakuTrainSalesAccumulation();
			// ----- 物販 -----
			//当日
			this.storeSalesTotal += sDto.getStoreSales();
			//延べ売上
			this.storeSalesAccumulationTotal = sDto.getStoreSalesAccumulation();
			// ----- アティーボハイソックス -----
			//当日
			this.atiboHighSocksSalesTotal += sDto.getAtiboHighSocksSales();
			//延べ売上
			this.atiboHighSocksSalesAccumulationTotal = sDto.getAtiboHighSocksSalesAccumulation();
			//クレジット
			this.atiboHighSocksCreditTotal += sDto.getAtiboHighSocksCredit();
			// ----- ドレナージュスパッツ -----
			//当日
			this.drainageSpatsSalesTotal += sDto.getDrainageSpatsSales();
			//延べ売上
			this.drainageSpatsSalesAccumulationTotal = sDto.getDrainageSpatsSalesAccumulation();
			// ----- パンプ -----
			//当日
			this.pumpSalesTotal += sDto.getPumpSales();
			//延べ売上
			this.pumpSalesAccumulationTotal = sDto.getPumpSalesAccumulation();
			// ----- その他（3つの商品以外） -----
			//当日
			this.otherNotThreeSalesTotal += sDto.getOtherNotThreeSales();
			//延べ売上
			this.otherNotThreeSalesAccumulationTotal = sDto.getOtherNotThreeSalesAccumulation();
			// ----- グラント以外 -----
			//当日
			this.otherGrantSalesTotal += sDto.getOtherGrantSales();
			//延べ売上
			this.otherGrantSalesAccumulationTotal = sDto.getOtherGrantSalesAccumulation();
			// ----- 枕 -----
			//当日
			this.pillowSalesTotal += sDto.getPillowSales();
			//延べ売上
			this.pillowSalesAccumulationTotal = sDto.getPillowSalesAccumulation();
			// ----- 患者内訳数 -----
			//レセ数（保険・実費）
			this.visitorCountCaliOtherNewDiseaseTotal += sDto.getVisitorCountCaliOtherNewDisease();
			//レセ数（自賠責）
			this.totalVisitorCountCaliNewDisease += sDto.getVisitorCountCaliNewDisease();
			//計
			this.totalVisitorCountCaliTotal += sDto.getVisitorCountCaliTotal();
			// ----- 総患者数 -----
			// ----- 総患者 -----
			//当日
			this.visitorCountUniqueAllTotal += sDto.getSalesDailyVisitorCountUnique();
			//合計
			this.visitorCountUniqueTotal_Total = sDto.getVisitorCountUniqueTotal();
			//平均
			this.visitorCountUniqueAverageTotal = this.visitorCountUniqueAverageTotal.add(sDto.getVisitorCountUniqueAverage());
			// ----- 新患内訳 -----
			//AM
			this.visitorCountNewDiseaseAmTotal += sDto.getVisitorCountNewDiseaseAm();
			//PM
			this.visitorCountNewDiseasePmTotal += sDto.getVisitorCountNewDiseasePm();
			// ----- 新患 -----
			//当日
			this.visitorCountNewDiseaseAllTotal += sDto.getVisitorCountNewDisease();
			//合計
			this.totalisitorCountNewDiseaseTotal_Total = sDto.getVisitorCountNewDiseaseTotal();
			// ----- 再患 -----
			//当日
			this.visitorCountRepeatedAgainAllTotal += sDto.getVisitorCountRepeatedAgain();
			//合計
			this.visitorCountRepeatedAgainTotal_Total = sDto.getVisitorCountRepeatedAgainTotal();
			// ----- 回数券購入者 -----
			//当日
			this.visitorCountNewDiseaseCourseTicketsTotal += sDto.getVisitorCountNewDiseaseCourseTickets();
			//延べ
			this.visitorCountNewDiseaseCourseTicketsAccumulationTotal = sDto.getVisitorCountNewDiseaseCourseTicketsAccumulation();

			//保険来院経路 日別来店動機リスト合計値算出
			if(sDto.getVisitCountNewDiseaseItems().size() != 0) {
				for(RaitenDoukiDailySummaryDto visitCountNewDiseaseDto : sDto.getVisitCountNewDiseaseItems()){

					Long visitCount = vTotal.get(visitCountNewDiseaseDto.getItemCd());
					if(visitCount == null) visitCount = 0L;
					vTotal.put(visitCountNewDiseaseDto.getItemCd(), visitCountNewDiseaseDto.getVisitCountCaliOther() + visitCount);

				}
			}

			//合計
			this.visitCountNewDiseaseTotal_Total += sDto.getVisitCountNewDiseaseTotal();
			// ----- 交通事故・労災患者数 -----
			// ----- 来院数 -----
			//当日
			this.visitorCountCaliWorkersAccidentAllTotal += sDto.getVisitorCountCaliWorkersAccident();
			//合計
			this.visitorCountCaliWorkersAccidentTotal_Total = sDto.getVisitorCountCaliWorkersAccidentTotal();
//			//平均
//			this.visitorCountCaliWorkersAccidentAverageTotal = this.visitorCountCaliWorkersAccidentAverageTotal.add(sDto.getVisitorCountCaliWorkersAccidentAverage());
			// ----- 新患 -----
			//当日
			this.visitorCountCaliWorkersAccidentNewDiseaseAllTotal += sDto.getVisitorCountCaliWorkersAccidentNewDisease();
			//合計
			this.visitorCountCaliWorkersAccidentNewDiseaseTotal_Total = sDto.getVisitorCountCaliWorkersAccidentNewDiseaseTotal();
			// ----- 再患 -----
			//当日
			this.visitorCountCaliWorkersAccidentRepeatedAgainAllTotal += sDto.getVisitorCountCaliWorkersAccidentRepeatedAgain();
			//合計
			this.visitorCountCaliWorkersAccidentRepeatedAgainTotal_Total = sDto.getVisitorCountCaliWorkersAccidentRepeatedAgainTotal();

			//自賠責来院経路 日別来店動機リスト合計値算出
			if(sDto.getVisitCountCaliOnewDiseaseItems().size() != 0) {
				for(RaitenDoukiDailySummaryDto visitCountCaliOnewDiseaseDto : sDto.getVisitCountCaliOnewDiseaseItems()){

					Long visitCountCaliOnew = vOnewTotal.get(visitCountCaliOnewDiseaseDto.getItemCd());
					if(visitCountCaliOnew == null) visitCountCaliOnew = 0L;
					vOnewTotal.put(visitCountCaliOnewDiseaseDto.getItemCd(), visitCountCaliOnewDiseaseDto.getVisitCountCali() + visitCountCaliOnew);
				}
			}

			//合計
			this.visitCountCaliOnewDiseaseTotal_Total += sDto.getVisitCountCaliOnewDiseaseTotal();

			// ----- 院内回数券購入率 -----
			//院内回数券購入率
			this.visitorCountNewDisease += sDto.getVisitorCountNewDisease();
			this.visitorCountNewDiseaseCourseTickets += sDto.getVisitorCountNewDiseaseCourseTickets();

			//院内回数券ＭＡＸ購入率
			this.visitorCountNewDiseaseCourseTicketsMax += sDto.getVisitorCountNewDiseaseCourseTicketsMax();

			//担当別 院内回数券ＭＡＸ購入率リスト合計値算出
			this.staffVisitorCountNewDisease += sDto.getStaffVisitorCountNewDisease();
			if(sDto.getVisitorCountNewDiseaseCourseTicketsMaxItems().size() != 0) {
				for(SalesStaffDailySummarySecondDto visitorCountNewDiseaseCourseTicketsMaxDto : sDto.getVisitorCountNewDiseaseCourseTicketsMaxItems()){

					Long visitCountCourseTicketsMax = maxTotal.get(visitorCountNewDiseaseCourseTicketsMaxDto.getHaUserId());
					if(visitCountCourseTicketsMax == null) visitCountCourseTicketsMax = 0L;
					maxTotal.put(visitorCountNewDiseaseCourseTicketsMaxDto.getHaUserId(),
							visitorCountNewDiseaseCourseTicketsMaxDto.getVisitorCountNewDiseaseCourseTicketsMax() + visitCountCourseTicketsMax);
				}
			}

			//新規２回目リピート率（院）
			//---計算用-----
			this.secondCountNewDisease += sDto.getSecondCountNewDisease();
			this.visitorCountNewDisease_staff += sDto.getVisitorCountNewDisease();

			//再患２回目リピート率（院）
			this.secondCountRepeatedAgain += sDto.getSecondCountRepeatedAgain();
			this.visitorCountRepeatedAgain_staff += sDto.getVisitorCountRepeatedAgain();

			//担当別 リピート率（院）合計値算出
			if(sDto.getSalesStaffDailySummarySecondRepeatRateItems().size() != 0) {
				for(SalesStaffDailySummarySecondDto repeatCount : sDto.getSalesStaffDailySummarySecondRepeatRateItems()){

					// 新規２回目
//					BigDecimal visitCountNewRepeatRate = newRepeatedTotal.get(repeatCount.getHaUserId());
//					if(visitCountNewRepeatRate == null) visitCountNewRepeatRate = BigDecimal.ZERO;
//					newRepeatedTotal.put(repeatCount.getHaUserId(), repeatCount.getNewSecondRepeatRate_staff().add(visitCountNewRepeatRate));
					newRepeatedTotal.put(repeatCount.getHaUserId(), repeatCount.getNewSecondRepeatRate_Tantou());

					// 再患２回目
//					BigDecimal visitCountSecondRepeatAgain = repeatedAgainTotal.get(repeatCount.getHaUserId());
//					if(visitCountSecondRepeatAgain == null) visitCountSecondRepeatAgain = BigDecimal.ZERO;
//					repeatedAgainTotal.put(repeatCount.getHaUserId(), repeatCount.getSecondRepeatRate_staff().add(visitCountSecondRepeatAgain));
					repeatedAgainTotal.put(repeatCount.getHaUserId(), repeatCount.getSecondRepeatRate_Tantou());
				}
			}

			//男性比率(院)
			this.salesDailyVisitorCountUnique += sDto.getSalesDailyVisitorCountUnique();
			this.visitorCountMale += sDto.getDailyVisitorCountMale().longValue();
//			this.dailyVisitorCountMaleTotal = this.dailyVisitorCountMaleTotal.add(sDto.getDailyVisitorCountMale());
			//女性比率(院)
			this.visitorCountFemale += sDto.getDailyVisitorCountFemale().longValue();
//			this.dailyVisitorCountFemaleTotal = this.dailyVisitorCountFemaleTotal.add(sDto.getDailyVisitorCountFemale());

			//担当別 男性比率合計値算出
			this.staffVisitorCountUnique += sDto.getSalesDailyVisitorCountUnique();
			if(sDto.getSalesStaffDailySummarySecondMaleItems().size() != 0) {
				for(SalesStaffDailySummarySecondDto salesStaffDailySummarySecondMaleDto : sDto.getSalesStaffDailySummarySecondMaleItems()){

					BigDecimal visitCountMale = maleTotal.get(salesStaffDailySummarySecondMaleDto.getHaUserId());
					if(visitCountMale == null) visitCountMale = BigDecimal.ZERO;
					maleTotal.put(salesStaffDailySummarySecondMaleDto.getHaUserId(), salesStaffDailySummarySecondMaleDto.getVisitorCountMale_staff().add(visitCountMale));

				}
			}

			//担当別 女性比率合計値算出
			if(sDto.getSalesStaffDailySummarySecondFemaleItems().size() != 0) {
				for(SalesStaffDailySummarySecondDto salesStaffDailySummarySecondFemaleDto : sDto.getSalesStaffDailySummarySecondFemaleItems()){

					BigDecimal visitCountFemale = femaleTotal.get(salesStaffDailySummarySecondFemaleDto.getHaUserId());
					if(visitCountFemale == null) visitCountFemale = BigDecimal.ZERO;
					femaleTotal.put(salesStaffDailySummarySecondFemaleDto.getHaUserId(), salesStaffDailySummarySecondFemaleDto.getVisitorCountFemale_staff().add(visitCountFemale));

				}
			}

			//担当別 業務商品 日別業務商品集計合計値算出
			if(sDto.getSalesGoodsWorkDailySummaryDtoListItems().size() != 0) {
				for(SalesGoodsWorkDailySummaryDto salesGoodsWorkDailySummaryDto : sDto.getSalesGoodsWorkDailySummaryDtoListItems()){

					Integer goodsOutCnt = goodsWorkTotal.get(salesGoodsWorkDailySummaryDto.getGoodsWorkId());
					if(goodsOutCnt == null) goodsOutCnt = 0;

					if(goodsOutCnt > 1){
						Integer headCnt = headCntTotal.get(salesGoodsWorkDailySummaryDto.getGoodsWorkId());
						if(headCnt == null) headCnt = 0;

						headCnt = salesGoodsWorkDailySummaryDto.getHeadCount() + headCnt;

						goodsWorkTotal.put(salesGoodsWorkDailySummaryDto.getGoodsWorkId(), goodsOutCnt + headCnt);
					} else {
					goodsOutCnt = salesGoodsWorkDailySummaryDto.getGoodsOutCnt() + goodsOutCnt;
						Integer headCnt = headCntTotal.get(salesGoodsWorkDailySummaryDto.getGoodsWorkId());
						if(headCnt == null) headCnt = 0;

						headCnt = salesGoodsWorkDailySummaryDto.getHeadCount() + headCnt;

						goodsWorkTotal.put(salesGoodsWorkDailySummaryDto.getGoodsWorkId(), goodsOutCnt + headCnt);
					}

				}
			}

			//担当別 治療時間 担当別治療時間合計値算出
			if(sDto.getSalesStaffDailySummarySecondItems().size() != 0) {
				for(SalesStaffDailySummarySecondDto SalesStaffDailySummarySecondDto : sDto.getSalesStaffDailySummarySecondItems()){

					Long treatmentTime = treatmentTimeTotal.get(SalesStaffDailySummarySecondDto.getHaUserId());
					if(treatmentTime == null) treatmentTime = 0L;
					treatmentTimeTotal.put(SalesStaffDailySummarySecondDto.getHaUserId(), SalesStaffDailySummarySecondDto.getTreatmentTime() + treatmentTime);

				}
			}
		}

		//------- 表示用 --------
		this.operatingDayAccumulationDisp = this.hmma021M6Logic.getOperatingDate(this.getHansokuUserDto().getCompanyCd(), officeCd, oDate, eDate);

		//------- 小数点計算用 --------
		//自賠責を除いた1人あたりの総単価
		this.cailOtherAllFecundityTotal = this.hmma021M6Logic.divide(this.tenpoTotalSalesTotal - this.salesAmountCali, this.salesDailyVisitorCountUnique - this.visitorCountCali);
//		if(this.tenpoTotalSalesTotal != 0 && this.salesAmountCali!= 0 &&
//				this.salesDailyVisitorCountUnique != 0 && this.visitorCountCali != 0) {
//			Long salesCali = this.tenpoTotalSalesTotal - this.salesAmountCali;
//			Long visitorCountCali = this.salesDailyVisitorCountUnique - this.visitorCountCali;
//			if(salesCali != 0L && visitorCountCali != 0L) {
//				double a = (double) salesCali / visitorCountCali;
//				BigDecimal b = new BigDecimal(a);
//				this.cailOtherAllFecundityTotal = b.setScale(1, BigDecimal.ROUND_HALF_UP);
//			} else {
//				this.cailOtherAllFecundityTotal = BigDecimal.ZERO;
//			}
//		} else {
//			this.cailOtherAllFecundityTotal = BigDecimal.ZERO;
//		}

		//回数券購入単価
		this.unitPriceCaliOtherNewDiseaseCourseTicketsTotal = this.hmma021M6Logic.divide(this.salesAmountCaliOtherNewDiseaseCourseTickets, this.visitorCountCaliOtherNewDiseaseCourseTickets);
//		if(this.salesAmountCaliOtherNewDiseaseCourseTickets != 0 &&
//				this.visitorCountCaliOtherNewDiseaseCourseTickets != 0) {
//
//			double a = ((double) this.salesAmountCaliOtherNewDiseaseCourseTickets /
//					this.visitorCountCaliOtherNewDiseaseCourseTickets);
//			BigDecimal b = new BigDecimal(a);
//			this.unitPriceCaliOtherNewDiseaseCourseTicketsTotal = b.setScale(1, BigDecimal.ROUND_HALF_UP);
//		} else {
//			this.unitPriceCaliOtherNewDiseaseCourseTicketsTotal = BigDecimal.ZERO;
//		}
		//達成率合計
		this.achievementRateTotal = this.hmma021M6Logic.rate(this.tenpoTotalSalesTotal, this.tenpoObjectsProceedsAccumulationTotal);
//		if(this.tenpoTotalSalesTotal !=0 && this.tenpoObjectsProceedsAccumulationTotal !=0) {
//			double a = ((double) this.tenpoTotalSalesTotal * 100 / this.tenpoObjectsProceedsAccumulationTotal);
//			BigDecimal b = new BigDecimal(a);
//			this.achievementRateTotal = b.setScale(1, BigDecimal.ROUND_HALF_UP);
//		} else {
//			this.achievementRateTotal = BigDecimal.ZERO;
//		}

		//回数券目標 一日達成率合計
		Long rateCourseTicketsTotal = 0L;
		rateCourseTicketsTotal = this.salesAmountNewDiseaseCourseTicketsCashTotal   + this.salesAmountRepeatedCourseTicketsCashTotal
							   + this.salesAmountNewDiseaseCourseTicketsCreditTotal + this.salesAmountRepeatedCourseTicketsCreditTotal;
		this.achievementRateCourseTicketsTotal = this.hmma021M6Logic.rate(rateCourseTicketsTotal, this.objectsProceedsCourseTicketsTotal);
//		if(rateCourseTicketsTotal != 0L && objectsProceedsCourseTicketsTotal != 0) {
//			double a = ((double) rateCourseTicketsTotal * 100 / objectsProceedsCourseTicketsTotal);
//			BigDecimal b = new BigDecimal(a);
//			this.achievementRateCourseTicketsTotal = b.setScale(1, BigDecimal.ROUND_HALF_UP);
//		} else {
//			this.achievementRateCourseTicketsTotal = BigDecimal.ZERO;
//		}
		//回数券目標 延べ達成率
		//延べ達成率
		this.achievementRateCourseTicketsAccumulationTotal = this.hmma021M6Logic.rate(this.courseTicketsAccumulationTotal, this.objectsProceedsCourseTicketsAccumulationTotal);
//		if(this.courseTicketsAccumulationTotal != 0L && this.objectsProceedsCourseTicketsAccumulationTotal != 0L) {
//			double a = ((double) this.courseTicketsAccumulationTotal * 100 / this.objectsProceedsCourseTicketsAccumulationTotal);
//			BigDecimal b = new BigDecimal(a);
//			this.achievementRateCourseTicketsAccumulationTotal = b.setScale(1, BigDecimal.ROUND_HALF_UP);
//		} else {
//			this.achievementRateCourseTicketsAccumulationTotal = BigDecimal.ZERO;
//		}
		//総患者-平均
		this.visitorCountUniqueAverageTotal = this.hmma021M6Logic.divide(this.visitorCountUniqueTotal_Total, this.operatingDayAccumulationDisp);

		//交通事故・労災患者数 -----
		//来院数-平均
		this.visitorCountCaliWorkersAccidentAverageTotal = this.hmma021M6Logic.divide(this.visitorCountCaliWorkersAccidentTotal_Total, this.operatingDayAccumulationDisp);

		//院内回数券購入率 合計
		this.visitorCountNewDiseaseCourseTicketsRateTotal = this.hmma021M6Logic.rate(this.visitorCountNewDiseaseCourseTickets, this.visitorCountNewDisease);
//		if(this.visitorCountNewDisease != 0L && this.visitorCountNewDiseaseCourseTickets != 0L) {
//			double a = ((double) this.visitorCountNewDiseaseCourseTickets * 100 / this.visitorCountNewDisease);
//			BigDecimal b = new BigDecimal(a);
//			this.visitorCountNewDiseaseCourseTicketsRateTotal = b.setScale(1, BigDecimal.ROUND_HALF_UP);
//		} else {
//			this.visitorCountNewDiseaseCourseTicketsRateTotal = BigDecimal.ZERO;
//		}

		//院内回数券ＭＡＸ購入率 合計
		this.visitorCountNewDiseaseCourseTicketsMaxRateTotal = this.hmma021M6Logic.rate(this.visitorCountNewDiseaseCourseTicketsMax, this.visitorCountNewDisease);
//		if(this.visitorCountNewDisease != 0L && this.visitorCountNewDiseaseCourseTicketsMax != 0L) {
//			double a = ((double) this.visitorCountNewDiseaseCourseTicketsMax * 100 / this.visitorCountNewDisease);
//			BigDecimal b = new BigDecimal(a);
//			this.visitorCountNewDiseaseCourseTicketsMaxRateTotal = b.setScale(1, BigDecimal.ROUND_HALF_UP);
//		} else {
//			this.visitorCountNewDiseaseCourseTicketsMaxRateTotal = BigDecimal.ZERO;
//		}

		//新規２回目リピート率（院）
		this.newSecondRepeatRate_HospitalTotal = this.hmma021M6Logic.rate(this.secondCountNewDisease, this.visitorCountNewDisease_staff);
//		if(this.secondCountNewDisease != 0L && this.visitorCountNewDisease_staff != 0L) {
//			double a = ((double) this.secondCountNewDisease *100 / this.visitorCountNewDisease_staff);
//			BigDecimal b = new BigDecimal(a);
//			this.newSecondRepeatRate_HospitalTotal = b.setScale(1, BigDecimal.ROUND_HALF_UP);
//		} else {
//			this.newSecondRepeatRate_HospitalTotal = BigDecimal.ZERO;
//		}
		//男性比率(院)
		this.dailyVisitorCountMaleTotal = this.hmma021M6Logic.rate(this.visitorCountMale, this.salesDailyVisitorCountUnique);
//		if(this.visitorCountMale != 0L && this.salesDailyVisitorCountUnique != 0L) {
//			double a = ((double) this.visitorCountMale  * 100 / this.salesDailyVisitorCountUnique);
//			BigDecimal b = new BigDecimal(a);
//			this.dailyVisitorCountMaleTotal = b.setScale(1, BigDecimal.ROUND_HALF_UP);
//		} else {
//			this.dailyVisitorCountMaleTotal = BigDecimal.ZERO;
//		}
		//女性比率(院)
		this.dailyVisitorCountFemaleTotal = this.hmma021M6Logic.rate(this.visitorCountFemale, this.salesDailyVisitorCountUnique);
//		if(this.visitorCountFemale != 0L && this.salesDailyVisitorCountUnique != 0L) {
//			double a = ((double) this.visitorCountFemale * 100 / this.salesDailyVisitorCountUnique);
//			BigDecimal b = new BigDecimal(a);
//			this.dailyVisitorCountFemaleTotal = b.setScale(1, BigDecimal.ROUND_HALF_UP);
//		} else {
//			this.dailyVisitorCountFemaleTotal = BigDecimal.ZERO;
//		}

		//再患２回目リピート率（院）
		this.secondCountRepeatedAgainRate_HospitalTotal = this.hmma021M6Logic.rate(this.secondCountRepeatedAgain, this.visitorCountRepeatedAgain_staff);
//		if(this.secondCountRepeatedAgain != 0L && this.visitorCountRepeatedAgain_staff != 0L) {
//			double a = ((double) this.secondCountRepeatedAgain *100 / this.visitorCountRepeatedAgain_staff);
//			BigDecimal b = new BigDecimal(a);
//			this.secondCountRepeatedAgainRate_HospitalTotal = b.setScale(1, BigDecimal.ROUND_HALF_UP);
//		} else {
//			this.secondCountRepeatedAgainRate_HospitalTotal = BigDecimal.ZERO;
//		}

		//Mapの値をリスト化
		List<Long> visitCountNewDiseaseTotalMapItems = new ArrayList<Long>(vTotal.values());

		for(Long vi : visitCountNewDiseaseTotalMapItems){
			RaitenDoukiDailySummaryDto vNewDiseaseDto = new RaitenDoukiDailySummaryDto();
			vNewDiseaseDto.setValues(vi);
			this.visitCountNewDiseaseTotalItems.add(vNewDiseaseDto);
		}

		//Mapの値をリスト化
		List<Long> visitCountOnewDiseaseTotalMapItems = new ArrayList<Long>(vOnewTotal.values());

		for(Long vi : visitCountOnewDiseaseTotalMapItems){
			RaitenDoukiDailySummaryDto vOnewDiseaseDto = new RaitenDoukiDailySummaryDto();
			vOnewDiseaseDto.setValues2(vi);
			this.visitCountCaliOnewDiseaseTotalItems.add(vOnewDiseaseDto);
		}

		//Mapの値をリスト化
		List<Long> visitorCountNewDiseaseCourseTicketsMaxMapItems = new ArrayList<Long>(maxTotal.values());

		for(Long vi : visitorCountNewDiseaseCourseTicketsMaxMapItems){
			SalesStaffDailySummarySecondDto visitorCountNewDiseaseCourseTicketsMaxDto = new SalesStaffDailySummarySecondDto();
//			if(this.staffVisitorCountNewDisease != 0L) {
//				Long v = vi.longValue();
//				double max = ((double) v * 100 / this.staffVisitorCountNewDisease);
//				BigDecimal b = new BigDecimal(max);
//				BigDecimal maxValues = b.setScale(1, BigDecimal.ROUND_HALF_UP);
//
//				visitorCountNewDiseaseCourseTicketsMaxDto.setMaxValues(maxValues);
//				this.visitorCountNewDiseaseCourseTicketsMaxTotalItems.add(visitorCountNewDiseaseCourseTicketsMaxDto);
//			} else {
//				BigDecimal maxValues = BigDecimal.ZERO;
//				visitorCountNewDiseaseCourseTicketsMaxDto.setMaxValues(maxValues);
//			}
			visitorCountNewDiseaseCourseTicketsMaxDto.setMaxValues(this.hmma021M6Logic.rate(vi, this.staffVisitorCountNewDisease));
			this.visitorCountNewDiseaseCourseTicketsMaxTotalItems.add(visitorCountNewDiseaseCourseTicketsMaxDto);
		}

		//Mapの値をリスト化
		List<BigDecimal> salesStaffDailySummarySecondNewRepeatRateItemsMapItems = new ArrayList<BigDecimal>(newRepeatedTotal.values());

		for(BigDecimal vi : salesStaffDailySummarySecondNewRepeatRateItemsMapItems){
			SalesStaffDailySummarySecondDto salesStaffDailySummarySecondNewRepeatRateDto = new SalesStaffDailySummarySecondDto();
//			if(this.visitorCountNewDisease_staff != 0L) {
//				Long v = vi.longValue();
//				double repeat = ((double) v * 100 / this.visitorCountNewDisease_staff);
//				BigDecimal b = new BigDecimal(repeat);
//				BigDecimal repeatValues = b.setScale(1, BigDecimal.ROUND_HALF_UP);
//
//				salesStaffDailySummarySecondNewRepeatRateDto.setRepeatValues(repeatValues);
//				this.salesStaffDailySummarySecondNewRepeatRateTotalItems.add(salesStaffDailySummarySecondNewRepeatRateDto);
//			} else {
//				BigDecimal repeatValues = BigDecimal.ZERO;
//				salesStaffDailySummarySecondNewRepeatRateDto.setRepeatValues(repeatValues);
//				this.salesStaffDailySummarySecondNewRepeatRateTotalItems.add(salesStaffDailySummarySecondNewRepeatRateDto);
//			}
//			salesStaffDailySummarySecondNewRepeatRateDto.setRepeatValues(this.hmma021M6Logic.rate(vi, this.visitorCountNewDisease_staff));
			salesStaffDailySummarySecondNewRepeatRateDto.setRepeatValues(vi);
			this.salesStaffDailySummarySecondNewRepeatRateTotalItems.add(salesStaffDailySummarySecondNewRepeatRateDto);
		}

		//Mapの値をリスト化
		List<BigDecimal> salesStaffDailySummarySecondMaleMapItems = new ArrayList<BigDecimal>(maleTotal.values());

		for(BigDecimal vi : salesStaffDailySummarySecondMaleMapItems){
			SalesStaffDailySummarySecondDto salesStaffDailySummarySecondMaleDto = new SalesStaffDailySummarySecondDto();
//			if(this.staffVisitorCountUnique != 0L) {
//				Long v = vi.longValue();
//				double male = ((double) v * 100 / this.staffVisitorCountUnique);
//				BigDecimal b = new BigDecimal(male);
//				BigDecimal maleValues = b.setScale(1, BigDecimal.ROUND_HALF_UP);
//
//				salesStaffDailySummarySecondMaleDto.setMaleValues(maleValues);
//				this.salesStaffDailySummarySecondMaleTotalItems.add(salesStaffDailySummarySecondMaleDto);
//			} else {
//				BigDecimal maleValues = BigDecimal.ZERO;
//				salesStaffDailySummarySecondMaleDto.setMaleValues(maleValues);
//				this.salesStaffDailySummarySecondMaleTotalItems.add(salesStaffDailySummarySecondMaleDto);
//			}
			salesStaffDailySummarySecondMaleDto.setMaleValues(this.hmma021M6Logic.rate(vi, this.staffVisitorCountUnique));
			this.salesStaffDailySummarySecondMaleTotalItems.add(salesStaffDailySummarySecondMaleDto);
		}

		//Mapの値をリスト化
		List<BigDecimal> salesStaffDailySummarySecondFemaleMapItems = new ArrayList<BigDecimal>(femaleTotal.values());

		for(BigDecimal vi : salesStaffDailySummarySecondFemaleMapItems){
			SalesStaffDailySummarySecondDto salesStaffDailySummarySecondFemaleDto = new SalesStaffDailySummarySecondDto();
//			if(this.staffVisitorCountUnique != 0L) {
//				Long v = vi.longValue();
//				double famale = ((double) v * 100 / this.staffVisitorCountUnique);
//				BigDecimal b = new BigDecimal(famale);
//				BigDecimal famaleValues = b.setScale(1, BigDecimal.ROUND_HALF_UP);
//
//				salesStaffDailySummarySecondFemaleDto.setFemaleValues(famaleValues);
//				this.salesStaffDailySummarySecondFemaleTotalItems.add(salesStaffDailySummarySecondFemaleDto);
//			} else {
//				BigDecimal femaleValues = BigDecimal.ZERO;
//				salesStaffDailySummarySecondFemaleDto.setFemaleValues(femaleValues);
//				this.salesStaffDailySummarySecondFemaleTotalItems.add(salesStaffDailySummarySecondFemaleDto);
//			}
			salesStaffDailySummarySecondFemaleDto.setFemaleValues(this.hmma021M6Logic.rate(vi, this.staffVisitorCountUnique));
			this.salesStaffDailySummarySecondFemaleTotalItems.add(salesStaffDailySummarySecondFemaleDto);
		}

		//Mapの値をリスト化
		List<BigDecimal> salesStaffDailySummarySecondRepeatAgainRateMapItems = new ArrayList<BigDecimal>(repeatedAgainTotal.values());

		for(BigDecimal vi : salesStaffDailySummarySecondRepeatAgainRateMapItems){
			SalesStaffDailySummarySecondDto salesStaffDailySummarySecondRepeatAgainRateDto = new SalesStaffDailySummarySecondDto();
//			if(this.visitorCountRepeatedAgain_staff != 0L) {
//				Long v = vi.longValue();
//				double repeatAgain = ((double) v * 100 / this.visitorCountRepeatedAgain_staff);
//				BigDecimal b = new BigDecimal(repeatAgain);
//				BigDecimal repeatAgainValues = b.setScale(1, BigDecimal.ROUND_HALF_UP);
//
//				salesStaffDailySummarySecondRepeatAgainRateDto.setRepeatAgainValues(repeatAgainValues);
//				this.salesStaffDailySummarySecondRepeatAgainRateTotalItems.add(salesStaffDailySummarySecondRepeatAgainRateDto);
//			} else {
//				BigDecimal repeatAgainValues = BigDecimal.ZERO;
//				salesStaffDailySummarySecondRepeatAgainRateDto.setRepeatAgainValues(repeatAgainValues);
//				this.salesStaffDailySummarySecondRepeatAgainRateTotalItems.add(salesStaffDailySummarySecondRepeatAgainRateDto);
//			}
//			salesStaffDailySummarySecondRepeatAgainRateDto.setRepeatAgainValues(this.hmma021M6Logic.rate(vi, this.visitorCountRepeatedAgain_staff));
			salesStaffDailySummarySecondRepeatAgainRateDto.setRepeatAgainValues(vi);
			this.salesStaffDailySummarySecondRepeatAgainRateTotalItems.add(salesStaffDailySummarySecondRepeatAgainRateDto);
		}

		//Mapの値をリスト化
		List<Integer> salesGoodsWorkDailySummaryDtoListMapItems = new ArrayList<Integer>(goodsWorkTotal.values());

		for(Integer vi : salesGoodsWorkDailySummaryDtoListMapItems){
			SalesGoodsWorkDailySummaryDto salesGoodsWorkDailySummaryDto = new SalesGoodsWorkDailySummaryDto();
			salesGoodsWorkDailySummaryDto.setGoodsOutCntValues(vi);

			this.salesGoodsWorkDailySummaryDtoListTotalItems.add(salesGoodsWorkDailySummaryDto);
		}

		//Mapの値をリスト化
		List<Long> salesStaffDailySummarySecondMapItems = new ArrayList<Long>(treatmentTimeTotal.values());

		for(Long vi : salesStaffDailySummarySecondMapItems){
			SalesStaffDailySummarySecondDto salesStaffDailySummarySecondDto = new SalesStaffDailySummarySecondDto();
			salesStaffDailySummarySecondDto.setTreatmentTimeValues(vi);
			this.salesStaffDailySummarySecondTotalItems.add(salesStaffDailySummarySecondDto);
		}

	}

	/**
	 * CSVエクスポート
	 * @throws IOException
	 */
	public void doExport() throws IOException {
		this.exportsalesDataSummaryCSV(
				this.tmpFolder,
				this.salesDataSummaryItems,
				this.visitCountNewDiseaseTotalItems,
				this.visitCountCaliOnewDiseaseTotalItems,
				this.visitorCountNewDiseaseCourseTicketsMaxTotalItems,
				this.salesStaffDailySummarySecondNewRepeatRateTotalItems,
				this.salesStaffDailySummarySecondMaleTotalItems,
				this.salesStaffDailySummarySecondFemaleTotalItems,
				this.salesStaffDailySummarySecondRepeatAgainRateTotalItems,
				this.salesGoodsWorkDailySummaryDtoListTotalItems,
				this.salesStaffDailySummarySecondTotalItems,
				this);
	}

	/**
	 * 年別画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma021M6() {

		return Hmma021M6Page.class;
	}

	/**
	 * カレンダーの初期表示位置
	 * @return
	 */
	private void setCalendarDispIndex() {
		if(this.yearItems.size() <= 5){
			this.calendarDispIndex = 0;
			return;
		}
		for(int index = 0 ; index < this.yearItems.size() ; index++){
			if(Integer.valueOf(this.yearItems.get(index).getLabel()).equals(this.year)){
				Integer retIndex = index -2;
				if(retIndex < 0){
					this.calendarDispIndex = 0;
					return;
				}else if(retIndex > this.yearItems.size() - 5){
					this.calendarDispIndex = this.yearItems.size() - 5;
					return;
				}else{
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
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getSaleMonthrowStyleClass() {

		String ret = "";

		//休日
		if(this.holidayFlg)ret += HmConst.CLASS_TABLE_HOLIDAY;
		//最大値
		else if( !new Long( 0 ).equals( 1 ) && this.tenpoTotalSales.equals(1) )ret += HmConst.CLASS_TR_MAX;
		//偶数行
		else if( this.salesDataSummaryIndex% 2 == 0)ret += HmConst.CLASS_TABLE_ALT;
		//右揃え
		if(!this.holidayFlg)ret += HmConst.CLASS_CELL_RIGHT;
		return ret;
	}

	/**
	 * 休日のColspan数設定（組数分の調整）
	 * @return
	 */
	public Integer getholidayColumnColspan(){
		return 91 + this.visitCountNewDiseaseNameItems.size() + this.visitCountCaliOnewDiseaseNameItems.size() + this.visitorCountNewDiseaseCourseTicketsMaxNameItems.size() +
				this.salesStaffDailySummarySecondNewRepeatRateNameItems.size() + this.salesStaffDailySummarySecondMaleNameItems.size() +
				this.salesStaffDailySummarySecondFemaleNameItems.size() + this.salesStaffDailySummarySecondRepeatAgainRateNameItems.size() +
				this.salesGoodsWorkDailySummaryDtoListNameItems.size() + this.salesStaffDailySummarySecondNameItems.size();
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
	 * カレンダーのオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAOnclick() {
		return "selectAccountingPeriodCalendar('hmma021M6Form'," + this.apNo + ")";
	}

	/**
	 * カレンダーの年のタイトルの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarTitleStyleClass() {
		if(this.year.equals(Integer.valueOf(this.label))) return "titleNow";
		else return "title";
	}

	/**
	 * カレンダーの１月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJanLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "01");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの２月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの３月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの４月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの５月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの６月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの７月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの８月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの９月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１０月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１１月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１２月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		if(calMonth > nowMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJanAOnclick() {
		int calMonth = Integer.valueOf(this.label + "01");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021M6Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021M6Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021M6Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021M6Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021M6Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021M6Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021M6Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021M6Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021M6Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021M6Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021M6Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		if(calMonth > nowMonth) return "";
		return "selectMonthlyCalendar('hmma021M6Form'," + this.label + ",12)";
	}

	/**
	 * ajax売上集計(パーティショニング)タスク終了確認
	 *
	 * @return
	 */
	public boolean ajaxIsEndSalesDailySummaryDTaskStatus() {

		return this.hmma021M6Logic.isEndSalesDailySummaryDTaskStatus(this.ajaxSalesDailySummaryDtaskId);

	}

	/**
	 *  保険来院経路の名前ダイナミックプロパティ
	 * @return
	 */
	public String getvisitCountNewDiseaseNameTpTitle() {
		return this.visitCountNewDiseaseNameItems.get(this.visitCountNewDiseaseNameIndex).getItemName();
	}

	/**
	 *  自賠責来院経路の名前ダイナミックプロパティ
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
	 * @return 使用可否
	 */
	public boolean isPrevDate(){

		return true;

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 *%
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
	 * 保険来院経路 来店動機結合数
	 * @return
	 */
	public String getvisitCountNewDiseaseColumnColspan() {
		if (this.visitCountNewDiseaseNameItems == null) return "1";
		return String.valueOf(this.visitCountNewDiseaseNameItems.size() + 1);
	}

	/**
	 * 自賠責来院経路 来店動機結結合数
	 * @return
	 */
	public String getvisitCountCaliOnewDiseaseColumnColspan() {
		if (this.visitCountCaliOnewDiseaseNameItems == null) return "1";
		return String.valueOf(this.visitCountCaliOnewDiseaseNameItems.size() + 1);
	}

	/**
	 * 担当名 院内回数券ＭＡＸ購入率結合数
	 * @return
	 */
	public String getvisitorCountNewDiseaseCourseTicketsMaxColumnColspan() {
		return String.valueOf(this.visitorCountNewDiseaseCourseTicketsMaxNameItems.size());
	}

	/**
	 * 担当名 新規２回目リピート率（院）結合数
	 * @return
	 */
	public String getsalesStaffDailySummarySecondNewRepeatRateNameColumnColspan() {
		if (this.salesStaffDailySummarySecondNewRepeatRateNameItems == null) return "";
		return String.valueOf(this.salesStaffDailySummarySecondNewRepeatRateNameItems.size());
	}

	/**
	 * 担当名 男性比率 結合数
	 * @return
	 */
	public String getsalesStaffDailySummarySecondMaleNameColumnColspan() {
		return String.valueOf(this.salesStaffDailySummarySecondMaleNameItems.size());
	}

	/**
	 * 担当名 女性比率 結合数
	 * @return
	 */
	public String getsalesStaffDailySummarySecondFemaleNameColumnColspan() {
		return String.valueOf(this.salesStaffDailySummarySecondFemaleNameItems.size());
	}

	/**
	 * 担当名 再患２回目リピート率（院）結合数
	 * @return
	 */
	public String getsalesStaffDailySummarySecondRepeatAgainRateNameColumnColspan() {
		if (this.salesStaffDailySummarySecondRepeatAgainRateNameItems == null) return "";
		return String.valueOf(this.salesStaffDailySummarySecondRepeatAgainRateNameItems.size());
	}

	/**
	 * 業務商品名 結合数
	 * @return
	 */
	public String getsalesGoodsWorkDailySummaryDtoListNameColumnColspan() {
		if (this.salesGoodsWorkDailySummaryDtoListNameItems == null) return "";
		return String.valueOf(this.salesGoodsWorkDailySummaryDtoListNameItems.size());
	}

	/**
	 * 治療時間 担当名 結合数
	 * @return
	 */
	public String getsalesStaffDailySummarySecondNameColumnColspan() {
		if (this.salesStaffDailySummarySecondNameItems == null) return "";
		return String.valueOf(this.salesStaffDailySummarySecondNameItems.size());
	}

	/**
	 * 業務商品集計リスト 有無フラグ
	 * @return
	 */
	public boolean isHeadCountNameFlag() {
		if (this.salesGoodsWorkDailySummaryDtoListNameItems == null) return false;
		return (this.salesGoodsWorkDailySummaryDtoListNameItems.size() !=0 );
	}

	/**
	 * 業務商品 使用人数表示フラグ
	 * @return
	 */
	public boolean isHeadCountFlag() {
		SalesGoodsWorkDailySummaryDto salesGoodsWorkDailySummaryDto = this.salesGoodsWorkDailySummaryDtoListItems.get(this.salesGoodsWorkDailySummaryDtoListIndex);
		return salesGoodsWorkDailySummaryDto.isHeadCountFlag();
	}
}
