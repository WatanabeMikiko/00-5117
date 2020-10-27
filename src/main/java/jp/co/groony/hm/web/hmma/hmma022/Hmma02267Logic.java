/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Date;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.OfficeDto;

/**
 * 継続率表－日別－初来店者ロジッククラス
 */
public class Hmma02267Logic {

	/**
	 * 継続率表日別 継続来店者DAO
	 */
	public Hmma02266Dao hmma02266Dao;

	/**
	 * 営業所・店舗DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 店舗名取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public String getOfficeName(Integer companyCd, Integer officeCd) {
		OfficeDto officeDto = officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);
		if (officeDto == null) {
			throw new SRuntimeException("Eapp1231");
		}
		return officeDto.getOfName();
	}

	/**
	 * 初来店客を取得
	 * @param companyCd
	 * @param officeCd
	 * @param firstVisitStartDate
	 * @param firstVisitEndDate
	 * @return
	 */
	public List<Hmma02266CustomersDto> getCustomersList(Integer companyCd, Integer officeCd, Date firstVisitStartDate, Date firstVisitEndDate) {
		return this.hmma02266Dao.selectHmma02266KokyakuList(companyCd, officeCd, firstVisitStartDate, firstVisitEndDate);
	}

}
