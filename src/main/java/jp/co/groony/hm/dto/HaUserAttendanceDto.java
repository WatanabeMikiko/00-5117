/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

import jp.co.groony.util.GrDate;

/**
 * @author m.kayahara
 *
 */
@Bean(table="ha_user_attendance")
public class HaUserAttendanceDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -7068803165266856867L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 販促ユーザID
	 */
	private String haUserId;
	/**
	 * 稼動日
	 */
	private Timestamp workDay;
	/**
	 * 出勤時間
	 */
	private Timestamp workStartTime;
	/**
	 * 退勤時間
	 */
	private Timestamp workEndTime;
	/**
	 * 稼動時間
	 */
	private Integer workTime;
	/**
	 * 休憩開始時間
	 */
	private Timestamp restStartTime;
	/**
	 * 休憩終了時間
	 */
	private Timestamp restEndTime;
	/**
	 * 休憩時間
	 */
	private Integer restTime;
	/**
	 * 休憩開始時間2
	 */
	private Timestamp restStartTime2;
	/**
	 * 休憩終了時間2
	 */
	private Timestamp restEndTime2;
	/**
	 * 休憩時間2
	 */
	private Integer restTime2;
	/**
	 * 休憩開始時間3
	 */
	private Timestamp restStartTime3;
	/**
	 * 休憩終了時間3
	 */
	private Timestamp restEndTime3;
	/**
	 * 休憩時間3
	 */
	private Integer restTime3;
	/**
	 * 折衝・その他 開始時間
	 */
	private Timestamp otherStartTime;
	/**
	 * 折衝・その他 終了時間
	 */
	private Timestamp otherEndTime;
	/**
	 * 折衝・その他 時間
	 */
	private Integer otherTime;
	/**
	 * 残業時間
	 */
	private Integer overtimeWork;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日
	 */
	private Timestamp regDate;
	/**
	 * アップデートユーザ
	 */
	private String updUser;
	/**
	 * アップデート日
	 */
	private Timestamp updDate;
	/**
	 * 同期日
	 */
	private Timestamp syncKeyDate;

	/**
	 * 残業時間編集フラグ
	 */
	private boolean overtimeWorkEditFlg;

	//-------------------------------------
	// DB以外の項目
	//-------------------------------------
	/**
	 * 日付
	 */
	private Timestamp openDate;

	/**
	 * 曜日コード
	 */
	private String weekCd;

	/**
	 * 曜日テキスト
	 */
	private String weekText;

	/**
	 * 日付(表示用)
	 */
	public String openDateDisp;

	/**
	 * ユーザ名
	 */
	private String haUserName;

	/**
	 * 性別
	 */
	private String haUserSex;

	/**
	 * 出勤日数
	 */
	private String attendanceDays;

	//--------------------------------------
	// 表示項目( 一覧画面用 )
	//--------------------------------------
	/**
	 * 出勤時間(表示用)
	 */
	private String workStartTimeDisp;

	/**
	 * 退勤時間(表示用)
	 */
	private String workEndTimeDisp;

	/**
	 * 実働時間(表示用)
	 */
	private String workTimeDisp;

	/**
	 * 実働時間(表示用：時)
	 */
	private Integer workTimeHourDisp;


	/**
	 * 実働時間(表示用：分)
	 */
	private Integer workTimeMinitusDisp;

	/**
	 * 休憩時間(表示用)
	 */
	private String restTimeDisp;

	/**
	 * 残業時間(表示用)
	 */
	private String overworkTimeDisp;

	/**
	 * 残業時間(表示用：時)
	 */
	private Integer overworkTimeHourDisp;

	/**
	 * 残業時間(表示用：分)
	 */
	private Integer overworkTimeMinitusDisp;

	/**
	 * 折衝・その他時間(表示用)
	 */
	private String otherTimeDisp;

	/**
	 * 折衝・その他時間(表示用：時)
	 */
	private Integer otherTimeHourDisp;

	/**
	 * 折衝・その他時間(表示用：分)
	 */
	private Integer otherTimeMinitusDisp;

	//--------------------------------------
	// 表示項目( 編集画面用 )
	//--------------------------------------
	/**
	 * 出勤時間(時)
	 */
	private Integer workStartTimeHour;

	/**
	 * 出勤時間(分)
	 */
	private Integer workStartTimeMinitus;

	/**
	 * 退勤時間(時)
	 */
	private Integer workEndTimeHour;

	/**
	 * 退勤時間(分)
	 */
	private Integer workEndTimeMinitus;

	/**
	 * 休憩開始時間(時)
	 */
	private Integer restStartTimeHour;

	/**
	 * 休憩開始時間(分)
	 */
	private Integer restStartTimeMinitus;

	/**
	 * 休憩終了時間(時)
	 */
	private Integer restEndTimeHour;

	/**
	 * 休憩終了時間(分)
	 */
	private Integer restEndTimeMinitus;

	/**
	 * 残業時間(時)
	 */
	private Integer overTimeWorkHour;

	/**
	 * 残業時間(分)
	 */
	private Integer overTimeWorkMinitus;

	/**
	 * 折衝・その他開始時間(時)
	 */
	private Integer otherStartTimeHour;

	/**
	 * 折衝・その他開始時間(分)
	 */
	private Integer otherStartTimeMinitus;

	/**
	 * 折衝・その他終了時間(時)
	 */
	private Integer otherEndTimeHour;

	/**
	 * 折衝・その他終了時間(分)
	 */
	private Integer otherEndTimeMinitus;

	//スプレッド add 20210106 start
	/**
	 * Attendance list to hold monthly sets
	 */
	private List<HaUserAttendanceDto> haUserAttendanceList;

//	/**
//	 * roundOffWorkStartTime
//	 */
//	private Timestamp roundOffWorkStartTime;
//
//	/**
//	 * roundOffWorkEndTime
//	 */
//	private Timestamp roundOffWorkEndTime;

	/**
	 * shiftWorkStartTime
	 */
	private Timestamp shiftWorkStartTime;

	/**
	 * shiftWorkEndTime
	 */
	private Timestamp shiftWorkEndTime;

	//スプレッド add 20210106 end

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
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId セットする haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return workDay
	 */
	@Column("work_day")
	public Timestamp getWorkDay() {
		return workDay;
	}

	/**
	 * @param workDay セットする workDay
	 */
	public void setWorkDay(Timestamp workDay) {
		this.workDay = workDay;
	}

	/**
	 * @return workStartTime
	 */
	@Column("work_start_time")
	public Timestamp getWorkStartTime() {
		return workStartTime;
	}

	/**
	 * @param workStartTime セットする workStartTime
	 */
	public void setWorkStartTime(Timestamp workStartTime) {
		this.workStartTime = workStartTime;
	}

	/**
	 * @return workEndTime
	 */
	@Column("work_end_time")
	public Timestamp getWorkEndTime() {
		return workEndTime;
	}

	/**
	 * @param workEndTime セットする workEndTime
	 */
	public void setWorkEndTime(Timestamp workEndTime) {
		this.workEndTime = workEndTime;
	}

	/**
	 * @return workTime
	 */
	@Column("work_time")
	public Integer getWorkTime() {
		return workTime;
	}

	/**
	 * @param workTime セットする workTime
	 */
	public void setWorkTime(Integer workTime) {
		this.workTime = workTime;
	}

	/**
	 * @return restStartTime
	 */
	@Column("rest_start_time")
	public Timestamp getRestStartTime() {
		return restStartTime;
	}

	/**
	 * @param restStartTime セットする restStartTime
	 */
	public void setRestStartTime(Timestamp restStartTime) {
		this.restStartTime = restStartTime;
	}

	/**
	 * @return restEndTime
	 */
	@Column("rest_end_time")
	public Timestamp getRestEndTime() {
		return restEndTime;
	}

	/**
	 * @param restEndTime セットする restEndTime
	 */
	public void setRestEndTime(Timestamp restEndTime) {
		this.restEndTime = restEndTime;
	}

	/**
	 * @return restTime
	 */
	@Column("rest_time")
	public Integer getRestTime() {
		return restTime;
	}

	/**
	 * @param restTime セットする restTime
	 */
	public void setRestTime(Integer restTime) {
		this.restTime = restTime;
	}

	/**
	 * @return otherStartTime
	 */
	@Column("other_start_time")
	public Timestamp getOtherStartTime() {
		return otherStartTime;
	}

	/**
	 * @param otherStartTime セットする otherStartTime
	 */
	public void setOtherStartTime(Timestamp otherStartTime) {
		this.otherStartTime = otherStartTime;
	}

	/**
	 * @return otherEndTime
	 */
	@Column("other_end_time")
	public Timestamp getOtherEndTime() {
		return otherEndTime;
	}

	/**
	 * @param otherEndTime セットする otherEndTime
	 */
	public void setOtherEndTime(Timestamp otherEndTime) {
		this.otherEndTime = otherEndTime;
	}

	/**
	 * @return otherTime
	 */
	@Column("other_time")
	public Integer getOtherTime() {
		return otherTime;
	}

	/**
	 * @param otherTime セットする otherTime
	 */
	public void setOtherTime(Integer otherTime) {
		this.otherTime = otherTime;
	}

	/**
	 * @return overtimeWork
	 */
	@Column("overtime_work")
	public Integer getOvertimeWork() {
		return overtimeWork;
	}

	/**
	 * @param overtimeWork セットする overtimeWork
	 */
	public void setOvertimeWork(Integer overtimeWork) {
		this.overtimeWork = overtimeWork;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

	/**
	 * @return syncKeyDate
	 */
	@Column("sync_key_date")
	public Timestamp getSyncKeyDate() {
		return syncKeyDate;
	}

	/**
	 * @param syncKeyDate セットする syncKeyDate
	 */
	public void setSyncKeyDate(Timestamp syncKeyDate) {
		this.syncKeyDate = syncKeyDate;
	}

	/**
	 * @param overtimeWorkEditFlg セットする overtimeWorkEditFlg
	 */
	public void setOvertimeWorkEditFlg(boolean overtimeWorkEditFlg) {
		this.overtimeWorkEditFlg = overtimeWorkEditFlg;
	}

	/**
	 * @return overtimeWorkEditFlg
	 */
	@Column("overtime_work_edit_flg")
	public boolean isOvertimeWorkEditFlg() {
		return overtimeWorkEditFlg;
	}

	/**
	 * @param openDate セットする openDate
	 */
	public void setOpenDate(Timestamp openDate) {
		this.openDate = openDate;
	}

	/**
	 * @return openDate
	 */
	public Timestamp getOpenDate() {
		return openDate;
	}

	/**
	 * @param weekCd セットする weekCd
	 */
	public void setWeekCd(String weekCd) {
		this.weekCd = weekCd;
	}

	/**
	 * @return weekCd
	 */
	public String getWeekCd() {
		return weekCd;
	}

	/**
	 * @param weekText セットする weekText
	 */
	public void setWeekText(String weekText) {
		this.weekText = weekText;
	}

	/**
	 * @return weekText
	 */
	public String getWeekText() {
		return weekText;
	}

	/**
	 * @return OpenDateDisp
	 */
	public String getOpenDateDisp() {
			return new DecimalFormat("0").format(Integer.valueOf(GrDate.timestampToStr(this.openDate,"dd"))) + "日（" + this.weekText + "）";
	}

	/**
	 * @param haUserName セットする haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	/**
	 * @return haUserName
	 */
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @param haUserSex セットする haUserSex
	 */
	public void setHaUserSex(String haUserSex) {
		this.haUserSex = haUserSex;
	}

	/**
	 * @return haUserSex
	 */
	public String getHaUserSex() {
		return haUserSex;
	}

	/**
	 * @param attendanceDays セットする attendanceDays
	 */
	public void setAttendanceDays(String attendanceDays) {
		this.attendanceDays = attendanceDays;
	}

	/**
	 * @return attendanceDays
	 */
	public String getAttendanceDays() {
		return attendanceDays;
	}

	/**
	 * @param workStartTimeDisp セットする workStartTimeDisp
	 */
	public void setWorkStartTimeDisp(String workStartTimeDisp) {
		this.workStartTimeDisp = workStartTimeDisp;
	}

	/**
	 * @return workStartTimeDisp
	 */
	public String getWorkStartTimeDisp() {
		return workStartTimeDisp;
	}

	/**
	 * @param workEndTimeDisp セットする workEndTimeDisp
	 */
	public void setWorkEndTimeDisp(String workEndTimeDisp) {
		this.workEndTimeDisp = workEndTimeDisp;
	}

	/**
	 * @return workEndTimeDisp
	 */
	public String getWorkEndTimeDisp() {
		return workEndTimeDisp;
	}

	/**
	 * @param workTimeDisp セットする workTimeDisp
	 */
	public void setWorkTimeDisp(String workTimeDisp) {
		this.workTimeDisp = workTimeDisp;
	}

	/**
	 * @return workTimeDisp
	 */
	public String getWorkTimeDisp() {
		return workTimeDisp;
	}

	/**
	 * @param workTimeHourDisp セットする workTimeHourDisp
	 */
	public void setWorkTimeHourDisp(Integer workTimeHourDisp) {
		this.workTimeHourDisp = workTimeHourDisp;
	}

	/**
	 * @return workTimeHourDisp
	 */
	public Integer getWorkTimeHourDisp() {
		return workTimeHourDisp;
	}

	/**
	 * @param workTimeMinitusDisp セットする workTimeMinitusDisp
	 */
	public void setWorkTimeMinitusDisp(Integer workTimeMinitusDisp) {
		this.workTimeMinitusDisp = workTimeMinitusDisp;
	}

	/**
	 * @return workTimeMinitusDisp
	 */
	public Integer getWorkTimeMinitusDisp() {
		return workTimeMinitusDisp;
	}

	/**
	 * @param restTimeDisp セットする restTimeDisp
	 */
	public void setRestTimeDisp(String restTimeDisp) {
		this.restTimeDisp = restTimeDisp;
	}

	/**
	 * @return restTimeDisp
	 */
	public String getRestTimeDisp() {
		return restTimeDisp;
	}

	/**
	 * @param overworkTimeDisp セットする overworkTimeDisp
	 */
	public void setOverworkTimeDisp(String overworkTimeDisp) {
		this.overworkTimeDisp = overworkTimeDisp;
	}

	/**
	 * @return overworkTimeDisp
	 */
	public String getOverworkTimeDisp() {
		return overworkTimeDisp;
	}

	/**
	 * @param overworkTimeHourDisp セットする overworkTimeHourDisp
	 */
	public void setOverworkTimeHourDisp(Integer overworkTimeHourDisp) {
		this.overworkTimeHourDisp = overworkTimeHourDisp;
	}

	/**
	 * @return overworkTimeHourDisp
	 */
	public Integer getOverworkTimeHourDisp() {
		return overworkTimeHourDisp;
	}

	/**
	 * @param overworkTimeMinitusDisp セットする overworkTimeMinitusDisp
	 */
	public void setOverworkTimeMinitusDisp(Integer overworkTimeMinitusDisp) {
		this.overworkTimeMinitusDisp = overworkTimeMinitusDisp;
	}

	/**
	 * @return overworkTimeMinitusDisp
	 */
	public Integer getOverworkTimeMinitusDisp() {
		return overworkTimeMinitusDisp;
	}

	/**
	 * @param otherTimeDisp セットする otherTimeDisp
	 */
	public void setOtherTimeDisp(String otherTimeDisp) {
		this.otherTimeDisp = otherTimeDisp;
	}

	/**
	 * @return otherTimeDisp
	 */
	public String getOtherTimeDisp() {
		return otherTimeDisp;
	}

	/**
	 * @param otherTimeHourDisp セットする otherTimeHourDisp
	 */
	public void setOtherTimeHourDisp(Integer otherTimeHourDisp) {
		this.otherTimeHourDisp = otherTimeHourDisp;
	}

	/**
	 * @return otherTimeHourDisp
	 */
	public Integer getOtherTimeHourDisp() {
		return otherTimeHourDisp;
	}

	/**
	 * @param otherTimeMinitusDisp セットする otherTimeMinitusDisp
	 */
	public void setOtherTimeMinitusDisp(Integer otherTimeMinitusDisp) {
		this.otherTimeMinitusDisp = otherTimeMinitusDisp;
	}

	/**
	 * @return otherTimeMinitusDisp
	 */
	public Integer getOtherTimeMinitusDisp() {
		return otherTimeMinitusDisp;
	}

	/**
	 * @param workStartTimeHour セットする workStartTimeHour
	 */
	public void setWorkStartTimeHour(Integer workStartTimeHour) {
		this.workStartTimeHour = workStartTimeHour;
	}

	/**
	 * @return workStartTimeHour
	 */
	public Integer getWorkStartTimeHour() {
		return workStartTimeHour;
	}

	/**
	 * @param workStartTimeMinitus セットする workStartTimeMinitus
	 */
	public void setWorkStartTimeMinitus(Integer workStartTimeMinitus) {
		this.workStartTimeMinitus = workStartTimeMinitus;
	}

	/**
	 * @return workStartTimeMinitus
	 */
	public Integer getWorkStartTimeMinitus() {
		return workStartTimeMinitus;
	}

	/**
	 * @param workEndTimeHour セットする workEndTimeHour
	 */
	public void setWorkEndTimeHour(Integer workEndTimeHour) {
		this.workEndTimeHour = workEndTimeHour;
	}

	/**
	 * @return workEndTimeHour
	 */
	public Integer getWorkEndTimeHour() {
		return workEndTimeHour;
	}

	/**
	 * @param workEndTimeMinitus セットする workEndTimeMinitus
	 */
	public void setWorkEndTimeMinitus(Integer workEndTimeMinitus) {
		this.workEndTimeMinitus = workEndTimeMinitus;
	}

	/**
	 * @return workEndTimeMinitus
	 */
	public Integer getWorkEndTimeMinitus() {
		return workEndTimeMinitus;
	}

	/**
	 * @param restStartTimeHour セットする restStartTimeHour
	 */
	public void setRestStartTimeHour(Integer restStartTimeHour) {
		this.restStartTimeHour = restStartTimeHour;
	}

	/**
	 * @return restStartTimeHour
	 */
	public Integer getRestStartTimeHour() {
		return restStartTimeHour;
	}

	/**
	 * @param restStartTimeMinitus セットする restStartTimeMinitus
	 */
	public void setRestStartTimeMinitus(Integer restStartTimeMinitus) {
		this.restStartTimeMinitus = restStartTimeMinitus;
	}

	/**
	 * @return restStartTimeMinitus
	 */
	public Integer getRestStartTimeMinitus() {
		return restStartTimeMinitus;
	}

	/**
	 * @param restEndTimeHour セットする restEndTimeHour
	 */
	public void setRestEndTimeHour(Integer restEndTimeHour) {
		this.restEndTimeHour = restEndTimeHour;
	}

	/**
	 * @return restEndTimeHour
	 */
	public Integer getRestEndTimeHour() {
		return restEndTimeHour;
	}

	/**
	 * @param restEndTimeMinitus セットする restEndTimeMinitus
	 */
	public void setRestEndTimeMinitus(Integer restEndTimeMinitus) {
		this.restEndTimeMinitus = restEndTimeMinitus;
	}

	/**
	 * @return restEndTimeMinitus
	 */
	public Integer getRestEndTimeMinitus() {
		return restEndTimeMinitus;
	}

	/**
	 * @param otherStartTimeHour セットする otherStartTimeHour
	 */
	public void setOtherStartTimeHour(Integer otherStartTimeHour) {
		this.otherStartTimeHour = otherStartTimeHour;
	}

	/**
	 * @return otherStartTimeHour
	 */
	public Integer getOtherStartTimeHour() {
		return otherStartTimeHour;
	}

	/**
	 * @param otherStartTimeMinitus セットする otherStartTimeMinitus
	 */
	public void setOtherStartTimeMinitus(Integer otherStartTimeMinitus) {
		this.otherStartTimeMinitus = otherStartTimeMinitus;
	}

	/**
	 * @return otherStartTimeMinitus
	 */
	public Integer getOtherStartTimeMinitus() {
		return otherStartTimeMinitus;
	}

	/**
	 * @param otherEndTimeHour セットする otherEndTimeHour
	 */
	public void setOtherEndTimeHour(Integer otherEndTimeHour) {
		this.otherEndTimeHour = otherEndTimeHour;
	}

	/**
	 * @return otherEndTimeHour
	 */
	public Integer getOtherEndTimeHour() {
		return otherEndTimeHour;
	}

	/**
	 * @param otherEndTimeMinitus セットする otherEndTimeMinitus
	 */
	public void setOtherEndTimeMinitus(Integer otherEndTimeMinitus) {
		this.otherEndTimeMinitus = otherEndTimeMinitus;
	}

	/**
	 * @return otherEndTimeMinitus
	 */
	public Integer getOtherEndTimeMinitus() {
		return otherEndTimeMinitus;
	}

	/**
	 * @param overTimeWorkHour セットする overworkTimeHour
	 */
	public void setOverTimeWorkHour(Integer overTimeWorkHour) {
		this.overTimeWorkHour = overTimeWorkHour;
	}

	/**
	 * @return overTimeWorkHour
	 */
	public Integer getOverTimeWorkHour() {
		return overTimeWorkHour;
	}

	/**
	 * @param overTimeWorkMinitus セットする overTimeWorkMinitus
	 */
	public void setOverTimeWorkMinitus(Integer overTimeWorkMinitus) {
		this.overTimeWorkMinitus = overTimeWorkMinitus;
	}

	/**
	 * @return overworkTimeMinitus
	 */
	public Integer getOverTimeWorkMinitus() {
		return overTimeWorkMinitus;
	}

	//スプレッド add 20210106 start
		/**
		 * Set user attendance list
		 * @return
		 */
		public List<HaUserAttendanceDto> getHaUserAttendanceList() {
			return haUserAttendanceList;
		}

		/**
		 * Get user attendance list
		 * @param haUserAttendanceList
		 */
		public void setHaUserAttendanceList(List<HaUserAttendanceDto> haUserAttendanceList) {
			this.haUserAttendanceList = haUserAttendanceList;
		}

//		/**
//		 *
//		 * @return
//		 */
//		@Column("round_off_work_start_time")
//		public Timestamp getRoundOffWorkStartTime() {
//			return roundOffWorkStartTime;
//		}
//
//		/**
//		 *
//		 * @param roundOffWorkStartTime
//		 */
//		public void setRoundOffWorkStartTime(Timestamp roundOffWorkStartTime) {
//			this.roundOffWorkStartTime = roundOffWorkStartTime;
//		}
//
//		/**
//		 *
//		 * @return
//		 */
//		@Column("round_off_work_end_time")
//		public Timestamp getRoundOffWorkEndTime() {
//			return roundOffWorkEndTime;
//		}
//
//		/**
//		 *
//		 * @param roundOffWorkEndTime
//		 */
//		public void setRoundOffWorkEndTime(Timestamp roundOffWorkEndTime) {
//			this.roundOffWorkEndTime = roundOffWorkEndTime;
//		}

		/**
		 *
		 * @return restTime2
		 */
		@Column("rest_time2")
		public Integer getRestTime2() {
			return restTime2;
		}

		/**
		 *
		 * @param restTime2 set restTime2
		 */
		public void setRestTime2(Integer restTime2) {
			this.restTime2 = restTime2;
		}

		/**
		 *
		 * @return restTime3
		 */
		@Column("rest_time3")
		public Integer getRestTime3() {
			return restTime3;
		}

		/**
		 *
		 * @param restTime3 set restTime3
		 */
		public void setRestTime3(Integer restTime3) {
			this.restTime3 = restTime3;
		}

		/**
		 *
		 * @return shiftWorkStartTime
		 */
		public Timestamp getShiftWorkStartTime() {
			return shiftWorkStartTime;
		}

		/**
		 *
		 * @param shiftWorkStartTime set shiftWorkStartTime
		 */
		public void setShiftWorkStartTime(Timestamp shiftWorkStartTime) {
			this.shiftWorkStartTime = shiftWorkStartTime;
		}

		/**
		 *
		 * @return shiftWorkEndTime
		 */
		public Timestamp getShiftWorkEndTime() {
			return shiftWorkEndTime;
		}

		/**
		 *
		 * @param shiftWorkEndTime set shiftWorkEndTime
		 */
		public void setShiftWorkEndTime(Timestamp shiftWorkEndTime) {
			this.shiftWorkEndTime = shiftWorkEndTime;
		}

		/**
		 * @return restStartTime2
		 */
		public Timestamp getRestStartTime2() {
			return restStartTime2;
		}

		/**
		 * @param restStartTime2 セットする restStartTime2
		 */
		public void setRestStartTime2(Timestamp restStartTime2) {
			this.restStartTime2 = restStartTime2;
		}

		/**
		 * @return restEndTime2
		 */
		public Timestamp getRestEndTime2() {
			return restEndTime2;
		}

		/**
		 * @param restEndTime2 セットする restEndTime2
		 */
		public void setRestEndTime2(Timestamp restEndTime2) {
			this.restEndTime2 = restEndTime2;
		}

		/**
		 * @return restStartTime3
		 */
		public Timestamp getRestStartTime3() {
			return restStartTime3;
		}

		/**
		 * @param restStartTime3 セットする restStartTime3
		 */
		public void setRestStartTime3(Timestamp restStartTime3) {
			this.restStartTime3 = restStartTime3;
		}

		/**
		 * @return restEndTime3
		 */
		public Timestamp getRestEndTime3() {
			return restEndTime3;
		}

		/**
		 * @param restEndTime3 セットする restEndTime3
		 */
		public void setRestEndTime3(Timestamp restEndTime3) {
			this.restEndTime3 = restEndTime3;
		}

		//スプレッド add 20210106 end
	}
