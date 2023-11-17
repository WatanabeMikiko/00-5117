package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 店員休日時間
 * @author t.yasojima
 *
 */
@Bean(table="ha_user_holiday_time")
public class HaUserHolidayTimeDto implements Serializable, Cloneable {



	/**
	 *
	 */
	private static final long serialVersionUID = -6979363644215511058L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * オフィスコード
	 */
	private Integer huhOfficeCd;

	/**
	 *  販促ユーザID
	 */
	private String huhUserId;
	/**
	 *  休日区分
	 */
	private Boolean huhHolidayFlg;
	/**
	 *  日付区分
	 */
	private Boolean huhDayWeekFlg;
	/**
	 *  日付
	 */
	private Timestamp huhDay;
	/**
	 *  毎週フラグ
	 */
	private Boolean huhEveryWeekFlg;
	/**
	 *  第1フラグ
	 */
	private Boolean huhFirstWeekFlg;
	/**
	 *  第2フラグ
	 */
	private Boolean huhSecondWeekFlg;
	/**
	 *  第3フラグ
	 */
	private Boolean huhThirdWeekFlg;
	/**
	 *  第4フラグ
	 */
	private Boolean huhFourthWeekFlg;
	/**
	 *  第5フラグ
	 */
	private Boolean huhFifthWeekFlg;
	/**
	 *  曜日コード(日曜:1～土曜:7）
	 */
	private String huhWeekCd;
	/**
	 *  出勤時間
	 */
	private Timestamp huhWorkStartTime;
	/**
	 *  退勤時間
	 */
	private Timestamp huhWorkEndTime;

	/**
	 *  休憩開始時間
	 */
	private Timestamp huhRestStartTime;

	/**
	 * 休憩開始時間 翌日フラグ
	 */
	private Boolean huhRestStartTimeNextDayFlg;

	/**
	 *  休憩開始時間
	 */
	private Timestamp huhRestEndTime;

	/**
	 * 休憩開始時間 翌日フラグ
	 */
	private Boolean huhRestEndTimeNextDayFlg;

	/**
	 *  折衝・その他開始時間
	 */
	private Timestamp huhOtherStartTime;

	/**
	 * 休憩開始時間 翌日フラグ
	 */
	private Boolean huhOtherStartTimeNextDayFlg;

	/**
	 *  折衝・その他開始時間
	 */
	private Timestamp huhOtherEndTime;

	/**
	 * 休憩開始時間 翌日フラグ
	 */
	private Boolean huhOtherEndTimeNextDayFlg;

	/**
	 *  予約不可1フラグ
	 */
	private Boolean huhReservationImpossibleFirstFlg;
	/**
	 *  予約不可1開始時間
	 */
	private Timestamp huhReservationImpossibleFirstStartTime;
	/**
	 *  予約不可1終了時間
	 */
	private Timestamp huhReservationImpossibleFirstEndTime;
	/**
	 *  予約不可2フラグ
	 */
	private Boolean huhReservationImpossibleSecondFlg;
	/**
	 *  予約不可2開始時間
	 */
	private Timestamp huhReservationImpossibleSecondStartTime;
	/**
	 *  予約不可2終了時間
	 */
	private Timestamp huhReservationImpossibleSecondEndTime;
	/**
	 *  登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日付
	 */
	private Timestamp regDate;
	/**
	 *  更新ユーザ
	 */
	private String updUser;
	/**
	 *  更新日付
	 */
	private Timestamp updDate;
	/**
	 *  同期日時
	 */
	private Timestamp syncKeyDate;
	/**
	 *  同期区分（同期済:0、要インサート:1、要アップデート:2、同期処理:3）
	 */
	private String syncKbn;
	/**
	 *  シフトパターンコード
	 */
	private Integer shiftPatternCd;
	/**
	 *  シフトパターン名
	 */
	private String shiftPatternNm;
	/**
	 *  背景色カラーコード
	 */
	private String backgroundColorCd;
	/**
	 *  文字色カラーコード
	 */
	private String colorCd;

	/**
	 * hoverカラーコード
	 */
	private String hoverColorCd;

	/**
	 * 終了日
	 */
	private Timestamp huhEndDay;

	/**
	 * 営業日
	 */
	private Date openDate;
	/**
	 * 営業開始時間
	 */
	private Time huhWorkStartTimeIn;
	/**
	 * 営業終了時間
	 */
	private Time huhWorkEndTimeIn;

	/**
	 *  スタッフ名
	 */
	public String staffName;

	/**
	 *  スタッフ名フリガナ
	 */
	public String staffNameFurigana;

	/**
	 *  スタッフID
	 */
	public String staffId;

	/**
	 * シフトパターン一覧リスト
	 */
	private List<ShiftPatternDto> shiftPatternAddItems;

	/**
	 * シフトパターン
	 */
	private String shiftPattern;

	/*
	 * 基本的に今後の時間入力はtimepickerを使うため時分の個別入力は新たに使わない
	 */

	/**
	 * 出勤時刻（時）
	 */
	@Deprecated
	private String work_start_time_hour;

	/**
	 * 出勤時刻（分）
	 */
	@Deprecated
	private String work_start_time_minute;
	/**
	 * 退勤時刻（時）
	 */
	@Deprecated
	private String work_end_time_hour;

	/**
	 * 退勤時刻（分）
	 */
	@Deprecated
	private String work_end_time_minute;

	/**
	 * 休憩課開始時刻（時）
	 */
	@Deprecated
	private String rest_start_time_hour;

	/**
	 * 休憩開始時刻（分）
	 */
	@Deprecated
	private String rest_start_time_minute;

	/**
	 * 休憩終了時刻（時）
	 */
	@Deprecated
	private String rest_end_time_hour;

	/**
	 * 休憩終了時刻（分）
	 */
	@Deprecated
	private String rest_end_time_minute;

	/**
	 * 折衝・その他開始時刻（時）
	 */
	@Deprecated
	private String other_start_time_hour;

	/**
	 * 折衝・その他開始時刻（分）
	 */
	@Deprecated
	private String other_start_time_minute;

	/**
	 * 折衝・その他終了時刻（時）
	 */
	@Deprecated
	private String other_end_time_hour;

	/**
	 * 折衝・その他終了時刻（分）
	 */
	@Deprecated
	private String other_end_time_minute;

	/**
	 * 予約不可開始時刻1（時）
	 */
	@Deprecated
	private String impossible_first_start_time_hour;

	/**
	 * 予約不可開始時刻1（分）
	 */
	@Deprecated
	private String impossible_first_start_time_minute;

	/**
	 * 予約不可終了時刻1（時）
	 */
	@Deprecated
	private String impossible_first_end_time_hour;

	/**
	 * 予約不可終了時刻1（分）
	 */
	@Deprecated
	private String impossible_first_end_time_minute;

	/**
	 * 予約不可開始時刻2（時）
	 */
	@Deprecated
	private String impossible_second_start_time_hour;

	/**
	 * 予約不可開始時刻2（分）
	 */
	@Deprecated
	private String impossible_second_start_time_minute;

	/**
	 * 予約不可終了時刻2（時）
	 */
	@Deprecated
	private String impossible_second_end_time_hour;

	/**
	 * 予約不可終了時刻2（分）
	 */
	@Deprecated
	private String impossible_second_end_time_minute;

	/**
	 * 日付指定シフトチェックフラグ
	 * true:登録済　false:未登録
	 */
	private boolean workDayFlg;

	/**
	 * 休日シフトフラグ
	 * true:登録済　false:未登録
	 */
	private boolean holiDayFlg;

	/**
	 * 特定曜日シフトフラグ
	 * true:登録済　false:未登録
	 */
	private boolean weekDayFlg;

	/**
	 * 編集(更新)フラグ
	 * true:済　false:未
	 */
	private boolean editFlg;

	private boolean holidayEnable;

	private boolean holidayDisable;

	/**
	 * huh Rest Start Time2
	 */
	private Timestamp huhRestStartTime2;

	/**
	 * huhRest StartTime2 nextDay Flag
	 */
	private boolean huhRestStartTime2nextDayFlag;

	/**
	 * huhRest EndTime2
	 */
	private Timestamp huhRestEndTime2;

	/**
	 * huhRest EndTime2 nextDay Flag
	 */
	private boolean huhRestEndTime2nextDayFlag;

	/**
	 * huh Rest StartTime3
	 */
    private Timestamp huhRestStartTime3;

    /**
     * huhRest StartTime3 nextDay Flag
     */
	private boolean huhRestStartTime3nextDayFlag;

	/**
	 * huhRest EndTime3
	 */
	private Timestamp huhRestEndTime3;

	/**
	 * huh RestEnd Time3 nextDay Flag
	 */
	private boolean huhRestEndTime3nextDayFlag;

	@Override
	public HaUserHolidayTimeDto clone() {

		HaUserHolidayTimeDto result = null;

		try {
			result = (HaUserHolidayTimeDto) super.clone();
        } catch (CloneNotSupportedException cnse) {
        	//
        }
        return result;
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}
	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}
	/**
	 * @return huhOfficeCd
	 */
	@Column("huh_office_cd")
	public Integer getHuhOfficeCd() {
		return huhOfficeCd;
	}
	/**
	 * @param huhOfficeCd セットする huhOfficeCd
	 */
	public void setHuhOfficeCd(Integer huhOfficeCd) {
		this.huhOfficeCd = huhOfficeCd;
	}
	/**
	 * @return huhUserId
	 */
	@Column("huh_user_id")
	public String getHuhUserId() {
		return huhUserId;
	}
	/**
	 * @param huhUserId セットする huhUserId
	 */
	public void setHuhUserId(String huhUserId) {
		this.huhUserId = huhUserId;
	}
	/**
	 * @return huhHolidayFlg
	 */
	@Column("huh_holiday_flg")
	public Boolean getHuhHolidayFlg() {
		return huhHolidayFlg;
	}
	/**
	 * @param huhHolidayFlg セットする huhHolidayFlg
	 */
	public void setHuhHolidayFlg(Boolean huhHolidayFlg) {
		this.huhHolidayFlg = huhHolidayFlg;
	}
	/**
	 * @return huhDayWeekFlg
	 */
	@Column("huh_day_week_flg")
	public Boolean getHuhDayWeekFlg() {
		return huhDayWeekFlg;
	}
	/**
	 * @param huhDayWeekFlg セットする huhDayWeekFlg
	 */
	public void setHuhDayWeekFlg(Boolean huhDayWeekFlg) {
		this.huhDayWeekFlg = huhDayWeekFlg;
	}
	/**
	 * @return huhDay
	 */
	@Column("huh_day")
	public Timestamp getHuhDay() {
		return huhDay;
	}
	/**
	 * @param huhDay セットする huhDay
	 */
	public void setHuhDay(Timestamp huhDay) {
		this.huhDay = huhDay;
	}
	/**
	 * @return huhEveryWeekFlg
	 */
	@Column("huh_every_week_flg")
	public Boolean getHuhEveryWeekFlg() {
		return huhEveryWeekFlg;
	}
	/**
	 * @param huhEveryWeekFlg セットする huhEveryWeekFlg
	 */
	public void setHuhEveryWeekFlg(Boolean huhEveryWeekFlg) {
		this.huhEveryWeekFlg = huhEveryWeekFlg;
	}
	/**
	 * @return huhFirstWeekFlg
	 */
	@Column("huh_first_week_flg")
	public Boolean getHuhFirstWeekFlg() {
		return huhFirstWeekFlg;
	}
	/**
	 * @param huhFirstWeekFlg セットする huhFirstWeekFlg
	 */
	public void setHuhFirstWeekFlg(Boolean huhFirstWeekFlg) {
		this.huhFirstWeekFlg = huhFirstWeekFlg;
	}
	/**
	 * @return huhSecondWeekFlg
	 */
	@Column("huh_second_week_flg")
	public Boolean getHuhSecondWeekFlg() {
		return huhSecondWeekFlg;
	}
	/**
	 * @param huhSecondWeekFlg セットする huhSecondWeekFlg
	 */
	public void setHuhSecondWeekFlg(Boolean huhSecondWeekFlg) {
		this.huhSecondWeekFlg = huhSecondWeekFlg;
	}
	/**
	 * @return huhThirdWeekFlg
	 */
	@Column("huh_third_week_flg")
	public Boolean getHuhThirdWeekFlg() {
		return huhThirdWeekFlg;
	}
	/**
	 * @param huhThirdWeekFlg セットする huhThirdWeekFlg
	 */
	public void setHuhThirdWeekFlg(Boolean huhThirdWeekFlg) {
		this.huhThirdWeekFlg = huhThirdWeekFlg;
	}
	/**
	 * @return huhFourthWeekFlg
	 */
	@Column("huh_fourth_week_flg")
	public Boolean getHuhFourthWeekFlg() {
		return huhFourthWeekFlg;
	}
	/**
	 * @param huhFourthWeekFlg セットする huhFourthWeekFlg
	 */
	public void setHuhFourthWeekFlg(Boolean huhFourthWeekFlg) {
		this.huhFourthWeekFlg = huhFourthWeekFlg;
	}
	/**
	 * @return huhFifthWeekFlg
	 */
	@Column("huh_fifth_week_flg")
	public Boolean getHuhFifthWeekFlg() {
		return huhFifthWeekFlg;
	}
	/**
	 * @param huhFifthWeekFlg セットする huhFifthWeekFlg
	 */
	public void setHuhFifthWeekFlg(Boolean huhFifthWeekFlg) {
		this.huhFifthWeekFlg = huhFifthWeekFlg;
	}
	/**
	 * @return huhWeekCd
	 */
	@Column("huh_week_cd")
	public String getHuhWeekCd() {
		return huhWeekCd;
	}
	/**
	 * @param huhWeekCd セットする huhWeekCd
	 */
	public void setHuhWeekCd(String huhWeekCd) {
		this.huhWeekCd = huhWeekCd;
	}
	/**
	 * @return huhWorkStartTime
	 */
	@Column("huh_work_start_time")
	public Timestamp getHuhWorkStartTime() {
		return huhWorkStartTime;
	}
	/**
	 * @param huhWorkStartTime セットする huhWorkStartTime
	 */
	public void setHuhWorkStartTime(Timestamp huhWorkStartTime) {
		this.huhWorkStartTime = huhWorkStartTime;
	}
	/**
	 * @return huhWorkEndTime
	 */
	@Column("huh_work_end_time")
	public Timestamp getHuhWorkEndTime() {
		return huhWorkEndTime;
	}
	/**
	 * @param huhWorkEndTime セットする huhWorkEndTime
	 */
	public void setHuhWorkEndTime(Timestamp huhWorkEndTime) {
		this.huhWorkEndTime = huhWorkEndTime;
	}
	/**
	 * @return huhReservationImpossibleFirstFlg
	 */
	@Column("huh_reservation_impossible_first_flg")
	public Boolean getHuhReservationImpossibleFirstFlg() {
		return huhReservationImpossibleFirstFlg;
	}
	/**
	 * @param huhReservationImpossibleFirstFlg セットする huhReservationImpossibleFirstFlg
	 */
	public void setHuhReservationImpossibleFirstFlg(
			Boolean huhReservationImpossibleFirstFlg) {
		this.huhReservationImpossibleFirstFlg = huhReservationImpossibleFirstFlg;
	}
	/**
	 * @return huhReservationImpossibleFirstStartTime
	 */
	@Column("huh_reservation_impossible_first_start_time")
	public Timestamp getHuhReservationImpossibleFirstStartTime() {
		return huhReservationImpossibleFirstStartTime;
	}
	/**
	 * @param huhReservationImpossibleFirstStartTime セットする huhReservationImpossibleFirstStartTime
	 */
	public void setHuhReservationImpossibleFirstStartTime(
			Timestamp huhReservationImpossibleFirstStartTime) {
		this.huhReservationImpossibleFirstStartTime = huhReservationImpossibleFirstStartTime;
	}
	/**
	 * @return huhReservationImpossibleFirstEndTime
	 */
	@Column("huh_reservation_impossible_first_end_time")
	public Timestamp getHuhReservationImpossibleFirstEndTime() {
		return huhReservationImpossibleFirstEndTime;
	}
	/**
	 * @param huhReservationImpossibleFirstEndTime セットする huhReservationImpossibleFirstEndTime
	 */
	public void setHuhReservationImpossibleFirstEndTime(
			Timestamp huhReservationImpossibleFirstEndTime) {
		this.huhReservationImpossibleFirstEndTime = huhReservationImpossibleFirstEndTime;
	}
	/**
	 * @return huhReservationImpossibleSecondFlg
	 */
	@Column("huh_reservation_impossible_second_flg")
	public Boolean getHuhReservationImpossibleSecondFlg() {
		return huhReservationImpossibleSecondFlg;
	}
	/**
	 * @param huhReservationImpossibleSecondFlg セットする huhReservationImpossibleSecondFlg
	 */
	public void setHuhReservationImpossibleSecondFlg(
			Boolean huhReservationImpossibleSecondFlg) {
		this.huhReservationImpossibleSecondFlg = huhReservationImpossibleSecondFlg;
	}
	/**
	 * @return huhReservationImpossibleSecondStartTime
	 */
	@Column("huh_reservation_impossible_second_start_time")
	public Timestamp getHuhReservationImpossibleSecondStartTime() {
		return huhReservationImpossibleSecondStartTime;
	}
	/**
	 * @param huhReservationImpossibleSecondStartTime セットする huhReservationImpossibleSecondStartTime
	 */
	public void setHuhReservationImpossibleSecondStartTime(
			Timestamp huhReservationImpossibleSecondStartTime) {
		this.huhReservationImpossibleSecondStartTime = huhReservationImpossibleSecondStartTime;
	}
	/**
	 * @return huhReservationImpossibleSecondEndTime
	 */
	@Column("huh_reservation_impossible_second_end_time")
	public Timestamp getHuhReservationImpossibleSecondEndTime() {
		return huhReservationImpossibleSecondEndTime;
	}
	/**
	 * @param huhReservationImpossibleSecondEndTime セットする huhReservationImpossibleSecondEndTime
	 */
	public void setHuhReservationImpossibleSecondEndTime(
			Timestamp huhReservationImpossibleSecondEndTime) {
		this.huhReservationImpossibleSecondEndTime = huhReservationImpossibleSecondEndTime;
	}
	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}
	/**
	 * @param reqUser セットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}
	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}
	/**
	 * @param regDate セットする regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}
	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}
	/**
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}
	/**
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}
	/**
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}
	/**
	 * @return syncKeyDate
	 */
	@Column("sync_key_date")
	public Timestamp getSyncKeyDate() {
		return syncKeyDate;
	}
	/**
	 * @param syncKeyDate セットする syncKeyDate
	 */
	public void setSyncKeyDate(Timestamp syncKeyDate) {
		this.syncKeyDate = syncKeyDate;
	}
	/**
	 * @return syncKbn
	 */
	@Column("sync_kbn")
	public String getSyncKbn() {
		return syncKbn;
	}
	/**
	 * @param syncKbn セットする syncKbn
	 */
	public void setSyncKbn(String syncKbn) {
		this.syncKbn = syncKbn;
	}
	/**
	 * @param huhRestStartTime セットする huhRestStartTime
	 */
	public void setHuhRestStartTime(Timestamp huhRestStartTime) {
		this.huhRestStartTime = huhRestStartTime;
	}
	/**
	 * @return huhRestStartTime
	 */
	@Column("huh_rest_start_time")
	public Timestamp getHuhRestStartTime() {
		return huhRestStartTime;
	}
	/**
	 * @param huhRestStartTimeNextDayFlg セットする huhRestStartTimeNextDayFlg
	 */
	public void setHuhRestStartTimeNextDayFlg(Boolean huhRestStartTimeNextDayFlg) {
		this.huhRestStartTimeNextDayFlg = huhRestStartTimeNextDayFlg;
	}
	/**
	 * @return huhRestStartTimeNextDayFlg
	 */
	@Column("huh_rest_start_time_next_day_flg")
	public Boolean getHuhRestStartTimeNextDayFlg() {
		return huhRestStartTimeNextDayFlg;
	}
	/**
	 * @param huhRestEndTime セットする huhRestEndTime
	 */
	public void setHuhRestEndTime(Timestamp huhRestEndTime) {
		this.huhRestEndTime = huhRestEndTime;
	}
	/**
	 * @return huhRestEndTime
	 */
	@Column("huh_rest_end_time")
	public Timestamp getHuhRestEndTime() {
		return huhRestEndTime;
	}
	/**
	 * @param huhRestEndTimeNextDayFlg セットする huhRestEndTimeNextDayFlg
	 */
	public void setHuhRestEndTimeNextDayFlg(Boolean huhRestEndTimeNextDayFlg) {
		this.huhRestEndTimeNextDayFlg = huhRestEndTimeNextDayFlg;
	}
	/**
	 * @return huhRestEndTimeNextDayFlg
	 */
	@Column("huh_rest_end_time_next_day_flg")
	public Boolean getHuhRestEndTimeNextDayFlg() {
		return huhRestEndTimeNextDayFlg;
	}
	/**
	 * @param huhOtherStartTime セットする huhOtherStartTime
	 */
	public void setHuhOtherStartTime(Timestamp huhOtherStartTime) {
		this.huhOtherStartTime = huhOtherStartTime;
	}
	/**
	 * @return huhOtherStartTime
	 */
	@Column("huh_other_start_time")
	public Timestamp getHuhOtherStartTime() {
		return huhOtherStartTime;
	}
	/**
	 * @param huhOtherStartTimeNextDayFlg セットする huhOtherStartTimeNextDayFlg
	 */
	public void setHuhOtherStartTimeNextDayFlg(
			Boolean huhOtherStartTimeNextDayFlg) {
		this.huhOtherStartTimeNextDayFlg = huhOtherStartTimeNextDayFlg;
	}
	/**
	 * @return huhOtherStartTimeNextDayFlg
	 */
	@Column("huh_other_start_time_next_day_flg")
	public Boolean getHuhOtherStartTimeNextDayFlg() {
		return huhOtherStartTimeNextDayFlg;
	}
	/**
	 * @param huhOtherEndTime セットする huhOtherEndTime
	 */
	public void setHuhOtherEndTime(Timestamp huhOtherEndTime) {
		this.huhOtherEndTime = huhOtherEndTime;
	}
	/**
	 * @return huhOtherEndTime
	 */
	@Column("huh_other_end_time")
	public Timestamp getHuhOtherEndTime() {
		return huhOtherEndTime;
	}
	/**
	 * @param huhOtherEndTimeNextDayFlg セットする huhOtherEndTimeNextDayFlg
	 */
	public void setHuhOtherEndTimeNextDayFlg(Boolean huhOtherEndTimeNextDayFlg) {
		this.huhOtherEndTimeNextDayFlg = huhOtherEndTimeNextDayFlg;
	}
	/**
	 * @return huhOtherEndTimeNextDayFlg
	 */
	@Column("huh_other_end_time_next_day_flg")
	public Boolean getHuhOtherEndTimeNextDayFlg() {
		return huhOtherEndTimeNextDayFlg;
	}
	/**
	 * @return shiftPatternCd
	 */
	@Column("shift_pattern_cd")
	public Integer getShiftPatternCd() {
		return shiftPatternCd;
	}
	/**
	 * @param shiftPatternCd セットする shiftPatternCd
	 */
	public void setShiftPatternCd(Integer shiftPatternCd) {
		this.shiftPatternCd = shiftPatternCd;
	}
	/**
	 * @return shiftPatternNm
	 */
	@Column("shift_pattern_nm")
	public String getShiftPatternNm() {
		return shiftPatternNm;
	}
	/**
	 * @param shiftPatternNm セットする shiftPatternNm
	 */
	public void setShiftPatternNm(String shiftPatternNm) {
		this.shiftPatternNm = shiftPatternNm;
	}
	/**
	 * @return backgroundColorCd
	 */
	@Column("background_color_cd")
	public String getBackgroundColorCd() {
		return backgroundColorCd;
	}
	/**
	 * @param backgroundColorCd セットする backgroundColorCd
	 */
	public void setBackgroundColorCd(String backgroundColorCd) {
		this.backgroundColorCd = backgroundColorCd;
	}
	/**
	 * @return colorCd
	 */
	@Column("color_cd")
	public String getColorCd() {
		return colorCd;
	}
	/**
	 * @param backgroundColorCd セットする backgroundColorCd
	 */
	public void setColorCd(String colorCd) {
		this.colorCd = colorCd;
	}
	/**
	 * @return hoverColorCd
	 */
	@Column("hover_color_cd")
	public String getHoverColorCd() {
		return hoverColorCd;
	}
	/**
	 * @param hoverColorCd セットする hoverColorCd
	 */
	public void setHoverColorCd(String hoverColorCd) {
		this.hoverColorCd = hoverColorCd;
	}
	/**
	 * @return huhEndDay
	 */
	@Column("huh_end_day")
	public Timestamp getHuhEndDay() {
		return huhEndDay;
	}
	/**
	 * @param huhEndDay セットする huhEndDay
	 */
	public void setHuhEndDay(Timestamp huhEndDay) {
		this.huhEndDay = huhEndDay;
	}

	/**
	 * @return openDate
	 */
	public Date getOpenDate() {
		return openDate;
	}

	/**
	 * @param openDate セットする openDate
	 */
	public void setOpenDate(Date openDate) {
		this.openDate = openDate;
	}

	/**
	 * @return huhWorkStartTimeIn
	 */
	public Time getHuhWorkStartTimeIn() {
		return huhWorkStartTimeIn;
	}

	/**
	 * @param huhWorkStartTimeIn セットする huhWorkStartTimeIn
	 */
	public void setHuhWorkStartTimeIn(Time huhWorkStartTimeIn) {
		this.huhWorkStartTimeIn = huhWorkStartTimeIn;
	}

	/**
	 * @return huhWorkEndTimeIn
	 */
	public Time getHuhWorkEndTimeIn() {
		return huhWorkEndTimeIn;
	}

	/**
	 * @param huhWorkEndTimeIn セットする huhWorkEndTimeIn
	 */
	public void setHuhWorkEndTimeIn(Time huhWorkEndTimeIn) {
		this.huhWorkEndTimeIn = huhWorkEndTimeIn;
	}

	/**
	 * @return staffName
	 */
	public String getStaffName() {
		return staffName;
	}
	/**
	 * @param staffName セットする staffName
	 */
	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}

	/**
	 * @return staffId
	 */
	public String getStaffId() {
		return staffId;
	}
	/**
	 * @param staffId セットする staffId
	 */
	public void setStaffId(String staffId) {
		this.staffId = staffId;
	}

	/**
	 * @return shiftPatternAddItems
	 */
	public List<ShiftPatternDto> getShiftPatternAddItems() {
		return shiftPatternAddItems;
	}
	/**
	 * @param shiftPatternAddItems セットする shiftPatternAddItems
	 */
	public void setShiftPatternAddItems(
			List<ShiftPatternDto> shiftPatternAddItems) {
		this.shiftPatternAddItems = shiftPatternAddItems;
	}

	/**
	 * @return shiftPattern
	 */
	public String getShiftPattern() {
		return shiftPattern;
	}
	/**
	 * @param shiftPattern セットする shiftPattern
	 */
	public void setShiftPattern(String shiftPattern) {
		this.shiftPattern = shiftPattern;
	}

	/**
	 * @return work_start_time_hour
	 */
	@Deprecated
	public String getWork_start_time_hour() {
		return work_start_time_hour;
	}
	/**
	 * @param work_start_time_hour セットする work_start_time_hour
	 */
	@Deprecated
	public void setWork_start_time_hour(String work_start_time_hour) {
		this.work_start_time_hour = work_start_time_hour;
	}

	/**
	 * @return work_start_time_minute
	 */
	@Deprecated
	public String getWork_start_time_minute() {
		return work_start_time_minute;
	}
	/**
	 * @param work_start_time_minute セットする work_start_time_minute
	 */
	@Deprecated
	public void setWork_start_time_minute(String work_start_time_minute) {
		this.work_start_time_minute = work_start_time_minute;
	}

	/**
	 * @return work_end_time_hour
	 */
	@Deprecated
	public String getWork_end_time_hour() {
		return work_end_time_hour;
	}
	/**
	 * @param work_end_time_hour セットする work_end_time_hour
	 */
	@Deprecated
	public void setWork_end_time_hour(String work_end_time_hour) {
		this.work_end_time_hour = work_end_time_hour;
	}

	/**
	 * @return work_end_time_minute
	 */
	@Deprecated
	public String getWork_end_time_minute() {
		return work_end_time_minute;
	}
	/**
	 * @param work_end_time_minute セットする work_end_time_minute
	 */
	@Deprecated
	public void setWork_end_time_minute(String work_end_time_minute) {
		this.work_end_time_minute = work_end_time_minute;
	}

	/**
	 * @return rest_start_time_hour
	 */
	@Deprecated
	public String getRest_start_time_hour() {
		return rest_start_time_hour;
	}
	/**
	 * @param rest_start_time_hour セットする rest_start_time_hour
	 */
	@Deprecated
	public void setRest_start_time_hour(String rest_start_time_hour) {
		this.rest_start_time_hour = rest_start_time_hour;
	}

	/**
	 * @return rest_start_time_minute
	 */
	@Deprecated
	public String getRest_start_time_minute() {
		return rest_start_time_minute;
	}
	/**
	 * @param rest_start_time_minute セットする rest_start_time_minute
	 */
	@Deprecated
	public void setRest_start_time_minute(String rest_start_time_minute) {
		this.rest_start_time_minute = rest_start_time_minute;
	}

	/**
	 * @return rest_end_time_hour
	 */
	@Deprecated
	public String getRest_end_time_hour() {
		return rest_end_time_hour;
	}
	/**
	 * @param rest_end_time_hour セットする rest_end_time_hour
	 */
	@Deprecated
	public void setRest_end_time_hour(String rest_end_time_hour) {
		this.rest_end_time_hour = rest_end_time_hour;
	}

	/**
	 * @return rest_end_time_minute
	 */
	@Deprecated
	public String getRest_end_time_minute() {
		return rest_end_time_minute;
	}
	/**
	 * @param rest_end_time_minute セットする rest_end_time_minute
	 */
	@Deprecated
	public void setRest_end_time_minute(String rest_end_time_minute) {
		this.rest_end_time_minute = rest_end_time_minute;
	}

	/**
	 * @return other_start_time_hour
	 */
	@Deprecated
	public String getOther_start_time_hour() {
		return other_start_time_hour;
	}
	/**
	 * @param other_start_time_hour セットする other_start_time_hour
	 */
	@Deprecated
	public void setOther_start_time_hour(String other_start_time_hour) {
		this.other_start_time_hour = other_start_time_hour;
	}

	/**
	 * @return other_start_time_minute
	 */
	@Deprecated
	public String getOther_start_time_minute() {
		return other_start_time_minute;
	}
	/**
	 * @param other_start_time_minute セットする other_start_time_minute
	 */
	@Deprecated
	public void setOther_start_time_minute(String other_start_time_minute) {
		this.other_start_time_minute = other_start_time_minute;
	}

	/**
	 * @return other_end_time_hour
	 */
	@Deprecated
	public String getOther_end_time_hour() {
		return other_end_time_hour;
	}
	/**
	 * @param other_end_time_hour セットする other_end_time_hour
	 */
	@Deprecated
	public void setOther_end_time_hour(String other_end_time_hour) {
		this.other_end_time_hour = other_end_time_hour;
	}

	/**
	 * @return other_end_time_minute
	 */
	@Deprecated
	public String getOther_end_time_minute() {
		return other_end_time_minute;
	}
	/**
	 * @param other_end_time_minute セットする other_end_time_minute
	 */
	@Deprecated
	public void setOther_end_time_minute(String other_end_time_minute) {
		this.other_end_time_minute = other_end_time_minute;
	}

	/**
	 * @return impossible_first_start_time_hour
	 */
	@Deprecated
	public String getImpossible_first_start_time_hour() {
		return impossible_first_start_time_hour;
	}
	/**
	 * @param impossible_first_start_time_hour セットする impossible_first_start_time_hour
	 */
	@Deprecated
	public void setImpossible_first_start_time_hour(
			String impossible_first_start_time_hour) {
		this.impossible_first_start_time_hour = impossible_first_start_time_hour;
	}

	/**
	 * @return impossible_first_start_time_minute
	 */
	@Deprecated
	public String getImpossible_first_start_time_minute() {
		return impossible_first_start_time_minute;
	}
	/**
	 * @param impossible_first_start_time_minute セットする impossible_first_start_time_minute
	 */
	@Deprecated
	public void setImpossible_first_start_time_minute(
			String impossible_first_start_time_minute) {
		this.impossible_first_start_time_minute = impossible_first_start_time_minute;
	}

	/**
	 * @return impossible_first_end_time_hour
	 */
	@Deprecated
	public String getImpossible_first_end_time_hour() {
		return impossible_first_end_time_hour;
	}
	/**
	 * @param impossible_first_end_time_hour セットする impossible_first_end_time_hour
	 */
	@Deprecated
	public void setImpossible_first_end_time_hour(
			String impossible_first_end_time_hour) {
		this.impossible_first_end_time_hour = impossible_first_end_time_hour;
	}

	/**
	 * @return impossible_first_end_time_minute
	 */
	@Deprecated
	public String getImpossible_first_end_time_minute() {
		return impossible_first_end_time_minute;
	}
	/**
	 * @param impossible_first_end_time_minute セットする impossible_first_end_time_minute
	 */
	@Deprecated
	public void setImpossible_first_end_time_minute(
			String impossible_first_end_time_minute) {
		this.impossible_first_end_time_minute = impossible_first_end_time_minute;
	}

	/**
	 * @return impossible_second_start_time_hour
	 */
	@Deprecated
	public String getImpossible_second_start_time_hour() {
		return impossible_second_start_time_hour;
	}
	/**
	 * @param impossible_second_start_time_hour セットする impossible_second_start_time_hour
	 */
	@Deprecated
	public void setImpossible_second_start_time_hour(
			String impossible_second_start_time_hour) {
		this.impossible_second_start_time_hour = impossible_second_start_time_hour;
	}

	/**
	 * @return impossible_second_start_time_minute
	 */
	@Deprecated
	public String getImpossible_second_start_time_minute() {
		return impossible_second_start_time_minute;
	}
	/**
	 * @param impossible_second_start_time_minute セットする impossible_second_start_time_minute
	 */
	@Deprecated
	public void setImpossible_second_start_time_minute(
			String impossible_second_start_time_minute) {
		this.impossible_second_start_time_minute = impossible_second_start_time_minute;
	}

	/**
	 * @return impossible_second_end_time_hour
	 */
	@Deprecated
	public String getImpossible_second_end_time_hour() {
		return impossible_second_end_time_hour;
	}
	/**
	 * @param impossible_second_end_time_hour セットする impossible_second_end_time_hour
	 */
	@Deprecated
	public void setImpossible_second_end_time_hour(
			String impossible_second_end_time_hour) {
		this.impossible_second_end_time_hour = impossible_second_end_time_hour;
	}

	/**
	 * @return impossible_second_end_time_minute
	 */
	@Deprecated
	public String getImpossible_second_end_time_minute() {
		return impossible_second_end_time_minute;
	}
	/**
	 * @param impossible_second_end_time_minute セットする impossible_second_end_time_minute
	 */
	@Deprecated
	public void setImpossible_second_end_time_minute(
			String impossible_second_end_time_minute) {
		this.impossible_second_end_time_minute = impossible_second_end_time_minute;
	}

	/**
	 * @return workDayFlg
	 */
	public boolean isWorkDayFlg() {
		return workDayFlg;
	}
	/**
	 * @param workDayFlg セットする workDayFlg
	 */
	public void setWorkDayFlg(boolean workDayFlg) {
		this.workDayFlg = workDayFlg;
	}

	/**
	 * @return holiDayFlg
	 */
	public boolean isHoliDayFlg() {
		return holiDayFlg;
	}
	/**
	 * @param holiDayFlg セットする holiDayFlg
	 */
	public void setHoliDayFlg(boolean holiDayFlg) {
		this.holiDayFlg = holiDayFlg;
	}

	/**
	 * @return weekDayFlg
	 */
	public boolean isWeekDayFlg() {
		return weekDayFlg;
	}
	/**
	 * @param weekDayFlg セットする weekDayFlg
	 */
	public void setWeekDayFlg(boolean weekDayFlg) {
		this.weekDayFlg = weekDayFlg;
	}

	/**
	 * @return editFlg
	 */
	public boolean isEditFlg() {
		return editFlg;
	}
	/**
	 * @param editFlg セットする editFlg
	 */
	public void setEditFlg(boolean editFlg) {
		this.editFlg = editFlg;
	}
	public boolean isHolidayEnable() {
		return holidayEnable;
	}
	public void setHolidayEnable(boolean holidayEnable) {
		this.holidayEnable = holidayEnable;
	}
	public boolean isHolidayDisable() {
		return holidayDisable;
	}
	public void setHolidayDisable(boolean holidayDisable) {
		this.holidayDisable = holidayDisable;
	}
	/**
	 * @return staffNameFurigana
	 */
	public String getStaffNameFurigana() {
		return staffNameFurigana;
	}
	/**
	 * @param staffNameFurigana セットする staffNameFurigana
	 */
	public void setStaffNameFurigana(String staffNameFurigana) {
		this.staffNameFurigana = staffNameFurigana;
	}

	@Column("huh_rest_start_time2")
	public Timestamp getHuhRestStartTime2() {
		return huhRestStartTime2;
	}

	public void setHuhRestStartTime2(Timestamp huhRestStartTime2) {
		this.huhRestStartTime2 = huhRestStartTime2;
	}

	@Column("huh_rest_start_time2_next_day_flg")
	public boolean isHuhRestStartTime2nextDayFlag() {
		return huhRestStartTime2nextDayFlag;
	}

	public void setHuhRestStartTime2nextDayFlag(boolean huhRestStartTime2nextDayFlag) {
		this.huhRestStartTime2nextDayFlag = huhRestStartTime2nextDayFlag;
	}

	@Column("huh_rest_end_time2")
	public Timestamp getHuhRestEndTime2() {
		return huhRestEndTime2;
	}

	public void setHuhRestEndTime2(Timestamp huhRestEndTime2) {
		this.huhRestEndTime2 = huhRestEndTime2;
	}

	@Column("huh_rest_end_time2_next_day_flg")
	public boolean isHuhRestEndTime2nextDayFlag() {
		return huhRestEndTime2nextDayFlag;
	}

	public void setHuhRestEndTime2nextDayFlag(boolean huhRestEndTime2nextDayFlag) {
		this.huhRestEndTime2nextDayFlag = huhRestEndTime2nextDayFlag;
	}

	@Column("huh_rest_start_time3")
	public Timestamp getHuhRestStartTime3() {
		return huhRestStartTime3;
	}

	public void setHuhRestStartTime3(Timestamp huhRestStartTime3) {
		this.huhRestStartTime3 = huhRestStartTime3;
	}

	@Column("huh_rest_start_time3_next_day_flg")
	public boolean isHuhRestStartTime3nextDayFlag() {
		return huhRestStartTime3nextDayFlag;
	}

	public void setHuhRestStartTime3nextDayFlag(boolean huhRestStartTime3nextDayFlag) {
		this.huhRestStartTime3nextDayFlag = huhRestStartTime3nextDayFlag;
	}

	@Column("huh_rest_end_time3")
	public Timestamp getHuhRestEndTime3() {
		return huhRestEndTime3;
	}

	public void setHuhRestEndTime3(Timestamp huhRestEndTime3) {
		this.huhRestEndTime3 = huhRestEndTime3;
	}

	@Column("huh_rest_end_time3_next_day_flg")
	public boolean isHuhRestEndTime3nextDayFlag() {
		return huhRestEndTime3nextDayFlag;
	}

	public void setHuhRestEndTime3nextDayFlag(boolean huhRestEndTime3nextDayFlag) {
		this.huhRestEndTime3nextDayFlag = huhRestEndTime3nextDayFlag;
	}


}
