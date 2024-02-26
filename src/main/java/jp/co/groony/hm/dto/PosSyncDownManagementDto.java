package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * POS同期（下り）制御テーブルDTO
 * @author shirokawa
 */
@Bean(table="pos_sync_down_management")
public class PosSyncDownManagementDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 496004140968912489L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * 端末ID
	 */
	private String termId;
	/**
	 * テーブル名
	 */
	private String tableName;
	/**
	 * 同期日時（開始）
	 */
	private Timestamp syncKeyDateStart;
	/**
	 * 同期日時（終了）
	 */
	private Timestamp syncKeyDateEnd;
	/**
	 * 会社単位フラグ
	 */
	private boolean companyFlag;
	/**
	 * 店舗単位フラグ
	 */
	private boolean officeFlag;
	/**
	 * 同期終了フラグ
	 */
	private boolean syncEndFlg;
	/**
	 * 同期モード（一括同期:1、分割同期:2）
	 */
	private String syncModeKbn;
	/**
	 * 1回あたりの上限件数
	 */
	private Integer syncDownLimit;
	/**
	 * 同期データ件数
	 */
	private Integer syncDataCount;
	/**
	 * 同期回数（同期データ件数/1回あたりの上限件数）
	 */
	private Integer syncCount;
	/**
	 * 一時テーブル名
	 */
	private String tempTableName;
	/**
	 * 一時テーブル準備完了フラグ
	 */
	private boolean tempTableReadyFlag;
	/**
	 * 登録・更新同期データ
	 */
	private String syncDataUpdate;
	/**
	 * 削除同期データ
	 */
	private String syncDataDelete;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日付
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日付
	 */
	private Timestamp timestamp;
	/**
	 * 顧客所属店舗マッピングフラグ
	 */
	private boolean kokyakuOfficeSearchFlag = false;
	/**
	 * 初回同期フラグ
	 */
	private boolean firstSyncFlag;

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
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId セットする termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return tableName
	 */
	@Column("table_name")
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
	 * @return syncKeyDateStart
	 */
	@Column("sync_key_date_start")
	public Timestamp getSyncKeyDateStart() {
		return syncKeyDateStart;
	}

	/**
	 * @param syncKeyDateStart セットする syncKeyDateStart
	 */
	public void setSyncKeyDateStart(Timestamp syncKeyDateStart) {
		this.syncKeyDateStart = syncKeyDateStart;
	}

	/**
	 * @return syncKeyDateEnd
	 */
	@Column("sync_key_date_end")
	public Timestamp getSyncKeyDateEnd() {
		return syncKeyDateEnd;
	}

	/**
	 * @param syncKeyDateEnd セットする syncKeyDateEnd
	 */
	public void setSyncKeyDateEnd(Timestamp syncKeyDateEnd) {
		this.syncKeyDateEnd = syncKeyDateEnd;
	}

	/**
	 * @return companyFlag
	 */
	@Column("company_flag")
	public boolean isCompanyFlag() {
		return companyFlag;
	}

	/**
	 * @param companyFlag セットする companyFlag
	 */
	public void setCompanyFlag(boolean companyFlag) {
		this.companyFlag = companyFlag;
	}

	/**
	 * @return officeFlag
	 */
	@Column("office_flag")
	public boolean isOfficeFlag() {
		return officeFlag;
	}

	/**
	 * @param officeFlag セットする officeFlag
	 */
	public void setOfficeFlag(boolean officeFlag) {
		this.officeFlag = officeFlag;
	}

	/**
	 * @return syncEndFlg
	 */
	@Column("sync_end_flg")
	public boolean isSyncEndFlg() {
		return syncEndFlg;
	}

	/**
	 * @param syncEndFlg セットする syncEndFlg
	 */
	public void setSyncEndFlg(boolean syncEndFlg) {
		this.syncEndFlg = syncEndFlg;
	}

	/**
	 * @return syncModeKbn
	 */
	@Column("sync_mode_kbn")
	public String getSyncModeKbn() {
		return syncModeKbn;
	}

	/**
	 * @param syncModeKbn セットする syncModeKbn
	 */
	public void setSyncModeKbn(String syncModeKbn) {
		this.syncModeKbn = syncModeKbn;
	}

	/**
	 * @return syncDownLimit
	 */
	@Column("sync_down_limit")
	public Integer getSyncDownLimit() {
		return syncDownLimit;
	}

	/**
	 * @param syncDownLimit セットする syncDownLimit
	 */
	public void setSyncDownLimit(Integer syncDownLimit) {
		this.syncDownLimit = syncDownLimit;
	}

	/**
	 * @return syncDataCount
	 */
	@Column("sync_data_count")
	public Integer getSyncDataCount() {
		return syncDataCount;
	}

	/**
	 * @param syncDataCount セットする syncDataCount
	 */
	public void setSyncDataCount(Integer syncDataCount) {
		this.syncDataCount = syncDataCount;
	}

	/**
	 * @return syncCount
	 */
	@Column("sync_count")
	public Integer getSyncCount() {
		return syncCount;
	}

	/**
	 * @param syncCount セットする syncCount
	 */
	public void setSyncCount(Integer syncCount) {
		this.syncCount = syncCount;
	}

	/**
	 * @return tempTableName
	 */
	@Column("temp_table_name")
	public String getTempTableName() {
		return tempTableName;
	}

	/**
	 * @param tempTableName セットする tempTableName
	 */
	public void setTempTableName(String tempTableName) {
		this.tempTableName = tempTableName;
	}

	/**
	 * @return tempTableReadyFlag
	 */
	@Column("temp_table_ready_flag")
	public boolean isTempTableReadyFlag() {
		return tempTableReadyFlag;
	}

	/**
	 * @param tempTableReadyFlag セットする tempTableReadyFlag
	 */
	public void setTempTableReadyFlag(boolean tempTableReadyFlag) {
		this.tempTableReadyFlag = tempTableReadyFlag;
	}

	/**
	 * @return syncDataUpdate
	 */
	@Column("sync_data_update")
	public String getSyncDataUpdate() {
		return syncDataUpdate;
	}

	/**
	 * @param syncDataUpdate セットする syncDataUpdate
	 */
	public void setSyncDataUpdate(String syncDataUpdate) {
		this.syncDataUpdate = syncDataUpdate;
	}

	/**
	 * @return syncDataDelete
	 */
	@Column("sync_data_delete")
	public String getSyncDataDelete() {
		return syncDataDelete;
	}

	/**
	 * @param syncDataDelete セットする syncDataDelete
	 */
	public void setSyncDataDelete(String syncDataDelete) {
		this.syncDataDelete = syncDataDelete;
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
	 * 削除履歴のテーブル名を返す
	 * @return
	 */
	public String getDelHistoryTableName(){
		return this.tableName + "_del_history";
	}

	/**
	 * @return kokyakuOfficeSearchFlag
	 */
	@Column("kokyaku_office_search_flag")
	public boolean isKokyakuOfficeSearchFlag() {
		return kokyakuOfficeSearchFlag;
	}

	/**
	 * @param kokyakuOfficeSearchFlag セットする kokyakuOfficeSearchFlag
	 */
	public void setKokyakuOfficeSearchFlag(boolean kokyakuOfficeSearchFlag) {
		this.kokyakuOfficeSearchFlag = kokyakuOfficeSearchFlag;
	}

	/**
	 * @return firstSyncFlag
	 */
	@Column("first_sync_flag")
	public boolean isFirstSyncFlag() {
		return firstSyncFlag;
	}

	/**
	 * @param firstSyncFlag セットする firstSyncFlag
	 */
	public void setFirstSyncFlag(boolean firstSyncFlag) {
		this.firstSyncFlag = firstSyncFlag;
	}

}
