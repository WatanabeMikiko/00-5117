package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.AfterFollowMailSendDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * アフターフォローメール送信リストDAO
 * @author kakuta
 *
 */
@S2Dao(bean=AfterFollowMailSendDto.class)
public interface AfterFollowMailSendDao {

	/**
	 * @author kakuta
	 *
	 * @return
	 */
	public AfterFollowMailSendDto[] selectAll();

	/**
	 * @author kakuta
	 *
	 * @param afterFollowMailSendTempDto
	 * @return
	 */
	@Arguments({ "afm_no", "kokyaku_cd" })
	public AfterFollowMailSendDto selectById(Integer afmNo, Integer kokyakuCd);
	/**
	 * メルマガ送信対象の件数取得（待ちドメインの携帯ユーザのみ）
	 * @param companyCd
	 * @param smgNo
	 * @param carrDomain
	 */
	@Sql(
		"SELECT COUNT(1) " +
		"FROM ( " +
			"SELECT afms.* " +
			"FROM after_follow_mail_send afms " +
			"WHERE afms.company_cd = /*companyCd*/ " +
			"AND afms.afm_no = /*afmNo*/ " +
			"AND afms.send_status != '1' " +
			"AND afms.send_proc = false ) afms " +
		"INNER JOIN ( " +
			"SELECT * " +
			"FROM kokyaku k " +
			"WHERE k.company_cd = /*companyCd*/ ) k " +
			"ON afms.kokyaku_cd = k.kokyaku_cd "
		)
	@Arguments( {"companyCd", "afmNo"})
	public Integer selSendTargetCount(Integer companyCd, Integer afmNo);

	/**
	 * アフターフォローメール送信対象の取得（待ちドメインの携帯ユーザのみ）
	 * @param companyCd
	 * @param smgNo
	 * @param carrDomain
	 * @param dispCntFrom
	 * @param dispCnt
	 */
	@Sql(
		"SELECT *, " +
			"k.kya_mail_address AS kyaMailAddress, " +
			"k.kya_name AS kyaName, " +
			"k.kya_pass AS kyaPass " +
		"FROM ( " +
			"SELECT afms.* " +
			"FROM after_follow_mail_send afms " +
			"WHERE afms.company_cd = /*companyCd*/ " +
			"AND afms.afm_no = /*afmNo*/ " +
			"AND substr(afms.mail_address, strpos(mail_address, '@')+1, 50) = /*carrDomain*/ " +
			"AND afms.send_status != '1' " +
			"AND afms.send_proc = false ) afms " +
		"INNER JOIN ( " +
			"SELECT * " +
			"FROM kokyaku k " +
			"WHERE k.company_cd = /*companyCd*/ AND k.afmail_flg = true ) k " +
			"ON afms.kokyaku_cd = k.kokyaku_cd " +
			"ORDER BY afms.kokyaku_cd " +
			"OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/"
		)
	@Arguments( {"companyCd", "afmNo", "carrDomain", "dispCntFrom", "dispCnt"})
	public List<AfterFollowMailSendDto> selSendTargetWaitCareer(Integer companyCd, Integer afmNo, String carrDomain, Integer dispCntFrom, Integer dispCnt);

	/**
	 * アフターフォローメール送信対象の取得（待ちドメインの携帯ユーザ以外）
	 * @param companyCd
	 * @param smgNo
	 * @param dispCntFrom
	 * @param dispCnt
	 */
	@Sql(
		"SELECT *, " +
			"k.kya_mail_address AS kyaMailAddress, " +
			"k.kya_name AS kyaName, " +
			"k.kya_pass AS kyaPass " +
		"FROM ( " +
			"SELECT afms.* " +
			"FROM after_follow_mail_send afms " +
			"WHERE afms.company_cd = /*companyCd*/ " +
			"AND afms.afm_no = /*afmNo*/ " +
			"AND substr(afms.mail_address, strpos(mail_address, '@')+1, 50) " +
				"not in (select item_cd from hanyou_mast where hanyou_cd = '0000000063') " +
			"AND afms.send_status != '1' " +
			"AND afms.send_proc = false ) afms " +
		"INNER JOIN ( " +
			"SELECT * " +
			"FROM kokyaku k " +
			"WHERE k.company_cd = /*companyCd*/ AND k.afmail_flg = true ) k " +
			"ON afms.kokyaku_cd = k.kokyaku_cd " +
			"ORDER BY afms.kokyaku_cd " +
			"OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/"
		)
	@Arguments( {"companyCd", "afmNo", "dispCntFrom", "dispCnt"})
	public List<AfterFollowMailSendDto> selSendTargetNoWaitCareer(Integer companyCd, Integer afmNo, Integer dispCntFrom, Integer dispCnt);

	/**
	 * アフターフォローメール送信対象の件数取得（待ちドメインの携帯ユーザのみ）
	 * @param companyCd
	 * @param smgNo
	 * @param carrDomain
	 */
	@Sql(
		"SELECT COUNT(1) " +
		"FROM ( " +
			"SELECT afms.* " +
			"FROM after_follow_mail_send afms " +
			"WHERE afms.company_cd = /*companyCd*/ " +
			"AND afms.afm_no = /*afmNo*/ " +
			"AND substr(afms.mail_address, strpos(mail_address, '@')+1, 50) = /*carrDomain*/ " +
			"AND afms.send_status != '1' " +
			"AND afms.send_proc = false ) afms " +
		"INNER JOIN ( " +
			"SELECT * " +
			"FROM kokyaku k " +
			"WHERE k.company_cd = /*companyCd*/ AND k.afmail_flg = true ) k " +
			"ON afms.kokyaku_cd = k.kokyaku_cd "
		)
	@Arguments( {"companyCd", "afmNo", "carrDomain"})
	public Integer selSendTargetWaitCareerCount(Integer companyCd, Integer afmNo, String carrDomain);

	/**
	 * アフターフォローメール送信対象の件数取得（待ちドメインの携帯ユーザ以外）
	 * @param companyCd
	 * @param smgNo
	 */
	@Sql(
		"SELECT COUNT(1) " +
		"FROM ( " +
			"SELECT afms.* " +
			"FROM after_follow_mail_send afms " +
			"WHERE afms.company_cd = /*companyCd*/ " +
			"AND afms.afm_no = /*afmNo*/ " +
			"AND substr(afms.mail_address, strpos(mail_address, '@')+1, 50) " +
				"not in (select item_cd from hanyou_mast where hanyou_cd = '0000000063') " +
			"AND afms.send_status != '1' " +
			"AND afms.send_proc = false ) afms " +
		"INNER JOIN ( " +
			"SELECT * " +
			"FROM kokyaku k " +
			"WHERE k.company_cd = /*companyCd*/ AND k.afmail_flg = true ) k " +
			"ON afms.kokyaku_cd = k.kokyaku_cd "
		)
	@Arguments( {"companyCd", "afmNo"})
	public Integer selSendTargetNoWaitCareerCount(Integer companyCd, Integer afmNo);

	/**
	 * MESSAGE-IDから参照
	 * @param mailAddress
	 * @param messageId
	 * @return
	 */
	@Sql("SELECT * from after_follow_mail_send where message_id=/*messageId*/ AND mail_address=/*mailAddress*/")
	@Arguments( { "mailAddress", "messageId" })
	public AfterFollowMailSendDto selectByMessageId(String mailAddress, String messageId);

	/**
	 * @author kakuta
	 *
	 * @param afterFollowMailSendDto
	 * @return
	 */
	public int insert(AfterFollowMailSendDto afterFollowMailSendDto);

	/**
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param afmNo
	 * @param sessionId
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"INSERT INTO after_follow_mail_send " +
			"(afm_no, kokyaku_cd, company_cd, reg_user, reg_date, upd_user, upd_date) " +
		"SELECT " +
			"/*afmNo*/, kokyaku_cd, /*companyCd*/, /*haUserId*/, current_timestamp, /*haUserId*/, current_timestamp " +
		"FROM after_follow_mail_send_temp " +
		"WHERE session_id = /*sessionId*/ "
		)
	@Arguments( {"companyCd", "afmNo", "sessionId", "haUserId"})
	public int insertTempData(Integer companyCd, Integer afmNo, String sessionId, String haUserId);

	/**
	 * @author kakuta
	 *
	 * @param afterFollowMailSendDto
	 * @return
	 */
	public int update(AfterFollowMailSendDto afterFollowMailSendDto);

	/**
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param afmNo
	 * @param kokyakuCd
	 * @param sendStatus
	 * @param mailAddress
	 * @param messageId
	 * @param batchSystemUserid
	 * @return
	 */
	@Sql(
		"UPDATE after_follow_mail_send afms " +
		"SET mail_address=( " +
				"SELECT k.kya_mail_address " +
				"FROM kokyaku k " +
				"WHERE k.company_cd = /*companyCd*/ " +
				"AND k.kokyaku_cd = afms.kokyaku_cd ), " +
			"upd_user = /*batchSystemUserid*/, " +
			"upd_date = current_timestamp " +
		"WHERE afm_no = /*afmNo*/ " +
		"AND company_cd = /*companyCd*/ "
		)
	@Arguments( {"companyCd", "afmNo", "batchSystemUserid"})
	public int updateMailAddress(Integer companyCd, Integer afmNo, String batchSystemUserid);

	/**
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param afmNo
	 * @param kokyakuCd
	 * @param sendStatus
	 * @param mailAddress
	 * @param messageId
	 * @param batchSystemUserid
	 * @return
	 */
	@Sql(
		"UPDATE after_follow_mail_send " +
		"SET send_status = /*sendStatus*/, " +
			"send_datetime = current_timestamp, " +
			"message_id = /*messageId*/, " +
			"upd_user = /*batchSystemUserid*/, " +
			"upd_date = current_timestamp " +
		"WHERE afm_no = /*afmNo*/ " +
		"AND kokyaku_cd = /*kokyakuCd*/ " +
		"AND company_cd = /*companyCd*/ "
		)
	@Arguments( {"companyCd", "afmNo", "kokyakuCd", "sendStatus", "messageId", "batchSystemUserid"})
	public int updateSendStatus(Integer companyCd, Integer afmNo, Integer kokyakuCd,
			String sendStatus, String messageId, String batchSystemUserid);

	/**
	 * @author kakuta
	 *
	 * @param afmNo
	 * @param kokyakuCd
	 * @param companyCd
	 * @param sendProc
	 * @return
	 */
	@Sql(
		"UPDATE after_follow_mail_send " +
		"SET send_proc = /*sendProc*/ " +
		"WHERE afm_no = /*afmNo*/ " +
		"/*IF kokyakuCd != null*/ AND kokyaku_cd = /*kokyakuCd*/ /*END*/ " +
		"AND company_cd = /*companyCd*/ "
		)
	@Arguments( {"afmNo", "kokyakuCd", "companyCd", "sendProc"})
	public void updateSendProc(Integer afmNo, Integer kokyakuCd, Integer companyCd, boolean sendProc);

	/**
	 * MESSAGE-ID、メールアドレスによるステータスの更新
	 * ※排他制御はかかりません。
	 * @param sendStatus
	 * @param mailAddress
	 * @param messageId
	 * @param updUser
	 * @return
	 */
	@Sql(
			"UPDATE after_follow_mail_send " +
			"SET send_status=/*sendStatus*/, upd_user=/*updUser*/ " +
			"WHERE message_id=/*messageId*/ AND mail_address=/*mailAddress*/ "
		)
	@Arguments( {"sendStatus", "mailAddress", "messageId", "updUser"})
	public int updateSendStatusByMessageId(String sendStatus, String mailAddress, String messageId, String updUser);

	/**
	 * @author kakuta
	 *
	 * @param afterFollowMailSendDto
	 * @return
	 */
	public int delete(AfterFollowMailSendDto afterFollowMailSendDto);

}
