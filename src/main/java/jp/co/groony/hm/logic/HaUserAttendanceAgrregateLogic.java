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

//	/**
//	 * totalAttendanceOvertime
//	 */
//	private Integer totalAttendanceOvertime = 0;

	/**
	 * 月間折衝・その他時間
	 */
	private Integer totalOtherTime = 0;

	/**
	 * 対象年月(yyyyMM)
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

		HaUserDeemedOvertimeDto haUserDeemedOvertimeDto = this.haUserDeemedOvertimeDao.selectLatestDeemedSettings(
				this.companyCd, this.haUserId, this.fromDate);

		if (haUserDeemedOvertimeDto != null) {

			Integer deemedOvertimeRemaining =
					GrNumeric.n2z(haUserDeemedOvertimeDto.getDeemedOvertimeHours()) * 60
						+ GrNumeric.n2z(haUserDeemedOvertimeDto.getDeemedOvertimeMinutes());

			this.targetYearMonth = GrDate.timestampToStr(this.fromDate, "yyyyMM");
			this.monthlyTargetYearMonth = this.targetYearMonth;

			HansokuUserDto hansokuUserDto = this.hansokuUserDao.selectById(this.companyCd, haUserId);
			Integer officeCd = hmTenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(hansokuUserDto.getTenpoGroupNo());
			//丸め値取得
			Integer roundoffValue = this.attendanceRoundoffDao.selectById(this.companyCd, officeCd);

			//販促ユーザ勤怠管理テーブルから対象ユーザの勤怠を取得
			List<HaUserAttendanceDto> hauserAttendanceList = this.haUserAttendanceDao
					.selectHaUserAttendanceDays(this.companyCd, this.haUserId, this.fromDate, this.toDate);

			HaUserAttendanceByDayDto haUserDailyDto = null;
			HaUserAttendanceAggregateDto haUserMonthlyDto = null;

//			//ここから処理が謎？
//			List<HaUserAttendanceDto> hauserAttendanceInnerList = new ArrayList<HaUserAttendanceDto>(31);
//
//			for (HaUserAttendanceDto haUserAttendanceDto : hauserAttendanceList) {
//
//				if (haUserAttendanceDto.getWorkDay()
//						.compareTo(this.getLastDateOfMonth(haUserAttendanceDto.getWorkDay())) < 0) {
//
//					hauserAttendanceInnerList.add(haUserAttendanceDto);
//
//				} else if (haUserAttendanceDto.getWorkDay()
//						.compareTo(this.getLastDateOfMonth(haUserAttendanceDto.getWorkDay())) == 0) {
//
//					hauserAttendanceInnerList.add(haUserAttendanceDto);
//					haUserAttendanceDto.setHaUserAttendanceList(hauserAttendanceInnerList);
//
//					hauserAttendanceInnerList = new ArrayList<HaUserAttendanceDto>();
//
//				} else {
//					hauserAttendanceInnerList.add(haUserAttendanceDto);
//				}
//			}
//			//ここまで

			HaUserAttendanceByDayDto haUserAttendanceByDayDto;
			HaUserAttendanceAggregateDto haUserAttendanceAggregateDto;

//			Integer shiftDeemedOvertimeHours = 0;
//			Integer shiftDeemedOvertimeMinutes = 0;
//			Integer deemedActualLabor = 0;
//			Integer overtimeHoursWithoutDeemed = 0;

			//Processing segregated dto(s)

			HaUserHolidayTimeDto[] huhtList = null;
			ShiftPatternDto spDto = null;

			//attendance by day for complete month
			for (HaUserAttendanceDto attendanceInnerDto : hauserAttendanceList) {

				haUserAttendanceByDayDto = new HaUserAttendanceByDayDto();
				haUserAttendanceByDayDto.setHaUserAttendanceDto(attendanceInnerDto);

				//年月(yyyy/mm)
				haUserAttendanceByDayDto.setTargetYearMonth(this.targetYearMonth);
				//日(dd)
				haUserAttendanceByDayDto.setTargetDay(GrDate.timestampToStr(attendanceInnerDto.getWorkDay(), "dd"));

				//シフト表を取得
				huhtList = haUserHolidayTimeDao.selectHaUserWorkdayList(this.companyCd, officeCd, this.haUserId,
						GrDate.timestampToDate(attendanceInnerDto.getWorkDay()),
						GrDate.timestampToDate(attendanceInnerDto.getWorkDay()));

				if (huhtList.length > 0) {
					//出勤時間（シフト）を設定
					haUserAttendanceByDayDto.setWorkStartTimeShift(GrDate.combineDateTime(huhtList[0].getHuhDay(), huhtList[0].getHuhWorkStartTime(), "MILLISECOND"));
					//退勤時間（シフト）を設定
					haUserAttendanceByDayDto.setWorkEndTimeShift(GrDate.combineDateTime(huhtList[0].getHuhDay(), huhtList[0].getHuhWorkEndTime(), "MILLISECOND"));
					if (haUserAttendanceByDayDto.getWorkStartTimeStamping() != null && haUserAttendanceByDayDto.getWorkEndTimeStamping() != null && roundoffValue != null) {
						if (roundoffValue != null && roundoffValue != 0) {
							//出勤時間（丸め）を設定
							haUserAttendanceByDayDto.setWorkStartTimeRound(GrDate.MinutecCeil(haUserAttendanceByDayDto.getWorkStartTimeStamping(), haUserAttendanceByDayDto.getWorkStartTimeShift(), roundoffValue));
							//退勤時間（丸め）を設定
							haUserAttendanceByDayDto.setWorkEndTimeRound(GrDate.MinutecFloor(haUserAttendanceByDayDto.getWorkEndTimeStamping(), haUserAttendanceByDayDto.getWorkEndTimeShift(), roundoffValue));
						} else {
							//出勤時間（丸め）を設定
							haUserAttendanceByDayDto.setWorkStartTimeRound(haUserAttendanceByDayDto.getWorkStartTimeStamping());
							//退勤時間（丸め）を設定
							haUserAttendanceByDayDto.setWorkEndTimeRound(haUserAttendanceByDayDto.getWorkEndTimeStamping());
						}

						//シフトパターン取得
						spDto = this.shiftPatternDao.selectByCompanyCdShiftPatternCd(huhtList[0].getCompanyCd(), huhtList[0].getShiftPatternCd());

						//出勤前残業フラグが無し（false）の場合、出勤時刻がシフト表の出勤時刻より前だったら、シフト表の出勤時刻を設定する。
						if (spDto != null) {
							if (!spDto.isMorning_overtime() && haUserAttendanceByDayDto.getWorkStartTimeRound().compareTo(haUserAttendanceByDayDto.getWorkStartTimeShift()) < 0) {
								haUserAttendanceByDayDto.setWorkStartTimeRound(haUserAttendanceByDayDto.getWorkStartTimeShift());
							}
							//退勤後残業フラグが無し（false）の場合、退勤時刻がシフト表の退勤時刻より後だったら、シフト表の退勤時刻を設定する。
							if (!spDto.isEvening_overtime() && haUserAttendanceByDayDto.getWorkEndTimeRound().compareTo(haUserAttendanceByDayDto.getWorkEndTimeShift()) > 0) {
								haUserAttendanceByDayDto.setWorkEndTimeRound(haUserAttendanceByDayDto.getWorkEndTimeShift());
							}
							//シフトパターンの勤務時間（分）取得
							this.shiftWorkingHours = this.calculateShiftWorkingHours(spDto);
						}
					} else {
						//出勤時間（丸め）を設定
						haUserAttendanceByDayDto.setWorkStartTimeRound(null);
						//退勤時間（丸め）を設定
						haUserAttendanceByDayDto.setWorkEndTimeRound(null);
						//シフトパターンの勤務時間（分）を設定
						this.shiftWorkingHours = null;
					}
				} else {
					//出勤時間（シフト）を設定
					haUserAttendanceByDayDto.setWorkStartTimeShift(null);
					//退勤時間（シフト）を設定
					haUserAttendanceByDayDto.setWorkEndTimeShift(null);
					//出勤時間（丸め）を設定
					haUserAttendanceByDayDto.setWorkStartTimeRound(null);
					//退勤時間（丸め）を設定
					haUserAttendanceByDayDto.setWorkEndTimeRound(null);
					//シフトパターンの勤務時間（分）を設定
					this.shiftWorkingHours = null;
				}

				//実働時間を設定
				haUserAttendanceByDayDto.setWorkTime(this.calculateWorkTime(attendanceInnerDto, haUserAttendanceByDayDto));
				//みなし無しの実労働を設定
				haUserAttendanceByDayDto.setActualLaborWithoutDeeming(this.calculateActualLaborWithoutDeeming(haUserAttendanceByDayDto, this.shiftWorkingHours, deemedOvertimeRemaining));
				//みなし込みの実労働を設定
				haUserAttendanceByDayDto.setDeemedActualLabor(haUserAttendanceByDayDto.getWorkTime());

//				//この処理いらいない？
//				//setting shift and deemed variables
////				shiftDeemedOvertimeHours = haUserDeemedOvertimeDto.getDeemedOvertimeHours();
////				shiftDeemedOvertimeMinutes = haUserDeemedOvertimeDto.getDeemedOvertimeMinutes();
////				deemedActualLabor = haUserAttendanceByDayDto.getDeemedActualLabor();
////				overtimeHoursWithoutDeemed = haUserAttendanceByDayDto.getOvertimeHoursWithoutDeemed();
//
//				if (attendanceInnerDto.getRoundOffWorkStartTime() == null) {
//					attendanceInnerDto.setRoundOffWorkStartTime(attendanceInnerDto.getWorkStartTime());
//				}
//
//				if (attendanceInnerDto.getRoundOffWorkEndTime() == null) {
//					attendanceInnerDto.setRoundOffWorkEndTime(attendanceInnerDto.getWorkEndTime());
//				}
//				//ここまで

				//残業時間を設定
				haUserAttendanceByDayDto.setOvertimeWork(this.calculateOvertimeWork(haUserAttendanceByDayDto, this.shiftWorkingHours, deemedOvertimeRemaining));
				//みなし込みの残業時間を設定
				haUserAttendanceByDayDto.setDeemedOvertimeHours(this.calculateDeemedOvertimeHours(haUserAttendanceByDayDto, this.shiftWorkingHours, deemedOvertimeRemaining));
				//みなし残業時間残りを設定
				deemedOvertimeRemaining = deemedOvertimeRemaining - haUserAttendanceByDayDto.getDeemedOvertimeHours();
				haUserAttendanceByDayDto.setRemainingDeemedOvertimeHours(deemedOvertimeRemaining);

				//販促ユーザ勤怠管理日別テーブル更新
				haUserDailyDto = this.haUserAttendanceByDayDao.selectById(haUserAttendanceByDayDto.getCompanyCd(),
						haUserAttendanceByDayDto.getHaUserId(), haUserAttendanceByDayDto.getTargetYearMonth(),
						haUserAttendanceByDayDto.getTargetDay());
				if (haUserDailyDto == null) {
					this.haUserAttendanceByDayDao.insert(haUserAttendanceByDayDto);
				} else {
					this.haUserAttendanceByDayDao.update(haUserAttendanceByDayDto);
				}

				//出勤日数
				this.attendanceDays++;

				//月間実働時間
				this.totalWorkTime += haUserAttendanceByDayDto.getWorkTime() == null ? 0 : haUserAttendanceByDayDto.getWorkTime();
				//月間みなし無し実労働
				this.totalDeemedActualWork += haUserAttendanceByDayDto.getDeemedActualLabor() == null ? 0 : haUserAttendanceByDayDto.getDeemedActualLabor();
				//月間みなし込み実労働
				this.totalActualWorkWithoutDeemed += haUserAttendanceByDayDto.getActualLaborWithoutDeeming() == null ? 0 : haUserAttendanceByDayDto.getActualLaborWithoutDeeming();

				//月間残業時間
				this.totatlOvertime += haUserAttendanceByDayDto.getOvertimeWork() == null ? 0 : haUserAttendanceByDayDto.getOvertimeWork();
				//月間みなし無し残業時間
				this.totalDeemedOvertime += haUserAttendanceByDayDto.getDeemedOvertimeHours() == null ? 0 : haUserAttendanceByDayDto.getDeemedOvertimeHours();
				//月間折衝・その他時間
				this.totalOtherTime += haUserAttendanceByDayDto.getOtherTime() == null ? 0 : haUserAttendanceByDayDto.getOtherTime();
			}
			//set total values of month to aggregate instance
			haUserAttendanceAggregateDto = this.setMonthlyAttendanceReport(new HaUserAttendanceAggregateDto());
			//みなし残業時間数（時）
			haUserAttendanceAggregateDto.setDeemedOvertimeHours(haUserDeemedOvertimeDto.getDeemedOvertimeHours());
			//みなし残業時間数（分）
			haUserAttendanceAggregateDto.setDeemedOvertimeMinutes(haUserDeemedOvertimeDto.getDeemedOvertimeMinutes());

			//販促ユーザ勤怠管理集計テーブル更新
			haUserMonthlyDto = this.haUserAttendanceAggregateDao.selectById(this.companyCd, this.haUserId,
					this.monthlyTargetYearMonth);
			if (haUserMonthlyDto == null) {
				this.haUserAttendanceAggregateDao.insert(haUserAttendanceAggregateDto);
			} else {
				this.haUserAttendanceAggregateDao.update(haUserAttendanceAggregateDto);
			}
			this.resetTotalValues();
//			cnt = 0;
		} else {
			//販促ユーザみなし残業テーブルに対象レコードがない場合、処理しない。
			//ログ出力する？
		}

	}

	/**
	 * 残業時間を計算
	 * @param haUserAttendanceByDayDto
	 * @param shiftWorkingHours
	 * @param deemedOvertimeRemaining
	 * @return
	 */
	private Integer calculateOvertimeWork(HaUserAttendanceByDayDto haUserAttendanceByDayDto,
			Integer shiftWorkingHours, Integer deemedOvertimeRemaining) {

		//シフトパターンの勤務時間（分）がnullのときはシフトの勤務時間がわからないので0を返す。
		if (shiftWorkingHours == null) {
			return 0;
		}

		//実働時間とみなし無しの実労働が同じときは0を返す。
		if (haUserAttendanceByDayDto.getWorkTime().equals(haUserAttendanceByDayDto.getActualLaborWithoutDeeming())) {
			return 0;
		}
		//残業時間
		Integer ow = haUserAttendanceByDayDto.getWorkTime() - shiftWorkingHours + 30;
		//みなし残業時間残りが0のときは全残業時間を返す。
		if (deemedOvertimeRemaining == 0) {
			return ow;
		}
		//みなし残業時間残りより残業時間が少ないときは0を返す。
		if (deemedOvertimeRemaining > ow) {
			return 0;
		}
		//みなし残業時間残りより残業時間が少ないときはみなし残業時間残りを返す。
		if (deemedOvertimeRemaining < ow) {
			return ow - deemedOvertimeRemaining;
		}

		//正しい引数ならここはとおらないがnullを返す。
		return null;
	}

	/**
	 * みなし込みの残業時間を計算
	 * @param haUserAttendanceByDayDto
	 * @param shiftWorkingHours
	 * @param deemedOvertimeRemaining
	 * @return
	 */
	private Integer calculateDeemedOvertimeHours(HaUserAttendanceByDayDto haUserAttendanceByDayDto,
			Integer shiftWorkingHours, Integer deemedOvertimeRemaining) {

		//シフトパターンの勤務時間（分）がnullのときはシフトの勤務時間がわからないので0を返す。
		if (shiftWorkingHours == null) {
			return 0;
		}

		//実働時間とみなし無しの実労働が同じときは0を返す。
		if (haUserAttendanceByDayDto.getWorkTime().equals(haUserAttendanceByDayDto.getActualLaborWithoutDeeming())) {
			return 0;
		}
		//残業時間
		Integer ow = haUserAttendanceByDayDto.getWorkTime() - shiftWorkingHours + 30;

		//全残業時間から残業時間を引いた値を返す。
		return ow - haUserAttendanceByDayDto.getOvertimeWork();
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
//		dto.setNoOvertimeWithoutMonthHours(this.getHoursAndMinutes(this.totalAttendanceOvertime, true));
//		dto.setNoOvertimeWithoutMonthMinutes(this.getHoursAndMinutes(totalAttendanceOvertime, false));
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
	 * 実働時間取得
	 * @param haUserAttendanceDto
	 * @param haUserAttendanceByDayDto
	 */
	private Integer calculateWorkTime(HaUserAttendanceDto haUserAttendanceDto,
			HaUserAttendanceByDayDto haUserAttendanceByDayDto) {
		Integer loginTime = this.getMinutes(haUserAttendanceByDayDto.getWorkStartTimeRound());
		Integer logoutTime = this.getMinutes(haUserAttendanceByDayDto.getWorkEndTimeRound());
		Integer restTime1 = haUserAttendanceDto.getRestTime() == null ? 0 : haUserAttendanceDto.getRestTime();
		Integer restTime2 = haUserAttendanceDto.getRestTime2() == null ? 0 : haUserAttendanceDto.getRestTime2();
		Integer restTime3 = haUserAttendanceDto.getRestTime3() == null ? 0 : haUserAttendanceDto.getRestTime3();
		Integer totalRestTime = restTime1 + restTime2 + restTime3;

		return logoutTime - (loginTime + totalRestTime);
	}

	/**
	 * シフトパターンの勤務時間（分）取得
	 * @param shiftPatternDto
	 */
	private Integer calculateShiftWorkingHours(ShiftPatternDto shiftPatternDto) {
		Integer loginTime = this.getMinutes(shiftPatternDto.getWork_start_time());
		Integer logoutTime = this.getMinutes(shiftPatternDto.getWork_end_time());
		Integer restTime1 = shiftPatternDto.getBreak_minutes() == null ? 0 : shiftPatternDto.getBreak_minutes();
		Integer restTime2 = shiftPatternDto.getBreak_minutes2() == null ? 0 : shiftPatternDto.getBreak_minutes2();
		Integer restTime3 = shiftPatternDto.getBreak_minutes3() == null ? 0 : shiftPatternDto.getBreak_minutes3();
		Integer totalRestTime = restTime1 + restTime2 + restTime3;

		return logoutTime - (loginTime + totalRestTime);
	}

	/**
	 * CalculateActualLaborWithoutDeeming
	 * @param haUserAttendanceByDayDto
	 * @param shiftWorkingHours
	 * @param deemedOvertimeRemaining
	 */
	private Integer calculateActualLaborWithoutDeeming(HaUserAttendanceByDayDto haUserAttendanceByDayDto, Integer shiftWorkingHours, Integer deemedOvertimeRemaining) {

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
	}

//	/**
//	 * Get overtime worked
//	 * @param deemedOvertimeHours
//	 * @param deemedOvertimeMinutes
//	 * @param deemedActualLabor
//	 * @param deemedOvertimeRemaining
//	 * @return
//	 */
//	private int calculateOvertimeWork(Integer deemedOvertimeHours, Integer deemedOvertimeMinutes,
//			Integer deemedActualLabor, Integer deemedOvertimeRemaining) {
//
//		if (deemedOvertimeHours == null || deemedOvertimeMinutes == null || this.shiftWorkingHours == null) {
//			return 0;
//		}
//		int deemedOvertime = deemedOvertimeHours * 60 + deemedOvertimeMinutes;
//
//		if (deemedOvertimeRemaining == null) {
//			if (deemedOvertime == 0) {
//				return deemedActualLabor - this.shiftWorkingHours;
//			} else {
//				return 0;
//			}
//		} else {
//
//			if (deemedOvertimeRemaining > 0) {
//				if (deemedActualLabor > this.shiftWorkingHours - 30) {
//
//					if ((deemedActualLabor - this.shiftWorkingHours - 30) > deemedOvertimeRemaining) {
//
//						return deemedActualLabor - (this.shiftWorkingHours - 30) - deemedOvertimeRemaining;
//					} else {
//						return 0;
//					}
//				} else if (deemedActualLabor > this.shiftWorkingHours) {
//					return deemedActualLabor - this.shiftWorkingHours;
//				} else {
//					return 0;
//				}
//			} else {
//				return 0;
//			}
//		}
//
//	}
//
//	/**
//	 * Calculate DeemedOvertimeHours
//	 * @param deemedOvertimeHours
//	 * @param deemedOvertimeMinutes
//	 * @param deemedActualLabor
//	 * @param deemedOvertimeRemaining
//	 * @return
//	 */
//	public int getDeemedOvertimeHours(Integer deemedOvertimeHours, Integer deemedOvertimeMinutes,
//			Integer deemedActualLabor, Integer deemedOvertimeRemaining) {
//
//		if (deemedOvertimeHours == null || deemedOvertimeMinutes == null) {
//			return 0;
//		}
//		int deemedOvertime = deemedOvertimeHours * 60 + deemedOvertimeMinutes;
//
//		if (deemedOvertimeRemaining == null) {
//			if (deemedOvertime == 0 && deemedActualLabor > (this.shiftWorkingHours - 30)) {
//				return deemedActualLabor - (this.shiftWorkingHours - 30);
//			}
//			return 0;
//		} else {
//
//			if (deemedOvertimeRemaining > 0) {
//				if (deemedActualLabor > this.shiftWorkingHours - 30) {
//					if (deemedActualLabor - (this.shiftWorkingHours - 30) > deemedOvertimeRemaining) {
//						return deemedOvertimeRemaining;
//					} else {
//						return deemedActualLabor - (this.shiftWorkingHours - 30);
//					}
//				} else {
//					return 0;
//				}
//			} else {
//				return 0;
//			}
//		}
//
//	}
//
//	/**
//	 * Calculate DeemedOvertime Remaining For First Day Of Month
//	 * @param deemedOvertimeHours
//	 * @param deemedOvertimeMinutes
//	 * @param deemedOvertime
//	 * @return
//	 */
//	public int getDeemedOvertimeRemainingForFirstDayOfMonth(Integer deemedOvertimeHours, Integer deemedOvertimeMinutes,
//			Integer deemedOvertime) {
//
//		if (deemedOvertimeHours == null || deemedOvertimeMinutes == null || deemedOvertime == null) {
//			return 0;
//		}
//
//		int shiftDeemedOvertime = deemedOvertimeHours * 60 + deemedOvertimeMinutes;
//
//		if (shiftDeemedOvertime - deemedOvertime > 0) {
//			return shiftDeemedOvertime - deemedOvertime;
//		}
//		return 0;
//
//	}
//
//	/**
//	 * Calculate DeemedOvertimeRemaining
//	 * @param deemedOvertimeHours
//	 * @param deemedOvertimeRemaining
//	 * @return
//	 */
//	public int getDeemedOvertimeRemaining(Integer deemedOvertimeHours, Integer deemedOvertimeRemaining) {
//
//		if (deemedOvertimeHours == null || deemedOvertimeRemaining == null) {
//			return 0;
//		}
//		if (deemedOvertimeRemaining - deemedOvertimeHours > 0) {
//			return deemedOvertimeRemaining - deemedOvertimeHours;
//		} else {
//			return 0;
//		}
//	}
//
//	/**
//	 * getLastDateOfMonth
//	 * @param ts
//	 * @return
//	 */
//	private Timestamp getLastDateOfMonth(Timestamp ts) {
//		Calendar cal = Calendar.getInstance();
//		cal.setTime(ts);
//		cal.add(Calendar.MONTH, 1);
//		cal.set(Calendar.DAY_OF_MONTH, 1);
//		cal.add(Calendar.DATE, -1);
//
//		return GrDate.calendarToTimestamp(cal);
//	}

	/**
	 * Get minutes by timestamp
	 * @param time
	 * @return
	 */
	private Integer getMinutes(Timestamp time) {

		return (int) GrDate.timestampToMinute(time);

	}

//	/**
//	 * Get day from timestamp
//	 * @param ts
//	 * @return
//	 */
//	private String getDayByTimestamp(Timestamp ts) {
//		if (ts == null) {
//			return null;
//		}
//		Calendar cal = Calendar.getInstance();
//		cal.setTime(ts);
//		return "" + cal.get(Calendar.DATE);
//	}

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

//		this.totalAttendanceOvertime = 0;

		this.totalOtherTime = 0;
	}
}
