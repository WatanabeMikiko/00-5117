/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma052;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ScheduleCategoryDao;
import jp.co.groony.hm.dao.ScheduleDao;
import jp.co.groony.hm.dao.ScheduleStartWeekDao;
import jp.co.groony.hm.dao.TodoInfoDao;
import jp.co.groony.hm.dto.DailyReportTaskJsonDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.ScheduleCategoryDto;
import jp.co.groony.hm.dto.ScheduleDto;
import jp.co.groony.hm.dto.TodoInfoDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * スケジュール
 * @author shimajiri
 *
 */
public class Hmma05200Logic extends Hmma052Logic{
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
	 * スケジュールカテゴリーDao
	 */
	public ScheduleCategoryDao scheduleCategoryDao;
	/**
	 * スケジュールDao
	 */
	public ScheduleDao scheduleDao;
	/**
	 * スケジュール最初曜日Dao
	 */
	public ScheduleStartWeekDao scheduleStartWeekDao;
	/**
	 * todoDao
	 */
	public TodoInfoDao todoInfoDao;
	/**
	 * 登録フラグ
	 */
	public boolean insFlg;

	/**
	 *
	 */
	public BigDecimal schUnityCd;
	/**
	 * ユニティーコード
	 */
	public	BigDecimal unityCd;
	/**
	 * 更新フラグ
	 */
	public boolean upFlg;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 年月のみからその月の日付を求める
	 * @param month
	 * @return
	 * @throws Exception
	 */
	public String getEndDate(String month)throws Exception{

		if(month == null){
			return null;
		}
		Date addNextMonth = GrDate.addMonth(GrDate.strToDate2(month + "/01"),1);

		return GrDate.dateToStr(GrDate.addDate(addNextMonth, -1), "yyyy/MM/dd");
	}

	/**
	 * スケジュールカテゴリーの表示フラグを変更し、更新する。(自分カテゴリー)
	 * @param page
	 */
	public void updateCategory(Hmma05200Page page) {
		ScheduleCategoryDto dto =
			this.scheduleCategoryDao.selectByOtherFlg(
					page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(), page.eventCategoryCd,false);
		if(dto.isSchCategoryDispFlg() == true)
			dto.setSchCategoryDispFlg(false);
		else
			dto.setSchCategoryDispFlg(true);
		try{
			this.scheduleCategoryDao.update(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

	}
	/**
	 * スケジュールカテゴリーの表示フラグを変更し、更新する。(他人カテゴリー)
	 * @param page
	 */
	public void updateOtherCategory(Hmma05200Page page) {
		ScheduleCategoryDto dto =
			this.scheduleCategoryDao.selectByOtherFlg(
					page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(), page.eventCategoryCd,true);
		if(dto.isSchCategoryDispFlg() == true)
			dto.setSchCategoryDispFlg(false);
		else
			dto.setSchCategoryDispFlg(true);
		try{
			this.scheduleCategoryDao.update(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

	}
	/**
	 * スケジュールカテゴリーの取得(自分カテゴリー)
	 * @param page
	 * @return
	 */
	public List<ScheduleCategoryDto> getScheduleCategory(Hmma05200Page page){
		List<ScheduleCategoryDto> scheduleCategoryList =
			this.scheduleCategoryDao.selectByUserId(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId());
		return scheduleCategoryList;
	}

	/**
	 * スケジュールカテゴリーの取得(共有カテゴリー)
	 * @param page
	 * @return
	 */
	public List<ScheduleCategoryDto> getSchOtherCategory(Hmma05200Page page){
		List<ScheduleCategoryDto> scheduleCategoryList =
			this.scheduleCategoryDao.selectOtherUserDisp(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId());
		return scheduleCategoryList;
	}

	/**
	 * 曜日コード変更メソッド
	 * @param strWeek
	 * @return
	 */
	public String strWeekNo(String strWeek){

		String str =null;

		if(strWeek.equals("sunday")) {
			str = Integer.toString((Integer.parseInt(HmConst.WEEK_SUNDAY) - 1));
		}
		if(strWeek.equals("monday")) {
			str = Integer.toString((Integer.parseInt(HmConst.WEEK_MONDAY) - 1));
		}
		if(strWeek.equals("tuesday")) {
			str = Integer.toString((Integer.parseInt(HmConst.WEEK_TUESDAY) - 1));
		}
		if(strWeek.equals("wednesday")) {
			str = Integer.toString((Integer.parseInt(HmConst.WEEK_WEDNESDAY) - 1));
		}
		if(strWeek.equals("thursday")) {
			str = Integer.toString((Integer.parseInt(HmConst.WEEK_THURSDAY) - 1));
		}
		if(strWeek.equals("friday")) {
			str = Integer.toString((Integer.parseInt(HmConst.WEEK_FRIDAY) - 1));
		}
		if(strWeek.equals("saturday")) {
			str = Integer.toString((Integer.parseInt(HmConst.WEEK_SATURDAY) - 1));
		}

		return str;
	}

	/**
	 * スケジュール登録
	 * @param text
	 * @param strTime
	 * @param endTime
	 * @param categoryCd
	 */
	public void insertSchedule(Hmma05200Page page){
		page.scheduleListFlg = true;
		List<ScheduleDto> list = new ArrayList<ScheduleDto>();
		ScheduleDto dto = new ScheduleDto();
		int cnt = 0;
		// ループが入ってこなければ繰り返しなし
		if(page.loop == null) page.loop = "0";
		// 登録フラグがtrueならユニティーコードシーケンスを+1
		if(this.insFlg){
			this.unityCd = this.scheduleDao.getNextvalToDoScheduleUnityCdSeq();
		}else{
			this.unityCd = this.schUnityCd;
		}
		// カテゴリーのNULLチェック
		BigDecimal category = null;
		try{
			category = new BigDecimal(page.eventCategory);
		}catch(NullPointerException e){
			throw new SRuntimeException("Eapp1521");
		}
		// 開始日付のエラーチェック
		try{
			GrDate.strToDate2(page.eventStartDate);
		}catch(Exception e ){
			page.eventStartDate = null;
			page.eventEndDate = null;
			final List<String> li = new ArrayList<String>();
			li.add( "開始日付" );
			throw new SRuntimeException("Wapp1522",li.toArray());
		}
		// 終了日付のエラーチェック
		try{
			GrDate.strToDate2(page.eventEndDate);
		}catch(Exception e ){
			page.eventStartDate = null;
			page.eventEndDate = null;
			final List<String> li = new ArrayList<String>();
			li.add( "終了日付" );
			throw new SRuntimeException("Wapp1522",li.toArray());
		}
		// 開始時間エラーチェック
		Time str = GrDate.strToTime(page.eventStart,"H:m");
		if(str == null){
			final List<String> li = new ArrayList<String>();
			li.add( "開始時間" );
			throw new SRuntimeException("Wapp1522",li.toArray());
		}
		// 終了時間エラーチェック
		Time end = GrDate.strToTime(page.eventEnd,"H:m");
		if(end == null){
			final List<String> li = new ArrayList<String>();
			li.add( "終了時間" );
			throw new SRuntimeException("Wapp1522",li.toArray());
		}
		// 会う人区分
		String meetingKbn = null;
		if(page.eventMeetingKokyakuCd != null){
			// 顧客から選択
			meetingKbn = HmConst.MEETING_PERSON_INPUT_KBN_KOKYAKU;
		}
		if(page.eventMeetingPerson != null){
			// フリー入力
			meetingKbn = HmConst.MEETING_PERSON_INPUT_KBN_FREE;
		}
		// 毎日繰り返し（1年分）
		if(page.loop.equals("1")){
			cnt = 365;
			for(int i = 0;i < cnt;i++){
				dto = new ScheduleDto();
				// 相互データ登録区分
				if(page.eventToDoFlg){
					dto.setSchMutualKbn(HmConst.TI_SCH_MUTUAL_KBN_SCHEDULE);
				}else{
					dto.setSchMutualKbn(HmConst.TI_SCH_MUTUAL_KBN_NO);
				}
				// ユニティーコード
				dto.setSchUnityCd(this.unityCd);
				// 会社コード
				dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
				// 販促ユーザコード
				dto.setHaUserId(page.getHansokuUserDto().getHaUserId());
				// スケジュール開始時間
				dto.setSchStartTime(str);
				// スケジュール終了時間
				dto.setSchEndTime(end);
				// スケジュール内容
				dto.setSchText(page.eventTitle);
				// 会う人フリー入力
				dto.setSchMeetingPerson(page.eventMeetingPerson);
				// 会う人コード
				dto.setSchMeetingKokyakuCd(page.eventMeetingKokyakuCd);
				// カテゴリーコード
				dto.setSchCategoryCd(category);
				// 会う人区分
				dto.setSchMeetingPersonKbn(meetingKbn);
				// 行動区分
				dto.setSchActionKbn(page.eventActionKbn);
				// 全日フラグ
				dto.setAllDayFlg(page.allDay);
				// アラート区分
				dto.setSchAlertKbn(page.eventAlertKbn);
				// システム情報
				dto.setSystems(
						page.getHansokuUserDto().getHaUserId(),
						GrDate.getSysTimestamp(),
						page.getHansokuUserDto().getHaUserId(),
						GrDate.getSysTimestamp());
				// スケジュール開始日付
				dto.setSchStartDate(GrDate.addDate(GrDate.strToTimestamp(page.eventStartDate,"yyyy/MM/dd"), i));
				// スケジュール終了日付
				dto.setSchEndDate(GrDate.addDate(GrDate.strToTimestamp(page.eventEndDate,"yyyy/MM/dd"), i));
				// リストに追加
				list.add(dto);
			}
			try{
				this.scheduleDao.insertList(list);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		// 毎週繰り返し（1年分）
		}else if(page.loop.equals("2")){
			cnt = 365 / 7;
			for(int i = 0;i <= cnt;i++){
				dto = new ScheduleDto();
				// 相互データ登録区分
				if(page.eventToDoFlg){
					dto.setSchMutualKbn(HmConst.TI_SCH_MUTUAL_KBN_SCHEDULE);
				}else{
					dto.setSchMutualKbn(HmConst.TI_SCH_MUTUAL_KBN_NO);
				}
				// スケジュール開始日付
				dto.setSchStartDate(GrDate.addDate(GrDate.strToTimestamp(page.eventStartDate,"yyyy/MM/dd"), i * 7));
				// スケジュール終了日付
				dto.setSchEndDate(GrDate.addDate(GrDate.strToTimestamp(page.eventEndDate,"yyyy/MM/dd"), i * 7));
				// ユニティーコード
				dto.setSchUnityCd(this.unityCd);
				// 会社コード
				dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
				// 販促ユーザコード
				dto.setHaUserId(page.getHansokuUserDto().getHaUserId());
				// スケジュール開始時間
				dto.setSchStartTime(str);
				// スケジュール終了時間
				dto.setSchEndTime(end);
				// スケジュール内容
				dto.setSchText(page.eventTitle);
				// 会う人フリー入力
				dto.setSchMeetingPerson(page.eventMeetingPerson);
				// 会う人コード
				dto.setSchMeetingKokyakuCd(page.eventMeetingKokyakuCd);
				// カテゴリーコード
				dto.setSchCategoryCd(category);
				// 行動区分
				dto.setSchActionKbn(page.eventActionKbn);
				// 会う人区分
				dto.setSchMeetingPersonKbn(meetingKbn);
				// 全日フラグ
				dto.setAllDayFlg(page.allDay);
				// アラート区分
				dto.setSchAlertKbn(page.eventAlertKbn);
				// システム情報
				dto.setSystems(
						page.getHansokuUserDto().getHaUserId(),
						GrDate.getSysTimestamp(),
						page.getHansokuUserDto().getHaUserId(),
						GrDate.getSysTimestamp());
				// リストに追加
				list.add(dto);
			}
			try{
				this.scheduleDao.insertList(list);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		// 毎月繰り返し(12か月)
		}else if(page.loop.equals("3")){
			cnt = 12;
			for(int i = 0;i <= cnt;i++){
				dto = new ScheduleDto();

				// 相互データ登録区分
				if(page.eventToDoFlg){
					dto.setSchMutualKbn(HmConst.TI_SCH_MUTUAL_KBN_SCHEDULE);
				}else{
					dto.setSchMutualKbn(HmConst.TI_SCH_MUTUAL_KBN_NO);
				}
				// スケジュール開始日付
				dto.setSchStartDate(GrDate.dateToTimestamp(GrDate.addMonth(GrDate.strToTimestamp(page.eventStartDate,"yyyy/MM/dd"), i )));
				// スケジュール終了日付
				dto.setSchEndDate(GrDate.dateToTimestamp(GrDate.addMonth(GrDate.strToTimestamp(page.eventEndDate,"yyyy/MM/dd"), i )));
				// 会社コード
				dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
				// 販促ユーザコード
				dto.setHaUserId(page.getHansokuUserDto().getHaUserId());
				// スケジュール開始時間
				dto.setSchStartTime(str);
				// スケジュール終了時間
				dto.setSchEndTime(end);
				// スケジュール内容
				dto.setSchText(page.eventTitle);
				// 会う人フリー入力
				dto.setSchMeetingPerson(page.eventMeetingPerson);
				// 会う人コード
				dto.setSchMeetingKokyakuCd(page.eventMeetingKokyakuCd);
				// カテゴリーコード
				dto.setSchCategoryCd(category);
				// ユニティーコード
				dto.setSchUnityCd(this.unityCd);
				// 行動区分
				dto.setSchActionKbn(page.eventActionKbn);
				// アラート区分
				dto.setSchAlertKbn(page.eventAlertKbn);
				// 会う人区分
				dto.setSchMeetingPersonKbn(meetingKbn);
				// 全日フラグ
				dto.setAllDayFlg(page.allDay);
				// システム情報
				dto.setSystems(
						page.getHansokuUserDto().getHaUserId(),
						GrDate.getSysTimestamp(),
						page.getHansokuUserDto().getHaUserId(),
						GrDate.getSysTimestamp());
				// リストに追加
				list.add(dto);
			}
			try{
				this.scheduleDao.insertList(list);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		// 繰り返し毎年（10年分）
		}else if(page.loop.equals("4")){
			cnt = 10;
			for(int i = 0;i < cnt;i++){
				dto = new ScheduleDto();
				// 相互データ登録区分
				if(page.eventToDoFlg){
					dto.setSchMutualKbn(HmConst.TI_SCH_MUTUAL_KBN_SCHEDULE);
				}else{
					dto.setSchMutualKbn(HmConst.TI_SCH_MUTUAL_KBN_NO);
				}
				// スケジュール開始日付
				dto.setSchStartDate(GrDate.dateToTimestamp(GrDate.addMonth(GrDate.strToTimestamp(page.eventStartDate,"yyyy/MM/dd"), i * 12)));
				// スケジュール終了日付
				dto.setSchEndDate(GrDate.dateToTimestamp(GrDate.addMonth(GrDate.strToTimestamp(page.eventEndDate,"yyyy/MM/dd"), i * 12)));
				// 会社コード
				dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
				// 販促ユーザコード
				dto.setHaUserId(page.getHansokuUserDto().getHaUserId());
				// スケジュール開始時間
				dto.setSchStartTime(str);
				// スケジュール終了時間
				dto.setSchEndTime(end);
				// スケジュール内容
				dto.setSchText(page.eventTitle);
				// 会う人フリー入力
				dto.setSchMeetingPerson(page.eventMeetingPerson);
				// 会う人コード
				dto.setSchMeetingKokyakuCd(page.eventMeetingKokyakuCd);
				// ユニティーコード
				dto.setSchUnityCd(this.unityCd);
				// カテゴリーコード
				dto.setSchCategoryCd(category);
				// 行動区分
				dto.setSchActionKbn(page.eventActionKbn);
				// 全日フラグ
				dto.setAllDayFlg(page.allDay);
				// 会う人区分
				dto.setSchMeetingPersonKbn(meetingKbn);
				// アラート区分
				dto.setSchAlertKbn(page.eventAlertKbn);
				// システム情報
				dto.setSystems(
						page.getHansokuUserDto().getHaUserId(),
						GrDate.getSysTimestamp(),
						page.getHansokuUserDto().getHaUserId(),
						GrDate.getSysTimestamp());
				// リストに追加
				list.add(dto);
			}
			try{
				this.scheduleDao.insertList(list);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		// 繰り返しなし
		}else{
			dto = new ScheduleDto();
			// 相互データ登録区分
			if(page.eventToDoFlg){
				dto.setSchMutualKbn(HmConst.TI_SCH_MUTUAL_KBN_SCHEDULE);
			}else{
				dto.setSchMutualKbn(HmConst.TI_SCH_MUTUAL_KBN_NO);
			}
			// ユニティーコード
			dto.setSchUnityCd(this.unityCd);
			// 会社コード
			dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			// 販促ユーザコード
			dto.setHaUserId(page.getHansokuUserDto().getHaUserId());
			// スケジュール開始時間
			dto.setSchStartTime(GrDate.strToTime(page.eventStart,"HH:mm"));
			// スケジュール終了時間
			dto.setSchEndTime(GrDate.strToTime(page.eventEnd,"HH:mm"));
			// スケジュール内容
			dto.setSchText(page.eventTitle);
			// 会う人フリー入力
			dto.setSchMeetingPerson(page.eventMeetingPerson);
			// 会う人コード
			dto.setSchMeetingKokyakuCd(page.eventMeetingKokyakuCd);
			// カテゴリーコード
			dto.setSchCategoryCd(category);

			// 行動区分
			dto.setSchAlertKbn(page.eventAlertKbn);
			// アラート区分
			dto.setSchActionKbn(page.eventActionKbn);
			// 会う人区分
			dto.setSchMeetingPersonKbn(meetingKbn);
			// 全日フラグ
			dto.setAllDayFlg(page.allDay);

			// システム情報
			dto.setSystems(
					page.getHansokuUserDto().getHaUserId(),
					GrDate.getSysTimestamp(),
					page.getHansokuUserDto().getHaUserId(),
					GrDate.getSysTimestamp());
			// スケジュール開始日付
			dto.setSchStartDate(GrDate.strToTimestamp(page.eventStartDate,"yyyy/MM/dd"));
			// スケジュール終了日付
			dto.setSchEndDate(GrDate.strToTimestamp(page.eventEndDate,"yyyy/MM/dd"));
			try{
				this.scheduleDao.insert(dto);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}

		}
		// ユニティーコードを空にする
		page.eventUnityCd = null;
		// ToDo登録フラグ
		if(page.eventToDoFlg){
			newToDo(page);
		}
	}
	/**
	 * スケジュール削除
	 * @param page
	 */
	public void deleteSchedule(Hmma05200Page page){
		// ユニティーコードが入っていたら関連イベントすべて削除
		if(page.eventUnityCd != null){
			try{
				// 関連イベント全て削除
				this.scheduleDao.deleteByUnityCd(page.eventUnityCd, page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId());
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
			// ユニティーコードが入っていなかったら1イベントのみ削除
		}else{
			ScheduleDto dto = new ScheduleDto();
			// スケジュールselect
			dto = scheduleDao.selectById(
					page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(), page.eventId);
			try{
				// 削除
				this.scheduleDao.delete(dto);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}
		page.eventUnityCd = null;
	}
	/**
	 * スケジュール更新
	 * @param page
	 */
	public void updateSchedule(Hmma05200Page page,boolean updFlg)throws Exception{
		this.upFlg = updFlg;
		// 開始日付のエラーチェック
		try{
			GrDate.strToDate2(page.eventStartDate);
		}catch(Exception e ){
			page.eventStartDate = null;
			page.eventEndDate = null;
			final List<String> li = new ArrayList<String>();
			li.add( "開始日付" );
			throw new SRuntimeException("Wapp1522",li.toArray());
		}
		// 終了日付のエラーチェック
		try{
			GrDate.strToDate2(page.eventEndDate);
		}catch(Exception e ){
			page.eventStartDate = null;
			page.eventEndDate = null;
			final List<String> li = new ArrayList<String>();
			li.add( "終了日付" );
			throw new SRuntimeException("Wapp1522",li.toArray());
		}
		// 開始時間のエラーチェック
		try{
			GrDate.strToTime(page.eventStart,"H:m");
		}catch(Exception e){
			final List<String> li = new ArrayList<String>();
			li.add( "開始時間" );
			throw new SRuntimeException("Wapp1522",li.toArray());
		}
		// 終了時間のエラーチェック
		try{
			GrDate.strToTime(page.eventEnd,"H:m");
		}catch(Exception e){
			final List<String> li = new ArrayList<String>();
			li.add( "終了時間" );
			throw new SRuntimeException("Wapp1522",li.toArray());
		}
		// 会う人区分
		String meetingKbn = null;
		if(page.eventMeetingKokyakuCd != null){
			meetingKbn = HmConst.MEETING_PERSON_INPUT_KBN_KOKYAKU;
		}
		if(page.eventMeetingPerson != null){
			meetingKbn = HmConst.MEETING_PERSON_INPUT_KBN_FREE;
		}
		// ユニティーコードが入っていれば関連イベント全て更新
		if(page.eventUnityCd == null){
			ScheduleDto dto = scheduleDao.selectById(
					page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(), page.eventId);
			if(dto != null){
				// スケジュール開始時間
				dto.setSchStartTime(GrDate.strToTime(page.eventStart,"H:m"));
				// スケジュール終了時間
				dto.setSchEndTime(GrDate.strToTime(page.eventEnd,"H:m"));
				// アラート区分
				dto.setSchAlertKbn(page.eventAlertKbn);
				// スケジュール開始日付
				String str = GrDate.dateToStr(GrDate.strToDate3(page.eventStartDate,"yyyy/M/d"),"yyyy/MM/dd");
				dto.setSchStartDate(GrDate.strToTimestamp(str,"yyyy/MM/dd"));
				if(str == null){
					dto.setSchStartDate(GrDate.strToTimestamp(GrDate.getSysDateTimeStr("yyyy/MM/dd"),"yyyy/MM/dd"));
				}
				// スケジュール終了日付
				String end = GrDate.dateToStr(GrDate.strToDate3(page.eventEndDate,"yyyy/M/d"),"yyyy/MM/dd");
				dto.setSchEndDate(GrDate.strToTimestamp(end,"yyyy/MM/dd"));
				if(end == null){
					dto.setSchEndDate(GrDate.strToTimestamp(GrDate.getSysDateTimeStr("yyyy/MM/dd"),"yyyy/MM/dd"));
				}
				// スケジュール内容
				dto.setSchText( page.eventTitle );
				// スケジュールカテゴリーコード
				dto.setSchCategoryCd(new BigDecimal(page.eventCategory));
				// 会う人フリー入力
				dto.setSchMeetingPerson(page.eventMeetingPerson);
				// 会う人コード
				dto.setSchMeetingKokyakuCd(page.eventMeetingKokyakuCd);
				// 会う人区分
				dto.setSchMeetingPersonKbn(meetingKbn);
				// 全日フラグ
				dto.setAllDayFlg(page.allDay);
				// 行動区分
				dto.setSchActionKbn(page.eventActionKbn);
				try{
					// 更新
					this.scheduleDao.update(dto);
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}else{
				// 他人のスケジュールエラー
				throw new SRuntimeException("Wapp1523");
			}
		}else{
			List<ScheduleDto> dtoList = null;
			dtoList = scheduleDao.selectByUnityCd(
					page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(), page.eventUnityCd);
			if(dtoList.size() != 0){
				ScheduleDto scheduleDto = scheduleDao.selectById(
						page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(), page.eventId);
				// 2010/10/05 修正 shimajiri
				Timestamp sDate = scheduleDto.getSchStartDate();
				Timestamp eDate = scheduleDto.getSchEndDate();
				Timestamp sDateTs = GrDate.strToTimestamp(page.eventStartDate, "yyyy/M/d");
				Timestamp eDateTs = GrDate.strToTimestamp(page.eventEndDate, "yyyy/M/d");
				Integer sDay = 0;
				sDay = GrDate.getBetweenDaysTS(sDate, sDateTs);
				if(sDay == -1 ) sDay = GrDate.getBetweenDays(sDate, sDateTs) -1;
				Integer eDay = GrDate.getBetweenDaysTS(eDate, eDateTs);
				if(eDay == -1 ) eDay = GrDate.getBetweenDays(eDate, eDateTs) -1;
				for(ScheduleDto dto:dtoList){
					Timestamp stadate = dto.getSchStartDate();
//					String sDate=GrDate.timestampToStr(stadate,"yyyy/M/"+page.eventStartDate.split("/")[2]);
					stadate = GrDate.addDate(stadate, sDay);

					Timestamp endDate = dto.getSchEndDate();
//					String eDate=GrDate.timestampToStr(endDate,"yyyy/M/"+page.eventEndDate.split("/")[2]);
					endDate = GrDate.addDate(endDate, eDay);

					// スケジュール開始日付
					dto.setSchStartDate(stadate);
					// スケジュール終了日付
					dto.setSchEndDate(endDate);
					// スケジュール開始時間
					dto.setSchStartTime(GrDate.strToTime(page.eventStart,"H:m"));
					// スケジュール終了時間
					dto.setSchEndTime(GrDate.strToTime(page.eventEnd,"H:m"));
					// スケジュール内容
					dto.setSchText( page.eventTitle );
					// スケジュールカテゴリーコード
					dto.setSchCategoryCd(new BigDecimal(page.eventCategory));
					// 会う人フリー入力
					dto.setSchMeetingPerson(page.eventMeetingPerson);
					// 会う人コード
					dto.setSchMeetingKokyakuCd(page.eventMeetingKokyakuCd);
					// 全日フラグ
					dto.setAllDayFlg(page.allDay);
					// アラート区分
					dto.setSchAlertKbn(page.eventAlertKbn);
					// 行動区分
					dto.setSchActionKbn(page.eventActionKbn);
					// 会う人区分
					dto.setSchMeetingPersonKbn(meetingKbn);
					try{
						// リストで一括更新
						this.scheduleDao.update(dto);
					}catch (NotSingleRowUpdatedRuntimeException e){
						//排他エラー
						throw new SRuntimeException("Wapp0001");
					}
				}
			}else{
				// 他人のスケジュールエラー
				throw new SRuntimeException("Wapp1523");
			}
		}
		// ループが設定されたときInsertを実行
		if(page.loop != null){
			// 毎日
			if(page.loop.equals("1")){
				page.eventStartDate =
					GrDate.dateToStr(GrDate.addDate(GrDate.strToDate3(
							page.eventStartDate, "yyyy/MM/dd"),1),"yyyy/MM/dd");
				page.eventEndDate =
					GrDate.dateToStr(GrDate.addDate(GrDate.strToDate3(
							page.eventEndDate, "yyyy/MM/dd"),1),"yyyy/MM/dd");
			}
			// 毎週
			if(page.loop.equals("2")){
				page.eventStartDate =
					GrDate.dateToStr(GrDate.addDate(GrDate.strToDate3(
							page.eventStartDate, "yyyy/MM/dd"),7),"yyyy/MM/dd");
				page.eventEndDate =
					GrDate.dateToStr(GrDate.addDate(GrDate.strToDate3(
							page.eventEndDate, "yyyy/MM/dd"),7),"yyyy/MM/dd");
			}
			// 毎月
			if(page.loop.equals("3")){
				page.eventStartDate =
					GrDate.dateToStr(GrDate.addMonth(GrDate.strToDate3(
							page.eventStartDate, "yyyy/MM/dd"),1),"yyyy/MM/dd");
				page.eventEndDate =
					GrDate.dateToStr(GrDate.addMonth(GrDate.strToDate3(
							page.eventEndDate, "yyyy/MM/dd"),1),"yyyy/MM/dd");
			}
			// 毎年
			if(page.loop.equals("4")){
				page.eventStartDate =
					GrDate.dateToStr(GrDate.addMonth(GrDate.strToDate3(
							page.eventStartDate, "yyyy/MM/dd"),12),"yyyy/MM/dd");
				page.eventEndDate =
					GrDate.dateToStr(GrDate.addMonth(GrDate.strToDate3(
							page.eventEndDate, "yyyy/MM/dd"),12),"yyyy/MM/dd");
			}
			if(!page.loop.equals("0")){
				this.insFlg = false;
				this.schUnityCd = page.eventUnityCd;
				this.insertSchedule(page);
			}
		}
		// ユニティーコード・会う人フリー入力・会う人コードを初期化
		page.eventUnityCd = null;
		page.eventMeetingPerson = null;
		page.eventMeetingKokyakuCd = null;
	}
	/**
	 * カテゴリー取得
	 * @param page
	 * @return
	 */
	public List<FormListDto> getCategoryList(Hmma05200Page page){

		List<FormListDto> list = new ArrayList<FormListDto>();

		List<ScheduleCategoryDto> categoryList = null;

		try{
			categoryList = this.scheduleCategoryDao.selectFormList(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId());
		}catch(NullPointerException e){
		}

		if(categoryList != null){
			for(ScheduleCategoryDto dto:categoryList){
				list.add(new FormListDto(dto.getSchCategoryName(),dto.getSchCategoryCd().toString()));
			}

			return list;
		}else{
			return null;
		}

	}

	/**
	 * todo登録
	 */
	public void newToDo(Hmma05200Page page){

		TodoInfoDto dto = new TodoInfoDto();
		// 会う人区分
		String meetingKbn = null;
		if(page.eventMeetingKokyakuCd != null){
			meetingKbn = HmConst.MEETING_PERSON_INPUT_KBN_KOKYAKU;
		}
		if(page.eventMeetingPerson != null){
			meetingKbn = HmConst.MEETING_PERSON_INPUT_KBN_FREE;
		}

		// 会社コード
		dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		// 販促ユーザID
		dto.setHaUserId(page.getHansokuUserDto().getHaUserId());
//		dto.setTiStartTime(GrDate.strToTime(page.eventStart,"HH:mm"));
//		dto.setTiEndTime(GrDate.strToTime(page.eventEnd,"HH:mm"));
		// 内容
		if(page.eventTitle==null){
			dto.setTiText("");
		}else{
			dto.setTiText(page.eventTitle);
		}
		//
		Timestamp date = GrDate.strToTimestamp(page.eventStartDate,"yyyy/MM/dd");
		// ユニティーコード
		dto.setTiUnityCd(this.unityCd);
		// 登録ユーザ
		dto.setRegUser(page.getHansokuUserDto().getHaUserId());
		// 更新日付
		dto.setTimestamp(GrDate.getSysTimestamp());
		// 更新ユーザ
		dto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		// 登録日付
		dto.setRegDate(GrDate.getSysTimestamp());
		// ToDo日付
		dto.setTiDate(date);
		//
		dto.setTiMutualKbn(HmConst.TI_SCH_MUTUAL_KBN_SCHEDULE);
		// 表示NO
		int maxDisporder =
			this.todoInfoDao.selectMaxDispOrderByHaUserIdOnTargetDate(
					page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(), date );
		dto.setTiDispOrder( maxDisporder + 1 );
		// 持ち越しフラグ
		dto.setTiTakeoverFlg( false );
		// カテゴリーコード変換
		BigDecimal cateCd = new BigDecimal(page.eventCategory);
		// カテゴリー抽出
		ScheduleCategoryDto categoryDto =
			this.scheduleCategoryDao.selectByOtherFlg(
					page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(), cateCd, false);
		String opKbn = categoryDto.getSchCategoryOpenKbn();
		// 公開区分
		dto.setTiOpenKbn(opKbn);
		// 会う人フリー入力
		dto.setTiMeetingPerson(page.eventMeetingPerson);
		// 会う人顧客コード
		dto.setTiMeetingKokyakuCd(page.eventMeetingKokyakuCd);
		// 会う人区分
		dto.setTiMeetingPersonKbn(meetingKbn);
		// 登録
		try{
			this.todoInfoDao.insert(dto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}
	}

	/**
	 * スケジュール抽出(カレンダー用)
	 * @param page
	 * @return
	 * @throws Exception
	 */
	public List<ScheduleDto> selectSchedule(Hmma05200Page page)throws Exception{
		// eventStartDateがNULL以外のとき
		if(page.eventStartDate != null){
			// 週の開始曜日
			Integer mum =
				Integer.parseInt(GrDate.getDayOfWeekNumber(GrDate.strToDate3(page.eventStartDate,"yyyy/M/d"))) - (1 + Integer.parseInt(page.sswStartWeek));
			//
			String date = GrDate.dateToStr(GrDate.addDate(GrDate.strToDate2(page.eventStartDate), -mum),"yyyy/MM/dd");
			// 開始日付までの日数取得
			Integer days = GrDate.getBetweenDaysTS( GrDate.strToTimestamp(date, "yyyy/M/d") , GrDate.getSysTimestamp());
			// 今日より検索開始日付が前なら(-)に変換
			if(GrDate.strToTimestamp(date, "yyyy/M/d").compareTo(GrDate.getSysTimestamp()) < 0){
				days = -days;
			}
			//
			if(page.daysCnt==null){
				//
				Integer sho = null;
				// 表示が月のとき
				if(page.changeCalendar.equals("month")) {
					// 日付から年と日を除去
					Integer month = Integer.parseInt( GrDate.getSysDateTimeStr( "MM" ) );
					// 開始月を数値で取得
					Integer bet =
						Integer.parseInt(
								GrDate.dateToStr( GrDate.strToDate2(
										page.eventStartDate != null ? page.eventStartDate : GrDate.getSysDateTimeStr( "yyyy/MM/dd" ) ),"MM" ) );
					// 今月から開始月を引き算
					sho = month - bet;
					// 表示が週のとき
				}else if(page.changeCalendar.equals("agendaWeek")){
					sho = days / 7;
					// 表示が日のとき
				}else if(page.changeCalendar.equals("agendaDay")){
					sho = days;
				}
				//
				page.daysCnt =sho.toString();
			}
			//
			page.listSelected = true;
		}else{
			// 週の開始日までの日数
			Integer weekHeadDays=Integer.parseInt(page.sswStartWeek) - (Integer.parseInt(GrDate.getDayOfWeekNumber(GrDate.getSysDate())) - 1);
			// 週の開始日取得
			Date date = GrDate.addDate(GrDate.getSysDate(), weekHeadDays);
			// スケジュール検索日付取得
			// 表示が月のとき今月初日
			if(page.changeCalendar.equals("month"))	page.eventStartDate = GrDate.getSysDateTimeStr("yyyy/MM/01");
			// 表示が週のとき今週初日
			else if(page.changeCalendar.equals("agendaWeek")) page.eventStartDate = GrDate.dateToStr(date, "yyyy/MM/dd");
			// 表示が日のとき今日
			else if(page.changeCalendar.equals("agendaDay")) page.eventStartDate = GrDate.getSysDateTimeStr("yyyy/MM/dd");
		}
		// 表示カレンダーが月のとき
		if(page.changeCalendar.equals("month")){
			// スケジュール取得開始日付
			page.eventStartDate = GrDate.dateToStr(GrDate.strToDate3(page.eventStartDate, "yyyy/MM/dd"),"yyyy/MM/01");
			// スケジュール取得終了日付
			page.eventEndDate = GrDate.dateToStr(GrDate.addDate(GrDate.addMonth(GrDate.strToDate3(page.eventStartDate, "yyyy/MM/dd"), 1), - 1),"yyyy/MM/dd");
			// 表示カレンダーが週のとき
		}else if(page.changeCalendar.equals("agendaWeek")){
			// 更新フラグ
			if( true == this.upFlg ){
				// 週の開始日付までの日数
				Integer num = this.weekHead(Integer.parseInt(GrDate.getDayOfWeekNumber(GrDate.strToDate2(page.eventStartDate) ) ) - 1, Integer.parseInt(page.sswStartWeek) );
				if( num == 7 ) num = 0;
				// スケジュール取得開始日付
				page.eventStartDate = GrDate.dateToStr(GrDate.addDate(GrDate.strToDate2(page.eventStartDate), -num),"yyyy/MM/dd");
				// スケジュール取得終了日付
				page.eventEndDate = GrDate.dateToStr(GrDate.addDate(GrDate.strToDate2(page.eventStartDate),6),"yyyy/MM/dd");
			}else{
				// スケジュール取得開始日付
				page.eventStartDate = GrDate.dateToStr(GrDate.strToDate2(page.eventStartDate),"yyyy/MM/dd");
				// スケジュール取得終了日付
				page.eventEndDate = GrDate.dateToStr(GrDate.addDate(GrDate.strToDate2(page.eventStartDate),6),"yyyy/MM/dd");
			}
			// 表示カレンダーが日にちのとき
		}else if(page.changeCalendar.equals("agendaDay")){
			// スケジュール取得開始日付
			page.eventStartDate = GrDate.dateToStr(GrDate.strToDate2(page.eventStartDate),"yyyy/MM/dd");
			page.eventEndDate = null;
		}
		// 自分のスケジュール取得
		List<ScheduleDto> list =
			this.scheduleDao.selectByScheduleCalendar(
					page.getHansokuUserDto().getCompanyCd(),
					page.getHansokuUserDto().getHaUserId(),
					page.eventStartDate,
					page.eventEndDate);
		// カテゴリーコードリスト
		List<BigDecimal> cateList = new ArrayList<BigDecimal>();
		// カテゴリーコード
		BigDecimal[] categoryList = null;
		// 共有カテゴリーリストがあるとき
		if(page.schOtherCategoryItems.size() != 0){
			// カテゴリーコードリスト作成
			for(ScheduleCategoryDto dto:page.schOtherCategoryItems){
				// リストに追加
				cateList.add(dto.getSchOtherCategoryCd());
			}
			// カテゴリーリストをBigDecimalの配列に変換
			categoryList= (BigDecimal[])cateList.toArray(new BigDecimal[0]);
			// 他人のスケジュール取得
			List<ScheduleDto> schList =
				this.scheduleDao.selectOtherUserScheduleList(
						page.getHansokuUserDto().getCompanyCd(),
						page.getHansokuUserDto().getHaUserId(),
						page.eventStartDate,
						page.eventEndDate,
						categoryList);
			// スケジュールに他人の表示スケジュールを追加
			for(ScheduleDto dto:schList){
				//
				list.add(dto);
			}
		}
		return list;
	}

	/**
	 * スケジュール抽出（一覧用）
	 * @param page
	 * @param selectDate
	 * @return
	 * @throws Exception
	 */
	public List<ScheduleDto> getScheduleList(Hmma05200Page page,String selectDate)throws Exception{
		String month = GrDate.dateToStr(GrDate.addMonth(GrDate.strToDate2(selectDate),1),"yyyy/MM/dd");
		List<ScheduleDto> list = this.scheduleDao.selectByScheduleList(
				page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(),selectDate,month);
		return list;
	}
	/**
	 * 時間リストデータ取得(JSON形式)
	 * @return
	 */
	public DailyReportTaskJsonDto getDailyReportTaskJson( final Hmma05200Page page ) {

		DailyReportTaskJsonDto dailyReportTaskJsonDto = new DailyReportTaskJsonDto();

		// 時間入力用リスト取得
		List<FormListDto> drtTaskTimeHourInputList =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_SEND_HOUR_CD );
		drtTaskTimeHourInputList.add( 0, new FormListDto( TIME_INPUT_LIST_FIRST_DISP, TIME_INPUT_LIST_FIRST_DISP ) );
		dailyReportTaskJsonDto.setDrtTaskTimeHourInputList( drtTaskTimeHourInputList );
		List<FormListDto> drtTaskTimeMinuteInputList =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_15_MINUTE_INTERVAL );
		drtTaskTimeMinuteInputList.add( 0, new FormListDto( TIME_INPUT_LIST_FIRST_DISP, TIME_INPUT_LIST_FIRST_DISP ) );
		dailyReportTaskJsonDto.setDrtTaskTimeMinuteInputList( drtTaskTimeMinuteInputList );

		return dailyReportTaskJsonDto;
	}
	/**
	 * 週の最初の日付を検索
	 * @param todayWeekNo
	 * @param headWeekNo
	 * @return
	 */
	public Integer weekHead(Integer todayWeekNo,Integer headWeekNo){
		Integer headWeek = 7;

		if(todayWeekNo < headWeekNo){
			headWeek = headWeekNo - todayWeekNo + 5;
		}
		if(todayWeekNo > headWeekNo){
			headWeek = todayWeekNo - headWeekNo;
		}

		return headWeek;
	}


	/**
	 * ajax更新
	 * @author shimajiri;2010/05/24
	 * @param page
	 */
	public void updMoveSchedule(Hmma05200Page page){
		ScheduleDto dto = null;

		dto = scheduleDao.selectById(
				page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(), page.eventId);
		if(dto != null){

			dto.setSchStartTime(GrDate.strToTime(page.eventStart,"HH:mm"));
			dto.setSchEndTime(GrDate.strToTime(page.eventEnd,"HH:mm"));
			dto.setSchStartDate(GrDate.strToTimestamp(page.eventStartDate,"yyyy/M/d"));
			dto.setSchEndDate(GrDate.strToTimestamp(page.eventEndDate,"yyyy/M/d"));
			dto.setAllDayFlg(page.allDay);

			try{
				this.scheduleDao.update(dto);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}
	}

	/**
	 * 関連スケジュール個数でループ回数算出
	 * @author shimajiri;2010/10/06
	 * @param companyCd
	 * @param unityCd
	 * @return
	 */
	public String selectLoopSchedule(Integer companyCd,BigDecimal unityCd){

		Integer cnt = this.scheduleDao.selectLoopSchedule(companyCd, unityCd);
		String res = null;

		if(cnt == 1){
			res = "0";
		}else if(cnt == 365){
			res = "1";
		}else if(cnt == 13){
			res = "3";
		}else if(cnt == 10){
			res = "4";
		}else{
			res = "2";
		}

		return res;
	}

}

