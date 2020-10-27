package jp.co.groony.hm.web.hmms.hmms085;

import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dto.ReservationTextManagementDto;

/**
 * LiveMembersログイン情報取得 ロジック
 * @author shirokawa
 */
public class Hmms08511Logic extends Hmms085Logic {

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

	/**
	 * 予約ページ設定Dao
	 */
	public ReservationTextManagementDao reservationTextManagementDao;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * 予約ページ設定取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public ReservationTextManagementDto getReservationTextManagement(Integer companyCd, Integer officeCd) {
		return this.reservationTextManagementDao.selectById(companyCd, officeCd);
	}

}
