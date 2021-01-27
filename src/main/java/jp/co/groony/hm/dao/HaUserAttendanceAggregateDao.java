package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

import jp.co.groony.hm.dto.HaUserAttendanceAggregateDto;

@S2Dao(bean=HaUserAttendanceAggregateDto.class)
public interface HaUserAttendanceAggregateDao {

	/**
	 * get all users attendance aggregate
	 * @return
	 */
	public HaUserAttendanceAggregateDto[] selectAll();

	/**
	 * get user attendance aggregate by id
	 * @param companyCd
	 * @param haUserId
	 * @param targetYearMonth
	 * @return
	 */
	@Arguments({ "company_cd", "ha_user_id", "target_year_month" })
	public HaUserAttendanceAggregateDto selectById(Integer companyCd, String haUserId, String targetYearMonth);

	/**
	 * insert into user attendance aggregate
	 * @param HaUserAttendanceAggregateDto
	 * @return
	 */
	public int insert(HaUserAttendanceAggregateDto HaUserAttendanceAggregateDto);

	/**
	 * update user attendance aggregate
	 * @param HaUserAttendanceAggregateDto
	 * @return
	 */
	public int update(HaUserAttendanceAggregateDto HaUserAttendanceAggregateDto);

	/**
	 * delete user attendance aggregate
	 * @param HaUserAttendanceAggregateDto
	 * @return
	 */
	public int delete(HaUserAttendanceAggregateDto HaUserAttendanceAggregateDto);


	/**
	 * get all users attendance aggregate
	 * @return
	 */
	public List<HaUserAttendanceAggregateDto> selectList();

}
