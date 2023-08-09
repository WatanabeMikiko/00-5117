/**
 * 
 */
package jp.co.groony.hm.web.hmms.hmms100;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.dao.HPBReservationDao;

/**
 * 
 * @author Amit
 *
 */
public class Hmms10005Logic extends Hmms100Logic {

	private static Logger logger = Logger.getLogger(Hmms10005Logic.class);

	public HPBReservationDao hpbReservation;

	public List<String> getAlreadySyncedReservationIds(Integer companyCd, Integer officeCd, String date) {
		return hpbReservation.getAlreadySyncedReservationIds(companyCd,officeCd, date);
	}
	
}
