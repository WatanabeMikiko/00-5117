/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.GoodsSpecificEquipmentDao;
import jp.co.groony.hm.dao.SpecificEquipmentDao;
import jp.co.groony.hm.dto.GoodsSpecificEquipmentDto;
import jp.co.groony.hm.dto.SpecificEquipmentDto;

/**
 * 特定機材を選択する（編集）
 *
 * @author ikemoto
 *
 */
public class Hmma024A6Logic extends Hmma024Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 特定機材テーブルDAO
	 */
	public SpecificEquipmentDao specificEquipmentDao;

	/**
	 * 特定機材利用商品テーブルDAO
	 */
	public GoodsSpecificEquipmentDao goodsSpecificEquipmentDao;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 特定機材の取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<SpecificEquipmentDto> getSpecificEquipmentDtoList(final Integer companyCd) {

		return specificEquipmentDao.selectByCompanyCd(companyCd);

	}

	/**
	 * 商品に紐付く特定機材を取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public List<GoodsSpecificEquipmentDto> getGoodsSpecificEquipmentDtoList(final Integer companyCd, final String goodsId) {

		return goodsSpecificEquipmentDao.selectByGoodsId(companyCd, goodsId);

	}
	
	/**
	 * 商品に紐付く特定機材を取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public List<GoodsSpecificEquipmentDto> getMmGoodsSpecificEquipmentDtoList(final Integer companyCd, final String goodsId) {

		return goodsSpecificEquipmentDao.selectByMmGoodsId(companyCd, goodsId);

	}

}
