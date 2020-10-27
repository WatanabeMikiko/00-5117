package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.RinxEventTeamDto;

/**
 * イベントに参加するチームDAO
 * @author kakuta
 *
 */
@S2Dao(bean=RinxEventTeamDto.class)
public interface RinxEventTeamDao {


	/**
	 * イベントで取得
	 *
	 * @param companyCd
	 * @param eventId
	 * @return
	 */
	@Sql(
		"select * from rinx_event_team " +
		"where " +
		"company_cd = /*companyCd*/ " +
		"and event_id = /*eventId*/ " +
		"order by event_team_id"
			)
	@Arguments( {"companyCd", "eventId"})
	public List<RinxEventTeamDto> selectByEventId(Integer companyCd, Integer eventId);

	/**
	 * PKで取得
	 *
	 * @param companyCd
	 * @param eventId
	 * @param eventTeamId
	 * @return
	 */
	@Sql(
		"select * from rinx_event_team " +
		"where " +
		"company_cd = /*companyCd*/ " +
		"and event_id = /*eventId*/ " +
		"and event_team_id = /*eventTeamId*/ " +
		"order by event_team_id"
			)
	@Arguments( {"companyCd", "eventId", "eventTeamId"})
	public RinxEventTeamDto selectById(Integer companyCd, Integer eventId, Integer eventTeamId);

	@NoPersistentProperty("eventTeamId")
	public int insert(RinxEventTeamDto rinxEventTeamDto);

	/**
	 * イベントチームIDシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('rinx_event_team_event_team_id_seq') AS SEQ")
	public Integer getCurrvalRinxEventTeamEventTeamIdSeq();

	public int update(RinxEventTeamDto rinxEventTeamDto);

	public int delete(RinxEventTeamDto rinxEventTeamDto);

	public int deleteBatch(List<RinxEventTeamDto> rinxEventTeamDto);

	/**
	 * 集計値の更新
	 *
	 * @param companyCd
	 * @param eventId
	 * @param eventTeamId
	 * @param sumVal
	 * @param userId
	 * @return
	 */
	@Sql(
		"update rinx_event_team set sum_val = /*sumVal*/, upd_user = /*userId*/, upd_date = current_timestamp " +
		"where " +
		"company_cd = /*companyCd*/ " +
		"and event_id = /*eventId*/ " +
		"and event_team_id = /*eventTeamId*/ "
			)
	@Arguments( {"companyCd", "eventId", "eventTeamId", "sumVal", "userId"})
	public int updateSumVal(Integer companyCd, Integer eventId, Integer eventTeamId, Float sumVal, String userId);


	/**
	 * 順位の更新
	 *
	 * @param companyCd
	 * @param eventId
	 * @param userId
	 * @return
	 */
	@Sql(
		"update rinx_event_team set rank = ranking.rank, upd_user = /*userId*/, upd_date = current_timestamp " +
		"from " +
		"(select " +
		"company_cd, event_id, event_team_id, " +
		"rank() over(order by sum_val desc) as rank " +
		"from rinx_event_team " +
		"where " +
		"company_cd = /*companyCd*/ " +
		"and event_id = /*eventId*/) as ranking " +
		"where " +
		"rinx_event_team.company_cd = ranking.company_cd " +
		"and rinx_event_team.event_id = ranking.event_id " +
		"and rinx_event_team.event_team_id = ranking.event_team_id"
			)
	@Arguments( {"companyCd", "eventId", "userId"})
	public int updateRank(Integer companyCd, Integer eventId, String userId);

	/**
	 * 店舗コードの所属するチームの当月の順位を修正
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		"SELECT ret.rank\r\n" + 
		"FROM rinx_event re\r\n" + 
		"\r\n" + 
		"INNER JOIN rinx_event_team ret\r\n" + 
		"ON ret.company_cd = re.company_cd\r\n" + 
		"AND ret.event_id = re.event_id\r\n" + 
		"\r\n" + 
		"LEFT JOIN rinx_event_team_office reto\r\n" + 
		"ON reto.company_cd = ret.company_cd\r\n" + 
		"AND reto.event_id = ret.event_id\r\n" + 
		"AND reto.event_team_id = ret.event_team_id\r\n" + 
		"\r\n" + 
		"LEFT JOIN rinx_event_team_group retg\r\n" + 
		"ON retg.company_cd = ret.company_cd\r\n" + 
		"AND retg.event_id = ret.event_id\r\n" + 
		"AND retg.event_team_id = ret.event_team_id\r\n" + 
		"\r\n" + 
		"LEFT JOIN rinx_event_group_map regm\r\n" + 
		"ON regm.company_cd = retg.company_cd\r\n" + 
		"AND regm.rinx_event_group_cd = retg.rinx_event_group_cd\r\n" + 
		"\r\n" + 
		"WHERE re.company_cd = /*companyCd*/327\r\n" + 
		"AND (reto.office_cd = /*officeCd*/496 OR regm.office_cd = /*officeCd*/496)\r\n" + 
		"AND TO_CHAR(re.event_start_date, 'YYYYMM') =  TO_CHAR(current_date, 'YYYYMM')\r\n"
		)
	@Arguments( {"companyCd", "officeCd"})
	public Integer getRank(Integer companyCd, Integer officeCd);

	@Sql(
		"SELECT ret.*, rep.point\r\n" + 
		"FROM rinx_event_team ret\r\n" + 
		"\r\n" + 
		"LEFT JOIN rinx_event_point rep\r\n" + 
		"ON rep.company_cd = ret.company_cd\r\n" + 
		"AND rep.event_id = ret.event_id\r\n" + 
		"AND rep.rank = ret.rank\r\n" + 
		"\r\n" + 
		"WHERE ret.company_cd = /*companyCd*/327\r\n" + 
		"AND ret.event_id = /*eventId*/23\r\n" + 
		"\r\n" + 
		"ORDER BY ret.rank"	
			)
	@Arguments( {"companyCd", "eventId"})
	public List<RinxEventTeamDto> selectRanking(Integer companyCd, Integer eventId);

}
