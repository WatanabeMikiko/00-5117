package jp.co.groony.hm.web.hmma.hmma090;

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
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.ShiftColorMapDto;
import jp.co.groony.hm.dto.ShiftPatternDto;
import jp.co.groony.util.GrDate;

/**
 * シフトパターン設定 ロジック
 *
 * @author a.satou
 */
public class Hmma090B11Logic extends Hmma090Logic {

	// /*----------------------------------------------*/
	// /* メンバ変数 */
	// /*----------------------------------------------*/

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
	 * 対象スタッフ、対象日付の日付指定レコードを削除
	 *
	 * @param companyCd
	 * @param huhOfficeCcd
	 * @param huhUserId
	 * @param targetday
	 * @return
	 */
	public int deleteAssignDateByHuhUserIdHuhDay(Integer companyCd, Integer huhOfficeCcd, String huhUserId, Timestamp targetday) {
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
//			if(haUserHolidayTimeDto.getHuhEveryWeekFlg()){ //毎週フラグ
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
//					haUserHolidayTimeDto.setHuhDay(GrDate.getNextWeekDay(GrDate.addDate(targetday, 1),
//							Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd())));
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
//					haUserHolidayTimeDto.setHuhEndDay(GrDate.getPrevWeekDay(GrDate.addDate(targetday, -1),
//							Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd())));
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
//					haUserHolidayTimeDto.setHuhEndDay(GrDate.getPrevWeekDay(GrDate.addDate(targetday, -1),
//							Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd())));
//					//開始日付 <= 終了日付の場合だけ登録
//					if (haUserHolidayTimeDto.getHuhDay() != null
//							&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//						this.holidayTimeDao.insert(haUserHolidayTimeDto);
//					}
//
////					//対象日付の翌日を期間開始にして登録
////					haUserHolidayTimeDto.setHuhDay(GrDate.addDate(targetday, 1));
//					//対象日付から次の予定日を期間開始にして登録
//					haUserHolidayTimeDto.setHuhDay(GrDate.getNextWeekDay(GrDate.addDate(targetday, 1),
//							Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd())));
//					haUserHolidayTimeDto.setHuhEndDay(targetday);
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
//						haUserHolidayTimeDto.setHuhDay(GrDate.getNextWeekDay(GrDate.addDate(targetday, 1),
//								Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd()), weekFlg));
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

	/**
	 * シフトパターンDAO
	 */
	public ShiftPatternDao shiftPatternDao;

	/**
	 * シフトパターン色マップDAO
	 */
	public ShiftColorMapDao shiftColorMapDao;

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
	public int insShiftPattern(final Hmma090B11Page page) {

		ShiftPatternDto shiftPatternDto = new ShiftPatternDto();

		// 登録
		shiftPatternDto.setShift_pattern_cd(shiftPatternDao.getNextvalShiftPatternCdSeq());
		shiftPatternDto.setShift_pattern_nm(page.shift_pattern_nm);
		shiftPatternDto.setCompany_cd(page.getHansokuUserDto().getCompanyCd());
		shiftPatternDto.setColor_map_cd(page.color_map_cd);
		shiftPatternDto.setDisp_order(page.disp_order);

		shiftPatternDto.setWork_start_time(page.huhWorkStartTime);
		shiftPatternDto.setWork_end_time(page.huhWorkEndTime);

		shiftPatternDto.setRest_start_time(page.huhRestStartTime);
		shiftPatternDto.setRest_end_time(page.huhRestEndTime);

		shiftPatternDto.setOther_start_time(page.huhOtherStartTime);
		shiftPatternDto.setOther_end_time(page.huhOtherEndTime);

		shiftPatternDto.setImpossible_first_start_time(page.huhReservationImpossibleFirstStartTime);
		shiftPatternDto.setImpossible_first_end_time(page.huhReservationImpossibleFirstEndTime);

		shiftPatternDto.setImpossible_second_start_time(page.huhReservationImpossibleSecondStartTime);
		shiftPatternDto.setImpossible_second_end_time(page.huhReservationImpossibleSecondEndTime);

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


		shiftPatternDto.setReg_user(page.getHansokuUserDto().getHaUserId());
		shiftPatternDto.setReg_date(GrDate.getSysTimestamp());
		shiftPatternDto.setUpd_user(page.getHansokuUserDto().getHaUserId());
		shiftPatternDto.setUpd_date(GrDate.getSysTimestamp());

		int cnt;

		try {
			cnt = shiftPatternDao.insert(shiftPatternDto);
		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

}
