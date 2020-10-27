
/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;


/**
 * @author shimajiri
 *
 */
public class Hmma02203ConsumerGoodsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1016006629673372691L;

	/**
	 *
	 */
	private String costomerKbnGoods;
	/**
	 *
	 */
	private String costomerKbnGoodsCut;
	/**
	 *
	 */
	private String consumerKbnGoodsId;

	/**
	 *
	 * @return lTeenGoods
	 */
	public String getCostomerKbnGoods() {
		return costomerKbnGoods;
	}
	/**
	 *
	 * @param teenGoods 設定する lTeenGoods
	 */
	public void setCostomerKbnGoods(String teenGoods) {
		costomerKbnGoods = teenGoods;
	}
	/**
	 *
	 * @return lTeenGoodsId
	 */
	public String getConsumerKbnGoodsId() {
		return consumerKbnGoodsId;
	}
	/**
	 *
	 * @param teenGoodsId 設定する lTeenGoodsId
	 */
	public void setConsumerKbnGoodsId(String teenGoodsId) {
		consumerKbnGoodsId = teenGoodsId;
	}
	/**
	 * @return costomerKbnGoodsCut
	 */
	public String getCostomerKbnGoodsCut() {
		return costomerKbnGoodsCut;
	}
	/**
	 * @param costomerKbnGoodsCut 設定する costomerKbnGoodsCut
	 */
	public void setCostomerKbnGoodsCut(String costomerKbnGoodsCut) {
		this.costomerKbnGoodsCut = costomerKbnGoodsCut;
	}
}
