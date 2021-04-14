package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.GoodsInOutCostDto;

/**
 * 入出庫原価DAO
 * @author kakuta
 *
 */
@S2Dao(bean=GoodsInOutCostDto.class)
public interface GoodsInOutCostDao {

	public GoodsInOutCostDto[] selectAll();

	@Sql(
		"SELECT * " +
		"FROM goods_in_out_cost " +
		"WHERE company_cd = /*company_cd*/ " +
		"AND office_cd = /*office_cd*/ " +
		"AND term_id = /*term_id*/ " +
		"AND goods_in_out_no = /*goods_in_out_no*/ " +
		"AND goods_cost_no = /*goods_cost_no*/ ")
	@Arguments({ "company_cd", "office_cd", "term_id", "goods_in_out_no", "goods_cost_no" })
	public GoodsInOutCostDto selectById(Integer companyCd, Integer officeCd, String termId, Integer goodsInOutNo,
			Integer goodsCostNo);

	public int insert(GoodsInOutCostDto goodsInOutCostDto);

	public int update(GoodsInOutCostDto goodsInOutCostDto);

	public int delete(GoodsInOutCostDto goodsInOutCostDto);

	@Sql(
		"SELECT * " +
		"FROM goods_in_out_cost " +
		"WHERE company_cd = /*company_cd*/ " +
		"AND office_cd = /*office_cd*/ " +
		"AND term_id = /*term_id*/ " +
		"AND goods_in_out_no = /*goods_in_out_no*/ ")
	@Arguments({ "company_cd", "office_cd", "term_id", "goods_in_out_no" })
	public List<GoodsInOutCostDto> selectByGoodsInOutNo(Integer companyCd, Integer officeCd, String termId, Integer goodsInOutNo);
}
