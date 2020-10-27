/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.GoodsMaterialAmountDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * @author fukuie
 *
 */
@S2Dao(bean=GoodsMaterialAmountDto.class)
public interface GoodsMaterialAmountDao {

	/**
	 * @return
	 */
	public GoodsMaterialAmountDto[] selectAll();

	/**
	 * @param companyCd
	 * @param goodsId
	 * @param materialCd
	 * @param officeCd
	 * @return
	 */
	@Arguments( { "company_cd", "goods_id", "material_cd", "office_cd" })
	public GoodsMaterialAmountDto selectById(int companyCd, String goodsId,
			int materialCd, int officeCd);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(GoodsMaterialAmountDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(GoodsMaterialAmountDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(GoodsMaterialAmountDto dto);

}
