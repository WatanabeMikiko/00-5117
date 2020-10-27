package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import jp.co.groony.util.GrDate;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="ec_sales_temporary_data_transition")
public class EcSalesTemporaryDataTransition implements Serializable {

	private static final long serialVersionUID = -8976204995578682550L;

	private Integer companyCd;
	private String ecstExportStatus;
	private Timestamp ecstExportDatetime;
	private Integer ecstExportAllcnt;
	private Integer ecstExportCnt;
	private Integer ecstExportErrcnt;
	private Integer ecstExportPercent;
	private String ecstImportStatus;
	private Timestamp ecstImportDatetime;
	private Integer ecstImportAllcnt;
	private Integer ecstImportCnt;
	private Integer ecstImportErrcnt;
	private Integer ecstImportPercent;
	private String ecstImportFile;
	private String regUser;
	private Timestamp regDate;
	private String updUser;
	private Timestamp timestamp;
	private String ecstExportResult;
	private boolean ecstExportExist;
	private String ecstExportDatetimeStr;

	/**
	 * エクスポート処理ステータス名称
	 */
	private String ecstExportStatusName;

	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	@Column("ecst_export_status")
	public String getEcstExportStatus() {
		return ecstExportStatus;
	}

	public void setEcstExportStatus(String ecstExportStatus) {
		this.ecstExportStatus = ecstExportStatus;
	}

	@Column("ecst_export_datetime")
	public Timestamp getEcstExportDatetime() {
		return ecstExportDatetime;
	}

	public void setEcstExportDatetime(Timestamp ecstExportDatetime) {
		this.ecstExportDatetime = ecstExportDatetime;
	}

	@Column("ecst_export_allcnt")
	public Integer getEcstExportAllcnt() {
		return ecstExportAllcnt;
	}

	public void setEcstExportAllcnt(Integer ecstExportAllcnt) {
		this.ecstExportAllcnt = ecstExportAllcnt;
	}

	@Column("ecst_export_cnt")
	public Integer getEcstExportCnt() {
		return ecstExportCnt;
	}

	public void setEcstExportCnt(Integer ecstExportCnt) {
		this.ecstExportCnt = ecstExportCnt;
	}

	@Column("ecst_export_errcnt")
	public Integer getEcstExportErrcnt() {
		return ecstExportErrcnt;
	}

	public void setEcstExportErrcnt(Integer ecstExportErrcnt) {
		this.ecstExportErrcnt = ecstExportErrcnt;
	}

	@Column("ecst_export_percent")
	public Integer getEcstExportPercent() {
		return ecstExportPercent;
	}

	public void setEcstExportPercent(Integer ecstExportPercent) {
		this.ecstExportPercent = ecstExportPercent;
	}

	@Column("ecst_import_status")
	public String getEcstImportStatus() {
		return ecstImportStatus;
	}

	public void setEcstImportStatus(String ecstImportStatus) {
		this.ecstImportStatus = ecstImportStatus;
	}

	@Column("ecst_import_datetime")
	public Timestamp getEcstImportDatetime() {
		return ecstImportDatetime;
	}

	public void setEcstImportDatetime(Timestamp ecstImportDatetime) {
		this.ecstImportDatetime = ecstImportDatetime;
	}

	@Column("ecst_import_allcnt")
	public Integer getEcstImportAllcnt() {
		return ecstImportAllcnt;
	}

	public void setEcstImportAllcnt(Integer ecstImportAllcnt) {
		this.ecstImportAllcnt = ecstImportAllcnt;
	}

	@Column("ecst_import_cnt")
	public Integer getEcstImportCnt() {
		return ecstImportCnt;
	}

	public void setEcstImportCnt(Integer ecstImportCnt) {
		this.ecstImportCnt = ecstImportCnt;
	}

	@Column("ecst_import_errcnt")
	public Integer getEcstImportErrcnt() {
		return ecstImportErrcnt;
	}

	public void setEcstImportErrcnt(Integer ecstImportErrcnt) {
		this.ecstImportErrcnt = ecstImportErrcnt;
	}

	@Column("ecst_import_percent")
	public Integer getEcstImportPercent() {
		return ecstImportPercent;
	}

	public void setEcstImportPercent(Integer ecstImportPercent) {
		this.ecstImportPercent = ecstImportPercent;
	}

	@Column("ecst_import_file")
	public String getEcstImportFile() {
		return ecstImportFile;
	}

	public void setEcstImportFile(String ecstImportFile) {
		this.ecstImportFile = ecstImportFile;
	}

	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	public void setRegUser(String regUser) {
		this.regUser = regUser;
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
	 * @return ecstExportResult
	 */
	public String getEcstExportResult() {
		return ecstExportResult;
	}

	/**
	 * @param ecstExportResult セットする ecstExportResult
	 */
	public void setEcstExportResult(String ecstExportResult) {
		this.ecstExportResult = ecstExportResult;
	}

	/**
	 * @return ecstExportExist
	 */
	public boolean getEcstExportExist() {
		return ecstExportExist;
	}

	/**
	 * @param ecstExportExist セットする ecstExportExist
	 */
	public void setEcstExportExist(boolean ecstExportExist) {
		this.ecstExportExist = ecstExportExist;
	}

	/**
	 * @return ecstExportStatusName
	 */
	public String getEcstExportStatusName() {
		return ecstExportStatusName;
	}

	/**
	 * @param ecstExportStatusName セットする ecstExportStatusName
	 */
	public void setEcstExportStatusName(String ecstExportStatusName) {
		this.ecstExportStatusName = ecstExportStatusName;
	}

	/**
	 * @return ecstExportDatetimeStr
	 */
	public String getEcstExportDatetimeStr() {
		if(ecstExportDatetime != null) return GrDate.timestampToStr(ecstExportDatetime, "yyyy年MM月dd日 HH時mm分");
		else return "";
	}

	/**
	 * @param ecstExportDatetimeStr セットする ecstExportDatetimeStr
	 */
	public void setEcstExportDatetimeStr(String ecstExportDatetimeStr) {
		this.ecstExportDatetimeStr = ecstExportDatetimeStr;
	}
}
