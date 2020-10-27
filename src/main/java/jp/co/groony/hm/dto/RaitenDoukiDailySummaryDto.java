/**
 *
 */
package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日別初回来店動機集計 Dto
 * @author a.satou
 *
 */
@Bean(table="raiten_douki_daily_summary")
public class RaitenDoukiDailySummaryDto {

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
	 * 営業日
	 */
	private String openDate;
	/**
	 * アイテム名
	 */
	private String itemName;
	/**
	 * 並び順
	 */
	private Integer dspOrder;
	/**
	 * 保険来院経路表示フラグ
	 */
	private Boolean insuranceRouteDispFlag;
	/**
	 * 自賠責来院経路表示フラグ
	 */
	private Boolean carInsuranceNewDispFlag;
	/**
	 * 来店客数[交通事故(自賠責)以外]
	 */
	private Long visitCountCaliOther;
	/**
	 * 来店客数[交通事故(自賠責)]
	 */
	private Long visitCountCali;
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

	//------ DB以外 -------
	/**
	 * 日別来店動機 来店客数[交通事故(自賠責)以外]
	 */
	private Long values;

	/**
	 * 日別来店動機 来店客数[交通事故(自賠責)]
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
	 * @return insuranceRouteDispFlag
	 */
	@Column("insurance_route_disp_flag")
	public Boolean getInsuranceRouteDispFlag() {
		return insuranceRouteDispFlag;
	}

	/**
	 * @param insuranceRouteDispFlag セットする insuranceRouteDispFlag
	 */
	public void setInsuranceRouteDispFlag(Boolean insuranceRouteDispFlag) {
		this.insuranceRouteDispFlag = insuranceRouteDispFlag;
	}

	/**
	 * @return carInsuranceNewDispFlag
	 */
	@Column("car_insurance_new_disp_flag")
	public Boolean getCarInsuranceNewDispFlag() {
		return carInsuranceNewDispFlag;
	}

	/**
	 * @param carInsuranceNewDispFlag セットする carInsuranceNewDispFlag
	 */
	public void setCarInsuranceNewDispFlag(Boolean carInsuranceNewDispFlag) {
		this.carInsuranceNewDispFlag = carInsuranceNewDispFlag;
	}

	/**
	 * @return visitCountCaliOther
	 */
	@Column("visit_count_cali_other")
	public Long getVisitCountCaliOther() {
		return visitCountCaliOther;
	}

	/**
	 * @param visitCountCaliOther セットする visitCountCaliOther
	 */
	public void setVisitCountCaliOther(Long visitCountCaliOther) {
		this.visitCountCaliOther = visitCountCaliOther;
	}

	/**
	 * @return visitCountCali
	 */
	@Column("visit_count_cali")
	public Long getVisitCountCali() {
		return visitCountCali;
	}

	/**
	 * @param visitCountCali セットする visitCountCali
	 */
	public void setVisitCountCali(Long visitCountCali) {
		this.visitCountCali = visitCountCali;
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
