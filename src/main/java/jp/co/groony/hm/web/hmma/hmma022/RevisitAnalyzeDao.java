/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 再来店分析データ情報DAO
 * @author shirokawa
 *
 */
@S2Dao(bean=RevisitAnalyzeDto.class)
public interface RevisitAnalyzeDao {

	/**
	 * 再来店分析データ情報DAO
	 * @param companyCd		会社コード
	 * @param officeCd		オフィスコード
	 * @param haUserId		販促ユーザID
	 * @param staMonth		分析開始月
	 * @param endMonth		分析終了月
	 * @param monthCount	分析月数
	 * @return 再来店分析データ情報DTO リスト
	 */
	@Sql(	"SELECT " +
			"kbn.firstVisitKbn AS firstVisitKbn, " +
			"COUNT(salpfr.sal_kaiin_no) AS firstVisit, " +
			"/*IF monthCount > 1*/ " +
				"COALESCE(SUM(CASE WHEN salpfr.return_months BETWEEN to_char(cast(/*staMonth*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') AND to_char(cast(/*staMonth*/ AS timestamp)+'1 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END),0) AS revisit01Count, " +//翌月のみ当月再来店人数も含める
				"CASE WHEN NOT COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) = 0 THEN " +
					"COALESCE(CAST(SUM(CASE WHEN salpfr.return_months BETWEEN to_char(cast(/*staMonth*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') AND to_char(cast(/*staMonth*/ AS timestamp)+'1 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END) AS decimal),0) " +
					"/ COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) " +
				"ELSE " +
					"0 " +
				"END AS revisit01Percent, " +
				"true AS revisit01DispFlg, " +
			"-- ELSE " +
				"null AS revisit01Count, " +
				"null AS revisit01Percent, " +
				"false AS revisit01DispFlg, " +
			"/*END*/" +
			"/*IF monthCount > 2*/ " +
				"COALESCE(SUM(CASE WHEN salpfr.return_months=to_char(cast(/*staMonth*/ AS timestamp)+'2 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END),0) AS revisit02Count, " +
				"CASE WHEN NOT COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) = 0 THEN " +
					"COALESCE(CAST(SUM(CASE WHEN salpfr.return_months BETWEEN to_char(cast(/*staMonth*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') AND to_char(cast(/*staMonth*/ AS timestamp)+'2 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END) AS decimal),0) " +
					"/ COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) " +
				"ELSE " +
					"0 " +
				"END AS revisit02Percent, " +
				"true AS revisit02DispFlg," +
			"-- ELSE " +
				"null AS revisit02Count, " +
				"null AS revisit02Percent, " +
				"false AS revisit02DispFlg, " +
			"/*END*/" +
			"/*IF monthCount > 3*/ " +
				"COALESCE(SUM(CASE WHEN salpfr.return_months=to_char(cast(/*staMonth*/ AS timestamp)+'3 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END),0) AS revisit03Count, " +
				"CASE WHEN NOT COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) = 0 THEN " +
					"COALESCE(CAST(SUM(CASE WHEN salpfr.return_months BETWEEN to_char(cast(/*staMonth*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') AND to_char(cast(/*staMonth*/ AS timestamp)+'3 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END) AS decimal),0) " +
					"/ COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) " +
				"ELSE " +
					"0 " +
				"END AS revisit03Percent, " +
				"true AS revisit03DispFlg," +
			"-- ELSE " +
				"null AS revisit03Count, " +
				"null AS revisit03Percent, " +
				"false AS revisit03DispFlg, " +
			"/*END*/" +
			"/*IF monthCount > 4*/ " +
				"COALESCE(SUM(CASE WHEN salpfr.return_months=to_char(cast(/*staMonth*/ AS timestamp)+'4 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END),0) AS revisit04Count, " +
				"CASE WHEN NOT COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) = 0 THEN " +
					"COALESCE(CAST(SUM(CASE WHEN salpfr.return_months BETWEEN to_char(cast(/*staMonth*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') AND to_char(cast(/*staMonth*/ AS timestamp)+'4 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END) AS decimal),0) " +
					"/ COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) " +
				"ELSE " +
					"0 " +
				"END AS revisit04Percent, " +
				"true AS revisit04DispFlg," +
			"-- ELSE " +
				"null AS revisit04Count, " +
				"null AS revisit04Percent, " +
				"false AS revisit04DispFlg, " +
			"/*END*/" +
			"/*IF monthCount > 5*/ " +
				"COALESCE(SUM(CASE WHEN salpfr.return_months=to_char(cast(/*staMonth*/ AS timestamp)+'5 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END),0) AS revisit05Count, " +
				"CASE WHEN NOT COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) = 0 THEN " +
					"COALESCE(CAST(SUM(CASE WHEN salpfr.return_months BETWEEN to_char(cast(/*staMonth*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') AND to_char(cast(/*staMonth*/ AS timestamp)+'5 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END) AS decimal),0) " +
					"/ COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) " +
				"ELSE " +
					"0 " +
				"END AS revisit05Percent, " +
				"true AS revisit05DispFlg," +
			"-- ELSE " +
				"null AS revisit05Count, " +
				"null AS revisit05Percent, " +
				"false AS revisit05DispFlg, " +
			"/*END*/" +
			"/*IF monthCount > 6*/ " +
				"COALESCE(SUM(CASE WHEN salpfr.return_months=to_char(cast(/*staMonth*/ AS timestamp)+'6 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END),0) AS revisit06Count, " +
				"CASE WHEN NOT COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) = 0 THEN " +
					"COALESCE(CAST(SUM(CASE WHEN salpfr.return_months BETWEEN to_char(cast(/*staMonth*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') AND to_char(cast(/*staMonth*/ AS timestamp)+'6 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END) AS decimal),0) " +
					"/ COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) " +
				"ELSE " +
					"0 " +
				"END AS revisit06Percent, " +
				"true AS revisit06DispFlg," +
			"-- ELSE " +
				"null AS revisit06Count, " +
				"null AS revisit06Percent, " +
				"false AS revisit06DispFlg, " +
			"/*END*/" +
			"/*IF monthCount > 7*/ " +
				"COALESCE(SUM(CASE WHEN salpfr.return_months=to_char(cast(/*staMonth*/ AS timestamp)+'7 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END),0) AS revisit07Count, " +
				"CASE WHEN NOT COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) = 0 THEN " +
					"COALESCE(CAST(SUM(CASE WHEN salpfr.return_months BETWEEN to_char(cast(/*staMonth*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') AND to_char(cast(/*staMonth*/ AS timestamp)+'7 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END) AS decimal),0) " +
					"/ COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) " +
				"ELSE " +
					"0 " +
				"END AS revisit07Percent, " +
				"true AS revisit07DispFlg, " +
			"-- ELSE " +
				"null AS revisit07Count, " +
				"null AS revisit07Percent, " +
				"false AS revisit07DispFlg, " +
			"/*END*/" +
			"/*IF monthCount > 8*/ " +
				"COALESCE(SUM(CASE WHEN salpfr.return_months=to_char(cast(/*staMonth*/ AS timestamp)+'8 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END),0) AS revisit08Count, " +
				"CASE WHEN NOT COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) = 0 THEN " +
					"COALESCE(CAST(SUM(CASE WHEN salpfr.return_months BETWEEN to_char(cast(/*staMonth*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') AND to_char(cast(/*staMonth*/ AS timestamp)+'8 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END) AS decimal),0) " +
					"/ COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) " +
				"ELSE " +
					"0 " +
				"END AS revisit08Percent, " +
				"true AS revisit08DispFlg, " +
			"-- ELSE " +
				"null AS revisit08Count, " +
				"null AS revisit08Percent, " +
				"false AS revisit08DispFlg, " +
			"/*END*/" +
			"/*IF monthCount > 9*/ " +
				"COALESCE(SUM(CASE WHEN salpfr.return_months=to_char(cast(/*staMonth*/ AS timestamp)+'9 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END),0) AS revisit09Count, " +
				"CASE WHEN NOT COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) = 0 THEN " +
					"COALESCE(CAST(SUM(CASE WHEN salpfr.return_months BETWEEN to_char(cast(/*staMonth*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') AND to_char(cast(/*staMonth*/ AS timestamp)+'9 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END) AS decimal),0) " +
					"/ COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) " +
				"ELSE " +
					"0 " +
				"END AS revisit09Percent, " +
				"true AS revisit09DispFlg, " +
			"-- ELSE " +
				"null AS revisit09Count, " +
				"null AS revisit09Percent, " +
				"false AS revisit09DispFlg, " +
			"/*END*/" +
			"/*IF monthCount > 10*/ " +
				"COALESCE(SUM(CASE WHEN salpfr.return_months=to_char(cast(/*staMonth*/ AS timestamp)+'10 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END),0) AS revisit10Count, " +
				"CASE WHEN NOT COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) = 0 THEN " +
					"COALESCE(CAST(SUM(CASE WHEN salpfr.return_months BETWEEN to_char(cast(/*staMonth*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') AND to_char(cast(/*staMonth*/ AS timestamp)+'10 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END) AS decimal),0) " +
					"/ COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) " +
				"ELSE " +
					"0 " +
				"END AS revisit10Percent, " +
				"true AS revisit10DispFlg," +
			"-- ELSE " +
				"null AS revisit10Count, " +
				"null AS revisit10Percent, " +
				"false AS revisit10DispFlg, " +
			"/*END*/" +
			"/*IF monthCount > 11*/ " +
				"COALESCE(SUM(CASE WHEN salpfr.return_months=to_char(cast(/*staMonth*/ AS timestamp)+'11 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END),0) AS revisit11Count, " +
				"CASE WHEN NOT COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) = 0 THEN " +
					"COALESCE(CAST(SUM(CASE WHEN salpfr.return_months BETWEEN to_char(cast(/*staMonth*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') AND to_char(cast(/*staMonth*/ AS timestamp)+'11 months','" + HmConst.FORMAT_YYYYMM + "') THEN 1 ELSE 0 END) AS decimal),0) " +
					"/ COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) " +
				"ELSE " +
					"0 " +
				"END AS revisit11Percent, " +
				"true AS revisit11DispFlg, " +
			"-- ELSE " +
				"null AS revisit11Count, " +
				"null AS revisit11Percent, " +
				"false AS revisit11DispFlg, " +
			"/*END*/" +
			"COALESCE(SUM(CASE WHEN salpfr.sal_kaiin_no IS NOT NULL AND salpfr.return_months IS NOT NULL THEN 1 ELSE 0 END),0) AS revisitTotalCount, " +
			"CASE WHEN NOT COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) = 0 THEN " +
				"COALESCE(CAST(SUM(CASE WHEN salpfr.sal_kaiin_no IS NOT NULL AND salpfr.return_months IS NOT NULL THEN 1 ELSE 0 END) AS decimal),0) " +
				"/ COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) " +
			"ELSE " +
				"0 " +
			"END AS revisitTotalPercent, " +
			"COALESCE(SUM(CASE WHEN salpfr.sal_kaiin_no IS NOT NULL AND salpfr.return_months IS NULL THEN 1 ELSE 0 END),0) AS notRevisitCount, " +
			"CASE WHEN NOT COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) = 0 THEN " +
				"COALESCE(CAST(SUM(CASE WHEN salpfr.sal_kaiin_no IS NOT NULL AND salpfr.return_months IS NULL THEN 1 ELSE 0 END) AS decimal),0) " +
				"/ COALESCE(CAST(COUNT(salpfr.sal_kaiin_no) AS decimal),0) " +
			"ELSE " +
				"0 " +
			"END AS notRevisitPercent, " +
			"array_accum2(CASE WHEN salpfr.sal_kaiin_no IS NOT NULL AND salpfr.return_months IS NULL THEN salpfr.sal_kaiin_no ELSE null END) AS notRevisitKaiinNo " +
		"FROM (" +
			"SELECT '0' AS firstVisitKbn " +
			"UNION ALL " +
			"SELECT '1' AS firstVisitKbn " +
			"UNION ALL " +
			"SELECT '2' AS firstVisitKbn " +
		") kbn " +
		"LEFT JOIN ( " +
			"SELECT " +
				"CASE WHEN " +
					"salp.firstvisitkbn = 0 THEN '0' " +
				"WHEN " +
					"salp.firstvisitkbn = 1 THEN '1' " +
				"ELSE " +
					"'2' END AS firstVisitKbn, " +
				"salf.sal_kaiin_no, " +
				"salf.return_months " +
			"FROM " +
				"sales_return_months_temp salf " +
			"LEFT JOIN " +
				"sales_first_visit_kbn_temp salp " +
			"ON " +
				"salf.sal_kaiin_no = salp.sal_kaiin_no " +
		") salpfr " +
		"ON " +
			"kbn.firstVisitKbn = salpfr.firstVisitKbn " +
		"GROUP BY " +
			"kbn.firstVisitKbn ")
	@Arguments({ "companyCd", "officeCd", "haUserId", "staMonth", "endMonth", "monthCount" })
	public List<RevisitAnalyzeDto> selectRevisitAnalyze(Integer companyCd, Integer officeCd, String haUserId, Timestamp staMonth, Timestamp endMonth, Integer monthCount);

	/**
	 * 分割払レシート(売掛金支払)テンポラリ作成
	 *
	 * @param companyCd
	 * @param officeCd
	 */
	@Sql(	"CREATE TEMPORARY TABLE " +
				"hire_purchase_receipt_temp AS " +
			"SELECT DISTINCT " +
				"company_cd, " +
				"office_cd, " +
				"term_id, " +
				"sales_no " +
			"FROM " +
				"hire_purchase_receipt " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ ")
	@Arguments({ "companyCd", "officeCd" })
	public void createHirePurchaseReceiptTemp(Integer companyCd, Integer officeCd);

	/**
	 * 分割払レシート(売掛金支払)テンポラリ主キー作成
	 */
	@Sql(	"ALTER TABLE hire_purchase_receipt_temp " +
			"ADD CONSTRAINT hire_purchase_receipt_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, term_id, sales_no) ")
	public void createHirePurchaseReceiptTempPkey();

	/**
	 * 分割払レシート(売掛金支払)テンポラリ削除
	 */
	@Sql("DROP TABLE IF EXISTS hire_purchase_receipt_temp ")
	public void deleteHirePurchaseReceiptTemp();

	/**
	 * 返品レシート(返品元)テンポラリ作成
	 *
	 * @param companyCd
	 * @param officeCd
	 */
	@Sql(	"CREATE TEMPORARY TABLE " +
				"returned_receipt_temp AS " +
			"SELECT DISTINCT " +
				"company_cd, " +
				"sal_returned_office_cd, " +
				"sal_returned_term_id, " +
				"sal_returned_resheet_no " +
			"FROM " +
				"sales " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND sal_returned_office_cd = /*officeCd*/ " +
				"AND (sales_tickets_kbn <> 1 OR sales_tickets_kbn IS NULL) ") //チケット解約は返品じゃない
	@Arguments({ "companyCd", "officeCd" })
	public void createReturnedReceiptTemp(Integer companyCd, Integer officeCd);

	/**
	 * 返品レシート(返品元)テンポラリ主キー作成
	 */
	@Sql(	"ALTER TABLE returned_receipt_temp " +
			"ADD CONSTRAINT returned_receipt_temp_pkey " +
			"PRIMARY KEY(company_cd, sal_returned_office_cd, sal_returned_term_id, sal_returned_resheet_no) ")
	public void createReturnedReceiptTempPkey();

	/**
	 * 返品レシート(返品元)テンポラリ削除
	 */
	@Sql("DROP TABLE IF EXISTS returned_receipt_temp ")
	public void deleteReturnedReceiptTemp();

	/**
	 * 期間売上テンポラリ作成 (salf)
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @param staMonth
	 */
	@Sql(	"CREATE TEMPORARY TABLE " +
				"sales_salf_temp AS " +
			"SELECT " +
				"* " +
			"FROM " +
				"sales " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"/*IF haUserId != null*/AND sal_ha_user_id = /*haUserId*//*END*/ " +
				"AND sal_returned_flg = '0' " +
				"AND tochar(sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = to_char(cast(/*staMonth*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') " +
				"AND sal_kaiin_no IS NOT NULL " +
				"AND sal_sale_proceeds >= 0 " +                                // 返品・マイナス会計を除く
				"AND (sales_tickets_kbn <> 1 OR sales_tickets_kbn IS NULL) " + // チケット解約の解約料を除く
				"ORDER BY sal_kaiin_no ASC ")
	@Arguments({ "companyCd", "officeCd", "haUserId", "staMonth" })
	public void createSalesSalfTemp(Integer companyCd, Integer officeCd, String haUserId, Timestamp staMonth);

	/**
	 * 期間売上テンポラリ主キー作成 (salf)
	 */
	@Sql(	"ALTER TABLE sales_salf_temp " +
			"ADD CONSTRAINT sales_salf_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sal_term_id, sales_no) ")
	public void createSalesSalfTempPkey();

	/**
	 * 期間売上テンポラリINDEX作成 (salf - open_date)
	 */
	@Sql(	"CREATE INDEX sales_salf_temp_open_date " +
			"ON sales_salf_temp USING btree (sal_open_date) ")
	public void createSalesSalfTempOpenDateIndex();

	/**
	 * 期間売上テンポラリINDEX作成 (salf - sal_sales_date)
	 */
	@Sql(	"CREATE INDEX sales_salf_temp_sal_sales_date " +
			"ON sales_salf_temp USING btree (sal_sales_date) ")
	public void createSalesSalfTempSalSalesDateIndex();

	/**
	 * 期間売上テンポラリINDEX作成 (salf - sal_kaiin_no)
	 */
	@Sql(	"CREATE INDEX sales_salf_temp_sal_kaiin_no " +
			"ON sales_salf_temp USING btree (sal_kaiin_no) ")
	public void createSalesSalfTempSalKaiinNoIndex();

	/**
	 * 期間売上テンポラリから分割払レシート(売掛金支払)を除外
	 */
	@Sql(	"DELETE FROM sales_salf_temp t1 USING hire_purchase_receipt_temp t2 " +
			"WHERE t1.company_cd = t2.company_cd " +
			"AND t1.office_cd = t2.office_cd " +
			"AND t1.sal_term_id = t2.term_id " +
			"AND t1.sales_no = t2.sales_no ")
	public void deleteSalfHirePurchaseReceiptTemp();

	/**
	 * 期間売上テンポラリから返品レシート(返品元)を除外
	 */
	@Sql(	"DELETE FROM sales_salf_temp t1 USING returned_receipt_temp t2 " +
			"WHERE t1.company_cd = t2.company_cd " +
			"AND t1.office_cd = t2.sal_returned_office_cd " +
			"AND t1.sal_term_id = t2.sal_returned_term_id " +
			"AND t1.sales_no = t2.sal_returned_resheet_no ")
	public void deleteSalfReturnedReceiptTemp();

	/**
	 * 期間売上テンポラリ削除 (salf)
	 */
	@Sql("DROP TABLE IF EXISTS sales_salf_temp ")
	public void deleteSalesSalfTemp();

	/**
	 * 期間売上テンポラリ作成 (salp)
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param staMonth
	 */
	@Sql(	"CREATE TEMPORARY TABLE " +
				"sales_salp_temp AS " +
			"SELECT " +
				"* " +
			"FROM " +
				"sales " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND sal_returned_flg = '0' " +
				"AND tochar(sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') < to_char(cast(/*staMonth*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') " +
				"AND sal_kaiin_no IS NOT NULL " +
				"AND sal_sale_proceeds >= 0 " +                                // 返品・マイナス会計を除く
				"AND (sales_tickets_kbn <> 1 OR sales_tickets_kbn IS NULL) " + // チケット解約の解約料を除く
				"ORDER BY sal_kaiin_no ASC ")
	@Arguments({ "companyCd", "officeCd", "staMonth" })
	public void createSalesSalpTemp(Integer companyCd, Integer officeCd, Timestamp staMonth);

	/**
	 * 期間売上テンポラリ主キー作成 (salp)
	 */
	@Sql(	"ALTER TABLE sales_salp_temp " +
			"ADD CONSTRAINT sales_salp_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sal_term_id, sales_no) ")
	public void createSalesSalpTempPkey();

	/**
	 * 期間売上テンポラリINDEX作成 (salp - open_date)
	 */
	@Sql(	"CREATE INDEX sales_salp_temp_open_date " +
			"ON sales_salp_temp USING btree (sal_open_date) ")
	public void createSalesSalpTempOpenDateIndex();

	/**
	 * 期間売上テンポラリINDEX作成 (salp - sal_sales_date)
	 */
	@Sql(	"CREATE INDEX sales_salp_temp_sal_sales_date " +
			"ON sales_salp_temp USING btree (sal_sales_date) ")
	public void createSalesSalpTempSalSalesDateIndex();

	/**
	 * 期間売上テンポラリINDEX作成 (salp - sal_kaiin_no)
	 */
	@Sql(	"CREATE INDEX sales_salp_temp_sal_kaiin_no " +
			"ON sales_salp_temp USING btree (sal_kaiin_no) ")
	public void createSalesSalpTempSalKaiinNoIndex();

	/**
	 * 期間売上テンポラリから分割払レシート(売掛金支払)を除外
	 */
	@Sql(	"DELETE FROM sales_salp_temp t1 USING hire_purchase_receipt_temp t2 " +
			"WHERE t1.company_cd = t2.company_cd " +
			"AND t1.office_cd = t2.office_cd " +
			"AND t1.sal_term_id = t2.term_id " +
			"AND t1.sales_no = t2.sales_no ")
	public void deleteSalpHirePurchaseReceiptTemp();

	/**
	 * 期間売上テンポラリから返品レシート(返品元)を除外
	 */
	@Sql(	"DELETE FROM sales_salp_temp t1 USING returned_receipt_temp t2 " +
			"WHERE t1.company_cd = t2.company_cd " +
			"AND t1.office_cd = t2.sal_returned_office_cd " +
			"AND t1.sal_term_id = t2.sal_returned_term_id " +
			"AND t1.sales_no = t2.sal_returned_resheet_no ")
	public void deleteSalpReturnedReceiptTemp();

	/**
	 * 期間売上テンポラリ削除 (salp)
	 */
	@Sql("DROP TABLE IF EXISTS sales_salp_temp ")
	public void deleteSalesSalpTemp();

	/**
	 * 期間売上テンポラリ作成 (salr)
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param staMonth
	 */
	@Sql(	"CREATE TEMPORARY TABLE " +
				"sales_salr_temp AS " +
			"SELECT " +
				"* " +
			"FROM " +
				"sales " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND sal_returned_flg = '0' " +
				"AND tochar(sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') BETWEEN to_char(CAST(/*staMonth*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') AND to_char(CAST(/*endMonth*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') " +
				"AND sal_kaiin_no IS NOT NULL " +
				"AND sal_sale_proceeds >= 0 " +                                // 返品・マイナス会計を除く
				"AND (sales_tickets_kbn <> 1 OR sales_tickets_kbn IS NULL) " + // チケット解約の解約料を除く
				"ORDER BY sal_kaiin_no ASC ")
	@Arguments({ "companyCd", "officeCd", "staMonth", "endMonth" })
	public void createSalesSalrTemp(Integer companyCd, Integer officeCd, Timestamp staMonth, Timestamp endMonth);

	/**
	 * 期間売上テンポラリ主キー作成 (salr)
	 */
	@Sql(	"ALTER TABLE sales_salr_temp " +
			"ADD CONSTRAINT sales_salr_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sal_term_id, sales_no) ")
	public void createSalesSalrTempPkey();

	/**
	 * 期間売上テンポラリINDEX作成 (salr - open_date)
	 */
	@Sql(	"CREATE INDEX sales_salr_temp_open_date " +
			"ON sales_salr_temp USING btree (sal_open_date) ")
	public void createSalesSalrTempOpenDateIndex();

	/**
	 * 期間売上テンポラリINDEX作成 (salr - sal_sales_date)
	 */
	@Sql(	"CREATE INDEX sales_salr_temp_sal_sales_date " +
			"ON sales_salr_temp USING btree (sal_sales_date) ")
	public void createSalesSalrTempSalSalesDateIndex();

	/**
	 * 期間売上テンポラリINDEX作成 (salr - sal_kaiin_no)
	 */
	@Sql(	"CREATE INDEX sales_salr_temp_sal_kaiin_no " +
			"ON sales_salr_temp USING btree (sal_kaiin_no) ")
	public void createSalesSalrTempSalKaiinNoIndex();

	/**
	 * 期間売上テンポラリから分割払レシート(売掛金支払)を除外
	 */
	@Sql(	"DELETE FROM sales_salr_temp t1 USING hire_purchase_receipt_temp t2 " +
			"WHERE t1.company_cd = t2.company_cd " +
			"AND t1.office_cd = t2.office_cd " +
			"AND t1.sal_term_id = t2.term_id " +
			"AND t1.sales_no = t2.sales_no ")
	public void deleteSalrHirePurchaseReceiptTemp();

	/**
	 * 期間売上テンポラリから返品レシート(返品元)を除外
	 */
	@Sql(	"DELETE FROM sales_salr_temp t1 USING returned_receipt_temp t2 " +
			"WHERE t1.company_cd = t2.company_cd " +
			"AND t1.office_cd = t2.sal_returned_office_cd " +
			"AND t1.sal_term_id = t2.sal_returned_term_id " +
			"AND t1.sales_no = t2.sal_returned_resheet_no ")
	public void deleteSalrReturnedReceiptTemp();

	/**
	 * 期間売上テンポラリ削除 (salr)
	 */
	@Sql("DROP TABLE IF EXISTS sales_salr_temp ")
	public void deleteSalesSalrTemp();

	/**
	 * 期間売上テンポラリ作成 (return_months)
	 */
	@Sql(	"CREATE TEMPORARY TABLE " +
				"sales_return_months_temp AS " +
			"SELECT " +
				"salf.sal_kaiin_no, " +
				"MIN(to_char(salr.sal_open_date, 'yyyy/MM')) AS return_months " +
			"FROM " +
				"sales_salf_temp salf " +
			"LEFT JOIN " +
				"sales_salr_temp salr " +
			"ON " +
				"salf.sal_kaiin_no = salr.sal_kaiin_no " +
			"AND(" +
				"salr.sal_open_date > salf.sal_open_date " +
				"OR(" +
					"salr.sal_open_date = salf.sal_open_date " +
					"AND " +
					"salr.sal_sales_date > salf.sal_sales_date " +
				") " +
			") " +
			"GROUP BY " +
				"salf.sal_kaiin_no " +
			"ORDER BY " +
				"salf.sal_kaiin_no ASC ")
	@Arguments({})
	public void createSalesReturnMonthsTemp();

	/**
	 * 期間売上テンポラリINDEX作成 (return_months - kaiin_no)
	 */
	@Sql(	"CREATE INDEX sales_return_months_temp_kaiin_no " +
			"ON sales_return_months_temp USING btree (sal_kaiin_no ASC) ")
	public void createSalesReturnMonthsIndex();

	/**
	 * 期間売上テンポラリ削除 (return_months)
	 */
	@Sql("DROP TABLE IF EXISTS sales_return_months_temp ")
	public void deleteSalesReturnMonthsTemp();

	/**
	 * 期間売上テンポラリ作成 (first_visit_kbn)
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param staMonth
	 */
	@Sql(	"CREATE TEMPORARY TABLE " +
				"sales_first_visit_kbn_temp AS " +
			"SELECT " +
				"salf.sal_kaiin_no, " +
				"COALESCE(COUNT(DISTINCT salp.office_cd || '-' || salp.sal_term_id || '-' || salp.sal_group_no), 0) AS firstVisitKbn " +
			"FROM " +
				"sales_salf_temp salf " +
			"LEFT JOIN " +
				"sales_salp_temp salp " +
			"ON " +
				"salf.sal_kaiin_no = salp.sal_kaiin_no " +
			"GROUP BY " +
				"salf.sal_kaiin_no ")
	@Arguments({})
	public void createSalesFirstVisitKbnTemp();

	/**
	 * 期間売上テンポラリINDEX作成 (first_visit_kbn - kaiin_no)
	 */
	@Sql(	"CREATE INDEX sales_first_visit_kbn_temp_kaiin_no " +
			"ON sales_first_visit_kbn_temp USING btree (sal_kaiin_no ASC) ")
	public void createSalesFirstVisitKbnIndex();

	/**
	 * 期間売上テンポラリ削除 (first_visit_kbn)
	 */
	@Sql("DROP TABLE IF EXISTS sales_first_visit_kbn_temp ")
	public void deleteSalesFirstVisitKbnTemp();
}
