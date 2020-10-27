/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesApproachTypeDailySummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author s.miki
 *
 */
@S2Dao(bean=SalesApproachTypeDailySummaryDto.class)
public interface SalesApproachTypeDailySummaryDao {

	/**
	 * @return
	 */
	public SalesApproachTypeDailySummaryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param approachGoodsId
	 * @return
	 */
	@Sql("select "
			+ "approach_goods_id, "
			+ "max(goods_name) goods_name, "
			+ "sum(approach_count) approach_count, "
			+ "sum(contracts_count) contracts_count, "
			+ "sum(not_contracts_count) not_contracts_count "
		+ "from "
			+ "sales_approach_type_daily_summary "
		+ "where "
		+ "company_cd = /*company_cd*/0 and "
		+ "office_cd = /*office_cd*/0 and "
			+ "open_date >= /*open_date_start*/'00000000' and "
			+ "open_date <= /*open_date_end*/'00000000' "
		+ "group by "
			+ "approach_goods_id "
		+ "order by "
			+ "approach_goods_id ")
	@Arguments({ "company_cd", "office_cd", "open_date_start", "open_date_end" })
	public List<SalesApproachTypeDailySummaryDto> selectById(Integer companyCd, Integer officeCd, String openDateStart,
			String openDateEnd);

	/**
	 * @param salesApproachTypeDailySummaryDto
	 * @return
	 */
	public int insert(SalesApproachTypeDailySummaryDto salesApproachTypeDailySummaryDto);

	/**
	 * @param salesApproachTypeDailySummaryDto
	 * @return
	 */
	public int update(SalesApproachTypeDailySummaryDto salesApproachTypeDailySummaryDto);

	/**
	 * @param salesApproachTypeDailySummaryDto
	 * @return
	 */
	public int delete(SalesApproachTypeDailySummaryDto salesApproachTypeDailySummaryDto);

	/**
	 * 会社コード、オフィスコード、営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_approach_type_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByCompanyCdOfficeCdOpenDate(Integer companyCd, Integer officeCd, String openDate);

}
