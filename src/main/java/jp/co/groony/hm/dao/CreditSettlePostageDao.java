/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.CreditSettlePostageDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=CreditSettlePostageDto.class)
public interface CreditSettlePostageDao {

	/**
	 * @return
	 */
	public CreditSettlePostageDto[] selectAll();

	/**
	 * @param companyCd
	 * @param cspPostageCd
	 * @return
	 */
	@Sql(
			"select * " +
			"from credit_settle_postage " +
			"where company_cd = /*companyCd*/ and csp_postage_cd = /*cspPostageCd*/"
			)
	@Arguments({ "companyCd", "cspPostageCd" })
	public CreditSettlePostageDto selectById(Integer companyCd,
			Integer cspPostageCd);

	/**
	 * @param creditSettlePostageDto
	 * @return
	 */
	@NoPersistentProperty("cspPostageCd")
	public int insert(CreditSettlePostageDto creditSettlePostageDto);

	/**
	 * @param creditSettlePostageDto
	 * @return
	 */
	public int update(CreditSettlePostageDto creditSettlePostageDto);

	/**
	 * @param creditSettlePostageDto
	 * @return
	 */
	public int delete(CreditSettlePostageDto creditSettlePostageDto);

	/**
	 * 会社コードによる検索
	 * @return
	 */
	@Sql(
			"select * " +
			"from credit_settle_postage " +
			"where company_cd = /*companyCd*/ " +
			"order by csp_postage_cd"
			)
	@Arguments( { "companyCd" })
	public List<CreditSettlePostageDto> selectByCompanyCd(Integer companyCd);

	/**
	 * 送料コードシーケンスを取得する
	 * @return cspr_postage_cd
	 */
	@Sql( "SELECT CURRVAL('credit_settle_postage_postage_cd_seq') AS seq")
	public Integer getCurrvalCsprPostageCdSeq();
}
