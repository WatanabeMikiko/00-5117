/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesTicketTypeDailySummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author s.miki
 *
 */
@S2Dao(bean=SalesTicketTypeDailySummaryDto.class)
public interface SalesTicketTypeDailySummaryDao {

	/**
	 * @return
	 */
	public SalesTicketTypeDailySummaryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param ticketTypeCd
	 * @return
	 */
	@Sql("select "
			+ "ticket_type_cd, "
			+ "max(used_ticket_name) used_ticket_name, "
			+ "sum(used_ticket_count) used_ticket_count, "
			+ "sum(used_ticket_price) used_ticket_price "
		+ "from "
			+ "sales_ticket_type_daily_summary "
		+ "where "
			+ "company_cd = /*company_cd*/0 and "
			+ "office_cd = /*office_cd*/0 and "
			+ "open_date >= /*open_date_start*/'00000000' and "
			+ "open_date <= /*open_date_end*/'00000000' "
		+ "group by "
			+ "ticket_type_cd ")
	@Arguments({ "company_cd", "office_cd", "open_date_start", "open_date_end" })
	public List<SalesTicketTypeDailySummaryDto> selectById(Integer companyCd, Integer officeCd, String openDateStart,
			String openDateEnd);

	/**
	 * @param salesTicketTypeDailySummaryDto
	 * @return
	 */
	public int insert(SalesTicketTypeDailySummaryDto salesTicketTypeDailySummaryDto);

	/**
	 * @param salesTicketTypeDailySummaryDto
	 * @return
	 */
	public int update(SalesTicketTypeDailySummaryDto salesTicketTypeDailySummaryDto);

	/**
	 * @param salesTicketTypeDailySummaryDto
	 * @return
	 */
	public int delete(SalesTicketTypeDailySummaryDto salesTicketTypeDailySummaryDto);

	/**
	 * 会社コード、オフィスコード、営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_ticket_type_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByCompanyCdOfficeCdOpenDate(Integer companyCd, Integer officeCd, String openDate);

}
