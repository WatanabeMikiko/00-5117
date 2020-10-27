/**
 * 商品管理
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;

/**
 * よく使う商品 商品登録 商品一覧フレーム ロジック
 *
 * @author abe
 *
 */
public class Hmma02463Logic extends Hmma024Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 商品 Dao
	 */
	public transient GoodsDao goodsDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 商品 Dto 一覧 取得
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 商品グループ
	 * @return 商品 Dto リスト
	 */
	public List<GoodsDto> getGoodsList(Integer companyCd, Integer officeCd, String goodsGroup) {
		List<GoodsDto> goodsDto = this.goodsDao.selectByGoodsGroup(companyCd, officeCd, goodsGroup);

		return goodsDto;
	}

	/**
	 * 商品 Dto 一覧 取得
	 * @param 会社コード
	 * @param 商品グループ
	 * @param 売上区分
	 * @return 商品 Dto リスト
	 */
	public List<GoodsDto> getGoodsListBySalesKbn(Integer companyCd, Integer officeCd, String goodsGroup, String salesKbn) {
		List<GoodsDto> goodsDto = this.goodsDao.selectByGoodsGroupAndSalesKbn(companyCd, officeCd, goodsGroup, salesKbn);
		return goodsDto;
	}

	/**
	 * 表示順が最初の商品グループ 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @return 商品グループ
	 */
	public String getGoodsGroupFirst(Integer companyCd, Integer officeCd) {

		String goodsGroup = null;

		// 商品グループ一覧取得
		List<GoodsGroupDto> goodsGroupTempItems = this.goodsGroupDao.selectByOfficeCd(companyCd, officeCd);

		if (goodsGroupTempItems == null || goodsGroupTempItems.size() == 0) {
			return null;
		}
		GoodsGroupDto gdsGrpDto = goodsGroupTempItems.get(0);
		goodsGroup = gdsGrpDto.getGoodsGroup();

		return goodsGroup;

	}

	/**
	 * 表示順が最初の商品グループ 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @return 商品グループ
	 */
	public String getGoodsGroupFirstBySalesKbn(Integer companyCd, Integer officeCd, String salesKbn) {

		String goodsGroup = null;

		// 商品グループ一覧取得
		List<GoodsGroupDto> goodsGroupTempItems = this.goodsGroupDao.selectByOfficeCdAndSalesKbn(companyCd, officeCd, salesKbn);

		if (goodsGroupTempItems == null || goodsGroupTempItems.size() == 0) {
			return null;
		}
		GoodsGroupDto gdsGrpDto = goodsGroupTempItems.get(0);
		goodsGroup = gdsGrpDto.getGoodsGroup();

		return goodsGroup;

	}
}
