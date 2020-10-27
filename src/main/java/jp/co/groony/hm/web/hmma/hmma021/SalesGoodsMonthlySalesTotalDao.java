/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Date;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 商品別売上月報DAO
 * @author kaktua
 */
@S2Dao(bean=SalesGoodsMonthlySalesTotalDto.class)
public interface SalesGoodsMonthlySalesTotalDao {

	/**
	 * 商品別売上月報取得
	 * @return
	 */
	@Sql(
		"SELECT " +
		"  tgm.company_cd, " +
		"  tgm.office_cd, " +
		"  tgm.tenpo_group_no, " +
		"  g.gds_goods_id, " +
		"  g.gds_public_goods_cd, " +
		"  g.gds_goods_name, " +
		"  gst.gmt_month, " +
		"  gst.gmt_amount, " +
		"  gst.gmt_sale_price, " +
		"  gst.gmt_head_count, " +
		"  gst.gdt_date, " +
		"  gst.gdt_amount " +
		"FROM ( " +
		"  SELECT tgm.company_cd, tgm.office_cd, tgm.tenpo_group_no " +
		"  FROM tenpo_group_mapping tgm " +
		"  WHERE tgm.company_cd = /*companyCd*/ " +
		"  AND tgm.office_cd = /*officeCd*/ " +
		") tgm " +

		"INNER JOIN ( " +
		"  SELECT gop1.* " +
		"  FROM goods_of_period gop1 " +

		"  INNER JOIN ( " +
		"    SELECT company_cd, gds_goods_id, MAX(op_start_date) AS op_start_date " +
		"    FROM goods_of_period " +
		"    WHERE company_cd = /*companyCd*/ " +
		"    AND op_start_date <= /*edDate*/ " +
		"    AND (op_end_date >= /*stDate*/ OR op_end_date = '9999-12-31 00:00:00') " +
		"    GROUP BY company_cd, gds_goods_id " +
		"  ) gop2 " +
		"  ON gop1.company_cd = gop2.company_cd " +
		"  AND gop1.gds_goods_id = gop2.gds_goods_id " +
		"  AND gop1.op_start_date = gop2.op_start_date" +
		") g " +
		"ON tgm.company_cd = g.company_cd " +
		"AND tgm.tenpo_group_no = g.tenpo_group_no " +

		"LEFT JOIN ( " +
		"  SELECT gmst.company_cd, gmst.office_cd, gmst.gmt_goods_id, gmst.gmt_month, gdst.gdt_date, " +
		"         gmst.gmt_amount, gmst.gmt_sale_price, gmst.gmt_head_count, " +
		"         gdst.gdt_amount " +
		"  FROM (SELECT company_cd, office_cd, gmt_goods_id, gmt_month, " +
		"               SUM(gmt_amount) AS gmt_amount, SUM(gmt_sale_price) AS gmt_sale_price, SUM(gmt_head_count) AS gmt_head_count " +
		"        FROM goods_monthly_sales_totale " +
		"        WHERE company_cd = /*companyCd*/ " +
		"        AND gmt_month BETWEEN /*stMonth*/ AND /*edMonth*/ " +
		"        GROUP BY company_cd, office_cd, gmt_goods_id, gmt_month " +
		"       ) gmst "  +

		"  INNER JOIN (SELECT company_cd, office_cd, gdt_goods_id, gdt_date, " +
		"                     SUM(gdt_amount) AS gdt_amount " +
		"              FROM goods_daily_sales_totale " + 
		"              WHERE company_cd = /*companyCd*/ " +
		"              AND gdt_date BETWEEN /*stDate*/ AND /*edDate*/ " +
		"              GROUP BY company_cd, office_cd, gdt_goods_id, gdt_date " +
		"             ) gdst "+

		"  ON gmst.company_cd = gdst.company_cd " +
		"  AND gmst.office_cd = gdst.office_cd " +
		"  AND gmst.gmt_goods_id = gdst.gdt_goods_id " +

		"  ORDER BY gmst.company_cd, gmst.office_cd, gmst.gmt_goods_id, gmst.gmt_month, gdst.gdt_date " +
		") gst " +
		"ON g.company_cd = gst.company_cd " +
		"AND g.gds_goods_id = gst.gmt_goods_id " +
		"AND tgm.company_cd = gst.company_cd " +
		"AND tgm.office_cd = gst.office_cd " +

		"ORDER BY COALESCE(g.gds_public_goods_cd, ''), g.gds_goods_name_kana, g.gds_goods_name, g.gds_goods_id, gst.gmt_month, gst.gdt_date "
	)
	@Arguments( { "companyCd", "officeCd", "stMonth", "edMonth", "stDate", "edDate" })
	public List<SalesGoodsMonthlySalesTotalDto> selectTotal( Integer companyCd, Integer officeCd, String stMonth, String edMonth, Date stDate, Date edDate );

	/**
	 * 商品グループ別売上月報取得
	 * @return
	 */
	@Sql(
		"SELECT " +
		"  tgm.company_cd, " +
		"  tgm.office_cd, " +
		"  tgm.tenpo_group_no, " +
		"  gg.goods_group, " +
		"  gg.goods_group_name, " +
		"  gst.gmt_month, " +
		"  gst.gmt_amount," +
		"  gst.gmt_sale_price, " +
		"  gst.gmt_head_count, " +
		"  gst.gdt_date, " +
		"  gst.gdt_amount " +
		"FROM ( " +
		"	SELECT tgm.company_cd, tgm.office_cd, tgm.tenpo_group_no " +
		"	FROM tenpo_group_mapping tgm " +
		"	WHERE tgm.company_cd = /*companyCd*/ " +
		"	AND tgm.office_cd = /*officeCd*/ " +
		") tgm " +

		"INNER JOIN ( " +
		"  SELECT ggop1.* " +
		"  FROM goods_group_of_period ggop1 " +

		"  INNER JOIN ( " +
		"    SELECT company_cd, goods_group, MAX(op_start_date) AS op_start_date " +
		"    FROM goods_group_of_period " +
		"    WHERE company_cd = /*companyCd*/ " +
		"    AND op_start_date <= /*edDate*/ " +
		"    AND (op_end_date >= /*stDate*/ OR op_end_date = '9999-12-31 00:00:00') " +
		"    GROUP BY company_cd, goods_group " +
		"  ) ggop2 " +
		"  ON ggop1.company_cd = ggop2.company_cd " +
		"  AND ggop1.goods_group = ggop2.goods_group " +
		"  AND ggop1.op_start_date = ggop2.op_start_date) gg " +
		"ON tgm.company_cd = gg.company_cd " +
		"AND tgm.tenpo_group_no = gg.tenpo_group_no " +

		"LEFT JOIN ( " +
		"  SELECT gmst.*, gdst.gdt_date, gdst.gdt_amount " +
		"  FROM ( " +
		"    SELECT " +
		"      company_cd, office_cd, gmt_goods_group, gmt_month " +
		"      ,SUM(gmt_amount) AS gmt_amount " +
		"      ,SUM(gmt_sale_price) AS gmt_sale_price " +
		"      ,SUM(gmt_head_count) AS gmt_head_count " +
		"    FROM goods_monthly_sales_totale " +
		"    WHERE company_cd = /*companyCd*/ " +
		"    AND office_cd = /*officeCd*/ " +
		"    AND gmt_month BETWEEN /*stMonth*/ AND /*edMonth*/ " +
		"    GROUP BY company_cd, office_cd, gmt_goods_group, gmt_month " +
		"  ) gmst " +

		"  INNER JOIN ( " +
		"    SELECT " +
		"      company_cd, office_cd, gdt_goods_group, gdt_date " +
		"      ,SUM(gdt_amount) AS gdt_amount " +
		"      ,SUM(gdt_sale_price) AS gdt_sale_price " +
		"    FROM goods_daily_sales_totale " +
		"    WHERE company_cd = /*companyCd*/ " +
		"    AND office_cd = /*officeCd*/ " +
		"    AND gdt_date BETWEEN /*stDate*/ AND /*edDate*/ " +
		"    GROUP BY company_cd, office_cd, gdt_goods_group, gdt_date " +
		"  ) gdst " +

		"  ON gmst.company_cd = gdst.company_cd " +
		"  AND gmst.office_cd = gdst.office_cd " +
		"  AND gmst.gmt_goods_group = gdst.gdt_goods_group " +

		"  WHERE gmst.company_cd = /*companyCd*/ " +
		"  ORDER BY gmst.company_cd, gmst.office_cd, gmst.gmt_goods_group, gmst.gmt_month, gdst.gdt_date " +
		") gst " +
		"ON gg.company_cd = gst.company_cd " +
		"AND gg.goods_group = gst.gmt_goods_group " +
		"AND tgm.company_cd = gst.company_cd " +
		"AND tgm.office_cd = gst.office_cd " +

		"ORDER BY gg.dsp_order, gg.goods_group_name, gg.goods_group, gst.gmt_month, gst.gdt_date "
	)
	@Arguments( { "companyCd", "officeCd", "stMonth", "edMonth", "stDate", "edDate" })
	public List<SalesGoodsMonthlySalesTotalDto> selectGroupTotal( Integer companyCd, Integer officeCd, String stMonth, String edMonth, Date stDate, Date edDate );
}
