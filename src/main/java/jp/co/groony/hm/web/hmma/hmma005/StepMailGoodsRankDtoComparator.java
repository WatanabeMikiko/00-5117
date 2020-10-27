package jp.co.groony.hm.web.hmma.hmma005;

import java.util.Comparator;

import jp.co.groony.hm.dto.StepMailGoodsRankDto;

/**
 * 特定商品ステップメール優先順のソート
 *
 * @author ikemoto
 *
 */
public class StepMailGoodsRankDtoComparator implements Comparator {

	public int compare(Object s, Object t) {

		return ((StepMailGoodsRankDto) s).getStgrRankNo().compareTo(((StepMailGoodsRankDto) t).getStgrRankNo());
	}


}
