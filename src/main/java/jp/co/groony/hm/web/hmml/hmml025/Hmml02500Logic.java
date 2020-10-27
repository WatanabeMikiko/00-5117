package jp.co.groony.hm.web.hmml.hmml025;

import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;

public class Hmml02500Logic extends HmmlAppLogic{
	/**
	 * 予約 Dao
	 */
	public transient ReservationDao reservationDao;

	public int selectReservationAllCnt(final Integer companyCd, final String kyaKaiinNo){
	return reservationDao.selectReservationByKaiinNoAllCnt(companyCd, kyaKaiinNo);
	}

}
