/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.util.Date;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="goods_daily_sales_totale")
public class GoodsDailySalesJissekiTotaleDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -6942400458999592657L;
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
	private String gdtGoodsId;
	/**
	 *
	 */
	private Date gdtDate;
	/**
	 *
	 */
	private Integer gdtAmount;
	/**
	 *
	 */
	private Integer gdtSalePrice;
	/**
	 *
	 */
	private String gdtGoodsGroup;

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
	 * @return gdtGoodsId
	 */
	@Column("gdt_goods_id")
	public String getGdtGoodsId() {
		return gdtGoodsId;
	}

	/**
	 * @param gdtGoodsId セットする gdtGoodsId
	 */
	public void setGdtGoodsId(String gdtGoodsId) {
		this.gdtGoodsId = gdtGoodsId;
	}

	/**
	 * @return gdtDate
	 */
	@Column("gdt_date")
	public Date getGdtDate() {
		return gdtDate;
	}

	/**
	 * @param gdtDate セットする gdtDate
	 */
	public void setGdtDate(Date gdtDate) {
		this.gdtDate = gdtDate;
	}

	/**
	 * @return gdtAmount
	 */
	@Column("gdt_amount")
	public Integer getGdtAmount() {
		return gdtAmount;
	}

	/**
	 * @param gdtAmount セットする gdtAmount
	 */
	public void setGdtAmount(Integer gdtAmount) {
		this.gdtAmount = gdtAmount;
	}

	/**
	 * @return gdtSalePrice
	 */
	@Column("gdt_sale_price")
	public Integer getGdtSalePrice() {
		return gdtSalePrice;
	}

	/**
	 * @param gdtSalePrice セットする gdtSalePrice
	 */
	public void setGdtSalePrice(Integer gdtSalePrice) {
		this.gdtSalePrice = gdtSalePrice;
	}

	/**
	 * @return gdtGoodsGroup
	 */
	@Column("gdt_goods_group")
	public String getGdtGoodsGroup() {
		return gdtGoodsGroup;
	}

	/**
	 * @param gdtGoodsGroup セットする gdtGoodsGroup
	 */
	public void setGdtGoodsGroup(String gdtGoodsGroup) {
		this.gdtGoodsGroup = gdtGoodsGroup;
	}

}
