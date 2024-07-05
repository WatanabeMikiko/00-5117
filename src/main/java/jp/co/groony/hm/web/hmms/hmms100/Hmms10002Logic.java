/**
 * 
 */
package jp.co.groony.hm.web.hmms.hmms100;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HPBReservationDao;
import jp.co.groony.hm.dao.HPBStaffMappingDao;

/**
 * 
 * @author Amit
 *
 */
public class Hmms10002Logic extends Hmms100Logic {

	private static Logger logger = Logger.getLogger(Hmms10002Logic.class);

	public HPBReservationDao hpbReservation;
	public HPBStaffMappingDao hpbStaffMapping;

	public int updateHpbReservationErrorMessage(Integer companyCd, Integer officeCd, Integer termId,
			Integer reservationCd, String reservationId, String haUserId, String errorMessage) {
		int response = 0;
		response = hpbReservation.updateHpbReservationErrorMessage(companyCd, officeCd, termId, reservationCd,
				reservationId, haUserId, errorMessage,
				this.hmCommonLogic.getIntegerParam(companyCd, null, HmConst.HPB_RESERVATION_SYNC_MAX_RETRY_CNT));
		return response;
	}

}
