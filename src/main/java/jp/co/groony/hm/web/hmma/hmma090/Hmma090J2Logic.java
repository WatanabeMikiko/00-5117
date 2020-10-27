package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.util.GrDate;

/**
 * 契約書有効無効設定 ロジック
 * @author shirokawa
 */
public class Hmma090J2Logic extends Hmma090Logic {

	/**
	 * POS管理(会社単位)DAO
	 */
	public PosSystemManageCompanyDao posSystemManageCompanyDao;

	/**
	 * POS管理(会社単位)の契約書機能有効フラグを取得する
	 * @param companyCd
	 * @return
	 */
	public boolean isContractEnableFlg(Integer companyCd){

		PosSystemManageCompanyDto psmc = this.posSystemManageCompanyDao.selectById(companyCd);
		if(psmc != null) return psmc.isContractEnableFlg();
		else return false;

	}

	/**
	 * POS管理(会社単位)の契約書機能有効フラグを更新する
	 * @param companyCd
	 * @param contractEnableFlg
	 * @param haUserId
	 * @return
	 */
	public int updateContractEnableFlg(Integer companyCd, boolean contractEnableFlg, String haUserId){

		PosSystemManageCompanyDto psmc = this.posSystemManageCompanyDao.selectById(companyCd);

		int cnt = 0;

		if(psmc != null){

			psmc.setContractEnableFlg(contractEnableFlg);
			psmc.setUpdUser(haUserId);

			cnt = this.posSystemManageCompanyDao.update(psmc);

		}else{

			psmc = new PosSystemManageCompanyDto();
			psmc.setCompanyCd(companyCd);
			psmc.setContractEnableFlg(contractEnableFlg);
			psmc.setRegUser(haUserId);
			psmc.setRegDate(GrDate.getSysTimestamp());
			psmc.setUpdUser(haUserId);
			psmc.setTimestamp(GrDate.getSysTimestamp());

			cnt = this.posSystemManageCompanyDao.insert(psmc);

		}

		return cnt;

	}

}
