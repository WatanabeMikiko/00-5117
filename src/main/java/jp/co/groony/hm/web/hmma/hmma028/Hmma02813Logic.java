/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;



/**
 * 予約管理-複数担当者選択 ロジック
 * @author ikemoto
 *
 */
public class Hmma02813Logic extends Hmma028Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

//	/**
//	 * 予約取得
//	 * @param companyCd
//	 * @param officeCd
//	 * @param termId
//	 * @param reservationCd
//	 * @return
//	 */
//	public ReservationDto selectReservation(Integer companyCd, Integer officeCd, String termId, Long reservationCd){
//		return this.reservationDao.selectReservationByPrimaryKey(companyCd, officeCd, termId, reservationCd);
//	}

	/**
	 * 担当者アイコン
	 *
	 * @return
	 */
	public String getstuffIcon(String haUserSex, Integer reservationCapacity) {

		String iconStr = "";

		//性別、対応可能人数で決定
		//性別無し
		if (GrStr.isBlank(haUserSex)) {
			iconStr = "icoOther";
		} else {
			//男性
			if (HmConst.SEX_MAN.equals(haUserSex)) {
				iconStr = "icoMan";
			//女性
			} else {
				iconStr = "icoWoman";
			}
		}

		//対応可能人数が0の場合は5とする
		if (reservationCapacity != null && reservationCapacity > 0) {

			iconStr += GrStr.fixStr(reservationCapacity.toString(), 2, "0");
		} else {

			iconStr += "05";
		}

		return iconStr;

	}

	/**
	 * 予約日付と予約時間を結合し、開始時間により日付を調整する
	 * @param date
	 * @param time
	 * @param startTime
	 * @return
	 */
	public Timestamp combineReservationDateTime(Timestamp date,Timestamp time,Timestamp startTime){
		Timestamp dateTime = GrDate.combineDateTime(date, time, "SECOND");
		if(startTime.compareTo(dateTime) > 0)dateTime = GrDate.addDate(dateTime,1);
		return dateTime;
	}

}
