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
 * 解約済コースチケット詳細
 * @author m.utaka
 *
 */
public class Hmma02487Logic extends Hmma024Logic {

	/**
	 * 解約済コースチケットTBL DAO
	 */
	public SalesCourseTicketsDao cancelCourseTicketsDao;

	/**
	 * 解約済コースチケット明細TBL DAO
	 */
	public SalesCourseTicketsDetailsDao cancelCourseTicketsDetailsDao;

	/**
	 * 解約済コースチケット取得
	 *
	 * @param companyCd
	 * @return
	 */
	public SalesCourseTicketsDto getSalesCourseTicketsDto(Integer companyCd, Integer officeCd, String termId, Integer cancelCourseTicketsNo, Integer year, Integer month) {
		SalesCourseTicketsDto result = cancelCourseTicketsDao.selectTicketWithUsedCntById(companyCd, officeCd, termId, cancelCourseTicketsNo, String.format("%1$04d", year)+String.format("%1$02d", month));
		setCourseTicketPaymentDetails(result);
		return result;

	}

	/**
	 * 解約済コースチケットに対する明細レコードをすべて取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param cancelCourseTicketsNo
	 * @return
	 */
	public List<SalesCourseTicketsDetailsDto> getSalesCourseTicketsDetailsDtoList(Integer companyCd, Integer officeCd, String termId, Integer cancelCourseTicketsNo, Integer year, Integer month) {

		return cancelCourseTicketsDetailsDao.selectBySalesCourseTicketsNo(companyCd, officeCd, termId, cancelCourseTicketsNo,
				String.format("%1$04d", year)+String.format("%1$02d", month));
	}

}
