/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SendEnqKokyakuDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author T.Anzawa
 *
 */
@S2Dao(bean=SendEnqKokyakuDto.class)
public interface SendEnqKokyakuDao {

	/**
	 * @return
	 */
	public SendEnqKokyakuDto[] selectAll();

	/**
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(SendEnqKokyakuDto dto);

	/**
	 * バッチインサート
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insertBatch(List<SendEnqKokyakuDto> senqKoExceptionDtoList);

	/**
	 * @param dto
	 * @return
	 */
	public int update(SendEnqKokyakuDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(SendEnqKokyakuDto dto);

	/**
	 * アンケート番号で削除
	 * @param enqNo
	 * @return
	 */
	@Sql("DELETE FROM send_enq_kokyaku WHERE company_cd = /*companyCd*/ AND enq_no = /*enqNo*/")
	@Arguments( { "companyCd", "enqNo"})
	public int deleteByEnqNo(Integer companyCd, Integer enqNo);

	/**
	 * テンポラリ配信リストから配信リストへ登録
	 * @param enqNo
	 * @param companyCd
	 * @param userId
	 * @param sessionId
	 * @return
	 */
	@Sql(
			"insert into send_enq_kokyaku (enq_no, kokyaku_cd, company_cd, reg_user, reg_date, upd_user, upd_date) " +
            "select /*enqNo*/, kokyaku_cd, /*companyCd*/, /*userId*/, current_timestamp, /*userId*/, current_timestamp " +
            "from send_enq_tmp_kokyaku where session_id = /*sessionId*/ "
			)
	@Arguments( { "enqNo", "companyCd", "userId", "sessionId"})
	public void insertSenqIndividualByTmp(int enqNo, int  companyCd, String userId, String sessionId);

}
