/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma053;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.AttendanceStatusDao;
import jp.co.groony.hm.dao.DailyReportDao;
import jp.co.groony.hm.dao.ShiftInfoDao;
import jp.co.groony.hm.dto.AttendanceStatusDto;
import jp.co.groony.hm.dto.DailyReportDto;
import jp.co.groony.hm.dto.ShiftInfoDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 勤怠管理ロジック
 * @author shimajiri:2010/04/22
 *
 */
public class Hmma05300Logic extends Hmma053Logic{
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
	 * シフトインフォDao
	 */
	public ShiftInfoDao shiftInfoDao;

	/**
	 * 日報Dao
	 */
	public DailyReportDao dailyReportDao;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * シフト登録
	 * @author shimajiri
	 * @param page
	 * @return
	 * @throws Exception
	 */
	public List<ShiftInfoDto> getShift(Hmma05300Page page)throws Exception{
		// シフトリスト
		List<ShiftInfoDto> list = new ArrayList<ShiftInfoDto>();
		// 検索開始
		String staDate = page.monthHeadDay;
		// 検索終了日付
		String endDate = 
			GrDate.dateToStr(GrDate.strToDate3(staDate, "yyyy/MM/dd"),"yyyy/MM") + GrDate.monthEndDayByDate(GrDate.strToDate(staDate.replace("/", "-")));
		// シフトを取得
		list = this.shiftInfoDao.selectByHaUserId(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(), staDate, endDate);
		// 休日区分出力
		if(list.size() != 0){
			for(ShiftInfoDto dto : list){
				dto.setShiftWeek(GrDate.getDayOfWeek(dto.getShiftDate()));
/*-----------------------------------------------------------*/
/*-出勤時非表示のためコメントアウト							-*/
/*-----------------------------------------------------------*/
//				if(dto.getSiHolidayKbn() == null){
//					dto.setShiftKbn(this.STATUS_WORK);
//				}else{
//					if( dto.getSiHolidayKbn().length() == 0){
//						dto.setShiftKbn(this.STATUS_WORK);
//					}
//				}
			}
		}

		return list;
	}
	/**
	 * 勤務状況
	 * @author shimajiri
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public String getAsWorkingStatus(Integer companyCd ,String haUserId){
		AttendanceStatusDto dto = new AttendanceStatusDto();
		dto = this.attendanceStatusDao.selectById(companyCd, haUserId);
		String asWorkingStatus = null;
		if(dto != null){
			asWorkingStatus = dto.getAsWorkingStatus();
		}else{
			asWorkingStatus = this.statusNotWork;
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
	public String getAsStatus(Integer companyCd ,String haUserId){
		AttendanceStatusDto dto = new AttendanceStatusDto();
		dto = this.attendanceStatusDao.selectById(companyCd, haUserId);
		String asStatus = null;
		if(dto != null){
			asStatus = dto.getAsStatus();
		}else{
			asStatus = this.statusNotWork;
		}
		return asStatus;
	}
	/**
	 * 出退勤ステータスの更新（なければ登録、あれば出勤を退勤・退勤を出勤にする）
	 * @author shimajiri
	 * @param page
	 */
	public void updateStatus(Hmma05300Page page){
		AttendanceStatusDto attendanceStatusDto = new AttendanceStatusDto();
		attendanceStatusDto = this.attendanceStatusDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId());
		if(attendanceStatusDto == null){
			attendanceStatusDto = new AttendanceStatusDto();
			// 備考
			attendanceStatusDto.setAsNote("");
			// 出退勤ステータス
			attendanceStatusDto.setAsStatus(this.statusWork);
			// 出退勤情報更新処理媒体
			attendanceStatusDto.setAsUpdateTerminal(HmConst.AS_UPDATE_TERMINAL_PC);
			// 勤務状況
			attendanceStatusDto.setAsWorkingStatus(this.workingStatusOnSeat);
			// 会社コード
			attendanceStatusDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			// 販促ユーザ
			attendanceStatusDto.setHaUserId(page.getHansokuUserDto().getHaUserId());
			// 登録ユーザ
			attendanceStatusDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			// 登録日付
			attendanceStatusDto.setRegDate(GrDate.getSysTimestamp());
			// 更新ユーザ
			attendanceStatusDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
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
			attendanceStatusDto.setAsUpdateTerminal(HmConst.AS_UPDATE_TERMINAL_PC);
			try{
				this.attendanceStatusDao.update(attendanceStatusDto);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");				
			}
		}
		this.dailyUpdate(page, attendanceStatusDto.getAsStatus());
	}
	/**
	 * 勤務状況更新
	 * @author shimajiri
	 * @param page
	 */
	public void updateWorkingStatus(Hmma05300Page page){
		AttendanceStatusDto attendanceStatusDto = new AttendanceStatusDto();
		attendanceStatusDto = this.attendanceStatusDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId());
		if(attendanceStatusDto == null){
			attendanceStatusDto = new AttendanceStatusDto();
			// 備考
			attendanceStatusDto.setAsNote("");
			// 出退勤ステータス
			attendanceStatusDto.setAsStatus(this.statusWork);
			// 出退勤情報更新処理媒体
			attendanceStatusDto.setAsUpdateTerminal(HmConst.AS_UPDATE_TERMINAL_PC);
			// 勤務状況
			attendanceStatusDto.setAsWorkingStatus(this.workingStatusOnSeat);
			// 会社コード
			attendanceStatusDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			// 販促ユーザ
			attendanceStatusDto.setHaUserId(page.getHansokuUserDto().getHaUserId());
			// 登録ユーザ
			attendanceStatusDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			// 登録日付
			attendanceStatusDto.setRegDate(GrDate.getSysTimestamp());
			// 更新ユーザ
			attendanceStatusDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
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
			attendanceStatusDto.setAsUpdateTerminal(HmConst.AS_UPDATE_TERMINAL_PC);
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
	 * 当日の勤務記録取得
	 * @author shimajiri
	 * @param page
	 * @return
	 */
	public DailyReportDto getDailyReportDto(Hmma05300Page page){
		DailyReportDto dto = new DailyReportDto();
		dto = 
			this.dailyReportDao.selectByDrDate(
					page.getHansokuUserDto().getCompanyCd(),
					page.getHansokuUserDto().getHaUserId(),
					GrDate.strToTimestamp(GrDate.getSysDateTimeStr("yyyy/MM/dd"),"yyyy/MM/dd"));
		return dto;
	}
	/**
	 * 出勤時間・退勤時間の更新（勤務記録更新）
	 * 退勤時間の入っていない日報があれば退勤時間入れて更新
	 * 出勤時間は同日の日報があれば更新、なければ出勤時間入れて登録
	 * 出勤時間更新時、退勤時間が入っていれば退勤時間をNULLにして出勤時間入れ直して更新
	 * @author shimajiri
	 * @param page
	 * @param status
	 */
	public void dailyUpdate(Hmma05300Page page,String status){
		// 日報Dto
		DailyReportDto dto = null;
		try{
			// 退勤時間なしの日報取得
			dto = 
				this.dailyReportDao.selectByDrMaxDate(
						page.getHansokuUserDto().getCompanyCd(),
						page.getHansokuUserDto().getHaUserId(),
						GrDate.strToTimestamp(GrDate.getSysDateTimeStr("yyyy/MM/dd"),"yyyy/MM/dd"));
		}catch(NullPointerException e){
		}
		// 退勤時間なしの日報なし
		if(dto == null){
			// 当日の日報を取得
			dto = 
				this.dailyReportDao.selectByDrDate(
						page.getHansokuUserDto().getCompanyCd(),
						page.getHansokuUserDto().getHaUserId(),
						GrDate.strToTimestamp(GrDate.getSysDateTimeStr("yyyy/MM/dd"),"yyyy/MM/dd"));
			// 日報なし
			if(dto == null ){
				dto = new DailyReportDto();
				// 会社コード 
				dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
				// 日付
				dto.setDrDate(GrDate.strToTimestamp(GrDate.getSysDateTimeStr("yyyy/MM/dd"),"yyyy/MM/dd"));
				// 販促ユーザ
				dto.setHaUserId(page.getHansokuUserDto().getHaUserId());
				// 
				dto.setDrAttendanceTime(GrDate.strToTime(GrDate.getSysDateTimeStr("HH:mm"),"HH:mm"));
				// 登録ユーザ
				dto.setRegUser(page.getHansokuUserDto().getHaUserId());
				// 登録日付
				dto.setRegDate(GrDate.getSysTimestamp());
				// 更新ユーザ
				dto.setUpdUser(page.getHansokuUserDto().getHaUserId());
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
		// 退勤時間なしの日報あり
		}else{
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

