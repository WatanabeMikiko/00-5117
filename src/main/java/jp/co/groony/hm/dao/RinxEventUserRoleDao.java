package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.RinxEventUserRoleDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
/**
 * イベントの対象職種DAO
 * @author kakuta
 *
 */
@S2Dao(bean=RinxEventUserRoleDto.class)
public interface RinxEventUserRoleDao {

	/**
	 * イベントIDで取得
	 * @param companyCd
	 * @param eventId
	 * @return
	 */
	@Sql(
		"select rinx_event_user_role.*, user_role.user_role_name from rinx_event_user_role " +
		"inner join user_role " +
		"on (user_role.company_cd = rinx_event_user_role.company_cd and user_role.user_role_cd = rinx_event_user_role.user_role_cd) " +
		"where " +
		"rinx_event_user_role.company_cd = /*companyCd*/ " +
		"and rinx_event_user_role.event_id = /*eventId*/ " +
		"order by rinx_event_user_role.user_role_cd"
			)
	@Arguments( {"companyCd","eventId"})
	public List<RinxEventUserRoleDto> selectByEventId(Integer companyCd, Integer eventId);

	/**
	 * イベントIDで取得
	 * @param companyCd
	 * @param eventId
	 * @return
	 */
	@Sql(
		"select COUNT(1) from rinx_event_user_role " +
		"inner join user_role " +
		"on (user_role.company_cd = rinx_event_user_role.company_cd and user_role.user_role_cd = rinx_event_user_role.user_role_cd) " +
		"where " +
		"rinx_event_user_role.company_cd = /*companyCd*/ " +
		"and rinx_event_user_role.event_id = /*eventId*/ "
			)
	@Arguments( {"companyCd","eventId"})
	public int selectCountByEventId(Integer companyCd, Integer eventId);

	public int insert(RinxEventUserRoleDto rinxEventUserRoleDto);

	public int update(RinxEventUserRoleDto rinxEventUserRoleDto);

	public int delete(RinxEventUserRoleDto rinxEventUserRoleDto);

	public int insertBatch(List<RinxEventUserRoleDto> rinxEventUserRoleDtoList);

	/**
	 * イベントIDで削除
	 * @param companyCd
	 * @param eventId
	 * @return
	 */
	@Sql(
		"delete from rinx_event_user_role " +
		"where " +
		"company_cd = /*companyCd*/ " +
		"and event_id = /*eventId*/ "
			)
	@Arguments( {"companyCd","eventId"})
	public int deleteByEventId(Integer companyCd, Integer eventId);
}
