/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma058;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.AttendanceStatusDao;
import jp.co.groony.hm.dao.DailyReportDao;
import jp.co.groony.hm.dao.ShiftInfoDao;
import jp.co.groony.hm.dto.ShiftInfoDto;
import jp.co.groony.util.GrDate;




/**
 * シフト表ガジェット ロジック
 * @author ootsubo
 *
 */
public class Hmma05801Logic extends Hmma058Logic {
	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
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
	 * シフトを取得
	 */
	public List<ShiftInfoDto> getShift(Hmma05801Page page){
		// シフトリスト
		List<ShiftInfoDto> list = new ArrayList<ShiftInfoDto>();
		// 検索開始
		String staDate = page.today;
		// 検索終了日付
		String endDate = null;
			
		try{
			endDate = GrDate.dateToStr(GrDate.strToDate3(staDate, "yyyy/MM/dd"),"yyyy/MM") + GrDate.monthEndDayByDate(GrDate.strToDate(staDate.replace("/", "-")));
		}catch(Exception e){
			
		}
		// シフトを取得
		list = this.shiftInfoDao.selectByHaUserId(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(), staDate, endDate);
		// 休日区分出力
		if(list.size() != 0){
			for(ShiftInfoDto dto : list){
				dto.setShiftWeek(GrDate.getDayOfWeek(dto.getShiftDate()));
				if(dto.getSiHolidayKbn() == null){
					dto.setShiftKbn("出勤");
				}else{
					if( dto.getSiHolidayKbn().length() == 0){
						dto.setShiftKbn("出勤");
					}
				}
			}
		}

		return list;
	}
}
