
/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * 複数予約用Dto(複数予約 AbsHmma028RegistReservationPage内で使用)
 * @author maetani
 *
 */
public class MultiReservationDateTimeDto implements Serializable {

	// 新規予約と同様のパラメータ指定

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7541058778280727130L;

	/**
	 * ユーザID
	 */
	private String haUserId;

	/**
	 * 予約日
	 * Post00808 スタッフ別VIEW 予約表の縦軸を予約日付として使うときに使用
	 */
	private Timestamp reservationDate;

	/**
	 * 予約開始時間(hh:mm)
	 */
	private String reservationStartTimeStr;

	/**
	 * 予約終了時間(hh:mm)
	 */
	private String reservationEndTimeStr;

	/**
	 * @return haUserId
	 */
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId セットする haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return reservationDate
	 */
	public Timestamp getReservationDate() {
		return reservationDate;
	}

	/**
	 * @param reservationDate セットする reservationDate
	 */
	public void setReservationDate(Timestamp reservationDate) {
		this.reservationDate = reservationDate;
	}

	/**
	 * @return reservationStartTimeStr
	 */
	public String getReservationStartTimeStr() {
		return reservationStartTimeStr;
	}

	/**
	 * @param reservationStartTimeStr セットする reservationStartTimeStr
	 */
	public void setReservationStartTimeStr(String reservationStartTimeStr) {
		this.reservationStartTimeStr = reservationStartTimeStr;
	}

	/**
	 * @return reservationEndTimeStr
	 */
	public String getReservationEndTimeStr() {
		return reservationEndTimeStr;
	}

	/**
	 * @param reservationEndTimeStr セットする reservationEndTimeStr
	 */
	public void setReservationEndTimeStr(String reservationEndTimeStr) {
		this.reservationEndTimeStr = reservationEndTimeStr;
	}


}
