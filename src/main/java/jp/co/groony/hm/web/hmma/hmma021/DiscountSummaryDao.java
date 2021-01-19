/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Date;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 割引集計表DAO
 * @author kakuta
 *
 */
@S2Dao(bean=DiscountSummaryDto.class)
public interface DiscountSummaryDao {

	public static final String SEL_DISCOUNT_SUMMARY =
		"SELECT " +
		"  s.office_cd " +
		"  ,o.of_name " +
		"  ,o.of_sort_no " +
		"  ,s.sal_open_date " +
		"  ,s.sal_sales_date " +
		"  ,k.kokyaku_cd " +
		"  ,k.kya_kaiin_no " +
		"  ,k.kya_public_kaiin_no " +
		"  ,k.kya_name " +
		"  ,CASE WHEN is_first_visit(s.company_cd, s.office_cd, s.sal_term_id, s.sales_no, s.sal_kaiin_no, s.sal_open_date) THEN '○' ELSE '' END AS first " +
		"  ,pdt.discount_ticket_title " +
		"  ,s.sal_subtotal AS sal_total " +
		"  ,pdt.discount_ticket_all " +
		"  ,s.sal_sale_proceeds " +
		"  ,r.tantou_id " +
		"  ,hu.ha_user_name " +
		"  ,CASE WHEN r.nominate_flg THEN '○' ELSE '' END AS nominate " +
		"FROM sales s " +

		"INNER JOIN office o " +
		"ON o.company_cd = s.company_cd " +
		"AND o.office_cd = s.office_cd " +

		"INNER JOIN p_discount_ticket pdt " +
		"ON pdt.company_cd = s.company_cd " +
		"AND pdt.office_cd = s.office_cd " +
		"AND pdt.term_id = s.sal_term_id " +
		"AND pdt.sales_no = s.sales_no " +
		"AND pdt.discount_ticket_syu = '1' " +

		"LEFT JOIN kokyaku k " +
		"ON k.company_cd = s.company_cd " +
		"AND k.kya_kaiin_no = s.sal_kaiin_no " +

		"LEFT JOIN reservation r " +
		"ON r.company_cd = s.company_cd " +
		"AND r.sal_office_cd = s.office_cd " +
		"AND r.sal_term_id = s.sal_term_id " +
		"AND r.sales_no = s.sales_no " +

		"LEFT JOIN hansoku_user hu " +
		"ON hu.company_cd = r.company_cd " +
		"AND hu.ha_user_id = r.tantou_id " +

		"WHERE s.company_cd = /*companyCd*/ " +
		"AND s.sal_open_date BETWEEN /*openDateSt*/ AND /*openDateEd*/ " +
		"AND s.office_cd IN /*officeCdList*/(141) " +
		"AND s.sal_returned_resheet_no = 0 " +
		"AND NOT EXISTS( " +
		"  SELECT 1 " +
		"  FROM sales s2 " +
		"  WHERE s.company_cd = s2.company_cd " +
		"  AND s.office_cd = s2.sal_returned_office_cd " +
		"  AND s.sal_term_id = s2.sal_returned_term_id " +
		"  AND s.sales_no = s2.sal_returned_resheet_no " +
		"  AND s.sal_kaiin_no = s2.sal_kaiin_no " +
		") " +

		"UNION ALL " +

		"SELECT " +
		"  s.office_cd " +
		"  ,o.of_name " +
		"  ,o.of_sort_no " +
		"  ,s.sal_open_date " +
		"  ,s.sal_sales_date " +
		"  ,k.kokyaku_cd " +
		"  ,k.kya_kaiin_no " +
		"  ,k.kya_public_kaiin_no " +
		"  ,k.kya_name " +
		"  ,CASE WHEN is_first_visit(s.company_cd, s.office_cd, s.sal_term_id, s.sales_no, s.sal_kaiin_no, s.sal_open_date) THEN '○' ELSE '' END AS first " +
		"  ,pdt.discount_ticket_title " +
		"  ,sd.sad_goods_price AS sal_total " +
		"  ,pdt.discount_ticket_all " +
		"  ,sd.sad_sale_proceeds " +
		"  ,r.tantou_id " +
		"  ,hu.ha_user_name " +
		"  ,CASE WHEN r.nominate_flg THEN '○' ELSE '' END AS nominate " +
		"FROM sales s " +

		"INNER JOIN sales_details sd " +
		"ON sd.company_cd = s.company_cd " +
		"AND sd.office_cd = s.office_cd " +
		"AND sd.sad_term_id = s.sal_term_id " +
		"AND sd.sales_no = s.sales_no " +

		"INNER JOIN office o " +
		"ON o.company_cd = s.company_cd " +
		"AND o.office_cd = s.office_cd " +

		"INNER JOIN p_discount_ticket pdt " +
		"ON pdt.company_cd = sd.company_cd " +
		"AND pdt.office_cd = sd.office_cd " +
		"AND pdt.term_id = sd.sad_term_id " +
		"AND pdt.sales_no = sd.sales_no " +
		"AND pdt.sales_details_no = sd.sales_details_no " +
		"AND pdt.discount_ticket_syu = '2' " +

		"LEFT JOIN kokyaku k " +
		"ON k.company_cd = s.company_cd " +
		"AND k.kya_kaiin_no = s.sal_kaiin_no " +

		"LEFT JOIN reservation r " +
		"ON r.company_cd = s.company_cd " +
		"AND r.sal_office_cd = s.office_cd " +
		"AND r.sal_term_id = s.sal_term_id " +
		"AND r.sales_no = s.sales_no " +

		"LEFT JOIN hansoku_user hu " +
		"ON hu.company_cd = r.company_cd " +
		"AND hu.ha_user_id = r.tantou_id " +

		"WHERE s.company_cd = /*companyCd*/ " +
		"AND s.sal_open_date BETWEEN /*openDateSt*/ AND /*openDateEd*/ " +
		"AND s.office_cd IN /*officeCdList*/(1,2) " +
		"AND s.sal_returned_resheet_no = 0 " +
		"AND NOT EXISTS( " +
		"  SELECT 1 " +
		"  FROM sales s2 " +
		"  WHERE s.company_cd = s2.company_cd " +
		"  AND s.office_cd = s2.sal_returned_office_cd " +
		"  AND s.sal_term_id = s2.sal_returned_term_id " +
		"  AND s.sales_no = s2.sal_returned_resheet_no " +
		"  AND s.sal_kaiin_no = s2.sal_kaiin_no " +
		") ";

	/**
	 * 参照期間内会計日別一覧取得
	 * @param companyCd
	 * @param openDateSt
	 * @param openDateEd
	 * @param officeCdList
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(
		"SELECT * FROM ( " + SEL_DISCOUNT_SUMMARY + ") tbl ORDER BY of_sort_no, office_cd, sal_open_date, sal_sales_date " +
		"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
	)
	@Arguments( {"companyCd", "openDateSt", "openDateEd", "officeCdList", "dispCntFrom", "dispCnt"})
	public List<DiscountSummaryDto> selOpenDate(Integer companyCd, Date openDateSt, Date openDateEd, List<Integer> officeCdList, Integer dispCntFrom, Integer dispCnt);

	/**
	 * 参照期間内会計日別一覧取得
	 * @param companyCd
	 * @param openDateSt
	 * @param openDateEd
	 * @param officeCdList
	 * @return
	 */
	@Sql(
		"SELECT COUNT(1) FROM (" + SEL_DISCOUNT_SUMMARY + ") tbl"
	)
	@Arguments( {"companyCd", "openDateSt", "openDateEd", "officeCdList"})
	public int selCntOpenDate(Integer companyCd, Date openDateSt, Date openDateEd, List<Integer> officeCdList);
}
