/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HaUserHolidayTimeDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HolidayDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * マスタメンテ - スタッフ休日設定画面
 *
 * @author t.yasojima
 *
 */
public class Hmma09086Page extends Hmma090Page {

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
	 * 月ラベル
	 */
	private static final String TUKI_LABEL= "月";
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
	public transient Hmma09086Logic hmma09086Logic;

	/**
	 * 店舗一覧のIndex
	 */
	@PageScope
	public int officeIndex;

	/**
	 * 店舗一覧
	 */
	@PageScope
	public List<OfficeDto> officeItems;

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
	public String targetDay;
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
	public HaUserHolidayTimeDto[] userHolidayDtoRecs;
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

		return null;
	}

	/**
	 * 描画前
	 * @return Class
	 */
	public Class<?> prerender() {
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

			// 画面描画
			this.rendering(year, month, date, last);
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


		// シフト表の月名（当月）
		this.headMonthName =String.valueOf(month) + TUKI_LABEL;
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
							staffInfoList.get(i).getHaUserName());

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
		return hmma09086Logic.selectStaffNames(this.hansokuUserDto.getCompanyCd(), officeCd);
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
		return Hmma09086Page.class;
	}

	/**
	 * シフトパターンメンテ画面遷移
	 * @return
	 */
	public Class<?> doHmma090B4() {

		return Hmma090B4Page.class;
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
        int date = 1;
        calendar.set(year, month-1, date);
        int last = calendar.getActualMaximum(Calendar.DATE);

		// 画面描画
        this.rendering(year, month, date, last);

		return Hmma09086Page.class;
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
	 * @return 担当者セルデータ
	 */
	private StaffCellDto getStaffCell(Date day, int year, int month, int weekCd, List<HolidayDto> teikyuTenkyubiList, String staffId, String staffName) {

		StaffCellDto cell = new StaffCellDto();
		cell.day = GrDate.dateToStr(day, FORMAT_YYYYMMDD);
		cell.staffId = staffId;
		cell.staffName = staffName;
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
		cell.otherEnable = false;

		// 過去日判定
		boolean isKakobi = GrDate.dateToStr(day, FORMAT_YYYYMMDD).compareTo(GrDate.dateToStr(systemNowDate, FORMAT_YYYYMMDD)) < 0;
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
		userHolidayDtoRecs = this.holidayTimeDao.selectByUserId(cell.CompanyCd, cell.officeCd, cell.staffId);
		for (int i = 0; i < userHolidayDtoRecs.length; i++) {
				HaUserHolidayTimeDto rec = userHolidayDtoRecs[i];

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
							setStaffCellDtoOfAttendanceData(rec, cell , isKakobi );

							//背景色
							cell.backgroundColorCd = rec.getBackgroundColorCd();

							//文字色
							cell.colorCd = rec.getColorCd();

							//hover色
							cell.hoverColorCd = rec.getHoverColorCd();

							//シフトパターン名
							cell.shiftPatternNm = rec.getShiftPatternNm();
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
							} else {
								if (rec.getHuhFirstWeekFlg()) {
									// 第1フラグ
									if (strDay.equals(this.getWeekInMonth(year, month, 1, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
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
									}
								}
								// 第2フラグ
								if (rec.getHuhSecondWeekFlg()) {
									if (strDay.equals(this.getWeekInMonth(year, month, 2, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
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
									}
								}
								// 第3フラグ
								if (rec.getHuhThirdWeekFlg()) {
									if (strDay.equals(this.getWeekInMonth(year, month, 3, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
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
									}
								}
								// 第4フラグ
								if (rec.getHuhFourthWeekFlg()) {
									if (strDay.equals(this.getWeekInMonth(year, month, 4, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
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
									}
								}
								// 第5フラグ
								if (rec.getHuhFifthWeekFlg()) {
									if (strDay.equals(this.getWeekInMonth(year, month, 5, weekCd))
											&& strDay.compareTo(strHuhDay) >= 0) {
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
									}
								}
							}
							if(rec.getHuhRestStartTime() != null){
								setStaffCellDtoOfAttendanceData(rec, cell , isKakobi );
							}
							//背景色
							cell.backgroundColorCd = rec.getBackgroundColorCd();

							//文字色
							cell.colorCd = rec.getColorCd();

							//hover色
							cell.hoverColorCd = rec.getHoverColorCd();

							//シフトパターン名
							cell.shiftPatternNm = rec.getShiftPatternNm();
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
		return hmma09086Logic.selectHolidayList(companyCd, officeCd);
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
	 * 未設定セルのonClickにclickHolidayCell追加
	 * @author kakuta
	 *
	 * @return
	 */
	public String getNonDataOnClick() {

		return "clickNonDataCell(" + (this.shiftTableRowIndex + 1) + ", this.cellIndex, this.childNodes ," +  isHaUserAttendanceFlg + ")";
	}

	/**
	 * 休日設定セルのonClickにclickHolidayCell追加
	 * @author kakuta
	 *
	 * @return
	 */
	public String getHolidayOnClick() {
		return "clickHolidayCell(" + (this.shiftTableRowIndex + 1) + ", this.cellIndex, this.childNodes )";
	}

	/**
	 * 出退勤設定セルのonClickにclickHolidayCell追加
	 * @author kakuta
	 *
	 * @return
	 */
	public String getWorkOnClick() {
		return "clickWorkCell(" + (this.shiftTableRowIndex + 1) + ", this.cellIndex, this.childNodes)";
	}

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
		String color = "font:12px;background: #a6cffb; padding:10px;";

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
		String color = "font:12px;background: #a6cffb; padding:10px;";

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
		this.hmma09086Logic.createPdf( this.year + "年" + this.month + "月 " + this.ofName + " スタッフシフト表" ,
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
}

