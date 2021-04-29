package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.util.GrDate;

/**
 *
 *
 */
public class Hmma090N1Logic extends Hmma090Logic {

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
	 * コースチケット有効期限取扱設定フラググ取得
	 *
	 * @param companyCd 会社コード
	 * @return コースチケット有効期限取扱設定フラグ
	 */
	public Boolean getCardReconciliationFlag(Integer companyCd) {

		if (companyCd == null) return false;

		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(companyCd);

		if(posSystemManageCompanyDto == null) return false;
		boolean courseTicketsTreatExpirationFlg = posSystemManageCompanyDto.isCourseTicketsTreatExpirationFlg();

		return courseTicketsTreatExpirationFlg;
	}

	/**
	 * コースチケット有効期限処理設定フラグ更新
	 *
	 * @param rsvCourseTicketsTreatExpirationFlg 予約コースチケット有効期限処理設定フラグ
	 * @param hansokuUserDto           販促ユーザDTO
	 */
	public void update(boolean courseTicketsTreatExpirationFlg, HansokuUserDto hansokuUserDto) {

		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(hansokuUserDto.getCompanyCd());

		if (posSystemManageCompanyDto == null) {
			posSystemManageCompanyDto = new PosSystemManageCompanyDto();
			//会社コード
			posSystemManageCompanyDto.setCompanyCd(hansokuUserDto.getCompanyCd());
			//コースチケット有効期限取扱設定
			posSystemManageCompanyDto.setCourseTicketsTreatExpirationFlg(courseTicketsTreatExpirationFlg);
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
			//コースチケット有効期限取扱設定
			posSystemManageCompanyDto.setCourseTicketsTreatExpirationFlg(courseTicketsTreatExpirationFlg);
			//更新ユーザ
			posSystemManageCompanyDto.setUpdUser(hansokuUserDto.getHaUserId());

			this.posSystemManageCompanyDao.update(posSystemManageCompanyDto);
		}
	}

}