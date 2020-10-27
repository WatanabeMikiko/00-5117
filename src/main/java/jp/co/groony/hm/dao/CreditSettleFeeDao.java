/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.CreditSettleFeeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=CreditSettleFeeDto.class)
public interface CreditSettleFeeDao {

	/**
	 * @return
	 */
	public CreditSettleFeeDto[] selectAll();

	/**
	 * @param companyCd
	 * @param csfMethodCd
	 * @return
	 */
	@Arguments({ "company_cd", "csf_method_cd" })
	public CreditSettleFeeDto selectById(Integer companyCd, String csfMethodCd);

	/**
	 * @param creditSettleFeeDto
	 * @return
	 */
	public int insert(CreditSettleFeeDto creditSettleFeeDto);

	/**
	 * @param creditSettleFeeDto
	 * @return
	 */
	public int update(CreditSettleFeeDto creditSettleFeeDto);

	/**
	 * @param creditSettleFeeDto
	 * @return
	 */
	public int delete(CreditSettleFeeDto creditSettleFeeDto);

	/**
	 * 会社コードによる検索
	 * @return
	 */
	@Sql(
			"select csf.*, hm.item_name as csf_method_name " +
			"from credit_settle_fee csf, hanyou_mast hm " +
			"where hm.hanyou_cd = '0000000104' " +
			"and hm.item_cd = csf.csf_method_cd " +
			"and company_cd = /*companyCd*/ " +
			"order by hm.dsp_order"
			)
	@Arguments( { "companyCd" })
	public List<CreditSettleFeeDto> selectByCompanyCd(Integer companyCd);

	/**
	 * 会社コード、決済方法による件数
	 * @return
	 */
	@Sql(
			"select count(1) " +
			"from credit_settle_fee " +
			"where company_cd = /*companyCd*/ " +
			"and csf_method_cd = /*csfMethodCd*/"
			)
	@Arguments( { "companyCd", "csfMethodCd" })
	public int selectCntByCompanyCdMethod(Integer companyCd, String csfMethodCd);

	/**
	 * 会社コード、決済方法による検索
	 * @return
	 */
	@Sql(
			"select csf.*, hm.item_name as csf_method_name " +
			"from credit_settle_fee csf, hanyou_mast hm " +
			"where hm.hanyou_cd = '0000000104' " +
			"and hm.item_cd = csf.csf_method_cd " +
			"and company_cd = /*companyCd*/ " +
			"and csf_method_cd = /*csfMethodCd*/"
			)
	@Arguments( { "companyCd", "csfMethodCd" })
	public CreditSettleFeeDto selectByCompanyCdMethod(Integer companyCd, String csfMethodCd);

}
