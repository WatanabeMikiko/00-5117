/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.GoodsGoodsPriceNewDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 新商品金額DAO
 * @author kakuta
 *
 */
@S2Dao(bean=GoodsGoodsPriceNewDto.class)
public interface GoodsGoodsPriceNewDao {

	/**
	 * @author kakuta
	 * 
	 * @return
	 */
	public GoodsGoodsPriceNewDto[] selectAll();

	/**
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param goodsId
	 * @param officeCd
	 * @return
	 */
	@Arguments({ "company_cd", "goods_id", "office_cd" })
	public GoodsGoodsPriceNewDto selectById(Integer companyCd, String goodsId,
			Integer officeCd);

	/**
	 * @author kakuta
	 * 
	 * @param goodsGoodsPriceNewDto
	 * @return
	 */
	public int insert(GoodsGoodsPriceNewDto goodsGoodsPriceNewDto);

	/**
	 * @author kakuta
	 * 
	 * @param goodsGoodsPriceNewDto
	 * @return
	 */
	public int update(GoodsGoodsPriceNewDto goodsGoodsPriceNewDto);

	/**
	 * @author kakuta
	 * 
	 * @param goodsGoodsPriceNewDto
	 * @return
	 */
	public int delete(GoodsGoodsPriceNewDto goodsGoodsPriceNewDto);

	/**
	 * 商品IDをキーにレコード削除
	 * @author kakuta
	 * 
	 * @param goodsGoodsPriceNewDto
	 * @return
	 */
	@Sql(
			"DELETE FROM goods_goods_price_new WHERE company_cd = /*companyCd*/ AND goods_id = /*goodsId*/"
			)
	@Arguments( {"companyCd", "goodsId"} )
	public void deleteByGoodsId(Integer companyCd, String goodsId);
}
