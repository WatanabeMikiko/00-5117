/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.List;

import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.SalesTrendTotalDto;



/**
 * 総売上高 グラフ ロジック
 * @author shimajiri
 *
 */
public class Hmma02211GraphLogic extends Hmma022Logic {

	/**
	 * 売上集計一覧
	 */
	public SalesTrendTotalExpDao salesTrendTotalExpDao;

	/**
	 * 指定期間の売上高情報取得
	 *
	 */
	public List<SalesTrendTotalDto> getSalesAdd( final SalesSKey sKey ,String[] condition,String customer) {

		//売上集計リスト取得
		return this.salesTrendTotalExpDao.selectSumSalTotal(sKey, condition,customer);

	}

	/**
	 * 指定期間の売上高平均値取得
	 * @param skey
	 * @return
	 */
	public float getAvg(  final SalesSKey sKey ,String[] condition,String customer ){
		//売上集計平均値取得
		return this.salesTrendTotalExpDao.selectAvgSumSalTotal(sKey, condition,customer);

	}

}
