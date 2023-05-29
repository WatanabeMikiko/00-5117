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
		"SELECT  " +
			"sdst.company_cd, " +
			"sdst.office_cd, " +
			"/*IF isTanten*/ cast(sdst.open_date AS date) AS ns_open_date, /*END*/" +
			"/*IF isZeinuki*/ " +
			"  COALESCE(sdst.nominate_tech_sales - sdst.nominate_tech_sales_tax, 0) AS nominate_tech_sales, " +
			"  COALESCE(sdst.free_tech_sales - sdst.free_tech_sales_tax, 0) AS free_tech_sales, " +
			"  COALESCE(sdst.payment_receivable - sdst.payment_receivable_tax, 0) AS payment_receivable, " +
			"  COALESCE((sdst.nominate_tech_sales - sdst.nominate_tech_sales_tax) + (sdst.free_tech_sales - sdst.free_tech_sales_tax) , 0) AS tech_sales, " +
			"  COALESCE(c_course.cansel_ticket_sales - c_course.cansel_consumption_tax, 0) + COALESCE(c_charge.cansel_ticket_sales - c_charge.cansel_consumption_tax, 0) AS cansel_tickets_sales, " +
			"  COALESCE(sdst.ticket_sales - sdst.ticket_sales_tax, 0) AS ticket_sales, " +
			"--ELSE " +
			"  COALESCE(sdst.nominate_tech_sales, 0) AS nominate_tech_sales, " +
			"  COALESCE(sdst.free_tech_sales, 0) AS free_tech_sales, " +
			"  COALESCE(sdst.payment_receivable, 0) AS payment_receivable, " +
			"  COALESCE(sdst.nominate_tech_sales + sdst.free_tech_sales, 0) AS tech_sales, " +
			"  COALESCE(c_course.cansel_ticket_sales, 0) + COALESCE(c_charge.cansel_ticket_sales , 0) AS cansel_tickets_sales, " +
			"  COALESCE(sdst.ticket_sales, 0) AS ticket_sales, " +
			"/*END*/ " +
			"COALESCE(used_course.sale_proceeds, 0) + COALESCE(used_charge.used_price, 0) AS used_ticket_price_total, " +
			"sdst.before_receivable, " +
			"COALESCE(of.of_s_name, of.of_name) AS of_name_disp " +

		"FROM ( " +
			"SELECT  " +
			  "sds.company_cd, " +
			  "sds.office_cd, " +
			  "/*IF isTanten*/ sds.open_date, /*END*/ " +
			  "COALESCE(SUM(sds.consumption_tax),0) AS consumption_tax, " +
			  "COALESCE(SUM(sds.nominate_tech_sales),0) AS nominate_tech_sales, " +
			  "COALESCE(SUM(sds.free_tech_sales),0) AS free_tech_sales, " +
			  "COALESCE(SUM(sds.nominate_tech_sales_tax),0) AS nominate_tech_sales_tax, " +
			  "COALESCE(SUM(sds.free_tech_sales_tax),0) AS free_tech_sales_tax, " +
			  "COALESCE(SUM(sds.payment_receivable),0) AS payment_receivable, " +
			  "COALESCE(SUM(sds.payment_receivable_tax),0) AS payment_receivable_tax, " +
			  "COALESCE(SUM(sds.before_receivable),0) AS before_receivable, " +
			  "COALESCE(SUM(sds.ticket_sales),0) AS ticket_sales, " +
			  "COALESCE(SUM(sds.ticket_sales_tax),0) AS ticket_sales_tax " +
			"FROM  " +
			  "sales_daily_summary sds " +
			"INNER JOIN  " +
			  "tenpo_group_mapping tgm " +
			"ON " +
			  "sds.company_cd = tgm.company_cd " +
			  "AND sds.office_cd = tgm.office_cd " +
			"WHERE " +
			  "sds.company_cd = /*companyCd*/  " +
			  "AND sds.open_date BETWEEN /*startOpenDate*/  AND /*endOpenDate*/ " +
			  "AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"/*IF isTanten*/ " +
			"GROUP BY sds.company_cd, sds.office_cd, sds.open_date " +
			"--ELSE "+
			"GROUP BY sds.company_cd, sds.office_cd " +
			"/*END*/ " +
		") sdst " +

		"INNER JOIN office of " +
		"ON " +
		"sdst.company_cd = of.company_cd " +
		"AND sdst.office_cd = of.office_cd " +
		//解約コースチケット金額
		"LEFT JOIN ( " +
			"SELECT  " +
			"sct.company_cd,  " +
			"sct.cancel_office_cd, " +
			"/*IF isTanten*/s.sal_open_date, /*END*/ " +
			"COALESCE(-SUM(s.sal_consumption_tax), 0) AS cansel_consumption_tax, " +
			"COALESCE(-SUM(s.sal_sale_proceeds), 0) AS cansel_ticket_sales " +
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
			"COALESCE(-SUM(s.sal_consumption_tax), 0) AS cansel_consumption_tax, " +
			"COALESCE(-SUM(s.sal_sale_proceeds), 0) AS cansel_ticket_sales " +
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
				"sctd.company_cd, " +
				"sctd.used_office_cd, " +
				"/*IF isTanten*/sctd.used_date, /*END*/ " +
				"COALESCE (SUM (sctd.sale_proceeds) ,0) AS sale_proceeds " +
			"FROM " +
				"sales_course_tickets_details sctd " +
			"INNER JOIN " +
				"sales sal " +
				"ON sal.company_cd = /*companyCd*/ " +
				"AND sal.company_cd = sctd.company_cd " +
				"AND sal.office_cd = sctd.used_office_cd " +
				"AND sal.sal_term_id = sctd.used_term_id " +
				"AND sal.sales_no = sctd.used_sales_no " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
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
			"GROUP BY sctd.company_cd,sctd.used_office_cd, sctd.used_date " +
			"--ELSE "+
			"GROUP BY sctd.company_cd,sctd.used_office_cd " +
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
		  "/*IF isTanten*/AND sdst.open_date = used_charge.sal_open_date " +
		  "ORDER BY ns_open_date ASC /*END*/ "
		)
	@Arguments( { "companyCd","tenpoGroupNo","startOpenDate","endOpenDate", "isZeinuki", "isTanten"})
	public List<NetSalesReportDto> selectDailyNetSalesTenpoNo(Integer companyCd, Integer tenpoGroupNo, String startOpenDate, String endOpenDate, boolean isZeinuki, boolean isTanten);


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
		"SELECT  " +
			"sdst.company_cd, " +
			"sdst.office_cd, " +
			"/*IF isTanten*/ cast(sdst.ns_open_date as date) AS ns_open_date, /*END*/" +
			"/*IF isZeinuki*/ " +
			"  COALESCE(sdst.nominate_tech_sales - sdst.nominate_tech_sales_tax, 0) AS nominate_tech_sales, " +
			"  COALESCE(sdst.free_tech_sales - sdst.free_tech_sales_tax, 0) AS free_tech_sales, " +
			"  COALESCE(sdst.payment_receivable - sdst.payment_receivable_tax, 0) AS payment_receivable, " +
			"  COALESCE((sdst.nominate_tech_sales - sdst.nominate_tech_sales_tax) + (sdst.free_tech_sales - sdst.free_tech_sales_tax) , 0) AS tech_sales, " +
			"  COALESCE(c_course.cansel_ticket_sales - c_course.cansel_consumption_tax, 0) + COALESCE(c_charge.cansel_ticket_sales - c_charge.cansel_consumption_tax, 0) AS cansel_tickets_sales, " +
			"  COALESCE(sdst.ticket_sales - sdst.ticket_sales_tax, 0) AS ticket_sales, " +
			"--ELSE " +
			"  COALESCE(sdst.nominate_tech_sales, 0) AS nominate_tech_sales, " +
			"  COALESCE(sdst.free_tech_sales, 0) AS free_tech_sales, " +
			"  COALESCE(sdst.payment_receivable, 0) AS payment_receivable, " +
			"  COALESCE(sdst.nominate_tech_sales + sdst.free_tech_sales, 0) AS tech_sales, " +
			"  COALESCE(c_course.cansel_ticket_sales, 0) + COALESCE(c_charge.cansel_ticket_sales , 0) AS cansel_tickets_sales, " +
			"  COALESCE(sdst.ticket_sales, 0) AS ticket_sales, " +
			"/*END*/ " +
			"COALESCE(used_course.sale_proceeds, 0) + COALESCE(used_charge.used_price, 0) AS used_ticket_price_total, " +
			"sdst.before_receivable, " +
			"COALESCE(of.of_s_name, of.of_name) AS of_name_disp " +

		"FROM ( " +
			"SELECT  " +
			  "sds.company_cd, " +
			  "sds.office_cd, " +
			  "/*IF isTanten*/ date_trunc('MONTH',cast(sds.open_date as timestamp)) AS ns_open_date, /*END*/ " +
			  "COALESCE(SUM(sds.total_sales),0) AS total_sales, " +
			  "COALESCE(SUM(sds.nominate_tech_sales),0) AS nominate_tech_sales, " +
			  "COALESCE(SUM(sds.free_tech_sales),0) AS free_tech_sales, " +
			  "COALESCE(SUM(sds.nominate_tech_sales_tax),0) AS nominate_tech_sales_tax, " +
			  "COALESCE(SUM(sds.free_tech_sales_tax),0) AS free_tech_sales_tax, " +
			  "COALESCE(SUM(sds.payment_receivable),0) AS payment_receivable, " +
			  "COALESCE(SUM(sds.payment_receivable_tax),0) AS payment_receivable_tax, " +
			  "COALESCE(SUM(sds.before_receivable),0) AS before_receivable, " +
			  "COALESCE(SUM(sds.ticket_sales),0) AS ticket_sales, " +
			  "COALESCE(SUM(sds.ticket_sales_tax),0) AS ticket_sales_tax " +
			"FROM  " +
			  "sales_daily_summary sds " +
			"INNER JOIN  " +
			  "tenpo_group_mapping tgm " +
			"ON " +
			  "sds.company_cd = tgm.company_cd " +
			  "AND sds.office_cd = tgm.office_cd " +
			"WHERE " +
			  "sds.company_cd = /*companyCd*/  " +
			  "AND sds.open_date BETWEEN /*startOpenDate*/  AND /*endOpenDate*/ " +
			  "AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"/*IF isTanten*/ " +
			"GROUP BY sds.company_cd, sds.office_cd, date_trunc('MONTH',cast(sds.open_date as timestamp)) " +
			"--ELSE "+
			"GROUP BY sds.company_cd, sds.office_cd " +
			"/*END*/ " +
		") sdst " +

		"INNER JOIN office of " +
		"ON " +
		"sdst.company_cd = of.company_cd " +
		"AND sdst.office_cd = of.office_cd " +
		//解約コースチケット金額
		"LEFT JOIN ( " +
			"SELECT  " +
			"sct.company_cd,  " +
			"sct.cancel_office_cd, " +
			"/*IF isTanten*/date_trunc('MONTH',s.sal_open_date) AS ns_open_date, /*END*/ " +
			"COALESCE(-SUM(s.sal_consumption_tax), 0) AS cansel_consumption_tax, " +
			"COALESCE(-SUM(s.sal_sale_proceeds), 0) AS cansel_ticket_sales " +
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
			"COALESCE(-SUM(s.sal_consumption_tax), 0) AS cansel_consumption_tax, " +
			"COALESCE(-SUM(s.sal_sale_proceeds), 0) AS cansel_ticket_sales " +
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
				"sctd.company_cd, " +
				"sctd.used_office_cd, " +
				"/*IF isTanten*/date_trunc('MONTH',sctd.used_date) AS ns_open_date, /*END*/ " +
				"COALESCE (SUM (sctd.sale_proceeds) ,0) AS sale_proceeds " +
			"FROM " +
				"sales_course_tickets_details sctd " +
			"INNER JOIN " +
				"sales sal " +
				"ON sal.company_cd = /*companyCd*/ " +
				"AND sal.company_cd = sctd.company_cd " +
				"AND sal.office_cd = sctd.used_office_cd " +
				"AND sal.sal_term_id = sctd.used_term_id " +
				"AND sal.sales_no = sctd.used_sales_no " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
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
			"GROUP BY sctd.company_cd,sctd.used_office_cd, date_trunc('MONTH',sctd.used_date) " +
			"--ELSE "+
			"GROUP BY sctd.company_cd,sctd.used_office_cd " +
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
		  "/*IF isTanten*/AND sdst.ns_open_date = used_charge.ns_open_date " +
		  "ORDER BY ns_open_date ASC /*END*/ "
		)
	@Arguments( { "companyCd","tenpoGroupNo","startOpenDate","endOpenDate", "isZeinuki", "isTanten"})
	public List<NetSalesReportDto> selectMonthlyNetSalesTenpoNo(Integer companyCd, Integer tenpoGroupNo, String startOpenDate, String endOpenDate, boolean isZeinuki, boolean isTanten);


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
		"SELECT  " +
			"sdst.company_cd, " +
			"sdst.office_cd, " +
			"sdst.ha_user_id, " +
			"/*IF isTanten*/ cast(sdst.open_date AS date) AS ns_open_date, /*END*/" +
			"/*IF isZeinuki*/ " +
			"  COALESCE(sdst.nominate_tech_sales - sdst.nominate_tech_sales_tax, 0) AS nominate_tech_sales, " +
			"  COALESCE(sdst.free_tech_sales - sdst.free_tech_sales_tax, 0) AS free_tech_sales, " +
			"  COALESCE(hp.payment_receivable - hp.payment_receivable_tax, 0) AS payment_receivable, " +
			"  COALESCE((sdst.nominate_tech_sales - sdst.nominate_tech_sales_tax) + (sdst.free_tech_sales - sdst.free_tech_sales_tax) , 0) AS tech_sales, " +
			"  COALESCE(c_course.cansel_ticket_sales - c_course.cansel_consumption_tax, 0) + COALESCE(c_charge.cansel_ticket_sales - c_charge.cansel_consumption_tax, 0) AS cansel_tickets_sales, " +
			"  COALESCE(sdst.ticket_sales - sdst.ticket_sales_tax, 0) AS ticket_sales, " +
			"--ELSE " +
			"  COALESCE(sdst.nominate_tech_sales, 0) AS nominate_tech_sales, " +
			"  COALESCE(sdst.free_tech_sales, 0) AS free_tech_sales, " +
			"  COALESCE(hp.payment_receivable, 0) AS payment_receivable, " +
			"  COALESCE(sdst.nominate_tech_sales + sdst.free_tech_sales, 0) AS tech_sales, " +
			"  COALESCE(c_course.cansel_ticket_sales, 0) + COALESCE(c_charge.cansel_ticket_sales , 0) AS cansel_tickets_sales, " +
			"  COALESCE(sdst.ticket_sales, 0) AS ticket_sales, " +
			"/*END*/ " +
			"COALESCE(sdst.charge_tickets_used, 0) + COALESCE(sdst.course_tickets_used, 0) AS used_ticket_price_total, " +
			"sdst.before_receivable, " +
			"sdst.sales_visitor_count, " +
			"COALESCE(of.of_s_name, of.of_name) AS of_name_disp, " +
			"sdst.ha_user_id, " +
			"huop.ha_user_name " +

		"FROM ( " +
			"SELECT  " +
			  "sds.company_cd, " +
			  "sds.office_cd, " +
			  "sds.ha_user_id, " +
			  "/*IF isTanten*/ sds.open_date, /*END*/ " +
			  "COALESCE(SUM(sds.nominate_tech_sales),0) AS nominate_tech_sales, " +
			  "COALESCE(SUM(sds.free_tech_sales),0) AS free_tech_sales, " +
			  "COALESCE(SUM(sds.nominate_tech_sales_tax),0) AS nominate_tech_sales_tax, " +
			  "COALESCE(SUM(sds.free_tech_sales_tax),0) AS free_tech_sales_tax, " +
			  "COALESCE(SUM(sds.receivable),0) AS before_receivable, " +
			  "COALESCE(SUM(sds.ticket_sales),0) AS ticket_sales, " +
			  "COALESCE(SUM(sds.ticket_sales_tax),0) AS ticket_sales_tax, " +
			  "COALESCE(SUM(sds.charge_tickets_used),0) AS charge_tickets_used, " +
			  "COALESCE(SUM(sds.course_tickets_used),0) AS course_tickets_used, " +
			  "COALESCE(SUM(sds.sales_visitor_count),0) AS sales_visitor_count  "+
			"FROM  " +
			  "sales_staff_daily_summary sds " +
			"INNER JOIN  " +
			  "tenpo_group_mapping tgm " +
			"ON " +
			  "sds.company_cd = tgm.company_cd " +
			  "AND sds.office_cd = tgm.office_cd " +
			"WHERE " +
			  "sds.company_cd = /*companyCd*/  " +
			  "AND sds.open_date BETWEEN /*startOpenDate*/  AND /*endOpenDate*/ " +
			  "AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"/*IF isTanten*/ " +
			"GROUP BY sds.company_cd, sds.office_cd, sds.ha_user_id, sds.open_date " +
			"--ELSE "+
			"GROUP BY sds.company_cd, sds.office_cd, sds.ha_user_id " +
			"/*END*/ " +
		") sdst " +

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
			"COALESCE(-SUM(sst.consumption_tax), 0) AS cansel_consumption_tax, " +
			"COALESCE(-SUM(ss.sale_proceeds), 0) AS cansel_ticket_sales " +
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
			"COALESCE(-SUM(sst.consumption_tax), 0) AS cansel_consumption_tax, " +
			"COALESCE(-SUM(ss.sale_proceeds), 0) AS cansel_ticket_sales " +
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
		  "/*IF isTanten*/AND sdst.open_date = c_charge.sal_open_date  " +
		  "ORDER BY ns_open_date ASC /*END*/ "
		)
	@Arguments( { "companyCd","tenpoGroupNo","startOpenDate","endOpenDate", "isZeinuki", "isTanten"})
	public List<NetSalesReportDto> selectDailyNetSalesTantouTenpoNo(Integer companyCd, Integer tenpoGroupNo, String startOpenDate, String endOpenDate, boolean isZeinuki, boolean isTanten);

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
		"SELECT  " +
			"sdst.company_cd, " +
			"sdst.office_cd, " +
			"sdst.ha_user_id, " +
			"/*IF isTanten*/ cast(sdst.ns_open_date as date) AS ns_open_date, /*END*/" +
			"/*IF isZeinuki*/ " +
			"  COALESCE(sdst.nominate_tech_sales - sdst.nominate_tech_sales_tax, 0) AS nominate_tech_sales, " +
			"  COALESCE(sdst.free_tech_sales - sdst.free_tech_sales_tax, 0) AS free_tech_sales, " +
			"  COALESCE(hp.payment_receivable - hp.payment_receivable_tax, 0) AS payment_receivable, " +
			"  COALESCE((sdst.nominate_tech_sales - sdst.nominate_tech_sales_tax) + (sdst.free_tech_sales - sdst.free_tech_sales_tax) , 0) AS tech_sales, " +
			"  COALESCE(c_course.cansel_ticket_sales - c_course.cansel_consumption_tax, 0) + COALESCE(c_charge.cansel_ticket_sales - c_charge.cansel_consumption_tax, 0) AS cansel_tickets_sales, " +
			"  COALESCE(sdst.ticket_sales - sdst.ticket_sales_tax, 0) AS ticket_sales, " +
			"--ELSE " +
			"  COALESCE(sdst.nominate_tech_sales, 0) AS nominate_tech_sales, " +
			"  COALESCE(sdst.free_tech_sales, 0) AS free_tech_sales, " +
			"  COALESCE(hp.payment_receivable, 0) AS payment_receivable, " +
			"  COALESCE(sdst.nominate_tech_sales + sdst.free_tech_sales, 0) AS tech_sales, " +
			"  COALESCE(c_course.cansel_ticket_sales, 0) + COALESCE(c_charge.cansel_ticket_sales , 0) AS cansel_tickets_sales, " +
			"  COALESCE(sdst.ticket_sales, 0) AS ticket_sales, " +
			"/*END*/ " +
			"COALESCE(sdst.charge_tickets_used, 0) + COALESCE(sdst.course_tickets_used, 0) AS used_ticket_price_total, " +
			"sdst.before_receivable, " +
			"sdst.sales_visitor_count, " +
			"COALESCE(of.of_s_name, of.of_name) AS of_name_disp, " +
			"sdst.ha_user_id, " +
			"huop.ha_user_name " +

		"FROM ( " +
			"SELECT  " +
			  "sds.company_cd, " +
			  "sds.office_cd, " +
			  "sds.ha_user_id, " +
			  "/*IF isTanten*/ date_trunc('MONTH',cast(sds.open_date as timestamp)) AS ns_open_date, /*END*/ " +
			  "COALESCE(SUM(sds.nominate_tech_sales),0) AS nominate_tech_sales, " +
			  "COALESCE(SUM(sds.free_tech_sales),0) AS free_tech_sales, " +
			  "COALESCE(SUM(sds.nominate_tech_sales_tax),0) AS nominate_tech_sales_tax, " +
			  "COALESCE(SUM(sds.free_tech_sales_tax),0) AS free_tech_sales_tax, " +
			  "COALESCE(SUM(sds.receivable),0) AS before_receivable, " +
			  "COALESCE(SUM(sds.ticket_sales),0) AS ticket_sales, " +
			  "COALESCE(SUM(sds.ticket_sales_tax),0) AS ticket_sales_tax, " +
			  "COALESCE(SUM(sds.charge_tickets_used),0) AS charge_tickets_used, " +
			  "COALESCE(SUM(sds.course_tickets_used),0) AS course_tickets_used, " +
			  "COALESCE(SUM(sds.sales_visitor_count),0) AS sales_visitor_count  "+
			"FROM  " +
			  "sales_staff_daily_summary sds " +
			"INNER JOIN  " +
			  "tenpo_group_mapping tgm " +
			"ON " +
			  "sds.company_cd = tgm.company_cd " +
			  "AND sds.office_cd = tgm.office_cd " +
			"WHERE " +
			  "sds.company_cd = /*companyCd*/  " +
			  "AND sds.open_date BETWEEN /*startOpenDate*/  AND /*endOpenDate*/ " +
			  "AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"/*IF isTanten*/ " +
			"GROUP BY sds.company_cd, sds.office_cd, sds.ha_user_id, date_trunc('MONTH',cast(sds.open_date as timestamp)) " +
			"--ELSE "+
			"GROUP BY sds.company_cd, sds.office_cd, sds.ha_user_id " +
			"/*END*/ " +
		") sdst " +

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
			"COALESCE(-SUM(sst.consumption_tax), 0) AS cansel_consumption_tax, " +
			"COALESCE(-SUM(ss.sale_proceeds), 0) AS cansel_ticket_sales " +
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
			"COALESCE(-SUM(sst.consumption_tax), 0) AS cansel_consumption_tax, " +
			"COALESCE(-SUM(ss.sale_proceeds), 0) AS cansel_ticket_sales " +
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
		  "/*IF isTanten*/AND sdst.ns_open_date = c_charge.ns_open_date  " +
		  "ORDER BY ns_open_date ASC /*END*/ "
		)
	@Arguments( { "companyCd","tenpoGroupNo","startOpenDate","endOpenDate", "isZeinuki", "isTanten"})
	public List<NetSalesReportDto> selectMonthlyNetSalesTantouTenpoNo(Integer companyCd, Integer tenpoGroupNo, String startOpenDate, String endOpenDate, boolean isZeinuki, boolean isTanten);


	/**
	 * 指定された店舗の日別 コースチケット残高 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付(利用日)
	 * @param 商品ID（nullなら対象日の全商品）
	 * @return コースチケット残高
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sctd.sale_proceeds), 0) AS sale_proceeds " +
		"FROM " +
			"sales_course_tickets_details sctd " +

		"inner join sales_course_tickets sct " +
		"on (sctd.company_cd = sct.company_cd " +
		"and sctd.office_cd = sct.office_cd " +
		"and sctd.term_id = sct.term_id " +
		"and sctd.sales_course_tickets_no = sct.sales_course_tickets_no) " +

		"left outer join sales s " +
		"on (sct.company_cd = s.company_cd " +
		"and sct.office_cd = s.sal_returned_office_cd " +
		"and sct.term_id = s.sal_returned_term_id " +
		"and sct.sales_no = s.sal_returned_resheet_no " +
		"and s.sales_tickets_kbn = 2) " +

		"INNER JOIN sales s2 " +
		"ON sct.company_cd = s2.company_cd " +
		"AND sct.office_cd = s2.office_cd " +
		"AND sct.term_id = s2.sal_term_id " +
		"AND sct.sales_no = s2.sales_no " +
		"AND s2.sal_open_date <= date_trunc('day', CAST(/*date*/ AS timestamp)) " +

		"INNER JOIN sales_staff ss " +
		"ON sct.company_cd = ss.company_cd " +
		"AND sct.office_cd = ss.office_cd " +
		"AND sct.term_id = ss.term_id " +
		"AND sct.sales_no = ss.sales_no " +
		"AND sct.sales_details_no = ss.sales_details_no " +

		"WHERE sctd.company_cd = /*companyCd*/ " +
		"AND sctd.office_cd = /*officeCd*/ " +
		"/*IF goodsId != null*/AND sctd.goods_id = /*goodsId*/ /*END*/ " +

		"AND sct.delete_flag = false " +		// 削除フラグ
		"AND ( " +
			"sct.limit_date IS NULL " +
			"OR sct.limit_date >= /*date*/ " +	// 利用期限 期限が無期限か当日有効
		") " +

		"AND (sctd.used_kbn = '" + HmConst.USED_KBN_UNUSED + "' " +		// 利用済み区分：0(未利用)
			"OR (sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +
				"AND date_trunc('day', sctd.used_date) > date_trunc('day', CAST(/*date*/ AS timestamp)) )) " +	// 利用済み区分：1(利用済み) かつ 利用日が指定日より後
		"and (sct.cancel_date is null or date_trunc('day', sct.cancel_date)  > date_trunc('day', CAST(/*date*/ AS timestamp))) " +
		"and (s.sal_returned_open_date is null or date_trunc('day', s.sal_returned_open_date) > date_trunc('day', CAST(/*date*/ AS timestamp))) " +
		"AND (NOT sct.delete_flag OR (sct.delete_flag AND date_trunc('day', COALESCE(sct.cancel_date,sct.upd_date)) > date_trunc('day', CAST(/*date*/ AS timestamp)))) " +
		"AND (s2.sal_open_date IS NULL OR s2.sal_open_date <= date_trunc('day', CAST(/*date*/ AS timestamp))) " +
		"AND ss.ha_user_id = /*haUserId*/ "

	)
	@Arguments( { "companyCd", "officeCd", "date", "haUserId" })
	public Long selectStaffCouseRemainingDays( Integer companyCd, Integer officeCd, Timestamp date, String haUserId );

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
				"ss.ha_user_id, " +
				"hpd.receivable_date, " +
				"(COALESCE(hpd.receivable_cash, 0) + COALESCE(hpd.receivable_credit, 0) + " +
				"COALESCE(hpd.receivable_ticket, 0) + COALESCE(hpd.receivable_remittance, 0) + " +
				"COALESCE(hpd.receivable_transfer, 0) + COALESCE(hpd.receivable_change, 0) " +
				") AS payment_receivable, " +
				"COALESCE(st.consumption_tax_rate, 0) AS consumption_tax_rate " +
			"FROM " +
				"hire_purchase_details hpd " +
			"INNER JOIN sales sal " +
				"ON sal.company_cd = hpd.company_cd " +
				"AND sal.office_cd = hpd.office_cd " +
				"AND sal.sal_term_id = hpd.term_id " +
				"AND sal.sales_no = hpd.sales_no " +
				"AND sal.sal_open_date >= date_trunc('day',CAST(/*startOpenDate*/ AS timestamp)) " +
				"AND sal.sal_open_date <= date_trunc('day',CAST(/*endOpenDate*/ AS timestamp)) " +
			"INNER JOIN hire_purchase hp " +
				"ON sal.company_cd = hp.company_cd " +
				"AND sal.office_cd = hp.office_cd " +
				"AND sal.sal_term_id = hp.term_id " +
				"AND sal.sales_no = hp.sales_no " +
			"INNER JOIN sales_staff ss " +
				"ON ss.company_cd = hpd.company_cd " +
				"AND ss.office_cd = hpd.office_cd " +
				"AND ss.term_id = hpd.term_id " +
				"AND ss.sales_no = sal.sales_no " +
				"AND ss.sales_details_no = hpd.sales_details_no " +
			"LEFT JOIN sales_details_tax st  " +
				"ON hpd.company_cd = st.company_cd  " +
				"AND hpd.office_cd = st.office_cd  " +
				"AND hpd.term_id = st.term_id  " +
				"AND hpd.sales_no = st.sales_no  " +
				"AND hpd.sales_details_no = st.sales_details_no " +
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

}
