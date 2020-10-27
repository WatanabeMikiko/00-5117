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
 * メールテンプレートデータ移行管理TBL DTO
 * @author ootsubo
 *
 */
@Bean(table="mail_template_data_transition")
public class MailTemplateDataTransitionDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2452815664222443558L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * エクスポートステータス
	 */
	private String mailTmpExportStatus;

	/**
	 * エクスポート日時
	 */
	private Timestamp mailTmpExportDatetime;

	/**
	 * エクスポート予定件数
	 */
	private Integer mailTmpExportAllcnt;

	/**
	 * エクスポート済み件数
	 */
	private Integer mailTmpExportCnt;

	/**
	 * エクスポートエラー件数
	 */
	private Integer mailTmpExportErrcnt;

	/**
	 * エクスポート進捗(%)
	 */
	private Integer mailTmpExportPercent;

	/**
	 * インポートステータス
	 */
	private String mailTmpImportStatus;

	/**
	 * インポート日時
	 */
	private Timestamp mailTmpImportDatetime;

	/**
	 * インポート予定件数
	 */
	private Integer mailTmpImportAllcnt;

	/**
	 * インポート済み件数
	 */
	private Integer mailTmpImportCnt;

	/**
	 * インポートエラー件数
	 */
	private Integer mailTmpImportErrcnt;

	/**
	 * インポート進捗(%)
	 */
	private Integer mailTmpImportPercent;

	/**
	 * インポートファイル名
	 */
	private String mailTmpImportFile;

	/**
	 * 登録ユーザ
	 */
	private String regUser;

	/**
	 * 登録日時
	 */
	private Timestamp regDate;

	/**
	 * 更新ユーザ
	 */
	private String updUser;

	/**
	 * 更新日時
	 */
	private Timestamp timestamp;

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/
	/**
	 * インポート処理ステータス名称
	 */
	private String mailTmpImportStatusName;
	/**
	 * インポート処理結果ファイルの内容
	 */
	private String mailTmpImportResult;
	/**
	 * エクスポート処理ステータス名称
	 */
	private String mailTmpExportStatusName;
	/**
	 * エクスポート処理結果ファイルの内容
	 */
	private String mailTmpExportResult;
	/**
	 * エクスポートファイルの有無
	 */
	private boolean mailTmpExportExist;
	
	/**
	 * エクスポート日時
	 */
	private String mailTmpExportDatetimeStr;

	/**
	 * インポート日時
	 */
	private String mailTmpImportDatetimeStr;
		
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
	 * @return mailTmpExportStatus
	 */
	@Column("mail_tmp_export_status")
	public String getMailTmpExportStatus() {
		return mailTmpExportStatus;
	}

	/**
	 * @param mailTmpExportStatus 設定する mailTmpExportStatus
	 */
	public void setMailTmpExportStatus(String mailTmpExportStatus) {
		this.mailTmpExportStatus = mailTmpExportStatus;
	}

	/**
	 * @return mailTmpExportDatetime
	 */
	@Column("mail_tmp_export_datetime")
	public Timestamp getMailTmpExportDatetime() {
		return mailTmpExportDatetime;
	}

	/**
	 * @param mailTmpExportDatetime 設定する mailTmpExportDatetime
	 */
	public void setMailTmpExportDatetime(Timestamp mailTmpExportDatetime) {
		this.mailTmpExportDatetime = mailTmpExportDatetime;
	}

	/**
	 * @return mailTmpExportAllcnt
	 */
	@Column("mail_tmp_export_allcnt")
	public Integer getMailTmpExportAllcnt() {
		return mailTmpExportAllcnt;
	}

	/**
	 * @param mailTmpExportAllcnt 設定する mailTmpExportAllcnt
	 */
	public void setMailTmpExportAllcnt(Integer mailTmpExportAllcnt) {
		this.mailTmpExportAllcnt = mailTmpExportAllcnt;
	}

	/**
	 * @return mailTmpExportCnt
	 */
	@Column("mail_tmp_export_cnt")
	public Integer getMailTmpExportCnt() {
		return mailTmpExportCnt;
	}

	/**
	 * @param mailTmpExportCnt 設定する mailTmpExportCnt
	 */
	public void setMailTmpExportCnt(Integer mailTmpExportCnt) {
		this.mailTmpExportCnt = mailTmpExportCnt;
	}

	/**
	 * @return mailTmpExportErrcnt
	 */
	@Column("mail_tmp_export_errcnt")
	public Integer getMailTmpExportErrcnt() {
		return mailTmpExportErrcnt;
	}

	/**
	 * @param mailTmpExportErrcnt 設定する mailTmpExportErrcnt
	 */
	public void setMailTmpExportErrcnt(Integer mailTmpExportErrcnt) {
		this.mailTmpExportErrcnt = mailTmpExportErrcnt;
	}

	/**
	 * @return mailTmpExportPercent
	 */
	@Column("mail_tmp_export_percent")
	public Integer getMailTmpExportPercent() {
		return mailTmpExportPercent;
	}

	/**
	 * @param mailTmpExportPercent 設定する mailTmpExportPercent
	 */
	public void setMailTmpExportPercent(Integer mailTmpExportPercent) {
		this.mailTmpExportPercent = mailTmpExportPercent;
	}

	/**
	 * @return mailTmpImportStatus
	 */
	@Column("mail_tmp_import_status")
	public String getMailTmpImportStatus() {
		return mailTmpImportStatus;
	}

	/**
	 * @param mailTmpImportStatus 設定する mailTmpImportStatus
	 */
	public void setMailTmpImportStatus(String mailTmpImportStatus) {
		this.mailTmpImportStatus = mailTmpImportStatus;
	}

	/**
	 * @return mailTmpImportDatetime
	 */
	@Column("mail_tmp_import_datetime")
	public Timestamp getMailTmpImportDatetime() {
		return mailTmpImportDatetime;
	}

	/**
	 * @param mailTmpImportDatetime 設定する mailTmpImportDatetime
	 */
	public void setMailTmpImportDatetime(Timestamp mailTmpImportDatetime) {
		this.mailTmpImportDatetime = mailTmpImportDatetime;
	}

	/**
	 * @return mailTmpImportAllcnt
	 */
	@Column("mail_tmp_import_allcnt")
	public Integer getMailTmpImportAllcnt() {
		return mailTmpImportAllcnt;
	}

	/**
	 * @param mailTmpImportAllcnt 設定する mailTmpImportAllcnt
	 */
	public void setMailTmpImportAllcnt(Integer mailTmpImportAllcnt) {
		this.mailTmpImportAllcnt = mailTmpImportAllcnt;
	}

	/**
	 * @return mailTmpImportCnt
	 */
	@Column("mail_tmp_import_cnt")
	public Integer getMailTmpImportCnt() {
		return mailTmpImportCnt;
	}

	/**
	 * @param mailTmpImportCnt 設定する mailTmpImportCnt
	 */
	public void setMailTmpImportCnt(Integer mailTmpImportCnt) {
		this.mailTmpImportCnt = mailTmpImportCnt;
	}

	/**
	 * @return mailTmpImportErrcnt
	 */
	@Column("mail_tmp_import_errcnt")
	public Integer getMailTmpImportErrcnt() {
		return mailTmpImportErrcnt;
	}

	/**
	 * @param mailTmpImportErrcnt 設定する mailTmpImportErrcnt
	 */
	public void setMailTmpImportErrcnt(Integer mailTmpImportErrcnt) {
		this.mailTmpImportErrcnt = mailTmpImportErrcnt;
	}

	/**
	 * @return mailTmpImportPercent
	 */
	@Column("mail_tmp_import_percent")
	public Integer getMailTmpImportPercent() {
		return mailTmpImportPercent;
	}

	/**
	 * @param mailTmpImportPercent 設定する mailTmpImportPercent
	 */
	public void setMailTmpImportPercent(Integer mailTmpImportPercent) {
		this.mailTmpImportPercent = mailTmpImportPercent;
	}

	/**
	 * @return mailTmpImportFile
	 */
	@Column("mail_tmp_import_file")
	public String getMailTmpImportFile() {
		return mailTmpImportFile;
	}

	/**
	 * @param mailTmpImportFile 設定する mailTmpImportFile
	 */
	public void setMailTmpImportFile(String mailTmpImportFile) {
		this.mailTmpImportFile = mailTmpImportFile;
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
	 * @return mailTmpExportExist
	 */
	public boolean isMailTmpExportExist() {
		return mailTmpExportExist;
	}

	/**
	 * @param mailTmpExportExist 設定する mailTmpExportExist
	 */
	public void setMailTmpExportExist(boolean mailTmpExportExist) {
		this.mailTmpExportExist = mailTmpExportExist;
	}

	/**
	 * @return mailTmpExportResult
	 */
	public String getMailTmpExportResult() {
		return mailTmpExportResult;
	}

	/**
	 * @param mailTmpExportResult 設定する mailTmpExportResult
	 */
	public void setMailTmpExportResult(String mailTmpExportResult) {
		this.mailTmpExportResult = mailTmpExportResult;
	}

	/**
	 * @return mailTmpExportStatusName
	 */
	public String getMailTmpExportStatusName() {
		return mailTmpExportStatusName;
	}

	/**
	 * @param mailTmpExportStatusName 設定する mailTmpExportStatusName
	 */
	public void setMailTmpExportStatusName(String mailTmpExportStatusName) {
		this.mailTmpExportStatusName = mailTmpExportStatusName;
	}

	/**
	 * @return mailTmpImportResult
	 */
	public String getMailTmpImportResult() {
		return mailTmpImportResult;
	}

	/**
	 * @param mailTmpImportResult 設定する mailTmpImportResult
	 */
	public void setMailTmpImportResult(String mailTmpImportResult) {
		this.mailTmpImportResult = mailTmpImportResult;
	}

	/**
	 * @return mailTmpImportStatusName
	 */
	public String getMailTmpImportStatusName() {
		return mailTmpImportStatusName;
	}

	/**
	 * @param mailTmpImportStatusName 設定する mailTmpImportStatusName
	 */
	public void setMailTmpImportStatusName(String mailTmpImportStatusName) {
		this.mailTmpImportStatusName = mailTmpImportStatusName;
	}

	/**
	 * @return mailTmpExportDatetimeStr
	 */
	public String getMailTmpExportDatetimeStr() {
		this.mailTmpExportDatetimeStr = GrDate.timestampToStr( this.mailTmpExportDatetime, "yyyy年MM月dd日 HH時mm分" );
		return this.mailTmpExportDatetimeStr;
	}

	/**
	 * @return mailTmpImportDatetimeStr
	 */
	public String getMailTmpImportDatetimeStr() {
		this.mailTmpImportDatetimeStr = GrDate.timestampToStr( this.mailTmpImportDatetime, "yyyy年MM月dd日 HH時mm分" );
		return this.mailTmpImportDatetimeStr;
	}
}
