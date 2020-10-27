/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;


/**
 * 販売済コースチケット詳細
 * @author ikemoto
 *
 */
public class Hmma02475Logic extends Hmma024Logic {

	/**
	 * 販売済コースチケットTBL DAO
	 */
	public SalesCourseTicketsDao salesCourseTicketsDao;

	/**
	 * 販売済コースチケット明細TBL DAO
	 */
	public SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;

	/**
	 * 販売済コースチケット取得
	 *
	 * @param companyCd
	 * @return
	 */
	public SalesCourseTicketsDto getSalesCourseTicketsDto(Integer companyCd, Integer officeCd, String termId, Integer salesCourseTicketsNo, Integer year, Integer month) {
		SalesCourseTicketsDto result = salesCourseTicketsDao.selectTicketWithUsedCntById(companyCd, officeCd, termId, salesCourseTicketsNo, String.format("%1$04d", year)+String.format("%1$02d", month));
		setCourseTicketPaymentDetails(result);
		return result;

	}

	/**
	 * 販売済コースチケットに対する明細レコードをすべて取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesCourseTicketsNo
	 * @return
	 */
	public List<SalesCourseTicketsDetailsDto> getSalesCourseTicketsDetailsDtoList(Integer companyCd, Integer officeCd, String termId, Integer salesCourseTicketsNo, Integer year, Integer month) {

		return salesCourseTicketsDetailsDao.selectBySalesCourseTicketsNo(companyCd, officeCd, termId, salesCourseTicketsNo, String.format("%1$04d", year)+String.format("%1$02d", month));
	}

}
