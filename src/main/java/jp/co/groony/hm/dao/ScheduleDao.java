/**
 *
 */
package jp.co.groony.hm.dao;

import java.math.BigDecimal;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ScheduleDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author shimajiri
 *
 */
@S2Dao(bean=ScheduleDto.class)
public interface ScheduleDao {

	/**
	 * @return
	 */
	public ScheduleDto[] selectAll();

	/**
	 *
	 * @param companyCd
	 * @param haUserId
	 * @param schScheduleCd
	 * @return
	 */
	@Arguments( { "company_cd", "ha_user_id", "sch_schedule_cd" })
	public ScheduleDto selectById(Integer companyCd, String haUserId,
			BigDecimal schScheduleCd);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("schScheduleCd")
	public int insert(ScheduleDto dto);

	/**
	 * リストで登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("schScheduleCd")
	public int insertList(List<ScheduleDto> dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(ScheduleDto dto);

	/**
	 * リストで更新
	 * @param dto
	 * @return
	 */
	public int updateList(List<ScheduleDto> dtoList);
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(ScheduleDto dto);
	/**
	 * カテゴリーで削除
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM schedule WHERE company_cd = /*companyCd*/ AND ha_user_id = /*haUserId*/ AND sch_category_cd = /*categoryCd*/ "
	)
	@Arguments({"companyCd","haUserId","categoryCd"})
	public int deleteCategory(Integer companyCd,String haUserId,BigDecimal categoryCd);


	/**
	 * 自分のスケジュールを取得
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	kya_name, " +
			"	schStartTimeStr, " +
			"	schEndTimeStr, " +
			"	sch_start_date, " +
			"	sch_end_date, " +
			"	sch_text, " +
			"	schCategoryDispFlg, " +
			"	sch_schedule_cd, " +
			"	sch_category_color, " +
			"	categoryCd, " +
			"	sch_meeting_person, " +
			"	sch_meeting_kokyaku_cd, " +
			"	sch_unity_cd, " +
			"	all_day_flg," +
			"	sch_meeting_person_kbn," +
			"	other_user_flg " +
			"FROM kokyaku AS kya " +
			"RIGHT OUTER JOIN( " +
			"	SELECT " +
			"		to_char(sch_start_time,'HH24:mi')as schStartTimeStr," +
			"		to_char(sch_end_time,'HH24:mi')as schEndTimeStr," +
			"		sch_start_date, " +
			"		sch_end_date, " +
			"		sch_text, " +
			"		sch_category_disp_flg as schCategoryDispFlg, " +
			"		sch_schedule_cd, " +
			"		sch_category_color, " +
			"		sch.sch_category_cd as categoryCd," +
			"		sch_meeting_person, " +
			"		sch_meeting_kokyaku_cd, " +
			"		sch.company_cd as company_cd, " +
			"		sch.ha_user_id," +
			"		sch_unity_cd, " +
			"		all_day_flg," +
			"		sch_meeting_person_kbn," +
			"		other_user_flg " +
			"	FROM schedule as sch JOIN schedule_category as schCa " +
			"	ON sch.company_cd =  schCa.company_cd " +
			"	AND sch.ha_user_id = schCa.ha_user_id " +
			"	AND sch.sch_category_cd = schCa.sch_category_cd " +
			"	WHERE sch.company_cd = /*companyCd*/ " +
			"	AND sch.ha_user_id = /*haUserId*/ " +
			"	AND ( " +
			"		(to_char(sch_start_date,'yyyy/MM/dd') BETWEEN /*staDate*/ AND /*endDate*/ OR " +
			"		to_char(sch_end_date,'yyyy/MM/dd') BETWEEN /*staDate*/ AND /*endDate*/ ) OR " +
			"		/*staDate*/ between to_char(sch.sch_start_date,'yyyy/MM/dd') and to_char(sch.sch_end_date,'yyyy/MM/dd') ) " +
			"	AND schCa.other_user_flg = false " +
			")as sch " +
			"ON sch.company_cd = kya.company_cd " +
			"AND sch.sch_meeting_kokyaku_cd = kya.kokyaku_cd " +
			"ORDER BY sch_schedule_cd "
	)
	@Arguments({"companyCd" , "haUserId" ,"staDate" ,"endDate"})
	public List<ScheduleDto> selectByScheduleCalendar(Integer companyCd,String haUserId,String staDate,String endDate);

	/**
	 * スケジュールリスト取得
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	to_char(sch_start_time,'HH24:mi')as schStartTimeStr ," +
			"	to_char(sch_end_time ,'HH24:mi')as schEndTimeStr ," +
			"	sch_text as scheduleText , " +
			"	sch_start_date as scheduleDate," +
			"	sch_category_color," +
			"	sch_category_name as categoryName, " +
			"	sch_meeting_person as meetingPerson " +
			"FROM schedule as sch " +
			"JOIN schedule_category as schCa " +
			"ON sch.company_cd =  schCa.company_cd " +
			"AND sch.ha_user_id = schCa.ha_user_id " +
			"AND sch.sch_category_cd = schCa.sch_category_cd " +
			"WHERE sch.company_cd = /*companyCd*/ " +
			"AND sch.ha_user_id = /*haUserId*/ " +
			"AND schCa.other_user_flg = false " +
			"AND (to_char(sch_start_date,'yyyy/MM/dd') BETWEEN /*today*/ AND /*endDate*/ " +
			"	OR to_char(sch_end_date,'yyyy/MM/dd') BETWEEN /*today*/ AND /*endDate*/ )" +
			"ORDER BY scheduleDate, schStartTimeStr ,sch_schedule_cd "
	)
	@Arguments({"companyCd" , "haUserId","today","endDate"})
	public List<ScheduleDto> selectByScheduleList(Integer companyCd,String haUserId,String today,String endDate);

	/**
	 * ToDo・スケジュールデータ 統合コードシーケンスを取得する
	 * @param hanyouCd
	 * @return
	 */
	@Sql( "SELECT NEXTVAL('todo_schedule_unity_cd_seq') AS seq ")
	public BigDecimal getNextvalToDoScheduleUnityCdSeq();


	/**
	 * 関連イベントを消去
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM schedule WHERE sch_unity_cd = /*unityCd*/ AND company_cd = /*companyCd*/ AND ha_user_id = /*haUserId*/ "
	)
	@Arguments({"unityCd","companyCd","haUserId"})
	public int deleteByUnityCd(BigDecimal unityCd,Integer companyCd,String haUserId);

	/**
	 * 関連イベントを全て取得
	 * @param companyCd
	 * @param haUserId
	 * @param schScheduleCd
	 * @return
	 */
	@Query(
			"company_cd = /*companyCd*/ AND ha_user_id = /*haUserId*/ AND sch_unity_cd = /*unityCd*/ " +
			"order by sch_schedule_cd "
	)
	@Arguments( { "companyCd", "haUserId", "unityCd" })
	public List<ScheduleDto> selectByUnityCd(Integer companyCd, String haUserId,BigDecimal unityCd);

	/**
	 * 自分以外の販促ユーザのスケジュール取得
	 * @param companyCd
	 * @param haUserId
	 * @param today
	 * @param endDate
	 * @param categoryList
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	kya_name, " +
			"	schStartTimeStr, " +
			"	schEndTimeStr, " +
			"	sch_start_date, " +
			"	sch_end_date, " +
			"	sch_text, " +
			"	schCategoryDispFlg, " +
			"	sch_schedule_cd, " +
			"	sch_category_color, " +
			"	categoryCd, " +
			"	sch_meeting_person, " +
			"	sch_meeting_kokyaku_cd, " +
			"	sch_unity_cd, " +
			"	all_day_flg," +
			"	other_user_flg " +
			"FROM kokyaku AS kya " +
			"RIGHT OUTER JOIN( " +
			"	SELECT " +
			"		to_char(sch_start_time,'HH24:mi')as schStartTimeStr, " +
			"		to_char(sch_end_time,'HH24:mi')as schEndTimeStr, " +
			"		sch_start_date, " +
			"		sch_end_date, " +
			"		sch_text, " +
			"		sch_category_disp_flg as schCategoryDispFlg, " +
			"		sch_schedule_cd, " +
			"		sch_category_color, " +
			"		sch.sch_category_cd as categoryCd, " +
			"		sch_meeting_person, " +
			"		sch_meeting_kokyaku_cd, " +
			"		sch.company_cd as company_cd, " +
			"		sch.ha_user_id, " +
			"		sch_unity_cd, " +
			"		all_day_flg," +
			"		other_user_flg " +
			"	FROM schedule as sch JOIN schedule_category as schCa " +
			"	ON sch.company_cd =  schCa.company_cd " +
			"	AND sch.sch_category_cd = schCa.sch_category_cd " +
			"	WHERE sch.company_cd = /*companyCd*/ " +
			"	AND schCa.other_user_flg = true " +
			"	AND ( " +
			"			(to_char(sch_start_date,'yyyy/MM/dd') BETWEEN /*staDate*/ AND /*endDate*/ " +
			"			OR " +
			"			to_char(sch_end_date,'yyyy/MM/dd') BETWEEN /*staDate*/ AND /*endDate*/ ) OR " +
			"		/*staDate*/ between to_char(sch.sch_start_date,'yyyy/MM/dd') and to_char(sch.sch_end_date,'yyyy/MM/dd') ) " +
			"	AND sch.ha_user_id != /*haUserId*/ " +
			"	AND schCa.ha_user_id = /*haUserId*/ " +
			"/*IF categoryList != NULL*/ AND schCa.sch_category_cd IN /*categoryList*/(aaa) /*END*/ " +
			")as sch " +
			"ON sch.company_cd = kya.company_cd " +
			"AND sch.sch_meeting_kokyaku_cd = kya.kokyaku_cd " +
			"ORDER BY sch_schedule_cd "
	)
	@Arguments({"companyCd" , "haUserId","staDate","endDate","categoryList"})
	public List<ScheduleDto> selectOtherUserScheduleList(Integer companyCd,String haUserId,String staDate,String endDate,BigDecimal[] categoryList);

	/**
	 * スケジュール空き時間検索用（0件なら空いている）
	 * @param companyCd
	 * @param haUserId
	 * @param strTime
	 * @param EndTime
	 * @return
	 */
	@Sql(
			"SELECT MAX(cast( sch_end_date + sch_end_time as timestamp )) " +
			"FROM schedule " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND ha_user_id in /*haUserId*/(aaa) " +
			"AND ( ( cast( sch_start_date + sch_start_time as timestamp ) <= /*strTime*/ and cast( sch_end_date + sch_end_time as timestamp ) > /*strTime*/ )" +
			"	OR " +
			"	( cast( sch_start_date + sch_start_time as timestamp ) < /*endTime*/ and cast( sch_end_date + sch_end_time as timestamp ) >= /*endTime*/ ) ) "
	)
	@Arguments({"companyCd","haUserId","strTime","endTime"})
	public Timestamp selectRestriction(Integer companyCd,String[]haUserId,Timestamp strTime,Timestamp endTime );

	/**
	 * スケジュールリスト取得
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	to_char(sch_start_time,'HH24:mi')as schStartTimeStr ," +
			"	CASE " +
			"		WHEN length( sch_text ) > 5 " +
			"		THEN substr( sch_text, 0, 5 ) || '...' " +
			"		ELSE sch_text " +
			"	END as schText " +
			"FROM schedule as sch " +
			"WHERE sch.company_cd = /*companyCd*/ " +
			"AND sch.ha_user_id = /*haUserId*/ " +
			"AND to_char(sch_start_date,'yyyy/MM/dd') = /*strDate*/ " +
			"ORDER BY  schStartTimeStr "
	)
	@Arguments({"companyCd" , "haUserId","strDate"})
	public List<ScheduleDto> selectByScheduleMiniList(Integer companyCd,String haUserId,String strDate);

	/**
	 * モバイルスケジュール取得
	 * @author shimajiri
	 * @param companyCd
	 * @param haUserId
	 * @param staDate
	 * @param endDate
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	to_char(sch_start_time ,'HH24:mi') as schStartTimeStr, " +
			"	sch_start_date, " +
			"	sch_text," +
			"	sch_schedule_cd " +
			"FROM schedule " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND ha_user_id = /*haUserId*/ " +
			"AND sch_start_date BETWEEN /*staDate*/ AND /*endDate*/ " +
			"ORDER BY sch_start_date , sch_start_time"
	)
	@Arguments({"companyCd" , "haUserId" ,"staDate" ,"endDate"})
	public List<ScheduleDto> selectByScheduleMobil(Integer companyCd,String haUserId,Timestamp staDate,Timestamp endDate);

	/**
	 * バッチ　スケジュール取得
	 * @author shimajiri;2010/05/25
	 * @param date
	 * @param time
	 * @return
	 */
	@Sql(
			"SELECT sch.*, ko.kya_name, cha.item_name AS actionName, scc.sch_category_name AS categoryName,hu.ha_user_mail " +
			"FROM schedule AS sch " +
			"LEFT OUTER JOIN kokyaku AS ko " +
			"ON ko.company_cd = sch.company_cd AND sch.sch_meeting_kokyaku_cd = ko.kokyaku_cd " +
			"LEFT OUTER JOIN c_hanyou_mast AS cha " +
			"ON cha.company_cd = sch.company_cd AND cha.hanyou_cd = '"+HmConst.CHCD_ACTION_KBN+"' AND sch.sch_action_kbn = cha.item_cd " +
			"LEFT OUTER JOIN schedule_category AS scc " +
			"ON scc.company_cd = sch.company_cd AND sch.sch_category_cd = scc.sch_category_cd " +
			"LEFT OUTER JOIN hansoku_user AS hu " +
			"ON hu.company_cd = sch.company_cd AND hu.ha_user_id = sch.ha_user_id " +
			"WHERE sch.sch_alert_kbn = true  " +
			"AND sch.sch_start_date = /*date*/ " +
			"AND sch.sch_start_time = /*time*/ " +
			"ORDER BY sch.sch_schedule_cd"
	)
	@Arguments({"date","time"})
	public List<ScheduleDto> selectByScheduleBatch(Timestamp date,Time time);

	/**
	 * 繰り返し登録個数取得
	 * @author shimajiri;2010/10/06
	 * @param companyCd
	 * @param unityCd
	 * @return
	 */
	@Sql("SELECT COUNT(1) FROM schedule WHERE company_cd = /*companyCd*/ AND sch_unity_cd = /*unityCd*/ ")
	@Arguments({"companyCd","unityCd"})
	public int selectLoopSchedule(Integer companyCd,BigDecimal unityCd);
}
