package jp.co.groony.hm.web.hmml.hmml030;

import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeePaymentDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeTicketsDao;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;

public class Hmml03082Logic extends HmmlAppLogic{

	/**
	 * 販売済みコースチケット詳細 DAO
	 */
	public transient SalesMonthlyMembershipFeePaymentDao salesMonthlyMembershipFeePaymentDao;

	/**
	 * 販売済みコースチケット詳細 DAO
	 */
	public transient SalesMonthlyMembershipFeeTicketsDao salesMonthlyMembershipFeeTicketsDao;

	/**
	 * 予約 Dao
	 */
	public transient ReservationDao reservationDao;

}
