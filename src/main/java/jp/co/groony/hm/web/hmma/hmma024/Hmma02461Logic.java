/**
 * 商品管理
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsFrequentlyDao;
import jp.co.groony.hm.dto.GoodsFrequentlyDto;
import jp.co.groony.util.GrDate;

/**
 * よく使う商品 商品登録 ロジック
 * @author abe
 *
 */
public class Hmma02461Logic extends Hmma024Logic {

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
	 * よく使う商品 登録
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品IDリスト
	 * @param 販売促進ユーザID
	 * @return 更新件数
	 */
	public int registGoodsFrequently(Integer companyCd, Integer officeCd, List<String> goodsIdList, String haUserId) {
		int cnt = 0;

		// 店舗に登録済みの「よく使う商品」を全削除
		this.goodsFrequentlyDao.deleteByOfficeCd(companyCd, officeCd);

		// データ追加
		List<String> insGoodsIdList = new ArrayList<String>();

		GoodsFrequentlyDto gDto = new GoodsFrequentlyDto();
		gDto.setCompanyCd(companyCd);
		gDto.setOfficeCd(officeCd);
		gDto.setRegUser(haUserId);
		gDto.setUpdUser(haUserId);

		for(String goodsId : goodsIdList) {
			if(insGoodsIdList.contains(goodsId)) {
				System.out.println("重複 goodsId = " + goodsId);
				continue;
			}
			Timestamp current = GrDate.getSysTimestamp();
			gDto.setGoodsId(goodsId);
			gDto.setDspOrder(cnt+1);
			gDto.setRegDate(current);
			gDto.setTimestamp(current);
			this.goodsFrequentlyDao.insert(gDto);
			cnt++;
			insGoodsIdList.add(goodsId);
		}

		return cnt;
	}

	/**
	 * よく使う商品 全削除
	 * @param 会社コード
	 * @param オフィスコード
	 * @return 削除件数
	 */
	public int allDeleteGoodsFrequently(Integer companyCd, Integer officeCd) {

		// 店舗に登録済みの「よく使う商品」を全削除
		int cnt = this.goodsFrequentlyDao.deleteByOfficeCd(companyCd, officeCd);
		return cnt;
	}

}
