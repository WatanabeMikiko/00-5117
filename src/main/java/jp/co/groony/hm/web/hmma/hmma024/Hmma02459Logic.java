/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import jp.co.groony.hm.dao.SalesChargeTicketsDao;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;



/**
 * 解約済チャージチケット更新
 * @author m.utaka
 *
 */
public class Hmma02459Logic extends Hmma024Logic {


	/**
	 * 解約済チャージチケットTBL DAO
	 */
	public SalesChargeTicketsDao cancelChargeTicketsDao;

	/**
	 * 解約済コースチケットの更新
	 *
	 * @param page
	 */
	public void updateSalesChargeTickets(Hmma02459Page page) {

		SalesChargeTicketsDto cancelChargeTicketsDto = cancelChargeTicketsDao.selectById(
				page.getHansokuUserDto().getCompanyCd(), page.officeCd4Param, page.termId4Param, page.cancelChargeTicketsNo4Param);

		//備考
		cancelChargeTicketsDto.setRemarks(page.remarks);

		cancelChargeTicketsDao.update(cancelChargeTicketsDto);

	}
}
