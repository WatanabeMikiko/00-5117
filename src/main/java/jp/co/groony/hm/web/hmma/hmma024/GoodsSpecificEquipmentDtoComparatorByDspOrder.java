package jp.co.groony.hm.web.hmma.hmma024;

import java.util.Comparator;

import jp.co.groony.hm.dto.GoodsSpecificEquipmentDto;

/**
 *  商品管理 － 特定機材リストの表示順序ソート
 *
 * @author ikemoto
 *
 */
public class GoodsSpecificEquipmentDtoComparatorByDspOrder implements Comparator {

	public int compare(Object s, Object t) {

		int comp = compareInteger(((GoodsSpecificEquipmentDto) s).getRoundNo(), ((GoodsSpecificEquipmentDto) t).getRoundNo());
		if (comp != 0) {
			return comp;
		}

		return compareInteger(((GoodsSpecificEquipmentDto) s).getDspOrder(), ((GoodsSpecificEquipmentDto) t).getDspOrder());

	}

	private int compareInteger(Integer s1, Integer s2) {
        if (s1 == null && s2 == null) return 0;
        else if (s1 == null) return 1;
        else if (s2 == null) return -1;
        else return s1.compareTo(s2);
    }

}
