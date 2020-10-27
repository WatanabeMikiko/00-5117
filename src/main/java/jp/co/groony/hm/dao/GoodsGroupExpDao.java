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
import jp.co.groony.hm.dto.GoodsGroupExpDto;

/**
 * 商品グループ 拡張DAO
 * @author shirokawa
 *
 */
@S2Dao(bean=GoodsGroupExpDto.class)
public interface GoodsGroupExpDao {

	/**
	 * 月間日別商品グループ別売上取得
	 * @param skey　:会社コード　店舗グループNO　集計月の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"gg.goods_group, " +
				"gg.dsp_order, " +
				"to_timestamp(day.open_date,'" + HmConst.FORMAT_YYYYMMDD + "') AS ggeOpenDate, " +
				"/*IF isZeinuki != null && isZeinuki*/" +
					"COALESCE(salg.goods_total,0) - COALESCE(salg.consumption_tax,0) AS ggeSalTotal " +
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/" +
					"COALESCE(salg.goods_total,0) AS ggeSalTotal " +
				"/*END*/" +
				", COALESCE(salg.consumption_tax, 0) AS ggeConsumptionTax " +
				", COALESCE(uc.goodsGroupChargeTicketsUsed, 0) AS goodsGroupChargeTicketsUsed " +
			"FROM (" +
				"SELECT " +
					"gg1.goods_group,gg1.dsp_order " +
				"FROM goods_group gg1 " +
				"WHERE gg1.company_cd = /*companyCd*/ " +
				"AND EXISTS( " +
					"SELECT 1 " +
					"FROM tenpo_group_mapping tgm1 " +

					"INNER JOIN tenpo_group_mapping tgm2 " +
					"ON tgm1.company_cd = tgm2.company_cd " +
					"AND tgm1.office_cd = tgm2.office_cd " +
					"WHERE tgm1.company_cd = /*companyCd*/ " +
					"AND tgm1.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm2.tenpo_group_no = gg1.tenpo_group_no" +
				") " +
			") gg " +

			"CROSS JOIN (" +
				"SELECT " +
					"to_char(to_date(/*date*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * days_count),'" + HmConst.FORMAT_YYYYMMDD + "') AS open_date, " +
					"EXTRACT(DOW FROM to_date(/*date*/, 'YYYY-MM-DD') + (cast('1 days' AS INTERVAL) * days_count)) + 1 AS week_cd," +
					"(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM to_date(/*date*/, 'YYYY-MM-DD') + (cast('1 days' AS INTERVAL) * days_count)) + 1 ] AS week_text " +
				"FROM days " +
				"WHERE days_count < " +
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
					"sag.goods_group, " +
					"SUM(sag.sag_goods_group_subtotal) AS goods_total " +
					", SUM(sag.consumption_tax) AS consumption_tax " +
				"FROM sales sal " +

				"INNER JOIN (" +
					"SELECT  " +
						"sd.company_cd " +
						",sd.office_cd " +
						",sd.sad_term_id as term_id " +
						",sd.sales_no " +
						",g.gds_goods_group AS goods_group " +
						",sd.sad_sale_proceeds AS sag_goods_group_subtotal " +
						",sdt.consumption_tax " +
					"FROM sales_details sd " +

					"INNER JOIN sales_details_tax sdt " +
					"ON sd.company_cd = sdt.company_cd " +
					"AND sd.office_cd = sdt.office_cd " +
					"AND sd.sad_term_id = sdt.term_id " +
					"AND sd.sales_no = sdt.sales_no " +
					"AND sd.sales_details_no = sdt.sales_details_no " +

					"INNER JOIN (" +
						"SELECT gop1.* " +
						"FROM goods_of_period gop1 " +

						"INNER JOIN (" +
							"SELECT company_cd,gds_goods_id,MAX(op_start_date) AS op_start_date " +
							"FROM goods_of_period " +
							"WHERE company_cd = /*companyCd*/ " +
							"GROUP BY company_cd,gds_goods_id " +
						") gop2 " +
						"ON gop1.company_cd = gop2.company_cd " +
						"AND gop1.gds_goods_id = gop2.gds_goods_id " +
						"AND gop1.op_start_date = gop2.op_start_date " +
					") g " +
					"ON sd.sad_goods_id = g.gds_goods_id " +
				") sag " +
				"ON sal.company_cd = sag.company_cd " +
				"AND sal.sales_no = sag.sales_no " +
				"AND sal.office_cd = sag.office_cd " +
				"AND sal.sal_term_id = sag.term_id " +

				"WHERE sal.company_cd = /*companyCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
//					"AND sal.sal_head_count <> 0 "+
				"AND tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = to_char(to_date(/*date*/,'" + HmConst.FORMAT_YYYYMMDD + "'),'" + HmConst.FORMAT_YYYYMM + "') " +
				"AND EXISTS ( " +
					"SELECT 1 " +
					"FROM tenpo_group_mapping tgm " +
					"WHERE tgm.company_cd = /*companyCd*/ " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm.office_cd = sal.office_cd " +
				") " +
				"GROUP BY tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "'),sag.goods_group " +
			") salg " +
			"ON salg.goods_group = gg.goods_group " +
			"AND salg.open_date = day.open_date " +
			"LEFT JOIN (" +
				"SELECT " +
					"sd.sad_goods_group AS goods_group " +
					",TO_CHAR(s.sal_open_date, '" + HmConst.FORMAT_YYYYMMDD + "' ) AS open_date " +
					",SUM(COALESCE(sd.sad_use_charge, 0)) AS goodsGroupChargeTicketsUsed " +	// チャージチケット利用
				"FROM sales s " +

				"INNER JOIN sales_details sd " +
				"ON sd.company_cd = s.company_cd " +
				"AND sd.office_cd = s.office_cd " +
				"AND sd.sad_term_id = s.sal_term_id " +
				"AND sd.sales_no = s.sales_no " +

				"WHERE s.company_cd = /*companyCd*/327 " +
				"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
				"AND TO_CHAR(s.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = TO_CHAR(TO_DATE(/*date*/'2016/12/26', '" + HmConst.FORMAT_YYYYMMDD + "'), '" + HmConst.FORMAT_YYYYMM + "') " +
				"AND EXISTS ( " +
					"SELECT 1 " +
					"FROM tenpo_group_mapping tgm " +
					"WHERE tgm.company_cd = /*companyCd*/327 " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/929 " +
					"AND tgm.office_cd = s.office_cd " +
				") " +

				"GROUP BY sd.sad_goods_group, s.sal_open_date " +
			") uc " +
			"ON uc.goods_group = gg.goods_group " +
			"AND uc.open_date = day.open_date " +

			"ORDER BY day.open_date ASC,gg.dsp_order ASC "
			)
	@Arguments( { "companyCd", "tenpoGroupNo", "date", "isZeinuki" })
	public List<GoodsGroupExpDto> selectGoodsGroupSalesMonth( Integer companyCd,Integer tenpoGroupNo, Timestamp date, Boolean isZeinuki );

	/**
	 * 年間月別商品グループ別売上取得
	 * @param skey　:会社コード　店舗グループNO　集計年の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"gg.goods_group, " +
				"gg.dsp_order, " +
				"to_timestamp(day.open_date,'" + HmConst.FORMAT_YYYYMM + "') AS ggeOpenDate, " +
				"/*IF isZeinuki != null && isZeinuki*/" +
					"COALESCE(salg.goods_total,0) - COALESCE(salg.consumption_tax,0) AS ggeSalTotal " +
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/" +
					"COALESCE(salg.goods_total,0) AS ggeSalTotal " +
				"/*END*/" +
				", COALESCE(uc.goodsGroupChargeTicketsUsed, 0) AS goodsGroupChargeTicketsUsed " +
			"FROM (" +
				"SELECT " +
					"gg1.goods_group,gg1.dsp_order " +
				"FROM goods_group gg1 " +
				"WHERE gg1.company_cd = /*companyCd*/ " +
				"AND EXISTS( " +
					"SELECT 1 " +
					"FROM tenpo_group_mapping tgm1 " +

					"INNER JOIN tenpo_group_mapping tgm2 " +
					"ON tgm1.company_cd = tgm2.company_cd " +
					"AND tgm1.office_cd = tgm2.office_cd " +

					"WHERE tgm1.company_cd = /*companyCd*/ " +
					"AND tgm1.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm2.tenpo_group_no = gg1.tenpo_group_no" +
				") " +
			") gg " +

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
					"sag.goods_group, " +
					"SUM(sag.sag_goods_group_subtotal) AS goods_total " +
					", SUM(sag.consumption_tax) AS consumption_tax " +
				"FROM sales sal " +

				"INNER JOIN (" +
					" SELECT  " +
						"sd.company_cd " +
						",sd.office_cd " +
						",sd.sad_term_id as term_id " +
						",sd.sales_no " +
						",g.gds_goods_group AS goods_group " +
						",sd.sad_sale_proceeds AS sag_goods_group_subtotal " +
						",sdt.consumption_tax " +
					"FROM sales_details sd " +

					"INNER JOIN sales_details_tax sdt " +
					"ON sd.company_cd = sdt.company_cd " +
					"AND sd.office_cd = sdt.office_cd " +
					"AND sd.sad_term_id = sdt.term_id " +
					"AND sd.sales_no = sdt.sales_no " +
					"AND sd.sales_details_no = sdt.sales_details_no " +

					"INNER JOIN (" +
						"SELECT gop1.* " +
						"FROM goods_of_period gop1 " +

						"INNER JOIN (" +
							"SELECT company_cd,gds_goods_id,MAX(op_start_date) AS op_start_date " +
							"FROM goods_of_period " +
							"WHERE company_cd = /*companyCd*/ " +
							"GROUP BY company_cd,gds_goods_id " +
						") gop2 " +
						"ON gop1.company_cd = gop2.company_cd " +
						"AND gop1.gds_goods_id = gop2.gds_goods_id " +
						"AND gop1.op_start_date = gop2.op_start_date " +
					") g " +
					"ON sd.sad_goods_id = g.gds_goods_id " +
				") sag " +
				"ON sal.company_cd = sag.company_cd " +
				"AND sal.sales_no = sag.sales_no " +
				"AND sal.office_cd = sag.office_cd " +
				"AND sal.sal_term_id = sag.term_id " +

				"WHERE sal.company_cd = /*companyCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
//					"AND sal.sal_head_count <> 0 "+
				"AND cast(sal.sal_open_date AS date) >= cast(/*startOpenDate*/ AS date) " +
				"AND cast(sal.sal_open_date AS date) <= cast(/*endOpenDate*/ AS date) " +
				"AND EXISTS ( " +
					"SELECT 1 " +
					"FROM tenpo_group_mapping tgm " +
					"WHERE tgm.company_cd = /*companyCd*/ " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm.office_cd = sal.office_cd " +
				") " +
				"GROUP BY tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "'),sag.goods_group " +
			") salg " +
			"ON salg.goods_group = gg.goods_group " +
			"AND salg.open_date = day.open_date " +

			"LEFT JOIN (" +
				"SELECT " +
					"sd.sad_goods_group AS goods_group " +
					",TO_CHAR(s.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "' ) AS open_date " +
					",SUM(COALESCE(sd.sad_use_charge, 0)) AS goodsGroupChargeTicketsUsed " +	// チャージチケット利用
				"FROM sales s " +

				"INNER JOIN sales_details sd " +
				"ON sd.company_cd = s.company_cd " +
				"AND sd.office_cd = s.office_cd " +
				"AND sd.sad_term_id = s.sal_term_id " +
				"AND sd.sales_no = s.sales_no " +

				"WHERE s.company_cd = /*companyCd*/327 " +
				"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
				"AND cast(s.sal_open_date AS date) >= cast(/*startOpenDate*/'2016/12/01' AS date) " +
				"AND cast(s.sal_open_date AS date) <= cast(/*endOpenDate*/'2016/12/31' AS date) " +
				"AND EXISTS ( " +
					"SELECT 1 " +
					"FROM tenpo_group_mapping tgm " +
					"WHERE tgm.company_cd = /*companyCd*/327 " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/929 " +
					"AND tgm.office_cd = s.office_cd " +
				") " +

				"GROUP BY sd.sad_goods_group, TO_CHAR(s.sal_open_date, 'yyyy/MM') " +
			") uc " +
			"ON uc.goods_group = gg.goods_group " +
			"AND uc.open_date = day.open_date " +

			"ORDER BY day.open_date ASC,gg.dsp_order ASC "
			)
	@Arguments( { "companyCd", "tenpoGroupNo", "startOpenDate", "endOpenDate", "isZeinuki"})
	public List<GoodsGroupExpDto> selectGoodsGroupSalesYear( Integer companyCd,Integer tenpoGroupNo, Date startOpenDate, Date endOpenDate, Boolean isZeinuki);

	/**
	 * 年間月別商品グループ別売上取得（集計バッチの結果から取得）
	 *
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startOpenDate
	 * @param endOpenDate
	 * @param isZeinuki
	 * @return
	 */
	@Sql(	"SELECT " +
				"gg.goods_group, " +
				"gg.dsp_order, " +
				"to_timestamp(day.open_date,'" + HmConst.FORMAT_YYYYMM + "') AS ggeOpenDate, " +
				"/*IF isZeinuki != null && isZeinuki*/" +
					"COALESCE(salg.goods_total,0) - COALESCE(salg.consumption_tax,0) AS ggeSalTotal " +
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/" +
					"COALESCE(salg.goods_total,0) AS ggeSalTotal " +
				"/*END*/" +
				", COALESCE(salg.goodsGroupChargeTicketsUsed, 0) AS goodsGroupChargeTicketsUsed " +
			"FROM (" +
				"SELECT " +
					"gg1.goods_group,gg1.dsp_order " +
				"FROM goods_group gg1 " +
				"WHERE gg1.company_cd = /*companyCd*/ " +
				"AND EXISTS( " +
					"SELECT 1 " +
					"FROM tenpo_group_mapping tgm1 " +

					"INNER JOIN tenpo_group_mapping tgm2 " +
					"ON tgm1.company_cd = tgm2.company_cd " +
					"AND tgm1.office_cd = tgm2.office_cd " +

					"WHERE tgm1.company_cd = /*companyCd*/ " +
					"AND tgm1.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm2.tenpo_group_no = gg1.tenpo_group_no" +
				") " +
			") gg " +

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
					"t1.goods_group AS goods_group, " +
					"to_timestamp(SUBSTRING(t1.open_date,1,4) || SUBSTRING(t1.open_date,5,2), 'yyyyMM')	AS ggeopendate, " +
					"SUM(t1.sell_group_sales) AS goods_total, " +
					"SUM(t1.sell_group_sales_tax) AS consumption_tax, " +
					"SUM(t1.sell_group_charge_tickets_used) AS goodsGroupChargeTicketsUsed " +
				"FROM " +
					"sales_group_daily_summary t1 " +
				"WHERE " +
					"t1.company_cd = /*companyCd*/ " +
				"AND " +
					"t1.open_date >= TO_CHAR(cast(/*startOpenDate*/ AS date), 'yyyyMMdd') " +
				"AND " +
					"t1.open_date <= TO_CHAR(cast(/*endOpenDate*/ AS date), 'yyyyMMdd') " +
				"GROUP BY " +
					"t1.goods_group, " +
					"to_timestamp(SUBSTRING(t1.open_date,1,4) || SUBSTRING(t1.open_date,5,2), 'yyyyMM') " +
			") salg " +
			"ON salg.goods_group = gg.goods_group " +
			"AND salg.ggeopendate = to_timestamp(day.open_date, 'yyyy/MM') " +
			"ORDER BY day.open_date ASC, gg.dsp_order ASC ")
	@Arguments( { "companyCd", "tenpoGroupNo", "startOpenDate", "endOpenDate", "isZeinuki"})
	public List<GoodsGroupExpDto> selectGoodsGroupSalesYearDelay(Integer companyCd, Integer tenpoGroupNo, Date startOpenDate, Date endOpenDate, Boolean isZeinuki);

	/**
	 * 日間時間帯別商品グループ別売上取得
	 * @param skey　:会社コード　オフィスコード　集計日
	 * @return
	 */
	@Sql(
			"SELECT " +
				"gg.goods_group, " +
				"gg.dsp_order, " +
				"timely.time AS ggeTimely, " +
				"/*IF isZeinuki != null && isZeinuki*/" +
					"COALESCE(salg.goods_total,0) - COALESCE(salg.consumption_tax,0) AS ggeSalTotal " +
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/" +
					"COALESCE(salg.goods_total,0) AS ggeSalTotal " +
				"/*END*/" +
				", COALESCE(uc.goodsGroupChargeTicketsUsed, 0) AS goodsGroupChargeTicketsUsed " +
			"FROM (" +
				"SELECT " +
					"gg1.goods_group,gg1.dsp_order, gg1.reg_date " +
				"FROM goods_group gg1 " +
				"WHERE gg1.company_cd = /*companyCd*/ " +
				"AND EXISTS( " +
					"SELECT " +
						"* " +
					"FROM tenpo_group_mapping tgm1 " +

					"INNER JOIN tenpo_group_mapping tgm2 " +
					"ON tgm1.company_cd = tgm2.company_cd " +
					"AND tgm1.office_cd = tgm2.office_cd " +

					"WHERE tgm1.company_cd = /*companyCd*/ " +
					"AND tgm1.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm2.tenpo_group_no = gg1.tenpo_group_no" +
				") " +
			") gg " +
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
						"FROM sales sal1 " +
						"WHERE company_cd = /*companyCd*/ " +
						"AND sal1.sal_open_date = /*date*/ " +
						"AND EXISTS ( " +
							"SELECT " +
								"* " +
							"FROM tenpo_group_mapping tgm " +
							"WHERE tgm.company_cd = /*companyCd*/ " +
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
						"FROM change_date_time cdt1 " +
						"WHERE cdt1.company_cd = /*companyCd*/ " +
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
				"WHERE to_timestamp(to_char(open_date.sta_date,'" + HmConst.FORMAT_YYYYMMDD + " HH24:00:00'),'" + HmConst.FORMAT_YYYYMMDD + " HH24:MI:SS') + (CAST('01:00:00' AS time) * days.days_count) <= open_date.end_date " +
			") timely " +
			"LEFT JOIN (" +
				"SELECT " +
					"to_timestamp(tochar(sal.sal_sales_date,'" + HmConst.FORMAT_YYYYMMDD + " HH24:00:00'),'" + HmConst.FORMAT_YYYYMMDD + " HH24:MI:SS') AS time, " +
					"sag.goods_group, " +
					"SUM(sag.sag_goods_group_subtotal) AS goods_total " +
					", SUM(sag.consumption_tax) AS consumption_tax " +
				"FROM sales sal " +

				"INNER JOIN (" +
					" SELECT  " +
						"sd.company_cd " +
						",sd.office_cd " +
						",sd.sad_term_id as term_id " +
						",sd.sales_no " +
						",g.gds_goods_group AS goods_group " +
						",sd.sad_sale_proceeds AS sag_goods_group_subtotal " +
						",sdt.consumption_tax " +
					"FROM sales_details sd " +

					"INNER JOIN sales_details_tax sdt " +
					"ON sd.company_cd = sdt.company_cd " +
					"AND sd.office_cd = sdt.office_cd " +
					"AND sd.sad_term_id = sdt.term_id " +
					"AND sd.sales_no = sdt.sales_no " +
					"AND sd.sales_details_no = sdt.sales_details_no " +

					"INNER JOIN (" +
						"SELECT gop1.* " +
						"FROM goods_of_period gop1 " +
						"INNER JOIN (" +
							"SELECT company_cd,gds_goods_id,MAX(op_start_date) AS op_start_date " +
							"FROM goods_of_period " +
							"WHERE company_cd = /*companyCd*/ " +
							"GROUP BY company_cd,gds_goods_id " +
						") gop2 " +
						"ON gop1.company_cd = gop2.company_cd " +
						"AND gop1.gds_goods_id = gop2.gds_goods_id " +
						"AND gop1.op_start_date = gop2.op_start_date " +
					")  g " +
					"ON sd.sad_goods_id = g.gds_goods_id " +
				") sag " +
				"ON sal.company_cd = sag.company_cd " +
				"AND sal.sales_no = sag.sales_no " +
				"AND sal.office_cd = sag.office_cd " +
				"AND sal.sal_term_id = sag.term_id " +

				"WHERE sal.company_cd = /*companyCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
//					"AND sal.sal_head_count <> 0 "+
				"AND tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') = to_char(to_date(/*date*/,'" + HmConst.FORMAT_YYYYMMDD + "'),'" + HmConst.FORMAT_YYYYMMDD + "') " +
				"AND EXISTS ( " +
					"SELECT " +
						"* " +
					"FROM tenpo_group_mapping tgm " +
					"WHERE tgm.company_cd = /*companyCd*/ " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm.office_cd = sal.office_cd " +
				") " +
				"GROUP BY to_timestamp(tochar(sal.sal_sales_date,'" + HmConst.FORMAT_YYYYMMDD + " HH24:00:00'),'" + HmConst.FORMAT_YYYYMMDD + " HH24:MI:SS'), " +
					"sag.goods_group " +

			") salg " +
			"ON timely.time = salg.time " +
			"AND salg.goods_group = gg.goods_group " +

			//チャージチケット利用
			"LEFT JOIN (" +
				"SELECT " +
					"to_timestamp(tochar(s.sal_sales_date,'" + HmConst.FORMAT_YYYYMMDD + " HH24:00:00'),'" + HmConst.FORMAT_YYYYMMDD + " HH24:MI:SS') AS time " +
					",sd.sad_goods_group AS goods_group " +
					",SUM(COALESCE(sd.sad_use_charge, 0)) AS goodsGroupChargeTicketsUsed " +	// チャージチケット利用
				"FROM sales s " +

				"INNER JOIN sales_details sd " +
				"ON sd.company_cd = s.company_cd " +
				"AND sd.office_cd = s.office_cd " +
				"AND sd.sad_term_id = s.sal_term_id " +
				"AND sd.sales_no = s.sales_no " +

				"WHERE s.company_cd = /*companyCd*/327 " +
				"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
				"AND tochar(s.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') = to_char(to_date(/*date*/,'" + HmConst.FORMAT_YYYYMMDD + "'),'" + HmConst.FORMAT_YYYYMMDD + "') " +
				"AND EXISTS ( " +
					"SELECT 1 " +
					"FROM tenpo_group_mapping tgm " +
					"WHERE tgm.company_cd = /*companyCd*/327 " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/929 " +
					"AND tgm.office_cd = s.office_cd " +
				") " +

				"GROUP BY to_timestamp(tochar(s.sal_sales_date,'" + HmConst.FORMAT_YYYYMMDD + " HH24:00:00'),'" + HmConst.FORMAT_YYYYMMDD + " HH24:MI:SS') " +
					",sd.sad_goods_group " +
			") uc " +
			"ON timely.time = uc.time " +
			"AND uc.goods_group = gg.goods_group " +

			"ORDER BY timely.time ASC,gg.dsp_order ASC, gg.reg_date ASC "
			)
	@Arguments( { "companyCd", "tenpoGroupNo", "date", "isZeinuki" })
	public List<GoodsGroupExpDto> selectGoodsGroupSalesDays( Integer companyCd,Integer tenpoGroupNo, Timestamp date, Boolean isZeinuki );

	/**
	 * 合計 日間商品グループ別売上取得
	 * @param skey　:会社コード　オフィスコード　集計月の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"gg.goods_group,gg.dsp_order,COALESCE(salg.goods_total,0) AS ggeSalTotal " +
			"FROM (" +
				"SELECT " +
					"gg1.goods_group,gg1.dsp_order " +
				"FROM " +
					"goods_group gg1 " +
				"INNER JOIN " +
					"tenpo_group_mapping tgm " +
				"ON " +
					"gg1.tenpo_group_no = tgm.tenpo_group_no " +
				"WHERE " +
					"gg1.company_cd = /*companyCd*/ " +
					"AND tgm.office_cd = /*officeCd*/ " +
			") gg " +
			"LEFT JOIN (" +
				"SELECT " +
					"sag.goods_group,SUM(sag.sag_goods_group_subtotal) AS goods_total " +
				"FROM " +
					"sales sal " +
				"INNER JOIN " +
					"sales_group sag " +
				"ON " +
					"sal.company_cd = sag.company_cd " +
					"AND sal.sales_no = sag.sales_no " +
					"AND sal.office_cd = sag.office_cd " +
					"AND sal.sal_term_id = sag.term_id " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
//					"AND sal.sal_head_count <> 0 "+
					"AND to_char(sal.sal_open_date,'YYYY-MM-DD') = to_char(to_date(/*date*/,'YYYY-MM-DD'),'YYYY-MM-DD') " +
				"GROUP BY " +
					"sag.goods_group " +
			") salg " +
			"ON " +
				"salg.goods_group = gg.goods_group " +
			"ORDER BY " +
				"gg.dsp_order ASC "
			)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<GoodsGroupExpDto> selectTotalGoodsGroupSalesDays( Integer companyCd,Integer officeCd, Timestamp date );

}
