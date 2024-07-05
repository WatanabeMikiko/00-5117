/**
 * 
 */
package jp.co.groony.hm.web.hmms.hmms100;

import java.sql.Timestamp;
import java.util.LinkedHashMap;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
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

	public int updateHpbReservationId(String jsonSyncDataString, String storeType) {

		int errorCnt = 0;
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
			String haUserId = null;

			String performed_fnc = dataMap.get("performed_function");
			boolean delFlag = false;
			if (performed_fnc != null && "DELETE".equals(performed_fnc)) {
				delFlag = true;
			}
			if (HmConst.HPB_PINK.equals(storeType) && arrOfStr.length >= 5) {
				haUserId = arrOfStr[4];
			}
			// this code will return the number of rows affected. So anything above 0 is
			// considered correct response
			if (hpbReservation.updateHpbReservationDetails(companyCd, officeCd, termId, reservationCd, haUserId,
					reservationId, reservationupdate, storeType, delFlag) <= 0) {
				errorCnt++;
				logger.error("Failed to update HPB Reservation Details; Info: " + dataMap.get("reservation_string"));
			}
		}

		return errorCnt;
	}
}
