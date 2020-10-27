
/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.util.List;


/**
 * @author shimajiri
 *
 */
public class Hmma02203Dto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1016006629673372690L;


	/**
	 * 順位
	 */
	private Integer ranking;

	/**
	 * 行
	 */
	private List<Hmma02203ConsumerGoodsDto> consumerGoodsDtoItems;

	/**
	 * @return consumerGoodsDtoItems
	 */
	public List<Hmma02203ConsumerGoodsDto> getConsumerGoodsDtoItems() {
		return consumerGoodsDtoItems;
	}

	/**
	 * @param consumerGoodsDtoItems セットする consumerGoodsDtoItems
	 */
	public void setConsumerGoodsDtoItems(
			List<Hmma02203ConsumerGoodsDto> consumerGoodsDtoItems) {
		this.consumerGoodsDtoItems = consumerGoodsDtoItems;
	}

	/**
	 * @return ranking
	 */
	public Integer getRanking() {
		return ranking;
	}

	/**
	 * @param ranking セットする ranking
	 */
	public void setRanking(Integer ranking) {
		this.ranking = ranking;
	}

}
