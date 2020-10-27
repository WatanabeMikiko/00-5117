/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesDailySummaryDto;
import jp.co.groony.hm.dto.SalesDailySummarySecondDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 日別売上集計2 Dao
 * @author a.satou
 *
 */
@S2Dao(bean=SalesDailySummarySecondDto.class)
public interface SalesDailySummarySecondDao {

	/**
	 * @return
	 */
	public SalesDailySummarySecondDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "open_date" })
	public SalesDailySummarySecondDto selectById(Integer companyCd, Integer officeCd, String openDate);

	/**
	 * @param salesDailySummarySecondDto
	 * @return
	 */
	public int insert(SalesDailySummarySecondDto salesDailySummarySecondDto);

	/**
	 * @param salesDailySummarySecondDto
	 * @return
	 */
	public int update(SalesDailySummarySecondDto salesDailySummarySecondDto);

	/**
	 * リピート客数の初期化
	 * @param companyCd
	 * @param officeCd
	 * @param monthStartDate
	 * @param monthEndDate
	 * @param isUnitStaff
	 * @return
	 */
	@Sql(
			  " /*IF isUnitStaff == false*/"
			+ " UPDATE sales_daily_summary_second"
			+ " /*END*/"
			+ " /*IF isUnitStaff == true*/"
			+ " UPDATE sales_staff_daily_summary_second"
			+ " /*END*/"
			+    " SET second_count_new_disease = 0"
			+       ", second_count_repeated_again = 0"
			+  " WHERE company_cd = /*companyCd*/"
			+    " AND office_cd = /*officeCd*/"
			+    " AND open_date BETWEEN /*monthStartDate*/ AND /*monthEndDate*/"
		)
	@Arguments({"companyCd", "officeCd", "monthStartDate", "monthEndDate", "isUnitStaff"})
	public int updateRepeaterCountZero(Integer companyCd, Integer officeCd, String monthStartDate, String monthEndDate, boolean isUnitStaff);

	/**
	 * リピート客数の更新
	 * @param companyCd
	 * @param officeCd
	 * @param monthStartDate
	 * @param monthEndDate
	 * @param repeatLimitDate
	 * @param isUnitStaff
	 * @return
	 */
	@Sql(
			  " /*IF isUnitStaff == false*/"
			+ " UPDATE sales_daily_summary_second t"
			+ " /*END*/"
			+ " /*IF isUnitStaff == true*/"
			+ " UPDATE sales_staff_daily_summary_second t"
			+ " /*END*/"
			+    " SET second_count_new_disease = s.second_count_new_disease"
			+       ", second_count_repeated_again = s.second_count_repeated_again"
			+       ", upd_user = 'bSysUser'"
			+       ", upd_date = current_timestamp"
			+   " FROM ("
			+         " WITH v_sales AS ("
			+              " SELECT s.company_cd"
			+                    ", s.office_cd"
			+                    ", TO_CHAR(s.sal_open_date, 'YYYYMMDD') as open_date"
			+                    ", s.sal_ha_user_id as ha_user_id"
			+                    ", s.sal_kaiin_no"
			+                    ", r.medical_detail_kbn"
			+                    ", RANK() OVER (PARTITION BY s.company_cd, s.office_cd, s.sal_kaiin_no ORDER BY s.sal_open_date, s.sales_no) AS times"
			+                " FROM sales s"
			+               " INNER JOIN reservation r"
			+                  " ON r.company_cd = s.company_cd"
			+                 " AND r.sal_office_cd = s.office_cd"
			+                 " AND r.sal_term_id = s.sal_term_id"
			+                 " AND r.sales_no = s.sales_no"
			+               " WHERE s.company_cd = /*companyCd*/"
			+                 " AND s.office_cd = /*officeCd*/"
			+                 " AND s.sal_open_date BETWEEN TO_DATE(/*monthStartDate*/, 'YYYYMMDD') AND TO_DATE(/*repeatLimitDate*/, 'YYYYMMDD')"
			+                 " AND s.sal_returned_open_date IS NULL"
			+                 " AND s.sal_head_count > 0"
			+                 " AND NOT EXISTS ("
			+                                 " SELECT 1"
			+                                   " FROM sales z"
			+                                  " WHERE z.company_cd = s.company_cd"
			+                                    " AND z.sal_returned_office_cd = s.office_cd"
			+                                    " AND z.sal_returned_term_id = s.sal_term_id"
			+                                    " AND z.sal_returned_resheet_no = s.sales_no"
			+                                " )"
			+                 " AND NOT EXISTS ("
			+                                 " SELECT 1"
			+                                   " FROM hire_purchase_details h"
			+                                  " WHERE h.company_cd = s.company_cd"
			+                                    " AND h.receivable_office_cd = s.office_cd"
			+                                    " AND h.receivable_term_id = s.sal_term_id"
			+                                    " AND h.receivable_sales_no = s.sales_no"
			+                                " )"
			+                 " AND NOT EXISTS ("
			+                                 " SELECT 1"
			+                                   " FROM hire_purchase_import_details i"
			+                                  " WHERE i.company_cd = s.company_cd"
			+                                    " AND i.receivable_office_cd = s.office_cd"
			+                                    " AND i.receivable_term_id = s.sal_term_id"
			+                                    " AND i.receivable_sales_no = s.sales_no"
			+                                " )"
			+         " )"
			+         " SELECT a.company_cd"
			+               ", a.office_cd"
			+               ", a.open_date"
			+ " /*IF isUnitStaff == true*/"
			+               ", a.ha_user_id"
			+ " /*END*/"
			+               ", COALESCE(SUM(a.second_count_new_disease), 0) AS second_count_new_disease"
			+               ", COALESCE(SUM(a.second_count_repeated_again), 0) AS second_count_repeated_again"
			+         " FROM ("
			+               " SELECT f.company_cd"
			+                     ", f.office_cd"
			+                     ", f.open_date"
			+                     ", f.ha_user_id"
			+                     ", CASE WHEN f.medical_detail_kbn = '1' THEN 1 ELSE 0 END AS second_count_new_disease"
			+                     ", CASE WHEN f.medical_detail_kbn IN ('2', '3') THEN 1 ELSE 0 END AS second_count_repeated_again"
			+                 " FROM v_sales f"
			+                " INNER JOIN v_sales s"
			+                   " ON s.company_cd = f.company_cd"
			+                  " AND s.office_cd = f.office_cd"
			+                  " AND s.sal_kaiin_no = f.sal_kaiin_no"
			+                  " AND s.times = f.times + 1"
			+               " ) a"
			+         " WHERE a.open_date BETWEEN /*monthStartDate*/ AND /*monthEndDate*/"
			+         " GROUP BY"
			+               " a.company_cd"
			+              ", a.office_cd"
			+              ", a.open_date"
			+ " /*IF isUnitStaff == true*/"
			+              ", a.ha_user_id"
			+ " /*END*/"
			+        " ) s"
			+  " WHERE t.company_cd = s.company_cd"
			+    " AND t.office_cd = s.office_cd"
			+    " AND t.open_date = s.open_date"
			+ " /*IF isUnitStaff == true*/"
			+    " AND t.ha_user_id = s.ha_user_id"
			+ " /*END*/"
		)
	@Arguments({"companyCd", "officeCd", "monthStartDate", "monthEndDate", "repeatLimitDate", "isUnitStaff"})
	public int updateRepeaterCount(Integer companyCd, Integer officeCd, String monthStartDate, String monthEndDate, String repeatLimitDate, boolean isUnitStaff);

	/**
	 * @param salesDailySummarySecondDto
	 * @return
	 */
	public int delete(SalesDailySummarySecondDto salesDailySummarySecondDto);

	/**
	 * 主キーで削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_daily_summary_second " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteById(Integer companyCd ,Integer officeCd ,String openDate);

	/**
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param openDate
	 * @return
	 */
	@Sql("select sales_daily_summary_second.office_cd,"
			+ "	sum(sales_amount_insurance) sales_amount_insurance "													//売上金額[保険]
			+ " , sum(tech_sales_amount_free_cash) tech_sales_amount_free_cash "									//技術売上金額[自由][現金]
			+ " , sum(tech_sales_amount_free_credit) tech_sales_amount_free_credit "								//技術売上金額[自由][クレジット]
			+ " , sum(store_sell_sales_amount_free_cash) store_sell_sales_amount_free_cash "						//店販売上金額[自由][現金]
			+ " , sum(store_sell_sales_amount_free_credit) store_sell_sales_amount_free_credit "					//店販売上金額[自由][クレジット]
			+ " , sum(visitor_count_insurance) visitor_count_insurance "											//来店客数[保険]
			+ " , sum(visitor_count_free) visitor_count_free "														//来店客数[自由]
			+ " , sum(visitor_count_cali) visitor_count_cali "														//来店客数[交通事故(自賠責)]
			+ " , sum(visitor_count_workers_accident) visitor_count_workers_accident "								//来店客数[労災]
			+ " , sum(visitor_count_cali_other) visitor_count_cali_other "											//来店客数[交通事故(自賠責)以外]
			+ " , sum(sales_amount_new_disease_course_tickets_cash) sales_amount_new_disease_course_tickets_cash "	//売上金額[新患][コースチケット購入][現金]
			+ " , sum(sales_amount_repeated_course_tickets_cash) sales_amount_repeated_course_tickets_cash "		//売上金額[再診][コースチケット購入][現金]
			+ " , sum(sales_amount_again_course_tickets_cash) sales_amount_again_course_tickets_cash "				//売上金額[再来][コースチケット購入][現金]
			+ " , sum(sales_amount_new_disease_course_tickets_credit) sales_amount_new_disease_course_tickets_credit "		//売上金額[新患][コースチケット購入][クレジット]
			+ " , sum(sales_amount_repeated_course_tickets_credit) sales_amount_repeated_course_tickets_credit "	//売上金額[再診][コースチケット購入][クレジット]
			+ " , sum(sales_amount_again_course_tickets_credit) sales_amount_again_course_tickets_credit "			//売上金額[再来][コースチケット購入][クレジット]
//			+ " , sum(total_sales) total_sales "
		+ "from "
			+ "sales_daily_summary_second "
		+ "inner join tenpo_group_mapping "
		+ "on sales_daily_summary_second.office_cd = tenpo_group_mapping.office_cd "
		+ "where "
			+ "sales_daily_summary_second.company_cd = /*company_cd*/0 and "
			+ "/*IF tenpo_group_no != null*/ tenpo_group_mapping.tenpo_group_no = /*tenpo_group_no*/0 and /*END*/"
			+ "sales_daily_summary_second.open_date >= /*open_date_start*/'00000000' and "
			+ "sales_daily_summary_second.open_date <= /*open_date_end*/'00000000' "
		+ "group by sales_daily_summary_second.office_cd "
		+ "order by sales_daily_summary_second.office_cd "
		+ "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "company_cd", "tenpo_group_no", "open_date_start", "open_date_end", "dispCntFrom", "dispCnt" })
	public List<SalesDailySummaryDto> selectSalesInsurance(Integer companyCd, Integer tenpoGroupNo, String openDateStart, String openDateEnd, int dispCntFrom, int dispCnt);
}
