package jp.co.groony.hm.dao;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesResultsSummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=SalesResultsSummaryDto.class)
public interface SalesResultsSummaryDao {

	/**
	 * 数値管理シート 実績帳票Dao
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param openDate
	 * @return
	 */
	@Sql(
		"SELECT " +
			"TOCHAR(a.open_date, 'yyyy/mm') AS openMonth " +
			", COALESCE(b.sales_amount_insurance, 0) AS sales_amount_insurance " +
			", COALESCE(b.tech_sales_amount_free_cash, 0) AS tech_sales_amount_free_cash " +
			", COALESCE(b.tech_sales_amount_free_credit, 0) AS tech_sales_amount_free_credit " +
			", COALESCE(b.store_sell_sales_amount_free_cash, 0) AS store_sell_sales_amount_free_cash " +
			", COALESCE(b.store_sell_sales_amount_free_credit, 0) AS store_sell_sales_amount_free_credit " +
			", COALESCE(b.visitor_count_insurance, 0) AS visitor_count_insurance  " +
			", COALESCE(b.visitor_count_free, 0) AS visitor_count_free " +
			", COALESCE(b.visitor_count_cali, 0) AS dailyVisitorCountCali " +
			", COALESCE(b.visitor_count_workers_accident, 0) AS visitor_count_workers_accident " +
			", COALESCE(b.visitor_count_cali_other, 0) AS dailyVisitorCountCaliOther " +
			", COALESCE(b.sales_amount_new_disease_course_tickets_cash, 0) AS sales_amount_new_disease_course_tickets_cash " +
			", COALESCE(b.sales_amount_repeated_course_tickets_cash, 0) AS sales_amount_repeated_course_tickets_cash  " +
			", COALESCE(b.sales_amount_again_course_tickets_cash, 0) AS sales_amount_repeated_course_tickets_cash  " +
			", COALESCE(b.sales_amount_new_disease_course_tickets_credit, 0) AS sales_amount_new_disease_course_tickets_credit " +
			", COALESCE(b.sales_amount_repeated_course_tickets_credit, 0) AS sales_amount_repeated_course_tickets_credit  " +
			", COALESCE(b.sales_amount_again_course_tickets_credit, 0) AS sales_amount_again_course_tickets_credit " +
			", COALESCE(c.tenpoObjectsProceeds, 0) AS tenpoObjectsProceeds " +
			", COALESCE(d.one_month_ago_visit_count, 0) AS one_month_ago_visit_count " +
			", COALESCE(d.one_month_continuous_visit_count, 0) AS one_month_continuous_visit_count " +
			", COALESCE(d.one_month_continuous_visit_rate, 0) AS one_month_continuous_visit_rate  " +
			", COALESCE(d.two_month_ago_visit_count, 0) AS two_month_ago_visit_count  " +
			", COALESCE(d.two_month_continuous_visit_count, 0) AS two_month_continuous_visit_count  " +
			", COALESCE(d.two_month_continuous_visit_rate, 0) AS two_month_continuous_visit_rate " +
			", COALESCE(d.three_month_ago_visit_count, 0) AS three_month_ago_visit_count  " +
			", COALESCE(d.three_month_continuous_visit_count, 0) AS three_month_continuous_visit_count " +
			", COALESCE(d.three_month_continuous_visit_rate, 0) AS three_month_continuous_visit_rate " +
			", COALESCE(d.visitor_count_new_disease, 0) AS visitor_count_new_disease " +
			", COALESCE(d.visitor_count_new_disease_introduction, 0) AS visitor_count_new_disease_introduction " +
			", COALESCE(d.visitor_count_cali_other_new_disease, 0) AS visitor_count_cali_other_new_disease " +
			", COALESCE(d.new_disease_introduction_rate, 0) AS new_disease_introduction_rate  " +
			", COALESCE(d.visitor_count_new_disease_course_tickets, 0) AS visitor_count_new_disease_course_tickets " +
			", COALESCE(d.visitor_count_cali_other_new_disease_course_tickets, 0) AS visitor_count_cali_other_new_disease_course_tickets " +
			", COALESCE(d.new_disease_course_tickets_rate, 0) AS new_disease_course_tickets_rate " +
			", COALESCE(d.visitor_count, 0) AS visitor_count " +
			", COALESCE(d.second_visitor_count, 0) AS second_visitor_count " +
			", COALESCE(d.second_repeat_rate, 0) AS second_repeat_rate  " +
			", COALESCE(d.third_visitor_count, 0) AS third_visitor_count " +
			", COALESCE(d.third_repeat_rate, 0) AS third_repeat_rate " +
			", COALESCE(d.fourth_visitor_count, 0) AS fourth_visitor_count " +
			", COALESCE(d.fourth_repeat_rate, 0) AS fourth_repeat_rate " +
			", COALESCE(d.fifth_visitor_count, 0) AS fifth_visitor_count " +
			", COALESCE(d.fifth_repeat_rate, 0) AS fifth_repeat_rate  " +
			", COALESCE(d.sixth_visitor_count, 0) AS sixth_visitor_count " +
			", COALESCE(d.sixth_repeat_rate, 0) AS sixth_repeat_rate " +
			", COALESCE(d.seventh_visitor_count, 0) AS seventh_visitor_count " +
			", COALESCE(d.seventh_repeat_rate, 0) AS seventh_repeat_rate " +
			", COALESCE(d.visitor_count_free, 0) AS monthly_visitor_count_free " +
			", COALESCE(d.visitor_count_cali, 0) AS monthly_visitor_count_cali " +
			", COALESCE(d.visitor_count_cali_other, 0) AS monthly_visitor_count_cali_other " +
			", COALESCE(d.sales_amount_cali_other_new_disease_course_tickets, 0) AS sales_amount_cali_other_new_disease_course_tickets " +
			", COALESCE(d.unit_price_cali_other_new_disease_course_tickets, 0) AS unit_price_cali_other_new_disease_course_tickets " +
			", COALESCE(d.visitor_count_repeated_again, 0) AS visitor_count_repeated_again " +
			", COALESCE(d.second_count_repeated_again, 0) AS second_count_repeated_again " +
			", COALESCE(d.third_count_repeated_again, 0) AS third_count_repeated_again  " +
			", COALESCE(d.fourth_count_repeated_again, 0) AS fourth_count_repeated_again  " +
			", COALESCE(d.fifth_count_repeated_again, 0) AS fifth_count_repeated_again  " +
			", COALESCE(d.sixth_count_repeated_again, 0) AS sixth_count_repeated_again  " +
			", COALESCE(d.seventh_count_repeated_again, 0) AS seventh_count_repeated_again " +
			", COALESCE(d.visitor_count_cali_new_disease, 0) AS visitor_count_cali_new_disease " +

		"FROM  ( " +
			"SELECT " +
				"/*openDate*/ ::date + (cast('1 days' AS INTERVAL) * days_count) as open_date " +
			"FROM days " +
			"WHERE to_char(/*openDate*/ ::date + (cast('1 days' AS INTERVAL) * days_count),'yyyymmdd') BETWEEN /*openDate*/ AND /*openMonthEnd*/ " +
			") a " +

			"LEFT JOIN ( " +
				"SELECT " +
					"sdms.office_cd " +
					", sum(sdms.sales_amount_insurance) sales_amount_insurance " +   	//売上金額[保険]
					", sum(sdms.tech_sales_amount_free_cash) tech_sales_amount_free_cash " +   	//技術売上金額[自由][現金]
					", sum(sdms.tech_sales_amount_free_credit) tech_sales_amount_free_credit " +    //技術売上金額[自由][クレジット]
					", sum(sdms.store_sell_sales_amount_free_cash) store_sell_sales_amount_free_cash " +    //店販売上金額[自由][現金]
					", sum(sdms.store_sell_sales_amount_free_credit) store_sell_sales_amount_free_credit  " +  	//店販売上金額[自由][クレジット]
					", sum(sdms.visitor_count_insurance) visitor_count_insurance  " +  	//来店客数[保険]
					", sum(sdms.visitor_count_free) visitor_count_free " +    //来店客数[自由]
					", sum(sdms.visitor_count_cali) visitor_count_cali " +   //来店客数[交通事故(自賠責)]
					", sum(sdms.visitor_count_workers_accident) visitor_count_workers_accident " +    //来店客数[労災]
					", sum(sdms.visitor_count_cali_other) visitor_count_cali_other " +    //来店客数[交通事故(自賠責)以外]
					", sum(sdms.sales_amount_new_disease_course_tickets_cash) sales_amount_new_disease_course_tickets_cash " +   //売上金額[新患][コースチケット購入][現金]
					", sum(sdms.sales_amount_repeated_course_tickets_cash) sales_amount_repeated_course_tickets_cash " +    //売上金額[再診][コースチケット購入][現金]
					", sum(sdms.sales_amount_again_course_tickets_cash) sales_amount_again_course_tickets_cash " +    //売上金額[再来][コースチケット購入][現金]
					", sum(sdms.sales_amount_new_disease_course_tickets_credit) sales_amount_new_disease_course_tickets_credit " +    //売上金額[新患][コースチケット購入][クレジット]
					", sum(sdms.sales_amount_repeated_course_tickets_credit) sales_amount_repeated_course_tickets_credit " +    //売上金額[再診][コースチケット購入][クレジット]
					", sum(sdms.sales_amount_again_course_tickets_credit) sales_amount_again_course_tickets_credit " +    //売上金額[再来][コースチケット購入][クレジット]
				"FROM  " +
					"sales_daily_summary_second sdms " +
				"where " +
					"sdms.company_cd = /*companyCd*/ and  " +
					"sdms.office_cd = /*officeCd*/ and  " +
					"sdms.open_date >= /*openDate*/ and  " +
					"sdms.open_date <= /*endDate*/  " +
				"group by sdms.office_cd " +
				")b " +
				"ON TOCHAR(a.open_date, 'yyyymm') = /*openMonth*/ " +

				"LEFT JOIN ( " +
					"SELECT " +
						"som.objectives_proceeds as tenpoObjectsProceeds, " +
						"som.company_cd, " +
						"som.office_cd, " +
						"som.objectives_date " +
					"FROM " +
						"sales_objectives_monthly som " +
					"WHERE " +
						"som.company_cd = /*companyCd*/ and  " +
						"som.office_cd = /*officeCd*/ and  " +
						"to_char(som.objectives_date,'yyyymmdd') = /*openDate*/ " +
				")c " +
				"ON TOCHAR(a.open_date, 'yyyymm') = /*openMonth*/ " +

				"LEFT JOIN ( " +
					"SELECT " +
						"smm.company_cd, " +
						"smm.office_cd, " +
						"smm.open_month, " +
						"SUM(smm.one_month_ago_visit_count) one_month_ago_visit_count,  " +
						"SUM(smm.one_month_continuous_visit_count)  one_month_continuous_visit_count, " +
						"SUM(smm.one_month_continuous_visit_rate)  one_month_continuous_visit_rate, " +
						"SUM(smm.two_month_ago_visit_count)  two_month_ago_visit_count, " +
						"SUM(smm.two_month_continuous_visit_count)  two_month_continuous_visit_count, " +
						"SUM(smm.two_month_continuous_visit_rate)  two_month_continuous_visit_rate, " +
						"SUM(smm.three_month_ago_visit_count)  three_month_ago_visit_count, " +
						"SUM(smm.three_month_continuous_visit_count)  three_month_continuous_visit_count, " +
						"SUM(smm.three_month_continuous_visit_rate)  three_month_continuous_visit_rate, " +
						"SUM(smm.visitor_count_new_disease)  visitor_count_new_disease, " +
						"SUM(smm.visitor_count_new_disease_introduction)  visitor_count_new_disease_introduction, " +
						"SUM(smm.visitor_count_cali_other_new_disease)  visitor_count_cali_other_new_disease, " +
						"SUM(smm.new_disease_introduction_rate)  new_disease_introduction_rate, " +
						"SUM(smm.visitor_count_new_disease_course_tickets)  visitor_count_new_disease_course_tickets, " +
						"SUM(smm.visitor_count_cali_other_new_disease_course_tickets)  visitor_count_cali_other_new_disease_course_tickets, " +
						"SUM(smm.new_disease_course_tickets_rate)  new_disease_course_tickets_rate, " +
						"SUM(smm.visitor_count)  visitor_count, " +
						"SUM(smm.second_visitor_count)  second_visitor_count, " +
						"SUM(smm.second_repeat_rate)  second_repeat_rate, " +
						"SUM(smm.third_visitor_count)  third_visitor_count, " +
						"SUM(smm.third_repeat_rate)  third_repeat_rate, " +
						"SUM(smm.fourth_visitor_count)  fourth_visitor_count, " +
						"SUM(smm.fourth_repeat_rate)  fourth_repeat_rate, " +
						"SUM(smm.fifth_visitor_count)  fifth_visitor_count, " +
						"SUM(smm.fifth_repeat_rate)  fifth_repeat_rate, " +
						"SUM(smm.sixth_visitor_count)  sixth_visitor_count, " +
						"SUM(smm.sixth_repeat_rate)  sixth_repeat_rate, " +
						"SUM(smm.seventh_visitor_count)  seventh_visitor_count, " +
						"SUM(smm.seventh_repeat_rate)  seventh_repeat_rate, " +
						"SUM(smm.visitor_count_free)  visitor_count_free, " +
						"SUM(smm.visitor_count_cali)  visitor_count_cali, " +
						"SUM(smm.visitor_count_cali_other)  visitor_count_cali_other, " +
						"SUM(smm.sales_amount_cali_other_new_disease_course_tickets)  sales_amount_cali_other_new_disease_course_tickets, " +
						"SUM(smm.unit_price_cali_other_new_disease_course_tickets)  unit_price_cali_other_new_disease_course_tickets, " +
						"SUM(smm.visitor_count_repeated_again)  visitor_count_repeated_again, " +
						"SUM(smm.second_count_repeated_again)  second_count_repeated_again, " +
						"SUM(smm.third_count_repeated_again)  third_count_repeated_again, " +
						"SUM(smm.fourth_count_repeated_again)  fourth_count_repeated_again, " +
						"SUM(smm.fifth_count_repeated_again)  fifth_count_repeated_again, " +
						"SUM(smm.sixth_count_repeated_again)  sixth_count_repeated_again,  " +
						"SUM(smm.seventh_count_repeated_again)  seventh_count_repeated_again, " +
						"SUM(smm.visitor_count_cali_new_disease)  visitor_count_cali_new_disease " +
					"FROM sales_monthly_summary smm " +
					"WHERE smm.company_cd = /*companyCd*/ " +
					"AND smm.office_cd = /*officeCd*/ " +
					"AND smm.open_month =  /*openMonth*/ " +
					"GROUP BY smm.company_cd, smm.office_cd, smm.open_month " +
					") d " +
					"ON d.open_month = /*openMonth*/ " +

			"group by TOCHAR(a.open_date, 'yyyy/mm') " +
			", b.sales_amount_insurance  " +
			", b.tech_sales_amount_free_cash " +
			", b.tech_sales_amount_free_credit " +
			", b.store_sell_sales_amount_free_cash " +
			", b.store_sell_sales_amount_free_credit " +
			", b.visitor_count_insurance " +
			", b.visitor_count_free " +
			", b.visitor_count_cali " +
			", b.visitor_count_workers_accident " +
			", b.visitor_count_cali_other " +
			", b.sales_amount_new_disease_course_tickets_cash " +
			", b.sales_amount_repeated_course_tickets_cash " +
			", b.sales_amount_again_course_tickets_cash " +
			", b.sales_amount_new_disease_course_tickets_credit " +
			", b.sales_amount_repeated_course_tickets_credit " +
			", b.sales_amount_again_course_tickets_credit " +
			", c.tenpoObjectsProceeds " +
			", d.one_month_ago_visit_count " +
			", d.one_month_continuous_visit_count " +
			", d.one_month_continuous_visit_rate  " +
			", d.two_month_ago_visit_count " +
			", d.two_month_continuous_visit_count " +
			", d.two_month_continuous_visit_rate " +
			", d.three_month_ago_visit_count " +
			", d.three_month_continuous_visit_count " +
			", d.three_month_continuous_visit_rate " +
			", d.visitor_count_new_disease " +
			", d.visitor_count_new_disease_introduction " +
			", d.visitor_count_cali_other_new_disease " +
			", d.new_disease_introduction_rate " +
			", d.visitor_count_new_disease_course_tickets " +
			", d.visitor_count_cali_other_new_disease_course_tickets " +
			", d.new_disease_course_tickets_rate " +
			", d.visitor_count " +
			", d.second_visitor_count " +
			", d.second_repeat_rate " +
			", d.third_visitor_count  " +
			", d.third_repeat_rate " +
			", d.fourth_visitor_count " +
			", d.fourth_repeat_rate " +
			", d.fifth_visitor_count " +
			", d.fifth_repeat_rate " +
			", d.sixth_visitor_count " +
			", d.sixth_repeat_rate " +
			", d.seventh_visitor_count " +
			", d.seventh_repeat_rate " +
			", d.visitor_count_free " +
			", d.visitor_count_cali " +
			", d.visitor_count_cali_other " +
			", d.sales_amount_cali_other_new_disease_course_tickets " +
			", d.unit_price_cali_other_new_disease_course_tickets " +
			", d.visitor_count_repeated_again  " +
			", d.second_count_repeated_again  " +
			", d.third_count_repeated_again   " +
			", d.fourth_count_repeated_again  " +
			", d.fifth_count_repeated_again   " +
			", d.sixth_count_repeated_again   " +
			", d.seventh_count_repeated_again  " +
			", d.visitor_count_cali_new_disease " +
			"order by TOCHAR(a.open_date, 'yyyy/mm') "
		)
	@Arguments({ "companyCd", "officeCd", "openDate", "endDate", "openMonth", "openMonthEnd" })
	public List<SalesResultsSummaryDto> selectSalesResultsSummaryList(Integer companyCd, Integer officeCd, String openDate, String endDate,
								String openMonth, String openMonthEnd);

	/**
	 * 数値管理シート 全社売上 帳票Dao
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param openDate
	 * @return
	 */
	@Sql(
		"SELECT  " +
			"  sum(sdm.total_sales) as tenpoTotalSales  " +
		"FROM  " +
			"sales_daily_summary sdm  " +
		"where  " +
			"sdm.company_cd = /*companyCd*/ and  " +
			"sdm.office_cd = /*officeCd*/ and  " +
			"sdm.open_date BETWEEN /*openDate*/ AND /*endDate*/ " +

			"group by sdm.company_cd, sdm.office_cd  "
		)
	@Arguments({ "companyCd", "officeCd", "openDate", "endDate" })
	public Long selectSalesTotalSummary(Integer companyCd, Integer officeCd, String openDate, String endDate);

	/**
	 * 数値管理シート 年間売上目標差異 帳票Dao
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param endDate
	 * @return
	 */
	@Sql(
		"SELECT " +
			"COALESCE(a.total_sales, 0) -  COALESCE(b.objectives_proceeds, 0) as yearSalesDifference " +
		"FROM ( " +
			"SELECT " +
				"sdm.company_cd, " +
				"sum(sdm.total_sales) total_sales " +
			"FROM sales_daily_summary sdm " +
			"WHERE  " +
				"sdm.company_cd = /*companyCd*/ and " +
				"sdm.office_cd = /*officeCd*/ and " +
				"sdm.open_date BETWEEN /*openMonthStart*/ AND /*openMonthEnd*/ " +
			"GROUP BY sdm.company_cd " +
			") a " +
			"LEFT JOIN ( " +
				"SELECT " +
					"som.company_cd, " +
					"SUM(som.objectives_proceeds) objectives_proceeds " +
				"FROM sales_objectives_monthly som " +
				"WHERE  " +
					"som.company_cd = /*companyCd*/ " +
					"AND som.objectives_date BETWEEN /*openMonthStart*/ AND /*openMonthEnd*/ " +
			"GROUP BY som.company_cd " +
			")b " +
		"ON b.company_cd = /*companyCd*/ " +
		"GROUP BY a.total_sales, b.objectives_proceeds "
		)
	@Arguments({ "companyCd", "officeCd", "openMonthStart", "openMonthEnd" })
	public Long selectYearSalesDifference(Integer companyCd, Integer officeCd, String openMonthStart, String openMonthEnd);

	/**
	 * 数値管理シート 月選択情報取得 帳票Dao
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param openDate
	 * @param endDate
	 * @return
	 */
	@Sql(
		"SELECT " +
			"to_date(to_char(/*openDate*/ ::date + (cast('1 days' AS INTERVAL) * days.days_count),'yyyy/MM'),'yyyy/MM') AS  open_month " +
		"FROM accounting_period s " +
		"CROSS JOIN days " +
		"WHERE s.company_cd = /*companyCd*/ AND " +
			"/*openDate*/ ::date + (cast('1 days' AS INTERVAL) * days_count) BETWEEN /*openDate*/ AND /*endDate*/ " +
		"GROUP BY open_month " +
		"ORDER BY open_month "
		)
	@Arguments({ "companyCd", "officeCd", "openDate", "endDate" })
	public List<Date> selectMonthly(Integer companyCd, Integer officeCd, String openDate, String endDate);
}
