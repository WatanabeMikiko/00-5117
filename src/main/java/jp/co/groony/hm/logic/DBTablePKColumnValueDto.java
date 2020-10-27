/**
 *
 */
package jp.co.groony.hm.logic;

import java.io.Serializable;

/**
 * テーブルの主キーと、その値
 * 容量制限で使用
 * 容量オーバーになったときファイルと関連の有るデータを削除するために
 * テーブルの主キーと、その値を保持する
 *
 * @author ikemoto
 *
 */
public class DBTablePKColumnValueDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 4742879950818263830L;

	/**
	 * カラムの型
	 * 数値、文字
	 * 必要なら追加して
	 */
	public static enum TypeOfColumn {
		Integer,
		Character;
    }

	/**
	 * カラム名
	 */
	private String columnName;

	/**
	 * 値
	 * 文字列で保持
	 */
	private String columnValue;

	/**
	 * カラムの型
	 * COLUMN_TYPE_INTEGER,COLUMN_TYPE_CHARACTER
	 *
	 */
	private TypeOfColumn columnType;

	/**
	 * @return columnName
	 */
	public String getColumnName() {
		return columnName;
	}

	/**
	 * @param columnName セットする columnName
	 */
	public void setColumnName(String columnName) {
		this.columnName = columnName;
	}

	/**
	 * @return columnValue
	 */
	public String getColumnValue() {
		return columnValue;
	}

	/**
	 * @param columnValue セットする columnValue
	 */
	public void setColumnValue(String columnValue) {
		this.columnValue = columnValue;
	}

	/**
	 * @return columnType
	 */
	public TypeOfColumn getColumnType() {
		return columnType;
	}

	/**
	 * @param columnType セットする columnType
	 */
	public void setColumnType(TypeOfColumn columnType) {
		this.columnType = columnType;
	}


}
