package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日別商品グループ社販売上集計DTO
 */
@Bean(table="sales_company_group_daily_summary")
public class SalesCompanyGroupDailySummaryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3156465204156732328L;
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
	 * 商品グループID
	 */
	private String goodsGroup;
	/**
	 * 商品グループ名
	 */
	private String sellGroupName;
	/**
	 * 商品グループ社販売上
	 */
	private Long sellGroupSales;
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
	private Timestamp timestamp;
	/**
	 * 商品グループ社販売上消費税
	 */
	private Integer sellGroupSalesTax;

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
	 * @return goodsGroup
	 */
	@Column("goods_group")
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroup セットする goodsGroup
	 */
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}

	/**
	 * @return sellGroupName
	 */
	@Column("sell_group_name")
	public String getSellGroupName() {
		return sellGroupName;
	}

	/**
	 * @param sellGroupName セットする sellGroupName
	 */
	public void setSellGroupName(String sellGroupName) {
		this.sellGroupName = sellGroupName;
	}

	/**
	 * @return sellGroupSales
	 */
	@Column("sell_group_sales")
	public Long getSellGroupSales() {
		return sellGroupSales;
	}

	/**
	 * @param sellGroupSales セットする sellGroupSales
	 */
	public void setSellGroupSales(Long sellGroupSales) {
		this.sellGroupSales = sellGroupSales;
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
	 * @return sellGroupSalesTax
	 */
	@Column("sell_group_sales_tax")
	public Integer getSellGroupSalesTax() {
		return sellGroupSalesTax;
	}

	/**
	 * @param sellGroupSalesTax セットする sellGroupSalesTax
	 */
	public void setSellGroupSalesTax(Integer sellGroupSalesTax) {
		this.sellGroupSalesTax = sellGroupSalesTax;
	}

}
