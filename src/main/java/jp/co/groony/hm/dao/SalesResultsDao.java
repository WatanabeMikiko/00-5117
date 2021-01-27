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
import jp.co.groony.hm.dto.SalesResultsDto;

/**
 * 売上実績DAO
 * @author shirokawa
 *
 */
@S2Dao(bean=SalesResultsDto.class)
public interface SalesResultsDao {

	/**
	 * 月間売上実績取得
	 * @param 会社コード、店舗グループNO、集計月の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"to_timestamp(day.open_date,'" + HmConst.FORMAT_YYYYMMDD + "') AS srOpenDate, " +
				"day.week_cd AS srWeekCd, " +
				"day.week_text AS srWeekText, " +
				"COALESCE(open.openCnt,0) - COALESCE(hol.holCnt,0) AS srOpenTenpoCnt, " +
				"COALESCE(open.openCnt,0) AS srTenpoCnt, " +
				"COALESCE(salt.srSalGoodsSubtotal,0) AS srSalGoodsSubtotal, " +
				"COALESCE(salt.srDiscount,0) AS srDiscount, " +
				"COALESCE(salt.srSalTotal,0) AS srSalTotal, " +
				"COALESCE(salt.salSaleProceedsCash,0) AS salSaleProceedsCash, " +
				"COALESCE(salt.salSaleProceedsCredit,0) AS salSaleProceedsCredit, " +
				"COALESCE(salt.salSaleProceedsTicket,0) AS salSaleProceedsTicket, " +
				"COALESCE(salt.salSaleProceedsReceivable,0) AS salSaleProceedsReceivable, " +
				"COALESCE(salt.sal_settlement_fee,0) AS sal_settlement_fee, " +
				"COALESCE(salt.sal_postage,0) AS sal_postage, " +
				"so.objectives_proceeds AS srObjectivesProceeds, " +
				"CASE WHEN COALESCE(so.objectives_proceeds,0) != 0 THEN " +
					"CAST(COALESCE(salt.srSalTotal,0) AS decimal) / CAST(COALESCE(so.objectives_proceeds,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srAchievement, " +
				"COALESCE(salt.srHeadCount,0) AS srHeadCount, " +
				"COALESCE(salt.srGroupCount,0) AS srGroupCount, " +
				"COALESCE(salt.srFirstHeadCount,0) AS srFirstHeadCount, " +
				"COALESCE(salt.srRepeaterHeadCount,0) AS srRepeaterHeadCount, " +
				"CASE WHEN COALESCE(salt.srHeadCount,0) != 0 THEN " +
					"CAST(COALESCE(salt.srSalTotal,0) AS decimal) / CAST(COALESCE(salt.srHeadCount,0) AS decimal) " +
				"ELSE " +
					"0 " +
				"END AS srSalTotalPerHeadCnt," +
				"CASE WHEN COALESCE(salt.srGroupCount, 0 ) != 0 THEN " +
					"CAST(COALESCE(salt.srSalTotal,0) AS decimal) / CAST(COALESCE(salt.srGroupCount, 0 ) AS decimal) " +
				"ELSE " +
					"0 " +
				"END AS srSalTotalPerGroupCnt," +
				"false AS srYearlyFlg " +
				",get_receivable_payment_monthly(/*companyCd*/, /*tenpoGroupNo*/, to_timestamp(day.open_date,'" + HmConst.FORMAT_YYYYMMDD + "')) AS receivablePayment " +
				",COALESCE(uc.chargeTicketsUsed, 0) AS chargeTicketsUsed " +
			"FROM ( " +
				"SELECT " +
					"to_char(to_date(/*date*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * days_count),'" + HmConst.FORMAT_YYYYMMDD + "') AS open_date, " +
					"to_char(EXTRACT(DOW FROM to_date(/*date*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * days_count)) + 1 ,'0') AS week_cd," +
					"(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM to_date(/*date*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * days_count)) + 1 ] AS week_text " +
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
			"LEFT JOIN ( " +
				"SELECT " +
					"tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') AS open_date, " +
					"SUM(sal.sal_goods_subtotal) AS srSalGoodsSubtotal, " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//					"SUM(sal.sal_total) - SUM(sal.sal_goods_subtotal) AS srDiscount, " +
//					"SUM(sal.sal_total) AS srSalTotal, " +
					"/*IF isZeinuki != null && isZeinuki*/" +
					" SUM(ROUND(CAST(sal.sal_discount_all - (sal.sal_discount_all/(1 + sal_consumption_tax_rate)) AS decimal), 0)) AS srDiscount," +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
					"SUM(sal.sal_discount_all) AS srDiscount, " +
					"/*END*/" +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE(SUM(sal.sal_sale_proceeds), 0) - COALESCE(SUM(sal.sal_consumption_tax), 0) AS srSalTotal, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"SUM(sal.sal_sale_proceeds) AS srSalTotal, " +
					"/*END*/" +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE( SUM(sal.sal_sale_proceeds_cash), 0 ) - COALESCE( SUM(st.cash_consumption_tax), 0 ) AS salSaleProceedsCash, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"SUM(sal.sal_sale_proceeds_cash) AS salSaleProceedsCash, " +
					"/*END*/" +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE( SUM(sal.sal_sale_proceeds_credit), 0 ) - COALESCE( SUM(st.credit_consumption_tax), 0 ) AS salSaleProceedsCredit, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"SUM(sal.sal_sale_proceeds_credit) AS salSaleProceedsCredit, " +
					"/*END*/" +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE( SUM(sal.sal_sale_proceeds_ticket), 0 ) - COALESCE( SUM(st.ticket_consumption_tax), 0 ) AS salSaleProceedsTicket, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"SUM(sal.sal_sale_proceeds_ticket) AS salSaleProceedsTicket, " +
					"/*END*/" +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE( SUM(sal.sal_sale_proceeds_receivable), 0 ) - COALESCE( SUM(st.receivable_consumption_tax), 0 ) AS salSaleProceedsReceivable, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"SUM(sal.sal_sale_proceeds_receivable) AS salSaleProceedsReceivable, " +
					"/*END*/" +
					"SUM(sal.sal_head_count) AS srHeadCount, " +
					"COUNT( DISTINCT sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no ) AS srGroupCount, " +
					"SUM(CASE WHEN sal.first_visit_flg AND NOT sal.sal_company_sales_flag THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) AS srFirstHeadCount, " +
					"SUM(CASE WHEN NOT sal.first_visit_flg AND NOT sal.sal_company_sales_flag THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) AS srRepeaterHeadCount, " +
					"SUM(sal.sal_settlement_fee) AS sal_settlement_fee, " +
					"SUM(sal.sal_postage) AS sal_postage " +
				"FROM ( " +
					"SELECT " +
						"sal1.*, " +
						//新規売上true、リピーター売上false、非会員売上nullとなる
						"is_first_visit(sal1.company_cd, sal1.office_cd, sal1.sal_term_id, sal1.sales_no, sal1.sal_kaiin_no, sal1.sal_open_date) AS first_visit_flg " +
					"FROM sales sal1 " +

// 売上明細の存在しない売上は除外しなければならない(購入品無し、全商品返品)
					"INNER JOIN ( " +
							// 売上
							"SELECT " +
								"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
							"FROM sales sa " +

							"INNER JOIN sales_details sd " +
							"ON sd.company_cd = sa.company_cd " +
							"AND sd.office_cd = sa.office_cd " +
							"AND sd.sad_term_id = sa.sal_term_id " +
							"AND sd.sales_no = sa.sales_no " +
							"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +

							"UNION " +

							// コースチケット利用
							"SELECT " +
								"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
							"FROM sales sa " +

							"INNER JOIN sales_course_tickets_details sctd " +
							"ON sctd.company_cd = sa.company_cd " +
							"AND sctd.used_office_cd = sa.office_cd " +
							"AND sctd.used_term_id = sa.sal_term_id " +
							"AND sctd.used_sales_no = sa.sales_no " +
							"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)

							"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
						") sad " +
						"ON sad.company_cd = sal1.company_cd " +
						"AND sad.office_cd = sal1.office_cd " +
						"AND sad.sal_term_id = sal1.sal_term_id " +
						"AND sad.sales_no = sal1.sales_no " +

					"WHERE sal1.company_cd = /*companyCd*/ " +
					"AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					"AND tochar(sal1.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = to_char(to_date(/*date*/,'" + HmConst.FORMAT_YYYYMMDD + "'),'" + HmConst.FORMAT_YYYYMM + "') " +
					"AND EXISTS ( " +
						"SELECT " +
							"* " +
						"FROM tenpo_group_mapping tgm " +
						"WHERE tgm.company_cd = /*companyCd*/ " +
						"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND tgm.office_cd = sal1.office_cd " +
					") " +
				")sal " +

				"LEFT OUTER JOIN sales_tax st " +
				"ON sal.company_cd = st.company_cd " +
				"AND sal.office_cd = st.office_cd " +
				"AND sal.sal_term_id = st.term_id " +
				"AND sal.sales_no = st.sales_no " +

				"GROUP BY tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
			") salt " +
			"ON day.open_date = salt.open_date " +

			//目標金額
			"LEFT JOIN ( " +
				"SELECT " +
					"to_char(sod.objectives_date,'" + HmConst.FORMAT_YYYYMMDD + "') AS open_date, " +
					"SUM(sod.objectives_proceeds) AS objectives_proceeds " +
				"FROM sales_objectives_daily sod " +
				"WHERE " +
					"sod.company_cd = /*companyCd*/ " +
					"AND EXISTS ( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.company_cd = /*companyCd*/ " +
							"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND tgm.office_cd = sod.office_cd " +
					") " +
				"GROUP BY to_char(sod.objectives_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
			") so " +
			"ON day.open_date = so.open_date " +

			//店舗数
			"LEFT JOIN ( " +
				"SELECT " +
					"COUNT(*) AS openCnt " +
				"FROM tenpo_group_mapping tgm " +
				"WHERE tgm.company_cd = /*companyCd*/ " +
				"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			") open " +
			"ON true " +

			//休日店舗数
			"LEFT JOIN ( " +
				"SELECT " +
					"to_char( hol1.hol_holiday ,'" + HmConst.FORMAT_YYYYMMDD + "' ) AS open_date,COUNT(*) AS holCnt " +
				"FROM holiday hol1 " +
				"WHERE hol1.company_cd = /*companyCd*/ " +
				"AND NOT hol1.cancel_flg " +
				"AND to_char(hol1.hol_holiday,'" + HmConst.FORMAT_YYYYMM + "') = to_char(to_date(/*date*/, '" + HmConst.FORMAT_YYYYMMDD + "'), '" + HmConst.FORMAT_YYYYMM + "')" +
				"AND EXISTS ( " +
					"SELECT " +
						"* " +
					"FROM tenpo_group_mapping tgm " +
					"WHERE tgm.company_cd = /*companyCd*/ " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm.office_cd = hol1.office_cd " +
				") " +
				"GROUP BY to_char( hol1.hol_holiday ,'" + HmConst.FORMAT_YYYYMMDD + "' ) " +
			") hol " +
			"ON day.open_date = hol.open_date " +

			//チャージチケット利用
			"LEFT JOIN (" +
				"SELECT " +
					"TO_CHAR(s.sal_open_date, '" + HmConst.FORMAT_YYYYMMDD + "' ) AS open_date " +
					",SUM(COALESCE(s.sal_use_charge, 0)) AS chargeTicketsUsed " +	// チャージチケット利用
				"FROM sales s " +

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

				"GROUP BY s.sal_open_date " +
			") uc " +
			"ON day.open_date = uc.open_date " +

			"ORDER BY day.open_date ASC "
			)
	@Arguments( { "companyCd", "tenpoGroupNo", "date", "isZeinuki"})
	public List<SalesResultsDto> selectSalesResultsMonth( Integer companyCd,Integer tenpoGroupNo, Timestamp date, Boolean isZeinuki );

	/**
	 * 年間売上実績取得
	 * @param 会社コード、店舗グループNO、集計年の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"to_timestamp(day.open_date,'" + HmConst.FORMAT_YYYYMM + "') AS srOpenDate, " +
				"COALESCE(salt.srSalGoodsSubtotal,0) AS srSalGoodsSubtotal, " +
				"COALESCE(salt.srDiscount,0) AS srDiscount, " +
				"COALESCE(salt.srSalTotal,0) AS srSalTotal, " +
				"COALESCE(salt.salSaleProceedsCash,0) AS salSaleProceedsCash, " +
				"COALESCE(salt.salSaleProceedsCredit,0) AS salSaleProceedsCredit, " +
				"COALESCE(salt.salSaleProceedsTicket,0) AS salSaleProceedsTicket, " +
				"COALESCE(salt.salSaleProceedsReceivable,0) AS salSaleProceedsReceivable, " +
				"COALESCE(salt.sal_settlement_fee,0) AS sal_settlement_fee, " +
				"COALESCE(salt.sal_postage,0) AS sal_postage, " +
				"so.objectives_proceeds AS srObjectivesProceeds, " +
				"CASE WHEN COALESCE(so.objectives_proceeds,0) != 0 THEN " +
					"CAST(COALESCE(salt.srSalTotal,0) AS decimal) / CAST(COALESCE(so.objectives_proceeds,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srAchievement, " +
				"COALESCE(salt.srHeadCount,0) AS srHeadCount, " +
				"COALESCE(salt.srGroupCount,0) AS srGroupCount, " +
				"COALESCE(salt.srFirstHeadCount,0) AS srFirstHeadCount, " +
				"COALESCE(salt.srRepeaterHeadCount,0) AS srRepeaterHeadCount, " +
				"CASE WHEN COALESCE(salt.srHeadCount,0) != 0 THEN " +
					"CAST(COALESCE(salt.srSalTotal,0) AS decimal) / CAST(COALESCE(salt.srHeadCount,0) AS decimal) " +
				"ELSE " +
					"0 " +
				"END AS srSalTotalPerHeadCnt," +
				"CASE WHEN COALESCE(salt.srGroupCount, 0 ) != 0 THEN " +
					"CAST(COALESCE(salt.srSalTotal,0) AS decimal) / CAST(COALESCE(salt.srGroupCount, 0 ) AS decimal) " +
				"ELSE " +
					"0 " +
				"END AS srSalTotalPerGroupCnt," +
				"true AS srYearlyFlg " +
				",get_receivable_payment_yearly(/*companyCd*/, /*tenpoGroupNo*/, to_timestamp(day.open_date,'" + HmConst.FORMAT_YYYYMM + "')) AS receivablePayment " +
				",COALESCE(uc.chargeTicketsUsed, 0) AS chargeTicketsUsed " +
			"FROM ( " +
				"SELECT " +
					"to_char(cast(/*startOpenDate*/ AS date) + (cast('1 days' AS INTERVAL) * days_count),'" + HmConst.FORMAT_YYYYMM + "') AS open_date " +
				"FROM days " +
				"WHERE cast(/*startOpenDate*/ AS date) + (cast('1 days' AS INTERVAL) * days_count) <= cast(/*endOpenDate*/ AS date) " +
				"GROUP BY open_date " +
				"ORDER BY open_date ASC " +
			") AS day " +

			"LEFT JOIN ( " +
				"SELECT " +
					"tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') AS open_date, " +
					"SUM(sal.sal_goods_subtotal) AS srSalGoodsSubtotal, " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//					"SUM(sal.sal_total) - SUM(sal.sal_goods_subtotal) AS srDiscount, " +
//					"SUM(sal.sal_total) AS srSalTotal, " +
					//"SUM(sal.sal_discount_all) AS srDiscount, " +
					"/*IF isZeinuki != null && isZeinuki*/" +
					" SUM(ROUND(CAST(sal.sal_discount_all - (sal.sal_discount_all/(1 + sal_consumption_tax_rate)) AS decimal), 0)) AS srDiscount," +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
					"SUM(sal.sal_discount_all) AS srDiscount, " +
					"/*END*/" +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"SUM(sal.sal_sale_proceeds) - SUM(sal.sal_consumption_tax) AS srSalTotal, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"SUM(sal.sal_sale_proceeds) AS srSalTotal, " +
					"/*END*/" +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE( SUM(sal.sal_sale_proceeds_cash), 0 ) - COALESCE( SUM(st.cash_consumption_tax), 0 ) AS salSaleProceedsCash, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"SUM(sal.sal_sale_proceeds_cash) AS salSaleProceedsCash, " +
					"/*END*/" +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE( SUM(sal.sal_sale_proceeds_credit), 0 ) - COALESCE( SUM(st.credit_consumption_tax), 0 ) AS salSaleProceedsCredit, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"SUM(sal.sal_sale_proceeds_credit) AS salSaleProceedsCredit, " +
					"/*END*/" +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE( SUM(sal.sal_sale_proceeds_ticket), 0 ) - COALESCE( SUM(st.ticket_consumption_tax), 0 ) AS salSaleProceedsTicket, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"SUM(sal.sal_sale_proceeds_ticket) AS salSaleProceedsTicket, " +
					"/*END*/" +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE( SUM(sal.sal_sale_proceeds_receivable), 0 ) - COALESCE( SUM(st.receivable_consumption_tax), 0 ) AS salSaleProceedsReceivable, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"SUM(sal.sal_sale_proceeds_receivable) AS salSaleProceedsReceivable, " +
					"/*END*/" +
					"SUM(sal.sal_head_count) AS srHeadCount, " +
					"COUNT( DISTINCT sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no ) AS srGroupCount, " +
					"SUM(CASE WHEN sal.first_visit_flg AND NOT sal.sal_company_sales_flag THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) AS srFirstHeadCount, " +
					"SUM(CASE WHEN NOT sal.first_visit_flg AND NOT sal.sal_company_sales_flag THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) AS srRepeaterHeadCount, " +
					"SUM(sal.sal_settlement_fee) AS sal_settlement_fee, " +
					"SUM(sal.sal_postage) AS sal_postage " +
				"FROM ( " +
					"SELECT " +
						"sal1.*, " +
						//新規売上true、リピーター売上false、非会員売上nullとなる
						"is_first_visit(sal1.company_cd, sal1.office_cd, sal1.sal_term_id, sal1.sales_no, sal1.sal_kaiin_no, sal1.sal_open_date) AS first_visit_flg " +
					"FROM sales sal1 " +
					"INNER JOIN tenpo_group_mapping tgm " +
					"ON tgm.company_cd = /*companyCd*/ " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm.office_cd = sal1.office_cd " +

// 売上明細の存在しない売上は除外しなければならない(購入品無し、全商品返品)
					"INNER JOIN ( " +
							// 売上
							"SELECT " +
								"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
							"FROM sales sa " +
							"INNER JOIN sales_details sd " +
								"ON sd.company_cd = sa.company_cd " +
								"AND sd.office_cd = sa.office_cd " +
								"AND sd.sad_term_id = sa.sal_term_id " +
								"AND sd.sales_no = sa.sales_no " +
							"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +

							"UNION " +

							// コースチケット利用
							"SELECT " +
								"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
							"FROM sales sa " +
							"INNER JOIN sales_course_tickets_details sctd " +
								"ON sctd.company_cd = sa.company_cd " +
								"AND sctd.used_office_cd = sa.office_cd " +
								"AND sctd.used_term_id = sa.sal_term_id " +
								"AND sctd.used_sales_no = sa.sales_no " +
								"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
							"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
						") sad " +
						"ON sad.company_cd = sal1.company_cd " +
						"AND sad.office_cd = sal1.office_cd " +
						"AND sad.sal_term_id = sal1.sal_term_id " +
						"AND sad.sales_no = sal1.sales_no " +

					"WHERE sal1.company_cd = /*companyCd*/ " +
					"AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					"AND cast(sal1.sal_open_date AS date) >= cast(/*startOpenDate*/ AS date) " +
					"AND cast(sal1.sal_open_date AS date) <= cast(/*endOpenDate*/ AS date) " +
				")sal " +

				"LEFT OUTER JOIN sales_tax st " +
				"ON sal.company_cd = st.company_cd " +
				"AND sal.office_cd = st.office_cd " +
				"AND sal.sal_term_id = st.term_id " +
				"AND sal.sales_no = st.sales_no " +
				"GROUP BY tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') " +
			") salt " +
			"ON day.open_date = salt.open_date " +

			//目標金額
			"LEFT JOIN ( " +
				"SELECT " +
					"to_char(som.objectives_date,'" + HmConst.FORMAT_YYYYMM + "') AS open_date, " +
					"SUM(som.objectives_proceeds) AS objectives_proceeds " +
				"FROM sales_objectives_monthly som " +
				"WHERE som.company_cd = /*companyCd*/ " +
				"AND EXISTS ( " +
					"SELECT * " +
					"FROM tenpo_group_mapping tgm " +
					"WHERE tgm.company_cd = /*companyCd*/ " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm.office_cd = som.office_cd " +
				") " +
				"GROUP BY to_char(som.objectives_date,'" + HmConst.FORMAT_YYYYMM + "') " +
			") so " +
			"ON day.open_date = so.open_date " +

			//チャージチケット利用
			"LEFT JOIN (" +
				"SELECT " +
					"TO_CHAR(s.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "' ) AS open_date " +
					",SUM(COALESCE(s.sal_use_charge, 0)) AS chargeTicketsUsed " +	// チャージチケット利用
				"FROM sales s " +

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

				"GROUP BY TO_CHAR(s.sal_open_date, 'yyyy/MM') " +
			") uc " +
			"ON day.open_date = uc.open_date " +

			"ORDER BY day.open_date ASC "
			)
	@Arguments( { "companyCd", "tenpoGroupNo", "startOpenDate", "endOpenDate", "isZeinuki"})
	public List<SalesResultsDto> selectSalesResultsYear( Integer companyCd,Integer tenpoGroupNo, Date startOpenDate, Date endOpenDate, Boolean isZeinuki);

	/**
	 * 年間売上実績取得（集計バッチの結果から取得）
	 *
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startOpenDate
	 * @param endOpenDate
	 * @param isZeinuki
	 * @return
	 */
	@Sql(
			"SELECT " +
				"to_timestamp(day.open_date,'" + HmConst.FORMAT_YYYYMM + "') AS srOpenDate, " +
				"COALESCE(salt.srSalGoodsSubtotal,0) AS srSalGoodsSubtotal, " +
				"COALESCE(salt.srDiscount,0) AS srDiscount, " +
				"COALESCE(salt.srSalTotal,0) AS srSalTotal, " +
				"COALESCE(salt.salSaleProceedsCash,0) AS salSaleProceedsCash, " +
				"COALESCE(salt.salSaleProceedsCredit,0) AS salSaleProceedsCredit, " +
				"COALESCE(salt.salSaleProceedsTicket,0) AS salSaleProceedsTicket, " +
				"COALESCE(salt.salSaleProceedsReceivable,0) AS salSaleProceedsReceivable, " +
				"COALESCE(salt.sal_settlement_fee,0) AS sal_settlement_fee, " +
				"COALESCE(salt.sal_postage,0) AS sal_postage, " +
				"so.objectives_proceeds AS srObjectivesProceeds, " +
				"CASE WHEN COALESCE(so.objectives_proceeds,0) != 0 THEN " +
					"CAST(COALESCE(salt.srSalTotal,0) AS decimal) / CAST(COALESCE(so.objectives_proceeds,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srAchievement, " +
				"COALESCE(salt.srHeadCount,0) AS srHeadCount, " +
				"COALESCE(salt.srGroupCount,0) AS srGroupCount, " +
				"COALESCE(salt.srFirstHeadCount,0) AS srFirstHeadCount, " +
				"COALESCE(salt.srRepeaterHeadCount,0) AS srRepeaterHeadCount, " +
				"CASE WHEN COALESCE(salt.srHeadCount,0) != 0 THEN " +
					"CAST(COALESCE(salt.srSalTotal,0) AS decimal) / CAST(COALESCE(salt.srHeadCount,0) AS decimal) " +
				"ELSE " +
					"0 " +
				"END AS srSalTotalPerHeadCnt," +
				"CASE WHEN COALESCE(salt.srGroupCount, 0 ) != 0 THEN " +
					"CAST(COALESCE(salt.srSalTotal,0) AS decimal) / CAST(COALESCE(salt.srGroupCount, 0 ) AS decimal) " +
				"ELSE " +
					"0 " +
				"END AS srSalTotalPerGroupCnt," +
				"true AS srYearlyFlg, " +
				"get_receivable_payment_yearly(/*companyCd*/, /*tenpoGroupNo*/, to_timestamp(day.open_date,'" + HmConst.FORMAT_YYYYMM + "')) AS receivablePayment, " +
				"COALESCE(salt.use_ticket, 0) AS chargeTicketsUsed " +
			"FROM ( " +
				"SELECT " +
					"to_char(cast(/*startOpenDate*/ AS date) + (cast('1 days' AS INTERVAL) * days_count),'" + HmConst.FORMAT_YYYYMM + "') AS open_date " +
				"FROM days " +
				"WHERE cast(/*startOpenDate*/ AS date) + (cast('1 days' AS INTERVAL) * days_count) <= cast(/*endOpenDate*/ AS date) " +
				"GROUP BY open_date " +
				"ORDER BY open_date ASC " +
			") AS day " +

			// 日別売上集計
			"LEFT JOIN ( " +
				"SELECT " +
					"SUBSTRING(t1.open_date,1,4) || '/' || SUBSTRING(t1.open_date,5,2) AS open_date, " +
					"COALESCE(SUM(t1.total_sales), 0) - COALESCE(SUM(t1.discount_all), 0) AS srSalGoodsSubtotal, " +
					"/*IF isZeinuki != null && isZeinuki*/" +
					" SUM(ROUND(CAST(t1.discount_all - (t1.discount_all/(1 + in_consumption_tax)) AS decimal), 0)) AS srDiscount," +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
					"COALESCE(SUM(t1.discount_all), 0) AS srDiscount, " +
					"/*END*/" +
					"/*IF isZeinuki != null && isZeinuki*/" +
					"COALESCE(SUM(t1.total_sales), 0) - COALESCE(SUM(t1.in_consumption_tax), 0) AS srSalTotal, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
					"COALESCE(SUM(t1.total_sales), 0) AS srSalTotal, " +
					"/*END*/" +

					"/*IF isZeinuki != null && isZeinuki*/" +
					"COALESCE(SUM(t1.cash_sales), 0) - COALESCE(SUM(t1.cash_sales_tax), 0) AS salSaleProceedsCash, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
					"COALESCE(SUM(t1.cash_sales), 0) AS salSaleProceedsCash, " +
					"/*END*/" +

					"/*IF isZeinuki != null && isZeinuki*/" +
					"COALESCE(SUM(t1.credit_sales), 0) - COALESCE(SUM(t1.credit_sales_tax), 0) AS salSaleProceedsCredit, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
					"COALESCE(SUM(t1.credit_sales), 0) AS salSaleProceedsCredit, " +
					"/*END*/" +

					"/*IF isZeinuki != null && isZeinuki*/" +
					"COALESCE(SUM(t1.ticket_sell_sales), 0) - COALESCE(SUM(t1.ticket_sell_sales_tax), 0) AS salSaleProceedsTicket, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
					"COALESCE(SUM(t1.ticket_sell_sales), 0) AS salSaleProceedsTicket, " +
					"/*END*/" +

					"/*IF isZeinuki != null && isZeinuki*/" +
					"COALESCE(SUM(t1.receivable_sales), 0) - COALESCE(SUM(t1.receivable_sales_tax), 0) AS salSaleProceedsReceivable, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
					"COALESCE(SUM(t1.receivable_sales), 0) AS salSaleProceedsReceivable, " +
					"/*END*/" +

					"SUM(t1.total_visitor_count) AS srHeadCount, " +
					"0 AS srGroupCount, " +
					"SUM(t1.new_customert_count) AS srFirstHeadCount, " +
					"SUM(t1.repeat_customert_count) AS srRepeaterHeadCount, " +
					"SUM(t1.total_settlement_fee) AS sal_settlement_fee, " +
					"SUM(t1.total_postage) AS sal_postage, " +
					"SUM(t1.use_ticket) AS use_ticket " +
				"FROM " +
					"sales_daily_summary t1 " +
				"WHERE " +
					"t1.company_cd = /*companyCd*/ " +
				"AND t1.open_date >= TO_CHAR(cast(/*startOpenDate*/ AS date), 'yyyyMMdd') " +
				"AND t1.open_date <= TO_CHAR(cast(/*endOpenDate*/ AS date), 'yyyyMMdd') " +
				"GROUP BY SUBSTRING(t1.open_date,1,4) || '/' || SUBSTRING(t1.open_date,5,2) " +
			") salt ON day.open_date = salt.open_date " +

			// 目標金額
			"LEFT JOIN ( " +
				"SELECT " +
					"to_char(som.objectives_date,'" + HmConst.FORMAT_YYYYMM + "') AS open_date, " +
					"SUM(som.objectives_proceeds) AS objectives_proceeds " +
				"FROM sales_objectives_monthly som " +
				"WHERE som.company_cd = /*companyCd*/ " +
				"AND EXISTS ( " +
					"SELECT * " +
					"FROM tenpo_group_mapping tgm " +
					"WHERE tgm.company_cd = /*companyCd*/ " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm.office_cd = som.office_cd " +
				") " +
				"GROUP BY to_char(som.objectives_date,'" + HmConst.FORMAT_YYYYMM + "') " +
			") so " +
			"ON day.open_date = so.open_date " +

			"ORDER BY day.open_date ASC ")
	@Arguments( { "companyCd", "tenpoGroupNo", "startOpenDate", "endOpenDate", "isZeinuki"})
	public List<SalesResultsDto> selectSalesResultsYearDelay( Integer companyCd,Integer tenpoGroupNo, Date startOpenDate, Date endOpenDate, Boolean isZeinuki);

	/**
	 * 日間売上実績詳細表取得
	 * @param 会社コード、オフィスコード、集計日の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"timely.time AS srTimely, " +
				"COALESCE(salt.srSalGoodsSubtotal,0) AS srSalGoodsSubtotal, " +
				"COALESCE(salt.srDiscount,0) AS srDiscount, " +
				"COALESCE(salt.srSalTotal,0) AS srSalTotal, " +
				"COALESCE(salt.salSaleProceedsCash,0) AS salSaleProceedsCash, " +
				"COALESCE(salt.salSaleProceedsCredit,0) AS salSaleProceedsCredit, " +
				"COALESCE(salt.salSaleProceedsTicket,0) AS salSaleProceedsTicket, " +
				"COALESCE(salt.salSaleProceedsReceivable,0) AS salSaleProceedsReceivable, " +
				"COALESCE(salt.srHeadCount,0) AS srHeadCount, " +
				"COALESCE(salt.srGroupCount,0) AS srGroupCount, " +
				"COALESCE(salt.srFirstHeadCount,0) AS srFirstHeadCount, " +
				"COALESCE(salt.srRepeaterHeadCount,0) AS srRepeaterHeadCount, " +
				"COALESCE(salt.sal_settlement_fee,0) AS sal_settlement_fee, " +
				"COALESCE(salt.sal_postage,0) AS sal_postage, " +
				"CASE WHEN COALESCE(salt.srHeadCount,0) != 0 THEN " +
					"CAST(COALESCE(salt.srSalTotal,0) AS decimal) / CAST(COALESCE(salt.srHeadCount,0) AS decimal) " +
				"ELSE " +
					"0 " +
				"END AS srSalTotalPerHeadCnt," +
				"CASE WHEN COALESCE(salt.srGroupCount, 0 ) != 0 THEN " +
					"CAST(COALESCE(salt.srSalTotal,0) AS decimal) / CAST(COALESCE(salt.srGroupCount, 0 ) AS decimal) " +
				"ELSE " +
					"0 " +
				"END AS srSalTotalPerGroupCnt " +
				// 2018/9/19 更新（パラメータ追加：画面上での指定日付をパラメータとして渡す）
				// ",get_receivable_payment_timely(/*companyCd*/, /*tenpoGroupNo*/, timely.time) AS receivablePayment " +
				",get_receivable_payment_timely(/*companyCd*/, /*tenpoGroupNo*/, /*date*/, timely.time) AS receivablePayment " +
				",COALESCE(uc.chargeTicketsUsed, 0) AS chargeTicketsUsed " +
			"FROM ( " +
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
						"FROM sales_result_sal1_temp sal1 " +
						"WHERE EXISTS ( " +
							"SELECT * " +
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
							"SELECT * " +
							"FROM tenpo_group_mapping tgm " +
							"WHERE tgm.company_cd = /*companyCd*/ " +
							"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND tgm.office_cd = cdt1.office_cd " +
						") " +
					") salcdt " +
				") open_date " +
				"CROSS JOIN " +
					"days " +
				"WHERE to_timestamp(to_char(open_date.sta_date,'" + HmConst.FORMAT_YYYYMMDD + " HH24:00:00'),'" + HmConst.FORMAT_YYYYMMDD + " HH24:MI:SS') + (CAST('01:00:00' AS time) * days.days_count) <= open_date.end_date " +
				"ORDER BY time ASC " +
			") timely " +
			"LEFT JOIN ( " +
				"SELECT " +
					"to_timestamp(tochar(sal.sal_sales_date,'" + HmConst.FORMAT_YYYYMMDD + " HH24:00:00'),'" + HmConst.FORMAT_YYYYMMDD + " HH24:MI:SS') AS time, " +
					"SUM(sal.sal_goods_subtotal) AS srSalGoodsSubtotal, " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//					"SUM(sal.sal_total) - SUM(sal.sal_goods_subtotal) AS srDiscount, " +
//					"SUM(sal.sal_total) AS srSalTotal, " +
					"/*IF isZeinuki != null && isZeinuki*/" +
					" SUM(ROUND(CAST(sal.sal_discount_all - (sal.sal_discount_all/(1 + sal_consumption_tax_rate)) AS decimal), 0)) AS srDiscount," +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
					"SUM(sal.sal_discount_all) AS srDiscount, " +
					"/*END*/" +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE( SUM(sal.sal_sale_proceeds), 0 ) - COALESCE( SUM(sal.sal_consumption_tax), 0 ) AS srSalTotal, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"SUM(sal.sal_sale_proceeds) AS srSalTotal, " +
					"/*END*/" +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE( SUM(sal.sal_sale_proceeds_cash), 0 ) - COALESCE( SUM(st.cash_consumption_tax), 0 ) AS salSaleProceedsCash, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"SUM(sal.sal_sale_proceeds_cash) AS salSaleProceedsCash, " +
					"/*END*/" +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE( SUM(sal.sal_sale_proceeds_credit), 0 ) - COALESCE( SUM(st.credit_consumption_tax), 0 ) AS salSaleProceedsCredit, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"SUM(sal.sal_sale_proceeds_credit) AS salSaleProceedsCredit, " +
					"/*END*/" +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE( SUM(sal.sal_sale_proceeds_ticket), 0 ) - COALESCE( SUM(st.ticket_consumption_tax), 0 ) AS salSaleProceedsTicket, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"SUM(sal.sal_sale_proceeds_ticket) AS salSaleProceedsTicket, " +
					"/*END*/" +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE( SUM(sal.sal_sale_proceeds_receivable), 0 ) - COALESCE( SUM(st.receivable_consumption_tax), 0 ) AS salSaleProceedsReceivable, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"SUM(sal.sal_sale_proceeds_receivable) AS salSaleProceedsReceivable, " +
					"/*END*/" +
					"SUM(sal.sal_head_count) AS srHeadCount, " +
					"COUNT( DISTINCT sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no ) AS srGroupCount, " +
					"SUM(CASE WHEN sal.first_visit_flg AND NOT sal.sal_company_sales_flag THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) AS srFirstHeadCount, " +
					"SUM(CASE WHEN NOT sal.first_visit_flg AND NOT sal.sal_company_sales_flag THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) AS srRepeaterHeadCount, " +
					"SUM(sal.sal_settlement_fee) AS sal_settlement_fee, " +
					"SUM(sal.sal_postage) AS sal_postage " +
				"FROM ( " +
					"SELECT " +
						"sal1.*," +
						//新規売上true、リピーター売上false、非会員売上nullとなる
						"is_first_visit(sal1.company_cd, sal1.office_cd, sal1.sal_term_id, sal1.sales_no, sal1.sal_kaiin_no, sal1.sal_open_date) AS first_visit_flg " +
					"FROM sales_result_sal1_temp sal1 " +

// 売上明細の存在しない売上は除外しなければならない(購入品無し、全商品返品)
					"INNER JOIN ( " +
						// 売上
						"SELECT " +
							"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
						"FROM sales_result_sal1_temp sa " +

						"INNER JOIN sales_details sd " +
						"ON sd.company_cd = sa.company_cd " +
						"AND sd.office_cd = sa.office_cd " +
						"AND sd.sad_term_id = sa.sal_term_id " +
						"AND sd.sales_no = sa.sales_no " +
						"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +

						"UNION " +

						// コースチケット利用
						"SELECT " +
							"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
						"FROM sales_result_sal1_temp sa " +

						"INNER JOIN sales_course_tickets_details sctd " +
						"ON sctd.company_cd = sa.company_cd " +
						"AND sctd.used_office_cd = sa.office_cd " +
						"AND sctd.used_term_id = sa.sal_term_id " +
						"AND sctd.used_sales_no = sa.sales_no " +
						"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)

						"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
					") sad " +
					"ON sad.company_cd = sal1.company_cd " +
					"AND sad.office_cd = sal1.office_cd " +
					"AND sad.sal_term_id = sal1.sal_term_id " +
					"AND sad.sales_no = sal1.sales_no " +

					"WHERE EXISTS ( " +
						"SELECT * " +
						"FROM tenpo_group_mapping tgm " +
						"WHERE tgm.company_cd = /*companyCd*/ " +
						"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND tgm.office_cd = sal1.office_cd " +
					") " +
				")sal " +
				"LEFT OUTER JOIN sales_tax st " +
				"ON sal.company_cd = st.company_cd " +
				"AND sal.office_cd = st.office_cd " +
				"AND sal.sal_term_id = st.term_id " +
				"AND sal.sales_no = st.sales_no " +
				"GROUP BY to_timestamp(tochar(sal.sal_sales_date,'" + HmConst.FORMAT_YYYYMMDD + " HH24:00:00'),'" + HmConst.FORMAT_YYYYMMDD + " HH24:MI:SS') " +
			") salt " +
			"ON timely.time = salt.time " +

			//チャージチケット利用
			"LEFT JOIN (" +
				"SELECT " +
					"to_timestamp(tochar(s.sal_sales_date,'" + HmConst.FORMAT_YYYYMMDD + " HH24:00:00'),'" + HmConst.FORMAT_YYYYMMDD + " HH24:MI:SS') AS time " +
					",SUM(COALESCE(s.sal_use_charge, 0)) AS chargeTicketsUsed " +	// チャージチケット利用
				"FROM sales_result_sal1_temp s " +
				"WHERE EXISTS ( " +
					"SELECT 1 " +
					"FROM tenpo_group_mapping tgm " +
					"WHERE tgm.company_cd = /*companyCd*/327 " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/929 " +
					"AND tgm.office_cd = s.office_cd " +
				") " +

				"GROUP BY to_timestamp(tochar(s.sal_sales_date,'" + HmConst.FORMAT_YYYYMMDD + " HH24:00:00'),'" + HmConst.FORMAT_YYYYMMDD + " HH24:MI:SS') " +
			") uc " +
			"ON timely.time = uc.time " +

			"ORDER BY timely.time ASC "
			)
	@Arguments( { "companyCd", "tenpoGroupNo", "date", "isZeinuki"})
	public List<SalesResultsDto> selectSalesResultsDays( Integer companyCd,Integer tenpoGroupNo, Timestamp date, Boolean isZeinuki );

	/**
	 * 合計 月間売上実績詳細表（日間）取得
	 * @param 会社コード、オフィスコード、集計月の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"to_timestamp(day.open_date,'YYYY-MM-DD') AS srOpenDate, " +
				"COALESCE(salt.srSalGoodsSubtotal,0) AS srSalGoodsSubtotal, " +
				"COALESCE(salt.srDiscount,0) AS srDiscount, " +
				"COALESCE(salt.srSalTotal,0) AS srSalTotal, " +
				"COALESCE(salt.srHeadCount,0) AS srHeadCount, " +
				"COALESCE(salt.srGroupCount,0) AS srGroupCount, " +
				"COALESCE(salt.srFirstHeadCount,0) AS srFirstHeadCount, " +
				"COALESCE(salt.srRepeaterHeadCount,0) AS srRepeaterHeadCount, " +
				"CASE WHEN COALESCE(salt.srHeadCount,0) != 0 THEN " +
					"CAST(COALESCE(salt.srSalTotal,0) AS decimal) / CAST(COALESCE(salt.srHeadCount,0) AS decimal) " +
				"ELSE " +
					"0 " +
				"END AS srSalTotalPerHeadCnt," +
				"CASE WHEN COALESCE(salt.srGroupCount, 0 ) != 0 THEN " +
					"CAST(COALESCE(salt.srSalTotal,0) AS decimal) / CAST(COALESCE(salt.srGroupCount, 0 ) AS decimal) " +
				"ELSE " +
					"0 " +
				"END AS srSalTotalPerGroupCnt " +
			"FROM ( " +
				"SELECT " +
					"to_char(to_date(/*date*/,'YYYY-MM-DD'),'YYYY-MM-DD') AS open_date " +
			") day " +
			"LEFT JOIN ( " +
				"SELECT " +
					"to_char(sal.sal_open_date,'YYYY-MM-DD') AS open_date, " +
					"SUM(sal.sal_goods_subtotal) AS srSalGoodsSubtotal, " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//					"SUM(sal.sal_total) - SUM(sal.sal_goods_subtotal) AS srDiscount, " +
//					"SUM(sal.sal_total) AS srSalTotal, " +
					"SUM(sal.sal_discount_all) AS srDiscount, " +
					"SUM(sal.sal_sale_proceeds) AS srSalTotal, " +
					"SUM(sal.sal_head_count) AS srHeadCount, " +
					"COUNT( DISTINCT sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no ) AS srGroupCount, " +
					"SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) AS srFirstHeadCount, " +
					"SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END) AS srRepeaterHeadCount " +
				"FROM ( " +
					"SELECT " +
						"sal1.*," +
						"COALESCE( ( " +
							"SELECT " +//このSELECTは新規売上true、リピーター売上false、非会員売上nullとなる
								"CASE " +
									"WHEN " +
										"salp.company_cd = sal1.company_cd " +
										"AND salp.office_cd = sal1.office_cd " +
										"AND salp.sales_no = sal1.sales_no " +
									"THEN true " +
									"ELSE false " +
								"END " +
							"FROM " +
								"sales salp " +
							"WHERE " +
								"salp.company_cd = sal1.company_cd " +
								"AND salp.office_cd = sal1.office_cd " +
								"AND salp.sal_returned_flg = sal1.sal_returned_flg " +
								"AND sal1.sal_kaiin_no IS NOT NULL " +
								"AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
							"ORDER BY salp.sal_sales_date ASC LIMIT 1" +
						") , true) AS first_visit_flg " +//非会員は新規として扱うためtrue
					"FROM " +
						"sales sal1 " +

// 売上明細の存在しない売上は除外しなければならない(購入品無し、全商品返品)
					"INNER JOIN " +
						"( " +
							// 売上
							"SELECT " +
								"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
							"FROM sales sa " +
							"INNER JOIN sales_details sd " +
								"ON sd.company_cd = sa.company_cd " +
								"AND sd.office_cd = sa.office_cd " +
								"AND sd.sad_term_id = sa.sal_term_id " +
								"AND sd.sales_no = sa.sales_no " +
							"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +

							"UNION " +

							// コースチケット利用
							"SELECT " +
								"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
							"FROM sales sa " +
							"INNER JOIN sales_course_tickets_details sctd " +
								"ON sctd.company_cd = sa.company_cd " +
								"AND sctd.used_office_cd = sa.office_cd " +
								"AND sctd.used_term_id = sa.sal_term_id " +
								"AND sctd.used_sales_no = sa.sales_no " +
								"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
							"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
						") sad " +
							"ON sad.company_cd = sal1.company_cd " +
							"AND sad.office_cd = sal1.office_cd " +
							"AND sad.sal_term_id = sal1.sal_term_id " +
							"AND sad.sales_no = sal1.sales_no " +

					"WHERE " +
						"sal1.company_cd = /*companyCd*/ " +
						"AND sal1.office_cd = /*officeCd*/ " +
						"AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
//						"AND sal1.sal_head_count <> 0 "+
				")sal " +
				"GROUP BY " +
					"to_char(sal.sal_open_date,'YYYY-MM-DD') " +
			") salt " +
			"ON " +
				"day.open_date = salt.open_date " +
			"ORDER BY " +
				"day.open_date ASC "
			)
	@Arguments( { "companyCd", "officeCd", "date"})
	public SalesResultsDto selectTotalSalesResultsDays( Integer companyCd,Integer officeCd, Timestamp date );

	/**
	 * 比較表用の売上実績データ取得（期間指定）
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startOpenDate
	 * @param endOpenDate
	 * @param isZeinuki
	 * @return
	 */
	@Sql(	"SELECT " +
				"/*IF isZeinuki != null && isZeinuki*/" +
					"COALESCE(SUM(sal.sal_sale_proceeds),0) - COALESCE(SUM(sal.sal_consumption_tax),0) AS srSalTotal, " +
				"/*END*/" +
				"/*IF isZeinuki == null || !isZeinuki*/" +
					"COALESCE(SUM(sal.sal_sale_proceeds),0) AS srSalTotal, " +
				"/*END*/" +
				"COALESCE(SUM(sal.sal_head_count),0) AS srHeadCount, " +
				"COALESCE(COUNT( DISTINCT sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no ), 0 ) AS srGroupCount, " +
				"CASE WHEN COALESCE(SUM(sal.sal_head_count),0) != 0 THEN " +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"(CAST(COALESCE(SUM(sal.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(SUM(sal.sal_head_count),0) AS decimal) " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"CAST(COALESCE(SUM(sal.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(SUM(sal.sal_head_count),0) AS decimal) " +
					"/*END*/" +
				"ELSE " +
					"0 " +
				"END AS srSalTotalPerHeadCnt, " +
				"CASE WHEN COALESCE(COUNT( DISTINCT sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no ), 0 ) != 0 THEN " +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"(CAST(COALESCE(SUM(sal.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(COUNT( DISTINCT sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no ), 0 ) AS decimal) " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"CAST(COALESCE(SUM(sal.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(COUNT( DISTINCT sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no ), 0 ) AS decimal) " +
					"/*END*/" +
				"ELSE " +
					"0 " +
				"END AS srSalTotalPerGroupCnt " +
			"FROM " +
				"sales sal " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				"AND sal.sal_open_date BETWEEN date_trunc('day', cast(/*startOpenDate*/ AS timestamp)) AND date_trunc('day', cast(/*endOpenDate*/ AS timestamp)) " +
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
				// 売上客数とコースチケット利用客数が重複しないと
				"AND (EXISTS ( " +
					"SELECT 1 " +
					"FROM sales_details sd " +
					"WHERE sd.company_cd = sal.company_cd " +
					"AND sd.office_cd = sal.office_cd " +
					"AND sd.sad_term_id = sal.sal_term_id " +
					"AND sd.sales_no = sal.sales_no ) " +
				"OR EXISTS ( " +
					"SELECT 1 " +
					"FROM sales_course_tickets_details sctd " +
					"WHERE sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +	// 利用済み区分：1(利用済み)
					"AND sctd.company_cd = sal.company_cd " +
					"AND sctd.used_office_cd = sal.office_cd " +				// 利用した店舗コード
					"AND sctd.used_term_id = sal.sal_term_id " +				// 利用した端末ID
					"AND sctd.used_sales_no = sal.sales_no )) " 					// 利用したレシート番号
			)
	@Arguments({"companyCd", "tenpoGroupNo", "startOpenDate", "endOpenDate", "isZeinuki"})
	public SalesResultsDto selectSalesResultsHikaku(Integer companyCd, Integer tenpoGroupNo, Timestamp startOpenDate, Timestamp endOpenDate, Boolean isZeinuki);

	/**
	 * 期間売上テンポラリ作成 (sales_result_sal1_temp ... 当日)
	 *
	 * @param companyCd
	 * @param date
	 */
	@Sql(	"CREATE TEMPORARY TABLE " +
				"sales_result_sal1_temp AS " +
			"SELECT " +
				"* " +
			"FROM " +
				"sales " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND " +
				"sal_open_date = /*date*/ ")
	@Arguments({ "companyCd", "date" })
	public void createSalesResultSal1Temp(Integer companyCd, Date date);

	/**
	 * 期間売上テンポラリ主キー作成 (sales_result_sal1_temp ... 当日)
	 */
	@Sql(	"ALTER TABLE sales_result_sal1_temp " +
			"ADD CONSTRAINT sales_result_sal1_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sal_term_id, sales_no) ")
	public void createSalesResultSal1TempPkey();

	/**
	 * 期間売上テンポラリ削除 (sales_result_sal1_temp ... 当日)
	 */
	@Sql("DROP TABLE sales_result_sal1_temp ")
	public void deleteSalesResultSal1Temp();
}
