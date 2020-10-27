/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日別売上集計2 Dto
 * @author a.satou
 *
 */
@Bean(table="sales_daily_summary_second")
public class SalesDailySummarySecondDto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5523546458262447280L;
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
	 * 売上金額[自由]
	 */
	private Long salesAmountFree;
	/**
	 * 売上金額[保険]
	 */
	private Long salesAmountInsurance;
	/**
	 * 売上金額[交通事故(自賠責)]
	 */
	private Long salesAmountCali;
	/**
	 * 売上金額[交通事故(自賠責)以外]
	 */
	private Long salesAmountCaliOther;
	/**
	 * 売上金額[労災]
	 */
	private Long salesAmountWorkersAccident;
	/**
	 * 技術売上金額[自由][現金]
	 */
	private Long techSalesAmountFreeCash;
	/**
	 * 技術売上金額[自由][クレジット]
	 */
	private Long techSalesAmountFreeCredit;
	/**
	 * 店販売上金額[自由][現金]
	 */
	private Long storeSellSalesAmountFreeCash;
	/**
	 * 店販売上金額[自由][クレジット]
	 */
	private Long storeSellSalesAmountFreeCredit;
	/**
	 * 来店客数[保険]
	 */
	private Long visitorCountInsurance;
	/**
	 * 来店客数[自由]
	 */
	private Long visitorCountFree;
	/**
	 * 来店客数[交通事故(自賠責)
	 */
	private Long visitorCountCali;
	/**
	 * 来店客数[労災]
	 */
	private Long visitorCountWorkersAccident;
	/**
	 * 来店客数[交通事故(自賠責)以外]
	 */
	private Long visitorCountCaliOther;
	/**
	 * 売上金額[新患][コースチケット購入][現金]
	 */
	private Long salesAmountNewDiseaseCourseTicketsCash;
	/**
	 * 売上金額[再診][コースチケット購入][現金]
	 */
	private Long salesAmountRepeatedCourseTicketsCash;
	/**
	 * 売上金額[再来][コースチケット購入][現金]
	 */
	private Long salesAmountAgainCourseTicketsCash;
	/**
	 * 売上金額[新患][コースチケット購入][クレジット]
	 */
	private Long salesAmountNewDiseaseCourseTicketsCredit;
	/**
	 * 売上金額[再診][コースチケット購入][クレジット]
	 */
	private Long salesAmountRepeatedCourseTicketsCredit;
	/**
	 * 売上金額[再来][コースチケット購入][クレジット]
	 */
	private Long salesAmountAgainCourseTicketsCredit;
	/**
	 * 売上金額[交通事故(自賠責)以外][新患][コースチケット購入]
	 */
	private Long salesAmountCaliOtherNewDiseaseCourseTickets;
	/**
	 * 来店客数[交通事故(自賠責)以外][新患][コースチケット購入]
	 */
	private Long visitorCountCaliOtherNewDiseaseCourseTickets;
	/**
	 * 来店客数[交通事故(自賠責)][新患]
	 */
	private Long visitorCountCaliNewDisease;
	/**
	 * 来店客数[交通事故(自賠責)以外][新患]
	 */
	private Long visitorCountCaliOtherNewDisease;
	/**
	 * 来店客数[新患][AM]
	 */
	private Long visitorCountNewDiseaseAm;
	/**
	 * 来店客数[新患][PM]
	 */
	private Long visitorCountNewDiseasePm;
	/**
	 * 来店客数[新患]
	 */
	private Long visitorCountNewDisease;
	/**
	 * 来店客数[再診・再来]
	 */
	private Long visitorCountRepeatedAgain;
	/**
	 * 来店客数[交通事故(自賠責)・労災]
	 */
	private Long visitorCountCaliWorkersAccident;
	/**
	 * 来店客数[交通事故(自賠責)・労災][新患]
	 */
	private Long visitorCountCaliWorkersAccidentNewDisease;
	/**
	 * 来店客数[交通事故(自賠責)・労災][再診・再来]
	 */
	private Long visitorCountCaliWorkersAccidentRepeatedAgain;
	/**
	 * 来店客数[ユニーク]
	 */
	private Long visitorCountUnique;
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
	 * @return salesAmountFree
	 */
	@Column("sales_amount_free")
	public Long getSalesAmountFree() {
		return salesAmountFree;
	}

	/**
	 * @param salesAmountFree セットする salesAmountFree
	 */
	public void setSalesAmountFree(Long salesAmountFree) {
		this.salesAmountFree = salesAmountFree;
	}

	/**
	 * @return salesAmountInsurance
	 */
	@Column("sales_amount_insurance")
	public Long getSalesAmountInsurance() {
		return salesAmountInsurance;
	}

	/**
	 * @param salesAmountInsurance セットする salesAmountInsurance
	 */
	public void setSalesAmountInsurance(Long salesAmountInsurance) {
		this.salesAmountInsurance = salesAmountInsurance;
	}

	/**
	 * @return salesAmountCali
	 */
	@Column("sales_amount_cali")
	public Long getSalesAmountCali() {
		return salesAmountCali;
	}

	/**
	 * @param salesAmountCali セットする salesAmountCali
	 */
	public void setSalesAmountCali(Long salesAmountCali) {
		this.salesAmountCali = salesAmountCali;
	}

	/**
	 * @return salesAmountCaliOther
	 */
	@Column("sales_amount_cali_other")
	public Long getSalesAmountCaliOther() {
		return salesAmountCaliOther;
	}

	/**
	 * @param salesAmountCaliOther セットする salesAmountCaliOther
	 */
	public void setSalesAmountCaliOther(Long salesAmountCaliOther) {
		this.salesAmountCaliOther = salesAmountCaliOther;
	}

	/**
	 * @return salesAmountWorkersAccident
	 */
	@Column("sales_amount_workers_accident")
	public Long getSalesAmountWorkersAccident() {
		return salesAmountWorkersAccident;
	}

	/**
	 * @param salesAmountWorkersAccident セットする salesAmountWorkersAccident
	 */
	public void setSalesAmountWorkersAccident(Long salesAmountWorkersAccident) {
		this.salesAmountWorkersAccident = salesAmountWorkersAccident;
	}

	/**
	 * @return techSalesAmountFreeCash
	 */
	@Column("tech_sales_amount_free_cash")
	public Long getTechSalesAmountFreeCash() {
		return techSalesAmountFreeCash;
	}

	/**
	 * @param techSalesAmountFreeCash セットする techSalesAmountFreeCash
	 */
	public void setTechSalesAmountFreeCash(Long techSalesAmountFreeCash) {
		this.techSalesAmountFreeCash = techSalesAmountFreeCash;
	}

	/**
	 * @return techSalesAmountFreeCredit
	 */
	@Column("tech_sales_amount_free_credit")
	public Long getTechSalesAmountFreeCredit() {
		return techSalesAmountFreeCredit;
	}

	/**
	 * @param techSalesAmountFreeCredit セットする techSalesAmountFreeCredit
	 */
	public void setTechSalesAmountFreeCredit(Long techSalesAmountFreeCredit) {
		this.techSalesAmountFreeCredit = techSalesAmountFreeCredit;
	}

	/**
	 * @return storeSellSalesAmountFreeCash
	 */
	@Column("store_sell_sales_amount_free_cash")
	public Long getStoreSellSalesAmountFreeCash() {
		return storeSellSalesAmountFreeCash;
	}

	/**
	 * @param storeSellSalesAmountFreeCash セットする storeSellSalesAmountFreeCash
	 */
	public void setStoreSellSalesAmountFreeCash(Long storeSellSalesAmountFreeCash) {
		this.storeSellSalesAmountFreeCash = storeSellSalesAmountFreeCash;
	}

	/**
	 * @return storeSellSalesAmountFreeCredit
	 */
	@Column("store_sell_sales_amount_free_credit")
	public Long getStoreSellSalesAmountFreeCredit() {
		return storeSellSalesAmountFreeCredit;
	}

	/**
	 * @param storeSellSalesAmountFreeCredit セットする storeSellSalesAmountFreeCredit
	 */
	public void setStoreSellSalesAmountFreeCredit(Long storeSellSalesAmountFreeCredit) {
		this.storeSellSalesAmountFreeCredit = storeSellSalesAmountFreeCredit;
	}

	/**
	 * @return visitorCountInsurance
	 */
	@Column("visitor_count_insurance")
	public Long getVisitorCountInsurance() {
		return visitorCountInsurance;
	}

	/**
	 * @param visitorCountInsurance セットする visitorCountInsurance
	 */
	public void setVisitorCountInsurance(Long visitorCountInsurance) {
		this.visitorCountInsurance = visitorCountInsurance;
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
	 * @return visitorCountWorkersAccident
	 */
	@Column("visitor_count_workers_accident")
	public Long getVisitorCountWorkersAccident() {
		return visitorCountWorkersAccident;
	}

	/**
	 * @param visitorCountWorkersAccident セットする visitorCountWorkersAccident
	 */
	public void setVisitorCountWorkersAccident(Long visitorCountWorkersAccident) {
		this.visitorCountWorkersAccident = visitorCountWorkersAccident;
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
	 * @return salesAmountNewDiseaseCourseTicketsCash
	 */
	@Column("sales_amount_new_disease_course_tickets_cash")
	public Long getSalesAmountNewDiseaseCourseTicketsCash() {
		return salesAmountNewDiseaseCourseTicketsCash;
	}

	/**
	 * @param salesAmountNewDiseaseCourseTicketsCash セットする salesAmountNewDiseaseCourseTicketsCash
	 */
	public void setSalesAmountNewDiseaseCourseTicketsCash(Long salesAmountNewDiseaseCourseTicketsCash) {
		this.salesAmountNewDiseaseCourseTicketsCash = salesAmountNewDiseaseCourseTicketsCash;
	}

	/**
	 * @return salesAmountRepeatedCourseTicketsCash
	 */
	@Column("sales_amount_repeated_course_tickets_cash")
	public Long getSalesAmountRepeatedCourseTicketsCash() {
		return salesAmountRepeatedCourseTicketsCash;
	}

	/**
	 * @param salesAmountRepeatedCourseTicketsCash セットする salesAmountRepeatedCourseTicketsCash
	 */
	public void setSalesAmountRepeatedCourseTicketsCash(Long salesAmountRepeatedCourseTicketsCash) {
		this.salesAmountRepeatedCourseTicketsCash = salesAmountRepeatedCourseTicketsCash;
	}

	/**
	 * @return salesAmountAgainCourseTicketsCash
	 */
	@Column("sales_amount_again_course_tickets_cash")
	public Long getSalesAmountAgainCourseTicketsCash() {
		return salesAmountAgainCourseTicketsCash;
	}

	/**
	 * @param salesAmountAgainCourseTicketsCash セットする salesAmountAgainCourseTicketsCash
	 */
	public void setSalesAmountAgainCourseTicketsCash(Long salesAmountAgainCourseTicketsCash) {
		this.salesAmountAgainCourseTicketsCash = salesAmountAgainCourseTicketsCash;
	}

	/**
	 * @return salesAmountNewDiseaseCourseTicketsCredit
	 */
	@Column("sales_amount_new_disease_course_tickets_credit")
	public Long getSalesAmountNewDiseaseCourseTicketsCredit() {
		return salesAmountNewDiseaseCourseTicketsCredit;
	}

	/**
	 * @param salesAmountNewDiseaseCourseTicketsCredit セットする salesAmountNewDiseaseCourseTicketsCredit
	 */
	public void setSalesAmountNewDiseaseCourseTicketsCredit(Long salesAmountNewDiseaseCourseTicketsCredit) {
		this.salesAmountNewDiseaseCourseTicketsCredit = salesAmountNewDiseaseCourseTicketsCredit;
	}

	/**
	 * @return salesAmountRepeatedCourseTicketsCredit
	 */
	@Column("sales_amount_repeated_course_tickets_credit")
	public Long getSalesAmountRepeatedCourseTicketsCredit() {
		return salesAmountRepeatedCourseTicketsCredit;
	}

	/**
	 * @param salesAmountRepeatedCourseTicketsCredit セットする salesAmountRepeatedCourseTicketsCredit
	 */
	public void setSalesAmountRepeatedCourseTicketsCredit(Long salesAmountRepeatedCourseTicketsCredit) {
		this.salesAmountRepeatedCourseTicketsCredit = salesAmountRepeatedCourseTicketsCredit;
	}

	/**
	 * @return salesAmountAgainCourseTicketsCredit
	 */
	@Column("sales_amount_again_course_tickets_credit")
	public Long getSalesAmountAgainCourseTicketsCredit() {
		return salesAmountAgainCourseTicketsCredit;
	}

	/**
	 * @param salesAmountAgainCourseTicketsCredit セットする salesAmountAgainCourseTicketsCredit
	 */
	public void setSalesAmountAgainCourseTicketsCredit(Long salesAmountAgainCourseTicketsCredit) {
		this.salesAmountAgainCourseTicketsCredit = salesAmountAgainCourseTicketsCredit;
	}

	/**
	 * @return salesAmountCaliOtherNewDiseaseCourseTickets
	 */
	@Column("sales_amount_cali_other_new_disease_course_tickets")
	public Long getSalesAmountCaliOtherNewDiseaseCourseTickets() {
		return salesAmountCaliOtherNewDiseaseCourseTickets;
	}

	/**
	 * @param salesAmountCaliOtherNewDiseaseCourseTickets セットする salesAmountCaliOtherNewDiseaseCourseTickets
	 */
	public void setSalesAmountCaliOtherNewDiseaseCourseTickets(Long salesAmountCaliOtherNewDiseaseCourseTickets) {
		this.salesAmountCaliOtherNewDiseaseCourseTickets = salesAmountCaliOtherNewDiseaseCourseTickets;
	}

	/**
	 * @return visitorCountCaliOtherNewDiseaseCourseTickets
	 */
	@Column("visitor_count_cali_other_new_disease_course_tickets")
	public Long getVisitorCountCaliOtherNewDiseaseCourseTickets() {
		return visitorCountCaliOtherNewDiseaseCourseTickets;
	}

	/**
	 * @param visitorCountCaliOtherNewDiseaseCourseTickets セットする visitorCountCaliOtherNewDiseaseCourseTickets
	 */
	public void setVisitorCountCaliOtherNewDiseaseCourseTickets(Long visitorCountCaliOtherNewDiseaseCourseTickets) {
		this.visitorCountCaliOtherNewDiseaseCourseTickets = visitorCountCaliOtherNewDiseaseCourseTickets;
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
	 * @return visitorCountCaliOtherNewDisease
	 */
	@Column("visitor_count_cali_other_new_disease")
	public Long getVisitorCountCaliOtherNewDisease() {
		return visitorCountCaliOtherNewDisease;
	}

	/**
	 * @param visitorCountCaliOtherNewDisease セットする visitorCountCaliOtherNewDisease
	 */
	public void setVisitorCountCaliOtherNewDisease(Long visitorCountCaliOtherNewDisease) {
		this.visitorCountCaliOtherNewDisease = visitorCountCaliOtherNewDisease;
	}

	/**
	 * @return visitorCountNewDiseaseAm
	 */
	@Column("visitor_count_new_disease_am")
	public Long getVisitorCountNewDiseaseAm() {
		return visitorCountNewDiseaseAm;
	}

	/**
	 * @param visitorCountNewDiseaseAm セットする visitorCountNewDiseaseAm
	 */
	public void setVisitorCountNewDiseaseAm(Long visitorCountNewDiseaseAm) {
		this.visitorCountNewDiseaseAm = visitorCountNewDiseaseAm;
	}

	/**
	 * @return visitorCountNewDiseasePm
	 */
	@Column("visitor_count_new_disease_pm")
	public Long getVisitorCountNewDiseasePm() {
		return visitorCountNewDiseasePm;
	}

	/**
	 * @param visitorCountNewDiseasePm セットする visitorCountNewDiseasePm
	 */
	public void setVisitorCountNewDiseasePm(Long visitorCountNewDiseasePm) {
		this.visitorCountNewDiseasePm = visitorCountNewDiseasePm;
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
	 * @return visitorCountCaliWorkersAccident
	 */
	@Column("visitor_count_cali_workers_accident")
	public Long getVisitorCountCaliWorkersAccident() {
		return visitorCountCaliWorkersAccident;
	}

	/**
	 * @param visitorCountCaliWorkersAccident セットする visitorCountCaliWorkersAccident
	 */
	public void setVisitorCountCaliWorkersAccident(Long visitorCountCaliWorkersAccident) {
		this.visitorCountCaliWorkersAccident = visitorCountCaliWorkersAccident;
	}

	/**
	 * @return visitorCountCaliWorkersAccidentNewDisease
	 */
	@Column("visitor_count_cali_workers_accident_new_disease")
	public Long getVisitorCountCaliWorkersAccidentNewDisease() {
		return visitorCountCaliWorkersAccidentNewDisease;
	}

	/**
	 * @param visitorCountCaliWorkersAccidentNewDisease セットする visitorCountCaliWorkersAccidentNewDisease
	 */
	public void setVisitorCountCaliWorkersAccidentNewDisease(Long visitorCountCaliWorkersAccidentNewDisease) {
		this.visitorCountCaliWorkersAccidentNewDisease = visitorCountCaliWorkersAccidentNewDisease;
	}

	/**
	 * @return visitorCountCaliWorkersAccidentRepeatedAgain
	 */
	@Column("visitor_count_cali_workers_accident_repeated_again")
	public Long getVisitorCountCaliWorkersAccidentRepeatedAgain() {
		return visitorCountCaliWorkersAccidentRepeatedAgain;
	}

	/**
	 * @param visitorCountCaliWorkersAccidentRepeatedAgain セットする visitorCountCaliWorkersAccidentRepeatedAgain
	 */
	public void setVisitorCountCaliWorkersAccidentRepeatedAgain(Long visitorCountCaliWorkersAccidentRepeatedAgain) {
		this.visitorCountCaliWorkersAccidentRepeatedAgain = visitorCountCaliWorkersAccidentRepeatedAgain;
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

}
