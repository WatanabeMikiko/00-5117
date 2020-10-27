package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.RinxEventTeamGroupDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=RinxEventTeamGroupDto.class)
public interface RinxEventTeamGroupDao {

	/**
	 * イベント、チームIDで取得
	 *
	 * @param companyCd
	 * @param eventId
	 * @param eventTeamId
	 * @return
	 */
	@Sql(
		"select etg.*, g.rinx_event_group_name from rinx_event_team_group etg " +
		"inner join rinx_event_group g " +
		"on (g.company_cd = etg.company_cd and g.rinx_event_group_cd = etg.rinx_event_group_cd) " +
		"where " +
		"etg.company_cd = /*companyCd*/ " +
		"and etg.event_id = /*eventId*/ " +
		"and etg.event_team_id = /*eventTeamId*/ " +
		"order by etg.reg_user"
			)
	@Arguments( {"companyCd", "eventId", "eventTeamId"})
	public List<RinxEventTeamGroupDto> selectByEventTeamId(Integer companyCd, Integer eventId, Integer eventTeamId);

	public int insert(RinxEventTeamGroupDto rinxEventTeamGroupDto);

	public int update(RinxEventTeamGroupDto rinxEventTeamGroupDto);

	public int delete(RinxEventTeamGroupDto rinxEventTeamGroupDto);

	public int insertBatch(List<RinxEventTeamGroupDto> rinxEventTeamGroupDtoList);
}
