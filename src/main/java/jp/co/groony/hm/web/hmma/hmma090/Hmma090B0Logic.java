package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ShiftColorMapDao;
import jp.co.groony.hm.dao.ShiftPatternDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.ShiftColorMapDto;
import jp.co.groony.hm.dto.ShiftPatternDto;
import jp.co.groony.util.GrDate;

/**
 * シフトパターン設定 ロジック
 *
 * @author a.satou
 */
public class Hmma090B0Logic extends Hmma090Logic {

	// /*----------------------------------------------*/
	// /* メンバ変数 */
	// /*----------------------------------------------*/

	/**
	 * シフトパターンDAO
	 */
	public ShiftPatternDao shiftPatternDao;

	/**
	 * シフトパターン色マップDAO
	 */
	public ShiftColorMapDao shiftColorMapDao;

//	/**
//	 * 定員休日時間dao
//	 */
//	public HaUserHolidayTimeDao holidayTimeDao;
//
//	/**
//	 * 日付フォーマット文字列
//	 */
//	private static final String FORMAT_YYYYMMDD = "yyyyMMdd";
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * シフトパターン色リストの取得
	 */
	public List<ShiftColorMapDto> getShiftColorMapList() {
		List<ShiftColorMapDto> shiftColorMapList = shiftColorMapDao.selectAllOrderAsc();
		for(ShiftColorMapDto dto : shiftColorMapList) {
			dto.setCodeValue(dto.getShift_color_map_cd().toString());
			dto.setShiftColorStyle("width:20px; height:16px; border: solid 1px #A9A9A9; float:left; mergin-left:5px; mergin-right:5px; background-color:" + dto.getBackground_color_cd());
		}
		return shiftColorMapList;
	}

	/**
	 * 時リストの取得
	 */
	public List<FormListDto> getHourMapList() {


		List<FormListDto> list = new ArrayList<FormListDto>();

		for(int cnt = 0;cnt <= 23 ;cnt++){
			FormListDto dto = new FormListDto(String.format("%02d", cnt),String.format("%02d", cnt));

			list.add(dto);
		}

		return list;
	}

	/**
	 * 分リストの取得
	 */
	public List<FormListDto> getMinuteMapList() {


		List<FormListDto> list = new ArrayList<FormListDto>();

		for(int cnt = 0;cnt <= 59 ;cnt++){
			FormListDto dto = new FormListDto(String.format("%02d", cnt),String.format("%02d", cnt));

			list.add(dto);
		}

		return list;
	}

	/**
	 * シフトパターンの登録
	 */
	public int updateShiftPattern(final Hmma090B0Page page) {


		ShiftPatternDto shiftPatternDto = new ShiftPatternDto();

		// 登録
		shiftPatternDto.setShift_pattern_cd(page.targetShiftPatternDto.getShift_pattern_cd());
		shiftPatternDto.setShift_pattern_nm(page.shift_pattern_nm);
		shiftPatternDto.setCompany_cd(page.getHansokuUserDto().getCompanyCd());
		shiftPatternDto.setColor_map_cd(page.color_map_cd);
		shiftPatternDto.setDisp_order(page.disp_order);
		shiftPatternDto.setDelete_flag(false);

		// 時刻関連のセット
		Calendar calendar = Calendar.getInstance();

		calendar.set(Calendar.HOUR_OF_DAY, Integer.valueOf(page.work_start_time_hour));
		calendar.set(Calendar.MINUTE, Integer.valueOf(page.work_start_time_minute));
		calendar.set(Calendar.SECOND, 0);
		shiftPatternDto.setWork_start_time(GrDate.calendarToTimestamp(calendar));
		calendar = Calendar.getInstance();
		calendar.set(Calendar.HOUR_OF_DAY, Integer.valueOf(page.work_end_time_hour));
		calendar.set(Calendar.MINUTE, Integer.valueOf(page.work_end_time_minute));
		calendar.set(Calendar.SECOND, 0);
		shiftPatternDto.setWork_end_time(GrDate.calendarToTimestamp(calendar));

		if(null != page.rest_start_time_hour && null != page.rest_start_time_minute) {
			if( Integer.valueOf(page.rest_start_time_hour) == 0 && Integer.valueOf(page.rest_start_time_minute) == 0 ){
				shiftPatternDto.setRest_start_time(null);
			}
			else{
				calendar.set(Calendar.HOUR_OF_DAY, Integer.valueOf(page.rest_start_time_hour));
				calendar.set(Calendar.MINUTE, Integer.valueOf(page.rest_start_time_minute));
				calendar.set(Calendar.SECOND, 0);
				shiftPatternDto.setRest_start_time(GrDate.calendarToTimestamp(calendar));
			}
		}
		if(null != page.rest_end_time_hour && null != page.rest_end_time_minute) {
			if( Integer.valueOf(page.rest_end_time_hour) == 0 && Integer.valueOf(page.rest_end_time_minute) == 0 ){
				shiftPatternDto.setRest_end_time(null);
			}
			else{
				calendar.set(Calendar.HOUR_OF_DAY, Integer.valueOf(page.rest_end_time_hour));
				calendar.set(Calendar.MINUTE, Integer.valueOf(page.rest_end_time_minute));
				calendar.set(Calendar.SECOND, 0);
				shiftPatternDto.setRest_end_time(GrDate.calendarToTimestamp(calendar));
			}
		}

		if(null != page.rest_start_time2_hour && null != page.rest_start_time2_minute) {
			if( Integer.valueOf(page.rest_start_time2_hour) == 0 && Integer.valueOf(page.rest_start_time2_minute) == 0 ){
				shiftPatternDto.setRest_start_time2(null);
			}
			else{
				calendar.set(Calendar.HOUR_OF_DAY, Integer.valueOf(page.rest_start_time2_hour));
				calendar.set(Calendar.MINUTE, Integer.valueOf(page.rest_start_time2_minute));
				calendar.set(Calendar.SECOND, 0);
				shiftPatternDto.setRest_start_time2(GrDate.calendarToTimestamp(calendar));
			}
		}
		if(null != page.rest_end_time2_hour && null != page.rest_end_time2_minute) {
			if( Integer.valueOf(page.rest_end_time2_hour) == 0 && Integer.valueOf(page.rest_end_time2_minute) == 0 ){
				shiftPatternDto.setRest_end_time2(null);
			}
			else{
				calendar.set(Calendar.HOUR_OF_DAY, Integer.valueOf(page.rest_end_time2_hour));
				calendar.set(Calendar.MINUTE, Integer.valueOf(page.rest_end_time2_minute));
				calendar.set(Calendar.SECOND, 0);
				shiftPatternDto.setRest_end_time2(GrDate.calendarToTimestamp(calendar));
			}
		}

		if(null != page.rest_start_time3_hour && null != page.rest_start_time3_minute) {
			if( Integer.valueOf(page.rest_start_time3_hour) == 0 && Integer.valueOf(page.rest_start_time3_minute) == 0 ){
				shiftPatternDto.setRest_start_time3(null);
			}
			else{
				calendar.set(Calendar.HOUR_OF_DAY, Integer.valueOf(page.rest_start_time3_hour));
				calendar.set(Calendar.MINUTE, Integer.valueOf(page.rest_start_time3_minute));
				calendar.set(Calendar.SECOND, 0);
				shiftPatternDto.setRest_start_time3(GrDate.calendarToTimestamp(calendar));
			}
		}
		if(null != page.rest_end_time3_hour && null != page.rest_end_time3_minute) {
			if( Integer.valueOf(page.rest_end_time3_hour) == 0 && Integer.valueOf(page.rest_end_time3_minute) == 0 ){
				shiftPatternDto.setRest_end_time3(null);
			}
			else{
				calendar.set(Calendar.HOUR_OF_DAY, Integer.valueOf(page.rest_end_time3_hour));
				calendar.set(Calendar.MINUTE, Integer.valueOf(page.rest_end_time3_minute));
				calendar.set(Calendar.SECOND, 0);
				shiftPatternDto.setRest_end_time3(GrDate.calendarToTimestamp(calendar));
			}
		}

		if(null != page.other_start_time_hour && null != page.other_start_time_minute) {
			if( Integer.valueOf(page.other_start_time_hour) == 0 && Integer.valueOf(page.other_start_time_minute) == 0 ){
				shiftPatternDto.setOther_start_time(null);
			}
			else{
				calendar.set(Calendar.HOUR_OF_DAY, Integer.valueOf(page.other_start_time_hour));
				calendar.set(Calendar.MINUTE, Integer.valueOf(page.other_start_time_minute));
				calendar.set(Calendar.SECOND, 0);
				shiftPatternDto.setOther_start_time(GrDate.calendarToTimestamp(calendar));
			}
		}
		if(null != page.other_end_time_hour && null != page.other_end_time_minute) {
			if( Integer.valueOf(page.other_end_time_hour) == 0 && Integer.valueOf(page.other_end_time_minute) == 0 ){
				shiftPatternDto.setOther_end_time(null);
			}
			else{
				calendar.set(Calendar.HOUR_OF_DAY, Integer.valueOf(page.other_end_time_hour));
				calendar.set(Calendar.MINUTE, Integer.valueOf(page.other_end_time_minute));
				calendar.set(Calendar.SECOND, 0);
				shiftPatternDto.setOther_end_time(GrDate.calendarToTimestamp(calendar));
			}
		}
		if( Integer.valueOf(page.impossible_first_start_time_hour) == 0 &&
				Integer.valueOf(page.impossible_first_start_time_minute) == 0 ){
			shiftPatternDto.setImpossible_first_start_time(null);
		}
		else{
			calendar.set(Calendar.HOUR_OF_DAY, Integer.valueOf(page.impossible_first_start_time_hour));
			calendar.set(Calendar.MINUTE, Integer.valueOf(page.impossible_first_start_time_minute));
			calendar.set(Calendar.SECOND, 0);
			shiftPatternDto.setImpossible_first_start_time(GrDate.calendarToTimestamp(calendar));
		}
		if( Integer.valueOf(page.impossible_first_end_time_hour) == 0 &&
				Integer.valueOf(page.impossible_first_end_time_minute) == 0 ){
			shiftPatternDto.setImpossible_first_end_time(null);
		}
		else{
			calendar.set(Calendar.HOUR_OF_DAY, Integer.valueOf(page.impossible_first_end_time_hour));
			calendar.set(Calendar.MINUTE, Integer.valueOf(page.impossible_first_end_time_minute));
			calendar.set(Calendar.SECOND, 0);
			shiftPatternDto.setImpossible_first_end_time(GrDate.calendarToTimestamp(calendar));
		}
		if( Integer.valueOf(page.impossible_second_start_time_hour) == 0 &&
				Integer.valueOf(page.impossible_second_start_time_minute) == 0 ){
			shiftPatternDto.setImpossible_second_start_time(null);
		}
		else{
			calendar.set(Calendar.HOUR_OF_DAY, Integer.valueOf(page.impossible_second_start_time_hour));
			calendar.set(Calendar.MINUTE, Integer.valueOf(page.impossible_second_start_time_minute));
			calendar.set(Calendar.SECOND, 0);
			shiftPatternDto.setImpossible_second_start_time(GrDate.calendarToTimestamp(calendar));
		}
		if( Integer.valueOf(page.impossible_second_start_time_hour) == 0 &&
				Integer.valueOf(page.impossible_second_start_time_minute) == 0 ){
			shiftPatternDto.setImpossible_second_end_time(null);
		}
		else{
			calendar.set(Calendar.HOUR_OF_DAY, Integer.valueOf(page.impossible_second_end_time_hour));
			calendar.set(Calendar.MINUTE, Integer.valueOf(page.impossible_second_end_time_minute));
			calendar.set(Calendar.SECOND, 0);
			shiftPatternDto.setImpossible_second_end_time(GrDate.calendarToTimestamp(calendar));
		}

		// 出勤・退勤時刻の整合性チェック
		if ( GrDate.checkTime(shiftPatternDto.getWork_start_time(), shiftPatternDto.getWork_end_time()) == true ) {
			List<Object> msglist = new ArrayList<Object>();
			msglist.add("登録");
			throw new SRuntimeException("Eapp1602", msglist.toArray());
		}

		// 休憩時刻の入力チェック
		if( ( shiftPatternDto.getRest_start_time() == null && shiftPatternDto.getRest_end_time() != null ) ||
			( shiftPatternDto.getRest_start_time() != null && shiftPatternDto.getRest_end_time() == null ) ){
			List<Object> msglist = new ArrayList<Object>();
			msglist.add("休憩時間");
			msglist.add("開始・終了");
			throw new SRuntimeException("Eapp1918", msglist.toArray());
		}

		// 休憩開始・終了時刻の整合性チェック
		if( shiftPatternDto.getRest_start_time() != null && shiftPatternDto.getRest_end_time() != null ){
			if ( GrDate.checkTime(shiftPatternDto.getRest_start_time(), shiftPatternDto.getRest_end_time()) == true ) {
				List<Object> msglist = new ArrayList<Object>();
				msglist.add("休憩時間");
				msglist.add("休憩");
				throw new SRuntimeException("Eapp1603", msglist.toArray());
			}
		}

		// 休憩時刻2の入力チェック
		if( ( shiftPatternDto.getRest_start_time2() == null && shiftPatternDto.getRest_end_time2() != null ) ||
			( shiftPatternDto.getRest_start_time2() != null && shiftPatternDto.getRest_end_time2() == null ) ){
			List<Object> msglist = new ArrayList<Object>();
			msglist.add("休憩時間");
			msglist.add("開始・終了");
			throw new SRuntimeException("Eapp1918", msglist.toArray());
		}

		// 休憩開始2・終了時刻2の整合性チェック
		if( shiftPatternDto.getRest_start_time2() != null && shiftPatternDto.getRest_end_time2() != null ){
			if ( GrDate.checkTime(shiftPatternDto.getRest_start_time2(), shiftPatternDto.getRest_end_time2()) == true ) {
				List<Object> msglist = new ArrayList<Object>();
				msglist.add("休憩時間");
				msglist.add("休憩");
				throw new SRuntimeException("Eapp1603", msglist.toArray());
			}
		}

		// 休憩時刻3の入力チェック
		if( ( shiftPatternDto.getRest_start_time3() == null && shiftPatternDto.getRest_end_time3() != null ) ||
			( shiftPatternDto.getRest_start_time3() != null && shiftPatternDto.getRest_end_time3() == null ) ){
			List<Object> msglist = new ArrayList<Object>();
			msglist.add("休憩時間");
			msglist.add("開始・終了");
			throw new SRuntimeException("Eapp1918", msglist.toArray());
		}

		// 休憩開始3・終了時刻3の整合性チェック
		if( shiftPatternDto.getRest_start_time3() != null && shiftPatternDto.getRest_end_time3() != null ){
			if ( GrDate.checkTime(shiftPatternDto.getRest_start_time3(), shiftPatternDto.getRest_end_time3()) == true ) {
				List<Object> msglist = new ArrayList<Object>();
				msglist.add("休憩時間");
				msglist.add("休憩");
				throw new SRuntimeException("Eapp1603", msglist.toArray());
			}
		}

		// 折衝・その他時刻の入力チェック
		if( ( shiftPatternDto.getOther_start_time() == null && shiftPatternDto.getOther_end_time() != null ) ||
			( shiftPatternDto.getOther_start_time() != null && shiftPatternDto.getOther_end_time() == null ) ){
			List<Object> msglist = new ArrayList<Object>();
			msglist.add("折衝・その他");
			msglist.add("開始・終了");
			throw new SRuntimeException("Eapp1918", msglist.toArray());
		}

		// 折衝・その他開始・終了時刻の整合性チェック
		if( shiftPatternDto.getOther_start_time() != null && shiftPatternDto.getOther_end_time() != null ){
			if ( GrDate.checkTime(shiftPatternDto.getOther_start_time(), shiftPatternDto.getOther_end_time()) == true ) {
				List<Object> msglist = new ArrayList<Object>();
				msglist.add("折衝・その他");
				msglist.add("折衝・その他");
				throw new SRuntimeException("Eapp1603", msglist.toArray());
			}
		}

		// 予約不可時刻1の入力チェック
		if( ( shiftPatternDto.getImpossible_first_start_time() == null && shiftPatternDto.getImpossible_first_end_time() != null ) ||
			( shiftPatternDto.getImpossible_first_start_time() != null && shiftPatternDto.getImpossible_first_end_time() == null ) ){
			List<Object> msglist = new ArrayList<Object>();
			msglist.add("予約不可時間1");
			msglist.add("開始・終了");
			throw new SRuntimeException("Eapp1918", msglist.toArray());
		}

		// 予約不可開始・終了時刻1の整合性チェック
		if( shiftPatternDto.getImpossible_first_start_time() != null && shiftPatternDto.getImpossible_first_end_time() != null ){
			if ( GrDate.checkTime(shiftPatternDto.getImpossible_first_start_time(), shiftPatternDto.getImpossible_first_end_time()) == true ) {
				List<Object> msglist = new ArrayList<Object>();
				msglist.add("予約不可時間1");
				msglist.add("予約不可");
				throw new SRuntimeException("Eapp1603", msglist.toArray());
			}
		}

		// 予約不可時刻2の入力チェック
		if( ( shiftPatternDto.getImpossible_second_start_time() == null && shiftPatternDto.getImpossible_second_end_time() != null ) ||
			( shiftPatternDto.getImpossible_second_start_time() != null && shiftPatternDto.getImpossible_second_end_time() == null ) ){
			List<Object> msglist = new ArrayList<Object>();
			msglist.add("予約不可時間2");
			msglist.add("開始・終了");
			throw new SRuntimeException("Eapp1918", msglist.toArray());
		}

		// 予約不可開始・終了時刻1の整合性チェック
		if( shiftPatternDto.getImpossible_second_start_time() != null && shiftPatternDto.getImpossible_second_end_time() != null ){
			if ( GrDate.checkTime(shiftPatternDto.getImpossible_second_start_time(), shiftPatternDto.getImpossible_second_end_time()) == true ) {
				List<Object> msglist = new ArrayList<Object>();
				msglist.add("予約不可時間2");
				msglist.add("予約不可");
				throw new SRuntimeException("Eapp1603", msglist.toArray());
			}
		}

		shiftPatternDto.setReg_user(page.targetShiftPatternDto.getReg_user());
		shiftPatternDto.setReg_date(page.targetShiftPatternDto.getReg_date());
		shiftPatternDto.setUpd_user(page.getHansokuUserDto().getHaUserId());
		shiftPatternDto.setUpd_date(GrDate.getSysTimestamp());

		int cnt;

		try {
			cnt = shiftPatternDao.update(shiftPatternDto);

			// 未来日のシフトも更新する
			List<HaUserHolidayTimeDto> lstHolidayTime =
				holidayTimeDao.selectListByShiftPatternCdFuture(shiftPatternDto.getCompany_cd(), shiftPatternDto.getShift_pattern_cd());

			for(HaUserHolidayTimeDto holidayTime : lstHolidayTime) {
				holidayTime.setHuhWorkStartTime(shiftPatternDto.getWork_start_time());
				holidayTime.setHuhWorkEndTime(shiftPatternDto.getWork_end_time());
				if(null != shiftPatternDto.getImpossible_first_start_time()
						&& null != shiftPatternDto.getImpossible_first_end_time()) {
					holidayTime.setHuhReservationImpossibleFirstFlg(true);
					holidayTime.setHuhReservationImpossibleFirstStartTime(shiftPatternDto.getImpossible_first_start_time());
					holidayTime.setHuhReservationImpossibleFirstEndTime(shiftPatternDto.getImpossible_first_end_time());
				} else {
					holidayTime.setHuhReservationImpossibleFirstFlg(false);
					holidayTime.setHuhReservationImpossibleFirstStartTime(null);
					holidayTime.setHuhReservationImpossibleFirstEndTime(null);
				}
				if(null != shiftPatternDto.getImpossible_second_start_time()
						&& null != shiftPatternDto.getImpossible_second_end_time()) {
					holidayTime.setHuhReservationImpossibleSecondFlg(true);
					holidayTime.setHuhReservationImpossibleSecondStartTime(shiftPatternDto.getImpossible_second_start_time());
					holidayTime.setHuhReservationImpossibleSecondEndTime(shiftPatternDto.getImpossible_second_end_time());
				} else {
					holidayTime.setHuhReservationImpossibleSecondFlg(false);
					holidayTime.setHuhReservationImpossibleSecondStartTime(null);
					holidayTime.setHuhReservationImpossibleSecondEndTime(null);
				}
				if(null != shiftPatternDto.getRest_start_time()
						&& null != shiftPatternDto.getRest_end_time()) {
					holidayTime.setHuhRestStartTime(shiftPatternDto.getRest_start_time());
					holidayTime.setHuhRestEndTime(shiftPatternDto.getRest_end_time());
				} else {
					holidayTime.setHuhRestStartTime(null);
					holidayTime.setHuhRestEndTime(null);
				}
				if(null != shiftPatternDto.getRest_start_time2()
						&& null != shiftPatternDto.getRest_end_time2()) {
					holidayTime.setHuhRestStartTime2(shiftPatternDto.getRest_start_time2());
					holidayTime.setHuhRestEndTime2(shiftPatternDto.getRest_end_time2());
				} else {
					holidayTime.setHuhRestStartTime2(null);
					holidayTime.setHuhRestEndTime2(null);
				}
				if(null != shiftPatternDto.getRest_start_time3()
						&& null != shiftPatternDto.getRest_end_time3()) {
					holidayTime.setHuhRestStartTime3(shiftPatternDto.getRest_start_time3());
					holidayTime.setHuhRestEndTime3(shiftPatternDto.getRest_end_time3());
				} else {
					holidayTime.setHuhRestStartTime3(null);
					holidayTime.setHuhRestEndTime3(null);
				}
				if(null != shiftPatternDto.getOther_start_time()
						&& null != shiftPatternDto.getOther_end_time()) {
					holidayTime.setHuhOtherStartTime(shiftPatternDto.getOther_start_time());
					holidayTime.setHuhOtherEndTime(shiftPatternDto.getOther_end_time());
				} else {
					holidayTime.setHuhOtherStartTime(null);
					holidayTime.setHuhOtherEndTime(null);
				}
				holidayTime.setUpdUser(page.getHansokuUserDto().getHaUserId());
				holidayTime.setUpdDate(GrDate.getSysTimestamp());
				holidayTimeDao.update(holidayTime);
			}
		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * シフトパターンの登録
	 */
	public List<FormListDto> getShiftPattern(final Hmma090B0Page page) {
		List<FormListDto> form = new ArrayList<FormListDto>();
		List<ShiftPatternDto> shiftpattern;

		// 使用しないを表示
		FormListDto f = new FormListDto("使用しない", "-1");
		form.add(f);

		shiftpattern = shiftPatternDao.selectByCompanyCd(page.getHansokuUserDto().getCompanyCd());
		for (ShiftPatternDto set : shiftpattern) {
			f = new FormListDto(set.getShift_pattern_nm(), set.getShift_pattern_cd().toString());
			form.add(f);
		}

		return form;
	}

	/**
	 * シフトパターンリストの取得
	 */
	public List<ShiftPatternDto> getShiftPatternItems(int companyCd) {

		return shiftPatternDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 対象スタッフ、対象日付の日付指定レコードを削除
	 *
	 * @param companyCd
	 * @param huhOfficeCcd
	 * @param huhUserId
	 * @param targetday
	 * @return
	 */
	public int deleteAssignDateByHuhUserIdDay(Integer companyCd, Integer huhOfficeCcd, String huhUserId, Timestamp targetday) {
		return this.holidayTimeDao.deleteAssignDateByHuhUserIdHuhDay(companyCd, huhOfficeCcd, huhUserId, GrDate.timestampToStr(targetday, "yyyyMMdd"));
	}

	/**
	 * 店員休日時間の登録
	 *
	 * @param haUserHolidayTimeDto
	 * @return
	 */
	public int insertHaUserHolidayTime(HaUserHolidayTimeDto haUserHolidayTimeDto) {
		return this.holidayTimeDao.insert(haUserHolidayTimeDto);
	}

//	/**
//	 * 特定曜日設定の期間から対象日付を外す
//	 *
//	 * @param companyCd
//	 * @param huhOfficeCcd
//	 * @param huhUserId
//	 * @param targetday 対象日付
//	 */
//	public void breakOffHaUserHolidayTime(Integer companyCd, Integer huhOfficeCcd, String huhUserId, Timestamp targetday, String loginUser) {
//
//		Calendar cl = Calendar.getInstance();
//
//		List<HaUserHolidayTimeDto> haUserHolidayTimeDtoList =
//			this.holidayTimeDao.selectSpecificWeekByHuhUserIdHuhDay(companyCd, huhOfficeCcd, huhUserId, GrDate.timestampToStr(targetday, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetday));
//		for (HaUserHolidayTimeDto haUserHolidayTimeDto : haUserHolidayTimeDtoList) {
//
//			cl.setTimeInMillis(targetday.getTime());
//			if(haUserHolidayTimeDto.getHuhEveryWeekFlg()){	//毎週フラグ
//				//元レコード削除
//				this.holidayTimeDao.delete(haUserHolidayTimeDto);
//
//				haUserHolidayTimeDto.setRegUser(loginUser);
//				haUserHolidayTimeDto.setRegDate(new Timestamp(System.currentTimeMillis()));
//				haUserHolidayTimeDto.setUpdUser(loginUser);
//				haUserHolidayTimeDto.setUpdDate(new Timestamp(System.currentTimeMillis()));
//
//				Timestamp huhDay = haUserHolidayTimeDto.getHuhDay();
//				Timestamp huhEndDay = haUserHolidayTimeDto.getHuhEndDay();
//
//				//期間開始日付が対象日付と同じ
//				if (GrStr.compareString(GrDate.timestampToStr(targetday, "yyyyMMdd"), GrDate.timestampToStr(huhDay, "yyyyMMdd"))) {
//
////					//対象日付の翌日を期間開始にして登録
////					haUserHolidayTimeDto.setHuhDay(GrDate.addDate(targetday, 1));
//					//対象日付から次の予定日を期間開始にして登録
//					haUserHolidayTimeDto.setHuhDay(GrDate.getNextWeekDay(GrDate.addDate(targetday, 1), Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd())));
//					//開始日付 <= 終了日付の場合だけ登録
//					if (haUserHolidayTimeDto.getHuhDay() != null
//							&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//						this.holidayTimeDao.insert(haUserHolidayTimeDto);
//					}
//
//				//期間終了日付が対象日付と同じ
//				} else if (GrStr.compareString(GrDate.timestampToStr(targetday, "yyyyMMdd"), GrDate.timestampToStr(huhEndDay, "yyyyMMdd"))) {
//
////					//対象日付の前日を期間終了にして登録
////					haUserHolidayTimeDto.setHuhEndDay(GrDate.addDate(targetday, -1));
//					//対象日付から前の予定日を期間開始にして登録
//					haUserHolidayTimeDto.setHuhEndDay(GrDate.getPrevWeekDay(GrDate.addDate(targetday, -1), Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd())));
//					//開始日付 <= 終了日付の場合だけ登録
//					if (haUserHolidayTimeDto.getHuhDay() != null
//							&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//						this.holidayTimeDao.insert(haUserHolidayTimeDto);
//					}
//
//				} else {
//					//対象日付で特定曜日設定の期間を区切る
//
////					//対象日付の前日を期間終了にして登録
////					haUserHolidayTimeDto.setHuhEndDay(GrDate.addDate(targetday, -1));
//					//対象日付から前の予定日を期間開始にして登録
//					haUserHolidayTimeDto.setHuhEndDay(GrDate.getPrevWeekDay(GrDate.addDate(targetday, -1), Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd())));
//					//開始日付 <= 終了日付の場合だけ登録
//					if (haUserHolidayTimeDto.getHuhDay() != null
//							&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//						this.holidayTimeDao.insert(haUserHolidayTimeDto);
//					}
//
////					//対象日付の翌日を期間開始にして登録
////					haUserHolidayTimeDto.setHuhDay(GrDate.addDate(targetday, 1));
//					//対象日付から次の予定日を期間開始にして登録
//					haUserHolidayTimeDto.setHuhDay(GrDate.getNextWeekDay(GrDate.addDate(targetday, 1), Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd())));
//					haUserHolidayTimeDto.setHuhEndDay(huhEndDay);
//					//開始日付 <= 終了日付の場合だけ登録
//					if (haUserHolidayTimeDto.getHuhDay() != null
//							&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//						this.holidayTimeDao.insert(haUserHolidayTimeDto);
//					}
//				}
//			} else {
//
//				boolean[] weekFlg = new boolean[6];
//				weekFlg[0] = haUserHolidayTimeDto.getHuhEveryWeekFlg();
//				weekFlg[1] = haUserHolidayTimeDto.getHuhFirstWeekFlg();
//				weekFlg[2] = haUserHolidayTimeDto.getHuhSecondWeekFlg();
//				weekFlg[3] = haUserHolidayTimeDto.getHuhThirdWeekFlg();
//				weekFlg[4] = haUserHolidayTimeDto.getHuhFourthWeekFlg();
//				weekFlg[5] = haUserHolidayTimeDto.getHuhFifthWeekFlg();
//
//				//選択日と登録レコードの日にちが一緒の場合
//				if (GrDate.timestampToStr(haUserHolidayTimeDto.getHuhDay(), FORMAT_YYYYMMDD).equals(GrDate.timestampToStr(targetday,  FORMAT_YYYYMMDD))) {
//					//元レコード削除
//					this.holidayTimeDao.delete(haUserHolidayTimeDto);
//
//					haUserHolidayTimeDto.setRegUser(loginUser);
//					haUserHolidayTimeDto.setRegDate(new Timestamp(System.currentTimeMillis()));
//					haUserHolidayTimeDto.setUpdUser(loginUser);
//					haUserHolidayTimeDto.setUpdDate(new Timestamp(System.currentTimeMillis()));
//
//					Timestamp huhDay = haUserHolidayTimeDto.getHuhDay();
//					Timestamp huhEndDay = haUserHolidayTimeDto.getHuhEndDay();
//
//					//期間開始日付が対象日付と同じ
//					if (GrStr.compareString(GrDate.timestampToStr(targetday, "yyyyMMdd"), GrDate.timestampToStr(huhDay, "yyyyMMdd"))) {
//
////						//対象日付の翌日を期間開始にして登録
////						haUserHolidayTimeDto.setHuhDay(GrDate.addDate(targetday, 1));
//						//対象日付から次の予定日を期間開始にして登録
//						haUserHolidayTimeDto.setHuhDay(GrDate.getNextWeekDay(GrDate.addDate(targetday, 1), Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd()), weekFlg));
//						//開始日付 <= 終了日付の場合だけ登録
//						if (haUserHolidayTimeDto.getHuhDay() != null
//								&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//							this.holidayTimeDao.insert(haUserHolidayTimeDto);
//						}
//
//					//期間終了日付が対象日付と同じ
//					} else if (GrStr.compareString(GrDate.timestampToStr(targetday, "yyyyMMdd"), GrDate.timestampToStr(huhEndDay, "yyyyMMdd"))) {
//
////						//対象日付の前日を期間終了にして登録
////						haUserHolidayTimeDto.setHuhEndDay(GrDate.addDate(targetday, -1));
//						//対象日付から前の予定日を期間開始にして登録
//						haUserHolidayTimeDto.setHuhEndDay(GrDate.getPrevWeekDay(GrDate.addDate(targetday, -1),
//								Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd()), weekFlg));
//						//開始日付 <= 終了日付の場合だけ登録
//						if (haUserHolidayTimeDto.getHuhDay() != null
//								&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//							this.holidayTimeDao.insert(haUserHolidayTimeDto);
//						}
//
//					} else {
//						//対象日付で特定曜日設定の期間を区切る
//
////						//対象日付の前日を期間終了にして登録
////						haUserHolidayTimeDto.setHuhEndDay(GrDate.addDate(targetday, -1));
//						//対象日付から前の予定日を期間開始にして登録
//						haUserHolidayTimeDto.setHuhEndDay(GrDate.getPrevWeekDay(GrDate.addDate(targetday, -1),
//								Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd()), weekFlg));
//						//開始日付 <= 終了日付の場合だけ登録
//						if (haUserHolidayTimeDto.getHuhDay() != null
//								&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//							this.holidayTimeDao.insert(haUserHolidayTimeDto);
//						}
//
////						//対象日付の翌日を期間開始にして登録
////						haUserHolidayTimeDto.setHuhDay(GrDate.addDate(targetday, 1));
//						//対象日付から次の予定日を期間開始にして登録
//						haUserHolidayTimeDto.setHuhDay(GrDate.getNextWeekDay(GrDate.addDate(targetday, 1),
//								Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd()), weekFlg));
//						haUserHolidayTimeDto.setHuhEndDay(huhEndDay);
//						//開始日付 <= 終了日付の場合だけ登録
//						if (haUserHolidayTimeDto.getHuhDay() != null
//								&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//							this.holidayTimeDao.insert(haUserHolidayTimeDto);
//						}
//					}
//				//選択日が登録レコードと紐付いている場合
//				//選択日が月の第何曜日か確認
//				} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 1 ||
//						cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 2 ||
//						cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 3 ||
//						cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 4 ||
//						cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 5 ||
//						cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 6 ||
//						cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 7) {
//					//登録レコードと一緒の月の曜日であればfalseが返ってくる
//					if (!this.checkWeekDayInMonth(cl, haUserHolidayTimeDto.getHuhEveryWeekFlg(), haUserHolidayTimeDto.getHuhFirstWeekFlg(),
//							haUserHolidayTimeDto.getHuhSecondWeekFlg(),
//							haUserHolidayTimeDto.getHuhThirdWeekFlg(),
//							haUserHolidayTimeDto.getHuhFourthWeekFlg(),
//							haUserHolidayTimeDto.getHuhFifthWeekFlg())) {
//
//
//						//元レコード削除
//						this.holidayTimeDao.delete(haUserHolidayTimeDto);
//
//						haUserHolidayTimeDto.setRegUser(loginUser);
//						haUserHolidayTimeDto.setRegDate(new Timestamp(System.currentTimeMillis()));
//						haUserHolidayTimeDto.setUpdUser(loginUser);
//						haUserHolidayTimeDto.setUpdDate(new Timestamp(System.currentTimeMillis()));
//
////						Timestamp huhDay = haUserHolidayTimeDto.getHuhDay();
//						Timestamp huhEndDay = haUserHolidayTimeDto.getHuhEndDay();
//
//						//対象日付で特定曜日設定の期間を区切る
//
////						//対象日付の前日を期間終了にして登録
////						haUserHolidayTimeDto.setHuhEndDay(GrDate.addDate(targetday, -1));
//						//対象日付から前の予定日を期間開始にして登録
//						haUserHolidayTimeDto.setHuhEndDay(GrDate.getPrevWeekDay(GrDate.addDate(targetday, -1),
//								Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd()), weekFlg));
//						//開始日付 <= 終了日付の場合だけ登録
//						if (haUserHolidayTimeDto.getHuhDay() != null
//								&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//							this.holidayTimeDao.insert(haUserHolidayTimeDto);
//						}
//
////						//対象日付の翌日を期間開始にして登録
////						haUserHolidayTimeDto.setHuhDay(GrDate.addDate(targetday, 1));
//						//対象日付から次の予定日を期間開始にして登録
//						haUserHolidayTimeDto.setHuhDay(GrDate.getNextWeekDay(GrDate.addDate(targetday, 1),
//								Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd()), weekFlg));
//						haUserHolidayTimeDto.setHuhEndDay(huhEndDay);
//						//開始日付 <= 終了日付の場合だけ登録
//						if (haUserHolidayTimeDto.getHuhDay() != null
//								&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//							this.holidayTimeDao.insert(haUserHolidayTimeDto);
//						}
//					}
//				}
//			}
//		}
//	}

	/**
	 * 特定曜日設定の期間に掛かるシフトデータを取消す
	 *
	 * （取消すシフトの判断はspecificCheckDBRec()と同じ）
	 *
	 * @param companyCd
	 * @param huhOfficeCcd
	 * @param huhUserId
	 * @param targetday 対象日付
	 */
	public void breakOffSpecificHaUserHolidayTime(Integer companyCd, Integer officeCd, String staffId, Timestamp nowDate, Timestamp startYmd, Timestamp endYmd,
			boolean maisyu, boolean dai1, boolean dai2, boolean dai3, boolean dai4, boolean dai5,
			boolean nichiyou, boolean getsuyou, boolean kayou, boolean suiyou, boolean mokuyou, boolean kinyou, boolean doyou, String loginUser) throws ParseException {

		Calendar cl = Calendar.getInstance();

		Date dtStartYmd = GrDate.timestampToDate(startYmd);
		Date dtEndYmd = null;
		if(null != endYmd) {
			dtEndYmd = GrDate.timestampToDate(endYmd);
		}

		// huh_dayを最初にスケジュールが発生する日付に矯正する。
		boolean huhEveryWeekFlg = false;
		if (dai1 || dai2 || dai3 || dai4 || dai5) {
			huhEveryWeekFlg = false;
		} else {
			huhEveryWeekFlg = true;
		}
		Timestamp st = GrDate.dateToTimestamp(dtStartYmd);
		Timestamp et = GrDate.dateToTimestamp(dtEndYmd);
		Timestamp startTs = null;
		Timestamp startTsTmp = null;
		for (int i = 1; i <= 7; i++) {
			startTsTmp = this.getFirstActiveDate(
					st,
					et,
					huhEveryWeekFlg,
					dai1,
					dai2,
					dai3,
					dai4,
					dai5,
					i);
	
			if ((startTs == null && startTsTmp != null) ||
					(startTsTmp != null && GrDate.checkTime(startTs, startTsTmp))) {
				startTs = startTsTmp;
			}
		}

		if (startTs == null) {
			// 有効な日付が１件も存在しない場合は既存データ無し
			return;
		}
		dtStartYmd = GrDate.timestampToDate(startTs);

		HaUserHolidayTimeDto[] dtos = this.holidayTimeDao.selectByUserIdExtractTerm(
				companyCd, officeCd, staffId
				, dtStartYmd
				, dtEndYmd);
		// 曜日指定
		for (HaUserHolidayTimeDto dto : dtos) {
			if (dto.getHuhDayWeekFlg()) {
				// DBレコードが日付指定
				cl.setTimeInMillis(dto.getHuhDay().getTime());
				if (!this.checkWeekDay(cl,
						maisyu, dai1, dai2, dai3, dai4, dai5,
						nichiyou, getsuyou, kayou, suiyou, mokuyou, kinyou, doyou)) {
					this.holidayTimeDao.delete(dto);
				}
			} else {
				// DBレコードが曜日指定
				switch (Integer.parseInt(dto.getHuhWeekCd())) {
				case 1:
					// 日曜
					if (nichiyou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							updateHuhEndDay(dto, startYmd, endYmd, loginUser);
						}
					}
					break;
				case 2:
					// 月曜
					if (getsuyou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							updateHuhEndDay(dto, startYmd, endYmd, loginUser);
						}
					}
					break;
				case 3:
					// 火曜
					if (kayou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							updateHuhEndDay(dto, startYmd, endYmd, loginUser);
						}
					}
					break;
				case 4:
					// 水曜
					if (suiyou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							updateHuhEndDay(dto, startYmd, endYmd, loginUser);
						}
					}
					break;
				case 5:
					// 木曜
					if (mokuyou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							updateHuhEndDay(dto, startYmd, endYmd, loginUser);
						}
					}
					break;
				case 6:
					// 金曜
					if (kinyou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							updateHuhEndDay(dto, startYmd, endYmd, loginUser);
						}
					}
					break;
				case 7:
					// 土曜
					if (doyou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							updateHuhEndDay(dto, startYmd, endYmd, loginUser);
						}
					}
					break;
				}
			}
		}
	}

	/**
	 * 特定曜日設定の期間に掛かるシフトデータを取消す
	 *
	 * @param dto
	 * @param startYmd
	 * @param endYmd
	 * @param loginUser
	 */
	private void updateHuhEndDay(HaUserHolidayTimeDto dto, Timestamp startYmd, Timestamp endYmd, String loginUser) {

//		//既存シフトの開始日を保持
//		Timestamp huhDay = dto.getHuhDay();
		//既存シフトの終了日を保持
		Timestamp huhEndDay = dto.getHuhEndDay();

		// huh_dayを最初にスケジュールが発生する日付に矯正する。
		Timestamp startTs = this.getFirstActiveDate(
				startYmd,
				endYmd,
				dto.getHuhEveryWeekFlg(),
				dto.getHuhFirstWeekFlg(),
				dto.getHuhSecondWeekFlg(),
				dto.getHuhThirdWeekFlg(),
				dto.getHuhFourthWeekFlg(),
				dto.getHuhFifthWeekFlg(),
				Integer.parseInt(dto.getHuhWeekCd())
				);

		//今回シフトの終了日が無い
		if (endYmd == null) {

			//今回シフトの開始日が既存シフトの開始日より後
			if (GrDate.checkTime(startTs, dto.getHuhDay())) {

				//期間終了日を今回開始日の前日で更新
				dto.setUpdUser(loginUser);
				dto.setUpdDate(new Timestamp(System.currentTimeMillis()));
				dto.setHuhEndDay(GrDate.addDate(startTs, -1));
				this.holidayTimeDao.update(dto);
			} else {
			//今回シフトの開始日が既存シフトの開始日より前
			
				//既存シフトを削除
				this.holidayTimeDao.delete(dto);
			}

		//今回シフトが既存シフトの期間内
		} else if (GrDate.checkTime(startTs, dto.getHuhDay()) && (dto.getHuhEndDay() == null || GrDate.checkTime(dto.getHuhEndDay(), endYmd))) {
		
			//既存シフトを分割
		
			//期間終了日を今回開始日の前日で更新
			dto.setUpdUser(loginUser);
			dto.setUpdDate(new Timestamp(System.currentTimeMillis()));
			dto.setHuhEndDay(GrDate.addDate(startTs, -1));
			this.holidayTimeDao.update(dto);
		
			//今回終了日翌日から既存シフトの終了日でシフトを登録
			dto.setRegUser(loginUser);
			dto.setRegDate(new Timestamp(System.currentTimeMillis()));
			dto.setUpdUser(loginUser);
			dto.setUpdDate(new Timestamp(System.currentTimeMillis()));
			dto.setHuhDay(GrDate.addDate(endYmd, 1));
			dto.setHuhEndDay(huhEndDay);
			this.holidayTimeDao.insert(dto);
		
		
		//今回シフトが既存シフトの前にかぶる
		} else if ((GrDate.checkTime(dto.getHuhDay(), startTs) && (dto.getHuhEndDay() == null || GrDate.checkTime(dto.getHuhEndDay(), endYmd))) ||
				(dto.getHuhDay().compareTo(startTs) == 0 && (dto.getHuhEndDay() == null || GrDate.checkTime(dto.getHuhEndDay(), endYmd)))) {
		
			this.holidayTimeDao.delete(dto);
		
			//今回終了日翌日から既存シフトの終了日でシフトを登録
			dto.setRegUser(loginUser);
			dto.setRegDate(new Timestamp(System.currentTimeMillis()));
			dto.setUpdUser(loginUser);
			dto.setUpdDate(new Timestamp(System.currentTimeMillis()));
			dto.setHuhDay(GrDate.addDate(endYmd, 1));
			dto.setHuhEndDay(huhEndDay);
			this.holidayTimeDao.insert(dto);
		
		//今回シフトが既存シフトの後ろにかぶる
		} else if (GrDate.checkTime(startTs, dto.getHuhDay()) && (dto.getHuhEndDay() == null || GrDate.checkTime(endYmd, dto.getHuhEndDay()))) {


			//期間終了日を今回開始日の前日で更新
			dto.setUpdUser(loginUser);
			dto.setUpdDate(new Timestamp(System.currentTimeMillis()));
			dto.setHuhEndDay(GrDate.addDate(startTs, -1));
			this.holidayTimeDao.update(dto);
			
			if (dto.getHuhEndDay() == null) {
			
				//今回終了日翌日から既存シフトの終了日でシフトを登録
				dto.setRegUser(loginUser);
				dto.setRegDate(new Timestamp(System.currentTimeMillis()));
				dto.setUpdUser(loginUser);
				dto.setUpdDate(new Timestamp(System.currentTimeMillis()));
				dto.setHuhDay(GrDate.addDate(endYmd, 1));
				dto.setHuhEndDay(null);
				this.holidayTimeDao.insert(dto);
			}
		
		//今回シフトと既存シフトの開始日、終了日が同じ日付
		} else {

			//既存シフトを削除
			this.holidayTimeDao.delete(dto);
		}

	}

	/**
	 * 追加しようとするデータが既存レコードに存在するかチェックする
	 * 日付指定用
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param staffId 担当者ID
	 * @param targetDay 対象日付 yyyy/MM/dd
	 * @return true:OK,false:NG
	 * @throws ParseException
	 */
	public boolean assignDateCheckDBRec(Integer companyCd, Integer officeCd, String staffId, String targetDay) throws ParseException {

		Calendar cl = Calendar.getInstance();

		HaUserHolidayTimeDto[] dtos = this.holidayTimeDao.selectByUserIdExtractTerm(
				companyCd, officeCd, staffId
				, GrDate.strToDate2(targetDay)
				, GrDate.strToDate2(targetDay));
		cl.setTimeInMillis(this.getStringToDay(targetDay).getTime());
		for (HaUserHolidayTimeDto dto : dtos) {
			// 日付指定
			if (dto.getHuhDayWeekFlg()) {
				// DBレコードが日付指定
				if (targetDay.equals(GrDate.timestampToStr(dto.getHuhDay(), HmConst.FORMAT_YYYYMMDD))) {
					return false;
				}
			} else {
				// DBレコードが曜日指定
				if (Integer.parseInt(dto.getHuhWeekCd()) == cl.get(Calendar.DAY_OF_WEEK)) {
					// 曜日コードが同一
					if (dto.getHuhEveryWeekFlg()) {
						// 毎週
						return false;
					} else {
						if (dto.getHuhFirstWeekFlg()) {
							if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 1){
								// 第1曜日
								return false;
							}
						}
						if (dto.getHuhSecondWeekFlg()) {
							if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 2){
								// 第2曜日
								return false;
							}
						}
						if (dto.getHuhThirdWeekFlg()) {
							if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 3){
								// 第3曜日
								return false;
							}
						}
						if (dto.getHuhFourthWeekFlg()) {
							if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 4){
								// 第4曜日
								return false;
							}
						}
						if (dto.getHuhFifthWeekFlg()) {
							if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 5){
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
	 * 追加しようとするデータが既存レコードに存在するかチェックする
	 * 特定曜日設定用
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param staffId 担当者ID
	 * @param nowDate 現在日付
	 * @param startMonth 期間開始 yyyy/MM
	 * @param endMonth 期間終了 yyyy/MM
	 * @param maisyu true:毎週
	 * @param dai1 true:第1
	 * @param dai2 true:第2
	 * @param dai3 true:第3
	 * @param dai4 true:第4
	 * @param dai5 true:第5
	 * @param nichiyou true:日曜
	 * @param getsuyou true:月曜
	 * @param kayou true:火曜
	 * @param suiyou true:水曜
	 * @param mokuyou true:木曜
	 * @param kinyou true:金曜
	 * @param doyou true:土曜
	 * @return true:OK,false:NG
	 * @throws ParseException
	 */
	public boolean specificCheckDBRec(Integer companyCd, Integer officeCd, String staffId, Timestamp nowDate, Timestamp startYmd, Timestamp endYmd,
			boolean maisyu, boolean dai1, boolean dai2, boolean dai3, boolean dai4, boolean dai5,
			boolean nichiyou, boolean getsuyou, boolean kayou, boolean suiyou, boolean mokuyou, boolean kinyou, boolean doyou) throws ParseException {
		Calendar cl = Calendar.getInstance();

		Date dtStartYmd = GrDate.timestampToDate(startYmd);
		Date dtEndYmd = null;
		if(null != endYmd) {
			dtEndYmd = GrDate.timestampToDate(endYmd);
		}

		// huh_dayを最初にスケジュールが発生する日付に矯正する。
		boolean huhEveryWeekFlg = false;
		if (dai1 || dai2 || dai3 || dai4 || dai5) {
			huhEveryWeekFlg = false;
		} else {
			huhEveryWeekFlg = true;
		}
		Timestamp st = GrDate.dateToTimestamp(dtStartYmd);
		Timestamp et = GrDate.dateToTimestamp(dtEndYmd);
		Timestamp startTs = null;
		Timestamp startTsTmp = null;
		for (int i = 1; i <= 7; i++) {
    		startTsTmp = this.getFirstActiveDate(
    				st,
    				et,
    				huhEveryWeekFlg,
    				dai1,
    				dai2,
    				dai3,
    				dai4,
    				dai5,
    				i);

    		if ((startTs == null && startTsTmp != null) ||
    				(startTsTmp != null && GrDate.checkTime(startTs, startTsTmp))) {
    			startTs = startTsTmp;
    		}
		}

		if (startTs == null) {
			// 有効な日付が１件も存在しない場合は既存データ無し
			return true;
		}
		dtStartYmd = GrDate.timestampToDate(startTs);

		HaUserHolidayTimeDto[] dtos = this.holidayTimeDao.selectByUserIdExtractTerm(
				companyCd, officeCd, staffId
				, dtStartYmd
				, dtEndYmd);
		// 曜日指定
		for (HaUserHolidayTimeDto dto : dtos) {
			if (dto.getHuhDayWeekFlg()) {
				// DBレコードが日付指定
				cl.setTimeInMillis(dto.getHuhDay().getTime());
				if (!this.checkWeekDay(cl,
						maisyu, dai1, dai2, dai3, dai4, dai5,
						nichiyou, getsuyou, kayou, suiyou, mokuyou, kinyou, doyou)) {
					return false;
				}
			} else {
				// DBレコードが曜日指定
				switch (Integer.parseInt(dto.getHuhWeekCd())) {
				case 1:
					// 日曜
					if (nichiyou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							return false;
						}
					}
					break;
				case 2:
					// 月曜
					if (getsuyou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							return false;
						}
					}
					break;
				case 3:
					// 火曜
					if (kayou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							return false;
						}
					}
					break;
				case 4:
					// 水曜
					if (suiyou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							return false;
						}
					}
					break;
				case 5:
					// 木曜
					if (mokuyou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							return false;
						}
					}
					break;
				case 6:
					// 金曜
					if (kinyou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							return false;
						}
					}
					break;
				case 7:
					// 土曜
					if (doyou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							return false;
						}
					}
					break;
				}
			}
		}

		return true;
	}

	/**
	 * 曜日ごとのチェックを行う
	 * @param cl 対象日
	 * @return true:OK,false:NG
	 */
	private boolean checkWeekDay(Calendar cl,
			boolean maisyu, boolean dai1, boolean dai2, boolean dai3, boolean dai4, boolean dai5,
			boolean nichiyou, boolean getsuyou, boolean kayou, boolean suiyou, boolean mokuyou, boolean kinyou, boolean doyou) {
		if (nichiyou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 1) {
				if (!this.checkWeekDayInMonth(cl, maisyu, dai1, dai2, dai3, dai4, dai5)) {
					return false;
				}
			}
		}
		if (getsuyou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 2) {
				if (!this.checkWeekDayInMonth(cl, maisyu, dai1, dai2, dai3, dai4, dai5)) {
					return false;
				}
			}
		}
		if (kayou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 3) {
				if (!this.checkWeekDayInMonth(cl, maisyu, dai1, dai2, dai3, dai4, dai5)) {
					return false;
				}
			}
		}
		if (suiyou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 4) {
				if (!this.checkWeekDayInMonth(cl, maisyu, dai1, dai2, dai3, dai4, dai5)) {
					return false;
				}
			}
		}
		if (mokuyou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 5) {
				if (!this.checkWeekDayInMonth(cl, maisyu, dai1, dai2, dai3, dai4, dai5)) {
					return false;
				}
			}
		}
		if (kinyou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 6) {
				if (!this.checkWeekDayInMonth(cl, maisyu, dai1, dai2, dai3, dai4, dai5)) {
					return false;
				}
			}
		}
		if (doyou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 7) {
				if (!this.checkWeekDayInMonth(cl, maisyu, dai1, dai2, dai3, dai4, dai5)) {
					return false;
				}
			}
		}
		return true;
	}

	/**
	 * 月内の曜日チェックを行う
	 * @param dto 既存レコード
	 * @return true:OK,false:NG
	 */
	private boolean checkWeekDayInMonth(HaUserHolidayTimeDto dto,
			boolean maisyu, boolean dai1, boolean dai2, boolean dai3, boolean dai4, boolean dai5) {
		if (maisyu || dto.getHuhEveryWeekFlg()) {
			return false;
		} else {
			if (dai1
					&& dto.getHuhFirstWeekFlg()) {
				return false;
			}
			if (dai2
					&& dto.getHuhSecondWeekFlg()) {
				return false;
			}
			if (dai3
					&& dto.getHuhThirdWeekFlg()) {
				return false;
			}
			if (dai4
					&& dto.getHuhFourthWeekFlg()) {
				return false;
			}
			if (dai5
					&& dto.getHuhFifthWeekFlg()) {
				return false;
			}
		}
		return true;
	}

//	/**
// 	 * 月内の曜日チェックを行う
//	 * @param cl 対象日
//	 * @return true:OK,false:NG
//	 */
//	private boolean checkWeekDayInMonth(Calendar cl,
//			boolean maisyu, boolean dai1, boolean dai2, boolean dai3, boolean dai4, boolean dai5) {
//		if (maisyu) {
//			// 毎週
//			return false;
//		} else {
//			if (dai1) {
//				// 第1曜日
//				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 1) {
//					return false;
//				}
//			}
//			if (dai2) {
//				// 第2曜日
//				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 2) {
//					return false;
//				}
//			}
//			if (dai3) {
//				// 第3曜日
//				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 3) {
//					return false;
//				}
//			}
//			if (dai4) {
//				// 第4曜日
//				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 4) {
//					return false;
//				}
//			}
//			if (dai5) {
//				// 第5曜日
//				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 5) {
//					return false;
//				}
//			}
//		}
//		return true;
//	}

	/**
	 * 文字列から日付のTimestampへ変換
	 * @param day 日付文字列（yyyy/MM/dd)
	 * @return Timestamp
	 * @throws ParseException
	 */
	private Timestamp getStringToDay(String day) throws ParseException {
		return GrDate.strToTimestamp(day, HmConst.FORMAT_YYYYMMDD);
	}

//	/**
//	 * start～endの中で、最初にシフトが発生する日を返す。
//	 * @param start 開始
//	 * @param end 終了
//	 * @param everyWeekFlg 毎週フラグ
//	 * @param firstWeekFlg 第１週フラグ
//	 * @param secondWeekFlg 第２週フラグ
//	 * @param thirdWeekFlg 第３週フラグ
//	 * @param fourthWeekFlg 第４週フラグ
//	 * @param fifthWeekFlg 第５週フラグ
//	 * @param sixWeekFlg 第６週フラグ
//	 * @param weekCd // 週コード
//	 * @return 最初にシフトが発生する日（存在しない場合はnull）
//	 */
//	public Timestamp getFirstActiveDate(
//			Timestamp start,
//			Timestamp end,
//			boolean everyWeekFlg,
//			boolean firstWeekFlg,
//			boolean secondWeekFlg,
//			boolean thirdWeekFlg,
//			boolean fourthWeekFlg,
//			boolean fifthWeekFlg,
//			int weekCd) {
//
//		Calendar cl = GrDate.cnvTimestamp2Calendar(start);
//
//		List<Integer> activeDayOfWeekInMonth = new ArrayList<Integer>();
//		if (everyWeekFlg || firstWeekFlg) activeDayOfWeekInMonth.add(1);
//		if (everyWeekFlg || secondWeekFlg) activeDayOfWeekInMonth.add(2);
//		if (everyWeekFlg || thirdWeekFlg) activeDayOfWeekInMonth.add(3);
//		if (everyWeekFlg || fourthWeekFlg) activeDayOfWeekInMonth.add(4);
//		if (everyWeekFlg || fifthWeekFlg) activeDayOfWeekInMonth.add(5);
//
//		while (end == null || GrDate.calendarToTimestamp(cl).before(end)) {
//			if (activeDayOfWeekInMonth.contains(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH))) {
//				if (cl.get(Calendar.DAY_OF_WEEK) == weekCd) {
//					return GrDate.calendarToTimestamp(cl);
//				}
//			}
//			cl.add(Calendar.DATE, 1);
//		}
//		if(GrDate.calendarToTimestamp(cl).equals(end)){
//			if (activeDayOfWeekInMonth.contains(cl.getActualMaximum(Calendar.DAY_OF_WEEK_IN_MONTH))) {
//				if (cl.get(Calendar.DAY_OF_WEEK) == weekCd) {
//					return GrDate.calendarToTimestamp(cl);
//				}
//			}
//		}
//
//		return null;
//	}
}
