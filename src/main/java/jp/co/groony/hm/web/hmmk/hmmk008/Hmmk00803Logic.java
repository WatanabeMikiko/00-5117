/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk008;

import java.util.Arrays;

import jp.co.groony.hm.dao.KaiinMailRegisterDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuSelfRegistrationSettingDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.KaiinMailRegisterDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuSelfRegistrationSettingDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmmk.HmmkLogic;
import jp.co.groony.util.GrDes;



/**
 * モバイル－会員情報入力　ロジック
 * @author fukuie
 *
 */
public class Hmmk00803Logic extends HmmkLogic {

	/**
	 * 顧客Dao
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 会員メール登録Dao
	 */
	public KaiinMailRegisterDao kaiinMailRegisterDao;

	/**
	 * 顧客セルフ属性登録設定DAO
	 */
	public KokyakuSelfRegistrationSettingDao kokyakuSelfRegistrationSettingDao;

	/**
	 * 営業所・店舗DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 会員番号から顧客人数取得
	 * @param companyCd
	 * @param kyaKaiinNo
	 * @return
	 */
	public Integer selectKokyakuCntByKaiinNo(Integer companyCd, String kyaKaiinNo){
		return this.kokyakuDao.selectCntByKaiinNo(companyCd, kyaKaiinNo);
	}

	/**
	 * 会員番号から顧客取得
	 * @param companyCd
	 * @param kyaKaiinNo
	 * @return
	 */
	public KokyakuDto selectKokyakuByKaiinNo(Integer companyCd,String kyaKaiinNo){
		return this.kokyakuDao.selectByKaiinNo(companyCd, kyaKaiinNo);
	}

	/**
	 * 会員メール登録追加
	 * @param kmrDto
	 * @return
	 */
	public int insertKaiinMailRegister(KaiinMailRegisterDto kmrDto){
		return this.kaiinMailRegisterDao.insert(kmrDto);
	}

	/**
	 * 会員メール登録番号取得
	 * @return
	 */
	public Integer getCurrvalKaiinMailRegisterNo(){
		return this.kaiinMailRegisterDao.getCurrvalKaiinMailRegisterNoSeq();
	}

	/**
	 * 顧客セルフ属性登録設定取得
	 */
	public KokyakuSelfRegistrationSettingDto getKokyakuSelfRegistrationSetting(Integer companyCd, Integer kokyakuCd) {
		return this.kokyakuSelfRegistrationSettingDao.selectByKokyakuCd(companyCd, kokyakuCd);
	}

	/**
	 * 会員登録(16進)データの複合化
	 * @param pData
	 * @return
	 * @throws Exception
	 */
	public Integer[] decryptHex(String pData)throws Exception{

		byte[] data = this.decryptByteArray(this.strToByteArray(pData));

		byte[] byteCompanyCd = Arrays.copyOfRange(data, 0, 4);
		byte[] byteOfficeCd = Arrays.copyOfRange(data, 4, 8);
		byte[] byteKokyakuCd = Arrays.copyOfRange(data, 8, 12);

		Integer[] ret = new Integer[3];

		ret[0] = GrDes.byteToInt(byteCompanyCd);
		ret[1] = GrDes.byteToInt(byteOfficeCd);
		ret[2] = GrDes.byteToInt(byteKokyakuCd);

		return ret;
	}

	/**
	 * 顧客コードから会員番号を取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public String selectKaiinNoByKokyakuCd(Integer companyCd, Integer kokyakuCd){

		KokyakuDto kya = this.kokyakuDao.selectById(companyCd, kokyakuCd);

		if(kya == null)return null;

		return kya.getKyaKaiinNo();
	}

	/**
	 * 店舗取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public OfficeDto getOffice(Integer companyCd, Integer officeCd){
		return this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);
	}
}
