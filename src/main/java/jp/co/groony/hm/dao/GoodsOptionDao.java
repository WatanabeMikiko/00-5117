/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.GoodsOptionDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author s.miki
 *
 */
@S2Dao(bean=GoodsOptionDto.class)
public interface GoodsOptionDao {

	/**
	 * @return
	 */
	public List<GoodsOptionDto> selectAll();

	/**
	 * @param companyCd
	 * @param gdsoptGoodsId
	 * @param gdsoptIndex
	 * @return
	 */
	@Arguments({ "company_cd", "gdsopt_goods_id", "gdsopt_index" })
	public GoodsOptionDto selectById(Integer companyCd, String gdsoptGoodsId, Integer gdsoptIndex);
	
	@Sql(
		"select * from goods_option where company_cd =/*company_cd*/ and gdsopt_goods_id = /*gdsopt_goods_id*/ " +
		"order by gdsopt_index asc"
		)
	@Arguments({ "company_cd", "gdsopt_goods_id" })
	public List<GoodsOptionDto> selectItemById(Integer companyCd, String gdsoptGoodsId);

	/**
	 * @param goodsOptionDto
	 * @return
	 */
	public int insert(GoodsOptionDto goodsOptionDto);

	/**
	 * @param goodsOptionDto
	 * @return
	 */
	public int update(GoodsOptionDto goodsOptionDto);

	/**
	 * @param goodsOptionDto
	 * @return
	 */
	/**
	 * @param goodsOptionDto
	 * @return
	 */
	@Sql(
		"delete from goods_option where company_cd = /*company_cd*/ and gdsopt_goods_id = /*gdsopt_goods_id*/"	
			)
	@Arguments({ "company_cd", "gdsopt_goods_id" })
	public int delete(Integer company_cd, String gdsopt_goods_id);

}
