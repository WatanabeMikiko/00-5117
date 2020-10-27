package jp.co.groony.hm.web.hmms.hmms085;

import jp.co.groony.hm.dao.KokyakuLmappDao;
import jp.co.groony.hm.dao.KokyakuLmappOfficeDao;
import jp.co.groony.hm.dao.KokyakuLoginDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuLmappDto;
import jp.co.groony.hm.dto.KokyakuLmappOfficeDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * LiveMembersアプリ用パスワード認証 ロジック
 * @author shirokawa
 */
public class Hmms08501Logic extends Hmms085Logic {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
//	/**
//	 * logger
//	 */
//	private static Logger logger = Logger.getLogger(Hmms08501Logic.class);

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/
//	/**
//	 * 顧客マスタDao
//	 */
//	public KokyakuDao kokyakuDao;
	/**
	 * 顧客マスタDao
	 */
	public KokyakuLoginDao kokyakuLoginDao;
	/**
	 * 顧客LiveMembersアプリ登録店舗Dao
	 */
	public KokyakuLmappOfficeDao kokyakuLmappOfficeDao;
	/**
	 * 顧客LiveMembersアプリ追加項目Dao
	 */
	public KokyakuLmappDao kokyakuLmappDao;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * 本人認証処理
	 * @param kokyakuCd
	 * @param authentication
	 * @param kyaPass
	 * @param officeCd
	 * @return
	 */
	public boolean authentication(Integer kokyakuCd, String authentication, String kyaPass, Integer officeCd, String fcmToken){

		//パスワード入力必須チェック
		if(null == kokyakuCd || null == authentication || null == kyaPass){
			return false;
		}

		//顧客コードからユーザ取得
		KokyakuLoginDto kyaDto = this.kokyakuLoginDao.selectByKokyakuCd(kokyakuCd);

		if(kyaDto == null){
			// 未登録
			return false;
		}

		//パスワード設定済み
		if(!GrStr.isBlank(kyaDto.getKyaPass())){
			return false;
		}

		//本人認証
		if(!this.authenticationConfirmation(kyaDto, authentication)){
			return false;
		}

		//パスワード設定
		KokyakuDto kokyakuDto = this.kokyakuDao.selectById(kyaDto.getCompanyCd(), kyaDto.getKokyakuCd());
		kokyakuDto.setKyaPass(kyaPass);
		kokyakuDto.setUpdUser(kokyakuCd.toString());
		this.kokyakuDao.update(kokyakuDto);

		//店舗登録
		if(officeCd != null){
			KokyakuLmappOfficeDto klo = this.kokyakuLmappOfficeDao.selectById(kyaDto.getCompanyCd(), kyaDto.getKokyakuCd(), officeCd);
			if(klo == null){
				klo = new KokyakuLmappOfficeDto();
				klo.setCompanyCd(kyaDto.getCompanyCd());
				klo.setKokyakuCd(kyaDto.getKokyakuCd());
				klo.setOfficeCd(officeCd);
				klo.setDispOrder(this.kokyakuLmappOfficeDao.selectMaxDispOrder(kyaDto.getCompanyCd(), kyaDto.getKokyakuCd()) + 1);
				klo.setRegUser(kyaDto.getKokyakuCd().toString());
				klo.setRegDate(GrDate.getSysTimestamp());
				klo.setUpdUser(kyaDto.getKokyakuCd().toString());
				klo.setTimestamp(GrDate.getSysTimestamp());
				this.kokyakuLmappOfficeDao.insert(klo);
			}
			this.kokyakuLoginDao.updateKyaMyTenpo(kyaDto.getKokyakuCd(), officeCd, kyaDto.getKokyakuCd().toString());
		}

		if(!GrStr.isBlank(fcmToken)){
			KokyakuLmappDto kl = this.kokyakuLmappDao.selectById(kokyakuCd);
			if(kl == null){
				kl = new KokyakuLmappDto();
				kl.setKokyakuCd(kyaDto.getKokyakuCd());
				kl.setCompanyCd(kyaDto.getCompanyCd());
				kl.setFcmToken(fcmToken);
				kl.setRegUser(kyaDto.getKokyakuCd().toString());
				kl.setRegDate(GrDate.getSysTimestamp());
				kl.setUpdUser(kyaDto.getKokyakuCd().toString());
				kl.setTimestamp(GrDate.getSysTimestamp());
				this.kokyakuLmappDao.insert(kl);
			}else{
				kl.setFcmToken(fcmToken);
				kl.setUpdUser(kyaDto.getKokyakuCd().toString());
				this.kokyakuLmappDao.update(kl);
			}
		}

		return true;

	}

	/**
	 * 本人認証確認
	 * @param kyaDto
	 * @param authentication
	 * @return
	 */
	private boolean authenticationConfirmation(KokyakuLoginDto kyaDto, String authentication){

		if(GrStr.isBlank(authentication)){
			return false;
		}

		if(authentication.equals(kyaDto.getKyaMailAddress())){
			return true;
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
