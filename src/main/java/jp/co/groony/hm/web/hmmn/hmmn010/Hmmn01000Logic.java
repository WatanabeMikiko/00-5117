package jp.co.groony.hm.web.hmmn.hmmn010;

import java.util.List;

import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.ServiceOfficeDao;
import jp.co.groony.hm.dto.ServiceOfficeDto;
import jp.co.groony.hm.dto.TantouEigyouDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;
import jp.co.groony.util.GrDate;

/**
 * 電子カルテ契約一覧
 */
public class Hmmn01000Logic extends HmmnLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 利用会社DAO
	 */
	public CompanyDao companyDao;

	/**
	 * サービス店舗TBL Dao
	 */
	public ServiceOfficeDao serviceOfficeDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 会社ごとの店舗一覧を取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<ServiceOfficeDto> getServiceList(String service, Integer company) {
		return this.serviceOfficeDao.selectByService(service, company);
	}

	/**
	 * 保存処理
	 *
	 * @param list
	 * @param login
	 * @param service
	 * @return
	 */
	public int save(List<ServiceOfficeDto> list, TantouEigyouDto login, String service) {
		int count = 0;

		for (ServiceOfficeDto dto : list) {
			dto.setServiceCd(service);
			dto.setServiceOfficeCd(dto.getOfficeCd());

			ServiceOfficeDto local = serviceOfficeDao.selectByOffice(service, dto.getServiceCompanyCd(), dto.getServiceOfficeCd());

			if (local == null) {
				dto.setSysInfo(
						login.getTaEigyoCd(), GrDate.getSysTimestamp(), login.getTaEigyoCd(), GrDate.getSysTimestamp());
				serviceOfficeDao.insert(dto);
			} else {
				dto.setSysInfo(
						local.getRegUser(), local.getRegDate(), login.getTaEigyoCd(), GrDate.getSysTimestamp());
				serviceOfficeDao.update(dto);
			}
			count++;
		}
		return count;
	}
}
