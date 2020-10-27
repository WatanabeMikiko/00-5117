package jp.co.groony.hm.logic;

import java.util.Comparator;

import jp.co.groony.hm.dto.OfficeDto;

/**
 *  店舗の表示順序ソート
 *
 * @author ikemoto
 *
 */
public class OfficeDtoComparatorByOfSortNo implements Comparator<OfficeDto> {

	public int compare(OfficeDto s, OfficeDto t) {

		int comp = compareInteger(s.getOfSortNo(), t.getOfSortNo());
		if (comp != 0) {
			return comp;
		}

		return compareInteger(s.getOfficeCd(), t.getOfficeCd());

	}

	private int compareInteger(Integer s1, Integer s2) {
        if (s1 == null && s2 == null) return 0;
        else if (s1 == null) return 1;
        else if (s2 == null) return -1;
        else return s1.compareTo(s2);
    }

}
