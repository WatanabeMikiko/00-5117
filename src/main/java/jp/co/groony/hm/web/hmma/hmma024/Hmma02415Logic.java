/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dto.GoodsGroupDto;

/**
 * @author abe
 *
 */
public class Hmma02415Logic extends Hmma024Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 商品グループ Dao
	 */
	public transient GoodsGroupDao goodsGroupDao;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 商品グループの作業時間取得
	 * @param 会社コード
	 * @param 商品グループ
	 * @return 商品グループ Dto
	 */
	public GoodsGroupDto selectGoodsGroupWorkingHours(Integer companyCd, String goodsGroup){

		GoodsGroupDto goodsGroupDto = this.goodsGroupDao.selectById(companyCd, goodsGroup);

		return goodsGroupDto;
	}

}
