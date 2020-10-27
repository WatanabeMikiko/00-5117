/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SendEnqTmpKokyakuDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author ikemoto
 *
 */
@S2Dao(bean=SendEnqTmpKokyakuDto.class)
public interface SendEnqTmpKokyakuDao {

	/**
	 * @return
	 */
	public List<SendEnqTmpKokyakuDto> selectAll();

	/**
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(SendEnqTmpKokyakuDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(SendEnqTmpKokyakuDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(SendEnqTmpKokyakuDto dto);

	/**
	 * セッションIDで削除
	 * @param mgNo
	 * @return
	 */
	@Sql("DELETE FROM send_enq_tmp_kokyaku WHERE session_id = /*sessionId*/")
	@Arguments( { "sessionId"})
	public int deleteBySessionId(String sessionId);

	/**
	 * セッションIDで件数取得
	 * @param sessionId
	 * @return
	 */
	@Sql(
			"SELECT count(1) FROM send_enq_tmp_kokyaku tmp, kokyaku ko " +
			"WHERE " +
			"tmp.session_id = /*sessionId*/ " +
			"and tmp.kokyaku_cd = ko.kokyaku_cd " +
			"AND ko.kya_mail_address IS NOT NULL " +
			"AND ko.enq_flg = TRUE "
	)
	@Arguments( { "sessionId"})
	public int selectCountBySessionId(String sessionId);

	/**
	 * セッションIDで検索
	 * 登録順で表示するため登録日付でソート
	 *
	 * @param sessionId
	 * @return
	 */
	@Sql(
			"SELECT tmp.*, ko.company_cd as company_cd, substr(ko.kya_name, 1, 18) as kya_name_cut, ko.kya_name as kya_name, ko.kya_mail_address as kya_mail_address, " +
			"coalesce(null, '〒' || ko.kya_post_no1 || ' ', '') || GET_ADDRESS(ko.kya_add_cd, ko.kya_address1, ko.kya_address2, ko.kya_address3) as kyaCutAddressDsp, " +
			"ko.kya_kbn as kya_kbn " +
			"FROM send_enq_tmp_kokyaku tmp, kokyaku ko " +
			"WHERE " +
			"tmp.session_id = /*sessionId*/ " +
			"and tmp.kokyaku_cd = ko.kokyaku_cd " +
			"AND ko.kya_mail_address IS NOT NULL " +
			"AND ko.enq_flg = TRUE " +
			"order by tmp.reg_date, ko.kya_name " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
	)
	@Arguments( { "sessionId", "dispCntFrom", "dispCnt"})
	public List<SendEnqTmpKokyakuDto> selectBySessionId(String sessionId, int dispCntFrom, int dispCnt);

	/**
	 * セッションID、顧客番号で検索
	 * @param sessionId
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			"SELECT tmp.*, ko.company_cd as company_cd, substr(ko.kya_name, 1, 18) as kya_name_cut, ko.kya_name as kya_name, ko.kya_mail_address as kya_mail_address FROM send_enq_tmp_kokyaku tmp, kokyaku ko " +
			"WHERE " +
			"tmp.session_id = /*sessionId*/ " +
			"and tmp.kokyaku_cd = /*kokyakuCd*/ " +
			"and tmp.kokyaku_cd = ko.kokyaku_cd "
	)
	@Arguments( { "sessionId", "kokyakuCd"})
	public SendEnqTmpKokyakuDto selectBySessionIdKokyakuNo(String sessionId, Integer kokyakuCd);

	/**
	 * 配信リストからテンポラリ配信リストへ登録
	 * @param enqNo
	 * @param companyCd
	 * @param userId
	 * @param sessionId
	 * @return
	 */
	@Sql(
			"insert into send_enq_tmp_kokyaku (kokyaku_cd, reg_user, reg_date, upd_user, upd_date, session_id) " +
            "select kokyaku_cd, /*userId*/, current_timestamp, /*userId*/, current_timestamp, /*sessionId*/ " +
            "from send_enq_kokyaku where company_cd = /*companyCd*/ and enq_no = /*enqNo*/ "
			)
	@Arguments( { "enqNo", "companyCd", "userId", "sessionId"})
	public void insertSendEnqTmpKokyakuByReal(int enqNo, int  companyCd, String userId, String sessionId);

	/**
	 * バックアップからテンポラリ配信リストへ登録
	 * @param sessionId
	 * @return
	 */
	@Sql(
			"insert into send_enq_tmp_kokyaku (kokyaku_cd, reg_user, reg_date, upd_user, upd_date, session_id) " +
            "select kokyaku_cd, reg_user, reg_date, upd_user, upd_date, session_id " +
            "from send_enq_bak_kokyaku where session_id = /*sessionId*/ "
			)
	@Arguments( {"sessionId"})
	public void insertSenqEnqTmpIndividualByBak(String sessionId);

	/**
	 * 5時間前のレコードを削除
	 * @return
	 */
	@Sql("delete from send_enq_tmp_kokyaku where to_char(reg_date, 'yyyymmddhh24miss') < to_char(current_timestamp + '-5 hours', 'yyyymmddhh24miss')")
	public int delete5Hour();
}
