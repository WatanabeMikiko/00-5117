/**
 * 
 */
package jp.co.groony.hm.web.hmms.hmms100;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HpbWatchdogDao;
import jp.co.groony.hm.dto.HpbWatchdogDto;
import jp.co.groony.util.GrDate;

/**
 * 
 * @author Sumukha
 *
 */
public class Hmms10007Logic extends Hmms100Logic {

	/**
	 * HPB_連携 スタッフ同期Dao
	 */
	public HpbWatchdogDao hpbWatchdogDao;

	// Update or Insert HpbWatchdogDto for every N minutes
	public int hpbWatchdogLastPingDate(final Hmms10007Page page) {
		HpbWatchdogDto hpbWatchdogDto = hpbWatchdogDao.selectByCompanyCdOfficeCd(page.companyCd, page.officeCd);
		if (hpbWatchdogDto != null) {
			hpbWatchdogDto.setLastPingDate(GrDate.getSysTimestamp());
			hpbWatchdogDto.setUpdUser(HmConst.HPB_CHROME_EXTENSION_USER);
			return this.hpbWatchdogDao.update(hpbWatchdogDto);
		} else {
			hpbWatchdogDto = new HpbWatchdogDto();
			hpbWatchdogDto.setCompanyCd(page.companyCd);
			hpbWatchdogDto.setOfficeCd(page.officeCd);
			hpbWatchdogDto.setLastPingDate(GrDate.getSysTimestamp());
			hpbWatchdogDto.setMailSentDate(null);
			hpbWatchdogDto.setMailSendStatus(null);
			hpbWatchdogDto.setRegUser(HmConst.HPB_CHROME_EXTENSION_USER);
			hpbWatchdogDto.setRegDate(GrDate.getSysTimestamp());
			hpbWatchdogDto.setUpdUser(HmConst.HPB_CHROME_EXTENSION_USER);
			return this.hpbWatchdogDao.insert(hpbWatchdogDto);
		}
	}
}
