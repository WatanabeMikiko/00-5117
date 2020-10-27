/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.OfficeDto;

/**
 * 継続率表－月別－来客・未来客ロジッククラス
 */
public class Hmma02265Logic {

	/**
	 * 継続率表週別 継続来店者DAO
	 */
	public Hmma02263Dao hmma02263Dao;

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
	 * 来店客・未来店客を取得
	 * @param companyCd
	 * @param officeCd
	 * @param firstVisitStartDate
	 * @param firstVisitEndDate
	 * @param continueVisitStartDate
	 * @param continueVisitEndDate
	 * @return
	 */
	public List<Hmma02263CustomersDto> getCustomersList(Integer companyCd, Integer officeCd, Date firstVisitStartDate, Date firstVisitEndDate,
			Date continueVisitStartDate, Date continueVisitEndDate) {
		List<Hmma02263KokyakuDto> hmma02263KokyakuDtoList = 
					this.hmma02263Dao.selectHmma02263KokyakuList(companyCd, officeCd, firstVisitStartDate, firstVisitEndDate,
							continueVisitStartDate, continueVisitEndDate);
		List<Hmma02263CustomersDto> hmma02263CustomersList = new ArrayList<Hmma02263CustomersDto>();  
		Hmma02263CustomersDto hmma02263CustomersDto = null;
		int idx1 = 0;
		int idx2 = 0;
		for (Hmma02263KokyakuDto hmma02263KokyakuDto : hmma02263KokyakuDtoList) {
			if (hmma02263KokyakuDto.isContinueFlag()) {
				if (hmma02263CustomersList.size() < idx1 + 1) {
					hmma02263CustomersDto = new Hmma02263CustomersDto();
					hmma02263CustomersList.add(hmma02263CustomersDto);
				} else {
					hmma02263CustomersDto = hmma02263CustomersList.get(idx1);
				}
				hmma02263CustomersDto.setVisitingkokyakuCd(hmma02263KokyakuDto.getKokyakuCd());
				hmma02263CustomersDto.setVisitingCustomers(hmma02263KokyakuDto.getKyaName());
				idx1++;
			} else {
				if (hmma02263CustomersList.size() < idx2 + 1) {
					hmma02263CustomersDto = new Hmma02263CustomersDto();
					hmma02263CustomersList.add(hmma02263CustomersDto);
				} else {
					hmma02263CustomersDto = hmma02263CustomersList.get(idx2);
				}
				hmma02263CustomersDto.setNonVisitingkokyakuCd(hmma02263KokyakuDto.getKokyakuCd());
				hmma02263CustomersDto.setNonVisitingCustomers(hmma02263KokyakuDto.getKyaName());
				idx2++;
			}
				
		}
		return hmma02263CustomersList;
	}

}
