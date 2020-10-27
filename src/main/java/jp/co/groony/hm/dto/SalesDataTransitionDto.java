package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import jp.co.groony.util.GrDate;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="sales_data_transition")
public class SalesDataTransitionDto implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private int companyCd;

	private String sdtExportStatus;
	
	private Timestamp sdtExportDatetime;
	
	private Integer sdtExportAllcnt;
	
	private Integer sdtExportCnt;
	
	private Integer sdtExportErrcnt;
	
	private Integer sdtExportPercent;
	
	private String sdtImportStatus;
	
	private Timestamp sdtImportDatetime;
	
	private Integer sdtImportAllcnt;
	
	private Integer sdtImportCnt;
	
	private Integer sdtImportErrcnt;
	
	private Integer sdtImportPercent;
	
	private String sdtImportFile;
	
	private String regUser;
	
	private String sdtImportDetailFile;
	
	private Timestamp regDate;
	
	private String updUser;
	
	private Timestamp timestamp;

	
/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/
	/**
	 * インポート処理ステータス名称
	 */
	private String sdtImportStatusName;
	/**
	 * インポート処理結果ファイルの内容
	 */
	private String sdtImportResult;
	/**
	 * エクスポート処理ステータス名称
	 */
	private String sdtExportStatusName;
	/**
	 * エクスポート処理結果ファイルの内容
	 */
	private String sdtExportResult;
	/**
	 * エクスポートファイルの有無
	 */
	private boolean sdtExportExist;

	/**
	 * 顧客データインポート日付
	 */
	private String sdtImportDatetimeStr;
	/**
	 * 顧客データエクスポート日付
	 */
	private String sdtExportDatetimeStr;	
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	
	@Column("company_cd")
	public int getCompanyCd() {
		return companyCd;
	}

	public void setCompanyCd(int companyCd) {
		this.companyCd = companyCd;
	}

	@Column("sdt_export_status")
	public String getSdtExportStatus() {
		return sdtExportStatus;
	}

	public void setSdtExportStatus(String sdtExportStatus) {
		this.sdtExportStatus = sdtExportStatus;
	}

	@Column("sdt_export_datetime")
	public Timestamp getSdtExportDatetime() {
		return sdtExportDatetime;
	}

	public void setSdtExportDatetime(Timestamp sdtExportDatetime) {
		this.sdtExportDatetime = sdtExportDatetime;
	}

	@Column("sdt_export_allcnt")
	public Integer getSdtExportAllcnt() {
		return sdtExportAllcnt;
	}

	public void setSdtExportAllcnt(Integer sdtExportAllcnt) {
		this.sdtExportAllcnt = sdtExportAllcnt;
	}

	@Column("sdt_export_cnt")
	public Integer getSdtExportCnt() {
		return sdtExportCnt;
	}

	public void setSdtExportCnt(Integer sdtExportCnt) {
		this.sdtExportCnt = sdtExportCnt;
	}

	@Column("sdt_export_errcnt")
	public Integer getSdtExportErrcnt() {
		return sdtExportErrcnt;
	}

	public void setSdtExportErrcnt(Integer sdtExportErrcnt) {
		this.sdtExportErrcnt = sdtExportErrcnt;
	}

	@Column("sdt_export_percent")
	public Integer getSdtExportPercent() {
		return sdtExportPercent;
	}

	public void setSdtExportPercent(Integer sdtExportPercent) {
		this.sdtExportPercent = sdtExportPercent;
	}

	@Column("sdt_import_status")
	public String getSdtImportStatus() {
		return sdtImportStatus;
	}

	public void setSdtImportStatus(String sdtImportStatus) {
		this.sdtImportStatus = sdtImportStatus;
	}

	@Column("sdt_import_datetime")
	public Timestamp getSdtImportDatetime() {
		return sdtImportDatetime;
	}

	public void setSdtImportDatetime(Timestamp sdtImportDatetime) {
		this.sdtImportDatetime = sdtImportDatetime;
	}

	@Column("sdt_import_allcnt")
	public Integer getSdtImportAllcnt() {
		return sdtImportAllcnt;
	}

	public void setSdtImportAllcnt(Integer sdtImportAllcnt) {
		this.sdtImportAllcnt = sdtImportAllcnt;
	}

	@Column("sdt_import_cnt")
	public Integer getSdtImportCnt() {
		return sdtImportCnt;
	}

	public void setSdtImportCnt(Integer sdtImportCnt) {
		this.sdtImportCnt = sdtImportCnt;
	}

	@Column("sdt_import_errcnt")
	public Integer getSdtImportErrcnt() {
		return sdtImportErrcnt;
	}

	public void setSdtImportErrcnt(Integer sdtImportErrcnt) {
		this.sdtImportErrcnt = sdtImportErrcnt;
	}

	@Column("sdt_import_percent")
	public Integer getSdtImportPercent() {
		return sdtImportPercent;
	}

	public void setSdtImportPercent(Integer sdtImportPercent) {
		this.sdtImportPercent = sdtImportPercent;
	}

	@Column("sdt_import_file")
	public String getSdtImportFile() {
		return sdtImportFile;
	}

	public void setSdtImportFile(String sdtImportFile) {
		this.sdtImportFile = sdtImportFile;
	}

	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	@Column("sdt_import_detail_file")
	public String getSdtImportDetailFile() {
		return sdtImportDetailFile;
	}

	public void setSdtImportDetailFile(String sdtImportDetailFile) {
		this.sdtImportDetailFile = sdtImportDetailFile;
	}

	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	@Column("upd_date")
	public Timestamp getUpdDate() {
		return timestamp;
	}

	public void setUpdDate(Timestamp updDate) {
		this.timestamp = updDate;
	}

	/**
	 * @return sdtImportStatusName
	 */
	@Column("salesImportStatusName")
	public String getSdtImportStatusName() {
		return sdtImportStatusName;
	}

	/**
	 * 
	 * @param sdtImportStatusName
	 */
	public void setSdtImportStatusName(String sdtImportStatusName) {
		this.sdtImportStatusName = sdtImportStatusName;
	}

	/**
	 * 
	 * @return sdtImportResult
	 */
	public String getSdtImportResult() {
		return sdtImportResult;
	}	
	
	/**
	 * 
	 * @param sdtImportResult
	 */
	public void setSdtImportResult(String sdtImportResult) {
		this.sdtImportResult = sdtImportResult;
	}	

	/**
	 * 
	 * @return
	 */
	public String getSdtExportResult() {
		return sdtExportResult;
	}

	/**
	 * 
	 * @param sdtExportResult
	 */
	public void setSdtExportResult(String sdtExportResult) {
		this.sdtExportResult = sdtExportResult;
	}

	/**
	 * 
	 * @return
	 */
	@Column("salesExportStatusName")
	public String getSdtExportStatusName() {
		return sdtExportStatusName;
	}

	/**
	 * 
	 * @param sdtExportStatusName
	 */
	public void setSdtExportStatusName(String sdtExportStatusName) {
		this.sdtExportStatusName = sdtExportStatusName;
	}
	
	/**
	 * 
	 * @return
	 */
	public boolean isSdtExportExist() {
		return sdtExportExist;
	}

	/**
	 * 
	 * @param gdtExportExist
	 */
	public void setSdtExportExist(boolean sdtExportExist) {
		this.sdtExportExist = sdtExportExist;
	}

	/**
	 * @return exportDatetimeStr
	 */
	public String getExportDatetimeStr() {
		this.sdtExportDatetimeStr = GrDate.timestampToStr( this.sdtExportDatetime, "yyyy年MM月dd日 HH時mm分" );
		return this.sdtExportDatetimeStr;
	}

	/**
	 * @param exportDatetimeStr 設定する exportDatetimeStr
	 */
	public void setExportDatetimeStr(String sdtExportDatetimeStr) {
		this.sdtExportDatetimeStr = sdtExportDatetimeStr;
	}

	/**
	 * @return inportDatetimeStr
	 */
	public String getInportDatetimeStr() {
		this.sdtImportDatetimeStr = GrDate.timestampToStr( this.sdtImportDatetime, "yyyy年MM月dd日 HH時mm分" );
		return this.sdtImportDatetimeStr;
	}

	/**
	 * @param inportDatetimeStr 設定する inportDatetimeStr
	 */
	public void setInportDatetimeStr(String sdtImportDatetimeStr) {
		this.sdtImportDatetimeStr = sdtImportDatetimeStr;
	}
	
	
}
