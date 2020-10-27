/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 月別売上集計DTO
 * @author a.satou
 *
 */
@Bean(table="sales_monthly_summary")
public class SalesMonthlySummaryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3541645692157793913L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 営業月
	 */
	private String openMonth;
	/**
	 * 1ヶ月前来客数
	 */
	private Long oneMonthAgoVisitCount;
	/**
	 * 1ヶ月継続来客数
	 */
	private Long oneMonthContinuousVisitCount;
	/**
	 * 1ヶ月継続来院率
	 */
	private float oneMonthContinuousVisitRate;
	/**
	 * 2ヶ月前来客数
	 */
	private Long twoMonthAgoVisitCount;
	/**
	 * 2ヶ月継続来客数
	 */
	private Long twoMonthContinuousVisitCount;
	/**
	 * 2ヶ月継続来院率
	 */
	private float twoMonthContinuousVisitRate;
	/**
	 * 3ヶ月前来客数
	 */
	private Long threeMonthAgoVisitCount;
	/**
	 * 3ヶ月継続来客数
	 */
	private Long threeMonthContinuousVisitCount;
	/**
	 * 3ヶ月継続来院率
	 */
	private float threeMonthContinuousVisitRate;
	/**
	 * 来店客数[新患]
	 */
	private Long visitorCountNewDisease;
	/**
	 * 来店客数[新患][紹介]
	 */
	private Long visitorCountNewDiseaseIntroduction;
	/**
	 * 来店客数[交通事故(自賠責)以外][新患]
	 */
	private Long visitorCountCaliOtherNewDisease;
	/**
	 * 新患紹介率
	 */
	private float newDiseaseIntroductionRate;
	/**
	 * 来店客数[新患][コースチケット購入]
	 */
	private Long visitorCountNewDiseaseCourseTickets;
	/**
	 * 来店客数[交通事故(自賠責)以外][新患][コースチケット購入]
	 */
	private Long visitorCountCaliOtherNewDiseaseCourseTickets;
	/**
	 * 新患コースチケット購入率
	 */
	private float newDiseaseCourseTicketsRate;
	/**
	 * 来店客数
	 */
	private Long visitorCount;
	/**
	 * 2回目来店客数
	 */
	private Long secondVisitorCount;
	/**
	 * 2回目リピート率
	 */
	private float secondRepeatRate;
	/**
	 * 3回目来店客数
	 */
	private Long thirdVisitorCount;
	/**
	 * 3回目リピート率
	 */
	private float thirdRepeatRate;
	/**
	 * 4回目来店客数
	 */
	private Long fourthVisitorCount;
	/**
	 * 4回目リピート率
	 */
	private float fourthRepeatRate;
	/**
	 * 5回目来店客数
	 */
	private Long fifthVisitorCount;
	/**
	 * 5回目リピート率
	 */
	private float fifthRepeatRate;
	/**
	 * 6回目来店客数
	 */
	private Long sixthVisitorCount;
	/**
	 * 6回目リピート率
	 */
	private float sixthRepeatRate;
	/**
	 * 7回目来店客数
	 */
	private Long seventhVisitorCount;
	/**
	 * 7回目リピート率
	 */
	private float seventhRepeatRate;
	/**
	 * 来店客数[保険]
	 */
	private Long visitorCountFree;
	/**
	 * 来店客数[交通事故(自賠責)
	 */
	private Long visitorCountCali;
	/**
	 * 売上金額[交通事故(自賠責)以外][新患][コースチケット購入]
	 */
	private Long salesAmountCaliOtherNewDiseaseCourseTickets;
	/**
	 * 単価[交通事故(自賠責)以外][新患][コースチケット購入]
	 */
	private float unitPriceCaliOtherNewDiseaseCourseTickets;
	/**
	 * 来店客数[再診・再来]
	 */
	private Long visitorCountRepeatedAgain;
	/**
	 * 2回目数[再診・再来]
	 */
	private Long secondCountRepeatedAgain;
	/**
	 * 3回目数[再診・再来]
	 */
	private Long thirdCountRepeatedAgain;
	/**
	 * 4回目数[再診・再来]
	 */
	private Long fourthCountRepeatedAgain;
	/**
	 * 5回目数[再診・再来]
	 */
	private Long fifthCountRepeatedAgain;
	/**
	 * 6回目数[再診・再来]
	 */
	private Long sixthCountRepeatedAgain;
	/**
	 * 7回目数[再診・再来]
	 */
	private Long seventhCountRepeatedAgain;
	/**
	 * 来店客数[交通事故(自賠責)]
	 */
	private Long visitorCountCaliNewDisease;
	/**
	 * 来店客数[交通事故(自賠責)以外]
	 */
	private Long visitorCountCaliOther;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日時
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日時
	 */
	private Timestamp timestamp;

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return openMonth
	 */
	@Column("open_month")
	public String getOpenMonth() {
		return openMonth;
	}

	/**
	 * @param openMonth セットする openMonth
	 */
	public void setOpenMonth(String openMonth) {
		this.openMonth = openMonth;
	}

	/**
	 * @return oneMonthAgoVisitCount
	 */
	@Column("one_month_ago_visit_count")
	public Long getOneMonthAgoVisitCount() {
		return oneMonthAgoVisitCount;
	}

	/**
	 * @param oneMonthAgoVisitCount セットする oneMonthAgoVisitCount
	 */
	public void setOneMonthAgoVisitCount(Long oneMonthAgoVisitCount) {
		this.oneMonthAgoVisitCount = oneMonthAgoVisitCount;
	}

	/**
	 * @return oneMonthContinuousVisitCount
	 */
	@Column("one_month_continuous_visit_count")
	public Long getOneMonthContinuousVisitCount() {
		return oneMonthContinuousVisitCount;
	}

	/**
	 * @param oneMonthContinuousVisitCount セットする oneMonthContinuousVisitCount
	 */
	public void setOneMonthContinuousVisitCount(Long oneMonthContinuousVisitCount) {
		this.oneMonthContinuousVisitCount = oneMonthContinuousVisitCount;
	}

	/**
	 * @return oneMonthContinuousVisitRate
	 */
	@Column("one_month_continuous_visit_rate")
	public float getOneMonthContinuousVisitRate() {
		return oneMonthContinuousVisitRate;
	}

	/**
	 * @param oneMonthContinuousVisitRate セットする oneMonthContinuousVisitRate
	 */
	public void setOneMonthContinuousVisitRate(float oneMonthContinuousVisitRate) {
		this.oneMonthContinuousVisitRate = oneMonthContinuousVisitRate;
	}

	/**
	 * @return twoMonthAgoVisitCount
	 */
	@Column("two_month_ago_visit_count")
	public Long getTwoMonthAgoVisitCount() {
		return twoMonthAgoVisitCount;
	}

	/**
	 * @param twoMonthAgoVisitCount セットする twoMonthAgoVisitCount
	 */
	public void setTwoMonthAgoVisitCount(Long twoMonthAgoVisitCount) {
		this.twoMonthAgoVisitCount = twoMonthAgoVisitCount;
	}

	/**
	 * @return twoMonthContinuousVisitCount
	 */
	@Column("two_month_continuous_visit_count")
	public Long getTwoMonthContinuousVisitCount() {
		return twoMonthContinuousVisitCount;
	}

	/**
	 * @param twoMonthContinuousVisitCount セットする twoMonthContinuousVisitCount
	 */
	public void setTwoMonthContinuousVisitCount(Long twoMonthContinuousVisitCount) {
		this.twoMonthContinuousVisitCount = twoMonthContinuousVisitCount;
	}

	/**
	 * @return twoMonthContinuousVisitRate
	 */
	@Column("two_month_continuous_visit_rate")
	public float getTwoMonthContinuousVisitRate() {
		return twoMonthContinuousVisitRate;
	}

	/**
	 * @param twoMonthContinuousVisitRate セットする twoMonthContinuousVisitRate
	 */
	public void setTwoMonthContinuousVisitRate(float twoMonthContinuousVisitRate) {
		this.twoMonthContinuousVisitRate = twoMonthContinuousVisitRate;
	}

	/**
	 * @return threeMonthAgoVisitCount
	 */
	@Column("three_month_ago_visit_count")
	public Long getThreeMonthAgoVisitCount() {
		return threeMonthAgoVisitCount;
	}

	/**
	 * @param threeMonthAgoVisitCount セットする threeMonthAgoVisitCount
	 */
	public void setThreeMonthAgoVisitCount(Long threeMonthAgoVisitCount) {
		this.threeMonthAgoVisitCount = threeMonthAgoVisitCount;
	}

	/**
	 * @return threeMonthContinuousVisitCount
	 */
	@Column("three_month_continuous_visit_count")
	public Long getThreeMonthContinuousVisitCount() {
		return threeMonthContinuousVisitCount;
	}

	/**
	 * @param threeMonthContinuousVisitCount セットする threeMonthContinuousVisitCount
	 */
	public void setThreeMonthContinuousVisitCount(Long threeMonthContinuousVisitCount) {
		this.threeMonthContinuousVisitCount = threeMonthContinuousVisitCount;
	}

	/**
	 * @return threeMonthContinuousVisitRate
	 */
	@Column("three_month_continuous_visit_rate")
	public float getThreeMonthContinuousVisitRate() {
		return threeMonthContinuousVisitRate;
	}

	/**
	 * @param threeMonthContinuousVisitRate セットする threeMonthContinuousVisitRate
	 */
	public void setThreeMonthContinuousVisitRate(float threeMonthContinuousVisitRate) {
		this.threeMonthContinuousVisitRate = threeMonthContinuousVisitRate;
	}

	/**
	 * @return visitorCountNewDisease
	 */
	@Column("visitor_count_new_disease")
	public Long getVisitorCountNewDisease() {
		return visitorCountNewDisease;
	}

	/**
	 * @param visitorCountNewDisease セットする visitorCountNewDisease
	 */
	public void setVisitorCountNewDisease(Long visitorCountNewDisease) {
		this.visitorCountNewDisease = visitorCountNewDisease;
	}

	/**
	 * @return visitorCountNewDiseaseIntroduction
	 */
	@Column("visitor_count_new_disease_introduction")
	public Long getVisitorCountNewDiseaseIntroduction() {
		return visitorCountNewDiseaseIntroduction;
	}

	/**
	 * @param visitorCountNewDiseaseIntroduction セットする visitorCountNewDiseaseIntroduction
	 */
	public void setVisitorCountNewDiseaseIntroduction(Long visitorCountNewDiseaseIntroduction) {
		this.visitorCountNewDiseaseIntroduction = visitorCountNewDiseaseIntroduction;
	}

	/**
	 * @return newDiseaseIntroductionRate
	 */
	@Column("new_disease_introduction_rate")
	public float getNewDiseaseIntroductionRate() {
		return newDiseaseIntroductionRate;
	}

	/**
	 * @param newDiseaseIntroductionRate セットする newDiseaseIntroductionRate
	 */
	public void setNewDiseaseIntroductionRate(float newDiseaseIntroductionRate) {
		this.newDiseaseIntroductionRate = newDiseaseIntroductionRate;
	}

	/**
	 * @return visitorCountNewDiseaseCourseTickets
	 */
	@Column("visitor_count_new_disease_course_tickets")
	public Long getVisitorCountNewDiseaseCourseTickets() {
		return visitorCountNewDiseaseCourseTickets;
	}

	/**
	 * @param visitorCountNewDiseaseCourseTickets セットする visitorCountNewDiseaseCourseTickets
	 */
	public void setVisitorCountNewDiseaseCourseTickets(Long visitorCountNewDiseaseCourseTickets) {
		this.visitorCountNewDiseaseCourseTickets = visitorCountNewDiseaseCourseTickets;
	}

	/**
	 * @return newDiseaseCourseTicketsRate
	 */
	@Column("new_disease_course_tickets_rate")
	public float getNewDiseaseCourseTicketsRate() {
		return newDiseaseCourseTicketsRate;
	}

	/**
	 * @param newDiseaseCourseTicketsRate セットする newDiseaseCourseTicketsRate
	 */
	public void setNewDiseaseCourseTicketsRate(float newDiseaseCourseTicketsRate) {
		this.newDiseaseCourseTicketsRate = newDiseaseCourseTicketsRate;
	}

	/**
	 * @return secondRepeatRate
	 */
	@Column("second_repeat_rate")
	public float getSecondRepeatRate() {
		return secondRepeatRate;
	}

	/**
	 * @param secondRepeatRate セットする secondRepeatRate
	 */
	public void setSecondRepeatRate(float secondRepeatRate) {
		this.secondRepeatRate = secondRepeatRate;
	}

	/**
	 * @return thirdRepeatRate
	 */
	@Column("third_repeat_rate")
	public float getThirdRepeatRate() {
		return thirdRepeatRate;
	}

	/**
	 * @param thirdRepeatRate セットする thirdRepeatRate
	 */
	public void setThirdRepeatRate(float thirdRepeatRate) {
		this.thirdRepeatRate = thirdRepeatRate;
	}

	/**
	 * @return fourthRepeatRate
	 */
	@Column("fourth_repeat_rate")
	public float getFourthRepeatRate() {
		return fourthRepeatRate;
	}

	/**
	 * @param fourthRepeatRate セットする fourthRepeatRate
	 */
	public void setFourthRepeatRate(float fourthRepeatRate) {
		this.fourthRepeatRate = fourthRepeatRate;
	}

	/**
	 * @return fifthRepeatRate
	 */
	@Column("fifth_repeat_rate")
	public float getFifthRepeatRate() {
		return fifthRepeatRate;
	}

	/**
	 * @param fifthRepeatRate セットする fifthRepeatRate
	 */
	public void setFifthRepeatRate(float fifthRepeatRate) {
		this.fifthRepeatRate = fifthRepeatRate;
	}

	/**
	 * @return sixthRepeatRate
	 */
	@Column("sixth_repeat_rate")
	public float getSixthRepeatRate() {
		return sixthRepeatRate;
	}

	/**
	 * @param sixthRepeatRate セットする sixthRepeatRate
	 */
	public void setSixthRepeatRate(float sixthRepeatRate) {
		this.sixthRepeatRate = sixthRepeatRate;
	}

	/**
	 * @return seventhRepeatRate
	 */
	@Column("seventh_repeat_rate")
	public float getSeventhRepeatRate() {
		return seventhRepeatRate;
	}

	/**
	 * @param seventhRepeatRate セットする seventhRepeatRate
	 */
	public void setSeventhRepeatRate(float seventhRepeatRate) {
		this.seventhRepeatRate = seventhRepeatRate;
	}

	/**
	 * @return visitorCountFree
	 */
	@Column("visitor_count_free")
	public Long getVisitorCountFree() {
		return visitorCountFree;
	}

	/**
	 * @param visitorCountFree セットする visitorCountFree
	 */
	public void setVisitorCountFree(Long visitorCountFree) {
		this.visitorCountFree = visitorCountFree;
	}

	/**
	 * @return visitorCountCali
	 */
	@Column("visitor_count_cali")
	public Long getVisitorCountCali() {
		return visitorCountCali;
	}
	/**
	 * @param visitorCountCali セットする visitorCountCali
	 */
	public void setVisitorCountCali(Long visitorCountCali) {
		this.visitorCountCali = visitorCountCali;
	}

	/**
	 * @return visitorCountRepeatedAgain
	 */
	@Column("visitor_count_repeated_again")
	public Long getVisitorCountRepeatedAgain() {
		return visitorCountRepeatedAgain;
	}

	/**
	 * @param visitorCountRepeatedAgain セットする visitorCountRepeatedAgain
	 */
	public void setVisitorCountRepeatedAgain(Long visitorCountRepeatedAgain) {
		this.visitorCountRepeatedAgain = visitorCountRepeatedAgain;
	}

	/**
	 * @return secondCountRepeatedAgain
	 */
	@Column("second_count_repeated_again")
	public Long getSecondCountRepeatedAgain() {
		return secondCountRepeatedAgain;
	}

	/**
	 * @param secondCountRepeatedAgain セットする secondCountRepeatedAgain
	 */
	public void setSecondCountRepeatedAgain(Long secondCountRepeatedAgain) {
		this.secondCountRepeatedAgain = secondCountRepeatedAgain;
	}

	/**
	 * @return thirdCountRepeatedAgain
	 */
	@Column("third_count_repeated_again")
	public Long getThirdCountRepeatedAgain() {
		return thirdCountRepeatedAgain;
	}

	/**
	 * @param thirdCountRepeatedAgain セットする thirdCountRepeatedAgain
	 */
	public void setThirdCountRepeatedAgain(Long thirdCountRepeatedAgain) {
		this.thirdCountRepeatedAgain = thirdCountRepeatedAgain;
	}

	/**
	 * @return fourthCountRepeatedAgain
	 */
	@Column("fourth_count_repeated_again")
	public Long getFourthCountRepeatedAgain() {
		return fourthCountRepeatedAgain;
	}

	/**
	 * @param fourthCountRepeatedAgain セットする fourthCountRepeatedAgain
	 */
	public void setFourthCountRepeatedAgain(Long fourthCountRepeatedAgain) {
		this.fourthCountRepeatedAgain = fourthCountRepeatedAgain;
	}

	/**
	 * @return fifthCountRepeatedAgain
	 */
	@Column("fifth_count_repeated_again")
	public Long getFifthCountRepeatedAgain() {
		return fifthCountRepeatedAgain;
	}

	/**
	 * @param fifthCountRepeatedAgain セットする fifthCountRepeatedAgain
	 */
	public void setFifthCountRepeatedAgain(Long fifthCountRepeatedAgain) {
		this.fifthCountRepeatedAgain = fifthCountRepeatedAgain;
	}

	/**
	 * @return sixthCountRepeatedAgain
	 */
	@Column("sixth_count_repeated_again")
	public Long getSixthCountRepeatedAgain() {
		return sixthCountRepeatedAgain;
	}

	/**
	 * @param sixthCountRepeatedAgain セットする sixthCountRepeatedAgain
	 */
	public void setSixthCountRepeatedAgain(Long sixthCountRepeatedAgain) {
		this.sixthCountRepeatedAgain = sixthCountRepeatedAgain;
	}

	/**
	 * @return seventhCountRepeatedAgain
	 */
	@Column("seventh_count_repeated_again")
	public Long getSeventhCountRepeatedAgain() {
		return seventhCountRepeatedAgain;
	}

	/**
	 * @param seventhCountRepeatedAgain セットする seventhCountRepeatedAgain
	 */
	public void setSeventhCountRepeatedAgain(Long seventhCountRepeatedAgain) {
		this.seventhCountRepeatedAgain = seventhCountRepeatedAgain;
	}

	/**
	 * @return visitorCountCaliNewDisease
	 */
	@Column("visitor_count_cali_new_disease")
	public Long getVisitorCountCaliNewDisease() {
		return visitorCountCaliNewDisease;
	}

	/**
	 * @param visitorCountCaliNewDisease セットする visitorCountCaliNewDisease
	 */
	public void setVisitorCountCaliNewDisease(Long visitorCountCaliNewDisease) {
		this.visitorCountCaliNewDisease = visitorCountCaliNewDisease;
	}

	/**
	 * @return visitorCountCaliOther
	 */
	@Column("visitor_count_cali_other")
	public Long getVisitorCountCaliOther() {
		return visitorCountCaliOther;
	}
	/**
	 * @param visitorCountCaliOther セットする visitorCountCaliOther
	 */
	public void setVisitorCountCaliOther(Long visitorCountCaliOther) {
		this.visitorCountCaliOther = visitorCountCaliOther;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser セットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate セットする regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	public Long getVisitorCountCaliOtherNewDisease() {
		return visitorCountCaliOtherNewDisease;
	}

	public void setVisitorCountCaliOtherNewDisease(Long visitorCountCaliOtherNewDisease) {
		this.visitorCountCaliOtherNewDisease = visitorCountCaliOtherNewDisease;
	}

	public Long getVisitorCountCaliOtherNewDiseaseCourseTickets() {
		return visitorCountCaliOtherNewDiseaseCourseTickets;
	}

	public void setVisitorCountCaliOtherNewDiseaseCourseTickets(Long visitorCountCaliOtherNewDiseaseCourseTickets) {
		this.visitorCountCaliOtherNewDiseaseCourseTickets = visitorCountCaliOtherNewDiseaseCourseTickets;
	}

	public Long getSalesAmountCaliOtherNewDiseaseCourseTickets() {
		return salesAmountCaliOtherNewDiseaseCourseTickets;
	}

	public void setSalesAmountCaliOtherNewDiseaseCourseTickets(Long salesAmountCaliOtherNewDiseaseCourseTickets) {
		this.salesAmountCaliOtherNewDiseaseCourseTickets = salesAmountCaliOtherNewDiseaseCourseTickets;
	}

	public float getUnitPriceCaliOtherNewDiseaseCourseTickets() {
		return unitPriceCaliOtherNewDiseaseCourseTickets;
	}

	public void setUnitPriceCaliOtherNewDiseaseCourseTickets(float unitPriceCaliOtherNewDiseaseCourseTickets) {
		this.unitPriceCaliOtherNewDiseaseCourseTickets = unitPriceCaliOtherNewDiseaseCourseTickets;
	}

	public Long getVisitorCount() {
		return visitorCount;
	}

	public void setVisitorCount(Long visitorCount) {
		this.visitorCount = visitorCount;
	}

	public Long getSecondVisitorCount() {
		return secondVisitorCount;
	}

	public void setSecondVisitorCount(Long secondVisitorCount) {
		this.secondVisitorCount = secondVisitorCount;
	}

	public Long getThirdVisitorCount() {
		return thirdVisitorCount;
	}

	public void setThirdVisitorCount(Long thirdVisitorCount) {
		this.thirdVisitorCount = thirdVisitorCount;
	}

	public Long getFourthVisitorCount() {
		return fourthVisitorCount;
	}

	public void setFourthVisitorCount(Long fourthVisitorCount) {
		this.fourthVisitorCount = fourthVisitorCount;
	}

	public Long getFifthVisitorCount() {
		return fifthVisitorCount;
	}

	public void setFifthVisitorCount(Long fifthVisitorCount) {
		this.fifthVisitorCount = fifthVisitorCount;
	}

	public Long getSixthVisitorCount() {
		return sixthVisitorCount;
	}

	public void setSixthVisitorCount(Long sixthVisitorCount) {
		this.sixthVisitorCount = sixthVisitorCount;
	}

	public Long getSeventhVisitorCount() {
		return seventhVisitorCount;
	}

	public void setSeventhVisitorCount(Long seventhVisitorCount) {
		this.seventhVisitorCount = seventhVisitorCount;
	}

}