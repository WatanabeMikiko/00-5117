/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import jp.co.groony.hm.dao.SalesChargeTicketsDao;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;


/**
 * 解約済チャージチケット詳細
 * @author m.utaka
 *
 */
public class Hmma02488Logic extends Hmma024Logic {

	/**
	 * 解約済チャージチケットTBL DAO
	 */
	public SalesChargeTicketsDao cancelChargeTicketsDao;

	/**
	 * 解約済チャージチケット取得
	 *
	 * @param companyCd
	 * @return
	 */
	public SalesChargeTicketsDto getSalesChargeTicketsDto(Integer companyCd, Integer officeCd, String termId, Integer cancelChargeTicketsNo) {
		// チャージチケットの詳細情報を取得
		SalesChargeTicketsDto result = cancelChargeTicketsDao.selectById(companyCd, officeCd, termId, cancelChargeTicketsNo);

		// チャージチケットの支払金種（内訳）を取得
		SalesChargeTicketsDto details = cancelChargeTicketsDao.selectPaymentDetails(companyCd, officeCd, termId, cancelChargeTicketsNo);
		setChargeTicketPaymentDetails(details);

		// チャージチケットの詳細情報に支払金種（内訳）を設定後、返却
		result.setPaymentDetailsItems(details.getPaymentDetailsItems());
		return result;
	}
}
