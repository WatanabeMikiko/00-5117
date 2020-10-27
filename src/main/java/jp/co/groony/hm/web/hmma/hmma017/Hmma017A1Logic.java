/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma017;

import java.util.List;

import jp.co.groony.hm.dao.HirePurchaseDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.HirePurchaseDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;

/**
 * 未払い商品一覧 ロジック
 *
 * @author t.minamikawa
 */
public class Hmma017A1Logic extends Hmma017Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * DAO
	 */
	public HirePurchaseDao hirePurchaseDao;
	/**
	 * 顧客DAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * POS管理（会社単位）DAO
	 */
	public PosSystemManageCompanyDao posSystemManageCompanyDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 顧客情報を取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public KokyakuDto getKyaNameByKyaNo(Integer companyCd, String kaiinNo){

		KokyakuDto ret = null;
		ret = this.kokyakuDao.selectByCoKyaNo(companyCd, kaiinNo);
		return ret;
	}

	/**
	 * 売掛金残高合計を取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public Integer getTotalAccountsReceivableBalanceByKyaNo(Integer companyCd, String kaiinNo){
		int ret = 0;
		ret = this.hirePurchaseDao.getTotalAccountsReceivableBalanceByKyaNo(companyCd, kaiinNo);
		return ret;
	}

	/**
	 * クレジットカード消込使用状態取得
	 * @param companyCd  会社コード
	 * @return
	 */
	public boolean getCardReconciliationUse(Integer companyCd) {
		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(companyCd);
		if (posSystemManageCompanyDto != null && posSystemManageCompanyDto.getCardReconciliationFlag() != null) {
			return posSystemManageCompanyDto.getCardReconciliationFlag();
		} else {
			return false;
		}
	}

	/**
	 * 会員の売掛一覧を取得する
	 * @param companyCd
	 * @param kaiinNo
	 * @param dispFrom
	 * @param dispCnt
	 * @return
	 */
	public List<HirePurchaseDto> selectListReceivable(Integer companyCd, String kaiinNo, Integer officeCd, int dispFrom, int dispCnt, boolean zandakaZeroFlg, String haUserId, boolean isLimitedDisplayKokyaku1) {

		int from = 0;
		int limit = 0;

		if(dispFrom > 0) {
			from = (dispFrom-1);
			limit = (dispCnt-dispFrom+1);
		}

		List<HirePurchaseDto> lstHirePurchaseDto = this.hirePurchaseDao.selectAcountsReceivableKokyakuListByKaiinNo(companyCd, kaiinNo, officeCd, from, limit, zandakaZeroFlg, haUserId, isLimitedDisplayKokyaku1);
		return lstHirePurchaseDto;
	}

}
