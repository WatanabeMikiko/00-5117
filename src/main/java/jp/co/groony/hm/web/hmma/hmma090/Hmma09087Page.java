/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HaUserHolidayTimeDao;
import jp.co.groony.hm.dao.ShiftPatternDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HolidayDto;
import jp.co.groony.hm.dto.ShiftPatternDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * マスタメンテ - スタッフ休日設定画面
 *
 * @author t.yasojima
 *
 */
public class Hmma09087Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09086";
	/**
	 * 定休日ラベル
	 */
	private static final String TEIKYUBI_LABEL= "定休日";
	/**
	 * 店休日ラベル
	 */
	private static final String TENKYUBI_LABEL= "店休日";
	/**
	 * 曜日ラベルリスト
	 */
	private static final String[] WEEKDAY_LABEL_LIST = new String[]{"（日）","（月）","（火）","（水）","（木）","（金）","（土）"};
	/**
	 * 予約可能年数
	 */
	private static final int CAN_RESERVE_YEARS = 5;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma09087Logic hmma09087Logic;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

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
	 * 勤怠管理が有効であるか
	 */
	@PageScope
	public boolean isHaUserAttendanceFlg;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean prevMonth;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean nextMonth;
	/**
	 * 年コンボボックス値
	 */
	@Required
	@SubapplicationScope
	public String year;
	/**
	 * 年コンボボックスラベル
	 */
	@SubapplicationScope
	public String yearLabel;
	/**
	 * 年コンボボックス
	 */
	@SubapplicationScope
	public List<FormListDto> yearItems;

	/**
	 * 月コンボボックス値
	 */
	@Required
	@SubapplicationScope
	public String month;
	/**
	 * 月コンボボックスラベル
	 */
	@SubapplicationScope
	public String monthLabel;
	/**
	 * 月コンボボックス
	 */
	@SubapplicationScope
	public List<FormListDto> monthItems;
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
	 * シフト表データ行
	 */
	@SubapplicationScope
	public ShiftTableRowDto shiftTableRow;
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
	 * シフト表データ行の日付と担当者5名分のセット
	 */
	@SubapplicationScope
	public DaySetDto daySet;
	/**
	 * ソフト表の日付列値
	 */
	@SubapplicationScope
	public String dayName;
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
	 * 日別担当者別のセル
	 */
	@SubapplicationScope
	public StaffCellDto staffCell;
	/**
	 * 日別担当者別のセルの日
	 */
	@SubapplicationScope
	public String day;
	/**
	 * 日別担当者別のセルの店休日フラグ
	 */
	@SubapplicationScope
	public Boolean tenkyubi;
	/**
	 * 日別担当者別のセルの定休日フラグ
	 */
	@SubapplicationScope
	public Boolean teikyubi;
	/**
	 * 日別担当者別のセルのデータなしフラグ（入力可）
	 */
	@SubapplicationScope
	public Boolean nonDataEnable;
	/**
	 * 日別担当者別のセルのデータなしフラグ（入力不可）
	 */
	@SubapplicationScope
	public Boolean nonDataDisable;
	/**
	 * 日別担当者別のセルの担当者休日フラグ（入力可）
	 */
	@SubapplicationScope
	public Boolean holidayEnable;
	/**
	 * 日別担当者別のセルの担当者休日フラグ（入力不可）
	 */
	@SubapplicationScope
	public Boolean holidayDisable;
	/**
	 * 日別担当者別のセルの担当者出勤フラグ（入力可）
	 */
	@SubapplicationScope
	public Boolean workEnable;
	/**
	 * 日別担当者別のセルの担当者出勤フラグ（入力不可）
	 */
	@SubapplicationScope
	public Boolean workDisable;
	/**
	 * 日別担当者別のセルのシフトパターン名
	 */
	@SubapplicationScope
	public String shiftPatternNm;
	/**
	 * 日別担当者別のセルの担当者出勤開始時刻
	 */
	@SubapplicationScope
	public String workStartTime1;
	/**
	 * 日別担当者別のセルの担当者出勤終了時刻
	 */
	@SubapplicationScope
	public String workEndTime1;
	/**
	 * 日別担当者別のセルの担当者出勤開始時刻
	 */
	@SubapplicationScope
	public String workStartTime2;
	/**
	 * 日別担当者別のセルの担当者出勤終了時刻
	 */
	@SubapplicationScope
	public String workEndTime2;
	/**
	 * 日別担当者別のセルの予約不可フラグ１
	 */
	@SubapplicationScope
	public Boolean reservation11;
	/**
	 * 日別担当者別のセルの予約不可１開始時間
	 */
	@SubapplicationScope
	public String reserveImpossibleStartTime11;
	/**
	 * 日別担当者別のセルの予約不可１終了時間
	 */
	@SubapplicationScope
	public String reserveImpossibleEndTime11;
	/**
	 * 日別担当者別のセルの予約不可２開始時間
	 */
	/**
	 * 日別担当者別のセルの予約不可フラグ１
	 */
	@SubapplicationScope
	public Boolean reservation12;
	@SubapplicationScope
	public String reserveImpossibleStartTime12;
	/**
	 * 日別担当者別のセルの予約不可２終了時間
	 */
	@SubapplicationScope
	public String reserveImpossibleEndTime12;

	/**
	 * 日別担当者別のセルの予約不可フラグ２
	 */
	@SubapplicationScope
	public Boolean reservation21;
	/**
	 * 日別担当者別のセルの予約不可２開始時間
	 */
	@SubapplicationScope
	public String reserveImpossibleStartTime21;
	/**
	 * 日別担当者別のセルの予約不可２終了時間
	 */
	@SubapplicationScope
	public String reserveImpossibleEndTime21;
	/**
	 * 日別担当者別のセルの予約不可フラグ２
	 */
	@SubapplicationScope
	public Boolean reservation22;
	/**
	 * 日別担当者別のセルの予約不可１開始時間
	 */
	@SubapplicationScope
	public String reserveImpossibleStartTime22;
	/**
	 * 日別担当者別のセルの予約不可１終了時間
	 */
	@SubapplicationScope
	public String reserveImpossibleEndTime22;

	/**
	 * 休憩の有効有無
	 */
	@SubapplicationScope
	public Boolean restEnable;

	/**
	 * 休憩開始時間
	 */
	@SubapplicationScope
	public String restStartTime;

	/**
	 * 休憩開始時間 翌日フラグ
	 */
	@SubapplicationScope
	public Boolean restStartTimeNextDayFlg;

	/**
	 * 休憩終了時間
	 */
	@SubapplicationScope
	public String restEndTime;

	/**
	 * 休憩終了時間 翌日フラグ
	 */
	@SubapplicationScope
	public Boolean restEndTimeNextDayFlg;

	/**
	 * 休憩開始時間(過去)
	 */
	@SubapplicationScope
	public String restStartTimePest;

	/**
	 * 休憩開始時間 翌日フラグ (過去)
	 */
	@SubapplicationScope
	public Boolean restStartTimeNextDayFlgPest;

	/**
	 * 休憩終了時間(過去)
	 */
	@SubapplicationScope
	public String restEndTimePest;

	/**
	 * 休憩終了時間 翌日フラグ (過去)
	 */
	@SubapplicationScope
	public Boolean restEndTimeNextDayFlgPest;

	/**
	 * 休憩2の有効有無
	 */
	@SubapplicationScope
	public Boolean restEnable2;

	/**
	 * 休憩2開始時間
	 */
	@SubapplicationScope
	public String restStartTime2;

	/**
	 * 休憩2開始時間 翌日フラグ
	 */
	@SubapplicationScope
	public Boolean restStartTime2NextDayFlg;

	/**
	 * 休憩2終了時間
	 */
	@SubapplicationScope
	public String restEndTime2;

	/**
	 * 休憩2終了時間 翌日フラグ
	 */
	@SubapplicationScope
	public Boolean restEndTime2NextDayFlg;

	/**
	 * 休憩2開始時間(過去)
	 */
	@SubapplicationScope
	public String restStartTime2Pest;

	/**
	 * 休憩2開始時間 翌日フラグ (過去)
	 */
	@SubapplicationScope
	public Boolean restStartTime2NextDayFlgPest;

	/**
	 * 休憩2終了時間(過去)
	 */
	@SubapplicationScope
	public String restEndTime2Pest;

	/**
	 * 休憩2終了時間 翌日フラグ (過去)
	 */
	@SubapplicationScope
	public Boolean restEndTime2NextDayFlgPest;
	
	/**
	 * 休憩3の有効有無
	 */
	@SubapplicationScope
	public Boolean restEnable3;

	/**
	 * 休憩3開始時間
	 */
	@SubapplicationScope
	public String restStartTime3;

	/**
	 * 休憩3開始時間 翌日フラグ
	 */
	@SubapplicationScope
	public Boolean restStartTime3NextDayFlg;

	/**
	 * 休憩3終了時間
	 */
	@SubapplicationScope
	public String restEndTime3;

	/**
	 * 休憩3終了時間 翌日フラグ (過去)
	 */
	@SubapplicationScope
	public Boolean restEndTime3NextDayFlg;

	/**
	 * 休憩3開始時間(過去)
	 */
	@SubapplicationScope
	public String restStartTime3Pest;

	/**
	 * 休憩3開始時間 翌日フラグ (過去)
	 */
	@SubapplicationScope
	public Boolean restStartTime3NextDayFlgPest;

	/**
	 * 休憩3終了時間(過去)
	 */
	@SubapplicationScope
	public String restEndTime3Pest;

	/**
	 * 休憩3終了時間 翌日フラグ (過去)
	 */
	@SubapplicationScope
	public Boolean restEndTime3NextDayFlgPest;


	/**
	 * 折衝・その他の有効有無
	 */
	@SubapplicationScope
	public Boolean otherEnable;

	/**
	 * 折衝・その他開始時間
	 */
	@SubapplicationScope
	public String otherStartTime;

	/**
	 * 折衝・その他開始時間 翌日フラグ
	 */
	@SubapplicationScope
	public Boolean otherStartTimeNextDayFlg;

	/**
	 * 折衝・その他終了時間
	 */
	@SubapplicationScope
	public String otherEndTime;

	/**
	 * 折衝・その他終了時間 翌日フラグ
	 */
	@SubapplicationScope
	public Boolean otherEndTimeNextDayFlg;

	/**
	 * 折衝・その他開始時間(過去)
	 */
	@SubapplicationScope
	public String otherStartTimePest;

	/**
	 * 折衝・その他開始時間 翌日フラグ (過去)
	 */
	@SubapplicationScope
	public Boolean otherStartTimeNextDayFlgPest;

	/**
	 * 折衝・その他終了時間(過去)
	 */
	@SubapplicationScope
	public String otherEndTimePest;

	/**
	 * 折衝・その他終了時間 翌日フラグ (過去)
	 */
	@SubapplicationScope
	public Boolean otherEndTimeNextDayFlgPest;

	/**
	 * 日別担当者別のセルの定休日、店休日ラベル文字列
	 */
	@SubapplicationScope
	public String teikyuTenkyuLbl;
	/**
	 * シフト表の担当者名
	 */
	@SubapplicationScope
	public String staffName;
	/**
	 * シフト表の担当者名
	 */
	@SubapplicationScope
	public String staffId;
	/**
	 * シフト表ヘッダ行の担当者名リスト
	 */
	@SubapplicationScope
	public String[] headDayNameItems;

	/**
	 * シフト表ヘッダ行の担当者名
	 */
	@SubapplicationScope
	public String headDayName;
	/**
	 * シフト表ヘッダ行全体
	 */
	@SubapplicationScope
	public List<ShiftTableHeadDto> shiftTableHeadItems;
	/**
	 * シフト表ヘッダ行の月名と担当者5名のセット
	 */
	@SubapplicationScope
	public ShiftTableHeadDto shiftTableHead;
	/**
	 * シフト表ヘッダ行の月名
	 */
	@SubapplicationScope
	public String headMonthName;
	/**
	 * シフト表ヘッダ行の担当者名リストインデックス
	 */
	@SubapplicationScope
	public int headDayNameIndex;

	/**
	 * シフト表の外枠テーブル
	 */
	@SubapplicationScope
	public String outTblStyle;
	/**
	 * シフト表の内枠テーブル
	 */
	@SubapplicationScope
	public String inTblStyle;
	/**
	 * シフト表のスクロールテーブル
	 */
	@SubapplicationScope
	public String sclTblStyle;
	/**
	 * 日数カウンタ
	 */
	@SubapplicationScope
	public int dayColCount;

	/**
	 * 定休日・店休日リスト
	 */
	@SubapplicationScope
	public List<HolidayDto> teikyuTenkyubiList;

	/**
	 * 編集対象データ行インデックス
	 */
	@SubapplicationScope
	public String targetRowIdx;
	/**
	 * 編集対象データ列インデックス
	 */
	@SubapplicationScope
	public String targetColIdx;
	/**
	 * 編集対象データ日付
	 */
	@SubapplicationScope
	public Timestamp targetDay;
	/**
	 * 編集対象データスタッフID
	 */
	@SubapplicationScope
	public String targetStaffId;
	/**
	 * ダイアログに引き継ぐ担当者名リスト
	 */
	@SubapplicationScope
	public List<FormListDto> targetStaffNames;
	/**
	 * 定員休日時間dao
	 */
	public transient HaUserHolidayTimeDao holidayTimeDao;
	/**
	 * 定員休日時間レコード
	 */
	@SubapplicationScope
	public HaUserHolidayTimeDto[] userHolidayDtortn;
	/**
	 * システム日付
	 */
	@SubapplicationScope
	public Date systemNowDate;
	/**
	 * 変更前年
	 */
	@SubapplicationScope
	public String beforeYear;
	/**
	 * 変更前月
	 */
	@SubapplicationScope
	public String beforeMonth;
	/**
	 *  背景色カラーコード
	 */
	@SubapplicationScope
	public String backgroundColorCd;
	/**
	 *  文字色カラーコード
	 */
	@SubapplicationScope
	public String colorCd;

	/**
	 * hoverカラーコード
	 */
	@SubapplicationScope
	public String hoverColorCd;

	/**
	 * 日付フォーマット文字列
	 */
	private static final String FORMAT_YYYYMMDD = "yyyyMMdd";
	/**
	 * 時刻フォーマット文字列
	 */
	private static final String FORMAT_HHMM = "HH:mm";

	/**
	 * 時間型のフォーマット
	 */
	private static final String TIME_FORMAT = "HH:mm";

	/**
	 * タイムラインの高さ
	 */
	private static final Integer TIME_LINE_HEIGHT = 40;

	/**
	 * 日枠(1日)の幅
	 */
	private static final Integer TIME_LINE_WIDTH = 104;

	/**
	 * カレンダー選択した事を示すフラグ
	 */
	@PageScope
	public boolean calendarSelected;

	/**
	 * 店員休日時間dto
	 */
	@SubapplicationScope
	public HaUserHolidayTimeDto targetDto;

	/**
	 * シフト追加[日付指定]リスト
	 */
	@SubapplicationScope
	public List<HaUserHolidayTimeDto> siftAddItems;

	/**
	 * シフト追加[日付指定]INDEX
	 */
	@SubapplicationScope
	public int siftAddIndex;

	/**
	 * システム日付
	 */
	@SubapplicationScope
	public Timestamp nowDate;

	/**
	 * ウィンドウの縦スクロール値
	 */
	@PageScope
	public Integer scrollWindowTop;

	/**
	 * 予約の横スクロール値
	 */
	@PageScope
	public Integer scrollReserveNoteValue;

	/**
	 * スクロールリセットフラグ
	 */
	@PageScope
	public boolean scrollResetFlg;

	/**
	 * シフトパターン一覧
	 */
	@SubapplicationScope
	public List<ShiftPatternDto> shiftPatternItems;

	/**
	 * シフトパターン一覧 インデックス
	 */
	@PageScope
	public int shiftPatternIndex;

	/**
	 * シフトパターンDAO
	 */
	public ShiftPatternDao shiftPatternDao;

	/**
	 * シフトパターンDTO
	 */
	@RedirectScope
	public ShiftPatternDto targetShiftPatternDto;

	/**
	 * 出勤時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp work_start_time;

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
	 * 日付指定追加フラグ
	 */
	@PageScope
	public boolean workDayFlg;

	/**
	 * 特定曜日追加フラグ
	 */
	@PageScope
	public boolean weekDayFlg;

	/**
	 * 休日追加フラグ
	 */
	@PageScope
	public boolean holiDayFlg;

	/**
	 * 未シフトチェックフラグ
	 */
	@PageScope
	public boolean checkBoxFlg1;

	/**
	 * 休日シフトチェックフラグ
	 */
	@PageScope
	public boolean checkBoxFlg2;

	/**
	 * シフトパターン有り　済シフトチェックフラグ
	 */
	@PageScope
	public boolean checkBoxFlg3;

	/**
	 * シフトパターン無　済シフトチェックフラグ
	 */
	@PageScope
	public boolean checkBoxFlg4;

	/**
	 * 削除ボタンフラグ
	 * true:済　false:未
	 */
	@PageScope
	public boolean deleteFlg;

	/**
	 * 休日追加をする
	 * 対象日付にシフトデータがすでに有り
	 * true:済　false:未
	 */
	@PageScope
	public boolean holidayAddFlg;

	/**
	 * 毎週フラグ
	 * true:登録済　false:未登録
	 */
	public boolean huhEveryWeekFlg;

	/**
	 * 曜日コード
	 */
	@PageScope
	public String huhWeekCd ;

	/**
	 * 日付指定追加をする
	 * 対象日付にシフトデータがすでに有り
	 * true:済　false:未
	 */
	@PageScope
	public boolean workDayAddFlg;

	/**
	 * シフトパターン追加をする
	 * 対象日付にシフトデータがすでに有り
	 * true:済　false:未
	 */
	@PageScope
	public boolean shiftPatternAddFlg;

	/**
	 * 特定曜日追加をする
	 * 対象日付にシフトデータがすでに有り
	 * true:済　false:未
	 */
	@PageScope
	public boolean tokuteiAddFlg;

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
	/* PDF印刷										*/
	/*----------------------------------------------*/
	/**
	 * pdfのプリント時にtrue、画面のonloadでpdfを表示する（PDF印刷）
	 */
	@PageScope
	public boolean pdfPrintFlg = false;

	/**
	 * ユーザデータURL（PDF印刷）
	 */
	@PageScope
	public String hmDataUrl = "";
	/**
	 * チャートtempフォルダー(PDF印刷)
	 */
	@PageScope
	public String tmpFolder = "";

	/*----------------------------------------------*/
	/*----------------------------------------------*/

	/**
	 * 画面初期表示での表示日付
	 * この日付までスクロール
	 * 選択した年月が今月出なければスクロール無し
	 */
	@PageScope
	public Integer scrollDay;

	/**
	 * 画面遷移する際に現在のスクロール位置を保持（縦）
	 */
	@SubapplicationScope
	public Integer scrollTopVal;

	/**
	 * 画面遷移する際に現在のスクロール位置を保持（横）
	 */
	@SubapplicationScope
	public Integer scrollLeftVal;

	/**
	 * 対象日付にシフトデータがすでに有り
	 */
	@PageScope
	public boolean overwriteCheckFlg = false;

	/**
	 * 各設定画面からの戻り
	 * true:保存ボタン押下で戻り
	 * false:戻るボタンで戻り
	 *
	 * 保存ボタン押下で戻りなら、シフトを再描画
	 */
	@SubapplicationScope
	public boolean returnOK = false;

	/**
	 * true Eサロン
	 */
	@PageScope
	public boolean customizeESALON = false;

	/**
	 * 過去日シフト変更可否 enable or not modify past work shift
	 */
	@SubapplicationScope
	public boolean enableModifyPastWorkShift;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化
	 * @return Class
	 */
	public Class<?> initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		this.companyCd = this.hansokuUserDto.getCompanyCd();
		this.haUserId =  this.hansokuUserDto.getHaUserId();
		// 画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//日付が設定されていない場合設定
		if(this.nowDate == null){
			this.nowDate = GrDate.rdownTimestamp(GrDate.getSysTimestamp(),"HOUR");
		}

		//スクロールリセットフラグオン
		this.scrollResetFlg = true;
		//ウィンドウの縦スクロール値初期化
		this.scrollWindowTop = 0;
		//予約の横スクロール値初期化
		this.scrollReserveNoteValue = 0;

		// 月コンボボックスの設定
		this.monthItems = this.getMonthList();
		// 年コンボボックスの設定
		this.yearItems = this.getYearList();

		Calendar calendar = Calendar.getInstance();
		if (this.year == null) {
			this.year = String.valueOf(calendar.get(Calendar.YEAR));
			this.beforeYear = this.year;
		}
		if (this.month == null) {
			this.month = String.valueOf(calendar.get(Calendar.MONTH)+1);
			this.beforeMonth = this.month;
		}
		// 前へリンクの表示設定
		if (this.prevMonth == null) {
			this.prevMonth = false;
		}
		// 次へリンクの表示設定
		if (this.nextMonth == null) {
			this.nextMonth = true;
		}
		// 定休日・店休日の取得
		this.teikyuTenkyubiList = this.getTeikyuTenkyubi(this.hansokuUserDto.getCompanyCd(), officeCd);

		// システム日付の取得
		if (this.systemNowDate == null) {
			this.systemNowDate = new Date(System.currentTimeMillis());
		}

		// 表示データ取得
		this.shiftPatternItems = this.getShiftPatternItems(this.companyCd);

		// 勤怠管理有効であるか
		isHaUserAttendanceFlg = this.isHaUserAttendanceEnable();

		//チャートtempフォルダの作成（PDF印刷）
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = "temp" + "/" +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
		}

		this.tokuteiAddFlg = false;
		this.holidayAddFlg = false;
		this.shiftPatternAddFlg = false;
		this.workDayAddFlg = false;
		this.deleteFlg = false;
		this.siftAddItems = null;

		//スクロール位置が保持されていない
		if (!(this.scrollTopVal != null && this.scrollLeftVal != null)) {

    		//画面初期表示での表示日付
    		if (this.scrollDay == null) {
    			//今月
    			if (String.valueOf(GrDate.getNowYear()).equals(this.year) && String.valueOf(GrDate.getNowMonth()).equals(this.month)) {
    				this.scrollDay = GrDate.getNowDay();
    			}
    		}
		}

		//Eサロン
		this.customizeESALON = hmCommonLogic.isCustomizeESALON(this.hansokuUserDto.getCompanyCd());

		// 過去日シフト変更可否 enable or not modify past work shift
		this.enableModifyPastWorkShift = hmCommonLogic.isEnableModifyPastWorkShift(this.hansokuUserDto.getCompanyCd());
		if (true == this.enableModifyPastWorkShift) {
			// 過去日シフト変更が可の場合最初から前月リンクを有効にする make available backward link if modify past work shift enabled
			this.prevMonth = true;
			// 過去日シフト変更が可の場合朔日から表示する display from 1st day of month if modify past work shift enabled
			this.scrollDay = 1;
		}

		return null;
	}

	/**
	 * 描画前
	 * @return Class
	 * @throws ParseException
	 */
	public Class<?> prerender() throws ParseException {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		if(this.isTenpo()){

			// 現在日付取得
			Calendar calendar = Calendar.getInstance();
			int year;
			if (this.year == null) {
				year = calendar.get(Calendar.YEAR);
			} else {
				year = Integer.parseInt(this.year);
			}
			int month;
			if (this.month == null) {
				month = calendar.get(Calendar.MONTH)+1;
			} else {
				month = Integer.parseInt(this.month);
			}
			this.beforeYear = this.year;
			this.beforeMonth = this.month;
	        int date = 1;
	        calendar.set(year, month-1, date);
	        int last = calendar.getActualMaximum(Calendar.DATE);

	        if(this.shiftTableRowItems == null){
	        	// 画面描画
				this.rendering(year, month, date, last);
	        }
	        //シフトチェックしていた場合、画面猫画しない
	        if(this.deleteFlg){
//		        for(int iRow = this.shiftTableRowIndex ; iRow < this.shiftTableRowItems.size() ; iRow++){
//					for(int iCell = this.staffCellIndex ; iCell < this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.size() ; iCell++){
//				        if(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).isCheckBoxFlg2() ||
//				        		this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).isCheckBoxFlg3() ||
//				        		this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).isCheckBoxFlg4()) {
//
//				        	this.staffCellIndex = 0;
//							this.shiftTableRowIndex = 0;
//							return null;
//				        }
//				        this.staffCellIndex++;
//					}
//					this.staffCellIndex = 0;
//					this.shiftTableRowIndex++;
//				}
//	        	this.doDelete();
	        } else {
				this.calendarSelected = false;

				this.staffCellIndex = 0;
				this.shiftTableRowIndex = 0;

				//上書きダイアログの表示呼び出しでは再描画しない
				if (!this.overwriteCheckFlg) {

					//自画面遷移なら再描画
					if (GrFile.getFnameFromUrl(this.previousViewId).equals("hmma09087.html")) {

        				this.rendering(year, month, date, last);

        			//シフトの追加画面で「保存」ボタン押下の戻りなら再描画
					} else if (this.returnOK &&
							(GrFile.getFnameFromUrl(this.previousViewId).equals("hmma090B10.html") ||
							GrFile.getFnameFromUrl(this.previousViewId).equals("hmma090B0.html") ||
							GrFile.getFnameFromUrl(this.previousViewId).equals("hmma090B01.html") ||
							GrFile.getFnameFromUrl(this.previousViewId).equals("hmma090B11.html") ||
							GrFile.getFnameFromUrl(this.previousViewId).equals("hmma090B80.html") ||
							GrFile.getFnameFromUrl(this.previousViewId).equals("hmma090B12.html"))) {

        				this.rendering(year, month, date, last);
        			//シフトの追加ダイアログ画面で「キャンセル」ボタン押下の戻りなら再描画
					} else if ((GrFile.getFnameFromUrl(this.previousViewId).equals("hmma09086Dialog01.html") ||
							GrFile.getFnameFromUrl(this.previousViewId).equals("hmma09086Dialog02.html") ||
							GrFile.getFnameFromUrl(this.previousViewId).equals("hmma09086Dialog03.html") ||
							GrFile.getFnameFromUrl(this.previousViewId).equals("hmma09086Dialog04.html") ||
							GrFile.getFnameFromUrl(this.previousViewId).equals("hmma09086Dialog05.html") ||
							GrFile.getFnameFromUrl(this.previousViewId).equals("hmma09086Dialog06.html"))) {

						this.rendering(year, month, date, last);
					}

				}

	        }
		}
		return null;
	}

	/**
	 * 画面描画
	 * @param year 年コンボ選択値
	 * @param month 月コンボ選択値
	 * @param date システム日
	 * @param last システム月の最終日
	 */
	private void rendering(int year, int month, int date, int last){

		this.deleteFlg = false;

		// シフト表の月名（当月）
		this.headMonthName = year + "年" + month + "月";
		this.targetStaffNames = new ArrayList<FormListDto>();
		// 担当者名の取得
		List<HansokuUserDto> staffInfoList = this.getStaffNames();
		if (staffInfoList != null
				&& staffInfoList.size() > 0) {

			//シフト表の動的設定
			// ヘッダ行の列
			this.shiftTableHeadItems = new ArrayList<ShiftTableHeadDto>();
			// ヘッダの月名、曜日を設定する

			// ヘッダ作成
			ShiftTableHeadDto shiftTableHeadDto = new ShiftTableHeadDto();

			// 月名列の設定
			shiftTableHeadDto.headMonthName = this.headMonthName;

			// 年月に対応する日にち、曜日リスト取得
			List<String> days = this.getDaysAndWeekDays(year, month, last);
			this.dayColCount = days.size();

			// 曜日の設定
			shiftTableHeadDto.headDayNameItems = new String[last];
			for (int i = 0; i < shiftTableHeadDto.headDayNameItems.length; i++) {
				shiftTableHeadDto.headDayNameItems[i] =  days.get(i);
			}

			// ヘッダ行への設定
			this.shiftTableHeadItems.add(shiftTableHeadDto);

			// シフト表データ行の設定
			this.shiftTableRowItems = new ArrayList<ShiftTableRowDto>();

			for (int i = 0; i < staffInfoList.size(); i++){
				// 担当者ごとに

				this.shiftTableRow = new ShiftTableRowDto();
				this.daySetItems = new ArrayList<DaySetDto>();

				// ダイアログへ引き継ぐ担当者リスト
				targetStaffNames.add(
						new FormListDto(
								staffInfoList.get(i).getHaUserName(),
								staffInfoList.get(i).getHaUserId()));

				DaySetDto set = new DaySetDto();
				if(null == staffInfoList.get(i).getHaUserNameShort() ||
						0 == staffInfoList.get(i).getHaUserNameShort().length()) {
					set.staffName = staffInfoList.get(i).getHaUserName();
				} else {
					set.staffName = staffInfoList.get(i).getHaUserNameShort();
				}
				set.staffNameFurigana = staffInfoList.get(i).getHaUserFurigana();

				set.staffCellItems = new ArrayList<StaffCellDto>();

				for (int j = 0; j < days.size(); j++){
					// 日付ごとに
					Date day = this.getDay(year, month, j+1);
					StaffCellDto cell = this.getStaffCell(
							day,
							year,
							month,
							this.getWeekDayCd(year, month, j+1),
							teikyuTenkyubiList,
							staffInfoList.get(i).getHaUserId(),
							staffInfoList.get(i).getHaUserName(),
							staffInfoList.get(i).getHaUserFurigana());

					if (cell.teikyubi && i == 2) {
						// 定休日かつ担当者セット３行目の場合、ラベルを設定する
						cell.teikyuTenkyuLbl = TEIKYUBI_LABEL;
					}
					if (cell.tenkyubi && i == 2) {
						// 店休日かつ担当者セット３行目の場合、ラベルを設定する
						cell.teikyuTenkyuLbl = TENKYUBI_LABEL;
					}

					// 担当者セットに担当者セルを追加
					set.staffCellItems.add(cell);
				}

				// 担当者セットを追加
				this.daySetItems.add(set);

				// シフト表データ行に担当者セットを追加
				this.shiftTableRow.daySetItems = this.daySetItems;
				this.shiftTableRowItems.add(shiftTableRow);
			}
			// シフト表の幅を動的設定
			this.setShiftTableWidth();
		}
	}


	/**
	 * シフト表幅の動的設定
	 */
	private void setShiftTableWidth() {
		int headColWidth = 155; // ヘッダ列の幅
		int staffColWidth = 170; // 担当者列の幅

		int width = 0;
		for (int i = 0; i < this.dayColCount; i++) {
			// 担当者列ごとに加算する
			if (i == 0) {
				// 担当者列幅の加算
				width = width + staffColWidth;
			} else {
				// ヘッダ列幅を加算
				width = width + headColWidth;
			}
		}
		// 外枠の幅設定
		this.outTblStyle = "width:" + String.valueOf(width) + "px;";
		// 内側の幅設定（スクロールバー分を加算）
		this.inTblStyle = "width:" + String.valueOf(width) + "px;";
	}


	/**
	 * スタッフ情報取得
	 * @return 販促ユーザリスト
	 */
	private List<HansokuUserDto> getStaffNames() {
		return hmma09087Logic.selectStaffNames(this.hansokuUserDto.getCompanyCd(), officeCd);
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma09087Page.class;
	}

	/**
	 * シフトパターンメンテ画面遷移
	 * @return
	 * @throws ParseException
	 */
	public Class<?> doHmma090B4() {

		return Hmma090B4Page.class;
	}

	/**
	 * シフトパターン追加画面遷移
	 * @return
	 * @throws ParseException
	 */
	public Class<?> doHmma090B0ShiftPatternCheck() throws ParseException {

		this.tokuteiAddFlg = false;

		for(int iRow = this.shiftTableRowIndex ; iRow < this.shiftTableRowItems.size() ; iRow++){
			for(int iCell = this.staffCellIndex ; iCell < this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.size() ; iCell++){

				//checkBoxFlg2,3,4は既にシフトが登録されている
				if(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg2() ||
						this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg3() ||
						this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg4()){

						this.overwriteCheckFlg = true;
						this.shiftPatternAddFlg = true;
						this.holidayAddFlg = false;
						this.workDayAddFlg = false;
						this.tokuteiAddFlg = false;
						this.deleteFlg = false;
						this.staffCellIndex = 0;
						this.shiftTableRowIndex = 0;
						this.sPatternAddItems = null;
						return null;
				}
				this.staffCellIndex++;
			}
			this.staffCellIndex = 0;
			this.shiftTableRowIndex++;
		}
		this.staffCellIndex = 0;
		this.shiftTableRowIndex = 0;
		this.sPatternAddItems = null;

		//シフトパターン追加画面遷移
		return this.doHmma090B0();
	}

	/**
	 * 日付指定追加画面遷移
	 * @return
	 * @throws ParseException
	 */
	public Class<?> doHmma090B11WorkDayCheck() throws ParseException {

		this.workDayAddFlg = false;

		for(int iRow = this.shiftTableRowIndex ; iRow < this.shiftTableRowItems.size() ; iRow++){
			for(int iCell = this.staffCellIndex ; iCell < this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.size() ; iCell++){

				//checkBoxFlg2,3,4は既にシフトが登録されている
				if(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg2() ||
						this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg3() ||
						this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg4()){

						this.overwriteCheckFlg = true;
						this.workDayAddFlg = true;
						this.holidayAddFlg = false;
						this.shiftPatternAddFlg = false;
						this.tokuteiAddFlg = false;
						this.deleteFlg = false;
						this.staffCellIndex = 0;
						this.shiftTableRowIndex = 0;
						this.sPatternAddItems = null;
						return null;
				}
				this.staffCellIndex++;
			}
			this.staffCellIndex = 0;
			this.shiftTableRowIndex++;
		}
		this.staffCellIndex = 0;
		this.shiftTableRowIndex = 0;
		this.sPatternAddItems = null;

		//日付指定追加画面遷移
		return this.doHmma090B11();
	}

	/**
	 * 特定曜日追加画面遷移
	 * @return
	 * @throws ParseException
	 */
	public Class<?> doHmma090B12TokuteiCheck() throws ParseException {

		this.tokuteiAddFlg = false;

		for(int iRow = this.shiftTableRowIndex ; iRow < this.shiftTableRowItems.size() ; iRow++){
			for(int iCell = this.staffCellIndex ; iCell < this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.size() ; iCell++){

				//checkBoxFlg2,3,4は既にシフトが登録されている
				if(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg2() ||
						this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg3() ||
						this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg4()){

					this.overwriteCheckFlg = true;
					this.tokuteiAddFlg = true;
					this.holidayAddFlg = false;
					this.shiftPatternAddFlg = false;
					this.workDayAddFlg = false;
					this.deleteFlg = false;
					this.staffCellIndex = 0;
					this.shiftTableRowIndex = 0;
					return null;
				}
				this.staffCellIndex++;
			}
			this.staffCellIndex = 0;
			this.shiftTableRowIndex++;
		}
		targetColIdx = String.valueOf(this.staffCellIndex);
		this.staffCellIndex = 0;
		this.shiftTableRowIndex = 0;
		this.sPatternAddItems = null;

		//特定曜日追加画面遷移
		return this.doHmma090B12();
	}

	/**
	 * 削除確認画面遷移
	 * @return
	 * @throws ParseException
	 */
	public Class<?> doHmma09086Delete() throws ParseException {

		this.deleteFlg = false;
		Calendar cl = Calendar.getInstance();
		Calendar cl2 = Calendar.getInstance();

		//Itemsセット
		List<HaUserHolidayTimeDto> rtnList = new ArrayList<HaUserHolidayTimeDto>();
		this.siftAddItems = rtnList;

		for(int iRow = this.shiftTableRowIndex ; iRow < this.shiftTableRowItems.size() ; iRow++){
			for(int iCell = this.staffCellIndex ; iCell < this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.size() ; iCell++){

				//シフトが設定されていない場合はエラー表示
				if(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg1()) {
					throw new SRuntimeException("Eapp1960");
				//checkBoxFlg2,3,4は既にシフトが登録されている
				} else if(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg2() ||
						this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg3() ||
						this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg4()){

					this.staffId = this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).getStaffId();
					this.targetDay = GrDate.strToTimestamp(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).getDay(), FORMAT_YYYYMMDD);

					HaUserHolidayTimeDto rec = this.getHolidayEditDto();

					//特定曜日が含まれるか確認していく
					if(rec != null ){

						//対象日セット
						cl.setTimeInMillis(targetDay.getTime());

						//1つ目のシフトを格納
						if(this.siftAddItems.size() == 0){
							this.siftAddItems.add(rec);
						//複数シフトを格納、特定曜日が含まれる場合はエラー表示
						//特定曜日の複数選択は可
						} else if(this.siftAddItems.get(this.siftAddIndex).getHuhEveryWeekFlg() ||
								this.siftAddItems.get(this.siftAddIndex).getHuhFirstWeekFlg() ||
								this.siftAddItems.get(this.siftAddIndex).getHuhSecondWeekFlg()||
								this.siftAddItems.get(this.siftAddIndex).getHuhThirdWeekFlg() ||
								this.siftAddItems.get(this.siftAddIndex).getHuhFourthWeekFlg()||
								this.siftAddItems.get(this.siftAddIndex).getHuhFifthWeekFlg()){
							if(rec.getHuhEveryWeekFlg() ||
									rec.getHuhEveryWeekFlg() ||
									rec.getHuhFirstWeekFlg() ||
									rec.getHuhSecondWeekFlg()||
									rec.getHuhThirdWeekFlg() ||
									rec.getHuhFourthWeekFlg()||
									rec.getHuhFifthWeekFlg()){
								this.siftAddItems.add(rec);
							} else {
								throw new SRuntimeException("Eapp1966");
							}

						//対象日が月の第1週
						} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 1) {
							//登録レコードの月の週を確認し、一致すればfalseが返ってくる
							if (!this.checkWeekDayInMonth(cl, rec.getHuhEveryWeekFlg(), rec.getHuhFirstWeekFlg(),
									rec.getHuhSecondWeekFlg(),
									rec.getHuhThirdWeekFlg(),
									rec.getHuhFourthWeekFlg(),
									rec.getHuhFifthWeekFlg())) {

								throw new SRuntimeException("Eapp1966");
							} else {
								this.siftAddItems.add(rec);
							}
						//対象日が月の第2週
						} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 2) {
							if (!this.checkWeekDayInMonth(cl, rec.getHuhEveryWeekFlg(), rec.getHuhFirstWeekFlg(),
									rec.getHuhSecondWeekFlg(),
									rec.getHuhThirdWeekFlg(),
									rec.getHuhFourthWeekFlg(),
									rec.getHuhFifthWeekFlg())) {

								throw new SRuntimeException("Eapp1966");
							} else {
								this.siftAddItems.add(rec);
							}
						//対象日が月の第3週
						} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 3) {
							if (!this.checkWeekDayInMonth(cl, rec.getHuhEveryWeekFlg(), rec.getHuhFirstWeekFlg(),
									rec.getHuhSecondWeekFlg(),
									rec.getHuhThirdWeekFlg(),
									rec.getHuhFourthWeekFlg(),
									rec.getHuhFifthWeekFlg())) {

								throw new SRuntimeException("Eapp1966");
							} else {
								this.siftAddItems.add(rec);
							}
						//対象日が月の第4週
						} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 4) {
							if (!this.checkWeekDayInMonth(cl, rec.getHuhEveryWeekFlg(), rec.getHuhFirstWeekFlg(),
									rec.getHuhSecondWeekFlg(),
									rec.getHuhThirdWeekFlg(),
									rec.getHuhFourthWeekFlg(),
									rec.getHuhFifthWeekFlg())) {

								throw new SRuntimeException("Eapp1966");
							} else {
								this.siftAddItems.add(rec);
							}
						//対象日が月の第5週
						} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 5) {
							if (!this.checkWeekDayInMonth(cl, rec.getHuhEveryWeekFlg(), rec.getHuhFirstWeekFlg(),
									rec.getHuhSecondWeekFlg(),
									rec.getHuhThirdWeekFlg(),
									rec.getHuhFourthWeekFlg(),
									rec.getHuhFifthWeekFlg())) {

								throw new SRuntimeException("Eapp1966");
							} else {
								this.siftAddItems.add(rec);
							}
						//複数シフト、特定曜日以外を格納
						} else {
							this.siftAddItems.add(rec);
						}
					}
				}
				this.staffCellIndex++;
			}
			this.staffCellIndex = 0;
			this.shiftTableRowIndex++;
		}
		//シフトを取得
		HaUserHolidayTimeDto[] dtos = holidayTimeDao.selectByUserIdAndDate(companyCd, officeCd,
				this.staffId,
				this.targetDay);
		//特定曜日を取得
		List<HaUserHolidayTimeDto> haUserHolidayTimeDtoList =
			this.holidayTimeDao.selectSpecificWeekByHuhUserIdHuhDay(companyCd, officeCd,
					this.staffId,
					GrDate.timestampToStr(targetDay, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDay));
		//特定曜日があればweekDayFlgをtrueにする
		for(HaUserHolidayTimeDto dto : dtos){
			if (GrDate.timestampToStr(dto.getHuhDay(), FORMAT_YYYYMMDD).equals(GrDate.timestampToStr(this.targetDay,  FORMAT_YYYYMMDD))) {
				if(dto.isWorkDayFlg() || dto.isHoliDayFlg()){
					if(!dto.getHuhEveryWeekFlg()){
						if(!dto.getHuhFirstWeekFlg()){
							if(!dto.getHuhSecondWeekFlg()){
								if(!dto.getHuhThirdWeekFlg()){
									if(!dto.getHuhFourthWeekFlg()){
										if(!dto.getHuhFifthWeekFlg()){

											this.weekDayFlg = false;
											this.deleteFlg = true;
											this.holidayAddFlg = false;
											this.shiftPatternAddFlg = false;
											this.workDayAddFlg = false;
											this.tokuteiAddFlg = false;
											this.staffCellIndex = 0;
											this.shiftTableRowIndex = 0;
											return null;
										}
									}
								}
							}
						}
					}
				}
			}
		}
		if(haUserHolidayTimeDtoList.size() != 0){

			for (HaUserHolidayTimeDto haUserHolidayTimeDto : haUserHolidayTimeDtoList) {
				cl.setTimeInMillis(targetDay.getTime());
				cl2.setTimeInMillis(haUserHolidayTimeDto.getHuhDay().getTime());
				//特定曜日・毎週の場合、特定曜日用のダイアログを表示する
				if(haUserHolidayTimeDto.getHuhEveryWeekFlg()){
					this.weekDayFlg = true;
					this.deleteFlg = true;
					this.holidayAddFlg = false;
					this.shiftPatternAddFlg = false;
					this.workDayAddFlg = false;
					this.tokuteiAddFlg = false;
					this.staffCellIndex = 0;
					this.shiftTableRowIndex = 0;
					return null;
				//特定曜日・第～週の場合、特定曜日用のダイアログを表示する
				} else if(!this.checkWeekDayInMonth(cl, haUserHolidayTimeDto.getHuhEveryWeekFlg(), haUserHolidayTimeDto.getHuhFirstWeekFlg(),
						haUserHolidayTimeDto.getHuhSecondWeekFlg(),
						haUserHolidayTimeDto.getHuhThirdWeekFlg(),
						haUserHolidayTimeDto.getHuhFourthWeekFlg(),
        				haUserHolidayTimeDto.getHuhFifthWeekFlg()) || !this.checkWeekDayInMonth(cl2, haUserHolidayTimeDto.getHuhEveryWeekFlg(), haUserHolidayTimeDto.getHuhFirstWeekFlg(),
								haUserHolidayTimeDto.getHuhSecondWeekFlg(),
								haUserHolidayTimeDto.getHuhThirdWeekFlg(),
								haUserHolidayTimeDto.getHuhFourthWeekFlg(),
	            				haUserHolidayTimeDto.getHuhFifthWeekFlg())) {

					this.weekDayFlg = true;
					this.deleteFlg = true;
					this.holidayAddFlg = false;
					this.shiftPatternAddFlg = false;
					this.workDayAddFlg = false;
					this.tokuteiAddFlg = false;
					this.staffCellIndex = 0;
					this.shiftTableRowIndex = 0;
					return null;
				//特定曜日以外は通常ダイアログ表示
				} else {
					this.weekDayFlg = false;
					this.deleteFlg = true;
					this.holidayAddFlg = false;
					this.shiftPatternAddFlg = false;
					this.workDayAddFlg = false;
					this.tokuteiAddFlg = false;
					this.staffCellIndex = 0;
					this.shiftTableRowIndex = 0;
					return null;
				}
			}

		} else {
			this.weekDayFlg = false;
			this.deleteFlg = true;
			this.holidayAddFlg = false;
			this.shiftPatternAddFlg = false;
			this.workDayAddFlg = false;
			this.tokuteiAddFlg = false;
			this.staffCellIndex = 0;
			this.shiftTableRowIndex = 0;
			return null;
		}

		this.staffCellIndex = 0;
		this.shiftTableRowIndex = 0;

		//削除処理
		return this.doDelete();
	}

	/**
	 * 休日追加
	 * 既にシフトが登録されているかチェックする
	 *
	 * @return
	 * @throws ParseException
	 */
	public Class<?> doHmma09086HolidayCheck() throws ParseException {

		this.holidayAddFlg = false;
		this.tokuteiAddFlg = false;
		this.shiftPatternAddFlg = false;
		this.workDayAddFlg = false;
		this.deleteFlg = false;

		for(int iRow = this.shiftTableRowIndex ; iRow < this.shiftTableRowItems.size() ; iRow++){
			for(int iCell = this.staffCellIndex ; iCell < this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.size() ; iCell++){

				//休日シフトの休日上書きは出来ない
				if(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg2()) {
					throw new SRuntimeException("Eapp1968");
				//checkBoxFlg3,4は既にシフトが登録されている
				} else if(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg3() ||
						this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg4()){

					this.overwriteCheckFlg = true;
					this.holidayAddFlg = true;
					this.tokuteiAddFlg = false;
					this.shiftPatternAddFlg = false;
					this.workDayAddFlg = false;
					this.deleteFlg = false;
					return null;

				}
				this.staffCellIndex++;
			}
			this.staffCellIndex = 0;
			this.shiftTableRowIndex++;
		}

		this.shiftTableRowIndex = 0;
		this.staffCellIndex= 0;
		this.tokuteiAddFlg = false;
		this.holidayAddFlg = false;
		this.shiftPatternAddFlg = false;
		this.workDayAddFlg = false;
		this.deleteFlg = false;
		targetColIdx = String.valueOf(this.staffCellIndex);

		//休日追加画面遷移
		return this.doHmma09086Holiday();
	}

	/**
	 * 休日追加画面遷移
	 * @return
	 * @throws ParseException
	 */
	public Class<?> doHmma09086Holiday() throws ParseException {

		this.returnOK = false;

		this.doCheck();
		targetColIdx = String.valueOf(this.staffCellIndex);
		this.staffCellIndex = 0;
		this.shiftTableRowIndex = 0;

		return Hmma090B10Page.class;
	}

	/**
	 * シフトパターン追加画面遷移
	 * @return
	 * @throws ParseException
	 */
	public Class<?> doHmma090B0() throws ParseException {

		this.returnOK = false;

		this.doCheck();
		targetColIdx = String.valueOf(this.staffCellIndex);
		this.staffCellIndex = 0;
		this.shiftTableRowIndex = 0;

		return Hmma090B0Page.class;
	}

	/**
	 * 日付指定追加画面遷移
	 * @return
	 * @throws ParseException
	 */
	public Class<?> doHmma090B11() throws ParseException {

		this.returnOK = false;

		this.doCheck();
		targetColIdx = String.valueOf(this.staffCellIndex);
		this.staffCellIndex = 0;
		this.shiftTableRowIndex = 0;

		return Hmma090B11Page.class;
	}

	/**
	 * 特定曜日追加画面遷移
	 * @return
	 * @throws ParseException
	 */
	public Class<?> doHmma090B12() throws ParseException {

		this.returnOK = false;

		this.doCheck();
		targetColIdx = String.valueOf(this.staffCellIndex);
		this.staffCellIndex = 0;
		this.shiftTableRowIndex = 0;

		return Hmma090B12Page.class;
	}

	/**
	 * 年月内の日にち曜日リスト取得
	 * @param nen 年
	 * @param nen 月
	 * @param lastDay 月末日
	 * @return 日にちリスト
	 */
	private List<String> getDaysAndWeekDays(int nen, int month, int lastDay) {

		Calendar calendar = new GregorianCalendar(nen, month-1, 1);
		int weekDayCnt = calendar.get(Calendar.DAY_OF_WEEK) -1;
		List<String> rtnList = new ArrayList<String>();
		for (int i = 1; i <= lastDay; i++) {
			rtnList.add(String.valueOf(i) + WEEKDAY_LABEL_LIST[weekDayCnt]);
			weekDayCnt++;
			if (weekDayCnt >= WEEKDAY_LABEL_LIST.length) {
				weekDayCnt = 0;
			}
		}
		return  rtnList;
	}

	/**
	 * 日付のDate型取得
	 * @param nen 年
	 * @param nen 月
	 * @param day day
	 * @return 日にちリスト
	 */
	private Date getDay(int nen, int month, int day) {
		Calendar calendar = new GregorianCalendar(nen, month-1, day);
		return  new Date(calendar.getTimeInMillis());
	}

	/**
	 * 年月コンボボックス変更イベント処理
	 * @return Class
	 */
	public Class<?> doChangeYearMonth() throws IOException {

		Calendar calendar = Calendar.getInstance();
		int year = calendar.get(Calendar.YEAR);
		int yearCnt=0;
		if (yearLabel != null) {
			for (FormListDto d : this.yearItems) {
				if (d.getLabel().equals(yearLabel)) {
					year = Integer.parseInt(d.getValue());
					break;
				}
				yearCnt++;
			}
		}
		int month = calendar.get(Calendar.MONTH);
		int monthCnt=0;
		if (this.monthLabel != null) {
			for (FormListDto d : this.monthItems) {
				if (d.getLabel().equals(monthLabel)) {
					break;
				}
				monthCnt++;
			}
		}
		if (yearCnt >= this.yearItems.size()-1
				&& monthCnt >= this.monthItems.size()-1) {
			this.nextMonth = false;
		} else {
			this.nextMonth = true;
		}
		if (yearCnt==0 && monthCnt==month) {
			this.prevMonth = false;
		} else {
			this.prevMonth = true;
		}
		if (true == this.enableModifyPastWorkShift) {
			this.prevMonth = true;
		}

        int date = 1;
        calendar.set(year, month-1, date);
        int last = calendar.getActualMaximum(Calendar.DATE);

		// 画面描画
        this.rendering(year, month, date, last);

        //スクロール位置初期化
        this.scrollTopVal = null;
        this.scrollLeftVal = null;

		return Hmma09087Page.class;
	}

	/**
	 * 年コンボボックス設定
	 * @return 年コンボボックス
	 */
	private List<FormListDto> getYearList(){

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		// 現在日付取得
		Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
		for (int i = 0; i < CAN_RESERVE_YEARS; i++) {
			String yearStr = String.valueOf(year + i);

			FormListDto dto = new FormListDto(yearStr, yearStr);
			formList.add(dto);
		}
		return formList;
	}

	/**
	 * 月コンボボックス設定
	 * @return 月コンボボックス
	 */
	private List<FormListDto> getMonthList(){

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		for (int i = 1; i <= 12; i++) {
			String monthStr = String.valueOf(i);

			FormListDto dto = new FormListDto(monthStr, monthStr);
			formList.add(dto);
		}
		return formList;
	}

	/**
	 * 担当者セルの取得
	 * @param day 対象日
	 * @param year 対象年
	 * @param month 対象月
	 * @param weekCd 週コード
	 * @param teikyuTenkyubiList 定休・店休日リスト
	 * @param staffId 担当者ID
	 * @param staffName 担当者名
	 * @param staffNameFurigana 担当者名フリガナ
	 * @return 担当者セルデータ
	 */
	private StaffCellDto getStaffCell(Date day, int year, int month, int weekCd, List<HolidayDto> teikyuTenkyubiList, String staffId, String staffName, String staffNameFurigana) {

		StaffCellDto cell = new StaffCellDto();
		cell.day = GrDate.dateToStr(day, FORMAT_YYYYMMDD);
		cell.staffId = staffId;
		cell.staffName = staffName;
		cell.staffNameFurigana = staffNameFurigana;
		cell.CompanyCd = this.hansokuUserDto.getCompanyCd();
		cell.officeCd = this.officeCd;
		// フラグ初期化
		cell.nonDataEnable = false;
		cell.nonDataDisable = false;
		cell.teikyubi = false;
		cell.tenkyubi = false;
		cell.holidayEnable = false;
		cell.holidayDisable = false;
		cell.workEnable = false;
		cell.workDisable = false;
		cell.reservation11 = false;
		cell.reservation12 = false;
		cell.reservation21 = false;
		cell.reservation22 = false;

		cell.restEnable  = false;
		cell.restEnable2 = false;
		cell.restEnable3 = false;
		cell.otherEnable = false;
		Timestamp tagetDay = GrDate.dateToTimestamp(day);
		cell.targetDay = GrDate.timestampToStr(tagetDay, HmConst.FORMAT_YYYYMMDD);

		// 過去日判定
		boolean isKakobi = GrDate.dateToStr(day, FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(systemNowDate, FORMAT_YYYYMMDD)) < 0;
		if (true == this.enableModifyPastWorkShift) {
			// 過去日シフト変更可の場合は常にfalseとする isKakobi is always false if modify past work shift enabled
			isKakobi = false;
		}
		if (isKakobi) {
			cell.nonDataEnable = false;
			cell.nonDataDisable = true;
		} else {
			cell.nonDataEnable = true;
			cell.nonDataDisable = false;
		}

		// 定休日、店休日の判定
		if (teikyuTenkyubiList != null) {
			for (HolidayDto dto : teikyuTenkyubiList) {
				if (day.equals(dto.getHolHoliday())) {
					if (dto.isAutoRegFlg()) {
						cell.teikyubi = true;
						cell.tenkyubi = false;
					} else {
						cell.teikyubi = false;
						cell.tenkyubi = true;
					}
					cell.nonDataEnable = false;
					cell.nonDataDisable = false;
					return cell;
				}
			}
		}
		// 店員休日時間レコード取得
		userHolidayDtortn = this.holidayTimeDao.selectByUserId(cell.CompanyCd, cell.officeCd, cell.staffId);
		for (int i = 0; i < userHolidayDtortn.length; i++) {
				HaUserHolidayTimeDto rec = userHolidayDtortn[i];

				String strDay = GrDate.dateToStr(day, FORMAT_YYYYMMDD);
				String strHuhDay = GrDate.dateToStr(rec.getHuhDay(), FORMAT_YYYYMMDD);
				String strHuhEndDay = GrDate.dateToStr(rec.getHuhEndDay(), FORMAT_YYYYMMDD);

				if (rec.getHuhHolidayFlg()) {
					// 休日レコードの場合
					if (rec.getHuhDayWeekFlg()) {
						// 日付指定の場合
						if (GrDate.timestampToStr(rec.getHuhDay(), FORMAT_YYYYMMDD).equals(
								GrDate.dateToStr(day, FORMAT_YYYYMMDD))) {
							// 日付が一致したら
							// 休日の場合
							cell.weekCd = "0";
							if (isKakobi) {
								// 過去日の場合
								cell.holidayEnable = false;
								cell.holidayDisable = true;
								cell.nonDataEnable = false;
								cell.nonDataDisable = false;
							} else {
								cell.holidayEnable = true;
								cell.holidayDisable = false;
								cell.nonDataEnable = false;
								cell.nonDataDisable = false;
							}
						}
					} else {
						// 曜日指定の場合
						if (Integer.parseInt(rec.getHuhWeekCd()) == weekCd) {
							if (rec.getHuhEveryWeekFlg()) {
								if(!(strDay.compareTo(strHuhDay) >= 0)) continue;
								// 開始期間から最終期間内であれば処理
								if(!(null == strHuhEndDay || strDay.compareTo(strHuhEndDay) <= 0)) continue;

								cell.weekCd = String.valueOf(weekCd);
									// 曜日が一致
									if (isKakobi) {
										// 過去日の場合
										cell.holidayEnable = false;
										cell.holidayDisable = true;
										cell.nonDataEnable = false;
										cell.nonDataDisable = false;
									} else {
										cell.holidayEnable = true;
										cell.holidayDisable = false;
										cell.nonDataEnable = false;
										cell.nonDataDisable = false;
									}
							} else {
								if (rec.getHuhFirstWeekFlg()) {
									if (strDay.equals(this.getWeekInMonth(year, month, 1, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
										// 開始期間から最終期間内であれば処理
										if(!(null == strHuhEndDay ||strDay.compareTo(strHuhEndDay) <= 0)) continue;
										// 第１曜日と同一であれば休日
										cell.holidayEnable = true;
										cell.holidayDisable = false;
										cell.nonDataEnable = false;
										cell.nonDataDisable = false;
										cell.weekCd = String.valueOf(weekCd);
										if (isKakobi) {
											// 過去日の場合
											cell.holidayEnable = false;
											cell.holidayDisable = true;
											cell.nonDataEnable = false;
											cell.nonDataDisable = false;
										}
									}
								}
								if (rec.getHuhSecondWeekFlg()) {
									if (strDay.equals(this.getWeekInMonth(year, month, 2, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
										// 開始期間から最終期間内であれば処理
										if(!(null == strHuhEndDay || strDay.compareTo(strHuhEndDay) <= 0)) continue;
										cell.holidayEnable = true;
										cell.holidayDisable = false;
										cell.nonDataEnable = false;
										cell.nonDataDisable = false;
										cell.weekCd = String.valueOf(weekCd);
										if (isKakobi) {
											// 過去日の場合
											cell.holidayEnable = false;
											cell.holidayDisable = true;
											cell.nonDataEnable = false;
											cell.nonDataDisable = false;
										}
									}

								}
								if (rec.getHuhThirdWeekFlg()) {
									if (strDay.equals(this.getWeekInMonth(year, month, 3, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
										// 開始期間から最終期間内であれば処理
										if(!(null == strHuhEndDay || strDay.compareTo(strHuhEndDay) <= 0)) continue;
										cell.holidayEnable = true;
										cell.holidayDisable = false;
										cell.nonDataEnable = false;
										cell.nonDataDisable = false;
										cell.weekCd = String.valueOf(weekCd);
										if (isKakobi) {
											// 過去日の場合
											cell.holidayEnable = false;
											cell.holidayDisable = true;
											cell.nonDataEnable = false;
											cell.nonDataDisable = false;
										}
									}

								}
								if (rec.getHuhFourthWeekFlg()) {
									if (strDay.equals(this.getWeekInMonth(year, month, 4, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
										// 開始期間から最終期間内であれば処理
										if(!(null == strHuhEndDay || strDay.compareTo(strHuhEndDay) <= 0)) continue;
										cell.holidayEnable = true;
										cell.holidayDisable = false;
										cell.nonDataEnable = false;
										cell.nonDataDisable = false;
										cell.weekCd = String.valueOf(weekCd);
										if (isKakobi) {
											// 過去日の場合
											cell.holidayEnable = false;
											cell.holidayDisable = true;
											cell.nonDataEnable = false;
											cell.nonDataDisable = false;
										}
									}
								}
								if (rec.getHuhFifthWeekFlg()) {
									if (strDay.equals(this.getWeekInMonth(year, month, 5, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
										// 開始期間から最終期間内であれば処理
										if(!(null == strHuhEndDay || strDay.compareTo(strHuhEndDay) <= 0)) continue;
										cell.holidayEnable = true;
										cell.holidayDisable = false;
										cell.nonDataEnable = false;
										cell.nonDataDisable = false;
										cell.weekCd = String.valueOf(weekCd);
										if (isKakobi) {
											// 過去日の場合
											cell.holidayEnable = false;
											cell.holidayDisable = true;
											cell.nonDataEnable = false;
											cell.nonDataDisable = false;
										}
									}
								}
							}
						}
					}
				} else {
					// 勤務時間レコードの場合
					if (rec.getHuhDayWeekFlg()) {
						// 日付指定の場合
						if (GrDate.timestampToStr(rec.getHuhDay(), FORMAT_YYYYMMDD).equals(GrDate.dateToStr(day, FORMAT_YYYYMMDD))) {
							// 日付が一致したら
							cell.weekCd = "0";
							if (isKakobi) {
								cell.workDisable = true;
								cell.workEnable = false;
								cell.nonDataEnable = false;
								cell.nonDataDisable = false;
								cell.workStartTime2 = GrDate.timestampToStr(rec.getHuhWorkStartTime(), FORMAT_HHMM);
								cell.workEndTime2 = GrDate.timestampToStr(rec.getHuhWorkEndTime(), FORMAT_HHMM);
							} else {
								cell.workDisable = false;
								cell.workEnable = true;
								cell.nonDataEnable = false;
								cell.nonDataDisable = false;
								cell.workStartTime1 = GrDate.timestampToStr(rec.getHuhWorkStartTime(), FORMAT_HHMM);
								cell.workEndTime1 = GrDate.timestampToStr(rec.getHuhWorkEndTime(), FORMAT_HHMM);

							}
							if (rec.getHuhReservationImpossibleFirstFlg()) {
								// 予約不可フラグ１
								if (isKakobi) {
									cell.reservation21 = true;
									cell.reserveImpossibleStartTime21 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstStartTime(), FORMAT_HHMM);
									cell.reserveImpossibleEndTime21 = GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstEndTime(), FORMAT_HHMM);
								} else {
									cell.reservation11 = true;
									cell.reserveImpossibleStartTime11 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstStartTime(), FORMAT_HHMM);
									cell.reserveImpossibleEndTime11 = GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstEndTime(), FORMAT_HHMM);
								}

							}
							if (rec.getHuhReservationImpossibleSecondFlg()) {
								if (isKakobi) {
									// 予約不可フラグ２
									cell.reservation22 = true;
									cell.reserveImpossibleStartTime22 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondStartTime(), FORMAT_HHMM);
									cell.reserveImpossibleEndTime22 = GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondEndTime(), FORMAT_HHMM);
								} else {
									cell.reservation12 = true;
									cell.reserveImpossibleStartTime12 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondStartTime(), FORMAT_HHMM);
									cell.reserveImpossibleEndTime12 = GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondEndTime(), FORMAT_HHMM);
								}

							}
							// 勤怠管理が有効な場合に適応させる。
							setStaffCellDtoOfAttendanceData(rec, cell, isKakobi);

							//背景色
							cell.backgroundColorCd = rec.getBackgroundColorCd();

							//文字色
							cell.colorCd = rec.getColorCd();

							//hover色
							cell.hoverColorCd = rec.getHoverColorCd();

							//シフトパターン名
							cell.shiftPatternNm = rec.getShiftPatternNm();

							cell.workDayFlg = rec.isWorkDayFlg();
							cell.weekDayFlg = rec.isWeekDayFlg();
							cell.holiDayFlg = rec.isHoliDayFlg();
						}
					} else {
						// 曜日指定の場合
						if (Integer.parseInt(rec.getHuhWeekCd()) == weekCd) {
							// 曜日が一致
							if (rec.getHuhEveryWeekFlg()) {
								if(!(strDay.compareTo(strHuhDay) >= 0)) continue;
								// 開始期間から最終期間内であれば処理
								if(!(null == strHuhEndDay || strDay.compareTo(strHuhEndDay) <= 0)) continue;

								// 毎週の場合
								if (isKakobi) {
									cell.workDisable = true;
									cell.workEnable = false;
									cell.nonDataEnable = false;
									cell.nonDataDisable = false;
									cell.workStartTime2 = GrDate.timestampToStr(rec.getHuhWorkStartTime(), FORMAT_HHMM);
									cell.workEndTime2 = GrDate.timestampToStr(rec.getHuhWorkEndTime(), FORMAT_HHMM);
									cell.weekCd = String.valueOf(weekCd);

								} else {
									cell.workDisable = false;
									cell.workEnable = true;
									cell.nonDataEnable = false;
									cell.nonDataDisable = false;
									cell.workStartTime1 = GrDate.timestampToStr(rec.getHuhWorkStartTime(), FORMAT_HHMM);
									cell.workEndTime1 = GrDate.timestampToStr(rec.getHuhWorkEndTime(), FORMAT_HHMM);
									cell.weekCd = String.valueOf(weekCd);

								}
								if (rec.getHuhReservationImpossibleFirstFlg()) {
									if (isKakobi) {
										cell.reservation21 = true;
										cell.reserveImpossibleStartTime21 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstStartTime(), FORMAT_HHMM);
										cell.reserveImpossibleEndTime21 = GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstEndTime(), FORMAT_HHMM);
									} else {
										cell.reservation11 = true;
										cell.reserveImpossibleStartTime11 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstStartTime(), FORMAT_HHMM);
										cell.reserveImpossibleEndTime11 = GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstEndTime(), FORMAT_HHMM);
									}
								}
								if (rec.getHuhReservationImpossibleSecondFlg()) {
									if (isKakobi) {
										// 予約不可フラグ２
										cell.reservation22 = true;
										cell.reserveImpossibleStartTime22 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondStartTime(), FORMAT_HHMM);
										cell.reserveImpossibleEndTime22 = GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondEndTime(), FORMAT_HHMM);
									} else {
										cell.reservation12 = true;
										cell.reserveImpossibleStartTime12 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondStartTime(), FORMAT_HHMM);
										cell.reserveImpossibleEndTime12 = GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondEndTime(), FORMAT_HHMM);
									}
								}
								setStaffCellDtoOfAttendanceData(rec, cell, isKakobi);
							// 第1フラグ
							} else if (rec.getHuhFirstWeekFlg()) {
								if (strDay.equals(this.getWeekInMonth(year, month, 1, weekCd)) && strDay.compareTo(strHuhDay) >= 0) {
									// 開始期間から最終期間内であれば処理
									if(!(null == strHuhEndDay || strDay.compareTo(strHuhEndDay) <= 0)) continue;
									// 第１曜日と同一
									if (isKakobi) {
										cell.workDisable = true;
										cell.workEnable = false;
										cell.nonDataEnable = false;
										cell.nonDataDisable = false;
										cell.workStartTime2 = GrDate.timestampToStr(rec.getHuhWorkStartTime(), FORMAT_HHMM);
										cell.workEndTime2 = GrDate.timestampToStr(rec.getHuhWorkEndTime(), FORMAT_HHMM);
										cell.weekCd = String.valueOf(weekCd);
									} else {
										cell.workDisable = false;
										cell.workEnable = true;
										cell.nonDataEnable = false;
										cell.nonDataDisable = false;
										cell.workStartTime1 = GrDate.timestampToStr(rec.getHuhWorkStartTime(), FORMAT_HHMM);
										cell.workEndTime1 = GrDate.timestampToStr(rec.getHuhWorkEndTime(), FORMAT_HHMM);
										cell.weekCd = String.valueOf(weekCd);
									}
									if (rec.getHuhReservationImpossibleFirstFlg()) {
										if (isKakobi) {
											cell.reservation21 = true;
											cell.reserveImpossibleStartTime21 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime21 = GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstEndTime(), FORMAT_HHMM);
										} else {
											cell.reservation11 = true;
											cell.reserveImpossibleStartTime11 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime11 = GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstEndTime(), FORMAT_HHMM);
										}
									}
									if (rec.getHuhReservationImpossibleSecondFlg()) {
										if (isKakobi) {
											// 予約不可フラグ２
											cell.reservation22 = true;
											cell.reserveImpossibleStartTime22 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime22 = GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondEndTime(), FORMAT_HHMM);
										} else {
											cell.reservation12 = true;
											cell.reserveImpossibleStartTime12 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime12 = GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondEndTime(), FORMAT_HHMM);
										}
									}
									setStaffCellDtoOfAttendanceData(rec, cell, isKakobi);
								}
							// 第2フラグ
							} else if (rec.getHuhSecondWeekFlg()) {
								if (strDay.equals(this.getWeekInMonth(year, month, 2, weekCd)) && strDay.compareTo(strHuhDay) >= 0) {
									// 開始期間から最終期間内であれば処理
									if(!(null == strHuhEndDay || strDay.compareTo(strHuhEndDay) <= 0)) continue;

									if (isKakobi) {
										cell.workDisable = true;
										cell.workEnable = false;
										cell.nonDataEnable = false;
										cell.nonDataDisable = false;
										cell.workStartTime2 = GrDate.timestampToStr(rec.getHuhWorkStartTime(), FORMAT_HHMM);
										cell.workEndTime2 = GrDate.timestampToStr(rec.getHuhWorkEndTime(), FORMAT_HHMM);
										cell.weekCd = String.valueOf(weekCd);
									} else {
										cell.workDisable = false;
										cell.workEnable = true;
										cell.nonDataEnable = false;
										cell.nonDataDisable = false;
										cell.workStartTime1 = GrDate.timestampToStr(rec.getHuhWorkStartTime(), FORMAT_HHMM);
										cell.workEndTime1 = GrDate.timestampToStr(rec.getHuhWorkEndTime(), FORMAT_HHMM);
										cell.weekCd = String.valueOf(weekCd);
									}
									if (rec.getHuhReservationImpossibleFirstFlg()) {
										// 予約不可フラグ１
										if (isKakobi) {
											cell.reservation21 = true;
											cell.reserveImpossibleStartTime21 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime21 = GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstEndTime(), FORMAT_HHMM);
										} else {
											cell.reservation11 = true;
											cell.reserveImpossibleStartTime11 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime11 = GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstEndTime(), FORMAT_HHMM);
										}
									}
									if (rec.getHuhReservationImpossibleSecondFlg()) {
										if (isKakobi) {
											// 予約不可フラグ２
											cell.reservation22 = true;
											cell.reserveImpossibleStartTime22 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime22 = GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondEndTime(), FORMAT_HHMM);
										} else {
											cell.reservation12 = true;
											cell.reserveImpossibleStartTime12 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime12 = GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondEndTime(), FORMAT_HHMM);
										}
									}
									setStaffCellDtoOfAttendanceData(rec, cell, isKakobi);
								}
							} else if (rec.getHuhThirdWeekFlg()) {
								// 第3フラグ
								if (strDay.equals(this.getWeekInMonth(year, month, 3, weekCd)) && strDay.compareTo(strHuhDay) >= 0) {
									// 開始期間から最終期間内であれば処理
									if(!(null == strHuhEndDay || strDay.compareTo(strHuhEndDay) <= 0)) continue;

									if (isKakobi) {
										cell.workDisable = true;
										cell.workEnable = false;
										cell.nonDataEnable = false;
										cell.nonDataDisable = false;
										cell.workStartTime2 = GrDate.timestampToStr(rec.getHuhWorkStartTime(), FORMAT_HHMM);
										cell.workEndTime2 = GrDate.timestampToStr(rec.getHuhWorkEndTime(), FORMAT_HHMM);
										cell.weekCd = String.valueOf(weekCd);
									} else {
										cell.workDisable = false;
										cell.workEnable = true;
										cell.nonDataEnable = false;
										cell.nonDataDisable = false;
										cell.workStartTime1 = GrDate.timestampToStr(rec.getHuhWorkStartTime(), FORMAT_HHMM);
										cell.workEndTime1 = GrDate.timestampToStr(rec.getHuhWorkEndTime(), FORMAT_HHMM);
										cell.weekCd = String.valueOf(weekCd);
									}
									if (rec.getHuhReservationImpossibleFirstFlg()) {
										if (isKakobi) {
											cell.reservation21 = true;
											cell.reserveImpossibleStartTime21 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime21 = GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstEndTime(), FORMAT_HHMM);
										} else {
											cell.reservation11 = true;
											cell.reserveImpossibleStartTime11 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime11 = GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstEndTime(), FORMAT_HHMM);
										}
									}
									if (rec.getHuhReservationImpossibleSecondFlg()) {
										if (isKakobi) {
											// 予約不可フラグ２
											cell.reservation22 = true;
											cell.reserveImpossibleStartTime22 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime22 = GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondEndTime(), FORMAT_HHMM);
										} else {
											cell.reservation12 = true;
											cell.reserveImpossibleStartTime12 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime12 = GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondEndTime(), FORMAT_HHMM);
										}
									}
									setStaffCellDtoOfAttendanceData(rec, cell, isKakobi);
								}
							} else 	if (rec.getHuhFourthWeekFlg()) {
								// 第4フラグ
								if (strDay.equals(this.getWeekInMonth(year, month, 4, weekCd)) && strDay.compareTo(strHuhDay) >= 0) {
									// 開始期間から最終期間内であれば処理
									if(!(null == strHuhEndDay || strDay.compareTo(strHuhEndDay) <= 0)) continue;

									if (isKakobi) {
										cell.workDisable = true;
										cell.workEnable = false;
										cell.nonDataEnable = false;
										cell.nonDataDisable = false;
										cell.workStartTime2 = GrDate.timestampToStr(rec.getHuhWorkStartTime(), FORMAT_HHMM);
										cell.workEndTime2 = GrDate.timestampToStr(rec.getHuhWorkEndTime(), FORMAT_HHMM);
										cell.weekCd = String.valueOf(weekCd);
									} else {
										cell.workDisable = false;
										cell.workEnable = true;
										cell.nonDataEnable = false;
										cell.nonDataDisable = false;
										cell.workStartTime1 = GrDate.timestampToStr(rec.getHuhWorkStartTime(), FORMAT_HHMM);
										cell.workEndTime1 = GrDate.timestampToStr(rec.getHuhWorkEndTime(), FORMAT_HHMM);
										cell.weekCd = String.valueOf(weekCd);
									}
									if (rec.getHuhReservationImpossibleFirstFlg()) {
										if (isKakobi) {
											cell.reservation21 = true;
											cell.reserveImpossibleStartTime21 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime21 = GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstEndTime(), FORMAT_HHMM);
										} else {
											cell.reservation11 = true;
											cell.reserveImpossibleStartTime11 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime11 = GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstEndTime(), FORMAT_HHMM);
										}
									}
									if (rec.getHuhReservationImpossibleSecondFlg()) {
										if (isKakobi) {
											// 予約不可フラグ２
											cell.reservation22 = true;
											cell.reserveImpossibleStartTime22 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime22 = GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondEndTime(), FORMAT_HHMM);
										} else {
											cell.reservation12 = true;
											cell.reserveImpossibleStartTime12 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime12 = GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondEndTime(), FORMAT_HHMM);
										}
									}
									setStaffCellDtoOfAttendanceData(rec, cell, isKakobi);
								}
							} else 	if (rec.getHuhFifthWeekFlg()) {
								// 第5フラグ
								if (strDay.equals(this.getWeekInMonth(year, month, 5, weekCd)) && strDay.compareTo(strHuhDay) >= 0) {
									// 開始期間から最終期間内であれば処理
									if(!(null == strHuhEndDay || strDay.compareTo(strHuhEndDay) <= 0)) continue;
									if (isKakobi) {
										cell.workDisable = true;
										cell.workEnable = false;
										cell.nonDataEnable = false;
										cell.nonDataDisable = false;
										cell.workStartTime2 = GrDate.timestampToStr(rec.getHuhWorkStartTime(), FORMAT_HHMM);
										cell.workEndTime2 = GrDate.timestampToStr(rec.getHuhWorkEndTime(), FORMAT_HHMM);
										cell.weekCd = String.valueOf(weekCd);
									} else {
										cell.workDisable = false;
										cell.workEnable = true;
										cell.nonDataEnable = false;
										cell.nonDataDisable = false;
										cell.workStartTime1 = GrDate.timestampToStr(rec.getHuhWorkStartTime(), FORMAT_HHMM);
										cell.workEndTime1 = GrDate.timestampToStr(rec.getHuhWorkEndTime(), FORMAT_HHMM);
										cell.weekCd = String.valueOf(weekCd);
									}
									if (rec.getHuhReservationImpossibleFirstFlg()) {
										if (isKakobi) {
											cell.reservation21 = true;
											cell.reserveImpossibleStartTime21 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime21 = GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstEndTime(), FORMAT_HHMM);
										} else {
											cell.reservation11 = true;
											cell.reserveImpossibleStartTime11 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime11 = GrDate.timestampToStr(rec.getHuhReservationImpossibleFirstEndTime(), FORMAT_HHMM);
										}
									}
									if (rec.getHuhReservationImpossibleSecondFlg()) {
										if (isKakobi) {
											// 予約不可フラグ２
											cell.reservation22 = true;
											cell.reserveImpossibleStartTime22 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime22 = GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondEndTime(), FORMAT_HHMM);
										} else {
											cell.reservation12 = true;
											cell.reserveImpossibleStartTime12 =  GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondStartTime(), FORMAT_HHMM);
											cell.reserveImpossibleEndTime12 = GrDate.timestampToStr(rec.getHuhReservationImpossibleSecondEndTime(), FORMAT_HHMM);
										}
									}
									setStaffCellDtoOfAttendanceData(rec, cell, isKakobi);
								}
							}
//							setStaffCellDtoOfAttendanceData(rec, cell , isKakobi );

							//背景色
							cell.backgroundColorCd = rec.getBackgroundColorCd();

							//文字色
							cell.colorCd = rec.getColorCd();

							//hover色
							cell.hoverColorCd = rec.getHoverColorCd();

							//シフトパターン名
							cell.shiftPatternNm = rec.getShiftPatternNm();

							cell.workDayFlg = rec.isWorkDayFlg();
							cell.weekDayFlg = rec.isWeekDayFlg();
							cell.holiDayFlg = rec.isHoliDayFlg();
						}
					}
				}
		}
		return cell;
	}

	/**
	 * 勤怠管理が有効な場合のデータをセルへ反映させる
	 * @param dto
	 * @param cell
	 * @param isKakobi
	 */
	private void setStaffCellDtoOfAttendanceData( HaUserHolidayTimeDto dto , StaffCellDto cell , boolean isKakobi ) {
		if( !isHaUserAttendanceEnable() ) {
			restEnable  = false;
			restEnable2 = false;
			restEnable3 = false;
			otherEnable = false;
			return;
		}

		if( dto.getHuhRestStartTime() != null){
			// 休憩時間の設定
			String restStartTime = this.getTimeStrAsNextDay( dto.getHuhRestStartTime() , dto.getHuhRestStartTimeNextDayFlg() );
			String restEndTime   = this.getTimeStrAsNextDay( dto.getHuhRestEndTime() , dto.getHuhRestEndTimeNextDayFlg() );
			cell.restEnable = isTimeEnable( restStartTime , restEndTime );
			if( !isKakobi ) {
				cell.restStartTime = restStartTime;
				cell.restEndTime   = restEndTime;
			} else {
				cell.restStartTimePest = restStartTime;
				cell.restEndTimePest   = restEndTime;
			}

			// 折衝・その他時間の設定
			String otherStartTime = this.getTimeStrAsNextDay( dto.getHuhOtherStartTime() , dto.getHuhOtherStartTimeNextDayFlg() );
			String otherEndTime   = this.getTimeStrAsNextDay( dto.getHuhOtherEndTime()   , dto.getHuhOtherEndTimeNextDayFlg() );
			cell.otherEnable = isTimeEnable( otherStartTime , otherEndTime );
			if( !isKakobi ) {
				cell.otherStartTime = otherStartTime;
				cell.otherEndTime = otherEndTime;
			} else {
				cell.otherStartTimePest = otherStartTime;
				cell.otherEndTimePest = otherEndTime;
			}
		}

		if( dto.getHuhRestStartTime2() != null){
			// 休憩時間2の設定
			String restStartTime2 = this.getTimeStrAsNextDay( dto.getHuhRestStartTime2() , dto.isHuhRestStartTime2nextDayFlag() );
			String restEndTime2   = this.getTimeStrAsNextDay( dto.getHuhRestEndTime2() , dto.isHuhRestEndTime2nextDayFlag() );
			cell.restEnable2 = isTimeEnable( restStartTime2 , restEndTime2 );
			if( !isKakobi ) {
				cell.restStartTime2 = restStartTime2;
				cell.restEndTime2   = restEndTime2;
			} else {
				cell.restStartTime2Pest = restStartTime2;
				cell.restEndTime2Pest   = restEndTime2;
			}

			// 折衝・その他時間の設定
			String otherStartTime = this.getTimeStrAsNextDay( dto.getHuhOtherStartTime() , dto.getHuhOtherStartTimeNextDayFlg() );
			String otherEndTime   = this.getTimeStrAsNextDay( dto.getHuhOtherEndTime()   , dto.getHuhOtherEndTimeNextDayFlg() );
			cell.otherEnable = isTimeEnable( otherStartTime , otherEndTime );
			if( !isKakobi ) {
				cell.otherStartTime = otherStartTime;
				cell.otherEndTime = otherEndTime;
			} else {
				cell.otherStartTimePest = otherStartTime;
				cell.otherEndTimePest = otherEndTime;
			}
		}

		if( dto.getHuhRestStartTime3() != null){
			// 休憩時間3の設定
			String restStartTime3 = this.getTimeStrAsNextDay( dto.getHuhRestStartTime3() , dto.isHuhRestStartTime3nextDayFlag() );
			String restEndTime3   = this.getTimeStrAsNextDay( dto.getHuhRestEndTime3() , dto.isHuhRestEndTime3nextDayFlag() );
			cell.restEnable3 = isTimeEnable( restStartTime3 , restEndTime3 );
			if( !isKakobi ) {
				cell.restStartTime3 = restStartTime3;
				cell.restEndTime3   = restEndTime3;
			} else {
				cell.restStartTime3Pest = restStartTime3;
				cell.restEndTime3Pest   = restEndTime3;
			}

			// 折衝・その他時間の設定
			String otherStartTime = this.getTimeStrAsNextDay( dto.getHuhOtherStartTime() , dto.getHuhOtherStartTimeNextDayFlg() );
			String otherEndTime   = this.getTimeStrAsNextDay( dto.getHuhOtherEndTime()   , dto.getHuhOtherEndTimeNextDayFlg() );
			cell.otherEnable = isTimeEnable( otherStartTime , otherEndTime );
			if( !isKakobi ) {
				cell.otherStartTime = otherStartTime;
				cell.otherEndTime = otherEndTime;
			} else {
				cell.otherStartTimePest = otherStartTime;
				cell.otherEndTimePest = otherEndTime;
			}
		}

	}

	/**
	 * 24時間を越えたデータを考慮する時間データを取得する
	 * @param timeStr
	 * @param isNextDay
	 * @return
	 */
	private String getTimeStrAsNextDay( Timestamp time , boolean isNextDayFlg )
	{
		String timeStr = GrDate.timestampToStr( time , FORMAT_HHMM );
		if( GrStr.isBlank(timeStr) ) {
			return null;
		}
		if( !isNextDayFlg ) {
			return timeStr;
		}
		// 24時間以降が設定されている場合、パースして時間文字列を再構築
		final String TIME_FORMAT_SEPALATE = ":";
		String[] timeArr  = timeStr.split( TIME_FORMAT_SEPALATE );
		final int NEXT_DAY_HOUR = 24;
		int hour = Integer.parseInt(timeArr[0]) + NEXT_DAY_HOUR;
		StringBuilder sb = new StringBuilder();
		sb.append( String.valueOf(hour) );
		sb.append( TIME_FORMAT_SEPALATE );
		sb.append(timeArr[1]); // minitus
		return sb.toString();
	}

	/**
	 * 指定日時が有効か判断する
	 * @param startTime
	 * @param endTime
	 * @return
	 */
	private boolean isTimeEnable( String startTime , String endTime ) {
		// 開始～終了のいづれかが未設定であっても無効として処理する
		if( GrStr.isBlank(startTime) || GrStr.isBlank(endTime) ) {
			return false;
		}
		return true;
	}

	/**
	 * 定休・店休日取得
	 * @param companyCd 会社コード
	 * @param officeCd  オフィスコード
	 * @return 定休・店休日リスト
	 */
	private List<HolidayDto> getTeikyuTenkyubi(Integer companyCd, Integer officeCd) {
		return hmma09087Logic.selectHolidayList(companyCd, officeCd);
	}

	/**
	 * 週コード取得
	 * @param nen 年
	 * @param month 月
	 * @param day 日
	 * @return 1:日曜、2:月曜、3:火曜、4:水曜、5:木曜、6:金曜、7:土曜
	 */
	private int getWeekDayCd (int nen, int month, int day) {
		Calendar calendar = new GregorianCalendar(nen, month-1, day);
		return calendar.get(Calendar.DAY_OF_WEEK);
	}

	/**
	 * 第○曜日を取得する
	 * @param inMonthCnt 月の何番目か
	 * @param weekDayCd 週コード（1:日曜～7:土曜）
	 * @return 第○曜日の日付
	 */
	private String getWeekInMonth(int nen, int month, int inMonthCnt, int weekDayCd) {
		try {
			Calendar cal = new GregorianCalendar(nen, month-1, 1);
			cal.set(Calendar.DAY_OF_WEEK_IN_MONTH ,inMonthCnt);
			cal.set(Calendar.DAY_OF_WEEK,weekDayCd);
			if (cal.getTime() != null) {
				return GrDate.dateToStr(cal.getTime(), FORMAT_YYYYMMDD);
			}
		} catch (Exception e){

		}
		return "";
	}

	/**
	 * シフトチェック
	 * @throws ParseException
	 */
	public Class<?> doCheck() throws ParseException {

		this.shiftTableRowIndex = 0;
		this.staffCellIndex = 0;
		this.sPatternAddIndex = 0;

		List<HaUserHolidayTimeDto> rtnList = new ArrayList<HaUserHolidayTimeDto>();
		this.siftAddItems = rtnList;

		for(int iRow = this.shiftTableRowIndex ; iRow < this.shiftTableRowItems.size() ; iRow++){
			for(int iCell = this.staffCellIndex ; iCell < this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.size() ; iCell++){
				if( this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg1()){
					HaUserHolidayTimeDto rec = this.getAddDayDto();
					this.siftAddItems.add(rec);
					this.staffCellIndex++;
				}else if(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).isCheckBoxFlg2() ||
		        		this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).isCheckBoxFlg3() ||
		        		this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).isCheckBoxFlg4()) {
					HaUserHolidayTimeDto rec = this.getAddDayDto();
					this.siftAddItems.add(rec);
					this.staffCellIndex++;
				} else{
					this.staffCellIndex++;
				}
			}
			this.shiftTableRowIndex++;
			this.staffCellIndex= 0;
		}

		return null;
	}

	/**
	 * 通常削除・特定曜日の選択日付のみ削除
	 * @throws ParseException
	 */
	public Class doDelete() throws ParseException {

		Calendar cl = Calendar.getInstance();

		for(int iRow = this.shiftTableRowIndex ; iRow < this.shiftTableRowItems.size() ; iRow++){
			for(int i = this.staffCellIndex ; i < this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.size() ; i++){
				if(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg2() ||
						this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg3() ||
						this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg4()){

					this.staffId = this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).getStaffId();
					this.targetDay = GrDate.strToTimestamp(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).getDay(), FORMAT_YYYYMMDD);

					//特定曜日を取得
					List<HaUserHolidayTimeDto> haUserHolidayTimeDtoList =
						this.holidayTimeDao.selectSpecificWeekByHuhUserIdHuhDay(companyCd, officeCd, this.staffId, GrDate.timestampToStr(targetDay, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDay));

					for(HaUserHolidayTimeDto dto : haUserHolidayTimeDtoList){

						if(haUserHolidayTimeDtoList.size() > 1){
							//対象日セット
							cl.setTimeInMillis(targetDay.getTime());

							//対象日が月の第1週
							if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 1) {
								//登録レコードの月の週を確認し、一致すればfalseが返ってくる
								if (!this.checkWeekDayInMonth(cl, dto.getHuhEveryWeekFlg(), dto.getHuhFirstWeekFlg(),
			            				dto.getHuhSecondWeekFlg(),
			            				dto.getHuhThirdWeekFlg(),
			            				dto.getHuhFourthWeekFlg(),
			            				dto.getHuhFifthWeekFlg())) {

									//対象日付が特定曜日設定に含まれていれば、特定曜日設定の期間から対象日付を外す
				    				this.hmma09087Logic.breakOffHaUserHolidayTime(this.companyCd, this.officeCd, this.staffId, this.targetDay, this.getHansokuUserDto().getHaUserId());
								}
							//対象日が月の第2週
							} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 2) {
								if (!this.checkWeekDayInMonth(cl, dto.getHuhEveryWeekFlg(), dto.getHuhFirstWeekFlg(),
			            				dto.getHuhSecondWeekFlg(),
			            				dto.getHuhThirdWeekFlg(),
			            				dto.getHuhFourthWeekFlg(),
			            				dto.getHuhFifthWeekFlg())) {

									//対象日付が特定曜日設定に含まれていれば、特定曜日設定の期間から対象日付を外す
				    				this.hmma09087Logic.breakOffHaUserHolidayTime(this.companyCd, this.officeCd, this.staffId, this.targetDay, this.getHansokuUserDto().getHaUserId());
								}
							//対象日が月の第3週
							} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 3) {
								if (!this.checkWeekDayInMonth(cl, dto.getHuhEveryWeekFlg(), dto.getHuhFirstWeekFlg(),
			            				dto.getHuhSecondWeekFlg(),
			            				dto.getHuhThirdWeekFlg(),
			            				dto.getHuhFourthWeekFlg(),
			            				dto.getHuhFifthWeekFlg())) {

									//対象日付が特定曜日設定に含まれていれば、特定曜日設定の期間から対象日付を外す
				    				this.hmma09087Logic.breakOffHaUserHolidayTime(this.companyCd, this.officeCd, this.staffId, this.targetDay, this.getHansokuUserDto().getHaUserId());
								}
							//対象日が月の第4週
							} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 4) {
								if (!this.checkWeekDayInMonth(cl, dto.getHuhEveryWeekFlg(), dto.getHuhFirstWeekFlg(),
			            				dto.getHuhSecondWeekFlg(),
			            				dto.getHuhThirdWeekFlg(),
			            				dto.getHuhFourthWeekFlg(),
			            				dto.getHuhFifthWeekFlg())) {

									//対象日付が特定曜日設定に含まれていれば、特定曜日設定の期間から対象日付を外す
					    			this.hmma09087Logic.breakOffHaUserHolidayTime(this.companyCd, this.officeCd, this.staffId, this.targetDay, this.getHansokuUserDto().getHaUserId());

								}
							//対象日が月の第5週
							} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 5) {
								if (!this.checkWeekDayInMonth(cl, dto.getHuhEveryWeekFlg(), dto.getHuhFirstWeekFlg(),
			            				dto.getHuhSecondWeekFlg(),
			            				dto.getHuhThirdWeekFlg(),
			            				dto.getHuhFourthWeekFlg(),
			            				dto.getHuhFifthWeekFlg())) {

									//対象日付が特定曜日設定に含まれていれば、特定曜日設定の期間から対象日付を外す
				    				this.hmma09087Logic.breakOffHaUserHolidayTime(this.companyCd, this.officeCd, this.staffId, this.targetDay, this.getHansokuUserDto().getHaUserId());
								}
							}
						} else {

							//対象日付が特定曜日設定に含まれていれば、特定曜日設定の期間から対象日付を外す
		    				this.hmma09087Logic.breakOffHaUserHolidayTime(this.companyCd, this.officeCd, this.staffId, this.targetDay, this.getHansokuUserDto().getHaUserId());
						}
					}
				}
				this.staffCellIndex++;

			}
			this.shiftTableRowIndex++;
			this.staffCellIndex= 0;

		}

		this.shiftTableRowIndex = 0;
		this.staffCellIndex= 0;
		this.tokuteiAddFlg = false;
		this.holidayAddFlg = false;
		this.shiftPatternAddFlg = false;
		this.workDayAddFlg = false;
		this.deleteFlg = false;
		return Hmma09087Page.class;
	}

	/**
	 * 日付指定シフト・特定曜日の紐付いた日付全て削除に対応
	 * @throws ParseException
	 */
	public Class doTokuteiDelete() throws ParseException {

		Calendar cl = Calendar.getInstance();

		for(int iRow = this.shiftTableRowIndex ; iRow < this.shiftTableRowItems.size() ; iRow++){
			for(int i = this.staffCellIndex ; i < this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.size() ; i++){
				if(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg2() ||
						this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg3() ||
						this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg4()){

					this.staffId = this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).getStaffId();
					this.huhWeekCd = this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).getWeekCd();
					this.targetDay = GrDate.strToTimestamp(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).getDay(), FORMAT_YYYYMMDD);

					//特定曜日を取得
					List<HaUserHolidayTimeDto> haUserHolidayTimeDtoList =
						this.holidayTimeDao.selectSpecificWeekByHuhUserIdHuhDay(companyCd, officeCd, this.staffId, GrDate.timestampToStr(targetDay, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDay));

					if(haUserHolidayTimeDtoList.size() != 0) {
						//対象日セット
						cl.setTimeInMillis(targetDay.getTime());
						for(HaUserHolidayTimeDto dto : haUserHolidayTimeDtoList){
							//毎週登録の場合
							if(dto.getHuhEveryWeekFlg()){
								List<HaUserHolidayTimeDto> haUserHolidayTimeendDayDtoList =
									this.holidayTimeDao.selectSpecificWeekByHuhUserIdHuhDay(companyCd, officeCd, this.staffId, GrDate.timestampToStr(dto.getHuhEndDay(), "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDay));
								if(haUserHolidayTimeendDayDtoList.size() != 0){
									for(HaUserHolidayTimeDto dto2 : haUserHolidayTimeendDayDtoList){
										this.holidayTimeDao.delete(dto2);
									}
								} else {
									this.holidayTimeDao.delete(dto);
								}
							//対象日が月の第1週
							} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 1) {
								//登録レコードの月の週を確認し、一致すればfalseが返ってくる
								if (!this.checkWeekDayInMonth(cl, dto.getHuhEveryWeekFlg(), dto.getHuhFirstWeekFlg(),
			            				dto.getHuhSecondWeekFlg(),
			            				dto.getHuhThirdWeekFlg(),
			            				dto.getHuhFourthWeekFlg(),
			            				dto.getHuhFifthWeekFlg())) {

									List<HaUserHolidayTimeDto> haUserHolidayTimeendDayDtoList =
										this.holidayTimeDao.selectSpecificWeekByHuhUserIdHuhDay(companyCd, officeCd, this.staffId, GrDate.timestampToStr(dto.getHuhEndDay(), "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDay));
									if(haUserHolidayTimeendDayDtoList.size() != 0){
										for(HaUserHolidayTimeDto dto2 : haUserHolidayTimeendDayDtoList){
											this.holidayTimeDao.delete(dto2);
										}
									} else {
										this.holidayTimeDao.delete(dto);
									}
								} else {
									HaUserHolidayTimeDto[] dtos = holidayTimeDao.selectByWeekDay(companyCd, officeCd, this.staffId, this.huhWeekCd);
									for(HaUserHolidayTimeDto dtoDel : dtos){
										if (GrDate.timestampToStr(dtoDel.getHuhDay(), FORMAT_YYYYMMDD).equals(GrDate.timestampToStr(this.targetDay,  FORMAT_YYYYMMDD))) {
											targetDto=dtoDel;
											this.holidayTimeDao.delete(targetDto);
										}
									}
								}
							//対象日が月の第2週
							} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 2) {
								if (!this.checkWeekDayInMonth(cl, dto.getHuhEveryWeekFlg(), dto.getHuhFirstWeekFlg(),
			            				dto.getHuhSecondWeekFlg(),
			            				dto.getHuhThirdWeekFlg(),
			            				dto.getHuhFourthWeekFlg(),
			            				dto.getHuhFifthWeekFlg())) {

									List<HaUserHolidayTimeDto> haUserHolidayTimeendDayDtoList =
										this.holidayTimeDao.selectSpecificWeekByHuhUserIdHuhDay(companyCd, officeCd, this.staffId, GrDate.timestampToStr(dto.getHuhEndDay(), "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDay));
									if(haUserHolidayTimeendDayDtoList.size() != 0){
										for(HaUserHolidayTimeDto dto2 : haUserHolidayTimeendDayDtoList){
											this.holidayTimeDao.delete(dto2);
										}
									} else {
										this.holidayTimeDao.delete(dto);
									}
								} else {
									HaUserHolidayTimeDto[] dtos = holidayTimeDao.selectByWeekDay(companyCd, officeCd, this.staffId, this.huhWeekCd);
									for(HaUserHolidayTimeDto dtoDel : dtos){
										if (GrDate.timestampToStr(dtoDel.getHuhDay(), FORMAT_YYYYMMDD).equals(GrDate.timestampToStr(this.targetDay,  FORMAT_YYYYMMDD))) {
											targetDto=dtoDel;
											this.holidayTimeDao.delete(targetDto);
										}
									}
								}
							//対象日が月の第3週
							} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 3) {
								if (!this.checkWeekDayInMonth(cl, dto.getHuhEveryWeekFlg(), dto.getHuhFirstWeekFlg(),
			            				dto.getHuhSecondWeekFlg(),
			            				dto.getHuhThirdWeekFlg(),
			            				dto.getHuhFourthWeekFlg(),
			            				dto.getHuhFifthWeekFlg())) {

									List<HaUserHolidayTimeDto> haUserHolidayTimeendDayDtoList =
										this.holidayTimeDao.selectSpecificWeekByHuhUserIdHuhDay(companyCd, officeCd, this.staffId, GrDate.timestampToStr(dto.getHuhEndDay(), "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDay));
									if(haUserHolidayTimeendDayDtoList.size() != 0){
										for(HaUserHolidayTimeDto dto2 : haUserHolidayTimeendDayDtoList){
											this.holidayTimeDao.delete(dto2);
										}
									} else {
										this.holidayTimeDao.delete(dto);
									}
								} else {
									HaUserHolidayTimeDto[] dtos = holidayTimeDao.selectByWeekDay(companyCd, officeCd, this.staffId, this.huhWeekCd);
									for(HaUserHolidayTimeDto dtoDel : dtos){
										if (GrDate.timestampToStr(dtoDel.getHuhDay(), FORMAT_YYYYMMDD).equals(GrDate.timestampToStr(this.targetDay,  FORMAT_YYYYMMDD))) {
											targetDto=dtoDel;
											this.holidayTimeDao.delete(targetDto);
										}
									}
								}
							//対象日が月の第4週
							} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 4) {
								if (!this.checkWeekDayInMonth(cl, dto.getHuhEveryWeekFlg(), dto.getHuhFirstWeekFlg(),
			            				dto.getHuhSecondWeekFlg(),
			            				dto.getHuhThirdWeekFlg(),
			            				dto.getHuhFourthWeekFlg(),
			            				dto.getHuhFifthWeekFlg())) {

									List<HaUserHolidayTimeDto> haUserHolidayTimeendDayDtoList =
										this.holidayTimeDao.selectSpecificWeekByHuhUserIdHuhDay(companyCd, officeCd, this.staffId, GrDate.timestampToStr(dto.getHuhEndDay(), "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDay));
									if(haUserHolidayTimeendDayDtoList.size() != 0){
										for(HaUserHolidayTimeDto dto2 : haUserHolidayTimeendDayDtoList){
											this.holidayTimeDao.delete(dto2);
										}
									} else {
										this.holidayTimeDao.delete(dto);
									}
								} else {
									HaUserHolidayTimeDto[] dtos = holidayTimeDao.selectByWeekDay(companyCd, officeCd, this.staffId, this.huhWeekCd);
									for(HaUserHolidayTimeDto dtoDel : dtos){
										if (GrDate.timestampToStr(dtoDel.getHuhDay(), FORMAT_YYYYMMDD).equals(GrDate.timestampToStr(this.targetDay,  FORMAT_YYYYMMDD))) {
											targetDto=dtoDel;
											this.holidayTimeDao.delete(targetDto);
										}
									}
								}
							//対象日が月の第5週
							} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 5) {
								if (!this.checkWeekDayInMonth(cl, dto.getHuhEveryWeekFlg(), dto.getHuhFirstWeekFlg(),
			            				dto.getHuhSecondWeekFlg(),
			            				dto.getHuhThirdWeekFlg(),
			            				dto.getHuhFourthWeekFlg(),
			            				dto.getHuhFifthWeekFlg())){

									List<HaUserHolidayTimeDto> haUserHolidayTimeendDayDtoList =
										this.holidayTimeDao.selectSpecificWeekByHuhUserIdHuhDay(companyCd, officeCd, this.staffId, GrDate.timestampToStr(dto.getHuhEndDay(), "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDay));
									if(haUserHolidayTimeendDayDtoList.size() != 0){
										for(HaUserHolidayTimeDto dto2 : haUserHolidayTimeendDayDtoList){
											this.holidayTimeDao.delete(dto2);
										}
									} else {
										this.holidayTimeDao.delete(dto);
									}
								} else {
									HaUserHolidayTimeDto[] dtos = holidayTimeDao.selectByWeekDay(companyCd, officeCd, this.staffId, this.huhWeekCd);
									for(HaUserHolidayTimeDto dtoDel : dtos){
										if (GrDate.timestampToStr(dtoDel.getHuhDay(), FORMAT_YYYYMMDD).equals(GrDate.timestampToStr(this.targetDay,  FORMAT_YYYYMMDD))) {
											targetDto=dtoDel;
											this.holidayTimeDao.delete(targetDto);
										}
									}
								}
							} else {
								HaUserHolidayTimeDto[] dtos = holidayTimeDao.selectByWeekDay(companyCd, officeCd, this.staffId, this.huhWeekCd);
								for(HaUserHolidayTimeDto dtoDel : dtos){
									if (GrDate.timestampToStr(dtoDel.getHuhDay(), FORMAT_YYYYMMDD).equals(GrDate.timestampToStr(this.targetDay,  FORMAT_YYYYMMDD))) {
										targetDto=dtoDel;
										this.holidayTimeDao.delete(targetDto);
									}
								}
							}
						}
					//特定曜日以外
					} else {
						//シフトを取得
						HaUserHolidayTimeDto[] dtos = holidayTimeDao.selectByWeekDay(companyCd, officeCd, this.staffId, this.huhWeekCd);
						for(HaUserHolidayTimeDto dto : dtos){
							//選択日と登録済みシフトの日付を参照
							if (GrDate.timestampToStr(dto.getHuhDay(), FORMAT_YYYYMMDD).equals(GrDate.timestampToStr(this.targetDay,  FORMAT_YYYYMMDD))) {
								//一致した場合削除
								this.holidayTimeDao.delete(dto);
							}
						}
					}

					this.staffCellIndex++;

				} else {
					this.staffCellIndex++;
				}

			}
			this.shiftTableRowIndex++;
			this.staffCellIndex= 0;

		}

		this.shiftTableRowIndex = 0;
		this.staffCellIndex= 0;
		this.tokuteiAddFlg = false;
		this.holidayAddFlg = false;
		this.shiftPatternAddFlg = false;
		this.workDayAddFlg = false;
		this.deleteFlg = false;
		return Hmma09087Page.class;
	}

	/**
	 * シフトチェック(編集)
	 * @throws ParseException
	 */
	public Class<?> doCheckEdit() throws Exception {

		this.returnOK = false;
		this.tokuteiAddFlg = false;
		this.holidayAddFlg = false;
		this.shiftPatternAddFlg = false;
		this.workDayAddFlg = false;
		this.deleteFlg = false;

		List<HaUserHolidayTimeDto> rtnList = new ArrayList<HaUserHolidayTimeDto>();
		this.siftAddItems = rtnList;

		for(int iRow = this.shiftTableRowIndex ; iRow < this.shiftTableRowItems.size() ; iRow++){
			for(int i = this.staffCellIndex ; i < this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.size() ; i++){

				//未登録のシフト選択時はエラー
				if(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg1()) {
					throw new SRuntimeException("Eapp1961");

				//checkBoxFlg2,3,4は既にシフトが登録されている
				} else if(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg2() ||
						this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg3() ||
						this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg4()){

					this.staffId = this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).getStaffId();
					this.targetDay = GrDate.strToTimestamp(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).getDay(), FORMAT_YYYYMMDD);

					//登録シフト取得
					HaUserHolidayTimeDto rec = this.getHolidayEditDto();

					if(rec != null ){
						//休日・特定曜日は編集不可
						if(rec.isWeekDayFlg() || rec.isHoliDayFlg()){
							throw new SRuntimeException("Eapp1963");
						//遷移後に選択シフト詳細を表示するためセット
						} else if(this.siftAddItems.size() == 0){
							this.siftAddItems.add(rec);
						//複数選択することは不可
						} else {
							throw new SRuntimeException("Eapp1964");
						}
					}
				}
				this.staffCellIndex++;
			}
			this.shiftTableRowIndex++;
			this.staffCellIndex= 0;
		}

		this.staffCellIndex= 0;
		this.shiftTableRowIndex=0;

//		// 休日追加編集へ
//		if(this.siftAddItems.get(siftAddIndex).isHoliDayFlg()) {
//			targetColIdx = String.valueOf(this.staffCellIndex);
//			this.staffCellIndex = 0;
//			this.shiftTableRowIndex = 0;
//			this.sPatternAddItems = null;
//			return Hmma090B10Page.class;
		// シフトパターン追加編集へ
		if(this.siftAddItems.get(siftAddIndex).getShiftPatternNm() != null) {
			this.sPatternAddItems = this.siftAddItems;
			return Hmma090B0Page.class;
		// 日付指定編集へ
		} else if(this.siftAddItems.get(siftAddIndex).isWorkDayFlg()){
			this.sPatternAddItems = this.siftAddItems;
			return Hmma090B11Page.class;
		} else {
			return null;
		}
	}

	private String lpad2(int value) {
		String ret = String.valueOf(value);
		while (ret.length() < 2) {
			ret = "0" + ret;
		}
		return ret;
	}

	private String getHourString(Timestamp ts) {
		if (ts == null) {
			return "00";
		}
		return lpad2(GrDate.cnvTimestamp2Calendar(ts).get(Calendar.HOUR_OF_DAY));
	}

	private String getMinuteString(Timestamp ts) {
		if (ts == null) {
			return "00";
		}
		return lpad2(GrDate.cnvTimestamp2Calendar(ts).get(Calendar.MINUTE));
	}

//	/**
//	 * 未設定セルのonClickにclickHolidayCell追加
//	 * @author kakuta
//	 *
//	 * @return
//	 */
//	public String getNonDataOnClick() { //ダイアログ利用しなくなったため
//
//		return "clickNonDataCell(" + (this.shiftTableRowIndex + 1) + ", this.cellIndex, this.childNodes ," +  isHaUserAttendanceFlg + ")";
//	}
//
//	/**
//	 * 未設定セルのonClickにclickHolidayCell追加
//	 * @author a.satou
//	 *
//	 * @return
//	 */
//	public String getcheckLinkOnclick() {
//
//		return "linkSubmit('includeChildBody:hmma09086Form:shiftTableRowItems:" + this.shiftTableRowIndex + ":daySetItems:" + this.daySetIndex + ":staffCellItems:" + this.staffCellIndex + ":doCheck');";
//	}
//
//	/**
//	 * 休日設定セルのonClickにclickHolidayCell追加
//	 * @author kakuta
//	 *
//	 * @return
//	 */
//	public String getHolidayOnClick() {
//		return "clickHolidayCell(" + (this.shiftTableRowIndex + 1) + ", this.cellIndex, this.childNodes )";
//	}

//	/**
//	 * 出退勤設定セルのonClickにclickHolidayCell追加 //ダイアログ利用しなくなったため
//	 * @author kakuta
//	 *
//	 * @return
//	 */
//	public String getWorkOnClick() {
//		return "clickWorkCell(" + (this.shiftTableRowIndex + 1) + ", this.cellIndex, this.childNodes)";
//	}
//
//	/**
//	 * 未設定セルのonClickにclickHolidayCell追加
//	 * @author a.satou
//	 *
//	 * @return
//	 */
//	public String getcheckLinkEditOnclick() {
//
//		return "linkSubmit('includeChildBody:hmma09086Form:shiftTableRowItems:" + this.shiftTableRowIndex + ":daySetItems:" + this.daySetIndex + ":staffCellItems:" + this.staffCellIndex + ":doCheckEdit');";
//	}

	/**
	 * 勤怠管理が登録されているか判断する
	 * @return
	 */
	public boolean isHaUserAttendanceEnable()
	{
		return this.hmmaCommonLogic.isOwn(this.getHansokuUserDto().getCompanyCd() , HmConst.SERVICE_CAT_CD_HA_USER_ATTENDANCE_CNT);
	}

	/**
	 * 出退勤設定セルにstyle追加
	 * @author ube
	 *
	 * @return
	 */
	public String getWorkStyle() {
		String color = "font:12px;height: 100%;background: #a6cffb; padding:10px;";

		if( null != this.backgroundColorCd ){
			color = "font:12px;height: 100%;background: ";
			color += this.backgroundColorCd;
			color += ";";
		}
		if( null != this.colorCd ) {
			color += "color: ";
			color += this.colorCd;
			color += ";";
		}

		return color;
	}

	/**
	 * 出退勤設定セルにonmouseover追加
	 * @return
	 */
	public String getWorkOnmouseover() {
		StringBuffer script = new StringBuffer();
		script.append("this.style.backgroundColor='");
		script.append(this.hoverColorCd);
		script.append("'");
		return script.toString();
	}

	/**
	 * 出退勤設定セルにonmouseout追加
	 * @author ube
	 *
	 * @return
	 */
	public String getWorkOnmouseout() {
		StringBuffer script = new StringBuffer();
		script.append("this.style.backgroundColor='");
		script.append(this.backgroundColorCd);
		script.append("'");
		return script.toString();
	}

	/**
	 * 過去営業日セルにstyle追加
	 * @author ube
	 *
	 * @return
	 */
	public String getPastWorkStyle() {
		String color = "font:12px;background: #a6cffb;";

		if( null != this.backgroundColorCd ){
			color = "font:12px;background: ";
			color += this.backgroundColorCd;
			color += ";";
		}
		if( null != this.colorCd ) {
			color += "color: ";
			color += this.colorCd;
			color += ";";
		}

		return color;
	}

	/**
	 * 表の高さ
	 * @return
	 */
	public String getreserveContainerStyle(){
		//表上部の時刻とスクロールバー
		Integer height = TIME_LINE_HEIGHT;
		return "height:" + height.toString() + "px;";
	}

	/**
	 * スクロール部分の横幅
	 * @return
	 */
	public String getSHIFTStyle(){
		Integer width = this.shiftTableRowItems.size() * TIME_LINE_WIDTH + 1;
		Integer left = 0;
		return "width:" + width + "px;left:" + left + "px;";
	}

	/**
	 * スクロール部分の横幅
	 * @return
	 */
	public String gettimeBarModStyle(){
		Integer width = this.shiftTableRowItems.size() * TIME_LINE_WIDTH + 1;
		Integer left = 0;
		return "width:" + width + "px;left:" + left + "px;";
	}

//	/**
//	 * 過去営業日セルにonmouseover追加
//	 * @return
//	 */
//	public String getPastWorkOnmouseover() {
//		StringBuffer script = new StringBuffer();
//		script.append("this.style.backgroundColor='");
//		script.append(this.hoverColorCd);
//		script.append("'");
//		return script.toString();
//	}
//
//	/**
//	 * 過去営業日セルにonmouseout追加
//	 * @return
//	 */
//	public String getPastWorkOnmouseout() {
//		StringBuffer script = new StringBuffer();
//		script.append("this.style.backgroundColor='");
//		script.append(this.backgroundColorCd);
//		script.append("'");
//		return script.toString();
//	}

	/**
	 * PDF印刷
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doPdfPrint() throws Exception {

		this.pdfPrintFlg = false;

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SHIFT_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		//pdfデータ生成
		this.hmma09087Logic.createPdf( this.year + "年" + this.month + "月 " + this.ofName + " スタッフシフト表" ,
					this.tmpFolder,
					this.ofName,
					this.companyCd,
					this.year,
					this.month,
					this.dayColCount,
					GrDate.dateToStr( this.systemNowDate, "yyyy/MM/dd"),
					this.shiftTableRowItems,
					this.officeCd);

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/**
	 * 追加するために登録レコードを取得しItemsにセットしていく
	 * @return 店員休日時間登録用のDTO
	 * @throws ParseException
	 */
	private HaUserHolidayTimeDto getAddDayDto() throws ParseException {

		HaUserHolidayTimeDto rtn = new HaUserHolidayTimeDto();
		rtn.setCompanyCd(this.companyCd);
		rtn.setHuhOfficeCd(this.officeCd);
		rtn.setHuhUserId(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).getStaffId());
		rtn.setHuhHolidayFlg(true);
		rtn.setHuhDayWeekFlg(true);
		rtn.setHuhDay(this.getStringToDay(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).getTargetDay()));
		rtn.setHuhEveryWeekFlg(false);
		rtn.setHuhFirstWeekFlg(false);
		rtn.setHuhSecondWeekFlg(false);
		rtn.setHuhThirdWeekFlg(false);
		rtn.setHuhFourthWeekFlg(false);
		rtn.setHuhFifthWeekFlg(false);
		rtn.setHuhWeekCd("0");
		rtn.setHuhWorkStartTime(null);
		rtn.setHuhWorkEndTime(null);
		rtn.setHuhReservationImpossibleFirstFlg(false);
		rtn.setHuhReservationImpossibleFirstStartTime(null);
		rtn.setHuhReservationImpossibleFirstEndTime(null);
		rtn.setHuhReservationImpossibleSecondFlg(false);
		rtn.setHuhReservationImpossibleSecondStartTime(null);
		rtn.setHuhReservationImpossibleSecondEndTime(null);
		rtn.setRegUser(this.getHansokuUserDto().getHaUserId());
		rtn.setRegDate(new Timestamp(System.currentTimeMillis()));
		rtn.setUpdUser(this.getHansokuUserDto().getHaUserId());
		rtn.setUpdDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKeyDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKbn("0");
		rtn.setStaffId(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).getStaffId());
		rtn.setStaffName(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).getStaffName());
		rtn.setStaffNameFurigana(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).getStaffNameFurigana());
		return rtn;
	}

	/**
	 * 編集用の登録レコードを取得する
	 * @return 店員休日時間登録用のDTO
	 * @throws ParseException
	 */
	private HaUserHolidayTimeDto getHolidayEditDto() throws ParseException {

		Calendar cl = Calendar.getInstance();

		HaUserHolidayTimeDto rtn = new HaUserHolidayTimeDto();
		StaffCellDto staffCellDto =
				this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex);

		rtn.setCompanyCd(this.companyCd);
		rtn.setHuhOfficeCd(this.officeCd);
		rtn.setHuhUserId(staffCellDto.getStaffId());
		rtn.setHuhDay(this.getStringToDay(staffCellDto.getTargetDay()));

		HaUserHolidayTimeDto[] dtos = holidayTimeDao.selectByUserIdAndDate(companyCd, officeCd, staffCellDto.getStaffId(),
				GrDate.strToTimestamp(staffCellDto.getDay(), FORMAT_YYYYMMDD));
		for(HaUserHolidayTimeDto dto : dtos){
			if (GrDate.timestampToStr(dto.getHuhDay(), FORMAT_YYYYMMDD).equals(GrDate.timestampToStr(rtn.getHuhDay(),  FORMAT_YYYYMMDD))) {
				if(dto.getShiftPatternCd() != null){
					rtn.setShiftPattern(Integer.toString(dto.getShiftPatternCd()));
					rtn.setShiftPatternCd(dto.getShiftPatternCd());
					rtn.setHuhHolidayFlg(dto.getHuhHolidayFlg());
					rtn.setHuhDayWeekFlg(dto.getHuhDayWeekFlg());
					rtn.setHuhEveryWeekFlg(dto.getHuhEveryWeekFlg());
					rtn.setHuhFirstWeekFlg(dto.getHuhFirstWeekFlg());
					rtn.setHuhSecondWeekFlg(dto.getHuhSecondWeekFlg());
					rtn.setHuhThirdWeekFlg(dto.getHuhThirdWeekFlg());
					rtn.setHuhFourthWeekFlg(dto.getHuhFourthWeekFlg());
					rtn.setHuhFifthWeekFlg(dto.getHuhFifthWeekFlg());
					rtn.setHoliDayFlg(dto.isHoliDayFlg());
					rtn.setWeekDayFlg(dto.isWeekDayFlg());
					rtn.setWorkDayFlg(dto.isWorkDayFlg());
					rtn.setHuhWeekCd(dto.getHuhWeekCd());
				} else {
					rtn.setHuhHolidayFlg(dto.getHuhHolidayFlg());
					rtn.setHuhDayWeekFlg(dto.getHuhDayWeekFlg());
					rtn.setHuhEveryWeekFlg(dto.getHuhEveryWeekFlg());
					rtn.setHuhFirstWeekFlg(dto.getHuhFirstWeekFlg());
					rtn.setHuhSecondWeekFlg(dto.getHuhSecondWeekFlg());
					rtn.setHuhThirdWeekFlg(dto.getHuhThirdWeekFlg());
					rtn.setHuhFourthWeekFlg(dto.getHuhFourthWeekFlg());
					rtn.setHuhFifthWeekFlg(dto.getHuhFifthWeekFlg());
					rtn.setHoliDayFlg(dto.isHoliDayFlg());
					rtn.setWeekDayFlg(dto.isWeekDayFlg());
					rtn.setWorkDayFlg(dto.isWorkDayFlg());
					rtn.setHuhWeekCd(dto.getHuhWeekCd());
				}
			}
		}

		if(rtn.getHuhEveryWeekFlg() == null) {
			//特定曜日を取得
			List<HaUserHolidayTimeDto> haUserHolidayTimeDtoList =
				this.holidayTimeDao.selectSpecificWeekByHuhUserIdHuhDay(companyCd, officeCd, this.staffId,
						GrDate.timestampToStr(targetDay, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetDay));

			for(HaUserHolidayTimeDto tocDay : haUserHolidayTimeDtoList){

				if(haUserHolidayTimeDtoList.size() >= 1 ){
					//対象日セット
					cl.setTimeInMillis(targetDay.getTime());

					//対象日が月の第1週
					if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 1) {
						//登録レコードの月の週を確認し、一致すればfalseが返ってくる
						if (!this.checkWeekDayInMonth(cl, tocDay.getHuhEveryWeekFlg(), tocDay.getHuhFirstWeekFlg(),
								tocDay.getHuhSecondWeekFlg(),
								tocDay.getHuhThirdWeekFlg(),
								tocDay.getHuhFourthWeekFlg(),
								tocDay.getHuhFifthWeekFlg())){

							rtn.setHuhHolidayFlg(tocDay.getHuhHolidayFlg());
							rtn.setHuhDayWeekFlg(tocDay.getHuhDayWeekFlg());
							rtn.setHuhEveryWeekFlg(tocDay.getHuhEveryWeekFlg());
							rtn.setHuhFirstWeekFlg(tocDay.getHuhFirstWeekFlg());
							rtn.setHuhSecondWeekFlg(tocDay.getHuhSecondWeekFlg());
							rtn.setHuhThirdWeekFlg(tocDay.getHuhThirdWeekFlg());
							rtn.setHuhFourthWeekFlg(tocDay.getHuhFourthWeekFlg());
							rtn.setHuhFifthWeekFlg(tocDay.getHuhFifthWeekFlg());
							rtn.setHoliDayFlg(tocDay.isHoliDayFlg());
							rtn.setWeekDayFlg(tocDay.isWeekDayFlg());
							rtn.setWorkDayFlg(tocDay.isWorkDayFlg());
							rtn.setHuhWeekCd(tocDay.getHuhWeekCd());
						}
					//対象日が月の第2週
					} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 2) {
						if (!this.checkWeekDayInMonth(cl, tocDay.getHuhEveryWeekFlg(), tocDay.getHuhFirstWeekFlg(),
								tocDay.getHuhSecondWeekFlg(),
								tocDay.getHuhThirdWeekFlg(),
								tocDay.getHuhFourthWeekFlg(),
								tocDay.getHuhFifthWeekFlg())) {

							rtn.setHuhHolidayFlg(tocDay.getHuhHolidayFlg());
							rtn.setHuhDayWeekFlg(tocDay.getHuhDayWeekFlg());
							rtn.setHuhEveryWeekFlg(tocDay.getHuhEveryWeekFlg());
							rtn.setHuhFirstWeekFlg(tocDay.getHuhFirstWeekFlg());
							rtn.setHuhSecondWeekFlg(tocDay.getHuhSecondWeekFlg());
							rtn.setHuhThirdWeekFlg(tocDay.getHuhThirdWeekFlg());
							rtn.setHuhFourthWeekFlg(tocDay.getHuhFourthWeekFlg());
							rtn.setHuhFifthWeekFlg(tocDay.getHuhFifthWeekFlg());
							rtn.setHoliDayFlg(tocDay.isHoliDayFlg());
							rtn.setWeekDayFlg(tocDay.isWeekDayFlg());
							rtn.setWorkDayFlg(tocDay.isWorkDayFlg());
							rtn.setHuhWeekCd(tocDay.getHuhWeekCd());
						}
					//対象日が月の第3週
					} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 3) {
						if (!this.checkWeekDayInMonth(cl, tocDay.getHuhEveryWeekFlg(), tocDay.getHuhFirstWeekFlg(),
								tocDay.getHuhSecondWeekFlg(),
								tocDay.getHuhThirdWeekFlg(),
								tocDay.getHuhFourthWeekFlg(),
								tocDay.getHuhFifthWeekFlg())) {

							rtn.setHuhHolidayFlg(tocDay.getHuhHolidayFlg());
							rtn.setHuhDayWeekFlg(tocDay.getHuhDayWeekFlg());
							rtn.setHuhEveryWeekFlg(tocDay.getHuhEveryWeekFlg());
							rtn.setHuhFirstWeekFlg(tocDay.getHuhFirstWeekFlg());
							rtn.setHuhSecondWeekFlg(tocDay.getHuhSecondWeekFlg());
							rtn.setHuhThirdWeekFlg(tocDay.getHuhThirdWeekFlg());
							rtn.setHuhFourthWeekFlg(tocDay.getHuhFourthWeekFlg());
							rtn.setHuhFifthWeekFlg(tocDay.getHuhFifthWeekFlg());
							rtn.setHoliDayFlg(tocDay.isHoliDayFlg());
							rtn.setWeekDayFlg(tocDay.isWeekDayFlg());
							rtn.setWorkDayFlg(tocDay.isWorkDayFlg());
							rtn.setHuhWeekCd(tocDay.getHuhWeekCd());
						}
					//対象日が月の第4週
					} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 4) {
						if (!this.checkWeekDayInMonth(cl, tocDay.getHuhEveryWeekFlg(), tocDay.getHuhFirstWeekFlg(),
								tocDay.getHuhSecondWeekFlg(),
								tocDay.getHuhThirdWeekFlg(),
								tocDay.getHuhFourthWeekFlg(),
								tocDay.getHuhFifthWeekFlg())) {

							rtn.setHuhHolidayFlg(tocDay.getHuhHolidayFlg());
							rtn.setHuhDayWeekFlg(tocDay.getHuhDayWeekFlg());
							rtn.setHuhEveryWeekFlg(tocDay.getHuhEveryWeekFlg());
							rtn.setHuhFirstWeekFlg(tocDay.getHuhFirstWeekFlg());
							rtn.setHuhSecondWeekFlg(tocDay.getHuhSecondWeekFlg());
							rtn.setHuhThirdWeekFlg(tocDay.getHuhThirdWeekFlg());
							rtn.setHuhFourthWeekFlg(tocDay.getHuhFourthWeekFlg());
							rtn.setHuhFifthWeekFlg(tocDay.getHuhFifthWeekFlg());
							rtn.setHoliDayFlg(tocDay.isHoliDayFlg());
							rtn.setWeekDayFlg(tocDay.isWeekDayFlg());
							rtn.setWorkDayFlg(tocDay.isWorkDayFlg());
							rtn.setHuhWeekCd(tocDay.getHuhWeekCd());

						}
					//対象日が月の第5週
					} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 5) {
						if (!this.checkWeekDayInMonth(cl, tocDay.getHuhEveryWeekFlg(), tocDay.getHuhFirstWeekFlg(),
								tocDay.getHuhSecondWeekFlg(),
								tocDay.getHuhThirdWeekFlg(),
								tocDay.getHuhFourthWeekFlg(),
								tocDay.getHuhFifthWeekFlg())) {

							rtn.setHuhHolidayFlg(tocDay.getHuhHolidayFlg());
							rtn.setHuhDayWeekFlg(tocDay.getHuhDayWeekFlg());
							rtn.setHuhEveryWeekFlg(tocDay.getHuhEveryWeekFlg());
							rtn.setHuhFirstWeekFlg(tocDay.getHuhFirstWeekFlg());
							rtn.setHuhSecondWeekFlg(tocDay.getHuhSecondWeekFlg());
							rtn.setHuhThirdWeekFlg(tocDay.getHuhThirdWeekFlg());
							rtn.setHuhFourthWeekFlg(tocDay.getHuhFourthWeekFlg());
							rtn.setHuhFifthWeekFlg(tocDay.getHuhFifthWeekFlg());
							rtn.setHoliDayFlg(tocDay.isHoliDayFlg());
							rtn.setWeekDayFlg(tocDay.isWeekDayFlg());
							rtn.setWorkDayFlg(tocDay.isWorkDayFlg());
							rtn.setHuhWeekCd(tocDay.getHuhWeekCd());
						}
					}
				}
			}
		}

		rtn.setShiftPatternNm(staffCellDto.getShiftPatternNm());

		rtn.setHolidayEnable(staffCellDto.isHolidayEnable());
		rtn.setHuhWorkStartTime(GrDate.strToTimestamp(staffCellDto.getWorkStartTime1(), TIME_FORMAT));
		rtn.setHuhWorkEndTime(GrDate.strToTimestamp(staffCellDto.getWorkEndTime1(), TIME_FORMAT));

		rtn.setWork_start_time_hour(getHourString(rtn.getHuhWorkStartTime()));
		rtn.setWork_start_time_minute(getMinuteString(rtn.getHuhWorkStartTime()));
		rtn.setWork_end_time_hour(getHourString(rtn.getHuhWorkEndTime()));
		rtn.setWork_end_time_minute(getMinuteString(rtn.getHuhWorkStartTime()));

		if(staffCellDto.getReserveImpossibleStartTime11() != null) {

			rtn.setHuhReservationImpossibleFirstFlg(true);
			rtn.setHuhReservationImpossibleFirstStartTime(GrDate.strToTimestamp(staffCellDto.getReserveImpossibleStartTime11(), TIME_FORMAT));
			rtn.setHuhReservationImpossibleFirstEndTime(GrDate.strToTimestamp(staffCellDto.getReserveImpossibleEndTime11(), TIME_FORMAT));

			rtn.setImpossible_first_start_time_hour(getHourString(rtn.getHuhReservationImpossibleFirstStartTime()));
			rtn.setImpossible_first_start_time_minute(getMinuteString(rtn.getHuhReservationImpossibleFirstStartTime()));
			rtn.setImpossible_first_end_time_hour(getHourString(rtn.getHuhReservationImpossibleFirstEndTime()));
			rtn.setImpossible_first_end_time_minute(getMinuteString(rtn.getHuhReservationImpossibleFirstEndTime()));

		} else if(staffCellDto.getReserveImpossibleStartTime21() != null) {

			rtn.setHuhReservationImpossibleFirstFlg(true);
			rtn.setHuhReservationImpossibleFirstStartTime(GrDate.strToTimestamp(staffCellDto.getReserveImpossibleStartTime21(), TIME_FORMAT));
			rtn.setHuhReservationImpossibleFirstEndTime(GrDate.strToTimestamp(staffCellDto.getReserveImpossibleEndTime21(), TIME_FORMAT));

			rtn.setImpossible_first_start_time_hour(getHourString(rtn.getHuhReservationImpossibleFirstStartTime()));
			rtn.setImpossible_first_start_time_minute(getMinuteString(rtn.getHuhReservationImpossibleFirstStartTime()));
			rtn.setImpossible_first_end_time_hour(getHourString(rtn.getHuhReservationImpossibleFirstEndTime()));
			rtn.setImpossible_first_end_time_minute(getMinuteString(rtn.getHuhReservationImpossibleFirstEndTime()));

		} else {

			rtn.setHuhReservationImpossibleFirstFlg(false);
			rtn.setHuhReservationImpossibleFirstStartTime(null);
			rtn.setHuhReservationImpossibleFirstEndTime(null);

			rtn.setImpossible_first_start_time_hour(null);
			rtn.setImpossible_first_start_time_minute(null);
			rtn.setImpossible_first_end_time_hour(null);
			rtn.setImpossible_first_end_time_minute(null);
		}

		if(staffCellDto.getReserveImpossibleStartTime12() != null ){

			rtn.setHuhReservationImpossibleSecondFlg(true);
			rtn.setHuhReservationImpossibleSecondStartTime(GrDate.strToTimestamp(staffCellDto.getReserveImpossibleStartTime12(), TIME_FORMAT));
			rtn.setHuhReservationImpossibleSecondEndTime(GrDate.strToTimestamp(staffCellDto.getReserveImpossibleEndTime12(), TIME_FORMAT));

			rtn.setImpossible_second_start_time_hour(getHourString(rtn.getHuhReservationImpossibleSecondStartTime()));
			rtn.setImpossible_second_start_time_minute(getMinuteString(rtn.getHuhReservationImpossibleSecondStartTime()));
			rtn.setImpossible_second_end_time_hour(getHourString(rtn.getHuhReservationImpossibleSecondEndTime()));
			rtn.setImpossible_second_end_time_minute(getMinuteString(rtn.getHuhReservationImpossibleSecondEndTime()));

		} else if(staffCellDto.getReserveImpossibleStartTime22() != null ){

			rtn.setHuhReservationImpossibleSecondFlg(true);
			rtn.setHuhReservationImpossibleSecondStartTime(GrDate.strToTimestamp(staffCellDto.getReserveImpossibleStartTime22(), TIME_FORMAT));
			rtn.setHuhReservationImpossibleSecondEndTime(GrDate.strToTimestamp(staffCellDto.getReserveImpossibleEndTime22(), TIME_FORMAT));

			rtn.setImpossible_second_start_time_hour(getHourString(rtn.getHuhReservationImpossibleSecondStartTime()));
			rtn.setImpossible_second_start_time_minute(getMinuteString(rtn.getHuhReservationImpossibleSecondStartTime()));
			rtn.setImpossible_second_end_time_hour(getHourString(rtn.getHuhReservationImpossibleSecondEndTime()));
			rtn.setImpossible_second_end_time_minute(getMinuteString(rtn.getHuhReservationImpossibleSecondEndTime()));

		} else {

			rtn.setHuhReservationImpossibleSecondFlg(false);
			rtn.setHuhReservationImpossibleSecondStartTime(null);
			rtn.setHuhReservationImpossibleSecondEndTime(null);

			rtn.setImpossible_second_start_time_hour(null);
			rtn.setImpossible_second_start_time_minute(null);
			rtn.setImpossible_second_end_time_hour(null);
			rtn.setImpossible_second_end_time_minute(null);
		}

		//休憩時間
		if(staffCellDto.getRestStartTime() != null ){

			rtn.setHuhRestStartTime(GrDate.strToTimestamp(staffCellDto.getRestStartTime(), TIME_FORMAT));
			rtn.setHuhRestEndTime(GrDate.strToTimestamp(staffCellDto.getRestEndTime(), TIME_FORMAT));

			rtn.setRest_start_time_hour(getHourString(rtn.getHuhRestStartTime()));
			rtn.setRest_start_time_minute(getMinuteString(rtn.getHuhRestStartTime()));
			rtn.setRest_end_time_hour(getHourString(rtn.getHuhRestEndTime()));
			rtn.setRest_end_time_minute(getMinuteString(rtn.getHuhRestEndTime()));

		} else {

			rtn.setHuhRestStartTime(null);
			rtn.setHuhRestEndTime(null);

			rtn.setRest_start_time_hour(null);
			rtn.setRest_start_time_minute(null);
			rtn.setRest_end_time_hour(null);
			rtn.setRest_end_time_minute(null);
		}

		if(staffCellDto.getRestStartTime2() != null ){

			rtn.setHuhRestStartTime2(GrDate.strToTimestamp(staffCellDto.getRestStartTime2(), TIME_FORMAT));
			rtn.setHuhRestEndTime2(GrDate.strToTimestamp(staffCellDto.getRestEndTime2(), TIME_FORMAT));

		} else {

			rtn.setHuhRestStartTime2(null);
			rtn.setHuhRestEndTime2(null);

		}

		if(staffCellDto.getRestStartTime3() != null ){

			rtn.setHuhRestStartTime3(GrDate.strToTimestamp(staffCellDto.getRestStartTime3(), TIME_FORMAT));
			rtn.setHuhRestEndTime3(GrDate.strToTimestamp(staffCellDto.getRestEndTime3(), TIME_FORMAT));

		} else {

			rtn.setHuhRestStartTime3(null);
			rtn.setHuhRestEndTime3(null);

		}

		//折衝・その他
		if(staffCellDto.getOtherStartTime() != null ){

			rtn.setHuhOtherStartTime(GrDate.strToTimestamp(staffCellDto.getOtherStartTime(), TIME_FORMAT));
			rtn.setHuhOtherEndTime(GrDate.strToTimestamp(staffCellDto.getOtherEndTime(), TIME_FORMAT));

			rtn.setOther_start_time_hour(getHourString(rtn.getHuhOtherStartTime()));
			rtn.setOther_start_time_minute(getMinuteString(rtn.getHuhOtherStartTime()));
			rtn.setOther_end_time_hour(getHourString(rtn.getHuhOtherEndTime()));
			rtn.setOther_end_time_minute(getMinuteString(rtn.getHuhOtherEndTime()));

		} else {

			rtn.setHuhOtherStartTime(null);
			rtn.setHuhOtherEndTime(null);

			rtn.setOther_start_time_hour(null);
			rtn.setOther_start_time_minute(null);
			rtn.setOther_end_time_hour(null);
			rtn.setOther_end_time_minute(null);
		}

		rtn.setRegUser(this.getHansokuUserDto().getHaUserId());
		rtn.setRegDate(new Timestamp(System.currentTimeMillis()));
		rtn.setUpdUser(this.getHansokuUserDto().getHaUserId());
		rtn.setUpdDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKeyDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKbn("0");
		rtn.setStaffId(staffCellDto.getStaffId());
		rtn.setStaffName(staffCellDto.getStaffName());

		return rtn;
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
	 * 文字列から日付のTimestampへ変換
	 * @param day 日付文字列（yyyy/MM/dd)
	 * @return Timestamp
	 * @throws ParseException
	 */
	private Timestamp getStringToDay(String day) throws ParseException {
		return GrDate.strToTimestamp(day, HmConst.FORMAT_YYYYMMDD);
	}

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

	/**
 	 * 月内の曜日チェックを行う
	 * @param cl 対象日
	 * @return true:OK,false:NG
	 */
	private boolean checkWeekDayInMonth(Calendar cl,
			boolean maisyu, boolean dai1, boolean dai2, boolean dai3, boolean dai4, boolean dai5) {
		if (maisyu) {
			// 毎週
			return false;
		} else {
			if (dai1) {
				// 第1曜日
				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 1) {
					return false;
				}
			}
			if (dai2) {
				// 第2曜日
				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 2) {
					return false;
				}
			}
			if (dai3) {
				// 第3曜日
				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 3) {
					return false;
				}
			}
			if (dai4) {
				// 第4曜日
				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 4) {
					return false;
				}
			}
			if (dai5) {
				// 第5曜日
				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 5) {
					return false;
				}
			}
		}
		return true;
	}

	/**
	 *  クリアボタンアクション
	 */
	public Class doClear() {

		//登録が完了するためItemsを初期化
		this.siftAddItems = null;

		this.overwriteCheckFlg = false;
		this.holidayAddFlg = false;
		this.shiftPatternAddFlg = false;
		this.workDayAddFlg = false;
		this.tokuteiAddFlg = false;
		this.deleteFlg = false;

		//チェックフラグをfalseに戻す
		this.checkBoxFlg1 = false;
		this.checkBoxFlg2 = false;
		this.checkBoxFlg3 = false;
		this.checkBoxFlg4 = false;

		return null;
	}

	/**
	 * シフトパターン登録をしているか
	 * @return
	 */
	public boolean isShiftPatternChecked() {

		if(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).getShiftPatternNm() != null){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 特定曜日追加をしているか
	 * @return
	 */
	public boolean isWeekChecked() {

		if(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).isWeekDayFlg()){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 日付指定追加をしているか
	 * @return
	 */
	public boolean isWorkChecked() {

		if(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).isWorkDayFlg()){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Itemsのクリアボタンのonclickイベント
	 * @return
	 */
	public String getclearLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma09086Form:siftAddItems:" + this.siftAddIndex + ":doClear');";
	}

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * @return
	 */
	public String getdeleteLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma09086Form:shiftTableRowItems:" + this.shiftTableRowIndex + ":daySetItems " + this.daySetIndex + ":staffCellItem " + this.staffCellIndex + ":doDelete);";
	}

	/**
	 * シフトパターンリストの取得
	 */
	public List<ShiftPatternDto> getShiftPatternItems(int companyCd) {

		return shiftPatternDao.selectByCompanyCd(this.companyCd);
	}

	/**
	 * 担当者表示順指定画面遷移
	 * @return
	 */
	public Class<?> doHmma09083() {

		if (this.shiftTableRowItems != null) {
			this.shiftTableRowItems.clear();
			this.shiftTableRowItems = null;
		}

		this.scrollTopVal = null;
		this.scrollLeftVal = null;
		this.scrollDay = null;
		this.year = null;
		this.month = null;;

		return Hmma09083Page.class;
	}
}