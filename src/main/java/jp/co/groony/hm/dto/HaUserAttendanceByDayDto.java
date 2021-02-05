package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.Calendar;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

import jp.co.groony.util.GrDate;

/**
 * 販促ユーザ勤怠管理日別DTO
 * @author kakuta
 *
 */
@Bean(table="ha_user_attendance_by_day")
public class HaUserAttendanceByDayDto implements Serializable{

	/**
	 *
	 */
	public static final long serialVersionUID = -1754924289105263602L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 販促ユーザID
	 */
	private String haUserId;
	/**
	 * 年月(yyyy/mm)
	 */
	private String targetYearMonth;
	/**
	 * 日(dd)
	 */
	private String targetDay;
	/**
	 * 出勤時間（打刻）
	 */
	private Timestamp workStartTimeStamping;
	/**
	 * 退勤時間（打刻）
	 */
	private Timestamp workEndTimeStamping;
	/**
	 * 出勤時間（シフト）
	 */
	private Timestamp workStartTimeShift;
	/**
	 * 退勤時間（シフト）
	 */
	private Timestamp workEndTimeShift;
	/**
	 * 出勤時間（丸め）
	 */
	private Timestamp workStartTimeRound;
	/**
	 * 退勤時間（丸め）
	 */
	private Timestamp workEndTimeRound;
	/**
	 * 実働時間
	 */
	private Integer workTime;
	/**
	 * みなし無しの実労働
	 */
	private Integer actualLaborWithoutDeeming;
	/**
	 * みなし込みの実労働
	 */
	private Integer deemedActualLabor;
	/**
	 * 休憩時間1
	 */
	private Integer restTime1;
	/**
	 * 休憩時間2
	 */
	private Integer restTime2;
	/**
	 * 休憩時間3
	 */
	private Integer restTime3;
	/**
	 * 残業時間
	 */
	private Integer overtimeWork;
	/**
	 * みなし込みの残業時間
	 */
	private Integer deemedOvertimeHours;
//	/**
//	 * overtimeHoursWithoutDeemed
//	 */
//	private Integer overtimeHoursWithoutDeemed;
	/**
	 * みなし残業時間残り
	 */
	private Integer remainingDeemedOvertimeHours;
	/**
	 * 折衝・その他
	 */
	private Integer otherTime;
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
	private Timestamp updDate;

	//スプレッド add 20210113 start
	/**
	 * 日付
	 */
	private Timestamp openDate;

	/**
	 * 日付（表示用）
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
	 * 出勤時間（打刻）（表示用）
	 */
	private String workStartTimeStampingDisp;
	/**
	 * 退勤時間（打刻）（表示用）
	 */
	private String workEndTimeStampingDisp;
	/**
	 * 出勤時間（シフト）（表示用）
	 */
	private String workStartTimeShiftDisp;
	/**
	 * 退勤時間（シフト）（表示用）
	 */
	private String workEndTimeShiftDisp;
	/**
	 * 出勤時間（丸め）（表示用）
	 */
	private String workStartTimeRoundDisp;
	/**
	 * 退勤時間（丸め）（表示用）
	 */
	private String workEndTimeRoundDisp;
	/**
	 * 実働時間（表示用）
	 */
	private String workTimeDisp;
	/**
	 * みなし無しの実労働（表示用）
	 */
	private String actualLaborWithoutDeemingDisp;
	/**
	 * みなし込みの実労働（表示用）
	 */
	private String deemedActualLaborDisp;
	/**
	 * 休憩時間1（表示用）
	 */
	private String restTime1Disp;
	/**
	 * 休憩時間2（表示用）
	 */
	private String restTime2Disp;
	/**
	 * 休憩時間3（表示用）
	 */
	private String restTime3Disp;
	/**
	 * 残業時間（表示用）
	 */
	private String overtimeWorkDisp;
	/**
	 * みなし込みの残業時間（表示用）
	 */
	private String deemedOvertimeHoursDisp;
//	/**
//	 * overtimeHoursWithoutDeemedDisp
//	 */
//	private String overtimeHoursWithoutDeemedDisp;
	/**
	 * みなし残業時間残り（表示用）
	 */
	private String remainingDeemedOvertimeHoursDisp;
	/**
	 * 折衝・その他（表示用）
	 */
	private String otherTimeDisp;
	//スプレッド add 20210113 end

	/**
	 * 出勤時間（打刻）（時）
	 */
	private Integer workStartTimeStampingHours;
	/**
	 * 出勤時間（打刻）（分）
	 */
	private Integer workStartTimeStampingMinutes;

	/**
	 * 退勤時間（打刻）（時）
	 */
	private Integer workEndTimeStampingHours;

	/**
	 * 退勤時間（打刻）（分）
	 */
	private Integer workEndTimeStampingMinutes;


	/**
	 * 休憩開始時間1（時）
	 */
	private Integer restTime1StartHours;

	/**
	 * 休憩開始時間1（分）
	 */
	private Integer restTime1StartMinutes;

	/**
	 * 休憩終了時間1（時）
	 */
	private Integer restTime1EndHours;

	/**
	 * 休憩終了時間1（分）
	 */
	private Integer restTime1EndMinutes;

	/**
	 * 休憩開始時間2（時）
	 */
	private Integer restTime2StartHours;

	/**
	 * 休憩開始時間2（分）
	 */
	private Integer restTime2StartMinutes;

	/**
	 * 休憩終了時間2（時）
	 */
	private Integer restTime2EndHours;

	/**
	 * 休憩終了時間2（分）
	 */
	private Integer restTime2EndMinutes;
	/**
	 * 休憩開始時間3（時）
	 */
	private Integer restTime3StartHours;

	/**
	 * 休憩開始時間3（分）
	 */
	private Integer restTime3StartMinutes;

	/**
	 * 休憩終了時間3（時）
	 */
	private Integer restTime3EndHours;

	/**
	 * 休憩終了時間3（分）
	 */
	private Integer restTime3EndMinutes;

	/**
	 * 休憩開始時間1
	 */
	private Timestamp restTime1StartTime;

	/**
	 * 休憩終了時間1
	 */
	private Timestamp restTime1EndTime;

	/**
	 * 休憩開始時間2
	 */
	private Timestamp restTime2StartTime;

	/**
	 * 休憩終了時間2
	 */
	private Timestamp restTime2EndTime;

	/**
	 * 休憩開始時間3
	 */
	private Timestamp restTime3StartTime;

	/**
	 * 休憩終了時間3
	 */
	private Timestamp restTime3EndTime;

	/**
	 * 残業時間（時）
	 */
	private Integer overtimeWorkHours;

	/**
	 * 残業時間（分）
	 */
	private Integer overtimeWorkMinutes;

	/**
	 * 折衝・その他開始時間
	 */
	private Timestamp otherTimeStartTime;

	/**
	 * 折衝・その他終了時間
	 */
	private Timestamp otherTimeEndTime;

	/**
	 * 折衝・その他開始時間（時）
	 */
	private Integer otherTimeStartHours;

	/**
	 * 折衝・その他開始時間（分）
	 */
	private Integer otherTimeStartMinutes;

	/**
	 * 折衝・その他終了時間（時）
	 */
	private Integer otherTimeEndHours;

	/**
	 * 折衝・その他終了時間（分）
	 */
	private Integer otherTimeEndMinutes;

	/**
	 * 残業時間編集フラグ
	 */
	private boolean overtimeWorkEditFlg;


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

//	/**
//	 *
//	 * @return
//	 */
//	@Column("overtime_hours_without_deemed")
//	public Integer getOvertimeHoursWithoutDeemed() {
//		return overtimeHoursWithoutDeemed;
//	}
//
//	/**
//	 *
//	 * @param overtimeHoursWithoutDeemed
//	 */
//	public void setOvertimeHoursWithoutDeemed(Integer overtimeHoursWithoutDeemed) {
//		this.overtimeHoursWithoutDeemed = overtimeHoursWithoutDeemed;
//	}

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
	public void clone(HaUserAttendanceByDayDto dto) {

		this.companyCd = dto.getCompanyCd();
		this.haUserId = dto.getHaUserId();
		this.targetYearMonth = dto.getTargetYearMonth();
		this.targetDay = dto.getTargetDay();
		this.workStartTimeStamping = dto.getWorkStartTimeStamping();
		this.workEndTimeStamping = dto.getWorkEndTimeStamping();
		this.workStartTimeShift = dto.getWorkStartTimeShift();
		this.workEndTimeShift = dto.getWorkEndTimeShift();
		this.workStartTimeRound = dto.getWorkStartTimeRound();
		this.workEndTimeRound = dto.getWorkEndTimeRound();
		this.workTime = dto.getWorkTime();
		this.actualLaborWithoutDeeming = dto.getActualLaborWithoutDeeming();
		this.deemedActualLabor = dto.getDeemedActualLabor();
		this.restTime1 = dto.getRestTime1();
		this.restTime2 = dto.getRestTime2();
		this.restTime3 = dto.getRestTime3();
		this.overtimeWork = dto.getOvertimeWork();
		this.remainingDeemedOvertimeHours = dto.getRemainingDeemedOvertimeHours();
		this.overtimeWork = dto.getOvertimeWork();
		this.otherTime = dto.getOtherTime();
		this.regUser = dto.getRegUser();
		this.regDate = dto.getRegDate();
		this.updUser = dto.getUpdUser();
		this.updDate = 	dto.getUpdDate();
		this.restTime1StartTime = dto.getRestTime1StartTime();
		this.restTime1EndTime = dto.getRestTime1EndTime();
		this.restTime2StartTime = dto.getRestTime2StartTime();
		this.restTime2EndTime = dto.getRestTime2EndTime();
		this.restTime3StartTime = dto.getRestTime3StartTime();
		this.restTime3EndTime = dto.getRestTime3EndTime();
		this.otherTimeStartTime = dto.getOtherTimeStartTime();
		this.otherTimeEndTime = dto.getOtherTimeEndTime();
	}

	/**
	 *
	 * @param dto
	 */
	public void setHaUserAttendanceDto(HaUserAttendanceDto dto) {

		this.companyCd = dto.getCompanyCd();
		this.haUserId = dto.getHaUserId();
		this.workStartTimeStamping = dto.getWorkStartTime();
		this.workEndTimeStamping = dto.getWorkEndTime();
		this.workStartTimeShift = dto.getShiftWorkStartTime();
		this.workEndTimeShift = dto.getShiftWorkEndTime();
		this.restTime1 = dto.getRestTime();
		this.restTime2 = dto.getRestTime2();
		this.restTime3 = dto.getRestTime3();
		this.otherTime = dto.getOtherTime();
		this.regUser = dto.getRegUser();
		this.regDate = dto.getRegDate();
		this.updUser = dto.getUpdUser();
		this.updDate = 	dto.getUpdDate();
		this.restTime1StartTime = dto.getRestStartTime();
		this.restTime1EndTime = dto.getRestEndTime();
		this.restTime2StartTime = dto.getRestStartTime2();
		this.restTime2EndTime = dto.getRestEndTime2();
		this.restTime3StartTime = dto.getRestStartTime3();
		this.restTime3EndTime = dto.getRestEndTime3();
		this.otherTimeStartTime = dto.getOtherStartTime();
		this.otherTimeEndTime = dto.getOtherEndTime();

		Calendar cal = Calendar.getInstance();
		cal.setTime(dto.getWorkDay());

		int day = cal.get(Calendar.DATE);
		int month = cal.get(Calendar.MONTH);

		this.targetDay = day < 10 ? "0" + day : "" + day;
		this.targetYearMonth = cal.get(Calendar.YEAR) + "" + (month < 10 ? "0" + (month + 1) : (month + 1));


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
//
//	public String getOvertimeHoursWithoutDeemedDisp() {
//		return overtimeHoursWithoutDeemedDisp;
//	}
//
//	public void setOvertimeHoursWithoutDeemedDisp(String overtimeHoursWithoutDeemedDisp) {
//		this.overtimeHoursWithoutDeemedDisp = overtimeHoursWithoutDeemedDisp;
//	}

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

	public Integer getWorkStartTimeStampingHours() {
		return workStartTimeStampingHours;
	}

	public void setWorkStartTimeStampingHours(Integer workStartTimeStampingHours) {
		this.workStartTimeStampingHours = workStartTimeStampingHours;
	}

	public Integer getWorkStartTimeStampingMinutes() {
		return workStartTimeStampingMinutes;
	}

	public void setWorkStartTimeStampingMinutes(Integer workStartTimeStampingMinutes) {
		this.workStartTimeStampingMinutes = workStartTimeStampingMinutes;
	}

	public Integer getWorkEndTimeStampingHours() {
		return workEndTimeStampingHours;
	}

	public void setWorkEndTimeStampingHours(Integer workEndTimeStampingHours) {
		this.workEndTimeStampingHours = workEndTimeStampingHours;
	}

	public Integer getWorkEndTimeStampingMinutes() {
		return workEndTimeStampingMinutes;
	}

	public void setWorkEndTimeStampingMinutes(Integer workEndTimeStampingMinutes) {
		this.workEndTimeStampingMinutes = workEndTimeStampingMinutes;
	}

	public Integer getRestTime1StartHours() {
		return restTime1StartHours;
	}

	public void setRestTime1StartHours(Integer restTime1StartHours) {
		this.restTime1StartHours = restTime1StartHours;
	}

	public Integer getRestTime1StartMinutes() {
		return restTime1StartMinutes;
	}

	public void setRestTime1StartMinutes(Integer restTime1StartMinutes) {
		this.restTime1StartMinutes = restTime1StartMinutes;
	}

	public Integer getRestTime1EndHours() {
		return restTime1EndHours;
	}

	public void setRestTime1EndHours(Integer restTime1EndHours) {
		this.restTime1EndHours = restTime1EndHours;
	}

	public Integer getRestTime1EndMinutes() {
		return restTime1EndMinutes;
	}

	public void setRestTime1EndMinutes(Integer restTime1EndMinutes) {
		this.restTime1EndMinutes = restTime1EndMinutes;
	}

	public Integer getRestTime2StartHours() {
		return restTime2StartHours;
	}

	public void setRestTime2StartHours(Integer restTime2StartHours) {
		this.restTime2StartHours = restTime2StartHours;
	}

	public Integer getRestTime2StartMinutes() {
		return restTime2StartMinutes;
	}

	public void setRestTime2StartMinutes(Integer restTime2StartMinutes) {
		this.restTime2StartMinutes = restTime2StartMinutes;
	}

	public Integer getRestTime2EndHours() {
		return restTime2EndHours;
	}

	public void setRestTime2EndHours(Integer restTime2EndHours) {
		this.restTime2EndHours = restTime2EndHours;
	}

	public Integer getRestTime2EndMinutes() {
		return restTime2EndMinutes;
	}

	public void setRestTime2EndMinutes(Integer restTime2EndMinutes) {
		this.restTime2EndMinutes = restTime2EndMinutes;
	}

	public Integer getRestTime3StartHours() {
		return restTime3StartHours;
	}

	public void setRestTime3StartHours(Integer restTime3StartHours) {
		this.restTime3StartHours = restTime3StartHours;
	}

	public Integer getRestTime3StartMinutes() {
		return restTime3StartMinutes;
	}

	public void setRestTime3StartMinutes(Integer restTime3StartMinutes) {
		this.restTime3StartMinutes = restTime3StartMinutes;
	}

	public Integer getRestTime3EndHours() {
		return restTime3EndHours;
	}

	public void setRestTime3EndHours(Integer restTime3EndHours) {
		this.restTime3EndHours = restTime3EndHours;
	}

	public Integer getRestTime3EndMinutes() {
		return restTime3EndMinutes;
	}

	public void setRestTime3EndMinutes(Integer restTime3EndMinutes) {
		this.restTime3EndMinutes = restTime3EndMinutes;
	}

	@Column("rest_time1_start_time")
	public Timestamp getRestTime1StartTime() {
		return restTime1StartTime;
	}

	public void setRestTime1StartTime(Timestamp restTime1StartTime) {
		this.restTime1StartTime = restTime1StartTime;
	}

	@Column("rest_time1_end_time")
	public Timestamp getRestTime1EndTime() {
		return restTime1EndTime;
	}

	public void setRestTime1EndTime(Timestamp restTime1EndTime) {
		this.restTime1EndTime = restTime1EndTime;
	}

	@Column("rest_time2_start_time")
	public Timestamp getRestTime2StartTime() {
		return restTime2StartTime;
	}

	public void setRestTime2StartTime(Timestamp restTime2StartTime) {
		this.restTime2StartTime = restTime2StartTime;
	}

	@Column("rest_time2_end_time")
	public Timestamp getRestTime2EndTime() {
		return restTime2EndTime;
	}

	public void setRestTime2EndTime(Timestamp restTime2EndTime) {
		this.restTime2EndTime = restTime2EndTime;
	}

	@Column("rest_time3_start_time")
	public Timestamp getRestTime3StartTime() {
		return restTime3StartTime;
	}

	public void setRestTime3StartTime(Timestamp restTime3StartTime) {
		this.restTime3StartTime = restTime3StartTime;
	}

	@Column("rest_time3_end_time")
	public Timestamp getRestTime3EndTime() {
		return restTime3EndTime;
	}

	public void setRestTime3EndTime(Timestamp restTime3EndTime) {
		this.restTime3EndTime = restTime3EndTime;
	}

	@Column("other_time_start_time")
	public Timestamp getOtherTimeStartTime() {
		return otherTimeStartTime;
	}

	public void setOtherTimeStartTime(Timestamp otherTimeStartTime) {
		this.otherTimeStartTime = otherTimeStartTime;
	}

	@Column("other_time_end_time")
	public Timestamp getOtherTimeEndTime() {
		return otherTimeEndTime;
	}

	public void setOtherTimeEndTime(Timestamp otherTimeEndTime) {
		this.otherTimeEndTime = otherTimeEndTime;
	}

	public Integer getOtherTimeStartHours() {
		return otherTimeStartHours;
	}

	public void setOtherTimeStartHours(Integer otherTimeStartHours) {
		this.otherTimeStartHours = otherTimeStartHours;
	}

	public Integer getOtherTimeStartMinutes() {
		return otherTimeStartMinutes;
	}

	public void setOtherTimeStartMinutes(Integer otherTimeStartMinutes) {
		this.otherTimeStartMinutes = otherTimeStartMinutes;
	}

	public Integer getOtherTimeEndHours() {
		return otherTimeEndHours;
	}

	public void setOtherTimeEndHours(Integer otherTimeEndHours) {
		this.otherTimeEndHours = otherTimeEndHours;
	}

	public Integer getOtherTimeEndMinutes() {
		return otherTimeEndMinutes;
	}

	public void setOtherTimeEndMinutes(Integer otherTimeEndMinutes) {
		this.otherTimeEndMinutes = otherTimeEndMinutes;
	}

	public Integer getOvertimeWorkHours() {
		return overtimeWorkHours;
	}

	public void setOvertimeWorkHours(Integer overtimeWorkHours) {
		this.overtimeWorkHours = overtimeWorkHours;
	}

	public Integer getOvertimeWorkMinutes() {
		return overtimeWorkMinutes;
	}

	public void setOvertimeWorkMinutes(Integer overtimeWorkMinutes) {
		this.overtimeWorkMinutes = overtimeWorkMinutes;
	}

	public boolean isOvertimeWorkEditFlg() {
		return overtimeWorkEditFlg;
	}

	public void setOvertimeWorkEditFlg(boolean overtimeWorkEditFlg) {
		this.overtimeWorkEditFlg = overtimeWorkEditFlg;
	}


}
