/**
 * 
 */
package jp.co.groony.hm.dao;

import java.sql.Date;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.AfterFollowMailSendTempDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * アフターフォローメール配信リストの一時テーブルDAO
 * @author kakuta
 *
 */
@S2Dao(bean=AfterFollowMailSendTempDto.class)
public interface AfterFollowMailSendTempDao {

	/**
	 * @author kakuta
	 * 
	 * @return
	 */
	public AfterFollowMailSendTempDto[] selectAll();

	/**
	 * セッションID・顧客コードをキーに取得
	 * @author kakuta
	 * 
	 * @param sessionId		セッションID
	 * @param kokyakuCd		顧客コード
	 * @return
	 */
	@Arguments({ "session_id", "kokyaku_cd" })
	public AfterFollowMailSendTempDto selectById(String sessionId,
			Integer kokyakuCd);

	/**
	 * セッションIDをキーに件数を取得
	 * @author kakuta
	 * 
	 * @param sessionId		セッションID
	 * @return
	 */
	@Sql(
			"SELECT COUNT(1) FROM after_follow_mail_send_temp WHERE session_id = /*sessionId*/ "
		)
	@Arguments({ "sessionId" })
	public int selectBySessionIdCount(String sessionId);

	/**
	 * @author kakuta
	 * 
	 * @param afterFollowMailSendTempDto
	 * @return
	 */
	public int insert(AfterFollowMailSendTempDto afterFollowMailSendTempDto);

	/**
	 * @author kakuta
	 * 
	 * @param sessionId セッションID
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo	店舗グループNo
	 * @param startDate		開始日
	 * @param endDate		終了日
	 * @param haUserId		販促ユーザID
	 * @param loginUserId	ログインユーザID
	 * @return
	 */
	@Sql(
			"INSERT INTO after_follow_mail_send_temp( " +
						"session_id, " +
						"kokyaku_cd, " +
						"reg_user, " +
						"reg_date, " +
						"upd_user, " +
						"upd_date) " +
			"SELECT /*sessionId*/ AS session_id, " +
					"k.kokyaku_cd, " +
					"/*loginUserId*/, "  +
					"current_timestamp, " +
					"/*loginUserId*/, " +
					"current_timestamp " +
			"FROM ( SELECT s.company_cd, s.sal_kaiin_no, " +
							"MIN(s.sal_open_date) AS first_date " +
					"FROM sales s " +
					"INNER JOIN tenpo_group_mapping tgm " +
					"ON s.company_cd = tgm.company_cd " +
					"AND s.office_cd = tgm.office_cd " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
					"WHERE s.company_cd = /*companyCd*/ " +
					"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					"AND s.sal_kaiin_no IS NOT NULL " +
					"GROUP BY s.company_cd, s.sal_kaiin_no ) s " +
			"INNER JOIN ( SELECT k.* " +
							"FROM kokyaku k " +
							"WHERE k.company_cd = /*companyCd*/ " +
							"AND kya_mail_address IS NOT NULL ) k " +
			"ON s.company_cd = k.company_cd " +
			"AND s.sal_kaiin_no = k.kya_kaiin_no " +
			"LEFT JOIN hansoku_user hu " +
			"ON k.company_cd = hu.company_cd " +
			"AND k.kya_tantou_cd = hu.ha_user_id " +
			"WHERE s.first_date BETWEEN /*startDate*/ AND /*endDate*/ " +
			"/*IF haUserId != null*/AND k.kya_tantou_cd = /*haUserId*//*END*/ "
		)
	@Arguments( { "sessionId", "companyCd", "tenpoGroupNo", "startDate", "endDate", "haUserId", "loginUserId" })
	public void insertAllSelect(String sessionId, Integer companyCd,
			Integer tenpoGroupNo, Date startDate, Date endDate,
			String haUserId, String loginUserId);

	/**
	 * @author kakuta
	 * 
	 * @param afterFollowMailSendTempDto
	 * @return
	 */
	public int update(AfterFollowMailSendTempDto afterFollowMailSendTempDto);

	/**
	 * @author kakuta
	 * 
	 * @param afterFollowMailSendTempDto
	 * @return
	 */
	public int delete(AfterFollowMailSendTempDto afterFollowMailSendTempDto);

	/**
	 * セッションIDが一致するレコードをすべて削除
	 * @author kakuta
	 * 
	 * @param sessionId セッションID
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"after_follow_mail_send_temp " +
			"WHERE " +
				"session_id = /*sessionId*/ "
			)
	@Arguments( {"sessionId"})
	public void deleteAllSelect(String sessionId);

	/**
	 * セッションIDが一致するレコードを削除
	 * @author kakuta
	 * 
	 * @param sessionId セッションID
	 * @param kokyakuCd 顧客コード
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"after_follow_mail_send_temp " +
			"WHERE " +
				"session_id = /*sessionId*/ " +
			"AND " +
				"kokyaku_cd = /*kokyakuCd*/ "
			)
	@Arguments( {"sessionId", "kokyakuCd"})
	public void deleteBySessionIdKokyakuCd(String sessionId, Integer kokyakuCd);

	/**
	 * 5時間前のレコードを削除
	 * @return
	 */
	@Sql("DELETE FROM after_follow_mail_send_temp WHERE to_char(reg_date, 'yyyymmddhh24miss') < to_char(current_timestamp + '-5 hours', 'yyyymmddhh24miss')")
	public void delete5Hour();

}
