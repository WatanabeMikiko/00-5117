/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;

/**
 * 担当別売上実績商品グループDTO(シザーズ)
 * @author hyamada
 *
 */
public class SrthScissorsGoodsGroupDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2707204351244071413L;

	/**
	 * 売上
	 */
	private Long goodsGroupUriage;

	/**
	 * 客数
	 */
	private Long goodsGroupKyakusu;

	/**
	 * 単価
	 */
	private Long goodsGroupTanka;

	/**
	 * 比率
	 */
	private Float goodsGroupKyakusuRate;

	/**
	 * 比率 表示用
	 */
	private String goodsGroupKyakusuRateDsp;

	/**
	 * チャージチケット利用
	 */
	private Long goodsGroupChargeTicketsUsed;

	/**
	 * コースチケット利用
	 */
	private Long goodsGroupCourseTicketsUsed;

	/**
	 * @return goodsGroupUriage
	 */
	public Long getGoodsGroupUriage() {
		return goodsGroupUriage;
	}

	/**
	 * @param goodsGroupUriage セットする goodsGroupUriage
	 */
	public void setGoodsGroupUriage(Long goodsGroupUriage) {
		this.goodsGroupUriage = goodsGroupUriage;
	}

	/**
	 * @return goodsGroupKyakusu
	 */
	public Long getGoodsGroupKyakusu() {
		return goodsGroupKyakusu;
	}

	/**
	 * @param goodsGroupKyakusu セットする goodsGroupKyakusu
	 */
	public void setGoodsGroupKyakusu(Long goodsGroupKyakusu) {
		this.goodsGroupKyakusu = goodsGroupKyakusu;
	}

	/**
	 * @return goodsGroupTanka
	 */
	public Long getGoodsGroupTanka() {
		return goodsGroupTanka;
	}

	/**
	 * @param goodsGroupTanka セットする goodsGroupTanka
	 */
	public void setGoodsGroupTanka(Long goodsGroupTanka) {
		this.goodsGroupTanka = goodsGroupTanka;
	}

	/**
	 * @return goodsGroupChargeTicketsUsed
	 */
	public Long getGoodsGroupChargeTicketsUsed() {
		return goodsGroupChargeTicketsUsed;
	}

	/**
	 * @param goodsGroupChargeTicketsUsed セットする goodsGroupChargeTicketsUsed
	 */
	public void setGoodsGroupChargeTicketsUsed(Long goodsGroupChargeTicketsUsed) {
		this.goodsGroupChargeTicketsUsed = goodsGroupChargeTicketsUsed;
	}

	/**
	 * @return goodsGroupCourseTicketsUsed
	 */
	public Long getGoodsGroupCourseTicketsUsed() {
		return goodsGroupCourseTicketsUsed;
	}

	/**
	 * @param goodsGroupCourseTicketsUsed セットする goodsGroupCourseTicketsUsed
	 */
	public void setGoodsGroupCourseTicketsUsed(Long goodsGroupCourseTicketsUsed) {
		this.goodsGroupCourseTicketsUsed = goodsGroupCourseTicketsUsed;
	}

	public Float getGoodsGroupKyakusuRate() {
		return goodsGroupKyakusuRate;
	}

	public void setGoodsGroupKyakusuRate(Float goodsGroupKyakusuRate) {
		this.goodsGroupKyakusuRate = goodsGroupKyakusuRate;
	}

	public String getGoodsGroupKyakusuRateDsp() {
		return goodsGroupKyakusuRateDsp;
	}

	public void setGoodsGroupKyakusuRateDsp(String goodsGroupKyakusuRateDsp) {
		this.goodsGroupKyakusuRateDsp = goodsGroupKyakusuRateDsp;
	}
}
