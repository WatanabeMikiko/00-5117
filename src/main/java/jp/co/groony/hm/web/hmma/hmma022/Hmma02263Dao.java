package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Date;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 継続率表 来客・未来客DAO
 */
public interface Hmma02263Dao {

	/**
	 * 継続来店者取得
	 */
	@Sql(
		"SELECT \n" + 
		"	k.kokyaku_cd \n" + 
		"	, k.kya_name \n" + 
		"	, CASE WHEN s.sal_kaiin_no IS NOT NULL THEN true ELSE false END AS continue_flag \n" + 
		"FROM ( \n" + 
		"	SELECT \n" + 
		"		company_cd \n" + 
		"		, kokyaku_cd \n" + 
		"		, kya_name \n" + 
		"		, kya_kaiin_no \n" + 
		"		, kya_furigana \n" + 
		"	FROM kokyaku k \n" + 
		"	WHERE company_cd = /*companyCd*/327 \n" + 
		"	AND kya_kaiin_no IN ( \n" + 
		"		SELECT kaiin_no \n" + 
		"		FROM first_visit_open_date \n" + 
		"		WHERE company_cd = /*companyCd*/327 \n" + 
		"		AND office_cd = /*officeCd*/496 \n" + 
		"		AND fv_open_date BETWEEN /*firstVisitStartDate*/'2018/01/01' AND /*firstVisitEndDate*/'2018/01/01' \n" + 
		"	) \n" + 
		") k \n" + 
		"LEFT JOIN ( \n" + 
		"	SELECT \n" + 
		"		DISTINCT \n" + 
		"		company_cd \n" + 
		"		, sal_kaiin_no \n" + 
		"	FROM sales s \n" + 
		"	WHERE s.company_cd = /*companyCd*/327 \n" + 
		"	AND s.office_cd = /*officeCd*/496 \n" + 
		"	AND s.sal_open_date BETWEEN /*continueVisitStartDate*/'2018/01/02' AND /*continueVisitEndDate*/'2018/01/02' \n" + 
		"	AND sal_kaiin_no IN ( \n" + 
		"		SELECT kaiin_no \n" + 
		"		FROM first_visit_open_date \n" + 
		"		WHERE company_cd = /*companyCd*/327 \n" + 
		"		AND office_cd = /*officeCd*/496 \n" + 
		"		AND fv_open_date BETWEEN /*firstVisitStartDate*/'2018/01/01' AND /*firstVisitEndDate*/'2018/01/01' \n" + 
		"	) \n" + 
		//返品元を除く 
		"	AND NOT EXISTS ( \n" + 
		"		SELECT 1 FROM sales s2 \n" + 
		"		WHERE s2.company_cd = /*companyCd*/327 \n" + 
		"		AND s2.office_cd = /*officeCd*/496 \n" + 
		"		AND s2.sales_tickets_kbn = '2' \n" +			//2:返品
		"		AND s2.company_cd = s.company_cd \n" + 
		"		AND s2.sal_returned_office_cd = s.office_cd \n" + 
		"		AND s2.sal_returned_term_id = s.sal_term_id \n" + 
		"		AND s2.sal_returned_resheet_no = s.sales_no \n" + 
		"	) \n" + 
		//返品を除く
		"	AND COALESCE(s.sal_returned_resheet_no, 0) = 0\n" + 
		//来店人数0を除く
		"	AND s.sal_head_count != 0\n" + 
		//売掛金入金を除く
		"	AND NOT EXISTS ( \n" +
		"		SELECT 1 FROM ( \n" +
		"			SELECT DISTINCT \n" +
		"				company_cd \n" +
		"				, receivable_office_cd \n" +
		"				, receivable_term_id \n" +
		"				, receivable_sales_no \n" +
		"			FROM hire_purchase_details \n" +
		"			WHERE company_cd = /*companyCd*/311 \n" +
		"			UNION \n" +
		"			SELECT DISTINCT \n" +
		"				company_cd \n" +
		"				, receivable_office_cd \n" +
		"				, receivable_term_id \n" +
		"				, receivable_sales_no \n" +
		"			FROM hire_purchase_import_details \n" +
		"			WHERE company_cd = /*companyCd*/311 \n" +
		"		) hpd \n" +
		"		WHERE hpd.company_cd = s.company_cd \n" +
		"		AND hpd.receivable_office_cd = s.office_cd \n" +
		"		AND hpd.receivable_term_id = s.sal_term_id \n" +
		"		AND hpd.receivable_sales_no = s.sales_no \n" +
		"	) \n" +
		") s \n" + 
		"ON s.company_cd = k.company_cd \n" + 
		"AND s.sal_kaiin_no = k.kya_kaiin_no \n" + 
		"ORDER BY k.kya_furigana, continue_flag \n"
			)
	@Arguments( { "companyCd", "officeCd", "firstVisitStartDate", "firstVisitEndDate", "continueVisitStartDate", "continueVisitEndDate" })
	public List<Hmma02263KokyakuDto> selectHmma02263KokyakuList(Integer companyCd, Integer officeCd,
			Date firstVisitStartDate, Date firstVisitEndDate, Date continueVisitStartDate, Date continueVisitEndDate);	
}