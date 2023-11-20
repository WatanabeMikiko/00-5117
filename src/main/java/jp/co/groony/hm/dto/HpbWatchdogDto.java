/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * hpbWatchdog dto
 * 
 * @author Sumukha
 *
 */
@Bean(table = "hpb_watchdog")
public class HpbWatchdogDto implements Serializable {
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4229575666883993433L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * 最終接続日時
	 */
	private Timestamp lastPingDate;
	/**
	 * メール送信日
	 */
	private Timestamp mailSentDate;
	/**
	 * メール送信ステータス
	 */
	private String mailSendStatus;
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
	 * update date time
	 */
	private Timestamp timestamp;
	/**
	 * オフィス名
	 */
	private String ofName;
	/**
	 * 会社名
	 */
	private String coSyaMei;

	/**
	 * @return the companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd the companyCd to set
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return the officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd 設定する officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return the lastPingDate
	 */
	@Column("last_ping_date")
	public Timestamp getLastPingDate() {
		return lastPingDate;
	}

	/**
	 * @param lastPingDate 設定する lastPingDate
	 */
	public void setLastPingDate(Timestamp lastPingDate) {
		this.lastPingDate = lastPingDate;
	}

	/**
	 * @return the mailSentDate
	 */
	@Column("mail_sent_date")
	public Timestamp getMailSentDate() {
		return mailSentDate;
	}

	/**
	 * @param mailSentDate 設定する mailSentDate
	 */
	public void setMailSentDate(Timestamp mailSentDate) {
		this.mailSentDate = mailSentDate;
	}

	/**
	 * @return the mailSendStatus
	 */
	@Column("mail_send_status")
	public String getMailSendStatus() {
		return mailSendStatus;
	}

	/**
	 * @param mailSendStatus 設定する mailSendStatus
	 */
	public void setMailSendStatus(String mailSendStatus) {
		this.mailSendStatus = mailSendStatus;
	}

	/**
	 * @return the regUser
	 */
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
	 * @return the regDate
	 */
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
	 * @return the updUser
	 */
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
	 *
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
	 * @return the ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName the ofName to set
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return the coSyaMei
	 */
	public String getCoSyaMei() {
		return coSyaMei;
	}

	/**
	 * @param coSyaMei the coSyaMei to set
	 */
	public void setCoSyaMei(String coSyaMei) {
		this.coSyaMei = coSyaMei;
	}
}
