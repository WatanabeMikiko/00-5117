/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SendMgControlDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author Administrator
 *
 */
@S2Dao(bean=SendMgControlDto.class)
public interface SendMgControlDao {

	/**
	 * @return
	 */
	public List<SendMgControlDto> selectAll();

	/**
	 * @param smgNo
	 * @param kokyakuCd
	 * @return
	 */
	@Sql("SELECT * from send_mg_control where company_cd=/*companyCd*/ and smg_no=/*smgNo*/ and kokyaku_cd=/*kokyakuCd*/")
	@Arguments( { "companyCd", "smgNo", "kokyakuCd" })
	public SendMgControlDto selectById(Integer companyCd, Integer smgNo, Integer kokyakuCd);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(SendMgControlDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(SendMgControlDto dto);

	/**
	 * 送信ステータス、MESSAGE-IDと送信メールアドレスと送信日時の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_mg_control SET smc_message_id=/*smcMessageId*/, smc_send_status=/*smcSendStatus*/, smc_mail_address=/*smcMailAddress*/, smc_send_datetime=CURRENT_TIMESTAMP, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/ AND smg_no=/*smgNo*/ AND kokyaku_cd=/*kokyakuCd*/")
	@Arguments( {"companyCd", "smgNo", "kokyakuCd", "smcSendStatus", "smcMailAddress", "smcMessageId", "updUser"})
	public int updateSmcSendStatus(Integer companyCd, Integer smgNo, Integer kokyakuCd, String smcSendStatus, String smcMailAddress, String smcMessageId, String updUser);

	/**
	 * MESSAGE-ID、メールアドレスによるステータスの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE send_mg_control SET smc_send_status=/*smcSendStatus*/, upd_user=/*updUser*/ WHERE smc_message_id=/*smcMessageId*/ AND smc_mail_address=/*smcMailAddress*/")
	@Arguments( {"smcSendStatus", "smcMailAddress", "smcMessageId", "updUser"})
	public int updateSmcSendStatusByMessageId(String smcSendStatus, String smcMailAddress, String smcMessageId, String updUser);

	/**
	 * MESSAGE-IDから参照
	 * @param smcMailAddress
	 * @param smcMessageId
	 * @return
	 */
	@Sql("SELECT * from send_mg_control where smc_message_id=/*smcMessageId*/ AND smc_mail_address=/*smcMailAddress*/")
	@Arguments( { "smcMailAddress", "smcMessageId" })
	public SendMgControlDto selectByMessageId(String smcMailAddress, String smcMessageId);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(SendMgControlDto dto);

	/**
	 * @param smgNo
	 * @param kokyakuCd
	 * @return
	 */
	@Sql("DELETE FROM send_mg_control WHERE company_cd = /*companyCd*/ AND smg_no=/*smgNo*/")
	@Arguments( { "companyCd", "smgNo" })
	public int deleteBySmgNo(Integer companyCd, Integer smgNo);

	/**
	 * メルマガからの配信顧客登録
	 * @param smgNo
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
        "insert into send_mg_control (smg_no, kokyaku_cd, smc_mail_address, company_cd, smc_send_status, reg_user, reg_date, upd_user, upd_date) " +
        "select " +
        "/*smgNo*/, ko.kokyaku_cd, ko.kya_mail_address, ko.company_cd, /*sendStatus*/, /*userId*/, current_timestamp, /*userId*/, current_timestamp " +
        "from " +
        "( " +
        "select mg_no, kokyaku_cd, company_cd from mg_individual where company_cd = /*companyCd*/ and mg_no = /*mgNo*/ " +
        "union " +
        "select mg_no, kokyaku_cd, company_cd from mg_reader_byform where company_cd = /*companyCd*/ and mg_no = /*mgNo*/ " +
        ") mko, kokyaku ko " +
        "where " +
        "mko.company_cd = ko.company_cd " +
        "and mko.kokyaku_cd = ko.kokyaku_cd " +
        "and not exists " +
        "(select kokyaku_cd from mail_rejection_kokyaku mrej " +
        "where mrej.mg_no = mko.mg_no " +
        "and mrej.kokyaku_cd = mko.kokyaku_cd " +
        "and mrej.company_cd = mko.company_cd) " +
        "and ko.kya_mail_address is not null " +
        "and ko.mg_flg = true " +
        "and not exists " +
        "(select kokyaku_cd from send_mg_control " +
        "where smg_no = /*smgNo*/ and company_cd = /*companyCd*/ and kokyaku_cd = mko.kokyaku_cd) "
			)
	@Arguments( { "companyCd", "smgNo", "sendStatus", "userId", "mgNo"})
	public int insertByIndividualForm(Integer companyCd, Integer smgNo, String sendStatus, String userId, Integer mgNo);

}
