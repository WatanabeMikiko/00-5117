/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk004;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KokyakuLoginDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmmk.HmmkLogic;



/**
 * モバイル-　会員情報編集　ロジック
 * @author fukuie
 *
 */
public class Hmmk00400Logic extends HmmkLogic {

	public KokyakuLoginDao kokyakuLoginDao;
	
	/**
	 * 汎用マスタテーブルDAO
	 */
	public HanyouMastDao hanyouMastDao;
	
	/**
	 * オフィスDAO
	 */
	public OfficeDao officeDao;
	
	
	public KokyakuLoginDto getKokyakuData(Integer kokyakuCd){

		return this.kokyakuLoginDao.selectById(kokyakuCd);
	}
	
	/**
	 * 汎用ネーム取得
	 * @param hanyouCd
	 * @param itemCd
	 */
	public String hanyouGetItemName( String hanyouCd, final String itemCd ){

		HanyouMastDto dto = this.hanyouMastDao.selectById(hanyouCd, itemCd);

		return null == dto ? null : dto.getItemName();
	}

	/**
	 * 予約メール事前通知日数を文字列に変換
	 * 
	 * @param kyaReservationMaildays 予約メール事前通知日数
	 * @return 表示用予約メール事前通知
	 */
	public String getKyaReservationMailDaysDisp(Integer kyaReservationMaildays) {
		
		if (kyaReservationMaildays == null) return null;
		
		return this.hmCommonLogic.getItemName(HmConst.HCD_KYA_RESERVATION_MAIL_DAYS, String.valueOf(kyaReservationMaildays));
	}
	
	/**
	 * マイ店舗を店舗名に変換
	 * 
	 * @param companyCd
	 * @param kyaMyTenpo
	 * @return
	 */
	public String getKyaMyTenpoDisp(Integer companyCd, Integer kyaMyTenpo) {
		
		if (companyCd == null || kyaMyTenpo == null) return null;
		
		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(companyCd, kyaMyTenpo);
		
		return officeDto != null ? officeDto.getOfName() : null;
	}

}
