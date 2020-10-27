/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.AutoMarketingDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * @author shirokawa
 *
 */
@S2Dao(bean=AutoMarketingDto.class)
public interface AutoMarketingDao {

	/**
	 * @return
	 */
	public List<AutoMarketingDto> selectAll();

	/**
	 * @param tenpoGroupNo
	 * @return
	 */
	@Arguments("tenpo_group_no")
	public AutoMarketingDto selectById(Integer tenpoGroupNo);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(AutoMarketingDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(AutoMarketingDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(AutoMarketingDto dto);

}
