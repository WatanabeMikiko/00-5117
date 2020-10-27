/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約日時選択 ロジック
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.util.List;

import jp.co.groony.hm.dao.NewReservationFormDao;
import jp.co.groony.hm.dao.NewReservationFormOfficeDao;
import jp.co.groony.hm.dto.NewReservationFormDto;
import jp.co.groony.hm.dto.OfficeDto;


/**
 * 新規予約フォーム 店舗選択 ロジック
 *
 * @author ikemoto
 *
 */
public class Hmml01009Logic extends Hmml010Logic  {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 新規予約フォームDao
	 */
	public transient NewReservationFormDao newReservationFormDao;

	/**
	 * 新規予約フォームDao
	 */
	public transient NewReservationFormOfficeDao newReservationFormOfficeDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/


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

	/**
	 * フォームの登録店舗コードのリスト
	 *
	 * @param companyCd
	 * @param formNo
	 * @return
	 */
	public List<Integer> getOfficeCdList(Integer companyCd, Integer formNo) {
		return newReservationFormOfficeDao.selectOfficeCdListByFormNo(companyCd, formNo);
	}

	/**
	 * フォームの登録店舗
	 *
	 * @param companyCd
	 * @param formNo
	 * @return
	 */
	public List<OfficeDto> getOfficeDtoList(Integer companyCd, Integer formNo) {
		return newReservationFormOfficeDao.selectOfficeDtoListByFormNo(companyCd, formNo);
	}



}
