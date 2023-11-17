/**
 *
 */
package jp.co.groony.hm.logic;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HaUserHelpDao;
import jp.co.groony.hm.dao.HaUserHolidayTimeDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HolidayDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.HaUserHelpDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.util.GrDate;

/**
 * 担当休日判定ロジック
 * @author mcea-yamada
 *
 */
public class HaUserHolidayLogic {

	private static final SimpleDateFormat sdfday = new SimpleDateFormat("yyyy/MM/dd");

	/**
	 * 休日DAO
	 */
	public HolidayDao holidayDao;

	/**
	 * 店員休日時間DAO
	 */
	public HaUserHolidayTimeDao haUserHolidayTimeDao;

	/**
	 * 購入サービスDAO
	 */
	public KounyuServiceDao kounyuServiceDao;

	/**
	 * 販促ユーザー Dao
	 */
	public transient HansokuUserDao hansokuUserDao;

	/**
	 * ヘルプユーザDao
	 */
	public transient HaUserHelpDao haUserHelpDao;

	/**
	 * オフィス Dao
	 */
	public transient OfficeDao officeDao;

	/**
	 * 時刻フォーマット文字列
	 */
	private static final String FORMAT_HHMM = "HHmm";

	/**
	 * 日付時刻フォーマット文字列
	 */
	private static final String FORMAT_YYYYMMDDHHMM = "yyyyMMddHHmm";

	/**
	 * 日付フォーマット文字列
	 */
	private static final String FORMAT_YYYYMMDD = "yyyyMMdd";

	/**
	 * 店員休日時間レコードから休日・予約不可時間を判定する
	 * @param companyCd 会社コード
	 * @param officeCd オフィスコード
	 * @param userId 販促ユーザID
	 * @param date 予約日付
	 * @return true:予約可能、false:予約不可能
	 */
	public boolean isNotImpossibleReserveDate(Integer companyCd, Integer officeCd, String userId, Timestamp date) {
		// 店舗休日の場合
		if(null != this.holidayDao.existByHoliday(companyCd, officeCd, date)) return false;

		if (this.haUserHolidayTimeDao.selectHaUserHoliday(companyCd, officeCd, userId, date).length > 0) {
			// 予約日が担当者休日の場合
			return false;
		}
		Date dtDate = null;
		try {
			dtDate = GrDate.timestampToDate(date);
		} catch(ParseException e) {}

		Calendar cal = Calendar.getInstance();
		cal.setTimeInMillis(date.getTime());
		// 休日レコードのチェック
		HaUserHolidayTimeDto[] holidayList = this.haUserHolidayTimeDao.selectHaUserHolidayList(
				companyCd, officeCd, userId, dtDate, dtDate);
		for (HaUserHolidayTimeDto dto : holidayList) {
			if (!dto.getHuhDayWeekFlg()) {
				// 特定曜日指定
				if (Integer.parseInt(dto.getHuhWeekCd()) == cal.get(Calendar.DAY_OF_WEEK)) {
					// 曜日コードが一致
					if (dto.getHuhEveryWeekFlg()) {
						// 毎週
						return false;
					} else {
						if (dto.getHuhFirstWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 1) {
								// 第1曜日
								return false;
							}
						}
						if (dto.getHuhSecondWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 2) {
								// 第2曜日
								return false;
							}
						}
						if (dto.getHuhThirdWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 3) {
								// 第3曜日
								return false;
							}
						}
						if (dto.getHuhFourthWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 4) {
								// 第4曜日
								return false;
							}
						}
						if (dto.getHuhFifthWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 5) {
								// 第5曜日
								return false;
							}
						}
					}
				}
			}
		}
		return true;
	}

	/**
	 * 店員休日時間レコードから休日・予約不可時間を判定する
	 * @param companyCd 会社コード
	 * @param officeCd オフィスコード
	 * @param userId 販促ユーザID
	 * @param date 予約日付
	 * @param startTime 予約開始時刻
	 * @param endTime 予約終了時刻
	 * @param workdayList 当日分の予約終了時刻
	 * @param beforeDateWorkdayList 前日分の予約終了時刻
	 * @param haUserAttendanceEnable 勤怠管理が有効か判断
	 * @return true:予約可能、false:予約不可能
	 */
	public boolean isNotImpossibleReserveTimeSpan(Integer companyCd, Integer officeCd, String userId, Timestamp date,
			Timestamp startTime, Timestamp endTime, HaUserHolidayTimeDto[] workdayList, HaUserHolidayTimeDto[] beforeDateWorkdayList,
			boolean haUserAttendanceEnable) {
		Calendar cal = Calendar.getInstance();
		cal.setTimeInMillis(date.getTime());

		for (HaUserHolidayTimeDto dto : workdayList) {
			if (dto.getHuhDayWeekFlg()) {
				// 日付指定
				if (GrDate.timestampToStr(date, HmConst.FORMAT_YYYYMMDD).equals(
						GrDate.timestampToStr(dto.getHuhDay(), HmConst.FORMAT_YYYYMMDD))) {
					if (isImpossibleTime(startTime, endTime, dto)) {
						// 予約不可時間に重なる
						return false;
					}
				}
			} else {
				// 特定曜日指定
				if (Integer.parseInt(dto.getHuhWeekCd()) == cal.get(Calendar.DAY_OF_WEEK)) {
					// 曜日コードが一致
					if (dto.getHuhEveryWeekFlg()) {
						// 毎週
						if (isImpossibleTime(startTime, endTime, dto)) {
							// 予約不可時間に重なる
							return false;
						}
					} else {
						if (dto.getHuhFirstWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 1) {
								// 第1曜日
								if (isImpossibleTime(startTime, endTime, dto)) {
									// 予約不可時間に重なる
									return false;
								}
							}
						}
						if (dto.getHuhSecondWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 2) {
								// 第2曜日
								if (isImpossibleTime(startTime, endTime, dto)) {
									// 予約不可時間に重なる
									return false;
								}
							}
						}
						if (dto.getHuhThirdWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 3) {
								// 第3曜日
								if (isImpossibleTime(startTime, endTime, dto)) {
									// 予約不可時間に重なる
									return false;
								}
							}
						}
						if (dto.getHuhFourthWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 4) {
								// 第4曜日
								if (isImpossibleTime(startTime, endTime, dto)) {
									// 予約不可時間に重なる
									return false;
								}
							}
						}
						if (dto.getHuhFifthWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 5) {
								// 第5曜日
								if (isImpossibleTime(startTime, endTime, dto)) {
									// 予約不可時間に重なる
									return false;
								}
							}
						}
					}
				}
			}
		}

		// 勤怠管理が有効な場合
		if( !haUserAttendanceEnable ) {
			return true;
		}
		// 休憩／折衝・その他時間のチェック
		if( !isNotImpossibleReserveTimeSpanForAttendanceItem( companyCd,
				                                              officeCd,
				                                              userId,
				                                              date,
				                                              startTime,
				                                              endTime, workdayList, beforeDateWorkdayList ) ) {
			return false;
		}
		return true;
	}


	/**
	 * 店員休日時間(ha_user_holiday_time)の情報を元、該当するスタッフの該当日の予約不可時間テーブルを返却する<BR>
	 * 予約不可の時間設定が無い場合も null を返却する<BR>
	 * @param db
	 * @param companyCd
	 * @param officeCd
	 * @param userId
	 * @param date
	 * @return ArrayList<Date>
	 */
	public ArrayList<Timestamp> getImpossibleReserveTimeTable( Integer companyCd, Integer officeCd, String userId, Timestamp date) {

		// カレンダーオブジェクト
		Calendar cal = Calendar.getInstance();
		cal.setTimeInMillis(date.getTime());

		Date dtDate = null;
		try {
			dtDate = GrDate.timestampToDate(date);
		} catch(ParseException e) {}

		// 出勤レコードのチェック
		HaUserHolidayTimeDto[] workdayList = this.haUserHolidayTimeDao.selectHaUserWorkdayList(companyCd, officeCd, userId, dtDate, dtDate);
		for (HaUserHolidayTimeDto dto : workdayList) {
			if (dto.getHuhDayWeekFlg()) {
				// 日付指定
				if (sdfday.format(date).equals(sdfday.format(dto.getHuhDay()))) {
					return getTimeList(dto);
				}
			} else {
				// 特定曜日指定
				if (Integer.parseInt(dto.getHuhWeekCd()) == cal.get(Calendar.DAY_OF_WEEK)) {
					// 曜日コードが一致
					if (dto.getHuhEveryWeekFlg()) {
						// 毎週
						return getTimeList(dto);

					} else {
						if (dto.getHuhFirstWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 1) {
								// 第1曜日
								return getTimeList(dto);
							}
						}
						if (dto.getHuhSecondWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 2) {
								// 第2曜日
								return getTimeList(dto);
							}
						}
						if (dto.getHuhThirdWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 3) {
								// 第3曜日
								return getTimeList(dto);
							}
						}
						if (dto.getHuhFourthWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 4) {
								// 第4曜日
								return getTimeList(dto);
							}
						}
						if (dto.getHuhFifthWeekFlg()) {
							if (cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 5) {
								// 第5曜日
								return getTimeList(dto);
							}
						}
					}
				}
			}
		}
		return null;
	}

	/**
	 * 予約不可時間テーブルの生成<BR>
	 * 与えられた HaUserHolidayTimeDto から Date×6 の時間テーブルを返却する<BR>
	 * getImpossibleReserveTimeTable() から呼び出されるサブルーチン<BR>
	 *
	 * @param dto
	 * @return ArrayList<Date>
	 */
	private static ArrayList<Timestamp> getTimeList(HaUserHolidayTimeDto dto) {
		ArrayList<Timestamp> retList = new ArrayList<Timestamp>();

		// 出勤時間と退勤時間(0,1)
		retList.add(dto.getHuhWorkStartTime());
		retList.add(dto.getHuhWorkEndTime());

		// 予約不可1(2,3)
		if (dto.getHuhReservationImpossibleFirstFlg() == false) {
			retList.add(null);
			retList.add(null);
		} else {
			retList.add(dto.getHuhReservationImpossibleFirstStartTime());
			retList.add(dto.getHuhReservationImpossibleFirstEndTime());
		}

		// 予約不可2(4,5)
		if (dto.getHuhReservationImpossibleSecondFlg() == false) {
			retList.add(null);
			retList.add(null);
		} else {
			retList.add(dto.getHuhReservationImpossibleSecondStartTime());
			retList.add(dto.getHuhReservationImpossibleSecondEndTime());
		}

		//休憩(6,7)
		if (dto.getHuhRestStartTime() == null) {
			retList.add(null);
			retList.add(null);
		} else {
			retList.add(dto.getHuhRestStartTime());
			retList.add(dto.getHuhRestEndTime());
		}

		//折衝・その他(8,9)
		if (dto.getHuhOtherStartTime() == null) {
			retList.add(null);
			retList.add(null);
		} else {
			retList.add(dto.getHuhOtherStartTime());
			retList.add(dto.getHuhOtherEndTime());
		}

		// RestTime2(10,11)
		if (dto.getHuhRestStartTime2() == null) {
			retList.add(null);
			retList.add(null);
		} else {
			retList.add(dto.getHuhRestStartTime2());
			retList.add(dto.getHuhRestEndTime2());
		}

		// RestTime3(12,13)
		if (dto.getHuhRestStartTime3() == null) {
			retList.add(null);
			retList.add(null);
		} else {
			retList.add(dto.getHuhRestStartTime3());
			retList.add(dto.getHuhRestEndTime3());
		}

		// 結果の返却
		return retList;
	}

	/**
	 * 予約不可時間に重なるかチェックする
	 * @param startTime 予約開始時間
	 * @param endTime 予約終了時間
	 * @param dto 店員休日時間Dto
	 * @return true:重なる、false:重ならない
	 */
	private boolean isImpossibleTime(Timestamp startTime, Timestamp endTime,
			HaUserHolidayTimeDto dto) {

		if(!isWorkTime(dto, startTime, endTime)) {
			// 出勤時間外
			return true;
		}
		if (dto.getHuhReservationImpossibleFirstFlg()
				&& this.isTimeScopeOverlap(dto.getHuhReservationImpossibleFirstStartTime(), dto.getHuhReservationImpossibleFirstEndTime(), startTime, endTime)) {
			// 予約不可1時間に重なる
			return true;
		}
		if (dto.getHuhReservationImpossibleSecondFlg()
				&& this.isTimeScopeOverlap(dto.getHuhReservationImpossibleSecondStartTime(), dto.getHuhReservationImpossibleSecondEndTime(), startTime, endTime)) {
			// 予約不可2時間に重なる
			return true;
		}
		return false;
	}


	/**
	 * 対象時間帯が範囲内であるか判定する
	 * @param startTime 範囲開始時間
	 * @param endTime 範囲終了時間
	 * @param targetStartTime 対象開始時間
	 * @param targetEndTime 対象終了時間
	 * @param reservationDate
	 * @return true:範囲内、false:範囲外
	 */
	public boolean isTimeScope(Timestamp startTime, Timestamp endTime, Timestamp targetStartTime, Timestamp targetEndTime, Timestamp reservationDate) {
		// nullのときデフォルト値設定
    	if(null == startTime) startTime = GrDate.strToTimestamp("0000", FORMAT_HHMM);
    	if(null == endTime) endTime = GrDate.strToTimestamp("2359", FORMAT_HHMM);
    	if(null == targetStartTime) targetStartTime = GrDate.strToTimestamp("0000", FORMAT_HHMM);
    	if(null == targetEndTime) targetEndTime = GrDate.strToTimestamp("2359", FORMAT_HHMM);
    	if(null == reservationDate) reservationDate = GrDate.strToTimestamp("19700101", FORMAT_YYYYMMDD);

		String yyyymmdd = GrDate.timestampToStr(reservationDate, FORMAT_YYYYMMDD);
		Timestamp tsStartTime = GrDate.strToTimestamp(yyyymmdd + GrDate.timestampToStr(startTime, FORMAT_HHMM), FORMAT_YYYYMMDDHHMM);
		Timestamp tsEndTime = GrDate.strToTimestamp(yyyymmdd + GrDate.timestampToStr(endTime, FORMAT_HHMM), FORMAT_YYYYMMDDHHMM);

		if(tsStartTime.compareTo(tsEndTime) > 0) {
			tsEndTime = GrDate.addDate(tsEndTime, 1);
		}

		if (targetStartTime.compareTo(tsStartTime) >= 0) {
			// 終了時間がターゲット終了時間内
			if(targetEndTime.compareTo(tsEndTime) <= 0) {
				return true;
			}
		}

//    	String sStartTime = GrDate.timestampToStr(startTime, FORMAT_HHMM);
//    	String sEndTime = GrDate.timestampToStr(endTime, FORMAT_HHMM);
//    	String sTargetStartTime = GrDate.timestampToStr(targetStartTime, FORMAT_HHMM);
//    	String sTargetEndTime = GrDate.timestampToStr(targetEndTime, FORMAT_HHMM);
//
//    	if (sTargetStartTime.compareTo(sStartTime) >= 0) {
//    		// 終了時間がターゲット終了時間内
//    		if(sTargetEndTime.compareTo(sEndTime) <= 0) {
//    			return true;
//    		}
//    	}

		return false;
	}

	/**
	 * 対象時間帯が範囲内で（部分的にでも）被っているか判定する
	 * @param startTime 範囲開始時間
	 * @param endTime 範囲終了時間
	 * @param targetStartTime 対象開始時間
	 * @param targetEndTime 対象終了時間
	 * @return true:範囲内、false:範囲外
	 */
	public boolean isTimeScopeOverlap(Timestamp startTime, Timestamp endTime, Timestamp targetStartTime, Timestamp targetEndTime) {
		// nullのときデフォルト値設定
    	if(null == startTime) startTime = GrDate.strToTimestamp("0000", FORMAT_HHMM);
    	if(null == endTime) endTime = GrDate.strToTimestamp("2359", FORMAT_HHMM);
    	if(null == targetStartTime) GrDate.strToTimestamp("0000", FORMAT_HHMM);
    	if(null == targetEndTime) targetEndTime = GrDate.strToTimestamp("2359", FORMAT_HHMM);

    	String sStartTime = GrDate.timestampToStr(startTime, FORMAT_HHMM);
    	String sEndTime = GrDate.timestampToStr(endTime, FORMAT_HHMM);
    	String sTargetStartTime = GrDate.timestampToStr(targetStartTime, FORMAT_HHMM);
    	String sTargetEndTime = GrDate.timestampToStr(targetEndTime, FORMAT_HHMM);

    	// 開始時間がターゲット開始時間内
    	if (sStartTime.compareTo(sTargetEndTime) < 0) {
    		// 終了時間がターゲット終了時間内
    		if(sEndTime.compareTo(sTargetStartTime) > 0) {
    			return true;
    		}
    	}
		return false;
	}

	/**
	 * 予約時間が出勤時間帯であるか判定する
	 * @param dto 店員休日時間DTO
	 * @param targetStartTime 対象開始時間
	 * @param targetEndTime 対象終了時間
	 * @return true:出勤時間、false:出勤時間外
	 */
	private boolean isWorkTime(HaUserHolidayTimeDto dto, Timestamp targetStartTime, Timestamp targetEndTime) {
		if (GrDate.timestampToStr(dto.getHuhWorkStartTime(), FORMAT_HHMM).equals(
				GrDate.timestampToStr(dto.getHuhWorkEndTime(), FORMAT_HHMM))) {
			// 出勤時間と退勤時間が同一ならOK
			return true;
		}
		if (GrDate.timestampToStr(dto.getHuhWorkStartTime(), FORMAT_HHMM).compareTo(GrDate.timestampToStr(targetStartTime, FORMAT_HHMM)) <= 0
				&& GrDate.timestampToStr(targetStartTime, FORMAT_HHMM).compareTo(GrDate.timestampToStr(dto.getHuhWorkEndTime(), FORMAT_HHMM)) <= 0) {
			// 開始～終了時間の範囲内にターゲット時間がかさなればOK
			if (GrDate.timestampToStr(dto.getHuhWorkStartTime(), FORMAT_HHMM).compareTo(GrDate.timestampToStr(targetEndTime, FORMAT_HHMM)) <= 0
					&& GrDate.timestampToStr(targetEndTime, FORMAT_HHMM).compareTo(GrDate.timestampToStr(dto.getHuhWorkEndTime(), FORMAT_HHMM)) <= 0) {
				// 開始～終了時間の範囲内にターゲット時間がかさなればOK
				return true;
			}
		}
		return false;
	}

	/**
	 * 予約時間が休憩／折衝・その他時間にてチェックし予約不可か判断する<br>
	 * 日跨ぎの場合もあるため予約日に該当する<br>
	 * ・当日のシフト<br>
	 * ・前日のシフト<br>
	 * のチェックでの時間のチェックを行う
	 * @param companyCd 会社コード
	 * @param officeCd
	 * @param userId
	 * @param date
	 * @param startTime
	 * @param endTime
	 * @param workdayList 当日分の予約終了時刻
	 * @param beforeDateWorkdayList 前日分の予約終了時刻
	 * @return
	 */
	private boolean isNotImpossibleReserveTimeSpanForAttendanceItem( Integer companyCd,
														            Integer officeCd,
														            String userId,
														            Timestamp date,
														            Timestamp startTime,
												            Timestamp endTime, HaUserHolidayTimeDto[] workdayList, HaUserHolidayTimeDto[] beforeDateWorkdayList ) {

		// 予約日「当日」のシフトでをチェックする
		if ( !isNotImpossibleReserveTimeSpanForAttendanceItemInternal( date , startTime , endTime , workdayList) ) {
			return false;
		}

		// 予約日「前日」分のシフトでチェックする
		// （時間が翌日（24時以降）になる予約のため）
		Timestamp beforeDate = GrDate.addDate(date, -1);

		if ( !isNotImpossibleReserveTimeSpanForAttendanceItemInternal( beforeDate , startTime , endTime , beforeDateWorkdayList) ) {
			return false;
		}
		return true;
	}

	/**
	 * Internal
	 * 店員休日時間レコードの休憩／折衝・その他時間から予約可能か判断する
	 * @param companyCd 会社コード
	 * @param officeCd オフィスコード
	 * @param userId 販促ユーザID
	 * @param date ベース日付
	 * @param startTime 予約開始時刻
	 * @param endTime 予約終了時刻
	 * @return true:予約可能、false:予約不可能
	 */
	private boolean isNotImpossibleReserveTimeSpanForAttendanceItemInternal( Timestamp date,
			                                                                 Timestamp startTime,
			                                                                 Timestamp endTime ,
			                                                                 HaUserHolidayTimeDto[] workdayList ) {
		Calendar cal  = Calendar.getInstance();
		cal.setTimeInMillis(date.getTime());

		// 出勤レコードのチェック
		for (HaUserHolidayTimeDto dto : workdayList) {
			// 日付指定
			if (dto.getHuhDayWeekFlg()) {
				if( isDayReservationImpossible( dto , date , startTime , endTime ) ) {
					return false;
				}
			} else { // 曜日でチェック
				// 曜日が異なる場合は予約可能とする
				if ( Integer.parseInt(dto.getHuhWeekCd()) != cal.get(Calendar.DAY_OF_WEEK) ) {
					continue;
				}
				// 毎週
				if (dto.getHuhEveryWeekFlg()) {
					if( isReservationImpossibleAttendanceItem( dto , date , startTime , endTime) ) {
						return false;
					}
				} else {
					// 曜日指定でのチェック
					if( isWeekReservationImpossible( dto , date , startTime , endTime ) ) {
						return false;
					}
				}
			}
		}
		return true;
	}

	/**
	 * 日付単位有効かチェックする
	 * ※予約不可時間のチェックは別関数で行っているため実施しない
	 * @param srcDate
	 * @param destDate
	 * @return
	 *    false : 予約可能
	 *    true  : 予約不可
	 */
	private boolean isDayReservationImpossible( HaUserHolidayTimeDto dto , Timestamp resevationDate , Timestamp startTime , Timestamp endTime  ) {
		// 特定日付の日付チェック
		if( !isSameDay( dto.getHuhDay() , resevationDate ) ) {
			return false;
		}

		// 休憩／折衝・その他時間をチェックする
		if( isReservationImpossibleAttendanceItem( dto , resevationDate , startTime , endTime) ) {
			return true;
		}
		return false;
	}

	/**
	 * 曜日指定(週指定)でのシフトでの予約の可否をチェックする
	 * @param dto
	 * @param resevationDate
	 * @param startTime
	 * @param endTime
	 * @return
	 *   true  : 予約不可
	 *   false : 予約可能
	 */
	private boolean isWeekReservationImpossible( HaUserHolidayTimeDto dto , Timestamp resevationDate , Timestamp startTime , Timestamp endTime  ) {
		Calendar cal = Calendar.getInstance();
		cal.setTimeInMillis(resevationDate.getTime());
		if( ( isChackDayOfWeekInMonth( dto.getHuhFirstWeekFlg()  , cal , 1) ) ||
		    ( isChackDayOfWeekInMonth( dto.getHuhSecondWeekFlg() , cal , 2) ) ||
		    ( isChackDayOfWeekInMonth( dto.getHuhThirdWeekFlg()  , cal , 3) ) ||
		    ( isChackDayOfWeekInMonth( dto.getHuhFourthWeekFlg() , cal , 4) ) ||
		    ( isChackDayOfWeekInMonth( dto.getHuhFifthWeekFlg()  , cal , 5) ) ) {
			if( isReservationImpossibleAttendanceItem( dto , resevationDate , startTime , endTime) ) {
				return true;
			}
		}
		return false;
	}

	/**
	 *  勤怠管理用追加項目
	 *  (休憩時間／折衝・その他)の時間にて予約可否をチェックする
	 *  @return
	 *    true : 予約不可 false：予約可
	 */
	private boolean isReservationImpossibleAttendanceItem( HaUserHolidayTimeDto dto , Timestamp resevationDate , Timestamp startTime , Timestamp endTime ) {
		// 休憩時間をチェックする
		if( isRestTimeScopeOverlap( dto , resevationDate , startTime , endTime  ) ) {
			return true;
		}
		//休憩時間2をチェックする
		if( isRestTime2ScopeOverlap( dto , resevationDate , startTime , endTime  ) ) {
			return true;
		}
		//休憩時間3をチェックする
		if( isRestTime3ScopeOverlap( dto , resevationDate , startTime , endTime  ) ) {
			return true;
		}
		// 折衝・その他時間をチェックする
		if( isOtherTimeScopeOverlap( dto , resevationDate , startTime , endTime  ) ) {
			return true;
		}
		return false;
	}

	/**
	 * 予約時間が休憩時間にかぶっているかチェックする
	 * @param dto
	 * @param resevationDate
	 * @param targetStartTime
	 * @param targetEndTime
	 * @return
	 */
	private boolean isRestTimeScopeOverlap( HaUserHolidayTimeDto dto , Timestamp resevationDate , Timestamp targetStartTime, Timestamp targetEndTime  ) {

		return isTimeScopeOverlapForNextDayByDay( resevationDate ,
													dto.getHuhRestStartTime() ,
													dto.getHuhRestStartTimeNextDayFlg() ,
													dto.getHuhRestEndTime() ,
													dto.getHuhRestEndTimeNextDayFlg() ,
													targetStartTime , targetEndTime );
	}

	/**
	 * 予約時間が休憩時間にかぶっているかチェックする2
	 * @param dto
	 * @param resevationDate
	 * @param targetStartTime
	 * @param targetEndTime
	 * @return
	 */
	private boolean isRestTime2ScopeOverlap( HaUserHolidayTimeDto dto , Timestamp resevationDate , Timestamp targetStartTime, Timestamp targetEndTime  ) {

		return isTimeScopeOverlapForNextDayByDay( resevationDate ,
													dto.getHuhRestStartTime2() ,
													dto.isHuhRestStartTime2nextDayFlag() ,
													dto.getHuhRestEndTime2() ,
													dto.isHuhRestEndTime2nextDayFlag() ,
													targetStartTime , targetEndTime );
	}

	/**
	 * 予約時間が休憩時間にかぶっているかチェックする3
	 * @param dto
	 * @param resevationDate
	 * @param targetStartTime
	 * @param targetEndTime
	 * @return
	 */
	private boolean isRestTime3ScopeOverlap( HaUserHolidayTimeDto dto , Timestamp resevationDate , Timestamp targetStartTime, Timestamp targetEndTime  ) {

		return isTimeScopeOverlapForNextDayByDay( resevationDate ,
													dto.getHuhRestStartTime3() ,
													dto.isHuhRestStartTime3nextDayFlag() ,
													dto.getHuhRestEndTime3() ,
													dto.isHuhRestEndTime3nextDayFlag() ,
													targetStartTime , targetEndTime );
	}

	/**
	 * 折衝・その他時間をチェックする
	 * @param dto
	 * @param resevationDate
	 * @param targetStartTime
	 * @param targetEndTime
	 * @return
	 */
	private boolean isOtherTimeScopeOverlap( HaUserHolidayTimeDto dto , Timestamp resevationDate , Timestamp targetStartTime, Timestamp targetEndTime  ) {
		return isTimeScopeOverlapForNextDayByDay( resevationDate ,
													dto.getHuhOtherStartTime() ,
													dto.getHuhOtherStartTimeNextDayFlg() ,
													dto.getHuhOtherEndTime() ,
													dto.getHuhOtherEndTimeNextDayFlg() ,
													targetStartTime , targetEndTime );
	}

	/**
	 * 同一日付かチェックする
	 * @param srcDate
	 * @param destDate
	 * @return
	 */
	private boolean isSameDay( Timestamp srcDate , Timestamp destDate ) {
		String srcDateStr  = GrDate.timestampToStr(srcDate, HmConst.FORMAT_YYYYMMDD);
		String destDateStr =GrDate.timestampToStr(destDate, HmConst.FORMAT_YYYYMMDD);
		return srcDateStr.equals(destDateStr);
	}

	/**
	 * 週単位でチェックを行うか判断する
	 * @param checkFlg
	 * @param cal
	 * @return
	 *    true  : チェックする
	 *    false : チェックしない
	 */
	private boolean isChackDayOfWeekInMonth( boolean checkFlg , Calendar cal , int weekIndex ) {
		if( !checkFlg ) {
			return false;
		}
		return ( cal.get(Calendar.DAY_OF_WEEK_IN_MONTH) == weekIndex );
	}

	/**
	 * 入力値有効であるかチェックする
	 * @param targetStartTime
	 * @param targetEndTime
	 * @return
	 */
	private boolean isTimeEnable( Timestamp targetStartTime , Timestamp targetEndTime ) {
		if( null == targetStartTime || null == targetEndTime )  {
			return false;
		}
		return true;
	}

	/**
	 * 対象時間帯が範囲内で（部分的にでも）被っているか判定する
	 * ( 日付拡張(日跨ぎ) 日付指定用 )
	 * @param startTime
	 * @param endTime
	 * @param targetStartTime
	 * @param targetEndTime
	 * @return
	 *    true  : 指定時間対象時間内である
	 *    false : 指定時間対象時間外である
	 */
	private boolean isTimeScopeOverlapForNextDayByDay( Timestamp day ,
													   Timestamp startTime, boolean isStartTimeNextDay ,
												  	   Timestamp endTime  ,  boolean isEndTimeNextDay  ,
												  	   Timestamp targetStartTime, Timestamp targetEndTime) {

		// 対象時刻が入力されているか？
		if( !isTimeEnable( startTime , endTime ) ) {
			return false;
		}

		Timestamp checkStartTime = combineNextDayTime( day , startTime , isStartTimeNextDay);
		Timestamp checkEndTime   = combineNextDayTime( day , endTime   , isEndTimeNextDay );

    	String sStartTime = GrDate.timestampToStr(checkStartTime, FORMAT_YYYYMMDDHHMM);
    	String sEndTime = GrDate.timestampToStr(checkEndTime, FORMAT_YYYYMMDDHHMM);
    	String sTargetStartTime = GrDate.timestampToStr(targetStartTime, FORMAT_YYYYMMDDHHMM);
    	String sTargetEndTime = GrDate.timestampToStr(targetEndTime, FORMAT_YYYYMMDDHHMM);

    	// 開始時間がターゲット開始時間内
    	if (sStartTime.compareTo(sTargetEndTime) < 0) {
    		// 終了時間がターゲット終了時間内
    		if(sEndTime.compareTo(sTargetStartTime) > 0) {
    			return true;
    		}
    	}
		return false;
	}

	/**
	 * 対象日付、指定時間、翌日フラグからTimestampを生成する
	 * @param date
	 * @param time
	 * @param isNextDay
	 * @return
	 */
	private Timestamp combineNextDayTime( Timestamp date , Timestamp time , boolean isNextDay ) {
		Timestamp dateTime  = GrDate.combineDateTime(date, time, "SECOND");
		if( isNextDay ) {
			return GrDate.addDate(dateTime, 1); //1日追加日付を返す
		} else {
			return dateTime;
		}
	}

	/**
	 * 勤怠管理が有効か判断する
	 * @param companyCd
	 * @return
	 */
	public boolean isHaUserAttendanceEnable( int companyCd ) {
		KounyuServiceDto dto = this.kounyuServiceDao.selectById(companyCd, HmConst.SERVICE_CAT_CD_HA_USER_ATTENDANCE_CNT);
		return ( dto != null);
	}

	/**
	 * ヘルプを含むスタッフの一覧を返す
	 * 対象商品が対応できないスタッフは含めない
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsIdList
	 * @param calCdtStTime
	 * @param calCdtEdTime
	 * @param liveMembersFlg
	 *
	 * @return
	 * @throws ParseException
	 */
	public List<HansokuUserDto> getHansokuUserAndHelp(Integer companyCd, Integer officeCd, List<String> goodsIdList, Calendar calCdtStTime, Calendar calCdtEdTime, boolean liveMembersFlg ) throws ParseException {

		if (goodsIdList != null && goodsIdList.size() == 0) {
			goodsIdList = null;
		}

		// 指定オフィスの販促ユーザを取得する
		List<HansokuUserDto> hansokuUserDtoList = this.hansokuUserDao.selectByOfficeCdForExclusiveCheck(companyCd, officeCd, goodsIdList, liveMembersFlg);
		Date startDate = GrDate.timestampToDate(GrDate.calendarToTimestamp(calCdtStTime));
		Date endDate = GrDate.timestampToDate(GrDate.calendarToTimestamp(calCdtStTime));
		// ヘルプ担当スタッフを取得する
		List<HansokuUserDto> lstHelpStaff = this.hansokuUserDao.selectHelpUserContainHideUser(
				companyCd, officeCd, goodsIdList, startDate, endDate, liveMembersFlg);
		for (HansokuUserDto helpStaff : lstHelpStaff) {
			String userId = helpStaff.getHaUserId();

			// 重複する場合は追加しない
			if (isSameStaff(userId, hansokuUserDtoList)) continue;

//			// ヘルプ日が休日の場合は追加しない
//			List<HaUserHelpDto> lstHelpUser = this.haUserHelpDao.selectListByHelpDateTerm(
//					companyCd, officeCd, userId, startDate, endDate);
//			boolean blAllHoliday = true;
//			for(HaUserHelpDto helpDto : lstHelpUser) {
//				// 所属店舗を取得する
//				OfficeDto officeDto = officeDao.selectByUserId(companyCd, userId);
//				if(null == officeDto) break;
//
//				// 休日でない場合はループを抜ける
//				if(this.isNotImpossibleReserveDate(
//						companyCd, officeDto.getOfficeCd(), userId, helpDto.getHelpDate())) {
//					blAllHoliday = false;
//					break;
//				}
//			}
//			if(blAllHoliday) continue;
			// 追加
			hansokuUserDtoList.add(helpStaff);
		}

		return hansokuUserDtoList;
	}

	/**
	 * リストの中に同じユーザIDのスタッフがいるか判断する
	 * @param haUserId 販促ユーザID
	 * @param lstHansokuUser 販促ユーザリスト
	 * @return
	 */
	private boolean isSameStaff(String haUserId, List<HansokuUserDto> lstHansokuUser) {
		if(null == haUserId || "".equals(haUserId)) return true;
		for(HansokuUserDto dtoHansokuUser : lstHansokuUser) {
			if(dtoHansokuUser.getHaUserId().equals(haUserId)) return true;
		}
		return false;
	}

	/**
	 * 担当者が他店へヘルプ中、またはヘルプユーザで予約不可ならばfalse
	 *
	 * @param lstOtherHelpUser
	 * @param tmStart
	 * @param tmEnd
	 * @param isHelpUser
	 * @param lstHelpUser
	 * @param reservationDate
	 * @return
	 */
	public boolean helpStaffCheck(List<HaUserHelpDto> lstOtherHelpUser,
			Timestamp tmStart, Timestamp tmEnd, boolean isHelpUser, List<HaUserHelpDto> lstHelpUser, Timestamp reservationDate) {

		Timestamp tmHelpStartTime = null;
		Timestamp tmHelpEndTime = null;

		// 担当者が他店へヘルプ中か確認する
		boolean blOtherOfficeHelp = false;
		for(HaUserHelpDto otherHelpDto : lstOtherHelpUser) {
			tmHelpStartTime = otherHelpDto.getHelpStartTime();
			tmHelpEndTime = otherHelpDto.getHelpEndTime();

			// 移動時間設定がされているとき
			if(null != otherHelpDto.getTransitMinutes()) {
				// ヘルプ開始時間
				tmHelpStartTime = GrDate.addMinuteTimestamp(
					      tmHelpStartTime
						, otherHelpDto.getTransitMinutes() * -1);
				// ヘルプ終了時間
				tmHelpEndTime = GrDate.addMinuteTimestamp(
					      tmHelpEndTime
						, otherHelpDto.getTransitMinutes());
			}

			if(this.isTimeScopeOverlap(
					  tmHelpStartTime
					, tmHelpEndTime
					, tmStart
					, tmEnd)) {
				// ヘルプ時間に該当
				blOtherOfficeHelp = true;
				break;
			}
		}

		// 他店舗へヘルプ中
		if(blOtherOfficeHelp) {
			// 担当者の予約不可時間に該当する場合
			//timeTable.setReservStatusNotTimeStaff();
			return false;
		}

		// ヘルプユーザで予約可能であるときチェック
		if(!blOtherOfficeHelp && isHelpUser) {

			boolean blChkHelpOk = false;
			for(HaUserHelpDto helpUserDto : lstHelpUser) {
				// ヘルプ担当者である場合、担当時間をチェックする
				if(this.isTimeScope(
						  helpUserDto.getHelpStartTime()
						, helpUserDto.getHelpEndTime()
						, tmStart
						, tmEnd
						, reservationDate)) {
					// ヘルプ時間内
					blChkHelpOk = true;
					break;
				}
			}
			if(!blChkHelpOk) {
				// 担当者の予約不可時間に該当する場合
				//timeTable.setReservStatusNotTimeStaff();
				return false;
			}
		}

		return true;
	}
}
