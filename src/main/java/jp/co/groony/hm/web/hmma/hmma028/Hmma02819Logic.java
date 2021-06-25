/**
 * 予約管理
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;

/**
 * 予約管理ダイアログ ご予約 サービス 商品グループ選択フレーム ロジック
 * @author abe
 *
 */
public class Hmma02819Logic extends Hmma028Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 商品グループ Dao
	 */
	public transient GoodsGroupDao goodsGroupDao;

	/**
	 * 商品 Dao
	 */
	public transient GoodsDao goodsDao;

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

		List<GoodsGroupDto> rsvGoodsGroupDtoList = new ArrayList<GoodsGroupDto>();
		List<GoodsDto> goodsList = this.goodsFrequentlyDao.selectByOfficeCdAndSalesKbn(companyCd, officeCd);
		if (goodsList != null && goodsList.size() > 0) {
			// よく使う商品
			GoodsGroupDto gdsFrequentlyDto = new GoodsGroupDto();
			gdsFrequentlyDto.setCompanyCd(companyCd);
			gdsFrequentlyDto.setGoodsGroupName("よく使う商品");
			gdsFrequentlyDto.setGoodsGroup(null);
			rsvGoodsGroupDtoList.add(gdsFrequentlyDto);
		}

		// 商品グループ一覧取得
		List<GoodsGroupDto> goodsGroupTempItems = this.goodsGroupDao.selectByOfficeCd(companyCd, officeCd);
		for(GoodsGroupDto gdsGrpDto : goodsGroupTempItems) {
			// 商品一覧取得 会社コード、商品グループ、売上区分(技術) で検索
//			List<GoodsDto> goodsItems = this.goodsDao.selectByGoodsGroupAndSalesKbn(companyCd, officeCd, gdsGrpDto.getGoodsGroup(), HmConst.GOODS_SALES_KBN_TECH);
			// 売上区分(技術/店販)の商品一覧を取得
			List<GoodsDto> goodsItems = this.goodsDao.selectByGoodsGroup(companyCd, officeCd, gdsGrpDto.getGoodsGroup());
			if(0 >= goodsItems.size())
				continue;	// 商品が存在しない場合は次のグループへ

			rsvGoodsGroupDtoList.add(gdsGrpDto);
		}

		return rsvGoodsGroupDtoList;

	}

}
