/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma030;

import java.io.Serializable;


/**
 * 商品（商品グループ）別円グラフ用DTO
 * @author shirokawa
 *
 */
public class SalesPieGraphAnalyzeDto implements Serializable  {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1435065208455728852L;

	/**
	 * 商品グループ
	 */
	private String goodsGroup;
	
	/**
	 * 商品グループ名
	 */
	private String goodsGroupName;
	
	/**
	 * 商品ID
	 */
	private String goodsId;
	
	/**
	 * 商品名
	 */
	private String goodsName;
	
	/**
	 * 売上金額
	 */
	private Long total;

	/**
	 * @return goodsGroup
	 */
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroup セットする goodsGroup
	 */
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}

	/**
	 * @return goodsGroupName
	 */
	public String getGoodsGroupName() {
		return goodsGroupName;
	}

	/**
	 * @param goodsGroupName セットする goodsGroupName
	 */
	public void setGoodsGroupName(String goodsGroupName) {
		this.goodsGroupName = goodsGroupName;
	}

	/**
	 * @return goodsId
	 */
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId セットする goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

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
	 * @return total
	 */
	public Long getTotal() {
		return total;
	}

	/**
	 * @param total セットする total
	 */
	public void setTotal(Long total) {
		this.total = total;
	}
	
}