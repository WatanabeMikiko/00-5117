/**
 * 商品管理
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.GoodsFrequentlyDao;
import jp.co.groony.hm.dto.GoodsFrequentlyDto;

/**
 * よく使う商品 商品登録 よく使う商品 フレーム ロジック
 *
 * @author abe
 *
 */
public class Hmma02464Logic extends Hmma024Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * よく使う商品 Dao
	 */
	public transient GoodsFrequentlyDao goodsFrequentlyDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * よく使う商品一覧取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @return よく使う商品 Dto リスト
	 */
	public List<GoodsFrequentlyDto> selectByOfficeCd(Integer companyCd, Integer officeCd) {
		List<GoodsFrequentlyDto> goodsFrequentlyList = goodsFrequentlyDao.selectByOfficeCd(companyCd, officeCd);

		return goodsFrequentlyList;
	}

}
