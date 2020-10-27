/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SpecialDiscountDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=SpecialDiscountDto.class)
public interface SpecialDiscountDao {

	/**
	 * @return
	 */
	public SpecialDiscountDto[] selectAll();

	/**
	 * @param companyCd
	 * @param specialDiscountId
	 * @return
	 */
	@Sql(
		"select * from special_discount where company_cd = /*companyCd*/ and special_discount_id = /*specialDiscountId*/"
			)
	@Arguments({ "companyCd", "specialDiscountId" })
	public SpecialDiscountDto selectById(Integer companyCd,
			Integer specialDiscountId);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"select * from special_discount where company_cd = /*companyCd*/ order by disp_order"
			)
	@Arguments({ "companyCd" })
	public List<SpecialDiscountDto> selectByCompanyCd(Integer companyCd);

	/**
	 * @param specialDiscountDto
	 * @return
	 */
	@NoPersistentProperty("specialDiscountId")
	public int insert(SpecialDiscountDto specialDiscountDto);

	/**
	 * @param specialDiscountDto
	 * @return
	 */
	public int update(SpecialDiscountDto specialDiscountDto);

	/**
	 * @param specialDiscountDto
	 * @return
	 */
	public int delete(SpecialDiscountDto specialDiscountDto);

}
