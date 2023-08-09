/**
 * 
 */
package jp.co.groony.hm.web.hmms.hmms100;

import java.sql.Timestamp;
import java.util.LinkedHashMap;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.dao.HPBReservationDao;
import jp.co.groony.hm.dao.HPBStaffMappingDao;
import net.arnx.jsonic.JSON;

/**
 * 
 * @author Amit
 *
 */
public class Hmms10001Logic extends Hmms100Logic {

	private static Logger logger = Logger.getLogger(Hmms10001Logic.class);

	public HPBReservationDao hpbReservation;
	public HPBStaffMappingDao hpbStaffMapping;

	public int updateHpbReservationId(String jsonSyncDataString) {

		int response = 1;
		List<LinkedHashMap<String, String>> syncData = JSON.decode(jsonSyncDataString);
		for (LinkedHashMap<String, String> dataMap : syncData) {
			String reservationId = String.valueOf(dataMap.get("reservation_id"));
			Timestamp reservationupdate = new Timestamp(Long.parseLong(dataMap.get("reservation_up_date")));
			String reservationString = String.valueOf(dataMap.get("reservation_string"));
			String[] arrOfStr = reservationString.split("-");
			Integer companyCd = Integer.parseInt(arrOfStr[0]);
			Integer officeCd = Integer.parseInt(arrOfStr[1]);
			Integer termId = Integer.parseInt(arrOfStr[2]);
			Integer reservationCd = Integer.parseInt(arrOfStr[3]);
			if (hpbReservation.updateHpbReservationId(companyCd, officeCd, termId, reservationCd, reservationId,
					reservationupdate) != 1) {
				response = 0;
			}
		}
		return response;
	}

}
