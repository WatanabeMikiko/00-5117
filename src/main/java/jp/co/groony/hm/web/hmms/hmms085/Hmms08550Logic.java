package jp.co.groony.hm.web.hmms.hmms085;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrStr;

/**
 * LiveMembersオリーブスパ用初回全店舗追加認証 ロジック
 * @author shirokawa
 */
public class Hmms08550Logic extends Hmms085Logic {

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * 顧客のパスワード更新
	 * @param companyCd
	 * @param kokyakuCd
	 * @param kyaPass
	 * @param userId
	 */
	public int updateKyaPass(Integer companyCd, Integer kokyakuCd, String kyaPass, String userId) {
		return this.kokyakuDao.updateKyaPass(companyCd, kokyakuCd, kyaPass, userId);
	}

	/**
	 * 顧客のマイ店舗更新
	 * @param companyCd
	 * @param kokyakuCd
	 * @param kyaMyTenpo
	 * @param userId
	 * @return
	 */
	public int updateKyaMyTenpo(Integer companyCd, Integer kokyakuCd, Integer kyaMyTenpo, String userId) {
		return this.kokyakuDao.updateKyaMyTenpo(companyCd, kokyakuCd, kyaMyTenpo, userId);
	}

	/**
	 * 全店舗の顧客LiveMembersアプリ登録情報追加
	 * @param companyCd
	 * @param kokyakuCd
	 * @param fcmToken
	 * @param modelInfo
	 * @return
	 * @throws Exception
	 */
	public List<Map<String, Object>> addKokyakuLmappRegistrationAllOffice(Integer companyCd, Integer kokyakuCd, String fcmToken, String modelInfo) throws Exception{

		List<Map<String, Object>> registrationMapList = new ArrayList<Map<String, Object>>();
		List<OfficeDto> officeList = this.officeDao.selectByCoCd(companyCd);

		for(OfficeDto office : officeList) {
			KokyakuLmappRegistrationDto klr = this.addKokyakuLmappRegistration(office.getCompanyCd(), office.getOfficeCd(), kokyakuCd, fcmToken, modelInfo);
			Map<String, Object> registrationMap = new HashMap<String, Object>();
			registrationMap.put("officeCd", klr.getOfficeCd());
			registrationMap.put("appPassword", klr.getAppPassword());
			registrationMap.put("prefectures", GrStr.convNull(this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, office.getOfAddCd()), "東京都"));
			registrationMapList.add(registrationMap);
		}

		return registrationMapList;
	}

}
