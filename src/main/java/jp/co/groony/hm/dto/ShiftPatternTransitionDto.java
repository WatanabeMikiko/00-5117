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
 * @author ube
 *
 */
@Bean(table="shift_pattern_transition")
public class ShiftPatternTransitionDto implements Serializable{


	/**
	 *
	 */
	private static final long serialVersionUID = 4613578120501556769L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 *
	 */
	private Integer companyCd;

	/**
	 *
	 */
	private String sptExportStatus;

	/**
	 *
	 */
	private Timestamp sptExportDatetime;

	/**
	 *
	 */
	private Integer sptExportAllcnt;

	/**
	 *
	 */
	private Integer sptExportCnt;

	/**
	 *
	 */
	private Integer sptExportErrcnt;

	/**
	 *
	 */
	private Integer sptExportPercent;

	/**
	 *
	 */
	private String sptImportStatus;

	/**
	 *
	 */
	private Timestamp sptImportDatetime;

	/**
	 *
	 */
	private Integer sptImportAllcnt;

	/**
	 *
	 */
	private Integer sptImportCnt;

	/**
	 *
	 */
	private Integer sptImportErrcnt;

	/**
	 *
	 */
	private Integer sptImportPercent;

	/**
	 *
	 */
	private String sptImportFile;

	/**
	 *
	 */
	private String regUser;

	/**
	 *
	 */
	private Timestamp regDate;

	/**
	 *
	 */
	private String updUser;

	/**
	 *
	 */
	private Timestamp timestamp;

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/
	/**
	 * インポート処理ステータス名称
	 */
	private String sptImportStatusName;
	/**
	 * インポート処理結果ファイルの内容
	 */
	private String sptImportResult;
	/**
	 * エクスポート処理ステータス名称
	 */
	private String sptExportStatusName;
	/**
	 * エクスポート処理結果ファイルの内容
	 */
	private String sptExportResult;
	/**
	 * エクスポートファイルの有無
	 */
	private boolean sptExportExist;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * システム設定
	 */
	public void setSysInfo(String regUser, Timestamp regDate, String updUser, Timestamp timestamp){

		//登録者
		if(null != regUser){
			this.regUser = regUser;
		}
		//登録日付
		if(null != regDate){
			this.regDate = regDate;
		}
		//更新者
		if(null != updUser){
			this.updUser = updUser;
		}
		//更新日付
		if(null != timestamp){
			this.timestamp = timestamp;
		}
	}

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
	 * @return sptExportStatus
	 */
	@Column("spt_export_status")
	public String getSptExportStatus() {
		return sptExportStatus;
	}

	/**
	 * @param sptExportStatus 設定する sptExportStatus
	 */
	public void setSptExportStatus(String sptExportStatus) {
		this.sptExportStatus = sptExportStatus;
	}

	/**
	 * @return sptExportDatetime
	 */
	@Column("spt_export_datetime")
	public Timestamp getSptExportDatetime() {
		return sptExportDatetime;
	}

	/**
	 * @param sptExportDatetime 設定する sptExportDatetime
	 */
	public void setSptExportDatetime(Timestamp sptExportDatetime) {
		this.sptExportDatetime = sptExportDatetime;
	}

	/**
	 * @return sptExportAllcnt
	 */
	@Column("spt_export_allcnt")
	public Integer getSptExportAllcnt() {
		return sptExportAllcnt;
	}

	/**
	 * @param sptExportAllcnt 設定する sptExportAllcnt
	 */
	public void setSptExportAllcnt(Integer sptExportAllcnt) {
		this.sptExportAllcnt = sptExportAllcnt;
	}

	/**
	 * @return sptExportCnt
	 */
	@Column("spt_export_cnt")
	public Integer getSptExportCnt() {
		return sptExportCnt;
	}

	/**
	 * @param sptExportCnt 設定する sptExportCnt
	 */
	public void setSptExportCnt(Integer sptExportCnt) {
		this.sptExportCnt = sptExportCnt;
	}

	/**
	 * @return sptExportErrcnt
	 */
	@Column("spt_export_errcnt")
	public Integer getSptExportErrcnt() {
		return sptExportErrcnt;
	}

	/**
	 * @param sptExportErrcnt 設定する sptExportErrcnt
	 */
	public void setSptExportErrcnt(Integer sptExportErrcnt) {
		this.sptExportErrcnt = sptExportErrcnt;
	}

	/**
	 * @return sptExportPercent
	 */
	@Column("spt_export_percent")
	public Integer getSptExportPercent() {
		return sptExportPercent;
	}

	/**
	 * @param sptExportPercent 設定する sptExportPercent
	 */
	public void setSptExportPercent(Integer sptExportPercent) {
		this.sptExportPercent = sptExportPercent;
	}

	/**
	 * @return sptImportStatus
	 */
	@Column("spt_import_status")
	public String getSptImportStatus() {
		return sptImportStatus;
	}

	/**
	 * @param sptImportStatus 設定する sptImportStatus
	 */
	public void setSptImportStatus(String sptImportStatus) {
		this.sptImportStatus = sptImportStatus;
	}

	/**
	 * @return sptImportDatetime
	 */
	@Column("spt_import_datetime")
	public Timestamp getSptImportDatetime() {
		return sptImportDatetime;
	}

	/**
	 * @param sptImportDatetime 設定する sptImportDatetime
	 */
	public void setSptImportDatetime(Timestamp sptImportDatetime) {
		this.sptImportDatetime = sptImportDatetime;
	}

	/**
	 * @return sptImportAllcnt
	 */
	@Column("spt_import_allcnt")
	public Integer getSptImportAllcnt() {
		return sptImportAllcnt;
	}

	/**
	 * @param sptImportAllcnt 設定する sptImportAllcnt
	 */
	public void setSptImportAllcnt(Integer sptImportAllcnt) {
		this.sptImportAllcnt = sptImportAllcnt;
	}

	/**
	 * @return sptImportCnt
	 */
	@Column("spt_import_cnt")
	public Integer getSptImportCnt() {
		return sptImportCnt;
	}

	/**
	 * @param sptImportCnt 設定する sptImportCnt
	 */
	public void setSptImportCnt(Integer sptImportCnt) {
		this.sptImportCnt = sptImportCnt;
	}

	/**
	 * @return sptImportErrcnt
	 */
	@Column("spt_import_errcnt")
	public Integer getSptImportErrcnt() {
		return sptImportErrcnt;
	}

	/**
	 * @param sptImportErrcnt 設定する sptImportErrcnt
	 */
	public void setSptImportErrcnt(Integer sptImportErrcnt) {
		this.sptImportErrcnt = sptImportErrcnt;
	}

	/**
	 * @return sptImportPercent
	 */
	@Column("spt_import_percent")
	public Integer getSptImportPercent() {
		return sptImportPercent;
	}

	/**
	 * @param sptImportPercent 設定する sptImportPercent
	 */
	public void setSptImportPercent(Integer sptImportPercent) {
		this.sptImportPercent = sptImportPercent;
	}

	/**
	 * @return sptImportFile
	 */
	@Column("spt_import_file")
	public String getSptImportFile() {
		return sptImportFile;
	}

	/**
	 * @param sptImportFile 設定する sptImportFile
	 */
	public void setSptImportFile(String sptImportFile) {
		this.sptImportFile = sptImportFile;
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

	public String getSptImportStatusName() {
		return sptImportStatusName;
	}

	public void setSptImportStatusName(String sptImportStatusName) {
		this.sptImportStatusName = sptImportStatusName;
	}

	public String getSptImportResult() {
		return sptImportResult;
	}

	public void setSptImportResult(String sptImportResult) {
		this.sptImportResult = sptImportResult;
	}

	public String getSptExportResult() {
		return sptExportResult;
	}

	public void setSptExportResult(String sptExportResult) {
		this.sptExportResult = sptExportResult;
	}

	public String getSptExportStatusName() {
		return sptExportStatusName;
	}

	public void setSptExportStatusName(String sptExportStatusName) {
		this.sptExportStatusName = sptExportStatusName;
	}
	public boolean isSptExportExist() {
		return sptExportExist;
	}

	public void setSptExportExist(boolean sptExportExist) {
		this.sptExportExist = sptExportExist;
	}

	public String getSptExportDatetimeStr(){
		if(sptExportDatetime != null) return GrDate.timestampToStr(sptExportDatetime, "yyyy年MM月dd日 HH時mm分");
		else return "";
	}

}
