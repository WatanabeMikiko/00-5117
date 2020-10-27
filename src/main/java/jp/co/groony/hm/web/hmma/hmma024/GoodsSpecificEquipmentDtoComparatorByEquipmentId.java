package jp.co.groony.hm.web.hmma.hmma024;

import java.util.Comparator;

import jp.co.groony.hm.dto.GoodsSpecificEquipmentDto;

/**
 *  商品管理 － 特定機材リストの機材IDソート
 *
 * @author ikemoto
 *
 */
public class GoodsSpecificEquipmentDtoComparatorByEquipmentId implements Comparator<GoodsSpecificEquipmentDto> {

	public int compare(GoodsSpecificEquipmentDto s, GoodsSpecificEquipmentDto t) {

		int comp = compareInteger(s.getRoundNo(), t.getRoundNo());
		if (comp != 0) {
			return comp;
		}

		comp = compareInteger(s.getEquipmentId(), t.getEquipmentId());
		if (comp != 0) {
			return comp;
		}

		return compareInteger(s.getGseSerialNumber(), t.getGseSerialNumber());
	}

	private int compareInteger(Integer s1, Integer s2) {
        if (s1 == null && s2 == null) return 0;
        else if (s1 == null) return 1;
        else if (s2 == null) return -1;
        else return s1.compareTo(s2);
    }
}
