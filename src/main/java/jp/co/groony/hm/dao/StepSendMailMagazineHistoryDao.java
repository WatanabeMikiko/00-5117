/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.dto.StepSendMailMagazineHistoryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=StepSendMailMagazineHistoryDto.class)
public interface StepSendMailMagazineHistoryDao {

	/**
	 * @return
	 */
	public StepSendMailMagazineHistoryDto[] selectAll();

	/**
	 * @param stmgNo
	 * @param stmgSendDatetime
	 * @return
	 */
	@Arguments({ "stmg_no", "stmg_send_datetime" })
	public StepSendMailMagazineHistoryDto selectById(Integer stmgNo,
			Timestamp stmgSendDatetime);

	/**
	 * @param stepSendMailMagazineHistoryDto
	 * @return
	 */
	public int insert(
			StepSendMailMagazineHistoryDto stepSendMailMagazineHistoryDto);

	/**
	 * @param stepSendMailMagazineHistoryDto
	 * @return
	 */
	public int update(
			StepSendMailMagazineHistoryDto stepSendMailMagazineHistoryDto);

	/**
	 * @param stepSendMailMagazineHistoryDto
	 * @return
	 */
	public int delete(
			StepSendMailMagazineHistoryDto stepSendMailMagazineHistoryDto);

	/**
	 * エラー件数、ステータスの更新
	 *
	 * @param
	 * @return
	 */
	@Sql(
		"UPDATE step_send_mail_magazine_history SET stmg_send_status=/*stmgSendStatus*/, stmg_send_errcnt=stmg_send_errcnt+1, " +
		"upd_user=/*updUser*/ WHERE company_cd=/*companyCd*/ and stmg_no=/*stmgNo*/ and to_char(stmg_send_datetime, 'yyyy/mm/dd HH24:MI:SS') = /*stmgSendDatetime*/"
		)
	@Arguments( {"companyCd", "stmgNo", "stmgSendDatetime", "stmgSendStatus", "updUser"})
	public int updateStatusStmgSendErrCnt(Integer companyCd, Integer stmgNo, String stmgSendDatetime, String stmgSendStatus, String updUser);

	/**
	 * 配信日時リストの取得
	 *
	 * @param stmgNo
	 * @return
	 */
	@Sql(
		"select " +
        "to_char(stmg_send_datetime, 'yyyy/mm/dd HH24:MI') as label, " +
        "to_char(stmg_send_datetime, 'yyyy/mm/dd HH24:MI:SS') as value " +
        "from step_send_mail_magazine_history where stmg_no = /*stmgNo*/ " +
        "order by stmg_send_datetime desc"
		)
	@Arguments( {"stmgNo"})
	public List<Map> selectStmgSendDatetimeList(Integer stmgNo);

	/**
	 * 配信日時により履歴の取得
	 *
	 * @param stmgNo
	 * @param stmgSendDatetime
	 * @return
	 */
	@Sql(
		"select *, " +
        "GET_ITEM_NAME('0000000011'/* HmConst.HCD_SEND_STATUS*/, stmg_send_status) AS stmgSendStatusName " +
		"from step_send_mail_magazine_history where stmg_no = /*stmgNo*/ and to_char(stmg_send_datetime, 'yyyy/mm/dd HH24:MI:SS') = /*stmgSendDatetime*/"
		)
	@Arguments( {"stmgNo", "stmgSendDatetime"})
	public StepSendMailMagazineHistoryDto selectByStmgNoStmgSendDatetime(Integer stmgNo, String stmgSendDatetime);

	/**
	 * 再送-ダイナミックタスクIDの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql(
		"UPDATE step_send_mail_magazine_history SET stmg_re_sending_dtask_id=/*smgDTaskId*/, upd_user=/*updUser*/ " +
		"WHERE company_cd=/*companyCd*/ AND stmg_no=/*stmgNo*/ and to_char(stmg_send_datetime, 'yyyy/mm/dd HH24:MI:SS') = /*stmgSendDatetime*/"
		)
	@Arguments( {"companyCd", "stmgNo", "smgDTaskId", "updUser", "stmgSendDatetime"})
	public int updateStmgReSendingDtaskId(Integer companyCd, Integer stmgNo, Integer smgDTaskId, String updUser, String stmgSendDatetime);

	/**
	 * 配信メルマガ-配信ステータスの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql(
		"UPDATE step_send_mail_magazine_history SET stmg_send_status=/*stmgSendStatus*/ " +
		"WHERE company_cd=/*companyCd*/ AND stmg_no=/*stmgNo*/ and to_char(stmg_send_datetime, 'yyyy/mm/dd HH24:MI:SS') = /*stmgSendDatetime*/"
		)
	@Arguments( {"companyCd", "stmgNo", "stmgSendStatus", "stmgSendDatetime"})
	public int updateStmgSendStatus(Integer companyCd, Integer stmgNo, String stmgSendStatus, String stmgSendDatetime);

	/**
	 * 配信メルマガ-送信エラー件数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql(
		"UPDATE step_send_mail_magazine_history SET stmg_send_errcnt=/*smgSendErrCnt*/ " +
		"WHERE company_cd=/*companyCd*/ and stmg_no=/*stmgNo*/ and to_char(stmg_send_datetime, 'yyyy/mm/dd HH24:MI:SS') = /*stmgSendDatetime*/"
		)
	@Arguments( {"companyCd", "stmgNo", "smgSendErrCnt", "stmgSendDatetime"})
	public int updateSmgSendErrCnt(Integer companyCd, Integer stmgNo, int smgSendErrCnt, String stmgSendDatetime);

	/**
	 * 誕生月メール以外の2週間前データを削除
	 *
	 * @return
	 */
	@Sql(
        "delete from step_send_mail_magazine_history " +
        "where stmg_step_item_cd != 1 and to_char(stmg_send_datetime, 'yyyymmdd') < to_char(current_timestamp + '-14 days', 'yyyymmdd')"
		)
	public int deleteAfter2weeksExceptBirthdayMail();

	/**
	 * 配信中ならばtrue
	 *
	 * @param stmgNo
	 * @return
	 */
	@Sql(
        "select " +
        "case " +
        "when count(1) > 0 then true " +
        "else false " +
        "end " +
        "from step_send_mail_magazine_history where stmg_no = /*stmgNo*/ " +
        "and (stmg_send_status = /* HmConst.SMG_SEND_STATUS_IN*/'2' or stmg_send_status = /* HmConst.SMG_SEND_STATUS_INRE*/'4')"
		)
	@Arguments( {"stmgNo"})
	public boolean selectExecMailSend(Integer stmgNo);

	/**
	 * ステップメール番号による削除
	 *
	 * @return
	 */
	@Sql(
        "delete from step_send_mail_magazine_history where stmg_no = /*stmgNo*/"
		)
	@Arguments( {"stmgNo"})
	public int deleteByStmgNo(Integer stmgNo);

}
