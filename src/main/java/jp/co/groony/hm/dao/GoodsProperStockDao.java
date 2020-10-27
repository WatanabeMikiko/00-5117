/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.GoodsProperStockDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * @author shirokawa
 *
 */
@S2Dao(bean=GoodsProperStockDto.class)
public interface GoodsProperStockDao {

	/**
	 * @return
	 */
	public GoodsProperStockDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param goodsSalesKbn
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "goods_id", "goods_sales_kbn" })
	public GoodsProperStockDto selectById(Integer companyCd, Integer officeCd,
			String goodsId, String goodsSalesKbn);

	/**
	 * @param goodsProperStockDto
	 * @return
	 */
	public int insert(GoodsProperStockDto goodsProperStockDto);

	/**
	 * @param goodsProperStockDto
	 * @return
	 */
	public int update(GoodsProperStockDto goodsProperStockDto);

	/**
	 * @param goodsProperStockDto
	 * @return
	 */
	public int delete(GoodsProperStockDto goodsProperStockDto);

}
