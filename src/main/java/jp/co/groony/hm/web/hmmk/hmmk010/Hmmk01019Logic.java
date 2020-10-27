/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuLoginDao;
import jp.co.groony.hm.dto.KokyakuLoginDto;


/**
 * ご予約 予約完了 ロジッククラス
 *
 * @author kakuta
 *
 */
public class Hmmk01019Logic extends Hmmk010Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 顧客マスタDao
	 */
	public KokyakuLoginDao kokyakuLoginDao;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 予約メール事前通知日数（アイテム名）取得
	 * @param kokyakuCd
	 * @return
	 */
	public String getKyaReservationMailDaysDisp(Integer kokyakuCd){
		KokyakuLoginDto kyaDto = this.kokyakuLoginDao.selectByKokyakuCd(kokyakuCd);
		return this.hmCommonLogic.getItemName(HmConst.HCD_KYA_RESERVATION_MAIL_DAYS,kyaDto.getKyaReservationMaildays().toString());
	}
}
