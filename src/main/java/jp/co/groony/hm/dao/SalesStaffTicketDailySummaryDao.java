package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesStaffTicketDailySummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 日別担当別販売チケット集計DAO
 * @author kakuta
 */
@S2Dao(bean=SalesStaffTicketDailySummaryDto.class)
public interface SalesStaffTicketDailySummaryDao {

	/**
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param haUserId
	 * @param goodsId
	 * @return
	 */
	@Sql("SELECT "
			 + "goods_id, "
			 + "goods_group, "
			 + "max(sell_ticket_name) sell_ticket_name, "
			 + "sum(sell_ticket_sales) sell_ticket_sales, "
			 + "sum(cash_sales) cash_sales, "
			 + "sum(credit_sales) credit_sales, "
			 + "sum(ticket_sell_sales) ticket_sell_sales "
		+ "FROM "
			 + "sales_staff_ticket_daily_summary "
		 + "WHERE "
			 + "company_cd = /*company_cd*/0 AND "
			 + "office_cd = /*office_cd*/0 AND "
			 + "open_date >= /*open_date_start*/'00000000' AND "
			 + "open_date <= /*open_date_end*/'00000000' AND "
			 + "ha_user_id = /*ha_user_id*/'0' "
		 + "GROUP BY "
			 + "goods_id, "
			 + "goods_group "
		 + "ORDER BY "
			 + "goods_id, "
			 + "goods_group ")
	@Arguments({ "company_cd", "office_cd", "open_date_start", "open_date_end", "ha_user_id"})
	public List<SalesStaffTicketDailySummaryDto> selectById(Integer companyCd, Integer officeCd,
			String openDateStart, String openDateEnd, String haUserId);

	/**
	 * 
	 * @param salesStaffTicketDailySummaryDto
	 * @return
	 */
	public int insert(
			SalesStaffTicketDailySummaryDto salesStaffTicketDailySummaryDto);

	/**
	 * 
	 * @param salesStaffTicketDailySummaryDto
	 * @return
	 */
	public int update(
			SalesStaffTicketDailySummaryDto salesStaffTicketDailySummaryDto);

	/**
	 * 
	 * @param salesStaffTicketDailySummaryDto
	 * @return
	 */
	@Sql("DELETE FROM sales_staff_ticket_daily_summary")
	public int delete();

	/**
	 * 会社コード、オフィスコード、営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_staff_ticket_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByCompanyCdOfficeCdOpenDate(Integer companyCd, Integer officeCd, String openDate);

}
