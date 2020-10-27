package jp.co.groony.hm.web.hmml.hmml030;

import jp.co.groony.hm.dao.SalesChargeTicketsDao;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;

public class Hmml03081Logic extends HmmlAppLogic{

	/**
	 * 販売済みチャージチケット DAO
	 */
	public transient SalesChargeTicketsDao salesChargeTicketsDao;

	public int CountTickets(Integer companyCd, String kaiinNo, boolean isDropCancel, boolean isDropLimitOver){
	return this.salesChargeTicketsDao.countTickets(companyCd, kaiinNo,true,true);
	}

}
