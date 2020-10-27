/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;

// 2018/7/16 追加

/**
 * @author k.maetani
 *
 */
public class GoodsGroupConsumerAnalyzeInternalDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 4708619878525121331L;

	/**
	 * 商品グループ別（商品別）売上リスト
	 */
	private Integer ggcaGoodsGroupTotal;

	/**
	 * 商品グループ別（商品別）売上数量リスト
	 */
	private Integer ggcaGoodsGroupAmountTotal;

	/**
	 * @return ggcaGoodsGroupTotal
	 */
	public Integer getGgcaGoodsGroupTotal() {
		return ggcaGoodsGroupTotal;
	}

	/**
	 * @param ggcaGoodsGroupTotal 設定する ggcaGoodsGroupTotal
	 */
	public void setGgcaGoodsGroupTotal(Integer ggcaGoodsGroupTotal) {
		this.ggcaGoodsGroupTotal = ggcaGoodsGroupTotal;
	}

	/**
	 * @return ggcaGoodsGroupTotal
	 */
	public Integer getGgcaGoodsGroupAmountTotal() {
		return ggcaGoodsGroupAmountTotal;
	}

	/**
	 * @param ggcaGoodsGroupAmountTotal 設定する ggcaGoodsGroupAmountTotal
	 */
	public void setGgcaGoodsGroupAmountTotal(Integer ggcaGoodsGroupAmountTotal) {
		this.ggcaGoodsGroupAmountTotal = ggcaGoodsGroupAmountTotal;
	}

}
