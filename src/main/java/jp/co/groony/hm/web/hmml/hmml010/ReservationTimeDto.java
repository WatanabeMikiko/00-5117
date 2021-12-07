/**
 * 予約タイムテーブルデータ
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.HashMap;

import jp.co.groony.hm.HmConst;

/**
 * 予約タイムテーブルデータ
 * @author abe
 *
 */
public class ReservationTimeDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8635677062250898445L;

	private static final int ONE_ROW_HEIGHT = 32;		// 1行の高さ 32px
	private static final int ONE_ROW_INTERVAL = 3;		// 1行の間隔 3px
	/**
	 * 予約状態
	 * 		OK:					予約可能
	 * 		NG_OVER_LIMIT:		担当スタッフ 予約数超過
	 * 		NG_OVER_LIMIT_ALL:	スタッフ未定 予約数超過
	 * 		NG_OVER_SEAT:		お店 座席数超過
	 * 		NG_HOLIDAY:			お店 休業日
	 * 		NG_HOLIDAY_STAFF:	担当スタッフ 休日
	 * 		NG_HOLIDAY_STAFF_NOTEL:	担当スタッフ 休日(電話問合わせに誘導しない形で表示する)
	 * 		NG_OVER_TIME:		営業時間内に処理不可能
	 * 		NG_PASSED:			過去時間
	 * 		NG_BEFORE:			営業時間外(前)
	 * 		NG_AFTER:			営業時間外(後)
	 * 		NG_OVER_DAY:		予約不可能日 30日より前の日付 (31日より前では 日次 自動休日設定バッチ で休日が作成されていないため)
	 * 		NG_OVER_DAY_NOTEL:		予約不可能日 30日より前の日付(電話問合わせに誘導しない形で表示する)
	 * 		NG_IMPOSSIBLE_ON_TIME:	オンタイムから予約不可時間
	 * 		NG_SPECIFIC_EQUIPMENT:	特定機材数超過
	 * 		NG_TIME_STAFF:	指名スタッフ予約可能時間外
	 * 		NG_NEW_FORM:		新規予約フォーム時間外
	 */
	public enum ReservStatus {
		OK(0), NG_OVER_LIMIT(10), NG_OVER_LIMIT_ALL(20), NG_OVER_SEAT(30), NG_HOLIDAY(40), NG_HOLIDAY_STAFF(50), NG_HOLIDAY_STAFF_NOTEL(51), NG_OVER_TIME(60),
		NG_PASSED(70), NG_BEFORE(80), NG_AFTER(90), NG_OVER_DAY(100), NG_OVER_DAY_NOTEL(101), NG_IMPOSSIBLE_ON_TIME(110), NG_SPECIFIC_EQUIPMENT(120), NG_TIME_STAFF(130), NG_NEW_FORM(140);
		// メンバ変数
		@SuppressWarnings("unused")
		private int value;
		// コンストラクタ
		private ReservStatus(int value) { this.value = value; }
	};

	/**
	 * 年月日
	 */
	private Timestamp reservDate;

	/**
	 * 開始時間
	 */
	private Timestamp startTime;

	/**
	 * 終了時間
	 */
	private Timestamp endTime;

	/**
	 * 担当スタッフ予約数
	 */
	private int staffCount;

	/**
	 * 予約数
	 * (reservationの登録数)
	 */
	private int allCount;

	/**
	 * 全スタッフ予約数
	 * (reservation_staffの登録数)
	 */
	private int allStaffCount;

	/**
	 * 予約状態
	 */
	private ReservStatus reservStatus;

	/**
	 * 行の高さ(NG_HOLIDAY か NG_STAFF_HOLIDAY の場合のみ設定する)
	 */
	private int rowHeight;

	/**
	 * 特定機材使用数（機材ID, 使用数）
	 */
	private HashMap<Integer, Integer> specificEquipmentCount;

	/**
	 * スタッフの同時予約数（指名無し予約で作業時間内に対応可能なスタッフが存在するか確認用）
	 */
	private int sameTimeStaffCnt;

	/**
	 * 担当スタッフ予約数（WEB予約件数の確認用）
	 */
	private int staffCountWeb;

	/**
	 * 予約Tel表示区分
	 * 0:Tel,1:-
	 */
	private String reserveTelDispKbn;

	/**
	 * 全スタッフ対応可能人数合計値
	 */
	private int allStaffCapacity;

	/**
	 * 担当者、指名なし 対応可能人数
	 */
	private int resrvCapacity;

	/**
	 * 出勤スタッフ数
	 *  パラメータ「hmml.standerdValue.notNominateCapacity」に「attendance_staff」を設定したときに使用される
	 */
	private int attendanceStaff;

	/**
	 * LiveMembers予約可能スタッフ予約数
	 * (reservation_staffの登録数)
	 */
	private int lmStaffCount;

	/**
	 * 休業日、予約不可能日(30日より前)の行数
	 * setRowHeight()で設定される
	 */
	private int rowCount;


	/**
	 * コンストラクタ
	 */
	public ReservationTimeDto() {
		this.staffCount = 0;
		this.allCount = 0;
		this.allStaffCount = 0;
		this.reservStatus = ReservStatus.OK;
		this.rowHeight = 0;
		this.specificEquipmentCount = new HashMap<Integer, Integer>();
		this.allStaffCapacity = 0;
		this.resrvCapacity = 0;
		this.attendanceStaff = 0;
	}

	/**
	 * 年月日 取得
	 * @return 年月日
	 */
	public Timestamp getDate() {
		return reservDate;
	}

	/**
	 * 年月日 設定
	 * @param 年月日
	 */
	public void setDate(Timestamp date) {
		this.reservDate = date;
	}

	/**
	 * 開始時間 取得
	 * @return 開始時間
	 */
	public Timestamp getStartTime() {
		return this.startTime;
	}

	/**
	 * 開始時間 設定
	 * @param 開始時間
	 */
	public void setStartTime(Timestamp startTime) {
		this.startTime = startTime;
	}

	/**
	 * 終了時間 取得
	 * @return 終了時間
	 */
	public Timestamp getEndTime() {
		return this.endTime;
	}

	/**
	 * 終了時間 設定
	 * @param 終了時間
	 */
	public void setEndTime(Timestamp endTime) {
		this.endTime = endTime;
	}

	/**
	 * 担当スタッフ予約数 取得
	 * @return 予約数
	 */
	public int getStaffCount() {
		return this.staffCount;
	}

	/**
	 * 担当スタッフ予約数 設定
	 * @param 予約数
	 */
	public void setStaffCount(int count) {
		this.staffCount = count;
	}

	/**
	 * 担当スタッフ予約数 リセット
	 */
	public void resetStaffCount() {
		this.staffCount = 0;
	}

	/**
	 * 担当スタッフ予約数 インクリメント
	 */
	public void addStaffCount() {
		this.staffCount++;
	}

	/**
	 * 予約数 取得
	 * @return 予約数
	 */
	public int getAllCount() {
		return this.allCount;
	}

	/**
	 * 予約数 設定
	 * @param 予約数
	 */
	public void setAllCount(int count) {
		this.allCount = count;
	}

	/**
	 * 予約数 リセット
	 */
	public void resetAllCount() {
		this.allCount = 0;
	}

	/**
	 * 予約数 インクリメント
	 */
	public void addAllCount() {
		this.allCount++;
	}

	/**
	 * 予約数 加算
	 * @param 加算数
	 * @return 加算結果
	 */
	public int addAllCount(int count) {
		this.allCount += count;
		return this.allCount;
	}

	/**
	 * 全スタッフ予約数 取得
	 * @return 予約数
	 */
	public int getAllStaffCount() {
		return this.allStaffCount;
	}

	/**
	 * 全スタッフ予約数 設定
	 * @param 予約数
	 */
	public void setAllStaffCount(int count) {
		this.allStaffCount = count;
	}

	/**
	 * 全スタッフ予約数 リセット
	 */
	public void resetAllStaffCount() {
		this.allStaffCount = 0;
	}

	/**
	 * 全スタッフ予約数 インクリメント
	 */
	public void addAllStaffCount() {
		this.allStaffCount++;
	}

	/**
	 * 全スタッフ予約数 加算
	 * @param 加算数
	 * @return 加算結果
	 */
	public int addAllStaffCount(int count) {
		this.allStaffCount += count;
		return this.allStaffCount;
	}

	/**
	 * 予約状態 取得
	 * @return 予約状態
	 */
	public ReservStatus getReservStatus() {
		return this.reservStatus;
	}

	/**
	 * 予約状態 設定
	 * @param 予約状態
	 */
	public void setReservStatus(ReservStatus reservStatus) {
		this.reservStatus = reservStatus;
	}

	/**
	 * 予約状態を「予約可能」に設定
	 */
	public void setReservStatusOk() {
		setReservStatus(ReservStatus.OK);
	}

	/**
	 * 予約状態を「担当スタッフ 予約数超過」に設定
	 */
	public void setReservStatusNgOverLimit() {
		setReservStatus(ReservStatus.NG_OVER_LIMIT);
	}

	/**
	 * 予約状態を「スタッフ未定 予約数超過」に設定
	 */
	public void setReservStatusNgOverLimitAll() {
		setReservStatus(ReservStatus.NG_OVER_LIMIT_ALL);
	}

	/**
	 * 予約状態を「お店 座席数超過」に設定
	 */
	public void setReservStatusNgOverSeat() {
		setReservStatus(ReservStatus.NG_OVER_SEAT);
	}

	/**
	 * 予約状態を「休日」に設定
	 */
	public void setReservStatusNgHoliday() {
		setReservStatus(ReservStatus.NG_HOLIDAY);
	}
	/**
	 * 予約状態を「スタッフ休日」に設定
	 */
	public void setReservStatusNgHolidayStaff() {
		setReservStatus(ReservStatus.NG_HOLIDAY_STAFF);
	}
	/**
	 * 予約状態を「スタッフ休日(電話問い合わせ抑止)」に設定
	 */
	public void setReservStatusNgHolidayStaffNoTel() {
		setReservStatus(ReservStatus.NG_HOLIDAY_STAFF_NOTEL);
	}

	/**
	 * 予約状態を「営業時間内に処理不可能」に設定
	 */
	public void setReservStatusNgOverTime() {
		setReservStatus(ReservStatus.NG_OVER_TIME);
	}

	/**
	 * 予約状態を「過去時間」に設定
	 */
	public void setReservStatusNgPassed() {
		setReservStatus(ReservStatus.NG_PASSED);
	}

	/**
	 * 予約状態を「新規予約フォーム時間外」に設定
	 */
	public void setReservStatusNgNewForm() {
		setReservStatus(ReservStatus.NG_NEW_FORM);
	}

	/**
	 * 予約状態を「営業時間外(前)」に設定
	 */
	public void setReservStatusNgBefore() {
		setReservStatus(ReservStatus.NG_BEFORE);
	}

	/**
	 * 予約状態を「営業時間外(後)」に設定
	 */
	public void setReservStatusNgAfter() {
		setReservStatus(ReservStatus.NG_AFTER);
	}

	/**
	 * 予約状態を「予約不可能日(30日より前の日付)」に設定
	 */
	public void setReservStatusNgOverDay() {
		setReservStatus(ReservStatus.NG_OVER_DAY);
	}
	/**
	 * 予約状態を「予約不可能日(30日より前の日付)(電話問い合わせ抑止)」に設定
	 */
	public void setReservStatusNgOverDayNoTel() {
		setReservStatus(ReservStatus.NG_OVER_DAY_NOTEL);
	}

	/**
	 * 予約状態を「オンタイムから予約不可時間」に設定
	 */
	public void setReservStatusNgImpossibleOnTime() {
		setReservStatus(ReservStatus.NG_IMPOSSIBLE_ON_TIME);
	}

	/**
	 * 予約状態を「特定機材数超過」に設定
	 */
	public void setReservStatusNgSpecificEquipment() {
		setReservStatus(ReservStatus.NG_SPECIFIC_EQUIPMENT);
	}

	/**
	 * 予約状態を「指名スタッフ予約不可能時間帯」に設定
	 */
	public void setReservStatusNotTimeStaff() {
		setReservStatus(ReservStatus.NG_TIME_STAFF);
	}

	/**
	 * 予約可能判定結果
	 * @return 判定結果
	 */
	public boolean isReservation() {
		if(ReservStatus.OK == this.reservStatus)
			return true;
		else
			return false;
	}

	/**
	 * 施術時間内に予約不可能な時間帯が存在しないことをチェックすることが必要な状態か判定する
	 * @return 判定結果
	 */
	public boolean isReservationCheck() {
		// 担当スタッフ 予約数超過 スタッフ未定 予約数超過 座席数超過 が対象
		if((ReservStatus.NG_OVER_LIMIT == this.reservStatus) ||
				(ReservStatus.NG_OVER_LIMIT_ALL == this.reservStatus) ||
				(ReservStatus.NG_OVER_SEAT == this.reservStatus)) {
			return true;
		}
		return false;
	}



	/**
	 * 休日判定結果
	 * @return 判定結果
	 */
	public boolean isHoliday() {
		if((ReservStatus.NG_HOLIDAY == this.reservStatus) || (ReservStatus.NG_HOLIDAY_STAFF == this.reservStatus) || (ReservStatus.NG_HOLIDAY_STAFF_NOTEL == this.reservStatus))
			return true;
		else if((ReservStatus.NG_OVER_DAY == this.reservStatus) || (ReservStatus.NG_OVER_DAY_NOTEL == this.reservStatus))
			return true;	// 画面のスタイル出力条件が煩雑になるため 予約不可能日も休日扱いとする
		else
			return false;
	}

	/**
	 * 予約不可能日(30日より前)判定結果
	 * @return 判定結果
	 */
	public boolean isOverDay() {
		if((ReservStatus.NG_OVER_DAY == this.reservStatus) || (ReservStatus.NG_OVER_DAY_NOTEL == this.reservStatus))
			return true;
		else
			return false;
	}

	/**
	 * 営業時間内に処理不可能判定結果
	 * @return 判定結果
	 */
	public boolean isOverTime() {
		if(ReservStatus.NG_OVER_TIME == this.reservStatus)
			return true;
		else
			return false;
	}

	/**
	 * 指名スタッフ予約不可能時間帯判定結果
	 * @return 判定結果
	 */
	public boolean isTimeStaff() {
		if(ReservStatus.NG_TIME_STAFF == this.reservStatus)
			return true;
		else
			return false;
	}

	/**
	 * 行の高さ 取得
	 * @return 行の高さ(単位は px)
	 */
	public int getRowHeight() {
		return this.rowHeight;
	}

	/**
	 * 行の高さ 設定
	 * @param 行数
	 */
	public void setRowHeight(int rowCount) {
		this.rowHeight = rowCount * (ONE_ROW_HEIGHT + ONE_ROW_INTERVAL);
		this.rowHeight = this.rowHeight - ONE_ROW_INTERVAL -2;	// 2は全体テーブルの上下罫線幅
		this.rowCount = rowCount;
	}

	public int getRowCount() {
		return this.rowCount;
	}

	/**
	 * スタイル 取得
	 * @return スタイル文字列
	 */
	public String getRowStyle() {
		String retStyle = "reserveOK";

		if(ReservStatus.OK == this.reservStatus) {	// 予約 OK
			retStyle = "reserveOK";
		} else if(ReservStatus.NG_AFTER == this.reservStatus) {				// 営業時間外(後)
			retStyle = "reserveAfter";
		} else if(ReservStatus.NG_BEFORE == this.reservStatus) {			// 営業時間外(前)
			retStyle = "reserveBefore";
		} else if(ReservStatus.NG_OVER_SEAT == this.reservStatus) {			// お店 座席数超過
			if (HmConst.RESERVE_TEL_DISP_KBN_NG.equals(this.reserveTelDispKbn)) {
				retStyle = "reserveOverSeat2";
			} else if (HmConst.RESERVE_TEL_DISP_KBN_NO.equals(this.reserveTelDispKbn)) {
				retStyle = "reserveOverSeat2";
			} else {
				retStyle = "reserveOverSeat";
			}
		} else if(ReservStatus.NG_HOLIDAY == this.reservStatus) {			// お店 休業日
			retStyle = "reserveHoliday";
		} else if(ReservStatus.NG_PASSED == this.reservStatus) {			// 過去時間
			retStyle = "reservePassed";
		} else if(ReservStatus.NG_NEW_FORM == this.reservStatus) {			// 新規予約フォーム時間外
			retStyle = "reserveNgNewForm";
		} else if(ReservStatus.NG_OVER_LIMIT_ALL == this.reservStatus) {	// スタッフ未定 予約数超過
			if (HmConst.RESERVE_TEL_DISP_KBN_NG.equals(this.reserveTelDispKbn)) {
				retStyle = "reserveOverLimitAll2";
			} else if (HmConst.RESERVE_TEL_DISP_KBN_NO.equals(this.reserveTelDispKbn)) {
				retStyle = "reserveOverLimitAll2";
			} else {
				retStyle = "reserveOverLimitAll";
			}
		} else if(ReservStatus.NG_HOLIDAY_STAFF == this.reservStatus) {		// 担当スタッフ 休日
			retStyle = "reserveHolidayStaff";
		} else if(ReservStatus.NG_HOLIDAY_STAFF_NOTEL == this.reservStatus) {		// 担当スタッフ 休日(電話問い合わせ誘導抑止)
			retStyle = "reserveHolidayStaffNoTel";
		} else if(ReservStatus.NG_OVER_LIMIT == this.reservStatus) {		// 担当スタッフ 予約数超過
			if (HmConst.RESERVE_TEL_DISP_KBN_NG.equals(this.reserveTelDispKbn)) {
				retStyle = "reserveOverLimit2";
			} else if (HmConst.RESERVE_TEL_DISP_KBN_NO.equals(this.reserveTelDispKbn)) {
				retStyle = "reserveOverLimit2";
			} else {
				retStyle = "reserveOverLimit";
			}
		} else if(ReservStatus.NG_OVER_TIME == this.reservStatus) {			// 営業時間内に処理不可能
			if (HmConst.RESERVE_TEL_DISP_KBN_NG.equals(this.reserveTelDispKbn)) {
				retStyle = "reserveOverTime2";
			} else if (HmConst.RESERVE_TEL_DISP_KBN_NO.equals(this.reserveTelDispKbn)) {
				retStyle = "reserveOverTime2";
			} else {
				retStyle = "reserveOverTime";
			}
		} else if(ReservStatus.NG_OVER_DAY == this.reservStatus) {			// 予約不可能日 30日より前の日付
			retStyle = "reserveOverDay";
		} else if(ReservStatus.NG_OVER_DAY_NOTEL == this.reservStatus) {			// 予約不可能日 30日より前の日付(電話問い合わせ誘導抑止)
			retStyle = "reserveOverDayNoTel";
		} else if(ReservStatus.NG_IMPOSSIBLE_ON_TIME == this.reservStatus) {	// オンタイムから予約不可時間
			if (HmConst.RESERVE_TEL_DISP_KBN_NG.equals(this.reserveTelDispKbn)) {
				retStyle = "reserveImpossibleOnTime2";
			} else if (HmConst.RESERVE_TEL_DISP_KBN_NO.equals(this.reserveTelDispKbn)) {
				retStyle = "reserveImpossibleOnTime2";
			} else {
				retStyle = "reserveImpossibleOnTime";
			}
		} else if(ReservStatus.NG_SPECIFIC_EQUIPMENT == this.reservStatus) {	// 特定機材数超過
			if (HmConst.RESERVE_TEL_DISP_KBN_NG.equals(this.reserveTelDispKbn)) {
				retStyle = "reserveSpecificEquipment2";
			} else {
				retStyle = "reserveSpecificEquipment";
			}
		} else if(ReservStatus.NG_TIME_STAFF == this.reservStatus) {	// 指名スタッフ予約不可能時間帯
			retStyle = "reserveTimeStaff";
		}


		return retStyle;
	}

	private static final String STR_OK = "○";
	private static final String STR_NG = "-";
	private static final String STR_TEL = "TEL";
	private static final String STR_NO = "Ｘ";

	/**
	 * 予約状態に応じた画面表示文字列 取得
	 * @return 画面表示文字列
	 */
	public String getStatusDsp() {
		String retStyle = STR_OK;

		if(ReservStatus.OK == this.reservStatus) {	// 予約 OK
			retStyle = STR_OK;
		} else if(ReservStatus.NG_AFTER == this.reservStatus) {				// 営業時間外(後)
			retStyle = convNGStatus();		//STR_NG;
		} else if(ReservStatus.NG_BEFORE == this.reservStatus) {			// 営業時間外(前)
			retStyle = convNGStatus();		//STR_NG;
		} else if(ReservStatus.NG_OVER_SEAT == this.reservStatus) {			// お店 座席数超過
			retStyle = getRetStyleTel();
		} else if(ReservStatus.NG_HOLIDAY == this.reservStatus) {			// お店 休業日
			retStyle = getRetStyleTel();
		} else if(ReservStatus.NG_PASSED == this.reservStatus) {			// 過去時間
			retStyle = convNGStatus();		//STR_NG;
		} else if(ReservStatus.NG_NEW_FORM == this.reservStatus) {			// 新規予約フォーム時間外
			retStyle = convNGStatus();		//STR_NG;
		} else if(ReservStatus.NG_OVER_LIMIT_ALL == this.reservStatus) {	// スタッフ未定 予約数超過
			retStyle = getRetStyleTel();
		} else if(ReservStatus.NG_HOLIDAY_STAFF == this.reservStatus) {		// 担当スタッフ 休日
			retStyle = getRetStyleTel();
		} else if(ReservStatus.NG_HOLIDAY_STAFF_NOTEL == this.reservStatus) {		// 担当スタッフ 休日(電話問い合わせ誘導抑止)
			retStyle = getRetStyleTel();
		} else if(ReservStatus.NG_OVER_LIMIT == this.reservStatus) {		// 担当スタッフ 予約数超過
			retStyle = getRetStyleTel();
		} else if(ReservStatus.NG_OVER_TIME == this.reservStatus) {			// 営業時間内に処理不可能
			retStyle = getRetStyleTel();
		} else if(ReservStatus.NG_OVER_DAY == this.reservStatus) {			// 予約不可能日 30日より前の日付
			retStyle = convNGStatus();		//STR_NG;
		} else if(ReservStatus.NG_OVER_DAY_NOTEL == this.reservStatus) {			// 予約不可能日 30日より前の日付(電話問い合わせ誘導抑止)
			retStyle = convNGStatus();		//STR_NG;
		} else if(ReservStatus.NG_IMPOSSIBLE_ON_TIME == this.reservStatus) {	// オンタイムから予約不可時間
			retStyle = getRetStyleTel();
		} else if(ReservStatus.NG_SPECIFIC_EQUIPMENT == this.reservStatus) {	//特定機材数超過
			retStyle = getRetStyleTel();
		} else if(ReservStatus.NG_TIME_STAFF == this.reservStatus) {	//指名スタッフ予約不可能時間帯
			retStyle = convNGStatus();		//STR_NG;
		}


		return retStyle;

	}

	/**
	 * @author kakuta
	 *
	 * @return
	 */
	private String getRetStyleTel() {
		String retStyle;
		if (HmConst.RESERVE_TEL_DISP_KBN_NG.equals(this.reserveTelDispKbn)) {
			retStyle = STR_NG;
		} else {
			retStyle = STR_TEL;
			if( HmConst.RESERVE_TEL_DISP_KBN_NO.equals(this.reserveTelDispKbn) ) {
				retStyle = STR_NO;
			}
		}
		return retStyle;
	}

	/**
	 * 予約状態に応じた状態文字列 取得
	 * @return 状態文字列
	 */
	public String getPrintStatus() {
		String retStr = "OK";

		if(ReservStatus.OK == this.reservStatus) {	// 予約 OK
			retStr = "予約OK";
		} else if(ReservStatus.NG_AFTER == this.reservStatus) {				// 営業時間外(後)
			retStr = "営業時間外(後)";
		} else if(ReservStatus.NG_BEFORE == this.reservStatus) {			// 営業時間外(前)
			retStr = "営業時間外(前)";
		} else if(ReservStatus.NG_OVER_SEAT == this.reservStatus) {			// お店 座席数超過
			retStr = "お店 座席数超過";
		} else if(ReservStatus.NG_HOLIDAY == this.reservStatus) {			// お店 休業日
			retStr = "お店 休業日";
		} else if(ReservStatus.NG_PASSED == this.reservStatus) {			// 過去時間
			retStr = "過去時間";
		} else if(ReservStatus.NG_NEW_FORM == this.reservStatus) {			// 新規予約フォーム時間外
			retStr = "新規予約フォーム時間外";
		} else if(ReservStatus.NG_OVER_LIMIT_ALL == this.reservStatus) {	// スタッフ未定 予約数超過
			retStr = "スタッフ未定 予約数超過";
		} else if(ReservStatus.NG_HOLIDAY_STAFF == this.reservStatus) {		// 担当スタッフ 休日
			retStr = "担当スタッフ 休日";
		} else if(ReservStatus.NG_OVER_LIMIT == this.reservStatus) {		// 担当スタッフ 予約数超過
			retStr = "担当スタッフ 予約数超過";
		} else if(ReservStatus.NG_OVER_TIME == this.reservStatus) {			// 営業時間内に処理不可能
			retStr = "営業時間内に処理不可能";
		} else if(ReservStatus.NG_OVER_DAY == this.reservStatus) {			// 予約不可能日 30日より前の日付
			retStr = "30日より前の日付";
		} else if(ReservStatus.NG_IMPOSSIBLE_ON_TIME == this.reservStatus) {	// オンタイムから予約不可時間
			retStr = "オンタイムから予約不可時間";
		} else if(ReservStatus.NG_SPECIFIC_EQUIPMENT == this.reservStatus) {	//特定機材数超過
			retStr = "特定機材数超過";
		} else if(ReservStatus.NG_TIME_STAFF == this.reservStatus) {	//指名スタッフ予約不可能時間帯
			retStr = "指名スタッフ予約不可能時間帯";
		}

		return "（" + retStr + "）";

	}

	/**
	 * @return specificEquipmentCount
	 */
	public HashMap<Integer, Integer> getSpecificEquipmentCount() {
		return specificEquipmentCount;
	}

	/**
	 * @param specificEquipmentCount セットする specificEquipmentCount
	 */
	public void setSpecificEquipmentCount(
			HashMap<Integer, Integer> specificEquipmentCount) {
		this.specificEquipmentCount = specificEquipmentCount;
	}

	/**
	 * 特定機材数超過か判定する
	 * @return 判定結果
	 */
	public boolean isNgSpecificEquipmentCheck() {
		//特定機材数超過か判定する
		if((ReservStatus.NG_SPECIFIC_EQUIPMENT == this.reservStatus)){
			return true;
		}
		return false;
	}

	/**
	 * @return sameTimeStaffCnt
	 */
	public int getSameTimeStaffCnt() {
		return sameTimeStaffCnt;
	}

	/**
	 * @param sameTimeStaffCnt セットする sameTimeStaffCnt
	 */
	public void setSameTimeStaffCnt(int sameTimeStaffCnt) {
		this.sameTimeStaffCnt = sameTimeStaffCnt;
	}

	public void addSameTimeStaffCnt() {
		this.sameTimeStaffCnt++;
	}

	/**
	 * 担当スタッフ予約数（WEB予約件数の確認用） 取得
	 * @return 予約数
	 */
	public int getStaffCountWeb() {
		return this.staffCountWeb;
	}

	/**
	 * 担当スタッフ予約数（WEB予約件数の確認用） 設定
	 * @param 予約数
	 */
	public void setStaffCountWeb(int count) {
		this.staffCountWeb = count;
	}

	/**
	 * 担当スタッフ予約数（WEB予約件数の確認用） リセット
	 */
	public void resetStaffCountWeb() {
		this.staffCountWeb = 0;
	}

	/**
	 * 担当スタッフ予約数（WEB予約件数の確認用） インクリメント
	 */
	public void addStaffCountWeb() {
		this.staffCountWeb++;
	}

	/**
	 * @return reserveTelDispKbn
	 */
	public String getReserveTelDispKbn() {
		return reserveTelDispKbn;
	}

	/**
	 * @param reserveTelDispKbn セットする reserveTelDispKbn
	 */
	public void setReserveTelDispKbn(String reserveTelDispKbn) {
		this.reserveTelDispKbn = reserveTelDispKbn;
	}

	/**
	 * @return allStaffCapacity
	 */
	public int getAllStaffCapacity() {
		return allStaffCapacity;
	}

	/**
	 * @param allStaffCapacity セットする allStaffCapacity
	 */
	public void setAllStaffCapacity(int allStaffCapacity) {
		this.allStaffCapacity = allStaffCapacity;
	}

	/**
	 * @return resrvCapacity
	 */
	public int getResrvCapacity() {
		return resrvCapacity;
	}

	/**
	 * @param resrvCapacity セットする resrvCapacity
	 */
	public void setResrvCapacity(int resrvCapacity) {
		this.resrvCapacity = resrvCapacity;
	}

	/**
	 * @return attendanceStaff
	 */
	public int getAttendanceStaff() {
		return attendanceStaff;
	}

	/**
	 * @param attendanceStaff セットする attendanceStaff
	 */
	public void setAttendanceStaff(int attendanceStaff) {
		this.attendanceStaff = attendanceStaff;
	}

	/**
	 * @return allLMStaffCount
	 */
	public int getLmStaffCount() {
		return lmStaffCount;
	}

	/**
	 * @param allLMStaffCount セットする allLMStaffCount
	 */
	public void setLmStaffCount(int lmStaffCount) {
		this.lmStaffCount = lmStaffCount;
	}

	/**
	 * LiveMembers予約可能スタッフ予約数 インクリメント
	 */
	public void addLmStaffCount() {
		this.lmStaffCount++;
	}

	/**
	 * LiveMembers予約不可能文字の変換
	 */
	private String convNGStatus() {
		String convRtn = STR_NG;
		if( HmConst.RESERVE_TEL_DISP_KBN_NO.equals(this.reserveTelDispKbn) ) {
			// iＣｕｒｅテクノロジー対応（会社コードダミー）
			convRtn = STR_NO;
		}
		return convRtn;
	}
}
