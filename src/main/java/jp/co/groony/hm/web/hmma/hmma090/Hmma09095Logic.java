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
public class Hmma09095Logic extends Hmma090Logic {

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
	 * 社販フラグ取得
	 *
	 * @param companyCd 会社コード
	 * @return 社販フラグ
	 */
	public Boolean getCompanySalesFlag(Integer companyCd) {

		if (companyCd == null) return Boolean.FALSE;

		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(companyCd);

		if(posSystemManageCompanyDto == null || posSystemManageCompanyDto.getCompanySalesFlag() == null) return Boolean.FALSE;

		return posSystemManageCompanyDto.getCompanySalesFlag();
	}

	/**
	 * 社販フラグ更新
	 *
	 * @param companySalesFlag 会員ページ予約受付フラグ
	 * @param hansokuUserDto           販促ユーザDTO
	 */
	public void update(Boolean companySalesFlag, HansokuUserDto hansokuUserDto) {

		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(hansokuUserDto.getCompanyCd());

		if (posSystemManageCompanyDto == null) {
			posSystemManageCompanyDto = new PosSystemManageCompanyDto();
			//会社コード
			posSystemManageCompanyDto.setCompanyCd(hansokuUserDto.getCompanyCd());
			//社販フラグ（
			posSystemManageCompanyDto.setCompanySalesFlag(companySalesFlag);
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
			posSystemManageCompanyDto.setCompanySalesFlag(companySalesFlag);
			//更新ユーザ
			posSystemManageCompanyDto.setUpdUser(hansokuUserDto.getHaUserId());

			this.posSystemManageCompanyDao.update(posSystemManageCompanyDto);
		}
	}
}
