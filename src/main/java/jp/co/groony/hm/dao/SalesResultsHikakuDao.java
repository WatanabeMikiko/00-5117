/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesResultsHikakuDto;

/**
 * 売上実績比較表DAO
 * @author shirokawa
 *
 */
@S2Dao(bean=SalesResultsHikakuDto.class)
public interface SalesResultsHikakuDao {

	/**
	 * 月間 売上実績比較表取得
	 * @param 会社コード、店舗グループNO、集計月
	 * @return
	 */
	@Sql(
			"SELECT " +
				"to_timestamp(/*date*/,'" + HmConst.FORMAT_YYYYMMDD + "') AS srhSalOpenDate, " +
				"sal.srhSalTotal, " +
				"sal.srhHeadCount, " +
				"sal.srhGroupCount, " +
				"sal.srhSalTotalPerHeadCnt, " +
				"sal.srhSalTotalPerGroupCnt, " +
				"to_timestamp(/*date*/,'" + HmConst.FORMAT_YYYYMMDD + "') + '-1 days' AS srhSalOpenDatePrevious, " +
				"salpm.srhSalTotalPrevious, " +
				"salpm.srhHeadCountPrevious, " +
				"salpm.srhGroupCountPrevious, " +
				"salpm.srhSalTotalPerHeadCntPrevious, " +
				"salpm.srhSalTotalPerGroupCntPrevious, " +
				"CASE WHEN COALESCE(salpm.srhSalTotalPrevious,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhSalTotal,0) AS decimal) / CAST(COALESCE(salpm.srhSalTotalPrevious,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhSalTotalPreviousPercent, " +
				"CASE WHEN COALESCE(salpm.srhHeadCountPrevious,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhHeadCount,0) AS decimal) / CAST(COALESCE(salpm.srhHeadCountPrevious,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhHeadCountPreviousPercent, " +
				"CASE WHEN COALESCE(salpm.srhGroupCountPrevious,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhGroupCount,0) AS decimal) / CAST(COALESCE(salpm.srhGroupCountPrevious,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhGroupCountPreviousPercent, " +
				"CASE WHEN COALESCE(salpm.srhSalTotalPerHeadCntPrevious,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhSalTotalPerHeadCnt,0) AS decimal) / CAST(COALESCE(salpm.srhSalTotalPerHeadCntPrevious,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhSalTotalPerHeadCntPreviousPercent, " +
				"CASE WHEN COALESCE(salpm.srhSalTotalPerGroupCntPrevious,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhSalTotalPerGroupCnt,0) AS decimal) / CAST(COALESCE(salpm.srhSalTotalPerGroupCntPrevious,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhSalTotalPerGroupCntPreviousPercent, " +
				"to_timestamp(/*date*/,'" + HmConst.FORMAT_YYYYMMDD + "') + '-1 years' AS srhSalOpenDatePreviousYear, " +
				"salpy.srhSalTotalPreviousYear," +
				"salpy.srhHeadCountPreviousYear," +
				"salpy.srhGroupCountPreviousYear," +
				"salpy.srhSalTotalPerHeadCntPreviousYear," +
				"salpy.srhSalTotalPerGroupCntPreviousYear," +
				"CASE WHEN COALESCE(salpy.srhSalTotalPreviousYear,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhSalTotal,0) AS decimal) / CAST(COALESCE(salpy.srhSalTotalPreviousYear,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhSalTotalPreviousYearPercent, " +
				"CASE WHEN COALESCE(salpy.srhHeadCountPreviousYear,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhHeadCount,0) AS decimal) / CAST(COALESCE(salpy.srhHeadCountPreviousYear,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhHeadCountPreviousYearPercent, " +
				"CASE WHEN COALESCE(salpy.srhGroupCountPreviousYear,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhGroupCount,0) AS decimal) / CAST(COALESCE(salpy.srhGroupCountPreviousYear,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhGroupCountPreviousYearPercent, " +
				"CASE WHEN COALESCE(salpy.srhSalTotalPerHeadCntPreviousYear,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhSalTotalPerHeadCnt,0) AS decimal) / CAST(COALESCE(salpy.srhSalTotalPerHeadCntPreviousYear,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhSalTotalPerHeadCntPreviousYearPercent, " +
				"CASE WHEN COALESCE(salpy.srhSalTotalPerGroupCntPreviousYear,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhSalTotalPerGroupCnt,0) AS decimal) / CAST(COALESCE(salpy.srhSalTotalPerGroupCntPreviousYear,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhSalTotalPerGroupCntPreviousYearPercent " +
			"FROM ( " +
				// 指定日のデータ取得
				"SELECT " +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE(SUM(sal1.sal_sale_proceeds),0) - COALESCE(SUM(sal1.sal_consumption_tax),0) AS srhSalTotal, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"COALESCE(SUM(sal1.sal_sale_proceeds),0) AS srhSalTotal, " +
					"/*END*/" +
					"COALESCE(SUM(sal1.sal_head_count),0) AS srhHeadCount, " +
					"COALESCE(COUNT( DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no ), 0 ) AS srhGroupCount, " +
					"CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN " +
						"/*IF isZeinuki != null && isZeinuki*/" +
							"(CAST(COALESCE(SUM(sal1.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal1.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) " +
						"/*END*/" +
						"/*IF isZeinuki == null || !isZeinuki*/" +
							"CAST(COALESCE(SUM(sal1.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) " +
						"/*END*/" +
					"ELSE " +
						"0 " +
					"END AS srhSalTotalPerHeadCnt, " +
					"CASE WHEN COALESCE(COUNT( DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no ), 0 ) != 0 THEN " +
						"/*IF isZeinuki != null && isZeinuki*/" +
							"(CAST(COALESCE(SUM(sal1.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal1.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(COUNT( DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no ), 0 ) AS decimal) " +
						"/*END*/" +
						"/*IF isZeinuki == null || !isZeinuki*/" +
							"CAST(COALESCE(SUM(sal1.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(COUNT( DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no ), 0 ) AS decimal) " +
						"/*END*/" +
					"ELSE " +
						"0 " +
					"END AS srhSalTotalPerGroupCnt " +
				"FROM " +
					"sales sal1 " +
				"WHERE " +
					"sal1.company_cd = /*companyCd*/ " +
					"AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					"AND tochar(sal1.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = to_char(to_timestamp(/*date*/,'" + HmConst.FORMAT_YYYYMMDD + "'),'" + HmConst.FORMAT_YYYYMM + "') " +
					"AND EXISTS ( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.company_cd = /*companyCd*/ " +
							"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND tgm.office_cd = sal1.office_cd " +
					") " +
					// 売上客数とコースチケット利用客数が重複しないと
					"AND (EXISTS ( " +
						"SELECT 1 " +
						"FROM sales_details sd " +
						"WHERE sd.company_cd = sal1.company_cd " +
						"AND sd.office_cd = sal1.office_cd " +
						"AND sd.sad_term_id = sal1.sal_term_id " +
						"AND sd.sales_no = sal1.sales_no ) " +
					"OR EXISTS ( " +
						"SELECT 1 " +
						"FROM sales_course_tickets_details sctd " +
						"WHERE sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +	// 利用済み区分：1(利用済み)
						"AND sctd.company_cd = sal1.company_cd " +
						"AND sctd.used_office_cd = sal1.office_cd " +				// 利用した店舗コード
						"AND sctd.used_term_id = sal1.sal_term_id " +				// 利用した端末ID
						"AND sctd.used_sales_no = sal1.sales_no )) " +					// 利用したレシート番号
			") sal " +
			"LEFT JOIN ( " +
				// 1月前のデータ取得
				"SELECT " +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE(SUM(sal2.sal_sale_proceeds),0) - COALESCE(SUM(sal2.sal_consumption_tax),0) AS srhSalTotalPrevious, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"COALESCE(SUM(sal2.sal_sale_proceeds),0) AS srhSalTotalPrevious, " +
					"/*END*/" +
					"COALESCE(SUM(sal2.sal_head_count),0) AS srhHeadCountPrevious, " +
					"COALESCE(COUNT( DISTINCT sal2.office_cd || '-' || sal2.sal_term_id || '-' || sal2.sal_group_no ), 0 ) AS srhGroupCountPrevious, " +
					"CASE WHEN COALESCE(SUM(sal2.sal_head_count),0) != 0 THEN " +
						"/*IF isZeinuki != null && isZeinuki*/" +
							"(CAST(COALESCE(SUM(sal2.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal2.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(SUM(sal2.sal_head_count),0) AS decimal) " +
						"/*END*/" +
						"/*IF isZeinuki == null || !isZeinuki*/" +
							"CAST(COALESCE(SUM(sal2.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(SUM(sal2.sal_head_count),0) AS decimal) " +
						"/*END*/" +
					"ELSE " +
						"0 " +
					"END AS srhSalTotalPerHeadCntPrevious, " +
					"CASE WHEN COALESCE(COUNT( DISTINCT sal2.office_cd || '-' || sal2.sal_term_id || '-' || sal2.sal_group_no ), 0 ) != 0 THEN " +
						"/*IF isZeinuki != null && isZeinuki*/" +
							"(CAST(COALESCE(SUM(sal2.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal2.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(COUNT( DISTINCT sal2.office_cd || '-' || sal2.sal_term_id || '-' || sal2.sal_group_no ), 0 ) AS decimal) " +
						"/*END*/" +
						"/*IF isZeinuki == null || !isZeinuki*/" +
							"CAST(COALESCE(SUM(sal2.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(COUNT( DISTINCT sal2.office_cd || '-' || sal2.sal_term_id || '-' || sal2.sal_group_no ), 0 ) AS decimal) " +
						"/*END*/" +
					"ELSE " +
						"0 " +
					"END AS srhSalTotalPerGroupCntPrevious " +
				"FROM " +
					"sales sal2 " +
				"WHERE " +
					"sal2.company_cd = /*companyCd*/ " +
					"AND sal2.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					"AND tochar(sal2.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = to_char(to_timestamp(/*date*/,'" + HmConst.FORMAT_YYYYMMDD + "') + '-1 months','" + HmConst.FORMAT_YYYYMM + "') " +
					"AND EXISTS ( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.company_cd = /*companyCd*/ " +
							"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND tgm.office_cd = sal2.office_cd " +
					") " +
					// 売上客数とコースチケット利用客数が重複しないと
					"AND (EXISTS ( " +
						"SELECT 1 " +
						"FROM sales_details sd " +
						"WHERE sd.company_cd = sal2.company_cd " +
						"AND sd.office_cd = sal2.office_cd " +
						"AND sd.sad_term_id = sal2.sal_term_id " +
						"AND sd.sales_no = sal2.sales_no ) " +
					"OR EXISTS ( " +
						"SELECT 1 " +
						"FROM sales_course_tickets_details sctd " +
						"WHERE sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +	// 利用済み区分：1(利用済み)
						"AND sctd.company_cd = sal2.company_cd " +
						"AND sctd.used_office_cd = sal2.office_cd " +				// 利用した店舗コード
						"AND sctd.used_term_id = sal2.sal_term_id " +				// 利用した端末ID
						"AND sctd.used_sales_no = sal2.sales_no )) " +					// 利用したレシート番号
			") salpm " +
			"ON " +
				"true " +
			"LEFT JOIN ( " +
				// 1年前のデータ取得
				"SELECT " +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE(SUM(sal3.sal_sale_proceeds),0) - COALESCE(SUM(sal3.sal_consumption_tax),0) AS srhSalTotalPreviousYear, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"COALESCE(SUM(sal3.sal_sale_proceeds),0) AS srhSalTotalPreviousYear, " +
					"/*END*/" +
					"COALESCE(SUM(sal3.sal_head_count),0) AS srhHeadCountPreviousYear, " +
					"COALESCE(COUNT( DISTINCT sal3.office_cd || '-' || sal3.sal_term_id || '-' || sal3.sal_group_no ), 0 ) AS srhGroupCountPreviousYear, " +
					"CASE WHEN COALESCE(SUM(sal3.sal_head_count),0) != 0 THEN " +
						"/*IF isZeinuki != null && isZeinuki*/" +
							"(CAST(COALESCE(SUM(sal3.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal3.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(SUM(sal3.sal_head_count),0) AS decimal) " +
						"/*END*/" +
						"/*IF isZeinuki == null || !isZeinuki*/" +
							"CAST(COALESCE(SUM(sal3.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(SUM(sal3.sal_head_count),0) AS decimal) " +
						"/*END*/" +
					"ELSE " +
						"0 " +
					"END AS srhSalTotalPerHeadCntPreviousYear, " +
					"CASE WHEN COALESCE(COUNT( DISTINCT sal3.office_cd || '-' || sal3.sal_term_id || '-' || sal3.sal_group_no ), 0 ) != 0 THEN " +
						"/*IF isZeinuki != null && isZeinuki*/" +
							"(CAST(COALESCE(SUM(sal3.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal3.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(COUNT( DISTINCT sal3.office_cd || '-' || sal3.sal_term_id || '-' || sal3.sal_group_no ), 0 ) AS decimal) " +
						"/*END*/" +
						"/*IF isZeinuki == null || !isZeinuki*/" +
							"CAST(COALESCE(SUM(sal3.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(COUNT( DISTINCT sal3.office_cd || '-' || sal3.sal_term_id || '-' || sal3.sal_group_no ), 0 ) AS decimal) " +
						"/*END*/" +
					"ELSE " +
						"0 " +
					"END AS srhSalTotalPerGroupCntPreviousYear " +
				"FROM " +
					"sales sal3 " +
				"WHERE " +
					"sal3.company_cd = /*companyCd*/ " +
					"AND sal3.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					"AND tochar(sal3.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = to_char(to_timestamp(/*date*/,'" + HmConst.FORMAT_YYYYMMDD + "') + '-1 years','" + HmConst.FORMAT_YYYYMM + "') " +
					"AND EXISTS ( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.company_cd = /*companyCd*/ " +
							"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND tgm.office_cd = sal3.office_cd " +
					") " +
					// 売上客数とコースチケット利用客数が重複しないと
					"AND (EXISTS ( " +
						"SELECT 1 " +
						"FROM sales_details sd " +
						"WHERE sd.company_cd = sal3.company_cd " +
						"AND sd.office_cd = sal3.office_cd " +
						"AND sd.sad_term_id = sal3.sal_term_id " +
						"AND sd.sales_no = sal3.sales_no ) " +
					"OR EXISTS ( " +
						"SELECT 1 " +
						"FROM sales_course_tickets_details sctd " +
						"WHERE sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +	// 利用済み区分：1(利用済み)
						"AND sctd.company_cd = sal3.company_cd " +
						"AND sctd.used_office_cd = sal3.office_cd " +				// 利用した店舗コード
						"AND sctd.used_term_id = sal3.sal_term_id " +				// 利用した端末ID
						"AND sctd.used_sales_no = sal3.sales_no )) " +					// 利用したレシート番号
			") salpy " +
			"ON " +
				"true "
			)
	@Arguments( { "companyCd", "tenpoGroupNo", "date", "isZeinuki" })
	public SalesResultsHikakuDto selectSalesResultsMonthly( Integer companyCd,Integer tenpoGroupNo, Timestamp date, Boolean isZeinuki );

	/**
	 * 年間 売上実績比較表取得
	 * @param 会社コード、店舗グループNO、集計月
	 * @return
	 */
	@Sql(
			"SELECT " +
				"sal.srhApNo, " +
				"sal.srhSalTotal, " +
				"sal.srhHeadCount, " +
				"sal.srhGroupCount, " +
				"sal.srhSalTotalPerHeadCnt, " +
				"sal.srhSalTotalPerGroupCnt, " +
				"salpy.srhApNoPrevious, " +
				"salpy.srhSalTotalPrevious, " +
				"salpy.srhHeadCountPrevious, " +
				"salpy.srhGroupCountPrevious, " +
				"salpy.srhSalTotalPerHeadCntPrevious, " +
				"salpy.srhSalTotalPerGroupCntPrevious, " +
				"CASE WHEN COALESCE(salpy.srhSalTotalPrevious,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhSalTotal,0) AS decimal) / CAST(COALESCE(salpy.srhSalTotalPrevious,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhSalTotalPreviousPercent, " +
				"CASE WHEN COALESCE(salpy.srhHeadCountPrevious,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhHeadCount,0) AS decimal) / CAST(COALESCE(salpy.srhHeadCountPrevious,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhHeadCountPreviousPercent, " +
				"CASE WHEN COALESCE(salpy.srhGroupCountPrevious,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhGroupCount,0) AS decimal) / CAST(COALESCE(salpy.srhGroupCountPrevious,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhGroupCountPreviousPercent, " +
				"CASE WHEN COALESCE(salpy.srhSalTotalPerHeadCntPrevious,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhSalTotalPerHeadCnt,0) AS decimal) / CAST(COALESCE(salpy.srhSalTotalPerHeadCntPrevious,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhSalTotalPerHeadCntPreviousPercent, " +
				"CASE WHEN COALESCE(salpy.srhSalTotalPerGroupCntPrevious,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhSalTotalPerGroupCnt,0) AS decimal) / CAST(COALESCE(salpy.srhSalTotalPerGroupCntPrevious,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhSalTotalPerGroupCntPreviousPercent " +
			"FROM ( " +
				// 今期のデータ取得
				"SELECT " +
					"ap1.ap_no AS srhApNo, " +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE(SUM(sal1.sal_sale_proceeds),0) - COALESCE(SUM(sal1.sal_consumption_tax),0) AS srhSalTotal, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"COALESCE(SUM(sal1.sal_sale_proceeds),0) AS srhSalTotal, " +
					"/*END*/" +
					"COALESCE(SUM(sal1.sal_head_count),0) AS srhHeadCount, " +
					"COALESCE(COUNT( DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no ), 0 ) AS srhGroupCount, " +
					"CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN " +
						"/*IF isZeinuki != null && isZeinuki*/" +
							"(CAST(COALESCE(SUM(sal1.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal1.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) " +
						"/*END*/" +
						"/*IF isZeinuki == null || !isZeinuki*/" +
							"CAST(COALESCE(SUM(sal1.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) " +
						"/*END*/" +
					"ELSE " +
						"0 " +
					"END AS srhSalTotalPerHeadCnt, " +
					"CASE WHEN COALESCE(COUNT( DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no ), 0 ) != 0 THEN " +
						"/*IF isZeinuki != null && isZeinuki*/" +
							"(CAST(COALESCE(SUM(sal1.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal1.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(COUNT( DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no ), 0 ) AS decimal) " +
						"/*END*/" +
						"/*IF isZeinuki == null || !isZeinuki*/" +
							"CAST(COALESCE(SUM(sal1.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(COUNT( DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no ), 0 ) AS decimal) " +
						"/*END*/" +
					"ELSE " +
						"0 " +
					"END AS srhSalTotalPerGroupCnt " +
				"FROM " +
					"accounting_period ap1 " +
				"LEFT JOIN " +
					"sales sal1 " +
				"ON " +
					"sal1.company_cd = /*companyCd*/ " +
					"AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					"AND ap1.beginning <= sal1.sal_open_date " +
					"AND ap1.ending >= sal1.sal_open_date " +
					"AND EXISTS ( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.company_cd = /*companyCd*/ " +
							"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND tgm.office_cd = sal1.office_cd " +
					") " +
					"AND ( " +
						// 売上
						"EXISTS ( " +
							"SELECT * FROM sales_details sd " +
							"WHERE " +
								"sd.company_cd = sal1.company_cd " +
								"AND sd.office_cd = sal1.office_cd " +
								"AND sd.sad_term_id = sal1.sal_term_id " +
								"AND sd.sales_no = sal1.sales_no " +
						") " +
						"OR " +
						// コースチケット利用
						"EXISTS ( " +
							"SELECT * FROM sales_course_tickets_details sctd " +
							"WHERE " +
								"sctd.company_cd = sal1.company_cd " +
								"AND sctd.used_office_cd = sal1.office_cd " +
								"AND sctd.used_term_id = sal1.sal_term_id " +
								"AND sctd.used_sales_no = sal1.sales_no " +
								"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
						") " +
					") " +
				"WHERE " +
					"ap1.company_cd = /*companyCd*/ " +
					"AND ap1.ap_no = /*apNo*/ " +
				"GROUP BY " +
					"ap1.ap_no " +
			") sal " +
			"LEFT JOIN ( " +
				// 前期のデータ取得
				"SELECT " +
					"ap2.ap_no AS srhApNoPrevious, " +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE(SUM(sal2.sal_sale_proceeds),0) - COALESCE(SUM(sal2.sal_consumption_tax),0) AS srhSalTotalPrevious, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"COALESCE(SUM(sal2.sal_sale_proceeds),0) AS srhSalTotalPrevious, " +
					"/*END*/" +
					"COALESCE(SUM(sal2.sal_head_count),0) AS srhHeadCountPrevious, " +
					"COALESCE(COUNT( DISTINCT sal2.office_cd || '-' || sal2.sal_term_id || '-' || sal2.sal_group_no ), 0 ) AS srhGroupCountPrevious, " +
					"CASE WHEN COALESCE(SUM(sal2.sal_head_count),0) != 0 THEN " +
						"/*IF isZeinuki != null && isZeinuki*/" +
							"(CAST(COALESCE(SUM(sal2.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal2.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(SUM(sal2.sal_head_count),0) AS decimal) " +
						"/*END*/" +
						"/*IF isZeinuki == null || !isZeinuki*/" +
							"CAST(COALESCE(SUM(sal2.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(SUM(sal2.sal_head_count),0) AS decimal) " +
						"/*END*/" +
					"ELSE " +
						"0 " +
					"END AS srhSalTotalPerHeadCntPrevious, " +
					"CASE WHEN COALESCE(COUNT( DISTINCT sal2.office_cd || '-' || sal2.sal_term_id || '-' || sal2.sal_group_no ), 0 ) != 0 THEN " +
						"/*IF isZeinuki != null && isZeinuki*/" +
							"(CAST(COALESCE(SUM(sal2.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal2.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(COUNT( DISTINCT sal2.office_cd || '-' || sal2.sal_term_id || '-' || sal2.sal_group_no ), 0 ) AS decimal) " +
						"/*END*/" +
						"/*IF isZeinuki == null || !isZeinuki*/" +
							"CAST(COALESCE(SUM(sal2.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(COUNT( DISTINCT sal2.office_cd || '-' || sal2.sal_term_id || '-' || sal2.sal_group_no ), 0 ) AS decimal) " +
						"/*END*/" +
					"ELSE " +
						"0 " +
					"END AS srhSalTotalPerGroupCntPrevious " +
				"FROM " +
					"accounting_period ap2 " +
				"LEFT JOIN " +
					"sales sal2 " +
				"ON " +
					"sal2.company_cd = /*companyCd*/ " +
					"AND sal2.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					"AND ap2.beginning <= sal2.sal_open_date " +
					"AND ap2.ending >= sal2.sal_open_date " +
					"AND EXISTS ( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.company_cd = /*companyCd*/ " +
							"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND tgm.office_cd = sal2.office_cd " +
					") " +
// 売上明細の存在しない売上は除外しなければならない(購入品無し、全商品返品)
					"AND ( " +
						// 売上
						"EXISTS ( " +
							"SELECT * FROM sales_details sd " +
							"WHERE " +
								"sd.company_cd = sal2.company_cd " +
								"AND sd.office_cd = sal2.office_cd " +
								"AND sd.sad_term_id = sal2.sal_term_id " +
								"AND sd.sales_no = sal2.sales_no " +
						") " +
						"OR " +
						// コースチケット利用
						"EXISTS ( " +
							"SELECT * FROM sales_course_tickets_details sctd " +
							"WHERE " +
								"sctd.company_cd = sal2.company_cd " +
								"AND sctd.used_office_cd = sal2.office_cd " +
								"AND sctd.used_term_id = sal2.sal_term_id " +
								"AND sctd.used_sales_no = sal2.sales_no " +
								"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
						") " +
					") " +
				"WHERE " +
					"ap2.company_cd = /*companyCd*/ " +
					"AND ap2.period = ( " +
						"SELECT " +
							"ap3.period " +
						"FROM " +
							"accounting_period ap3 " +
						"WHERE " +
							"ap3.company_cd = /*companyCd*/ " +
							"AND ap3.ap_no = /*apNo*/ " +
					") - 1 " +
				"GROUP BY " +
					"ap2.ap_no " +
			") salpy " +
			"ON " +
				"true "
			)
	@Arguments( { "companyCd", "tenpoGroupNo", "apNo", "isZeinuki" })
	public SalesResultsHikakuDto selectSalesResultsYearly( Integer companyCd,Integer tenpoGroupNo, Integer apNo, Boolean isZeinuki );

	/**
	 * 日間 売上実績比較表取得
	 * @param 会社コード、店舗グループNO、集計日
	 * @return
	 */
	@Sql(
			"SELECT " +
				"to_timestamp(/*date*/,'" + HmConst.FORMAT_YYYYMMDD + "') AS srhSalOpenDate, " +
				"sal.srhSalTotal, " +
				"sal.srhHeadCount, " +
				"sal.srhGroupCount, " +
				"sal.srhSalTotalPerHeadCnt, " +
				"sal.srhSalTotalPerGroupCnt, " +
				"to_timestamp(/*date*/,'" + HmConst.FORMAT_YYYYMMDD + "') + '-1 days' AS srhSalOpenDatePrevious, " +
				"salpm.srhSalTotalPrevious, " +
				"salpm.srhHeadCountPrevious, " +
				"salpm.srhGroupCountPrevious, " +
				"salpm.srhSalTotalPerHeadCntPrevious, " +
				"salpm.srhSalTotalPerGroupCntPrevious, " +
				"CASE WHEN COALESCE(salpm.srhSalTotalPrevious,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhSalTotal,0) AS decimal) / CAST(COALESCE(salpm.srhSalTotalPrevious,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhSalTotalPreviousPercent, " +
				"CASE WHEN COALESCE(salpm.srhHeadCountPrevious,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhHeadCount,0) AS decimal) / CAST(COALESCE(salpm.srhHeadCountPrevious,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhHeadCountPreviousPercent, " +
				"CASE WHEN COALESCE(salpm.srhGroupCountPrevious,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhGroupCount,0) AS decimal) / CAST(COALESCE(salpm.srhGroupCountPrevious,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhGroupCountPreviousPercent, " +
				"CASE WHEN COALESCE(salpm.srhSalTotalPerHeadCntPrevious,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhSalTotalPerHeadCnt,0) AS decimal) / CAST(COALESCE(salpm.srhSalTotalPerHeadCntPrevious,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhSalTotalPerHeadCntPreviousPercent, " +
				"CASE WHEN COALESCE(salpm.srhSalTotalPerGroupCntPrevious,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhSalTotalPerGroupCnt,0) AS decimal) / CAST(COALESCE(salpm.srhSalTotalPerGroupCntPrevious,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhSalTotalPerGroupCntPreviousPercent, " +
				"to_timestamp(/*date*/,'" + HmConst.FORMAT_YYYYMMDD + "') + '-1 years' AS srhSalOpenDatePreviousYear, " +
				"salpy.srhSalTotalPreviousYear," +
				"salpy.srhHeadCountPreviousYear," +
				"salpy.srhGroupCountPreviousYear," +
				"salpy.srhSalTotalPerHeadCntPreviousYear," +
				"salpy.srhSalTotalPerGroupCntPreviousYear," +
				"CASE WHEN COALESCE(salpy.srhSalTotalPreviousYear,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhSalTotal,0) AS decimal) / CAST(COALESCE(salpy.srhSalTotalPreviousYear,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhSalTotalPreviousYearPercent, " +
				"CASE WHEN COALESCE(salpy.srhHeadCountPreviousYear,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhHeadCount,0) AS decimal) / CAST(COALESCE(salpy.srhHeadCountPreviousYear,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhHeadCountPreviousYearPercent, " +
				"CASE WHEN COALESCE(salpy.srhGroupCountPreviousYear,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhGroupCount,0) AS decimal) / CAST(COALESCE(salpy.srhGroupCountPreviousYear,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhGroupCountPreviousYearPercent, " +
				"CASE WHEN COALESCE(salpy.srhSalTotalPerHeadCntPreviousYear,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhSalTotalPerHeadCnt,0) AS decimal) / CAST(COALESCE(salpy.srhSalTotalPerHeadCntPreviousYear,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhSalTotalPerHeadCntPreviousYearPercent, " +
				"CASE WHEN COALESCE(salpy.srhSalTotalPerGroupCntPreviousYear,0) != 0 THEN " +
					"CAST(COALESCE(sal.srhSalTotalPerGroupCnt,0) AS decimal) / CAST(COALESCE(salpy.srhSalTotalPerGroupCntPreviousYear,0) AS decimal) " +
				"ELSE " +
					"null " +
				"END AS srhSalTotalPerGroupCntPreviousYearPercent " +
			"FROM ( " +
				// 指定日のデータ取得
				"SELECT " +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE(SUM(sal1.sal_sale_proceeds),0) - COALESCE(SUM(sal1.sal_consumption_tax),0) AS srhSalTotal, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"COALESCE(SUM(sal1.sal_sale_proceeds),0) AS srhSalTotal, " +
					"/*END*/" +
					"COALESCE(SUM(sal1.sal_head_count),0) AS srhHeadCount, " +
					"COALESCE(COUNT( DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no ), 0 ) AS srhGroupCount, " +
					"CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN " +
						"/*IF isZeinuki != null && isZeinuki*/" +
							"(CAST(COALESCE(SUM(sal1.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal1.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) " +
						"/*END*/" +
						"/*IF isZeinuki == null || !isZeinuki*/" +
							"CAST(COALESCE(SUM(sal1.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) " +
						"/*END*/" +
					"ELSE " +
						"0 " +
					"END AS srhSalTotalPerHeadCnt, " +
					"CASE WHEN COALESCE(COUNT( DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no ), 0 ) != 0 THEN " +
						"/*IF isZeinuki != null && isZeinuki*/" +
							"(CAST(COALESCE(SUM(sal1.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal1.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(COUNT( DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no ), 0 ) AS decimal) " +
						"/*END*/" +
						"/*IF isZeinuki == null || !isZeinuki*/" +
							"CAST(COALESCE(SUM(sal1.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(COUNT( DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no ), 0 ) AS decimal) " +
						"/*END*/" +
					"ELSE " +
						"0 " +
					"END AS srhSalTotalPerGroupCnt " +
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
					"AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					"AND tochar(sal1.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') = to_char(to_timestamp(/*date*/,'" + HmConst.FORMAT_YYYYMMDD + "'),'" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND EXISTS ( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.company_cd = /*companyCd*/ " +
							"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND tgm.office_cd = sal1.office_cd " +
					") " +
					// 売上客数とコースチケット利用客数が重複しないと
					"AND (EXISTS ( " +
						"SELECT 1 " +
						"FROM sales_details sd " +
						"WHERE sd.company_cd = sal1.company_cd " +
						"AND sd.office_cd = sal1.office_cd " +
						"AND sd.sad_term_id = sal1.sal_term_id " +
						"AND sd.sales_no = sal1.sales_no ) " +
					"OR EXISTS ( " +
						"SELECT 1 " +
						"FROM sales_course_tickets_details sctd " +
						"WHERE sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +	// 利用済み区分：1(利用済み)
						"AND sctd.company_cd = sal1.company_cd " +
						"AND sctd.used_office_cd = sal1.office_cd " +				// 利用した店舗コード
						"AND sctd.used_term_id = sal1.sal_term_id " +				// 利用した端末ID
						"AND sctd.used_sales_no = sal1.sales_no )) " +					// 利用したレシート番号
			") sal " +
			"LEFT JOIN ( " +
				// 1日前のデータ取得
				"SELECT " +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE(SUM(sal2.sal_sale_proceeds),0) - COALESCE(SUM(sal2.sal_consumption_tax),0) AS srhSalTotalPrevious, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"COALESCE(SUM(sal2.sal_sale_proceeds),0) AS srhSalTotalPrevious, " +
					"/*END*/" +
					"COALESCE(SUM(sal2.sal_head_count),0) AS srhHeadCountPrevious, " +
					"COALESCE(COUNT( DISTINCT sal2.office_cd || '-' || sal2.sal_term_id || '-' || sal2.sal_group_no ), 0 ) AS srhGroupCountPrevious, " +
					"CASE WHEN COALESCE(SUM(sal2.sal_head_count),0) != 0 THEN " +
						"/*IF isZeinuki != null && isZeinuki*/" +
							"(CAST(COALESCE(SUM(sal2.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal2.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(SUM(sal2.sal_head_count),0) AS decimal) " +
						"/*END*/" +
						"/*IF isZeinuki == null || !isZeinuki*/" +
							"CAST(COALESCE(SUM(sal2.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(SUM(sal2.sal_head_count),0) AS decimal) " +
						"/*END*/" +
					"ELSE " +
						"0 " +
					"END AS srhSalTotalPerHeadCntPrevious, " +
					"CASE WHEN COALESCE(COUNT( DISTINCT sal2.office_cd || '-' || sal2.sal_term_id || '-' || sal2.sal_group_no ), 0 ) != 0 THEN " +
						"/*IF isZeinuki != null && isZeinuki*/" +
							"(CAST(COALESCE(SUM(sal2.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal2.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(COUNT( DISTINCT sal2.office_cd || '-' || sal2.sal_term_id || '-' || sal2.sal_group_no ), 0 ) AS decimal) " +
						"/*END*/" +
						"/*IF isZeinuki == null || !isZeinuki*/" +
							"CAST(COALESCE(SUM(sal2.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(COUNT( DISTINCT sal2.office_cd || '-' || sal2.sal_term_id || '-' || sal2.sal_group_no ), 0 ) AS decimal) " +
						"/*END*/" +
					"ELSE " +
						"0 " +
					"END AS srhSalTotalPerGroupCntPrevious " +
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
					") sad " +
						"ON sad.company_cd = sal2.company_cd " +
						"AND sad.office_cd = sal2.office_cd " +
						"AND sad.sal_term_id = sal2.sal_term_id " +
						"AND sad.sales_no = sal2.sales_no " +

				"WHERE " +
					"sal2.company_cd = /*companyCd*/ " +
					"AND sal2.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					"AND tochar(sal2.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') = to_char(to_timestamp(/*date*/,'" + HmConst.FORMAT_YYYYMMDD + "') + '-1 days','" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND EXISTS ( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.company_cd = /*companyCd*/ " +
							"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND tgm.office_cd = sal2.office_cd " +
					") " +
					// 売上客数とコースチケット利用客数が重複しないと
					"AND (EXISTS ( " +
						"SELECT 1 " +
						"FROM sales_details sd " +
						"WHERE sd.company_cd = sal2.company_cd " +
						"AND sd.office_cd = sal2.office_cd " +
						"AND sd.sad_term_id = sal2.sal_term_id " +
						"AND sd.sales_no = sal2.sales_no ) " +
					"OR EXISTS ( " +
						"SELECT 1 " +
						"FROM sales_course_tickets_details sctd " +
						"WHERE sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +	// 利用済み区分：1(利用済み)
						"AND sctd.company_cd = sal2.company_cd " +
						"AND sctd.used_office_cd = sal2.office_cd " +				// 利用した店舗コード
						"AND sctd.used_term_id = sal2.sal_term_id " +				// 利用した端末ID
						"AND sctd.used_sales_no = sal2.sales_no )) " +					// 利用したレシート番号
			") salpm " +
			"ON " +
				"true " +
			"LEFT JOIN ( " +
				// 1年前のデータ取得
				"SELECT " +
					"" +
					"/*IF isZeinuki != null && isZeinuki*/" +
						"COALESCE(SUM(sal3.sal_sale_proceeds),0) - COALESCE(SUM(sal3.sal_consumption_tax),0) AS srhSalTotalPreviousYear, " +
					"/*END*/" +
					"/*IF isZeinuki == null || !isZeinuki*/" +
						"COALESCE(SUM(sal3.sal_sale_proceeds),0) AS srhSalTotalPreviousYear, " +
					"/*END*/" +
					"COALESCE(SUM(sal3.sal_head_count),0) AS srhHeadCountPreviousYear, " +
					"COALESCE(COUNT( DISTINCT sal3.office_cd || '-' || sal3.sal_term_id || '-' || sal3.sal_group_no ), 0 ) AS srhGroupCountPreviousYear, " +
					"CASE WHEN COALESCE(SUM(sal3.sal_head_count),0) != 0 THEN " +
						"/*IF isZeinuki != null && isZeinuki*/" +
							"(CAST(COALESCE(SUM(sal3.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal3.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(SUM(sal3.sal_head_count),0) AS decimal) " +
						"/*END*/" +
						"/*IF isZeinuki == null || !isZeinuki*/" +
							"CAST(COALESCE(SUM(sal3.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(SUM(sal3.sal_head_count),0) AS decimal) " +
						"/*END*/" +
					"ELSE " +
						"0 " +
					"END AS srhSalTotalPerHeadCntPreviousYear, " +
					"CASE WHEN COALESCE(COUNT( DISTINCT sal3.office_cd || '-' || sal3.sal_term_id || '-' || sal3.sal_group_no ), 0 ) != 0 THEN " +
						"/*IF isZeinuki != null && isZeinuki*/" +
							"(CAST(COALESCE(SUM(sal3.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal3.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(COUNT( DISTINCT sal3.office_cd || '-' || sal3.sal_term_id || '-' || sal3.sal_group_no ), 0 ) AS decimal) " +
						"/*END*/" +
						"/*IF isZeinuki == null || !isZeinuki*/" +
							"CAST(COALESCE(SUM(sal3.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(COUNT( DISTINCT sal3.office_cd || '-' || sal3.sal_term_id || '-' || sal3.sal_group_no ), 0 ) AS decimal) " +
						"/*END*/" +
					"ELSE " +
						"0 " +
					"END AS srhSalTotalPerGroupCntPreviousYear " +
				"FROM " +
					"sales sal3 " +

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
						"ON sad.company_cd = sal3.company_cd " +
						"AND sad.office_cd = sal3.office_cd " +
						"AND sad.sal_term_id = sal3.sal_term_id " +
						"AND sad.sales_no = sal3.sales_no " +

				"WHERE " +
					"sal3.company_cd = /*companyCd*/ " +
					"AND sal3.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					"AND tochar(sal3.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') = to_char(to_timestamp(/*date*/,'" + HmConst.FORMAT_YYYYMMDD + "') + '-1 years','" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND EXISTS ( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.company_cd = /*companyCd*/ " +
							"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND tgm.office_cd = sal3.office_cd " +
					") " +
					// 売上客数とコースチケット利用客数が重複しないと
					"AND (EXISTS ( " +
						"SELECT 1 " +
						"FROM sales_details sd " +
						"WHERE sd.company_cd = sal3.company_cd " +
						"AND sd.office_cd = sal3.office_cd " +
						"AND sd.sad_term_id = sal3.sal_term_id " +
						"AND sd.sales_no = sal3.sales_no ) " +
					"OR EXISTS ( " +
						"SELECT 1 " +
						"FROM sales_course_tickets_details sctd " +
						"WHERE sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +	// 利用済み区分：1(利用済み)
						"AND sctd.company_cd = sal3.company_cd " +
						"AND sctd.used_office_cd = sal3.office_cd " +				// 利用した店舗コード
						"AND sctd.used_term_id = sal3.sal_term_id " +				// 利用した端末ID
						"AND sctd.used_sales_no = sal3.sales_no )) " +					// 利用したレシート番号
			") salpy " +
			"ON " +
				"true "
			)
	@Arguments( { "companyCd", "tenpoGroupNo", "date", "isZeinuki" })
	public SalesResultsHikakuDto selectSalesResultsDaily( Integer companyCd,Integer tenpoGroupNo, Timestamp date, Boolean isZeinuki );
}
