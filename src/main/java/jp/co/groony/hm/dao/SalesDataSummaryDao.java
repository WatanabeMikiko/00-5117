package jp.co.groony.hm.dao;

import java.math.BigDecimal;
import java.util.List;

import jp.co.groony.hm.dto.SalesDataSummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=SalesDataSummaryDto.class)
public interface SalesDataSummaryDao {

	/**
	 * 売上データ 実績帳票Dao
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param openDate
	 * @param endDate
	 * @return
	 */
	@Sql(
	"SELECT DISTINCT " +
			"a.open_date " +
			",  a.open_date_st " +
			",  COALESCE(b.total_sales, 0) as tenpoTotalSales " +
			",  COALESCE(c1.tenpoObjectsProceeds, 0) as tenpoObjectsProceeds " +
			",  COALESCE(c1.objectsProceedsCourseTickets, 0) as objectsProceedsCourseTickets " +
			",  COALESCE(c.sales_amount_free, 0) as sales_amount_free " +
			",  COALESCE(c.sales_amount_insurance, 0) as sales_amount_insurance " +
			",  COALESCE(c.sales_amount_cali, 0) as sales_amount_cali " +
			",  COALESCE(c.sales_amount_cali_other, 0) as sales_amount_cali_other " +
			",  COALESCE(c.sales_amount_workers_accident, 0) as sales_amount_workers_accident " +
			",  COALESCE(c.tech_sales_amount_free_cash, 0) as tech_sales_amount_free_cash " +
			",  COALESCE(c.tech_sales_amount_free_credit, 0) as tech_sales_amount_free_credit " +
			",  COALESCE(c.store_sell_sales_amount_free_cash, 0) as store_sell_sales_amount_free_cash " +
			",  COALESCE(c.store_sell_sales_amount_free_credit, 0) as store_sell_sales_amount_free_credit " +
			",  COALESCE(c.visitor_count_insurance, 0) as visitor_count_insurance " +
			",  COALESCE(c.visitor_count_free, 0) as visitor_count_free " +
			",  COALESCE(c.visitor_count_cali, 0) as visitor_count_cali " +
			",  COALESCE(c.visitor_count_workers_accident, 0) as visitor_count_workers_accident " +
			",  COALESCE(c.visitor_count_cali_other, 0) as visitor_count_cali_other " +
			",  COALESCE(c.sales_amount_new_disease_course_tickets_cash, 0) as sales_amount_new_disease_course_tickets_cash " +
			",  COALESCE(c.sales_amount_repeated_course_tickets_cash, 0) as sales_amount_repeated_course_tickets_cash " +
			",  COALESCE(c.sales_amount_again_course_tickets_cash, 0) as sales_amount_again_course_tickets_cash " +
			",  COALESCE(c.sales_amount_new_disease_course_tickets_credit, 0) as sales_amount_new_disease_course_tickets_credit " +
			",  COALESCE(c.sales_amount_repeated_course_tickets_credit, 0) as sales_amount_repeated_course_tickets_credit " +
			",  COALESCE(c.sales_amount_again_course_tickets_credit, 0) as sales_amount_again_course_tickets_credit " +
			",  COALESCE(c.sales_amount_cali_other_new_disease_course_tickets, 0) as sales_amount_cali_other_new_disease_course_tickets " +
			",  COALESCE(c.visitor_count_cali_other_new_disease_course_tickets, 0) as visitor_count_cali_other_new_disease_course_tickets " +
			",  COALESCE(c.visitor_count_cali_new_disease, 0) as visitor_count_cali_new_disease " +
			",  COALESCE(c.visitor_count_cali_other_new_disease, 0) as visitor_count_cali_other_new_disease " +
			",  COALESCE(c.visitor_count_new_disease_am, 0) as visitor_count_new_disease_am " +
			",  COALESCE(c.visitor_count_new_disease_pm, 0) as visitor_count_new_disease_pm " +
			",  COALESCE(c.visitor_count_new_disease, 0) as visitor_count_new_disease " +
			",  COALESCE(c.visitor_count_repeated_again, 0) as visitor_count_repeated_again " +
			",  COALESCE(c.visitor_count_cali_workers_accident, 0) as visitor_count_cali_workers_accident " +
			",  COALESCE(c.visitor_count_cali_workers_accident_new_disease, 0) as visitor_count_cali_workers_accident_new_disease " +
			",  COALESCE(c.visitor_count_cali_workers_accident_repeated_again, 0) as visitor_count_cali_workers_accident_repeated_again " +
			",  COALESCE(c.visitor_count_unique, 0) as sales_daily_visitor_count_unique " +
			",  COALESCE(c.visitor_count_new_disease_course_tickets, 0) as visitor_count_new_disease_course_tickets " +
			",  COALESCE(c.visitor_count_new_disease_course_tickets_max, 0) as visitor_count_new_disease_course_tickets_max " +
			",  COALESCE(c.second_count_new_disease, 0) as second_count_new_disease " +
			",  COALESCE(c.second_count_repeated_again, 0) as second_count_repeated_again " +
			",  COALESCE(c.visitor_count_male, 0) as daily_visitor_count_male " +
			",  COALESCE(c.visitor_count_female, 0) as daily_visitor_count_female " +
			",  COALESCE(d.visitor_count_unique, 0) as staff_visitor_count_unique " +
			",  COALESCE(d.visitor_count_new_disease, 0) as staff_visitor_count_new_disease " +
			",  COALESCE(d.visitor_count_repeated_again, 0) as visitor_count_repeated_again " +
			",  COALESCE(d.visitor_count_new_disease_course_tickets, 0) as visitor_count_new_disease_course_tickets " +
			",  COALESCE(d.staff_visitor_count_new_disease_course_tickets_max, 0) as staff_visitor_count_new_disease_course_tickets_max " +
			",  COALESCE(d.second_count_new_disease, 0) as staff_second_count_new_disease " +
			",  COALESCE(d.second_count_repeated_again, 0) as second_count_repeated_again " +
			",  COALESCE(d.visitor_count_male, 0) as visitor_count_male " +
			",  COALESCE(d.visitor_count_female, 0) as visitor_count_female " +
			",  COALESCE(d.treatment_time, 0) as treatment_time " +
			",  CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg " +
		"FROM ( " +
				"SELECT to_char(/*openDate*/ ::date + (cast('1 days' AS INTERVAL) * days_count),'yyyy/mm/dd') as open_date " +
				", to_char(/*openDate*/ ::date + (cast('1 days' AS INTERVAL) * days_count),'yyyymmdd') as open_date_st " +
				"FROM days " +
				"WHERE to_char(/*openDate*/ ::date + (cast('1 days' AS INTERVAL) * days_count),'yyyymmdd') BETWEEN /*openDate*/ AND /*endDate*/ " +
		") a " +
		"LEFT JOIN ( " +
			"SELECT  " +
				"sdm.company_cd " +
				", sdm.office_cd " +
				", sdm.open_date " +
				", sdm.total_sales " +
			"FROM sales_daily_summary sdm " +
			"WHERE " +
				"sdm.company_cd = /*companyCd*/ " +
				"AND sdm.office_cd = /*officeCd*/ " +
				"AND sdm.open_date BETWEEN /*openDate*/ and /*endDate*/ " +
		") b " +
		"ON b.company_cd = /*companyCd*/ " +
		"AND b.office_cd = /*officeCd*/ " +
		"AND b.open_date = a.open_date_st " +
		"LEFT JOIN ( " +
			"SELECT " +
				"sdms.company_cd " +
				", sdms.office_cd " +
				", sdms.open_date " +
				", sdms.sales_amount_free " +
				", sdms.sales_amount_insurance " +
				", sdms.sales_amount_cali " +
				", sdms.sales_amount_cali_other " +
				", sdms.sales_amount_workers_accident " +
				", sdms.tech_sales_amount_free_cash " +
				", sdms.tech_sales_amount_free_credit " +
				", sdms.store_sell_sales_amount_free_cash " +
				", sdms.store_sell_sales_amount_free_credit " +
				", sdms.visitor_count_insurance " +
				", sdms.visitor_count_free " +
				", sdms.visitor_count_cali " +
				", sdms.visitor_count_workers_accident " +
				", sdms.visitor_count_cali_other " +
				", sdms.sales_amount_new_disease_course_tickets_cash " +
				", sdms.sales_amount_repeated_course_tickets_cash " +
				", sdms.sales_amount_again_course_tickets_cash " +
				", sdms.sales_amount_new_disease_course_tickets_credit " +
				", sdms.sales_amount_repeated_course_tickets_credit " +
				", sdms.sales_amount_again_course_tickets_credit " +
				", sdms.sales_amount_cali_other_new_disease_course_tickets " +
				", sdms.visitor_count_cali_other_new_disease_course_tickets " +
				", sdms.visitor_count_cali_new_disease " +
				", sdms.visitor_count_cali_other_new_disease " +
				", sdms.visitor_count_new_disease_am " +
				", sdms.visitor_count_new_disease_pm " +
				", sdms.visitor_count_new_disease " +
				", sdms.visitor_count_repeated_again " +
				", sdms.visitor_count_cali_workers_accident " +
				", sdms.visitor_count_cali_workers_accident_new_disease " +
				", sdms.visitor_count_cali_workers_accident_repeated_again " +
				", sdms.visitor_count_unique " +
				", sdms.visitor_count_new_disease_course_tickets " +
				", sdms.visitor_count_new_disease_course_tickets_max " +
				", sdms.second_count_new_disease " +
				", sdms.second_count_repeated_again " +
				", sdms.visitor_count_male " +
				", sdms.visitor_count_female " +
			"FROM sales_daily_summary_second sdms " +
			"WHERE " +
				"sdms.company_cd = /*companyCd*/ " +
				"AND sdms.office_cd = /*officeCd*/ " +
				"AND sdms.open_date BETWEEN /*openDate*/ and /*endDate*/ " +
		") c " +
		"ON c.company_cd = /*companyCd*/ " +
		"AND c.office_cd = /*officeCd*/ " +
		"AND c.open_date = a.open_date_st " +
		"LEFT JOIN ( " +
				"SELECT " +
					"sod.objectives_proceeds as tenpoObjectsProceeds, " +
					"sod.course_tickets_objectives_proceeds as objectsProceedsCourseTickets, " +
					"sod.company_cd, " +
					"sod.office_cd, " +
					"sod.objectives_date " +
				"FROM " +
					"sales_objectives_daily sod " +
				"WHERE " +
					"sod.company_cd = /*companyCd*/ and  " +
					"sod.office_cd = /*officeCd*/ and  " +
					"to_char(sod.objectives_date,'yyyymmdd') BETWEEN /*openDate*/ and /*endDate*/ " +
		")c1 " +
		"ON c1.company_cd = /*companyCd*/ " +
		"AND c1.office_cd = /*officeCd*/ " +
		"AND TOCHAR(c1.objectives_date, 'yyyymmdd') = a.open_date_st " +
		"LEFT JOIN ( " +
			"SELECT DISTINCT " +
				"a.company_cd, " +
				"a.office_cd, " +
				"a.open_date " +
				", SUM(a.visitor_count_unique) as visitor_count_unique " +
				", SUM(a.visitor_count_new_disease) as visitor_count_new_disease " +
				", SUM(a.visitor_count_repeated_again) as visitor_count_repeated_again " +
				", SUM(a.visitor_count_new_disease_course_tickets) as visitor_count_new_disease_course_tickets " +
				", SUM(a.visitor_count_new_disease_course_tickets_max) as staff_visitor_count_new_disease_course_tickets_max " +
				", SUM(a.second_count_new_disease) as second_count_new_disease " +
				", SUM(a.second_count_repeated_again) as second_count_repeated_again " +
				", SUM(a.visitor_count_male) as visitor_count_male " +
				", SUM(a.visitor_count_female) as visitor_count_female " +
				", SUM(a.treatment_time) as treatment_time " +
			"FROM ( " +
				"SELECT " +
					"ssdms.company_cd " +
					", ssdms.office_cd " +
					", ssdms.open_date " +
					", ssdms.visitor_count_unique " +
					", ssdms.visitor_count_new_disease " +
					", ssdms.visitor_count_repeated_again " +
					", ssdms.visitor_count_new_disease_course_tickets " +
					", ssdms.visitor_count_new_disease_course_tickets_max " +
					", ssdms.second_count_new_disease " +
					", ssdms.second_count_repeated_again " +
					", ssdms.visitor_count_male " +
					", ssdms.visitor_count_female " +
					", ssdms.treatment_time " +
				"FROM sales_staff_daily_summary_second ssdms " +
				"INNER JOIN sales sal " +
					"ON sal.company_cd = ssdms.company_cd and sal.office_cd = ssdms.office_cd " +
				"WHERE " +
					"ssdms.company_cd = /*companyCd*/ " +
					"AND ssdms.office_cd = /*officeCd*/ " +
					"AND ssdms.open_date BETWEEN /*openDate*/ and /*endDate*/ " +
					"AND EXISTS ( " +
						//当月に来院された患者(ユニーク数)
						"SELECT sal_kaiin_no " +
						"FROM sales s2 " +
						"WHERE s2.company_cd = /*companyCd*/ " +
						"AND s2.office_cd = /*officeCd*/ " +
						"AND sal_open_date BETWEEN /*openDate*/ and /*endDate*/ " +
						"AND sal_kaiin_no IS NOT NULL " +
						"AND sal.company_cd = s2.company_cd " +
						"AND sal.office_cd = s2.office_cd " +
						"AND sal.sal_term_id = s2.sal_term_id " +
						"AND sal.sales_no = s2.sales_no ) " +
				"GROUP BY ssdms.company_cd " +
				", ssdms.office_cd " +
				", ssdms.open_date " +
				", ssdms.visitor_count_unique " +
				", ssdms.visitor_count_new_disease " +
				", ssdms.visitor_count_repeated_again " +
				", ssdms.visitor_count_new_disease_course_tickets " +
				", ssdms.visitor_count_new_disease_course_tickets_max " +
				", ssdms.second_count_new_disease " +
				", ssdms.second_count_repeated_again " +
				", ssdms.visitor_count_male " +
				", ssdms.visitor_count_female " +
				", ssdms.treatment_time " +
			")a " +
			"GROUP BY a.company_cd, a.office_cd, a.open_date " +
		") d " +
		"ON d.company_cd = /*companyCd*/ " +
		"AND d.office_cd = /*officeCd*/ " +
		"AND d.open_date = a.open_date_st " +
		"LEFT OUTER JOIN " +
		"( SELECT " +
				"* " +
			"FROM " +
				"holiday " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND NOT cancel_flg " +
				"AND office_cd = /*officeCd*/ " +
				"AND hol_holiday BETWEEN /*openDate*/ and /*endDate*/ " +
		") AS hol ON a.open_date_st = tochar(hol.hol_holiday, 'YYYYMMDD') " +
		"GROUP BY a.open_date " +
		", a.open_date_st " +
		", b.total_sales  " +
		", c1.tenpoObjectsProceeds  " +
		", c1.objectsProceedsCourseTickets  " +
		", c.sales_amount_free " +
		", c.sales_amount_insurance " +
		", c.sales_amount_cali " +
		", c.sales_amount_cali_other " +
		", c.sales_amount_workers_accident " +
		", c.tech_sales_amount_free_cash " +
		", c.tech_sales_amount_free_credit " +
		", c.store_sell_sales_amount_free_cash " +
		", c.store_sell_sales_amount_free_credit " +
		", c.visitor_count_insurance  " +
		", c.visitor_count_free " +
		", c.visitor_count_cali " +
		", c.visitor_count_workers_accident " +
		", c.visitor_count_cali_other " +
		", c.sales_amount_new_disease_course_tickets_cash " +
		", c.sales_amount_repeated_course_tickets_cash " +
		", c.sales_amount_again_course_tickets_cash " +
		", c.sales_amount_new_disease_course_tickets_credit " +
		", c.sales_amount_repeated_course_tickets_credit " +
		", c.sales_amount_again_course_tickets_credit " +
		", c.sales_amount_cali_other_new_disease_course_tickets " +
		", c.visitor_count_cali_other_new_disease_course_tickets " +
		", c.visitor_count_cali_new_disease " +
		", c.visitor_count_cali_other_new_disease " +
		", c.visitor_count_new_disease_am " +
		", c.visitor_count_new_disease_pm " +
		", c.visitor_count_new_disease " +
		", c.visitor_count_repeated_again " +
		", c.visitor_count_cali_workers_accident " +
		", c.visitor_count_cali_workers_accident_new_disease " +
		", c.visitor_count_cali_workers_accident_repeated_again " +
		", c.visitor_count_unique  " +
		", c.visitor_count_new_disease_course_tickets " +
		", c.visitor_count_new_disease_course_tickets_max " +
		", c.second_count_new_disease " +
		", c.second_count_repeated_again " +
		", c.visitor_count_male  " +
		", c.visitor_count_female " +
		", d.visitor_count_unique " +
		", d.visitor_count_new_disease " +
		", d.visitor_count_repeated_again " +
		", d.visitor_count_new_disease_course_tickets " +
		", d.staff_visitor_count_new_disease_course_tickets_max " +
		", d.second_count_new_disease " +
		", d.second_count_repeated_again " +
		", d.visitor_count_male " +
		", d.visitor_count_female " +
		", d.treatment_time " +
		", hol.hol_holiday " +
		"ORDER BY a.open_date "
		)
	@Arguments({ "companyCd", "officeCd", "openDate", "endDate", "openMonth", "openMonthEnd" })
	public List<SalesDataSummaryDto> selectSalesDataSummaryList(Integer companyCd, Integer officeCd, String openDate, String endDate);

	/**
	 * 会社コード、店舗コードで商品.実費・物販区分取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(
		"SELECT " +
			"sceg.company_cd, " +
			"sceg.office_cd, hanyou_cd, " +
			"sceg.item_cd, " +
			"sceg.open_date, " +
			"sceg.item_name, " +
			"sceg.dsp_order, " +
			"sceg.sales_amount_cash, " +
			"sceg.sales_amount_credit, " +
			"sceg.sales_amount " +
		  "FROM sales_ctual_expense_goods_sale_kbn_daily_summary sceg " +
		  "WHERE sceg.company_cd = /*companyCd*/ " +
			"AND sceg.office_cd = /*officeCd*/ " +
			"AND sceg.open_date = /*openDate*/ "
		)
	@Arguments({"companyCd", "officeCd", "openDate"})
	public List<SalesDataSummaryDto> selectCtualExpenseGoodsSaleKbn(Integer companyCd, Integer officeCd, String openDate);

	/**
	 * 売上データ 全社売上 帳票Dao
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
	 * 売上データ 年間売上目標差異 帳票Dao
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
	 * 指定された店舗の日別 累積稼働日数 取得
	 * @author a.satou
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @return
	 */
	@Sql(
		"SELECT TO_CHAR(a.open_date, 'YYYYMMDD') open_date, " +
				"CASE WHEN h.hol_holiday IS NOT NULL THEN 0 " +
				"WHEN cdtod.operating_rate IS NULL THEN cdt.operating_rate " +
				"ELSE cdtod.operating_rate " +
				"END as operating_day " +
		"FROM " +
		 "( " +
				"SELECT /*startDate*/ ::date + (cast('1 days' AS INTERVAL) * days_count) as open_date " +
				"FROM days " +
				"WHERE to_char(/*startDate*/ ::date + (cast('1 days' AS INTERVAL) * days_count),'yyyymmdd') BETWEEN /*startDate*/ AND /*endDate*/ " +
			") a " +

			"LEFT JOIN change_date_time cdt " +
				"ON cdt.company_cd = /*companyCd*/ " +
				"AND cdt.office_cd = /*officeCd*/ " +
				"AND cdt.cdt_week_cd = (EXTRACT(DOW FROM a.open_date) + 1) ::text " +

			"LEFT JOIN change_date_time_open_date cdtod " +
				"ON cdtod.company_cd = /*companyCd*/ " +
				"AND cdtod.office_cd = /*officeCd*/ " +
				"AND cdtod.open_date = a.open_date " +

			"LEFT JOIN holiday h " +
				"ON h.company_cd = /*companyCd*/ " +
				"AND h.office_cd = /*officeCd*/ " +
				"AND h.hol_holiday = a.open_date " +
				"AND cancel_flg = false " +
			"ORDER BY a.open_date"

		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<SalesDataSummaryDto> selectOperatingDayAccumulation(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 指定された店舗の月別 稼働日数 取得
	 * @author a.satou
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param itemCd
	 * @return
	 */
	@Sql(
		"SELECT " +
				"SUM(CASE WHEN h.hol_holiday IS NOT NULL THEN 0 " +
				"WHEN cdtod.operating_rate IS NULL THEN cdt.operating_rate " +
				"ELSE cdtod.operating_rate " +
				"END) as operatingDate " +
		"FROM " +
		 "( " +
				"SELECT /*startDate*/ ::date + (cast('1 days' AS INTERVAL) * days_count) as open_date " +
				"FROM days " +
				"WHERE to_char(/*startDate*/ ::date + (cast('1 days' AS INTERVAL) * days_count),'yyyymmdd') BETWEEN /*startDate*/ AND /*endDate*/ " +
			") a " +

			"LEFT JOIN change_date_time cdt " +
				"ON cdt.company_cd = /*companyCd*/ " +
				"AND cdt.office_cd = /*officeCd*/ " +
				"AND cdt.cdt_week_cd = (EXTRACT(DOW FROM a.open_date) + 1) ::text " +

			"LEFT JOIN change_date_time_open_date cdtod " +
				"ON cdtod.company_cd = /*companyCd*/ " +
				"AND cdtod.office_cd = /*officeCd*/ " +
				"AND cdtod.open_date = a.open_date " +

			"LEFT JOIN holiday h " +
				"ON h.company_cd = /*companyCd*/ " +
				"AND h.office_cd = /*officeCd*/ " +
				"AND h.hol_holiday = a.open_date " +
				"AND cancel_flg = false "

		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public BigDecimal selectOperatingRate(Integer companyCd, Integer officeCd, String startDate, String endDate);
}
