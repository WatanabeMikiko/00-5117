/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;


/**
 * スタッフ別入金ランキングDTO
 * 商品グループごと人数
 *
 * @author ikemoto
 *
 */
public class StaffMoneyGoodsGroupHeadCountDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -8506353967519364735L;

	/**
	 * 会社コード
	 */
    private Integer companyCd;

	/**
	 * 商品グループ
	 */
    private String goodsGroup;

	/**
	 * 商品グループ名
	 */
    private String goodsGroupName;

	/**
	 * 並び順
	 */
    private Integer dspOrder;

	/**
	 * ユーザID
	 */
    private String haUserId;

	/**
	 * 施術人数
	 * 分配で割るので小数
	 */
    private Float headCount;

	/**
	 * @return companyCd
	 */
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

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
	 * @return dspOrder
	 */
	public Integer getDspOrder() {
		return dspOrder;
	}

	/**
	 * @param dspOrder セットする dspOrder
	 */
	public void setDspOrder(Integer dspOrder) {
		this.dspOrder = dspOrder;
	}

	/**
	 * @return haUserId
	 */
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId セットする haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return headCount
	 */
	public Float getHeadCount() {
		return headCount;
	}

	/**
	 * @param headCount セットする headCount
	 */
	public void setHeadCount(Float headCount) {
		this.headCount = headCount;
	}


}