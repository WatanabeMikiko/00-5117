package jp.co.groony.hm.web.hmms.hmms085;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import jp.co.groony.hm.dao.KokyakuLmappDao;
import jp.co.groony.hm.dao.KokyakuLmappOfficeDao;
import jp.co.groony.hm.dao.KokyakuLoginDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuLmappDto;
import jp.co.groony.hm.dto.KokyakuLmappOfficeDto;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * LiveMembers移行処理 ロジック
 * @author shirokawa
 */
public class Hmms08510Logic extends Hmms085Logic {

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

	/**
	 * 顧客マスタDao
	 */
	public KokyakuLoginDao kokyakuLoginDao;

	/**
	 * 顧客LiveMembersアプリ追加項目Dao
	 */
	public KokyakuLmappDao kokyakuLmappDao;

	/**
	 * 顧客LiveMembersアプリ登録店舗Dao
	 */
	public KokyakuLmappOfficeDao kokyakuLmappOfficeDao;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * 顧客コードから会社コード取得
	 * @param kokyakuCd
	 * @return
	 */
	public Integer getCompanyCdByKokyakuCd(Integer kokyakuCd) {
		if(null == kokyakuCd) {
			return null;
		}
		//顧客コードからユーザ取得
		KokyakuLoginDto kyaDto = this.kokyakuLoginDao.selectByKokyakuCd(kokyakuCd);
		if(kyaDto == null) {
			return null;
		}
		return kyaDto.getCompanyCd();
	}

	/**
	 * 認証処理
	 * @param kokyakuCd
	 * @param kyaPassword
	 * @param authentication
	 * @return
	 */
	public boolean authentication(KokyakuDto kokyaku, String kyaPassword, String authentication){

		//パスワード認証が通ればOK
		if(!GrStr.isBlank(kyaPassword) && kyaPassword.equals(kokyaku.getKyaPass())) {
			return true;
		}

		//本人認証が通ればOK
		if(this.authenticationConfirmation(kokyaku, authentication)) {
			return true;
		}

		return false;
	}

	/**
	 * 移行登録処理
	 * @param kokyakuCd
	 * @param kyaPassword
	 * @param authentication
	 * @param fcmToken
	 * @param modelInfo
	 * @return
	 * @throws Exception
	 */
	public ArrayList<HashMap<String, Object>> migrationRegistration(KokyakuDto kokyaku, String kyaPassword, String authentication, String fcmToken, String modelInfo) throws Exception{

		//旧LMアプリ用の店舗データを取得
		List<KokyakuLmappOfficeDto> kokyakuLmappOfficeList = this.kokyakuLmappOfficeDao.selectByKokyakuCd(kokyaku.getCompanyCd(), kokyaku.getKokyakuCd());

		ArrayList<HashMap<String, Object>> registrationList = new ArrayList<HashMap<String, Object>>();

		KokyakuLmappRegistrationDto kokyakuLmappRegistration;
		HashMap<String, Object> registrationMap;

		//旧LMアプリ用の店舗データ分登録する
		for(KokyakuLmappOfficeDto kokyakuLmappOffice : kokyakuLmappOfficeList) {

			//旧LMアプリ用の店舗データからマルチログイン対応LMアプリ用のデータを登録する
			kokyakuLmappRegistration = this.addKokyakuLmappRegistration(kokyakuLmappOffice.getCompanyCd(), kokyakuLmappOffice.getOfficeCd(), kokyakuLmappOffice.getKokyakuCd(), fcmToken, modelInfo);

			//端末への返送データの作成
			registrationMap = new HashMap<String, Object>();

			registrationMap.put("companyCd", kokyakuLmappRegistration.getCompanyCd());
			registrationMap.put("officeCd", kokyakuLmappRegistration.getOfficeCd());
			registrationMap.put("kokyakuCd", kokyakuLmappRegistration.getKokyakuCd());
			registrationMap.put("appPassword", kokyakuLmappRegistration.getAppPassword());

			registrationList.add(registrationMap);
		}

		//旧LMアプリ用のデータを取得
		KokyakuLmappDto kokyakuLmapp = this.kokyakuLmappDao.selectById(kokyaku.getKokyakuCd());

		//旧LMアプリ用のデータにマルチログイン移行フラグをtrueに設定する
		if(kokyakuLmapp == null){
			kokyakuLmapp = new KokyakuLmappDto();
			kokyakuLmapp.setKokyakuCd(kokyaku.getKokyakuCd());
			kokyakuLmapp.setCompanyCd(kokyaku.getCompanyCd());
			kokyakuLmapp.setMultiLoginMigrationFlag(true);
			kokyakuLmapp.setRegUser(kokyaku.getKokyakuCd().toString());
			kokyakuLmapp.setRegDate(GrDate.getSysTimestamp());
			kokyakuLmapp.setUpdUser(kokyaku.getKokyakuCd().toString());
			kokyakuLmapp.setTimestamp(GrDate.getSysTimestamp());
			this.kokyakuLmappDao.insert(kokyakuLmapp);
		}else{
			kokyakuLmapp.setMultiLoginMigrationFlag(true);
			kokyakuLmapp.setUpdUser(kokyaku.getKokyakuCd().toString());
			this.kokyakuLmappDao.update(kokyakuLmapp);
		}

		return registrationList;
	}

}
