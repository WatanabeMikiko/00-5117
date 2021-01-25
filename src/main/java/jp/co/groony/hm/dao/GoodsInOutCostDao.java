package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

import jp.co.groony.hm.dto.GoodsInOutCostDto;

@S2Dao(bean=GoodsInOutCostDto.class)
public interface GoodsInOutCostDao {

	public GoodsInOutCostDto[] selectAll();

	@Arguments({ "company_cd", "office_cd", "term_id", "goods_in_out_no", "goods_cost_no" })
	public GoodsInOutCostDto selectById(Integer companyCd, Integer officeCd, String termId, Integer goodsInOutNo,
			Integer goodsCostNo);

	public int insert(GoodsInOutCostDto goodsInOutCostDto);

	public int update(GoodsInOutCostDto goodsInOutCostDto);

	public int delete(GoodsInOutCostDto goodsInOutCostDto);

	@Arguments({ "company_cd", "office_cd", "term_id", "goods_in_out_no" })
	public List<GoodsInOutCostDto> selectByGoodsInOutNo(Integer companyCd, Integer officeCd, String termId, Integer goodsInOutNo);

}
