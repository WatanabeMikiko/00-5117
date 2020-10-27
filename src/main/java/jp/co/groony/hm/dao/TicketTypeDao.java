/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.TicketTypeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=TicketTypeDto.class)
public interface TicketTypeDao {

	/**
	 * @return
	 */
	public TicketTypeDto[] selectAll();

	/**
	 * @param companyCd
	 * @param ticketTypeCd
	 * @return
	 */
	@Sql(
        "select * from ticket_type where company_cd = /*companyCd*/ and ticket_type_cd = /*ticketTypeCd*/"
		)
	@Arguments({ "companyCd", "ticketTypeCd" })
	public TicketTypeDto selectById(Integer companyCd, Integer ticketTypeCd);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"select * from ticket_type where company_cd = /*companyCd*/ order by disp_order"
			)
	@Arguments({ "companyCd" })
	public List<TicketTypeDto> selectByCompanyCd(Integer companyCd);

	/**
	 * @param ticketTypeDto
	 * @return
	 */
	@NoPersistentProperty("ticketTypeCd")
	public int insert(TicketTypeDto ticketTypeDto);

	/**
	 * @param ticketTypeDto
	 * @return
	 */
	public int update(TicketTypeDto ticketTypeDto);

	/**
	 * @param ticketTypeDto
	 * @return
	 */
	public int delete(TicketTypeDto ticketTypeDto);

}
