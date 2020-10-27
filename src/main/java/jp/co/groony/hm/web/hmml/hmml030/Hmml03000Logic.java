/**
 *
 */
package jp.co.groony.hm.web.hmml.hmml030;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;



/**
 * LMアプリ用会員ページ － 予約サービス選択画面　ロジック
 *
 * @author ikemoto
 *
 */
public class Hmml03000Logic extends HmmlAppLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 予約 Dao
	 */
	public transient ReservationDao reservationDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 予約リスト取得　LMアプリ
	 * @param 会社コード
	 * @param 会員番号
	 * @return 予約リスト
	 */
	public List<ReservationDto> getReservationList(Integer companyCd, String kyaKaiinNo,String sortType) {

		List<ReservationDto> reservationList =
			this.reservationDao.selectReservationByKaiinNoLM(companyCd, kyaKaiinNo, 0, Integer.MAX_VALUE,sortType);

		return reservationList != null ? reservationList : new ArrayList<ReservationDto>();
	}

}