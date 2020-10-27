/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.RfValuesDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * @author shirokawa
 *
 */
@S2Dao(bean=RfValuesDto.class)
public interface RfValuesDao {

	/**
	 * @return
	 */
	public RfValuesDto[] selectAll();

	/**
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Arguments({"company_cd", "tenpo_group_no"})
	public RfValuesDto selectById(Integer companyCd,Integer tenpoGroupNo);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(RfValuesDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(RfValuesDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(RfValuesDto dto);

}
