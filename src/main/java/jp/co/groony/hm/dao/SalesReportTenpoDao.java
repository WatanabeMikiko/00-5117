/**
 * 店舗ごと帳票
 */
package jp.co.groony.hm.dao;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DiscountTicketDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.SalesCreditDto;
import jp.co.groony.hm.dto.SalesCtualExpenseGoodsSaleKbnDailySummaryDto;
import jp.co.groony.hm.dto.SalesGoodsWorkDailySummaryDto;
import jp.co.groony.hm.dto.SalesReportTenpoDto;
import jp.co.groony.hm.dto.SalesTicketDto;
import jp.co.groony.hm.dto.SpecialDiscountDto;

/**
 * 店舗ごと帳票出力用Dao
 *
 * @author abe
 */
@S2Dao(bean=SalesReportTenpoDto.class)
public interface SalesReportTenpoDao {
	// 技術指名＆フリー件数＆売上取得
	@Sql(
		"SELECT " +
				"count(distinct staf.sales_no) count, " +
			//	TODO:staf.sale_proceeds - sad.sad_use_charge では、複数スタッフがついた売上はn倍のチャージ利用額が引かれる
			//	"COALESCE(SUM(CASE WHEN rs.nominate_flg = true THEN COALESCE (staf.sale_proceeds,0) - COALESCE (sad.sad_use_charge,0) END),0) nominate_sales, " +
				"COALESCE(SUM(CASE WHEN rs.nominate_flg = true THEN COALESCE (staf.sale_proceeds,0) - COALESCE (staf.sale_proceeds_charge,0) END),0) nominate_sales, " +
			//	"COALESCE(SUM(CASE WHEN rs.nominate_flg = false OR rs.nominate_flg IS NULL THEN COALESCE (staf.sale_proceeds,0) - COALESCE (sad.sad_use_charge,0) END),0) free_price " +
				"COALESCE(SUM(CASE WHEN rs.nominate_flg = false OR rs.nominate_flg IS NULL THEN COALESCE (staf.sale_proceeds,0) - COALESCE (staf.sale_proceeds_charge,0) END),0) free_price " +
			"FROM " +
				"sales_staff staf " +
			"LEFT OUTER JOIN " +
				"sales_details sad " +
			"ON " +
				"staf.company_cd = sad.company_cd AND " +
				"staf.office_cd = sad.office_cd AND " +
				"staf.term_id = sad.sad_term_id AND " +
				"staf.sales_no = sad.sales_no AND " +
				"staf.sales_details_no = sad.sales_details_no " +
			"LEFT OUTER JOIN " +
				"reservation rv " +
			"ON " +
				"rv.company_cd = staf.company_cd AND " +
				"rv.sal_office_cd = staf.office_cd AND " +
				"rv.sal_term_id = staf.term_id AND " +
				"rv.sales_no = staf.sales_no AND " +
				"rv.sales_no = staf.sales_no " +
			"LEFT OUTER JOIN " +
				"reservation_staff rs " +
			"ON " +
				"rs.company_cd = rv.company_cd AND " +
				"rs.office_cd = rv.office_cd AND " +
				"rs.term_id = rv.term_id AND " +
				"rs.reservation_cd = rv.reservation_cd AND " +
				"rs.ha_user_id = staf.ha_user_id " +
			"LEFT OUTER JOIN " +
				"sales sal " +
			"ON " +
				"sal.company_cd = staf.company_cd AND " +
				"sal.office_cd = staf.office_cd AND " +
				"sal.sal_term_id = staf.term_id AND " +
				"sal.sales_no = staf.sales_no " +
			"INNER JOIN " +
				"( " +
				"SELECT " +
					"DISTINCT ON " +
					"(company_cd,gds_goods_id) company_cd, " +
					"gds_goods_id, " +
					"gds_report_kbn, " +
					"op_start_date AS op_start_date " +
				"FROM " +
					"goods_of_period " +
				"WHERE " +
					"company_cd = /*companyCd*/310  " +
				"ORDER BY " +
					"company_cd, " +
					"gds_goods_id, " +
					"op_start_date DESC " +
				") gop ON " +
				"gop.company_cd = sad.company_cd AND											/*	会社コード							*/ " +
				"gop.gds_goods_id = sad.sad_goods_id AND										/*	商品ID								*/ " +
				"gop.gds_report_kbn = /*@jp.co.groony.hm.HmConst@GDS_REPORT_KBN_OTHER*/'0'		/*	帳票区分：0(その他)					*/ " +
			"WHERE " +
				"sad.company_cd = /*companyCd*/310 AND " +
				"sad.office_cd = /*officeCd*/294 AND " +
				"sal.sal_returned_flg = /*@jp.co.groony.hm.HmConst@POS_RETURNED_SAL*/'0' AND	/*	返品伝票区分(購入データ) 返品は除く	*/ " +
				"sal.sal_company_sales_flag = false AND											/* 社販フラグ：false(社販以外)			*/ " +
				"sad.sad_open_date >= /*startDate*/'2014-05-03 00:00:00' AND " +
				"sad.sad_open_date <= /*endDate*/'2014-05-03 00:00:00' AND " +
				"sad.sad_sales_kbn = /*@jp.co.groony.hm.HmConst@GOODS_SALES_KBN_TECH*/'1' AND	/*	売上区分：1(技術)					*/ " +
				"sad.sad_ticket_kbn = /*@jp.co.groony.hm.HmConst@GDS_TICKET_KBN_NOT_TICKET*/'0'	/*	販売時チケット区分：0(チケット以外)	*/ "
			)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<Map<String, Long>> selectCountAndSalesOfNominateAndFreeTechRange(Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate);

	// 新規/リピート毎件数＆売上取得
	@Sql(
		"SELECT " +
			"company_cd, " +
			"office_cd, " +
			"customer, " +
			"SUM(customerCount) customerCount, " +
			"SUM(customerSales) customerSales " +
		"FROM  " +
			"(SELECT " +
				"sal.company_cd, " +
				"sal.office_cd, " +
				"CASE WHEN salF.company_cd IS NOT NULL THEN 'firstCustomer' ELSE 'repeatCustomer' END customer, " +
				"CASE WHEN salF.company_cd IS NOT NULL THEN COALESCE(sal.sal_head_count,0) ELSE COALESCE(sal.sal_head_count,0) END AS customerCount , " +
				"CASE WHEN salF.company_cd IS NOT NULL THEN COALESCE(sal.sal_sale_proceeds,0) ELSE COALESCE(sal.sal_sale_proceeds,0) END AS customerSales " +
			"FROM " +
				"sales sal " +
			"LEFT OUTER JOIN " +
				"(SELECT DISTINCT ON(sal_kaiin_no,company_cd,office_cd) " +
					"sal_kaiin_no, " +
					"company_cd, " +
					"office_cd, " +
					"sal.sal_sales_date, " +
					"sales_no, " +
					"sal_returned_flg " +
				"FROM " +
					"sales sal " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/310 " +
					"AND sal.office_cd = /*officeCd*/294 " +
					"AND sal.sal_returned_flg = /*@jp.co.groony.hm.HmConst.POS_RETURNED_SAL*/'0'  /* 返品伝票区分(購入データ) 返品は除く */ " +
					"AND sal.sal_company_sales_flag = false /* 社販フラグ：false(社販以外) */ " +
					"AND sal.sal_kaiin_no IS NOT NULL " +
				"ORDER BY " +
					"sal_kaiin_no, " +
					"company_cd, " +
					"office_cd, " +
					"sal.sal_sales_date asc) salF " +
			"ON " +
				"salF.company_cd = sal.company_cd " +
				"AND salF.office_cd = sal.office_cd " +
				"AND salF.sal_returned_flg = sal.sal_returned_flg " +
				"AND salF.sales_no = sal.sales_no " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/310 " +
				"AND sal.office_cd = /*officeCd*/294 " +
				"AND sal.sal_returned_flg = /*@jp.co.groony.hm.HmConst.POS_RETURNED_SAL*/'0'  /* 返品伝票区分(購入データ) 返品は除く */ " +
				"AND sal.sal_company_sales_flag = false  /* 社販フラグ：false(社販以外) */ " +
				"AND sal.sal_open_date >= /*startDate*/'2014-05-03 00:00:00' " +
				"AND sal.sal_open_date <= /*endDate*/'2014-05-03 00:00:00' " +
				"AND sal.sal_kaiin_no IS NOT NULL) sal " +
			"GROUP BY " +
				"company_cd, " +
				"office_cd, " +
				"customer "
			)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<Map<String, Long>> selectNewOrRepeatCustomerPerCountAndSalesRange(Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate);

	// 性別毎件数＆売上取得
	@Sql(
		"SELECT " +
			"company_cd, " +
			"office_cd, " +
			"sex, " +
			"SUM(sex_count) sex_count, " +
			"SUM(sex_sales) sex_sales " +
		"FROM " +
			"(SELECT " +
				"sal.company_cd, " +
				"sal.office_cd, " +
				"CASE WHEN kok.kya_sex = '1' THEN 'male' " +
					"WHEN kok.kya_sex = '2' THEN 'female' " +
					"ELSE 'other' END AS sex, " +
				"CASE WHEN kok.kya_sex = '1' THEN COUNT(1) " +
					"WHEN kok.kya_sex = '2' THEN COUNT(1) " +
					"ELSE COUNT(1) END AS sex_count, " +
				"CASE WHEN kok.kya_sex = '1' THEN COALESCE(SUM(sal.sal_sale_proceeds), 0) " +
					"WHEN kok.kya_sex = '2' THEN COALESCE(SUM(sal.sal_sale_proceeds), 0) " +
					"ELSE COALESCE(SUM(sal.sal_sale_proceeds), 0) END AS sex_sales " +
			"FROM " +
				"sales sal " +
			"INNER JOIN kokyaku kok " +
			"ON kok.company_cd = sal.company_cd " +
				"AND kok.kya_kaiin_no = sal.sal_kaiin_no " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/310 " +
				"AND sal.office_cd = /*officeCd*/294 " +
				"AND sal.sal_returned_flg = /*@jp.co.groony.hm.HmConst.POS_RETURNED_SAL*/'0' " +
				"AND sal.sal_company_sales_flag = false " +
				"AND sal.sal_open_date >= /*startDate*/'2014-05-03 00:00:00' " +
				"AND sal.sal_open_date <= /*endDate*/'2014-05-03 00:00:00' " +
			"GROUP BY sal.company_cd, sal.office_cd, kok.kya_sex) sales " +
		"GROUP BY company_cd, office_cd, sex "
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<Map<String, Long>> selectSexPerCountAndSalesRange(Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate);


//### 1.3  売上項目別内訳
	/**
	 * 指定された店舗の日別 総売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 総売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sal.sal_sale_proceeds), 0) AS total_sale_proceeds, " +
			"COALESCE(SUM(sal.sal_settlement_fee), 0) AS total_settlement_fee, " +
			"COALESCE(SUM(sal.sal_postage), 0) AS total_postage " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Map<String, Long> selectTotalSalesDays( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された期間の店舗別 総売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 総売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sal.sal_sale_proceeds) ,0) AS total_sale_proceeds, " +
			"COALESCE(SUM(sal.sal_settlement_fee), 0) AS total_settlement_fee, " +
			"COALESCE(SUM(sal.sal_postage), 0) AS total_postage " +
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/'00000000' " +
			"AND sal.sal_open_date <= /*endDate*/ "
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Map<String, Long> selectTotalSalesRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された店舗の日別 指名技術売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 指名技術売上金額
	 */
	@Sql(
		// 複数の担当者がいる場合は全員が指名されたとは限らないためスタッフ売上(sales_staff)の売上金額(sale_proceeds)から算出する。
		// スタッフ売上の売上金額にはチャージチケット利用分も含まれるため減算する。
		"SELECT " +
		//	TODO:staf.sale_proceeds - sad.sad_use_charge では、複数スタッフがついた売上はn倍のチャージ利用額が引かれる
		//	"COALESCE(SUM(staf.sale_proceeds) ,0) - COALESCE(SUM(sad.sad_use_charge) ,0) AS nominate_sales " +
			"COALESCE(SUM(staf.sale_proceeds) ,0) - COALESCE(SUM(staf.sale_proceeds_charge) ,0) AS nominate_sales, " +
			"COALESCE(SUM(staf.consumption_tax) ,0) nominate_sales_tax " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN hmma02103_stask_sales_details_temp sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
		"INNER JOIN hmma02103_stask_goods_of_period_temp gop " +
			"ON gop.company_cd = sal.company_cd " +
			"AND gop.gds_goods_id = sad.sad_goods_id " +
			"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
//			"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
//			"AND gop.op_end_date > sal.sal_sales_date " +	// 売上日時 が 期間化終了日時 より前
		"INNER JOIN hmma02103_stask_reservation_temp rsv " +
			"ON rsv.company_cd = sal.company_cd " +
			"AND rsv.sal_office_cd = sal.office_cd " +	// 会計したオフィスコード
			"AND rsv.sal_term_id = sal.sal_term_id " +	// 会計した端末ID
			"AND rsv.sales_no = sal.sales_no " +	// 会計したレシート番号
		"INNER JOIN hmma02103_stask_reservation_staff_temp rss " +
			"ON rss.company_cd = rsv.company_cd  " +
			"AND rss.office_cd = rsv.office_cd " +	// 会計したオフィスコード
			"AND rss.term_id = rsv.term_id " +	// 会計した端末ID
			"AND rss.reservation_cd = rsv.reservation_cd " +
			"AND rss.nominate_flg = true " +	// 指名フラグ:true(指名)
		"INNER JOIN hmma02103_stask_sales_staff_temp staf " +
			"ON staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd  " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +
			"AND staf.ha_user_id = rss.ha_user_id " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date = /*date*/ "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Map<String, Long> selectNominateSalesDaysTax( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗別 指名技術売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 指名技術売上金額
	 */
	@Sql(
		// 複数の担当者がいる場合は全員が指名されたとは限らないためスタッフ売上(sales_staff)の売上金額(sale_proceeds)から算出する。
		// スタッフ売上の売上金額にはチャージチケット利用分も含まれるため減算する。
		"SELECT " +
		//	TODO:staf.sale_proceeds - sad.sad_use_charge では、複数スタッフがついた売上はn倍のチャージ利用額が引かれる
		//	"COALESCE(SUM(staf.sale_proceeds) ,0) - COALESCE(SUM(sad.sad_use_charge) ,0) AS nominate_sales " +
			"COALESCE(SUM(staf.sale_proceeds) ,0) - COALESCE(SUM(staf.sale_proceeds_charge) ,0) AS nominate_sales " +
		"FROM " +
			"sales sal " +
		"INNER JOIN " +
				"sales_details sad " +
			"ON sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
		"INNER JOIN " +
			"(" +
			"SELECT gop1.* " +
			"FROM goods_of_period gop1 " +
			"INNER JOIN (" +
				"SELECT company_cd,gds_goods_id,MAX(op_start_date) AS op_start_date " +
				"FROM goods_of_period " +
				"WHERE company_cd = /*companyCd*/ " +
				"GROUP BY company_cd,gds_goods_id " +
				") gop2 " +
				"ON gop1.company_cd = gop2.company_cd " +
				"AND gop1.gds_goods_id = gop2.gds_goods_id " +
				"AND gop1.op_start_date = gop2.op_start_date " +
			") gop " +
			"ON gop.company_cd = sal.company_cd " +
			"AND gop.gds_goods_id = sad.sad_goods_id " +
			"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
//			"AND gop.op_start_date <= sal.sal_sales_date " +
//			"AND gop.op_end_date > sal.sal_sales_date " +
		"INNER JOIN " +
				"reservation rsv " +
			"ON rsv.company_cd = sal.company_cd " +
			"AND rsv.sal_office_cd = sal.office_cd " +
			"AND rsv.sal_term_id = sal.sal_term_id " +
			"AND rsv.sales_no = sal.sales_no " +
		"INNER JOIN " +
				"reservation_staff rss " +
			"ON rss.company_cd = rsv.company_cd " +
			"AND rss.office_cd = rsv.office_cd " +
			"AND rss.term_id = rsv.term_id " +
			"AND rss.reservation_cd = rsv.reservation_cd " +
			"AND rss.nominate_flg = true " +
		"INNER JOIN " +
				"sales_staff staf " +
			"ON staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +
			"AND staf.ha_user_id = rss.ha_user_id " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectNominateSalesRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 指名料金売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 指名料金売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS nominate_price, " +
			"COALESCE(SUM(sad.consumption_tax), 0) AS nominate_price_tax " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN hmma02103_stask_sales_details_temp sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
		"INNER JOIN hmma02103_stask_goods_of_period_temp gop " +
			"ON gop.company_cd = sal.company_cd " +
			"AND gop.gds_goods_id = sad.sad_goods_id " +
			"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_NOMINATE_FEE + "' " +		// 帳票区分：1(指名料)
//			"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
//			"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date = /*date*/ "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Map<String, Long> selectNominatePriceDaysTax( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗別 指名料金売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 指名料金売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sad.sad_sale_proceeds) ,0) AS nominate_price " +
		"FROM " +
			"sales sal " +
		"INNER JOIN " +
				"sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
		"INNER JOIN (" +
			"SELECT gop1.* " +
			"FROM goods_of_period gop1 " +
			"INNER JOIN (" +
				"SELECT company_cd,gds_goods_id,MAX(op_start_date) AS op_start_date " +
				"FROM  goods_of_period " +
				"WHERE company_cd = /*companyCd*/ " +
				"GROUP BY company_cd,gds_goods_id " +
				") gop2 " +
				"ON gop1.company_cd = gop2.company_cd " +
				"AND gop1.gds_goods_id = gop2.gds_goods_id " +
				"AND gop1.op_start_date = gop2.op_start_date " +
			") gop " +
			"ON  gop.company_cd = sal.company_cd " +
			"AND gop.gds_goods_id = sad.sad_goods_id " +
			"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_NOMINATE_FEE + "' " +		// 帳票区分：1(指名料)
//			"AND gop.op_start_date <= sal.sal_sales_date " +
//			"AND gop.op_end_date > sal.sal_sales_date " +
		"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectNominatePriceRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 フリー技術売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return フリー技術売上金額
	 */
	@Sql(
		// 複数の担当者がいる場合は全員が指名されたとは限らないためスタッフ売上(sales_staff)の売上金額(sale_proceeds)から算出する。
		// スタッフ売上の売上金額にはチャージチケット利用分も含まれるため減算する。
		"SELECT " +
		//	TODO:staf.sale_proceeds - sad.sad_use_charge では、複数スタッフがついた売上はn倍のチャージ利用額が引かれる
		//	"COALESCE(SUM(staf.sale_proceeds) ,0) - COALESCE(SUM(sad.sad_use_charge) ,0) AS free_price " +
			"COALESCE(SUM(staf.sale_proceeds) ,0) - COALESCE(SUM(staf.sale_proceeds_charge) ,0) AS free_price, " +
			"COALESCE(SUM(staf.consumption_tax) ,0) AS free_price_tax " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN hmma02103_stask_sales_details_temp sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
		"INNER JOIN hmma02103_stask_goods_of_period_temp gop " +
			"ON gop.company_cd = sal.company_cd " +
			"AND gop.gds_goods_id = sad.sad_goods_id " +
			"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
//			"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
//			"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

		"INNER JOIN " +
		"( " +
			"SELECT " +
				"ss.*, " +
				"COALESCE(rs.nominate_flg, FALSE) AS nominate_flg " +
			"FROM " +
				"hmma02103_stask_sales_staff_temp ss " +
			"INNER JOIN " +
				"hmma02103_stask_reservation_temp rv " +
			"ON " +
				"rv.company_cd = ss.company_cd " +
				"AND rv.sal_office_cd = ss.office_cd " +
				"AND rv.sal_term_id = ss.term_id " +
				"AND rv.sales_no = ss.sales_no " +
			"LEFT JOIN " +
				"hmma02103_stask_reservation_staff_temp rs " +
			"ON " +
				"rs.company_cd = rv.company_cd " +
				"AND rs.office_cd = rv.office_cd " +
				"AND rs.term_id = rv.term_id " +
				"AND rs.reservation_cd = rv.reservation_cd " +
				"AND rs.ha_user_id = ss.ha_user_id " +
			"WHERE " +
				"ss.company_cd = /*companyCd*/ " +
			"UNION ALL " +
			"SELECT " +
				"ss.*, " +
				"FALSE AS nominate_flg " +
			"FROM " +
				"hmma02103_stask_sales_staff_temp ss " +
			"WHERE " +
				"ss.company_cd = /*companyCd*/ " +
			"AND " +
				"NOT EXISTS ( " +
					"SELECT * FROM hmma02103_stask_reservation_temp rv " +
					"WHERE rv.company_cd = ss.company_cd " +
					"AND rv.sal_office_cd = ss.office_cd " +
					"AND rv.sal_term_id = ss.term_id " +
					"AND rv.sales_no = ss.sales_no ) " +
		") staf " +
		"ON " +
			"staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +
			"AND staf.nominate_flg = FALSE " +

		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date = /*date*/ "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Map<String, Long> selectFreeSalesDaysTax( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗別 フリー料金売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return フリー技術売上金額
	 */
	@Sql(
		// 複数の担当者がいる場合は全員が指名されたとは限らないためスタッフ売上(sales_staff)の売上金額(sale_proceeds)から算出する。
		// スタッフ売上の売上金額にはチャージチケット利用分も含まれるため減算する。
		"SELECT " +
		//	TODO:staf.sale_proceeds - sad.sad_use_charge では、複数スタッフがついた売上はn倍のチャージ利用額が引かれる
		//	"COALESCE(SUM(staf.sale_proceeds) ,0) - COALESCE(SUM(sad.sad_use_charge) ,0) AS free_price " +
			"COALESCE(SUM(staf.sale_proceeds) ,0) - COALESCE(SUM(staf.sale_proceeds_charge) ,0) AS free_price " +
		"FROM " +
			"sales sal " +
		"INNER JOIN " +
				"sales_details sad " +
			"ON sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
		"INNER JOIN (" +
			"SELECT gop1.* " +
			"FROM goods_of_period gop1 " +
			"INNER JOIN (" +
				"SELECT company_cd,gds_goods_id,MAX(op_start_date) AS op_start_date " +
				"FROM goods_of_period " +
				"WHERE company_cd = /*companyCd*/ " +
				"GROUP BY company_cd,gds_goods_id " +
				") gop2 " +
				"ON gop1.company_cd = gop2.company_cd " +
				"AND gop1.gds_goods_id = gop2.gds_goods_id " +
				"AND gop1.op_start_date = gop2.op_start_date " +
			") gop " +
			"ON gop.company_cd = sal.company_cd " +
			"AND gop.gds_goods_id = sad.sad_goods_id " +
			"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
//			"AND gop.op_start_date <= sal.sal_sales_date " +
//			"AND gop.op_end_date > sal.sal_sales_date " +
		"INNER JOIN " +
		"( " +
			"SELECT " +
				"ss.* " +
				",COALESCE (rs.nominate_flg ,FALSE) AS nominate_flg " +
			"FROM " +
				"sales_staff ss " +
			"INNER JOIN " +
					"reservation rv " +
				"ON rv.company_cd = ss.company_cd " +
				"AND rv.sal_office_cd = ss.office_cd " +
				"AND rv.sal_term_id = ss.term_id " +
				"AND rv.sales_no = ss.sales_no " +
			"LEFT JOIN " +
					"reservation_staff rs " +
				"ON rs.company_cd = rv.company_cd " +
				"AND rs.office_cd = rv.office_cd " +
				"AND rs.term_id = rv.term_id " +
				"AND rs.reservation_cd = rv.reservation_cd " +
				"AND rs.ha_user_id = ss.ha_user_id " +
			"WHERE " +
				"ss.company_cd = /*companyCd*/ " +
			"UNION ALL " +
			"SELECT " +
				"ss.*, " +
				"FALSE AS nominate_flg " +
			"FROM " +
				"sales_staff ss " +
			"WHERE " +
				"ss.company_cd = /*companyCd*/ " +
			"AND " +
				"NOT EXISTS ( " +
					"SELECT * FROM reservation rv " +
					"WHERE rv.company_cd = ss.company_cd " +
					"AND rv.sal_office_cd = ss.office_cd " +
					"AND rv.sal_term_id = ss.term_id " +
					"AND rv.sales_no = ss.sales_no ) " +
		") staf " +
			"ON staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +
			"AND staf.nominate_flg = FALSE " +
		"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectFreeSalesRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 入会金売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 入会金売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS entry_price, " +
			"COALESCE(SUM(sad.consumption_tax), 0) AS entry_price_tax " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN hmma02103_stask_sales_details_temp sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
		"INNER JOIN hmma02103_stask_goods_of_period_temp gop " +
			"ON gop.company_cd = sal.company_cd " +
			"AND gop.gds_goods_id = sad.sad_goods_id " +
			"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_ENTRANCE_FEE + "' " +		// 帳票区分：2(入会金)
//			"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
//			"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date = /*date*/ "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Map<String, Long> selectEntryPriceDaysTax( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された店舗の日別 解約料売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 解約料売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS entry_price, " +
			"COALESCE(SUM(sad.consumption_tax), 0) AS cancel_price_tax " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN hmma02103_stask_sales_details_temp sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
		"INNER JOIN hmma02103_stask_goods_of_period_temp gop " +
			"ON gop.company_cd = sal.company_cd " +
			"AND gop.gds_goods_id = sad.sad_goods_id " +
			"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_CANCELLATION_FEE + "' " +		// 帳票区分：3(解約料)
//			"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
//			"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date = /*date*/ "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Map<String, Long> selectCancellationPriceDaysTax( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗別 入会金売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 入会金売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sad.sad_sale_proceeds) ,0) AS entry_price " +
		"FROM " +
			"sales sal " +
		"INNER JOIN " +
				"sales_details sad " +
			"ON sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
		"INNER JOIN (" +
			"SELECT gop1.* " +
			"FROM goods_of_period gop1 " +
			"INNER JOIN (" +
				"SELECT company_cd,gds_goods_id,MAX(op_start_date) AS op_start_date " +
				"FROM goods_of_period " +
				"WHERE company_cd = /*companyCd*/ " +
				"GROUP BY company_cd,gds_goods_id " +
				") gop2 " +
				"ON gop1.company_cd = gop2.company_cd " +
				"AND gop1.gds_goods_id = gop2.gds_goods_id " +
				"AND gop1.op_start_date = gop2.op_start_date " +
			") gop " +
			"ON gop.company_cd = sal.company_cd " +
			"AND gop.gds_goods_id = sad.sad_goods_id " +
			"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_ENTRANCE_FEE + "' " +		// 帳票区分：2(入会金)
//			"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
//			"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前
		"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectEntryPriceRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された期間の店舗別 解約料売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 解約料売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sad.sad_sale_proceeds) ,0) AS entry_price " +
		"FROM " +
			"sales sal " +
		"INNER JOIN " +
				"sales_details sad " +
			"ON sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
		"INNER JOIN (" +
			"SELECT gop1.* " +
			"FROM goods_of_period gop1 " +
			"INNER JOIN (" +
				"SELECT company_cd,gds_goods_id,MAX(op_start_date) AS op_start_date " +
				"FROM goods_of_period " +
				"WHERE company_cd = /*companyCd*/ " +
				"GROUP BY company_cd,gds_goods_id " +
				") gop2 " +
				"ON gop1.company_cd = gop2.company_cd " +
				"AND gop1.gds_goods_id = gop2.gds_goods_id " +
				"AND gop1.op_start_date = gop2.op_start_date " +
			") gop " +
			"ON gop.company_cd = sal.company_cd " +
			"AND gop.gds_goods_id = sad.sad_goods_id " +
			"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_CANCELLATION_FEE + "' " +		// 帳票区分：2(入会金)
//			"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
//			"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前
		"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectCancellationPriceRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 店販売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 店販売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS store_sales, " +
			"COALESCE(SUM(sad.consumption_tax), 0) AS store_sales_tax " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN hmma02103_stask_sales_details_temp sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date = /*date*/ "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Map<String, Long> selectStoreSalesDaysTax( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗別 店販売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 店販売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sad.sad_sale_proceeds) ,0) AS store_sales " +
		"FROM " +
			"sales sal " +
		"INNER JOIN " +
				"sales_details sad " +
			"ON sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectStoreSalesRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 チケット販売売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return チケット販売売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS ticket_sales, " +
			"COALESCE(SUM(sad.consumption_tax), 0) AS ticket_sales_tax " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN hmma02103_stask_sales_details_temp sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date = /*date*/ "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Map<String, Long> selectTicketSalesDaysTax( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗別 チケット販売売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チケット販売売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sad.sad_sale_proceeds) ,0) AS ticket_sales " +
		"FROM " +
			"sales sal " +
		"INNER JOIN " +
				"sales_details sad " +
			"ON sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectTicketSalesRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 社販売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 社販売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sad.sad_sale_proceeds) ,0) AS company_sales, " +
			"COALESCE (SUM (sad.consumption_tax) ,0) AS company_sales_tax " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN " +
				"hmma02103_stask_sales_details_temp sad " +
			"ON sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = true " +		// 社販フラグ：true(社販)
			"AND sal.sal_open_date = /*date*/ "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Map<String, Long> selectCompanySalesDaysTax( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗別 社販売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 社販売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sad.sad_sale_proceeds) ,0) AS company_sales " +
		"FROM " +
			"sales sal " +
		"INNER JOIN " +
				"sales_details sad " +
			"ON sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = true " +		// 社販フラグ：true(社販)
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectCompanySalesRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


//### 1.4  顧客項目別内訳
	/**
	 * 指定された店舗の日別 新規客,リピート客売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 新規客,リピート客売上
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(firstCustomer),0) AS firstCustomerSales " +
			", COALESCE(SUM(firstCustomerTax),0) AS firstCustomerSalesTax " +
			", COALESCE(SUM(repeatCustomer),0) AS repeatCustomerSales " +
			", COALESCE(SUM(repeatCustomerTax),0) AS repeatCustomerSalesTax " +
		"FROM " +
		"( " +
			"SELECT " +
				"CASE WHEN salp.first_visit_flg = true THEN COALESCE(salp.sal_sale_proceeds,0) ELSE 0 END AS firstCustomer , " +
				"CASE WHEN salp.first_visit_flg = true THEN COALESCE(salp.sal_consumption_tax,0) ELSE 0 END AS firstCustomerTax , " +
				"CASE WHEN salp.first_visit_flg = false THEN COALESCE(salp.sal_sale_proceeds,0) ELSE 0 END AS repeatCustomer, " +
				"CASE WHEN salp.first_visit_flg = false THEN COALESCE(salp.sal_consumption_tax,0) ELSE 0 END AS repeatCustomerTax " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.* " +
					// TODO:「新規」の判断において返品が加味されていない<BR>
					// Ex) 売上１→売上２（売上１返品）→売上３のケースにおいて<BR>
					//     売上３は「新規」扱いとすべき<BR>
					",is_first_visit(sal.company_cd,sal.office_cd,sal.sal_term_id,sal.sales_no,sal.sal_kaiin_no,sal.sal_open_date) AS first_visit_flg " +
				"FROM hmma02103_stask_sales_temp sal " +
				"WHERE sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " +								// 社販フラグ：false(社販以外)
				"AND sal.sal_open_date = /*date*/ " +
				"AND sal.sal_kaiin_no IS NOT NULL " +
			") salp " +
		") sales "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public SalesReportTenpoDto selectRepeatSalesDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗別 新規客,リピート客売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 新規客,リピート客売上
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (firstCustomer) ,0) AS firstCustomerSales " +
			",COALESCE (SUM (repeatCustomer) ,0) AS repeatCustomerSales " +
		"FROM " +
		"( " +
			"SELECT " +
				"CASE WHEN salp.first_visit_flg = true THEN COALESCE (salp.sal_sale_proceeds ,0) ELSE 0 END AS firstCustomer " +
				",CASE WHEN salp.first_visit_flg = false THEN COALESCE (salp.sal_sale_proceeds ,0) ELSE 0 END AS repeatCustomer " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.* " +
					",COALESCE (( " +
						"SELECT " +
							"CASE WHEN salF.company_cd = sal.company_cd AND salF.office_cd = sal.office_cd AND salF.sales_no = sal.sales_no THEN true ELSE false END "+
						"FROM (" + // 返品を除外した売上一覧(sal_returned_flgは未使用になっている)
							// TODO:「新規」の判断において返品が加味されていない<BR>
							// Ex) 売上１→売上２（売上１返品）→売上３のケースにおいて<BR>
							//     売上３は「新規」扱いとすべき<BR>
							"SELECT sal.* " +
							"FROM sales sal " +

							"LEFT JOIN(" +
								"SELECT " +
									"company_cd AS company_cd, " +
									"sal_returned_office_cd AS office_cd, " +
									"sal_returned_term_id AS sal_term_id, " +
									"sal_returned_resheet_no AS sales_no " +
								"FROM sales " +
								"WHERE company_cd = /*companyCd*/ " +
								"AND office_cd = /*officeCd*/ " +
								"AND sal_returned_office_cd <> 0 " +
							") r_sal " +
							"ON r_sal.company_cd = sal.company_cd " +
							"AND r_sal.office_cd = sal.office_cd " +
							"AND r_sal.sal_term_id = sal.sal_term_id " +
							"AND r_sal.sales_no = sal.sales_no " +

							"WHERE sal.company_cd = /*companyCd*/ " +
							"AND sal.office_cd = /*officeCd*/ " +
							"AND sal.sal_returned_office_cd = 0 " +	// 返品そのものの売上でないこと
							"AND r_sal.sales_no IS NULL " +			// 返品された売上でないこと
						") salF " +
						"WHERE salF.company_cd = sal.company_cd " +
						"AND salF.office_cd = sal.office_cd " +
						"AND salF.sal_returned_flg = sal.sal_returned_flg " +
						"AND salF.sal_kaiin_no = sal.sal_kaiin_no " +
						"ORDER BY salF.sal_sales_date ASC LIMIT 1 " +
						") ,true) AS first_visit_flg " +
				"FROM sales sal " +
				"WHERE sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
				"AND sal.sal_kaiin_no IS NOT NULL " +
			") salp " +
		") sales "
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public SalesReportTenpoDto selectRepeatSalesRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 女性客売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 女性客売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(case when kok.kya_sex = '" + HmConst.SEX_WOMAN + "' then sal.sal_sale_proceeds else 0 end), 0) AS sex_female_sales, " +
			"COALESCE(SUM(case when kok.kya_sex = '" + HmConst.SEX_WOMAN + "' then sal.sal_consumption_tax else 0 end), 0) AS sex_female_sales_tax, " +
			"COALESCE(SUM(case when kok.kya_sex = '" + HmConst.SEX_MAN + "' then sal.sal_sale_proceeds else 0 end), 0) AS sex_man_sales, " +
			"COALESCE(SUM(case when kok.kya_sex = '" + HmConst.SEX_MAN + "' then sal.sal_consumption_tax else 0 end), 0) AS sex_man_sales_tax " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN kokyaku kok " +
			"ON  kok.company_cd = sal.company_cd " +
			"AND kok.kya_kaiin_no = sal.sal_kaiin_no " +
			"AND (kok.kya_sex = '" + HmConst.SEX_WOMAN + "' or kok.kya_sex = '" + HmConst.SEX_MAN + "') " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +	// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date = /*date*/ " +
			"AND sal.sal_kaiin_no IS NOT NULL "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Map<String, Long> selectSexSalesDaysTax( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗別 女性客売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 女性客売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sal.sal_sale_proceeds) ,0) AS sex_female_sales " +
		"FROM " +
			"sales sal " +
		"INNER JOIN " +
				"kokyaku kok " +
			"ON kok.company_cd = sal.company_cd " +
			"AND kok.kya_kaiin_no = sal.sal_kaiin_no " +
			"AND kok.kya_sex = '" + HmConst.SEX_WOMAN + "' " +		// 性別：2(女性)
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +	// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ " +
			"AND sal.sal_kaiin_no IS NOT NULL "
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectSexFemaleSalesRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された期間の店舗別 男性客売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 男性客売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sal.sal_sale_proceeds) ,0) AS sex_man_sales " +
		"FROM " +
			"sales sal " +
		"INNER JOIN " +
				"kokyaku kok " +
			"ON kok.company_cd = sal.company_cd " +
			"AND kok.kya_kaiin_no = sal.sal_kaiin_no " +
			"AND kok.kya_sex = '" + HmConst.SEX_MAN + "' " +		// 性別：1(男性)
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +	// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ " +
			"AND sal.sal_kaiin_no IS NOT NULL "
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectSexManSalesRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 不明客売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 不明客売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa.sal_sale_proceeds), 0) AS sex_other_sales, " +
			"COALESCE(SUM(sa.sal_consumption_tax), 0) AS sex_other_sales_tax " +
		"FROM " +
		"( " +
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, kok.kya_sex " +
				"FROM " +
					"hmma02103_stask_sales_temp sal " +
				"INNER JOIN hmma02103_stask_sales_details_temp sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +

				"LEFT JOIN kokyaku kok " +
					"ON  kok.company_cd = sal.company_cd " +
					"AND kok.kya_kaiin_no = sal.sal_kaiin_no " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
					"AND sal.sal_open_date = /*date*/ " +
			") sa " +
			"WHERE " +
				"sa.kya_sex IS NULL " +
				"OR (sa.kya_sex <> '" + HmConst.SEX_MAN + "' AND sa.kya_sex <> '" + HmConst.SEX_WOMAN + "') " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") salkey " +

		"INNER JOIN hmma02103_stask_sales_temp sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Map<String, Long> selectSexOtherSalesDaysTax( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗別 不明客売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 不明客売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sa.sal_sale_proceeds) ,0) AS sex_other_sales " +
		"FROM " +
		"( " +
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, kok.kya_sex " +
				"FROM " +
					"sales sal " +
				"INNER JOIN " +
						"sales_details sad " +
					"ON sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
				"LEFT JOIN " +
						"kokyaku kok " +
					"ON kok.company_cd = sal.company_cd " +
					"AND kok.kya_kaiin_no = sal.sal_kaiin_no " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
					"AND sal.sal_open_date >= /*startDate*/ " +
					"AND sal.sal_open_date <= /*endDate*/ " +
			") sa " +
			"WHERE " +
				"sa.kya_sex IS NULL " +
				"OR (sa.kya_sex <> '" + HmConst.SEX_MAN + "' AND sa.kya_sex <> '" + HmConst.SEX_WOMAN + "') " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") salkey " +

		"INNER JOIN sales sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectSexOtherSalesRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された会社の日別 総売上 取得
	 * @param 会社コード
	 * @param 対象日付
	 * @return 総売上金額
	 */
	@Sql(
		"SELECT " +
			"SUM(sds.total_sales) AS total_sale_proceeds" +
		"FROM " +
			"sales_daily_summary sds " +
		"WHERE " +
			"sds.company_cd = /*companyCd*/ " +
			"AND sds.open_date = /*date*/ "
		)
	@Arguments( { "companyCd", "date" })
	public Map<String, Long> selectAllCompanyTotalSalesDays( Integer companyCd, Timestamp date );

	/**
	 * 指定された店舗の日別 売上金額[保険] 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 対象日付
	 * @return 総売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sales_amount_free), 0) ::bigint sales_amount_free, " +
			"COALESCE(SUM(sales_amount_insurance), 0) ::bigint sales_amount_insurance, " +
			"COALESCE(SUM(sales_amount_cali), 0) ::bigint sales_amount_cali, " +
			"COALESCE(SUM(sales_amount_workers_accident), 0) ::bigint sales_amount_workers_accident, " +
			"COALESCE(SUM(tech_sales_amount_free_cash), 0) ::bigint tech_sales_amount_free_cash, " +
			"COALESCE(SUM(tech_sales_amount_free_credit), 0) ::bigint tech_sales_amount_free_credit " +
			"FROM ( " +
				"SELECT " +
					"sd.sad_open_date, " +
					"CASE WHEN sd.medical_kbn = '1' THEN COALESCE(SUM(sd.sad_sale_proceeds), 0)  "
					+ "ELSE 0 END AS sales_amount_free, " +
					"CASE WHEN sd.medical_kbn = '2' THEN COALESCE(SUM(sd.sad_sale_proceeds), 0)  "
					+ "ELSE 0 END AS sales_amount_insurance, " +
					"CASE WHEN sd.medical_kbn = '3' THEN COALESCE(SUM(sd.sad_sale_proceeds), 0)  "
					+ "ELSE 0 END AS sales_amount_cali, " +
					"CASE WHEN sd.medical_kbn = '4' THEN COALESCE(SUM(sd.sad_sale_proceeds), 0)  "
					+ "ELSE 0 END AS sales_amount_workers_accident, " +
					"CASE WHEN sd.medical_kbn = '1' and sd.sad_sales_kbn = '1' THEN COALESCE(SUM(sd.sad_sale_proceeds_cash), 0) "
					+ "ELSE 0 END AS tech_sales_amount_free_cash, " +
					"CASE WHEN sd.medical_kbn = '1' and sd.sad_sales_kbn = '1' THEN COALESCE(SUM(sd.sad_sale_proceeds_credit), 0) "
					+ "ELSE 0 END AS tech_sales_amount_free_credit " +
					"FROM hmma02103_stask_sales_temp sal " +
					"INNER JOIN hmma02103_stask_sales_details_temp sd " +
						"ON sd.company_cd = sal.company_cd and sd.sad_open_date = sal.sal_open_date and sal.sales_no = sd.sales_no " +
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal_open_date = TO_DATE(/*openDate*/, 'YYYYMMDD') " +
					"GROUP BY sd.sad_open_date, sd.medical_kbn, sd.sad_sales_kbn) sales " +
				"GROUP BY sad_open_date "

		)
	@Arguments( { "companyCd", "officeCd", "openDate" })
	public Map<String, Long> selectSalesAmountInsurance(Integer companyCd, Integer officeCd, String openDate);

	/**
	 * 指定された店舗の日別 店販売上金額[自由][現金] 店販売上金額[自由][クレジット]取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 店販売上金額[自由][現金]
	 * @return 店販売上金額[自由][クレジット]
	 */
	@Sql(
		"SELECT " +
			"COALESCE(sum(t1.sad_sale_proceeds_cash), 0) AS sad_sale_proceeds_cash, " +
			"COALESCE(sum(t1.sad_sale_proceeds_credit), 0) AS sad_sale_proceeds_credit  " +
		"FROM( " +
			"SELECT sd.company_cd, sd.office_cd, sd.sad_term_id, sd.sales_no, sd.sad_sale_proceeds_cash, sd.sad_sale_proceeds_credit, count(t3.mk3) mk3 " +
			"FROM hmma02103_stask_sales_details_temp sd " +
			"JOIN ( " +
				"SELECT * " +
					"FROM( " +
						"SELECT company_cd, office_cd, sad_term_id, sales_no, sum(sad_sale_proceeds_cash) AS sad_sale_proceeds_cash, " +
						"sum(sad_sale_proceeds_credit) AS sad_sale_proceeds_credit, sum(mk3) AS mk3 " +
						"FROM ( " +
							"SELECT sad_sales_kbn, sad_goods_name, CASE WHEN sad_sales_kbn = '2' THEN 1 ELSE 0 END mk3, * " +
							"FROM hmma02103_stask_sales_details_temp " +
							"WHERE sad_open_date BETWEEN /*openDate*/ AND /*openDate*/ " +
						") t1 " +
					"GROUP BY company_cd, office_cd, sad_term_id, sales_no " +
					") t2 " +
					"WHERE mk3 > 0 " +
				") t3 " +
				"USING(company_cd, office_cd, sad_term_id, sales_no) " +

			"WHERE company_cd = /*companyCd*/ " +
				"and office_cd = /*officeCd*/ " +
				"and sad_sales_kbn = '2' " +
			"GROUP BY sd.company_cd, sd.office_cd, sd.sad_term_id, sd.sales_no, sd.sad_sale_proceeds_cash, sd.sad_sale_proceeds_credit, t3.mk3 " +
		") t1 "

		)
	@Arguments( { "companyCd", "officeCd", "openDate" })
	public Map<String, Long> selectSalesStoreCashCredit( Integer companyCd, Integer officeCd, String openDate);

	/**
	 * 指定された店舗の日別 延べ来院数(保険＋自由)来院数取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 延べ来院数(保険＋自由)来院数
	 */
	@Sql(
			  " SELECT COALESCE(COUNT(a.sal_kaiin_no), 0) ::bigint AS visitor_count_cali_other"
			+       ", COALESCE(SUM(a.sal_sale_proceeds), 0) ::bigint AS sales_amount_cali_other"
			+   " FROM ("
			+         " SELECT s.sal_kaiin_no"
			+               ", SUM(s.sal_sale_proceeds) AS sal_sale_proceeds"
			+           " FROM hmma02103_stask_sales_temp s"
			+          " WHERE s.company_cd = /*companyCd*/"
			+            " AND s.office_cd = /*officeCd*/"
			+            " AND s.sal_open_date = TO_DATE(/*openDate*/, 'YYYYMMDD')"
			+            " AND s.sal_returned_open_date IS NULL" // 返品を除外
			+            " AND s.sal_head_count > 0" // 売掛金支払・チケット解約を除く
			+            " AND NOT EXISTS (" // 返品元を除く
			+                            " SELECT 1"
			+                              " FROM sales z"
			+                             " WHERE z.company_cd = s.company_cd"
			+                               " AND z.sal_returned_office_cd = s.office_cd"
			+                               " AND z.sal_returned_term_id = s.sal_term_id"
			+                               " AND z.sal_returned_resheet_no = s.sales_no"
			+                            ")"
			+            " AND NOT EXISTS (" // 自賠責の商品購入者を除外する
			+                            " SELECT 1"
			+                              " FROM sales_details d"
			+                             " WHERE d.company_cd = s.company_cd"
			+                               " AND d.office_cd = s.office_cd"
			+                               " AND d.sad_term_id = s.sal_term_id"
			+                               " AND d.sales_no = s.sales_no"
			+                               " AND d.medical_kbn = '3'"
			+                            ")"
			+            " AND NOT EXISTS (" // 売掛金支払を除く
			+                            " SELECT 1"
			+                              " FROM hire_purchase_details h"
			+                             " WHERE h.company_cd = s.company_cd"
			+                               " AND h.receivable_office_cd = s.office_cd"
			+                               " AND h.receivable_term_id = s.sal_term_id"
			+                               " AND h.receivable_sales_no = s.sales_no"
			+                           " )"
			+            " AND NOT EXISTS (" // 売掛金支払(インポート)を除く
			+                            " SELECT 1"
			+                              " FROM hire_purchase_import_details i"
			+                             " WHERE i.company_cd = s.company_cd"
			+                               " AND i.receivable_office_cd = s.office_cd"
			+                               " AND i.receivable_term_id = s.sal_term_id"
			+                               " AND i.receivable_sales_no = s.sales_no"
			+                           " )"
			+          " GROUP BY"
			+                " s.sal_kaiin_no"
			+         ") a"
		)
	@Arguments( { "companyCd", "officeCd", "openDate" })
	public Map<String, Long> selectVisitorCountCaliOther( Integer companyCd, Integer officeCd, String openDate);

	/**
	 * 指定された店舗の日別
	 * 売上金額[新患][コースチケット購入][現金]・[クレジット] 取得
	 * 売上金額[再診][コースチケット購入][現金]・[クレジット] 取得
	 * 売上金額[再来][コースチケット購入][現金]・[クレジット] 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 対象日付
	 * @return 売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(a.sales_amount_new_disease_course_tickets_cash), 0) ::bigint sales_amount_new_disease_course_tickets_cash," +
			"COALESCE(SUM(a.sales_amount_repeated_course_tickets_cash), 0) ::bigint sales_amount_repeated_course_tickets_cash, " +
			"COALESCE(SUM(a.sales_amount_again_course_tickets_cash), 0) ::bigint sales_amount_again_course_tickets_cash, " +
			"COALESCE(SUM(a.sales_amount_new_disease_course_tickets_credit), 0) ::bigint sales_amount_new_disease_course_tickets_credit, " +
			"COALESCE(SUM(a.sales_amount_repeated_course_tickets_credit), 0) ::bigint sales_amount_repeated_course_tickets_credit, " +
			"COALESCE(SUM(a.sales_amount_again_course_tickets_credit), 0) ::bigint sales_amount_again_course_tickets_credit " +
		"FROM ( " +
			"SELECT  " +
				"sd.sad_open_date, " +
				"CASE WHEN r.medical_detail_kbn = '1' and sd.sad_ticket_kbn = '1' THEN COALESCE(SUM(sd.sad_sale_proceeds_cash), 0) " +
					"ELSE 0 END AS sales_amount_new_disease_course_tickets_cash,  " +
				"CASE WHEN r.medical_detail_kbn = '2' and sd.sad_ticket_kbn = '1' THEN COALESCE(SUM(sd.sad_sale_proceeds_cash), 0) " +
					"ELSE 0 END AS sales_amount_repeated_course_tickets_cash, " +
				"CASE WHEN r.medical_detail_kbn = '3' and sd.sad_ticket_kbn = '1' THEN COALESCE(SUM(sd.sad_sale_proceeds_cash), 0) " +
					"ELSE 0 END AS sales_amount_again_course_tickets_cash, " +
				"CASE WHEN r.medical_detail_kbn = '1' and sd.sad_ticket_kbn = '1' THEN COALESCE(SUM(sd.sad_sale_proceeds_credit), 0) " +
					"ELSE 0 END AS sales_amount_new_disease_course_tickets_credit, " +
				"CASE WHEN r.medical_detail_kbn = '2' and sd.sad_ticket_kbn = '1' THEN COALESCE(SUM(sd.sad_sale_proceeds_credit), 0) " +
					"ELSE 0 END AS sales_amount_repeated_course_tickets_credit, " +
				"CASE WHEN r.medical_detail_kbn = '3' and sd.sad_ticket_kbn = '1' THEN COALESCE(SUM(sd.sad_sale_proceeds_credit), 0) " +
					"ELSE 0 END AS sales_amount_again_course_tickets_credit " +
				"FROM hmma02103_stask_sales_temp sal " +
					"INNER JOIN hmma02103_stask_sales_details_temp sd  " +
						"ON sd.company_cd = sal.company_cd and sd.sad_open_date = sal.sal_open_date and sal.sales_no = sd.sales_no " +
					"INNER JOIN hmma02103_stask_reservation_temp r " +
						"ON sd.company_cd = r.company_cd and sd.office_cd = r.sal_office_cd and sd.sad_term_id = r.sal_term_id and sd.sales_no = r.sales_no  " +
			"WHERE  " +
				"sd.company_cd = /*companyCd*/ " +
				"AND sd.office_cd = /*officeCd*/ " +
				"AND sd.sad_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				  " AND sal.sal_returned_open_date IS NULL" // 返品を除外
				+ " AND sal.sal_head_count > 0" // 売掛金支払・チケット解約を除く
				+ " AND NOT EXISTS (" // 返品元を除く
				+                 " SELECT 1"
				+                   " FROM sales z"
				+                  " WHERE z.company_cd = sal.company_cd"
				+                    " AND z.sal_returned_office_cd = sal.office_cd"
				+                    " AND z.sal_returned_term_id = sal.sal_term_id"
				+                    " AND z.sal_returned_resheet_no = sal.sales_no"
				+                 ")"
				+ " AND NOT EXISTS (" // 売掛金支払を除く
				+                 " SELECT 1"
				+                   " FROM hire_purchase_details h"
				+                  " WHERE h.company_cd = sal.company_cd"
				+                    " AND h.receivable_office_cd = sal.office_cd"
				+                    " AND h.receivable_term_id = sal.sal_term_id"
				+                    " AND h.receivable_sales_no = sal.sales_no"
				+                " )"
				+ " AND NOT EXISTS (" // 売掛金支払(インポート)を除く
				+                 " SELECT 1"
				+                   " FROM hire_purchase_import_details i"
				+                  " WHERE i.company_cd = sal.company_cd"
				+                    " AND i.receivable_office_cd = sal.office_cd"
				+                    " AND i.receivable_term_id = sal.sal_term_id"
				+                    " AND i.receivable_sales_no = sal.sales_no"
				+                " )" +
			"GROUP BY sd.sad_open_date, " +
			"sd.sad_sale_proceeds_cash, r.medical_detail_kbn, sd.medical_kbn, sd.sad_ticket_kbn " +
		" ) a "

		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Map<String, Long> selectSalesAmountNewDiseaseCourseTicketsCash( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate);

	/**
	 * 指定された店舗の日別
	 * 来店客数[総数] 取得
	 * 来店客数[男性] 取得
	 * 来店客数[女性] 取得
	 * 来店客数[自由] 取得
	 * 来店客数[保険] 取得
	 * 来店客数[自賠責] 取得
	 * 来店客数[労災] 取得
	 * 来店客数[新患] 取得
	 * 来店客数[新患][コースチケット購入] 取得
	 * 来店客数[新患][院内ＭＡＸコースチケット購入] 取得
	 * 来店客数[再診・再来] 取得
	 * 来店客数[交通事故(自賠責)][新患] 取得
	 * 来店客数[交通事故(自賠責)以外][新患] 取得
	 * 来店客数[交通事故(自賠責)・労災] 取得
	 * 来店客数[交通事故(自賠責)・労災][新患] 取得
	 * 来店客数[交通事故(自賠責)・労災][再診・再来] 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売上金額
	 */
	@Sql(
			  " SELECT COALESCE(COUNT(a.sal_kaiin_no), 0) ::bigint visitor_count_unique"
			+       ", COALESCE(SUM(a.male), 0) ::bigint visitor_count_male"
			+       ", COALESCE(SUM(a.female), 0) ::bigint visitor_count_female"
			+       ", COALESCE(SUM(a.free), 0) ::bigint visitor_count_free"
			+       ", COALESCE(SUM(a.insurance), 0) ::bigint visitor_count_insurance"
			+       ", COALESCE(SUM(a.cali), 0) ::bigint visitor_count_cali"
			+       ", COALESCE(SUM(a.workers_accident), 0) ::bigint visitor_count_workers_accident"
			+       ", COALESCE(SUM(a.new_disease), 0) ::bigint visitor_count_new_disease"
			+       ", COALESCE(SUM(a.new_disease_course_tickets), 0) ::bigint as visitor_count_new_disease_course_tickets"
			+       ", COALESCE(SUM(a.new_disease_course_tickets_max), 0) ::bigint as visitor_count_new_disease_course_tickets_max"
			+       ", COALESCE(SUM(a.repeated_again), 0) ::bigint visitor_count_repeated_again"
			+       ", COALESCE(SUM(a.cali_new_disease), 0) ::bigint visitor_count_cali_new_disease"
			+       ", COALESCE(SUM(a.cali_other_new_disease), 0) ::bigint visitor_count_cali_other_new_disease"
			+       ", COALESCE(SUM(a.cali_workers_accident), 0) ::bigint visitor_count_cali_workers_accident"
			+       ", COALESCE(SUM(a.cali_workers_accident_new_disease), 0) ::bigint visitor_count_cali_workers_accident_new_disease"
			+       ", COALESCE(SUM(a.cali_workers_accident_repeated_again), 0) ::bigint visitor_count_cali_workers_accident_repeated_again"
			+   " FROM ("
			+         " SELECT s.sal_kaiin_no"
			+               ", CASE SUM(CASE WHEN COALESCE(k.kya_sex, r.kya_sex) = '1' THEN 1 ELSE 0 END) WHEN 0 THEN 0 ELSE 1 END AS male" // kya_sex=1:男性
			+               ", CASE SUM(CASE WHEN COALESCE(k.kya_sex, r.kya_sex) = '2' THEN 1 ELSE 0 END) WHEN 0 THEN 0 ELSE 1 END AS female" // kya_sex=2:女性
			+               ", CASE SUM(CASE WHEN d.medical_kbn = '1' THEN 1 ELSE 0 END) WHEN 0 THEN 0 ELSE 1 END AS free" // medical_kbn=1:自由
			+               ", CASE SUM(CASE WHEN d.medical_kbn = '2' THEN 1 ELSE 0 END) WHEN 0 THEN 0 ELSE 1 END AS insurance" // medical_kbn=2:保険
			+               ", CASE SUM(CASE WHEN d.medical_kbn = '3' THEN 1 ELSE 0 END) WHEN 0 THEN 0 ELSE 1 END AS cali" // medical_kbn=3:自賠責
			+               ", CASE SUM(CASE WHEN d.medical_kbn = '4' THEN 1 ELSE 0 END) WHEN 0 THEN 0 ELSE 1 END AS workers_accident" // medical_kbn=1:労災
			+               ", CASE SUM(CASE WHEN r.medical_detail_kbn = '1' THEN 1 ELSE 0 END) WHEN 0 THEN 0 ELSE 1 END AS new_disease" // medical_detail_kbn=1:新患
			+               ", CASE SUM(CASE WHEN r.medical_detail_kbn = '1' AND d.sad_ticket_kbn = '1' THEN 1 ELSE 0 END) WHEN 0 THEN 0 ELSE 1 END AS new_disease_course_tickets" // medical_detail_kbn=1:新患、sad_ticket_kbn=1:コースチケット購入者
			+               ", CASE SUM(CASE WHEN r.medical_detail_kbn = '1' AND d.sad_ticket_kbn = '1' AND p.tickets_max_goods_id IS NOT NULL THEN 1 ELSE 0 END) WHEN 0 THEN 0 ELSE 1 END AS new_disease_course_tickets_max" // medical_detail_kbn=1:新患、sad_ticket_kbn=1:コースチケット購入者、かつ院内回数券ＭＡＸ商品ID設定商品
			+               ", CASE SUM(CASE WHEN r.medical_detail_kbn IN ('2', '3') THEN 1 ELSE 0 END) WHEN 0 THEN 0 ELSE 1 END AS repeated_again" // medical_detail_kbn:2再診、3:再来
			+               ", CASE SUM(CASE WHEN r.medical_detail_kbn = '1' AND d.medical_kbn = '3' THEN 1 ELSE 0 END) WHEN 0 THEN 0 ELSE 1 END AS cali_new_disease" // medical_kbn=3:自賠責、かつmedical_detail_kbn=1:新患
			+               ", CASE SUM(CASE WHEN r.medical_detail_kbn = '1' AND (d.medical_kbn != '3' OR d.medical_kbn IS NULL) THEN 1 ELSE 0 END) WHEN 0 THEN 0 ELSE 1 END AS cali_other_new_disease" // medical_kbn!=3:自賠責、かつmedical_detail_kbn=1:新患
			+               ", CASE SUM(CASE WHEN d.medical_kbn IN ('3', '4') THEN 1 ELSE 0 END) WHEN 0 THEN 0 ELSE 1 END AS cali_workers_accident" // medical_kbn=3:自賠責、4:労災
			+               ", CASE SUM(CASE WHEN r.medical_detail_kbn = '1' AND d.medical_kbn IN ('3', '4') THEN 1 ELSE 0 END) WHEN 0 THEN 0 ELSE 1 END AS cali_workers_accident_new_disease" // medical_kbn=3:自賠責、4:労災、かつmedical_detail_kbn=1:新患
			+               ", CASE SUM(CASE WHEN r.medical_detail_kbn IN ('2', '3') AND d.medical_kbn IN ('3', '4') THEN 1 ELSE 0 END) WHEN 0 THEN 0 ELSE 1 END AS cali_workers_accident_repeated_again" // medical_kbn=3:自賠責、4:労災、かつmedical_detail_kbn:2再診、3:再来
			+           " FROM hmma02103_stask_sales_temp s"
			+           " LEFT JOIN hmma02103_stask_sales_details_temp d" // コースチケットの利用では売上明細が作成されないため外部結合とする
			+             " ON d.company_cd = s.company_cd"
			+            " AND d.office_cd = s.office_cd"
			+            " AND d.sad_term_id = s.sal_term_id"
			+            " AND d.sales_no = s.sales_no"
			+          " INNER JOIN hmma02103_stask_reservation_temp r"
			+             " ON r.company_cd = s.company_cd"
			+            " AND r.sal_office_cd = s.office_cd"
			+            " AND r.sal_term_id = s.sal_term_id"
			+            " AND r.sales_no = s.sales_no"
			+           " LEFT JOIN kokyaku k"
			+             " ON k.company_cd = s.company_cd"
			+            " AND k.kya_kaiin_no = s.sal_kaiin_no"
			+           " LEFT JOIN pos_system_manage p"
			+             " ON p.company_cd = d.company_cd"
			+            " AND p.office_cd = d.office_cd"
			+            " AND p.tickets_max_goods_id = d.sad_goods_id"
			+          " WHERE s.company_cd = /*companyCd*/"
			+            " AND s.office_cd = /*officeCd*/"
			+ "/*IF haUserId != null*/"
			+            " AND s.sal_ha_user_id = /*haUserId*/"
			+ "/*END*/"
			+            " AND s.sal_open_date = TO_DATE(/*openDate*/, 'YYYYMMDD')"
			+            " AND s.sal_returned_open_date IS NULL" // 返品以外
			+            " AND s.sal_head_count > 0" // チケット解約を除く
			+            " AND NOT EXISTS (" // 返品元を除外
			+                            " SELECT 1"
			+                              " FROM sales z"
			+                             " WHERE z.company_cd = s.company_cd"
			+                               " AND z.sal_returned_office_cd = s.office_cd"
			+                               " AND z.sal_returned_term_id = s.sal_term_id"
			+                               " AND z.sal_returned_resheet_no = s.sales_no"
			+                            ")"
			+            " AND NOT EXISTS (" // 売掛金支払を除く
			+                            " SELECT 1"
			+                              " FROM hire_purchase_details h"
			+                             " WHERE h.company_cd = s.company_cd"
			+                               " AND h.receivable_office_cd = s.office_cd"
			+                               " AND h.receivable_term_id = s.sal_term_id"
			+                               " AND h.receivable_sales_no = s.sales_no"
			+                           " )"
			+            " AND NOT EXISTS (" // 売掛金支払(インポート)を除く
			+                            " SELECT 1"
			+                              " FROM hire_purchase_import_details i"
			+                             " WHERE i.company_cd = s.company_cd"
			+                               " AND i.receivable_office_cd = s.office_cd"
			+                               " AND i.receivable_term_id = s.sal_term_id"
			+                               " AND i.receivable_sales_no = s.sales_no"
			+                           " )"
			+          " GROUP BY"
			+                " s.sal_kaiin_no"
			+         ") a"
		)
	@Arguments( { "companyCd", "officeCd", "openDate", "haUserId" })
	public Map<String, Long> selectVisitorCountUnique(Integer companyCd, Integer officeCd, String openDate, String haUserId);

	/**
	 * 指定された店舗の日別
	 * 売上金額[交通事故(自賠責)以外][新患][コースチケット購入] 取得
	 * 来店客数[交通事故(自賠責)以外][新患][コースチケット購入]
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 対象日付
	 * @return 売上金額
	 */
	@Sql(
			  " SELECT COUNT(a.sal_kaiin_no) :: INT8 AS visitor_count_cali_other_new_disease_course_tickets"
			+       ", SUM(a.sad_sale_proceeds) :: INT8 AS sales_amount_cali_other_new_disease_course_tickets"
			+   " FROM ("
			+         " SELECT d.sal_kaiin_no"
			+               ", SUM(d.sad_sale_proceeds) AS sad_sale_proceeds"
			+           " FROM ("
			+                 " SELECT s.company_cd"
			+                       ", s.office_cd"
			+                       ", s.sal_term_id"
			+                       ", s.sales_no"
			+                       ", s.sal_kaiin_no"
			+                       ", sum(d.sad_sale_proceeds) AS sad_sale_proceeds"
			+                   " FROM hmma02103_stask_sales_temp s"
			+                  " INNER JOIN hmma02103_stask_sales_details_temp d"
			+                     " ON d.company_cd = s.company_cd"
			+                    " AND d.office_cd  = s.office_cd"
			+                    " AND d.sad_term_id = s.sal_term_id"
			+                    " AND d.sales_no = s.sales_no"
			+                  " WHERE s.company_cd = /*companyCd*/"
			+                    " AND s.office_cd = /*officeCd*/"
			+                    " AND s.sal_open_date = TO_DATE(/*openDate*/, 'YYYYMMDD')"
			+                    " AND (d.medical_kbn != '3' OR d.medical_kbn IS NULL)"
			+                    " AND d.sad_ticket_kbn = '1'"
			+                    " AND s.sal_returned_open_date IS NULL" // 返品以外
			+                    " AND s.sal_head_count > 0" // 売掛金支払・チケット解約を除く
			+                    " AND NOT EXISTS (" // 返品元を除外
			+                                     " SELECT 1"
			+                                       " FROM sales z"
			+                                      " WHERE z.company_cd = s.company_cd"
			+                                        " AND z.sal_returned_office_cd = s.office_cd"
			+                                        " AND z.sal_returned_term_id = s.sal_term_id"
			+                                        " AND z.sal_returned_resheet_no = s.sales_no"
			+                                    ")"
			+                    " AND NOT EXISTS (" // 売掛金支払を除く
			+                                    " SELECT 1"
			+                                      " FROM hire_purchase_details h"
			+                                     " WHERE h.company_cd = s.company_cd"
			+                                       " AND h.receivable_office_cd = s.office_cd"
			+                                       " AND h.receivable_term_id = s.sal_term_id"
			+                                       " AND h.receivable_sales_no = s.sales_no"
			+                                   " )"
			+                    " AND NOT EXISTS (" // 売掛金支払(インポート)を除く
			+                                    " SELECT 1"
			+                                      " FROM hire_purchase_import_details i"
			+                                     " WHERE i.company_cd = s.company_cd"
			+                                       " AND i.receivable_office_cd = s.office_cd"
			+                                       " AND i.receivable_term_id = s.sal_term_id"
			+                                       " AND i.receivable_sales_no = s.sales_no"
			+                                   " )"
			+                  " GROUP BY"
			+                        " s.company_cd"
			+                       ", s.office_cd"
			+                       ", s.sal_term_id"
			+                       ", s.sales_no"
			+                       ", s.sal_kaiin_no"
			+                 ") d"
			+          " INNER JOIN hmma02103_stask_reservation_temp r"
			+             " ON r.company_cd = d.company_cd"
			+            " AND r.sal_office_cd = d.office_cd"
			+            " AND r.sal_term_id = d.sal_term_id"
			+            " AND r.sales_no = d.sales_no"
			+          " WHERE r.medical_detail_kbn = '1'" // 新患
			+          " GROUP BY"
			+                " d.sal_kaiin_no"
			+         ") a"
		)
	@Arguments( { "companyCd", "officeCd", "openDate" })
	public Map<String, Long> selectSalesAmountCaliOtherNewDiseaseCourseTickets(Integer companyCd, Integer officeCd, String openDate);

	/**
	 * 指定された店舗の日別
	 * 来店客数[新患][AM] 取得
	 * 来店客数[新患][PM] 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 営業開始時間
	 * @param 営業終了時間
	 * @param 午前午後切替時刻
	 * @return 来店客数[新患][AM][PM]
	 */
	@Sql(
			  " SELECT COALESCE(SUM(CASE WHEN TO_CHAR(COALESCE(d.cdtod_start_time, t.cdt_start_time), 'HH24MISS') <= TO_CHAR(s.sal_sales_date, 'HH24MISS')"
			+                           " AND TO_CHAR(s.sal_sales_date, 'HH24MISS') < TO_CHAR(COALESCE(d.am_pm_switching_time, t.am_pm_switching_time), 'HH24MISS')"
			+                          " THEN s.sal_head_count"
			+                          " ELSE 0"
			+                     " END)" // 営業時間[日付指定]の設定値を優先し、営業時間[日付指定]に設定が存在しない場合は営業時間の設定値を使用する
			+         ", 0) AS visitor_count_new_disease_am"
			+       ", COALESCE(SUM(CASE WHEN TO_CHAR(COALESCE(d.am_pm_switching_time, t.am_pm_switching_time), 'HH24MISS') <= TO_CHAR(s.sal_sales_date, 'HH24MISS')"
			+                           " AND TO_CHAR(s.sal_sales_date, 'HH24MISS') <= TO_CHAR(COALESCE(d.cdtod_end_time, t.cdt_end_time), 'HH24MISS')"
			+                          " THEN s.sal_head_count"
			+                          " ELSE 0"
			+                     " END)" // 営業時間[日付指定]の設定値を優先し、営業時間[日付指定]に設定が存在しない場合は営業時間の設定値を使用する
			+         ", 0) AS visitor_count_new_disease_pm"
			+   " FROM hmma02103_stask_sales_temp s"
			+  " INNER JOIN hmma02103_stask_reservation_temp r"
			+     " ON r.company_cd = s.company_cd"
			+    " AND r.sal_office_cd = s.office_cd"
			+    " AND r.sal_term_id = s.sal_term_id"
			+    " AND r.sales_no = s.sales_no"
			+  " INNER JOIN change_date_time t"
			+     " ON t.company_cd = s.company_cd"
			+    " AND t.office_cd = s.office_cd"
			+    " AND t.cdt_week_cd = s.sal_week_cd"
			+   " LEFT JOIN change_date_time_open_date d"
			+     " ON d.company_cd = s.company_cd"
			+    " AND d.office_cd = s.office_cd"
			+    " AND d.open_date = s.sal_open_date"
			+  " WHERE s.company_cd = /*companyCd*/"
			+    " AND s.office_cd = /*officeCd*/"
			+    " AND s.sal_open_date = TO_DATE(/*openDate*/, 'YYYYMMDD')"
			+    " AND r.medical_detail_kbn = '1'" // 新患
			+    " AND s.sal_returned_open_date IS NULL" // 返品以外
			+    " AND s.sal_head_count > 0" // 売掛金支払・チケット解約を除外
			+    " AND NOT EXISTS (" // 返品元を除外
			+                    " SELECT 1"
			+                      " FROM sales z"
			+                     " WHERE z.company_cd = s.company_cd"
			+                       " AND z.sal_returned_office_cd = s.office_cd"
			+                       " AND z.sal_returned_term_id = s.sal_term_id"
			+                       " AND z.sal_returned_resheet_no = s.sales_no"
			+                    ")"
			+    " AND NOT EXISTS (" // 売掛金支払を除く
			+                    " SELECT 1"
			+                      " FROM hire_purchase_details h"
			+                     " WHERE h.company_cd = s.company_cd"
			+                       " AND h.receivable_office_cd = s.office_cd"
			+                       " AND h.receivable_term_id = s.sal_term_id"
			+                       " AND h.receivable_sales_no = s.sales_no"
			+                   " )"
			+    " AND NOT EXISTS (" // 売掛金支払(インポート)を除く
			+                    " SELECT 1"
			+                      " FROM hire_purchase_import_details i"
			+                     " WHERE i.company_cd = s.company_cd"
			+                       " AND i.receivable_office_cd = s.office_cd"
			+                       " AND i.receivable_term_id = s.sal_term_id"
			+                       " AND i.receivable_sales_no = s.sales_no"
			+                   " )"
		)
	@Arguments( { "companyCd", "officeCd", "openDate" })
	public Map<String, Long> selectVisitorCountNewDiseaseAmPm( Integer companyCd, Integer officeCd, String openDate);

//### 1.5  商品グループ別内訳
	/**
	 * 店舗ごとの商品グループ 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 商品グループ と 商品グループ名称
	 */
	@Sql(
		"SELECT " +
			"ggop.goods_group AS goods_group, ggop.goods_group_name AS goods_group_name, gg.section_cd, gs.section_name " +
		"FROM " +
			"goods_group_of_period ggop " +
		"INNER JOIN ( " +
			"SELECT DISTINCT ON (company_cd, goods_group) company_cd, goods_group, op_start_date " +
			"FROM goods_group_of_period " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND op_start_date <= /*date*/ " +
			"AND op_end_date > /*date*/ " +
			"ORDER BY company_cd ASC, goods_group ASC, op_start_date DESC " +
		") last_ggop " +
		"ON " +
			"ggop.company_cd = last_ggop.company_cd " +
			"AND ggop.goods_group = last_ggop.goods_group " +
			"AND ggop.op_start_date = last_ggop.op_start_date " +
		"INNER JOIN " +
			"tenpo_group_mapping tgm " +
		"ON " +
			"ggop.tenpo_group_no = tgm.tenpo_group_no " +
		"LEFT OUTER JOIN goods_group gg ON " +
			" ggop.company_cd = gg.company_cd " +
			" AND ggop.goods_group = gg.goods_group " +
		"LEFT OUTER JOIN goods_section gs ON " +
			" gg.company_cd = gs.company_cd " +
			" AND gg.section_cd = gs.section_cd " +
		"WHERE " +
			"ggop.company_cd = /*companyCd*/ " +
			"AND tgm.office_cd = /*officeCd*/ " +
			"AND ggop.op_start_date <= /*date*/ " + 		// 検索対象日時 が 期間化開始日時 より後
			"AND ggop.op_end_date > /*date*/  " + 			// 検索対象日時 が 期間化終了日時 より前
		"ORDER BY ggop.dsp_order ASC "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<GoodsGroupDto> selectGoodsGroupName( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごとの商品グループ 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 商品グループ と 商品グループ名称
	 */
	@Sql(
		"SELECT " +
			"ggop.goods_group AS goods_group " +
			",ggop.goods_group_name AS goods_group_name " +
			",gg.section_cd AS section_cd " +
			",gs.section_name AS section_name " +
		"FROM " +
		"( " +
			"SELECT " +
				"ggop.goods_group AS goods_group " +
				",MAX(ggop.op_start_date) AS op_start_date " + 		// 最新の名前を使用する
			"FROM " +
				"goods_group_of_period ggop " +
			"INNER JOIN " +
					"tenpo_group_mapping tgm " +
				"ON	ggop.tenpo_group_no = tgm.tenpo_group_no " +
			"WHERE " +
				"ggop.company_cd = /*companyCd*/ " +
				"AND tgm.office_cd = /*officeCd*/ " +
				"AND ggop.op_start_date <= /*endDate*/ " + 		// 月末より前の日付
				"AND ggop.op_end_date > /*startDate*/  " + 		// 月始めより後の日付
			"GROUP BY ggop.goods_group " +
		") grpkey " +
		"INNER JOIN " +
			"goods_group_of_period ggop " +
			"ON ggop.company_cd = /*companyCd*/ " +
			"AND ggop.goods_group = grpkey.goods_group " +
			"AND ggop.op_start_date = grpkey.op_start_date " +
		"LEFT OUTER JOIN goods_group gg ON " +
			" ggop.company_cd = gg.company_cd " +
			" AND ggop.goods_group = gg.goods_group " +
		"LEFT OUTER JOIN goods_section gs ON " +
			" gg.company_cd = gs.company_cd " +
			" AND gg.section_cd = gs.section_cd " +
		"ORDER BY ggop.dsp_order ASC "
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<GoodsGroupDto> selectGoodsGroupNameRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 商品グループごと売上(社販含まず) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品グループ
	 * @return 商品グループごと売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS group_sales " +
		"FROM " +
			"sales sal " +
		"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_goods_group = /*gdsGroup*/ " +	// 商品グループ
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ " +
			"AND sal.sal_company_sales_flag = false " 	// 社販フラグ：fasle(社販以外)
	)
	@Arguments( { "companyCd", "officeCd", "date", "gdsGroup" })
	public Long selectGroupSalesDays( Integer companyCd, Integer officeCd, Timestamp date, String gdsGroup );


	/**
	 * 指定された店舗の日別 商品グループごと売上(社販含まず) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品グループ
	 * @return 商品グループごと売上金額、売上消費税金額
	 */
	@Sql(
		"SELECT " +
			"SUM(COALESCE(sad.sad_sale_proceeds, 0)) AS group_sales, " +
			"SUM(COALESCE(sad.consumption_tax, 0)) AS group_sales_tax " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN hmma02103_stask_sales_details_temp sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_goods_group = /*gdsGroup*/ " +	// 商品グループ
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ " +
			"AND sal.sal_company_sales_flag = false " 	// 社販フラグ：fasle(社販以外)
	)
	@Arguments( { "companyCd", "officeCd", "date", "gdsGroup" })
	public Map<String, Long> selectSalesDetailsMapGroupSalesDays( Integer companyCd, Integer officeCd, Timestamp date, String gdsGroup );

	/**
	 * 指定された店舗の日別 商品グループごと客数(社販含まず) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品グループ
	 * @return 商品グループごと客数、組数
	 */
	@Sql(
		"SELECT " +
			"SUM(COALESCE(sal.sal_head_count, 0)) AS group_sales_cnt, " +									//商品グループ客数
			"COUNT(DISTINCT case when sal_head_count >= 0 then (sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no) end ) - " +
			"COUNT(DISTINCT case when sal_head_count < 0 then (sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no) end ) AS group_sales_kumi_cnt " +	//商品グループ組数
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ " +
			"AND sal.sal_company_sales_flag = false " + 	// 社販フラグ：fasle(社販以外)
			"and exists ( " +
			"select 1 from hmma02103_stask_sales_details_temp sad " +
				"where " +
    			"sad.company_cd = sal.company_cd " +
    			"AND sad.sales_no = sal.sales_no " +
    			"AND sad.office_cd = sal.office_cd " +
    			"AND sad.sad_term_id = sal.sal_term_id " +
    			"AND sad.sad_goods_group = /*gdsGroup*/ " +	// 商品グループ
    		")"
	)
	@Arguments( { "companyCd", "officeCd", "date", "gdsGroup" })
	public Map<String, Long> selectSalesMapGroupSalesDays( Integer companyCd, Integer officeCd, Timestamp date, String gdsGroup );

	/**
	 * 指定された期間の店舗ごとの 商品グループ売上(社販含まず) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品グループ
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 商品グループごと売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sad.sad_sale_proceeds) ,0) AS group_sales " +
		"FROM " +
			"sales sal " +
		"INNER JOIN " +
				"sales_details sad " +
			"ON sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_goods_group = /*gdsGroup*/ " +	// 商品グループ
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ " +
			"AND sal.sal_company_sales_flag = false " 	// 社販フラグ：fasle(社販以外)
		)
	@Arguments( { "companyCd", "officeCd", "gdsGroup", "startDate", "endDate" })
	public Long selectGroupSalesRange( Integer companyCd, Integer officeCd, String gdsGroup, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された期間の店舗ごとの 商品グループ客数(社販含まず) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品グループ
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 商品グループごと客数、組数
	 */
	@Sql(
		"SELECT " +
			"SUM(COALESCE(sal.sal_head_count, 0)) AS group_sales_cnt, " +									//商品グループ客数
			"COUNT(DISTINCT case when sal_head_count >= 0 then (sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no) end ) - " +
			"COUNT(DISTINCT case when sal_head_count < 0 then (sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no) end ) AS group_sales_kumi_cnt " +	//商品グループ組数
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ " +
			"AND sal.sal_company_sales_flag = false " + 	// 社販フラグ：fasle(社販以外)
			"and exists ( " +
			"select 1 from sales_details sad " +
				"where " +
    			"sad.company_cd = sal.company_cd " +
    			"AND sad.sales_no = sal.sales_no " +
    			"AND sad.office_cd = sal.office_cd " +
    			"AND sad.sad_term_id = sal.sal_term_id " +
    			"AND sad.sad_goods_group = /*gdsGroup*/ " +	// 商品グループ
    		")"
		)
	@Arguments( { "companyCd", "officeCd", "gdsGroup", "startDate", "endDate" })
	public Map<String, Long> selectSalesMapGroupSalesRange( Integer companyCd, Integer officeCd, String gdsGroup, Timestamp startDate, Timestamp endDate );


//### 1.6  社販 商品グループ別内訳
	/**
	 * 指定された店舗の日別 社販 商品グループごと売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品グループ
	 * @return 社販 商品グループごと売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS group_sales, " +
			"COALESCE(SUM(sad.consumption_tax), 0) AS group_sales_tax " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN hmma02103_stask_sales_details_temp sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_goods_group = /*gdsGroup*/ " +	// 商品グループ
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ " +
			"AND sal.sal_company_sales_flag = true " 	// 社販フラグ：true(社販)
	)
	@Arguments( { "companyCd", "officeCd", "date", "gdsGroup" })
	public Map<String, Long> selectGroupCompanySalesDaysTax( Integer companyCd, Integer officeCd, Timestamp date, String gdsGroup );


	/**
	 * 指定された期間の店舗ごとの 社販 商品グループ売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品グループ
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 社販 商品グループごと売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sad.sad_sale_proceeds) ,0) AS group_sales " +
		"FROM " +
			"sales sal " +
		"INNER JOIN " +
				"sales_details sad " +
			"ON sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_goods_group = /*gdsGroup*/ " +	// 商品グループ
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ " +
			"AND sal.sal_company_sales_flag = true " 	// 社販フラグ：true(社販)
		)
	@Arguments( { "companyCd", "officeCd", "gdsGroup", "startDate", "endDate" })
	public Long selectGroupCompanySalesRange( Integer companyCd, Integer officeCd, String gdsGroup, Timestamp startDate, Timestamp endDate );


//### 1.7  チケット別内訳
	/**
	 * 店舗ごとのチケット名 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 商品ID と 商品(チケット)名称
	 */
	@Sql(
		"SELECT " +
			"gop.gds_ticket_kbn ,gop.gds_goods_id ,gop.gds_goods_name ,gop.gds_goods_name_kana ,gop.gds_goods_group " +
		"FROM goods_of_period gop " +
		"INNER JOIN " +
			"tenpo_group_mapping tgm " +
		"ON " +
			"tgm.tenpo_group_no = gop.tenpo_group_no " +
		"WHERE " +
			"gop.company_cd = /*companyCd*/ " +
			"AND tgm.office_cd = /*officeCd*/ " +
			"AND gop.gds_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// チケット区分：0(チケット以外)
			"AND gop.op_start_date <= /*date*/ " +		// 検索対象日時 が 期間化開始日時 より後
			"AND gop.op_end_date > /*date*/ " +			// 検索対象日時 が 期間化終了日時 より前
		"ORDER BY gop.gds_ticket_kbn ,gop.gds_goods_name_kana ,gop.gds_goods_group ,gop.gds_goods_id ,gop.gds_goods_name "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<GoodsDto> selectTicketName( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された期間の店舗ごとのチケット名  取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 商品ID と 商品(チケット)名称
	 */
	@Sql(
		"SELECT " +
			"gop.gds_ticket_kbn ,gop.gds_goods_id ,gop.gds_goods_name ,gop.gds_goods_name_kana ,gop.gds_goods_group " +
		"FROM " +
		"( " +
			"SELECT " +
				"gop.company_cd AS company_cd " +
				",gop.gds_goods_id AS gds_goods_id " +
				",MAX(gop.op_start_date) AS op_start_date " +
			"FROM goods_of_period gop " +
			"INNER JOIN tenpo_group_mapping tgm " +
				"ON tgm.office_cd = /*officeCd*/ " +
				"AND tgm.tenpo_group_no = gop.tenpo_group_no " +
			"WHERE " +
				"gop.company_cd = /*companyCd*/ " +
				"AND gop.gds_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// チケット区分：0(チケット以外)
				"AND gop.op_start_date <= /*endDate*/ " +		// 月末より前の日付
				"AND gop.op_end_date > /*startDate*/ " +		// 月始めより後の日付
			"GROUP BY gop.company_cd, gop.gds_goods_id " +
		") gdskey " +
		"INNER JOIN goods_of_period gop " +
			"ON gop.company_cd = gdskey.company_cd " +
			"AND gop.gds_goods_id = gdskey.gds_goods_id " +
			"AND gop.op_start_date = gdskey.op_start_date " +
		"ORDER BY gop.gds_ticket_kbn ,gop.gds_goods_name_kana ,gop.gds_goods_group ,gop.gds_goods_id ,gop.gds_goods_name "
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<GoodsDto> selectTicketNameRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 チケットごと売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return チケットごと売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS ticket_sales, " +
			"COALESCE(SUM(sad.consumption_tax), 0) AS ticket_sales_tax " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN hmma02103_stask_sales_details_temp sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_goods_id = /*goodsId*/ " +	// 商品ID
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ "
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Map<String, Long> selectTicketSalesGoodsTax( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );


	static final String SALES_TICKET_SALES_DETAILS_SQL =
		"FROM " +
			"sales sal " +
		"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn != '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +

		"left outer join goods " +
		"on (goods.company_cd = sad.company_cd and goods.gds_goods_id = sad.sad_goods_id) " +

		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く

			//対象日の検索
			"/*IF s_date == e_date*/ " +
				"AND sal.sal_open_date = /*s_date*/ " +
			"-- ELSE " +
				"AND sal.sal_open_date between /*s_date*/ and /*e_date*/ " +
			"/*END*/ " +

			//チケット名検索
			"/*IF schSellTicketName != null*/AND (goods.gds_goods_name like '%' || /*schSellTicketName*/ || '%' or goods.gds_goods_name_kana like '%' || /*schSellTicketName*/ || '%') /*END*/ " +

		"group by sad.sad_goods_id, goods.gds_goods_name ";

	/**
	 * 指定された店舗の日別 チケットごと売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付（開始）
	 * @param 対象日付（終了）
	 * @return チケットごと売上金額
	 */
	@Sql(
		"SELECT " +
			"sad.sad_goods_id as sadgoodsid, " +
			"goods.gds_goods_name as gdsgoodsname, " +

			//売上
			"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS sadsaleproceeds, " +
			//内税
			"COALESCE(SUM(CAST(sad.sad_sale_proceeds * /*consumptionTaxRate*/ / (100 + /*consumptionTaxRate*/) as integer)), 0) AS selltickettax," +
			//売上比率
			"case when (0 < /*totalSales*/ and 0 < COALESCE(SUM(sad.sad_sale_proceeds), 0)) then CAST(CAST(COALESCE(SUM(sad.sad_sale_proceeds), 0) as real) / /*totalSales*/ * 100 as real) else 0 end as sellticketrate " +

		SALES_TICKET_SALES_DETAILS_SQL +

		//チケット名ソート
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_ASC*/ORDER BY 2 ASC, 1/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_DESC*/ORDER BY 2 DESC, 1/*END*/ " +
		//売上ソート
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_SALES_ASC*/ORDER BY 3 ASC, 1/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_SALES_DESC*/ORDER BY 3 DESC, 1/*END*/ " +
		//売上比率ソート
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ITEM_CD_ASC*/ORDER BY 5 ASC, 1/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ITEM_CD_DESC*/ORDER BY 5 DESC, 1/*END*/ " +

		"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "

	)
	@Arguments( { "companyCd", "officeCd", "s_date", "e_date", "consumptionTaxRate", "totalSales", "schSellTicketName", "sortType", "dispCntFrom", "dispCnt" })
	public List<Map<String, Object>> selectTicketSalesDetailsDtoList( Integer companyCd, Integer officeCd, Timestamp s_date, Timestamp e_date, float consumptionTaxRate, long totalSales, String schSellTicketName, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 指定された店舗の日別 チケットごと売上 件数
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付（開始）
	 * @param 対象日付（終了）
	 * @return チケットごと売上金額
	 */
	@Sql(
		"SELECT " +
			"count(1) " +
		"from (select 1 " +
		SALES_TICKET_SALES_DETAILS_SQL +
		") as t1"

	)
	@Arguments( { "companyCd", "officeCd", "s_date", "e_date", "consumptionTaxRate", "totalSales", "schSellTicketName" })
	public int selectCntTicketSalesDetailsDtoList( Integer companyCd, Integer officeCd, Timestamp s_date, Timestamp e_date, float consumptionTaxRate, long totalSales, String schSellTicketName);



	/**
	 * 指定された期間の店舗ごとの チケットごと売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チケットごと売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sad.sad_sale_proceeds) ,0) AS ticket_sales " +
		"FROM " +
			"sales sal " +
		"INNER JOIN " +
				"sales_details sad " +
			"ON sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_goods_id = /*goodsId*/ " +	// 商品ID
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
	)
	@Arguments( { "companyCd", "officeCd", "goodsId", "startDate", "endDate" })
	public Long selectTicketSalesGoodsRange( Integer companyCd, Integer officeCd, String goodsId, Timestamp startDate, Timestamp endDate );


//### 1.8  金種別内訳
	/**
	 * 指定された店舗の日別 現金売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 現金売上金額
	 */
	@Sql(
		"SELECT "+
			"COALESCE(SUM(sal.sal_sale_proceeds_cash), 0) AS sale_proceeds_cash, " +
			"COALESCE(SUM(sal.cash_consumption_tax), 0) AS cash_consumption_tax, " +
			"COALESCE(SUM(sal.sal_sale_proceeds_credit), 0) AS sale_proceeds_credit, " +
			"COALESCE(SUM(sal.credit_consumption_tax), 0) AS credit_consumption_tax, " +
			"COALESCE(SUM(sal.sal_sale_proceeds_ticket), 0) AS sale_proceeds_ticket, " +
			"COALESCE(SUM(sal.ticket_consumption_tax), 0) AS ticket_consumption_tax, " +
			"COALESCE(SUM(sal.sal_sale_proceeds_receivable), 0) AS sal_sale_proceeds_receivable, " +
			"COALESCE(SUM(sal.receivable_consumption_tax), 0) AS receivable_consumption_tax " +

		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Map<String, Long> selectSaleProceedsDaysTax( Integer companyCd, Integer officeCd, Timestamp date );



	/**
	 * 指定された期間の店舗ごと 現金売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 現金売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sal.sal_sale_proceeds_cash) ,0) AS sale_proceeds_cash " +
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectSaleProceedsCashRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );





	/**
	 * 指定された期間の店舗ごと クレジット売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return クレジット売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sal.sal_sale_proceeds_credit) ,0) AS sale_proceeds_credit " +
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectSaleProceedsCreditRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 非課税商品券売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 金券売上金額
	 */
	@Sql(
		"SELECT "+
			"COALESCE(SUM(sal.sal_sale_proceeds_taxfree), 0) AS sal_sale_proceeds_taxfree " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectSaleProceedsTaxfreeDays( Integer companyCd, Integer officeCd, Timestamp date );




	/**
	 * 指定された期間の店舗ごと 非課税商品券売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 金券売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sal.sal_sale_proceeds_taxfree) ,0) AS sal_sale_proceeds_taxfree " +
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectSaleProceedsTaxfreeRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された期間の店舗ごと 金券売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 金券売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sal.sal_sale_proceeds_ticket) ,0) AS sale_proceeds_ticket " +
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectSaleProceedsTicketRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );




	/**
	 * 指定された期間の店舗ごと 売掛金売上 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sal.sal_sale_proceeds_receivable) ,0) AS sal_sale_proceeds_receivable " +
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectSaleProceedsReceivableRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


//###  1.9  売掛管理
	/**
	 * 指定された店舗の日別 売掛金入金額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売掛金入金額
	 */
	@Sql(
		"SELECT " +
		"    SUM(receivablePayment) AS receivablePayment " +
		"FROM " +
		"( " +
		"SELECT " +
		   "(COALESCE(SUM(hpd.receivable_cash), 0) + COALESCE(SUM(hpd.receivable_credit), 0) + COALESCE(SUM(hpd.receivable_ticket), 0) " +
		   " + COALESCE(SUM(hpd.receivable_remittance), 0) + COALESCE(SUM(hpd.receivable_transfer), 0) + COALESCE(SUM(hpd.receivable_change), 0)) " +
		   " AS receivablePayment " +
		"FROM " +
			"hire_purchase_details hpd " +
		"INNER JOIN sales sal " +
			"ON sal.company_cd = hpd.company_cd " +
			"AND sal.office_cd = hpd.office_cd " +
			"AND sal.sal_term_id = hpd.term_id " +
			"AND sal.sales_no = hpd.sales_no " +
			"AND sal.sal_open_date <= date_trunc('day',CAST(/*date*/ AS timestamp)) " +
		"WHERE " +
			"hpd.company_cd = /*companyCd*/ " +
			"AND hpd.office_cd = /*officeCd*/ " +
			"AND date_trunc('day', hpd.receivable_date) = date_trunc('day',CAST(/*date*/ AS timestamp)) " +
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
					"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
					"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
			") " +
			//コースチケット解約された場合は対象外にする
			"AND NOT EXISTS( " +
				"SELECT " +
					"* " +
				"FROM " +
					"sales_course_tickets course " +
				"WHERE " +
					"course.company_cd = /*companyCd*/ " +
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
					"charge.company_cd = /*companyCd*/ " +
					"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
					"AND charge_history.company_cd = charge.company_cd " +
					"AND charge_history.sct_office_cd = charge.office_cd " +
					"AND charge_history.sct_term_id = charge.term_id " +
					"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
				"WHERE " +
					"charge_history.company_cd = /*companyCd*/ " +
					"AND hpd.company_cd = charge_history.company_cd " +
					"AND hpd.office_cd = charge_history.office_cd " +
					"AND hpd.term_id = charge_history.term_id " +
					"AND hpd.sales_no = charge_history.sales_no " +
					"AND hpd.sales_details_no = charge_history.sales_details_no " +
			") " +
		"UNION ALL " +
		"SELECT " +
		"    (COALESCE (SUM (hpid.receivable_cash), 0) + COALESCE (SUM (hpid.receivable_credit), 0) + COALESCE (SUM (hpid.receivable_ticket), 0) " +
			" + COALESCE(SUM(hpid.receivable_remittance), 0) + COALESCE(SUM(hpid.receivable_transfer), 0) + COALESCE(SUM(hpid.receivable_change), 0)) " +
			" AS receivablePayment " +
		"FROM " +
		"    hire_purchase_import hpi " +
		"INNER JOIN " +
		"    hire_purchase_import_details hpid " +
		"ON  hpi.company_cd = hpid.company_cd " +
		"AND hpi.office_cd = hpid.office_cd " +
		"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
		"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
		"WHERE " +
		"    hpi.company_cd = /*companyCd*/ " +
		"AND hpi.office_cd = /*officeCd*/ " +
		"AND date_trunc ('day', hpid.receivable_date) = date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
		") sub "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectReceivablePaymentDays( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 売掛入金額金種 現金取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売掛入金 現金
	 */
	@Sql(
			"SELECT " +
			"    SUM(receivableCash) AS receivableCash " +
			"FROM " +
			"( " +
			"SELECT " +
				  "(COALESCE(SUM(hpd.receivable_cash), 0)) AS receivableCash " +
			"FROM " +
				"hire_purchase_details hpd " +
			"INNER JOIN sales sal " +
					"ON sal.company_cd = hpd.company_cd " +
					"AND sal.office_cd = hpd.office_cd " +
					"AND sal.sal_term_id = hpd.term_id " +
					"AND sal.sales_no = hpd.sales_no " +
					"AND sal.sal_open_date <= date_trunc('day',CAST(/*date*/ AS timestamp)) " +
				"WHERE " +
					"hpd.company_cd = /*companyCd*/ " +
					"AND hpd.office_cd = /*officeCd*/ " +
					"AND date_trunc('day', hpd.receivable_date) = date_trunc('day',CAST(/*date*/ AS timestamp)) " +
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
							"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
							"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
					") " +
					//コースチケット解約された場合は対象外にする
					"AND NOT EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"sales_course_tickets course " +
						"WHERE " +
							"course.company_cd = /*companyCd*/ " +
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
							"charge.company_cd = /*companyCd*/ " +
							"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
							"AND charge_history.company_cd = charge.company_cd " +
							"AND charge_history.sct_office_cd = charge.office_cd " +
							"AND charge_history.sct_term_id = charge.term_id " +
							"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
						"WHERE " +
							"charge_history.company_cd = /*companyCd*/ " +
							"AND hpd.company_cd = charge_history.company_cd " +
							"AND hpd.office_cd = charge_history.office_cd " +
							"AND hpd.term_id = charge_history.term_id " +
							"AND hpd.sales_no = charge_history.sales_no " +
							"AND hpd.sales_details_no = charge_history.sales_details_no " +
					") " +
				"UNION ALL " +
				"SELECT " +
				"    (COALESCE (SUM (hpid.receivable_cash), 0)) " +
					" AS receivableCash " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"INNER JOIN " +
				"    hire_purchase_import_details hpid " +
				"ON  hpi.company_cd = hpid.company_cd " +
				"AND hpi.office_cd = hpid.office_cd " +
				"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
				"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
				"AND hpi.office_cd = /*officeCd*/ " +
				"AND date_trunc ('day', hpid.receivable_date) = date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				") sub "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectReceivableCash( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 売掛入金額金種 クレジット取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売掛入金 クレジット
	 */
	@Sql(
			"SELECT " +
			"    SUM(receivableCredit) AS receivableCredit " +
			"FROM " +
			"( " +
			"SELECT " +
				  "(COALESCE(SUM(hpd.receivable_credit), 0)) AS receivableCredit " +
			"FROM " +
				"hire_purchase_details hpd " +
			"INNER JOIN sales sal " +
					"ON sal.company_cd = hpd.company_cd " +
					"AND sal.office_cd = hpd.office_cd " +
					"AND sal.sal_term_id = hpd.term_id " +
					"AND sal.sales_no = hpd.sales_no " +
					"AND sal.sal_open_date <= date_trunc('day',CAST(/*date*/ AS timestamp)) " +
				"WHERE " +
					"hpd.company_cd = /*companyCd*/ " +
					"AND hpd.office_cd = /*officeCd*/ " +
					"AND date_trunc('day', hpd.receivable_date) = date_trunc('day',CAST(/*date*/ AS timestamp)) " +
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
							"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
							"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
					") " +
					//コースチケット解約された場合は対象外にする
					"AND NOT EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"sales_course_tickets course " +
						"WHERE " +
							"course.company_cd = /*companyCd*/ " +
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
							"charge.company_cd = /*companyCd*/ " +
							"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
							"AND charge_history.company_cd = charge.company_cd " +
							"AND charge_history.sct_office_cd = charge.office_cd " +
							"AND charge_history.sct_term_id = charge.term_id " +
							"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
						"WHERE " +
							"charge_history.company_cd = /*companyCd*/ " +
							"AND hpd.company_cd = charge_history.company_cd " +
							"AND hpd.office_cd = charge_history.office_cd " +
							"AND hpd.term_id = charge_history.term_id " +
							"AND hpd.sales_no = charge_history.sales_no " +
							"AND hpd.sales_details_no = charge_history.sales_details_no " +
					") " +
				"UNION ALL " +
				"SELECT " +
				"    (COALESCE (SUM (hpid.receivable_credit), 0)) AS receivableCredit " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"INNER JOIN " +
				"    hire_purchase_import_details hpid " +
				"ON  hpi.company_cd = hpid.company_cd " +
				"AND hpi.office_cd = hpid.office_cd " +
				"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
				"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
				"AND hpi.office_cd = /*officeCd*/ " +
				"AND date_trunc ('day', hpid.receivable_date) = date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				") sub "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectReceivableCredit( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 売掛入金額金種 金券取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売掛入金 金券
	 */
	@Sql(
			"SELECT " +
			"    SUM(receivableTicket) AS receivableTicket " +
			"FROM " +
			"( " +
			"SELECT " +
				  "(COALESCE(SUM(hpd.receivable_ticket), 0)) AS receivableTicket " +
			"FROM " +
				"hire_purchase_details hpd " +
			"INNER JOIN sales sal " +
					"ON sal.company_cd = hpd.company_cd " +
					"AND sal.office_cd = hpd.office_cd " +
					"AND sal.sal_term_id = hpd.term_id " +
					"AND sal.sales_no = hpd.sales_no " +
					"AND sal.sal_open_date <= date_trunc('day',CAST(/*date*/ AS timestamp)) " +
				"WHERE " +
					"hpd.company_cd = /*companyCd*/ " +
					"AND hpd.office_cd = /*officeCd*/ " +
					"AND date_trunc('day', hpd.receivable_date) = date_trunc('day',CAST(/*date*/ AS timestamp)) " +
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
							"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
							"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
					") " +
					//コースチケット解約された場合は対象外にする
					"AND NOT EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"sales_course_tickets course " +
						"WHERE " +
							"course.company_cd = /*companyCd*/ " +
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
							"charge.company_cd = /*companyCd*/ " +
							"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
							"AND charge_history.company_cd = charge.company_cd " +
							"AND charge_history.sct_office_cd = charge.office_cd " +
							"AND charge_history.sct_term_id = charge.term_id " +
							"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
						"WHERE " +
							"charge_history.company_cd = /*companyCd*/ " +
							"AND hpd.company_cd = charge_history.company_cd " +
							"AND hpd.office_cd = charge_history.office_cd " +
							"AND hpd.term_id = charge_history.term_id " +
							"AND hpd.sales_no = charge_history.sales_no " +
							"AND hpd.sales_details_no = charge_history.sales_details_no " +
					") " +
				"UNION ALL " +
				"SELECT " +
				"    (COALESCE (SUM (hpid.receivable_ticket), 0)) AS receivableTicket " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"INNER JOIN " +
				"    hire_purchase_import_details hpid " +
				"ON  hpi.company_cd = hpid.company_cd " +
				"AND hpi.office_cd = hpid.office_cd " +
				"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
				"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
				"AND hpi.office_cd = /*officeCd*/ " +
				"AND date_trunc ('day', hpid.receivable_date) = date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				") sub "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectReceivableTicket( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 売掛入金額金種 送金取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売掛入金 送金
	 */
	@Sql(
			"SELECT " +
			"    SUM(receivableRemittance) AS receivableRemittance " +
			"FROM " +
			"( " +
			"SELECT " +
				  "(COALESCE(SUM(hpd.receivable_remittance), 0)) AS receivableRemittance " +
			"FROM " +
				"hire_purchase_details hpd " +
			"INNER JOIN sales sal " +
					"ON sal.company_cd = hpd.company_cd " +
					"AND sal.office_cd = hpd.office_cd " +
					"AND sal.sal_term_id = hpd.term_id " +
					"AND sal.sales_no = hpd.sales_no " +
					"AND sal.sal_open_date <= date_trunc('day',CAST(/*date*/ AS timestamp)) " +
				"WHERE " +
					"hpd.company_cd = /*companyCd*/ " +
					"AND hpd.office_cd = /*officeCd*/ " +
					"AND date_trunc('day', hpd.receivable_date) = date_trunc('day',CAST(/*date*/ AS timestamp)) " +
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
							"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
							"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
					") " +
					//コースチケット解約された場合は対象外にする
					"AND NOT EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"sales_course_tickets course " +
						"WHERE " +
							"course.company_cd = /*companyCd*/ " +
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
							"charge.company_cd = /*companyCd*/ " +
							"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
							"AND charge_history.company_cd = charge.company_cd " +
							"AND charge_history.sct_office_cd = charge.office_cd " +
							"AND charge_history.sct_term_id = charge.term_id " +
							"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
						"WHERE " +
							"charge_history.company_cd = /*companyCd*/ " +
							"AND hpd.company_cd = charge_history.company_cd " +
							"AND hpd.office_cd = charge_history.office_cd " +
							"AND hpd.term_id = charge_history.term_id " +
							"AND hpd.sales_no = charge_history.sales_no " +
							"AND hpd.sales_details_no = charge_history.sales_details_no " +
					") " +
				"UNION ALL " +
				"SELECT " +
				"    (COALESCE (SUM (hpid.receivable_remittance), 0)) AS receivableRemittance " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"INNER JOIN " +
				"    hire_purchase_import_details hpid " +
				"ON  hpi.company_cd = hpid.company_cd " +
				"AND hpi.office_cd = hpid.office_cd " +
				"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
				"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
				"AND hpi.office_cd = /*officeCd*/ " +
				"AND date_trunc ('day', hpid.receivable_date) = date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				") sub "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectReceivableRemittance( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 売掛入金額金種 振込取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売掛入金 振込
	 */
	@Sql(
			"SELECT " +
			"    SUM(receivableTransfer) AS receivableTransfer " +
			"FROM " +
			"( " +
			"SELECT " +
				  "(COALESCE(SUM(hpd.receivable_transfer), 0)) AS receivableTransfer " +
			"FROM " +
				"hire_purchase_details hpd " +
			"INNER JOIN sales sal " +
					"ON sal.company_cd = hpd.company_cd " +
					"AND sal.office_cd = hpd.office_cd " +
					"AND sal.sal_term_id = hpd.term_id " +
					"AND sal.sales_no = hpd.sales_no " +
					"AND sal.sal_open_date <= date_trunc('day',CAST(/*date*/ AS timestamp)) " +
				"WHERE " +
					"hpd.company_cd = /*companyCd*/ " +
					"AND hpd.office_cd = /*officeCd*/ " +
					"AND date_trunc('day', hpd.receivable_date) = date_trunc('day',CAST(/*date*/ AS timestamp)) " +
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
							"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
							"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
					") " +
					//コースチケット解約された場合は対象外にする
					"AND NOT EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"sales_course_tickets course " +
						"WHERE " +
							"course.company_cd = /*companyCd*/ " +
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
							"charge.company_cd = /*companyCd*/ " +
							"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
							"AND charge_history.company_cd = charge.company_cd " +
							"AND charge_history.sct_office_cd = charge.office_cd " +
							"AND charge_history.sct_term_id = charge.term_id " +
							"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
						"WHERE " +
							"charge_history.company_cd = /*companyCd*/ " +
							"AND hpd.company_cd = charge_history.company_cd " +
							"AND hpd.office_cd = charge_history.office_cd " +
							"AND hpd.term_id = charge_history.term_id " +
							"AND hpd.sales_no = charge_history.sales_no " +
							"AND hpd.sales_details_no = charge_history.sales_details_no " +
					") " +
				"UNION ALL " +
				"SELECT " +
				"    (COALESCE (SUM (hpid.receivable_transfer), 0)) AS receivableTransfer " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"INNER JOIN " +
				"    hire_purchase_import_details hpid " +
				"ON  hpi.company_cd = hpid.company_cd " +
				"AND hpi.office_cd = hpid.office_cd " +
				"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
				"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
				"AND hpi.office_cd = /*officeCd*/ " +
				"AND date_trunc ('day', hpid.receivable_date) = date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				") sub "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectReceivableTransfer( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 売掛入金額金種 振替取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売掛入金 振替
	 */
	@Sql(
			"SELECT " +
			"    SUM(receivableChange) AS receivableChange " +
			"FROM " +
			"( " +
			"SELECT " +
				  "(COALESCE(SUM(hpd.receivable_change), 0)) AS receivableChange " +
			"FROM " +
				"hire_purchase_details hpd " +
			"INNER JOIN sales sal " +
					"ON sal.company_cd = hpd.company_cd " +
					"AND sal.office_cd = hpd.office_cd " +
					"AND sal.sal_term_id = hpd.term_id " +
					"AND sal.sales_no = hpd.sales_no " +
					"AND sal.sal_open_date <= date_trunc('day',CAST(/*date*/ AS timestamp)) " +
				"WHERE " +
					"hpd.company_cd = /*companyCd*/ " +
					"AND hpd.office_cd = /*officeCd*/ " +
					"AND date_trunc('day', hpd.receivable_date) = date_trunc('day',CAST(/*date*/ AS timestamp)) " +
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
							"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
							"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
					") " +
					//コースチケット解約された場合は対象外にする
					"AND NOT EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"sales_course_tickets course " +
						"WHERE " +
							"course.company_cd = /*companyCd*/ " +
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
							"charge.company_cd = /*companyCd*/ " +
							"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
							"AND charge_history.company_cd = charge.company_cd " +
							"AND charge_history.sct_office_cd = charge.office_cd " +
							"AND charge_history.sct_term_id = charge.term_id " +
							"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
						"WHERE " +
							"charge_history.company_cd = /*companyCd*/ " +
							"AND hpd.company_cd = charge_history.company_cd " +
							"AND hpd.office_cd = charge_history.office_cd " +
							"AND hpd.term_id = charge_history.term_id " +
							"AND hpd.sales_no = charge_history.sales_no " +
							"AND hpd.sales_details_no = charge_history.sales_details_no " +
					") " +
				"UNION ALL " +
				"SELECT " +
				"    (COALESCE (SUM (hpid.receivable_change), 0)) AS receivableChange " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"INNER JOIN " +
				"    hire_purchase_import_details hpid " +
				"ON  hpi.company_cd = hpid.company_cd " +
				"AND hpi.office_cd = hpid.office_cd " +
				"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
				"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
				"AND hpi.office_cd = /*officeCd*/ " +
				"AND date_trunc ('day', hpid.receivable_date) = date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				") sub "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectReceivableChange( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 売掛入金額金種 現金件数取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売掛入金 現金件数
	 */
	@Sql(
			"SELECT " +
			"    SUM (totalCashCount) AS totalCashCount " +
			"FROM " +
			"( " +
			"SELECT " +
				  "(COALESCE(COUNT (hpd.receivable_cash), 0)) AS totalCashCount " +
			"FROM " +
				"hire_purchase_details hpd " +
			"INNER JOIN sales sal " +
					"ON sal.company_cd = hpd.company_cd " +
					"AND sal.office_cd = hpd.office_cd " +
					"AND sal.sal_term_id = hpd.term_id " +
					"AND sal.sales_no = hpd.sales_no " +
					"AND sal.sal_open_date <= date_trunc('day',CAST(/*date*/ AS timestamp)) " +
				"WHERE " +
					"hpd.company_cd = /*companyCd*/ " +
					"AND hpd.office_cd = /*officeCd*/ " +
					"AND date_trunc('day', hpd.receivable_date) = date_trunc('day',CAST(/*date*/ AS timestamp)) " +
					"AND hpd.receivable_cash > 0 " +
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
							"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
							"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
					") " +
					//コースチケット解約された場合は対象外にする
					"AND NOT EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"sales_course_tickets course " +
						"WHERE " +
							"course.company_cd = /*companyCd*/ " +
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
							"charge.company_cd = /*companyCd*/ " +
							"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
							"AND charge_history.company_cd = charge.company_cd " +
							"AND charge_history.sct_office_cd = charge.office_cd " +
							"AND charge_history.sct_term_id = charge.term_id " +
							"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
						"WHERE " +
							"charge_history.company_cd = /*companyCd*/ " +
							"AND hpd.company_cd = charge_history.company_cd " +
							"AND hpd.office_cd = charge_history.office_cd " +
							"AND hpd.term_id = charge_history.term_id " +
							"AND hpd.sales_no = charge_history.sales_no " +
							"AND hpd.sales_details_no = charge_history.sales_details_no " +
					") " +
				"UNION ALL " +
				"SELECT " +
				"    (COALESCE (COUNT (hpid.receivable_cash), 0)) AS totalCashCount " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"INNER JOIN " +
				"    hire_purchase_import_details hpid " +
				"ON  hpi.company_cd = hpid.company_cd " +
				"AND hpi.office_cd = hpid.office_cd " +
				"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
				"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
				"AND hpi.office_cd = /*officeCd*/ " +
				"AND date_trunc ('day', hpid.receivable_date) = date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				"AND hpid.receivable_cash > 0 " +
				") sub "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectTotalCashCount( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 売掛入金額金種 クレジット件数取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売掛入金 クレジット件数
	 */
	@Sql(
			"SELECT " +
			"    SUM (totalCreditCount) AS totalCreditCount " +
			"FROM " +
			"( " +
			"SELECT " +
				  "(COALESCE(COUNT (hpd.receivable_credit), 0)) AS totalCreditCount " +
			"FROM " +
				"hire_purchase_details hpd " +
			"INNER JOIN sales sal " +
					"ON sal.company_cd = hpd.company_cd " +
					"AND sal.office_cd = hpd.office_cd " +
					"AND sal.sal_term_id = hpd.term_id " +
					"AND sal.sales_no = hpd.sales_no " +
					"AND sal.sal_open_date <= date_trunc('day',CAST(/*date*/ AS timestamp)) " +
				"WHERE " +
					"hpd.company_cd = /*companyCd*/ " +
					"AND hpd.office_cd = /*officeCd*/ " +
					"AND date_trunc('day', hpd.receivable_date) = date_trunc('day',CAST(/*date*/ AS timestamp)) " +
					"AND hpd.receivable_credit > 0 " +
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
							"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
							"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
					") " +
					//コースチケット解約された場合は対象外にする
					"AND NOT EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"sales_course_tickets course " +
						"WHERE " +
							"course.company_cd = /*companyCd*/ " +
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
							"charge.company_cd = /*companyCd*/ " +
							"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
							"AND charge_history.company_cd = charge.company_cd " +
							"AND charge_history.sct_office_cd = charge.office_cd " +
							"AND charge_history.sct_term_id = charge.term_id " +
							"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
						"WHERE " +
							"charge_history.company_cd = /*companyCd*/ " +
							"AND hpd.company_cd = charge_history.company_cd " +
							"AND hpd.office_cd = charge_history.office_cd " +
							"AND hpd.term_id = charge_history.term_id " +
							"AND hpd.sales_no = charge_history.sales_no " +
							"AND hpd.sales_details_no = charge_history.sales_details_no " +
					") " +
				"UNION ALL " +
				"SELECT " +
				"    (COALESCE (COUNT (hpid.receivable_credit), 0)) AS totalCreditCount " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"INNER JOIN " +
				"    hire_purchase_import_details hpid " +
				"ON  hpi.company_cd = hpid.company_cd " +
				"AND hpi.office_cd = hpid.office_cd " +
				"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
				"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
				"AND hpi.office_cd = /*officeCd*/ " +
				"AND date_trunc ('day', hpid.receivable_date) = date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				"AND hpid.receivable_credit > 0 " +
				") sub "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectTotalCreditCount( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 売掛入金額金種 金券件数取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売掛入金 金券件数
	 */
	@Sql(
			"SELECT " +
			"    SUM (totalTicketCount) AS totalTicketCount " +
			"FROM " +
			"( " +
			"SELECT " +
				  "(COALESCE(COUNT (hpd.receivable_ticket), 0)) AS totalTicketCount " +
			"FROM " +
				"hire_purchase_details hpd " +
			"INNER JOIN sales sal " +
					"ON sal.company_cd = hpd.company_cd " +
					"AND sal.office_cd = hpd.office_cd " +
					"AND sal.sal_term_id = hpd.term_id " +
					"AND sal.sales_no = hpd.sales_no " +
					"AND sal.sal_open_date <= date_trunc('day',CAST(/*date*/ AS timestamp)) " +
				"WHERE " +
					"hpd.company_cd = /*companyCd*/ " +
					"AND hpd.office_cd = /*officeCd*/ " +
					"AND date_trunc('day', hpd.receivable_date) = date_trunc('day',CAST(/*date*/ AS timestamp)) " +
					"AND hpd.receivable_ticket > 0 " +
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
							"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
							"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
					") " +
					//コースチケット解約された場合は対象外にする
					"AND NOT EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"sales_course_tickets course " +
						"WHERE " +
							"course.company_cd = /*companyCd*/ " +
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
							"charge.company_cd = /*companyCd*/ " +
							"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
							"AND charge_history.company_cd = charge.company_cd " +
							"AND charge_history.sct_office_cd = charge.office_cd " +
							"AND charge_history.sct_term_id = charge.term_id " +
							"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
						"WHERE " +
							"charge_history.company_cd = /*companyCd*/ " +
							"AND hpd.company_cd = charge_history.company_cd " +
							"AND hpd.office_cd = charge_history.office_cd " +
							"AND hpd.term_id = charge_history.term_id " +
							"AND hpd.sales_no = charge_history.sales_no " +
							"AND hpd.sales_details_no = charge_history.sales_details_no " +
					") " +
				"UNION ALL " +
				"SELECT " +
				"    (COALESCE (COUNT (hpid.receivable_ticket), 0)) AS totalTicketCount " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"INNER JOIN " +
				"    hire_purchase_import_details hpid " +
				"ON  hpi.company_cd = hpid.company_cd " +
				"AND hpi.office_cd = hpid.office_cd " +
				"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
				"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
				"AND hpi.office_cd = /*officeCd*/ " +
				"AND date_trunc ('day', hpid.receivable_date) = date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				"AND hpid.receivable_ticket > 0 " +
				") sub "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectTotalTicketCount( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 売掛入金額金種 送金件数取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売掛入金 送金件数
	 */
	@Sql(
			"SELECT " +
			"    SUM (totalremittanceCount) AS totalremittanceCount " +
			"FROM " +
			"( " +
			"SELECT " +
				  "(COALESCE(COUNT (hpd.receivable_remittance), 0)) AS totalremittanceCount " +
			"FROM " +
				"hire_purchase_details hpd " +
			"INNER JOIN sales sal " +
					"ON sal.company_cd = hpd.company_cd " +
					"AND sal.office_cd = hpd.office_cd " +
					"AND sal.sal_term_id = hpd.term_id " +
					"AND sal.sales_no = hpd.sales_no " +
					"AND sal.sal_open_date <= date_trunc('day',CAST(/*date*/ AS timestamp)) " +
				"WHERE " +
					"hpd.company_cd = /*companyCd*/ " +
					"AND hpd.office_cd = /*officeCd*/ " +
					"AND date_trunc('day', hpd.receivable_date) = date_trunc('day',CAST(/*date*/ AS timestamp)) " +
					"AND hpd.receivable_remittance > 0 " +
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
							"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
							"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
					") " +
					//コースチケット解約された場合は対象外にする
					"AND NOT EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"sales_course_tickets course " +
						"WHERE " +
							"course.company_cd = /*companyCd*/ " +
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
							"charge.company_cd = /*companyCd*/ " +
							"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
							"AND charge_history.company_cd = charge.company_cd " +
							"AND charge_history.sct_office_cd = charge.office_cd " +
							"AND charge_history.sct_term_id = charge.term_id " +
							"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
						"WHERE " +
							"charge_history.company_cd = /*companyCd*/ " +
							"AND hpd.company_cd = charge_history.company_cd " +
							"AND hpd.office_cd = charge_history.office_cd " +
							"AND hpd.term_id = charge_history.term_id " +
							"AND hpd.sales_no = charge_history.sales_no " +
							"AND hpd.sales_details_no = charge_history.sales_details_no " +
					") " +
				"UNION ALL " +
				"SELECT " +
				"    (COALESCE (COUNT (hpid.receivable_remittance), 0)) AS totalremittanceCount " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"INNER JOIN " +
				"    hire_purchase_import_details hpid " +
				"ON  hpi.company_cd = hpid.company_cd " +
				"AND hpi.office_cd = hpid.office_cd " +
				"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
				"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
				"AND hpi.office_cd = /*officeCd*/ " +
				"AND date_trunc ('day', hpid.receivable_date) = date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				"AND hpid.receivable_remittance > 0 " +
				") sub "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectTotalRemittanceCount( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 売掛入金額金種 振込件数取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売掛入金 振込件数
	 */
	@Sql(
			"SELECT " +
			"    SUM (totalTransferCount) AS totalTransferCount " +
			"FROM " +
			"( " +
			"SELECT " +
				  "(COALESCE(COUNT (hpd.receivable_transfer), 0)) AS totalTransferCount " +
			"FROM " +
				"hire_purchase_details hpd " +
			"INNER JOIN sales sal " +
					"ON sal.company_cd = hpd.company_cd " +
					"AND sal.office_cd = hpd.office_cd " +
					"AND sal.sal_term_id = hpd.term_id " +
					"AND sal.sales_no = hpd.sales_no " +
					"AND sal.sal_open_date <= date_trunc('day',CAST(/*date*/ AS timestamp)) " +
				"WHERE " +
					"hpd.company_cd = /*companyCd*/ " +
					"AND hpd.office_cd = /*officeCd*/ " +
					"AND date_trunc('day', hpd.receivable_date) = date_trunc('day',CAST(/*date*/ AS timestamp)) " +
					"AND hpd.receivable_transfer > 0 " +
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
							"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
							"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
					") " +
					//コースチケット解約された場合は対象外にする
					"AND NOT EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"sales_course_tickets course " +
						"WHERE " +
							"course.company_cd = /*companyCd*/ " +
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
							"charge.company_cd = /*companyCd*/ " +
							"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
							"AND charge_history.company_cd = charge.company_cd " +
							"AND charge_history.sct_office_cd = charge.office_cd " +
							"AND charge_history.sct_term_id = charge.term_id " +
							"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
						"WHERE " +
							"charge_history.company_cd = /*companyCd*/ " +
							"AND hpd.company_cd = charge_history.company_cd " +
							"AND hpd.office_cd = charge_history.office_cd " +
							"AND hpd.term_id = charge_history.term_id " +
							"AND hpd.sales_no = charge_history.sales_no " +
							"AND hpd.sales_details_no = charge_history.sales_details_no " +
					") " +
				"UNION ALL " +
				"SELECT " +
				"    (COALESCE (COUNT (hpid.receivable_transfer), 0)) AS totalTransferCount " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"INNER JOIN " +
				"    hire_purchase_import_details hpid " +
				"ON  hpi.company_cd = hpid.company_cd " +
				"AND hpi.office_cd = hpid.office_cd " +
				"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
				"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
				"AND hpi.office_cd = /*officeCd*/ " +
				"AND date_trunc ('day', hpid.receivable_date) = date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				"AND hpid.receivable_transfer > 0 " +
				") sub "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectTotalTransferCount( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 売掛入金額金種 振替件数取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売掛入金 振替件数
	 */
	@Sql(
			"SELECT " +
			"    SUM (totalChangeCount) AS totalChangeCount " +
			"FROM " +
			"( " +
			"SELECT " +
				  "(COALESCE(COUNT (hpd.receivable_change), 0)) AS totalChangeCount " +
			"FROM " +
				"hire_purchase_details hpd " +
			"INNER JOIN sales sal " +
					"ON sal.company_cd = hpd.company_cd " +
					"AND sal.office_cd = hpd.office_cd " +
					"AND sal.sal_term_id = hpd.term_id " +
					"AND sal.sales_no = hpd.sales_no " +
					"AND sal.sal_open_date <= date_trunc('day',CAST(/*date*/ AS timestamp)) " +
				"WHERE " +
					"hpd.company_cd = /*companyCd*/ " +
					"AND hpd.office_cd = /*officeCd*/ " +
					"AND date_trunc('day', hpd.receivable_date) = date_trunc('day',CAST(/*date*/ AS timestamp)) " +
					"AND hpd.receivable_change > 0 " +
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
							"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
							"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
					") " +
					//コースチケット解約された場合は対象外にする
					"AND NOT EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"sales_course_tickets course " +
						"WHERE " +
							"course.company_cd = /*companyCd*/ " +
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
							"charge.company_cd = /*companyCd*/ " +
							"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
							"AND charge_history.company_cd = charge.company_cd " +
							"AND charge_history.sct_office_cd = charge.office_cd " +
							"AND charge_history.sct_term_id = charge.term_id " +
							"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
						"WHERE " +
							"charge_history.company_cd = /*companyCd*/ " +
							"AND hpd.company_cd = charge_history.company_cd " +
							"AND hpd.office_cd = charge_history.office_cd " +
							"AND hpd.term_id = charge_history.term_id " +
							"AND hpd.sales_no = charge_history.sales_no " +
							"AND hpd.sales_details_no = charge_history.sales_details_no " +
					") " +
				"UNION ALL " +
				"SELECT " +
				"    (COALESCE (COUNT (hpid.receivable_change), 0)) AS totalChangeCount " +
				"FROM " +
				"    hire_purchase_import hpi " +
				"INNER JOIN " +
				"    hire_purchase_import_details hpid " +
				"ON  hpi.company_cd = hpid.company_cd " +
				"AND hpi.office_cd = hpid.office_cd " +
				"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
				"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				"WHERE " +
				"    hpi.company_cd = /*companyCd*/ " +
				"AND hpi.office_cd = /*officeCd*/ " +
				"AND date_trunc ('day', hpid.receivable_date) = date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
				"AND hpid.receivable_change > 0 " +
				") sub "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectTotalChangeCount( Integer companyCd, Integer officeCd, Timestamp date );

	@Sql(
			"SELECT " +
			"   SUM(tax) AS payment_receivable_tax " +
			"FROM ( " +
			"SELECT " +
			"  COALESCE(  " +
			"    SUM(  " +
			"      trunc(  " +
			"        cast (receivablePayment as dec) * consumption_tax_rate / (100 + consumption_tax_rate) " +
			"      ) " +
			"    )  " +
			"    , 0 " +
			"  ) AS tax  " +
			"FROM " +
			"  (  " +
			"    SELECT " +
			"      (  " +
			"        COALESCE(hpd.receivable_cash, 0) + COALESCE(hpd.receivable_credit, 0) + COALESCE(hpd.receivable_ticket, 0) " +
			"        + COALESCE(hpd.receivable_remittance, 0) + COALESCE(hpd.receivable_transfer, 0) + COALESCE(hpd.receivable_change, 0) " +
			"      ) AS receivablePayment " +
			"      , COALESCE(st.consumption_tax_rate, 0) AS consumption_tax_rate  " +
			"    FROM " +
			"      hire_purchase_details hpd  " +
			"      INNER JOIN sales sal " +
			"         ON sal.company_cd = hpd.company_cd " +
			"         AND sal.office_cd = hpd.office_cd " +
			"         AND sal.sal_term_id = hpd.term_id " +
			"         AND sal.sales_no = hpd.sales_no " +
			"         AND sal.sal_open_date <= date_trunc('day',CAST(/*date*/ AS timestamp)) " +
			"      LEFT OUTER JOIN sales_details_tax st  " +
			"        ON hpd.company_cd = st.company_cd  " +
			"        AND hpd.office_cd = st.office_cd  " +
			"        AND hpd.term_id = st.term_id  " +
			"        AND hpd.sales_no = st.sales_no  " +
			"        AND hpd.sales_details_no = st.sales_details_no " +
			"    WHERE " +
			"      hpd.company_cd = /*companyCd*/ " +
			"      AND hpd.office_cd = /*officeCd*/ " +
			"      AND date_trunc('day', hpd.receivable_date) = date_trunc('day',CAST(/*date*/ AS timestamp)) " +
			"  ) dtl " +
			"UNION ALL " +
			"SELECT " +
			"  COALESCE(  " +
			"    SUM(  " +
			"      trunc(  " +
			"        cast (receivablePayment as dec) * consumption_tax_rate / (100 + consumption_tax_rate) " +
			"      ) " +
			"    )  " +
			"    , 0 " +
			"  ) AS tax  " +
			"FROM " +
			"  (  " +
			"    SELECT " +
			"      (  " +
			"        COALESCE(hpi.receivable_cash, 0) + COALESCE(hpi.receivable_credit, 0) + COALESCE(hpi.receivable_ticket, 0) " +
			"        + COALESCE(hpi.receivable_remittance, 0) + COALESCE(hpi.receivable_transfer, 0) + COALESCE(hpi.receivable_change, 0) " +
			"      ) AS receivablePayment " +
			"      , COALESCE(CASE WHEN gt.goods_tax_rate IS NULL THEN " +
			"           ctr.ctr_rate " +
			"         ELSE gt.goods_tax_rate " +
			"         END, 0) AS consumption_tax_rate  " +
			"    FROM " +
			"        hire_purchase_import hpi " +
			"    INNER JOIN " +
			"        hire_purchase_import_details hpid " +
			"    ON  hpi.company_cd = hpid.company_cd " +
			"       AND hpi.office_cd = hpid.office_cd " +
			"       AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
			"       AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
			"    INNER JOIN goods g ON " +
			"       hpi.goods_id = g.gds_goods_id " +
			"    LEFT OUTER JOIN goods_tax gt ON " +
			"       g.gds_goods_tax_cd = gt.goods_tax_cd " +
			"      AND g.company_cd = gt.company_cd " +
			"    LEFT OUTER JOIN consumption_tax_rate ctr ON " +
			"       hpi.company_cd = ctr.company_cd " +
			"    AND CAST(/*date*/ AS timestamp) BETWEEN ctr.ctr_start_date AND ctr.ctr_end_date " +
			"    WHERE " +
			"        hpi.company_cd = /*companyCd*/ " +
			"       AND hpi.office_cd = /*officeCd*/ " +
			"       AND date_trunc ('day', hpid.receivable_date) = date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
			"  ) imp " +
			") sub "
		)
		@Arguments( { "companyCd", "officeCd", "date" })
		public Integer selectReceivablePaymentTaxDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと 売掛金入金額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金入金額
	 */
	@Sql(
		"SELECT " +
		"    SUM(receivablePayment) AS receivablePayment " +
		"FROM " +
		"( " +
		"SELECT " +
		   "(COALESCE(SUM(hpd.receivable_cash), 0) + COALESCE(SUM(hpd.receivable_credit), 0) + COALESCE(SUM(hpd.receivable_ticket), 0) " +
		   " + COALESCE(SUM(hpd.receivable_remittance), 0) + COALESCE(SUM(hpd.receivable_transfer), 0) + COALESCE(SUM(hpd.receivable_change), 0) " +
		   ") AS receivablePayment " +
		"FROM " +
			"hire_purchase_details hpd " +
		"INNER JOIN " +
				"sales sal " +
			"ON sal.company_cd = hpd.company_cd " +
			"AND sal.office_cd = hpd.office_cd " +
			"AND sal.sal_term_id = hpd.term_id " +
			"AND sal.sales_no = hpd.sales_no " +
			"AND sal.sal_open_date <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
			"hpd.company_cd = /*companyCd*/ " +
			"AND hpd.office_cd = /*officeCd*/ " +
			"AND date_trunc ('day' ,hpd.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
			"AND date_trunc ('day' ,hpd.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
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
					"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
					"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
			") " +
			//コースチケット解約された場合は対象外にする
			"AND NOT EXISTS( " +
				"SELECT " +
					"* " +
				"FROM " +
					"sales_course_tickets course " +
				"WHERE " +
					"course.company_cd = /*companyCd*/ " +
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
					"charge.company_cd = /*companyCd*/ " +
					"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
					"AND charge_history.company_cd = charge.company_cd " +
					"AND charge_history.sct_office_cd = charge.office_cd " +
					"AND charge_history.sct_term_id = charge.term_id " +
					"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
				"WHERE " +
					"charge_history.company_cd = /*companyCd*/ " +
					"AND hpd.company_cd = charge_history.company_cd " +
					"AND hpd.office_cd = charge_history.office_cd " +
					"AND hpd.term_id = charge_history.term_id " +
					"AND hpd.sales_no = charge_history.sales_no " +
					"AND hpd.sales_details_no = charge_history.sales_details_no " +
			") " +
		"UNION ALL " +
		"SELECT " +
		"    (COALESCE (SUM (hpid.receivable_cash), 0) + COALESCE (SUM (hpid.receivable_credit), 0) + COALESCE (SUM (hpid.receivable_ticket), 0) " +
			" + COALESCE(SUM(hpid.receivable_remittance), 0) + COALESCE(SUM(hpid.receivable_transfer), 0) + COALESCE(SUM(hpid.receivable_change), 0) " +
		   ") AS receivablePayment " +
		"FROM " +
		"    hire_purchase_import hpi " +
		"INNER JOIN " +
		"    hire_purchase_import_details hpid " +
		"ON  hpi.company_cd = hpid.company_cd " +
		"AND hpi.office_cd = hpid.office_cd " +
		"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
		"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
		"    hpi.company_cd = /*companyCd*/ " +
		"AND hpi.office_cd = /*officeCd*/ " +
		"AND date_trunc ('day' ,hpid.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
		"AND date_trunc ('day' ,hpid.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		") sub "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectReceivablePaymentRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 売掛金残金 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売掛金残金額
	 */
	@Sql(
	//receivableは支払時点の売掛金残金で、その額の通り支払われているとは限らない
	//売掛金残金は実際の支払額を引いて求める
	//また2回目以降の支払時の売掛金残金は新規発生したものではないので除外する
		"SELECT " +
		"    SUM(receivable) AS receivable " +
		"FROM " +
		"( " +
		"SELECT " +
			"COALESCE(SUM(" +
				"  (CASE WHEN hpd.hp_round_no = 1 THEN hpd.receivable ELSE 0 END)" +
				"- (CASE WHEN date_trunc('day', hpd.receivable_date) <= date_trunc('day',CAST(/*date*/ AS timestamp)) THEN hpd.receivable_cash + hpd.receivable_credit + hpd.receivable_ticket + hpd.receivable_remittance + hpd.receivable_transfer + hpd.receivable_change ELSE 0 END)" +
			"), 0) AS receivable " +
		"FROM " +
			"hire_purchase_details hpd " +
		"INNER JOIN sales sal " +
			"ON sal.company_cd = hpd.company_cd " +
			"AND sal.office_cd = hpd.office_cd " +
			"AND sal.sal_term_id = hpd.term_id " +
			"AND sal.sales_no = hpd.sales_no " +
			"AND sal.sal_open_date <= date_trunc('day',CAST(/*date*/ AS timestamp)) " +
		"WHERE " +
			"hpd.company_cd = /*companyCd*/ " +
			"AND hpd.office_cd = /*officeCd*/ " +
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
					"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
					"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
			") " +
			//コースチケット解約された場合は対象外にする
			"AND NOT EXISTS( " +
				"SELECT " +
					"* " +
				"FROM " +
					"sales_course_tickets course " +
				"WHERE " +
					"course.company_cd = /*companyCd*/ " +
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
					"charge.company_cd = /*companyCd*/ " +
					"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
					"AND charge_history.company_cd = charge.company_cd " +
					"AND charge_history.sct_office_cd = charge.office_cd " +
					"AND charge_history.sct_term_id = charge.term_id " +
					"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
				"WHERE " +
					"charge_history.company_cd = /*companyCd*/ " +
					"AND hpd.company_cd = charge_history.company_cd " +
					"AND hpd.office_cd = charge_history.office_cd " +
					"AND hpd.term_id = charge_history.term_id " +
					"AND hpd.sales_no = charge_history.sales_no " +
					"AND hpd.sales_details_no = charge_history.sales_details_no " +
			") " +
		"UNION ALL " +
		"SELECT " +
		"   COALESCE(SUM(" +
		"      (CASE WHEN hpid.hp_round_no = 1 THEN hpid.receivable ELSE 0 END) " +
		"    - (CASE WHEN date_trunc ('day', hpid.receivable_date) <= date_trunc ('day', CAST (/*date*/ AS timestamp)) THEN hpid.receivable_cash + hpid.receivable_credit + hpid.receivable_ticket + hpid.receivable_remittance + hpid.receivable_transfer + hpid.receivable_change ELSE 0 END)" +
		"   ), 0) AS receivable " +
		"FROM " +
		"    hire_purchase_import hpi " +
		"INNER JOIN " +
		"    hire_purchase_import_details hpid " +
		"ON  hpi.company_cd = hpid.company_cd " +
		"AND hpi.office_cd = hpid.office_cd " +
		"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
		"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*date*/ AS timestamp)) " +
		"WHERE " +
		"    hpi.company_cd = /*companyCd*/ " +
		"AND hpi.office_cd = /*officeCd*/ " +
		") sub "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectReceivableRemainingDays( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された期間の店舗ごと 売掛金種 現金 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 現金
	 */
	@Sql(
			"SELECT " +
			"    SUM (receivableCash) AS receivableCash " +
			"FROM " +
			"( " +
			"SELECT " +
			   "(COALESCE(SUM(hpd.receivable_cash), 0)) AS receivableCash " +
			"FROM " +
				"hire_purchase_details hpd " +
			"INNER JOIN " +
					"sales sal " +
				"ON sal.company_cd = hpd.company_cd " +
				"AND sal.office_cd = hpd.office_cd " +
				"AND sal.sal_term_id = hpd.term_id " +
				"AND sal.sales_no = hpd.sales_no " +
				"AND sal.sal_open_date <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
			"WHERE " +
				"hpd.company_cd = /*companyCd*/ " +
				"AND hpd.office_cd = /*officeCd*/ " +
				"AND date_trunc ('day' ,hpd.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
				"AND date_trunc ('day' ,hpd.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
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
						"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
						"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
				") " +
				//コースチケット解約された場合は対象外にする
				"AND NOT EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"sales_course_tickets course " +
					"WHERE " +
						"course.company_cd = /*companyCd*/ " +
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
						"charge.company_cd = /*companyCd*/ " +
						"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
						"AND charge_history.company_cd = charge.company_cd " +
						"AND charge_history.sct_office_cd = charge.office_cd " +
						"AND charge_history.sct_term_id = charge.term_id " +
						"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
					"WHERE " +
						"charge_history.company_cd = /*companyCd*/ " +
						"AND hpd.company_cd = charge_history.company_cd " +
						"AND hpd.office_cd = charge_history.office_cd " +
						"AND hpd.term_id = charge_history.term_id " +
						"AND hpd.sales_no = charge_history.sales_no " +
						"AND hpd.sales_details_no = charge_history.sales_details_no " +
				") " +
			"UNION ALL " +
			"SELECT " +
			"    (COALESCE (SUM (hpid.receivable_cash), 0)) AS receivableCash " +
			"FROM " +
			"    hire_purchase_import hpi " +
			"INNER JOIN " +
			"    hire_purchase_import_details hpid " +
			"ON  hpi.company_cd = hpid.company_cd " +
			"AND hpi.office_cd = hpid.office_cd " +
			"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
			"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*endDate*/ AS timestamp)) " +
			"WHERE " +
			"    hpi.company_cd = /*companyCd*/ " +
			"AND hpi.office_cd = /*officeCd*/ " +
			"AND date_trunc ('day' ,hpid.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
			"AND date_trunc ('day' ,hpid.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
			") sub "
		)
		@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectReceivableMonthCash( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された期間の店舗ごと 売掛金種 クレジット 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 クレジット
	 */
	@Sql(
			"SELECT " +
			"    SUM (receivableCredit) AS receivableCredit " +
			"FROM " +
			"( " +
			"SELECT " +
		   "(COALESCE(SUM(hpd.receivable_credit), 0)) AS receivableCredit " +
			"FROM " +
				"hire_purchase_details hpd " +
			"INNER JOIN " +
					"sales sal " +
				"ON sal.company_cd = hpd.company_cd " +
				"AND sal.office_cd = hpd.office_cd " +
				"AND sal.sal_term_id = hpd.term_id " +
				"AND sal.sales_no = hpd.sales_no " +
				"AND sal.sal_open_date <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
			"WHERE " +
				"hpd.company_cd = /*companyCd*/ " +
				"AND hpd.office_cd = /*officeCd*/ " +
				"AND date_trunc ('day' ,hpd.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
				"AND date_trunc ('day' ,hpd.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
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
						"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
						"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
				") " +
				//コースチケット解約された場合は対象外にする
				"AND NOT EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"sales_course_tickets course " +
					"WHERE " +
						"course.company_cd = /*companyCd*/ " +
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
						"charge.company_cd = /*companyCd*/ " +
						"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
						"AND charge_history.company_cd = charge.company_cd " +
						"AND charge_history.sct_office_cd = charge.office_cd " +
						"AND charge_history.sct_term_id = charge.term_id " +
						"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
					"WHERE " +
						"charge_history.company_cd = /*companyCd*/ " +
						"AND hpd.company_cd = charge_history.company_cd " +
						"AND hpd.office_cd = charge_history.office_cd " +
						"AND hpd.term_id = charge_history.term_id " +
						"AND hpd.sales_no = charge_history.sales_no " +
						"AND hpd.sales_details_no = charge_history.sales_details_no " +
				") " +
			"UNION ALL " +
			"SELECT " +
			"    (COALESCE (SUM (hpid.receivable_credit), 0)) AS receivableCredit " +
			"FROM " +
			"    hire_purchase_import hpi " +
			"INNER JOIN " +
			"    hire_purchase_import_details hpid " +
			"ON  hpi.company_cd = hpid.company_cd " +
			"AND hpi.office_cd = hpid.office_cd " +
			"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
			"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*endDate*/ AS timestamp)) " +
			"WHERE " +
			"    hpi.company_cd = /*companyCd*/ " +
			"AND hpi.office_cd = /*officeCd*/ " +
			"AND date_trunc ('day' ,hpid.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
			"AND date_trunc ('day' ,hpid.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
			") sub "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectReceivableMonthCredit( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された期間の店舗ごと 売掛金種 金券 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 金券
	 */
	@Sql(
		"SELECT " +
		"    SUM (receivableTicket) AS receivableTicket " +
		"FROM " +
		"( " +
		"SELECT " +
			"(COALESCE(SUM(hpd.receivable_ticket), 0)) AS receivableTicket " +
		"FROM " +
			"hire_purchase_details hpd " +
		"INNER JOIN " +
				"sales sal " +
			"ON sal.company_cd = hpd.company_cd " +
			"AND sal.office_cd = hpd.office_cd " +
			"AND sal.sal_term_id = hpd.term_id " +
			"AND sal.sales_no = hpd.sales_no " +
			"AND sal.sal_open_date <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
			"hpd.company_cd = /*companyCd*/ " +
			"AND hpd.office_cd = /*officeCd*/ " +
			"AND date_trunc ('day' ,hpd.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
			"AND date_trunc ('day' ,hpd.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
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
					"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
					"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
			") " +
			//コースチケット解約された場合は対象外にする
			"AND NOT EXISTS( " +
				"SELECT " +
					"* " +
				"FROM " +
					"sales_course_tickets course " +
				"WHERE " +
					"course.company_cd = /*companyCd*/ " +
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
					"charge.company_cd = /*companyCd*/ " +
					"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
					"AND charge_history.company_cd = charge.company_cd " +
					"AND charge_history.sct_office_cd = charge.office_cd " +
					"AND charge_history.sct_term_id = charge.term_id " +
					"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
				"WHERE " +
					"charge_history.company_cd = /*companyCd*/ " +
					"AND hpd.company_cd = charge_history.company_cd " +
					"AND hpd.office_cd = charge_history.office_cd " +
					"AND hpd.term_id = charge_history.term_id " +
					"AND hpd.sales_no = charge_history.sales_no " +
					"AND hpd.sales_details_no = charge_history.sales_details_no " +
			") " +
		"UNION ALL " +
		"SELECT " +
		"    (COALESCE (SUM (hpid.receivable_ticket), 0)) AS receivableTicket " +
		"FROM " +
		"    hire_purchase_import hpi " +
		"INNER JOIN " +
		"    hire_purchase_import_details hpid " +
		"ON  hpi.company_cd = hpid.company_cd " +
		"AND hpi.office_cd = hpid.office_cd " +
		"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
		"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
		"    hpi.company_cd = /*companyCd*/ " +
		"AND hpi.office_cd = /*officeCd*/ " +
		"AND date_trunc ('day' ,hpid.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
		"AND date_trunc ('day' ,hpid.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		") sub "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectReceivableMonthTicket( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された期間の店舗ごと 売掛金種 送金 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 送金
	 */
	@Sql(
		"SELECT " +
		"    SUM (receivableRemittance) AS receivableRemittance " +
		"FROM " +
		"( " +
		"SELECT " +
		   "(COALESCE(SUM(hpd.receivable_remittance), 0)) AS receivableRemittance " +
		"FROM " +
			"hire_purchase_details hpd " +
		"INNER JOIN " +
				"sales sal " +
			"ON sal.company_cd = hpd.company_cd " +
			"AND sal.office_cd = hpd.office_cd " +
			"AND sal.sal_term_id = hpd.term_id " +
			"AND sal.sales_no = hpd.sales_no " +
			"AND sal.sal_open_date <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
			"hpd.company_cd = /*companyCd*/ " +
			"AND hpd.office_cd = /*officeCd*/ " +
			"AND date_trunc ('day' ,hpd.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
			"AND date_trunc ('day' ,hpd.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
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
					"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
					"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
			") " +
			//コースチケット解約された場合は対象外にする
			"AND NOT EXISTS( " +
				"SELECT " +
					"* " +
				"FROM " +
					"sales_course_tickets course " +
				"WHERE " +
					"course.company_cd = /*companyCd*/ " +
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
					"charge.company_cd = /*companyCd*/ " +
					"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
					"AND charge_history.company_cd = charge.company_cd " +
					"AND charge_history.sct_office_cd = charge.office_cd " +
					"AND charge_history.sct_term_id = charge.term_id " +
					"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
				"WHERE " +
					"charge_history.company_cd = /*companyCd*/ " +
					"AND hpd.company_cd = charge_history.company_cd " +
					"AND hpd.office_cd = charge_history.office_cd " +
					"AND hpd.term_id = charge_history.term_id " +
					"AND hpd.sales_no = charge_history.sales_no " +
					"AND hpd.sales_details_no = charge_history.sales_details_no " +
			") " +
		"UNION ALL " +
		"SELECT " +
		"    (COALESCE (SUM (hpid.receivable_remittance), 0)) AS receivableRemittance " +
		"FROM " +
		"    hire_purchase_import hpi " +
		"INNER JOIN " +
		"    hire_purchase_import_details hpid " +
		"ON  hpi.company_cd = hpid.company_cd " +
		"AND hpi.office_cd = hpid.office_cd " +
		"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
		"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
		"    hpi.company_cd = /*companyCd*/ " +
		"AND hpi.office_cd = /*officeCd*/ " +
		"AND date_trunc ('day' ,hpid.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
		"AND date_trunc ('day' ,hpid.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		") sub "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectReceivableMonthRemittance( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された期間の店舗ごと 売掛金種 振込 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 振込
	 */
	@Sql(
		"SELECT " +
		"    SUM (receivableTransfer) AS receivableTransfer " +
		"FROM " +
		"( " +
		"SELECT " +
		   "(COALESCE(SUM(hpd.receivable_transfer), 0)) AS receivableTransfer " +
		"FROM " +
			"hire_purchase_details hpd " +
		"INNER JOIN " +
				"sales sal " +
			"ON sal.company_cd = hpd.company_cd " +
			"AND sal.office_cd = hpd.office_cd " +
			"AND sal.sal_term_id = hpd.term_id " +
			"AND sal.sales_no = hpd.sales_no " +
			"AND sal.sal_open_date <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
			"hpd.company_cd = /*companyCd*/ " +
			"AND hpd.office_cd = /*officeCd*/ " +
			"AND date_trunc ('day' ,hpd.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
			"AND date_trunc ('day' ,hpd.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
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
					"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
					"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
			") " +
			//コースチケット解約された場合は対象外にする
			"AND NOT EXISTS( " +
				"SELECT " +
					"* " +
				"FROM " +
					"sales_course_tickets course " +
				"WHERE " +
					"course.company_cd = /*companyCd*/ " +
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
					"charge.company_cd = /*companyCd*/ " +
					"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
					"AND charge_history.company_cd = charge.company_cd " +
					"AND charge_history.sct_office_cd = charge.office_cd " +
					"AND charge_history.sct_term_id = charge.term_id " +
					"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
				"WHERE " +
					"charge_history.company_cd = /*companyCd*/ " +
					"AND hpd.company_cd = charge_history.company_cd " +
					"AND hpd.office_cd = charge_history.office_cd " +
					"AND hpd.term_id = charge_history.term_id " +
					"AND hpd.sales_no = charge_history.sales_no " +
					"AND hpd.sales_details_no = charge_history.sales_details_no " +
			") " +
		"UNION ALL " +
		"SELECT " +
		"    (COALESCE (SUM (hpid.receivable_transfer), 0)) AS receivableTransfer " +
		"FROM " +
		"    hire_purchase_import hpi " +
		"INNER JOIN " +
		"    hire_purchase_import_details hpid " +
		"ON  hpi.company_cd = hpid.company_cd " +
		"AND hpi.office_cd = hpid.office_cd " +
		"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
		"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
		"    hpi.company_cd = /*companyCd*/ " +
		"AND hpi.office_cd = /*officeCd*/ " +
		"AND date_trunc ('day' ,hpid.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
		"AND date_trunc ('day' ,hpid.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		") sub "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectReceivableMonthTransfer( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された期間の店舗ごと 売掛金種 振替 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 振替
	 */
	@Sql(
		"SELECT " +
		"    SUM (receivableChange) AS receivableChange " +
		"FROM " +
		"( " +
		"SELECT " +
		   "(COALESCE(SUM(hpd.receivable_change), 0)) AS receivableChange " +
		"FROM " +
			"hire_purchase_details hpd " +
		"INNER JOIN " +
				"sales sal " +
			"ON sal.company_cd = hpd.company_cd " +
			"AND sal.office_cd = hpd.office_cd " +
			"AND sal.sal_term_id = hpd.term_id " +
			"AND sal.sales_no = hpd.sales_no " +
			"AND sal.sal_open_date <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
			"hpd.company_cd = /*companyCd*/ " +
			"AND hpd.office_cd = /*officeCd*/ " +
			"AND date_trunc ('day' ,hpd.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
			"AND date_trunc ('day' ,hpd.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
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
					"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
					"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
			") " +
			//コースチケット解約された場合は対象外にする
			"AND NOT EXISTS( " +
				"SELECT " +
					"* " +
				"FROM " +
					"sales_course_tickets course " +
				"WHERE " +
					"course.company_cd = /*companyCd*/ " +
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
					"charge.company_cd = /*companyCd*/ " +
					"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
					"AND charge_history.company_cd = charge.company_cd " +
					"AND charge_history.sct_office_cd = charge.office_cd " +
					"AND charge_history.sct_term_id = charge.term_id " +
					"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
				"WHERE " +
					"charge_history.company_cd = /*companyCd*/ " +
					"AND hpd.company_cd = charge_history.company_cd " +
					"AND hpd.office_cd = charge_history.office_cd " +
					"AND hpd.term_id = charge_history.term_id " +
					"AND hpd.sales_no = charge_history.sales_no " +
					"AND hpd.sales_details_no = charge_history.sales_details_no " +
			") " +
		"UNION ALL " +
		"SELECT " +
		"    (COALESCE (SUM (hpid.receivable_change), 0)) AS receivableChange " +
		"FROM " +
		"    hire_purchase_import hpi " +
		"INNER JOIN " +
		"    hire_purchase_import_details hpid " +
		"ON  hpi.company_cd = hpid.company_cd " +
		"AND hpi.office_cd = hpid.office_cd " +
		"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
		"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
		"    hpi.company_cd = /*companyCd*/ " +
		"AND hpi.office_cd = /*officeCd*/ " +
		"AND date_trunc ('day' ,hpid.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
		"AND date_trunc ('day' ,hpid.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		") sub "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectReceivableMonthChange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された期間の店舗ごと 売掛金種 現金件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 現金件数
	 */
	@Sql(
			"SELECT " +
			"    SUM (totalCashCount) AS totalCashCount " +
			"FROM " +
			"( " +
			"SELECT " +
			   "(COALESCE(COUNT (hpd.receivable_cash), 0)) AS totalCashCount " +
			"FROM " +
				"hire_purchase_details hpd " +
			"INNER JOIN " +
					"sales sal " +
				"ON sal.company_cd = hpd.company_cd " +
				"AND sal.office_cd = hpd.office_cd " +
				"AND sal.sal_term_id = hpd.term_id " +
				"AND sal.sales_no = hpd.sales_no " +
				"AND sal.sal_open_date <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
			"WHERE " +
				"hpd.company_cd = /*companyCd*/ " +
				"AND hpd.office_cd = /*officeCd*/ " +
				"AND date_trunc ('day' ,hpd.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
				"AND date_trunc ('day' ,hpd.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
				"AND hpd.receivable_cash > 0 " +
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
						"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
						"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
				") " +
				//コースチケット解約された場合は対象外にする
				"AND NOT EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"sales_course_tickets course " +
					"WHERE " +
						"course.company_cd = /*companyCd*/ " +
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
						"charge.company_cd = /*companyCd*/ " +
						"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
						"AND charge_history.company_cd = charge.company_cd " +
						"AND charge_history.sct_office_cd = charge.office_cd " +
						"AND charge_history.sct_term_id = charge.term_id " +
						"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
					"WHERE " +
						"charge_history.company_cd = /*companyCd*/ " +
						"AND hpd.company_cd = charge_history.company_cd " +
						"AND hpd.office_cd = charge_history.office_cd " +
						"AND hpd.term_id = charge_history.term_id " +
						"AND hpd.sales_no = charge_history.sales_no " +
						"AND hpd.sales_details_no = charge_history.sales_details_no " +
				") " +
			"UNION ALL " +
			"SELECT " +
			"    (COALESCE (COUNT (hpid.receivable_cash), 0)) AS totalCashCount " +
			"FROM " +
			"    hire_purchase_import hpi " +
			"INNER JOIN " +
			"    hire_purchase_import_details hpid " +
			"ON  hpi.company_cd = hpid.company_cd " +
			"AND hpi.office_cd = hpid.office_cd " +
			"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
			"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*endDate*/ AS timestamp)) " +
			"WHERE " +
			"    hpi.company_cd = /*companyCd*/ " +
			"AND hpi.office_cd = /*officeCd*/ " +
			"AND date_trunc ('day' ,hpid.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
			"AND date_trunc ('day' ,hpid.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
			"AND hpid.receivable_cash > 0 " +
			") sub "
		)
		@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectTotalMonthCashCount( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された期間の店舗ごと 売掛金種 クレジット件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 クレジット件数
	 */
	@Sql(
		"SELECT " +
		"    SUM (totalCreditCount) AS totalCreditCount " +
		"FROM " +
		"( " +
		"SELECT " +
		   "(COALESCE(COUNT (hpd.receivable_credit), 0)) AS totalCreditCount " +
		"FROM " +
			"hire_purchase_details hpd " +
		"INNER JOIN " +
				"sales sal " +
			"ON sal.company_cd = hpd.company_cd " +
			"AND sal.office_cd = hpd.office_cd " +
			"AND sal.sal_term_id = hpd.term_id " +
			"AND sal.sales_no = hpd.sales_no " +
			"AND sal.sal_open_date <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
			"hpd.company_cd = /*companyCd*/ " +
			"AND hpd.office_cd = /*officeCd*/ " +
			"AND date_trunc ('day' ,hpd.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
			"AND date_trunc ('day' ,hpd.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
			"AND hpd.receivable_credit > 0 " +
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
					"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
					"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
			") " +
			//コースチケット解約された場合は対象外にする
			"AND NOT EXISTS( " +
				"SELECT " +
					"* " +
				"FROM " +
					"sales_course_tickets course " +
				"WHERE " +
					"course.company_cd = /*companyCd*/ " +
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
					"charge.company_cd = /*companyCd*/ " +
					"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
					"AND charge_history.company_cd = charge.company_cd " +
					"AND charge_history.sct_office_cd = charge.office_cd " +
					"AND charge_history.sct_term_id = charge.term_id " +
					"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
				"WHERE " +
					"charge_history.company_cd = /*companyCd*/ " +
					"AND hpd.company_cd = charge_history.company_cd " +
					"AND hpd.office_cd = charge_history.office_cd " +
					"AND hpd.term_id = charge_history.term_id " +
					"AND hpd.sales_no = charge_history.sales_no " +
					"AND hpd.sales_details_no = charge_history.sales_details_no " +
			") " +
		"UNION ALL " +
		"SELECT " +
		"    (COALESCE (COUNT (hpid.receivable_credit), 0)) AS totalCreditCount " +
		"FROM " +
		"    hire_purchase_import hpi " +
		"INNER JOIN " +
		"    hire_purchase_import_details hpid " +
		"ON  hpi.company_cd = hpid.company_cd " +
		"AND hpi.office_cd = hpid.office_cd " +
		"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
		"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
		"    hpi.company_cd = /*companyCd*/ " +
		"AND hpi.office_cd = /*officeCd*/ " +
		"AND date_trunc ('day' ,hpid.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
		"AND date_trunc ('day' ,hpid.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		"AND hpid.receivable_credit > 0 " +
		") sub "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectTotalMonthCreditCount( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された期間の店舗ごと 売掛金種 金券件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 金券件数
	 */
	@Sql(
		"SELECT " +
		"    SUM (totalTicketCount) AS totalTicketCount " +
		"FROM " +
		"( " +
		"SELECT " +
		   "(COALESCE(COUNT (hpd.receivable_ticket), 0)) AS totalTicketCount " +
		"FROM " +
			"hire_purchase_details hpd " +
		"INNER JOIN " +
				"sales sal " +
			"ON sal.company_cd = hpd.company_cd " +
			"AND sal.office_cd = hpd.office_cd " +
			"AND sal.sal_term_id = hpd.term_id " +
			"AND sal.sales_no = hpd.sales_no " +
			"AND sal.sal_open_date <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
			"hpd.company_cd = /*companyCd*/ " +
			"AND hpd.office_cd = /*officeCd*/ " +
			"AND date_trunc ('day' ,hpd.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
			"AND date_trunc ('day' ,hpd.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
			"AND hpd.receivable_ticket > 0 " +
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
					"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
					"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
			") " +
			//コースチケット解約された場合は対象外にする
			"AND NOT EXISTS( " +
				"SELECT " +
					"* " +
				"FROM " +
					"sales_course_tickets course " +
				"WHERE " +
					"course.company_cd = /*companyCd*/ " +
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
					"charge.company_cd = /*companyCd*/ " +
					"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
					"AND charge_history.company_cd = charge.company_cd " +
					"AND charge_history.sct_office_cd = charge.office_cd " +
					"AND charge_history.sct_term_id = charge.term_id " +
					"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
				"WHERE " +
					"charge_history.company_cd = /*companyCd*/ " +
					"AND hpd.company_cd = charge_history.company_cd " +
					"AND hpd.office_cd = charge_history.office_cd " +
					"AND hpd.term_id = charge_history.term_id " +
					"AND hpd.sales_no = charge_history.sales_no " +
					"AND hpd.sales_details_no = charge_history.sales_details_no " +
			") " +
		"UNION ALL " +
		"SELECT " +
		"    (COALESCE (COUNT (hpid.receivable_ticket), 0)) AS totalTicketCount " +
		"FROM " +
		"    hire_purchase_import hpi " +
		"INNER JOIN " +
		"    hire_purchase_import_details hpid " +
		"ON  hpi.company_cd = hpid.company_cd " +
		"AND hpi.office_cd = hpid.office_cd " +
		"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
		"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
		"    hpi.company_cd = /*companyCd*/ " +
		"AND hpi.office_cd = /*officeCd*/ " +
		"AND date_trunc ('day' ,hpid.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
		"AND date_trunc ('day' ,hpid.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		"AND hpid.receivable_ticket > 0 " +
		") sub "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectTotalMonthTicketCount( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された期間の店舗ごと 売掛金種 送金件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 送金件数
	 */
	@Sql(
		"SELECT " +
		"    SUM (totalRemittanceCount) AS totalRemittanceCount " +
		"FROM " +
		"( " +
		"SELECT " +
		   "(COALESCE(COUNT (hpd.receivable_remittance), 0)) AS totalRemittanceCount " +
		"FROM " +
			"hire_purchase_details hpd " +
		"INNER JOIN " +
				"sales sal " +
			"ON sal.company_cd = hpd.company_cd " +
			"AND sal.office_cd = hpd.office_cd " +
			"AND sal.sal_term_id = hpd.term_id " +
			"AND sal.sales_no = hpd.sales_no " +
			"AND sal.sal_open_date <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
			"hpd.company_cd = /*companyCd*/ " +
			"AND hpd.office_cd = /*officeCd*/ " +
			"AND date_trunc ('day' ,hpd.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
			"AND date_trunc ('day' ,hpd.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
			"AND hpd.receivable_remittance > 0 " +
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
					"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
					"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
			") " +
			//コースチケット解約された場合は対象外にする
			"AND NOT EXISTS( " +
				"SELECT " +
					"* " +
				"FROM " +
					"sales_course_tickets course " +
				"WHERE " +
					"course.company_cd = /*companyCd*/ " +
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
					"charge.company_cd = /*companyCd*/ " +
					"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
					"AND charge_history.company_cd = charge.company_cd " +
					"AND charge_history.sct_office_cd = charge.office_cd " +
					"AND charge_history.sct_term_id = charge.term_id " +
					"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
				"WHERE " +
					"charge_history.company_cd = /*companyCd*/ " +
					"AND hpd.company_cd = charge_history.company_cd " +
					"AND hpd.office_cd = charge_history.office_cd " +
					"AND hpd.term_id = charge_history.term_id " +
					"AND hpd.sales_no = charge_history.sales_no " +
					"AND hpd.sales_details_no = charge_history.sales_details_no " +
			") " +
		"UNION ALL " +
		"SELECT " +
		"    (COALESCE (COUNT (hpid.receivable_remittance), 0)) AS totalRemittanceCount " +
		"FROM " +
		"    hire_purchase_import hpi " +
		"INNER JOIN " +
		"    hire_purchase_import_details hpid " +
		"ON  hpi.company_cd = hpid.company_cd " +
		"AND hpi.office_cd = hpid.office_cd " +
		"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
		"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
		"    hpi.company_cd = /*companyCd*/ " +
		"AND hpi.office_cd = /*officeCd*/ " +
		"AND date_trunc ('day' ,hpid.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
		"AND date_trunc ('day' ,hpid.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		"AND hpid.receivable_remittance > 0 " +
		") sub "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectTotalMonthRemittanceCount( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された期間の店舗ごと 売掛金種 振込件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 振込件数
	 */
	@Sql(
		"SELECT " +
		"    SUM (totalTransferCount) AS totalTransferCount " +
		"FROM " +
		"( " +
		"SELECT " +
		   "(COALESCE(COUNT (hpd.receivable_transfer), 0)) AS totalTransferCount " +
		"FROM " +
			"hire_purchase_details hpd " +
		"INNER JOIN " +
				"sales sal " +
			"ON sal.company_cd = hpd.company_cd " +
			"AND sal.office_cd = hpd.office_cd " +
			"AND sal.sal_term_id = hpd.term_id " +
			"AND sal.sales_no = hpd.sales_no " +
			"AND sal.sal_open_date <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
			"hpd.company_cd = /*companyCd*/ " +
			"AND hpd.office_cd = /*officeCd*/ " +
			"AND date_trunc ('day' ,hpd.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
			"AND date_trunc ('day' ,hpd.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
			"AND hpd.receivable_transfer > 0 " +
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
					"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
					"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
			") " +
			//コースチケット解約された場合は対象外にする
			"AND NOT EXISTS( " +
				"SELECT " +
					"* " +
				"FROM " +
					"sales_course_tickets course " +
				"WHERE " +
					"course.company_cd = /*companyCd*/ " +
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
					"charge.company_cd = /*companyCd*/ " +
					"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
					"AND charge_history.company_cd = charge.company_cd " +
					"AND charge_history.sct_office_cd = charge.office_cd " +
					"AND charge_history.sct_term_id = charge.term_id " +
					"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
				"WHERE " +
					"charge_history.company_cd = /*companyCd*/ " +
					"AND hpd.company_cd = charge_history.company_cd " +
					"AND hpd.office_cd = charge_history.office_cd " +
					"AND hpd.term_id = charge_history.term_id " +
					"AND hpd.sales_no = charge_history.sales_no " +
					"AND hpd.sales_details_no = charge_history.sales_details_no " +
			") " +
		"UNION ALL " +
		"SELECT " +
		"    (COALESCE (COUNT (hpid.receivable_transfer), 0)) AS totalTransferCount " +
		"FROM " +
		"    hire_purchase_import hpi " +
		"INNER JOIN " +
		"    hire_purchase_import_details hpid " +
		"ON  hpi.company_cd = hpid.company_cd " +
		"AND hpi.office_cd = hpid.office_cd " +
		"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
		"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
		"    hpi.company_cd = /*companyCd*/ " +
		"AND hpi.office_cd = /*officeCd*/ " +
		"AND date_trunc ('day' ,hpid.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
		"AND date_trunc ('day' ,hpid.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		"AND hpid.receivable_transfer> 0 " +
		") sub "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectTotalMonthTransferCount( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された期間の店舗ごと 売掛金種 振替件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売掛金種 振替件数
	 */
	@Sql(
		"SELECT " +
		"    SUM (totalChangeCount) AS totalChangeCount " +
		"FROM " +
		"( " +
		"SELECT " +
		   "(COALESCE(COUNT (hpd.receivable_change), 0)) AS totalChangeCount " +
		"FROM " +
			"hire_purchase_details hpd " +
		"INNER JOIN " +
				"sales sal " +
			"ON sal.company_cd = hpd.company_cd " +
			"AND sal.office_cd = hpd.office_cd " +
			"AND sal.sal_term_id = hpd.term_id " +
			"AND sal.sales_no = hpd.sales_no " +
			"AND sal.sal_open_date <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
			"hpd.company_cd = /*companyCd*/ " +
			"AND hpd.office_cd = /*officeCd*/ " +
			"AND date_trunc ('day' ,hpd.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
			"AND date_trunc ('day' ,hpd.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
			"AND hpd.receivable_change > 0 " +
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
					"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
					"AND charge.company_cd IS NULL " +//チャージチケット解約は返品じゃない
			") " +
			//コースチケット解約された場合は対象外にする
			"AND NOT EXISTS( " +
				"SELECT " +
					"* " +
				"FROM " +
					"sales_course_tickets course " +
				"WHERE " +
					"course.company_cd = /*companyCd*/ " +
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
					"charge.company_cd = /*companyCd*/ " +
					"AND COALESCE(charge.cancel_sales_no , 0) > 0 " +
					"AND charge_history.company_cd = charge.company_cd " +
					"AND charge_history.sct_office_cd = charge.office_cd " +
					"AND charge_history.sct_term_id = charge.term_id " +
					"AND charge_history.sales_charge_tickets_no = charge.sales_charge_tickets_no " +
				"WHERE " +
					"charge_history.company_cd = /*companyCd*/ " +
					"AND hpd.company_cd = charge_history.company_cd " +
					"AND hpd.office_cd = charge_history.office_cd " +
					"AND hpd.term_id = charge_history.term_id " +
					"AND hpd.sales_no = charge_history.sales_no " +
					"AND hpd.sales_details_no = charge_history.sales_details_no " +
			") " +
		"UNION ALL " +
		"SELECT " +
		"    (COALESCE (COUNT (hpid.receivable_change), 0)) AS totalChangeCount " +
		"FROM " +
		"    hire_purchase_import hpi " +
		"INNER JOIN " +
		"    hire_purchase_import_details hpid " +
		"ON  hpi.company_cd = hpid.company_cd " +
		"AND hpi.office_cd = hpid.office_cd " +
		"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
		"AND date_trunc ('day', hpi.handsel_date) <= date_trunc ('day', CAST (/*endDate*/ AS timestamp)) " +
		"WHERE " +
		"    hpi.company_cd = /*companyCd*/ " +
		"AND hpi.office_cd = /*officeCd*/ " +
		"AND date_trunc ('day' ,hpid.receivable_date) >= date_trunc ('day' ,CAST (/*startDate*/ AS timestamp)) " +
		"AND date_trunc ('day' ,hpid.receivable_date) <= date_trunc ('day' ,CAST (/*endDate*/ AS timestamp)) " +
		"AND hpid.receivable_change> 0 " +
		") sub "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectTotalMonthChangeCount( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

//### 1.10  チケット利用管理
	/**
	 * 指定された店舗の日別 コースチケット名取得(未利用分が存在する販売済みチケット)
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付(利用日)
	 * @return コースチケット名 他
	 */
	@Sql(
		"SELECT " +
			"DISTINCT " +
			"sct.goods_id AS gds_goods_id, " +
			//商品グループが変更されて同じキーのレコードができることがあるので暫定対応
			"first_value(sct.goods_group) OVER(PARTITION BY sct.goods_id ORDER BY sct.reg_date DESC) AS gds_goods_group, " +
			//商品名が変更されて同じキーのレコードができることがあるので暫定対応
			"first_value(sct.goods_name) OVER(PARTITION BY sct.goods_id ORDER BY sct.reg_date DESC) AS gds_goods_name " +
		"FROM sales_course_tickets sct " +

		"INNER JOIN ( " +
			"SELECT " +
				"company_cd, office_cd, term_id, sales_course_tickets_no " +
			"FROM " +
				"sales_course_tickets_details " +
			"WHERE company_cd = /*companyCd*/ " +
			"GROUP BY company_cd, office_cd, term_id, sales_course_tickets_no " +
		") sctd " +
		"ON sctd.company_cd = /*companyCd*/ " +
		"AND sct.company_cd = sctd.company_cd " +
		"AND sct.office_cd = sctd.office_cd " +
		"AND sct.term_id = sctd.term_id " +
		"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +

		"WHERE sct.company_cd = /*companyCd*/ " +
		"AND sct.delete_flag = false " +		// 削除フラグ
		"AND ( " +
			"sct.limit_date IS NULL " +
			"OR sct.limit_date >= /*date*/ " +	// 利用期限 期限が無期限か当日有効
		") " +
		"AND ( " +
			"EXISTS( " +	//当日以前にPOSで売ったコースチケット
				"SELECT * " +
				"FROM sales sal " +
				"WHERE sal.company_cd = /*companyCd*/ " +	// パーティショニングしてる全テーブルを参照していたので条件追加
				"AND sal.company_cd = sct.company_cd " +
				"AND sal.office_cd = sct.office_cd " +
				"AND sal.sal_term_id = sct.term_id " +
				"AND sal.sales_no = sct.sales_no " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date <= /*date*/ " +	// 売上営業日が 当日以前(コースチケット販売が当日以前)
			") " +
			"OR ( " +	//バックエンドで追加した販売済みコースチケットはreg_dateで判断する
				"sct.term_id = '0' " +
				"AND sct.sales_no = 0 " +
				"AND sct.sales_details_no = 0 " +
				"AND date_trunc('day', sct.reg_date) <= /*date*/ " +
			") " +
		") " +
		"ORDER BY gds_goods_group, gds_goods_id, gds_goods_name "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<GoodsDto> selectCourseTicketsName( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと コースチケット名取得(未利用分が存在する販売済みチケット)
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return コースチケット名 他
	 */
	@Sql(
		"SELECT " +
			"DISTINCT " +
			"sct.goods_id AS gds_goods_id, " +
			//商品グループが変更されて同じキーのレコードができることがあるので暫定対応
			"first_value(sct.goods_group) OVER(PARTITION BY sct.goods_id ORDER BY sct.reg_date DESC) AS gds_goods_group, " +
			//商品名が変更されて同じキーのレコードができることがあるので暫定対応
			"first_value(sct.goods_name) OVER(PARTITION BY sct.goods_id ORDER BY sct.reg_date DESC) AS gds_goods_name " +
		"FROM sales_course_tickets sct " +

		"INNER JOIN sales_course_tickets_details sctd " +
		"ON sctd.company_cd = /*companyCd*/ " +
		"AND sct.company_cd = sctd.company_cd " +
		"AND sct.office_cd = sctd.office_cd " +
		"AND sct.term_id = sctd.term_id " +
		"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +

		"WHERE sct.company_cd = /*companyCd*/ " +
		"AND sct.delete_flag = false " +
		"AND ( " +
			"sct.limit_date IS NULL " +
			"OR sct.limit_date >= /*startDate*/ " +	// 期限が無期限か月初めより後
		") " +
		"AND ( " +
			"EXISTS( " +	//当日以前にPOSで売ったコースチケット
				"SELECT * " +
				"FROM sales sal " +
				"WHERE sal.company_cd = /*companyCd*/ " +	// パーティショニングしてる全テーブルを参照していたので条件追加
				"AND sal.company_cd = sct.company_cd " +
				"AND sal.office_cd = sct.office_cd " +
				"AND sal.sal_term_id = sct.term_id " +
				"AND sal.sales_no = sct.sales_no " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date <= /*endDate*/ " +	// 売上営業日が 月末より前(コースチケット販売が月末より前)
			") " +
			"OR (" +	//バックエンドで追加した販売済みコースチケットはreg_dateで判断する
				"sct.term_id = '0' " +
				"AND sct.sales_no = 0 " +
				"AND sct.sales_details_no = 0 " +
				"AND date_trunc('day', sct.reg_date) <= /*endDate*/ " +
			")" +
		") " +
		"ORDER BY gds_goods_group, gds_goods_id, gds_goods_name"
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<GoodsDto> selectCourseTicketsNameRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された店舗の日別 コースチケット利用件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付(利用日)
	 * @param 商品ID（nullなら対象日の全商品）
	 * @return コースチケット利用件数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa_head_count.head_count) ,0) AS used_count "+
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sctd.goods_id " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +
			"INNER JOIN sales_course_tickets_details sctd " +
				"ON sctd.company_cd = sal.company_cd " +
				"AND sctd.used_office_cd = sal.office_cd " +
				"AND sctd.used_term_id = sal.sal_term_id " +
				"AND sctd.used_sales_no = sal.sales_no " +
				"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
				"AND date_trunc('day' ,sctd.used_date) = date_trunc('day' ,CAST(/*date*/ AS timestamp)) " + 	// 利用日(営業日)
				"/*IF goodsId != null*/AND sctd.goods_id = /*goodsId*/ /*END*/ " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sctd.goods_id " +
		") salkey " +
		"LEFT JOIN ( " +
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE (SUM (sa.sal_head_count) ,0) AS head_count " +
			"FROM " +
				"hmma02103_stask_sales_temp sa " +
			"WHERE " +
					"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_open_date = /*date*/ " +
			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sa_head_count " +
			"ON sa_head_count.company_cd = salkey.company_cd " +
			"AND sa_head_count.office_cd = salkey.office_cd " +
			"AND sa_head_count.sal_term_id = salkey.sal_term_id " +
			"AND sa_head_count.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Long selectCouseUsedCountDays( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );


	/**
	 * 指定された店舗の日別 コースチケット利用件数 取得
	 * （上記、selectCouseUsedCountDays()のテンポラリテーブル未使用版）
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付(利用日)
	 * @param 商品ID（nullなら対象日の全商品）
	 * @return コースチケット利用件数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa_head_count.head_count) ,0) AS used_count "+
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sctd.goods_id " +
			"FROM " +
				"sales sal " +
			"INNER JOIN sales_course_tickets_details sctd " +
				"ON sctd.company_cd = sal.company_cd " +
				"AND sctd.used_office_cd = sal.office_cd " +
				"AND sctd.used_term_id = sal.sal_term_id " +
				"AND sctd.used_sales_no = sal.sales_no " +
				"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
				"AND date_trunc('day' ,sctd.used_date) = date_trunc('day' ,CAST(/*date*/ AS timestamp)) " + 	// 利用日(営業日)
				"/*IF goodsId != null*/AND sctd.goods_id = /*goodsId*/ /*END*/ " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sctd.goods_id " +
		") salkey " +
		"LEFT JOIN ( " +
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE (SUM (sa.sal_head_count) ,0) AS head_count " +
			"FROM " +
				"sales sa " +
			"WHERE " +
					"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_open_date = /*date*/ " +
			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sa_head_count " +
			"ON sa_head_count.company_cd = salkey.company_cd " +
			"AND sa_head_count.office_cd = salkey.office_cd " +
			"AND sa_head_count.sal_term_id = salkey.sal_term_id " +
			"AND sa_head_count.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Long selectCouseUsedCountDaysRealTable( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );


	static final String USE_TICKET_SALES_DETAILS_SQL =
		"from ( " +

		//以下、コースチケット
		"select " +
		"cource_tickect.gds_goods_id as gdsgoodsid, " +
		"cource_tickect.gds_goods_name as gdsgoodsname, " +
		"use_cource.used_count as usedcount, " +
		"use_cource.use_sale_proceeds as usesaleproceeds, " +
		"balance_cource.balance_sale_proceeds as balancesaleproceeds " +

		"from " +

		//コースチケット名
		"(SELECT " +
			"DISTINCT " +
			"sct.goods_id AS gds_goods_id, " +
			//商品グループが変更されて同じキーのレコードができることがあるので暫定対応
			"first_value(sct.goods_group) OVER(PARTITION BY sct.goods_id ORDER BY sct.reg_date DESC) AS gds_goods_group, " +
			//商品名が変更されて同じキーのレコードができることがあるので暫定対応
			"first_value(sct.goods_name) OVER(PARTITION BY sct.goods_id ORDER BY sct.reg_date DESC) AS gds_goods_name " +
		"FROM sales_course_tickets sct " +

		"INNER JOIN ( " +
			"SELECT " +
				"company_cd, office_cd, term_id, sales_course_tickets_no " +
			"FROM " +
				"sales_course_tickets_details " +
			"WHERE company_cd = /*companyCd*/ " +
			"GROUP BY company_cd, office_cd, term_id, sales_course_tickets_no " +
		") sctd " +
		"ON sctd.company_cd = /*companyCd*/ " +
		"AND sct.company_cd = sctd.company_cd " +
		"AND sct.office_cd = sctd.office_cd " +
		"AND sct.term_id = sctd.term_id " +
		"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +

		"WHERE sct.company_cd = /*companyCd*/ " +
		"AND sct.delete_flag = false " +		// 削除フラグ
		"AND ( " +
			"sct.limit_date IS NULL " +
			"OR sct.limit_date >= /*e_date*/ " +	// 利用期限 期限が無期限か当日有効
		") " +
		"AND ( " +
			"EXISTS( " +	//当日以前にPOSで売ったコースチケット
				"SELECT * " +
				"FROM sales sal " +
				"WHERE sal.company_cd = /*companyCd*/ " +	// パーティショニングしてる全テーブルを参照していたので条件追加
				"AND sal.company_cd = sct.company_cd " +
				"AND sal.office_cd = sct.office_cd " +
				"AND sal.sal_term_id = sct.term_id " +
				"AND sal.sales_no = sct.sales_no " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date <= /*e_date*/ " +	// 売上営業日が 当日以前(コースチケット販売が当日以前)
			") " +
			"OR ( " +	//バックエンドで追加した販売済みコースチケットはreg_dateで判断する
				"sct.term_id = '0' " +
				"AND sct.sales_no = 0 " +
				"AND sct.sales_details_no = 0 " +
				"AND date_trunc('day', sct.reg_date) <= /*e_date*/ " +
			") " +
		") " +
		"ORDER BY gds_goods_group, gds_goods_id, gds_goods_name) as cource_tickect " +

		//コースチケット名検索
		"/*IF schUseTicketName != null*/ " +
		"inner join goods as goods_cource " +
		"on (goods_cource.company_cd = /*companyCd*/ and goods_cource.gds_goods_id = cource_tickect.gds_goods_id " +
		"AND (goods_cource.gds_goods_name like '%' || /*schUseTicketName*/ || '%' or goods_cource.gds_goods_name_kana like '%' || /*schUseTicketName*/ || '%')) " +
		"/*END*/ " +

		//コースチケット 利用件数、利用額

		//本日利用されたチケットのみ
		"/*IF useOnlyFlg*/ " +
			"inner join " +
		"-- ELSE " +
			"left outer join " +
		"/*END*/" +

			"(SELECT " +
				"salkey.goods_id, " +
				"COALESCE(SUM(sa_head_count.head_count) ,0) AS used_count, "+
				"SUM(salkey.sale_proceeds) AS use_sale_proceeds "+
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sctd.goods_id, " +

					"COALESCE(SUM(sctd.sale_proceeds), 0) AS sale_proceeds " +
				"FROM " +
					"sales sal " +
				"INNER JOIN sales_course_tickets_details sctd " +
					"ON sctd.company_cd = sal.company_cd " +
					"AND sctd.used_office_cd = sal.office_cd " +
					"AND sctd.used_term_id = sal.sal_term_id " +
					"AND sctd.used_sales_no = sal.sales_no " +
					"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)

					"/*IF s_date == e_date*/ " +
						"AND date_trunc('day' ,sctd.used_date) = date_trunc('day' ,CAST(/*s_date*/ AS timestamp)) " + 	// 利用日(営業日)
					"-- ELSE " +
						"AND date_trunc('day' ,sctd.used_date) between date_trunc('day' ,CAST(/*s_date*/ AS timestamp)) and date_trunc('day' ,CAST(/*e_date*/ AS timestamp)) " + 	// 利用日(営業日)
					"/*END*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く

					"/*IF s_date == e_date*/ " +
						"AND sal.sal_open_date = /*s_date*/ " +
					"-- ELSE " +
						"AND sal.sal_open_date between /*s_date*/ and /*e_date*/ " +
					"/*END*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sctd.goods_id " +
			") salkey " +
			"LEFT JOIN ( " +
				"SELECT " +
					"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
					",COALESCE (SUM (sa.sal_head_count) ,0) AS head_count " +
				"FROM " +
					"sales sa " +
				"WHERE " +
						"sa.company_cd = /*companyCd*/ " +
					"AND sa.office_cd = /*officeCd*/ " +
					"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く

					"/*IF s_date == e_date*/ " +
						"AND sa.sal_open_date = /*s_date*/ " +
					"-- ELSE " +
						"AND sa.sal_open_date between /*s_date*/ and /*e_date*/ " +
					"/*END*/ " +

				"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			") sa_head_count " +
				"ON sa_head_count.company_cd = salkey.company_cd " +
				"AND sa_head_count.office_cd = salkey.office_cd " +
				"AND sa_head_count.sal_term_id = salkey.sal_term_id " +
				"AND sa_head_count.sales_no = salkey.sales_no " +
			"group by salkey.goods_id) as use_cource " +
		"on (use_cource.goods_id = cource_tickect.gds_goods_id) " +

		//コースチケット 未消化残高
		"left outer join " +
			"(SELECT " +
				"sctd.goods_id, " +
				"COALESCE(SUM(sctd.sale_proceeds), 0) AS balance_sale_proceeds " +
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

			"LEFT JOIN sales s2 " +																						// 00-5199 インポートしたコースチケットは販売時の売上がないのでLEFT JOINに変更する。
			"ON sct.company_cd = s2.company_cd " +
			"AND sct.office_cd = s2.office_cd " +
			"AND sct.term_id = s2.sal_term_id " +
			"AND sct.sales_no = s2.sales_no " +
			"AND s2.sal_open_date <= date_trunc('day', CAST(/*e_date*/ AS timestamp)) " +

			"WHERE sctd.company_cd = /*companyCd*/ " +
			"AND sctd.office_cd = /*officeCd*/ " +

			"AND sct.delete_flag = false " +		// 削除フラグ
			"AND ( " +
				"sct.limit_date IS NULL " +
				"OR sct.limit_date >= /*e_date*/ " +	// 利用期限 期限が無期限か当日有効
			") " +

			"AND (sctd.used_kbn = '" + HmConst.USED_KBN_UNUSED + "' " +		// 利用済み区分：0(未利用)
				"OR (sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +
					"AND date_trunc('day', sctd.used_date) > date_trunc('day', CAST(/*e_date*/ AS timestamp)) )) " +	// 利用済み区分：1(利用済み) かつ 利用日が指定日より後
			"and (sct.cancel_date is null or date_trunc('day', sct.cancel_date)  > date_trunc('day', CAST(/*e_date*/ AS timestamp))) " +
			"and (s.sal_returned_open_date is null or date_trunc('day', s.sal_returned_open_date) > date_trunc('day', CAST(/*e_date*/ AS timestamp))) " +
			"AND (NOT sct.delete_flag OR (sct.delete_flag AND date_trunc('day', COALESCE(sct.cancel_date,sct.upd_date)) > date_trunc('day', CAST(/*e_date*/ AS timestamp)))) " +
			"AND COALESCE(s2.sal_open_date, date_trunc('day', sct.reg_date)) <= date_trunc('day', CAST(/*e_date*/ AS timestamp)) " +	// 00-5199 インポートしたコースチケットは販売時の売上がないので契約日（登録日）を条件にする。
			"group by sctd.goods_id) as balance_cource " +
			"on (balance_cource.goods_id = cource_tickect.gds_goods_id) " +

		//ここまで、コースチケット

		"union " +

		//以下、チャージチケット
		"select " +
		"charge_tickect.gds_goods_id as gdsgoodsid, " +
		"charge_tickect.gds_goods_name as gdsgoodsname, " +
		"use_charge.used_count as usedcount, " +
		"use_charge.use_sale_proceeds as usesaleproceeds, " +
		// チャージチケット残高 = 現利用可能金額 - 追加チャージ金額 + 使用金額
		"COALESCE(t_available_price.available_price, 0) - COALESCE(t_charge_price.charge_price, 0) + COALESCE(t_used_price.used_price, 0) as balancesaleproceeds " +

		"from " +

		//チャージチケット名

		"(SELECT " +
			"DISTINCT " +
//			"DISTINCT ON (goods_id) " +
			"goods_id as gds_goods_id, " +
			"first_value(goods_group) OVER(PARTITION BY goods_id ORDER BY reg_date DESC) as gds_goods_group, " +
			"first_value(goods_name) OVER(PARTITION BY goods_id ORDER BY reg_date DESC) as gds_goods_name " +
		"FROM " +
			"sales_charge_tickets " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
//				"AND office_cd = /*officeCd*/ " +
			"AND (limit_date IS NULL OR limit_date >= /*e_date*/) " +		// 利用期限 期限が無期限か指定日以降
//		"GROUP BY goods_id, goods_group, goods_name " +
		"ORDER BY gds_goods_group, gds_goods_id, gds_goods_name) as charge_tickect " +

		//チャージチケット名検索
		"/*IF schUseTicketName != null*/ " +
		"inner join goods as goods_charge " +
		"on (goods_charge.company_cd = /*companyCd*/ and goods_charge.gds_goods_id = charge_tickect.gds_goods_id " +
		"AND (goods_charge.gds_goods_name like '%' || /*schUseTicketName*/ || '%' or goods_charge.gds_goods_name_kana like '%' || /*schUseTicketName*/ || '%')) " +
		"/*END*/ " +

		//チャージチケット 利用件数、利用額

		//本日利用されたチケットのみ
		"/*IF useOnlyFlg*/ " +
			"inner join " +
		"-- ELSE " +
			"left outer join " +
		"/*END*/" +

			"(SELECT " +
				"salkey.goods_id, " +
				"COALESCE(SUM(sa_head_count.head_count) ,0) AS used_count, " +
				"SUM(salkey.used_price) AS use_sale_proceeds "+
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, used.goods_id, " +
				"COALESCE(SUM(used.used_price),0) AS used_price " +

				"FROM " +
					"sales sal " +
				"INNER JOIN sales_charge_tickets_used_history used " +
					"ON used.company_cd = sal.company_cd " +
					"AND used.office_cd = sal.office_cd " +
					"AND used.term_id = sal.sal_term_id " +
					"AND used.sales_no = sal.sales_no " +
					"AND used.returned_flg = false " +
					"AND used.processed_flg = true " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く

					"/*IF s_date == e_date*/ " +
						"AND sal.sal_open_date = /*s_date*/ " +		// 売上営業日
					"-- ELSE " +
						"AND sal.sal_open_date between /*s_date*/ and /*e_date*/ " +		// 売上営業日
					"/*END*/ " +
					"AND NOT (sal.sales_tickets_kbn IN (1,3) AND sal.sal_use_charge = 0) " + //チャージチケットの解約、切替は除く

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, used.goods_id " +
			") salkey " +
			"LEFT JOIN " +
			"( " +
				"SELECT " +
					"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
					",COALESCE (SUM (sa.sal_head_count) ,0) AS head_count " +
				"FROM " +
					"sales sa " +
				"WHERE " +
					"sa.company_cd = /*companyCd*/ " +
					"AND sa.office_cd = /*officeCd*/ " +
					"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く

					"/*IF s_date == e_date*/ " +
						"AND sa.sal_open_date = /*s_date*/ " +	// 売上営業日
					"-- ELSE " +
						"AND sa.sal_open_date between /*s_date*/ and /*e_date*/ " +	// 売上営業日
					"/*END*/ " +

				"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			") sa_head_count " +
				"ON sa_head_count.company_cd = salkey.company_cd " +
				"AND sa_head_count.office_cd = salkey.office_cd " +
				"AND sa_head_count.sal_term_id = salkey.sal_term_id " +
				"AND sa_head_count.sales_no = salkey.sales_no " +
			"group by salkey.goods_id) as use_charge " +
		"on (use_charge.goods_id = charge_tickect.gds_goods_id) " +


		//チャージチケット 以下３つのjoin 未消化残高で使用

		"left outer join " +
			// 現利用可能金額 = 利用可能金額累計 - 利用済み金額累計
			"(SELECT " +
				"sct.goods_id, " +
				"COALESCE(SUM(sct.total_available_price),0) - COALESCE(SUM(sct.total_used_price),0) AS available_price " +
			"FROM " +
				"sales_charge_tickets sct " +
			"WHERE " +
				"sct.company_cd = /*companyCd*/ " +
				"AND sct.office_cd = /*officeCd*/ " +

				"AND (limit_date IS NULL OR limit_date >= /*e_date*/) " +		// 利用期限 期限が無期限か指定日以降

				//削除フラグのみを見ると過去からも消えてしまうので解約日(nullのときは更新日時)が対象日付より後は含める。
				"AND (NOT sct.delete_flag " +
					"OR (sct.delete_flag AND date_trunc('day',COALESCE(sct.cancel_date,COALESCE(sct.delete_date,sct.upd_date))) > date_trunc('day' ,CAST(/*e_date*/ AS timestamp)))) " +
			"group by sct.goods_id) as t_available_price " +
		"on (t_available_price.goods_id = charge_tickect.gds_goods_id) " +


		"left outer join " +
			// 追加チャージ金額 = 月末日付以降の利用可能金額 合計値
			"(SELECT " +
				"scth.goods_id, " +
				"COALESCE(SUM(scth.available_price),0) AS charge_price " +
			"FROM " +
				"sales_charge_tickets_history scth " +
			"WHERE " +
				"scth.company_cd = /*companyCd*/ " +
				"AND scth.office_cd = /*officeCd*/ " +
				"AND date_trunc('day' ,scth.charge_date) > date_trunc('day' ,CAST(/*e_date*/ AS timestamp)) " +
				"AND scth.processed_flg = true " +
				"AND EXISTS( " +
					"SELECT " +
						"1 " +
					"FROM " +
						"sales_charge_tickets sct2 "+
					"WHERE " +
						"scth.company_cd = sct2.company_cd " +
						"AND scth.office_cd = sct2.office_cd " +
						"AND scth.sales_charge_tickets_no = sct2.sales_charge_tickets_no " +

						"AND (limit_date IS NULL OR limit_date >= /*e_date*/) " +		// 利用期限 期限が無期限か指定日以降

						//削除フラグのみを見ると過去からも消えてしまうので解約日(nullのときは更新日時)が対象日付より後は含める。
						"AND (NOT sct2.delete_flag " +
							"OR (sct2.delete_flag AND date_trunc('day',COALESCE(sct2.cancel_date,COALESCE(sct2.delete_date,sct2.upd_date))) > date_trunc('day' ,CAST(/*e_date*/ AS timestamp)))) " +
				") " +
			"group by scth.goods_id) as t_charge_price " +
		"on (t_charge_price.goods_id = charge_tickect.gds_goods_id) " +

		"left outer join " +
			// 使用金額 = 月末日付以降の利用済み金額 合計値
			"(SELECT " +
				"sctuh.goods_id, " +
				"COALESCE(SUM(sctuh.used_price),0) AS used_price " +
			"FROM " +
				"sales_charge_tickets_used_history sctuh " +
			"INNER JOIN " +
					"sales	sal " +
				"ON sal.company_cd = sctuh.company_cd " +
				"AND sal.office_cd = sctuh.office_cd " +
				"AND sal.sal_term_id = sctuh.term_id " +
				"AND sal.sales_no = sctuh.sales_no " +
				"AND date_trunc('day' ,sal.sal_open_date) > date_trunc('day' ,CAST(/*e_date*/ AS timestamp)) " +
			"WHERE " +
				"sctuh.company_cd = /*companyCd*/ " +
				"AND sctuh.office_cd = /*officeCd*/ " +
				"AND sctuh.processed_flg = true " +
				"AND EXISTS( " +
					"SELECT " +
						"1 " +
					"FROM " +
						"sales_charge_tickets sct3 " +
					"WHERE " +
						"sctuh.company_cd = sct3.company_cd " +
						"AND sctuh.office_cd = sct3.office_cd " +
						"AND sctuh.sales_charge_tickets_no = sct3.sales_charge_tickets_no " +

						"AND (limit_date IS NULL OR limit_date >= /*e_date*/) " +		// 利用期限 期限が無期限か指定日以降

						//削除フラグのみを見ると過去からも消えてしまうので解約日(nullのときは更新日時)が対象日付より後は含める。
						"AND (NOT sct3.delete_flag " +
							"OR (sct3.delete_flag AND date_trunc('day',COALESCE(sct3.cancel_date, COALESCE(sct3.delete_date,sct3.upd_date))) > date_trunc('day',CAST(/*e_date*/ AS timestamp)))) " +
				") " +
			"group by sctuh.goods_id) as t_used_price " +
		"on (t_used_price.goods_id = charge_tickect.gds_goods_id) " +

		") as use_tickect ";

	/**
	 * 指定された店舗の日別 コースチケット利用 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付(利用日)
	 * @param 商品ID（nullなら対象日の全商品）
	 * @return コースチケット利用件数
	 */
	@Sql(

		"select " +
		"gdsgoodsid, " +
		"gdsgoodsname, " +
		"CAST(COALESCE(usedcount, 0) as integer) as usedcount, " +
		"CAST(COALESCE(usesaleproceeds, 0) as integer) as usesaleproceeds, " +
		"CAST(COALESCE(balancesaleproceeds, 0) as integer) as balancesaleproceeds " +

		USE_TICKET_SALES_DETAILS_SQL +

		//チケット名ソート
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_ASC*/ORDER BY 2 ASC, 1/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_DESC*/ORDER BY 2 DESC, 1/*END*/ " +
		//本日利用件数ソート
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_VISIT_COUNT_ASC*/ORDER BY 3 ASC, 1/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_VISIT_COUNT_DESC*/ORDER BY 3 DESC, 1/*END*/ " +
		//本日利用額ソート
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_USED_AVAILABLE_PRICE_ASC*/ORDER BY 4 ASC, 1/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_USED_AVAILABLE_PRICE_DESC*/ORDER BY 4 DESC, 1/*END*/ " +
		//未消化残高ソート
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RESTCNT_ASC*/ORDER BY 5 ASC, 1/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RESTCNT_DESC*/ORDER BY 5 DESC, 1/*END*/ " +

		"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "

	)
	@Arguments( { "companyCd", "officeCd", "s_date", "e_date", "schUseTicketName", "useOnlyFlg", "sortType", "dispCntFrom", "dispCnt" })
	public List<Map<String, Object>> selectTicketUsedSalesDetailsDtoList( Integer companyCd, Integer officeCd, Timestamp s_date, Timestamp e_date, String schUseTicketName, boolean useOnlyFlg, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 指定された店舗の日別 コースチケット利用 件数
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付(利用日)（開始）
	 * @param 対象日付(利用日)（終了）
	 * @param 商品ID（nullなら対象日の全商品）
	 * @return コースチケット利用件数
	 */
	@Sql(

		"select count(1) " +

		USE_TICKET_SALES_DETAILS_SQL

	)
	@Arguments( { "companyCd", "officeCd", "s_date", "e_date", "schUseTicketName", "useOnlyFlg" })
	public int selectCntTicketUsedSalesDetailsDtoList( Integer companyCd, Integer officeCd, Timestamp s_date, Timestamp e_date, String schUseTicketName, boolean useOnlyFlg);

	/**
	 * 指定された期間の店舗ごと コースチケット利用件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID（nullなら対象日の全商品）
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return コースチケット利用件数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa_head_count.head_count) ,0) AS used_count "+
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sctd.goods_id " +
			"FROM " +
				"sales sal " +
			"INNER JOIN sales_course_tickets_details sctd " +
				"ON sctd.company_cd = sal.company_cd " +
				"AND sctd.used_office_cd = sal.office_cd " +
				"AND sctd.used_term_id = sal.sal_term_id " +
				"AND sctd.used_sales_no = sal.sales_no " +
				"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
				"AND date_trunc('day', sctd.used_date) >= date_trunc('day', CAST(/*startDate*/ AS timestamp)) " +	// 月始め以降
				"AND date_trunc('day', sctd.used_date) <= date_trunc('day', CAST(/*endDate*/ AS timestamp)) " +		// 月末まで
				"/*IF goodsId != null*/AND sctd.goods_id = /*goodsId*/ /*END*/ " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sctd.goods_id " +
		") salkey " +
		"LEFT JOIN ( " +
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE (SUM (sa.sal_head_count) ,0) AS head_count " +
			"FROM " +
				"sales sa " +
			"WHERE " +
					"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_open_date >= /*startDate*/ " +
				"AND sa.sal_open_date <= /*endDate*/ " +
			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sa_head_count " +
			"ON sa_head_count.company_cd = salkey.company_cd " +
			"AND sa_head_count.office_cd = salkey.office_cd " +
			"AND sa_head_count.sal_term_id = salkey.sal_term_id " +
			"AND sa_head_count.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "goodsId", "startDate", "endDate" })
	public Long selectCouseUsedCountRange( Integer companyCd, Integer officeCd, String goodsId, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 コースチケット利用額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付(利用日)
	 * @param 商品ID（nullなら対象日の全商品）
	 * @return コースチケット利用額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sctd.sale_proceeds), 0) AS sale_proceeds " +
		"FROM " +
			"sales_course_tickets_details sctd " +
		"INNER JOIN sales sal " +
			"ON sal.company_cd = /*companyCd*/ " +
			"AND sal.company_cd = sctd.company_cd " +
			"AND sal.office_cd = sctd.used_office_cd " +
			"AND sal.sal_term_id = sctd.used_term_id " +
			"AND sal.sales_no = sctd.used_sales_no " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
		"WHERE " +
			"sctd.company_cd = /*companyCd*/ " +
//			"AND sctd.office_cd = /*officeCd*/ " +
			"AND sctd.used_office_cd = /*officeCd*/ " +
			"/*IF goodsId != null*/AND sctd.goods_id = /*goodsId*/ /*END*/ " +
			"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
//			"AND sctd.used_date = /*date*/ "	// 利用日
			"AND date_trunc('day', sctd.used_date) = date_trunc('day', CAST(/*date*/ AS timestamp)) "	// 利用日(営業日)
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Long selectCouseUsedSalesDays( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );

	/**
	 * 指定された店舗の日別 商品グループごとコースチケット利用額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付(利用日)
	 * @param 商品グループ
	 * @return コースチケット利用額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sctd.sale_proceeds), 0) AS sale_proceeds " +
		"FROM " +
			"sales_course_tickets_details sctd " +

		"INNER JOIN sales_course_tickets sct " +
    		"ON sct.company_cd = sctd.company_cd " +
    		"AND sct.office_cd = sctd.office_cd " +
    		"AND sct.term_id = sctd.term_id " +
    		"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +

		"INNER JOIN sales sal " +
			"ON sal.company_cd = sctd.company_cd " +
			"AND sal.office_cd = sctd.used_office_cd " +
			"AND sal.sal_term_id = sctd.used_term_id " +
			"AND sal.sales_no = sctd.used_sales_no " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
		"WHERE " +
			"sctd.company_cd = /*companyCd*/ " +
			"AND sctd.used_office_cd = /*officeCd*/ " +
			"AND sct.goods_group = /*goodsGroup*/ " +
			"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
			"AND date_trunc('day', sctd.used_date) = date_trunc('day', CAST(/*date*/ AS timestamp)) "	// 利用日(営業日)
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsGroup" })
	public Long selectCouseUsedSalesDaysByGoodsGroup( Integer companyCd, Integer officeCd, Timestamp date, String goodsGroup );


	/**
	 * 指定された期間の店舗ごと コースチケット利用額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID（nullなら対象日の全商品）
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return コースチケット利用額
	 */
	@Sql(
		"SELECT " +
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
		"WHERE " +
			"sctd.company_cd = /*companyCd*/ " +
			"AND sctd.used_office_cd = /*officeCd*/ " +
			"/*IF goodsId != null*/AND sctd.goods_id = /*goodsId*/ /*END*/ " +
			"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
			"AND date_trunc('day', sctd.used_date) >= date_trunc('day', CAST(/*startDate*/ AS timestamp)) " +	// 月初め以降
			"AND date_trunc('day', sctd.used_date) <= date_trunc('day', CAST(/*endDate*/ AS timestamp)) "		// 月末まで
	)
	@Arguments( { "companyCd", "officeCd", "goodsId", "startDate", "endDate" })
	public Long selectCouseUsedSalesRange( Integer companyCd, Integer officeCd, String goodsId, Timestamp startDate, Timestamp endDate );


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

		"LEFT JOIN sales s2 " +																							// 00-5199 インポートしたコースチケットは販売時の売上がないのでLEFT JOINに変更する。
		"ON sct.company_cd = s2.company_cd " +
		"AND sct.office_cd = s2.office_cd " +
		"AND sct.term_id = s2.sal_term_id " +
		"AND sct.sales_no = s2.sales_no " +
		"AND s2.sal_open_date <= date_trunc('day', CAST(/*date*/ AS timestamp)) " +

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
		"AND COALESCE(s2.sal_open_date, date_trunc('day', sct.reg_date)) <= date_trunc('day', CAST(/*date*/ AS timestamp)) "	// 00-5199 インポートしたコースチケットは販売時の売上がないので契約日（登録日）を条件にする。
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Long selectCouseRemainingDays( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );


	/**
	 * 指定された店舗の日別 チャージチケット名取得(利用期限が残っているチケット)
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付(利用日)
	 * @return チャージチケット名 他
	 */
	@Sql(
		"SELECT " +
			"DISTINCT " +
//			"DISTINCT ON (goods_id) " +
			"goods_id as gds_goods_id, " +
			"first_value(goods_group) OVER(PARTITION BY goods_id ORDER BY reg_date DESC) as gds_goods_group, " +
			"first_value(goods_name) OVER(PARTITION BY goods_id ORDER BY reg_date DESC) as gds_goods_name " +
		"FROM " +
			"sales_charge_tickets " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
//				"AND office_cd = /*officeCd*/ " +
			"AND (limit_date IS NULL OR limit_date >= /*date*/) " +		// 利用期限 期限が無期限か指定日以降
//		"GROUP BY goods_id, goods_group, goods_name " +
		"ORDER BY gds_goods_group, gds_goods_id, gds_goods_name "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<GoodsDto> selectChargeTicketsName( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと チャージチケット名 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チャージチケット名 他
	 */
	@Sql(
		"SELECT " +
			"DISTINCT " +
//			"DISTINCT ON (goods_id) " +
			"sct.goods_id as gds_goods_id, " +
			"first_value(sct.goods_group) OVER(PARTITION BY goods_id ORDER BY reg_date DESC) as gds_goods_group, " +
			"first_value(sct.goods_name) OVER(PARTITION BY goods_id ORDER BY reg_date DESC) as gds_goods_name " +
		"FROM " +
			"sales_charge_tickets sct " +
		"WHERE " +
			"sct.company_cd = /*companyCd*/ " +
			"AND (sct.limit_date IS NULL OR sct.limit_date >= /*startDate*/) " +	// 利用期限 無期限か 月始めに有効
//		"GROUP BY sct.goods_id, sct.goods_group, sct.goods_name " +
		"ORDER BY gds_goods_group, gds_goods_id, gds_goods_name "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<GoodsDto> selectChargeTicketsNameRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 チャージチケット利用件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付(利用日)
	 * @param 商品ID（nullなら対象日の全商品）
	 * @return チャージチケット利用件数
	 */
	@Sql(
			"SELECT " +
				"COALESCE(SUM(sa_head_count.head_count) ,0) AS used_count " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, used.goods_id " +
				"FROM " +
					"sales sal " +
				"INNER JOIN sales_charge_tickets_used_history used " +
					"ON used.company_cd = sal.company_cd " +
					"AND used.office_cd = sal.office_cd " +
					"AND used.term_id = sal.sal_term_id " +
					"AND used.sales_no = sal.sales_no " +
					"AND used.returned_flg = false " +
					"/*IF goodsId != null*/AND used.goods_id = /*goodsId*/ /*END*/ " +
					"AND used.processed_flg = true " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +		// 売上営業日
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, used.goods_id " +
			") salkey " +
			"LEFT JOIN " +
			"( " +
				"SELECT " +
					"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
					",COALESCE (SUM (sa.sal_head_count) ,0) AS head_count " +
				"FROM " +
					"sales sa " +
				"WHERE " +
					"sa.company_cd = /*companyCd*/ " +
					"AND sa.office_cd = /*officeCd*/ " +
					"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sa.sal_open_date = /*date*/ " +	// 売上営業日
				"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			") sa_head_count " +
				"ON sa_head_count.company_cd = salkey.company_cd " +
				"AND sa_head_count.office_cd = salkey.office_cd " +
				"AND sa_head_count.sal_term_id = salkey.sal_term_id " +
				"AND sa_head_count.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Long selectChargeUsedCountDays( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );


	/**
	 * 指定された期間の店舗ごと チャージチケット利用件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID（nullなら対象日の全商品）
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チャージチケット利用件数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa_head_count.head_count) ,0) AS used_count " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, used.goods_id " +
			"FROM " +
				"sales sal " +
			"INNER JOIN sales_charge_tickets_used_history used " +
				"ON used.company_cd = sal.company_cd " +
				"AND used.office_cd = sal.office_cd " +
				"AND used.term_id = sal.sal_term_id " +
				"AND used.sales_no = sal.sales_no " +
				"AND used.returned_flg = false " +
				"/*IF goodsId != null*/AND used.goods_id = /*goodsId*/ /*END*/ " +
				"AND used.processed_flg = true " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date >= /*startDate*/ " +		// 月始め以降
				"AND sal.sal_open_date <= /*endDate*/ " +		// 月末まで
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, used.goods_id " +
		") salkey " +
		"LEFT JOIN " +
		"( " +
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE (SUM (sa.sal_head_count) ,0) AS head_count " +
			"FROM " +
				"sales sa " +
			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_open_date >= /*startDate*/ " +		// 月始め以降
				"AND sa.sal_open_date <= /*endDate*/ " +		// 月末まで
			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sa_head_count " +
			"ON sa_head_count.company_cd = salkey.company_cd " +
			"AND sa_head_count.office_cd = salkey.office_cd " +
			"AND sa_head_count.sal_term_id = salkey.sal_term_id " +
			"AND sa_head_count.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "goodsId", "startDate", "endDate" })
	public Long selectChargeUsedCountRange( Integer companyCd, Integer officeCd, String goodsId, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 チャージチケット利用額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付(利用日)
	 * @param 商品ID（nullなら対象日の全商品）
	 * @return チャージチケット利用額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sctuh.used_price),0) AS used_price " +
		"FROM " +
			"sales sal " +
		"INNER JOIN sales_charge_tickets_used_history sctuh " +
			"ON sctuh.company_cd = sal.company_cd " +
			"AND sctuh.office_cd = sal.office_cd " +
			"AND sctuh.term_id = sal.sal_term_id " +
			"AND sctuh.sales_no = sal.sales_no " +
			"AND sctuh.returned_flg  = false " +
			"/*IF goodsId != null*/AND sctuh.goods_id = /*goodsId*/ /*END*/ " +
			"AND sctuh.processed_flg = true " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ "	+	// 売上営業日
			"AND NOT (sal.sales_tickets_kbn IN (1,3) AND sal.sal_use_charge = 0) "  //チャージチケットの解約、切替は除く
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Long selectChargeUsedSalesDays( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );


	/**
	 * 指定された期間の店舗ごと チャージチケット利用額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID（nullなら対象日の全商品）
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チャージチケット利用額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sctuh.used_price) ,0) AS used_price " +
		"FROM " +
			"sales sal " +
		"INNER JOIN  " +
				"sales_charge_tickets_used_history sctuh " +
			"ON sctuh.company_cd = sal.company_cd " +
			"AND sctuh.office_cd = sal.office_cd " +
			"AND sctuh.term_id = sal.sal_term_id " +
			"AND sctuh.sales_no = sal.sales_no " +
			"AND sctuh.returned_flg = false " +
			"/*IF goodsId != null*/AND sctuh.goods_id = /*goodsId*/ /*END*/ " +
			"AND sctuh.processed_flg = true " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +		// 月始め以降
			"AND sal.sal_open_date <= /*endDate*/ "	+		// 月末まで
			"AND NOT (sal.sales_tickets_kbn IN (1,3) AND sal.sal_use_charge = 0) "  //チャージチケットの解約、切替は除く
	)
	@Arguments( { "companyCd", "officeCd", "goodsId", "startDate", "endDate" })
	public Long selectChargeUsedSalesRange( Integer companyCd, Integer officeCd, String goodsId, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 チャージチケット残高 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付(利用日)
	 * @param 商品ID（nullなら対象日の全商品）
	 * @return チャージチケット残高
	 */
	@Sql(
		// チャージチケット残高 = 現利用可能金額 - 追加チャージ金額 + 使用金額
		"SELECT " +
		"( " +
			// 現利用可能金額 = 利用可能金額累計 - 利用済み金額累計
			"SELECT " +
				"COALESCE(SUM(sct.total_available_price),0) - COALESCE(SUM(sct.total_used_price),0) AS available_price " +
			"FROM " +
				"sales_charge_tickets sct " +
			"WHERE " +
				"sct.company_cd = /*companyCd*/ " +
				"AND sct.office_cd = /*officeCd*/ " +
				"/*IF goodsId != null*/AND sct.goods_id = /*goodsId*/ /*END*/ " +

				"AND (limit_date IS NULL OR limit_date >= /*date*/) " +		// 利用期限 期限が無期限か指定日以降

				//削除フラグのみを見ると過去からも消えてしまうので解約日(nullのときは更新日時)が対象日付より後は含める。
				"AND (NOT sct.delete_flag " +
					"OR (sct.delete_flag AND date_trunc('day',COALESCE(sct.cancel_date,COALESCE(sct.delete_date,sct.upd_date))) > date_trunc('day' ,CAST(/*date*/ AS timestamp)))) " +
		") - ( " +
			// 追加チャージ金額 = 月末日付以降の利用可能金額 合計値
			"SELECT " +
				"COALESCE(SUM(scth.available_price),0) AS charge_price " +
			"FROM " +
				"sales_charge_tickets_history scth " +
			"WHERE " +
				"scth.company_cd = /*companyCd*/ " +
				"AND scth.office_cd = /*officeCd*/ " +
				"/*IF goodsId != null*/AND scth.goods_id = /*goodsId*/ /*END*/ " +
				"AND date_trunc('day' ,scth.charge_date) > date_trunc('day' ,CAST(/*date*/ AS timestamp)) " +
				"AND scth.processed_flg = true " +
				"AND EXISTS( " +
					"SELECT " +
						"1 " +
					"FROM " +
						"sales_charge_tickets sct2 "+
					"WHERE " +
						"scth.company_cd = sct2.company_cd " +
						"AND scth.office_cd = sct2.office_cd " +
						"AND scth.sales_charge_tickets_no = sct2.sales_charge_tickets_no " +

						"AND (limit_date IS NULL OR limit_date >= /*date*/) " +		// 利用期限 期限が無期限か指定日以降

						//削除フラグのみを見ると過去からも消えてしまうので解約日(nullのときは更新日時)が対象日付より後は含める。
						"AND (NOT sct2.delete_flag " +
							"OR (sct2.delete_flag AND date_trunc('day',COALESCE(sct2.cancel_date,COALESCE(sct2.delete_date,sct2.upd_date))) > date_trunc('day' ,CAST(/*date*/ AS timestamp)))) " +
				") " +
		") + ( " +
			// 使用金額 = 月末日付以降の利用済み金額 合計値
			"SELECT " +
				"COALESCE(SUM(sctuh.used_price),0) AS used_price " +
			"FROM " +
				"sales_charge_tickets_used_history sctuh " +
			"INNER JOIN " +
					"sales	sal " +
				"ON sal.company_cd = sctuh.company_cd " +
				"AND sal.office_cd = sctuh.office_cd " +
				"AND sal.sal_term_id = sctuh.term_id " +
				"AND sal.sales_no = sctuh.sales_no " +
				"AND date_trunc('day' ,sal.sal_open_date) > date_trunc('day' ,CAST(/*date*/ AS timestamp)) " +
			"WHERE " +
				"sctuh.company_cd = /*companyCd*/ " +
				"AND sctuh.office_cd = /*officeCd*/ " +
				"/*IF goodsId != null*/AND sctuh.goods_id = /*goodsId*/ /*END*/ " +
				"AND sctuh.processed_flg = true " +
				"AND EXISTS( " +
					"SELECT " +
						"1 " +
					"FROM " +
						"sales_charge_tickets sct3 " +
					"WHERE " +
						"sctuh.company_cd = sct3.company_cd " +
						"AND sctuh.office_cd = sct3.office_cd " +
						"AND sctuh.sales_charge_tickets_no = sct3.sales_charge_tickets_no " +

						"AND (limit_date IS NULL OR limit_date >= /*date*/) " +		// 利用期限 期限が無期限か指定日以降

						//削除フラグのみを見ると過去からも消えてしまうので解約日(nullのときは更新日時)が対象日付より後は含める。
						"AND (NOT sct3.delete_flag " +
							"OR (sct3.delete_flag AND date_trunc('day',COALESCE(sct3.cancel_date, COALESCE(sct3.delete_date,sct3.upd_date))) > date_trunc('day',CAST(/*date*/ AS timestamp)))) " +
				") " +
		") AS total_available_price "
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Long selectChargeRemainingDays( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );



//### 1.11  期限切れチケット管理
	/**
	 * 指定された店舗の日別 期限切れコースチケット名取得(未利用分が存在する販売済みチケット)
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 期限切れコースチケット名 他
	 */
	@Sql(
		"SELECT " +
			"gds.gds_goods_group AS gds_goods_group" +
			", gds.gds_goods_id AS gds_goods_id" +
			", gds.gds_goods_name_kana AS gds_goods_name_kana" +
			", gds.gds_goods_name AS gds_goods_name " +
		"FROM " +
		"( " +
			"SELECT " +
				"sct.company_cd, sct.goods_id " +
			"FROM " +
			"( " +
				"SELECT " +
					"company_cd, office_cd, term_id, sales_course_tickets_no " +
				"FROM " +
					"sales_course_tickets_details " +
				"WHERE " +
					"used_kbn = '" + HmConst.USED_KBN_UNUSED + "' " +		// 利用済み区分：0(未利用)
					"AND company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
				"GROUP BY company_cd, office_cd, term_id, sales_course_tickets_no " +
			") sctd " +
			"INNER JOIN sales_course_tickets sct " +
				"ON sct.company_cd = sctd.company_cd " +
				"AND sct.office_cd = sctd.office_cd " +
				"AND sct.term_id = sctd.term_id " +
				"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +
				"AND date_trunc('day', sct.limit_date) >= CAST(/*date*/ AS timestamp) - CAST('1 days' AS INTERVAL) " +	// 利用期限 前日有効
				"AND sct.delete_flag = false " +		// 削除フラグ
			"GROUP BY sct.company_cd, sct.goods_id " +
		") ticket " +
		"INNER JOIN goods_of_period gds " +
			"ON gds.company_cd = ticket.company_cd " +
			"AND gds.gds_goods_id = ticket.goods_id " +
			"AND gds.op_start_date <= CAST(/*date*/ AS timestamp) - CAST('1 days' AS INTERVAL) " +		// 売上日時 が 期間化開始日時 より後
			"AND gds.op_end_date > CAST(/*date*/ AS timestamp) - CAST('1 days' AS INTERVAL) " +		// 売上日時 が 期間化終了日時 より前
		"ORDER BY gds.gds_goods_name_kana, gds.gds_goods_group, gds.gds_goods_id, gds.gds_goods_name "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<GoodsDto> selectCourseTimeLimitName( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと 期限切れコースチケット名(未利用分が存在する販売済みチケット) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 期限切れコースチケット名 他
	 */
	@Sql(
		"SELECT " +
			"gds.gds_goods_group AS gds_goods_group " +
			",gds.gds_goods_id AS gds_goods_id " +
			",gds.gds_goods_name_kana AS gds_goods_name_kana " +
			",gds.gds_goods_name AS gds_goods_name " +
		"FROM " +
		"( " +
			"SELECT " +
				"sct.company_cd AS company_cd " +
				",sct.goods_id AS goods_id " +
				",MAX(gds.op_start_date) AS op_start_date " +
			"FROM " +
			"( " +
				"SELECT " +
					"company_cd, office_cd, term_id, sales_course_tickets_no " +
				"FROM " +
					"sales_course_tickets_details " +
				"WHERE " +
					"used_kbn = '" + HmConst.USED_KBN_UNUSED + "' " +		// 利用済み区分：0(未利用)
					"AND company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
				"GROUP BY company_cd, office_cd, term_id, sales_course_tickets_no " +
			") sctd " +
			"INNER JOIN " +
					"sales_course_tickets sct " +
				"ON sct.company_cd = sctd.company_cd " +
				"AND sct.office_cd = sctd.office_cd " +
				"AND sct.term_id = sctd.term_id " +
				"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +
				// 期限切れが月始め前日以降のチケット
				"AND date_trunc('day' ,sct.limit_date) >= CAST(/*startDate*/ AS timestamp) - CAST('1 days' AS INTERVAL) " +
				"AND sct.delete_flag = false " +
			"INNER JOIN " +
					"goods_of_period gds " +
				"ON gds.company_cd = sctd.company_cd " +
				"AND gds.gds_goods_id = sct.goods_id " +
				"AND gds.op_start_date <= /*endDate*/ " +		// 月末より前の日付
				"AND gds.op_end_date > /*startDate*/ " +		// 月始めより後の日付
			"GROUP BY sct.company_cd , sct.goods_id " +
		") ticket " +
		"INNER JOIN " +
				"goods_of_period gds " +
			"ON	gds.company_cd = ticket.company_cd " +
			"AND gds.gds_goods_id = ticket.goods_id " +
			"AND gds.op_start_date = ticket.op_start_date " +
		"ORDER BY gds.gds_goods_name_kana, gds.gds_goods_group, gds.gds_goods_id, gds.gds_goods_name "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<GoodsDto> selectCourseTimeLimitNameRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された店舗の日別 コースチケット期限切れ件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return コースチケット期限切れ件数
	 */
	@Sql(
		"SELECT " +
			"COUNT(1) AS timeLimitCount " +
		"FROM " +
		"( " +
			"SELECT " +
				"sct.company_cd, sct.office_cd, sct.sales_course_tickets_no " +
			"FROM " +
				"sales_course_tickets sct " +
			"INNER JOIN sales_course_tickets_details sctd " +
				"ON sctd.company_cd = sct.company_cd " +
				"AND sctd.office_cd = sct.office_cd " +
				"AND sctd.term_id = sct.term_id " +
				"AND sctd.sales_course_tickets_no = sct.sales_course_tickets_no " +
				"AND sctd.goods_id = /*goodsId*/ " +
				"AND sctd.used_kbn = '" + HmConst.USED_KBN_UNUSED + "' " +		// 利用済み区分：0(未利用)
			"WHERE " +
				"sct.company_cd = /*companyCd*/ " +
				"AND sct.office_cd = /*officeCd*/ " +
				"AND date_trunc('day', sct.limit_date) = CAST(/*date*/ AS timestamp) - CAST('1 days' AS INTERVAL) " +		// 利用期限 前日期限切れ
				"AND sct.delete_flag = false " +		// 削除フラグ
			"GROUP BY sct.company_cd, sct.office_cd, sct.sales_course_tickets_no " +
		") limit_ticket "
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Long selectCouseTimeLimitCountDays( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );


	/**
	 * 指定された期間の店舗ごと コースチケット期限切れ件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return コースチケット期限切れ件数
	 */
	@Sql(
		"SELECT " +
			"COUNT (1) AS timeLimitCount " +
		"FROM " +
		"( " +
			"SELECT " +
				"sct.company_cd, sct.office_cd, sct.sales_course_tickets_no " +
			"FROM " +
				"sales_course_tickets sct " +
			"INNER JOIN " +
					"sales_course_tickets_details sctd " +
				"ON sctd.company_cd = sct.company_cd " +
				"AND sctd.office_cd = sct.office_cd " +
				"AND sctd.term_id = sct.term_id " +
				"AND sctd.sales_course_tickets_no = sct.sales_course_tickets_no " +
				"AND sctd.goods_id = /*goodsId*/ " +
				"AND sctd.used_kbn = '" + HmConst.USED_KBN_UNUSED + "' " +		// 利用済み区分：0(未利用)
			"WHERE " +
				"sct.company_cd = /*companyCd*/ " +
				"AND sct.office_cd = /*officeCd*/ " +
				"AND sct.delete_flag = false " +		// 削除フラグ
				"AND date_trunc('day', sct.limit_date) >= /*startDate*/ " +		// 利用期限 月始め以降
				"AND date_trunc('day', sct.limit_date) <= /*endDate*/ " +		// 利用期限 月末まで
			"GROUP BY sct.company_cd, sct.office_cd, sct.sales_course_tickets_no " +
		") limit_ticket "
	)
	@Arguments( { "companyCd", "officeCd", "goodsId", "startDate", "endDate" })
	public Long selectCouseTimeLimitCountRange( Integer companyCd, Integer officeCd, String goodsId, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 コースチケット期限切れ金額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return コースチケット期限切れ金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sctd.sale_proceeds),0) AS sale_proceeds " +
		"FROM " +
			"sales_course_tickets sct " +
		"INNER JOIN sales_course_tickets_details sctd " +
			"ON sctd.company_cd = sct.company_cd " +
			"AND sctd.office_cd = sct.office_cd " +
			"AND sctd.term_id = sct.term_id " +
			"AND sctd.sales_course_tickets_no = sct.sales_course_tickets_no " +
			"AND sctd.goods_id = /*goodsId*/ " +
			"AND sctd.used_kbn = '" + HmConst.USED_KBN_UNUSED + "' " +		// 利用済み区分：0(未利用)
		"WHERE " +
			"sct.company_cd = /*companyCd*/ " +
			"AND sct.office_cd = /*officeCd*/ " +
			"AND date_trunc('day', sct.limit_date) = CAST(/*date*/ AS timestamp) - CAST('1 days' AS INTERVAL) " +		// 利用期限 前日期限切れ
			"AND sct.delete_flag = false "		// 削除フラグ
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Long selectCouseTimeLimitPriceDays( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );


	/**
	 * 指定された期間の店舗ごと コースチケット期限切れ金額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return コースチケット期限切れ金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sctd.sale_proceeds) ,0) AS sale_proceeds " +
		"FROM " +
			"sales_course_tickets sct " +
		"INNER JOIN " +
				"sales_course_tickets_details sctd " +
			"ON sctd.company_cd = sct.company_cd " +
			"AND sctd.office_cd = sct.office_cd " +
			"AND sctd.term_id = sct.term_id " +
			"AND sctd.sales_course_tickets_no = sct.sales_course_tickets_no " +
			"AND sctd.goods_id = /*goodsId*/ " +
			"AND sctd.used_kbn = '" + HmConst.USED_KBN_UNUSED + "' " +		// 利用済み区分：0(未利用)
		"WHERE " +
			"sct.company_cd = /*companyCd*/ " +
			"AND sct.office_cd = /*officeCd*/ " +
			"AND sct.delete_flag = false " +		// 削除フラグ
			"AND date_trunc('day', sct.limit_date) >= /*startDate*/ " +		// 利用期限 月始め以降
			"AND date_trunc('day', sct.limit_date) <= /*endDate*/ " 		// 利用期限 月末まで
	)
	@Arguments( { "companyCd", "officeCd", "goodsId", "startDate", "endDate" })
	public Long selectCouseTimeLimitPriceRange( Integer companyCd, Integer officeCd, String goodsId, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 期限切れチャージチケット名取得(利用期限が残っているチケット)
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 期限切れチャージチケット名 他
	 */
	@Sql(
		"SELECT " +
			"gds.gds_goods_group, gds.gds_goods_id, gds.gds_goods_name_kana, gds.gds_goods_name " +
		"FROM " +
		"( " +
			"SELECT " +
				"company_cd, goods_id " +
			"FROM " +
				"sales_charge_tickets " +
			"WHERE  " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND date_trunc('day', limit_date) >= CAST(/*date*/ AS timestamp) - CAST('1 days' AS INTERVAL) " +		// 利用期限 前日に期限切れではないチケットが対象
			"GROUP BY company_cd, goods_id " +
		") sct " +
		"INNER JOIN goods_of_period gds " +
			"ON gds.company_cd = sct.company_cd " +
			"AND gds.gds_goods_id = sct.goods_id " +
			"AND gds.op_start_date <= CAST(/*date*/ AS timestamp) - CAST('1 days' AS INTERVAL) " +		// 利用期限 が 期間化開始日時 より後
			"AND gds.op_end_date > CAST(/*date*/ AS timestamp) - CAST('1 days' AS INTERVAL) " +		// 利用期限 が 期間化終了日時 より前
		"ORDER BY gds.gds_goods_group, gds.gds_goods_id, gds.gds_goods_name_kana, gds.gds_goods_name "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<GoodsDto> selectChargeTimeLimitName( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと 期限切れチャージチケット名 取得(利用期限が残っているチケット)
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 期限切れチャージチケット名 他
	 */
	@Sql(
		"SELECT " +
			"gds.gds_goods_group " +
			",gds.gds_goods_id " +
			",gds.gds_goods_name_kana " +
			",gds.gds_goods_name " +
		"FROM " +
		"( " +
			"SELECT " +
				"sct.company_cd AS company_cd " +
				",sct.goods_id AS goods_id " +
				",MAX(gds.op_start_date) AS op_start_date " +
			"FROM " +
				"sales_charge_tickets sct " +
			"INNER JOIN " +
					"goods_of_period gds " +
				"ON gds.company_cd = sct.company_cd " +
				"AND gds.gds_goods_id = sct.goods_id " +
				"AND gds.op_start_date <= /*endDate*/ " +	// 月末より前の日付
				"AND gds.op_end_date > /*startDate*/ " +	// 月始めより後の日付
			"WHERE " +
				"sct.company_cd = /*companyCd*/ " +
				"AND sct.office_cd = /*officeCd*/ " +
				"AND date_trunc('day', sct.limit_date) >= CAST(/*startDate*/ AS timestamp) - CAST('1 days' AS INTERVAL) " +		// 利用期限 月始めの前日以降
			"GROUP BY sct.company_cd ,sct.goods_id " +
		") sct " +
		"INNER JOIN " +
				"goods_of_period gds " +
			"ON gds.company_cd = sct.company_cd " +
			"AND gds.gds_goods_id = sct.goods_id " +
			"AND gds.op_start_date = sct.op_start_date " +
		"ORDER BY gds.gds_goods_group ,gds.gds_goods_id ,gds.gds_goods_name_kana ,gds.gds_goods_name "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<GoodsDto> selectChargeTimeLimitNameRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 チャージチケット期限切れ件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return チャージチケット期限切れ件数
	 */
	@Sql(
		"SELECT " +
			"COUNT(1) AS timeLimitCount " +
		"FROM " +
			"sales_charge_tickets " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND goods_id = /*goodsId*/ " +
			"AND total_available_price > total_used_price " +		// 利用可能金額が 1以上
			"AND date_trunc('day', limit_date) = CAST(/*date*/ AS timestamp) - CAST('1 days' AS INTERVAL) "		// 利用期限 前日に期限切れ
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Long selectChargeTimeLimitCountDays( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );


	/**
	 * 指定された期間の店舗ごと チャージチケット期限切れ件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チャージチケット期限切れ件数
	 */
	@Sql(
		"SELECT " +
			"COUNT(1) AS timeLimitCount " +
		"FROM " +
			"sales_charge_tickets " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND goods_id = /*goodsId*/ " +
			"AND total_available_price > total_used_price " +		// 利用可能金額が 1以上
			"AND date_trunc('day', limit_date) >= /*startDate*/ " +		// 利用期限 月始め以降
			"AND date_trunc('day', limit_date) <= /*endDate*/ "			// 利用期限 月末まで
	)
	@Arguments( { "companyCd", "officeCd", "goodsId", "startDate", "endDate" })
	public Long selectChargeTimeLimitCountRange( Integer companyCd, Integer officeCd, String goodsId, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 チャージチケット期限切れ金額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return チャージチケット期限切れ金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(total_available_price)-SUM(total_used_price),0) AS limit_price " +
		"FROM " +
			"sales_charge_tickets " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND goods_id = /*goodsId*/ " +
			"AND date_trunc('day', limit_date) = CAST(/*date*/ AS timestamp) - CAST('1 days' AS INTERVAL) "		// 利用期限 前日に期限切れ
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Long selectChargeTimeLimitPriceDays( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );


	/**
	 * 指定された期間の店舗ごと チャージチケット期限切れ金額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チャージチケット期限切れ金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(total_available_price)-SUM(total_used_price),0) AS limit_price " +
		"FROM " +
			"sales_charge_tickets " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND goods_id = /*goodsId*/ " +
			"AND date_trunc('day', limit_date) >= /*startDate*/ " +		// 利用期限 月始め以降
			"AND date_trunc('day', limit_date) <= /*endDate*/ "			// 利用期限 月末まで
	)
	@Arguments( { "companyCd", "officeCd", "goodsId", "startDate", "endDate" })
	public Long selectChargeTimeLimitPriceRange( Integer companyCd, Integer officeCd, String goodsId, Timestamp startDate, Timestamp endDate );


//### 1.12  割引集計
	/**
	 * 指定された店舗の日別 一般割引 割引額(合計割引額 + 商品割引額) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 一般割引 割引額(合計割引額 + 商品割引額)
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sal.sal_discount),0) " +				// 合計割引額
			" + COALESCE(SUM(sal.sal_discount_goods),0) AS discount " +		// 商品割引額
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date = /*date*/ " +	// 売上営業日が対象日付
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectGeneralDiscountPriceDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと 一般割引 割引額(合計割引額 + 商品割引額) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 一般割引 割引額(合計割引額 + 商品割引額)
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sal.sal_discount) ,0) + COALESCE(SUM(sal.sal_discount_goods) ,0) AS discount " +
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date >= /*startDate*/ " +		// 売上営業日が月始め以降
			"AND sal.sal_open_date <= /*endDate*/ " +		// 売上営業日が月末まで
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectGeneralDiscountPriceRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 一般割引 件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 一般割引 件数
	 */
	@Sql(
		"SELECT " +
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"COUNT(1) AS general_discount_Count " +

			//一般割引
			"COALESCE(SUM(case when (sal.sal_discount <> 0 OR sal.sal_discount_goods <> 0 ) and sal.sal_company_sales_flag = false then sal.sal_head_count else 0 end) ,0) AS general_discount_count, " +
			//POSクーポン割引
			"COALESCE(SUM(case when (sal.sal_discount_coupon <> 0 OR sal.sal_discount_coupon_goods <> 0 ) and sal.sal_company_sales_flag = false then sal.sal_head_count else 0 end) ,0) AS coupon_discount_count, " +
			//ポイント割引
			"COALESCE(SUM(case when sal.sal_use_point <> 0 and sal.sal_company_sales_flag = false then sal.sal_head_count else 0 end) ,0) AS point_discount_count, " +
			//社販割引
			"COALESCE(SUM(case when sal.sal_discount_all <> 0 and sal.sal_company_sales_flag = true then sal.sal_head_count else 0 end) ,0) AS company_discount_count, " +
			//マイレージ割引
			"COALESCE(SUM(case when sal.sal_discount_km <> 0 and sal.sal_company_sales_flag = false then sal.sal_head_count else 0 end) ,0) AS discount_kokyaku_mileage_count " +

		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date = /*date*/ " +	// 売上営業日が対象日付
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"AND (sal.sal_discount < 0 OR sal.sal_discount_goods < 0 ) " +		// 割引額は負数
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Map<String, Long> selectDiscountCountDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと 一般割引 件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 一般割引 件数
	 */
	@Sql(
		"SELECT " +
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"COUNT(1) AS general_discount_Count " +
			"COALESCE(SUM(sal.sal_head_count) ,0) AS general_discount_Count " +
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date >= /*startDate*/ " +	// 売上営業日が月始め以降
			"AND sal.sal_open_date <= /*endDate*/ " +	// 売上営業日が月末まで
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"AND (sal.sal_discount < 0 OR sal.sal_discount_goods < 0 ) " +		// 割引額は負数
			"AND (sal.sal_discount <> 0 OR sal.sal_discount_goods <> 0 ) " +
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectGeneralDiscountCountRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 POSクーポン割引 割引額(クーポン割引割引額 + 商品クーポン割引額) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return POSクーポン割引 割引額(クーポン割引割引額 + 商品クーポン割引額)
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sal.sal_discount_coupon),0) " +			// クーポン割引額
			" + COALESCE(SUM(sal.sal_discount_coupon_goods),0) AS discount " +	// 商品クーポン割引額
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date = /*date*/ " +	// 売上営業日が対象日付
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectPosCouponDiscountPriceDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと POSクーポン割引 割引額(クーポン割引割引額 + 商品クーポン割引額) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return POSクーポン割引 割引額(クーポン割引割引額 + 商品クーポン割引額)
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sal.sal_discount_coupon) ,0) + COALESCE(SUM(sal.sal_discount_coupon_goods) ,0) AS discount " +
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date >= /*startDate*/ " +	// 売上営業日が月始め以降
			"AND sal.sal_open_date <= /*endDate*/ " +	// 売上営業日が月末まで
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectPosCouponDiscountPriceRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );




	/**
	 * 指定された期間の店舗ごと POSクーポン割引 件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return POSクーポン割引 件数
	 */
	@Sql(
		"SELECT " +
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"COUNT (1) AS coupon_discount_count " +
			"COALESCE(SUM(sal.sal_head_count) ,0) AS coupon_discount_count " +
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date >= /*startDate*/ " +		// 売上営業日が月始め以降
			"AND sal.sal_open_date <= /*endDate*/ " +		// 売上営業日が月末まで
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"AND (sal.sal_discount_coupon < 0 OR sal.sal_discount_coupon_goods < 0 ) " +
			"AND (sal.sal_discount_coupon <> 0 OR sal.sal_discount_coupon_goods <> 0 ) " +
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectPosCouponDiscountCountRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 ポイント割引 割引額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return ポイント割引 割引額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sal.sal_use_point),0) AS discount " +		// 利用ポイント
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date = /*date*/ " +	// 売上営業日が対象日付
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectPointDiscountPriceDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと ポイント割引 割引額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return ポイント割引 割引額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sal.sal_use_point),0) AS discount " +		// 利用ポイント
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date >= /*startDate*/ " +	// 売上営業日が月始め以降
			"AND sal.sal_open_date <= /*endDate*/ " +	// 売上営業日が月末まで
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectPointDiscountPriceRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );



	/**
	 * 指定された期間の店舗ごと ポイント割引 件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return ポイント割引 件数
	 */
	@Sql(
		"SELECT " +
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"COUNT(1) AS point_discount_count " +
			"COALESCE(SUM(sal.sal_head_count) ,0) AS point_discount_count " +
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date >= /*startDate*/ " +	// 売上営業日が月始め以降
			"AND sal.sal_open_date <= /*endDate*/ " +	// 売上営業日が月末まで
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"AND sal.sal_use_point > 0 " +			// 利用ポイントは整数
			"AND sal.sal_use_point <> 0 " +
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectPointDiscountCountRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 社販割引 割引額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 社販割引 割引額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sal.sal_discount_all),0) AS company_discount " +		// 社販割引
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date = /*date*/ " +	// 売上営業日が対象日付
			"AND sal.sal_company_sales_flag = true " +		// 社販フラグ：true(社販)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectCompanyDiscountPriceDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと 社販割引 割引額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 社販割引 割引額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sal.sal_discount_all),0) AS company_discount " +		// 社販割引
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date >= /*startDate*/ " +	// 売上営業日が月始め以降
			"AND sal.sal_open_date <= /*endDate*/ " +	// 売上営業日が月末まで
			"AND sal.sal_company_sales_flag = true " +		// 社販フラグ：true(社販)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectCompanyDiscountPriceRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された期間の店舗ごと 社販割引 件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 社販割引 件数
	 */
	@Sql(
		"SELECT " +
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"COUNT(1) AS company_discount_count " +
			"COALESCE(SUM(sal.sal_head_count) ,0) AS company_discount_count " +
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date >= /*startDate*/ " +	// 売上営業日が月始め以降
			"AND sal.sal_open_date <= /*endDate*/ " +	// 売上営業日が月末まで
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"AND sal.sal_discount_all < 0 " +			// 利用ポイントは整数
			"AND sal.sal_discount_all <> 0 " +
			"AND sal.sal_company_sales_flag = true " +		// 社販フラグ：true(社販)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectCompanyDiscountCountRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された期間の店舗ごと マイレージ割引 件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return マイレージ割引 件数
	 */
	@Sql(
		"SELECT " +
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"COUNT(1) AS discount_kokyaku_mileage_count " +
			"COALESCE(SUM(sal.sal_head_count) ,0) AS discount_kokyaku_mileage_count " +
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date >= /*startDate*/ " +	// 売上営業日が月始め以降
			"AND sal.sal_open_date <= /*endDate*/ " +	// 売上営業日が月末まで
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"AND sal_discount_km > 0 " +			// マイレージ割引が0以上
			"AND sal_discount_km <> 0 " +			// マイレージ割引が0以外
			"AND sal.sal_company_sales_flag = false " +		// false(社販でない)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectCompanyDiscountKmCountRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 売上(sales) 特定クーポン割引名称 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 特定クーポン割引名称(SpecialDiscountDto)
	 */
	@Sql(
		"SELECT " +
			"sd.* " +
		"FROM " +
		"( " +
			"SELECT " +
				"company_cd, sal_special_discount_id " +		// 特別割引名目ID
			"FROM " +
				"hmma02103_stask_sales_temp " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND sal_open_date = /*date*/ " +		// 売上営業日が対象日付
			//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
			//	"AND sal_special_discount_sales < 0 " +
				"AND sal_special_discount_sales <> 0 " +
				"AND sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"GROUP BY company_cd, sal_special_discount_id " +
		") sal " +
		"INNER JOIN special_discount sd " +
			"ON sd.company_cd = sal.company_cd " +
			"AND sd.special_discount_id = sal.sal_special_discount_id "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<SpecialDiscountDto> selectSalesSpecialDiscountName( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと 売上(sales) 特定クーポン割引名称 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 特定クーポン割引名称(SpecialDiscountDto)
	 */
	@Sql(
		"SELECT " +
			"sd.* " +
		"FROM " +
		"( " +
			"SELECT " +
				"company_cd, sal_special_discount_id " +		// 特別割引名目ID
			"FROM " +
				"sales " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND sal_open_date >= /*startDate*/ " +		// 売上営業日が月始め以降
				"AND sal_open_date <= /*endDate*/ " +		// 売上営業日が月末まで
			//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
			//	"AND sal_special_discount_sales < 0 " +
				"AND sal_special_discount_sales <> 0 " +
				"AND sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"GROUP BY company_cd, sal_special_discount_id " +
		") sal " +
		"INNER JOIN special_discount sd " +
			"ON sd.company_cd = sal.company_cd " +
			"AND sd.special_discount_id = sal.sal_special_discount_id "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<SpecialDiscountDto> selectSalesSpecialDiscountNameRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 売上(sales) 特定クーポン割引 割引額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 特定クーポン割引ID
	 * @return 特定クーポン割引 割引額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sal.sal_special_discount_sales),0) AS discount " +		// 特定クーポン割引金額
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date = /*date*/ " +		// 売上営業日が対象日付
			"AND sal.sal_special_discount_id = /*specialDiscountId*/ " +
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"AND sal.sal_special_discount_sales < 0 " +
			"AND sal.sal_special_discount_sales <> 0 " +
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' "	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "date", "specialDiscountId" })
	public Long selectSalesSpecialDiscountPriceDays( Integer companyCd, Integer officeCd, Timestamp date, Integer specialDiscountId );


	/**
	 * 指定された期間の店舗ごと 売上(sales) 特定クーポン割引 割引額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 特定クーポン割引ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 特定クーポン割引 割引額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sal.sal_special_discount_sales),0) AS discount " +		// 特定クーポン割引金額
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date >= /*startDate*/ " +		// 売上営業日が月始め以降
			"AND sal.sal_open_date <= /*endDate*/ " +		// 売上営業日が月末まで
			"AND sal.sal_special_discount_id = /*specialDiscountId*/ " +
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"AND sal.sal_special_discount_sales < 0 " +
			"AND sal.sal_special_discount_sales <> 0 " +
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' "	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "specialDiscountId", "startDate", "endDate" })
	public Long selectSalesSpecialDiscountPriceRange( Integer companyCd, Integer officeCd, Integer specialDiscountId, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 売上(sales) 特定クーポン割引 件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 特定クーポン割引ID
	 * @return 特定クーポン割引 件数
	 */
	@Sql(
		"SELECT " +
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"COUNT(1) AS discount_count " +
			"COALESCE(SUM(sal.sal_head_count) ,0) AS discount_count " +
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date = /*date*/ " +		// 売上営業日が対象日付
			"AND sal.sal_special_discount_id = /*specialDiscountId*/ " +
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"AND sal.sal_special_discount_sales < 0 " +
			"AND sal.sal_special_discount_sales <> 0 " +
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' "	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "date", "specialDiscountId" })
	public Long selectSalesSpecialDiscountCountDays( Integer companyCd, Integer officeCd, Timestamp date, Integer specialDiscountId );


	/**
	 * 指定された期間の店舗ごと 売上(sales) 特定クーポン割引 件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 特定クーポン割引ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 特定クーポン割引 件数
	 */
	@Sql(
		"SELECT " +
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"COUNT(1) AS discount_count " +
			"COALESCE(SUM(sal.sal_head_count) ,0) AS discount_count " +
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date >= /*startDate*/ " +		// 売上営業日が月始め以降
			"AND sal.sal_open_date <= /*endDate*/ " +		// 売上営業日が月末まで
			"AND sal.sal_special_discount_id = /*specialDiscountId*/ " +
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"AND sal.sal_special_discount_sales < 0 " +
			"AND sal.sal_special_discount_sales <> 0 " +
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' "	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "specialDiscountId", "startDate", "endDate" })
	public Long selectSalesSpecialDiscountCountRange( Integer companyCd, Integer officeCd, Integer specialDiscountId, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 売上明細(sales_details) 特定クーポン割引名称 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 特定クーポン割引名称(SpecialDiscountDto)
	 */
	@Sql(
		"SELECT " +
			"sd.* " +
		"FROM " +
		"( " +
			"SELECT " +
				"sald.company_cd, sald.sad_special_discount_id " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +
			"INNER JOIN hmma02103_stask_sales_details_temp sald " +
				"ON sald.company_cd = sal.company_cd " +
				"AND sald.office_cd = sal.office_cd " +
				"AND sald.sad_term_id = sal.sal_term_id " +
				"AND sald.sales_no = sal.sales_no " +
				"AND sald.sad_special_discount_goods < 0 " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_open_date = /*date*/ " +	// 売上営業日が対象日付
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"GROUP BY sald.company_cd, sald.sad_special_discount_id " +
		") sal " +
		"INNER JOIN special_discount sd " +
			"ON sd.company_cd = sal.company_cd " +
			"AND sd.special_discount_id = sal.sad_special_discount_id "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<SpecialDiscountDto> selectSalesDetailsSpecialDiscountName( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと 売上明細(sales_details) 特定クーポン割引名称 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 特定クーポン割引名称(SpecialDiscountDto)
	 */
	@Sql(
		"SELECT " +
			"sd.* " +
		"FROM " +
		"( " +
			"SELECT " +
				"sald.company_cd, sald.sad_special_discount_id " +
			"FROM " +
				"sales sal " +
			"INNER JOIN sales_details sald " +
				"ON sald.company_cd = sal.company_cd " +
				"AND sald.office_cd = sal.office_cd " +
				"AND sald.sad_term_id = sal.sal_term_id " +
				"AND sald.sales_no = sal.sales_no " +
				"AND sald.sad_special_discount_goods < 0 " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_open_date >= /*startDate*/ " +	// 売上営業日が月始め以降
				"AND sal.sal_open_date <= /*endDate*/ " +	// 売上営業日が月末まで
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"GROUP BY sald.company_cd, sald.sad_special_discount_id " +
		") sal " +
		"INNER JOIN special_discount sd " +
			"ON sd.company_cd = sal.company_cd " +
			"AND sd.special_discount_id = sal.sad_special_discount_id "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<SpecialDiscountDto> selectSalesDetailsSpecialDiscountNameRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 売上明細(sales_details) 特定クーポン割引 割引額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 特定クーポン割引ID
	 * @return 特定クーポン割引 割引額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sd.sad_special_discount_goods),0) AS discount " +		// 特定クーポン割引金額
		"FROM " +
			"sales sal " +
		"INNER JOIN sales_details sd " +
		"ON sd.company_cd = sal.company_cd " +
			"AND sd.office_cd = sal.office_cd " +
			"AND sd.sad_term_id = sal.sal_term_id " +
			"AND sd.sales_no = sal.sales_no " +
			"AND sd.sad_special_discount_id = /*specialDiscountId*/ " +
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"AND sd.sad_special_discount_goods < 0 " +
			"AND sd.sad_special_discount_goods <> 0 " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date = /*date*/ " +		// 売上営業日が対象日付
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' "	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "date", "specialDiscountId" })
	public Long selectSalesDetailsSpecialDiscountPriceDays( Integer companyCd, Integer officeCd, Timestamp date, Integer specialDiscountId );


	/**
	 * 指定された期間の店舗ごと 売上明細(sales_details) 特定クーポン割引 割引額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @param 特定クーポン割引ID
	 * @return 特定クーポン割引 割引額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sd.sad_special_discount_goods),0) AS discount " +		// 特定クーポン割引金額
		"FROM " +
			"sales sal " +
		"INNER JOIN sales_details sd " +
			"ON sd.company_cd = sal.company_cd " +
			"AND sd.office_cd = sal.office_cd " +
			"AND sd.sad_term_id = sal.sal_term_id " +
			"AND sd.sales_no = sal.sales_no " +
			"AND sd.sad_special_discount_id = /*specialDiscountId*/ " +
			"AND sd.sad_special_discount_goods < 0 " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date >= /*startDate*/ " +		// 売上営業日が月始め以降
			"AND sal.sal_open_date <= /*endDate*/ " +		// 売上営業日が月末まで
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' "	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "specialDiscountId", "startDate", "endDate" })
	public Long selectSalesDetailsSpecialDiscountPriceRange( Integer companyCd, Integer officeCd, Integer specialDiscountId, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 売上明細(sales_details) 特定クーポン割引 件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 特定クーポン割引ID
	 * @return 特定クーポン割引 件数
	 */
	@Sql(
		"SELECT " +
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"COUNT(1) AS discount_count " +
			"COALESCE(SUM(sal.sal_head_count) ,0) AS discount_count " +
		"FROM " +
			"sales sal " +
		"INNER JOIN sales_details sd " +
			"ON sd.company_cd = sal.company_cd " +
			"AND sd.office_cd = sal.office_cd " +
			"AND sd.sad_term_id = sal.sal_term_id " +
			"AND sd.sales_no = sal.sales_no " +
			"AND sd.sad_special_discount_id = /*specialDiscountId*/ " +
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"AND sd.sad_special_discount_goods < 0 " +
			"AND sd.sad_special_discount_goods <> 0 " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date = /*date*/ " +		// 売上営業日が対象日付
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' "	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "date", "specialDiscountId" })
	public Long selectSalesDetailsSpecialDiscountCountDays( Integer companyCd, Integer officeCd, Timestamp date, Integer specialDiscountId );


	/**
	 * 指定された期間の店舗ごと 売上明細(sales_details) 特定クーポン割引 件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @param 特定クーポン割引ID
	 * @return 特定クーポン割引 件数
	 */
	@Sql(
		"SELECT " +
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"COUNT(1) AS discount_count " +
			"COALESCE(SUM(sal.sal_head_count) ,0) AS discount_count " +
		"FROM " +
			"sales sal " +
		"INNER JOIN sales_details sd " +
			"ON sd.company_cd = sal.company_cd " +
			"AND sd.office_cd = sal.office_cd " +
			"AND sd.sad_term_id = sal.sal_term_id " +
			"AND sd.sales_no = sal.sales_no " +
			"AND sd.sad_special_discount_id = /*specialDiscountId*/ " +
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"AND sd.sad_special_discount_goods < 0 " +
			"AND sd.sad_special_discount_goods <> 0 " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date >= /*startDate*/ " +		// 売上営業日が月始め以降
			"AND sal.sal_open_date <= /*endDate*/ " +		// 売上営業日が月末まで
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' "	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "specialDiscountId", "startDate", "endDate" })
	public Long selectSalesDetailsSpecialDiscountCountRange( Integer companyCd, Integer officeCd, Integer specialDiscountId, Timestamp startDate, Timestamp endDate );


//###  1.13  預かり消費税
	/**
	 * 指定された店舗の日別 預かり消費税 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 消費税額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sal.sal_consumption_tax),0) AS consumption_tax " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date = /*date*/ " +		// 売上営業日が対象日付
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' "	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectSalesConsumptionTaxDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと 預かり消費税 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 消費税額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sal.sal_consumption_tax),0) AS consumption_tax " +
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date >= /*startDate*/ " +		// 売上営業日が月始め以降
			"AND sal.sal_open_date <= /*endDate*/ " +		// 売上営業日が月末まで
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' "	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectSalesConsumptionTaxRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


//### 1.14  客数集計
	/**
	 * 指定された店舗の日別 総来客数(売上客、チケット利用客の合計で重複除く、社販含む) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 総来客数
	 */
	@Sql(
		"SELECT COALESCE(SUM(sal.sal_head_count),0) AS head_count " +
		"FROM hmma02103_stask_sales_temp sal " +
		"WHERE sal.company_cd = /*companyCd*/ " +
		"AND sal.office_cd = /*officeCd*/ " +
		"AND sal.sal_open_date = /*date*/ " +		// 売上営業日が対象日付
		"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
		// 売上客数とコースチケット利用客数が重複しないと
		"AND (EXISTS ( " +
			"SELECT 1 " +
			"FROM hmma02103_stask_sales_details_temp sd " +
			"WHERE sd.company_cd = /*companyCd*/ " +
			"AND sd.office_cd = /*officeCd*/ " +
			"AND sd.company_cd = sal.company_cd " +
			"AND sd.office_cd = sal.office_cd " +
			"AND sd.sad_term_id = sal.sal_term_id " +
			"AND sd.sales_no = sal.sales_no ) " +
		"OR EXISTS ( " +
			"SELECT 1 " +
			"FROM sales_course_tickets_details sctd " +
			"WHERE sctd.company_cd = /*companyCd*/ " +
			"AND sctd.used_office_cd = /*officeCd*/ " +
			"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +	// 利用済み区分：1(利用済み)
			"AND sctd.company_cd = sal.company_cd " +
			"AND sctd.used_office_cd = sal.office_cd " +				// 利用した店舗コード
			"AND sctd.used_term_id = sal.sal_term_id " +				// 利用した端末ID
			"AND sctd.used_sales_no = sal.sales_no )) "					// 利用したレシート番号
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectTotalHeadCountDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと 総来客数(売上客、チケット利用客の合計で重複除く、社販含む) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 総来客数
	 */
	@Sql(
		"SELECT COALESCE(SUM(sal.head_count),0) AS head_count " +
		"FROM ( " +
			// 売上客数(社販含む)
			"SELECT " +
				"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
				"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM " +
					"sales sal " +
				"INNER JOIN sales_details sd " +
					"ON sd.company_cd = sal.company_cd " +
					"AND sd.office_cd = sal.office_cd " +
					"AND sd.sad_term_id = sal.sal_term_id " +
					"AND sd.sales_no = sal.sales_no " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_open_date >= /*startDate*/ " +		// 売上営業日が月始め以降
					"AND sal.sal_open_date <= /*endDate*/ " +		// 売上営業日が月末まで
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") salkey " +

			"INNER JOIN sales sa " +
				"ON sa.company_cd = salkey.company_cd " +
				"AND sa.office_cd = salkey.office_cd " +
				"AND sa.sal_term_id = salkey.sal_term_id " +
				"AND sa.sales_no = salkey.sales_no " +
			"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +

			"UNION " +	// 売上客数とコースチケット利用客数が重複しないこと

			// コースチケット利用客数
			"SELECT " +
				"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
				"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_course_tickets_details sd " +
					"ON sd.company_cd = sal.company_cd " +
					"AND sd.used_office_cd = sal.office_cd " +		// 利用した店舗コード
					"AND sd.used_term_id = sal.sal_term_id " + 		// 利用した端末ID
					"AND sd.used_sales_no = sal.sales_no " +		// 利用したレシート番号
					"AND sd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_open_date >= /*startDate*/ " +		// 売上営業日が月始め以降
					"AND sal.sal_open_date <= /*endDate*/ " +		// 売上営業日が月末まで
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") salkey " +

			"INNER JOIN sales sa " +
				"ON sa.company_cd = salkey.company_cd " +
				"AND sa.office_cd = salkey.office_cd " +
				"AND sa.sal_term_id = salkey.sal_term_id " +
				"AND sa.sales_no = salkey.sales_no " +
			"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +
		") sal "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectTotalHeadCountRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 売上客数(社販含む) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売上客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(s.sal_head_count),0) AS sal_head_count " +
		"FROM hmma02103_stask_sales_temp s " +
		"WHERE s.company_cd = /*companyCd*/ " +
		"AND s.office_cd = /*officeCd*/ " +
		"AND s.sal_open_date = /*date*/ " +									// 売上営業日が対象日付
		"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
		"AND s.sal_sale_proceeds != 0 " + 									// 売上が0以外
		"AND EXISTS ( " +
			"SELECT 1 " +
			"FROM hmma02103_stask_sales_details_temp sd " +
			"WHERE sd.company_cd = /*companyCd*/ " +
			"AND sd.office_cd = /*officeCd*/ " +
			"AND sd.company_cd = s.company_cd " +
			"AND sd.office_cd = s.office_cd " +
			"AND sd.sad_term_id = s.sal_term_id " +
			"AND sd.sales_no = s.sales_no ) "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectSalesHeadCountDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと 売上客数(社販含む) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 売上客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sa.sal_head_count) ,0) AS sal_head_count " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +
			"INNER JOIN sales_details sd " +
				"ON sd.company_cd = sal.company_cd " +
				"AND sd.office_cd = sal.office_cd " +
				"AND sd.sad_term_id = sal.sal_term_id " +
				"AND sd.sales_no = sal.sales_no " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_open_date >= /*startDate*/ " +		// 売上営業日が月始め以降
				"AND sal.sal_open_date <= /*endDate*/ " +		// 売上営業日が月末まで
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_sale_proceeds != 0 " + 		// 売上が0以外
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +
		"INNER JOIN sales sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectSalesHeadCountRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 チケット利用客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return チケット利用客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sa.sal_head_count) ,0) AS ticket_head_count " +
		"FROM " +
		"( " +
			// コースチケット利用
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +
			"INNER JOIN " +
					"sales_course_tickets_details sd " +
				"ON sd.company_cd = sal.company_cd " +
				"AND sd.used_office_cd = sal.office_cd " +
				"AND sd.used_term_id = sal.sal_term_id " +
				"AND sd.used_sales_no = sal.sales_no " +
				"AND sd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +	// 利用済み区分：1(利用)
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_open_date = /*date*/ " +		// 売上営業日が対象日付
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く

			"UNION " + 		// コースチケット利用客とチャージチケット利用客数が重複しないこと(両方使用した場合の考慮必須)

			// チャージチケット利用
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +
			"INNER JOIN " +
					"sales_charge_tickets_used_history sctuh " +
				"ON sctuh.company_cd = sal.company_cd " +
				"AND sctuh.office_cd = sal.office_cd " +
				"AND sctuh.term_id = sal.sal_term_id " +
				"AND sctuh.sales_no = sal.sales_no " +
				"AND sctuh.returned_flg = false " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_open_date = /*date*/ " +		// 売上営業日が対象日付
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
		") salkey  " +
		"INNER JOIN " +
				"hmma02103_stask_sales_temp sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectUsedTicketHeadCountDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと チケット利用客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チケット利用客数
	 */
	@Sql(
			"SELECT " +
			"COALESCE (SUM (sa.sal_head_count) ,0) AS ticket_head_count " +
		"FROM " +
		"( " +
			// コースチケット利用
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +
			"INNER JOIN " +
					"sales_course_tickets_details sd " +
				"ON sd.company_cd = sal.company_cd " +
				"AND sd.used_office_cd = sal.office_cd " +
				"AND sd.used_term_id = sal.sal_term_id " +
				"AND sd.used_sales_no = sal.sales_no " +
				"AND sd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +	// 利用済み区分：1(利用)
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_open_date >= /*startDate*/ " +		// 売上営業日が月始め以降
				"AND sal.sal_open_date <= /*endDate*/ " +		// 売上営業日が月末まで
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く

			"UNION " + 		// コースチケット利用客とチャージチケット利用客数が重複しないこと(両方使用した場合の考慮必須)

			// チャージチケット利用
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +
			"INNER JOIN " +
					"sales_charge_tickets_used_history sctuh " +
				"ON sctuh.company_cd = sal.company_cd " +
				"AND sctuh.office_cd = sal.office_cd " +
				"AND sctuh.term_id = sal.sal_term_id " +
				"AND sctuh.sales_no = sal.sales_no " +
				"AND sctuh.returned_flg = false " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_open_date >= /*startDate*/ " +		// 売上営業日が月始め以降
				"AND sal.sal_open_date <= /*endDate*/ " +		// 売上営業日が月末まで
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
		") salkey  " +
		"INNER JOIN " +
				"sales sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectUsedTicketHeadCountRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 チケット販売客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return チケット販売客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa.sal_head_count),0) AS ticket_head_count " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +
			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sal.company_cd " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
//				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +				// 売上区分：2(店販)
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +				// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sal.sal_open_date = /*date*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +
		"INNER JOIN hmma02103_stask_sales_temp sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectSalesTicketHeadCountDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと チケット販売客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return チケット販売客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa.sal_head_count),0) AS ticket_head_count " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +
			"INNER JOIN sales_details sad " +
				"ON  sad.company_cd = sal.company_cd " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +				// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sal.sal_open_date >= /*startDate*/ " +		// 月始め以降
				"AND sal.sal_open_date <= /*endDate*/ " +		// 月末まで
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +
		"INNER JOIN sales sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectSalesTicketHeadCountRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された店舗の日別 指名技術客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 指名技術客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa.sal_head_count),0) AS ticket_head_count " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +
			"INNER JOIN sales_details sad " +
				"ON  sad.company_cd = sal.company_cd " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
			"INNER JOIN reservation rsv " +
				"ON rsv.company_cd = sal.company_cd " +
				"AND rsv.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
				"AND rsv.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
				"AND rsv.sales_no = sal.sales_no " +			// 会計したレシート番号
			"INNER JOIN reservation_staff rss " +
				"ON rss.company_cd = rsv.company_cd " +
				"AND rss.office_cd = rsv.office_cd " +				// 会計したオフィスコード
				"AND rss.term_id = rsv.term_id " +					// 会計した端末ID
				"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
				"AND rss.nominate_flg = true " +					// 指名フラグ:true(指名)
				"AND rss.delete_flg = false " +						// 削除フラグ:false
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " +			// 社販フラグ：false(社販以外)
				"AND sal.sal_open_date = /*date*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +
		"INNER JOIN sales sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectSalesNominateHeadCountDays( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された期間の店舗ごと 指名技術客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 指名技術客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa.sal_head_count),0) AS ticket_head_count " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +
			"INNER JOIN sales_details sad " +
				"ON  sad.company_cd = sal.company_cd " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
			"INNER JOIN reservation rsv " +
				"ON rsv.company_cd = sal.company_cd " +
				"AND rsv.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
				"AND rsv.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
				"AND rsv.sales_no = sal.sales_no " +			// 会計したレシート番号
			"INNER JOIN reservation_staff rss " +
				"ON rss.company_cd = rsv.company_cd " +
				"AND rss.office_cd = rsv.office_cd " +				// 会計したオフィスコード
				"AND rss.term_id = rsv.term_id " +					// 会計した端末ID
				"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
				"AND rss.nominate_flg = true " +					// 指名フラグ:true(指名)
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " +			// 社販フラグ：false(社販以外)
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +
		"INNER JOIN sales sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectSalesNominateHeadCountRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 フリー技術客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return フリー技術客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa.sal_head_count),0) AS ticket_head_count " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +
			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sal.company_cd " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
			"INNER JOIN " +
			"( " +
				"SELECT " +
					"ss.*, " +
					"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
				"FROM " +
					"hmma02103_stask_sales_staff_temp ss " +

				"INNER JOIN " +
					"hmma02103_stask_reservation_temp rv " +
				"ON " +
						"rv.company_cd = ss.company_cd " +
					"AND rv.sal_office_cd = ss.office_cd " +
					"AND rv.sal_term_id = ss.term_id " +
					"AND rv.sales_no = ss.sales_no " +

				"LEFT JOIN " +		// 予約施術担当者は存在しない場合がある
					"hmma02103_stask_reservation_staff_temp rs " +
				"ON " +
						"rs.company_cd = rv.company_cd " +
					"AND rs.office_cd = rv.office_cd " +
					"AND rs.term_id = rv.term_id " +
					"AND rs.reservation_cd = rv.reservation_cd " +
					"AND rs.ha_user_id = ss.ha_user_id " +

				"WHERE " +
						"ss.company_cd = /*companyCd*/ " +
					"AND ss.sale_proceeds != 0 " +

				"UNION ALL " +
				"SELECT " +
					"ss.*, " +
					"FALSE AS nominate_flg " +
				"FROM " +
					"hmma02103_stask_sales_staff_temp ss " +
				"WHERE " +
					"ss.company_cd = /*companyCd*/ " +
				"AND " +
					"NOT EXISTS ( " +
						"SELECT * FROM hmma02103_stask_reservation_temp rv " +
						"WHERE rv.company_cd = ss.company_cd " +
						"AND rv.sal_office_cd = ss.office_cd " +
						"AND rv.sal_term_id = ss.term_id " +
						"AND rv.sales_no = ss.sales_no ) " +

			") staf " +
			"ON " +
					"staf.company_cd = sal.company_cd " +
				"AND staf.office_cd = sal.office_cd " +
				"AND staf.term_id = sal.sal_term_id " +
				"AND staf.sales_no = sal.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.nominate_flg = false " +


			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sal.sal_open_date = /*date*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +
		"INNER JOIN hmma02103_stask_sales_temp sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectSalesFreeHeadCountDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと フリー技術客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return フリー技術客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa.sal_head_count),0) AS ticket_head_count " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +
			"INNER JOIN sales_details sad " +
				"ON  sad.company_cd = sal.company_cd " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
			"INNER JOIN " +
			"( " +
				"SELECT " +
					"ss.*, " +
					"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
				"FROM " +
					"sales_staff ss " +

				"INNER JOIN " +
					"reservation rv " +
				"ON " +
						"rv.company_cd = ss.company_cd " +
					"AND rv.sal_office_cd = ss.office_cd " +
					"AND rv.sal_term_id = ss.term_id " +
					"AND rv.sales_no = ss.sales_no " +

				"LEFT JOIN " +
					"reservation_staff rs " +
				"ON " +
						"rs.company_cd = rv.company_cd " +
					"AND rs.office_cd = rv.office_cd " +
					"AND rs.term_id = rv.term_id " +
					"AND rs.reservation_cd = rv.reservation_cd " +
					"AND rs.ha_user_id = ss.ha_user_id " +

				"WHERE " +
						"ss.company_cd = /*companyCd*/ " +
					"AND ss.sale_proceeds != 0 " +

				"UNION ALL " +
				"SELECT " +
					"ss.*, " +
					"FALSE AS nominate_flg " +
				"FROM " +
					"sales_staff ss " +
				"WHERE " +
					"ss.company_cd = /*companyCd*/ " +
				"AND " +
					"NOT EXISTS ( " +
						"SELECT * FROM reservation rv " +
						"WHERE rv.company_cd = ss.company_cd " +
						"AND rv.sal_office_cd = ss.office_cd " +
						"AND rv.sal_term_id = ss.term_id " +
						"AND rv.sales_no = ss.sales_no ) " +

			") staf " +
			"ON " +
					"staf.company_cd = sal.company_cd " +
				"AND staf.office_cd = sal.office_cd " +
				"AND staf.term_id = sal.sal_term_id " +
				"AND staf.sales_no = sal.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.nominate_flg = false " +


			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +
		"INNER JOIN sales sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectSalesFreeHeadCountRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 店販客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 店販客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa.sal_head_count),0) AS ticket_head_count " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +
			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sal.company_cd " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " + 	// 社販フラグ：false(社販以外)
				"AND sal.sal_open_date = /*date*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +
		"INNER JOIN hmma02103_stask_sales_temp sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectSalesSellHeadCountDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと 店販客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 店販客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa.sal_head_count),0) AS ticket_head_count " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +
			"INNER JOIN sales_details sad " +
				"ON  sad.company_cd = sal.company_cd " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " + 	// 社販フラグ：false(社販以外)
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +
		"INNER JOIN sales sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectSalesSellHeadCountRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 社販客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 社販客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa.sal_head_count),0) AS ticket_head_count " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +
			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sal.company_cd " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = true " +	// 社販フラグ：true(社販)
				"AND sal.sal_open_date = /*date*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"INNER JOIN hmma02103_stask_sales_temp sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectSalesCompanyHeadCountDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと 社販客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 社販客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa.sal_head_count),0) AS ticket_head_count " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +
			"INNER JOIN sales_details sad " +
				"ON  sad.company_cd = sal.company_cd " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = true " +	// 社販フラグ：true(社販)
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"INNER JOIN sales sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectSalesCompanyHeadCountRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 新規客,リピート客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 新規客,リピート客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(firstCustomer),0) AS firstCustomerCount " +
			", COALESCE(SUM(repeatCustomer),0) AS repeatCustomerCount " +
		"FROM ( " +
			"SELECT " +
				"CASE WHEN salp.first_visit_flg = true THEN COALESCE(salp.sal_head_count,0) ELSE 0 END AS firstCustomer , " +
				"CASE WHEN salp.first_visit_flg = false THEN COALESCE(salp.sal_head_count,0) ELSE 0 END AS repeatCustomer " +
			"FROM ( " +
				"SELECT " +
					"sal.*  " +
					// TODO:「新規」の判断において返品が加味されていない<BR>
					// Ex) 売上１→売上２（売上１返品）→売上３のケースにおいて<BR>
					//     売上３は「新規」扱いとすべき<BR>
					",is_first_visit(sal.company_cd,sal.office_cd,sal.sal_term_id,sal.sales_no,sal.sal_kaiin_no,sal.sal_open_date) AS first_visit_flg " +
				"FROM ( " +
					"SELECT sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM hmma02103_stask_sales_temp sal " +

					"INNER JOIN hmma02103_stask_sales_details_temp sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +

					"WHERE sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_kaiin_no IS NOT NULL " +
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") salkey " +

				"INNER JOIN hmma02103_stask_sales_temp sal " +
				"ON sal.company_cd = salkey.company_cd " +
				"AND sal.office_cd = salkey.office_cd " +
				"AND sal.sal_term_id = salkey.sal_term_id " +
				"AND sal.sales_no = salkey.sales_no " +
			") salp " +
		") sales "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public SalesReportTenpoDto selectSalesRepeatHeadCountDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと 新規客,リピート客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 新規客,リピート客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(firstCustomer),0) AS firstCustomerCount " +
			", COALESCE(SUM(repeatCustomer),0) AS repeatCustomerCount " +
		"FROM " +
		"( " +
			"SELECT " +
				"CASE WHEN salp.first_visit_flg = true THEN COALESCE(salp.sal_head_count,0) ELSE 0 END AS firstCustomer , " +
				"CASE WHEN salp.first_visit_flg = false THEN COALESCE(salp.sal_head_count,0) ELSE 0 END AS repeatCustomer " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.* , " +
					"COALESCE( ( " +
						"SELECT " +
							"CASE WHEN salF.company_cd = sal.company_cd AND salF.office_cd = sal.office_cd AND salF.sales_no = sal.sales_no " +
								"THEN true ELSE false END " +
						"FROM " +
							// TODO:「新規」の判断において返品が加味されていない<BR>
							// Ex) 売上１→売上２（売上１返品）→売上３のケースにおいて<BR>
							//     売上３は「新規」扱いとすべき<BR>
							//	"sales salF " +
								"(" + // 返品を除外した売上一覧(sal_returned_flgは未使用になっている)
									"SELECT sal.* FROM sales sal " +
										"LEFT JOIN(SELECT company_cd AS company_cd, " +
														 "sal_returned_office_cd AS office_cd, " +
														 "sal_returned_term_id AS sal_term_id, " +
														 "sal_returned_resheet_no AS sales_no " +
												  "FROM sales " +
												  "WHERE company_cd = /*companyCd*/ " +
													"AND office_cd = /*officeCd*/ " +
													"AND sal_returned_office_cd <> 0 " +
										") r_sal " +
										"ON r_sal.company_cd = sal.company_cd " +
										"AND r_sal.office_cd = sal.office_cd " +
										"AND r_sal.sal_term_id = sal.sal_term_id " +
										"AND r_sal.sales_no = sal.sales_no " +
									"WHERE sal.company_cd = /*companyCd*/ " +
									  "AND sal.office_cd = /*officeCd*/ " +
									  "AND sal.sal_returned_office_cd = 0 " +	// 返品そのものの売上でないこと
									  "AND r_sal.sales_no IS NULL " +			// 返品された売上でないこと
								") salF " +
						"WHERE " +
							"salF.company_cd = sal.company_cd " +
							"AND salF.office_cd = sal.office_cd  " +
							"AND salF.sal_returned_flg = sal.sal_returned_flg " +
							"AND salF.sal_kaiin_no = sal.sal_kaiin_no  " +
						"ORDER BY salF.sal_sales_date ASC LIMIT 1) , true) AS first_visit_flg " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"INNER JOIN sales_details sad " +
						"ON  sad.company_cd = sal.company_cd " +
						"AND sad.sales_no = sal.sales_no " +
						"AND sad.office_cd = sal.office_cd " +
						"AND sad.sad_term_id = sal.sal_term_id " +

					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_open_date >= /*startDate*/ " +
						"AND sal.sal_open_date <= /*endDate*/ " +
						"AND sal.sal_kaiin_no IS NOT NULL " +
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") salkey " +
				"INNER JOIN sales sal " +
					"ON sal.company_cd = salkey.company_cd " +
					"AND sal.office_cd = salkey.office_cd " +
					"AND sal.sal_term_id = salkey.sal_term_id " +
					"AND sal.sales_no = salkey.sales_no " +
			") salp " +
		") sales "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public SalesReportTenpoDto selectSalesRepeatHeadCountRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 女性客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 女性客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(case when kok.kya_sex = '" + HmConst.SEX_WOMAN + "' then sa.sal_head_count else 0 end),0) AS sex_female_count, " +
			"COALESCE(SUM(case when kok.kya_sex = '" + HmConst.SEX_MAN + "' then sa.sal_head_count else 0 end),0) AS sex_man_count " +

		"FROM hmma02103_stask_sales_temp sa " +

		"INNER JOIN kokyaku kok " +
			"ON  kok.company_cd = sa.company_cd " +
			"AND kok.kya_kaiin_no = sa.sal_kaiin_no " +
			"AND (kok.kya_sex = '" + HmConst.SEX_WOMAN + "' or kok.kya_sex = '" + HmConst.SEX_MAN + "') " +

		"where " +
			"sa.company_cd = /*companyCd*/ " +
			"AND sa.office_cd = /*officeCd*/ " +
			"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sa.sal_open_date = /*date*/ " +
			"AND sa.sal_kaiin_no IS NOT NULL " +
			"and exists ( " +
			"select 1 from hmma02103_stask_sales_details_temp sad " +
				"where sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
			") "

	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Map<String, Long> selectSalesSexHeadCountDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと 女性客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 女性客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa.sal_head_count),0) AS sex_female_count " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +
			"INNER JOIN sales_details sad " +
				"ON  sad.company_cd = sal.company_cd " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +

			"INNER JOIN kokyaku kok " +
				"ON  kok.company_cd = sal.company_cd " +
				"AND kok.kya_kaiin_no = sal.sal_kaiin_no " +
				"AND kok.kya_sex = '" + HmConst.SEX_WOMAN + "' " +		// 性別：2(女性)

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
				"AND sal.sal_kaiin_no IS NOT NULL " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"INNER JOIN sales sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectSalesSexFemaleHeadCountRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );




	/**
	 * 指定された期間の店舗ごと 男性客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 男性客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa.sal_head_count),0) AS sex_man_count " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +
			"INNER JOIN sales_details sad " +
				"ON  sad.company_cd = sal.company_cd " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +

			"INNER JOIN kokyaku kok " +
				"ON  kok.company_cd = sal.company_cd " +
				"AND kok.kya_kaiin_no = sal.sal_kaiin_no " +
				"AND kok.kya_sex = '" + HmConst.SEX_MAN + "' " +		// 性別：1(男性)

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
				"AND sal.sal_kaiin_no IS NOT NULL " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"INNER JOIN sales sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectSalesSexManHeadCountRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 不明客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 不明客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa.sal_head_count),0) AS sex_other_count " +
		"FROM " +
		"( " +
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, kok.kya_sex " +
				"FROM " +
					"hmma02103_stask_sales_temp sal " +
				"INNER JOIN hmma02103_stask_sales_details_temp sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +

				"LEFT JOIN kokyaku kok " +
					"ON  kok.company_cd = sal.company_cd " +
					"AND kok.kya_kaiin_no = sal.sal_kaiin_no " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
					"AND sal.sal_open_date = /*date*/ " +
			") sa " +
			"WHERE " +
				"sa.kya_sex IS NULL " +
				"OR (sa.kya_sex <> '" + HmConst.SEX_MAN + "' AND sa.kya_sex <> '" + HmConst.SEX_WOMAN + "') " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") salkey " +

		"INNER JOIN hmma02103_stask_sales_temp sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectSalesSexOtherHeadCountDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと 不明客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 不明客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa.sal_head_count),0) AS sex_other_count " +
		"FROM " +
		"( " +
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, kok.kya_sex " +
				"FROM " +
					"sales sal " +
				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +

				"LEFT JOIN kokyaku kok " +
					"ON  kok.company_cd = sal.company_cd " +
					"AND kok.kya_kaiin_no = sal.sal_kaiin_no " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
					"AND sal.sal_open_date >= /*startDate*/ " +
					"AND sal.sal_open_date <= /*endDate*/ " +
			") sa " +
			"WHERE " +
				"sa.kya_sex IS NULL " +
				"OR (sa.kya_sex <> '" + HmConst.SEX_MAN + "' AND sa.kya_sex <> '" + HmConst.SEX_WOMAN + "') " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") salkey " +

		"INNER JOIN sales sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectSalesSexOtherHeadCountRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された店舗の日別 技術売上(チケット込み) 客数取得
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @return
	 */
	@Sql(	"SELECT " +
				"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM " +
					"hmma02103_stask_sales_temp sal " +
				"INNER JOIN hmma02103_stask_sales_details_temp sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +				// 売上区分：1(技術)
				"WHERE " +
					"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
					"AND sal.company_cd= /*companyCd*/ " +
					"AND sal.office_cd= /*officeCd*/ " +
					"AND sal.sal_open_date=/*date*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") salkey " +
			"INNER JOIN hmma02103_stask_sales_temp sa " +
				"ON sa.company_cd = salkey.company_cd " +
				"AND sa.office_cd = salkey.office_cd " +
				"AND sa.sal_term_id = salkey.sal_term_id " +
				"AND sa.sales_no = salkey.sales_no " +
				"AND sa.company_cd= /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ ")
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectSalesTechHeadCountDays( Integer companyCd, Integer officeCd, Timestamp date );

//###  1.15  アプローチ管理
	/**
	 * 指定された店舗の日別 アプローチ商品名 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 商品ID と 商品(アプローチ商品)名称
	 */
	@Sql(
		"SELECT " +
			"gds.gds_goods_id AS gds_goods_id, " +
			"gds.gds_goods_name AS gds_goods_name " +
		"FROM " +
		"( " +
			"SELECT " +
				"ar.company_cd, ar.approach_goods_id " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +
			"INNER JOIN approach_result ar " +
				"ON ar.company_cd = sal.company_cd " +
				"AND ar.office_cd = sal.office_cd " +
				"AND ar.term_id = sal.sal_term_id " +
				"AND ar.sales_no = sal.sales_no " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +
			"GROUP BY ar.company_cd, ar.approach_goods_id " +
		") gdskey " +
		"INNER JOIN goods_of_period gds " +
			"ON gds.company_cd = gdskey.company_cd " +
			"AND gds.gds_goods_id = gdskey.approach_goods_id " +
			"AND gds.op_start_date <= /*date*/ " +		// 検索対象日 が 期間化開始日時 より後
			"AND gds.op_end_date > /*date*/ "			// 検索対象日 が 期間化終了日時 より前
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<GoodsDto> selectApproachGoodsName( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと アプローチ商品名 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 商品ID と 商品(アプローチ商品)名称
	 */
	@Sql(
		"SELECT " +
			"gds.gds_goods_id AS gds_goods_id " +
			",gds.gds_goods_name AS gds_goods_name " +
		"FROM " +
		"( " +
			"SELECT " +
				"ar.company_cd " +
				",ar.approach_goods_id " +
				",MAX(gds.op_start_date) AS op_start_date " +
			"FROM " +
				"sales sal " +
			"INNER JOIN " +
					"approach_result ar " +
				"ON ar.company_cd = sal.company_cd " +
				"AND ar.office_cd = sal.office_cd " +
				"AND ar.term_id = sal.sal_term_id " +
				"AND ar.sales_no = sal.sales_no " +
			"INNER JOIN " +
					"goods_of_period gds " +
				"ON gds.company_cd = ar.company_cd " +
				"AND gds.gds_goods_id = ar.approach_goods_id " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY ar.company_cd, ar.approach_goods_id " +
		") gdskey " +
		"INNER JOIN " +
				"goods_of_period gds " +
			"ON gds.company_cd = gdskey.company_cd " +
			"AND gds.gds_goods_id = gdskey.approach_goods_id " +
			"AND gds.op_start_date = gdskey.op_start_date " +
		"ORDER BY gds.gds_goods_id, gds.gds_goods_name "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<GoodsDto> selectApproachGoodsNameRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された期間の店舗ごと アプローチ成約(成功) 件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return アプローチ成約 件数
	 */
	@Sql(
		"SELECT " +
			"COUNT(1) AS approach_contracts_count " +
		"FROM " +
			"sales sal " +
		"INNER JOIN approach_result ar " +
			"ON ar.company_cd = sal.company_cd " +
			"AND ar.office_cd = sal.office_cd " +
			"AND ar.term_id = sal.sal_term_id " +
			"AND ar.sales_no = sal.sales_no " +
			"AND ar.approach_result = true " +		// アプローチ結果
			"AND ar.approach_goods_id = /*goodsId*/ " +	// 商品ID
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
	)
	@Arguments( { "companyCd", "officeCd", "goodsId", "startDate", "endDate" })
	public Long selectApproachContractsCountRange( Integer companyCd, Integer officeCd, String goodsId, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された期間の店舗ごと アプローチ未成約(失敗) 件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return アプローチ未成約 件数
	 */
	@Sql(
		"SELECT " +
			"COUNT(1) AS approach_not_contracts_count " +
		"FROM " +
			"sales sal " +
		"INNER JOIN approach_result ar " +
			"ON ar.company_cd = sal.company_cd " +
			"AND ar.office_cd = sal.office_cd " +
			"AND ar.term_id = sal.sal_term_id " +
			"AND ar.sales_no = sal.sales_no " +
			"AND ar.approach_result = false " +		// アプローチ結果
			"AND ar.approach_goods_id = /*goodsId*/ " +	// 商品ID
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
	)
	@Arguments( { "companyCd", "officeCd", "goodsId", "startDate", "endDate" })
	public Long selectApproachNotContractsCountRange( Integer companyCd, Integer officeCd, String goodsId, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 アプローチ件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return アプローチ件数
	 */
	@Sql(
		"SELECT " +
			"COUNT(1) AS approach_count, " +
			"COUNT(case when ar.approach_result = true then 1 else 0 end) AS approach_contracts_count, " +
			"COUNT(case when ar.approach_result = false then 1 else 0 end) AS approach_not_contracts_count " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN approach_result ar " +
			"ON ar.company_cd = sal.company_cd " +
			"AND ar.office_cd = sal.office_cd " +
			"AND ar.term_id = sal.sal_term_id " +
			"AND ar.sales_no = sal.sales_no " +
			"AND ar.approach_goods_id = /*goodsId*/ " +	// 商品ID
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ "
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Map<String, Long> selectApproachCountDays( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );


	/**
	 * 指定された期間の店舗ごと アプローチ件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return アプローチ件数
	 */
	@Sql(
		"SELECT " +
			"COUNT(1) AS approach_count " +
		"FROM " +
			"sales sal " +
		"INNER JOIN approach_result ar " +
			"ON ar.company_cd = sal.company_cd " +
			"AND ar.office_cd = sal.office_cd " +
			"AND ar.term_id = sal.sal_term_id " +
			"AND ar.sales_no = sal.sales_no " +
			"AND ar.approach_goods_id = /*goodsId*/ " +	// 商品ID
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
	)
	@Arguments( { "companyCd", "officeCd", "goodsId", "startDate", "endDate" })
	public Long selectApproachCountRange( Integer companyCd, Integer officeCd, String goodsId, Timestamp startDate, Timestamp endDate );


//### 1.17  カード会社別売上
	/**
	 * 指定された店舗の日別 カード会社名 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return カード会社名
	 */
	@Sql(
		"SELECT DISTINCT ON(card_type_cd) " +
		"    card_type_cd, " +
		"    card_name " +
		"FROM " +
		"( " +
		"SELECT " +
			"sc.card_type_cd, sc.card_name, sal.sal_sales_date AS sales_date " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN sales_credit sc " +
			"ON sc.company_cd = sal.company_cd " +
			"AND sc.office_cd = sal.office_cd " +
			"AND sc.term_id = sal.sal_term_id " +
			"AND sc.sales_no = sal.sales_no " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ " +
		"GROUP BY sc.card_type_cd, sc.card_name, sal.sal_sales_date " +
		"UNION ALL " +
		"SELECT " +
		"    sc.card_type_cd, " +
		"    sc.card_name, " +
		"    sc.upd_date AS sales_date " +
		"FROM " +
		"    hire_purchase_import hpi " +
		"    INNER JOIN " +
		"        hire_purchase_import_sales_credit sc " +
		"    ON  sc.company_cd = hpi.company_cd " +
		"    AND sc.office_cd = hpi.office_cd " +
		"    AND sc.hire_purchase_import_no = hpi.hire_purchase_import_no " +
		"WHERE " +
		"    hpi.company_cd = /*companyCd*/ " +
		"AND hpi.office_cd = /*officeCd*/ " +
		"AND DATE_TRUNC('day', hpi.handsel_date) = /*date*/ " +
		"GROUP BY " +
		"    sc.card_type_cd, " +
		"    sc.card_name, " +
		"    sc.upd_date " +
		") sub " +
		"ORDER BY " +
		"    card_type_cd ASC , " +
		"    sales_date DESC "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<SalesCreditDto> selectSalesCreditName( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 カード会社名 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return カード会社名
	 */
	@Sql(
		"SELECT DISTINCT ON(sc.ticket_type_cd) " +
			"sc.ticket_type_cd, sc.ticket_name " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN sales_ticket sc " +
			"ON sc.company_cd = sal.company_cd " +
			"AND sc.office_cd = sal.office_cd " +
			"AND sc.term_id = sal.sal_term_id " +
			"AND sc.sales_no = sal.sales_no " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ " +
		"ORDER BY sc.ticket_type_cd ASC, sal.sal_sales_date DESC "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<SalesTicketDto> selectSalesTicketName( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された期間の店舗ごと カード会社名 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return カード会社名
	 */
	@Sql(
		"SELECT " +
		"    card_type_cd, " +
		"    card_name " +
		"FROM " +
		"( " +
		"SELECT " +
			"sc.card_type_cd, sc.card_name " +
		"FROM " +
			"sales sal " +
		"INNER JOIN sales_credit sc " +
			"ON sc.company_cd = sal.company_cd " +
			"AND sc.office_cd = sal.office_cd " +
			"AND sc.term_id = sal.sal_term_id " +
			"AND sc.sales_no = sal.sales_no " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ " +
		"GROUP BY sc.card_type_cd, sc.card_name " +
		"UNION ALL " +
		"SELECT " +
		"    sc.card_type_cd, " +
		"    sc.card_name " +
		"FROM " +
		"    hire_purchase_import hpi " +
		"    INNER JOIN " +
		"        hire_purchase_import_sales_credit sc " +
		"    ON  sc.company_cd = hpi.company_cd " +
		"    AND sc.office_cd = hpi.office_cd " +
		"    AND sc.hire_purchase_import_no = hpi.hire_purchase_import_no " +
		"WHERE " +
		"    hpi.company_cd = /*companyCd*/ " +
		"AND hpi.office_cd = /*officeCd*/ " +
		"AND DATE_TRUNC('day', hpi.handsel_date) >= /*startDate*/ " +
		"AND DATE_TRUNC('day', hpi.handsel_date) <= /*endDate*/ " +
		"GROUP BY " +
		"    sc.card_type_cd, " +
		"    sc.card_name " +
		") sub " +
		"GROUP BY " +
		"    card_type_cd, " +
		"    card_name "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<SalesCreditDto> selectSalesCreditNameRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された期間の店舗ごと カード会社名 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return カード会社名
	 */
	@Sql(
		"SELECT " +
			"sc.ticket_type_cd, sc.ticket_name " +
		"FROM " +
			"sales sal " +
		"INNER JOIN sales_ticket sc " +
			"ON sc.company_cd = sal.company_cd " +
			"AND sc.office_cd = sal.office_cd " +
			"AND sc.term_id = sal.sal_term_id " +
			"AND sc.sales_no = sal.sales_no " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ " +
		"GROUP BY sc.ticket_type_cd, sc.ticket_name "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<SalesTicketDto> selectSalesTicketNameRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 カード会社ごと金額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param カード種類コード
	 * @return カード会社ごと金額
	 */
	@Sql(
		"SELECT " +
		"    SUM(deposit) AS deposit " +
		"FROM " +
		"( " +
		"SELECT " +
			"COALESCE(SUM(sc.deposit), 0) AS deposit " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN sales_credit sc " +
			"ON sc.company_cd = sal.company_cd " +
			"AND sc.office_cd = sal.office_cd " +
			"AND sc.term_id = sal.sal_term_id " +
			"AND sc.sales_no = sal.sales_no " +
			"AND sc.card_type_cd = /*cardTypeCd*/ " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ " +
		"UNION ALL " +
		"SELECT " +
		"    COALESCE(SUM(sc.deposit), 0) AS deposit " +
		"FROM " +
		"    hire_purchase_import hpi " +
		"    INNER JOIN " +
		"        hire_purchase_import_sales_credit sc " +
		"    ON  sc.company_cd = hpi.company_cd " +
		"    AND sc.office_cd = hpi.office_cd " +
		"    AND sc.hire_purchase_import_no = hpi.hire_purchase_import_no " +
		"    AND sc.card_type_cd = /*cardTypeCd*/ " +
		"WHERE " +
		"    hpi.company_cd = /*companyCd*/ " +
		"AND hpi.office_cd = /*officeCd*/ " +
		"AND DATE_TRUNC('day', hpi.handsel_date) = /*date*/ " +
		") sub "
	)
	@Arguments( { "companyCd", "officeCd", "date", "cardTypeCd" })
	public Long selectSalesCreditDipositDays( Integer companyCd, Integer officeCd, Timestamp date, Integer cardTypeCd );

	/**
	 * 指定された店舗の日別 商品券ごと金額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品券種類コード
	 * @return 商品券ごと金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sc.deposit), 0) AS deposit " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN sales_ticket sc " +
			"ON sc.company_cd = sal.company_cd " +
			"AND sc.office_cd = sal.office_cd " +
			"AND sc.term_id = sal.sal_term_id " +
			"AND sc.sales_no = sal.sales_no " +
			"AND sc.ticket_type_cd = /*ticketTypeCd*/ " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ "
	)
	@Arguments( { "companyCd", "officeCd", "date", "ticketTypeCd" })
	public Long selectSalesTicketDipositDays( Integer companyCd, Integer officeCd, Timestamp date, Integer ticketTypeCd );

	/**
	 * 指定された期間の店舗ごと カード会社ごと金額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param カード種類コード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return カード会社ごと金額
	 */
	@Sql(
		"SELECT " +
		"    SUM(deposit) AS deposit " +
		"FROM " +
		"( " +
		"SELECT " +
			"COALESCE(SUM(sc.deposit), 0) AS deposit " +
		"FROM " +
			"sales sal " +
		"INNER JOIN sales_credit sc " +
			"ON sc.company_cd = sal.company_cd " +
			"AND sc.office_cd = sal.office_cd " +
			"AND sc.term_id = sal.sal_term_id " +
			"AND sc.sales_no = sal.sales_no " +
			"AND sc.card_type_cd = /*cardTypeCd*/ " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ " +
		"UNION ALL " +
		"SELECT " +
		"    COALESCE(SUM(sc.deposit), 0) AS deposit " +
		"FROM " +
		"    hire_purchase_import hpi " +
		"    INNER JOIN " +
		"        hire_purchase_import_sales_credit sc " +
		"    ON  sc.company_cd = hpi.company_cd " +
		"    AND sc.office_cd = hpi.office_cd " +
		"    AND sc.hire_purchase_import_no = hpi.hire_purchase_import_no " +
		"    AND sc.card_type_cd = /*cardTypeCd*/ " +
		"WHERE " +
		"    hpi.company_cd = /*companyCd*/ " +
		"AND hpi.office_cd = /*officeCd*/ " +
		"AND DATE_TRUNC('day', hpi.handsel_date) >= /*startDate*/ " +
		"AND DATE_TRUNC('day', hpi.handsel_date) <= /*endDate*/ " +
		") sub "
	)
	@Arguments( { "companyCd", "officeCd", "cardTypeCd", "startDate", "endDate" })
	public Long selectSalesCreditDipositRange( Integer companyCd, Integer officeCd, Integer cardTypeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された期間の店舗ごと 商品券ごと金額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品券種類コード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 商品券ごと金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sc.deposit), 0) AS deposit " +
		"FROM " +
			"sales sal " +
		"INNER JOIN sales_ticket sc " +
			"ON sc.company_cd = sal.company_cd " +
			"AND sc.office_cd = sal.office_cd " +
			"AND sc.term_id = sal.sal_term_id " +
			"AND sc.sales_no = sal.sales_no " +
			"AND sc.ticket_type_cd = /*ticketTypeCd*/ " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
	)
	@Arguments( { "companyCd", "officeCd", "ticketTypeCd", "startDate", "endDate" })
	public Long selectSalesTicketDipositRange( Integer companyCd, Integer officeCd, Integer ticketTypeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された店舗の日別 カード会社ごと件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param カード種類コード
	 * @return カード会社ごと件数
	 */
	@Sql(
		"SELECT " +
		"    SUM(count) AS count " +
		"FROM " +
		"( " +
		"SELECT " +
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"COUNT(1) AS count " +
			"COALESCE(SUM(sal.sal_head_count) ,0) AS count " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN sales_credit sc " +
			"ON sc.company_cd = sal.company_cd " +
			"AND sc.office_cd = sal.office_cd " +
			"AND sc.term_id = sal.sal_term_id " +
			"AND sc.sales_no = sal.sales_no " +
			"AND sc.card_type_cd = /*cardTypeCd*/ " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ " +
		"UNION ALL " +
		"SELECT " +
		"    COUNT(1) AS count " +
		"FROM " +
		"    hire_purchase_import hpi " +
		"    INNER JOIN " +
		"        hire_purchase_import_sales_credit sc " +
		"    ON  sc.company_cd = hpi.company_cd " +
		"    AND sc.office_cd = hpi.office_cd " +
		"    AND sc.hire_purchase_import_no = hpi.hire_purchase_import_no " +
		"    AND sc.card_type_cd = /*cardTypeCd*/ " +
		"WHERE " +
		"    hpi.company_cd = /*companyCd*/ " +
		"AND hpi.office_cd = /*officeCd*/ " +
		"AND DATE_TRUNC('day', hpi.handsel_date) = /*date*/ " +
		") sub "
	)
	@Arguments( { "companyCd", "officeCd", "date", "cardTypeCd" })
	public Long selectSalesCreditCountDays( Integer companyCd, Integer officeCd, Timestamp date, Integer cardTypeCd );

	/**
	 * 指定された店舗の日別 商品券ごと件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品券種類コード
	 * @return 商品券ごと件数
	 */
	@Sql(
		"SELECT " +
			"SUM(CASE WHEN deposit > 0 THEN 1 ELSE -1 END) AS count " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN sales_ticket sc " +
			"ON sc.company_cd = sal.company_cd " +
			"AND sc.office_cd = sal.office_cd " +
			"AND sc.term_id = sal.sal_term_id " +
			"AND sc.sales_no = sal.sales_no " +
			"AND sc.ticket_type_cd = /*ticketTypeCd*/ " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ "
	)
	@Arguments( { "companyCd", "officeCd", "date", "ticketTypeCd" })
	public Long selectSalesTicketCountDays( Integer companyCd, Integer officeCd, Timestamp date, Integer ticketTypeCd );

	/**
	 * 指定された期間の店舗ごと カード会社ごと件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param カード種類コード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return カード会社ごと件数
	 */
	@Sql(
		"SELECT " +
		"    SUM(count) AS count " +
		"FROM " +
		"( " +
		"SELECT " +
		//	TODO:返品がカウントされない解消(関連タスク:#5747、#5748)
		//	"COUNT(1) AS count " +
			"COALESCE(SUM(sal.sal_head_count) ,0) AS count " +
		"FROM " +
			"sales sal " +
		"INNER JOIN sales_credit sc " +
			"ON sc.company_cd = sal.company_cd " +
			"AND sc.office_cd = sal.office_cd " +
			"AND sc.term_id = sal.sal_term_id " +
			"AND sc.sales_no = sal.sales_no " +
			"AND sc.card_type_cd = /*cardTypeCd*/ " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ " +
		"UNION ALL " +
		"SELECT " +
		"    COUNT(1) AS count " +
		"FROM " +
		"    hire_purchase_import hpi " +
		"    INNER JOIN " +
		"        hire_purchase_import_sales_credit sc " +
		"    ON  sc.company_cd = hpi.company_cd " +
		"    AND sc.office_cd = hpi.office_cd " +
		"    AND sc.hire_purchase_import_no = hpi.hire_purchase_import_no " +
		"    AND sc.card_type_cd = /*cardTypeCd*/ " +
		"WHERE " +
		"    hpi.company_cd = /*companyCd*/ " +
		"AND hpi.office_cd = /*officeCd*/ " +
		"AND DATE_TRUNC('day', hpi.handsel_date) >= /*startDate*/ " +
		"AND DATE_TRUNC('day', hpi.handsel_date) <= /*endDate*/ " +
		") sub "
	)
	@Arguments( { "companyCd", "officeCd", "cardTypeCd", "startDate", "endDate" })
	public Long selectSalesCreditCountRange( Integer companyCd, Integer officeCd, Integer cardTypeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された期間の店舗ごと カード会社ごと件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param カード種類コード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return カード会社ごと件数
	 */
	@Sql(
		"SELECT " +
			"SUM(CASE WHEN deposit > 0 THEN 1 ELSE -1 END) AS count " +
		"FROM " +
			"sales sal " +
		"INNER JOIN sales_ticket sc " +
			"ON sc.company_cd = sal.company_cd " +
			"AND sc.office_cd = sal.office_cd " +
			"AND sc.term_id = sal.sal_term_id " +
			"AND sc.sales_no = sal.sales_no " +
			"AND sc.ticket_type_cd = /*ticketTypeCd*/ " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
	)
	@Arguments( { "companyCd", "officeCd", "ticketTypeCd", "startDate", "endDate" })
	public Long selectSalesTicketCountRange( Integer companyCd, Integer officeCd, Integer ticketTypeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された日の店舗ごと 総滞在時間 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 日付
	 * @return 総滞在時間
	 */
	@Sql(
		"SELECT CAST(SUM(EXTRACT(EPOCH FROM r.stay_time)/60) as integer) as total " +
		"FROM hmma02103_stask_reservation_temp r " +

		"INNER JOIN hmma02103_stask_sales_temp s " +
		"ON r.company_cd = s.company_cd " +
		"AND r.sal_office_cd = s.office_cd " +
		"AND r.sal_term_id = s.sal_term_id " +
		"AND r.sales_no = s.sales_no " +

		"WHERE r.company_cd = /*companyCd*/ " +
		"AND r.office_cd = /*officeCd*/ " +
		"AND r.delete_flag = false " +
		"AND r.accept_flg = true " +
		"AND r.account_flg = true " +
		"AND to_char(s.sal_open_date,'yyyy-MM-dd') = /*openDate*/ "
		)
		@Arguments( { "companyCd", "officeCd", "openDate" })
		public Integer selectTotalStayTimeByDay( Integer companyCd, Integer officeCd, String openDate );

	/**
	 * 指定された日の店舗ごと 総目安時間 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 日付
	 * @return 総滞在時間
	 */
	@Sql(
		"SELECT SUM(total) FROM ( " +

		"SELECT CAST(SUM(EXTRACT(EPOCH FROM CAST(sd.sad_working_mins AS timestamp with time zone))/60) as integer) as total " +
		"FROM hmma02103_stask_reservation_temp r " +

		"INNER JOIN hmma02103_stask_sales_temp s " +
		"ON r.company_cd = s.company_cd " +
		"AND r.sal_office_cd = s.office_cd " +
		"AND r.sal_term_id = s.sal_term_id " +
		"AND r.sales_no = s.sales_no " +

		"INNER JOIN hmma02103_stask_sales_details_temp sd " +
		"ON s.company_cd = sd.company_cd " +
		"AND s.office_cd = sd.office_cd " +
		"AND s.sal_term_id = sd.sad_term_id " +
		"AND s.sales_no = sd.sales_no " +

		"WHERE r.company_cd = /*companyCd*/ " +
		"AND r.office_cd = /*officeCd*/ " +
		"AND r.delete_flag = false " +
		"AND r.accept_flg = true " +
		"AND r.account_flg = true " +
		"AND to_char(s.sal_open_date,'yyyy-MM-dd') = /*openDate*/ " +

		"UNION ALL " +

		"SELECT CAST(SUM(EXTRACT(EPOCH FROM CAST(sctd.working_mins AS timestamp with time zone))/60) as integer) as total " +
		"FROM hmma02103_stask_reservation_temp r " +

		"INNER JOIN hmma02103_stask_sales_temp s " +
		"ON r.company_cd = s.company_cd " +
		"AND r.sal_office_cd = s.office_cd  " +
		"AND r.sal_term_id = s.sal_term_id  " +
		"AND r.sales_no = s.sales_no  " +

		"INNER JOIN ( " +
			"SELECT sctd.*  " +
			"FROM sales_course_tickets sct  " +
			"INNER JOIN sales_course_tickets_details sctd  " +
			"ON sct.company_cd = sctd.company_cd  " +
			"AND sct.office_cd = sctd.office_cd " +
			"AND sct.term_id = sctd.term_id " +
			"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +
			"WHERE sct.company_cd = /*companyCd*/ " +
			"AND sctd.used_office_cd = /*officeCd*/ " +
			"AND sct.delete_flag = false ) sctd " +
		"ON s.company_cd = sctd.company_cd " +
		"AND s.office_cd = sctd.used_office_cd " +
		"AND s.sal_term_id = sctd.used_term_id " +
		"AND s.sales_no = sctd.used_sales_no " +

		"WHERE r.company_cd = /*companyCd*/ " +
		"AND r.office_cd = /*officeCd*/ " +
		"AND r.delete_flag = false " +
		"AND r.accept_flg = true " +
		"AND r.account_flg = true " +
		"AND to_char(s.sal_open_date,'yyyy-MM-dd') = /*openDate*/ " +
		") r "
	)
		@Arguments( { "companyCd", "officeCd", "openDate" })
		public Integer selectTotalStayTimeStandardByDay( Integer companyCd, Integer officeCd, String openDate );

	/**
	 * 指定された期間の店舗ごと 総滞在時間 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 開始日付
	 * @param 終了日付
	 * @return 総滞在時間
	 */
	@Sql(
		"SELECT CAST(SUM(EXTRACT(EPOCH FROM r.stay_time)/60) as integer) as total " +
		"FROM reservation r " +

		"INNER JOIN sales s " +
		"ON r.company_cd = s.company_cd " +
		"AND r.sal_office_cd = s.office_cd " +
		"AND r.sal_term_id = s.sal_term_id " +
		"AND r.sales_no = s.sales_no " +

		"WHERE r.company_cd = /*companyCd*/  " +
		"AND r.office_cd = /*officeCd*/  " +
		"AND r.delete_flag = false  " +
		"AND r.accept_flg = true " +
		"AND r.account_flg = true " +
		"AND to_char(s.sal_open_date,'yyyy-MM-dd') >= /*startDate*/ " +
		"AND to_char(s.sal_open_date,'yyyy-MM-dd') <= /*endDate*/ "
		)
		@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
		public Integer selectTotalStayTimeRange( Integer companyCd, Integer officeCd, String startDate, String endDate );

	/**
	 * 指定された期間の店舗ごと 総目安時間 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 開始日付
	 * @param 終了日付
	 * @return 総滞在時間
	 */
	@Sql(
		"SELECT SUM(total) FROM ( " +

		"SELECT CAST(SUM(EXTRACT(EPOCH FROM CAST(sd.sad_working_mins AS timestamp with time zone))/60) as integer) as total " +
		"FROM reservation r  " +

		"INNER JOIN sales s " +
		"ON r.company_cd = s.company_cd " +
		"AND r.sal_office_cd = s.office_cd " +
		"AND r.sal_term_id = s.sal_term_id " +
		"AND r.sales_no = s.sales_no " +

		"INNER JOIN sales_details sd " +
		"ON s.company_cd = sd.company_cd " +
		"AND s.office_cd = sd.office_cd " +
		"AND s.sal_term_id = sd.sad_term_id " +
		"AND s.sales_no = sd.sales_no " +

		"WHERE r.company_cd = /*companyCd*/  " +
	    "AND r.office_cd = /*officeCd*/  " +
	    "AND r.delete_flag = false " +
		"AND r.accept_flg = true " +
		"AND r.account_flg = true " +
		"AND to_char(s.sal_open_date,'yyyy-MM-dd') >= /*startDate*/ " +
		"AND to_char(s.sal_open_date,'yyyy-MM-dd') <= /*endDate*/ " +

		"UNION ALL " +

		"SELECT CAST(SUM(EXTRACT(EPOCH FROM CAST(sctd.working_mins AS timestamp with time zone))/60) as integer) as total " +
		"FROM reservation r " +

		"INNER JOIN sales s " +
		"ON r.company_cd = s.company_cd " +
		"AND r.sal_office_cd = s.office_cd  " +
		"AND r.sal_term_id = s.sal_term_id  " +
		"AND r.sales_no = s.sales_no  " +

		"INNER JOIN ( " +
			"SELECT sctd.*  " +
			"FROM sales_course_tickets sct  " +
			"INNER JOIN sales_course_tickets_details sctd  " +
			"ON sct.company_cd = sctd.company_cd  " +
			"AND sct.office_cd = sctd.office_cd " +
			"AND sct.term_id = sctd.term_id " +
			"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +
			"WHERE sct.company_cd = /*companyCd*/ " +
			"AND sctd.used_office_cd = /*officeCd*/ " +
			"AND sct.delete_flag = false ) sctd " +
		"ON s.company_cd = sctd.company_cd " +
		"AND s.office_cd = sctd.used_office_cd " +
		"AND s.sal_term_id = sctd.used_term_id " +
		"AND s.sales_no = sctd.used_sales_no " +

		"WHERE r.company_cd = /*companyCd*/ " +
		"AND r.office_cd = /*officeCd*/ " +
		"AND r.delete_flag = false " +
		"AND r.accept_flg = true " +
		"AND r.account_flg = true " +
		"AND to_char(s.sal_open_date,'yyyy-MM-dd') >= /*startDate*/ " +
		"AND to_char(s.sal_open_date,'yyyy-MM-dd') <= /*endDate*/ " +
		") r "
		)
		@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
		public Integer selectStandardStayTimeRange( Integer companyCd, Integer officeCd, String startDate, String endDate );

	/**
	 * 指定された店舗の日別 解約料売上(金種別) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 解約料売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sad.sad_sale_proceeds_cash), 0) AS cash, " +
			"COALESCE(SUM(sad.sad_sale_proceeds_credit), 0) AS credit, " +
			"COALESCE(SUM(sad.sad_sale_proceeds_ticket), 0) AS ticket " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN hmma02103_stask_sales_details_temp sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
		"INNER JOIN hmma02103_stask_goods_of_period_temp gop " +
			"ON gop.company_cd = sal.company_cd " +
			"AND gop.gds_goods_id = sad.sad_goods_id " +
			"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_CANCELLATION_FEE + "' " +		// 帳票区分：3(解約料)
//			"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
//			"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date = /*date*/ "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Map<String, Long> selectCancellationPriceDaysMoneyType( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 チケット販売売上(金種別) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return チケット販売売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sad.sad_sale_proceeds_cash), 0) AS cash, " +
			"COALESCE(SUM(sad.sad_sale_proceeds_credit), 0) AS credit, " +
			"COALESCE(SUM(sad.sad_sale_proceeds_ticket), 0) AS ticket " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN hmma02103_stask_sales_details_temp sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date = /*date*/ "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Map<String, Long> selectTicketSalesDaysMoneyType( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 チケットごと売上(金種別) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return チケットごと売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sad.sad_sale_proceeds_cash), 0) AS cash, " +
			"COALESCE(SUM(sad.sad_sale_proceeds_credit), 0) AS credit, " +
			"COALESCE(SUM(sad.sad_sale_proceeds_ticket), 0) AS ticket " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN hmma02103_stask_sales_details_temp sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_goods_id = /*goodsId*/ " +	// 商品ID
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ "
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Map<String, Long> selectTicketSalesGoodsMoneyType( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );

	/**
	 * 指定された店舗の日別 チケットごと売上(新規客、リピート客) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return チケットごと売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(firstCustomer),0) AS firstCustomerSales " +
			", COALESCE(SUM(repeatCustomer),0) AS repeatCustomerSales " +
		"FROM " +
		"( " +
			"SELECT " +
				"CASE WHEN salp.first_visit_flg = true THEN COALESCE(sad.sad_sale_proceeds,0) ELSE 0 END AS firstCustomer , " +
				"CASE WHEN salp.first_visit_flg = false THEN COALESCE(sad.sad_sale_proceeds,0) ELSE 0 END AS repeatCustomer " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.* , " +
					"COALESCE( ( " +
						"SELECT " +
							"CASE WHEN salF.company_cd = sal.company_cd AND salF.office_cd = sal.office_cd AND salF.sales_no = sal.sales_no " +
								"THEN true ELSE false END " +
						"FROM " +
							// TODO:「新規」の判断において返品が加味されていない<BR>
							// Ex) 売上１→売上２（売上１返品）→売上３のケースにおいて<BR>
							//     売上３は「新規」扱いとすべき<BR>
							//	"sales salF " +
								"(" + // 返品を除外した売上一覧(sal_returned_flgは未使用になっている)
									"SELECT sal.* FROM sales sal " +
										"LEFT JOIN(SELECT company_cd AS company_cd, " +
														 "sal_returned_office_cd AS office_cd, " +
														 "sal_returned_term_id AS sal_term_id, " +
														 "sal_returned_resheet_no AS sales_no " +
												  "FROM sales " +
												  "WHERE company_cd = /*companyCd*/ " +
													"AND office_cd = /*officeCd*/ " +
													"AND sal_returned_office_cd <> 0 " +
										") r_sal " +
										"ON r_sal.company_cd = sal.company_cd " +
										"AND r_sal.office_cd = sal.office_cd " +
										"AND r_sal.sal_term_id = sal.sal_term_id " +
										"AND r_sal.sales_no = sal.sales_no " +
									"WHERE sal.company_cd = /*companyCd*/ " +
									  "AND sal.office_cd = /*officeCd*/ " +
									  "AND sal.sal_returned_office_cd = 0 " +	// 返品そのものの売上でないこと
									  "AND r_sal.sales_no IS NULL " +			// 返品された売上でないこと
								") salF " +
						"WHERE " +
							"salF.company_cd = sal.company_cd " +
							"AND salF.office_cd = sal.office_cd " +
							"AND salF.sal_returned_flg = sal.sal_returned_flg " +
							"AND salF.sal_kaiin_no = sal.sal_kaiin_no " +
						"ORDER BY salF.sal_sales_date ASC LIMIT 1) , true) AS first_visit_flg " +
				"FROM " +
					"hmma02103_stask_sales_temp sal " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_kaiin_no IS NOT NULL " +
			") salp " +
			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = salp.company_cd " +
				"AND sad.sales_no = salp.sales_no " +
				"AND sad.office_cd = salp.office_cd " +
				"AND sad.sad_term_id = salp.sal_term_id " +
				"AND sad.sad_goods_id = /*goodsId*/ " +	// 商品ID
		") sales "

	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public SalesReportTenpoDto selectTicketSalesGoodsRepeat( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );

	/**
	 * 指定された店舗の日別 チケットごと売上(女性客) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return チケットごと売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(case when kok.kya_sex = '" + HmConst.SEX_WOMAN + "' then sad.sad_sale_proceeds else 0 end), 0) AS sex_female_sales, " +
			"COALESCE(SUM(case when kok.kya_sex = '" + HmConst.SEX_MAN + "' then sad.sad_sale_proceeds else 0 end), 0) AS sex_man_sales " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN kokyaku kok " +
			"ON  kok.company_cd = sal.company_cd " +
			"AND kok.kya_kaiin_no = sal.sal_kaiin_no " +
			"AND (kok.kya_sex = '" + HmConst.SEX_WOMAN + "' or kok.kya_sex = '" + HmConst.SEX_MAN + "') " +
		"INNER JOIN hmma02103_stask_sales_details_temp sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_goods_id = /*goodsId*/ " +	// 商品ID
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +	// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date = /*date*/ " +
			"AND sal.sal_kaiin_no IS NOT NULL "
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Map<String, Long> selectTicketSalesGoodsSex( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );

	/**
	 * 指定された店舗の日別 チケットごと売上(不明客) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return チケットごと売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS sex_other_sales " +
		"FROM " +
		"( " +
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, kok.kya_sex " +
				"FROM " +
					"hmma02103_stask_sales_temp sal " +
				"INNER JOIN hmma02103_stask_sales_details_temp sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +

				"LEFT JOIN kokyaku kok " +
					"ON  kok.company_cd = sal.company_cd " +
					"AND kok.kya_kaiin_no = sal.sal_kaiin_no " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
					"AND sal.sal_open_date = /*date*/ " +
			") sa " +
			"WHERE " +
				"sa.kya_sex IS NULL " +
				"OR (sa.kya_sex <> '" + HmConst.SEX_MAN + "' AND sa.kya_sex <> '" + HmConst.SEX_WOMAN + "') " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") salkey " +

		"INNER JOIN hmma02103_stask_sales_temp sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no " +
		"INNER JOIN hmma02103_stask_sales_details_temp sad " +
			"ON  sad.company_cd = sa.company_cd " +
			"AND sad.sales_no = sa.sales_no " +
			"AND sad.office_cd = sa.office_cd " +
			"AND sad.sad_term_id = sa.sal_term_id " +
			"AND sad.sad_goods_id = /*goodsId*/ " // 商品ID
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Long selectTicketSalesGoodsSexOther( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );

	/**
	 * 指定された店舗の日別 内税 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 内税対象金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(COALESCE(sal.sal_in_consumption_tax, sal_consumption_tax)), 0) AS in_consumption_tax, " +
			"COALESCE(SUM(sal.sal_ex_consumption_tax), 0) AS ex_consumption_tax " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date = /*date*/ "
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Map<String, Long> selectConsumptionTaxDays( Integer companyCd, Integer officeCd, Timestamp date );



	/**
	 * 指定された店舗の日別 キャンセル数 取得
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @return
	 */
	@Sql(
			" SELECT " +
			"  COALESCE(SUM(cancel_count), 0) AS cancel_count " +
			" FROM " +
			"  reservation " +
			" WHERE " +
			"  company_cd = /*companyCd*/ " +
			" AND office_cd = /*officeCd*/ " +
			" AND reservation_date = /*date*/ ")
	@Arguments( { "companyCd", "officeCd", "date" })
	public Integer selectReservationCancelCountDays(Integer companyCd, Integer officeCd, Timestamp date);

	/**
	 * 指定された店舗の日別 アゲイン数 取得
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @return
	 */
	@Sql(
			" SELECT " +
			"  COALESCE(SUM(sd.again_count), 0) AS again_count " +
			" FROM " +
			"  hmma02103_stask_sales_details_temp sd " +
			" INNER JOIN hmma02103_stask_sales_temp s ON " +
			"  sd.company_cd = s.company_cd " +
			" AND sd.office_cd = s.office_cd " +
			" AND sd.sad_term_id = s.sal_term_id " +
			" AND sd.sales_no = s.sales_no " +
			" WHERE " +
			"  sd.company_cd = /*companyCd*/ " +
			" AND sd.office_cd = /*officeCd*/ " +
			" AND s.sal_open_date = /*date*/ ")
	@Arguments( { "companyCd", "officeCd", "date" })
	public Integer selectSalesAgainCountDays(Integer companyCd, Integer officeCd, Timestamp date);

	/**
	 * つり銭　現金売上　商品券つり銭を取得
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(" SELECT " +
			"     COALESCE(SUM(s.sal_sale_proceeds_cash), 0) AS total_sales_cash " +
			"    ,COALESCE(SUM(s.sal_deposit_ticket - s.sal_sale_proceeds_ticket - s.sal_sale_proceeds_taxfree),0) AS change_ticket " +
			" FROM " +
			"  sales s " +
			" WHERE " +
			"  s.company_cd = /*companyCd*/ " +
			" AND s.office_cd = /*officeCd*/ " +
			" AND s.sal_returned_resheet_no = 0 " +
			" AND s.sal_sales_date >= /*startDate*/ " +
			" AND s.sal_sales_date <= /*endDate*/")
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Map<String, Integer> getSumChangeSalesTerm(Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate);

	/**
	 * 売掛入金を取得
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(" SELECT " +
			"  COALESCE(SUM(receivable_cash), 0) AS receivable_cash " +
			" FROM ( " +
			" 	SELECT " +
			" 	 SUM(hpd.receivable_cash) AS receivable_cash " +
			" 	FROM " +
			" 	 hire_purchase_details hpd " +
			" 	INNER JOIN sales s ON " +
			" 	 hpd.company_cd = s.company_cd " +
			" 	AND hpd.receivable_office_cd = s.office_cd " +
			" 	AND hpd.receivable_term_id = s.sal_term_id " +
			" 	AND hpd.receivable_sales_no = s.sales_no " +
			" 	WHERE " +
			" 	 hpd.company_cd = /*companyCd*/ " +
			" 	AND hpd.office_cd = /*officeCd*/ " +
			" 	AND s.sal_sales_date >= /*startDate*/ " +
			" 	AND s.sal_sales_date <= /*endDate*/ " +
			" 	UNION ALL " +
			" 	SELECT  " +
			" 	 SUM(receivable_cash) AS receivable_cash " +
			" 	FROM " +
			" 	 hire_purchase_import_details " +
			" 	WHERE  " +
			" 	  company_cd = /*companyCd*/ " +
			" 	AND office_cd = /*officeCd*/ " +
			" 	AND receivable_accounting_date >= /*startDate*/ " +
			" 	AND receivable_accounting_date <= /*endDate*/ " +
			" ) hpd_sum ")
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Integer getSumTotalReceivableTerm(Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate);

	/**
	 * 小口現金出金を取得
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(" SELECT " +
			"  COALESCE(SUM(amount), 0) AS amount " +
			" FROM  " +
			"  cashbook " +
			" WHERE " +
			"  company_cd = /*companyCd*/ " +
			" AND office_cd = /*officeCd*/ " +
			" AND ((NOT note = 'auto') OR note IS NULL) " +
			" AND delete_flag = false " +
			" AND editable_flag = false " +
			" AND reg_date >= /*startDate*/ " +
			" AND reg_date <= /*endDate*/ " +
			" AND amount_kbn = /*amountKbn*/")
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "amountKbn" })
	public Integer getSumOutMoneyCashTerm(
			Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String amountKbn);

	/**
	 * 返金金額を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(" SELECT " +
			"     COALESCE(SUM(s.sal_deposit_cash - s.sal_change),0) AS total_returned_cash " +
			"    ,COALESCE(SUM(s.sal_deposit_ticket - s.sal_sale_proceeds_ticket - s.sal_sale_proceeds_taxfree),0) AS returned_change_ticket " +
			" FROM " +
			"  sales s " +
			" WHERE " +
			"  s.company_cd = /*companyCd*/ " +
			" AND s.office_cd = /*officeCd*/ " +
			" AND s.sal_returned_resheet_no != 0 " +
			" AND s.sal_sales_date BETWEEN /*startDate*/ AND /*endDate*/ ")
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Map<String, Integer> getSumReturnedSalesTerm(Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate);

	/**
	 * 指定された店舗の日別 部門ごと売上(社販含まず) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 部門コード
	 * @return 部門ごと売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS group_sales " +
		"FROM " +
			"sales sal " +
		"INNER JOIN goods_group gg ON " +
			" sal.company_cd = gg.company_cd " +
			" AND gg.section_cd = /*sectionCd*/ " +
		"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_goods_group = gg.goods_group " +	// 商品グループ
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ " +
			"AND sal.sal_company_sales_flag = false " 	// 社販フラグ：fasle(社販以外)
	)
	@Arguments( { "companyCd", "officeCd", "date", "sectionCd" })
	public Long selectGroupSectionSalesDays( Integer companyCd, Integer officeCd, Timestamp date, Integer sectionCd );

	/**
	 * 指定された店舗の日別 部門ごと売上消費税(社販含まず) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 部門コード
	 * @return 部門ごと売上消費税金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sadt.consumption_tax), 0) AS group_sales_tax " +
		"FROM " +
			"sales sal " +
		"INNER JOIN goods_group gg ON " +
			" sal.company_cd = gg.company_cd " +
			" AND gg.section_cd = /*sectionCd*/ " +
		"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_goods_group = gg.goods_group " +	// 商品グループ
		"INNER JOIN sales_details_tax sadt " +
			"ON  sad.company_cd = sadt.company_cd " +
			"AND sad.sales_no = sadt.sales_no " +
			"AND sad.office_cd = sadt.office_cd " +
			"AND sad.sad_term_id = sadt.term_id " +
			"AND sad.sales_details_no = sadt.sales_details_no " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ " +
			"AND sal.sal_company_sales_flag = false " 	// 社販フラグ：fasle(社販以外)
	)
	@Arguments( { "companyCd", "officeCd", "date", "sectionCd" })
	public Integer selectGroupSectionSalesTaxDays( Integer companyCd, Integer officeCd, Timestamp date, Integer sectionCd );

	/**
	 * 指定された期間の店舗ごとの 部門ごとの売上(社販含まず) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 部門コード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 部門ごと売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sad.sad_sale_proceeds) ,0) AS group_sales " +
		"FROM " +
			"sales sal " +
		"INNER JOIN goods_group gg ON " +
			" sal.company_cd = gg.company_cd " +
			" AND gg.section_cd = /*sectionCd*/ " +
		"INNER JOIN " +
				"sales_details sad " +
			"ON sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_goods_group = gg.goods_group " +	// 商品グループ
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ " +
			"AND sal.sal_company_sales_flag = false " 	// 社販フラグ：fasle(社販以外)
		)
	@Arguments( { "companyCd", "officeCd", "sectionCd", "startDate", "endDate" })
	public Long selectGroupSectionSalesRange( Integer companyCd, Integer officeCd, Integer sectionCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された店舗の日別 売上(合計)割引券名称 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 割引券名称(DiscountTicketDto)
	 */
	@Sql(
		"SELECT " +
			"dt.* " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, pdt.discount_ticket_id " +		// 割引券ID
			"FROM " +
				"hmma02103_stask_sales_temp sal " +

			"INNER JOIN " +
				"p_discount_ticket pdt " +
			"ON " +
				"sal.company_cd          = pdt.company_cd " +
			"AND " +
				"sal.office_cd           = pdt.office_cd " +
			"AND " +
				"sal.sal_term_id         = pdt.term_id " +
			"AND " +
				"sal.sales_no            = pdt.sales_no " +
			"AND " +
				"pdt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_TOTAL + "' " + // 割引種別：合計

			"WHERE " +
				"    sal.company_cd           = /*companyCd*/ " +
				"AND sal.office_cd            = /*officeCd*/ " +
				"AND sal.sal_open_date        = /*date*/ " +							// 売上営業日が対象日付
				"AND sal.sal_returned_flg     = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"GROUP BY sal.company_cd, pdt.discount_ticket_id " +
			"HAVING SUM(pdt.discount_ticket_all) <> 0 " +
		") sd " +
		"INNER JOIN discount_ticket dt " +
			" ON dt.company_cd         = sd.company_cd " +
			"AND dt.discount_ticket_id = sd.discount_ticket_id "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<DiscountTicketDto> selectSalesDiscountTicketTitle( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと 売上(合計) 割引券名称 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 割引券名称(DiscountTicketDto)
	 */
	@Sql(
		"SELECT " +
			"dt.* " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, pdt.discount_ticket_id " +		// 割引券ID
			"FROM " +
				"sales sal " +

			"INNER JOIN " +
				"p_discount_ticket pdt " +
			"ON " +
				"sal.company_cd          = pdt.company_cd " +
			"AND " +
				"sal.office_cd           = pdt.office_cd " +
			"AND " +
				"sal.sal_term_id         = pdt.term_id " +
			"AND " +
				"sal.sales_no            = pdt.sales_no " +
			"AND " +
				"pdt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_TOTAL + "' " + // 割引種別：合計

			"WHERE " +
				"    sal.company_cd           = /*companyCd*/ " +
				"AND sal.office_cd            = /*officeCd*/ " +
				"AND sal_open_date           >= /*startDate*/ " +	// 売上営業日が月始め以降
				"AND sal_open_date           <= /*endDate*/ " +		// 売上営業日が月末まで
				"AND sal_returned_flg         = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"GROUP BY sal.company_cd, pdt.discount_ticket_id " +
			"HAVING SUM(pdt.discount_ticket_all) <> 0 " +
		") sd " +
		"INNER JOIN discount_ticket dt " +
			" ON dt.company_cd         = sd.company_cd " +
			"AND dt.discount_ticket_id = sd.discount_ticket_id "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<DiscountTicketDto> selectSalesDiscountTicketTitleRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 売上(合計) 割引券 割引額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 割引券ID
	 * @return 割引券 割引額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(pdt.discount_ticket_all), 0) AS discount " +		// 割引券 割引金額
		"FROM " +
			"sales sal " +

		"INNER JOIN " +
			"p_discount_ticket pdt " +
		"ON " +
			"sal.company_cd          = pdt.company_cd " +
		"AND " +
			"sal.office_cd           = pdt.office_cd " +
		"AND " +
			"sal.sal_term_id         = pdt.term_id " +
		"AND " +
			"sal.sales_no            = pdt.sales_no " +
		"AND " +
			"pdt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_TOTAL + "' " + // 割引種別：合計

		"WHERE " +
			"    sal.company_cd             = /*companyCd*/ " +
			"AND sal.office_cd              = /*officeCd*/ " +
			"AND sal.sal_open_date          = /*date*/ " +								// 売上営業日が対象日付
			"AND pdt.discount_ticket_id     = /*discountTicketId*/ " +
			"AND sal.sal_company_sales_flag = false " +								// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg       = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "date", "discountTicketId" })
	public Long selectSalesDiscountTicketPriceDays( Integer companyCd, Integer officeCd, Timestamp date, Integer discountTicketId );


	/**
	 * 指定された期間の店舗ごと 売上(合計) 割引券 割引額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 割引券ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 割引券 割引額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(pdt.discount_ticket_all), 0) AS discount " +		// 割引券 割引金額
		"FROM " +
			"sales sal " +

		"INNER JOIN " +
			"p_discount_ticket pdt " +
		"ON " +
			"sal.company_cd          = pdt.company_cd " +
		"AND " +
			"sal.office_cd           = pdt.office_cd " +
		"AND " +
			"sal.sal_term_id         = pdt.term_id " +
		"AND " +
			"sal.sales_no            = pdt.sales_no " +
		"AND " +
			"pdt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_TOTAL + "' " + // 割引種別：合計

		"WHERE " +
			"    sal.company_cd             = /*companyCd*/ " +
			"AND sal.office_cd              = /*officeCd*/ " +
			"AND sal.sal_open_date         >= /*startDate*/ " +		// 売上営業日が月始め以降
			"AND sal.sal_open_date         <= /*endDate*/ " +		// 売上営業日が月末まで
			"AND pdt.discount_ticket_id     = /*discountTicketId*/ " +
			"AND sal.sal_company_sales_flag = false " +								// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg       = '" + HmConst.POS_RETURNED_SAL + "' "	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "discountTicketId", "startDate", "endDate" })
	public Long selectSalesDiscountTicketPriceRange( Integer companyCd, Integer officeCd, Integer discountTicketId, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 売上(合計) 割引券割引 件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 割引券ID
	 * @return 割引券割引 件数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sal.sal_head_count) ,0) AS discount_count " +
		"FROM " +
			"sales sal " +

		"INNER JOIN " +
			"p_discount_ticket pdt " +
		"ON " +
			"sal.company_cd          = pdt.company_cd " +
		"AND " +
			"sal.office_cd           = pdt.office_cd " +
		"AND " +
			"sal.sal_term_id         = pdt.term_id " +
		"AND " +
			"sal.sales_no            = pdt.sales_no " +
		"AND " +
			"pdt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_TOTAL + "' " + // 割引種別：合計

		"WHERE " +
			"    sal.company_cd             = /*companyCd*/ " +
			"AND sal.office_cd              = /*officeCd*/ " +
			"AND sal.sal_open_date          = /*date*/ " +						// 売上営業日が対象日付
			"AND pdt.discount_ticket_id     = /*discountTicketId*/ " +
			"AND sal.sal_company_sales_flag = false " +								// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg       = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "date", "discountTicketId" })
	public Long selectSalesDiscountTicketCountDays( Integer companyCd, Integer officeCd, Timestamp date, Integer discountTicketId );


	/**
	 * 指定された期間の店舗ごと 売上(合計) 割引券割引 件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 特定クーポン割引ID
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 割引券割引 件数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sal.sal_head_count) ,0) AS discount_count " +
		"FROM " +
			"sales sal " +

		"INNER JOIN " +
			"p_discount_ticket pdt " +
		"ON " +
			"sal.company_cd          = pdt.company_cd " +
		"AND " +
			"sal.office_cd           = pdt.office_cd " +
		"AND " +
			"sal.sal_term_id         = pdt.term_id " +
		"AND " +
			"sal.sales_no            = pdt.sales_no " +
		"AND " +
			"pdt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_TOTAL + "' " + // 割引種別：合計

		"WHERE " +
			"    sal.company_cd             = /*companyCd*/ " +
			"AND sal.office_cd              = /*officeCd*/ " +
			"AND sal.sal_open_date         >= /*startDate*/ " +		// 売上営業日が月始め以降
			"AND sal.sal_open_date         <= /*endDate*/ " +		// 売上営業日が月末まで
			"AND pdt.discount_ticket_id     = /*discountTicketId*/ " +
			"AND sal.sal_company_sales_flag = false " +								// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg       = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "discountTicketId", "startDate", "endDate" })
	public Long selectSalesDiscountTicketCountRange( Integer companyCd, Integer officeCd, Integer discountTicketId, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 売上明細(商品) 割引券名称 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 割引券名称(DiscountTicketDto)
	 */
	@Sql(
		"SELECT " +
			"dt.* " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, pdt.discount_ticket_id " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +

			"INNER JOIN " +
				"p_discount_ticket pdt " +
			"ON " +
				"sal.company_cd          = pdt.company_cd " +
			"AND " +
				"sal.office_cd           = pdt.office_cd " +
			"AND " +
				"sal.sal_term_id         = pdt.term_id " +
			"AND " +
				"sal.sales_no            = pdt.sales_no " +
			"AND " +
				"pdt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_GOODS + "' " + // 割引種別：商品

			"WHERE " +
				"    sal.company_cd       = /*companyCd*/ " +
				"AND sal.office_cd        = /*officeCd*/ " +
				"AND sal.sal_open_date    = /*date*/ " +							// 売上営業日が対象日付
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"GROUP BY sal.company_cd, pdt.discount_ticket_id " +
			"HAVING SUM(pdt.discount_ticket_all) <> 0 " +
		") sal " +
		"INNER JOIN discount_ticket dt " +
			" ON dt.company_cd         = sal.company_cd " +
			"AND dt.discount_ticket_id = sal.discount_ticket_id "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<DiscountTicketDto> selectSalesDetailsDiscountTicketTitle( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された期間の店舗ごと 売上明細(商品) 割引券名称 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 割引券名称(DiscountTicketDto)
	 */
	@Sql(
		"SELECT " +
			"dt.* " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, pdt.discount_ticket_id " +
			"FROM " +
				"sales sal " +

			"INNER JOIN " +
				"p_discount_ticket pdt " +
			"ON " +
				"sal.company_cd          = pdt.company_cd " +
			"AND " +
				"sal.office_cd           = pdt.office_cd " +
			"AND " +
				"sal.sal_term_id         = pdt.term_id " +
			"AND " +
				"sal.sales_no            = pdt.sales_no " +
			"AND " +
				"pdt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_GOODS + "' " + // 割引種別：商品

			"WHERE " +
				"    sal.company_cd       = /*companyCd*/ " +
				"AND sal.office_cd        = /*officeCd*/ " +
				"AND sal.sal_open_date   >= /*startDate*/ " +						// 売上営業日が月始め以降
				"AND sal.sal_open_date   <= /*endDate*/ " +							// 売上営業日が月末まで
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"GROUP BY sal.company_cd, pdt.discount_ticket_id " +
			"HAVING SUM(pdt.discount_ticket_all) <> 0 " +
		") sal " +
		"INNER JOIN discount_ticket dt " +
			" ON dt.company_cd         = sal.company_cd " +
			"AND dt.discount_ticket_id = sal.discount_ticket_id "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public List<DiscountTicketDto> selectSalesDetailsDiscountTicketTitleRange( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 売上明細(商品) 割引券 割引額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 割引券ID
	 * @return 割引券 割引額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(pdt.discount_ticket_all), 0) AS discount " +		// 割引券 割引金額
		"FROM " +
			"sales sal " +

		"INNER JOIN " +
			"p_discount_ticket pdt " +
		"ON " +
			"sal.company_cd           = pdt.company_cd " +
		"AND " +
			"sal.office_cd            = pdt.office_cd " +
		"AND " +
			"sal.sal_term_id          = pdt.term_id " +
		"AND " +
			"sal.sales_no             = pdt.sales_no " +
		"AND " +
			"pdt.discount_ticket_id   =  /*discountTicketId*/ " +
		"AND " +
			"pdt.discount_ticket_syu  = '" + HmConst.DISCOUNT_TICKET_SYU_BY_GOODS + "' " + // 割引種別：商品

		"WHERE " +
			"    sal.company_cd             = /*companyCd*/ " +
			"AND sal.office_cd              = /*officeCd*/ " +
			"AND sal.sal_open_date          = /*date*/ " +							// 売上営業日が対象日付
			"AND sal.sal_company_sales_flag = false " +								// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg       = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "date", "discountTicketId" })
	public Long selectSalesDetailsDiscountTicketPriceDays( Integer companyCd, Integer officeCd, Timestamp date, Integer discountTicketId );


	/**
	 * 指定された期間の店舗ごと 売上明細(商品) 割引券 割引額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @param 割引券ID
	 * @return 割引券割引 割引額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(pdt.discount_ticket_all), 0) AS discount " +		// 割引券 割引金額
		"FROM " +
			"sales sal " +

		"INNER JOIN " +
			"p_discount_ticket pdt " +
		"ON " +
			"sal.company_cd          = pdt.company_cd " +
		"AND " +
			"sal.office_cd           = pdt.office_cd " +
		"AND " +
			"sal.sal_term_id         = pdt.term_id " +
		"AND " +
			"sal.sales_no            = pdt.sales_no " +
		"AND " +
			"pdt.discount_ticket_id  =  /*discountTicketId*/ " +
		"AND " +
			"pdt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_GOODS + "' " + // 割引種別：商品

		"WHERE " +
			"    sal.company_cd             = /*companyCd*/ " +
			"AND sal.office_cd              = /*officeCd*/ " +
			"AND sal.sal_open_date         >= /*startDate*/ " +						// 売上営業日が月始め以降
			"AND sal.sal_open_date         <= /*endDate*/ " +						// 売上営業日が月末まで
			"AND sal.sal_company_sales_flag = false " +								// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg       = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "discountTicketId", "startDate", "endDate" })
	public Long selectSalesDetailsDiscountTicketPriceRange( Integer companyCd, Integer officeCd, Integer discountTicketId, Timestamp startDate, Timestamp endDate );


	/**
	 * 指定された店舗の日別 売上明細(商品) 割引券割引 件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 割引券ID
	 * @return 割引券割引 件数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sal.sal_head_count) ,0) AS discount_count " +
		"FROM " +
			"sales sal " +

		"INNER JOIN " +
			"p_discount_ticket pdt " +
		"ON " +
			"sal.company_cd           = pdt.company_cd " +
		"AND " +
			"sal.office_cd            = pdt.office_cd " +
		"AND " +
			"sal.sal_term_id          = pdt.term_id " +
		"AND " +
			"sal.sales_no             = pdt.sales_no " +
		"AND " +
			"pdt.discount_ticket_id   =  /*discountTicketId*/ " +
		"AND " +
			"pdt.discount_ticket_syu  = '" + HmConst.DISCOUNT_TICKET_SYU_BY_GOODS + "' " + // 割引種別：商品

		"WHERE " +
			"    sal.company_cd             = /*companyCd*/ " +
			"AND sal.office_cd              = /*officeCd*/ " +
			"AND sal.sal_open_date          = /*date*/ " +							// 売上営業日が対象日付
			"AND sal.sal_company_sales_flag = false " +								// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg       = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "date", "discountTicketId" })
	public Long selectSalesDetailsDiscountTicketCountDays( Integer companyCd, Integer officeCd, Timestamp date, Integer discountTicketId );


	/**
	 * 指定された期間の店舗ごと 売上明細(商品) 割引券割引 件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @param 割引券ID
	 * @return 割引券割引 件数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sal.sal_head_count) ,0) AS discount_count " +
		"FROM " +
			"sales sal " +

		"INNER JOIN " +
			"p_discount_ticket pdt " +
		"ON " +
			"sal.company_cd           = pdt.company_cd " +
		"AND " +
			"sal.office_cd            = pdt.office_cd " +
		"AND " +
			"sal.sal_term_id          = pdt.term_id " +
		"AND " +
			"sal.sales_no             = pdt.sales_no " +
		"AND " +
			"pdt.discount_ticket_id   =  /*discountTicketId*/ " +
		"AND " +
			"pdt.discount_ticket_syu  = '" + HmConst.DISCOUNT_TICKET_SYU_BY_GOODS + "' " + // 割引種別：商品
		"AND " +
			"pdt.discount_ticket_all <> 0 " +

		"WHERE " +
			"    sal.company_cd             = /*companyCd*/ " +
			"AND sal.office_cd              = /*officeCd*/ " +
			"AND sal.sal_open_date         >= /*startDate*/ " +						// 売上営業日が月始め以降
			"AND sal.sal_open_date         <= /*endDate*/ " +						// 売上営業日が月末まで
			"AND sal.sal_company_sales_flag = false " +								// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg       = '" + HmConst.POS_RETURNED_SAL + "' " 	// 返品伝票区分(購入データ) 返品は除く
	)
	@Arguments( { "companyCd", "officeCd", "discountTicketId", "startDate", "endDate" })
	public Long selectSalesDetailsDiscountTicketCountRange( Integer companyCd, Integer officeCd, Integer discountTicketId, Timestamp startDate, Timestamp endDate );

	/**
	 * 指定された店舗の日別 LiveMembers登録数 取得
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @return
	 */
	@Sql(
			" SELECT " +
			"   COALESCE(COUNT(1), 0) AS kokyaku_regist_count_of_lm " +
			" FROM " +
			"   kokyaku " +
			" WHERE " +
			"   company_cd   = /*companyCd*/ " +
			" AND " +
			"   kya_my_tenpo = /*officeCd*/ " +
			" AND " +
			"   date_trunc('day', lm_regist_date) = CAST(/*date*/ AS DATE) " +
			" AND " +
			//"   reg_kbn      = '" + HmConst.REG_KBN_LMPC + "' ")
			//#1917 PCだけでなく全登録数を出す
			"	kya_pass is not null ")
	@Arguments( { "companyCd", "officeCd", "date" })
	public Integer selectKokyakuRegistCountOfLm(Integer companyCd, Integer officeCd, Timestamp date);

	/**
	 * 指定された期間の店舗ごと LiveMembers登録数 取得
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
			" SELECT " +
			"   COALESCE(COUNT(*), 0) AS kokyaku_regist_count_of_lm " +
			" FROM " +
			"   kokyaku " +
			" WHERE " +
			"   company_cd   = /*companyCd*/ " +
			" AND " +
			"   kya_my_tenpo = /*officeCd*/ " +
			" AND " +
			"   date_trunc('day', lm_regist_date) >= CAST(/*startDate*/ AS DATE) " +
			" AND " +
			"   date_trunc('day', lm_regist_date) <= CAST(/*endDate*/ AS DATE) " +
			" AND " +
			//"   reg_kbn      = '" + HmConst.REG_KBN_LMPC + "' ")
			//#1917 PCだけでなく全登録数を出す
			"	kya_pass is not null ")
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Integer selectKokyakuRegistCountOfLmRange(Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate);

	/**
	 * 指定された店舗の累計 LiveMembers登録数 取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			" SELECT " +
			"   COALESCE(COUNT(1), 0) AS kokyaku_regist_sum_of_lm " +
			" FROM " +
			"   kokyaku " +
			" WHERE " +
			"   company_cd   = /*companyCd*/ " +
			" AND " +
			"   kya_my_tenpo = /*officeCd*/ " +
			" AND " +
			//"   reg_kbn      = '" + HmConst.REG_KBN_LMPC + "' ")
			//#1917 PCだけでなく全登録数を出す
			"	kya_pass is not null ")
	@Arguments( { "companyCd", "officeCd", "date" })
	public Integer selectKokyakuRegistSummaryOfLm(Integer companyCd, Integer officeCd);

	/**
	 * 指定された店舗の累計 メール登録数 取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			" SELECT " +
			"   COALESCE(COUNT(1), 0) AS mail_regist_count " +
			" FROM " +
			"   kokyaku ko " +
			" INNER JOIN kokyaku_office_mapping kom ON ( " +
			"   ko.company_cd = kom.company_cd " +
			" AND " +
			"   ko.kokyaku_cd = kom.kokyaku_cd " +
			" ) " +
			" WHERE " +
			"   ko.company_cd   = /*companyCd*/ " +
			" AND " +
			"   kom.office_cd   = /*officeCd*/ " +
			" AND " +
			"   ko.kya_mail_address IS NOT NULL ")
	@Arguments( { "companyCd", "officeCd" })
	public Integer selectMailRegistSummary(Integer companyCd, Integer officeCd);


//### 予約客数集計
	/**
	 * 指定された店舗の日別 来客予約客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 来客予約客数
	 */
	@Sql(
			" SELECT " +
			"   COALESCE(COUNT(res.*),0) AS count " +
			" FROM " +
			"   reservation  res " +
			" WHERE " +
			"   res.company_cd       = /*companyCd*/ " +
			" AND " +
			"   res.office_cd        = /*officeCd*/ " +
			" AND " +
			"   res.reservation_date = /*date*/ " +
			" AND " +
			"   res.completed_flag   = false " +
			" AND " +
			"   res.delete_flag      = false "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectReservationVisitorCountDays( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 予約客数(新規) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 予約客数(新規)
	 */
	@Sql(
			" SELECT " +
			"   COALESCE(COUNT(res.*),0) AS count " +
			" FROM " +
			"   reservation  res " +
			" WHERE " +
			"   res.company_cd       = /*companyCd*/ " +
			" AND " +
			"   res.office_cd        = /*officeCd*/ " +
			" AND " +
			"   res.reservation_date = /*date*/ " +
			" AND " +
			"   res.delete_flag      = false " +
			" AND " +
			"   NOT EXISTS ( " +
			"     SELECT " +
			"       1 " +
			"     FROM " +
			"       sales sal " +
			"     WHERE " +
			"       sal.company_cd         = res.company_cd " +
			"     AND " +
			"       sal.office_cd          = res.office_cd " +
			"     AND " +
			"       sal.sal_kaiin_no       = res.kaiin_no " +
			"     AND " +
			"       sal.sal_open_date     <= res.reservation_date " +
			"     AND " +
			"       sal.sal_returned_flg   = '" + HmConst.POS_RETURNED_SAL + "' " + // 返品伝票区分(購入データ) 返品は除く
			"     AND " +
			"       sal.sal_sale_proceeds >= 0 " +
			"     LIMIT 1 " +
			"   ) "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectReservationNewCustomertCountDays( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 予約客数(リピート) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 予約客数(リピート)
	 */
	@Sql(
			" SELECT " +
			"   COALESCE(COUNT(res.*),0) AS count " +
			" FROM " +
			"   reservation  res " +
			" WHERE " +
			"   res.company_cd       = /*companyCd*/ " +
			" AND " +
			"   res.office_cd        = /*officeCd*/ " +
			" AND " +
			"   res.reservation_date = /*date*/ " +
			" AND " +
			"   res.delete_flag      = false " +
			" AND " +
			"   EXISTS ( " +
			"     SELECT " +
			"       1 " +
			"     FROM " +
			"       sales sal " +
			"     WHERE " +
			"       sal.company_cd         = res.company_cd " +
			"     AND " +
			"       sal.office_cd          = res.office_cd " +
			"     AND " +
			"       sal.sal_kaiin_no       = res.kaiin_no " +
			"     AND " +
			"       sal.sal_open_date     <= res.reservation_date " +
			"     AND " +
			"       sal.sal_returned_flg   = '" + HmConst.POS_RETURNED_SAL + "' " + // 返品伝票区分(購入データ) 返品は除く
			"     AND " +
			"       sal.sal_sale_proceeds >= 0 " +
			"     LIMIT 1 " +
			"   ) "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectReservationRepeatCustomertCountDays( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 予約客数(女性客) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 予約客数(女性客)
	 */
	@Sql(
			" SELECT " +
			"   COALESCE(COUNT(res.*),0) AS count " +
			" FROM " +
			"   reservation  res " +
			" WHERE " +
			"   res.company_cd       = /*companyCd*/ " +
			" AND " +
			"   res.office_cd        = /*officeCd*/ " +
			" AND " +
			"   res.reservation_date = /*date*/ " +
			" AND " +
			"   res.completed_flag   = false " +
			" AND " +
			"   res.delete_flag      = false " +
			" AND " +
			"   COALESCE(res.kya_sex, '" + HmConst.SEX_OTHER + "') = '" + HmConst.SEX_WOMAN + "' "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectReservationSexFemaleCountDays( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 予約客数(男性客) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 予約客数(男性客)
	 */
	@Sql(
			" SELECT " +
			"   COALESCE(COUNT(res.*),0) AS count " +
			" FROM " +
			"   reservation  res " +
			" WHERE " +
			"   res.company_cd       = /*companyCd*/ " +
			" AND " +
			"   res.office_cd        = /*officeCd*/ " +
			" AND " +
			"   res.reservation_date = /*date*/ " +
			" AND " +
			"   res.completed_flag   = false " +
			" AND " +
			"   res.delete_flag      = false " +
			" AND " +
			"   COALESCE(res.kya_sex, '" + HmConst.SEX_OTHER + "') = '" + HmConst.SEX_MAN + "' "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectReservationSexManCountDays( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 予約客数(性別不明客) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 予約客数(性別不明客)
	 */
	@Sql(
			" SELECT " +
			"   COALESCE(COUNT(res.*),0) AS count " +
			" FROM " +
			"   reservation  res " +
			" WHERE " +
			"   res.company_cd       = /*companyCd*/ " +
			" AND " +
			"   res.office_cd        = /*officeCd*/ " +
			" AND " +
			"   res.reservation_date = /*date*/ " +
			" AND " +
			"   res.completed_flag   = false " +
			" AND " +
			"   res.delete_flag      = false " +
			" AND " +
			"   COALESCE(res.kya_sex, '" + HmConst.SEX_OTHER + "') NOT IN ('" + HmConst.SEX_MAN + "', '" + HmConst.SEX_WOMAN + "') "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectReservationSexOtherCountDays( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 予約客数(指名技術客数) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 予約客数(指名技術客数)
	 */
	@Sql(
			" SELECT " +
			"   COALESCE(COUNT(res.*),0) AS count " +
			" FROM " +
			"   reservation  res " +
			" WHERE " +
			"   res.company_cd       = /*companyCd*/ " +
			" AND " +
			"   res.office_cd        = /*officeCd*/ " +
			" AND " +
			"   res.reservation_date = /*date*/ " +
			" AND " +
			"   res.completed_flag   = false " +
			" AND " +
			"   res.nominate_flg     = true " +
			" AND " +
			"   res.delete_flag      = false " +
			" AND " +
			"   EXISTS ( " +
			"     SELECT " +
			"       red.* " +
			"     FROM " +
			"       reservation_details red " +
			"     INNER JOIN goods  gds ON ( " +
			"       red.company_cd         = gds.company_cd " +
			"     AND " +
			"       red.goods_id           = gds.gds_goods_id " +
			"     ) " +
			"     WHERE " +
			"       red.company_cd         = res.company_cd " +
			"     AND " +
			"       red.office_cd          = res.office_cd " +
			"     AND " +
			"       red.term_id            = res.term_id " +
			"     AND " +
			"       red.reservation_cd     = res.reservation_cd " +
			"     AND " +
			"       red.delete_flag        = false " +
			"     AND " +
			"       gds.gds_sales_kbn      = '" + HmConst.GOODS_SALES_KBN_TECH + "' " + // 売上区分：1(技術)
			"     AND " +
			"       gds.gds_ticket_kbn     = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " + // 販売時チケット区分：0(チケット以外)
			"     LIMIT 1 " +
			"   ) "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectReservationNominateTechCountDays( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 予約客数(フリー技術客数) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 予約客数(フリー技術客数)
	 */
	@Sql(
			" SELECT " +
			"   COALESCE(COUNT(res.*),0) AS count " +
			" FROM " +
			"   reservation  res " +
			" WHERE " +
			"   res.company_cd       = /*companyCd*/ " +
			" AND " +
			"   res.office_cd        = /*officeCd*/ " +
			" AND " +
			"   res.reservation_date = /*date*/ " +
			" AND " +
			"   res.completed_flag   = false " +
			" AND " +
			"   res.nominate_flg     = false " +
			" AND " +
			"   res.delete_flag      = false " +
			" AND " +
			"   EXISTS ( " +
			"     SELECT " +
			"       red.* " +
			"     FROM " +
			"       reservation_details red " +
			"     INNER JOIN goods  gds ON ( " +
			"       red.company_cd         = gds.company_cd " +
			"     AND " +
			"       red.goods_id           = gds.gds_goods_id " +
			"     ) " +
			"     WHERE " +
			"       red.company_cd         = res.company_cd " +
			"     AND " +
			"       red.office_cd          = res.office_cd " +
			"     AND " +
			"       red.term_id            = res.term_id " +
			"     AND " +
			"       red.reservation_cd     = res.reservation_cd " +
			"     AND " +
			"       red.delete_flag        = false " +
			"     AND " +
			"       gds.gds_sales_kbn      = '" + HmConst.GOODS_SALES_KBN_TECH + "' " + // 売上区分：1(技術)
			"     AND " +
			"       gds.gds_ticket_kbn     = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " + // 販売時チケット区分：0(チケット以外)
			"     LIMIT 1 " +
			"   ) "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public Long selectReservationFreeTechCountDays( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定店舗・指定日付・指定商品グループのチャージチケット利用額取得
	 * @author kakuta
	 *
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param tsOpenDate 営業日
	 * @param goodsGroup 商品グループ
	 * @return
	 */
	@Sql(
			"SELECT " +
				"SUM(COALESCE(sd.sad_use_charge, 0)) AS chargeTicketsUsed " +	//チャージチケット利用額
			"FROM hmma02103_stask_sales_temp s " +

			"INNER JOIN hmma02103_stask_sales_details_temp sd " +
			"ON sd.company_cd = s.company_cd " +
			"AND sd.office_cd = s.office_cd " +
			"AND sd.sad_term_id = s.sal_term_id " +
			"AND sd.sales_no = s.sales_no " +

			"WHERE s.company_cd = /*companyCd*/327 " +
			"AND s.office_cd = /*officeCd*/496 " +
			"AND s.sal_open_date = /*openDate*/'2017/01/12' " +
			"AND s.sal_returned_flg = '0' " +									//返品伝票区分:0(購入)
			"AND sd.sad_goods_group = /*goodsGroup*/'610' " +

			"GROUP BY sd.sad_goods_group "
			)
	@Arguments( { "companyCd", "officeCd", "openDate", "goodsGroup" })
	public Long selectGroupChargeTicketsUsedDays(Integer companyCd, Integer officeCd, Date openDate,
			String goodsGroup);

	/**
	 * 指定店舗・指定期間・指定商品グループのチャージチケット利用額取得
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsGroup
	 * @param startTs
	 * @param endTs
	 * @return
	 */
	@Sql(
			"SELECT " +
				"SUM(COALESCE(sd.sad_use_charge, 0)) AS chargeTicketsUsed " +	//チャージチケット利用額
			"FROM sales s " +

			"INNER JOIN sales_details sd " +
			"ON sd.company_cd = s.company_cd " +
			"AND sd.office_cd = s.office_cd " +
			"AND sd.sad_term_id = s.sal_term_id " +
			"AND sd.sales_no = s.sales_no " +

			"WHERE s.company_cd = /*companyCd*/327 " +
			"AND s.office_cd = /*officeCd*/496 " +
			"AND s.sal_open_date >= /*startDate*/'2017/01/01' " +
			"AND s.sal_open_date <= /*endDate*/'2017/01/31' " +
			"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	//返品伝票区分:0(購入)
			"AND sd.sad_goods_group = /*goodsGroup*/'610' " +

			"GROUP BY sd.sad_goods_group "
			)
	@Arguments( { "companyCd", "officeCd", "goodsGroup", "startDate", "endDate" })
	public Long selectGroupChargeTicketsUsedRange(Integer companyCd, Integer officeCd, String goodsGroup,
			Timestamp startTs, Timestamp endTs);

	//### 1.18  月別売上項目別内訳
	/**
	 * 指定された店舗の月別 売上集計 取得
	 * @author a.satou
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return 来店客数[保険]
	 * @return 来店客数[交通事故(自賠責)]
	 * @return 来店客数[新患]
	 * @return 来店客数[新患][紹介]
	 * @return 来店客数[新患][コースチケット購入]
	 * @return 来店客数[交通事故(自賠責)][新患]
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(a.sal_head_count), 0) ::bigint as visitor_count " +
			", COALESCE(SUM(b.sal_head_count), 0) ::bigint as visitor_count_free " +
			", COALESCE(SUM(c.sal_head_count), 0) ::bigint as visitor_count_cali " +
			", COALESCE(SUM(d.sal_head_count), 0) ::bigint as visitor_count_new_disease " +
			", COALESCE(SUM(e.sal_head_count), 0) ::bigint as visitor_count_new_disease_introduction " +
			", COALESCE(SUM(f.sal_head_count), 0) ::bigint as visitor_count_cali_new_disease " +
		"FROM ( " +
			"SELECT " +
				"1 as key " +
				", COUNT(1) AS sal_head_count " +
			"FROM ( " +
				//当月内に来院数
				"SELECT DISTINCT sal.sal_kaiin_no " +
				"FROM sales sal " +
				"WHERE company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"AND sal_kaiin_no IS NOT NULL " +
				"AND NOT EXISTS ( " +
					//返品元を除く
					"SELECT 1 " +
					"FROM sales s " +
					"WHERE s.company_cd = /*companyCd*/ " +
					"AND s.office_cd = /*officeCd*/ " +
					"AND s.company_cd = sal.company_cd " +
					"AND s.sal_returned_office_cd = sal.office_cd " +
					"AND s.sal_returned_term_id = sal.sal_term_id " +
					"AND s.sal_returned_resheet_no = sal.sales_no " +
				") " +
				"AND COALESCE(sal_returned_resheet_no, 0) = 0 " +  //返品以外
				"AND sal_head_count > 0 " +  //チケット解約を除く

				//売掛金支払を除く
				"AND NOT EXISTS ( " +
				"	SELECT 1 " +
				"	FROM hire_purchase_details hpd " +
				"	WHERE hpd.company_cd = /*companyCd*/ " +
				"	AND hpd.office_cd = /*officeCd*/ " +
				"	AND hpd.company_cd = sal.company_cd " +
				"	AND hpd.receivable_office_cd = sal.office_cd " +
				"	AND hpd.receivable_term_id = sal.sal_term_id " +
				"	AND hpd.receivable_sales_no = sal.sales_no " +
				") " +
				"AND NOT EXISTS ( " +
				"	SELECT 1 " +
				"	FROM hire_purchase_import_details hpid " +
				"	WHERE hpid.company_cd = /*companyCd*/ " +
				"	AND hpid.office_cd = /*officeCd*/ " +
				"	AND hpid.company_cd = sal.company_cd " +
				"	AND hpid.receivable_office_cd = sal.office_cd " +
				"	AND hpid.receivable_term_id = sal.sal_term_id " +
				"	AND hpid.receivable_sales_no = sal.sales_no " +
				") " +
			")t1 " +
		") a " +

		"LEFT JOIN ( " +
			"SELECT " +
				"1 as key " +
				", COUNT(1) AS sal_head_count " +
			"FROM ( " +
				"SELECT " +
					"DISTINCT sal.sal_kaiin_no " +
				"FROM sales sal " +
				"WHERE sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"AND EXISTS ( " +
					//当月に来院された保険適用患者
					"SELECT 1 " +
					"FROM sales_details sd " +
					"WHERE sd.company_cd = /*companyCd*/ " +
					"AND sd.office_cd = /*officeCd*/ " +
					"AND sad_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sd.company_cd = sal.company_cd " +
					"AND sd.office_cd = sal.office_cd " +
					"AND sd.sad_term_id = sal.sal_term_id " +
					"AND sd.sales_no = sal.sales_no " +
					"AND sd.medical_kbn = '2' " +	//保険
				") " +

				"AND NOT EXISTS ( " +
					//返品元を除く
					"SELECT 1 " +
					"FROM sales s " +
					"WHERE s.company_cd = /*companyCd*/ " +
					"AND s.office_cd = /*officeCd*/ " +
					"AND s.company_cd = sal.company_cd " +
					"AND s.sal_returned_office_cd = sal.office_cd " +
					"AND s.sal_returned_term_id = sal.sal_term_id " +
					"AND s.sal_returned_resheet_no = sal.sales_no" +
				") " +
				"AND COALESCE(sal_returned_resheet_no, 0) = 0 " +//返品以外
				"AND sal_head_count > 0 " +// チケット解約を除く

				//売掛金支払を除く
				"AND NOT EXISTS ( " +
				"	SELECT 1 " +
				"	FROM hire_purchase_details hpd " +
				"	WHERE hpd.company_cd = /*companyCd*/ " +
				"	AND hpd.office_cd = /*officeCd*/ " +
				"	AND hpd.company_cd = sal.company_cd " +
				"	AND hpd.receivable_office_cd = sal.office_cd " +
				"	AND hpd.receivable_term_id = sal.sal_term_id " +
				"	AND hpd.receivable_sales_no = sal.sales_no " +
				") " +
				"AND NOT EXISTS ( " +
				"	SELECT 1 " +
				"	FROM hire_purchase_import_details hpid " +
				"	WHERE hpid.company_cd = /*companyCd*/ " +
				"	AND hpid.office_cd = /*officeCd*/ " +
				"	AND hpid.company_cd = sal.company_cd " +
				"	AND hpid.receivable_office_cd = sal.office_cd " +
				"	AND hpid.receivable_term_id = sal.sal_term_id " +
				"	AND hpid.receivable_sales_no = sal.sales_no " +
				") " +
			")t1 " +
		") b " +
		"ON b.key = a.key " +

		"LEFT JOIN ( " +
			"SELECT " +
				"1 as key " +
				", COUNT(1) AS sal_head_count " +
			"FROM ( " +
				"SELECT " +
					"DISTINCT sal.sal_kaiin_no " +
				"FROM sales sal " +
				"WHERE sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"AND EXISTS ( " +
					//当月に来院された自賠責適用患者
					"SELECT 1 " +
					"FROM sales_details sd " +
					"WHERE sd.company_cd = /*companyCd*/ " +
					"AND sd.office_cd = /*officeCd*/ " +
					"AND sad_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sd.company_cd = sal.company_cd " +
					"AND sd.office_cd = sal.office_cd " +
					"AND sd.sad_term_id = sal.sal_term_id " +
					"AND sd.sales_no = sal.sales_no " +
					"AND sd.medical_kbn = '3' " +
				") " +
				"AND NOT EXISTS ( " +
					//返品元を除く
					"SELECT 1 " +
					"FROM sales s " +
					"WHERE s.company_cd = /*companyCd*/ " +
					"AND s.office_cd = /*officeCd*/ " +
					"AND s.company_cd = sal.company_cd " +
					"AND s.sal_returned_office_cd = sal.office_cd " +
					"AND s.sal_returned_term_id = sal.sal_term_id " +
					"AND s.sal_returned_resheet_no = sal.sales_no " +
				") " +
				"AND COALESCE(sal_returned_resheet_no, 0) = 0 " + //返品以外
				"AND sal_head_count > 0 " + //チケット解約を除く

				//売掛金支払を除く
				"AND NOT EXISTS ( " +
				"	SELECT 1 " +
				"	FROM hire_purchase_details hpd " +
				"	WHERE hpd.company_cd = /*companyCd*/ " +
				"	AND hpd.office_cd = /*officeCd*/ " +
				"	AND hpd.company_cd = sal.company_cd " +
				"	AND hpd.receivable_office_cd = sal.office_cd " +
				"	AND hpd.receivable_term_id = sal.sal_term_id " +
				"	AND hpd.receivable_sales_no = sal.sales_no " +
				") " +
				"AND NOT EXISTS ( " +
				"	SELECT 1 " +
				"	FROM hire_purchase_import_details hpid " +
				"	WHERE hpid.company_cd = /*companyCd*/ " +
				"	AND hpid.office_cd = /*officeCd*/ " +
				"	AND hpid.company_cd = sal.company_cd " +
				"	AND hpid.receivable_office_cd = sal.office_cd " +
				"	AND hpid.receivable_term_id = sal.sal_term_id " +
				"	AND hpid.receivable_sales_no = sal.sales_no " +
				") " +
			")t1 " +
		") c " +
		"ON c.key = a.key " +

		"LEFT JOIN ( " +
			"SELECT " +
				"1 as key " +
				", COUNT(1) AS sal_head_count " +
			"FROM ( " +
				"SELECT " +
					"DISTINCT sal.sal_kaiin_no " +
				"FROM sales sal " +
				"WHERE sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"AND EXISTS ( " +
					//当月に来院された新患者
					"SELECT 1 " +
					"FROM reservation r " +
					"WHERE r.company_cd = /*companyCd*/ " +
					"AND r.office_cd = /*officeCd*/ " +
					"AND sal_kaiin_no IS NOT NULL " +
					"AND r.company_cd = sal.company_cd " +
					"AND r.sal_office_cd = sal.office_cd " +
					"AND r.sal_term_id = sal.sal_term_id " +
					"AND r.sales_no = sal.sales_no " +
					"AND r.medical_detail_kbn = '1' " +
				") " +
				"AND NOT EXISTS ( " +
					//返品元を除く
					"SELECT 1 " +
					"FROM sales s " +
					"WHERE s.company_cd = /*companyCd*/ " +
					"AND s.office_cd = /*officeCd*/ " +
					"AND s.company_cd = sal.company_cd " +
					"AND s.sal_returned_office_cd = sal.office_cd " +
					"AND s.sal_returned_term_id = sal.sal_term_id " +
					"AND s.sal_returned_resheet_no = sal.sales_no " +
				") " +
				"AND COALESCE(sal_returned_resheet_no, 0) = 0 " + //返品以外
				"AND sal_head_count > 0 " + //チケット解約を除く

				//売掛金支払を除く
				"AND NOT EXISTS ( " +
				"	SELECT 1 " +
				"	FROM hire_purchase_details hpd " +
				"	WHERE hpd.company_cd = /*companyCd*/ " +
				"	AND hpd.office_cd = /*officeCd*/ " +
				"	AND hpd.company_cd = sal.company_cd " +
				"	AND hpd.receivable_office_cd = sal.office_cd " +
				"	AND hpd.receivable_term_id = sal.sal_term_id " +
				"	AND hpd.receivable_sales_no = sal.sales_no " +
				") " +
				"AND NOT EXISTS ( " +
				"	SELECT 1 " +
				"	FROM hire_purchase_import_details hpid " +
				"	WHERE hpid.company_cd = /*companyCd*/ " +
				"	AND hpid.office_cd = /*officeCd*/ " +
				"	AND hpid.company_cd = sal.company_cd " +
				"	AND hpid.receivable_office_cd = sal.office_cd " +
				"	AND hpid.receivable_term_id = sal.sal_term_id " +
				"	AND hpid.receivable_sales_no = sal.sales_no " +
				") " +
			")t1 " +
		") d " +
		"ON " +
		"d.key = a.key  " +

		"LEFT JOIN ( " +
			"SELECT " +
				"1 as key " +
				", COUNT(1) AS sal_head_count " +
			"FROM ( " +
				"SELECT " +
					"DISTINCT sal.sal_kaiin_no " +
				"FROM sales sal " +
				"WHERE sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"AND EXISTS ( " +
					//当月に紹介で来院された患者
					"SELECT sal_kaiin_no " +
					"FROM sales_details sd " +
					"WHERE sd.company_cd = /*companyCd*/ " +
					"AND sd.office_cd = /*officeCd*/ " +
					"AND sad_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sd.company_cd = sal.company_cd " +
					"AND sd.office_cd = sal.office_cd " +
					"AND sd.sad_term_id = sal.sal_term_id " +
					"AND sd.sales_no = sal.sales_no " +
					"AND sal.introduction_flag = true " +
				") " +
				"AND EXISTS ( " +
					//当月に来院された新患者
					"SELECT sal_kaiin_no " +
					"FROM reservation r " +
					"WHERE r.company_cd = /*companyCd*/ " +
					"AND r.office_cd = /*officeCd*/ " +
					"AND sal_kaiin_no IS NOT NULL " +
					"AND r.company_cd = sal.company_cd " +
					"AND r.sal_office_cd = sal.office_cd " +
					"AND r.sal_term_id = sal.sal_term_id " +
					"AND r.sales_no = sal.sales_no " +
					"AND r.medical_detail_kbn = '1' " +
				") " +
				"AND NOT EXISTS ( " +
					//返品元を除く
					"SELECT 1 " +
					"FROM sales s " +
					"WHERE s.company_cd = /*companyCd*/ " +
					"AND s.office_cd = /*officeCd*/ " +
					"AND s.company_cd = sal.company_cd " +
					"AND s.sal_returned_office_cd = sal.office_cd " +
					"AND s.sal_returned_term_id = sal.sal_term_id " +
					"AND s.sal_returned_resheet_no = sal.sales_no " +
				") " +
				"AND COALESCE(sal_returned_resheet_no, 0) = 0 " +  //返品以外
				"AND sal_head_count > 0 " +  //チケット解約を除く

				//売掛金支払を除く
				"AND NOT EXISTS ( " +
				"	SELECT 1 " +
				"	FROM hire_purchase_details hpd " +
				"	WHERE hpd.company_cd = /*companyCd*/ " +
				"	AND hpd.office_cd = /*officeCd*/ " +
				"	AND hpd.company_cd = sal.company_cd " +
				"	AND hpd.receivable_office_cd = sal.office_cd " +
				"	AND hpd.receivable_term_id = sal.sal_term_id " +
				"	AND hpd.receivable_sales_no = sal.sales_no " +
				") " +
				"AND NOT EXISTS ( " +
				"	SELECT 1 " +
				"	FROM hire_purchase_import_details hpid " +
				"	WHERE hpid.company_cd = /*companyCd*/ " +
				"	AND hpid.office_cd = /*officeCd*/ " +
				"	AND hpid.company_cd = sal.company_cd " +
				"	AND hpid.receivable_office_cd = sal.office_cd " +
				"	AND hpid.receivable_term_id = sal.sal_term_id " +
				"	AND hpid.receivable_sales_no = sal.sales_no " +
				") " +
			")t1 " +
		") e " +
		"ON e.key = a.key " +

		"LEFT JOIN ( " +
			"SELECT " +
				"1 as key " +
				", COUNT(1) AS sal_head_count " +
			"FROM ( " +
				"SELECT " +
					"DISTINCT sal.sal_kaiin_no " +
				"FROM sales sal " +
				"WHERE sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"AND EXISTS ( " +
					//当月に来院された自賠責適用患者
					"SELECT  1  " +
					"FROM sales_details sd " +
					"WHERE sd.company_cd = /*companyCd*/ " +
					"AND sd.office_cd = /*officeCd*/ " +
					"AND sad_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sd.company_cd = sal.company_cd " +
					"AND sd.office_cd = sal.office_cd " +
					"AND sd.sad_term_id = sal.sal_term_id " +
					"AND sd.sales_no = sal.sales_no " +
					"AND sd.medical_kbn = '3' " +
				") " +
				"AND EXISTS ( " +
					//当月に来院された新患者
					"SELECT  1  " +
					"FROM reservation r " +
					"WHERE r.company_cd = /*companyCd*/ " +
					"AND r.office_cd = /*officeCd*/ " +
					"AND sal_kaiin_no IS NOT NULL " +
					"AND r.company_cd = sal.company_cd " +
					"AND r.sal_office_cd = sal.office_cd " +
					"AND r.sal_term_id = sal.sal_term_id " +
					"AND r.sales_no = sal.sales_no " +
					"AND r.medical_detail_kbn = '1' " +
				") " +
				"AND NOT EXISTS ( " +
					//返品元を除く
					"SELECT 1 " +
					"FROM sales s " +
					"WHERE s.company_cd = /*companyCd*/ " +
					"AND s.office_cd = /*officeCd*/ " +
					"AND s.company_cd = sal.company_cd " +
					"AND s.sal_returned_office_cd = sal.office_cd " +
					"AND s.sal_returned_term_id = sal.sal_term_id " +
					"AND s.sal_returned_resheet_no = sal.sales_no " +
				") " +
				"AND COALESCE(sal_returned_resheet_no, 0) = 0 " +  //返品以外
				"AND sal_head_count > 0 " +  // チケット解約を除く

				//売掛金支払を除く
				"AND NOT EXISTS ( " +
				"	SELECT 1 " +
				"	FROM hire_purchase_details hpd " +
				"	WHERE hpd.company_cd = /*companyCd*/ " +
				"	AND hpd.office_cd = /*officeCd*/ " +
				"	AND hpd.company_cd = sal.company_cd " +
				"	AND hpd.receivable_office_cd = sal.office_cd " +
				"	AND hpd.receivable_term_id = sal.sal_term_id " +
				"	AND hpd.receivable_sales_no = sal.sales_no " +
				") " +
				"AND NOT EXISTS ( " +
				"	SELECT 1 " +
				"	FROM hire_purchase_import_details hpid " +
				"	WHERE hpid.company_cd = /*companyCd*/ " +
				"	AND hpid.office_cd = /*officeCd*/ " +
				"	AND hpid.company_cd = sal.company_cd " +
				"	AND hpid.receivable_office_cd = sal.office_cd " +
				"	AND hpid.receivable_term_id = sal.sal_term_id " +
				"	AND hpid.receivable_sales_no = sal.sales_no " +
				") " +
			")t1 " +
		") f  " +
		"ON f.key = a.key "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Map<String, Long> selectSalesMontlySummary(Integer companyCd, Integer officeCd, Date startDate, Date endDate);

	/**
	 * 指定された店舗の月別
	 * 来店客数[交通事故(自賠責)][新患][コースチケット購入]
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 対象日付
	 * @return 売上金額
	 */
	@Sql(
		"SELECT " +
			"COUNT(*) AS visitor_count_cali_other_new_disease_course_tickets " +
		"FROM( " +
			"SELECT sd.company_cd, sd.office_cd, sd.sad_term_id " +
			"FROM sales_details sd " +
			"JOIN ( " +
				"SELECT * " +
					"FROM( " +
						"SELECT company_cd, office_cd, sad_term_id, sales_no, sum(sad_sale_proceeds) AS sad_sale_proceeds, sum(mk3) AS mk3 " +
						"FROM ( " +
							"SELECT medical_kbn, sad_ticket_kbn, sad_goods_name, CASE WHEN medical_kbn != '3' THEN 1 ELSE 0 END mk3, * " +
							"FROM sales_details " +
							"WHERE company_cd = /*companyCd*/ " +
							"and office_cd = /*officeCd*/ " +
							"and sad_open_date BETWEEN /*openDate*/ AND /*endDate*/ " +
						") t1 " +
					"GROUP BY company_cd, office_cd, sad_term_id, sales_no " +
					") t2 " +
					"WHERE mk3 < 1 " +
				") t3 " +
				"USING(company_cd, office_cd, sad_term_id, sales_no) " +
			"JOIN ( " +
				"SELECT * " +
					"FROM( " +
						"SELECT company_cd, office_cd, term_id, sales_no, sum(mk3) AS mk3 " +
						"FROM ( " +
							"SELECT CASE WHEN r.medical_detail_kbn != '1' THEN 1 ELSE 0 END mk3, * " +
							"FROM reservation r " +
							"WHERE r.company_cd = /*companyCd*/ " +
							"and r.office_cd = /*officeCd*/ " +
							"and r.reservation_date BETWEEN /*openToDate*/ AND /*endToDate*/ " +
						") t1 " +
						"GROUP BY company_cd, office_cd, term_id, sales_no " +
					") t2 " +
					"WHERE mk3 < 1 " +
			") t4 " +
			"USING(company_cd, office_cd) " +
			"WHERE sad_ticket_kbn = '1' " +
			"AND NOT EXISTS ( " +
				//返品元を除く
			    "SELECT * " +
			    "FROM sales s " +
			    "WHERE s.company_cd = /*companyCd*/ " +
			       "AND s.office_cd = /*officeCd*/ " +
//			       "AND s.sal_open_date BETWEEN /*openToDate*/ AND /*endToDate*/ " +
			       "AND s.company_cd = company_cd " +
				   "AND s.sal_returned_office_cd = office_cd " +
				   "AND s.sal_returned_term_id = sal_term_id " +
				   "AND s.sal_returned_resheet_no = sales_no) " +
			"AND NOT EXISTS (SELECT 1 " +
				"FROM sales s " +
				    "WHERE s.company_cd = /*companyCd*/ " +
					"AND s.office_cd = /*officeCd*/ " +
					"AND COALESCE(sal_returned_resheet_no, 0) = 0 " +  //返品以外
					"AND sal_head_count > 0 ) " +  // 売掛金支払・チケット解約を除く
				"GROUP BY sd.company_cd, sd.office_cd, sd.sad_term_id " +
			") t5 "

		)
	@Arguments( { "companyCd", "officeCd", "openDate", "endDate", "openToDate", "endToDate" })
	public Long selectVisitorCountNewDiseaseCourseTickets( Integer companyCd, Integer officeCd, Date openDate, Date endDate,
			Timestamp openToDate, Timestamp endToDate);

	/**
	 * 指定された店舗の来店客数[再診・再来] 集計 取得
	 * @author a.satou
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param number
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
		"SELECT " +
			"COUNT(1) as visitor_count_new_sasin_head  " +
		"FROM( " +
			"SELECT " +
				"DISTINCT sal.sal_kaiin_no " +
			"FROM sales sal " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"AND EXISTS ( " +
				//当月に来院された患者(ユニーク数)
				"SELECT 1 " +
				"FROM reservation r " +
				"WHERE r.company_cd = /*companyCd*/ " +
					"AND r.office_cd = /*officeCd*/ " +
					"AND sal_kaiin_no IS NOT NULL " +
					"AND r.company_cd = sal.company_cd " +
					"AND r.sal_office_cd = sal.office_cd " +
					"AND r.sal_term_id = sal.sal_term_id " +
					"AND r.sales_no = sal.sales_no " +
					"AND r.medical_detail_kbn IN ('2', '3')) " +	//再診・再来
				"AND NOT EXISTS ( " +
				//返品元を除く
				"    SELECT 1 " +
				"    FROM sales s " +
				"    WHERE s.company_cd = /*companyCd*/ " +
				"       AND s.office_cd = /*officeCd*/ " +
//				"       AND s.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"       AND s.company_cd = sal.company_cd " +
				"       AND s.sal_returned_office_cd = sal.office_cd " +
				"       AND s.sal_returned_term_id = sal.sal_term_id " +
				"       AND s.sal_returned_resheet_no = sal.sales_no) " +
				"AND COALESCE(sal_returned_resheet_no, 0) = 0 " +  //返品以外
				"AND sal_head_count > 0 " +  // 売掛金支払・チケット解約を除く
		" ) b"
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectVisitorCountNewSaisinSairaiHead(Integer companyCd, Integer officeCd, Date startDate, Date endDate);

	/**
	 * 指定された店舗の来院客数[交通事故(自賠責)以外][新患] 取得
	 * @author a.satou
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param number
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
		"SELECT COUNT(1) " +
		"FROM ( " +
		"	SELECT s.sal_kaiin_no " +
		"	FROM sales s " +
		"	WHERE s.company_cd = /*companyCd*/ " +
		"	AND s.office_cd = /*officeCd*/ " +
		"	AND s.sal_head_count != 0 " +
		"	AND s.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +

		//新患
		"	AND EXISTS ( " +
		"		SELECT 1 FROM reservation r " +
		"		WHERE r.company_cd = /*companyCd*/ " +
		"		AND r.office_cd = /*officeCd*/ " +
		"		AND r.medical_detail_kbn = '1' " +	//新患(1)
		"		AND r.company_cd = s.company_cd " +
		"		AND r.sal_office_cd = s.office_cd " +
		"		AND r.sal_term_id = s.sal_term_id " +
		"		AND r.sales_no = s.sales_no " +
		"	) " +

		//交通事故(自賠責)以外
		"	AND NOT EXISTS ( " +
		"		SELECT 1 FROM sales_details sd " +
		"		WHERE sd.company_cd = /*companyCd*/ " +
		"		AND sd.office_cd = /*officeCd*/ " +
		"		AND COALESCE(sd.medical_kbn, '0') = '3' " +	//交通事故(自賠責)(3)
		"		AND sd.company_cd = s.company_cd " +
		"		AND sd.office_cd = s.office_cd " +
		"		AND sd.sad_term_id = s.sal_term_id " +
		"		AND sd.sales_no = s.sales_no " +
		"	) " +

		//返品以外
		"	AND COALESCE(s.sal_returned_resheet_no, 0) = 0 " +
		"	AND NOT EXISTS ( " +
		"		SELECT 1 FROM sales s2 " +
		"		WHERE s2.company_cd = /*companyCd*/ " +
		"		AND s2.office_cd = /*officeCd*/ " +
		"		AND s2.company_cd = s.company_cd " +
		"		AND s2.sal_returned_office_cd = s.office_cd " +
		"		AND s2.sal_returned_term_id = s.sal_term_id " +
		"		AND s2.sal_returned_resheet_no = s.sales_no " +
		"	) " +

		//売掛金支払を除く
		"	AND NOT EXISTS ( " +
		"		SELECT 1 " +
		"		FROM hire_purchase_details hpd " +
		"		WHERE hpd.company_cd = /*companyCd*/ " +
		"		AND hpd.office_cd = /*officeCd*/ " +
		"		AND hpd.company_cd = s.company_cd " +
		"		AND hpd.receivable_office_cd = s.office_cd " +
		"		AND hpd.receivable_term_id = s.sal_term_id " +
		"		AND hpd.receivable_sales_no = s.sales_no " +
		"	) " +
		"	AND NOT EXISTS ( " +
		"		SELECT 1 " +
		"		FROM hire_purchase_import_details hpid " +
		"		WHERE hpid.company_cd = /*companyCd*/ " +
		"		AND hpid.office_cd = /*officeCd*/ " +
		"		AND hpid.company_cd = s.company_cd " +
		"		AND hpid.receivable_office_cd = s.office_cd " +
		"		AND hpid.receivable_term_id = s.sal_term_id " +
		"		AND hpid.receivable_sales_no = s.sales_no " +
		"	) " +
		"	GROUP BY s.sal_kaiin_no " +							//会員番号でユニーク
		") t "
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectVisitorCountCaliOtherNewDisease(Integer companyCd, Integer officeCd, Date startDate, Date endDate);

	/**
	 * 指定された店舗の月別
	 * 来店客数[交通事故(自賠責)以外][新患][コースチケット購入]
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 対象日付
	 * @return 売上金額
	 */
	@Sql(
		"SELECT COUNT(1) " +
		"FROM ( " +
		"	SELECT s.sal_kaiin_no " +
		"	FROM sales s " +
		"	WHERE s.company_cd = /*companyCd*/ " +
		"	AND s.office_cd = /*officeCd*/ " +
		"	AND s.sal_head_count != 0 " +
		"	AND s.sal_open_date BETWEEN /*openDate*/ AND /*endDate*/ " +

		//新患
		"	AND EXISTS ( " +
		"		SELECT 1 FROM reservation r  " +
		"		WHERE r.company_cd = /*companyCd*/ " +
		"		AND r.office_cd = /*officeCd*/ " +
		"		AND r.medical_detail_kbn = '1' " +	//新患(1)
		"		AND r.company_cd = s.company_cd " +
		"		AND r.sal_office_cd = s.office_cd " +
		"		AND r.sal_term_id = s.sal_term_id " +
		"		AND r.sales_no = s.sales_no " +
		"	) " +

		//交通事故(自賠責)以外
		"	AND NOT EXISTS ( " +
		"		SELECT 1 FROM sales_details sd " +
		"		WHERE sd.company_cd = /*companyCd*/ " +
		"		AND sd.office_cd = /*officeCd*/ " +
		"		AND COALESCE(sd.medical_kbn, '0') = '3' " +	//交通事故(自賠責)(3)
		"		AND sd.company_cd = s.company_cd " +
		"		AND sd.office_cd = s.office_cd " +
		"		AND sd.sad_term_id = s.sal_term_id " +
		"		AND sd.sales_no = s.sales_no " +
		"	) " +

		//コースチケット(1)
		"	AND EXISTS ( " +
		"		SELECT 1 FROM sales_details sd " +
		"		WHERE sd.company_cd = /*companyCd*/ " +
		"		AND sd.office_cd = /*officeCd*/ " +
		"		AND sd.sad_ticket_kbn = '1' " +			//コースチケット(1)
		"		AND sd.company_cd = s.company_cd " +
		"		AND sd.office_cd = s.office_cd " +
		"		AND sd.sad_term_id = s.sal_term_id " +
		"		AND sd.sales_no = s.sales_no " +
		"	) " +

		//返品以外
		"	AND COALESCE(s.sal_returned_resheet_no, 0) = 0 " +
		"	AND NOT EXISTS ( " +
		"		SELECT 1 FROM sales s2 " +
		"		WHERE s2.company_cd = /*companyCd*/ " +
		"		AND s2.office_cd = /*officeCd*/ " +
		"		AND s2.company_cd = s.company_cd " +
		"		AND s2.sal_returned_office_cd = s.office_cd " +
		"		AND s2.sal_returned_term_id = s.sal_term_id " +
		"		AND s2.sal_returned_resheet_no = s.sales_no " +
		"	) " +

		//売掛金支払を除く
		"	AND NOT EXISTS ( " +
		"		SELECT 1 " +
		"		FROM hire_purchase_details hpd " +
		"		WHERE hpd.company_cd = /*companyCd*/ " +
		"		AND hpd.office_cd = /*officeCd*/ " +
		"		AND hpd.company_cd = s.company_cd " +
		"		AND hpd.receivable_office_cd = s.office_cd " +
		"		AND hpd.receivable_term_id = s.sal_term_id " +
		"		AND hpd.receivable_sales_no = s.sales_no " +
		"	) " +
		"	AND NOT EXISTS ( " +
		"		SELECT 1 " +
		"		FROM hire_purchase_import_details hpid " +
		"		WHERE hpid.company_cd = /*companyCd*/ " +
		"		AND hpid.office_cd = /*officeCd*/ " +
		"		AND hpid.company_cd = s.company_cd " +
		"		AND hpid.receivable_office_cd = s.office_cd " +
		"		AND hpid.receivable_term_id = s.sal_term_id " +
		"		AND hpid.receivable_sales_no = s.sales_no " +
		"	) " +
		"	GROUP BY s.sal_kaiin_no " +	//会員番号でユニーク
		") t "
		)
	@Arguments( { "companyCd", "officeCd", "openDate", "endDate" })
	public Long selectVisitorCountCaliOtherNewDiseaseCourseTickets( Integer companyCd, Integer officeCd, Date openDate, Date endDate);

	/**
	 * 指定された店舗の売上金額[交通事故(自賠責)以外][新患][コースチケット購入] 取得
	 * @author a.satou
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param number
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
			"SELECT SUM(COALESCE(sd.sad_sale_proceeds, 0)) " +
			"FROM sales s  " +

			"INNER JOIN sales_details sd " +
			"ON sd.company_cd = /*companyCd*/ " +
			"AND sd.office_cd = /*officeCd*/ " +
			"AND sd.sad_ticket_kbn = '1'" +			//コースチケット(1)
			"AND sd.company_cd = s.company_cd " +
			"AND sd.office_cd = s.office_cd " +
			"AND sd.sad_term_id = s.sal_term_id " +
			"AND sd.sales_no = s.sales_no " +

			"WHERE s.company_cd = /*companyCd*/ " +
			"AND s.office_cd = /*officeCd*/ " +
			"AND s.sal_head_count != 0 " +
			"AND s.sal_open_date BETWEEN /*openDate*/ AND /*endDate*/ " +

			//新患
			"AND EXISTS ( " +
			"	SELECT 1 FROM reservation r " +
			"	WHERE r.company_cd = /*companyCd*/ " +
			"	AND r.office_cd = /*officeCd*/ " +
			"	AND r.medical_detail_kbn = '1' " +	//新患(1)
			"	AND r.company_cd = s.company_cd " +
			"	AND r.sal_office_cd = s.office_cd " +
			"	AND r.sal_term_id = s.sal_term_id " +
			"	AND r.sales_no = s.sales_no " +
			") " +

			//交通事故(自賠責)以外
			"AND NOT EXISTS ( " +
			"	SELECT 1 FROM sales_details sd " +
			"	WHERE sd.company_cd = /*companyCd*/ " +
			"	AND sd.office_cd = /*officeCd*/ " +
			"	AND COALESCE(sd.medical_kbn, '0') = '3' " +	//交通事故(自賠責)(3)
			"	AND sd.company_cd = s.company_cd " +
			"	AND sd.office_cd = s.office_cd " +
			"	AND sd.sad_term_id = s.sal_term_id " +
			"	AND sd.sales_no = s.sales_no " +
			") " +

			//返品以外
			"AND COALESCE(s.sal_returned_resheet_no, 0) = 0 " +
			"AND NOT EXISTS ( " +
			"	SELECT 1 FROM sales s2 " +
			"	WHERE s2.company_cd = /*companyCd*/ " +
			"	AND s2.office_cd = /*officeCd*/ " +
			"	AND s2.company_cd = s.company_cd " +
			"	AND s2.sal_returned_office_cd = s.office_cd " +
			"	AND s2.sal_returned_term_id = s.sal_term_id " +
			"	AND s2.sal_returned_resheet_no = s.sales_no " +
			") " +

			//売掛金支払を除く
			"AND NOT EXISTS ( " +
			"	SELECT 1 " +
			"	FROM hire_purchase_details hpd " +
			"	WHERE hpd.company_cd = /*companyCd*/ " +
			"	AND hpd.office_cd = /*officeCd*/ " +
			"	AND hpd.company_cd = s.company_cd " +
			"	AND hpd.receivable_office_cd = s.office_cd " +
			"	AND hpd.receivable_term_id = s.sal_term_id " +
			"	AND hpd.receivable_sales_no = s.sales_no " +
			") " +
			"AND NOT EXISTS ( " +
			"	SELECT 1 " +
			"	FROM hire_purchase_import_details hpid " +
			"	WHERE hpid.company_cd = /*companyCd*/ " +
			"	AND hpid.office_cd = /*officeCd*/ " +
			"	AND hpid.company_cd = s.company_cd " +
			"	AND hpid.receivable_office_cd = s.office_cd " +
			"	AND hpid.receivable_term_id = s.sal_term_id " +
			"	AND hpid.receivable_sales_no = s.sales_no " +
			") "
		)
	@Arguments( { "companyCd", "officeCd", "openDate", "endDate" })
	public Long selectMonthlySalesAmountCaliOtherNewDiseaseCourseTickets(Integer companyCd, Integer officeCd, Date openDate, Date endDate);

	/**
	 * 月別売上集計.来店客数[交通事故(自賠責)以外] 取得
	 * @author a.satou
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
			"SELECT COUNT(1) " +
			"FROM ( " +
			"	SELECT s.sal_kaiin_no " +
			"	FROM sales s " +
			"	WHERE s.company_cd = /*companyCd*/ " +
			"	AND s.office_cd = /*officeCd*/ " +
			"	AND s.sal_head_count != 0 " +
			"	AND s.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +

			//交通事故(自賠責)以外
			"	AND NOT EXISTS ( " +
			"		SELECT 1 FROM sales_details sd " +
			"		WHERE sd.company_cd = /*companyCd*/ " +
			"		AND sd.office_cd = /*officeCd*/ " +
			"		AND COALESCE(sd.medical_kbn, '0') = '3' " +	//交通事故(自賠責)(3)
			"		AND sd.company_cd = s.company_cd " +
			"		AND sd.office_cd = s.office_cd " +
			"		AND sd.sad_term_id = s.sal_term_id " +
			"		AND sd.sales_no = s.sales_no " +
			"	) " +

			//返品以外
			"	AND COALESCE(s.sal_returned_resheet_no, 0) = 0 " +
			"	AND NOT EXISTS ( " +
			"		SELECT 1 FROM sales s2 " +
			"		WHERE s2.company_cd = /*companyCd*/ " +
			"		AND s2.office_cd = /*officeCd*/ " +
			"		AND s2.company_cd = s.company_cd " +
			"		AND s2.sal_returned_office_cd = s.office_cd " +
			"		AND s2.sal_returned_term_id = s.sal_term_id " +
			"		AND s2.sal_returned_resheet_no = s.sales_no " +
			"	) " +

			//売掛金支払を除く
			"	AND NOT EXISTS ( " +
			"		SELECT 1 " +
			"		FROM hire_purchase_details hpd " +
			"		WHERE hpd.company_cd = /*companyCd*/ " +
			"		AND hpd.office_cd = /*officeCd*/ " +
			"		AND hpd.company_cd = s.company_cd " +
			"		AND hpd.receivable_office_cd = s.office_cd " +
			"		AND hpd.receivable_term_id = s.sal_term_id " +
			"		AND hpd.receivable_sales_no = s.sales_no " +
			"	) " +
			"	AND NOT EXISTS ( " +
			"		SELECT 1 " +
			"		FROM hire_purchase_import_details hpid " +
			"		WHERE hpid.company_cd = /*companyCd*/ " +
			"		AND hpid.office_cd = /*officeCd*/ " +
			"		AND hpid.company_cd = s.company_cd " +
			"		AND hpid.receivable_office_cd = s.office_cd " +
			"		AND hpid.receivable_term_id = s.sal_term_id " +
			"		AND hpid.receivable_sales_no = s.sales_no " +
			"	) " +
			"	GROUP BY s.sal_kaiin_no " +							//会員番号でユニーク
			") t "
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectMonthlyVisitorCountCaliOther(Integer companyCd, Integer officeCd, Date startDate, Date endDate);

	/**
	 * 指定された店舗の来店客数集計 取得
	 * @author a.satou
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param number
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
		"SELECT " +
				"COUNT(1) AS sal_head_count " +
		"FROM( " +
			//当月内(プラス予備日)に来院数
			"SELECT DISTINCT sal.sal_kaiin_no " +
			"FROM sales sal " +
			"WHERE company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND sal_open_date BETWEEN /*startDate*/ AND /*endDate*/  ::date + (SELECT preliminary_days FROM pos_system_manage WHERE company_cd = /*companyCd*/ AND office_cd = /*officeCd*/ ) " +
				"AND sal_kaiin_no IS NOT NULL " +
				"AND NOT EXISTS ( " +
				//返品元を除く
				"    SELECT 1 " +
				"    FROM sales s " +
				"    WHERE s.company_cd = /*companyCd*/ " +
				"       AND s.office_cd = /*officeCd*/ " +
//				"       AND s.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"       AND s.company_cd = sal.company_cd " +
				"       AND s.sal_returned_office_cd = sal.office_cd " +
				"       AND s.sal_returned_term_id = sal.sal_term_id " +
				"       AND s.sal_returned_resheet_no = sal.sales_no) " +
				"AND COALESCE(sal_returned_resheet_no, 0) = 0 " +  //返品以外
				"AND sal_head_count > 0 " +  // 売掛金支払・チケット解約を除く

				//売掛金支払を除く
				"AND NOT EXISTS ( " +
				"	SELECT 1 " +
				"	FROM hire_purchase_details hpd " +
				"	WHERE hpd.company_cd = /*companyCd*/ " +
				"	AND hpd.office_cd = /*officeCd*/ " +
				"	AND hpd.company_cd = sal.company_cd " +
				"	AND hpd.receivable_office_cd = sal.office_cd " +
				"	AND hpd.receivable_term_id = sal.sal_term_id " +
				"	AND hpd.receivable_sales_no = sal.sales_no " +
				") " +
				"AND NOT EXISTS ( " +
				"	SELECT 1 " +
				"	FROM hire_purchase_import_details hpid " +
				"	WHERE hpid.company_cd = /*companyCd*/ " +
				"	AND hpid.office_cd = /*officeCd*/ " +
				"	AND hpid.company_cd = sal.company_cd " +
				"	AND hpid.receivable_office_cd = sal.office_cd " +
				"	AND hpid.receivable_term_id = sal.sal_term_id " +
				"	AND hpid.receivable_sales_no = sal.sales_no " +
				") " +
			"GROUP BY sal_kaiin_no " +
			"HAVING SUM(sal_head_count) = /*number*/ " +
			") count "
		)
	@Arguments( { "companyCd", "officeCd", "number", "startDate", "endDate" })
	public Long selectVisitorCount(Integer companyCd, Integer officeCd, Integer number, Date startDate, Date endDate);

	/**
	 * 指定された店舗の来店客数[再診・再来]リピート数 集計 取得
	 * @author a.satou
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param number
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
		"SELECT COUNT(1) AS visitor_count_new_sairai_head " +
		"FROM( " +
			"SELECT sal.sal_kaiin_no, SUM(sal.sal_head_count) AS cnt " +
			"FROM sales sal " +
			"WHERE sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
			"AND EXISTS ( " +
				//当月に来院された再診患者
				"SELECT 1 " +
				"FROM reservation r " +
				"WHERE r.company_cd = /*companyCd*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"AND sal_kaiin_no IS NOT NULL " +
				"AND r.company_cd = sal.company_cd " +
				"AND r.sal_office_cd = sal.office_cd " +
				"AND r.sal_term_id = sal.sal_term_id " +
				"AND r.sales_no = sal.sales_no " +
				"AND r.medical_detail_kbn IN ('2', '3')) " +
			"AND NOT EXISTS ( " +
				//返品元を除く
				"SELECT 1 " +
				"FROM sales s " +
				"WHERE s.company_cd = /*companyCd*/  " +
				"AND s.office_cd = /*officeCd*/  " +
//				"AND s.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"AND s.company_cd = sal.company_cd  " +
				"AND s.sal_returned_office_cd = sal.office_cd " +
				"AND s.sal_returned_term_id = sal.sal_term_id " +
				"AND s.sal_returned_resheet_no = sal.sales_no) " +
			"AND COALESCE(sal_returned_resheet_no, 0) = 0 " +	// 返品以外
			"AND sal_head_count > 0 " +							// 売掛金支払・チケット解約を除く
			"GROUP BY sal.sal_kaiin_no " +
		") a " +
		"WHERE cnt = /*number*/ "
		)
	@Arguments( { "companyCd", "officeCd", "number", "startDate", "endDate" })
	public Long selectVisitorCountRepeatedAgain(Integer companyCd, Integer officeCd, Integer number, Date startDate, Date endDate);

	/**
	 * 指定された店舗の1ヶ月前/2ヶ月前/3ヶ月前 来店客数集計 取得
	 * @author a.satou
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
		"SELECT COUNT(1) AS sal_head_count " +
		"FROM( " +
			//当月内(プラス予備日)に来院数
			"SELECT DISTINCT sal.sal_kaiin_no " +
			"FROM sales sal " +
			"WHERE company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND sal_open_date BETWEEN /*startDate*/ AND /*endDate*/  ::date + (SELECT preliminary_days FROM pos_system_manage WHERE company_cd = /*companyCd*/ AND office_cd = /*officeCd*/ ) " +
				"AND sal_kaiin_no IS NOT NULL " +
				"AND NOT EXISTS ( " +
					//返品元を除く
				"    SELECT 1 " +
				"    FROM sales s " +
				"    WHERE s.company_cd = /*companyCd*/ " +
				"       AND s.office_cd = /*officeCd*/ " +
//				"       AND s.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"       AND s.company_cd = sal.company_cd " +
				"       AND s.sal_returned_office_cd = sal.office_cd " +
				"       AND s.sal_returned_term_id = sal.sal_term_id " +
				"       AND s.sal_returned_resheet_no = sal.sales_no) " +
				"AND COALESCE(sal_returned_resheet_no, 0) = 0 " +  //返品以外
				"AND sal_head_count > 0 " +  // 売掛金支払・チケット解約を除く
				"GROUP BY sal_kaiin_no " +
			") count "
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectVisitorCountMonthAgo(Integer companyCd, Integer officeCd, Date startDate, Date endDate);

	/**
	 * 指定された店舗の1ヶ月前/2ヶ月前/3ヶ月前 継続来店客数集計 取得
	 * @author a.satou
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param number
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
		"SELECT COUNT(1) AS sal_head_count " +
		"FROM( " +
			//当月内(プラス予備日)に来院数
			"SELECT DISTINCT sal.sal_kaiin_no " +
			"FROM sales sal " +
			"WHERE company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND sal_open_date BETWEEN /*startDate*/ AND /*endDate*/  ::date + (SELECT preliminary_days FROM pos_system_manage WHERE company_cd = /*companyCd*/ AND office_cd = /*officeCd*/ ) " +
				"AND sal_kaiin_no IS NOT NULL " +
				"AND NOT EXISTS ( " +
					//返品元を除く
				"    SELECT 1 " +
				"    FROM sales s " +
				"    WHERE s.company_cd = /*companyCd*/ " +
				"       AND s.office_cd = /*officeCd*/ " +
//				"       AND s.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"       AND s.company_cd = sal.company_cd " +
				"       AND s.sal_returned_office_cd = sal.office_cd " +
				"       AND s.sal_returned_term_id = sal.sal_term_id " +
				"       AND s.sal_returned_resheet_no = sal.sales_no) " +
				"AND COALESCE(sal_returned_resheet_no, 0) = 0 " +  //返品以外
				"AND sal_head_count > 0 " +  // 売掛金支払・チケット解約を除く
				"AND sal_kaiin_no IN(SELECT DISTINCT sal.sal_kaiin_no " +
						"FROM sales sal " +
						"WHERE company_cd = /*companyCd*/ " +
							"AND office_cd = /*officeCd*/ " +
							"AND sal_open_date BETWEEN /*agoStartDate*/ AND /*agoEndDate*/  ::date + (SELECT preliminary_days FROM pos_system_manage WHERE company_cd = /*companyCd*/ AND office_cd = /*officeCd*/ ) " +
							"AND sal_kaiin_no IS NOT NULL " +
							"AND NOT EXISTS ( " +
								//返品元を除く
							    "SELECT 1 " +
							    "FROM sales s " +
							    "WHERE s.company_cd = /*companyCd*/ " +
							       "AND s.office_cd = /*officeCd*/ " +
//							       "AND s.sal_open_date BETWEEN /*agoStartDate*/ AND /*agoEndDate*/ " +
							       "AND s.company_cd = sal.company_cd " +
							       "AND s.sal_returned_office_cd = sal.office_cd " +
							       "AND s.sal_returned_term_id = sal.sal_term_id " +
							       "AND s.sal_returned_resheet_no = sal.sales_no) " +
							"AND COALESCE(sal_returned_resheet_no, 0) = 0 " +  //返品以外
							"AND sal_head_count > 0 " +  // 売掛金支払・チケット解約を除く
							"GROUP BY sal_kaiin_no)" +
			"GROUP BY sal_kaiin_no " +
			"HAVING SUM(sal_head_count) >= /*number*/ " +
			") count "
		)
	@Arguments( { "companyCd", "officeCd", "number", "startDate", "endDate", "agoStartDate", "agoEndDate" })
	public Long selectVisitorCountMonthContinuousAgo(Integer companyCd, Integer officeCd, Integer number, Date startDate, Date endDate, Date agoStartDate, Date agoEndDate);

	//### 1.19  月別初回来店動機内訳
	/**
	 * 指定された店舗の月別 初回来店動機 集計 取得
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
			"a.* " +
			",b.visit_count_new_disease " +
			",c.visit_count_cali_new_disease " +
		"FROM ( " +
			"SELECT " +
				"chm.company_cd " +
				",ord.office_cd " +
				",chm.hanyou_cd " +
				",chm.item_cd " +
				",chm.item_name " +
				",ord.dsp_order " +
				",ord.dsp_flag " +
				",ord.new_patient_disp_flag " +
				",ord.car_insurance_new_disp_flag " +
			"FROM c_hanyou_mast chm " +
			"INNER JOIN office_raiten_doki ord " +
				"ON ord.company_cd = chm.company_cd " +
				"AND ord.hanyou_cd = chm.hanyou_cd " +
				"AND ord.item_cd = chm.item_cd " +
			"WHERE chm.company_cd = /*companyCd*/ " +
				"AND chm.hanyou_cd = '0000000001' " +
				"AND ord.office_cd = /*officeCd*/ " +
				"AND ord.dsp_flag = true " +
			") a " +
			"LEFT JOIN ( " +
			"SELECT " +
				"a.company_cd " +
				",a.office_cd " +
				",a.kya_douki " +
				",COUNT(1) as visit_count_new_disease " +
			"FROM ( " +
				"SELECT " +
					"s.company_cd " +
					",s.office_cd " +
					",s.kya_douki " +
					",s.sal_kaiin_no " +
				"FROM sales s " +
				"INNER JOIN reservation r " +
					"ON r.company_cd = /*companyCd*/ " +
					"AND r.office_cd = /*officeCd*/ " +
					"AND r.medical_detail_kbn = '1' " + //新患
					"AND r.sal_office_cd = s.office_cd " +
					"AND r.sal_term_id = s.sal_term_id " +
					"AND r.sales_no = s.sales_no " +
				"WHERE s.kya_douki IS NOT NULL " +
				"GROUP BY s.company_cd, s.office_cd, s.kya_douki, s.sal_kaiin_no) a " +
			"GROUP BY a.company_cd, a.office_cd, a.kya_douki " +
			") b " +
			"ON b.company_cd = a.company_cd " +
			"AND b.office_cd = a.office_cd " +
			"AND b.kya_douki = a.item_cd " +
			"LEFT JOIN ( " +
			"SELECT " +
				"a.company_cd " +
				",a.office_cd " +
				",a.kya_douki " +
				",COUNT(1) as visit_count_cali_new_disease " +
			"FROM ( " +
				"SELECT " +
					"s.company_cd " +
					",s.office_cd " +
					",s.kya_douki " +
					",s.sal_kaiin_no " +
				"FROM sales s " +
				"INNER JOIN sales_details sd " +
					"ON sd.company_cd = /*companyCd*/ " +
					"AND sd.office_cd = /*officeCd*/ " +
					"AND sd.medical_kbn = '3' " + //交通事故(自賠責)
					"AND sd.office_cd = s.office_cd " +
					"AND sd.sad_term_id = s.sal_term_id " +
					"AND sd.sales_no = s.sales_no " +
				"WHERE s.kya_douki IS NOT NULL " +
				"GROUP BY s.company_cd, s.office_cd, s.kya_douki, s.sal_kaiin_no) a " +
			"GROUP BY a.company_cd, a.office_cd, a.kya_douki " +
			") c " +
			"ON c.company_cd = a.company_cd " +
			"AND c.office_cd = a.office_cd " +
			"AND c.kya_douki = a.item_cd "
		)
	@Arguments( { "companyCd", "officeCd" })
	public Map<String, Long> selectVisitCountNewDisease(Integer companyCd, Integer officeCd);

	//### 1.20  稼働日数内訳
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

	//### 1.21  日別実費・物販区分集計内訳
	/**
	 * 指定された店舗の日別実費・物販区分集計 取得
	 * @author a.satou
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(
			  " SELECT a.company_cd"
			+       ", /*officeCd*/ as office_cd"
			+       ", a.hanyou_cd"
			+       ", a.item_cd"
			+       ", /*openDate*/ as open_date"
			+       ", a.item_name"
			+       ", a.dsp_order"
			+       ", a.actual_expense_goods_sale_kbn"
			+       ", COALESCE(SUM(b.sad_sale_proceeds_cash), 0) as sales_amount_cash"
			+       ", COALESCE(SUM(b.sad_sale_proceeds_credit), 0) as sales_amount_credit"
			+       ", COALESCE(SUM(b.sad_sale_proceeds), 0) as sales_amount"
			+   " FROM ("
			+         " SELECT g.company_cd"
			+               ", m.hanyou_cd"
			+               ", m.item_cd"
			+               ", m.item_name"
			+               ", m.dsp_order"
			+               ", g.gds_goods_id"
			+               ", g.actual_expense_goods_sale_kbn"
			+           " FROM hanyou_mast m"
			+          " INNER JOIN goods g"
			+             " ON g.actual_expense_goods_sale_kbn = m.item_cd"
			+          " WHERE g.company_cd = /*companyCd*/"
			+            " AND g.actual_expense_goods_sale_kbn IS NOT NULL  "
			+            " AND m.hanyou_cd = '" + HmConst.HCD_ACTUAL_EXPENSE_GOODS_SALE_KBN + "'"
			+        " ) a"
			+   " LEFT JOIN ("
			+              " SELECT s.company_cd"
			+                    ", s.office_cd"
			+                    ", d.sad_goods_id"
			+                    ", d.sad_sale_proceeds_cash"
			+                    ", d.sad_sale_proceeds_credit"
			+                    ", d.sad_sale_proceeds"
			+                " FROM hmma02103_stask_sales_temp s"
			+               " INNER JOIN hmma02103_stask_sales_details_temp d"
			+                  " ON d.company_cd = s.company_cd"
			+                 " AND d.office_cd = s.office_cd"
			+                 " AND d.sad_term_id = s.sal_term_id"
			+                 " AND d.sales_no = s.sales_no"
			+               " WHERE s.company_cd = /*companyCd*/"
			+                 " AND s.office_cd = /*officeCd*/"
			+                 " AND s.sal_open_date = TO_DATE(/*openDate*/, 'YYYYMMDD')"
			+                 " AND s.sal_returned_open_date IS NULL"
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
			+        " ) b"
			+     " ON b.company_cd = a.company_cd"
			+    " AND b.sad_goods_id = a.gds_goods_id"
			+  " GROUP BY"
			+        " a.company_cd"
			+       ", a.hanyou_cd"
			+       ", a.item_cd"
			+       ", a.item_name"
			+       ", a.dsp_order"
			+       ", a.actual_expense_goods_sale_kbn"
			+  " ORDER BY"
			+        " a.dsp_order"
		)
	@Arguments( { "companyCd", "officeCd", "openDate"})
	public List<SalesCtualExpenseGoodsSaleKbnDailySummaryDto> selectActualExpenseGoodsSaleKbn(Integer companyCd, Integer officeCd, String openDate);

	//### 1.22  日別業務商品集計内訳
	/**
	 * 指定された店舗の日別業務商品集計 取得
	 * @author a.satou
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param inOutDate
	 * @param openDate
	 * @return
	 */
	@Sql(
			  " SELECT a.company_cd"
			+       ", a.office_cd"
			+       ", a.gwd_goods_work_id as goodsWorkId"
			+       ", /*openDate*/ as openDate"
			+       ", a.gw_goods_work_name  as goodsWorkName"
			+       ", a.gw_goods_group_work  as goodsGroupWork"
			+       ", a.usage_count_dsp_order"
			+       ", COALESCE(b.goods_out_cnt, 0) as goods_out_cnt"
			+       ", COALESCE(c.sal_head_count, 0) as headCount"
			+   " FROM ("
			+         " SELECT gwd.company_cd"
			+               ", gwd.gwd_goods_work_id"
			+               ", gwd.office_cd"
			+               ", gwd.usage_count_kbn"
			+               ", gwd.usage_count_dsp_order"
			+               ", gw.gw_goods_group_work"
			+               ", gw.gw_goods_work_name"
			+           " FROM goods_work_details gwd"
			+          " INNER JOIN goods_work gw"
			+             " ON gw.company_cd = gwd.company_cd"
			+            " AND gw_goods_work_id = gwd_goods_work_id"
			+          " WHERE gwd.company_cd = /*companyCd*/"
			+            " AND gwd.office_cd = /*officeCd*/"
			+            " AND gwd.usage_count_kbn = true"
			+        " ) a"
			+   " LEFT JOIN ("
			+              " SELECT gio.company_cd"
			+                    ", gio.office_cd"
			+                    ", gio.goods_id"
			+                    ", SUM(gio.goods_out_cnt) goods_out_cnt"
			+                " FROM goods_in_out gio"
			+               " WHERE gio.company_cd = /*companyCd*/"
			+                 " AND gio.office_cd = /*officeCd*/"
			+                 " AND tochar(goods_in_out_date, 'YYYYMMDD') = /*openDate*/"
			+                 " AND gio.goods_out_cnt != 0"
			+               " GROUP BY"
			+                     " gio.company_cd"
			+                    ", gio.office_cd"
			+                    ", gio.goods_id"
			+        " ) b  "
			+     " ON b.company_cd = a.company_cd"
			+    " AND b.office_cd = a.office_cd"
			+    " AND b.goods_id = a.gwd_goods_work_id"
			+   " LEFT JOIN ("
			+              " SELECT s.company_cd"
			+                    ", s.office_cd"
			+                    ", g.goods_work_id"
			+                    ", SUM(s.sal_head_count) AS sal_head_count"
			+                " FROM hmma02103_stask_sales_temp s"
			+               " INNER JOIN ("
			+                           " SELECT s.company_cd"
			+                                 ", s.office_cd"
			+                                 ", s.sad_term_id"
			+                                 ", s.sales_no"
			+                                 ", s.sad_goods_id"
			+                             " FROM hmma02103_stask_sales_details_temp s"
			+                            " WHERE s.company_cd = /*companyCd*/"
			+                              " AND s.office_cd = /*officeCd*/"
			+                              " AND s.sad_open_date = TO_DATE(/*openDate*/, 'YYYYMMDD')"
			+                            " UNION ALL"
			+                           " SELECT t.company_cd"
			+                                 ", t.used_office_cd AS office_cd"
			+                                 ", t.used_term_id AS sad_term_id"
			+                                 ", t.used_sales_no AS sales_no"
			+                                 ", t.goods_id AS sad_goods_id"
			+                             " FROM sales_course_tickets_details t"
			+                            " WHERE t.company_cd = /*companyCd*/"
			+                              " AND t.used_office_cd = /*officeCd*/"
			+                              " AND t.used_kbn = '1'"
			+                              " AND TO_CHAR(t.used_date, 'YYYYMMDD') = /*openDate*/"
			+                     " ) d"
			+                  " ON d.company_cd = s.company_cd"
			+                 " AND d.office_cd = s.office_cd"
			+                 " AND d.sad_term_id = s.sal_term_id"
			+                 " AND d.sales_no = s.sales_no"
			+                " LEFT JOIN ("
			+                           " SELECT gs.company_cd"
			+                                 ", gd.office_cd"
			+                                 ", gs.gds_goods_id"
			+                                 ", gs.gds_goods_name as goods_name"
			+                                 ", gd.gdd_goods_price as goods_price"
			+                                 ", gd.total_time_kbn"
			+                                 ", gs.actual_expense_goods_sale_kbn"
			+                                 ", l.goods_work_id"
			+                             " FROM goods gs"
			+                            " INNER JOIN goods_details gd"
			+                               " ON gd.company_cd = gs.company_cd"
			+                              " AND gd.gdd_goods_id = gs.gds_goods_id"
			+                             " LEFT JOIN goods_work_link l"
			+                               " ON l.company_cd = gd.company_cd"
			+                              " AND l.office_cd = gd.office_cd"
			+                              " AND l.goods_id = gd.gdd_goods_id"
			+                     " ) g"
			+                  " ON g.company_cd = d.company_cd"
			+                 " AND g.office_cd = d.office_cd"
			+                 " AND g.gds_goods_id = d.sad_goods_id"
			+               " WHERE s.company_cd = /*companyCd*/"
			+                 " AND s.office_cd = /*officeCd*/"
			+                 " AND s.sal_open_date = TO_DATE(/*openDate*/, 'YYYYMMDD')"
			+                 " AND s.sal_returned_open_date IS NULL" // 返品を除外
			+               " GROUP BY"
			+                     " s.company_cd"
			+                    ", s.office_cd"
			+                    ", g.goods_work_id"
			+        " ) c"
			+     " ON c.company_cd = a.company_cd"
			+    " AND c.office_cd = a.office_cd"
			+    " AND c.goods_work_id = a.gwd_goods_work_id"
			+  " ORDER BY"
			+        " a.usage_count_dsp_order"
		)
	@Arguments( { "companyCd", "officeCd", "openDate"})
	public List<SalesGoodsWorkDailySummaryDto> selectGoodsWorkDailySummary(Integer companyCd, Integer officeCd, String openDate);

	/**
	 * 業務グループ 取得
	 * @author a.satou
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @return
	 */
	@Sql(
		"SELECT " +
			"gio.goods_group_name " +
		"FROM goods_in_out gio " +
		"WHERE " +
			"gio.company_cd = /*companyCd*/ " +
			"AND gio.office_cd = /*officeCd*/ " +
			"AND gio.goods_group = /*goodsGroup*/ " +
		"GROUP BY gio.goods_group_name "
		)
	@Arguments( { "companyCd", "officeCd", "goodsGroup"})
	public String selectGoodsGroupWorkName(Integer companyCd, Integer officeCd, String goodsGroup);

	//### 1.24  日別担当別売上集計2 治療時間内訳
	/**
	 * 指定された店舗の日別担当別売上集計2 治療時間 取得
	 * @author a.satou
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param tantouId
	 * @param timeDate
	 * @param openDate
	 * @return
	 */
	@Sql(
			  " SELECT CASE WHEN a.reservation_count = 0"
			+             " THEN 0"
			+             " ELSE (a.stay_time / a.reservation_count)" // 平均施術時間を算出
			+        " END :: BIGINT" // 整数化する際に postgreSQL 側で四捨五入を実施
			+   " FROM ("
			+         " SELECT COALESCE(SUM(EXTRACT(epoch FROM r.stay_time)), 0) / 60 AS stay_time" // 分単位に変換
			+               ", COALESCE(COUNT(1), 0) AS reservation_count"
			+           " FROM hmma02103_stask_sales_temp s"
			+          " INNER JOIN hmma02103_stask_reservation_temp r"
			+             " ON r.company_cd = s.company_cd"
			+            " AND r.sal_office_cd = s.office_cd"
			+            " AND r.sal_term_id = s.sal_term_id"
			+            " AND r.sales_no = s.sales_no"
			+          " WHERE s.company_cd = /*companyCd*/"
			+            " AND s.office_cd = /*officeCd*/"
			+            " AND s.sal_ha_user_id = /*tantouId*/"
			+            " AND s.sal_open_date = TO_DATE(/*openDate*/, 'YYYYMMDD')"
			+            " AND NOT r.delete_flag"
			+            " AND EXISTS"
			+                " (" // 商品管理画面で「トータル時間表示」の設定が on の商品のみ、時間計測の対象とする
			+                 " SELECT 1"
			+                   " FROM hmma02103_stask_sales_details_temp d"
			+                  " INNER JOIN goods_details g"
			+                     " ON g.company_cd = d.company_cd"
			+                    " AND g.office_cd = d.office_cd"
			+                    " AND g.gdd_goods_id = d.sad_goods_id"
			+                  " WHERE d.company_cd = s.company_cd"
			+                    " AND d.office_cd = s.office_cd"
			+                    " AND d.sad_term_id = s.sal_term_id"
			+                    " AND d.sales_no = s.sales_no"
			+                    " AND g.total_time_kbn"
			+                    " AND d.sad_ticket_kbn != '1'" // チケットの購入は除外
			+                  " UNION ALL"
			+                 " SELECT 1"
			+                   " FROM sales_course_tickets_details d"
			+                  " INNER JOIN goods_details g"
			+                     " ON g.company_cd = d.company_cd"
			+                    " AND g.office_cd = d.office_cd"
			+                    " AND g.gdd_goods_id = d.goods_id"
			+                  " WHERE d.company_cd = s.company_cd"
			+                    " AND d.used_office_cd = s.office_cd"
			+                    " AND d.used_term_id = s.sal_term_id"
			+                    " AND d.used_sales_no = s.sales_no"
			+                    " AND g.total_time_kbn"
			+                " )"
			+        " ) a"
		)
	@Arguments( { "companyCd", "officeCd", "tantouId", "openDate"})
	public Long selectTreatmentTime(Integer companyCd, Integer officeCd, String tantouId, String openDate);

	//### 消費税グループ別内訳  WHERE条件は 総売上と合わせます
		/**
		 * 店舗ごとの消費税グループ 取得
		 * @param 会社コード
		 * @param オフィスコード
		 * @param 対象日付
		 * @return 消費税グループ と 消費税グループ売上
		 */
	@Sql(
			"SELECT " +
					" sad.consumption_tax_rate AS tax_rate, " +
					" COALESCE(SUM(sad.sad_sale_proceeds), 0) AS tax_rate_sales, " +
					" COALESCE(SUM(sad.consumption_tax), 0) AS tax_rate_tax, " +
					" (COALESCE(SUM(sad.sad_sale_proceeds), 0) - COALESCE(SUM(sad.consumption_tax), 0)) AS tax_rate_no_tax_sales " +
				" FROM " +
					" hmma02103_stask_sales_temp sal " +
				" INNER JOIN hmma02103_stask_sales_details_temp sad " +
					" ON  sad.company_cd = sal.company_cd " +
					" AND sad.sales_no = sal.sales_no " +
					" AND sad.office_cd = sal.office_cd " +
					" AND sad.sad_term_id = sal.sal_term_id " +
				" WHERE " +
					" sal.company_cd = /*companyCd*/ " +
					" AND sal.office_cd = /*officeCd*/ " +
					" AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
					" AND sal.sal_open_date = /*date*/ " +
				" GROUP BY " +
					"sad.consumption_tax_rate"
		)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<Map<String, Object>> selectConsumptionTaxItems( Integer companyCd, Integer officeCd, Timestamp date );

}
