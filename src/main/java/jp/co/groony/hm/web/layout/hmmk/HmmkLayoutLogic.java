/**
 *
 */
package jp.co.groony.hm.web.layout.hmmk;

import jp.co.groony.hm.web.hmmk.HmmkLogic;

/**
 * Hmmkレイアウトロジッククラス
 * @author kakuta
 */
public class HmmkLayoutLogic extends HmmkLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 会員ページ予約受付フラグを取得する。
	 * LM有効の店舗が存在すれば、有効とする
	 *
	 * @param companyCd
	 * @return true：有効、false：無効
	 */
	public Boolean getkaiinPageReservationFlagByCompanyCd(Integer companyCd) {

		return this.reservationTextManagementDao.selectCountByKaiinPageReservationFlagByCompanyCd(companyCd) > 0 ? true : false;
	}
}
