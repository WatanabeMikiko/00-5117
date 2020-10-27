/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.GoodsMaterialDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author Administrator
 *
 */
@S2Dao(bean=GoodsMaterialDto.class)
public interface GoodsMaterialDao {

	/**
	 * @return
	 */
	public GoodsMaterialDto[] selectAll();

	/**
	 * @param companyCd
	 * @param goodsId
	 * @param materialCd
	 * @return
	 */
	@Arguments( { "company_cd", "goods_id", "material_cd" })
	public GoodsMaterialDto selectById(Integer companyCd, String goodsId,
			Integer materialCd);

	/**
	 * 原材料コードで件数取得
	 */
	@Sql("SELECT count(1) FROM goods_material WHERE company_cd = /*companyCd*/ AND material_cd = /*materialCd*/")
	@Arguments( { "companyCd", "materialCd" })
	public int selCntByMatcd(Integer companyCd, Integer materialCd);
	
	
	/**
	 * @param dto
	 * @return
	 */
	public int insert(GoodsMaterialDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(GoodsMaterialDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(GoodsMaterialDto dto);

	/**
	 * 商品IDで削除
	 */
	@Sql("DELETE FROM goods_material WHERE company_cd = /*companyCd*/ AND goods_id = /*goodsId*/")
	@Arguments( { "companyCd", "goodsId" })
	public int deleteByGoodsId(Integer companyCd, String goodsId);

}
