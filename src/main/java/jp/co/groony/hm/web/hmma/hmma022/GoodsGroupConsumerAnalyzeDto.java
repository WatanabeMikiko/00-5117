/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.util.List;


/**
 * 商品グループ別（商品別）購買層分析DTO
 * @author shirokawa
 *
 */
public class GoodsGroupConsumerAnalyzeDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 457032701628007631L;

	/**
	 * 消費者種別
	 */
	private String ggcaConsumerKbn;

	/**
	 * 消費者種別名
	 */
	private String ggcaConsumerKbnName;

	/**
	 * 表示順
	 */
	private Integer ggcaDispOrder;

	/**
	 * 売上合計
	 */
	private Integer ggcaTotal;

	// 2018/7/16 追加
	/**
	 * 売上数量合計
	 */
	private Integer ggcaAmountTotal;

	/**
	 * 商品グループ別（商品別）売上リスト
	 */
	private List<GoodsGroupConsumerAnalyzeInternalDto> ggcaGoodsGroupTotalItems;

	// 2018/7/16 削除 (start)
	/**
	 * 商品グループ別（商品別）売上リスト
	 */
//	private List<Integer> ggcaGoodsGroupTotalItems;

	// 2018/7/16 削除 (end)


	/**
	 * @return ggcaConsumerKbn
	 */
	public String getGgcaConsumerKbn() {
		return ggcaConsumerKbn;
	}

	/**
	 * @param ggcaConsumerKbn 設定する ggcaConsumerKbn
	 */
	public void setGgcaConsumerKbn(String ggcaConsumerKbn) {
		this.ggcaConsumerKbn = ggcaConsumerKbn;
	}

	/**
	 * @return ggcaConsumerKbnName
	 */
	public String getGgcaConsumerKbnName() {
		return ggcaConsumerKbnName;
	}

	/**
	 * @param ggcaConsumerKbnName 設定する ggcaConsumerKbnName
	 */
	public void setGgcaConsumerKbnName(String ggcaConsumerKbnName) {
		this.ggcaConsumerKbnName = ggcaConsumerKbnName;
	}

	// 2018/7/16 追加(start)
	/**
	 * @return ggcaGoodsGroupTotalItems
	 */
	public List<GoodsGroupConsumerAnalyzeInternalDto> getGgcaGoodsGroupTotalItems(){
		return ggcaGoodsGroupTotalItems;
	}

	/**
	 * @param ggcaGoodsGroupTotalItems 設定する ggcaGoodsGroupTotalItems
	 */
	public void setGgcaGoodsGroupTotalItems(List<GoodsGroupConsumerAnalyzeInternalDto> ggcaGoodsGroupTotalItems){
		this.ggcaGoodsGroupTotalItems = ggcaGoodsGroupTotalItems;
	}
	// 2018/7/16 追加(end)

	// 2018/7/16 削除(start)
	/**
	 * @return ggcaGoodsGroupTotalItems
	 */
//	public List<Integer> getGgcaGoodsGroupTotalItems() {
//		return ggcaGoodsGroupTotalItems;
//	}

	/**
	 * @param ggcaGoodsGroupTotalItems 設定する ggcaGoodsGroupTotalItems
	 */
//	public void setGgcaGoodsGroupTotalItems(List<Integer> ggcaGoodsGroupTotalItems) {
//		this.ggcaGoodsGroupTotalItems = ggcaGoodsGroupTotalItems;
//	}

	// 2018/7/16 削除(end)

	/**
	 * @return ggcaTotal
	 */
	public Integer getGgcaTotal() {
		return ggcaTotal;
	}

	/**
	 * @param ggcaTotal 設定する ggcaTotal
	 */
	public void setGgcaTotal(Integer ggcaTotal) {
		this.ggcaTotal = ggcaTotal;
	}

	// 2018/7/16 追加(start)
	/**
	 * @return ggcaAmountTotal
	 */
	public Integer getGgcaAmountTotal() {
		return ggcaAmountTotal;
	}

	/**
	 * @param ggcaAmountTotal 設定する ggcaAmountTotal
	 */
	public void setGgcaAmountTotal(Integer ggcaAmountTotal) {
		this.ggcaAmountTotal = ggcaAmountTotal;
	}
	// 2018/7/16 追加(end)

	/**
	 * @return ggcaDispOrder
	 */
	public Integer getGgcaDispOrder() {
		return ggcaDispOrder;
	}

	/**
	 * @param ggcaDispOrder 設定する ggcaDispOrder
	 */
	public void setGgcaDispOrder(Integer ggcaDispOrder) {
		this.ggcaDispOrder = ggcaDispOrder;
	}

}