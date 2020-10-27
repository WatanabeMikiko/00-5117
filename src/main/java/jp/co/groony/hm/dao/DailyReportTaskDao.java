/**
 * 
 */
package jp.co.groony.hm.dao;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DailyReportTaskDto;
import jp.co.groony.hm.dto.DailyReportTaskJsonDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 日報（報告タスク単位情報）TBL DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=DailyReportTaskDto.class)
public interface DailyReportTaskDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<DailyReportTaskDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param haUserId
	 * @param reportCd
	 * @param reportTaskCd
	 * @return
	 */
	@Arguments( { "company_cd", "ha_user_id", "report_cd", "report_task_cd" })
	public DailyReportTaskDto selectById(Integer companyCd, String haUserId, BigDecimal reportCd, BigDecimal reportTaskCd);
	
	/**
	 * 日報タスクコードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('daily_report_task_report_task_cd_seq') AS SEQ")
	public BigDecimal getCurrvalReportTaskCdSeq();
	
	/**
	 * 日報コードによる一覧検索(JSONで参照できる形式)
	 * @param companyCd
	 * @param haUserId
	 * @param drDate
	 * @return
	 */
	@Sql(
			"SELECT " +
				"drt.*, " +
				"substring(cast( cast( drt_task_time as time ) as varchar ), 1, 2 ) as drtTaskTimeStrHour, " +
				"substring(cast( cast( drt_task_time as time ) as varchar ), 4, 2 ) as drtTaskTimeStrMinute, " +
				"get_chanyou_item_name( drt.company_cd, '" + HmConst.CHCD_ACTION_KBN + "', drt.drt_action_kbn ) AS drtActionKbnStr, " +
				"kya.kya_name as drtMeetingKokyakuStr, " +
				"drt.upd_date as timestamp " +
			"FROM " +
				"daily_report_task drt " +
				"LEFT OUTER JOIN kokyaku kya on drt.drt_meeting_kokyaku_cd = kya.kokyaku_cd " +
			"WHERE " +
				"drt.company_cd = /*companyCd*/ " +
				"AND " +
				"drt.ha_user_id = /*haUserId*/ " +
				"AND " +
				"drt.report_cd = /*reportCd*/ " +
			"ORDER BY " +
				"drt.report_task_cd asc "
			)
	@Arguments( { "companyCd", "haUserId", "reportCd" })
	public List<DailyReportTaskJsonDto> selectByReportCd( Integer companyCd, String haUserId, BigDecimal reportCd );
	
	/**
	 * 日報タスクコードによる検索(JSONで参照できる形式)
	 * @param companyCd
	 * @param haUserId
	 * @param drDate
	 * @return
	 */
	@Sql(
			"SELECT " +
				"drt.*, " +
				"substring(cast( cast( drt_task_time as time ) as varchar ), 1, 2 ) as drtTaskTimeStrHour, " +
				"substring(cast( cast( drt_task_time as time ) as varchar ), 4, 2 ) as drtTaskTimeStrMinute, " +
				"get_chanyou_item_name( drt.company_cd, '" + HmConst.CHCD_ACTION_KBN + "', drt.drt_action_kbn ) AS drtActionKbnStr, " +
				"kya.kya_name as drtMeetingKokyakuStr, " +
				"drt.upd_date as timestamp " +
			"FROM " +
				"daily_report_task drt " +
				"LEFT OUTER JOIN kokyaku kya on drt.drt_meeting_kokyaku_cd = kya.kokyaku_cd " +
			"WHERE " +
				"drt.company_cd = /*companyCd*/ " +
				"AND " +
				"drt.ha_user_id = /*haUserId*/ " +
				"AND " +
				"drt.report_task_cd = /*reportTaskCd*/ "
			)
	@Arguments( { "companyCd", "haUserId", "reportTaskCd" })
	public DailyReportTaskJsonDto selectByReporttaskCd( Integer companyCd, String haUserId, BigDecimal reportTaskCd );

	/**
	 * 日報コードによる一覧検索(モバイルで使用)
	 * @author shimajiri;2010/05/05
	 * @param companyCd
	 * @param haUserId
	 * @param reportCd
	 * @return
	 */
	@Sql(
			"SELECT *," +
				"substring(cast( cast( drt_task_time as time ) as varchar ), 1, 2 ) as drtTaskTimeStrHour, " +
				"substring(cast( cast( drt_task_time as time ) as varchar ), 4, 2 ) as drtTaskTimeStrMinute, " +
				" CASE " + 
					"WHEN length( drt.drt_text ) > 10 " +
					"THEN substr( drt.drt_text, 0, 10 ) || '...' " +
					"ELSE drt_text " +
					"END as drtTextLimitcut, " +
				"get_chanyou_item_name( drt.company_cd, '" + HmConst.CHCD_ACTION_KBN + "', drt.drt_action_kbn ) AS drtActionName," +
				"kya.kya_name as drtMeetingKokyakuStr," +
				"drt_text," +
				"report_task_cd " +
			"FROM " +
				"daily_report_task drt " +
			"LEFT OUTER JOIN kokyaku kya " +
			"ON drt.drt_meeting_kokyaku_cd = kya.kokyaku_cd " +
			"WHERE drt.company_cd = /*companyCd*/ " +
			"AND drt.ha_user_id = /*haUserId*/ " +
			"AND drt.report_cd = /*reportCd*/ " +
			"ORDER BY drt.report_task_cd asc  "
			)
	@Arguments( { "companyCd", "haUserId", "reportCd" })
	public List<DailyReportTaskDto> selectByReportCdMob( Integer companyCd, String haUserId, BigDecimal reportCd );
/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("reportTaskCd")
	public int insert(DailyReportTaskDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(DailyReportTaskDto dto);
	
	/**
	 * 入力内容で更新
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"UPDATE " +
				"daily_report_task " +
			"SET " +
				"drt_task_time = /*drtTaskTime*/, " +
				"drt_action_kbn = /*drtActionKbn*/, " +
				"drt_meeting_person_kbn = /*drtMeetingPersonKbn*/, " +
				"drt_meeting_kokyaku_cd = /*drtMeetingKokyakuCd*/, " +
				"drt_meeting_person = /*drtMeetingPerson*/, " +
				"drt_text = /*drtText*/, " +
				"upd_user = /*updUser*/, " +
				"upd_date = /*updDate*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserId*/ " +
				"AND " +
				"report_task_cd = /*reportTaskCd*/ " +
				"AND " +
				"upd_date = /*timestamp*/ "
			)
	@Arguments({ 
		"companyCd", "haUserId", "reportTaskCd", "drtTaskTime", "drtActionKbn", 
		"drtMeetingPersonKbn", "drtMeetingKokyakuCd", "drtMeetingPerson",
		"drtText", "updUser", "updDate", "timestamp" })
	public int updateByInputData( 
			Integer companyCd, String haUserId, BigDecimal reportTaskCd, 
			Timestamp drtTaskTime, String drtActionKbn, 
			String drtMeetingPersonKbn, Integer drtMeetingKokyakuCd, String drtMeetingPerson,
			String drtText,
			String updUser, Timestamp updDate,
			Timestamp timestamp );

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(DailyReportTaskDto dto);

	/**
	 * 削除
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"DELETE FROM " +
				"daily_report_task " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserId*/ " +
				"AND " +
				"report_task_cd = /*reportTaskCd*/ " +
				"AND " +
				"upd_date = /*timestamp*/ "
			)
	@Arguments({ 
		"companyCd", "haUserId", "reportTaskCd", "timestamp" })
	public int deleteById( Integer companyCd, String haUserId, BigDecimal reportTaskCd, Timestamp timestamp );
}
