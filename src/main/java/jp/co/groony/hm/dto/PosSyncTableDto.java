/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * POS同期対象テーブル情報 Dto
 * 
 * @author t.ootsubo
 *
 */
@Bean(table="pos_sync_table")
public class PosSyncTableDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8911748282180451732L;
	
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
	 * 同期順序
	 */
	private Integer syncOrder;
	
	/**
	 * 同期順序 getter
	 * 
	 * @return syncOrder
	 */
	@Column("sync_order")
	public Integer getSyncOrder() {
		return syncOrder;
	}

	/**
	 * 同期順序 setter
	 * 
	 * @param syncOrder セットする syncOrder
	 */
	public void setSyncOrder(Integer syncOrder) {
		this.syncOrder = syncOrder;
	}
	
	/**
	 * 同期No
	 */
	private Integer syncNo;
	
	/**
	 * 同期No getter
	 * 
	 * @return syncNo
	 */
	@Column("sync_no")
	public Integer getSyncNo() {
		return syncNo;
	}

	/**
	 * 同期No setter
	 * 
	 * @param syncNo セットする syncNo
	 */
	public void setSyncNo(Integer syncNo) {
		this.syncNo = syncNo;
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
	 * 会社単位フラグ
	 */
	private Boolean companyFlag;
	
	/**
	 * 会社単位フラグ getter
	 * 
	 * @return companyFlag
	 */
	@Column("company_flag")
	public Boolean getCompanyFlag() {
		return companyFlag;
	}

	/**
	 * 会社単位フラグ setter
	 * 
	 * @param companyFlag セットする companyFlag
	 */
	public void setCompanyFlag(Boolean companyFlag) {
		this.companyFlag = companyFlag;
	}
	
	/**
	 * 店舗単位フラグ
	 */
	private Boolean officeFlag;
	
	/**
	 * 店舗単位フラグ getter
	 * 
	 * @return officeFlag
	 */
	@Column("office_flag")
	public Boolean getOfficeFlag() {
		return officeFlag;
	}

	/**
	 * 店舗単位フラグ setter
	 * 
	 * @param officeFlag セットする officeFlag
	 */
	public void setOfficeFlag(Boolean officeFlag) {
		this.officeFlag = officeFlag;
	}
	
	/**
	 * キー更新フラグ
	 */
	private Boolean updKeyFlag;
	
	/**
	 * キー更新フラグ getter
	 * 
	 * @return updKeyFlag
	 */
	@Column("upd_key_flag")
	public Boolean getUpdKeyFlag() {
		return updKeyFlag;
	}

	/**
	 * キー更新フラグ setter
	 * 
	 * @param updKeyFlag セットする updKeyFlag
	 */
	public void setUpdKeyFlag(Boolean updKeyFlag) {
		this.updKeyFlag = updKeyFlag;
	}
	
	/**
	 * キー更新項目
	 */
	private String updKeyField;
	
	/**
	 * キー更新項目 getter
	 * 
	 * @return updKeyField
	 */
	@Column("upd_key_field")
	public String getUpdKeyField() {
		return updKeyField;
	}

	/**
	 * キー更新項目 setter
	 * 
	 * @param updKeyField セットする updKeyField
	 */
	public void setUpdKeyField(String updKeyField) {
		this.updKeyField = updKeyField;
	}
	
	/**
	 * キー更新シーケンス
	 */
	private String updKeySeq;
	
	/**
	 * キー更新シーケンス getter
	 * 
	 * @return updKeySeq
	 */
	@Column("upd_key_seq")
	public String getUpdKeySeq() {
		return updKeySeq;
	}

	/**
	 * キー更新シーケンス setter
	 * 
	 * @param updKeySeq セットする updKeySeq
	 */
	public void setUpdKeySeq(String updKeySeq) {
		this.updKeySeq = updKeySeq;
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
	private Timestamp timestamp;
	
	/**
	 * 更新日付 getter
	 * 
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * 更新日付 setter
	 * 
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}
}
