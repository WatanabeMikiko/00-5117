package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.HaUserAttendanceAggregateDto;

/**
 * 販促ユーザ勤怠管理集計DAO
 * @author kakuta
 *
 */
@S2Dao(bean=HaUserAttendanceAggregateDto.class)
public interface HaUserAttendanceAggregateDao {

	/**
	 * get all users attendance aggregate
	 * @return
	 */
	public HaUserAttendanceAggregateDto[] selectAll();

	/**
	 * get user attendance aggregate by id
	 * @param companyCd
	 * @param haUserId
	 * @param targetYearMonth
	 * @return
	 */
	@Sql("SELECT * FROM ha_user_attendance_aggregate WHERE company_cd = /*company_cd*/ AND ha_user_id = /*ha_user_id*/ AND target_year_month = /*target_year_month*/")
	@Arguments({ "company_cd", "ha_user_id", "target_year_month" })
	public HaUserAttendanceAggregateDto selectById(Integer companyCd, String haUserId, String targetYearMonth);

	/**
	 * insert into user attendance aggregate
	 * @param HaUserAttendanceAggregateDto
	 * @return
	 */
	public int insert(HaUserAttendanceAggregateDto HaUserAttendanceAggregateDto);

	/**
	 * update user attendance aggregate
	 * @param HaUserAttendanceAggregateDto
	 * @return
	 */
	public int update(HaUserAttendanceAggregateDto HaUserAttendanceAggregateDto);

	/**
	 * delete user attendance aggregate
	 * @param HaUserAttendanceAggregateDto
	 * @return
	 */
	public int delete(HaUserAttendanceAggregateDto HaUserAttendanceAggregateDto);


	/**
	 *
	 * @param companyCd
	 * @param targetMonthYear
	 * @return
	 */
	@Sql("SELECT huag.deemed_overtime_hours,huag.deemed_overtime_minutes," +
			"huag.attendance_days," +
			"huag.work_time_hours," +
			"huag.work_time_minutes," +
			"huag.monthly_deemed_actual_work_hours," +
			"huag.monthly_deemed_actual_work_minutes," +
			"huag.actual_work_without_deemed_monthly_hours," +
			"huag.actual_work_without_deemed_monthly_minutes," +
			"huag.overwork_time_hours," +
			"huag.overwork_time_minutes," +
			"huag.custom_deemed_overtime_hours," +
			"huag.custom_deemed_overtime_minutes," +
			"huag.no_overtime_without_month_hours," +
			"huag.no_overtime_without_month_minutes," +
			"huag.other_time_hours," +
			"huag.other_time_minutes," +

			"hnsk1.ha_user_name,hnsk1.ha_user_sex,hnsk1.ha_user_id   " +
			"FROM " +
			"   hansoku_user_of_period AS hnsk1 " +
			"INNER JOIN " +
			"( " +
			"    SELECT  " +
			"       company_cd , " +
			"       ha_user_id , " +
			"       MAX (op_start_date) AS op_start_date " +
			"    FROM " +
			"       hansoku_user_of_period hhsk " +
			"    WHERE " +
			"           (( " +
			"               op_start_date <= /*startDate*/" +
			"           AND op_end_date >= /*startDate*/ " +
			"           ) " +
			"       OR  ( " +
			"               op_start_date <= /*endDate*/" +
			"           AND op_end_date >= /*endDate*/" +
			"           )) " +
			"/*IF tenpoGroupNo != null*/AND tenpo_group_no = /*tenpoGroupNo*//*END*/ " +
			"    GROUP BY " +
			"       company_cd , " +
			"       ha_user_id " +
			"    HAVING  " +
			"       company_cd=/*companyCd*/ " +
			")  AS hnsk2 " +
			"ON  " +
			"    hnsk1.company_cd = hnsk2.company_cd " +
			"AND hnsk1.ha_user_id = hnsk2.ha_user_id " +
			"AND hnsk1.op_start_date = hnsk2.op_start_date " +
			"LEFT JOIN ( " +
			"    SELECT * " +
			"    FROM  " +
			"        ha_user_attendance_aggregate " +
			"    WHERE " +
			"           company_cd = /*companyCd*/ " +
			"        AND target_year_month=/*targetMonthYear*/ " +
			"  ) as huag " +
			"ON  " +
			"     huag.company_cd = hnsk1.company_cd " +
			"AND  huag.ha_user_id = hnsk1.ha_user_id " +

			"LEFT JOIN ha_user_all_dsp_order hua " +
			"ON hua.company_cd = hnsk1.company_cd " +
			"AND hua.ha_user_id = hnsk1.ha_user_id " +

			"ORDER BY hua.dsp_order, hnsk1.ha_user_name " +


			"/*IF dispCntFrom != null*/ OFFSET /*dispCntFrom*/0 /*END*/" +
			"/*IF dispCnt != null*/ LIMIT /*dispCnt*/10 /*END*/")

	@Arguments({"companyCd","targetMonthYear","tenpoGroupNo","startDate","endDate","dispCntFrom","dispCnt"})
	public List<HaUserAttendanceAggregateDto> selectAggregateOfAllUsers(Integer companyCd,String targetMonthYear,Integer tenpoGroupNo,
			Timestamp startDate, Timestamp endDate,Integer dispCntFrom, Integer dispCnt );

	/**
	 * 件数取得
	 * @param companyCd
	 * @param timestampToStr
	 * @return
	 */
	@Sql("SELECT COUNT(1) FROM ha_user_attendance_aggregate WHERE company_cd = /*companyCd*/ AND target_year_month = /*targetMonthYear*/")
	@Arguments({"companyCd", "targetMonthYear"})
	public int selectCount(Integer companyCd, String targetMonthYear);

}
