/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.CreditSettlePostageRangeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=CreditSettlePostageRangeDto.class)
public interface CreditSettlePostageRangeDao {

	/**
	 * @return
	 */
	public CreditSettlePostageRangeDto[] selectAll();

	/**
	 * @param creditSettlePostageRangeDto
	 * @return
	 */
	public int insert(CreditSettlePostageRangeDto creditSettlePostageRangeDto);

	/**
	 * @param creditSettlePostageRangeDto
	 * @return
	 */
	public int update(CreditSettlePostageRangeDto creditSettlePostageRangeDto);

	/**
	 * @param creditSettlePostageRangeDto
	 * @return
	 */
	public int delete(CreditSettlePostageRangeDto creditSettlePostageRangeDto);

	/**
	 * 商品合計金額別送料
	 * @return
	 */
	@Sql(
		"select " +
		"company_cd, " +
		"cspr_postage_cd, " +
		"cspr_from_money, " +
		"cspr_to_money, " +
		"cspr_postage, " +
		"case when cspr_postage_kbn is null then '0' else cspr_postage_kbn end as cspr_postage_kbn " +
		"from credit_settle_postage_range where company_cd = /*companyCd*/ and cspr_postage_cd = /*csprPostageCd*/ and cspr_from_money <= /*subtotal*/ and cspr_to_money > /*subtotal*/"
			)
	@Arguments({ "companyCd", "csprPostageCd", "subtotal" })
	public CreditSettlePostageRangeDto selectCsprPostageBySubtotal(Integer companyCd, Integer csprPostageCd, Integer subtotal);

	/**
	 * 送料コードによる取得
	 * @return
	 */
	@Sql(
		"select " +
		"company_cd, " +
		"cspr_postage_cd, " +
		"cspr_from_money, " +
		"cspr_to_money, " +
		"cspr_postage, " +
		"case when cspr_postage_kbn is null then '0' else cspr_postage_kbn end as cspr_postage_kbn " +
		"from credit_settle_postage_range where company_cd = /*companyCd*/ and cspr_postage_cd = /*csprPostageCd*/ order by cspr_from_money"
			)
	@Arguments({ "companyCd", "csprPostageCd" })
	public List<CreditSettlePostageRangeDto> selectCsprPostageByPostageCd(Integer companyCd, Integer csprPostageCd);

	/**
	 * 送料コードによる削除
	 * @return
	 */
	@Sql(
		"delete from credit_settle_postage_range where company_cd = /*companyCd*/ and cspr_postage_cd = /*csprPostageCd*/"
			)
	@Arguments({ "companyCd", "csprPostageCd" })
	public void deleteCsprPostageByPostageCd(Integer companyCd, Integer csprPostageCd);

}
