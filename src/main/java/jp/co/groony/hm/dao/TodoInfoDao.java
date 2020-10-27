/**
 * 
 */
package jp.co.groony.hm.dao;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.TodoInfoDto;
import jp.co.groony.hm.dto.TodoInfoJsonDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * ToDo情報TBL DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=TodoInfoDto.class)
public interface TodoInfoDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件取得
	 * @return
	 */
	public List<TodoInfoDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param haUserId
	 * @param tiId
	 * @return
	 */
	@Arguments( { "company_cd", "ha_user_id", "ti_id" })
	public TodoInfoDto selectById( Integer companyCd, String haUserId, Integer tiId );
	
	/**
	 * 年月日で取得
	 * @param companyCd
	 * @param haUserId
	 * @param tiDate
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"ti.*, " +
				"CASE " + 
					"WHEN length( ti.ti_text ) > 15 " +
					"THEN substr( ti.ti_text, 0, 15 ) || '...' " +
					"ELSE ti.ti_text " +
					"END as tiTextLimitcut, " +
				"CASE " + 
					"WHEN ti.ti_dispose_kbn = false " +
					"THEN '未処理' " +
					"ELSE '処理済' " +
					"END as tiDisposeKbnStr " +
			"FROM " +
				"todo_info ti " +
			"WHERE " +
				"ti.company_cd = /*companyCd*/ " +
				"AND " +
				"ti.ha_user_id = /*haUserId*/ " +
				"AND " +
				"ti.ti_date = /*tiDate*/ " +
			"ORDER BY " +
				"ti.ti_disp_order asc, ti.ti_id asc "
			)
	@Arguments( { "companyCd", "haUserId", "tiDate" })
	public List<TodoInfoDto> selectByTiDate( Integer companyCd, String haUserId, Date tiDate );
	
	/**
	 * 年月日で取得(JSONで参照できる形式)
	 * @param companyCd
	 * @param haUserId
	 * @param tiDate
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"ti.*, " +
				"CASE " + 
					"WHEN length( ti.ti_text ) > 30 " +
					"THEN substr( ti.ti_text, 0, 30 ) || '...' " +
					"ELSE ti.ti_text " +
					"END as tiTextLimitcut, " +
				"CASE " + 
					"WHEN ti.ti_dispose_kbn = false " +
					"THEN '未処理' " +
					"ELSE '処理済' " +
					"END as tiDisposeKbnStr, " +
				"ti.upd_date as timestamp " +
			"FROM " +
				"todo_info ti " +
			"WHERE " +
				"ti.company_cd = /*companyCd*/ " +
				"AND " +
				"ti.ha_user_id = /*haUserId*/ " +
				"AND " +
				"ti.ti_date = /*tiDate*/ " +
				"AND " +
				"ti.ti_takeover_flg = /*tiTakeoverFlg*/ " +
				"/*IF tiOpenKbn != null*/AND ti.ti_open_kbn = /*tiOpenKbn*//*END*/ " +
			"ORDER BY " +
				"ti.ti_disp_order asc, ti.ti_id asc "
			)
	@Arguments( { "companyCd", "haUserId", "tiDate", "tiTakeoverFlg", "tiOpenKbn" })
	public List<TodoInfoJsonDto> selectByTiDateOnJsonFormat( Integer companyCd, String haUserId, Date tiDate, boolean tiTakeoverFlg, String tiOpenKbn );
	
	/**
	 * tiIdで取得(JSONで参照できる形式)
	 * @param companyCd
	 * @param haUserId
	 * @param tiDate
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"ti.*, " +
				"CASE " + 
					"WHEN length( ti.ti_text ) > 30 " +
					"THEN substr( ti.ti_text, 0, 30 ) || '...' " +
					"ELSE ti.ti_text " +
					"END as tiTextLimitcut, " +
				"CASE " + 
					"WHEN ti.ti_dispose_kbn = false " +
					"THEN '未処理' " +
					"ELSE '処理済' " +
					"END as tiDisposeKbnStr, " +
				"ti.upd_date as timestamp, " +
				"kya.kya_name as tiMeetingPersonSelected " +
			"FROM " +
				"todo_info ti " +
				"LEFT OUTER JOIN kokyaku kya on ti.ti_meeting_kokyaku_cd = kya.kokyaku_cd " +
			"WHERE " +
				"ti.company_cd = /*companyCd*/ " +
				"AND " +
				"ti.ti_id = /*tiId*/ "
			)
	@Arguments( { "companyCd", "tiId" })
	public TodoInfoJsonDto selectByTiIdOnJsonFormat( Integer companyCd, BigDecimal tiId );
	
	/**
	 * 販促ユーザIDにより取得
	 * @param companyCd
	 * @param haUserId
	 * @return
	 * @author shimajiri
	 */
	@Sql(
			"SELECT * , " +
			"	CASE WHEN length( ti_text ) > 30 " +
			"	THEN substr( ti_text, 0, 30 ) || '...' " +
			"	ELSE ti_text " +
			"	END as tiTextLimitcut " +
			"FROM todo_info " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND ha_user_id = /*haUserId*/ " +
			"AND ti_dispose_kbn = false " +
			"AND ti_takeover_flg = false " +
			"AND to_char(ti_date,'yyyy/MM') = /*date*/ " +
			"ORDER BY ti_date,ti_disp_order DESC "
	)
	@Arguments({"companyCd","haUserId","date"})
	public List<TodoInfoDto> selectByHaUser(Integer companyCd,String haUserId,String date);
	
	/**
	 * ToDo・スケジュールデータ 統合コードシーケンスを取得する
	 * @param hanyouCd
	 * @return
	 */
	@Sql( "SELECT NEXTVAL('todo_schedule_unity_cd_seq') AS seq ")
	public Integer getNextvalToDoScheduleUnityCdSeq();
	
	/**
	 * ToDoコード カレントシーケンスを取得する
	 * @param hanyouCd
	 * @return
	 */
	@Sql( "SELECT CURRVAL('todo_info_ti_id_seq') AS seq ")
	public Integer getCurrvalToDoIdSeq();
	
	/**
	 * 対象日のユーザ毎のMAXのToDoIdを取得
	 * @param companyCd
	 * @param haUserId
	 * @param tiDate
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"max( ti.ti_disp_order ) " +
			"FROM " +
				"todo_info ti " +
			"WHERE " +
				"ti.company_cd = /*companyCd*/ " +
				"AND " +
				"ti.ha_user_id = /*haUserId*/ " +
				"AND " +
				"ti.ti_date = /*targetDate*/ "
			)
	@Arguments( { "companyCd", "haUserId", "targetDate" })
	public int selectMaxDispOrderByHaUserIdOnTargetDate( Integer companyCd, String haUserId, Timestamp targetDate );
	
	/**
	 * 指定した日付期間内のデータ取得
	 * @param companyCd
	 * @param haUserId
	 * @param tiDate
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"ti.* " +
			"FROM " +
				"todo_info ti " +
			"WHERE " +
				"ti.company_cd = /*companyCd*/ " +
				"AND " +
				"ti.ha_user_id = /*haUserId*/ " +
				"AND " +
				"ti.ti_date >= /*termDateSta*/ " +
				"AND " +
				"ti.ti_date < /*termDataEnd*/ " +
				"AND " +
				"ti.ti_dispose_kbn = /*tiDisposeKbn*/ " +
				"AND " +
				"ti.ti_takeover_flg = /*tiTakeoverFlg*/ " +
			"ORDER BY " +
				"ti.ti_disp_order asc, ti.ti_id asc "
			)
	@Arguments( { "companyCd", "haUserId", "termDateSta", "termDataEnd", "tiDisposeKbn", "tiTakeoverFlg" })
	public List<TodoInfoDto> selectByTiDateTerm( Integer companyCd, String haUserId, Timestamp termDateSta, Timestamp termDataEnd, boolean tiDisposeKbn, boolean tiTakeoverFlg );
	
	/**
	 * 指定した日付期間内のデータ数取得
	 * @param companyCd
	 * @param haUserId
	 * @param tiDate
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"todo_info ti " +
			"WHERE " +
				"ti.company_cd = /*companyCd*/ " +
				"AND " +
				"ti.ha_user_id = /*haUserId*/ " +
				"AND " +
				"ti.ti_date >= /*termDateSta*/ " +
				"AND " +
				"ti.ti_date < /*termDataEnd*/ " +
				"AND " +
				"ti.ti_dispose_kbn = /*tiDisposeKbn*/ " +
				"AND " +
				"ti.ti_takeover_flg = /*tiTakeoverFlg*/ "
			)
	@Arguments( { "companyCd", "haUserId", "termDateSta", "termDataEnd", "tiDisposeKbn", "tiTakeoverFlg" })
	public int selectCntByTiDateTerm( Integer companyCd, String haUserId, Timestamp termDateSta, Timestamp termDataEnd, boolean tiDisposeKbn, boolean tiTakeoverFlg );
	
	/**
	 * 日付と処理区分を条件に件数を取得
	 * @param companyCd
	 * @param haUserId
	 * @param tiDate
	 * @param tiDisposeKbn
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"todo_info ti " +
			"WHERE " +
				"ti.company_cd = /*companyCd*/ " +
				"AND " +
				"ti.ha_user_id = /*haUserId*/ " +
				"AND " +
				"ti.ti_date = /*tiDate*/ " +
				"/*IF tiDisposeKbn != null*/AND ti.ti_dispose_kbn = /*tiDisposeKbn*//*END*/ "
			)
	@Arguments( { "companyCd", "haUserId", "tiDate", "tiDisposeKbn" })
	public BigDecimal selectCntByTiDateDisposeKbn( Integer companyCd, String haUserId, Timestamp tiDate, Boolean tiDisposeKbn );
	/**
	 * 販促ユーザIDにより取得(モバイル用)
	 * @param companyCd
	 * @param haUserId
	 * @return
	 * @author shimajiri
	 */
	@Sql(
			"SELECT * , " +
			"	CASE WHEN length( ti_text ) > 30 " +
			"	THEN substr( ti_text, 0, 30 ) || '...' " +
			"	ELSE ti_text " +
			"	END as tiTextLimitcut " +
			"FROM todo_info " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND ha_user_id = /*haUserId*/ " +
			"AND ti_dispose_kbn = false " +
			"AND ti_takeover_flg = false " +
			"AND to_char(ti_date,'yyyy/MM/dd') = /*date*/ " +
			"ORDER BY ti_date,ti_disp_order DESC "
	)
	@Arguments({"companyCd","haUserId","date"})
	public List<TodoInfoDto> selectByHaUserMob(Integer companyCd,String haUserId,String date);

	/**
	 * ToDo他人表示用（モバイル）
	 * @author shimajiri;2010/05/19
	 * @param companyCd
	 * @param haUserId
	 * @param tiDate
	 * @param tiOpenKbn
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	ti.*, " +
			"CASE " + 
			"	WHEN length( ti.ti_text ) > 15 " +
			"	THEN substr( ti.ti_text, 0, 15 ) || '...' " +
			"	ELSE ti.ti_text " +
			"	END as tiTextLimitcut, " +
			"CASE " + 
			"	WHEN ti.ti_dispose_kbn = false " +
			"	THEN '未処理' " +
			"	ELSE '処理済' " +
			"	END as tiDisposeKbnStr " +
			"FROM todo_info ti " +
			"WHERE ti.company_cd = /*companyCd*/ " +
			"AND ti.ha_user_id = /*haUserId*/ " +
			"AND ti.ti_date = /*tiDate*/ " +
			"/*IF tiOpenKbn != null*/AND ti.ti_open_kbn = /*tiOpenKbn*//*END*/ " +
			"ORDER BY ti.ti_disp_order asc, ti.ti_id asc "
	)
	@Arguments( { "companyCd", "haUserId", "tiDate" ,"tiOpenKbn"})
	public List<TodoInfoDto> selectByHaOtherUserMob( Integer companyCd, String haUserId, Date tiDate ,String tiOpenKbn);
	
/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("tiId")
	public int insert(TodoInfoDto dto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(TodoInfoDto dto);
	
	/**
	 * 処理区分更新
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"UPDATE " +
				"todo_info " +
			"SET " +
				"ti_dispose_kbn = /*disposeKbn*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserId*/ " +
				"AND " +
				"ti_id = /*tiId*/ " +
				"AND " +
				"upd_date = /*timestamp*/ "
			)
	@Arguments({ "companyCd", "haUserId", "tiId", "disposeKbn", "timestamp" })
	public int updateDisposeKbn( Integer companyCd, String haUserId, BigDecimal tiId, boolean disposeKbn, Timestamp timestamp );
	
	/**
	 * 画面入力された値で更新
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"UPDATE " +
				"todo_info " +
			"SET " +
				"ti_important_kbn = /*tiImportantKbn*/, " +
				"ti_text = /*tiText*/, " +
				"ti_action_kbn = /*tiActionKbn*/, " +
				"ti_meeting_person_kbn = /*tiMeetingPersonKbn*/, " +
				"ti_meeting_kokyaku_cd = /*tiMeetingKokyakuCd*/, " +
				"ti_meeting_person = /*tiMeetingPerson*/, " +
				"ti_open_kbn = /*tiOpenKbn*/, " +
				"ti_alert_kbn = /*tiAlertKbn*/, " +
				"upd_user = /*updUser*/, " +
				"upd_date = /*updDate*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserId*/ " +
				"AND " +
				"ti_id = /*tiId*/ " +
				"AND " +
				"upd_date = /*timestamp*/ "
			)
	@Arguments({ 
		"companyCd", "haUserId", "tiId", "tiImportantKbn", "tiText", "tiActionKbn", 
		"tiMeetingPersonKbn", "tiMeetingKokyakuCd", "tiMeetingPerson", "tiOpenKbn", "tiAlertKbn", 
		"updUser", "updDate", "timestamp" })
	public int updateByInputData( 
			Integer companyCd, String haUserId, BigDecimal tiId, 
			String tiImportantKbn, String tiText, String tiActionKbn, 
			String tiMeetingPersonKbn, Integer tiMeetingKokyakuCd, String tiMeetingPerson,
			String tiOpenKbn, boolean tiAlertKbn,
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
	public int delete(TodoInfoDto dto);

	/**
	 * 削除
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"DELETE FROM " +
				"todo_info " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserId*/ " +
				"AND " +
				"ti_id = /*tiId*/ " +
				"AND " +
				"upd_date = /*timestamp*/ "
			)
	@Arguments({ "companyCd", "haUserId", "tiId", "timestamp" })
	public int deleteToDoInfo( Integer companyCd, String haUserId, BigDecimal tiId, Timestamp timestamp );
}
