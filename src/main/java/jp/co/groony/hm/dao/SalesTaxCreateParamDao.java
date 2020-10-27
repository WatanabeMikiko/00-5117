/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesTaxCreateParamDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * 売上消費税移行バッチパラメータDAO
 * @author kakuta
 */
@S2Dao(bean=SalesTaxCreateParamDto.class)
public interface SalesTaxCreateParamDao {

	/**
	 * @author kakuta
	 * 
	 * @return
	 */
	public List<SalesTaxCreateParamDto> selectAll();

	/**
	 * @author kakuta
	 * 
	 * @param paramNo
	 * @return
	 */
	@Arguments("param_no")
	public SalesTaxCreateParamDto selectById(Integer paramNo);

	/**
	 * @author kakuta
	 * 
	 * @param salesTaxCreateParamDto
	 * @return
	 */
	public int insert(SalesTaxCreateParamDto salesTaxCreateParamDto);

	/**
	 * @author kakuta
	 * 
	 * @param salesTaxCreateParamDto
	 * @return
	 */
	public int update(SalesTaxCreateParamDto salesTaxCreateParamDto);

	/**
	 * @author kakuta
	 * 
	 * @param salesTaxCreateParamDto
	 * @return
	 */
	public int delete(SalesTaxCreateParamDto salesTaxCreateParamDto);

}
