/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.OrderFormDetailsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 注文明細テーブル
 *
 * @author kakuta
 */
@S2Dao(bean=OrderFormDetailsDto.class)
public interface OrderFormDetailsDao {

	/**
	 * @author kakuta
	 *
	 * @return
	 */
	public OrderFormDetailsDto[] selectAll();

	/**
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param orderNo
	 * @param orderDetailsNo
	 * @return
	 */
	@Arguments( { "company_cd", "office_cd", "order_no", "order_details_no" })
	public OrderFormDetailsDto selectById(Integer companyCd, Integer officeCd,
			Integer orderNo, Integer orderDetailsNo);

	/**
	 * 注文番号をキーに取得
	 *
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param orderNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"ofd.*, " +
				"true as preOrderFlag " +
			"FROM " +
				"order_form_details ofd " +
			"WHERE " +
				"ofd.company_cd = /*companyCd*/ " +
			"AND " +
				"ofd.office_cd = /*officeCd*/ " +
			"AND " +
				"ofd.order_no = /*orderNo*/ "
	)
	@Arguments( { "companyCd", "officeCd", "orderNo" })
	public List<OrderFormDetailsDto> selectByOrderNo(
			Integer sessionCompanyCd, Integer sessionOfficeCd, Integer orderNo);

	/**
	 * @author kakuta
	 *
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	@NoPersistentProperty("orderDetailsNo")
	public int insert(OrderFormDetailsDto dto);

	/**
	 * @author kakuta
	 *
	 * @param dto
	 * @return
	 */
	public int update(OrderFormDetailsDto dto);

	/**
	 * @author kakuta
	 *
	 * @param dto
	 * @return
	 */
	public int delete(OrderFormDetailsDto dto);

}
