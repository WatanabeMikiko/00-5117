/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PDiscountTicketDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * @author h.takahashi
 *
 */
@S2Dao(bean=PDiscountTicketDto.class)
public interface PDiscountTicketDao {

	/**
	 * @return
	 */
	public PDiscountTicketDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param discountTicketId
	 * @param discountTicketNo
	 * @param salesNo
	 * @param salesDetailsNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "discount_ticket_id",
			"discount_ticket_no", "sales_no", "sales_details_no" })
	public PDiscountTicketDto selectById(Integer companyCd, Integer officeCd,
			String termId, Integer discountTicketId, Integer discountTicketNo,
			Integer salesNo, Integer salesDetailsNo);

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param discountTicketId
	 * @param discountTicketNo
	 * @param salesNo
	 * @param salesDetailsNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "sales_no" })
	public List<PDiscountTicketDto> selectByIdSalesNo(Integer companyCd, Integer officeCd,
			String termId, Integer salesNo);

	/**
	 * @param pDiscountTicketDto
	 * @return
	 */
	public int insert(PDiscountTicketDto pDiscountTicketDto);

	/**
	 * @param pDiscountTicketDto
	 * @return
	 */
	public int update(PDiscountTicketDto pDiscountTicketDto);

	/**
	 * @param pDiscountTicketDto
	 * @return
	 */
	public int delete(PDiscountTicketDto pDiscountTicketDto);

}
