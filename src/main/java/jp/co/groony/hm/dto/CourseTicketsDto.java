/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="course_tickets")
public class CourseTicketsDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -138547429872768365L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private String goodsId;
	/**
	 *
	 */
	private Integer limitDays;
	/**
	 *
	 */
	private Integer totalRound;
	/**
	 *
	 */
	private Timestamp totalWorkingMins;
	/**
	 *
	 */
	private Integer totalAvailablePrice;
	/**
	 *
	 */
	private String regUser;
	/**
	 *
	 */
	private Timestamp regDate;
	/**
	 *
	 */
	private String updUser;
	/**
	 *
	 */
	private Timestamp timestamp;

	/**
	 *
	 */
	private Integer goodsEquipmentSettingFlg;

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
	 * @return goodsId
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId セットする goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * @return limitDays
	 */
	@Column("limit_days")
	public Integer getLimitDays() {
		return limitDays;
	}

	/**
	 * @param limitDays セットする limitDays
	 */
	public void setLimitDays(Integer limitDays) {
		this.limitDays = limitDays;
	}

	/**
	 * @return totalRound
	 */
	@Column("total_round")
	public Integer getTotalRound() {
		return totalRound;
	}

	/**
	 * @param totalRound セットする totalRound
	 */
	public void setTotalRound(Integer totalRound) {
		this.totalRound = totalRound;
	}

	/**
	 * @return totalWorkingMins
	 */
	@Column("total_working_mins")
	public Timestamp getTotalWorkingMins() {
		return totalWorkingMins;
	}

	/**
	 * @param totalWorkingMins セットする totalWorkingMins
	 */
	public void setTotalWorkingMins(Timestamp totalWorkingMins) {
		this.totalWorkingMins = totalWorkingMins;
	}

	/**
	 * @return totalAvailablePrice
	 */
	@Column("total_available_price")
	public Integer getTotalAvailablePrice() {
		return totalAvailablePrice;
	}

	/**
	 * @param totalAvailablePrice セットする totalAvailablePrice
	 */
	public void setTotalAvailablePrice(Integer totalAvailablePrice) {
		this.totalAvailablePrice = totalAvailablePrice;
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

	/**
	 * @return goodsEquipmentSettingFlg
	 */
	@Column("goods_equipment_setting_flg")
	public Integer getGoodsEquipmentSettingFlg() {
		return goodsEquipmentSettingFlg;
	}

	/**
	 * @param goodsEquipmentSettingFlg セットする goodsEquipmentSettingFlg
	 */
	public void setGoodsEquipmentSettingFlg(Integer goodsEquipmentSettingFlg) {
		this.goodsEquipmentSettingFlg = goodsEquipmentSettingFlg;
	}


}
