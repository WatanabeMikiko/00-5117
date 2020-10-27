/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.GoodsSectionStaffDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 商品部門とスタッフ（販促ユーザ）との紐付け
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=GoodsSectionStaffDto.class)
public interface GoodsSectionStaffDao {

	/**
	 * primary key
	 * @param companyCd
	 * @param sectionCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"select * from goods_section_staff where company_cd = /*companyCd*/ and section_cd = /*sectionCd*/ and ha_user_id = /*haUserId*/"
			)
	@Arguments( { "companyCd", "sectionCd", "haUserId" })
	public GoodsSectionStaffDto selectById(Integer companyCd, Integer sectionCd, String haUserId);

	/**
	 * スタッフに紐付く部門
	 * （部門全体は含めない）
	 *
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"select gss.* from goods_section_staff gss " +
		"inner join goods_section gs on (gs.company_cd = gss.company_cd and gs.section_cd = gss.section_cd) " +
		"where gss.company_cd = /*companyCd*/ and gss.ha_user_id = /*haUserId*/ " +
		"order by gs.dsp_order"
			)
	@Arguments( { "companyCd", "haUserId" })
	public List<GoodsSectionStaffDto> selectByHaUserId(Integer companyCd, String haUserId);

	/**
	 * @param goodsSectionStaffDto
	 * @return
	 */
	public int insert(GoodsSectionStaffDto goodsSectionStaffDto);

	/**
	 * @param goodsSectionStaffDto
	 * @return
	 */
	public int update(GoodsSectionStaffDto goodsSectionStaffDto);

	/**
	 * @param goodsSectionStaffDto
	 * @return
	 */
	public int delete(GoodsSectionStaffDto goodsSectionStaffDto);

}
