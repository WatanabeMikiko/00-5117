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
 * メールデータ移行管理TBL DTO
 * @author ootsubo 
 *
 */
@Bean(table="mail_data_transition")
public class MailDataTransitionDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 821682429708673653L;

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
	private String mailExportStatus;

	/**
	 * エクスポート日時
	 */
	private Timestamp mailExportDatetime;

	/**
	 * エクスポート予定件数
	 */
	private Integer mailExportAllcnt;

	/**
	 * エクスポート済み件数
	 */
	private Integer mailExportCnt;

	/**
	 * エクスポートエラー件数
	 */
	private Integer mailExportErrcnt;

	/**
	 * エクスポート進捗(%)
	 */
	private Integer mailExportPercent;

	/**
	 * インポートステータス
	 */
	private String mailImportStatus;

	/**
	 * インポート日時
	 */
	private Timestamp mailImportDatetime;

	/**
	 * インポート予定件数
	 */
	private Integer mailImportAllcnt;

	/**
	 * インポート済み件数
	 */
	private Integer mailImportCnt;

	/**
	 * インポートエラー件数
	 */
	private Integer mailImportErrcnt;

	/**
	 * インポート進捗(%)
	 */
	private Integer mailImportPercent;

	/**
	 * インポートファイル名
	 */
	private String mailImportFile;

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
	private String mailImportStatusName;
	/**
	 * インポート処理結果ファイルの内容
	 */
	private String mailImportResult;
	/**
	 * エクスポート処理ステータス名称
	 */
	private String mailExportStatusName;
	/**
	 * エクスポート処理結果ファイルの内容
	 */
	private String mailExportResult;
	/**
	 * エクスポートファイルの有無
	 */
	private boolean mailExportExist;
	
	/**
	 * エクスポート日時
	 */
	private String mailExportDatetimeStr;

	/**
	 * インポート日時
	 */
	private String mailImportDatetimeStr;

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
	 * @return mailExportStatus
	 */
	@Column("mail_export_status")
	public String getMailExportStatus() {
		return mailExportStatus;
	}

	/**
	 * @param mailExportStatus 設定する mailExportStatus
	 */
	public void setMailExportStatus(String mailExportStatus) {
		this.mailExportStatus = mailExportStatus;
	}

	/**
	 * @return mailExportDatetime
	 */
	@Column("mail_export_datetime")
	public Timestamp getMailExportDatetime() {
		return mailExportDatetime;
	}

	/**
	 * @param mailExportDatetime 設定する mailExportDatetime
	 */
	public void setMailExportDatetime(Timestamp mailExportDatetime) {
		this.mailExportDatetime = mailExportDatetime;
	}

	/**
	 * @return mailExportAllcnt
	 */
	@Column("mail_export_allcnt")
	public Integer getMailExportAllcnt() {
		return mailExportAllcnt;
	}

	/**
	 * @param mailExportAllcnt 設定する mailExportAllcnt
	 */
	public void setMailExportAllcnt(Integer mailExportAllcnt) {
		this.mailExportAllcnt = mailExportAllcnt;
	}

	/**
	 * @return mailExportCnt
	 */
	@Column("mail_export_cnt")
	public Integer getMailExportCnt() {
		return mailExportCnt;
	}

	/**
	 * @param mailExportCnt 設定する mailExportCnt
	 */
	public void setMailExportCnt(Integer mailExportCnt) {
		this.mailExportCnt = mailExportCnt;
	}

	/**
	 * @return mailExportErrcnt
	 */
	@Column("mail_export_errcnt")
	public Integer getMailExportErrcnt() {
		return mailExportErrcnt;
	}

	/**
	 * @param mailExportErrcnt 設定する mailExportErrcnt
	 */
	public void setMailExportErrcnt(Integer mailExportErrcnt) {
		this.mailExportErrcnt = mailExportErrcnt;
	}

	/**
	 * @return mailExportPercent
	 */
	@Column("mail_export_percent")
	public Integer getMailExportPercent() {
		return mailExportPercent;
	}

	/**
	 * @param mailExportPercent 設定する mailExportPercent
	 */
	public void setMailExportPercent(Integer mailExportPercent) {
		this.mailExportPercent = mailExportPercent;
	}

	/**
	 * @return mailImportStatus
	 */
	@Column("mail_import_status")
	public String getMailImportStatus() {
		return mailImportStatus;
	}

	/**
	 * @param mailImportStatus 設定する mailImportStatus
	 */
	public void setMailImportStatus(String mailImportStatus) {
		this.mailImportStatus = mailImportStatus;
	}

	/**
	 * @return mailImportDatetime
	 */
	@Column("mail_import_datetime")
	public Timestamp getMailImportDatetime() {
		return mailImportDatetime;
	}

	/**
	 * @param mailImportDatetime 設定する mailImportDatetime
	 */
	public void setMailImportDatetime(Timestamp mailImportDatetime) {
		this.mailImportDatetime = mailImportDatetime;
	}

	/**
	 * @return mailImportAllcnt
	 */
	@Column("mail_import_allcnt")
	public Integer getMailImportAllcnt() {
		return mailImportAllcnt;
	}

	/**
	 * @param mailImportAllcnt 設定する mailImportAllcnt
	 */
	public void setMailImportAllcnt(Integer mailImportAllcnt) {
		this.mailImportAllcnt = mailImportAllcnt;
	}

	/**
	 * @return mailImportCnt
	 */
	@Column("mail_import_cnt")
	public Integer getMailImportCnt() {
		return mailImportCnt;
	}

	/**
	 * @param mailImportCnt 設定する mailImportCnt
	 */
	public void setMailImportCnt(Integer mailImportCnt) {
		this.mailImportCnt = mailImportCnt;
	}

	/**
	 * @return mailImportErrcnt
	 */
	@Column("mail_import_errcnt")
	public Integer getMailImportErrcnt() {
		return mailImportErrcnt;
	}

	/**
	 * @param mailImportErrcnt 設定する mailImportErrcnt
	 */
	public void setMailImportErrcnt(Integer mailImportErrcnt) {
		this.mailImportErrcnt = mailImportErrcnt;
	}

	/**
	 * @return mailImportPercent
	 */
	@Column("mail_import_percent")
	public Integer getMailImportPercent() {
		return mailImportPercent;
	}

	/**
	 * @param mailImportPercent 設定する mailImportPercent
	 */
	public void setMailImportPercent(Integer mailImportPercent) {
		this.mailImportPercent = mailImportPercent;
	}

	/**
	 * @return mailImportFile
	 */
	@Column("mail_import_file")
	public String getMailImportFile() {
		return mailImportFile;
	}

	/**
	 * @param mailImportFile 設定する mailImportFile
	 */
	public void setMailImportFile(String mailImportFile) {
		this.mailImportFile = mailImportFile;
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
	 * @return mailExportExist
	 */
	public boolean isMailExportExist() {
		return mailExportExist;
	}

	/**
	 * @param mailExportExist 設定する mailExportExist
	 */
	public void setMailExportExist(boolean mailExportExist) {
		this.mailExportExist = mailExportExist;
	}

	/**
	 * @return mailExportResult
	 */
	public String getMailExportResult() {
		return mailExportResult;
	}

	/**
	 * @param mailExportResult 設定する mailExportResult
	 */
	public void setMailExportResult(String mailExportResult) {
		this.mailExportResult = mailExportResult;
	}

	/**
	 * @return mailExportStatusName
	 */
	public String getMailExportStatusName() {
		return mailExportStatusName;
	}

	/**
	 * @param mailExportStatusName 設定する mailExportStatusName
	 */
	public void setMailExportStatusName(String mailExportStatusName) {
		this.mailExportStatusName = mailExportStatusName;
	}

	/**
	 * @return mailImportResult
	 */
	public String getMailImportResult() {
		return mailImportResult;
	}

	/**
	 * @param mailImportResult 設定する mailImportResult
	 */
	public void setMailImportResult(String mailImportResult) {
		this.mailImportResult = mailImportResult;
	}

	/**
	 * @return mailImportStatusName
	 */
	public String getMailImportStatusName() {
		return mailImportStatusName;
	}

	/**
	 * @param mailImportStatusName 設定する mailImportStatusName
	 */
	public void setMailImportStatusName(String mailImportStatusName) {
		this.mailImportStatusName = mailImportStatusName;
	}

	/**
	 * @return mailExportDatetimeStr
	 */
	public String getMailExportDatetimeStr() {
		this.mailExportDatetimeStr = GrDate.timestampToStr( this.mailExportDatetime, "yyyy年MM月dd日 HH時mm分" );
		return this.mailExportDatetimeStr;
	}

	/**
	 * @return mailImportDatetimeStr
	 */
	public String getMailImportDatetimeStr() {
		this.mailImportDatetimeStr = GrDate.timestampToStr( this.mailImportDatetime, "yyyy年MM月dd日 HH時mm分" );
		return this.mailImportDatetimeStr;
	}

}
