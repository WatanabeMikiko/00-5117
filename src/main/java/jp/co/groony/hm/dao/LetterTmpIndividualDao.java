/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.LetterTmpIndividualDto;

/**
 * @author ikemoto
 *
 */
@S2Dao(bean=LetterTmpIndividualDto.class)
public interface LetterTmpIndividualDao {

	/**
	 * @return
	 */
	public List<LetterTmpIndividualDto> selectAll();

	/**
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(LetterTmpIndividualDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(LetterTmpIndividualDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(LetterTmpIndividualDto dto);

	/**
	 * セッションIDで削除
	 * @param mgNo
	 * @return
	 */
	@Sql("DELETE FROM letter_tmp_individual WHERE session_id = /*sessionId*/")
	@Arguments( { "sessionId"})
	public int deleteBySessionId(String sessionId);

	/**
	 * セッションIDで件数取得
	 * @param sessionId
	 * @return
	 */
	@Sql(
			"SELECT count(1) FROM letter_tmp_individual tmp, kokyaku ko " +
			"WHERE " +
			"tmp.session_id = /*sessionId*/ " +
			"and tmp.kokyaku_cd = ko.kokyaku_cd "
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
			"FROM letter_tmp_individual tmp, kokyaku ko " +
			"WHERE " +
			"tmp.session_id = /*sessionId*/ " +
			"and tmp.kokyaku_cd = ko.kokyaku_cd order by selection_order, tmp.reg_date, ko.kya_name " +
            "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
	)
	@Arguments( { "sessionId", "dispCntFrom", "dispCnt"})
	public List<LetterTmpIndividualDto> selectBySessionId(String sessionId, int dispCntFrom, int dispCnt);

	/**
	 * セッションID、顧客番号で検索
	 * @param sessionId
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			"SELECT tmp.*, ko.company_cd as company_cd, substr(ko.kya_name, 1, 18) as kya_name_cut, ko.kya_name as kya_name, ko.kya_mail_address as kya_mail_address FROM letter_tmp_individual tmp, kokyaku ko " +
			"WHERE " +
			"tmp.session_id = /*sessionId*/ " +
			"and tmp.kokyaku_cd = /*kokyakuCd*/ " +
			"and tmp.kokyaku_cd = ko.kokyaku_cd "
	)
	@Arguments( { "sessionId", "kokyakuCd"})
	public LetterTmpIndividualDto selectBySessionIdKokyakuNo(String sessionId, Integer kokyakuCd);




	/**
	 * セッションIDで件数取得
	 * 1件の顧客につき担当者用、代表者用の2レコード返す
	 * @param sessionId
	 * @return
	 */
	@Sql(
            "select count(1) from " +
            "(select tmp.reg_date, '0' as kigyo_atena_kbn, ko.kya_name, ko.kokyaku_cd " +
            "from kokyaku ko, letter_tmp_individual tmp " +
            "where " +
            "tmp.session_id = /*sessionId*/ " +
            "and ko.kokyaku_cd = tmp.kokyaku_cd " +
            "and ko.kya_tan_name is null and ko.kya_dai_name is null " +
            "union " +
            "select tmp.reg_date, '0' as kigyo_atena_kbn, ko.kya_name, ko.kokyaku_cd " +
            "from kokyaku ko, letter_tmp_individual tmp " +
            "where " +
            "tmp.session_id = /*sessionId*/ " +
            "and ko.kokyaku_cd = tmp.kokyaku_cd " +
            "and ko.kya_tan_name is not null " +
            "union " +
            "select tmp.reg_date, '1' as kigyo_atena_kbn, ko.kya_name, ko.kokyaku_cd " +
            "from kokyaku ko, letter_tmp_individual tmp " +
            "where " +
            "tmp.session_id = /*sessionId*/ " +
            "and ko.kokyaku_cd = tmp.kokyaku_cd " +
            "and ko.kya_dai_name is not null) t1 "
	)
	@Arguments( { "sessionId"})
	public int selectCountBySessionIdBy2(String sessionId);

	/**
	 * 5時間前のレコードを削除
	 * @return
	 */
	@Sql("delete from letter_tmp_individual where to_char(reg_date, 'yyyymmddhh24miss') < to_char(current_timestamp + '-5 hours', 'yyyymmddhh24miss')")
	public int delete5Hour();

	/**
	 * セッションIDから選択順の最大値を取得
	 * @param sessionId
	 * @return
	 */
	@Sql(	"SELECT " +
				"COALESCE(MAX(selection_order),0) " +
			"FROM " +
				"letter_tmp_individual " +
			"WHERE " +
				"session_id = /*sessionId*/ ")
	@Arguments("sessionId")
	public int selectMaxSelectionOrderBySessionId(String sessionId);

	/**
	 * 選択順の抜けている部分を詰める
	 * @param sessionId
	 * @param userId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"letter_tmp_individual lti1 " +
			"SET " +
				"selection_order = lti2n.new_selection_order, " +
				"upd_user = /*userId*/, " +
				"upd_date = current_timestamp " +
			"FROM ( " +
				"SELECT " +
					"lti2.*, " +
					"row_number() OVER(ORDER BY lti2.selection_order ASC) AS new_selection_order " +
				"FROM " +
					"letter_tmp_individual lti2 " +
				"WHERE " +
					"lti2.session_id = /*sessionId*/ " +
			") lti2n " +
			"WHERE " +
				"lti1.session_id = /*sessionId*/ " +
				"AND lti1.kokyaku_cd = lti2n.kokyaku_cd " +
				"AND lti1.session_id = lti2n.session_id " +
				"AND NOT lti1.selection_order = lti2n.new_selection_order ")
	@Arguments({"sessionId", "userId"})
	public int updatePackSelectionOrder(String sessionId, String userId);

}
