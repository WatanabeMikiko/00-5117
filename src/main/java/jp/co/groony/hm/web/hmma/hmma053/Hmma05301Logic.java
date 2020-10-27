/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma053;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.AttendanceStatusDao;
import jp.co.groony.hm.dao.ShiftInfoDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ShiftInfoDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;



/**
 * シフト設定
 * @author shimajiri
 *
 */
public class Hmma05301Logic extends Hmma053Logic{
	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 出退勤ステータスDao
	 * @author shimajiri
	 */
	public AttendanceStatusDao attendanceStatusDao;

	/**
	 * シフトインフォDao
	 * @author shimajiri
	 */
	public ShiftInfoDao shiftInfoDao;
	/**
	 * 販促ユーザDao（ダイアログ用）
	 * @author shimajiri
	 */
	public AttendanceHaUserDao attendanceHaUserDao;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * シフトを取得
	 * @author shimajiri
	 */
	public List<ShiftInfoDto> getShift(Hmma05301Page page)throws Exception{
		// 
		List<ShiftInfoDto> list = new ArrayList<ShiftInfoDto>();
		// シフト検索開始日付
		String staDate = page.monthHeadDay;
		// シフト検索終了日付
		String endDate = 
			GrDate.dateToStr(GrDate.strToDate3(staDate, "yyyy/MM/dd"),"yyyy/MM") + "/" + GrDate.monthEndDayByDate(GrDate.strToDate(staDate.replace("/", "-")));
		Integer betweenDate = GrDate.getBetweenDaysTS(GrDate.strToTimestamp(staDate,"yyyy/MM/dd")	, GrDate.strToTimestamp(endDate,"yyyy/MM/dd")); 
		// 販促ユーザリストを配列に作り直す
		ArrayList<String> names = new ArrayList<String>();
		for(HansokuUserDto dto:page.haUserItems){
			names.add(dto.getHaUserId());
		}
		String[] haUsers= names.toArray(new String[0]);
		// 一日ごとの全ユーザのリスト取得
		for(int i = 0;i <= betweenDate;i++){
			// 日付
			Date date = GrDate.addDate(GrDate.strToDate2(staDate), i);
			// 曜日
			String weekOfDay = GrDate.getDayOfWeek(date);
			ShiftInfoDto dto = new ShiftInfoDto();
			// 一日の全販促ユーザのシフト取得
			List<ShiftInfoDto> dtoList = 
				this.shiftInfoDao.selectByDateAndHaUser(page.getHansokuUserDto().getCompanyCd(), haUsers, GrDate.dateToStr(date, "yyyy/MM/dd"));
			if( dtoList != null && dtoList.size() != 0 ){
				dto.setUserShiftItems( dtoList );
			}else{
				dtoList = new ArrayList<ShiftInfoDto>();
				for(String haUser:haUsers){
					ShiftInfoDto shiftInfoDto = new ShiftInfoDto();

					shiftInfoDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
					shiftInfoDto.setHaUserId(haUser);
					shiftInfoDto.setShiftName("");
					dtoList.add(shiftInfoDto);
				}
				dto.setUserShiftItems( dtoList );
			}
			// 日付
			dto.setShiftDate(date);
			// 曜日
			dto.setShiftWeek(weekOfDay);
			// リストに追加
			list.add(dto);
		}

		return list;
	}
	/**
	 * 販促ユーザリスト取得
	 * @author shimajiri
	 * @param page
	 * @return
	 */
	public List<HansokuUserDto> getHansokuUserList(Hmma05301Page page){
		List<HansokuUserDto> list = new ArrayList<HansokuUserDto>();
		list = this.shiftInfoDao.selectHaUserList(page.getHansokuUserDto().getCompanyCd());
		return list;
	}
	/**
	 * 
	 * @author shimajiri
	 * @param page
	 * @return
	 */
	public List<AttendanceHaUserDto> getAttendanceHansokuUserList(Hmma05301Page page){
		List<AttendanceHaUserDto> list = new ArrayList<AttendanceHaUserDto>();
		list = this.attendanceHaUserDao.selectHaUserList(page.getHansokuUserDto().getCompanyCd());
		return list;
	}
	/**
	 * 日付ごとに選択ユーザのシフト更新
	 * @param companyCd:会社コード
	 * @param haUserId:販促ユーザID
	 * @param attendance:休日区分
	 * @param date:日付
	 * @param note:備考
	 * 
	 * @author shimajiri
	 */
	public void updateAjaxAllShift(Hmma05301Page page,String haUserId,String attendance,String date,String note)throws Exception{
		// 販促ユーザIDをカンマで分けて配列にする
		String[] haUserIdList = haUserId.split(",");

		String[] dateList = date.split(","); 
		// 販促ユーザ分ループ
		for(int cnt = 0; cnt < dateList.length; cnt++){
			for(int i = 0;i < haUserIdList.length;i++){
				ShiftInfoDto dto = new ShiftInfoDto();
				// 販促ユーザ・会社コード・日付で検索(ひとり分)
				dto = this.shiftInfoDao.selectById(
						page.getHansokuUserDto().getCompanyCd(),
						haUserIdList[i],
						Integer.parseInt(dateList[cnt].replace("/", "")));
				// データがなければ登録
				if(dto == null){
					// dto初期化
					dto = new ShiftInfoDto ();
					// 出勤以外のとき登録
					if(!attendance.equals("")){
						// 会社コード
						dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
						// 販促ユーザ
						dto.setHaUserId(haUserIdList[i]);
						// シフト日付（数値）
						dto.setSiShiftData(Integer.parseInt(dateList[cnt].replace("/","")));
						// 備考
						dto.setSiNote(note);
						// 休日区分
						dto.setSiHolidayKbn(attendance);
						// 登録日付
						dto.setRegDate(GrDate.getSysTimestamp());
						// 登録ユーザ
						dto.setRegUser(page.getHansokuUserDto().getHaUserId());
						// 更新日付
						dto.setTimestamp(GrDate.getSysTimestamp());
						// 更新ユーザ
						dto.setUpdUser(page.getHansokuUserDto().getHaUserId());
						// insert
						try{
							this.shiftInfoDao.insert(dto);
						}catch(NotSingleRowUpdatedRuntimeException e){
							// 排他エラー
							throw new SRuntimeException("Wapp0001");
						}
					}
					// データがあるとき更新
				}else{
					// 休日区分がnull以外のとき
					if(attendance != null){
						// 休日区分が出勤のとき削除
						if( attendance.equals("") ){
							// 空文字なら削除
							try{
								// 削除
								this.shiftInfoDao.delete(dto);
							}catch(NotSingleRowUpdatedRuntimeException e){
								// 排他エラー
								throw new SRuntimeException("Wapp0001");
							}
							// 休日区分が出勤以外のとき更新
						}else{
							// 備考
							dto.setSiNote(note);
							// 休日区分
							dto.setSiHolidayKbn(attendance);
							try{
								// update
								this.shiftInfoDao.update(dto);
							}catch(NotSingleRowUpdatedRuntimeException e){
								// 排他エラー
								throw new SRuntimeException("Wapp0001");
							}
						}
						// nullなら削除
					}else{
						try{
							// 削除
							this.shiftInfoDao.delete(dto);
						}catch(NotSingleRowUpdatedRuntimeException e){
							// 排他エラー
							throw new SRuntimeException("Wapp0001");
						}
					}
				}
			}
		}
	}
}

