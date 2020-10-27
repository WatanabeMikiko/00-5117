/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesCompanyGroupDailySummaryDto;
import jp.co.groony.hm.dto.SalesGroupDailySummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author s.miki
 *
 */
@S2Dao(bean=SalesCompanyGroupDailySummaryDto.class)
public interface SalesCompanyGroupDailySummaryDao {

	/**
	 * @return
	 */
	public SalesCompanyGroupDailySummaryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param goodsGroup
	 * @return
	 */
	@Sql("select "
			+ "goods_group, "
			+ "max(sell_group_name) sell_group_name, "
			+ "sum(sell_group_sales) sell_group_sales, "
			+ "sum(sell_group_sales_tax) sell_group_sales_tax "
		+ "from "
			+ "sales_company_group_daily_summary "
		+ "where "
			+ "company_cd = /*company_cd*/0 and "
			+ "office_cd = /*office_cd*/0 and "
			+ "open_date >= /*open_date_start*/'00000000' and "
			+ "open_date <= /*open_date_end*/'00000000' "
		+ "group by "
			+ "goods_group "
		+ "order by "
			+ "goods_group ")
	@Arguments({ "company_cd", "office_cd", "open_date_start", "open_date_end" })
	public List<SalesCompanyGroupDailySummaryDto> selectById(Integer companyCd, Integer officeCd, String openDateStart,
			String openDateEnd);

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param goodsGroup
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "open_date", "goods_group" })
	public List<SalesGroupDailySummaryDto> selectById2(Integer companyCd, Integer officeCd, String openDate,
			String goodsGroup);

	/**
	 * @param salesCompanyGroupDailySummaryDto
	 * @return
	 */
	public int insert(SalesCompanyGroupDailySummaryDto salesCompanyGroupDailySummaryDto);

	/**
	 * @param salesCompanyGroupDailySummaryDto
	 * @return
	 */
	public int update(SalesCompanyGroupDailySummaryDto salesCompanyGroupDailySummaryDto);

	/**
	 * @param salesCompanyGroupDailySummaryDto
	 * @return
	 */
	public int delete(SalesCompanyGroupDailySummaryDto salesCompanyGroupDailySummaryDto);

	/**
	 * 会社コード、オフィスコード、営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_company_group_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByCompanyCdOfficeCdOpenDate(Integer companyCd, Integer officeCd, String openDate);

}
