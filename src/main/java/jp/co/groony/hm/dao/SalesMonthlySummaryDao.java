/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.SalesMonthlySummaryDto;

/**
 * 月別売上集計DAO
 * @author a.satou
 *
 */
@S2Dao(bean=SalesMonthlySummaryDto.class)
public interface SalesMonthlySummaryDao {

	/**
	 * @return
	 */
	public SalesMonthlySummaryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param openDate
	 * @return
	 */
	@Sql("select sales_monthly_summary.office_cd, "
			+ " sum(one_month_ago_visit_count) one_month_ago_visit_count, "
			+ " sum(one_month_continuous_visit_count) one_month_continuous_visit_count, "
			+ " sum(one_month_continuous_visit_rate) one_month_continuous_visit_rate, "
			+ " sum(two_month_ago_visit_count) two_month_ago_visit_count, "
			+ " sum(two_month_continuous_visit_count) two_month_continuous_visit_count, "
			+ " sum(two_month_continuous_visit_rate) two_month_continuous_visit_rate, "
			+ " sum(three_month_ago_visit_count) three_month_ago_visit_count, "
			+ " sum(three_month_continuous_visit_count) three_month_continuous_visit_count, "
			+ " sum(three_month_continuous_visit_rate) three_month_continuous_visit_rate, "
			+ " sum(visitor_count_new_disease) visitor_count_new_disease, "
			+ " sum(visitor_count_new_disease_introduction) visitor_count_new_disease_introduction, "
			+ " sum(visitor_count_cali_other_new_disease) visitor_count_cali_other_new_disease, "
			+ " sum(new_disease_introduction_rate) new_disease_introduction_rate, "
			+ " sum(visitor_count_new_disease_course_tickets) visitor_count_new_disease_course_tickets, "
			+ " sum(visitor_count_cali_other_new_disease_course_tickets) visitor_count_cali_other_new_disease_course_tickets, "
			+ " sum(new_disease_course_tickets_rate) new_disease_course_tickets_rate, "
			+ " sum(visitor_count) visitor_count, "
			+ " sum(second_visitor_count) second_visitor_count, "
			+ " sum(second_repeat_rate) second_repeat_rate, "
			+ " sum(third_visitor_count) third_visitor_count, "
			+ " sum(third_repeat_rate) third_repeat_rate, "
			+ " sum(fourth_visitor_count) fourth_visitor_count, "
			+ " sum(fourth_repeat_rate) fourth_repeat_rate, "
			+ " sum(fifth_visitor_count) fifth_visitor_count, "
			+ " sum(fifth_repeat_rate) fifth_repeat_rate, "
			+ " sum(sixth_visitor_count) sixth_visitor_count, "
			+ " sum(sixth_repeat_rate) sixth_repeat_rate, "
			+ " sum(seventh_visitor_count) seventh_visitor_count, "
			+ " sum(seventh_repeat_rate) seventh_repeat_rate, "
			+ " sum(visitor_count_free) visitor_count_free, "
			+ " sum(visitor_count_cali) visitor_count_cali, "
			+ " sum(sales_amount_cali_other_new_disease_course_tickets) sales_amount_cali_other_new_disease_course_tickets, "
			+ " sum(unit_price_cali_other_new_disease_course_tickets) unit_price_cali_other_new_disease_course_tickets, "
			+ " sum(visitor_count_repeated_again) visitor_count_repeated_again, "
			+ " sum(second_count_repeated_again) second_count_repeated_again, "
			+ " sum(third_count_repeated_again) third_count_repeated_again, "
			+ " sum(fourth_count_repeated_again) fourth_count_repeated_again, "
			+ " sum(fifth_count_repeated_again) fifth_count_repeated_again, "
			+ " sum(sixth_count_repeated_again) sixth_count_repeated_again, "
			+ " sum(seventh_count_repeated_again) seventh_count_repeated_again, "
			+ " sum(visitor_count_cali_new_disease) visitor_count_cali_new_disease "
		+ "from "
			+ "sales_monthly_summary "
		+ "inner join tenpo_group_mapping "
		+ "on sales_monthly_summary.office_cd = tenpo_group_mapping.office_cd "
		+ "where "
			+ "sales_monthly_summary.company_cd = /*company_cd*/0 and "
			+ "/*IF tenpo_group_no != null*/ tenpo_group_mapping.tenpo_group_no = /*tenpo_group_no*/0 and /*END*/"
			+ "sales_monthly_summary.open_month >= /*openMonthStart*/'000000' and "
			+ "sales_monthly_summary.open_month <= /*openMonthEnd*/'000000' "
		+ "group by sales_monthly_summary.office_cd "
		+ "order by sales_monthly_summary.office_cd "
		+ "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "company_cd", "tenpo_group_no", "openMonthStart", "openMonthEnd", "dispCntFrom", "dispCnt" })
	public List<SalesMonthlySummaryDto> selectMonthlyBySum(Integer companyCd, Integer tenpoGroupNo, String openMonthStart, String openMonthEnd, int dispCntFrom, int dispCnt);

	/**
	 * 主キーで削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_monthly_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_month = /*openMonth*/ ")
	@Arguments({"companyCd", "officeCd", "openMonth"})
	public int deleteById(Integer companyCd ,Integer officeCd ,String openMonth);

	/*
	 * テンポラリテーブル関連
	 */

	//売上テンポラリ(sales_temp)
	/**
	 * 売上テンポラリ作成
	 */
	@Sql(	"CREATE TEMPORARY TABLE sales_temp AS " +
			"SELECT " +
				"* " +
			"FROM " +
				"sales " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND to_char(sal_open_date, 'yyyymmdd')  = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public void createSalesTemp(Integer companyCd, Integer officeCd, String openDate);
	/**
	 * 売上テンポラリ主キー作成
	 */
	@Sql(	"ALTER TABLE sales_temp " +
			"ADD CONSTRAINT sales_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sal_term_id, sales_no) ")
	public void createSalesTempPkey();
	/**
	 * 売上テンポラリ削除
	 */
	@Sql("DROP TABLE sales_temp ")
	public void deleteSalesTemp();

	//売上明細テンポラリ(sales_details_temp)
	/**
	 * 売上明細テンポラリ作成
	 */
	@Sql(	"CREATE TEMPORARY TABLE sales_details_temp AS " +
			"SELECT " +
				"sd.* " +
			"FROM " +
				"sales_details sd " +
			"INNER JOIN " +
				"sales_temp s " +
			"ON " +
				"sd.company_cd = s.company_cd " +
				"AND sd.office_cd = s.office_cd " +
				"AND sd.sad_term_id = s.sal_term_id " +
				"AND sd.sales_no = s.sales_no " +
			"WHERE " +
				"sd.company_cd = /*companyCd*/ " +
				"AND sd.office_cd = /*officeCd*/ ")
	@Arguments({"companyCd", "officeCd" })
	public void createSalesDetailsTemp(Integer companyCd, Integer officeCd);
	/**
	 * 売上明細テンポラリ主キー作成
	 */
	@Sql(	"ALTER TABLE sales_details_temp " +
			"ADD CONSTRAINT sales_details_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sad_term_id, sales_no, sales_details_no) ")
	public void createSalesDetailsTempPkey();
	/**
	 * 売上明細テンポラリ削除
	 */
	@Sql("DROP TABLE sales_details_temp ")
	public void deleteSalesDetailsTemp();

	//スタッフ売上テンポラリ(sales_staff_temp)
	/**
	 * スタッフ売上テンポラリ作成
	 */
	@Sql(	"CREATE TEMPORARY TABLE sales_staff_temp AS " +
			"SELECT " +
				"ss.*, " +
				"sst.consumption_tax " +
			"FROM " +
				"sales_staff ss " +
			"INNER JOIN " +
				"sales_temp s " +
			"ON " +
				"ss.company_cd = s.company_cd " +
				"AND ss.office_cd = s.office_cd " +
				"AND ss.term_id = s.sal_term_id " +
				"AND ss.sales_no = s.sales_no " +
			"INNER JOIN " +
				"sales_staff_tax sst " +
			"ON " +
				"ss.company_cd = sst.company_cd " +
				"AND ss.office_cd = sst.office_cd " +
				"AND ss.term_id = sst.term_id " +
				"AND ss.sales_staff_no = sst.sales_staff_no " +
				"AND ss.regist_kbn = sst.regist_kbn " +
			"WHERE " +
				"ss.company_cd = /*companyCd*/ " +
				"AND ss.office_cd = /*officeCd*/ ")
	@Arguments({"companyCd", "officeCd" })
	public void createSalesStaffTemp(Integer companyCd, Integer officeCd);

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param openMonth
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "open_month" })
	public SalesMonthlySummaryDto selectById(Integer companyCd, Integer officeCd, String openMonth);

	/**
	 * @param salesMonthlySummaryDto
	 * @return
	 */
	public int insert(SalesMonthlySummaryDto salesMonthlySummaryDto);

	/**
	 * @param salesMonthlySummaryDto
	 * @return
	 */
	public int update(SalesMonthlySummaryDto salesMonthlySummaryDto);

	/**
	 * @param salesMonthlySummaryDto
	 * @return
	 */
	public int delete(SalesMonthlySummaryDto salesMonthlySummaryDto);

}
