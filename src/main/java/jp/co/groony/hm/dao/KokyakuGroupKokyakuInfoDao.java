/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.KokyakuGroupKokyakuInfoDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=KokyakuGroupKokyakuInfoDto.class)
public interface KokyakuGroupKokyakuInfoDao {

	/**
	 * @return
	 */
	public KokyakuGroupKokyakuInfoDto[] selectAll();

	/**
	 * @param kokyakuGroupKokyakuInfoDto
	 * @return
	 */
	public int insert(KokyakuGroupKokyakuInfoDto kokyakuGroupKokyakuInfoDto);

	/**
	 * @param kokyakuGroupKokyakuInfoDto
	 * @return
	 */
	public int update(KokyakuGroupKokyakuInfoDto kokyakuGroupKokyakuInfoDto);

	/**
	 * @param kokyakuGroupKokyakuInfoDto
	 * @return
	 */
	public int delete(KokyakuGroupKokyakuInfoDto kokyakuGroupKokyakuInfoDto);

	@Sql(
		"select * from kokyaku_group_kokyaku_info where company_cd = /*companyCd*/ and kokyaku_group_code = /*kokyakuGroupCode*/ and kokyaku_cd = /*kokyakuCd*/ order by kgi_item_cd"
			)
	@Arguments( {"companyCd", "kokyakuGroupCode", "kokyakuCd"})
	public List<KokyakuGroupKokyakuInfoDto> selectByKokyakuCd(Integer companyCd, Integer kokyakuGroupCode, Integer kokyakuCd);

	@Sql(
		"delete from kokyaku_group_kokyaku_info where company_cd = /*companyCd*/ and kokyaku_group_code = /*kokyakuGroupCode*/ and kokyaku_cd = /*kokyakuCd*/"
			)
	@Arguments( {"companyCd", "kokyakuCd", "kokyakuGroupCode"})
	public int deleteByKokyakuCd(Integer companyCd, Integer kokyakuCd, Integer kokyakuGroupCode);

	/**
	 * 顧客データの登録件数
	 * @param companyCd
	 * @param kokyakuGroupCode
	 * @param kgiItemCd
	 * @return
	 */
	@Sql(
		"select count(1) from kokyaku_group_kokyaku_info where company_cd = /*companyCd*/ and kokyaku_group_code = /*kokyakuGroupCode*/ and kgi_item_cd = /*kgiItemCd*/"
			)
	@Arguments( {"companyCd", "kokyakuGroupCode", "kgiItemCd"})
	public int selectCntBykgiItemCd(Integer companyCd, Integer kokyakuGroupCode, Integer kgiItemCd);

}
