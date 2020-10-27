/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DynamicTaskDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * @author Administrator
 *
 */
@S2Dao(bean=DynamicTaskDto.class)
public interface DynamicTaskDao {

	/**
	 * @return
	 */
	@SqlFile
	public List<DynamicTaskDto> selectAll();

	/**
	 * @param dtaskId
	 * @return
	 */
	@SqlFile
	@Arguments("dtask_id")
	public DynamicTaskDto selectById(Integer dtaskId);

	/**
	 * 未終了の全タスク情報取得
	 * @return
	 */
	@Sql(
		"SELECT " +
			"*," +
			"GET_ITEM_NAME('" + HmConst.HCD_DT_CTRL_CD + "', dt_control_cd) AS dtControlCdName," +
			"GET_ITEM_NAME('" + HmConst.HCD_DT_STS + "', dt_status) AS dtStatusName " +
		"FROM dynamic_task " +
		"WHERE " +
			"dt_status != '" + HmConst.TK_STS_END + "' AND " +
			"dt_status != '" + HmConst.TK_STS_STOPEND + "' AND " +
			"dt_status != '" + HmConst.TK_STS_ERREND + "' " +
		"ORDER BY function_id,company_cd,reg_date")
	public List<DynamicTaskDto> selectAllNotEnd();

	/**
	 * 実行中の全タスク情報取得
	 * @return
	 */
	@Sql(
		"SELECT " +
			"* " +
		"FROM dynamic_task " +
		"WHERE " +
			"dt_status = '" + HmConst.TK_STS_TIMER_BOOT + "' OR " +
			"dt_status = '" + HmConst.TK_STS_NONDELAY_BOOT + "' " +
		"ORDER BY function_id,company_cd,reg_date")
	public List<DynamicTaskDto> selectAllRunningTask();

	/**
	 * 指定したファンクションの情報取得
	 * @return
	 */
	@Sql(
		"SELECT " +
			"* " +
		"FROM " +
			"dynamic_task " +
		"WHERE " +
			"FUNCTION_ID = /*fId*/ "
		)
	public List<DynamicTaskDto> selectByFunctionId( String fId );

	/**
	 * 指定したファンクションの情報取得
	 * @return
	 */
	@Sql(
		"SELECT " +
			"* " +
		"FROM " +
			"dynamic_task " +
		"WHERE " +
			"FUNCTION_ID = /*fId*/ " +
		"AND dt_status = /*dtSts*/ "
		)
	@Arguments( { "fId","dtSts" })
	public List<DynamicTaskDto> selectByFidDsts( String fId , String dtSts);

	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("dtaskId")
	public int insert(DynamicTaskDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(DynamicTaskDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(DynamicTaskDto dto);

	/**
	 * 終了タスクのクリーン
     * タスクステータスが[終了(正常)][終了(停止指示)][終了(エラー)]で
     * 指定日時が登録されているものは指定日時が保存期間を超えているデータ、
     * 指定日時が登録されていないものは登録日時が保存期間を超えているデータ
     * を削除する
	 * @param String maintainPeriod : 保存期間
	 */
	@SqlFile
	@Arguments("maintainPeriod")
	public int deleteClean(String maintainPeriod);

	/**
	 * ダイナミックタスクIDシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('dynamic_task_dtask_id_seq') AS SEQ")
	public int getCurrvalDTaskIdSeq();

	/**
	 * 一週間以内に登録されたタスク、起動日が未来日のタスク
	 * @return
	 */
	@Sql(
		"SELECT * FROM dynamic_task" +
		" WHERE " +
			"(to_char(upd_date, 'yyyymmdd') >= to_char(current_timestamp + '-1 weeks', 'yyyymmdd') " +
			"or dt_specified_time >= to_char(current_timestamp, 'yyyy/mm/dd hh24:mi')) " +
		"/*IF filterCompanyCd!=null*/AND company_cd = /*filterCompanyCd*/ /*END*/" +
		"/*IF filterControlCd!=null*/AND dt_control_cd = /*filterControlCd*/ /*END*/" +
		"/*IF filterStatus!=null*/AND dt_status = /*filterStatus*/ /*END*/" +
		"ORDER BY function_id,company_cd,reg_date")
	@Arguments({"filterCompanyCd", "filterControlCd", "filterStatus"})
	public List<DynamicTaskDto> selectWeekTaskList(Integer filterCompanyCd, String filterControlCd, String filterStatus);

	/**
	 * 実行中のダイナミックタスクを取得
	 * タスクは会社、店舗で1件のみ実行されるように制御する
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param functionId 機能ID
	 * @return
	 */
	@Sql(
		"select * from dynamic_task " +
		"where " +
		"function_id = /*functionId*/ " +
		"and company_cd = /*companyCd*/ " +
		"and (dt_status = '" + HmConst.TK_STS_INIT + "' or dt_status = '" + HmConst.TK_STS_TIMER_BOOT + "' or dt_status = '" + HmConst.TK_STS_NONDELAY_BOOT + "') " +
		"and dt_param2 = /*officeCd*/ " +
		"order by dtask_id desc limit 1"

		)
	@Arguments({"companyCd", "officeCd", "functionId"})
	public DynamicTaskDto selectExecDTask(Integer companyCd, String officeCd, String functionId);

	/**
	 * 最後に実行されたダイナミックタスク
	 * @param companyCd
	 * @param officeCd
	 * @param exTaskId 除外タスクID
	 * @param functionId 機能ID
	 * @return
	 */
	@Sql(
		"select * from dynamic_task " +
		"inner join rezept_import_kokyaku_csv imp " +
		"on (imp.company_cd = dynamic_task.company_cd and trim(to_char(imp.office_cd, '99999999999')) = dynamic_task.dt_param2 and imp.dtask_id = dynamic_task.dtask_id) " +
		"where " +
		"dynamic_task.function_id = /*functionId*/ " +
		"and dynamic_task.company_cd = /*companyCd*/ " +
		"and dynamic_task.dt_param2 = /*officeCd*/ " +
		"and dynamic_task.dt_specified_time is null " +
		"/*IF exTaskId != null*/and dynamic_task.dtask_id != /*exTaskId*//*END*/ " +
		"order by dynamic_task.dtask_id desc limit 1"

		)
	@Arguments({"companyCd", "officeCd", "exTaskId", "functionId"})
	public DynamicTaskDto selectLastExecDTask(Integer companyCd, String officeCd, Integer exTaskId, String functionId);
}
