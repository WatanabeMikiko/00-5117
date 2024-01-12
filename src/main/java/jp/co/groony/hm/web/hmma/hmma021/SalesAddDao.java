/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 売上集計DAO
 * @author matuda
 *
 */
@S2Dao(bean=SalesAddDto.class)
public interface SalesAddDao {


	/**
	 * 参照期間内会計日別一覧取得
	 * @param skey　:会社コード　集計開始時間　集計終了時間、時間帯、販促ユーザＩＤ（顧客担当ＩＤ）、消費者種別、曜日コード
	 * @return
	 */
	@Sql(
			"SELECT " +
				"day.weekCd AS weekCd, " +
				"day.openDate AS openDate, " +
				"day.weekText AS weekText, " +
				"COALESCE( " +
					"COUNT( DISTINCT sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no ), " +
					"0 ) AS sumSalGroupCount, " +
				"COALESCE(SUM( sal.sal_head_count ), 0 ) AS sumSalHeadCount, " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//				"COALESCE(SUM( sal.sal_total ), 0 ) AS sumSalTotal, " +
				"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
					"COALESCE(SUM( sal.sal_sale_proceeds ), 0 ) - COALESCE(SUM( sal.sal_consumption_tax ), 0 ) AS sumSalTotal, " +
				"/*END*/" +
				"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
					"COALESCE(SUM( sal.sal_sale_proceeds ), 0 ) AS sumSalTotal, " +
				"/*END*/" +
				"CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg, " +
				"CASE WHEN COALESCE(SUM(sal.sal_head_count ),0) != 0 THEN " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//					"CAST(COALESCE(SUM(sal.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal.sal_head_count ),0) AS decimal) " +
					"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
						"(CAST(COALESCE(SUM(sal.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(SUM(sal.sal_head_count ),0) AS decimal) " +
					"/*END*/" +
					"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
						"CAST(COALESCE(SUM(sal.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(SUM(sal.sal_head_count ),0) AS decimal) " +
					"/*END*/" +
				"ELSE " +
					"0 " +
				"END AS sumSalTotalPerHeadCnt " +
				"/*IF skey.firstAndRepeaterFlg*/" +
				", " +
				"SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) AS sumSalFirstHeadCount, " +
				"SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END) AS sumSalRepeaterHeadCount " +
				"/*END*/ " +
				"/*IF skey.nominateFlg*/" +
				", SUM(CASE WHEN sal.sal_nominate_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) AS sumSalNominateCount " +
				"/*END*/" +
				", SUM(sal_cnt) AS sal_cnt " +
			"FROM " +
			"( SELECT " +
					"EXTRACT(DOW FROM CAST( /*skey.startOpenDate*/ AS DATE) + (cast('1 days' AS INTERVAL) * days_count)) + 1 AS weekCd," +
					"CAST(/*skey.startOpenDate*/ AS DATE) + (cast('1 days' AS INTERVAL) * days_count) AS openDate, " +
					"(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST(/*skey.startOpenDate*/ AS DATE) + (cast('1 days' AS INTERVAL) * days_count)) + 1 ] AS weekText " +
				"FROM " +
					"days " +
				"WHERE " +
					"CAST(/*skey.startOpenDate*/ AS DATE) + (cast('1 days' AS INTERVAL) * days_count) <= CAST(/*skey.endOpenDate*/ AS DATE) " +
					"/*IF skey.weekCd != null*/ AND EXTRACT(DOW FROM CAST(/*skey.startOpenDate*/ AS DATE) + (cast('1 days' AS INTERVAL) * days_count)) + 1 = /*skey.weekCd*//*END*/ " +
			") AS day LEFT OUTER JOIN " +
			"( SELECT " +
					"sal1.* " +
					"/*IF skey.firstAndRepeaterFlg*/" +
// #5422 新規／リピート判定見直し
					//新規売上true、リピーター売上false、非会員売上nullとなる
					",case when coalesce(sal1.sal_office_visit_cnt, 0) <= 1 then true else false end as first_visit_flg " +
					"/*END*/" +
					",1 AS sal_cnt " +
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
			
					//Monthly membership ticket use
					"UNION " +
					"SELECT " +
						"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
					"FROM sales sa " +
					"INNER JOIN sales_monthly_membership_fee_tickets smmft " +
						"ON smmft.company_cd = sa.company_cd " +
						"AND smmft.used_office_cd = sa.office_cd " +
						"AND smmft.used_term_id = sa.sal_term_id " +
						"AND smmft.used_sales_no = sa.sales_no " +
						"AND smmft.used_kbn = '" + HmConst.USED_KBN_USED + "' " +
					"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
					
				") sad " +
					"ON sad.company_cd = sal1.company_cd " +
					"AND sad.office_cd = sal1.office_cd " +
					"AND sad.sal_term_id = sal1.sal_term_id " +
					"AND sad.sales_no = sal1.sales_no " +

				"WHERE " +
					"sal1.company_cd = /*skey.schCompanyCd*/ " +
				"AND " +
					"sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)は購入全品を返品した際に作成されるデータであるため除外する。
//				"AND " +
//					"sal1.sal_head_count <> 0 "+
				"AND " +
					"sal1.sal_open_date >= CAST(/*skey.startOpenDate*/ AS DATE) " +
				"AND " +
					"sal1.sal_open_date <= CAST(/*skey.endOpenDate*/ AS DATE) " +
				"/*IF skey.schOfficeCd != null*/ AND sal1.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
				"/*IF skey.timely != null*/ AND tochar( sal1.sal_sales_date, 'HH24') = /*skey.timely*//*END*/ " +
				"/*IF skey.schSalKyaTantouCd != null*/ AND sal1.sal_ha_user_id = /*skey.schSalKyaTantouCd*//*END*/ " +
				"/*IF skey.schSalConsumerKbn != null*/ AND sal1.sal_consumer_kbn = /*skey.schSalConsumerKbn*//*END*/ " +
			") AS sal ON day.openDate = sal.sal_open_date " +
			"LEFT OUTER JOIN " +
			"( SELECT " +
					"* " +
				"FROM " +
					"holiday " +
				"WHERE " +
					"company_cd = /*skey.schCompanyCd*/ " +
					"AND NOT cancel_flg " +
					"/*IF skey.schOfficeCd != null*/ AND office_cd = /*skey.schOfficeCd*/ /*END*/ " +
			") AS hol ON day.openDate = hol.hol_holiday " +
			"GROUP BY day.weekCd, day.openDate, day.weekText, hol.hol_holiday " +
			"ORDER BY openDate ASC "
			)
	@Arguments( { "skey" })
	public List<SalesAddDto> selectDaysSum( SalesSKey skey );


//	/**
//	 * 参照期間内会計日別一覧取得
//	 * @param skey　:会社コード　集計開始時間　集計終了時間、時間帯、販促ユーザＩＤ（顧客担当ＩＤ）、消費者種別
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//			"	COALESCE( MAX( sal.count ), 0 ) AS sumSalGroupCount, " +
//			"	COALESCE( MAX( sal.head ), 0 ) AS sumSalHeadCount, " +
//			"	COALESCE( MAX( sal.total ), 0 ) AS sumSalTotal " +
//			"FROM " +
//			"(SELECT" +
//			"	COUNT( DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no ) AS count, " +
//			"	SUM ( sal1.sal_head_count ) AS head, " +
//			"	SUM( sal1.sal_total ) AS total " +
//			"	FROM " +
//			"		sales sal1 " +
//			"	WHERE " +
//			"		sal1.company_cd = /*skey.schCompanyCd*/ " +
//			"		AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//			"		/*IF skey.schOfficeCd != null*/ AND sal1.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
//			"		/*IF skey.startOpenDate != null*/AND sal1.sal_open_date >= /*skey.startOpenDate*//*END*/ " +
//			"		/*IF skey.timely != null*/ AND TO_CHAR( sal1.sal_sales_date, 'HH24') = /*skey.timely*//*END*/ " +
//			"		/*IF skey.schSalKyaTantouCd != null*/ AND sal1.sal_kya_tantou_cd = /*skey.schSalKyaTantouCd*//*END*/ " +
//			"		/*IF skey.schSalConsumerKbn != null*/ AND sal.sal_consumer_kbn = /*skey.schSalConsumerKbn*//*END*/ " +
//			"		/*IF skey.endOpenDate != null*/AND sal1.sal_open_date <= /*skey.endOpenDate*//*END*/ " +
//			" GROUP BY sal1.sal_open_date ) AS sal "
//			)
//	@Arguments( { "skey" })
//	public SalesAddDto selectMaxByOpenDate( SalesSKey skey );

	/**
	 * 参照期間内会計曜日別一覧取得
	 * @param skey　:会社コード　集計開始時間　集計終了時間、時間帯、販促ユーザＩＤ（顧客担当ＩＤ）、消費者種別、曜日コード
	 * @return
	 */
	@Sql(
			"SELECT " +
				"COALESCE( MAX( sal.count ), 0 ) AS sumSalGroupCount, " +
				"COALESCE( MAX( sal.head ), 0 ) AS sumSalHeadCount, " +
				"COALESCE( MAX( sal.total ), 0 ) AS sumSalTotal " +
			"FROM " +
			"(SELECT " +
				"EXTRACT(DOW FROM CAST(/*skey.startOpenDate*/ AS DATE) + (cast('1 days' AS INTERVAL) * days_count)) + 1 AS weekCd," +
				"CAST(/*skey.startOpenDate*/ AS DATE) + (cast('1 days' AS INTERVAL) * days_count) AS openDate, " +
				"(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST(/*skey.startOpenDate*/ AS DATE) + (cast('1 days' AS INTERVAL) * days_count)) + 1 ] AS weekText " +
				"FROM " +
					"days " +
				"WHERE " +
					"CAST(/*skey.startOpenDate*/ AS DATE) + (cast('1 days' AS INTERVAL) * days_count) <= CAST(/*skey.endOpenDate*/ AS DATE) " +
					"/*IF skey.weekCd != null*/ AND EXTRACT(DOW FROM CAST(/*skey.startOpenDate*/ AS DATE) + (cast('1 days' AS INTERVAL) * days_count)) + 1 = /*skey.weekCd*//*END*/ " +
			") AS day LEFT OUTER JOIN " +
			"(SELECT " +
					"COUNT( DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no ) AS count, " +
					"SUM ( sal1.sal_head_count ) AS head, " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//					"SUM( sal1.sal_total ) AS total, " +
					"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
						"COALESCE(SUM( sal1.sal_sale_proceeds ),0) - COALESCE(SUM( sal1.sal_consumption_tax ),0) AS total, " +
					"/*END*/" +
					"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
						"SUM( sal1.sal_sale_proceeds ) AS total, " +
					"/*END*/" +
					"sal1.sal_open_date " +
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

						"UNION " +

						// 月額チケット利用
						"SELECT " +
							"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
						"FROM sales sa " +
						"INNER JOIN sales_monthly_membership_fee_tickets smmft " +
							"ON smmft.company_cd = sa.company_cd " +
							"AND smmft.used_office_cd = sa.office_cd " +
							"AND smmft.used_term_id = sa.sal_term_id " +
							"AND smmft.used_sales_no = sa.sales_no " +
							"AND smmft.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
					"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
					") sad " +
						"ON sad.company_cd = sal1.company_cd " +
						"AND sad.office_cd = sal1.office_cd " +
						"AND sad.sal_term_id = sal1.sal_term_id " +
						"AND sad.sales_no = sal1.sales_no " +

				"WHERE " +
					"sal1.company_cd = /*skey.schCompanyCd*/ " +
					"AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)は購入全品を返品した際に作成されるデータであるため除外する。
//					"AND sal1.sal_head_count <> 0 "+
					"/*IF skey.schOfficeCd != null*/ AND sal1.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
					"/*IF skey.startOpenDate != null*/AND sal1.sal_open_date >= /*skey.startOpenDate*//*END*/ " +
					"/*IF skey.timely != null*/ AND tochar( sal1.sal_sales_date, 'HH24') = /*skey.timely*//*END*/ " +
					"/*IF skey.schSalKyaTantouCd != null*/ AND sal1.sal_kya_tantou_cd = /*skey.schSalKyaTantouCd*//*END*/ " +
					"/*IF skey.schSalConsumerKbn != null*/ AND sal1.sal_consumer_kbn = /*skey.schSalConsumerKbn*//*END*/ " +
					"/*IF skey.endOpenDate != null*/AND sal1.sal_open_date <= /*skey.endOpenDate*//*END*/ " +
			"GROUP BY sal1.sal_open_date ) AS sal ON day.openDate = sal.sal_open_date "
			)
	@Arguments( { "skey" })
	public SalesAddDto selectMaxByOpenDateWeekCd( SalesSKey skey );

	/**
	 * 参照期間内会計曜日別一覧取得
	 * @param skey　:会社コード　集計開始時間　集計終了時間、時間帯、販促ユーザＩＤ（顧客担当ＩＤ）、消費者種別、曜日コード
	 * @return
	 */
	@Sql(
			"SELECT " +
				"COALESCE( SUM( sal.count ), 0 ) AS sumSalGroupCount, " +
				"COALESCE( SUM( sal.head ), 0 ) AS sumSalHeadCount, " +
				"COALESCE( SUM( sal.total ), 0 ) AS sumSalTotal, " +
				"CASE WHEN COALESCE(SUM(sal.head ),0) != 0 THEN " +
					"CAST(COALESCE(SUM(sal.total),0) AS decimal) / CAST(COALESCE(SUM(sal.head ),0) AS decimal) " +
				"ELSE " +
					"0 " +
				"END AS sumSalTotalPerHeadCnt " +
				"/*IF skey.firstAndRepeaterFlg*/" +
				", " +
				"COALESCE( SUM( sal.salFirstHeadCountSum ), 0 ) AS sumSalFirstHeadCount, " +
				"COALESCE( SUM( sal.salRepeaterHeadCountSum ), 0 ) AS sumSalRepeaterHeadCount " +
				"/*END*/" +
				"/*IF skey.nominateFlg*/" +
				", COALESCE( SUM( sal.salNominateCountSum ), 0 ) AS sumSalNominateCount " +
				"/*END*/" +
			"FROM " +
			"( " +
				"SELECT " +
					"EXTRACT(DOW FROM CAST(/*skey.startOpenDate*/ as date) + (cast('1 days' AS INTERVAL) * days_count)) + 1 AS weekCd, " +
					"CAST(/*skey.startOpenDate*/ as date) + (cast('1 days' AS INTERVAL) * days_count) AS openDate, " +
					"(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST(/*skey.startOpenDate*/ as date) + (cast('1 days' AS INTERVAL) * days_count)) + 1 ] AS weekText " +
				"FROM " +
					"days " +
				"WHERE " +
					"CAST(/*skey.startOpenDate*/ as date) + (cast('1 days' AS INTERVAL) * days_count) <= CAST(/*skey.endOpenDate*/ as date) " +
					"/*IF skey.weekCd != null*/ AND EXTRACT(DOW FROM CAST(/*skey.startOpenDate*/ as date) + (cast('1 days' AS INTERVAL) * days_count)) + 1 = /*skey.weekCd*//*END*/ " +
			" ) AS day LEFT OUTER JOIN " +
			"(" +
				"SELECT " +
					"COUNT( DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no ) AS count, " +
					"SUM ( sal1.sal_head_count ) AS head, " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//					"SUM( sal1.sal_total ) AS total, " +
					"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
						"COALESCE(SUM( sal1.sal_sale_proceeds ),0) - COALESCE(SUM( sal1.sal_consumption_tax ),0) AS total, " +
					"/*END*/" +
					"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
						"SUM( sal1.sal_sale_proceeds ) AS total, " +
					"/*END*/" +
					"sal1.sal_open_date " +
					"/*IF skey.firstAndRepeaterFlg*/" +
					", " +
					"SUM(CASE WHEN sal1.first_visit_flg THEN COALESCE(sal1.sal_head_count,0) ELSE 0 END) AS salFirstHeadCountSum, " +
					"SUM(CASE WHEN sal1.first_visit_flg THEN 0 ELSE COALESCE(sal1.sal_head_count,0) END) AS salRepeaterHeadCountSum " +
					"/*END*/ " +
					"/*IF skey.nominateFlg*/" +
					", SUM(CASE WHEN sal1.sal_nominate_flg THEN COALESCE(sal1.sal_head_count,0) ELSE 0 END) AS salNominateCountSum " +
					"/*END*/" +
				"FROM ( " +
					"SELECT " +
						"sal2.* " +
						"/*IF skey.firstAndRepeaterFlg*/" +
// #5422 新規／リピート判定見直し
    					//新規売上true、リピーター売上false、非会員売上nullとなる
    					",case when coalesce(sal2.sal_office_visit_cnt, 0) <= 1 then true else false end as first_visit_flg " +
					"/*END*/" +
					"FROM " +
						"sales sal2 " +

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

							"UNION " +

							// 月額チケット利用
							"SELECT " +
								"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
							"FROM sales sa " +
							"INNER JOIN sales_monthly_membership_fee_tickets smmft " +
							"ON smmft.company_cd = sa.company_cd " +
							"AND smmft.used_office_cd = sa.office_cd " +
							"AND smmft.used_term_id = sa.sal_term_id " +
							"AND smmft.used_sales_no = sa.sales_no " +
							"AND smmft.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
							"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
						") sad " +
							"ON sad.company_cd = sal2.company_cd " +
							"AND sad.office_cd = sal2.office_cd " +
							"AND sad.sal_term_id = sal2.sal_term_id " +
							"AND sad.sales_no = sal2.sales_no " +

					"WHERE " +
						"sal2.company_cd = /*skey.schCompanyCd*/ " +
						"AND sal2.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)は購入全品を返品した際に作成されるデータであるため除外する。
//						"AND sal2.sal_head_count <> 0 "+
						"/*IF skey.schOfficeCd != null*/ AND sal2.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
						"/*IF skey.startOpenDate != null*/AND sal2.sal_open_date >= /*skey.startOpenDate*//*END*/ " +
						"/*IF skey.timely != null*/ AND tochar( sal2.sal_sales_date, 'HH24') = /*skey.timely*//*END*/ " +
						"/*IF skey.schSalKyaTantouCd != null*/ AND sal2.sal_ha_user_id = /*skey.schSalKyaTantouCd*//*END*/ " +
						"/*IF skey.schSalConsumerKbn != null*/ AND sal2.sal_consumer_kbn = /*skey.schSalConsumerKbn*//*END*/ " +
						"/*IF skey.endOpenDate != null*/AND sal2.sal_open_date <= /*skey.endOpenDate*//*END*/ " +
				") sal1 " +
			"GROUP BY sal1.sal_open_date ) AS sal ON day.openDate =  sal.sal_open_date "
			)
	@Arguments( { "skey" })
	public SalesAddDto selectSumByOpenDateWeekCd( SalesSKey skey );

	/**
	 * 商品IDから割引後売上合計金額取得(商品別売上で使用)
	 * ※saleテーブルの会計時合計からの割引は反映不可
	 * @param skey　:会社コード　集計開始時間　集計終了時間
	 * @param gdsGoodsId　：商品ＩＤ
	 * @return
	 */
	@Sql(
			"SELECT " +
				"d.weekCd AS weekCd, " +
				"d.openDate AS openDate, " +
				"d.weekText AS weekText, " +
			"/*IF skey.schAveCount != null && skey.schAveCount != 0*/ " +
				"COALESCE(s.aveSadAmount, 0) AS aveSadAmount, " +
			"/*END*/ " +
			"/*IF skey.schAveCount != null && skey.schAveCount != 0*/ " +
				"COALESCE(s.aveSalTotal, 0) AS aveSalTotal, " +
			"/*END*/ " +
				"COALESCE(s.sumSadAmount, 0 ) AS sumSadAmount, " +
				"COALESCE(s.sumSalTotal, 0 ) AS sumSalTotal, " +
				"CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg " +
			"FROM " +
				"(" +
				"SELECT " +
					"EXTRACT(DOW FROM CAST(/*skey.startOpenDate*/ as date) + (cast('1 days' AS INTERVAL) * days_count)) + 1 AS weekCd, " +
					"(CAST(/*skey.startOpenDate*/ as date) + (cast('1 days' AS INTERVAL) * days_count)) AS openDate, " +
					"(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST(/*skey.startOpenDate*/ as date) + (cast('1 days' AS INTERVAL) * days_count)) + 1 ] AS weekText "+
				"FROM " +
					"days "  +
				"WHERE " +
					"CAST(/*skey.startOpenDate*/ as date) + (cast('1 days' AS INTERVAL) * days_count) <= CAST(/*skey.endOpenDate*/ as date) " +
				") d " +
			"LEFT JOIN " +
				"( " +
				"SELECT " +
					"sal.sal_open_date, " +
					"/*IF skey.schAveCount != null && skey.schAveCount != 0*/ " +
					"CAST( SUM ( sd.sad_amount ) AS DEC ) / /*skey.schAveCount*/ AS aveSadAmount, " +
					"/*END*/ " +
					"/*IF skey.schAveCount != null && skey.schAveCount != 0*/ " +
// sad_goods_total は 会計割引が考慮されていない金額であるため sad_sale_proceeds を使用する。
//					"CAST( SUM ( sd.sad_goods_total ) AS DEC ) / /*skey.schAveCount*/ AS aveSalTotal, " +
						"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
							"COALESCE( SUM( sal.sal_sale_proceeds ), 0 ) - COALESCE( SUM( sal.sal_consumption_tax ), 0 ) AS salTotalSum, " +
							"CAST( (COALESCE( SUM ( sd.sad_sale_proceeds ), 0 ) - COALESCE( SUM ( sdt.consumption_tax ), 0 )) AS DEC ) / /*skey.schAveCount*/ AS aveSalTotal, " +
						"/*END*/" +
						"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
							"CAST( SUM ( sd.sad_sale_proceeds ) AS DEC ) / /*skey.schAveCount*/ AS aveSalTotal, " +
						"/*END*/" +
					"/*END*/ " +
					"SUM ( sd.sad_amount ) AS sumSadAmount, " +
//					"SUM( sd.sad_goods_total ) AS sumSalTotal " +
					"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
						"COALESCE( SUM( sd.sad_sale_proceeds ), 0 ) - COALESCE( SUM( sdt.consumption_tax ), 0 ) AS sumSalTotal " +
					"/*END*/" +
					"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
						"SUM( sd.sad_sale_proceeds ) AS sumSalTotal " +
					"/*END*/" +
				"FROM " +
					"sales sal INNER JOIN sales_details sd " +
				"ON " +
					"sal.company_cd = sd.company_cd " +
				"AND " +
					"sal.sales_no = sd.sales_no " +
				"AND " +
					"sal.office_cd = sd.office_cd " +
				"AND " +
					"sal.sal_term_id = sd.sad_term_id " +
				"LEFT OUTER JOIN " +
					"sales_details_tax sdt " +
				"ON " +
					"sdt.company_cd = sd.company_cd " +
					"AND sdt.office_cd = sd.office_cd " +
					"AND sdt.term_id = sd.sad_term_id " +
					"AND sdt.sales_no = sd.sales_no " +
					"AND sdt.sales_details_no = sd.sales_details_no " +
				"WHERE " +
					"sal.company_cd = /*skey.schCompanyCd*/ " +
				"AND " +
					"sal.office_cd = /*skey.schOfficeCd*/ " +
				"AND " +
					"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)は購入全品を返品した際に作成されるデータであるため除外する。
//				"AND " +
//					"sal.sal_head_count <> 0 "+
				"AND " +
					"sd.sad_goods_id = /*gdsGoodsId*/ " +
				"/*IF skey.schSalConsumerKbn != null*/ " +
				"AND " +
					"sal.sal_consumer_kbn = /*skey.schSalConsumerKbn*/ " +
				"/*END*/ " +
				"/*IF skey.weekCd != null*/ " +
				"AND " +
					"sal.sal_week_cd = /*skey.weekCd*/ " +
				"/*END*/ " +
				"/*IF skey.timely != null*/ " +
				"AND " +
					"tochar( sal.sal_sales_date, 'HH24') = /*skey.timely*/ " +
				"/*END*/ " +
				"/*IF skey.schOpenDate != null*/ " +
				"AND " +
					"sal.sal_open_date = /*skey.schOpenDate*/ " +
				"/*END*/ " +
				"/*IF skey.schOpenMonth != null*/ " +
				"AND " +
					"tochar( sal.sal_open_date, /*skey.format*/) = /*skey.schOpenMonth*/ " +
				"/*END*/ " +
				"/*IF skey.schOpenYear != null*/ " +
				"AND " +
					"tochar( sal.sal_open_date, /*skey.format*/) = /*skey.schOpenYear*/ " +
				"/*END*/ " +
				"/*IF skey.startOpenDate != null*/ " +
				"AND " +
					"sal.sal_open_date >= /*skey.startOpenDate*/ " +
				"/*END*/ " +
				"/*IF skey.endOpenDate != null*/ " +
				"AND " +
					"sal.sal_open_date <= /*skey.endOpenDate*/ " +
				"/*END*/ " +
				"/*IF skey.startTimestamp != null*/ " +
				"AND " +
					"sal.sal_sales_date >= /*skey.startTimestamp*/ " +
				"/*END*/ " +
				"/*IF skey.endTimestamp != null*/ " +
				"AND " +
					"sal.sal_sales_date < /*skey.endTimestamp*/ "+
				"/*END*/ " +
				"GROUP BY sal.sal_open_date " +
				") s " +
			"ON " +
				"s.sal_open_date = d.openDate " +
			"LEFT JOIN " +
				"( SELECT * FROM holiday WHERE company_cd = /*skey.schCompanyCd*/" +
				" AND NOT cancel_flg" +
				// 2010/10/13 hamada add
				" AND office_cd = /*skey.schOfficeCd*/" +
				" ) AS hol " +
			"ON " +
				"d.openDate = hol.hol_holiday " +
			"/*IF skey.weekCd != null*/ " +
			"WHERE " +
				"d.weekCd = /*skey.weekCd*/ " +
			"/*END*/ " +
			"ORDER BY " +
				"d.openDate "
			)
	@Arguments( { "skey", "gdsGoodsId" })
	public List<SalesAddDto> selectSumBySkeyGoodsId( SalesSKey skey, String gdsGoodsId );

	/**
	 * 商品IDから割引後売上合計金額取得(商品別売上で使用)
	 * ※saleテーブルの会計時合計からの割引は反映不可
	 * @param skey　:会社コード　集計開始時間　集計終了時間
	 * @param gdsGoodsId　：商品ＩＤ
	 * @return
	 */
	@Sql(
			"SELECT " +
			"/*IF skey.schAveCount != null && skey.schAveCount != 0*/ " +
				"COALESCE(MAX(s.aveSadAmount), 0) AS aveSadAmount, " +
			"/*END*/ " +
			"/*IF skey.schAveCount != null && skey.schAveCount != 0*/ " +
				"COALESCE(MAX(s.aveSalTotal), 0) AS aveSalTotal, " +
			"/*END*/ " +
				"COALESCE(MAX(s.sumSadAmount), 0 ) AS sumSadAmount, " +
				"COALESCE(MAX(s.sumSalTotal), 0 ) AS sumSalTotal " +
			"FROM " +
				"( " +
				"SELECT " +
					"sal.sal_open_date, " +
					"/*IF skey.schAveCount != null && skey.schAveCount != 0*/ " +
					"CAST( SUM ( sd.sad_amount ) AS DEC ) / /*skey.schAveCount*/ AS aveSadAmount, " +
					"/*END*/ " +
					"/*IF skey.schAveCount != null && skey.schAveCount != 0*/ " +
// sad_goods_total は 会計割引が考慮されていない金額であるため sad_sale_proceeds を使用する。
//					"CAST( SUM ( sd.sad_goods_total ) AS DEC ) / /*skey.schAveCount*/ AS aveSalTotal, " +
						"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
							"COALESCE( SUM( sal.sal_sale_proceeds ), 0 ) - COALESCE( SUM( sal.sal_consumption_tax ), 0 ) AS salTotalSum, " +
							"CAST( (COALESCE( SUM ( sd.sad_sale_proceeds ), 0 ) - COALESCE( SUM ( sdt.consumption_tax ), 0 )) AS DEC ) / /*skey.schAveCount*/ AS aveSalTotal, " +
						"/*END*/" +
						"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
							"CAST( SUM ( sd.sad_sale_proceeds ) AS DEC ) / /*skey.schAveCount*/ AS aveSalTotal, " +
						"/*END*/" +
					"/*END*/ " +
					"SUM ( sd.sad_amount ) AS sumSadAmount, " +
//					"SUM( sd.sad_goods_total ) AS sumSalTotal " +
					"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
						"COALESCE( SUM( sd.sad_sale_proceeds ), 0 ) - COALESCE( SUM( sdt.consumption_tax ), 0 ) AS sumSalTotal " +
					"/*END*/" +
					"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
						"SUM( sd.sad_sale_proceeds ) AS sumSalTotal " +
					"/*END*/" +
				"FROM " +
					"sales sal INNER JOIN sales_details sd " +
				"ON " +
					"sal.company_cd = sd.company_cd " +
				"AND " +
					"sal.sales_no = sd.sales_no " +
				"AND " +
					"sal.office_cd = sd.office_cd " +
				"AND " +
					"sal.sal_term_id = sd.sad_term_id " +
				"LEFT OUTER JOIN " +
					"sales_details_tax sdt " +
				"ON " +
					"sdt.company_cd = sd.company_cd " +
					"AND sdt.office_cd = sd.office_cd " +
					"AND sdt.term_id = sd.sad_term_id " +
					"AND sdt.sales_no = sd.sales_no " +
					"AND sdt.sales_details_no = sd.sales_details_no " +
				"WHERE " +
					"sal.company_cd = /*skey.schCompanyCd*/ " +
				"AND " +
					"sal.office_cd = /*skey.schOfficeCd*/ " +
				"AND " +
					"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)は購入全品を返品した際に作成されるデータであるため除外する。
//				"AND " +
//					"sal.sal_head_count <> 0 "+
				"AND " +
					"sd.sad_goods_id = /*gdsGoodsId*/ " +
				"/*IF skey.schSalConsumerKbn != null*/ " +
				"AND " +
					"sal.sal_consumer_kbn = /*skey.schSalConsumerKbn*/ " +
				"/*END*/ " +
				"/*IF skey.weekCd != null*/ " +
				"AND " +
					"sal.sal_week_cd = /*skey.weekCd*/ " +
				"/*END*/ " +
				"/*IF skey.timely != null*/ " +
				"AND " +
					"TO_CHAR( sal.sal_sales_date, 'HH24') = /*skey.timely*/ " +
				"/*END*/ " +
				"/*IF skey.schOpenDate != null*/ " +
				"AND " +
					"sal.sal_open_date = /*skey.schOpenDate*/ " +
				"/*END*/ " +
				"/*IF skey.schOpenMonth != null*/ " +
				"AND " +
					"tochar( sal.sal_open_date, /*skey.format*/) = /*skey.schOpenMonth*/ " +
				"/*END*/ " +
				"/*IF skey.schOpenYear != null*/ " +
				"AND " +
					"tochar( sal.sal_open_date, /*skey.format*/) = /*skey.schOpenYear*/ " +
				"/*END*/ " +
				"/*IF skey.startOpenDate != null*/ " +
				"AND " +
					"sal.sal_open_date >= /*skey.startOpenDate*/ " +
				"/*END*/ " +
				"/*IF skey.endOpenDate != null*/ " +
				"AND " +
					"sal.sal_open_date <= /*skey.endOpenDate*/ " +
				"/*END*/ " +
				"/*IF skey.startTimestamp != null*/ " +
				"AND " +
					"sal.sal_sales_date >= /*skey.startTimestamp*/ " +
				"/*END*/ " +
				"/*IF skey.endTimestamp != null*/ " +
				"AND " +
					"sal.sal_sales_date < /*skey.endTimestamp*/ "+
				"/*END*/ " +
				"GROUP BY sal.sal_open_date " +
				") s "
			)
	@Arguments( { "skey", "gdsGoodsId" })
	public SalesAddDto selectMaxBySkeyGoodsId( SalesSKey skey, String gdsGoodsId );
}
