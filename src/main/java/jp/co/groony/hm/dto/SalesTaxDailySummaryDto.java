package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日別商品グループ売上集計DTO
 */
@Bean(table="sales_tax_daily_summary")
public class SalesTaxDailySummaryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3930579499387709013L;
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
	 * 税率グループ
	 */
	private Float taxRate;
	/**
	 * 日/月別売上額
	 */
	private Long taxRateSales;
	/**
	 * 日/月別税金額
	 */
	private Long taxRateTax;
	/**
	 * 日/月別税抜税金額
	 */
	private Long taxRateNoTaxSales;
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
	@Column("tax_rate")
	public Float getTaxRate() {
		return taxRate;
	}

	/**
	 * @param goodsGroup セットする goodsGroup
	 */
	public void setTaxRate(Float taxRate) {
		this.taxRate = taxRate;
	}

	/**
	 * @return taxRateSales
	 */
	@Column("tax_rate_sales")
	public Long getTaxRateSales() {
		return taxRateSales;
	}

	/**
	 * @param taxRateSales セットする taxRateSales
	 */
	public void setTaxRateSales(Long taxRateSales) {
		this.taxRateSales = taxRateSales;
	}

	/**
	 * @return taxRateTax
	 */
	@Column("tax_rate_tax")
	public Long getTaxRateTax() {
		return taxRateTax;
	}

	/**
	 * @param taxRateTax セットする taxRateTax
	 */
	public void setTaxRateTax(Long taxRateTax) {
		this.taxRateTax = taxRateTax;
	}

	/**
	 * @return taxRateNoTaxSales
	 */
	@Column("tax_rate_no_tax_sales")
	public Long getTaxRateNoTaxSales() {
		return taxRateNoTaxSales;
	}

	/**
	 * @param taxRateNoTaxSales セットする taxRateNoTaxSales
	 */
	public void setTaxRateNoTaxSales(Long taxRateNoTaxSales) {
		this.taxRateNoTaxSales = taxRateNoTaxSales;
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

}
