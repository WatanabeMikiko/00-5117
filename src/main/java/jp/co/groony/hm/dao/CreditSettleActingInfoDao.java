/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.CreditSettleActingInfoDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=CreditSettleActingInfoDto.class)
public interface CreditSettleActingInfoDao {

	/**
	 * @return
	 */
	public CreditSettleActingInfoDto[] selectAll();

	/**
	 * @param companyCd
	 * @return
	 */
	@Arguments("company_cd")
	public CreditSettleActingInfoDto selectById(Integer companyCd);

	/**
	 * @param creditSettleActingInfoDto
	 * @return
	 */
	public int insert(CreditSettleActingInfoDto creditSettleActingInfoDto);

	/**
	 * @param creditSettleActingInfoDto
	 * @return
	 */
	public int update(CreditSettleActingInfoDto creditSettleActingInfoDto);

	/**
	 * @param creditSettleActingInfoDto
	 * @return
	 */
	public int delete(CreditSettleActingInfoDto creditSettleActingInfoDto);

	/**
	 * 会社コードによる削除
	 * @return
	 */
	@Sql(
		"delete from credit_settle_acting_info where company_cd = /*companyCd*/"
			)
	@Arguments({ "companyCd" })
	public void deleteByCompanyCd(Integer companyCd);

}
