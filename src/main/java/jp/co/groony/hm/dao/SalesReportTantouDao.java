/**
 * 担当ごと帳票
 */
package jp.co.groony.hm.dao;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesReportTantouDto;
import jp.co.groony.hm.dto.SalesStaffGroupDailySummaryDto;

/**
 * 担当ごと帳票出力用 Dao
 *
 * @author abe
 */
@S2Dao(bean=SalesReportTantouDto.class)
public interface SalesReportTantouDao {

	/**
	 * ユーザ職種名 取得
	 * @param 会社コード
	 * @param ユーザID
	 * @return 職種名
	 */
	@Sql(
		"SELECT ur.user_role_name " +
		"FROM hansoku_user hu " +
		"INNER JOIN user_role ur ON ur.company_cd = hu.company_cd AND ur.user_role_cd = hu.user_role_cd " +
		"WHERE " +
			"hu.company_cd=/*companyCd*/ " +
			"AND hu.ha_user_id=/*haUserId*/ "
	)
	@Arguments( { "companyCd", "haUserId" })
	public String selectUserRoleName( Integer companyCd, String haUserId );


//### 7.2  売上データ
	/**
	 * 指定された担当の月次 総売上(社販は除く) 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(ss.sale_proceeds), 0) AS total_sale_proceeds " +
		"FROM " +
		"( " +
			// 社販以外
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date " +
				",COALESCE(SUM(sas.sale_proceeds - sas.sale_proceeds_charge),0) AS sale_proceeds " +
			"FROM " +
				"sales sal " +

			"INNER JOIN sales_staff sas " +
				"ON sas.company_cd = sal.company_cd " +
				"AND sas.office_cd = sal.office_cd " +
				"AND sas.term_id = sal.sal_term_id " +
				"AND sas.sales_no = sal.sales_no " +
				"AND sas.ha_user_id = /*haUserId*/ " +
				"AND sas.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND sas.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false	" +		// 社販：false
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date " +

			"UNION ALL " +

			// 社販
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date, " +
				"COALESCE(SUM(sad.sad_sale_proceeds),0) AS sale_proceeds " +
			"FROM " +
				"sales sal " +
			"INNER JOIN sales_details sad " +
				"ON sad.company_cd = sal.company_cd " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = true	" +		// 社販：true
				"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date " +
		") ss "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public Long selectTotalSalesMonths( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );

	/**
	 * 指定された担当の月次 総売上(社販は除く) 消費税取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(ss.consumption_tax), 0) AS consumption_tax " +
		"FROM " +
		"( " +
			// 社販以外
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date " +
				",COALESCE(SUM(sast.consumption_tax),0) AS consumption_tax " +
			"FROM " +
				"sales sal " +

			"INNER JOIN sales_staff sas " +
				"ON sas.company_cd = sal.company_cd " +
				"AND sas.office_cd = sal.office_cd " +
				"AND sas.term_id = sal.sal_term_id " +
				"AND sas.sales_no = sal.sales_no " +
				"AND sas.ha_user_id = /*haUserId*/ " +
				"AND sas.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND sas.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
			"INNER JOIN sales_staff_tax sast ON " +
				" sas.company_cd = sast.company_cd " +
				"AND sas.office_cd = sast.office_cd " +
				"AND sas.term_id = sast.term_id " +
				"AND sas.sales_staff_no = sast.sales_staff_no " +
				"AND sas.regist_kbn = sast.regist_kbn " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false	" +		// 社販：false
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date " +

			"UNION ALL " +

			// 社販
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date, " +
				"COALESCE(SUM(sadt.consumption_tax),0) AS consumption_tax " +
			"FROM " +
				"sales sal " +
			"INNER JOIN sales_details sad " +
				"ON sad.company_cd = sal.company_cd " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
			"INNER JOIN sales_details_tax sadt ON " +
				" sad.company_cd = sadt.company_cd " +
				" AND sad.office_cd = sadt.office_cd " +
				" AND sad.sad_term_id = sadt.term_id " +
				" AND sad.sales_no = sadt.sales_no " +
				" AND sad.sales_details_no = sadt.sales_details_no " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = true	" +		// 社販：true
				"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date " +
		") ss "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public Long selectTotalSalesTaxMonths( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );


	/**
	 * 指定された担当の月次 総客数 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総客数
	 */
	@Sql(	"SELECT " +
			"COALESCE(SUM(CASE WHEN total_sales.company_cd IS NOT NULL OR company_sales.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS salesvisitorcount " +//売上客数
		"FROM " +
			"sales salkey " +
		//総売上(社販除く)
		"LEFT JOIN( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +
			"INNER JOIN " +
				"sales_staff ss " +
			"ON " +
				"ss.company_cd = sal.company_cd " +
				"AND ss.office_cd = sal.office_cd " +
				"AND ss.term_id = sal.sal_term_id " +
				"AND ss.sales_no = sal.sales_no " +
				"AND ss.ha_user_id = /*haUserId*/ " +
				"AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND ss.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
			"WHERE " +
				"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false	" +		// 社販：false
				"AND sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") total_sales " +
		"ON " +
			"salkey.company_cd = total_sales.company_cd " +
			"AND salkey.office_cd = total_sales.office_cd " +
			"AND salkey.sal_term_id = total_sales.sal_term_id " +
			"AND salkey.sales_no = total_sales.sales_no " +
		//社販
		"LEFT JOIN( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +
			"WHERE " +
				"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = true	" +		// 社販：true
				"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"AND EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"sales_details sad " +
					"WHERE " +
						"sad.company_cd = sal.company_cd " +
						"AND sad.sales_no = sal.sales_no " +
						"AND sad.office_cd = sal.office_cd " +
						"AND sad.sad_term_id = sal.sal_term_id " +
				") " +
				"AND sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") company_sales " +
		"ON " +
			"company_sales.company_cd = salkey.company_cd " +
			"AND company_sales.office_cd = salkey.office_cd " +
			"AND company_sales.sal_term_id = salkey.sal_term_id " +
			"AND company_sales.sales_no = salkey.sales_no " +
		"WHERE " +
			"salkey.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND salkey.company_cd = /*companyCd*/ " +
			"AND salkey.office_cd = /*officeCd*/ " +
			"AND salkey.sal_ha_user_id = /*haUserId*/ " +
			"AND salkey.sal_open_date >= /*startDate*/ " +
			"AND salkey.sal_open_date <= /*endDate*/ " +
		"")
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public Long selectTotalSalesCustomerCount( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );


	/**
	 * 指定された担当の月次 総割引額 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総割引金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(ss.discount), 0) AS total_discount " +
		"FROM " +
		"( " +
			// 社販以外
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date, " +
				"COALESCE(SUM(sas.discount),0) AS discount " +
			"FROM " +
				"sales sal " +

			"INNER JOIN sales_staff sas " +
				"ON sas.company_cd = sal.company_cd " +
				"AND sas.office_cd = sal.office_cd " +
				"AND sas.term_id = sal.sal_term_id " +
				"AND sas.sales_no = sal.sales_no " +
				"AND sas.ha_user_id = /*haUserId*/ " +
				"AND sas.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND sas.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false	" +		// 社販：false
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date " +

			"UNION ALL " +

			// 社販
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date, " +
				"COALESCE(SUM(sal.sal_discount_all),0) AS discount " +
			"FROM " +
				"sales sal " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = true	" +		// 社販：true
				"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date " +
		") ss "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public Long selectTotalSalesDiscount( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );


	/**
	 * 指定された担当の月次 売掛金残 取得
	 * @param 会社コード
	 * @param 対象日付
	 * @param 担当ユーザID
	 * @return 売掛金残額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM( " +
				"  (CASE WHEN hpd2.hp_round_no = 1 THEN hpd2.receivable ELSE 0 END) " +
				"- (CASE WHEN date_trunc('day', hpd2.receivable_date) <= date_trunc('day',CAST(/*date*/ AS timestamp)) THEN " +
				"(hpd2.receivable_cash + hpd2.receivable_credit + hpd2.receivable_ticket + hpd2.receivable_remittance + hpd2.receivable_transfer + hpd2.receivable_change) ELSE 0 END) " +
			"), 0) AS total_receivable " +
		"FROM " +
		"( " +
			"SELECT DISTINCT " +
				"hpd.*, ss.ha_user_id, sa.sal_open_date " +
			"FROM " +
				"hire_purchase_details hpd " +
			"INNER JOIN sales sa " +
				"ON sa.company_cd = hpd.company_cd " +
				"AND sa.office_cd = hpd.office_cd " +
				"AND sa.sal_term_id = hpd.term_id " +
				"AND sa.sales_no = hpd.sales_no " +
				"AND sa.sal_open_date <= date_trunc('day',CAST(/*date*/ AS timestamp)) " + 	// 指定日以降に発生する売掛金を除外
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +			// 返品伝票区分(購入データ) 返品は除く
			"INNER JOIN sales_staff ss " +
				"ON ss.company_cd = sa.company_cd " +
				"AND ss.office_cd = sa.office_cd " +
				"AND ss.term_id = sa.sal_term_id " +
				"AND ss.sales_no = sa.sales_no " +
				"AND ss.ha_user_id = /*haUserId*/ " +	// 施術担当者ID
				"AND ss.allotment_rate > 0 " + 			// 配分率
				"AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND ss.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
			"WHERE " +
				"hpd.company_cd = /*companyCd*/ " +
				"AND hpd.office_cd = /*officeCd*/" +
		") hpd2 "
	)
	@Arguments( { "companyCd", "officeCd", "date", "haUserId" })
	public Long selectTotalSalesReceivable( Integer companyCd, Integer officeCd, Timestamp date, String haUserId );


//###  7.3  チケット利用
	/**
	 * 指定された担当の月次 総チケット利用額 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総チケット利用額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(course.course_sale_proceeds),0) + COALESCE(SUM(charge.charge_sale_proceeds),0) AS ticket_sale_used " +

			"FROM " +
			"( " +
				// 売上キーを抽出
				"SELECT " +
					"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				"FROM " +
					"sales sa " +

				"WHERE " +
					"sa.company_cd = /*companyCd*/ " +
					"AND sa.office_cd = /*officeCd*/ " +
					"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sa.sal_open_date >= /*startDate*/ " +
					"AND sa.sal_open_date <= /*endDate*/ " +
				"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			") salkey " +

			"LEFT JOIN " +
			"( " +
				// コースチケット
				"SELECT " +
					"ss.company_cd, ss.office_cd, ss.term_id, ss.sales_no " +
					", ss.sale_proceeds AS course_sale_proceeds " +

				"FROM " +
					"sales_course_tickets_details sctd " +

				"INNER JOIN sales_staff ss " +
					"ON ss.company_cd = sctd.company_cd " +
					"AND ss.office_cd = sctd.used_office_cd " +
					"AND ss.term_id = sctd.used_term_id " +
					"AND ss.sales_no = sctd.used_sales_no " +
					"AND sales_details_no IS NULL " +
					"AND ss.ha_user_id = /*haUserId*/ " +	// 施術担当者ID
					"AND ss.allotment_rate > 0 " +			// 配分率

				"WHERE " +
					"sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
					"AND sctd.company_cd = /*companyCd*/ " +
					"AND sctd.used_office_cd = /*officeCd*/ " +		// 利用した店舗コード
			") course " +
				"ON course.company_cd = salkey.company_cd " +
				"AND course.office_cd = salkey.office_cd " +
				"AND course.term_id = salkey.sal_term_id " +
				"AND course.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// チャージチケット
				"SELECT " +
					"ss.company_cd, ss.office_cd, ss.term_id, ss.sales_no " +
					", ss.sale_proceeds_charge AS charge_sale_proceeds " +

				"FROM " +
					"sales_charge_tickets_used_history sctuh " +

				"INNER JOIN sales_staff ss " +
					"ON ss.company_cd = sctuh.company_cd " +
					"AND ss.office_cd = sctuh.office_cd " +
					"AND ss.term_id = sctuh.term_id " +
					"AND ss.sales_no = sctuh.sales_no " +
					"AND ss.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
					"AND ss.allotment_rate > 0 " +				// 配分率

				"WHERE " +
					"sctuh.company_cd = /*companyCd*/ " +
					"AND sctuh.office_cd = /*officeCd*/ " +
					"AND sctuh.returned_flg = false " +
			") charge " +
				"ON charge.company_cd = salkey.company_cd " +
				"AND charge.office_cd = salkey.office_cd " +
				"AND charge.term_id = salkey.sal_term_id " +
				"AND charge.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public Long selectTotalSalesUsedTicket( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );


	/**
	 * 指定された担当の月次 指名あり 総チケット利用額 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総チケット利用額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(course.course_sale_proceeds),0) + COALESCE(SUM(charge.charge_sale_proceeds),0) AS ticket_sale_used " +

			"FROM " +
			"( " +
				// 売上キーを抽出
				"SELECT " +
					"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				"FROM " +
					"sales sa " +

				"INNER JOIN reservation rsv " +
					"ON rsv.company_cd = sa.company_cd " +
					"AND rsv.sal_office_cd = sa.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sa.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sa.sales_no " + 			// 会計したレシート番号

				"INNER JOIN reservation_staff rss " +
					"ON rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +			// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +				// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.nominate_flg = true " +				// 指名フラグ:true(指名)
					"AND rss.ha_user_id = /*haUserId*/ " +			// 施術担当者ID

				"WHERE " +
					"sa.company_cd = /*companyCd*/ " +
					"AND sa.office_cd = /*officeCd*/ " +
					"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sa.sal_open_date >= /*startDate*/ " +
					"AND sa.sal_open_date <= /*endDate*/ " +
				"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			") salkey " +

			"LEFT JOIN " +
			"( " +
				// コースチケット
				"SELECT " +
					"ss.company_cd, ss.office_cd, ss.term_id, ss.sales_no " +
					", ss.sale_proceeds AS course_sale_proceeds " +

				"FROM " +
					"sales_course_tickets_details sctd " +

				"INNER JOIN sales_staff ss " +
					"ON ss.company_cd = sctd.company_cd " +
					"AND ss.office_cd = sctd.used_office_cd " +
					"AND ss.term_id = sctd.used_term_id " +
					"AND ss.sales_no = sctd.used_sales_no " +
					"AND sales_details_no IS NULL " +
					"AND ss.ha_user_id = /*haUserId*/ " +	// 施術担当者ID
					"AND ss.allotment_rate > 0 " +			// 配分率

				"WHERE " +
					"sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
					"AND sctd.company_cd = /*companyCd*/ " +
					"AND sctd.used_office_cd = /*officeCd*/ " +		// 利用した店舗コード
			") course " +
				"ON course.company_cd = salkey.company_cd " +
				"AND course.office_cd = salkey.office_cd " +
				"AND course.term_id = salkey.sal_term_id " +
				"AND course.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// チャージチケット
				"SELECT " +
					"ss.company_cd, ss.office_cd, ss.term_id, ss.sales_no " +
					", ss.sale_proceeds_charge AS charge_sale_proceeds " +

				"FROM " +
					"sales_charge_tickets_used_history sctuh " +

				"INNER JOIN sales_staff ss " +
					"ON ss.company_cd = sctuh.company_cd " +
					"AND ss.office_cd = sctuh.office_cd " +
					"AND ss.term_id = sctuh.term_id " +
					"AND ss.sales_no = sctuh.sales_no " +
					"AND ss.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
					"AND ss.allotment_rate > 0 " +				// 配分率

				"WHERE " +
					"sctuh.company_cd = /*companyCd*/ " +
					"AND sctuh.office_cd = /*officeCd*/ " +
					"AND sctuh.returned_flg = false " +
			") charge " +
				"ON charge.company_cd = salkey.company_cd " +
				"AND charge.office_cd = salkey.office_cd " +
				"AND charge.term_id = salkey.sal_term_id " +
				"AND charge.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public Long selectTotalSalesUsedTicketNominate( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );

	/**
	 * 指定された担当の月次 指名なし 総チケット利用額 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総チケット利用額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(course.course_sale_proceeds),0) + COALESCE(SUM(charge.charge_sale_proceeds),0) AS ticket_sale_used " +

			"FROM " +
			"( " +
				// 売上キーを抽出
				"SELECT " +
					"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				"FROM " +
					"sales sa " +

				"INNER JOIN reservation rsv " +
					"ON rsv.company_cd = sa.company_cd " +
					"AND rsv.sal_office_cd = sa.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sa.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sa.sales_no " + 			// 会計したレシート番号

				"INNER JOIN reservation_staff rss " +
					"ON rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +			// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +				// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.nominate_flg = false " +				// 指名フラグ:false(指名なし)
					"AND rss.ha_user_id = /*haUserId*/ " +			// 施術担当者ID

				"WHERE " +
					"sa.company_cd = /*companyCd*/ " +
					"AND sa.office_cd = /*officeCd*/ " +
					"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sa.sal_open_date >= /*startDate*/ " +
					"AND sa.sal_open_date <= /*endDate*/ " +
				"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			") salkey " +

			"LEFT JOIN " +
			"( " +
				// コースチケット
				"SELECT " +
					"ss.company_cd, ss.office_cd, ss.term_id, ss.sales_no " +
					", ss.sale_proceeds AS course_sale_proceeds " +

				"FROM " +
					"sales_course_tickets_details sctd " +

				"INNER JOIN sales_staff ss " +
					"ON ss.company_cd = sctd.company_cd " +
					"AND ss.office_cd = sctd.used_office_cd " +
					"AND ss.term_id = sctd.used_term_id " +
					"AND ss.sales_no = sctd.used_sales_no " +
					"AND sales_details_no IS NULL " +
					"AND ss.ha_user_id = /*haUserId*/ " +	// 施術担当者ID
					"AND ss.allotment_rate > 0 " +			// 配分率

				"WHERE " +
					"sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
					"AND sctd.company_cd = /*companyCd*/ " +
					"AND sctd.used_office_cd = /*officeCd*/ " +		// 利用した店舗コード
			") course " +
				"ON course.company_cd = salkey.company_cd " +
				"AND course.office_cd = salkey.office_cd " +
				"AND course.term_id = salkey.sal_term_id " +
				"AND course.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// チャージチケット
				"SELECT " +
					"ss.company_cd, ss.office_cd, ss.term_id, ss.sales_no " +
					", ss.sale_proceeds_charge AS charge_sale_proceeds " +

				"FROM " +
					"sales_charge_tickets_used_history sctuh " +

				"INNER JOIN sales_staff ss " +
					"ON ss.company_cd = sctuh.company_cd " +
					"AND ss.office_cd = sctuh.office_cd " +
					"AND ss.term_id = sctuh.term_id " +
					"AND ss.sales_no = sctuh.sales_no " +
					"AND ss.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
					"AND ss.allotment_rate > 0 " +				// 配分率

				"WHERE " +
					"sctuh.company_cd = /*companyCd*/ " +
					"AND sctuh.office_cd = /*officeCd*/ " +
					"AND sctuh.returned_flg = false " +
			") charge " +
				"ON charge.company_cd = salkey.company_cd " +
				"AND charge.office_cd = salkey.office_cd " +
				"AND charge.term_id = salkey.sal_term_id " +
				"AND charge.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public Long selectTotalSalesUsedTicketFree( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );


	/**
	 * 指定された担当の月次 総チケット利用客数 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総チケット利用客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE (SUM (sa.sal_head_count) ,0) AS ticket_sale_used " +
		"FROM " +
		"( " +
			// コースチケット
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			"FROM " +
				"sales sa " +

			"INNER JOIN sales_course_tickets_details sctd " +
				"ON sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
				"AND sctd.company_cd = sa.company_cd " +
				"AND sctd.used_office_cd = sa.office_cd " + 	// 利用した店舗コード
				"AND sctd.used_term_id = sa.sal_term_id " +		// 利用した端末ID
				"AND sctd.used_sales_no = sa.sales_no " +		// 利用したレシート番号

			"INNER JOIN sales_staff ss " +
				"ON ss.company_cd = sa.company_cd " +
				"AND ss.office_cd = sa.office_cd " +
				"AND ss.term_id = sa.sal_term_id " +
				"AND ss.sales_no = sa.sales_no " +
				"AND ss.sales_details_no IS NULL " +
				"AND ss.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
				"AND ss.allotment_rate > 0 " +				// 配分率

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_open_date >= /*startDate*/ " +
				"AND sa.sal_open_date <= /*endDate*/ " +

			"UNION " +	// コースチケット と チャージチケットの重複分を取り除く

			// チャージチケット
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			"FROM " +
				"sales sa " +

			"INNER JOIN sales_charge_tickets_used_history sctuh " +
				"ON sctuh.company_cd = sa.company_cd " +
				"AND sctuh.office_cd = sa.office_cd " +
				"AND sctuh.term_id = sa.sal_term_id " +
				"AND sctuh.sales_no = sa.sales_no " +
				"AND sctuh.returned_flg = false " +

			"INNER JOIN sales_staff ss " +
				"ON ss.company_cd = sa.company_cd " +
				"AND ss.office_cd = sa.office_cd " +
				"AND ss.term_id = sa.sal_term_id " +
				"AND ss.sales_no = sa.sales_no " +
				"AND ss.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
				"AND ss.allotment_rate > 0 " +				// 配分率

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_open_date >= /*startDate*/ " +
				"AND sa.sal_open_date <= /*endDate*/ " +
		") salkey " +
		"INNER JOIN sales sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public Long selectTotalSalesUsedTicketCount( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );


	/**
	 * 指定された担当の月次 指名あり 総チケット利用客数 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総チケット利用客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(course.course_head_count),0) + COALESCE(SUM(charge.charge_head_count),0) AS ticket_head_count " +

			"FROM " +
			"( " +
				// 売上キーを抽出
				"SELECT " +
					"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				"FROM " +
					"sales sa " +

				"INNER JOIN reservation rsv " +
					"ON rsv.company_cd = sa.company_cd " +
					"AND rsv.sal_office_cd = sa.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sa.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sa.sales_no " + 			// 会計したレシート番号

				"INNER JOIN reservation_staff rss " +
					"ON rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +			// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +				// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.nominate_flg = true " +				// 指名フラグ:true(指名)
					"AND rss.ha_user_id = /*haUserId*/ " +			// 施術担当者ID

				"WHERE " +
					"sa.company_cd = /*companyCd*/ " +
					"AND sa.office_cd = /*officeCd*/ " +
					"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sa.sal_open_date >= /*startDate*/ " +
					"AND sa.sal_open_date <= /*endDate*/ " +
				"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			") salkey " +

			"LEFT JOIN " +
			"( " +
				// コースチケット
				"SELECT " +
					"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
					",sa.sal_head_count AS course_head_count " +

				"FROM " +
					"sales sa " +

				"INNER JOIN sales_course_tickets_details sctd " +
					"ON sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
					"AND sctd.company_cd = sa.company_cd " +
					"AND sctd.used_office_cd = sa.office_cd " + 	// 利用した店舗コード
					"AND sctd.used_term_id = sa.sal_term_id " +		// 利用した端末ID
					"AND sctd.used_sales_no = sa.sales_no " +		// 利用したレシート番号

				"INNER JOIN sales_staff ss " +
					"ON ss.company_cd = sa.company_cd " +
					"AND ss.office_cd = sa.office_cd " +
					"AND ss.term_id = sa.sal_term_id " +
					"AND ss.sales_no = sa.sales_no " +
					"AND ss.sales_details_no IS NULL " +
					"AND ss.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
					"AND ss.allotment_rate > 0 " +				// 配分率

				"WHERE " +
					"sa.company_cd = /*companyCd*/ " +
					"AND sa.office_cd = /*officeCd*/ " +
					"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sa.sal_open_date >= /*startDate*/ " +
					"AND sa.sal_open_date <= /*endDate*/ " +
			") course " +
				"ON course.company_cd = salkey.company_cd " +
				"AND course.office_cd = salkey.office_cd " +
				"AND course.sal_term_id = salkey.sal_term_id " +
				"AND course.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// チャージチケット
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no , " +
					"COALESCE(SUM(sal.sal_head_count),0) AS charge_head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
					"FROM " +
						"sales sa " +

					"INNER JOIN " +
						"sales_charge_tickets_used_history sctuh " +
					"ON " +
						"sctuh.company_cd = sa.company_cd " +
						"AND sctuh.office_cd = sa.office_cd " +
						"AND sctuh.term_id = sa.sal_term_id " +
						"AND sctuh.sales_no = sa.sales_no " +
						"AND sctuh.returned_flg = false " +

					"INNER JOIN " +
						"sales_staff ss " +
					"ON " +
						"ss.company_cd = sa.company_cd " +
						"AND ss.office_cd = sa.office_cd " +
						"AND ss.term_id = sa.sal_term_id " +
						"AND ss.sales_no = sa.sales_no " +
						"AND ss.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
						"AND ss.allotment_rate > 0 " +				// 配分率

					"WHERE " +
						"sa.company_cd = /*companyCd*/ " +
						"AND sa.office_cd = /*officeCd*/ " +
						"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sa.sal_open_date >= /*startDate*/ " +
						"AND sa.sal_open_date <= /*endDate*/ " +

					"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				") salkey " +

				"INNER JOIN " +
					"sales sal " +
				"ON " +
					"sal.company_cd = salkey.company_cd " +
					"AND sal.office_cd = salkey.office_cd " +
					"AND sal.sal_term_id = salkey.sal_term_id " +
					"AND sal.sales_no = salkey.sales_no " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

			") charge " +
				"ON charge.company_cd = salkey.company_cd " +
				"AND charge.office_cd = salkey.office_cd " +
				"AND charge.sal_term_id = salkey.sal_term_id " +
				"AND charge.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public Long selectTotalSalesUsedTicketNominateCount( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );

	/**
	 * 指定された担当の月次 指名なし 総チケット利用客数 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総チケット利用客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(course.course_head_count),0) + COALESCE(SUM(charge.charge_head_count),0) AS ticket_head_count " +

			"FROM " +
			"( " +
				// 売上キーを抽出
				"SELECT " +
					"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				"FROM " +
					"sales sa " +

				"INNER JOIN reservation rsv " +
					"ON rsv.company_cd = sa.company_cd " +
					"AND rsv.sal_office_cd = sa.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sa.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sa.sales_no " + 			// 会計したレシート番号

				"INNER JOIN reservation_staff rss " +
					"ON rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +			// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +				// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.nominate_flg = false " +				// 指名フラグ:false(指名なし)
					"AND rss.ha_user_id = /*haUserId*/ " +			// 施術担当者ID

				"WHERE " +
					"sa.company_cd = /*companyCd*/ " +
					"AND sa.office_cd = /*officeCd*/ " +
					"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sa.sal_open_date >= /*startDate*/ " +
					"AND sa.sal_open_date <= /*endDate*/ " +
				"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			") salkey " +

			"LEFT JOIN " +
			"( " +
				// コースチケット
				"SELECT " +
					"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
					",sa.sal_head_count AS course_head_count " +

				"FROM " +
					"sales sa " +

				"INNER JOIN sales_course_tickets_details sctd " +
					"ON sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
					"AND sctd.company_cd = sa.company_cd " +
					"AND sctd.used_office_cd = sa.office_cd " + 	// 利用した店舗コード
					"AND sctd.used_term_id = sa.sal_term_id " +		// 利用した端末ID
					"AND sctd.used_sales_no = sa.sales_no " +		// 利用したレシート番号

				"INNER JOIN sales_staff ss " +
					"ON ss.company_cd = sa.company_cd " +
					"AND ss.office_cd = sa.office_cd " +
					"AND ss.term_id = sa.sal_term_id " +
					"AND ss.sales_no = sa.sales_no " +
					"AND ss.sales_details_no IS NULL " +
					"AND ss.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
					"AND ss.allotment_rate > 0 " +				// 配分率

				"WHERE " +
					"sa.company_cd = /*companyCd*/ " +
					"AND sa.office_cd = /*officeCd*/ " +
					"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sa.sal_open_date >= /*startDate*/ " +
					"AND sa.sal_open_date <= /*endDate*/ " +
			") course " +
				"ON course.company_cd = salkey.company_cd " +
				"AND course.office_cd = salkey.office_cd " +
				"AND course.sal_term_id = salkey.sal_term_id " +
				"AND course.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// チャージチケット
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no , " +
					"COALESCE(SUM(sal.sal_head_count),0) AS charge_head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
					"FROM " +
						"sales sa " +

					"INNER JOIN " +
						"sales_charge_tickets_used_history sctuh " +
					"ON " +
						"sctuh.company_cd = sa.company_cd " +
						"AND sctuh.office_cd = sa.office_cd " +
						"AND sctuh.term_id = sa.sal_term_id " +
						"AND sctuh.sales_no = sa.sales_no " +
						"AND sctuh.returned_flg = false " +

					"INNER JOIN " +
						"sales_staff ss " +
					"ON " +
						"ss.company_cd = sa.company_cd " +
						"AND ss.office_cd = sa.office_cd " +
						"AND ss.term_id = sa.sal_term_id " +
						"AND ss.sales_no = sa.sales_no " +
						"AND ss.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
						"AND ss.allotment_rate > 0 " +				// 配分率

					"WHERE " +
						"sa.company_cd = /*companyCd*/ " +
						"AND sa.office_cd = /*officeCd*/ " +
						"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sa.sal_open_date >= /*startDate*/ " +
						"AND sa.sal_open_date <= /*endDate*/ " +

					"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				") salkey " +

				"INNER JOIN " +
					"sales sal " +
				"ON " +
					"sal.company_cd = salkey.company_cd " +
					"AND sal.office_cd = salkey.office_cd " +
					"AND sal.sal_term_id = salkey.sal_term_id " +
					"AND sal.sales_no = salkey.sales_no " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

			") charge " +
				"ON charge.company_cd = salkey.company_cd " +
				"AND charge.office_cd = salkey.office_cd " +
				"AND charge.sal_term_id = salkey.sal_term_id " +
				"AND charge.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public Long selectTotalSalesUsedTicketFreeCount( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );


//### 7.4  店販売上
	/**
	 * 指定された担当の月次 総店販売上, 店販客数 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return  総店販売上, 店販客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sd_sal_proceeds.sal_proceeds),0) AS sell_proceeds " +		// 総店販売上
			",COALESCE(SUM(sa_head_count.head_count),0) AS sell_count " +			// 店販客数
			",COALESCE(SUM(sd_sal_proceeds.consumption_tax),0) AS sell_consumption_tax " +		// 総店販売上

		"FROM " +
		"( " +
			// 売上明細が存在する売上キーを抽出(社販含む)
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +

			// 売上明細が存在すること
			"INNER JOIN sales_details sad " +
				"ON sad.company_cd = sal.company_cd " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"LEFT JOIN " +
		"( " +
			// 店販売上
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(SUM(staf.sale_proceeds - staf.sale_proceeds_charge), 0) AS sal_proceeds " +				// 売上金額
				",COALESCE(SUM(staft.consumption_tax), 0) AS consumption_tax " +				// 売上金額消費税
			"FROM " +
				"sales_details sad " +

			"INNER JOIN sales sal " +
				"ON sal.company_cd = sad.company_cd " +
				"AND sal.office_cd = sad.office_cd " +
				"AND sal.sal_term_id = sad.sad_term_id " +
				"AND sal.sales_no = sad.sales_no " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +

			"INNER JOIN sales_staff staf " +
				"ON staf.company_cd = sal.company_cd " +
				"AND staf.office_cd = sal.office_cd " +
				"AND staf.term_id = sal.sal_term_id " +
				"AND staf.sales_no = sal.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
				"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
			"INNER JOIN sales_staff_tax staft " +
				"ON staf.company_cd = staft.company_cd " +
				"AND staf.office_cd = staft.office_cd " +
				"AND staf.term_id = staft.term_id " +
				"AND staf.sales_staff_no = staft.sales_staff_no " +
				"AND staf.regist_kbn = staft.regist_kbn " +
			"WHERE " +
				"sad.company_cd = /*companyCd*/ " +
				"AND sad.office_cd = /*officeCd*/ " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") sd_sal_proceeds " +
			"ON sd_sal_proceeds.company_cd = salkey.company_cd " +
			"AND sd_sal_proceeds.office_cd = salkey.office_cd " +
			"AND sd_sal_proceeds.sal_term_id = salkey.sal_term_id " +
			"AND sd_sal_proceeds.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 店販客数
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(SUM(sal.sal_head_count), 0) AS head_count " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM " +
					"sales_details sad " +

				"INNER JOIN sales sal " +
					"ON sal.company_cd = sad.company_cd " +
					"AND sal.office_cd = sad.office_cd " +
					"AND sal.sal_term_id = sad.sad_term_id " +
					"AND sal.sales_no = sad.sales_no " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date >= /*startDate*/ " +
					"AND sal.sal_open_date <= /*endDate*/ " +

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sad.company_cd " +
					"AND staf.office_cd = sad.office_cd " +
					"AND staf.term_id = sad.sad_term_id " +
					"AND staf.sales_no = sad.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
					"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
					"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

				"WHERE " +
					"sad.company_cd = /*companyCd*/ " +
					"AND sad.office_cd = /*officeCd*/ " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") salhead " +
			"INNER JOIN sales sal " +
				"ON salhead.company_cd = sal.company_cd " +
				"AND salhead.office_cd = sal.office_cd " +
				"AND salhead.sal_term_id = sal.sal_term_id " +
				"AND salhead.sales_no = sal.sales_no " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") sa_head_count " +
			"ON sa_head_count.company_cd = salkey.company_cd " +
			"AND sa_head_count.office_cd = salkey.office_cd " +
			"AND sa_head_count.sal_term_id = salkey.sal_term_id " +
			"AND sa_head_count.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public SalesReportTantouDto selectTotalSalesSellMonths( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );


//### 7.5  技術別
	/**
	 * 指定された担当の月次 総技術売上, 技術客数 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return  総技術売上, 技術客数(nullの場合もありえる)
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sd_sal_proceeds.sal_proceeds),0) AS tech_proceeds " +	// 総技術売上
			",COALESCE(SUM(sa_head_count.head_count),0) AS tech_count " +			// 技術客数

		"FROM " +
		"( " +
			// 売上明細が存在する売上キーを抽出(チケット販売は除く)
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +

			// 売上明細が存在すること
			"INNER JOIN sales_details sad " +
				"ON sad.company_cd = sal.company_cd " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"LEFT JOIN " +
		"( " +
			// 技術売上
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(SUM(staf.sale_proceeds - staf.sale_proceeds_charge), 0) AS sal_proceeds " +			// 売上金額
			"FROM " +
				"sales_details sad " +

			"INNER JOIN sales sal " +
				"ON sal.company_cd = sad.company_cd " +
				"AND sal.office_cd = sad.office_cd " +
				"AND sal.sal_term_id = sad.sad_term_id " +
				"AND sal.sales_no = sad.sales_no " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +

			"INNER JOIN sales_staff staf " +
				"ON staf.company_cd = sal.company_cd " +
				"AND staf.office_cd = sal.office_cd " +
				"AND staf.term_id = sal.sal_term_id " +
				"AND staf.sales_no = sal.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
				"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

			"WHERE " +
				"sad.company_cd = /*companyCd*/ " +
				"AND sad.office_cd = /*officeCd*/ " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") sd_sal_proceeds " +
			"ON sd_sal_proceeds.company_cd = salkey.company_cd " +
			"AND sd_sal_proceeds.office_cd = salkey.office_cd " +
			"AND sd_sal_proceeds.sal_term_id = salkey.sal_term_id " +
			"AND sd_sal_proceeds.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術客数
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(SUM(sal.sal_head_count), 0) AS head_count " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_head_count), 0) AS head_count " +
				"FROM " +
					"sales_details sad " +
				"INNER JOIN sales sal " +
					"ON sal.company_cd = sad.company_cd " +
					"AND sal.office_cd = sad.office_cd " +
					"AND sal.sal_term_id = sad.sad_term_id " +
					"AND sal.sales_no = sad.sales_no " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date >= /*startDate*/ " +
					"AND sal.sal_open_date <= /*endDate*/ " +
				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sad.company_cd " +
					"AND staf.office_cd = sad.office_cd " +
					"AND staf.term_id = sad.sad_term_id " +
					"AND staf.sales_no = sad.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
					"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
					"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
				"WHERE " +
					"sad.company_cd = /*companyCd*/ " +
					"AND sad.office_cd = /*officeCd*/ " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") salhead " +
			"INNER JOIN sales sal " +
				"ON salhead.company_cd = sal.company_cd " +
				"AND salhead.office_cd = sal.office_cd " +
				"AND salhead.sal_term_id = sal.sal_term_id " +
				"AND salhead.sales_no = sal.sales_no " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

		") sa_head_count " +
			"ON sa_head_count.company_cd = salkey.company_cd " +
			"AND sa_head_count.office_cd = salkey.office_cd " +
			"AND sa_head_count.sal_term_id = salkey.sal_term_id " +
			"AND sa_head_count.sales_no = salkey.sales_no "

	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public SalesReportTantouDto selectTotalSalesTechMonths( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );


//### 7.6  指名別技術
	/**
	 * 指定された担当の月次 指名技術売上, 指名料金売上, 指名客数 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return  指名技術売上, 指名料金売上, 指名客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sd_nominate_tech.nominate_tech), 0) AS nominate_tech " +		// 指名技術
			",COALESCE(SUM(sd_nominate_price.nominate_price), 0) AS nominate_price " +	// 指名料
			",COALESCE(SUM(sd_nominate_count.nominate_count), 0) AS nominate_count " +	// 指名客数
			",COALESCE(SUM(sd_nominate_tech.nominate_tech_tax), 0) AS nominate_tech_tax " +		// 指名技術消費税
			",COALESCE(SUM(sd_nominate_price.nominate_price_tax), 0) AS nominate_price_tax " +	// 指名料消費税

		"FROM " +
		"( " +
			// 売上明細が存在する売上キーを抽出(チケット販売は除く)
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +

			// 売上明細が存在すること
			"INNER JOIN sales_details sad " +
				"ON sad.company_cd = sal.company_cd " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"INNER JOIN reservation rsv " +
				"ON rsv.company_cd = sal.company_cd " +
				"AND rsv.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
				"AND rsv.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
				"AND rsv.sales_no = sal.sales_no " + 			// 会計したレシート番号

			"INNER JOIN reservation_staff rss " +
				"ON rss.company_cd = rsv.company_cd " +
				"AND rss.office_cd = rsv.office_cd " +			// 会計したオフィスコード
				"AND rss.term_id = rsv.term_id " +				// 会計した端末ID
				"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
				"AND rss.nominate_flg = true " +				// 指名フラグ:true(指名)
				"AND rss.ha_user_id = /*haUserId*/ " +			// 施術担当者ID

			"INNER JOIN sales_staff staf " +
				"ON staf.company_cd = sal.company_cd " +
				"AND staf.office_cd = sal.office_cd " +
				"AND staf.term_id = sal.sal_term_id " +
				"AND staf.sales_no = sal.sales_no " +
				"AND staf.ha_user_id = rss.ha_user_id " +
				"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"LEFT JOIN " +
		"( " +
			// 技術 指名技術売上
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(staf.sale_proceeds - staf.sale_proceeds_charge), 0) AS nominate_tech " +			// 売上金額
				",COALESCE(SUM(staft.consumption_tax), 0) AS nominate_tech_tax " +			// 売上金額消費税
			"FROM " +
				"sales_details sad " +

			"INNER JOIN sales sa " +
				"ON sa.company_cd = sad.company_cd " +
				"AND sa.office_cd = sad.office_cd " +
				"AND sa.sal_term_id = sad.sad_term_id " +
				"AND sa.sales_no = sad.sales_no " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date >= /*startDate*/ " +
				"AND sa.sal_open_date <= /*endDate*/ " +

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
				"ON gop.company_cd = sa.company_cd " +
				"AND gop.gds_goods_id = sad.sad_goods_id " +
				"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
//				"AND gop.op_start_date <= sa.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
//				"AND gop.op_end_date > sa.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

			"INNER JOIN reservation rsv " +
				"ON rsv.company_cd = sa.company_cd " +
				"AND rsv.sal_office_cd = sa.office_cd " +	// 会計したオフィスコード
				"AND rsv.sal_term_id = sa.sal_term_id " +	// 会計した端末ID
				"AND rsv.sales_no = sa.sales_no " +			// 会計したレシート番号

			"INNER JOIN reservation_staff rss " +
				"ON rss.company_cd = rsv.company_cd " +
				"AND rss.office_cd = rsv.office_cd " +		// 会計したオフィスコード
				"AND rss.term_id = rsv.term_id " +			// 会計した端末ID
				"AND rss.reservation_cd = rsv.reservation_cd " +		// 会計したレシート番号
				"AND rss.nominate_flg = true " +			// 指名フラグ:true(指名)
				"AND rss.ha_user_id = /*haUserID*/ " +		// 施術担当者ID

			"INNER JOIN sales_staff staf " +
				"ON staf.company_cd = sa.company_cd " +
				"AND staf.office_cd = sa.office_cd " +
				"AND staf.term_id = sa.sal_term_id " +
				"AND staf.sales_no = sa.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.ha_user_id = rss.ha_user_id " +
				"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

			"INNER JOIN sales_staff_tax staft " +
				"ON staf.company_cd = staft.company_cd " +
				"AND staf.office_cd = staft.office_cd " +
				"AND staf.term_id = staft.term_id " +
				"AND staf.sales_staff_no = staft.sales_staff_no " +
				"AND staf.regist_kbn = staft.regist_kbn " +

			"WHERE " +
				"sad.company_cd = /*companyCd*/ " +
				"AND sad.office_cd = /*officeCd*/ " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_nominate_tech " +
			"ON sd_nominate_tech.company_cd = salkey.company_cd " +
			"AND sd_nominate_tech.office_cd = salkey.office_cd " +
			"AND sd_nominate_tech.sal_term_id = salkey.sal_term_id " +
			"AND sd_nominate_tech.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 指名料金
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sad.sad_sale_proceeds), 0) AS nominate_price " +		// 売上金額
				",COALESCE(SUM(sadt.consumption_tax), 0) AS nominate_price_tax " +		// 売上金額消費税

			"FROM " +
				"sales_details sad " +

			"INNER JOIN sales_details_tax sadt " +
				"ON sad.company_cd = sadt.company_cd " +
				"AND sad.office_cd = sadt.office_cd " +
				"AND sad.sad_term_id = sadt.term_id " +
				"AND sad.sales_no = sadt.sales_no " +
				"AND sad.sales_details_no = sadt.sales_details_no " +

			"INNER JOIN sales sa " +
				"ON sa.company_cd = sad.company_cd " +
				"AND sa.office_cd = sad.office_cd " +
				"AND sa.sal_term_id = sad.sad_term_id " +
				"AND sa.sales_no = sad.sales_no " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date >= /*startDate*/ " +
				"AND sa.sal_open_date <= /*endDate*/ " +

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
				"ON gop.company_cd = sa.company_cd " +
				"AND gop.gds_goods_id = sad.sad_goods_id " +
				"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_NOMINATE_FEE + "' " +		// 帳票区分：1(指名料)
//				"AND gop.op_start_date <= sa.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
//				"AND gop.op_end_date > sa.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

			"INNER JOIN sales_staff staf " +
				"ON staf.company_cd = sa.company_cd " +
				"AND staf.office_cd = sa.office_cd " +
				"AND staf.term_id = sa.sal_term_id " +
				"AND staf.sales_no = sa.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.ha_user_id = /*haUserID*/ " +		// 施術担当者ID
				"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

			"WHERE " +
				"sad.company_cd = /*companyCd*/ " +
				"AND sad.office_cd = /*officeCd*/ " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_nominate_price " +
			"ON sd_nominate_price.company_cd = salkey.company_cd " +
			"AND sd_nominate_price.office_cd = salkey.office_cd " +
			"AND sd_nominate_price.sal_term_id = salkey.sal_term_id " +
			"AND sd_nominate_price.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 指名客数
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(SUM(sal.sal_head_count), 0) AS nominate_count " +

			"FROM " +
			"( " +

			"SELECT " +
					"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				"FROM " +
					"sales_details sad " +
				"INNER JOIN sales sa " +
					"ON sa.company_cd = sad.company_cd " +
					"AND sa.office_cd = sad.office_cd " +
					"AND sa.sal_term_id = sad.sad_term_id " +
					"AND sa.sales_no = sad.sales_no " +
					"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sa.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
					"AND sa.sal_open_date >= /*startDate*/ " +
					"AND sa.sal_open_date <= /*endDate*/ " +
				"INNER JOIN reservation rsv " +
					"ON rsv.company_cd = sa.company_cd " +
					"AND rsv.sal_office_cd = sa.office_cd " +	// 会計したオフィスコード
					"AND rsv.sal_term_id = sa.sal_term_id " +	// 会計した端末ID
					"AND rsv.sales_no = sa.sales_no " +			// 会計したレシート番号
				"INNER JOIN reservation_staff rss " +
					"ON rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +		// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +			// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +		// 会計したレシート番号
					"AND rss.nominate_flg = true " +			// 指名フラグ:true(指名)
					"AND rss.ha_user_id = /*haUserID*/ " +		// 施術担当者ID
				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sa.company_cd " +
					"AND staf.office_cd = sa.office_cd " +
					"AND staf.term_id = sa.sal_term_id " +
					"AND staf.sales_no = sa.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = rss.ha_user_id " +
					"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
					"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
				"WHERE " +
					"sad.company_cd = /*companyCd*/ " +
					"AND sad.office_cd = /*officeCd*/ " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			") salhead " +
			"INNER JOIN sales sal " +
				"ON salhead.company_cd = sal.company_cd " +
				"AND salhead.office_cd = sal.office_cd " +
				"AND salhead.sal_term_id = sal.sal_term_id " +
				"AND salhead.sales_no = sal.sales_no " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

		") sd_nominate_count " +
			"ON sd_nominate_count.company_cd = salkey.company_cd " +
			"AND sd_nominate_count.office_cd = salkey.office_cd " +
			"AND sd_nominate_count.sal_term_id = salkey.sal_term_id " +
			"AND sd_nominate_count.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public SalesReportTantouDto selectTotalSalesNominateMonths( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );


	/**
	 * 入会金または、解約料の取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @param 帳票区分
	 * @return  入会金または、解約料
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sad.sad_sale_proceeds), 0) " +		// 売上金額
		"FROM " +
			"sales_details sad " +

		"INNER JOIN sales sa " +
			"ON sa.company_cd = sad.company_cd " +
			"AND sa.office_cd = sad.office_cd " +
			"AND sa.sal_term_id = sad.sad_term_id " +
			"AND sa.sales_no = sad.sales_no " +
			"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sa.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
			"AND sa.sal_open_date >= /*startDate*/ " +
			"AND sa.sal_open_date <= /*endDate*/ " +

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
			"ON gop.company_cd = sa.company_cd " +
			"AND gop.gds_goods_id = sad.sad_goods_id " +
			"AND gop.gds_report_kbn = /*gdsReportKbn*/ " +		// 帳票区分
//			"AND gop.op_start_date <= sa.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
//			"AND gop.op_end_date > sa.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

		"INNER JOIN sales_staff staf " +
			"ON staf.company_cd = sa.company_cd " +
			"AND staf.office_cd = sa.office_cd " +
			"AND staf.term_id = sa.sal_term_id " +
			"AND staf.sales_no = sa.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +
			"AND staf.ha_user_id = /*haUserID*/ " +		// 施術担当者ID
			"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
			"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

		"WHERE " +
			"sad.company_cd = /*companyCd*/ " +
				"AND sad.office_cd = /*officeCd*/ " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " 		// 販売時チケット区分：0(チケット以外)
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId", "gdsReportKbn" })
	public Long selectTotalSalesByReportKbnMonths( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId, String gdsReportKbn );

	/**
	 * 入会金または、解約料の取得（消費税）
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @param 帳票区分
	 * @return  入会金または、解約料
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sadt.consumption_tax), 0) " +		// 売上金額消費税
		"FROM " +
			"sales_details sad " +
		"INNER JOIN sales_details_tax sadt " +
			"ON sad.company_cd = sadt.company_cd " +
			"AND sad.office_cd = sadt.office_cd " +
			"AND sad.sad_term_id = sadt.term_id " +
			"AND sad.sales_no = sadt.sales_no " +
			"AND sad.sales_details_no = sadt.sales_details_no " +

		"INNER JOIN sales sa " +
			"ON sa.company_cd = sad.company_cd " +
			"AND sa.office_cd = sad.office_cd " +
			"AND sa.sal_term_id = sad.sad_term_id " +
			"AND sa.sales_no = sad.sales_no " +
			"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sa.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
			"AND sa.sal_open_date >= /*startDate*/ " +
			"AND sa.sal_open_date <= /*endDate*/ " +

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
			"ON gop.company_cd = sa.company_cd " +
			"AND gop.gds_goods_id = sad.sad_goods_id " +
			"AND gop.gds_report_kbn = /*gdsReportKbn*/ " +		// 帳票区分
//			"AND gop.op_start_date <= sa.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
//			"AND gop.op_end_date > sa.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

		"INNER JOIN sales_staff staf " +
			"ON staf.company_cd = sa.company_cd " +
			"AND staf.office_cd = sa.office_cd " +
			"AND staf.term_id = sa.sal_term_id " +
			"AND staf.sales_no = sa.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +
			"AND staf.ha_user_id = /*haUserID*/ " +		// 施術担当者ID
			"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
			"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

		"WHERE " +
			"sad.company_cd = /*companyCd*/ " +
				"AND sad.office_cd = /*officeCd*/ " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " 		// 販売時チケット区分：0(チケット以外)
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId", "gdsReportKbn" })
	public Long selectTotalSalesTaxByReportKbnMonths( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId, String gdsReportKbn );


//### 7.7  フリー別技術
	/**
	 * 指定された担当の月次 フリー技術売上, フリー客数 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return  フリー技術売上, フリー客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sd_free_tech.free_tech), 0) AS free_tech " +		// フリー技術売上
			",COALESCE(SUM(sd_free_count.free_count), 0) AS free_count " +	// フリー客数
			",COALESCE(SUM(sd_free_tech.free_tech_tax), 0) AS free_tech_tax " +		// フリー技術売上消費税

		"FROM " +
		"( " +
			// 売上明細が存在する売上キーを抽出(チケット販売は除く)
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +

			// 売上明細が存在すること
			"INNER JOIN sales_details sad " +
				"ON sad.company_cd = sal.company_cd " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sales_no = sal.sales_no " +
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
						" rv.company_cd = ss.company_cd " +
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
					"AND ss.ha_user_id = /*haUserID*/ " +
					"AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
					"AND ss.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

				"UNION ALL " +
				"SELECT " +
					"ss.*, " +
					"FALSE AS nominate_flg " +
				"FROM " +
					"sales_staff ss " +
				"WHERE " +
					"ss.company_cd = /*companyCd*/ " +
				"AND " +
					"ss.ha_user_id = /*haUserID*/ " +
				"AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND ss.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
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
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"LEFT JOIN " +
		"( " +
			// 技術 フリー技術売上
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(staf.sale_proceeds - staf.sale_proceeds_charge), 0) AS free_tech " +			// 売上金額
				",COALESCE(SUM(staft.consumption_tax), 0) AS free_tech_tax " +			// 売上金額消費税

			"FROM " +
				"sales_details sad " +

			"INNER JOIN sales sa " +
				"ON sa.company_cd = sad.company_cd " +
				"AND sa.office_cd = sad.office_cd " +
				"AND sa.sal_term_id = sad.sad_term_id " +
				"AND sa.sales_no = sad.sales_no " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date >= /*startDate*/ " +
				"AND sa.sal_open_date <= /*endDate*/ " +

//			"INNER JOIN reservation rsv " +
//				"ON rsv.company_cd = sa.company_cd " +
//				"AND rsv.sal_office_cd = sa.office_cd " +	// 会計したオフィスコード
//				"AND rsv.sal_term_id = sa.sal_term_id " +	// 会計した端末ID
//				"AND rsv.sales_no = sa.sales_no " +			// 会計したレシート番号
//
//			"INNER JOIN reservation_staff rss " +
//				"ON rss.company_cd = rsv.company_cd " +
//				"AND rss.office_cd = rsv.office_cd " +		// 会計したオフィスコード
//				"AND rss.term_id = rsv.term_id " +			// 会計した端末ID
//				"AND rss.reservation_cd = rsv.reservation_cd " +
//				"AND rss.nominate_flg = false " +			// 指名フラグ:false(指名なし)
//				"AND rss.ha_user_id = /*haUserID*/ " +		// 施術担当者ID
//
//			"INNER JOIN sales_staff staf " +
//				"ON staf.company_cd = sa.company_cd " +
//				"AND staf.office_cd = sa.office_cd " +
//				"AND staf.term_id = sa.sal_term_id " +
//				"AND staf.sales_no = sa.sales_no " +
//				"AND staf.sales_details_no = sad.sales_details_no " +
//				"AND staf.ha_user_id = rss.ha_user_id " +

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
				"ON gop.company_cd = sa.company_cd " +
				"AND gop.gds_goods_id = sad.sad_goods_id " +
				"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
//				"AND gop.op_start_date <= sa.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
//				"AND gop.op_end_date > sa.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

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
					"AND ss.ha_user_id = /*haUserID*/ " +
					"AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
					"AND ss.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

				"UNION ALL " +
				"SELECT " +
					"ss.*, " +
					"FALSE AS nominate_flg " +
				"FROM " +
					"sales_staff ss " +
				"WHERE " +
					"ss.company_cd = /*companyCd*/ " +
				"AND " +
					"ss.ha_user_id = /*haUserID*/ " +
				"AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND ss.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

				"AND " +
					"NOT EXISTS ( " +
						"SELECT * FROM reservation rv " +
						"WHERE rv.company_cd = ss.company_cd " +
						"AND rv.sal_office_cd = ss.office_cd " +
						"AND rv.sal_term_id = ss.term_id " +
						"AND rv.sales_no = ss.sales_no ) " +

			") staf " +
			"ON " +
					"staf.company_cd = sa.company_cd " +
				"AND staf.office_cd = sa.office_cd " +
				"AND staf.term_id = sa.sal_term_id " +
				"AND staf.sales_no = sa.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.nominate_flg = false " +

			"INNER JOIN sales_staff_tax staft " +
				"ON staf.company_cd = staft.company_cd " +
				"AND staf.office_cd = staft.office_cd " +
				"AND staf.term_id = staft.term_id " +
				"AND staf.sales_staff_no = staft.sales_staff_no " +
				"AND staf.regist_kbn = staft.regist_kbn " +

			"WHERE " +
				"sad.company_cd = /*companyCd*/ " +
				"AND sad.office_cd = /*officeCd*/ " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_free_tech " +
			"ON sd_free_tech.company_cd = salkey.company_cd " +
			"AND sd_free_tech.office_cd = salkey.office_cd " +
			"AND sd_free_tech.sal_term_id = salkey.sal_term_id " +
			"AND sd_free_tech.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 フリー客数
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(SUM(sal.sal_head_count), 0) AS free_count " +
			"FROM " +
			"( " +

				"SELECT " +
					"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				"FROM " +
					"sales_details sad " +
				"INNER JOIN sales sa " +
					"ON sa.company_cd = sad.company_cd " +
					"AND sa.office_cd = sad.office_cd " +
					"AND sa.sal_term_id = sad.sad_term_id " +
					"AND sa.sales_no = sad.sales_no " +
					"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sa.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
					"AND sa.sal_open_date >= /*startDate*/ " +
					"AND sa.sal_open_date <= /*endDate*/ " +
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
						"AND ss.ha_user_id = /*haUserID*/ " +
						"AND ss.sale_proceeds != 0 " +
						"AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
						"AND ss.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

					"UNION ALL " +
					"SELECT " +
						"ss.*, " +
						"FALSE AS nominate_flg " +
					"FROM " +
						"sales_staff ss " +
					"WHERE " +
						"ss.company_cd = /*companyCd*/ " +
					"AND " +
						"ss.ha_user_id = /*haUserID*/ " +
					"AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
					"AND ss.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

					"AND " +
						"NOT EXISTS ( " +
							"SELECT * FROM reservation rv " +
							"WHERE rv.company_cd = ss.company_cd " +
							"AND rv.sal_office_cd = ss.office_cd " +
							"AND rv.sal_term_id = ss.term_id " +
							"AND rv.sales_no = ss.sales_no ) " +

				") staf " +
				"ON " +
						"staf.company_cd = sa.company_cd " +
						"AND staf.office_cd = sa.office_cd " +
						"AND staf.term_id = sa.sal_term_id " +
						"AND staf.sales_no = sa.sales_no " +
						"AND staf.sales_details_no = sad.sales_details_no " +
						"AND staf.nominate_flg = false " +
				"WHERE " +
					"sad.company_cd = /*companyCd*/ " +
					"AND sad.office_cd = /*officeCd*/ " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
				"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +


			") salhead " +
			"INNER JOIN sales sal " +
				"ON salhead.company_cd = sal.company_cd " +
				"AND salhead.office_cd = sal.office_cd " +
				"AND salhead.sal_term_id = sal.sal_term_id " +
				"AND salhead.sales_no = sal.sales_no " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

		") sd_free_count " +
			"ON sd_free_count.company_cd = salkey.company_cd " +
			"AND sd_free_count.office_cd = salkey.office_cd " +
			"AND sd_free_count.sal_term_id = salkey.sal_term_id " +
			"AND sd_free_count.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public SalesReportTantouDto selectTotalSalesFreeMonths( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );


//### 7.8  チケット売上
	/**
	 * 指定された担当の月次 総チケット売上, チケット客数 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return  総チケット売上, チケット客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sd_sale_ticket.sale_ticket), 0) AS ticket_sales " +		// 総チケット売上
			",COALESCE(SUM(sd_ticket_count.ticket_count), 0) AS ticket_count " +	// チケット客数
			",COALESCE(SUM(sd_sale_ticket.sale_ticket_tax), 0) AS ticket_sales_tax " +		// 総チケット売上消費税

		"FROM " +
		"( " +
			// 売上明細が存在する売上キーを抽出
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +

			// 売上明細が存在すること
			"INNER JOIN sales_details sad " +
				"ON sad.company_cd = sal.company_cd " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sales_no = sal.sales_no " +
//				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"INNER JOIN sales_staff staf " +
				"ON staf.company_cd = sal.company_cd " +
				"AND staf.office_cd = sal.office_cd " +
				"AND staf.term_id = sal.sal_term_id " +
				"AND staf.sales_no = sal.sales_no " +
				"AND staf.ha_user_id = /*haUserId*/ " +			// 施術担当者ID
				"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"LEFT JOIN " +
		"( " +
			// 総チケット売上
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(staf.sale_proceeds - staf.sale_proceeds_charge), 0) AS sale_ticket " +			// 売上金額
				",COALESCE(SUM(staft.consumption_tax), 0) AS sale_ticket_tax " +			// 売上金額消費税

			"FROM " +
				"sales_details sad " +

			"INNER JOIN sales sa " +
				"ON sa.company_cd = sad.company_cd " +
				"AND sa.office_cd = sad.office_cd " +
				"AND sa.sal_term_id = sad.sad_term_id " +
				"AND sa.sales_no = sad.sales_no " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_open_date >= /*startDate*/ " +
				"AND sa.sal_open_date <= /*endDate*/ " +

			"INNER JOIN sales_staff staf " +
				"ON staf.company_cd = sa.company_cd " +
				"AND staf.office_cd = sa.office_cd " +
				"AND staf.term_id = sa.sal_term_id " +
				"AND staf.sales_no = sa.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.ha_user_id = /*haUserID*/ " +		// 施術担当者ID
				"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
			"INNER JOIN sales_staff_tax staft " +
				"ON staf.company_cd = staft.company_cd " +
				"AND staf.office_cd = staft.office_cd " +
				"AND staf.term_id = staft.term_id " +
				"AND staf.sales_staff_no = staft.sales_staff_no " +
				"AND staf.regist_kbn = staft.regist_kbn " +

			"WHERE " +
				"sad.company_cd = /*companyCd*/ " +
				"AND sad.office_cd = /*officeCd*/ " +
//				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_sale_ticket " +
			"ON sd_sale_ticket.company_cd = salkey.company_cd " +
			"AND sd_sale_ticket.office_cd = salkey.office_cd " +
			"AND sd_sale_ticket.sal_term_id = salkey.sal_term_id " +
			"AND sd_sale_ticket.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// チケット客数
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(SUM(sal.sal_head_count), 0) AS ticket_count " +

			"FROM " +
			"( " +

				"SELECT " +
					"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
					",COALESCE(SUM(sa.sal_head_count), 0) AS ticket_count " +
				"FROM " +
					"sales_details sad " +
				"INNER JOIN sales sa " +
					"ON sa.company_cd = sad.company_cd " +
					"AND sa.office_cd = sad.office_cd " +
					"AND sa.sal_term_id = sad.sad_term_id " +
					"AND sa.sales_no = sad.sales_no " +
					"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sa.sal_open_date >= /*startDate*/ " +
					"AND sa.sal_open_date <= /*endDate*/ " +
				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sa.company_cd " +
					"AND staf.office_cd = sa.office_cd " +
					"AND staf.term_id = sa.sal_term_id " +
					"AND staf.sales_no = sa.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserID*/ " +		// 施術担当者ID
					"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
					"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
				"WHERE " +
					"sad.company_cd = /*companyCd*/ " +
					"AND sad.office_cd = /*officeCd*/ " +
//					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
				"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +

			") salhead " +
			"INNER JOIN sales sal " +
				"ON salhead.company_cd = sal.company_cd " +
				"AND salhead.office_cd = sal.office_cd " +
				"AND salhead.sal_term_id = sal.sal_term_id " +
				"AND salhead.sales_no = sal.sales_no " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

		") sd_ticket_count " +
			"ON sd_ticket_count.company_cd = salkey.company_cd " +
			"AND sd_ticket_count.office_cd = salkey.office_cd " +
			"AND sd_ticket_count.sal_term_id = salkey.sal_term_id " +
			"AND sd_ticket_count.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public SalesReportTantouDto selectTotalSalesTicketMonths( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );


//### 7.9  商品グループ別（全商品グループが対象）
	/**
	 * 指定された担当者ごとの 商品グループ 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return  商品グループ
	 */
	@Sql(
		"SELECT " +
			"ggop.goods_group AS goods_group " +
			",ggop.goods_group_name AS goods_group_name " +
			",grpkey.section_cd " +
			",grpkey.section_name " +
		"FROM " +
		"( " +
			"SELECT " +
				"sad.company_cd, " +
				"sad.sad_goods_group as goods_group " +
				",gg.section_cd " +
				",gs.section_name " +
			"FROM " +
				"sales sa " +

			"INNER JOIN sales_details sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +

			"INNER JOIN sales_staff staf " +
				"ON staf.company_cd = sa.company_cd " +
				"AND staf.office_cd = sa.office_cd " +
				"AND staf.term_id = sa.sal_term_id " +
				"AND staf.sales_no = sa.sales_no " +
				"AND staf.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
			"LEFT OUTER JOIN goods_group gg ON " +
				" sa.company_cd = gg.company_cd " +
				"AND sad.sad_goods_group = gg.goods_group " +
			"LEFT OUTER JOIN goods_section gs ON " +
				" gg.company_cd = gs.company_cd " +
				"AND gg.section_cd = gs.section_cd " +
			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：fasle(社販以外)
				"AND sa.sal_open_date >= /*startDate*/ " +
				"AND sa.sal_open_date <= /*endDate*/ " +
			"GROUP BY sad.company_cd, sad.sad_goods_group, gg.section_cd, gs.section_name " +
			"union " +
			"SELECT " +
				"sad.company_cd, " +
				"sad.sad_goods_group as goods_group " +
				",gg.section_cd " +
				",gs.section_name " +
			"FROM " +
				"sales sa " +

			"INNER JOIN sales_details sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
			"LEFT OUTER JOIN goods_group gg ON " +
				" sa.company_cd = gg.company_cd " +
				"AND sad.sad_goods_group = gg.goods_group " +
			"LEFT OUTER JOIN goods_section gs ON " +
				" gg.company_cd = gs.company_cd " +
				"AND gg.section_cd = gs.section_cd " +
			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = true " +		// 社販
				"AND sa.sal_ha_user_id = /*haUserId*/ " +		// 施術担当者ID
				"AND sa.sal_open_date >= /*startDate*/ " +
				"AND sa.sal_open_date <= /*endDate*/ " +
			"GROUP BY sad.company_cd, sad.sad_goods_group, gg.section_cd, gs.section_name " +
		") grpkey " +
		"INNER JOIN " +
            "(select " +
            "t1.company_cd, " +
            "t1.goods_group, " +
            "t1.goods_group_name, " +
            "t1.dsp_order " +
            "from " +
            "goods_group_of_period t1 " +
            "inner join " +
            "(select company_cd, goods_group, max(op_start_date) as op_start_date " +
            "from goods_group_of_period " +
            "where " +
            "company_cd = /*companyCd*/ " +
            "group by company_cd, goods_group) t2 " +
            "on " +
            "(t1.company_cd = t2.company_cd and t1.goods_group = t2.goods_group and t1.op_start_date = t2.op_start_date) " +
            "where t1.company_cd = /*companyCd*/) as ggop " +
			"ON ggop.company_cd = grpkey.company_cd " +
			"AND ggop.goods_group = grpkey.goods_group " +
		"ORDER BY ggop.dsp_order ASC "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public List<GoodsGroupDto> selectTantouGoodsGroup( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );


	/**
	 * 指定された担当の月次 商品グループごと売上 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return  商品グループごと売上
	 */
	@Sql(
		"select sum(group_sales) from " +
		"(" +
		"SELECT " +
			"COALESCE(SUM(staf.sale_proceeds - staf.sale_proceeds_charge), 0) AS group_sales " +
		"FROM " +
			"sales sal " +

		"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_goods_group = /*goodsGroup*/ " +	// 商品グループ

		"INNER JOIN sales_staff staf " +
			"ON staf.company_cd = sad.company_cd " +
			"AND staf.office_cd = sad.office_cd " +
			"AND staf.term_id = sad.sad_term_id " +
			"AND staf.sales_no = sad.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +
			"AND staf.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
			"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
			"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：fasle(社販以外)
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ " +
		"union " +
		"SELECT " +
			"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS group_sales " +
		"FROM " +
			"sales sal " +
		"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_goods_group = /*goodsGroup*/ " +	// 商品グループ
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = true " +		// 社販
			"AND sal.sal_ha_user_id = /*haUserId*/ " +		// 施術担当者ID
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ " +
		") as t1"
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId", "goodsGroup" })
	public Long selectGoodsGroupSalesMonths( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId, String goodsGroup );

	/**
	 * 指定された担当の月次 商品グループごと客数 取得
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param haUserId
	 * @param goodsGroup
	 * @return
	 */
	@Sql(

		"select " +
        "sum(coalesce(sales.sal_head_count, 0)) as group_sales_cnt, " +	//商品グループ客数
        "COUNT(DISTINCT case when sales.sal_head_count >= 0 then (sales.office_cd || '-' || sales.sal_term_id || '-' || sales.sal_group_no) end ) - " +
		"COUNT(DISTINCT case when sales.sal_head_count < 0 then (sales.office_cd || '-' || sales.sal_term_id || '-' || sales.sal_group_no) end ) AS group_sales_kumi_cnt " +	//商品グループ組数

        "from sales " +

        //スタッフごと、商品グループごとの売上番号
        "inner join " +
        "( " +
        "select distinct " +
        "sal.company_cd, sal.sales_no, sal.office_cd, sal.sal_term_id, staf.ha_user_id, sad.sad_goods_group " +
        "FROM sales sal " +

        "INNER JOIN sales_details sad " +
        "ON  sad.company_cd = sal.company_cd " +
        "AND sad.sales_no = sal.sales_no " +
        "AND sad.office_cd = sal.office_cd " +
        "AND sad.sad_term_id = sal.sal_term_id " +
		"AND sad.sad_goods_group = /*goodsGroup*/ " +

        "INNER JOIN sales_staff staf " +
        "ON staf.company_cd = sad.company_cd " +
        "AND staf.office_cd = sad.office_cd " +
        "AND staf.term_id = sad.sad_term_id " +
        "AND staf.sales_no = sad.sales_no " +
        "AND staf.sales_details_no = sad.sales_details_no " +
		"AND staf.ha_user_id = /*haUserId*/ " +
        "AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " +	//利用区分:0(販売)
        "AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

        "WHERE sal.company_cd = /*companyCd*/327 " +
        "AND sal.office_cd = /*officeCd*/496 " +
        "AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	//返品伝票区分:0(購入データ)
        "AND sal.sal_company_sales_flag = false " +	//社販フラグ:fasle(社販以外)
		"AND sal.sal_open_date >= /*startDate*/ " +
		"AND sal.sal_open_date <= /*endDate*/ " +

        "union " +

        "select distinct " +
        "sal.company_cd, sal.sales_no, sal.office_cd, sal.sal_term_id, sal.sal_ha_user_id, sad.sad_goods_group " +
        "FROM sales sal " +

        "INNER JOIN sales_details sad " +
        "ON  sad.company_cd = sal.company_cd " +
        "AND sad.sales_no = sal.sales_no " +
        "AND sad.office_cd = sal.office_cd " +
        "AND sad.sad_term_id = sal.sal_term_id " +
		"AND sad.sad_goods_group = /*goodsGroup*/ " +

        "WHERE sal.company_cd = /*companyCd*/327 " +
        "AND sal.office_cd = /*officeCd*/496 " +
        "AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	//返品伝票区分:0(購入データ)
        "AND sal.sal_company_sales_flag = true " +	//社販フラグ:true(社販)
		"AND sal.sal_open_date >= /*startDate*/ " +
		"AND sal.sal_open_date <= /*endDate*/ " +
		"AND sal.sal_ha_user_id = /*haUserId*/ " +

        ") as sal_group_staf " +

        "on ( " +
        "sal_group_staf.company_cd = sales.company_cd and sal_group_staf.sales_no = sales.sales_no " +
        "and sal_group_staf.office_cd = sales.office_cd and sal_group_staf.sal_term_id = sales.sal_term_id " +
        ") "
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId", "goodsGroup" })
	public Map<String, Object> selectGoodsGroupCountMonths( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId, String goodsGroup );

	/**
	 * 指定された担当の月次 商品グループごと売上消費税 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return  商品グループごと売上消費税
	 */
	@Sql(
		"select sum(group_sales_tax) from " +
		"(" +
		"SELECT " +
			"COALESCE(SUM(staft.consumption_tax), 0) AS group_sales_tax " +
		"FROM " +
			"sales sal " +

		"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_goods_group = /*goodsGroup*/ " +	// 商品グループ

		"INNER JOIN sales_staff staf " +
			"ON staf.company_cd = sad.company_cd " +
			"AND staf.office_cd = sad.office_cd " +
			"AND staf.term_id = sad.sad_term_id " +
			"AND staf.sales_no = sad.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +
			"AND staf.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
			"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
			"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
		"INNER JOIN sales_staff_tax staft " +
			"ON staf.company_cd = staft.company_cd " +
			"AND staf.office_cd = staft.office_cd " +
			"AND staf.term_id = staft.term_id " +
			"AND staf.sales_staff_no = staft.sales_staff_no " +
			"AND staf.regist_kbn = staft.regist_kbn " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：fasle(社販以外)
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ " +
		"union " +
		"SELECT " +
			"COALESCE(SUM(sadt.consumption_tax), 0) AS group_sales_tax " +
		"FROM " +
			"sales sal " +
		"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_goods_group = /*goodsGroup*/ " +	// 商品グループ
		"INNER JOIN sales_details_tax sadt " +
			"ON  sad.company_cd = sadt.company_cd " +
			"AND sad.sales_no = sadt.sales_no " +
			"AND sad.office_cd = sadt.office_cd " +
			"AND sad.sad_term_id = sadt.term_id " +
			"AND sad.sales_details_no = sadt.sales_details_no " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = true " +		// 社販
			"AND sal.sal_ha_user_id = /*haUserId*/ " +		// 施術担当者ID
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ " +
		") as t1"
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId", "goodsGroup" })
	public Long selectGoodsGroupSalesTaxMonths( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId, String goodsGroup );

//### 7.10  社販 商品グループ別（全商品グループが対象）
	/**
	 * 指定された担当者ごとの 社販 商品グループ 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return  社販 商品グループ
	 */
	@Sql(
		"SELECT " +
			"ggop.goods_group, ggop.goods_group_name, ggop.dsp_order " +

		"FROM " +
			"sales sa " +

		"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sa.company_cd " +
			"AND sad.sales_no = sa.sales_no " +
			"AND sad.office_cd = sa.office_cd " +
			"AND sad.sad_term_id = sa.sal_term_id " +
//
//		"INNER JOIN sales_staff staf " +
//			"ON staf.company_cd = sa.company_cd " +
//			"AND staf.office_cd = sa.office_cd " +
//			"AND staf.term_id = sa.sal_term_id " +
//			"AND staf.sales_no = sa.sales_no " +
//			"AND staf.ha_user_id = /*haUserId*/ " +		// 施術担当者ID

		"INNER JOIN goods_group_of_period ggop " +
			"ON ggop.company_cd = sad.company_cd " +
			"AND ggop.goods_group = sad.sad_goods_group " +
			"AND ggop.op_start_date <= sa.sal_open_date " +		// 販売営業日 が 期間化開始日時 より後
			"AND ggop.op_end_date > sa.sal_open_date " +		// 販売営業日 が 期間化終了日時 より前

		"WHERE " +
			"sa.company_cd = /*companyCd*/ " +
			"AND sa.office_cd = /*officeCd*/ " +
			"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sa.sal_company_sales_flag = true " +		// 社販フラグ：true(社販)
			"AND sa.sal_ha_user_id = /*haUserId*/ " +		// 施術担当者ID
			"AND sa.sal_open_date >= /*startDate*/ " +
			"AND sa.sal_open_date <= /*endDate*/ " +

		"GROUP BY ggop.goods_group, ggop.goods_group_name, ggop.dsp_order " +
		"ORDER BY ggop.dsp_order "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public List<GoodsGroupDto> selectTantouCompanySalesGoodsGroup( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );


	/**
	 * 指定された担当の月次 社販 商品グループごと売上 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return  社販 商品グループごと売上
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS group_sales " +
		"FROM " +
		"( " +
			"SELECT " +
				"sad.company_cd, sad.office_cd, sad.sad_term_id, sad.sales_no, sad.sales_details_no " +
			"FROM " +
				"sales sal " +
			"INNER JOIN " +
				"sales_details sad " +
			"ON " +
					"sad.company_cd = sal.company_cd " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sad_goods_group = /*goodsGroup*/ " +	// 商品グループ
			"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = true " +		// 社販フラグ：true(社販)
				"AND sal.sal_ha_user_id = /*haUserId*/ " +		// レジ担当者ID
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY " +
				"sad.company_cd, sad.office_cd, sad.sad_term_id, sad.sales_no, sad.sales_details_no " +
		") salkey " +
		"INNER JOIN " +
			"sales_details sad " +
		"ON " +
				"sad.company_cd = salkey.company_cd " +
			"AND sad.office_cd = salkey.office_cd " +
			"AND sad.sad_term_id = salkey.sad_term_id " +
			"AND sad.sales_no = salkey.sales_no " +
			"AND sad.sales_details_no = salkey.sales_details_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId", "goodsGroup" })
	public Long selectCompanySalesGoodsGroupSalesMonths( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId, String goodsGroup );


//### 7.10.5 次回予約
//	/**
//	 * 次回予約受付数
//	 * @param 会社コード
//	 * @param 担当
//	 * @param 対象範囲From
//	 * @param 対象範囲To
//	 * @param システム日付
//	 * @return 次回予約受付数
//	 * @author css m.fujiwara
//	 * @since 2014.05.28
//	 */
//	@Sql(
//			"SELECT count(1) " +
//			"FROM " +
//			" (SELECT " +
//			"   res.company_cd, " +
//			"   res.office_cd, " +
//			"   res.reservation_cd, " +
//			"   res.kaiin_no, " +
//			"   res.Reservation_date, " +
//			"   res.reg_date " +
//			"  FROM reservation res, " +
//			"   (SELECT " +
//			"     kaiin_no, " +
//			"     reservation_date, " +
//			"     reservation_cd, " +
//			"     case " +
//			"      when psmc.psmc_next_reserve_within_days > 0 then " +
//			"       (select a.Reservation_date::date + psmc.psmc_next_reserve_within_days) " +
//			"      when psm.psm_next_reserve_within_days  > 0 then " +
//			"       (select a.Reservation_date::date + psm.psm_next_reserve_within_days) " +
//			"      else  " +
//			"       to_date(/*endDate*/, 'YYYY-MM-DD')  " +
//			"     end as next_reserve_date_to " +
//			"    FROM " +
//			"     (SELECT " +
//			"       company_cd, " +
//			"       office_cd, " +
//			"       kaiin_no, " +
//			"       max(Reservation_date) as reservation_date, " +
//			"       max(reservation_cd) as reservation_cd " +
//			"      FROM reservation " +
//			"      WHERE company_cd = /*companyCd*/ " +
//			"       AND office_cd = /*officeCd*/ " +
//			"       AND tantou_id = /*tantouId*/ " +
//			"       AND reservation_date >= to_timestamp(/*sysDate*/, 'YYYY-MM-DD') - cast('1 years' as INTERVAL) " +
//			"       AND delete_flag = false " +
//			"       AND completed_flag = true " +
//			"      GROUP BY " +
//			"       company_cd, " +
//			"       office_cd, " +
//			"       kaiin_no " +
//			"     ) a, " +
//			"     (select * from pos_system_manage_company where company_cd = /*companyCd*/) psmc, " +
//			"     (select * from pos_system_manage where company_cd = /*companyCd*/) psm " +
//			"    WHERE psmc.company_cd =a.company_cd " +
//			"     AND psm.company_cd = a.company_cd " +
//			"     AND psm.office_cd = a.office_cd " +
//			"   ) b " +
//			"  WHERE res.company_cd = /*companyCd*/ " +
//			"   AND res.office_cd = /*officeCd*/ " +
//			"   AND res.tantou_id = /*tantouId*/ " +
//			"   AND res.kaiin_no = b.kaiin_no " +
//			"   AND res.reservation_cd <> b.reservation_cd " +
//			"   AND res.reg_date::date = b.reservation_date::date " +
//			"   AND res.delete_flag = false " +
//			"   AND res.reservation_date >= to_timestamp(/*startDate*/, 'YYYY-MM-DD') " +
//			" ) c "
//	)
//	@Arguments( { "companyCd", "officeCd", "tantouId", "startDate", "endDate", "sysDate" })
//	public Integer selectCountNextReserveSalesReport( Integer companyCd, Integer officeCd, String tantouId, String startDate, String endDate, String sysDate );
	/**
	 * 次回予約受付数
	 *
	 * @param 会社コード
	 * @param 担当
	 * @param 営業日開始
	 * @param 営業日終了
	 * @return 次回予約受付数
	 */
	@Sql(
			"SELECT COUNT(DISTINCT kaiin_no) " +
			"FROM reservation r1 " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND tantou_id = /*tantouId*/ " +
			"AND reservation_date BETWEEN /*startOpenDate*/ and /*endOpenDate*/ " +
			"AND completed_flag = true " +
			"AND delete_flag = false " +
			"AND kaiin_no IS NOT NULL " +
			"AND EXISTS ( " +
				"SELECT 1 " +
				"FROM reservation r2 " +
				"WHERE company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND delete_flag = false " +
				"AND reg_date " +
					"BETWEEN get_open_start_date_time(r1.company_cd, r1.office_cd, r1.reservation_date::date) " +
					"AND get_open_switching_date_time(r1.company_cd, r1.office_cd, r1.reservation_date::date) " +
				"AND r1.company_cd = r2.company_cd " +
				"AND r1.office_cd = r2.office_cd " +
				"AND r1.reservation_cd != r2.reservation_cd " +
				"AND r1.kaiin_no = r2.kaiin_no " +
				"AND r1.reservation_date <= r2.reservation_date " +
				"AND r1.reservation_start_time < r2.reservation_start_time " +
			")"
	)
	@Arguments( { "companyCd", "officeCd", "tantouId", "startOpenDate", "endOpenDate" })
	public Integer selectCountNextReserveSalesReport( Integer companyCd, Integer officeCd, String tantouId, Date startOpenDate, Date endOpenDate );
	/**
	 * 総主担当顧客数
	 * @param 会社コード
	 * @param 担当
	 * @param 対象範囲From
	 * @param 対象範囲To
	 * @return 総主担当顧客数
	 * @author css m.fujiwara
	 * @since 2014.05.28
	 */
	@Sql(
		"SELECT count(DISTINCT r.kaiin_no) " +
		"FROM reservation r " +
		"WHERE r.company_cd = /*companyCd*/ " +
		"AND r.office_cd = /*officeCd*/ " +
		"AND r.tantou_id = /*tantouId*/ " +
		"AND to_char(r.reservation_date,'yyyy-MM-dd') >= /*startDate*/ " +
		"AND to_char(r.reservation_date,'yyyy-MM-dd') <= /*endDate*/ " +
		"AND r.delete_flag = false " +
		"AND r.completed_flag = true " +
		"AND r.kaiin_no IS NOT NULL "
	)
	@Arguments( { "companyCd", "officeCd", "tantouId", "startDate", "endDate" })
	public Integer selectCountMainTantouSalesSalesReport( Integer companyCd, Integer officeCd, String tantouId, String startDate, String endDate );

//###  7.11  再来店率データ
	/**
	 * 再来店分析(3ヶ月 と 6ヶ月の違いは指定する分析開始月が異なるだけ)
	 * @param companyCd		会社コード
	 * @param haUserId		販促ユーザID
	 * @param staMonth		分析開始月
	 * @param endMonth		分析終了月
	 * @param monthCount	分析月数
	 * @return 再来店分析データ
	 */
	@Sql(
			"WITH hire_purchase_receipt_temp AS ( \r\n" +
				//売掛金支払
			"    SELECT DISTINCT \r\n" +
			"        company_cd, office_cd, term_id, sales_no \r\n" +
			"    FROM hire_purchase_receipt \r\n" +
			"    WHERE company_cd = /*companyCd*/23 \r\n" +
			"    AND office_cd = /*officeCd*/109 \r\n" +
			"), returned_receipt_temp AS ( \r\n" +
				//返品元
			"    SELECT DISTINCT \r\n" +
			"        company_cd, sal_returned_office_cd, sal_returned_term_id, sal_returned_resheet_no \r\n" +
			"    FROM sales \r\n" +
			"    WHERE company_cd = /*companyCd*/23 \r\n" +
			"    AND sal_returned_office_cd = /*officeCd*/109 \r\n" +
			"    AND (sales_tickets_kbn <> 1 OR sales_tickets_kbn IS NULL) \r\n" +
			"), salr AS ( \r\n" +
			//分析開始月+1月 から 分析終了月 間の売上データを検索
			"        SELECT \r\n" +
			"            s.office_cd, s.sal_term_id, s.sal_group_no, s.sal_open_date, s.sal_kaiin_no \r\n" +
			"        FROM ( \r\n" +
			"            SELECT \r\n" +
			"                s.company_cd, s.office_cd, s.sal_term_id, s.sales_no \r\n" +
			"            FROM sales s \r\n" +
			"            INNER JOIN sales_staff ss \r\n" +
			"            ON ss.company_cd = /*companyCd*/23 \r\n" +
			"            AND ss.office_cd = /*officeCd*/109 \r\n" +
			"            AND ss.office_cd = s.office_cd \r\n" +
			"            AND ss.term_id = s.sal_term_id \r\n" +
			"            AND ss.sales_no = s.sales_no \r\n" +
			//"            AND ss.ha_user_id = /*haUserId*/'azul' \r\n" +		//再来店分析で担当が違っていても来店したことにしているのでコメントアウト
			"            WHERE s.company_cd = /*companyCd*/23 \r\n" +
			"            AND tochar(s.sal_open_date ,'yyyy/MM') \r\n" +
			"                    BETWEEN to_char(to_timestamp (/*startMonth*/'2018-06-01' ,'YYYY-MM-DD') + CAST ('1 months' AS INTERVAL) ,'yyyy/MM') \r\n" +
			"                        AND to_char(to_timestamp (/*endMonth*/'2018-08-31' ,'YYYY-MM-DD') ,'yyyy/MM') \r\n" +
			"            AND s.sal_returned_flg = '0' \r\n" +									//返品伝票区分(購入データ) 返品は除く
			"            AND s.sal_kaiin_no IS NOT NULL \r\n" +
			"            AND s.sal_sale_proceeds >= 0 \r\n" +									//返品・マイナス会計を除く
			"            AND (s.sales_tickets_kbn <> 1 OR s.sales_tickets_kbn IS NULL) \r\n" +	//チケット解約の解約料を除く
			"            AND NOT EXISTS ( \r\n" +
			"                SELECT 1 FROM hire_purchase_receipt_temp hprt \r\n" +
			"                WHERE s.company_cd = hprt.company_cd \r\n" +
			"                AND s.office_cd = hprt.office_cd \r\n" +
			"                AND s.sal_term_id = hprt.term_id \r\n" +
			"                AND s.sales_no = hprt.sales_no \r\n" +
			"            ) \r\n" +
			"            AND NOT EXISTS ( \r\n" +
			"                SELECT 1 FROM returned_receipt_temp rrt \r\n" +
			"                WHERE s.company_cd = rrt.company_cd \r\n" +
			"                AND s.office_cd = rrt.sal_returned_office_cd \r\n" +
			"                AND s.sal_term_id = rrt.sal_returned_term_id \r\n" +
			"                AND s.sales_no = rrt.sal_returned_resheet_no \r\n" +
			"            ) \r\n" +
			"            GROUP BY s.company_cd, s.office_cd, s.sal_term_id, s.sales_no \r\n" +
			"        ) sal_staff \r\n" +
			"        INNER JOIN sales s \r\n" +
			"        ON s.company_cd = /*companyCd*/23 \r\n" +
			"        AND s.office_cd = /*officeCd*/109 \r\n" +
			"        AND s.office_cd = sal_staff.office_cd \r\n" +
			"        AND s.sal_term_id = sal_staff.sal_term_id \r\n" +
			"        AND s.sales_no = sal_staff.sales_no \r\n" +
			"        AND s.sal_returned_flg = '0' \r\n" +									//返品伝票区分(購入データ) 返品は除く
			"        AND s.sal_kaiin_no IS NOT NULL \r\n" +									//返品・マイナス会計を除く
			"        AND s.sal_sale_proceeds >= 0 \r\n" +
			"        AND (s.sales_tickets_kbn <> 1 OR s.sales_tickets_kbn IS NULL) \r\n" +	//チケット解約の解約料を除く
			"        AND NOT EXISTS ( \r\n" +
			"            SELECT 1 FROM hire_purchase_receipt_temp hprt \r\n" +
			"            WHERE s.company_cd = hprt.company_cd \r\n" +
			"            AND s.office_cd = hprt.office_cd \r\n" +
			"            AND s.sal_term_id = hprt.term_id \r\n" +
			"            AND s.sales_no = hprt.sales_no \r\n" +
			"        ) \r\n" +
			"        AND NOT EXISTS ( \r\n" +
			"            SELECT 1 FROM returned_receipt_temp rrt \r\n" +
			"            WHERE s.company_cd = rrt.company_cd \r\n" +
			"            AND s.office_cd = rrt.sal_returned_office_cd \r\n" +
			"            AND s.sal_term_id = rrt.sal_returned_term_id \r\n" +
			"            AND s.sales_no = rrt.sal_returned_resheet_no \r\n" +
			"        ) \r\n" +
			"    ),  \r\n" +
			"salp AS ( \r\n" +
					//分析開始月 より 古い売上データを検索
			"        SELECT \r\n" +
			"            s.office_cd, s.sal_term_id, s.sal_group_no, s.sal_kaiin_no \r\n" +
			"        FROM ( \r\n" +
			"            SELECT \r\n" +
			"                s.company_cd, s.office_cd, s.sal_term_id, s.sales_no \r\n" +
			"            FROM sales s \r\n" +
			"            INNER JOIN sales_staff ss \r\n" +
			"            ON ss.company_cd = /*companyCd*/23 \r\n" +
			"            AND ss.office_cd = /*officeCd*/109 \r\n" +
			"            AND ss.office_cd = s.office_cd \r\n" +
			"            AND ss.term_id = s.sal_term_id \r\n" +
			"            AND ss.sales_no = s.sales_no \r\n" +
			"            AND ss.ha_user_id = /*haUserId*/'azul' \r\n" +
			"            WHERE s.company_cd = /*companyCd*/23 \r\n" +
			"            AND tochar (s.sal_open_date ,'yyyy/MM') < to_char (to_timestamp (/*startMonth*/'2018-06-01' ,'YYYY-MM-DD') ,'yyyy/MM') \r\n" +
			"            AND s.sal_returned_flg = '0' \r\n" +									//返品伝票区分(購入データ) 返品は除く
			"            AND s.sal_kaiin_no IS NOT NULL \r\n" +									//返品・マイナス会計を除く
			"            AND s.sal_sale_proceeds >= 0 \r\n" +
			"            AND (s.sales_tickets_kbn <> 1 OR s.sales_tickets_kbn IS NULL) \r\n" +	//チケット解約の解約料を除く
			"            AND NOT EXISTS ( \r\n" +
			"                SELECT 1 FROM hire_purchase_receipt_temp hprt \r\n" +
			"                WHERE s.company_cd = hprt.company_cd \r\n" +
			"                AND s.office_cd = hprt.office_cd \r\n" +
			"                AND s.sal_term_id = hprt.term_id \r\n" +
			"                AND s.sales_no = hprt.sales_no \r\n" +
			"            ) \r\n" +
			"            AND NOT EXISTS ( \r\n" +
			"                SELECT 1 FROM returned_receipt_temp rrt \r\n" +
			"                WHERE s.company_cd = rrt.company_cd \r\n" +
			"                AND s.office_cd = rrt.sal_returned_office_cd \r\n" +
			"                AND s.sal_term_id = rrt.sal_returned_term_id \r\n" +
			"                AND s.sales_no = rrt.sal_returned_resheet_no \r\n" +
			"            ) \r\n" +
			"            GROUP BY s.company_cd, s.office_cd, s.sal_term_id, s.sales_no \r\n" +
			"        ) sal_staff \r\n" +
			"        INNER JOIN sales s \r\n" +
			"        ON s.company_cd = /*companyCd*/23 \r\n" +
			"        AND s.office_cd = /*officeCd*/109 \r\n" +
			"        AND s.office_cd = sal_staff.office_cd \r\n" +
			"        AND s.sal_term_id = sal_staff.sal_term_id \r\n" +
			"        AND s.sales_no = sal_staff.sales_no \r\n" +
			"        AND s.sal_returned_flg = '0' \r\n" +									//返品伝票区分(購入データ) 返品は除く
			"        AND s.sal_kaiin_no IS NOT NULL \r\n" +
			"        AND s.sal_sale_proceeds >= 0 \r\n" +									//返品・マイナス会計を除く
			"        AND (s.sales_tickets_kbn <> 1 OR s.sales_tickets_kbn IS NULL) \r\n" +	//チケット解約の解約料を除く
			"        AND NOT EXISTS ( \r\n" +
			"            SELECT 1 FROM hire_purchase_receipt_temp hprt \r\n" +
			"            WHERE s.company_cd = hprt.company_cd \r\n" +
			"            AND s.office_cd = hprt.office_cd \r\n" +
			"            AND s.sal_term_id = hprt.term_id \r\n" +
			"            AND s.sales_no = hprt.sales_no \r\n" +
			"        ) \r\n" +
			"        AND NOT EXISTS ( \r\n" +
			"            SELECT 1 FROM returned_receipt_temp rrt \r\n" +
			"            WHERE s.company_cd = rrt.company_cd \r\n" +
			"            AND s.office_cd = rrt.sal_returned_office_cd \r\n" +
			"            AND s.sal_term_id = rrt.sal_returned_term_id \r\n" +
			"            AND s.sales_no = rrt.sal_returned_resheet_no \r\n" +
			"        ) \r\n" +
			"    ),  \r\n" +
			"salpfr_temp1 AS ( \r\n" +
			"    SELECT \r\n" +
					//分析開始月より古い売上から来店回数を選択 0,1,2,3
					//(DISTINCT salf.office_cd || '-' || salf.sal_term_id || '-' || salf.sal_group_no)は組番号を除外する処理(現状組番号は未使用)
			"        CASE \r\n" +
			"            WHEN COUNT (DISTINCT salp.office_cd || '-' || salp.sal_term_id || '-' || salp.sal_group_no) = 0 THEN '0' \r\n" +
			"            WHEN COUNT (DISTINCT salp.office_cd || '-' || salp.sal_term_id || '-' || salp.sal_group_no) = 1 THEN '1' \r\n" +
			"            WHEN COUNT (DISTINCT salp.office_cd || '-' || salp.sal_term_id || '-' || salp.sal_group_no) = 2 THEN '2' \r\n" +
			"            ELSE '3' \r\n" +
			"        END AS firstVisitKbn \r\n" +
					//分析開始月データ 会員番号
			"        ,salf.sal_kaiin_no \r\n" +
			"    FROM ( \r\n" +
					//分析開始月データ 会員番号
			"        SELECT \r\n" +
			"            salf.company_cd, salf.office_cd, salf.sal_term_id, salf.sales_no \r\n" +
			"        FROM sales salf \r\n" +
			"        INNER JOIN kokyaku kya \r\n" +
			"        ON kya.company_cd = /*companyCd*/23 \r\n" +
			"        AND kya.kya_kaiin_no = salf.sal_kaiin_no \r\n" +
			"        INNER JOIN sales_staff ss \r\n" +
			"        ON ss.company_cd = /*companyCd*/23 \r\n" +
			"        AND ss.office_cd = /*officeCd*/109 \r\n" +
			"        AND ss.term_id = salf.sal_term_id \r\n" +
			"        AND ss.sales_no = salf.sales_no \r\n" +
			"        AND ss.ha_user_id = /*haUserId*/'azul' \r\n" +
			"        WHERE salf.company_cd = /*companyCd*/23 \r\n" +
			"        AND salf.office_cd = /*officeCd*/109 \r\n" +
			"        AND tochar(salf.sal_open_date ,'yyyy/MM') = to_char(to_timestamp (/*startMonth*/'2018-06-01', 'YYYY-MM-DD') ,'yyyy/MM') \r\n" +
			"        AND salf.sal_returned_flg = '0' \r\n" +										//返品伝票区分(購入データ) 返品は除く
			"        AND salf.sal_kaiin_no IS NOT NULL \r\n" +
			"        AND salf.sal_sale_proceeds >= 0 \r\n" +										//返品・マイナス会計を除く
			"        AND (salf.sales_tickets_kbn <> 1 OR salf.sales_tickets_kbn IS NULL) \r\n" +	//チケット解約の解約料を除く
			"        AND NOT EXISTS ( \r\n" +
			"            SELECT 1 FROM hire_purchase_receipt_temp hprt \r\n" +
			"            WHERE salf.company_cd = hprt.company_cd \r\n" +
			"            AND salf.office_cd = hprt.office_cd \r\n" +
			"            AND salf.sal_term_id = hprt.term_id \r\n" +
			"            AND salf.sales_no = hprt.sales_no \r\n" +
			"        ) \r\n" +
			"        AND NOT EXISTS ( \r\n" +
			"            SELECT 1 FROM returned_receipt_temp rrt \r\n" +
			"            WHERE salf.company_cd = rrt.company_cd \r\n" +
			"            AND salf.office_cd = rrt.sal_returned_office_cd \r\n" +
			"            AND salf.sal_term_id = rrt.sal_returned_term_id \r\n" +
			"            AND salf.sales_no = rrt.sal_returned_resheet_no \r\n" +
			"        ) \r\n" +
			"        GROUP BY salf.company_cd, salf.office_cd, salf.sal_term_id, salf.sales_no \r\n" +
			"    ) salkey \r\n" +
			"    INNER JOIN sales salf \r\n" +
			"    ON salf.company_cd = /*companyCd*/23 \r\n" +
			"    AND salf.office_cd = /*officeCd*/109 \r\n" +
			"    AND salf.office_cd = salkey.office_cd \r\n" +
			"    AND salf.sal_term_id = salkey.sal_term_id \r\n" +
			"    AND salf.sales_no = salkey.sales_no \r\n" +
			"	    AND salf.sal_returned_flg = '0' \r\n" +										//返品伝票区分(購入データ) 返品は除く
			"	    AND salf.sal_kaiin_no IS NOT NULL \r\n" +
			"	    AND salf.sal_sale_proceeds >= 0 \r\n" +										//返品・マイナス会計を除く
			"	    AND (salf.sales_tickets_kbn <> 1 OR salf.sales_tickets_kbn IS NULL) \r\n" +	//チケット解約の解約料を除く
			"	    AND NOT EXISTS ( \r\n" +
			"	        SELECT 1 FROM hire_purchase_receipt_temp hprt \r\n" +
			"	        WHERE salf.company_cd = hprt.company_cd \r\n" +
			"	        AND salf.office_cd = hprt.office_cd \r\n" +
			"	        AND salf.sal_term_id = hprt.term_id \r\n" +
			"	        AND salf.sales_no = hprt.sales_no \r\n" +
			"	    ) \r\n" +
			"	    AND NOT EXISTS ( \r\n" +
			"	        SELECT 1 FROM returned_receipt_temp rrt \r\n" +
			"	        WHERE salf.company_cd = rrt.company_cd \r\n" +
			"	        AND salf.office_cd = rrt.sal_returned_office_cd \r\n" +
			"	        AND salf.sal_term_id = rrt.sal_returned_term_id \r\n" +
			"	        AND salf.sales_no = rrt.sal_returned_resheet_no \r\n" +
			"	    ) \r\n" +
			"    INNER JOIN kokyaku kya \r\n" +
			"    ON kya.company_cd = /*companyCd*/23 \r\n" +
			"    AND kya.kya_kaiin_no = salf.sal_kaiin_no \r\n" +
			"    LEFT JOIN salp salp \r\n" +
			"    ON salp.sal_kaiin_no = salf.sal_kaiin_no \r\n" +
			"    GROUP BY salf.sal_kaiin_no \r\n" +
			"), \r\n" +
			"salpfr_temp2 AS ( \r\n" +
			"    SELECT \r\n" +
					//分析開始月データ 会員番号
			"        salf.sal_kaiin_no \r\n" +
					//分析開始月 から 再来店した年月を作成
			"        ,CASE WHEN COUNT(DISTINCT salf.office_cd || '-' || salf.sal_term_id || '-' || salf.sal_group_no) > 1 \r\n" +
			"            THEN to_char(to_timestamp (/*startMonth*/'2018-06-01','YYYY-MM-DD') ,'yyyy/MM') \r\n" +	//分析開始月に再来店
			"            ELSE MIN(to_char(salr.sal_open_date ,'yyyy/MM')) \r\n" +									//一番古い営業日(分析開始月の翌月以降の来店日 NULLの可能性あり)
			"        END AS return_months \r\n" +
			"    FROM ( \r\n" +
					//分析開始月データ 会員番号
			"        SELECT \r\n" +
			"            salf.company_cd, salf.office_cd, salf.sal_term_id, salf.sales_no \r\n" +
			"        FROM sales salf \r\n" +
			"        INNER JOIN kokyaku kya \r\n" +
			"        ON kya.company_cd = /*companyCd*/23 \r\n" +
			"        AND kya.kya_kaiin_no = salf.sal_kaiin_no \r\n" +
			"        INNER JOIN sales_staff ss \r\n" +
			"        ON ss.company_cd = /*companyCd*/23 \r\n" +
			"        AND ss.office_cd = /*officeCd*/109 \r\n" +
			"        AND ss.term_id = salf.sal_term_id \r\n" +
			"        AND ss.sales_no = salf.sales_no \r\n" +
			"        AND ss.ha_user_id = /*haUserId*/'azul' \r\n" +
			"        WHERE salf.company_cd = /*companyCd*/23 \r\n" +
			"        AND salf.office_cd = /*officeCd*/109 \r\n" +
			"        AND tochar(salf.sal_open_date ,'yyyy/MM') = to_char(to_timestamp (/*startMonth*/'2018-06-01', 'YYYY-MM-DD') ,'yyyy/MM') \r\n" +
			"        AND salf.sal_returned_flg = '0' \r\n" +										//返品伝票区分(購入データ) 返品は除く
			"        AND salf.sal_kaiin_no IS NOT NULL \r\n" +
			"        AND salf.sal_sale_proceeds >= 0 \r\n" +										//返品・マイナス会計を除く
			"        AND (salf.sales_tickets_kbn <> 1 OR salf.sales_tickets_kbn IS NULL) \r\n" +	//チケット解約の解約料を除く
			"        AND NOT EXISTS ( \r\n" +
			"            SELECT 1 FROM hire_purchase_receipt_temp hprt \r\n" +
			"            WHERE salf.company_cd = hprt.company_cd \r\n" +
			"            AND salf.office_cd = hprt.office_cd \r\n" +
			"            AND salf.sal_term_id = hprt.term_id \r\n" +
			"            AND salf.sales_no = hprt.sales_no \r\n" +
			"        ) \r\n" +
			"        AND NOT EXISTS ( \r\n" +
			"            SELECT 1 FROM returned_receipt_temp rrt \r\n" +
			"            WHERE salf.company_cd = rrt.company_cd \r\n" +
			"            AND salf.office_cd = rrt.sal_returned_office_cd \r\n" +
			"            AND salf.sal_term_id = rrt.sal_returned_term_id \r\n" +
			"            AND salf.sales_no = rrt.sal_returned_resheet_no \r\n" +
			"        ) \r\n" +
			"        GROUP BY salf.company_cd, salf.office_cd, salf.sal_term_id, salf.sales_no \r\n" +
			"    ) salkey \r\n" +
			"    INNER JOIN sales salf \r\n" +
			"    ON salf.company_cd = /*companyCd*/23 \r\n" +
			"    AND salf.office_cd = /*officeCd*/109 \r\n" +
			"    AND salf.office_cd = salkey.office_cd \r\n" +
			"    AND salf.sal_term_id = salkey.sal_term_id \r\n" +
			"    AND salf.sales_no = salkey.sales_no \r\n" +
			"	    AND salf.sal_returned_flg = '0' \r\n" +										//返品伝票区分(購入データ) 返品は除く
			"	    AND salf.sal_kaiin_no IS NOT NULL \r\n" +
			"	    AND salf.sal_sale_proceeds >= 0 \r\n" +										//返品・マイナス会計を除く
			"	    AND (salf.sales_tickets_kbn <> 1 OR salf.sales_tickets_kbn IS NULL) \r\n" +	//チケット解約の解約料を除く
			"	    AND NOT EXISTS ( \r\n" +
			"	        SELECT 1 FROM hire_purchase_receipt_temp hprt \r\n" +
			"	        WHERE salf.company_cd = hprt.company_cd \r\n" +
			"	        AND salf.office_cd = hprt.office_cd \r\n" +
			"	        AND salf.sal_term_id = hprt.term_id \r\n" +
			"	        AND salf.sales_no = hprt.sales_no \r\n" +
			"	    ) \r\n" +
			"	    AND NOT EXISTS ( \r\n" +
			"	        SELECT 1 FROM returned_receipt_temp rrt \r\n" +
			"	        WHERE salf.company_cd = rrt.company_cd \r\n" +
			"	        AND salf.office_cd = rrt.sal_returned_office_cd \r\n" +
			"	        AND salf.sal_term_id = rrt.sal_returned_term_id \r\n" +
			"	        AND salf.sales_no = rrt.sal_returned_resheet_no \r\n" +
			"	    ) \r\n" +
			"    INNER JOIN kokyaku kya \r\n" +
			"    ON kya.company_cd = /*companyCd*/23 \r\n" +
			"    AND kya.kya_kaiin_no = salf.sal_kaiin_no \r\n" +
			"    LEFT JOIN salr salr \r\n" +
			"    ON salr.sal_kaiin_no = salf.sal_kaiin_no \r\n" +
			"    GROUP BY salf.sal_kaiin_no \r\n" +
			"), \r\n" +
			"salpfr AS ( \r\n" +
			"    SELECT \r\n" +
			"    salpfr_temp1.firstVisitKbn AS firstVisitKbn \r\n" +
			"    ,salpfr_temp1.sal_kaiin_no AS sal_kaiin_no \r\n" +
			"    ,salpfr_temp2.return_months AS return_months \r\n" +
			"    FROM salpfr_temp1 \r\n" +
			"    LEFT JOIN salpfr_temp2 \r\n" +
			"    ON salpfr_temp1.sal_kaiin_no = salpfr_temp2.sal_kaiin_no \r\n" +
			") \r\n" +
			"SELECT \r\n" +
				//分析開始月より古い売上データが存在しなければ '0'【新規】、1つだけの場合は '1'【2回目】...
			"    kbn.firstVisitKbn AS firstVisitKbn \r\n" +
				//分析開始月の売上データに存在する会員数(firstVisit)
			"    ,COUNT(salpfr.sal_kaiin_no) AS firstVisit \r\n" +
				//会員番号と来店月があれば 1 その他は 0 の合計値 (再来店数)
			"    ,COALESCE(SUM(CASE WHEN salpfr.sal_kaiin_no IS NOT NULL AND salpfr.return_months IS NOT NULL THEN 1 ELSE 0 END) ,0) AS revisitTotalCount \r\n" +
				//revisitTotalCountの値 ÷ 分析開始月に来店した会員数 (再来店率)
			"    ,CASE WHEN NOT COALESCE(CAST(COUNT (salpfr.sal_kaiin_no) AS decimal) ,0) = 0 \r\n" +
			"        THEN COALESCE(CAST(SUM(CASE WHEN salpfr.sal_kaiin_no IS NOT NULL AND salpfr.return_months IS NOT NULL THEN 1 ELSE 0 END ) AS decimal) ,0) \r\n" +
			"                        / COALESCE (CAST (COUNT (salpfr.sal_kaiin_no) AS decimal) ,0) \r\n" +
			"        ELSE 0 END AS revisitTotalPercent \r\n" +
			"FROM \r\n" +
			"( \r\n" +
			"    SELECT '0' AS firstVisitKbn \r\n" +
			"    UNION ALL \r\n" +
			"    SELECT '1' AS firstVisitKbn \r\n" +
			"    UNION ALL \r\n" +
			"    SELECT '2' AS firstVisitKbn \r\n" +
			"    UNION ALL \r\n" +
			"    SELECT '3' AS firstVisitKbn \r\n" +
			") kbn \r\n" +
			"LEFT JOIN salpfr salpfr \r\n" +
			"ON kbn.firstVisitKbn = salpfr.firstVisitKbn \r\n" +
			"GROUP BY kbn.firstVisitKbn " +
			"ORDER BY kbn.firstVisitKbn "
		)
		@Arguments( { "companyCd", "officeCd", "startMonth", "endMonth", "haUserId" })
		public List<SalesReportTantouDto> selectRivisitMonths( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth, String haUserId );


//### 7.12  アプローチ商品
	/**
	 * 指定された担当の月次 アプローチ商品ごとの成否件数 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return  アプローチ商品ごとの成否件数
	 */
	@Sql(
		"SELECT " +
			"ar.approach_goods_id, gop.gds_goods_name " +
			",COALESCE(SUM(CASE WHEN ar.approach_result = true THEN 1 ELSE 0 END),0) AS trueCount " +
			",COALESCE(SUM(CASE WHEN ar.approach_result <> true THEN 1 ELSE 0 END),0) AS falseCount " +

		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +

			"INNER JOIN hmma02103_stask_sales_staff_temp ss " +
				"ON ss.company_cd = sal.company_cd " +
				"AND ss.office_cd = sal.office_cd " +
				"AND ss.term_id = sal.sal_term_id " +
				"AND ss.sales_no = sal.sales_no " +
				"AND ss.ha_user_id = /*haUserId*/ " +
				"AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND ss.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date >= /*startMonth*/ " +
				"AND sal.sal_open_date <= /*endMonth*/ " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"INNER JOIN hmma02103_stask_sales_temp sa " +
			"ON sa.company_cd = salkey.company_cd " +
			"AND sa.office_cd = salkey.office_cd " +
			"AND sa.sal_term_id = salkey.sal_term_id " +
			"AND sa.sales_no = salkey.sales_no " +

		"INNER JOIN approach_result ar " +
			"ON ar.company_cd = salkey.company_cd " +
			"AND ar.office_cd = salkey.office_cd " +
			"AND ar.term_id = salkey.sal_term_id " +
			"AND ar.sales_no = salkey.sales_no " +

		"INNER JOIN hmma02103_stask_goods_of_period_temp gop " +
			"ON gop.company_cd = salkey.company_cd " +
			"AND gop.gds_goods_id = ar.approach_goods_id " +
//			"AND gop.op_start_date <= sa.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
//			"AND gop.op_end_date > sa.sal_sales_date "+			// 売上日時 が 期間化終了日時 より前

		"GROUP BY ar.approach_goods_id, gop.gds_goods_name "
	)
	@Arguments( { "companyCd", "officeCd", "startMonth", "endMonth", "haUserId" })
	public List<SalesReportTantouDto> selectTantouApproachResultMonths( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth, String haUserId );


	/**
	 * 指定された期間の担当ごと 総滞在時間 取得
	 * @param 会社コード
	 * @param 担当
	 * @param 開始日付
	 * @param 終了日付
	 * @return 総滞在時間
	 */
	@Sql(
		"SELECT CAST(SUM(EXTRACT(EPOCH FROM r.stay_time)/60) as integer) as total  " +
		"FROM reservation r " +

		"INNER JOIN sales s " +
		"ON r.company_cd = s.company_cd " +
		"AND r.sal_office_cd = s.office_cd " +
		"AND r.sal_term_id = s.sal_term_id " +
		"AND r.sales_no = s.sales_no " +

		"WHERE r.company_cd = /*companyCd*/  " +
		"AND r.office_cd = /*officeCd*/ " +
		"AND r.tantou_id = /*tantouId*/  " +
		"AND r.delete_flag = false  " +
		"AND r.accept_flg = true " +
		"AND r.account_flg = true " +
		"AND to_char(s.sal_open_date,'yyyy-MM-dd') >= /*startDate*/ " +
		"AND to_char(s.sal_open_date,'yyyy-MM-dd') <= /*endDate*/ "
		)
		@Arguments( { "companyCd", "officeCd", "tantouId", "startDate", "endDate" })
		public Integer selectTotalStayTimeRange( Integer companyCd, Integer officeCd, String tantouId, String startDate, String endDate );

	/**
	 * 指定された期間の担当ごと 総目安時間 取得
	 * @param 会社コード
	 * @param 担当
	 * @param 開始日付
	 * @param 終了日付
	 * @return 総滞在時間
	 */
	@Sql(
		"SELECT SUM(total) FROM ( " +

		"SELECT  " +
			"CAST(SUM(EXTRACT(EPOCH FROM CAST(sd.sad_working_mins AS timestamp with time zone))/60) as integer) AS total " +
		"FROM hmma02103_stask_reservation_temp r  " +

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

		"WHERE r.company_cd = /*companyCd*/  " +
		"AND r.office_cd = /*officeCd*/ " +
		"AND r.tantou_id = /*tantouId*/  " +
		"AND r.delete_flag = false " +
		"AND r.accept_flg = true " +
		"AND r.account_flg = true " +
		"AND to_char(s.sal_open_date,'yyyy-MM-dd') >= /*startDate*/ " +
		"AND to_char(s.sal_open_date,'yyyy-MM-dd') <= /*endDate*/ " +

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
			"AND sct.delete_flag = false ) sctd " +
		"ON s.company_cd = sctd.company_cd " +
		"AND s.office_cd = sctd.used_office_cd " +
		"AND s.sal_term_id = sctd.used_term_id " +
		"AND s.sales_no = sctd.used_sales_no " +

		"WHERE r.company_cd = /*companyCd*/ " +
		"AND r.office_cd = /*officeCd*/ " +
		"AND r.tantou_id = /*tantouId*/  " +
		"AND r.delete_flag = false " +
		"AND r.accept_flg = true " +
		"AND r.account_flg = true " +
		"AND to_char(s.sal_open_date,'yyyy-MM-dd') >= /*startDate*/ " +
		"AND to_char(s.sal_open_date,'yyyy-MM-dd') <= /*endDate*/ " +
		") r "
		)
		@Arguments( { "companyCd", "officeCd", "tantouId", "startDate", "endDate" })
		public Integer selectStandardStayTimeRange( Integer companyCd, Integer officeCd, String tantouId, String startDate, String endDate );

	/**
	 * 指定された期間の担当ごと 総測定施術時間 取得
	 * 測定施術時間がない場合、デフォルト値として売上明細の施術時間を取得
	 * @param 会社コード
	 * @param 担当
	 * @param 開始日付
	 * @param 終了日付
	 * @return 総施術時間、施術回数
	 */
	@Sql(
		"SELECT SUM(t1.total)/60 AS totaltime, SUM(t1.count) AS count FROM ( " +
				//測定施術時間(商品ごと)
				"SELECT " +
					"CAST(SUM(EXTRACT(EPOCH FROM CAST((tt.treatment_time) AS timestamp with time zone))) as integer) AS total, " +
					"COUNT(tt.*) as count " +
				"FROM hmma02103_stask_reservation_temp r " +
				"LEFT JOIN reservation_details rd " +
				"on r.company_cd = rd.company_cd " +
				"AND r.office_cd = rd.office_cd " +
				"AND r.term_id = rd.term_id " +
				"AND r.reservation_cd = rd.reservation_cd " +

				"INNER JOIN hmma02103_stask_sales_temp s " +
				"on r.company_cd = s.company_cd " +
				"AND r.office_cd = s.office_cd  " +
				"AND r.sal_term_id = s.sal_term_id " +
				"AND r.sales_no = s.sales_no " +

				"INNER JOIN treatment_time tt " +
				"on tt.company_cd = rd.company_cd " +
				"AND tt.office_cd = rd.office_cd " +
				"AND tt.term_id = rd.term_id " +
				"AND tt.reservation_cd = rd.reservation_cd " +
				"AND tt.reservation_details_cd = rd.reservation_details_cd " +
				"AND tt.delete_flag = false " +

				"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"AND to_char(s.sal_open_date,'yyyy-MM-dd') >= /*startDate*/ " +
				"AND to_char(s.sal_open_date,'yyyy-MM-dd') <= /*endDate*/ " +
				"AND tt.ha_user_id = /*tantouId*/ " +
				"AND tt.treatment_time is not null " +
				"AND r.delete_flag = false  " +
				"AND r.accept_flg = true  " +
				"AND r.account_flg = true  " +

				"UNION ALL " +

				//測定施術時間(工程ごと)
				"SELECT " +
					"CAST(SUM(EXTRACT(EPOCH FROM CAST((ttgp.treatment_time) AS timestamp with time zone))) as integer) as total,  " +
					"COUNT(ttgp.*) as count " +
				"FROM hmma02103_stask_reservation_temp r " +
				"LEFT JOIN reservation_details rd " +
				"on r.company_cd = rd.company_cd " +
				"AND r.office_cd = rd.office_cd " +
				"AND r.term_id = rd.term_id " +
				"AND r.reservation_cd = rd.reservation_cd " +

				"INNER JOIN hmma02103_stask_sales_temp s " +
				"on r.company_cd = s.company_cd " +
				"AND r.office_cd = s.office_cd  " +
				"AND r.sal_term_id = s.sal_term_id " +
				"AND r.sales_no = s.sales_no " +

				"INNER JOIN treatment_time_goods_process ttgp " +
				"on ttgp.company_cd = rd.company_cd " +
				"AND ttgp.office_cd = rd.office_cd " +
				"AND ttgp.term_id = rd.term_id " +
				"AND ttgp.reservation_cd = rd.reservation_cd " +
				"AND ttgp.reservation_details_cd = rd.reservation_details_cd " +
				"AND ttgp.delete_flag = false " +

				"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"AND to_char(s.sal_open_date,'yyyy-MM-dd') >= /*startDate*/ " +
				"AND to_char(s.sal_open_date,'yyyy-MM-dd') <= /*endDate*/ " +
				"AND ttgp.ha_user_id = /*tantouId*/ " +
				"AND ttgp.treatment_time is not null " +
				"AND r.delete_flag = false  " +
				"AND r.accept_flg = true  " +
				"AND r.account_flg = true  " +

				"UNION ALL " +

				//測定施術時間の登録がない場合、デフォルト値として売上明細の施術時間を取得
				"SELECT " +
					"CAST(SUM(EXTRACT(EPOCH FROM CAST(sd.sad_working_mins AS timestamp with time zone))) as integer) AS total, " +
					"COUNT(sd.*) as count " +
				"FROM ( " +
					"SELECT DISTINCT " +
						"s.company_cd, s.office_cd, s.sal_term_id, s.sales_no, rd.goods_id, rd.reservation_other_goods_no "+
					"FROM hmma02103_stask_reservation_temp r " +
					"LEFT JOIN reservation_details rd " +
					"ON r.company_cd = rd.company_cd " +
					"AND r.office_cd = rd.office_cd " +
					"AND r.term_id = rd.term_id " +
					"AND r.reservation_cd = rd.reservation_cd " +

					"INNER JOIN hmma02103_stask_sales_temp s " +
					"ON r.company_cd = s.company_cd " +
					"AND r.office_cd = s.office_cd  " +
					"AND r.sal_term_id = s.sal_term_id " +
					"AND r.sales_no = s.sales_no " +

					"LEFT JOIN treatment_time tt " +
					"ON tt.company_cd = rd.company_cd " +
					"AND tt.office_cd = rd.office_cd " +
					"AND tt.reservation_cd = rd.reservation_cd " +
					"AND tt.reservation_details_cd = rd.reservation_details_cd " +
					"AND tt.delete_flag = false " +

					"LEFT JOIN treatment_time_goods_process ttgp " +
					"ON ttgp.company_cd = rd.company_cd " +
					"AND ttgp.office_cd = rd.office_cd " +
					"AND ttgp.reservation_cd = rd.reservation_cd " +
					"AND ttgp.reservation_details_cd = rd.reservation_details_cd " +
					"AND ttgp.delete_flag = false " +

					"WHERE " +
					"r.company_cd = /*companyCd*/ " +
					"AND r.office_cd = /*officeCd*/ " +
					"AND to_char(s.sal_open_date,'yyyy-MM-dd') >= /*startDate*/ " +
					"AND to_char(s.sal_open_date,'yyyy-MM-dd') <= /*endDate*/ " +
					"AND tt.ha_user_id = /*tantouId*/ " +
					"AND tt.treatment_time is null " +
					"AND ttgp.treatment_time is null " +
					"AND r.delete_flag = false  " +
					"AND r.accept_flg = true  " +
					"AND r.account_flg = true  " +
				") s " +

				"INNER JOIN hmma02103_stask_sales_details_temp sd " +
				"ON s.company_cd = sd.company_cd " +
				"AND s.office_cd = sd.office_cd " +
				"AND s.sal_term_id = sd.sad_term_id " +
				"AND s.sales_no = sd.sales_no " +
				"AND s.goods_id = sd.sad_goods_id " +
				"AND s.reservation_other_goods_no = sd.sad_other_goods_no " +

				"UNION ALL " +

				//コースチケット
				"SELECT " +
					"CAST(SUM(EXTRACT(EPOCH FROM CAST(sctd.working_mins AS timestamp with time zone))) as integer) AS total, " +
					"COUNT(sctd.*) as count " +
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
					"AND sct.delete_flag = false ) sctd " +
				"ON s.company_cd = sctd.company_cd " +
				"AND s.office_cd = sctd.used_office_cd " +
				"AND s.sal_term_id = sctd.used_term_id " +
				"AND s.sales_no = sctd.used_sales_no " +

				"WHERE r.company_cd = /*companyCd*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"AND r.tantou_id = /*tantouId*/  " +
				"AND r.delete_flag = false " +
				"AND r.accept_flg = true " +
				"AND r.account_flg = true " +
				"AND to_char(s.sal_open_date,'yyyy-MM-dd') >= /*startDate*/ " +
				"AND to_char(s.sal_open_date,'yyyy-MM-dd') <= /*endDate*/ " +
			") t1 "
		)
		@Arguments( { "companyCd", "officeCd", "tantouId", "startDate", "endDate" })
		public Map<String, Object> selectMeasureWorkingMinsRange( Integer companyCd, Integer officeCd, String tantouId, String startDate, String endDate );

	/**
	 * 指定された担当の社販売上取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sad.sad_sale_proceeds),0) AS sale_proceeds " +
		"FROM " +
			"sales sal " +
		"INNER JOIN sales_details sad " +
			"ON sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = true	" +		// 社販：true
			"AND sal.sal_ha_user_id = /*haUserId*/ " +
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public Long selectTotalSalesByUserIdMonths( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );

	/**
	 * 指定された担当の社販売上消費税取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sadt.consumption_tax),0) AS consumption_tax " +
		"FROM " +
			"sales sal " +
		"INNER JOIN sales_details sad " +
			"ON sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
		"INNER JOIN sales_details_tax sadt " +
			"ON sad.company_cd = sadt.company_cd " +
			"AND sad.office_cd = sadt.office_cd " +
			"AND sad.sad_term_id = sadt.term_id " +
			"AND sad.sales_no = sadt.sales_no " +
			"AND sad.sales_details_no = sadt.sales_details_no " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = true	" +		// 社販：true
			"AND sal.sal_ha_user_id = /*haUserId*/ " +
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public Long selectTotalSalesTaxByUserIdMonths( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );

	/**
	 * 指定された担当のヘルプ売上取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return ヘルプ日、オフィス名、売上
	 */
	@Sql(
		"SELECT " +
			"to_char(s.sal_open_date, '" + HmConst.FORMAT_YYYYMMDD + "') AS help_date " +
			",o.office_cd AS help_office_cd " +
			",o.of_name AS help_office_name " +
			",coalesce(sum(sas.sale_proceeds)) AS help_sub_total " +
		"FROM " +
			" sales s " +
		"INNER JOIN sales_staff sas ON " +
		" s.company_cd = sas.company_cd " +
		" AND s.office_cd = sas.office_cd " +
		" AND s.sal_term_id = sas.term_id "  +
		" AND s.sales_no = sas.sales_no " +
		" AND sas.ha_user_id = /*haUserId*/ " +
		" AND sas.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
		" AND sas.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
		"INNER JOIN office o " +
		"ON s.office_cd = o.office_cd " +
		"AND s.company_cd = o.company_cd " +
		"WHERE " +
			"s.sal_ha_user_id = /*haUserId*/ " +
			"AND to_char(s.sal_open_date, '" + HmConst.FORMAT_YYYYMMDD + "') " +
			"    BETWEEN to_char(cast(/*startDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "')  AND " +
			"            to_char(cast(/*endDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') " +
			"AND s.office_cd <> /*officeCd*/ " +
			"AND s.company_cd = /*companyCd*/ " +
			"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く

			"AND to_char(s.sal_open_date, '" + HmConst.FORMAT_YYYYMMDD + "') IN ( " +
			"SELECT " +
			" to_char(huh.help_date, '" + HmConst.FORMAT_YYYYMMDD + "') " +
			" FROM ha_user_help huh " +
			" WHERE " +
			"   huh.company_cd = /*companyCd*/ " +
			"   AND to_char(huh.help_date, '" + HmConst.FORMAT_YYYYMMDD + "')  " +
			"    BETWEEN to_char(cast(/*startDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "')  AND " +
			"            to_char(cast(/*endDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') " +
			"   AND huh.ha_user_id = /*haUserId*/ " +
			") " +

		"GROUP BY " +
			"help_date " +
			",s.office_cd " +
			",o.office_cd " +
			",o.of_name " +
		"ORDER BY " +
			"help_date ASC"
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public List<SalesReportTantouDto> selectHelpSales( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );

	/**
	 * 指定された担当の月次 総チケット売上 取得(金種別)
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return  総チケット売上(金種別)
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sd_sale_ticket.sale_ticket_cash), 0) AS cash, " +
			"COALESCE(SUM(sd_sale_ticket.sale_ticket_credit), 0) AS credit, " +
			"COALESCE(SUM(sd_sale_ticket.sale_ticket_ticket), 0) AS ticket " +

		"FROM " +
		"( " +
			// 売上明細が存在する売上キーを抽出
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +

			// 売上明細が存在すること
			"INNER JOIN sales_details sad " +
				"ON sad.company_cd = sal.company_cd " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sales_no = sal.sales_no " +
//				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"INNER JOIN sales_staff staf " +
				"ON staf.company_cd = sal.company_cd " +
				"AND staf.office_cd = sal.office_cd " +
				"AND staf.term_id = sal.sal_term_id " +
				"AND staf.sales_no = sal.sales_no " +
				"AND staf.ha_user_id = /*haUserId*/ " +			// 施術担当者ID
				"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"LEFT JOIN " +
		"( " +
			// 総チケット売上
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no, " +
				"COALESCE(SUM(staf.sale_proceeds_cash), 0) AS sale_ticket_cash, " +		//売上金額[現金]
				"COALESCE(SUM(staf.sale_proceeds_credit), 0) AS sale_ticket_credit, " +	//売上金額[クレジット]
				"COALESCE(SUM(staf.sale_proceeds_ticket), 0) AS sale_ticket_ticket " +	//売上金額[金券]
			"FROM " +
				"sales_details sad " +

			"INNER JOIN sales sa " +
				"ON sa.company_cd = sad.company_cd " +
				"AND sa.office_cd = sad.office_cd " +
				"AND sa.sal_term_id = sad.sad_term_id " +
				"AND sa.sales_no = sad.sales_no " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_open_date >= /*startDate*/ " +
				"AND sa.sal_open_date <= /*endDate*/ " +

			"INNER JOIN sales_staff staf " +
				"ON staf.company_cd = sa.company_cd " +
				"AND staf.office_cd = sa.office_cd " +
				"AND staf.term_id = sa.sal_term_id " +
				"AND staf.sales_no = sa.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.ha_user_id = /*haUserID*/ " +		// 施術担当者ID
				"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

			"WHERE " +
				"sad.company_cd = /*companyCd*/ " +
				"AND sad.office_cd = /*officeCd*/ " +
//				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_sale_ticket " +
			"ON sd_sale_ticket.company_cd = salkey.company_cd " +
			"AND sd_sale_ticket.office_cd = salkey.office_cd " +
			"AND sd_sale_ticket.sal_term_id = salkey.sal_term_id " +
			"AND sd_sale_ticket.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public Map<String, Object> selectTotalSalesTicketMonthsMoneyType( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );

	/**
	 * 入会金または、解約料の取得(金種別)
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @param 帳票区分
	 * @return  入会金または、解約料
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sad.sad_sale_proceeds_cash), 0) AS cash, " +
			"COALESCE(SUM(sad.sad_sale_proceeds_credit), 0) AS credit, " +
			"COALESCE(SUM(sad.sad_sale_proceeds_ticket), 0) AS ticket " +
		"FROM " +
			"sales_details sad " +

		"INNER JOIN sales sa " +
			"ON sa.company_cd = sad.company_cd " +
			"AND sa.office_cd = sad.office_cd " +
			"AND sa.sal_term_id = sad.sad_term_id " +
			"AND sa.sales_no = sad.sales_no " +
			"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sa.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
			"AND sa.sal_open_date >= /*startDate*/ " +
			"AND sa.sal_open_date <= /*endDate*/ " +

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
			"ON gop.company_cd = sa.company_cd " +
			"AND gop.gds_goods_id = sad.sad_goods_id " +
			"AND gop.gds_report_kbn = /*gdsReportKbn*/ " +		// 帳票区分
//			"AND gop.op_start_date <= sa.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
//			"AND gop.op_end_date > sa.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

		"INNER JOIN sales_staff staf " +
			"ON staf.company_cd = sa.company_cd " +
			"AND staf.office_cd = sa.office_cd " +
			"AND staf.term_id = sa.sal_term_id " +
			"AND staf.sales_no = sa.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +
			"AND staf.ha_user_id = /*haUserID*/ " +		// 施術担当者ID
			"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
			"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

		"WHERE " +
			"sad.company_cd = /*companyCd*/ " +
				"AND sad.office_cd = /*officeCd*/ " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " 		// 販売時チケット区分：0(チケット以外)
		)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId", "gdsReportKbn" })
	public Map<String, Object> selectTotalSalesByReportKbnMonthsMoneyType( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId, String gdsReportKbn );

	/**
	 * 指定された担当の社販件数取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 総売上金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sal.sal_head_count),0) " +
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = true	" +		// 社販：true
			"AND sal.sal_ha_user_id = /*haUserId*/ " +
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ " +
			"AND EXISTS(" +
				"SELECT " +
					"* " +
				"FROM " +
					"sales_details sad " +
				"WHERE " +
					"sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
			") "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public Long selectTotalCountByUserIdMonths( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );


	/**
	 * 指定された担当の月次 チケット別売上 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return  チケット別売上
	 */
	@Sql(
		"SELECT " +
			"sad_total.sad_goods_id, " +
			"sad_name.sad_goods_name, " +
			"sad_name.sad_goods_group, " +
			"sad_total.sad_sale_proceeds, " +			//売上金額
			"sad_total.sad_sale_proceeds_cash, " +		//売上金額[現金]
			"sad_total.sad_sale_proceeds_credit, " +	//売上金額[クレジット]
			"sad_total.sad_sale_proceeds_ticket " +		//売上金額[金券]
		"FROM ( " +

		"SELECT " +
			"sad.sad_goods_id, " +
			//"sad.sad_goods_name, " +
			//"sad.sad_goods_group, " +
			"COALESCE(SUM(staf.sale_proceeds - staf.sale_proceeds_charge), 0) AS sad_sale_proceeds, " +	//売上金額
			"COALESCE(SUM(staf.sale_proceeds_cash), 0) AS sad_sale_proceeds_cash, " +					//売上金額[現金]
			"COALESCE(SUM(staf.sale_proceeds_credit), 0) AS sad_sale_proceeds_credit, " +				//売上金額[クレジット]
			"COALESCE(SUM(staf.sale_proceeds_ticket), 0) AS sad_sale_proceeds_ticket " +				//売上金額[金券]
		"FROM " +
			"hmma02103_stask_sales_details_temp sad " +

		"INNER JOIN hmma02103_stask_sales_temp sa " +
			"ON sa.company_cd = sad.company_cd " +
			"AND sa.office_cd = sad.office_cd " +
			"AND sa.sal_term_id = sad.sad_term_id " +
			"AND sa.sales_no = sad.sales_no " +
			"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sa.sal_open_date >= /*startDate*/ " +
			"AND sa.sal_open_date <= /*endDate*/ " +

		"INNER JOIN hmma02103_stask_sales_staff_temp staf " +
			"ON staf.company_cd = sa.company_cd " +
			"AND staf.office_cd = sa.office_cd " +
			"AND staf.term_id = sa.sal_term_id " +
			"AND staf.sales_no = sa.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +
			"AND staf.ha_user_id = /*haUserID*/ " +		// 施術担当者ID
			"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
			"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

		"WHERE " +
			"sad.company_cd = /*companyCd*/ " +
			"AND sad.office_cd = /*officeCd*/ " +
//			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

		"GROUP BY " +
			"sad.sad_goods_id " +
			//"sad.sad_goods_name, " +
			//"sad.sad_goods_group "

		") sad_total " +
		"INNER JOIN ( " +
			"SELECT DISTINCT ON (sad.sad_goods_id) " +
				"sad.sad_goods_id, " +
				"sad.sad_goods_name, " +
				"sad.sad_goods_group " +
			"FROM " +
				"hmma02103_stask_sales_details_temp sad " +
			"INNER JOIN hmma02103_stask_sales_temp sa " +
				"ON sa.company_cd = sad.company_cd " +
				"AND sa.office_cd = sad.office_cd " +
				"AND sa.sal_term_id = sad.sad_term_id " +
				"AND sa.sales_no = sad.sales_no " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_open_date >= /*startDate*/ " +
				"AND sa.sal_open_date <= /*endDate*/ " +
			"INNER JOIN hmma02103_stask_sales_staff_temp staf " +
				"ON staf.company_cd = sa.company_cd " +
				"AND staf.office_cd = sa.office_cd " +
				"AND staf.term_id = sa.sal_term_id " +
				"AND staf.sales_no = sa.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.ha_user_id = /*haUserID*/ " +		// 施術担当者ID
				"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
			"WHERE " +
				"sad.company_cd = /*companyCd*/ " +
				"AND sad.office_cd = /*officeCd*/ " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
			"ORDER BY " +
				"sad.sad_goods_id ASC, sa.sal_sales_date DESC " +
		") sad_name " +
		"ON " +
			"sad_total.sad_goods_id = sad_name.sad_goods_id "
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public List<SalesDetailsDto> selectSalesTicketMonths( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );

	/**
	 * 指定された担当の月次 商品グループごと売上 取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return  商品グループごと売上
	 */
	@Sql(
		"select sum(group_sales) from " +
		"(" +
		"SELECT " +
			"COALESCE(SUM(staf.sale_proceeds - staf.sale_proceeds_charge), 0) AS group_sales " +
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

		"INNER JOIN sales_staff staf " +
			"ON staf.company_cd = sad.company_cd " +
			"AND staf.office_cd = sad.office_cd " +
			"AND staf.term_id = sad.sad_term_id " +
			"AND staf.sales_no = sad.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +
			"AND staf.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
			"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
			"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：fasle(社販以外)
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ " +
		"union " +
		"SELECT " +
			"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS group_sales " +
		"FROM " +
			"sales sal " +
		"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_goods_group = /*goodsGroup*/ " +	// 商品グループ
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = true " +		// 社販
			"AND sal.sal_ha_user_id = /*haUserId*/ " +		// 施術担当者ID
			"AND sal.sal_open_date >= /*startDate*/ " +
			"AND sal.sal_open_date <= /*endDate*/ " +
		") as t1"
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId", "sectionCd" })
	public Long selectGoodsSectionSalesMonths( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId, Integer sectionCd );

	/**
	 * 施術担当者ID・商品グループID単位で売上を集計して返す
	 * @author kakuta
	 *
	 * @param companyCd	会社コード
	 * @param officeCd		店舗コード
	 * @param openDate		営業日
	 * @return
	 */
	@Sql(
		"SELECT " +
			"a.ha_user_id " +															//施術担当者ID
			",a.goods_group AS goods_group " +											//商品グループID
			",a.goods_group_name AS sell_group_name " +									//商品グループ名
			",COALESCE(b.group_sales, 0) AS sell_group_sales " +						//商品グループ売上
			",COALESCE(b_sal.group_sales_cnt, 0) AS sell_group_count " +					//商品グループ客数
			",COALESCE(b_sal.group_sales_kumi_cnt, 0) AS sell_group_kumi_count " +					//商品グループ組数
			",COALESCE(b.group_sales_tax, 0) AS sell_group_sales_tax " +				//商品グループ売上消費税
			",COALESCE(c.chargeTicketsUsed, 0) AS sell_group_charge_tickets_used " +	//チャージチケット利用額
			",COALESCE(d.courseTicketsUsed, 0) AS sell_group_course_tickets_used " +	//コースチケット利用額
		"FROM ( " +
			"SELECT " +
				"grpkey.ha_user_id " +
				",ggop.goods_group AS goods_group " +
				",ggop.goods_group_name AS goods_group_name " +
			"FROM ( " +

				//通常会計
				"SELECT " +
					"s.company_cd " +
					",ss.ha_user_id " +													//施術担当
					",sd.sad_goods_group AS goods_group " +
				"FROM hmma02103_stask_sales_temp s " +

				"INNER JOIN hmma02103_stask_sales_details_temp sd " +
				"ON  sd.company_cd = s.company_cd " +
				"AND sd.sales_no = s.sales_no " +
				"AND sd.office_cd = s.office_cd " +
				"AND sd.sad_term_id = s.sal_term_id " +

				"INNER JOIN hmma02103_stask_sales_staff_temp ss " +
				"ON ss.company_cd = sd.company_cd " +
				"AND ss.office_cd = sd.office_cd " +
				"AND ss.term_id = sd.sad_term_id " +
				"AND ss.sales_no = sd.sales_no " +
				"AND ss.sales_details_no = sd.sales_details_no " +

				"WHERE s.company_cd = /*companyCd*/327 " +
				"AND s.office_cd = /*officeCd*/496 " +
				"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		//返品伝票区分(購入データ) 返品は除く
				"AND s.sal_company_sales_flag = false " +								//社販以外
				"AND s.sal_open_date = /*openDate*/'2016/10/01' " +
				"GROUP BY s.company_cd, ss.ha_user_id, sd.sad_goods_group " +

				//社販
				"UNION " +
				"SELECT " +
					"s.company_cd " +
					",s.sal_ha_user_id " +												//主担当
					",sd.sad_goods_group as goods_group " +
				"FROM hmma02103_stask_sales_temp s " +

				"INNER JOIN hmma02103_stask_sales_details_temp sd " +
				"ON  sd.company_cd = s.company_cd " +
				"AND sd.sales_no = s.sales_no " +
				"AND sd.office_cd = s.office_cd " +
				"AND sd.sad_term_id = s.sal_term_id " +

				"WHERE s.company_cd = /*companyCd*/327 " +
				"AND s.office_cd = /*officeCd*/496 " +
				"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		//返品伝票区分(購入データ) 返品は除く
				"AND s.sal_company_sales_flag = true " +								//社販
				"AND s.sal_open_date = /*openDate*/'2016/10/01' " +
				"GROUP BY s.company_cd, s.sal_ha_user_id, sd.sad_goods_group " +

				//チャージチケット利用
				"UNION " +
				"SELECT " +
					"s.company_cd, " +
					"ss.ha_user_id, " +
					"sd.sad_goods_group AS goods_group " +
				"FROM hmma02103_stask_sales_temp s " +

				"INNER JOIN hmma02103_stask_sales_details_temp sd " +
				"ON sd.company_cd = s.company_cd " +
				"AND sd.office_cd = s.office_cd " +
				"AND sd.sad_term_id = s.sal_term_id " +
				"AND sd.sales_no = s.sales_no " +

				"INNER JOIN hmma02103_stask_sales_staff_temp ss " +
				"ON ss.company_cd = sd.company_cd " +
				"AND ss.office_cd = sd.office_cd " +
				"AND ss.term_id = sd.sad_term_id " +
				"AND ss.sales_no = sd.sales_no " +
				"AND ss.sales_details_no = sd.sales_details_no " +

				"WHERE s.company_cd = /*companyCd*/7459 " +
				"AND s.office_cd = /*officeCd*/7469 " +
				"AND s.sal_open_date = /*openDate*/'2016/10/01' " +
				"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		//返品伝票区分:0(購入データ)
				"AND ss.ha_user_id IS NOT NULL " +
				"AND ss.sale_proceeds_charge != 0 " +
				"AND ss.allotment_rate > 0 " +			//配分率
				"GROUP BY s.company_cd, ss.ha_user_id, sd.sad_goods_group " +

				//コースチケット利用
				"UNION " +
				"SELECT " +
					"s.company_cd, " +
					"ss.ha_user_id, " +
					"sct.goods_group " +
				"FROM hmma02103_stask_sales_temp s " +

				"INNER JOIN hmma02103_stask_sales_staff_temp ss " +
				"ON ss.company_cd = s.company_cd " +
				"AND ss.office_cd = s.office_cd " +
				"AND ss.term_id = s.sal_term_id " +
				"AND ss.sales_no = s.sales_no " +

				"INNER JOIN (" +
					"SELECT " +
						"DISTINCT company_cd, office_cd, term_id, sales_course_tickets_no " +
						", used_kbn, used_office_cd, used_term_id, used_sales_no " +
					"FROM sales_course_tickets_details " +
					"WHERE company_cd = /*companyCd*/311 " +
					"AND used_office_cd = /*officeCd*/480 " +
					"AND used_kbn = '" + HmConst.USED_KBN_USED + "' " +				//利用済み区分：1(利用済み)
				") sctd " +
				"ON sctd.company_cd = ss.company_cd " +
				"AND sctd.used_office_cd = ss.office_cd " +
				"AND sctd.used_term_id = ss.term_id " +
				"AND sctd.used_sales_no = ss.sales_no " +

				"INNER JOIN sales_course_tickets sct " +
				"ON sct.company_cd = sctd.company_cd " +
				"AND sct.office_cd = sctd.office_cd " +
				"AND sct.term_id = sctd.term_id " +
				"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +

				"WHERE s.company_cd = /*companyCd*/7459 " +
				"AND s.office_cd = /*officeCd*/7469 " +
				"AND s.sal_open_date = /*openDate*/'2016/10/01' " +
				"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		//返品伝票区分:0(購入データ)
				"AND ss.ha_user_id IS NOT NULL " +
				"AND ss.sales_details_no IS NULL " +
				"AND ss.allotment_rate > 0 " +											//配分率

				"GROUP BY s.company_cd, ss.ha_user_id, sct.goods_group " +
			") grpkey " +

			"INNER JOIN ( " +
				"SELECT " +
					"t1.company_cd, " +
					"t1.goods_group, " +
					"t1.goods_group_name, " +
					"t1.dsp_order " +
				"FROM goods_group_of_period t1 " +

				"INNER JOIN ( " +
					"SELECT company_cd, goods_group, max(op_start_date) AS op_start_date " +
					"FROM goods_group_of_period " +
					"WHERE company_cd = /*companyCd*/327 " +
					"GROUP BY company_cd, goods_group " +
				") t2 " +
				"ON t1.company_cd = t2.company_cd " +
				"AND t1.goods_group = t2.goods_group " +
				"AND t1.op_start_date = t2.op_start_date " +

				"WHERE t1.company_cd = /*companyCd*/327 " +
			") AS ggop " +
			"ON ggop.company_cd = grpkey.company_cd " +
			"AND ggop.goods_group = grpkey.goods_group " +
			"ORDER BY ggop.dsp_order ASC " +
		") a " +

		//商品グループ売上、商品グループ売上消費税
		"LEFT JOIN ( " +
			"SELECT " +
				"ha_user_id " +
				",goods_group " +
				",SUM(t1.group_sales) AS group_sales " +				//商品グループ売上
				",SUM(t1.group_sales_tax) AS group_sales_tax " +		//商品グループ売上消費税
			"FROM ( " +
				"SELECT " +
					"staf.ha_user_id " +
					",sad.sad_goods_group AS goods_group " +
					",COALESCE(SUM(staf.sale_proceeds - staf.sale_proceeds_charge), 0) AS group_sales " +	//商品グループ売上
					",COALESCE(SUM(staf.consumption_tax), 0) AS group_sales_tax " +						//商品グループ売上消費税
				"FROM hmma02103_stask_sales_temp sal " +

				"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sal.company_cd " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +

				"INNER JOIN hmma02103_stask_sales_staff_temp staf " +
				"ON staf.company_cd = sad.company_cd " +
				"AND staf.office_cd = sad.office_cd " +
				"AND staf.term_id = sad.sad_term_id " +
				"AND staf.sales_no = sad.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " +				//利用区分:0(販売)
				"AND staf.sales_details_no IS NOT NULL " +								//コースチケット利用分は除く

				"WHERE sal.company_cd = /*companyCd*/327 " +
				"AND sal.office_cd = /*officeCd*/496 " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	//返品伝票区分:0(購入データ)
				"AND sal.sal_company_sales_flag = false 	" +							//社販フラグ:fasle(社販以外)
				"AND sal.sal_open_date = /*openDate*/'2016/10/01' " +
				"GROUP BY staf.ha_user_id, sad.sad_goods_group " +

				"UNION " +
				"SELECT " +
					"sal.sal_ha_user_id " +
					",sad.sad_goods_group AS goods_group " +
					",COALESCE(SUM(sad.sad_sale_proceeds), 0) AS group_sales " +		//商品グループ売上
					",COALESCE(SUM(sad.consumption_tax), 0) AS group_sales_tax " +		//商品グループ売上消費税
				"FROM hmma02103_stask_sales_temp sal " +

				"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sal.company_cd " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +

				"WHERE sal.company_cd = /*companyCd*/327 " +
				"AND sal.office_cd = /*officeCd*/496 " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	//返品伝票区分:0(購入データ)
				"AND sal.sal_company_sales_flag = true " +								//社販フラグ:true(社販)
				"AND sal.sal_open_date = /*openDate*/'2016/10/01' " +
				"GROUP BY sal.sal_ha_user_id, sad.sad_goods_group " +
			") AS t1 " +
			"GROUP BY ha_user_id, goods_group " +
		") b " +
		"ON a.ha_user_id = b.ha_user_id " +
		"AND a.goods_group = b.goods_group " +


		//商品グループ客数、商品グループ組数
		"LEFT JOIN ( " +
            "select " +
            "sal_group_staf.ha_user_id as ha_user_id, " +
            "sal_group_staf.sad_goods_group as goods_group, " +
            "sum(coalesce(m_sales.sal_head_count, 0)) as group_sales_cnt, " +	//商品グループ客数
            "COUNT(DISTINCT case when m_sales.sal_head_count >= 0 then (m_sales.office_cd || '-' || m_sales.sal_term_id || '-' || m_sales.sal_group_no) end ) - " +
			"COUNT(DISTINCT case when m_sales.sal_head_count < 0 then (m_sales.office_cd || '-' || m_sales.sal_term_id || '-' || m_sales.sal_group_no) end ) AS group_sales_kumi_cnt " +	//商品グループ組数

            "from hmma02103_stask_sales_temp m_sales " +

            //スタッフごと、商品グループごとの売上番号
            "inner join " +
            "( " +
            "select distinct " +
            "sal.company_cd, sal.sales_no, sal.office_cd, sal.sal_term_id, staf.ha_user_id, sad.sad_goods_group " +
            "FROM hmma02103_stask_sales_temp sal " +

            "INNER JOIN hmma02103_stask_sales_details_temp sad " +
            "ON  sad.company_cd = sal.company_cd " +
            "AND sad.sales_no = sal.sales_no " +
            "AND sad.office_cd = sal.office_cd " +
            "AND sad.sad_term_id = sal.sal_term_id " +

            "INNER JOIN hmma02103_stask_sales_staff_temp staf " +
            "ON staf.company_cd = sad.company_cd " +
            "AND staf.office_cd = sad.office_cd " +
            "AND staf.term_id = sad.sad_term_id " +
            "AND staf.sales_no = sad.sales_no " +
            "AND staf.sales_details_no = sad.sales_details_no " +
            "AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " +	//利用区分:0(販売)
            "AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く

            "WHERE sal.company_cd = /*companyCd*/327 " +
            "AND sal.office_cd = /*officeCd*/496 " +
            "AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	//返品伝票区分:0(購入データ)
            "AND sal.sal_company_sales_flag = false " +	//社販フラグ:fasle(社販以外)
            "AND sal.sal_open_date = /*openDate*/'2016/10/01' " +
            "AND staf.allotment_rate > 0 " +

            "union " +

            "select distinct " +
            "sal.company_cd, sal.sales_no, sal.office_cd, sal.sal_term_id, sal.sal_ha_user_id, sad.sad_goods_group " +
            "FROM hmma02103_stask_sales_temp sal " +

            "INNER JOIN hmma02103_stask_sales_details_temp sad " +
            "ON  sad.company_cd = sal.company_cd " +
            "AND sad.sales_no = sal.sales_no " +
            "AND sad.office_cd = sal.office_cd " +
            "AND sad.sad_term_id = sal.sal_term_id " +

            "WHERE sal.company_cd = /*companyCd*/327 " +
            "AND sal.office_cd = /*officeCd*/496 " +
            "AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	//返品伝票区分:0(購入データ)
            "AND sal.sal_company_sales_flag = true " +	//社販フラグ:true(社販)
            "AND sal.sal_open_date = /*openDate*/'2016/10/01' " +

            ") as sal_group_staf " +

            "on ( " +
            "sal_group_staf.company_cd = m_sales.company_cd and sal_group_staf.sales_no = m_sales.sales_no " +
            "and sal_group_staf.office_cd = m_sales.office_cd and sal_group_staf.sal_term_id = m_sales.sal_term_id " +
            ") " +

            "group by " +
            "sal_group_staf.ha_user_id, " +
            "sal_group_staf.sad_goods_group " +

		") b_sal " +
		"ON a.ha_user_id = b_sal.ha_user_id " +
		"AND a.goods_group = b_sal.goods_group " +


		//チャージチケット利用
		"LEFT JOIN( " +
			"SELECT " +
				"ss.ha_user_id, " +
				"sd.sad_goods_group AS goods_group, " +
				"SUM(COALESCE(ss.sale_proceeds_charge, 0)) AS chargeTicketsUsed " +		//チャージチケット利用額
			"FROM hmma02103_stask_sales_temp s " +

			"INNER JOIN hmma02103_stask_sales_details_temp sd " +
			"ON sd.company_cd = s.company_cd " +
			"AND sd.office_cd = s.office_cd " +
			"AND sd.sad_term_id = s.sal_term_id " +
			"AND sd.sales_no = s.sales_no " +

			"INNER JOIN hmma02103_stask_sales_staff_temp ss " +
			"ON ss.company_cd = sd.company_cd " +
			"AND ss.office_cd = sd.office_cd " +
			"AND ss.term_id = sd.sad_term_id " +
			"AND ss.sales_no = sd.sales_no " +
			"AND ss.sales_details_no = sd.sales_details_no " +

			"WHERE s.company_cd = /*companyCd*/7459 " +
			"AND s.office_cd = /*officeCd*/7469 " +
			"AND s.sal_open_date = /*openDate*/'2016/10/01' " +
			"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +			//返品伝票区分:0(購入)
			"AND ss.ha_user_id IS NOT NULL " +
			"AND ss.sale_proceeds_charge != 0 " +
			"AND ss.allotment_rate > 0 " +												//配分率

			"GROUP BY ss.ha_user_id, sd.sad_goods_group " +

		") c " +
		"ON a.ha_user_id = c.ha_user_id " +
		"AND a.goods_group = c.goods_group " +

		//コースチケット利用
		"LEFT JOIN( " +
			"SELECT " +
				"ss.ha_user_id, " +
				"sct.goods_group, " +
				"SUM(COALESCE(ss.sale_proceeds, 0)) AS courseTicketsUsed " +			//コースチケット利用額
			"FROM hmma02103_stask_sales_temp s " +

			"INNER JOIN hmma02103_stask_sales_staff_temp ss " +
			"ON ss.company_cd = s.company_cd " +
			"AND ss.office_cd = s.office_cd " +
			"AND ss.term_id = s.sal_term_id " +
			"AND ss.sales_no = s.sales_no " +

			"INNER JOIN (" +
				"SELECT " +
					"DISTINCT company_cd, office_cd, term_id, sales_course_tickets_no, sales_round_no " +
					", used_kbn, used_office_cd, used_term_id, used_sales_no " +
				"FROM sales_course_tickets_details " +
				"WHERE company_cd = /*companyCd*/311 " +
				"AND used_office_cd = /*officeCd*/480 " +
				"AND used_kbn = '" + HmConst.USED_KBN_USED + "' " +				//利用済み区分：1(利用済み)
			") sctd " +
			"ON sctd.company_cd = ss.company_cd " +
			"AND sctd.used_office_cd = ss.office_cd " +
			"AND sctd.used_term_id = ss.term_id " +
			"AND sctd.used_sales_no = ss.sales_no " +
			"AND sctd.sales_course_tickets_no = ss.sales_course_tickets_no " +
			"AND sctd.sales_round_no = ss.sales_round_no " +

			"INNER JOIN sales_course_tickets sct " +
			"ON sct.company_cd = sctd.company_cd " +
			"AND sct.office_cd = sctd.office_cd " +
			"AND sct.term_id = sctd.term_id " +
			"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +

			"WHERE s.company_cd = /*companyCd*/7459 " +
			"AND s.office_cd = /*officeCd*/7469 " +
			"AND s.sal_open_date = /*openDate*/'2016/10/01' " +
			"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +			//返品伝票区分:0(購入)
			"AND ss.ha_user_id IS NOT NULL " +
			"AND ss.sales_details_no IS NULL " +
			"AND ss.allotment_rate > 0 " +												//配分率

			"GROUP BY ss.ha_user_id, sct.goods_group " +
		") d " +
		"ON a.ha_user_id = d.ha_user_id " +
		"AND a.goods_group = d.goods_group "

			)
	@Arguments({"companyCd","officeCd","openDate"})
	public  List<SalesStaffGroupDailySummaryDto> selectSalesStaffGroupDailySummaryList(Integer companyCd, Integer officeCd, Date openDate);

	/**
	 * 担当者ごとの商品グループ チャージチケット利用 取得
	 * @author kakuta
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 担当ユーザID
	 * @param 商品グループID
	 * @param 対象開始日付(月始日付)
	 * @param 対象終了日付(月末日付)
	 * @return 担当者ごとの商品グループ チャージチケット利用
	 */
	@Sql(
		"SELECT " +
			"SUM(COALESCE(ss.sale_proceeds_charge, 0)) AS chargeTicketsUsed " +		//チャージチケット利用額
		"FROM sales s " +

		"INNER JOIN sales_details sd " +
		"ON sd.company_cd = s.company_cd " +
		"AND sd.office_cd = s.office_cd " +
		"AND sd.sad_term_id = s.sal_term_id " +
		"AND sd.sales_no = s.sales_no " +

		"INNER JOIN sales_staff ss " +
		"ON ss.company_cd = sd.company_cd " +
		"AND ss.office_cd = sd.office_cd " +
		"AND ss.term_id = sd.sad_term_id " +
		"AND ss.sales_no = sd.sales_no " +
		"AND ss.sales_details_no = sd.sales_details_no " +

		"WHERE s.company_cd = /*companyCd*/7459 " +
		"AND s.office_cd = /*officeCd*/7469 " +
		"AND s.sal_open_date >= /*startDate*/'2017/01/01' " +
		"AND s.sal_open_date <= /*endDate*/'2017/01/31' " +
		"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +			//返品伝票区分:0(購入)
		"AND sd.sad_goods_group = /*goodsGroup*/'610' " +
		"AND ss.ha_user_id = /*haUserId*/'kakuta' " +
		"AND ss.sale_proceeds_charge != 0 " +
		"AND ss.allotment_rate > 0 " +												//配分率

		"GROUP BY ss.ha_user_id, sd.sad_goods_group "
		)
	@Arguments({"companyCd","officeCd","haUserId","goodsGroup","startDate","endDate"})
	public Long selectGroupChargeTicketsUsedByUserIdMonths(Integer companyCd, Integer officeCd, String haUserId,
			String goodsGroup, Timestamp startDate, Timestamp endDate);


	/**
	 * 指定された担当の各種客数
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return  客数集計
	 */
	@Sql(	"SELECT " +
			"COALESCE(SUM(CASE WHEN total_sales.company_cd IS NOT NULL OR company_sales.company_cd IS NOT NULL OR course.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS totalvisitorcount " +//総来客数
			",COALESCE(SUM(CASE WHEN total_sales.company_cd IS NOT NULL OR company_sales.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS salesvisitorcount " +//売上客数
			",COALESCE(SUM(CASE WHEN shimei_kyakusuu.nominate_flg THEN 1 ELSE 0 END), 0) AS nominatecount " +//指名客数
			",COALESCE(SUM(CASE WHEN man_sales.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS mancount " +//男性客数
			",COALESCE(SUM(CASE WHEN woman_sales.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS womancount " +//女性客数
			",COALESCE(SUM(CASE WHEN other_man_sales.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS othermancount " +//性別不明客数
		"FROM " +
			"sales salkey " +
		//総売上(社販除く)
		"LEFT JOIN( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +
			"INNER JOIN " +
				"sales_staff ss " +
			"ON " +
				"ss.company_cd = sal.company_cd " +
				"AND ss.office_cd = sal.office_cd " +
				"AND ss.term_id = sal.sal_term_id " +
				"AND ss.sales_no = sal.sales_no " +
				"AND ss.ha_user_id = /*haUserId*/ " +
				"AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND ss.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
			"WHERE " +
				"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false	" +		// 社販：false
				"AND sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") total_sales " +
		"ON " +
			"salkey.company_cd = total_sales.company_cd " +
			"AND salkey.office_cd = total_sales.office_cd " +
			"AND salkey.sal_term_id = total_sales.sal_term_id " +
			"AND salkey.sales_no = total_sales.sales_no " +
		//コースチケット利用
		"LEFT JOIN( " +
			"SELECT " +
				"ss.company_cd, ss.office_cd, ss.term_id, ss.sales_no " +
			"FROM " +
				"sales_staff ss " +
			"INNER JOIN ( " +
				"SELECT " +
					"DISTINCT company_cd, office_cd, term_id, sales_course_tickets_no " +
					", used_kbn, used_office_cd, used_term_id, used_sales_no " +
				"FROM sales_course_tickets_details " +
				"WHERE used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
			") sctd " +
			"ON ss.company_cd = sctd.company_cd " +
			"AND ss.office_cd = sctd.used_office_cd " +
			"AND ss.term_id = sctd.used_term_id " +
			"AND ss.sales_no = sctd.used_sales_no " +
			"WHERE " +
				"ss.sales_details_no IS NULL " +
				"AND ss.ha_user_id = /*haUserId*/ " +	// 施術担当者ID
				"AND ss.allotment_rate > 0 " +			// 配分率
				"AND ss.company_cd = /*companyCd*/ " +
				"AND ss.office_cd = /*officeCd*/ " +
			"GROUP BY ss.company_cd, ss.office_cd, ss.term_id, ss.sales_no " +
		") course " +
		"ON " +
			"course.company_cd = salkey.company_cd " +
			"AND course.office_cd = salkey.office_cd " +
			"AND course.term_id = salkey.sal_term_id " +
			"AND course.sales_no = salkey.sales_no " +
		//社販
		"LEFT JOIN( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +
			"WHERE " +
				"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = true	" +		// 社販：true
				"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"AND sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
				"AND EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"sales_details sad " +
					"WHERE " +
						"sad.company_cd = sal.company_cd " +
						"AND sad.sales_no = sal.sales_no " +
						"AND sad.office_cd = sal.office_cd " +
						"AND sad.sad_term_id = sal.sal_term_id " +
				") " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") company_sales " +
		"ON " +
			"company_sales.company_cd = salkey.company_cd " +
			"AND company_sales.office_cd = salkey.office_cd " +
			"AND company_sales.sal_term_id = salkey.sal_term_id " +
			"AND company_sales.sales_no = salkey.sales_no " +
		//指名客数
		"LEFT JOIN " +
			"(SELECT rs.*, r.sal_office_cd, r.sal_term_id, r.sales_no FROM reservation r " +
				"INNER JOIN reservation_staff rs " +
				"ON r.company_cd = rs.company_cd " +
				"AND r.office_cd = rs.office_cd " +
				"AND r.term_id = rs.term_id " +
				"AND r.reservation_cd = rs.reservation_cd " +
				"AND rs.ha_user_id = /*haUserId*/ " +
				"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"AND r.delete_flag = false " +
				") shimei_kyakusuu " +
		"ON " +
			"shimei_kyakusuu.ha_user_id = /*haUserId*/  " +
				"AND shimei_kyakusuu.company_cd = salkey.company_cd " +
			"AND shimei_kyakusuu.sal_office_cd = salkey.office_cd " +
			"AND shimei_kyakusuu.sal_term_id = salkey.sal_term_id " +
			"AND shimei_kyakusuu.sales_no = salkey.sales_no " +
		// 男性売上
		"LEFT JOIN( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +
			"INNER JOIN " +
				"sales_staff ss " +
			"ON " +
				"ss.company_cd = sal.company_cd " +
				"AND ss.office_cd = sal.office_cd " +
				"AND ss.term_id = sal.sal_term_id " +
				"AND ss.sales_no = sal.sales_no " +
				"AND ss.ha_user_id = /*haUserId*/ " +
				"AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND ss.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
			"INNER JOIN " +
				"kokyaku k " +
			"ON " +
				"sal.company_cd = k.company_cd " +
				"AND sal.sal_kaiin_no = k.kya_kaiin_no " +
			"WHERE " +
				"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false	" +		// 社販：false
				"AND k.kya_sex = '" + HmConst.SEX_MAN + "' " +	// 男性
				"AND sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") man_sales " +
		"ON " +
			"salkey.company_cd = man_sales.company_cd " +
			"AND salkey.office_cd = man_sales.office_cd " +
			"AND salkey.sal_term_id = man_sales.sal_term_id " +
			"AND salkey.sales_no = man_sales.sales_no " +
		// 女性売上
		"LEFT JOIN( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +
			"INNER JOIN " +
				"sales_staff ss " +
			"ON " +
				"ss.company_cd = sal.company_cd " +
				"AND ss.office_cd = sal.office_cd " +
				"AND ss.term_id = sal.sal_term_id " +
				"AND ss.sales_no = sal.sales_no " +
				"AND ss.ha_user_id = /*haUserId*/ " +
				"AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND ss.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
			"INNER JOIN " +
				"kokyaku k " +
			"ON " +
				"sal.company_cd = k.company_cd " +
				"AND sal.sal_kaiin_no = k.kya_kaiin_no " +
			"WHERE " +
				"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false	" +		// 社販：false
				"AND k.kya_sex = '" + HmConst.SEX_WOMAN + "' " +	// 女性
				"AND sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") woman_sales " +
		"ON " +
			"salkey.company_cd = woman_sales.company_cd " +
			"AND salkey.office_cd = woman_sales.office_cd " +
			"AND salkey.sal_term_id = woman_sales.sal_term_id " +
			"AND salkey.sales_no = woman_sales.sales_no " +
		// 性別不明客売上
		"LEFT JOIN( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +
			"INNER JOIN " +
				"sales_staff ss " +
			"ON " +
				"ss.company_cd = sal.company_cd " +
				"AND ss.office_cd = sal.office_cd " +
				"AND ss.term_id = sal.sal_term_id " +
				"AND ss.sales_no = sal.sales_no " +
				"AND ss.ha_user_id = /*haUserId*/ " +
				"AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				"AND ss.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
			"INNER JOIN " +
				"kokyaku k " +
			"ON " +
				"sal.company_cd = k.company_cd " +
				"AND sal.sal_kaiin_no = k.kya_kaiin_no " +
			"WHERE " +
				"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false	" +		// 社販：false
				"AND (NOT k.kya_sex IN ('" + HmConst.SEX_MAN + "','" + HmConst.SEX_WOMAN + "') OR k.kya_sex IS NULL) " +	// 男性,女性以外
				"AND sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"AND sal.sal_open_date >= /*startDate*/ " +
				"AND sal.sal_open_date <= /*endDate*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") other_man_sales " +
		"ON " +
			"salkey.company_cd = other_man_sales.company_cd " +
			"AND salkey.office_cd = other_man_sales.office_cd " +
			"AND salkey.sal_term_id = other_man_sales.sal_term_id " +
			"AND salkey.sales_no = other_man_sales.sales_no " +
		"WHERE " +
			"salkey.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND salkey.company_cd = /*companyCd*/ " +
			"AND salkey.office_cd = /*officeCd*/ " +
			"AND salkey.sal_ha_user_id = /*haUserId*/ " +
			"AND salkey.sal_open_date >= /*startDate*/ " +
			"AND salkey.sal_open_date <= /*endDate*/ " +
		"")
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public Map<String, Object> selectCustomerCount( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );
}

