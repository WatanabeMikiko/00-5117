/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author a.satou
 *
 */
@Bean(table="raiten_douki_monthly_summary")
public class RaitenDoukiMonthlySummaryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8536784726044625840L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 汎用コード
	 */
	private String hanyouCd;
	/**
	 * アイテムコード
	 */
	private String itemCd;
	/**
	 * 営業月
	 */
	private String openMonth;
	/**
	 * アイテム名
	 */
	private String itemName;
	/**
	 * 並び順
	 */
	private Integer dspOrder;
	/**
	 * 新患数表示フラグ
	 */
	private boolean newPatientDispFlag;
	/**
	 * 自賠責新規表示フラグ
	 */
	private boolean carInsuranceNewDispFlag;
	/**
	 * 来店客数[新患]
	 */
	private Long visitCountNewDisease;
	/**
	 * 来店客数[交通事故(自賠責)][新患]
	 */
	private Long visitCountCaliOnewDisease;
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
	private Timestamp timeStamp;

	/**
	 * 保険経路 日別来店動機 来店客数[交通事故(自賠責)以外]
	 */
	private Long values;

	/**
	 * 自賠責来院経路 日別来店動機 来店客数[交通事故(自賠責)]
	 */
	private Long values2;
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
	 * @return hanyouCd
	 */
	@Column("hanyou_cd")
	public String getHanyouCd() {
		return hanyouCd;
	}

	/**
	 * @param hanyouCd セットする hanyouCd
	 */
	public void setHanyouCd(String hanyouCd) {
		this.hanyouCd = hanyouCd;
	}

	/**
	 * @return itemCd
	 */
	@Column("item_cd")
	public String getItemCd() {
		return itemCd;
	}

	/**
	 * @param itemCd セットする itemCd
	 */
	public void setItemCd(String itemCd) {
		this.itemCd = itemCd;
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
	 * @return itemName
	 */
	@Column("item_name")
	public String getItemName() {
		return itemName;
	}

	/**
	 * @param itemName セットする itemName
	 */
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	/**
	 * @return dspOrder
	 */
	@Column("dsp_order")
	public Integer getDspOrder() {
		return dspOrder;
	}

	/**
	 * @param dspOrder セットする dspOrder
	 */
	public void setDspOrder(Integer dspOrder) {
		this.dspOrder = dspOrder;
	}

	/**
	 * @return newPatientDispFlag
	 */
	@Column("new_patient_disp_flag")
	public boolean isNewPatientDispFlag() {
		return newPatientDispFlag;
	}

	/**
	 * @param newPatientDispFlag セットする newPatientDispFlag
	 */
	public void setNewPatientDispFlag(boolean newPatientDispFlag) {
		this.newPatientDispFlag = newPatientDispFlag;
	}

	/**
	 * @return carInsuranceNewDispFlag
	 */
	@Column("car_insurance_new_disp_flag")
	public boolean isCarInsuranceNewDispFlag() {
		return carInsuranceNewDispFlag;
	}

	/**
	 * @param carInsuranceNewDispFlag セットする carInsuranceNewDispFlag
	 */
	public void setCarInsuranceNewDispFlag(boolean carInsuranceNewDispFlag) {
		this.carInsuranceNewDispFlag = carInsuranceNewDispFlag;
	}

	/**
	 * @return visitCountNewDisease
	 */
	@Column("visit_count_new_disease")
	public Long getVisitCountNewDisease() {
		return visitCountNewDisease;
	}

	/**
	 * @param visitCountNewDisease セットする visitCountNewDisease
	 */
	public void setVisitCountNewDisease(Long visitCountNewDisease) {
		this.visitCountNewDisease = visitCountNewDisease;
	}

	/**
	 * @return visitCountCaliOnewDisease
	 */
	@Column("visit_count_cali_onew_disease")
	public Long getVisitCountCaliOnewDisease() {
		return visitCountCaliOnewDisease;
	}

	/**
	 * @param visitCountCaliOnewDisease セットする visitCountCaliOnewDisease
	 */
	public void setVisitCountCaliOnewDisease(Long visitCountCaliOnewDisease) {
		this.visitCountCaliOnewDisease = visitCountCaliOnewDisease;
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

	public Long getValues() {
		return values;
	}

	public void setValues(Long values) {
		this.values = values;
	}

	public Long getValues2() {
		return values2;
	}

	public void setValues2(Long values2) {
		this.values2 = values2;
	}

}
