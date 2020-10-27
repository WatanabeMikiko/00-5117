package jp.co.groony.hm.dao;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DailyRegistCountDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 日別登録数（LiveMembers登録数、メール登録数）DAO
 * @author shirokawa
 */
@S2Dao(bean = DailyRegistCountDto.class)
public interface DailyRegistCountDao {

	/**
	 * @return
	 */
	public DailyRegistCountDto[] selectAll();

	/**
	 * 主キー検索
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"daily_regist_count " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({ "companyCd", "officeCd", "openDate" })
	public DailyRegistCountDto selectById(Integer companyCd, Integer officeCd, String openDate);

	/**
	 * リアル集計を行う（当日用）
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"DISTINCT ON(op.company_cd, op.office_cd) " +
				"op.company_cd, " +
				"op.office_cd, " +
				"to_char(CAST(DATE_TRUNC('day', CURRENT_TIMESTAMP) AS DATE),'YYYYMMDD') AS open_date, " +
				"COALESCE(lm.kokyaku_regist_count_of_lm,0) AS kokyaku_regist_count_of_lm, " +
				"COALESCE(lm.kokyaku_regist_sum_of_lm,0) AS kokyaku_regist_sum_of_lm, " +
				"COALESCE(em.mail_regist_summary,0) - COALESCE(last_mail_regist_summary.mail_regist_summary,0) AS mail_regist_count, " +
				"COALESCE(em.mail_regist_summary,0) AS mail_regist_summary " +
			"FROM " +
				"office_of_period op " +
			"LEFT JOIN ( " +
				"SELECT " +
					"company_cd, " +
					"kya_my_tenpo AS office_cd, " +
					"COUNT(NULLIF(CAST(DATE_TRUNC('day', lm_regist_date) AS DATE) = CAST(DATE_TRUNC('day', CURRENT_TIMESTAMP) AS DATE), false)) AS kokyaku_regist_count_of_lm, " +
					"COUNT(1) AS kokyaku_regist_sum_of_lm " +
				"FROM " +
					"kokyaku " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND kya_my_tenpo = /*officeCd*/ " +
					//"AND reg_kbn = '" + HmConst.REG_KBN_LMPC + "' " +
					//#1917 PCだけでなく全登録数を出す
					"AND kya_pass is not null " +
				"GROUP BY " +
					"company_cd, kya_my_tenpo " +
			") lm " +
			"ON " +
				"lm.company_cd = op.company_cd " +
				"AND lm.office_cd = op.office_cd " +
			"LEFT JOIN ( " +
				"SELECT " +
					"ko.company_cd, " +
					"kom.office_cd, " +
					"COALESCE(COUNT(*), 0) AS mail_regist_summary " +
				"FROM " +
					"kokyaku ko " +
				"INNER JOIN " +
					"kokyaku_office_mapping kom " +
				"ON " +
					"kom.company_cd = /*companyCd*/ " +
					"AND kom.office_cd = /*officeCd*/ " +
					"AND ko.company_cd = kom.company_cd " +
					"AND ko.kokyaku_cd = kom.kokyaku_cd " +
				"WHERE " +
					"ko.company_cd = /*companyCd*/ " +
					"AND ko.kya_mail_address IS NOT NULL " +
				"GROUP BY " +
					"ko.company_cd,kom.office_cd " +
			") em " +
			"ON " +
				"em.company_cd = op.company_cd " +
				"AND em.office_cd = op.office_cd " +
			"LEFT JOIN ( " +
				"SELECT " +
					"DISTINCT ON(company_cd, office_cd) company_cd, office_cd, mail_regist_summary " +
				"FROM " +
					"daily_regist_count " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
				"ORDER BY " +
					"company_cd ASC, office_cd ASC, open_date DESC " +
			") last_mail_regist_summary " +
			"ON " +
				"op.company_cd = last_mail_regist_summary.company_cd " +
				"AND op.office_cd = last_mail_regist_summary.office_cd " +
			"WHERE " +
				"op.company_cd = /*companyCd*/ " +
				"AND op.office_cd = /*officeCd*/ " +
				"AND op.op_start_date <= CAST(DATE_TRUNC('day', CURRENT_TIMESTAMP) AS DATE) " +
				"AND op.op_end_date >= CAST(DATE_TRUNC('day', CURRENT_TIMESTAMP) AS DATE) ;")
	@Arguments({ "companyCd", "officeCd"})
	public DailyRegistCountDto selectRealDailyRegistCount(Integer companyCd, Integer officeCd);

	/**
	 * 昨日の集計結果があるか？
	 *  ある:true
	 *  ない:false
	 * @return
	 */
	@Sql(	"SELECT EXISTS( " +
				"SELECT " +
					"* " +
				"FROM " +
					"daily_regist_count " +
				"WHERE " +
					"open_date = to_char(CAST(DATE_TRUNC('day', CURRENT_TIMESTAMP + '-1 days') AS DATE),'YYYYMMDD') " +
			") ")
	public boolean selectIsExistsYesterday();

	/**
	 * 営業日の範囲で取得
	 * @param companyCd
	 * @param officeCd
	 * @param startOpenDate
	 * @param endOpenDate
	 * @return
	 */
	@Sql(	"SELECT " +
				"sum_count.company_cd, " +
				"sum_count.office_cd, " +
				"sum_count.kokyaku_regist_count_of_lm, " +
				"last_summary.kokyaku_regist_sum_of_lm, " +
				"sum_count.mail_regist_count, " +
				"last_summary.mail_regist_summary " +
			"FROM( " +
				"SELECT " +
					"company_cd, " +
					"office_cd, " +
					"SUM(kokyaku_regist_count_of_lm) AS kokyaku_regist_count_of_lm, " +
					"SUM(mail_regist_count) AS mail_regist_count " +
				"FROM " +
					"daily_regist_count " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
				"GROUP BY " +
					"company_cd, office_cd " +
			") sum_count " +
			"INNER JOIN ( " +
				"SELECT " +
					"company_cd, " +
					"office_cd, " +
					"kokyaku_regist_sum_of_lm, " +
					"mail_regist_summary " +
				"FROM " +
					"daily_regist_count " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
				"ORDER BY " +
					"open_date DESC " +
				"LIMIT 1 " +
			") last_summary " +
			"ON " +
				"sum_count.company_cd = last_summary.company_cd " +
				"AND sum_count.office_cd = last_summary.office_cd ")
	@Arguments({ "companyCd", "officeCd", "startOpenDate", "endOpenDate"})
	public DailyRegistCountDto selectOpenDateRange(Integer companyCd, Integer officeCd, String startOpenDate, String endOpenDate);

	/**
	 * @param dailyRegistCountDto
	 * @return
	 */
	public int insert(DailyRegistCountDto dailyRegistCountDto);

	/**
	 * 昨日の集計結果をインサートする
	 * @param userId
	 * @return
	 */
	@Sql(	"INSERT INTO daily_regist_count( " +
				"company_cd, " +
				"office_cd," +
				"open_date, " +
				"kokyaku_regist_count_of_lm, " +
				"kokyaku_regist_sum_of_lm, " +
				"mail_regist_count, " +
				"mail_regist_summary, " +
				"reg_user, " +
				"reg_date, " +
				"upd_user, " +
				"upd_date " +
			") " +
			"SELECT " +
				"DISTINCT ON(op.company_cd, op.office_cd) " +
				"op.company_cd, " +
				"op.office_cd, " +
				"to_char(CAST(DATE_TRUNC('day', CURRENT_TIMESTAMP + '-1 days') AS DATE),'YYYYMMDD') AS open_date, " +
				"COALESCE(lm.kokyaku_regist_count_of_lm,0) AS kokyaku_regist_count_of_lm, " +
				"COALESCE(lm.kokyaku_regist_sum_of_lm,0) AS kokyaku_regist_sum_of_lm, " +
				"COALESCE(em.mail_regist_summary,0) - COALESCE(last_mail_regist_summary.mail_regist_summary,0) AS mail_regist_count, " +
				"COALESCE(em.mail_regist_summary,0) AS mail_regist_summary, " +
				"/*userId*/ AS reg_user, " +
				"CURRENT_TIMESTAMP AS reg_date, " +
				"/*userId*/ AS upd_user, " +
				"CURRENT_TIMESTAMP AS upd_date " +
			"FROM " +
				"office_of_period op " +
			"LEFT JOIN ( " +
				"SELECT " +
					"company_cd, " +
					"kya_my_tenpo AS office_cd, " +
					"COUNT(NULLIF(CAST(DATE_TRUNC('day', lm_regist_date) AS DATE) = CAST(DATE_TRUNC('day', CURRENT_TIMESTAMP + '-1 days') AS DATE), false)) AS kokyaku_regist_count_of_lm, " +
					"COUNT(1) AS kokyaku_regist_sum_of_lm " +
				"FROM " +
					"kokyaku " +
				"WHERE " +
					//"AND reg_kbn = '" + HmConst.REG_KBN_LMPC + "' " +
					//#1917 PCだけでなく全登録数を出す
					"kya_pass is not null " +
				"GROUP BY " +
					"company_cd, kya_my_tenpo " +
			") lm " +
			"ON " +
				"lm.company_cd = op.company_cd " +
				"AND lm.office_cd = op.office_cd " +
			"LEFT JOIN ( " +
				"SELECT " +
					"ko.company_cd, " +
					"kom.office_cd, " +
					"COALESCE(COUNT(*), 0) AS mail_regist_summary " +
				"FROM " +
					"kokyaku ko " +
				"INNER JOIN " +
					"kokyaku_office_mapping kom " +
				"ON " +
					"ko.company_cd = kom.company_cd " +
					"AND ko.kokyaku_cd = kom.kokyaku_cd " +
				"WHERE " +
					"ko.kya_mail_address IS NOT NULL " +
				"GROUP BY " +
					"ko.company_cd,kom.office_cd " +
			") em " +
			"ON " +
				"em.company_cd = op.company_cd " +
				"AND em.office_cd = op.office_cd " +
			"LEFT JOIN ( " +
				"SELECT " +
					"DISTINCT ON(company_cd, office_cd) company_cd, office_cd, mail_regist_summary " +
				"FROM " +
					"daily_regist_count " +
				"ORDER BY " +
					"company_cd ASC, office_cd ASC, open_date DESC " +
			") last_mail_regist_summary " +
			"ON " +
				"op.company_cd = last_mail_regist_summary.company_cd " +
				"AND op.office_cd = last_mail_regist_summary.office_cd " +
			"WHERE " +
				"op.op_start_date <= CAST(DATE_TRUNC('day', CURRENT_TIMESTAMP + '-1 days') AS DATE) " +
				"AND op.op_end_date >= CAST(DATE_TRUNC('day', CURRENT_TIMESTAMP + '-1 days') AS DATE) ;")
	@Arguments({ "userId" })
	public int insertYesterday(String userId);

	/**
	 * @param dailyRegistCountDto
	 * @return
	 */
	public int update(DailyRegistCountDto dailyRegistCountDto);

	/**
	 * @param dailyRegistCountDto
	 * @return
	 */
	public int delete(DailyRegistCountDto dailyRegistCountDto);

}
