/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.List;

import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.SalesTrendTotalDto;




/**
 * 一人当たり注文商品数 グラフ ロジック
 * @author ootsubo
 *
 */
public class Hmma02208GraphLogic extends Hmma022Logic {

	/**
	 * 売上集計一覧
	 */
	public SalesTrendTotalExpDao salesTrendTotalExpDao;


	/**
	 * 指定期間の一人当たり注文商品数情報取得
	 *
	 */
	public List<SalesTrendTotalDto> getSalesAdd(  final SalesSKey sKey ,String[] condition,String customer) {

		//売上集計リスト取得
		return this.salesTrendTotalExpDao.selectSadAmountPerHeadCnt(sKey, condition,customer);

	}

	/**
	 * 指定期間の一人当たり注文商品数平均値取得
	 * @param skey
	 * @return
	 */
	public float getAvg(  final SalesSKey sKey ,String[] condition,String customer) {
		//売上集計平均値取得
		return this.salesTrendTotalExpDao.selectAvgSadAmountPerHeadCnt(sKey, condition,customer);

	}

}
