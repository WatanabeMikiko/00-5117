package jp.co.groony.hm.web.hmma.hmma058;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.ScheduleDao;
import jp.co.groony.hm.dto.ScheduleDto;
import jp.co.groony.util.GrDate;

public class Hmma05802Logic {

	/**
	 * 
	 */
	public ScheduleDao scheduleDao;
	/**
	 * 今日から一週間のスケジュール
	 * @param page
	 * @return
	 */
	public List<ScheduleDto> getscheduleList(Hmma05802Page page)throws Exception{
		// 今日の日付
		String today = null;
			today = GrDate.getSysDateTimeStr("yyyy/MM/dd");
		// スケジュールリスト
		List<ScheduleDto> schList = new ArrayList<ScheduleDto>();
		schList = this.getList(today, page, schList);
		page.today = GrDate.strToDate3(today,"yyyy/MM/dd");
		return schList;
	}
	/**
	 * 一週間後の日付から一週間のスケジュール
	 * @param page
	 * @return
	 */
	public List<ScheduleDto> getscheduleNextList(Hmma05802Page page)throws Exception{
		// 一週間後の日付
		String today = GrDate.dateToStr(GrDate.addDate(page.today, 7),"yyyy/MM/dd");
		// スケジュールリスト
		List<ScheduleDto> schList = new ArrayList<ScheduleDto>();
		schList = this.getList(today, page, schList);
		page.today = GrDate.strToDate3(today,"yyyy/MM/dd");
		return schList;
	}
	/**
	 * 前日から一週間前のスケジュール
	 * @param page
	 * @return
	 */
	public List<ScheduleDto> getschedulePrevList(Hmma05802Page page)throws Exception{
		// 一週間前の日付
		String today = GrDate.dateToStr(GrDate.addDate(page.today, -7),"yyyy/MM/dd");
		// スケジュールリスト
		List<ScheduleDto> schList = new ArrayList<ScheduleDto>();
		schList = this.getList(today, page, schList);
		page.today = GrDate.strToDate3(today,"yyyy/MM/dd");
		return schList;
	}
	/**
	 * スケジュール取得メソッド
	 * @param today
	 * @param page
	 * @param schList
	 * @return
	 * @throws Exception
	 */
	public List<ScheduleDto> getList(String today,Hmma05802Page page,List<ScheduleDto> schList)throws Exception{
		// 一週間のスケジュール取得
		for(int i = 0 ;i < 7;i++){
			ScheduleDto dto = new ScheduleDto();
			// 日付セット
			String stday = GrDate.dateToStr(GrDate.addDate(GrDate.strToDate2(today), i), "yyyy/MM/dd");
			// 会社コード・日付・ユーザ名でスケジュール取得
			List<ScheduleDto> list = this.scheduleDao.selectByScheduleMiniList(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(), stday);
			// スケジュールがあれば追加
			if(list != null){
				dto.setScheduleMiniItems(list);
				dto.setScheduleDate(GrDate.strToTimestamp(stday,"yyyy/MM/dd"));
				schList.add(dto);
			}
		}
		return schList;
	}
}
