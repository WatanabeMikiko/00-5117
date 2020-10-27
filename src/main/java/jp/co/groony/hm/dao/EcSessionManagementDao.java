/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.EcSessionManagementDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author s.miki
 *
 */
@S2Dao(bean=EcSessionManagementDto.class)
public interface EcSessionManagementDao {

	/**
	 * @return
	 */
	public List<EcSessionManagementDto> selectAll();

	/**
	 * @param ecKokyakuCd
	 * @return
	 */
	@Arguments("ec_kokyaku_cd")
	public EcSessionManagementDto selectById(Integer ecKokyakuCd);

	@Arguments("ec_session_id")
	public List<EcSessionManagementDto> selectBySession(String ec_session_id);

	/**
	 * @param ecSessionManagementDto
	 * @return
	 */
	public int insert(EcSessionManagementDto ecSessionManagementDto);

	/**
	 * @param ecSessionManagementDto
	 * @return
	 */
	public int update(EcSessionManagementDto ecSessionManagementDto);

	/**
	 * @param ecSessionManagementDto
	 * @return
	 */
	@Sql(" DELETE FROM ec_session_management WHERE ec_kokyaku_cd = /*ec_kokyaku_cd*/")
	@Arguments({ "ec_kokyaku_cd" })
	public int delete(Integer ec_kokyaku_cd);

}
