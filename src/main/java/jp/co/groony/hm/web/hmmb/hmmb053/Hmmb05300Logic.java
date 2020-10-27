/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb053;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.AttendanceStatusDao;
import jp.co.groony.hm.dao.DailyReportDao;
import jp.co.groony.hm.dto.AttendanceStatusDto;
import jp.co.groony.hm.dto.DailyReportDto;
import jp.co.groony.hm.web.hmmb.HmmbLogic;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;



/**
 * 勤怠管理（モバイル版）
 * @author shimajiri
 *
 */
public class Hmmb05300Logic extends HmmbLogic{
	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 出退勤ステータス
	 */
	private final String statusWork = "出勤";
	/**
	 * 出退勤ステータス
	 */
	private final String statusNotWork = "退勤";
	/**
	 * 離在席ステータス
	 */
	private final String workingStatusOnSeat = "在席中";
	/**
	 * 離在席ステータス
	 */
	private final String workingStatusLeaveSeat = "離席中";

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 出退勤ステータスDao
	 */
	public AttendanceStatusDao attendanceStatusDao;

	/**
	 * 日報Dao
	 */
	public DailyReportDao dailyReportDao;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 勤務状況
	 * @author shimajiri
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public String getAsWorkingStatus(final Integer companyCd ,final String haUserId){
		AttendanceStatusDto dto = new AttendanceStatusDto();
		// 出退勤情報取得
		dto = this.attendanceStatusDao.selectById(companyCd, haUserId);
		String asWorkingStatus = null;
		if(dto != null){
			// 取得に成功
			asWorkingStatus = dto.getAsWorkingStatus();
		}else{
			// 取得に失敗
			asWorkingStatus = this.workingStatusLeaveSeat;
		}
		return asWorkingStatus;
	}
	/**
	 * 出退勤ステータス
	 * @author shimajiri
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public String getAsStatus(final Integer companyCd ,final String haUserId){
		AttendanceStatusDto dto = new AttendanceStatusDto();
		// 出退勤情報取得
		dto = this.attendanceStatusDao.selectById(companyCd, haUserId);
		String asStatus = null;
		if(dto != null){
			// 取得に成功
			asStatus = dto.getAsStatus();
		}else{
			// 取得に失敗
			asStatus = this.statusNotWork;
		}
		return asStatus;
	}
	/**
	 * 出退勤ステータスの更新（なければ登録、あれば出勤を退勤・退勤を出勤にする）
	 * @author shimajiri
	 * @param companyCd
	 * @param haUserId
	 */
	public void updateStatus(final Integer companyCd,final String haUserId){
		AttendanceStatusDto attendanceStatusDto = new AttendanceStatusDto();
		attendanceStatusDto = this.attendanceStatusDao.selectById(companyCd, haUserId);
		if(attendanceStatusDto == null){
			attendanceStatusDto = new AttendanceStatusDto();
			// 備考
			attendanceStatusDto.setAsNote("");
			// 出退勤ステータス
			attendanceStatusDto.setAsStatus(this.statusWork);
			// 出退勤情報更新処理媒体
			attendanceStatusDto.setAsUpdateTerminal(HmConst.AS_UPDATE_TERMINAL_MOBILE);
			// 勤務状況
			attendanceStatusDto.setAsWorkingStatus(this.workingStatusOnSeat);
			// 会社コード
			attendanceStatusDto.setCompanyCd(companyCd);
			// 販促ユーザ
			attendanceStatusDto.setHaUserId(haUserId);
			// 登録ユーザ
			attendanceStatusDto.setRegUser(haUserId);
			// 登録日付
			attendanceStatusDto.setRegDate(GrDate.getSysTimestamp());
			// 更新ユーザ
			attendanceStatusDto.setUpdUser(haUserId);
			// 更新日付
			attendanceStatusDto.setTimestamp(GrDate.getSysTimestamp());
			try{
				this.attendanceStatusDao.insert(attendanceStatusDto);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");				
			}
		}else{
			if(attendanceStatusDto.getAsStatus().equals(this.statusNotWork)){
				// 出退勤ステータス
				attendanceStatusDto.setAsStatus(this.statusWork);
				// 勤務状況
				attendanceStatusDto.setAsWorkingStatus(this.workingStatusOnSeat);
			}else{
				// 出退勤ステータス
				attendanceStatusDto.setAsStatus(this.statusNotWork);
				// 勤務状況
				attendanceStatusDto.setAsWorkingStatus(this.workingStatusLeaveSeat);
			}
			// 出退勤情報更新処理媒体
			attendanceStatusDto.setAsUpdateTerminal(HmConst.AS_UPDATE_TERMINAL_MOBILE);
			try{
				this.attendanceStatusDao.update(attendanceStatusDto);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");				
			}
		}
		// 日報更新
		this.dailyUpdate(companyCd,haUserId, attendanceStatusDto.getAsStatus());

	}
	/**
	 * 勤務状況更新
	 * @author shimajiri
	 * @param companyCd
	 * @param haUserId
	 */
	public void updateWorkingStatus(final Integer companyCd,final String haUserId){
		AttendanceStatusDto attendanceStatusDto = new AttendanceStatusDto();
		attendanceStatusDto = this.attendanceStatusDao.selectById(companyCd, haUserId);
		if(attendanceStatusDto == null){
			attendanceStatusDto = new AttendanceStatusDto();
			// 備考
			attendanceStatusDto.setAsNote("");
			// 出退勤ステータス
			attendanceStatusDto.setAsStatus(this.statusWork);
			// 出退勤情報更新処理媒体
			attendanceStatusDto.setAsUpdateTerminal(HmConst.AS_UPDATE_TERMINAL_MOBILE);
			// 勤務状況
			attendanceStatusDto.setAsWorkingStatus(this.workingStatusOnSeat);
			// 会社コード
			attendanceStatusDto.setCompanyCd(companyCd);
			// 販促ユーザ
			attendanceStatusDto.setHaUserId(haUserId);
			// 登録ユーザ
			attendanceStatusDto.setRegUser(haUserId);
			// 登録日付
			attendanceStatusDto.setRegDate(GrDate.getSysTimestamp());
			// 更新ユーザ
			attendanceStatusDto.setUpdUser(haUserId);
			// 更新日付
			attendanceStatusDto.setTimestamp(GrDate.getSysTimestamp());
			try{
				this.attendanceStatusDao.insert(attendanceStatusDto);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");				
			}
		}else{
			// 勤務状況判断
			if(!attendanceStatusDto.getAsWorkingStatus().equals(this.workingStatusLeaveSeat)){
				// 出退勤ステータス
				attendanceStatusDto.setAsStatus(this.statusWork);
				// 在席中のとき
				attendanceStatusDto.setAsWorkingStatus(this.workingStatusLeaveSeat);
			}else if(attendanceStatusDto.getAsWorkingStatus().equals(this.workingStatusLeaveSeat)){
				// 出退勤ステータス
				attendanceStatusDto.setAsStatus(this.statusWork);
				// 離席中のとき
				attendanceStatusDto.setAsWorkingStatus(this.workingStatusOnSeat);
			}
			// 出退勤情報更新処理媒体
			attendanceStatusDto.setAsUpdateTerminal(HmConst.AS_UPDATE_TERMINAL_MOBILE);
			// 更新
			try{
				this.attendanceStatusDao.update(attendanceStatusDto);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");				
			}
		}
	}
	/**
	 * 出勤時間・退勤時間の更新（勤務記録更新）
	 * 退勤時間の入っていない日報があれば退勤時間入れて更新
	 * 出勤時間は同日の日報があれば更新、なければ出勤時間入れて登録
	 * 出勤時間更新時、退勤時間が入っていれば退勤時間をNULLにして出勤時間入れ直して更新
	 * @author shimajiri
	 * @param companyCd
	 * @param haUserId
	 * @param status
	 */
	public void dailyUpdate(final Integer companyCd,final String haUserId,final String status){
		// 日報Dto
		DailyReportDto dto = null;
		try{
			// 退勤時間なしの日報取得
			dto = 
				this.dailyReportDao.selectByDrMaxDate(
						companyCd,
						haUserId,
						GrDate.strToTimestamp(GrDate.getSysDateTimeStr("yyyy/MM/dd"),"yyyy/MM/dd"));
		}catch(NullPointerException e){
		}
		// 退勤時間なしの日報なし
		if(dto == null){
			// 当日の日報を取得
			dto = 
				this.dailyReportDao.selectByDrDate(
						companyCd,
						haUserId,
						GrDate.strToTimestamp(GrDate.getSysDateTimeStr("yyyy/MM/dd"),"yyyy/MM/dd"));
			// 日報なし
			if(dto == null ){
				dto = new DailyReportDto();
				// 会社コード 
				dto.setCompanyCd(companyCd);
				// 日付
				dto.setDrDate(GrDate.strToTimestamp(GrDate.getSysDateTimeStr("yyyy/MM/dd"),"yyyy/MM/dd"));
				// 販促ユーザ
				dto.setHaUserId(haUserId);
				// 
				dto.setDrAttendanceTime(GrDate.strToTime(GrDate.getSysDateTimeStr("HH:mm"),"HH:mm"));
				// 登録ユーザ
				dto.setRegUser(haUserId);
				// 登録日付
				dto.setRegDate(GrDate.getSysTimestamp());
				// 更新ユーザ
				dto.setUpdUser(haUserId);
				// 更新日付
				dto.setTimestamp(GrDate.getSysTimestamp());
				try{
					// insert文
					this.dailyReportDao.insert(dto);
				}catch(NotSingleRowUpdatedRuntimeException e){
					// 排他エラー
					throw new SRuntimeException("Wapp0001");
				}
				// 日報あり
			}else{
				// 出勤時間
				if(status.equals(this.statusWork)){
					dto.setDrAttendanceTime(GrDate.strToTime(GrDate.getSysDateTimeStr("HH:mm"),"HH:mm"));
					dto.setDrGoHomeTime(null);
				}
				// 退勤時間
				if(status.equals(this.statusNotWork)){
					dto.setDrGoHomeTime(GrDate.strToTime(GrDate.getSysDateTimeStr("HH:mm"),"HH:mm"));
				}
				try{
					// update文
					this.dailyReportDao.update(dto);
				}catch(NotSingleRowUpdatedRuntimeException e){
					// 排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}
		}else{
			// 退勤時間なしの日報あり
			if(status.equals(this.statusNotWork)){
				// 退勤時間
				dto.setDrGoHomeTime(GrDate.strToTime(GrDate.getSysDateTimeStr("HH:mm"),"HH:mm"));
			}
			try{
				// update文
				this.dailyReportDao.update(dto);
			}catch(NotSingleRowUpdatedRuntimeException e){
				// 排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}
	}
	
	/**
	 * 当日の勤務記録取得
	 * @author shimajiri;2010/04/23
	 * @param page
	 * @return
	 */
	public DailyReportDto getDailyReportDto(Hmmb05300Page page){
		DailyReportDto dto = new DailyReportDto();
		dto = 
			this.dailyReportDao.selectByDrDate(
					page.getHansokuUserDto().getCompanyCd(),
					page.getHansokuUserDto().getHaUserId(),
					GrDate.strToTimestamp(GrDate.getSysDateTimeStr("yyyy/MM/dd"),"yyyy/MM/dd"));
		return dto;
	}
	
	/**
	 * @author shimajiri;2010/04/22
	 * @return statusNotWork
	 */
	public String getStatusNotWork() {
		return statusNotWork;
	}
	/**
	 * @author shimajiri;2010/04/22
	 * @return statusWork
	 */
	public String getStatusWork() {
		return statusWork;
	}
	/**
	 * @author shimajiri;2010/04/22
	 * @return workingStatusLeaveSeat
	 */
	public String getWorkingStatusLeaveSeat() {
		return workingStatusLeaveSeat;
	}
	/**
	 * @author shimajiri;2010/04/22
	 * @return workingStatusOnSeat
	 */
	public String getWorkingStatusOnSeat() {
		return workingStatusOnSeat;
	}

}

