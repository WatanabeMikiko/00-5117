/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesExpHistoryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 売上 拡張DAO（施術履歴）
 * @author shirokawa
 *
 */
@S2Dao(bean=SalesExpHistoryDto.class)
public interface SalesExpHistoryDao {

	/**
	 * 会員番号から施術履歴（会計履歴）を取得
	 * @param companyCd
	 * @param officeCd
	 * @param salKaiinNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"sal.*, " +
				"of.of_name, " +
				"extract(year from sal.sal_open_date) AS sal_open_date_year, " +
				"extract(month from sal.sal_open_date) AS sal_open_date_month, " +
				"extract(day from sal.sal_open_date) AS sal_open_date_day, " +
				"/*IF cutSalHuNameSize > 0*/ " +
					"CASE WHEN /*cutSalHuNameSize*/10 < CHAR_LENGTH(COALESCE(hu.ha_user_name,sal.sal_ha_user_name)) " +
						"THEN SUBSTR( COALESCE(hu.ha_user_name,sal.sal_ha_user_name),1,/*cutSalHuNameSize*/10) || '...' " +
						"ELSE COALESCE(hu.ha_user_name,sal.sal_ha_user_name) " +
						"END " +
				"-- ELSE " +
					"COALESCE(hu.ha_user_name,sal.sal_ha_user_name) " +
				"/*END*/ AS cut_sal_ha_user_name " +
			"FROM " +
				"sales sal " +
			"LEFT JOIN " +
				"office of " +
			"ON " +
				"of.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = of.office_cd " +
			"LEFT JOIN " +
				"hansoku_user hu " +
			"ON " +
				"hu.company_cd = /*companyCd*/ " +
				"AND hu.ha_user_id = sal.sal_ha_user_id " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"/*IF officeCd!=null*/AND sal.office_cd = /*officeCd*/ /*END*/ " +
				"AND sal.sal_kaiin_no = /*salKaiinNo*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"ORDER BY " +
				"sal.sal_sales_date DESC " +
			"LIMIT " +
				"/*limit*/ "
	)
	@Arguments( { "companyCd", "officeCd", "salKaiinNo", "cutSalHuNameSize", "limit" })
	public List<SalesExpHistoryDto> selectSalesHistoryByKaiinNo(Integer companyCd, Integer officeCd, String salKaiinNo, int cutSalHuNameSize, int limit);

	/**
	 * 会員番号から施術履歴（会計履歴）を取得
	 * @param companyCd
	 * @param officeCd
	 * @param salKaiinNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"sal.*, " +
				"of.of_name, " +
				"extract(year from COALESCE(sal.sal_open_date,rsv.reservation_date)) AS sal_open_date_year, " +
				"extract(month from COALESCE(sal.sal_open_date,rsv.reservation_date)) AS sal_open_date_month, " +
				"extract(day from COALESCE(sal.sal_open_date,rsv.reservation_date)) AS sal_open_date_day, " +
				"/*IF cutSalHuNameSize > 0*/ " +
					"CASE WHEN /*cutSalHuNameSize*/10 < CHAR_LENGTH(COALESCE(hu.ha_user_name,sal.sal_ha_user_name)) " +
						"THEN SUBSTR( COALESCE(hu.ha_user_name,sal.sal_ha_user_name),1,/*cutSalHuNameSize*/10) || '...' " +
						"ELSE COALESCE(hu.ha_user_name,sal.sal_ha_user_name) " +
						"END " +
				"-- ELSE " +
					"COALESCE(hu.ha_user_name,sal.sal_ha_user_name) " +
				"/*END*/ AS cut_sal_ha_user_name, " +
				"rsv.company_cd AS reservation_company_cd, " +
				"rsv.office_cd AS reservation_office_cd, " +
				"rsv.term_id AS reservation_term_id, " +
				"rsv.reservation_cd AS reservation_reservation_cd, " +
				"rsv.karte_memo AS reservation_karte_memo " +
				", extract(hour from rsv.reservation_start_time) AS rsv_start_time_hour " +
				", extract(minute from rsv.reservation_start_time) AS rsv_start_time_minute " +
				", extract(hour from rsv.reservation_end_time) AS rsv_end_time_hour " +
				", extract(minute from rsv.reservation_end_time) AS rsv_end_time_minute, " +
				"/*IF cutSalHuNameSize > 0*/ " +
					"CASE WHEN /*cutSalHuNameSize*/10 < CHAR_LENGTH(hmt.main_therapist_name) " +
						"THEN SUBSTR( hmt.main_therapist_name,1,/*cutSalHuNameSize*/10) || '...' " +
						"ELSE hmt.main_therapist_name " +
						"END " +
				"-- ELSE " +
					"hmt.main_therapist_name " +
				"/*END*/ AS main_therapist_name " +
			"FROM ( " +
				"SELECT " +
					"s.* " +
				"FROM " +
					"sales s " +
				"WHERE " +
					"s.company_cd = /*companyCd*/ " +
					"/*IF officeCd!=null*/AND s.office_cd = /*officeCd*/ /*END*/ " +
					"AND s.sal_kaiin_no = /*salKaiinNo*/ " +
					"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			") sal " +
			"FULL JOIN ( " +
				"SELECT " +
					"r.company_cd, " +
					"r.office_cd, " +
					"r.term_id, " +
					"r.reservation_cd, " +
					"r.reservation_date, " +
					"r.sal_office_cd, " +
					"r.sal_term_id, " +
					"r.sales_no, " +
					"k.memo_text AS karte_memo, " +
					"r.reservation_start_time " +
					", r.reservation_end_time " +
					", r.tantou_id " +
				"FROM " +
					"reservation r " +
				"LEFT JOIN " +
					"karte k " +
				"ON " +
					"r.company_cd = k.company_cd " +
					"AND r.office_cd = k.office_cd " +
					"AND r.term_id = k.term_id " +
					"AND r.reservation_cd = k.reservation_cd " +
				"WHERE " +
					"r.company_cd = /*companyCd*/ " +
					"/*IF officeCd!=null*/AND r.office_cd = /*officeCd*/ /*END*/ " +
					"AND r.kaiin_no = /*salKaiinNo*/ " +
					"AND r.delete_flag = false " +
			") rsv " +
			"ON " +
				"rsv.company_cd = sal.company_cd " +
				"AND rsv.sal_office_cd = sal.office_cd " +
				"AND rsv.sal_term_id = sal.sal_term_id " +
				"AND rsv.sales_no = sal.sales_no " +
			"LEFT JOIN " +
				"office of " +
			"ON " +
				"of.company_cd = /*companyCd*/ " +
				"AND COALESCE(sal.office_cd,rsv.office_cd) = of.office_cd " +
			"LEFT JOIN " +
				"hansoku_user hu " +
			"ON " +
				"hu.company_cd = /*companyCd*/ " +
				"AND hu.ha_user_id = sal.sal_ha_user_id " +
			"LEFT JOIN (" +
			"	SELECT " +
			"		ha2.company_cd as main_tantou_company_cd, " +
			"		ha2.ha_user_id as main_tantou_id, " +
			"		ha2.ha_user_name as main_therapist_name " +
			"	FROM " +
			"		hansoku_user ha2 " +
			"	WHERE " +
			"		ha2.company_cd = /*companyCd*/ " +
			") hmt " +
			"ON hmt.main_tantou_company_cd = rsv.company_cd " +
			"AND hmt.main_tantou_id = rsv.tantou_id " +
			"ORDER BY " +
				"COALESCE(sal.sal_open_date,rsv.reservation_date) DESC, sal.sal_sales_date DESC, rsv.reservation_start_time " +
			"LIMIT " +
				"/*limit*/ ")
	@Arguments( { "companyCd", "officeCd", "salKaiinNo", "cutSalHuNameSize", "limit" })
	public List<SalesExpHistoryDto> selectSalesHistoryByKaiinNo2(Integer companyCd, Integer officeCd, String salKaiinNo, int cutSalHuNameSize, int limit);

}
