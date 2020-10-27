/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.ScheduleStartWeekDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * @author shimajiri
 *
 */
@S2Dao(bean=ScheduleStartWeekDto.class)
public interface ScheduleStartWeekDao {

	/**
	 * @return
	 */
	public ScheduleStartWeekDto[] selectAll();

	/**
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Arguments( { "company_cd", "ha_user_id" })
	public ScheduleStartWeekDto selectById(Integer companyCd, String haUserId);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(ScheduleStartWeekDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(ScheduleStartWeekDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(ScheduleStartWeekDto dto);

}
