/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 数値管理 帳票実績DTO
 * @author a.satou
 *
 */
public class SalesResultsSummaryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1484266847260069676L;

//	/**
//	 * 会社コード
//	 */
//	private Integer companyCd;
//	/**
//	 * 店舗コード
//	 */
//	private Integer officeCd;
	/**
	 * 営業月
	 */
	private String openMonth;

// ----- 売上集計 -----
	// ----- 全社売上 -----
	/**
	 * 売上目標金額(月単位)
	 */
	private Long allObjectsProceeds;

	/**
	 * 売上
	 */
	private Long allMonthlySales;

	/**
	 * 1人あたりの生産性
	 */
	private BigDecimal allFecundity;

	// ----- 店舗売上 -----
	/**
	 * 店舗売上目標(月単位)
	 */
	private Long tenpoObjectsProceeds;

	/**
	 * 売上金額[保険]
	 */
	private Long salesAmountInsurance;

	/**
	 * 矯正売上（現金）
	 */
	private Long techSalesAmountFreeCash;

	/**
	 * 矯正売上（クレジット）
	 */
	private Long techSalesAmountFreeCredit;

	/**
	 * 物販（現金）
	 */
	private Long storeSellSalesAmountFreeCash;

	/**
	 * 物販（クレジット）
	 */
	private Long storeSellSalesAmountFreeCredit;

	/**
	 * 自費治療売上合計
	 */
	private Long selfCareSalesTotal;

	/**
	 * 合計売上高
	 */
	private Long tenpoTotalSales;

	/**
	 * （前年）合計売上高
	 */
	private Long zennenTenpoTotalSales;

	/**
	 * （前年）対比
	 */
	private BigDecimal zennenContrast;

	/**
	 * 累積売上合計
	 */
	private Long cumulativeSalesTotal;

	/**
	 * 単月売上目標差異
	 */
	private Long monthlySalesObjectsProceeds;

	/**
	 * 年間売上目標差異
	 */
	private Long yearSalesDifference;

	/**
	 * １ヶ月継続来院率
	 */
	private BigDecimal oneMonthContinuousVisitRate;

	/**
	 * ２ヶ月継続来院率
	 */
	private BigDecimal twoMonthContinuousVisitRate;

	/**
	 * ３ヶ月継続来院率
	 */
	private BigDecimal threeMonthContinuousVisitRate;

	// ----- 客数 -----
	/**
	 * 延べ来院数(保険＋自由)
	 */
	private Long dailyVisitorCountCaliOther;

	/**
	 * 延べ来院数（交通事故）
	 */
	private Long dailyVisitorCountCali;

	/**
	 * 稼働日数
	 */
	private BigDecimal operatingDate;

	/**
	 * 全患者様一日平均売上
	 */
	private BigDecimal averageSalesAllPatients;

	/**
	 * 一般一日平均来院者数
	 */
	private BigDecimal averageSalesDailyVisit;

	/**
	 * 一般通院平均回数
	 */
	private BigDecimal averageSalesOutVisit;

	/**
	 * 交通事故一日平均人数
	 */
	private BigDecimal accidentDailyAverage;

	/**
	 * 紹介率
	 */
	private BigDecimal newDiseaseIntroductionRate;

	/**
	 * 回数券購入率
	 */
	private BigDecimal newDiseaseCourseTicketsRate;

	/**
	 * 2回目リピート率
	 */
	private BigDecimal secondRepeatRate;

	/**
	 * 3回目リピート率
	 */
	private BigDecimal thirdRepeatRate;

	/**
	 * 4回目リピート率
	 */
	private BigDecimal fourthRepeatRate;

	/**
	 * 5回目リピート率
	 */
	private BigDecimal fifthRepeatRate;

	/**
	 * 6回目リピート率
	 */
	private BigDecimal sixthRepeatRate;

	/**
	 * 7回目リピート率
	 */
	private BigDecimal seventhRepeatRate;

	/**
	 * レセプト枚数
	 */
	private Long receivedNumber;

	/**
	 * 窓口単価（円）
	 */
	private Long salesAmountInsurancePrice;

	/**
	 * 自賠責枚数
	 */
	private Long monthlyVisitorCountCali;

	/**
	 * 回数券購入単価
	 */
	private BigDecimal unitPriceCaliOtherNewDiseaseCourseTickets;

	// ----- 新患数 -----
	/**
	 * 新患比率
	 */
	private float visitorCountNewDiseaseRate;

	/**
	 * 新患総人数
	 */
	private Long visitorCountNewDisease;

	/**
	 * 再診人数
	 */
	private Long visitorCountRepeatedAgain;

	/**
	 * 再患者２回目リピート率
	 */
	private float secondCountRepeatedAgainRate;

	/**
	 * 2回目数
	 */
	private Long secondCountRepeatedAgain;

	/**
	 * 3回目数
	 */
	private Long thirdCountRepeatedAgain;

	/**
	 * 4回目数
	 */
	private Long fourthCountRepeatedAgain;
	/**
	 * 5回目数
	 */
	private Long fifthCountRepeatedAgain;

	/**
	 * 6回目数
	 */
	private Long sixthCountRepeatedAgain;

	/**
	 * 7回目数
	 */
	private Long seventhCountRepeatedAgain;

	/**
	 * 来店動機 新患数合計
	 */
	private Long visitCountNewDisease;
	// ----- 自賠責新規 -----
	/**
	 * 自賠責新患数合計
	 */
	private Long visitorCountCaliNewDisease;

	/**
	 * 来店動機 自賠責新規
	 */
	private Long visitCountCaliOnewDisease;

	/**
	 * 新患数 月別来店動機リスト
	 */
	private List<RaitenDoukiMonthlySummaryDto> visitCountNewDiseaseItems;

	/**
	 * 自賠責新規 月別来店動機リスト
	 */
	private List<RaitenDoukiMonthlySummaryDto> visitCountCaliOnewDiseaseItems;

	/**
	 * 日別 来店客数[保険]
	 */
	private Long visitorCountInsurance;

	 /**
	 * 日別 来店客数[自由]
	 */
	private Long visitorCountFree;

	 /**
	 * 日別 来店客数[労災]
	 */
	private Long visitorCountWorkersAccident;

	 /**
	 * 月別 来店客数[保険]
	 */
	private Long monthlyVisitorCountFree;

	/**
	 * 月別 来店客数[交通事故(自賠責)以外]
	 */
	private Long monthlyVisitorCountCaliOther;
//	/**
//	 * @param companyCd セットする companyCd
//	 */
//	public void setCompanyCd(Integer companyCd) {
//		this.companyCd = companyCd;
//	}
//
//	/**
//	 * @return officeCd
//	 */
//	public Integer getOfficeCd() {
//		return officeCd;
//	}
//
//	/**
//	 * @param officeCd セットする officeCd
//	 */
//	public void setOfficeCd(Integer officeCd) {
//		this.officeCd = officeCd;
//	}
//
	/**
	 * @return openMonth
	 */
	public String getOpenMonth() {
		return openMonth;
	}

	/**
	 * @param openMonth セットする openMonth
	 */
	public void setOpenMonth(String openMonth) {
		this.openMonth = openMonth;
	}

	public Long getAllObjectsProceeds() {
		return allObjectsProceeds;
	}

	public void setAllObjectsProceeds(Long allObjectsProceeds) {
		this.allObjectsProceeds = allObjectsProceeds;
	}

	public Long getAllMonthlySales() {
		return allMonthlySales;
	}

	public void setAllMonthlySales(Long allMonthlySales) {
		this.allMonthlySales = allMonthlySales;
	}

	public BigDecimal getAllFecundity() {
		return allFecundity;
	}

	public void setAllFecundity(BigDecimal allFecundity) {
		this.allFecundity = allFecundity;
	}

	public Long getTenpoObjectsProceeds() {
		return tenpoObjectsProceeds;
	}

	public void setTenpoObjectsProceeds(Long tenpoObjectsProceeds) {
		this.tenpoObjectsProceeds = tenpoObjectsProceeds;
	}

	public Long getSalesAmountInsurance() {
		return salesAmountInsurance;
	}

	public void setSalesAmountInsurance(Long salesAmountInsurance) {
		this.salesAmountInsurance = salesAmountInsurance;
	}

	public Long getTechSalesAmountFreeCash() {
		return techSalesAmountFreeCash;
	}

	public void setTechSalesAmountFreeCash(Long techSalesAmountFreeCash) {
		this.techSalesAmountFreeCash = techSalesAmountFreeCash;
	}

	public Long getTechSalesAmountFreeCredit() {
		return techSalesAmountFreeCredit;
	}

	public void setTechSalesAmountFreeCredit(Long techSalesAmountFreeCredit) {
		this.techSalesAmountFreeCredit = techSalesAmountFreeCredit;
	}

	public Long getStoreSellSalesAmountFreeCash() {
		return storeSellSalesAmountFreeCash;
	}

	public void setStoreSellSalesAmountFreeCash(Long storeSellSalesAmountFreeCash) {
		this.storeSellSalesAmountFreeCash = storeSellSalesAmountFreeCash;
	}

	public Long getStoreSellSalesAmountFreeCredit() {
		return storeSellSalesAmountFreeCredit;
	}

	public void setStoreSellSalesAmountFreeCredit(Long storeSellSalesAmountFreeCredit) {
		this.storeSellSalesAmountFreeCredit = storeSellSalesAmountFreeCredit;
	}

	public Long getSelfCareSalesTotal() {
		return selfCareSalesTotal;
	}

	public void setSelfCareSalesTotal(Long selfCareSalesTotal) {
		this.selfCareSalesTotal = selfCareSalesTotal;
	}

	public Long getTenpoTotalSales() {
		return tenpoTotalSales;
	}

	public void setTenpoTotalSales(Long tenpoTotalSales) {
		this.tenpoTotalSales = tenpoTotalSales;
	}

	public Long getZennenTenpoTotalSales() {
		return zennenTenpoTotalSales;
	}

	public void setZennenTenpoTotalSales(Long zennenTenpoTotalSales) {
		this.zennenTenpoTotalSales = zennenTenpoTotalSales;
	}

	public BigDecimal getZennenContrast() {
		return zennenContrast;
	}

	public void setZennenContrast(BigDecimal zennenContrast) {
		this.zennenContrast = zennenContrast;
	}

	public Long getCumulativeSalesTotal() {
		return cumulativeSalesTotal;
	}

	public void setCumulativeSalesTotal(Long cumulativeSalesTotal) {
		this.cumulativeSalesTotal = cumulativeSalesTotal;
	}

	public Long getMonthlySalesObjectsProceeds() {
		return monthlySalesObjectsProceeds;
	}

	public void setMonthlySalesObjectsProceeds(Long monthlySalesObjectsProceeds) {
		this.monthlySalesObjectsProceeds = monthlySalesObjectsProceeds;
	}

	public Long getYearSalesDifference() {
		return yearSalesDifference;
	}

	public void setYearSalesDifference(Long yearSalesDifference) {
		this.yearSalesDifference = yearSalesDifference;
	}

	public BigDecimal getOneMonthContinuousVisitRate() {
		return oneMonthContinuousVisitRate;
	}

	public void setOneMonthContinuousVisitRate(BigDecimal oneMonthContinuousVisitRate) {
		this.oneMonthContinuousVisitRate = oneMonthContinuousVisitRate;
	}

	public BigDecimal getTwoMonthContinuousVisitRate() {
		return twoMonthContinuousVisitRate;
	}

	public void setTwoMonthContinuousVisitRate(BigDecimal twoMonthContinuousVisitRate) {
		this.twoMonthContinuousVisitRate = twoMonthContinuousVisitRate;
	}

	public BigDecimal getThreeMonthContinuousVisitRate() {
		return threeMonthContinuousVisitRate;
	}

	public void setThreeMonthContinuousVisitRate(BigDecimal threeMonthContinuousVisitRate) {
		this.threeMonthContinuousVisitRate = threeMonthContinuousVisitRate;
	}

	public Long getDailyVisitorCountCaliOther() {
		return dailyVisitorCountCaliOther;
	}

	public void setDailyVisitorCountCaliOther(Long dailyVisitorCountCaliOther) {
		this.dailyVisitorCountCaliOther = dailyVisitorCountCaliOther;
	}

	public Long getDailyVisitorCountCali() {
		return dailyVisitorCountCali;
	}

	public void setDailyVisitorCountCali(Long dailyVisitorCountCali) {
		this.dailyVisitorCountCali = dailyVisitorCountCali;
	}

	public BigDecimal getOperatingDate() {
		return operatingDate;
	}

	public void setOperatingDate(BigDecimal operatingDate) {
		this.operatingDate = operatingDate;
	}

	public BigDecimal getAverageSalesAllPatients() {
		return averageSalesAllPatients;
	}

	public void setAverageSalesAllPatients(BigDecimal averageSalesAllPatients) {
		this.averageSalesAllPatients = averageSalesAllPatients;
	}

	public BigDecimal getAverageSalesDailyVisit() {
		return averageSalesDailyVisit;
	}

	public void setAverageSalesDailyVisit(BigDecimal averageSalesDailyVisit) {
		this.averageSalesDailyVisit = averageSalesDailyVisit;
	}

	public BigDecimal getAverageSalesOutVisit() {
		return averageSalesOutVisit;
	}

	public void setAverageSalesOutVisit(BigDecimal averageSalesOutVisit) {
		this.averageSalesOutVisit = averageSalesOutVisit;
	}

	public BigDecimal getAccidentDailyAverage() {
		return accidentDailyAverage;
	}

	public void setAccidentDailyAverage(BigDecimal accidentDailyAverage) {
		this.accidentDailyAverage = accidentDailyAverage;
	}

	public BigDecimal getNewDiseaseIntroductionRate() {
		return newDiseaseIntroductionRate;
	}

	public void setNewDiseaseIntroductionRate(BigDecimal newDiseaseIntroductionRate) {
		this.newDiseaseIntroductionRate = newDiseaseIntroductionRate;
	}

	public BigDecimal getNewDiseaseCourseTicketsRate() {
		return newDiseaseCourseTicketsRate;
	}

	public void setNewDiseaseCourseTicketsRate(BigDecimal newDiseaseCourseTicketsRate) {
		this.newDiseaseCourseTicketsRate = newDiseaseCourseTicketsRate;
	}

	public BigDecimal getSecondRepeatRate() {
		return secondRepeatRate;
	}

	public void setSecondRepeatRate(BigDecimal secondRepeatRate) {
		this.secondRepeatRate = secondRepeatRate;
	}

	public BigDecimal getThirdRepeatRate() {
		return thirdRepeatRate;
	}

	public void setThirdRepeatRate(BigDecimal thirdRepeatRate) {
		this.thirdRepeatRate = thirdRepeatRate;
	}

	public BigDecimal getFourthRepeatRate() {
		return fourthRepeatRate;
	}

	public void setFourthRepeatRate(BigDecimal fourthRepeatRate) {
		this.fourthRepeatRate = fourthRepeatRate;
	}

	public BigDecimal getFifthRepeatRate() {
		return fifthRepeatRate;
	}

	public void setFifthRepeatRate(BigDecimal fifthRepeatRate) {
		this.fifthRepeatRate = fifthRepeatRate;
	}

	public BigDecimal getSixthRepeatRate() {
		return sixthRepeatRate;
	}

	public void setSixthRepeatRate(BigDecimal sixthRepeatRate) {
		this.sixthRepeatRate = sixthRepeatRate;
	}

	public BigDecimal getSeventhRepeatRate() {
		return seventhRepeatRate;
	}

	public void setSeventhRepeatRate(BigDecimal seventhRepeatRate) {
		this.seventhRepeatRate = seventhRepeatRate;
	}

	public Long getReceivedNumber() {
		return receivedNumber;
	}

	public void setReceivedNumber(Long receivedNumber) {
		this.receivedNumber = receivedNumber;
	}

	public Long getSalesAmountInsurancePrice() {
		return salesAmountInsurancePrice;
	}

	public void setSalesAmountInsurancePrice(Long salesAmountInsurancePrice) {
		this.salesAmountInsurancePrice = salesAmountInsurancePrice;
	}

	public Long getMonthlyVisitorCountCali() {
		return monthlyVisitorCountCali;
	}

	public void setMonthlyVisitorCountCali(Long monthlyVisitorCountCali) {
		this.monthlyVisitorCountCali = monthlyVisitorCountCali;
	}

	public BigDecimal getUnitPriceCaliOtherNewDiseaseCourseTickets() {
		return unitPriceCaliOtherNewDiseaseCourseTickets;
	}

	public void setUnitPriceCaliOtherNewDiseaseCourseTickets(BigDecimal unitPriceCaliOtherNewDiseaseCourseTickets) {
		this.unitPriceCaliOtherNewDiseaseCourseTickets = unitPriceCaliOtherNewDiseaseCourseTickets;
	}

	public float getVisitorCountNewDiseaseRate() {
		return visitorCountNewDiseaseRate;
	}

	public void setVisitorCountNewDiseaseRate(float visitorCountNewDiseaseRate) {
		this.visitorCountNewDiseaseRate = visitorCountNewDiseaseRate;
	}

	public Long getVisitorCountNewDisease() {
		return visitorCountNewDisease;
	}

	public void setVisitorCountNewDisease(Long visitorCountNewDisease) {
		this.visitorCountNewDisease = visitorCountNewDisease;
	}

	public Long getVisitorCountRepeatedAgain() {
		return visitorCountRepeatedAgain;
	}

	public void setVisitorCountRepeatedAgain(Long visitorCountRepeatedAgain) {
		this.visitorCountRepeatedAgain = visitorCountRepeatedAgain;
	}

	public float getSecondCountRepeatedAgainRate() {
		return secondCountRepeatedAgainRate;
	}

	public void setSecondCountRepeatedAgainRate(float secondCountRepeatedAgainRate) {
		this.secondCountRepeatedAgainRate = secondCountRepeatedAgainRate;
	}

	public Long getSecondCountRepeatedAgain() {
		return secondCountRepeatedAgain;
	}

	public void setSecondCountRepeatedAgain(Long secondCountRepeatedAgain) {
		this.secondCountRepeatedAgain = secondCountRepeatedAgain;
	}

	public Long getThirdCountRepeatedAgain() {
		return thirdCountRepeatedAgain;
	}

	public void setThirdCountRepeatedAgain(Long thirdCountRepeatedAgain) {
		this.thirdCountRepeatedAgain = thirdCountRepeatedAgain;
	}

	public Long getFourthCountRepeatedAgain() {
		return fourthCountRepeatedAgain;
	}

	public void setFourthCountRepeatedAgain(Long fourthCountRepeatedAgain) {
		this.fourthCountRepeatedAgain = fourthCountRepeatedAgain;
	}

	public Long getFifthCountRepeatedAgain() {
		return fifthCountRepeatedAgain;
	}

	public void setFifthCountRepeatedAgain(Long fifthCountRepeatedAgain) {
		this.fifthCountRepeatedAgain = fifthCountRepeatedAgain;
	}

	public Long getSixthCountRepeatedAgain() {
		return sixthCountRepeatedAgain;
	}

	public void setSixthCountRepeatedAgain(Long sixthCountRepeatedAgain) {
		this.sixthCountRepeatedAgain = sixthCountRepeatedAgain;
	}

	public Long getSeventhCountRepeatedAgain() {
		return seventhCountRepeatedAgain;
	}

	public void setSeventhCountRepeatedAgain(Long seventhCountRepeatedAgain) {
		this.seventhCountRepeatedAgain = seventhCountRepeatedAgain;
	}

	public Long getVisitCountNewDisease() {
		return visitCountNewDisease;
	}

	public void setVisitCountNewDisease(Long visitCountNewDisease) {
		this.visitCountNewDisease = visitCountNewDisease;
	}

	public Long getVisitorCountCaliNewDisease() {
		return visitorCountCaliNewDisease;
	}

	public void setVisitorCountCaliNewDisease(Long visitorCountCaliNewDisease) {
		this.visitorCountCaliNewDisease = visitorCountCaliNewDisease;
	}

	public Long getVisitCountCaliOnewDisease() {
		return visitCountCaliOnewDisease;
	}

	public void setVisitCountCaliOnewDisease(Long visitCountCaliOnewDisease) {
		this.visitCountCaliOnewDisease = visitCountCaliOnewDisease;
	}

	public List<RaitenDoukiMonthlySummaryDto> getVisitCountNewDiseaseItems() {
		return visitCountNewDiseaseItems;
	}

	public void setVisitCountNewDiseaseItems(List<RaitenDoukiMonthlySummaryDto> visitCountNewDiseaseItems) {
		this.visitCountNewDiseaseItems = visitCountNewDiseaseItems;
	}

	public List<RaitenDoukiMonthlySummaryDto> getVisitCountCaliOnewDiseaseItems() {
		return visitCountCaliOnewDiseaseItems;
	}

	public void setVisitCountCaliOnewDiseaseItems(List<RaitenDoukiMonthlySummaryDto> visitCountCaliOnewDiseaseItems) {
		this.visitCountCaliOnewDiseaseItems = visitCountCaliOnewDiseaseItems;
	}

	public Long getVisitorCountInsurance() {
		return visitorCountInsurance;
	}

	public void setVisitorCountInsurance(Long visitorCountInsurance) {
		this.visitorCountInsurance = visitorCountInsurance;
	}

	public Long getVisitorCountFree() {
		return visitorCountFree;
	}

	public void setVisitorCountFree(Long visitorCountFree) {
		this.visitorCountFree = visitorCountFree;
	}

	public Long getVisitorCountWorkersAccident() {
		return visitorCountWorkersAccident;
	}

	public void setVisitorCountWorkersAccident(Long visitorCountWorkersAccident) {
		this.visitorCountWorkersAccident = visitorCountWorkersAccident;
	}

	public Long getMonthlyVisitorCountFree() {
		return monthlyVisitorCountFree;
	}

	public void setMonthlyVisitorCountFree(Long monthlyVisitorCountFree) {
		this.monthlyVisitorCountFree = monthlyVisitorCountFree;
	}

	public Long getMonthlyVisitorCountCaliOther() {
		return monthlyVisitorCountCaliOther;
	}

	public void setMonthlyVisitorCountCaliOther(Long monthlyVisitorCountCaliOther) {
		this.monthlyVisitorCountCaliOther = monthlyVisitorCountCaliOther;
	}

}