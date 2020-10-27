/**
 * 売上管理
 * 集計帳票 ロジック
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.util.List;

import jp.co.groony.hm.dao.CrListByDayDao;
import jp.co.groony.hm.dto.CrListByDayDto;

/**
 * 売上管理－クレジットカード消込－日付別一覧 ロジック
 *
 * @author kakuta
 *
 */
public class Hmma021E2Logic extends Hmma021Logic {

	/**
	 * 消込DAO
	 */
	public CrListByDayDao crListByDayDao;


	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 処理日ごとの消込リスト取得
	 */
	public List<CrListByDayDto> getCrDtoListByDay( Integer companyCd ){

		int b=0;

		//リスト取得
		return this.crListByDayDao.selectCrListByCompanyId( companyCd );
	}


	/**
	 * 消込件数取得
	 * @param companyCd
	 * @return
	 */
	public int getCrListCnt( Integer companyCd ){

		int num = 0;
		num = this.crListByDayDao.selectByCompanyCdCnt(companyCd);
		return num;
	}

	/**
	 * 消込件数取得
	 * @param companyCd
	 * @return
	 */
	public int getClkDate(){

		int num = 0;
//		num = this.crListByDayDao.selectByCompanyCdCnt(companyCd);
		return num;
	}
	/**
	 * 日付指定で支払い合計を取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
//	public Integer getSumPaidAmount( Integer companyCd, String date ) {
//		return this.cardReconciliationDao.getSumPaidAmount( companyCd, date );
//	}
	/**
	 * 日付指定で入金額合計を取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
//	public Integer getSumDepositAmount( Integer companyCd, String date ) {
//		return this.cardReconciliationDao.getSumDepositAmount( companyCd, date );
//	}


}

