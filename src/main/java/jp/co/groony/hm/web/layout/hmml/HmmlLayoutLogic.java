package jp.co.groony.hm.web.layout.hmml;

import java.util.List;

import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.web.hmml.HmmlLogic;

/**
 *  レイアウト ロジック
 *
 * @author ikemoto
 *
 */
public class HmmlLayoutLogic extends HmmlLogic {

	/**
	 * 商品明細マスタ Dao
	 */
	public transient GoodsDetailsDao goodsDetailsDao;


	/**
	 * 引数の商品リストの中で金額が「会計時に入力」の商品があればtrue
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsIdList
	 * @return
	 */
	public boolean isCountPriceInputFlg(Integer companyCd, Integer officeCd, List<String> goodsIdList) {
		int cnt = goodsDetailsDao.selectCountPriceInputFlg(companyCd, officeCd, goodsIdList);
		if (cnt == 0) {
			return false;
		} else {
			return true;
		}
	}

}
