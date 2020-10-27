/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.dto.RevisitDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 再来店DAO
 *
 * @author kakuta
 */
@S2Dao(bean=RevisitDto.class)
public interface RevisitDao {

	/**
	 * 店舗別の新規客数・新規再来客数・2回目再来客数・3回目再来客数を取得
	 * @return 再来店DTO
	 */
	@Sql(
		"SELECT " +
		"  COALESCE(COUNT(1), 0) as shinki " +
		"  ,COALESCE(SUM(CASE WHEN cnt > 1 THEN 1 ELSE 0 END), 0) as sairai1 " +
		"  ,COALESCE(SUM(CASE WHEN cnt > 2 THEN 1 ELSE 0 END), 0) as sairai2 " +
		"  ,COALESCE(SUM(CASE WHEN cnt > 3 THEN 1 ELSE 0 END), 0) as sairai3  " +
		"FROM ( " +

		"SELECT s.company_cd, s.office_cd, s.sal_kaiin_no, SUM(s.sal_head_count) as cnt " +
		"FROM sales s " +

		"INNER JOIN first_visit_open_date fvod " +
		"ON fvod.company_cd = /*companyCd*/ " +
		"AND fvod.office_cd = /*officeCd*/ " +
		"AND fvod.fv_open_date BETWEEN /*startDate*/ AND CAST(/*startDate*/ AS date) + CAST('1 months' AS INTERVAL) + CAST('-1 days' AS INTERVAL) " +
		"AND s.company_cd = fvod.company_cd " +
		"AND s.office_cd = fvod.office_cd " +
		"AND s.sal_kaiin_no = fvod.kaiin_no " +

		"WHERE s.company_cd = /*companyCd*/ " +
		"AND s.office_cd = /*officeCd*/ " +
		"AND (s.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
		"  OR s.sal_returned_open_date BETWEEN /*startDate*/ AND /*endDate*/) " +

		"GROUP BY s.company_cd, s.office_cd, s.sal_kaiin_no " +
		"HAVING SUM(s.sal_head_count) > 0 ) a"
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public RevisitDto selectTenpo(Integer companyCd, Integer officeCd, Date startDate, Date endDate);

	/**
	 * 店舗別の新規客数・新規再来客数・2回目再来客数・3回目再来客数を取得（店舗未指定）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
		"SELECT office_cd, " +
			"COALESCE(COUNT(1), 0) as shinki, " +
			"COALESCE(SUM(CASE WHEN cnt > 1 THEN 1 ELSE 0 END), 0) as sairai1, " +
			"COALESCE(SUM(CASE WHEN cnt > 2 THEN 1 ELSE 0 END), 0) as sairai2, " +
			"COALESCE(SUM(CASE WHEN cnt > 3 THEN 1 ELSE 0 END), 0) as sairai3  " +
		"FROM ( " +
			"SELECT s.company_cd, s.office_cd, s.sal_kaiin_no, SUM(s.sal_head_count) as cnt " +
			"FROM sales s " +

			"INNER JOIN first_visit_open_date fvod " +
			"ON fvod.company_cd = /*companyCd*/ " +
			"AND fvod.fv_open_date BETWEEN /*startDate*/ AND CAST(/*startDate*/ AS date) + CAST('1 months' AS INTERVAL) + CAST('-1 days' AS INTERVAL) " +
			"AND s.company_cd = fvod.company_cd " +
			"AND s.office_cd = fvod.office_cd " +
			"AND s.sal_kaiin_no = fvod.kaiin_no " +

			"WHERE s.company_cd = /*companyCd*/ " +
			"AND (s.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
			"  OR s.sal_returned_open_date BETWEEN /*startDate*/ AND /*endDate*/) " +
			"GROUP BY s.company_cd, s.office_cd, s.sal_kaiin_no " +
			"HAVING SUM(s.sal_head_count) > 0 " +
		") a " +
		"GROUP BY office_cd ")
	@Arguments( { "companyCd", "startDate", "endDate" })
	public List<RevisitDto> selectTenpoNoOffice(Integer companyCd, Date startDate, Date endDate);

	/**
	 * 店舗別の客数・総再来客数を取得
	 * @return 再来店DTO
	 */
	@Sql(
		"SELECT " +
		"  COALESCE(COUNT(1), 0) as kyakusuu " +
		"  ,COALESCE(SUM(CASE WHEN cnt > 1 THEN 1 ELSE 0 END), 0) as sousairai " +
		"FROM ( " +

		"SELECT s.company_cd, s.office_cd, s.sal_kaiin_no, SUM(s.sal_head_count) as cnt " +
		"FROM sales s " +

		"INNER JOIN (SELECT DISTINCT company_cd, office_cd, sal_kaiin_no FROM sales  " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND sal_open_date BETWEEN /*startDate*/ AND CAST(/*startDate*/ AS date) + CAST('1 months' AS INTERVAL) + CAST('-1 days' AS INTERVAL) " +
		") s2 " +
		"ON s.company_cd = s2.company_cd " +
		"AND s.office_cd = s2.office_cd " +
		"AND s.sal_kaiin_no = s2.sal_kaiin_no " +

		"WHERE s.company_cd = /*companyCd*/ " +
		"AND s.office_cd = /*officeCd*/ " +
		"AND (s.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
		"OR s.sal_returned_open_date BETWEEN /*startDate*/ AND /*endDate*/) " +

		"GROUP BY s.company_cd, s.office_cd, s.sal_kaiin_no " +
		"HAVING SUM(s.sal_head_count) > 0 ) a"
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public RevisitDto selectSousairaiTenpo(Integer companyCd, Integer officeCd, Date startDate, Date endDate);

	/**
	 * 店舗別の客数・総再来客数を取得（店舗未指定）
	 *
	 * @param companyCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
		"SELECT office_cd, " +
			"COALESCE(COUNT(1), 0) as kyakusuu, " +
			"COALESCE(SUM(CASE WHEN cnt > 1 THEN 1 ELSE 0 END), 0) as sousairai " +
		"FROM ( " +
			"SELECT s.company_cd, s.office_cd, s.sal_kaiin_no, SUM(s.sal_head_count) as cnt " +
			"FROM sales s " +

			"INNER JOIN (SELECT DISTINCT company_cd, office_cd, sal_kaiin_no FROM sales  " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND sal_open_date BETWEEN /*startDate*/ AND CAST(/*startDate*/ AS date) + CAST('1 months' AS INTERVAL) + CAST('-1 days' AS INTERVAL) " +
			") s2 " +
			"ON s.company_cd = s2.company_cd " +
			"AND s.office_cd = s2.office_cd " +
			"AND s.sal_kaiin_no = s2.sal_kaiin_no " +

			"WHERE s.company_cd = /*companyCd*/ " +
			"AND (s.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
			"OR s.sal_returned_open_date BETWEEN /*startDate*/ AND /*endDate*/) " +

			"GROUP BY s.company_cd, s.office_cd, s.sal_kaiin_no " +
			"HAVING SUM(s.sal_head_count) > 0 " +
		") a " +
		"GROUP BY office_cd ")
	@Arguments( { "companyCd", "startDate", "endDate" })
	public List<RevisitDto> selectSousairaiTenpoNoOffice(Integer companyCd, Date startDate, Date endDate);

	/**
	 * 担当別の新規客数・新規再来客数・2回目再来客数・3回目再来客数を取得
	 * @return 再来店DTO
	 */
	@Sql(
		"SELECT " +
		"  COALESCE(SUM(CASE WHEN cnt > 0 AND is_revisit(company_cd, office_cd, sal_kaiin_no, /*startDate*/, /*endDate*/, /*haUserId*/, 0, true) THEN 1 ELSE 0 END), 0) as shinki " +
		"  ,COALESCE(SUM(CASE WHEN cnt > 1 AND is_revisit(company_cd, office_cd, sal_kaiin_no, /*startDate*/, /*endDate*/, /*haUserId*/, 1, false) THEN 1 ELSE 0 END), 0) as sairai1 " +
		"  ,COALESCE(SUM(CASE WHEN cnt > 2 AND is_revisit(company_cd, office_cd, sal_kaiin_no, /*startDate*/, /*endDate*/, /*haUserId*/, 2, false) THEN 1 ELSE 0 END), 0) as sairai2 " +
		"  ,COALESCE(SUM(CASE WHEN cnt > 3 AND is_revisit(company_cd, office_cd, sal_kaiin_no, /*startDate*/, /*endDate*/, /*haUserId*/, 3, true) THEN 1 ELSE 0 END), 0) as sairai3 " +
		"FROM ( " +

		"SELECT s.company_cd, s.office_cd, s.sal_kaiin_no, SUM(s.sal_head_count) as cnt " +
		"FROM sales s " +

		"INNER JOIN first_visit_open_date fvod " +
		"ON fvod.company_cd = /*companyCd*/ " +
		"AND fvod.office_cd = /*officeCd*/ " +
		"AND fvod.fv_open_date BETWEEN /*startDate*/ AND CAST(/*startDate*/ AS date) + CAST('1 months' AS INTERVAL) + CAST('-1 days' AS INTERVAL) " +
		"AND s.company_cd = fvod.company_cd " +
		"AND s.office_cd = fvod.office_cd " +
		"AND s.sal_kaiin_no = fvod.kaiin_no " +

		"WHERE s.company_cd = /*companyCd*/ " +
		"AND s.office_cd = /*officeCd*/ " +
		"AND (s.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
		"  OR s.sal_returned_open_date BETWEEN /*startDate*/ AND /*endDate*/) " +

		"GROUP BY s.company_cd, s.office_cd, s.sal_kaiin_no " +
		"HAVING SUM(s.sal_head_count) > 0 ) a"
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public RevisitDto selectTantou(Integer companyCd, Integer officeCd, Date startDate, Date endDate, String haUserId);

	/**
	 * 担当別の客数・総再来客数を取得
	 * @return 再来店DTO
	 */
	@Sql(
		"SELECT " +
		"  COALESCE(SUM(CASE WHEN cnt > 0 AND is_revisit(company_cd, office_cd, sal_kaiin_no, /*startDate*/, /*endDate*/, /*haUserId*/, 0, true) THEN 1 ELSE 0 END), 0) as kyakusuu " +
		"  ,COALESCE(SUM(CASE WHEN cnt > 1 AND is_revisit(company_cd, office_cd, sal_kaiin_no, /*startDate*/, /*endDate*/, /*haUserId*/, 2, true) THEN 1 ELSE 0 END), 0) as sousairai " +
		"FROM ( " +

		"SELECT s.company_cd, s.office_cd, s.sal_kaiin_no, SUM(s.sal_head_count) as cnt " +
		"FROM sales s " +

		"INNER JOIN (SELECT DISTINCT company_cd, office_cd, sal_kaiin_no FROM sales  " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND sal_open_date BETWEEN /*startDate*/ AND CAST(/*startDate*/ AS date) + CAST('1 months' AS INTERVAL) + CAST('-1 days' AS INTERVAL) " +
		") s2 " +
		"ON s.company_cd = s2.company_cd " +
		"AND s.office_cd = s2.office_cd " +
		"AND s.sal_kaiin_no = s2.sal_kaiin_no " +

		"WHERE s.company_cd = /*companyCd*/ " +
		"AND s.office_cd = /*officeCd*/ " +
		"AND (s.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
		"OR s.sal_returned_open_date BETWEEN /*startDate*/ AND /*endDate*/) " +

		"GROUP BY s.company_cd, s.office_cd, s.sal_kaiin_no " +
		"HAVING SUM(s.sal_head_count) > 0 ) a"
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
	public RevisitDto selectSousairaiTantou(Integer companyCd, Integer officeCd, Date startDate, Date endDate, String haUserId);
}

