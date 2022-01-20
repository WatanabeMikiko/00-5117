package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="attendance_roundoff")
public class AttendanceRoundoffDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1874996682859264368L;

	/**
	 * Company code
	 */
	private Integer companyCd;

	/**
	 * Office code
	 */
	private Integer officeCd;

	/**
	 * Round off value for login logout
	 */
	private Integer roundOffValue;

	/**
	 * Reg user
	 */
	private String regUser;

	/**
	 * Reg date
	 */
	private Timestamp regDate;

	/**
	 * Upd user
	 */
	private String upduser;

	/**
	 * Upd date
	 */
	private Timestamp timestamp;

	/**
	 * 出勤前残業
	 */
	private boolean morningOvertime = true;

	/**
	 * 退勤後残業
	 */
	private boolean eveningOvertime = true;

	/**
	 * 勤務時間から休憩時間を引くのに必要な勤務時間。単位は分。勤務時間がこの分数以下の場合は休憩時間を引かない。
	 */
	private Integer workingMinutesRequiredToSubtractBreakTime = 0;

	/**
	 * 勤務時間から引く休憩時間。0：実休憩時間。1：シフト休憩時間
	 */
	private String breakTimeSubtractedFromWorkingHours = "0";

	/**
	 * Sync key date
	 */
	private Timestamp syncKeyDate;

	/**
	 * Sync kbn
	 */
	private String syncKbn;

	/**
	 * Office name
	 */
	private String ofName;

	/**
	 * Current office code of staff
	 */
	private Integer currOfficeCd;


	/**
	 * Getter for
	 * @return
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * Getter for
	 * @return
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * Getter for
	 * @return
	 */
	@Column("roundoff_value")
	public Integer getRoundOffValue() {
		return roundOffValue;
	}

	/**
	 * Getter for
	 * @return
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * Getter for
	 * @return
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * Getter for
	 * @return
	 */
	@Column("upd_user")
	public String getUpduser() {
		return upduser;
	}

	/**
	 * Getter for
	 * @return
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * Getter for
	 * @return
	 */
	@Column("sync_key_date")
	public Timestamp getSyncKeyDate() {
		return syncKeyDate;
	}

	/**
	 * Getter for
	 * @return
	 */
	@Column("sync_kbn")
	public String getSyncKbn() {
		return syncKbn;
	}

	/**
	 * Getter for
	 * @return
	 */
	@Column("of_name")
	public String getOfName() {
		return ofName;
	}

	/**
	 * Getter for
	 * @return
	 */
	@Column("currOfficeCd")
	public Integer getCurrOfficeCd() {
		return currOfficeCd;
	}



	/**
	 * Setter for currOfficeCd
	 * @param currOfficeCd
	 */
	public void setCurrOfficeCd(Integer currOfficeCd) {
		this.currOfficeCd = currOfficeCd;
	}

	/**
	 * Getter for serialversion
	 * @return
	 */
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	/**
	 * Setter for companyCd
	 * @param companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * Setter for officeCd
	 * @param officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * Setter for roundOffValue
	 * @param roundOffValue
	 */
	public void setRoundOffValue(Integer roundOffValue) {
		this.roundOffValue = roundOffValue;
	}

	/**
	 *
	 * @param regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * Setter for regDate
	 * @param regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * Setter for upduser
	 * @param upduser
	 */
	public void setUpduser(String upduser) {
		this.upduser = upduser;
	}

	/**
	 * Setter for updDate
	 * @param updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * Setter for syncKeyDate
	 * @param syncKeyDate
	 */
	public void setSyncKeyDate(Timestamp syncKeyDate) {
		this.syncKeyDate = syncKeyDate;
	}

	/**
	 * Setter for syncKbn
	 * @param syncKbn
	 */
	public void setSyncKbn(String syncKbn) {
		this.syncKbn = syncKbn;
	}

	/**
	 * Setter for ofName
	 * @param ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return morningOvertime
	 */
	public boolean isMorningOvertime() {
		return morningOvertime;
	}

	/**
	 * @param morningOvertime セットする morningOvertime
	 */
	public void setMorningOvertime(boolean morningOvertime) {
		this.morningOvertime = morningOvertime;
	}

	/**
	 * @return eveningOvertime
	 */
	public boolean isEveningOvertime() {
		return eveningOvertime;
	}

	/**
	 * @param eveningOvertime セットする eveningOvertime
	 */
	public void setEveningOvertime(boolean eveningOvertime) {
		this.eveningOvertime = eveningOvertime;
	}

	/**
	 * @return workingMinutesRequiredToSubtractBreakTime
	 */
	public Integer getWorkingMinutesRequiredToSubtractBreakTime() {
		return workingMinutesRequiredToSubtractBreakTime;
	}

	/**
	 * @param workingMinutesRequiredToSubtractBreakTime セットする workingMinutesRequiredToSubtractBreakTime
	 */
	public void setWorkingMinutesRequiredToSubtractBreakTime(Integer workingMinutesRequiredToSubtractBreakTime) {
		this.workingMinutesRequiredToSubtractBreakTime = workingMinutesRequiredToSubtractBreakTime;
	}

	/**
	 * @return breakTimeSubtractedFromWorkingHours
	 */
	public String getBreakTimeSubtractedFromWorkingHours() {
		return breakTimeSubtractedFromWorkingHours;
	}

	/**
	 * @param breakTimeSubtractedFromWorkingHours セットする breakTimeSubtractedFromWorkingHours
	 */
	public void setBreakTimeSubtractedFromWorkingHours(String breakTimeSubtractedFromWorkingHours) {
		this.breakTimeSubtractedFromWorkingHours = breakTimeSubtractedFromWorkingHours;
	}






}
