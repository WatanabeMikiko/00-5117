/**
 * 
 */
package jp.co.groony.hm.web.hmms.hmms100;

import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HPBReservationDao;
import jp.co.groony.hm.dao.HPBStaffMappingDao;
import jp.co.groony.hm.dto.HPBReservationDto;

/**
 * 
 * @author Amit
 *
 */
public class Hmms10000Logic extends Hmms100Logic {

	private static Logger logger = Logger.getLogger(Hmms10000Logic.class);

	public HPBReservationDao hpbReservation;
	public HPBStaffMappingDao hpbStaffMapping;

	public List<HPBReservationDto> getUnsyncedReservations(Integer companyCd, Integer officeCd) {
		return hpbReservation.getUnsyncedReservationList(companyCd, officeCd,
				this.hmCommonLogic.getIntegerParam(companyCd, null, HmConst.HPB_RESERVATION_SYNC_MAX_RETRY_CNT));
	}

	public List<HPBReservationDto> getModifiedReservations(Integer companyCd, Integer officeCd) {
		return hpbReservation.getModifiedReservations(companyCd, officeCd,
				this.hmCommonLogic.getIntegerParam(companyCd, null, HmConst.HPB_RESERVATION_SYNC_MAX_RETRY_CNT));
	}

	public List<HPBReservationDto> getCancelledReservations(Integer companyCd, Integer officeCd) {
		return hpbReservation.getCancelledReservationList(companyCd, officeCd,
				this.hmCommonLogic.getIntegerParam(companyCd, null, HmConst.HPB_RESERVATION_SYNC_MAX_RETRY_CNT));
	}
}
