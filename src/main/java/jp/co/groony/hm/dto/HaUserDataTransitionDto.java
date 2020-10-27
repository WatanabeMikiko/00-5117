/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import jp.co.groony.util.GrDate;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 販促ユーザデータ移行管理TBL DTO
 * @author ootsubo
 *
 */
@Bean(table="ha_user_data_transition")
public class HaUserDataTransitionDto implements Serializable {


	/**
	 *
	 */
	private static final long serialVersionUID = -4695738959407447864L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * エクスポートステータス
	 */
	private String haExportStatus;

	/**
	 * エクスポート日時
	 */
	private Timestamp haExportDatetime;

	/**
	 * エクスポート予定件数
	 */
	private Integer haExportAllcnt;

	/**
	 * エクスポート済み件数
	 */
	private Integer haExportCnt;

	/**
	 * エクスポートエラー件数
	 */
	private Integer haExportErrcnt;

	/**
	 * エクスポート進捗(%)
	 */
	private Integer haExportPercent;

	/**
	 * インポートステータス
	 */
	private String haImportStatus;

	/**
	 * インポート日時
	 */
	private Timestamp haImportDatetime;

	/**
	 * インポート予定件数
	 */
	private Integer haImportAllcnt;

	/**
	 * インポート済み件数
	 */
	private Integer haImportCnt;

	/**
	 * インポートエラー件数
	 */
	private Integer haImportErrcnt;

	/**
	 * インポート進捗(%)
	 */
	private Integer haImportPercent;

	/**
	 * 最終インポートファイル名
	 */
	private String haImportFile;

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

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/
	/**
	 * インポート処理ステータス名称
	 */
	private String haImportStatusName;
	/**
	 * インポート処理結果ファイルの内容
	 */
	private String haImportResult;
	/**
	 * エクスポート処理ステータス名称
	 */
	private String haExportStatusName;
	/**
	 * エクスポート処理結果ファイルの内容
	 */
	private String haExportResult;
	/**
	 * エクスポートファイルの有無
	 */
	private boolean haExportExist;

	/**
	 * エクスポート日時
	 */
	private String haExportDatetimeStr;
	/**
	 * インポート日時
	 */
	private String haImportDatetimeStr;

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return haExportStatus
	 */
	@Column("ha_export_status")
	public String getHaExportStatus() {
		return haExportStatus;
	}

	/**
	 * @param haExportStatus 設定する haExportStatus
	 */
	public void setHaExportStatus(String haExportStatus) {
		this.haExportStatus = haExportStatus;
	}

	/**
	 * @return haExportDatetime
	 */
	@Column("ha_export_datetime")
	public Timestamp getHaExportDatetime() {
		return haExportDatetime;
	}

	/**
	 * @param haExportDatetime 設定する haExportDatetime
	 */
	public void setHaExportDatetime(Timestamp haExportDatetime) {
		this.haExportDatetime = haExportDatetime;
	}

	/**
	 * @return haExportAllcnt
	 */
	@Column("ha_export_allcnt")
	public Integer getHaExportAllcnt() {
		return haExportAllcnt;
	}

	/**
	 * @param haExportAllcnt 設定する haExportAllcnt
	 */
	public void setHaExportAllcnt(Integer haExportAllcnt) {
		this.haExportAllcnt = haExportAllcnt;
	}

	/**
	 * @return haExportCnt
	 */
	@Column("ha_export_cnt")
	public Integer getHaExportCnt() {
		return haExportCnt;
	}

	/**
	 * @param haExportCnt 設定する haExportCnt
	 */
	public void setHaExportCnt(Integer haExportCnt) {
		this.haExportCnt = haExportCnt;
	}

	/**
	 * @return haExportErrcnt
	 */
	@Column("ha_export_errcnt")
	public Integer getHaExportErrcnt() {
		return haExportErrcnt;
	}

	/**
	 * @param haExportErrcnt 設定する haExportErrcnt
	 */
	public void setHaExportErrcnt(Integer haExportErrcnt) {
		this.haExportErrcnt = haExportErrcnt;
	}

	/**
	 * @return haExportPercent
	 */
	@Column("ha_export_percent")
	public Integer getHaExportPercent() {
		return haExportPercent;
	}

	/**
	 * @param haExportPercent 設定する haExportPercent
	 */
	public void setHaExportPercent(Integer haExportPercent) {
		this.haExportPercent = haExportPercent;
	}

	/**
	 * @return haImportStatus
	 */
	@Column("ha_import_status")
	public String getHaImportStatus() {
		return haImportStatus;
	}

	/**
	 * @param haImportStatus 設定する haImportStatus
	 */
	public void setHaImportStatus(String haImportStatus) {
		this.haImportStatus = haImportStatus;
	}

	/**
	 * @return haImportDatetime
	 */
	@Column("ha_import_datetime")
	public Timestamp getHaImportDatetime() {
		return haImportDatetime;
	}

	/**
	 * @param haImportDatetime 設定する haImportDatetime
	 */
	public void setHaImportDatetime(Timestamp haImportDatetime) {
		this.haImportDatetime = haImportDatetime;
	}

	/**
	 * @return haImportAllcnt
	 */
	@Column("ha_import_allcnt")
	public Integer getHaImportAllcnt() {
		return haImportAllcnt;
	}

	/**
	 * @param haImportAllcnt 設定する haImportAllcnt
	 */
	public void setHaImportAllcnt(Integer haImportAllcnt) {
		this.haImportAllcnt = haImportAllcnt;
	}

	/**
	 * @return haImportCnt
	 */
	@Column("ha_import_cnt")
	public Integer getHaImportCnt() {
		return haImportCnt;
	}

	/**
	 * @param haImportCnt 設定する haImportCnt
	 */
	public void setHaImportCnt(Integer haImportCnt) {
		this.haImportCnt = haImportCnt;
	}

	/**
	 * @return haImportErrcnt
	 */
	@Column("ha_import_errcnt")
	public Integer getHaImportErrcnt() {
		return haImportErrcnt;
	}

	/**
	 * @param haImportErrcnt 設定する haImportErrcnt
	 */
	public void setHaImportErrcnt(Integer haImportErrcnt) {
		this.haImportErrcnt = haImportErrcnt;
	}

	/**
	 * @return haImportPercent
	 */
	@Column("ha_import_percent")
	public Integer getHaImportPercent() {
		return haImportPercent;
	}

	/**
	 * @param haImportPercent 設定する haImportPercent
	 */
	public void setHaImportPercent(Integer haImportPercent) {
		this.haImportPercent = haImportPercent;
	}

	/**
	 * @return haImportFile
	 */
	@Column("ha_import_file")
	public String getHaImportFile() {
		return haImportFile;
	}

	/**
	 * @param haImportFile 設定する haImportFile
	 */
	public void setHaImportFile(String haImportFile) {
		this.haImportFile = haImportFile;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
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
	 * @param regDate 設定する regDate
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
	 * @param updUser 設定する updUser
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
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return haExportExist
	 */
	public boolean isHaExportExist() {
		return haExportExist;
	}

	/**
	 * @param haExportExist 設定する haExportExist
	 */
	public void setHaExportExist(boolean haExportExist) {
		this.haExportExist = haExportExist;
	}

	/**
	 * @return haExportResult
	 */
	public String getHaExportResult() {
		return haExportResult;
	}

	/**
	 * @param haExportResult 設定する haExportResult
	 */
	public void setHaExportResult(String haExportResult) {
		this.haExportResult = haExportResult;
	}

	/**
	 * @return haExportStatusName
	 */
	public String getHaExportStatusName() {
		return haExportStatusName;
	}

	/**
	 * @param haExportStatusName 設定する haExportStatusName
	 */
	public void setHaExportStatusName(String haExportStatusName) {
		this.haExportStatusName = haExportStatusName;
	}

	/**
	 * @return haImportResult
	 */
	public String getHaImportResult() {
		return haImportResult;
	}

	/**
	 * @param haImportResult 設定する haImportResult
	 */
	public void setHaImportResult(String haImportResult) {
		this.haImportResult = haImportResult;
	}

	/**
	 * @return haImportStatusName
	 */
	public String getHaImportStatusName() {
		return haImportStatusName;
	}

	/**
	 * @param haImportStatusName 設定する haImportStatusName
	 */
	public void setHaImportStatusName(String haImportStatusName) {
		this.haImportStatusName = haImportStatusName;
	}

	/**
	 * @return haImportDatetimeStr
	 */
	public String getHaImportDatetimeStr() {
		this.haImportDatetimeStr = GrDate.timestampToStr( this.haImportDatetime, "yyyy年MM月dd日 HH時mm分" );
		return this.haImportDatetimeStr;
	}

	/**
	 * @param haImportDatetimeStr 設定する haImportDatetimeStr
	 */
	public void setHaImportDatetimeStr(String haImportDatetimeStr) {
		this.haImportDatetimeStr = haImportDatetimeStr;
	}

	/**
	 * @return haExportDatetimeStr
	 */
	public String getHaExportDatetimeStr() {
		this.haExportDatetimeStr = GrDate.timestampToStr( this.haExportDatetime, "yyyy年MM月dd日 HH時mm分" );
		return this.haExportDatetimeStr;
	}

	/**
	 * @param haExportDatetimeStr 設定する haExportDatetimeStr
	 */
	public void setHaExportDatetimeStr(String haExportDatetimeStr) {
		this.haExportDatetimeStr = haExportDatetimeStr;
	}

}
