package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.text.DecimalFormat;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

import jp.co.groony.util.GrDate;

@Bean(table="ha_user_attendance_by_day")
public class HaUserAttendanceByDayDto implements Serializable{

	/**
	 *
	 */
	public static final long serialVersionUID = -1754924289105263602L;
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
	 * targetDay
	 */
	private String targetDay;
	/**
	 * workStartTimeStamping
	 */
	private Timestamp workStartTimeStamping;
	/**
	 * workEndTimeStamping
	 */
	private Timestamp workEndTimeStamping;
	/**
	 * workStartTimeShift
	 */
	private Timestamp workStartTimeShift;
	/**
	 * workEndTimeShift
	 */
	private Timestamp workEndTimeShift;
	/**
	 * workStartTimeRound
	 */
	private Timestamp workStartTimeRound;
	/**
	 * workEndTimeRound
	 */
	private Timestamp workEndTimeRound;
	/**
	 * workTime
	 */
	private Integer workTime;
	/**
	 * actualLaborWithoutDeeming
	 */
	private Integer actualLaborWithoutDeeming;
	/**
	 * deemedActualLabor
	 */
	private Integer deemedActualLabor;
	/**
	 * restTime1
	 */
	private Integer restTime1;
	/**
	 * restTime2
	 */
	private Integer restTime2;
	/**
	 * restTime3
	 */
	private Integer restTime3;
	/**
	 * overtimeWork
	 */
	private Integer overtimeWork;
	/**
	 * deemedOvertimeHours
	 */
	private Integer deemedOvertimeHours;
	/**
	 * overtimeHoursWithoutDeemed
	 */
	private Integer overtimeHoursWithoutDeemed;
	/**
	 * remainingDeemedOvertimeHours
	 */
	private Integer remainingDeemedOvertimeHours;
	/**
	 * otherTime
	 */
	private Integer otherTime;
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
	 * 日付
	 */
	private Timestamp openDate;

	/**
	 * openDateDisp
	 */
	public String openDateDisp;

	/**
	 * 曜日コード
	 */
	private String weekCd;

	/**
	 * 曜日テキスト
	 */
	private String weekText;

	/**
	 * workStartTimeStampingDisp
	 */
	private String workStartTimeStampingDisp;
	/**
	 * workEndTimeStampingDisp
	 */
	private String workEndTimeStampingDisp;
	/**
	 * workStartTimeShiftDisp
	 */
	private String workStartTimeShiftDisp;
	/**
	 * workEndTimeShiftDisp
	 */
	private String workEndTimeShiftDisp;
	/**
	 * workStartTimeRoundDisp
	 */
	private String workStartTimeRoundDisp;
	/**
	 * workEndTimeRoundDisp
	 */
	private String workEndTimeRoundDisp;
	/**
	 * workTimeDisp
	 */
	private String workTimeDisp;
	/**
	 * actualLaborWithoutDeemingDisp
	 */
	private String actualLaborWithoutDeemingDisp;
	/**
	 * deemedActualLaborDisp
	 */
	private String deemedActualLaborDisp;
	/**
	 * restTime1Disp
	 */
	private String restTime1Disp;
	/**
	 * restTime2Disp
	 */
	private String restTime2Disp;
	/**
	 * restTime3Disp
	 */
	private String restTime3Disp;
	/**
	 * overtimeWorkDisp
	 */
	private String overtimeWorkDisp;
	/**
	 * deemedOvertimeHoursDisp
	 */
	private String deemedOvertimeHoursDisp;
	/**
	 * overtimeHoursWithoutDeemedDisp
	 */
	private String overtimeHoursWithoutDeemedDisp;
	/**
	 * remainingDeemedOvertimeHoursDisp
	 */
	private String remainingDeemedOvertimeHoursDisp;
	/**
	 * otherTimeDisp
	 */
	private String otherTimeDisp;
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
	@Column("target_day")
	public String getTargetDay() {
		return targetDay;
	}

	/**
	 *
	 * @param targetDay
	 */
	public void setTargetDay(String targetDay) {
		this.targetDay = targetDay;
	}

	/**
	 *
	 * @return
	 */
	@Column("work_start_time_stamping")
	public Timestamp getWorkStartTimeStamping() {
		return workStartTimeStamping;
	}

	/**
	 *
	 * @param workStartTimeStamping
	 */
	public void setWorkStartTimeStamping(Timestamp workStartTimeStamping) {
		this.workStartTimeStamping = workStartTimeStamping;
	}

	/**
	 *
	 * @return
	 */
	@Column("work_end_time_stamping")
	public Timestamp getWorkEndTimeStamping() {
		return workEndTimeStamping;
	}

	/**
	 *
	 * @param workEndTimeStamping
	 */
	public void setWorkEndTimeStamping(Timestamp workEndTimeStamping) {
		this.workEndTimeStamping = workEndTimeStamping;
	}

	/**
	 *
	 * @return
	 */
	@Column("work_start_time_shift")
	public Timestamp getWorkStartTimeShift() {
		return workStartTimeShift;
	}

	/**
	 *
	 * @param workStartTimeShift
	 */
	public void setWorkStartTimeShift(Timestamp workStartTimeShift) {
		this.workStartTimeShift = workStartTimeShift;
	}

	/**
	 *
	 * @return
	 */
	@Column("work_end_time_shift")
	public Timestamp getWorkEndTimeShift() {
		return workEndTimeShift;
	}

	/**
	 *
	 * @param workEndTimeShift
	 */
	public void setWorkEndTimeShift(Timestamp workEndTimeShift) {
		this.workEndTimeShift = workEndTimeShift;
	}

	/**
	 *
	 * @return
	 */
	@Column("work_start_time_round")
	public Timestamp getWorkStartTimeRound() {
		return workStartTimeRound;
	}

	/**
	 *
	 * @param workStartTimeRound
	 */
	public void setWorkStartTimeRound(Timestamp workStartTimeRound) {
		this.workStartTimeRound = workStartTimeRound;
	}

	/**
	 *
	 * @return
	 */
	@Column("work_end_time_round")
	public Timestamp getWorkEndTimeRound() {
		return workEndTimeRound;
	}

	/**
	 *
	 * @param workEndTimeRound
	 */
	public void setWorkEndTimeRound(Timestamp workEndTimeRound) {
		this.workEndTimeRound = workEndTimeRound;
	}

	/**
	 *
	 * @return
	 */
	@Column("work_time")
	public Integer getWorkTime() {
		return workTime;
	}

	/**
	 *
	 * @param workTime
	 */
	public void setWorkTime(Integer workTime) {
		this.workTime = workTime;
	}

	/**
	 *
	 * @return
	 */
	@Column("actual_labor_without_deeming")
	public Integer getActualLaborWithoutDeeming() {
		return actualLaborWithoutDeeming;
	}

	/**
	 *
	 * @param actualLaborWithoutDeeming
	 */
	public void setActualLaborWithoutDeeming(Integer actualLaborWithoutDeeming) {
		this.actualLaborWithoutDeeming = actualLaborWithoutDeeming;
	}

	/**
	 *
	 * @return
	 */
	@Column("deemed_actual_labor")
	public Integer getDeemedActualLabor() {
		return deemedActualLabor;
	}

	/**
	 *
	 * @param deemedActualLabor
	 */
	public void setDeemedActualLabor(Integer deemedActualLabor) {
		this.deemedActualLabor = deemedActualLabor;
	}

	/**
	 *
	 * @return
	 */
	@Column("rest_time1")
	public Integer getRestTime1() {
		return restTime1;
	}

	/**
	 *
	 * @param restTime1
	 */
	public void setRestTime1(Integer restTime1) {
		this.restTime1 = restTime1;
	}

	/**
	 *
	 * @return
	 */
	@Column("rest_time2")
	public Integer getRestTime2() {
		return restTime2;
	}

	/**
	 *
	 * @param restTime2
	 */
	public void setRestTime2(Integer restTime2) {
		this.restTime2 = restTime2;
	}

	/**
	 *
	 * @return
	 */
	@Column("rest_time3")
	public Integer getRestTime3() {
		return restTime3;
	}

	/**
	 *
	 * @param restTime3
	 */
	public void setRestTime3(Integer restTime3) {
		this.restTime3 = restTime3;
	}

	/**
	 *
	 * @return
	 */
	@Column("overtime_work")
	public Integer getOvertimeWork() {
		return overtimeWork;
	}

	/**
	 *
	 * @param overtimeWork
	 */
	public void setOvertimeWork(Integer overtimeWork) {
		this.overtimeWork = overtimeWork;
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
	@Column("overtime_hours_without_deemed")
	public Integer getOvertimeHoursWithoutDeemed() {
		return overtimeHoursWithoutDeemed;
	}

	/**
	 *
	 * @param overtimeHoursWithoutDeemed
	 */
	public void setOvertimeHoursWithoutDeemed(Integer overtimeHoursWithoutDeemed) {
		this.overtimeHoursWithoutDeemed = overtimeHoursWithoutDeemed;
	}

	/**
	 *
	 * @return
	 */
	@Column("remaining_deemed_overtime_hours")
	public Integer getRemainingDeemedOvertimeHours() {
		return remainingDeemedOvertimeHours;
	}

	/**
	 *
	 * @param remainingDeemedOvertimeHours
	 */
	public void setRemainingDeemedOvertimeHours(Integer remainingDeemedOvertimeHours) {
		this.remainingDeemedOvertimeHours = remainingDeemedOvertimeHours;
	}

	/**
	 *
	 * @return
	 */
	@Column("other_time")
	public Integer getOtherTime() {
		return otherTime;
	}

	/**
	 *
	 * @param otherTime
	 */
	public void setOtherTime(Integer otherTime) {
		this.otherTime = otherTime;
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

	/**
	 *
	 * @param dto
	 */
	public void clone(HaUserAttendanceDto dto) {

		this.companyCd = dto.getCompanyCd();
		this.haUserId = dto.getHaUserId();
		this.workStartTimeStamping = dto.getWorkStartTime();
		this.workEndTimeStamping = dto.getWorkEndTime();
		this.workStartTimeShift = dto.getShiftWorkStartTime();
		this.workEndTimeShift = dto.getShiftWorkEndTime();
		this.workStartTimeRound = dto.getRoundOffWorkStartTime();
		this.workEndTimeRound = dto.getRoundOffWorkEndTime();
		this.restTime1 = dto.getRestTime();
		this.restTime2 = dto.getRestTime2();
		this.restTime3 = dto.getRestTime3();
		this.otherTime = dto.getOtherTime();
		this.regUser = dto.getRegUser();
		this.regDate = dto.getRegDate();
		this.updUser = dto.getUpdUser();
		this.updDate = 	dto.getUpdDate();


	}

	//スプレッド add 20210113 start
	public Timestamp getOpenDate() {
		return openDate;
	}

	public String getOpenDateDisp() {
		return new DecimalFormat("0").format(Integer.valueOf(GrDate.timestampToStr(this.openDate,"dd"))) + "日（" + this.weekText + "）";
	}

	public void setOpenDate(Timestamp openDate) {
		this.openDate = openDate;
	}

	public String getWeekCd() {
		return weekCd;
	}

	public void setWeekCd(String weekCd) {
		this.weekCd = weekCd;
	}

	public String getWeekText() {
		return weekText;
	}

	public void setWeekText(String weekText) {
		this.weekText = weekText;
	}

	public String getWorkStartTimeStampingDisp() {
		return workStartTimeStampingDisp;
	}

	public void setWorkStartTimeStampingDisp(String workStartTimeStampingDisp) {
		this.workStartTimeStampingDisp = workStartTimeStampingDisp;
	}

	public String getWorkEndTimeStampingDisp() {
		return workEndTimeStampingDisp;
	}

	public void setWorkEndTimeStampingDisp(String workEndTimeStampingDisp) {
		this.workEndTimeStampingDisp = workEndTimeStampingDisp;
	}

	public String getWorkStartTimeShiftDisp() {
		return workStartTimeShiftDisp;
	}

	public void setWorkStartTimeShiftDisp(String workStartTimeShiftDisp) {
		this.workStartTimeShiftDisp = workStartTimeShiftDisp;
	}

	public String getWorkEndTimeShiftDisp() {
		return workEndTimeShiftDisp;
	}

	public void setWorkEndTimeShiftDisp(String workEndTimeShiftDisp) {
		this.workEndTimeShiftDisp = workEndTimeShiftDisp;
	}

	public String getWorkStartTimeRoundDisp() {
		return workStartTimeRoundDisp;
	}

	public void setWorkStartTimeRoundDisp(String workStartTimeRoundDisp) {
		this.workStartTimeRoundDisp = workStartTimeRoundDisp;
	}

	public String getWorkEndTimeRoundDisp() {
		return workEndTimeRoundDisp;
	}

	public void setWorkEndTimeRoundDisp(String workEndTimeRoundDisp) {
		this.workEndTimeRoundDisp = workEndTimeRoundDisp;
	}

	public String getWorkTimeDisp() {
		return workTimeDisp;
	}

	public void setWorkTimeDisp(String workTimeDisp) {
		this.workTimeDisp = workTimeDisp;
	}

	public String getActualLaborWithoutDeemingDisp() {
		return actualLaborWithoutDeemingDisp;
	}

	public void setActualLaborWithoutDeemingDisp(String actualLaborWithoutDeemingDisp) {
		this.actualLaborWithoutDeemingDisp = actualLaborWithoutDeemingDisp;
	}

	public String getDeemedActualLaborDisp() {
		return deemedActualLaborDisp;
	}

	public void setDeemedActualLaborDisp(String deemedActualLaborDisp) {
		this.deemedActualLaborDisp = deemedActualLaborDisp;
	}

	public String getRestTime1Disp() {
		return restTime1Disp;
	}

	public void setRestTime1Disp(String restTime1Disp) {
		this.restTime1Disp = restTime1Disp;
	}

	public String getRestTime2Disp() {
		return restTime2Disp;
	}

	public void setRestTime2Disp(String restTime2Disp) {
		this.restTime2Disp = restTime2Disp;
	}

	public String getRestTime3Disp() {
		return restTime3Disp;
	}

	public void setRestTime3Disp(String restTime3Disp) {
		this.restTime3Disp = restTime3Disp;
	}

	public String getOvertimeWorkDisp() {
		return overtimeWorkDisp;
	}

	public void setOvertimeWorkDisp(String overtimeWorkDisp) {
		this.overtimeWorkDisp = overtimeWorkDisp;
	}

	public String getDeemedOvertimeHoursDisp() {
		return deemedOvertimeHoursDisp;
	}

	public void setDeemedOvertimeHoursDisp(String deemedOvertimeHoursDisp) {
		this.deemedOvertimeHoursDisp = deemedOvertimeHoursDisp;
	}

	public String getOvertimeHoursWithoutDeemedDisp() {
		return overtimeHoursWithoutDeemedDisp;
	}

	public void setOvertimeHoursWithoutDeemedDisp(String overtimeHoursWithoutDeemedDisp) {
		this.overtimeHoursWithoutDeemedDisp = overtimeHoursWithoutDeemedDisp;
	}

	public String getRemainingDeemedOvertimeHoursDisp() {
		return remainingDeemedOvertimeHoursDisp;
	}

	public void setRemainingDeemedOvertimeHoursDisp(String remainingDeemedOvertimeHoursDisp) {
		this.remainingDeemedOvertimeHoursDisp = remainingDeemedOvertimeHoursDisp;
	}

	public String getOtherTimeDisp() {
		return otherTimeDisp;
	}

	public void setOtherTimeDisp(String otherTimeDisp) {
		this.otherTimeDisp = otherTimeDisp;
	}

	//スプレッド add 20210113 end
}
