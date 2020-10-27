/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesGroupDailySummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author s.miki
 *
 */
@S2Dao(bean=SalesGroupDailySummaryDto.class)
public interface SalesGroupDailySummaryDao {

	/**
	 * @return
	 */
	public SalesGroupDailySummaryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param goodsGroup
	 * @return
	 */
	@Sql(
		"SELECT sgds.* " +
		"FROM (" +
		"select "
			+ "goods_group, "
			+ "max(sell_group_name) sell_group_name, "
			+ "sum(sell_group_sales) sell_group_sales, "
			+ "sum(sell_group_sales_tax) sell_group_sales_tax, "
			+ "sum(sell_group_charge_tickets_used) sell_group_charge_tickets_used, "
			+ "sum(sell_group_count) sell_group_count, "
			+ "sum(sell_group_course_tickets_used) sell_group_course_tickets_used, "
			+ "sum(sell_group_kumi_count) sell_group_kumi_count "
		+ "from "
			+ "sales_group_daily_summary "
		+ "where "
			+ "company_cd = /*company_cd*/0 and "
			+ "office_cd = /*office_cd*/0 and "
			+ "open_date >= /*open_date_start*/'00000000' and "
			+ "open_date <= /*open_date_end*/'00000000' "
		+ "group by "
			+ "goods_group " +
		") sgds " +
		"LEFT JOIN ( " +
		"  SELECT " +
		"    ggop.goods_group " +
		"    ,ggop.dsp_order " +
		"  FROM ( " +
		"    SELECT " +
		"      ggop.goods_group AS goods_group " +
		"      ,MAX(ggop.op_start_date) AS op_start_date " +
		"    FROM goods_group_of_period ggop " +

		"    INNER JOIN tenpo_group_mapping tgm " +
		"    ON ggop.tenpo_group_no = tgm.tenpo_group_no " +

		"    WHERE ggop.company_cd = /*company_cd*/ " +
		"    AND tgm.office_cd = /*office_cd*/ " +
		"    AND ggop.op_start_date <= TO_DATE(/*open_date_end*/, 'YYYYMMDD') "+
		"    AND ggop.op_end_date > TO_DATE(/*open_date_start*/, 'YYYYMMDD') " +
		"    GROUP BY ggop.goods_group " +
		"  ) grpkey " +

		"  INNER JOIN goods_group_of_period ggop " +
		"  ON ggop.company_cd = /*company_cd*/ " +
		"  AND ggop.goods_group = grpkey.goods_group " +
		"  AND ggop.op_start_date = grpkey.op_start_date " +
		") gg " +
		"ON sgds.goods_group = gg.goods_group " +
		"ORDER BY gg.dsp_order "
	)
	@Arguments({ "company_cd", "office_cd", "open_date_start", "open_date_end" })
	public List<SalesGroupDailySummaryDto> selectById(Integer companyCd, Integer officeCd, String openDateStart, String openDateEnd);

	/**
	 * @param salesGroupDailySummaryDto
	 * @return
	 */
	public int insert(SalesGroupDailySummaryDto salesGroupDailySummaryDto);

	/**
	 * @param salesGroupDailySummaryDto
	 * @return
	 */
	public int update(SalesGroupDailySummaryDto salesGroupDailySummaryDto);

	/**
	 * @param salesGroupDailySummaryDto
	 * @return
	 */
	public int delete(SalesGroupDailySummaryDto salesGroupDailySummaryDto);

	/**
	 * 会社コード、オフィスコード、営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_group_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByCompanyCdOfficeCdOpenDate(Integer companyCd, Integer officeCd, String openDate);

	/**
	 * 部門ごとの売上を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param openDateStart
	 * @param openDateEnd
	 * @return
	 */
	@Sql(" SELECT " +
			"    sgds.section_cd " +
			"   ,gs.section_name " +
			"   ,COALESCE(sell_group_sales, 0) AS sell_group_sales " +
			"   ,COALESCE(sell_group_sales_tax, 0) AS sell_group_sales_tax " +
			" FROM " +
			" ( " +
			" 	SELECT " +
			" 	    gg.section_cd " +
			" 	   ,SUM(sgds.sell_group_sales) AS sell_group_sales " +
			" 	   ,SUM(sgds.sell_group_sales_tax) AS sell_group_sales_tax " +
			" 	FROM " +
			" 	 sales_group_daily_summary sgds " +
			" 	INNER JOIN goods_group gg ON " +
			" 	 sgds.company_cd = gg.company_cd " +
			" 	AND sgds.goods_group = gg.goods_group " +
			" 	WHERE " +
			" 	 sgds.company_cd = /*company_cd*/ " +
			" 	AND sgds.office_cd = /*office_cd*/ " +
			" 	AND sgds.open_date >= /*open_date_start*/'00000000' " +
			" 	AND sgds.open_date <= /*open_date_end*/'00000000' " +
			" 	GROUP BY  " +
			" 	 gg.section_cd " +
			" ) sgds " +
			" INNER JOIN goods_section gs ON " +
			"  sgds.section_cd = gs.section_cd " +
			" ORDER BY  " +
			"  gs.dsp_order ASC ")
	@Arguments({ "company_cd", "office_cd", "open_date_start", "open_date_end" })
	public List<SalesGroupDailySummaryDto> selectBySection(Integer companyCd, Integer officeCd, String openDateStart, String openDateEnd);

}
