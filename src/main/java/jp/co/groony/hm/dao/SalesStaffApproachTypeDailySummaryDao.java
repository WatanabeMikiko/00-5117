package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesStaffApproachTypeDailySummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 日別担当別アプローチ集計DAO
 * @author kakuta
 */
@S2Dao(bean=SalesStaffApproachTypeDailySummaryDto.class)
public interface SalesStaffApproachTypeDailySummaryDao {

	/**
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param approachGoodsId
	 * @return
	 */
	@Sql("SELECT "
			+ "approach_goods_id, "
			+ "max(goods_name) goods_name, "
			+ "sum(approach_count) approach_count, "
			+ "sum(contracts_count) contracts_count, "
			+ "sum(not_contracts_count) not_contracts_count "
		+ "FROM "
			+ "sales_staff_approach_type_daily_summary "
		+ "WHERE "
			+ "company_cd = /*company_cd*/0 AND "
			+ "office_cd = /*office_cd*/0 AND "
			+ "open_date >= /*open_date_start*/'00000000' AND "
			+ "open_date <= /*open_date_end*/'00000000' AND "
			+ "ha_user_id = /*ha_user_id*/'0' "
		+ "GROUP BY "
			+ "approach_goods_id "
		+ "ORDER BY "
			+ "approach_goods_id ")
	@Arguments({ "company_cd", "office_cd", "open_date_start", "open_date_end",  "ha_user_id" })
	public List<SalesStaffApproachTypeDailySummaryDto> selectById(Integer companyCd, Integer officeCd,
			String openDateStart, String openDateEnd, String haUserId);

	/**
	 * 
	 * @param salesStaffApproachTypeDailySummaryDto
	 * @return
	 */
	public int insert(
			SalesStaffApproachTypeDailySummaryDto salesStaffApproachTypeDailySummaryDto);

	/**
	 * 
	 * @param salesStaffApproachTypeDailySummaryDto
	 * @return
	 */
	public int update(
			SalesStaffApproachTypeDailySummaryDto salesStaffApproachTypeDailySummaryDto);

	/**
	 * 
	 * @param salesStaffApproachTypeDailySummaryDto
	 * @return
	 */
	@Sql("delete from sales_staff_approach_type_daily_summary")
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
				"sales_staff_approach_type_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByCompanyCdOfficeCdOpenDate(Integer companyCd, Integer officeCd, String openDate);

}
