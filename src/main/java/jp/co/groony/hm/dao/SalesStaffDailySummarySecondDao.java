/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesStaffDailySummarySecondDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 日別担当別売上集計2 Dao
 * @author a.satou
 *
 */
@S2Dao(bean=SalesStaffDailySummarySecondDto.class)
public interface SalesStaffDailySummarySecondDao {

	/**
	 * @return
	 */
	public SalesStaffDailySummarySecondDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param haUserId
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "open_date", "ha_user_id" })
	public SalesStaffDailySummarySecondDto selectById(Integer companyCd, Integer officeCd, String openDate,
			String haUserId);

	/**
	 * 会社コード、オフィスコード、営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_staff_daily_summary_second " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByCompanyCdOfficeCdOpenDate(Integer companyCd, Integer officeCd, String openDate);

	/**
	 * 治療時間 取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param endDate
	 * @return
	 */
	@Sql(
		"SELECT DISTINCT " +
			"ssdms.ha_user_id " +
			", ssdms.open_date " +
			", ssdms.treatment_time " +
		"FROM sales_staff_daily_summary_second ssdms " +
		"INNER JOIN sales sal " +
			"ON sal.company_cd = ssdms.company_cd and sal.office_cd = ssdms.office_cd " +
		"WHERE " +
			"ssdms.company_cd = /*companyCd*/ " +
			"AND ssdms.office_cd = /*officeCd*/ " +
			"AND ssdms.open_date BETWEEN /*startDate*/ and /*endDate*/ " +
		"ORDER BY  ssdms.ha_user_id "
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public List<SalesStaffDailySummarySecondDto> selectSalesStaffDailySummarySecondList(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 担当別 リピート率（院）取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param endDate
	 * @return
	 */
	@Sql(
			"SELECT " +
					"ssdms.company_cd " +
					", ssdms.office_cd " +
					", ssdms.open_date " +
					", ssdms.ha_user_id " +
					", ssdms.visitor_count_unique " +
					", ssdms.visitor_count_new_disease " +
					", ssdms.visitor_count_repeated_again " +
					", ssdms.visitor_count_new_disease_course_tickets " +
					", ssdms.visitor_count_new_disease_course_tickets_max" +
					", ssdms.second_count_new_disease " +
					", ssdms.second_count_repeated_again " +
					", ssdms.visitor_count_male " +
					", ssdms.visitor_count_female " +
					", ssdms.treatment_time " +
					"FROM sales_staff_daily_summary_second ssdms " +
				"WHERE " +
					"ssdms.company_cd = /*companyCd*/ " +
					"AND ssdms.office_cd = /*officeCd*/ " +
					"AND ssdms.open_date BETWEEN /*startDate*/ and /*endDate*/ " +
					"ORDER BY ssdms.open_date, ssdms.ha_user_id "
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public List<SalesStaffDailySummarySecondDto> selectSalesStaffDailySummarySecondCount(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 担当別 男女比率 取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param endDate
	 * @return
	 */
	@Sql(
		"SELECT " +
				"a.ha_user_id " +
				",a.open_date " +
				", CASE WHEN visitor_count_unique = 0 THEN 0 " +
				"    ELSE COALESCE(visitor_count_unique, 0) END AS visitorCountUnique " +
				", CASE WHEN a.visitor_count_male = 0 THEN 0 " +
					"ELSE COALESCE(a.visitor_count_male, 0) END AS visitorCountMale " +
				", CASE WHEN a.visitor_count_female = 0 THEN 0 " +
					"ELSE COALESCE(a.visitor_count_female, 0) END AS visitorCountFemale " +
			"FROM ( " +
					"SELECT DISTINCT " +
						"ssdms.company_cd " +
						", ssdms.office_cd " +
						", ssdms.open_date " +
						", ssdms.ha_user_id " +
						", ssdms.visitor_count_unique " +
						", ssdms.visitor_count_new_disease " +
						", ssdms.visitor_count_repeated_again " +
						", ssdms.visitor_count_new_disease_course_tickets " +
						", ssdms.visitor_count_new_disease_course_tickets_max" +
						", ssdms.second_count_new_disease " +
						", ssdms.second_count_repeated_again " +
						", ssdms.visitor_count_male " +
						", ssdms.visitor_count_female " +
						", ssdms.treatment_time " +
						"FROM sales_staff_daily_summary_second ssdms " +
					"WHERE " +
						"ssdms.company_cd = /*companyCd*/ " +
						"AND ssdms.office_cd = /*officeCd*/ " +
						"AND ssdms.open_date BETWEEN /*startDate*/ and /*endDate*/ " +
					"ORDER BY ssdms.ha_user_id " +
				") a "
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public List<SalesStaffDailySummarySecondDto> selectSalesStaffDailySummarySecond(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 担当別 院内回数券ＭＡＸ購入率 取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param endDate
	 * @return
	 */
	@Sql(
			  " SELECT company_cd"
			+       ", office_cd"
			+       ", open_date"
			+       ", ha_user_id"
			+       ", visitor_count_new_disease"
			+       ", visitor_count_new_disease_course_tickets_max"
			+   " FROM sales_staff_daily_summary_second"
			+  " WHERE company_cd = /*companyCd*/"
			+    " AND office_cd = /*officeCd*/"
			+    " AND open_date BETWEEN /*startDate*/ AND /*endDate*/"
			+  " ORDER BY "
			+        " open_date"
			+       ", ha_user_id"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public List<SalesStaffDailySummarySecondDto> selectVisitorCountNewDiseaseCourseTicketsMax(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 担当者 取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM hansoku_user hu " +
			"WHERE company_cd =  /*companyCd*/ " +
				"AND treatment_available_flg = true " +
				"AND EXISTS ( " +
					"SELECT 1 FROM tenpo_group_mapping tgm " +
					"WHERE tgm.company_cd = hu.company_cd " +
						"AND tgm.tenpo_group_no = hu.tenpo_group_no " +
						"AND tgm.office_cd = /*officeCd*/ ) " +
			"ORDER BY hu.ha_user_id"
		)
	@Arguments({"companyCd", "officeCd"})
	public List<SalesStaffDailySummarySecondDto> selectSalesStaff(Integer companyCd, Integer officeCd);

	/**
	 * @param salesStaffDailySummarySecondDto
	 * @return
	 */
	public int insert(SalesStaffDailySummarySecondDto salesStaffDailySummarySecondDto);

	/**
	 * @param salesStaffDailySummarySecondDto
	 * @return
	 */
	public int update(SalesStaffDailySummarySecondDto salesStaffDailySummarySecondDto);

	/**
	 * リピート客数の更新
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param secondCountNewDisease
	 * @param secondCountRepeatedAgain
	 * @return
	 */
	@Sql(
			  " UPDATE sales_staff_daily_summary_second"
			+    " SET second_count_new_disease = /*secondCountNewDisease*/"
			+       ", second_count_repeated_again = /*secondCountRepeatedAgain*/"
			+       ", upd_user = 'bSysUser'"
			+       ", upd_date = current_timestamp"
			+  " WHERE company_cd = /*companyCd*/"
			+    " AND office_cd = /*officeCd*/"
			+    " AND open_date = /*openDate*/"
			+    " AND ha_user_id = /*haUserId*/"
		)
	@Arguments({"companyCd", "officeCd", "openDate", "haUserId", "secondCountNewDisease", "secondCountRepeatedAgain"})
	public int updateRepeaterCount(Integer companyCd, Integer officeCd, String openDate, String haUserId, Long secondCountNewDisease, Long secondCountRepeatedAgain);

	/**
	 * @param salesStaffDailySummarySecondDto
	 * @return
	 */
	public int delete(SalesStaffDailySummarySecondDto salesStaffDailySummarySecondDto);
}
