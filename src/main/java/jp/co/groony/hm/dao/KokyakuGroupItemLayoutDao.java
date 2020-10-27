/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.KokyakuGroupItemLayoutDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=KokyakuGroupItemLayoutDto.class)
public interface KokyakuGroupItemLayoutDao {

	/**
	 * @return
	 */
	public KokyakuGroupItemLayoutDto[] selectAll();

	/**
	 * @param companyCd
	 * @param kokyakuGroupCode
	 * @param lowNo
	 * @return
	 */
	@Arguments({ "company_cd", "kokyaku_group_code", "row_no" })
	public KokyakuGroupItemLayoutDto selectById(Integer companyCd,
			Integer kokyakuGroupCode, Integer rowNo);

	/**
	 * @param kokyakuGroupItemLayoutDto
	 * @return
	 */
	public int insert(KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto);

	/**
	 * @param kokyakuGroupItemLayoutDto
	 * @return
	 */
	public int update(KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto);

	/**
	 * @param kokyakuGroupItemLayoutDto
	 * @return
	 */
	public int delete(KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto);

	@Sql(
		"delete from kokyaku_group_item_layout where company_cd = /*companyCd*/ and kokyaku_group_code = /*kokyakuGroupCode*/"
			)
	@Arguments( {"companyCd", "kokyakuGroupCode"})
	public int deleteByKGrpCd(Integer companyCd, Integer kokyakuGroupCode);

	@Sql(
		"select * from kokyaku_group_item_layout where company_cd = /*companyCd*/ and kokyaku_group_code = /*kokyakuGroupCode*/ order by row_no"
			)
	@Arguments( {"companyCd", "kokyakuGroupCode"})
	public List<KokyakuGroupItemLayoutDto> selectByKGrpCd(Integer companyCd, Integer kokyakuGroupCode);

}
