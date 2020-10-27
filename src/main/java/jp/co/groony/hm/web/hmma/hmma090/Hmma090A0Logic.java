/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.util.GrDate;

/**
 * カード消込設定 ロジック
 *
 * @author kakuta
 */
public class Hmma090A0Logic extends Hmma090Logic {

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
	 * 会員ページ予約受付フラグ取得
	 *
	 * @param companyCd 会社コード
	 * @return 会員ページ予約受付フラグ
	 */
	public Boolean getCardReconciliationFlag(Integer companyCd) {

		if (companyCd == null) return Boolean.FALSE;

		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(companyCd);

		if(posSystemManageCompanyDto == null || posSystemManageCompanyDto.getCardReconciliationFlag() == null) return Boolean.FALSE;
		Boolean b = posSystemManageCompanyDto.getCardReconciliationFlag();

		return b;
	}

	/**
	 * 会員ページ予約受付フラグ更新
	 *
	 * @param kaiinPageReservationFlag 会員ページ予約受付フラグ
	 * @param hansokuUserDto           販促ユーザDTO
	 */
	public void update(Boolean cardReconciliationFlag, HansokuUserDto hansokuUserDto) {

		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(hansokuUserDto.getCompanyCd());

		if (posSystemManageCompanyDto == null) {
			posSystemManageCompanyDto = new PosSystemManageCompanyDto();
			//会社コード
			posSystemManageCompanyDto.setCompanyCd(hansokuUserDto.getCompanyCd());
			//クレジットカード消込利用有無
			posSystemManageCompanyDto.setCardReconciliationFlag(cardReconciliationFlag);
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
			//会員ページ予約受付フラグ（
			posSystemManageCompanyDto.setCardReconciliationFlag(cardReconciliationFlag);
			//更新ユーザ
			posSystemManageCompanyDto.setUpdUser(hansokuUserDto.getHaUserId());

			this.posSystemManageCompanyDao.update(posSystemManageCompanyDto);
		}
	}
}
