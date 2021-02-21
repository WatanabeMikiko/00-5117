/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.CreditSettleActingInfoRobotPaymentDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author m.sano
 *
 */
@S2Dao(bean=CreditSettleActingInfoRobotPaymentDto.class)
public interface CreditSettleActingInfoRobotPaymentDao {

	/**
	 * @return
	 */
	public CreditSettleActingInfoRobotPaymentDto[] selectAll();

	/**
	 * @param companyCd
	 * @return
	 */
	@Arguments("company_cd")
	public CreditSettleActingInfoRobotPaymentDto selectById(Integer companyCd);

	/**
	 * @param CreditSettleActingInfoRobotPaymentDto
	 * @return
	 */
	public int insert(CreditSettleActingInfoRobotPaymentDto creditSettleActingInfoRobotPaymentDto);

	/**
	 * @param CreditSettleActingInfoRobotPaymentDto
	 * @return
	 */
	public int update(CreditSettleActingInfoRobotPaymentDto creditSettleActingInfoRobotPaymentDto);

	/**
	 * @param CreditSettleActingInfooRobotPaymentDto
	 * @return
	 */
	public int delete(CreditSettleActingInfoRobotPaymentDto creditSettleActingInfoRobotPaymentDto);

	/**
	 * 会社コードによる削除
	 * @return
	 */
	@Sql(
		"delete from credit_settle_acting_info_robot_payment where company_cd = /*companyCd*/"
			)
	@Arguments({ "companyCd" })
	public void deleteByCompanyCd(Integer companyCd);

}
