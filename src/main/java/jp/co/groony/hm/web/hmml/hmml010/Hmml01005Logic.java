/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約日時選択 ロジック
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ChangeDateTimeDao;
import jp.co.groony.hm.dao.ChangeDateTimeOpenDateDao;
import jp.co.groony.hm.dao.GoodsReservationDatetimeDao;
import jp.co.groony.hm.dto.ChangeDateTimeDto;
import jp.co.groony.hm.dto.ChangeDateTimeOpenDateDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsReservationDatetimeDto;
import jp.co.groony.hm.dto.GoodsSpecificEquipmentDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationSpecificEquipmentDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.dto.SpecificEquipmentQuantityDto;
import jp.co.groony.hm.logic.ReservationComparator;
import jp.co.groony.util.GrDate;

/**
 * PC用会員ページ － 予約日時選択 ロジック
 *
 * @author kakuta
 *
 */
public class Hmml01005Logic extends Hmml010Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 営業時間 Dao
	 */
	public transient ChangeDateTimeDao changeDateTimeDao;

	/**
	 * 営業時間[日付指定]DAO
	 */
	public transient ChangeDateTimeOpenDateDao changeDateTimeOpenDateDao;

	/**
	 * 商品予約可能日時 DAO
	 */
	public transient GoodsReservationDatetimeDao goodsReservationDatetimeDao;

	//	/**
//	 * 一番早い営業開始時刻
//	 */
//	public Time fastOpenTime;
//
//	/**
//	 * 一番遅い営業終了時刻(終了時刻が翌日であることを考慮していない)
//	 */
//	public Time lateCloseTime;
//
//	/**
//	 * 一番早い営業開始時刻(Calendar)
//	 */
//	public Calendar calFastOpenTime;
//
//	/**
//	 * 一番遅い営業終了時刻(Calendar)(終了時刻が翌日であることを考慮済み)
//	 */
//	public Calendar calLateCloseTime;
//	/**
//	 * 翌日営業終了フラグ
//	 */
//	public boolean nextDayCloseFlag = false;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 一番早い営業開始時刻と一番遅い営業終了時刻を設定
	 * @param fastOpenTime		一番早い営業開始時刻
	 * @param lateCloseTime		一番遅い営業終了時刻
	 */
	public void setOpenCloseTime(Time fastOpenTime, Time lateCloseTime) {
		// ローカルにコピー
		this.fastOpenTime = fastOpenTime;
		this.lateCloseTime = lateCloseTime;
	}

	/**
	 * 一番早い営業開始時刻と一番遅い営業終了時刻を初期化
	 * @param page			ページクラス
	 * @param companyCd		会社ｺｰﾄﾞ
	 * @param officeCd		店舗ｺｰﾄﾞ
	 * @param dispStartDate	表示開始日
	 * @param dispEndDate	表示終了日
	 */
	public void initOpenCloseTime(Hmml01005Page page, Integer companyCd, Integer officeCd,  Date dispStartDate, Date dispEndDate) {
		ChangeDateTimeDto cdtDto = this.getStartAndEndTime(page, companyCd, officeCd, dispStartDate, dispEndDate);
		page.fastOpenTime = cdtDto.getCdtStartTime();
		page.lateCloseTime = cdtDto.getCdtEndTime();

		// ローカルにコピー
		this.fastOpenTime = cdtDto.getCdtStartTime();
		this.lateCloseTime = cdtDto.getCdtEndTime();
	}

	/**
	 * 一番早い営業開始時刻と一番遅い営業終了時刻を取得
	 * (ChangeDateTimeDto中の 曜日コード、定休日フラグ、営業日切替時間、登録/更新日付 は設定しない)
	 * @param page			ページクラス
	 * @param companyCd		会社ｺｰﾄﾞ
	 * @param officeCd		店舗ｺｰﾄﾞ
	 * @param dispStartDate	表示開始日
	 * @param dispEndDate	表示終了日
	 * @return ChangeDateTimeDto cdt_start_timeに開始時刻、cdt_end_timeに終了時刻を設定する
	 */
	protected ChangeDateTimeDto getStartAndEndTime(Hmml01005Page page, Integer companyCd, Integer officeCd, Date dispStartDate, Date dispEndDate) {
		ChangeDateTimeDto changeDateTimeDto = new ChangeDateTimeDto();
		changeDateTimeDto.setCompanyCd(companyCd);
		changeDateTimeDto.setOfficeCd(officeCd);

		Time stTime = this.changeDateTimeDao.selFastRsvTimeByCompanyCdOfficeCd(companyCd, officeCd);
		Time edTime = this.changeDateTimeDao.selEndRsvTimeByCompanyCdOfficeCd(companyCd, officeCd);

		Time stTimeOd = this.changeDateTimeOpenDateDao.selFastRsvTimeByCompanyCdOfficeCdOpenDatePeriod(companyCd, officeCd, dispStartDate, dispEndDate);
		Time edTimeOd = this.changeDateTimeOpenDateDao.selEndRsvTimeByCompanyCdOfficeCdOpenDatePeriod(companyCd, officeCd, dispStartDate, dispEndDate);

		if (stTimeOd != null && stTime.compareTo(stTimeOd) > 0) {
			stTime = stTimeOd;
		}

		if (edTimeOd != null && edTime.compareTo(edTimeOd) < 0) {
			edTime = edTimeOd;
		}

		changeDateTimeDto.setCdtStartTime(stTime);
		changeDateTimeDto.setCdtEndTime(edTime);

		// 予約可能終了時間が翌日となるデータを検索し、存在すれば一番遅い予約可能終了時間とする
		Time nextDayEdTime = this.changeDateTimeDao.selEndRsvTimeNextDayByCompanyCdOfficeCd(companyCd, officeCd);
		Time nextDayEdTimeOd = this.changeDateTimeOpenDateDao.selEndRsvTimeNextDayByCompanyCdOfficeCdOpenDatePeriod(companyCd, officeCd, dispStartDate, dispEndDate);
		if(null != nextDayEdTime || null != nextDayEdTimeOd) {
			page.nextDayCloseFlag = true;
			if (nextDayEdTimeOd == null) {
				changeDateTimeDto.setCdtEndTime(nextDayEdTime);
			} else if (nextDayEdTime == null) {
				changeDateTimeDto.setCdtEndTime(nextDayEdTimeOd);
			} else if (nextDayEdTime.compareTo(nextDayEdTimeOd) > 0) {
				changeDateTimeDto.setCdtEndTime(nextDayEdTime);
			} else {
				changeDateTimeDto.setCdtEndTime(nextDayEdTimeOd);
			}
		} else {
			page.nextDayCloseFlag = false;
		}

		return changeDateTimeDto;
	}

	/**
	 * 予約日の営業開始時刻と営業終了時刻を設定
	 * @param page	Hmml01002Page
	 * @param 予約日
	 */
	public void setReservDayOpenCloseTime(Hmml01005Page page, Timestamp reservDate) {

		 // 一番早い営業開始時刻
		page.calFastOpenTime = GrDate.cnvTimestampTime2Calendar(reservDate, page.fastOpenTime);

		 // 一番遅い営業終了時刻 (翌日を考慮)
		page.calLateCloseTime = GrDate.cnvTimestampTime2Calendar(reservDate, page.lateCloseTime);

		// 終了時刻が開始時刻より前の場合は翌日にする
		if (true == page.nextDayCloseFlag)
			page.calLateCloseTime.add(Calendar.DATE, 1);

		// ローカルにコピー
		this.calFastOpenTime = (Calendar)page.calFastOpenTime.clone();
		this.calLateCloseTime = (Calendar)page.calLateCloseTime.clone();
		this.nextDayCloseFlag = page.nextDayCloseFlag;
	}

	/**
	 * 予約不可能日(30日より前)データを作成し返す
	 *
	 * @param reservationDate	予約年月日
	 * @param reservMinuteValue	予約時間単位(単位は分)
	 * @return List 予約タイムリスト
	 */
	public List<ReservationTimeDto> getOverDayData(Timestamp reservationDate, int reservMinuteValue) {

		List<ReservationTimeDto> rsvTimeList = new ArrayList<ReservationTimeDto>();
		Calendar startTime = (Calendar)this.calFastOpenTime.clone();
		// 営業開始時刻の調整(分を5分単位にまるめる)
		int stMm = startTime.get(Calendar.MINUTE);
		int diffMm = (stMm / reservMinuteValue) * reservMinuteValue;
		if(0 < (stMm % reservMinuteValue)) {
			diffMm += reservMinuteValue;
		}
		startTime.set(Calendar.MINUTE, diffMm);

		Calendar endTime = (Calendar)this.calLateCloseTime.clone();
		startTime.set(Calendar.SECOND, 0);
		endTime.set(Calendar.SECOND, 0);
		long diff = endTime.getTimeInMillis() - startTime.getTimeInMillis();
		diff = diff / 60000;	// 秒以下切捨て
		int cnt = (int)(diff / reservMinuteValue);
		if(0 < (diff % reservMinuteValue))
			cnt++;

		ReservationTimeDto timeTable = new ReservationTimeDto();
		timeTable.setDate(reservationDate);
		timeTable.setStartTime(new Timestamp(this.fastOpenTime.getTime()));
		timeTable.setEndTime(new Timestamp(this.lateCloseTime.getTime()));
		timeTable.setReservStatusNgOverDay();	// 予約不可能日(30日より前)
		timeTable.setRowHeight(cnt);
		rsvTimeList.add(timeTable);
		return rsvTimeList;
	}

//	/**
//	 * 休業日/担当スタッフ 休日データを作成し返す
//	 *
//	 * @param reservationDate	予約年月日
//	 * @param staff				担当スタッフ 休日
//	 * @param reservMinuteValue	予約時間単位(単位は分)
//	 * @return List 予約タイムリスト
//	 */
//	private List<ReservationTimeDto> getHolidayData(Timestamp reservationDate, boolean staff, int reservMinuteValue) {
//
//		List<ReservationTimeDto> rsvTimeList = new ArrayList<ReservationTimeDto>();
//		Calendar startTime = (Calendar)this.calFastOpenTime.clone();
//		// 営業開始時刻の調整(分を5分単位にまるめる)
//		int stMm = startTime.get(Calendar.MINUTE);
//		int diffMm = (stMm / reservMinuteValue) * reservMinuteValue;
//		if(0 < (stMm % reservMinuteValue)) {
//			diffMm += reservMinuteValue;
//		}
//		startTime.set(Calendar.MINUTE, diffMm);
//
//		Calendar endTime = (Calendar)this.calLateCloseTime.clone();
//		startTime.set(Calendar.SECOND, 0);
//		endTime.set(Calendar.SECOND, 0);
//		long diff = endTime.getTimeInMillis() - startTime.getTimeInMillis();
//		diff = diff / 60000;	// 秒以下切捨て
//		int cnt = (int)(diff / reservMinuteValue);
//		if(0 < (diff % reservMinuteValue))
//			cnt++;
//
//		ReservationTimeDto timeTable = new ReservationTimeDto();
//		timeTable.setDate(reservationDate);
//		timeTable.setStartTime(new Timestamp(this.fastOpenTime.getTime()));
//		timeTable.setEndTime(new Timestamp(this.lateCloseTime.getTime()));
//		if(staff)
//			timeTable.setReservStatusNgHolidayStaff();	// 担当スタッフ 休日
//		else
//			timeTable.setReservStatusNgHoliday();		// 休業日
//		timeTable.setRowHeight(cnt);
//		rsvTimeList.add(timeTable);
//		return rsvTimeList;
//	}

//	/**
//	 * 指定された日付の営業時間を5分間隔で予約可能判定し予約タイムリストを返す
//	 *
//	 * @param companyCd				会社コード
//	 * @param officeCd				オフィスコード
//	 * @param hansokuUserDto		販売促進ユーザDto
//	 * @param reservationDate		予約年月日
//	 * @param calStTime				営業開始時間
//	 * @param calEdTime				営業終了時間
//	 * @param reservMarginValue		予約マージン数
//	 * @param reservMinuteValue		予約時間単位(単位は分)
//	 * @param totalWorkTime			サービス作業時間
//	 * @param psmReservationImpossibleOnTime	オンタイムから予約不可時間
//	 * @param seatCount				店舗座席数
//	 * @param rsvDtoList			当日の全予約
//	 * @param tmLastReserveTime     最終予約可能時間
//	 * @param notNominateCapacity	指名なしの対応可能人数
//	 * @param allStaffCapacityCheck	trueのとき、対象時間帯の予約数と全スタッフの対応可能人数の比較チェックをする(#3861)。hansokuUserReservationMap()から呼ばれた場合はfalse。
//	 * @param goodsIdList			選択商品リスト
//	 * @return List 予約可否判定結果を含む予約Dto(ReservationDto)リスト
//	 */
//	private List<ReservationTimeDto> getJudgeResrvTimeList(Integer companyCd, Integer officeCd, HansokuUserDto hansokuUserDto, Timestamp reservationDate,
//			Calendar calCdtStTime, Calendar calCdtEdTime, int reservMarginValue, int reservMinuteValue,
//			Calendar totalWorkTime, int psmReservationImpossibleOnTime, int seatCount, List<ReservationDto> rsvDtoList
//			, Timestamp tmLastReserveTime, int notNominateCapacity, boolean allStaffCapacityCheck, List<String> goodsIdList) throws ParseException {
//
//		// 休日判定 お店の休業日
//		if(isHoliday(companyCd, officeCd, reservationDate)) {
//			// 休業日 データ設定
//			return getHolidayData(reservationDate, false, reservMinuteValue);
//		}
//		// 休日判定 担当スタッフの休み
//		if(null != hansokuUserDto && isStaffHoliday(companyCd, officeCd, hansokuUserDto.getHaUserId(), reservationDate)) {
//			// 担当スタッフ 休日データ設定
//			return getHolidayData(reservationDate, true, reservMinuteValue);
//		}
//
//		List<HaUserHelpDto> lstOtherHelpUser = new ArrayList<HaUserHelpDto>();
//		List<HaUserHelpDto> lstHelpUser = new ArrayList<HaUserHelpDto>();
//		int nExistOffice = 0;
//		if (hansokuUserDto != null) {
//    		// 他店舗ヘルプ状況を取得する
//    		lstOtherHelpUser = this.haUserHelpDao.selectListByOtherOfficeHelp(
//    				companyCd, officeCd, hansokuUserDto.getHaUserId(), reservationDate);
//    		// 自店舗ヘルプ担当者を取得する
//    		lstHelpUser = this.haUserHelpDao.selectListByHelpUser(
//    				companyCd, officeCd, hansokuUserDto.getHaUserId(), reservationDate);
//    		// 他店舗所属はヘルプユーザとみなす
//    		nExistOffice = tenpoGroupMappingDao.existByHaUserIdOfficeCd(companyCd, officeCd, hansokuUserDto.getHaUserId());
//		}
//		boolean isHelpUser = nExistOffice == 0 ? true:false;
//
//		Calendar workTime = (Calendar)calCdtEdTime.clone();				// 営業終了時刻までにサービスを完了させるための作業開始時刻
//		if (totalWorkTime != null) {
//    		workTime.add(Calendar.HOUR_OF_DAY, -1 * totalWorkTime.get(Calendar.HOUR_OF_DAY));
//    		workTime.add(Calendar.MINUTE, -1 * totalWorkTime.get(Calendar.MINUTE));
//    		workTime.add(Calendar.SECOND, -1 * totalWorkTime.get(Calendar.SECOND));
//		}
//
//		Timestamp currentTs = GrDate.getSysTimestamp();
//		boolean todayFlag = reservationDate.equals(GrDate.rdownTimestamp(currentTs, "HOUR"));
//		Calendar currentTime = GrDate.cnvTimestamp2Calendar(currentTs);
//		Calendar rioTime = (Calendar)currentTime.clone();
//		rioTime.add(Calendar.HOUR, psmReservationImpossibleOnTime);
//
//		 // 一番早い営業開始時刻
//		Calendar startTime = GrDate.cnvTimestampTime2Calendar(reservationDate, this.fastOpenTime);
//		 // 一番遅い営業終了時刻 (翌日を考慮)
//		Calendar endTime= GrDate.cnvTimestampTime2Calendar(reservationDate, this.lateCloseTime);
//		// 終了時刻が開始時刻より前の場合は翌日にする
//		if (true == this.nextDayCloseFlag)
//			endTime.add(Calendar.DATE, 1);
//
//		// 予約受付開始時間の調整(分を予約時間単位にまるめる)
//		int stMm = startTime.get(Calendar.MINUTE);
//		int diffMm = (stMm / reservMinuteValue) * reservMinuteValue;
//		if(0 < (stMm % reservMinuteValue)) {
//			diffMm += reservMinuteValue;
//		}
//		startTime.set(Calendar.MINUTE, diffMm);
//
//		List<ReservationTimeDto> rsvTimeList = new ArrayList<ReservationTimeDto>();
//
//   		// 当日分の出勤レコード
//		HaUserHolidayTimeDto[] workdayList = null;
//   		// 前日分の出勤レコード
//		HaUserHolidayTimeDto[] beforeDateWorkdayList = null;
//
//		//勤怠管理が有効か判断
//		boolean haUserAttendanceEnable = this.haUserHolidayLogic.isHaUserAttendanceEnable(companyCd);
//
//		if (hansokuUserDto != null) {
//
//    		// 予約日「当日」分のシフト
//    		Date dtDate = null;
//    		try {
//    			dtDate = GrDate.timestampToDate(reservationDate);
//    		} catch(ParseException e) {}
//
//    		workdayList = this.haUserHolidayTimeDao.selectHaUserWorkdayList(companyCd, officeCd, hansokuUserDto.getHaUserId(), dtDate, dtDate);
//
//    		// 予約日「前日」分のシフト
//    		// （時間が翌日（24時以降）になる予約のため）
//    		Timestamp beforeDate = GrDate.addDate(reservationDate, -1);
//    		try {
//    			dtDate = GrDate.timestampToDate(beforeDate);
//    		} catch(ParseException e) {}
//
//    		beforeDateWorkdayList = this.haUserHolidayTimeDao.selectHaUserWorkdayList(companyCd, officeCd, hansokuUserDto.getHaUserId(), dtDate, dtDate);
//		}
//
//		//１営業日分の予約タイムリストを作成する
//		while( startTime.before(endTime) ) {
//			ReservationTimeDto timeTable = new ReservationTimeDto();
//
//			timeTable.setDate(reservationDate);
//			timeTable.setStartTime(new Timestamp(startTime.getTimeInMillis()));
//
//			// 予約可能判定フラグ設定
//			if(todayFlag && startTime.before(currentTime)) {
//				timeTable.setReservStatusNgPassed();	// 過去の時刻は予約不可能
//			}
//
//			// 営業開始時間外
//			else if(startTime.before(calCdtStTime)) {
//				timeTable.setReservStatusNgBefore();
//			}
//
//			// 営業終了時間外
//			else if(startTime.equals(calCdtEdTime) || startTime.after(calCdtEdTime)) {
//				timeTable.setReservStatusNgAfter();
//			}
//			else if (hansokuUserDto != null) {
//
//				// 予約終了時刻
//				Calendar rsvEndTime = (Calendar)startTime.clone();
//				rsvEndTime.add(Calendar.HOUR_OF_DAY, totalWorkTime.get(Calendar.HOUR_OF_DAY));
//				rsvEndTime.add(Calendar.MINUTE,  totalWorkTime.get(Calendar.MINUTE));
//				rsvEndTime.add(Calendar.SECOND,  totalWorkTime.get(Calendar.SECOND));
//
//				Timestamp tmStart = new Timestamp(startTime.getTimeInMillis());
//				Timestamp tmEnd = new Timestamp(rsvEndTime.getTimeInMillis());
//
//				if (!this.haUserHolidayLogic.isNotImpossibleReserveTimeSpan(
//						companyCd,
//						officeCd,
//						hansokuUserDto.getHaUserId(),
//						reservationDate,
//						tmStart,
//						tmEnd, workdayList, beforeDateWorkdayList, haUserAttendanceEnable)) {
//					//	担当者の予約不可時間に該当する場合
//					timeTable.setReservStatusNotTimeStaff();
//				} else {
//
//					//担当者が他店へヘルプ中、またはヘルプユーザで予約不可
//					if (!this.haUserHolidayLogic.helpStaffCheck(lstOtherHelpUser, tmStart, tmEnd, isHelpUser, lstHelpUser, reservationDate)) {
//						timeTable.setReservStatusNotTimeStaff();
//					}
//				}
//			}
//
//			//最終予約可能時間を超えている
//			if(null != tmLastReserveTime && timeTable.getReservStatus().equals(ReservStatus.OK)) {
//				Calendar calLastReserveTime = Calendar.getInstance();
//				calLastReserveTime.setTimeInMillis(tmLastReserveTime.getTime());
//				calLastReserveTime.set(Calendar.YEAR, startTime.get(Calendar.YEAR));
//				calLastReserveTime.set(Calendar.MONTH, startTime.get(Calendar.MONTH));
//				calLastReserveTime.set(Calendar.DAY_OF_MONTH, startTime.get(Calendar.DAY_OF_MONTH));
//				if(startTime.after(calLastReserveTime)) {
//					timeTable.setReservStatusNgPassed();	// 予約不可
//				}
//			}
//
//			if(timeTable.getReservStatus().equals(ReservStatus.OK)) {
//				// 作業開始時刻チェック(営業時間内に作業が終了するか)
//				if(timeTable.isReservation() && startTime.after(workTime)) {
//					timeTable.setReservStatusNgOverTime();	//営業時間内に作業が終了しないため予約不可能
//				}// オンタイムから予約不可時間
//				else if(todayFlag && startTime.before(rioTime)) {
//					timeTable.setReservStatusNgImpossibleOnTime();
//				}
//			}
//
//			startTime.add(Calendar.MINUTE, reservMinuteValue);	// 予約時間単位加算
//
//			// 営業終了時刻は超えるかチェック
//			if(startTime.after(endTime)) {
//				timeTable.setEndTime(new Timestamp(endTime.getTimeInMillis()));	// 営業終了時刻が終了時刻
//			} else {
//				timeTable.setEndTime(new Timestamp(startTime.getTimeInMillis()));
//			}
//
//			rsvTimeList.add(timeTable);
//		}	// End of for
//
//		// 値が0の場合は座席数指定なしと見なす(座席数による制限なし)
//		if(reservMarginValue < seatCount) {
//			seatCount -= reservMarginValue;	// マージン数を減算
//		}
//
//		// バグ・障害 #3861 対応
//		// 全スタッフの対応可能人数を算出。ただし、当日お休みのスタッフは除外
//		List<HansokuUserDto> hansokuUserList = null;
//		if (allStaffCapacityCheck) {
//
//			//当日対応可能スタッフ
//    		//スタッフ取得の条件に対応可能商品を含めない（全予約と商品対応可能スタッフの対応可能人数を比較していたため、空きがあるのに予約が取れない）
//    		//指名無しの場合は商品対応できるスタッフが居るか確認
//       		if (hansokuUserDto == null) {
//       			hansokuUserList = this.haUserHolidayLogic.getHansokuUserAndHelp(companyCd, officeCd, goodsIdList, calCdtStTime, calCdtEdTime, true);
//       			if (hansokuUserList == null || hansokuUserList.size() == 0) {
//       				hansokuUserList = new ArrayList<HansokuUserDto>();
//       			} else {
//           			hansokuUserList = this.haUserHolidayLogic.getHansokuUserAndHelp(companyCd, officeCd, null, calCdtStTime, calCdtEdTime, true);
//       			}
//       		} else {
//       			hansokuUserList = this.haUserHolidayLogic.getHansokuUserAndHelp(companyCd, officeCd, null, calCdtStTime, calCdtEdTime, true);
//       		}
//
//			if (hansokuUserList != null) {
//
//        		for(HansokuUserDto haUserDto : hansokuUserList) {
//
//        			// 店員の予約不可チェックフラグ
//        			haUserDto.setNotImpossibleReserveDay(this.haUserHolidayLogic.isNotImpossibleReserveDate(
//                    				companyCd,
//                    				officeCd,
//                    				haUserDto.getHaUserId(),
//                    				reservationDate));
//
//            		Date dtDate = null;
//            		try {
//            			dtDate = GrDate.timestampToDate(reservationDate);
//            		} catch(ParseException e) {}
//
//            		// 予約日「当日」分のシフト
//            		haUserDto.setWorkdayList(this.haUserHolidayTimeDao.selectHaUserWorkdayList(companyCd, officeCd, haUserDto.getHaUserId(), dtDate, dtDate));
//
//            		// 予約日「前日」分のシフトでチェックする
//            		// （時間が翌日（24時以降）になる予約のため）
//            		Timestamp beforeDate = GrDate.addDate(reservationDate, -1);
//            		try {
//            			dtDate = GrDate.timestampToDate(beforeDate);
//            		} catch(ParseException e) {}
//
//            		// 前日分の出勤レコード
//            		haUserDto.setBeforeDateWorkdayList(this.haUserHolidayTimeDao.selectHaUserWorkdayList(companyCd, officeCd, haUserDto.getHaUserId(), dtDate, dtDate));
//
//            		// 他店舗ヘルプ状況を取得する
//            		haUserDto.setLstOtherHelpUser(this.haUserHelpDao.selectListByOtherOfficeHelp(companyCd, officeCd, haUserDto.getHaUserId(), reservationDate));
//
//            		// 自店舗ヘルプ担当者を取得する
//            		haUserDto.setLstHelpUser(this.haUserHelpDao.selectListByHelpUser(companyCd, officeCd, haUserDto.getHaUserId(), reservationDate));
//
//            		// 他店舗所属はヘルプユーザとみなす
//            		int eo = tenpoGroupMappingDao.existByHaUserIdOfficeCd(companyCd, officeCd, haUserDto.getHaUserId());
//            		haUserDto.setHelpUser(eo == 0 ? true:false);
//        		}
//
//            	int allStaffCapacity = 0;	// 全スタッフ対応可能人数合計値
//            	int resrvCapacity = 0;		// 担当者、指名なし 対応可能人数
//
//    			for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {
//
//            		allStaffCapacity = 0;
//            		resrvCapacity = 0;
//            		for(HansokuUserDto haUserDto : hansokuUserList) {
//                		// 店員の予約不可チェック
//                		if (haUserDto.isNotImpossibleReserveDay()) {
//
//            				if (this.haUserHolidayLogic.isNotImpossibleReserveTimeSpan(
//            						companyCd,
//            						officeCd,
//            						haUserDto.getHaUserId(),
//            						reservationDate,
//            						rsvTimeTbl.getStartTime(),
//            						rsvTimeTbl.getEndTime(), haUserDto.getWorkdayList(), haUserDto.getBeforeDateWorkdayList(), haUserAttendanceEnable) &&
//            						this.haUserHolidayLogic.helpStaffCheck(haUserDto.getLstOtherHelpUser(),
//            								rsvTimeTbl.getStartTime(), rsvTimeTbl.getEndTime(),
//            								haUserDto.isHelpUser(), haUserDto.getLstHelpUser(), reservationDate)) {
//
//                    			Integer tmpCapacity = 0;
//                    			if (haUserDto.getReservationCapacityWeb() != null && haUserDto.getReservationCapacityWeb() > 0) {
//                    				tmpCapacity = haUserDto.getReservationCapacityWeb();
//                    			} else {
//                    				tmpCapacity = haUserDto.getReservationCapacity();
//                    			}
//                    			if(null != tmpCapacity && 0 < tmpCapacity) {
//                    				resrvCapacity += tmpCapacity;	// スタッフ 指名なし用
//                    				//WEB予約可能人数が設定されていない場合のみ予約マージン数を減算
//                    				if (!(haUserDto.getReservationCapacityWeb() != null && haUserDto.getReservationCapacityWeb() > 0)) {
//                    					tmpCapacity -= reservMarginValue;	// 予約マージン数を減算
//                    				}
//                    				if(1 > tmpCapacity) {
//                    					tmpCapacity = 1;	// マージン減算で0以下の場合は1とする
//                    				}
//                    				allStaffCapacity += tmpCapacity;
//                    			}
//                    			// 担当者休日の場合は除外
//                    		}
//                		}
//
//            		}
//
//            		rsvTimeTbl.setAllStaffCapacity(allStaffCapacity);
//            		rsvTimeTbl.setResrvCapacity(resrvCapacity);
//    			}
//        		hansokuUserList.clear();
//    			hansokuUserList = null;
//
//			}
//		}
//
//		int allStaffCapacity = 0;	// 全スタッフ対応可能人数合計値
//		int resrvCapacity = 0;		// 担当者、指名なし 対応可能人数
//
//		// 予約数カウント および 予約可否判定処理
//		for(ReservationDto rsvDto : rsvDtoList) {
//
//			// 予約スタッフ毎チェック処理
//			Calendar calStaffStTime = GrDate.cnvTimestamp2Calendar(rsvDto.getStaffStartTime());
//			Calendar calStaffEdTime = GrDate.cnvTimestamp2Calendar(rsvDto.getStaffEndTime());
//
//			for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {
//
//        		allStaffCapacity = rsvTimeTbl.getAllStaffCapacity();
//        		resrvCapacity = rsvTimeTbl.getResrvCapacity();
//
//        		if(null != hansokuUserDto) {
//        			// 指名されたスタッフの対応可能人数
//        			//指名された場合は全体の予約に対して対応可能人数でチェックするので、ここではWEB予約可能人数をセットしない
//        			resrvCapacity = hansokuUserDto.getReservationCapacity();
//        		} else {
//        			// 指名なしの対応可能人数
//        			if(resrvCapacity > notNominateCapacity)
//        				resrvCapacity = notNominateCapacity;	// 全スタッフの対応人数が指名無し枠数以上の場合
//        		}
//        		if(1 > resrvCapacity) {
//        			// 対応可能人数が1未満の場合は予約不可
//            		allStaffCapacity = 0;	// 全スタッフ対応可能人数合計値
//            		resrvCapacity = 0;		// 担当者、指名なし 対応可能人数
//        		} else {
//
//            		//WEB予約可能人数が設定されていない場合のみ予約マージン数を減算
//            		if (!(hansokuUserDto != null &&  hansokuUserDto.getReservationCapacityWeb() != null && hansokuUserDto.getReservationCapacityWeb() > 0)) {
//            			resrvCapacity -= reservMarginValue;	// 予約マージン数を減算
//            		}
//
//            		if(1 > resrvCapacity) {
//            			resrvCapacity = 1;	// マージン減算で0以下の場合は1とする
//            		}
//        		}
//
//				// 予約タイムリストのチェック
//				Calendar calStart = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getStartTime());
//				Calendar calEnd = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getEndTime());
//
//				//予約数と座席数のチェック
//				//予約のリスト(rsvDtoList)は複数担当分のリストなので
//				//メイン担当の予約だけチェックする（指名無しも）
//				if (rsvDto.isMainReservationFlg()) {
//
//					//予約時間
//        			Calendar calRsvStTime = GrDate.cnvTimestamp2Calendar(rsvDto.getReservationStartTime());
//        			Calendar calRsvEdTime = GrDate.cnvTimestamp2Calendar(rsvDto.getReservationEndTime());
//
//    				//(予約可能 OR 営業時間内に処理不可能) AND
//    				//(判定開始時刻 = 予約開始時刻 OR
//    				//(判定開始時刻 < 予約開始時刻 AND 判定終了時刻 > 予約開始時刻) OR
//    				//(判定開始時刻 > 予約開始時刻 AND 判定終了時刻 < 予約終了時刻) OR
//    				//(判定開始時刻 > 予約開始時刻 AND 判定開始時刻 < 予約終了時刻 AND 判定終了時刻 > 予約終了時刻) OR
//    				//(判定終了時刻 = 予約終了時刻))
//    				if((rsvTimeTbl.isReservation() || rsvTimeTbl.isOverTime()) &&
//    						(calStart.equals(calRsvStTime) ||
//    						(calStart.before(calRsvStTime) && calEnd.after(calRsvStTime)) ||
//    						(calStart.after(calRsvStTime) && calEnd.before(calRsvEdTime)) ||
//    						(calStart.after(calRsvStTime) && calStart.before(calRsvEdTime) && calEnd.after(calRsvEdTime)) ||
//    						(calEnd.equals(calRsvEdTime)))) {
//
//    					// 予約数加算
//    					rsvTimeTbl.addAllCount();
//
//						if(rsvTimeTbl.isReservation() || rsvTimeTbl.isOverTime()) {
//
//    						if(0 < seatCount && seatCount <= rsvTimeTbl.getAllCount()) {
//    							// 座席数オーバー
//    							rsvTimeTbl.setReservStatusNgOverSeat();	// 店舗 座席数超過
//    						}
//    					}
//    				}
//				}
//
//				//(予約可能 OR 営業時間内に処理不可能) AND
//				//(判定開始時刻 = 予約開始時刻 OR
//				//(判定開始時刻 < 予約開始時刻 AND 判定終了時刻 > 予約開始時刻) OR
//				//(判定開始時刻 > 予約開始時刻 AND 判定終了時刻 < 予約終了時刻) OR
//				//(判定開始時刻 > 予約開始時刻 AND 判定開始時刻 < 予約終了時刻 AND 判定終了時刻 > 予約終了時刻) OR
//				//(判定終了時刻 = 予約終了時刻))
//				if((rsvTimeTbl.isReservation() || rsvTimeTbl.isOverTime()) &&
//						(calStart.equals(calStaffStTime) ||
//						(calStart.before(calStaffStTime) && calEnd.after(calStaffStTime)) ||
//						(calStart.after(calStaffStTime) && calEnd.before(calStaffEdTime)) ||
//						(calStart.after(calStaffStTime) && calStart.before(calStaffEdTime) && calEnd.after(calStaffEdTime)) ||
//						(calEnd.equals(calStaffEdTime)))) {
//
//					rsvTimeTbl.addAllStaffCount();	// 予約スタッフ数加算
//
//					if(null == hansokuUserDto) {
//						if(null == rsvDto.getTantouId())
//							rsvTimeTbl.addStaffCount();	// 担当スタッフ(指名なし)予約数加算
//					} else if(hansokuUserDto.getHaUserId().equals(rsvDto.getTantouId())) {
//						rsvTimeTbl.addStaffCount();	// 担当スタッフ予約数加算
//
//						//WEB予約もしくはイーサロンの場合（WEB予約に分別せず全予約数で可否判断）
//						if (rsvDto.isWebRegFlg() || hmCommonLogic.isCustomizeESALON(companyCd)) {
//							rsvTimeTbl.addStaffCountWeb();	// 担当スタッフ予約数（WEB予約件数の確認用）加算
//						}
//					}
//
//					if(rsvTimeTbl.isReservation() || rsvTimeTbl.isOverTime()) {
//						if(resrvCapacity <= rsvTimeTbl.getStaffCount()) {
//							// 対応可能人数制限オーバー
//							if(null == hansokuUserDto)
//								rsvTimeTbl.setReservStatusNgOverLimit();	// スタッフ未定 予約数超過
//							else
//								rsvTimeTbl.setReservStatusNgOverLimit();	// 担当スタッフ 予約数超過
//
//						} else if (hansokuUserDto != null && hansokuUserDto.getReservationCapacityWeb() != null && hansokuUserDto.getReservationCapacityWeb() > 0 && hansokuUserDto.getReservationCapacityWeb() <= rsvTimeTbl.getStaffCountWeb()) {
//							//WEB予約可能人数を超えた
//							rsvTimeTbl.setReservStatusNgOverLimit();	// 担当スタッフ WEB予約数超過
//
//						} else if(allStaffCapacityCheck && allStaffCapacity <= rsvTimeTbl.getAllStaffCount()) {
//
//							//WEB予約可能人数が設定されていれば、全スタッフの対応可能人数（マージ引いた分）を超えていても予約可
//							if (!(hansokuUserDto != null && hansokuUserDto.getReservationCapacityWeb() != null && hansokuUserDto.getReservationCapacityWeb() > 0)) {
//    							// 指名なしを含む全予約数が全スタッフ対応可能人数を越えた
//    							rsvTimeTbl.setReservStatusNgOverLimitAll();	// 予約数超過
//							}
//						}
//					}
//				}
//				if(calStart.after(calStaffEdTime)) {
//					break;	// 次の予約チェックへ
//				}
//			}	// End of for 予約タイムリスト
//		}	// End of for 予約毎のチェック
//
//		// サービスに要する時間内の予約数チェック
//		// 作業時間内に対応可能人数や座席数を超える時間帯が存在する場合は予約不可能とする
//		Calendar workStart = null;
//		for(int i=0; i < rsvTimeList.size(); i++) {
//			ReservationTimeDto rsvTimeTbl = rsvTimeList.get(i);
//			if(true != rsvTimeTbl.isReservation()) {
//				// 予約不可能
//				if(rsvTimeTbl.isReservationCheck()) {
//					Calendar calStart = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getStartTime());
//					// 予約NGとすべき開始時刻
//					workStart = (Calendar)calStart.clone();
//					if (totalWorkTime != null) {
//    					workStart.add(Calendar.HOUR_OF_DAY, -1 * totalWorkTime.get(Calendar.HOUR_OF_DAY));
//    					workStart.add(Calendar.MINUTE, -1 * totalWorkTime.get(Calendar.MINUTE));
//    					workStart.add(Calendar.SECOND, -1 * totalWorkTime.get(Calendar.SECOND));
//					}
//
//					for(int j = 0; j < i; j++) {
//						ReservationTimeDto tmpTimeTable = rsvTimeList.get(j);
//						if(tmpTimeTable.isReservation()) {
//							Calendar tmpStart = GrDate.cnvTimestamp2Calendar(tmpTimeTable.getStartTime());
//							if(workStart.before(tmpStart)) {
//								tmpTimeTable.setReservStatus(rsvTimeTbl.getReservStatus());	// 同じ予約状態を設定する
//							}
//						}
//					}
//				}
//			}
//		}	// End of for
//		return rsvTimeList;
//	}

	/**
	 * 指定日の5分間隔で予約可否判定を行った予約タイムリストを取得
	 *
	 * @param companyCd				会社コード
	 * @param officeCd				オフィスコード
	 * @param tantouId				担当ID
	 * @param reservationDate		予約年月日
	 * @param totalWorkTime			サービス作業時間
	 * @param reservMarginValue		予約マージン数
	 * @param reservMinuteValue		予約時間単位(単位は分)
	 * @param psmReservationImpossibleOnTime	オンタイムから予約不可時間
	 * @param notNominateCapacity	指名なしの対応可能人数
	 * @param seatCount				店舗座席数
	 * @param goodsIdList			選択商品リスト
	 * @return List 予約タイムリスト
	 * @throws ParseException
	 */
	public List<ReservationTimeDto> getResrvTimeList(Integer companyCd, Integer officeCd, String tantouId, Timestamp reservationDate,
																		Calendar totalWorkTime, int reservMarginValue, int reservMinuteValue,
																		int psmReservationImpossibleOnTime, int notNominateCapacity, int seatCount,
																		List<RsvGoodsGroupDto> rsvGdsGroupList, List<String> goodsIdList, 
																		List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoList,
																		List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoList) throws ParseException {

		List<ReservationTimeDto> resrvTimeList = new ArrayList<ReservationTimeDto>();

		// 予約間隔のタイムテーブルは一番早い営業開始時間から一番遅い営業終了時間までのデータが必要

		// 営業時間の取得
		ChangeDateTimeDto changeDateTimeDto =
			this.changeDateTimeDao.selectByCompanyCdOfficeCdCdtWeekCd(companyCd, officeCd, String.valueOf(GrDate.getDayOfWeekInt(reservationDate)));

		//営業時間[日付指定]DTO取得
		ChangeDateTimeOpenDateDto changeDateTimeOpenDateDto =
			this.changeDateTimeOpenDateDao.selectById(companyCd, officeCd, GrDate.timestampToDate(reservationDate));

		//営業時間[日付指定]DTOがあるときはそちらを使う
		if (changeDateTimeOpenDateDto != null) {
			changeDateTimeDto.setCdtStartTime(changeDateTimeOpenDateDto.getCdtodStartTime());
			changeDateTimeDto.setCdtEndTime(changeDateTimeOpenDateDto.getCdtodEndTime());
			changeDateTimeDto.setCdtReservationPossibleStartTime(changeDateTimeOpenDateDto.getCdtodReservationPossibleStartTime());
			changeDateTimeDto.setCdtReservationPossibleEndTime(changeDateTimeOpenDateDto.getCdtodReservationPossibleEndTime());
			changeDateTimeDto.setCdtSwitchingTime(changeDateTimeOpenDateDto.getCdtodSwitchingTime());
		}

		if (null == changeDateTimeDto.getCdtStartTime()) {
			// 営業時間が設定されていないので 休業日データを設定
			return getHolidayData(reservationDate, false, reservMinuteValue);
		}
		if (null == changeDateTimeDto.getCdtEndTime()) {
			// 営業時間が設定されていないので 休業日データを設定
			return getHolidayData(reservationDate, false, reservMinuteValue);
		}

		 // 予約可能開始時間
		Calendar calStTime = null;

		 // 予約可能終了時間
		Calendar calEdTime = null;

		if (changeDateTimeDto.getCdtReservationPossibleStartTime() != null) {
			calStTime = GrDate.cnvTimestampTime2Calendar(reservationDate, changeDateTimeDto.getCdtReservationPossibleStartTime());
		} else {
			calStTime = GrDate.cnvTimestampTime2Calendar(reservationDate, changeDateTimeDto.getCdtStartTime());
		}

		if (changeDateTimeDto.getCdtReservationPossibleEndTime() != null) {
			calEdTime = GrDate.cnvTimestampTime2Calendar(reservationDate, changeDateTimeDto.getCdtReservationPossibleEndTime());
		} else {
			calEdTime = GrDate.cnvTimestampTime2Calendar(reservationDate, changeDateTimeDto.getCdtEndTime());
		}

		// 終了時間が開始時間より前の場合は翌日にする
		if (calStTime.after(calEdTime))
			calEdTime.add(Calendar.DATE, 1);


		// 担当者を取得
		HansokuUserDto hansokuUserDto = null;
		if(null != tantouId) {
			hansokuUserDto = this.hansokuUserDao.selectById2(companyCd, tantouId);
		}

		// 一番早い最終予約時間を取得する
		Timestamp tmLastReserveTime = null;
		GoodsDetailsDto dtoGoodsDetail = null;
		for(String goodsId : goodsIdList) {
			dtoGoodsDetail = goodsDetailsDao.selectById(companyCd, goodsId, officeCd);
			if(null == dtoGoodsDetail) continue;
			if(null == dtoGoodsDetail.getGddLastReservationTime()) continue;
			if(null == tmLastReserveTime) {
				tmLastReserveTime = dtoGoodsDetail.getGddLastReservationTime();
				continue;
			}
			if(tmLastReserveTime.compareTo(dtoGoodsDetail.getGddLastReservationTime()) > 0) {
				tmLastReserveTime = dtoGoodsDetail.getGddLastReservationTime();
			}
		}

		// 予約年月日で開始時間以降の予約Dtoを取得 担当者は指定せず全予約を取得する
		List<ReservationDto> rsvDtoList =
			this.reservationDao.selectReservationByPeriod(companyCd, officeCd, null,
					reservationDate, GrDate.calendarToTimestamp(calStTime), GrDate.calendarToTimestamp(calEdTime));
		rsvDtoList.addAll(this.tentativeReservationDao.selectReservationByPeriod(companyCd, officeCd, null,
					reservationDate, GrDate.calendarToTimestamp(calStTime), GrDate.calendarToTimestamp(calEdTime)));
		Collections.sort(rsvDtoList, new ReservationComparator());

		//利用コースチケットの商品IDリスト
		List<String> courseTicketsGoodsIdList = new ArrayList<String>();
		if (selectedSalesCourseTicketsDetailsDtoList != null) {
			for(SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoList) {
				courseTicketsGoodsIdList.add(salesCourseTicketsDetailsDto.getGoodsId());
			}
		}
		
		List<String> monthlyTicketsGoodsIdList = new ArrayList<String>();
		if (selectedSalesMonthlyMembershipFeeTicketsDtoList != null) {
			for(SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : selectedSalesMonthlyMembershipFeeTicketsDtoList) {
				monthlyTicketsGoodsIdList.add(salesMonthlyMembershipFeeTicketsDto.getGoodsId());
			}
		}

		//予約商品（利用コースチケット含む）の商品IDリスト
		List<String> reserveGoodsIdList = new ArrayList<String>();
		if (goodsIdList != null) {
			reserveGoodsIdList.addAll(goodsIdList);
		}
		if (courseTicketsGoodsIdList != null) {
			reserveGoodsIdList.addAll(courseTicketsGoodsIdList);
		}
		if (monthlyTicketsGoodsIdList != null) {
			reserveGoodsIdList.addAll(monthlyTicketsGoodsIdList);
		}

		resrvTimeList = getJudgeResrvTimeList(companyCd, officeCd, hansokuUserDto, reservationDate, calStTime, calEdTime,
														reservMarginValue, reservMinuteValue, totalWorkTime,
														psmReservationImpossibleOnTime, seatCount, rsvDtoList, tmLastReserveTime, notNominateCapacity, true, reserveGoodsIdList);

		//指名無しの場合は、予約開始から作業終了までの予約を一人のスタッフが対応できるか確認
		if (tantouId == null && goodsIdList.size() > 0) {
    		this.hansokuUserReservationMap(companyCd, officeCd, reservationDate, calStTime, calEdTime,
					reservMarginValue, reservMinuteValue, totalWorkTime,
					psmReservationImpossibleOnTime, seatCount,
					reserveGoodsIdList, rsvDtoList, resrvTimeList, tmLastReserveTime, notNominateCapacity);
		}

		//対応不可能商品のチェック
		//チケット#2258の対応
		this.checkNoHandleGoods(companyCd, officeCd, reservationDate
				,calStTime, calEdTime
				,totalWorkTime
				,goodsIdList,resrvTimeList);

		//特定機材により予約状況を設定する
		resrvTimeList = this.setSpecificEquipmentStatus(resrvTimeList, companyCd, officeCd, reservationDate, calStTime, calEdTime, totalWorkTime, rsvGdsGroupList, selectedSalesCourseTicketsDetailsDtoList, selectedSalesMonthlyMembershipFeeTicketsDtoList);

		return resrvTimeList;
	}

	/**
	 * 予約マージン数を取得
	 *
	 * @return 予約マージン数
	 */
	public int getResrvMarginValue(Integer companyCd) {
		// 予約マージン数を取得
		Integer reservMarginValue = Integer.parseInt(this.hmCommonLogic.getStrParam(companyCd, null, RESERV_MARGIN_VALUE));
		return reservMarginValue;
	}

	/**
	 * 特定機材により予約状況を設定する
	 * @param rsvTimeList
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @param calCdtStTime
	 * @param calCdtEdTime
	 * @param rsvGdsGroupList
	 * @return
	 */
	public List<ReservationTimeDto> setSpecificEquipmentStatus(List<ReservationTimeDto> rsvTimeList,
			Integer companyCd, Integer officeCd,
			Timestamp reservationDate, Calendar calCdtStTime, Calendar calCdtEdTime, Calendar totalWorkTime,
			List<RsvGoodsGroupDto> rsvGdsGroupList, List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoList,
			List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoList){

		//店舗の特定機材数量を取得する
		List<SpecificEquipmentQuantityDto> seqList = this.specificEquipmentQuantityDao.selectByOfficeCd(companyCd, officeCd);

		//店舗の特定機材数量を超えたフラグ
		boolean limitFlg = false;

		//今回予約で使用する特定機材の機材ID
		Set<Integer> equipmentIdSet = new HashSet<Integer>();

		//店舗の特定機材数量から今回予約する分を引く
		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGdsGroupList) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				//ｺｰｽﾁｹｯﾄ/ﾁｬｰｼﾞﾁｹｯﾄ/月会費チケットはﾁｪｯｸしない
				if (rsvGdsDto.getGoodsCheck() != null && rsvGdsDto.getGoodsCheck().booleanValue()
					&& !HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(rsvGdsDto.getGdsTicketKbn())
					&& !HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(rsvGdsDto.getGdsTicketKbn())
					&& !HmConst.GDS_TICKET_KBN_MONTHLY_SUBSCRIPTION_TICKET.equals(rsvGdsDto.getGdsTicketKbn())) {

					//選択商品から使用する特定機材を取得する
					List<GoodsSpecificEquipmentDto> gseList = this.goodsSpecificEquipmentDao.selectByOfficeCdGoodsId(companyCd, officeCd, rsvGdsDto.getGoodsId());

					for(GoodsSpecificEquipmentDto gse : gseList){
						for(SpecificEquipmentQuantityDto seq : seqList){
							if(gse.getEquipmentId().equals(seq.getEquipmentId())){
								//店舗の特定機材に登録されている特定機材だけを使用対象にする
								equipmentIdSet.add(gse.getEquipmentId());
								//店舗の特定機材数量を-1する
								seq.setSeqEquipmentQuantity(seq.getSeqEquipmentQuantity() - 1);
								if(seq.getSeqEquipmentQuantity() < 0){
									//今回の予約のみで店舗の特定機材数量を超える
									limitFlg = true;
								}
								break;
							}
						}
						if(limitFlg)break;
					}

				}
				if(limitFlg)break;
			}
			if(limitFlg)break;
		}

		//コースチケット
		//店舗の特定機材数量から今回予約する分を引く
		if (selectedSalesCourseTicketsDetailsDtoList != null) {
    		for(SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoList) {

    			//選択施術から使用する特定機材を取得する
    			List<GoodsSpecificEquipmentDto> gseList =
    				this.goodsSpecificEquipmentDao.selectByOfficeCdGoodsIdRoundNo(companyCd, officeCd, salesCourseTicketsDetailsDto.getGoodsId(), 
    						salesCourseTicketsDetailsDto.getSalesRoundNo());

    			for(GoodsSpecificEquipmentDto gse : gseList){
    				for(SpecificEquipmentQuantityDto seq : seqList){
    					if(gse.getEquipmentId().equals(seq.getEquipmentId())){
    						//店舗の特定機材に登録されている特定機材だけを使用対象にする
    						equipmentIdSet.add(gse.getEquipmentId());
    						//店舗の特定機材数量を-1する
    						seq.setSeqEquipmentQuantity(seq.getSeqEquipmentQuantity() - 1);
    						if(seq.getSeqEquipmentQuantity() < 0){
    							//今回の予約のみで店舗の特定機材数量を超える
    							limitFlg = true;
    						}
    						break;
    					}
    				}
    				if(limitFlg)break;
    			}

    		}
		}
		
		// 毎月のチケット
		// 店舗の特定機材数量から今回予約する分を引く
		if (selectedSalesMonthlyMembershipFeeTicketsDtoList != null) {
			for (SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : selectedSalesMonthlyMembershipFeeTicketsDtoList) {

				// 選択施術から使用する特定機材を取得する
				List<GoodsSpecificEquipmentDto> gseList = this.goodsSpecificEquipmentDao.selectByOfficeCdGoodsIdMmfgdRoundNo(
						companyCd, officeCd, salesMonthlyMembershipFeeTicketsDto.getGoodsId(),
						salesMonthlyMembershipFeeTicketsDto.getOrgRoundNo());

				for (GoodsSpecificEquipmentDto gse : gseList) {
					for (SpecificEquipmentQuantityDto seq : seqList) {
						if (gse.getEquipmentId().equals(seq.getEquipmentId())) {
							// 店舗の特定機材に登録されている特定機材だけを使用対象にする
							equipmentIdSet.add(gse.getEquipmentId());
							// 店舗の特定機材数量を-1する
							seq.setSeqEquipmentQuantity(seq.getSeqEquipmentQuantity() - 1);
							if (seq.getSeqEquipmentQuantity() < 0) {
								// 今回の予約のみで店舗の特定機材数量を超える
								limitFlg = true;
							}
							break;
						}
					}
					if (limitFlg)
						break;
				}

			}
		}

		//今回の予約のみで店舗の特定機材数量を超える場合
		if(limitFlg){
			//すべての予約可能を特定機材数超過とする
			for (ReservationTimeDto rsvTimeTbl : rsvTimeList){
				if(rsvTimeTbl.isReservation()){
					rsvTimeTbl.setReservStatusNgSpecificEquipment();	//特定機材数超過
				}
			}
			return rsvTimeList;
		}

		List<Integer> equipmentIdList = new ArrayList<Integer>(Arrays.asList(equipmentIdSet.toArray(new Integer[0])));
		//特定機材を使用しない場合は抜ける
		if(equipmentIdList == null || equipmentIdList.size() == 0){
			return rsvTimeList;
		}

		// 予約年月日で開始時間以降の予約特定機材Dtoを取得 担当者は指定せず全予約を取得する（今回の予約で使用する特定機材に関連するデータのみ）
		List<ReservationSpecificEquipmentDto> rseDtoList =
			this.reservationSpecificEquipmentDao.selectReservationSpecificEquipmentByPeriod(companyCd, officeCd, null,
					reservationDate, GrDate.calendarToTimestamp(calCdtStTime), GrDate.calendarToTimestamp(calCdtEdTime), null, null, null,
					equipmentIdList);

		// 予約数カウント および 予約可否判定処理
		for(ReservationSpecificEquipmentDto rseDto : rseDtoList) {
			// 予約毎チェック処理
			Calendar calRsvStTime = GrDate.cnvTimestamp2Calendar(rseDto.getRseStartTime());
			Calendar calRsvEdTime = GrDate.cnvTimestamp2Calendar(rseDto.getRseEndTime());

			for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {
				// 予約タイムリストのチェック
				Calendar calStart = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getStartTime());
				Calendar calEnd = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getEndTime());
				if(rsvTimeTbl.isReservation() &&
						(calStart.equals(calRsvStTime) ||
						(calStart.before(calRsvStTime) && calEnd.after(calRsvStTime)) ||
						(calStart.after(calRsvStTime) && calEnd.before(calRsvEdTime)) ||
						(calStart.after(calRsvStTime) && calStart.before(calRsvEdTime) && calEnd.after(calRsvEdTime)) ||
						(calEnd.equals(calRsvEdTime)))) {

					Integer cnt = 0;
					if(rsvTimeTbl.getSpecificEquipmentCount().containsKey(rseDto.getEquipmentId())){
						//すでに機材IDのデータが存在する場合は-1する
						cnt = rsvTimeTbl.getSpecificEquipmentCount().get(rseDto.getEquipmentId());
						cnt--;
						rsvTimeTbl.getSpecificEquipmentCount().put(rseDto.getEquipmentId(), cnt);
					}else{
						//まだ機材IDのデータがない場合、店舗の特定機材数量から取得し-1する
						for(SpecificEquipmentQuantityDto seq : seqList){
							if(rseDto.getEquipmentId().equals(seq.getEquipmentId())){
								cnt = seq.getSeqEquipmentQuantity();
								break;
							}
						}
						cnt--;
						rsvTimeTbl.getSpecificEquipmentCount().put(rseDto.getEquipmentId(), cnt);
					}

					//特定機材数量がマイナスになったら特定機材数超過にする
					if(cnt < 0){
						if(rsvTimeTbl.isReservation()){
							rsvTimeTbl.setReservStatusNgSpecificEquipment();	//特定機材数超過
						}
					}

				}

				if(calStart.after(calRsvEdTime)) {
					break;	// 次の予約チェックへ
				}
			}	// End of for 予約タイムリスト
		}	// End of for 予約毎のチェック

		// サービスに要する時間内の特定機材数量チェック
		// 作業時間内に特定機材数量を超える時間帯が存在する場合は予約不可能とする
		Calendar workStart = null;
		for(int i=0; i < rsvTimeList.size(); i++) {
			ReservationTimeDto rsvTimeTbl = rsvTimeList.get(i);
			if(true != rsvTimeTbl.isReservation()) {
				// 予約不可能
				if(rsvTimeTbl.isNgSpecificEquipmentCheck()) {
					Calendar calStart = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getStartTime());
					// 予約NGとすべき開始時刻
					workStart = (Calendar)calStart.clone();
					if(totalWorkTime != null) {
						workStart.add(Calendar.HOUR_OF_DAY, -1 * totalWorkTime.get(Calendar.HOUR_OF_DAY));
						workStart.add(Calendar.MINUTE, -1 * totalWorkTime.get(Calendar.MINUTE));
						workStart.add(Calendar.SECOND, -1 * totalWorkTime.get(Calendar.SECOND));
					}
					
					for(int j = 0; j < i; j++) {
						ReservationTimeDto tmpTimeTable = rsvTimeList.get(j);
						if(tmpTimeTable.isReservation()) {
							Calendar tmpStart = GrDate.cnvTimestamp2Calendar(tmpTimeTable.getStartTime());
							if(workStart.before(tmpStart)) {
								tmpTimeTable.setReservStatus(rsvTimeTbl.getReservStatus());	// 同じ予約状態を設定する
							}
						}
					}
				}
			}
		}	// End of for

		return rsvTimeList;
	}

	/**
	 *
	 * @author kakuta
	 *
	 * @param page
	 * @param resvTimeItems
	 * @return
	 */
	public List<ReservationTimeDto> createResvTimeList(Hmml01005Page page, List<ReservationTimeDto> resvTimeItems) {

		List<ReservationTimeDto> resvTimeList = new ArrayList<ReservationTimeDto>();
		ReservationTimeDto rtwDto = null;

		String goodsId = null;
		for (RsvGoodsGroupDto rggDto: page.rsvGoodsGroupDtoItems) {
			for (RsvGoodsDto rgDto: rggDto.getRsvGoodsDtoItems()) {
				if (rgDto.getGoodsCheck()) {
					goodsId = rgDto.getGoodsId();
					break;
				}
			}
			if (goodsId != null) {
				break;
			}
		}
		Timestamp grdDate = resvTimeItems.get(0).getDate();

		List<GoodsReservationDatetimeDto> grdList = this.goodsReservationDatetimeDao.selectByGrdDate(page.sCompanyCd, page.sOfficeCd, goodsId, grdDate);

		for (GoodsReservationDatetimeDto grdDto: grdList) {
			for (ReservationTimeDto rtDto: resvTimeItems) {
				if (!rtDto.isReservation()) {
					continue;
				}
				if (grdDto.getGrdStartTime().compareTo(rtDto.getStartTime()) >= 0 && grdDto.getGrdStartTime().compareTo(rtDto.getEndTime()) < 0 ) {
					rtwDto = new ReservationTimeDto();
					rtwDto.setDate(rtDto.getDate());
					rtwDto.setStartTime(grdDto.getGrdStartTime());
					rtwDto.setEndTime(grdDto.getGrdEndTime());
					rtwDto.setStaffCount(rtDto.getStaffCount());
					rtwDto.setAllCount(rtDto.getAllCount());
					rtwDto.setReservStatus(rtDto.getReservStatus());
					rtwDto.setSpecificEquipmentCount(rtDto.getSpecificEquipmentCount());

					resvTimeList.add(rtwDto);
					break;
				}
			}
		}

		return resvTimeList;
	}

	/**
	 *
	 * @author kakuta
	 *
	 * @param page
	 * @param resvTimeItems
	 * @return
	 */
	public List<ReservationTimeDto> createOmgResvTimeList(Hmml01005Page page, List<ReservationTimeDto> resvTimeItems) {

		List<ReservationTimeDto> resvTimeList = new ArrayList<ReservationTimeDto>();
		ReservationTimeDto rtwDto = null;

		for (ReservationTimeDto rtDto: resvTimeItems) {
			if (!rtDto.isReservation()) {
				continue;
			}
			rtwDto = new ReservationTimeDto();
			rtwDto.setDate(rtDto.getDate());
			rtwDto.setStartTime(rtDto.getStartTime());
			rtwDto.setEndTime(GrDate.addMinuteTimestamp(
					rtDto.getStartTime(),
					page.serviceTotalTime.get(Calendar.HOUR_OF_DAY) * 60 + page.serviceTotalTime.get(Calendar.MINUTE)));
			rtwDto.setStaffCount(rtDto.getStaffCount());
			rtwDto.setAllCount(rtDto.getAllCount());
			rtwDto.setReservStatus(rtDto.getReservStatus());
			rtwDto.setSpecificEquipmentCount(rtDto.getSpecificEquipmentCount());

			resvTimeList.add(rtwDto);
		}

		return resvTimeList;
	}

	/**
	 *
	 * @author kakuta
	 *
	 * @param page
	 * @param resvTimeList
	 * @return
	 */
	public List<ReservationTimeDto> initialResvTimeList(Hmml01005Page page, List<ReservationTimeDto> resvTimeList) {

		List<ReservationTimeDto> resvTimeTempList = new ArrayList<ReservationTimeDto>();
		ReservationTimeDto rtDto = null;
		int idx = -1;

		for (int i=0; i<resvTimeList.size(); i++) {
			rtDto = resvTimeList.get(i);
			if (page.preferredDate.compareTo(rtDto.getStartTime()) == 0) {
				idx = i;
				break;
			}
		}

		if (idx >= 0) {
			if (idx-1 >= 0) resvTimeTempList.add(resvTimeList.get(idx-1));
			resvTimeTempList.add(resvTimeList.get(idx));
			if (idx+1 < resvTimeList.size()) resvTimeTempList.add(resvTimeList.get(idx+1));

			if (idx+2 < resvTimeList.size()) resvTimeTempList.add(resvTimeList.get(idx+2));
			if (idx+3 < resvTimeList.size()) resvTimeTempList.add(resvTimeList.get(idx+3));
			if (idx+4 < resvTimeList.size()) resvTimeTempList.add(resvTimeList.get(idx+4));

			resvTimeList = resvTimeTempList;
		}

		if (idx < 0) {
			String preferredDateHH = GrDate.timestampToStr(page.preferredDate,"HH");
			for (int i=0; i<resvTimeList.size(); i++) {
				rtDto = resvTimeList.get(i);
				if (preferredDateHH.equals(GrDate.timestampToStr(rtDto.getStartTime(),"HH"))
						&& page.preferredDate.compareTo(rtDto.getStartTime()) > 0) {
					idx = i;
				}
				if (page.preferredDate.compareTo(rtDto.getStartTime()) < 0) {
					break;
				}
			}
			if (idx >= 0) {
				resvTimeTempList.add(resvTimeList.get(idx));
				if (idx+1 < resvTimeList.size()) resvTimeTempList.add(resvTimeList.get(idx+1));
				if (idx+2 < resvTimeList.size()) resvTimeTempList.add(resvTimeList.get(idx+2));

				if (idx+3 < resvTimeList.size()) resvTimeTempList.add(resvTimeList.get(idx+3));
				if (idx+4 < resvTimeList.size()) resvTimeTempList.add(resvTimeList.get(idx+4));
				if (idx+5 < resvTimeList.size()) resvTimeTempList.add(resvTimeList.get(idx+5));

				resvTimeList = resvTimeTempList;
			}
		}

		if (idx < 0) {
			String preferredDateHH = GrDate.timestampToStr(GrDate.addHourTimestamp(page.preferredDate, -1),"HH");
			for (int i=resvTimeList.size()-1; i>=0 ; i--) {
				rtDto = resvTimeList.get(i);
				if (preferredDateHH.equals(GrDate.timestampToStr(rtDto.getStartTime(),"HH"))) {
					idx = i;
					break;
				}
			}
			if (idx >= 0) {
				if (idx-1 >= 0) resvTimeTempList.add(resvTimeList.get(idx-1));
				resvTimeTempList.add(resvTimeList.get(idx));
				if (idx+1 < resvTimeList.size()) resvTimeTempList.add(resvTimeList.get(idx+1));

				if (idx+2 < resvTimeList.size()) resvTimeTempList.add(resvTimeList.get(idx+2));
				if (idx+3 < resvTimeList.size()) resvTimeTempList.add(resvTimeList.get(idx+3));
				if (idx+4 < resvTimeList.size()) resvTimeTempList.add(resvTimeList.get(idx+4));

				resvTimeList = resvTimeTempList;
			}
		}

		if (idx < 0) {
			String preferredDateHH = GrDate.timestampToStr(GrDate.addHourTimestamp(page.preferredDate, 1),"HH");
			for (int i=0; i<resvTimeList.size(); i++) {
				rtDto = resvTimeList.get(i);
				if (preferredDateHH.equals(GrDate.timestampToStr(rtDto.getStartTime(),"HH"))) {
					idx = i;
					break;
				}
			}
			if (idx >= 0) {
				if (idx-1 >= 0) resvTimeTempList.add(resvTimeList.get(idx-1));
				resvTimeTempList.add(resvTimeList.get(idx));
				if (idx+1 < resvTimeList.size()) resvTimeTempList.add(resvTimeList.get(idx+1));

				if (idx+2 < resvTimeList.size()) resvTimeTempList.add(resvTimeList.get(idx+2));
				if (idx+3 < resvTimeList.size()) resvTimeTempList.add(resvTimeList.get(idx+3));
				if (idx+4 < resvTimeList.size()) resvTimeTempList.add(resvTimeList.get(idx+4));

				resvTimeList = resvTimeTempList;
			}
		}

		return resvTimeList;
	}

//	/**
//	 * 指名無しでの予約で
//	 * 作業開始から終了まで一人のスタッフが対応できるか予約枠ごとに確認
//	 *
//	 * @param companyCd				会社コード
//	 * @param officeCd				オフィスコード
//	 * @param reservationDate		予約年月日
//	 * @param calCdtStTime				営業開始時間
//	 * @param calCdtEdTime				営業終了時間
//	 * @param reservMarginValue		予約マージン数
//	 * @param reservMinuteValue		予約時間単位(単位は分)
//	 * @param totalWorkTime			サービス作業時間
//	 * @param psmReservationImpossibleOnTime	オンタイムから予約不可時間
//	 * @param seatCount				店舗座席数
//	 * @param goodsIdList			選択商品リスト
//	 * @param rsvDtoList			当日の全予約
//	 * @param rsvTimeList			予約枠
//	 * @param tmLastReserveTime
//	 * @param notNominateCapacity	指名なしの対応可能人数
//	 * @throws ParseException
//	 *
//	 */
//	private void hansokuUserReservationMap(Integer companyCd, Integer officeCd, Timestamp reservationDate,
//			Calendar calCdtStTime, Calendar calCdtEdTime,
//			int reservMarginValue, int reservMinuteValue,
//			Calendar totalWorkTime, int psmReservationImpossibleOnTime, int seatCount, List<String> goodsIdList, List<ReservationDto> rsvDtoList,
//			List<ReservationTimeDto> rsvTimeList, Timestamp tmLastReserveTime, int notNominateCapacity) throws ParseException {
//
//		// 指定オフィスの販促ユーザを取得する
//		List<HansokuUserDto> hansokuUserDtoList = this.haUserHolidayLogic.getHansokuUserAndHelp(companyCd, officeCd, goodsIdList, calCdtStTime, calCdtEdTime, true);
//
//		//スタッフごとに予約枠のリストを作る
//		HashMap<HansokuUserDto, List<ReservationTimeDto>> reservationMap = new HashMap<HansokuUserDto, List<ReservationTimeDto>>();
//		List<ReservationTimeDto> reservationTimeDtoList = null;
//		ReservationTimeDto reservationTimeDto = null;
//
//		for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {
//
//			reservationTimeDtoList = getJudgeResrvTimeList(companyCd, officeCd, hansokuUserDto, reservationDate, calCdtStTime, calCdtEdTime,
//														reservMarginValue, reservMinuteValue, totalWorkTime,
//														psmReservationImpossibleOnTime, seatCount, rsvDtoList, tmLastReserveTime, notNominateCapacity, false, goodsIdList);
//
//    		reservationMap.put(hansokuUserDto, reservationTimeDtoList);
//		}
//
//   		//スタッフの予約枠ごとにスタッフが担当する予約数を入れる
//		for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {
//
//			reservationTimeDtoList = reservationMap.get(hansokuUserDto);
//    		for(ReservationDto rsvDto : rsvDtoList) {
//
//    			if (!hansokuUserDto.getHaUserId().equals(rsvDto.getTantouId())) {
//    				continue;
//    			}
//    			// 予約毎チェック処理
//    			Calendar calRsvStTime = GrDate.cnvTimestamp2Calendar(rsvDto.getReservationStartTime());
//    			Calendar calRsvEdTime = GrDate.cnvTimestamp2Calendar(rsvDto.getReservationEndTime());
//
//    			for (ReservationTimeDto rsvTimeTbl : reservationTimeDtoList) {
//    				// 予約タイムリストのチェック
//    				Calendar calStart = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getStartTime());
//    				Calendar calEnd = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getEndTime());
//    				if(
//    						(calStart.equals(calRsvStTime) ||
//    						(calStart.before(calRsvStTime) && calEnd.after(calRsvStTime)) ||
//    						(calStart.after(calRsvStTime) && calEnd.before(calRsvEdTime)) ||
//    						(calStart.after(calRsvStTime) && calStart.before(calRsvEdTime) && calEnd.after(calRsvEdTime)) ||
//    						(calEnd.equals(calRsvEdTime)))) {
//    					rsvTimeTbl.addSameTimeStaffCnt();	// 担当スタッフ予約数加算
//
//    				}
//    			}
//    		}
//		}
//
//		//作業開始から終了まで一人のスタッフが対応できるか予約枠ごとに確認
//		ReservationTimeDto rsvTimeTbl = null;
//		Timestamp endTime = null;
//		for(int i=0; i < rsvTimeList.size(); i++) {
//			rsvTimeTbl = rsvTimeList.get(i);
//
//   			if (!rsvTimeTbl.isReservation()) {
//   				continue;
//   			}
//   			//対応できるスタッフがいないフラグ
//   			boolean ReserveNGFlg = true;
//   			//スタッフごとに予約枠の開始時間から作業終了までの時間帯で予約可否を確認
//    		for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {
//
//    			reservationTimeDtoList = reservationMap.get(hansokuUserDto);
//    			//スタッフが休日ならば対象外
//    			if (reservationTimeDtoList == null || reservationTimeDtoList.size() != rsvTimeList.size()) {
//    				continue;
//    			}
//    			//作業終了時間
//    			endTime = reservationTimeDtoList.get(i).getStartTime();
//    			endTime = GrDate.addHourTimestamp(endTime, totalWorkTime.get(Calendar.HOUR_OF_DAY));
//    			endTime = GrDate.addMinuteTimestamp(endTime, totalWorkTime.get(Calendar.MINUTE));
//
//    			boolean userNGFlg = false;
//    			for (int n = i; n < reservationTimeDtoList.size(); n++) {
//    				reservationTimeDto = reservationTimeDtoList.get(n);
//    				//作業時間終了まで
//    				if (GrDate.checkTime(reservationTimeDto.getEndTime(), endTime)) {
//    					break;
//    				}
//
//					//「予約可能」以外なら終了
//    				if (n == i && !ReservationTimeDto.ReservStatus.OK.equals(reservationTimeDto.getReservStatus())) {
//    					userNGFlg = true;
//    					break;
//    				}
//
//    				if (hansokuUserDto.getReservationCapacityWeb() != null && hansokuUserDto.getReservationCapacityWeb() > 0) {
//
//        				//WEB予約可能人数分入っていれば終了
//        				if (reservationTimeDto.getSameTimeStaffCnt() >= hansokuUserDto.getReservationCapacityWeb()) {
//        					userNGFlg = true;
//        					break;
//        				}
//    				} else {
//
//        				//予約が対応可能人数分入っていれば終了
//        				if (reservationTimeDto.getSameTimeStaffCnt() >= hansokuUserDto.getReservationCapacity()) {
//        					userNGFlg = true;
//        					break;
//        				}
//    				}
//    			}
//    			//対応できるスタッフが入れば終了
//    			if (!userNGFlg) {
//    				ReserveNGFlg = false;
//    				break;
//    			}
//    		}
//    		//誰も対応できない
//    		if (ReserveNGFlg) {
//    			rsvTimeTbl.setReservStatusNgOverLimitAll();
//    		}
//   		}
//	}

//	/**
//	 * リストの中に同じユーザIDのスタッフがいるか判断する
//	 * @param haUserId 販促ユーザID
//	 * @param lstHansokuUser 販促ユーザリスト
//	 * @return
//	 */
//	private boolean isSameStaff(String haUserId, List<HansokuUserDto> lstHansokuUser) {
//		if(null == haUserId || "".equals(haUserId)) return true;
//		for(HansokuUserDto dtoHansokuUser : lstHansokuUser) {
//			if(dtoHansokuUser.getHaUserId().equals(haUserId)) return true;
//		}
//		return false;
//	}
}
