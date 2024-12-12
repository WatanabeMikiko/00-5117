package jp.co.groony.hm.web.hmms.hmms085;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuLmappRegistrationDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * LiveMembersオリーブスパ用初回全店舗追加認証 ロジック
 * @author shirokawa
 */
public class Hmms08553Logic extends Hmms085Logic {

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

	/**
	 * 販促アプリの購入会社テーブルDAO
	 */
	public CompanyDao companyDao;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * オリーブスパ会社コード取得
	 * @return
	 */
	public Integer getOlivespaCompanyCd() {
		return this.hmCommonLogic.getIntegerParam(null, null, HmConst.HMMS08553_OLIVESPA_COMPANYCD);
	}

	/**
	 * 会社取得
	 * @param companyCd
	 * @return
	 */
	public CompanyDto getCompany(Integer companyCd) {
		return this.companyDao.selectById(companyCd);
	}

	/**
	 * メールアドレスが存在するか？
	 * @param companyCd
	 * @param kyaMailAddress
	 * @return
	 */
	public boolean isExistsKyaMailAddress(Integer companyCd, String kyaMailAddress){
		return this.kokyakuDao.isExistsKyaMailAddress(companyCd, kyaMailAddress, null);
	}

	/**
	 * 顧客を追加
	 * @param companyCd
	 * @param kyaNameSei
	 * @param kyaNameMei
	 * @param kyaFurigana
	 * @param kyaMailAddress
	 * @param kyaPassword
	 * @param kyaMTel
	 * @param kyaSex
	 * @return
	 * @throws Exception
	 */
	public KokyakuDto addKokyaku(Integer companyCd, String kyaNameSei, String kyaNameMei, String kyaFurigana,
			String kyaMailAddress, String kyaPassword, String kyaMTel, String kyaSex) throws Exception {

		// 会員番号を作成
		String kaiinNo = HmConst.POS_SERVER_OFFICE_CD + "-" + HmConst.POS_SERVER_TERM_ID + "-" + this.kokyakuDao.getNextvalKyaKaiinNoSeq();

		//顧客テーブルに追加
		KokyakuDto kokyakuDto = new KokyakuDto();
		kokyakuDto.setCompanyCd(companyCd);								// 会社コード
		kokyakuDto.setKyaKaiinNo(kaiinNo);								// 会員番号
		kokyakuDto.setKyaNameSei(kyaNameSei);
		kokyakuDto.setKyaNameMei(GrStr.isBlank(kyaNameMei) ? "" : kyaNameMei);
		if (GrStr.isBlank(kyaNameMei)) {
			kokyakuDto.setKyaName(kyaNameSei);							// 顧客名
		} else {
			String kyaName = kyaNameSei + " " + kyaNameMei;
			if(kyaName.length() > 100) {
				kyaName = kyaNameSei + kyaNameMei;
			}
			kokyakuDto.setKyaName(kyaName);		// 顧客名
		}
		kokyakuDto.setKyaKbn(HmConst.KYA_KBN_KOJIN);					// 顧客区分
		kokyakuDto.setKyaFurigana(kyaFurigana);							// フリガナ
		kokyakuDto.setKyaSex(kyaSex);									// 性別
		kokyakuDto.setKyaMailAddress(kyaMailAddress);					// メールアドレス
		kokyakuDto.setMakKbn(HmConst.MAK_KBN_PC);						// メールアドレス区分(PC)
		kokyakuDto.setKyaMTel1(kyaMTel);								// 携帯電話番号1
		kokyakuDto.setMgFlg(true);										// メルマガ購読フラグ
		kokyakuDto.setEnqFlg(true);										// アンケート対象フラグ
		kokyakuDto.setKyaPoint(0);										// ポイント
		kokyakuDto.setKyaPass(kyaPassword);								// パスワード
		kokyakuDto.setKyaKaiinFirstLoginFlg(false);						// 会員ページ初回ログインフラグ
		kokyakuDto.setRegUser(HmConst.OLIVESPA_APP_USERID);			// 登録ユーザ
		kokyakuDto.setRegDate(GrDate.getSysTimestamp());				// 登録日付
		kokyakuDto.setUpdUser(HmConst.OLIVESPA_APP_USERID);			// 更新ユーザ
		kokyakuDto.setTimestamp(GrDate.getSysTimestamp());				// 更新日付
		kokyakuDto.setLmRegistDate(GrDate.getSysTimestamp());			// LM登録日付

		this.kokyakuDao.insert(kokyakuDto);

		// 追加したデータを検索し、顧客コード(kokyaku_cd) 取得
		kokyakuDto = this.kokyakuDao.selectByCoKyaNo(companyCd, kaiinNo);

		return kokyakuDto;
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
