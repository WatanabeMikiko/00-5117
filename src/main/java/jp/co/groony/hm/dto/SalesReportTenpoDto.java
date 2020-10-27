/**
 * 店舗ごと帳票
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;


/**
 * 店舗ごと帳票出力用Dto
 *
 * @author abe
 */
public class SalesReportTenpoDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1112185597339041856L;

//--------------------------------------------------------------------------------------
//### 1.4  顧客項目別内訳
	/**
	 * 新規客売上
	 */
	private Long firstCustomerSales;
	/**
	 * リピート客売上
	 */
	private Long repeatCustomerSales;
	/**
	 * 新規客売上消費税
	 */
	private Integer firstCustomerSalesTax;
	/**
	 * リピート客売上消費税
	 */
	private Integer repeatCustomerSalesTax;

	/**
	 * @return firstCustomerSales
	 */
	public Long getFirstCustomerSales() {
		return firstCustomerSales;
	}

	/**
	 * @param firstCustomerSales 設定する
	 */
	public void setFirstCustomerSales(Long firstCustomerSales) {
		this.firstCustomerSales = firstCustomerSales;
	}

	/**
	 * @return repeatCustomerSales
	 */
	public Long getRepeatCustomerSales() {
		return repeatCustomerSales;
	}

	/**
	 * @param repeatCustomerSales 設定する
	 */
	public void setRepeatCustomerSales(Long repeatCustomerSales) {
		this.repeatCustomerSales = repeatCustomerSales;
	}

	/**
	 * @return firstCustomerSalesTax
	 */
	public Integer getFirstCustomerSalesTax() {
		return firstCustomerSalesTax;
	}

	/**
	 * @param firstCustomerSalesTax セットする firstCustomerSalesTax
	 */
	public void setFirstCustomerSalesTax(Integer firstCustomerSalesTax) {
		this.firstCustomerSalesTax = firstCustomerSalesTax;
	}

	/**
	 * @return repeatCustomerSalesTax
	 */
	public Integer getRepeatCustomerSalesTax() {
		return repeatCustomerSalesTax;
	}

	/**
	 * @param repeatCustomerSalesTax セットする repeatCustomerSalesTax
	 */
	public void setRepeatCustomerSalesTax(Integer repeatCustomerSalesTax) {
		this.repeatCustomerSalesTax = repeatCustomerSalesTax;
	}


//--------------------------------------------------------------------------------------
//### 1.14  客数集計
	/**
	 * 新規客数
	 */
	private Long firstCustomerCount;
	/**
	 * リピート客数
	 */
	private Long repeatCustomerCount;




	/**
	 * @return firstCustomerCount
	 */
	public Long getFirstCustomerCount() {
		return firstCustomerCount;
	}

	/**
	 * @param firstCustomerCount 設定する
	 */
	public void setFirstCustomerCount(Long firstCustomerCount) {
		this.firstCustomerCount = firstCustomerCount;
	}

	/**
	 * @return repeatCustomerCount
	 */
	public Long getRepeatCustomerCount() {
		return repeatCustomerCount;
	}

	/**
	 * @param repeatCustomerCount 設定する
	 */
	public void setRepeatCustomerCount(Long repeatCustomerCount) {
		this.repeatCustomerCount = repeatCustomerCount;
	}


}
