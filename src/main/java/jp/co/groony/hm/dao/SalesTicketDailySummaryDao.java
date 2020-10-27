/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesTicketDailySummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author s.miki
 *
 */
@S2Dao(bean=SalesTicketDailySummaryDto.class)
public interface SalesTicketDailySummaryDao {

	/**
	 * @return
	 */
	public SalesTicketDailySummaryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param goodsId
	 * @return
	 */
	@Sql("SELECT "
			+ "goods_id, "
			+ "goods_group, "
			+ "MAX(sell_ticket_name) sell_ticket_name, "
			+ "SUM(sell_ticket_sales) sell_ticket_sales, "
			+ "SUM(cash_sales) cash_sales, "
			+ "SUM(credit_sales) credit_sales, "
			+ "SUM(ticket_sell_sales) ticket_sell_sales, "
			+ "SUM(new_customert_sales) new_customert_sales, "
			+ "SUM(repeat_customert_sales) repeat_customert_sales, "
			+ "SUM(sex_female_sales) sex_female_sales, "
			+ "SUM(sex_man_sales) sex_man_sales, "
			+ "SUM(sex_other_sales) sex_other_sales, "
			+ "SUM(sell_ticket_sales_tax) sell_ticket_sales_tax "
		+ "FROM "
			+ "sales_ticket_daily_summary "
		+ "WHERE "
			+ "company_cd = /*company_cd*/0 AND "
			+ "office_cd = /*office_cd*/0 AND "
			+ "open_date >= /*open_date_start*/'00000000' AND "
			+ "open_date <= /*open_date_end*/'00000000' "
		+ "GROUP BY "
			+ "goods_id, "
			+ "goods_group ")
	@Arguments({ "company_cd", "office_cd", "open_date_start", "open_date_end" })
	public List<SalesTicketDailySummaryDto> selectById(Integer companyCd, Integer officeCd, String openDateStart, String openDateEnd);

	/**
	 * @param salesTicketDailySummaryDto
	 * @return
	 */
	public int insert(SalesTicketDailySummaryDto salesTicketDailySummaryDto);

	/**
	 * @param salesTicketDailySummaryDto
	 * @return
	 */
	public int update(SalesTicketDailySummaryDto salesTicketDailySummaryDto);

	/**
	 * @param salesTicketDailySummaryDto
	 * @return
	 */
	public int delete(SalesTicketDailySummaryDto salesTicketDailySummaryDto);

	/**
	 * 会社コード、オフィスコード、営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_ticket_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByCompanyCdOfficeCdOpenDate(Integer companyCd, Integer officeCd, String openDate);

}
