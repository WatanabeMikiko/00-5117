/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PriceCoefficientDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author nishiki
 *
 */
@S2Dao(bean=PriceCoefficientDto.class)
public interface PriceCoefficientDao {

	/**
	 * @return
	 */
	public PriceCoefficientDto[] selectAll();

	/**
	 * @param companyCd
	 * @param salesGroupingCd
	 * @return
	 */
	@Sql(
        "select * from price_coefficient where company_cd = /*companyCd*/ and sales_grouping_cd = /*salesGroupingCd*/"
		)
	@Arguments({ "companyCd", "salesGroupingCd" })
	public PriceCoefficientDto selectById(Integer companyCd, String salesGroupingCd);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"select * from price_coefficient where company_cd = /*companyCd*/ order by disp_order"
			)
	@Arguments({ "companyCd" })
	public List<PriceCoefficientDto> selectByCompanyCd(Integer companyCd);

	/**
	 * @param priceCoefficientDto
	 * @return
	 */
	@NoPersistentProperty("salesGroupingCd")
	public int insert(PriceCoefficientDto priceCoefficientDto);

	/**
	 * @param priceCoefficientDto
	 * @return
	 */
	public int update(PriceCoefficientDto priceCoefficientDto);

	/**
	 * @param priceCoefficientDto
	 * @return
	 */
	public int delete(PriceCoefficientDto priceCoefficientDto);

}
