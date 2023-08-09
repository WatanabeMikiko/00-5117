
package jp.co.groony.hm.web.hmms.hmms100;
import org.apache.log4j.Logger;

import jp.co.groony.hm.dao.HPBReservationDao;

/**
 * 
 * @author Amit
 *
 */
public class Hmms10006Logic extends Hmms100Logic {

	private static Logger logger = Logger.getLogger(Hmms10006Logic.class);

	public HPBReservationDao hpbReservation;

	public int insertFutureReservationsToSync(Integer companyCd, String officeCd) {
		int response = -1;
		response = hpbReservation.insertFutureReservationsToSync(companyCd, officeCd);
		return response;
	}
	
}
