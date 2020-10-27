/**
 * 支払い電子マネー・クレジットカード
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.SalesTicketDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * 支払い電子マネー・クレジットカード Dao
 *
 * @author abe
 *
 */
@S2Dao(bean=SalesTicketDto.class)
public interface SalesTicketDao {

	/**
	 * @return
	 */
	public SalesTicketDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param ticketTypeCd
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "sales_no",
			"ticket_type_cd" })
	public SalesTicketDto selectById(Integer companyCd, Integer officeCd,
			String termId, Integer salesNo, Integer ticketTypeCd);

	/**
	 * @param salesTicketDto
	 * @return
	 */
	public int insert(SalesTicketDto salesTicketDto);

	/**
	 * @param salesTicketDto
	 * @return
	 */
	public int update(SalesTicketDto salesTicketDto);

	/**
	 * @param salesTicketDto
	 * @return
	 */
	public int delete(SalesTicketDto salesTicketDto);

}
