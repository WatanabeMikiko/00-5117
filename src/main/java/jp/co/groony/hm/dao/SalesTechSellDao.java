/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Date;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesTechSellDto;

/**
 * 技術・店販別売上DAO
 * @author kakuta
 *
 */
@S2Dao(bean=SalesTechSellDto.class)
public interface SalesTechSellDao {

	public static final String TECH_SELL_DAILY =
	"SELECT " +
		// 営業日
		"d.sal_open_date " +
		// 技術
		",SUM(CASE WHEN sd.gds_sales_kbn = '1' THEN sd.sad_sale_proceeds_cash ELSE 0 END) AS sal_deposit_cash_sum1 " +
		",SUM(CASE WHEN sd.gds_sales_kbn = '1' THEN sd.sad_sale_proceeds_credit ELSE 0 END) AS sal_deposit_credit_sum1 " +
		",SUM(CASE WHEN sd.gds_sales_kbn = '1' THEN sd.sad_sale_proceeds_ticket ELSE 0 END) AS sal_deposit_ticket_sum1 " +
		",SUM(CASE WHEN sd.gds_sales_kbn = '1' THEN sd.sad_sale_proceeds_receivable ELSE 0 END) AS sal_deposit_receivable_sum1 " +
		// 店販
		",SUM(CASE WHEN sd.gds_sales_kbn = '2' THEN sd.sad_sale_proceeds_cash ELSE 0 END) AS sal_deposit_cash_sum2 " +
		",SUM(CASE WHEN sd.gds_sales_kbn = '2' THEN sd.sad_sale_proceeds_credit ELSE 0 END) AS sal_deposit_credit_sum2 " +
		",SUM(CASE WHEN sd.gds_sales_kbn = '2' THEN sd.sad_sale_proceeds_ticket ELSE 0 END) AS sal_deposit_ticket_sum2 " +
		",SUM(CASE WHEN sd.gds_sales_kbn = '2' THEN sd.sad_sale_proceeds_receivable ELSE 0 END) AS sal_deposit_receivable_sum2 " +
		// 合計
		",SUM(COALESCE(sd.sad_sale_proceeds_cash, 0)) AS sal_deposit_cash_sum3 " +
		",SUM(COALESCE(sd.sad_sale_proceeds_credit, 0)) AS sal_deposit_credit_sum3 " +
		",SUM(COALESCE(sd.sad_sale_proceeds_ticket, 0)) AS sal_deposit_ticket_sum3 " +
		",SUM(COALESCE(sd.sad_sale_proceeds_receivable, 0)) AS sal_deposit_receivable_sum3 " +
		// 客数
		",COALESCE((SELECT SUM(sal_head_count) FROM sales " +
						"WHERE company_cd = /*companyCd*/ AND office_cd = /*officeCd*/ " +
							"AND sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
							"AND sal_open_date = d.sal_open_date), 0) AS sal_head_count " +
	"FROM ( " +
		// 日付の作成
		"SELECT CAST(/*startDate*/ AS date) + (cast('1 days' AS INTERVAL) * days_count) AS sal_open_date " +
		"FROM days " +
		"WHERE CAST(/*startDate*/ AS date) + (cast('1 days' AS INTERVAL) * days_count) BETWEEN CAST(/*startDate*/ AS date) AND CAST(/*endDate*/ AS date) " +
	") d " +
	"LEFT JOIN ( " +
		"SELECT " +
			 "s.sal_open_date " +
			",s.company_cd " +
			",s.office_cd " +
			",s.sal_term_id " +
			",s.sales_no " +
			",s.sal_sale_proceeds " +
			",s.sal_sale_proceeds_cash " +
			",s.sal_sale_proceeds_credit " +
			",s.sal_sale_proceeds_ticket " +
			",s.sal_sale_proceeds_receivable " +
			",sd.sales_details_no " +
			",sd.sad_sale_proceeds " +
			",sd.sad_sale_proceeds_cash " +
			",sd.sad_sale_proceeds_credit " +
			",sd.sad_sale_proceeds_ticket " +
			",sd.sad_sale_proceeds_receivable " +
			",gop.gds_sales_kbn " +
		"FROM " +
			"sales s " +
		"INNER JOIN " +
			"sales_details sd " +
		"ON " +
				"sd.company_cd = s.company_cd " +
			"AND sd.office_cd = s.office_cd " +
			"AND sd.sad_term_id = s.sal_term_id " +
			"AND sd.sales_no = s.sales_no " +
		"INNER JOIN  " +
			"(SELECT gop1.* " +
			"FROM goods_of_period gop1 " +
			"INNER JOIN ( " +
				"SELECT company_cd, gds_goods_id, MAX(op_start_date) AS op_start_date " +
				"FROM goods_of_period " +
				"GROUP BY company_cd, gds_goods_id ) gop2 " +
			"ON gop1.company_cd = gop2.company_cd " +
			"AND gop1.gds_goods_id = gop2.gds_goods_id " +
			"AND gop1.op_start_date = gop2.op_start_date ) gop " +
		"ON " +
				"gop.company_cd = s.company_cd " +
			"AND gop.gds_goods_id = sd.sad_goods_id " +
		"WHERE " +
				"s.company_cd = /*companyCd*/ " +
			"AND s.office_cd = /*officeCd*/ " +
			"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' "  +
//// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
//			"AND s.sal_head_count <> 0 "+
			"AND sal_open_date BETWEEN CAST(/*startDate*/ AS date) AND CAST(/*endDate*/ AS date) " +
	") sd " +
		"ON	sd.sal_open_date = d.sal_open_date " +
	"GROUP BY d.sal_open_date " +
	"ORDER BY d.sal_open_date ";

	public static final String TECH_SELL_MONTHLY =
	"SELECT " +
		// 月
		"d.monthly " +
		// 技術
		",SUM(CASE WHEN sd.gds_sales_kbn = '1' THEN sd.sad_sale_proceeds_cash ELSE 0 END) AS sal_deposit_cash_sum1 " +
		",SUM(CASE WHEN sd.gds_sales_kbn = '1' THEN sd.sad_sale_proceeds_credit ELSE 0 END) AS sal_deposit_credit_sum1 " +
		",SUM(CASE WHEN sd.gds_sales_kbn = '1' THEN sd.sad_sale_proceeds_ticket ELSE 0 END) AS sal_deposit_ticket_sum1 " +
		",SUM(CASE WHEN sd.gds_sales_kbn = '1' THEN sd.sad_sale_proceeds_receivable ELSE 0 END) AS sal_deposit_receivable_sum1 " +
		// 店販
		",SUM(CASE WHEN sd.gds_sales_kbn = '2' THEN sd.sad_sale_proceeds_cash ELSE 0 END) AS sal_deposit_cash_sum2 " +
		",SUM(CASE WHEN sd.gds_sales_kbn = '2' THEN sd.sad_sale_proceeds_credit ELSE 0 END) AS sal_deposit_credit_sum2 " +
		",SUM(CASE WHEN sd.gds_sales_kbn = '2' THEN sd.sad_sale_proceeds_ticket ELSE 0 END) AS sal_deposit_ticket_sum2 " +
		",SUM(CASE WHEN sd.gds_sales_kbn = '2' THEN sd.sad_sale_proceeds_receivable ELSE 0 END) AS sal_deposit_receivable_sum2 " +
		// 合計
		",SUM(COALESCE(sd.sad_sale_proceeds_cash, 0)) AS sal_deposit_cash_sum3 " +
		",SUM(COALESCE(sd.sad_sale_proceeds_credit, 0)) AS sal_deposit_credit_sum3 " +
		",SUM(COALESCE(sd.sad_sale_proceeds_ticket, 0)) AS sal_deposit_ticket_sum3 " +
		",SUM(COALESCE(sd.sad_sale_proceeds_receivable, 0)) AS sal_deposit_receivable_sum3 " +
		// 客数
		",COALESCE((SELECT SUM(sal_head_count) FROM sales " +
					"WHERE company_cd = /*companyCd*/ AND office_cd = /*officeCd*/ " +
						"AND sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
						"AND to_char(sal_open_date, '" + HmConst.FORMAT_YYYYMM + "') = d.monthly " +
			"), 0) AS sal_head_count " +
	"FROM ( " +
		"SELECT to_char(to_date(/*startDate*/, 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count) , '" + HmConst.FORMAT_YYYYMM + "') AS monthly " +
		"FROM days " +
		"WHERE to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * days_count) BETWEEN /*startDate*/ AND /*endDate*/ " +
		"GROUP BY monthly " +
	") d " +
	"LEFT JOIN ( " +
		"SELECT " +
			"to_char(s.sal_open_date ,'yyyy/MM') as monthly " +
			",s.company_cd " +
			",s.office_cd " +
			",s.sal_term_id " +
			",s.sales_no " +
			",s.sal_sale_proceeds " +
			",s.sal_sale_proceeds_cash " +
			",s.sal_sale_proceeds_credit " +
			",s.sal_sale_proceeds_ticket " +
			",s.sal_sale_proceeds_receivable " +
			",sd.sales_details_no " +
			",sd.sad_sale_proceeds " +
			",sd.sad_sale_proceeds_cash " +
			",sd.sad_sale_proceeds_credit " +
			",sd.sad_sale_proceeds_ticket " +
			",sd.sad_sale_proceeds_receivable " +
			",gop.gds_sales_kbn " +
		"FROM " +
			"sales s " +
		"INNER JOIN " +
			"sales_details sd " +
		"ON " +
				"sd.company_cd = s.company_cd " +
			"AND sd.office_cd = s.office_cd " +
			"AND sd.sad_term_id = s.sal_term_id " +
			"AND sd.sales_no = s.sales_no " +
		"INNER JOIN " +
			"(SELECT gop1.* " +
			"FROM goods_of_period gop1 " +
			"INNER JOIN ( " +
				"SELECT company_cd, gds_goods_id, MAX(op_start_date) AS op_start_date " +
				"FROM goods_of_period " +
				"GROUP BY company_cd, gds_goods_id ) gop2 " +
			"ON gop1.company_cd = gop2.company_cd " +
			"AND gop1.gds_goods_id = gop2.gds_goods_id " +
			"AND gop1.op_start_date = gop2.op_start_date ) gop " +
		"ON " +
				"gop.company_cd = s.company_cd " +
			"AND gop.gds_goods_id = sd.sad_goods_id " +
		"WHERE " +
				"s.company_cd = /*companyCd*/ " +
			"AND s.office_cd = /*officeCd*/ " +
			"AND sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
//			"AND s.sal_head_count <> 0 " +
			"AND s.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
	") sd " +
		"ON d.monthly = sd.monthly " +
	"GROUP BY d.monthly " +
	"ORDER BY d.monthly ";

	/**
	 * 技術・店販別売上明細情報取得
	 * @author kakuta
	 * @return
	 */
	@Sql(
			SalesTechSellDao.TECH_SELL_DAILY
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<SalesTechSellDto> selectTechSellDaily( Integer companyCd, Integer officeCd, Date startDate, Date endDate );

	/**
	 * 技術・店販別売上合計情報取得
	 * @author kakuta
	 * @return
	 */
	@Sql(
		"SELECT SUM(s.sal_deposit_cash_sum1 + s.sal_deposit_credit_sum1 + s.sal_deposit_ticket_sum1 + s.sal_deposit_receivable_sum1) AS sales_tech_all, " +
			"SUM(s.sal_deposit_cash_sum2 + s.sal_deposit_credit_sum2 + s.sal_deposit_ticket_sum2 + s.sal_deposit_receivable_sum2) AS sales_sell_all, " +
			"SUM(s.sal_deposit_cash_sum3 + s.sal_deposit_credit_sum3 + s.sal_deposit_ticket_sum3 + s.sal_deposit_receivable_sum3) AS  sales_total_all, " +
			"SUM(s.sal_deposit_cash_sum1) AS sales_tech_cash_all, " +
			"SUM(s.sal_deposit_credit_sum1) AS sales_tech_credit_all, " +
			"SUM(s.sal_deposit_ticket_sum1) AS sales_tech_ticket_all, " +
			"SUM(s.sal_deposit_receivable_sum1) AS sales_tech_receivable_all, " +
			"SUM(s.sal_deposit_cash_sum2) AS sales_sell_cash_all, " +
			"SUM(s.sal_deposit_credit_sum2) AS sales_sell_credit_all, " +
			"SUM(s.sal_deposit_ticket_sum2) AS sales_sell_ticket_all, " +
			"SUM(s.sal_deposit_receivable_sum2) AS sales_sell_receivable_all, " +
			"SUM(s.sal_deposit_cash_sum3) AS  sales_total_cash_all, " +
			"SUM(s.sal_deposit_credit_sum3) AS  sales_total_credit_all, " +
			"SUM(s.sal_deposit_ticket_sum3) AS  sales_total_ticket_all, " +
			"SUM(s.sal_deposit_receivable_sum3) AS  sales_total_receivable_all, " +
			"SUM(COALESCE(s.sal_head_count, 0)) AS sal_head_count " +
		"FROM (" + SalesTechSellDao.TECH_SELL_DAILY + ") s "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public SalesTechSellDto selectTechSellAllDaily( Integer companyCd, Integer officeCd, Date startDate, Date endDate );

	/**
	 * 技術・店販別売上明細情報取得
	 * @author kakuta
	 * @return
	 */
	@Sql(
			SalesTechSellDao.TECH_SELL_MONTHLY
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<SalesTechSellDto> selectTechSellMonthly( Integer companyCd, Integer officeCd, Date startDate, Date endDate );

	/**
	 * 技術・店販別売上合計情報取得
	 * @author kakuta
	 * @return
	 */
	@Sql(
		"SELECT SUM(s.sal_deposit_cash_sum1 + s.sal_deposit_credit_sum1 + s.sal_deposit_ticket_sum1 + s.sal_deposit_receivable_sum1) AS sales_tech_all, " +
			"SUM(s.sal_deposit_cash_sum2 + s.sal_deposit_credit_sum2 + s.sal_deposit_ticket_sum2 + s.sal_deposit_receivable_sum2) AS sales_sell_all, " +
			"SUM(s.sal_deposit_cash_sum3 + s.sal_deposit_credit_sum3 + s.sal_deposit_ticket_sum3 + s.sal_deposit_receivable_sum3) AS  sales_total_all, " +
			"SUM(s.sal_deposit_cash_sum1) AS sales_tech_cash_all, " +
			"SUM(s.sal_deposit_credit_sum1) AS sales_tech_credit_all, " +
			"SUM(s.sal_deposit_ticket_sum1) AS sales_tech_ticket_all, " +
			"SUM(s.sal_deposit_receivable_sum1) AS sales_tech_receivable_all, " +
			"SUM(s.sal_deposit_cash_sum2) AS sales_sell_cash_all, " +
			"SUM(s.sal_deposit_credit_sum2) AS sales_sell_credit_all, " +
			"SUM(s.sal_deposit_ticket_sum2) AS sales_sell_ticket_all, " +
			"SUM(s.sal_deposit_receivable_sum2) AS sales_sell_receivable_all, " +
			"SUM(s.sal_deposit_cash_sum3) AS  sales_total_cash_all, " +
			"SUM(s.sal_deposit_credit_sum3) AS  sales_total_credit_all, " +
			"SUM(s.sal_deposit_ticket_sum3) AS  sales_total_ticket_all, " +
			"SUM(s.sal_deposit_receivable_sum3) AS  sales_total_receivable_all, " +
			"SUM(COALESCE(s.sal_head_count, 0)) AS sal_head_count " +
		"FROM (" + SalesTechSellDao.TECH_SELL_MONTHLY + ") s "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public SalesTechSellDto selectTechSellAllMonthly( Integer companyCd, Integer officeCd, Date startDate, Date endDate );
}
