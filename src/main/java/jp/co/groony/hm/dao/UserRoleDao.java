/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.UserRoleDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=UserRoleDto.class)
public interface UserRoleDao {

	/**
	 * @return
	 */
	public UserRoleDto[] selectAll();

	/**
	 * @param companyCd
	 * @param userRoleCd
	 * @return
	 */
	@Sql(
        "select * from user_role where company_cd = /*companyCd*/ and user_role_cd = /*userRoleCd*/"
		)
	@Arguments({ "companyCd", "userRoleCd" })
	public UserRoleDto selectById(Integer companyCd, Integer userRoleCd);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"select * from user_role where company_cd = /*companyCd*/ order by user_role_cd"
			)
	@Arguments({ "companyCd" })
	public List<UserRoleDto> selectByCompanyCd(Integer companyCd);

	/**
	 * @param userRoleDto
	 * @return
	 */
	@NoPersistentProperty("userRoleCd")
	public int insert(UserRoleDto userRoleDto);

	/**
	 * @param userRoleDto
	 * @return
	 */
	public int update(UserRoleDto userRoleDto);

	/**
	 * @param userRoleDto
	 * @return
	 */
	public int delete(UserRoleDto userRoleDto);

}
