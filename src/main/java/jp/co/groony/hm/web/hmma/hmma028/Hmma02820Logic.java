/**
 * 予約管理
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.util.List;

import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dto.GoodsGroupDto;

/**
 * 予約管理ダイアログ ご予約 サービス 商品選択フレーム ロジック
 * @author abe
 *
 */
public class Hmma02820Logic extends Hmma028Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 商品グループ Dao
	 */
	public transient GoodsGroupDao goodsGroupDao;

	public String getGoodsGroup(Integer companyCd, Integer officeCd) {
		List<GoodsGroupDto> goodsGroupTempItems = this.goodsGroupDao.selectByOfficeCd(companyCd, officeCd);
		if (goodsGroupTempItems != null && goodsGroupTempItems.size() > 0) {
			return goodsGroupTempItems.get(0).getGoodsGroup();
		}
		return null;
	}
}
