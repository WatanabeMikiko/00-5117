/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.List;

import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.SalesTrendTotalDto;

/**
 * 一人当たり単価 グラフ
 * @author ootsubo
 *
 */
public class Hmma02219Graph7Logic extends Hmma022Logic {

	/**
	 * 売上集計一覧
	 */
	public SalesTrendTotalExpDao salesTrendTotalExpDao;

	/**
	 * 指定期間の一人当たり単価情報取得
	 *
	 */
	public List<SalesTrendTotalDto> getSalesAdd( final SalesSKey sKey ,String[] condition,String customer) {

		//売上集計リスト取得
		return this.salesTrendTotalExpDao.selectSrRepeaterUnitTotal(sKey, condition, customer);

	}

	/**
	 * 売上集計平均値取得
	 * @param skey
	 * @return
	 */
	public Float getAvg( final SalesSKey sKey ,String[] condition,String customer){
		//売上集計平均値取得
		return this.salesTrendTotalExpDao.selectSrRepeaterUnitTotalAvg(sKey, condition,customer);

	}


}
