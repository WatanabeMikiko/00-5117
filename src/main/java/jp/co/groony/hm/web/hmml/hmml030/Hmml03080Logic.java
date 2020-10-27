package jp.co.groony.hm.web.hmml.hmml030;

import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;

public class Hmml03080Logic extends HmmlAppLogic{

	/**
	 * 販売済みコースチケット詳細 DAO
	 */
	public transient SalesCourseTicketsDao salesCourseTicketsDao;

	/**
	 * 販売済みコースチケット詳細 DAO
	 */
	public transient SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;

	/**
	 * 予約 Dao
	 */
	public transient ReservationDao reservationDao;

}
