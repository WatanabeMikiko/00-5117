/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * POS同期対象外項目テーブル Dto
 * 
 * @author t.ootsubo
 *
 */
@Bean(table="pos_not_sync_column")
public class PosNotSyncColumnDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8882963105541120570L;
	
/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * テーブル名
	 */
	private String tableName;
	
	/**
	 * テーブル名 getter
	 * 
	 * @return tableName
	 */
	@Column("table_name")
	public String getTableName() {
		return tableName;
	}

	/**
	 * テーブル名 setter
	 * 
	 * @param tableName セットする tableName
	 */
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	
	/**
	 * カラム名
	 */
	private String columnName;
	
	/**
	 * カラム名 getter
	 * 
	 * @return columnName
	 */
	@Column("column_name")
	public String getColumnName() {
		return columnName;
	}

	/**
	 * カラム名 setter
	 * 
	 * @param columnName セットする columnName
	 */
	public void setColumnName(String columnName) {
		this.columnName = columnName;
	}
	
	/**
	 * ダウンロードフラグ（サーバ→クライアント）
	 */
	private Boolean downFlag;
	
	/**
	 * ダウンロードフラグ（サーバ→クライアント） getter
	 * 
	 * @return downFlag
	 */
	@Column("down_flag")
	public Boolean getDownFlag() {
		return downFlag;
	}

	/**
	 * ダウンロードフラグ（サーバ→クライアント） setter
	 * 
	 * @param downFlag セットする downFlag
	 */
	public void setDownFlag(Boolean downFlag) {
		this.downFlag = downFlag;
	}
	
	/**
	 * アップロードフラグ（クライアント→サーバ）
	 */
	private Boolean upFlag;
	
	/**
	 * アップロードフラグ（クライアント→サーバ） getter
	 * 
	 * @return upFlag
	 */
	@Column("up_flag")
	public Boolean getUpFlag() {
		return upFlag;
	}

	/**
	 * アップロードフラグ（クライアント→サーバ） setter
	 * 
	 * @param upFlag セットする upFlag
	 */
	public void setUpFlag(Boolean upFlag) {
		this.upFlag = upFlag;
	}
	
	/**
	 * 同期日時
	 */
	private Timestamp syncKeyDate;
	
	/**
	 * 同期日時 getter
	 * 
	 * @return syncKeyDate
	 */
	@Column("sync_key_date")
	public Timestamp getSyncKeyDate() {
		return syncKeyDate;
	}

	/**
	 * 同期日時 setter
	 * 
	 * @param syncKeyDate セットする syncKeyDate
	 */
	public void setSyncKeyDate(Timestamp syncKeyDate) {
		this.syncKeyDate = syncKeyDate;
	}
	
	/**
	 * 同期区分
	 */
	private String syncKbn;
	
	/**
	 * 同期区分 getter
	 * 
	 * @return syncKbn
	 */
	@Column("sync_kbn")
	public String getSyncKbn() {
		return syncKbn;
	}

	/**
	 * 同期区分 setter
	 * 
	 * @param syncKbn セットする syncKbn
	 */
	public void setSyncKbn(String syncKbn) {
		this.syncKbn = syncKbn;
	}
	
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	
	/**
	 * 登録ユーザ getter
	 * 
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * 登録ユーザ setter
	 * 
	 * @param regUser セットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}
	
	/**
	 * 登録日付 
	 */
	private Timestamp regDate;
	
	/**
	 * 登録日付 getter
	 * 
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * 登録日付 setter
	 * 
	 * @param regDate セットする regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}
	
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	
	/**
	 * 更新ユーザ getter
	 * 
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * 更新ユーザ setter
	 * 
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}
	
	/**
	 * 更新日付
	 */
	private Timestamp updDate;

	/**
	 * 更新日付 getter
	 * 
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * 更新日付 setter
	 * 
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}
}
