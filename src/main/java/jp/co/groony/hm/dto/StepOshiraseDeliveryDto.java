package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * ステップメール LiveMembersお知らせ配信DTO
 * @author shirokawa
 */
@Bean(table="step_oshirase_delivery")
public class StepOshiraseDeliveryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3673040421893265455L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * ステップメール番号
	 */
	private Integer stmgNo;
	/**
	 * 配信日時
	 */
	private Timestamp stmgSendDatetime;
	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;
	/**
	 * push通知結果
	 */
	private String pushResults;
	/**
	 * push通知日時
	 */
	private Timestamp pushDate;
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

	//DB以外
	/**
	 * Firebase Cloud Messaging トークン
	 */
	private String fcmToken;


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
	 * @return stmgNo
	 */
	@Column("stmg_no")
	public Integer getStmgNo() {
		return stmgNo;
	}

	/**
	 * @param stmgNo セットする stmgNo
	 */
	public void setStmgNo(Integer stmgNo) {
		this.stmgNo = stmgNo;
	}

	/**
	 * @return stmgSendDatetime
	 */
	@Column("stmg_send_datetime")
	public Timestamp getStmgSendDatetime() {
		return stmgSendDatetime;
	}

	/**
	 * @param stmgSendDatetime セットする stmgSendDatetime
	 */
	public void setStmgSendDatetime(Timestamp stmgSendDatetime) {
		this.stmgSendDatetime = stmgSendDatetime;
	}

	/**
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd セットする kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return pushResults
	 */
	@Column("push_results")
	public String getPushResults() {
		return pushResults;
	}

	/**
	 * @param pushResults セットする pushResults
	 */
	public void setPushResults(String pushResults) {
		this.pushResults = pushResults;
	}

	/**
	 * @return pushDate
	 */
	@Column("push_date")
	public Timestamp getPushDate() {
		return pushDate;
	}

	/**
	 * @param pushDate セットする pushDate
	 */
	public void setPushDate(Timestamp pushDate) {
		this.pushDate = pushDate;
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

	/**
	 * @return fcmToken
	 */
	public String getFcmToken() {
		return fcmToken;
	}

	/**
	 * @param fcmToken セットする fcmToken
	 */
	public void setFcmToken(String fcmToken) {
		this.fcmToken = fcmToken;
	}

}
