package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.Collections;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HaUserHolidayTimeDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.ShiftColorMapDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 日付指定追加画面
 *
 * @author a.satou
 */
public class Hmma090B11Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 定数 */
	/*----------------------------------------------*/
//	/**
//	 * 画面ID
//	 */
//	private static final String PAGE_ID = "hmma_hmma090_hmma090B11";

	/**
	 * ソートタイプ－日付（昇順）
	 */
	public static final String SORT_DATE_ASC = "SORT_DATE_ASC";
	/**
	 * ソートタイプ－日付（降順）
	 */
	public static final String SORT_DATE_DESC = "SORT_DATE_DESC";

	/**
	 * ソートタイプ－スタッフ名（昇順）
	 */
	public static final String SORT_STAFF_ASC = "SORT_STAFF_ASC";
	/**
	 * ソートタイプ－スタッフ名（降順）
	 */
	public static final String SORT_STAFF_DESC = "SORT_STAFF_DESC";

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/**
	 * シフトパターンコード
	 */
	@PageScope
	@Required(target = "doInsert")
	public Integer shift_pattern_cd;

	/**
	 * 名称
	 */
	@PageScope
	@Required(target = "doInsert")
	public String shift_pattern_nm;

	/**
	 * 色
	 */
	@PageScope
	@Required(target = "doInsert")
	public Integer color_map_cd;

	/**
	 * 並び順
	 */
	@PageScope
	@Required(target = "doInsert")
	@LongRange(minimum = 0, maximum = 999, target = "doInsert")
	public Integer disp_order;

	/*----------------------------------------------*/
	/* 画面入力項目 追加用*/
	/*----------------------------------------------*/
	/**
	 * 出勤時刻
	 */
	@PageScope
	@LongRange(target = "doInsert,doInsertCheck")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck,doUpdate")
	public Timestamp huhWorkStartTime;

	/**
	 * 退勤時刻
	 */
	@PageScope
	@LongRange(target = "doInsert,doInsertCheck")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck,doUpdate")
	public Timestamp huhWorkEndTime;

	/**
	 * 休憩開始時刻
	 */
	@PageScope
	@LongRange(target = "doInsert,doInsertCheck")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck,doUpdate")
	public Timestamp huhRestStartTime;

	/**
	 * 休憩終了時刻
	 */
	@PageScope
	@LongRange(target = "doInsert,doInsertCheck")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck,doUpdate")
	public Timestamp huhRestEndTime;

	/**
	 * 休憩2開始時刻
	 */
	@PageScope
	@LongRange(target = "doInsert,doInsertCheck")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck,doUpdate")
	public Timestamp huhRestStartTime2;

	/**
	 * 休憩2終了時刻
	 */
	@PageScope
	@LongRange(target = "doInsert,doInsertCheck")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck,doUpdate")
	public Timestamp huhRestEndTime2;

	/**
	 * 休憩3開始時刻
	 */
	@PageScope
	@LongRange(target = "doInsert,doInsertCheck")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck,doUpdate")
	public Timestamp huhRestStartTime3;

	/**
	 * 休憩3終了時刻
	 */
	@PageScope
	@LongRange(target = "doInsert,doInsertCheck")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck,doUpdate")
	public Timestamp huhRestEndTime3;

	/**
	 * 折衝・その他開始時刻
	 */
	@PageScope
	@LongRange(target = "doInsert,doInsertCheck")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck,doUpdate")
	public Timestamp huhOtherStartTime;

	/**
	 * 折衝・その他終了時刻
	 */
	@PageScope
	@LongRange(target = "doInsert,doInsertCheck")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck,doUpdate")
	public Timestamp huhOtherEndTime;

	/**
	 * 予約不可開始時刻１
	 */
	@PageScope
	@LongRange(target = "doInsert,doInsertCheck")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck,doUpdate")
	public Timestamp huhReservationImpossibleFirstStartTime;

	/**
	 * 予約不可終了時刻１
	 */
	@PageScope
	@LongRange(target = "doInsert,doInsertCheck")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck,doUpdate")
	public Timestamp huhReservationImpossibleFirstEndTime;

	/**
	 * 予約不可開始時刻２
	 */
	@PageScope
	@LongRange(target = "doInsert,doInsertCheck")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck,doUpdate")
	public Timestamp huhReservationImpossibleSecondStartTime;

	/**
	 * 予約不可終了時刻２
	 */
	@PageScope
	@LongRange(target = "doInsert,doInsertCheck")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck,doUpdate")
	public Timestamp huhReservationImpossibleSecondEndTime;

	/*----------------------------------------------*/
	/* 画面入力項目 一括反映用*/
	/*----------------------------------------------*/
	/**
	 * 出勤時刻
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp ref_work_start_time;

	/**
	 * 退勤時刻
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp ref_work_end_time;

	/**
	 * 休憩開始時刻
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp ref_rest_start_time;

	/**
	 * 休憩終了時刻
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp ref_rest_end_time;

	/**
	 * 休憩2開始時刻
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp ref_rest_start_time2;

	/**
	 * 休憩2終了時刻
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp ref_rest_end_time2;

	/**
	 * 休憩3開始時刻
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp ref_rest_start_time3;

	/**
	 * 休憩3終了時刻
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp ref_rest_end_time3;

	/**
	 * 折衝・その他開始時刻
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp ref_other_start_time;

	/**
	 * 折衝・その他終了時刻
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp ref_other_end_time;

	/**
	 * 予約不可開始時刻１
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp ref_impossible_first_start_time;

	/**
	 * 予約不可終了時刻１
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp ref_impossible_first_end_time;

	/**
	 * 予約不可開始時刻２
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp ref_impossible_second_start_time;

	/**
	 * 予約不可終了時刻２
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp ref_impossible_second_end_time;

	/**
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer companyCd;

	/**
	 * オフィスコード
	 */
	@SubapplicationScope
	public Integer officeCd;
	/**
	 * 販促ユーザID
	 */
	@SubapplicationScope
	public String haUserId;

	/**
	 * 時間型のフォーマット
	 */
	private static final String TIME_FORMAT = "HH:mm";

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * カラーコード値
	 */
	@PageScope
	public String codeValue;

	/**
	 * 色名称
	 */
	@PageScope
	public String shift_color_nm;

	/**
	 * 色スタイル
	 */
	@PageScope
	public String shiftColorStyle;

	/**
	 * 色マップ
	 */
	@PageScope
	public List<ShiftColorMapDto> color_map_cdItems;

	/**
	 * システム日付
	 */
	@SubapplicationScope
	public Timestamp nowDate;

	/**
	 * シフト表データ全行
	 */
	@SubapplicationScope
	public List<ShiftTableRowDto> shiftTableRowItems;

	/**
	 * シフト表データインデックス
	 */
	@SubapplicationScope
	public int shiftTableRowIndex;

	/**
	 * シフト表データ行の日付と担当者5名分のセットリスト
	 */
	@SubapplicationScope
	public List<DaySetDto> daySetItems;
	/**
	 * シフト表データ行の日付と担当者5名分のセットリストインデックス
	 */
	@SubapplicationScope
	public int daySetIndex;

	/**
	 * 日別担当者別のセルリスト
	 */
	@SubapplicationScope
	public List<StaffCellDto> staffCellItems;

	/**
	 * 日別担当者別のセルリストインデックス
	 */
	@SubapplicationScope
	public int staffCellIndex;

	/**
	 * 対象データ行インデックス
	 */
	@SubapplicationScope
	public String targetRowIdx;

	/**
	 * 編集対象データ日付
	 */
	@SubapplicationScope
	public Timestamp huhDay;

	/**
	 * 処理対象セル
	 */
	@PageScope
	public StaffCellDto targetCell;

	/**
	 * 対象データ列インデックス
	 */
	@SubapplicationScope
	public String targetColIdx;

	/**
	 * 対象データ行インデックス
	 */
	@SubapplicationScope
	public String staffName;

	/**
	 * シフト追加[日付指定]リスト
	 */
	@SubapplicationScope
	public List<HaUserHolidayTimeDto> siftAddItems;

	/**
	 * シフト追加[日付指定]INDEX
	 */
	@PageScope
	public int siftAddIndex;

	/**
	 * 編集対象データ日付
	 */
	@SubapplicationScope
	public Timestamp targetDay;
	/**
	 * 編集対象データスタッフID
	 */
	@SubapplicationScope
	public String staffId;

	/**
	 * tochar フォーマット文字列 年月日
	 */
	public static final String FORMAT_YYYYMMDD = "yyyy/MM/dd";

	/**
	 * 日付追加ボタン(更新)フラグ
	 * true:済　false:未
	 */
	@PageScope
	public boolean workDayAddFlg;

	/**
	 * シフトパターン追加[更新]リスト
	 */
	@SubapplicationScope
	public List<HaUserHolidayTimeDto> sPatternAddItems;

	/**
	 * シフトパターン追加[更新]INDEX
	 */
	@SubapplicationScope
	public int sPatternAddIndex;
	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	public List<FormListDto> hourList;

	/**
	 * 定員休日時間dao
	 */
	public transient HaUserHolidayTimeDao holidayTimeDao;

	/**
	 * 店員休日時間dto
	 */
	@SubapplicationScope
	public HaUserHolidayTimeDto targetDto;
	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 一覧画面のソートタイプ
	 */
	@PageScope
	public String sortType090B11;

	/**
	 * 対象日付にシフトデータがすでに有り
	 */
	@PageScope
	public boolean overwriteCheckFlg = false;

	/**
	 * 各設定画面からの戻り
	 * true:保存ボタン押下で戻り
	 * false:戻るボタンで戻り
	 */
	@SubapplicationScope
	public boolean returnOK = false;

	/**
	 * 編集(更新)フラグ
	 * true:済　false:未
	 */
	@SubapplicationScope
	public boolean editFlg;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma090B11Logic hmma090B11Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		//if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
		//	throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		//}

		//初期ソート順
		if (GrStr.isBlank(this.sortType090B11)) {
			this.sortType090B11 = SORT_DATE_ASC;
			Collections.sort(this.siftAddItems, new StaffShiftDateComparator(StaffShiftDateComparator.SortOrder.ASC));
		}

		// シフトパターン色マップリスト取得
		this.color_map_cdItems =hmma090B11Logic.getShiftColorMapList();
		this.color_map_cd = 1;

		//編集用リスト確認
		if(this.sPatternAddItems == null || this.sPatternAddItems.size() == 0){
			this.editFlg = false;
		} else {
			this.editFlg = true;
			for (HaUserHolidayTimeDto huhtDto : this.sPatternAddItems) {
				huhtDto.setEditFlg(true);
			}
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();
		// 権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * シフトトップ画面遷移
	 * @return
	 */
	public Class<?> doHmma09086() {

		//チェックを残すためfalseをセット
		this.returnOK = false;
		return Hmma09087Page.class;
	}

	/**
	 * 出退勤時間追加・日付指定の登録レコードを取得する
	 * @return 店員休日時間登録用DTO
	 * @throws ParseException
	 */
	private HaUserHolidayTimeDto getWorkTimeDayDto() throws ParseException {
		HaUserHolidayTimeDto rtn = new HaUserHolidayTimeDto();
		rtn.setCompanyCd(this.companyCd);
		rtn.setHuhOfficeCd(this.officeCd);
		rtn.setHuhUserId(this.siftAddItems.get(siftAddIndex).getStaffId());
		rtn.setHuhHolidayFlg(false);
		rtn.setHuhDayWeekFlg(true);
		rtn.setHuhDay(this.siftAddItems.get(this.siftAddIndex).getHuhDay());
		rtn.setHuhEveryWeekFlg(false);
		rtn.setHuhFirstWeekFlg(false);
		rtn.setHuhSecondWeekFlg(false);
		rtn.setHuhThirdWeekFlg(false);
		rtn.setHuhFourthWeekFlg(false);
		rtn.setHuhFifthWeekFlg(false);
		rtn.setHuhWeekCd("0");

		rtn.setWorkDayFlg(true);
		rtn.setWeekDayFlg(false);
		rtn.setHoliDayFlg(false);

		rtn.setHuhWorkStartTime(this.siftAddItems.get(siftAddIndex).getHuhWorkStartTime());
		rtn.setHuhWorkEndTime(this.siftAddItems.get(siftAddIndex).getHuhWorkEndTime());

		if(this.siftAddItems.get(siftAddIndex).getHuhReservationImpossibleFirstStartTime() != null || this.siftAddItems.get(siftAddIndex).getHuhReservationImpossibleFirstEndTime() != null) {
			rtn.setHuhReservationImpossibleFirstFlg(true);
			rtn.setHuhReservationImpossibleFirstStartTime(this.siftAddItems.get(siftAddIndex).getHuhReservationImpossibleFirstStartTime());
			rtn.setHuhReservationImpossibleFirstEndTime(this.siftAddItems.get(siftAddIndex).getHuhReservationImpossibleFirstEndTime());
		} else {
			rtn.setHuhReservationImpossibleFirstFlg(false);
			rtn.setHuhReservationImpossibleFirstStartTime(null);
			rtn.setHuhReservationImpossibleFirstEndTime(null);
		}

		if(this.siftAddItems.get(siftAddIndex).getHuhReservationImpossibleSecondStartTime() != null || this.siftAddItems.get(siftAddIndex).getHuhReservationImpossibleSecondEndTime() != null){
			rtn.setHuhReservationImpossibleSecondFlg(true);
			rtn.setHuhReservationImpossibleSecondStartTime(this.siftAddItems.get(siftAddIndex).getHuhReservationImpossibleSecondStartTime());
			rtn.setHuhReservationImpossibleSecondEndTime(this.siftAddItems.get(siftAddIndex).getHuhReservationImpossibleSecondEndTime());
		} else {
			rtn.setHuhReservationImpossibleSecondFlg(false);
			rtn.setHuhReservationImpossibleSecondStartTime(null);
			rtn.setHuhReservationImpossibleSecondEndTime(null);
		}

		// 勤怠管理有効時に登録するデータの登録
		setHaUserHolidayTimeOfAttendanceData(rtn);

		rtn.setRegUser(this.getHansokuUserDto().getHaUserId());
		rtn.setRegDate(new Timestamp(System.currentTimeMillis()));
		rtn.setUpdUser(this.getHansokuUserDto().getHaUserId());
		rtn.setUpdDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKeyDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKbn("0");
		rtn.setStaffId(this.siftAddItems.get(siftAddIndex).getStaffId());
		rtn.setStaffName(this.siftAddItems.get(this.siftAddIndex).getStaffName());

		return rtn;

	}

	/**
	 * 出退勤時間追加・日付指定の登録レコードを取得する
	 * @return 店員休日時間登録用DTO
	 * @throws ParseException
	 */
	private HaUserHolidayTimeDto getWorkTimeDto() throws ParseException {
		HaUserHolidayTimeDto rtn = new HaUserHolidayTimeDto();

		rtn.setCompanyCd(this.companyCd);
		rtn.setHuhOfficeCd(this.officeCd);
		rtn.setHuhUserId(this.siftAddItems.get(this.siftAddIndex).getStaffId());
		rtn.setHuhHolidayFlg(false);
		rtn.setHuhDayWeekFlg(true);
		rtn.setHuhDay(this.siftAddItems.get(this.siftAddIndex).getHuhDay());
		rtn.setHuhEveryWeekFlg(false);
		rtn.setHuhFirstWeekFlg(false);
		rtn.setHuhSecondWeekFlg(false);
		rtn.setHuhThirdWeekFlg(false);
		rtn.setHuhFourthWeekFlg(false);
		rtn.setHuhFifthWeekFlg(false);
		rtn.setHuhWeekCd("0");

		rtn.setHuhWorkStartTime(this.ref_work_start_time);
		rtn.setHuhWorkEndTime(this.ref_work_end_time);

		rtn.setHuhReservationImpossibleFirstStartTime(this.ref_impossible_first_start_time);
		rtn.setHuhReservationImpossibleFirstEndTime(this.ref_impossible_first_end_time);

		rtn.setHuhReservationImpossibleSecondStartTime(this.ref_impossible_second_start_time);
		rtn.setHuhReservationImpossibleSecondEndTime(this.ref_impossible_second_end_time);

		// 勤怠管理有効時に登録するデータの登録
		// 勤怠管理が有効な場合
		if( this.isHaUserAttendanceEnable() ) {
			try {
				// 休憩の開始/終了時間が設定されているか？
				if( this.ref_rest_start_time != null || this.ref_rest_end_time != null ) {
					rtn.setHuhRestStartTime(this.ref_rest_start_time);
					rtn.setHuhRestStartTimeNextDayFlg(false);
					rtn.setHuhRestEndTime(this.ref_rest_end_time);
					rtn.setHuhRestEndTimeNextDayFlg(false);
				}
				// 休憩2の開始/終了時間が設定されているか？
				if( this.ref_rest_start_time2 != null || this.ref_rest_end_time2 != null ) {
					rtn.setHuhRestStartTime2(this.ref_rest_start_time2);
					rtn.setHuhRestStartTime2nextDayFlag(false);
					rtn.setHuhRestEndTime2(this.ref_rest_end_time2);
					rtn.setHuhRestEndTime2nextDayFlag(false);
				}
				// 休憩3の開始/終了時間が設定されているか？
				if( this.ref_rest_start_time3 != null || this.ref_rest_end_time3 != null ) {
					rtn.setHuhRestStartTime3(this.ref_rest_start_time3);
					rtn.setHuhRestStartTime3nextDayFlag(false);
					rtn.setHuhRestEndTime3(this.ref_rest_end_time3);
					rtn.setHuhRestEndTime3nextDayFlag(false);
				}
				// 折衝・その他が時間が設定されているか？
				if( this.ref_other_start_time != null || this.ref_other_end_time != null ) {
					rtn.setHuhOtherStartTime(this.ref_other_start_time);
					rtn.setHuhOtherStartTimeNextDayFlg(false);
					rtn.setHuhOtherEndTime(this.ref_other_end_time);
					rtn.setHuhOtherEndTimeNextDayFlg(false);
				}
			} catch( Exception e ) {
				e.printStackTrace();
			}
		}

		rtn.setRegUser(this.getHansokuUserDto().getHaUserId());
		rtn.setRegDate(new Timestamp(System.currentTimeMillis()));
		rtn.setUpdUser(this.getHansokuUserDto().getHaUserId());
		rtn.setUpdDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKeyDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKbn("0");
		rtn.setStaffId(this.siftAddItems.get(siftAddIndex).getStaffId());
		rtn.setStaffName(this.siftAddItems.get(this.siftAddIndex).getStaffName());

		return rtn;

	}

	/**
	 * 一括反映ボタンクリック
	 *
	 * @return
	 * @throws ParseException
	 */
	public Class doUpdate() throws ParseException {

		if(this.siftAddItems.size() != 0){
			//出勤時間
			if (!this.isAvailableTime(this.ref_work_start_time, this.ref_work_end_time)) {
				final String[] args = {"出勤時間"};
				throw new SRuntimeException("Eapp1953", args);
			}
			//予約不可時間１
			if (this.ref_impossible_first_start_time != null || this.ref_impossible_first_end_time != null) {
				if(!this.isAvailableTime(this.ref_impossible_first_start_time, this.ref_impossible_first_end_time)) {
					final String[] args = {"予約不可時間"};
					throw new SRuntimeException("Eapp1953", args);
				}
				if(!this.isWithin(this.ref_work_start_time, this.ref_work_end_time, this.ref_impossible_first_start_time, this.ref_impossible_first_end_time)) {
					final String[] args = {"予約不可時間"};
					throw new SRuntimeException("Eapp1953", args);
				}
			}
			//予約不可時間２
			if (this.ref_impossible_second_start_time != null || this.ref_impossible_second_end_time != null) {
				if (!this.isAvailableTime(this.ref_impossible_second_start_time, this.ref_impossible_second_end_time)) {
					final String[] args = {"予約不可時間"};
					throw new SRuntimeException("Eapp1953", args);
				}
				if(!this.isWithin(this.ref_work_start_time, this.ref_work_end_time, this.ref_impossible_second_start_time, this.ref_impossible_second_end_time)) {
					final String[] args = {"予約不可時間"};
					throw new SRuntimeException("Eapp1953", args);
				}
			}
			// 勤怠管理が有効な場合の処理
			if( isHaUserAttendanceEnable() ) {
				// 休憩時間
				if (this.ref_rest_start_time != null || this.ref_rest_end_time != null) {
					if( !this.isAvailableTime(this.ref_rest_start_time, this.ref_rest_end_time ) ) {
						final String[] args = {"休憩時間"};
						throw new SRuntimeException("Eapp1953", args);
					}
					if(!this.isWithin(this.ref_work_start_time, this.ref_work_end_time, this.ref_rest_start_time, this.ref_rest_end_time)) {
						final String[] args = {"休憩時間"};
						throw new SRuntimeException("Eapp1953", args);
					}
				}

				// 休憩時間2
				if (this.ref_rest_start_time2 != null || this.ref_rest_end_time2 != null) {
					if( !this.isAvailableTime(this.ref_rest_start_time2, this.ref_rest_end_time2 ) ) {
						final String[] args = {"休憩時間"};
						throw new SRuntimeException("Eapp1953", args);
					}
					if(!this.isWithin(this.ref_work_start_time, this.ref_work_end_time, this.ref_rest_start_time2, this.ref_rest_end_time2)) {
						final String[] args = {"休憩時間"};
						throw new SRuntimeException("Eapp1953", args);
					}
				}

				// 休憩時間3
				if (this.ref_rest_start_time3 != null || this.ref_rest_end_time3 != null) {
					if( !this.isAvailableTime(this.ref_rest_start_time3, this.ref_rest_end_time3 ) ) {
						final String[] args = {"休憩時間"};
						throw new SRuntimeException("Eapp1953", args);
					}
					if(!this.isWithin(this.ref_work_start_time, this.ref_work_end_time, this.ref_rest_start_time3, this.ref_rest_end_time3)) {
						final String[] args = {"休憩時間"};
						throw new SRuntimeException("Eapp1953", args);
					}
				}

				// 折衝・その他時間
				if (this.ref_other_start_time != null || this.ref_other_end_time != null) {
					if( !this.isAvailableTime(this.ref_other_start_time, this.ref_other_end_time) ) {
						final String[] args = {"折衝・その他"};
						throw new SRuntimeException("Eapp1953", args);
					}
					if(!this.isWithin(this.ref_work_start_time, this.ref_work_end_time, this.ref_other_start_time, this.ref_other_end_time)) {
						final String[] args = {"折衝・その他"};
						throw new SRuntimeException("Eapp1953", args);
					}
				}
			}

			for(int i = this.siftAddIndex ; i < this.siftAddItems.size() ; i++){
				if(this.siftAddItems.get(this.siftAddIndex) != null){
					HaUserHolidayTimeDto rec = this.getWorkTimeDto();
					this.siftAddItems.set(this.siftAddIndex, rec);
					this.siftAddIndex++;
				}else {
					this.siftAddIndex++;
				}
			}
		}
		//Items.indexをリセット
		this.siftAddIndex =0;
		return null;
	}

//	private String lpad2(int value) {
//		String ret = String.valueOf(value);
//		while (ret.length() < 2) {
//			ret = "0" + ret;
//		}
//		return ret;
//	}

//	private String getHourString(Timestamp ts) {
//		if (ts == null) {
//			return "00";
//		}
//		return lpad2(GrDate.cnvTimestamp2Calendar(ts).get(Calendar.HOUR_OF_DAY));
//	}
//
//	private String getMinuteString(Timestamp ts) {
//		if (ts == null) {
//			return "00";
//		}
//		return lpad2(GrDate.cnvTimestamp2Calendar(ts).get(Calendar.MINUTE));
//	}

	/**
	 * 保存ボタン押下
	 *
	 * @return Class
	 * @throws ParseException
	 */
	public Class<?> doInsertCheck() throws ParseException {

		this.overwriteCheckFlg = false;

		//既存データチェック
		if (this.siftAddItems != null) {

			this.siftAddIndex = 0;
			for (HaUserHolidayTimeDto haUserHolidayTimeDto : this.siftAddItems) {

				//出勤時間
				if (!this.isAvailableTime(this.siftAddItems.get(this.siftAddIndex).getHuhWorkStartTime(),
						this.siftAddItems.get(this.siftAddIndex).getHuhWorkEndTime())) {
					final String[] args = {"出勤時間"};
					throw new SRuntimeException("Eapp1953", args);
				}
				//予約不可時間１
				if ( this.siftAddItems.get(this.siftAddIndex).getHuhReservationImpossibleFirstStartTime() != null
						|| this.siftAddItems.get(this.siftAddIndex).getHuhReservationImpossibleFirstEndTime() != null) {
					if(!this.isAvailableTime(this.siftAddItems.get(this.siftAddIndex).getHuhReservationImpossibleFirstStartTime(),
							this.siftAddItems.get(this.siftAddIndex).getHuhReservationImpossibleFirstEndTime())) {
						final String[] args = {"予約不可時間"};
						throw new SRuntimeException("Eapp1953", args);
					}
					if(!this.isWithin(this.siftAddItems.get(this.siftAddIndex).getHuhWorkStartTime(),
							this.siftAddItems.get(this.siftAddIndex).getHuhWorkEndTime(),
							this.siftAddItems.get(this.siftAddIndex).getHuhReservationImpossibleFirstStartTime(),
							this.siftAddItems.get(this.siftAddIndex).getHuhReservationImpossibleFirstEndTime())) {
						final String[] args = {"予約不可時間"};
						throw new SRuntimeException("Eapp1969", args);
					}
				}
				//予約不可時間２
				if ( this.siftAddItems.get(this.siftAddIndex).getHuhReservationImpossibleSecondStartTime() != null
						|| this.siftAddItems.get(this.siftAddIndex).getHuhReservationImpossibleSecondEndTime() != null ) {
					if (!this.isAvailableTime(this.siftAddItems.get(this.siftAddIndex).getHuhReservationImpossibleSecondStartTime(),
							this.siftAddItems.get(this.siftAddIndex).getHuhReservationImpossibleSecondEndTime())) {
						final String[] args = {"予約不可時間"};
						throw new SRuntimeException("Eapp1953", args);
					}
					if(!this.isWithin(this.siftAddItems.get(this.siftAddIndex).getHuhWorkStartTime(),
							this.siftAddItems.get(this.siftAddIndex).getHuhWorkEndTime(),
							this.siftAddItems.get(this.siftAddIndex).getHuhReservationImpossibleSecondStartTime(),
							this.siftAddItems.get(this.siftAddIndex).getHuhReservationImpossibleSecondEndTime())) {
						final String[] args = {"予約不可時間"};
						throw new SRuntimeException("Eapp1969", args);
					}
				}
				// 勤怠管理が有効な場合の処理
				if( isHaUserAttendanceEnable() ) {
					// 休憩時間
					if ( this.siftAddItems.get(this.siftAddIndex).getHuhRestStartTime() != null
							|| this.siftAddItems.get(this.siftAddIndex).getHuhRestEndTime() != null) {
						if( !this.isAvailableTime(this.siftAddItems.get(this.siftAddIndex).getHuhRestStartTime(),
								this.siftAddItems.get(this.siftAddIndex).getHuhRestEndTime() ) ) {
							final String[] args = {"休憩時間"};
							throw new SRuntimeException("Eapp1953", args);
						}
						if(!this.isWithin(this.siftAddItems.get(this.siftAddIndex).getHuhWorkStartTime(),
								this.siftAddItems.get(this.siftAddIndex).getHuhWorkEndTime(),
								this.siftAddItems.get(this.siftAddIndex).getHuhRestStartTime(),
								this.siftAddItems.get(this.siftAddIndex).getHuhRestEndTime())) {
							final String[] args = {"休憩時間"};
							throw new SRuntimeException("Eapp1969", args);
						}
					}

					// 休憩時間2
					if ( this.siftAddItems.get(this.siftAddIndex).getHuhRestStartTime2() != null
							|| this.siftAddItems.get(this.siftAddIndex).getHuhRestEndTime2() != null) {
						if( !this.isAvailableTime(this.siftAddItems.get(this.siftAddIndex).getHuhRestStartTime2(),
								this.siftAddItems.get(this.siftAddIndex).getHuhRestEndTime2() ) ) {
							final String[] args = {"休憩時間"};
							throw new SRuntimeException("Eapp1953", args);
						}
						if(!this.isWithin(this.siftAddItems.get(this.siftAddIndex).getHuhWorkStartTime(),
								this.siftAddItems.get(this.siftAddIndex).getHuhWorkEndTime(),
								this.siftAddItems.get(this.siftAddIndex).getHuhRestStartTime2(),
								this.siftAddItems.get(this.siftAddIndex).getHuhRestEndTime2())) {
							final String[] args = {"休憩時間"};
							throw new SRuntimeException("Eapp1969", args);
						}
					}

					// 休憩時間3
					if ( this.siftAddItems.get(this.siftAddIndex).getHuhRestStartTime3() != null
							|| this.siftAddItems.get(this.siftAddIndex).getHuhRestEndTime3() != null) {
						if( !this.isAvailableTime(this.siftAddItems.get(this.siftAddIndex).getHuhRestStartTime3(),
								this.siftAddItems.get(this.siftAddIndex).getHuhRestEndTime3() ) ) {
							final String[] args = {"休憩時間"};
							throw new SRuntimeException("Eapp1953", args);
						}
						if(!this.isWithin(this.siftAddItems.get(this.siftAddIndex).getHuhWorkStartTime(),
								this.siftAddItems.get(this.siftAddIndex).getHuhWorkEndTime(),
								this.siftAddItems.get(this.siftAddIndex).getHuhRestStartTime3(),
								this.siftAddItems.get(this.siftAddIndex).getHuhRestEndTime3())) {
							final String[] args = {"休憩時間"};
							throw new SRuntimeException("Eapp1969", args);
						}
					}

					// 折衝・その他時間
					if ( this.siftAddItems.get(this.siftAddIndex).getHuhOtherStartTime() != null
							|| this.siftAddItems.get(this.siftAddIndex).getHuhOtherEndTime() != null) {
						if( !this.isAvailableTime(this.siftAddItems.get(this.siftAddIndex).getHuhOtherStartTime(),
								this.siftAddItems.get(this.siftAddIndex).getHuhWorkEndTime() ) ) {
							final String[] args = {"折衝・その他"};
							throw new SRuntimeException("Eapp1953", args);
						}
						if(!this.isWithin(this.siftAddItems.get(this.siftAddIndex).getHuhWorkStartTime(),
								this.siftAddItems.get(this.siftAddIndex).getHuhWorkEndTime(),
								this.siftAddItems.get(this.siftAddIndex).getHuhOtherStartTime(),
								this.siftAddItems.get(this.siftAddIndex).getHuhOtherEndTime())) {
							final String[] args = {"折衝・その他"};
							throw new SRuntimeException("Eapp1969", args);
						}
					}
				}
				this.siftAddIndex++;
				if (!this.hmma090B11Logic.assignDateCheckDBRec(this.companyCd, this.officeCd, haUserHolidayTimeDto.getStaffId(),
						GrDate.timestampToStr(haUserHolidayTimeDto.getHuhDay(), "yyyy/MM/dd"))) {

					this.overwriteCheckFlg = true;
					break;
				}
			}
		}

		//既存データ有り
		if (this.overwriteCheckFlg) {
			return null;
		} else {
			//日付指定追加処理
			return doInsert();
		}
	}

	/**
	 * 日付指定追加処理
	 *
	 * @return
	 * @throws ParseException
	 */
	public Class doInsert() throws ParseException {

		if(this.siftAddItems.size() != 0){

			if(this.siftAddItems != null){
				this.siftAddIndex = 0;
				for(int i = this.siftAddIndex ; i < this.siftAddItems.size() ; i++){
					if(this.siftAddItems.get(this.siftAddIndex) != null){
						HaUserHolidayTimeDto rec = this.getWorkTimeDayDto();
						this.siftAddItems.set(this.siftAddIndex, rec);
						this.siftAddIndex++;

						//日付指定のレコードがあれば削除
						this.hmma090B11Logic.deleteAssignDateByHuhUserIdHuhDay(this.companyCd, this.officeCd, rec.getStaffId(), rec.getHuhDay());

						//対象日付が特定曜日設定に含まれていれば、特定曜日設定の期間から対象日付を外す
						this.hmma090B11Logic.breakOffHaUserHolidayTime(this.companyCd, this.officeCd, rec.getStaffId(), rec.getHuhDay(), this.getHansokuUserDto().getHaUserId());

						//登録
						this.hmma090B11Logic.insertHaUserHolidayTime(rec);

					} else {
						this.siftAddIndex++;
					}
				}
			}
		} else {
			throw new SRuntimeException("Eapp1962");
		}

		// リセット
		this.shiftTableRowIndex = 0;
		this.staffCellIndex = 0;
		this.siftAddIndex = 0;
		this.siftAddItems = null;

		//リストクリア
		if (this.siftAddItems != null) {
			this.siftAddItems.clear();
			this.siftAddItems = null;
		}

		this.returnOK = true;

		//マスタメンテ - スタッフ休日設定画面に遷移
		return Hmma09087Page.class;
	}

	/**
	 * 削除
	 */
	public Class doDelete() {

		this.siftAddItems.remove(this.siftAddIndex);

		return null;
	}

//	/**
//	 * 文字列から日付のTimestampへ変換
//	 * @param day 日付文字列（yyyy/MM/dd)
//	 * @return Timestamp
//	 * @throws ParseException
//	 */
//	private Timestamp getStringToDay(String day) throws ParseException {
//		return GrDate.strToTimestamp(day, HmConst.FORMAT_YYYYMMDD);
//	}

//	/**
//	 * 文字列から時刻のTimestampへ変換(日付跨ぎ対応)
//	 * @param hour
//	 * @param min
//	 * @return
//	 * @throws ParseException
//	 */
//	private Timestamp getStringToTimestampExp( String hour, String min ) throws ParseException {
//		// 文字列が不正値
//		if( GrStr.isBlank(hour) || GrStr.isBlank(min) ) {
//			return null;
//		}
//
//		// 翌日であるかチェックする
//		final int IS_NEXT_DAY_HOUR=24;
//		int intHour = Integer.parseInt(hour);
//
//		// 翌日を跨がない時間(24時間未満)の設定値
//		if( intHour < IS_NEXT_DAY_HOUR ) {
//			return GrDate.strToTimestamp( hour + ":" + min, TIME_FORMAT );
//		}
//
//		// 日を跨ぐ場合は現在の時刻から24マイナスした値を設定する。
//		String regHourStr = String.valueOf( intHour - IS_NEXT_DAY_HOUR );
//		return GrDate.strToTimestamp( regHourStr + ":" + min, TIME_FORMAT );
//	}

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * @return
	 */
	public String getdeleteLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma090B11Form:siftAddItems:" + this.siftAddIndex + ":doDelete');";
	}

	/**
	 * 勤怠管理が有効な場合に登録対象となるデータをDTOへ設定する
	 * @param dto
	 */
	private void setHaUserHolidayTimeOfAttendanceData( HaUserHolidayTimeDto dto) {
		// 勤怠管理が有効な場合
		if( this.isHaUserAttendanceEnable() ) {
			try {
				// 休憩の開始/終了時間が設定されているか？
				if( this.siftAddItems.get(siftAddIndex).getHuhRestStartTime() != null || this.siftAddItems.get(siftAddIndex).getHuhRestEndTime() != null ) {
					dto.setHuhRestStartTime(this.siftAddItems.get(siftAddIndex).getHuhRestStartTime());
					dto.setHuhRestStartTimeNextDayFlg(false/*this.isOverNextDay(this.siftAddItems.get(siftAddIndex).getRest_start_time_hour())*/);
					dto.setHuhRestEndTime(this.siftAddItems.get(siftAddIndex).getHuhRestEndTime());
					dto.setHuhRestEndTimeNextDayFlg(false/*this.isOverNextDay(this.siftAddItems.get(siftAddIndex).getRest_end_time_hour()) */);
				}
				// 休憩2の開始/終了時間が設定されているか？
				if( this.siftAddItems.get(siftAddIndex).getHuhRestStartTime2() != null || this.siftAddItems.get(siftAddIndex).getHuhRestEndTime2() != null ) {
					dto.setHuhRestStartTime2(this.siftAddItems.get(siftAddIndex).getHuhRestStartTime2());
					dto.setHuhRestStartTime2nextDayFlag(false/*this.isOverNextDay(this.siftAddItems.get(siftAddIndex).getRest_start_time_hour())*/);
					dto.setHuhRestEndTime2(this.siftAddItems.get(siftAddIndex).getHuhRestEndTime2());
					dto.setHuhRestEndTime2nextDayFlag(false/*this.isOverNextDay(this.siftAddItems.get(siftAddIndex).getRest_end_time_hour()) */);
				}
				// 休憩3の開始/終了時間が設定されているか？
				if( this.siftAddItems.get(siftAddIndex).getHuhRestStartTime3() != null || this.siftAddItems.get(siftAddIndex).getHuhRestEndTime3() != null ) {
					dto.setHuhRestStartTime3(this.siftAddItems.get(siftAddIndex).getHuhRestStartTime3());
					dto.setHuhRestStartTime3nextDayFlag(false/*this.isOverNextDay(this.siftAddItems.get(siftAddIndex).getRest_start_time_hour())*/);
					dto.setHuhRestEndTime3(this.siftAddItems.get(siftAddIndex).getHuhRestEndTime3());
					dto.setHuhRestEndTime3nextDayFlag(false/*this.isOverNextDay(this.siftAddItems.get(siftAddIndex).getRest_end_time_hour()) */);
				}
				// 折衝・その他が時間が設定されているか？
				if( this.siftAddItems.get(siftAddIndex).getHuhOtherStartTime() != null || this.siftAddItems.get(siftAddIndex).getHuhOtherEndTime() != null ) {
					dto.setHuhOtherStartTime(this.siftAddItems.get(siftAddIndex).getHuhOtherStartTime());
					dto.setHuhOtherStartTimeNextDayFlg(false/*this.isOverNextDay(this.siftAddItems.get(siftAddIndex).getOther_start_time_hour()) */);
					dto.setHuhOtherEndTime(this.siftAddItems.get(siftAddIndex).getHuhOtherEndTime());
					dto.setHuhOtherEndTimeNextDayFlg(false/*this.isOverNextDay( this.siftAddItems.get(siftAddIndex).getOther_end_time_hour() ) */);
				}
			} catch( Exception e ) {
				e.printStackTrace();
			}
		}
	}

	/**
	 * 日付 ソートボタン処理
	 * @return
	 */
	public Class<?> doLiveMembersSort() throws Exception {


		if (SORT_DATE_ASC.equals(this.sortType090B11)) {

		} else {

		}

		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 日付ソートボタン処理
	 * @return
	 */
	public Class doDateSort() throws Exception {

		this.sortType090B11 = true == SORT_DATE_ASC.equals( this.sortType090B11 ) ? SORT_DATE_DESC : SORT_DATE_ASC;

		if (SORT_DATE_ASC.equals( this.sortType090B11 )) {
			Collections.sort(this.siftAddItems, new StaffShiftDateComparator(StaffShiftDateComparator.SortOrder.ASC));
		} else {
			Collections.sort(this.siftAddItems, new StaffShiftDateComparator(StaffShiftDateComparator.SortOrder.DESC));
		}

		return null;
	}

	/**
	 * 日付ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDateSortAscStyle(){

		return true == SORT_DATE_ASC.equals( this.sortType090B11 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 日付ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDateSortDescStyle(){

		return true == SORT_DATE_DESC.equals( this.sortType090B11 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * スタッフ名ソートボタン処理
	 * @return
	 */
	public Class doStaffSort() throws Exception {

		this.sortType090B11 = true == SORT_STAFF_ASC.equals( this.sortType090B11 ) ? SORT_STAFF_DESC : SORT_STAFF_ASC;

		if (SORT_STAFF_ASC.equals( this.sortType090B11 )) {
			Collections.sort(this.siftAddItems, new StaffShiftNameComparator(StaffShiftNameComparator.SortOrder.ASC));
		} else {
			Collections.sort(this.siftAddItems, new StaffShiftNameComparator(StaffShiftNameComparator.SortOrder.DESC));
		}


		return null;
	}

	/**
	 * スタッフ名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getStaffSortAscStyle(){

		return true == SORT_STAFF_ASC.equals( this.sortType090B11 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * スタッフ名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getStaffSortDescStyle(){

		return true == SORT_STAFF_DESC.equals( this.sortType090B11 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(購入履歴)
	 * @return　cssのクラス名
	 */
	public String getSiftAddrowStyleClass() {
		return (this.siftAddIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

//	/**
//	 * 与えられた時間の値が正常値がチェックする
//	 * @param startHour 開始(時)
//	 * @param startTime 開始(分)
//	 * @param endHour   終了(時)
//	 * @param endTime   終了(分)
//	 * @return<br>
//	 *    true : 正常<br>
//	 *   false : 異常<br>
//	 */
//	private boolean isAvailableTime( String startHour, String startMinute, String endHour, String endMinute ) {
//		if(GrStr.isBlank(startHour) || GrStr.isBlank(startMinute) ||
//		   GrStr.isBlank(endHour) || GrStr.isBlank(endMinute) ) {
//		   return false;
//		}
//
//		Timestamp tsStart = GrDate.convTimestamp(startHour, startMinute);
//		Timestamp tsEnd = GrDate.convTimestamp(endHour, endMinute);
//		if (tsStart.compareTo(tsEnd) > 0) tsEnd = GrDate.addDate(tsEnd, 1);
//		//0分はエラーにする。(24時間以上になることはないのでチェックしない)
//		if (GrDate.differenceMinutes(tsStart, tsEnd) == 0) return false;
//
//		return true;
//	}

	/**
	 * チェック済みか未チェックか
	 * @return
	 */
	public boolean isStaff() {

		if(this.staffName != null){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Itemsチェック(更新用のため)
	 * @return
	 */
	public boolean isNullItems() {

		if(this.siftAddItems == null){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 編集かチェック
	 * @return
	 */
	public boolean isEdit() {

		if(this.editFlg){
			return true;
		} else {
			return false;
		}
	}
}
