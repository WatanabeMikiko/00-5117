package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesStaffTicketUsedDailySummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 日別担当別販消化チケット集計
 * @author kakuta
 */
@S2Dao(bean=SalesStaffTicketUsedDailySummaryDto.class)
public interface SalesStaffTicketUsedDailySummaryDao {

	/**
	 * 
	 * @return
	 */
	public List<SalesStaffTicketUsedDailySummaryDto> selectAll();

	/**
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
			+ "sum(used_ticket_count) used_ticket_count, "
			+ "sum(used_ticket_price) used_ticket_price, "
			+ "sum(used_ticket_receivable) used_ticket_receivable "
		+ "FROM "
			+ "sales_staff_ticket_used_daily_summary "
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
	@Arguments({ "company_cd", "office_cd", "open_date_start","open_date_end", "ha_user_id"})
	public List<SalesStaffTicketUsedDailySummaryDto> selectById(Integer companyCd, Integer officeCd,
			String openDateStart, String openDateEnd, String haUserId);

	/**
	 * 主キーで取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param haUserId
	 * @param goodsId
	 * @return
	 */
	@Arguments({"company_cd", "office_cd", "open_date", "ha_user_id", "goods_id"})
	public SalesStaffTicketUsedDailySummaryDto selectByPKey(Integer companyCd ,Integer officeCd ,String openDate, String haUserId, String goodsId);

	/**
	 * 
	 * @param salesStaffTicketUsedDailySummaryDto
	 * @return
	 */
	public int insert(
			SalesStaffTicketUsedDailySummaryDto salesStaffTicketUsedDailySummaryDto);

	/**
	 * @author kakuta
	 * 
	 * @param salesStaffTicketUsedDailySummaryDto
	 * @return
	 */
	public int update(
			SalesStaffTicketUsedDailySummaryDto salesStaffTicketUsedDailySummaryDto);

	/**
	 * @author kakuta
	 * 
	 * @param salesStaffTicketUsedDailySummaryDto
	 * @return
	 */
	@Sql("delete from sales_staff_ticket_used_daily_summary")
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
				"sales_staff_ticket_used_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByCompanyCdOfficeCdOpenDate(Integer companyCd, Integer officeCd, String openDate);

}
