/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.ParamMastDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * @author Administrator
 *
 */
@S2Dao(bean=ParamMastDto.class)
public interface ParamMastDao {

	/**
	 * @return
	 */
	public List<ParamMastDto> selectAll();

	/**
	 * PKEY検索
	 * @return
	 */
	@Arguments("param_cd")
	public ParamMastDto selectById(String paramCd);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(ParamMastDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(ParamMastDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(ParamMastDto dto);
}
