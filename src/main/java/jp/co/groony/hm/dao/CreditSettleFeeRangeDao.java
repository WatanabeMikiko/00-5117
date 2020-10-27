/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.CreditSettleFeeRangeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=CreditSettleFeeRangeDto.class)
public interface CreditSettleFeeRangeDao {

	/**
	 * @return
	 */
	public CreditSettleFeeRangeDto[] selectAll();

	/**
	 * @param creditSettleFeeRangeDto
	 * @return
	 */
	public int insert(CreditSettleFeeRangeDto creditSettleFeeRangeDto);

	/**
	 * @param creditSettleFeeRangeDto
	 * @return
	 */
	public int update(CreditSettleFeeRangeDto creditSettleFeeRangeDto);

	/**
	 * @param creditSettleFeeRangeDto
	 * @return
	 */
	public int delete(CreditSettleFeeRangeDto creditSettleFeeRangeDto);

	/**
	 * 範囲指定
	 * @return
	 */
	@Sql(
		"select csfr_fee from credit_settle_fee_range where company_cd = /*companyCd*/ and csfr_method_cd = /*csfrMethodCd*/ and csfr_from_money <= /*amount*/ and csfr_to_money > /*amount*/"
			)
	@Arguments({ "companyCd", "csfrMethodCd", "amount" })
	public Integer selectCsfrFeeByAmount(Integer companyCd, String csfrMethodCd, Integer amount);

	/**
	 * 決済方法による取得
	 * @return
	 */
	@Sql(
		"select * from credit_settle_fee_range where company_cd = /*companyCd*/ and csfr_method_cd = /*csfrMethodCd*/ order by csfr_from_money"
			)
	@Arguments({ "companyCd", "csfrMethodCd" })
	public List<CreditSettleFeeRangeDto> selectCsfrFeeByMethodCd(Integer companyCd, String csfrMethodCd);

	/**
	 * 決済方法による削除
	 * @return
	 */
	@Sql(
		"delete from credit_settle_fee_range where company_cd = /*companyCd*/ and csfr_method_cd = /*csfrMethodCd*/"
			)
	@Arguments({ "companyCd", "csfrMethodCd" })
	public void deleteCsfrFeeByMethodCd(Integer companyCd, String csfrMethodCd);

}
