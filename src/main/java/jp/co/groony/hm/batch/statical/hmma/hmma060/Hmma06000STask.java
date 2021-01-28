package jp.co.groony.hm.batch.statical.hmma.hmma060;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.HaUserAttendanceAggregateDao;
import jp.co.groony.hm.dao.HaUserAttendanceByDayDao;
import jp.co.groony.hm.dao.HaUserAttendanceDao;
import jp.co.groony.hm.dao.HaUserDeemedOvertimeDao;
import jp.co.groony.hm.dto.HaUserAttendanceAggregateDto;
import jp.co.groony.hm.dto.HaUserAttendanceByDayDto;
import jp.co.groony.hm.dto.HaUserAttendanceDto;
import jp.co.groony.hm.dto.HaUserDeemedOvertimeDto;
import jp.co.groony.util.GrDate;

public class Hmma06000STask extends HmSTask {

	/**
	 *
	 */
	private static Logger clog = Logger.getLogger(Hmma06000STask.class);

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
	 * バッチ処理の実行
	 * @throws Exception
	 */
	public void executeTask(String companyCd,String haUserId,String fromDate,String toDate) {

		clog.info("[executeTask] Start ");

		try {
			clog.info("companyCd= "+companyCd+"\n userID = "+haUserId+" \n fromDate = "+fromDate
					+"\n toDate= "+toDate);
			this.companyCd = Integer.parseInt(companyCd);
			this.haUserId = haUserId;
			this.fromDate = GrDate.strToTimestamp(fromDate, "yyyy-MM-dd");
			this.toDate = GrDate.strToTimestamp(toDate, "yyyy-MM-dd") ;

			clog.info("companyCd= "+this.companyCd+"\n userID = "+this.haUserId+" \n fromDate = "+this.fromDate
					+"\n toDate= "+this.toDate);
			this.processAttendance();

		}catch (Exception e) {
			this.exceptionPrint(e);
		}

		clog.info("[executeTask] End ");
	}

	/**
	 * Process attendance calculations for deemed hours
	 */
	private void processAttendance() {

		clog.info("[processAttendance] Start ");

		clog.debug("[processAttendance] getting user deemed overtime settings ");
		HaUserDeemedOvertimeDto haUserDeemedOvertimeDto = haUserDeemedOvertimeDao.selectLatestDeemedSettings(this.companyCd, this.haUserId);

		if(haUserDeemedOvertimeDto != null ) {

			clog.debug("[processAttendance] latest deemed overtime settings fetched for user = "+this.haUserId);
			this.targetYearMonth = haUserDeemedOvertimeDto.getYearOfApplication() + "" + haUserDeemedOvertimeDto.getMonthOfApplication();

			List<HaUserAttendanceDto> hauserAttendanceList = haUserAttendanceDao.selectHaUserAttendanceDays(this.companyCd, this.haUserId, this.fromDate, this.toDate);

			List<HaUserAttendanceDto> hauserAttendanceOuterList =  new ArrayList<HaUserAttendanceDto>(12);
			List<HaUserAttendanceDto> hauserAttendanceInnerList =  new ArrayList<HaUserAttendanceDto>(31);

			clog.debug("[processAttendance] segregating dto(s) for each month");
			for(HaUserAttendanceDto haUserAttendanceDto : hauserAttendanceList) {

				if( haUserAttendanceDto.getWorkDay().compareTo(this.getLastDateOfMonth(haUserAttendanceDto.getWorkDay())) < 0) {

					hauserAttendanceInnerList.add(haUserAttendanceDto);

				}else if(haUserAttendanceDto.getWorkDay().compareTo(this.getLastDateOfMonth(haUserAttendanceDto.getWorkDay())) == 0) {

					hauserAttendanceInnerList.add(haUserAttendanceDto);
					haUserAttendanceDto.setHaUserAttendanceList(hauserAttendanceInnerList);
					hauserAttendanceOuterList.add(haUserAttendanceDto);
					hauserAttendanceInnerList =  new ArrayList<HaUserAttendanceDto>();

				}else {
					hauserAttendanceInnerList.add(haUserAttendanceDto);
				}
			}

			clog.debug("[processAttendance] processing seggregated dto(s)");

			HaUserAttendanceByDayDto haUserAttendanceByDayDto;
			HaUserAttendanceAggregateDto haUserAttendanceAggregateDto;

			int cnt = 0;

			Integer shiftDeemedOvertimeHours = 0;
			Integer shiftDeemedOvertimeMinutes = 0;
			Integer deemedActualLabor = 0;
			Integer overtimeHoursWithoutDeemed = 0;
			Integer deemedOvertimeRemaining = 0;

			//Processing segregated dto(s)
			for(HaUserAttendanceDto attendanceOuterList : hauserAttendanceOuterList) {
				//attendance by day for complete month
				for(HaUserAttendanceDto attendanceInnerDto : attendanceOuterList.getHaUserAttendanceList()) {

					haUserAttendanceByDayDto = new HaUserAttendanceByDayDto();
					haUserAttendanceByDayDto.clone(attendanceInnerDto);

					this.haUserAttendanceByDayDao.delete(haUserAttendanceByDayDto);

					haUserAttendanceByDayDto.setTargetYearMonth(this.targetYearMonth);
					haUserAttendanceByDayDto.setTargetDay(this.getDayByTimestamp(attendanceInnerDto.getWorkDay()));

					this.calculateWorkingTime(attendanceInnerDto, haUserAttendanceByDayDto);
					this.calculateActualLaborWithoutDeeming(attendanceInnerDto, haUserAttendanceByDayDto);
					haUserAttendanceByDayDto.setDeemedActualLabor(haUserAttendanceByDayDto.getWorkTime());

					//setting shift and deemed variables
					shiftDeemedOvertimeHours = haUserDeemedOvertimeDto.getDeemedOvertimeHours();
					shiftDeemedOvertimeMinutes = haUserDeemedOvertimeDto.getDeemedOvertimeMinutes();
					deemedActualLabor = haUserAttendanceByDayDto.getDeemedActualLabor();
					overtimeHoursWithoutDeemed = haUserAttendanceByDayDto.getOvertimeHoursWithoutDeemed();




					if(cnt == 0) {

						haUserAttendanceByDayDto.setOvertimeWork(this.getOvertime(shiftDeemedOvertimeHours,
								shiftDeemedOvertimeMinutes,deemedActualLabor,null));

						haUserAttendanceByDayDto.setOvertimeHoursWithoutDeemed( this.getDeemedOvertimeHours(shiftDeemedOvertimeHours,
								shiftDeemedOvertimeMinutes,deemedActualLabor,null));

						haUserAttendanceByDayDto.setRemainingDeemedOvertimeHours(
								this.getDeemedOvertimeRemainingForFirstDayOfMonth(shiftDeemedOvertimeHours,
								shiftDeemedOvertimeMinutes, overtimeHoursWithoutDeemed));
						deemedOvertimeRemaining = haUserAttendanceByDayDto.getRemainingDeemedOvertimeHours();

						cnt++;

					}else {

						haUserAttendanceByDayDto.setOvertimeWork(this.getOvertime(shiftDeemedOvertimeHours,
								shiftDeemedOvertimeMinutes,deemedActualLabor,deemedOvertimeRemaining));

						haUserAttendanceByDayDto.setOvertimeHoursWithoutDeemed( this.getDeemedOvertimeHours(shiftDeemedOvertimeHours,
								shiftDeemedOvertimeMinutes,deemedActualLabor,deemedOvertimeRemaining));

						haUserAttendanceByDayDto.setRemainingDeemedOvertimeHours(
								this.getDeemedOvertimeRemaining(deemedOvertimeRemaining, overtimeHoursWithoutDeemed));

						deemedOvertimeRemaining = haUserAttendanceByDayDto.getRemainingDeemedOvertimeHours();
					}
					//Adding values to get total values
					this.haUserAttendanceByDayDao.insert(haUserAttendanceByDayDto);
					this.attendanceDays++;
					this.totalDeemedOvertime += haUserAttendanceByDayDto.getOvertimeHoursWithoutDeemed();
					this.totalWorkTime += haUserAttendanceByDayDto.getWorkTime();
					this.totalDeemedActualWork += haUserAttendanceByDayDto.getDeemedActualLabor();
					this.totalActualWorkWithoutDeemed += haUserAttendanceByDayDto.getActualLaborWithoutDeeming();
					this.totatlOvertime += haUserAttendanceByDayDto.getOvertimeWork();
					this.totalAttendanceOvertime += attendanceInnerDto.getOvertimeWork();
					this.totalOtherTime += haUserAttendanceByDayDto.getOtherTime();
					this.monthlyTargetYearMonth = haUserAttendanceByDayDto.getTargetYearMonth();

				}
				//set total values of month to aggregate instance
				haUserAttendanceAggregateDto = this.setMonthlyAttendanceReport(new HaUserAttendanceAggregateDto());
				this.haUserAttendanceAggregateDao.delete(haUserAttendanceAggregateDto);
				this.haUserAttendanceAggregateDao.insert(haUserAttendanceAggregateDto);
				this.resetTotalValues();
				cnt = 0;
			}

		} else {

			clog.info("[processAttendance] No deemed overtime settings set for user = "+this.haUserId);
		}

	}

	/**
	 * Setting aggregate values
	 * @param dto
	 * @return
	 */
	private HaUserAttendanceAggregateDto setMonthlyAttendanceReport(HaUserAttendanceAggregateDto dto) {
		dto.setAttendanceDays(this.attendanceDays);
		dto.setCustomDeemedOvertimeHours(this.getHoursAndMinutes(this.totalDeemedOvertime,true));
		dto.setCustomDeemedOvertimeMinutes(this.getHoursAndMinutes(this.totalDeemedOvertime,false));
		dto.setWorkTimeHours(this.getHoursAndMinutes(this.totalWorkTime,true));
		dto.setWorkTimeMinutes(this.getHoursAndMinutes(this.totalWorkTime,false));
		dto.setMonthlyDeemedActualWorkHours(this.getHoursAndMinutes(this.totalDeemedActualWork,true));
		dto.setMonthlyDeemedActualWorkMinutes(this.getHoursAndMinutes(this.totalDeemedActualWork,false));
		dto.setActualWorkWithoutDeemedMonthlyHours(this.getHoursAndMinutes(this.totalActualWorkWithoutDeemed,true));
		dto.setActualWorkWithoutDeemedMonthlyMinutes(this.getHoursAndMinutes(this.totalActualWorkWithoutDeemed,false));
		dto.setOverworkTimeHours(this.getHoursAndMinutes(this.totatlOvertime,true));
		dto.setOverworkTimeMinutes(this.getHoursAndMinutes(this.totatlOvertime,false));
		dto.setNoOvertimeWithoutMonthHours(this.getHoursAndMinutes(this.totalAttendanceOvertime,true));
		dto.setNoOvertimeWithoutMonthMinutes(this.getHoursAndMinutes(totalAttendanceOvertime,false));
		dto.setOtherTimeHours(this.getHoursAndMinutes(this.totalOtherTime,true));
		dto.setOtherTimeMinutes(this.getHoursAndMinutes(this.totalOtherTime,false));
		dto.setCompanyCd(this.companyCd);
		dto.setHaUserId(this.haUserId);
		dto.setTargetYearMonth(this.monthlyTargetYearMonth);
		return dto;
	}

	/**
	 * Get hours/minutes based on flag
	 * @param timeInMinutes
	 * @param isHour
	 * @return
	 */
	private Integer getHoursAndMinutes(Integer timeInMinutes,boolean isHour) {

		if(timeInMinutes == null) {
			return 0;
		}

		if(isHour) {
			return timeInMinutes / 60;
		}

		return timeInMinutes % 60;
	}

	/**
	 * Calculate work time by rounded login and logout times
	 * @param haUserAttendanceDto
	 * @param haUserAttendanceByDayDto
	 */
	private void calculateWorkingTime(HaUserAttendanceDto haUserAttendanceDto,HaUserAttendanceByDayDto haUserAttendanceByDayDto ) {
		Integer loginTime =  this.getMinutes(haUserAttendanceDto.getRoundOffWorkStartTime());
		Integer logoutTime =  this.getMinutes(haUserAttendanceDto.getRoundOffWorkEndTime());
		Integer totalRestTime = haUserAttendanceDto.getRestTime() + haUserAttendanceDto.getRestTime2() + haUserAttendanceDto.getRestTime3();

		haUserAttendanceByDayDto.setWorkTime(logoutTime - loginTime - totalRestTime);
	}

	/**
	 * CalculateActualLaborWithoutDeeming
	 * @param haUserAttendanceDto
	 * @param haUserAttendanceByDayDto
	 */
	private void calculateActualLaborWithoutDeeming(HaUserAttendanceDto haUserAttendanceDto,HaUserAttendanceByDayDto haUserAttendanceByDayDto ) {
		this.shiftWorkingHours = this.getMinutes(haUserAttendanceDto.getShiftWorkEndTime()) -
				this.getMinutes(haUserAttendanceDto.getShiftWorkStartTime());

		if(haUserAttendanceByDayDto.getWorkTime() >= this.shiftWorkingHours) {
			haUserAttendanceByDayDto.setActualLaborWithoutDeeming(haUserAttendanceByDayDto.getWorkTime() - this.shiftWorkingHours);
		}else {
			haUserAttendanceByDayDto.setActualLaborWithoutDeeming(haUserAttendanceByDayDto.getWorkTime());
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
	private int getOvertime(Integer deemedOvertimeHours,Integer deemedOvertimeMinutes,
			Integer deemedActualLabor,Integer deemedOvertimeRemaining) {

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
	public int getDeemedOvertimeHours(Integer deemedOvertimeHours,Integer deemedOvertimeMinutes,
			Integer deemedActualLabor,Integer deemedOvertimeRemaining) {

		int deemedOvertime = deemedOvertimeHours * 60 + deemedOvertimeMinutes;

		if(deemedOvertimeRemaining == null) {
			if(deemedOvertime == 0 && deemedActualLabor > (this.shiftWorkingHours - 30)) {
				return deemedActualLabor - (this.shiftWorkingHours - 30);
			}
			return 0;
		}else {

			if(deemedOvertimeRemaining > 0){
				if(deemedActualLabor > this.shiftWorkingHours-30){
					if(deemedActualLabor-(this.shiftWorkingHours-30) > deemedOvertimeRemaining){
						return deemedOvertimeRemaining;
					}else{
						return deemedActualLabor-(this.shiftWorkingHours-30);
					}
				}else{
					return 0;
				}
			}else{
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
	public int getDeemedOvertimeRemainingForFirstDayOfMonth(Integer deemedOvertimeHours,Integer deemedOvertimeMinutes,
			Integer deemedOvertime) {
		int shiftDeemedOvertime = deemedOvertimeHours * 60 + deemedOvertimeMinutes;

		if(shiftDeemedOvertime - deemedOvertime > 0 ) {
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
	public int getDeemedOvertimeRemaining(Integer deemedOvertimeHours,Integer deemedOvertimeRemaining) {

		if( deemedOvertimeRemaining - deemedOvertimeHours > 0){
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
		if (time == null) {
			return null;
		}
		Calendar cal = Calendar.getInstance();
		cal.setTime(time);
		return cal.get(Calendar.MINUTE);

	}

	/**
	 * Get day from timestamp
	 * @param ts
	 * @return
	 */
	private String  getDayByTimestamp(Timestamp ts) {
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
	/**
	 * 例外ログ出力
	 */
	protected void exceptionPrint( Exception e ){
		clog.error("############################################################");
		clog.error(e);
		StackTraceElement elements[] = e.getStackTrace();
		for (int i=0, n=elements.length; i<n; i++) {
			clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
				elements[i].getMethodName()+"()");
		}
		clog.error("############################################################");
	}
}
