package jp.co.groony.hm.logic;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.dao.AttendanceRoundoffDao;
import jp.co.groony.hm.dao.HaUserAttendanceAggregateDao;
import jp.co.groony.hm.dao.HaUserAttendanceByDayDao;
import jp.co.groony.hm.dao.HaUserAttendanceDao;
import jp.co.groony.hm.dao.HaUserDeemedOvertimeDao;
import jp.co.groony.hm.dao.HaUserHolidayTimeDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.HaUserAttendanceAggregateDto;
import jp.co.groony.hm.dto.HaUserAttendanceByDayDto;
import jp.co.groony.hm.dto.HaUserAttendanceDto;
import jp.co.groony.hm.dto.HaUserDeemedOvertimeDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;

public class HaUserAttendanceAgrregateLogic {

	/**
	 * haUserAttendanceAggregateDao
	 */
	public HaUserAttendanceAggregateDao haUserAttendanceAggregateDao;

	/**
	 * haUserAttendanceByDayDao
	 */
	public HaUserAttendanceByDayDao haUserAttendanceByDayDao;

	/**
	 * haUserDeemedOvertimeDao
	 */
	public HaUserDeemedOvertimeDao haUserDeemedOvertimeDao;

	/**
	 * haUserAttendanceDao
	 */
	public HaUserAttendanceDao haUserAttendanceDao;

	/**
	 * 店員休日時間DAO
	 */
	public HaUserHolidayTimeDao haUserHolidayTimeDao;

	/**
	 * AttendanceRoundoffDao
	 */
	public AttendanceRoundoffDao attendanceRoundoffDao;

	/**
	 * 販促ユーザDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 店舗グループテキスト共通ロジック
	 */
	public HmTenpoGroupLogic hmTenpoGroupLogic;

	/**
	 * companyCd
	 */
	public Integer companyCd;

	/**
	 * haUserId
	 */
	public String haUserId;

	/**
	 * fromDate
	 */
	public Timestamp fromDate;

	/**
	 *
	 */
	public Timestamp toDate;

	/**
	 * toDate
	 */
	public String targetYearMonth;

	/**
	 * shiftWorkingHours
	 */
	public Integer shiftWorkingHours;

	/**
	 * attendanceDays
	 */
	private Integer attendanceDays = 0;

	/**
	 * totalDeemedOvertime
	 */
	private Integer totalDeemedOvertime = 0;

	/**
	 * totalWorkTime
	 */
	private Integer totalWorkTime = 0;

	/**
	 * totalDeemedActualWork
	 */
	private Integer totalDeemedActualWork = 0;

	/**
	 * totalActualWorkWithoutDeemed
	 */
	private Integer totalActualWorkWithoutDeemed = 0;

	/**
	 * totatlOvertime
	 */
	private Integer totatlOvertime = 0;

	/**
	 * totalAttendanceOvertime
	 */
	private Integer totalAttendanceOvertime = 0;

	/**
	 * totalOtherTime
	 */
	private Integer totalOtherTime = 0;

	/**
	 * monthlyTargetYearMonth
	 */
	private String monthlyTargetYearMonth;


	/**
	 * Process attendance calculations for deemed hours
	 * @throws ParseException
	 */
	public void processAttendance(String companyCd, String haUserId, String fromDate, String toDate) throws ParseException {

		this.companyCd = Integer.parseInt(companyCd);
		this.haUserId = haUserId;
		this.fromDate = GrDate.strToTimestamp(fromDate, "yyyy-MM-dd");
		this.toDate = GrDate.strToTimestamp(toDate, "yyyy-MM-dd");

		HaUserDeemedOvertimeDto haUserDeemedOvertimeDto = this.haUserDeemedOvertimeDao
				.selectLatestDeemedSettings(this.companyCd, this.haUserId);

		if (haUserDeemedOvertimeDto != null) {

			this.targetYearMonth = GrDate.timestampToStr(this.fromDate, "yyyyMM");
			this.monthlyTargetYearMonth = this.targetYearMonth;

			HansokuUserDto hansokuUserDto = this.hansokuUserDao.selectById(this.companyCd, haUserId);
			Integer officeCd = hmTenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(hansokuUserDto.getTenpoGroupNo());
			Integer roundoffValue = this.attendanceRoundoffDao.selectById(this.companyCd, officeCd);

			List<HaUserAttendanceDto> hauserAttendanceList = this.haUserAttendanceDao
					.selectHaUserAttendanceDays(this.companyCd, this.haUserId, this.fromDate, this.toDate);

			HaUserAttendanceByDayDto haUserDailyDto = null;
			HaUserAttendanceAggregateDto haUserMonthlyDto = null;

			List<HaUserAttendanceDto> hauserAttendanceInnerList = new ArrayList<HaUserAttendanceDto>(31);

			for (HaUserAttendanceDto haUserAttendanceDto : hauserAttendanceList) {

				if (haUserAttendanceDto.getWorkDay()
						.compareTo(this.getLastDateOfMonth(haUserAttendanceDto.getWorkDay())) < 0) {

					hauserAttendanceInnerList.add(haUserAttendanceDto);

				} else if (haUserAttendanceDto.getWorkDay()
						.compareTo(this.getLastDateOfMonth(haUserAttendanceDto.getWorkDay())) == 0) {

					hauserAttendanceInnerList.add(haUserAttendanceDto);
					haUserAttendanceDto.setHaUserAttendanceList(hauserAttendanceInnerList);

					hauserAttendanceInnerList = new ArrayList<HaUserAttendanceDto>();

				} else {
					hauserAttendanceInnerList.add(haUserAttendanceDto);
				}
			}

			HaUserAttendanceByDayDto haUserAttendanceByDayDto;
			HaUserAttendanceAggregateDto haUserAttendanceAggregateDto;

			int cnt = 0;

			Integer shiftDeemedOvertimeHours = 0;
			Integer shiftDeemedOvertimeMinutes = 0;
			Integer deemedActualLabor = 0;
			Integer overtimeHoursWithoutDeemed = 0;
			Integer deemedOvertimeRemaining = 0;

			//Processing segregated dto(s)

			HaUserHolidayTimeDto[] huhtList= null;

			//attendance by day for complete month
			for (HaUserAttendanceDto attendanceInnerDto : hauserAttendanceList) {

				haUserAttendanceByDayDto = new HaUserAttendanceByDayDto();
				haUserAttendanceByDayDto.clone(attendanceInnerDto);

				haUserAttendanceByDayDto.setTargetYearMonth(this.targetYearMonth);
				haUserAttendanceByDayDto.setTargetDay(this.getDayByTimestamp(attendanceInnerDto.getWorkDay()));

				huhtList = haUserHolidayTimeDao.selectHaUserWorkdayList(this.companyCd, officeCd, this.haUserId,
						GrDate.timestampToDate(attendanceInnerDto.getWorkDay()),
						GrDate.timestampToDate(attendanceInnerDto.getWorkDay()));

				if (huhtList.length > 0) {
					haUserAttendanceByDayDto.setWorkStartTimeShift(GrDate.combineDateTime(huhtList[0].getHuhDay(), huhtList[0].getHuhWorkStartTime(), "MILLISECOND"));
					haUserAttendanceByDayDto.setWorkEndTimeShift(GrDate.combineDateTime(huhtList[0].getHuhDay(), huhtList[0].getHuhWorkEndTime(), "MILLISECOND"));
				} else {
					haUserAttendanceByDayDto.setWorkStartTimeShift(null);
					haUserAttendanceByDayDto.setWorkEndTimeShift(null);
				}
				if (haUserAttendanceByDayDto.getWorkStartTimeStamping() != null && haUserAttendanceByDayDto.getWorkEndTimeStamping() != null && roundoffValue != null) {
					haUserAttendanceByDayDto.setWorkStartTimeRound(GrDate.MinutecCeil(haUserAttendanceByDayDto.getWorkStartTimeStamping(), roundoffValue));
					haUserAttendanceByDayDto.setWorkEndTimeRound(GrDate.MinutecFloor(haUserAttendanceByDayDto.getWorkEndTimeStamping(), roundoffValue));
				} else {
					haUserAttendanceByDayDto.setWorkStartTimeRound(null);
					haUserAttendanceByDayDto.setWorkEndTimeRound(null);
				}

				this.calculateWorkingTime(attendanceInnerDto, haUserAttendanceByDayDto);
				this.calculateActualLaborWithoutDeeming(attendanceInnerDto, haUserAttendanceByDayDto);
				haUserAttendanceByDayDto.setDeemedActualLabor(haUserAttendanceByDayDto.getWorkTime());

				//setting shift and deemed variables
				shiftDeemedOvertimeHours = haUserDeemedOvertimeDto.getDeemedOvertimeHours();
				shiftDeemedOvertimeMinutes = haUserDeemedOvertimeDto.getDeemedOvertimeMinutes();
				deemedActualLabor = haUserAttendanceByDayDto.getDeemedActualLabor();
				overtimeHoursWithoutDeemed = haUserAttendanceByDayDto.getOvertimeHoursWithoutDeemed();

				if (attendanceInnerDto.getRoundOffWorkStartTime() == null) {
					attendanceInnerDto.setRoundOffWorkStartTime(attendanceInnerDto.getWorkStartTime());
				}

				if (attendanceInnerDto.getRoundOffWorkEndTime() == null) {
					attendanceInnerDto.setRoundOffWorkEndTime(attendanceInnerDto.getWorkEndTime());
				}

				if (cnt == 0) {

					haUserAttendanceByDayDto.setOvertimeWork(this.getOvertime(shiftDeemedOvertimeHours,
							shiftDeemedOvertimeMinutes, deemedActualLabor, null));

					haUserAttendanceByDayDto
							.setOvertimeHoursWithoutDeemed(this.getDeemedOvertimeHours(shiftDeemedOvertimeHours,
									shiftDeemedOvertimeMinutes, deemedActualLabor, null));

					haUserAttendanceByDayDto.setRemainingDeemedOvertimeHours(
							this.getDeemedOvertimeRemainingForFirstDayOfMonth(shiftDeemedOvertimeHours,
									shiftDeemedOvertimeMinutes, overtimeHoursWithoutDeemed));
					deemedOvertimeRemaining = haUserAttendanceByDayDto.getRemainingDeemedOvertimeHours();

					cnt++;

				} else {

					haUserAttendanceByDayDto.setOvertimeWork(this.getOvertime(shiftDeemedOvertimeHours,
							shiftDeemedOvertimeMinutes, deemedActualLabor, deemedOvertimeRemaining));

					haUserAttendanceByDayDto
							.setOvertimeHoursWithoutDeemed(this.getDeemedOvertimeHours(shiftDeemedOvertimeHours,
									shiftDeemedOvertimeMinutes, deemedActualLabor, deemedOvertimeRemaining));

					haUserAttendanceByDayDto.setRemainingDeemedOvertimeHours(
							this.getDeemedOvertimeRemaining(deemedOvertimeRemaining, overtimeHoursWithoutDeemed));

					deemedOvertimeRemaining = haUserAttendanceByDayDto.getRemainingDeemedOvertimeHours();
				}

				//Adding values to get total values
				haUserDailyDto = this.haUserAttendanceByDayDao.selectById(haUserAttendanceByDayDto.getCompanyCd(),
						haUserAttendanceByDayDto.getHaUserId(), haUserAttendanceByDayDto.getTargetYearMonth(),
						haUserAttendanceByDayDto.getTargetDay());

				if (haUserDailyDto == null) {
					this.haUserAttendanceByDayDao.insert(haUserAttendanceByDayDto);
				} else {
					this.haUserAttendanceByDayDao.update(haUserAttendanceByDayDto);
				}

				this.attendanceDays++;
				this.totalDeemedOvertime += haUserAttendanceByDayDto.getOvertimeHoursWithoutDeemed() == null ? 0
						: haUserAttendanceByDayDto.getOvertimeHoursWithoutDeemed();

				this.totalWorkTime += haUserAttendanceByDayDto.getWorkTime() == null ? 0
						: haUserAttendanceByDayDto.getWorkTime();
				this.totalDeemedActualWork += haUserAttendanceByDayDto.getDeemedActualLabor() == null ? 0
						: haUserAttendanceByDayDto.getDeemedActualLabor();

				this.totalActualWorkWithoutDeemed += haUserAttendanceByDayDto.getActualLaborWithoutDeeming() == null ? 0
						: haUserAttendanceByDayDto.getActualLaborWithoutDeeming();

				this.totatlOvertime += haUserAttendanceByDayDto.getOvertimeWork() == null ? 0
						: haUserAttendanceByDayDto.getOvertimeWork();
				this.totalAttendanceOvertime += attendanceInnerDto.getOvertimeWork() == null ? 0
						: attendanceInnerDto.getOvertimeWork();
				this.totalOtherTime += haUserAttendanceByDayDto.getOtherTime() == null ? 0
						: haUserAttendanceByDayDto.getOtherTime();

			}
			//set total values of month to aggregate instance
			haUserAttendanceAggregateDto = this.setMonthlyAttendanceReport(new HaUserAttendanceAggregateDto());
			haUserAttendanceAggregateDto.setDeemedOvertimeHours(haUserDeemedOvertimeDto.getDeemedOvertimeHours());
			haUserAttendanceAggregateDto.setDeemedOvertimeMinutes(haUserDeemedOvertimeDto.getDeemedOvertimeMinutes());

			haUserMonthlyDto = this.haUserAttendanceAggregateDao.selectById(this.companyCd, this.haUserId,
					this.monthlyTargetYearMonth);

			if (haUserMonthlyDto == null) {
				this.haUserAttendanceAggregateDao.insert(haUserAttendanceAggregateDto);
			} else {
				this.haUserAttendanceAggregateDao.update(haUserAttendanceAggregateDto);
			}
			this.resetTotalValues();
			cnt = 0;
		} else {
			//販促ユーザみなし残業テーブルに対象レコードがない場合、処理しない。
			//ログ出力する？
		}

	}

	/**
	 * Setting aggregate values
	 * @param dto
	 * @return
	 */
	private HaUserAttendanceAggregateDto setMonthlyAttendanceReport(HaUserAttendanceAggregateDto dto) {
		dto.setAttendanceDays(this.attendanceDays);
		dto.setCustomDeemedOvertimeHours(this.getHoursAndMinutes(this.totalDeemedOvertime, true));
		dto.setCustomDeemedOvertimeMinutes(this.getHoursAndMinutes(this.totalDeemedOvertime, false));
		dto.setWorkTimeHours(this.getHoursAndMinutes(this.totalWorkTime, true));
		dto.setWorkTimeMinutes(this.getHoursAndMinutes(this.totalWorkTime, false));
		dto.setMonthlyDeemedActualWorkHours(this.getHoursAndMinutes(this.totalDeemedActualWork, true));
		dto.setMonthlyDeemedActualWorkMinutes(this.getHoursAndMinutes(this.totalDeemedActualWork, false));
		dto.setActualWorkWithoutDeemedMonthlyHours(this.getHoursAndMinutes(this.totalActualWorkWithoutDeemed, true));
		dto.setActualWorkWithoutDeemedMonthlyMinutes(this.getHoursAndMinutes(this.totalActualWorkWithoutDeemed, false));
		dto.setOverworkTimeHours(this.getHoursAndMinutes(this.totatlOvertime, true));
		dto.setOverworkTimeMinutes(this.getHoursAndMinutes(this.totatlOvertime, false));
		dto.setNoOvertimeWithoutMonthHours(this.getHoursAndMinutes(this.totalAttendanceOvertime, true));
		dto.setNoOvertimeWithoutMonthMinutes(this.getHoursAndMinutes(totalAttendanceOvertime, false));
		dto.setOtherTimeHours(this.getHoursAndMinutes(this.totalOtherTime, true));
		dto.setOtherTimeMinutes(this.getHoursAndMinutes(this.totalOtherTime, false));
		dto.setCompanyCd(this.companyCd);
		dto.setHaUserId(this.haUserId);
		dto.setTargetYearMonth(this.monthlyTargetYearMonth);
		dto.setRegUser(this.haUserId);
		dto.setRegDate(GrDate.getSysTimestamp());
		dto.setUpdDate(GrDate.getSysTimestamp());
		dto.setUpdUser(this.haUserId);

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
	 * Calculate work time by rounded login and logout times
	 * @param haUserAttendanceDto
	 * @param haUserAttendanceByDayDto
	 */
	private void calculateWorkingTime(HaUserAttendanceDto haUserAttendanceDto,
			HaUserAttendanceByDayDto haUserAttendanceByDayDto) {
		Integer loginTime = this.getMinutes(haUserAttendanceByDayDto.getWorkStartTimeRound());
		Integer logoutTime = this.getMinutes(haUserAttendanceByDayDto.getWorkEndTimeRound());
		Integer restTime1 = haUserAttendanceDto.getRestTime() == null ? 0 : haUserAttendanceDto.getRestTime();
		Integer restTime2 = haUserAttendanceDto.getRestTime2() == null ? 0 : haUserAttendanceDto.getRestTime2();
		Integer restTime3 = haUserAttendanceDto.getRestTime3() == null ? 0 : haUserAttendanceDto.getRestTime3();
		Integer totalRestTime = restTime1 + restTime2 + restTime3;

		haUserAttendanceByDayDto.setWorkTime(logoutTime - (loginTime + totalRestTime));
	}

	/**
	 * CalculateActualLaborWithoutDeeming
	 * @param haUserAttendanceDto
	 * @param haUserAttendanceByDayDto
	 */
	private void calculateActualLaborWithoutDeeming(HaUserAttendanceDto haUserAttendanceDto,
			HaUserAttendanceByDayDto haUserAttendanceByDayDto) {

		if (haUserAttendanceDto.getShiftWorkStartTime() == null || haUserAttendanceDto.getShiftWorkEndTime() == null) {

			haUserAttendanceByDayDto.setActualLaborWithoutDeeming(0);
		} else {

			this.shiftWorkingHours = this.getMinutes(haUserAttendanceDto.getShiftWorkEndTime()) -
					this.getMinutes(haUserAttendanceDto.getShiftWorkStartTime());

			if (haUserAttendanceByDayDto.getWorkTime() >= this.shiftWorkingHours) {
				haUserAttendanceByDayDto
						.setActualLaborWithoutDeeming(haUserAttendanceByDayDto.getWorkTime() - this.shiftWorkingHours);
			} else {
				haUserAttendanceByDayDto.setActualLaborWithoutDeeming(haUserAttendanceByDayDto.getWorkTime());
			}
		}

	}

	/**
	 * Get overtime worked
	 * @param deemedOvertimeHours
	 * @param deemedOvertimeMinutes
	 * @param deemedActualLabor
	 * @param deemedOvertimeRemaining
	 * @return
	 */
	private int getOvertime(Integer deemedOvertimeHours, Integer deemedOvertimeMinutes,
			Integer deemedActualLabor, Integer deemedOvertimeRemaining) {

		if (deemedOvertimeHours == null || deemedOvertimeMinutes == null || this.shiftWorkingHours == null) {
			return 0;
		}
		int deemedOvertime = deemedOvertimeHours * 60 + deemedOvertimeMinutes;

		if (deemedOvertimeRemaining == null) {
			if (deemedOvertime == 0) {
				return deemedActualLabor - this.shiftWorkingHours;
			} else {
				return 0;
			}
		} else {

			if (deemedOvertimeRemaining > 0) {
				if (deemedActualLabor > this.shiftWorkingHours - 30) {

					if ((deemedActualLabor - this.shiftWorkingHours - 30) > deemedOvertimeRemaining) {

						return deemedActualLabor - (this.shiftWorkingHours - 30) - deemedOvertimeRemaining;
					} else {
						return 0;
					}
				} else if (deemedActualLabor > this.shiftWorkingHours) {
					return deemedActualLabor - this.shiftWorkingHours;
				} else {
					return 0;
				}
			} else {
				return 0;
			}
		}

	}

	/**
	 * Calculate DeemedOvertimeHours
	 * @param deemedOvertimeHours
	 * @param deemedOvertimeMinutes
	 * @param deemedActualLabor
	 * @param deemedOvertimeRemaining
	 * @return
	 */
	public int getDeemedOvertimeHours(Integer deemedOvertimeHours, Integer deemedOvertimeMinutes,
			Integer deemedActualLabor, Integer deemedOvertimeRemaining) {

		if (deemedOvertimeHours == null || deemedOvertimeMinutes == null) {
			return 0;
		}
		int deemedOvertime = deemedOvertimeHours * 60 + deemedOvertimeMinutes;

		if (deemedOvertimeRemaining == null) {
			if (deemedOvertime == 0 && deemedActualLabor > (this.shiftWorkingHours - 30)) {
				return deemedActualLabor - (this.shiftWorkingHours - 30);
			}
			return 0;
		} else {

			if (deemedOvertimeRemaining > 0) {
				if (deemedActualLabor > this.shiftWorkingHours - 30) {
					if (deemedActualLabor - (this.shiftWorkingHours - 30) > deemedOvertimeRemaining) {
						return deemedOvertimeRemaining;
					} else {
						return deemedActualLabor - (this.shiftWorkingHours - 30);
					}
				} else {
					return 0;
				}
			} else {
				return 0;
			}
		}

	}

	/**
	 * Calculate DeemedOvertime Remaining For First Day Of Month
	 * @param deemedOvertimeHours
	 * @param deemedOvertimeMinutes
	 * @param deemedOvertime
	 * @return
	 */
	public int getDeemedOvertimeRemainingForFirstDayOfMonth(Integer deemedOvertimeHours, Integer deemedOvertimeMinutes,
			Integer deemedOvertime) {

		if (deemedOvertimeHours == null || deemedOvertimeMinutes == null || deemedOvertime == null) {
			return 0;
		}

		int shiftDeemedOvertime = deemedOvertimeHours * 60 + deemedOvertimeMinutes;

		if (shiftDeemedOvertime - deemedOvertime > 0) {
			return shiftDeemedOvertime - deemedOvertime;
		}
		return 0;

	}

	/**
	 * Calculate DeemedOvertimeRemaining
	 * @param deemedOvertimeHours
	 * @param deemedOvertimeRemaining
	 * @return
	 */
	public int getDeemedOvertimeRemaining(Integer deemedOvertimeHours, Integer deemedOvertimeRemaining) {

		if (deemedOvertimeHours == null || deemedOvertimeRemaining == null) {
			return 0;
		}
		if (deemedOvertimeRemaining - deemedOvertimeHours > 0) {
			return deemedOvertimeRemaining - deemedOvertimeHours;
		} else {
			return 0;
		}
	}

	/**
	 * getLastDateOfMonth
	 * @param ts
	 * @return
	 */
	private Timestamp getLastDateOfMonth(Timestamp ts) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(ts);
		cal.add(Calendar.MONTH, 1);
		cal.set(Calendar.DAY_OF_MONTH, 1);
		cal.add(Calendar.DATE, -1);

		return GrDate.calendarToTimestamp(cal);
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
	 * Get day from timestamp
	 * @param ts
	 * @return
	 */
	private String getDayByTimestamp(Timestamp ts) {
		if (ts == null) {
			return null;
		}
		Calendar cal = Calendar.getInstance();
		cal.setTime(ts);
		return "" + cal.get(Calendar.DATE);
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

		this.totalAttendanceOvertime = 0;

		this.totalOtherTime = 0;
	}
}
