/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesTicketDailySummaryDto;

/**
 * @author s.miki
 *
 */
@S2Dao(bean=SalesTicketDailySummaryDto.class)
public interface SalesTicketDailySummaryDao {

	/**
	 * @return
	 */
	public SalesTicketDailySummaryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param goodsId
	 * @return
	 */
	@Sql("SELECT "
			+ "goods_id, "
			+ "goods_group, "
			+ "MAX(sell_ticket_name) sell_ticket_name, "
			+ "SUM(sell_ticket_sales) sell_ticket_sales, "
			+ "SUM(cash_sales) cash_sales, "
			+ "SUM(credit_sales) credit_sales, "
			+ "SUM(ticket_sell_sales) ticket_sell_sales, "
			+ "SUM(new_customert_sales) new_customert_sales, "
			+ "SUM(repeat_customert_sales) repeat_customert_sales, "
			+ "SUM(sex_female_sales) sex_female_sales, "
			+ "SUM(sex_man_sales) sex_man_sales, "
			+ "SUM(sex_other_sales) sex_other_sales, "
			+ "SUM(sell_ticket_sales_tax) sell_ticket_sales_tax "
		+ "FROM "
			+ "sales_ticket_daily_summary "
		+ "WHERE "
			+ "company_cd = /*company_cd*/0 AND "
			+ "office_cd = /*office_cd*/0 AND "
			+ "open_date >= /*open_date_start*/'00000000' AND "
			+ "open_date <= /*open_date_end*/'00000000' "
		+ "GROUP BY "
			+ "goods_id, "
			+ "goods_group ")
	@Arguments({ "company_cd", "office_cd", "open_date_start", "open_date_end" })
	public List<SalesTicketDailySummaryDto> selectById(Integer companyCd, Integer officeCd, String openDateStart, String openDateEnd);

	/**
	 * 指定された店舗の日別 チケットごと売上 取得（全商品分取得）
	 *  SalesReportTenpoDao.selectTicketSalesGoodsTax をベースに作成
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return チケットごと売上金額
	 */
	@Sql(
		"SELECT " +
			"sad.sad_goods_id AS goods_id, " +
			"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS sell_ticket_sales, " +
			"COALESCE(SUM(sad.consumption_tax), 0) AS sell_ticket_sales_tax " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN hmma02103_stask_sales_details_temp sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ " +
		"GROUP BY " +
			"sad.sad_goods_id "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<SalesTicketDailySummaryDto> selectTicketSalesGoodsTax( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 チケットごと売上(金種別) 取得（全商品分取得）
	 *  SalesReportTenpoDao.selectTicketSalesGoodsMoneyType をベースに作成
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return チケットごと売上金額
	 */
	@Sql(
		"SELECT " +
			"sad.sad_goods_id AS goods_id, " +
			"COALESCE(SUM(sad.sad_sale_proceeds_cash), 0) AS cash_sales, " +
			"COALESCE(SUM(sad.sad_sale_proceeds_credit), 0) AS credit_sales, " +
			"COALESCE(SUM(sad.sad_sale_proceeds_ticket), 0) AS ticket_sell_sales " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +
		"INNER JOIN hmma02103_stask_sales_details_temp sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ " +
		"GROUP BY " +
			"sad.sad_goods_id "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<SalesTicketDailySummaryDto> selectTicketSalesGoodsMoneyType( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 チケットごと売上(新規客、リピート客) 取得（全商品分取得）
	 *  SalesReportTenpoDao.selectTicketSalesGoodsRepeat をベースに作成
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return チケットごと売上金額
	 */
	@Sql(
		"SELECT " +
			"goods_id, " +
			"COALESCE(SUM(firstCustomer),0) AS new_customert_sales " +
			", COALESCE(SUM(repeatCustomer),0) AS repeat_customert_sales " +
		"FROM " +
		"( " +
			"SELECT " +
				"sad.sad_goods_id AS goods_id, " +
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
		") sales " +
		"GROUP BY " +
			"goods_id "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<SalesTicketDailySummaryDto> selectTicketSalesGoodsRepeat( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 チケットごと売上(女性客) 取得（全商品分取得）
	 *  SalesReportTenpoDao.selectTicketSalesGoodsSex をベースに作成
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return チケットごと売上金額
	 */
	@Sql(
		"SELECT " +
			"sad.sad_goods_id AS goods_id, " +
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
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +	// 社販フラグ：false(社販以外)
			"AND sal.sal_open_date = /*date*/ " +
			"AND sal.sal_kaiin_no IS NOT NULL " +
		"GROUP BY " +
			"sad.sad_goods_id "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<SalesTicketDailySummaryDto> selectTicketSalesGoodsSex( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * 指定された店舗の日別 チケットごと売上(不明客) 取得（全商品分取得）
	 *  SalesReportTenpoDao.selectTicketSalesGoodsSexOther をベースに作成
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return チケットごと売上金額
	 */
	@Sql(
		"SELECT " +
			"sad.sad_goods_id AS goods_id, " +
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
		"GROUP BY " +
			"sad.sad_goods_id "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public List<SalesTicketDailySummaryDto> selectTicketSalesGoodsSexOther( Integer companyCd, Integer officeCd, Timestamp date );

	/**
	 * @param salesTicketDailySummaryDto
	 * @return
	 */
	public int insert(SalesTicketDailySummaryDto salesTicketDailySummaryDto);

	/**
	 * @param salesTicketDailySummaryDto
	 * @return
	 */
	public int update(SalesTicketDailySummaryDto salesTicketDailySummaryDto);

	/**
	 * @param salesTicketDailySummaryDto
	 * @return
	 */
	public int delete(SalesTicketDailySummaryDto salesTicketDailySummaryDto);

	/**
	 * 会社コード、オフィスコード、営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_ticket_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByCompanyCdOfficeCdOpenDate(Integer companyCd, Integer officeCd, String openDate);

}
