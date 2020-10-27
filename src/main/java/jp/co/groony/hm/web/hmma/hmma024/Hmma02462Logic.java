/**
 * 商品管理
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dto.GoodsGroupDto;

/**
 * よく使う商品 商品登録 商品グループ一覧フレーム ロジック
 *
 * @author abe
 *
 */
public class Hmma02462Logic extends Hmma024Logic {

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
	 * 商品グループリスト取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @return 商品グループDtoリスト
	 */
	public List<GoodsGroupDto> getGoodsGroupList(Integer companyCd, Integer officeCd) {
		List<GoodsGroupDto> goodsGroupDto = goodsGroupDao.selectByOfficeCd(companyCd, officeCd);
		return goodsGroupDto;
	}

	/**
	 * 商品グループリスト取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 売上区分
	 * @return 商品グループDtoリスト
	 */
	public List<GoodsGroupDto> getGoodsGroupListBySalesKbn(Integer companyCd, Integer officeCd, String salesKbn) {
		List<GoodsGroupDto> goodsGroupDto = goodsGroupDao.selectByOfficeCdAndSalesKbn(companyCd, officeCd, salesKbn);
		return goodsGroupDto;
	}

}
