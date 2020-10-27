/**
 *
 */
package jp.co.groony.hm.batch.statical.hmma.hmma021;

import java.io.Serializable;


/**
 * 商品グループDTO (KEIZカスタマイズ用)
 * @author nishiki
 *
 */
public class GoodsGroupForKeizDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2309402396857069341L;

	/**
	 * オフィスコード
	 */
	private Integer thOfficeCd;
	
	/**
	 * 商品グループ表示順
	 */
	private Integer dspOrder;
	
	/**
	 * 商品グループ番号
	 */
	private String goodsGroupNo;

	/**
	 * 商品グループ名
	 */
	private String goodsGroupName;
	
	/**
	 * 客数
	 */
	private Long headCount;
	
	/**
	 * 推計売上
	 */
	private Long suikeiUriage;
	
	/**
	 * @return goodsGroupNo
	 */
	public Integer getThOfficeCd() {
		return thOfficeCd;
	}

	/**
	 * @param dspOrder 設定する dspOrder
	 */
	public void setThOfficeCd(Integer thOfficeCd) {
		this.thOfficeCd = thOfficeCd;
	}
	
	/**
	 * @return goodsGroupNo
	 */
	public Integer getDspOrder() {
		return dspOrder;
	}

	/**
	 * @param dspOrder 設定する dspOrder
	 */
	public void setDspOrder(Integer dspOrder) {
		this.dspOrder = dspOrder;
	}
	
	/**
	 * @return goodsGroupNo
	 */
	public String getGoodsGroupNo() {
		return goodsGroupNo;
	}

	/**
	 * @param goodsGroupNo 設定する goodsGroupNo
	 */
	public void setGoodsGroupNo(String goodsGroupNo) {
		this.goodsGroupNo = goodsGroupNo;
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
	 * @return headCount
	 */
	public Long getHeadCount() {
		return headCount;
	}

	/**
	 * @param headCount セットする headCount
	 */
	public void setHeadCount(Long headCount) {
		this.headCount = headCount;
	}
	
	/**
	 * @return suikeiUriage
	 */
	public Long getSuikeiUriage() {
		return suikeiUriage;
	}

	/**
	 * @param suikeiUriage セットする suikeiUriage
	 */
	public void setSuikeiUriage(Long suikeiUriage) {
		this.suikeiUriage = suikeiUriage;
	}
}