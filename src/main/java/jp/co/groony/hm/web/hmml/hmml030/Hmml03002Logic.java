/**
 *
 */
package jp.co.groony.hm.web.hmml.hmml030;

import java.util.List;

import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;



/**
 * LMアプリ用会員ページ － 予約日時選択画面　ロジック
 *
 * @author ikemoto
 *
 */
public class Hmml03002Logic extends HmmlAppLogic {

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

	/**
	 * // LiveMembers商品価格表示区分 取得
	 * @param officeCd
	 * @return LiveMembers商品価格表示区分
	 */
	public String getLmGoodsPriceTaxKbn(Integer officeCd) {
		return officeDao.selectById(officeCd).getLmGoodsDispTaxKbn();
	}

}