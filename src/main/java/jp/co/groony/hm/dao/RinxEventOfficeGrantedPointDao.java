package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.RinxEventOfficeGrantedPointDto;

/**
 * 店舗獲得ポイントDAO
 * @author kakuta
 *
 */
@S2Dao(bean=RinxEventOfficeGrantedPointDto.class)
public interface RinxEventOfficeGrantedPointDao {

	public int insert(
			RinxEventOfficeGrantedPointDto rinxEventOfficeGrantedPointDto);

	public int update(
			RinxEventOfficeGrantedPointDto rinxEventOfficeGrantedPointDto);

	public int delete(
			RinxEventOfficeGrantedPointDto rinxEventOfficeGrantedPointDto);

	/**
	 * イベントIDで削除
	 *
	 * @param companyCd
	 * @param eventId
	 * @return
	 */
	@Sql(
		"delete from rinx_event_office_granted_point " +
		"where " +
		"company_cd = /*companyCd*/ " +
		"and event_id = /*eventId*/"

			)
	@Arguments( {"companyCd", "eventId"})
	public int deleteByEventId(Integer companyCd, Integer eventId);

	/**
	 * イベントIDで店舗に獲得ポイントを付与
	 *
	 * @param companyCd
	 * @param eventId
	 * @param eventTeamId
	 * @param userId
	 * @return
	 */
	@Sql(
		"insert into rinx_event_office_granted_point " +
		"(company_cd, " +
		"event_id, " +
		"event_team_id, " +
		"office_cd, " +
		"rank, " +
		"point, " +
		"reg_user, " +
		"reg_date, " +
		"upd_user, " +
		"upd_date) " +

		"select " +
		"e_team.company_cd, " +
		"e_team.event_id, " +
		"e_team.event_team_id, " +
		"t_office.office_cd, " +
		"e_team.rank, " +
		"e_point.point, " +
		"/*userId*/, " +
		"current_timestamp, " +
		"/*userId*/, " +
		"current_timestamp " +

		"from rinx_event_team e_team " +

		"inner join rinx_event_point e_point " +
		"on (e_point.company_cd = e_team.company_cd and e_point.event_id = e_team.event_id and e_point.rank = e_team.rank) " +

		"inner join " +
		"(select company_cd, event_id, event_team_id, office_cd from rinx_event_team_office " +
		"where " +
		"company_cd = /*companyCd*/ " +
		"and event_id = /*eventId*/ " +
		"and event_team_id = /*eventTeamId*/ " +
		"union " +
		"select distinct gmap.company_cd, tg.event_id, tg.event_team_id, gmap.office_cd from rinx_event_group_map gmap " +
		"inner join rinx_event_team_group tg " +
		"on (tg.company_cd = gmap.company_cd and tg.rinx_event_group_cd = gmap.rinx_event_group_cd) " +
		"where " +
		"tg.company_cd = /*companyCd*/ " +
		"and tg.event_id = /*eventId*/ " +
		"and tg.event_team_id = /*eventTeamId*/) as t_office " +
		"on (t_office.company_cd = e_team.company_cd and t_office.event_id  = e_team.event_id and t_office.event_team_id = e_team.event_team_id) " +

		"where " +
		"e_team.company_cd = /*companyCd*/ " +
		"and e_team.event_id = /*eventId*/ " +
		"and e_team.event_team_id = /*eventTeamId*/ "
			)
	@Arguments( {"companyCd", "eventId", "eventTeamId", "userId"})
	public int insertByEventTeamId(Integer companyCd, Integer eventId, Integer eventTeamId, String userId);

	/**
	 * 本人獲得point取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param eventId
	 * @return
	 */
	@Sql(
		"SELECT COALESCE(SUM(point), 0)\r\n" + 			//必ず0以上を返すようにsumしている。
		"FROM rinx_event_office_granted_point\r\n" + 
		"WHERE company_cd = /*companyCd*/327\r\n" + 
		"AND office_cd = /*officeCd*/496\r\n" + 
		"AND event_id = /*eventId*/23"
			)
	@Arguments( {"companyCd", "officeCd", "eventId"})
	public Integer getShoptPoint(Integer companyCd, Integer officeCd, Integer eventId);
}
