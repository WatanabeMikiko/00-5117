package jp.co.groony.hm.web.hmml.hmml011;

import jp.co.groony.hm.dao.KokyakuSelfRegistrationSettingDao;
import jp.co.groony.hm.dto.KokyakuSelfRegistrationSettingDto;
import jp.co.groony.hm.web.hmml.HmmlLogic;


/**
 * セルフ属性登録 ロジック スーパークラス
 * @author shirokawa
 */
public class Hmml011Logic extends HmmlLogic {

	/**
	 * 顧客セルフ属性登録設定DAO
	 */
	public KokyakuSelfRegistrationSettingDao kokyakuSelfRegistrationSettingDao;

	public KokyakuSelfRegistrationSettingDto getKokyakuSelfRegistrationSetting(Integer companyCd, Integer officeCd){

		KokyakuSelfRegistrationSettingDto kokyakuSelfRegistrationSettingDto = this.kokyakuSelfRegistrationSettingDao.selectById(companyCd, officeCd);

		if(kokyakuSelfRegistrationSettingDto == null){
			kokyakuSelfRegistrationSettingDto = new KokyakuSelfRegistrationSettingDto();
			kokyakuSelfRegistrationSettingDto.setKsrsKyaNameMeiRequired(false);
			kokyakuSelfRegistrationSettingDto.setKsrsKyaSexRequired(false);
			kokyakuSelfRegistrationSettingDto.setKsrsKyaBirthdayRequired(false);
			kokyakuSelfRegistrationSettingDto.setKsrsKyaPostNo1Required(false);
			kokyakuSelfRegistrationSettingDto.setKsrsKyaAddCdRequired(false);
			kokyakuSelfRegistrationSettingDto.setKsrsKyaAddress1Required(false);
			kokyakuSelfRegistrationSettingDto.setKsrsKyaAddress2Required(false);
			kokyakuSelfRegistrationSettingDto.setKsrsKyaAddress3Required(false);
			kokyakuSelfRegistrationSettingDto.setKsrsKyaTel1Required(false);
			kokyakuSelfRegistrationSettingDto.setKsrsKyaMTel1Required(false);
		}

		return kokyakuSelfRegistrationSettingDto;
	}

}
