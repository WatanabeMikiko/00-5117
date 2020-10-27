/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import jp.co.groony.hm.dao.TentativeReservationDetailsDao;



/**
 * 予約管理-新規顧客ダイアログ ロジック
 * @author shirokawa
 *
 */
public class Hmma02817Logic extends Hmma028RegistReservationLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 仮予約詳細Dao
	 */
	public TentativeReservationDetailsDao tentativeReservationDetailsDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 仮予約詳細の数を取得する
	 * @param reservationCd
	 */
	public Integer getReservationDetailsCnt(Long reservationCd) {
		return tentativeReservationDetailsDao.countByReservationCd(reservationCd);
	}

}
