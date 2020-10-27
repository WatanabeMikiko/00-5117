/**
 * 
 */
package jp.co.groony.hm.dto;

import java.sql.Date;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 売上消費税移行バッチパラメータDTO
 * @author kakuta
 */
@Bean(table="sales_tax_create_param")
public class SalesTaxCreateParamDto {

	/**
	 * パラメータNO(主キー)
	 */
	private Integer paramNo;
	/**
	 * 会社コード(NULL:会社指定無し)
	 */
	private Integer companyCd;
	/**
	 * 店舗コード(NULL:店舗指定無し)
	 */
	private Integer officeCd;
	/**
	 * 対象営業日(開始)
	 */
	private Date startOpenDate;
	/**
	 * 対象営業日(終了)
	 */
	private Date endOpenDate;
	/**
	 * 売上消費税額登録(true:登録する false:登録しない)
	 */
	private boolean createSalesTax;
	/**
	 * 売上明細消費税額登録(true:登録する false:登録しない)
	 */
	private boolean createSalesDetailTax;
	/**
	 * ECサイト仮売上消費税額登録(true:登録する false:登録しない)
	 */
	private boolean createEcSalesTax;
	/**
	 * スタッフ売上消費税額登録(true:登録する false:登録しない)
	 */
	private boolean createStaffSalesTax;

	/**
	 * @return paramNo
	 */
	@Column("param_no")
	public Integer getParamNo() {
		return paramNo;
	}

	/**
	 * @param paramNo セットする paramNo
	 */
	public void setParamNo(Integer paramNo) {
		this.paramNo = paramNo;
	}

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
	 * @return startOpenDate
	 */
	@Column("start_open_date")
	public Date getStartOpenDate() {
		return startOpenDate;
	}

	/**
	 * @param startOpenDate セットする startOpenDate
	 */
	public void setStartOpenDate(Date startOpenDate) {
		this.startOpenDate = startOpenDate;
	}

	/**
	 * @return endOpenDate
	 */
	@Column("end_open_date")
	public Date getEndOpenDate() {
		return endOpenDate;
	}

	/**
	 * @param endOpenDate セットする endOpenDate
	 */
	public void setEndOpenDate(Date endOpenDate) {
		this.endOpenDate = endOpenDate;
	}

	/**
	 * @return createSalesTax
	 */
	@Column("create_sales_tax")
	public boolean isCreateSalesTax() {
		return createSalesTax;
	}

	/**
	 * @param createSalesTax セットする createSalesTax
	 */
	public void setCreateSalesTax(boolean createSalesTax) {
		this.createSalesTax = createSalesTax;
	}

	/**
	 * @return createSalesDetailTax
	 */
	@Column("create_sales_detail_tax")
	public boolean isCreateSalesDetailTax() {
		return createSalesDetailTax;
	}

	/**
	 * @param createSalesDetailTax セットする createSalesDetailTax
	 */
	public void setCreateSalesDetailTax(boolean createSalesDetailTax) {
		this.createSalesDetailTax = createSalesDetailTax;
	}

	/**
	 * @return createEcSalesTax
	 */
	@Column("create_ec_sales_tax")
	public boolean isCreateEcSalesTax() {
		return createEcSalesTax;
	}

	/**
	 * @param createEcSalesTax セットする createEcSalesTax
	 */
	public void setCreateEcSalesTax(boolean createEcSalesTax) {
		this.createEcSalesTax = createEcSalesTax;
	}

	/**
	 * @return createStaffSalesTax
	 */
	@Column("create_staff_sales_tax")
	public boolean isCreateStaffSalesTax() {
		return createStaffSalesTax;
	}

	/**
	 * @param createStaffSalesTax セットする createStaffSalesTax
	 */
	public void setCreateStaffSalesTax(boolean createStaffSalesTax) {
		this.createStaffSalesTax = createStaffSalesTax;
	}

}
