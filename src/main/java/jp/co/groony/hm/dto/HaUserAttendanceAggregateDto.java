package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="ha_user_attendance_aggregate")
public class HaUserAttendanceAggregateDto implements Serializable{

	/**
	 *
	 */
	public static final long serialVersionUID = -3029881201749141852L;
	/**
	 * companyCd
	 */
	private Integer companyCd;
	/**
	 * haUserId
	 */
	private String haUserId;
	/**
	 * targetYearMonth
	 */
	private String targetYearMonth;
	/**
	 * deemedOvertimeHours
	 */
	private Integer deemedOvertimeHours;
	/**
	 * deemedOvertimeMinutes
	 */
	private Integer deemedOvertimeMinutes;
	/**
	 * attendanceDays
	 */
	private Integer attendanceDays;
	/**
	 * workTimeHours
	 */
	private Integer workTimeHours;
	/**
	 * workTimeMinutes
	 */
	private Integer workTimeMinutes;
	/**
	 * monthlyDeemedActualWorkHours
	 */
	private Integer monthlyDeemedActualWorkHours;
	/**
	 * monthlyDeemedActualWorkMinutes
	 */
	private Integer monthlyDeemedActualWorkMinutes;
	/**
	 * actualWorkWithoutDeemedMonthlyHours
	 */
	private Integer actualWorkWithoutDeemedMonthlyHours;
	/**
	 * actualWorkWithoutDeemedMonthlyMinutes
	 */
	private Integer actualWorkWithoutDeemedMonthlyMinutes;
	/**
	 * overworkTimeHours
	 */
	private Integer overworkTimeHours;
	/**
	 * overworkTimeMinutes
	 */
	private Integer overworkTimeMinutes;
	/**
	 * customDeemedOvertimeHours
	 */
	private Integer customDeemedOvertimeHours;
	/**
	 * customDeemedOvertimeMinutes
	 */
	private Integer customDeemedOvertimeMinutes;
	/**
	 * noOvertimeWithoutMonthHours
	 */
	private Integer noOvertimeWithoutMonthHours;
	/**
	 * noOvertimeWithoutMonthMinutes
	 */
	private Integer noOvertimeWithoutMonthMinutes;
	/**
	 * otherTimeHours
	 */
	private Integer otherTimeHours;
	/**
	 * otherTimeMinutes
	 */
	private Integer otherTimeMinutes;
	/**
	 * regUser
	 */
	private String regUser;
	/**
	 * regDate
	 */
	private Timestamp regDate;
	/**
	 * updUser
	 */
	private String updUser;
	/**
	 * updDate
	 */
	private Timestamp updDate;

	//スプレッド add 20210113 start
	/**
	 * deemedOvertimeHoursDisp
	 */
	private String deemedOvertimeHoursDisp;
	/**
	 * deemedOvertimeMinutesDisp
	 */
	private String deemedOvertimeMinutesDisp;
	/**
	 * workTimeHoursDisp
	 */
	private String workTimeHoursDisp;
	/**
	 * workTimeMinutesDisp
	 */
	private String workTimeMinutesDisp;
	/**
	 * monthlyDeemedActualWorkHoursDisp
	 */
	private String monthlyDeemedActualWorkHoursDisp;
	/**
	 * monthlyDeemedActualWorkMinutesDisp
	 */
	private String monthlyDeemedActualWorkMinutesDisp;
	/**
	 * actualWorkWithoutDeemedMonthlyHoursDisp
	 */
	private String actualWorkWithoutDeemedMonthlyHoursDisp;
	/**
	 * actualWorkWithoutDeemedMonthlyMinutesDisp
	 */
	private String actualWorkWithoutDeemedMonthlyMinutesDisp;
	/**
	 * overworkTimeHoursDisp
	 */
	private String overworkTimeHoursDisp;
	/**
	 * overworkTimeMinutesDisp
	 */
	private String overworkTimeMinutesDisp;
	/**
	 * customDeemedOvertimeHoursDisp
	 */
	private String customDeemedOvertimeHoursDisp;
	/**
	 * customDeemedOvertimeMinutesDisp
	 */
	private String customDeemedOvertimeMinutesDisp;
	/**
	 * noOvertimeWithoutMonthHoursDisp
	 */
	private String noOvertimeWithoutMonthHoursDisp;
	/**
	 * noOvertimeWithoutMonthMinutesDisp
	 */
	private String noOvertimeWithoutMonthMinutesDisp;
	/**
	 * otherTimeHoursDisp
	 */
	private String otherTimeHoursDisp;
	/**
	 * otherTimeMinutesDisp
	 */
	private String otherTimeMinutesDisp;

	/**
	 * haUserName
	 */
	private String haUserName;

	/**
	 * haUserSex
	 */
	private String haUserSex;
	//スプレッド add 20210113 end

	/**
	 *
	 * @return
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 *
	 * @param companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 *
	 * @return
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 *
	 * @param haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 *
	 * @return
	 */
	@Column("target_year_month")
	public String getTargetYearMonth() {
		return targetYearMonth;
	}

	/**
	 *
	 * @param targetYearMonth
	 */
	public void setTargetYearMonth(String targetYearMonth) {
		this.targetYearMonth = targetYearMonth;
	}

	/**
	 *
	 * @return
	 */
	@Column("deemed_overtime_hours")
	public Integer getDeemedOvertimeHours() {
		return deemedOvertimeHours;
	}

	/**
	 *
	 * @param deemedOvertimeHours
	 */
	public void setDeemedOvertimeHours(Integer deemedOvertimeHours) {
		this.deemedOvertimeHours = deemedOvertimeHours;
	}

	/**
	 *
	 * @return
	 */
	@Column("deemed_overtime_minutes")
	public Integer getDeemedOvertimeMinutes() {
		return deemedOvertimeMinutes;
	}

	/**
	 *
	 * @param deemedOvertimeMinutes
	 */
	public void setDeemedOvertimeMinutes(Integer deemedOvertimeMinutes) {
		this.deemedOvertimeMinutes = deemedOvertimeMinutes;
	}

	/**
	 *
	 * @return
	 */
	@Column("attendance_days")
	public Integer getAttendanceDays() {
		return attendanceDays;
	}

	/**
	 *
	 * @param attendanceDays
	 */
	public void setAttendanceDays(Integer attendanceDays) {
		this.attendanceDays = attendanceDays;
	}

	/**
	 *
	 * @return
	 */
	@Column("work_time_hours")
	public Integer getWorkTimeHours() {
		return workTimeHours;
	}

	/**
	 *
	 * @param workTimeHours
	 */
	public void setWorkTimeHours(Integer workTimeHours) {
		this.workTimeHours = workTimeHours;
	}

	/**
	 *
	 * @return
	 */
	@Column("work_time_minutes")
	public Integer getWorkTimeMinutes() {
		return workTimeMinutes;
	}

	/**
	 *
	 * @param workTimeMinutes
	 */
	public void setWorkTimeMinutes(Integer workTimeMinutes) {
		this.workTimeMinutes = workTimeMinutes;
	}

	/**
	 *
	 * @return
	 */
	@Column("monthly_deemed_actual_work_hours")
	public Integer getMonthlyDeemedActualWorkHours() {
		return monthlyDeemedActualWorkHours;
	}

	/**
	 *
	 * @param monthlyDeemedActualWorkHours
	 */
	public void setMonthlyDeemedActualWorkHours(Integer monthlyDeemedActualWorkHours) {
		this.monthlyDeemedActualWorkHours = monthlyDeemedActualWorkHours;
	}

	/**
	 *
	 * @return
	 */
	@Column("monthly_deemed_actual_work_minutes")
	public Integer getMonthlyDeemedActualWorkMinutes() {
		return monthlyDeemedActualWorkMinutes;
	}

	/**
	 *
	 * @param monthlyDeemedActualWorkMinutes
	 */
	public void setMonthlyDeemedActualWorkMinutes(Integer monthlyDeemedActualWorkMinutes) {
		this.monthlyDeemedActualWorkMinutes = monthlyDeemedActualWorkMinutes;
	}

	/**
	 *
	 * @return
	 */
	@Column("actual_work_without_deemed_monthly_hours")
	public Integer getActualWorkWithoutDeemedMonthlyHours() {
		return actualWorkWithoutDeemedMonthlyHours;
	}

	/**
	 *
	 * @param actualWorkWithoutDeemedMonthlyHours
	 */
	public void setActualWorkWithoutDeemedMonthlyHours(Integer actualWorkWithoutDeemedMonthlyHours) {
		this.actualWorkWithoutDeemedMonthlyHours = actualWorkWithoutDeemedMonthlyHours;
	}

	/**
	 *
	 * @return
	 */
	@Column("actual_work_without_deemed_monthly_minutes")
	public Integer getActualWorkWithoutDeemedMonthlyMinutes() {
		return actualWorkWithoutDeemedMonthlyMinutes;
	}

	/**
	 *
	 * @param actualWorkWithoutDeemedMonthlyMinutes
	 */
	public void setActualWorkWithoutDeemedMonthlyMinutes(Integer actualWorkWithoutDeemedMonthlyMinutes) {
		this.actualWorkWithoutDeemedMonthlyMinutes = actualWorkWithoutDeemedMonthlyMinutes;
	}

	/**
	 *
	 * @return
	 */
	@Column("overwork_time_hours")
	public Integer getOverworkTimeHours() {
		return overworkTimeHours;
	}

	/**
	 *
	 * @param overworkTimeHours
	 */
	public void setOverworkTimeHours(Integer overworkTimeHours) {
		this.overworkTimeHours = overworkTimeHours;
	}

	/**
	 *
	 * @return
	 */
	@Column("overwork_time_minutes")
	public Integer getOverworkTimeMinutes() {
		return overworkTimeMinutes;
	}

	/**
	 *
	 * @param overworkTimeMinutes
	 */
	public void setOverworkTimeMinutes(Integer overworkTimeMinutes) {
		this.overworkTimeMinutes = overworkTimeMinutes;
	}

	/**
	 *
	 * @return
	 */
	@Column("custom_deemed_overtime_hours")
	public Integer getCustomDeemedOvertimeHours() {
		return customDeemedOvertimeHours;
	}

	/**
	 *
	 * @param customDeemedOvertimeHours
	 */
	public void setCustomDeemedOvertimeHours(Integer customDeemedOvertimeHours) {
		this.customDeemedOvertimeHours = customDeemedOvertimeHours;
	}

	/**
	 *
	 * @return
	 */
	@Column("custom_deemed_overtime_minutes")
	public Integer getCustomDeemedOvertimeMinutes() {
		return customDeemedOvertimeMinutes;
	}

	/**
	 *
	 * @param customDeemedOvertimeMinutes
	 */
	public void setCustomDeemedOvertimeMinutes(Integer customDeemedOvertimeMinutes) {
		this.customDeemedOvertimeMinutes = customDeemedOvertimeMinutes;
	}

	/**
	 *
	 * @return
	 */
	@Column("no_overtime_without_month_hours")
	public Integer getNoOvertimeWithoutMonthHours() {
		return noOvertimeWithoutMonthHours;
	}

	/**
	 *
	 * @param noOvertimeWithoutMonthHours
	 */
	public void setNoOvertimeWithoutMonthHours(Integer noOvertimeWithoutMonthHours) {
		this.noOvertimeWithoutMonthHours = noOvertimeWithoutMonthHours;
	}

	/**
	 *
	 * @return
	 */
	@Column("no_overtime_without_month_minutes")
	public Integer getNoOvertimeWithoutMonthMinutes() {
		return noOvertimeWithoutMonthMinutes;
	}

	/**
	 *
	 * @param noOvertimeWithoutMonthMinutes
	 */
	public void setNoOvertimeWithoutMonthMinutes(Integer noOvertimeWithoutMonthMinutes) {
		this.noOvertimeWithoutMonthMinutes = noOvertimeWithoutMonthMinutes;
	}

	/**
	 *
	 * @return
	 */
	@Column("other_time_hours")
	public Integer getOtherTimeHours() {
		return otherTimeHours;
	}

	/**
	 *
	 * @param otherTimeHours
	 */
	public void setOtherTimeHours(Integer otherTimeHours) {
		this.otherTimeHours = otherTimeHours;
	}

	/**
	 *
	 * @return
	 */
	@Column("other_time_minutes")
	public Integer getOtherTimeMinutes() {
		return otherTimeMinutes;
	}

	/**
	 *
	 * @param otherTimeMinutes
	 */
	public void setOtherTimeMinutes(Integer otherTimeMinutes) {
		this.otherTimeMinutes = otherTimeMinutes;
	}

	/**
	 *
	 * @return
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 *
	 * @param regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 *
	 * @return
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 *
	 * @param regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 *
	 * @return
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 *
	 * @param updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 *
	 * @return
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 *
	 * @param updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

	//スプレッド add 20210113 start
	/**
	 *
	 * @return
	 */
	public String getDeemedOvertimeHoursDisp() {
		return deemedOvertimeHoursDisp;
	}

	/**
	 *
	 * @param deemedOvertimeHoursDisp
	 */
	public void setDeemedOvertimeHoursDisp(String deemedOvertimeHoursDisp) {
		this.deemedOvertimeHoursDisp = deemedOvertimeHoursDisp;
	}

	/**
	 *
	 * @return
	 */
	public String getDeemedOvertimeMinutesDisp() {
		return deemedOvertimeMinutesDisp;
	}

	/**
	 *
	 * @param deemedOvertimeMinutesDisp
	 */
	public void setDeemedOvertimeMinutesDisp(String deemedOvertimeMinutesDisp) {
		this.deemedOvertimeMinutesDisp = deemedOvertimeMinutesDisp;
	}

	/**
	 *
	 * @return
	 */
	public String getWorkTimeHoursDisp() {
		return workTimeHoursDisp;
	}

	/**
	 *
	 * @param workTimeHoursDisp
	 */
	public void setWorkTimeHoursDisp(String workTimeHoursDisp) {
		this.workTimeHoursDisp = workTimeHoursDisp;
	}

	/**
	 *
	 * @return
	 */
	public String getWorkTimeMinutesDisp() {
		return workTimeMinutesDisp;
	}

	/**
	 *
	 * @param workTimeMinutesDisp
	 */
	public void setWorkTimeMinutesDisp(String workTimeMinutesDisp) {
		this.workTimeMinutesDisp = workTimeMinutesDisp;
	}

	/**
	 *
	 * @return
	 */
	public String getMonthlyDeemedActualWorkHoursDisp() {
		return monthlyDeemedActualWorkHoursDisp;
	}

	/**
	 *
	 * @param monthlyDeemedActualWorkHoursDisp
	 */
	public void setMonthlyDeemedActualWorkHoursDisp(String monthlyDeemedActualWorkHoursDisp) {
		this.monthlyDeemedActualWorkHoursDisp = monthlyDeemedActualWorkHoursDisp;
	}

	/**
	 *
	 * @return
	 */
	public String getMonthlyDeemedActualWorkMinutesDisp() {
		return monthlyDeemedActualWorkMinutesDisp;
	}

	/**
	 *
	 * @param monthlyDeemedActualWorkMinutesDisp
	 */
	public void setMonthlyDeemedActualWorkMinutesDisp(String monthlyDeemedActualWorkMinutesDisp) {
		this.monthlyDeemedActualWorkMinutesDisp = monthlyDeemedActualWorkMinutesDisp;
	}

	/**
	 *
	 * @return
	 */
	public String getActualWorkWithoutDeemedMonthlyHoursDisp() {
		return actualWorkWithoutDeemedMonthlyHoursDisp;
	}

	/**
	 *
	 * @param actualWorkWithoutDeemedMonthlyHoursDisp
	 */
	public void setActualWorkWithoutDeemedMonthlyHoursDisp(String actualWorkWithoutDeemedMonthlyHoursDisp) {
		this.actualWorkWithoutDeemedMonthlyHoursDisp = actualWorkWithoutDeemedMonthlyHoursDisp;
	}

	/**
	 *
	 * @return
	 */
	public String getActualWorkWithoutDeemedMonthlyMinutesDisp() {
		return actualWorkWithoutDeemedMonthlyMinutesDisp;
	}

	/**
	 *
	 * @param actualWorkWithoutDeemedMonthlyMinutesDisp
	 */
	public void setActualWorkWithoutDeemedMonthlyMinutesDisp(String actualWorkWithoutDeemedMonthlyMinutesDisp) {
		this.actualWorkWithoutDeemedMonthlyMinutesDisp = actualWorkWithoutDeemedMonthlyMinutesDisp;
	}

	/**
	 *
	 * @return
	 */
	public String getOverworkTimeHoursDisp() {
		return overworkTimeHoursDisp;
	}

	/**
	 *
	 * @param overworkTimeHoursDisp
	 */
	public void setOverworkTimeHoursDisp(String overworkTimeHoursDisp) {
		this.overworkTimeHoursDisp = overworkTimeHoursDisp;
	}

	/**
	 *
	 * @return
	 */
	public String getOverworkTimeMinutesDisp() {
		return overworkTimeMinutesDisp;
	}

	/**
	 *
	 * @param overworkTimeMinutesDisp
	 */
	public void setOverworkTimeMinutesDisp(String overworkTimeMinutesDisp) {
		this.overworkTimeMinutesDisp = overworkTimeMinutesDisp;
	}

	/**
	 *
	 * @return
	 */
	public String getCustomDeemedOvertimeHoursDisp() {
		return customDeemedOvertimeHoursDisp;
	}

	/**
	 *
	 * @param customDeemedOvertimeHoursDisp
	 */
	public void setCustomDeemedOvertimeHoursDisp(String customDeemedOvertimeHoursDisp) {
		this.customDeemedOvertimeHoursDisp = customDeemedOvertimeHoursDisp;
	}

	/**
	 *
	 * @return
	 */
	public String getCustomDeemedOvertimeMinutesDisp() {
		return customDeemedOvertimeMinutesDisp;
	}

	/**
	 *
	 * @param customDeemedOvertimeMinutesDisp
	 */
	public void setCustomDeemedOvertimeMinutesDisp(String customDeemedOvertimeMinutesDisp) {
		this.customDeemedOvertimeMinutesDisp = customDeemedOvertimeMinutesDisp;
	}

	/**
	 *
	 * @return
	 */
	public String getNoOvertimeWithoutMonthHoursDisp() {
		return noOvertimeWithoutMonthHoursDisp;
	}

	/**
	 *
	 * @param noOvertimeWithoutMonthHoursDisp
	 */
	public void setNoOvertimeWithoutMonthHoursDisp(String noOvertimeWithoutMonthHoursDisp) {
		this.noOvertimeWithoutMonthHoursDisp = noOvertimeWithoutMonthHoursDisp;
	}

	/**
	 *
	 * @return
	 */
	public String getNoOvertimeWithoutMonthMinutesDisp() {
		return noOvertimeWithoutMonthMinutesDisp;
	}

	/**
	 *
	 * @param noOvertimeWithoutMonthMinutesDisp
	 */
	public void setNoOvertimeWithoutMonthMinutesDisp(String noOvertimeWithoutMonthMinutesDisp) {
		this.noOvertimeWithoutMonthMinutesDisp = noOvertimeWithoutMonthMinutesDisp;
	}

	/**
	 *
	 * @return
	 */
	public String getOtherTimeHoursDisp() {
		return otherTimeHoursDisp;
	}

	/**
	 *
	 * @param otherTimeHoursDisp
	 */
	public void setOtherTimeHoursDisp(String otherTimeHoursDisp) {
		this.otherTimeHoursDisp = otherTimeHoursDisp;
	}

	/**
	 *
	 * @return
	 */
	public String getOtherTimeMinutesDisp() {
		return otherTimeMinutesDisp;
	}

	/**
	 *
	 * @param otherTimeMinutesDisp
	 */
	public void setOtherTimeMinutesDisp(String otherTimeMinutesDisp) {
		this.otherTimeMinutesDisp = otherTimeMinutesDisp;
	}

	/**
	 *
	 * @return
	 */
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 *
	 * @param haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	public String getHaUserSex() {
		return haUserSex;
	}

	public void setHaUserSex(String haUserSex) {
		this.haUserSex = haUserSex;
	}

	//スプレッド add 20210113 end


}
