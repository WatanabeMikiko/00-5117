/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.CreditSettleActingInfoVeritransDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author m.sano
 *
 */
@S2Dao(bean=CreditSettleActingInfoVeritransDto.class)
public interface CreditSettleActingInfoVeritransDao {

	/**
	 * @return
	 */
	public CreditSettleActingInfoVeritransDto[] selectAll();

	/**
	 * @param companyCd
	 * @return
	 */
	@Arguments("company_cd")
	public CreditSettleActingInfoVeritransDto selectById(Integer companyCd);

	/**
	 * @param CreditSettleActingInfoVeritransDto
	 * @return
	 */
	public int insert(CreditSettleActingInfoVeritransDto creditSettleActingInfoVeritransDto);

	/**
	 * @param CreditSettleActingInfoVeritransDto
	 * @return
	 */
	public int update(CreditSettleActingInfoVeritransDto creditSettleActingInfoVeritransDto);

	/**
	 * @param CreditSettleActingInfoVeritransDto
	 * @return
	 */
	public int delete(CreditSettleActingInfoVeritransDto creditSettleActingInfoVeritransDto);

	/**
	 * 会社コードによる削除
	 * @return
	 */
	@Sql(
		"delete from credit_settle_acting_info_veritrans where company_cd = /*companyCd*/"
			)
	@Arguments({ "companyCd" })
	public void deleteByCompanyCd(Integer companyCd);

}
