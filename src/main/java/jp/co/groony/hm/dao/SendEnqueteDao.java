/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;

import jp.co.groony.hm.dto.SendEnqueteDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * アンケート通知メール配信TBL
 * @author T.Anzawa
 *
 */
@S2Dao(bean=SendEnqueteDto.class)
public interface SendEnqueteDao {

	/**
	 * @return
	 */
	public SendEnqueteDto[] selectAll();

	/**
	 * @param enqNo
	 * @return
	 */
	@SqlFile
	@Arguments({"companyCd", "enqNo"})
	public SendEnqueteDto selectById(Integer companyCd, Integer enqNo);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(SendEnqueteDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(SendEnqueteDto dto);

	/**
	 * 配信ステータスの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_enquete SET senq_send_status=/*senqSendStatus*/ WHERE company_cd=/*companyCd*/ and enq_no=/*enqNo*/")
	@Arguments( {"companyCd", "enqNo", "senqSendStatus"})
	public int updateSenqSendStatus(Integer companyCd, Integer enqNo, String senqSendStatus);

	/**
	 * 配信予定数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_enquete SET senq_send_allcnt=/*senqSendAllCnt*/, upd_user=/*updUser*/ WHERE company_cd=/*companyCd*/ and enq_no=/*enqNo*/")
	@Arguments( {"companyCd", "enqNo", "senqSendAllCnt", "updUser"})
	public int updateSenqSendAllCnt(Integer companyCd, Integer enqNo, int senqSendAllCnt, String updUser);

	/**
	 * 送信済み件数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_enquete SET senq_send_cnt=/*senqSendCnt*/, upd_user=/*updUser*/ WHERE company_cd=/*companyCd*/ and enq_no=/*enqNo*/")
	@Arguments( {"companyCd", "enqNo", "senqSendCnt", "updUser"})
	public int updateSenqSendCnt(Integer companyCd, Integer senqNo, int senqSendCnt, String updUser);

	/**
	 * 配信日時の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_enquete SET senq_send_datetime=/*senqSendDatetime*/, upd_user=/*updUser*/ WHERE company_cd=/*companyCd*/ and enq_no=/*enqNo*/")
	@Arguments( {"companyCd", "enqNo", "senqSendDatetime", "updUser"})
	public int updateSenqSendDatetime(Integer companyCd, Integer enqNo, Timestamp senqSendDatetime, String updUser);

	/**
	 * 送信エラー件数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_enquete SET senq_send_errcnt=/*senqSendErrCnt*/, upd_user=/*updUser*/ WHERE company_cd=/*companyCd*/ and enq_no=/*enqNo*/")
	@Arguments( {"companyCd", "enqNo", "senqSendErrCnt", "updUser"})
	public int updateSenqSendErrCnt(Integer companyCd, Integer enqNo, int senqSendErrCnt, String updUser);

	/**
	 * 配信アンケート-送信エラー件数の更新（インクリメント）
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_enquete SET senq_send_errcnt=senq_send_errcnt+1 WHERE company_cd=/*companyCd*/ and enq_no=/*enqNo*/")
	@Arguments( {"companyCd", "enqNo"})
	public int updateInclimentSenqSendErrCnt(Integer companyCd, Integer enqNo);

	/**
	 * ダイナミックタスクIDの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_enquete SET senq_dtask_id=/*senqDTaskId*/, upd_user=/*updUser*/ WHERE company_cd=/*companyCd*/ and enq_no=/*enqNo*/")
	@Arguments( {"companyCd", "enqNo", "senqDTaskId", "updUser"})
	public int updateSenqDTaskId(Integer companyCd, Integer enqNo, Integer senqDTaskId, String updUser);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(SendEnqueteDto dto);

}
