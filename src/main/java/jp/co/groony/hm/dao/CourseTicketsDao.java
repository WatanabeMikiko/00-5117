/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.CourseTicketsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=CourseTicketsDto.class)
public interface CourseTicketsDao {

	/**
	 * @return
	 */
	public CourseTicketsDto[] selectAll();

	/**
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	@Sql(
		"select * from course_tickets where company_cd = /*companyCd*/ and goods_id = /*goodsId*/"
			)
	@Arguments({ "companyCd", "goodsId" })
	public CourseTicketsDto selectById(Integer companyCd, String goodsId);

	/**
	 * @param courseTicketsDto
	 * @return
	 */
	public int insert(CourseTicketsDto courseTicketsDto);

	/**
	 * @param courseTicketsDto
	 * @return
	 */
	public int update(CourseTicketsDto courseTicketsDto);

	/**
	 * @param courseTicketsDto
	 * @return
	 */
	public int delete(CourseTicketsDto courseTicketsDto);

}
