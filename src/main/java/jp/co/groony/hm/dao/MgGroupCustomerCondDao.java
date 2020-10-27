/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MgGroupCustomerCondDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * メルマガ配信顧客条件
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=MgGroupCustomerCondDto.class)
public interface MgGroupCustomerCondDao {

	/**
	 * @return
	 */
	public MgGroupCustomerCondDto[] selectAll();

	/**
	 * @param companyCd
	 * @param mgNo
	 * @param mgcCondKbn
	 * @param mgcItemCd
	 * @return
	 */
	@Arguments({ "company_cd", "mg_no", "mgc_cond_kbn", "mgc_item_cd" })
	public MgGroupCustomerCondDto selectById(Integer companyCd, Integer mgNo,
			String mgcCondKbn, String mgcItemCd);

	/**
	 * @param companyCd
	 * @param mgNo
	 * @return
	 */
	@Sql("SELECT * FROM mg_group_customer_cond WHERE company_cd=/*companyCd*/ and mg_no =/*mgNo*/")
	@Arguments({ "companyCd", "mgNo" })
	public List<MgGroupCustomerCondDto> selectByMgNo(Integer companyCd, Integer mgNo);

	/**
	 * @param companyCd
	 * @param mgNo
	 * @return
	 */
	@Sql("DELETE FROM mg_group_customer_cond WHERE company_cd=/*companyCd*/ and mg_no =/*mgNo*/")
	@Arguments({ "companyCd", "mgNo" })
	public int deleteByMgNo(Integer companyCd, Integer mgNo);

	/**
	 * @param mgGroupCustomerCondDto
	 * @return
	 */
	public int insert(MgGroupCustomerCondDto mgGroupCustomerCondDto);

	/**
	 * @param mgGroupCustomerCondDto
	 * @return
	 */
	public int update(MgGroupCustomerCondDto mgGroupCustomerCondDto);

	/**
	 * @param mgGroupCustomerCondDto
	 * @return
	 */
	public int delete(MgGroupCustomerCondDto mgGroupCustomerCondDto);

}
