/**
 * 
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.AfterFollowMailDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * アフターフォローメールDAO
 * @author kakuta
 *
 */
@S2Dao(bean=AfterFollowMailDto.class)
public interface AfterFollowMailDao {

	/**
	 * @author kakuta
	 * 
	 * @return
	 */
	public AfterFollowMailDto[] selectAll();

	/**
	 * @author kakuta
	 * 
	 * @param afmNo
	 * @return
	 */
	@Arguments("afm_no")
	public AfterFollowMailDto selectById(Integer afmNo);

	/**
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param afmNo
	 * @return AfterFollowMailDto
	 */
	@Sql(
			"SELECT * " +
			"FROM after_follow_mail afm " +
			"WHERE afm.company_cd = /*companyCd*/ " +
			"AND afm.afm_no = /*afmNo*/"
		)
	@Arguments({"companyCd", "afmNo"})
	public AfterFollowMailDto selectByCompanyCdAfmNo(Integer companyCd, Integer afmNo);

	/**
	 * @author kakuta
	 * 
	 * @param companyCd			会社コード
	 * @param afmTitle			タイトル
	 * @param sendDatetimeFrom	送信日（FROM）
	 * @param sendDatetimeTo	送信日（TO）
	 * @return
	 */
	@Sql(
			"SELECT COUNT(1) " +
			"FROM after_follow_mail afm " +
			"WHERE afm.company_cd = /*companyCd*/ " +
			"/*IF afmTitle!=null*/AND afm_title LIKE '%' || /*afmTitle*/ || '%'/*END*/ " +
			"/*IF sendDatetimeFrom!=null*/AND DATE_TRUNC('day', send_datetime) >= /*sendDatetimeFrom*//*END*/ " +
			"/*IF sendDatetimeTo!=null*/AND DATE_TRUNC('day', send_datetime) <= /*sendDatetimeTo*//*END*/ "
		)
	@Arguments({"companyCd", "afmTitle", "sendDatetimeFrom", "sendDatetimeTo"})
	public int selCntBySchKey(
			Integer companyCd, String afmTitle, Timestamp sendDatetimeFrom, Timestamp sendDatetimeTo);

	/**
	 * @author kakuta
	 * 
	 * @param companyCd			会社コード
	 * @param afmTitle			タイトル
	 * @param sendDatetimeFrom	送信日（FROM）
	 * @param sendDatetimeTo	送信日（TO）
	 * @param sortType			ソート条件
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(
			"SELECT afm.*, " +
				"GET_ITEM_NAME('0000000098'/* HmConst.HCD_SEND_STATUS*/, afm.send_status) AS sendStatusName, " +
				"hu.ha_user_name as reg_user_name " +
			"FROM after_follow_mail afm " +
			"LEFT JOIN hansoku_user hu " +
			"ON afm.company_cd = hu.company_cd " +
			"AND afm.reg_user = hu.ha_user_id " +
			"WHERE afm.company_cd = /*companyCd*/ " +
			"/*IF afmTitle!=null*/AND afm_title LIKE '%' || /*afmTitle*/ || '%'/*END*/ " +
			"/*IF sendDatetimeFrom!=null*/AND DATE_TRUNC('day', send_datetime) >= /*sendDatetimeFrom*//*END*/ " +
			"/*IF sendDatetimeTo!=null*/AND DATE_TRUNC('day', send_datetime) <= /*sendDatetimeTo*//*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_AFM_SENDDATE_ASC*/ ORDER BY send_datetime ASC, afm_title ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_AFM_SENDDATE_DESC*/ ORDER BY send_datetime DESC, afm_title ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_AFM_TITLE_ASC*/ ORDER BY afm_title ASC, send_datetime DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_AFM_TITLE_DESC*/ ORDER BY afm_title DESC, send_datetime DESC/*END*/ " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "
		)
	@Arguments({"companyCd", "afmTitle", "sendDatetimeFrom", "sendDatetimeTo", "sortType", "dispCntFrom", "dispCnt"})
	public List<AfterFollowMailDto> selPageBySchKey(
			Integer companyCd, String afmTitle, Timestamp sendDatetimeFrom, Timestamp sendDatetimeTo, 
			String sortType, int dispCntFrom, int dispCnt);

	/**
	 * @author kakuta
	 * 
	 * @param afterFollowMailDto
	 * @return
	 */
	@NoPersistentProperty("afmNo")
	public int insert(AfterFollowMailDto afterFollowMailDto);

	/**
	 * @author kakuta
	 * 
	 * @param afterFollowMailDto
	 * @return
	 */
	public int update(AfterFollowMailDto afterFollowMailDto);

	/**
	 * 本文、署名の更新
	 * ※排他制御はかかりません。
	 * @param afmNo   アフターフォローメール番号
	 * @param afmText 本文
	 * @param afmSign 署名
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"after_follow_mail " +
			"SET " +
				"afm_text = /*afmText*/, " +
				"afm_sign =/*afmSign*/ " +
			"WHERE afm_no = /*afmNo*/ "
		)
	@Arguments( {"afmNo", "afmText", "afmSign"})
	public int updateTextAndSign(Integer afmNo, String afmText, String afmSign);

	/**
	 * ダイナミックタスクIDの更新
	 * ※排他制御はかかりません。
	 * @param companyCd
	 * @param afmNo
	 * @param dtaskId
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"UPDATE after_follow_mail " +
			"SET dtask_id=/*dtaskId*/, " +
				"upd_user=/*haUserId*/, " +
				"upd_date=CURRENT_TIMESTAMP " +
			"WHERE company_cd=/*companyCd*/ " +
			"AND afm_no=/*afmNo*/ "
		)
	@Arguments({"companyCd", "afmNo", "dtaskId", "haUserId"})
	public int updateDtaskId(Integer companyCd, Integer afmNo, Integer dtaskId, String haUserId);

	/**
	 * 送信ステータスの更新
	 * ※排他制御はかかりません。
	 * @param companyCd 
	 * @param afmNo
	 * @param sendStatus
	 * @return
	 */
	@Sql(
			"UPDATE after_follow_mail " +
			"SET send_status=/*sendStatus*/, " +
				"upd_date=CURRENT_TIMESTAMP " +
			"WHERE company_cd=/*companyCd*/ " +
			"AND afm_no=/*afmNo*/ "
		)
	@Arguments({"companyCd", "afmNo", "sendStatus"})
	public void updateSendStatus(Integer companyCd, Integer afmNo, String sendStatus);

	/**
	 * 送信ステータスの更新
	 * ※排他制御はかかりません。
	 * @param companyCd 
	 * @param afmNo
	 * @param sendDatetime
	 * @return
	 */
	@Sql(
			"UPDATE after_follow_mail " +
			"SET send_datetime = /*sendDatetime*/, " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND afm_no = /*afmNo*/ "
		)
	@Arguments({"companyCd", "afmNo", "sendDatetime"})
	public void updateSendDatetime(Integer companyCd, Integer afmNo, Timestamp sendDatetime);

	/**
	 * 送信予定件数の更新
	 * ※排他制御はかかりません。
	 * @param companyCd 
	 * @param afmNo
	 * @param sendDatetime
	 * @return
	 */
	@Sql(
			"UPDATE after_follow_mail " +
			"SET send_allcnt = /*sendAllcnt*/, " +
				"upd_date = CURRENT_TIMESTAMP " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND afm_no = /*afmNo*/ "
		)
	@Arguments({"companyCd", "afmNo", "sendAllcnt"})
	public void updateSendAllcnt(Integer pCompanyCd, Integer pAfmNo, Integer sendAllcnt);

	/**
	 * 送信済み件数の更新
	 * ※排他制御はかかりません。
	 * @param companyCd 
	 * @param afmNo
	 * @param sendDatetime
	 * @return
	 */
	@Sql(
			"UPDATE after_follow_mail " +
			"SET send_cnt = /*sendCnt*/, " +
				"upd_date=CURRENT_TIMESTAMP " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND afm_no = /*afmNo*/ "
		)
	@Arguments({"companyCd", "afmNo", "sendCnt"})
	public void updateSendCnt(Integer pCompanyCd, Integer pAfmNo, int sendCnt);

	/**
	 * 送信エラー件数の更新
	 * ※排他制御はかかりません。
	 * @param companyCd 
	 * @param afmNo
	 * @param sendDatetime
	 * @return
	 */
	@Sql(
			"UPDATE after_follow_mail " +
			"SET send_errcnt = /*sendErrcnt*/, " +
				"upd_date=CURRENT_TIMESTAMP " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND afm_no = /*afmNo*/ "
		)
	@Arguments({"companyCd", "afmNo", "sendErrcnt"})
	public void updateSendErrcnt(Integer companyCd, Integer afmNo, Integer sendErrcnt);

	/**
	 * 配信ステータスの更新
	 * ※排他制御はかかりません。
	 * @param companyCd
	 * @param afmNo
	 * @param sendStatus
	 * @param updUser
	 * @return
	 */
	@Sql(
			"UPDATE after_follow_mail " +
			"SET send_status=/*sendStatus*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP " +
			"WHERE company_cd=/*companyCd*/ and afm_no=/*afmNo*/ "
		)
	@Arguments( {"companyCd", "afmNo", "sendStatus", "updUser"})
	public int updateSendStatus2(Integer companyCd, Integer afmNo, String sendStatus, String updUser);

	/**
	 * 送信エラー件数の更新（インクリメント）
	 * ※排他制御はかかりません。
	 * @param companyCd
	 * @param afmNo
	 * @param updUser
	 * @return
	 */
	@Sql(
			"UPDATE after_follow_mail " +
			"SET send_errcnt=send_errcnt+1, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP " +
			"WHERE company_cd=/*companyCd*/ and afm_no=/*afmNo*/ "
		)
	@Arguments( {"companyCd", "afmNo", "updUser"})
	public int updateInclimentSendErrCnt(Integer companyCd, Integer afmNo, String updUser);

	/**
	 * @author kakuta
	 * 
	 * @param afterFollowMailDto
	 * @return
	 */
	public int delete(AfterFollowMailDto afterFollowMailDto);
	
	/**
	 * アフターフォローメール番号カレントシーケンス取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('after_follow_mail_afm_no_seq') AS SEQ")
	public Integer getCurrvalAfmNoSeq();

}
