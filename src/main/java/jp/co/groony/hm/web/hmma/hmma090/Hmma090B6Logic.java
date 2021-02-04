package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.dao.HaUserHolidayTimeDao;
import jp.co.groony.hm.dao.ShiftColorMapDao;
import jp.co.groony.hm.dao.ShiftPatternDao;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.ShiftColorMapDto;
import jp.co.groony.hm.dto.ShiftPatternDto;
import jp.co.groony.util.GrDate;

/**
 * シフトパターン設定 ロジック
 *
 * @author ube
 */
public class Hmma090B6Logic extends Hmma090Logic {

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

	/**
	 * 店員休日時間DAO
	 */
	public HaUserHolidayTimeDao haUserHolidayTimeDao;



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
	 * シフトパターンの登録
	 */
	public int updateShiftPattern(final Hmma090B6Page page) {


		ShiftPatternDto shiftPatternDto = new ShiftPatternDto();

		// 登録
		shiftPatternDto.setShift_pattern_cd(page.targetShiftPatternDto.getShift_pattern_cd());
		shiftPatternDto.setShift_pattern_nm(page.shift_pattern_nm);
		shiftPatternDto.setCompany_cd(page.getHansokuUserDto().getCompanyCd());
		shiftPatternDto.setColor_map_cd(page.color_map_cd);
		shiftPatternDto.setDisp_order(page.disp_order);
		shiftPatternDto.setDelete_flag(false);

		// 時刻関連のセット

		shiftPatternDto.setWork_start_time(page.work_start_time);
		shiftPatternDto.setWork_end_time(page.work_end_time);

		shiftPatternDto.setRest_start_time(page.rest_start_time);
		shiftPatternDto.setRest_end_time(page.rest_end_time);
		if (page.rest_start_time != null && page.rest_end_time != null) {
			page.breakTime = GrDate.differenceMinutes(page.rest_end_time, page.rest_start_time);
		}
		shiftPatternDto.setBreak_minutes(page.breakTime);

		shiftPatternDto.setRest_start_time2(page.rest_start_time2);
		shiftPatternDto.setRest_end_time2(page.rest_end_time2);
		if (page.rest_start_time2 != null && page.rest_end_time2 != null) {
			page.breakTime2 = GrDate.differenceMinutes(page.rest_end_time2, page.rest_start_time2);
		}
		shiftPatternDto.setBreak_minutes2(page.breakTime2);

		shiftPatternDto.setRest_start_time3(page.rest_start_time3);
		shiftPatternDto.setRest_end_time3(page.rest_end_time3);
		if (page.rest_start_time3 != null && page.rest_end_time3 != null) {
			page.breakTime3 = GrDate.differenceMinutes(page.rest_end_time3, page.rest_start_time3);
		}
		shiftPatternDto.setBreak_minutes3(page.breakTime3);

		shiftPatternDto.setOther_start_time(page.other_start_time);
		shiftPatternDto.setOther_end_time(page.other_end_time);

		shiftPatternDto.setImpossible_first_start_time(page.impossible_first_start_time);
		shiftPatternDto.setImpossible_first_end_time(page.impossible_first_end_time);
		shiftPatternDto.setImpossible_second_start_time(page.impossible_second_start_time);
		shiftPatternDto.setImpossible_second_end_time(page.impossible_second_end_time);

		shiftPatternDto.setEvening_overtime(page.evening_overtime);
		shiftPatternDto.setMorning_overtime(page.morning_overtime);

//		shiftPatternDto.setBuffer_overtime(page.deemed_overTime);

//		// 出勤・退勤時刻の整合性チェック
//		if ( GrDate.checkTime(shiftPatternDto.getWork_start_time(), shiftPatternDto.getWork_end_time()) == true ) {
//			List<Object> msglist = new ArrayList<Object>();
//			msglist.add("登録");
//			throw new SRuntimeException("Eapp1602", msglist.toArray());
//		}
//
//		// 休憩時刻の入力チェック
//		if( ( shiftPatternDto.getRest_start_time() == null && shiftPatternDto.getRest_end_time() != null ) ||
//			( shiftPatternDto.getRest_start_time() != null && shiftPatternDto.getRest_end_time() == null ) ){
//			List<Object> msglist = new ArrayList<Object>();
//			msglist.add("休憩時間");
//			msglist.add("開始・終了");
//			throw new SRuntimeException("Eapp1918", msglist.toArray());
//		}
//
//		// 休憩開始・終了時刻の整合性チェック
//		if( shiftPatternDto.getRest_start_time() != null && shiftPatternDto.getRest_end_time() != null ){
//			if ( GrDate.checkTime(shiftPatternDto.getRest_start_time(), shiftPatternDto.getRest_end_time()) == true ) {
//				List<Object> msglist = new ArrayList<Object>();
//				msglist.add("休憩時間");
//				msglist.add("休憩");
//				throw new SRuntimeException("Eapp1603", msglist.toArray());
//			}
//		}
//
//		// 折衝・その他時刻の入力チェック
//		if( ( shiftPatternDto.getOther_start_time() == null && shiftPatternDto.getOther_end_time() != null ) ||
//			( shiftPatternDto.getOther_start_time() != null && shiftPatternDto.getOther_end_time() == null ) ){
//			List<Object> msglist = new ArrayList<Object>();
//			msglist.add("折衝・その他");
//			msglist.add("開始・終了");
//			throw new SRuntimeException("Eapp1918", msglist.toArray());
//		}
//
//		// 折衝・その他開始・終了時刻の整合性チェック
//		if( shiftPatternDto.getOther_start_time() != null && shiftPatternDto.getOther_end_time() != null ){
//			if ( GrDate.checkTime(shiftPatternDto.getOther_start_time(), shiftPatternDto.getOther_end_time()) == true ) {
//				List<Object> msglist = new ArrayList<Object>();
//				msglist.add("折衝・その他");
//				msglist.add("折衝・その他");
//				throw new SRuntimeException("Eapp1603", msglist.toArray());
//			}
//		}
//
//		// 予約不可時刻1の入力チェック
//		if( ( shiftPatternDto.getImpossible_first_start_time() == null && shiftPatternDto.getImpossible_first_end_time() != null ) ||
//			( shiftPatternDto.getImpossible_first_start_time() != null && shiftPatternDto.getImpossible_first_end_time() == null ) ){
//			List<Object> msglist = new ArrayList<Object>();
//			msglist.add("予約不可時間1");
//			msglist.add("開始・終了");
//			throw new SRuntimeException("Eapp1918", msglist.toArray());
//		}
//
//		// 予約不可開始・終了時刻1の整合性チェック
//		if( shiftPatternDto.getImpossible_first_start_time() != null && shiftPatternDto.getImpossible_first_end_time() != null ){
//			if ( GrDate.checkTime(shiftPatternDto.getImpossible_first_start_time(), shiftPatternDto.getImpossible_first_end_time()) == true ) {
//				List<Object> msglist = new ArrayList<Object>();
//				msglist.add("予約不可時間1");
//				msglist.add("予約不可");
//				throw new SRuntimeException("Eapp1603", msglist.toArray());
//			}
//		}
//
//		// 予約不可時刻2の入力チェック
//		if( ( shiftPatternDto.getImpossible_second_start_time() == null && shiftPatternDto.getImpossible_second_end_time() != null ) ||
//			( shiftPatternDto.getImpossible_second_start_time() != null && shiftPatternDto.getImpossible_second_end_time() == null ) ){
//			List<Object> msglist = new ArrayList<Object>();
//			msglist.add("予約不可時間2");
//			msglist.add("開始・終了");
//			throw new SRuntimeException("Eapp1918", msglist.toArray());
//		}
//
//		// 予約不可開始・終了時刻1の整合性チェック
//		if( shiftPatternDto.getImpossible_second_start_time() != null && shiftPatternDto.getImpossible_second_end_time() != null ){
//			if ( GrDate.checkTime(shiftPatternDto.getImpossible_second_start_time(), shiftPatternDto.getImpossible_second_end_time()) == true ) {
//				List<Object> msglist = new ArrayList<Object>();
//				msglist.add("予約不可時間2");
//				msglist.add("予約不可");
//				throw new SRuntimeException("Eapp1603", msglist.toArray());
//			}
//		}

		shiftPatternDto.setReg_user(page.targetShiftPatternDto.getReg_user());
		shiftPatternDto.setReg_date(page.targetShiftPatternDto.getReg_date());
		shiftPatternDto.setUpd_user(page.getHansokuUserDto().getHaUserId());
		shiftPatternDto.setUpd_date(GrDate.getSysTimestamp());

		int cnt;

		try {
			cnt = shiftPatternDao.update(shiftPatternDto);

			// 未来日のシフトも更新する
			List<HaUserHolidayTimeDto> lstHolidayTime =
				haUserHolidayTimeDao.selectListByShiftPatternCdFuture(shiftPatternDto.getCompany_cd(), shiftPatternDto.getShift_pattern_cd());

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
				haUserHolidayTimeDao.update(holidayTime);
			}
		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

}
