/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dao.SalesMonthlyMembershipFeePaymentDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeTicketsDao;
import jp.co.groony.hm.dto.ReservationSpecificEquipmentDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.util.GrDate;




/**
 * 予約管理-月会費選択 ロジック
 * @author Sumukha
 *
 */
public class Hmma02822Logic extends Hmma028Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

/**
 * 販売済み月会費Dao
 */
public SalesMonthlyMembershipFeePaymentDao salesMonthlyMembershipFeePaymentDao;

/**
 * 販売済み月会費Dao
 */
public SalesMonthlyMembershipFeeTicketsDao salesMonthlyMembershipFeeTicketsDao;

	/**
	 * 顧客が所有する月会費の取得
	 *
	 * @param companyCd
	 * @param kokyakuCd
	 * @param reservationDate
	 * @return
	 */
	public List<SalesMonthlyMembershipFeePaymentDto> getSalesMonthlyMembershipFeePaymentDtoListByKokyakuCd(Integer companyCd, Integer kokyakuCd, Timestamp reservationDate) {

		return salesMonthlyMembershipFeePaymentDao.selectByKokyakuCd(companyCd, kokyakuCd, GrDate.timestampToStr(reservationDate, "yyyyMMdd"));
	}

	/**
	 * 商品コードをキーに特定機材を取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param roundNo
	 * @param rseStartTime
	 * @param rseEndTime
	 * @return
	 */
	public List<ReservationSpecificEquipmentDto> getGoodsSpecific(Integer companyCd, Integer officeCd, String goodsId, Integer mmfgdRoundNo, Timestamp rseStartTime, Timestamp rseEndTime) {

		return this.reservationSpecificEquipmentDao.selectmmGoodsSpecificByGoodsId(companyCd, officeCd, goodsId, mmfgdRoundNo, rseStartTime, rseEndTime);

	}
	
	/**
	 * 月会費明細の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param SmmfgNo
	 * @param SmmfpNo
	 * @param registrKbn
	 * @param reservationDate
	 * @return
	 */
	public List<SalesMonthlyMembershipFeeTicketsDto> getSalesMonthlyMembershipFeeTicketsDtoList(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo, Integer smmfpNo, String registrKbn, Timestamp reservationDate) {

		return salesMonthlyMembershipFeeTicketsDao.selectBySalesMonthlyMembershipFeeTicketsSmmfpNo(companyCd, officeCd, termId, smmfgNo, smmfpNo, GrDate.getSysDateTimeStr("yyyyMM"), registrKbn, GrDate.timestampToStr(reservationDate, "yyyyMMdd"));
	}


}
