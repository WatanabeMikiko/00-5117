package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import jp.co.groony.hm.dao.HaUserHolidayTimeDao;
import jp.co.groony.hm.dao.HaUserNotGoodsDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.hm.dao.SalesExpHistoryDao;
import jp.co.groony.hm.dao.SalesGroupDao;
import jp.co.groony.hm.dao.SpecificEquipmentQuantityDao;
import jp.co.groony.hm.dto.HaUserHelpDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.SalesExpHistoryDto;
import jp.co.groony.hm.dto.SalesGroupDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.dto.SeatCountDto;
import jp.co.groony.hm.logic.MedicalIntervalManageLogic;
import jp.co.groony.hm.logic.ReservationComparator;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 予約詳細ロジック　親クラス
 * @author mcea-yamada
 *
 */
public class Hmma028RegistReservationLogic extends Hmma028Logic {

	/**
	 * 売上テーブルDAO
	 */
	public SalesDao salesDao;

	/**
	 * 売上グループDao
	 */
	public SalesGroupDao salesGroupDao;

	/**
	 * 売上 拡張DAO
	 */
	public SalesExpHistoryDao salesExpHistoryDao;

	/**
	 * 売上明細テーブルDAO
	 */
	public SalesDetailsDao salesDetailsDao;

	/**
	 * 店員休日時間DAO
	 */
	public HaUserHolidayTimeDao haUserHolidayTimeDao;

	/**
	 * スタッフ対応不可能商品Dao
	 */
	public HaUserNotGoodsDao haUserNotGoodsDao;

	/**
	 * 特定機材数量Dao
	 */
	public transient SpecificEquipmentQuantityDao specificEquipmentQuantityDao;

	/**
	 * 施術間隔管理Logic
	 */
	public MedicalIntervalManageLogic medicalIntervalManageLogic;

	/**
	 * 施術履歴取得
	 * @param companyCd
	 * @param officdCd
	 * @param kaiinNo
	 * @param cutSalHuNameSizeOn TODO
	 */
	public List<SalesExpHistoryDto> selectSalesHistoryByKaiinNo(Integer companyCd, Integer officdCd, String kaiinNo, boolean cutSalHuNameSizeOn){
		Integer cutSalHuNameSize = new Integer(100);
		if(cutSalHuNameSizeOn) {
			cutSalHuNameSize = this.hmCommonLogic.getIntegerParam( null, null, "hmma02804.HistHuName.cutsize");
		}
		List<SalesExpHistoryDto> salList = this.salesExpHistoryDao.selectSalesHistoryByKaiinNo(companyCd,officdCd,kaiinNo,cutSalHuNameSize,20);
		for(SalesExpHistoryDto sal : salList){
			sal.setSalesDetailsItems(this.salesDetailsDao.selectBySalesNo(sal.getCompanyCd(), sal.getOfficeCd(), sal.getSalTermId(), sal.getSalesNo()));
			//利用コースチケット
			sal.setSalesCourseTicketsDetailsDtoItems(this.getUsedCourseTicketsList(sal.getCompanyCd(), sal.getOfficeCd(), sal.getSalTermId(), sal.getSalesNo()));

		}
		return salList;
	}

	/**
	 * 利用コースチケット
	 *
	 * @param companyCd
	 * @param usedOfficeCd
	 * @param usedTermId
	 * @param usedSalesNo
	 * @return
	 */
	public List<SalesCourseTicketsDetailsDto> getUsedCourseTicketsList(Integer companyCd, Integer usedOfficeCd, String usedTermId, Integer usedSalesNo) {

		List<SalesCourseTicketsDetailsDto> list = new ArrayList<SalesCourseTicketsDetailsDto>();
		List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoList = salesCourseTicketsDetailsDao.selectUsedBySalesNo(companyCd, usedOfficeCd, usedTermId, usedSalesNo);
		if (salesCourseTicketsDetailsDtoList != null && salesCourseTicketsDetailsDtoList.size() > 0) {


			SalesCourseTicketsDetailsDto preDto = salesCourseTicketsDetailsDtoList.get(0);
			//施術名
			String ctdName = "";

    		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : salesCourseTicketsDetailsDtoList) {

    			if (preDto.getOfficeCd().equals(salesCourseTicketsDetailsDto.getOfficeCd()) &&
    					preDto.getTermId().equals(salesCourseTicketsDetailsDto.getTermId()) &&
    					preDto.getSalesCourseTicketsNo().equals(salesCourseTicketsDetailsDto.getSalesCourseTicketsNo())) {
    				if (!GrStr.isBlank(salesCourseTicketsDetailsDto.getCtdName())) {

    					if (GrStr.isBlank(ctdName)) {

    						ctdName += salesCourseTicketsDetailsDto.getCtdName();
    					} else {

    						ctdName += "、" + salesCourseTicketsDetailsDto.getCtdName();
    					}
    				}
    			} else {

        			if (!GrStr.isBlank(ctdName)) {
        				ctdName = "[" + ctdName + "]";
        			}
                	//商品名
                	preDto.setGoodsName(preDto.getGoodsName() + ctdName);

                	list.add(preDto);

                	ctdName = "";

    				if (!GrStr.isBlank(salesCourseTicketsDetailsDto.getCtdName())) {

    					if (GrStr.isBlank(ctdName)) {

    						ctdName += salesCourseTicketsDetailsDto.getCtdName();
    					} else {

    						ctdName += "、" + salesCourseTicketsDetailsDto.getCtdName();
    					}
    				}
    			}

    			preDto = salesCourseTicketsDetailsDto;
			}


			if (!GrStr.isBlank(ctdName)) {
				ctdName = "[" + ctdName + "]";
			}
        	//商品名
        	preDto.setGoodsName(preDto.getGoodsName() + ctdName);

        	list.add(preDto);

		}
		return list;
	}

	/**
	 * 前回と前々回の売上取得
	 * @param companyCd
	 * @param officeCd
	 * @param kaiinNo
	 * @return
	 */
	public List<SalesDto> selectLastSales(Integer companyCd,Integer officeCd,String kaiinNo){
		return this.salesDao.selectLastSales(companyCd, officeCd, kaiinNo, isDbVerUnder9());
	}

	/**
	 * 前回の注文内容取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salGroupNo
	 * @param salKaiinNo
	 * @return
	 */
	public List<SalesGroupDto> selectLastOrder(Integer companyCd,Integer officeCd,String termId,Integer salGroupNo, String salKaiinNo){
		return this.salesGroupDao.selectBySalGroupNo(companyCd, officeCd, termId, salGroupNo, salKaiinNo);
	}

	/**
	 * カルテ更新
	 * @param companyCd
	 * @param kokyakuCd
	 * @param kyaKarte
	 * @return
	 */
	public Integer updateKyaKarte(Integer companyCd, Integer kokyakuCd, String kyaKarte,HansokuUserDto huDto){
		return this.kokyakuDao.updateKyaKarte(companyCd, kokyakuCd, kyaKarte, huDto.getHaUserId());
	}

	/**
	 * 予約年月日で開始時間以降の予約Dtoを取得 担当者は指定せず全予約を取得する
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @param reservationStartTime
	 * @param reservationEndTime
	 * @return
	 */
	public List<ReservationDto> getTodayAllReservationDtoList(Integer companyCd, Integer officeCd, Timestamp reservationDate, Timestamp reservationStartTime, Timestamp reservationEndTime) {

		// 予約年月日で開始時間以降の予約Dtoを取得 担当者は指定せず全予約を取得する
		List<ReservationDto> rsvDtoList =
		this.reservationDao.selectReservationByPeriod(companyCd, officeCd, null,
				reservationDate, reservationStartTime, reservationEndTime);
		rsvDtoList.addAll(this.tentativeReservationDao.selectReservationByPeriod(companyCd, officeCd, null,
				reservationDate, reservationStartTime, reservationEndTime));
		Collections.sort(rsvDtoList, new ReservationComparator());

		return rsvDtoList;

	}

	/**
	 * ユーザの出勤時間レコードを取得する
	 * @param companyCd
	 * @param kokyakuCd
	 * @param kyaKarte
	 * @return
	 */
	public HaUserHolidayTimeDto[] getHaUserWorkdayList(Integer companyCd, Integer huhOfficeCd, String huhUserId, Date startDate, Date endDate){
		return this.haUserHolidayTimeDao.selectHaUserWorkdayList(companyCd, huhOfficeCd, huhUserId, startDate, endDate);
	}

	/**
	 * 予約タイムリスト作成
	 *
	 * @param reservationDate
	 * @param reservationStartTime
	 * @param reservationEndTime
	 * @return
	 */
	public List<ReservationTimeDto> createReservationTimeList(Timestamp reservationDate, Timestamp reservationStartTime, Timestamp reservationEndTime) {

		List<ReservationTimeDto> rsvTimeList = null;

		Timestamp st = reservationStartTime;
		Timestamp et = reservationEndTime;

		// 予約タイムリスト作成
		rsvTimeList = new ArrayList<ReservationTimeDto>();
		while( st.before(et) ) {
			ReservationTimeDto timeTable = new ReservationTimeDto();

			timeTable.setDate(reservationDate);
			timeTable.setStartTime(st);

			st = GrDate.addMinuteTimestamp(st, 5); // 予約時間単位加算

			// 営業終了時刻は超えるかチェック
			if(st.after(et)) {
				timeTable.setEndTime(et);	// 営業終了時刻が終了時刻
			} else {
				timeTable.setEndTime(st);
			}

			rsvTimeList.add(timeTable);
		}

		return rsvTimeList;
	}

	/**
	 * 予約時間帯のタイムリストを返す
	 * 「全スタッフ予約対応数超過」のチェックで使用
	 *
	 * 以下、タイムリスト設定内容
	 * ・全予約数：addAllCount()
	 * ・全スタッフ予約数：addAllStaffCount()
	 * ・同時間帯で登録されている予約数が全スタッフの対応可能人数を超えたステータス：setReservStatusNgOverLimitAll()
	 * ・予約数が座席数を超えたステータス：setReservStatusNgOverSeat()
	 *
	 * @param companyCd 会社コード
	 * @param officeCd 予約店舗コード
	 * @param reservationDate 予約年月日
	 * @param reservationStartTime 開始時間
	 * @param reservationEndTime 終了時間
	 * @param rsvDtoList 登録済み予約データ
	 * @param checkStaffList 担当者リスト
	 * @param startTime 予約可能開始時間
	 * @param goodsIdItems			選択商品リスト（利用コースチケットリストも含む）
	 * @param seatCount 座席数
	 * @param haUserAttendanceEnable 勤怠管理が有効か判断
	 * @param posSystemManageDto 予約管理アラート設定
	 * @return
	 */
   	public List<ReservationTimeDto> getJudgeResrvTimeList(Integer companyCd, Integer officeCd, Timestamp reservationDate, Timestamp reservationStartTime, Timestamp reservationEndTime,
   			List<ReservationDto> rsvDtoList, List<HansokuUserExpReservationDto> checkStaffList, Timestamp startTime, List<String> goodsIdItems,
   			int seatCount, boolean haUserAttendanceEnable, PosSystemManageDto posSystemManageDto) throws ParseException {

		List<ReservationTimeDto> rsvTimeList = this.createReservationTimeList(reservationDate, reservationStartTime, reservationEndTime);


		//予約対応可能人数制限チェック
		int tanCnt = 0;
		for (HansokuUserExpReservationDto hansokuUserExpReservationDto : checkStaffList) {
			//予約時間が入っている担当者のみ対象
			if (!GrStr.isBlank(hansokuUserExpReservationDto.getReservationStartTimeStr()) && !GrStr.isBlank(hansokuUserExpReservationDto.getReservationEndTimeStr())) {
        		tanCnt++;
			}
		}

		// バグ・障害 #3861 対応

		List<HansokuUserDto> hansokuUserList = null;
		//当日対応可能スタッフ
		//スタッフ取得の条件に対応可能商品を含めない（全予約と商品対応可能スタッフの対応可能人数を比較していたため、空きがあるのに予約が取れない）
		//doc\3.詳細設計\LiveMembers\スタッフ取得の条件に対応可能商品を含めない.xlsx
		//指名無しの場合は商品対応できるスタッフが居るか確認
   		if (tanCnt == 0) {
   			hansokuUserList = this.getHansokuUserDtoList(companyCd, officeCd, reservationDate, reservationStartTime, reservationEndTime, goodsIdItems);
   			if (hansokuUserList == null || hansokuUserList.size() == 0) {
   				hansokuUserList = new ArrayList<HansokuUserDto>();
   			} else {
       			hansokuUserList = this.getHansokuUserDtoList(companyCd, officeCd, reservationDate, reservationStartTime, reservationEndTime, null);
   			}
   		} else {
   			hansokuUserList = this.getHansokuUserDtoList(companyCd, officeCd, reservationDate, reservationStartTime, reservationEndTime, null);
   		}

		// 全スタッフの対応可能人数を算出。ただし、当日お休みのスタッフは除外
		if (hansokuUserList != null) {

        	int allStaffCapacity = 0;	// 全スタッフ対応可能人数合計値

			for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {

        		allStaffCapacity = 0;
        		for(HansokuUserDto haUserDto : hansokuUserList) {

            		//「スタッフ休日」チェック
            		if (posSystemManageDto.isPsmAlertStaffHoliday()) {

            			if (!haUserDto.isNotImpossibleReserveDay()) {
            				continue;
            			}
            		}

            		//「スタッフ予約可能時間外」チェック
            		if (posSystemManageDto.isPsmAlertStaffTime()) {

        				if (!(this.haUserHolidayLogic.isNotImpossibleReserveTimeSpan(
        						companyCd,
        						officeCd,
        						haUserDto.getHaUserId(),
        						reservationDate,
        						rsvTimeTbl.getStartTime(),
        						rsvTimeTbl.getEndTime(), haUserDto.getWorkdayList(), haUserDto.getBeforeDateWorkdayList(), haUserAttendanceEnable) &&
        						this.haUserHolidayLogic.helpStaffCheck(haUserDto.getLstOtherHelpUser(),
        								rsvTimeTbl.getStartTime(), rsvTimeTbl.getEndTime(),
        								haUserDto.isHelpUser(), haUserDto.getLstHelpUser(), reservationDate))) {
        					continue;
        				}
            		}

        			Integer tmpCapacity = 0;
    				tmpCapacity = haUserDto.getReservationCapacity();
        			if(null != tmpCapacity && 0 < tmpCapacity) {
        				allStaffCapacity += tmpCapacity;
        			}
        			// 担当者休日の場合は除外
        		}

        		rsvTimeTbl.setAllStaffCapacity(allStaffCapacity);
			}
		}

		// 登録する予約の開始時間
		Calendar calRegistStTime = GrDate.cnvTimestamp2Calendar(reservationStartTime);
		// 登録する予約の終了時間
		Calendar calRegistEdTime = GrDate.cnvTimestamp2Calendar(reservationEndTime);

		//今回予約数を予約タイムリストに加算（複数スタッフが選択できるため）
		for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {

			//(予約可能 OR 営業時間内に処理不可能) AND
			//(判定開始時刻 = 予約開始時刻 OR
			//(判定開始時刻 < 予約開始時刻 AND 判定終了時刻 > 予約開始時刻) OR
			//(判定開始時刻 > 予約開始時刻 AND 判定終了時刻 < 予約終了時刻) OR
			//(判定開始時刻 > 予約開始時刻 AND 判定開始時刻 < 予約終了時刻 AND 判定終了時刻 > 予約終了時刻) OR
			//(判定終了時刻 = 予約終了時刻))
			if((rsvTimeTbl.getStartTime().equals(reservationStartTime) ||
					(rsvTimeTbl.getStartTime().before(reservationStartTime) && rsvTimeTbl.getEndTime().after(reservationStartTime)) ||
					(rsvTimeTbl.getStartTime().after(reservationStartTime) && rsvTimeTbl.getEndTime().before(reservationEndTime)) ||
					(rsvTimeTbl.getStartTime().after(reservationStartTime) && rsvTimeTbl.getStartTime().before(reservationEndTime) && rsvTimeTbl.getEndTime().after(reservationEndTime)) ||
					(rsvTimeTbl.getEndTime().equals(reservationEndTime)))) {

       			rsvTimeTbl.addAllCount();	// 予約数加算
			}

			//各スタッフ
    		if (tanCnt > 0) {
        		for (HansokuUserExpReservationDto otherHansokuUserExpReservationDto : checkStaffList) {

        			//予約時間が入っている担当者のみ対象
        			if (!GrStr.isBlank(otherHansokuUserExpReservationDto.getReservationStartTimeStr()) && !GrStr.isBlank(otherHansokuUserExpReservationDto.getReservationEndTimeStr())) {

            			Timestamp tantouStartTime = GrDate.strToTimestamp( "1970/01/01 " + otherHansokuUserExpReservationDto.getReservationStartTimeStr() + ":00", "yyyy/MM/dd HH:mm:ss");
            			Timestamp tantouEndTime = GrDate.strToTimestamp( "1970/01/01 " + otherHansokuUserExpReservationDto.getReservationEndTimeStr() + ":00", "yyyy/MM/dd HH:mm:ss");

                		tantouStartTime = this.combineReservationDateTime(reservationDate, tantouStartTime, startTime);
                		tantouEndTime = this.combineReservationDateTime(reservationDate, tantouEndTime, startTime);

        				//(予約可能 OR 営業時間内に処理不可能) AND
        				//(判定開始時刻 = 予約開始時刻 OR
        				//(判定開始時刻 < 予約開始時刻 AND 判定終了時刻 > 予約開始時刻) OR
        				//(判定開始時刻 > 予約開始時刻 AND 判定終了時刻 < 予約終了時刻) OR
        				//(判定開始時刻 > 予約開始時刻 AND 判定開始時刻 < 予約終了時刻 AND 判定終了時刻 > 予約終了時刻) OR
        				//(判定終了時刻 = 予約終了時刻))
        				if((rsvTimeTbl.getStartTime().equals(tantouStartTime) ||
        						(rsvTimeTbl.getStartTime().before(tantouStartTime) && rsvTimeTbl.getEndTime().after(tantouStartTime)) ||
        						(rsvTimeTbl.getStartTime().after(tantouStartTime) && rsvTimeTbl.getEndTime().before(tantouEndTime)) ||
        						(rsvTimeTbl.getStartTime().after(tantouStartTime) && rsvTimeTbl.getStartTime().before(tantouEndTime) && rsvTimeTbl.getEndTime().after(tantouEndTime)) ||
        						(rsvTimeTbl.getEndTime().equals(tantouEndTime)))) {

                			rsvTimeTbl.addAllStaffCount();	// 予約スタッフ数加算
        				}
        			}
        		}

        	//未設定
    		} else {

				//(予約可能 OR 営業時間内に処理不可能) AND
				//(判定開始時刻 = 予約開始時刻 OR
				//(判定開始時刻 < 予約開始時刻 AND 判定終了時刻 > 予約開始時刻) OR
				//(判定開始時刻 > 予約開始時刻 AND 判定終了時刻 < 予約終了時刻) OR
				//(判定開始時刻 > 予約開始時刻 AND 判定開始時刻 < 予約終了時刻 AND 判定終了時刻 > 予約終了時刻) OR
				//(判定終了時刻 = 予約終了時刻))
				if((rsvTimeTbl.getStartTime().equals(reservationStartTime) ||
						(rsvTimeTbl.getStartTime().before(reservationStartTime) && rsvTimeTbl.getEndTime().after(reservationStartTime)) ||
						(rsvTimeTbl.getStartTime().after(reservationStartTime) && rsvTimeTbl.getEndTime().before(reservationEndTime)) ||
						(rsvTimeTbl.getStartTime().after(reservationStartTime) && rsvTimeTbl.getStartTime().before(reservationEndTime) && rsvTimeTbl.getEndTime().after(reservationEndTime)) ||
						(rsvTimeTbl.getEndTime().equals(reservationEndTime)))) {

           			rsvTimeTbl.addAllStaffCount();	// 予約スタッフ数加算
				}
    		}
		}

		// 予約数カウント および 予約可否判定処理
		for(ReservationDto rsvDto : rsvDtoList) {

			// 予約スタッフ毎チェック処理
			Calendar calStaffStTime = GrDate.cnvTimestamp2Calendar(rsvDto.getStaffStartTime());
			Calendar calStaffEdTime = GrDate.cnvTimestamp2Calendar(rsvDto.getStaffEndTime());
			for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {

				// 予約タイムリストのチェック
				Calendar calStart = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getStartTime());
				Calendar calEnd = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getEndTime());

				//予約数と座席数のチェック
				//予約のリスト(rsvDtoList)は複数担当分のリストなので
				//メイン担当の予約だけチェックする（指名無しも）
				if (rsvDto.isMainReservationFlg()) {

    				// 新規登録する予約開始から終了時間内だけチェックを行う。
    				// (POSレジから予約登録すると制限数を超える場合がありえるため新規登録予約の時間以外のチェックは行わない)
    				if( (calStart.equals(calRegistStTime) ||
    						(calStart.before(calRegistStTime) && calEnd.after(calRegistStTime)) ||
    						(calStart.after(calRegistStTime) && calEnd.before(calRegistEdTime)) ||
    						(calStart.after(calRegistStTime) && calStart.before(calRegistEdTime) && calEnd.after(calRegistEdTime)) ||
    						(calEnd.equals(calRegistEdTime))) ) {

            			//予約時間
            			Calendar calRsvStTime = GrDate.cnvTimestamp2Calendar(rsvDto.getReservationStartTime());
            			Calendar calRsvEdTime = GrDate.cnvTimestamp2Calendar(rsvDto.getReservationEndTime());

    					// 登録済み予約時間内の予約タイムリストについてチェックする
    					//(予約可能 OR 営業時間内に処理不可能) AND
    					//(判定開始時刻 = 予約開始時刻 OR
    					//(判定開始時刻 < 予約開始時刻 AND 判定終了時刻 > 予約開始時刻) OR
    					//(判定開始時刻 > 予約開始時刻 AND 判定終了時刻 < 予約終了時刻) OR
    					//(判定開始時刻 > 予約開始時刻 AND 判定開始時刻 < 予約終了時刻 AND 判定終了時刻 > 予約終了時刻) OR
    					//(判定終了時刻 = 予約終了時刻))
    					if((rsvTimeTbl.isReservation()|| rsvTimeTbl.isOverTime()) &&
    							(calStart.equals(calRsvStTime) ||
    							(calStart.before(calRsvStTime) && calEnd.after(calRsvStTime)) ||
    							(calStart.after(calRsvStTime) && calEnd.before(calRsvEdTime)) ||
    							(calStart.after(calRsvStTime) && calStart.before(calRsvEdTime) && calEnd.after(calRsvEdTime)) ||
    							(calEnd.equals(calRsvEdTime)))) {

    						rsvTimeTbl.addAllCount();	// 予約数加算

    						if(rsvTimeTbl.isReservation() || rsvTimeTbl.isOverTime()) {

        						if(0 < seatCount && seatCount < rsvTimeTbl.getAllCount()) {
        							// 座席数オーバー
        							rsvTimeTbl.setReservStatusNgOverSeat();	// 店舗 座席数超過
        						}
    						}
    					}
					}
				}

				// 新規登録する予約開始から終了時間内だけチェックを行う。
				// (POSレジから予約登録すると制限数を超える場合がありえるため新規登録予約の時間以外のチェックは行わない)
				if( (calStart.equals(calRegistStTime) ||
						(calStart.before(calRegistStTime) && calEnd.after(calRegistStTime)) ||
						(calStart.after(calRegistStTime) && calEnd.before(calRegistEdTime)) ||
						(calStart.after(calRegistStTime) && calStart.before(calRegistEdTime) && calEnd.after(calRegistEdTime)) ||
						(calEnd.equals(calRegistEdTime))) ) {

					// 登録済み予約時間内の予約タイムリストについてチェックする
					//(予約可能 OR 営業時間内に処理不可能) AND
					//(判定開始時刻 = 予約開始時刻 OR
					//(判定開始時刻 < 予約開始時刻 AND 判定終了時刻 > 予約開始時刻) OR
					//(判定開始時刻 > 予約開始時刻 AND 判定終了時刻 < 予約終了時刻) OR
					//(判定開始時刻 > 予約開始時刻 AND 判定開始時刻 < 予約終了時刻 AND 判定終了時刻 > 予約終了時刻) OR
					//(判定終了時刻 = 予約終了時刻))
					if(
							//(rsvTimeTbl.isReservation()|| rsvTimeTbl.isOverTime()) &&
							(calStart.equals(calStaffStTime) ||
							(calStart.before(calStaffStTime) && calEnd.after(calStaffStTime)) ||
							(calStart.after(calStaffStTime) && calEnd.before(calStaffEdTime)) ||
							(calStart.after(calStaffStTime) && calStart.before(calStaffEdTime) && calEnd.after(calStaffEdTime)) ||
							(calEnd.equals(calStaffEdTime)))) {

						rsvTimeTbl.addAllStaffCount();	// 予約スタッフ数加算
					}
				}

				if(calStart.after(calStaffEdTime)) {
					break;	// 次の予約チェックへ
				}
			}	// End of for 予約タイムリスト
		}	// End of for 予約毎のチェック


		//全スタッフ予約対応数超過
		for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {

			// 予約タイムリストのチェック
			Calendar calStart = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getStartTime());
			Calendar calEnd = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getEndTime());

			// 新規登録する予約開始から終了時間内だけチェックを行う。
			// (POSレジから予約登録すると制限数を超える場合がありえるため新規登録予約の時間以外のチェックは行わない)
			if( (calStart.equals(calRegistStTime) ||
					(calStart.before(calRegistStTime) && calEnd.after(calRegistStTime)) ||
					(calStart.after(calRegistStTime) && calEnd.before(calRegistEdTime)) ||
					(calStart.after(calRegistStTime) && calStart.before(calRegistEdTime) && calEnd.after(calRegistEdTime)) ||
					(calEnd.equals(calRegistEdTime))) ) {

        		//全スタッフの対応可能人数を超える
        		if (rsvTimeTbl.getAllStaffCapacity() < rsvTimeTbl.getAllStaffCount()) {
    				rsvTimeTbl.setReservStatusNgOverLimitAll();	// 予約数超過
        		}
			}
		}

		return rsvTimeList;
   	}

   	/**
	 * 指名無しでの予約で
	 * 作業開始から終了まで対応可能なスタッフのリストを返す
   	 *
   	 * @param companyCd 会社コード
   	 * @param officeCd 店舗コード
   	 * @param reservationDate 予約日
   	 * @param reservationStartTime 予約開始時刻
   	 * @param reservationEndTime 予約終了時刻
   	 * @param rsvDtoList スタッフ割り当て済みの全当日予約
	 * @param hansokuUserDtoList 当日対応可能スタッフ
	 * @param haUserAttendanceEnable 勤怠管理が有効か判断
	 * @param posSystemManageDto 予約管理アラート設定
   	 * @throws ParseException
	 * @return
   	 */
	public List<String> hansokuUserReservationMap(Integer companyCd, Integer officeCd, Timestamp reservationDate,
			Timestamp reservationStartTime, Timestamp reservationEndTime, List<ReservationDto> rsvDtoList,
			List<HansokuUserDto> hansokuUserDtoList, boolean haUserAttendanceEnable, PosSystemManageDto posSystemManageDto) throws ParseException {

		//スタッフごとに予約枠のリストを作る
		HashMap<HansokuUserDto, List<ReservationTimeDto>> reservationMap = new HashMap<HansokuUserDto, List<ReservationTimeDto>>();

		try {
    		ReservationTimeDto reservationTimeDto = null;
    		for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {
        		reservationMap.put(hansokuUserDto, this.createReservationTimeList(reservationDate, reservationStartTime, reservationEndTime));
    		}

       		//スタッフの予約枠ごとにスタッフが担当する登録済み予約数を入れる
    		List<ReservationTimeDto> reservationTimeDtoList = null;
    		for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {

    			reservationTimeDtoList = reservationMap.get(hansokuUserDto);
        		for(ReservationDto rsvDto : rsvDtoList) {

        			//自分の予約を対象にカウント
        			if (!hansokuUserDto.getHaUserId().equals(rsvDto.getTantouId())) {
        				continue;
        			}
        			// 予約毎チェック処理
        			Calendar calRsvStTime = GrDate.cnvTimestamp2Calendar(rsvDto.getReservationStartTime());
        			Calendar calRsvEdTime = GrDate.cnvTimestamp2Calendar(rsvDto.getReservationEndTime());

        			for (ReservationTimeDto rsvTimeTbl : reservationTimeDtoList) {
        				// 予約タイムリストのチェック
        				Calendar calStart = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getStartTime());
        				Calendar calEnd = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getEndTime());
        				if(
        						(calStart.equals(calRsvStTime) ||
        						(calStart.before(calRsvStTime) && calEnd.after(calRsvStTime)) ||
        						(calStart.after(calRsvStTime) && calEnd.before(calRsvEdTime)) ||
        						(calStart.after(calRsvStTime) && calStart.before(calRsvEdTime) && calEnd.after(calRsvEdTime)) ||
        						(calEnd.equals(calRsvEdTime)))) {
        					rsvTimeTbl.addSameTimeStaffCnt();	// 担当スタッフ予約数加算

        				}
        			}
        		}
    		}

    		//作業開始から終了まで一人のスタッフが対応できるか予約枠ごとに確認
   			List<String> reserveableStaff = new ArrayList<String>();
   			//スタッフごとに予約枠の開始時間から作業終了までの時間帯で予約可否を確認
    		for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {

        		//「スタッフ休日」チェック
        		if (posSystemManageDto.isPsmAlertStaffHoliday()) {
        			//スタッフが休日ならば対象外
            		if (!hansokuUserDto.isNotImpossibleReserveDay()) {
        				continue;
            		}
        		}

    			reservationTimeDtoList = reservationMap.get(hansokuUserDto);
    			boolean userNGFlg = false;
    			for (int n = 0; n < reservationTimeDtoList.size(); n++) {

    				reservationTimeDto = reservationTimeDtoList.get(n);

            		//「スタッフ予約可能時間外」チェック
            		if (posSystemManageDto.isPsmAlertStaffTime()) {
        				//予約不可能
        				if (!(this.haUserHolidayLogic.isNotImpossibleReserveTimeSpan(
        						companyCd,
        						officeCd,
        						hansokuUserDto.getHaUserId(),
        						reservationDate,
        						reservationTimeDto.getStartTime(),
        						reservationTimeDto.getEndTime(), hansokuUserDto.getWorkdayList(), hansokuUserDto.getBeforeDateWorkdayList(), haUserAttendanceEnable) &&
        						this.haUserHolidayLogic.helpStaffCheck(hansokuUserDto.getLstOtherHelpUser(),
        								reservationTimeDto.getStartTime(), reservationTimeDto.getEndTime(),
        								hansokuUserDto.isHelpUser(), hansokuUserDto.getLstHelpUser(), reservationDate))) {
        					userNGFlg = true;
        					break;
        				}
            		}

    				//予約が対応可能人数分入っていれば終了
    				if (reservationTimeDto.getSameTimeStaffCnt() >= hansokuUserDto.getReservationCapacity()) {
    					userNGFlg = true;
    					break;
    				}
    			}
    			//対応できるスタッフが入れば終了
    			if (!userNGFlg) {
    				reserveableStaff.add(hansokuUserDto.getHaUserId());
    			}
    		}

    		return reserveableStaff;

		} finally {
			if (reservationMap != null) {
				reservationMap.clear();
				reservationMap = null;
			}
		}
	}

	/**
	 * 予約商品の取得
	 *
	 * @param reservationDto
	 * @return
	 */
	public List<String> createGoodsIdList(ReservationDto reservationDto) {

		List<String> goodsIdList = new ArrayList<String>();
		List<ReservationDetailsDto> reservationDetailsDtoList = null;

		//外部予約
        if (reservationDto.gettReservationCd() != null) {

        	reservationDetailsDtoList = this.reservationDetailsDao.selectGoodsByTentativeReservation(reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.gettReservationCd(), false);
        } else {

        	reservationDetailsDtoList = this.reservationDetailsDao.selectGoodsByReservation(reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd(), false);
        }

        if (reservationDetailsDtoList != null) {
    		for (ReservationDetailsDto reservationDetailsDto : reservationDetailsDtoList) {
        		if (!GrStr.isBlank(reservationDetailsDto.getGoodsId())) {
        			goodsIdList.add(reservationDetailsDto.getGoodsId());
        		}
    		}
        }

        //予約コースチケット
        if (reservationDto.gettReservationCd() == null) {

        	List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoList = this.salesCourseTicketsDetailsDao.selectByreservationCd(reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());
        	if (salesCourseTicketsDetailsDtoList != null) {
        		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : salesCourseTicketsDetailsDtoList) {
        			if (!GrStr.isBlank(salesCourseTicketsDetailsDto.getGoodsId())) {
        				goodsIdList.add(salesCourseTicketsDetailsDto.getGoodsId());
        			}
        		}
        	}
        }

        if (goodsIdList != null && goodsIdList.size() == 0) {
        	goodsIdList = null;
        }

		return goodsIdList;
	}

	/**
	 * 登録済みの未設定予約をスタッフに割り振り後、今回の予約が可能かチェック
	 *
	 * 予約の割り振り方を変えて、予約可能になるまで繰り返す。
	 *
	 * @param freeStaffRsvDtoList 登録済みの未設定予約リスト
	 * @param staffRsvDtoList 登録済みの指名予約リスト(再帰呼び出しで割り振った未設定予約も含む)
	 * @param freeReservCnt 登録済みの未設定予約数
	 * @param idx 未設定予約のインデックス
	 * @param currentCompanyCd 今回予約の会社コード
	 * @param currentOfficeCd 今回予約の店舗コード
	 * @param currentReservationDate 今回予約の予約日付
	 * @param currentReservationStartTime 今回予約の開始時間
	 * @param currentReservationEndTime 今回予約の終了時間
	 * @param hansokuUserList 当日対応可能スタッフ
	 * @param haUserAttendanceEnable 勤怠管理が有効か判断
	 * @param posSystemManageDto 予約管理アラート設定
	 * @return
	 * @throws ParseException
	 */
	public boolean searchFreeStaff(List<ReservationDto> freeStaffRsvDtoList, List<ReservationDto> staffRsvDtoList, int freeReservCnt, int idx, Integer currentCompanyCd, Integer currentOfficeCd,
		Timestamp currentReservationDate, Timestamp currentReservationStartTime, Timestamp currentReservationEndTime,
		List<HansokuUserDto> hansokuUserDtoList, boolean haUserAttendanceEnable, PosSystemManageDto posSystemManageDto) throws ParseException {
		HashMap<ReservationDto, List<HansokuUserDto>> hansokuUserListMap = new HashMap<ReservationDto, List<HansokuUserDto>>();
		HashMap<String, List<String>> reserveGoodsIdListMap = new HashMap<String, List<String>>();
        boolean result =  this.searchFreeStaffImpl(
                freeStaffRsvDtoList, staffRsvDtoList, freeReservCnt, idx, currentCompanyCd, currentOfficeCd,
                currentReservationDate, currentReservationStartTime, currentReservationEndTime,
                hansokuUserDtoList, haUserAttendanceEnable, posSystemManageDto, reserveGoodsIdListMap, hansokuUserListMap);
        if (null != hansokuUserListMap) {
        	hansokuUserListMap.clear();
        	hansokuUserListMap = null;
        }
        if (null != reserveGoodsIdListMap) {
        	reserveGoodsIdListMap.clear();
        	reserveGoodsIdListMap = null;
        }
        return result;
    }

    /**
     * searchFreeStaff()の実処理
     *
	 * @param freeStaffRsvDtoList 登録済みの未設定予約リスト
	 * @param staffRsvDtoList 登録済みの指名予約リスト(再帰呼び出しで割り振った未設定予約も含む)
	 * @param freeReservCnt 登録済みの未設定予約数
	 * @param idx 未設定予約のインデックス
	 * @param currentCompanyCd 今回予約の会社コード
	 * @param currentOfficeCd 今回予約の店舗コード
	 * @param currentReservationDate 今回予約の予約日付
	 * @param currentReservationStartTime 今回予約の開始時間
	 * @param currentReservationEndTime 今回予約の終了時間
	 * @param hansokuUserListMap 当日対応可能スタッフ
	 * @param haUserAttendanceEnable 勤怠管理が有効か判断
	 * @param posSystemManageDto 予約管理アラート設定
     * @param reserveGoodsIdList ユーザごとの対応可能商品リスト
     * @param hansokuUserListMap 指名なし予約と、指名無し予約の商品対応可能スタッフリストのマップ
	 * @return
	 * @throws ParseException
	 */
	private boolean searchFreeStaffImpl(List<ReservationDto> freeStaffRsvDtoList, List<ReservationDto> staffRsvDtoList, int freeReservCnt, int idx, Integer currentCompanyCd, Integer currentOfficeCd,
		Timestamp currentReservationDate, Timestamp currentReservationStartTime, Timestamp currentReservationEndTime,
		List<HansokuUserDto> hansokuUserDtoList, boolean haUserAttendanceEnable, PosSystemManageDto posSystemManageDto,
        HashMap<String, List<String>> reserveGoodsIdListMap, HashMap<ReservationDto, List<HansokuUserDto>> hansokuUserListMap) throws ParseException {

		//------今回の予約が可能かチェック
		//登録済みの未設定予約が無い、または全ての指名無し予約割り振り後に呼ばれた
		if (freeReservCnt == 0 || freeReservCnt == idx) {

			//今回の予約を担当できるスタッフ検索
        	List<String> freeStaff = this.hansokuUserReservationMap(currentCompanyCd, currentOfficeCd, currentReservationDate,
        			currentReservationStartTime, currentReservationEndTime, staffRsvDtoList,
        			hansokuUserDtoList, haUserAttendanceEnable, posSystemManageDto);

        	if (freeStaff != null && freeStaff.size() > 0) {
        		return true;
        	} else {
        		return false;
        	}
		}
		//------今回の予約が可能かチェック ここまで

		//------再帰呼び出しで登録済み指名無し予約をスタッフに割り当てる
		ReservationDto reservationDto = freeStaffRsvDtoList.get(idx);
    	idx++;

   		//「ユーザごとの対応可能商品」チェック
    	List<String> reserveGoodsIdList = null;
    	if (posSystemManageDto.isPsmAlertStaffGoods()) {
        	String pkeyOfReservation = reservationDto.getCompanyCd() + "_" + reservationDto.getOfficeCd() + "_" + reservationDto.getTermId() + "_" + reservationDto.getReservationCd();
            if (!reserveGoodsIdListMap.containsKey(pkeyOfReservation)) {
                reserveGoodsIdList = this.createGoodsIdList(reservationDto);
                reserveGoodsIdListMap.put(pkeyOfReservation, reserveGoodsIdList);
            }
            else {
            	reserveGoodsIdList = reserveGoodsIdListMap.get(pkeyOfReservation);
            }
    	}
    	//指名無し予約の商品対応可能スタッフ
        if (null != hansokuUserListMap && true == hansokuUserListMap.isEmpty()) {
        	for (ReservationDto rdto : freeStaffRsvDtoList) {
	            List<HansokuUserDto> hansokuUserList = this.getHansokuUserDtoList(rdto.getCompanyCd(), rdto.getOfficeCd(), rdto.getReservationDate(),
	            		rdto.getReservationStartTime(), rdto.getReservationEndTime(), reserveGoodsIdList);
	            hansokuUserListMap.put(rdto, hansokuUserList);
        	}
        }
        List<HansokuUserDto> hansokuUserList = hansokuUserListMap.get(reservationDto);

		//未設定予約の対応可能スタッフの検索
		List<String> reserveableStaffList = this.hansokuUserReservationMap(reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getReservationDate(),
    			reservationDto.getReservationStartTime(), reservationDto.getReservationEndTime(), staffRsvDtoList,
    			hansokuUserList, haUserAttendanceEnable, posSystemManageDto);

		if (reserveableStaffList != null && reserveableStaffList.size() > 0) {

			for (String tantouId : reserveableStaffList) {

				//未設定予約をスタッフに割り当て
				reservationDto.setTantouId(tantouId);
        		List<ReservationDto> tmpRsvDtoList = new ArrayList<ReservationDto>();
        		for(ReservationDto rsvDto : staffRsvDtoList) {
        			tmpRsvDtoList.add(rsvDto.clone());
        		}
				tmpRsvDtoList.add(reservationDto);

				boolean statusOK = searchFreeStaffImpl(freeStaffRsvDtoList, tmpRsvDtoList, freeReservCnt, idx,
					currentCompanyCd, currentOfficeCd, currentReservationDate, currentReservationStartTime, currentReservationEndTime,
					hansokuUserDtoList, haUserAttendanceEnable, posSystemManageDto, reserveGoodsIdListMap, hansokuUserListMap);

				if (statusOK) {
					return true;
				}
			}
		}

		return false;

	}

	/**
	 * 店舗座席数を取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @return 店舗座席数
	 */
	public int getScSeatCount(Integer companyCd, Integer officeCd, Timestamp reservationDate) {
		// 最新の座席数を取得
		SeatCountDto scDto = seatCountDao.selectSeat(companyCd, officeCd, timestamp2Date(reservationDate));
		if(scDto != null && scDto.getScSeatCount() != null) {
			return scDto.getScSeatCount();
		}
		return 0;
	}

	/**
	 * 各スタッフごとに、選択商品中で対応不可能商品を作成
	 * 商品名は改行で区切り
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsTantouReservationDetailsDtoItems
	 * @return
	 */
	public HashMap<String, String> createNgServiceGoodsMap(Integer companyCd, Integer officeCd, List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems) {

		HashMap<String, String> ngServiceGoodsMap = new HashMap<String,String>();

		for (ReservationDetailsDto reservationDetailsDto : goodsTantouReservationDetailsDtoItems) {

			if (!this.haUserNotGoodsDao.selectGoodsListByHaUserIdAndGoodsId(companyCd, reservationDetailsDto.getReservationGoodsTantouId(), reservationDetailsDto.getGoodsId())) {

				String msg = ngServiceGoodsMap.get(reservationDetailsDto.getReservationGoodsTantouId());
				if (msg == null) {
					msg = reservationDetailsDto.getReservationGoodsTantouName() + "：";
				}
				msg += "\n" + reservationDetailsDto.getGoodsName();
				ngServiceGoodsMap.put(reservationDetailsDto.getReservationGoodsTantouId(), msg);

			}
		}

		return ngServiceGoodsMap;
	}

	/**
	 * 他店舗ヘルプ状況を取得する
	 */
	public List<HaUserHelpDto> selectListByOtherOfficeHelp(Integer companyCd, Integer officeCd, String haUserId, Timestamp reservationDate) {
		return this.haUserHelpDao.selectListByOtherOfficeHelp(companyCd, officeCd, haUserId, reservationDate);
	}

	/**
	 * 自店舗ヘルプ担当者を取得する
	 */
	public List<HaUserHelpDto> selectListByHelpUser(Integer companyCd, Integer officeCd, String haUserId, Timestamp reservationDate) {
		return this.haUserHelpDao.selectListByHelpUser(companyCd, officeCd, haUserId, reservationDate);
	}

	/**
	 * 他店舗所属はヘルプユーザとみなす
	 */
	public int existByHaUserIdOfficeCd(Integer companyCd, Integer officeCd, String haUserId) {
		return this.tenpoGroupMappingDao.existByHaUserIdOfficeCd(companyCd, officeCd, haUserId);
	}

	/**
	 * 予約管理アラート設定
	 */
	public PosSystemManageDto getPosSystemManageDto(Integer companyCd, Integer officeCd) {
		return this.posSystemManageDao.selectById2(companyCd, officeCd);
	}

	/**
	 * 商品が対応可能なスタッフのリスト
	 * 予約可否判断で使用するためのシフトもスタッフごとに取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @param reservationStartTime
	 * @param reservationEndTime
	 * @param goodsIdIList 選択商品リスト（利用コースチケットリストも含む）
	 * @return
	 * @throws ParseException
	 */
	public List<HansokuUserDto> getHansokuUserDtoList(Integer companyCd, Integer officeCd, Timestamp reservationDate,
			Timestamp reservationStartTime, Timestamp reservationEndTime, List<String> goodsIdIList) throws ParseException {

		Calendar calCdtStTime = GrDate.cnvTimestamp2Calendar(reservationStartTime);
		Calendar calCdtEdTime = GrDate.cnvTimestamp2Calendar(reservationEndTime);
		List<HansokuUserDto> hansokuUserList = this.haUserHolidayLogic.getHansokuUserAndHelp(companyCd, officeCd, goodsIdIList, calCdtStTime, calCdtEdTime, false);

		if (hansokuUserList != null) {

    		for(HansokuUserDto haUserDto : hansokuUserList) {

    			// 店員の予約不可チェックフラグ
    			haUserDto.setNotImpossibleReserveDay(this.haUserHolidayLogic.isNotImpossibleReserveDate(
                				companyCd,
                				officeCd,
                				haUserDto.getHaUserId(),
                				reservationDate));

        		Date dtDate = null;
        		try {
        			dtDate = GrDate.timestampToDate(reservationDate);
        		} catch(ParseException e) {}

        		// 予約日「当日」分のシフト
        		haUserDto.setWorkdayList(this.getHaUserWorkdayList(companyCd, officeCd, haUserDto.getHaUserId(), dtDate, dtDate));

        		// 予約日「前日」分のシフトでチェックする
        		// （時間が翌日（24時以降）になる予約のため）
        		Timestamp beforeDate = GrDate.addDate(reservationDate, -1);
        		try {
        			dtDate = GrDate.timestampToDate(beforeDate);
        		} catch(ParseException e) {}

        		// 前日分の出勤レコード
        		haUserDto.setBeforeDateWorkdayList(this.getHaUserWorkdayList(companyCd, officeCd, haUserDto.getHaUserId(), dtDate, dtDate));

        		// 他店舗ヘルプ状況を取得する
        		haUserDto.setLstOtherHelpUser(this.selectListByOtherOfficeHelp(companyCd, officeCd, haUserDto.getHaUserId(), reservationDate));

        		// 自店舗ヘルプ担当者を取得する
        		haUserDto.setLstHelpUser(this.selectListByHelpUser(companyCd, officeCd, haUserDto.getHaUserId(), reservationDate));

        		// 他店舗所属はヘルプユーザとみなす
        		int eo = this.existByHaUserIdOfficeCd(companyCd, officeCd, haUserDto.getHaUserId());
        		haUserDto.setHelpUser(eo == 0 ? true:false);
    		}
		}

		return hansokuUserList;
	}

	/**
	 * 最低施術間隔（日数）のチェックを行う
	 * @param companyCd 会社コード
	 * @param kaiinNo 会員番号
	 * @param goodsIdList 商品IDの一覧
	 * @param ticketList 販売済みコースチケット明細の一覧
	 * @param requestDate 予約日
	 * @return 最低施術間隔（日数）が経過している場合は null, 最低施術間隔（日数）が経過していない場合は次回施術可能日(yyyyMMdd)
	 */
	public String checkMedicalInterval(Integer companyCd, String kaiinNo, List<String> goodsIdList, List<SalesCourseTicketsDetailsDto> ticketList, List<SalesMonthlyMembershipFeeTicketsDto> monthlyticketList, String requestDate) throws ParseException {
		return this.medicalIntervalManageLogic.checkMedicalInterval(companyCd, kaiinNo, goodsIdList, ticketList, monthlyticketList, requestDate);
	}
}
