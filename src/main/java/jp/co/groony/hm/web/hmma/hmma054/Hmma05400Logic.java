/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma054;

import java.math.BigDecimal;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.DailyReportDao;
import jp.co.groony.hm.dao.DailyReportTaskDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.TodoInfoDao;
import jp.co.groony.hm.dto.DailyReportDto;
import jp.co.groony.hm.dto.DailyReportJsonDto;
import jp.co.groony.hm.dto.DailyReportTaskDto;
import jp.co.groony.hm.dto.DailyReportTaskJsonDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;





/**
 * 日報 ロジック
 * @author ootsubo
 *
 */
public class Hmma05400Logic extends Hmma054Logic {

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	/**
	 * 時間入力リストNullLabel
	 */
	private static final String TIME_INPUT_LIST_FIRST_DISP = "--";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 販促ユーザTBL DAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 日報（日単位情報）TBL DAO
	 */
	public DailyReportDao dailyReportDao;

	/**
	 * 日報（報告タスク単位情報）TBL DAO
	 */
	public DailyReportTaskDao dailyReportTaskDao;

	/**
	 * 顧客TBL DAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * ToDo情報TBL DAO
	 */
	public TodoInfoDao todoInfoDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 販促ユーザリスト取得
	 * @param page
	 * @return
	 */
	public List<HansokuUserDto> getHaUserList( final Hmma05400Page page ) {

		return this.hansokuUserDao.selectByHaUserNameGrpCd(
				page.getHansokuUserDto().getCompanyCd(),
				page.haUserGrpCdAjaxParam,
				page.haUserNameAjaxParam,
				page.getHansokuUserDto().getHaUserId() );
	}

	/**
	 * 作業タスク登録
	 * @param page
	 */
	public DailyReportTaskJsonDto txInsertDailyReportTask( final Hmma05400Page page ) {

		DailyReportTaskDto dailyReportTaskDto = new DailyReportTaskDto();
		dailyReportTaskDto.setCompanyCd( page.getHansokuUserDto().getCompanyCd() );
		dailyReportTaskDto.setHaUserId( page.getHansokuUserDto().getHaUserId() );
		dailyReportTaskDto.setReportCd( page.dispTargetReportCdAjaxParam );
		Timestamp drtTaskTime =
			GrDate.strToTimestamp(
					page.selectedDate + " " + page.drtTaskTimeHourAjaxParam + ":" + page.drtTaskTimeMinuteAjaxParam,
					"yyyy,M,d HH:mm" );
		dailyReportTaskDto.setDrtTaskTime( drtTaskTime );
		dailyReportTaskDto.setDrtActionKbn( page.drtActionKbnAjaxParam );
		dailyReportTaskDto.setDrtMeetingPersonKbn( page.drtMeetingPersonKbnAjaxParam );
		dailyReportTaskDto.setDrtMeetingKokyakuCd( page.drtMeetingKokyakuCdAjaxParam );
		dailyReportTaskDto.setDrtMeetingPerson( page.drtMeetingPersonAjaxParam );
		dailyReportTaskDto.setDrtText( page.drtTextAjaxParam );
		dailyReportTaskDto.setRegUser( page.getHansokuUserDto().getHaUserId() );
		dailyReportTaskDto.setRegDate( GrDate.getSysTimestamp() );
		dailyReportTaskDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
		dailyReportTaskDto.setTimestamp( GrDate.getSysTimestamp() );

		this.dailyReportTaskDao.insert( dailyReportTaskDto );
		BigDecimal currReportTaskCd = this.dailyReportTaskDao.getCurrvalReportTaskCdSeq();
		dailyReportTaskDto.setReportTaskCd( currReportTaskCd );

		// 日報タスク情報DTOの値をJSON形式で使用するDTOにコピーする
		return this.settingDailyReportTaskJsonDto( dailyReportTaskDto );
	}

	/**
	 * 日報データ登録
	 * @param page
	 */
	public BigDecimal insertDailyReport( final Hmma05400Page page, final boolean selfDataUpd ) {

		Time drAttendanceTime = null;
		Time drGoHomeTime = null;
		if( false == selfDataUpd ) {
			drAttendanceTime = GrDate.strToTime( page.drAttendanceTimeStr, "H:m" );
			drGoHomeTime = GrDate.strToTime( page.drGoHomeTimeStr, "H:m" );
		} else {
			drAttendanceTime = GrDate.strToTime( page.drAttendanceTimeHourInputHidden + ":" + page.drAttendanceTimeMinuteInputHidden, "H:m" );
			drGoHomeTime = GrDate.strToTime( page.drGoHomeTimeHourInputHidden + ":" + page.drGoHomeTimeMinuteInputHidden, "H:m" );
		}

		String haUserId = page.getHansokuUserDto().getHaUserId();
		if( false == GrStr.isBlank( page.targetHaUserIdAjaxParam ) ) {
			haUserId = page.targetHaUserIdAjaxParam;
		}

		DailyReportDto dailyReportDto = new DailyReportDto();
		dailyReportDto.setCompanyCd( page.getHansokuUserDto().getCompanyCd() );
		dailyReportDto.setHaUserId( haUserId );
		dailyReportDto.setDrText( page.drTextInput );
		dailyReportDto.setDrDate( GrDate.strToTimestamp( page.selectedDate, "yyyy,M,d" ) );
		dailyReportDto.setDrAttendanceTime( drAttendanceTime );
		dailyReportDto.setDrGoHomeTime( drGoHomeTime );
		dailyReportDto.setRegUser( page.getHansokuUserDto().getHaUserId() );
		dailyReportDto.setRegDate( GrDate.getSysTimestamp() );
		dailyReportDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
		dailyReportDto.setTimestamp( GrDate.getSysTimestamp() );

		this.dailyReportDao.insert( dailyReportDto );

		return this.dailyReportDao.getCurrvalReportCdSeq();
	}

	/**
	 * 対象日の日報コード取得
	 */
	public DailyReportDto getReportCd( final Hmma05400Page page ) {

		String haUserId = page.getHansokuUserDto().getHaUserId();
		if( false == GrStr.isBlank( page.targetHaUserIdAjaxParam ) ) {
			haUserId = page.targetHaUserIdAjaxParam;
		}

		DailyReportDto dailyReportDto =
			this.dailyReportDao.selectByDrDate(
					page.getHansokuUserDto().getCompanyCd(),
					haUserId,
					GrDate.strToTimestamp( page.selectedDate, "yyyy,M,d" ) );

		if( null != dailyReportDto ) {
			return dailyReportDto;
		} else {
			return null;
		}
	}

	/**
	 * 日報タスク情報DTOの値をJSON形式で使用するDTOにコピーする
	 * @param drtDto
	 * @return
	 */
	private DailyReportTaskJsonDto settingDailyReportTaskJsonDto( final DailyReportTaskDto drtDto ) {

		DailyReportTaskJsonDto drtJsonDto = new DailyReportTaskJsonDto();

		drtJsonDto.setReportCd( drtDto.getReportCd() );
		drtJsonDto.setReportTaskCd( drtDto.getReportTaskCd() );
		drtJsonDto.setDrtTaskTimeStrHour( GrDate.timestampToStr( drtDto.getDrtTaskTime(), "HH" ) );
		drtJsonDto.setDrtTaskTimeStrMinute( GrDate.timestampToStr( drtDto.getDrtTaskTime(), "mm" ) );
		drtJsonDto.setDrtActionKbn( drtDto.getDrtActionKbn() );
		drtJsonDto.setDrtMeetingPersonKbn( drtDto.getDrtMeetingPersonKbn() );
		if( null != drtDto.getDrtActionKbn() ) {
			String itemName =
				this.hmCommonLogic.getItemNameCHanyouMast( drtDto.getCompanyCd(), HmConst.CHCD_ACTION_KBN, drtDto.getDrtActionKbn() );
			drtJsonDto.setDrtActionKbnStr( itemName );
		}
		drtJsonDto.setDrtMeetingKokyakuCd( drtDto.getDrtMeetingKokyakuCd() );
		if( null != drtDto.getDrtMeetingKokyakuCd() ) {
			KokyakuDto kokyakuDto =
				this.kokyakuDao.selectById( drtDto.getCompanyCd(), drtDto.getDrtMeetingKokyakuCd() );
			drtJsonDto.setDrtMeetingKokyakuStr( kokyakuDto.getKyaName() );
		}
		drtJsonDto.setDrtMeetingPerson( drtDto.getDrtMeetingPerson() );
		drtJsonDto.setDrtText( drtDto.getDrtText() );
		drtJsonDto.setTimestamp( drtDto.getTimestamp() );

		return drtJsonDto;
	}

	/**
	 * 日報データ取得(JSON形式)
	 * @return
	 */
	public DailyReportJsonDto getDailyReportJson( final Hmma05400Page page ) {

		// 対象日付・対象ユーザ
		Timestamp drDate = GrDate.strToTimestamp( page.selectedDate, "yyyy,M,d" );
		String haUserId = page.getHansokuUserDto().getHaUserId();
		if( false == GrStr.isBlank( page.targetHaUserIdAjaxParam )
				&& false == haUserId.equals( page.targetHaUserIdAjaxParam ) ) {
			haUserId = page.targetHaUserIdAjaxParam;
		}

		// 日報情報取得
		DailyReportJsonDto dailyReportJsonDto =
			this.dailyReportDao.selectJsonByDrDate(
					page.getHansokuUserDto().getCompanyCd(),
					haUserId,
					drDate );

		if( null == dailyReportJsonDto ) {
			DailyReportJsonDto dto = new DailyReportJsonDto();
			dto.setDrtJsonList( new ArrayList<DailyReportTaskJsonDto>() );

			if( false == page.targetHaUserIdAjaxParam.equals( page.loginUserId ) ) {
				// 時間入力オブジェクト設定
				// 出勤時間
				List<FormListDto> drAttendanceTimeHourInputItems =
					this.hmCommonLogic.getFormList( null, HmConst.HCD_SEND_HOUR_CD );
				drAttendanceTimeHourInputItems.add( 0, new FormListDto( TIME_INPUT_LIST_FIRST_DISP, TIME_INPUT_LIST_FIRST_DISP ) );
				dto.setDrAttendanceTimeHourInputList( drAttendanceTimeHourInputItems );
				List<FormListDto> drAttendanceTimeMinuteInputItems =
					this.hmCommonLogic.getFormList( null, HmConst.HCD_15_MINUTE_INTERVAL );
				drAttendanceTimeMinuteInputItems.add( 0, new FormListDto( TIME_INPUT_LIST_FIRST_DISP, TIME_INPUT_LIST_FIRST_DISP ) );
				dto.setDrAttendanceTimeMinuteInputList( drAttendanceTimeMinuteInputItems );
				// 退勤時間
				List<FormListDto> drGoHomeTimeHourInputItems =
					this.hmCommonLogic.getFormList( null, HmConst.HCD_SEND_HOUR_CD );
				drGoHomeTimeHourInputItems.add( 0, new FormListDto( TIME_INPUT_LIST_FIRST_DISP, TIME_INPUT_LIST_FIRST_DISP ) );
				dto.setDrGoHomeTimeHourInputList( drGoHomeTimeHourInputItems );
				List<FormListDto> drGoHomeTimeMinuteInputItems =
					this.hmCommonLogic.getFormList( null, HmConst.HCD_15_MINUTE_INTERVAL );
				drGoHomeTimeMinuteInputItems.add( 0, new FormListDto( TIME_INPUT_LIST_FIRST_DISP, TIME_INPUT_LIST_FIRST_DISP ) );
				dto.setDrGoHomeTimeMinuteInputList( drGoHomeTimeMinuteInputItems );
			}

			return dto;
		}

		if( false == page.targetHaUserIdAjaxParam.equals( page.loginUserId ) ) {
			// 時間入力用リスト取得
			// 出勤時間
			List<FormListDto> attendanceTimeHourInputList =
				this.setTimeInputList(
						dailyReportJsonDto.getDrAttendanceTimeHourStr(),
						HmConst.HCD_SEND_HOUR_CD );
			dailyReportJsonDto.setDrAttendanceTimeHourInputList( attendanceTimeHourInputList );
			List<FormListDto> attendanceTimeMinuteInputList =
				this.setTimeInputList(
						dailyReportJsonDto.getDrAttendanceTimeMinuteStr(),
						HmConst.HCD_15_MINUTE_INTERVAL );
			dailyReportJsonDto.setDrAttendanceTimeMinuteInputList( attendanceTimeMinuteInputList );
			// 退勤時間
			List<FormListDto> goHomeTimeHourInputList =
				this.setTimeInputList(
						dailyReportJsonDto.getDrGoHomeTimeHourStr(),
						HmConst.HCD_SEND_HOUR_CD );
			dailyReportJsonDto.setDrGoHomeTimeHourInputList( goHomeTimeHourInputList );
			List<FormListDto> goHomeTimeMinuteInputList =
				this.setTimeInputList(
						dailyReportJsonDto.getDrGoHomeTimeMinuteStr(),
						HmConst.HCD_15_MINUTE_INTERVAL );
			dailyReportJsonDto.setDrGoHomeTimeMinuteInputList( goHomeTimeMinuteInputList );
		}

		// 日報タスク情報取得
		List<DailyReportTaskJsonDto> drtJsonList =
			this.dailyReportTaskDao.selectByReportCd(
					page.getHansokuUserDto().getCompanyCd(),
					haUserId,
					dailyReportJsonDto.getReportCd() );

		dailyReportJsonDto.setDrtJsonList( drtJsonList );

		// ToDo達成率取得
		BigDecimal achievementRate = this.getAchievementRate( page, drDate );
		if( null != achievementRate ) {
			dailyReportJsonDto.setDrAchievementRate( achievementRate.setScale( 2, BigDecimal.ROUND_DOWN ) );
		}

		return dailyReportJsonDto;
	}

	/**
	 * ToDo達成率取得
	 * @return
	 */
	private BigDecimal getAchievementRate( final Hmma05400Page page, final Timestamp tiDate ) {

		// 全件数
		BigDecimal allCount =
			this.todoInfoDao.selectCntByTiDateDisposeKbn(
					page.getHansokuUserDto().getCompanyCd(),
					page.targetHaUserIdAjaxParam,
					tiDate,
					null );

		if( 0 == allCount.intValue() ) {
			return null;
		}

		// 処理済み
		BigDecimal alreadyCount =
			this.todoInfoDao.selectCntByTiDateDisposeKbn(
					page.getHansokuUserDto().getCompanyCd(),
					page.targetHaUserIdAjaxParam,
					tiDate,
					true );

		return BigDecimal.valueOf( alreadyCount.doubleValue() / allCount.doubleValue() * 100 );
	}

	/**
	 * 日報タスクデータ取得(JSON形式)
	 * @return
	 */
	public DailyReportTaskJsonDto getDailyReportTaskJson( final Hmma05400Page page ) {

		DailyReportTaskJsonDto dailyReportTaskJsonDto =
			this.dailyReportTaskDao.selectByReporttaskCd(
					page.getHansokuUserDto().getCompanyCd(),
					page.getHansokuUserDto().getHaUserId(),
					page.targetReportTaskCdAjaxParam );

		// 時間入力用リスト取得
		List<FormListDto> timeHourInputList =
			this.setTimeInputList(
					dailyReportTaskJsonDto.getDrtTaskTimeStrHour(),
					HmConst.HCD_SEND_HOUR_CD );
		dailyReportTaskJsonDto.setDrtTaskTimeHourInputList( timeHourInputList );
		List<FormListDto> timeMinuteInputList =
			this.setTimeInputList(
					dailyReportTaskJsonDto.getDrtTaskTimeStrMinute(),
					HmConst.HCD_15_MINUTE_INTERVAL );
		dailyReportTaskJsonDto.setDrtTaskTimeMinuteInputList( timeMinuteInputList );

		return dailyReportTaskJsonDto;
	}

	/**
	 * 時間入力用リスト取得(作業タスク入力項目)
	 * @param dailyReportTaskJsonDto
	 * @return
	 */
	public List<FormListDto> setTimeInputList
	( String timeStr, String hanyouCd ) {

		List<FormListDto> timeInputList =
			this.hmCommonLogic.getFormList( null, hanyouCd );
		timeInputList.add( 0, new FormListDto( TIME_INPUT_LIST_FIRST_DISP, TIME_INPUT_LIST_FIRST_DISP ) );
		if( null != timeStr ) {
			timeInputList.add( 0, new FormListDto( timeStr, timeStr ) );
		}

		return timeInputList;
	}

	/**
	 * 作業タスク更新
	 * @param page
	 */
	public DailyReportJsonDto txUpdateDailyReportTask( final Hmma05400Page page ) {

		Timestamp drtTaskTime =
			GrDate.strToTimestamp(
					page.selectedDate + " " + page.drtTaskTimeHourAjaxParam + ":" + page.drtTaskTimeMinuteAjaxParam,
					"yyyy,M,d HH:mm" );

		int cnt =
			this.dailyReportTaskDao.updateByInputData(
					page.getHansokuUserDto().getCompanyCd(),
					page.getHansokuUserDto().getHaUserId(),
					page.reportTaskCdAjaxParam,
					drtTaskTime,
					page.drtActionKbnAjaxParam,
					page.drtMeetingPersonKbnAjaxParam,
					page.drtMeetingKokyakuCdAjaxParam,
					page.drtMeetingPersonAjaxParam,
					page.drtTextAjaxParam,
					page.getHansokuUserDto().getHaUserId(),
					GrDate.getSysTimestamp(),
					GrDate.strToTimestamp( page.timestampStr, "yyyy/MM/dd HH:mm:ss.SSS" ) );

		if( 0 == cnt ) {
			throw new SRuntimeException( "Wapp0001" );
		}

		DailyReportJsonDto dailyReportJsonDto =
			this.dailyReportDao.selectJsonByReportCd(
					page.getHansokuUserDto().getCompanyCd(),
					page.getHansokuUserDto().getHaUserId(),
					page.dispTargetReportCdAjaxParam );
		List<DailyReportTaskJsonDto> drtJsonList =
			this.dailyReportTaskDao.selectByReportCd(
					page.getHansokuUserDto().getCompanyCd(),
					page.getHansokuUserDto().getHaUserId(),
					page.dispTargetReportCdAjaxParam );
		dailyReportJsonDto.setDrtJsonList( drtJsonList );

		// 時間入力オブジェクト設定
		// 出勤時間
		List<FormListDto> drAttendanceTimeHourInputItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_SEND_HOUR_CD );
		drAttendanceTimeHourInputItems.add( 0, new FormListDto( TIME_INPUT_LIST_FIRST_DISP, TIME_INPUT_LIST_FIRST_DISP ) );
		dailyReportJsonDto.setDrAttendanceTimeHourInputList( drAttendanceTimeHourInputItems );
		List<FormListDto> drAttendanceTimeMinuteInputItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_15_MINUTE_INTERVAL );
		drAttendanceTimeMinuteInputItems.add( 0, new FormListDto( TIME_INPUT_LIST_FIRST_DISP, TIME_INPUT_LIST_FIRST_DISP ) );
		dailyReportJsonDto.setDrAttendanceTimeMinuteInputList( drAttendanceTimeMinuteInputItems );
		// 退勤時間
		List<FormListDto> drGoHomeTimeHourInputItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_SEND_HOUR_CD );
		drGoHomeTimeHourInputItems.add( 0, new FormListDto( TIME_INPUT_LIST_FIRST_DISP, TIME_INPUT_LIST_FIRST_DISP ) );
		dailyReportJsonDto.setDrGoHomeTimeHourInputList( drGoHomeTimeHourInputItems );
		List<FormListDto> drGoHomeTimeMinuteInputItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_15_MINUTE_INTERVAL );
		drGoHomeTimeMinuteInputItems.add( 0, new FormListDto( TIME_INPUT_LIST_FIRST_DISP, TIME_INPUT_LIST_FIRST_DISP ) );
		dailyReportJsonDto.setDrGoHomeTimeMinuteInputList( drGoHomeTimeMinuteInputItems );

		return dailyReportJsonDto;
	}

	/**
	 * 作業タスク削除
	 * @param page
	 */
	public DailyReportJsonDto txDeleteDailyReportTask( final Hmma05400Page page ) {

		int cnt =
			this.dailyReportTaskDao.deleteById(
					page.getHansokuUserDto().getCompanyCd(),
					page.getHansokuUserDto().getHaUserId(),
					page.reportTaskCdAjaxParam,
					GrDate.strToTimestamp( page.timestampStr, "yyyy/MM/dd HH:mm:ss.SSS" ) );

		if( 0 == cnt ) {
			throw new SRuntimeException( "Wapp0001" );
		}

		DailyReportJsonDto dailyReportJsonDto = new DailyReportJsonDto();
		List<DailyReportTaskJsonDto> drtJsonList =
			this.dailyReportTaskDao.selectByReportCd(
					page.getHansokuUserDto().getCompanyCd(),
					page.getHansokuUserDto().getHaUserId(),
					page.dispTargetReportCdAjaxParam );
		dailyReportJsonDto.setDrtJsonList( drtJsonList );

		// 時間入力オブジェクト設定
		// 出勤時間
		List<FormListDto> drAttendanceTimeHourInputItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_SEND_HOUR_CD );
		drAttendanceTimeHourInputItems.add( 0, new FormListDto( TIME_INPUT_LIST_FIRST_DISP, TIME_INPUT_LIST_FIRST_DISP ) );
		dailyReportJsonDto.setDrAttendanceTimeHourInputList( drAttendanceTimeHourInputItems );
		List<FormListDto> drAttendanceTimeMinuteInputItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_15_MINUTE_INTERVAL );
		drAttendanceTimeMinuteInputItems.add( 0, new FormListDto( TIME_INPUT_LIST_FIRST_DISP, TIME_INPUT_LIST_FIRST_DISP ) );
		dailyReportJsonDto.setDrAttendanceTimeMinuteInputList( drAttendanceTimeMinuteInputItems );
		// 退勤時間
		List<FormListDto> drGoHomeTimeHourInputItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_SEND_HOUR_CD );
		drGoHomeTimeHourInputItems.add( 0, new FormListDto( TIME_INPUT_LIST_FIRST_DISP, TIME_INPUT_LIST_FIRST_DISP ) );
		dailyReportJsonDto.setDrGoHomeTimeHourInputList( drGoHomeTimeHourInputItems );
		List<FormListDto> drGoHomeTimeMinuteInputItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_15_MINUTE_INTERVAL );
		drGoHomeTimeMinuteInputItems.add( 0, new FormListDto( TIME_INPUT_LIST_FIRST_DISP, TIME_INPUT_LIST_FIRST_DISP ) );
		dailyReportJsonDto.setDrGoHomeTimeMinuteInputList( drGoHomeTimeMinuteInputItems );

		return dailyReportJsonDto;
	}

	/**
	 * 日報情報更新
	 *
	 */
	public void updateDr( final Hmma05400Page page, final boolean selfDataUpd ) {

		if( null == page.reportCd ) {

			this.insertDailyReport( page, selfDataUpd );

		} else {

			this.updateDailyReport( page, selfDataUpd );
		}

		// 対象ユーザ名セット
		HansokuUserDto hansokuUserDto = this.getHansokuUserDto( page );
		page.targetHaUserName = hansokuUserDto.getHaUserName();
	}

	/**
	 * 販促ユーザ情報取得
	 * @param page
	 * @return
	 */
	public HansokuUserDto getHansokuUserDto( final Hmma05400Page page ) {

		return this.hansokuUserDao.selectById( page.getHansokuUserDto().getCompanyCd(), page.targetHaUserId );
	}

	/**
	 * 日報データ更新
	 * @param page
	 */
	private void updateDailyReport( final Hmma05400Page page, final boolean selfDataUpd ) {

		Time drAttendanceTime = null;
		Time drGoHomeTime = null;
		Boolean drSelfConfirmFlg = null;
		Boolean drBossConfirmFlg = null;
		if( true == selfDataUpd ) {
			drSelfConfirmFlg = true;
		} else {
			drAttendanceTime = GrDate.strToTime( page.drAttendanceTimeHourInputHidden + ":" + page.drAttendanceTimeMinuteInputHidden, "H:m" );
			drGoHomeTime = GrDate.strToTime( page.drGoHomeTimeHourInputHidden + ":" + page.drGoHomeTimeMinuteInputHidden, "H:m" );
			drBossConfirmFlg = true;
		}

		int cnt = this.dailyReportDao.updateByInputData(
				page.getHansokuUserDto().getCompanyCd(),
				page.targetHaUserId,
				page.reportCd,
				drAttendanceTime,
				drGoHomeTime,
				page.drTextInput,
				page.drResponseInput,
				drSelfConfirmFlg,
				drBossConfirmFlg,
				page.getHansokuUserDto().getHaUserId(),
				GrDate.getSysTimestamp(),
				GrDate.strToTimestamp( page.timestampStrDr, "yyyy/MM/dd HH:mm:ss.SSS" ) );

		if( 0 == cnt ) {
			throw new SRuntimeException( "Wapp0001" );
		}
	}
}
