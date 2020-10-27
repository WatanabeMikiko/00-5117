/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.List;

import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.SalesTrendTotalDto;



/**
 * 客席回転数 グラフ ロジック
 * @author shimajiri
 *
 */
public class Hmma02209GraphLogic extends Hmma022Logic {

	/**
	 * 売上集計一覧
	 */
	public SalesTrendTotalExpDao salesTrendTotalExpDao;

	/**
	 * 指定期間の一人当たり注文商品数情報取得
	 *
	 */
	public List<SalesTrendTotalDto> getSalesAdd(  final SalesSKey sKey ,String[] condition,String customer ) {

		//売上集計リスト取得
		return this.salesTrendTotalExpDao.selectHeadCntPerSeatCnt(sKey, condition,customer);

	}

	/**
	 * 一人当たり注文商品数平均値取得
	 * @param skey
	 * @return
	 */
	public Float getAvg(  final SalesSKey sKey ,String[] condition,String customer ){
		//売上集計平均値取得
		return this.salesTrendTotalExpDao.selectAvgHeadCntPerSeatCnt(sKey, condition,customer);

	}

}
