package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.NetSalesReportDto;

/**
 * 純売上集計DAO
 *
 * @author y.matsuura
 *
 */
@S2Dao(bean=NetSalesReportDto.class)
public interface NetSalesReportDao {

	/**
	 * 日別店舗集計
	 * グループ店舗Noで検索
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startOpenDate
	 * @param endOpenDate
	 * @param isZeinuki
	 * @param isTanten
	 * @return
	 */
	@Sql(
		"WITH receivable AS " +
			"(  " +
			"SELECT  " +
				"ss.company_cd,  " +
				"ss.office_cd,  " +
				"/*IF isTanten*/od.open_date, /*END*/  " +
				"COALESCE(SUM(ss.receivable), 0) AS receivable ," + //売掛
				"COALESCE(SUM(ss.paid_receivable), 0) AS paid_receivable, " + //売掛支払
				"COALESCE(SUM(CASE WHEN ss.receivable IS NULL OR ss.receivable = 0 OR ss.receivable_sales_tax = 0 THEN 0 " +
				"ELSE TRUNC(ss.receivable_sales_tax::decimal * (ss.receivable::decimal " +
				"/ ss.receivable_sales_proceeds::decimal))END), 0) AS receivable_tax, " + 	//売掛消費税
				"COALESCE(SUM(CASE WHEN ss.paid_receivable IS NULL OR ss.paid_receivable = 0 OR ss.receivable_sales_tax = 0 THEN 0 " +
				"ELSE TRUNC(ss.receivable_sales_tax::decimal * (ss.paid_receivable::decimal " +
				"/ ss.receivable_sales_proceeds::decimal))END), 0) AS paid_receivable_tax " +	//売掛支払消費税
			"FROM ( "+
				"SELECT " +
					"cast(cast(/*startOpenDate*/ AS date) + (cast('1 days' AS INTERVAL) * days.days_count) AS date)AS open_date " +
				"FROM days " +
				"WHERE " +
					" cast(/*startOpenDate*/ AS date) + (cast('1 days' AS INTERVAL) * days.days_count) <= cast(/*endOpenDate*/ AS date) " +
			") od " +
			"LEFT JOIN ( " +
			//売掛金支払
				"SELECT  " +
					"hpd.company_cd,hpd.office_cd,hpd.term_id,hpd.sales_no,hpd.sales_details_no, 0 AS receivable,  " +
					"s.sal_open_date as sop1, s2.sal_open_date as sop2, " +
					"COALESCE(SUM(hpd.receivable_cash), 0)+ COALESCE(SUM(hpd.receivable_credit), 0)+ COALESCE(SUM(hpd.receivable_ticket), 0)+ COALESCE(SUM(hpd.receivable_remittance), 0)+ COALESCE(SUM(hpd.receivable_transfer), 0)+ COALESCE(SUM(hpd.receivable_change), 0) as paid_receivable, " +
					"COALESCE(sd.sad_sale_proceeds ,0) AS receivable_sales_proceeds, " +		//売掛
					"COALESCE(sdt.consumption_tax, 0) AS receivable_sales_tax, " +				//売掛消費税
					"hp.receivable_completed_date " +
				"FROM hire_purchase_details hpd " +
				"LEFT JOIN " +
					"sales s " +
				"ON " +
					"hpd.company_cd = s.company_cd " +
					"and hpd.receivable_office_cd = s.office_cd " +
					"and hpd.receivable_term_id = s.sal_term_id  " +
					"and hpd.receivable_sales_no = s.sales_no " +
				"INNER JOIN " +
					"sales s2 " +
				"ON " +
					"hpd.company_cd = s2.company_cd " +
					"and hpd.office_cd = s2.office_cd " +
					"and hpd.term_id = s2.sal_term_id  " +
					"and hpd.sales_no = s2.sales_no " +
					//返品を除く
					"AND NOT EXISTS ( " +
						"SELECT 1 FROM sales s2 " +
						"WHERE s2.company_cd = /*companyCd*/ " +
						"AND s2.company_cd = hpd.company_cd " +
						"AND s2.sal_returned_office_cd = hpd.office_cd " +
						"AND s2.sal_returned_term_id = hpd.term_id " +
						"AND s2.sal_returned_resheet_no = hpd.sales_no " +
					") " +
				"INNER JOIN " +
					"sales_details sd " +
				"ON " +
					"hpd.company_cd = sd.company_cd " +
					"and hpd.office_cd = sd.office_cd " +
					"and hpd.term_id = sd.sad_term_id " +
					"and hpd.sales_no = sd.sales_no " +
					"and hpd.sales_details_no = sd.sales_details_no " +
				"INNER JOIN " +
					"sales_details_tax sdt " +
				"ON " +
					"sd.company_cd = sdt.company_cd " +
					"and sd.office_cd = sdt.office_cd " +
					"and sd.sad_term_id = sdt.term_id " +
					"and sd.sales_no = sdt.sales_no " +
					"and sd.sales_details_no = sdt.sales_details_no " +
				"INNER JOIN " +
					"hire_purchase hp " +
				"ON " +
					"hpd.company_cd = hp.company_cd " +
					"AND hpd.office_cd = hp.office_cd " +
					"AND hpd.term_id = hp.term_id " +
					"AND hpd.sales_no = hp.sales_no " +
					"AND hpd.sales_details_no = hp.sales_details_no " +
					"AND (hp.receivable_completed_date >= /*startOpenDate*/ OR hp.receivable_completed_date is null) " +
				"WHERE " +
					"hpd.company_cd = /*companyCd*/ " +
					"and sd.sad_sales_kbn <> '" + HmConst.GOODS_SALES_KBN_SELL + "' " + //売上区分(店販)
				"GROUP BY hpd.company_cd,hpd.office_cd,hpd.term_id,hpd.sales_no,hpd.sales_details_no,s.sal_open_date, s2.sal_open_date ,hpd.hp_round_no, sd.sad_sale_proceeds, sdt.consumption_tax, hp.receivable_completed_date " +

				"UNION ALL " +
			//売掛金
				"SELECT " +
					"hp.company_cd,hp.office_cd,hp.term_id,hp.sales_no,hp.sales_details_no,hp.total - hp.handsel AS receivable, " +
					"null as sop1, s.sal_open_date as sop2, " +
					"0 as paid_receivable, sd.sad_sale_proceeds AS receivable_sales_proceeds, sdt.consumption_tax AS receivable_sales_tax, " +
					"hp.receivable_completed_date " +
				"FROM " +
					"hire_purchase hp " +
				"LEFT JOIN " +
					"sales s " +
				"ON " +
					"hp.company_cd = s.company_cd " +
					"and hp.office_cd = s.office_cd " +
					"and hp.term_id = s.sal_term_id  " +
					"and hp.sales_no = s.sales_no " +
					"and (hp.receivable_completed_date >= /*startOpenDate*/ OR hp.receivable_completed_date is null) " +
					//返品を除く
					"AND NOT EXISTS ( " +
						"SELECT 1 FROM sales s2 " +
						"WHERE s2.company_cd = /*companyCd*/ " +
						"AND s2.company_cd = hp.company_cd " +
						"AND s2.sal_returned_office_cd = hp.office_cd " +
						"AND s2.sal_returned_term_id = hp.term_id " +
						"AND s2.sal_returned_resheet_no = hp.sales_no " +
					") " +
				"INNER JOIN " +
					"sales_details sd " +
				"ON " +
					"hp.company_cd = sd.company_cd " +
					"and hp.office_cd = sd.office_cd " +
					"and hp.term_id = sd.sad_term_id " +
					"and hp.sales_no = sd.sales_no " +
					"and hp.sales_details_no = sd.sales_details_no " +
				"INNER JOIN " +
					"sales_details_tax sdt " +
				"ON " +
					"sd.company_cd = sdt.company_cd " +
					"and sd.office_cd = sdt.office_cd " +
					"and sd.sad_term_id = sdt.term_id " +
					"and sd.sales_no = sdt.sales_no " +
					"and sd.sales_details_no = sdt.sales_details_no " +
				"WHERE " +
					"hp.company_cd = /*companyCd*/ " +
					"and sd.sad_sales_kbn <> '" + HmConst.GOODS_SALES_KBN_SELL + "' " + //売上区分(店販)

				"UNION ALL " +
			//インポート売掛金支払
				"SELECT " +
					"hpi.company_cd,hpi.office_cd, null AS term_id, null AS sales_no, null AS sales_details_no, 0 AS receivable, " +
					"CAST(hpid.receivable_date AS date) as sop1, CAST(date_trunc('day' ,hpi.handsel_date) AS date) as sop2, " +
					"(COALESCE (SUM (hpid.receivable_cash), 0) + COALESCE (SUM (hpid.receivable_credit), 0) + COALESCE (SUM (hpid.receivable_ticket), 0) " +
						" + COALESCE(SUM(hpid.receivable_remittance), 0) + COALESCE(SUM(hpid.receivable_transfer), 0) + COALESCE(SUM(hpid.receivable_change), 0) " +
					") AS paid_receivable, " +
					"0 AS receivable_sales_proceeds, " +		//売掛
					"0 AS receivable_sales_tax, " +				//売掛消費税
					"hpi.receivable_completed_date " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"INNER JOIN " +
				"    hire_purchase_import_details hpid " +
				"ON  hpi.company_cd = hpid.company_cd " +
				"AND hpi.office_cd = hpid.office_cd " +
				"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
				"AND (hpi.receivable_completed_date >= /*startOpenDate*/ OR hpi.receivable_completed_date is null) " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
				"GROUP BY hpi.company_cd,hpi.office_cd,hpid.receivable_date, hpi.handsel_date, hpi.receivable_completed_date " +

				"UNION ALL " +
			//インポート売掛金
				"SELECT " +
					"hpi.company_cd,hpi.office_cd, null AS term_id, null AS sales_no, null AS sales_details_no,hpi.total - hpi.handsel AS receivable, " +
					"null as sop1, CAST(date_trunc('day' ,hpi.handsel_date) AS date) as sop2, " +
					"0 as paid_receivable, " +
					"0 AS receivable_sales_proceeds, " +		//売掛
					"0 AS receivable_sales_tax, " +				//売掛消費税
					"hpi.receivable_completed_date " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
					"AND (hpi.receivable_completed_date >= /*startOpenDate*/ OR hpi.receivable_completed_date is null) " +
			") ss " +
			"ON  " +
				"(od.open_date >= ss.sop1 OR ss.sop1 is null) " +
				"and od.open_date >= ss.sop2 " +
				"and (od.open_date < ss.receivable_completed_date OR ss.receivable_completed_date is null) " +
			"WHERE " +
				"ss.company_cd = /*companyCd*/ " +
				"/*IF isTanten*/ " +
				"AND od.open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
				"GROUP BY ss.company_cd, ss.office_cd, od.open_date " +
				"--ELSE "+
				"AND od.open_date = /*endOpenDate*/ " +
				"GROUP BY ss.company_cd, ss.office_cd " +
				"/*END*/ " +
		" )  " +
		",sal AS ( " +
			"SELECT " +
				"od.company_cd AS company_cd " +
				",od.office_cd AS office_cd " +
				",s.sal_term_id " +
				",s.sales_no " +
				",s.sal_kaiin_no " +
				",s.sal_head_count " +
				",od.open_date AS sal_open_date " +
				",COALESCE(s.sal_sale_proceeds, 0) AS sal_sale_proceeds " +
				",COALESCE(s.sal_consumption_tax, 0) AS sal_consumption_tax " +
				",COALESCE(s.sal_sale_proceeds_receivable, 0) AS sal_sale_proceeds_receivable " +
			"FROM ( " +
			"		SELECT " +
			"			tgm.company_cd " +
			"			,tgm.office_cd " +
			"			,cast(cast(/*startOpenDate*/'2023/07/01' AS date) + (cast('1 days' AS INTERVAL) * days.days_count) AS date)AS open_date " +
			"		FROM days " +
			"		CROSS JOIN tenpo_group_mapping tgm " +
			"		WHERE cast(/*startOpenDate*/'2023/07/01' AS date) + (cast('1 days' AS INTERVAL) * days.days_count) <= cast(/*endOpenDate*/'2023/07/25' AS date) " +
			"		AND tgm.company_cd = /*companyCd*/38 " +
			"		AND tgm.tenpo_group_no = /*tenpoGroupNo*/18 " +
			") od " +
			"LEFT JOIN sales s " +
			"ON s.company_cd = od.company_cd " +
			"AND s.office_cd = od.office_cd " +
			"AND s.sal_open_date = od.open_date " +
			"AND s.company_cd = /*companyCd*/38 " +
			"AND s.sal_open_date BETWEEN /*startOpenDate*/'2023/07/01' AND /*endOpenDate*/'2023/07/25' " +
			//売上明細がない売上を除く
			"AND EXISTS ( " +
			"	SELECT 1 " +
			"	FROM sales_details sd " +
			"	WHERE sd.company_cd = s.company_cd " +
			"	AND sd.office_cd = s.office_cd " +
			"	AND sd.sad_term_id = s.sal_term_id " +
			"	AND sd.sales_no = s.sales_no " +
			") " +
			//返品元を除く
			"AND NOT EXISTS ( " +
			"	SELECT 1 FROM sales s2 " +
			"	WHERE s2.company_cd = s.company_cd " +
			"	AND s2.sal_returned_office_cd = s.office_cd " +
			"	AND s2.sal_returned_term_id = s.sal_term_id " +
			"	AND s2.sal_returned_resheet_no = s.sales_no " +
			"	AND s2.sales_tickets_kbn  = '2' " +																		//2:返品
			") " +
			//返品を除く
			"AND COALESCE(s.sales_tickets_kbn, '2') != '2' " +															//2:返品
		") " +
		"SELECT  " +
			"sdst.company_cd, " +
			"sdst.office_cd, " +
			"/*IF isTanten*/ cast(sdst.open_date AS date) AS ns_open_date, /*END*/" +
			"/*IF isZeinuki*/ " +
			"  COALESCE(hp.payment_receivable - hp.payment_receivable_tax, 0) AS payment_receivable, " +				//売掛入金
			"  COALESCE(c_course.cansel_ticket_sales - c_course.cansel_consumption_tax, 0) " +
			"  + COALESCE(c_charge.cansel_ticket_sales - c_charge.cansel_consumption_tax, 0) AS cansel_tickets_sales, " +	//解約返金金額
			"  COALESCE(sdst.total_sales - sdst.total_sales_tax - sdst.visit_first_count, 0) AS total_sales, " +		//総売上、税抜きの場合は新規顧客数分-1円する。
			"  COALESCE(sdst.receivable_sales - sdst.receivable_sales_tax, 0) AS receivable_sales, " +					//売掛金売上
			"  COALESCE(sdst2.ticket_sales - sdst2.ticket_sales_tax, 0) AS ticket_sales, " +							//チケット販売売上
			"  COALESCE(receivable.receivable, 0) - COALESCE(receivable.receivable_tax, 0)  - COALESCE(receivable.paid_receivable, 0) + COALESCE(receivable.paid_receivable_tax, 0) AS before_receivable, " +		//売掛（未入金分）
			"  COALESCE(used_course.sale_proceeds, 0) - COALESCE(used_course.sct_sales_tax, 0) AS used_ticket_price_total,  " + 									//チケット利用
			"--ELSE " +
			"  COALESCE(hp.payment_receivable, 0) AS payment_receivable, " +											//売掛入金
			"  COALESCE(c_course.cansel_ticket_sales, 0) " +
			"  + COALESCE(c_charge.cansel_ticket_sales , 0) AS cansel_tickets_sales, " +								//解約返金金額
			"  COALESCE(sdst.total_sales, 0) AS total_sales, " +														//総売上
			"  COALESCE(sdst.receivable_sales, 0) AS receivable_sales, " +												//売掛金売上
			"  COALESCE(sdst2.ticket_sales, 0) AS ticket_sales, " +														//チケット販売売上
			"  COALESCE(receivable.receivable, 0) - COALESCE(receivable.paid_receivable, 0) AS before_receivable, " +		//売掛（未入金分）
			"  COALESCE(used_course.sale_proceeds, 0) AS used_ticket_price_total, " + //チケット利用
			"/*END*/ " +
			"COALESCE(of.of_s_name, of.of_name) AS of_name_disp " +

		//総売上、総売上消費税、売掛金売上、売掛金売上消費税、新規顧客数
		"FROM ( " +
			"SELECT " +
			"	s.company_cd " +
			"	,s.office_cd " +
			"	/*IF isTanten*/,s.sal_open_date AS open_date/*END*/ " +
			"	,COALESCE(SUM(s.sal_sale_proceeds), 0) AS total_sales " +												//総売上
			"	,COALESCE(SUM(s.sal_consumption_tax), 0) AS total_sales_tax " + 										//総売上消費税
			"	,COALESCE(SUM(s.sal_sale_proceeds_receivable), 0) AS receivable_sales " + 								//売掛金売上
			"	,COALESCE(SUM(st.receivable_consumption_tax), 0) AS receivable_sales_tax " +							//売掛金売上消費税
			"	,SUM(CASE WHEN is_first_visit(s.company_cd, s.office_cd, s.sal_term_id, s.sales_no, s.sal_kaiin_no, " +
			"		s.sal_open_date) = true THEN COALESCE(s.sal_head_count,0) ELSE 0 END) AS visit_first_count " +		//新規顧客数
			"FROM sal s " +
			"LEFT JOIN sales_tax st " +
			"ON st.company_cd = s.company_cd " +
			"AND st.office_cd = s.office_cd " +
			"AND st.term_id = s.sal_term_id " +
			"AND st.sales_no = s.sales_no " +
			"/*IF isTanten*/ " +
			"GROUP BY s.company_cd, s.office_cd, s.sal_open_date " +
			"--ELSE "+
			"GROUP BY s.company_cd, s.office_cd " +
			"/*END*/ " +
		") sdst " +

		//チケット販売売上、チケット販売売上消費税
		"LEFT JOIN ( " +
			"SELECT " +
			"	s.company_cd " +
			"	,s.office_cd " +
			"	/*IF isTanten*/,s.sal_open_date AS open_date/*END*/ " +
			"	,COALESCE(SUM(sd.sad_sale_proceeds), 0) AS ticket_sales " +												//チケット販売売上
			"	,COALESCE(SUM(sdt.consumption_tax), 0) AS ticket_sales_tax " +											//チケット販売売上消費税
			"FROM sal s " +
			"INNER JOIN sales_details sd " +
			"ON sd.company_cd = s.company_cd " +
			"AND sd.office_cd = s.office_cd " +
			"AND sd.sad_term_id = s.sal_term_id " +
			"AND sd.sales_no = s.sales_no " +
			"AND sd.sad_sales_kbn = '1' " +																				//売上区分：1(技術)
			"AND sd.sad_ticket_kbn <> '0' " +																			//販売時チケット区分：0(チケット以外)
			"AND sd.company_cd = /*companyCd*/38 " +																	//パーティショニングしたテーブルを絞る為
			"LEFT JOIN sales_details_tax sdt " +
			"ON sdt.company_cd = sd.company_cd " +
			"AND sdt.office_cd = sd.office_cd " +
			"AND sdt.term_id = sd.sad_term_id " +
			"AND sdt.sales_no = sd.sales_no " +
			"AND sdt.sales_details_no = sd.sales_details_no " +
			"/*IF isTanten*/ " +
			"GROUP BY s.company_cd, s.office_cd, s.sal_open_date " +
			"--ELSE "+
			"GROUP BY s.company_cd, s.office_cd " +
			"/*END*/ " +
		") sdst2 " +
		"ON " +
			"sdst.company_cd = sdst2.company_cd " +
			"AND sdst.office_cd = sdst2.office_cd " +
			"/*IF isTanten*/AND sdst.open_date = sdst2.open_date /*END*/ " +

		"INNER JOIN office of " +
		"ON " +
		"sdst.company_cd = of.company_cd " +
		"AND sdst.office_cd = of.office_cd " +

		//売掛入金
		"LEFT JOIN ( " +
			"SELECT  " +
				"thps.company_cd, " +
				"thps.office_cd, " +
				"/*IF isTanten*/thps.receivable_date AS ns_open_date, /*END*/ " +
				"COALESCE(SUM(thps.payment_receivable), 0) AS payment_receivable, " +
				"COALESCE(SUM(thps.payment_receivable_tax), 0) AS payment_receivable_tax " +
			"FROM (" +
				TANTOU_HIRE_PURCHASE_SQL  +
			") thps " +
			"/*IF isTanten*/ " +
			"GROUP BY thps.company_cd, thps.office_cd, thps.receivable_date " +
			"--ELSE "+
			"GROUP BY thps.company_cd, thps.office_cd " +
			"/*END*/ " +
			" " +
		") hp " +
		"ON " +
			"sdst.company_cd = hp.company_cd " +
			"AND sdst.office_cd = hp.office_cd " +
			"/*IF isTanten*/AND sdst.open_date = hp.ns_open_date /*END*/ " +

		//解約コースチケット金額
		"LEFT JOIN ( " +
			"SELECT  " +
			"sct.company_cd,  " +
			"sct.cancel_office_cd, " +
			"/*IF isTanten*/s.sal_open_date, /*END*/ " +
			"-(COALESCE(SUM(s.sal_consumption_tax), 0) + COALESCE(SUM(cancellation_fee_s.cancellation_fee_tax), 0)) AS cansel_consumption_tax, " +//解約返金金額から解約料を除く
			"-(COALESCE(SUM(s.sal_sale_proceeds), 0) + COALESCE(SUM(cancellation_fee_s.cancellation_fee), 0)) AS cansel_ticket_sales " +//解約返金金額から解約料を除く
			"FROM sales_course_tickets sct " +
			"INNER JOIN sales s " +
			"ON " +
			"sct.company_cd = s.company_cd  " +
			"AND sct.cancel_office_cd = s.office_cd  " +
			"AND sct.cancel_term_id = s.sal_term_id  " +
			"AND sct.cancel_sales_no = s.sales_no  " +
			"AND s.sal_open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
			"AND sct.cancel_office_cd is not null " +
			"INNER JOIN tenpo_group_mapping tgm  " +
			"ON  " +
			"s.company_cd = tgm.company_cd  " +
			"AND s.office_cd = tgm.office_cd  " +
			"LEFT JOIN ( " +
				CANCELLATION_FEE_SALES_SQL +
			") cancellation_fee_s " +
			"ON " +
				"sct.company_cd = cancellation_fee_s.company_cd " +
				"AND sct.cancel_office_cd = cancellation_fee_s.office_cd " +
				"AND sct.cancel_term_id = cancellation_fee_s.sal_term_id " +
				"AND sct.cancel_sales_no = cancellation_fee_s.sales_no " +
			"WHERE " +
			"sct.company_cd = /*companyCd*/ " +
			"and tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"/*IF isTanten*/ " +
			"GROUP BY sct.company_cd, sct.cancel_office_cd, s.sal_open_date " +
			"--ELSE "+
			"GROUP BY sct.company_cd, sct.cancel_office_cd " +
			"/*END*/ " +
		") c_course " +
		"ON " +
		  "sdst.company_cd = c_course.company_cd " +
		  "AND sdst.office_cd = c_course.cancel_office_cd " +
		  "/*IF isTanten*/AND sdst.open_date = c_course.sal_open_date /*END*/ " +
		//解約チャージチケット金額
		"LEFT JOIN ( " +
			"SELECT  " +
			"sct.company_cd,  " +
			"sct.cancel_office_cd,  " +
			"/*IF isTanten*/s.sal_open_date, /*END*/ " +
			"-(COALESCE(SUM(s.sal_consumption_tax), 0) + COALESCE(SUM(cancellation_fee_s.cancellation_fee_tax), 0)) AS cansel_consumption_tax, " +//解約返金金額から解約料を除く
			"-(COALESCE(SUM(s.sal_sale_proceeds), 0) + COALESCE(SUM(cancellation_fee_s.cancellation_fee), 0)) AS cansel_ticket_sales " +//解約返金金額から解約料を除く
			"FROM sales_charge_tickets sct " +
			"INNER JOIN sales s " +
			"ON " +
			"sct.company_cd = s.company_cd  " +
			"AND sct.cancel_office_cd = s.office_cd  " +
			"AND sct.cancel_term_id = s.sal_term_id  " +
			"AND sct.cancel_sales_no = s.sales_no  " +
			"AND s.sal_open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
			"AND sct.cancel_office_cd is not null " +
			"INNER JOIN tenpo_group_mapping tgm  " +
			"ON  " +
			"s.company_cd = tgm.company_cd  " +
			"AND s.office_cd = tgm.office_cd  " +
			"LEFT JOIN ( " +
				CANCELLATION_FEE_SALES_SQL +
			") cancellation_fee_s " +
			"ON " +
				"sct.company_cd = cancellation_fee_s.company_cd " +
				"AND sct.cancel_office_cd = cancellation_fee_s.office_cd " +
				"AND sct.cancel_term_id = cancellation_fee_s.sal_term_id " +
				"AND sct.cancel_sales_no = cancellation_fee_s.sales_no " +
			"WHERE " +
			"sct.company_cd = /*companyCd*/ " +
			"and tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"/*IF isTanten*/ " +
			"GROUP BY sct.company_cd, sct.cancel_office_cd, s.sal_open_date  " +
			"--ELSE "+
			"GROUP BY sct.company_cd, sct.cancel_office_cd " +
			"/*END*/" +
		") c_charge " +
		"ON " +
		  "sdst.company_cd = c_charge.company_cd " +
		  "AND sdst.office_cd = c_charge.cancel_office_cd " +
		  "/*IF isTanten*/AND sdst.open_date = c_charge.sal_open_date /*END*/ " +
		//コースチケット利用額
		"LEFT JOIN ( " +
			"SELECT " +
				"uct.company_cd, " +
				"uct.used_office_cd, " +
				"/*IF isTanten*/uct.used_date, /*END*/ " +
				"COALESCE (SUM (uct.sale_proceeds) ,0) AS sale_proceeds, " +
				"COALESCE(SUM(CASE " +
					"WHEN uct.sale_proceeds = 0 THEN 0 " +
					// 00-5175 コメントに作田さん検討の上、インポートチケットの消費税を10%固定で計算するように修正しました。
					// https://grny.backlog.com/view/00-5175#comment-355219193
					"WHEN uct.sct_sales_proceeds = 0 OR uct.sct_sales_tax = 0 THEN TRUNC(uct.sale_proceeds::decimal /11::decimal) " +
					"ELSE TRUNC(uct.sct_sales_tax::decimal * (uct.sale_proceeds::decimal / uct.sct_sales_proceeds::decimal))END), 0) AS sct_sales_tax " +
			"FROM (  "+
				"SELECT " +
					"sctd.company_cd, " +
					"sctd.used_office_cd, " +
					"/*IF isTanten*/sctd.used_date, /*END*/ " +
					"COALESCE (SUM (sctd.sale_proceeds) ,0) AS sale_proceeds, " +
					"COALESCE(sd.sad_sale_proceeds ,0) AS sct_sales_proceeds, " +		//コースチケット売上
					"COALESCE(sdt.consumption_tax, 0) AS sct_sales_tax " +				//コースチケット売上消費税
				"FROM " +
					"sales_course_tickets_details sctd " +
				"INNER JOIN sales_course_tickets sct " +
					"ON " +
					"sct.company_cd = /*companyCd*/ " +
					"AND sct.company_cd = sctd.company_cd  " +
					"AND sct.office_cd = sctd.office_cd  " +
					"AND sct.term_id = sctd.term_id " +
					"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +
					"AND sctd.used_kbn = '1'   " +		//使用済み：0
				"LEFT JOIN sales_details sd " +
					"ON sct.company_cd = sd.company_cd " +
					"AND sct.office_cd = sd.office_cd " +
					"AND sct.term_id = sd.sad_term_id " +
					"AND sct.sales_no = sd.sales_no " +
					"AND sct.sales_details_no = sd.sales_details_no " +
					"AND sd.sad_sales_kbn = '1' " +																				//売上区分：1(技術)
					"AND sd.sad_ticket_kbn <> '0' " +																			//販売時チケット区分：0(チケット以外)
				"LEFT JOIN sales_details_tax sdt " +
					"ON sd.company_cd = sdt.company_cd " +
					"AND sd.office_cd = sdt.office_cd " +
					"AND sd.sad_term_id = sdt.term_id " +
					"AND sd.sales_no = sdt.sales_no " +
					"AND sd.sales_details_no = sdt.sales_details_no " +
				"INNER JOIN tenpo_group_mapping tgm  " +
				"ON  " +
					"sctd.company_cd = tgm.company_cd  " +
					"AND sctd.used_office_cd = tgm.office_cd  " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
				"WHERE " +
					"sctd.company_cd = /*companyCd*/ " +
					"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
					"AND date_trunc('day', sctd.used_date) >= date_trunc('day', CAST(/*startOpenDate*/ AS timestamp)) " +
					"AND date_trunc('day', sctd.used_date) <= date_trunc('day', CAST(/*endOpenDate*/ AS timestamp)) " +
				"/*IF isTanten*/ " +
				"GROUP BY sctd.company_cd,sctd.used_office_cd, sd.sad_sale_proceeds, sdt.consumption_tax, sctd.used_date " +
				"--ELSE "+
				"GROUP BY sctd.company_cd,sctd.used_office_cd, sd.sad_sale_proceeds, sdt.consumption_tax " +
				"/*END*/" +
			") uct "+
			"/*IF isTanten*/ " +
			"GROUP BY uct.company_cd,uct.used_office_cd, uct.used_date " +
			"--ELSE "+
			"GROUP BY uct.company_cd,uct.used_office_cd " +
			"/*END*/" +
		" ) used_course " +
		"ON " +
		  "sdst.company_cd = used_course.company_cd " +
		  "AND sdst.office_cd = used_course.used_office_cd " +
		  "/*IF isTanten*/AND sdst.open_date = date_trunc('day', used_course.used_date) /*END*/ " +
		//チャージチケット利用額
		"LEFT JOIN ( " +
			"SELECT " +
			"sal.company_cd, " +
			"sal.office_cd, " +
			"/*IF isTanten*/sal.sal_open_date, /*END*/ " +
			"COALESCE(SUM(sctuh.used_price) ,0) AS used_price " +
			"FROM " +
				"sales sal " +
			"INNER JOIN  " +
				"sales_charge_tickets_used_history sctuh " +
				"ON sctuh.company_cd = sal.company_cd " +
				"AND sctuh.office_cd = sal.office_cd " +
				"AND sctuh.term_id = sal.sal_term_id " +
				"AND sctuh.sales_no = sal.sales_no " +
				"AND sctuh.returned_flg = false " +
				"AND sctuh.processed_flg = true " +
			"INNER JOIN tenpo_group_mapping tgm  " +
			"ON  " +
				"sal.company_cd = tgm.company_cd  " +
				"AND sal.office_cd = tgm.office_cd  " +
				"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date >= /*startOpenDate*/ " +
				"AND sal.sal_open_date <= /*endOpenDate*/ "	+
				"AND NOT (sal.sales_tickets_kbn IN (1,3) AND sal.sal_use_charge = 0) " + //チャージチケットの解約、切替は除く
				"/*IF isTanten*/ " +
				"GROUP BY sal.company_cd,sal.office_cd, sal.sal_open_date " +
				"--ELSE "+
				"GROUP BY sal.company_cd,sal.office_cd " +
				"/*END*/ " +
		" ) used_charge " +
		" ON " +
		  "sdst.company_cd = used_charge.company_cd " +
		  "AND sdst.office_cd = used_charge.office_cd " +
		"/*IF isTanten*/AND sdst.open_date = used_charge.sal_open_date /*END*/ " +
		//月会費チケット利用額
		"LEFT JOIN ( " +
			USED_SMMFT_TICKETS_SQL +
		" ) used_smmft " +
		"ON sdst.company_cd = used_smmft.company_cd  " +
		"AND sdst.office_cd = used_smmft.office_cd  " +
		"/*IF isTanten*/AND sdst.open_date = used_smmft.sal_open_date /*END*/ " +
		//売掛残高
		"LEFT JOIN " +
			"receivable " +
		"ON sdst.company_cd = receivable.company_cd  " +
		"AND sdst.office_cd = receivable.office_cd  " +
		"/*IF isTanten*/AND sdst.open_date = receivable.open_date /*END*/ " +
		"/*IF isTanten*/" +
			"ORDER BY ns_open_date ASC " +
		"--ELSE "+
			"ORDER BY of.of_sort_no ASC, of.office_cd ASC " +
		"/*END*/ "
		)
	@Arguments( { "companyCd","tenpoGroupNo","startOpenDate","endOpenDate", "isZeinuki", "isTanten" ,"isDaily"})
	public List<NetSalesReportDto> selectDailyNetSalesTenpoNo(Integer companyCd, Integer tenpoGroupNo, String startOpenDate, String endOpenDate, boolean isZeinuki, boolean isTanten, boolean isDaily);


	/**
	 * 月別店舗集計
	 * グループ店舗Noで検索
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startOpenDate
	 * @param endOpenDate
	 * @param isZeinuki
	 * @param isTanten
	 * @return
	 */
	@Sql(
		"WITH receivable AS " +
			"(  " +
			"SELECT  " +
				"ss.company_cd,  " +
				"ss.office_cd,  " +
				"/*IF isTanten*/date_trunc('MONTH',cast(od.open_date as timestamp)) AS ns_open_date, /*END*/  " +
				"COALESCE(SUM(ss.receivable), 0) AS receivable ," + //売掛
				"COALESCE(SUM(ss.paid_receivable), 0) AS paid_receivable, " + //売掛支払
				"COALESCE(SUM(CASE WHEN ss.receivable IS NULL OR ss.receivable = 0 OR ss.receivable_sales_tax = 0 THEN 0 " +
				"ELSE TRUNC(ss.receivable_sales_tax::decimal * (ss.receivable::decimal " +
				"/ ss.receivable_sales_proceeds::decimal))END), 0) AS receivable_tax, " + 	//売掛消費税
				"COALESCE(SUM(CASE WHEN ss.paid_receivable IS NULL OR ss.paid_receivable = 0 OR ss.receivable_sales_tax = 0 THEN 0 " +
				"ELSE TRUNC(ss.receivable_sales_tax::decimal * (ss.paid_receivable::decimal " +
				"/ ss.receivable_sales_proceeds::decimal))END), 0) AS paid_receivable_tax " +	//売掛支払消費税
			"FROM ( "+
				"SELECT " +
					"cast(cast(/*startOpenDate*/ AS date) + (cast('1 days' AS INTERVAL) * days.days_count) AS date)AS open_date " +
				"FROM days " +
				"WHERE " +
					" cast(/*startOpenDate*/ AS date) + (cast('1 days' AS INTERVAL) * days.days_count) <= cast(/*endOpenDate*/ AS date) " +
			") od " +
			"LEFT JOIN ( " +
			//売掛金支払
				"SELECT  " +
					"hpd.company_cd,hpd.office_cd,hpd.term_id,hpd.sales_no,hpd.sales_details_no, 0 AS receivable, " +
					"s.sal_open_date as sop1, s2.sal_open_date as sop2, " +
					"COALESCE(SUM(hpd.receivable_cash), 0)+ COALESCE(SUM(hpd.receivable_credit), 0)+ COALESCE(SUM(hpd.receivable_ticket), 0)+ COALESCE(SUM(hpd.receivable_remittance), 0)+ COALESCE(SUM(hpd.receivable_transfer), 0)+ COALESCE(SUM(hpd.receivable_change), 0) as paid_receivable, " +
					"COALESCE(sd.sad_sale_proceeds ,0) AS receivable_sales_proceeds, " +		//売掛
					"COALESCE(sdt.consumption_tax, 0) AS receivable_sales_tax, " +				//売掛消費税
					"hp.receivable_completed_date " +
				"FROM hire_purchase_details hpd " +
				"LEFT JOIN " +
					"sales s " +
				"ON " +
					"hpd.company_cd = s.company_cd " +
					"and hpd.receivable_office_cd = s.office_cd " +
					"and hpd.receivable_term_id = s.sal_term_id  " +
					"and hpd.receivable_sales_no = s.sales_no " +
				"INNER JOIN " +
					"sales s2 " +
				"ON " +
					"hpd.company_cd = s2.company_cd " +
					"and hpd.office_cd = s2.office_cd " +
					"and hpd.term_id = s2.sal_term_id  " +
					"and hpd.sales_no = s2.sales_no " +
					//返品を除く
					"AND NOT EXISTS ( " +
						"SELECT 1 FROM sales s2 " +
						"WHERE s2.company_cd = /*companyCd*/ " +
						"AND s2.company_cd = hpd.company_cd " +
						"AND s2.sal_returned_office_cd = hpd.office_cd " +
						"AND s2.sal_returned_term_id = hpd.term_id " +
						"AND s2.sal_returned_resheet_no = hpd.sales_no " +
					") " +
				"INNER JOIN " +
					"sales_details sd " +
				"ON " +
					"hpd.company_cd = sd.company_cd " +
					"and hpd.office_cd = sd.office_cd " +
					"and hpd.term_id = sd.sad_term_id " +
					"and hpd.sales_no = sd.sales_no " +
					"and hpd.sales_details_no = sd.sales_details_no " +
				"INNER JOIN " +
					"sales_details_tax sdt " +
				"ON " +
					"sd.company_cd = sdt.company_cd " +
					"and sd.office_cd = sdt.office_cd " +
					"and sd.sad_term_id = sdt.term_id " +
					"and sd.sales_no = sdt.sales_no " +
					"and sd.sales_details_no = sdt.sales_details_no " +
				"INNER JOIN " +
					"hire_purchase hp " +
				"ON " +
					"hpd.company_cd = hp.company_cd " +
					"AND hpd.office_cd = hp.office_cd " +
					"AND hpd.term_id = hp.term_id " +
					"AND hpd.sales_no = hp.sales_no " +
					"AND hpd.sales_details_no = hp.sales_details_no " +
					"AND (hp.receivable_completed_date >= /*startOpenDate*/ OR hp.receivable_completed_date is null) " +
				"WHERE " +
					"hpd.company_cd = /*companyCd*/ " +
					"and sd.sad_sales_kbn <> '" + HmConst.GOODS_SALES_KBN_SELL + "' " + //売上区分(店販)
				"GROUP BY hpd.company_cd,hpd.office_cd,hpd.term_id,hpd.sales_no,hpd.sales_details_no,s.sal_open_date, s2.sal_open_date ,hpd.hp_round_no, sd.sad_sale_proceeds, sdt.consumption_tax, hp.receivable_completed_date " +

				"UNION ALL " +
			//売掛金
				"SELECT " +
					"hp.company_cd,hp.office_cd,hp.term_id,hp.sales_no,hp.sales_details_no,hp.total - hp.handsel AS receivable, " +
					"null as sop1, s.sal_open_date as sop2, " +
					"0 as paid_receivable, sd.sad_sale_proceeds AS receivable_sales_proceeds, sdt.consumption_tax AS receivable_sales_tax, " +
					"hp.receivable_completed_date " +
				"FROM " +
					"hire_purchase hp " +
				"LEFT JOIN " +
					"sales s " +
				"ON " +
					"hp.company_cd = s.company_cd " +
					"and hp.office_cd = s.office_cd " +
					"and hp.term_id = s.sal_term_id  " +
					"and hp.sales_no = s.sales_no " +
					"and (hp.receivable_completed_date >= /*startOpenDate*/ OR hp.receivable_completed_date is null) " +
					//返品を除く
					"AND NOT EXISTS ( " +
						"SELECT 1 FROM sales s2 " +
						"WHERE s2.company_cd = /*companyCd*/ " +
						"AND s2.company_cd = hp.company_cd " +
						"AND s2.sal_returned_office_cd = hp.office_cd " +
						"AND s2.sal_returned_term_id = hp.term_id " +
						"AND s2.sal_returned_resheet_no = hp.sales_no " +
					") " +
				"INNER JOIN " +
					"sales_details sd " +
				"ON " +
					"hp.company_cd = sd.company_cd " +
					"and hp.office_cd = sd.office_cd " +
					"and hp.term_id = sd.sad_term_id " +
					"and hp.sales_no = sd.sales_no " +
					"and hp.sales_details_no = sd.sales_details_no " +
				"INNER JOIN " +
					"sales_details_tax sdt " +
				"ON " +
					"sd.company_cd = sdt.company_cd " +
					"and sd.office_cd = sdt.office_cd " +
					"and sd.sad_term_id = sdt.term_id " +
					"and sd.sales_no = sdt.sales_no " +
					"and sd.sales_details_no = sdt.sales_details_no " +
				"WHERE " +
					"hp.company_cd = /*companyCd*/ " +
					"and sd.sad_sales_kbn <> '" + HmConst.GOODS_SALES_KBN_SELL + "' " + //売上区分(店販)
					"UNION ALL " +
			//インポート売掛金支払
				"SELECT " +
					"hpi.company_cd,hpi.office_cd, null AS term_id, null AS sales_no, null AS sales_details_no, 0 AS receivable, " +
					"CAST(hpid.receivable_date AS date) as sop1, CAST(date_trunc('day' ,hpi.handsel_date) AS date) as sop2, " +
					"(COALESCE (SUM (hpid.receivable_cash), 0) + COALESCE (SUM (hpid.receivable_credit), 0) + COALESCE (SUM (hpid.receivable_ticket), 0) " +
						" + COALESCE(SUM(hpid.receivable_remittance), 0) + COALESCE(SUM(hpid.receivable_transfer), 0) + COALESCE(SUM(hpid.receivable_change), 0) " +
					") AS paid_receivable, " +
					"0 AS receivable_sales_proceeds, " +		//売掛
					"0 AS receivable_sales_tax, " +				//売掛消費税
					"hpi.receivable_completed_date " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"INNER JOIN " +
				"    hire_purchase_import_details hpid " +
				"ON  hpi.company_cd = hpid.company_cd " +
				"AND hpi.office_cd = hpid.office_cd " +
				"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
				"AND (hpi.receivable_completed_date >= /*startOpenDate*/ OR hpi.receivable_completed_date is null) " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
				"GROUP BY hpi.company_cd,hpi.office_cd,hpid.receivable_date, hpi.handsel_date, hpi.receivable_completed_date " +

				"UNION ALL " +
			//インポート売掛金
				"SELECT " +
					"hpi.company_cd,hpi.office_cd, null AS term_id, null AS sales_no, null AS sales_details_no,hpi.total - hpi.handsel AS receivable, " +
					"null as sop1, CAST(date_trunc('day' ,hpi.handsel_date) AS date) as sop2, " +
					"0 as paid_receivable, " +
					"0 AS receivable_sales_proceeds, " +		//売掛
					"0 AS receivable_sales_tax, " +				//売掛消費税
					"hpi.receivable_completed_date " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
					"AND (hpi.receivable_completed_date >= /*startOpenDate*/ OR hpi.receivable_completed_date is null) " +
			") ss " +
			"ON  " +
				"(od.open_date >= ss.sop1 OR ss.sop1 is null) " +
				"and od.open_date >= ss.sop2 " +
				"and (od.open_date < ss.receivable_completed_date OR ss.receivable_completed_date is null) " +
			"WHERE " +
				"ss.company_cd = /*companyCd*/ " +
				"/*IF isTanten*/ " +
				"AND od.open_date = /*endOpenDate*/ " +
				"GROUP BY ss.company_cd, ss.office_cd, date_trunc('MONTH',cast(od.open_date as timestamp)) " +
				"--ELSE "+
				"AND od.open_date = /*endOpenDate*/ " +
				"GROUP BY ss.company_cd, ss.office_cd " +
				"/*END*/ " +
		" ) " +
		",sal AS ( " +
			"SELECT " +
				"od.company_cd AS company_cd " +
				",od.office_cd AS office_cd " +
				",s.sal_term_id " +
				",s.sales_no " +
				",s.sal_kaiin_no " +
				",s.sal_head_count " +
				",od.open_date AS sal_open_date " +
				",COALESCE(s.sal_sale_proceeds, 0) AS sal_sale_proceeds " +
				",COALESCE(s.sal_consumption_tax, 0) AS sal_consumption_tax " +
				",COALESCE(s.sal_sale_proceeds_receivable, 0) AS sal_sale_proceeds_receivable " +
			"FROM ( " +
			"		SELECT " +
			"			tgm.company_cd " +
			"			,tgm.office_cd " +
			"			,cast(cast(/*startOpenDate*/'2023/07/01' AS date) + (cast('1 days' AS INTERVAL) * days.days_count) AS date)AS open_date " +
			"		FROM days " +
			"		CROSS JOIN tenpo_group_mapping tgm " +
			"		WHERE cast(/*startOpenDate*/'2023/07/01' AS date) + (cast('1 days' AS INTERVAL) * days.days_count) <= cast(/*endOpenDate*/'2023/07/25' AS date) " +
			"		AND tgm.company_cd = /*companyCd*/38 " +
			"		AND tgm.tenpo_group_no = /*tenpoGroupNo*/18 " +
			") od " +
			"LEFT JOIN sales s " +
			"ON s.company_cd = od.company_cd " +
			"AND s.office_cd = od.office_cd " +
			"AND s.sal_open_date = od.open_date " +
			"AND s.company_cd = /*companyCd*/38 " +
			"AND s.sal_open_date BETWEEN /*startOpenDate*/'2023/07/01' AND /*endOpenDate*/'2023/07/25' " +
			//売上明細がない売上を除く
			"AND EXISTS ( " +
			"	SELECT 1 " +
			"	FROM sales_details sd " +
			"	WHERE sd.company_cd = s.company_cd " +
			"	AND sd.office_cd = s.office_cd " +
			"	AND sd.sad_term_id = s.sal_term_id " +
			"	AND sd.sales_no = s.sales_no " +
			") " +
			//返品元を除く
			"AND NOT EXISTS ( " +
			"	SELECT 1 FROM sales s2 " +
			"	WHERE s2.company_cd = s.company_cd " +
			"	AND s2.sal_returned_office_cd = s.office_cd " +
			"	AND s2.sal_returned_term_id = s.sal_term_id " +
			"	AND s2.sal_returned_resheet_no = s.sales_no " +
			"	AND s2.sales_tickets_kbn  = '2' " +																		//2:返品
			") " +
			//返品を除く
			"AND COALESCE(s.sales_tickets_kbn, '2') != '2' " +															//2:返品
		") " +
		"SELECT  " +
			"sdst.company_cd, " +
			"sdst.office_cd, " +
			"/*IF isTanten*/ cast(sdst.ns_open_date as date) AS ns_open_date, /*END*/" +
			"/*IF isZeinuki*/ " +
			"  COALESCE(hp.payment_receivable - hp.payment_receivable_tax, 0) AS payment_receivable, " +				//売掛入金
			"  COALESCE(c_course.cansel_ticket_sales - c_course.cansel_consumption_tax, 0) " +
			"  + COALESCE(c_charge.cansel_ticket_sales - c_charge.cansel_consumption_tax, 0) AS cansel_tickets_sales, " +	//解約返金金額
			"  COALESCE(sdst.total_sales - sdst.total_sales_tax - sdst.visit_first_count, 0) AS total_sales, " +		//総売上、税抜きの場合は新規顧客数分-1円する。
			"  COALESCE(sdst.receivable_sales - sdst.receivable_sales_tax, 0) AS receivable_sales, " +					//売掛金売上
			"  COALESCE(sdst2.ticket_sales - sdst2.ticket_sales_tax, 0) AS ticket_sales, " +							//チケット販売売上
			"  COALESCE(receivable.receivable, 0) - COALESCE(receivable.receivable_tax, 0)  - COALESCE(receivable.paid_receivable, 0) + COALESCE(receivable.paid_receivable_tax, 0) AS before_receivable, " +		//売掛（未入金分）
			"  COALESCE(used_course.sale_proceeds, 0) - COALESCE(used_course.sct_sales_tax, 0) AS used_ticket_price_total, " + //チケット利用
			"--ELSE " +
			"  COALESCE(hp.payment_receivable, 0) AS payment_receivable, " +											//売掛入金
			"  COALESCE(c_course.cansel_ticket_sales, 0) " +
			"  + COALESCE(c_charge.cansel_ticket_sales , 0) AS cansel_tickets_sales, " +								//解約返金金額
			"  COALESCE(sdst.total_sales, 0) AS total_sales, " +														//総売上
			"  COALESCE(sdst.receivable_sales, 0) AS receivable_sales, " +												//売掛金売上
			"  COALESCE(sdst2.ticket_sales, 0) AS ticket_sales, " +														//チケット販売売上
			"  COALESCE(receivable.receivable, 0) - COALESCE(receivable.paid_receivable, 0) AS before_receivable, " +		//売掛（未入金分）
			"  COALESCE(used_course.sale_proceeds, 0) AS used_ticket_price_total, " + //チケット利用
			"/*END*/ " +
			"COALESCE(of.of_s_name, of.of_name) AS of_name_disp " +

		//総売上、総売上消費税、売掛金売上、売掛金売上消費税、新規顧客数
		"FROM ( " +
			"SELECT " +
			"	s.company_cd " +
			"	,s.office_cd " +
			"	/*IF isTanten*/ ,date_trunc('MONTH',cast(s.sal_open_date as timestamp)) AS ns_open_date /*END*/ " +
			"	,COALESCE(SUM(s.sal_sale_proceeds), 0) AS total_sales " +												//総売上
			"	,COALESCE(SUM(s.sal_consumption_tax), 0) AS total_sales_tax " + 										//総売上消費税
			"	,COALESCE(SUM(s.sal_sale_proceeds_receivable), 0) AS receivable_sales " + 								//売掛金売上
			"	,COALESCE(SUM(st.receivable_consumption_tax), 0) AS receivable_sales_tax " +							//売掛金売上消費税
			"	,SUM(CASE WHEN is_first_visit(s.company_cd, s.office_cd, s.sal_term_id, s.sales_no, s.sal_kaiin_no, " +
			"		s.sal_open_date) = true THEN COALESCE(s.sal_head_count,0) ELSE 0 END) AS visit_first_count " +		//新規顧客数
			"FROM sal s " +
			"LEFT JOIN sales_tax st " +
			"ON st.company_cd = s.company_cd " +
			"AND st.office_cd = s.office_cd " +
			"AND st.term_id = s.sal_term_id " +
			"AND st.sales_no = s.sales_no " +
			"/*IF isTanten*/ " +
			"GROUP BY s.company_cd, s.office_cd, date_trunc('MONTH',cast(s.sal_open_date as timestamp)) " +
			"--ELSE "+
			"GROUP BY s.company_cd, s.office_cd " +
			"/*END*/ " +
		") sdst " +

		//チケット販売売上、チケット販売売上消費税
		"LEFT JOIN ( " +
			"SELECT " +
			"	s.company_cd " +
			"	,s.office_cd " +
			"	/*IF isTanten*/ ,date_trunc('MONTH',cast(s.sal_open_date as timestamp)) AS ns_open_date /*END*/ " +
			"	,COALESCE(SUM(sd.sad_sale_proceeds), 0) AS ticket_sales " +												//チケット販売売上
			"	,COALESCE(SUM(sdt.consumption_tax), 0) AS ticket_sales_tax " +											//チケット販売売上消費税
			"FROM sal s " +
			"INNER JOIN sales_details sd " +
			"ON sd.company_cd = s.company_cd " +
			"AND sd.office_cd = s.office_cd " +
			"AND sd.sad_term_id = s.sal_term_id " +
			"AND sd.sales_no = s.sales_no " +
			"AND sd.sad_sales_kbn = '1' " +																				//売上区分：1(技術)
			"AND sd.sad_ticket_kbn <> '0' " +																			//販売時チケット区分：0(チケット以外)
			"AND sd.company_cd = /*companyCd*/38 " +																	//パーティショニングしたテーブルを絞る為
			"LEFT JOIN sales_details_tax sdt " +
			"ON sdt.company_cd = sd.company_cd " +
			"AND sdt.office_cd = sd.office_cd " +
			"AND sdt.term_id = sd.sad_term_id " +
			"AND sdt.sales_no = sd.sales_no " +
			"AND sdt.sales_details_no = sd.sales_details_no " +
			"/*IF isTanten*/ " +
			"GROUP BY s.company_cd, s.office_cd, date_trunc('MONTH',cast(s.sal_open_date as timestamp)) " +
			"--ELSE "+
			"GROUP BY s.company_cd, s.office_cd " +
			"/*END*/ " +
		") sdst2 " +
		"ON " +
			"sdst.company_cd = sdst2.company_cd " +
			"AND sdst.office_cd = sdst2.office_cd " +
			"/*IF isTanten*/AND sdst.ns_open_date = sdst2.ns_open_date /*END*/ " +

		"INNER JOIN office of " +
		"ON " +
		"sdst.company_cd = of.company_cd " +
		"AND sdst.office_cd = of.office_cd " +

		//売掛入金
		"LEFT JOIN ( " +
			"SELECT  " +
				"thps.company_cd, " +
				"thps.office_cd, " +
				"/*IF isTanten*/date_trunc('MONTH',thps.receivable_date) AS ns_open_date, /*END*/ " +
				"COALESCE(SUM(thps.payment_receivable), 0) AS payment_receivable, " +
				"COALESCE(SUM(thps.payment_receivable_tax), 0) AS payment_receivable_tax " +
			"FROM (" +
				TANTOU_HIRE_PURCHASE_SQL  +
			") thps " +
			"/*IF isTanten*/ " +
			"GROUP BY thps.company_cd, thps.office_cd, date_trunc('MONTH',thps.receivable_date) " +
			"--ELSE "+
			"GROUP BY thps.company_cd, thps.office_cd " +
			"/*END*/ " +
			" " +
		") hp " +
		"ON " +
			"sdst.company_cd = hp.company_cd " +
			"AND sdst.office_cd = hp.office_cd " +
			"/*IF isTanten*/AND sdst.ns_open_date = hp.ns_open_date /*END*/ " +

		//解約コースチケット金額
		"LEFT JOIN ( " +
			"SELECT  " +
			"sct.company_cd,  " +
			"sct.cancel_office_cd, " +
			"/*IF isTanten*/date_trunc('MONTH',s.sal_open_date) AS ns_open_date, /*END*/ " +
			"-(COALESCE(SUM(s.sal_consumption_tax), 0) + COALESCE(SUM(cancellation_fee_s.cancellation_fee_tax), 0)) AS cansel_consumption_tax, " +//解約返金金額から解約料を除く
			"-(COALESCE(SUM(s.sal_sale_proceeds), 0) + COALESCE(SUM(cancellation_fee_s.cancellation_fee), 0)) AS cansel_ticket_sales " +//解約返金金額から解約料を除く
			"FROM sales_course_tickets sct " +
			"INNER JOIN sales s " +
			"ON " +
			"sct.company_cd = s.company_cd  " +
			"AND sct.cancel_office_cd = s.office_cd  " +
			"AND sct.cancel_term_id = s.sal_term_id  " +
			"AND sct.cancel_sales_no = s.sales_no  " +
			"AND s.sal_open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
			"AND sct.cancel_office_cd is not null " +
			"INNER JOIN tenpo_group_mapping tgm  " +
			"ON  " +
			"s.company_cd = tgm.company_cd  " +
			"AND s.office_cd = tgm.office_cd  " +
			"LEFT JOIN ( " +
				CANCELLATION_FEE_SALES_SQL +
			") cancellation_fee_s " +
			"ON " +
				"sct.company_cd = cancellation_fee_s.company_cd " +
				"AND sct.cancel_office_cd = cancellation_fee_s.office_cd " +
				"AND sct.cancel_term_id = cancellation_fee_s.sal_term_id " +
				"AND sct.cancel_sales_no = cancellation_fee_s.sales_no " +
			"WHERE " +
			"sct.company_cd = /*companyCd*/ " +
			"and tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"/*IF isTanten*/ " +
			"GROUP BY sct.company_cd, sct.cancel_office_cd, date_trunc('MONTH',s.sal_open_date) " +
			"--ELSE "+
			"GROUP BY sct.company_cd, sct.cancel_office_cd " +
			"/*END*/ " +
		") c_course " +
		"ON " +
		  "sdst.company_cd = c_course.company_cd " +
		  "AND sdst.office_cd = c_course.cancel_office_cd " +
		  "/*IF isTanten*/AND sdst.ns_open_date = c_course.ns_open_date /*END*/ " +
		//解約チャージチケット金額
		"LEFT JOIN ( " +
			"SELECT  " +
			"sct.company_cd,  " +
			"sct.cancel_office_cd,  " +
			"/*IF isTanten*/date_trunc('MONTH',s.sal_open_date) AS ns_open_date, /*END*/ " +
			"-(COALESCE(SUM(s.sal_consumption_tax), 0) + COALESCE(SUM(cancellation_fee_s.cancellation_fee_tax), 0)) AS cansel_consumption_tax, " +//解約返金金額から解約料を除く
			"-(COALESCE(SUM(s.sal_sale_proceeds), 0) + COALESCE(SUM(cancellation_fee_s.cancellation_fee), 0)) AS cansel_ticket_sales " +//解約返金金額から解約料を除く
			"FROM sales_charge_tickets sct " +
			"INNER JOIN sales s " +
			"ON " +
			"sct.company_cd = s.company_cd  " +
			"AND sct.cancel_office_cd = s.office_cd  " +
			"AND sct.cancel_term_id = s.sal_term_id  " +
			"AND sct.cancel_sales_no = s.sales_no  " +
			"AND s.sal_open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
			"AND sct.cancel_office_cd is not null " +
			"INNER JOIN tenpo_group_mapping tgm  " +
			"ON  " +
			"s.company_cd = tgm.company_cd  " +
			"AND s.office_cd = tgm.office_cd  " +
			"LEFT JOIN ( " +
				CANCELLATION_FEE_SALES_SQL +
			") cancellation_fee_s " +
			"ON " +
				"sct.company_cd = cancellation_fee_s.company_cd " +
				"AND sct.cancel_office_cd = cancellation_fee_s.office_cd " +
				"AND sct.cancel_term_id = cancellation_fee_s.sal_term_id " +
				"AND sct.cancel_sales_no = cancellation_fee_s.sales_no " +
			"WHERE " +
			"sct.company_cd = /*companyCd*/ " +
			"and tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"/*IF isTanten*/ " +
			"GROUP BY sct.company_cd, sct.cancel_office_cd, date_trunc('MONTH',s.sal_open_date)  " +
			"--ELSE "+
			"GROUP BY sct.company_cd, sct.cancel_office_cd " +
			"/*END*/" +
		") c_charge " +
		"ON " +
		  "sdst.company_cd = c_charge.company_cd " +
		  "AND sdst.office_cd = c_charge.cancel_office_cd " +
		  "/*IF isTanten*/AND sdst.ns_open_date = c_charge.ns_open_date /*END*/ " +
		//コースチケット利用額
		"LEFT JOIN ( " +
			"SELECT " +
				"uct.company_cd, " +
				"uct.used_office_cd, " +
				"/*IF isTanten*/uct.ns_open_date, /*END*/ " +
				"COALESCE (SUM (uct.sale_proceeds) ,0) AS sale_proceeds, " +
				"COALESCE(SUM(CASE " +
					"WHEN uct.sale_proceeds = 0 THEN 0 " +
					// 00-5175 コメントに作田さん検討の上、インポートチケットの消費税を10%固定で計算するように修正しました。
					// https://grny.backlog.com/view/00-5175#comment-355219193
					"WHEN uct.sct_sales_proceeds = 0 OR uct.sct_sales_tax = 0 THEN TRUNC(uct.sale_proceeds::decimal /11::decimal) " +
					"ELSE TRUNC(uct.sct_sales_tax::decimal * (uct.sale_proceeds::decimal / uct.sct_sales_proceeds::decimal))END), 0) AS sct_sales_tax " +
			"FROM (  "+
				"SELECT " +
					"sctd.company_cd, " +
					"sctd.used_office_cd, " +
					"/*IF isTanten*/date_trunc('MONTH',sctd.used_date) AS ns_open_date, /*END*/ " +
					"COALESCE (SUM (sctd.sale_proceeds) ,0) AS sale_proceeds, " +
					"COALESCE(sd.sad_sale_proceeds ,0) AS sct_sales_proceeds, " +		//コースチケット売上
					"COALESCE(sdt.consumption_tax, 0) AS sct_sales_tax " +				//コースチケット売上消費税
				"FROM " +
					"sales_course_tickets_details sctd " +
				"INNER JOIN sales_course_tickets sct " +
					"ON " +
					"sct.company_cd = /*companyCd*/ " +
					"AND sct.company_cd = sctd.company_cd  " +
					"AND sct.office_cd = sctd.office_cd  " +
					"AND sct.term_id = sctd.term_id " +
					"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +
					"AND sctd.used_kbn = '1'   " +		//使用済み：0
				"LEFT JOIN sales_details sd " +
					"ON sct.company_cd = sd.company_cd " +
					"AND sct.office_cd = sd.office_cd " +
					"AND sct.term_id = sd.sad_term_id " +
					"AND sct.sales_no = sd.sales_no " +
					"AND sct.sales_details_no = sd.sales_details_no " +
					"AND sd.sad_sales_kbn = '1' " +																				//売上区分：1(技術)
					"AND sd.sad_ticket_kbn <> '0' " +																			//販売時チケット区分：0(チケット以外)
				"LEFT JOIN sales_details_tax sdt " +
					"ON sd.company_cd = sdt.company_cd " +
					"AND sd.office_cd = sdt.office_cd " +
					"AND sd.sad_term_id = sdt.term_id " +
					"AND sd.sales_no = sdt.sales_no " +
					"AND sd.sales_details_no = sdt.sales_details_no " +
				"INNER JOIN tenpo_group_mapping tgm  " +
				"ON  " +
					"sctd.company_cd = tgm.company_cd  " +
					"AND sctd.used_office_cd = tgm.office_cd  " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
				"WHERE " +
					"sctd.company_cd = /*companyCd*/ " +
					"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
					"AND date_trunc('day', sctd.used_date) >= date_trunc('day', CAST(/*startOpenDate*/ AS timestamp)) " +
					"AND date_trunc('day', sctd.used_date) <= date_trunc('day', CAST(/*endOpenDate*/ AS timestamp)) " +
				"/*IF isTanten*/ " +
				"GROUP BY sctd.company_cd,sctd.used_office_cd, sd.sad_sale_proceeds, sdt.consumption_tax, date_trunc('MONTH',sctd.used_date) " +
				"--ELSE "+
				"GROUP BY sctd.company_cd,sctd.used_office_cd, sd.sad_sale_proceeds, sdt.consumption_tax " +
				"/*END*/" +
			") uct "+
			"/*IF isTanten*/ " +
			"GROUP BY uct.company_cd,uct.used_office_cd, uct.ns_open_date " +
			"--ELSE "+
			"GROUP BY uct.company_cd,uct.used_office_cd " +
			"/*END*/" +
		" ) used_course " +
		"ON " +
		  "sdst.company_cd = used_course.company_cd " +
		  "AND sdst.office_cd = used_course.used_office_cd " +
		  "/*IF isTanten*/AND sdst.ns_open_date = used_course.ns_open_date /*END*/ " +
		//チャージチケット利用額
		"LEFT JOIN ( " +
			"SELECT " +
			"sal.company_cd, " +
			"sal.office_cd, " +
			"/*IF isTanten*/date_trunc('MONTH',sal.sal_open_date) AS ns_open_date, /*END*/ " +
			"COALESCE(SUM(sctuh.used_price) ,0) AS used_price " +
			"FROM " +
				"sales sal " +
			"INNER JOIN  " +
				"sales_charge_tickets_used_history sctuh " +
				"ON sctuh.company_cd = sal.company_cd " +
				"AND sctuh.office_cd = sal.office_cd " +
				"AND sctuh.term_id = sal.sal_term_id " +
				"AND sctuh.sales_no = sal.sales_no " +
				"AND sctuh.returned_flg = false " +
				"AND sctuh.processed_flg = true " +
			"INNER JOIN tenpo_group_mapping tgm  " +
			"ON  " +
				"sal.company_cd = tgm.company_cd  " +
				"AND sal.office_cd = tgm.office_cd  " +
				"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date >= /*startOpenDate*/ " +
				"AND sal.sal_open_date <= /*endOpenDate*/ "	+
				"AND NOT (sal.sales_tickets_kbn IN (1,3) AND sal.sal_use_charge = 0) " + //チャージチケットの解約、切替は除く
				"/*IF isTanten*/ " +
				"GROUP BY sal.company_cd,sal.office_cd, date_trunc('MONTH',sal.sal_open_date) " +
				"--ELSE "+
				"GROUP BY sal.company_cd,sal.office_cd " +
				"/*END*/ " +
		" ) used_charge " +
		" ON " +
		  "sdst.company_cd = used_charge.company_cd " +
		  "AND sdst.office_cd = used_charge.office_cd " +
		"/*IF isTanten*/AND sdst.ns_open_date = used_charge.ns_open_date /*END*/ " +
		//月会費チケット利用額
		"LEFT JOIN ( " +
			USED_SMMFT_TICKETS_SQL +
		" ) used_smmft " +
		"ON sdst.company_cd = used_smmft.company_cd  " +
		"AND sdst.office_cd = used_smmft.office_cd  " +
		"/*IF isTanten*/AND sdst.ns_open_date = used_smmft.ns_open_date /*END*/ " +
		//売掛残高
		"LEFT JOIN  " +
			"receivable " +
		"ON sdst.company_cd = receivable.company_cd  " +
		"AND sdst.office_cd = receivable.office_cd  " +
		"/*IF isTanten*/AND sdst.ns_open_date = receivable.ns_open_date /*END*/ " +
		"/*IF isTanten*/" +
			"ORDER BY ns_open_date ASC " +
		"--ELSE "+
			"ORDER BY of.of_sort_no ASC, of.office_cd ASC " +
		"/*END*/ "
		)
	@Arguments( { "companyCd","tenpoGroupNo","startOpenDate","endOpenDate", "isZeinuki", "isTanten" ,"isDaily"})
	public List<NetSalesReportDto> selectMonthlyNetSalesTenpoNo(Integer companyCd, Integer tenpoGroupNo, String startOpenDate, String endOpenDate, boolean isZeinuki, boolean isTanten, boolean isDaily);


	/**
	 * 日別担当集計
	 * グループ店舗Noで検索
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startOpenDate
	 * @param endOpenDate
	 * @param isZeinuki
	 * @param isTanten
	 * @return
	 */
	@Sql(
		"WITH receivable AS (  " +
			"SELECT  " +
				"ss.company_cd,  " +
				"ss.office_cd,  " +
				"ss.ha_user_id, "+
				"/*IF isTanten*/od.open_date, /*END*/  " +
				"COALESCE(SUM(ss.receivable), 0) AS receivable ," + //売掛
				"COALESCE(SUM(ss.paid_receivable), 0) AS paid_receivable, " + //売掛支払
				"COALESCE(SUM(CASE WHEN ss.receivable IS NULL OR ss.receivable = 0 OR ss.receivable_sales_tax = 0 THEN 0 " +
				"ELSE TRUNC(ss.receivable_sales_tax::decimal * (ss.receivable::decimal " +
				"/ ss.receivable_sales_proceeds::decimal))END), 0) AS receivable_tax, " + 	//売掛消費税
				"COALESCE(SUM(CASE WHEN ss.paid_receivable IS NULL OR ss.paid_receivable = 0 OR ss.receivable_sales_tax = 0 THEN 0 " +
				"ELSE TRUNC(ss.receivable_sales_tax::decimal * (ss.paid_receivable::decimal " +
				"/ ss.receivable_sales_proceeds::decimal))END), 0) AS paid_receivable_tax " +	//売掛支払消費税
			"FROM ( "+
				"SELECT " +
					"cast(cast(/*startOpenDate*/ AS date) + (cast('1 days' AS INTERVAL) * days.days_count) AS date)AS open_date " +
				"FROM days " +
				"WHERE " +
					" cast(/*startOpenDate*/ AS date) + (cast('1 days' AS INTERVAL) * days.days_count) <= cast(/*endOpenDate*/ AS date) " +
			") od " +
			"LEFT JOIN ( " +
			//売掛金支払
				"SELECT  " +
					"hpd.company_cd,hpd.office_cd,hpd.term_id,hpd.sales_no,hpd.sales_details_no, 0 AS receivable, " +
					"s.sal_open_date as sop1, s2.sal_open_date as sop2, ss.ha_user_id, " +
					"COALESCE(SUM(hpd.receivable_cash), 0)+ COALESCE(SUM(hpd.receivable_credit), 0)+ COALESCE(SUM(hpd.receivable_ticket), 0)+ COALESCE(SUM(hpd.receivable_remittance), 0)+ COALESCE(SUM(hpd.receivable_transfer), 0)+ COALESCE(SUM(hpd.receivable_change), 0) as paid_receivable, " +
					"COALESCE(sd.sad_sale_proceeds ,0) AS receivable_sales_proceeds, " +		//売掛
					"COALESCE(sdt.consumption_tax, 0) AS receivable_sales_tax, " +				//売掛消費税
					"hp.receivable_completed_date " +
				"FROM hire_purchase_details hpd " +
				"LEFT JOIN " +
					"sales s " +
				"ON " +
					"hpd.company_cd = s.company_cd " +
					"and hpd.receivable_office_cd = s.office_cd " +
					"and hpd.receivable_term_id = s.sal_term_id  " +
					"and hpd.receivable_sales_no = s.sales_no " +
				"INNER JOIN " +
					"sales s2 " +
				"ON " +
					"hpd.company_cd = s2.company_cd " +
					"and hpd.office_cd = s2.office_cd " +
					"and hpd.term_id = s2.sal_term_id  " +
					"and hpd.sales_no = s2.sales_no " +
					//返品を除く
					"AND NOT EXISTS ( " +
						"SELECT 1 FROM sales s2 " +
						"WHERE s2.company_cd = /*companyCd*/ " +
						"AND s2.company_cd = hpd.company_cd " +
						"AND s2.sal_returned_office_cd = hpd.office_cd " +
						"AND s2.sal_returned_term_id = hpd.term_id " +
						"AND s2.sal_returned_resheet_no = hpd.sales_no " +
					") " +
				"INNER JOIN " +
					"sales_details sd " +
				"ON " +
					"hpd.company_cd = sd.company_cd " +
					"and hpd.office_cd = sd.office_cd " +
					"and hpd.term_id = sd.sad_term_id " +
					"and hpd.sales_no = sd.sales_no " +
					"and hpd.sales_details_no = sd.sales_details_no " +
				"INNER JOIN " +
					"sales_staff ss " +
				"ON " +
					"s2.company_cd = ss.company_cd " +
					"and s2.office_cd = ss.office_cd " +
					"and s2.sal_term_id = ss.term_id " +
					"and s2.sales_no = ss.sales_no " +
					"and hpd.sales_details_no = ss.sales_details_no  " +
				"INNER JOIN " +
					"sales_details_tax sdt " +
				"ON " +
					"sd.company_cd = sdt.company_cd " +
					"and sd.office_cd = sdt.office_cd " +
					"and sd.sad_term_id = sdt.term_id " +
					"and sd.sales_no = sdt.sales_no " +
					"and sd.sales_details_no = sdt.sales_details_no " +
				"INNER JOIN " +
					"hire_purchase hp " +
				"ON " +
					"hpd.company_cd = hp.company_cd " +
					"AND hpd.office_cd = hp.office_cd " +
					"AND hpd.term_id = hp.term_id " +
					"AND hpd.sales_no = hp.sales_no " +
					"AND hpd.sales_details_no = hp.sales_details_no " +
					"AND (hp.receivable_completed_date >= /*startOpenDate*/ OR hp.receivable_completed_date is null) " +
				"WHERE " +
					"hpd.company_cd = /*companyCd*/ " +
					"and sd.sad_sales_kbn <> '" + HmConst.GOODS_SALES_KBN_SELL + "' " + //売上区分(店販)
				"GROUP BY hpd.company_cd,hpd.office_cd,hpd.term_id,hpd.sales_no,hpd.sales_details_no,s.sal_open_date, s2.sal_open_date ,hpd.hp_round_no, ss.ha_user_id, sd.sad_sale_proceeds, sdt.consumption_tax, hp.receivable_completed_date " +

				"UNION ALL " +
			//売掛金
				"SELECT " +
					"hp.company_cd,hp.office_cd,hp.term_id,hp.sales_no,hp.sales_details_no,hp.total - hp.handsel AS receivable, " +
					"null as sop1, s.sal_open_date as sop2, ss.ha_user_id, " +
					"0 as paid_receivable, sd.sad_sale_proceeds AS receivable_sales_proceeds, sdt.consumption_tax AS receivable_sales_tax, " +
					"hp.receivable_completed_date " +
				"FROM " +
					"hire_purchase hp " +
				"LEFT JOIN " +
					"sales s " +
				"ON " +
					"hp.company_cd = s.company_cd " +
					"and hp.office_cd = s.office_cd " +
					"and hp.term_id = s.sal_term_id  " +
					"and hp.sales_no = s.sales_no " +
					"and (hp.receivable_completed_date >= /*startOpenDate*/ OR hp.receivable_completed_date is null) " +
					//返品を除く
					"AND NOT EXISTS ( " +
						"SELECT 1 FROM sales s2 " +
						"WHERE s2.company_cd = /*companyCd*/ " +
						"AND s2.company_cd = hp.company_cd " +
						"AND s2.sal_returned_office_cd = hp.office_cd " +
						"AND s2.sal_returned_term_id = hp.term_id " +
						"AND s2.sal_returned_resheet_no = hp.sales_no " +
					") " +
				"INNER JOIN " +
					"sales_details sd " +
				"ON " +
					"hp.company_cd = sd.company_cd " +
					"and hp.office_cd = sd.office_cd " +
					"and hp.term_id = sd.sad_term_id " +
					"and hp.sales_no = sd.sales_no " +
					"and hp.sales_details_no = sd.sales_details_no " +
				"INNER JOIN " +
					"sales_staff ss " +
				"ON " +
					"sd.company_cd = ss.company_cd " +
					"and sd.office_cd = ss.office_cd " +
					"and sd.sad_term_id = ss.term_id " +
					"and sd.sales_no = ss.sales_no " +
					"and sd.sales_details_no = ss.sales_details_no " +
				"INNER JOIN " +
					"sales_details_tax sdt " +
				"ON " +
					"sd.company_cd = sdt.company_cd " +
					"and sd.office_cd = sdt.office_cd " +
					"and sd.sad_term_id = sdt.term_id " +
					"and sd.sales_no = sdt.sales_no " +
					"and sd.sales_details_no = sdt.sales_details_no " +
				"WHERE " +
					"hp.company_cd = /*companyCd*/ " +
					"and sd.sad_sales_kbn <> '" + HmConst.GOODS_SALES_KBN_SELL + "' " + //売上区分(店販)

				"UNION ALL " +
			//インポート売掛金支払
				"SELECT " +
					"hpi.company_cd,hpi.office_cd, null AS term_id, null AS sales_no, null AS sales_details_no, 0 AS receivable, " +
					"CAST(hpid.receivable_date AS date) as sop1, CAST(date_trunc('day' ,hpi.handsel_date) AS date) as sop2, hpi.sales_goods_tantou_id AS ha_user_id, " +
					"(COALESCE (SUM (hpid.receivable_cash), 0) + COALESCE (SUM (hpid.receivable_credit), 0) + COALESCE (SUM (hpid.receivable_ticket), 0) " +
						" + COALESCE(SUM(hpid.receivable_remittance), 0) + COALESCE(SUM(hpid.receivable_transfer), 0) + COALESCE(SUM(hpid.receivable_change), 0) " +
					") AS paid_receivable, " +
					"0 AS receivable_sales_proceeds, " +		//売掛
					"0 AS receivable_sales_tax, " +				//売掛消費税
					"hpi.receivable_completed_date " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"INNER JOIN " +
				"    hire_purchase_import_details hpid " +
				"ON  hpi.company_cd = hpid.company_cd " +
				"AND hpi.office_cd = hpid.office_cd " +
				"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
				"AND (hpi.receivable_completed_date >= /*startOpenDate*/ OR hpi.receivable_completed_date is null) " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
				"GROUP BY hpi.company_cd,hpi.office_cd,hpid.receivable_date, hpi.handsel_date, hpi.sales_goods_tantou_id, hpi.receivable_completed_date " +

				"UNION ALL " +
			//インポート売掛金
				"SELECT " +
					"hpi.company_cd,hpi.office_cd, null AS term_id, null AS sales_no, null AS sales_details_no,hpi.total - hpi.handsel AS receivable, " +
					"null as sop1, CAST(date_trunc('day' ,hpi.handsel_date) AS date) as sop2, hpi.sales_goods_tantou_id AS ha_user_id, " +
					"0 as paid_receivable, " +
					"0 AS receivable_sales_proceeds, " +		//売掛
					"0 AS receivable_sales_tax, " +				//売掛消費税
					"hpi.receivable_completed_date " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
				"AND (hpi.receivable_completed_date >= /*startOpenDate*/ OR hpi.receivable_completed_date is null) " +
			") ss " +
			"ON  " +
				"(od.open_date >= ss.sop1 OR ss.sop1 is null) " +
				"and od.open_date >= ss.sop2 " +
				"and (od.open_date < ss.receivable_completed_date OR ss.receivable_completed_date is null) " +
			"WHERE " +
				"ss.company_cd = /*companyCd*/ " +
				"/*IF isTanten*/ " +
				"AND od.open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
				"GROUP BY ss.company_cd, ss.office_cd, ss.ha_user_id, od.open_date " +
				"--ELSE "+
				"AND od.open_date = /*endOpenDate*/ " +
				"GROUP BY ss.company_cd, ss.office_cd, ss.ha_user_id " +
				"/*END*/ " +
		" ) " +
		",sal AS ( " +
			"SELECT " +
				"od.company_cd AS company_cd " +
				",od.office_cd AS office_cd " +
				",s.sal_term_id " +
				",s.sales_no " +
				",s.sal_kaiin_no " +
				",s.sal_head_count " +
				",od.open_date AS sal_open_date " +
				",COALESCE(s.sal_sale_proceeds, 0) AS sal_sale_proceeds " +
				",COALESCE(s.sal_consumption_tax, 0) AS sal_consumption_tax " +
				",COALESCE(s.sal_sale_proceeds_receivable, 0) AS sal_sale_proceeds_receivable " +
			"FROM ( " +
			"		SELECT " +
			"			tgm.company_cd " +
			"			,tgm.office_cd " +
			"			,cast(cast(/*startOpenDate*/'2023/07/01' AS date) + (cast('1 days' AS INTERVAL) * days.days_count) AS date)AS open_date " +
			"		FROM days " +
			"		CROSS JOIN tenpo_group_mapping tgm " +
			"		WHERE cast(/*startOpenDate*/'2023/07/01' AS date) + (cast('1 days' AS INTERVAL) * days.days_count) <= cast(/*endOpenDate*/'2023/07/25' AS date) " +
			"		AND tgm.company_cd = /*companyCd*/38 " +
			"		AND tgm.tenpo_group_no = /*tenpoGroupNo*/18 " +
			") od " +
			"LEFT JOIN sales s " +
			"ON s.company_cd = od.company_cd " +
			"AND s.office_cd = od.office_cd " +
			"AND s.sal_open_date = od.open_date " +
			"AND s.company_cd = /*companyCd*/38 " +
			"AND s.sal_open_date BETWEEN /*startOpenDate*/'2023/07/01' AND /*endOpenDate*/'2023/07/25' " +
			//売上明細がない売上を除く
			"AND EXISTS ( " +
			"	SELECT 1 " +
			"	FROM sales_details sd " +
			"	WHERE sd.company_cd = s.company_cd " +
			"	AND sd.office_cd = s.office_cd " +
			"	AND sd.sad_term_id = s.sal_term_id " +
			"	AND sd.sales_no = s.sales_no " +
			") " +
			//返品元を除く
			"AND NOT EXISTS ( " +
			"	SELECT 1 FROM sales s2 " +
			"	WHERE s2.company_cd = s.company_cd " +
			"	AND s2.sal_returned_office_cd = s.office_cd " +
			"	AND s2.sal_returned_term_id = s.sal_term_id " +
			"	AND s2.sal_returned_resheet_no = s.sales_no " +
			"	AND s2.sales_tickets_kbn  = '2' " +																		//2:返品
			") " +
			//返品を除く
			"AND COALESCE(s.sales_tickets_kbn, '2') != '2' " +															//2:返品
		") " +

		"SELECT  " +
			"sdst.company_cd, " +
			"sdst.office_cd, " +
			"sdst.ha_user_id, " +
			"/*IF isTanten*/ cast(sdst.open_date AS date) AS ns_open_date, /*END*/" +
			"/*IF isZeinuki*/ " +
			"  COALESCE(hp.payment_receivable - hp.payment_receivable_tax, 0) AS payment_receivable, " +				//売掛入金
			"  COALESCE(c_course.cansel_ticket_sales - c_course.cansel_consumption_tax, 0) " +
			"  + COALESCE(c_charge.cansel_ticket_sales - c_charge.cansel_consumption_tax, 0) AS cansel_tickets_sales, " +	//解約返金金額
			"  COALESCE(sdst.total_sales - sdst.total_sales_tax - sdst3.visit_first_count, 0) AS total_sales, " +		//総売上、税抜きの場合は新規顧客数分-1円する。
			"  COALESCE(sdst.receivable_sales - sdst.receivable_sales_tax, 0) AS receivable_sales, " +					//売掛金売上
			"  COALESCE(sdst2.ticket_sales - sdst2.ticket_sales_tax, 0) AS ticket_sales, " +							//チケット販売売上
			"  COALESCE(used_cource.course_sale_proceeds, 0) - COALESCE(sct_sales_tax, 0)  AS used_cource_ticket_price, " +	//コースチケット利用額
			"  COALESCE(receivable.receivable, 0) - COALESCE(receivable.receivable_tax, 0)  - COALESCE(receivable.paid_receivable, 0) + COALESCE(receivable.paid_receivable_tax, 0) AS before_receivable, " +		//売掛（未入金分）
			"  COALESCE(used_cource.course_sale_proceeds, 0) - COALESCE(used_cource.sct_sales_tax, 0) AS used_ticket_price_total, " + //チケット利用
			"--ELSE " +
			"  COALESCE(hp.payment_receivable, 0) AS payment_receivable, " +											//売掛入金
			"  COALESCE(c_course.cansel_ticket_sales, 0) " +
			"  + COALESCE(c_charge.cansel_ticket_sales , 0) AS cansel_tickets_sales, " +								//解約返金金額
			"  COALESCE(sdst.total_sales, 0) AS total_sales, " +														//総売上
			"  COALESCE(sdst.receivable_sales, 0) AS receivable_sales, " +												//売掛金売上
			"  COALESCE(sdst2.ticket_sales, 0) AS ticket_sales, " +														//チケット販売売上
			"  COALESCE(used_cource.course_sale_proceeds, 0) AS used_cource_ticket_price, " +								//コースチケット利用額
			"  COALESCE(receivable.receivable, 0) - COALESCE(receivable.paid_receivable, 0) AS before_receivable, " +		//売掛（未入金分）
			"  COALESCE(used_cource.course_sale_proceeds, 0) AS used_ticket_price_total, " + //チケット利用
			"/*END*/ " +
			"COALESCE(used_cource.used_tickets_count, 0) AS used_cource_ticket_count, " +								//コースチケット利用回数
			"COALESCE(of.of_s_name, of.of_name) AS of_name_disp, " +
			"sdst.ha_user_id, " +
			"huop.ha_user_name " +

		//総売上、総売上消費税、売掛金売上、売掛金売上消費税、新規顧客数
		"FROM ( " +
			"SELECT " +
			"	s2.company_cd " +
			"	,s2.office_cd " +
			"	,s2.ha_user_id " +
			"	/*IF isTanten*/ ,s2.sal_open_date AS open_date /*END*/ " +
			"	,COALESCE(SUM(s2.sale_proceeds), 0) AS total_sales " +													//総売上
			"	,COALESCE(SUM(s2.consumption_tax), 0) AS total_sales_tax " +											//総売上消費税
			"	,COALESCE(SUM(s2.sale_proceeds_receivable), 0) AS receivable_sales " +									//売掛金売上
			"	,COALESCE(SUM(s2.sale_proceeds_charge), 0) AS sale_proceeds_charge " +									//利用チャージ
			"	,COALESCE(SUM(CASE WHEN s2.sale_proceeds IS NULL OR s2.sale_proceeds = 0 THEN 0 " +
			"	ELSE TRUNC(s2.consumption_tax::decimal * (s2.sale_proceeds_receivable::decimal " +
			"	/ s2.sale_proceeds::decimal))END), 0) AS receivable_sales_tax " +										//売掛金売上消費税
			"FROM ( " +
				"SELECT " +
				"	s.company_cd " +
				"	,s.office_cd " +
				"	,ss.ha_user_id " +
				"	,s.sal_open_date " +
				"	,ss.sale_proceeds " +
				"	,sst.consumption_tax " +
				"	,ss.sale_proceeds_receivable " +
				"	,ss.sale_proceeds_charge " +
				"FROM sal s "  +
				"INNER JOIN sales_staff ss " +
				"ON ss.company_cd = s.company_cd " +
				"AND ss.office_cd = s.office_cd " +
				"AND ss.term_id = s.sal_term_id " +
				"AND ss.sales_no = s.sales_no " +
				"AND ss.company_cd = /*companyCd*/38 " +
				"AND ss.sales_details_no IS NOT NULL " +
				"LEFT JOIN sales_staff_tax sst " +
				"ON sst.company_cd = ss.company_cd " +
				"AND sst.office_cd = ss.office_cd " +
				"AND sst.term_id = ss.term_id " +
				"AND sst.sales_staff_no = ss.sales_staff_no " +
				"AND sst.regist_kbn = ss.regist_kbn " +
				"UNION ALL 	" +																							//ヘルプスタッフにより所属していないスタッフの売上ができることがあるのでha_user_idで絞らずにUNIONで0データを追加する。
				"SELECT " +
				"	tgm.company_cd " +
				"	,tgm.office_cd " +
				"	,huop.ha_user_id " +
				"	,cast(cast(/*startOpenDate*/'2023/07/01' AS date) + (cast('1 days' AS INTERVAL) * days.days_count) AS date)AS sal_open_date " +
				"	,0 AS sale_proceeds " +
				"	,0 AS consumption_tax " +
				"	,0 AS sale_proceeds_receivable " +
				"	,0 AS sale_proceeds_charge " +
				"FROM days " +
				"CROSS JOIN tenpo_group_mapping tgm " +
				"INNER JOIN ( " +
				"	SELECT " +
				"		huop1.company_cd, tgm2.office_cd, huop1.ha_user_id " +
				"	FROM hansoku_user_of_period huop1 " +
				"	INNER JOIN ( " +
				"		SELECT " +
				"			company_cd " +
				"			, ha_user_id, MIN(op_start_date) AS op_start_date " +
				"		FROM hansoku_user_of_period " +
				"		WHERE company_cd = /*companyCd*/38 " +
				"		AND op_start_date <= /*endOpenDate*/'2023/07/25' " +
				"		AND op_end_date >= /*startOpenDate*/'2023/07/01' " +
				"		GROUP BY company_cd, ha_user_id " +
				"	) huop2 " +
				"	ON huop1.company_cd = huop2.company_cd " +
				"	AND huop1.ha_user_id = huop2.ha_user_id " +
				"	AND huop1.op_start_date = huop2.op_start_date " +
				"	INNER JOIN tenpo_group_mapping tgm2 " +
				"	ON tgm2.company_cd = /*companyCd*/38 " +
				"	AND tgm2.tenpo_group_no = /*tenpoGroupNo*/258 " +
				"	AND tgm2.company_cd = huop1.company_cd " +
				"	AND tgm2.office_cd IN ( " +
				"		SELECT tgm3.office_cd " +
				"		FROM tenpo_group_mapping tgm3 " +
				"		WHERE tgm3.company_cd = /*companyCd*/38 " +
				"		AND tgm3.tenpo_group_no = huop1.tenpo_group_no " +
				"	) " +
				") huop "+
				"ON huop.company_cd = tgm.company_cd "+
				"AND huop.office_cd = tgm.office_cd  "+
				"WHERE cast(/*startOpenDate*/'2023/07/01' AS date) + (cast('1 days' AS INTERVAL) * days.days_count) <= cast(/*endOpenDate*/'2023/07/25' AS date) " +
				"AND tgm.company_cd = /*companyCd*/38 " +
				"AND tgm.tenpo_group_no = /*tenpoGroupNo*/188 " +
			") s2 " +
			"/*IF isTanten*/ " +
			"GROUP BY s2.company_cd, s2.office_cd, s2.ha_user_id, s2.sal_open_date " +
			"--ELSE "+
			"GROUP BY s2.company_cd, s2.office_cd, s2.ha_user_id " +
			"/*END*/ " +
		") sdst " +

		//チケット販売売上、チケット販売売上消費税
		"LEFT JOIN ( " +
			"SELECT " +
			"	s.company_cd " +
			"	,s.office_cd " +
			"	,ss.ha_user_id " +
			"	/*IF isTanten*/ ,s.sal_open_date AS open_date/*END*/ " +
			"	,COALESCE(SUM(ss.sale_proceeds), 0) AS ticket_sales " +													//チケット販売売上
			"	,COALESCE(SUM(sst.consumption_tax), 0) AS ticket_sales_tax " +											//チケット販売売上消費税
			"FROM sal s " +
			"INNER JOIN sales_details sd " +
			"ON sd.company_cd = s.company_cd " +
			"AND sd.office_cd = s.office_cd " +
			"AND sd.sad_term_id = s.sal_term_id " +
			"AND sd.sales_no = s.sales_no " +
			"AND sd.sad_sales_kbn = '1' " +																				//売上区分：1(技術)
			"AND sd.sad_ticket_kbn <> '0' " +																			//販売時チケット区分：0(チケット以外)
			"INNER JOIN sales_staff ss " +
			"ON ss.company_cd = sd.company_cd " +
			"AND ss.office_cd = sd.office_cd " +
			"AND ss.term_id = sd.sad_term_id " +
			"AND ss.sales_no = sd.sales_no " +
			"AND ss.sales_details_no = sd.sales_details_no " +
			"LEFT JOIN sales_staff_tax sst " +
			"ON sst.company_cd = ss.company_cd " +
			"AND sst.office_cd = ss.office_cd " +
			"AND sst.term_id = ss.term_id " +
			"AND sst.sales_staff_no = ss.sales_staff_no " +
			"AND sst.regist_kbn = ss.regist_kbn " +
			"/*IF isTanten*/ " +
			"GROUP BY s.company_cd, s.office_cd, ss.ha_user_id, s.sal_open_date " +
			"--ELSE "+
			"GROUP BY s.company_cd, s.office_cd, ss.ha_user_id " +
			"/*END*/ " +
		") sdst2 " +
		"ON " +
			"sdst.company_cd = sdst2.company_cd " +
			"AND sdst.office_cd = sdst2.office_cd " +
			"AND sdst.ha_user_id =  sdst2.ha_user_id " +
			"/*IF isTanten*/AND sdst.open_date = sdst2.open_date /*END*/ " +

		//新規顧客数
 		"LEFT JOIN ( " +
 			"SELECT " +
				"s.company_cd " +
				", s.office_cd " +
				", s.ha_user_id " +
				"/*IF isTanten*/ ,s.sal_open_date AS open_date/*END*/ " +
				", SUM( " +
					"CASE WHEN is_first_visit(s.company_cd, s.office_cd, s.sal_term_id, s.sales_no, " +
						"s.sal_kaiin_no, s.sal_open_date) = true THEN COALESCE(s.sal_head_count, 0) ELSE 0 END) " +
						"AS visit_first_count " +																		//新規顧客数
			"FROM ( " +
				"SELECT " +
					"DISTINCT " +
					"s2.company_cd " +
					", s2.office_cd " +
					", s2.sal_term_id " +
					", s2.sales_no " +
					", s2.sal_kaiin_no " +
					", s2.sal_open_date " +
					", ss.ha_user_id " +
					", s2.sal_head_count " +
				"FROM sal s2 " +
				"INNER JOIN sales_staff ss " +
				"ON ss.company_cd = s2.company_cd " +
				"AND ss.office_cd = s2.office_cd " +
				"AND ss.term_id = s2.sal_term_id " +
				"AND ss.sales_no = s2.sales_no " +
			") s " +
			"/*IF isTanten*/ " +
			"GROUP BY s.company_cd, s.office_cd, s.ha_user_id, s.sal_open_date " +
			"--ELSE "+
			"GROUP BY s.company_cd, s.office_cd, s.ha_user_id " +
			"/*END*/ " +
		") sdst3 " +
		"ON sdst.company_cd = sdst3.company_cd " +
		"AND sdst.office_cd = sdst3.office_cd " +
		"AND sdst.ha_user_id = sdst3.ha_user_id " +
		"/*IF isTanten*/AND sdst.open_date = sdst3.open_date /*END*/ " +

		"INNER JOIN office of " +
		"ON " +
		"sdst.company_cd = of.company_cd " +
		"AND sdst.office_cd = of.office_cd " +

		"INNER JOIN ( " +
			"SELECT " +
			"huop1.* " +
			"FROM hansoku_user_of_period huop1 " +
			"INNER JOIN ( " +
			"SELECT " +
				"company_cd " +
				", ha_user_id, MIN(op_start_date) AS op_start_date " +
			"FROM hansoku_user_of_period " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND op_start_date <= /*endOpenDate*/ " +
			"AND op_end_date >= /*startOpenDate*/ " +
			"GROUP BY company_cd, ha_user_id " +
			") huop2 " +
			"ON huop1.company_cd = huop2.company_cd " +
			"AND huop1.ha_user_id = huop2.ha_user_id " +
			"AND huop1.op_start_date = huop2.op_start_date " +
		") huop " +
		"ON  " +
		"sdst.company_cd = huop.company_cd " +
		"AND sdst.ha_user_id = huop.ha_user_id " +

		"LEFT JOIN ha_user_dsp_order hudo " +
		"ON hudo.company_cd = sdst.company_cd " +
		"AND hudo.office_cd = sdst.office_cd  " +
		"AND hudo.ha_user_id = sdst.ha_user_id  " +

		//売掛入金
		"LEFT JOIN ( " +
			"SELECT  " +
				"thps.company_cd, " +
				"thps.office_cd, " +
				"thps.ha_user_id, " +
				"/*IF isTanten*/thps.receivable_date AS ns_open_date, /*END*/ " +
				"COALESCE(SUM(thps.payment_receivable), 0) AS payment_receivable, " +
				"COALESCE(SUM(thps.payment_receivable_tax), 0) AS payment_receivable_tax " +
			"FROM (" +
				TANTOU_HIRE_PURCHASE_SQL  +
			") thps " +
			"/*IF isTanten*/ " +
			"GROUP BY thps.company_cd, thps.office_cd, thps.ha_user_id, thps.receivable_date " +
			"--ELSE "+
			"GROUP BY thps.company_cd, thps.office_cd, thps.ha_user_id " +
			"/*END*/ " +
			" " +
		") hp " +
		"ON " +
			"sdst.company_cd = hp.company_cd " +
			"AND sdst.office_cd = hp.office_cd " +
			"AND sdst.ha_user_id =  hp.ha_user_id " +
			"/*IF isTanten*/AND sdst.open_date = hp.ns_open_date /*END*/ " +

		//解約コースチケット金額
		"LEFT JOIN ( " +
			"SELECT  " +
			"sct.company_cd,  " +
			"sct.cancel_office_cd, " +
			"ss.ha_user_id, " +
			"/*IF isTanten*/s.sal_open_date, /*END*/ " +
			"-(COALESCE(SUM(sst.consumption_tax), 0) + COALESCE(SUM(cancellation_fee_s.cancellation_fee_tax), 0)) AS cansel_consumption_tax, " +//解約返金金額から解約料を除く
			"-(COALESCE(SUM(ss.sale_proceeds), 0) + COALESCE(SUM(cancellation_fee_s.cancellation_fee), 0)) AS cansel_ticket_sales " +//解約返金金額から解約料を除く
			"FROM sales_course_tickets sct " +
			"INNER JOIN sales s " +
			"ON " +
			"sct.company_cd = s.company_cd  " +
			"AND sct.cancel_office_cd = s.office_cd  " +
			"AND sct.cancel_term_id = s.sal_term_id  " +
			"AND sct.cancel_sales_no = s.sales_no  " +
			"AND s.sal_open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
			"AND sct.cancel_office_cd is not null " +
			"INNER JOIN sales_staff ss " +
			"ON s.company_cd = ss.company_cd " +
			"AND s.office_cd = ss.office_cd " +
			"AND s.sal_term_id = ss.term_id " +
			"AND s.sales_no = ss.sales_no " +
			"INNER JOIN sales_staff_tax sst " +
			"ON ss.company_cd = sst.company_cd " +
			"AND ss.office_cd = sst.office_cd " +
			"AND ss.term_id = sst.term_id " +
			"AND ss.sales_staff_no = sst.sales_staff_no " +

			"INNER JOIN tenpo_group_mapping tgm  " +
			"ON  " +
			"s.company_cd = tgm.company_cd  " +
			"AND s.office_cd = tgm.office_cd  " +
			"LEFT JOIN ( " +
				TANTOU_CANCELLATION_FEE_SALES_SQL +
			") cancellation_fee_s " +
			"ON " +
				"sct.company_cd = cancellation_fee_s.company_cd " +
				"AND sct.cancel_office_cd = cancellation_fee_s.office_cd " +
				"AND sct.cancel_term_id = cancellation_fee_s.sal_term_id " +
				"AND sct.cancel_sales_no = cancellation_fee_s.sales_no " +
				"AND ss.ha_user_id = cancellation_fee_s.ha_user_id " +
			"WHERE " +
			"sct.company_cd = /*companyCd*/ " +
			"and tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"/*IF isTanten*/ " +
			"GROUP BY sct.company_cd, sct.cancel_office_cd, ss.ha_user_id, s.sal_open_date " +
			"--ELSE "+
			"GROUP BY sct.company_cd, sct.cancel_office_cd, ss.ha_user_id " +
			"/*END*/ " +
		") c_course " +
		"ON " +
		  "sdst.company_cd = c_course.company_cd " +
		  "AND sdst.office_cd = c_course.cancel_office_cd " +
		  "AND sdst.ha_user_id =  c_course.ha_user_id " +
		  "/*IF isTanten*/AND sdst.open_date = c_course.sal_open_date /*END*/ " +
		//解約チャージチケット金額
		"LEFT JOIN ( " +
			"SELECT  " +
			"sct.company_cd,  " +
			"sct.cancel_office_cd,  " +
			"ss.ha_user_id, " +
			"/*IF isTanten*/s.sal_open_date, /*END*/ " +
			"-(COALESCE(SUM(sst.consumption_tax), 0) + COALESCE(SUM(cancellation_fee_s.cancellation_fee_tax), 0)) AS cansel_consumption_tax, " +//解約返金金額から解約料を除く
			"-(COALESCE(SUM(ss.sale_proceeds), 0) + COALESCE(SUM(cancellation_fee_s.cancellation_fee), 0)) AS cansel_ticket_sales " +//解約返金金額から解約料を除く
			"FROM sales_charge_tickets sct " +
			"INNER JOIN sales s " +
			"ON " +
			"sct.company_cd = s.company_cd  " +
			"AND sct.cancel_office_cd = s.office_cd  " +
			"AND sct.cancel_term_id = s.sal_term_id  " +
			"AND sct.cancel_sales_no = s.sales_no  " +
			"AND s.sal_open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
			"AND sct.cancel_office_cd is not null " +
			"INNER JOIN sales_staff ss " +
			"ON s.company_cd = ss.company_cd " +
			"AND s.office_cd = ss.office_cd " +
			"AND s.sal_term_id = ss.term_id " +
			"AND s.sales_no = ss.sales_no " +
			"INNER JOIN sales_staff_tax sst " +
			"ON ss.company_cd = sst.company_cd " +
			"AND ss.office_cd = sst.office_cd " +
			"AND ss.term_id = sst.term_id " +
			"AND ss.sales_staff_no = sst.sales_staff_no " +
			"INNER JOIN tenpo_group_mapping tgm  " +
			"ON  " +
			"s.company_cd = tgm.company_cd  " +
			"AND s.office_cd = tgm.office_cd  " +
			"LEFT JOIN ( " +
				TANTOU_CANCELLATION_FEE_SALES_SQL +
			") cancellation_fee_s " +
			"ON " +
				"sct.company_cd = cancellation_fee_s.company_cd " +
				"AND sct.cancel_office_cd = cancellation_fee_s.office_cd " +
				"AND sct.cancel_term_id = cancellation_fee_s.sal_term_id " +
				"AND sct.cancel_sales_no = cancellation_fee_s.sales_no " +
				"AND ss.ha_user_id = cancellation_fee_s.ha_user_id " +
			"WHERE " +
			"sct.company_cd = /*companyCd*/ " +
			"and tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"/*IF isTanten*/ " +
			"GROUP BY sct.company_cd, sct.cancel_office_cd, ss.ha_user_id, s.sal_open_date  " +
			"--ELSE "+
			"GROUP BY sct.company_cd, sct.cancel_office_cd, ss.ha_user_id " +
			"/*END*/" +
		") c_charge " +
		"ON " +
		  "sdst.company_cd = c_charge.company_cd " +
		  "AND sdst.office_cd = c_charge.cancel_office_cd " +
		  "AND sdst.ha_user_id =  c_charge.ha_user_id " +
		  "/*IF isTanten*/AND sdst.open_date = c_charge.sal_open_date /*END*/ " +
		//月会費チケット利用額
		"LEFT JOIN ( " +
			TANTOU_USED_SMMFT_TICKETS_SQL +
		" ) used_smmft " +
		"ON sdst.company_cd = used_smmft.company_cd  " +
		"AND sdst.office_cd = used_smmft.office_cd  " +
		"AND sdst.ha_user_id = used_smmft.ha_user_id " +
		"/*IF isTanten*/AND sdst.open_date = used_smmft.sal_open_date /*END*/ " +
		//売掛残高
		"LEFT JOIN  " +
			"receivable " +
		"ON sdst.company_cd = receivable.company_cd  " +
		"AND sdst.office_cd = receivable.office_cd  " +
		"AND sdst.ha_user_id = receivable.ha_user_id " +
		"/*IF isTanten*/AND sdst.open_date = receivable.open_date /*END*/ " +
		//コースチケット利用
		"LEFT JOIN  " +
		"( " +
			TANTOU_USED_COUSE_TICKETS_SQL +
		") used_cource " +
		"ON sdst.company_cd = used_cource.company_cd  " +
		"AND sdst.office_cd = used_cource.office_cd  " +
		"AND sdst.ha_user_id = used_cource.ha_user_id " +
		"/*IF isTanten*/AND sdst.open_date = used_cource.open_date /*END*/ " +
		"/*IF isTanten*/" +
			"ORDER BY ns_open_date ASC, hudo.dsp_order, sdst.ha_user_id " +
		"--ELSE "+
			"ORDER BY of.of_sort_no ASC, of.office_cd ASC, hudo.dsp_order, sdst.ha_user_id " +
		"/*END*/ "
		)
	@Arguments( { "companyCd","tenpoGroupNo","startOpenDate","endOpenDate", "isZeinuki", "isTanten", "isDaily"})
	public List<NetSalesReportDto> selectDailyNetSalesTantouTenpoNo(Integer companyCd, Integer tenpoGroupNo, String startOpenDate, String endOpenDate, boolean isZeinuki, boolean isTanten, boolean isDaily);

	/**
	 * 月別担当集計
	 * グループ店舗Noで検索
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startOpenDate
	 * @param endOpenDate
	 * @param isZeinuki
	 * @param isTanten
	 * @return
	 */
	@Sql(
		"WITH receivable AS ( " +
			"SELECT  " +
				"ss.company_cd,  " +
				"ss.office_cd,  " +
				"ss.ha_user_id, "+
				"/*IF isTanten*/date_trunc('MONTH',cast(od.open_date as timestamp)) AS ns_open_date, /*END*/  " +
				"COALESCE(SUM(ss.receivable), 0) AS receivable ," + //売掛
				"COALESCE(SUM(ss.paid_receivable), 0) AS paid_receivable, " + //売掛支払
				"COALESCE(SUM(CASE WHEN ss.receivable IS NULL OR ss.receivable = 0 OR ss.receivable_sales_tax = 0 THEN 0 " +
				"ELSE TRUNC(ss.receivable_sales_tax::decimal * (ss.receivable::decimal " +
				"/ ss.receivable_sales_proceeds::decimal))END), 0) AS receivable_tax, " + 	//売掛消費税
				"COALESCE(SUM(CASE WHEN ss.paid_receivable IS NULL OR ss.paid_receivable = 0 OR ss.receivable_sales_tax = 0 THEN 0 " +
				"ELSE TRUNC(ss.receivable_sales_tax::decimal * (ss.paid_receivable::decimal " +
				"/ ss.receivable_sales_proceeds::decimal))END), 0) AS paid_receivable_tax " +	//売掛支払消費税
			"FROM ( "+
				"SELECT " +
					"cast(cast(/*startOpenDate*/ AS date) + (cast('1 days' AS INTERVAL) * days.days_count) AS date)AS open_date " +
				"FROM days " +
				"WHERE " +
					" cast(/*startOpenDate*/ AS date) + (cast('1 days' AS INTERVAL) * days.days_count) <= cast(/*endOpenDate*/ AS date) " +
			") od " +
			"LEFT JOIN ( " +
			//売掛金支払
				"SELECT  " +
					"hpd.company_cd,hpd.office_cd,hpd.term_id,hpd.sales_no,hpd.sales_details_no, 0 AS receivable, " +
					"s.sal_open_date as sop1, s2.sal_open_date as sop2, ss.ha_user_id, " +
					"COALESCE(SUM(hpd.receivable_cash), 0)+ COALESCE(SUM(hpd.receivable_credit), 0)+ COALESCE(SUM(hpd.receivable_ticket), 0)+ COALESCE(SUM(hpd.receivable_remittance), 0)+ COALESCE(SUM(hpd.receivable_transfer), 0)+ COALESCE(SUM(hpd.receivable_change), 0) as paid_receivable, " +
					"COALESCE(sd.sad_sale_proceeds ,0) AS receivable_sales_proceeds, " +		//売掛
					"COALESCE(sdt.consumption_tax, 0) AS receivable_sales_tax, " +				//売掛消費税
					"hp.receivable_completed_date " +
				"FROM hire_purchase_details hpd " +
				"LEFT JOIN " +
					"sales s " +
				"ON " +
					"hpd.company_cd = s.company_cd " +
					"and hpd.receivable_office_cd = s.office_cd " +
					"and hpd.receivable_term_id = s.sal_term_id  " +
					"and hpd.receivable_sales_no = s.sales_no " +
				"INNER JOIN " +
					"sales s2 " +
				"ON " +
					"hpd.company_cd = s2.company_cd " +
					"and hpd.office_cd = s2.office_cd " +
					"and hpd.term_id = s2.sal_term_id  " +
					"and hpd.sales_no = s2.sales_no " +
					//返品を除く
					"AND NOT EXISTS ( " +
						"SELECT 1 FROM sales s2 " +
						"WHERE s2.company_cd = /*companyCd*/ " +
						"AND s2.company_cd = hpd.company_cd " +
						"AND s2.sal_returned_office_cd = hpd.office_cd " +
						"AND s2.sal_returned_term_id = hpd.term_id " +
						"AND s2.sal_returned_resheet_no = hpd.sales_no " +
					") " +
				"INNER JOIN " +
					"sales_details sd " +
				"ON " +
					"hpd.company_cd = sd.company_cd " +
					"and hpd.office_cd = sd.office_cd " +
					"and hpd.term_id = sd.sad_term_id " +
					"and hpd.sales_no = sd.sales_no " +
					"and hpd.sales_details_no = sd.sales_details_no " +
				"INNER JOIN " +
					"sales_staff ss " +
				"ON " +
					"s2.company_cd = ss.company_cd " +
					"and s2.office_cd = ss.office_cd " +
					"and s2.sal_term_id = ss.term_id " +
					"and s2.sales_no = ss.sales_no " +
					"and hpd.sales_details_no = ss.sales_details_no  " +
				"INNER JOIN " +
					"sales_details_tax sdt " +
				"ON " +
					"sd.company_cd = sdt.company_cd " +
					"and sd.office_cd = sdt.office_cd " +
					"and sd.sad_term_id = sdt.term_id " +
					"and sd.sales_no = sdt.sales_no " +
					"and sd.sales_details_no = sdt.sales_details_no " +
				"INNER JOIN " +
					"hire_purchase hp " +
				"ON " +
					"hpd.company_cd = hp.company_cd " +
					"AND hpd.office_cd = hp.office_cd " +
					"AND hpd.term_id = hp.term_id " +
					"AND hpd.sales_no = hp.sales_no " +
					"AND hpd.sales_details_no = hp.sales_details_no " +
					"AND (hp.receivable_completed_date >= /*startOpenDate*/ OR hp.receivable_completed_date is null) " +

				"WHERE " +
					"hpd.company_cd = /*companyCd*/ " +
					"and sd.sad_sales_kbn <> '" + HmConst.GOODS_SALES_KBN_SELL + "' " + //売上区分(店販)
				"GROUP BY hpd.company_cd,hpd.office_cd,hpd.term_id,hpd.sales_no,hpd.sales_details_no,s.sal_open_date, s2.sal_open_date ,hpd.hp_round_no, ss.ha_user_id, sd.sad_sale_proceeds, sdt.consumption_tax, hp.receivable_completed_date " +

				"UNION ALL " +
			//売掛金
				"SELECT " +
					"hp.company_cd,hp.office_cd,hp.term_id,hp.sales_no,hp.sales_details_no,hp.total - hp.handsel AS receivable, " +
					"null as sop1, s.sal_open_date as sop2, ss.ha_user_id, " +
					"0 as paid_receivable, sd.sad_sale_proceeds AS receivable_sales_proceeds, sdt.consumption_tax AS receivable_sales_tax, " +
					"hp.receivable_completed_date " +
				"FROM " +
					"hire_purchase hp " +
				"LEFT JOIN " +
					"sales s " +
				"ON " +
					"hp.company_cd = s.company_cd " +
					"and hp.office_cd = s.office_cd " +
					"and hp.term_id = s.sal_term_id  " +
					"and hp.sales_no = s.sales_no " +
					"and (hp.receivable_completed_date >= /*startOpenDate*/ OR hp.receivable_completed_date is null) " +
					//返品を除く
					"AND NOT EXISTS ( " +
						"SELECT 1 FROM sales s2 " +
						"WHERE s2.company_cd = /*companyCd*/ " +
						"AND s2.company_cd = hp.company_cd " +
						"AND s2.sal_returned_office_cd = hp.office_cd " +
						"AND s2.sal_returned_term_id = hp.term_id " +
						"AND s2.sal_returned_resheet_no = hp.sales_no " +
					") " +
				"INNER JOIN " +
					"sales_details sd " +
				"ON " +
					"hp.company_cd = sd.company_cd " +
					"and hp.office_cd = sd.office_cd " +
					"and hp.term_id = sd.sad_term_id " +
					"and hp.sales_no = sd.sales_no " +
					"and hp.sales_details_no = sd.sales_details_no " +
				"INNER JOIN " +
					"sales_staff ss " +
				"ON " +
					"sd.company_cd = ss.company_cd " +
					"and sd.office_cd = ss.office_cd " +
					"and sd.sad_term_id = ss.term_id " +
					"and sd.sales_no = ss.sales_no " +
					"and sd.sales_details_no = ss.sales_details_no " +
				"INNER JOIN " +
					"sales_details_tax sdt " +
				"ON " +
					"sd.company_cd = sdt.company_cd " +
					"and sd.office_cd = sdt.office_cd " +
					"and sd.sad_term_id = sdt.term_id " +
					"and sd.sales_no = sdt.sales_no " +
					"and sd.sales_details_no = sdt.sales_details_no " +
				"WHERE " +
					"hp.company_cd = /*companyCd*/ " +
					"and sd.sad_sales_kbn <> '" + HmConst.GOODS_SALES_KBN_SELL + "' " + //売上区分(店販)

				"UNION ALL " +
			//インポート売掛金支払
				"SELECT " +
					"hpi.company_cd,hpi.office_cd, null AS term_id, null AS sales_no, null AS sales_details_no, 0 AS receivable, " +
					"CAST(hpid.receivable_date AS date) as sop1, CAST(date_trunc('day' ,hpi.handsel_date) AS date) as sop2, hpi.sales_goods_tantou_id AS ha_user_id, " +
					"(COALESCE (SUM (hpid.receivable_cash), 0) + COALESCE (SUM (hpid.receivable_credit), 0) + COALESCE (SUM (hpid.receivable_ticket), 0) " +
						" + COALESCE(SUM(hpid.receivable_remittance), 0) + COALESCE(SUM(hpid.receivable_transfer), 0) + COALESCE(SUM(hpid.receivable_change), 0) " +
					") AS paid_receivable, " +
					"0 AS receivable_sales_proceeds, " +		//売掛
					"0 AS receivable_sales_tax, " +				//売掛消費税
					"hpi.receivable_completed_date " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"INNER JOIN " +
				"    hire_purchase_import_details hpid " +
				"ON  hpi.company_cd = hpid.company_cd " +
				"AND hpi.office_cd = hpid.office_cd " +
				"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
				"AND (hpi.receivable_completed_date >= /*startOpenDate*/ OR hpi.receivable_completed_date is null) " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
				"GROUP BY hpi.company_cd,hpi.office_cd,hpid.receivable_date, hpi.handsel_date, hpi.sales_goods_tantou_id, hpi.receivable_completed_date " +

				"UNION ALL " +
			//インポート売掛金
				"SELECT " +
					"hpi.company_cd,hpi.office_cd, null AS term_id, null AS sales_no, null AS sales_details_no,hpi.total - hpi.handsel AS receivable, " +
					"null as sop1, CAST(date_trunc('day' ,hpi.handsel_date) AS date) as sop2, hpi.sales_goods_tantou_id AS ha_user_id, " +
					"0 as paid_receivable, " +
					"0 AS receivable_sales_proceeds, " +		//売掛
					"0 AS receivable_sales_tax, " +				//売掛消費税
					"hpi.receivable_completed_date " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
					"AND (hpi.receivable_completed_date >= /*startOpenDate*/ OR hpi.receivable_completed_date is null) " +
			") ss " +
			"ON  " +
			"ss.ha_user_id = ss.ha_user_id " +
			"and (od.open_date >= ss.sop1 OR ss.sop1 is null) " +
			"and od.open_date >= ss.sop2 " +
			"and (od.open_date < ss.receivable_completed_date OR ss.receivable_completed_date is null) " +
			"WHERE " +
				"ss.company_cd = /*companyCd*/ " +
				"/*IF isTanten*/ " +
				"AND od.open_date = /*endOpenDate*/ " +
				"GROUP BY ss.company_cd, ss.office_cd, ss.ha_user_id, date_trunc('MONTH',cast(od.open_date as timestamp)) " +
				"--ELSE "+
				"AND od.open_date = /*endOpenDate*/ " +
				"GROUP BY ss.company_cd, ss.office_cd, ss.ha_user_id " +
				"/*END*/ " +
		" ) " +
		",sal AS ( " +
			"SELECT " +
				"od.company_cd AS company_cd " +
				",od.office_cd AS office_cd " +
				",s.sal_term_id " +
				",s.sales_no " +
				",s.sal_kaiin_no " +
				",s.sal_head_count " +
				",od.open_date AS sal_open_date " +
				",COALESCE(s.sal_sale_proceeds, 0) AS sal_sale_proceeds " +
				",COALESCE(s.sal_consumption_tax, 0) AS sal_consumption_tax " +
				",COALESCE(s.sal_sale_proceeds_receivable, 0) AS sal_sale_proceeds_receivable " +
			"FROM ( " +
			"		SELECT " +
			"			tgm.company_cd " +
			"			,tgm.office_cd " +
			"			,cast(cast(/*startOpenDate*/'2023/07/01' AS date) + (cast('1 days' AS INTERVAL) * days.days_count) AS date)AS open_date " +
			"		FROM days " +
			"		CROSS JOIN tenpo_group_mapping tgm " +
			"		WHERE cast(/*startOpenDate*/'2023/07/01' AS date) + (cast('1 days' AS INTERVAL) * days.days_count) <= cast(/*endOpenDate*/'2023/07/25' AS date) " +
			"		AND tgm.company_cd = /*companyCd*/38 " +
			"		AND tgm.tenpo_group_no = /*tenpoGroupNo*/18 " +
			") od " +
			"LEFT JOIN sales s " +
			"ON s.company_cd = od.company_cd " +
			"AND s.office_cd = od.office_cd " +
			"AND s.sal_open_date = od.open_date " +
			"AND s.company_cd = /*companyCd*/38 " +
			"AND s.sal_open_date BETWEEN /*startOpenDate*/'2023/07/01' AND /*endOpenDate*/'2023/07/25' " +
			//売上明細がない売上を除く
			"AND EXISTS ( " +
			"	SELECT 1 " +
			"	FROM sales_details sd " +
			"	WHERE sd.company_cd = s.company_cd " +
			"	AND sd.office_cd = s.office_cd " +
			"	AND sd.sad_term_id = s.sal_term_id " +
			"	AND sd.sales_no = s.sales_no " +
			") " +
			//返品元を除く
			"AND NOT EXISTS ( " +
			"	SELECT 1 FROM sales s2 " +
			"	WHERE s2.company_cd = s.company_cd " +
			"	AND s2.sal_returned_office_cd = s.office_cd " +
			"	AND s2.sal_returned_term_id = s.sal_term_id " +
			"	AND s2.sal_returned_resheet_no = s.sales_no " +
			"	AND s2.sales_tickets_kbn  = '2' " +																		//2:返品
			") " +
			//返品を除く
			"AND COALESCE(s.sales_tickets_kbn, '2') != '2' " +															//2:返品
		") " +

		"SELECT  " +
			"sdst.company_cd, " +
			"sdst.office_cd, " +
			"sdst.ha_user_id, " +
			"/*IF isTanten*/ cast(sdst.ns_open_date as date) AS ns_open_date, /*END*/" +
			"/*IF isZeinuki*/ " +
			"  COALESCE(hp.payment_receivable - hp.payment_receivable_tax, 0) AS payment_receivable, " +				//売掛入金
			"  COALESCE(c_course.cansel_ticket_sales - c_course.cansel_consumption_tax, 0) " +
			"  + COALESCE(c_charge.cansel_ticket_sales - c_charge.cansel_consumption_tax, 0) AS cansel_tickets_sales, " +	//解約返金金額
			"  COALESCE(sdst.total_sales - sdst.total_sales_tax - sdst3.visit_first_count, 0) AS total_sales, " +		//総売上、税抜きの場合は新規顧客数分-1円する。
			"  COALESCE(sdst.receivable_sales - sdst.receivable_sales_tax, 0) AS receivable_sales, " +					//売掛金売上
			"  COALESCE(sdst2.ticket_sales - sdst2.ticket_sales_tax, 0) AS ticket_sales, " +							//チケット販売売上
			"  COALESCE(used_cource.course_sale_proceeds, 0) - COALESCE(sct_sales_tax, 0)  AS used_cource_ticket_price, " +	//コースチケット利用額
			"  COALESCE(receivable.receivable, 0) - COALESCE(receivable.receivable_tax, 0)  - COALESCE(receivable.paid_receivable, 0) + COALESCE(receivable.paid_receivable_tax, 0) AS before_receivable, " +		//売掛（未入金分）
			"  COALESCE(used_cource.course_sale_proceeds, 0) - COALESCE(used_cource.sct_sales_tax, 0) AS used_ticket_price_total, " + //チケット利用
			"--ELSE " +
			"  COALESCE(hp.payment_receivable, 0) AS payment_receivable, " +											//売掛入金
			"  COALESCE(c_course.cansel_ticket_sales, 0) " +
			"  + COALESCE(c_charge.cansel_ticket_sales , 0) AS cansel_tickets_sales, " +								//解約返金金額
			"  COALESCE(sdst.total_sales, 0) AS total_sales, " +														//総売上
			"  COALESCE(sdst.receivable_sales, 0) AS receivable_sales, " +												//売掛金売上
			"  COALESCE(sdst2.ticket_sales, 0) AS ticket_sales, " +														//チケット販売売上
			"  COALESCE(used_cource.course_sale_proceeds, 0) AS used_cource_ticket_price, " +								//コースチケット利用額
			"  COALESCE(receivable.receivable, 0) - COALESCE(receivable.paid_receivable, 0) AS before_receivable, " +		//売掛（未入金分）
			"  COALESCE(used_cource.course_sale_proceeds, 0) AS used_ticket_price_total, " +
			"/*END*/ " +
			"COALESCE(used_cource.used_tickets_count, 0) AS used_cource_ticket_count, " +								//コースチケット利用回数
			"COALESCE(of.of_s_name, of.of_name) AS of_name_disp, " +
			"sdst.ha_user_id, " +
			"huop.ha_user_name " +

		//総売上、総売上消費税、売掛金売上、売掛金売上消費税、新規顧客数
		"FROM ( " +
			"SELECT " +
			"	s2.company_cd " +
			"	,s2.office_cd " +
			"	,s2.ha_user_id " +
			"	/*IF isTanten*/ ,date_trunc('MONTH',cast(s2.sal_open_date as timestamp)) AS ns_open_date /*END*/ " +
			"	,COALESCE(SUM(s2.sale_proceeds), 0) AS total_sales " +													//総売上
			"	,COALESCE(SUM(s2.consumption_tax), 0) AS total_sales_tax " +											//総売上消費税
			"	,COALESCE(SUM(s2.sale_proceeds_receivable), 0) AS receivable_sales " +									//売掛金売上
			"	,COALESCE(SUM(s2.sale_proceeds_charge), 0) AS sale_proceeds_charge " +									//利用チャージ
			"	,COALESCE(SUM(CASE WHEN s2.sale_proceeds IS NULL OR s2.sale_proceeds = 0 THEN 0 " +
			"	ELSE TRUNC(s2.consumption_tax::decimal * (s2.sale_proceeds_receivable::decimal " +
			"	/ s2.sale_proceeds::decimal))END), 0) AS receivable_sales_tax " +										//売掛金売上消費税
			"FROM ( " +
				"SELECT " +
				"	s.company_cd " +
				"	,s.office_cd " +
				"	,ss.ha_user_id " +
				"	,s.sal_open_date " +
				"	,ss.sale_proceeds " +
				"	,sst.consumption_tax " +
				"	,ss.sale_proceeds_receivable " +
				"	,ss.sale_proceeds_charge " +
				"FROM sal s "  +
				"INNER JOIN sales_staff ss " +
				"ON ss.company_cd = s.company_cd " +
				"AND ss.office_cd = s.office_cd " +
				"AND ss.term_id = s.sal_term_id " +
				"AND ss.sales_no = s.sales_no " +
				"AND ss.company_cd = /*companyCd*/38 " +
				"AND ss.sales_details_no IS NOT NULL " +
				"LEFT JOIN sales_staff_tax sst " +
				"ON sst.company_cd = ss.company_cd " +
				"AND sst.office_cd = ss.office_cd " +
				"AND sst.term_id = ss.term_id " +
				"AND sst.sales_staff_no = ss.sales_staff_no " +
				"AND sst.regist_kbn = ss.regist_kbn " +
				"UNION ALL 	" +																							//ヘルプスタッフにより所属していないスタッフの売上ができることがあるのでha_user_idで絞らずにUNIONで0データを追加する。
				"SELECT " +
				"	tgm.company_cd " +
				"	,tgm.office_cd " +
				"	,huop.ha_user_id " +
				"	,cast(cast(/*startOpenDate*/'2023/07/01' AS date) + (cast('1 days' AS INTERVAL) * days.days_count) AS date)AS sal_open_date " +
				"	,0 AS sale_proceeds " +
				"	,0 AS consumption_tax " +
				"	,0 AS sale_proceeds_receivable " +
				"	,0 AS sale_proceeds_charge " +
				"FROM days " +
				"CROSS JOIN tenpo_group_mapping tgm " +
				"INNER JOIN ( " +
				"	SELECT " +
				"		huop1.company_cd, tgm2.office_cd, huop1.ha_user_id " +
				"	FROM hansoku_user_of_period huop1 " +
				"	INNER JOIN ( " +
				"		SELECT " +
				"			company_cd " +
				"			, ha_user_id, MIN(op_start_date) AS op_start_date " +
				"		FROM hansoku_user_of_period " +
				"		WHERE company_cd = /*companyCd*/38 " +
				"		AND op_start_date <= /*endOpenDate*/'2023/07/25' " +
				"		AND op_end_date >= /*startOpenDate*/'2023/07/01' " +
				"		GROUP BY company_cd, ha_user_id " +
				"	) huop2 " +
				"	ON huop1.company_cd = huop2.company_cd " +
				"	AND huop1.ha_user_id = huop2.ha_user_id " +
				"	AND huop1.op_start_date = huop2.op_start_date " +
				"	INNER JOIN tenpo_group_mapping tgm2 " +
				"	ON tgm2.company_cd = /*companyCd*/38 " +
				"	AND tgm2.tenpo_group_no = /*tenpoGroupNo*/258 " +
				"	AND tgm2.company_cd = huop1.company_cd " +
				"	AND tgm2.office_cd IN ( " +
				"		SELECT tgm3.office_cd " +
				"		FROM tenpo_group_mapping tgm3 " +
				"		WHERE tgm3.company_cd = /*companyCd*/38 " +
				"		AND tgm3.tenpo_group_no = huop1.tenpo_group_no " +
				"	) " +
				") huop "+
				"ON huop.company_cd = tgm.company_cd "+
				"AND huop.office_cd = tgm.office_cd  "+
				"WHERE cast(/*startOpenDate*/'2023/07/01' AS date) + (cast('1 days' AS INTERVAL) * days.days_count) <= cast(/*endOpenDate*/'2023/07/25' AS date) " +
				"AND tgm.company_cd = /*companyCd*/38 " +
				"AND tgm.tenpo_group_no = /*tenpoGroupNo*/188 " +
			") s2 " +
			"/*IF isTanten*/ " +
			"GROUP BY s2.company_cd, s2.office_cd, s2.ha_user_id, date_trunc('MONTH',cast(s2.sal_open_date as timestamp)) " +
			"--ELSE "+
			"GROUP BY s2.company_cd, s2.office_cd, s2.ha_user_id " +
			"/*END*/ " +
		") sdst " +

		//チケット販売売上、チケット販売売上消費税
		"LEFT JOIN ( " +
			"SELECT " +
			"	s.company_cd " +
			"	,s.office_cd " +
			"	,ss.ha_user_id " +
			"	/*IF isTanten*/ ,date_trunc('MONTH',cast(s.sal_open_date as timestamp)) AS ns_open_date /*END*/ " +
			"	,COALESCE(SUM(ss.sale_proceeds), 0) AS ticket_sales " +													//チケット販売売上
			"	,COALESCE(SUM(sst.consumption_tax), 0) AS ticket_sales_tax " +											//チケット販売売上消費税
			"FROM sal s " +
			"INNER JOIN sales_details sd " +
			"ON sd.company_cd = s.company_cd " +
			"AND sd.office_cd = s.office_cd " +
			"AND sd.sad_term_id = s.sal_term_id " +
			"AND sd.sales_no = s.sales_no " +
			"AND sd.sad_sales_kbn = '1' " +																				//売上区分：1(技術)
			"AND sd.sad_ticket_kbn <> '0' " +																			//販売時チケット区分：0(チケット以外)
			"INNER JOIN sales_staff ss " +
			"ON ss.company_cd = sd.company_cd " +
			"AND ss.office_cd = sd.office_cd " +
			"AND ss.term_id = sd.sad_term_id " +
			"AND ss.sales_no = sd.sales_no " +
			"AND ss.sales_details_no = sd.sales_details_no " +
			"LEFT JOIN sales_staff_tax sst " +
			"ON sst.company_cd = ss.company_cd " +
			"AND sst.office_cd = ss.office_cd " +
			"AND sst.term_id = ss.term_id " +
			"AND sst.sales_staff_no = ss.sales_staff_no " +
			"AND sst.regist_kbn = ss.regist_kbn " +
			"/*IF isTanten*/ " +
			"GROUP BY s.company_cd, s.office_cd, ss.ha_user_id, date_trunc('MONTH',cast(s.sal_open_date as timestamp)) " +
			"--ELSE "+
			"GROUP BY s.company_cd, s.office_cd, ss.ha_user_id " +
			"/*END*/ " +
		") sdst2 " +
		"ON " +
			"sdst.company_cd = sdst2.company_cd " +
			"AND sdst.office_cd = sdst2.office_cd " +
			"AND sdst.ha_user_id =  sdst2.ha_user_id " +
			"/*IF isTanten*/AND sdst.ns_open_date = sdst2.ns_open_date /*END*/ " +

		//新規顧客数
 		"LEFT JOIN ( " +
 			"SELECT " +
				"s.company_cd " +
				", s.office_cd " +
				", s.ha_user_id " +
				"/*IF isTanten*/ ,date_trunc('MONTH',cast(s.sal_open_date as timestamp)) AS ns_open_date /*END*/ " +
				", SUM( " +
					"CASE WHEN is_first_visit(s.company_cd, s.office_cd, s.sal_term_id, s.sales_no, " +
						"s.sal_kaiin_no, s.sal_open_date) = true THEN COALESCE(s.sal_head_count, 0) ELSE 0 END) " +
						"AS visit_first_count " +																		//新規顧客数
			"FROM ( " +
				"SELECT " +
					"DISTINCT " +
					"s2.company_cd " +
					", s2.office_cd " +
					", s2.sal_term_id " +
					", s2.sales_no " +
					", s2.sal_kaiin_no " +
					", s2.sal_open_date " +
					", ss.ha_user_id " +
					", s2.sal_head_count " +
				"FROM sal s2 " +
				"INNER JOIN sales_staff ss " +
				"ON ss.company_cd = s2.company_cd " +
				"AND ss.office_cd = s2.office_cd " +
				"AND ss.term_id = s2.sal_term_id " +
				"AND ss.sales_no = s2.sales_no " +
			") s " +
			"/*IF isTanten*/ " +
			"GROUP BY s.company_cd, s.office_cd, s.ha_user_id, date_trunc('MONTH',cast(s.sal_open_date as timestamp)) " +
			"--ELSE "+
			"GROUP BY s.company_cd, s.office_cd, s.ha_user_id " +
			"/*END*/ " +
		") sdst3 " +
		"ON sdst.company_cd = sdst3.company_cd " +
		"AND sdst.office_cd = sdst3.office_cd " +
		"AND sdst.ha_user_id = sdst3.ha_user_id " +
		"/*IF isTanten*/AND sdst.ns_open_date = sdst3.ns_open_date /*END*/ " +

		"INNER JOIN office of " +
		"ON " +
		"sdst.company_cd = of.company_cd " +
		"AND sdst.office_cd = of.office_cd " +

		"INNER JOIN ( " +
			"SELECT " +
			"huop1.* " +
			"FROM hansoku_user_of_period huop1 " +
			"INNER JOIN ( " +
			"SELECT " +
				"company_cd " +
				", ha_user_id, MIN(op_start_date) AS op_start_date " +
			"FROM hansoku_user_of_period " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND op_start_date <= /*endOpenDate*/ " +
			"AND op_end_date >= /*startOpenDate*/ " +
			"GROUP BY company_cd, ha_user_id " +
			") huop2 " +
			"ON huop1.company_cd = huop2.company_cd " +
			"AND huop1.ha_user_id = huop2.ha_user_id " +
			"AND huop1.op_start_date = huop2.op_start_date " +
		") huop " +
		"ON  " +
		"sdst.company_cd = huop.company_cd " +
		"AND sdst.ha_user_id = huop.ha_user_id " +

		"LEFT JOIN ha_user_dsp_order hudo " +
		"ON hudo.company_cd = sdst.company_cd " +
		"AND hudo.office_cd = sdst.office_cd  " +
		"AND hudo.ha_user_id = sdst.ha_user_id  " +

		//売掛入金
		"LEFT JOIN ( " +
			"SELECT  " +
				"thps.company_cd, " +
				"thps.office_cd, " +
				"thps.ha_user_id, " +
				"/*IF isTanten*/date_trunc('MONTH',thps.receivable_date) AS ns_open_date, /*END*/ " +
				"COALESCE(SUM(thps.payment_receivable), 0) AS payment_receivable, " +
				"COALESCE(SUM(thps.payment_receivable_tax), 0) AS payment_receivable_tax " +
			"FROM (" +
				TANTOU_HIRE_PURCHASE_SQL  +
			") thps " +
			"/*IF isTanten*/ " +
			"GROUP BY thps.company_cd, thps.office_cd, thps.ha_user_id, date_trunc('MONTH',thps.receivable_date) " +
			"--ELSE "+
			"GROUP BY thps.company_cd, thps.office_cd, thps.ha_user_id " +
			"/*END*/ " +
			" " +
		") hp " +
		"ON " +
			"sdst.company_cd = hp.company_cd " +
			"AND sdst.office_cd = hp.office_cd " +
			"AND sdst.ha_user_id =  hp.ha_user_id " +
			"/*IF isTanten*/AND sdst.ns_open_date = hp.ns_open_date /*END*/ " +

		//解約コースチケット金額
		"LEFT JOIN ( " +
			"SELECT  " +
			"sct.company_cd,  " +
			"sct.cancel_office_cd, " +
			"ss.ha_user_id, " +
			"/*IF isTanten*/date_trunc('MONTH',s.sal_open_date) AS ns_open_date, /*END*/ " +
			"-(COALESCE(SUM(sst.consumption_tax), 0) + COALESCE(SUM(cancellation_fee_s.cancellation_fee_tax), 0)) AS cansel_consumption_tax, " +//解約返金金額から解約料を除く
			"-(COALESCE(SUM(ss.sale_proceeds), 0) + COALESCE(SUM(cancellation_fee_s.cancellation_fee), 0)) AS cansel_ticket_sales " +//解約返金金額から解約料を除く
			"FROM sales_course_tickets sct " +
			"INNER JOIN sales s " +
			"ON " +
			"sct.company_cd = s.company_cd  " +
			"AND sct.cancel_office_cd = s.office_cd  " +
			"AND sct.cancel_term_id = s.sal_term_id  " +
			"AND sct.cancel_sales_no = s.sales_no  " +
			"AND s.sal_open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
			"AND sct.cancel_office_cd is not null " +
			"INNER JOIN sales_staff ss " +
			"ON s.company_cd = ss.company_cd " +
			"AND s.office_cd = ss.office_cd " +
			"AND s.sal_term_id = ss.term_id " +
			"AND s.sales_no = ss.sales_no " +
			"INNER JOIN sales_staff_tax sst " +
			"ON ss.company_cd = sst.company_cd " +
			"AND ss.office_cd = sst.office_cd " +
			"AND ss.term_id = sst.term_id " +
			"AND ss.sales_staff_no = sst.sales_staff_no " +

			"INNER JOIN tenpo_group_mapping tgm  " +
			"ON  " +
			"s.company_cd = tgm.company_cd  " +
			"AND s.office_cd = tgm.office_cd  " +
			"LEFT JOIN ( " +
				TANTOU_CANCELLATION_FEE_SALES_SQL +
			") cancellation_fee_s " +
			"ON " +
				"sct.company_cd = cancellation_fee_s.company_cd " +
				"AND sct.cancel_office_cd = cancellation_fee_s.office_cd " +
				"AND sct.cancel_term_id = cancellation_fee_s.sal_term_id " +
				"AND sct.cancel_sales_no = cancellation_fee_s.sales_no " +
				"AND ss.ha_user_id = cancellation_fee_s.ha_user_id " +
			"WHERE " +
			"sct.company_cd = /*companyCd*/ " +
			"and tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"/*IF isTanten*/ " +
			"GROUP BY sct.company_cd, sct.cancel_office_cd, ss.ha_user_id, date_trunc('MONTH',s.sal_open_date) " +
			"--ELSE "+
			"GROUP BY sct.company_cd, sct.cancel_office_cd, ss.ha_user_id " +
			"/*END*/ " +
		") c_course " +
		"ON " +
		  "sdst.company_cd = c_course.company_cd " +
		  "AND sdst.office_cd = c_course.cancel_office_cd " +
		  "AND sdst.ha_user_id =  c_course.ha_user_id " +
		  "/*IF isTanten*/AND sdst.ns_open_date = c_course.ns_open_date /*END*/ " +
		//解約チャージチケット金額
		"LEFT JOIN ( " +
			"SELECT  " +
			"sct.company_cd,  " +
			"sct.cancel_office_cd,  " +
			"ss.ha_user_id, " +
			"/*IF isTanten*/date_trunc('MONTH',s.sal_open_date) AS ns_open_date, /*END*/ " +
			"-(COALESCE(SUM(sst.consumption_tax), 0) + COALESCE(SUM(cancellation_fee_s.cancellation_fee_tax), 0)) AS cansel_consumption_tax, " +//解約返金金額から解約料を除く
			"-(COALESCE(SUM(ss.sale_proceeds), 0) + COALESCE(SUM(cancellation_fee_s.cancellation_fee), 0)) AS cansel_ticket_sales " +//解約返金金額から解約料を除く
			"FROM sales_charge_tickets sct " +
			"INNER JOIN sales s " +
			"ON " +
			"sct.company_cd = s.company_cd  " +
			"AND sct.cancel_office_cd = s.office_cd  " +
			"AND sct.cancel_term_id = s.sal_term_id  " +
			"AND sct.cancel_sales_no = s.sales_no  " +
			"AND s.sal_open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
			"AND sct.cancel_office_cd is not null " +
			"INNER JOIN sales_staff ss " +
			"ON s.company_cd = ss.company_cd " +
			"AND s.office_cd = ss.office_cd " +
			"AND s.sal_term_id = ss.term_id " +
			"AND s.sales_no = ss.sales_no " +
			"INNER JOIN sales_staff_tax sst " +
			"ON ss.company_cd = sst.company_cd " +
			"AND ss.office_cd = sst.office_cd " +
			"AND ss.term_id = sst.term_id " +
			"AND ss.sales_staff_no = sst.sales_staff_no " +
			"INNER JOIN tenpo_group_mapping tgm  " +
			"ON  " +
			"s.company_cd = tgm.company_cd  " +
			"AND s.office_cd = tgm.office_cd  " +
			"LEFT JOIN ( " +
				TANTOU_CANCELLATION_FEE_SALES_SQL +
			") cancellation_fee_s " +
			"ON " +
				"sct.company_cd = cancellation_fee_s.company_cd " +
				"AND sct.cancel_office_cd = cancellation_fee_s.office_cd " +
				"AND sct.cancel_term_id = cancellation_fee_s.sal_term_id " +
				"AND sct.cancel_sales_no = cancellation_fee_s.sales_no " +
				"AND ss.ha_user_id = cancellation_fee_s.ha_user_id " +
			"WHERE " +
			"sct.company_cd = /*companyCd*/ " +
			"and tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"/*IF isTanten*/ " +
			"GROUP BY sct.company_cd, sct.cancel_office_cd, ss.ha_user_id, date_trunc('MONTH',s.sal_open_date)  " +
			"--ELSE "+
			"GROUP BY sct.company_cd, sct.cancel_office_cd, ss.ha_user_id " +
			"/*END*/" +
		") c_charge " +
		"ON " +
		  "sdst.company_cd = c_charge.company_cd " +
		  "AND sdst.office_cd = c_charge.cancel_office_cd " +
		  "AND sdst.ha_user_id =  c_charge.ha_user_id " +
		  "/*IF isTanten*/AND sdst.ns_open_date = c_charge.ns_open_date /*END*/ " +
		//月会費チケット利用額
		"LEFT JOIN ( " +
			TANTOU_USED_SMMFT_TICKETS_SQL +
		" ) used_smmft " +
		"ON sdst.company_cd = used_smmft.company_cd  " +
		"AND sdst.office_cd = used_smmft.office_cd  " +
		"AND sdst.ha_user_id = used_smmft.ha_user_id " +
		"/*IF isTanten*/AND sdst.ns_open_date = used_smmft.ns_open_date /*END*/ " +
		//売掛残高
		"LEFT JOIN  " +
			"receivable " +
		"ON sdst.company_cd = receivable.company_cd  " +
		"AND sdst.office_cd = receivable.office_cd  " +
		"AND sdst.ha_user_id = receivable.ha_user_id " +
		"/*IF isTanten*/AND sdst.ns_open_date = receivable.ns_open_date /*END*/ " +
		//コースチケット利用
		"LEFT JOIN  " +
		"( " +
			TANTOU_USED_COUSE_TICKETS_SQL +
		") used_cource " +
		"ON sdst.company_cd = used_cource.company_cd  " +
		"AND sdst.office_cd = used_cource.office_cd  " +
		"AND sdst.ha_user_id = used_cource.ha_user_id " +
		"/*IF isTanten*/AND sdst.ns_open_date = used_cource.ns_open_date /*END*/ " +
		"/*IF isTanten*/" +
			"ORDER BY ns_open_date ASC, hudo.dsp_order, sdst.ha_user_id " +
		"--ELSE "+
			"ORDER BY of.of_sort_no ASC, of.office_cd ASC, hudo.dsp_order, sdst.ha_user_id " +
		"/*END*/ "
		)
	@Arguments( { "companyCd","tenpoGroupNo","startOpenDate","endOpenDate", "isZeinuki", "isTanten", "isDaily"})
	public List<NetSalesReportDto> selectMonthlyNetSalesTantouTenpoNo(Integer companyCd, Integer tenpoGroupNo, String startOpenDate, String endOpenDate, boolean isZeinuki, boolean isTanten, boolean isDaily);



	/**
	 * 指定された店舗の日別 コースチケット残高 取得
	 * @param 会社コード
	 * @param 店舗グループNO
	 * @param 対象日付(開始)
	 * @param 対象日付(終了)
	 * @param 税抜表示判定
	 * @return コースチケット残高
	 */
	@Sql(
		"WITH sal AS ( " +
			"SELECT " +
				"s.company_cd " +
				", s.office_cd " +
				", s.sal_term_id " +
				", s.sales_no " +
				", sd.sales_details_no " +
				", s.sal_open_date " +
				", COALESCE(sd.sad_sale_proceeds, 0) AS sad_sale_proceeds " +
				", COALESCE(sdt.consumption_tax, 0) AS consumption_tax " +
			"FROM sales s " +
			"INNER JOIN sales_details sd " +
			"ON sd.company_cd = s.company_cd " +
			"AND sd.office_cd = s.office_cd " +
			"AND sd.sad_term_id = s.sal_term_id " +
			"AND sd.sales_no = s.sales_no " +
			"AND sd.sad_sales_kbn = '1' " +																				//売上区分：1(技術)
			"AND sd.sad_ticket_kbn <> '0' " +																			//販売時チケット区分：0(チケット以外
			"INNER JOIN sales_details_tax sdt " +
			"ON sd.company_cd = sdt.company_cd " +
			"AND sd.office_cd = sdt.office_cd " +
			"AND sd.sad_term_id = sdt.term_id " +
			"AND sd.sales_details_no = sdt.sales_details_no " +
			"WHERE s.company_cd = /*companyCd*/38 " +
			"AND s.office_cd IN (SELECT office_cd FROM tenpo_group_mapping " +
				"WHERE company_cd = /*companyCd*/12289 AND tenpo_group_no = /*tenpoGroupNo*/12291 ) " +
			"AND s.sal_open_date <= date_trunc('day', CAST(/*endOpenDate*/'20230815' AS timestamp)) " +
		") " +
		", sctd AS ( " +
			"SELECT " +
				"sct.company_cd " +
				",sct.office_cd " +
				",sct.term_id " +
				",sct.sales_course_tickets_no " +
				",sctd.sales_round_no " +
				",sct.sales_no " +
				",sct.sales_details_no " +
				",sctd.sale_proceeds " +
				",sct.delete_flag " +
				",sct.limit_date " +
				",sct.cancel_date " +
				",sctd.used_kbn " +
				",sctd.used_date " +
				",sct.upd_date " +
				",sct.reg_date " +
			"FROM sales_course_tickets_details sctd " +

			"INNER JOIN sales_course_tickets sct " +
			"ON sctd.company_cd = sct.company_cd " +
			"AND sctd.office_cd = sct.office_cd " +
			"AND sctd.term_id = sct.term_id " +
			"AND sctd.sales_course_tickets_no = sct.sales_course_tickets_no " +

			"WHERE sctd.company_cd = /*companyCd*/12289 " +
			"AND sctd.office_cd IN (SELECT office_cd FROM tenpo_group_mapping " +
				"WHERE company_cd = /*companyCd*/12289 AND tenpo_group_no = /*tenpoGroupNo*/12291 ) " +
			"AND sct.delete_flag = false " +
			"AND (sct.limit_date IS NULL OR sct.limit_date >= /*endOpenDate*/'20230816') " +							// 利用期限 期限が無期限か当日有効
			"AND (sctd.used_kbn = '" + HmConst.USED_KBN_UNUSED + "' " +
				"OR (sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +
				"AND date_trunc('day', sctd.used_date) > /*startOpenDate*/'20230816')) " +								// 利用済み区分：0(未利用)
			"AND (sct.cancel_date IS NULL OR date_trunc('day', sct.cancel_date) > /*startOpenDate*/'20230816') " +
			"AND (NOT sct.delete_flag OR (sct.delete_flag " +
				"AND date_trunc('day', COALESCE(sct.cancel_date, sct.upd_date)) > /*startOpenDate*/'20230816')) " +
		") " +
		", od AS ( " +
				"SELECT  " +
					"tgm.company_cd, tgm.office_cd, " +
					"cast(cast(/*startOpenDate*/'20230701' AS date) + (cast('1 days' AS INTERVAL) * days.days_count) AS date)AS open_date  " +
				"FROM days  " +
				"CROSS JOIN tenpo_group_mapping tgm " +
				"WHERE  " +
					"cast(/*startOpenDate*/'20230701' AS date) + (cast('1 days' AS INTERVAL) * days.days_count) <= cast(/*endOpenDate*/'20230815' AS date)  " +
					"AND tgm.company_cd = /*companyCd*/38 " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
		" ) " +
		"SELECT " +
				"sct_sales_total.company_cd, sct_sales_total.office_cd, sct_sales_total.open_date AS ns_open_date,  " +
			"/*IF isZeinuki*/ " +
				"COALESCE(SUM(sale_proceeds), 0) - COALESCE(SUM(sct_sales_tax), 0) AS used_ticket_receivable " +
			"--ELSE " +
				"COALESCE(SUM(sale_proceeds), 0) AS used_ticket_receivable " +
			"/*END*/ " +
		"FROM ( " +
			"SELECT " +
				"sct_sales.company_cd, sct_sales.office_cd, sct_sales.open_date, " +
				"COALESCE(sale_proceeds, 0) AS sale_proceeds, " +
				"COALESCE(CASE " +
					"WHEN sale_proceeds = 0 THEN 0 " +
					// 00-5066 下記と同様にインポートチケットの消費税を10%固定で計算するように修正しました。
					// https://grny.backlog.com/view/00-5175#comment-355219193
					"WHEN sct_sales_proceeds = 0 OR sct_sales_tax = 0 THEN TRUNC(sale_proceeds::decimal /11::decimal) " +
					"ELSE TRUNC(sct_sales_tax::decimal * (sale_proceeds::decimal / sct_sales_proceeds::decimal))END, 0) AS sct_sales_tax " +
			"FROM ( " +
				"SELECT " +
					"sctd.company_cd, sctd.office_cd, od.open_date,  " +
					"COALESCE(SUM(sctd.sale_proceeds), 0) AS sale_proceeds, " +											//コースチケット残高
					"COALESCE(s2.sad_sale_proceeds ,0) AS sct_sales_proceeds, " +										//コースチケット売上
					"COALESCE(s2.consumption_tax, 0) AS sct_sales_tax " +												//コースチケット売上消費税
				"FROM sctd " +

				"LEFT JOIN sal s2 " +
				"ON sctd.company_cd = s2.company_cd " +
				"AND sctd.office_cd = s2.office_cd " +
				"AND sctd.term_id = s2.sal_term_id " +
				"AND sctd.sales_no = s2.sales_no " +
				"AND sctd.sales_details_no = s2.sales_details_no " +

				"INNER JOIN od " +
				"ON sctd.company_cd = od.company_cd  " +
				"AND sctd.office_cd = od.office_cd  " +

				"WHERE (sctd.used_kbn = '" + HmConst.USED_KBN_UNUSED + "' " +											// 利用済み区分：0(未利用)
					"OR (sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +
						"AND date_trunc('day', sctd.used_date) > date_trunc('day', CAST(od.open_date AS timestamp)) )) " +	// 利用済み区分：1(利用済み) かつ 利用日が指定日より後
				"AND (sctd.cancel_date IS NULL " +
					"OR date_trunc('day', sctd.cancel_date)  > date_trunc('day', CAST(od.open_date AS timestamp))) " +
				"AND (NOT EXISTS ( " +
					"SELECT 1 FROM sales s " +
					"WHERE sctd.company_cd = s.company_cd " +
					"AND sctd.office_cd = s.sal_returned_office_cd " +
					"AND sctd.term_id = s.sal_returned_term_id " +
					"AND sctd.sales_no = s.sal_returned_resheet_no " +
					"AND s.sales_tickets_kbn = 2 " +																	//返品：2
					"AND s.company_cd = /*companyCd*/ " +
				") OR EXISTS ( " +
					"SELECT 1 FROM sales s " +
					"WHERE sctd.company_cd = s.company_cd " +
					"AND sctd.office_cd = s.sal_returned_office_cd " +
					"AND sctd.term_id = s.sal_returned_term_id " +
					"AND sctd.sales_no = s.sal_returned_resheet_no " +
					"AND s.sales_tickets_kbn = 2 " +																	//返品：2
					"AND s.company_cd = /*companyCd*/ " +
					"AND date_trunc('day', s.sal_returned_open_date) > date_trunc('day', CAST(od.open_date AS timestamp)) " +
				")) " +
				"AND (NOT sctd.delete_flag " +
					"OR (sctd.delete_flag " +
					"AND date_trunc('day', COALESCE(sctd.cancel_date, sctd.upd_date)) > date_trunc('day', CAST(od.open_date AS timestamp)))) " +
				"AND (COALESCE(s2.sal_open_date,sctd.reg_date) <= date_trunc('day', CAST(od.open_date AS timestamp))) " +
				"GROUP BY sctd.company_cd, sctd.office_cd, od.open_date, s2.sad_sale_proceeds, s2.consumption_tax " +
			") sct_sales  " +
		") sct_sales_total " +
		"GROUP BY sct_sales_total.company_cd, sct_sales_total.office_cd, sct_sales_total.open_date "

	)
	@Arguments( { "companyCd","tenpoGroupNo","startOpenDate","endOpenDate","isZeinuki" })
	public List<NetSalesReportDto> selectCouseRemainingDays( Integer companyCd, Integer tenpoGroupNo, String startOpenDate, String endOpenDate, boolean isZeinuki );



	/**
	 * 指定された担当の日別 コースチケット残高 取得
	 * @param 会社コード
	 * @param 店舗グループNO
	 * @param 対象日付(開始)
	 * @param 対象日付(終了)
	 * @param 税抜表示判定
	 * @return コースチケット残高
	 */
	@Sql(
		"WITH sal AS ( " +
			"SELECT " +
				"s.company_cd " +
				", s.office_cd " +
				", s.sal_term_id " +
				", s.sales_no " +
				", sd.sales_details_no " +
				", s.sal_open_date " +
				", ss.ha_user_id " +
				", COALESCE(sd.sad_sale_proceeds, 0) AS sad_sale_proceeds " +
				", COALESCE(sdt.consumption_tax, 0) AS consumption_tax " +
			"FROM sales s " +
			"INNER JOIN sales_details sd " +
			"ON sd.company_cd = s.company_cd " +
			"AND sd.office_cd = s.office_cd " +
			"AND sd.sad_term_id = s.sal_term_id " +
			"AND sd.sales_no = s.sales_no " +
			"AND sd.sad_sales_kbn = '1' " +																				//売上区分：1(技術)
			"AND sd.sad_ticket_kbn <> '0' " +																			//販売時チケット区分：0(チケット以外)
			"INNER JOIN sales_details_tax sdt " +
			"ON sd.company_cd = sdt.company_cd " +
			"AND sd.office_cd = sdt.office_cd " +
			"AND sd.sad_term_id = sdt.term_id " +
			"AND sd.sales_no = sdt.sales_no " +
			"AND sd.sales_details_no = sdt.sales_details_no " +
			"INNER JOIN sales_staff ss " +
			"ON ss.company_cd = sd.company_cd " +
			"AND ss.office_cd = sd.office_cd " +
			"AND ss.term_id = sd.sad_term_id " +
			"AND ss.sales_no = sd.sales_no " +
			"AND ss.sales_details_no = sd.sales_details_no " +
			"WHERE s.company_cd = /*companyCd*/38 " +
			"AND s.office_cd IN (SELECT office_cd FROM tenpo_group_mapping " +
				"WHERE company_cd = /*companyCd*/12289 AND tenpo_group_no = /*tenpoGroupNo*/12291 ) " +
			"AND s.sal_open_date <= date_trunc('day', CAST(/*endOpenDate*/'20230815' AS timestamp)) " +
		") " +
		", sctd AS ( " +
			"SELECT " +
				"sct.company_cd " +
				",sct.office_cd " +
				",sct.term_id " +
				",sct.sales_course_tickets_no " +
				",sct.tantou_id " +
				",sctd.sales_round_no " +
				",sct.sales_no " +
				",sct.sales_details_no " +
				",sctd.sale_proceeds " +
				",sct.delete_flag " +
				",sct.limit_date " +
				",sct.cancel_date " +
				",sctd.used_kbn " +
				",sctd.used_date " +
				",sct.upd_date " +
				",sct.reg_date " +
			"FROM sales_course_tickets_details sctd " +

			"INNER JOIN sales_course_tickets sct " +
			"ON sctd.company_cd = sct.company_cd " +
			"AND sctd.office_cd = sct.office_cd " +
			"AND sctd.term_id = sct.term_id " +
			"AND sctd.sales_course_tickets_no = sct.sales_course_tickets_no " +

			"WHERE sctd.company_cd = /*companyCd*/12289 " +
			"AND sctd.office_cd IN (SELECT office_cd FROM tenpo_group_mapping " +
				"WHERE company_cd = /*companyCd*/12289 AND tenpo_group_no = /*tenpoGroupNo*/12291 ) " +
			"AND sct.delete_flag = false " +
			"AND (sct.limit_date IS NULL OR sct.limit_date >= /*endOpenDate*/'20230816') " +							// 利用期限 期限が無期限か当日有効
			"AND (sctd.used_kbn = '" + HmConst.USED_KBN_UNUSED + "' " +
				"OR (sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +
					"AND date_trunc('day', sctd.used_date) > /*startOpenDate*/'20230816')) " +							// 利用済み区分：0(未利用)
			"AND (sct.cancel_date IS NULL OR date_trunc('day', sct.cancel_date) > /*startOpenDate*/'20230816') " +
			"AND (NOT sct.delete_flag OR (sct.delete_flag " +
				"AND date_trunc('day', COALESCE(sct.cancel_date, sct.upd_date)) > /*startOpenDate*/'20230816')) " +
		") " +
		", od AS ( " +
				"SELECT  " +
					"tgm.company_cd, tgm.office_cd, " +
					"cast(cast(/*startOpenDate*/'20230701' AS date) + (cast('1 days' AS INTERVAL) * days.days_count) AS date)AS open_date  " +
				"FROM days  " +
				"CROSS JOIN tenpo_group_mapping tgm " +
				"WHERE  " +
					"cast(/*startOpenDate*/'20230701' AS date) + (cast('1 days' AS INTERVAL) * days.days_count) <= cast(/*endOpenDate*/'20230815' AS date)  " +
					"AND tgm.company_cd = /*companyCd*/38 " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
		") " +
		"SELECT " +
			"sct_sales_total.company_cd, sct_sales_total.office_cd, sct_sales_total.ha_user_id,sct_sales_total.open_date AS ns_open_date,  " +
			"/*IF isZeinuki*/ " +
				"COALESCE(SUM(sale_proceeds), 0) - COALESCE(SUM(sct_sales_tax), 0) AS used_ticket_receivable " +
			"--ELSE " +
				"COALESCE(SUM(sale_proceeds), 0) AS used_ticket_receivable " +
			"/*END*/ " +
		"FROM ( " +
			"SELECT " +
				"sct_sales.company_cd, sct_sales.office_cd, sct_sales.ha_user_id,sct_sales.open_date, " +
				"COALESCE(sale_proceeds, 0) AS sale_proceeds, " +
				"COALESCE(CASE " +
					"WHEN sale_proceeds = 0 THEN 0 " +
					// 00-5066 下記と同様にインポートチケットの消費税を10%固定で計算するように修正しました。
					// https://grny.backlog.com/view/00-5175#comment-355219193
					"WHEN sct_sales_proceeds = 0 OR sct_sales_tax = 0 THEN TRUNC(sale_proceeds::decimal /11::decimal) " +
					"ELSE TRUNC(sct_sales_tax::decimal * (sale_proceeds::decimal / sct_sales_proceeds::decimal))END, 0) AS sct_sales_tax " +

			"FROM ( " +
				"SELECT " +
					"sctd.company_cd, sctd.office_cd, COALESCE(s2.ha_user_id, sctd.tantou_id) AS ha_user_id, od.open_date,  " +
					"COALESCE(SUM(sctd.sale_proceeds), 0) AS sale_proceeds, " +											//コースチケット残高
					"COALESCE(s2.sad_sale_proceeds ,0) AS sct_sales_proceeds, " +										//コースチケット売上
					"COALESCE(s2.consumption_tax, 0) AS sct_sales_tax " +												//コースチケット売上消費税
				"FROM sctd " +

				"LEFT JOIN sal s2 " +
				"ON sctd.company_cd = s2.company_cd " +
				"AND sctd.office_cd = s2.office_cd " +
				"AND sctd.term_id = s2.sal_term_id " +
				"AND sctd.sales_no = s2.sales_no " +
				"AND sctd.sales_details_no = s2.sales_details_no " +

				"INNER JOIN od " +
				"ON sctd.company_cd = od.company_cd  " +
				"AND sctd.office_cd = od.office_cd  " +

				"WHERE (sctd.used_kbn = '" + HmConst.USED_KBN_UNUSED + "' " +											// 利用済み区分：0(未利用)
					"OR (sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +
					"AND date_trunc('day', sctd.used_date) > date_trunc('day', CAST(od.open_date AS timestamp)) )) " +	// 利用済み区分：1(利用済み) かつ 利用日が指定日より後
				"AND (sctd.cancel_date IS NULL " +
					"OR date_trunc('day', sctd.cancel_date) > date_trunc('day', CAST(od.open_date AS timestamp))) " +
				"AND (NOT EXISTS ( " +
					"SELECT 1 FROM sales s " +
					"WHERE sctd.company_cd = s.company_cd " +
					"AND sctd.office_cd = s.sal_returned_office_cd " +
					"AND sctd.term_id = s.sal_returned_term_id " +
					"AND sctd.sales_no = s.sal_returned_resheet_no " +
					"AND s.sales_tickets_kbn = 2 " +																	//返品：2
					"AND s.company_cd = /*companyCd*/ " +
				") OR EXISTS ( " +
					"SELECT 1 FROM sales s " +
					"WHERE sctd.company_cd = s.company_cd " +
					"AND sctd.office_cd = s.sal_returned_office_cd " +
					"AND sctd.term_id = s.sal_returned_term_id " +
					"AND sctd.sales_no = s.sal_returned_resheet_no " +
					"AND s.sales_tickets_kbn = 2 " +																	//返品：2
					"AND s.company_cd = /*companyCd*/ " +
					"AND date_trunc('day', s.sal_returned_open_date) > date_trunc('day', CAST(od.open_date AS timestamp)) " +
				")) " +
				"AND (NOT sctd.delete_flag " +
					"OR (sctd.delete_flag " +
					"AND date_trunc('day', COALESCE(sctd.cancel_date, sctd.upd_date)) > date_trunc('day', CAST(od.open_date AS timestamp)))) " +
				"AND (COALESCE(s2.sal_open_date,sctd.reg_date) <= date_trunc('day', CAST(od.open_date AS timestamp))) " +
				"GROUP BY sctd.company_cd, sctd.office_cd, s2.ha_user_id, od.open_date, s2.sad_sale_proceeds, s2.consumption_tax, sctd.tantou_id " +
			") sct_sales  " +
		") sct_sales_total " +
		"GROUP BY sct_sales_total.company_cd, sct_sales_total.office_cd, sct_sales_total.ha_user_id,sct_sales_total.open_date "

	)
	@Arguments( { "companyCd","tenpoGroupNo","startOpenDate","endOpenDate","isZeinuki" })
	public List<NetSalesReportDto> selectStaffCouseRemainingDays( Integer companyCd, Integer tenpoGroupNo, String startOpenDate, String endOpenDate, boolean isZeinuki );

	/**
	 * 指定された店舗の日別 チャージチケット残高 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付(利用日)
	 * @return チャージチケット残高
	 */
	@Sql(
		//チャージチケット初回購入時のデータから
		"WITH a_table AS ( " +
		"SELECT  " +
			"sct.company_cd,  " +
			"sct.office_cd,  " +
			"his.sales_charge_tickets_no, " +
			"COALESCE(sct.total_available_price,0) - COALESCE(sct.total_used_price,0) AS available_price  " +
		"FROM  " +
			"sales_charge_tickets sct  " +
		"LEFT JOIN (  " +
			"SELECT   " +
				"company_cd   " +
				",sct_office_cd  " +
				",sct_term_id   " +
				",sales_charge_tickets_no   " +
				",sales_no   " +
				",sales_details_no   " +
				",to_date(to_char(charge_date, 'yyyymmdd'), 'yyyymmdd') as min_charge_date   " +
			"FROM sales_charge_tickets_history  " +
			"WHERE company_cd = /*companyCd*/  " +
			// 購入済みチケットから初回購入時のデータを取得する
				"AND (company_cd , sct_office_cd , sct_term_id , sales_charge_tickets_no , to_char(charge_date, 'yyyymmdd') || to_char(reg_date, 'yyyymmddhh24missms') ) IN (  " +
				"SELECT  " +
					"t1.company_cd,  " +
					"t1.sct_office_cd,    " +
					"t1.sct_term_id,  " +
					"t1.sales_charge_tickets_no,  " +
					"min(to_char(t1.charge_date, 'yyyymmdd') || to_char(t1.reg_date, 'yyyymmddhh24missms'))  " +
				"FROM sales_charge_tickets_history t1  " +
				"WHERE t1.company_cd = /*companyCd*/  " +
					"and t1.purchase_price >= 0  " +
					"and not exists (  " +
					"select 1 from sales where  " +
					"sales.company_cd = t1.company_cd  " +
					"and sales.sal_returned_office_cd = t1.office_cd  " +
					"and sales.sal_returned_term_id = t1.term_id  " +
					"and sales.sal_returned_resheet_no = t1.sales_no  " +
				") " +
			"GROUP BY t1.company_cd, t1.sct_office_cd, t1.sct_term_id, t1.sales_charge_tickets_no  " +
			")  " +
		") AS his  " +
		"ON (  " +
			"sct.company_cd = his.company_cd   " +
			"AND sct.office_cd = his.sct_office_cd   " +
			"AND sct.term_id = his.sct_term_id   " +
			"AND sct.sales_charge_tickets_no = his.sales_charge_tickets_no   " +
		")  " +
		" " +
		//販売担当者を参照するため売上明細をJOIN
		"LEFT JOIN sales_details as sad   " +
		"ON (  " +
			"sct.company_cd = sad.company_cd   " +
			"AND sct.office_cd = sad.office_cd   " +
			"AND sct.term_id  = sad.sad_term_id   " +
			"AND his.sales_no = sad.sales_no   " +
			"AND his.sales_details_no = sad.sales_details_no   " +
		")  " +
		"WHERE  " +
			"sct.company_cd = /*companyCd*/  " +
			"AND sct.office_cd = /*officeCd*/ " +
			"AND (sad.sales_goods_tantou_id = /*haUserId*/ OR sct.tantou_id = /*haUserId*/) " +
			"AND (limit_date IS NULL OR limit_date >= /*date*/) 	 " + // 利用期限 期限が無期限か指定日以降
			//削除フラグのみを見ると過去からも消えてしまうので解約日(nullのときは更新日時)が対象日付より後は含める。
			"AND (NOT sct.delete_flag  " +
			"OR (sct.delete_flag AND date_trunc('day',COALESCE(sct.cancel_date,COALESCE(sct.delete_date,sct.upd_date))) > date_trunc('day' ,CAST(/*date*/ AS timestamp))))  " +

		") " +
		// チャージチケット残高 = 現利用可能金額 - 追加チャージ金額 + 使用金額
		"SELECT  " +
		"(  " +
		// 現利用可能金額 = 利用可能金額累計 - 利用済み金額累計
			"SELECT  " +
			"COALESCE(SUM(a_table.available_price),0) AS available_price  " +
			"FROM  " +
			"a_table  " +
		") - (  " +
		// 追加チャージ金額 = 月末日付以降の利用可能金額 合計値
			"SELECT  " +
				"COALESCE(SUM(scth.available_price),0) AS charge_price  " +
			"FROM  " +
				"sales_charge_tickets_history scth  " +
			"INNER JOIN  " +
			"a_table " +
			"ON " +
				"scth.company_cd = a_table.company_cd  " +
				"AND scth.office_cd = a_table.office_cd  " +
				"AND scth.sales_charge_tickets_no = a_table.sales_charge_tickets_no  " +
			"WHERE  " +
				"scth.company_cd = /*companyCd*/  " +
				"AND scth.office_cd = /*officeCd*/  " +
				"AND date_trunc('day' ,scth.charge_date) > date_trunc('day' ,CAST(/*date*/ AS timestamp))  " +
				"AND scth.processed_flg = true  " +

		") + (  " +
		// 使用金額 = 月末日付以降の利用済み金額 合計値
			"SELECT  " +
				"COALESCE(SUM(sctuh.used_price),0) AS used_price  " +
			"FROM  " +
				"sales_charge_tickets_used_history sctuh  " +
			"INNER JOIN  " +
				"sales	sal  " +
				"ON sal.company_cd = sctuh.company_cd  " +
				"AND sal.office_cd = sctuh.office_cd  " +
				"AND sal.sal_term_id = sctuh.term_id  " +
				"AND sal.sales_no = sctuh.sales_no  " +
				"AND date_trunc('day' ,sal.sal_open_date) > date_trunc('day' ,CAST(/*date*/ AS timestamp)) " +
			"INNER JOIN  " +
				"a_table " +
			"ON " +
				"sctuh.company_cd = a_table.company_cd  " +
				"AND sctuh.office_cd = a_table.office_cd  " +
				"AND sctuh.sales_charge_tickets_no = a_table.sales_charge_tickets_no   " +
			"WHERE  " +
				"sctuh.company_cd = /*companyCd*/  " +
				"AND sctuh.office_cd = /*officeCd*/  " +
				"AND sctuh.processed_flg = true  " +
		") AS total_available_price "
	)
	@Arguments( { "companyCd", "officeCd", "date", "haUserId" })
	public Long selectStaffChargeRemainingDays( Integer companyCd, Integer officeCd, Timestamp date, String haUserId);

	/**
	 * 担当別売掛入金
	 */
	static final String TANTOU_HIRE_PURCHASE_SQL =
		"SELECT " +
			"hpt.company_cd, " +
			"hpt.office_cd, " +
			"hpt.ha_user_id, " +
			"hpt.receivable_date, " +
			"COALESCE(SUM(hpt.payment_receivable), 0) AS payment_receivable, " +
			"COALESCE(SUM(trunc(cast(hpt.payment_receivable as dec) * consumption_tax_rate / (100 + consumption_tax_rate))), 0) AS payment_receivable_tax " +
		"FROM " +
			"( " +
			"SELECT " +
				"hpd.company_cd, " +
				"hpd.office_cd, " +
				"sd.sales_goods_tantou_id AS ha_user_id, " +
				"hpd.receivable_date, " +
				"(COALESCE(hpd.receivable_cash, 0) + COALESCE(hpd.receivable_credit, 0) + " +
				"COALESCE(hpd.receivable_ticket, 0) + COALESCE(hpd.receivable_remittance, 0) + " +
				"COALESCE(hpd.receivable_transfer, 0) + COALESCE(hpd.receivable_change, 0) " +
				") AS payment_receivable, " +
				"COALESCE(st.consumption_tax_rate, 0) AS consumption_tax_rate " +
			"FROM " +
				"hire_purchase_details hpd " +
			"INNER JOIN hire_purchase hp " +
				"ON hpd.company_cd = hp.company_cd " +
				"AND hpd.office_cd = hp.office_cd " +
				"AND hpd.term_id = hp.term_id " +
				"AND hpd.sales_no = hp.sales_no " +
				"AND hpd.sales_details_no = hp.sales_details_no " +
			"INNER JOIN sales_details sd " +
				"ON hp.company_cd = sd.company_cd " +
				"AND hp.office_cd = sd.office_cd " +
				"AND hp.term_id = sd.sad_term_id " +
				"AND hp.sales_no = sd.sales_no " +
				"AND hp.sales_details_no = sd.sales_details_no " +
			"LEFT JOIN sales_details_tax st  " +
				"ON sd.company_cd = st.company_cd  " +
				"AND sd.office_cd = st.office_cd  " +
				"AND sd.sad_term_id = st.term_id  " +
				"AND sd.sales_no = st.sales_no  " +
				"AND sd.sales_details_no = st.sales_details_no " +
			"WHERE " +
				"hpd.company_cd = /*companyCd*/ " +
				"AND date_trunc('day', hpd.receivable_date) >= date_trunc('day',CAST(/*startOpenDate*/ AS timestamp)) " +
				"AND date_trunc('day', hpd.receivable_date) <= date_trunc('day', CAST(/*endOpenDate*/ AS timestamp)) " +
				//返品された場合は対象外にする
				"AND NOT EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"sales ret_sal " +
					"LEFT JOIN " +
						"sales_course_tickets course " +
					"ON " +
						"course.company_cd = /*companyCd*/ " +
						"AND ret_sal.company_cd = course.company_cd " +
						"AND ret_sal.office_cd = course.cancel_office_cd " +
						"AND ret_sal.sal_term_id = course.cancel_term_id " +
						"AND ret_sal.sales_no = course.cancel_sales_no " +
					"LEFT JOIN " +
						"sales_charge_tickets charge " +
					"ON " +
						"charge.company_cd = /*companyCd*/ " +
						"AND ret_sal.company_cd = charge.company_cd " +
						"AND ret_sal.office_cd = charge.cancel_office_cd " +
						"AND ret_sal.sal_term_id = charge.cancel_term_id " +
						"AND ret_sal.sales_no = charge.cancel_sales_no " +
					"WHERE " +
						"ret_sal.company_cd = /*companyCd*/ " +
						"AND hpd.company_cd = ret_sal.company_cd " +
						"AND hpd.office_cd = ret_sal.sal_returned_office_cd " +
						"AND hpd.term_id = ret_sal.sal_returned_term_id " +
						"AND hpd.sales_no = ret_sal.sal_returned_resheet_no " +
						"AND course.company_cd IS NULL " + //コースチケット解約は返品じゃない
						"AND charge.company_cd IS NULL " + //チャージチケット解約は返品じゃない
				") " +
				//コースチケット解約された場合は対象外にする
				"AND NOT EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"sales_course_tickets course " +
					"WHERE " +
						"course.company_cd = /*companyCd*/38 " +
						"AND COALESCE(course.cancel_sales_no, 0) > 0 " +
						"AND hpd.company_cd = course.company_cd " +
						"AND hpd.office_cd = course.office_cd " +
						"AND hpd.term_id = course.term_id " +
						"AND hpd.sales_no = course.sales_no " +
						"AND hpd.sales_details_no = course.sales_details_no " +
				") " +
				//チャージチケット解約された場合は対象外にする
				"AND NOT EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"sales_charge_tickets_history charge_history " +
					"INNER JOIN " +
						"sales_charge_tickets charge " +
					"ON " +
						"charge.company_cd = /*companyCd*/38 " +
						"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
						"AND charge_history.company_cd = charge.company_cd " +
						"AND charge_history.sct_office_cd = charge.office_cd " +
						"AND charge_history.sct_term_id = charge.term_id " +
						"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
					"WHERE " +
						"charge_history.company_cd = /*companyCd*/38 " +
						"AND hpd.company_cd = charge_history.company_cd " +
						"AND hpd.office_cd = charge_history.office_cd " +
						"AND hpd.term_id = charge_history.term_id " +
						"AND hpd.sales_no = charge_history.sales_no " +
						"AND hpd.sales_details_no = charge_history.sales_details_no " +
				") " +
			//インポート売掛金
			"UNION ALL " +
				"SELECT " +
					"hpid.company_cd, " +
					"hpid.office_cd, " +
					"hpi.sales_goods_tantou_id AS ha_user_id, " +
					"hpid.receivable_date, " +
					"(COALESCE(hpid.receivable_cash, 0) + COALESCE(hpid.receivable_credit, 0) + COALESCE(hpid.receivable_ticket, 0) + " +
					"COALESCE(hpid.receivable_remittance, 0) + COALESCE(hpid.receivable_transfer, 0) + COALESCE(hpid.receivable_change, 0)) " +
					"AS payment_receivable, " +
					"COALESCE(CASE WHEN gt.goods_tax_rate IS NULL THEN ctr.ctr_rate ELSE gt.goods_tax_rate END, 0) AS consumption_tax_rate " +
				"FROM " +
					"hire_purchase_import hpi " +
				"INNER JOIN " +
					"hire_purchase_import_details hpid " +
					"ON  hpi.company_cd = hpid.company_cd " +
					"AND hpi.office_cd = hpid.office_cd " +
					"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
				"INNER JOIN goods g ON " +
					"hpi.goods_id = g.gds_goods_id " +
				"LEFT JOIN goods_tax gt ON " +
					"g.gds_goods_tax_cd = gt.goods_tax_cd " +
					"AND g.company_cd = gt.company_cd " +
				"LEFT JOIN consumption_tax_rate ctr ON " +
					"hpi.company_cd = ctr.company_cd " +
					"AND hpid.receivable_date BETWEEN ctr.ctr_start_date AND ctr.ctr_end_date " +
				"WHERE " +
					"hpi.company_cd = /*companyCd*/ " +
					"AND date_trunc('day', hpid.receivable_date) >= date_trunc('day',CAST(/*startOpenDate*/ AS timestamp)) " +
					"AND date_trunc('day', hpid.receivable_date) <= date_trunc('day',CAST(/*endOpenDate*/ AS timestamp)) " +
			") hpt " +
			"GROUP BY hpt.company_cd, hpt.office_cd, hpt.ha_user_id, hpt.receivable_date "
			;

	/**
	 * 月会費利用額SQL
	 */
	static final String USED_SMMFT_TICKETS_SQL =
			"SELECT  " +
				"salkey.company_cd,  " +
				"salkey.office_cd,  " +
				"/*IF isTanten*/ " +
					"/*IF isDaily*/smmft_tickets.sal_open_date, " +
					"--ELSE " +
					"date_trunc('MONTH',smmft_tickets.sal_open_date) AS ns_open_date, /*END*/ " +
				"/*END*/ " +
				"coalesce(SUM(smmft_tickets.sale_proceeds), 0) as sale_proceeds " +
			"FROM  " +
			"(  " +
				"SELECT  " +
					"sal.company_cd,  " +
					"sal.office_cd,  " +
					"sal.sal_term_id,  " +
					"sal.sales_no  " +
				"FROM  " +
					"sales sal  " +
				"WHERE  " +
					"sal.company_cd = /*companyCd*/  " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +  // 返品伝票区分(購入データ) 返品は除く
					"AND exists (  " +
						"SELECT  " +
						"1  " +
						"FROM  " +
							"sales_monthly_membership_fee_tickets smmft  " +
						"INNER JOIN sales_monthly_membership_fee_goods smmfg  " +
							"ON smmfg.company_cd = smmft.company_cd  " +
							"AND smmfg.office_cd = smmft.office_cd  " +
							"AND smmfg.term_id = smmft.term_id  " +
							"AND smmfg.smmfg_no = smmft.smmfg_no  " +
						"WHERE  " +
							"smmft.company_cd = sal.company_cd  " +
							"AND smmft.used_office_cd = sal.office_cd  " +
							"AND smmft.used_term_id = sal.sal_term_id  " +
							"AND smmft.used_sales_no = sal.sales_no  " +
							"AND smmft.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
							"AND date_trunc('day', sal.sal_open_date) between date_trunc('day', CAST(/*startOpenDate*/ AS timestamp)) and date_trunc('day', CAST(/*endOpenDate*/ AS timestamp))  " +
					")  " +
			") salkey  " +
			"LEFT JOIN  " +
			"(  " +
				"SELECT  " +
					"sa.company_cd,  " +
					"sa.office_cd,  " +
					"sa.sal_term_id,  " +
					"sa.sales_no,  " +
					"sa.sal_open_date,  " +
					"SUM(smmft.working_mins) as working_mins,  " +
					"coalesce(SUM(smmft.sale_proceeds), 0) as sale_proceeds, " +
					"smmft.smmfg_no " +
				"FROM  " +
					"sales sa  " +
				"INNER JOIN sales_monthly_membership_fee_tickets smmft  " +
					"ON smmft.company_cd = sa.company_cd  " +
					"AND smmft.used_office_cd = sa.office_cd  " +
					"AND smmft.used_term_id = sa.sal_term_id  " +
					"AND smmft.used_sales_no = sa.sales_no  " +
					"AND smmft.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
				"INNER JOIN sales_monthly_membership_fee_goods smmfg  " +
					"ON smmfg.company_cd = smmft.company_cd  " +
					"AND smmfg.office_cd = smmft.office_cd  " +
					"AND smmfg.term_id = smmft.term_id  " +
					"AND smmfg.smmfg_no = smmft.smmfg_no  " +
				"WHERE  " +
					"sa.company_cd = /*companyCd*/ " +
					"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +  // 返品伝票区分(購入データ) 返品は除く
					"AND date_trunc('day', sa.sal_open_date) between date_trunc('day', CAST(/*startOpenDate*/ AS timestamp)) and date_trunc('day', CAST(/*endOpenDate*/ AS timestamp))  " +
				"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no, sa.sal_open_date, smmft.smmfg_no " +
			") smmft_tickets  " +
				"ON smmft_tickets.company_cd = salkey.company_cd  " +
				"AND smmft_tickets.office_cd = salkey.office_cd  " +
				"AND smmft_tickets.sal_term_id = salkey.sal_term_id  " +
				"AND smmft_tickets.sales_no = salkey.sales_no  " +
			"/*IF isTanten*/ " +
			"GROUP BY salkey.company_cd, salkey.office_cd, smmft_tickets.sal_open_date " +
			"--ELSE "+
			"GROUP BY salkey.company_cd, salkey.office_cd " +
			"/*END*/ "
			;

	/**
	 * 担当別月会費利用額SQL
	 */
	static final String TANTOU_USED_SMMFT_TICKETS_SQL =
		"SELECT  " +
			"salkey.company_cd,  " +
			"salkey.office_cd,  " +
			"/*IF isTanten*/ " +
				"/*IF isDaily*/smmft_tickets.sal_open_date, " +
				"--ELSE " +
				"date_trunc('MONTH',smmft_tickets.sal_open_date) AS ns_open_date, /*END*/ " +
			"/*END*/ " +
			"smmft_tickets.ha_user_id, " +
			"coalesce(SUM(smmft_tickets.sale_proceeds), 0) as sale_proceeds " +
		"FROM  " +
		"(  " +
			"SELECT  " +
				"sal.company_cd,  " +
				"sal.office_cd,  " +
				"sal.sal_term_id,  " +
				"sal.sales_no  " +
			"FROM  " +
				"sales sal  " +
			"WHERE  " +
				"sal.company_cd = /*companyCd*/  " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +  // 返品伝票区分(購入データ) 返品は除く
				"AND exists (  " +
					"SELECT  " +
					"1  " +
					"FROM  " +
						"sales_monthly_membership_fee_tickets smmft  " +
					"INNER JOIN sales_monthly_membership_fee_goods smmfg  " +
						"ON smmfg.company_cd = smmft.company_cd  " +
						"AND smmfg.office_cd = smmft.office_cd  " +
						"AND smmfg.term_id = smmft.term_id  " +
						"AND smmfg.smmfg_no = smmft.smmfg_no  " +
					"WHERE  " +
						"smmft.company_cd = sal.company_cd  " +
						"AND smmft.used_office_cd = sal.office_cd  " +
						"AND smmft.used_term_id = sal.sal_term_id  " +
						"AND smmft.used_sales_no = sal.sales_no  " +
						"AND smmft.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
						"AND date_trunc('day', sal.sal_open_date) between date_trunc('day', CAST(/*startOpenDate*/ AS timestamp)) and date_trunc('day', CAST(/*endOpenDate*/ AS timestamp))  " +
				")  " +
		") salkey  " +
		"LEFT JOIN  " +
		"(  " +
			"SELECT  " +
				"sa.company_cd,  " +
				"sa.office_cd,  " +
				"sa.sal_term_id,  " +
				"sa.sales_no,  " +
				"sa.sal_open_date,  " +
				"SUM(smmft.working_mins) as working_mins,  " +
				"coalesce(SUM(smmft.sale_proceeds), 0) as sale_proceeds, " +
				"smmft.smmfg_no, " +
				"smmft.smmft_no, " +
				"ss.ha_user_id " +
			"FROM  " +
				"sales sa  " +
			"INNER JOIN sales_monthly_membership_fee_tickets smmft  " +
				"ON smmft.company_cd = sa.company_cd  " +
				"AND smmft.used_office_cd = sa.office_cd  " +
				"AND smmft.used_term_id = sa.sal_term_id  " +
				"AND smmft.used_sales_no = sa.sales_no  " +
				"AND smmft.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
			"INNER JOIN sales_monthly_membership_fee_goods smmfg  " +
				"ON smmfg.company_cd = smmft.company_cd  " +
				"AND smmfg.office_cd = smmft.office_cd  " +
				"AND smmfg.term_id = smmft.term_id  " +
				"AND smmfg.smmfg_no = smmft.smmfg_no  " +
			"INNER JOIN sales_staff ss " +
				"ON smmft.company_cd = ss.company_cd " +
				"AND smmft.used_office_cd = ss.office_cd " +
				"AND smmft.used_term_id = ss.term_id " +
				"AND smmft.used_sales_no = ss.sales_no " +
				"AND smmft.smmft_no = ss.smmft_no " +
			"WHERE " +
				"sa.company_cd = /*companyCd*/  " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +  // 返品伝票区分(購入データ) 返品は除く
				"AND date_trunc('day', sa.sal_open_date) between date_trunc('day', CAST(/*startOpenDate*/ AS timestamp)) and date_trunc('day', CAST(/*endOpenDate*/ AS timestamp))  " +
			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no, sa.sal_open_date, smmft.smmfg_no, smmft.smmft_no, ss.ha_user_id " +
		") smmft_tickets  " +
			"ON smmft_tickets.company_cd = salkey.company_cd  " +
			"AND smmft_tickets.office_cd = salkey.office_cd  " +
			"AND smmft_tickets.sal_term_id = salkey.sal_term_id  " +
			"AND smmft_tickets.sales_no = salkey.sales_no  " +
		"/*IF isTanten*/ " +
		"GROUP BY salkey.company_cd, salkey.office_cd, smmft_tickets.ha_user_id, smmft_tickets.sal_open_date " +
		"--ELSE "+
		"GROUP BY salkey.company_cd, salkey.office_cd, smmft_tickets.ha_user_id " +
		"/*END*/ "
		;

	/**
	 * 店舗別解約料取得SQL
	 */
	static final String CANCELLATION_FEE_SALES_SQL =
			"SELECT " +
				"cancel_sal.company_cd, " +
				"cancel_sal.office_cd, " +
				"cancel_sal.sal_term_id, " +
				"cancel_sal.sales_no, " +
				"SUM(cancellation_fee_sal.sal_sale_proceeds) AS cancellation_fee, " +
				"SUM(cancellation_fee_sal.sal_consumption_tax) AS cancellation_fee_tax " +
			"FROM " +
				"sales cancel_sal " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"cancel_sal.company_cd = tgm.company_cd " +
				"AND cancel_sal.office_cd = tgm.office_cd " +
				"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"INNER JOIN " +
				"sales cancellation_fee_sal " +
			"ON " +
				"cancel_sal.company_cd = cancellation_fee_sal.company_cd " +
				"AND cancel_sal.office_cd = cancellation_fee_sal.office_cd " +
				"AND cancel_sal.sal_term_id = cancellation_fee_sal.sal_term_id " +
				"AND cancel_sal.sal_group_no = cancellation_fee_sal.sal_group_no " +
				"AND NOT ( " +
					"cancel_sal.company_cd = cancellation_fee_sal.company_cd " +
					"AND cancel_sal.office_cd = cancellation_fee_sal.office_cd " +
					"AND cancel_sal.sal_term_id = cancellation_fee_sal.sal_term_id " +
					"AND cancel_sal.sales_no = cancellation_fee_sal.sales_no " +
				") " +
			"WHERE " +
				"cancel_sal.company_cd = /*companyCd*/ " +
				"AND cancel_sal.sal_open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
			"GROUP BY " +
				"cancel_sal.company_cd, " +
				"cancel_sal.office_cd, " +
				"cancel_sal.sal_term_id, " +
				"cancel_sal.sales_no ";

	/**
	 * 担当別解約料取得SQL
	 */
	static final String TANTOU_CANCELLATION_FEE_SALES_SQL =
			"SELECT " +
				"cancel_sal.company_cd, " +
				"cancel_sal.office_cd, " +
				"cancel_sal.sal_term_id, " +
				"cancel_sal.sales_no, " +
				"cancellation_fee_ss.ha_user_id, " +
				"SUM(cancellation_fee_ss.sale_proceeds) AS cancellation_fee, " +
				"SUM(cancellation_fee_sst.consumption_tax) AS cancellation_fee_tax " +
			"FROM " +
				"sales cancel_sal " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"cancel_sal.company_cd = tgm.company_cd " +
				"AND cancel_sal.office_cd = tgm.office_cd " +
				"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"INNER JOIN " +
				"sales cancellation_fee_sal " +
			"ON " +
				"cancel_sal.company_cd = cancellation_fee_sal.company_cd " +
				"AND cancel_sal.office_cd = cancellation_fee_sal.office_cd " +
				"AND cancel_sal.sal_term_id = cancellation_fee_sal.sal_term_id " +
				"AND cancel_sal.sal_group_no = cancellation_fee_sal.sal_group_no " +
				"AND NOT ( " +
					"cancel_sal.company_cd = cancellation_fee_sal.company_cd " +
					"AND cancel_sal.office_cd = cancellation_fee_sal.office_cd " +
					"AND cancel_sal.sal_term_id = cancellation_fee_sal.sal_term_id " +
					"AND cancel_sal.sales_no = cancellation_fee_sal.sales_no " +
				") " +
			"INNER JOIN " +
				"sales_staff cancellation_fee_ss " +
			"ON " +
				"cancellation_fee_sal.company_cd = cancellation_fee_ss.company_cd " +
				"AND cancellation_fee_sal.office_cd = cancellation_fee_ss.office_cd " +
				"AND cancellation_fee_sal.sal_term_id = cancellation_fee_ss.term_id " +
				"AND cancellation_fee_sal.sales_no = cancellation_fee_ss.sales_no " +
			"LEFT JOIN " +
				"sales_staff_tax cancellation_fee_sst " +
			"ON " +
				"cancellation_fee_ss.company_cd = cancellation_fee_sst.company_cd " +
				"AND cancellation_fee_ss.office_cd = cancellation_fee_sst.office_cd " +
				"AND cancellation_fee_ss.term_id = cancellation_fee_sst.term_id " +
				"AND cancellation_fee_ss.sales_staff_no = cancellation_fee_sst.sales_staff_no " +
				"AND cancellation_fee_ss.regist_kbn = cancellation_fee_sst.regist_kbn " +
			"WHERE " +
				"cancel_sal.company_cd = /*companyCd*/ " +
				"AND cancel_sal.sal_open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
			"GROUP BY " +
				"cancel_sal.company_cd, " +
				"cancel_sal.office_cd, " +
				"cancel_sal.sal_term_id, " +
				"cancel_sal.sales_no, " +
				"cancellation_fee_ss.ha_user_id ";

	/**
	 * 担当別コースチケット利用SQL
	 */
	static final String TANTOU_USED_COUSE_TICKETS_SQL =
			"SELECT uct.company_cd, uct.office_cd, uct.ha_user_id, " +
				"SUM(uct.course_sale_proceeds) AS course_sale_proceeds, " +
				"SUM(uct.used_tickets_count) AS used_tickets_count, " +
				"/*IF isTanten*/ " +
					"/*IF isDaily*/uct.open_date, " +
					"--ELSE " +
						"uct.ns_open_date, /*END*/ " +
				"/*END*/ " +
				"COALESCE(SUM(CASE " +
					"WHEN uct.course_sale_proceeds = 0 THEN 0 " +
					// 00-5175 コメントに作田さん検討の上、インポートチケットの消費税を10%固定で計算するように修正しました。
					// https://grny.backlog.com/view/00-5175#comment-355219193
					"WHEN uct.sct_sales_proceeds = 0 OR uct.sct_sales_tax = 0 THEN TRUNC(uct.course_sale_proceeds::decimal /11::decimal) " +
					"ELSE TRUNC(uct.sct_sales_tax::decimal * (uct.course_sale_proceeds::decimal / uct.sct_sales_proceeds::decimal)) END), 0) AS sct_sales_tax " +
			"FROM (  "+
				"SELECT " +
					"ss.company_cd, ss.office_cd, ss.ha_user_id, " +
					"/*IF isTanten*/ " +
						"/*IF isDaily*/sctd.used_date AS open_date, " +
						"--ELSE " +
						"date_trunc('MONTH',sctd.used_date) AS ns_open_date, /*END*/ " +
					"/*END*/ " +
					"COALESCE(sd.sad_sale_proceeds ,0) AS sct_sales_proceeds, " +		//コースチケット売上
					"COALESCE(sdt.consumption_tax, 0) AS sct_sales_tax, " +				//コースチケット売上消費税
					"COALESCE(SUM(ss.sale_proceeds), 0) AS course_sale_proceeds, " +	//コースチケット利用額
					"COUNT(1) AS used_tickets_count " +									//コースチケット利用回数
				"FROM sales_course_tickets_details sctd " +
				"INNER JOIN sales_course_tickets sct " +
					"ON sct.company_cd = /*companyCd*/ " +
					"AND sct.company_cd = sctd.company_cd " +
					"AND sct.office_cd = sctd.office_cd " +
					"AND sct.term_id = sctd.term_id " +
					"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +
					"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " + 											//使用済み
				"LEFT JOIN sales_details sd " +
					"ON sct.company_cd = sd.company_cd " +
					"AND sct.office_cd = sd.office_cd " +
					"AND sct.term_id = sd.sad_term_id " +
					"AND sct.sales_no = sd.sales_no " +
					"AND sct.sales_details_no = sd.sales_details_no " +
					"AND sd.sad_sales_kbn = '1' " +																		//売上区分：1(技術)
					"AND sd.sad_ticket_kbn <> '0' " +																	//販売時チケット区分：0(チケット以外)
				"LEFT JOIN sales_details_tax sdt " +
					"ON sd.company_cd = sdt.company_cd " +
					"AND sd.office_cd = sdt.office_cd " +
					"AND sd.sad_term_id = sdt.term_id " +
					"AND sd.sales_no = sdt.sales_no " +
					"AND sd.sales_details_no = sdt.sales_details_no " +
				"INNER JOIN sales_staff ss " +
					"ON ss.company_cd = sctd.company_cd " +
					"AND ss.office_cd = sctd.used_office_cd " +
					"AND ss.term_id = sctd.used_term_id " +
					"AND ss.sales_no = sctd.used_sales_no " +
					"AND ss.sales_course_tickets_no = sctd.sales_course_tickets_no " +
					"AND ss.sales_round_no = sctd.sales_round_no " +
				"WHERE " +
					"sctd.company_cd = /*companyCd*/ " +
					"AND ss.sales_details_no IS NULL " +
					"AND ss.allotment_rate <> 0  " + // 配分率
					"AND date_trunc('day', sctd.used_date) >= date_trunc('day', CAST(/*startOpenDate*/ AS timestamp)) " +
					"AND date_trunc('day', sctd.used_date) <= date_trunc('day', CAST(/*endOpenDate*/ AS timestamp)) " +
					"/*IF isTanten*/ " +
						"/*IF isDaily*/GROUP BY ss.company_cd, ss.office_cd, ss.ha_user_id, sctd.used_date, sdt.consumption_tax, sd.sad_sale_proceeds  " +
						"--ELSE " +
						"GROUP BY ss.company_cd, ss.office_cd, ss.ha_user_id, date_trunc('MONTH',sctd.used_date), sdt.consumption_tax, sd.sad_sale_proceeds  /*END*/ " +
					"--ELSE " +
						"GROUP BY ss.company_cd, ss.office_cd, ss.ha_user_id, sdt.consumption_tax, sd.sad_sale_proceeds " +
					"/*END*/ " +
			") uct "+
			"/*IF isTanten*/ " +
				"/*IF isDaily*/GROUP BY uct.company_cd, uct.office_cd, uct.ha_user_id, uct.open_date  " +
				"--ELSE "+
				"GROUP BY uct.company_cd, uct.office_cd, ha_user_id, uct.ns_open_date  /*END*/ " +
			"--ELSE "+
			"GROUP BY uct.company_cd, uct.office_cd, uct.ha_user_id " +
			"/*END*/"
			;
}
