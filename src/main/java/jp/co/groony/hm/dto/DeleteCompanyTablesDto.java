/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;

/**
 * 会社削除時にレコードを削除するテーブルDTO
 */
@Bean(table="delete_company_tables")
public class DeleteCompanyTablesDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 7973913271796872198L;

	/**
	 * テーブル名
	 */
	private String tableName;

	/**
	 * 並び順
	 */
	private int order_no;

	/**
	 * 会社単位フラグ
	 */
	private boolean company_flag;

	/**
	 * 店舗単位フラグ
	 */
	private boolean office_flag;

	/*-------------------------------------------*/
	/*-メソッド									-*/
	/*-------------------------------------------*/

	/**
	 * @return tableName
	 */
	public String getTableName() {
		return tableName;
	}

	/**
	 * @param tableName セットする tableName
	 */
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	/**
	 * @return order_no
	 */
	public int getOrder_no() {
		return order_no;
	}

	/**
	 * @param order_no セットする order_no
	 */
	public void setOrder_no(int order_no) {
		this.order_no = order_no;
	}

	/**
	 * @return company_flag
	 */
	public boolean isCompany_flag() {
		return company_flag;
	}

	/**
	 * @param company_flag セットする company_flag
	 */
	public void setCompany_flag(boolean company_flag) {
		this.company_flag = company_flag;
	}

	/**
	 * @return office_flag
	 */
	public boolean isOffice_flag() {
		return office_flag;
	}

	/**
	 * @param office_flag セットする office_flag
	 */
	public void setOffice_flag(boolean office_flag) {
		this.office_flag = office_flag;
	}
}
