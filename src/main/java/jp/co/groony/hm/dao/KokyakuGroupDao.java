/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.KokyakuGroupDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 顧客グループDAO
 * @author Administrator
 *
 */
@S2Dao(bean=KokyakuGroupDto.class)
public interface KokyakuGroupDao {

	/**
	 * @return
	 */
	public List<KokyakuGroupDto> selectAll();

	/**
	 * @param kokyakuCd
	 * @param companyCd
	 * @param grpKokyakuCd
	 * @return
	 */
	@Arguments( { "kokyaku_cd", "company_cd", "grp_kokyaku_cd" })
	public KokyakuGroupDto selectById(Integer kokyakuCd, Integer companyCd,
			Integer grpKokyakuCd);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(KokyakuGroupDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(KokyakuGroupDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(KokyakuGroupDto dto);

	/**
	 * 顧客コードによる削除
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"kokyaku_group " +
			"WHERE " +
				"company_cd = /*companyCd*/ and kokyaku_cd = /*kokyakuCd*/ "
			)
	@Arguments( { "companyCd", "kokyakuCd" })
	public int deleteByKokyakuCd(Integer companyCd, Integer kokyakuCd);

}
