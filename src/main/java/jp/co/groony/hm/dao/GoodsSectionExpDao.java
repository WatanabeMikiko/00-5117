/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsSectionExpDto;

/**
 * 商品部門拡張Dao
 * @author hyamada
 *
 */
@S2Dao(bean=GoodsSectionExpDto.class)
public interface GoodsSectionExpDao {

	/**
	 * 月間日別商品グループ別売上取得
	 * @param skey　:会社コード　店舗グループNO　集計月の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"gs.section_cd, " +
				"gs.dsp_order, " +
				"to_timestamp(day.open_date,'" + HmConst.FORMAT_YYYYMMDD + "') AS gseOpenDate, " +
				"/*IF isZeinuki != null && isZeinuki*/" +
					"COALESCE(salg.goods_total,0) - COALESCE(salg.consumption_tax,0) AS gseSalTotal " +
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/" +
					"COALESCE(salg.goods_total,0) AS gseSalTotal " +
				"/*END*/" +
				", COALESCE(salg.consumption_tax, 0) AS gseConsumptionTax " +
				"FROM " +
				"(  " +
				"    SELECT " +
				"      gs.*  " +
				"    FROM " +
				"      goods_section gs  " +
				"    WHERE " +
				"      gs.company_cd = /*companyCd*/  " +
				"      AND EXISTS (  " +
				"        SELECT " +
				"          gg1.section_cd " +
				"          , gg1.company_cd  " +
				"        FROM " +
				"          goods_group gg1  " +
				"        WHERE " +
				"          gg1.company_cd = /*companyCd*/  " +
//全部門表示するのでコメントアウト
//				"          AND EXISTS (  " +
//				"            SELECT " +
//				"              *  " +
//				"            FROM " +
//				"              tenpo_group_mapping tgm1  " +
//				"              INNER JOIN tenpo_group_mapping tgm2  " +
//				"                ON tgm1.company_cd = tgm2.company_cd  " +
//				"                AND tgm1.office_cd = tgm2.office_cd  " +
//				"            WHERE " +
//				"              tgm1.company_cd = /*companyCd*/  " +
//				"              AND tgm1.tenpo_group_no = /*tenpoGroupNo*/  " +
//				"              AND tgm2.tenpo_group_no = gg1.tenpo_group_no " +
//				"          ) " +
				"          AND gs.company_cd = gg1.company_cd " +
				"          AND gs.section_cd = gg1.section_cd " +
				"      ) " +
				"  ) gs " +
			"CROSS JOIN (" +
				"SELECT " +
					"to_char(to_date(/*date*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * days_count),'" + HmConst.FORMAT_YYYYMMDD + "') AS open_date, " +
					"EXTRACT(DOW FROM to_date(/*date*/, 'YYYY-MM-DD') + (cast('1 days' AS INTERVAL) * days_count)) + 1 AS week_cd," +
					"(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM to_date(/*date*/, 'YYYY-MM-DD') + (cast('1 days' AS INTERVAL) * days_count)) + 1 ] AS week_text " +
				"FROM " +
					"days " +
				"WHERE " +
					"days_count < " +
						"case date_part('month', to_date(/*date*/, '" + HmConst.FORMAT_YYYYMMDD + "')) " +
							"when 1 then 31 " +
							"when 2 then " +
								"case date_part('doy', to_date(to_char(to_date(/*date*/, '" + HmConst.FORMAT_YYYYMMDD + "'), '" + HmConst.FORMAT_YYYY + "') || '/12/31', '" + HmConst.FORMAT_YYYYMMDD + "')) " +
									"when 365 then 28 " +
									"else 29 " +
								"end " +
							"when 3 then 31 " +
							"when 4 then 30 " +
							"when 5 then 31 " +
							"when 6 then 30 " +
							"when 7 then 31 " +
							"when 8 then 31 " +
							"when 9 then 30 " +
							"when 10 then 31 " +
							"when 11 then 30 " +
							"when 12 then 31 " +
						"end " +
			") AS day " +
			"LEFT JOIN (" +
				"SELECT " +
					"tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') AS open_date, " +
					"sag.section_cd, " +
					"SUM(sag.sag_goods_group_subtotal) AS goods_total " +
					", SUM(sag.consumption_tax) AS consumption_tax " +
				"FROM " +
					"sales sal " +
				"INNER JOIN (" +
				" SELECT  " +
				"    sd.company_cd " +
				"    ,sd.office_cd " +
				"    ,sd.sad_term_id as term_id " +
				"    ,sd.sales_no " +
				"    ,gs.section_cd AS section_cd " +
				"    ,sd.sad_sale_proceeds AS sag_goods_group_subtotal " +
				"    ,sdt.consumption_tax " +
				" FROM " +
				"  sales_details sd " +
				" INNER JOIN sales_details_tax sdt ON " +
				"   sd.company_cd = sdt.company_cd " +
				" AND sd.office_cd = sdt.office_cd " +
				" AND sd.sad_term_id = sdt.term_id " +
				" AND sd.sales_no = sdt.sales_no " +
				" AND sd.sales_details_no = sdt.sales_details_no " +
				" INNER JOIN goods g ON " +
				"   sd.sad_goods_id = g.gds_goods_id " +
				" INNER JOIN goods_group gg ON " +
				"    g.company_cd = gg.company_cd " +
				"   AND g.gds_goods_group = gg.goods_group " +
				" INNER JOIN goods_section gs ON " +
				"    gg.company_cd = gs.company_cd " +
				"   AND gg.section_cd = gs.section_cd " +
					") sag " +
				"ON " +
					"sal.company_cd = sag.company_cd " +
					"AND sal.sales_no = sag.sales_no " +
					"AND sal.office_cd = sag.office_cd " +
					"AND sal.sal_term_id = sag.term_id " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
//					"AND sal.sal_head_count <> 0 "+
					"AND tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = to_char(to_date(/*date*/,'" + HmConst.FORMAT_YYYYMMDD + "'),'" + HmConst.FORMAT_YYYYMM + "') " +
					"AND EXISTS ( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.company_cd = /*companyCd*/ " +
							"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND tgm.office_cd = sal.office_cd " +
					") " +
				"GROUP BY " +
					"tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "'),sag.section_cd " +
			") salg " +
			"ON " +
				"salg.section_cd = gs.section_cd " +
				"AND salg.open_date = day.open_date " +
			"ORDER BY " +
				"day.open_date ASC,gs.dsp_order ASC "
			)
	@Arguments( { "companyCd", "tenpoGroupNo", "date", "isZeinuki" })
	public List<GoodsSectionExpDto> selectGoodsSectionSalesMonth( Integer companyCd,Integer tenpoGroupNo, Timestamp date, Boolean isZeinuki );

	/**
	 * 年間月別商品グループ別売上取得
	 * @param skey　:会社コード　店舗グループNO　集計年の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"gs.section_cd, " +
				"gs.dsp_order, " +
				"to_timestamp(day.open_date,'" + HmConst.FORMAT_YYYYMM + "') AS gseOpenDate, " +
				"/*IF isZeinuki != null && isZeinuki*/" +
					"COALESCE(salg.goods_total,0) - COALESCE(salg.consumption_tax,0) AS gseSalTotal " +
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/" +
					"COALESCE(salg.goods_total,0) AS gseSalTotal " +
				"/*END*/" +
				"FROM " +
				"(  " +
				"    SELECT " +
				"      gs.*  " +
				"    FROM " +
				"      goods_section gs  " +
				"    WHERE " +
				"      gs.company_cd = /*companyCd*/  " +
				"      AND EXISTS (  " +
				"        SELECT " +
				"          gg1.section_cd " +
				"          , gg1.company_cd  " +
				"        FROM " +
				"          goods_group gg1  " +
				"        WHERE " +
				"          gg1.company_cd = /*companyCd*/  " +
//全部門表示するのでコメントアウト
//				"          AND EXISTS (  " +
//				"            SELECT " +
//				"              *  " +
//				"            FROM " +
//				"              tenpo_group_mapping tgm1  " +
//				"              INNER JOIN tenpo_group_mapping tgm2  " +
//				"                ON tgm1.company_cd = tgm2.company_cd  " +
//				"                AND tgm1.office_cd = tgm2.office_cd  " +
//				"            WHERE " +
//				"              tgm1.company_cd = /*companyCd*/  " +
//				"              AND tgm1.tenpo_group_no = /*tenpoGroupNo*/  " +
//				"              AND tgm2.tenpo_group_no = gg1.tenpo_group_no " +
//				"          ) " +
				"          AND gs.company_cd = gg1.company_cd " +
				"          AND gs.section_cd = gg1.section_cd " +
				"      ) " +
				"  ) gs " +
			"CROSS JOIN (" +
				"SELECT " +
					"to_char(cast(/*startOpenDate*/ AS date) + (cast('1 days' AS INTERVAL) * days_count),'" + HmConst.FORMAT_YYYYMM + "') AS open_date " +
				"FROM " +
					"days " +
				"WHERE " +
					"cast(/*startOpenDate*/ AS date) + (cast('1 days' AS INTERVAL) * days_count) <= cast(/*endOpenDate*/ AS date) " +
				"GROUP BY " +
					"open_date " +
				"ORDER BY " +
					"open_date ASC " +
			") AS day " +
			"LEFT JOIN (" +
				"SELECT " +
					"tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') AS open_date, " +
					"sag.section_cd, " +
					"SUM(sag.sag_goods_group_subtotal) AS goods_total " +
					", SUM(sag.consumption_tax) AS consumption_tax " +
				"FROM " +
					"sales sal " +
				"INNER JOIN (" +
					" SELECT  " +
					"    sd.company_cd " +
					"    ,sd.office_cd " +
					"    ,sd.sad_term_id as term_id " +
					"    ,sd.sales_no " +
					"    ,gs.section_cd AS section_cd " +
					"    ,sd.sad_sale_proceeds AS sag_goods_group_subtotal " +
					"    ,sdt.consumption_tax " +
					" FROM " +
					"  sales_details sd " +
					" INNER JOIN sales_details_tax sdt ON " +
					"   sd.company_cd = sdt.company_cd " +
					" AND sd.office_cd = sdt.office_cd " +
					" AND sd.sad_term_id = sdt.term_id " +
					" AND sd.sales_no = sdt.sales_no " +
					" AND sd.sales_details_no = sdt.sales_details_no " +
					" INNER JOIN goods g ON " +
					"   sd.sad_goods_id = g.gds_goods_id " +
					" INNER JOIN goods_group gg ON " +
					"    g.company_cd = gg.company_cd " +
					"   AND g.gds_goods_group = gg.goods_group " +
					" INNER JOIN goods_section gs ON " +
					"    gg.company_cd = gs.company_cd " +
					"   AND gg.section_cd = gs.section_cd " +
					") sag " +
				"ON " +
					"sal.company_cd = sag.company_cd " +
					"AND sal.sales_no = sag.sales_no " +
					"AND sal.office_cd = sag.office_cd " +
					"AND sal.sal_term_id = sag.term_id " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
//					"AND sal.sal_head_count <> 0 "+
					"AND cast(sal.sal_open_date AS date) >= cast(/*startOpenDate*/ AS date) " +
					"AND cast(sal.sal_open_date AS date) <= cast(/*endOpenDate*/ AS date) " +
					"AND EXISTS ( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.company_cd = /*companyCd*/ " +
							"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND tgm.office_cd = sal.office_cd " +
					") " +
				"GROUP BY " +
					"tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "'),sag.section_cd " +
			") salg " +
			"ON " +
				"salg.section_cd = gs.section_cd " +
				"AND salg.open_date = day.open_date " +
			"ORDER BY " +
				"day.open_date ASC,gs.dsp_order ASC "
			)
	@Arguments( { "companyCd", "tenpoGroupNo", "startOpenDate", "endOpenDate", "isZeinuki"})
	public List<GoodsSectionExpDto> selectGoodsSectionSalesYear( Integer companyCd,Integer tenpoGroupNo, Date startOpenDate, Date endOpenDate, Boolean isZeinuki);

	/**
	 * 日間時間帯別商品グループ別売上取得
	 * @param skey　:会社コード　オフィスコード　集計日
	 * @return
	 */
	@Sql(
			"SELECT " +
				"gs.section_cd, " +
				"gs.dsp_order, " +
				"timely.time AS gseTimely, " +
				"/*IF isZeinuki != null && isZeinuki*/" +
					"COALESCE(salg.goods_total,0) - COALESCE(salg.consumption_tax,0) AS gseSalTotal " +
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/" +
					"COALESCE(salg.goods_total,0) AS gseSalTotal " +
				"/*END*/" +
			"FROM " +
			"(  " +
			"    SELECT " +
			"      gs.*  " +
			"    FROM " +
			"      goods_section gs  " +
			"    WHERE " +
			"      gs.company_cd = /*companyCd*/  " +
			"      AND EXISTS (  " +
			"        SELECT " +
			"          gg1.section_cd " +
			"          , gg1.company_cd  " +
			"        FROM " +
			"          goods_group gg1  " +
			"        WHERE " +
			"          gg1.company_cd = /*companyCd*/  " +
//全部門表示するのでコメントアウト
//			"          AND EXISTS (  " +
//			"            SELECT " +
//			"              *  " +
//			"            FROM " +
//			"              tenpo_group_mapping tgm1  " +
//			"              INNER JOIN tenpo_group_mapping tgm2  " +
//			"                ON tgm1.company_cd = tgm2.company_cd  " +
//			"                AND tgm1.office_cd = tgm2.office_cd  " +
//			"            WHERE " +
//			"              tgm1.company_cd = /*companyCd*/  " +
//			"              AND tgm1.tenpo_group_no = /*tenpoGroupNo*/  " +
//			"              AND tgm2.tenpo_group_no = gg1.tenpo_group_no " +
//			"          ) " +
			"          AND gs.company_cd = gg1.company_cd " +
			"          AND gs.section_cd = gg1.section_cd " +
			"      ) " +
			"  ) gs " +
			"CROSS JOIN (" +
				"SELECT " +
					"to_timestamp(to_char(open_date.sta_date,'" + HmConst.FORMAT_YYYYMMDD + " HH24:00:00'),'" + HmConst.FORMAT_YYYYMMDD + " HH24:MI:SS') + (CAST('01:00:00' AS time) * days.days_count) AS time " +
				"FROM ( " +
					"SELECT " +
						"MIN(salcdt.min_sta_date) AS sta_date, " +
						"MAX(salcdt.max_end_date) AS end_date " +
					"FROM ( " +
						"SELECT " +
							"MIN(sal1.sal_sales_date) AS min_sta_date, " +
							"MAX(sal1.sal_sales_date) AS max_end_date " +
						"FROM " +
							"sales sal1 " +
						"WHERE " +
							"company_cd = /*companyCd*/ " +
							"AND sal1.sal_open_date = /*date*/ " +
							"AND EXISTS ( " +
								"SELECT " +
									"* " +
								"FROM " +
									"tenpo_group_mapping tgm " +
								"WHERE " +
									"tgm.company_cd = /*companyCd*/ " +
									"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
									"AND tgm.office_cd = sal1.office_cd " +
							") " +
						"UNION ALL " +
						"SELECT " +
							"MIN(to_timestamp(to_char(to_date(/*date*/, '" + HmConst.FORMAT_YYYYMMDD + "'),'" + HmConst.FORMAT_YYYYMMDD + "') || ' ' || to_char(cdt1.cdt_start_time,'HH24:MI:SS'),'" + HmConst.FORMAT_YYYYMMDD + " HH24:MI:SS')) AS min_sta_date, " +
							"MAX( " +
								"CASE WHEN cdt1.cdt_start_time < cdt1.cdt_end_time THEN " +
									"to_timestamp(to_char(to_date(/*date*/, '" + HmConst.FORMAT_YYYYMMDD + "'),'" + HmConst.FORMAT_YYYYMMDD + "') || ' ' || to_char(cdt1.cdt_end_time,'HH24:MI:SS'),'" + HmConst.FORMAT_YYYYMMDD + " HH24:MI:SS') " +
								"ELSE " +
									"to_timestamp(to_char(to_date(/*date*/, '" + HmConst.FORMAT_YYYYMMDD + "') + 1,'" + HmConst.FORMAT_YYYYMMDD + "') || ' ' || to_char(cdt1.cdt_end_time,'HH24:MI:SS'),'" + HmConst.FORMAT_YYYYMMDD + " HH24:MI:SS') " +
								"END " +
							") + '-1 minutes' AS max_end_date " +
						"FROM " +
							"change_date_time cdt1 " +
						"WHERE " +
							"cdt1.company_cd = /*companyCd*/ " +
							"AND teikyu_flg = false " +
							"AND CAST(cdt1.cdt_week_cd AS decimal) = CAST((SELECT EXTRACT(DOW FROM CAST( to_char(to_date(/*date*/, '" + HmConst.FORMAT_YYYYMMDD + "') ,'" + HmConst.FORMAT_YYYYMMDD + "') AS DATE)) + 1) AS decimal) " +
							"AND EXISTS ( " +
								"SELECT " +
									"* " +
								"FROM " +
									"tenpo_group_mapping tgm " +
								"WHERE " +
									"tgm.company_cd = /*companyCd*/ " +
									"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
									"AND tgm.office_cd = cdt1.office_cd " +
							") " +
					") salcdt " +
				") open_date " +
				"CROSS JOIN " +
					"days " +
				"WHERE " +
					"to_timestamp(to_char(open_date.sta_date,'" + HmConst.FORMAT_YYYYMMDD + " HH24:00:00'),'" + HmConst.FORMAT_YYYYMMDD + " HH24:MI:SS') + (CAST('01:00:00' AS time) * days.days_count) <= open_date.end_date " +
			") timely " +
			"LEFT JOIN (" +
				"SELECT " +
					"to_timestamp(tochar(sal.sal_sales_date,'" + HmConst.FORMAT_YYYYMMDD + " HH24:00:00'),'" + HmConst.FORMAT_YYYYMMDD + " HH24:MI:SS') AS time, " +
					"sag.section_cd, " +
					"SUM(sag.sag_goods_group_subtotal) AS goods_total " +
					", SUM(sag.consumption_tax) AS consumption_tax " +
				"FROM " +
					"sales sal " +
				"INNER JOIN (" +
				" SELECT  " +
				"    sd.company_cd " +
				"    ,sd.office_cd " +
				"    ,sd.sad_term_id as term_id " +
				"    ,sd.sales_no " +
				"    ,gs.section_cd AS section_cd " +
				"    ,sd.sad_sale_proceeds AS sag_goods_group_subtotal " +
				"    ,sdt.consumption_tax " +
				" FROM " +
				"  sales_details sd " +
				" INNER JOIN sales_details_tax sdt ON " +
				"   sd.company_cd = sdt.company_cd " +
				" AND sd.office_cd = sdt.office_cd " +
				" AND sd.sad_term_id = sdt.term_id " +
				" AND sd.sales_no = sdt.sales_no " +
				" AND sd.sales_details_no = sdt.sales_details_no " +
				" INNER JOIN goods g ON " +
				"   sd.sad_goods_id = g.gds_goods_id " +
				" INNER JOIN goods_group gg ON " +
				"    g.company_cd = gg.company_cd " +
				"   AND g.gds_goods_group = gg.goods_group " +
				" INNER JOIN goods_section gs ON " +
				"    gg.company_cd = gs.company_cd " +
				"   AND gg.section_cd = gs.section_cd " +
					") sag " +
				"ON " +
					"sal.company_cd = sag.company_cd " +
					"AND sal.sales_no = sag.sales_no " +
					"AND sal.office_cd = sag.office_cd " +
					"AND sal.sal_term_id = sag.term_id " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
//					"AND sal.sal_head_count <> 0 "+
					"AND tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') = to_char(to_date(/*date*/,'" + HmConst.FORMAT_YYYYMMDD + "'),'" + HmConst.FORMAT_YYYYMMDD + "') " +

					"AND EXISTS ( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.company_cd = /*companyCd*/ " +
							"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND tgm.office_cd = sal.office_cd " +
					") " +
				"GROUP BY " +
					"to_timestamp(tochar(sal.sal_sales_date,'" + HmConst.FORMAT_YYYYMMDD + " HH24:00:00'),'" + HmConst.FORMAT_YYYYMMDD + " HH24:MI:SS'), " +
					"sag.section_cd " +

			") salg " +
			"ON " +
				"timely.time = salg.time " +
				"AND salg.section_cd = gs.section_cd " +
			"ORDER BY " +
				"timely.time ASC,gs.dsp_order ASC "
			)
	@Arguments( { "companyCd", "tenpoGroupNo", "date", "isZeinuki" })
	public List<GoodsSectionExpDto> selectGoodsSectionSalesDays( Integer companyCd,Integer tenpoGroupNo, Timestamp date, Boolean isZeinuki );

}
