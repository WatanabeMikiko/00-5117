/**
 * 
 */
package jp.co.groony.hm.logic;

import java.util.Comparator;

import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 予約ソート
 * @author kakuta
 *
 */
public class ReservationComparator implements Comparator<ReservationDto> {

	@Override
	public int compare(ReservationDto r1, ReservationDto r2) {
		int ret;
		ret = GrDate.compareToTimestamp(r1.getReservationStartTime(), r2.getReservationStartTime());
		if (ret == 0) {
			ret = GrDate.compareToTimestamp(r1.getReservationEndTime(), r2.getReservationEndTime());
			if (ret == 0) {
				ret = GrStr.compareToString(r1.getTantouId(), r2.getTantouId());
			}
		}
		return ret;
	}

}
