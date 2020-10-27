package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.GoodsOptionMappingDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.SqlFile;

@S2Dao(bean=GoodsOptionMappingDto.class)
public interface GoodsOptionMappingDao {

	public GoodsOptionMappingDto[] selectAll();

	@Arguments({ "company_cd", "opt_goods_id", "rlt_goods_id" })
	public GoodsOptionMappingDto selectById(Integer companyCd, String optGoodsId,
			String rltGoodsId);

	/**
	 * 
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param optGoodsId
	 * @param tenpoGroupNoAry
	 * @return
	 */
	@SqlFile
	@Arguments({ "companyCd", "optionGoodsId", "tenpoGroupNoAry" })
	public List<GoodsOptionMappingDto> selectRltGoodsItems(Integer companyCd, String optGoodsId, Integer[] tenpoGroupNoAry);

	public int insert(GoodsOptionMappingDto goodsOptionMapping);

	public int update(GoodsOptionMappingDto goodsOptionMapping);

	public int delete(GoodsOptionMappingDto goodsOptionMapping);

}
