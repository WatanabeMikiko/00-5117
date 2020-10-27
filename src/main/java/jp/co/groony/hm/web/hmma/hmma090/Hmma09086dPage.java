/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.seasar.framework.beans.util.Beans;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HaUserHolidayTimeDao;
import jp.co.groony.hm.dao.ShiftPatternDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.ShiftPatternDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * マスタメンテ - スタッフ休日設定画面（シフト表削除ダイアログ）
 *
 * @author t.yasojima
 *
 */
public class Hmma09086dPage extends Hmma090Page {

	/**
	 * 過去日エラーメッセージ
	 */
	private static final String  ERR_MSG_KAKOBI = "　過去日は入力できません。";
	/**
	 * 日付形式エラーメッセージ
	 */
	private static final String  ERR_MSG_HIDUKE = "　日付の形式が不正です。";
	/**
	 * 時間指定エラーメッセージ
	 */
	private static final String  ERR_MSG_JIKAN ="　時間指定に誤りがあります。";

	/**
	 * 月設定期間指定エラーメッセージ
	 */
	private static final String  ERR_MSG_MONTH_TERM ="　設定期間に誤りがあります。";

	/**
	 * 曜日指定エラーメッセージ
	 */
	private static final String  ERR_MSG_WEEKDAY ="　曜日指定は1つ以上の曜日をチェックしてください。";

	/**
	 * 週指定エラーメッセージ
	 */
	private static final String  ERR_MSG_WEEK ="　週指定は1つ以上の週をチェックしてください。";

	/**
	 * 既存データ存在エラーメッセージ
	 */
	private static final String  ERR_MSG_DBREC ="　追加対象の日付には既にシフトデータが存在します。";

	/**
	 * 日付フォーマット文字列
	 */
	private static final String FORMAT_YYYYMM = "yyyyMM";

	/**
	 * 日付フォーマット文字列
	 */
	private static final String FORMAT_YYYYMMDD = "yyyyMMdd";

	/**
	 * 時間型のフォーマット
	 */
	private static final String TIME_FORMAT = "HH:mm";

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
	@Required(target="doUpdate")
	@PageScope
	public String shiftPattern;

	/**
	 * 担当者名リストボックス
	 */
	@SubapplicationScope
	public List<FormListDto> staffNameItems;
	/**
	 * 担当者名選択インデックス
	 */
	@SubapplicationScope
	public int staffNameIndex;
	/**
	 * 担当者名
	 */
	@PageScope
	@Required(target="doUpdate")
	public String staffName;
	/**
	 * 日付フィールド
	 */
	@PageScope
	public String targetDay;

	/**
	 * 開始月フィールド
	 */
	@PageScope
	public String startMonth;

	/**
	 * 終了月フィールド
	 */
	@PageScope
	public String endMonth;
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
	/**
	 * 出勤開始時リストボックス
	 */
	@PageScope
	public List<FormListDto> workStartHourItems;
	/**
	 * 出勤開始時
	 */
	@PageScope
	@Required(target="doUpdate")
	public String workStartHour;
	/**
	 * 出勤開始分リストボックス
	 */
	@PageScope
	public List<FormListDto> workStartTimeItems;
	/**
	 * 出勤開始分
	 */
	@PageScope
	@Required(target="doUpdate")
	public String workStartTime;
	/**
	 * 退勤時リストボックス
	 */
	@PageScope
	public List<FormListDto> workEndHourItems;
	/**
	 * 退勤時
	 */
	@PageScope
	@Required(target="doUpdate")
	public String workEndHour;
	/**
	 * 退勤分リストボックス
	 */
	@PageScope
	public List<FormListDto> workEndTimeItems;
	/**
	 * 退勤分
	 */
	@PageScope
	@Required(target="doUpdate")
	public String workEndTime;
	/**
	 * 予約不可1ラジオボタン
	 */
	@PageScope
	public boolean yoyakuEnable1;
	/**
	 * 予約不可1開始時リストボックス
	 */
	@PageScope
	public List<FormListDto> yoyakuHukaStartHour1Items;
	/**
	 * 予約不可1開始時
	 */
	@PageScope
	@Required(target="doUpdate")
	public String yoyakuHukaStartHour1;
	/**
	 * 予約不可1開始分リストボックス
	 */
	@PageScope
	public List<FormListDto> yoyakuHukaStartTime1Items;
	/**
	 * 予約不可1開始分
	 */
	@PageScope
	@Required(target="doUpdate")
	public String yoyakuHukaStartTime1;
	/**
	 * 予約不可1終了時リストボックス
	 */
	@PageScope
	public List<FormListDto> yoyakuHukaEndHour1Items;
	/**
	 * 予約不可1終了時
	 */
	@PageScope
	@Required(target="doUpdate")
	public String yoyakuHukaEndHour1;
	/**
	 * 予約不可1終了分リストボックス
	 */
	@PageScope
	public List<FormListDto> yoyakuHukaEndTime1Items;
	/**
	 * 予約不可1終了分
	 */
	@PageScope
	@Required(target="doUpdate")
	public String yoyakuHukaEndTime1;
	/**
	 * 予約不可2ラジオボタン
	 */
	@PageScope
	public boolean yoyakuEnable2;
	/**
	 * 予約不可2開始時リストボックス
	 */
	@PageScope
	public List<FormListDto> yoyakuHukaStartHour2Items;
	/**
	 * 予約不可2開始時
	 */
	@PageScope
	@Required(target="doUpdate")
	public String yoyakuHukaStartHour2;
	/**
	 *  予約不可2開始分リストボックス
	 */
	@PageScope
	public List<FormListDto> yoyakuHukaStartTime2Items;
	/**
	 * 予約不可2開始分
	 */
	@PageScope
	@Required(target="doUpdate")
	public String yoyakuHukaStartTime2;
	/**
	 * 予約不可2終了分リストボックス
	 */
	@PageScope
	public List<FormListDto> yoyakuHukaEndHour2Items;
	/**
	 * 予約不可2終了分
	 */
	@PageScope
	@Required(target="doUpdate")
	public String yoyakuHukaEndHour2;
	/**
	 ** 予約不可2終了分リストボックス
	 */
	@PageScope
	public List<FormListDto> yoyakuHukaEndTime2Items;
	/**
	 *予約不可2終了分
	 */
	@PageScope
	@Required(target="doUpdate")
	public String yoyakuHukaEndTime2;
	/**
	 * 出退勤追加フラグ
	 */
	@PageScope
	public boolean workTimeSetting;
	/**
	 * 日付追加フラグ
	 */
	@PageScope
	public boolean daySetting;

	/**
	 * 期間変更不可フラグ
	 */
	@PageScope
	public boolean daySettingDisable;

	/**
	 * シフト表データ全行
	 */
	@SubapplicationScope
	public List<ShiftTableRowDto> shiftTableRowItems;
	/**
	 * 対象データ行インデックス
	 */
	@SubapplicationScope
	public String targetRowIdx;
	/**
	 * 対象データ列インデックス
	 */
	@SubapplicationScope
	public String targetColIdx;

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
	 * エラーメッセージ
	 */
	@PageScope
	public String errMessage1;
	/**
	 * エラーフラグ
	 */
	@PageScope
	public boolean errFlg;
	/**
	 * 定員休日時間dao
	 */
	public transient HaUserHolidayTimeDao holidayTimeDao;
	/**
	 * 担当者名リスト
	 */
	@SubapplicationScope
	public List<FormListDto> targetStaffNames;

	/**
	 * シフトパターンDAO
	 */
	public ShiftPatternDao shiftPatternDao;

	/**
	 * ダイアログウィンドウ閉じるフラグ（更新後）
	 */
	@SubapplicationScope
	public boolean windowCloseFlgUpdate;

	/**
	 * ダイアログウィンドウ閉じるフラグ（削除後）
	 */
	@SubapplicationScope
	public boolean windowCloseFlgDelete;

	/**
	 * システム日付
	 */
	@SubapplicationScope
	public Timestamp nowDate;

	/**
	 * 休憩開始(時)リストボックス
	 */
	@PageScope
	public List<FormListDto> restStartHourItems;

	/**
	 * 休憩開始(時)
	 */
	@PageScope
	@Required(target="doUpdate")
	public String restStartHour;
	/**
	 * 休憩開始(分)リストボックス
	 */
	@PageScope
	public List<FormListDto> restStartTimeItems;

	/**
	 * 休憩開始(分)
	 */
	@PageScope
	@Required(target="doUpdate")
	public String restStartTime;

	/**
	 * 休憩終了(時)リストボックス
	 */
	@PageScope
	public List<FormListDto> restEndHourItems;

	/**
	 * 休憩終了(時)
	 */
	@PageScope
	@Required(target="doUpdate")
	public String restEndHour;

	/**
	 * 休憩終了(分)リストボックス
	 */
	@PageScope
	public List<FormListDto> restEndTimeItems;

	/**
	 * 休憩終了(分)リストボックス
	 */
	@PageScope
	@Required(target="doUpdate")
	public String restEndTime;

    //----------
	/**
	 * 折衝・その他 開始(時)リストボックス
	 */
	@PageScope
	public List<FormListDto> otherStartHourItems;

	/**
	 * 折衝・その他 開始(時)
	 */
	@PageScope
	@Required(target="doUpdate")
	public String otherStartHour;
	/**
	 * 折衝・その他 開始(分)リストボックス
	 */
	@PageScope
	public List<FormListDto> otherStartTimeItems;

	/**
	 * 折衝・その他 開始(分)
	 */
	@PageScope
	@Required(target="doUpdate")
	public String otherStartTime;

	/**
	 * 折衝・その他 終了(時)リストボックス
	 */
	@PageScope
	public List<FormListDto> otherEndHourItems;

	/**
	 * 折衝・その他 終了(時)
	 */
	@PageScope
	@Required(target="doUpdate")
	public String otherEndHour;

	/**
	 * 折衝・その他 終了(分)リストボックス
	 */
	@PageScope
	public List<FormListDto> otherEndTimeItems;

	/**
	 * 折衝・その他 終了(分)リストボックス
	 */
	@PageScope
	@Required(target="doUpdate")
	public String otherEndTime;

	/**
	 * 処理対象セル
	 */
	@PageScope
	public StaffCellDto targetCell;
	/**
	 * 店員休日時間dto
	 */
	@SubapplicationScope
	public HaUserHolidayTimeDto targetDto;

	/**
	 * 初期化フラグ
	 */
	@PageScope
	public boolean initFlg;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化
	 * @return Class
	 */
	public Class<?> initialize() throws Exception {

		this.setSessionObjects();

		this.shiftPatternItems = this.getShiftPattern();
		this.staffNameItems = this.targetStaffNames;
		this.workStartHourItems = this.getHourList();
		this.workStartTimeItems = this.getMinList();
		this.workEndHourItems = this.getHourList();
		this.workEndTimeItems = this.getMinList();

		this.yoyakuHukaStartHour1Items = this.getHourList();
		this.yoyakuHukaStartTime1Items = this.getMinList();
		this.yoyakuHukaEndHour1Items = this.getHourList();
		this.yoyakuHukaEndTime1Items = this.getMinList();

		this.yoyakuHukaStartHour2Items = this.getHourList();
		this.yoyakuHukaStartTime2Items = this.getMinList();
		this.yoyakuHukaEndHour2Items = this.getHourList();
		this.yoyakuHukaEndTime2Items = this.getMinList();
		this.errMessage1 ="";
		this.errFlg =false;
		this.workTimeSetting = false;
		this.daySetting = true;
		this.yoyakuEnable1 = false;
		this.yoyakuEnable2 = false;

		this.windowCloseFlgUpdate = false;
		this.windowCloseFlgDelete = false;
		this.nowDate = new Timestamp(System.currentTimeMillis());

		// 休憩時間の初期化処理
		this.initializeRestSettingItem();

		// 折衝・その他時間初期化処理
		this.initializeOtherSettingItem();

//		this.setSessionObjects();
		this.initFlg= true;
		return null;
	}

	/**
	 * 描画前
	 * @return Class
	 */
	public Class<?> prerender() {

		this.setSessionObjects();

		if( null != this.shiftPattern) {

			ShiftPatternDto dto = this.getShiftPatternDetail(Integer.parseInt(this.shiftPattern));

			if(null != dto){

				this.workStartHour = "0";
				this.workStartTime = "0";
				this.workEndHour = "0";
				this.workEndTime = "0";
				this.restStartHour = "0";
				this.restStartTime = "0";
				this.restEndHour = "0";
				this.restEndTime = "0";
				this.otherStartHour = "0";
				this.otherStartTime = "0";
				this.otherEndHour = "0";
				this.otherEndTime = "0";
				this.yoyakuEnable1 = false;
				this.yoyakuHukaStartHour1 = "0";
				this.yoyakuHukaStartTime1 = "0";
				this.yoyakuHukaEndHour1 = "0";
				this.yoyakuHukaEndTime1 = "0";
				this.yoyakuEnable2 = false;
				this.yoyakuHukaStartHour2 = "0";
				this.yoyakuHukaStartTime2 = "0";
				this.yoyakuHukaEndHour2 = "0";
				this.yoyakuHukaEndTime2 = "0";
				this.workTimeSetting = true;

				Calendar cal = Calendar.getInstance();

				cal.setTime(dto.getWork_start_time());
				this.workStartHour = String.format("%02d", cal.get(Calendar.HOUR_OF_DAY));
				this.workStartTime = String.format("%02d", cal.get(Calendar.MINUTE));

				cal.setTime(dto.getWork_end_time());
				this.workEndHour = String.format("%02d", cal.get(Calendar.HOUR_OF_DAY));
				this.workEndTime = String.format("%02d", cal.get(Calendar.MINUTE));

				if(isHaUserAttendanceEnable()) {
					// 勤怠管理あり
					if(null != dto.getRest_start_time()) {
						cal.setTime(dto.getRest_start_time());
						this.restStartHour = String.format("%02d", cal.get(Calendar.HOUR_OF_DAY));
						this.restStartTime = String.format("%02d", cal.get(Calendar.MINUTE));
					}
					if(null != dto.getRest_end_time()) {
						cal.setTime(dto.getRest_end_time());
						this.restEndHour = String.format("%02d", cal.get(Calendar.HOUR_OF_DAY));
						this.restEndTime = String.format("%02d", cal.get(Calendar.MINUTE));
					}
					if(null != dto.getOther_start_time()) {
						cal.setTime(dto.getOther_start_time());
						this.otherStartHour = String.format("%02d", cal.get(Calendar.HOUR_OF_DAY));
						this.otherStartTime = String.format("%02d", cal.get(Calendar.MINUTE));
					}
					if(null != dto.getOther_end_time()) {
						cal.setTime(dto.getOther_end_time());
						this.otherEndHour = String.format("%02d", cal.get(Calendar.HOUR_OF_DAY));
						this.otherEndTime = String.format("%02d", cal.get(Calendar.MINUTE));
					}
				}

				if( null != dto.getImpossible_first_start_time()){
					this.yoyakuEnable1 = true;

					cal.setTime(dto.getImpossible_first_start_time());
					this.yoyakuHukaStartHour1 = String.format("%02d", cal.get(Calendar.HOUR_OF_DAY));
					this.yoyakuHukaStartTime1 = String.format("%02d", cal.get(Calendar.MINUTE));

					cal.setTime(dto.getImpossible_first_end_time());
					this.yoyakuHukaEndHour1 = String.format("%02d", cal.get(Calendar.HOUR_OF_DAY));
					this.yoyakuHukaEndTime1 = String.format("%02d", cal.get(Calendar.MINUTE));
				}

				if( null != dto.getImpossible_second_start_time()){
					this.yoyakuEnable2 = true;

					cal.setTime(dto.getImpossible_second_start_time());
					this.yoyakuHukaStartHour2 = String.format("%02d", cal.get(Calendar.HOUR_OF_DAY));
					this.yoyakuHukaStartTime2 = String.format("%02d", cal.get(Calendar.MINUTE));

					cal.setTime(dto.getImpossible_second_end_time());
					this.yoyakuHukaEndHour2 = String.format("%02d", cal.get(Calendar.HOUR_OF_DAY));
					this.yoyakuHukaEndTime2 = String.format("%02d", cal.get(Calendar.MINUTE));
				}
			}
		}

//		this.setSessionObjects();

		return null;
	}

	private List<FormListDto> getShiftPattern(){
		List<FormListDto> form = new ArrayList<FormListDto>();
		List<ShiftPatternDto> shiftpattern;

		// 使用しないを表示
		FormListDto f = new FormListDto("使用しない", "-1");
		form.add(f);

		shiftpattern = shiftPatternDao.selectByCompanyCd(this.getHansokuUserDto().getCompanyCd());
		for (ShiftPatternDto set : shiftpattern) {
			f = new FormListDto(set.getShift_pattern_nm(), set.getShift_pattern_cd().toString());
			form.add(f);
		}

		return form;
	}

	private ShiftPatternDto getShiftPatternDetail(Integer shiftPatternCd ){
		ShiftPatternDto dto = shiftPatternDao.selectById(shiftPatternCd);
		return dto;
	}

	/**
	 * 時リスト取得
	 * @return 時リスト
	 */
	private List<FormListDto> getHourList() {
		List<FormListDto> hourList = new ArrayList<FormListDto>();
		for (int i =0; i < 24; i++) {
			String ho = String.format("%02d",i);
			FormListDto f = new FormListDto(ho, ho);
			hourList.add(f);
		}
		return hourList;
	}

	/**
	 * 時リスト取得(0:00～29:59時間 拡張用)
	 * @return 時リスト
	 */
	private List<FormListDto> getHourListExtend() {
		final int EXTEND_HOUR_END = 30;
		List<FormListDto> hourList = new ArrayList<FormListDto>();
		for (int i =0; i < EXTEND_HOUR_END; i++) {
			String ho = String.format("%02d",i);
			FormListDto f = new FormListDto(ho, ho);
			hourList.add(f);
		}
		return hourList;
	}

	/**
	 * 分リスト取得
	 * @return 分時リスト
	 */
	private List<FormListDto> getMinList() {
		List<FormListDto> minList = new ArrayList<FormListDto>();

		for (int i =0; i < 60; i++) {
			String min = String.format("%02d",i);
			FormListDto f = new FormListDto(min, min);
			minList.add(f);
		}
		return minList;
	}

	public Class<?> doSelectShitfPattern() {


		return null;
	}

	/**
	 * 更新処理
	 * @return Class
	 * @throws ParseException
	 */
	public Class<?> doUpdate() {
		try {
			if(workTimeSetting) {
				// 出勤時間設定の場合
				if (daySetting) {
					// 日付指定の場合
					if (!this.checkKakobi()) {
						this.errMessage1 = ERR_MSG_KAKOBI;
						this.errFlg=true;
						return null;
					}
					if (!this.checkTimeSokan(this.workStartHour, this.workStartTime, this.workEndHour, this.workEndTime)) {
						this.errMessage1 = ERR_MSG_JIKAN;
						this.errFlg=true;
						return null;
					}
					if (this.yoyakuEnable1) {
						if(!this.checkTimeSokan(this.yoyakuHukaStartHour1, this.yoyakuHukaStartTime1, this.yoyakuHukaEndHour1, this.yoyakuHukaEndTime1)) {
							this.errMessage1 = ERR_MSG_JIKAN;
							this.errFlg=true;
							return null;
						}
						if(!this.isWithin(this.workStartHour, this.workStartTime, this.workEndHour, this.workEndTime,
								this.yoyakuHukaStartHour1, this.yoyakuHukaStartTime1, this.yoyakuHukaEndHour1, this.yoyakuHukaEndTime1)) {
							this.errMessage1 = ERR_MSG_JIKAN;
							this.errFlg=true;
							return null;
						}
					}
					if (this.yoyakuEnable2) {
						if (!this.checkTimeSokan(this.yoyakuHukaStartHour2, this.yoyakuHukaStartTime2, this.yoyakuHukaEndHour2, this.yoyakuHukaEndTime2)) {
							this.errMessage1 = ERR_MSG_JIKAN;
							this.errFlg=true;
							return null;
						}
						if(!this.isWithin(this.workStartHour, this.workStartTime, this.workEndHour, this.workEndTime,
								this.yoyakuHukaStartHour2, this.yoyakuHukaStartTime2, this.yoyakuHukaEndHour2, this.yoyakuHukaEndTime2)) {
							this.errMessage1 = ERR_MSG_JIKAN;
							this.errFlg=true;
							return null;
						}
					}

					// 勤怠管理が有効な場合の処理
					if( isHaUserAttendanceEnable() ) {
						// 休憩時間
						if( !this.isAvailableTime(this.restStartHour,this.restStartTime , this.restEndHour , this.restEndTime ) ) {
							this.errMessage1 = ERR_MSG_JIKAN;
							this.errFlg=true;
							return null;
						}
						if(!this.isWithin(this.workStartHour, this.workStartTime, this.workEndHour, this.workEndTime,
								this.restStartHour,this.restStartTime , this.restEndHour , this.restEndTime)) {
							this.errMessage1 = ERR_MSG_JIKAN;
							this.errFlg=true;
							return null;
						}

						// 折衝・その他時間
						if( !this.isAvailableTime(this.otherStartHour,this.otherStartTime , this.otherEndHour , this.otherEndTime ) ) {
							this.errMessage1 = ERR_MSG_JIKAN;
							this.errFlg=true;
							return null;
						}
						if(!this.isWithin(this.workStartHour, this.workStartTime, this.workEndHour, this.workEndTime,
								this.otherStartHour,this.otherStartTime , this.otherEndHour , this.otherEndTime)) {
							this.errMessage1 = ERR_MSG_JIKAN;
							this.errFlg=true;
							return null;
						}
					}
				} else {
					// 曜日指定の場合
					// 設定期間のチェック
					if(!this.checkMonthTerm()) {
						this.errMessage1 = ERR_MSG_MONTH_TERM;
						this.errFlg=true;
						return null;
					}
					// 週相関チェック
					if (!this.checkWeekSokan()) {
						this.errMessage1 = ERR_MSG_WEEK;
						this.errFlg=true;
						return null;
					}
					// 曜日相関チェック
					if (!this.checkWeekDaySokan()) {
						this.errMessage1 = ERR_MSG_WEEKDAY;
						this.errFlg=true;
						return null;
					}
//					// 指定された年月期間で登録される日が１件以上存在するかチェック
//					if (!this.checkExistActiveDateTerm()) {
//						this.errMessage1 = ERR_MSG_KAKOBI;
//						this.errFlg=true;
//						return null;
//					}
				}
			} else {
				// 休日設定の場合
				if (daySetting) {
					// 日付指定の場合
					if (!this.checkKakobi()) {
						this.errMessage1 = ERR_MSG_KAKOBI;
						this.errFlg=true;
						return null;
					}
				} else {
					// 曜日指定の場合
					// 設定期間のチェック
					if(!this.checkMonthTerm()) {
						this.errMessage1 = ERR_MSG_MONTH_TERM;
						this.errFlg=true;
						return null;
					}
					// 週相関チェック
					if (!this.checkWeekSokan()) {
						this.errMessage1 = ERR_MSG_WEEK;
						this.errFlg=true;
						return null;
					}
					// 曜日相関チェック
					if (!this.checkWeekDaySokan()) {
						this.errMessage1 = ERR_MSG_WEEKDAY;
						this.errFlg=true;
						return null;
					}
//					// 指定された年月期間で登録される日が１件以上存在するかチェック
//					if (!this.checkExistActiveDateTerm()) {
//						this.errMessage1 = ERR_MSG_KAKOBI;
//						this.errFlg=true;
//						return null;
//					}
				}
			}
			if (!this.checkDBRec(staffName)) {
				// 既存データありエラー
				this.errMessage1 = ERR_MSG_DBREC;
				this.errFlg=true;
				return null;
			}
			// 更新対象データが日付指定の場合
			if (this.targetDto.getHuhDayWeekFlg()) {
				// 今日日付より前のシフトは残す
				String nowYmd = GrDate.timestampToStr(nowDate, HmConst.FORMAT_YYYYMMDD);
				String ymd = GrDate.timestampToStr(this.targetDto.getHuhDay(), HmConst.FORMAT_YYYYMMDD);
				if (ymd.compareTo(nowYmd) < 0) {
					// 残す
				}
				else {
					// 削除
					this.holidayTimeDao.delete(targetDto);
				}
			}

			// 更新対象データが曜日指定の場合、今日日付より前のシフトは残す。
			else {
				String nowYmd = GrDate.timestampToStr(nowDate, HmConst.FORMAT_YYYYMMDD);
				String startYmd = GrDate.timestampToStr(this.targetDto.getHuhDay(), HmConst.FORMAT_YYYYMMDD);
				String endYmd = this.targetDto.getHuhEndDay() == null ? null : GrDate.timestampToStr(this.targetDto.getHuhEndDay(), HmConst.FORMAT_YYYYMMDD);

				if (endYmd != null && endYmd.compareTo(nowYmd) < 0) {
					// 完全に残す
				}
				else if (startYmd.compareTo(nowYmd) >= 0) {
					// 完全に消す
					this.holidayTimeDao.delete(this.targetDto);
				}
				else {
					// 終了日を現在年月日の前日で更新する。
					HaUserHolidayTimeDto dto = Beans.createAndCopy(HaUserHolidayTimeDto.class, this.targetDto).execute();

					Date dtEndMonth = GrDate.timestampToDate(nowDate);
					dtEndMonth = GrDate.addDate(dtEndMonth, -1);
					dto.setHuhEndDay(GrDate.dateToTimestamp(dtEndMonth));

					holidayTimeDao.update(dto);
				}
			}
			if(workTimeSetting) {
				// 出勤時間設定の場合
				if (daySetting) {
					// 日付指定の場合
					HaUserHolidayTimeDto rec = this.getWorkTimeDayDto();
					holidayTimeDao.insert(rec);
				} else {
					// 曜日指定の場合
					List<HaUserHolidayTimeDto> recList = this.getWorkTimeWeekDayDto();
					for (HaUserHolidayTimeDto rec : recList) {
						holidayTimeDao.insert(rec);
					}
				}
			} else {
				// 休日設定の場合
				if (daySetting) {
					// 日付指定の場合
					HaUserHolidayTimeDto rec = this.getHolidayDto();
					holidayTimeDao.insert(rec);
				} else {
					// 曜日指定の場合
					List<HaUserHolidayTimeDto> recList = this.getHolidayWeekDayDto();
					for (HaUserHolidayTimeDto rec : recList) {
						holidayTimeDao.insert(rec);
					}
				}
			}
			this.windowCloseFlgUpdate=true;
		} catch (ParseException pe) {
			this.errMessage1 = ERR_MSG_HIDUKE;
			this.errFlg=true;
		}
		return null;
	}

	/**
	 * 削除処理
	 * @return Class
	 */
	public Class<?> doDelete() {
		try {
			if (targetDto != null) {
				// 更新対象データが日付指定の場合
				if (this.targetDto.getHuhDayWeekFlg()) {
					// 削除
					this.holidayTimeDao.delete(targetDto);
				}

				// 更新対象データが曜日指定の場合、今日日付より前のシフトは残す。
				else {
					String nowYmd = GrDate.timestampToStr(nowDate, HmConst.FORMAT_YYYYMMDD);
					String startYmd = GrDate.timestampToStr(this.targetDto.getHuhDay(), HmConst.FORMAT_YYYYMMDD);
					String endYmd = this.targetDto.getHuhEndDay() == null ? null : GrDate.timestampToStr(this.targetDto.getHuhEndDay(), HmConst.FORMAT_YYYYMMDD);

					if (endYmd != null && endYmd.compareTo(nowYmd) < 0) {
						// 何もしない
					}
					else if (startYmd.compareTo(nowYmd) >= 0) {
						// 削除
						this.holidayTimeDao.delete(this.targetDto);
					}
					else {
						// 終了日を現在年月日の前日で更新する。
						HaUserHolidayTimeDto dto = Beans.createAndCopy(HaUserHolidayTimeDto.class, this.targetDto).execute();

						Date dtEndMonth = GrDate.timestampToDate(nowDate);
						dtEndMonth = GrDate.addDate(dtEndMonth, -1);
						dto.setHuhEndDay(GrDate.dateToTimestamp(dtEndMonth));

						holidayTimeDao.update(dto);
					}
				}
			}
			this.windowCloseFlgDelete= true;
		} catch (ParseException pe) {
			this.errMessage1 = ERR_MSG_HIDUKE;
			this.errFlg=true;
		}
		return null;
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
		rtn.setHuhUserId(this.staffName);
		rtn.setHuhHolidayFlg(false);
		rtn.setHuhDayWeekFlg(true);
		rtn.setHuhDay(this.getStringToDay(this.targetDay));
		rtn.setHuhEveryWeekFlg(false);
		rtn.setHuhFirstWeekFlg(false);
		rtn.setHuhSecondWeekFlg(false);
		rtn.setHuhThirdWeekFlg(false);
		rtn.setHuhFourthWeekFlg(false);
		rtn.setHuhFifthWeekFlg(false);
		rtn.setHuhWeekCd("0");
		rtn.setHuhWorkStartTime(this.getStringToTime(this.workStartHour, this.workStartTime));
		rtn.setHuhWorkEndTime(this.getStringToTime(this.workEndHour, this.workEndTime));

		if (this.yoyakuEnable1) {
			rtn.setHuhReservationImpossibleFirstFlg(true);
			rtn.setHuhReservationImpossibleFirstStartTime(this.getStringToTime(this.yoyakuHukaStartHour1, this.yoyakuHukaStartTime1));
			rtn.setHuhReservationImpossibleFirstEndTime(this.getStringToTime(this.yoyakuHukaEndHour1, this.yoyakuHukaEndTime1));
		} else {
			rtn.setHuhReservationImpossibleFirstFlg(false);
			rtn.setHuhReservationImpossibleFirstStartTime(null);
			rtn.setHuhReservationImpossibleFirstEndTime(null);
		}
		if (this.yoyakuEnable2) {
			rtn.setHuhReservationImpossibleSecondFlg(true);
			rtn.setHuhReservationImpossibleSecondStartTime(this.getStringToTime(this.yoyakuHukaStartHour2, this.yoyakuHukaStartTime2));
			rtn.setHuhReservationImpossibleSecondEndTime(this.getStringToTime(this.yoyakuHukaEndHour2, this.yoyakuHukaEndTime2));
		} else {
			rtn.setHuhReservationImpossibleSecondFlg(false);
			rtn.setHuhReservationImpossibleSecondStartTime(null);
			rtn.setHuhReservationImpossibleSecondEndTime(null);
		}

		// 勤怠管理有効時に登録するデータの登録
		setHaUserHolidayTimeOfAttendanceData(rtn);

		rtn.setRegUser(this.haUserId);
		rtn.setRegDate(new Timestamp(System.currentTimeMillis()));
		rtn.setUpdUser(this.haUserId);
		rtn.setUpdDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKeyDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKbn("0");
		if ( null != this.shiftPattern && true != this.shiftPattern.isEmpty() ) {
			rtn.setShiftPatternCd(Integer.parseInt(this.shiftPattern));
		}
		return rtn;

	}

	/**
	 * 出退勤時間追加・曜日指定の登録レコードを取得する
	 * @return 店員休日時間登録用のDTOリスト
	 * @throws ParseException
	 */
	private List<HaUserHolidayTimeDto> getWorkTimeWeekDayDto() throws ParseException {
		List<HaUserHolidayTimeDto> rtnList = new ArrayList<HaUserHolidayTimeDto>();
		if (this.nichiyou) {
			HaUserHolidayTimeDto dto = this.getWorkTimeWeekDayDtoOneWeek("1");
			if (dto != null) rtnList.add(dto);
		}
		if (this.getsuyou) {
			HaUserHolidayTimeDto dto = this.getWorkTimeWeekDayDtoOneWeek("2");
			if (dto != null) rtnList.add(dto);
		}
		if (this.kayou) {
			HaUserHolidayTimeDto dto = this.getWorkTimeWeekDayDtoOneWeek("3");
			if (dto != null) rtnList.add(dto);
		}
		if (this.suiyou) {
			HaUserHolidayTimeDto dto = this.getWorkTimeWeekDayDtoOneWeek("4");
			if (dto != null) rtnList.add(dto);
		}
		if (this.mokuyou) {
			HaUserHolidayTimeDto dto = this.getWorkTimeWeekDayDtoOneWeek("5");
			if (dto != null) rtnList.add(dto);
		}
		if (this.kinyou) {
			HaUserHolidayTimeDto dto = this.getWorkTimeWeekDayDtoOneWeek("6");
			if (dto != null) rtnList.add(dto);
		}
		if (this.doyou) {
			HaUserHolidayTimeDto dto = this.getWorkTimeWeekDayDtoOneWeek("7");
			if (dto != null) rtnList.add(dto);
		}
		return rtnList;
	}

	/**
	 * 出退勤時間追加・曜日指定の登録レコードを取得する
	 * @param weekDayCd 対象週コード
	 * @return 店員休日時間登録用のDTO
	 * @throws ParseException
	 */
	private HaUserHolidayTimeDto getWorkTimeWeekDayDtoOneWeek(String weekDayCd) throws ParseException {
		HaUserHolidayTimeDto rtn = new HaUserHolidayTimeDto();
		rtn.setCompanyCd(this.companyCd);
		rtn.setHuhOfficeCd(this.officeCd);
		rtn.setHuhUserId(this.staffName);
		rtn.setHuhHolidayFlg(false);
		rtn.setHuhDayWeekFlg(false);

		String nowYmd = GrDate.timestampToStr(nowDate, HmConst.FORMAT_YYYYMMDD);
		String startYmd = this.startMonth + "/01";
		if (startYmd.compareTo(nowYmd) < 0) {
			startYmd = nowYmd;
		}
		rtn.setHuhDay(GrDate.strToTimestamp(startYmd, "yyyy/MM/dd"));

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
		rtn.setHuhWorkStartTime(this.getStringToTime(this.workStartHour, this.workStartTime));
		rtn.setHuhWorkEndTime(this.getStringToTime(this.workEndHour, this.workEndTime));
		if (this.yoyakuEnable1) {
			rtn.setHuhReservationImpossibleFirstFlg(true);
			rtn.setHuhReservationImpossibleFirstStartTime(this.getStringToTime(this.yoyakuHukaStartHour1, this.yoyakuHukaStartTime1));
			rtn.setHuhReservationImpossibleFirstEndTime(this.getStringToTime(this.yoyakuHukaEndHour1, this.yoyakuHukaEndTime1));
		} else {
			rtn.setHuhReservationImpossibleFirstFlg(false);
			rtn.setHuhReservationImpossibleFirstStartTime(null);
			rtn.setHuhReservationImpossibleFirstEndTime(null);
		}
		if (this.yoyakuEnable2) {
			rtn.setHuhReservationImpossibleSecondFlg(true);
			rtn.setHuhReservationImpossibleSecondStartTime(this.getStringToTime(this.yoyakuHukaStartHour2, this.yoyakuHukaStartTime2));
			rtn.setHuhReservationImpossibleSecondEndTime(this.getStringToTime(this.yoyakuHukaEndHour2, this.yoyakuHukaEndTime2));
		} else {
			rtn.setHuhReservationImpossibleSecondFlg(false);
			rtn.setHuhReservationImpossibleSecondStartTime(null);
			rtn.setHuhReservationImpossibleSecondEndTime(null);
		}
		// 勤怠管理有効時に登録するデータの登録
		setHaUserHolidayTimeOfAttendanceData(rtn);

		rtn.setRegUser(this.haUserId);
		rtn.setRegDate(new Timestamp(System.currentTimeMillis()));
		rtn.setUpdUser(this.haUserId);
		rtn.setUpdDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKeyDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKbn("0");

		if(null != this.endMonth) {
			Date dtEndMonth = GrDate.strToDate2(this.endMonth + "/01");
			dtEndMonth = GrDate.addMonth(dtEndMonth, 1);
			dtEndMonth = GrDate.addDate(dtEndMonth, -1);
			rtn.setHuhEndDay(GrDate.dateToTimestamp(dtEndMonth));
		} else {
			rtn.setHuhEndDay(null);
		}

		// huh_dayを最初にスケジュールが発生する日付に矯正する。
		Timestamp startTs = getFirstActiveDate(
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
		if (startTs == null) {
			// 有効な日付が１件も存在しない場合は登録しない。
			return null;
		}
		rtn.setHuhDay(startTs);

		return rtn;
	}

	/**
	 * 休日追加・日付指定の登録レコードを取得する
	 * @return 店員休日時間登録用のDTO
	 * @throws ParseException
	 */
	private HaUserHolidayTimeDto getHolidayDto() throws ParseException {
		HaUserHolidayTimeDto rtn = new HaUserHolidayTimeDto();
		rtn.setCompanyCd(this.companyCd);
		rtn.setHuhOfficeCd(this.officeCd);
		rtn.setHuhUserId(this.staffName);
		rtn.setHuhHolidayFlg(true);
		rtn.setHuhDayWeekFlg(true);
		rtn.setHuhDay(this.getStringToDay(this.targetDay));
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
		rtn.setRegUser(this.haUserId);
		rtn.setRegDate(new Timestamp(System.currentTimeMillis()));
		rtn.setUpdUser(this.haUserId);
		rtn.setUpdDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKeyDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKbn("0");
		return rtn;

	}

	/**
	 * 休日追加・曜日指定の登録レコードを取得する
	 * @return 店員休日時間登録用のDTOリスト
	 * @throws ParseException
	 */
	private List<HaUserHolidayTimeDto> getHolidayWeekDayDto() throws ParseException {
		List<HaUserHolidayTimeDto> rtnList = new ArrayList<HaUserHolidayTimeDto>();
		if (this.nichiyou) {
			HaUserHolidayTimeDto dto = this.getgetHolidayWeekDayDtoOneWeek("1");
			if (dto != null) rtnList.add(dto);
		}
		if (this.getsuyou) {
			HaUserHolidayTimeDto dto = this.getgetHolidayWeekDayDtoOneWeek("2");
			if (dto != null) rtnList.add(dto);
		}
		if (this.kayou) {
			HaUserHolidayTimeDto dto = this.getgetHolidayWeekDayDtoOneWeek("3");
			if (dto != null) rtnList.add(dto);
		}
		if (this.suiyou) {
			HaUserHolidayTimeDto dto = this.getgetHolidayWeekDayDtoOneWeek("4");
			if (dto != null) rtnList.add(dto);
		}
		if (this.mokuyou) {
			HaUserHolidayTimeDto dto = this.getgetHolidayWeekDayDtoOneWeek("5");
			if (dto != null) rtnList.add(dto);
		}
		if (this.kinyou) {
			HaUserHolidayTimeDto dto = this.getgetHolidayWeekDayDtoOneWeek("6");
			if (dto != null) rtnList.add(dto);
		}
		if (this.doyou) {
			HaUserHolidayTimeDto dto = this.getgetHolidayWeekDayDtoOneWeek("7");
			if (dto != null) rtnList.add(dto);
		}
		return rtnList;
	}
	/**
	 * 休日追加・曜日指定の登録レコードを取得する
	 * @param weekDayCd 対象週コード
	 * @return 店員休日時間登録用のDTO
	 * @throws ParseException
	 */
	private HaUserHolidayTimeDto getgetHolidayWeekDayDtoOneWeek(String weekDayCd) throws ParseException {
		HaUserHolidayTimeDto rtn = new HaUserHolidayTimeDto();
		rtn.setCompanyCd(this.companyCd);
		rtn.setHuhOfficeCd(this.officeCd);
		rtn.setHuhUserId(this.staffName);
		rtn.setHuhHolidayFlg(true);
		rtn.setHuhDayWeekFlg(false);
		String nowYmd = GrDate.timestampToStr(nowDate, HmConst.FORMAT_YYYYMMDD);
		String startYmd = this.startMonth + "/01";
		if (startYmd.compareTo(nowYmd) < 0) {
			startYmd = nowYmd;
		}
		rtn.setHuhDay(GrDate.strToTimestamp(startYmd, "yyyy/MM/dd"));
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
		rtn.setHuhWorkStartTime(null);
		rtn.setHuhWorkEndTime(null);
		rtn.setHuhReservationImpossibleFirstFlg(false);
		rtn.setHuhReservationImpossibleFirstStartTime(null);
		rtn.setHuhReservationImpossibleFirstEndTime(null);
		rtn.setHuhReservationImpossibleSecondFlg(false);
		rtn.setHuhReservationImpossibleSecondStartTime(null);
		rtn.setHuhReservationImpossibleSecondEndTime(null);
		rtn.setRegUser(this.haUserId);
		rtn.setRegDate(new Timestamp(System.currentTimeMillis()));
		rtn.setUpdUser(this.haUserId);
		rtn.setUpdDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKeyDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKbn("0");

		if(null != this.endMonth) {
			Date dtEndMonth = GrDate.strToDate2(this.endMonth + "/01");
			dtEndMonth = GrDate.addMonth(dtEndMonth, 1);
			dtEndMonth = GrDate.addDate(dtEndMonth, -1);
			rtn.setHuhEndDay(GrDate.dateToTimestamp(dtEndMonth));
		} else {
			rtn.setHuhEndDay(null);
		}

		// huh_dayを最初にスケジュールが発生する日付に矯正する。
		Timestamp startTs = getFirstActiveDate(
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
		if (startTs == null) {
			// 有効な日付が１件も存在しない場合は登録しない。
			return null;
		}
		rtn.setHuhDay(startTs);

		return rtn;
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
				if( !isTimeUnset( restStartHour , restStartTime , restStartTime , restEndTime ) ) {
					dto.setHuhRestStartTime( this.getStringToTimestampExp(restStartHour, restStartTime) );
					dto.setHuhRestStartTimeNextDayFlg(this.isOverNextDay(restStartHour) );
					dto.setHuhRestEndTime( this.getStringToTimestampExp(restEndHour, restEndTime) );
					dto.setHuhRestEndTimeNextDayFlg(this.isOverNextDay(restEndHour) );
				}
				// 折衝・その他が時間が設定されているか？
				if( !isTimeUnset( otherStartHour , otherStartTime , otherStartTime , otherEndTime ) ) {
					dto.setHuhOtherStartTime( this.getStringToTimestampExp( otherStartHour , otherStartTime ) );
					dto.setHuhOtherStartTimeNextDayFlg(this.isOverNextDay(otherStartHour) );
					dto.setHuhOtherEndTime(this.getStringToTimestampExp( otherEndHour, otherEndTime) );
					dto.setHuhOtherEndTimeNextDayFlg(this.isOverNextDay( otherEndHour ) );
				}
			} catch( Exception e ) {
				e.printStackTrace();
			}
		}
	}

	/**
	 * 文字列から時刻のTimestampへ変換
	 * @param hour 時文字列
	 * @param min 分文字列
	 * @return Timestamp
	 * @throws ParseException
	 */
	private Timestamp getStringToTime(String hour, String min) throws ParseException {
		return GrDate.strToTimestamp(hour + ":" + min, TIME_FORMAT );
	}

	/**
	 * 文字列から日付のTimestampへ変換
	 * @param day 日付文字列（yyyy/MM/dd)
	 * @return Timestamp
	 * @throws ParseException
	 */
	private Timestamp getStringToDay(String day) throws ParseException {
		return GrDate.strToTimestamp(day, HmConst.FORMAT_YYYYMMDD);
	}

	/**
	 * 文字列から時刻のTimestampへ変換(日付跨ぎ対応)
	 * @param hour
	 * @param min
	 * @return
	 * @throws ParseException
	 */
	private Timestamp getStringToTimestampExp( String hour, String min ) throws ParseException {
		// 文字列が不正値
		if( GrStr.isBlank(hour) || GrStr.isBlank(min) ) {
			return null;
		}

		// 翌日であるかチェックする
		final int IS_NEXT_DAY_HOUR=24;
		int intHour = Integer.parseInt(hour);

		// 翌日を跨がない時間(24時間未満)の設定値
		if( intHour < IS_NEXT_DAY_HOUR ) {
			return GrDate.strToTimestamp( hour + ":" + min, TIME_FORMAT );
		}

		// 日を跨ぐ場合は現在の時刻から24マイナスした値を設定する。
		String regHourStr = String.valueOf( intHour - IS_NEXT_DAY_HOUR );
		return GrDate.strToTimestamp( regHourStr + ":" + min, TIME_FORMAT );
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

	/**
	 * 日付フィールド値が過去日かチェックする
	 * @return true;当日以降、false:過去日
	 * @throws ParseException
	 */
	private boolean checkKakobi() throws ParseException {
		if(this.targetDay != null) {
			if (this.getStringToDay(GrDate.timestampToStr(nowDate, HmConst.FORMAT_YYYYMMDD)).compareTo(this.getStringToDay(this.targetDay)) > 0) {
				return false;
			}
		}
		return true;
	}

//	/**
//	 * 指定された年月期間で登録される日が１件以上存在するかを判定する
//	 * @return true;存在する、false:存在しない
//	 * @throws ParseException
//	 */
//	private boolean checkExistActiveDateTerm() throws ParseException {
//
//		if (this.endMonth != null) {
//			return true;
//		}
//
//		Timestamp startTm = GrDate.strToTimestamp(this.startMonth + "/01", HmConst.FORMAT_YYYYMMDD);
//		if (startTm.before(nowDate)) {
//			startTm = nowDate;
//		}
//
//		Date dtEndDate = GrDate.strToDate2(this.endMonth + "/01");
//		dtEndDate = GrDate.addMonth(dtEndDate, 1);
//		dtEndDate = GrDate.addDate(dtEndDate, -1);
//		Timestamp endTm = GrDate.dateToTimestamp(dtEndDate);
//
//		List<Integer> activeWeekDay = new ArrayList<Integer>();
//		if (this.getsuyou) activeWeekDay.add(Calendar.MONDAY);
//		if (this.kayou) activeWeekDay.add(Calendar.TUESDAY);
//		if (this.suiyou) activeWeekDay.add(Calendar.WEDNESDAY);
//		if (this.mokuyou) activeWeekDay.add(Calendar.THURSDAY);
//		if (this.kinyou) activeWeekDay.add(Calendar.FRIDAY);
//		if (this.doyou) activeWeekDay.add(Calendar.SATURDAY);
//		if (this.nichiyou) activeWeekDay.add(Calendar.SUNDAY);
//
//		for (Integer weekDay : activeWeekDay) {
//			Timestamp firstTs = getFirstActiveDate(
//					startTm,
//					endTm,
//					this.maisyu,
//					this.dai1,
//					this.dai2,
//					this.dai3,
//					this.dai4,
//					this.dai5,
//					weekDay);
//			if (firstTs != null) {
//				return true;
//			}
//		}
//
//		return false;
//	}

	/**
	 * 時刻の前後チェックを行う
	 * @param startHour 開始時
	 * @param startTime 開始分
	 * @param endHour 終了時
	 * @param endTime 終了分
	 * @return true:OK、false:NG
	 * @throws ParseException
	 */
	private boolean checkTimeSokan(String startHour, String startTime, String endHour, String endTime) throws ParseException {
		if(startHour != null && startTime != null
				&& endHour != null && endTime != null) {
			if (!"00".equals(endHour)
					|| !"00".equals(endTime)) {
				if ((startHour+startTime).compareTo(endHour+endTime) > 0) {
					return false;
				}
				// 終了時刻が"00:00"ならチェックなし（開始時刻が何時でも問題ないため）
			}
		}
		return true;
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
//	private boolean isAvailableTime( String startHour, String startTime, String endHour, String endTime ) {
//		if(GrStr.isBlank(startHour) ||
//		   GrStr.isBlank(startTime) ||
//		   GrStr.isBlank(endHour)   ||
//		   GrStr.isBlank(endTime) ) {
//		   return false;
//		}
//
//		// 開始(時)が終了(時)よりも大きい場合
//		Integer startHourInt = Integer.parseInt(startHour);
//		Integer endHourInt   = Integer.parseInt(endHour);
//		if ( startHourInt >  endHourInt ) {
//			return false;
//		}
//
//		Integer startTimeInt = Integer.parseInt(startTime);
//		Integer endTimeInt   = Integer.parseInt(endTime);
//		// 同時刻が設定されている場合は分で比較
//		if( startHourInt == endHourInt ) {
//			if( startTimeInt >  endTimeInt) {
//				return false;
//			}
//		}
//		return true;
//	}

	/**
	 * 時刻が未設定(不正値)であるか
	 * @param startHour 開始(時)
	 * @param startTime 開始(分)
	 * @param endHour   終了(時)
	 * @param endTime   終了(分)
	 * @return
	 */
	private boolean isTimeUnset( String startHour, String startTime, String endHour, String endTime ) {
		if( GrStr.isBlank(startHour) ||
			GrStr.isBlank(startTime) ||
			GrStr.isBlank(endHour)   ||
			GrStr.isBlank(endTime) ) {
			   return true;
		}

		// 未設定時の時刻 00:00～00:00の場合
		final String ZERO_HOUR_AND_MINITUS = "00";
		startHour = ("00" + startHour);
		startHour = startHour.substring(startHour.length() - 2);
		startTime = ("00" + startTime);
		startTime = startTime.substring(startTime.length() - 2);
		endHour = ("00" + endHour);
		endHour = endHour.substring(endHour.length() - 2);
		endTime = ("00" + endTime);
		endTime = endTime.substring(endTime.length() - 2);
		if( startHour.equals(ZERO_HOUR_AND_MINITUS) &&
			startTime.equals(ZERO_HOUR_AND_MINITUS) &&
			endHour.equals(ZERO_HOUR_AND_MINITUS)   &&
			endTime.equals(ZERO_HOUR_AND_MINITUS) ) {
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
	 * ２つのエンティティの主キーが同じかどうかを判定する
	 * @param dto1 エンティティ１
	 * @param dto2 エンティティ２
	 * @return true:同じ、false:異なる
	 */
	private boolean isSamePk(HaUserHolidayTimeDto dto1, HaUserHolidayTimeDto dto2) {
		if (dto1 == null || dto2 == null) {
			return false;
		}
		return dto1.getCompanyCd().equals(dto2.getCompanyCd()) &&
			dto1.getHuhOfficeCd().equals(dto2.getHuhOfficeCd()) &&
			dto1.getHuhUserId().equals(dto2.getHuhUserId()) &&
			dto1.getHuhHolidayFlg().equals(dto2.getHuhHolidayFlg()) &&
			dto1.getHuhDayWeekFlg().equals(dto2.getHuhDayWeekFlg()) &&
			dto1.getHuhDay().equals(dto2.getHuhDay()) &&
			dto1.getHuhWeekCd().equals(dto2.getHuhWeekCd());
	}

	/**
	 * 追加しようとするデータが既存レコードに存在するかチェックする
	 * @param staffId 担当者ID
	 * @return true:OK,false:NG
	 * @throws ParseException
	 */
	private boolean checkDBRec(String staffId) throws ParseException {
		Calendar cl = Calendar.getInstance();

		if (this.daySetting) {
			HaUserHolidayTimeDto[] dtos = this.holidayTimeDao.selectByUserIdExtractTerm(
					this.companyCd, this.officeCd, staffId
					, GrDate.strToDate2(this.targetDay)
					, GrDate.strToDate2(this.targetDay));
			cl.setTimeInMillis(this.getStringToDay(this.targetDay).getTime());
			for (HaUserHolidayTimeDto dto : dtos) {
				// 更新対象のレコードはチェックから外す
				if (isSamePk(this.targetDto, dto)) {
					continue;
				}
				// 日付指定
				if (dto.getHuhDayWeekFlg()) {
					// DBレコードが日付指定
					if (this.targetDay.equals(GrDate.timestampToStr(dto.getHuhDay(), HmConst.FORMAT_YYYYMMDD))) {
						return false;
					}
				} else {
					// DBレコードが曜日指定
					if (Integer.parseInt(dto.getHuhWeekCd()) == cl.get(Calendar.DAY_OF_WEEK)) {
						// 曜日コードが同一
						if (dto.getHuhEveryWeekFlg()) {
							// 毎週
							return false;
						} else {
							if (dto.getHuhFirstWeekFlg()) {
								if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 1){
									// 第1曜日
									return false;
								}
							}
							if (dto.getHuhSecondWeekFlg()) {
								if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 2){
									// 第2曜日
									return false;
								}
							}
							if (dto.getHuhThirdWeekFlg()) {
								if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 3){
									// 第3曜日
									return false;
								}
							}
							if (dto.getHuhFourthWeekFlg()) {
								if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 4){
									// 第4曜日
									return false;
								}
							}
							if (dto.getHuhFifthWeekFlg()) {
								if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 5){
									// 第5曜日
									return false;
								}
							}
						}
					}
				}
			}
		} else {
			String nowYmd = GrDate.timestampToStr(nowDate, HmConst.FORMAT_YYYYMMDD);
			String startYmd = this.startMonth + "/01";
			Date dtStartYmd = nowYmd.compareTo(startYmd) > 0 ? GrDate.strToDate2(nowYmd) : GrDate.strToDate2(startYmd);
			Date dtEndYmd = null;
			if(null != this.endMonth) {
				dtEndYmd = GrDate.strToDate2(this.endMonth + "/01");
				dtEndYmd = GrDate.addMonth(dtEndYmd, 1);
				dtEndYmd = GrDate.addDate(dtEndYmd, -1);
			}
			HaUserHolidayTimeDto[] dtos = this.holidayTimeDao.selectByUserIdExtractTerm(
					this.companyCd, this.officeCd, staffId
					, dtStartYmd
					, dtEndYmd);
			// 曜日指定
			for (HaUserHolidayTimeDto dto : dtos) {
				// 更新対象のレコードはチェックから外す
				if (isSamePk(this.targetDto, dto)) {
					continue;
				}
				if (dto.getHuhDayWeekFlg()) {
					// DBレコードが日付指定
					cl.setTimeInMillis(dto.getHuhDay().getTime());
					if (!this.checkWeekDay(cl)) {
						return false;
					}
				} else {
					// DBレコードが曜日指定
					switch (Integer.parseInt(dto.getHuhWeekCd())) {
					case 1:
						// 日曜
						if (this.nichiyou) {
							if (!this.checkWeekDayInMonth(dto)) {
								return false;
							}
						}
						break;
					case 2:
						// 月曜
						if (this.getsuyou) {
							if (!this.checkWeekDayInMonth(dto)) {
								return false;
							}
						}
						break;
					case 3:
						// 火曜
						if (this.kayou) {
							if (!this.checkWeekDayInMonth(dto)) {
								return false;
							}
						}
						break;
					case 4:
						// 水曜
						if (this.suiyou) {
							if (!this.checkWeekDayInMonth(dto)) {
								return false;
							}
						}
						break;
					case 5:
						// 木曜
						if (this.mokuyou) {
							if (!this.checkWeekDayInMonth(dto)) {
								return false;
							}
						}
						break;
					case 6:
						// 金曜
						if (this.kinyou) {
							if (!this.checkWeekDayInMonth(dto)) {
								return false;
							}
						}
						break;
					case 7:
						// 土曜
						if (this.doyou) {
							if (!this.checkWeekDayInMonth(dto)) {
								return false;
							}
						}
						break;
					}
				}
			}
		}
		return true;
	}

	/**
	 * 曜日ごとのチェックを行う
	 * @param cl 対象日
	 * @return true:OK,false:NG
	 */
	private boolean checkWeekDay(Calendar cl) {
		if (this.nichiyou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 1) {
				if (!this.checkWeekDayInMonth(cl)) {
					return false;
				}
			}
		}
		if (this.getsuyou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 2) {
				if (!this.checkWeekDayInMonth(cl)) {
					return false;
				}
			}
		}
		if (this.kayou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 3) {
				if (!this.checkWeekDayInMonth(cl)) {
					return false;
				}
			}
		}
		if (this.suiyou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 4) {
				if (!this.checkWeekDayInMonth(cl)) {
					return false;
				}
			}
		}
		if (this.mokuyou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 5) {
				if (!this.checkWeekDayInMonth(cl)) {
					return false;
				}
			}
		}
		if (this.kinyou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 6) {
				if (!this.checkWeekDayInMonth(cl)) {
					return false;
				}
			}
		}
		if (this.doyou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 7) {
				if (!this.checkWeekDayInMonth(cl)) {
					return false;
				}
			}
		}
		return true;
	}
	/**
	 * 月内の曜日チェックを行う
	 * @param dto 既存レコード
	 * @return true:OK,false:NG
	 */
	private boolean checkWeekDayInMonth(HaUserHolidayTimeDto dto) {
		if (this.maisyu || dto.getHuhEveryWeekFlg()) {
			return false;
		} else {
			if (this.dai1
					&& dto.getHuhFirstWeekFlg()) {
				return false;
			}
			if (this.dai2
					&& dto.getHuhSecondWeekFlg()) {
				return false;
			}
			if (this.dai3
					&& dto.getHuhThirdWeekFlg()) {
				return false;
			}
			if (this.dai4
					&& dto.getHuhFourthWeekFlg()) {
				return false;
			}
			if (this.dai5
					&& dto.getHuhFifthWeekFlg()) {
				return false;
			}
		}
		return true;
	}
	/**
 	 * 月内の曜日チェックを行う
	 * @param cl 対象日
	 * @return true:OK,false:NG
	 */
	private boolean checkWeekDayInMonth(Calendar cl) {
		if (this.maisyu) {
			// 毎週
			return false;
		} else {
			if (this.dai1) {
				// 第1曜日
				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 1) {
					return false;
				}
			}
			if (this.dai2) {
				// 第2曜日
				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 2) {
					return false;
				}
			}
			if (this.dai3) {
				// 第3曜日
				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 3) {
					return false;
				}
			}
			if (this.dai4) {
				// 第4曜日
				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 4) {
					return false;
				}
			}
			if (this.dai5) {
				// 第5曜日
				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 5) {
					return false;
				}
			}
		}
		return true;
	}

	/**
	 * 設定期間をチェックする
	 * @return
	 */
	private boolean checkMonthTerm() {
		String nowMonth = GrDate.dateToStr(nowDate, FORMAT_YYYYMM);
		if(null == this.startMonth) return false;

		Date dtStartMonth = null;
		try{
			dtStartMonth = GrDate.strToDate2(this.startMonth + "/01");
			// 開始月が過去月の場合
			if(!daySettingDisable) {	// 曜日更新でないとき
				if(dtStartMonth.compareTo(GrDate.strToDate3(nowMonth + "01", FORMAT_YYYYMMDD)) < 0) return false;
			}

			if(null != this.endMonth) {
	 			Date dtEndMonth = GrDate.strToDate2(this.endMonth + "/01");
				dtEndMonth = GrDate.addMonth(dtEndMonth, 1);
				dtEndMonth = GrDate.addDate(dtEndMonth, -1);

				// 終了日が開始日より過去の場合は、エラー
				if(dtStartMonth.compareTo(dtEndMonth) > 0) return false;
			}

		} catch(ParseException e) {
			return false;
		}

		return true;
	}

	/**
	 * 休憩時間に関連するデータの初期化
	 */
	private void initializeRestSettingItem()
	{
		restStartHourItems = this.getHourListExtend();
		restStartTimeItems = this.getMinList();
		restEndHourItems = this.getHourListExtend();
		restEndTimeItems = this.getMinList();
	}

	/**
	 * 折衝・その他時間に関連するデータの初期化
	 */
	private void initializeOtherSettingItem()
	{
		otherStartHourItems = this.getHourListExtend();
		otherStartTimeItems = this.getMinList();
		otherEndHourItems   = this.getHourListExtend();
		otherEndTimeItems   = this.getMinList();
	}

	/**
	 * エラーメッセージが表示されているか？
	 * @return
	 */
	public boolean isErrorMsgExist() {
		return !GrStr.isBlank(errMessage1);
	}

	/**
	 * 処理対象データセルを特定する処理
	 * @return Class
	 */
	public Class<?> doSetTargetCell() {
		int dayCnt=0;
		this.targetCell = null;
		List<DaySetDto> daySets = shiftTableRowItems.get(Integer.parseInt(targetRowIdx)-1).daySetItems;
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
//		if (targetCell.holidayEnable) {
//			holiday=true;
//			workTime=false;
//		} else {
//			holiday=false;
//			workTime=true;
//		}
//		staffName = targetCell.staffName;

		HaUserHolidayTimeDto[] dtos = holidayTimeDao.selectByUserIdAndDate(companyCd, officeCd, targetCell.staffId, GrDate.strToTimestamp(targetCell.day, FORMAT_YYYYMMDD));
		for (HaUserHolidayTimeDto dto : dtos) {
			if (dto.getHuhDayWeekFlg()) {
				// 日付指定
				if (GrDate.timestampToStr(dto.getHuhDay(), FORMAT_YYYYMMDD).equals(targetCell.day)) {
					targetDto=dto;
					break;
				}
			} else if (dto.getHuhWeekCd().equals(targetCell.weekCd)) {
				targetDto=dto;
				break;
			}
		}

		// 休日追加/出退勤時間追加
		this.workTimeSetting = !targetDto.getHuhHolidayFlg();

		// スタッフ名
		this.staffName = targetDto.getHuhUserId();
		for (int i = 0; i < this.targetStaffNames.size(); i++) {
			FormListDto flDto = this.targetStaffNames.get(i);
			if (this.staffName.equals(flDto.getValue())) {
				this.staffNameIndex = i;
				break;
			}
		}

		// シフトパターン
		if (targetDto.getShiftPatternCd() != null) {
			this.shiftPattern = targetDto.getShiftPatternCd().toString();
			for (int i = 0; i < this.shiftPatternItems.size(); i++) {
				FormListDto flDto = this.shiftPatternItems.get(i);
				if (this.shiftPattern.equals(flDto.getValue())) {
					this.shiftPatternIndex = i;
					break;
				}
			}
		}

		// 日付指定/特定曜日設定
		this.daySetting = targetDto.getHuhDayWeekFlg();

		// 日付
		if (this.daySetting) {
			this.targetDay = GrDate.timestampToStr(targetDto.getHuhDay(), HmConst.FORMAT_YYYYMMDD);
		}

		// 設定期間
		this.daySettingDisable = false;
		if (!this.daySetting) {
			this.startMonth = GrDate.timestampToStr(targetDto.getHuhDay(), HmConst.FORMAT_YYYYMM);
			this.endMonth = GrDate.timestampToStr(targetDto.getHuhEndDay(), HmConst.FORMAT_YYYYMM);

			// 当日日付より設定が前の場合は更新不可にする
			Date dtNow = GrDate.getSysDate();
			String nowMonth = GrDate.dateToStr(dtNow, HmConst.FORMAT_YYYYMM);
			if(nowMonth.compareTo(this.startMonth) > 0) this.daySettingDisable = true;
		}

		// 曜日指定
		this.maisyu = targetDto.getHuhEveryWeekFlg();
		this.dai1 = targetDto.getHuhFirstWeekFlg();
		this.dai2 = targetDto.getHuhSecondWeekFlg();
		this.dai3 = targetDto.getHuhThirdWeekFlg();
		this.dai4 = targetDto.getHuhFourthWeekFlg();
		this.dai5 = targetDto.getHuhFifthWeekFlg();
		this.getsuyou = targetDto.getHuhWeekCd().equals("2");
		this.kayou = targetDto.getHuhWeekCd().equals("3");
		this.suiyou = targetDto.getHuhWeekCd().equals("4");
		this.mokuyou = targetDto.getHuhWeekCd().equals("5");
		this.kinyou = targetDto.getHuhWeekCd().equals("6");
		this.doyou = targetDto.getHuhWeekCd().equals("7");
		this.nichiyou = targetDto.getHuhWeekCd().equals("1");

		// 出退勤時間
		this.workStartHour = getHourString(targetDto.getHuhWorkStartTime());
		this.workStartTime = getMinuteString(targetDto.getHuhWorkStartTime());
		this.workEndHour = getHourString(targetDto.getHuhWorkEndTime());
		this.workEndTime = getMinuteString(targetDto.getHuhWorkEndTime());

		// 休憩時間
		this.restStartHour = getHourString(targetDto.getHuhRestStartTime());
		this.restStartTime = getMinuteString(targetDto.getHuhRestStartTime());
		this.restEndHour = getHourString(targetDto.getHuhRestEndTime());
		this.restEndTime = getMinuteString(targetDto.getHuhRestEndTime());

		// 折衝・その他時間
		this.otherStartHour = getHourString(targetDto.getHuhOtherStartTime());
		this.otherStartTime = getMinuteString(targetDto.getHuhOtherStartTime());
		this.otherEndHour = getHourString(targetDto.getHuhOtherEndTime());
		this.otherEndTime = getMinuteString(targetDto.getHuhOtherEndTime());

		// 予約不可時間１
		this.yoyakuEnable1 = targetDto.getHuhReservationImpossibleFirstFlg();
		this.yoyakuHukaStartHour1 = getHourString(targetDto.getHuhReservationImpossibleFirstStartTime());
		this.yoyakuHukaStartTime1 = getMinuteString(targetDto.getHuhReservationImpossibleFirstStartTime());
		this.yoyakuHukaEndHour1 = getHourString(targetDto.getHuhReservationImpossibleFirstEndTime());
		this.yoyakuHukaEndTime1 = getMinuteString(targetDto.getHuhReservationImpossibleFirstEndTime());

		// 予約不可時間２
		this.yoyakuEnable2 = targetDto.getHuhReservationImpossibleSecondFlg();
		this.yoyakuHukaStartHour2 = getHourString(targetDto.getHuhReservationImpossibleSecondStartTime());
		this.yoyakuHukaStartTime2 = getMinuteString(targetDto.getHuhReservationImpossibleSecondStartTime());
		this.yoyakuHukaEndHour2 = getHourString(targetDto.getHuhReservationImpossibleSecondEndTime());
		this.yoyakuHukaEndTime2 = getMinuteString(targetDto.getHuhReservationImpossibleSecondEndTime());

		this.initFlg= false;
		return null;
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

	/**
	 * 勤怠管理が登録されているか判断する
	 * @return
	 */
	public boolean isHaUserAttendanceEnable()
	{
		return this.hmmaCommonLogic.isOwn(this.getHansokuUserDto().getCompanyCd() , HmConst.SERVICE_CAT_CD_HA_USER_ATTENDANCE_CNT);
	}

	/**
	 * start～endの中で、最初にシフトが発生する日を返す。
	 * @param start 開始
	 * @param end 終了
	 * @param everyWeekFlg 毎週フラグ
	 * @param firstWeekFlg 第１週フラグ
	 * @param secondWeekFlg 第２週フラグ
	 * @param thirdWeekFlg 第３週フラグ
	 * @param fourthWeekFlg 第４週フラグ
	 * @param fifthWeekFlg 第５週フラグ
	 * @param weekCd // 週コード
	 * @return 最初にシフトが発生する日（存在しない場合はnull）
	 */
	private Timestamp getFirstActiveDate(
			Timestamp start,
			Timestamp end,
			boolean everyWeekFlg,
			boolean firstWeekFlg,
			boolean secondWeekFlg,
			boolean thirdWeekFlg,
			boolean fourthWeekFlg,
			boolean fifthWeekFlg,
			int weekCd) {

		Calendar cl = GrDate.cnvTimestamp2Calendar(start);

		List<Integer> activeDayOfWeekInMonth = new ArrayList<Integer>();
		if (everyWeekFlg || firstWeekFlg) activeDayOfWeekInMonth.add(1);
		if (everyWeekFlg || secondWeekFlg) activeDayOfWeekInMonth.add(2);
		if (everyWeekFlg || thirdWeekFlg) activeDayOfWeekInMonth.add(3);
		if (everyWeekFlg || fourthWeekFlg) activeDayOfWeekInMonth.add(4);
		if (everyWeekFlg || fifthWeekFlg) activeDayOfWeekInMonth.add(5);

		while (end == null || GrDate.calendarToTimestamp(cl).before(end)) {
			if (activeDayOfWeekInMonth.contains(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH))) {
				if (cl.get(Calendar.DAY_OF_WEEK) == weekCd) {
					return GrDate.calendarToTimestamp(cl);
				}
			}
			cl.add(Calendar.DATE, 1);
		}
		if(GrDate.calendarToTimestamp(cl).equals(end)){
			if (activeDayOfWeekInMonth.contains(cl.getActualMaximum(Calendar.DAY_OF_WEEK_IN_MONTH))) {
				if (cl.get(Calendar.DAY_OF_WEEK) == weekCd) {
					return GrDate.calendarToTimestamp(cl);
				}
			}
		}

		return null;
	}
}

