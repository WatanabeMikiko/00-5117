/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dto.ReservationSpecificEquipmentDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.util.GrDate;




/**
 * 予約管理-コースチケット選択 ロジック
 * @author ikemoto
 *
 */
public class Hmma02814Logic extends Hmma028Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 販売済みコースチケットDao
	 */
	public SalesCourseTicketsDao salesCourseTicketsDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 顧客が所有するコースチケットの取得
	 *
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public List<SalesCourseTicketsDto> getSalesCourseTicketsDtoListByKaiinNo(Integer companyCd, String kaiinNo) {

		return salesCourseTicketsDao.selectByKaiinNo(companyCd, kaiinNo);
	}

	/**
	 * コースチケット明細の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesCourseTicketsNo
	 * @return
	 */
	public List<SalesCourseTicketsDetailsDto> getSalesCourseTicketsDetailsDtoList(Integer companyCd, Integer officeCd, String termId, Integer salesCourseTicketsNo) {

		return salesCourseTicketsDetailsDao.selectBySalesCourseTicketsNo(companyCd, officeCd, termId, salesCourseTicketsNo, GrDate.getSysDateTimeStr("yyyyMM"));
	}

	/**
	 * チケットIDによるコースチケットの取得
	 *
	 * @param companyCd
	 * @param ticketsNoRemarks
	 * @return
	 */
	public List<SalesCourseTicketsDto> getSalesCourseTicketsDtoListByTicketsNoRemarks(Integer companyCd, String ticketsNoRemarks, String haUserId, boolean isLimitedDisplayKokyaku1) {

		return salesCourseTicketsDao.selectByTicketsNoRemarks(companyCd, ticketsNoRemarks, haUserId, isLimitedDisplayKokyaku1);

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
	public List<ReservationSpecificEquipmentDto> getGoodsSpecific(Integer companyCd, Integer officeCd, String goodsId, Integer roundNo, Timestamp rseStartTime, Timestamp rseEndTime) {

		return this.reservationSpecificEquipmentDao.selectGoodsSpecificByGoodsId(companyCd, officeCd, goodsId, roundNo, 0, rseStartTime, rseEndTime);

	}


}
