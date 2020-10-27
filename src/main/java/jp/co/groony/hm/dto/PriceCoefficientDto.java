/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author m.nishiki
 *
 */
@Bean(table="price_coefficient")
public class PriceCoefficientDto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8114843811405821345L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private String salesGroupingCd;
	/**
	 *
	 */
	private String salesGroupingName;
	/**
	 *
	 */
	private Integer unitPrice;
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
	private Integer dispOrder;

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
	 * @return salesGroupingCd
	 */
	@Column("sales_grouping_cd")
	public String getSalesGroupingCd() {
		return salesGroupingCd;
	}

	/**
	 * @param salesGroupingCd セットする salesGroupingCd
	 */
	public void setSalesGroupingCd(String salesGroupingCd) {
		this.salesGroupingCd = salesGroupingCd;
	}

	/**
	 * @return salesGroupingName
	 */
	@Column("sales_grouping_name")
	public String getSalesGroupingName() {
		return salesGroupingName;
	}

	/**
	 * @param salesGroupingName セットする salesGroupingName
	 */
	public void setSalesGroupingName(String salesGroupingName) {
		this.salesGroupingName = salesGroupingName;
	}

	/**
	 * @return unitPrice
	 */
	@Column("unit_price")
	public Integer getUnitPrice() {
		return unitPrice;
	}

	/**
	 * @param unitPrice セットする unitPrice
	 */
	public void setUnitPrice(Integer unitPrice) {
		this.unitPrice = unitPrice;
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
	 * @return dispOrder
	 */
	@Column("disp_order")
	public Integer getDispOrder() {
		return dispOrder;
	}

	/**
	 * @param dispOrder セットする dispOrder
	 */
	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
	}

}
