/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.GoodsWorkDetailsDao;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;

/**
 * 使用回数算出設定画面　ロジック
 * @author a.satou
 *
 */
public class Hmma024D6Logic extends Hmma024Logic {

	/**
	 * 業務商品TBL DAO
	 */
	public GoodsWorkDetailsDao goodsWorkDetailsDao;

	/**
	 * 使用回数算出－表示設定されている商品を取得
	 * @param companyCd
	 * @return
	 */
	public List<GoodsWorkDetailsDto> selectGoodsUsageCount(Integer companyCd, Integer officeCd) {
		return this.goodsWorkDetailsDao.selectGoodsUsageCountKbn(companyCd, officeCd);
	}
}
