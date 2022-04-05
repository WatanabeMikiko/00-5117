package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.dao.KokyakuSelfRegistrationSettingDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.KokyakuSelfRegistrationSettingDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;
import jp.co.groony.util.GrDate;


/**
 * セルフ属性登録必須設定 ロジック
 * @author shirokawa
 */
public class Hmma090K1Logic extends Hmma090Logic {

	/**
	 * 営業所・店舗DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 顧客セルフ属性登録設定DAO
	 */
	public KokyakuSelfRegistrationSettingDao kokyakuSelfRegistrationSettingDao;

	/**
	 * 顧客セルフ属性登録設定取得
	 * @param companyCd
	 * @return
	 */
	public KokyakuSelfRegistrationSettingDto getKokyakuSelfRegistrationSetting(Integer companyCd, Integer officeCd){
		return this.kokyakuSelfRegistrationSettingDao.selectById(companyCd, officeCd);
	}

	/**
	 * 顧客セルフ属性登録設定インサート
	 * @param page
	 * @return
	 */
	public int insertKokyakuSelfRegistrationSetting(Hmma090K1Page page){

		KokyakuSelfRegistrationSettingDto kokyakuSelfRegistrationSettingDto = new KokyakuSelfRegistrationSettingDto();

		kokyakuSelfRegistrationSettingDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		kokyakuSelfRegistrationSettingDto.setOfficeCd(page.selectOffice);

		kokyakuSelfRegistrationSettingDto.setKsrsKyaNameMeiRequired(page.ksrsKyaNameMeiRequired);
		kokyakuSelfRegistrationSettingDto.setKsrsKyaSexRequired(page.ksrsKyaSexRequired);
		kokyakuSelfRegistrationSettingDto.setKsrsKyaBirthdayRequired(page.ksrsKyaBirthdayRequired);
		kokyakuSelfRegistrationSettingDto.setKsrsKyaPostNo1Required(page.ksrsKyaPostNo1Required);
		kokyakuSelfRegistrationSettingDto.setKsrsKyaAddCdRequired(page.ksrsKyaAddCdRequired);
		kokyakuSelfRegistrationSettingDto.setKsrsKyaAddress1Required(page.ksrsKyaAddress1Required);
		kokyakuSelfRegistrationSettingDto.setKsrsKyaAddress2Required(page.ksrsKyaAddress2Required);
		kokyakuSelfRegistrationSettingDto.setKsrsKyaAddress3Required(page.ksrsKyaAddress3Required);
		kokyakuSelfRegistrationSettingDto.setKsrsKyaTel1Required(page.ksrsKyaTel1Required);
		kokyakuSelfRegistrationSettingDto.setKsrsKyaMTel1Required(page.ksrsKyaMTel1Required);
		kokyakuSelfRegistrationSettingDto.setKsrsKyaDoukiVisibled(page.ksrsKyaDoukiVisibled);

		kokyakuSelfRegistrationSettingDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		kokyakuSelfRegistrationSettingDto.setRegDate(GrDate.getSysTimestamp());
		kokyakuSelfRegistrationSettingDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		kokyakuSelfRegistrationSettingDto.setTimestamp(GrDate.getSysTimestamp());

		int cnt = this.kokyakuSelfRegistrationSettingDao.insert(kokyakuSelfRegistrationSettingDto);

		if(cnt > 0){
			page.kokyakuSelfRegistrationSettingDto = kokyakuSelfRegistrationSettingDto;
			page.insertFlag = false;
		}

		return cnt;
	}

	/**
	 * 顧客セルフ属性登録設定アップデート
	 * @param page
	 * @return
	 */
	public int updateKokyakuSelfRegistrationSetting(Hmma090K1Page page){

		KokyakuSelfRegistrationSettingDto kokyakuSelfRegistrationSettingDto = page.kokyakuSelfRegistrationSettingDto;

		kokyakuSelfRegistrationSettingDto.setKsrsKyaNameMeiRequired(page.ksrsKyaNameMeiRequired);
		kokyakuSelfRegistrationSettingDto.setKsrsKyaSexRequired(page.ksrsKyaSexRequired);
		kokyakuSelfRegistrationSettingDto.setKsrsKyaBirthdayRequired(page.ksrsKyaBirthdayRequired);
		kokyakuSelfRegistrationSettingDto.setKsrsKyaPostNo1Required(page.ksrsKyaPostNo1Required);
		kokyakuSelfRegistrationSettingDto.setKsrsKyaAddCdRequired(page.ksrsKyaAddCdRequired);
		kokyakuSelfRegistrationSettingDto.setKsrsKyaAddress1Required(page.ksrsKyaAddress1Required);
		kokyakuSelfRegistrationSettingDto.setKsrsKyaAddress2Required(page.ksrsKyaAddress2Required);
		kokyakuSelfRegistrationSettingDto.setKsrsKyaAddress3Required(page.ksrsKyaAddress3Required);
		kokyakuSelfRegistrationSettingDto.setKsrsKyaTel1Required(page.ksrsKyaTel1Required);
		kokyakuSelfRegistrationSettingDto.setKsrsKyaMTel1Required(page.ksrsKyaMTel1Required);

		kokyakuSelfRegistrationSettingDto.setKsrsKyaDoukiVisibled(page.ksrsKyaDoukiVisibled);
		kokyakuSelfRegistrationSettingDto.setUpdUser(page.getHansokuUserDto().getHaUserId());

		return this.kokyakuSelfRegistrationSettingDao.update(kokyakuSelfRegistrationSettingDto);
	}

	/**
	 * セルフ属性登録必須一括設定
	 * @param page
	 * @return
	 */
	public int allConfigurationKokyakuSelfRegistrationSetting(Hmma090K1Page page){

		Integer tenpoGroupNo = page.getHansokuUserDto().getTenpoGroupNo();
		List<TenpoGroupMappingDto> tenpoList= this.tenpoGroupMappingDao.selectByTenpoGroupNo(tenpoGroupNo);

		int cnt = 0;
		boolean insertFlag;

		for(TenpoGroupMappingDto tgm : tenpoList){

			KokyakuSelfRegistrationSettingDto kokyakuSelfRegistrationSettingDto = this.kokyakuSelfRegistrationSettingDao.selectById(page.getHansokuUserDto().getCompanyCd(), tgm.getOfficeCd());

			if(kokyakuSelfRegistrationSettingDto == null){
				kokyakuSelfRegistrationSettingDto = new KokyakuSelfRegistrationSettingDto();
				insertFlag = true;
			}else{
				insertFlag = false;
			}

			if(insertFlag){
				kokyakuSelfRegistrationSettingDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
				kokyakuSelfRegistrationSettingDto.setOfficeCd(tgm.getOfficeCd());
			}
			kokyakuSelfRegistrationSettingDto.setKsrsKyaNameMeiRequired(page.ksrsKyaNameMeiRequired);
			kokyakuSelfRegistrationSettingDto.setKsrsKyaSexRequired(page.ksrsKyaSexRequired);
			kokyakuSelfRegistrationSettingDto.setKsrsKyaBirthdayRequired(page.ksrsKyaBirthdayRequired);
			kokyakuSelfRegistrationSettingDto.setKsrsKyaPostNo1Required(page.ksrsKyaPostNo1Required);
			kokyakuSelfRegistrationSettingDto.setKsrsKyaAddCdRequired(page.ksrsKyaAddCdRequired);
			kokyakuSelfRegistrationSettingDto.setKsrsKyaAddress1Required(page.ksrsKyaAddress1Required);
			kokyakuSelfRegistrationSettingDto.setKsrsKyaAddress2Required(page.ksrsKyaAddress2Required);
			kokyakuSelfRegistrationSettingDto.setKsrsKyaAddress3Required(page.ksrsKyaAddress3Required);
			kokyakuSelfRegistrationSettingDto.setKsrsKyaTel1Required(page.ksrsKyaTel1Required);
			kokyakuSelfRegistrationSettingDto.setKsrsKyaMTel1Required(page.ksrsKyaMTel1Required);
			kokyakuSelfRegistrationSettingDto.setKsrsKyaDoukiVisibled(page.ksrsKyaDoukiVisibled);

			if(insertFlag){
				kokyakuSelfRegistrationSettingDto.setRegUser(page.getHansokuUserDto().getHaUserId());
				kokyakuSelfRegistrationSettingDto.setRegDate(GrDate.getSysTimestamp());
			}
			kokyakuSelfRegistrationSettingDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			if(insertFlag)kokyakuSelfRegistrationSettingDto.setTimestamp(GrDate.getSysTimestamp());

			if(insertFlag){
				cnt += this.kokyakuSelfRegistrationSettingDao.insert(kokyakuSelfRegistrationSettingDto);
			}else{
				cnt += this.kokyakuSelfRegistrationSettingDao.update(kokyakuSelfRegistrationSettingDto);
			}

		}

		return cnt;

	}

}
