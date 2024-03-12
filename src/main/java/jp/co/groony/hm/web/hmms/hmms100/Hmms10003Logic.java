/**
 * 
 */
package jp.co.groony.hm.web.hmms.hmms100;

import org.apache.log4j.Logger;

import jp.co.groony.hm.dao.HPBReservationDao;
import jp.co.groony.hm.dao.HPBStaffMappingDao;
import jp.co.groony.hm.dto.HPBStaffMappingDto;
import jp.co.groony.util.GrDate;

/**
 * 
 * @author Amit
 *
 */
public class Hmms10003Logic extends Hmms100Logic {

	private static Logger logger = Logger.getLogger(Hmms10003Logic.class);

	public HPBReservationDao hpbReservation;
	public HPBStaffMappingDao hpbStaffMapping;

	public int saveHPBStaffId(String hpbStaffId, String haUserId, Integer companyCd, Integer officeCd) {
		int response = 0;
		String extHpbStaffId = hpbStaffMapping.getHPBStaffId(haUserId, companyCd, officeCd);
		if (extHpbStaffId == null) {
			try {
				HPBStaffMappingDto hPBStaffMappingDto = new HPBStaffMappingDto();
				hPBStaffMappingDto.setCompanyCd(companyCd);
				hPBStaffMappingDto.setOfficeCd(officeCd);
				hPBStaffMappingDto.setHaUserId(haUserId);
				hPBStaffMappingDto.setHpbStaffId(hpbStaffId);
				hPBStaffMappingDto.setRegUser(haUserId);
				hPBStaffMappingDto.setRegDate(GrDate.getSysTimestamp());
				hPBStaffMappingDto.setUpdUser(haUserId);
				hPBStaffMappingDto.setTimestamp(GrDate.getSysTimestamp());
				response = this.hpbStaffMapping.insert(hPBStaffMappingDto);
			} catch (Exception e) {
				response = 0;
			}
		} else {
			response = 1;
		}

		return response;
	}

}
