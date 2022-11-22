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
@Bean(table="charge_tickets")
public class ChargeTicketsDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 4133469159856815714L;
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
	private String insuranceFlag;

	/**
	 * 商品金額（チケット販売金額）初期値
	 */
	private Integer initialGoodsPrice;
	/**
	 * 利用可能金額（チャージ(入金)金額）初期値
	 */
	private Integer initialAvailablePrice;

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
	 * @return insuranceFlag
	 */
	@Column("insurance_flag")
	public String getInsuranceFlag() {
		return insuranceFlag;
	}

	/**
	 * @param insuranceFlag セットする insuranceFlag
	 */
	public void setInsuranceFlag(String insuranceFlag) {
		this.insuranceFlag = insuranceFlag;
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
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return initialGoodsPrice
	 */
	@Column("initial_goods_price")
	public Integer getInitialGoodsPrice() {
		return initialGoodsPrice;
	}

	/**
	 * @param initialGoodsPrice セットする initialGoodsPrice
	 */
	public void setInitialGoodsPrice(Integer initialGoodsPrice) {
		this.initialGoodsPrice = initialGoodsPrice;
	}

	/**
	 * @return initialAvailablePrice
	 */
	@Column("initial_available_price")
	public Integer getInitialAvailablePrice() {
		return initialAvailablePrice;
	}

	/**
	 * @param initialAvailablePrice セットする initialAvailablePrice
	 */
	public void setInitialAvailablePrice(Integer initialAvailablePrice) {
		this.initialAvailablePrice = initialAvailablePrice;
	}

}
