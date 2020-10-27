/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import jp.co.groony.hm.dao.SalesChargeTicketsDao;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;


/**
 * 販売済チャージチケット詳細
 * @author ikemoto
 *
 */
public class Hmma02482Logic extends Hmma024Logic {

	/**
	 * 販売済チャージチケットTBL DAO
	 */
	public SalesChargeTicketsDao salesChargeTicketsDao;

	/**
	 * 販売済チャージチケット取得
	 *
	 * @param companyCd
	 * @return
	 */
	public SalesChargeTicketsDto getSalesChargeTicketsDto(Integer companyCd, Integer officeCd, String termId, Integer salesChargeTicketsNo) {
		// チャージチケットの詳細情報を取得
		SalesChargeTicketsDto result = salesChargeTicketsDao.selectById(companyCd, officeCd, termId, salesChargeTicketsNo);

		// チャージチケットの支払金種（内訳）を取得
		SalesChargeTicketsDto details = salesChargeTicketsDao.selectPaymentDetails(companyCd, officeCd, termId, salesChargeTicketsNo);
		setChargeTicketPaymentDetails(details);

		// チャージチケットの詳細情報に支払金種（内訳）を設定後、返却
		result.setPaymentDetailsItems(details.getPaymentDetailsItems());
		return result;
	}
}
