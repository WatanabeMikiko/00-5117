package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.RinxEventGroupDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * イベント用店舗グループDAO
 * @author kakuta
 *
 */
@S2Dao(bean=RinxEventGroupDto.class)
public interface RinxEventGroupDao {

	/**
	 * 主キー会社による検索
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
		"SELECT * FROM rinx_event_group WHERE company_cd = /*companyCd*/ AND rinx_event_group_cd = /*rinxEventGroupCd*/"
			)
	@Arguments( {"companyCd", "rinxEventGroupCd"})
	public RinxEventGroupDto selectById(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * 主キーによる件数取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"SELECT COUNT(1) FROM rinx_event_group WHERE company_cd = /*companyCd*/ AND rinx_event_group_cd = /*rinxEventGroupCd*/"
			)
	@Arguments( {"companyCd", "rinxEventGroupCd"})
	public int selectCountById(Integer companyCd, Integer rinxEventGroupCd);

	/**
	 * 会社による検索
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"select * from rinx_event_group where company_cd = /*companyCd*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RINX_EVENT_GROUP_NAME_ASC*/ORDER BY rinx_event_group_name ASC, rinx_event_group_cd/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RINX_EVENT_GROUP_NAME_DESC*/ORDER BY rinx_event_group_name DESC, rinx_event_group_cd/*END*/ " +
		"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "
			)
	@Arguments( {"companyCd", "sortType", "dispCntFrom", "dispCnt"})
	public List<RinxEventGroupDto> selectByCompanyCd(Integer companyCd, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 会社による件数取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"select COUNT(1) from rinx_event_group where company_cd = /*companyCd*/"
			)
	@Arguments( {"companyCd"})
	public int selectCountByCompanyCd(Integer companyCd);

	@NoPersistentProperty("rinxEventGroupCd")
	public int insert(RinxEventGroupDto rinxEventGroupDto);

	public int update(RinxEventGroupDto rinxEventGroupDto);

	public int delete(RinxEventGroupDto rinxEventGroupDto);

	/**
	 * イベントグループコードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('rinx_event_group_rinx_event_group_cd_seq') AS SEQ")
	public Integer getCurrvalRinxEventGroupCdSeq();
}
