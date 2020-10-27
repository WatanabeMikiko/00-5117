/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.util.List;

import jp.co.groony.hm.dto.SalesExpDto;




/**
 * 商品別分析(曜日別)
 * @author matuda
 *
 */
public class Hmma02157Logic extends  Hmma021Logic {

	/**
	 * 商品別日別売上集計TBL DAO
	 */
	public GoodsDailySalesTotaleExpDao goodsDailySalesTotaleExpDao;


	/**
	 * 商品別日別で売上日付を条件に商品ごとの売り上げ取得（グラフ）
	 * @param page
	 * @return
	 */
	public List<SalesExpDto> getSalseDtoListByOpenDate(Integer companyCd, Integer officeCd, String schGoodsGroup, String targetDate){

		return goodsDailySalesTotaleExpDao.getSalseDtoListByOpenDate(companyCd, officeCd, schGoodsGroup, targetDate);

	}

}
