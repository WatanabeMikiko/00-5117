/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日報（報告タスク単位情報）TBL DTO
 * @author ootsubo
 *
 */
@Bean(table="daily_report_task")
public class DailyReportTaskDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 7013961728018292088L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * ユーザID
	 */
	private String haUserId;

	/**
	 * 日報コード
	 */
	private BigDecimal reportCd;

	/**
	 * 日報タスクコード
	 */
	private BigDecimal reportTaskCd;

	/**
	 * 時間
	 */
	private Timestamp drtTaskTime;

	/**
	 * 行動区分
	 */
	private String drtActionKbn;

	/**
	 * 会う人入力区分
	 */
	private String drtMeetingPersonKbn;

	/**
	 * 会う人顧客コード
	 */
	private Integer drtMeetingKokyakuCd;

	/**
	 * 会う人フリーワード
	 */
	private String drtMeetingPerson;

	/**
	 * 作業内容
	 */
	private String drtText;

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
	/**
	 * 時間(時)
	 * @author shimajiri
	 */
	private String drtTaskTimeStrHour;
	/**
	 * 時間(分)
	 * @author shimajiri
	 */
	private String drtTaskTimeStrMinute;
	/**
	 * 会う人
	 */
	private String drtMeetingKokyakuStr;
	/**
	 * 行動区分名
	 * @author shimajiri:2010/05/12
	 */
	private String drtActionName;
	/**
	 * 内容（表示用）
	 */
	private String drtTextLimitcut;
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
	 * @return reportCd
	 */
	@Column("report_cd")
	public BigDecimal getReportCd() {
		return reportCd;
	}

	/**
	 * @param reportCd 設定する reportCd
	 */
	public void setReportCd(BigDecimal reportCd) {
		this.reportCd = reportCd;
	}

	/**
	 * @return reportTaskCd
	 */
	@Column("report_task_cd")
	public BigDecimal getReportTaskCd() {
		return reportTaskCd;
	}

	/**
	 * @param reportTaskCd 設定する reportTaskCd
	 */
	public void setReportTaskCd(BigDecimal reportTaskCd) {
		this.reportTaskCd = reportTaskCd;
	}

	/**
	 * @return drtTaskTime
	 */
	@Column("drt_task_time")
	public Timestamp getDrtTaskTime() {
		return drtTaskTime;
	}

	/**
	 * @param drtTaskTime 設定する drtTaskTime
	 */
	public void setDrtTaskTime(Timestamp drtTaskTime) {
		this.drtTaskTime = drtTaskTime;
	}

	/**
	 * @return drtActionKbn
	 */
	@Column("drt_action_kbn")
	public String getDrtActionKbn() {
		return drtActionKbn;
	}

	/**
	 * @param drtActionKbn 設定する drtActionKbn
	 */
	public void setDrtActionKbn(String drtActionKbn) {
		this.drtActionKbn = drtActionKbn;
	}

	/**
	 * @return drtMeetingKokyakuCd
	 */
	@Column("drt_meeting_kokyaku_cd")
	public Integer getDrtMeetingKokyakuCd() {
		return drtMeetingKokyakuCd;
	}

	/**
	 * @param drtMeetingKokyakuCd 設定する drtMeetingKokyakuCd
	 */
	public void setDrtMeetingKokyakuCd(Integer drtMeetingKokyakuCd) {
		this.drtMeetingKokyakuCd = drtMeetingKokyakuCd;
	}

	/**
	 * @return drtMeetingPerson
	 */
	@Column("drt_meeting_person")
	public String getDrtMeetingPerson() {
		return drtMeetingPerson;
	}

	/**
	 * @param drtMeetingPerson 設定する drtMeetingPerson
	 */
	public void setDrtMeetingPerson(String drtMeetingPerson) {
		this.drtMeetingPerson = drtMeetingPerson;
	}

	/**
	 * @return drtText
	 */
	@Column("drt_text")
	public String getDrtText() {
		return drtText;
	}

	/**
	 * @param drtText 設定する drtText
	 */
	public void setDrtText(String drtText) {
		this.drtText = drtText;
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
	 * @return drtMeetingPersonKbn
	 */
	@Column("drt_meeting_person_kbn")
	public String getDrtMeetingPersonKbn() {
		return drtMeetingPersonKbn;
	}

	/**
	 * @param drtMeetingPersonKbn 設定する drtMeetingPersonKbn
	 */
	public void setDrtMeetingPersonKbn(String drtMeetingPersonKbn) {
		this.drtMeetingPersonKbn = drtMeetingPersonKbn;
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
	 * @author shimajiri;2010/05/05
	 * @return drtTaskTimeStrHour
	 */
	public String getDrtTaskTimeStrHour() {
		return drtTaskTimeStrHour;
	}

	/**
	 * @author shimajiri;2010/05/05
	 * @param drtTaskTimeStrHour 設定する drtTaskTimeStrHour
	 */
	public void setDrtTaskTimeStrHour(String drtTaskTimeStrHour) {
		this.drtTaskTimeStrHour = drtTaskTimeStrHour;
	}

	/**
	 * @author shimajiri;2010/05/05
	 * @return drtTaskTimeStrMinute
	 */
	public String getDrtTaskTimeStrMinute() {
		return drtTaskTimeStrMinute;
	}

	/**
	 * @author shimajiri;2010/05/05
	 * @param drtTaskTimeStrMinute 設定する drtTaskTimeStrMinute
	 */
	public void setDrtTaskTimeStrMinute(String drtTaskTimeStrMinute) {
		this.drtTaskTimeStrMinute = drtTaskTimeStrMinute;
	}

	/**
	 * @author shimajiri;2010/05/05
	 * @return drtMeetingKokyakuStr
	 */
	public String getDrtMeetingKokyakuStr() {
		return drtMeetingKokyakuStr;
	}

	/**
	 * @author shimajiri;2010/05/05
	 * @param drtMeetingKokyakuStr 設定する drtMeetingKokyakuStr
	 */
	public void setDrtMeetingKokyakuStr(String drtMeetingKokyakuStr) {
		this.drtMeetingKokyakuStr = drtMeetingKokyakuStr;
	}

	public String getDrtActionName() {
		return drtActionName;
	}

	public void setDrtActionName(String drtActionName) {
		this.drtActionName = drtActionName;
	}

	public String getDrtTextLimitcut() {
		return drtTextLimitcut;
	}

	public void setDrtTextLimitcut(String drtTextLimitcut) {
		this.drtTextLimitcut = drtTextLimitcut;
	}

}
