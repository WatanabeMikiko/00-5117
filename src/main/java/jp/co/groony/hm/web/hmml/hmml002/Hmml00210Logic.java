/**
 *
 */
package jp.co.groony.hm.web.hmml.hmml002;

import java.util.List;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmml.HmmlLogic;

/**
 * @author abe
 *
 */
public class Hmml00210Logic extends HmmlLogic {

	public transient OfficeDao officeDao;

	/**
	 * 店舗リスト取得
	 *
	 * @param companyCd
	 * @return 店舗リスト
	 */
	public List<OfficeDto> getOfficeDtoList(Integer companyCd) {

	//	List<OfficeDto> officeList = this.officeDao.selectByCompanyCdNoECSite(companyCd) ;
	//	List<OfficeDto> officeList = this.officeDao.selectByCompanyCdPossibleLiveMembers(companyCd) ;
		List<OfficeDto> officeList = this.officeDao.selectByCompanyCdInOperation(companyCd) ;

		return officeList;
	}
}
