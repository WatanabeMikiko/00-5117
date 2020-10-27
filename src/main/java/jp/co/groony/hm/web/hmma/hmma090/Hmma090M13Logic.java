/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;


import java.util.List;

import jp.co.groony.hm.dao.ReservationOshiraseKokyakuDao;
import jp.co.groony.hm.dto.ReservationOshiraseKokyakuDto;

/**
 * LiveMembers設定
 * お知らせ 顧客一覧（参照用）
 *
 * @author ikemoto
 *
 */
public class Hmma090M13Logic extends Hmma090Logic {

	/**
	 * お知らせ 公開顧客
	 */
	public ReservationOshiraseKokyakuDao reservationOshiraseKokyakuDao;

	/**
	 * 顧客リストの件数取得
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
    public int getCntByOshiraseId(Integer companyCd, Integer reservationOshiraseId) {
    	return reservationOshiraseKokyakuDao.selectCntByOshiraseId(companyCd, reservationOshiraseId);
    }

	/**
	 * 顧客リストの取得
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
    public List<ReservationOshiraseKokyakuDto> getListByOshiraseId(Integer companyCd, Integer reservationOshiraseId, int dispCntFrom, int dispCnt) {

		return this.reservationOshiraseKokyakuDao.selectByOshiraseId(companyCd, reservationOshiraseId, dispCntFrom, dispCnt);
    }

}
