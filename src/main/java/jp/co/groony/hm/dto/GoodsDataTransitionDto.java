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
 * @author Administrator
 *
 */
@Bean(table="goods_data_transition")
public class GoodsDataTransitionDto implements Serializable{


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
	private String gdtExportStatus;

	/**
	 *
	 */
	private Timestamp gdtExportDatetime;

	/**
	 *
	 */
	private Integer gdtExportAllcnt;

	/**
	 *
	 */
	private Integer gdtExportCnt;

	/**
	 *
	 */
	private Integer gdtExportErrcnt;

	/**
	 *
	 */
	private Integer gdtExportPercent;

	/**
	 *
	 */
	private String gdtImportStatus;

	/**
	 *
	 */
	private Timestamp gdtImportDatetime;

	/**
	 *
	 */
	private Integer gdtImportAllcnt;

	/**
	 *
	 */
	private Integer gdtImportCnt;

	/**
	 *
	 */
	private Integer gdtImportErrcnt;

	/**
	 *
	 */
	private Integer gdtImportPercent;

	/**
	 *
	 */
	private String gdtImportFile;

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
	private String gdtImportStatusName;
	/**
	 * インポート処理結果ファイルの内容
	 */
	private String gdtImportResult;
	/**
	 * エクスポート処理ステータス名称
	 */
	private String gdtExportStatusName;
	/**
	 * エクスポート処理結果ファイルの内容
	 */
	private String gdtExportResult;
	/**
	 * エクスポートファイルの有無
	 */
	private boolean gdtExportExist;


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
	 * @return gdtExportStatus
	 */
	@Column("gdt_export_status")
	public String getGdtExportStatus() {
		return gdtExportStatus;
	}

	/**
	 * @param gdtExportStatus 設定する gdtExportStatus
	 */
	public void setGdtExportStatus(String gdtExportStatus) {
		this.gdtExportStatus = gdtExportStatus;
	}

	/**
	 * @return gdtExportDatetime
	 */
	@Column("gdt_export_datetime")
	public Timestamp getGdtExportDatetime() {
		return gdtExportDatetime;
	}

	/**
	 * @param gdtExportDatetime 設定する gdtExportDatetime
	 */
	public void setGdtExportDatetime(Timestamp gdtExportDatetime) {
		this.gdtExportDatetime = gdtExportDatetime;
	}

	/**
	 * @return gdtExportAllcnt
	 */
	@Column("gdt_export_allcnt")
	public Integer getGdtExportAllcnt() {
		return gdtExportAllcnt;
	}

	/**
	 * @param gdtExportAllcnt 設定する gdtExportAllcnt
	 */
	public void setGdtExportAllcnt(Integer gdtExportAllcnt) {
		this.gdtExportAllcnt = gdtExportAllcnt;
	}

	/**
	 * @return gdtExportCnt
	 */
	@Column("gdt_export_cnt")
	public Integer getGdtExportCnt() {
		return gdtExportCnt;
	}

	/**
	 * @param gdtExportCnt 設定する gdtExportCnt
	 */
	public void setGdtExportCnt(Integer gdtExportCnt) {
		this.gdtExportCnt = gdtExportCnt;
	}

	/**
	 * @return gdtExportErrcnt
	 */
	@Column("gdt_export_errcnt")
	public Integer getGdtExportErrcnt() {
		return gdtExportErrcnt;
	}

	/**
	 * @param gdtExportErrcnt 設定する gdtExportErrcnt
	 */
	public void setGdtExportErrcnt(Integer gdtExportErrcnt) {
		this.gdtExportErrcnt = gdtExportErrcnt;
	}

	/**
	 * @return gdtExportPercent
	 */
	@Column("gdt_export_percent")
	public Integer getGdtExportPercent() {
		return gdtExportPercent;
	}

	/**
	 * @param gdtExportPercent 設定する gdtExportPercent
	 */
	public void setGdtExportPercent(Integer gdtExportPercent) {
		this.gdtExportPercent = gdtExportPercent;
	}

	/**
	 * @return gdtImportStatus
	 */
	@Column("gdt_import_status")
	public String getGdtImportStatus() {
		return gdtImportStatus;
	}

	/**
	 * @param gdtImportStatus 設定する gdtImportStatus
	 */
	public void setGdtImportStatus(String gdtImportStatus) {
		this.gdtImportStatus = gdtImportStatus;
	}

	/**
	 * @return gdtImportDatetime
	 */
	@Column("gdt_import_datetime")
	public Timestamp getGdtImportDatetime() {
		return gdtImportDatetime;
	}

	/**
	 * @param gdtImportDatetime 設定する gdtImportDatetime
	 */
	public void setGdtImportDatetime(Timestamp gdtImportDatetime) {
		this.gdtImportDatetime = gdtImportDatetime;
	}

	/**
	 * @return gdtImportAllcnt
	 */
	@Column("gdt_import_allcnt")
	public Integer getGdtImportAllcnt() {
		return gdtImportAllcnt;
	}

	/**
	 * @param gdtImportAllcnt 設定する gdtImportAllcnt
	 */
	public void setGdtImportAllcnt(Integer gdtImportAllcnt) {
		this.gdtImportAllcnt = gdtImportAllcnt;
	}

	/**
	 * @return gdtImportCnt
	 */
	@Column("gdt_import_cnt")
	public Integer getGdtImportCnt() {
		return gdtImportCnt;
	}

	/**
	 * @param gdtImportCnt 設定する gdtImportCnt
	 */
	public void setGdtImportCnt(Integer gdtImportCnt) {
		this.gdtImportCnt = gdtImportCnt;
	}

	/**
	 * @return gdtImportErrcnt
	 */
	@Column("gdt_import_errcnt")
	public Integer getGdtImportErrcnt() {
		return gdtImportErrcnt;
	}

	/**
	 * @param gdtImportErrcnt 設定する gdtImportErrcnt
	 */
	public void setGdtImportErrcnt(Integer gdtImportErrcnt) {
		this.gdtImportErrcnt = gdtImportErrcnt;
	}

	/**
	 * @return gdtImportPercent
	 */
	@Column("gdt_import_percent")
	public Integer getGdtImportPercent() {
		return gdtImportPercent;
	}

	/**
	 * @param gdtImportPercent 設定する gdtImportPercent
	 */
	public void setGdtImportPercent(Integer gdtImportPercent) {
		this.gdtImportPercent = gdtImportPercent;
	}

	/**
	 * @return gdtImportFile
	 */
	@Column("gdt_import_file")
	public String getGdtImportFile() {
		return gdtImportFile;
	}

	/**
	 * @param gdtImportFile 設定する gdtImportFile
	 */
	public void setGdtImportFile(String gdtImportFile) {
		this.gdtImportFile = gdtImportFile;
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

	public String getGdtImportStatusName() {
		return gdtImportStatusName;
	}

	public void setGdtImportStatusName(String gdtImportStatusName) {
		this.gdtImportStatusName = gdtImportStatusName;
	}

	public String getGdtImportResult() {
		return gdtImportResult;
	}

	public void setGdtImportResult(String gdtImportResult) {
		this.gdtImportResult = gdtImportResult;
	}

	public String getGdtExportResult() {
		return gdtExportResult;
	}

	public void setGdtExportResult(String gdtExportResult) {
		this.gdtExportResult = gdtExportResult;
	}

	public String getGdtExportStatusName() {
		return gdtExportStatusName;
	}

	public void setGdtExportStatusName(String gdtExportStatusName) {
		this.gdtExportStatusName = gdtExportStatusName;
	}
	public boolean isGdtExportExist() {
		return gdtExportExist;
	}

	public void setGdtExportExist(boolean gdtExportExist) {
		this.gdtExportExist = gdtExportExist;
	}

	public String getGdtExportDatetimeStr(){
		if(gdtExportDatetime != null) return GrDate.timestampToStr(gdtExportDatetime, "yyyy年MM月dd日 HH時mm分");
		else return "";
	}

}
