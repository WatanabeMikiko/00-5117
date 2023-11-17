package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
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
import jp.co.groony.hm.dao.ShiftPatternDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.ShiftColorMapDto;
import jp.co.groony.hm.dto.ShiftPatternDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * シフトパターン追加画面
 *
 * @author a.satou
 */
public class Hmma090B0Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 定数 */
	/*----------------------------------------------*/
//	/**
//	 * 画面ID
//	 */
//	private static final String PAGE_ID = "hmma_hmma090_hmma090B0";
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
	@Required(target = "doUpdate")
	public Integer shift_pattern_cd;

	/**
	 * 名称
	 */
	@PageScope
	@Required(target = "doUpdate")
	public String shift_pattern_nm;

	/**
	 * 色
	 */
	@PageScope
	@Required(target = "doUpdate")
	public Integer color_map_cd;

	/**
	 * 並び順
	 */
	@PageScope
	@Required(target = "doUpdate")
	@LongRange(minimum = 0, maximum = 999, target = "doUpdate")
	public Integer disp_order;

	/**
	 * 出勤時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp work_start_time;


	/**
	 * 出勤時刻（時分）
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp huhWorkStartTime;

	/**
	 * 退勤時刻（時分）
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp huhWorkEndTime;

	/**
	 * 休憩開始時刻（時分）
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp huhRestStartTime;

	/**
	 * 休憩終了時刻（時分）
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp huhRestEndTime;

	/**
	 * 休憩2開始時刻（時分）
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp huhRestStartTime2;

	/**
	 * 休憩2終了時刻（時分）
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp huhRestEndTime2;

	/**
	 * 休憩3開始時刻（時分）
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp huhRestStartTime3;

	/**
	 * 休憩3終了時刻（時分）
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp huhRestEndTime3;

	/**
	 * 折衝・その他開始時刻（時分）
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp huhOtherStartTime;

	/**
	 * 折衝・その他終了時刻（時分）
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp huhOtherEndTime;

	/**
	 * 予約不可開始時刻1（時分）
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp huhReservationImpossibleFirstStartTime;

	/**
	 * 予約不可終了時刻1（時分）
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp huhReservationImpossibleFirstEndTime;

	/**
	 * 予約不可開始時刻2（時分）
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp huhReservationImpossibleSecondStartTime;

	/**
	 * 予約不可終了時刻2（時分）
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp huhReservationImpossibleSecondEndTime ;

	/**
	 * シフトパターン名
	 */
	@PageScope
	@LongRange(target = "doInsert")
	public String shiftPatternNm;

	/**
	 * 出勤時刻（時）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String work_start_time_hour;

	/**
	 * 出勤時刻（分）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String work_start_time_minute;

	/**
	 * 退勤時刻
	 */
	@PageScope
	@LongRange(target = "doInsert")
	public Timestamp work_end_time;

	/**
	 * 退勤時刻（時）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String work_end_time_hour;

	/**
	 * 退勤時刻（分）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String work_end_time_minute;

	/**
	 * 休憩開始時刻
	 */
	@PageScope
	@LongRange(target = "doInsert")
	public Timestamp rest_start_time;

	/**
	 * 休憩2開始時刻
	 */
	@PageScope
	@LongRange(target = "doInsert")
	public Timestamp rest_start_time2;

	/**
	 * 休憩3開始時刻
	 */
	@PageScope
	@LongRange(target = "doInsert")
	public Timestamp rest_start_time3;

	/**
	 * 休憩開始時刻（時）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String rest_start_time_hour;

	/**
	 * 休憩開始時刻（分）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String rest_start_time_minute;

	/**
	 * 休憩2開始時刻（時）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String rest_start_time2_hour;

	/**
	 * 休憩2開始時刻（分）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String rest_start_time2_minute;

	/**
	 * 休憩3開始時刻（時）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String rest_start_time3_hour;

	/**
	 * 休憩3開始時刻（分）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String rest_start_time3_minute;

	/**
	 * 休憩終了時刻
	 */
	@PageScope
	@LongRange(target = "doInsert")
	public Timestamp rest_end_time;

	/**
	 * 休憩2終了時刻
	 */
	@PageScope
	@LongRange(target = "doInsert")
	public Timestamp rest_end_time2;

	/**
	 * 休憩3終了時刻
	 */
	@PageScope
	@LongRange(target = "doInsert")
	public Timestamp rest_end_time3;

	/**
	 * 休憩終了時刻（時）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String rest_end_time_hour;

	/**
	 * 休憩終了時刻（分）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String rest_end_time_minute;

	/**
	 * 休憩2終了時刻（時）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String rest_end_time2_hour;

	/**
	 * 休憩2終了時刻（分）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String rest_end_time2_minute;

	/**
	 * 休憩3終了時刻（時）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String rest_end_time3_hour;

	/**
	 * 休憩3終了時刻（分）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String rest_end_time3_minute;

	/**
	 * 折衝・その他開始時刻
	 */
	@PageScope
	@LongRange(target = "doInsert")
	public Timestamp other_start_time;

	/**
	 * 折衝・その他開始時刻（時）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String other_start_time_hour;

	/**
	 * 折衝・その他開始時刻（分）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String other_start_time_minute;

	/**
	 * 折衝・その他終了時刻
	 */
	@PageScope
	@LongRange(target = "doInsert")
	public Timestamp other_end_time;

	/**
	 * 折衝・その他終了時刻（時）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String other_end_time_hour;

	/**
	 * 折衝・その他終了時刻（分）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String other_end_time_minute;

	/**
	 * 予約不可開始時刻１
	 */
	@PageScope
	@LongRange(target = "doInsert")
	public Timestamp impossible_first_start_time;

	/**
	 * 予約不可開始時刻1（時）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String impossible_first_start_time_hour;

	/**
	 * 予約不可開始時刻1（分）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String impossible_first_start_time_minute;

	/**
	 * 予約不可終了時刻１
	 */
	@PageScope
	@LongRange(target = "doInsert")
	public Timestamp impossible_first_end_time;

	/**
	 * 予約不可終了時刻1（時）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String impossible_first_end_time_hour;

	/**
	 * 予約不可終了時刻1（分）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String impossible_first_end_time_minute;

	/**
	 * 予約不可開始時刻２
	 */
	@PageScope
	@LongRange(target = "doInsert")
	public Timestamp impossible_second_start_time;

	/**
	 * 予約不可開始時刻2（時）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String impossible_second_start_time_hour;

	/**
	 * 予約不可開始時刻2（分）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String impossible_second_start_time_minute;

	/**
	 * 予約不可終了時刻２
	 */
	@PageScope
	@LongRange(target = "doInsert")
	public Timestamp impossible_second_end_time;

	/**
	 * 予約不可終了時刻2（時）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String impossible_second_end_time_hour;

	/**
	 * 予約不可終了時刻2（分）
	 */
	@PageScope
	@Required
	@LongRange(target = "doInsert")
	public String impossible_second_end_time_minute;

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
	 * 出勤開始時刻hourマップ
	 */
	@PageScope
	public List<FormListDto> work_start_time_hourItems;

	/**
	 * 出勤開始時刻minuteマップ
	 */
	@PageScope
	public List<FormListDto> work_start_time_minuteItems;

	/**
	 * 退勤時刻hourマップ
	 */
	@PageScope
	public List<FormListDto> work_end_time_hourItems;

	/**
	 * 退勤時刻minuteマップ
	 */
	@PageScope
	public List<FormListDto> work_end_time_minuteItems;

	/**
	 * 休憩開始時刻hourマップ
	 */
	@PageScope
	public List<FormListDto> rest_start_time_hourItems;

	/**
	 * 休憩開始時刻minuteマップ
	 */
	@PageScope
	public List<FormListDto> rest_start_time_minuteItems;

	/**
	 * 休憩終了時刻hourマップ
	 */
	@PageScope
	public List<FormListDto> rest_end_time_hourItems;

	/**
	 * 休憩終了時刻minuteマップ
	 */
	@PageScope
	public List<FormListDto> rest_end_time_minuteItems;

	/**
	 * 休憩2開始時刻hourマップ
	 */
	@PageScope
	public List<FormListDto> rest_start_time2_hourItems;

	/**
	 * 休憩2開始時刻minuteマップ
	 */
	@PageScope
	public List<FormListDto> rest_start_time2_minuteItems;

	/**
	 * 休憩2終了時刻hourマップ
	 */
	@PageScope
	public List<FormListDto> rest_end_time2_hourItems;

	/**
	 * 休憩2終了時刻minuteマップ
	 */
	@PageScope
	public List<FormListDto> rest_end_time2_minuteItems;

	/**
	 * 休憩3開始時刻hourマップ
	 */
	@PageScope
	public List<FormListDto> rest_start_time3_hourItems;

	/**
	 * 休憩3開始時刻minuteマップ
	 */
	@PageScope
	public List<FormListDto> rest_start_time3_minuteItems;

	/**
	 * 休憩3終了時刻hourマップ
	 */
	@PageScope
	public List<FormListDto> rest_end_time3_hourItems;

	/**
	 * 休憩3終了時刻minuteマップ
	 */
	@PageScope
	public List<FormListDto> rest_end_time3_minuteItems;

	/**
	 * 折衝・その他開始時刻hourマップ
	 */
	@PageScope
	public List<FormListDto> other_start_time_hourItems;

	/**
	 * 折衝・その他開始時刻minuteマップ
	 */
	@PageScope
	public List<FormListDto> other_start_time_minuteItems;

	/**
	 * 折衝・その他終了時刻hourマップ
	 */
	@PageScope
	public List<FormListDto> other_end_time_hourItems;

	/**
	 * 折衝・その他終了時刻minuteマップ
	 */
	@PageScope
	public List<FormListDto> other_end_time_minuteItems;

	/**
	 * 予約不可開始時刻1hourマップ
	 */
	@PageScope
	public List<FormListDto> impossible_first_start_time_hourItems;

	/**
	 * 予約不可開始時刻1minuteマップ
	 */
	@PageScope
	public List<FormListDto> impossible_first_start_time_minuteItems;

	/**
	 * 予約不可終了時刻1hourマップ
	 */
	@PageScope
	public List<FormListDto> impossible_first_end_time_hourItems;

	/**
	 * 予約不可終了時刻1minuteマップ
	 */
	@PageScope
	public List<FormListDto> impossible_first_end_time_minuteItems;

	/**
	 * 予約不可開始時刻2hourマップ
	 */
	@PageScope
	public List<FormListDto> impossible_second_start_time_hourItems;

	/**
	 * 予約不可開始時刻2minuteマップ
	 */
	@PageScope
	public List<FormListDto> impossible_second_start_time_minuteItems;

	/**
	 * 予約不可終了時刻2hourマップ
	 */
	@PageScope
	public List<FormListDto> impossible_second_end_time_hourItems;

	/**
	 * 予約不可終了時刻2minuteマップ
	 */
	@PageScope
	public List<FormListDto> impossible_second_end_time_minuteItems;

	/**
	 * シフトパターン一覧
	 */
	@SubapplicationScope
	public List<FormListDto> shiftPatternItems;
	/**
	 * シフトパターンインデックス
	 */
	@SubapplicationScope
	public int shiftPatternIndex;
	/**
	 * シフトパターン
	 */
	@Required
	@PageScope
	public String shiftPattern;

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
	 * シフト追加[日付指定]リスト
	 * siftAddItemsをスタッフで名寄せしたもの。特定曜日設定で使用する
	 * PageScopeでは、ダイアログ（設定済みの日付が選択されています）を出すと値が消えるのでSubapplicationScopeにした
	 */
	@SubapplicationScope
	public List<HaUserHolidayTimeDto> siftAddSpecificItems;
	@PageScope
	public int siftAddSpecificIndex;

	/**
	 * シフト追加[日付指定]INDEX
	 */
	@PageScope
	public boolean updateFlg;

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
	 * シフトパターン一覧
	 */
	@SubapplicationScope
	public List<ShiftPatternDto> shiftPatternAddItems;

	/**
	 * シフトパターン一覧 インデックス
	 */
	@PageScope
	public int shiftPatternAddIndex;

	/**
	 * シフトパターンDAO
	 */
	public ShiftPatternDao shiftPatternDao;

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
	 * シフトパターン追加[編集]リスト
	 */
	@SubapplicationScope
	public List<HaUserHolidayTimeDto> sPatternAddItems;

	/**
	 * シフトパターン追加[編集]INDEX
	 */
	@SubapplicationScope
	public int sPatternAddIndex;

	/**
	 * 日付追加フラグ
	 */
	@PageScope
	public boolean daySetting;

	/**
	 * tochar フォーマット文字列 年月日
	 */
	public static final String FORMAT_YYYYMMDD = "yyyy/MM/dd";

//	/**
//	 * 時間型のフォーマット
//	 */
//	private static final String TIME_FORMAT = "HH:mm";
	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	public List<FormListDto> hourList;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 一覧画面のソートタイプ
	 */
	@PageScope
	public String sortType090B0;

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
	@PageScope
	public boolean editFlg;

	/**
	 * シフトパターンDTO
	 */
	@PageScope
	public ShiftPatternDto targetShiftPatternDto;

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
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma090B0Logic hmma090B0Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		//if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
		//	throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		//}
		this.daySetting = true;
		this.nowDate = new Timestamp(System.currentTimeMillis());

		//初期ソート順
		if (GrStr.isBlank(this.sortType090B0)) {
			this.sortType090B0 = SORT_DATE_ASC;
			Collections.sort(this.siftAddItems, new StaffShiftDateComparator(StaffShiftDateComparator.SortOrder.ASC));
		}

		if (this.siftAddSpecificItems != null) {
			this.siftAddSpecificItems.clear();
			this.siftAddSpecificItems = null;
		}

		this.shiftPatternItems = hmma090B0Logic.getShiftPattern(this);

		// シフトパターン色マップリスト取得
		this.color_map_cdItems =hmma090B0Logic.getShiftColorMapList();

		// 時刻のデフォルトのリストを設定
		this.work_start_time_hourItems = hmma090B0Logic.getHourMapList();
		this.work_start_time_minuteItems = hmma090B0Logic.getMinuteMapList();
		this.work_end_time_hourItems = hmma090B0Logic.getHourMapList();
		this.work_end_time_minuteItems = hmma090B0Logic.getMinuteMapList();
		this.rest_start_time_hourItems = hmma090B0Logic.getHourMapList();
		this.rest_start_time_minuteItems = hmma090B0Logic.getMinuteMapList();
		this.rest_end_time_hourItems = hmma090B0Logic.getHourMapList();
		this.rest_end_time_minuteItems = hmma090B0Logic.getMinuteMapList();
		this.rest_start_time2_minuteItems = hmma090B0Logic.getMinuteMapList();
		this.rest_end_time2_hourItems = hmma090B0Logic.getHourMapList();
		this.rest_end_time2_minuteItems = hmma090B0Logic.getMinuteMapList();
		this.rest_start_time3_minuteItems = hmma090B0Logic.getMinuteMapList();
		this.rest_end_time3_hourItems = hmma090B0Logic.getHourMapList();
		this.rest_end_time3_minuteItems = hmma090B0Logic.getMinuteMapList();
		this.other_start_time_hourItems = hmma090B0Logic.getHourMapList();
		this.other_start_time_minuteItems = hmma090B0Logic.getMinuteMapList();
		this.other_end_time_hourItems = hmma090B0Logic.getHourMapList();
		this.other_end_time_minuteItems = hmma090B0Logic.getMinuteMapList();
		this.impossible_first_start_time_hourItems = hmma090B0Logic.getHourMapList();
		this.impossible_first_start_time_minuteItems = hmma090B0Logic.getMinuteMapList();
		this.impossible_first_end_time_hourItems = hmma090B0Logic.getHourMapList();
		this.impossible_first_end_time_minuteItems = hmma090B0Logic.getMinuteMapList();
		this.impossible_second_start_time_hourItems = hmma090B0Logic.getHourMapList();
		this.impossible_second_start_time_minuteItems = hmma090B0Logic.getMinuteMapList();
		this.impossible_second_end_time_hourItems = hmma090B0Logic.getHourMapList();
		this.impossible_second_end_time_minuteItems = hmma090B0Logic.getMinuteMapList();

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
	 * シフト管理画面遷移
	 * @return
	 */
	public Class<?> doHmma09086() {

		//チェックを残すためfalseをセット
		this.returnOK = false;
		return Hmma09087Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma090B0Page.class;
	}

	private ShiftPatternDto getShiftPatternDetail(Integer shiftPatternCd ){
		ShiftPatternDto dto = shiftPatternDao.selectById(shiftPatternCd);
		return dto;
	}

	/**
	 * 一括反映ボタンクリック
	 *
	 * @return
	 * @throws ParseException
	 */
	public Class doSelect() throws ParseException {

		if(this.shiftPattern.equals("-1")){
			throw new SRuntimeException("Eapp1965");
		}

		// 一括設定のためItamsリセット
		this.siftAddIndex = 0;

		// 表示データ取得
		ShiftPatternDto dto = this.getShiftPatternDetail(Integer.parseInt(this.shiftPattern));

		this.shiftPattern = Integer.toString(dto.getShift_pattern_cd());
		this.shift_pattern_cd = dto.getShift_pattern_cd();
		this.companyCd = dto.getCompany_cd();
		this.shift_pattern_nm = dto.getShift_pattern_nm();
		this.color_map_cd = dto.getColor_map_cd();
		this.disp_order = dto.getDisp_order();
		this.work_start_time = dto.getWork_start_time();
		this.work_end_time = dto.getWork_end_time();
		this.rest_start_time = dto.getRest_start_time();
		this.rest_end_time = dto.getRest_end_time();
		this.rest_start_time2 = dto.getRest_start_time2();
		this.rest_end_time2 = dto.getRest_end_time2();
		this.rest_start_time3 = dto.getRest_start_time3();
		this.rest_end_time3 = dto.getRest_end_time3();
		this.other_start_time = dto.getOther_start_time();
		this.other_end_time = dto.getOther_end_time();
		this.impossible_first_start_time = dto.getImpossible_first_start_time();
		this.impossible_first_end_time = dto.getImpossible_first_end_time();
		this.impossible_second_start_time = dto.getImpossible_second_start_time();
		this.impossible_second_end_time = dto.getImpossible_second_end_time();

		for(int i = this.siftAddIndex ; i < this.siftAddItems.size() ; i++){

			HaUserHolidayTimeDto sftRec = getShiftPatternWorkTimeDto();
			this.siftAddItems.set(this.siftAddIndex, sftRec);
			this.siftAddIndex++;
		}
		this.siftAddIndex = 0;

		//一覧画面に遷移
		return null;
	}

	/**
	 * シフトパターン選択
	 *
	 * @return
	 * @throws ParseException
	 */
	public Class doChange() throws ParseException {

		if(!this.siftAddItems.get(this.siftAddIndex).getShiftPattern().equals("-1")){
			// 表示データ取得
			ShiftPatternDto dto = this.getShiftPatternDetail(Integer.parseInt(this.siftAddItems.get(this.siftAddIndex).getShiftPattern()));

			this.shiftPattern = Integer.toString(dto.getShift_pattern_cd());
			this.shift_pattern_cd = dto.getShift_pattern_cd();
			this.companyCd = dto.getCompany_cd();
			this.shift_pattern_nm = dto.getShift_pattern_nm();
			this.color_map_cd = dto.getColor_map_cd();
			this.disp_order = dto.getDisp_order();
			this.work_start_time = dto.getWork_start_time();
			this.work_end_time = dto.getWork_end_time();
			this.rest_start_time = dto.getRest_start_time();
			this.rest_end_time = dto.getRest_end_time();
			this.rest_start_time2 = dto.getRest_start_time2();
			this.rest_end_time2 = dto.getRest_end_time2();
			this.rest_start_time3 = dto.getRest_start_time3();
			this.rest_end_time3 = dto.getRest_end_time3();
			this.other_start_time = dto.getOther_start_time();
			this.other_end_time = dto.getOther_end_time();
			this.impossible_first_start_time = dto.getImpossible_first_start_time();
			this.impossible_first_end_time = dto.getImpossible_first_end_time();
			this.impossible_second_start_time = dto.getImpossible_second_start_time();
			this.impossible_second_end_time = dto.getImpossible_second_end_time();

			HaUserHolidayTimeDto sftRec = getShiftPatternWorkTimeDto();
			this.siftAddItems.set(this.siftAddIndex, sftRec);

		} else {
			this.shiftPattern = null;
			this.siftAddItems.get(this.siftAddIndex).setHuhWorkStartTime(null);
			this.siftAddItems.get(this.siftAddIndex).setHuhWorkEndTime(null);
			this.siftAddItems.get(this.siftAddIndex).setHuhRestStartTime(null);
			this.siftAddItems.get(this.siftAddIndex).setHuhRestEndTime(null);
			this.siftAddItems.get(this.siftAddIndex).setHuhRestStartTime2(null);
			this.siftAddItems.get(this.siftAddIndex).setHuhRestEndTime2(null);
			this.siftAddItems.get(this.siftAddIndex).setHuhRestStartTime3(null);
			this.siftAddItems.get(this.siftAddIndex).setHuhRestEndTime3(null);
			this.siftAddItems.get(this.siftAddIndex).setHuhOtherStartTime(null);
			this.siftAddItems.get(this.siftAddIndex).setHuhOtherEndTime(null);
			this.siftAddItems.get(this.siftAddIndex).setHuhReservationImpossibleFirstStartTime(null);
			this.siftAddItems.get(this.siftAddIndex).setHuhReservationImpossibleFirstEndTime(null);
			this.siftAddItems.get(this.siftAddIndex).setHuhReservationImpossibleSecondStartTime(null);
			this.siftAddItems.get(this.siftAddIndex).setHuhReservationImpossibleSecondEndTime(null);;
		}

		//一覧画面に遷移
		return null;
	}

//	/**
//	 * 特定曜日用 シフトパターン選択
//	 *
//	 * @return
//	 * @throws ParseException
//	 */
//	public Class doChangeSpecific() throws ParseException {
//
//		//特定曜日指定
//		if (!this.daySetting) {
//		// 表示データ取得
//			ShiftPatternDto dto = this.getShiftPatternDetail(Integer.parseInt(this.siftAddSpecificItems.get(this.siftAddSpecificIndex).getShiftPattern()));
//
//			this.shift_pattern_cd = dto.getShift_pattern_cd();
//			this.companyCd = dto.getCompany_cd();
//			this.shift_pattern_nm = dto.getShift_pattern_nm();
//			this.color_map_cd = dto.getColor_map_cd();
//			this.disp_order = dto.getDisp_order();
//			this.work_start_time = dto.getWork_start_time();
//			this.work_end_time = dto.getWork_end_time();
//			this.rest_start_time = dto.getRest_start_time();
//			this.rest_end_time = dto.getRest_end_time();
//			this.other_start_time = dto.getOther_start_time();
//			this.other_end_time = dto.getOther_end_time();
//			this.impossible_first_start_time = dto.getImpossible_first_start_time();
//			this.impossible_first_end_time = dto.getImpossible_first_end_time();
//			this.impossible_second_start_time = dto.getImpossible_second_start_time();
//			this.impossible_second_end_time = dto.getImpossible_second_end_time();
//
//			HaUserHolidayTimeDto sftRec = getShiftPatternWorkTimeDto();
//			this.siftAddSpecificItems.set(this.siftAddSpecificIndex, sftRec);
//		}
//
//		//一覧画面に遷移
//		return null;
//	}

	/**
	 * 出退勤時間追加・日付指定の登録レコードを取得する
	 * @return 店員休日時間登録用DTO
	 * @throws ParseException
	 */
	private HaUserHolidayTimeDto getShiftPatternWorkTimeDto() throws ParseException {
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
		rtn.setHuhWorkStartTime(this.work_start_time);
		rtn.setHuhWorkEndTime(this.work_end_time);
		rtn.setHuhRestStartTime(this.rest_start_time);
		rtn.setHuhRestEndTime(this.rest_end_time);
		rtn.setHuhRestStartTime2(this.rest_start_time2);
		rtn.setHuhRestEndTime2(this.rest_end_time2);
		rtn.setHuhRestStartTime3(this.rest_start_time3);
		rtn.setHuhRestEndTime3(this.rest_end_time3);
		rtn.setHuhOtherStartTime(this.other_start_time);
		rtn.setHuhOtherEndTime(this.other_end_time);

		rtn.setEditFlg(this.siftAddItems.get(this.siftAddIndex).isEditFlg());
		rtn.setShiftPattern(this.shiftPattern);
		rtn.setShiftPatternCd(this.shift_pattern_cd);
		rtn.setShiftPatternNm(this.shift_pattern_nm);

		if(this.impossible_first_start_time != null){
			rtn.setHuhReservationImpossibleFirstFlg(true);
			rtn.setHuhReservationImpossibleFirstStartTime(this.impossible_first_start_time);
			rtn.setHuhReservationImpossibleFirstEndTime(this.impossible_first_end_time);
		} else {
			rtn.setHuhReservationImpossibleFirstFlg(false);
			rtn.setHuhReservationImpossibleFirstStartTime(null);
			rtn.setHuhReservationImpossibleFirstEndTime(null);
		}

		if(this.impossible_second_start_time != null){
			rtn.setHuhReservationImpossibleSecondFlg(true);
			rtn.setHuhReservationImpossibleSecondStartTime(this.impossible_second_start_time);
			rtn.setHuhReservationImpossibleSecondEndTime(this.impossible_second_end_time);
		}else {
			rtn.setHuhReservationImpossibleSecondFlg(false);
			rtn.setHuhReservationImpossibleSecondStartTime(null);
			rtn.setHuhReservationImpossibleSecondEndTime(null);
		}

		rtn.setRegUser(this.getHansokuUserDto().getHaUserId());
		rtn.setRegDate(new Timestamp(System.currentTimeMillis()));
		rtn.setUpdUser(this.getHansokuUserDto().getHaUserId());
		rtn.setUpdDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKeyDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKbn("0");
		rtn.setStaffId(this.siftAddItems.get(this.siftAddIndex).getStaffId());
		rtn.setStaffName(this.siftAddItems.get(this.siftAddIndex).getStaffName());

		return rtn;

	}

	/**
	 * 出退勤時間追加・日付指定の登録レコードを取得する
	 * @return 店員休日時間登録用DTO
	 * @throws ParseException
	 */
	private HaUserHolidayTimeDto getShiftPatternUpdate() throws ParseException {

		HaUserHolidayTimeDto rtn = new HaUserHolidayTimeDto();

		// 表示データ取得
		ShiftPatternDto dto = this.getShiftPatternDetail(Integer.parseInt(this.siftAddItems.get(this.siftAddIndex).getShiftPattern()));

		this.shift_pattern_cd = dto.getShift_pattern_cd();
		this.companyCd = dto.getCompany_cd();
		this.shift_pattern_nm = dto.getShift_pattern_nm();
		this.color_map_cd = dto.getColor_map_cd();
		this.disp_order = dto.getDisp_order();
		this.work_start_time = dto.getWork_start_time();
		this.work_end_time = dto.getWork_end_time();
		this.rest_start_time = dto.getRest_start_time();
		this.rest_end_time = dto.getRest_end_time();
		this.rest_start_time2 = dto.getRest_start_time2();
		this.rest_end_time2 = dto.getRest_end_time2();
		this.rest_start_time3 = dto.getRest_start_time3();
		this.rest_end_time3 = dto.getRest_end_time3();
		this.other_start_time = dto.getOther_start_time();
		this.other_end_time = dto.getOther_end_time();
		this.impossible_first_start_time = dto.getImpossible_first_start_time();
		this.impossible_first_end_time = dto.getImpossible_first_end_time();
		this.impossible_second_start_time = dto.getImpossible_second_start_time();
		this.impossible_second_end_time = dto.getImpossible_second_end_time();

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

		rtn.setWorkDayFlg(true);
		rtn.setWeekDayFlg(false);
		rtn.setHoliDayFlg(false);

		rtn.setHuhWeekCd("0");
		rtn.setHuhWorkStartTime(this.work_start_time);
		rtn.setHuhWorkEndTime(this.work_end_time);
		rtn.setHuhRestStartTime(this.rest_start_time);
		rtn.setHuhRestEndTime(this.rest_end_time);
		rtn.setHuhRestStartTime2(this.rest_start_time2);
		rtn.setHuhRestEndTime2(this.rest_end_time2);
		rtn.setHuhRestStartTime3(this.rest_start_time3);
		rtn.setHuhRestEndTime3(this.rest_end_time3);
		rtn.setHuhOtherStartTime(this.other_start_time);
		rtn.setHuhOtherEndTime(this.other_end_time);

		rtn.setShiftPatternCd(this.shift_pattern_cd);
		rtn.setShiftPatternNm(this.shift_pattern_nm);

		if(this.impossible_first_start_time != null){
			rtn.setHuhReservationImpossibleFirstFlg(true);
			rtn.setHuhReservationImpossibleFirstStartTime(this.impossible_first_start_time);
			rtn.setHuhReservationImpossibleFirstEndTime(this.impossible_first_end_time);
		} else {
			rtn.setHuhReservationImpossibleFirstFlg(false);
			rtn.setHuhReservationImpossibleFirstStartTime(null);
			rtn.setHuhReservationImpossibleFirstEndTime(null);
		}

		if(this.impossible_second_start_time != null){
			rtn.setHuhReservationImpossibleSecondFlg(true);
			rtn.setHuhReservationImpossibleSecondStartTime(this.impossible_second_start_time);
			rtn.setHuhReservationImpossibleSecondEndTime(this.impossible_second_end_time);
		}else {
			rtn.setHuhReservationImpossibleSecondFlg(false);
			rtn.setHuhReservationImpossibleSecondStartTime(null);
			rtn.setHuhReservationImpossibleSecondEndTime(null);
		}

		rtn.setRegUser(this.getHansokuUserDto().getHaUserId());
		rtn.setRegDate(new Timestamp(System.currentTimeMillis()));
		rtn.setUpdUser(this.getHansokuUserDto().getHaUserId());
		rtn.setUpdDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKeyDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKbn("0");
		rtn.setStaffId(this.siftAddItems.get(this.siftAddIndex).getStaffId());
		rtn.setStaffName(this.siftAddItems.get(this.siftAddIndex).getStaffName());

		return rtn;

	}

	/**
	 * 保存ボタン押下
	 *
	 * @return Class
	 * @throws ParseException
	 */
	public Class<?> doInsertCheck() throws ParseException {

		this.overwriteCheckFlg = false;
		this.siftAddIndex = 0;
//		//日付指定
//		if (this.daySetting) {
		for(int i = this.siftAddIndex ; i < this.siftAddItems.size() ; i++){
			if(this.siftAddItems.get(this.siftAddIndex).getShiftPattern().equals("-1")){
				throw new SRuntimeException("Eapp1965");
			}
			this.siftAddIndex++;
		}
		//既存データチェック
		if (this.siftAddItems != null) {
			for (HaUserHolidayTimeDto haUserHolidayTimeDto : this.siftAddItems) {

    			if (!this.hmma090B0Logic.assignDateCheckDBRec(this.companyCd, this.officeCd, haUserHolidayTimeDto.getStaffId(),
    					GrDate.timestampToStr(haUserHolidayTimeDto.getHuhDay(), "yyyy/MM/dd"))) {

    				this.overwriteCheckFlg = true;
    				break;
    			}
    		}
		}

//		} else {
//
//    		// 設定期間のチェック
//    		if(!this.checkMonthTerm()) {
//    			throw new SRuntimeException("Eapp1954");
//    		}
//    		// 週相関チェック
//    		if (!this.checkWeekSokan()) {
//    			throw new SRuntimeException("Eapp1956");
//    		}
//    		// 相関チェック
//    		if (!this.checkWeekDaySokan()) {
//    			throw new SRuntimeException("Eapp1955");
//    		}
//
//			//既存データチェック
//    		if (this.siftAddSpecificItems != null) {
//    			for (HaUserHolidayTimeDto haUserHolidayTimeDto : this.siftAddSpecificItems) {
//
//    				if (!this.hmma090B0Logic.specificCheckDBRec(this.companyCd, this.officeCd, haUserHolidayTimeDto.getStaffId(), this.nowDate, this.startDate, this.endDate,
//            			this.maisyu, this.dai1, this.dai2, this.dai3, this.dai4, this.dai5, this.dai6,
//            			this.nichiyou, this.getsuyou, this.kayou, this.suiyou, this.mokuyou, this.kinyou, this.doyou)) {
//
//        				this.overwriteCheckFlg = true;
//        				break;
//    				}
//    			}
//    		}
//		}

		//既存データ有り
		if (this.overwriteCheckFlg) {
			return null;
		} else {
		//シフトパターン追加処理
			return doInsert();
		}
	}

	/**
	 * 保存ボタンクリック
	 *
	 * @return
	 * @throws ParseException
	 */
	public Class<?> doInsert() throws ParseException {

		if(this.siftAddItems.size() != 0){
			this.siftAddIndex = 0;
			for(int i = this.siftAddIndex ; i < this.siftAddItems.size() ; i++){

				HaUserHolidayTimeDto rec = this.getShiftPatternUpdate();
				this.siftAddItems.set(this.siftAddIndex, rec);
				this.siftAddIndex++;
//				//日付指定
//				if (this.daySetting) {

				//日付指定のレコードがあれば削除
				this.hmma090B0Logic.deleteAssignDateByHuhUserIdDay(this.companyCd, this.officeCd, rec.getStaffId(), rec.getHuhDay());

				//対象日付が特定曜日設定に含まれていれば、特定曜日設定の期間から対象日付を外す
				this.hmma090B0Logic.breakOffHaUserHolidayTime(this.companyCd, this.officeCd, rec.getStaffId(), rec.getHuhDay(), this.getHansokuUserDto().getHaUserId());

				//登録
				this.hmma090B0Logic.insertHaUserHolidayTime(rec);
			}

//						//特定曜日設定
//						} else {
//
//							if(this.siftAddSpecificItems != null){
//				    			for (HaUserHolidayTimeDto haUserHolidayTimeDto : this.siftAddSpecificItems) {
//
//				    				//特定曜日設定の期間に掛かるシフトデータを取消す
//				                	this.hmma090B0Logic.breakOffSpecificHaUserHolidayTime(this.companyCd, this.officeCd, haUserHolidayTimeDto.getStaffId(), this.nowDate, this.startDate, this.endDate,
//				            			this.maisyu, this.dai1, this.dai2, this.dai3, this.dai4, this.dai5, this.dai6,
//				            			this.nichiyou, this.getsuyou, this.kayou, this.suiyou, this.mokuyou, this.kinyou, this.doyou, this.getHansokuUserDto().getHaUserId());
//
//				    				//登録
//				    				List<HaUserHolidayTimeDto> recList = this.getShiftPatternWeekDayDto(haUserHolidayTimeDto);
//				    				for (HaUserHolidayTimeDto recShift : recList) {
//				        				this.hmma090B0Logic.insertHaUserHolidayTime(recShift);
//				    				}
//				    			}
//							}
//						}
//					} else {
//					this.siftAddIndex++;

		} else {
			throw new SRuntimeException("Eapp1962");
		}

		this.shiftTableRowIndex = 0;
		this.staffCellIndex= 0;
		this.shiftTableRowIndex = 0;
		this.staffCellIndex = 0;

		//リストクリア
		if (this.siftAddItems != null) {
			this.siftAddItems.clear();
			this.siftAddItems = null;
		}
//		if (this.siftAddSpecificItems != null) {
//			this.siftAddSpecificItems.clear();
//			this.siftAddSpecificItems = null;
//		}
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

//	/**
//	 * 休日追加・曜日指定の登録レコードを取得する
//	 * @return 店員休日時間登録用のDTOリスト
//	 * @throws ParseException
//	 */
//	private List<HaUserHolidayTimeDto> getShiftPatternWeekDayDto(HaUserHolidayTimeDto haUserHolidayTimeDto) throws ParseException {
//		List<HaUserHolidayTimeDto> rtnList = new ArrayList<HaUserHolidayTimeDto>();
//		if (this.nichiyou) {
//			rtnList.addAll(this.getHolidayWeekDayDtoOneWeek("1", haUserHolidayTimeDto.getStaffId()));
//		}
//		if (this.getsuyou) {
//			rtnList.addAll(this.getHolidayWeekDayDtoOneWeek("2", haUserHolidayTimeDto.getStaffId()));
//		}
//		if (this.kayou) {
//			rtnList.addAll(this.getHolidayWeekDayDtoOneWeek("3", haUserHolidayTimeDto.getStaffId()));
//		}
//		if (this.suiyou) {
//			rtnList.addAll(this.getHolidayWeekDayDtoOneWeek("4", haUserHolidayTimeDto.getStaffId()));
//		}
//		if (this.mokuyou) {
//			rtnList.addAll(this.getHolidayWeekDayDtoOneWeek("5", haUserHolidayTimeDto.getStaffId()));
//		}
//		if (this.kinyou) {
//			rtnList.addAll(this.getHolidayWeekDayDtoOneWeek("6", haUserHolidayTimeDto.getStaffId()));
//		}
//		if (this.doyou) {
//			rtnList.addAll(this.getHolidayWeekDayDtoOneWeek("7", haUserHolidayTimeDto.getStaffId()));
//		}
//		return rtnList;
//	}

//	/**
//	 * 休日追加・曜日指定の登録レコードを取得する
//	 * @param weekDayCd 対象週コード
//	 * @return 店員休日時間登録用のDTO
//	 * @throws ParseException
//	 */
//	private List<HaUserHolidayTimeDto> getHolidayWeekDayDtoOneWeek(String weekDayCd, String huhUserId) throws ParseException {
//
//		List<HaUserHolidayTimeDto> haUserHolidayTimeDtoList = new ArrayList<HaUserHolidayTimeDto>();
//
//		Calendar cal = Calendar.getInstance();
//		cal.set(Calendar.HOUR_OF_DAY, 0);
//		cal.set(Calendar.MINUTE, 0);
//		cal.set(Calendar.SECOND, 0);
//		cal.set(Calendar.MILLISECOND, 0);
//		Timestamp nowTime = new Timestamp(cal.getTimeInMillis());
//
//		HaUserHolidayTimeDto rtn = new HaUserHolidayTimeDto();
//
//		// 表示データ取得
//		ShiftPatternDto dto = this.getShiftPatternDetail(Integer.parseInt(this.siftAddItems.get(this.siftAddIndex).getShiftPattern()));
//
//		this.shift_pattern_cd = dto.getShift_pattern_cd();
//		this.companyCd = dto.getCompany_cd();
//		this.shift_pattern_nm = dto.getShift_pattern_nm();
//		this.color_map_cd = dto.getColor_map_cd();
//		this.disp_order = dto.getDisp_order();
//		this.work_start_time = dto.getWork_start_time();
//		this.work_end_time = dto.getWork_end_time();
//		this.rest_start_time = dto.getRest_start_time();
//		this.rest_end_time = dto.getRest_end_time();
//		this.other_start_time = dto.getOther_start_time();
//		this.other_end_time = dto.getOther_end_time();
//		this.impossible_first_start_time = dto.getImpossible_first_start_time();
//		this.impossible_first_end_time = dto.getImpossible_first_end_time();
//		this.impossible_second_start_time = dto.getImpossible_second_start_time();
//		this.impossible_second_end_time = dto.getImpossible_second_end_time();
//
//		rtn.setCompanyCd(this.companyCd);
//		rtn.setHuhOfficeCd(this.officeCd);
//		rtn.setHuhUserId(huhUserId);
//		rtn.setHuhHolidayFlg(true);
//		rtn.setHuhDayWeekFlg(false);
//		rtn.setHuhDay(this.startDate);
//		if (this.dai1 || this.dai2 || this.dai3 || this.dai4 || this.dai5 ) {
//			rtn.setHuhEveryWeekFlg(false);
//		} else {
//			rtn.setHuhEveryWeekFlg(true);
//		}
//		rtn.setHuhFirstWeekFlg(this.dai1);
//		rtn.setHuhSecondWeekFlg(this.dai2);
//		rtn.setHuhThirdWeekFlg(this.dai3);
//		rtn.setHuhFourthWeekFlg(this.dai4);
//		rtn.setHuhFifthWeekFlg(this.dai5);
//		rtn.setHuhWeekCd(weekDayCd);
//
//		rtn.setHuhWorkStartTime(this.getStringToTime(this.work_start_time_hour, work_start_time_minute));
//		rtn.setHuhWorkEndTime(this.getStringToTime(this.work_end_time_hour, this.work_end_time_minute));
//
//		rtn.setShiftPatternCd(this.shift_pattern_cd);
//		rtn.setShiftPatternNm(this.shift_pattern_nm);
//
//		if (!this.impossible_first_start_time_hour.equals( "00" )) {
//			rtn.setHuhReservationImpossibleFirstFlg(true);
//			rtn.setHuhReservationImpossibleFirstStartTime(this.getStringToTime(this.impossible_first_start_time_hour,
//					this.impossible_first_start_time_minute));
//			rtn.setHuhReservationImpossibleFirstEndTime(this.getStringToTime(this.impossible_first_end_time_hour,
//					this.impossible_first_end_time_minute));
//		} else {
//			rtn.setHuhReservationImpossibleFirstFlg(false);
//			rtn.setHuhReservationImpossibleFirstStartTime(null);
//			rtn.setHuhReservationImpossibleFirstEndTime(null);
//		}
//		if (!this.impossible_second_start_time_hour.equals( "00" )) {
//			rtn.setHuhReservationImpossibleSecondFlg(true);
//			rtn.setHuhReservationImpossibleSecondStartTime(this.getStringToTime(this.impossible_second_start_time_hour,
//					this.impossible_second_start_time_minute));
//			rtn.setHuhReservationImpossibleSecondEndTime(this.getStringToTime(this.impossible_second_end_time_hour,
//					this.impossible_second_end_time_minute));
//		} else {
//			rtn.setHuhReservationImpossibleSecondFlg(false);
//			rtn.setHuhReservationImpossibleSecondStartTime(null);
//			rtn.setHuhReservationImpossibleSecondEndTime(null);
//		}
//
//		// 勤怠管理有効時に登録するデータの登録
//		setHaUserHolidayTimeOfAttendanceData(rtn);
//
//		rtn.setRegUser(this.getHansokuUserDto().getHaUserId());
//		rtn.setRegDate(new Timestamp(System.currentTimeMillis()));
//		rtn.setUpdUser(this.getHansokuUserDto().getHaUserId());
//		rtn.setUpdDate(new Timestamp(System.currentTimeMillis()));
//		rtn.setSyncKeyDate(new Timestamp(System.currentTimeMillis()));
//		rtn.setSyncKbn("0");
//
//		if(null != this.endDate) {
//			rtn.setHuhEndDay(this.endDate);
//		} else {
//			rtn.setHuhEndDay(null);
//		}
//
//		//毎週
//		if (rtn.getHuhEveryWeekFlg()) {
//
//    		// huh_dayを最初にスケジュールが発生する日付に矯正する。
//    		Timestamp startTs = this.hmma090B0Logic.getFirstActiveDate(
//    				rtn.getHuhDay(),
//    				rtn.getHuhEndDay(),
//    				rtn.getHuhEveryWeekFlg(),
//    				rtn.getHuhFirstWeekFlg(),
//    				rtn.getHuhSecondWeekFlg(),
//    				rtn.getHuhThirdWeekFlg(),
//    				rtn.getHuhFourthWeekFlg(),
//    				rtn.getHuhFifthWeekFlg(),
//    				Integer.parseInt(rtn.getHuhWeekCd())
//    				);
//   			// 有効な日付が１件も存在しない場合は登録しない。
//    		if (startTs != null) {
//        		rtn.setHuhDay(startTs);
//        		haUserHolidayTimeDtoList.add(rtn);
//    		}
//
//		} else {
//		//第1-第5週
//
//			//1レコードで登録すると、上書き処理が複雑になるため、今回は1レコードで登録せず、第○ごとにレコード登録することにした
//			HaUserHolidayTimeDto haUserHolidayTimeDto = null;
//			//第1週
//			if (rtn.getHuhFirstWeekFlg()) {
//				haUserHolidayTimeDto = this.weekeveryDto(rtn, true, false, false, false, false);
//				if (haUserHolidayTimeDto != null) {
//            		haUserHolidayTimeDtoList.add(haUserHolidayTimeDto);
//				}
//			}
//			//第2週
//			if (rtn.getHuhSecondWeekFlg()) {
//				haUserHolidayTimeDto = this.weekeveryDto(rtn, false, true, false, false, false);
//				if (haUserHolidayTimeDto != null) {
//            		haUserHolidayTimeDtoList.add(haUserHolidayTimeDto);
//				}
//			}
//			//第3週
//			if (rtn.getHuhThirdWeekFlg()) {
//				haUserHolidayTimeDto = this.weekeveryDto(rtn, false, false, true, false, false);
//				if (haUserHolidayTimeDto != null) {
//            		haUserHolidayTimeDtoList.add(haUserHolidayTimeDto);
//				}
//			}
//			//第4週
//			if (rtn.getHuhFourthWeekFlg()) {
//				haUserHolidayTimeDto = this.weekeveryDto(rtn, false, false, false, true, false);
//				if (haUserHolidayTimeDto != null) {
//            		haUserHolidayTimeDtoList.add(haUserHolidayTimeDto);
//				}
//			}
//			//第5週
//			if (rtn.getHuhFifthWeekFlg()) {
//				haUserHolidayTimeDto = this.weekeveryDto(rtn, false, false, false, false, true);
//				if (haUserHolidayTimeDto != null) {
//            		haUserHolidayTimeDtoList.add(haUserHolidayTimeDto);
//				}
//			}
//		}
//
//		return haUserHolidayTimeDtoList;
//	}

//	/**
//	 * 引数rtnのcloneに引数dai1-dai5を設定して返す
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
//		Timestamp startTs = this.hmma090B0Logic.getFirstActiveDate(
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
//    		haUserHolidayTimeDto.setHuhDay(startTs);
//		}
//
//		return haUserHolidayTimeDto;
//	}
//
//	/**
//	 * 勤怠管理が有効な場合に登録対象となるデータをDTOへ設定する
//	 * @param dto
//	 */
//	private void setHaUserHolidayTimeOfAttendanceData( HaUserHolidayTimeDto dto) {
//		// 勤怠管理が有効な場合
//		if( this.isHaUserAttendanceEnable() ) {
//			try {
//				// 休憩の開始/終了時間が設定されているか？
//				if( !isTimeUnset( this.rest_start_time_hour, this.rest_start_time_minute, this.rest_end_time_hour, this.rest_end_time_minute)) {
//					dto.setHuhRestStartTime( this.getStringToTime(this.rest_start_time_hour, this.rest_start_time_minute));
//					dto.setHuhRestStartTimeNextDayFlg(this.isOverNextDay(this.rest_start_time_hour));
//					dto.setHuhRestEndTime( this.getStringToTime(this.rest_end_time_hour, this.rest_end_time_minute));
//					dto.setHuhRestEndTimeNextDayFlg(this.isOverNextDay(this.rest_end_time_hour));
//				}
//				// 折衝・その他が時間が設定されているか？
//				if( !isTimeUnset( this.other_start_time_hour, this.other_start_time_minute, this.other_end_time_hour, this.other_end_time_minute)) {
//					dto.setHuhOtherStartTime( this.getStringToTime(this.other_start_time_hour, this.other_start_time_minute));
//					dto.setHuhOtherStartTimeNextDayFlg(this.isOverNextDay(this.other_start_time_hour));
//					dto.setHuhOtherEndTime( this.getStringToTime(this.other_end_time_hour, this.other_end_time_minute));
//					dto.setHuhOtherEndTimeNextDayFlg(this.isOverNextDay( this.other_end_time_hour));
//				}
//			} catch( Exception e ) {
//				e.printStackTrace();
//			}
//		}
//	}

//	/**
//	 * 設定期間をチェックする
//	 * @return
//	 */
//	private boolean checkMonthTerm() {
//		if(null == this.startDate) return false;
//
//		// 開始日付が過去日付の場合
//		if (GrDate.checkTime(GrDate.rdownTimestamp(nowDate, "HOUR"), this.startDate)) {
//			return false;
//		}
//
//		if(null != this.endDate) {
//
//			// 終了日が開始日より過去の場合は、エラー
//			if (GrDate.checkTime(this.startDate, this.endDate)) {
//				return false;
//			}
//
//			//開始日と終了日が同じ
//			if (this.startDate.compareTo(this.endDate) == 0) {
//				return false;
//			}
//		}
//
//		return true;
//	}

//	/**
//	 * 曜日チェックボックスに1つでもチェックが入っているかチェックする
//	 * @return true:OK,false:NG
//	 */
//	private boolean checkWeekDaySokan() {
//
//		if (this.getsuyou) {
//			return true;
//		}
//		if (this.kayou) {
//			return true;
//		}
//		if (this.suiyou) {
//			return true;
//		}
//		if (this.mokuyou) {
//			return true;
//		}
//		if (this.kinyou) {
//			return true;
//		}
//		if (this.doyou) {
//			return true;
//		}
//		if (this.nichiyou) {
//			return true;
//		}
//		return false;
//	}

//	/**
//	 * 週チェックボックスに1つでもチェックが入っているかチェックする
//	 * @return true:OK,false:NG
//	 */
//	private boolean checkWeekSokan() {
//
//		if (this.maisyu) {
//			return true;
//		}
//		if (this.dai1) {
//			return true;
//		}
//		if (this.dai2) {
//			return true;
//		}
//		if (this.dai3) {
//			return true;
//		}
//		if (this.dai4) {
//			return true;
//		}
//		if (this.dai5) {
//			return true;
//		}
//		return false;
//	}

//	/**
//	 * 翌日跨ぎであるかチェックする
//	 * @param hour
//	 * @return
//	 */
//	private boolean isOverNextDay( String hour ) {
//		if(GrStr.isBlank(hour) ) {
//			return false;
//		}
//		final int IS_NEXT_DAY_HOUR=24;
//		int intHour = Integer.parseInt( hour);
//		return (IS_NEXT_DAY_HOUR <= intHour );
//	}

//	/**
//	 * 時刻が未設定(不正値)であるか
//	 * @param startHour 開始(時)
//	 * @param startTime 開始(分)
//	 * @param endHour   終了(時)
//	 * @param endTime   終了(分)
//	 * @return
//	 */
//	private boolean isTimeUnset( String startHour, String startTime, String endHour, String endTime ) {
//		if( GrStr.isBlank(startHour) ||
//			GrStr.isBlank(startTime) ||
//			GrStr.isBlank(endHour)   ||
//			GrStr.isBlank(endTime) ) {
//			   return true;
//		}
//
//		// 未設定時の時刻 00:00～00:00の場合
//		final String ZERO_HOUR_AND_MINITUS = "00";
//		startHour = ("00" + startHour);
//		startHour = startHour.substring(startHour.length() - 2);
//		startTime = ("00" + startTime);
//		startTime = startTime.substring(startTime.length() - 2);
//		endHour = ("00" + endHour);
//		endHour = endHour.substring(endHour.length() - 2);
//		endTime = ("00" + endTime);
//		endTime = endTime.substring(endTime.length() - 2);
//		if( startHour.equals(ZERO_HOUR_AND_MINITUS) &&
//			startTime.equals(ZERO_HOUR_AND_MINITUS) &&
//			endHour.equals(ZERO_HOUR_AND_MINITUS)   &&
//			endTime.equals(ZERO_HOUR_AND_MINITUS) ) {
//				   return true;
//		}
//		return false;
//	}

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
		return "linkSubmit('includeChildBody:hmma090B0Form:siftAddItems:" + this.siftAddIndex + ":doDelete');";
	}

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * 特定曜日指定用
	 *
	 * @return
	 */
	public String getdoDeleteSpecificLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma090B0Form:siftAddSpecificItems:" + this.siftAddSpecificIndex + ":doDeleteSpecific');";
	}

	/**
	 * 設定方法（日付指定 or 特定曜日設定）の変更
	 *
	 * @return
	 */
	public Class<?> doChangeHuhDayWeekFlg() {

		//日付設定
		if (this.daySetting) {

			this.sortType090B0 = SORT_DATE_ASC;
			Collections.sort(this.siftAddItems, new StaffShiftDateComparator(StaffShiftDateComparator.SortOrder.ASC));
		} else {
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

			this.sortType090B0 = SORT_STAFF_ASC;
			Collections.sort(this.siftAddSpecificItems, new StaffShiftNameComparator(StaffShiftNameComparator.SortOrder.ASC));
		}

		return null;
	}

	/**
	 * 日付 ソートボタン処理
	 * @return
	 */
	public Class<?> doLiveMembersSort() throws Exception {


		if (SORT_DATE_ASC.equals(this.sortType090B0)) {

		} else {

		}

		return null;
	}

//	/**
//	 * 文字列から時刻のTimestampへ変換
//	 * @param hour 時文字列
//	 * @param min 分文字列
//	 * @return Timestamp
//	 * @throws ParseException
//	 */
//	private Timestamp getStringToTime(String hour, String min) throws ParseException {
//		return GrDate.strToTimestamp(hour + ":" + min, TIME_FORMAT );
//	}

	/**
	 * Timestampを時に変換
	 * @param minute
	 * @return
	 */
	public static int TimestampToHour(Timestamp timestamp) {

		if (timestamp == null) {
			return 0;
		}
		long t = timestamp.getTime();
		return (int)t/(60000*60);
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

		this.sortType090B0 = true == SORT_DATE_ASC.equals( this.sortType090B0 ) ? SORT_DATE_DESC : SORT_DATE_ASC;

		if (SORT_DATE_ASC.equals( this.sortType090B0 )) {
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

		return true == SORT_DATE_ASC.equals( this.sortType090B0 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 日付ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDateSortDescStyle(){

		return true == SORT_DATE_DESC.equals( this.sortType090B0 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * スタッフ名ソートボタン処理
	 * @return
	 */
	public Class doStaffSort() throws Exception {

		this.sortType090B0 = true == SORT_STAFF_ASC.equals( this.sortType090B0 ) ? SORT_STAFF_DESC : SORT_STAFF_ASC;

		//日付設定
		if (this.daySetting) {
    		if (SORT_STAFF_ASC.equals( this.sortType090B0 )) {
    			Collections.sort(this.siftAddItems, new StaffShiftNameComparator(StaffShiftNameComparator.SortOrder.ASC));
    		} else {
    			Collections.sort(this.siftAddItems, new StaffShiftNameComparator(StaffShiftNameComparator.SortOrder.DESC));
    		}
		} else {
		//特定曜日設定
    		if (SORT_STAFF_ASC.equals( this.sortType090B0 )) {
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

		return true == SORT_STAFF_ASC.equals( this.sortType090B0 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * スタッフ名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getStaffSortDescStyle(){

		return true == SORT_STAFF_DESC.equals( this.sortType090B0 ) ? "display:inline;" : "display:none;";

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
		return GrDate.getDayOfWeek(this.siftAddItems.get(this.siftAddIndex).getHuhDay());
	}

	/**
	 * Itemsのシフトパターン選択のonclickイベント
	 * @return
	 */
	public String getshiftPatternOnchange() {
		return "linkSubmit('includeChildBody:hmma090B0Form:siftAddItems:" + this.siftAddIndex + ":doChange');";
	}

	/**
	 * Itemsのシフトパターン選択のonclickイベント
	 * @return
	 */
	public String getshiftSpecificOnchange() {
		return "linkSubmit('includeChildBody:hmma090B0Form:siftAddSpecificItems:" + this.siftAddSpecificIndex + ":doChangeSpecific');";
	}

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * @return
	 */
	public String getdeleteLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma090B0Form:siftAddItems:" + this.siftAddIndex + ":doDelete');";
	}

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
	 * Items出勤時間チェック
	 * @return
	 */
	public boolean isNullHuhWorkStartTime() {

		if(this.siftAddItems.get(this.siftAddIndex).getHuhWorkStartTime() == null){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Items休憩時間チェック
	 * @return
	 */
	public boolean isNullHuhRestStartTime() {

		if(this.siftAddItems.get(this.siftAddIndex).getHuhRestStartTime() == null){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Items休憩時間2チェック
	 * @return
	 */
	public boolean isNullHuhRestStartTime2() {

		if(this.siftAddItems.get(this.siftAddIndex).getHuhRestStartTime2() == null){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Items休憩時間3チェック
	 * @return
	 */
	public boolean isNullHuhRestStartTime3() {

		if(this.siftAddItems.get(this.siftAddIndex).getHuhRestStartTime3() == null){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Items折衝・その他チェック
	 * @return
	 */
	public boolean isNullHuhOtherStartTime() {

		if(this.siftAddItems.get(this.siftAddIndex).getHuhOtherStartTime() == null){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Items予約不可1チェック
	 * @return
	 */
	public boolean isNullHuhReservationImpossibleFirstStartTime() {

		if(this.siftAddItems.get(this.siftAddIndex).getHuhReservationImpossibleFirstStartTime() == null){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Items予約不可2チェック
	 * @return
	 */
	public boolean isNullHuhReservationImpossibleSecondStartTime() {

		if(this.siftAddItems.get(this.siftAddIndex).getHuhReservationImpossibleSecondStartTime() == null){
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
