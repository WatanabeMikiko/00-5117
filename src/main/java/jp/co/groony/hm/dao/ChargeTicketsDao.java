/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.ChargeTicketsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=ChargeTicketsDto.class)
public interface ChargeTicketsDao {

	/**
	 * @return
	 */
	public ChargeTicketsDto[] selectAll();

	/**
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	@Sql(
		"select * from charge_tickets where company_cd = /*companyCd*/ and goods_id = /*goodsId*/"
			)
	@Arguments({ "companyCd", "goodsId" })
	public ChargeTicketsDto selectById(Integer companyCd, String goodsId);

	/**
	 * @param chargeTicketsDto
	 * @return
	 */
	public int insert(ChargeTicketsDto chargeTicketsDto);

	/**
	 * @param chargeTicketsDto
	 * @return
	 */
	public int update(ChargeTicketsDto chargeTicketsDto);

	/**
	 * @param chargeTicketsDto
	 * @return
	 */
	public int delete(ChargeTicketsDto chargeTicketsDto);

}
