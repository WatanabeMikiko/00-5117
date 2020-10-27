/**
 * 
 */
package jp.co.groony.hm.dao;

import java.math.BigDecimal;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.DailyReportDto;
import jp.co.groony.hm.dto.DailyReportJsonDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 日報（日単位情報）TBL DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=DailyReportDto.class)
public interface DailyReportDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<DailyReportDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param haUserId
	 * @param reportCd
	 * @return
	 */
	@Arguments( { "company_cd", "ha_user_id", "report_cd" })
	public DailyReportDto selectById(Integer companyCd, String haUserId, BigDecimal reportCd);
	
	/**
	 * 日付による検索
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"daily_report " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserId*/ " +
				"AND " +
				"dr_date = /*drDate*/ "
			)
	@Arguments( { "companyCd", "haUserId", "drDate" })
	public DailyReportDto selectByDrDate( Integer companyCd, String haUserId, Timestamp drDate );
	
	/**
	 * 日報コードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('daily_report_report_cd_seq') AS SEQ")
	public BigDecimal getCurrvalReportCdSeq();

	/**
	 * 日付による検索(JSONで参照できる形式)
	 * @return
	 */
	@Sql(
			"SELECT " +
				"dr.*, " +
				"to_char( dr_attendance_time, 'HH24時MI分' ) as drAttendanceTimeStr, " +
				"to_char( dr_go_home_time, 'HH24時MI分' ) as drGoHomeTimeStr, " +
				"to_char( dr_attendance_time, 'HH24' ) as drAttendanceTimeHourStr, " +
				"to_char( dr_attendance_time, 'MI' ) as drAttendanceTimeMinuteStr, " +
				"to_char( dr_go_home_time, 'HH24' ) as drGoHomeTimeHourStr, " +
				"to_char( dr_go_home_time, 'MI' ) as drGoHomeTimeMinuteStr, " +
				"dr.upd_date as timestamp " +
			"FROM " +
				"daily_report dr " +
			"WHERE " +
				"dr.company_cd = /*companyCd*/ " +
				"AND " +
				"dr.ha_user_id = /*haUserId*/ " +
				"AND " +
				"dr.dr_date = /*drDate*/ "
			)
	@Arguments( { "companyCd", "haUserId", "drDate" })
	public DailyReportJsonDto selectJsonByDrDate( Integer companyCd, String haUserId, Timestamp drDate );
	
	/**
	 * 日付による検索(JSONで参照できる形式)
	 * @return
	 */
	@Sql(
			"SELECT " +
				"dr.*, " +
				"to_char( dr_attendance_time, 'HH24時MI分' ) as drAttendanceTimeStr, " +
				"to_char( dr_go_home_time, 'HH24時MI分' ) as drGoHomeTimeStr, " +
				"to_char( dr_attendance_time, 'HH24' ) as drAttendanceTimeHourStr, " +
				"to_char( dr_attendance_time, 'MI' ) as drAttendanceTimeMinuteStr, " +
				"to_char( dr_go_home_time, 'HH24' ) as drGoHomeTimeHourStr, " +
				"to_char( dr_go_home_time, 'MI' ) as drGoHomeTimeMinuteStr, " +
				"dr.upd_date as timestamp " +
			"FROM " +
				"daily_report dr " +
			"WHERE " +
				"dr.company_cd = /*companyCd*/ " +
				"AND " +
				"dr.ha_user_id = /*haUserId*/ " +
				"AND " +
				"dr.report_cd = /*reportCd*/ "
			)
	@Arguments( { "companyCd", "haUserId", "reportCd" })
	public DailyReportJsonDto selectJsonByReportCd( Integer companyCd, String haUserId, BigDecimal reportCd );
	
	/**
	 * 日付期間による検索
	 * @return
	 */
	@Sql(
			"SELECT " +
				"total_tbl.* " +
			"FROM " +
				"( " +
					"( " +
						"SELECT " +
							"to_char(to_date(/*drDateStart*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS drDateStr " +
						"FROM " +
							"days " +
						"WHERE " +
							"to_char(to_date(/*drDateStart*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*drDateEnd*/ " +
						"ORDER BY " +
							"drDateStr ASC " +
					") days_tbl " +
					"LEFT OUTER JOIN " +
					"( " +
						"SELECT " +
							"*, " +
							"to_char( dr_date ,'yyyy-MM-dd' ) AS drDateStr " +
						"FROM " +
							"daily_report " +
						"WHERE " +
							"company_cd = /*companyCd*/ " +
							"AND " +
							"ha_user_id = /*haUserId*/ " +
						"ORDER BY " +
							"drDateStr ASC " +
					") dr_tbl ON days_tbl.drDateStr = dr_tbl.drDateStr " +
				") total_tbl "
			)
	@Arguments( { "companyCd", "haUserId", "drDateStart", "drDateEnd" })
	public List<DailyReportDto> selectByDrDateTerm( Integer companyCd, String haUserId, Timestamp drDateStart, Timestamp drDateEnd );
	
	/**
	 * 指定した期間の日付取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"to_char(to_date(/*drDateStart*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS drDateStr " +
			"FROM " +
				"days " +
			"WHERE " +
				"to_char(to_date(/*drDateStart*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*drDateEnd*/ " +
			"ORDER BY " +
				"drDateStr ASC "
			)
	@Arguments( { "drDateStart", "drDateEnd" })
	public List<DailyReportDto> selectDateListByTerm( Timestamp drDateStart, Timestamp drDateEnd );
	
	/**
	 * ユーザと日付による検索
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"( " +
					"( " +
						"SELECT " +
							"hu.ha_user_id as haUserId, " +
							"hu.ha_user_name as haUserName " +
						"FROM " +
							"hansoku_user hu " +
						"WHERE " +
							"hu.company_cd = /*companyCd*/ " +
					") hu_tbl LEFT OUTER JOIN " +
					"( " +
						"SELECT " +
							"dr.* " +
						"FROM " +
							"daily_report dr " +
						"WHERE " +
							"dr.company_cd = /*companyCd*/ " +
							"AND " +
							"dr.dr_date = /*drDate*/ " +
					") dr_tbl ON hu_tbl.haUserId = dr_tbl.ha_user_id " +
				") total_tbl " +
				"ORDER BY " +
					"total_tbl.haUserName asc, total_tbl.haUserId asc "
			)
	@Arguments( { "companyCd", "drDate" })
	public List<DailyReportDto> selectByHaUserIdDrDate( Integer companyCd, Timestamp drDate );
	
	/**
	 * 上司確認がされている、またはされていない最新の日報情報を検索
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"( " +
					"( " +
						"SELECT " +
							"* " +
						"FROM " +
							"daily_report " +
						"WHERE " +
							"company_cd = /*companyCd*/ " +
							"AND " +
							"ha_user_id = /*haUserId*/ " +
					") a_tbl JOIN " +
					"( " +
						"SELECT " +
							"max(dr_date) as dr_date " +
						"FROM " +
							"daily_report " +
						"WHERE " +
							"company_cd = /*companyCd*/ " +
							"AND " +
							"ha_user_id = /*haUserId*/ " +
							"AND " +
							"dr_boss_confirm_flg = /*drBossConfirmFlg*/ " +
					") b_tbl ON a_tbl.dr_date = b_tbl.dr_date " +
				") total_tbl "
			)
	@Arguments( { "companyCd", "haUserId", "drBossConfirmFlg" })
	public DailyReportDto selectLatestBossConfirmed( Integer companyCd, String haUserId, boolean drBossConfirmFlg );
	
	/**
	 * 日報検索
	 * 出勤時間が入っていて、退勤時間がNULLの日付MAXを検索
	 * @author shimajiri
	 * @param companyCd
	 * @param haUserId
	 * @param drDate
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	* " +
			"FROM " +
			"	daily_report " +
			"WHERE " +
			"	company_cd = /*companyCd*/ " +
			"AND " +
			"	ha_user_id = /*haUserId*/ " +
			"AND " +
			"	dr_date <= /*drDate*/ " +
			"AND " +
			"	dr_attendance_time IS NOT NULL " +
			"AND " +
			"	dr_go_home_time IS NULL " +
			"ORDER BY dr_date DESC LIMIT 1 "
	)
	@Arguments( { "companyCd", "haUserId", "drDate" })
	public DailyReportDto selectByDrMaxDate( Integer companyCd, String haUserId, Timestamp drDate );

	
/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("reportCd")
	public int insert(DailyReportDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(DailyReportDto dto);
	
	/**
	 * 報告内容更新
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"UPDATE " +
				"daily_report " +
			"SET " +
				"/*IF drAttendanceTime != null*/dr_attendance_time = /*drAttendanceTime*/,/*END*/ " +
				"/*IF drGoHomeTime != null*/dr_go_home_time = /*drGoHomeTime*/,/*END*/ " +
				"dr_text = /*drText*/, " +
				"dr_response = /*drResponse*/, " +
				"/*IF drSelfConfirmFlg != null*/dr_self_confirm_flg = /*drSelfConfirmFlg*/,/*END*/ " +
				"/*IF drBossConfirmFlg != null*/dr_boss_confirm_flg = /*drBossConfirmFlg*/,/*END*/ " +
				"upd_user = /*updUser*/, " +
				"upd_date = /*updDate*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserId*/ " +
				"AND " +
				"report_cd = /*reportCd*/ " +
				"AND " +
				"upd_date = /*timestamp*/ "
			)
	@Arguments({ 
		"companyCd", "haUserId", "reportCd", "drAttendanceTime", "drGoHomeTime", "drText", "drResponse", 
		"drSelfConfirmFlg", "drBossConfirmFlg", "updUser", "updDate", "timestamp" })
	public int updateByInputData( 
			Integer companyCd, String haUserId, BigDecimal reportCd, 
			Time drAttendanceTime, Time drGoHomeTime, String drText, String drResponse, 
			Boolean drSelfConfirmFlg, Boolean drBossConfirmFlg, 
			String updUser, Timestamp updDate, Timestamp timestamp );

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(DailyReportDto dto);

}
