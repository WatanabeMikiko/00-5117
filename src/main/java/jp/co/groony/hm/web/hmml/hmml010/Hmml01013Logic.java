/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約日時選択 ロジック
 */
package jp.co.groony.hm.web.hmml.hmml010;

import jp.co.groony.hm.dao.NewReservationFormDao;
import jp.co.groony.hm.dto.NewReservationFormDto;
import jp.co.groony.hm.dto.OfficeDto;


/**
 * 新規予約フォーム 登録完了
 *
 * @author ikemoto
 *
 */
public class Hmml01013Logic extends Hmml010Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 新規予約フォームDao
	 */
	public transient NewReservationFormDao newReservationFormDao;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 店舗
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public OfficeDto getOfficeDto(Integer companyCd, Integer officeCd) {
		return this.officeDao.selectByCompanyCdOfficeCd2(companyCd, officeCd);
	}


	/**
	 * 新規予約フォーム
	 *
	 * @param companyCd
	 * @param formNo
	 * @return
	 */
	public NewReservationFormDto getNewReservationFormDto(Integer companyCd, Integer formNo) {
		return this.newReservationFormDao.selectById(companyCd, formNo);
	}

}
