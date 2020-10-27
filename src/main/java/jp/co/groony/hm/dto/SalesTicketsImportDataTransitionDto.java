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
 * 販売済チケットインポート情報移行管理
 *
 * @author h.ikemoto
 *
 */
@Bean(table="sales_tickets_import_data_transition")
public class SalesTicketsImportDataTransitionDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 6156834121468925276L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private String tdtTicketsKbn;
	/**
	 *
	 */
	private String tdtImportStatus;
	/**
	 *
	 */
	private Timestamp tdtImportDatetime;
	/**
	 *
	 */
	private Integer tdtImportAllcnt;
	/**
	 *
	 */
	private Integer tdtImportCnt;
	/**
	 *
	 */
	private Integer tdtImportErrcnt;
	/**
	 *
	 */
	private Integer tdtImportPercent;
	/**
	 *
	 */
	private String tdtImportFile;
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
	private String tdtImportStatusName;
	/**
	 * インポート処理結果ファイルの内容
	 */
	private String tdtImportResult;

	/**
	 *
	 */
	private String tdtImportDatetimeStr;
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
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return tdtTicketsKbn
	 */
	@Column("tdt_tickets_kbn")
	public String getTdtTicketsKbn() {
		return tdtTicketsKbn;
	}

	/**
	 * @param tdtTicketsKbn セットする tdtTicketsKbn
	 */
	public void setTdtTicketsKbn(String tdtTicketsKbn) {
		this.tdtTicketsKbn = tdtTicketsKbn;
	}

	/**
	 * @return tdtImportStatus
	 */
	@Column("tdt_import_status")
	public String getTdtImportStatus() {
		return tdtImportStatus;
	}

	/**
	 * @param tdtImportStatus セットする tdtImportStatus
	 */
	public void setTdtImportStatus(String tdtImportStatus) {
		this.tdtImportStatus = tdtImportStatus;
	}

	/**
	 * @return tdtImportDatetime
	 */
	@Column("tdt_import_datetime")
	public Timestamp getTdtImportDatetime() {
		return tdtImportDatetime;
	}

	/**
	 * @param tdtImportDatetime セットする tdtImportDatetime
	 */
	public void setTdtImportDatetime(Timestamp tdtImportDatetime) {
		this.tdtImportDatetime = tdtImportDatetime;
	}

	/**
	 * @return tdtImportAllcnt
	 */
	@Column("tdt_import_allcnt")
	public Integer getTdtImportAllcnt() {
		return tdtImportAllcnt;
	}

	/**
	 * @param tdtImportAllcnt セットする tdtImportAllcnt
	 */
	public void setTdtImportAllcnt(Integer tdtImportAllcnt) {
		this.tdtImportAllcnt = tdtImportAllcnt;
	}

	/**
	 * @return tdtImportCnt
	 */
	@Column("tdt_import_cnt")
	public Integer getTdtImportCnt() {
		return tdtImportCnt;
	}

	/**
	 * @param tdtImportCnt セットする tdtImportCnt
	 */
	public void setTdtImportCnt(Integer tdtImportCnt) {
		this.tdtImportCnt = tdtImportCnt;
	}

	/**
	 * @return tdtImportErrcnt
	 */
	@Column("tdt_import_errcnt")
	public Integer getTdtImportErrcnt() {
		return tdtImportErrcnt;
	}

	/**
	 * @param tdtImportErrcnt セットする tdtImportErrcnt
	 */
	public void setTdtImportErrcnt(Integer tdtImportErrcnt) {
		this.tdtImportErrcnt = tdtImportErrcnt;
	}

	/**
	 * @return tdtImportPercent
	 */
	@Column("tdt_import_percent")
	public Integer getTdtImportPercent() {
		return tdtImportPercent;
	}

	/**
	 * @param tdtImportPercent セットする tdtImportPercent
	 */
	public void setTdtImportPercent(Integer tdtImportPercent) {
		this.tdtImportPercent = tdtImportPercent;
	}

	/**
	 * @return tdtImportFile
	 */
	@Column("tdt_import_file")
	public String getTdtImportFile() {
		return tdtImportFile;
	}

	/**
	 * @param tdtImportFile セットする tdtImportFile
	 */
	public void setTdtImportFile(String tdtImportFile) {
		this.tdtImportFile = tdtImportFile;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	public String getTdtImportStatusName() {
		return tdtImportStatusName;
	}

	public void setTdtImportStatusName(String tdtImportStatusName) {
		this.tdtImportStatusName = tdtImportStatusName;
	}

	public String getTdtImportResult() {
		return tdtImportResult;
	}

	public void setTdtImportResult(String tdtImportResult) {
		this.tdtImportResult = tdtImportResult;
	}
	/**
	 * @return inportDatetimeStr
	 */
	public String getTdtImportDatetimeStr() {
		this.tdtImportDatetimeStr = GrDate.timestampToStr(this.tdtImportDatetime, "yyyy年MM月dd日 HH時mm分" );
		return this.tdtImportDatetimeStr;
	}
}
