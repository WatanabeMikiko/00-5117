package jp.co.groony.hm.web.hmma.hmma090;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

public class StaffCellDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -4799529978539095098L;

	/**
	 * 日付
	 */
	public String day;

	/**
	 * スタッフ名
	 */
	public String staffName;

	/**
	 * スタッフ名（フリガナ）
	 */
	public String staffNameFurigana;

	/**
	 * スタッフID(販促ユーザID)
	 */
	public String staffId;

	/**
	 * 定休日フラグ
	 */
	public Boolean teikyubi;

	/**
	 * 店休日フラグ
	 */
	public Boolean tenkyubi;

	/**
	 * 
	 */
	public boolean nonDataEnable;

	/**
	 * 
	 */
	public boolean nonDataDisable;

	/**
	 * 
	 */
	public boolean holidayEnable;

	/**
	 * 
	 */
	public boolean holidayDisable;

	/**
	 * 
	 */
	public boolean workEnable;

	/**
	 * 
	 */
	public boolean workDisable;

	/**
	 * 出勤時刻(勤怠管理有効時)
	 */
	public String workStartTime1;

	/**
	 * 退勤時刻(勤怠管理有効時)
	 */
	public String workEndTime1;

	/**
	 * 出勤時刻(勤怠管理無効時)
	 */
	public String workStartTime2;

	/**
	 * 退勤時刻(勤怠管理無効時)
	 */
	public String workEndTime2;

	/**
	 * 
	 */
	public Boolean reservation11;

	/**
	 * 予約不可時刻開始１(勤怠管理有効時)
	 */
	public String reserveImpossibleStartTime11;

	/**
	 * 予約不可時刻終了１(勤怠管理有効時)
	 */
	public String reserveImpossibleEndTime11;

	/**
	 * 
	 */
	public Boolean reservation12;

	/**
	 * 予約不可時刻開始２(勤怠管理有効時)
	 */
	public String reserveImpossibleStartTime12;

	/**
	 * 予約不可時刻終了２(勤怠管理有効時)
	 */
	public String reserveImpossibleEndTime12;

	/**
	 * 
	 */
	public Boolean reservation21;

	/**
	 * 予約不可時刻開始１(勤怠管理無効時)
	 */
	public String reserveImpossibleStartTime21;

	/**
	 * 予約不可時刻終了１(勤怠管理無効時)
	 */
	public String reserveImpossibleEndTime21;

	/**
	 * 
	 */
	public Boolean reservation22;

	/**
	 * 予約不可時刻開始２(勤怠管理無効時)
	 */
	public String reserveImpossibleStartTime22;

	/**
	 * 予約不可時刻終了２(勤怠管理無効時)
	 */
	public String reserveImpossibleEndTime22;

	/**
	 * 
	 */
	public String teikyuTenkyuLbl;

	/**
	 * 会社コード
	 */
	public Integer CompanyCd;

	/**
	 * 店舗コード
	 */
	public Integer officeCd;

	/**
	 * 曜日コード
	 */
	public String weekCd;

	/**
	 * 背景色コード
	 */
	public String backgroundColorCd;

	/**
	 * パターン色コード
	 */
	public String colorCd;

	/**
	 * パターン名
	 */
	public String shiftPatternNm;

	/**
	 *  hover色コード
	 */
	public String hoverColorCd;

	/**
	 * 休憩の有効有無
	 */
	public Boolean restEnable;

	/**
	 * 休憩開始時間
	 */
	public String restStartTime;

	/**
	 * 休憩開始時間 翌日フラグ
	 */
	public Boolean restStartTimeNextDayFlg;

	/**
	 * 休憩終了時間
	 */
	public String restEndTime;

	/**
	 * 休憩終了時間 翌日フラグ
	 */
	public Boolean restEndTimeNextDayFlg;

	/**
	 * 休憩開始時間(過去)
	 */
	public String restStartTimePest;

	/**
	 * 休憩開始時間 翌日フラグ (過去)
	 */
	public Boolean restStartTimeNextDayFlgPest;

	/**
	 * 休憩終了時間(過去)
	 */
	public String restEndTimePest;

	/**
	 * 休憩終了時間 翌日フラグ (過去)
	 */
	public Boolean restEndTimeNextDayFlgPest;

	/**
	 * 休憩2の有効有無
	 */
	public Boolean restEnable2;
	
	/**
	 * 休憩2開始時間
	 */
	public String restStartTime2;

	/**
	 * 休憩3開始時間 翌日フラグ
	 */
	public Boolean restStartTime2NextDayFlg;

	/**
	 * 休憩2終了時間
	 */
	public String restEndTime2;

	/**
	 * 休憩2終了時間 翌日フラグ
	 */
	public Boolean restEndTime2NextDayFlg;

	/**
	 * 休憩2開始時間(過去)
	 */
	public String restStartTime2Pest;

	/**
	 * 休憩2開始時間 翌日フラグ (過去)
	 */
	public Boolean restStartTime2NextDayFlgPest;

	/**
	 * 休憩2終了時間(過去)
	 */
	public String restEndTime2Pest;

	/**
	 * 休憩2終了時間 翌日フラグ (過去)
	 */
	public Boolean restEndTime2NextDayFlgPest;
	
	/**
	 * 休憩3の有効有無
	 */
	public Boolean restEnable3;
	
	/**
	 * 休憩3開始時間
	 */
	public String restStartTime3;

	/**
	 * 休憩3開始時間 翌日フラグ
	 */
	public Boolean restStartTime3NextDayFlg;

	/**
	 * 休憩3終了時間
	 */
	public String restEndTime3;

	/**
	 * 休憩3終了時間 翌日フラグ
	 */
	public Boolean restEndTime3NextDayFlg;

	/**
	 * 休憩3開始時間(過去)
	 */
	public String restStartTime3Pest;

	/**
	 * 休憩3開始時間 翌日フラグ (過去)
	 */
	public Boolean restStartTime3NextDayFlgPest;

	/**
	 * 休憩3終了時間(過去)
	 */
	public String restEndTime3Pest;

	/**
	 * 休憩3終了時間 翌日フラグ (過去)
	 */
	public Boolean restEndTime3NextDayFlgPest;

	// -------------- 以降 折衝・その他データ
	/**
	 * 折衝・その他の有効有無
	 */
	public Boolean otherEnable;

	/**
	 * 折衝・その他開始時間
	 */
	public String otherStartTime;

	/**
	 * 折衝・その他開始時間 翌日フラグ
	 */
	public Boolean otherStartTimeNextDayFlg;

	/**
	 * 折衝・その他終了時間
	 */
	public String otherEndTime;

	/**
	 * 折衝・その他終了時間 翌日フラグ
	 */
	public Boolean otherEndTimeNextDayFlg;

	/**
	 * 折衝・その他開始時間(過去)
	 */
	public String otherStartTimePest;

	/**
	 * 折衝・その他開始時間 翌日フラグ (過去)
	 */
	public Boolean otherStartTimeNextDayFlgPest;

	/**
	 * 折衝・その他終了時間(過去)
	 */
	public String otherEndTimePest;

	/**
	 * 折衝・その他終了時間 翌日フラグ (過去)
	 */
	public Boolean otherEndTimeNextDayFlgPest;

	/**
	 *  休日区分
	 */
	private boolean huhHolidayFlg;
	/**
	 *  日付区分
	 */
	private boolean huhDayWeekFlg;
	/**
	 *  日付
	 */
	private Timestamp huhDay;
	/**
	 *  毎週フラグ
	 */
	private boolean huhEveryWeekFlg;
	/**
	 *  第1フラグ
	 */
	private boolean huhFirstWeekFlg;
	/**
	 *  第2フラグ
	 */
	private boolean huhSecondWeekFlg;
	/**
	 *  第3フラグ
	 */
	private boolean huhThirdWeekFlg;
	/**
	 *  第4フラグ
	 */
	private boolean huhFourthWeekFlg;
	/**
	 *  第5フラグ
	 */
	private boolean huhFifthWeekFlg;
	/**
	 *  曜日コード(日曜:1～土曜:7）
	 */
	private String huhWeekCd;

	/**
	 * シフトパターン
	 */
	private String shiftPattern;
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
	 *  シフトパターンコード
	 */
	private Integer shiftPatternCd;

	/**
	 * 未シフトチェックフラグ
	 * true:チェック済　false:未チェック
	 */
	private boolean checkBoxFlg1;

	/**
	 * 休日シフトチェックフラグ
	 * true:チェック済　false:未チェック
	 */
	private boolean checkBoxFlg2;

	/**
	 * 済シフトチェックフラグ(シフトパターン有)
	 * true:チェック済　false:未チェック
	 */
	private boolean checkBoxFlg3;

	/**
	 * 済シフトチェックフラグ(シフトパターン無)
	 * true:チェック済　false:未チェック
	 */
	private boolean checkBoxFlg4;

	/**
	 * 日付指定シフトチェックフラグ
	 * true:登録済　false:未登録
	 */
	public boolean workDayFlg;

	/**
	 * 休日シフトフラグ
	 * true:登録済　false:未登録
	 */
	public boolean holiDayFlg;

	/**
	 * 特定曜日シフトフラグ
	 * true:登録済　false:未登録
	 */
	public boolean weekDayFlg;

	/**
	 * 編集(更新)フラグ
	 * true:済　false:未
	 */
	private boolean editFlg;

	public boolean isNonDataEnable() {
		return nonDataEnable;
	}
	public void setNonDataEnable(boolean nonDataEnable) {
		this.nonDataEnable = nonDataEnable;
	}
	public boolean isNonDataDisable() {
		return nonDataDisable;
	}
	public void setNonDataDisable(boolean nonDataDisable) {
		this.nonDataDisable = nonDataDisable;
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
	public boolean isWorkEnable() {
		return workEnable;
	}
	public void setWorkEnable(boolean workEnable) {
		this.workEnable = workEnable;
	}
	public boolean isWorkDisable() {
		return workDisable;
	}
	public void setWorkDisable(boolean workDisable) {
		this.workDisable = workDisable;
	}

	/**
	 * チケット履歴明細リスト
	 */
	private List<StaffCellDto> siftAddItems;

	public String getWorkStartTime1() {
		return workStartTime1;
	}
	public void setWorkStartTime1(String workStartTime1) {
		this.workStartTime1 = workStartTime1;
	}
	public String getWorkEndTime1() {
		return workEndTime1;
	}
	public void setWorkEndTime1(String workEndTime1) {
		this.workEndTime1 = workEndTime1;
	}
	public String getWorkStartTime2() {
		return workStartTime2;
	}
	public void setWorkStartTime2(String workStartTime2) {
		this.workStartTime2 = workStartTime2;
	}
	public String getWorkEndTime2() {
		return workEndTime2;
	}
	public void setWorkEndTime2(String workEndTime2) {
		this.workEndTime2 = workEndTime2;
	}
	public String getRestStartTime() {
		return restStartTime;
	}
	public void setRestStartTime(String restStartTime) {
		this.restStartTime = restStartTime;
	}
	public String getRestEndTime() {
		return restEndTime;
	}
	public void setRestEndTime(String restEndTime) {
		this.restEndTime = restEndTime;
	}
	public String getRestStartTime2() {
		return restStartTime2;
	}
	public void setRestStartTime2(String restStartTime2) {
		this.restStartTime2 = restStartTime2;
	}
	public String getRestEndTime2() {
		return restEndTime2;
	}
	public void setRestEndTime2(String restEndTime2) {
		this.restEndTime2 = restEndTime2;
	}
	public String getRestStartTime3() {
		return restStartTime3;
	}
	public void setRestStartTime3(String restStartTime3) {
		this.restStartTime3 = restStartTime3;
	}
	public String getRestEndTime3() {
		return restEndTime3;
	}
	public void setRestEndTime3(String restEndTime3) {
		this.restEndTime3 = restEndTime3;
	}
	public String getOtherStartTime() {
		return otherStartTime;
	}
	public void setOtherStartTime(String otherStartTime) {
		this.otherStartTime = otherStartTime;
	}
	public String getOtherEndTime() {
		return otherEndTime;
	}
	public void setOtherEndTime(String otherEndTime) {
		this.otherEndTime = otherEndTime;
	}
	public String getReserveImpossibleStartTime11() {
		return reserveImpossibleStartTime11;
	}
	public void setReserveImpossibleStartTime11(String reserveImpossibleStartTime11) {
		this.reserveImpossibleStartTime11 = reserveImpossibleStartTime11;
	}
	public String getReserveImpossibleEndTime11() {
		return reserveImpossibleEndTime11;
	}
	public void setReserveImpossibleEndTime11(String reserveImpossibleEndTime11) {
		this.reserveImpossibleEndTime11 = reserveImpossibleEndTime11;
	}
	public String getReserveImpossibleStartTime12() {
		return reserveImpossibleStartTime12;
	}
	public void setReserveImpossibleStartTime12(String reserveImpossibleStartTime12) {
		this.reserveImpossibleStartTime12 = reserveImpossibleStartTime12;
	}
	public String getReserveImpossibleEndTime12() {
		return reserveImpossibleEndTime12;
	}
	public void setReserveImpossibleEndTime12(String reserveImpossibleEndTime12) {
		this.reserveImpossibleEndTime12 = reserveImpossibleEndTime12;
	}
	public String getReserveImpossibleStartTime21() {
		return reserveImpossibleStartTime21;
	}
	public void setReserveImpossibleStartTime21(String reserveImpossibleStartTime21) {
		this.reserveImpossibleStartTime21 = reserveImpossibleStartTime21;
	}
	public String getReserveImpossibleEndTime21() {
		return reserveImpossibleEndTime21;
	}
	public void setReserveImpossibleEndTime21(String reserveImpossibleEndTime21) {
		this.reserveImpossibleEndTime21 = reserveImpossibleEndTime21;
	}
	public String getReserveImpossibleStartTime22() {
		return reserveImpossibleStartTime22;
	}
	public void setReserveImpossibleStartTime22(String reserveImpossibleStartTime22) {
		this.reserveImpossibleStartTime22 = reserveImpossibleStartTime22;
	}
	public String getReserveImpossibleEndTime22() {
		return reserveImpossibleEndTime22;
	}
	public void setReserveImpossibleEndTime22(String reserveImpossibleEndTime22) {
		this.reserveImpossibleEndTime22 = reserveImpossibleEndTime22;
	}

	/**
	 * シフト選択日
	 */
	public String targetDay;

	/**
	 * @return day
	 */
	public String getDay() {
		return day;
	}
	/**
	 * @param day セットする day
	 */
	public void setDay(String day) {
		this.day = day;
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


	public String getBackgroundColorCd() {
		return backgroundColorCd;
	}
	public void setBackgroundColorCd(String backgroundColorCd) {
		this.backgroundColorCd = backgroundColorCd;
	}
	public String getColorCd() {
		return colorCd;
	}
	public void setColorCd(String colorCd) {
		this.colorCd = colorCd;
	}
	public boolean isHuhHolidayFlg() {
		return huhHolidayFlg;
	}
	public void setHuhHolidayFlg(boolean huhHolidayFlg) {
		this.huhHolidayFlg = huhHolidayFlg;
	}
	public boolean isHuhDayWeekFlg() {
		return huhDayWeekFlg;
	}
	public void setHuhDayWeekFlg(boolean huhDayWeekFlg) {
		this.huhDayWeekFlg = huhDayWeekFlg;
	}
	public Timestamp getHuhDay() {
		return huhDay;
	}
	public void setHuhDay(Timestamp huhDay) {
		this.huhDay = huhDay;
	}
	public boolean isHuhFirstWeekFlg() {
		return huhFirstWeekFlg;
	}
	public void setHuhFirstWeekFlg(boolean huhFirstWeekFlg) {
		this.huhFirstWeekFlg = huhFirstWeekFlg;
	}
	public boolean isHuhSecondWeekFlg() {
		return huhSecondWeekFlg;
	}
	public void setHuhSecondWeekFlg(boolean huhSecondWeekFlg) {
		this.huhSecondWeekFlg = huhSecondWeekFlg;
	}
	public boolean isHuhThirdWeekFlg() {
		return huhThirdWeekFlg;
	}
	public void setHuhThirdWeekFlg(boolean huhThirdWeekFlg) {
		this.huhThirdWeekFlg = huhThirdWeekFlg;
	}
	public boolean isHuhFourthWeekFlg() {
		return huhFourthWeekFlg;
	}
	public void setHuhFourthWeekFlg(boolean huhFourthWeekFlg) {
		this.huhFourthWeekFlg = huhFourthWeekFlg;
	}
	public boolean isHuhFifthWeekFlg() {
		return huhFifthWeekFlg;
	}
	public void setHuhFifthWeekFlg(boolean huhFifthWeekFlg) {
		this.huhFifthWeekFlg = huhFifthWeekFlg;
	}
	public String getHuhWeekCd() {
		return huhWeekCd;
	}
	public void setHuhWeekCd(String huhWeekCd) {
		this.huhWeekCd = huhWeekCd;
	}
	public String getShiftPattern() {
		return shiftPattern;
	}
	public void setShiftPattern(String shiftPattern) {
		this.shiftPattern = shiftPattern;
	}
	public String getRegUser() {
		return regUser;
	}
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}
	public Timestamp getRegDate() {
		return regDate;
	}
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}
	public String getUpdUser() {
		return updUser;
	}
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}
	public Timestamp getUpdDate() {
		return updDate;
	}
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}
	public Integer getShiftPatternCd() {
		return shiftPatternCd;
	}
	public void setShiftPatternCd(Integer shiftPatternCd) {
		this.shiftPatternCd = shiftPatternCd;
	}

	public Integer getCompanyCd() {
		return CompanyCd;
	}
	public void setCompanyCd(Integer companyCd) {
		CompanyCd = companyCd;
	}
	public Integer getOfficeCd() {
		return officeCd;
	}
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}
	/**
	 * @return checkBoxFlg1
	 */
	public boolean isCheckBoxFlg1() {
		return checkBoxFlg1;
	}
	/**
	 * @param checkBoxFlg1 セットする checkBoxFlg1
	 */
	public void setCheckBoxFlg1(boolean checkBoxFlg1) {
		this.checkBoxFlg1 = checkBoxFlg1;
	}

	/**
	 * @return checkBoxFlg2
	 */
	public boolean isCheckBoxFlg2() {
		return checkBoxFlg2;
	}
	/**
	 * @param checkBoxFlg2 セットする checkBoxFlg2
	 */
	public void setCheckBoxFlg2(boolean checkBoxFlg2) {
		this.checkBoxFlg2 = checkBoxFlg2;
	}

	/**
	 * @return checkBoxFlg3
	 */
	public boolean isCheckBoxFlg3() {
		return checkBoxFlg3;
	}
	/**
	 * @param checkBoxFlg3 セットする checkBoxFlg3
	 */
	public void setCheckBoxFlg3(boolean checkBoxFlg3) {
		this.checkBoxFlg3 = checkBoxFlg3;
	}

	/**
	 * @return checkBoxFlg4
	 */
	public boolean isCheckBoxFlg4() {
		return checkBoxFlg4;
	}
	/**
	 * @param checkBoxFlg4 セットする checkBoxFlg4
	 */
	public void setCheckBoxFlg4(boolean checkBoxFlg4) {
		this.checkBoxFlg4 = checkBoxFlg4;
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
	 * @return huhEveryWeekFlg
	 */
	public boolean isHuhEveryWeekFlg() {
		return huhEveryWeekFlg;
	}
	/**
	 * @param huhEveryWeekFlg セットする huhEveryWeekFlg
	 */
	public void setHuhEveryWeekFlg(boolean huhEveryWeekFlg) {
		this.huhEveryWeekFlg = huhEveryWeekFlg;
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
	/**
	 * @return weekCd
	 */
	public String getWeekCd() {
		return weekCd;
	}
	/**
	 * @param weekCd セットする weekCd
	 */
	public void setWeekCd(String weekCd) {
		this.weekCd = weekCd;
	}
	/**
	 * @return targetDay
	 */
	public String getTargetDay() {
		return targetDay;
	}
	/**
	 * @param targetDay セットする targetDay
	 */
	public void setTargetDay(String targetDay) {
		this.targetDay = targetDay;
	}
	/**
	 * @return siftAddItems
	 */
	public List<StaffCellDto> getSiftAddItems() {
		return siftAddItems;
	}
	/**
	 * @param siftAddItems セットする siftAddItems
	 */
	public void setSiftAddItems(List<StaffCellDto> siftAddItems) {
		this.siftAddItems = siftAddItems;
	}

	/**
	 * @return shiftPatternNm
	 */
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

}
