/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesTicketUsedDailySummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author s.miki
 *
 */
@S2Dao(bean=SalesTicketUsedDailySummaryDto.class)
public interface SalesTicketUsedDailySummaryDao {

	/**
	 * @return
	 */
	public SalesTicketUsedDailySummaryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param goodsId
	 * @return
	 */
	@Sql("select "
			+ "goods_id, "
			+ "max(sell_ticket_name) sell_ticket_name, "
			+ "sum(used_ticket_count) used_ticket_count, "
			+ "sum(used_ticket_price) used_ticket_price, "
			+ "sum(used_ticket_receivable) used_ticket_receivable "
		+ "from "
			+ "sales_ticket_used_daily_summary "
		+ "where "
			+ "company_cd = /*company_cd*/0 and "
			+ "office_cd = /*office_cd*/0 and "
			+ "open_date >= /*open_date_start*/'00000000' and "
			+ "open_date <= /*open_date_end*/'00000000' "
		+ "group by "
			+ "goods_id ")
	@Arguments({ "company_cd", "office_cd", "open_date_start", "open_date_end" })
	public List<SalesTicketUsedDailySummaryDto> selectById(Integer companyCd, Integer officeCd, String openDateStart,
			String openDateEnd);

	/**
	 * @param salesTicketUsedDailySummaryDto
	 * @return
	 */
	public int insert(SalesTicketUsedDailySummaryDto salesTicketUsedDailySummaryDto);

	/**
	 * @param salesTicketUsedDailySummaryDto
	 * @return
	 */
	public int update(SalesTicketUsedDailySummaryDto salesTicketUsedDailySummaryDto);

	/**
	 * @param salesTicketUsedDailySummaryDto
	 * @return
	 */
	public int delete(SalesTicketUsedDailySummaryDto salesTicketUsedDailySummaryDto);

	/**
	 * 会社コード、オフィスコード、営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_ticket_used_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByCompanyCdOfficeCdOpenDate(Integer companyCd, Integer officeCd, String openDate);

}
