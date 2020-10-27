package jp.co.groony.hm.web.hmma.hmma017;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuLmappRegistrationDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;

public class Hmma01713Logic extends Hmma017Logic{

	/**
	 * 顧客LiveMembersアプリ登録情報DAO
	 */
	public KokyakuLmappRegistrationDao kokyakuLmappRegistrationDao;

	/**
	 * 店舗情報DAO
	 */
	public OfficeDao officeDao;

	/**
	 * メールマガジンリスト件数取得
	 * @param  companyCd	会社コード	[必須]　
	 * @param  kokyakuCd	顧客コード	[任意]　条件解除null
	 * @param  tkbnList		配信先区分	[必須]　
	 */
	public int getMailMagazineLisCnt( Integer companyCd,Integer kokyakuCd, List<String> tkbnList  ){

		return this.mailMagazineDao.selectCntByKokyaku(companyCd, kokyakuCd, tkbnList);

	}

	/**
	 * LMApp登録情報件数を取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public int selectCntKokyakuLmappRegist(Integer companyCd, Integer kokyakuCd) {
		return kokyakuLmappRegistrationDao.selectCntRegistKokyakuAndTenpo(companyCd, kokyakuCd);
	}

	/**
	 * 顧客コードでLMApp登録情報を取得
	 */
	public List<KokyakuLmappRegistrationDto> selectKokyakuLmappRegist(Integer companyCd, Integer kokyakuCd, int dispCntFrom, int dispCnt, String sortType){
		List<KokyakuLmappRegistrationDto> lmappKokyakuRegistData
			= kokyakuLmappRegistrationDao.registKokyakuAndTenpo(companyCd, kokyakuCd, dispCntFrom, dispCnt, sortType);
		return lmappKokyakuRegistData;
	}


	/**
	 * 店舗ID取得
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @return
	 */
	public String getTenpoId(Integer companyCd, Integer officeCd, Integer kokyakuCd) {
		if (companyCd != null && officeCd != null && kokyakuCd != null) {
			String environment = "";
			try {
				environment = this.hmProp.rPropStr(HmConst.HM_FQDN_NAME);
				environment = environment.replaceAll(".power-k.jp", "");
			}catch (Exception e){
				return "";
			}
			return environment + "-" + companyCd.toString() + "-" + officeCd.toString() + "-" + kokyakuCd.toString();
		} else {
			return "";
		}
	}

	/**
	 * 顧客のLiveMembersアプリ登録情報削除
	 * @param kokyakuLmappRegistrationDto
	 * @param userId
	 */
	public void delReg(KokyakuLmappRegistrationDto kokyakuLmappRegistrationDto, String userId){
		//kokyakuLmappRegistrationDao.delete(kokyakuLmappRegistrationDto);
		this.kokyakuLmappRegistrationDao.updateLogicalDelete(
				kokyakuLmappRegistrationDto.getCompanyCd(), kokyakuLmappRegistrationDto.getOfficeCd(),
				kokyakuLmappRegistrationDto.getKokyakuCd(), kokyakuLmappRegistrationDto.getAppPassword(), userId);
	}

	/**
	 * 利用制限を行う
	 * @param kokyakuLmappRegistrationDto
	 * @param userId
	 */
	public void updRes(KokyakuLmappRegistrationDto kokyakuLmappRegistrationDto, String userId){
		//2:利用制限中をセット
		//kokyakuLmappRegistrationDto.setAppStatusKbn("2");
		//kokyakuLmappRegistrationDao.update(kokyakuLmappRegistrationDto);
		this.kokyakuLmappRegistrationDao.updateAppStatusKbn(
				kokyakuLmappRegistrationDto.getCompanyCd(), kokyakuLmappRegistrationDto.getOfficeCd(),
				kokyakuLmappRegistrationDto.getKokyakuCd(), kokyakuLmappRegistrationDto.getAppPassword(),
				HmConst.KOKYAKU_LMAPP_REGISTRATION_RESTRICT, userId);
	}

	/**
	 * 利用制限を解除する
	 * @param kokyakuLmappRegistrationDto
	 * @param userId
	 */
	public void updCxlRes(KokyakuLmappRegistrationDto kokyakuLmappRegistrationDto, String userId){
		//3:利用中（ログアウト状態）をセット
		//kokyakuLmappRegistrationDto.setAppStatusKbn("3");
		//kokyakuLmappRegistrationDao.update(kokyakuLmappRegistrationDto);
		this.kokyakuLmappRegistrationDao.updateAppStatusKbn(
				kokyakuLmappRegistrationDto.getCompanyCd(), kokyakuLmappRegistrationDto.getOfficeCd(),
				kokyakuLmappRegistrationDto.getKokyakuCd(), kokyakuLmappRegistrationDto.getAppPassword(),
				HmConst.KOKYAKU_LMAPP_REGISTRATION_AUTH, userId);
	}

	/**
	 * LMアプリ使用可能フラグ更新
	 * @param companyCd
	 * @param kokyakuCd
	 * @param lmAppUseFlag
	 */
	public void update(Integer companyCd, Integer kokyakuCd, boolean lmAppUseFlag){
		kokyakuDao.updateLmAppUseFlag(companyCd, kokyakuCd, lmAppUseFlag);
	}
}
