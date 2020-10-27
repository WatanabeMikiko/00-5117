/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.util.List;


/**
 * android POS 同期データ格納 DTO
 * 
 * @author ootsubo
 *
 */
public class PosSyncDataDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5824976281303632259L;
	
	/**
	 * テーブル名
	 */
	private String tableName;
	
	/**
	 * テーブル名 getter
	 */
	public String getTableName() {
		return this.tableName;
	}

	/**
	 * テーブル名 setter
	 */
	public void setTableName( String tableName ) {
		this.tableName = tableName;
	}
	
	/**
	 * 同期時刻
	 */
	private String syncDate;
	
	/**
	 * 同期時刻 getter
	 */
	public String getSyncDate() {
		return this.syncDate;
	}

	/**
	 * 同期時刻 setter
	 */
	public void setSyncDate( String syncDate ) {
		this.syncDate = syncDate;
	}
	
	/**
	 * カラム名格納リスト
	 */
	private List<String> columnList;
	
	/**
	 * カラム名格納リスト getter
	 */
	public List<String> getColumnList() {
		return this.columnList;
	}
	
	/**
	 * カラム名格納リスト setter
	 */
	public void setColumnList( List<String> columnList ) {
		this.columnList = columnList;
	}
	
	/**
	 * カラム型格納リスト
	 */
	private List<String> typeList;
	
	/**
	 * カラム型格納リスト getter
	 */
	public List<String> getTypeList() {
		return this.typeList;
	}
	
	/**
	 * カラム型格納リスト setter
	 */
	public void setTypeList( List<String> typeList ) {
		this.typeList = typeList;
	}
	
	/**
	 * データ格納リスト
	 */
	private List<List<String>> allDataList;
	
	/**
	 * データ格納リスト getter
	 */
	public List<List<String>> getAllDataList() {
		return this.allDataList;
	}
	
	/**
	 * データ格納リスト setter
	 */
	public void setAllDataList( List<List<String>> allDataList ) {
		this.allDataList = allDataList;
	}
	
	/**
	 * コンストラクタ
	 */
	public PosSyncDataDto( final String tableName, final List<String> columnList, final List<String> typeList, final List<List<String>> allDataList ) {
		
		this.tableName = tableName;
		this.columnList = columnList;
		this.typeList = typeList;
		this.allDataList = allDataList;
	}
}
