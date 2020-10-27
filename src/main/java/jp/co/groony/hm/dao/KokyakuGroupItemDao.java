/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuGroupItemDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=KokyakuGroupItemDto.class)
public interface KokyakuGroupItemDao {

	/**
	 * @return
	 */
	public KokyakuGroupItemDto[] selectAll();

	/**
	 * @param kokyakuGroupItemDto
	 * @return
	 */
	public int insert(KokyakuGroupItemDto kokyakuGroupItemDto);

	/**
	 * @param kokyakuGroupItemDto
	 * @return
	 */
	public int update(KokyakuGroupItemDto kokyakuGroupItemDto);

	/**
	 * @param kokyakuGroupItemDto
	 * @return
	 */
	public int delete(KokyakuGroupItemDto kokyakuGroupItemDto);

	@Sql(
		"select * from kokyaku_group_item where company_cd = /*companyCd*/ and kokyaku_group_code = /*kokyakuGroupCode*/ and row_no = /*rowNo*/ order by col_no"
			)
	@Arguments( {"companyCd", "kokyakuGroupCode", "rowNo"})
	public List<KokyakuGroupItemDto> selectByRowNo(Integer companyCd, Integer kokyakuGroupCode, Integer rowNo);

	/**
	 * 検索条件として使用する項目のみ取得
	 * @param companyCd
	 * @param kokyakuGroupCode
	 * @return
	 */
	@Sql(
		"select * " +
		"from kokyaku_group_item " +
		"where company_cd = /*companyCd*/ " +
		"and kokyaku_group_code = /*kokyakuGroupCode*/ " +
		"and kgi_item_search_flg = true " +
		"order by row_no, col_no"
			)
	@Arguments( {"companyCd", "kokyakuGroupCode"})
	public List<KokyakuGroupItemDto> selectForSearchByKokyakuGrpCd(Integer companyCd, Integer kokyakuGroupCode);

	@Sql(
		"delete from kokyaku_group_item where company_cd = /*companyCd*/ and kokyaku_group_code = /*kokyakuGroupCode*/"
			)
	@Arguments( {"companyCd", "kokyakuGroupCode"})
	public int deleteByKokyakuGrpCd(Integer companyCd, Integer kokyakuGroupCode);

	/**
	 * kgi_item_cdの最大値＋１を取得
	 * @param companyCd
	 * @param kokyakuGroupCode
	 * @return
	 */
	@Sql(
		"select max(kgi_item_cd)+1 from kokyaku_group_item where company_cd = /*companyCd*/ and kokyaku_group_code = /*kokyakuGroupCode*/"
			)
	@Arguments( {"companyCd", "kokyakuGroupCode"})
	public Integer selectNextKgiItemCd(Integer companyCd, Integer kokyakuGroupCode);

	/**
	 * 通知設定として使用する項目のみ取得
	 * @param companyCd
	 * @param kokyakuGroupCode
	 * @return
	 */
	@Sql(
		"select * " +
		"from kokyaku_group_item " +
		"where company_cd = /*companyCd*/ " +
		"and kokyaku_group_code = /*kokyakuGroupCode*/ " +
		"and kgi_item_attri = '" + HmConst.KGI_ITEM_ATTRI_DATE +"' " +
		"and kgi_item_notice_kbn is not null and kgi_item_notice_kbn != 0 " +
		"order by row_no, col_no"
			)
	@Arguments( {"companyCd", "kokyakuGroupCode"})
	public List<KokyakuGroupItemDto> selectForNoticeByKokyakuGrpCd(Integer companyCd, Integer kokyakuGroupCode);

	/**
	 * 通知設定として使用する項目のみ取得
	 * @param companyCd
	 * @param kokyakuGroupCode
	 * @return
	 */
	@Sql(
		"select " +
        "*, " +
        "case when kgi_item_notice_kbn = 1 then " +
        "get_item_name('" + HmConst.HCD_KOKYAKU_GRP_NOTICE_BY_MONTH + "', trim(to_char(kgi_item_notice_every, '99'))) " +
        "when kgi_item_notice_kbn = 2 then " +
        "get_item_name('" + HmConst.HCD_KOKYAKU_GRP_NOTICE_BY_YEAR + "', trim(to_char(kgi_item_notice_every, '99'))) " +
        "else null end as kgi_item_notice_every_str " +
        "from " +
        "kokyaku_group_item " +
        "where company_cd = /*companyCd*/ " +
        "and kokyaku_group_code = /*kokyakuGroupCode*/ " +
        "and kgi_item_cd = /*kgiItemCd*/"
			)
	@Arguments( {"companyCd", "kokyakuGroupCode", "kgiItemCd"})
	public KokyakuGroupItemDto selectByKgiItemCd(Integer companyCd, Integer kokyakuGroupCode, Integer kgiItemCd);

}

