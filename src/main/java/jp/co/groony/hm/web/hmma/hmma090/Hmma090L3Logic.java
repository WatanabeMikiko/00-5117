/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.util.GrDate;

/**
 * 保険対象商品割引設定
 *
 * @author h.takahashi
 */
public class Hmma090L3Logic extends Hmma090Logic {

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
	 * 保険対象商品割引設定取得
	 *
	 * @param companyCd 会社コード
	 * @return 保険対象商品割引設定
	 */
	public Boolean getInsuranceDiscountFlg(Integer companyCd) {

		if (companyCd == null) return Boolean.FALSE;

		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(companyCd);

		if(posSystemManageCompanyDto == null) return Boolean.FALSE;

		return posSystemManageCompanyDto.isInsuranceDiscountFlg();
	}

	/**
	 * 診療詳細使用有無更新
	 *
	 * @param insuranceDiscountFlg 保険対象商品割引設定
	 * @param hansokuUserDto           販促ユーザDTO
	 */
	public void update(Boolean insuranceDiscountFlg, HansokuUserDto hansokuUserDto) {

		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(hansokuUserDto.getCompanyCd());

		if (posSystemManageCompanyDto == null) {
			posSystemManageCompanyDto = new PosSystemManageCompanyDto();
			//会社コード
			posSystemManageCompanyDto.setCompanyCd(hansokuUserDto.getCompanyCd());
			//保険対象商品割引設定更新（
			posSystemManageCompanyDto.setInsuranceDiscountFlg(insuranceDiscountFlg);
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
			//保険対象商品割引設定更新（
			posSystemManageCompanyDto.setInsuranceDiscountFlg(insuranceDiscountFlg);
			//更新ユーザ
			posSystemManageCompanyDto.setUpdUser(hansokuUserDto.getHaUserId());

			this.posSystemManageCompanyDao.update(posSystemManageCompanyDto);
		}
	}
}
