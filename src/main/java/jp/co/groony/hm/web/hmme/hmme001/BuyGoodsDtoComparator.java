package jp.co.groony.hm.web.hmme.hmme001;

import java.util.Comparator;

/**
 *  ECサイト － 購入商品リストのソート
 *
 * @author ikemoto
 *
 */
public class BuyGoodsDtoComparator implements Comparator {

	public int compare(Object s, Object t) {

		return ((BuyGoodsDto) s).getGdsGoodsId().compareTo(((BuyGoodsDto) t).getGdsGoodsId());
	}


}
