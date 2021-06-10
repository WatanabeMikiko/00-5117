/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Date;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.FirstVisitOpenDateDto;

/**
 * 初回来店営業日DAO
 * @author kakuta
 */
@S2Dao(bean=FirstVisitOpenDateDto.class)
public interface FirstVisitOpenDateDao {

	/**
	 * @author kakuta
	 *
	 * @return
	 */
	public FirstVisitOpenDateDto[] selectAll();

	/**
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Arguments({ "company_cd", "kaiin_no" })
	public FirstVisitOpenDateDto selectById(Integer companyCd, String kaiinNo);

	/**
	 * @author kakuta
	 *
	 * @param firstVisitOpenDateDto
	 * @return
	 */
	public int insert(FirstVisitOpenDateDto firstVisitOpenDateDto);

//	/**
//	 * 初回来店営業日登録
//	 * @author kakuta
//	 *
//	 * @param firstVisitOpenDateDto
//	 * @return
//	 */
//	@Sql(
//		  "INSERT INTO first_visit_open_date(company_cd, office_cd, kaiin_no, fv_open_date, reg_user, reg_date, upd_user, upd_date) "
//		+ "SELECT s1.company_cd, s1.office_cd, s1.sal_kaiin_no, MIN(s1.sal_open_date) AS open_date, 'system', current_timestamp , 'system', current_timestamp "
//		+   "FROM hmma02103_stask_sales_temp s1 "
//		+  "WHERE s1.company_cd = /*companyCd*/ "
//		+ "/*IF officeCd != null*/ and s1.office_cd = /*officeCd*/ /*END*/ "
//		+    "AND s1.sal_open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ "
//		+    "AND NOT EXISTS ( "
//		+                    "SELECT 1 "
//		+                      "FROM first_visit_open_date fvod "
//		+                     "WHERE fvod.company_cd = /*companyCd*/ "
//		+                       "AND s1.company_cd = fvod.company_cd "
//		+                       "AND s1.office_cd = fvod.office_cd "
//		+                       "AND s1.sal_kaiin_no = fvod.kaiin_no ) "
//		+ "AND s1.sal_kaiin_no IS NOT NULL "
//		+  "GROUP BY s1.company_cd, s1.office_cd, s1.sal_kaiin_no "
//		)
//	@Arguments({"companyCd", "officeCd", "startOpenDate", "endOpenDate"})
//	public int insertOpenDateRange(Integer companyCd, Integer officeCd, Date startOpenDate, Date endOpenDate);

	/**
	 * 返品データが初回売上営業日の取得SQL
	 */
	final public String FIRST_SALES_IS_RETURN =
		"SELECT t1.company_cd, t1.office_cd, t1.kaiin_no, t1.fv_open_date FROM(" +
			"SELECT s.company_cd, s.office_cd, s.sal_kaiin_no AS kaiin_no, min(s.sal_open_date) AS fv_open_date " +
			"FROM sales s " +
			"JOIN(" +
				"SELECT s.* " +
				"FROM sales s " +
				"WHERE s.company_cd = /*companyCd*/ " +
				"AND s.sal_open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
				"AND (s.office_cd != 0 AND s.office_cd IS NOT NULL) " +
				"AND s.sal_returned_resheet_no != 0 " +
			")rs ON  rs.company_cd = s.company_cd " +
				"AND rs.sal_returned_office_cd = s.office_cd " +
				"AND rs.sal_returned_term_id = s.sal_term_id " +
				"AND rs.sal_returned_resheet_no = s.sales_no " +
			"JOIN first_visit_open_date f " +
				"ON s.company_cd = f.company_cd " +
				"AND s.sal_kaiin_no = f.kaiin_no " +
				"AND s.sal_open_date = f.fv_open_date " +
			"GROUP BY s.company_cd, s.office_cd, s.sal_kaiin_no"+
		")t1 ";

	/**
	 * 初回来店営業日＝返品抹消（返品後、該当来店が消滅した場合）
	 *
	 * @author m.utaka
	 *
	 * @param companyCd
	 *            会社コード
	 * @param startOpenDate
	 *            対象営業日（開始）
	 * @param endOpenDate
	 *            対象営業日（終了）
	 * @return
	 */
//	@Sql(
//		"DELETE FROM first_visit_open_date t4 USING(" +
//			FIRST_SALES_IS_RETURN +
//		")t3 " +
//		"WHERE t3.company_cd = t4.company_cd " +
//		"AND t3.office_cd = t4.office_cd " +
//		"AND t3.kaiin_no = t4.kaiin_no ")
//	@Arguments({"companyCd", "startOpenDate", "endOpenDate"})
//	public int deleteOpenDateReturned(Integer companyCd, Date startOpenDate, Date endOpenDate);

	/**
	 * 返品データを除いた初回売上営業日の取得SQL
	 */
	final public String FIRST_SALES_NO_RETURN =
		"SELECT t1.company_cd, t1.office_cd, t1.kaiin_no, t1.fv_open_date FROM(" +
			"SELECT company_cd, office_cd, sal_kaiin_no AS kaiin_no, min(sal_open_date) AS fv_open_date " +
			"FROM hmma02103_stask_sales_temp s " +
			"WHERE s.company_cd = /*companyCd*/ " +
			"/*IF officeCd != null*/ and s.office_cd = /*officeCd*/ /*END*/ " +
			"AND s.sal_open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
			"AND s.sal_returned_resheet_no = 0 " +
			"AND NOT EXISTS(" +
				"SELECT * FROM sales sal " +
				"WHERE s.company_cd = sal.company_cd " +
				"AND s.office_cd = sal.sal_returned_office_cd " +
				"AND s.sal_term_id = sal.sal_returned_term_id " +
				"AND s.sales_no = sal.sal_returned_resheet_no " +
				"AND s.sal_kaiin_no = sal.sal_kaiin_no" +
			") " +
			"GROUP BY company_cd, office_cd, sal_kaiin_no " +
		")t1 ";

//	/**
//	 * 初回来店営業日抹消（返品後、該当来店が消滅した場合）
//	 *
//	 * @author m.utaka
//	 *
//	 * @param companyCd
//	 *            会社コード
//	 * @param startOpenDate
//	 *            対象営業日（開始）
//	 * @param endOpenDate
//	 *            対象営業日（終了）
//	 * @return
//	 */
//	@Sql(
//		"DELETE FROM first_visit_open_date t4 USING(" +
//			"SELECT t2.company_cd, t2.office_cd, t2.kaiin_no " +
//			"FROM first_visit_open_date t2 LEFT JOIN(" +
//				FIRST_SALES_NO_RETURN +
//			")t1 " +
//			"USING(company_cd, office_cd, kaiin_no) " +
//			"WHERE t2.company_cd = /*companyCd*/ " +
//			"AND t2.fv_open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
//			"AND t1.fv_open_date IS NULL" +
//		")t3 " +
//		"WHERE t3.company_cd = t4.company_cd " +
//		"AND t3.office_cd = t4.office_cd " +
//		"AND t3.kaiin_no = t4.kaiin_no ")
//	@Arguments({"companyCd", "officeCd", "startOpenDate", "endOpenDate"})
//	public int deleteOpenDateRange(Integer companyCd, Integer officeCd, Date startOpenDate, Date endOpenDate);

//	/**
//	 * 初回来店営業日更新（現在の初回来店より古い営業日が後からきた場合）
//	 *
//	 * @author m.utaka
//	 *
//	 * @param companyCd
//	 *            会社コード
//	 * @param startOpenDate
//	 *            対象営業日（開始）
//	 * @param endOpenDate
//	 *            対象営業日（終了）
//	 * @return
//	 */
//	@Sql(
//		"UPDATE first_visit_open_date fvd " +
//		"SET fv_open_date = t3.fv_open_date, upd_user = 'system', upd_date = current_timestamp FROM(" +
//			FIRST_SALES_NO_RETURN +
//			"LEFT JOIN first_visit_open_date t2 USING(company_cd, office_cd, kaiin_no) " +
//			"WHERE t1.fv_open_date < t2.fv_open_date " +
//		")t3 " +
//		"WHERE fvd.company_cd = t3.company_cd " +
//		"AND fvd.office_cd = t3.office_cd " +
//		"AND fvd.kaiin_no = t3.kaiin_no ")
//	@Arguments({"companyCd", "officeCd", "startOpenDate", "endOpenDate"})
//	public int updateOpenDateRange(Integer companyCd, Integer officeCd, Date startOpenDate, Date endOpenDate);

	/**
	 * @author kakuta
	 *
	 * @param firstVisitOpenDateDto
	 * @return
	 */
	public int update(FirstVisitOpenDateDto firstVisitOpenDateDto);

	/**
	 * @author kakuta
	 *
	 * @param firstVisitOpenDateDto
	 * @return
	 */
	public int delete(FirstVisitOpenDateDto firstVisitOpenDateDto);

	/**
	 * 期間売上テンポラリ作成 (temp_sal_between)
	 *
	 * @param companyCd
	 *            会社コード
	 * @param startDate
	 *            開始日
	 * @param endDate
	 *            終了日
	 */
	@Sql(	"CREATE TEMPORARY TABLE " +
				"temp_sal_between AS " +
			"SELECT " +
				"* " +
			"FROM " +
				"sales " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ ")
	@Arguments({ "companyCd", "startDate", "endDate" })
	public void createSalBetweenTemp(Integer companyCd, Date startDate, Date endDate);

	/**
	 * 期間売上テンポラリ主キー作成 (temp_sal_between)
	 *
	 */
	@Sql(	"ALTER TABLE temp_sal_between " +
			"ADD CONSTRAINT temp_sal_between_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sal_term_id, sales_no) ")
	public void createSalBetweenTempPkey();

	/**
	 * 期間売上テンポラリインデックス作成 (temp_sal_between)
	 *
	 */
	@Sql(	"CREATE INDEX temp_sal_between_idx " +
			"ON temp_sal_between USING btree ( " +
			"  company_cd, sal_returned_office_cd, sal_returned_term_id, sal_returned_resheet_no" +
			") " )
	public void createSalBetweenTempIndex();

	/**
	 * 期間売上テンポラリ削除 (temp_sal_between)
	 *
	 */
	@Sql("DROP TABLE temp_sal_between ")
	public void deleteSalBetweenTemp();

	/**
	 * 返品データを除いた初回売上営業日の取得SQL（中間テーブル対応）
	 */
	final public String FIRST_SALES_NO_RETURN_TEMP =
		"SELECT t1.company_cd, t1.office_cd, t1.kaiin_no, t1.fv_open_date FROM(" +
			"SELECT company_cd, office_cd, sal_kaiin_no AS kaiin_no, min(sal_open_date) AS fv_open_date " +
			"FROM temp_sal_between s " +
			"WHERE s.company_cd = /*companyCd*/ " +
			"AND s.sal_open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
			"AND s.sal_returned_resheet_no = 0 " +
			"AND NOT EXISTS(" +
				"SELECT * FROM sales sal " +
				"WHERE s.company_cd = sal.company_cd " +
				"AND s.office_cd = sal.sal_returned_office_cd " +
				"AND s.sal_term_id = sal.sal_returned_term_id " +
				"AND s.sales_no = sal.sal_returned_resheet_no " +
				"AND s.sal_kaiin_no = sal.sal_kaiin_no" +
			") " +
			"GROUP BY company_cd, office_cd, sal_kaiin_no " +
		")t1 ";

	/**
	 * 初回来店営業日登録（中間テーブル対応）
	 *
	 * @param companyCd
	 *            会社コード
	 * @param startOpenDate
	 *            対象営業日（開始）
	 * @param endOpenDate
	 *            対象営業日（終了）
	 * @return
	 */
	@Sql(
		"INSERT INTO first_visit_open_date(company_cd, office_cd, kaiin_no, fv_open_date, reg_user, reg_date, upd_user, upd_date) " +
		"SELECT s1.company_cd, s1.office_cd, s1.sal_kaiin_no, MIN(s1.sal_open_date) AS open_date, 'system', current_timestamp , 'system', current_timestamp " +
		"FROM temp_sal_between s1 " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND EXISTS ( " +
			"SELECT * FROM ( " +
				"SELECT * FROM ( " +
					"SELECT DISTINCT s.company_cd, s.office_cd, s.sal_kaiin_no " +
					"FROM sales s " +
					"WHERE s.company_cd = /*companyCd*/ " +
					"AND s.sal_open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ ) s " +
				"WHERE NOT EXISTS ( " +
					"SELECT fvod.company_cd, fvod.kaiin_no " +
					"FROM first_visit_open_date fvod " +
					"WHERE fvod.company_cd = /*companyCd*/ " +
					"AND s.company_cd = fvod.company_cd " +
					"AND s.office_cd = fvod.office_cd " +
					"AND s.sal_kaiin_no = fvod.kaiin_no ) " +
			") s2 " +
			"WHERE s1.company_cd = s2.company_cd " +
			"AND s1.office_cd = s2.office_cd " +
			"AND s1.sal_kaiin_no = s2.sal_kaiin_no ) " +
		"GROUP BY s1.company_cd, s1.office_cd, s1.sal_kaiin_no ")
	@Arguments({"companyCd", "startOpenDate", "endOpenDate"})
	public int insertOpenDateRangeTemp(Integer companyCd, Date startOpenDate, Date endOpenDate);

	/**
	 * 初回来店営業日抹消（返品後、該当来店が消滅した場合）（中間テーブル対応）
	 *
	 * @param companyCd
	 *            会社コード
	 * @param startOpenDate
	 *            対象営業日（開始）
	 * @param endOpenDate
	 *            対象営業日（終了）
	 * @return
	 */
	@Sql(
		"DELETE FROM first_visit_open_date t4 USING(" +
			"SELECT t2.company_cd, t2.office_cd, t2.kaiin_no " +
			"FROM first_visit_open_date t2 LEFT JOIN(" +
				FIRST_SALES_NO_RETURN_TEMP +
			")t1 " +
			"USING(company_cd, office_cd, kaiin_no) " +
			"WHERE t2.company_cd = /*companyCd*/ " +
			"AND t2.fv_open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
			"AND t1.fv_open_date IS NULL" +
		")t3 " +
		"WHERE t3.company_cd = t4.company_cd " +
		"AND t3.office_cd = t4.office_cd " +
		"AND t3.kaiin_no = t4.kaiin_no ")
	@Arguments({"companyCd", "startOpenDate", "endOpenDate"})
	public int deleteOpenDateRangeTemp(Integer companyCd, Date startOpenDate, Date endOpenDate);

	/**
	 * 初回来店営業日更新（現在の初回来店より古い営業日が後からきた場合）（中間テーブル対応）
	 *
	 * @param companyCd
	 *            会社コード
	 * @param startOpenDate
	 *            対象営業日（開始）
	 * @param endOpenDate
	 *            対象営業日（終了）
	 * @return
	 */
	@Sql(
		"UPDATE first_visit_open_date fvd " +
		"SET fv_open_date = t3.fv_open_date, upd_user = 'system', upd_date = current_timestamp FROM(" +
			FIRST_SALES_NO_RETURN_TEMP +
			"LEFT JOIN first_visit_open_date t2 USING(company_cd, office_cd, kaiin_no) " +
			"WHERE t1.fv_open_date < t2.fv_open_date " +
		")t3 " +
		"WHERE fvd.company_cd = t3.company_cd " +
		"AND fvd.office_cd = t3.office_cd " +
		"AND fvd.kaiin_no = t3.kaiin_no ")
	@Arguments({"companyCd", "startOpenDate", "endOpenDate"})
	public int updateOpenDateRangeTemp(Integer companyCd, Date startOpenDate, Date endOpenDate);


	/**
	 * 顧客単位の初回来店営業日更新（現在の初回来店より古い営業日が後からきた場合）
	 * @param companyCd
	 * @param officeCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(
		"UPDATE first_visit_open_date fvd " +
		"SET fv_open_date = t3.fv_open_date, upd_user = 'system', upd_date = current_timestamp FROM(" +
			"SELECT t1.company_cd, t1.office_cd, t1.kaiin_no, t1.fv_open_date FROM(" +
				"SELECT company_cd, office_cd, sal_kaiin_no AS kaiin_no, min(sal_open_date) AS fv_open_date " +
				"FROM sales s " +
				"WHERE s.company_cd = /*companyCd*/ " +
				"and s.office_cd = /*officeCd*/ " +
				"and s.sal_kaiin_no = /*kaiinNo*/ " +
				"AND s.sal_returned_resheet_no = 0 " +
				"AND NOT EXISTS(" +
					"SELECT * FROM sales sal " +
					"WHERE s.company_cd = sal.company_cd " +
					"AND s.office_cd = sal.sal_returned_office_cd " +
					"AND s.sal_term_id = sal.sal_returned_term_id " +
					"AND s.sales_no = sal.sal_returned_resheet_no " +
					"AND s.sal_kaiin_no = sal.sal_kaiin_no" +
				") " +
				"GROUP BY company_cd, office_cd, sal_kaiin_no " +
			")t1 " +
			"LEFT JOIN first_visit_open_date t2 USING(company_cd, office_cd, kaiin_no) " +
			"WHERE t1.fv_open_date < t2.fv_open_date " +
		")t3 " +
		"WHERE fvd.company_cd = t3.company_cd " +
		"AND fvd.office_cd = t3.office_cd " +
		"AND fvd.kaiin_no = t3.kaiin_no ")
	@Arguments({"companyCd","officeCd","kaiinNo"})
	public int updateOpenDateKaiinNo(Integer companyCd,Integer officeCd, String kaiinNo);

	/**
	 * 初回来店営業日の取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(
		"SELECT * " +
		"FROM first_visit_open_date " +
		"WHERE company_cd = /*companyCd*/ " +
		"and kaiin_no = /*kaiinNo*/ ")
	@Arguments({ "company_cd", "kaiin_no" })
	public List<FirstVisitOpenDateDto> selectByKaiinNo(Integer companyCd, String kaiinNo);


	/**
	 * 顧客単位の初回来店営業日登録
	 * @param companyCd
	 * @param officeCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(
		"INSERT INTO first_visit_open_date(company_cd, office_cd, kaiin_no, fv_open_date, reg_user, reg_date, upd_user, upd_date) " +
		"SELECT s1.company_cd, s1.office_cd, s1.sal_kaiin_no, MIN(s1.sal_open_date) AS open_date, 'system', current_timestamp , 'system', current_timestamp " +
		"FROM sales s1 " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND sal_kaiin_no = /*kaiinNo*/ " +
		"AND EXISTS ( " +
			"SELECT * FROM ( " +
				"SELECT * FROM ( " +
					"SELECT DISTINCT s.company_cd, s.office_cd, s.sal_kaiin_no " +
					"FROM sales s " +
					"WHERE s.company_cd = /*companyCd*/ " +
					"AND s.sal_kaiin_no = /*kaiinNo*/ " +
					"AND s.sal_returned_resheet_no = 0 " +
					"AND NOT EXISTS(" +
						"SELECT * FROM sales sal " +
						"WHERE s.company_cd = sal.company_cd " +
						"AND s.office_cd = sal.sal_returned_office_cd " +
						"AND s.sal_term_id = sal.sal_returned_term_id " +
						"AND s.sales_no = sal.sal_returned_resheet_no " +
						"AND s.sal_kaiin_no = sal.sal_kaiin_no" +
					") " +
				") s " +
				"WHERE NOT EXISTS ( " +
					"SELECT fvod.company_cd, fvod.kaiin_no " +
					"FROM first_visit_open_date fvod " +
					"WHERE fvod.company_cd = /*companyCd*/ " +
					"AND s.company_cd = fvod.company_cd " +
					"AND s.office_cd = fvod.office_cd " +
					"AND s.sal_kaiin_no = fvod.kaiin_no " +
				") " +
			") s2 " +
			"WHERE s1.company_cd = s2.company_cd " +
			"AND s1.office_cd = s2.office_cd " +
			"AND s1.sal_kaiin_no = s2.sal_kaiin_no " +
		") " +
		"GROUP BY s1.company_cd, s1.office_cd, s1.sal_kaiin_no ")
	@Arguments({"companyCd","kaiinNo"})
	public int insertOpenDateKaiinNo(Integer companyCd, String kaiinNo);
}
