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
 * 売掛金インポート情報移行管理DTO
 * @author k.watabe
 *
 */
@Bean(table="hire_purchase_import_data_transition")
public class HirePurchaseImportDataTransitionDto implements Serializable{

	/**
	 *
	 */
	private static final long serialVersionUID = -934401403077554115L;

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
	private String hdtImportStatus;

	/**
	 *
	 */
	private Timestamp hdtImportDatetime;

	/**
	 *
	 */
	private String hdtImportDatetimeStr;

	/**
	 *
	 */
	private Integer hdtImportAllcnt;

	/**
	 *
	 */
	private Integer hdtImportCnt;

	/**
	 *
	 */
	private Integer hdtImportErrcnt;

	/**
	 *
	 */
	private Integer hdtImportPercent;

	/**
	 *
	 */
	private String hdtImportFile;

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
	private Timestamp updDate;

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/
	/**
	 * インポート処理ステータス名称
	 */
	private String hdtImportStatusName;
	/**
	 * インポート処理結果ファイルの内容
	 */
	private String hdtImportResult;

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
			this.updDate = timestamp;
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
	 * @return hdtImportStatus
	 */
	@Column("hdt_import_status")
	public String getHdtImportStatus() {
		return hdtImportStatus;
	}

	/**
	 * @param hdtImportStatus 設定する hdtImportStatus
	 */
	public void setHdtImportStatus(String hdtImportStatus) {
		this.hdtImportStatus = hdtImportStatus;
	}

	/**
	 * @return hdtImportDatetime
	 */
	@Column("hdt_import_datetime")
	public Timestamp getHdtImportDatetime() {
		return hdtImportDatetime;
	}

	/**
	 * @param hdtImportDatetime 設定する hdtImportDatetime
	 */
	public void setHdtImportDatetime(Timestamp hdtImportDatetime) {
		this.hdtImportDatetime = hdtImportDatetime;
	}

	/**
	 * @return hdtImportAllcnt
	 */
	@Column("hdt_import_allcnt")
	public Integer getHdtImportAllcnt() {
		return hdtImportAllcnt;
	}

	/**
	 * @param hdtImportAllcnt 設定する hdtImportAllcnt
	 */
	public void setHdtImportAllcnt(Integer hdtImportAllcnt) {
		this.hdtImportAllcnt = hdtImportAllcnt;
	}

	/**
	 * @return hdtImportCnt
	 */
	@Column("hdt_import_cnt")
	public Integer getHdtImportCnt() {
		return hdtImportCnt;
	}

	/**
	 * @param hdtImportCnt 設定する hdtImportCnt
	 */
	public void setHdtImportCnt(Integer hdtImportCnt) {
		this.hdtImportCnt = hdtImportCnt;
	}

	/**
	 * @return hdtImportErrcnt
	 */
	@Column("hdt_import_errcnt")
	public Integer getHdtImportErrcnt() {
		return hdtImportErrcnt;
	}

	/**
	 * @param hdtImportErrcnt 設定する hdtImportErrcnt
	 */
	public void setHdtImportErrcnt(Integer hdtImportErrcnt) {
		this.hdtImportErrcnt = hdtImportErrcnt;
	}

	/**
	 * @return hdtImportPercent
	 */
	@Column("hdt_import_percent")
	public Integer getHdtImportPercent() {
		return hdtImportPercent;
	}

	/**
	 * @param hdtImportPercent 設定する hdtImportPercent
	 */
	public void setHdtImportPercent(Integer hdtImportPercent) {
		this.hdtImportPercent = hdtImportPercent;
	}

	/**
	 * @return hdtImportFile
	 */
	@Column("hdt_import_file")
	public String getHdtImportFile() {
		return hdtImportFile;
	}

	/**
	 * @param hdtImportFile 設定する hdtImportFile
	 */
	public void setHdtImportFile(String hdtImportFile) {
		this.hdtImportFile = hdtImportFile;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate 設定する updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

	public String getHdtImportStatusName() {
		return hdtImportStatusName;
	}

	public void setHdtImportStatusName(String hdtImportStatusName) {
		this.hdtImportStatusName = hdtImportStatusName;
	}

	public String getHdtImportResult() {
		return hdtImportResult;
	}

	public void setHdtImportResult(String hdtImportResult) {
		this.hdtImportResult = hdtImportResult;
	}
	/**
	 * @return inportDatetimeStr
	 */
	public String getHdtImportDatetimeStr() {
		this.hdtImportDatetimeStr = GrDate.timestampToStr(this.hdtImportDatetime, "yyyy年MM月dd日 HH時mm分" );
		return this.hdtImportDatetimeStr;
	}
}