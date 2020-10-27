/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma030;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 売上ランキングDAO
 * @author shirokawa
 *
 */
@S2Dao(bean=SalesRankingDto.class)
public interface SalesRankingDao {

	/**
	 * 店舗別売上ランキング取得
	 * @author matuda
	 * @return
	 */
	@Sql(
			"SELECT " +
				"now_sal.rank AS now_rank, " +
				"previous_sal.rank AS previous_rank, " +
				"now_sal.sal_sale_proceeds AS now_sal_sale_proceeds, " +
				"previous_sal.sal_sale_proceeds AS previous_sal_sale_proceeds, " +
				"now_sal.of_name AS tenpo_group_name " +
			"FROM ( " +
				"SELECT " +
					"nsal_rank.rank, " +
					"nsal.office_cd, " +
					"nsal.of_name, " +
					"nsal.of_kname, " +
					"nsal.sal_sale_proceeds " +
				"FROM ( " +
					"SELECT " +
						"nof.office_cd, " +
						"nof.of_name, " +
						"nof.of_kname, " +
						"COALESCE(SUM(nsal1.sal_sale_proceeds),0) AS sal_sale_proceeds " +
					"FROM ( " +
						"SELECT " +
							"DISTINCT ON(ofp.company_cd,ofp.office_cd) ofp.office_cd,ofp.of_name,ofp.of_kname " +
						"FROM " +
							"office_of_period ofp " +
						"WHERE " +
							"ofp.company_cd = /*companyCd*/  " +
							"AND to_char(date_trunc('month',CAST(/*date*/ AS timestamp) - cast('1 months' AS interval)),'" + HmConst.FORMAT_YYYYMMDD + "') < to_char(ofp.op_end_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
							"AND to_char(CAST(/*date*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') >= to_char(ofp.op_start_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
						"ORDER BY " +
							"ofp.company_cd ASC,ofp.office_cd ASC,ofp.op_start_date DESC " +
					") nof " +
					"LEFT JOIN " +
						"sales nsal1 " +
					"ON " +
						"nsal1.company_cd = /*companyCd*/ " +
						"AND nsal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
						"AND tochar(nsal1.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = to_char(CAST(/*date*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') " +
						"AND nof.office_cd = nsal1.office_cd " +
					"GROUP BY " +
						"nof.office_cd,nof.of_name,nof.of_kname " +
				") nsal " +
				"INNER JOIN ( " +
					"SELECT " +
						"sal_sale_proceeds,MIN(rank) AS rank " +
					"FROM ( " +
						"SELECT " +
							"sal_sale_proceeds,row_number() over() AS rank " +
						"FROM ( " +
							"SELECT " +
								"sal_sale_proceeds " +
							"FROM ( " +
								"SELECT " +
									"SUM(nsalr.sal_sale_proceeds) AS sal_sale_proceeds " +
								"FROM " +
									"sales nsalr " +
								"WHERE " +
									"nsalr.company_cd = /*companyCd*/ " +
									"AND nsalr.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
									"AND tochar(nsalr.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = to_char(CAST(/*date*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') " +
								"GROUP BY " +
									"nsalr.office_cd " +
								"UNION ALL " +
								"SELECT " +
									"0 AS sal_sale_proceeds " +
							") nsalr_total " +
							"ORDER BY " +
								"sal_sale_proceeds DESC " +
						") nsalr_order " +
					") nsalr_number " +
					"GROUP BY " +
						"sal_sale_proceeds " +
				") nsal_rank " +
				"ON " +
					"nsal.sal_sale_proceeds = nsal_rank.sal_sale_proceeds " +
			") now_sal " +
			"LEFT JOIN ( " +
				"SELECT " +
					"psal_rank.rank, " +
					"psal.office_cd, " +
					"psal.sal_sale_proceeds " +
				"FROM ( " +
					"SELECT " +
						"pof.office_cd, " +
						"COALESCE(SUM(psal1.sal_sale_proceeds),0) AS sal_sale_proceeds " +
					"FROM ( " +
						"SELECT " +
							"DISTINCT ON(ofp.company_cd,ofp.office_cd) ofp.office_cd " +
						"FROM " +
							"office_of_period ofp " +
						"WHERE " +
							"ofp.company_cd = /*companyCd*/  " +
							"AND to_char(date_trunc('month',CAST(/*date*/ AS timestamp) - cast('1 months' AS interval)),'" + HmConst.FORMAT_YYYYMMDD + "') < to_char(ofp.op_end_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
							"AND to_char(CAST(/*date*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') >= to_char(ofp.op_start_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
						"ORDER BY " +
							"ofp.company_cd ASC,ofp.office_cd ASC,ofp.op_start_date DESC " +
					") pof " +
					"LEFT JOIN " +
						"sales psal1 " +
					"ON " +
						"psal1.company_cd = /*companyCd*/ " +
						"AND psal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
						"AND tochar(psal1.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = to_char(CAST(/*date*/ AS timestamp) - cast('1 months' AS INTERVAL),'" + HmConst.FORMAT_YYYYMM + "') " +
						"AND pof.office_cd = psal1.office_cd " +
					"GROUP BY " +
						"pof.office_cd " +
				") psal " +
				"INNER JOIN ( " +
					"SELECT " +
						"sal_sale_proceeds,MIN(rank) AS rank " +
					"FROM ( " +
						"SELECT " +
							"sal_sale_proceeds,row_number() over() AS rank " +
						"FROM ( " +
							"SELECT " +
								"sal_sale_proceeds " +
							"FROM ( " +
								"SELECT " +
									"SUM(psalr.sal_sale_proceeds) AS sal_sale_proceeds " +
								"FROM " +
									"sales psalr " +
								"WHERE " +
									"psalr.company_cd = /*companyCd*/ " +
									"AND psalr.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
									"AND tochar(psalr.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = to_char(CAST(/*date*/ AS timestamp) - CAST('1 months' AS INTERVAL),'" + HmConst.FORMAT_YYYYMM + "') " +
								"GROUP BY " +
									"psalr.office_cd " +
								"UNION ALL " +
								"SELECT " +
									"0 AS sal_sale_proceeds " +
							") psalr_total " +
							"ORDER BY " +
								"sal_sale_proceeds DESC " +
						") psalr_order " +
					") psalr_number " +
					"GROUP BY " +
						"sal_sale_proceeds " +
				") psal_rank " +
				"ON " +
					"psal.sal_sale_proceeds = psal_rank.sal_sale_proceeds " +
			") previous_sal " +
			"ON " +
				"now_sal.office_cd = previous_sal.office_cd " +
			"ORDER BY " +
				"now_sal.rank ASC,now_sal.of_kname ASC,now_sal.of_name ASC,now_sal.office_cd ASC " +
			"LIMIT 10 "
		)
	@Arguments( { "companyCd","date"})
	public List<SalesRankingDto> selectTenpoRanking(Integer companyCd,Timestamp date);

	/**
	 * 担当別売上ランキング取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"now_sal.rank AS now_rank, " +
				"previous_sal.rank AS previous_rank, " +
				"now_sal.sal_sale_proceeds AS now_sal_sale_proceeds, " +
				"previous_sal.sal_sale_proceeds AS previous_sal_sale_proceeds, " +
				"now_sal.ha_user_name AS ha_user_name, " +
				"now_sal.tenpo_group_name AS tenpo_group_name " +
			"FROM ( " +
				"SELECT " +
					"nsal_rank.rank, " +
					"nsal.ha_user_id, " +
					"nsal.ha_user_name, " +
					"nsal.ha_user_furigana, " +
					"nsal.tenpo_group_name, " +
					"nsal.sal_sale_proceeds " +
				"FROM ( " +
					"SELECT " +
						"nhu.ha_user_id, " +
						"nhu.ha_user_name, " +
						"nhu.ha_user_furigana, " +
						"tg.tenpo_group_name, " +
						"COALESCE(SUM(nsal1.sal_sale_proceeds),0) AS sal_sale_proceeds " +
					"FROM ( " +
						"SELECT " +
							"DISTINCT ON(hup.company_cd,hup.ha_user_id) hup.ha_user_id,hup.ha_user_name,hup.ha_user_furigana,hup.tenpo_group_no " +
						"FROM " +
							"hansoku_user_of_period hup " +
						"WHERE " +
							"hup.company_cd = /*companyCd*/ " +
							"AND to_char(date_trunc('month',CAST(/*date*/ AS timestamp) - cast('1 months' AS interval)),'" + HmConst.FORMAT_YYYYMMDD + "') < to_char(hup.op_end_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
							"AND to_char(CAST(/*date*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') >= to_char(hup.op_start_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
						"ORDER BY " +
							"hup.company_cd ASC,hup.ha_user_id ASC,hup.op_start_date DESC " +
					") nhu " +
					"INNER JOIN ( " +
						"SELECT " +
							"DISTINCT ON(tgp.company_cd,tgp.tenpo_group_no) tgp.tenpo_group_no,tgp.tenpo_group_name " +
						"FROM " +
							"tenpo_group_of_period tgp " +
						"WHERE " +
							"tgp.company_cd = /*companyCd*/ " +
							"AND to_char(date_trunc('month',CAST(/*date*/ AS timestamp) - cast('1 months' AS interval)),'" + HmConst.FORMAT_YYYYMMDD + "') < to_char(tgp.op_end_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
							"AND to_char(CAST(/*date*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') >= to_char(tgp.op_start_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
						"ORDER BY " +
							"tgp.company_cd ASC,tgp.tenpo_group_no ASC,tgp.op_start_date DESC " +
					") tg " +
					"ON " +
						"nhu.tenpo_group_no = tg.tenpo_group_no " +
					"LEFT JOIN (" +
//						"sales nsal1 " +
						"SELECT " +
							"ss.sal_ha_user_id, " +
							"COALESCE(SUM(ss.sale_proceeds), 0) AS sal_sale_proceeds " +
						"FROM ( " +
		
							"SELECT " +
								"sal.company_cd, " +
								"sal.office_cd, " +
								"sal.sal_term_id, " +
								"sal.sales_no, " +
								"sas.ha_user_id AS sal_ha_user_id, " +
								"COALESCE(SUM(sas.sale_proceeds - sas.sale_proceeds_charge), 0) AS sale_proceeds " +
							"FROM sales sal " +
		
							"INNER JOIN sales_staff sas " +
							"ON sas.company_cd = sal.company_cd " +
							"AND sas.office_cd = sal.office_cd " +
							"AND sas.term_id = sal.sal_term_id " +
							"AND sas.sales_no = sal.sales_no " +
							"AND sas.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
							"AND sas.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
		
							"WHERE sal.company_cd = /*companyCd*/ " +
							"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
							"AND sal.sal_company_sales_flag = false " +
							"AND TO_CHAR(sal.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "') = TO_CHAR(CAST(/*date*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') " +
							"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sas.ha_user_id " +
		
							"UNION ALL " +
							"SELECT " +
								"sal.company_cd, " +
								"sal.office_cd, " +
								"sal.sal_term_id, " +
								"sal.sales_no, " +
								"sal.sal_ha_user_id, " +
								"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS sale_proceeds " +
							"FROM sales sal " +
		
							"INNER JOIN sales_details sad " +
							"ON sad.company_cd = sal.company_cd " +
							"AND sad.sales_no = sal.sales_no " +
							"AND sad.office_cd = sal.office_cd " +
							"AND sad.sad_term_id = sal.sal_term_id " +
		
							"WHERE sal.company_cd = /*companyCd*/ " +
							"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
							"AND sal.sal_company_sales_flag = true " +
							"AND TO_CHAR(sal.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "') = TO_CHAR(CAST(/*date*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') " +
							"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_ha_user_id " +
		
						") ss " +
						"GROUP BY ss.sal_ha_user_id " +
					") nsal1 "+
					"ON " +
//						"nsal1.company_cd = /*companyCd*/ " +
//						"AND nsal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//						"AND tochar(nsal1.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = to_char(CAST(/*date*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') " +
						"nhu.ha_user_id = nsal1.sal_ha_user_id " +
					"GROUP BY " +
						"nhu.ha_user_id, " +
						"nhu.ha_user_name, " +
						"nhu.ha_user_furigana, " +
						"tg.tenpo_group_name " +
				") nsal " +
				"INNER JOIN ( " +
					"SELECT " +
						"sal_sale_proceeds,MIN(rank) AS rank " +
					"FROM ( " +
						"SELECT " +
							"sal_sale_proceeds,row_number() over() AS rank " +
						"FROM ( " +
							"SELECT " +
								"sal_sale_proceeds " +
							"FROM ( " +

//								"SELECT " +
//									"SUM(nsalr.sal_sale_proceeds) AS sal_sale_proceeds " +
//								"FROM " +
//									"sales nsalr " +
//								"WHERE " +
//									"nsalr.company_cd = /*companyCd*/ " +
//									"AND nsalr.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//									"AND tochar(nsalr.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = to_char(CAST(/*date*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') " +
//								"GROUP BY " +
//									"nsalr.sal_ha_user_id " +
//								"UNION ALL " +
//								"SELECT " +
//									"0 AS sal_sale_proceeds " +

								"SELECT " +
									"COALESCE(SUM(ss.sale_proceeds), 0) AS sal_sale_proceeds " +
								"FROM ( " +
		
									"SELECT " +
										"sal.company_cd, " +
										"sal.office_cd, " +
										"sal.sal_term_id, " +
										"sal.sales_no, " +
										"sas.ha_user_id AS sal_ha_user_id, " +
										"COALESCE(SUM(sas.sale_proceeds - sas.sale_proceeds_charge), 0) AS sale_proceeds " +
									"FROM sales sal " +
		
									"INNER JOIN sales_staff sas " +
									"ON sas.company_cd = sal.company_cd " +
									"AND sas.office_cd = sal.office_cd " +
									"AND sas.term_id = sal.sal_term_id " +
									"AND sas.sales_no = sal.sales_no " +
									"AND sas.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
									"AND sas.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
		
									"WHERE sal.company_cd = /*companyCd*/ " +
									"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
									"AND sal.sal_company_sales_flag = false " +
									"AND TO_CHAR(sal.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "') = TO_CHAR(CAST(/*date*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') " +
									"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sas.ha_user_id " +
		
									"UNION ALL " +
									"SELECT " +
										"sal.company_cd, " +
										"sal.office_cd, " +
										"sal.sal_term_id, " +
										"sal.sales_no, " +
										"sal.sal_ha_user_id, " +
										"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS sale_proceeds " +
									"FROM sales sal " +
		
									"INNER JOIN sales_details sad " +
									"ON sad.company_cd = sal.company_cd " +
									"AND sad.sales_no = sal.sales_no " +
									"AND sad.office_cd = sal.office_cd " +
									"AND sad.sad_term_id = sal.sal_term_id " +
		
									"WHERE sal.company_cd = /*companyCd*/ " +
									"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
									"AND sal.sal_company_sales_flag = true " +
									"AND TO_CHAR(sal.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "') = TO_CHAR(CAST(/*date*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') " +
									"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_ha_user_id " +
		
								") ss " +
								"GROUP BY ss.sal_ha_user_id " +
		
								"UNION ALL " +
								"SELECT 0 AS sal_sale_proceeds " +

							") nsalr_total " +
							"ORDER BY " +
								"sal_sale_proceeds DESC " +
						") nsalr_order " +
					") nsalr_number " +
					"GROUP BY " +
						"sal_sale_proceeds " +
				") nsal_rank " +
				"ON " +
					"nsal.sal_sale_proceeds = nsal_rank.sal_sale_proceeds " +
			") now_sal " +
			"LEFT JOIN ( " +
				"SELECT " +
					"psal_rank.rank, " +
					"psal.ha_user_id, " +
					"psal.sal_sale_proceeds " +
				"FROM ( " +
					"SELECT " +
						"phu.ha_user_id, " +
						"COALESCE(SUM(psal1.sal_sale_proceeds),0) AS sal_sale_proceeds " +
					"FROM ( " +
						"SELECT " +
							"DISTINCT ON(hup.company_cd,hup.ha_user_id) hup.ha_user_id " +
						"FROM " +
							"hansoku_user_of_period hup " +
						"WHERE " +
							"hup.company_cd = /*companyCd*/ " +
							"AND to_char(date_trunc('month',CAST(/*date*/ AS timestamp) - cast('1 months' AS interval)),'" + HmConst.FORMAT_YYYYMMDD + "') <= to_char(hup.op_end_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
							"AND to_char(CAST(/*date*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') >= to_char(hup.op_start_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
						"ORDER BY " +
							"hup.company_cd ASC,hup.ha_user_id ASC,hup.op_start_date DESC " +
					") phu " +
					"LEFT JOIN (" +
//						"sales psal1 " +
						"SELECT " +
							"ss.sal_ha_user_id, " +
							"COALESCE(SUM(ss.sale_proceeds), 0) AS sal_sale_proceeds " +
						"FROM ( " +
		
							"SELECT " +
								"sal.company_cd, " +
								"sal.office_cd, " +
								"sal.sal_term_id, " +
								"sal.sales_no, " +
								"sas.ha_user_id AS sal_ha_user_id, " +
								"COALESCE(SUM(sas.sale_proceeds - sas.sale_proceeds_charge), 0) AS sale_proceeds " +
							"FROM sales sal " +
		
							"INNER JOIN sales_staff sas " +
							"ON sas.company_cd = sal.company_cd " +
							"AND sas.office_cd = sal.office_cd " +
							"AND sas.term_id = sal.sal_term_id " +
							"AND sas.sales_no = sal.sales_no " +
							"AND sas.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
							"AND sas.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
		
							"WHERE sal.company_cd = /*companyCd*/ " +
							"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
							"AND sal.sal_company_sales_flag = false " +
							"AND TO_CHAR(sal.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "') = TO_CHAR(CAST(/*date*/ AS timestamp) - CAST('1 months' AS INTERVAL),'" + HmConst.FORMAT_YYYYMM + "') " +
							"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sas.ha_user_id " +
		
							"UNION ALL " +
							"SELECT " +
								"sal.company_cd, " +
								"sal.office_cd, " +
								"sal.sal_term_id, " +
								"sal.sales_no, " +
								"sal.sal_ha_user_id, " +
								"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS sale_proceeds " +
							"FROM sales sal " +
		
							"INNER JOIN sales_details sad " +
							"ON sad.company_cd = sal.company_cd " +
							"AND sad.sales_no = sal.sales_no " +
							"AND sad.office_cd = sal.office_cd " +
							"AND sad.sad_term_id = sal.sal_term_id " +
		
							"WHERE sal.company_cd = /*companyCd*/ " +
							"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
							"AND sal.sal_company_sales_flag = true " +
							"AND TO_CHAR(sal.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "') = TO_CHAR(CAST(/*date*/ AS timestamp) - CAST('1 months' AS INTERVAL),'" + HmConst.FORMAT_YYYYMM + "') " +
							"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_ha_user_id " +
		
						") ss " +
						"GROUP BY ss.sal_ha_user_id " +
					") psal1 " +
					"ON " +
//						"psal1.company_cd = /*companyCd*/ " +
//						"AND psal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//						"AND tochar(psal1.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = to_char(CAST(/*date*/ AS timestamp) - cast('1 months' AS INTERVAL),'" + HmConst.FORMAT_YYYYMM + "') " +
						"phu.ha_user_id = psal1.sal_ha_user_id " +
					"GROUP BY " +
						"phu.ha_user_id " +
				") psal " +
				"INNER JOIN ( " +
					"SELECT " +
						"sal_sale_proceeds,MIN(rank) AS rank " +
					"FROM ( " +
						"SELECT " +
							"sal_sale_proceeds,row_number() over() AS rank " +
						"FROM ( " +
							"SELECT " +
								"sal_sale_proceeds " +
							"FROM ( " +

//								"SELECT " +
//									"SUM(psalr.sal_sale_proceeds) AS sal_sale_proceeds " +
//								"FROM " +
//									"sales psalr " +
//								"WHERE " +
//									"psalr.company_cd = /*companyCd*/ " +
//									"AND psalr.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//									"AND tochar(psalr.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = to_char(CAST(/*date*/ AS timestamp) - CAST('1 months' AS INTERVAL),'" + HmConst.FORMAT_YYYYMM + "') " +
//								"GROUP BY " +
//									"psalr.sal_ha_user_id " +
//								"UNION ALL " +
//								"SELECT " +
//									"0 AS sal_sale_proceeds " +

							"SELECT " +
								"COALESCE(SUM(ss.sale_proceeds), 0) AS sal_sale_proceeds " +
							"FROM ( " +

								"SELECT " +
									"sal.company_cd, " +
									"sal.office_cd, " +
									"sal.sal_term_id, " +
									"sal.sales_no, " +
									"sas.ha_user_id AS sal_ha_user_id, " +
									"COALESCE(SUM(sas.sale_proceeds - sas.sale_proceeds_charge), 0) AS sale_proceeds " +
								"FROM sales sal " +

								"INNER JOIN sales_staff sas " +
								"ON sas.company_cd = sal.company_cd " +
								"AND sas.office_cd = sal.office_cd " +
								"AND sas.term_id = sal.sal_term_id " +
								"AND sas.sales_no = sal.sales_no " +
								"AND sas.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
								"AND sas.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

								"WHERE sal.company_cd = /*companyCd*/ " +
								"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
								"AND sal.sal_company_sales_flag = false " +
								"AND TO_CHAR(sal.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "') = TO_CHAR(CAST(/*date*/ AS timestamp) - CAST('1 months' AS INTERVAL),'" + HmConst.FORMAT_YYYYMM + "') " +
								"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sas.ha_user_id " +

								"UNION ALL " +
								"SELECT " +
									"sal.company_cd, " +
									"sal.office_cd, " +
									"sal.sal_term_id, " +
									"sal.sales_no, " +
									"sal.sal_ha_user_id, " +
									"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS sale_proceeds " +
								"FROM sales sal " +

								"INNER JOIN sales_details sad " +
								"ON sad.company_cd = sal.company_cd " +
								"AND sad.sales_no = sal.sales_no " +
								"AND sad.office_cd = sal.office_cd " +
								"AND sad.sad_term_id = sal.sal_term_id " +

								"WHERE sal.company_cd = /*companyCd*/ " +
								"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
								"AND sal.sal_company_sales_flag = true " +
								"AND TO_CHAR(sal.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "') = TO_CHAR(CAST(/*date*/ AS timestamp) - CAST('1 months' AS INTERVAL),'" + HmConst.FORMAT_YYYYMM + "') " +
								"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_ha_user_id " +

							") ss " +
							"GROUP BY ss.sal_ha_user_id " +

							"UNION ALL " +
							"SELECT 0 AS sal_sale_proceeds " +

							") psalr_total " +
							"ORDER BY " +
								"sal_sale_proceeds DESC " +
						") psalr_order " +
					") psalr_number " +
					"GROUP BY " +
						"sal_sale_proceeds " +
				") psal_rank " +
				"ON " +
					"psal.sal_sale_proceeds = psal_rank.sal_sale_proceeds " +
			") previous_sal " +
			"ON " +
				"now_sal.ha_user_id = previous_sal.ha_user_id " +
			"ORDER BY " +
				"now_sal.rank ASC,now_sal.ha_user_furigana ASC,now_sal.ha_user_name " +
			"LIMIT 10 "
			)
	@Arguments( { "companyCd","date"})
	public List<SalesRankingDto> selectHaUserRanking(Integer companyCd,Timestamp date);

}
