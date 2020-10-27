/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MgBakIndividualDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author ikemoto
 *
 */
@S2Dao(bean=MgBakIndividualDto.class)
public interface MgBakIndividualDao {

	/**
	 * @return
	 */
	public List<MgBakIndividualDto> selectAll();

	/**
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(MgBakIndividualDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(MgBakIndividualDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(MgBakIndividualDto dto);

	/**
	 * セッションIDで削除
	 * @param mgNo
	 * @return
	 */
	@Sql("DELETE FROM mg_bak_individual WHERE session_id = /*sessionId*/")
	@Arguments( { "sessionId"})
	public int deleteBySessionId(String sessionId);

	/**
	 * テンポラリ配信リストからバックアップへ登録
	 * @param sessionId
	 * @return
	 */
	@Sql(
			"insert into mg_bak_individual (kokyaku_cd, reg_user, reg_date, upd_user, upd_date, session_id) " +
            "select kokyaku_cd, reg_user, reg_date, upd_user, upd_date, session_id " +
            "from mg_tmp_individual where session_id = /*sessionId*/ "
			)
	@Arguments( {"sessionId"})
	public void insertMgBakIndividualByTmp(String sessionId);

	/**
	 * 5時間前のレコードを削除
	 * @return
	 */
	@Sql("delete from mg_bak_individual where to_char(reg_date, 'yyyymmddhh24miss') < to_char(current_timestamp + '-5 hours', 'yyyymmddhh24miss')")
	public int delete5Hour();

}
