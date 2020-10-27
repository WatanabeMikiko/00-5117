/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesGoodsWorkDailySummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 日別業務商品集計 Dao
 * @author a.satou
 *
 */
@S2Dao(bean=SalesGoodsWorkDailySummaryDto.class)
public interface SalesGoodsWorkDailySummaryDao {

	/**
	 * @return
	 */
	public SalesGoodsWorkDailySummaryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param goodsWorkId
	 * @param openDate
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "goods_work_id", "open_date" })
	public SalesGoodsWorkDailySummaryDto selectById(Integer companyCd, Integer officeCd, String goodsWorkId,
			String openDate);

	/**
	 * 指定された店舗の日別業務商品集計 取得
	 * @author a.satou
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(
		"SELECT " +
			"a.company_cd " +
			", a.office_cd " +
			", a.gwd_goods_work_id as goodsWorkId " +
			", a.goods_in_out_date as openDate " +
			", a.gw_goods_work_name  as goodsWorkName " +
			", a.gw_goods_group_work  as goodsGroupWork " +
			", a.goods_group_name as goodsGroupWorkName " +
			", a.usage_count_dsp_order " +
			", a.goods_out_cnt " +
			", COALESCE(b.sal_head_count, 0) as headCount " +
		"FROM ( " +
			"SELECT DISTINCT " +
				"gwd.company_cd, " +
				"gwd.office_cd, " +
				"gwd.gwd_goods_work_id, " +
				"gwd.usage_count_dsp_order, " +
				"gw.gw_goods_group_work, " +
				"gw.gw_goods_work_name, " +
				"gio.goods_in_out_date, " +
				"gio.goods_group_name, " +
				"gio.goods_out_cnt " +
			"FROM goods_work_details gwd " +
			"INNER JOIN goods_work gw " +
				"ON gw.company_cd = gwd.company_cd " +
				"AND gw_goods_work_id = gwd_goods_work_id " +
			"INNER JOIN goods_in_out gio " +
				"ON gwd.company_cd = gio.company_cd " +
				"AND gwd.office_cd = gio.office_cd " +
				"AND gw.gw_goods_group_work = gio.goods_group " +
			"WHERE " +
				"gwd.company_cd = /*companyCd*/ " +
				"AND gwd.office_cd = /*officeCd*/ " +
				"AND tochar(gio.goods_in_out_date, 'YYYYMMDD') = /*openDate*/ " +
				"AND gwd.usage_count_kbn = true " +
		") a " +
		"LEFT JOIN ( " +
			"SELECT " +
				"c1.company_cd " +
				", count(1) as sal_head_count " +
				", c1.office_cd " +
				", c1.goods_id " +
				", c1.goods_work_id " +
			"FROM ( " +
				"SELECT " +
					"s.company_cd " +
					", s.office_cd " +
					", s.sal_head_count " +
					", s.sal_open_date " +
					", sd.sad_goods_id " +
				"FROM sales s " +
				"INNER JOIN sales_details sd " +
					"ON sd.company_cd = /*companyCd*/ " +
					"AND sd.office_cd = /*officeCd*/ " +
					"AND sd.office_cd = s.office_cd " +
					"AND sd.sad_term_id = s.sal_term_id " +
					"AND sd.sales_no = s.sales_no " +
				"WHERE s.company_cd = /*companyCd*/ " +
					"AND s.office_cd = /*officeCd*/ " +
					"AND s.sal_open_date = /*openDate*/ " +
				"GROUP BY s.company_cd, s.office_cd, s.sal_head_count, s.sal_open_date, sd.sad_goods_id " +
				") a1 " +
				"LEFT JOIN ( " +
					"SELECT " +
						"a.company_cd " +
						", a.gds_goods_id " +
					"FROM ( " +
						"SELECT " +
							"g.company_cd " +
							", g.gds_goods_id " +
						"FROM goods g " +
						"WHERE g.company_cd = /*companyCd*/ " +
						")a " +
						"GROUP BY a.company_cd, a.gds_goods_id " +
				") b1 " +
				"ON b1.company_cd = a1.company_cd " +
				"AND b1.gds_goods_id = a1.sad_goods_id " +
				"LEFT JOIN ( " +
					"SELECT " +
						"a.company_cd " +
						", a.goods_id " +
						", a.office_cd " +
						", a.goods_work_id " +
					"FROM ( " +
						"SELECT " +
							"gwl.company_cd " +
							", gwl.goods_id " +
							", gwl.office_cd " +
							", gwl.goods_work_id " +
						"FROM goods_work_link gwl " +
						"INNER JOIN goods_work gw " +
							"ON gw.company_cd = gwl.company_cd " +
							"AND gw.gw_goods_work_id = gwl.goods_work_id " +
						"WHERE " +
							"gwl.company_cd = /*companyCd*/ " +
							"AND gwl.office_cd = /*officeCd*/ " +
						") a " +
					"GROUP BY a.company_cd, a.goods_id, a.office_cd, a.goods_work_id " +
				")c1 " +
				"ON c1.company_cd = a1.company_cd " +
				"AND c1.office_cd = a1.office_cd " +
				"AND c1.goods_id = a1.sad_goods_id " +
			"GROUP BY c1.company_cd, c1.office_cd, c1.goods_id, c1.goods_work_id " +
		")  b " +
		"ON b.company_cd = a.company_cd " +
		"AND b.office_cd = a.office_cd " +
		"AND b.goods_work_id = a.gwd_goods_work_id " +
		"ORDER BY a.usage_count_dsp_order "
		)
	@Arguments( { "companyCd", "officeCd", "openDate"})
	public List<SalesGoodsWorkDailySummaryDto> selectGoodsWorkDailySummary(Integer companyCd, Integer officeCd, String openDate);

	/**
	 * 日別業務商品 リスト 取得
	 * @author a.satou
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(
			  " SELECT s.company_cd"
			+       ", s.office_cd"
			+       ", s.goods_work_id"
			+       ", s.open_date"
			+       ", s.goods_work_name"
			+       ", s.goods_group_work"
			+       ", s.goods_group_work_name"
			+       ", s.usage_count_dsp_order"
			+       ", s.goods_out_cnt"
			+       ", s.head_count"
			+       ", s.head_count_flag"
			+   " FROM sales_goods_work_daily_summary s"
			+  " WHERE s.company_cd = /*companyCd*/"
			+    " AND s.office_cd = /*officeCd*/"
			+    " AND s.open_date BETWEEN /*startDate*/ AND /*endDate*/"
			+  " ORDER BY"
			+        " s.open_date"
			+       ", s.usage_count_dsp_order"
			+       ", s.goods_work_id"
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate"})
	public List<SalesGoodsWorkDailySummaryDto> selectGoodsWorkDailySummaryList(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 業務商品名リスト 取得
	 * @author a.satou
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			  " SELECT s.company_cd"
			+       ", s.office_cd"
			+       ", s.goods_work_id"
			+       ", s.goods_work_name"
			+       ", s.goods_group_work"
			+       ", s.goods_group_work_name"
			+       ", s.usage_count_dsp_order"
			+       ", BOOL_OR(s.head_count_flag) AS head_count_flag"
			+   " FROM sales_goods_work_daily_summary s"
			+  " WHERE s.company_cd = /*companyCd*/"
			+    " AND s.office_cd = /*officeCd*/"
			+    " AND s.open_date BETWEEN /*startDate*/ AND /*endDate*/"
			+  " GROUP BY"
			+        " s.company_cd"
			+       ", s.office_cd"
			+       ", s.goods_work_id"
			+       ", s.goods_work_name"
			+       ", s.goods_group_work"
			+       ", s.goods_group_work_name"
			+       ", s.usage_count_dsp_order"
			+  " ORDER BY"
			+        " s.usage_count_dsp_order"
			+       ", s.goods_work_id"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public List<SalesGoodsWorkDailySummaryDto> selectGoodsWorkSummaryNameList(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 主キーで削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_goods_work_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ "
		)
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByDate(Integer companyCd,Integer officeCd, String openDate);

	/**
	 * @param salesGoodsWorkDailySummaryDto
	 * @return
	 */
	public int insert(SalesGoodsWorkDailySummaryDto salesGoodsWorkDailySummaryDto);

	/**
	 * @param salesGoodsWorkDailySummaryDto
	 * @return
	 */
	public int update(SalesGoodsWorkDailySummaryDto salesGoodsWorkDailySummaryDto);

	/**
	 * @param salesGoodsWorkDailySummaryDto
	 * @return
	 */
	public int delete(SalesGoodsWorkDailySummaryDto salesGoodsWorkDailySummaryDto);

}
