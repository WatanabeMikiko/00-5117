/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.util.List;

import jp.co.groony.hm.dto.SalesExpDto;




/**
 * 商品別売上－会計月別－商品グラフ
 * @author matuda
 *
 */
public class Hmma02158Logic extends  Hmma021Logic {

	/**
	 * 商品別月別売上集計TBL DAO
	 */
	public GoodsMonthlySalesTotaleExpDao goodsMonthlySalesTotaleExpDao;

	/**
	 * 商品別月別で売上年月を条件に商品ごとの売り上げ取得（グラフ）
	 * @param page
	 * @return
	 */
	public List<SalesExpDto> goodsHikakuListDataGraphSet(Integer companyCd, Integer officeCd, String schGoodsGroup, String targetMonth){

		return goodsMonthlySalesTotaleExpDao.getSalseDtoListByOpenDate(companyCd, officeCd, schGoodsGroup, targetMonth);

	}

}
