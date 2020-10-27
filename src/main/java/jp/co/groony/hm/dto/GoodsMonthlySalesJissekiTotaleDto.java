/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="goods_monthly_sales_totale")
public class GoodsMonthlySalesJissekiTotaleDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -1309679120564195813L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer officeCd;
	/**
	 *
	 */
	private String gmtGoodsId;
	/**
	 *
	 */
	private String gmtMonth;
	/**
	 *
	 */
	private Integer gmtAmount;
	/**
	 *
	 */
	private Integer gmtSalePrice;
	/**
	 *
	 */
	private String gmtGoodsGroup;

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
	 * @return gmtGoodsId
	 */
	@Column("gmt_goods_id")
	public String getGmtGoodsId() {
		return gmtGoodsId;
	}

	/**
	 * @param gmtGoodsId セットする gmtGoodsId
	 */
	public void setGmtGoodsId(String gmtGoodsId) {
		this.gmtGoodsId = gmtGoodsId;
	}

	/**
	 * @return gmtMonth
	 */
	@Column("gmt_month")
	public String getGmtMonth() {
		return gmtMonth;
	}

	/**
	 * @param gmtMonth セットする gmtMonth
	 */
	public void setGmtMonth(String gmtMonth) {
		this.gmtMonth = gmtMonth;
	}

	/**
	 * @return gmtAmount
	 */
	@Column("gmt_amount")
	public Integer getGmtAmount() {
		return gmtAmount;
	}

	/**
	 * @param gmtAmount セットする gmtAmount
	 */
	public void setGmtAmount(Integer gmtAmount) {
		this.gmtAmount = gmtAmount;
	}

	/**
	 * @return gmtSalePrice
	 */
	@Column("gmt_sale_price")
	public Integer getGmtSalePrice() {
		return gmtSalePrice;
	}

	/**
	 * @param gmtSalePrice セットする gmtSalePrice
	 */
	public void setGmtSalePrice(Integer gmtSalePrice) {
		this.gmtSalePrice = gmtSalePrice;
	}

	/**
	 * @return gmtGoodsGroup
	 */
	@Column("gmt_goods_group")
	public String getGmtGoodsGroup() {
		return gmtGoodsGroup;
	}

	/**
	 * @param gmtGoodsGroup セットする gmtGoodsGroup
	 */
	public void setGmtGoodsGroup(String gmtGoodsGroup) {
		this.gmtGoodsGroup = gmtGoodsGroup;
	}

}
