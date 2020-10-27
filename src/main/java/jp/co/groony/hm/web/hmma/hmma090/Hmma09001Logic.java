/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.util.GrDate;

/**
 * 施術担当者の指名設定
 *
 * @author ikemoto
 */
public class Hmma09001Logic extends Hmma090Logic {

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
	 * 施術担当者の指名設定取得
	 *
	 * @param companyCd 会社コード
	 * @return 施術担当者の指名設定
	 */
	public boolean getReservationNominateFlg(Integer companyCd) {

		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(companyCd);

		if(posSystemManageCompanyDto == null || posSystemManageCompanyDto.isReservationNominateFlg() == null) return true;

		return posSystemManageCompanyDto.isReservationNominateFlg();
	}

	/**
	 * 施術担当者の指名設定更新
	 *
	 * @param reservationNominateFlg 施術担当者の指名設定
	 * @param hansokuUserDto           販促ユーザDTO
	 */
	public void update(Boolean reservationNominateFlg, HansokuUserDto hansokuUserDto) {

		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(hansokuUserDto.getCompanyCd());

		if (posSystemManageCompanyDto == null) {
			posSystemManageCompanyDto = new PosSystemManageCompanyDto();
			//会社コード
			posSystemManageCompanyDto.setCompanyCd(hansokuUserDto.getCompanyCd());
			//施術担当者の指名設定
			posSystemManageCompanyDto.setReservationNominateFlg(reservationNominateFlg);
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
			//施術担当者の指名設定
			posSystemManageCompanyDto.setReservationNominateFlg(reservationNominateFlg);
			//更新ユーザ
			posSystemManageCompanyDto.setUpdUser(hansokuUserDto.getHaUserId());

			this.posSystemManageCompanyDao.update(posSystemManageCompanyDto);
		}
	}
}
