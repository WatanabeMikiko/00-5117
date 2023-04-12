/**
 *
 */
package jp.co.groony.hm.logic;

import java.util.List;

import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;

/**
 * 予約ロジック
 * @author mcea-yamada
 *
 */
public class ReservationLogic {

	/**
	 * 商品の取消し文字列
	 * 選択済み商品をhmma02812で削除したときに商品配列（goodsIdItems）の対象商品位置に、この文字列を入れる
	 * 登録、更新時、商品配列にこの文字列が商品コードとしてある場合は対象外とする
	 */
	public static final String GOODS_CANCEL_STR = "cWea9rD32caa";

	/**
	 * 商品DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 略称を設定
	 * @param rDto
	 * @param grpList
	 * @param gdsList
	 * @param sctdArray
	 * @param smmftArray
	 */
	public void setAbbreviateName(ReservationDto rDto, List<String> gdsList, List<SalesCourseTicketsDetailsDto> sctdArray, List<SalesMonthlyMembershipFeeTicketsDto> smmftArray) {

		String abbreviateGoodsName = null;
		// 予約詳細の略称を設定
		int maxCount = 0;
		if (null != gdsList && 0 != gdsList.size()) {
			maxCount = gdsList.size();
		}

		for(int i = 0; i < maxCount;i++) {
			String gdsId = gdsList.get(i);

			//画面から削除された商品は対象外
			if (GOODS_CANCEL_STR.equals(gdsId)){
				continue;
			}
			List<GoodsDto> goosdArray = goodsDao.getGdsAbbreviateGoodsName(rDto.getCompanyCd(), gdsId);
			if (goosdArray != null && goosdArray.size() > 0) {
				GoodsDto goods = goosdArray.get(0);
				if (abbreviateGoodsName == null) {
					abbreviateGoodsName = goods.getGdsAbbreviateGoodsName() != null? goods.getGdsAbbreviateGoodsName(): goods.getGdsGoodsName();
				} else {
					abbreviateGoodsName += goods.getGdsAbbreviateGoodsName() != null? "、" + goods.getGdsAbbreviateGoodsName(): "、" + goods.getGdsGoodsName();
				}
			}

			if (abbreviateGoodsName.length() > 100) {
				rDto.setAbbreviateName(abbreviateGoodsName.substring(0, 100));
				return;
			}
		}

		//販売済みコースチケット
		if(null != sctdArray) {
			for (SalesCourseTicketsDetailsDto sctd : sctdArray) {
				if (abbreviateGoodsName == null) {
					abbreviateGoodsName = sctd.getAbbreviateCtdName() != null? sctd.getAbbreviateCtdName(): sctd.getCtdName();
				} else {
					abbreviateGoodsName += sctd.getAbbreviateCtdName() != null? "、" + sctd.getAbbreviateCtdName(): "、" + sctd.getCtdName();
				}
				if (abbreviateGoodsName.length() > 100) {
					rDto.setAbbreviateName(abbreviateGoodsName.substring(0, 100));
					return;
				}
			}
		}
		
		//マンスリーチケット販売
		if(null != smmftArray) {
			for (SalesMonthlyMembershipFeeTicketsDto smmft : smmftArray) {
				if (abbreviateGoodsName == null) {
					abbreviateGoodsName = smmft.getAbbreviateSmmfgName() != null? smmft.getAbbreviateSmmfgName(): smmft.getSmmfgName();
				} else {
					abbreviateGoodsName += smmft.getAbbreviateSmmfgName() != null? "、" + smmft.getAbbreviateSmmfgName(): "、" + smmft.getSmmfgName();
				}
				if (abbreviateGoodsName.length() > 100) {
					rDto.setAbbreviateName(abbreviateGoodsName.substring(0, 100));
					return;
				}
			}
		}

		rDto.setAbbreviateName(abbreviateGoodsName);
	}
}
