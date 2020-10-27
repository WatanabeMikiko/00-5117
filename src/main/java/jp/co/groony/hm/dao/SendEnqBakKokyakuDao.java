/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SendEnqBakKokyakuDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author ikemoto
 *
 */
@S2Dao(bean=SendEnqBakKokyakuDto.class)
public interface SendEnqBakKokyakuDao {

	/**
	 * @return
	 */
	public List<SendEnqBakKokyakuDto> selectAll();

	/**
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(SendEnqBakKokyakuDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(SendEnqBakKokyakuDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(SendEnqBakKokyakuDto dto);

	/**
	 * セッションIDで削除
	 * @param mgNo
	 * @return
	 */
	@Sql("DELETE FROM send_enq_bak_kokyaku WHERE session_id = /*sessionId*/")
	@Arguments( { "sessionId"})
	public int deleteBySessionId(String sessionId);

	/**
	 * テンポラリ配信リストからバックアップへ登録
	 * @param sessionId
	 * @return
	 */
	@Sql(
			"insert into send_enq_bak_kokyaku (kokyaku_cd, reg_user, reg_date, upd_user, upd_date, session_id) " +
            "select kokyaku_cd, reg_user, reg_date, upd_user, upd_date, session_id " +
            "from send_enq_tmp_kokyaku where session_id = /*sessionId*/ "
			)
	@Arguments( {"sessionId"})
	public void insertEnqBakIndividualByTmp(String sessionId);

	/**
	 * 5時間前のレコードを削除
	 * @return
	 */
	@Sql("delete from send_enq_bak_kokyaku where to_char(reg_date, 'yyyymmddhh24miss') < to_char(current_timestamp + '-5 hours', 'yyyymmddhh24miss')")
	public int delete5Hour();

}
