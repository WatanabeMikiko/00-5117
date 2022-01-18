package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.HaUserAttendanceByDayDto;

/**
 * 販促ユーザ勤怠管理日別DAO
 * @author kakuta
 *
 */
@S2Dao(bean=HaUserAttendanceByDayDto.class)
public interface HaUserAttendanceByDayDao {

	public HaUserAttendanceByDayDto[] selectAll();

	/**
	 * select attendance by day by id
	 * @param companyCd
	 * @param haUserId
	 * @param targetYearMonth
	 * @param targetDay
	 * @return
	 */
	@Arguments({ "company_cd", "ha_user_id", "target_year_month", "target_day" })
	public HaUserAttendanceByDayDto selectById(Integer companyCd, String haUserId, String targetYearMonth,
			String targetDay);

	/**
	 * insert into attendance by day
	 * @param HaUserAttendanceByDayDto
	 * @return
	 */
	public int insert(HaUserAttendanceByDayDto HaUserAttendanceByDayDto);

	/**
	 * update attendance by day
	 * @param HaUserAttendanceByDayDto
	 * @return
	 */
	public int update(HaUserAttendanceByDayDto HaUserAttendanceByDayDto);

	/**
	 *  delete attendance by day
	 * @param haUserAttendanceByDayDto
	 * @return
	 */
	public int delete(HaUserAttendanceByDayDto haUserAttendanceByDayDto);

	/**
	 * get attendance bay target year and month
	 * @param companyCd
	 * @param haUserId
	 * @param targetYearMonth
	 * @return
	 */
	@Sql(
			"SELECT * FROM ha_user_attendance_by_day WHERE company_cd = /*companyCd*/" +
			"AND ha_user_id = /*haUserId*/ AND target_year_month = /*targetYearMonth*/ "

			)
	@Arguments({ "companyCd", "haUserId", "targetYearMonth" })
	public List<HaUserAttendanceByDayDto> selectTargetYearAndMonth(Integer companyCd,String haUserId,
			String targetYearMonth);

	@Sql("SELECT " +
				"to_timestamp(day.open_date,'YYYY-MM-DD') AS openDate, " +
				"day.week_cd AS weekCd, " +
				"day.week_text AS weekText, " +
				"haad.* " +
				",hua.overtime_work_edit_flg " +
			"FROM ( " +
				"SELECT " +
					"to_char(to_date(/*date*/, 'YYYY-MM-DD') + (cast('1 days' AS INTERVAL) * days_count),'YYYY-MM-DD') AS open_date, " +
					"EXTRACT(DOW FROM to_date(/*date*/, 'YYYY-MM-DD') + (cast('1 days' AS INTERVAL) * days_count)) + 1 AS week_cd," +
					"(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM to_date(/*date*/, 'YYYY-MM-DD') + (cast('1 days' AS INTERVAL) * days_count)) + 1 ] AS week_text," +
					"To_char(To_date(/*date*/, 'YYYY-MM-DD') + (Cast('1 days' AS INTERVAL) * days_count),'DD') as tarDate," +
					"To_char(To_date(/*date*/, 'YYYY-MM-DD')        ,'YYYYMM') AS yearMonth " +
				"FROM " +
					"days " +
				"WHERE " +
					"days_count < " +
						"case date_part('month', to_date(/*date*/, 'YYYY-MM-DD')) " +
							"when 1 then 31 " +
							"when 2 then " +
								"case date_part('doy', to_date(to_char(to_date(/*date*/, 'YYYY-MM-DD'), 'yyyy-12-31'), 'yyyy-mm-dd')) " +
									"when 365 then 28 " +
									"else 29 " +
								"end " +
							"when 3 then 31 " +
							"when 4 then 30 " +
							"when 5 then 31 " +
							"when 6 then 30 " +
							"when 7 then 31 " +
							"when 8 then 31 " +
							"when 9 then 30 " +
							"when 10 then 31 " +
							"when 11 then 30 " +
							"when 12 then 31 " +
						"end " +
			") AS day " +
			"LEFT JOIN " +
				"ha_user_attendance_by_day haad " +
			"ON " +
				"haad.company_cd = /*companyCd*/ " +
				"AND haad.ha_user_id = /*haUserId*/ " +
				"AND haad.target_year_month = day.yearMonth " +
				"AND haad.target_day = day.tarDate " +
			"LEFT JOIN " +
				"ha_user_attendance hua " +
			"ON " +
				"hua.company_cd = /*companyCd*/ " +
				"AND hua.ha_user_id = /*haUserId*/ " +
				"AND TO_CHAR(work_day, 'YYYYMM') = day.yearMonth " +
				"AND TO_CHAR(work_day, 'DD') = day.tarDate " +
			"ORDER BY " +
				"day.open_date ASC "
			)
	@Arguments( { "companyCd", "haUserId", "date"})
	public List<HaUserAttendanceByDayDto> selectDailyAttendance( Integer companyCd, String haUserId, Timestamp date );
}
