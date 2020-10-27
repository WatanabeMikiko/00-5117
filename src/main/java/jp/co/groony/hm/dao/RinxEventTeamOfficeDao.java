package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.RinxEventTeamOfficeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=RinxEventTeamOfficeDto.class)
public interface RinxEventTeamOfficeDao {


	/**
	 * イベント、チームIDで取得
	 *
	 * @param companyCd
	 * @param eventId
	 * @param eventTeamId
	 * @return
	 */
	@Sql(
		"select eto.*, o.of_name from rinx_event_team_office eto " +
		"inner join office o " +
		"on (o.company_cd = eto.company_cd and o.office_cd = eto.office_cd) " +
		"where " +
		"eto.company_cd = /*companyCd*/ " +
		"and eto.event_id = /*eventId*/ " +
		"and eto.event_team_id = /*eventTeamId*/ " +
		"order by eto.reg_date"
			)
	@Arguments( {"companyCd", "eventId", "eventTeamId"})
	public List<RinxEventTeamOfficeDto> selectByEventTeamId(Integer companyCd, Integer eventId, Integer eventTeamId);

	public int insert(RinxEventTeamOfficeDto rinxEventTeamOfficeDto);

	public int update(RinxEventTeamOfficeDto rinxEventTeamOfficeDto);

	public int delete(RinxEventTeamOfficeDto rinxEventTeamOfficeDto);

	public int insertBatch(List<RinxEventTeamOfficeDto> rinxEventTeamOfficeDtoList);
}
