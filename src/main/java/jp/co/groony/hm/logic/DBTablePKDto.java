/**
 *
 */
package jp.co.groony.hm.logic;

import java.io.Serializable;
import java.util.List;

/**
 * テーブルの名称、主キーと、その値
 * 容量制限で使用
 * 容量オーバーになったときファイルと関連の有るデータを削除するために
 * テーブルの名称、主キーと、その値を保持する
 *
 * @author ikemoto
 *
 */
public class DBTablePKDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -7148872634332006613L;

	/**
	 * テーブル名称
	 */
	private String tableName;

	/**
	 * テーブル主キーと、その値
	 */
	private List<DBTablePKColumnValueDto> dBTablePKColumnValueDtoList;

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
	 * @return dBTablePKColumnValueDtoList
	 */
	public List<DBTablePKColumnValueDto> getdBTablePKColumnValueDtoList() {
		return dBTablePKColumnValueDtoList;
	}

	/**
	 * @param dBTablePKColumnValueDtoList セットする dBTablePKColumnValueDtoList
	 */
	public void setdBTablePKColumnValueDtoList(
			List<DBTablePKColumnValueDto> dBTablePKColumnValueDtoList) {
		this.dBTablePKColumnValueDtoList = dBTablePKColumnValueDtoList;
	}

}
