/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.DtaskCtrlInfoDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 *
 * @author Administrator
 *
 */
@S2Dao(bean=DtaskCtrlInfoDto.class)
public interface DtaskCtrlInfoDao {

	/**
	 * @return
	 */
	public DtaskCtrlInfoDto[] selectAll();

	/**
	 * @param id
	 * @return
	 */
	@Arguments("id")
	public DtaskCtrlInfoDto selectById(Integer id);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(DtaskCtrlInfoDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(DtaskCtrlInfoDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(DtaskCtrlInfoDto dto);

	/**
	 * 停止フラグの更新
	 * @param
	 * @return
	 */
	@Sql("UPDATE dtask_ctrl_info SET last_shutdown_date = current_timestamp WHERE id = /*id*/ ")
	@Arguments( {"id"})
	public int updateShutdownDate(Integer id);


}
