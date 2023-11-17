package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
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
 * 特定曜日追加画面
 *
 * @author a.satou
 */
public class Hmma090B12Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 定数 */
	/*----------------------------------------------*/
//	/**
//	 * 画面ID
//	 */
//	private static final String PAGE_ID = "hmma_hmma090_hmma090B12";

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

	/**
	 * 出勤時刻
	 */
	@PageScope
	@LongRange(target = "doInsert")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck")
	public Timestamp work_start_time;

	/**
	 * 退勤時刻
	 */
	@PageScope
	@LongRange(target = "doInsert")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck")
	public Timestamp work_end_time;

	/**
	 * 休憩開始時刻
	 */
	@PageScope
	@LongRange(target = "doInsert")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck")
	public Timestamp rest_start_time;

	/**
	 * 休憩終了時刻
	 */
	@PageScope
	@LongRange(target = "doInsert")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck")
	public Timestamp rest_end_time;

	/**
	 * 休憩2開始時刻
	 */
	@PageScope
	@LongRange(target = "doInsert")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck")
	public Timestamp rest_start_time2;

	/**
	 * 休憩2終了時刻
	 */
	@PageScope
	@LongRange(target = "doInsert")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck")
	public Timestamp rest_end_time2;

	/**
	 * 休憩3開始時刻
	 */
	@PageScope
	@LongRange(target = "doInsert")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck")
	public Timestamp rest_start_time3;

	/**
	 * 休憩3終了時刻
	 */
	@PageScope
	@LongRange(target = "doInsert")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck")
	public Timestamp rest_end_time3;

	/**
	 * 折衝・その他開始時刻
	 */
	@PageScope
	@LongRange(target = "doInsert")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck")
	public Timestamp other_start_time;

	/**
	 * 折衝・その他終了時刻
	 */
	@PageScope
	@LongRange(target = "doInsert")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck")
	public Timestamp other_end_time;

	/**
	 * 予約不可開始時刻１
	 */
	@PageScope
	@LongRange(target = "doInsert")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck")
	public Timestamp impossible_first_start_time;

	/**
	 * 予約不可終了時刻１
	 */
	@PageScope
	@LongRange(target = "doInsert")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck")
	public Timestamp impossible_first_end_time;

	/**
	 * 予約不可開始時刻２
	 */
	@PageScope
	@LongRange(target = "doInsert")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck")
	public Timestamp impossible_second_start_time;

	/**
	 * 予約不可終了時刻２
	 */
	@PageScope
	@LongRange(target = "doInsert")
	@TimestampConverter(pattern="HH:mm", target = "doInsert,doInsertCheck")
	public Timestamp impossible_second_end_time;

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
	 * 担当者名
	 */
	@PageScope
	@Required
	public String staffName;

	/**
	 * 定員休日時間dao
	 */
	public transient HaUserHolidayTimeDao holidayTimeDao;

	/**
	 * 開始日付フィールド
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp startDate;

	/**
	 * 終了日付フィールド
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp endDate;

	/**
	 * 出勤開始時
	 */
	@PageScope
	@Required
	public String workStartHour;
	/**
	 * 出勤開始分
	 */
	@PageScope
	@Required
	public String workStartTime;
	/**
	 * 退勤時
	 */
	@PageScope
	@Required
	public String workEndHour;
	/**
	 * 退勤分
	 */
	@PageScope
	@Required
	public String workEndTime;

	/**
	 * 毎週ラジオボタン
	 */
	@PageScope
	public boolean maisyu;
	/**
	 * 第1チェックボックス
	 */
	@PageScope
	public boolean dai1;
	/**
	 * 第2チェックボックス
	 */
	@PageScope
	public boolean dai2;
	/**
	 * 第3チェックボックス
	 */
	@PageScope
	public boolean dai3;
	/**
	 * 第4チェックボックス
	 */
	@PageScope
	public boolean dai4;
	/**
	 * 第5チェックボックス
	 */
	@PageScope
	public boolean dai5;
	/**
	 * 月曜チェックボックス
	 */
	@PageScope
	public boolean getsuyou;
	/**
	 * 火曜チェックボックス
	 */
	@PageScope
	public boolean kayou;
	/**
	 * 水曜チェックボックス
	 */
	@PageScope
	public boolean suiyou;
	/**
	 * 木曜チェックボックス
	 */
	@PageScope
	public boolean mokuyou;
	/**
	 * 金曜チェックボックス
	 */
	@PageScope
	public boolean kinyou;
	/**
	 * 土曜チェックボックス
	 */
	@PageScope
	public boolean doyou;
	/**
	 * 日曜チェックボックス
	 */
	@PageScope
	public boolean nichiyou;

//	/**
//	 * 日付フォーマット文字列
//	 */
//	private static final String FORMAT_YYYYMM = "yyyyMM";
//
//	/**
//	 * 日付フォーマット文字列
//	 */
//	private static final String FORMAT_YYYYMMDD = "yyyyMMdd";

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
	 * シフト追加[日付指定]リスト
	 * siftAddItemsをスタッフで名寄せしたもの。特定曜日設定で使用する
	 * PageScopeでは、ダイアログ（設定済みの日付が選択されています）を出すと値が消えるのでSubapplicationScopeにした
	 */
	@SubapplicationScope
	public List<HaUserHolidayTimeDto> siftAddSpecificItems;
	@PageScope
	public int siftAddSpecificIndex;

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

	/**
	 * カレンダー用日付
	 */
	@SubapplicationScope
	public Date sDate;

	/**
	 * 編集対象データ日付
	 */
	@SubapplicationScope
	public Timestamp huhDay;

	/**
	 * 日付追加フラグ
	 */
	@PageScope
	public boolean daySetting;
	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	public List<FormListDto> hourList;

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
	public String sortType090B12;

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
	 * 過去日シフト変更可否 enable or not modify past work shift
	 */
	@SubapplicationScope
	public boolean enableModifyPastWorkShift;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma090B12Logic hmma090B12Logic;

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
		if (GrStr.isBlank(this.sortType090B12)) {
			this.sortType090B12 = SORT_DATE_ASC;
			Collections.sort(this.siftAddItems, new StaffShiftDateComparator(StaffShiftDateComparator.SortOrder.ASC));
		}

		if (this.siftAddSpecificItems != null) {
			this.siftAddSpecificItems.clear();
			this.siftAddSpecificItems = null;
		}

		// シフトパターン色マップリスト取得
		this.color_map_cdItems =hmma090B12Logic.getShiftColorMapList();
		this.color_map_cd = 1;

//		// 時刻のデフォルトのリストを設定
//		this.work_start_time_hourItems = hmma090B12Logic.getHourMapList();
//		this.work_start_time_minuteItems = hmma090B12Logic.getMinuteMapList();
//		this.work_end_time_hourItems = hmma090B12Logic.getHourMapList();
//		this.work_end_time_minuteItems = hmma090B12Logic.getMinuteMapList();
//		this.rest_start_time_hourItems = hmma090B12Logic.getHourMapList();
//		this.rest_start_time_minuteItems = hmma090B12Logic.getMinuteMapList();
//		this.rest_end_time_hourItems = hmma090B12Logic.getHourMapList();
//		this.rest_end_time_minuteItems = hmma090B12Logic.getMinuteMapList();
//		this.other_start_time_hourItems = hmma090B12Logic.getHourMapList();
//		this.other_start_time_minuteItems = hmma090B12Logic.getMinuteMapList();
//		this.other_end_time_hourItems = hmma090B12Logic.getHourMapList();
//		this.other_end_time_minuteItems = hmma090B12Logic.getMinuteMapList();
//		this.impossible_first_start_time_hourItems = hmma090B12Logic.getHourMapList();
//		this.impossible_first_start_time_minuteItems = hmma090B12Logic.getMinuteMapList();
//		this.impossible_first_end_time_hourItems = hmma090B12Logic.getHourMapList();
//		this.impossible_first_end_time_minuteItems = hmma090B12Logic.getMinuteMapList();
//		this.impossible_second_start_time_hourItems = hmma090B12Logic.getHourMapList();
//		this.impossible_second_start_time_minuteItems = hmma090B12Logic.getMinuteMapList();
//		this.impossible_second_end_time_hourItems = hmma090B12Logic.getHourMapList();
//		this.impossible_second_end_time_minuteItems = hmma090B12Logic.getMinuteMapList();

		int dayCnt=0;
		this.targetCell = null;
		List<DaySetDto> daySets = shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems;
		for (DaySetDto set : daySets) {
			// 日付列分を加算
			dayCnt++;
			List<StaffCellDto> cells = set.staffCellItems;
			for (StaffCellDto cell : cells) {
				if (dayCnt == Integer.parseInt(targetColIdx)) {
					this.targetCell = cell;
					break;
				}
				dayCnt++;
			}
			if (this.targetCell != null) {
				break;
			}
		}

		this.nowDate = new Timestamp(System.currentTimeMillis());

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
	 * 保存ボタン押下
	 *
	 * @return Class
	 * @throws ParseException
	 */
	public Class<?> doInsertCheck() throws ParseException {

		this.overwriteCheckFlg = false;

		//出勤時間
		if (!this.isAvailableTime(this.work_start_time, this.work_end_time)) {
			final String[] args = {"出勤時間"};
			throw new SRuntimeException("Eapp1953", args);
		}
		//予約不可時間１
		if (this.impossible_first_start_time != null || this.impossible_first_end_time != null) {
			if(!this.isAvailableTime(this.impossible_first_start_time, this.impossible_first_end_time)) {
				final String[] args = {"予約不可時間"};
				throw new SRuntimeException("Eapp1953", args);
			}
			if(!this.isWithin(this.work_start_time, this.work_end_time, this.impossible_first_start_time, this.impossible_first_end_time)) {
				final String[] args = {"予約不可時間"};
				throw new SRuntimeException("Eapp1969", args);
			}
		}
		//予約不可時間２
		if (this.impossible_second_start_time != null || this.impossible_second_end_time != null) {
			if (!this.isAvailableTime(this.impossible_second_start_time, this.impossible_second_end_time)) {
				final String[] args = {"予約不可時間"};
				throw new SRuntimeException("Eapp1953", args);
			}
			if(!this.isWithin(this.work_start_time, this.work_end_time, this.impossible_second_start_time, this.impossible_second_end_time)) {
				final String[] args = {"予約不可時間"};
				throw new SRuntimeException("Eapp1969", args);
			}
		}
		// 勤怠管理が有効な場合の処理
		if( isHaUserAttendanceEnable() ) {
			// 休憩時間
			if (this.rest_start_time != null || this.rest_end_time != null) {
				if( !this.isAvailableTime(this.rest_start_time, this.rest_end_time)) {
					final String[] args = {"休憩時間"};
					throw new SRuntimeException("Eapp1953", args);
				}
				if(!this.isWithin(this.work_start_time, this.work_end_time, this.rest_start_time, this.rest_end_time)) {
					final String[] args = {"休憩時間"};
					throw new SRuntimeException("Eapp1969", args);
				}
			}

			// 休憩時間2
			if (this.rest_start_time2 != null || this.rest_end_time2 != null) {
				if( !this.isAvailableTime(this.rest_start_time2, this.rest_end_time2 ) ) {
					final String[] args = {"休憩時間"};
					throw new SRuntimeException("Eapp1953", args);
				}
				if(!this.isWithin(this.work_start_time, this.work_end_time, this.rest_start_time2, this.rest_end_time2)) {
					final String[] args = {"休憩時間"};
					throw new SRuntimeException("Eapp1953", args);
				}
			}

			// 休憩時間2
			if (this.rest_start_time3 != null || this.rest_end_time3 != null) {
				if( !this.isAvailableTime(this.rest_start_time3, this.rest_end_time3 ) ) {
					final String[] args = {"休憩時間"};
					throw new SRuntimeException("Eapp1953", args);
				}
				if(!this.isWithin(this.work_start_time, this.work_end_time, this.rest_start_time3, this.rest_end_time3)) {
					final String[] args = {"休憩時間"};
					throw new SRuntimeException("Eapp1953", args);
				}
			}

			// 折衝・その他時間
			if (this.other_start_time != null || this.other_end_time != null) {
				if( !this.isAvailableTime(this.other_start_time, this.other_end_time)) {
					final String[] args = {"折衝・その他"};
					throw new SRuntimeException("Eapp1953", args);
				}
				if(!this.isWithin(this.work_start_time, this.work_end_time, this.other_start_time, this.other_end_time)) {
					final String[] args = {"折衝・その他"};
					throw new SRuntimeException("Eapp1969", args);
				}
			}
		}
		// 設定期間のチェック
		if(!this.checkMonthTerm()) {
			throw new SRuntimeException("Eapp1954");
		}
		// 週相関チェック
		if (!this.checkWeekSokan()) {
			throw new SRuntimeException("Eapp1956");
		}
		// 相関チェック
		if (!this.checkWeekDaySokan()) {
			throw new SRuntimeException("Eapp1955");
		}

		//特定曜日設定
		//休日スタッフ一覧に表示するスタッフのリストを作成（同じスタッフは名寄せ）
		if (this.siftAddItems != null && this.siftAddSpecificItems == null) {
			this.siftAddSpecificItems = new ArrayList<HaUserHolidayTimeDto>();
			for (HaUserHolidayTimeDto haUserHolidayTimeDto : this.siftAddItems) {
				boolean existsFlg = false;

				for (HaUserHolidayTimeDto specificDto : this.siftAddSpecificItems) {
					if (haUserHolidayTimeDto.getStaffId().equals(specificDto.getStaffId())) {
						existsFlg = true;
						break;
					}
				}
				if (!existsFlg) {
					this.siftAddSpecificItems.add(haUserHolidayTimeDto);
				}
			}
		}

		this.sortType090B12 = SORT_STAFF_ASC;
		Collections.sort(this.siftAddSpecificItems, new StaffShiftNameComparator(StaffShiftNameComparator.SortOrder.ASC));


		//既存データチェック
		if (this.siftAddSpecificItems != null) {
			for (HaUserHolidayTimeDto haUserHolidayTimeDto : this.siftAddSpecificItems) {

				if (!this.hmma090B12Logic.specificCheckDBRec(this.companyCd, this.officeCd, haUserHolidayTimeDto.getStaffId(), this.nowDate, this.startDate, this.endDate,
					this.maisyu, this.dai1, this.dai2, this.dai3, this.dai4, this.dai5,
					this.nichiyou, this.getsuyou, this.kayou, this.suiyou, this.mokuyou, this.kinyou, this.doyou)) {

					this.overwriteCheckFlg = true;
					break;
				}
			}
		}

		//既存データ有り
		if (this.overwriteCheckFlg) {
			return null;
		} else {
			//休日追加処理
			return doInsert();
		}
	}

	/**
	 * 保存ボタンクリック
	 *
	 * @return
	 * @throws ParseException
	 */
	public Class doInsert() throws ParseException {

		if(this.siftAddSpecificItems != null){

			for (HaUserHolidayTimeDto haUserHolidayTimeDto : this.siftAddSpecificItems) {

				//特定曜日設定の期間に掛かるシフトデータを取消す
				this.hmma090B12Logic.breakOffSpecificHaUserHolidayTime(
					this.companyCd, this.officeCd, haUserHolidayTimeDto.getStaffId(), this.nowDate, this.startDate, this.endDate,
					this.maisyu, this.dai1, this.dai2, this.dai3, this.dai4, this.dai5,
					this.nichiyou, this.getsuyou, this.kayou, this.suiyou, this.mokuyou, this.kinyou, this.doyou, this.getHansokuUserDto().getHaUserId());

				//登録
				List<HaUserHolidayTimeDto> recList = this.getTokuteiWeekDayDto(haUserHolidayTimeDto);
				for (HaUserHolidayTimeDto rec : recList) {
					this.hmma090B12Logic.insertHaUserHolidayTime(rec);
				}
			}
		}

		this.shiftTableRowIndex = 0;
		this.staffCellIndex= 0;
		this.shiftTableRowIndex = 0;
		this.staffCellIndex = 0;
		siftAddSpecificIndex = 0;

		//リストクリア
		if (this.siftAddItems != null) {
			this.siftAddItems.clear();
			this.siftAddItems = null;
		}
		if (this.siftAddSpecificItems != null) {
			this.siftAddSpecificItems.clear();
			this.siftAddSpecificItems = null;
		}
		//シフトの選択チェックをクリア
        for(int iRow = this.shiftTableRowIndex ; iRow < this.shiftTableRowItems.size() ; iRow++){
			for(int iCell = this.staffCellIndex ; iCell < this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.size() ; iCell++){
		        this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).setCheckBoxFlg1(false);
		        this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).setCheckBoxFlg2(false);
		        this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).setCheckBoxFlg3(false);
		        this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).setCheckBoxFlg4(false);
			}
        }

		this.returnOK = true;

		//マスタメンテ - スタッフ休日設定画面に遷移
		return Hmma09087Page.class;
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
	 * 特定曜日指定の登録レコードを取得する
	 * @return 店員休日時間登録用のDTOリスト
	 * @throws ParseException
	 */
	private List<HaUserHolidayTimeDto> getTokuteiWeekDayDto(HaUserHolidayTimeDto haUserHolidayTimeDto) throws ParseException {
		List<HaUserHolidayTimeDto> rtnList = new ArrayList<HaUserHolidayTimeDto>();
		if (this.nichiyou) {
			rtnList.addAll(this.getWorkTimeWeekDayDtoOneWeek("1", haUserHolidayTimeDto.getStaffId()));
		}
		if (this.getsuyou) {
			rtnList.addAll(this.getWorkTimeWeekDayDtoOneWeek("2", haUserHolidayTimeDto.getStaffId()));
		}
		if (this.kayou) {
			rtnList.addAll(this.getWorkTimeWeekDayDtoOneWeek("3", haUserHolidayTimeDto.getStaffId()));
		}
		if (this.suiyou) {
			rtnList.addAll(this.getWorkTimeWeekDayDtoOneWeek("4", haUserHolidayTimeDto.getStaffId()));
		}
		if (this.mokuyou) {
			rtnList.addAll(this.getWorkTimeWeekDayDtoOneWeek("5", haUserHolidayTimeDto.getStaffId()));
		}
		if (this.kinyou) {
			rtnList.addAll(this.getWorkTimeWeekDayDtoOneWeek("6", haUserHolidayTimeDto.getStaffId()));
		}
		if (this.doyou) {
			rtnList.addAll(this.getWorkTimeWeekDayDtoOneWeek("7", haUserHolidayTimeDto.getStaffId()));
		}

		siftAddSpecificIndex++;
		return rtnList;
	}

	/**
	 * 出退勤時間追加・曜日指定の登録レコードを取得する
	 * @param weekDayCd 対象週コード
	 * @return 店員休日時間登録用のDTO
	 * @throws ParseException
	 */
	private List<HaUserHolidayTimeDto> getWorkTimeWeekDayDtoOneWeek(String weekDayCd, String huhUserId) throws ParseException {

		List<HaUserHolidayTimeDto> haUserHolidayTimeDtoList = new ArrayList<HaUserHolidayTimeDto>();

		Calendar cal = Calendar.getInstance();
		cal.set(Calendar.HOUR_OF_DAY, 0);
		cal.set(Calendar.MINUTE, 0);
		cal.set(Calendar.SECOND, 0);
		cal.set(Calendar.MILLISECOND, 0);
		Timestamp nowTime = new Timestamp(cal.getTimeInMillis());

		HaUserHolidayTimeDto rtn = new HaUserHolidayTimeDto();
		rtn.setCompanyCd(this.companyCd);
		rtn.setHuhOfficeCd(this.officeCd);
		rtn.setHuhUserId(this.siftAddSpecificItems.get(siftAddSpecificIndex).getStaffId());
		rtn.setHuhHolidayFlg(false);
		rtn.setHuhDayWeekFlg(false);
		rtn.setHuhDay(this.startDate);
		if (false == this.enableModifyPastWorkShift) {
			if(rtn.getHuhDay().before(nowTime)) rtn.setHuhDay(nowTime);
		}
		if (this.dai1 || this.dai2 || this.dai3 || this.dai4 || this.dai5) {
			rtn.setHuhEveryWeekFlg(false);
		} else {
			rtn.setHuhEveryWeekFlg(true);
		}

		rtn.setHuhFirstWeekFlg(this.dai1);
		rtn.setHuhSecondWeekFlg(this.dai2);
		rtn.setHuhThirdWeekFlg(this.dai3);
		rtn.setHuhFourthWeekFlg(this.dai4);
		rtn.setHuhFifthWeekFlg(this.dai5);
		rtn.setHuhWeekCd(weekDayCd);
		rtn.setHuhWorkStartTime(this.work_start_time);
		rtn.setHuhWorkEndTime(this.work_end_time);

		rtn.setWorkDayFlg(false);
		rtn.setWeekDayFlg(true);
		rtn.setHoliDayFlg(false);

		if (this.impossible_first_start_time != null || this.impossible_first_end_time != null) {
			rtn.setHuhReservationImpossibleFirstFlg(true);
			rtn.setHuhReservationImpossibleFirstStartTime(this.impossible_first_start_time);
			rtn.setHuhReservationImpossibleFirstEndTime(this.impossible_first_end_time);
		} else {
			rtn.setHuhReservationImpossibleFirstFlg(false);
			rtn.setHuhReservationImpossibleFirstStartTime(null);
			rtn.setHuhReservationImpossibleFirstEndTime(null);
		}
		if (this.impossible_second_start_time != null || this.impossible_second_end_time != null) {
			rtn.setHuhReservationImpossibleSecondFlg(true);
			rtn.setHuhReservationImpossibleSecondStartTime(this.impossible_second_start_time);
			rtn.setHuhReservationImpossibleSecondEndTime(this.impossible_second_end_time);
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

		if(null != this.endDate) {
			rtn.setHuhEndDay(this.endDate);
		} else {
			rtn.setHuhEndDay(null);
		}

		//毎週
		if (rtn.getHuhEveryWeekFlg()) {

			// huh_dayを最初にスケジュールが発生する日付に矯正する。
			Timestamp startTs = this.hmma090B12Logic.getFirstActiveDate(
					rtn.getHuhDay(),
					rtn.getHuhEndDay(),
					rtn.getHuhEveryWeekFlg(),
					rtn.getHuhFirstWeekFlg(),
					rtn.getHuhSecondWeekFlg(),
					rtn.getHuhThirdWeekFlg(),
					rtn.getHuhFourthWeekFlg(),
					rtn.getHuhFifthWeekFlg(),
					Integer.parseInt(rtn.getHuhWeekCd())
					);
			// 有効な日付が１件も存在しない場合は登録しない。
			if (startTs != null) {
				rtn.setHuhDay(startTs);
				haUserHolidayTimeDtoList.add(rtn);
			}

		} else {
		//第1-第6週

			//1レコードで登録すると、上書き処理が複雑になるため、今回は1レコードで登録せず、第○ごとにレコード登録することにした
			HaUserHolidayTimeDto haUserHolidayTimeDto = null;
			//第1週
			if (rtn.getHuhFirstWeekFlg()) {
				haUserHolidayTimeDto = this.hmma090B12Logic.weekeveryDto(rtn, true, false, false, false, false);
				if (haUserHolidayTimeDto != null) {
					haUserHolidayTimeDtoList.add(haUserHolidayTimeDto);
				}
			}
			//第2週
			if (rtn.getHuhSecondWeekFlg()) {
				haUserHolidayTimeDto = this.hmma090B12Logic.weekeveryDto(rtn, false, true, false, false, false);
				if (haUserHolidayTimeDto != null) {
					haUserHolidayTimeDtoList.add(haUserHolidayTimeDto);
				}
			}
			//第3週
			if (rtn.getHuhThirdWeekFlg()) {
				haUserHolidayTimeDto = this.hmma090B12Logic.weekeveryDto(rtn, false, false, true, false, false);
				if (haUserHolidayTimeDto != null) {
					haUserHolidayTimeDtoList.add(haUserHolidayTimeDto);
				}
			}
			//第4週
			if (rtn.getHuhFourthWeekFlg()) {
				haUserHolidayTimeDto = this.hmma090B12Logic.weekeveryDto(rtn, false, false, false, true, false);
				if (haUserHolidayTimeDto != null) {
					haUserHolidayTimeDtoList.add(haUserHolidayTimeDto);
				}
			}
			//第5週
			if (rtn.getHuhFifthWeekFlg()) {
				haUserHolidayTimeDto = this.hmma090B12Logic.weekeveryDto(rtn, false, false, false, false, true);
				if (haUserHolidayTimeDto != null) {
					haUserHolidayTimeDtoList.add(haUserHolidayTimeDto);
				}
			}
		}

		return haUserHolidayTimeDtoList;
	}

//	/**
//	 * 引数rtnのcloneに引数dai1-dai6を設定して返す
//	 *
//	 * @param rtn
//	 * @param dai1
//	 * @param dai2
//	 * @param dai3
//	 * @param dai4
//	 * @param dai5
//	 * @return
//	 */
//	private HaUserHolidayTimeDto weekeveryDto(HaUserHolidayTimeDto rtn, boolean dai1, boolean dai2, boolean dai3, boolean dai4, boolean dai5) {
//
//		HaUserHolidayTimeDto haUserHolidayTimeDto = null;
//
//		// huh_dayを最初にスケジュールが発生する日付に矯正する。
//		Timestamp startTs = this.hmma090B12Logic.getFirstActiveDate(
//				rtn.getHuhDay(),
//				rtn.getHuhEndDay(),
//				false,
//				dai1,
//				dai2,
//				dai3,
//				dai4,
//				dai5,
//				Integer.parseInt(rtn.getHuhWeekCd())
//				);
//		if (startTs != null) {
//			haUserHolidayTimeDto = rtn.clone();
//			haUserHolidayTimeDto.setHuhFirstWeekFlg(dai1);
//			haUserHolidayTimeDto.setHuhSecondWeekFlg(dai2);
//			haUserHolidayTimeDto.setHuhThirdWeekFlg(dai3);
//			haUserHolidayTimeDto.setHuhFourthWeekFlg(dai4);
//			haUserHolidayTimeDto.setHuhFifthWeekFlg(dai5);
//			haUserHolidayTimeDto.setHuhDay(startTs);
//
//			boolean[] weekFlg = new boolean[6];
//			weekFlg[0] = false;
//			weekFlg[1] = dai1;
//			weekFlg[2] = dai2;
//			weekFlg[3] = dai3;
//			weekFlg[4] = dai4;
//			weekFlg[5] = dai5;
//
//			haUserHolidayTimeDto.setHuhEndDay(GrDate.getPrevWeekDay(rtn.getHuhEndDay(), Integer.parseInt(rtn.getHuhWeekCd()), weekFlg));
//		}
//
//		return haUserHolidayTimeDto;
//	}

	/**
	 * 勤怠管理が有効な場合に登録対象となるデータをDTOへ設定する
	 * @param dto
	 */
	private void setHaUserHolidayTimeOfAttendanceData( HaUserHolidayTimeDto dto) {
		// 勤怠管理が有効な場合
		if( this.isHaUserAttendanceEnable() ) {
			try {
				// 休憩の開始/終了時間が設定されているか？
				if(this.rest_start_time != null || this.rest_end_time != null) {
					dto.setHuhRestStartTime(this.rest_start_time);
					dto.setHuhRestStartTimeNextDayFlg(false);
					dto.setHuhRestEndTime(this.rest_end_time);
					dto.setHuhRestEndTimeNextDayFlg(false);
				}
				// 休憩2の開始/終了時間が設定されているか？
				if(this.rest_start_time2 != null || this.rest_end_time2 != null) {
					dto.setHuhRestStartTime2(this.rest_start_time2);
					dto.setHuhRestStartTime2nextDayFlag(false);
					dto.setHuhRestEndTime2(this.rest_end_time2);
					dto.setHuhRestEndTime2nextDayFlag(false);
				}
				// 休憩3の開始/終了時間が設定されているか？
				if(this.rest_start_time3 != null || this.rest_end_time3 != null) {
					dto.setHuhRestStartTime3(this.rest_start_time3);
					dto.setHuhRestStartTime3nextDayFlag(false);
					dto.setHuhRestEndTime3(this.rest_end_time3);
					dto.setHuhRestEndTime3nextDayFlag(false);
				}
				// 折衝・その他が時間が設定されているか？
				if(this.other_start_time != null || this.other_end_time != null) {
					dto.setHuhOtherStartTime(this.other_start_time);
					dto.setHuhOtherStartTimeNextDayFlg(false);
					dto.setHuhOtherEndTime(this.other_end_time);
					dto.setHuhOtherEndTimeNextDayFlg(false);
				}
			} catch( Exception e ) {
				e.printStackTrace();
			}
		}
	}

	/**
	 * 翌日跨ぎであるかチェックする
	 * @param hour
	 * @return
	 */
	private boolean isOverNextDay( String hour ) {
		if(GrStr.isBlank(hour) ) {
			return false;
		}
		final int IS_NEXT_DAY_HOUR=24;
		int intHour = Integer.parseInt( hour);
		return (IS_NEXT_DAY_HOUR <= intHour );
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

//	/**
//	 * start～endの中で、最初にシフトが発生する日を返す。
//	 * @param start 開始
//	 * @param end 終了
//	 * @param everyWeekFlg 毎週フラグ
//	 * @param firstWeekFlg 第１週フラグ
//	 * @param secondWeekFlg 第２週フラグ
//	 * @param thirdWeekFlg 第３週フラグ
//	 * @param fourthWeekFlg 第４週フラグ
//	 * @param fifthWeekFlg 第５週フラグ
//	 * @param weekCd // 週コード
//	 * @return 最初にシフトが発生する日（存在しない場合はnull）
//	 */
//	private Timestamp getFirstActiveDate(
//			Timestamp start,
//			Timestamp end,
//			boolean everyWeekFlg,
//			boolean firstWeekFlg,
//			boolean secondWeekFlg,
//			boolean thirdWeekFlg,
//			boolean fourthWeekFlg,
//			boolean fifthWeekFlg,
//			int weekCd) {
//
//		Calendar cl = GrDate.cnvTimestamp2Calendar(start);
//
//		List<Integer> activeDayOfWeekInMonth = new ArrayList<Integer>();
//		if (everyWeekFlg || firstWeekFlg) activeDayOfWeekInMonth.add(1);
//		if (everyWeekFlg || secondWeekFlg) activeDayOfWeekInMonth.add(2);
//		if (everyWeekFlg || thirdWeekFlg) activeDayOfWeekInMonth.add(3);
//		if (everyWeekFlg || fourthWeekFlg) activeDayOfWeekInMonth.add(4);
//		if (everyWeekFlg || fifthWeekFlg) activeDayOfWeekInMonth.add(5);
//
//		while (end == null || GrDate.calendarToTimestamp(cl).before(end)) {
//			if (activeDayOfWeekInMonth.contains(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH))) {
//				if (cl.get(Calendar.DAY_OF_WEEK) == weekCd) {
//					return GrDate.calendarToTimestamp(cl);
//				}
//			}
//			cl.add(Calendar.DATE, 1);
//		}
//		if(GrDate.calendarToTimestamp(cl).equals(end)){
//			if (activeDayOfWeekInMonth.contains(cl.getActualMaximum(Calendar.DAY_OF_WEEK_IN_MONTH))) {
//				if (cl.get(Calendar.DAY_OF_WEEK) == weekCd) {
//					return GrDate.calendarToTimestamp(cl);
//				}
//			}
//		}
//		return null;
//	}

//	/**
//	 * 出退勤時間追加・曜日指定の登録レコードを取得する
//	 * @return 店員休日時間登録用のDTOリスト
//	 * @throws ParseException
//	 */
//	private List<HaUserHolidayTimeDto> getUpdateWorkTimeWeekDayDto() throws ParseException {
//		Date dtendDate = GrDate.strToDate2(this.endDate + "/01");
//		dtendDate = GrDate.addMonth(dtendDate, 1);
//		dtendDate = GrDate.addDate(dtendDate, -1);
//
//		Date dtstartDate = GrDate.strToDate2(this.startDate + "/01");
//
//		Timestamp end = GrDate.dateToTimestamp(dtendDate);
//		Timestamp start = GrDate.dateToTimestamp(dtstartDate);
//
//		this.sDate = dtstartDate;
//
//		Calendar cl = GrDate.cnvTimestamp2Calendar(start);
//
//		List<HaUserHolidayTimeDto> rtnList = new ArrayList<HaUserHolidayTimeDto>();
//		if (this.nichiyou) {
//			while (end == null || GrDate.calendarToTimestamp(cl).before(end)) {
//				HaUserHolidayTimeDto dto = this.getUpdateWorkTimeWeekDayDtoOneWeek("1");
//				if (dto != null) rtnList.add(dto);
//				cl.add(Calendar.DATE, 1);
//				this.sDate = GrDate.addDate(this.sDate, 1);
//			}
//		}
//		if (this.getsuyou) {
//			while (end == null || GrDate.calendarToTimestamp(cl).before(end)) {
//				HaUserHolidayTimeDto dto = this.getUpdateWorkTimeWeekDayDtoOneWeek("2");
//				if (dto != null) rtnList.add(dto);
//				cl.add(Calendar.DATE, 1);
//				this.sDate = GrDate.addDate(this.sDate, 1);
//			}
//		}
//		if (this.kayou) {
//			while (end == null || GrDate.calendarToTimestamp(cl).before(end)) {
//				HaUserHolidayTimeDto dto = this.getUpdateWorkTimeWeekDayDtoOneWeek("3");
//				if (dto != null) rtnList.add(dto);
//				cl.add(Calendar.DATE, 1);
//				this.sDate = GrDate.addDate(this.sDate, 1);
//			}
//		}
//		if (this.suiyou) {
//			while (end == null || GrDate.calendarToTimestamp(cl).before(end)) {
//				HaUserHolidayTimeDto dto = this.getUpdateWorkTimeWeekDayDtoOneWeek("4");
//				if (dto != null) rtnList.add(dto);
//				cl.add(Calendar.DATE, 1);
//				this.sDate = GrDate.addDate(this.sDate, 1);
//			}
//		}
//		if (this.mokuyou) {
//			while (end == null || GrDate.calendarToTimestamp(cl).before(end)) {
//				HaUserHolidayTimeDto dto = this.getUpdateWorkTimeWeekDayDtoOneWeek("5");
//				if (dto != null) rtnList.add(dto);
//				cl.add(Calendar.DATE, 1);
//				this.sDate = GrDate.addDate(this.sDate, 1);
//			}
//		}
//		if (this.kinyou) {
//			while (end == null || GrDate.calendarToTimestamp(cl).before(end)) {
//				HaUserHolidayTimeDto dto = this.getUpdateWorkTimeWeekDayDtoOneWeek("6");
//				if (dto != null) rtnList.add(dto);
//				cl.add(Calendar.DATE, 1);
//				this.sDate = GrDate.addDate(this.sDate, 1);
//			}
//		}
//		if (this.doyou) {
//			while (end == null || GrDate.calendarToTimestamp(cl).before(end)) {
//				HaUserHolidayTimeDto dto = this.getUpdateWorkTimeWeekDayDtoOneWeek("7");
//				if (dto != null) rtnList.add(dto);
//				cl.add(Calendar.DATE, 1);
//				this.sDate = GrDate.addDate(this.sDate, 1);
//			}
//		}
//		return rtnList;
//	}

//	/**
//	 * 出退勤時間追加・曜日指定の登録レコードを取得する
//	 * @param weekDayCd 対象週コード
//	 * @return 店員休日時間登録用のDTO
//	 * @throws ParseException
//	 */
//	private HaUserHolidayTimeDto getUpdateWorkTimeWeekDayDtoOneWeek(String weekDayCd) throws ParseException {
//		Calendar cal = Calendar.getInstance();
//		cal.set(Calendar.HOUR_OF_DAY, 0);
//		cal.set(Calendar.MINUTE, 0);
//		cal.set(Calendar.SECOND, 0);
//		cal.set(Calendar.MILLISECOND, 0);
//		Timestamp nowTime = new Timestamp(cal.getTimeInMillis());
//
//		HaUserHolidayTimeDto rtn = new HaUserHolidayTimeDto();
//		rtn.setCompanyCd(this.companyCd);
//		rtn.setHuhOfficeCd(this.officeCd);
//		rtn.setHuhUserId(this.siftAddItems.get(this.siftAddIndex).getStaffId());
//		rtn.setHuhHolidayFlg(false);
//		rtn.setHuhDayWeekFlg(false);
//		rtn.setHuhDay(GrDate.dateToTimestamp(this.sDate));
//		if(rtn.getHuhDay().before(nowTime)) rtn.setHuhDay(nowTime);
//		if (this.dai1 || this.dai2 || this.dai3 || this.dai4 || this.dai5) {
//			rtn.setHuhEveryWeekFlg(false);
//		} else {
//			rtn.setHuhEveryWeekFlg(true);
//		}
//
//		rtn.setHuhFirstWeekFlg(this.dai1);
//		rtn.setHuhSecondWeekFlg(this.dai2);
//		rtn.setHuhThirdWeekFlg(this.dai3);
//		rtn.setHuhFourthWeekFlg(this.dai4);
//		rtn.setHuhFifthWeekFlg(this.dai5);
//		rtn.setHuhWeekCd(weekDayCd);
//		rtn.setHuhWorkStartTime(this.getStringToTime(this.work_start_time_hour, this.work_start_time_minute));
//		rtn.setHuhWorkEndTime(this.getStringToTime(this.work_end_time_hour, this.work_end_time_minute));
//
//		rtn.setWorkDayFlg(false);
//		rtn.setWeekDayFlg(true);
//		rtn.setHoliDayFlg(false);
//
//		if(!this.impossible_first_start_time_hour.equals( "00" )) {
//			rtn.setHuhReservationImpossibleFirstFlg(true);
//			rtn.setHuhReservationImpossibleFirstStartTime(this.getStringToTime(this.impossible_first_start_time_hour, this.impossible_first_start_time_minute));
//			rtn.setHuhReservationImpossibleFirstEndTime(this.getStringToTime(this.impossible_first_end_time_hour, this.impossible_first_end_time_minute));
//		} else {
//			rtn.setHuhReservationImpossibleFirstFlg(false);
//			rtn.setHuhReservationImpossibleFirstStartTime(null);
//			rtn.setHuhReservationImpossibleFirstEndTime(null);
//		}
//
//		if(!this.impossible_second_start_time_hour.equals( "00" )) {
//			rtn.setHuhReservationImpossibleSecondFlg(true);
//			rtn.setHuhReservationImpossibleSecondStartTime(this.getStringToTime(this.impossible_second_start_time_hour, this.impossible_second_start_time_minute));
//			rtn.setHuhReservationImpossibleSecondEndTime(this.getStringToTime(this.impossible_second_end_time_hour, this.impossible_second_end_time_minute));
//		} else {
//			rtn.setHuhReservationImpossibleSecondFlg(false);
//			rtn.setHuhReservationImpossibleSecondStartTime(null);
//			rtn.setHuhReservationImpossibleSecondEndTime(null);
//		}
//
//		// 勤怠管理有効時に登録するデータの登録
//		setHaUserHolidayTimeOfAttendanceData(rtn);
//
//		rtn.setRegUser(this.siftAddItems.get(this.siftAddIndex).getStaffId());
//		rtn.setRegDate(new Timestamp(System.currentTimeMillis()));
//		rtn.setUpdUser(this.siftAddItems.get(this.siftAddIndex).getStaffId());
//		rtn.setUpdDate(new Timestamp(System.currentTimeMillis()));
//		rtn.setSyncKeyDate(new Timestamp(System.currentTimeMillis()));
//		rtn.setSyncKbn("0");
//
//		if(null != this.endDate) {
//			Date dtendDate = GrDate.strToDate2(this.endDate + "/01");
//			dtendDate = GrDate.addMonth(dtendDate, 1);
//			dtendDate = GrDate.addDate(dtendDate, -1);
//			rtn.setHuhEndDay(GrDate.dateToTimestamp(dtendDate));
//		} else {
//			rtn.setHuhEndDay(null);
//		}
//
//		// huh_dayを最初にスケジュールが発生する日付に矯正する。
//		Timestamp startTs = getFirstActiveDate(
//				rtn.getHuhDay(),
//				rtn.getHuhEndDay(),
//				rtn.getHuhEveryWeekFlg(),
//				rtn.getHuhFirstWeekFlg(),
//				rtn.getHuhSecondWeekFlg(),
//				rtn.getHuhThirdWeekFlg(),
//				rtn.getHuhFourthWeekFlg(),
//				rtn.getHuhFifthWeekFlg(),
//				Integer.parseInt(rtn.getHuhWeekCd())
//				);
//		if (startTs == null) {
//			// 有効な日付が１件も存在しない場合は登録しない。
//			return null;
//		}
//		rtn.setHuhDay(startTs);
//
//		this.sDate = GrDate.timestampToDate(startTs);
//		return rtn;
//	}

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
//		if(GrStr.isBlank(startHour) ||
//		   GrStr.isBlank(startMinute) ||
//		   GrStr.isBlank(endHour)   ||
//		   GrStr.isBlank(endMinute) ) {
//		   return false;
//		}
//
//		// 開始(時)が終了(時)よりも大きい場合
//		Integer startHourInt = Integer.parseInt(startHour);
//		Integer endHourInt   = Integer.parseInt(endHour);
//		if ( startHourInt ==  endHourInt ) {
//			return false;
//		} else if(startHourInt >  endHourInt ) {
//			if ("00".equals(endHour)
//					|| "00".equals(endMinute)) {
//				if ((startHour + startMinute).compareTo(endHour + endMinute) > 0) {
//					return false;
//				}
//				// 終了時刻が"00:00"ならチェックなし（開始時刻が何時でも問題ないため）
//			}
//		}
//
//		Integer startTimeInt = Integer.parseInt(startMinute);
//		Integer endTimeInt   = Integer.parseInt(endMinute);
//		// 同時刻が設定されている場合は分で比較
//		if( startHourInt == endHourInt ) {
//			if( startTimeInt ==  endTimeInt) {
//				return false;
//			} else if ( startTimeInt <  endTimeInt) {
//				return false;
//			}
//		}
//		return true;
//	}

	/**
	 * 設定期間をチェックする
	 * @return
	 */
	private boolean checkMonthTerm() {
		if(null == this.startDate) return false;

		if (false == this.enableModifyPastWorkShift) {
			// 開始日付が過去日付の場合
			if (GrDate.checkTime(GrDate.rdownTimestamp(nowDate, "HOUR"), this.startDate)) {
				return false;
			}
		}

		if(null != this.endDate) {

			// 終了日が開始日より過去の場合は、エラー
			if (GrDate.checkTime(this.startDate, this.endDate)) {
				return false;
			}

			//開始日と終了日が同じ
			if (this.startDate.compareTo(this.endDate) == 0) {
				return false;
			}
		}

		return true;
	}

	/**
	 * 曜日チェックボックスに1つでもチェックが入っているかチェックする
	 * @return true:OK,false:NG
	 */
	private boolean checkWeekDaySokan() {

		if (this.getsuyou) {
			return true;
		}
		if (this.kayou) {
			return true;
		}
		if (this.suiyou) {
			return true;
		}
		if (this.mokuyou) {
			return true;
		}
		if (this.kinyou) {
			return true;
		}
		if (this.doyou) {
			return true;
		}
		if (this.nichiyou) {
			return true;
		}
		return false;
	}

	/**
	 * 週チェックボックスに1つでもチェックが入っているかチェックする
	 * @return true:OK,false:NG
	 */
	private boolean checkWeekSokan() {

		if (this.maisyu) {
			return true;
		}
		if (this.dai1) {
			return true;
		}
		if (this.dai2) {
			return true;
		}
		if (this.dai3) {
			return true;
		}
		if (this.dai4) {
			return true;
		}
		if (this.dai5) {
			return true;
		}
		return false;
	}

	/**
	 * 削除
	 */
	public Class doDelete() {

		this.siftAddItems.remove(this.siftAddIndex);

		return null;
	}

	/**
	 * 特定曜日設定用スタッフリストの削除ボタン押下
	 * @return
	 */
	public Class<?> doDeleteSpecific() {

        this.siftAddSpecificItems.remove(this.siftAddSpecificIndex);

		return null;
	}

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * 日付指定用
	 *
	 * @return
	 */
	public String getdoDeleteLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma090B10Form:siftAddItems:" + this.siftAddIndex + ":doDelete');";
	}

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * 特定曜日指定用
	 *
	 * @return
	 */
	public String getdoDeleteSpecificLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma090B10Form:siftAddSpecificItems:" + this.siftAddSpecificIndex + ":doDeleteSpecific');";
	}

	/**
	 * 日付 ソートボタン処理
	 * @return
	 */
	public Class<?> doLiveMembersSort() throws Exception {


		if (SORT_DATE_ASC.equals(this.sortType090B12)) {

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
	 * Itemsチェック(更新用のため)
	 * @return
	 */
	public boolean isNullItems() {

		if(this.sPatternAddItems == null){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 日付ソートボタン処理
	 * @return
	 */
	public Class doDateSort() throws Exception {

		this.sortType090B12 = true == SORT_DATE_ASC.equals( this.sortType090B12 ) ? SORT_DATE_DESC : SORT_DATE_ASC;

		if (SORT_DATE_ASC.equals( this.sortType090B12 )) {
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

		return true == SORT_DATE_ASC.equals( this.sortType090B12 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 日付ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDateSortDescStyle(){

		return true == SORT_DATE_DESC.equals( this.sortType090B12 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * スタッフ名ソートボタン処理
	 * @return
	 */
	public Class doStaffSort() throws Exception {

		this.sortType090B12 = true == SORT_STAFF_ASC.equals( this.sortType090B12 ) ? SORT_STAFF_DESC : SORT_STAFF_ASC;

		//日付設定
		if (this.daySetting) {
    		if (SORT_STAFF_ASC.equals( this.sortType090B12 )) {
    			Collections.sort(this.siftAddItems, new StaffShiftNameComparator(StaffShiftNameComparator.SortOrder.ASC));
    		} else {
    			Collections.sort(this.siftAddItems, new StaffShiftNameComparator(StaffShiftNameComparator.SortOrder.DESC));
    		}
		} else {
		//特定曜日設定
    		if (SORT_STAFF_ASC.equals( this.sortType090B12 )) {
    			Collections.sort(this.siftAddSpecificItems, new StaffShiftNameComparator(StaffShiftNameComparator.SortOrder.ASC));
    		} else {
    			Collections.sort(this.siftAddSpecificItems, new StaffShiftNameComparator(StaffShiftNameComparator.SortOrder.DESC));
    		}
		}

		return null;
	}

	/**
	 * スタッフ名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getStaffSortAscStyle(){

		return true == SORT_STAFF_ASC.equals( this.sortType090B12 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * スタッフ名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getStaffSortDescStyle(){

		return true == SORT_STAFF_DESC.equals( this.sortType090B12 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 日付指定用
	 *
	 * @return　cssのクラス名
	 */
	public String getsiftSpecificAddrowStyleClass() {
		return (this.siftAddSpecificIndex + 1) % 2 == 0 ? "" : HmConst.CLASS_TABLE_ALT;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 日付指定用
	 *
	 * @return　cssのクラス名
	 */
	public String getsiftAddrowStyleClass() {
		return (this.siftAddIndex + 1) % 2 == 0 ? "" : HmConst.CLASS_TABLE_ALT;
	}

	/**
	 * 日付の曜日
	 * @return
	 */
	public String gethuhDayWeek() {
		return GrDate.getDayOfWeek(this.siftAddSpecificItems.get(this.siftAddSpecificIndex).getHuhDay());
	}
}
