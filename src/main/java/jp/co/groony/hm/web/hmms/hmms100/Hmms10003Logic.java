/**
 * 
 */
package jp.co.groony.hm.web.hmms.hmms100;

import org.apache.log4j.Logger;

import jp.co.groony.hm.dao.HPBReservationDao;
import jp.co.groony.hm.dao.HPBStaffMappingDao;

/**
 * 
 * @author Amit
 *
 */
public class Hmms10003Logic extends Hmms100Logic {

	private static Logger logger = Logger.getLogger(Hmms10003Logic.class);

	public HPBReservationDao hpbReservation;
	public HPBStaffMappingDao hpbStaffMapping;

	public int saveHPBStaffId(String hpbStaffId, String haUserId, Integer companyCd) {
		int response = 0;
		String extHpbStaffId = hpbStaffMapping.getHPBStaffId(haUserId, companyCd);
		if (extHpbStaffId == null) {
			try {
				response = hpbStaffMapping.insertHPBStaffId(hpbStaffId, haUserId, companyCd);
			} catch (Exception e) {
				if (e.getMessage().equals(
						"[ESSR0072]SQLException(SQL=[INSERT INTO hpb_staff_mapping (hpb_staff_id, ha_user_id, company_cd) VALUES(?, ?, ?)], Message=[[ESSR0072]SQLException(SQL=[INSERT INTO hpb_staff_mapping (hpb_staff_id, ha_user_id, company_cd) VALUES(?, ?, ?)], Message=[0], ErrorCode=02000, SQLState={3}) occurred : [SQLException(Message=[No results were returned by the query.], ErrorCode=0, SQLState=02000) occurred], [No results were returned by the query.], ErrorCode=0, SQLState=02000) occurred"))
					response = 1;
				else
					response = 0;
			}
		} else
			response = 1;
		return response;
	}

}
