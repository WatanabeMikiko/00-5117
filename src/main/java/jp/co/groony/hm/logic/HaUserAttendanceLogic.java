/**
 *
 */
package jp.co.groony.hm.logic;

import java.sql.Timestamp;
import java.util.Calendar;

import jp.co.groony.hm.dto.HaUserAttendanceByDayDto;
import jp.co.groony.hm.dto.HaUserAttendanceDto;
import jp.co.groony.util.GrDate;

/**
 * 勤怠管理用ロジック
 * @author m.kayahara
 */
public class HaUserAttendanceLogic {

	/**
	 * 稼動時間を算出する(分)
	 * @param dto
	 * @return
	 */
	public static Integer calcWorkTime( HaUserAttendanceDto dto )
	{
		return calcWorkTimeInternal(dto);
	}

	/**
	 * 休憩時間を算出する(分)
	 * @param dto
	 * @return
	 */
	public static Integer calcRestTime( HaUserAttendanceDto dto ) {
		return calcRestTimeHourAndMinitusInternal(dto);
	}

	/**
	 * 折衝・その他時間を算出する(分)
	 * @param dto
	 * @return
	 */
	public static Integer calcOtherTime( HaUserAttendanceDto dto ) {
		if( null == dto ) {
			return null;
		}
		if( null == dto.getOtherStartTime() ||
			null == dto.getOtherEndTime() ) {
				return null;
		}
		// 桁落ちする場合があったためTimestampeで処理させないように修正
		//return getDifferenceTime( dto.getOtherEndTime() , dto.getOtherStartTime() );
		return getDifferenceTime( dto.getOtherEndTimeHour() , dto.getOtherEndTimeMinitus() , dto.getOtherStartTimeHour() , dto.getOtherStartTimeMinitus() );

	}

	/**
	 * 残業時間を算出する(分)
	 * shiftStartTime(00:00)～shiftEndTime(00:00)は<br>
	 * シフト時間未設定として残業時間を算出しないを返す<br>
	 * 実働時間 - シフト時間(実働時間が休憩時間を含めているためシフト表の休憩時間を2重で減算させない)で算出する<br>
	 * @param attendanceDto 勤務表の稼動時間算出
	 * @param shiftStartTime シフト表の開始時間
	 * @param shiftEndTime   シフト表の終了時間
	 *
	 * @return
	 */
	public static Integer calcOverWorkTime( HaUserAttendanceDto attendanceDto , Timestamp shiftStartTime , Timestamp shiftEndTime,
			Timestamp restStartTime , Timestamp restEndTime  ){

		if( null == attendanceDto  ) {
			return null;
		}
		if(  null == shiftStartTime || null == shiftEndTime ) {
			return null;
		}

		final String unsetTimeStr = "00:00";
		if( unsetTimeStr.equals(GrDate.timestampToStr(shiftStartTime, "HH:mm") ) &&
			unsetTimeStr.equals(GrDate.timestampToStr(shiftEndTime, "HH:mm") ) ) {
			return null;
		}
		Integer workTime  = calcWorkTimeInternal( attendanceDto );
		Integer shiftWorkTime = getDifferenceTime( shiftEndTime, shiftStartTime );
		Integer restTime = getDifferenceTime( restEndTime, restStartTime );

		if(null == workTime || null == shiftWorkTime) {
			return null;
		}
		if( null == restTime ) {
			restTime = 0;
		}

		// 残業時間がシフト時間未満の場合は残業無しとする。
		if( ( workTime - (shiftWorkTime - restTime) ) < 0) {
			return 0;
		}
		return workTime - (shiftWorkTime - restTime);
	}

	/**
	 * 分をHH:mmの文字列へ変換する
	 * ※HHは24時間を超えて表示可能
	 * @param minutes
	 * @return
	 */
	public static String convertMinutesToTimeStr( Integer minutes ) {
		if( null == minutes ) {
			return null;
		}
		boolean minus = minutes < 0;
		if(minus)minutes *= -1;
		int hour = getMinutesToHourInternal(minutes);
		int min = getMinutesInternal(minutes);

		StringBuilder sb = new StringBuilder();
		if(minus)sb.append("-");
		sb.append(hour);
		sb.append(":");
		sb.append(String.format("%1$02d", min));

		return sb.toString();
	}

	/**
	 * 分をHH時間mm分の文字列へ変換する
	 * @param minutes
	 * @return
	 */
	public static String convertMinutesToTimeStrJP( Integer minutes ) {
		if( null == minutes ) {
			return null;
		}
		int hour = getMinutesToHourInternal(minutes);
		int min  = getMinutesInternal(minutes);

		StringBuilder sb = new StringBuilder();
		sb.append(hour);
		sb.append("時間");
		sb.append(String.format("%1$02d", min));
		sb.append("分");
		return sb.toString();
	}

	/**
	 * 第１引数から第２引数を比較し差分からHH:mmへ変換する
	 * (24時間越え対応)
	 * @param srcDate
	 * @param destData
	 * @return
	 */
	public static String convertTimeToStrOverDay( Timestamp srcDate , Timestamp destDate ) {
		if( ( null == srcDate ) || ( null == destDate ) ) {
			return GrDate.timestampToStr( srcDate, "HH:mm");
		}

		// 日を跨ぐことは無し
		if( 0 == getDiffrenceDayInternal( srcDate, destDate ) )  {
			return GrDate.timestampToStr( srcDate, "HH:mm");
		}

		// 日付を跨いだ場合 オフセット値(24時間) 加算して表示する
		final Integer DAY_OFFSET = 24;
		int hourOffset = getDiffrenceDayInternal(srcDate , destDate) * DAY_OFFSET;

		Calendar cal = Calendar.getInstance();
		cal.clear();
		cal.setTime(srcDate);

		StringBuilder sb = new StringBuilder();
		int hour = cal.get(Calendar.HOUR_OF_DAY) + hourOffset;
		sb.append( String.format("%1$02d", hour));
		sb.append(":");
		sb.append( String.format("%1$02d" , cal.get(Calendar.MINUTE) ) );
		return sb.toString();
	}

	/**
	 * 勤怠日付を算出する
	 * 24時間を越えた場合baseDateに日付を加算して値として日付を生成する
	 * @param baseDate
	 * @param hour
	 * @param minitus
	 * @return
	 */
	public static Timestamp conbineAttendanceTimeToDate( Timestamp baseDate , int hour , int minitus ) {
		return conbineAttendanceTimeToDateInternal( baseDate , hour , minitus );
	}

	// HH:mmの文字列用
	public static Timestamp conbineAttendanceTimeToDate( Timestamp baseDate , String dateHHmmStr ) {

		if( null == dateHHmmStr || dateHHmmStr.isEmpty() ) {
			return null;
		}
		if( !dateHHmmStr.contains(":") ) {
			return null;
		}

		//文字列を時間と分に分割する
		String[] strList = dateHHmmStr.split(":");
		if( 2 != strList.length ) {
			// Parseしたが文字列として不正
			return null;
		}
		return conbineAttendanceTimeToDateInternal( baseDate , Integer.parseInt(strList[0]) , Integer.parseInt(strList[1]) );

	}

	/**
	 * 分から時間を取得する
	 * 端数(分)は切り捨て
	 * @param minutes
	 * @return
	 */
	public static Integer getMinutesToHour( Integer minutes ) {
		return getMinutesToHourInternal(minutes);
	}

	/**
	 * 時間を切り捨てた分を取得する
	 * @param minutes
	 * @return
	 */
	public static Integer getMinutes( Integer minutes ) {
		return getMinutesInternal(minutes);
	}

	/**
	 * Internal
	 * 分から時間を取得する
	 * 端数(分)は切り捨て
	 * @param minutes
	 * @return
	 */
	public static Integer getMinutesToHourInternal( Integer minutes ) {
		if( null == minutes) {
			return 0;
		}
		return minutes / 60;
	}

	/**
	 * Internal
	 * 勤怠日付を算出する
	 * 24時間を越えた場合baseDateに日付を加算して値として日付を生成する
	 * @param baseDate
	 * @param hour
	 * @param minitus
	 * @return
	 */
	public static Timestamp conbineAttendanceTimeToDateInternal( Timestamp baseDate , int hour , int minitus ) {
		final int DAY_OVER_HOUR = 24;
		Timestamp tmpDate = GrDate.rdownTimestamp(baseDate, "HOUR");
		int  tmpHour = hour;
		if( DAY_OVER_HOUR <= hour ) {
			tmpDate = GrDate.addDate(tmpDate, 1); // 翌日に設定する
			tmpHour = tmpHour - DAY_OVER_HOUR;
		}
		tmpDate = GrDate.addHourTimestamp(tmpDate, tmpHour);
		tmpDate = GrDate.addMinuteTimestamp(tmpDate, minitus);
		return tmpDate;
	}

	/**
	 * 比較元と比較先の日付を比較、日数の差分を求める
	 * @param srcDate
	 * @param destDate
	 * @return
	 *   差分の日数
	 */
	public static int getDiffrenceDay( Timestamp srcDate , Timestamp destDate ) {
		return getDiffrenceDayInternal( srcDate , destDate );
	}


	/**
	 * 勤怠開始時間から勤怠終了時間の差分を取得する
	 * Timestamp版(※GrDateの算出にて桁落ちしたため未使用)
	 * @param dto
	 * @return
	 */
	private static Integer calcWorkStartTimeToEndTimeInternal( HaUserAttendanceDto dto ) {
		if( null == dto ) {
			return null;
		}
		if( null == dto.getWorkStartTime() ||
			null == dto.getWorkEndTime() ) {
				return null;
		}
		return getDifferenceTime( dto.getWorkEndTime() , dto.getWorkStartTime() );
	}

	/**
	 * 勤怠開始時間から勤怠終了時間の差分を取得する
	 * Integer版
	 * @param dto
	 * @return
	 */
	private static Integer calcWorkStartTimeToEndTimeHourAndMinitusInternal( HaUserAttendanceDto dto ) {
		if( null == dto ) {
			return null;
		}
		if( null == dto.getWorkStartTimeHour() ||
			null == dto.getWorkStartTimeMinitus() ||
			null == dto.getWorkEndTimeHour() ||
			null == dto.getWorkEndTimeMinitus() ) {
					return null;
		}
		return getDifferenceTime( dto.getWorkEndTimeHour() , dto.getWorkEndTimeMinitus() , dto.getWorkStartTimeHour() , dto.getWorkStartTimeMinitus()  );
	}

	/**
	 * Internal
	 * 稼動時間を算出する(分)
	 * @param dto
	 * @return
	 */
	private static Integer calcWorkTimeInternal( HaUserAttendanceDto dto ) {
		if( null == dto ) {
			return null;
		}

		Integer workTmpTime = calcWorkStartTimeToEndTimeHourAndMinitusInternal(dto);
		Integer restTime    = calcRestTimeHourAndMinitusInternal(dto);

		if( null == workTmpTime )  {
			return null;
		}

		// 休憩時間が打刻されていない場合、休憩時間を0として扱う
		if( null == restTime ) {
			restTime = 0;
		}

		if( ( workTmpTime - restTime ) < 0 ) {
			return null;
		}
		return workTmpTime - restTime;
	}

	/**
	 * Internal
	 * 休憩時間を算出する
	 * Timestamp版(※GrDateの算出にて桁落ちしたため未使用)
	 * @param dto
	 * @return
	 */
	private static Integer calcRestTimeInternal( HaUserAttendanceDto dto ) {
		if( null == dto ) {
			return null;
		}
		if( null == dto.getRestStartTime() ||
			null == dto.getRestEndTime() ) {
			return null;
		}
		return getDifferenceTime( dto.getRestEndTime() , dto.getRestStartTime() );
	}

	/**
	 * Internal
	 * 休憩時間を算出する
	 * Integer版
	 * @param dto
	 * @return
	 */
	private static Integer calcRestTimeHourAndMinitusInternal( HaUserAttendanceDto dto ) {
		if( null == dto ) {
			return null;
		}
		if( null == dto.getRestStartTimeHour() ||
			null == dto.getRestStartTimeMinitus() ||
			null == dto.getRestEndTimeHour() ||
			null == dto.getRestEndTimeMinitus() ) {
					return null;
		}
		return getDifferenceTime(  dto.getRestEndTimeHour() , dto.getRestEndTimeMinitus() , dto.getRestStartTimeHour() , dto.getRestStartTimeMinitus()  );
	}

	/**
	 * Internal
	 * 時間の差分を算出する(分)
	 * @param srcTime   差分算出元時間
	 * @param destTime  差分算出対象時間
	 * @return
	 *     null : 差分がない／比較結果がマイナス値
	 *     not null : 分
	 */
	public static Integer getDifferenceTime( Timestamp srcTime , Timestamp destTime )
	{
		if( (  null == srcTime  ) || ( null == destTime ) ) {
			return null;
		}

		if (srcTime.compareTo(destTime) < 0) {
			return GrDate.differenceMinutes(GrDate.addDate(srcTime, 1) , destTime);
		}

		long srcMinutue  = GrDate.timestampToMinute(srcTime);
		long destMinutus = GrDate.timestampToMinute(destTime);

		return (int)(srcMinutue - destMinutus);
	}

	/**
	 * Internal
	 * 時間の差分を算出する(分)
	 * Timestampからの計算での桁落ち対応
	 * @param srcHour
	 * @param srcMinitus
	 * @param destHour
	 * @param destMinitus
	 * @return
	 *     null : 差分がない／比較結果がマイナス値
	 *     not null : Date
	 */
	private static Integer getDifferenceTime( Integer srcHour , Integer srcMinitus , Integer destHour , Integer destMinitus )
	{
		if( ( null == srcHour ) || ( null == srcMinitus ) || ( null == destHour ) || ( null == destMinitus ) ) {
			return null;
		}

		// 時間を分に変換してMinitusに加算する
		srcMinitus += srcHour * 60;
		destMinitus += destHour * 60;

		if(0 >= srcMinitus - destMinitus ) {
			return null;
		}
		return srcMinitus - destMinitus;
	}

	/**
	 * Internal
	 * 時間を切り捨てた分を取得する
	 * @param minutes
	 * @return
	 */
	private static Integer getMinutesInternal( Integer minutes ) {
		if( null == minutes) {
			return 0;
		}
		return minutes % 60;
	}

	/**
	 * 比較元と比較先の日付を比較、日数の差分を求める
	 * @param srcDate
	 * @param destDate
	 * @return
	 */
	private static int getDiffrenceDayInternal( Timestamp srcDate , Timestamp destDate ) {
		Timestamp tmpSrcDate  = GrDate.rdownTimestamp(srcDate , "HOUR");
		Timestamp tmpDestDate = GrDate.rdownTimestamp(destDate, "HOUR");

		long srcMinutue  = GrDate.timestampToMinute(tmpSrcDate);
		long destMinutus = GrDate.timestampToMinute(tmpDestDate);
		long diffMin = srcMinutue -  destMinutus;

		return (int)(diffMin / 1440); // 24時間 * 60分

	}

	//スプレッド add 20210118 start
	/**
	 *
	 * @param time
	 * @return
	 */
	public static Integer getDisplayTime(Integer time) {
		if(time == null) {
			return 0;
		}

		return time;
	}
	//スプレッド add 20210118 end

	//スプレッド add 20210127 start
	/**
	 * 稼動時間を算出する(分)
	 * @param dto
	 * @return
	 */
	public static Integer calcWorkTime( HaUserAttendanceByDayDto dto )
	{
		return calcWorkTimeInternal(dto);
	}

	/**
	 * 休憩時間を算出する(分)
	 * @param dto
	 * @return
	 */
	public static Integer calcRestTime1( HaUserAttendanceByDayDto dto ) {
		return calcRestTime1HourAndMinitusInternal(dto);
	}

	/**
	 * 休憩時間を算出する(分)
	 * @param dto
	 * @return
	 */
	public static Integer calcRestTime2( HaUserAttendanceByDayDto dto ) {
		return calcRestTime2HourAndMinitusInternal(dto);
	}

	/**
	 * 休憩時間を算出する(分)
	 * @param dto
	 * @return
	 */
	public static Integer calcRestTime3( HaUserAttendanceByDayDto dto ) {
		return calcRestTime3HourAndMinitusInternal(dto);
	}

	/**
	 * 折衝・その他時間を算出する(分)
	 * @param dto
	 * @return
	 */
	public static Integer calcOtherTime( HaUserAttendanceByDayDto dto ) {
		if( null == dto ) {
			return null;
		}
		if( null == dto.getOtherTimeStartTime() ||
			null == dto.getOtherTimeEndTime() ) {
				return null;
		}
		// 桁落ちする場合があったためTimestampeで処理させないように修正
		//return getDifferenceTime( dto.getOtherEndTime() , dto.getOtherStartTime() );
		return getDifferenceTime( dto.getOtherTimeEndHours() , dto.getOtherTimeEndMinutes() , dto.getOtherTimeStartHours() , dto.getOtherTimeStartMinutes() );

	}

	private static Integer calcWorkTimeInternal( HaUserAttendanceByDayDto dto ) {
		if( null == dto ) {
			return null;
		}

		Integer workTmpTime = calcWorkStartTimeToEndTimeHourAndMinitusInternal(dto);
		Integer restTime1    = calcRestTime1HourAndMinitusInternal(dto);
		Integer restTime2    = calcRestTime2HourAndMinitusInternal(dto);
		Integer restTime3    = calcRestTime3HourAndMinitusInternal(dto);

		if( null == workTmpTime )  {
			return null;
		}

		// 休憩時間が打刻されていない場合、休憩時間を0として扱う
		if( null == restTime1 ) {
			restTime1 = 0;
		}

		if( null == restTime2 ) {
			restTime2 = 0;
		}

		if( null == restTime3 ) {
			restTime3 = 0;
		}
		if( ( workTmpTime - (restTime1 + restTime2 + restTime3) ) < 0 ) {
			return null;
		}
		return workTmpTime - (restTime1 + restTime2 + restTime3) ;
	}

	/**
	 * 勤怠開始時間から勤怠終了時間の差分を取得する
	 * Integer版
	 * @param dto
	 * @return
	 */
	private static Integer calcWorkStartTimeToEndTimeHourAndMinitusInternal( HaUserAttendanceByDayDto dto ) {
		if( null == dto ) {
			return null;
		}
		if( null == dto.getWorkStartTimeStampingHours() ||
			null == dto.getWorkStartTimeStampingMinutes() ||
			null == dto.getWorkEndTimeStampingHours() ||
			null == dto.getWorkEndTimeStampingMinutes() ) {
					return null;
		}
		return getDifferenceTime( dto.getWorkEndTimeStampingHours() , dto.getWorkEndTimeStampingMinutes() , dto.getWorkStartTimeStampingHours() , dto.getWorkStartTimeStampingMinutes()  );
	}

	/**
	 * Internal
	 * 休憩時間を算出する
	 * Integer版
	 * @param dto
	 * @return
	 */
	private static Integer calcRestTime1HourAndMinitusInternal( HaUserAttendanceByDayDto dto ) {
		if( null == dto ) {
			return null;
		}
		if( null == dto.getRestTime1StartHours() ||
			null == dto.getRestTime1StartMinutes() ||
			null == dto.getRestTime1EndHours() ||
			null == dto.getRestTime1EndMinutes() ) {
					return null;
		}
		return getDifferenceTime(  dto.getRestTime1EndHours() , dto.getRestTime1EndMinutes() , dto.getRestTime1StartHours() , dto.getRestTime1StartMinutes()  );
	}

	/**
	 * Internal
	 * 休憩時間を算出する
	 * Integer版
	 * @param dto
	 * @return
	 */
	private static Integer calcRestTime2HourAndMinitusInternal( HaUserAttendanceByDayDto dto ) {
		if( null == dto ) {
			return null;
		}
		if( null == dto.getRestTime2StartHours() ||
			null == dto.getRestTime2StartMinutes() ||
			null == dto.getRestTime2EndHours() ||
			null == dto.getRestTime2EndMinutes() ) {
					return null;
		}
		return getDifferenceTime(  dto.getRestTime2EndHours() , dto.getRestTime2EndMinutes() , dto.getRestTime2StartHours() , dto.getRestTime2StartMinutes()  );
	}

	/**
	 * Internal
	 * 休憩時間を算出する
	 * Integer版
	 * @param dto
	 * @return
	 */
	private static Integer calcRestTime3HourAndMinitusInternal( HaUserAttendanceByDayDto dto ) {
		if( null == dto ) {
			return null;
		}
		if( null == dto.getRestTime3StartHours() ||
			null == dto.getRestTime3StartMinutes() ||
			null == dto.getRestTime3EndHours() ||
			null == dto.getRestTime3EndMinutes() ) {
					return null;
		}
		return getDifferenceTime(  dto.getRestTime3EndHours() , dto.getRestTime3EndMinutes() , dto.getRestTime3StartHours() , dto.getRestTime3StartMinutes()  );
	}

	/**
	 * 残業時間を算出する(分)
	 * shiftStartTime(00:00)～shiftEndTime(00:00)は<br>
	 * シフト時間未設定として残業時間を算出しないを返す<br>
	 * 実働時間 - シフト時間(実働時間が休憩時間を含めているためシフト表の休憩時間を2重で減算させない)で算出する<br>
	 * @param attendanceDto 勤務表の稼動時間算出
	 * @param shiftStartTime シフト表の開始時間
	 * @param shiftEndTime   シフト表の終了時間
	 *
	 * @return
	 */
	public static Integer calcOverWorkTime( HaUserAttendanceByDayDto attendanceDto , Timestamp shiftStartTime , Timestamp shiftEndTime,
			Integer totalRestTime){

		if( null == attendanceDto  ) {
			return null;
		}
		if(  null == shiftStartTime || null == shiftEndTime ) {
			return null;
		}

		final String unsetTimeStr = "00:00";
		if( unsetTimeStr.equals(GrDate.timestampToStr(shiftStartTime, "HH:mm") ) &&
			unsetTimeStr.equals(GrDate.timestampToStr(shiftEndTime, "HH:mm") ) ) {
			return null;
		}
		Integer workTime  = calcWorkTimeInternal( attendanceDto );
		Integer shiftWorkTime = getDifferenceTime( shiftEndTime, shiftStartTime );


		if(null == workTime || null == shiftWorkTime) {
			return null;
		}
		if( null == totalRestTime ) {
			totalRestTime = 0;
		}

		// 残業時間がシフト時間未満の場合は残業無しとする。
		if( ( workTime - (shiftWorkTime - totalRestTime) ) < 0) {
			return 0;
		}
		return workTime - (shiftWorkTime - totalRestTime);
	}

	/**
	 * 分をHH:mmの文字列へ変換する
	 * ※HHは24時間を超えて表示可能
	 * @param minutes
	 * @return
	 */
	public static String convertToTimeStr(Integer hours, Integer minutes ) {
		if( null == minutes || null == hours) {
			return null;
		}

		StringBuilder sb = new StringBuilder();
		sb.append(hours);
		sb.append(":");
		sb.append(String.format("%1$02d", minutes));
		return sb.toString();
	}
	//スプレッド add 20210127 end
}
