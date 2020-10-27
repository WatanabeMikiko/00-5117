/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;



/**
 * 売上データ 帳票実績DTO
 * @author a.satou
 *
 */
public class SalesDataSummaryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4123351256878537442L;

	/**
	 * 営業日(表示用)
	 */
	private String openDate;
	//------ 目標/9月稼働日数29.5日 -------
	/**
	 * 稼働日数
	 */
	private BigDecimal operatingDay;

	/**
	 * 累積稼働日数
	 */
	private BigDecimal operatingDayAccumulation;

	/**
	 * 自賠責を除いた1人あたりの総単価
	 */
	private BigDecimal cailOtherAllFecundity;

	/**
	 * 回数券購入単価
	 */
	private BigDecimal unitPriceCaliOtherNewDiseaseCourseTickets;

	// ----- 売上目標 -----
	/**
	 * 売上目標 当日
	 */
	private Long tenpoObjectsProceeds;

	/**
	 * 売上目標 延べ売上
	 */
	private Long tenpoObjectsProceedsAccumulation;

	// ----- 売上実績 -----
	/**
	 * 売上実績 当日売上
	 */
	private Long tenpoTotalSales;

	/**
	 * 売上実績 延べ売上
	 */
	private Long tenpoTotalSalesAccumulation;

	// ----- 達成率 -----
	/**
	 * 達成率
	 */
	private BigDecimal achievementRate;

	/**
	 * 差
	 */
	private Long achievementRateDifference;

	// ----- 回数券 -----
	/**
	 * 当日(新規)
	 */
	private Long salesAmountNewDiseaseCourseTicketsCash;

	/**
	 * 延べ売上
	 */
	private Long salesAmountNewDiseaseCourseTicketsCashAccumulation;

	/**
	 * 当日(従来)
	 */
	private Long salesAmountCourseTicketsCash;

	/**
	 * 延べ売上
	 */
	private Long salesAmountRepeatedCourseTicketsCashAccumulation;

	/**
	 * 総延べ売上
	 */
	private Long courseTicketsCashAccumulation;

	// ----- 回数券(クレジット) -----
	/**
	 * 当日(新規)
	 */
	private Long salesAmountNewDiseaseCourseTicketsCredit;

	/**
	 * 延べ売上
	 */
	private Long salesAmountNewDiseaseCourseTicketsCreditAccumulation;

	/**
	 * 当日(従来)
	 */
	private Long salesAmountCourseTicketsCredit;

	/**
	 * 延べ売上
	 */
	private Long salesAmountRepeatedCourseTicketsCreditAccumulation;

	/**
	 * 総延べ売上
	 */

	private Long courseTicketsCreditAccumulation;

	// ----- 回数券目標 -----
	/**
	 * 一日目標
	 */
	private Long objectsProceedsCourseTickets;

	/**
	 * 一日達成率
	 */
	private BigDecimal achievementRateCourseTickets;

	/**
	 * 延べ目標
	 */
	private Long objectsProceedsCourseTicketsAccumulation;

	/**
	 * 延べ実績
	 */
	private Long courseTicketsAccumulation;

	/**
	 * 延べ達成率
	 */
	private BigDecimal achievementRateCourseTicketsAccumulation;

	/**
	 * 差
	 */
	private Long achievementRateCourseTicketsDifference;

	// ----- 窓口 -----
	/**
	 * 当日
	 */
	private Long salesAmountInsurance;

	/**
	 * 延べ売上
	 */
	private Long salesAmountInsuranceAccumulation;

	// ----- 実費合計（現金） -----
	/**
	 * 当日
	 */
	private Long totalActualExpensesCash;

	/**
	 * 延べ売上
	 */
	private Long totalActualExpensesCashAccumulation;

	// ----- 初検料（現金） -----
	/**
	 * 当日
	 */
	private Long salesAmountCash;

	/**
	 * 延べ売上
	 */

	private Long salesAmountCashAccumulation;

	// ----- マッサージ（現金） -----
	/**
	 * 当日
	 */
	private Long massageCash;

	/**
	 * 延べ売上
	 */
	private Long massageCashAccumulation;

	// ----- MPF（現金） -----
	/**
	 * 当日
	 */
	private Long mpfCash;

	/**
	 * 延べ売上
	 */
	private Long mpfCashAccumulation;

	// ----- 鍼灸（現金） -----
	/**
	 * 当日
	 */
	private Long acupunctureMoxibustionCash;

	/**
	 * 延べ売上
	 */
	private Long acupunctureMoxibustionCashAccumulation;

	// ----- 円皮鍼 -----
	/**
	 * 当日
	 */
	private Long circularSkinAcupuncture;

	/**
	 * 延べ売上
	 */
	private Long circularSkinAcupunctureAccumulation;

	// ----- 産後矯正（現金） -----
	/**
	 * 当日
	 */
	private Long postpartumCorrectionCash;

	/**
	 * 延べ売上
	 */
	private Long postpartumCorrectionCashAccumulation;

	// ----- マタニティー -----
	/**
	 * 当日
	 */
	private Long maternitySales;

	/**
	 * 延べ売上
	 */
	private Long maternitySalesAccumulation;

	// ----- オスグット（現金） -----
	/**
	 * 当日
	 */
	private Long osgutSalesCash;

	/**
	 * 延べ売上
	 */
	private Long osgutSalesCashAccumulation;

	// ----- 楽トレ -----
	/**
	 * 当日
	 */
	private Long rakuTrainSales;

	/**
	 * 延べ売上
	 */
	private Long rakuTrainSalesAccumulation;

	// ----- 物販 -----
	/**
	 * 当日
	 */
	private Long storeSales;

	/**
	 * 延べ売上
	 */
	private Long storeSalesAccumulation;

	// ----- アティーボハイソックス -----
	/**
	 * 当日
	 */
	private Long atiboHighSocksSales;

	/**
	 * 延べ売上
	 */
	private Long atiboHighSocksSalesAccumulation;

	/**
	 * クレジット
	 */
	private Long atiboHighSocksCredit;

	// ----- ドレナージュスパッツ -----
	/**
	 * 当日
	 */
	private Long drainageSpatsSales;

	/**
	 * 延べ売上
	 */
	private Long drainageSpatsSalesAccumulation;

	// ----- パンプ -----
	/**
	 * 当日
	 */
	private Long pumpSales;

	/**
	 * 延べ売上
	 */
	private Long pumpSalesAccumulation;

	// ----- その他（3つの商品以外） -----
	/**
	 * 当日
	 */
	private Long otherNotThreeSales;

	/**
	 * 延べ売上
	 */
	private Long otherNotThreeSalesAccumulation;

	// ----- グラント以外 -----
	/**
	 * 当日
	 */
	private Long otherGrantSales;

	/**
	 * 延べ売上
	 */
	private Long otherGrantSalesAccumulation;

	// ----- 枕 -----
	/**
	 * 当日
	 */
	private Long pillowSales;

	/**
	 * 延べ売上
	 */
	private Long pillowSalesAccumulation;

	// ----- 患者内訳数 -----
	/**
	 * レセ数（保険・実費）
	 */
	private Long visitorCountCaliOtherNewDisease;

	/**
	 * レセ数（自賠責）
	 */
	private Long visitorCountCaliNewDisease;

	/**
	 * 計
	 */
	private Long visitorCountCaliTotal;

	// ----- 総患者数 -----
	// ----- 総患者 -----
	/**
	 * 当日(日別売上集計.来店客数[ユニーク])
	 */
	private Long salesDailyVisitorCountUnique;

	/**
	 * 合計
	 */
	private Long visitorCountUniqueTotal;

	/**
	 * 平均
	 */
	private BigDecimal visitorCountUniqueAverage;

	// ----- 新患内訳 -----
	/**
	 * AM
	 */
	private Long visitorCountNewDiseaseAm;

	/**
	 * PM
	 */
	private Long visitorCountNewDiseasePm;

	// ----- 新患 -----
	/**
	 * 当日
	 */
	private Long visitorCountNewDisease;

	/**
	 * 合計
	 */
	private Long visitorCountNewDiseaseTotal;

	// ----- 再患 -----
	/**
	 * 当日
	 */
	private Long visitorCountRepeatedAgain;

	/**
	 * 合計
	 */
	private Long visitorCountRepeatedAgainTotal;

	// ----- 回数券購入者 -----
	/**
	 * 当日
	 */
	private Long visitorCountNewDiseaseCourseTickets;

	/**
	 * 延べ
	 */
	private Long visitorCountNewDiseaseCourseTicketsAccumulation;

	// ----- 保険来院経路 -----
	// ----- 来院経路 -----
	/**
	 * 保険来院経路 日別来店動機リスト
	 */
	private List<RaitenDoukiDailySummaryDto> visitCountNewDiseaseItems;

	private int visitCountNewDiseaseIndex;

	/**
	 * 合計
	 */
	private Long visitCountNewDiseaseTotal;

	// ----- 交通事故・労災患者数 -----
	// ----- 来院数 -----
	/**
	 * 当日
	 */
	private Long visitorCountCaliWorkersAccident;

	/**
	 * 合計
	 */
	private Long visitorCountCaliWorkersAccidentTotal;

	/**
	 * 平均
	 */
	private BigDecimal visitorCountCaliWorkersAccidentAverage;

	// ----- 新患 -----
	/**
	 * 当日
	 */
	private Long visitorCountCaliWorkersAccidentNewDisease;

	/**
	 * 合計
	 */
	private Long visitorCountCaliWorkersAccidentNewDiseaseTotal;

	// ----- 再患 -----
	/**
	 * 当日
	 */
	private Long visitorCountCaliWorkersAccidentRepeatedAgain;

	/**
	 * 合計
	 */
	private Long visitorCountCaliWorkersAccidentRepeatedAgainTotal;

	// ----- 自賠責来院経路 -----
	// ----- 来院経路 -----
	/**
	 * 自賠責来院経路 日別来店動機リスト
	 */
	private List<RaitenDoukiDailySummaryDto> visitCountCaliOnewDiseaseItems;

	private int visitCountCaliOnewDiseaseIndex;

	/**
	 * 合計
	 */
	private Long visitCountCaliOnewDiseaseTotal;

	// ----- 院内回数券購入率 -----
	/**
	 * 院内回数券購入率
	 */
	private BigDecimal visitorCountNewDiseaseCourseTicketsRate;

	/**
	 * 院内回数券ＭＡＸ購入率
	 */
	private BigDecimal visitorCountNewDiseaseCourseTicketsMaxRate;

	/**
	 * 院内回数券ＭＡＸ購入率
	 */
	private Long visitorCountNewDiseaseCourseTicketsMax;

	// ----- 担当者ループ -----
	/**
	 * 担当別 院内回数券ＭＡＸ購入率
	 */
	private List<SalesStaffDailySummarySecondDto> visitorCountNewDiseaseCourseTicketsMaxItems;

	/**
	 * 新規２回目リピート率（院）
	 */
	private BigDecimal newSecondRepeatRate_Hospital;

	/**
	 * 担当別 新規２回目リピート率
	 */
	private BigDecimal staffSecondCountNewDisease;

	/**
	 * 担当別 リピート率（院）リスト
	 */
	private List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondRepeatRateItems;

	/**
	 * 日別 男性数
	 */
	private BigDecimal dailyVisitorCountMale;

	/**
	 * 日別 女性数
	 */
	private BigDecimal dailyVisitorCountFemale;

	/**
	 * 日別 男性比率(院)
	 */
	private BigDecimal dailyVisitorCountMale_rate;

	/**
	 * 日別 女性比率(院)
	 */
	private BigDecimal dailyVisitorCountFemale_rate;

	/**
	 * 担当別 男性比率(院)
	 */
	private BigDecimal staffVisitorCountMale;

	/**
	 * 担当別 女性比率(院)
	 */
	private BigDecimal staffVisitorCountFemale;

	// ----- 客数 -----
	/**
	 * 担当別 男性比率リスト
	 */
	private List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondMaleItems;

	/**
	 * 担当別 女性比率リスト
	 */
	private List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondFemaleItems;

	/**
	 * 再患２回目リピート率（院）
	 */
	private BigDecimal secondCountRepeatedAgainRate_Hospital;

	// ----- 業務商品 -----
	/**
	 * 業務商品 日別業務商品集計リスト
	 */
	private List<SalesGoodsWorkDailySummaryDto> salesGoodsWorkDailySummaryDtoListItems;


	// ----- 治療時間 -----
	/**
	 * 治療時間 担当別治療時間リスト
	 */
	private List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondItems;

	/**
	 * 治療時間
	 */
	private Long treatmentTime;

	//-------計算用--------

	/**
	 * 営業日計算用
	 */
	private String openDateSt;

	/**
	 * 日別売上集計.売上金額[交通事故(自賠責)]
	 */
	private Long salesAmountCali;

	/**
	 * 日別売上集計.売上金額[交通事故(自賠責)以外]
	 */
	private Long salesAmountCaliOther;

	/**
	 * 担当別売上集計.来店客数[ユニーク]
	 */
	private Long staffVisitorCountUnique;

	/**
	 * 日別売上集計.来店客数[交通事故(自賠責)]
	 */
	private Long visitorCountCali;

	/**
	 * 日別売上集計.売上金額[交通事故(自賠責)以外][新患][コースチケット購入]
	 */
	private Long salesAmountCaliOtherNewDiseaseCourseTickets;

	/**
	 * 来店客数[交通事故(自賠責)以外][新患][コースチケット購入]
	 */
	private Long visitorCountCaliOtherNewDiseaseCourseTickets;

	/**
	 * 日別売上集計.売上金額[再診][コースチケット購入][現金]
	 */
	private Long salesAmountRepeatedCourseTicketsCash;

	/**
	 * 日別売上集計.売上金額[再来][コースチケット購入][現金]
	 */
	private Long salesAmountAgainCourseTicketsCash;

	/**
	 * 日別売上集計.売上金額[再診][コースチケット購入][クレジット]
	 */
	private Long salesAmountRepeatedCourseTicketsCredit;

	/**
	 *  日別売上集計.売上金額[再来][コースチケット購入][クレジット]
	 */
	private Long salesAmountAgainCourseTicketsCredit;

	/**
	 *  日別売上集計.2回目数[新患]
	 */
	private Long secondCountNewDisease;

	/**
	 *  日別売上集計.2回目数[再診・再来]
	 */
	private Long secondCountRepeatedAgain;

	/**
	 * 日別初回来店動機集計.来店客数[交通事故(自賠責)]
	 */
	private Long visitCountCali;

	/**
	 * 日別初回来店動機集計.来店客数[交通事故(自賠責)以外]
	 */
	private Long visitCountCaliOther;

	/**
	 * 日別担当別売上集計.来店客数[新患
	 */
	private Long staffVisitorCountNewDisease;

	/**
	 * 休日フラグ
	 */
	private boolean holidayFlg;

	/**
	 * @return openDate
	 */
	public String getOpenDate() {
		return openDate;
	}

	/**
	 * @param openDate セットする openDate
	 */
	public void setOpenDate(String openDate) {
		this.openDate = openDate;
	}

	public BigDecimal getOperatingDay() {
		return operatingDay;
	}

	public void setOperatingDay(BigDecimal operatingDay) {
		this.operatingDay = operatingDay;
	}

	public BigDecimal getOperatingDayAccumulation() {
		return operatingDayAccumulation;
	}

	public void setOperatingDayAccumulation(BigDecimal operatingDayAccumulation) {
		this.operatingDayAccumulation = operatingDayAccumulation;
	}

	public BigDecimal getCailOtherAllFecundity() {
		return cailOtherAllFecundity;
	}

	public void setCailOtherAllFecundity(BigDecimal cailOtherAllFecundity) {
		this.cailOtherAllFecundity = cailOtherAllFecundity;
	}

	public BigDecimal getUnitPriceCaliOtherNewDiseaseCourseTickets() {
		return unitPriceCaliOtherNewDiseaseCourseTickets;
	}

	public void setUnitPriceCaliOtherNewDiseaseCourseTickets(BigDecimal unitPriceCaliOtherNewDiseaseCourseTickets) {
		this.unitPriceCaliOtherNewDiseaseCourseTickets = unitPriceCaliOtherNewDiseaseCourseTickets;
	}

	public Long getTenpoObjectsProceeds() {
		return tenpoObjectsProceeds;
	}

	public void setTenpoObjectsProceeds(Long tenpoObjectsProceeds) {
		this.tenpoObjectsProceeds = tenpoObjectsProceeds;
	}

	public Long getTenpoObjectsProceedsAccumulation() {
		return tenpoObjectsProceedsAccumulation;
	}

	public void setTenpoObjectsProceedsAccumulation(Long tenpoObjectsProceedsAccumulation) {
		this.tenpoObjectsProceedsAccumulation = tenpoObjectsProceedsAccumulation;
	}

	public Long getTenpoTotalSales() {
		return tenpoTotalSales;
	}

	public void setTenpoTotalSales(Long tenpoTotalSales) {
		this.tenpoTotalSales = tenpoTotalSales;
	}

	public Long getTenpoTotalSalesAccumulation() {
		return tenpoTotalSalesAccumulation;
	}

	public void setTenpoTotalSalesAccumulation(Long tenpoTotalSalesAccumulation) {
		this.tenpoTotalSalesAccumulation = tenpoTotalSalesAccumulation;
	}

	public BigDecimal getAchievementRate() {
		return achievementRate;
	}

	public void setAchievementRate(BigDecimal achievementRate) {
		this.achievementRate = achievementRate;
	}

	public Long getAchievementRateDifference() {
		return achievementRateDifference;
	}

	public void setAchievementRateDifference(Long achievementRateDifference) {
		this.achievementRateDifference = achievementRateDifference;
	}

	public Long getSalesAmountNewDiseaseCourseTicketsCash() {
		return salesAmountNewDiseaseCourseTicketsCash;
	}

	public void setSalesAmountNewDiseaseCourseTicketsCash(Long salesAmountNewDiseaseCourseTicketsCash) {
		this.salesAmountNewDiseaseCourseTicketsCash = salesAmountNewDiseaseCourseTicketsCash;
	}

	public Long getSalesAmountNewDiseaseCourseTicketsCashAccumulation() {
		return salesAmountNewDiseaseCourseTicketsCashAccumulation;
	}

	public void setSalesAmountNewDiseaseCourseTicketsCashAccumulation(
			Long salesAmountNewDiseaseCourseTicketsCashAccumulation) {
		this.salesAmountNewDiseaseCourseTicketsCashAccumulation = salesAmountNewDiseaseCourseTicketsCashAccumulation;
	}

	public Long getSalesAmountCourseTicketsCash() {
		return salesAmountCourseTicketsCash;
	}

	public void setSalesAmountCourseTicketsCash(Long salesAmountCourseTicketsCash) {
		this.salesAmountCourseTicketsCash = salesAmountCourseTicketsCash;
	}

	public Long getSalesAmountRepeatedCourseTicketsCashAccumulation() {
		return salesAmountRepeatedCourseTicketsCashAccumulation;
	}

	public void setSalesAmountRepeatedCourseTicketsCashAccumulation(Long salesAmountRepeatedCourseTicketsCashAccumulation) {
		this.salesAmountRepeatedCourseTicketsCashAccumulation = salesAmountRepeatedCourseTicketsCashAccumulation;
	}

	public Long getCourseTicketsCashAccumulation() {
		return courseTicketsCashAccumulation;
	}

	public void setCourseTicketsCashAccumulation(Long courseTicketsCashAccumulation) {
		this.courseTicketsCashAccumulation = courseTicketsCashAccumulation;
	}

	public Long getSalesAmountNewDiseaseCourseTicketsCredit() {
		return salesAmountNewDiseaseCourseTicketsCredit;
	}

	public void setSalesAmountNewDiseaseCourseTicketsCredit(Long salesAmountNewDiseaseCourseTicketsCredit) {
		this.salesAmountNewDiseaseCourseTicketsCredit = salesAmountNewDiseaseCourseTicketsCredit;
	}

	public Long getSalesAmountNewDiseaseCourseTicketsCreditAccumulation() {
		return salesAmountNewDiseaseCourseTicketsCreditAccumulation;
	}

	public void setSalesAmountNewDiseaseCourseTicketsCreditAccumulation(
			Long salesAmountNewDiseaseCourseTicketsCreditAccumulation) {
		this.salesAmountNewDiseaseCourseTicketsCreditAccumulation = salesAmountNewDiseaseCourseTicketsCreditAccumulation;
	}

	public Long getSalesAmountCourseTicketsCredit() {
		return salesAmountCourseTicketsCredit;
	}

	public void setSalesAmountCourseTicketsCredit(Long salesAmountCourseTicketsCredit) {
		this.salesAmountCourseTicketsCredit = salesAmountCourseTicketsCredit;
	}

	public Long getSalesAmountRepeatedCourseTicketsCreditAccumulation() {
		return salesAmountRepeatedCourseTicketsCreditAccumulation;
	}

	public void setSalesAmountRepeatedCourseTicketsCreditAccumulation(
			Long salesAmountRepeatedCourseTicketsCreditAccumulation) {
		this.salesAmountRepeatedCourseTicketsCreditAccumulation = salesAmountRepeatedCourseTicketsCreditAccumulation;
	}

	public Long getCourseTicketsCreditAccumulation() {
		return courseTicketsCreditAccumulation;
	}

	public void setCourseTicketsCreditAccumulation(Long courseTicketsCreditAccumulation) {
		this.courseTicketsCreditAccumulation = courseTicketsCreditAccumulation;
	}

	public Long getObjectsProceedsCourseTickets() {
		return objectsProceedsCourseTickets;
	}

	public void setObjectsProceedsCourseTickets(Long objectsProceedsCourseTickets) {
		this.objectsProceedsCourseTickets = objectsProceedsCourseTickets;
	}

	public BigDecimal getAchievementRateCourseTickets() {
		return achievementRateCourseTickets;
	}

	public void setAchievementRateCourseTickets(BigDecimal achievementRateCourseTickets) {
		this.achievementRateCourseTickets = achievementRateCourseTickets;
	}

	public Long getObjectsProceedsCourseTicketsAccumulation() {
		return objectsProceedsCourseTicketsAccumulation;
	}

	public void setObjectsProceedsCourseTicketsAccumulation(Long objectsProceedsCourseTicketsAccumulation) {
		this.objectsProceedsCourseTicketsAccumulation = objectsProceedsCourseTicketsAccumulation;
	}

	public Long getCourseTicketsAccumulation() {
		return courseTicketsAccumulation;
	}

	public void setCourseTicketsAccumulation(Long courseTicketsAccumulation) {
		this.courseTicketsAccumulation = courseTicketsAccumulation;
	}

	public BigDecimal getAchievementRateCourseTicketsAccumulation() {
		return achievementRateCourseTicketsAccumulation;
	}

	public void setAchievementRateCourseTicketsAccumulation(BigDecimal achievementRateCourseTicketsAccumulation) {
		this.achievementRateCourseTicketsAccumulation = achievementRateCourseTicketsAccumulation;
	}

	public Long getAchievementRateCourseTicketsDifference() {
		return achievementRateCourseTicketsDifference;
	}

	public void setAchievementRateCourseTicketsDifference(Long achievementRateCourseTicketsDifference) {
		this.achievementRateCourseTicketsDifference = achievementRateCourseTicketsDifference;
	}

	public Long getSalesAmountInsurance() {
		return salesAmountInsurance;
	}

	public void setSalesAmountInsurance(Long salesAmountInsurance) {
		this.salesAmountInsurance = salesAmountInsurance;
	}

	public Long getSalesAmountInsuranceAccumulation() {
		return salesAmountInsuranceAccumulation;
	}

	public void setSalesAmountInsuranceAccumulation(Long salesAmountInsuranceAccumulation) {
		this.salesAmountInsuranceAccumulation = salesAmountInsuranceAccumulation;
	}

	public Long getTotalActualExpensesCash() {
		return totalActualExpensesCash;
	}

	public void setTotalActualExpensesCash(Long totalActualExpensesCash) {
		this.totalActualExpensesCash = totalActualExpensesCash;
	}

	public Long getTotalActualExpensesCashAccumulation() {
		return totalActualExpensesCashAccumulation;
	}

	public void setTotalActualExpensesCashAccumulation(Long totalActualExpensesCashAccumulation) {
		this.totalActualExpensesCashAccumulation = totalActualExpensesCashAccumulation;
	}

	public Long getSalesAmountCash() {
		return salesAmountCash;
	}

	public void setSalesAmountCash(Long salesAmountCash) {
		this.salesAmountCash = salesAmountCash;
	}

	public Long getSalesAmountCashAccumulation() {
		return salesAmountCashAccumulation;
	}

	public void setSalesAmountCashAccumulation(Long salesAmountCashAccumulation) {
		this.salesAmountCashAccumulation = salesAmountCashAccumulation;
	}

	public Long getMassageCash() {
		return massageCash;
	}

	public void setMassageCash(Long massageCash) {
		this.massageCash = massageCash;
	}

	public Long getMassageCashAccumulation() {
		return massageCashAccumulation;
	}

	public void setMassageCashAccumulation(Long massageCashAccumulation) {
		this.massageCashAccumulation = massageCashAccumulation;
	}

	public Long getMpfCash() {
		return mpfCash;
	}

	public void setMpfCash(Long mpfCash) {
		this.mpfCash = mpfCash;
	}

	public Long getMpfCashAccumulation() {
		return mpfCashAccumulation;
	}

	public void setMpfCashAccumulation(Long mpfCashAccumulation) {
		this.mpfCashAccumulation = mpfCashAccumulation;
	}

	public Long getAcupunctureMoxibustionCash() {
		return acupunctureMoxibustionCash;
	}

	public void setAcupunctureMoxibustionCash(Long acupunctureMoxibustionCash) {
		this.acupunctureMoxibustionCash = acupunctureMoxibustionCash;
	}

	public Long getAcupunctureMoxibustionCashAccumulation() {
		return acupunctureMoxibustionCashAccumulation;
	}

	public void setAcupunctureMoxibustionCashAccumulation(Long acupunctureMoxibustionCashAccumulation) {
		this.acupunctureMoxibustionCashAccumulation = acupunctureMoxibustionCashAccumulation;
	}

	public Long getCircularSkinAcupuncture() {
		return circularSkinAcupuncture;
	}

	public void setCircularSkinAcupuncture(Long circularSkinAcupuncture) {
		this.circularSkinAcupuncture = circularSkinAcupuncture;
	}

	public Long getCircularSkinAcupunctureAccumulation() {
		return circularSkinAcupunctureAccumulation;
	}

	public void setCircularSkinAcupunctureAccumulation(Long circularSkinAcupunctureAccumulation) {
		this.circularSkinAcupunctureAccumulation = circularSkinAcupunctureAccumulation;
	}

	public Long getPostpartumCorrectionCash() {
		return postpartumCorrectionCash;
	}

	public void setPostpartumCorrectionCash(Long postpartumCorrectionCash) {
		this.postpartumCorrectionCash = postpartumCorrectionCash;
	}

	public Long getPostpartumCorrectionCashAccumulation() {
		return postpartumCorrectionCashAccumulation;
	}

	public void setPostpartumCorrectionCashAccumulation(Long postpartumCorrectionCashAccumulation) {
		this.postpartumCorrectionCashAccumulation = postpartumCorrectionCashAccumulation;
	}

	public Long getMaternitySales() {
		return maternitySales;
	}

	public void setMaternitySales(Long maternitySales) {
		this.maternitySales = maternitySales;
	}

	public Long getMaternitySalesAccumulation() {
		return maternitySalesAccumulation;
	}

	public void setMaternitySalesAccumulation(Long maternitySalesAccumulation) {
		this.maternitySalesAccumulation = maternitySalesAccumulation;
	}

	public Long getOsgutSalesCash() {
		return osgutSalesCash;
	}

	public void setOsgutSalesCash(Long osgutSalesCash) {
		this.osgutSalesCash = osgutSalesCash;
	}

	public Long getOsgutSalesCashAccumulation() {
		return osgutSalesCashAccumulation;
	}

	public void setOsgutSalesCashAccumulation(Long osgutSalesCashAccumulation) {
		this.osgutSalesCashAccumulation = osgutSalesCashAccumulation;
	}

	public Long getRakuTrainSales() {
		return rakuTrainSales;
	}

	public void setRakuTrainSales(Long rakuTrainSales) {
		this.rakuTrainSales = rakuTrainSales;
	}

	public Long getRakuTrainSalesAccumulation() {
		return rakuTrainSalesAccumulation;
	}

	public void setRakuTrainSalesAccumulation(Long rakuTrainSalesAccumulation) {
		this.rakuTrainSalesAccumulation = rakuTrainSalesAccumulation;
	}

	public Long getStoreSales() {
		return storeSales;
	}

	public void setStoreSales(Long storeSales) {
		this.storeSales = storeSales;
	}

	public Long getStoreSalesAccumulation() {
		return storeSalesAccumulation;
	}

	public void setStoreSalesAccumulation(Long storeSalesAccumulation) {
		this.storeSalesAccumulation = storeSalesAccumulation;
	}

	public Long getAtiboHighSocksSales() {
		return atiboHighSocksSales;
	}

	public void setAtiboHighSocksSales(Long atiboHighSocksSales) {
		this.atiboHighSocksSales = atiboHighSocksSales;
	}

	public Long getAtiboHighSocksSalesAccumulation() {
		return atiboHighSocksSalesAccumulation;
	}

	public void setAtiboHighSocksSalesAccumulation(Long atiboHighSocksSalesAccumulation) {
		this.atiboHighSocksSalesAccumulation = atiboHighSocksSalesAccumulation;
	}

	public Long getAtiboHighSocksCredit() {
		return atiboHighSocksCredit;
	}

	public void setAtiboHighSocksCredit(Long atiboHighSocksCredit) {
		this.atiboHighSocksCredit = atiboHighSocksCredit;
	}

	public Long getDrainageSpatsSales() {
		return drainageSpatsSales;
	}

	public void setDrainageSpatsSales(Long drainageSpatsSales) {
		this.drainageSpatsSales = drainageSpatsSales;
	}

	public Long getDrainageSpatsSalesAccumulation() {
		return drainageSpatsSalesAccumulation;
	}

	public void setDrainageSpatsSalesAccumulation(Long drainageSpatsSalesAccumulation) {
		this.drainageSpatsSalesAccumulation = drainageSpatsSalesAccumulation;
	}

	public Long getPumpSales() {
		return pumpSales;
	}

	public void setPumpSales(Long pumpSales) {
		this.pumpSales = pumpSales;
	}

	public Long getPumpSalesAccumulation() {
		return pumpSalesAccumulation;
	}

	public void setPumpSalesAccumulation(Long pumpSalesAccumulation) {
		this.pumpSalesAccumulation = pumpSalesAccumulation;
	}

	public Long getOtherNotThreeSales() {
		return otherNotThreeSales;
	}

	public void setOtherNotThreeSales(Long otherNotThreeSales) {
		this.otherNotThreeSales = otherNotThreeSales;
	}

	public Long getOtherNotThreeSalesAccumulation() {
		return otherNotThreeSalesAccumulation;
	}

	public void setOtherNotThreeSalesAccumulation(Long otherNotThreeSalesAccumulation) {
		this.otherNotThreeSalesAccumulation = otherNotThreeSalesAccumulation;
	}

	public Long getOtherGrantSales() {
		return otherGrantSales;
	}

	public void setOtherGrantSales(Long otherGrantSales) {
		this.otherGrantSales = otherGrantSales;
	}

	public Long getOtherGrantSalesAccumulation() {
		return otherGrantSalesAccumulation;
	}

	public void setOtherGrantSalesAccumulation(Long otherGrantSalesAccumulation) {
		this.otherGrantSalesAccumulation = otherGrantSalesAccumulation;
	}

	public Long getPillowSales() {
		return pillowSales;
	}

	public void setPillowSales(Long pillowSales) {
		this.pillowSales = pillowSales;
	}

	public Long getPillowSalesAccumulation() {
		return pillowSalesAccumulation;
	}

	public void setPillowSalesAccumulation(Long pillowSalesAccumulation) {
		this.pillowSalesAccumulation = pillowSalesAccumulation;
	}

	public Long getVisitorCountCaliOtherNewDisease() {
		return visitorCountCaliOtherNewDisease;
	}

	public void setVisitorCountCaliOtherNewDisease(Long visitorCountCaliOtherNewDisease) {
		this.visitorCountCaliOtherNewDisease = visitorCountCaliOtherNewDisease;
	}

	public Long getVisitorCountCaliNewDisease() {
		return visitorCountCaliNewDisease;
	}

	public void setVisitorCountCaliNewDisease(Long visitorCountCaliNewDisease) {
		this.visitorCountCaliNewDisease = visitorCountCaliNewDisease;
	}

	public Long getVisitorCountCaliTotal() {
		return visitorCountCaliTotal;
	}

	public void setVisitorCountCaliTotal(Long visitorCountCaliTotal) {
		this.visitorCountCaliTotal = visitorCountCaliTotal;
	}

	public Long getSalesDailyVisitorCountUnique() {
		return salesDailyVisitorCountUnique;
	}

	public void setSalesDailyVisitorCountUnique(Long salesDailyVisitorCountUnique) {
		this.salesDailyVisitorCountUnique = salesDailyVisitorCountUnique;
	}

	public Long getVisitorCountUniqueTotal() {
		return visitorCountUniqueTotal;
	}

	public void setVisitorCountUniqueTotal(Long visitorCountUniqueTotal) {
		this.visitorCountUniqueTotal = visitorCountUniqueTotal;
	}

	public BigDecimal getVisitorCountUniqueAverage() {
		return visitorCountUniqueAverage;
	}

	public void setVisitorCountUniqueAverage(BigDecimal visitorCountUniqueAverage) {
		this.visitorCountUniqueAverage = visitorCountUniqueAverage;
	}

	public Long getVisitorCountNewDiseaseAm() {
		return visitorCountNewDiseaseAm;
	}

	public void setVisitorCountNewDiseaseAm(Long visitorCountNewDiseaseAm) {
		this.visitorCountNewDiseaseAm = visitorCountNewDiseaseAm;
	}

	public Long getVisitorCountNewDiseasePm() {
		return visitorCountNewDiseasePm;
	}

	public void setVisitorCountNewDiseasePm(Long visitorCountNewDiseasePm) {
		this.visitorCountNewDiseasePm = visitorCountNewDiseasePm;
	}

	public Long getVisitorCountNewDisease() {
		return visitorCountNewDisease;
	}

	public void setVisitorCountNewDisease(Long visitorCountNewDisease) {
		this.visitorCountNewDisease = visitorCountNewDisease;
	}

	public Long getVisitorCountNewDiseaseTotal() {
		return visitorCountNewDiseaseTotal;
	}

	public void setVisitorCountNewDiseaseTotal(Long visitorCountNewDiseaseTotal) {
		this.visitorCountNewDiseaseTotal = visitorCountNewDiseaseTotal;
	}

	public Long getVisitorCountRepeatedAgain() {
		return visitorCountRepeatedAgain;
	}

	public void setVisitorCountRepeatedAgain(Long visitorCountRepeatedAgain) {
		this.visitorCountRepeatedAgain = visitorCountRepeatedAgain;
	}

	public Long getVisitorCountRepeatedAgainTotal() {
		return visitorCountRepeatedAgainTotal;
	}

	public void setVisitorCountRepeatedAgainTotal(Long visitorCountRepeatedAgainTotal) {
		this.visitorCountRepeatedAgainTotal = visitorCountRepeatedAgainTotal;
	}

	public Long getVisitorCountNewDiseaseCourseTickets() {
		return visitorCountNewDiseaseCourseTickets;
	}

	public void setVisitorCountNewDiseaseCourseTickets(Long visitorCountNewDiseaseCourseTickets) {
		this.visitorCountNewDiseaseCourseTickets = visitorCountNewDiseaseCourseTickets;
	}

	public Long getVisitorCountNewDiseaseCourseTicketsAccumulation() {
		return visitorCountNewDiseaseCourseTicketsAccumulation;
	}

	public void setVisitorCountNewDiseaseCourseTicketsAccumulation(Long visitorCountNewDiseaseCourseTicketsAccumulation) {
		this.visitorCountNewDiseaseCourseTicketsAccumulation = visitorCountNewDiseaseCourseTicketsAccumulation;
	}

	public List<RaitenDoukiDailySummaryDto> getVisitCountNewDiseaseItems() {
		return visitCountNewDiseaseItems;
	}

	public void setVisitCountNewDiseaseItems(List<RaitenDoukiDailySummaryDto> visitCountNewDiseaseItems) {
		this.visitCountNewDiseaseItems = visitCountNewDiseaseItems;
	}

	public int getVisitCountNewDiseaseIndex() {
		return visitCountNewDiseaseIndex;
	}

	public void setVisitCountNewDiseaseIndex(int visitCountNewDiseaseIndex) {
		this.visitCountNewDiseaseIndex = visitCountNewDiseaseIndex;
	}

	public Long getVisitCountNewDiseaseTotal() {
		return visitCountNewDiseaseTotal;
	}

	public void setVisitCountNewDiseaseTotal(Long visitCountNewDiseaseTotal) {
		this.visitCountNewDiseaseTotal = visitCountNewDiseaseTotal;
	}

	public Long getVisitorCountCaliWorkersAccident() {
		return visitorCountCaliWorkersAccident;
	}

	public void setVisitorCountCaliWorkersAccident(Long visitorCountCaliWorkersAccident) {
		this.visitorCountCaliWorkersAccident = visitorCountCaliWorkersAccident;
	}

	public Long getVisitorCountCaliWorkersAccidentTotal() {
		return visitorCountCaliWorkersAccidentTotal;
	}

	public void setVisitorCountCaliWorkersAccidentTotal(Long visitorCountCaliWorkersAccidentTotal) {
		this.visitorCountCaliWorkersAccidentTotal = visitorCountCaliWorkersAccidentTotal;
	}

	public BigDecimal getVisitorCountCaliWorkersAccidentAverage() {
		return visitorCountCaliWorkersAccidentAverage;
	}

	public void setVisitorCountCaliWorkersAccidentAverage(BigDecimal visitorCountCaliWorkersAccidentAverage) {
		this.visitorCountCaliWorkersAccidentAverage = visitorCountCaliWorkersAccidentAverage;
	}

	public Long getVisitorCountCaliWorkersAccidentNewDisease() {
		return visitorCountCaliWorkersAccidentNewDisease;
	}

	public void setVisitorCountCaliWorkersAccidentNewDisease(Long visitorCountCaliWorkersAccidentNewDisease) {
		this.visitorCountCaliWorkersAccidentNewDisease = visitorCountCaliWorkersAccidentNewDisease;
	}

	public Long getVisitorCountCaliWorkersAccidentNewDiseaseTotal() {
		return visitorCountCaliWorkersAccidentNewDiseaseTotal;
	}

	public void setVisitorCountCaliWorkersAccidentNewDiseaseTotal(Long visitorCountCaliWorkersAccidentNewDiseaseTotal) {
		this.visitorCountCaliWorkersAccidentNewDiseaseTotal = visitorCountCaliWorkersAccidentNewDiseaseTotal;
	}

	public Long getVisitorCountCaliWorkersAccidentRepeatedAgain() {
		return visitorCountCaliWorkersAccidentRepeatedAgain;
	}

	public void setVisitorCountCaliWorkersAccidentRepeatedAgain(Long visitorCountCaliWorkersAccidentRepeatedAgain) {
		this.visitorCountCaliWorkersAccidentRepeatedAgain = visitorCountCaliWorkersAccidentRepeatedAgain;
	}

	public Long getVisitorCountCaliWorkersAccidentRepeatedAgainTotal() {
		return visitorCountCaliWorkersAccidentRepeatedAgainTotal;
	}

	public void setVisitorCountCaliWorkersAccidentRepeatedAgainTotal(
			Long visitorCountCaliWorkersAccidentRepeatedAgainTotal) {
		this.visitorCountCaliWorkersAccidentRepeatedAgainTotal = visitorCountCaliWorkersAccidentRepeatedAgainTotal;
	}

	public List<RaitenDoukiDailySummaryDto> getVisitCountCaliOnewDiseaseItems() {
		return visitCountCaliOnewDiseaseItems;
	}

	public void setVisitCountCaliOnewDiseaseItems(List<RaitenDoukiDailySummaryDto> visitCountCaliOnewDiseaseItems) {
		this.visitCountCaliOnewDiseaseItems = visitCountCaliOnewDiseaseItems;
	}

	public int getVisitCountCaliOnewDiseaseIndex() {
		return visitCountCaliOnewDiseaseIndex;
	}

	public void setVisitCountCaliOnewDiseaseIndex(int visitCountCaliOnewDiseaseIndex) {
		this.visitCountCaliOnewDiseaseIndex = visitCountCaliOnewDiseaseIndex;
	}

	public Long getVisitCountCaliOnewDiseaseTotal() {
		return visitCountCaliOnewDiseaseTotal;
	}

	public void setVisitCountCaliOnewDiseaseTotal(Long visitCountCaliOnewDiseaseTotal) {
		this.visitCountCaliOnewDiseaseTotal = visitCountCaliOnewDiseaseTotal;
	}

	public BigDecimal getVisitorCountNewDiseaseCourseTicketsRate() {
		return visitorCountNewDiseaseCourseTicketsRate;
	}

	public void setVisitorCountNewDiseaseCourseTicketsRate(BigDecimal visitorCountNewDiseaseCourseTicketsRate) {
		this.visitorCountNewDiseaseCourseTicketsRate = visitorCountNewDiseaseCourseTicketsRate;
	}

	public BigDecimal getVisitorCountNewDiseaseCourseTicketsMaxRate() {
		return visitorCountNewDiseaseCourseTicketsMaxRate;
	}

	public void setVisitorCountNewDiseaseCourseTicketsMaxRate(BigDecimal visitorCountNewDiseaseCourseTicketsMaxRate) {
		this.visitorCountNewDiseaseCourseTicketsMaxRate = visitorCountNewDiseaseCourseTicketsMaxRate;
	}

	public Long getVisitorCountNewDiseaseCourseTicketsMax() {
		return visitorCountNewDiseaseCourseTicketsMax;
	}

	public void setVisitorCountNewDiseaseCourseTicketsMax(Long visitorCountNewDiseaseCourseTicketsMax) {
		this.visitorCountNewDiseaseCourseTicketsMax = visitorCountNewDiseaseCourseTicketsMax;
	}

	public BigDecimal getNewSecondRepeatRate_Hospital() {
		return newSecondRepeatRate_Hospital;
	}

	public void setNewSecondRepeatRate_Hospital(BigDecimal newSecondRepeatRate_Hospital) {
		this.newSecondRepeatRate_Hospital = newSecondRepeatRate_Hospital;
	}

	public BigDecimal getStaffSecondCountNewDisease() {
		return staffSecondCountNewDisease;
	}

	public void setStaffSecondCountNewDisease(BigDecimal staffSecondCountNewDisease) {
		this.staffSecondCountNewDisease = staffSecondCountNewDisease;
	}

	public List<SalesStaffDailySummarySecondDto> getVisitorCountNewDiseaseCourseTicketsMaxItems() {
		return visitorCountNewDiseaseCourseTicketsMaxItems;
	}

	public void setVisitorCountNewDiseaseCourseTicketsMaxItems(
			List<SalesStaffDailySummarySecondDto> visitorCountNewDiseaseCourseTicketsMaxItems) {
		this.visitorCountNewDiseaseCourseTicketsMaxItems = visitorCountNewDiseaseCourseTicketsMaxItems;
	}

	public List<SalesStaffDailySummarySecondDto> getSalesStaffDailySummarySecondRepeatRateItems() {
		return salesStaffDailySummarySecondRepeatRateItems;
	}

	public void setSalesStaffDailySummarySecondRepeatRateItems(List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondRepeatRateItems) {
		this.salesStaffDailySummarySecondRepeatRateItems = salesStaffDailySummarySecondRepeatRateItems;
	}

	public BigDecimal getDailyVisitorCountMale() {
		return dailyVisitorCountMale;
	}

	public void setDailyVisitorCountMale(BigDecimal dailyVisitorCountMale) {
		this.dailyVisitorCountMale = dailyVisitorCountMale;
	}

	public BigDecimal getDailyVisitorCountFemale() {
		return dailyVisitorCountFemale;
	}

	public void setDailyVisitorCountFemale(BigDecimal dailyVisitorCountFemale) {
		this.dailyVisitorCountFemale = dailyVisitorCountFemale;
	}

	public BigDecimal getDailyVisitorCountMale_rate() {
		return dailyVisitorCountMale_rate;
	}

	public void setDailyVisitorCountMale_rate(BigDecimal dailyVisitorCountMale_rate) {
		this.dailyVisitorCountMale_rate = dailyVisitorCountMale_rate;
	}

	public BigDecimal getDailyVisitorCountFemale_rate() {
		return dailyVisitorCountFemale_rate;
	}

	public void setDailyVisitorCountFemale_rate(BigDecimal dailyVisitorCountFemale_rate) {
		this.dailyVisitorCountFemale_rate = dailyVisitorCountFemale_rate;
	}

	public BigDecimal getStaffVisitorCountMale() {
		return staffVisitorCountMale;
	}

	public void setStaffVisitorCountMale(BigDecimal staffVisitorCountMale) {
		this.staffVisitorCountMale = staffVisitorCountMale;
	}

	public BigDecimal getStaffVisitorCountFemale() {
		return staffVisitorCountFemale;
	}

	public void setStaffVisitorCountFemale(BigDecimal staffVisitorCountFemale) {
		this.staffVisitorCountFemale = staffVisitorCountFemale;
	}

	public List<SalesStaffDailySummarySecondDto> getSalesStaffDailySummarySecondMaleItems() {
		return salesStaffDailySummarySecondMaleItems;
	}

	public void setSalesStaffDailySummarySecondMaleItems(
			List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondMaleItems) {
		this.salesStaffDailySummarySecondMaleItems = salesStaffDailySummarySecondMaleItems;
	}

	public List<SalesStaffDailySummarySecondDto> getSalesStaffDailySummarySecondFemaleItems() {
		return salesStaffDailySummarySecondFemaleItems;
	}

	public void setSalesStaffDailySummarySecondFemaleItems(
			List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondFemaleItems) {
		this.salesStaffDailySummarySecondFemaleItems = salesStaffDailySummarySecondFemaleItems;
	}

	public BigDecimal getSecondCountRepeatedAgainRate_Hospital() {
		return secondCountRepeatedAgainRate_Hospital;
	}

	public void setSecondCountRepeatedAgainRate_Hospital(BigDecimal secondCountRepeatedAgainRate_Hospital) {
		this.secondCountRepeatedAgainRate_Hospital = secondCountRepeatedAgainRate_Hospital;
	}

	public List<SalesGoodsWorkDailySummaryDto> getSalesGoodsWorkDailySummaryDtoListItems() {
		return salesGoodsWorkDailySummaryDtoListItems;
	}

	public void setSalesGoodsWorkDailySummaryDtoListItems(
			List<SalesGoodsWorkDailySummaryDto> salesGoodsWorkDailySummaryDtoListItems) {
		this.salesGoodsWorkDailySummaryDtoListItems = salesGoodsWorkDailySummaryDtoListItems;
	}

	public List<SalesStaffDailySummarySecondDto> getSalesStaffDailySummarySecondItems() {
		return salesStaffDailySummarySecondItems;
	}

	public void setSalesStaffDailySummarySecondItems(List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondItems) {
		this.salesStaffDailySummarySecondItems = salesStaffDailySummarySecondItems;
	}

	public Long getTreatmentTime() {
		return treatmentTime;
	}

	public void setTreatmentTime(Long treatmentTime) {
		this.treatmentTime = treatmentTime;
	}

	public String getOpenDateSt() {
		return openDateSt;
	}

	public void setOpenDateSt(String openDateSt) {
		this.openDateSt = openDateSt;
	}

	public Long getSalesAmountCali() {
		return salesAmountCali;
	}

	public void setSalesAmountCali(Long salesAmountCali) {
		this.salesAmountCali = salesAmountCali;
	}

	/**
	 * @return salesAmountCaliOther
	 */
	public Long getSalesAmountCaliOther() {
		return salesAmountCaliOther;
	}

	/**
	 * @param salesAmountCaliOther セットする salesAmountCaliOther
	 */
	public void setSalesAmountCaliOther(Long salesAmountCaliOther) {
		this.salesAmountCaliOther = salesAmountCaliOther;
	}

	public Long getStaffVisitorCountUnique() {
		return staffVisitorCountUnique;
	}

	public void setStaffVisitorCountUnique(Long staffVisitorCountUnique) {
		this.staffVisitorCountUnique = staffVisitorCountUnique;
	}

	public Long getVisitorCountCali() {
		return visitorCountCali;
	}

	public void setVisitorCountCali(Long visitorCountCali) {
		this.visitorCountCali = visitorCountCali;
	}

	public Long getSalesAmountCaliOtherNewDiseaseCourseTickets() {
		return salesAmountCaliOtherNewDiseaseCourseTickets;
	}

	public void setSalesAmountCaliOtherNewDiseaseCourseTickets(Long salesAmountCaliOtherNewDiseaseCourseTickets) {
		this.salesAmountCaliOtherNewDiseaseCourseTickets = salesAmountCaliOtherNewDiseaseCourseTickets;
	}

	public Long getVisitorCountCaliOtherNewDiseaseCourseTickets() {
		return visitorCountCaliOtherNewDiseaseCourseTickets;
	}

	public void setVisitorCountCaliOtherNewDiseaseCourseTickets(Long visitorCountCaliOtherNewDiseaseCourseTickets) {
		this.visitorCountCaliOtherNewDiseaseCourseTickets = visitorCountCaliOtherNewDiseaseCourseTickets;
	}

	public Long getSalesAmountAgainCourseTicketsCash() {
		return salesAmountAgainCourseTicketsCash;
	}

	public Long getSalesAmountRepeatedCourseTicketsCash() {
		return salesAmountRepeatedCourseTicketsCash;
	}

	public void setSalesAmountRepeatedCourseTicketsCash(Long salesAmountRepeatedCourseTicketsCash) {
		this.salesAmountRepeatedCourseTicketsCash = salesAmountRepeatedCourseTicketsCash;
	}

	public void setSalesAmountAgainCourseTicketsCash(Long salesAmountAgainCourseTicketsCash) {
		this.salesAmountAgainCourseTicketsCash = salesAmountAgainCourseTicketsCash;
	}

	public Long getSalesAmountRepeatedCourseTicketsCredit() {
		return salesAmountRepeatedCourseTicketsCredit;
	}

	public void setSalesAmountRepeatedCourseTicketsCredit(Long salesAmountRepeatedCourseTicketsCredit) {
		this.salesAmountRepeatedCourseTicketsCredit = salesAmountRepeatedCourseTicketsCredit;
	}

	public Long getSalesAmountAgainCourseTicketsCredit() {
		return salesAmountAgainCourseTicketsCredit;
	}

	public void setSalesAmountAgainCourseTicketsCredit(Long salesAmountAgainCourseTicketsCredit) {
		this.salesAmountAgainCourseTicketsCredit = salesAmountAgainCourseTicketsCredit;
	}

	public Long getSecondCountNewDisease() {
		return secondCountNewDisease;
	}

	public void setSecondCountNewDisease(Long secondCountNewDisease) {
		this.secondCountNewDisease = secondCountNewDisease;
	}

	public Long getSecondCountRepeatedAgain() {
		return secondCountRepeatedAgain;
	}

	public void setSecondCountRepeatedAgain(Long secondCountRepeatedAgain) {
		this.secondCountRepeatedAgain = secondCountRepeatedAgain;
	}

	public Long getVisitCountCali() {
		return visitCountCali;
	}

	public void setVisitCountCali(Long visitCountCali) {
		this.visitCountCali = visitCountCali;
	}

	public Long getVisitCountCaliOther() {
		return visitCountCaliOther;
	}

	public void setVisitCountCaliOther(Long visitCountCaliOther) {
		this.visitCountCaliOther = visitCountCaliOther;
	}

	public Long getStaffVisitorCountNewDisease() {
		return staffVisitorCountNewDisease;
	}

	public void setStaffVisitorCountNewDisease(Long staffVisitorCountNewDisease) {
		this.staffVisitorCountNewDisease = staffVisitorCountNewDisease;
	}

	public boolean isHolidayFlg() {
		return holidayFlg;
	}

	public void setHolidayFlg(boolean holidayFlg) {
		this.holidayFlg = holidayFlg;
	}

}