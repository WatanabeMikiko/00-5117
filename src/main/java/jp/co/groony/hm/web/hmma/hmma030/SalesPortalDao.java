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
 * ポータル用売上DAO
 * @author shirokawa
 *
 */
@S2Dao(bean=SalesPortalDto.class)
public interface SalesPortalDao {

	/**
	 * 今月の売上（1行目）、先月の売上（2行目）、昨日の売上（3行目）取得する
	 * ※DB問い合わせ回数を減らすためにまとめて取得する
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"data.salSaleProceeds, " +
				"data.salHeadCount, " +
				"data.objectives " +
			"FROM ( " +
				"SELECT " +
					"od.order, " +
					"COALESCE(sal1.salSaleProceeds, 0) AS salSaleProceeds, " + 
					"COALESCE(sal1.salHeadCount, 0) AS salHeadCount, " + 
					"COALESCE(om.objectives, 0) AS objectives " +
				"FROM ( " +
					"SELECT 1 AS order, to_char(CAST(/*date*/ AS timestamp), '" + HmConst.FORMAT_YYYYMM + "') AS dateStr " +
					"UNION ALL " +
					"SELECT 2 AS order, to_char(CAST(/*date*/ AS timestamp) - CAST('1 months' AS INTERVAL), '" + HmConst.FORMAT_YYYYMM + "') AS dateStr " +
				") od " +

				"LEFT JOIN ( " +
					// 売上客数(社販含む)
					"SELECT " +
						"tochar(sal.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "') AS openDateStr, " +
						"SUM(sal.sal_sale_proceeds) AS salSaleProceeds, " +
						"SUM(sal.sal_head_count) AS salHeadCount " +
					"FROM  sales sal " +
					"WHERE sal.company_cd = /*companyCd*/ " +
					"AND (tochar(sal.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "') = to_char(CAST(/*date*/ AS timestamp) - CAST('1 months' AS INTERVAL), '" + HmConst.FORMAT_YYYYMM + "') " +
						"OR tochar(sal.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "') = to_char(CAST(/*date*/ AS timestamp), '" + HmConst.FORMAT_YYYYMM + "')) " +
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
					"GROUP BY tochar(sal.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "') " +
				") sal1 " +
				"ON od.dateStr = sal1.openDateStr " +

				"LEFT JOIN ( " +
					"SELECT " +
						"to_char(som.objectives_date, '" + HmConst.FORMAT_YYYYMM + "') AS objDateStr, "+
						"SUM(som.objectives_proceeds) AS objectives " +
					"FROM sales_objectives_monthly som " +

					"INNER JOIN tenpo_group_mapping tgm2 " +
					"ON tgm2.company_cd = /*companyCd*/ " +
					"AND tgm2.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm2.office_cd = som.office_cd " +

					"WHERE som.company_cd = /*companyCd*/ " +
					"AND (to_char(som.objectives_date, '" + HmConst.FORMAT_YYYYMM + "') = to_char(CAST(/*date*/ AS timestamp) - CAST('1 months' AS INTERVAL), '" + HmConst.FORMAT_YYYYMM + "') " +
						"OR to_char(som.objectives_date, '" + HmConst.FORMAT_YYYYMM + "') = to_char(CAST(/*date*/ AS timestamp), '" + HmConst.FORMAT_YYYYMM + "')) " +

					"GROUP BY to_char(som.objectives_date, '" + HmConst.FORMAT_YYYYMM + "')" +
				") om " +
				"ON od.dateStr = om.objDateStr " +

				"UNION ALL " +

				"SELECT " +
					"3 AS order, " +
					"COALESCE(SUM(sal2.salSaleProceeds), 0) AS salSaleProceeds, " +
					"COALESCE(SUM(sal2.salHeadCount), 0) AS salHeadCount, " +
					"0 AS objectives " +
				"FROM ( " +

					// 売上客数(社販含む)
					"SELECT " +
						"tochar(sal.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "') AS openDateStr, " +
						"SUM(sal.sal_sale_proceeds) AS salSaleProceeds, " +
						"SUM(sal.sal_head_count) AS salHeadCount " +
					"FROM  sales sal " +
					"WHERE sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND tochar(sal.sal_open_date, '" + HmConst.FORMAT_YYYYMMDD + "') = "
							+ "to_char(CAST(/*date*/ AS timestamp) - CAST('1 days' AS INTERVAL), '" + HmConst.FORMAT_YYYYMMDD + "') " +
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
					"GROUP BY tochar(sal.sal_open_date, '" + HmConst.FORMAT_YYYYMM + "') " +
				") sal2 " +
			") data " +
			"ORDER BY data.order "
		)
	@Arguments( { "companyCd", "tenpoGroupNo", "date" })
	public List<SalesPortalDto> selectSalesPortal(Integer companyCd,Integer tenpoGroupNo,Timestamp date);

}
