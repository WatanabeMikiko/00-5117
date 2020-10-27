/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.util.GrDate;

/**
 * 社販設定
 *
 * @author ikemoto
 */
public class Hmma09096Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 顧客DAO
	 */
	public transient PosSystemManageCompanyDao posSystemManageCompanyDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * POS管理（会社単位）取得
	 *
	 * @param companyCd 会社コード
	 * @return POS管理（会社単位）
	 */
	public PosSystemManageCompanyDto getPosSystemManageCompanyDto(Integer companyCd) {

		if (companyCd == null) return null;

		return this.posSystemManageCompanyDao.selectById(companyCd);

	}

	/**
	 * チケットID入力フラグ更新
	 *
	 * @param courseTicketsIdInputFlg コースチケットID入力有無
	 * @param chargeTicketsIdInputFlg コースチケットID入力有無
	 * @param hansokuUserDto           販促ユーザDTO
	 */
	public void update(Boolean courseTicketsIdInputFlg, Boolean chargeTicketsIdInputFlg, HansokuUserDto hansokuUserDto) {

		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(hansokuUserDto.getCompanyCd());

		if (posSystemManageCompanyDto == null) {
			posSystemManageCompanyDto = new PosSystemManageCompanyDto();
			//会社コード
			posSystemManageCompanyDto.setCompanyCd(hansokuUserDto.getCompanyCd());
			//コースチケットID入力有無
			posSystemManageCompanyDto.setCourseTicketsIdInputFlg(courseTicketsIdInputFlg);
			//チャージチケットID入力有無
			posSystemManageCompanyDto.setChargeTicketsIdInputFlg(chargeTicketsIdInputFlg);
			//登録ユーザ
			posSystemManageCompanyDto.setRegUser(hansokuUserDto.getHaUserId());
			//登録日付
			posSystemManageCompanyDto.setRegDate(GrDate.getSysTimestamp());
			//更新ユーザ
			posSystemManageCompanyDto.setUpdUser(hansokuUserDto.getHaUserId());
			//更新日付
			posSystemManageCompanyDto.setTimestamp(GrDate.getSysTimestamp());

			this.posSystemManageCompanyDao.insert(posSystemManageCompanyDto);
		} else {
			//コースチケットID入力有無
			posSystemManageCompanyDto.setCourseTicketsIdInputFlg(courseTicketsIdInputFlg);
			//チャージチケットID入力有無
			posSystemManageCompanyDto.setChargeTicketsIdInputFlg(chargeTicketsIdInputFlg);
			//更新ユーザ
			posSystemManageCompanyDto.setUpdUser(hansokuUserDto.getHaUserId());

			this.posSystemManageCompanyDao.update(posSystemManageCompanyDto);
		}
	}
}
