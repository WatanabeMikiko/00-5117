/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * POS管理（会社単位）DTO
 * @author kakuta
 */
@Bean(table="pos_system_manage_company")
public class PosSystemManageCompanyDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3809375021798125996L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 会員ページ予約受付フラグ（true：有効、false：無効）
	 */
	private Boolean kaiinPageReservationFlag;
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
	private Timestamp timestamp;

	/**
	 * 社販フラグ（true：有効、false：無効）
	 */
	private Boolean companySalesFlag;

	/**
	 * コースチケットID入力有無
	 */
	private Boolean courseTicketsIdInputFlg;

	/**
	 * チャージチケットID入力有無
	 */
	private Boolean chargeTicketsIdInputFlg;

	/**
	 * クレジットカード消込使用有無
	 */
	private Boolean cardReconciliationFlag;

	/**
	 * 新商品金額適用年月日
	 */
	private Timestamp applyNewPriceDate;

	/**
	 * 新商品金額適用済フラグ（true：適用済、false：未適用）
	 */
	private boolean applyNewPriceFlag;

	/**
	 * 所属店舗顧客検索フラグ(true:利用する、false:利用しない)
	 */
	private boolean kokyakuOfficeSearchFlag;

	/**
	 * 施術担当者の指名設定。true：指名有り
	 */
	private Boolean reservationNominateFlg;

	/**
	 * 契約書機能有効フラグ（true:有効、false:無効）
	 */
	private boolean contractEnableFlg;

	/**
	 * 診療詳細使用有無（true:有効、false:無効）
	 */
	private boolean useMedicalDetailKbn;

	/**
	 * レシート印字内容区分
	 */
	private String receiptDetailKbn;

	/**
	 * 保険対象商品割引設定（true：割引可、false：割引不可）
	 */
	private Boolean insuranceDiscountFlg;

	/**
	 * 割引計算順序区分
	 */
	private Integer discountCalcPriorityKbn;

	/**
	 * コースチケット有効期限取扱設定フラグ
	 */
	private boolean courseTicketsTreatExpirationFlg;

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/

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
	 * @return kaiinPageReservationFlag
	 * @deprecated テーブルreservation_text_managementに移動したので未使用
	 */
	@Column("kaiin_page_reservation_flag")
	public Boolean getKaiinPageReservationFlag() {
		return kaiinPageReservationFlag;
	}

	/**
	 * @param kaiinPageReservationFlag セットする kaiinPageReservationFlag
	 * @deprecated テーブルreservation_text_managementに移動したので未使用
	 */
	public void setKaiinPageReservationFlag(Boolean kaiinPageReservationFlag) {
		this.kaiinPageReservationFlag = kaiinPageReservationFlag;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp updDate) {
		this.timestamp = updDate;
	}

	/**
	 * @return companySalesFlag
	 */
	@Column("company_sales_flag")
	public Boolean getCompanySalesFlag() {
		return companySalesFlag;
	}

	/**
	 * @param companySalesFlag セットする companySalesFlag
	 */
	public void setCompanySalesFlag(Boolean companySalesFlag) {
		this.companySalesFlag = companySalesFlag;
	}

	/**
	 * @return courseTicketsIdInputFlg
	 */
	public Boolean isCourseTicketsIdInputFlg() {
		return courseTicketsIdInputFlg;
	}

	/**
	 * @param courseTicketsIdInputFlg セットする courseTicketsIdInputFlg
	 */
	public void setCourseTicketsIdInputFlg(Boolean courseTicketsIdInputFlg) {
		this.courseTicketsIdInputFlg = courseTicketsIdInputFlg;
	}

	/**
	 * @return chargeTicketsIdInputFlg
	 */
	public Boolean isChargeTicketsIdInputFlg() {
		return chargeTicketsIdInputFlg;
	}

	/**
	 * @param chargeTicketsIdInputFlg セットする chargeTicketsIdInputFlg
	 */
	public void setChargeTicketsIdInputFlg(Boolean chargeTicketsIdInputFlg) {
		this.chargeTicketsIdInputFlg = chargeTicketsIdInputFlg;
	}

	/**
	 * @return cardReconciliationFlag
	 */
	public Boolean getCardReconciliationFlag() {
		return cardReconciliationFlag;
	}

	/**
	 * @param cardReconciliationFlag セットする cardReconciliationFlag
	 */
	public void setCardReconciliationFlag(Boolean cardReconciliationFlag) {
		this.cardReconciliationFlag = cardReconciliationFlag;
	}

	/**
	 * @param applyNewPriceDate セットする applyNewPriceDate
	 */
	public void setApplyNewPriceDate(Timestamp applyNewPriceDate) {
		this.applyNewPriceDate = applyNewPriceDate;
	}

	/**
	 * @return applyNewPriceDate
	 */
	@Column("apply_new_price_date")
	public Timestamp getApplyNewPriceDate() {
		return applyNewPriceDate;
	}

	/**
	 * @param applyNewPriceFlag セットする applyNewPriceFlag
	 */
	public void setApplyNewPriceFlag(boolean applyNewPriceFlag) {
		this.applyNewPriceFlag = applyNewPriceFlag;
	}

	/**
	 * @return applyNewPriceFlag
	 */
	@Column("apply_new_price_flag")
	public boolean getApplyNewPriceFlag() {
		return applyNewPriceFlag;
	}

	/**
	 * @param kokyakuOfficeSearchFlag セットする kokyakuOfficeSearchFlag
	 */
	public void setKokyakuOfficeSearchFlag(boolean kokyakuOfficeSearchFlag) {
		this.kokyakuOfficeSearchFlag = kokyakuOfficeSearchFlag;
	}

	/**
	 * @return kokyakuOfficeSearchFlag
	 */
	@Column("kokyaku_office_search_flag")
	public boolean isKokyakuOfficeSearchFlag() {
		return kokyakuOfficeSearchFlag;
	}

	/**
	 * @return reservationNominateFlg
	 */
	@Column("reservation_nominate_flg")
	public Boolean isReservationNominateFlg() {
		return reservationNominateFlg;
	}

	/**
	 * @param reservationNominateFlg セットする reservationNominateFlg
	 */
	public void setReservationNominateFlg(Boolean reservationNominateFlg) {
		this.reservationNominateFlg = reservationNominateFlg;
	}

	/**
	 * @return contractEnableFlg
	 */
	@Column("contract_enable_flg")
	public boolean isContractEnableFlg() {
		return contractEnableFlg;
	}

	/**
	 * @param contractEnableFlg セットする contractEnableFlg
	 */
	public void setContractEnableFlg(boolean contractEnableFlg) {
		this.contractEnableFlg = contractEnableFlg;
	}

	/**
	 * @return useMedicalDetailKbn
	 */
	@Column("use_medical_detail_kbn")
	public boolean isUseMedicalDetailKbn() {
		return useMedicalDetailKbn;
	}

	/**
	 * @param useMedicalDetailKbn セットする useMedicalDetailKbn
	 */
	public void setUseMedicalDetailKbn(boolean useMedicalDetailKbn) {
		this.useMedicalDetailKbn = useMedicalDetailKbn;
	}

	/**
	 * @return receiptDetailKbn
	 */
	@Column("receipt_detail_kbn")
	public String getReceiptDetailKbn() {
		return receiptDetailKbn;
	}

	/**
	 * @param receiptDetailKbn セットする receiptDetailKbn
	 */
	public void setReceiptDetailKbn(String receiptDetailKbn) {
		this.receiptDetailKbn = receiptDetailKbn;
	}

	/**
	 * @return insuranceDiscountFlg
	 */
	@Column("insurance_discount_flg")
	public boolean isInsuranceDiscountFlg() {
		return insuranceDiscountFlg;
	}

	/**
	 * @param insuranceDiscountFlg セットする insuranceDiscountFlg
	 */
	public void setInsuranceDiscountFlg(boolean insuranceDiscountFlg) {
		this.insuranceDiscountFlg = insuranceDiscountFlg;
	}

	/**
	 * @return discountCalcPriorityKbn
	 */
	public Integer getDiscountCalcPriorityKbn() {
		return discountCalcPriorityKbn;
	}

	/**
	 * @param discountCalcPriorityKbn セットする discountCalcPriorityKbn
	 */
	public void setDiscountCalcPriorityKbn(Integer discountCalcPriorityKbn) {
		this.discountCalcPriorityKbn = discountCalcPriorityKbn;
	}

	/**
	 * @param courseTicketsTreatExpirationFlg
	 */
	@Column("course_tickets_treat_expiration_flg")
	public boolean isCourseTicketsTreatExpirationFlg() {
		return courseTicketsTreatExpirationFlg;
	}

	/**
	 * @param courseTicketsTreatExpirationFlg セットする courseTicketsTreatExpirationFlg
	 */
	public void setCourseTicketsTreatExpirationFlg(boolean courseTicketsTreatExpirationFlg) {
		this.courseTicketsTreatExpirationFlg = courseTicketsTreatExpirationFlg;
	}

}
