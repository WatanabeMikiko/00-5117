package jp.co.groony.hm.web.hmma.hmma060;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.dto.HaUserAttendanceByDayDto;
import jp.co.groony.hm.dto.HaUserAttendanceDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.logic.HaUserAttendanceLogic;
import jp.co.groony.hm.logic.HaUserHolidayLogic;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.util.GrDate;

public class Hmma06006Logic extends Hmma060Logic {


	/**
	 * ワーニングメッセージ用単語
	 */
	static final String WARNING_MSG_WORD_WORK_START    = "出勤時間";
	static final String WARNING_MSG_WORD_WORK_END      = "退勤時間";
	static final String WARNING_MSG_WORD_REST          = "休憩";
	static final String WARNING_MSG_WORD_REST_START    = "休憩開始時間";
	static final String WARNING_MSG_WORD_REST_END      = "休憩終了時間";
	static final String WARNING_MSG_WORD_OTHER         = "折衝・その他";
	static final String WARNING_MSG_WORD_OVERTIME_WORK = "残業時間";
	static final String WARNING_MSG_WORD_OTHER_START   = "折衝・その他開始時間";
	static final String WARNING_MSG_WORD_OTHER_END     = "折衝・その他終了時間";

	/**
	 * 販促ユーザ休暇ロジック
	 */
	public HaUserHolidayLogic haUserHolidayLogic;

	/**
	 * 店舗グループロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;

	/**
	 * 日別勤怠一覧を取得する
	 * ※一覧表示用に日跨ぎに対応するために取得データから表示フォーマットを変更する
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザID
	 * @param year  年
	 * @param month 月
	 */
	public List<HaUserAttendanceByDayDto> selectDailyUserAttendanceDtoExp( Integer companyCd, String haUserId ,Integer year, Integer month ) throws Exception {
		return selectDailyUserAttendanceDtoExpInternal(companyCd  , haUserId , year , month);
	}


	/**
	 * 稼動時間が入力されているかチェックする
	 * @param dto
	 * @return isTimeExist() 参照のこと
	 * @throws IOException
	 */
	public boolean isWorkTimeExist(HaUserAttendanceDto dto) throws IOException {
		if( null == dto ) {
			return false;
		}
		if( null == dto.getCompanyCd() || null == dto.getHaUserId() ) {
			return false;
		}
		return isTimeExist( dto.getWorkStartTime(), dto.getWorkEndTime() );
	}

	/**
	 * 稼動時間が有効かチェックする
	 * @param dto
	 * @return isTimeEnable 参照のこと
	 * @throws IOException
	 */
	public boolean isWorkTimeEnable(HaUserAttendanceDto dto) throws IOException {
		if( null == dto ) {
			return false;
		}

		return isTimeEnable(dto.getWorkStartTime() , dto.getWorkEndTime() );
	}

	/**
	 * 休憩時間が入力されているかチェックする
	 * @param dto
	 * @return isTimeExist() 参照のこと
	 * @throws IOException
	 */
	public boolean isRestTimeExist(HaUserAttendanceDto dto) throws IOException {
		if( null == dto ) {
			return false;
		}
		if( null == dto.getCompanyCd() || null == dto.getHaUserId() ) {
			return false;
		}
		return isTimeExist( dto.getRestStartTime(), dto.getRestEndTime() );
	}

	/**
	 * 休憩時間が有効かチェックする
	 * @param dto
	 * @return isTimeEnable() 参照のこと
	 * @throws IOException
	 */
	public boolean isRestTimeEnable(HaUserAttendanceDto dto) throws IOException {
		if( null == dto ) {
			return false;
		}
		return isTimeEnable(dto.getRestStartTime() , dto.getRestEndTime() );
	}

	/**
	 * 折衝・その他時間が入力されているかチェックする
	 * @param dto
	 * @return isTimeExist() 参照のこと
	 * @throws IOException
	 */
	public boolean isOtherTimeExist(HaUserAttendanceDto dto) throws IOException {
		if( null == dto ) {
			return false;
		}
		if( null == dto.getCompanyCd() || null == dto.getHaUserId() ) {
			return false;
		}
		return isTimeExist( dto.getOtherStartTime(), dto.getOtherEndTime() );
	}

	/**
	 * 折衝・その他時間が有効かチェックする
	 * @param dto
	 * @return isTimeEnable 参照のこと
	 * @throws IOException
	 */
	public boolean isOtherTimeEnable(HaUserAttendanceDto dto) throws IOException {
		if( null == dto ) {
			return false;
		}
		return isTimeEnable(dto.getOtherStartTime() , dto.getOtherEndTime() );
	}

	/**
	 * 残業時間が入力されているかチェックする
	 * 出退勤が行われていること
	 * @param dto
	 * @return isTimeExist() 参照のこと
	 * @throws IOException
	 */
	public boolean isOverworkTimeExist(HaUserAttendanceDto dto ) throws IOException {
		if( null == dto ) {
			return false;
		}
		if( null == dto.getCompanyCd() || null == dto.getHaUserId() ) {
			return false;
		}
		return isTimeExist( dto.getWorkStartTime(), dto.getWorkEndTime() );
	}

	/**
	 * 残業時間が有効されているかチェックする
	 * 1.出退勤が行われていること
	 * 2.残業時間の算出が行われていること(※)
	 * ※null で ないこと
	 * @param dto
	 * @return isTimeEnable 参照のこと
	 * @throws IOException
	 */
	public boolean isOverworkTimeEnable( HaUserAttendanceDto dto ) throws IOException {
		if( null == dto ) {
			return false;
		}
		if( !isTimeEnable(dto.getWorkStartTime(), dto.getWorkEndTime() ) ) {
			return false;
		}
		// 残業が算出されているか
		return ( null != dto.getOvertimeWork());
	}

	/**
	 * 開始、終了時間が入力されているかチェックする
	 * @param startTime
	 * @param endTime
	 * @return
	 *   true  : 開始、終了時間の両方またはいづれかが入力されている
	 *   false : 開始、終了時間ともに未入力
	 */
	private boolean isTimeExist( Timestamp startTime , Timestamp endTime ) {
		if( ( null != startTime ) || ( null != endTime ) ) {
			return true;
		}
		return false;
	}

	/**
	 * 開始、終了時間が有効化かチェックする
	 * @param startTime
	 * @param endTime
	 * @return
	 *   true  : 開始、終了時間の両方が入力されている
	 *   false : 開始、終了時間の両方またはいづれかが入力されている<br>
	 *   (isTimeExist()にて両方が空の情報はチェック済み)
	 */
	private boolean isTimeEnable( Timestamp startTime , Timestamp endTime ) {
		if( ( null != startTime ) && ( null != endTime ) ) {
			return true;
		}
		// それ以外は"-"表示
		return false;
	}

	/**
	 *
	 * @param companyCd
	 * @param haUserId
	 * @param year
	 * @param month
	 * @return
	 * @throws Exception
	 */
	private List<HaUserAttendanceByDayDto> selectDailyUserAttendanceDtoExpInternal( Integer companyCd, String haUserId ,Integer year, Integer month ) throws Exception {

		List<HaUserAttendanceByDayDto> retList = null;
		retList = this.selectDailyHaUserAttendanceDto(companyCd  , haUserId , year , month );

		// 表示用にDTOに値を設定する
		for(HaUserAttendanceByDayDto dto : retList) {
			if( null == dto.getCompanyCd() || null == dto.getHaUserId() ) {
				continue;
			}
			setDailyUserAttendanceDispSet( dto );
		}
		return retList;
	}

	/**
	 * 勤怠データを表示用に変換してDTOに詰める<br>
	 * ・出勤(時)：出勤(分)<br>
	 * ・退勤(時)：退勤(分)<br>
	 * ・休憩開始(時)：休憩開始(分)<br>
	 * ・休憩終了(時)：休憩終了(分)<br>
	 * ・残業時間(時)：残業時間(分)<br>
	 * ・折衝・その他開始(時)：折衝・その他開始(分)<br>
	 * ・折衝・その他終了(時)：折衝・その他終了(分)<br>
	 *  @param dto
	 */
	private void setDailyUserAttendanceDispSet( HaUserAttendanceByDayDto  dto ) {
		if( null == dto ) {
			return;
		}

		dto.setWorkStartTimeStampingHours(this.getTimestampToHour(dto.getOpenDate(),dto.getWorkStartTimeStamping()));
		dto.setWorkStartTimeStampingMinutes(this.getTimestampToMinitus(dto.getWorkStartTimeStamping()));

		dto.setWorkEndTimeStampingHours(this.getTimestampToHour(dto.getOpenDate(),dto.getWorkEndTimeStamping()));
		dto.setWorkEndTimeStampingMinutes(this.getTimestampToMinitus(dto.getWorkEndTimeStamping()));

		dto.setRestTime1StartHours(this.getTimestampToHour(dto.getOpenDate(),dto.getRestTime1StartTime()));
		dto.setRestTime1StartMinutes(this.getTimestampToMinitus(dto.getRestTime1StartTime()));

		dto.setRestTime1EndHours(this.getTimestampToHour(dto.getOpenDate(),dto.getRestTime1EndTime()));
		dto.setRestTime1EndMinutes(this.getTimestampToMinitus(dto.getRestTime1EndTime()));

		dto.setRestTime2StartHours(this.getTimestampToHour(dto.getOpenDate(),dto.getRestTime2StartTime()));
		dto.setRestTime2StartMinutes(this.getTimestampToMinitus(dto.getRestTime2StartTime()));

		dto.setRestTime2EndHours(this.getTimestampToHour(dto.getOpenDate(),dto.getRestTime2EndTime()));
		dto.setRestTime2EndMinutes(this.getTimestampToMinitus(dto.getRestTime2EndTime()));


		dto.setRestTime3StartHours(this.getTimestampToHour(dto.getOpenDate(),dto.getRestTime3StartTime()));
		dto.setRestTime3StartMinutes(this.getTimestampToMinitus(dto.getRestTime3StartTime()));

		dto.setRestTime3EndHours(this.getTimestampToHour(dto.getOpenDate(),dto.getRestTime3EndTime()));
		dto.setRestTime3EndMinutes(this.getTimestampToMinitus(dto.getRestTime3EndTime()));

		dto.setOvertimeWorkHours(HaUserAttendanceLogic.getMinutesToHour(dto.getOvertimeWork()));
		dto.setOvertimeWorkMinutes(HaUserAttendanceLogic.getMinutes(dto.getOvertimeWork()));

		dto.setOtherTimeStartHours(this.getTimestampToHour(dto.getOpenDate(),dto.getOtherTimeStartTime()));
		dto.setOtherTimeStartMinutes(this.getTimestampToMinitus(dto.getOtherTimeStartTime()));

		dto.setOtherTimeEndHours(this.getTimestampToHour(dto.getOpenDate(),dto.getOtherTimeEndTime()));
		dto.setOtherTimeEndMinutes(this.getTimestampToMinitus(dto.getOtherTimeEndTime()));

		/*TODO
		 *
		 */
	}

	/**
	 * タイムスタンプから時間を取得する
	 * aWorkDayから日を跨いでいる場合は24時間分オフセットをかける
	 * @param aWorkDay
	 * @param aTime
	 * @return
	 */
	private Integer getTimestampToHour( Timestamp aWorkDay , Timestamp aTime ) {
		if( null == aWorkDay || null == aTime ) {
			return null;
		}
		final int HOUR_OFFSET = 24;
		int diffDay = HaUserAttendanceLogic.getDiffrenceDay(  aTime , aWorkDay );
		return Integer.parseInt( GrDate.timestampToStr(aTime, "HH") ) + HOUR_OFFSET * diffDay;
	}

	/**
	 * タイムスタンプから時間を取得する
	 * @param aWorkDay
	 * @param aTime
	 * @return
	 */
	private Integer getTimestampToMinitus( Timestamp aTime ) {
		if( null == aTime ) {
			return null;
		}
		return Integer.parseInt( GrDate.timestampToStr(aTime, "mm") );
	}

	/**
	 * データを保存する
	 * @param objList
	 */
	public void doSave( List<HaUserAttendanceByDayDto> objList , Integer companyCd , String haUserId ,  HansokuUserDto regUserDto ) {

		HaUserAttendanceDto huaDto = null;

		// エラーチェック
		for( HaUserAttendanceByDayDto checkDto : objList ) {
			validate( checkDto );
		}

		// 保存対象のデータをリストから選別(無駄データをなくす)
		List<HaUserAttendanceByDayDto> saveDataList = new ArrayList<HaUserAttendanceByDayDto>();
		for( HaUserAttendanceByDayDto targetDto : objList ) {
			if( isSaveTargetData( targetDto ) ) {
				saveDataList.add( targetDto );
			}
		}

		// データを更新 or 追加する
		for( HaUserAttendanceByDayDto saveDto : saveDataList ) {
			huaDto = haUserAttendanceDao.selectById(companyCd, haUserId, saveDto.getOpenDate());
			if(huaDto != null) {
				huaDto.setUpdUser(regUserDto.getHaUserId() );
				huaDto.setUpdDate(GrDate.getSysTimestamp());
				// 入力値から各設定値Timestamp 打刻時間を設定する
				setInputTimeHaUserAttendanceDto( saveDto , huaDto );
				if (huaDto.getWorkStartTime() == null && huaDto.getWorkEndTime() == null) {
					this.haUserAttendanceByDayDao.delete(saveDto);
					this.haUserAttendanceDao.delete(huaDto);
				} else {
					this.haUserAttendanceDao.update(huaDto);
				}
			} else {
				huaDto = new HaUserAttendanceDto();
				huaDto.setCompanyCd(companyCd);
				huaDto.setHaUserId(haUserId);
				huaDto.setWorkDay(saveDto.getOpenDate());
				huaDto.setRegUser(regUserDto.getHaUserId());
				huaDto.setRegDate(regUserDto.getRegDate());
				huaDto.setUpdUser(regUserDto.getHaUserId() );
				huaDto.setUpdDate(GrDate.getSysTimestamp());
				// 入力値から各設定値Timestamp 打刻時間を設定する
				setInputTimeHaUserAttendanceDto( saveDto , huaDto );
				this.haUserAttendanceDao.insert(huaDto);
			}
		}
	}

	/**
	 * 渡された日付が編集可能かチェックする
	 * @param day
	 * @return
	 */
	public boolean isEditable( HaUserAttendanceByDayDto dto ) {
		// 過去日は有効とする
		if( GrDate.checkTime(  GrDate.rdownTimestamp( GrDate.getSysTimestamp() , "HOUR" ) , GrDate.addDate( dto.getOpenDate() , -1 ) ) ) {
			return true;
		}
		return false;
	}

//	/**
//	 * 更新用の勤怠管理DTOを生成する
//	 * @param baseDto
//	 * @return
//	 */
//	private HaUserAttendanceDto createUpdateHaUserAttendanceDto( HaUserAttendanceByDayDto baseDto ,  HansokuUserDto regUserDto ) {
//
//		HaUserAttendanceDto dto = haUserAttendanceDao.selectById(baseDto.getCompanyCd(), baseDto.getHaUserId(), GrDate.strToTimestamp(baseDto.getTargetYearMonth() + baseDto.getTargetDay(), "yyyyMMdd"));
//		if (dto == null) {
//			dto = new HaUserAttendanceDto();
//			dto.setCompanyCd( baseDto.getCompanyCd() );
//			dto.setHaUserId( baseDto.getHaUserId() );
//			dto.setWorkDay( GrDate.strToTimestamp(baseDto.getTargetYearMonth() + baseDto.getTargetDay(), "yyyyMMdd"));
//			dto.setRegUser(regUserDto.getRegUser());
//			dto.setRegDate(regUserDto.getRegDate());
//		}
//		dto.setUpdUser(regUserDto.getHaUserId() );
//		dto.setUpdDate(GrDate.getSysTimestamp());
//
//		// 入力値から各設定値Timestamp 打刻時間を設定する
//		setInputTimeHaUserAttendanceDto( baseDto , dto );
//
////		// 入力されたタイムスタンプから各種作業時間を再算出する
////		setCalcTimeToHaUserAttendanceDto( dto );
//
//		return dto;
//	}

//	/**
//	 * 新規登録用の勤怠管理DTOを生成する
//	 * @param baseDto
//	 * @return
//	 */
//	private HaUserAttendanceDto createInsertHaUserAttendanceDto( HaUserAttendanceByDayDto baseDto , Integer companyCd , String haUserId , HansokuUserDto regUserDto) {
//		HaUserAttendanceDto dto = new HaUserAttendanceDto();
//		// 引数から渡されたデータを対象とする
//		dto.setCompanyCd(companyCd);
//		dto.setHaUserId(haUserId);
//		dto.setWorkDay(baseDto.getOpenDate());
//		dto.setRegUser( regUserDto.getHaUserId() );
//		dto.setRegDate( GrDate.getSysTimestamp() );
//		dto.setUpdUser( regUserDto.getHaUserId() );
//		dto.setUpdDate( GrDate.getSysTimestamp() );
//
//		// 入力値から各設定値Timestamp 打刻時間を設定する
//		setInputTimeHaUserAttendanceDto(baseDto , dto);
//
////		// 入力されたタイムスタンプから各種作業時間を再算出する
////		setCalcTimeToHaUserAttendanceDto( dto );
//
//		return dto;
//	}

	/**
	 * 画面からの入力項目から登録項目を生成する
	 * @param srcDto
	 * @param targetDto
	 */
	private void setInputTimeHaUserAttendanceDto( HaUserAttendanceByDayDto srcDto , HaUserAttendanceDto targetDto  ) {

		// 出勤時刻を設定する
		if( isTimeInput(srcDto.getWorkStartTimeStampingHours() , srcDto.getWorkStartTimeStampingMinutes() ) ) {
			targetDto.setWorkStartTime(  HaUserAttendanceLogic.conbineAttendanceTimeToDate( srcDto.getOpenDate(), srcDto.getWorkStartTimeStampingHours() , srcDto.getWorkStartTimeStampingMinutes() ));
		} else {
			targetDto.setWorkStartTime(null);
		}

		// 退勤時刻を設定する
		if( isTimeInput(srcDto.getWorkEndTimeStampingHours() , srcDto.getWorkEndTimeStampingMinutes() ) ) {
			targetDto.setWorkEndTime(  HaUserAttendanceLogic.conbineAttendanceTimeToDate( srcDto.getOpenDate(), srcDto.getWorkEndTimeStampingHours() , srcDto.getWorkEndTimeStampingMinutes() ));
		} else {
			targetDto.setWorkEndTime(null);
		}

		// 稼働時間(分)
		if (targetDto.getWorkStartTime() != null && targetDto.getWorkEndTime() != null) {
			targetDto.setWorkTime(GrDate.differenceMinutes(targetDto.getWorkEndTime(), targetDto.getWorkStartTime()));
		} else {
			targetDto.setWorkTime(null);
		}

		// 休憩開始時刻を設定する
		if( isTimeInput(srcDto.getRestTime1StartHours() , srcDto.getRestTime1StartMinutes() ) ) {
			targetDto.setRestStartTime( HaUserAttendanceLogic.conbineAttendanceTimeToDate( srcDto.getOpenDate(), srcDto.getRestTime1StartHours() , srcDto.getRestTime1StartMinutes() ));
		} else {
			targetDto.setRestStartTime(null);
		}

		// 休憩終了時刻を設定する
		if( isTimeInput(srcDto.getRestTime1EndHours() , srcDto.getRestTime1EndMinutes() ) ) {
			targetDto.setRestEndTime(  HaUserAttendanceLogic.conbineAttendanceTimeToDate( srcDto.getOpenDate(), srcDto.getRestTime1EndHours() , srcDto.getRestTime1EndMinutes() ));
		} else {
			targetDto.setRestEndTime(null);
		}

		// 休憩時間(分)
		if (targetDto.getRestStartTime() != null && targetDto.getRestEndTime() != null) {
			targetDto.setRestTime(GrDate.differenceMinutes(targetDto.getRestEndTime(), targetDto.getRestStartTime()));
		} else {
			targetDto.setRestTime(null);
		}

		// 休憩開始時刻2を設定する
		if( isTimeInput(srcDto.getRestTime2StartHours() , srcDto.getRestTime2StartMinutes() ) ) {
			targetDto.setRestStartTime2( HaUserAttendanceLogic.conbineAttendanceTimeToDate( srcDto.getOpenDate(), srcDto.getRestTime2StartHours() , srcDto.getRestTime2StartMinutes() ));
		} else {
			targetDto.setRestStartTime2(null);
		}

		// 休憩終了時刻2を設定する
		if( isTimeInput(srcDto.getRestTime2EndHours() , srcDto.getRestTime2EndMinutes() ) ) {
			targetDto.setRestEndTime2(  HaUserAttendanceLogic.conbineAttendanceTimeToDate( srcDto.getOpenDate(), srcDto.getRestTime2EndHours() , srcDto.getRestTime2EndMinutes() ));
		} else {
			targetDto.setRestEndTime2(null);
		}

		// 休憩時間2(分)
		if (targetDto.getRestStartTime2() != null && targetDto.getRestEndTime2() != null) {
			targetDto.setRestTime2(GrDate.differenceMinutes(targetDto.getRestEndTime2(), targetDto.getRestStartTime2()));
		} else {
			targetDto.setRestTime2(null);
		}

		// 休憩開始時刻3を設定する
		if( isTimeInput(srcDto.getRestTime3StartHours() , srcDto.getRestTime3StartMinutes() ) ) {
			targetDto.setRestStartTime3( HaUserAttendanceLogic.conbineAttendanceTimeToDate( srcDto.getOpenDate(), srcDto.getRestTime3StartHours() , srcDto.getRestTime3StartMinutes() ));
		} else {
			targetDto.setRestStartTime3(null);
		}

		// 休憩終了時刻3を設定する
		if( isTimeInput(srcDto.getRestTime3EndHours() , srcDto.getRestTime3EndMinutes() ) ) {
			targetDto.setRestEndTime3(  HaUserAttendanceLogic.conbineAttendanceTimeToDate( srcDto.getOpenDate(), srcDto.getRestTime3EndHours() , srcDto.getRestTime3EndMinutes() ));
		} else {
			targetDto.setRestEndTime3(null);
		}

		// 休憩時間(分)
		if (targetDto.getRestStartTime3() != null && targetDto.getRestEndTime3() != null) {
			targetDto.setRestTime3(GrDate.differenceMinutes(targetDto.getRestEndTime3(), targetDto.getRestStartTime3()));
		} else {
			targetDto.setRestTime3(null);
		}

		// 折衝・その他開始時刻を設定する
		if( isTimeInput(srcDto.getOtherTimeStartHours() , srcDto.getOtherTimeStartMinutes() ) ) {
			targetDto.setOtherStartTime(  HaUserAttendanceLogic.conbineAttendanceTimeToDate( srcDto.getOpenDate(), srcDto.getOtherTimeStartHours() , srcDto.getOtherTimeStartMinutes() ));
		} else {
			targetDto.setOtherStartTime(null);
		}

		// 折衝・その他終了時刻を設定する
		if( isTimeInput(srcDto.getOtherTimeEndHours() , srcDto.getOtherTimeEndMinutes() ) ) {
			targetDto.setOtherEndTime(  HaUserAttendanceLogic.conbineAttendanceTimeToDate( srcDto.getOpenDate(), srcDto.getOtherTimeEndHours() , srcDto.getOtherTimeEndMinutes() ));
		} else {
			targetDto.setOtherEndTime(null);
		}

		// 折衝・その他時間(分)
		if (targetDto.getOtherStartTime() != null && targetDto.getOtherEndTime() != null) {
			targetDto.setOtherTime(GrDate.differenceMinutes(targetDto.getOtherEndTime(), targetDto.getOtherStartTime()));
		} else {
			targetDto.setOtherTime(null);
		}

		// 残業時間が編集されたか判断する
		// (isOvertimeWorkEdit()にてsrcDtoの値を参照しているためは変えないこと)
		targetDto.setOvertimeWorkEditFlg( isOvertimeWorkEdit( srcDto ) );
		//
		targetDto.setOvertimeWork(getOvertimeWorkInputValue(srcDto));
	}

//	/**
//	 * タイムスタンプから再算出する
//	 * @param srcDto
//	 * @param targetDto
//	 */
//	private void setCalcTimeToHaUserAttendanceDto( HaUserAttendanceByDayDto targetDto  ) {
//		// 稼動算出
//		targetDto.setWorkTime(HaUserAttendanceLogic.calcWorkTime(targetDto) );
//		// 休憩時間1算出
//		targetDto.setRestTime1(HaUserAttendanceLogic.calcRestTime1(targetDto) );
//		// 休憩時間2算出
//		targetDto.setRestTime2(HaUserAttendanceLogic.calcRestTime2(targetDto) );
//		// 休憩時間3算出
//		targetDto.setRestTime3(HaUserAttendanceLogic.calcRestTime3(targetDto) );
//		// 折衝・その他時間算出
//		targetDto.setOtherTime(HaUserAttendanceLogic.calcOtherTime(targetDto) );
//
//		// 残業時間が手動で更新されていた場合
//		if( targetDto.isOvertimeWorkEditFlg() ) {
//			// 入力項目を残業時間とする
//			targetDto.setOvertimeWork(getOvertimeWorkInputValue(targetDto) );
//		} else {
//			// 残業算出(残業時間が編集されていない場合)
//			// スタッフの所属が単独店じゃない場合は残業算出は行わない
//			Integer officeCd = getOfficeCd( targetDto.getCompanyCd()  , targetDto.getHaUserId() );
//			if( null == officeCd ) {
//				return;
//			}
//			ArrayList<Timestamp> timeList = haUserHolidayLogic.getImpossibleReserveTimeTable(targetDto.getCompanyCd(),
//					officeCd, targetDto.getHaUserId(), targetDto.getOpenDate());
//			// 該当のシフトテーブル無し
//			if( null == timeList ) {
//				return;
//			}
//			if( 0 == timeList.size() || 2 > timeList.size() ) {
//				return;
//			}
//			Integer restTime1 = HaUserAttendanceLogic.getDifferenceTime( timeList.get(7) , timeList.get(6) );
//			Integer restTime2 = HaUserAttendanceLogic.getDifferenceTime( timeList.get(11) , timeList.get(10) );
//			Integer restTime3 = HaUserAttendanceLogic.getDifferenceTime( timeList.get(13) , timeList.get(12) );
//
//			restTime1 =  restTime1 == null ? 0 : restTime1;
//			restTime2 =  restTime2 == null ? 0 : restTime2;
//			restTime3 =  restTime3 == null ? 0 : restTime3;
//			Integer totalRestTime = restTime1 + restTime2 + restTime3 ;
//			// 残業時間算出
//			targetDto.setOvertimeWork( HaUserAttendanceLogic.calcOverWorkTime(targetDto, timeList.get(0), timeList.get(1), totalRestTime) );
//		}
//	}

	/**
	 * 残業時間が編集されたか判断する
	 * @param baseDto
	 * @return<br>
	 *    true  : 編集された
	 *    false : 編集されていない
	 */
	private boolean isOvertimeWorkEdit( HaUserAttendanceByDayDto baseDto ) {
		if( null == baseDto ) {
			return false;
		}

		// ひとつも打刻されていない場合は残業編集を無効にする
		if( !isHaUserAttendanceTimeSetting(baseDto) ) {
			return false;
		}

		// 既に編集済みの場合
		if( baseDto.isOvertimeWorkEditFlg() ) {
			return true;
		}

		// DBから取得した時間と画面で編集された時間を比較して編集されたか判断する
		Integer dbValue    = baseDto.getOvertimeWork();
		Integer pageValue  = this.getOvertimeWorkInputValue(baseDto);

		if( ( null == dbValue ) &&  ( null == pageValue ) ) {
		    return false;
		}
		// 入力値の算出値(分)が0分の場合(変更なしとする)
		if( ( null == dbValue ) && ( 0 == pageValue ) ) {
			return false;
		}
		// その他、変更があったかチェックする
		if( !pageValue.equals(dbValue) ) {
			return true;
		}
		return false;
	}

	/**
	 * 勤怠データの時間が設定されているか
	 * @param dto
	 * @return
	 *   true  : ひとつでも打刻が行われている
	 *   false : ひとつも打刻されていない
	 */
	private boolean isHaUserAttendanceTimeSetting( HaUserAttendanceByDayDto dto ) {
		if( null == dto ) {
			return false;
		}
		// 出勤
		if( null !=  dto.getWorkStartTimeStamping() ) {
			return true;
		}
		// 退勤
		if( null != dto.getWorkEndTimeStamping() ) {
			return true;
		}
		// 休憩開始1
		if( null != dto.getRestTime1StartTime() ) {
			return true;
		}
		// 休憩終了1
		if( null != dto.getRestTime1EndTime() ) {
			return true;
		}
		// 休憩開始2
		if( null != dto.getRestTime2StartTime() ) {
			return true;
		}
		// 休憩終了2
		if( null != dto.getRestTime2EndTime() ) {
			return true;
		}
		// 休憩開始3
		if( null != dto.getRestTime3StartTime() ) {
			return true;
		}
		// 休憩終了3
		if( null != dto.getRestTime3EndTime() ) {
			return true;
		}
		// 折衝・その他 開始時間
		if( null != dto.getOtherTimeStartTime() ) {
			return true;
		}
		// 折衝・その他 終了時間
		if( null != dto.getOtherTimeEndTime() ) {
			return true;
		}
		return false;
	}

	/**
	 * 入力された残業時間を取得する(分)で取得する
	 * @param baseDto
	 * @return
	 *   null : 未入力<br>
	 *   稼動時間 : 正常値
	 */
	private Integer getOvertimeWorkInputValue( HaUserAttendanceByDayDto baseDto )  {
		if( null == baseDto ) {
			return null;
		}
		final int HOUR_TO_MINITUS = 60;
		Integer tmpHour    = baseDto.getOvertimeWorkHours();
		Integer tmpMinitus = baseDto.getOvertimeWorkMinutes();

		if( null == tmpHour ) {
			tmpHour = 0;
		}
		if( null == tmpMinitus ) {
			tmpMinitus = 0;
		}
		int overtimeWorkMin = tmpHour * HOUR_TO_MINITUS + tmpMinitus;
		return overtimeWorkMin;
	}

//	/**
//	 * 残業算出を行うための店舗コードを取得する
//	 * 対象スタッフが複数店舗に所属している場合、残業算出を行わない
//	 * @return
//	 *    単独店舗：店舗コード
//	 *    例外・全店：null
//	 */
//	private Integer getOfficeCd( Integer companyCd , String haUserId ) {
//		// 販促ユーザを取得する
//		HansokuUserDto hansokuUserDto = this.hansokuUserDao.selectById(companyCd, haUserId);
//		if( null == hansokuUserDto ) {
//			return null;
//		}
//		Integer officeCd = tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo( hansokuUserDto.getTenpoGroupNo() );
//		if( ( null == officeCd ) || ( 0 == officeCd ) ) {
//			return null;
//		}
//		return officeCd;
//	}

//	/**
//	 * 更新するデータかチェックする
//	 * 更新対象とするデータは以下のデータ(PK)が入力すでに入力済みである<br>
//	 * ・会社コード
//	 * ・販促ユーザID
//	 * ・稼働日
//	 * @param dto
//	 * @return
//	 */
//	private boolean isUpdateData(HaUserAttendanceByDayDto dto ) {
//		if( null == dto ) {
//			return false;
//		}
//		HaUserAttendanceDto huaDto = haUserAttendanceDao.selectById(dto.getCompanyCd(), dto.getHaUserId(), GrDate.strToTimestamp(dto.getTargetYearMonth() + dto.getTargetDay(), "yyyyMMdd"));
//		// プライマリキーがDTOに入っているデータである。
//		if( null != dto.getCompanyCd() && null != dto.getHaUserId() && null != dto.getTargetDay() ) {
//			return true;
//		}
//		return false;
//	}

	/**
	 * 保存対象データかチェックする<br>
	 * 事前にエラーチェックを行っているため、以下のいづれかが入力されている場合は対象とする<br>
	 * ・既に登録済のデータ(PK入力済)<br>
	 * @param dto
	 * @return
	 *   true : 保存対象
	 *   false: 保存対象ではない
	 */
	private boolean isSaveTargetData( HaUserAttendanceByDayDto dto ) {
		// 空データはチェックしない
		if( null == dto ) {
			return false;
		}

		// 登録済のデータである場合は保存対象とする
		if( ( null != dto.getCompanyCd() ) && ( null != dto.getTargetDay() ) && ( null != dto.getHaUserId() ) ) {
			return true;
		}

		// 出勤時刻
		if( ( null != dto.getWorkStartTimeStampingHours() ) && ( null != dto.getWorkStartTimeStampingMinutes() ) ) {
			return true;
		}

		// 退勤時刻
		if( ( null != dto.getWorkEndTimeStampingHours() ) && ( null != dto.getWorkEndTimeStampingMinutes() ) ) {
			return true;
		}

		// 休憩開始時刻
		if( ( null != dto.getRestTime1StartHours() ) && ( null != dto.getRestTime1StartMinutes() ) ) {
			return true;
		}

		// 休憩終了時刻
		if( ( null != dto.getRestTime1EndHours() ) && ( null != dto.getRestTime1EndMinutes() ) ) {
			return true;
		}

		// 休憩開始時刻2
		if( ( null != dto.getRestTime2StartHours() ) && ( null != dto.getRestTime2StartMinutes() ) ) {
			return true;
		}

		// 休憩終了時刻2
		if( ( null != dto.getRestTime2EndHours() ) && ( null != dto.getRestTime2EndMinutes() ) ) {
			return true;
		}

		// 休憩開始時刻3
		if( ( null != dto.getRestTime3StartHours() ) && ( null != dto.getRestTime3StartMinutes() ) ) {
			return true;
		}

		// 休憩終了時刻3
		if( ( null != dto.getRestTime3EndHours() ) && ( null != dto.getRestTime3EndMinutes() ) ) {
			return true;
		}

		// 残業時間
		if( ( null != dto.getOvertimeWorkHours() ) && ( null != dto.getOvertimeWorkHours() ) ) {
			return true;
		}

		// 折衝・その他開始時刻
		if( ( null != dto.getOtherTimeStartHours() ) && ( null != dto.getOtherTimeStartMinutes() ) ) {
			return true;
		}

		// 折衝・その他終了時刻
		if( ( null != dto.getOtherTimeEndHours()) && ( null != dto.getOtherTimeEndMinutes() ) ) {
			return true;
		}
		return false;
	}

	/**
	 * エラーチェック
	 * @param dto
	 */
	public void validate( HaUserAttendanceByDayDto dto ) {
		if( null == dto ) {
			return;
		}
		// 時間入力不正チェック
		validateTimeWrong(dto);

		// 時間のレンジチェック
		validateTimeInScope(dto);

		// 時間の逆転チェック
		validateTimeReverse(dto);

//		// 残業時間編集時チェック(出退勤が行われていない状態、エラーとする)
//		validateOvertimeWork(dto);
	}

	/**
	 * 入力項目が不正であるかチェックする
	 * 時・分いづれかが入力されていない場合はSRuntimeExceptionを投げる
	 * @param dto
	 */
	private void validateTimeWrong(  HaUserAttendanceByDayDto dto ) {
		if( null == dto ) {
			return;
		}
		List<Object> msglist = new ArrayList<Object>();
		msglist.add( GrDate.timestampToStr(dto.getOpenDate(), "MM/dd") );

		// 出勤時間の入力をチェックする
		if( isTimeWrong( dto.getWorkStartTimeStampingHours()  , dto.getWorkStartTimeStampingMinutes()  ) ) {
			msglist.add( WARNING_MSG_WORD_WORK_START );
			throw new SRuntimeException("Eapp1601", msglist.toArray());
		}

		// 退勤時間の入力チェックをする
		if( isTimeWrong( dto.getWorkEndTimeStampingHours()  , dto.getWorkEndTimeStampingMinutes()  ) ) {
			msglist.add( WARNING_MSG_WORD_WORK_END );
			throw new SRuntimeException("Eapp1601", msglist.toArray());
		}

		// 休憩開始時間の入力をチェックする
		if( isTimeWrong( dto.getRestTime1StartHours()  , dto.getRestTime1StartMinutes()  ) ) {
			msglist.add( WARNING_MSG_WORD_REST_START );
			throw new SRuntimeException("Eapp1601", msglist.toArray());
		}

		if( isTimeWrong( dto.getRestTime2StartHours()  , dto.getRestTime2StartMinutes()  ) ) {
			msglist.add( WARNING_MSG_WORD_REST_START );
			throw new SRuntimeException("Eapp1601", msglist.toArray());
		}

		if( isTimeWrong( dto.getRestTime3StartHours()  , dto.getRestTime3StartMinutes()  ) ) {
			msglist.add( WARNING_MSG_WORD_REST_START );
			throw new SRuntimeException("Eapp1601", msglist.toArray());
		}

		// 休憩終了時間の入力チェックをする
		if( isTimeWrong( dto.getRestTime1EndHours()  , dto.getRestTime1EndMinutes()  ) ) {
			msglist.add( WARNING_MSG_WORD_REST_END );
			throw new SRuntimeException("Eapp1601", msglist.toArray());
		}

		if( isTimeWrong( dto.getRestTime2EndHours()  , dto.getRestTime2EndMinutes()  ) ) {
			msglist.add( WARNING_MSG_WORD_REST_END );
			throw new SRuntimeException("Eapp1601", msglist.toArray());
		}

		if( isTimeWrong( dto.getRestTime3EndHours()  , dto.getRestTime3EndMinutes()  ) ) {
			msglist.add( WARNING_MSG_WORD_REST_END );
			throw new SRuntimeException("Eapp1601", msglist.toArray());
		}

		// 残業時間の入力をチェックする
		if( isTimeWrong(dto.getOvertimeWorkHours(), dto.getOvertimeWorkMinutes() ) ) {
			msglist.add( WARNING_MSG_WORD_OVERTIME_WORK );
			throw new SRuntimeException("Eapp1601", msglist.toArray());
		}

		// 折衝・その他開始時間の入力をチェックする
		if( isTimeWrong( dto.getOtherTimeStartHours()  , dto.getOtherTimeStartMinutes()  ) ) {
			msglist.add( WARNING_MSG_WORD_OTHER_START );
			throw new SRuntimeException("Eapp1601", msglist.toArray());
		}

		// 折衝・その他終了時間の入力チェックをする
		if( isTimeWrong( dto.getOtherTimeEndHours()  , dto.getOtherTimeEndMinutes()  ) ) {
			msglist.add( WARNING_MSG_WORD_OTHER_END );
			throw new SRuntimeException("Eapp1601", msglist.toArray());
		}
	}

	/**
	 * 入力値が0:00～29:59の間であるかチェックする
	 * @param dto
	 */
	private void validateTimeInScope(  HaUserAttendanceByDayDto dto ) {
		if( null == dto ) {
			return;
		}
		List<Object> msglist = new ArrayList<Object>();
		msglist.add( GrDate.timestampToStr(dto.getOpenDate(), "MM/dd") );

		// 出勤時間の入力をチェックする
		if( !isTimeInScope( dto.getWorkStartTimeStampingHours()  , dto.getWorkStartTimeStampingMinutes() ) ) {
			msglist.add( WARNING_MSG_WORD_WORK_START );
			throw new SRuntimeException("Eapp1604", msglist.toArray());
		}

		// 退勤時間の入力チェックをする
		if( !isTimeInScope( dto.getWorkEndTimeStampingHours()  , dto.getWorkEndTimeStampingMinutes() ) ) {
			msglist.add( WARNING_MSG_WORD_WORK_END );
			throw new SRuntimeException("Eapp1604", msglist.toArray());
		}

		// 休憩開始時間の入力をチェックする
		if( !isTimeInScope( dto.getRestTime1StartHours()  , dto.getRestTime1StartMinutes() ) ) {
			msglist.add( WARNING_MSG_WORD_REST_START );
			throw new SRuntimeException("Eapp1604", msglist.toArray());
		}

		// 休憩終了時間の入力チェックをする
		if( !isTimeInScope( dto.getRestTime1EndHours()  , dto.getRestTime1EndMinutes() ) ) {
			msglist.add( WARNING_MSG_WORD_REST_END );
			throw new SRuntimeException("Eapp1604", msglist.toArray());
		}

		// 休憩開始時間の入力をチェックする
		if (!isTimeInScope(dto.getRestTime2StartHours(), dto.getRestTime2StartMinutes())) {
			msglist.add(WARNING_MSG_WORD_REST_START);
			throw new SRuntimeException("Eapp1604", msglist.toArray());
		}

		// 休憩終了時間の入力チェックをする
		if (!isTimeInScope(dto.getRestTime2EndHours(), dto.getRestTime2EndMinutes())) {
			msglist.add(WARNING_MSG_WORD_REST_END);
			throw new SRuntimeException("Eapp1604", msglist.toArray());
		}

		// 休憩開始時間の入力をチェックする
		if (!isTimeInScope(dto.getRestTime3StartHours(), dto.getRestTime3StartMinutes())) {
			msglist.add(WARNING_MSG_WORD_REST_START);
			throw new SRuntimeException("Eapp1604", msglist.toArray());
		}

		// 休憩終了時間の入力チェックをする
		if (!isTimeInScope(dto.getRestTime3EndHours(), dto.getRestTime3EndMinutes())) {
			msglist.add(WARNING_MSG_WORD_REST_END);
			throw new SRuntimeException("Eapp1604", msglist.toArray());
		}

		// 残業時間の入力チェックする
		if (!isTimeInScope(dto.getOvertimeWorkHours(), dto.getOvertimeWorkMinutes())) {
			msglist.add(WARNING_MSG_WORD_OVERTIME_WORK);
			throw new SRuntimeException("Eapp1604", msglist.toArray());
		}

		// 折衝・その他開始時間の入力をチェックする
		if( !isTimeInScope( dto.getOtherTimeStartHours()  , dto.getOtherTimeStartMinutes() ) ) {
			msglist.add( WARNING_MSG_WORD_OTHER_START );
			throw new SRuntimeException("Eapp1604", msglist.toArray());
		}

		// 折衝・その他終了時間の入力チェックをする
		if( !isTimeInScope( dto.getOtherTimeEndHours()  , dto.getOtherTimeEndMinutes() ) ) {
			msglist.add( WARNING_MSG_WORD_OTHER_END );
			throw new SRuntimeException("Eapp1604", msglist.toArray());
		}
	}

	/**
	 * 入力値が逆転していないことをチェックする
	 * 逆転している場合、エラーをSRuntimeExceptionを投げる
	 * @param dto
	 */
	private void validateTimeReverse(  HaUserAttendanceByDayDto dto ) {
		if( null == dto ) {
			return;
		}
		List<Object> msglist = new ArrayList<Object>();
		msglist.add( GrDate.timestampToStr(dto.getOpenDate(), "MM/dd") );

		// 出勤時間・退勤時間の入力をチェックする
		if( isTimeReverse( dto.getWorkStartTimeStampingHours()  ,
				           dto.getWorkStartTimeStampingMinutes() ,
				           dto.getWorkEndTimeStampingHours() ,
				           dto.getWorkEndTimeStampingMinutes() ) ) {
			throw new SRuntimeException("Eapp1602", msglist.toArray());
		}

		// 休憩時間の開始～終了をチェックする
		if( isTimeReverse( dto.getRestTime1StartHours()  ,
		           dto.getRestTime1StartMinutes() ,
		           dto.getRestTime1EndHours() ,
		           dto.getRestTime1EndMinutes() ) ) {
				msglist.add( WARNING_MSG_WORD_REST );
				throw new SRuntimeException("Eapp1603", msglist.toArray());
		}

		if( isTimeReverse( dto.getRestTime2StartHours()  ,
		           dto.getRestTime2StartMinutes() ,
		           dto.getRestTime2EndHours() ,
		           dto.getRestTime2EndMinutes() ) ) {
				msglist.add( WARNING_MSG_WORD_REST );
				throw new SRuntimeException("Eapp1603", msglist.toArray());
		}

		if( isTimeReverse( dto.getRestTime3StartHours()  ,
		           dto.getRestTime3StartMinutes() ,
		           dto.getRestTime3EndHours() ,
		           dto.getRestTime3EndMinutes() ) ) {
				msglist.add( WARNING_MSG_WORD_REST );
				throw new SRuntimeException("Eapp1603", msglist.toArray());
		}

		// 折衝・その他時間の開始～終了をチェックする
		if( isTimeReverse( dto.getOtherTimeStartHours()  ,
		           dto.getOtherTimeStartMinutes() ,
		           dto.getOtherTimeEndHours() ,
		           dto.getOtherTimeEndMinutes() ) ) {
				msglist.add( WARNING_MSG_WORD_OTHER );
				throw new SRuntimeException("Eapp1603", msglist.toArray());
		}
	}

//	/**
//	 * 残業時間が入力可能条件(出勤時間、退勤時間が入力されている）を満たしているかチェックする
//	 * 満たしていない場合、エラーをSRuntimeExceptionを投げる
//	 * @param dto
//	 */
//	private void validateOvertimeWork(  HaUserAttendanceByDayDto dto ) {
//		if( null == dto ) {
//			return;
//		}
//		List<Object> msglist = new ArrayList<Object>();
//		msglist.add( GrDate.timestampToStr(dto.getOpenDate(), "MM/dd") );
//		if( isTimeInput( dto.getOvertimeWorkHours(), dto.getOvertimeWorkMinutes() ) ) {
//			// 出勤・退勤が未入力の場合、エラーとする
//			if( !( isTimeInput( dto.getWorkStartTimeStampingHours()  , dto.getWorkStartTimeStampingMinutes()  ) &&
//				   isTimeInput( dto.getWorkEndTimeStampingHours()    , dto.getWorkEndTimeStampingMinutes() ) ) ) {
//				throw new SRuntimeException("Eapp1605", msglist.toArray());
//			}
//		}
//	}

	/**
	 * 入力値が無効値かチェックする<br>
	 * 片方が入力されていない場合は不正なデータとする
	 * @param hour
	 * @param minitus
	 * @return
	 * 	true  : 不正データ
	 *  false : 正常データ
	 */
	private boolean isTimeWrong( Integer hour , Integer minitus  ) {
		// 分だけ入力されている
		if( ( null == hour) && ( null != minitus ) ) {
			return true;
		}

		// 時間だけ入力されている
		if( ( null != hour) && ( null == minitus ) ) {
			return true;
		}
		return false;
	}

	/**
	 * 開始と終了日が逆転していないかチェックする
	 * @param startTimeHour    開始日(時)
	 * @param startTimeMinitus 開始日(分)
	 * @param endTimeHour      終了日(時)
	 * @param endTimeMinitus   終了日(分)
	 * @return
	 *   true  : 逆転している
	 *   false : 逆転していない
	 */
	private boolean isTimeReverse( Integer startTimeHour , Integer startTimeMinitus  , Integer endTimeHour , Integer endTimeMinitus ) {
		// 開始日と終了日が入力されている
		if( isTimeInput(startTimeHour, startTimeMinitus) && isTimeInput(endTimeHour, endTimeMinitus) ) {
			if( endTimeHour < startTimeHour ) {
				return true;
			} else {
				if( endTimeHour == startTimeHour ) {
					// 分でチェックする
					if( endTimeMinitus >= startTimeMinitus ) {
						return false;
					} else {
						return true;
					}
				}
			}
		} else {
			// 片方でも入力されていない場合チェックしない
			return false;
		}
		return false;
	}

	/**
	 * 時間が指定内に入っているかチェックする
	 * @param hour
	 * @param minitus
	 * @return
	 *    true : 範囲内である
	 *    false: 範囲外である
	 */
	private boolean isTimeInScope( Integer hour , Integer minitus ) {
		final int HOUR_MAX=29;
		final int MINITUS_MAX = 59;
		final int MIN_ZERO = 0;

		if( isTimeInput(hour, minitus) ) {
			if( (HOUR_MAX >= hour && MIN_ZERO <= hour ) && ( MINITUS_MAX >= minitus && MIN_ZERO <= minitus ) ) {
				return true;
			}
		} else {
			// 空の場合はチェック対象から除外するため、trueを返す
			return true;
		}
		return false;
	}

	/**
	 * 時間(時・分)が入力されているかチェックする
	 * @param hour
	 * @param minitus
	 * @return
	 *    true  : 入力されている
	 *    false : 入力されていない
	 */
	private boolean isTimeInput( Integer hour , Integer minitus ) {
		if( ( null == hour ) && ( null == minitus ) ) {
			return false;
		}
		return true;
	}
}

