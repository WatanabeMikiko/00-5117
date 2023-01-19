/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HaUserAttendanceDto;

/**
 * 販促ユーザ勤怠管理DAO
 * @author m.kayahara
 *
 */
@S2Dao(bean=HaUserAttendanceDto.class)
public interface HaUserAttendanceDao {

	/**
	 * @return
	 */
	public HaUserAttendanceDto[] selectAll();

	/**
	 * @param companyCd
	 * @param haUserId
	 * @param workDay
	 * @return
	 */
	@Sql("SELECT * FROM ha_user_attendance WHERE company_cd = /*companyCd*/ AND ha_user_id = /*haUserId*/ AND work_day = /*workDay*/")
	@Arguments({ "companyCd", "haUserId", "workDay" })
	public HaUserAttendanceDto selectById(Integer companyCd, String haUserId, Timestamp workDay);


	/**
	 * @param haUserAttendanceDto
	 * @return
	 */
	public int insert(HaUserAttendanceDto haUserAttendanceDto);

	/**
	 * @param haUserAttendanceDto
	 * @return
	 */
	public int update(HaUserAttendanceDto haUserAttendanceDto);

	/**
	 * @param haUserAttendanceDto
	 * @return
	 */
	public int delete(HaUserAttendanceDto haUserAttendanceDto);


	/**
	 * 日別の勤怠
	 * @param 会社コード、販促ユーザID、集計月の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"to_timestamp(day.open_date,'YYYY-MM-DD') AS openDate, " +
				"day.week_cd AS weekCd, " +
				"day.week_text AS weekText, " +
				"haad.* " +
			"FROM ( " +
				"SELECT " +
					"to_char(to_date(/*date*/, 'YYYY-MM-DD') + (cast('1 days' AS INTERVAL) * days_count),'YYYY-MM-DD') AS open_date, " +
					"EXTRACT(DOW FROM to_date(/*date*/, 'YYYY-MM-DD') + (cast('1 days' AS INTERVAL) * days_count)) + 1 AS week_cd," +
					"(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM to_date(/*date*/, 'YYYY-MM-DD') + (cast('1 days' AS INTERVAL) * days_count)) + 1 ] AS week_text " +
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
				"ha_user_attendance haad " +
			"ON " +
				"haad.company_cd = /*companyCd*/ " +
				"AND haad.ha_user_id = /*haUserId*/ " +
				"AND to_char(haad.work_day,'YYYY-MM-DD') = day.open_date " +
			"ORDER BY " +
				"day.open_date ASC "
			)
	@Arguments( { "companyCd", "haUserId", "date"})
	public List<HaUserAttendanceDto> selectHaUserAttendanceDay( Integer companyCd, String haUserId, Timestamp date );


	/**
	 * 指定された範囲の勤怠時間を集計して返す
	 * @param companyCd
	 * @param haUserId
	 * @param officeCd
	 * @param sTime
	 * @param eTime
	 * @return
	 */
	@Sql(
			" SELECT " +
			"      attd.company_cd " +
			"     ,attd.ha_user_id " +
			"     ,COALESCE( SUM(work_time) , 0 ) AS work_time " +
			"     ,COALESCE( SUM(rest_time) , 0 ) AS rest_time " +
			"     ,COALESCE( SUM(other_time) , 0) AS other_time " +
			"     ,COALESCE( SUM(overtime_work) , 0 )  AS overtime_work " +
			" FROM " +
			" ( SELECT " +
			"      company_cd " +
			"     ,ha_user_id " +
			"     ,work_day " +
			"     ,work_time " +
			"     ,rest_time " +
			"     ,other_time " +
			"     ,overtime_work " +
			" FROM " +
			"   ha_user_attendance attd " +
			" WHERE " +
			"       attd.company_cd = /*companyCd*/  " +
			"   AND attd.ha_user_id= /*haUserId*/ " +
			"   AND to_char(attd.work_day, '" + HmConst.FORMAT_YYYYMMDD + "') >= /*sTime*/ " +
			"   AND to_char(attd.work_day, '" + HmConst.FORMAT_YYYYMMDD + "') <= /*eTime*/ " +
			" ) AS attd "+
			" LEFT JOIN "+
			"   hansoku_user_of_period hu " +
			" ON  " +
			"   attd.company_cd = hu.company_cd  " +
			"   AND attd.ha_user_id = hu.ha_user_id  " +
			"   AND ( attd.work_day >= hu.op_start_date AND  attd.work_day < hu.op_end_date )  " +
			" LEFT JOIN  " +
			"   tenpo_group tng  " +
			" ON  " +
			"   hu.company_cd = tng.company_cd  " +
			"   AND hu.tenpo_group_no = tng.tenpo_group_no  " +
			"   WHERE  " +
			// 店舗未所属の場合は無条件で計上する
			"     hu.tenpo_group_no IS NULL " +
			"     OR " +
			"     hu.tenpo_group_no   " +
			"        IN (   " +
			"           SELECT   " +
			"               tenpo_group_no  " +
			"           FROM  " +
			"               tenpo_group_mapping tng2 " +
			"           WHERE  " +
			"                  tng2.company_cd=attd.company_cd " +
			"              AND tng2.office_cd = /*officeCd*/ ) " +
			" GROUP BY  " +
			"    attd.company_cd  " +
			"  , attd.ha_user_id  "
	)
	@Arguments( { "companyCd", "haUserId", "officeCd" , "sTime", "eTime" } )
	public HaUserAttendanceDto selectTotalAttendanceTimeByTerm( Integer companyCd, String haUserId, Integer officeCd ,String sTime, String eTime );

	/**
	 * 月別の勤怠管理一覧
	 * @param 会社コード、集計開始日、集計終了日、画面開始行、画面表示行数
	 * @return
	 */
	@Sql(
			"SELECT " +
			"    hnsk1.company_cd , " +
			"    hnsk1.ha_user_id ,  " +
			"    hnsk1.ha_user_name ,  " +
			"    hnsk1.ha_user_sex  ,  " +
			"    COALESCE( hua.attendance_days , 0 ) as attendance_days , " +
			"    hua.work_time , " +
			"    hua.overtime_work , " +
			"    hua.other_time " +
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
			"    SELECT " +
			"        company_cd , " +
			"        ha_user_id , " +
			"        COUNT ( CASE WHEN work_start_time IS NOT NULL AND work_end_time IS NOT NULL THEN '1' ELSE null END) AS attendance_days , " +
			"        SUM (work_time) AS work_time , " +
			"        SUM (overtime_work) AS overtime_work, " +
			"        SUM (other_time) AS other_time   " +
			"    FROM  " +
			"        ha_user_attendance " +
			"    WHERE " +
			"           company_cd = /*companyCd*/ " +
			"        AND work_day >= /*startDate*/ " +
			"        AND work_day <= /*endDate*/ " +
			"    GROUP BY " +
			"        company_cd, " +
			"        ha_user_id  " +
			"  ) as hua " +
			"ON  " +
			"     hua.company_cd = hnsk1.company_cd " +
			"AND  hua.ha_user_id = hnsk1.ha_user_id " +
			"LEFT JOIN ha_user_all_dsp_order huado " +
				"ON hnsk1.company_cd = huado.company_cd " +
				"AND hnsk1.ha_user_id = huado.ha_user_id " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USER_DSP_ORDER_ASC*/ORDER BY huado.dsp_order ASC, hnsk1.ha_user_name ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USER_DSP_ORDER_DESC*/ORDER BY huado.dsp_order DESC, hnsk1.ha_user_name ASC/*END*/ " +
			"/*IF dispCntFrom != null*/ OFFSET /*dispCntFrom*/0 /*END*/" +
			"/*IF dispCnt != null*/ LIMIT /*dispCnt*/10 /*END*/"
	)
	@Arguments( { "companyCd", "startDate", "endDate", "tenpoGroupNo", "dispCntFrom", "dispCnt", "sortType" })
	public List<HaUserAttendanceDto> selectHaUserAttendanceMonth( Integer companyCd, Timestamp startDate, Timestamp endDate, Integer tenpoGroupNo, Integer dispCntFrom, Integer dispCnt, String sortType );
	/**
	 * 月別の勤怠管理一覧件数
	 * @param 会社コード、集計開始日、集計終了日
	 * @return
	 */
	@Sql(
			" SELECT  " +
			"     COUNT(1) " +
			" FROM " +
			" ( " +
			"     SELECT " +
			"         ha_user_id " +
			"     FROM " +
			"         hansoku_user_of_period " +
			"    WHERE (TO_CHAR(op_start_date, 'YYYYMM') <= /*targetMonthYear*/ " +
			"         AND TO_CHAR(op_end_date, 'YYYYMM') >= /*targetMonthYear*/) " +
			"/*IF tenpoGroupNo != null*/AND tenpo_group_no = /*tenpoGroupNo*//*END*/ " +
			"      GROUP BY " +
			"          company_cd, " +
			"          ha_user_id " +
			"      HAVING " +
			"          company_cd=/*companyCd*/ " +
			") as monthCnt "
			)
	@Arguments( { "companyCd", "targetMonthYear", "tenpoGroupNo" })
	public int selectHaUserAttendanceMonthCnt( Integer companyCd, String targetMonthYear, Integer tenpoGroupNo);


	/**
	 * 日別の勤怠
	 * @param 会社コード、販促ユーザID、集計月の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
			"    hua.company_cd, hua.ha_user_id, hua.work_day, hua.work_start_time, hua.work_end_time, " +
			"    hua.rest_start_time, hua.rest_end_time, hua.rest_time, hua.other_start_time, " +
			"    hua.other_end_time, hua.other_time, hua.overtime_work, hua.reg_user, hua.reg_date, " +
			"    hua.upd_user, hua.upd_date, hua.overtime_work_edit_flg, " +
			"    hua.rest_start_time2, hua.rest_end_time2, hua.rest_start_time3, hua.rest_end_time3, " +
			"    hua.rest_time2, hua.rest_time3, " +
			"    MIN(huh.huh_work_start_time) AS shiftWorkStartTime, MAX(huh.huh_work_end_time) AS shiftWorkEndTime " +
			"FROM ha_user_attendance hua " +
			"LEFT JOIN ha_user_holiday_time huh ON huh.company_cd = hua.company_cd AND huh.huh_day = hua.work_day and " +
			"huh.huh_user_id = hua.ha_user_id " +
			"LEFT JOIN shift_pattern sp ON huh.shift_pattern_cd = sp.shift_pattern_cd AND huh.company_cd = sp.company_cd " +
			"WHERE (hua.work_day >=/*startDate*/ AND hua.work_day <=/*endDate*/) AND hua.ha_user_id=/*haUserId*/ AND hua.company_cd=/*companyCd*/ " +
			"GROUP BY " +
			"    hua.company_cd, hua.ha_user_id, hua.work_day, hua.work_start_time, hua.work_end_time, " +
			"    hua.rest_start_time, hua.rest_end_time, hua.rest_time, hua.other_start_time, " +
			"    hua.other_end_time, hua.other_time, hua.overtime_work, hua.reg_user, hua.reg_date, " +
			"    hua.upd_user, hua.upd_date, hua.overtime_work_edit_flg, " +
			"    hua.rest_start_time2, hua.rest_end_time2, hua.rest_start_time3, hua.rest_end_time3, " +
			"    hua.rest_time2, hua.rest_time3 " +
			"ORDER BY " +
			"    hua.work_day ASC "
			)
	@Arguments( { "companyCd", "haUserId", "startDate", "endDate"})
	public List<HaUserAttendanceDto> selectHaUserAttendanceDays( Integer companyCd, String haUserId, Timestamp startDate, Timestamp endDate );


}
