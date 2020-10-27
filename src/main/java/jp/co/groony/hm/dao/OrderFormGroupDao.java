/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.OrderFormGroupDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 注文グループ
 *
 * @author kakuta
 */
@S2Dao(bean=OrderFormGroupDto.class)
public interface OrderFormGroupDao {

	/**
	 * @author kakuta
	 *
	 * @return
	 */
	public OrderFormGroupDto[] selectAll();

	/**
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param orderNo
	 * @param goodsGroup
	 * @return
	 */
	@Arguments( { "company_cd", "office_cd", "order_no", "goods_group" })
	public OrderFormGroupDto selectById(
			Integer companyCd, Integer officeCd, Integer orderNo, String goodsGroup);

	/**
	 * 注文番号をキーに取得
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param orderNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"ofg.*, " +
				"true as preOrderFlag " +
			"FROM " +
				"order_form_group ofg " +
			"WHERE " +
				"ofg.company_cd = /*companyCd*/ " +
			"AND " +
				"ofg.office_cd = /*officeCd*/ " +
			"AND " +
				"ofg.order_no = /*orderNo*/ "
	)
	@Arguments( { "companyCd", "officeCd", "orderNo" })
	public List<OrderFormGroupDto> selectByOrderNo(
			Integer sessionCompanyCd, Integer sessionOfficeCd, Integer orderNo);

	/**
	 * @author kakuta
	 *
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(OrderFormGroupDto dto);

	/**
	 * @author kakuta
	 *
	 * @param dto
	 * @return
	 */
	public int update(OrderFormGroupDto dto);

	/**
	 * @author kakuta
	 *
	 * @param dto
	 * @return
	 */
	public int delete(OrderFormGroupDto dto);

}
