/**
 * 再来店分析 失客顧客一覧取得
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 顧客拡張DAO（再来店分析用）
 * @author shirokawa
 *
 */
@S2Dao(bean=KokyakuExpRevisitAnalyzeDto.class)
public interface KokyakuExpRevisitAnalyzeDao {

//	/**
//	 * 再来店分析 顧客情報取得
//	 * @param 会社コード
//	 * @param オフィスコード
//	 * @param 販促ユーザID
//	 * @param 検索対象とする年月
//	 * @param 会員番号文字列リスト
//	 * @return 顧客拡張Dto（再来店分析用）リスト
//	 */
//	@Sql(
//		"SELECT " +
//			"kya.*, " +
//			"sal.sal_open_date AS visitDate, " +
//			"sal.sal_total AS salTotal, " +
//			"(SELECT ha_user_name FROM hansoku_user_of_period huop " +
//			"WHERE huop.company_cd = kya.company_cd AND huop.ha_user_id = sal.sal_ha_user_id " +
//			"ORDER BY huop.op_start_date DESC OFFSET 0 LIMIT 1) AS kyaTantouName2 " +
//		"FROM kokyaku kya " +
//		"INNER JOIN ( " +
//			"SELECT " +
//				"sal_kaiin_no, " +
//				"MIN(sal_open_date) AS sal_open_date, " +
//				"SUM(sal_total) AS sal_total, " +
//				"sal_ha_user_id " +
//			"FROM sales s " +
//			"WHERE " +
//				"company_cd = /*companyCd*/ " +
//				"AND office_cd = /*officeCd*/ " +
//				"/*IF haUserId != null*/AND sal_ha_user_id = /*haUserId*//*END*/ " +
//				"AND to_char(sal_open_date,'YYYY-MM') = to_char(to_timestamp(/*visitMonth*/,'YYYY-MM-DD'),'YYYY-MM') " +
//				"AND sal_kaiin_no IS NOT NULL " +
//				"AND NOT EXISTS ( " +	//売掛金支払を除く
//					"SELECT 1 FROM hire_purchase_receipt hpr " +
//					"WHERE hpr.company_cd =s.company_cd " +
//					"AND hpr.office_cd = s.office_cd " +
//					"AND hpr.term_id = s.sal_term_id " +
//					"AND hpr.sales_no = s.sales_no " +
//				") " +
//				"AND NOT EXISTS ( " +	//返品元を除く
//					"SELECT 1 FROM sales s1 " +
//					"WHERE s1.company_cd =s.company_cd " +
//					"AND s1.sal_returned_office_cd = s.office_cd " +
//					"AND s1.sal_returned_term_id = s.sal_term_id " +
//					"AND s1.sal_returned_resheet_no = s.sales_no " +
//				") " +
//				"AND s.sal_sale_proceeds >= 0 " +	//返品・マイナス会計を除く
//			"GROUP BY sal_kaiin_no, sal_ha_user_id " +
//		") sal ON kya.kya_kaiin_no = sal.sal_kaiin_no " +
//		"WHERE " +
//			"kya.company_cd = /*companyCd*/ " +
//			"AND kya.kya_kaiin_no IN /*kaiinNoItems*/('1') " +
//		"ORDER BY sal.sal_open_date, kya.kya_furigana, kya.kya_name, kya.kokyaku_cd "
//		)
//	@Arguments( { "companyCd","officeCd","haUserId", "visitMonth","kaiinNoItems"})
//	public List<KokyakuExpRevisitAnalyzeDto> selectRevisitAnalyzeKokyaku(Integer companyCd,Integer officeCd,String haUserId,Timestamp visitMonth,List<String> kaiinNoItems);

	/**
	 * 再来店分析 顧客情報取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 販促ユーザID
	 * @param 検索対象とする年月
	 * @param 会員番号文字列リスト
	 * @return 顧客拡張Dto（再来店分析用）リスト
	 */
	@Sql(	"SELECT DISTINCT " +
				"kya.*, " +
				"first_value(sal.company_cd) OVER(PARTITION BY sal.sal_kaiin_no ORDER BY sal.sal_open_date DESC, sal.sal_sales_date DESC) AS company_cd, " +
				"first_value(sal.office_cd) OVER(PARTITION BY sal.sal_kaiin_no ORDER BY sal.sal_open_date DESC, sal.sal_sales_date DESC) AS office_cd, " +
				"first_value(sal.sal_term_id) OVER(PARTITION BY sal.sal_kaiin_no ORDER BY sal.sal_open_date DESC, sal.sal_sales_date DESC) AS sal_term_id, " +
				"first_value(sal.sales_no) OVER(PARTITION BY sal.sal_kaiin_no ORDER BY sal.sal_open_date DESC, sal.sal_sales_date DESC) AS sales_no, " +
				"first_value(sal.sal_open_date) OVER(PARTITION BY sal.sal_kaiin_no ORDER BY sal.sal_open_date DESC, sal.sal_sales_date DESC) AS visit_date, " +
				"first_value(huop.ha_user_name) OVER(PARTITION BY sal.sal_kaiin_no ORDER BY huop.op_start_date DESC, sal.sal_open_date DESC, sal.sal_sales_date DESC) AS kya_tantou_name2 " +
			"FROM " +
				"kokyaku kya " +
			"INNER JOIN " +
				"sales sal " +
			"ON " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"/*IF haUserId != null*/AND sal_ha_user_id = /*haUserId*//*END*/ " +
				"AND to_char(sal.sal_open_date,'YYYY-MM') = to_char(to_timestamp(/*visitMonth*/,'YYYY-MM-DD'),'YYYY-MM') " +
				"AND sal.sal_kaiin_no IS NOT NULL " +
				"AND NOT EXISTS ( " +	//売掛金支払を除く
					"SELECT 1 FROM hire_purchase_receipt hpr " +
					"WHERE hpr.company_cd = sal.company_cd " +
					"AND hpr.office_cd = sal.office_cd " +
					"AND hpr.term_id = sal.sal_term_id " +
					"AND hpr.sales_no = sal.sales_no " +
				") " +
				"AND NOT EXISTS ( " +	//返品元を除く
					"SELECT 1 FROM sales s1 " +
					"WHERE s1.company_cd = /*companyCd*/ " +
					"AND s1.company_cd = sal.company_cd " +
					"AND s1.sal_returned_office_cd = sal.office_cd " +
					"AND s1.sal_returned_term_id = sal.sal_term_id " +
					"AND s1.sal_returned_resheet_no = sal.sales_no " +
					"AND (s1.sales_tickets_kbn <> 1 OR s1.sales_tickets_kbn IS NULL) " +//チケット解約は返品じゃない
				") " +
				"AND sal.sal_sale_proceeds >= 0 " +	//返品・マイナス会計を除く
				"AND (sal.sales_tickets_kbn <> 1 OR sal.sales_tickets_kbn IS NULL) " +//チケット解約の解約料を除く
				"AND kya.company_cd = sal.company_cd " +
				"AND kya.kya_kaiin_no = sal.sal_kaiin_no " +
			"LEFT JOIN " +
				"hansoku_user_of_period huop " +
			"ON " +
				"huop.company_cd = kya.company_cd " +
				"AND huop.ha_user_id = sal.sal_ha_user_id " +
			"WHERE " +
				"kya.company_cd = /*companyCd*/ " +
				"AND kya.kya_kaiin_no IN /*kaiinNoItems*/('1') " +
			"ORDER BY " +
				"visit_date, kya.kya_furigana, kya.kya_name, kya.kokyaku_cd ")
	@Arguments( { "companyCd","officeCd","haUserId", "visitMonth","kaiinNoItems"})
	public List<KokyakuExpRevisitAnalyzeDto> selectRevisitAnalyzeKokyaku(Integer companyCd,Integer officeCd,String haUserId,Timestamp visitMonth,List<String> kaiinNoItems);

}
