package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.RinxEventGroupMapDto;

/**
 * イベント用店舗グループに所属する店舗DAO
 * @author kakuta
 *
 */
@S2Dao(bean=RinxEventGroupMapDto.class)
public interface RinxEventGroupMapDao {

	/**
	 * イベントグループに所属する店舗名リスト
	 *
	 * @param companyCd
	 * @param eventGroupCd
	 * @return
	 */
	@Sql(
		"select o.office_cd, o.of_name from rinx_event_group_map g_map " +
		"inner join office o " +
		"on (o.company_cd = g_map.company_cd and o.office_cd = g_map.office_cd) " +
		"where " +
		"g_map.company_cd = /*companyCd*/ " +
		"and g_map.rinx_event_group_cd = /*eventGroupCd*/ " +
		"order by o.of_sort_no"
			)
	@Arguments( {"companyCd", "eventGroupCd"})
	public List<OfficeDto> selectOfficeList(Integer companyCd, Integer eventGroupCd);


	public int insert(RinxEventGroupMapDto rinxEventGroupMapDto);

	public int update(RinxEventGroupMapDto rinxEventGroupMapDto);

	public int delete(RinxEventGroupMapDto rinxEventGroupMapDto);

	public int insertBatch(List<RinxEventGroupMapDto> rinxEventTeamDto);

	/**
	 * 店舗コードリストのレコードを削除する
	 * @author kakuta
	 * 
	 * @param 会社コード
	 * @param イベントグループコード
	 * @param 店舗コードリスト
	 * @return 削除件数
	 */
	@Sql("DELETE FROM rinx_event_group_map WHERE company_cd = /*companyCd*/ AND rinx_event_group_cd = /*eventGroupCd*/ AND office_cd IN /*officeCdList*/(1,2);")
	@Arguments( {"companyCd", "eventGroupCd", "officeCdList"})
	public int deleteByOfficeCdList(Integer companyCd, Integer rinxEventGroupCd, List<Integer> officeCdList);
}
