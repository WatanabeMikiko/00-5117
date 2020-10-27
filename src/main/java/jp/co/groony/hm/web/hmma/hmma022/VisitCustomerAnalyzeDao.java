package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 新規・リピート分析Dao
 * @author y.matsuura
 *
 */
@S2Dao(bean=VisitCustomerAnalyzeDto.class)
public interface VisitCustomerAnalyzeDao {


	/**
	 * 新規
	 */
	@Sql(
		"SELECT t.company_cd, t.office_cd, t.fv_ha_user_id as tantou_id, fvcm.visit_count_mounth, " +
			"SUM(t.visit_pireod_7) as visit_count_7days , SUM(t.visit_pireod_14) as visit_count_14days, " +
			"SUM(t.visit_pireod_21) as visit_count_21days, SUM(t.visit_pireod_30) as visit_count_30days, " +
			"SUM(t.visit_pireod_60) as visit_count_60days, SUM(t.visit_pireod_180) as visit_count_180days " +
		"FROM ( " +
			//初回来店と２回目来店から日数算出
			"SELECT  *, (ss.sal_open_date - ss.fv_open_date) as visit_pireod,  " +
			"CASE WHEN (ss.sal_open_date - ss.fv_open_date) <= 7 THEN 1 ELSE 0 END as visit_pireod_7, " +
			"CASE WHEN (ss.sal_open_date - ss.fv_open_date) <= 14 THEN 1 ELSE 0 END as visit_pireod_14, " +
			"CASE WHEN (ss.sal_open_date - ss.fv_open_date) <= 21 THEN 1 ELSE 0 END as visit_pireod_21, " +
			"CASE WHEN (ss.sal_open_date - ss.fv_open_date) <= 30 THEN 1 ELSE 0 END as visit_pireod_30, " +
			"CASE WHEN (ss.sal_open_date - ss.fv_open_date) <= 60 THEN 1 ELSE 0 END as visit_pireod_60, " +
			"CASE WHEN (ss.sal_open_date - ss.fv_open_date) <= 180 THEN 1 ELSE 0 END as visit_pireod_180 " +
		" " +
			"FROM ( " +
				//初回来店売上より2回目来店を割り出す。
				"SELECT fvod.company_cd, fvod.office_cd, fvod.kaiin_no, fvod.fv_open_date, fvod.sal_ha_user_id as fv_ha_user_id, fvod.sal_sales_date " +
					", s.sal_ha_user_id, ROW_NUMBER() OVER(PARTITION BY fvod.kaiin_no ORDER BY s.sal_open_date ,s.sal_sales_date) as today_round_no " +
					", s.sal_open_date " +
				"FROM  " +
					//初回来店売上にて営業日当日内で最初の売上
					"(SELECT fv.company_cd, fv.office_cd, fv.kaiin_no, fv.sales_no, fv.fv_open_date, fv.sal_ha_user_id, fv.sal_sales_date " +
					"FROM (SELECT s.company_cd, s.office_cd, s.sal_term_id, s.sales_no, s.sal_ha_user_id " +
						" ,fv.kaiin_no, s.sal_sales_date, fv.fv_open_date " +
						" ,ROW_NUMBER() OVER(PARTITION BY s.sal_kaiin_no ORDER BY s.sal_open_date ,s.sal_sales_date) as today_round_no " +
						" FROM " +
							" (SELECT company_cd, kaiin_no, MIN(fv_open_date) as fv_open_date " +
							"  FROM first_visit_open_date" +
							" WHERE "+
								" company_cd = /*companyCd*/ "+
							" GROUP BY company_cd, kaiin_no "+
						" ) fv "+
					" JOIN sales s " +
					" ON s.company_cd = fv.company_cd " +
						" AND s.sal_kaiin_no = fv.kaiin_no " +
						" AND s.sal_open_date = fv.fv_open_date " +
					//返品売上
					"LEFT JOIN sales return_sales " +
					"ON s.company_cd = return_sales.company_cd " +
						"AND s.office_cd = return_sales.sal_returned_office_cd " +
						"AND s.sal_term_id = return_sales.sal_returned_term_id " +
						"AND s.sales_no = return_sales.sal_returned_resheet_no " +
						"AND s.sal_kaiin_no = return_sales.sal_kaiin_no " +
					" where " +
						" fv.company_cd = /*companyCd*/ AND " +
						" fv.fv_open_date BETWEEN to_date(/*startOpenDate*/, 'yyyymmdd') and to_date(/*endOpenDate*/, 'yyyymmdd') " +
						" AND s.sal_returned_resheet_no = 0 " +
						" AND s.minus_sales_flg = false " +
						"AND return_sales.sal_returned_resheet_no is null " +
					") fv " +
					"WHERE " +
						"fv.fv_open_date BETWEEN to_date(/*startOpenDate*/, 'yyyymmdd') and to_date(/*endOpenDate*/, 'yyyymmdd')  " +
						"AND fv.office_cd = /*officeCd*/ " +
						"AND fv.today_round_no = 1 " +
				") fvod " +
				" " +
				"LEFT join sales s " +
				"ON s.company_cd = fvod.company_cd " +
					"AND s.sal_kaiin_no = fvod.kaiin_no " +
					"AND fvod.fv_open_date <= s.sal_open_date " +
					"AND fvod.sales_no <> s.sales_no " +
					"AND s.sal_returned_resheet_no = 0 " +
					"AND s.minus_sales_flg = false " +
				//返品売上
				"LEFT JOIN sales return_sales " +
				"ON s.company_cd = return_sales.company_cd " +
					"AND s.office_cd = return_sales.sal_returned_office_cd " +
					"AND s.sal_term_id = return_sales.sal_returned_term_id " +
					"AND s.sales_no = return_sales.sal_returned_resheet_no " +
					"AND s.sal_kaiin_no = return_sales.sal_kaiin_no " +
				//売掛入金
				"LEFT JOIN " +
					"(SELECT DISTINCT " +
					"receivable_office_cd " +
					",receivable_term_id " +
					",receivable_sales_no " +
					",receivable_receipt_order " +
					"FROM hire_purchase_details " +
					"WHERE company_cd = /*companyCd*/ " +
					"UNION " +
					"SELECT receivable_office_cd " +
					",receivable_term_id " +
					",receivable_sales_no " +
					",receivable_receipt_order " +
					"FROM hire_purchase_import_details " +
					"WHERE company_cd = /*companyCd*/ " +
				") receivable_sales " +
				"ON " +
					"receivable_sales.receivable_office_cd = s.office_cd " +
					"AND receivable_sales.receivable_term_id = s.sal_term_id " +
					"AND receivable_sales.receivable_sales_no = s.sales_no " +
				"WHERE " +
					"receivable_sales.receivable_sales_no is null " +
					"AND return_sales.sal_returned_resheet_no is null " +
				") ss " +
			"WHERE " +
				"ss.today_round_no = 1 " +
		") t " +
		"LEFT JOIN ( " +
			FIRST_VISIT_COUNT_MOUNTH +
		") fvcm " +
		"ON " +
			"t.company_cd = fvcm.company_cd " +
			"AND t.fv_ha_user_id = fvcm.tantou_id " +
		"GROUP BY t.company_cd, t.office_cd,t.fv_ha_user_id, fvcm.visit_count_mounth "
	)
	@Arguments({ "companyCd", "officeCd", "startOpenDate", "endOpenDate" })
	public List<VisitCustomerAnalyzeDto> selectFirstVisitAnalyze(Integer companyCd, Integer officeCd, String startOpenDate, String endOpenDate);

	/**
	 * リピート
	 */
	@Sql(
			"SELECT t.company_cd, t.office_cd, t.tantou_id, count(t.tantou_id) as visit_count_mounth, " +
				"SUM(t.visit_pireod_7) as visit_count_7days , SUM(t.visit_pireod_14) as visit_count_14days, " +
				"SUM(t.visit_pireod_21) as visit_count_21days, SUM(t.visit_pireod_30) as visit_count_30days, " +
				"SUM(t.visit_pireod_60) as visit_count_60days, SUM(t.visit_pireod_180) as visit_count_180days " +
			"FROM ( " +
				//3回目以降の来店
				"SELECT sal.company_cd, sal.office_cd, sal.sal_kaiin_no, sal.tantou_id, " +
					"sal.as_of_month_open_date, sal.past_open_date, " +
					"(sal.as_of_month_open_date - sal.past_open_date) as visit_pireod, " +
					"CASE WHEN (sal.as_of_month_open_date - sal.past_open_date) <= 7 THEN 1 ELSE 0 END as visit_pireod_7, " +
					"CASE WHEN (sal.as_of_month_open_date - sal.past_open_date) <= 14 THEN 1 ELSE 0 END as visit_pireod_14, " +
					"CASE WHEN (sal.as_of_month_open_date - sal.past_open_date) <= 21 THEN 1 ELSE 0 END as visit_pireod_21, " +
					"CASE WHEN (sal.as_of_month_open_date - sal.past_open_date) <= 30 THEN 1 ELSE 0 END as visit_pireod_30, " +
					"CASE WHEN (sal.as_of_month_open_date - sal.past_open_date) <= 60 THEN 1 ELSE 0 END as visit_pireod_60, " +
					"CASE WHEN (sal.as_of_month_open_date - sal.past_open_date) <= 180 THEN 1 ELSE 0 END as visit_pireod_180 " +
				"FROM ( " +
					//open_dateから前回来店取得
					"SELECT sal.company_cd, sal.office_cd, sal.sal_kaiin_no, sal.tantou_id, " +
					"sal.as_of_month_open_date, MAX(sal.past_open_date) as past_open_date, MAX(sales_round_no) as sales_round_no " +
					"FROM ( " +
						//その月の売上をもとに過去来店取得
						"SELECT s1.company_cd, s1.office_cd, s1.sal_kaiin_no, s1.tantou_id, " +
						"s1.sal_open_date as as_of_month_open_date,s2.sal_open_date as past_open_date, " +
						"ROW_NUMBER() OVER(PARTITION BY s1.sal_kaiin_no ORDER BY s2.sal_open_date, s2.sal_sales_date) as sales_round_no " +
						"FROM ( " +
							//その月の売上
							"SELECT company_cd, office_cd, sal_kaiin_no, tantou_id, sal_open_date, sal_sales_date " +
							"FROM ( " +
								"SELECT s.company_cd, s.office_cd, s.sal_kaiin_no, s.sal_ha_user_id as tantou_id, s.sal_open_date, s.sal_sales_date " +
								"FROM sales s " +
								//売掛入金
								"LEFT JOIN " +
									"(SELECT DISTINCT " +
									"receivable_office_cd " +
									",receivable_term_id " +
									",receivable_sales_no " +
									",receivable_receipt_order " +
									"FROM hire_purchase_details " +
									"WHERE company_cd = /*companyCd*/ " +
									"UNION " +
									"SELECT receivable_office_cd " +
									",receivable_term_id " +
									",receivable_sales_no " +
									",receivable_receipt_order " +
									"FROM hire_purchase_import_details " +
									"WHERE company_cd = /*companyCd*/ " +
								") receivable_sales " +
								"ON " +
									"receivable_sales.receivable_office_cd = s.office_cd " +
									"AND receivable_sales.receivable_term_id = s.sal_term_id " +
									"AND receivable_sales.receivable_sales_no = s.sales_no " +
								//返品売上
								"LEFT JOIN sales return_sales " +
								"ON s.company_cd = return_sales.company_cd " +
									"AND s.office_cd = return_sales.sal_returned_office_cd " +
									"AND s.sal_term_id = return_sales.sal_returned_term_id " +
									"AND s.sales_no = return_sales.sal_returned_resheet_no " +
									"AND s.sal_kaiin_no = return_sales.sal_kaiin_no " +
								"WHERE " +
								"s.company_cd = /*companyCd*/ AND " +
								"s.office_cd = /*officeCd*/ AND " +
								"s.sal_open_date BETWEEN to_date(/*startOpenDate*/, 'yyyymmdd') and to_date(/*endOpenDate*/, 'yyyymmdd') " +
								"AND s.sal_returned_resheet_no = 0 " +
								"AND s.minus_sales_flg = false " +
								"AND receivable_sales.receivable_sales_no is null " +
								"AND return_sales.sal_returned_resheet_no is null " +
							") s " +
						") s1 " +
						"JOIN sales s2 " +
						"ON s1.company_cd = s2.company_cd " +
							"AND s1.sal_kaiin_no = s2.sal_kaiin_no " +
							"AND s1.sal_open_date >= s2.sal_open_date " +
							"AND s1.sal_sales_date > s2.sal_sales_date " +
						"LEFT JOIN " +
							"(SELECT DISTINCT " +
							"receivable_office_cd " +
							",receivable_term_id " +
							",receivable_sales_no " +
							",receivable_receipt_order " +
							"FROM hire_purchase_details " +
							"WHERE company_cd = /*companyCd*/ " +
							"UNION " +
							"SELECT receivable_office_cd " +
							",receivable_term_id " +
							",receivable_sales_no " +
							",receivable_receipt_order " +
							"FROM hire_purchase_import_details " +
							"WHERE company_cd = /*companyCd*/ " +
						") receivable_sales " +
						"ON " +
							"receivable_sales.receivable_office_cd = s2.office_cd " +
							"AND receivable_sales.receivable_term_id = s2.sal_term_id " +
							"AND receivable_sales.receivable_sales_no = s2.sales_no " +
						"LEFT JOIN sales return_sales " +
						"ON s2.company_cd = return_sales.company_cd " +
							"AND s2.office_cd = return_sales.sal_returned_office_cd " +
							"AND s2.sal_term_id = return_sales.sal_returned_term_id " +
							"AND s2.sales_no = return_sales.sal_returned_resheet_no " +
							"AND s2.sal_kaiin_no = return_sales.sal_kaiin_no " +
						"WHERE " +
							"s2.sal_returned_resheet_no = 0 " +
							"AND s2.minus_sales_flg = false " +
							"AND receivable_sales.receivable_sales_no is null " +
							"AND return_sales.sal_returned_resheet_no is null " +
					") sal " +
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_kaiin_no, sal.tantou_id, " +
						"sal.as_of_month_open_date " +
				") sal " +
				"WHERE " +
					"sal.sales_round_no > 1 " +
				" " +
				"UNION ALL " +
					" " +
				//２回目来店を取得
				"SELECT sal.company_cd, sal.office_cd, sal.sal_kaiin_no, sal.tantou_id, " +
					"sal.as_of_month_open_date, sal.past_open_date, " +
					"(sal.as_of_month_open_date - sal.past_open_date) as visit_pireod, " +
					"CASE WHEN (sal.as_of_month_open_date - sal.past_open_date) <= 7 THEN 1 ELSE 0 END as visit_pireod_7, " +
					"CASE WHEN (sal.as_of_month_open_date - sal.past_open_date) <= 14 THEN 1 ELSE 0 END as visit_pireod_14, " +
					"CASE WHEN (sal.as_of_month_open_date - sal.past_open_date) <= 21 THEN 1 ELSE 0 END as visit_pireod_21, " +
					"CASE WHEN (sal.as_of_month_open_date - sal.past_open_date) <= 30 THEN 1 ELSE 0 END as visit_pireod_30, " +
					"CASE WHEN (sal.as_of_month_open_date - sal.past_open_date) <= 60 THEN 1 ELSE 0 END as visit_pireod_60, " +
					"CASE WHEN (sal.as_of_month_open_date - sal.past_open_date) <= 180 THEN 1 ELSE 0 END as visit_pireod_180 " +
				"FROM ( " +
					//open_dateから前回来店取得
					"SELECT sal.company_cd, sal.office_cd, sal.sal_kaiin_no,  fvs.sal_ha_user_id as tantou_id, " +
					"sal.sal_open_date as as_of_month_open_date, fvs.sal_open_date as past_open_date, " +
					"ROW_NUMBER() OVER(PARTITION BY sal.sal_kaiin_no ORDER BY fvs.sal_open_date ASC, fvs.sal_sales_date ASC) AS today_round_no "+
					"FROM ( " +
						//その月の売上をもとに過去来店取得
						"SELECT s.company_cd, s.office_cd, s.sal_kaiin_no, s.sal_open_date, s.sal_sales_date, " +
						"ROW_NUMBER() OVER(PARTITION BY s.sal_kaiin_no ORDER BY s.sal_open_date ASC, s.sal_sales_date ASC) AS sales_round_no "+
						"FROM ( " +
							//その月の売上
							"SELECT s.company_cd, s.sal_kaiin_no " +
								"FROM sales s " +
								"LEFT JOIN " +
									"(SELECT DISTINCT " +
									"receivable_office_cd " +
									",receivable_term_id " +
									",receivable_sales_no " +
									",receivable_receipt_order " +
									"FROM hire_purchase_details " +
									"WHERE company_cd = /*companyCd*/ " +
									"UNION " +
									"SELECT receivable_office_cd " +
									",receivable_term_id " +
									",receivable_sales_no " +
									",receivable_receipt_order " +
									"FROM hire_purchase_import_details " +
									"WHERE company_cd = /*companyCd*/ " +
								") receivable_sales " +
								"ON " +
									"receivable_sales.receivable_office_cd = s.office_cd " +
									"AND receivable_sales.receivable_term_id = s.sal_term_id " +
									"AND receivable_sales.receivable_sales_no = s.sales_no " +
								"LEFT JOIN sales return_sales " +
								"ON s.company_cd = return_sales.company_cd " +
									"AND s.office_cd = return_sales.sal_returned_office_cd " +
									"AND s.sal_term_id = return_sales.sal_returned_term_id " +
									"AND s.sales_no = return_sales.sal_returned_resheet_no " +
									"AND s.sal_kaiin_no = return_sales.sal_kaiin_no " +
								"WHERE " +
									"s.company_cd = /*companyCd*/ AND " +
									"s.sal_open_date BETWEEN to_date(/*startOpenDate*/, 'yyyymmdd') and to_date(/*endOpenDate*/, 'yyyymmdd') " +
									"AND s.sal_returned_resheet_no = 0 " +
									"AND s.minus_sales_flg = false " +
									"AND receivable_sales.receivable_sales_no is null " +
									"AND return_sales.sal_returned_resheet_no is null " +
								"GROUP BY s.company_cd, s.sal_kaiin_no " +
							") k " +
						"JOIN sales s " +
						"ON k.company_cd = s.company_cd " +
							"AND k.sal_kaiin_no = s.sal_kaiin_no " +
						"LEFT JOIN " +
							"(SELECT DISTINCT " +
								"receivable_office_cd ,receivable_term_id, receivable_sales_no ,receivable_receipt_order " +
							"FROM hire_purchase_details " +
							"WHERE company_cd = /*companyCd*/ " +
							"UNION " +
							"SELECT receivable_office_cd ,receivable_term_id ,receivable_sales_no ,receivable_receipt_order " +
							"FROM hire_purchase_import_details " +
							"WHERE company_cd = /*companyCd*/ " +
						") receivable_sales " +
						"ON " +
							"receivable_sales.receivable_office_cd = s.office_cd " +
							"AND receivable_sales.receivable_term_id = s.sal_term_id " +
							"AND receivable_sales.receivable_sales_no = s.sales_no " +
						"LEFT JOIN sales return_sales " +
						"ON s.company_cd = return_sales.company_cd " +
							"AND s.office_cd = return_sales.sal_returned_office_cd " +
							"AND s.sal_term_id = return_sales.sal_returned_term_id " +
							"AND s.sales_no = return_sales.sal_returned_resheet_no " +
							"AND s.sal_kaiin_no = return_sales.sal_kaiin_no " +
						"WHERE " +
							"s.sal_returned_resheet_no = 0 " +
							"AND s.minus_sales_flg = false " +
							"AND receivable_sales.receivable_sales_no is null " +
							"AND return_sales.sal_returned_resheet_no is null " +
						") sal " +
						"INNER JOIN ( " +
							"SELECT company_cd, kaiin_no, MIN(fv_open_date) as fv_open_date " +
							"FROM first_visit_open_date " +
							" WHERE "+
							" company_cd = /*companyCd*/ "+
							" GROUP BY company_cd, kaiin_no "+
						" ) fv "+
						"ON sal.company_cd = fv.company_cd " +
							"AND sal.sal_kaiin_no = fv.kaiin_no " +

						"INNER JOIN sales fvs "+
						"ON fv.company_cd = fvs.company_cd " +
							"AND fv.kaiin_no = fvs.sal_kaiin_no " +
							"AND fv.fv_open_date = fvs.sal_open_date " +

						"LEFT JOIN " +
							"(SELECT DISTINCT " +
							"receivable_office_cd " +
							",receivable_term_id " +
							",receivable_sales_no " +
							",receivable_receipt_order " +
							"FROM hire_purchase_details " +
							"WHERE company_cd = /*companyCd*/ " +
							"UNION " +
							"SELECT receivable_office_cd " +
							",receivable_term_id " +
							",receivable_sales_no " +
							",receivable_receipt_order " +
							"FROM hire_purchase_import_details " +
							"WHERE company_cd = /*companyCd*/ " +
						") receivable_sales " +
						"ON " +
							"receivable_sales.receivable_office_cd = fvs.office_cd " +
							"AND receivable_sales.receivable_term_id = fvs.sal_term_id " +
							"AND receivable_sales.receivable_sales_no = fvs.sales_no " +

						"LEFT JOIN sales return_sales " +
						"ON fvs.company_cd = return_sales.company_cd " +
							"AND fvs.office_cd = return_sales.sal_returned_office_cd " +
							"AND fvs.sal_term_id = return_sales.sal_returned_term_id " +
							"AND fvs.sales_no = return_sales.sal_returned_resheet_no " +
							"AND fvs.sal_kaiin_no = return_sales.sal_kaiin_no " +
						"WHERE " +
							"sales_round_no = 2 " +
							"AND sal.sal_open_date BETWEEN to_date(/*startOpenDate*/, 'yyyymmdd') AND to_date(/*endOpenDate*/, 'yyyymmdd') " +
							"AND fvs.sal_returned_resheet_no = 0 " +
							"AND fvs.minus_sales_flg = false " +
							"AND receivable_sales.receivable_sales_no is null " +
							"AND return_sales.sal_returned_resheet_no is null " +
					") sal " +
					"WHERE " +
					"sal.today_round_no = 1" +

			") t " +
			"GROUP BY t.company_cd, t.office_cd,t.tantou_id "
			)
	@Arguments({ "companyCd", "officeCd", "startOpenDate", "endOpenDate" })
	public List<VisitCustomerAnalyzeDto> selectRepeatVisitAnalyze(Integer companyCd, Integer officeCd, String startOpenDate, String endOpenDate);


	/**
	 * 新規来店客総数
	 * @return
	 */
	public static final String FIRST_VISIT_COUNT_MOUNTH =
	"SELECT fv.company_cd, fv.tantou_id, count(fv.tantou_id) as visit_count_mounth " +
	"FROM ( " +
		"SELECT  " +
			"s.company_cd, s.office_cd, s.sal_term_id, s.sales_no, s.sal_ha_user_id as tantou_id " +
			" ,fv.kaiin_no, s.sal_sales_date, fv.fv_open_date " +
			",ROW_NUMBER() OVER(PARTITION BY sal_kaiin_no ORDER BY s.sal_open_date ,s.sal_sales_date) as today_round_no " +
		"FROM " +
			"(SELECT company_cd, kaiin_no, MIN(fv_open_date) as fv_open_date " +
			" FROM first_visit_open_date	" +
			" WHERE "+
			" company_cd = /*companyCd*/ "+
			" GROUP BY company_cd, kaiin_no "+
			" ) fv "+
		"JOIN sales s " +
		"ON s.company_cd = fv.company_cd   " +
		"AND s.sal_kaiin_no = fv.kaiin_no   " +
		"AND s.sal_open_date = fv.fv_open_date " +
		"WHERE " +
		"fv.company_cd = /*companyCd*/  " +
		"AND fv.fv_open_date  BETWEEN to_date(/*startOpenDate*/, 'yyyymmdd') and to_date(/*endOpenDate*/, 'yyyymmdd') " +
		"AND s.sal_returned_resheet_no = 0  " +
		"AND s.minus_sales_flg = false " +
		") fv " +
	"WHERE " +
	"fv.fv_open_date BETWEEN to_date(/*startOpenDate*/, 'yyyymmdd') and to_date(/*endOpenDate*/, 'yyyymmdd') " +
	"AND fv.office_cd = /*officeCd*/  " +
	"AND fv.today_round_no = 1 " +
	"GROUP BY fv.company_cd, fv.tantou_id ";

	/**
	 * リピート来店客総数
	 *
	 */
	public static final String REPEAT_VISIT_COUNT_MOUNTH =
	"SELECT s.company_cd, s.tantou_id, count(s.tantou_id) as visit_count_mounth " +
	"FROM (  " +
	"	SELECT  " +
	"		company_cd, office_cd, sal_kaiin_no, sal_ha_user_id as tantou_id, sal_open_date  " +
	"		,ROW_NUMBER() OVER(PARTITION BY sal_kaiin_no ORDER BY sal_open_date DESC, sal_sales_date DESC) as today_round_no  " +
	"	FROM sales  " +
	"	WHERE  " +
	"	company_cd = 349 " +
	"	AND office_cd = 640  " +
	"	AND sal_open_date BETWEEN to_date(/*startOpenDate*/, 'yyyymmdd') and to_date(/*endOpenDate*/, 'yyyymmdd') " +
	"	AND sal_returned_resheet_no = 0  " +
	"	AND minus_sales_flg = false  " +
	"	) s  " +
	"WHERE  " +
	"today_round_no = 1  " +
	"GROUP BY s.company_cd, s.tantou_id ";



}