/**
 *
 */
package jp.co.groony.hm.dto;

import java.math.BigDecimal;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日別担当別売上集計2
 * @author a.satou
 *
 */
@Bean(table="sales_staff_daily_summary_second")
public class SalesStaffDailySummarySecondDto {

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 営業日
	 */
	private String openDate;
	/**
	 * 施術担当者ID
	 */
	private String haUserId;
	/**
	 * 来店客数[ユニーク]
	 */
	private Long visitorCountUnique;
	/**
	 * 来店客数[新患]
	 */
	private Long visitorCountNewDisease;
	/**
	 * 来店客数[再診・再来]
	 */
	private Long visitorCountRepeatedAgain;
	/**
	 * 来店客数[新患][コースチケット購入]
	 */
	private Long visitorCountNewDiseaseCourseTickets;
	/**
	 * 来店客数[新患][コースチケット購入][MAX]
	 */
	private Long visitorCountNewDiseaseCourseTicketsMax;
	/**
	 * 2回目数[新患]
	 */
	private Long secondCountNewDisease;
	/**
	 * 2回目数[再診・再来]
	 */
	private Long secondCountRepeatedAgain;
	/**
	 * 来店客数[男性]
	 */
	private Long visitorCountMale;
	/**
	 * 来店客数[女性]
	 */
	private Long visitorCountFemale;
	/**
	 * 治療時間
	 */
	private Long treatmentTime;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日付
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日付
	 */
	private Timestamp timeStamp;

	//------- 計算用 -------
	/**
	 * 院内回数券ＭＡＸ購入率
	 */
	private BigDecimal visitorCountNewDiseaseCourseTicketsMaxRate_Tantou;

	/**
	 * 新規２回目リピート率（院）
	 */
	private BigDecimal newSecondRepeatRate_Tantou;

	/**
	 * 再患２回目リピート率（院）
	 */
	private BigDecimal secondRepeatRate_Tantou;

	/**
	 * 来店客数[男性]
	 */
	private BigDecimal visitorCountMaleRate;
	/**
	 * 来店客数[女性]
	 */
	private BigDecimal visitorCountFemaleRate;

	/**
	 * 施術担当者ID
	 */
	private String haUserName;

	/**
	 * 院内回数券ＭＡＸ購入率 合計値用
	 */
	private BigDecimal maxValues;

	/**
	 * 新規２回目リピート率（院）合計値用
	 */
	private BigDecimal repeatValues;

	/**
	 * 男性比率合計値用
	 */
	private BigDecimal maleValues;

	/**
	 * 女性比率合計値用
	 */
	private BigDecimal femaleValues;

	/**
	 * 再患２回目リピート率（院）合計値用
	 */
	private BigDecimal repeatAgainValues;

	/**
	 * 治療時間合計値用
	 */
	private Long treatmentTimeValues;

	/**
	 * 来店客数[男性]計算用
	 */
	private BigDecimal visitorCountMale_staff;

	/**
	 * 来店客数[女性]計算用
	 */
	private BigDecimal visitorCountFemale_staff;

	/**
	 * 再患２回目リピート率（院）
	 */
	private BigDecimal secondRepeatRate_staff;

	/**
	 * 新規２回目リピート率（院）
	 */
	private BigDecimal newSecondRepeatRate_staff;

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
	 * @return openDate
	 */
	@Column("open_date")
	public String getOpenDate() {
		return openDate;
	}

	/**
	 * @param openDate セットする openDate
	 */
	public void setOpenDate(String openDate) {
		this.openDate = openDate;
	}

	/**
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId セットする haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return visitorCountUnique
	 */
	@Column("visitor_count_unique")
	public Long getVisitorCountUnique() {
		return visitorCountUnique;
	}

	/**
	 * @param visitorCountUnique セットする visitorCountUnique
	 */
	public void setVisitorCountUnique(Long visitorCountUnique) {
		this.visitorCountUnique = visitorCountUnique;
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
	 * @return visitorCountNewDiseaseCourseTicketsMax
	 */
	@Column("visitor_count_new_disease_course_tickets_max")
	public Long getVisitorCountNewDiseaseCourseTicketsMax() {
		return visitorCountNewDiseaseCourseTicketsMax;
	}

	/**
	 * @param visitorCountNewDiseaseCourseTicketsMax セットする visitorCountNewDiseaseCourseTicketsMax
	 */
	public void setVisitorCountNewDiseaseCourseTicketsMax(Long visitorCountNewDiseaseCourseTicketsMax) {
		this.visitorCountNewDiseaseCourseTicketsMax = visitorCountNewDiseaseCourseTicketsMax;
	}

	/**
	 * @return secondCountNewDisease
	 */
	@Column("second_count_new_disease")
	public Long getSecondCountNewDisease() {
		return secondCountNewDisease;
	}

	/**
	 * @param secondCountNewDisease セットする secondCountNewDisease
	 */
	public void setSecondCountNewDisease(Long secondCountNewDisease) {
		this.secondCountNewDisease = secondCountNewDisease;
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
	 * @return visitorCountMale
	 */
	@Column("visitor_count_male")
	public Long getVisitorCountMale() {
		return visitorCountMale;
	}

	/**
	 * @param visitorCountMale セットする visitorCountMale
	 */
	public void setVisitorCountMale(Long visitorCountMale) {
		this.visitorCountMale = visitorCountMale;
	}

	/**
	 * @return visitorCountFemale
	 */
	@Column("visitor_count_female")
	public Long getVisitorCountFemale() {
		return visitorCountFemale;
	}

	/**
	 * @param visitorCountFemale セットする visitorCountFemale
	 */
	public void setVisitorCountFemale(Long visitorCountFemale) {
		this.visitorCountFemale = visitorCountFemale;
	}

	/**
	 * @return treatmentTime
	 */
	@Column("treatment_time")
	public Long getTreatmentTime() {
		return treatmentTime;
	}

	/**
	 * @param treatmentTime セットする treatmentTime
	 */
	public void setTreatmentTime(Long treatmentTime) {
		this.treatmentTime = treatmentTime;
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
	 * @return timeStamp
	 */
	@Column("upd_date")
	public Timestamp getTimeStamp() {
		return timeStamp;
	}

	/**
	 * @param timeStamp セットする timeStamp
	 */
	public void setTimeStamp(Timestamp timeStamp) {
		this.timeStamp = timeStamp;
	}

	public BigDecimal getVisitorCountNewDiseaseCourseTicketsMaxRate_Tantou() {
		return visitorCountNewDiseaseCourseTicketsMaxRate_Tantou;
	}

	public void setVisitorCountNewDiseaseCourseTicketsMaxRate_Tantou(
			BigDecimal visitorCountNewDiseaseCourseTicketsMaxRate_Tantou) {
		this.visitorCountNewDiseaseCourseTicketsMaxRate_Tantou = visitorCountNewDiseaseCourseTicketsMaxRate_Tantou;
	}

	public BigDecimal getNewSecondRepeatRate_Tantou() {
		return newSecondRepeatRate_Tantou;
	}

	public void setNewSecondRepeatRate_Tantou(BigDecimal newSecondRepeatRate_Tantou) {
		this.newSecondRepeatRate_Tantou = newSecondRepeatRate_Tantou;
	}

	public BigDecimal getSecondRepeatRate_Tantou() {
		return secondRepeatRate_Tantou;
	}

	public void setSecondRepeatRate_Tantou(BigDecimal secondRepeatRate_Tantou) {
		this.secondRepeatRate_Tantou = secondRepeatRate_Tantou;
	}

	public BigDecimal getVisitorCountMaleRate() {
		return visitorCountMaleRate;
	}

	public void setVisitorCountMaleRate(BigDecimal visitorCountMaleRate) {
		this.visitorCountMaleRate = visitorCountMaleRate;
	}

	public BigDecimal getVisitorCountFemaleRate() {
		return visitorCountFemaleRate;
	}

	public void setVisitorCountFemaleRate(BigDecimal visitorCountFemaleRate) {
		this.visitorCountFemaleRate = visitorCountFemaleRate;
	}

	public String getHaUserName() {
		return haUserName;
	}

	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	public BigDecimal getMaxValues() {
		return maxValues;
	}

	public void setMaxValues(BigDecimal maxValues) {
		this.maxValues = maxValues;
	}

	public BigDecimal getRepeatValues() {
		return repeatValues;
	}

	public void setRepeatValues(BigDecimal repeatValues) {
		this.repeatValues = repeatValues;
	}

	public BigDecimal getMaleValues() {
		return maleValues;
	}

	public void setMaleValues(BigDecimal maleValues) {
		this.maleValues = maleValues;
	}

	public BigDecimal getFemaleValues() {
		return femaleValues;
	}

	public void setFemaleValues(BigDecimal femaleValues) {
		this.femaleValues = femaleValues;
	}

	public BigDecimal getRepeatAgainValues() {
		return repeatAgainValues;
	}

	public void setRepeatAgainValues(BigDecimal repeatAgainValues) {
		this.repeatAgainValues = repeatAgainValues;
	}

	public Long getTreatmentTimeValues() {
		return treatmentTimeValues;
	}

	public void setTreatmentTimeValues(Long treatmentTimeValues) {
		this.treatmentTimeValues = treatmentTimeValues;
	}

	public BigDecimal getVisitorCountMale_staff() {
		return visitorCountMale_staff;
	}

	public void setVisitorCountMale_staff(BigDecimal visitorCountMale_staff) {
		this.visitorCountMale_staff = visitorCountMale_staff;
	}

	public BigDecimal getVisitorCountFemale_staff() {
		return visitorCountFemale_staff;
	}

	public void setVisitorCountFemale_staff(BigDecimal visitorCountFemale_staff) {
		this.visitorCountFemale_staff = visitorCountFemale_staff;
	}

	public BigDecimal getSecondRepeatRate_staff() {
		return secondRepeatRate_staff;
	}

	public void setSecondRepeatRate_staff(BigDecimal secondRepeatRate_staff) {
		this.secondRepeatRate_staff = secondRepeatRate_staff;
	}

	public BigDecimal getNewSecondRepeatRate_staff() {
		return newSecondRepeatRate_staff;
	}

	public void setNewSecondRepeatRate_staff(BigDecimal newSecondRepeatRate_staff) {
		this.newSecondRepeatRate_staff = newSecondRepeatRate_staff;
	}

}
