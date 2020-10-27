/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.util.GrDate;

/**
 * 診療詳細設定
 *
 * @author h.takahashi
 */
public class Hmma090L0Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * POS管理（会社単位）DAO
	 */
	public transient PosSystemManageCompanyDao posSystemManageCompanyDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 診療詳細使用有無取得
	 *
	 * @param companyCd 会社コード
	 * @return 診療詳細使用有無
	 */
	public Boolean getUseMedicalDetailKbn(Integer companyCd) {

		if (companyCd == null) return Boolean.FALSE;

		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(companyCd);

		if(posSystemManageCompanyDto == null) return Boolean.TRUE;

		return posSystemManageCompanyDto.isUseMedicalDetailKbn();
	}

	/**
	 * 診療詳細使用有無更新
	 *
	 * @param useMedicalDetailKbn 診療詳細使用有無
	 * @param hansokuUserDto           販促ユーザDTO
	 */
	public void update(Boolean useMedicalDetailKbn, HansokuUserDto hansokuUserDto) {

		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(hansokuUserDto.getCompanyCd());

		if (posSystemManageCompanyDto == null) {
			posSystemManageCompanyDto = new PosSystemManageCompanyDto();
			//会社コード
			posSystemManageCompanyDto.setCompanyCd(hansokuUserDto.getCompanyCd());
			//診療詳細使用有無更新（
			posSystemManageCompanyDto.setUseMedicalDetailKbn(useMedicalDetailKbn);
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
			posSystemManageCompanyDto.setUseMedicalDetailKbn(useMedicalDetailKbn);
			//更新ユーザ
			posSystemManageCompanyDto.setUpdUser(hansokuUserDto.getHaUserId());

			this.posSystemManageCompanyDao.update(posSystemManageCompanyDto);
		}
	}
}
