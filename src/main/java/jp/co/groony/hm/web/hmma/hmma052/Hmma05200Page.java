/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma052;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DailyReportTaskJsonDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.ScheduleCategoryDto;
import jp.co.groony.hm.dto.ScheduleDto;
import jp.co.groony.hm.dto.ScheduleStartWeekDto;
import jp.co.groony.hm.dto.TodoInfoDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * スケジュールTop
 * @author shimajiri
 *
 */
public class Hmma05200Page extends Hmma052Page {
	/*---------------------------------------*/
	/*-画面入力項目							-*/
	/*---------------------------------------*/
	/**
	 * 選択可能最終日('M/d/yyyy')
	 */
	@PageScope
	public String selMaxDate;
	/**
	 * 基準日セレクト日付('M/d/yyyy')
	 * yuiカレンダーselect日付
	 */
	@SubapplicationScope
	public String selDate;
	/**
	 * 基準日セレクト月('M/yyyy')
	 * yuiカレンダー表示月
	 */
	@SubapplicationScope
	public String selMonth;

	/**
	 * カレンダー選択した事を示すフラグ
	 */
	@PageScope
	public boolean calendarSelected;

	/**
	 * 選択日付
	 */
	@SubapplicationScope
	public String today;
	/**
	 * 検索条件をリスト内から選択した事を示すフラグ
	 */
	@SubapplicationScope
	public boolean listSelected;

	/**
	 * 基準日
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date kijyunDate;

	/**
	 * 今日から何日・何週・何カ月、前・先
	 * 前なら数値に符号(-)が付く
	 * 例：日→今日が4/1で表示が5/9なら38
	 * 　　月→今日が4/1で表示が3月なら-1
	 * 　　週→今日が4/1で表示が4/12～4/18なら2
	 */
	@SubapplicationScope
	public String daysCnt;

	/*---------------------------------------*/
	/*-画面表示項目							-*/
	/*---------------------------------------*/
	/**
	 * 予定
	 */
	@SubapplicationScope
	public String schText;

	/**
	 * スケジュール開始時間
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH:mm")
	public String schStartTime;
	/**
	 * スケジュール終了時間
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm:ss")
	public Timestamp schEndTime;
	/*---------------------------------------*/
	/*-マイカレンダー						-*/
	/*---------------------------------------*/
	/**
	 * スケジュールカテゴリーリスト
	 */
	@SubapplicationScope
	public List<ScheduleCategoryDto> scheduleCategoryItems;
	/**
	 * スケジュールカテゴリーインデックス
	 */
	@SubapplicationScope
	public int scheduleCategoryIndex;

	/**
	 * スケジュールカテゴリー名
	 */
	@SubapplicationScope
	public String schCategoryNameLimitCut;

	/**
	 * スケジュールカテゴリーコード
	 */
	@SubapplicationScope
	public BigDecimal schCategoryCd;

	/*---------------------------------------*/
	/*-共有カレンダー						-*/
	/*---------------------------------------*/
	/**
	 * スケジュールカテゴリーリスト
	 */
	@SubapplicationScope
	public List<ScheduleCategoryDto> schOtherCategoryItems;
	/**
	 * スケジュールカテゴリーインデックス
	 */
	@SubapplicationScope
	public int schOtherCategoryIndex;

	/**
	 *
	 * @author shimajiri;2010/10/04
	 */
	public String haUserId;
	/**
	 * スケジュールカテゴリー名
	 */
	@SubapplicationScope
	public String schOtherCategoryName;

	/**
	 * スケジュールカテゴリーコード
	 */
	@SubapplicationScope
	public BigDecimal schOtherCategoryCd;
	/*---------------------------------------*/
	/*-カレンダー表示用(予定リスト用)		-*/
	/*---------------------------------------*/
	/**
	 * スケジュールリスト
	 */
	@SubapplicationScope
	public List<ScheduleDto> scheduleItems;
	/**
	 * スケジュールインデックス
	 */
	@SubapplicationScope
	public int scheduleIndex;
	/**
	 * ビジュアル⇔予定リスト表示変更フラグ
	 */
	@SubapplicationScope
	public boolean scheduleListFlg;
	/**
	 * カテゴリー名
	 */
	public String categoryName;
	/**
	 * 予定内容
	 */
	public String scheduleText;
	/**
	 * 日付
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp scheduleDate;
	/**
	 * 会う人
	 */
	@PageScope
	public String meetingPerson;

	/*---------------------------------------*/
	/*-カレンダー表示用(ビジュアル用)		-*/
	/*---------------------------------------*/
	/**
	 * スケジュールリスト
	 */
	@PageScope
	public List<ScheduleDto> resItems;
	/**
	 * スケジュールインデックス
	 */
	@PageScope
	public int resIndex;
	/**
	 * スケジュール開始時間
	 */
	@PageScope
	public String schStartTimeStr;
	/**
	 * スケジュール終了時間
	 */
	@PageScope
	public String schEndTimeStr;
	/**
	 * スケジュール表示フラグ
	 */
	@PageScope
	public boolean schCategoryDispFlg;
	/**
	 * 表示判定
	 */
	@PageScope
	public String schCategoryDisp;
	/**
	 * スケジュール数
	 */
	@PageScope
	public Integer listCount;
	/**
	 * 最初の曜日(週)
	 */
	@PageScope
	public String sswStartWeek;
	/**
	 * スケジュールコード
	 */
	@PageScope
	public BigDecimal schScheduleCd;
	/**
	 * スケジュールカラー
	 */
	@PageScope
	public String schCategoryColor;
	/**
	 * 日付(スケジュール開始)
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp schStartDate;
	/**
	 * 日付(スケジュール終了)
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp schEndDate;
	/**
	 * カテゴリー
	 */
	@PageScope
	public Integer categoryCd;

	/**
	 * アラート通知区分
	 */
	public boolean schAlertKbn;
	/**
	 * 行動区分
	 */
	public String schActionKbn;

	/**
	 * 会う人コード
	 */
	public Integer schMeetingKokyakuCd;
	/**
	 * 会う人
	 */
	public String schMeetingPerson;
	/**
	 * 顧客名
	 */
	public String kyaName;
	/**
	 * 関連するスケジュール情報を識別するコード
	 */
	public BigDecimal schUnityCd;

	/**
	 * 全日指定フラグ
	 */
	public boolean allDayFlg;
	/**
	 * 他人フラグ
	 */
	public boolean otherUserFlg;
	/*---------------------------------------*/
	/*-todoリスト							-*/
	/*---------------------------------------*/
	/**
	 * todoリスト
	 */
	@SubapplicationScope
	public List<TodoInfoDto> todoInfoItems;
	/**
	 * todoインデックス
	 */
	@SubapplicationScope
	public int todoInfoIndex;
	/**
	 * todo日付
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp tiDate;
	/**
	 * todo内容（30文字まで表示）
	 */
	@SubapplicationScope
	public String tiTextLimitcut;
	/*---------------------------------------*/
	/*-ダイアログ(登録・変更)				-*/
	/*---------------------------------------*/
	/**
	 * 開始時刻リスト
	 */
	public List<FormListDto> schStaHourInputItems;
	/**
	 * 開始時刻（登録・変更）
	 */
	@Required(target="doUpdateSchedule,doInsertSchedule")
	public String schStaHourInput;
	/**
	 * 開始分刻リスト
	 */
	public List<FormListDto> schStaMinuteInputItems;
	/**
	 * 開始分刻（登録・変更）
	 */
	@Required(target="doUpdateSchedule,doInsertSchedule")
	public String schStaMinuteInput;

	/**
	 * 終了時刻リスト
	 */
	public List<FormListDto> schEndHourInputItems;
	/**
	 * 終了時刻(登録・変更)
	 */
	@Required(target="doUpdateSchedule,doInsertSchedule")
	public String schEndHourInput;
	/**
	 * 終了分刻リスト
	 */
	public List<FormListDto> schEndMinuteInputItems;
	/**
	 * 終了分刻（登録・変更）
	 */
	@Required(target="doUpdateSchedule,doInsertSchedule")
	public String schEndMinuteInput;

	/**
	 * カテゴリーリスト(登録・変更)
	 */
	public List<FormListDto> categoryItems;
	/**
	 * カテゴリー名(登録・変更)
	 */
	@Required(target="doUpdateSchedule,doInsertSchedule")
	public String category;
	/**
	 * 行動区分リスト
	 */
	public List<FormListDto> actionKbnItems;
	/**
	 * 行動区分
	 */
	public String actionKbn;
	/**
	 * 行動区分リスト
	 */
	public List<FormListDto> loopKbnItems;
	/**
	 * 行動区分
	 */
	public String loopKbn;
	/**
	 * 繰り返し
	 */
	public String loop;

	/**
	 * イベント内容
	 */
	@Length(maximum=2000 ,target="doUpdateSchedule,doInsertSchedule")
	public String title;
	/**
	 * 会う人入力区分
	 */
	@PageScope
	public String schMeetingKbnInput;

	/**
	 * 会う人入力区分
	 */
	@PageScope
	public List<FormListDto> schMeetingKbnInputItems;

	/**
	 * 会う人 フリー入力ワード
	 */
	@PageScope
	@Length(maximum=100,target="doUpdateSchedule,doInsertSchedule")
	public String schMeetingPersonInput;
	/**
	 * 会う顧客コード
	 */
	public Integer schMeetingKokyakuSelectCd;

	/**
	 * 全日指定フラグ
	 */
	public boolean allDay;
	/*---------------------------------------*/
	/*-DB更新用								-*/
	/*---------------------------------------*/
	/**
	 * スケジュールID（削除・更新用）
	 */
	@PageScope
	public BigDecimal eventId;
	/**
	 * スケジュール開始日付
	 */
	@SubapplicationScope
	public String eventStartDate;
	/**
	 * スケジュール開始日付
	 */
	@PageScope
	public String eventEndDate;
	/**
	 * スケジュール開始時間
	 */
	@PageScope
	public String eventStart;
	/**
	 * スケジュール終了時間
	 */
	@PageScope
	public String eventEnd;
	/**
	 * スケジュール本文
	 */
	@PageScope
	@Length(maximum=2000 ,target="doUpdateSchedule,doInsertSchedule")
	public String eventTitle;
	/**
	 * スケジュールカテゴリー
	 */
	@PageScope
	public Integer eventCategory;

	/**
	 * スケジュールカテゴリーコード
	 * 	(カテゴリーテーブル変更用)
	 */
	public BigDecimal eventCategoryCd;
	/**
	 * スケジュール会う顧客コード
	 */
	@PageScope
	public Integer eventMeetingKokyakuCd;
	/**
	 * スケジュール会う人フリーワード
	 */
	@PageScope
	@Length(maximum=100,target="doUpdateSchedule,doInsertSchedule")
	public String eventMeetingPerson;
	/**
	 * スケジュールアラート
	 */
	@PageScope
	public boolean eventAlertKbn;
	/**
	 * スケジュール行動区分
	 */
	@PageScope
	public String eventActionKbn;
	/**
	 * 関連するスケジュール情報を識別するコード
	 */
	@PageScope
	public BigDecimal eventUnityCd;

	/**
	 * ToDoテーブル登録フラグ
	 */
	@PageScope
	public boolean eventToDoFlg;

	/**
	 * スケジュールカテゴリーコード
	 */
	@SubapplicationScope
	public BigDecimal scheduleCategoryCd;

	/**
	 * 繰り返し区分変更フラグ
	 * @author shimajiri;2010/10/06
	 */
	public boolean loopChangeFlg;
	/*---------------------------------------*/
	/* 画面メンバ							 */
	/*---------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma052_hmma05200";

	/**
	 * 画面ロジック
	 */
	@PageScope
	public Hmma05200Logic hmma05200Logic;

	/*---------------------------------------*/
	/*-メソッド								-*/
	/*---------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		//基準日初期値セット
		if( null == this.kijyunDate )this.kijyunDate = GrDate.getSysDate();

		this.scheduleListFlg = true;

		this.eventId = new BigDecimal(0);

		this.changeCalendar = this.changeCalendar == null ? "month" : this.changeCalendar ;

		return null;
	}


	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		//レイアウト情報設定
		this.setInfoForLayout();
//		//権限設定
//		this.setAuthority();
		//初期化処理
		this.format();

		return null;
	}

	/**
	 * カテゴリー別表示変更(マイカレンダー)
	 * @return
	 * @throws Exception
	 */
	public Class doChangeCategory()throws Exception{

		this.eventCategoryCd = this.scheduleCategoryItems.get(this.scheduleCategoryIndex).getSchCategoryCd();

		this.hmma05200Logic.updateCategory(this);
		// 別の月で登録しても表示はそのまま
		Date date = GrDate.strToDate3(this.selDate, "M/d/yyyy");
		this.eventStartDate = GrDate.dateToStr(date, "yyyy/MM/dd");
		return null;
	}
	/**
	 * カテゴリー別表示変更(共有カレンダー)
	 * @return
	 */
	public Class doChangeOtherCategory()throws Exception{

		this.eventCategoryCd = this.schOtherCategoryItems.get(this.schOtherCategoryIndex).getSchOtherCategoryCd();

		this.hmma05200Logic.updateOtherCategory(this);
		// 別の月で登録しても表示はそのまま
		Date date = GrDate.strToDate3(this.selDate, "M/d/yyyy");
		this.eventStartDate = GrDate.dateToStr(date, "yyyy/MM/dd");

		return null;
	}
	/**
	 * カレンダーを表示
	 * @return
	 */
	public Class doScheduleCalendar(){
		this.scheduleListFlg = true;
		return null;
	}
	/**
	 * スケジュール一覧を表示
	 * @return
	 */
	public Class doScheduleList(){
		this.scheduleListFlg = false;
		return null;
	}

	/**
	 * 初期化処理
	 * @throws Exception
	 */
	public void format() throws Exception{
		// スケジュールの開始曜日抽出
		ScheduleStartWeekDto scheduleStartWeekDto =
			this.hmma05200Logic.scheduleStartWeekDao.selectById(
					this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId());
		if(scheduleStartWeekDto != null){
			this.sswStartWeek =
				this.hmma05200Logic.strWeekNo(scheduleStartWeekDto.getSswStartWeek());
		}else{
			this.sswStartWeek = "0";
		}
		// マイカレンダー(スケジュールカテゴリー)リスト
		this.scheduleCategoryItems = this.hmma05200Logic.getScheduleCategory(this);
		// 共有カレンダー(スケジュールカテゴリー)リスト
		this.schOtherCategoryItems = this.hmma05200Logic.getSchOtherCategory(this);
		// カレンダークリック時、カレンダーの日付を文字列にする
		String selectDate =
			(GrStr.isBlank(today) ?
					GrDate.getSysDateTimeStr("yyyy/MM/dd"):today.replace(",", "/"));
		selectDate = GrDate.timestampToStr(GrDate.strToTimestamp(selectDate,"yyyy/M/dd"),"yyyy/MM/dd");
		// todayの変換に失敗したとき、現在の日付を入力
		if(selectDate == null){
			selectDate = GrDate.getSysDateTimeStr("yyyy/MM/dd");
		}
		// カレンダーの基準日付をセット
		this.kijyunDate = GrDate.strToDate2(selectDate);
		// スケジュールカレンダーの値取得(表示する分だけ)
		this.resItems = this.hmma05200Logic.selectSchedule(this);
		// スケジュールの数を求める
		this.listCount = this.resItems.size();
		// 1か月分のスケジュールを抽出する（リスト表示）
		this.scheduleItems = this.hmma05200Logic.getScheduleList(this, selectDate);

		if(this.scheduleItems.size()==0){
			this.scheduleItems.add(new ScheduleDto());
		}
		// ダイアログ用カテゴリーリスト
		this.categoryItems = this.hmma05200Logic.getCategoryList(this);
		// ダイアログ用行動区分リストの生成
		this.actionKbnItems =
			this.hmCommonLogic.getFormList(this.getHansokuUserDto().getCompanyCd(), HmConst.CHCD_ACTION_KBN);
		// ダイアログ用繰り返し区分リストの生成
		this.loopKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_LOOP_KBN);
		// 会う人
		this.schMeetingKbnInputItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MEETING_PERSON_INPUT_KBN );
		// 時間入力用リスト取得
		this.schStaHourInputItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_SEND_HOUR_CD );
		this.schStaHourInputItems.add( 0, new FormListDto( "--", "--" ) );
		this.schStaMinuteInputItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_15_MINUTE_INTERVAL );
		this.schStaMinuteInputItems.add( 0, new FormListDto( "--", "--" ) );
		this.schEndHourInputItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_SEND_HOUR_CD );
		this.schEndHourInputItems.add( 0, new FormListDto( "--", "--" ) );
		this.schEndMinuteInputItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_15_MINUTE_INTERVAL );
		this.schEndMinuteInputItems.add( 0, new FormListDto( "--", "--" ) );

		if(this.scheduleListFlg){

			// ToDoリスト抽出
			this.todoInfoItems =
				this.hmma05200Logic.todoInfoDao.selectByHaUser(
						this.getHansokuUserDto().getCompanyCd(),
						this.getHansokuUserDto().getHaUserId(),
						GrDate.dateToStr(GrDate.strToDate2(this.eventStartDate), "yyyy/MM"));
		}else{
			// ToDoリスト抽出
			this.todoInfoItems =
				this.hmma05200Logic.todoInfoDao.selectByHaUser(
						this.getHansokuUserDto().getCompanyCd(),
						this.getHansokuUserDto().getHaUserId(),
						GrDate.dateToStr(GrDate.strToDate2(selectDate), "yyyy/MM"));
		}
		//カレンダー表示セット
		if(this.scheduleListFlg)this.calendarSet(this.eventStartDate);
		else this.calendarSet(GrDate.dateToStr(this.kijyunDate, "yyyy/MM/dd"));
		this.hmma05200Logic.upFlg = false;
	}

	/**
	 * カレンダー日付セット
	 */
	private void calendarSet(String selectDate)throws Exception{
		Date date = GrDate.strToDate2(selectDate);
		//カレンダー選択日（基準日）
		this.selDate = GrDate.dateToStr(date, "M/d/yyyy");
		//カレンダー選択月（基準日）
		this.selMonth = GrDate.dateToStr(date, "M/yyyy");
	}

	/**
	 * submitでスケジュール更新
	 */
	public Class doUpdateSchedule()throws Exception{
		if(this.loopChangeFlg){
			// 繰り返しが変更された
			this.hmma05200Logic.deleteSchedule(this);
			this.hmma05200Logic.insFlg = true;
			this.hmma05200Logic.insertSchedule(this);
		}else{
			// 繰り返しの変更がなかった
			this.hmma05200Logic.updateSchedule(this ,true);
		}
		// 別の月で登録しても表示はそのまま
		Date date = GrDate.strToDate3(this.selDate, "M/d/yyyy");
		this.eventStartDate = GrDate.dateToStr(date, "yyyy/MM/dd");
		// selectで使用するためnull代入
		this.eventEndDate = null;
		return null;
	}
	/**
	 * submitでスケジュール削除
	 */
	public Class doDeleteSchedule()throws Exception{
		this.hmma05200Logic.deleteSchedule(this);
		// 別の月で登録しても表示はそのまま
		Date date = GrDate.strToDate3(this.selDate, "M/d/yyyy");
		this.eventStartDate = GrDate.dateToStr(date, "yyyy/MM/dd");
		// selectで使用するためnull代入
		this.eventEndDate = null;
		return null;
	}
	/**
	 * submitでスケジュール登録
	 */
	public Class doInsertSchedule()throws Exception{
		this.hmma05200Logic.insFlg = true;
		this.hmma05200Logic.insertSchedule(this);
		// 別の月で登録しても表示はそのまま
		Date date = GrDate.strToDate3(this.selDate, "M/d/yyyy");
		this.eventStartDate = GrDate.dateToStr(date, "yyyy/MM/dd");
		// selectで使用するためnull代入
		this.eventEndDate = null;
		return null;
	}

	/**
	 * submitでスケジュール再読み込み
	 * 次・前・今日クリック時
	 */
	public Class doRelodeSchedule() throws Exception{
		//
		int days = 0;
		//
		try {
			days = Integer.parseInt(this.daysCnt);
		} catch (Exception e) {
			days = 0;
		}
		// 月表示のとき
		if(this.changeCalendar.equals("month")){
			String month = GrDate.dateToStr(GrDate.addMonth(GrDate.getSysDate(), days),"yyyy/MM/01");
			this.eventStartDate = GrDate.dateToStr(GrDate.strToDate2(month),"yyyy/MM/dd");
		}
		// 週表示のとき
		if(this.changeCalendar.equals("agendaWeek")){
			Integer weekCd =
				Integer.parseInt(this.sswStartWeek) + 1 -
				Integer.parseInt( GrDate.getDayOfWeekNumber(GrDate.getSysDate()))
				+ 7 * days;

			this.eventStartDate = GrDate.timestampToStr(GrDate.addDate(GrDate.getSysTimestamp(),weekCd),"yyyy/MM/dd");
		}
		// 日表示のとき
		if(this.changeCalendar.equals("agendaDay")){
			this.eventStartDate = GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(),days),"yyyy/MM/dd");
		}

		return null;
	}

	/**
	 * submitでスケジュール再読み込み
	 * 月・週・日クリック時
	 */
	public Class doRelodeScheduleChangeCal() throws Exception{
		//
		int days = 0;
		//
		try {
			days = Integer.parseInt(this.daysCnt);
		} catch (Exception e) {
			days = 0;
		}
		// 月表示のとき
		if(this.changeCalendar.equals("month")){
			String[] strs = this.eventStartDate.split("/");
			this.eventStartDate = strs[0] + "/" + strs[1] + "/01";
			int da = Integer.parseInt(strs[1]) - Integer.parseInt(GrDate.getSysDateTimeStr("MM"));
			int ya = Integer.parseInt(strs[0]) - Integer.parseInt(GrDate.getSysDateTimeStr("yyyy"));
			this.daysCnt = String.valueOf(da + ya * 12);
		}
		// 週表示のとき
		if(this.changeCalendar.equals("agendaWeek")){
			Integer weekCd =
				Integer.parseInt(this.sswStartWeek) + 1 -
				Integer.parseInt( GrDate.getDayOfWeekNumber(GrDate.strToDate2(this.eventStartDate)))
				+ 7 * days;

			if(false == (this.eventStartDate.indexOf(GrDate.getSysDateTimeStr("yyyy/MM")) >= 0)){

				this.eventStartDate = GrDate.timestampToStr(GrDate.addDate(GrDate.strToTimestamp(this.eventStartDate,"yyyy/MM/dd"),weekCd),"yyyy/MM/dd");
				int da = GrDate.getBetweenDays(GrDate.getSysTimestamp(), GrDate.strToTimestamp(this.eventStartDate, "yyyy/MM/dd"));

				if(da > 0 ){
					da = GrDate.getBetweenDaysTS(GrDate.getSysTimestamp(), GrDate.strToTimestamp(this.eventStartDate, "yyyy/MM/dd"));
				}else{
					da -= 1;
				}
				if(da % 7 > 4){
					this.daysCnt = String.valueOf(da / 7 + 1);
				}else{

					this.daysCnt = String.valueOf(da / 7 );
				}
			}else{
				this.daysCnt = "0";
			}
		}
		// 日表示のとき
		if(this.changeCalendar.equals("agendaDay")){
			int da = GrDate.getBetweenDays(GrDate.getSysTimestamp(), GrDate.strToTimestamp(this.eventStartDate, "yyyy/MM/dd")) ;
			if(false == (this.eventStartDate.indexOf(GrDate.getSysDateTimeStr("yyyy/MM")) >= 0)){
				if(da > 0 ){
					da = GrDate.getBetweenDaysTS(GrDate.getSysTimestamp(), GrDate.strToTimestamp(this.eventStartDate, "yyyy/MM/dd"));
				}
				if(da < 0){
					da -= 1;
				}
				this.daysCnt = String.valueOf(da);
			}else{
				this.eventStartDate = GrDate.getSysDateTimeStr("yyyy/MM/dd");
				this.daysCnt = "0";
			}
		}
		this.doRelodeSchedule();
		return null;
	}
	/*---------------------------------------*/
	/*-------------ajaxメソッド--------------*/
	/*---------------------------------------*/
	/**
	 * 時間リスト取得
	 * @return
	 */
	public String ajaxChangeTarget(){
		DailyReportTaskJsonDto dailyReportTaskJsonDto =
			this.hmma05200Logic.getDailyReportTaskJson( this );

		return JSON.encode( dailyReportTaskJsonDto );
	}

	/**
	 * ajax更新
	 * @author shimajiri;2010/05/24
	 */
	public void ajaxScheduleUpdMove(){
		this.hmma05200Logic.updMoveSchedule(this);
	}

	/**
	 * ajax繰り返し区分
	 * @author shimajiri;2010/10/06
	 * @return
	 */
	public String ajaxSelectLoopSchedule(){
		String res = null;
		res = this.hmma05200Logic.selectLoopSchedule(this.getHansokuUserDto().getCompanyCd(), this.eventUnityCd);
		return res;
	}

	/*---------------------------------------*/
	/*-ページ遷移							-*/
	/*---------------------------------------*/

//--画面が不要になりページ遷移しないためコメントアウト------//
//															//
//	public Class doHmma05201(){								//
//	return Hmma05201Page.class;								//
//	return null;											//
//	}														//
//															//
//	public Class doHmma05202(){								//
//	return Hmma05202Page.class;								//
//	return null;											//
//	}														//
//----------------------------------------------------------//

	/**
	 * スケジュール調整
	 */
	public Class doHmma05203(){
		return Hmma05203Page.class;
	}

	/**
	 * マイカレンダー登録
	 * @return
	 */
	public Class doHmma05204(){
		return Hmma05204Page.class;
	}

	/**
	 * マイカレンダー変更・削除
	 * @return
	 */
	public Class doHmma05205(){

		ScheduleCategoryDto scheduleCategoryDto =
			this.scheduleCategoryItems.get( this.scheduleCategoryIndex );

		this.scheduleCategoryCd = scheduleCategoryDto.getSchCategoryCd();

		return Hmma05205Page.class;
	}
	/**
	 * 共有カレンダー追加・削除
	 * @return
	 */
	public Class doHmma05206(){
		return Hmma05206Page.class;
	}
	/*---------------------------------------*/
	/*-プロパティ							-*/
	/*---------------------------------------*/
	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/*---------------------------------------*/
	/*-ダイナミックプロパティ				-*/
	/*---------------------------------------*/

//	/**
//	 * スケジュールリスト表示
//	 * @return
//	 */
//	public String getlistScheduleStyle(){
//		return this.changeList ? "display:none;":"display:inline;";
//	}
//	/**
//	 * スケジュールカレンダー表示
//	 * @return
//	 */
//	public String getcalScheduleStyle(){
//		return this.changeList ? "display:inline;":"display:none;";
//	}

	/*-----------------------------------------------------------------------*/

	/**
	 * マイカテゴリーの色を表示フラグがtrueのとき変える
	 * falseのときは白
	 */
	public String getscheduleCategoryrowBgcolor(){
		return this.scheduleCategoryItems.get(this.scheduleCategoryIndex).isSchCategoryDispFlg() ?
				this.scheduleCategoryItems.get(this.scheduleCategoryIndex).getSchCategoryColor()
				:"#ffffff";
	}

	/**
	 * ボタン表示
	 */
	public String getdoChangeCategoryValue(){

		return this.scheduleCategoryItems.get(this.scheduleCategoryIndex).isSchCategoryDispFlg() ? " off ":" on ";
	}

	/**
	 * 共有カテゴリーの色を表示フラグがtrueのとき変える
	 * falseのときは白
	 */
	public String getschOtherCategoryrowBgcolor(){
		return this.schOtherCategoryItems.get(this.schOtherCategoryIndex).isSchCategoryDispFlg() ?
				this.schOtherCategoryItems.get(this.schOtherCategoryIndex).getSchCategoryColor()
				:"#ffffff";
	}

	/**
	 * 共有カテゴリーの色を表示フラグがtrueのとき変える
	 * falseのときは白
	 */
	public String getschOtherCateHaUserrowBgcolor(){
		return this.schOtherCategoryItems.get(this.schOtherCategoryIndex).isSchCategoryDispFlg() ?
				this.schOtherCategoryItems.get(this.schOtherCategoryIndex).getSchCategoryColor()
				:"#ffffff";
	}


	/**
	 * ボタン表示
	 */
	public String getdoChangeOtherCategoryValue(){

		return this.schOtherCategoryItems.get(this.schOtherCategoryIndex).isSchCategoryDispFlg() ? " off ":" on ";
	}

	/**
	 * onclickイベントでカテゴリー編集画面へ遷移
	 */
	public String getscheduleCategoryrowOnclick(){
		return "clickDoHmma05205(" + this.scheduleCategoryIndex + ");";
	}

	/**
	 * ToDoリスト項目表示
	 * @author shimajiri;2010/05/24
	 * @return
	 */
	public String gettodoDispStyle(){
		if(this.todoInfoItems != null){
			return this.todoInfoItems.size() != 0 ? "display:inline" : "display:none";
		}else{
			return  "display:none";
		}
	}

	/**
	 *
	 * @author shimajiri;2010/08/20
	 * @return
	 */
	public boolean isCalListDisp(){
		return this.scheduleListFlg;
	}

	/**
	 *
	 * @author shimajiri;2010/08/27
	 * @return
	 */
	public String gettodoInforowStyleClass(){
		return ((this.todoInfoIndex + 1) % 2) == 0 ? "":HmConst.CLASS_TABLE_ALT;
	}

	/**
	 *
	 * @author shimajiri;2010/08/30
	 * @return
	 */
	public String getschedulerowStyleClass(){
		return ((this.scheduleIndex + 1) % 2) == 0 ? "":HmConst.CLASS_TABLE_ALT;
	}
}