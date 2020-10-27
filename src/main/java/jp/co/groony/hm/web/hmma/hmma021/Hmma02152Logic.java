/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.util.List;

import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.SalesExpDto;


/**
 * 会計売上営業日詳細
 * @author matuda
 *
 */
public class Hmma02152Logic extends Hmma021Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/	
	
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/	

//	/**
//	 * 検索キーによる売上情報件数取得(商品別)
//	 * @param SalesSKey
//	 * @param goodsId
//	 */
//	public int getSalesExpCntByGoodsId( SalesSKey skey, String goodsId ){
//		return this.salesExpDao.selCntBySchKeyGoodsId( skey, goodsId );
//	}

	/**
	 * 検索キーによる売上情報取得(商品別)
	 * @param SalesSKey
	 */
	public List<SalesExpDto> getSalesExpLisByGoodsId( 
			SalesSKey skey, 
			String goodsId, 
			String sortType, 
			int dispCntFrom, 
			int dispCnt  ){
		
		return this.salesExpDao.selPageBySchKeyGoodsId( skey, goodsId, sortType, dispCntFrom, dispCnt, isDbVerUnder9() );
	}
	
}
