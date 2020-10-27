/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.KokyakuGroupItemOptionDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=KokyakuGroupItemOptionDto.class)
public interface KokyakuGroupItemOptionDao {

	/**
	 * @return
	 */
	public KokyakuGroupItemOptionDto[] selectAll();

	/**
	 * @param kokyakuGroupItemOptionDto
	 * @return
	 */
	public int insert(KokyakuGroupItemOptionDto kokyakuGroupItemOptionDto);

	/**
	 * @param kokyakuGroupItemOptionDto
	 * @return
	 */
	public int update(KokyakuGroupItemOptionDto kokyakuGroupItemOptionDto);

	/**
	 * @param kokyakuGroupItemOptionDto
	 * @return
	 */
	public int delete(KokyakuGroupItemOptionDto kokyakuGroupItemOptionDto);

	@Sql(
		"delete from kokyaku_group_item_option where company_cd = /*companyCd*/ and kokyaku_group_code = /*kokyakuGroupCode*/ and kgi_item_cd = /*kgiItemCd*/"
			)
	@Arguments( {"companyCd", "kokyakuGroupCode", "kgiItemCd"})
	public int deleteByKgiItemCd(Integer companyCd, Integer kokyakuGroupCode, Integer kgiItemCd);

	@Sql(
		"select * from kokyaku_group_item_option where company_cd = /*companyCd*/ and kokyaku_group_code = /*kokyakuGroupCode*/ and kgi_item_cd = /*kgiItemCd*/ order by to_number(value, '999999')"
			)
	@Arguments( {"companyCd", "kokyakuGroupCode", "kgiItemCd"})
	public List<KokyakuGroupItemOptionDto> selectByKgiItemCd(Integer companyCd, Integer kokyakuGroupCode, Integer kgiItemCd);

	/**
	 * 項目数の取得
	 * @param companyCd
	 * @param kokyakuGroupCode
	 * @param kgiItemCd
	 * @return
	 */
	@Sql(
		"select count(1) from kokyaku_group_item_option where company_cd = /*companyCd*/ and kokyaku_group_code = /*kokyakuGroupCode*/ and kgi_item_cd = /*kgiItemCd*/"
			)
	@Arguments( {"companyCd", "kokyakuGroupCode", "kgiItemCd"})
	public int selectCntByKgiItemCd(Integer companyCd, Integer kokyakuGroupCode, Integer kgiItemCd);

}
