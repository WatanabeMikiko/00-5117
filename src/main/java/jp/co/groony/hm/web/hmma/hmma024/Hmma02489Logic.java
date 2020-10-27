/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;



/**
 * 解約済コースチケット詳細
 * @author m.utaka
 *
 */
public class Hmma02489Logic extends Hmma024Logic {

	/**
	 * 解約済コースチケットTBL DAO
	 */
	public SalesCourseTicketsDao cancelCourseTicketsDao;

	/**
	 * 解約済コースチケット明細TBL DAO
	 */
	public SalesCourseTicketsDetailsDao cancelCourseTicketsDetailsDao;

	/**
	 * 解約済コースチケットの更新
	 *
	 * @param page
	 */
	public void updateSalesCourseTickets(Hmma02489Page page) {

		SalesCourseTicketsDto cancelCourseTicketsDto = cancelCourseTicketsDao.selectTicketWithUsedCntById(
				page.getHansokuUserDto().getCompanyCd(), page.officeCd4Param, page.termId4Param, page.cancelCourseTicketsNo4Param,
				String.format("%1$04d", page.year)+String.format("%1$02d", page.month));

		//備考
		cancelCourseTicketsDto.setRemarks(page.remarks);

		cancelCourseTicketsDao.update(cancelCourseTicketsDto);

	}
}
