/**
 *
 */
package jp.co.groony.hm.web.hmml.hmml010;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KokyakuLoginDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.GenerationLogic;

/**
 * @author abe
 *
 */
public class Hmml01070Logic extends Hmml010Logic {

	/**
	 * 顧客ログイン情報 Dao
	 */
	public KokyakuLoginDao kokyakuLoginDao;

	/**
	 * 汎用マスタテーブルDAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 年代ロジック
	 */
	public GenerationLogic generationLogic;

	/**
	 * オフィスDAO
	 */
	public OfficeDao officeDao;

	/**
	 * 顧客ログイン情報（顧客マスタ)
	 * @param 顧客コード
	 * @return 顧客ログイン情報 Dto
	 */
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
	 * 予約メール事前通知日数の文字列取得
	 *
	 * @param kyaReservationMaildays 予約メール事前通知日数
	 * @return 表示用予約メール事前通知
	 */
	public String getKyaReservationMailDaysDsp(Integer kyaReservationMaildays) {

		if (kyaReservationMaildays == null) return null;

		return this.hmCommonLogic.getItemName(HmConst.HCD_KYA_RESERVATION_MAIL_DAYS, String.valueOf(kyaReservationMaildays));
	}

	/**
	 * マイ店舗の店舗名文字列取得
	 *
	 * @param companyCd
	 * @param kyaMyTenpo
	 * @return
	 */
	public String getKyaMyTenpoDsp(Integer companyCd, Integer kyaMyTenpo) {

		if (companyCd == null || kyaMyTenpo == null) return null;

		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(companyCd, kyaMyTenpo);

		return officeDto != null ? officeDto.getOfName() : null;
	}

	/**
	 * 年代コードの表示用年代文字列取得
	 *
	 * @param 年代コード
	 * @return 年代文字列
	 */
	public String getKyaNendaiDsp(Integer companyCd, String kyaNendaiCd) {

		if (kyaNendaiCd == null) return null;

		return this.generationLogic.getGenerationName(companyCd, kyaNendaiCd);
	}

}
