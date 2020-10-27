/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma030;

import java.io.Serializable;


/**
 * 商品（商品グループ）別円グラフ用売上DTO
 * @author shirokawa
 *
 */
public class SalesPieGraphDto implements Serializable  {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8285869418008480051L;
	
	/**
	 * 商品名（商品グループ名）
	 */
	private String goodsName;
	
	/**
	 * 今月の売上
	 */
	private Long nowTotal;
	
	/**
	 * 先月の
	 */
	private Long previousTotal;
	
	/**
	 * @return goodsName
	 */
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * @param goodsName セットする goodsName
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * @return nowTotal
	 */
	public Long getNowTotal() {
		return nowTotal;
	}

	/**
	 * @param nowTotal セットする nowTotal
	 */
	public void setNowTotal(Long nowTotal) {
		this.nowTotal = nowTotal;
	}

	/**
	 * @return previousTotal
	 */
	public Long getPreviousTotal() {
		return previousTotal;
	}

	/**
	 * @param previousTotal セットする previousTotal
	 */
	public void setPreviousTotal(Long previousTotal) {
		this.previousTotal = previousTotal;
	}
	
}