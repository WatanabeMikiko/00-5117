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
 * 売上グラフ用売上DAO
 * @author shirokawa
 *
 */
@S2Dao(bean=SalesGraphDto.class)
public interface SalesGraphDao {

	/**
	 * 年のグラフ用の売上取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
		// 売上客数(社販含む)
		"SELECT date_trunc('month', CAST(/*date*/ AS timestamp) - cast('1 months' AS interval) * days.days_count) AS open_date, " +
				"COALESCE(SUM(sal.sal_sale_proceeds), 0) AS sal_sale_proceeds, " +
				"COALESCE(SUM(sal.sal_head_count), 0) AS sal_head_count " +
		"FROM days "+

		"LEFT JOIN sales sal " +
		"ON sal.company_cd = /*companyCd*/ " +
		"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
		"AND days.days_count < 12 " +
		"AND tochar(CAST(/*date*/ AS timestamp) - cast('1 months' AS interval) * days.days_count, " +
				"'" + HmConst.FORMAT_YYYYMM + "') = tochar(sal.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "') " +
		"AND EXISTS ( " +
			"SELECT 1 " +
			"FROM tenpo_group_mapping tgm " +
			"WHERE tgm.company_cd = /*companyCd*/ " +
			"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"AND tgm.company_cd = sal.company_cd " +
			"AND tgm.office_cd = sal.office_cd) " +
		// 売上客数とコースチケット利用客数が重複しないと
		"AND (EXISTS ( " +
			"SELECT 1 " +
			"FROM sales_details sd " +
			"WHERE sd.company_cd = /*companyCd*/ " +
			"AND sd.company_cd = sal.company_cd " +
			"AND sd.office_cd = sal.office_cd " +
			"AND sd.sad_term_id = sal.sal_term_id " +
			"AND sd.sales_no = sal.sales_no ) " +
		"OR EXISTS ( " +
			"SELECT 1 " +
			"FROM sales_course_tickets_details sctd " +
			"WHERE sctd.company_cd = /*companyCd*/ " +
			"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +	// 利用済み区分：1(利用済み)
			"AND sctd.company_cd = sal.company_cd " +
			"AND sctd.used_office_cd = sal.office_cd " +				// 利用した店舗コード
			"AND sctd.used_term_id = sal.sal_term_id " +				// 利用した端末ID
			"AND sctd.used_sales_no = sal.sales_no )) " +				// 利用したレシート番号

		"WHERE days.days_count < 12 " +
		"GROUP BY date_trunc('month', CAST(/*date*/ AS timestamp) - cast('1 months' AS interval) * days.days_count) " +
		"ORDER BY date_trunc('month', CAST(/*date*/ AS timestamp) - cast('1 months' AS interval) * days.days_count) ASC "
		)
	@Arguments( { "companyCd", "tenpoGroupNo", "date" })
	public List<SalesGraphDto> selectSalesGraphYear(Integer companyCd,Integer tenpoGroupNo,Timestamp date);

	/**
	 * 年のグラフ用の売上取得 (PostgreSQL9以上)
	 *
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param date
	 * @return
	 */
	@Sql(
		"SELECT date_trunc('month', CAST(/*date*/ AS timestamp) - cast('1 months' AS interval) * days.days_count) AS open_date, " +
				"COALESCE(sal.sal_sale_proceeds, 0) AS sal_sale_proceeds, " +
				"COALESCE(sal.sal_head_count, 0) AS sal_head_count " +
		"FROM days " +
		"LEFT JOIN (" +

		// 売上客数(社販含む)
		"SELECT date_trunc('month', CAST(sal.sal_open_date AS timestamp)) AS open_date, " +
				"SUM(sal.sal_sale_proceeds) AS sal_sale_proceeds, " +
				"SUM(sal.sal_head_count) AS sal_head_count " +
		"FROM sales sal " +
		"WHERE sal.company_cd = /*companyCd*/ " +
		"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
		"AND tochar(CAST(/*date*/ AS timestamp) - cast('11 months' AS interval), " +
				"'" + HmConst.FORMAT_YYYYMM + "') <= tochar(sal.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "') " +
		"AND tochar(CAST(/*date*/ AS timestamp), " +
				"'" + HmConst.FORMAT_YYYYMM + "') >= tochar(sal.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "') " +
		"AND EXISTS ( " +
			"SELECT 1 " +
			"FROM tenpo_group_mapping tgm " +
			"WHERE tgm.company_cd = /*companyCd*/ " +
			"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"AND tgm.company_cd = sal.company_cd " +
			"AND tgm.office_cd = sal.office_cd) " +
		// 売上客数とコースチケット利用客数が重複しないと
		"AND (EXISTS ( " +
			"SELECT 1 " +
			"FROM sales_details sd " +
			"WHERE sd.company_cd = /*companyCd*/ " +
			"AND sd.company_cd = sal.company_cd " +
			"AND sd.office_cd = sal.office_cd " +
			"AND sd.sad_term_id = sal.sal_term_id " +
			"AND sd.sales_no = sal.sales_no ) " +
		"OR EXISTS ( " +
			"SELECT 1 " +
			"FROM sales_course_tickets_details sctd " +
			"WHERE sctd.company_cd = /*companyCd*/ " +
			"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +	// 利用済み区分：1(利用済み)
			"AND sctd.company_cd = sal.company_cd " +
			"AND sctd.used_office_cd = sal.office_cd " +				// 利用した店舗コード
			"AND sctd.used_term_id = sal.sal_term_id " +				// 利用した端末ID
			"AND sctd.used_sales_no = sal.sales_no )) " +				// 利用したレシート番号
		"GROUP BY date_trunc('month', CAST(sal.sal_open_date AS timestamp)) " +
		")sal " +
		"ON sal.open_date = date_trunc('month', CAST(/*date*/ AS timestamp) - cast('1 months' AS interval) * days.days_count) " +

		"WHERE days.days_count < 12 " +
		"ORDER BY date_trunc('month', CAST(/*date*/ AS timestamp) - cast('1 months' AS interval) * days.days_count) ASC "
		)
	@Arguments({ "companyCd", "tenpoGroupNo", "date" })
	public List<SalesGraphDto> selectSalesGraphYearOver9(Integer companyCd, Integer tenpoGroupNo, Timestamp date);

	/**
	 * 月のグラフ用の売上取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
		// 売上客数(社販含む)
		"SELECT date_trunc('month',CAST(/*date*/ AS timestamp)) + cast('1 days' AS INTERVAL) * days.days_count AS open_date, " +
				"COALESCE(SUM(sal.sal_sale_proceeds), 0) AS sal_sale_proceeds, " +
				"COALESCE(SUM(sal.sal_head_count), 0) AS sal_head_count " +
		"FROM days "+

		"LEFT JOIN sales sal " +
		"ON sal.company_cd = /*companyCd*/ " +
		"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
		"AND days.days_count < cast(to_char(CAST(/*date*/ AS timestamp),'DD') AS integer)  " +
		"AND tochar(date_trunc('month',CAST(/*date*/ AS timestamp)) + cast('1 days' AS INTERVAL) * days.days_count, " +
				"'" + HmConst.FORMAT_YYYYMMDD + "') = tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
		"AND EXISTS ( " +
			"SELECT 1 " +
			"FROM tenpo_group_mapping tgm " +
			"WHERE tgm.company_cd = /*companyCd*/ " +
			"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"AND tgm.company_cd = sal.company_cd " +
			"AND tgm.office_cd = sal.office_cd) " +
		// 売上客数とコースチケット利用客数が重複しないと
		"AND (EXISTS ( " +
			"SELECT 1 " +
			"FROM sales_details sd " +
			"WHERE sd.company_cd = /*companyCd*/ " +
			"AND sd.company_cd = sal.company_cd " +
			"AND sd.office_cd = sal.office_cd " +
			"AND sd.sad_term_id = sal.sal_term_id " +
			"AND sd.sales_no = sal.sales_no ) " +
		"OR EXISTS ( " +
			"SELECT 1 " +
			"FROM sales_course_tickets_details sctd " +
			"WHERE sctd.company_cd = /*companyCd*/ " +
			"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +	// 利用済み区分：1(利用済み)
			"AND sctd.company_cd = sal.company_cd " +
			"AND sctd.used_office_cd = sal.office_cd " +				// 利用した店舗コード
			"AND sctd.used_term_id = sal.sal_term_id " +				// 利用した端末ID
			"AND sctd.used_sales_no = sal.sales_no )) " +				// 利用したレシート番号

		"WHERE days.days_count < cast(to_char(CAST(/*date*/ AS timestamp),'DD') AS integer)  " +
		"GROUP BY date_trunc('month',CAST(/*date*/ AS timestamp)) + cast('1 days' AS INTERVAL) * days.days_count " +
		"ORDER BY date_trunc('month',CAST(/*date*/ AS timestamp)) + cast('1 days' AS INTERVAL) * days.days_count ASC "
		)
	@Arguments( { "companyCd", "tenpoGroupNo", "date" })
	public List<SalesGraphDto> selectSalesGraphMonth(Integer companyCd,Integer tenpoGroupNo,Timestamp date);

	/**
	 * 月のグラフ用の売上取得 (PostgreSQL9以上)
	 *
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param date
	 * @return
	 */
	@Sql(
		"SELECT date_trunc('month',CAST(/*date*/ AS timestamp)) + cast('1 days' AS INTERVAL) * days.days_count AS open_date, " +
				"COALESCE(sal.sal_sale_proceeds, 0) AS sal_sale_proceeds, " +
				"COALESCE(sal.sal_head_count, 0) AS sal_head_count " +
		"FROM days " +
		"LEFT JOIN (" +

		// 売上客数(社販含む)
		"SELECT date_trunc('days', CAST(sal.sal_open_date AS timestamp)) AS open_date, " +
				"SUM(sal.sal_sale_proceeds) AS sal_sale_proceeds, " +
				"SUM(sal.sal_head_count) AS sal_head_count " +
		"FROM sales sal " +
		"WHERE sal.company_cd = /*companyCd*/ " +
		"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
		"AND cast(to_char(sal.sal_open_date,'DD') AS integer) <= cast(to_char(CAST(/*date*/ AS timestamp),'DD') AS integer)  " +
		"AND date_trunc('month',CAST(/*date*/ AS timestamp)) = date_trunc('month', CAST(sal.sal_open_date AS timestamp)) " +
		"AND EXISTS ( " +
			"SELECT 1 " +
			"FROM tenpo_group_mapping tgm " +
			"WHERE tgm.company_cd = /*companyCd*/ " +
			"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
			"AND tgm.company_cd = sal.company_cd " +
			"AND tgm.office_cd = sal.office_cd) " +
		// 売上客数とコースチケット利用客数が重複しないと
		"AND (EXISTS ( " +
			"SELECT 1 " +
			"FROM sales_details sd " +
			"WHERE sd.company_cd = /*companyCd*/ " +
			"AND sd.company_cd = sal.company_cd " +
			"AND sd.office_cd = sal.office_cd " +
			"AND sd.sad_term_id = sal.sal_term_id " +
			"AND sd.sales_no = sal.sales_no ) " +
		"OR EXISTS ( " +
			"SELECT 1 " +
			"FROM sales_course_tickets_details sctd " +
			"WHERE sctd.company_cd = /*companyCd*/ " +
			"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +	// 利用済み区分：1(利用済み)
			"AND sctd.company_cd = sal.company_cd " +
			"AND sctd.used_office_cd = sal.office_cd " +				// 利用した店舗コード
			"AND sctd.used_term_id = sal.sal_term_id " +				// 利用した端末ID
			"AND sctd.used_sales_no = sal.sales_no )) " +				// 利用したレシート番号
		"GROUP BY date_trunc('days', CAST(sal.sal_open_date AS timestamp)) " +
		")sal " +
		"ON sal.open_date = date_trunc('month', CAST(/*date*/ AS timestamp)) + cast('1 days' AS INTERVAL) * days.days_count " +

		"WHERE days.days_count < cast(to_char(CAST(/*date*/ AS timestamp),'DD') AS integer)  " +
		"ORDER BY date_trunc('month',CAST(/*date*/ AS timestamp)) + cast('1 days' AS INTERVAL) * days.days_count ASC "
		)
	@Arguments({ "companyCd", "tenpoGroupNo", "date" })
	public List<SalesGraphDto> selectSalesGraphMonthOver9(Integer companyCd, Integer tenpoGroupNo, Timestamp date);
}
