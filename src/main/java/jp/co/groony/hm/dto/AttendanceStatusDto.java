/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author shimajiri
 *
 */
@Bean(table="attendance_status")
public class AttendanceStatusDto implements Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = -5180084401065878797L;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 販促ユーザID
	 */
	private String haUserId;

	/**
	 * 出退勤ステータス
	 */
	private String asStatus;

	/**
	 * 出退勤情報更新処理媒体
	 */
	private String asUpdateTerminal;

	/**
	 * 勤務状況
	 */
	private String asWorkingStatus;

	/**
	 * 備考
	 */
	private String asNote;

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
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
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
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId 設定する haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return asStatus
	 */
	@Column("as_status")
	public String getAsStatus() {
		return asStatus;
	}

	/**
	 * @param asStatus 設定する asStatus
	 */
	public void setAsStatus(String asStatus) {
		this.asStatus = asStatus;
	}

	/**
	 * @return asUpdateTerminal
	 */
	@Column("as_update_terminal")
	public String getAsUpdateTerminal() {
		return asUpdateTerminal;
	}

	/**
	 * @param asUpdateTerminal 設定する asUpdateTerminal
	 */
	public void setAsUpdateTerminal(String asUpdateTerminal) {
		this.asUpdateTerminal = asUpdateTerminal;
	}

	/**
	 * @return asWorkingStatus
	 */
	@Column("as_working_status")
	public String getAsWorkingStatus() {
		return asWorkingStatus;
	}

	/**
	 * @param asWorkingStatus 設定する asWorkingStatus
	 */
	public void setAsWorkingStatus(String asWorkingStatus) {
		this.asWorkingStatus = asWorkingStatus;
	}

	/**
	 * @return asNote
	 */
	@Column("as_note")
	public String getAsNote() {
		return asNote;
	}

	/**
	 * @param asNote 設定する asNote
	 */
	public void setAsNote(String asNote) {
		this.asNote = asNote;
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
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate 設定する updDate
	 */
	public void setTimestamp(Timestamp updDate) {
		this.timestamp = updDate;
	}

}
