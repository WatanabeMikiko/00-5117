package jp.co.groony.hm.logic;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.dao.AttendanceRoundoffDao;
import jp.co.groony.hm.dao.HaUserAttendanceAggregateDao;
import jp.co.groony.hm.dao.HaUserAttendanceByDayDao;
import jp.co.groony.hm.dao.HaUserAttendanceDao;
import jp.co.groony.hm.dao.HaUserDeemedOvertimeDao;
import jp.co.groony.hm.dao.HaUserHolidayTimeDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.ShiftPatternDao;
import jp.co.groony.hm.dto.AttendanceRoundoffDto;
import jp.co.groony.hm.dto.HaUserAttendanceAggregateDto;
import jp.co.groony.hm.dto.HaUserAttendanceByDayDto;
import jp.co.groony.hm.dto.HaUserAttendanceDto;
import jp.co.groony.hm.dto.HaUserDeemedOvertimeDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ShiftPatternDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrNumeric;

/**
 * 販促ユーザ勤怠管理集計ロジック
 * @author kakuta
 *
 */
public class HaUserAttendanceAgrregateLogic {

	/**
	 * 販促ユーザ勤怠管理集計DAO
	 */
	public HaUserAttendanceAggregateDao haUserAttendanceAggregateDao;

	/**
	 * 販促ユーザ勤怠管理日別DAO
	 */
	public HaUserAttendanceByDayDao haUserAttendanceByDayDao;

	/**
	 * 販促ユーザみなし残業DAO
	 */
	public HaUserDeemedOvertimeDao haUserDeemedOvertimeDao;

	/**
	 * 販促ユーザ勤怠管理DAO
	 */
	public HaUserAttendanceDao haUserAttendanceDao;

	/**
	 * 店員休日時間DAO
	 */
	public HaUserHolidayTimeDao haUserHolidayTimeDao;

	/**
	 * 出退勤時刻丸め値DAO
	 */
	public AttendanceRoundoffDao attendanceRoundoffDao;

	/**
	 * 販促ユーザDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * シフトパターンテーブルDAO
	 */
	public ShiftPatternDao shiftPatternDao;

	/**
	 * 店舗グループテキスト共通ロジック
	 */
	public HmTenpoGroupLogic hmTenpoGroupLogic;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 販促ユーザID
	 */
	private String haUserId;

	/**
	 * 開始年月日
	 */
	private Timestamp fromDate;

	/**
	 * 終了年月日
	 */
	private Timestamp toDate;

	/**
	 * 対象年月(yyyyMM)
	 */
	private String targetYearMonth;

	/**
	 * シフトパターンの勤務時間（分）
	 */
	private Integer shiftWorkingHours;

	/**
	 * 出勤日数
	 */
	private Integer attendanceDays = 0;

	/**
	 * 月間みなし無し残業時間
	 */
	private Integer totalDeemedOvertime = 0;

	/**
	 * 月間実働時間
	 */
	private Integer totalWorkTime = 0;

	/**
	 * 月間みなし無し実労働
	 */
	private Integer totalDeemedActualWork = 0;

	/**
	 * 月間みなし込み実労働
	 */
	private Integer totalActualWorkWithoutDeemed = 0;

	/**
	 * 月間残業時間
	 */
	private Integer totatlOvertime = 0;

	/**
	 * 月間折衝・その他時間
	 */
	private Integer totalOtherTime = 0;

	/**
	 * 対象年月(yyyyMM)
	 */
	private String monthlyTargetYearMonth;


	/**
	 * 販促ユーザ勤怠日別月別集計
	 * Process attendance calculations for deemed hours
	 * @param companyCd	会社コード
	 * @param haUserId		ユーザID
	 * @param fromDate		開始日
	 * @param toDate		終了日
	 * @param deemedOvertimeFlag
	 *
	 * @throws ParseException
	 */
	public void processAttendance(String companyCd, String haUserId, String fromDate, String toDate, boolean deemedOvertimeFlag) throws ParseException {

		this.companyCd = Integer.parseInt(companyCd);
		this.haUserId = haUserId;
		this.fromDate = GrDate.strToTimestamp(fromDate, "yyyy-MM-dd");
		this.toDate = GrDate.strToTimestamp(toDate, "yyyy-MM-dd");

		//販促ユーザみなし残業取得
		HaUserDeemedOvertimeDto hudoDto = this.haUserDeemedOvertimeDao.selectLatestDeemedSettings(
				this.companyCd, this.haUserId, this.fromDate);

		if (hudoDto == null) {
			hudoDto = new HaUserDeemedOvertimeDto();
			hudoDto.setCompanyCd(Integer.valueOf(companyCd));
			hudoDto.setHaUserId(haUserId);
			hudoDto.setYearOfApplication(1970);
			hudoDto.setMonthOfApplication(1);
			hudoDto.setDeemedOvertimeHours(0);
			hudoDto.setDeemedOvertimeMinutes(0);
		}

		Integer deemedOvertimeRemaining = 0;
		if (deemedOvertimeFlag) {
			deemedOvertimeRemaining = GrNumeric.n2z(hudoDto.getDeemedOvertimeHours()) * 60
					+ GrNumeric.n2z(hudoDto.getDeemedOvertimeMinutes());
		}

		this.targetYearMonth = GrDate.timestampToStr(this.fromDate, "yyyyMM");
		this.monthlyTargetYearMonth = this.targetYearMonth;

		HansokuUserDto hansokuUserDto = this.hansokuUserDao.selectById(this.companyCd, haUserId);
		Integer officeCd = hmTenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(hansokuUserDto.getTenpoGroupNo());

		//勤務設定取得
		AttendanceRoundoffDto arDto = this.attendanceRoundoffDao.selectDtoById(this.companyCd, officeCd);
		if (arDto == null) {
			arDto = new AttendanceRoundoffDto();
			arDto.setCompanyCd(Integer.valueOf(companyCd));
			arDto.setOfficeCd(officeCd);
			arDto.setRoundOffValue(0);
			arDto.setMorningOvertime(true);
			arDto.setEveningOvertime(true);
			arDto.setWorkingMinutesRequiredToSubtractBreakTime(0);
			arDto.setBreakTimeSubtractedFromWorkingHours("0");
		}

		//販促ユーザ勤怠管理テーブルから対象ユーザの勤怠を取得
		List<HaUserAttendanceDto> hauserAttendanceList = this.haUserAttendanceDao
				.selectHaUserAttendanceDays(this.companyCd, this.haUserId, this.fromDate, this.toDate);

		HaUserAttendanceByDayDto haUserDailyDto = null;
		HaUserAttendanceAggregateDto haUserMonthlyDto = null;

		HaUserAttendanceByDayDto huabdDto = null;
		HaUserAttendanceAggregateDto huaaDto = null;

		HaUserHolidayTimeDto[] huhtList = null;
		ShiftPatternDto spDto = null;
		Integer totalRestTime;

		//attendance by day for complete month
		for (HaUserAttendanceDto attendanceInnerDto : hauserAttendanceList) {

			huabdDto = new HaUserAttendanceByDayDto();
			huabdDto.setHaUserAttendanceDto(attendanceInnerDto);

			//シフトパターンの休憩時間（分）を設定
			totalRestTime = 0;

			//年月(yyyy/mm)
			huabdDto.setTargetYearMonth(this.targetYearMonth);
			//日(dd)
			huabdDto.setTargetDay(GrDate.timestampToStr(attendanceInnerDto.getWorkDay(), "dd"));

			//シフト表を取得
			huhtList = haUserHolidayTimeDao.selectHaUserWorkdayList(this.companyCd, officeCd, this.haUserId,
					GrDate.timestampToDate(attendanceInnerDto.getWorkDay()),
					GrDate.timestampToDate(attendanceInnerDto.getWorkDay()));

			if (huhtList.length > 0) {
				//出勤時間（シフト）を設定
				huabdDto.setWorkStartTimeShift(GrDate.combineDateTime(attendanceInnerDto.getWorkDay(),
						huhtList[0].getHuhWorkStartTime(), "MILLISECOND"));
				//退勤時間（シフト）を設定
				if (huhtList[0].getHuhWorkStartTime().compareTo(huhtList[0].getHuhWorkEndTime()) < 0) {
					huabdDto.setWorkEndTimeShift(GrDate.combineDateTime(attendanceInnerDto.getWorkDay(),
							huhtList[0].getHuhWorkEndTime(), "MILLISECOND"));
				} else {
					huabdDto.setWorkEndTimeShift(GrDate.combineDateTime(
							GrDate.addDate(attendanceInnerDto.getWorkDay(), 1),
							huhtList[0].getHuhWorkEndTime(), "MILLISECOND"));
				}
				if (huabdDto.getWorkStartTimeStamping() != null && huabdDto.getWorkEndTimeStamping() != null
						&& arDto.getRoundOffValue() != null) {
					if (arDto.getRoundOffValue() != null && arDto.getRoundOffValue() != 0) {
						//出勤時間（丸め）を設定
						huabdDto.setWorkStartTimeRound(GrDate.MinutecCeil(huabdDto.getWorkStartTimeStamping(),
								huabdDto.getWorkStartTimeShift(), arDto.getRoundOffValue()));
						//退勤時間（丸め）を設定
						huabdDto.setWorkEndTimeRound(GrDate.MinutecFloor(huabdDto.getWorkEndTimeStamping(),
								huabdDto.getWorkEndTimeShift(), arDto.getRoundOffValue()));
					} else {
						//出勤時間（丸め）を設定
						huabdDto.setWorkStartTimeRound(huabdDto.getWorkStartTimeStamping());
						//退勤時間（丸め）を設定
						huabdDto.setWorkEndTimeRound(huabdDto.getWorkEndTimeStamping());
					}

					//シフトパターン取得
					spDto = this.shiftPatternDao.selectByCompanyCdShiftPatternCd(huhtList[0].getCompanyCd(),
							huhtList[0].getShiftPatternCd());
					if (spDto == null) {
						spDto = new ShiftPatternDto();
						spDto.setWork_start_time(huhtList[0].getHuhWorkStartTime());	//出勤時刻
						spDto.setWork_end_time(huhtList[0].getHuhWorkEndTime());		//退勤時刻v
						spDto.setRest_start_time(huhtList[0].getHuhRestStartTime());	//休憩開始時間
						spDto.setRest_end_time(huhtList[0].getHuhRestEndTime());		//休憩終了時間
						spDto.setRest_start_time2(huhtList[0].getHuhRestStartTime2());	//休憩開始時間2
						spDto.setRest_end_time2(huhtList[0].getHuhRestEndTime2());		//休憩終了時間2
						spDto.setRest_start_time3(huhtList[0].getHuhRestStartTime3());	//休憩開始時間3
						spDto.setRest_end_time3(huhtList[0].getHuhRestEndTime3());		//休憩終了時間3
						spDto.setBreak_minutes(GrDate.diffMinSsp(
								huhtList[0].getHuhRestEndTime(), huhtList[0].getHuhRestStartTime()));	//休憩時間
						spDto.setBreak_minutes2(GrDate.diffMinSsp(
								huhtList[0].getHuhRestEndTime2(), huhtList[0].getHuhRestStartTime2()));	//休憩時間2
						spDto.setBreak_minutes3(GrDate.diffMinSsp(
								huhtList[0].getHuhRestEndTime3(), huhtList[0].getHuhRestStartTime3()));	//休憩時間3
						spDto.setMorning_overtime(arDto.isMorningOvertime());			//出勤前残業
						spDto.setEvening_overtime(arDto.isMorningOvertime());			//退勤後残業
					}

					//出勤前残業フラグが無し（false）の場合、出勤時刻がシフト表の出勤時刻より前だったら、シフト表の出勤時刻を設定する。
					if (spDto != null) {
						if (!spDto.isMorning_overtime() && huabdDto.getWorkStartTimeRound().compareTo(huabdDto.getWorkStartTimeShift()) < 0) {
							huabdDto.setWorkStartTimeRound(huabdDto.getWorkStartTimeShift());
						}
						//退勤後残業フラグが無し（false）の場合、退勤時刻がシフト表の退勤時刻より後だったら、シフト表の退勤時刻を設定する。
						if (!spDto.isEvening_overtime() && huabdDto.getWorkEndTimeRound().compareTo(huabdDto.getWorkEndTimeShift()) > 0) {
							huabdDto.setWorkEndTimeRound(huabdDto.getWorkEndTimeShift());
						}
						//シフトパターンの勤務時間（分）取得
						this.shiftWorkingHours = this.calculateShiftWorkingHours(spDto);
						//シフトパターンの休憩時間（分）取得
						totalRestTime = this.calculateTotalRestTime(spDto);
					}
				} else {
					//出勤時間（丸め）を設定
					huabdDto.setWorkStartTimeRound(null);
					//退勤時間（丸め）を設定
					huabdDto.setWorkEndTimeRound(null);
					//シフトパターンの勤務時間（分）を設定
					this.shiftWorkingHours = null;
				}
			} else {
				//出勤時間（シフト）を設定
				huabdDto.setWorkStartTimeShift(null);
				//退勤時間（シフト）を設定
				huabdDto.setWorkEndTimeShift(null);
				//出勤時間（丸め）を設定
				huabdDto.setWorkStartTimeRound(attendanceInnerDto.getWorkStartTime());
				//退勤時間（丸め）を設定
				huabdDto.setWorkEndTimeRound(attendanceInnerDto.getWorkEndTime());
				//シフトパターンの勤務時間（分）を設定
				this.shiftWorkingHours = null;
			}

			//実働時間を設定
			huabdDto.setWorkTime(this.calculateWorkTime(attendanceInnerDto, huabdDto, totalRestTime, arDto));
			//みなし無しの実労働を設定
			huabdDto.setActualLaborWithoutDeeming(this.calculateActualLaborWithoutDeeming(huabdDto,
					this.shiftWorkingHours, deemedOvertimeRemaining, deemedOvertimeFlag));
			//みなし込みの実労働を設定
			huabdDto.setDeemedActualLabor(huabdDto.getWorkTime());

			//残業時間を設定
			huabdDto.setOvertimeWork(this.calculateOvertimeWork(huabdDto, this.shiftWorkingHours,
					deemedOvertimeRemaining, attendanceInnerDto, deemedOvertimeFlag));
			//みなし込みの残業時間を設定
			huabdDto.setDeemedOvertimeHours(this.calculateDeemedOvertimeHours(huabdDto, this.shiftWorkingHours,
					deemedOvertimeRemaining, attendanceInnerDto, deemedOvertimeFlag));
			//みなし残業時間残りを設定
			deemedOvertimeRemaining = deemedOvertimeRemaining - huabdDto.getDeemedOvertimeHours();
			huabdDto.setRemainingDeemedOvertimeHours(deemedOvertimeRemaining);

			//販促ユーザ勤怠管理日別テーブル更新
			haUserDailyDto = this.haUserAttendanceByDayDao.selectById(huabdDto.getCompanyCd(),
					huabdDto.getHaUserId(), huabdDto.getTargetYearMonth(),
					huabdDto.getTargetDay());
			if (haUserDailyDto == null) {
				this.haUserAttendanceByDayDao.insert(huabdDto);
			} else {
				this.haUserAttendanceByDayDao.update(huabdDto);
			}

			//出勤日数
			this.attendanceDays++;

			//月間実働時間
			this.totalWorkTime += huabdDto.getWorkTime() == null ? 0 : huabdDto.getWorkTime();
			//月間みなし無し実労働
			this.totalDeemedActualWork += huabdDto.getDeemedActualLabor() == null ? 0 : huabdDto.getDeemedActualLabor();
			//月間みなし込み実労働
			this.totalActualWorkWithoutDeemed += huabdDto.getActualLaborWithoutDeeming() == null ? 0 : huabdDto.getActualLaborWithoutDeeming();

			//月間残業時間
			this.totatlOvertime += huabdDto.getOvertimeWork() == null ? 0 : huabdDto.getOvertimeWork();
			//月間みなし無し残業時間
			this.totalDeemedOvertime += huabdDto.getDeemedOvertimeHours() == null ? 0 : huabdDto.getDeemedOvertimeHours();
			//月間折衝・その他時間
			this.totalOtherTime += huabdDto.getOtherTime() == null ? 0 : huabdDto.getOtherTime();
		}
		//set total values of month to aggregate instance
		huaaDto = this.setMonthlyAttendanceReport(new HaUserAttendanceAggregateDto());
		//みなし残業時間数（時）
		huaaDto.setDeemedOvertimeHours(hudoDto.getDeemedOvertimeHours());
		//みなし残業時間数（分）
		huaaDto.setDeemedOvertimeMinutes(hudoDto.getDeemedOvertimeMinutes());

		//販促ユーザ勤怠管理集計テーブル更新
		haUserMonthlyDto = this.haUserAttendanceAggregateDao.selectById(this.companyCd, this.haUserId,
				this.monthlyTargetYearMonth);
		if (haUserMonthlyDto == null) {

			this.haUserAttendanceAggregateDao.insert(huaaDto);
		} else {
			this.haUserAttendanceAggregateDao.update(huaaDto);
		}
		this.resetTotalValues();
	}

	/**
	 * 残業時間を計算
	 * @param haUserAttendanceByDayDto
	 * @param shiftWorkingHours
	 * @param deemedOvertimeRemaining
	 * @param haUserAttendanceDto
	 * @param deemedOvertimeFlag
	 * @return
	 */
	private Integer calculateOvertimeWork(HaUserAttendanceByDayDto haUserAttendanceByDayDto,
			Integer shiftWorkingHours, Integer deemedOvertimeRemaining,
			HaUserAttendanceDto haUserAttendanceDto, boolean deemedOvertimeFlag) {

		if (haUserAttendanceDto.isOvertimeWorkEditFlg()) {
			return haUserAttendanceDto.getOvertimeWork();
		} else {
			//シフトパターンの勤務時間（分）がnullのときはシフトの勤務時間がわからないので0を返す。
			if (shiftWorkingHours == null) {
				return 0;
			}
			//実働時間が勤務時間に満たないときは0を返す。
			if (haUserAttendanceByDayDto.getWorkTime() < shiftWorkingHours) {
				return 0;
			}
			//残業時間
			Integer ow = haUserAttendanceByDayDto.getWorkTime() - shiftWorkingHours;
			if (deemedOvertimeFlag) {
				if (deemedOvertimeRemaining > 30) {
					ow = ow + 30;
				} else {
					ow = ow + deemedOvertimeRemaining;
				}
			}
			//みなし残業時間残りが0のときは全残業時間を返す。
			if (deemedOvertimeRemaining == 0) {
				return ow;
			}
			//みなし残業時間残りより残業時間が少ないときは0を返す。
			if (deemedOvertimeRemaining >= ow) {
				return 0;
			}
			//みなし残業時間残りより残業時間が少ないときはみなし残業時間残りを返す。
			if (deemedOvertimeRemaining < ow) {
				return ow - deemedOvertimeRemaining;
			}
			//正しい引数ならここはとおらないがnullを返す。
			return null;
		}
	}

	/**
	 * みなし込みの残業時間を計算
	 * @param haUserAttendanceByDayDto
	 * @param shiftWorkingHours
	 * @param deemedOvertimeRemaining
	 * @param haUserAttendanceDto
	 * @param deemedOvertimeFlag
	 * @return
	 */
	private Integer calculateDeemedOvertimeHours(HaUserAttendanceByDayDto haUserAttendanceByDayDto,
			Integer shiftWorkingHours, Integer deemedOvertimeRemaining,
			HaUserAttendanceDto haUserAttendanceDto, boolean deemedOvertimeFlag) {

		if (haUserAttendanceDto.isOvertimeWorkEditFlg()) {
			return 0;
		} else {
			//シフトパターンの勤務時間（分）がnullのときはシフトの勤務時間がわからないので0を返す。
			if (shiftWorkingHours == null) {
				return 0;
			}
			//実働時間が勤務時間に満たないときは0を返す。
			if (haUserAttendanceByDayDto.getWorkTime() < shiftWorkingHours) {
				return 0;
			}
			//残業時間
			Integer ow = haUserAttendanceByDayDto.getWorkTime() - shiftWorkingHours;
			if (deemedOvertimeFlag) {
				if (deemedOvertimeRemaining > 30) {
					ow = ow + 30;
				} else {
					ow = ow + deemedOvertimeRemaining;
				}
			}
			//全残業時間から残業時間を引いた値を返す。
			return ow - haUserAttendanceByDayDto.getOvertimeWork();
		}
	}

	/**
	 * Setting aggregate values
	 * @param dto
	 * @return
	 */
	private HaUserAttendanceAggregateDto setMonthlyAttendanceReport(HaUserAttendanceAggregateDto dto) {
		//会社コード
		dto.setCompanyCd(this.companyCd);
		//販促ユーザID
		dto.setHaUserId(this.haUserId);
		//対象年月
		dto.setTargetYearMonth(this.monthlyTargetYearMonth);
		//出勤日数
		dto.setAttendanceDays(this.attendanceDays);
		//月間実働時間(時)
		dto.setWorkTimeHours(this.getHoursAndMinutes(this.totalWorkTime, true));
		//月間実働時間(時)
		dto.setWorkTimeMinutes(this.getHoursAndMinutes(this.totalWorkTime, false));
		//月間みなし無しの実労働(時)
		dto.setMonthlyDeemedActualWorkHours(this.getHoursAndMinutes(this.totalDeemedActualWork, true));
		//月間みなし無しの実労働(分)
		dto.setMonthlyDeemedActualWorkMinutes(this.getHoursAndMinutes(this.totalDeemedActualWork, false));
		//月間みなし無しの実労働(分)
		dto.setActualWorkWithoutDeemedMonthlyHours(this.getHoursAndMinutes(this.totalActualWorkWithoutDeemed, true));
		//月間みなし無しの実労働(分)
		dto.setActualWorkWithoutDeemedMonthlyMinutes(this.getHoursAndMinutes(this.totalActualWorkWithoutDeemed, false));
		//月間残業時間(時)
		dto.setOverworkTimeHours(this.getHoursAndMinutes(this.totatlOvertime, true));
		//月間残業時間(分)
		dto.setOverworkTimeMinutes(this.getHoursAndMinutes(this.totatlOvertime, false));
		//月間みなし込みの残業時間(時)
		dto.setCustomDeemedOvertimeHours(this.getHoursAndMinutes(this.totalDeemedOvertime, true));
		//月間みなし込みの残業時間(分)
		dto.setCustomDeemedOvertimeMinutes(this.getHoursAndMinutes(this.totalDeemedOvertime, false));
		//月間折衝・その他時間(時)
		dto.setOtherTimeHours(this.getHoursAndMinutes(this.totalOtherTime, true));
		//月間折衝・その他時間(分)
		dto.setOtherTimeMinutes(this.getHoursAndMinutes(this.totalOtherTime, false));
		//登録ユーザ
		dto.setRegUser(this.haUserId);
		//登録日付
		dto.setRegDate(GrDate.getSysTimestamp());
		//更新ユーザ
		dto.setUpdUser(this.haUserId);
		//更新日付
		dto.setUpdDate(GrDate.getSysTimestamp());

		return dto;
	}

	/**
	 * Get hours/minutes based on flag
	 * @param timeInMinutes
	 * @param isHour
	 * @return
	 */
	private Integer getHoursAndMinutes(Integer timeInMinutes, boolean isHour) {

		if (timeInMinutes == null) {
			return 0;
		}

		if (isHour) {
			return timeInMinutes / 60;
		}

		return timeInMinutes % 60;
	}

	/**
	 * 実働時間取得
	 * @param huaDto
	 * @param huabdDto
	 * @param totalRestTime
	 * @param arDto
	 */
	private Integer calculateWorkTime(HaUserAttendanceDto huaDto,
			HaUserAttendanceByDayDto huabdDto, Integer totalRestTime, AttendanceRoundoffDto arDto) {

		if (huabdDto == null || huabdDto.getWorkStartTimeRound() == null || huabdDto.getWorkEndTimeRound() == null) {
			return 0;
		}

		Integer loginTime = this.getMinutes(huabdDto.getWorkStartTimeRound());
		Integer logoutTime = this.getMinutes(huabdDto.getWorkEndTimeRound());
		Integer workTime = logoutTime - loginTime;
		Integer restTime = 0;

		if ("0".equals(arDto.getBreakTimeSubtractedFromWorkingHours())) {			//実休憩時間
			restTime += GrDate.diffMinSsp(huabdDto.getRestTime1EndTime(), huabdDto.getRestTime1StartTime());
			restTime += GrDate.diffMinSsp(huabdDto.getRestTime2EndTime(), huabdDto.getRestTime2StartTime());
			restTime += GrDate.diffMinSsp(huabdDto.getRestTime3EndTime(), huabdDto.getRestTime3StartTime());
		} else if ("1".equals(arDto.getBreakTimeSubtractedFromWorkingHours())) {	//シフト休憩時間
			restTime = totalRestTime;
		}

		//実働時間が6時間を超えた時に休憩時間を引く
		if (workTime > arDto.getWorkingMinutesRequiredToSubtractBreakTime()) {
			workTime = workTime - restTime;
		}

		return workTime;
	}

	/**
	 * シフトパターンの勤務時間（分）取得
	 * @param shiftPatternDto
	 */
	private Integer calculateShiftWorkingHours(ShiftPatternDto shiftPatternDto) {
		Integer loginTime = this.getMinutes(shiftPatternDto.getWork_start_time());
		Integer logoutTime = this.getMinutes(shiftPatternDto.getWork_end_time());
		Integer totalRestTime = this.calculateTotalRestTime(shiftPatternDto);
		Integer shiftWorkTime = logoutTime - loginTime;

		//勤務時間が6時間を超えた時に休憩時間を引く
		if (shiftWorkTime > 360) {
			shiftWorkTime = shiftWorkTime - totalRestTime;
		}

		return shiftWorkTime;
	}

	/**
	 * シフトパターンの休憩時間（分）取得
	 * @param shiftPatternDto
	 */
	private Integer calculateTotalRestTime(ShiftPatternDto shiftPatternDto) {
		Integer restTime1 = shiftPatternDto.getBreak_minutes() == null ? 0 : shiftPatternDto.getBreak_minutes();
		Integer restTime2 = shiftPatternDto.getBreak_minutes2() == null ? 0 : shiftPatternDto.getBreak_minutes2();
		Integer restTime3 = shiftPatternDto.getBreak_minutes3() == null ? 0 : shiftPatternDto.getBreak_minutes3();

		return restTime1 + restTime2 + restTime3;
	}

	/**
	 * CalculateActualLaborWithoutDeeming
	 * @param haUserAttendanceByDayDto
	 * @param shiftWorkingHours
	 * @param deemedOvertimeRemaining
	 * @param deemedOvertimeFlag
	 */
	private Integer calculateActualLaborWithoutDeeming(HaUserAttendanceByDayDto haUserAttendanceByDayDto,
			Integer shiftWorkingHours, Integer deemedOvertimeRemaining, boolean deemedOvertimeFlag) {

		if (deemedOvertimeFlag) {
			//シフトパターンの勤務時間（分）がわからないので0を返す。
			if (shiftWorkingHours == null) {
				return 0;
			}
			//勤務時間働いたか判定
			if (haUserAttendanceByDayDto.getWorkTime() >= shiftWorkingHours) {
				if (deemedOvertimeRemaining >= 30) {
					//みなし残業時間（30分）を引く
					return haUserAttendanceByDayDto.getWorkTime() - 30;
				} else {
					//みなし残業時間数を引く
					return haUserAttendanceByDayDto.getWorkTime() - deemedOvertimeRemaining;
				}
			} else {
				return haUserAttendanceByDayDto.getWorkTime();
			}
		} else {
			return haUserAttendanceByDayDto.getWorkTime();
		}
	}

	/**
	 * Get minutes by timestamp
	 * @param time
	 * @return
	 */
	private Integer getMinutes(Timestamp time) {

		return (int) GrDate.timestampToMinute(time);

	}

	/**
	 * Reset total values of aggregate
	 */
	private void resetTotalValues() {

		this.attendanceDays = 0;

		this.totalDeemedOvertime = 0;

		this.totalWorkTime = 0;

		this.totalDeemedActualWork = 0;

		this.totalActualWorkWithoutDeemed = 0;

		this.totatlOvertime = 0;

		this.totalOtherTime = 0;
	}
}
