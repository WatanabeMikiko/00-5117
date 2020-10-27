package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.RinxEventPointDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=RinxEventPointDto.class)
public interface RinxEventPointDao {

	/**
	 * 付与総ポイント
	 *
	 * @param companyCd
	 * @param eventId
	 * @return
	 */
	@Sql(
		"select sum(point) from rinx_event_point " +
		"where " +
		"company_cd = /*companyCd*/ " +
		"and event_id = /*eventId*/"
		)
	@Arguments( {"companyCd","eventId"})
	public int selectPointSum(Integer companyCd, Integer eventId);

	/**
	 * イベントIDで取得
	 *
	 * @param companyCd
	 * @param eventId
	 * @return
	 */
	@Sql(
		"select * from rinx_event_point " +
		"where " +
		"company_cd = /*companyCd*/ " +
		"and event_id = /*eventId*/ " +
		"order by rank"
		)
	@Arguments( {"companyCd","eventId"})
	public List<RinxEventPointDto> selectByEventId(Integer companyCd, Integer eventId);

	public int insert(RinxEventPointDto rinxEventPointDto);

	public int update(RinxEventPointDto rinxEventPointDto);

	public int delete(RinxEventPointDto rinxEventPointDto);

	public int insertBatch(List<RinxEventPointDto> rinxEventPointDtoList);

	/**
	 * イベントIDで削除
	 *
	 * @param companyCd
	 * @param eventId
	 * @return
	 */
	@Sql(
		"delete from rinx_event_point " +
		"where " +
		"company_cd = /*companyCd*/ " +
		"and event_id = /*eventId*/ "
		)
	@Arguments( {"companyCd","eventId"})
	public int deleteByEventId(Integer companyCd, Integer eventId);
}
