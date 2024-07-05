/**
 * 
 */
package jp.co.groony.hm.web.hmms.hmms100;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HPBReservationDao;
import jp.co.groony.hm.dto.HPBReservationDto;

/**
 * 
 * @author Amit
 *
 */
public class Hmms10000Logic extends Hmms100Logic {

	public HPBReservationDao hpbReservation;

	public List<HPBReservationDto> getUnsyncedReservations(Integer companyCd, Integer officeCd,
			Integer hpbRsvSyncMaxRetryCount, String storeType) {
		return hpbReservation.getUnsyncedReservationList(companyCd, officeCd, hpbRsvSyncMaxRetryCount, storeType);
	}

	public List<HPBReservationDto> getModifiedReservations(Integer companyCd, Integer officeCd,
			Integer hpbRsvSyncMaxRetryCount, String storeType) {
		if (HmConst.HPB_PINK.equals(storeType)) {
			return hpbReservation.getModifiedReservationsPink(companyCd, officeCd, hpbRsvSyncMaxRetryCount);
		} else {
			return hpbReservation.getModifiedReservations(companyCd, officeCd, hpbRsvSyncMaxRetryCount);
		}
	}

	public List<HPBReservationDto> getCancelledReservations(Integer companyCd, Integer officeCd,
			Integer hpbRsvSyncMaxRetryCount, String storeType) {
		return hpbReservation.getCancelledReservationList(companyCd, officeCd, hpbRsvSyncMaxRetryCount, storeType);
	}
}
