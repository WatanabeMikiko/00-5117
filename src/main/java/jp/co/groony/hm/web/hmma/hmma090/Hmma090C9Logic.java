/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.util.GrDate;

/**
 * 割引計算順序設定 ロジック
 *
 * @author kakuta
 */
public class Hmma090C9Logic extends Hmma090Logic {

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
	 * 割引計算順序区分取得
	 *
	 * @param companyCd 会社コード
	 * @return 割引計算順序区分
	 */
	public boolean getDiscountCalcPriorityKbn(Integer companyCd) {

		if (companyCd == null) return false;

		PosSystemManageCompanyDto psmcDto = this.posSystemManageCompanyDao.selectById(companyCd);

		if(psmcDto == null) return false;

		return ConvDiscountCalcPriorityKbn(psmcDto.getDiscountCalcPriorityKbn());
	}

	/**
	 * 割引計算順序区分更新
	 *
	 * @param discountCalcPriorityKbn 割引計算順序区分
	 * @param hansokuUserDto           販促ユーザDTO
	 */
	public void update(boolean discountCalcPriorityKbn, HansokuUserDto hansokuUserDto) {

		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(hansokuUserDto.getCompanyCd());

		if (posSystemManageCompanyDto == null) {
			posSystemManageCompanyDto = new PosSystemManageCompanyDto();
			//会社コード
			posSystemManageCompanyDto.setCompanyCd(hansokuUserDto.getCompanyCd());
			//割引計算順序区分
			posSystemManageCompanyDto.setDiscountCalcPriorityKbn(ConvDiscountCalcPriorityKbn(discountCalcPriorityKbn));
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
			//割引計算順序区分
			posSystemManageCompanyDto.setDiscountCalcPriorityKbn(ConvDiscountCalcPriorityKbn(discountCalcPriorityKbn));
			//更新ユーザ
			posSystemManageCompanyDto.setUpdUser(hansokuUserDto.getHaUserId());

			this.posSystemManageCompanyDao.update(posSystemManageCompanyDto);
		}
	}

	/**
	 * 割引計算順序区分変換(区分値→boolean)
	 *
	 * @param discountCalcPriorityKbn 割引計算順序区分(区分値)
	 * @return 割引計算順序区分(true/false)
	 */
	private boolean ConvDiscountCalcPriorityKbn(Integer discountCalcPriorityKbn){

		boolean rtn = true;

		if (discountCalcPriorityKbn.equals(HmConst.DISCOUNT_CALC_PRIORITY_PRICE)) {
			// 割引額を適用後に割引率を適用
			rtn = true;
		} else if (discountCalcPriorityKbn.equals(HmConst.DISCOUNT_CALC_PRIORITY_PERCENT)) {
			// 割引率を適用後に割引額を適用
			rtn = false;
		}

		return rtn;
	}

	/**
	 * 割引計算順序区分変換(boolean→区分値)
	 *
	 * @param discountCalcPriorityKbn 割引計算順序区分(true/false)
	 * @return 割引計算順序区分(区分値)
	 */
	private Integer ConvDiscountCalcPriorityKbn(boolean discountCalcPriorityKbn){

		Integer rtn = HmConst.DISCOUNT_CALC_PRIORITY_PRICE;

		if (discountCalcPriorityKbn) {
			// 割引額を適用後に割引率を適用
			rtn = HmConst.DISCOUNT_CALC_PRIORITY_PRICE;
		} else {
			// 割引率を適用後に割引額を適用
			rtn = HmConst.DISCOUNT_CALC_PRIORITY_PERCENT;
		}

		return rtn;
	}

}
