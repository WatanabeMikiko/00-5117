package jp.co.groony.hm.web.hmms.hmms085;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuLmappRegistrationDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmms.HmmsLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * LiveMembersアプリ用処理 ロジック スーパークラス
 * @author shirokawa
 */
public class Hmms085Logic extends HmmsLogic {

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

	/**
	 * 店舗マスタDao
	 */
	public OfficeDao officeDao;

	/**
	 * 顧客マスタDao
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 顧客LiveMembersアプリ登録情報DAO
	 */
	public KokyakuLmappRegistrationDao kokyakuLmappRegistrationDao;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * 店舗取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public OfficeDto getOffice(Integer companyCd, Integer officeCd) {
		return this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);
	}

	/**
	 * LMアプリ使用可能フラグ取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public boolean isLmAppUseFlag(Integer companyCd, Integer kokyakuCd) {
		return this.kokyakuDao.isLmAppUseFlag(companyCd, kokyakuCd);
	}

	/**
	 * 顧客取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public KokyakuDto getKokyaku(Integer companyCd, Integer kokyakuCd) {
		return this.kokyakuDao.selectById(companyCd, kokyakuCd);
	}

	/**
	 * 顧客LiveMembersアプリ登録情報取得
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param appPassword
	 * @return
	 */
	public KokyakuLmappRegistrationDto getKokyakuLmappRegistration(Integer companyCd, Integer officeCd, Integer kokyakuCd, String appPassword) {
		return this.kokyakuLmappRegistrationDao.selectByIdExcludeDeleteFlag(companyCd, officeCd, kokyakuCd, appPassword);
	}

	/**
	 * 顧客LiveMembersアプリ登録情報追加
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param fcmToken
	 * @param modelInfo
	 * @return
	 */
	public KokyakuLmappRegistrationDto addKokyakuLmappRegistration(Integer companyCd, Integer officeCd, Integer kokyakuCd, String fcmToken, String modelInfo) throws Exception{

		KokyakuLmappRegistrationDto kokyakuLmappRegistration;
		String appPassword = null;

		//アプリパスワード生成（重複しないようにする）
		while(appPassword == null) {
			appPassword = GrStr.makeRandomString(32);
			//主キーの重複を避けるためdeleteFlag込みで取得する
			kokyakuLmappRegistration = this.kokyakuLmappRegistrationDao.selectById(companyCd, officeCd, kokyakuCd, appPassword);
			if(kokyakuLmappRegistration != null) {
				appPassword = null;
			}
		}

		//データ作成
		kokyakuLmappRegistration = new KokyakuLmappRegistrationDto();
		//会社コード
		kokyakuLmappRegistration.setCompanyCd(companyCd);
		//店舗コード
		kokyakuLmappRegistration.setOfficeCd(officeCd);
		//顧客コード
		kokyakuLmappRegistration.setKokyakuCd(kokyakuCd);
		//アプリパスワード
		kokyakuLmappRegistration.setAppPassword(appPassword);
		//アプリ状態区分（1:利用中、2:制限中、3:要認証）
		kokyakuLmappRegistration.setAppStatusKbn(HmConst.KOKYAKU_LMAPP_REGISTRATION_USE);
		//アプリ端末機種情報
		kokyakuLmappRegistration.setAppModelInfo(modelInfo);
		//Firebase Cloud Messaging トークン
		kokyakuLmappRegistration.setFcmToken(fcmToken);
		//登録日
		kokyakuLmappRegistration.setSignUpDate(GrDate.getSysTimestamp());
		//最終利用日
		kokyakuLmappRegistration.setLastUseDate(GrDate.getSysTimestamp());
		//削除フラグ
		kokyakuLmappRegistration.setDeleteFlag(false);
		//登録ユーザ
		kokyakuLmappRegistration.setRegUser(Integer.valueOf(kokyakuCd).toString());
		//登録日付
		kokyakuLmappRegistration.setRegDate(GrDate.getSysTimestamp());
		//更新ユーザ
		kokyakuLmappRegistration.setUpdUser(Integer.valueOf(kokyakuCd).toString());
		//更新日付
		kokyakuLmappRegistration.setTimestamp(GrDate.getSysTimestamp());
		//レビュー要求フラグ（デフォルトのtrueを設定する）
		kokyakuLmappRegistration.setReviewRequestFlag(true);

		//インサート
		this.kokyakuLmappRegistrationDao.insert(kokyakuLmappRegistration);

		return kokyakuLmappRegistration;
	}

	/**
	 * 本人認証確認
	 * @param kyaDto
	 * @param authentication
	 * @return
	 */
	public boolean authenticationConfirmation(KokyakuDto kyaDto, String authentication){

		if(GrStr.isBlank(authentication)){
			return false;
		}

		String authenticationTel = authentication.replaceAll("[^0-9]","");

		if(!GrStr.isBlank(kyaDto.getKyaTel1())){
			String kyaTel = kyaDto.getKyaTel1().replaceAll("[^0-9]","");
			if(authenticationTel.equals(kyaTel)){
				return true;
			}
		}

		if(!GrStr.isBlank(kyaDto.getKyaMTel1())){
			String kyaMTel = kyaDto.getKyaMTel1().replaceAll("[^0-9]","");
			if(authenticationTel.equals(kyaMTel)){
				return true;
			}
		}

		return false;
	}

}
