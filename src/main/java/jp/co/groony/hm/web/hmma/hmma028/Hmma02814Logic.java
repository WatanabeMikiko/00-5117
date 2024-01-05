/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.ProcessRoundDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dao.TreatmentTimeCourseTicketProcessDao;
import jp.co.groony.hm.dao.TreatmentTimeSalesCourseTicketDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.ProcessRoundDto;
import jp.co.groony.hm.dto.ReservationCourseTicketProcessChargeDto;
import jp.co.groony.hm.dto.ReservationSpecificEquipmentDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.hm.dto.TreatmentTimeCourseTicketProcessDto;
import jp.co.groony.hm.dto.TreatmentTimeSalesCourseTicketDto;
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

	/**
	 * 商品明細Dao
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 工程回目DAO
	 */
	public ProcessRoundDao processRoundDao;

	/**
	 * 測定施術時間DAO
	 */
	public TreatmentTimeSalesCourseTicketDao treatmentTimeSalesCourseTicketDao;

	/**
	 * 商品工程測定施術時間DAO
	 */
	public TreatmentTimeCourseTicketProcessDao treatmentTimeCourseTicketProcessDao;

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

	/**
	 * 商品詳細の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @return
	 */
	public GoodsDetailsDto getGoodsDetailsDto(Integer companyCd, Integer officeCd, String goodsId) {

		return goodsDetailsDao.selectByGoodsId(companyCd, officeCd, goodsId);
	}

	/**
	 * 商品コードから商品工程担当者を含めた予約詳細を返す 特定機材も追加
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param roundNo
	 * @return
	 */
	public List<ProcessRoundDto> courseTicketProcessRound(Integer companyCd, Integer officeCd, String goodsId, Integer roundNo) {

		// コースチケット商品工程
		return this.processRoundDao.selectByGoodsId(companyCd, officeCd, goodsId, roundNo);

	}

	/**
	 * 測定施術時間を取得
	 * 
	 * @param sctdDto
	 * @return
	 */
	public TreatmentTimeSalesCourseTicketDto getTreatmentTimeSalesCourseTicket(SalesCourseTicketsDetailsDto sctdDto) {
		return treatmentTimeSalesCourseTicketDao.selectById(sctdDto.getCompanyCd(), sctdDto.getReserveOfficeCd(),
				sctdDto.getReserveTermId(), sctdDto.getReservationCd(), sctdDto.getSalesCourseTicketsNo(),
				sctdDto.getSalesRoundNo());
	}

	/**
	 * コースチケット商品工程測定施術時間を取得
	 */
	public TreatmentTimeCourseTicketProcessDto getTreatmentTimeCourseTicketProcess(
			ReservationCourseTicketProcessChargeDto rctpcDto) {
		return treatmentTimeCourseTicketProcessDao.selectById(rctpcDto.getCompanyCd(), rctpcDto.getOfficeCd(),
				rctpcDto.getTermId(), rctpcDto.getReservationCd(),
				rctpcDto.getReservationCourseTicketProcessChargeNo());
	}

	/**
	 * コースチケット商品工程施術担当者(予約時)リスト取得
	 * 
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @return
	 */
	public List<ReservationCourseTicketProcessChargeDto> getReservationCourseTicketProcessChargeList(Integer companyCd,
			Integer officeCd, String goodsId, Integer roundNo) {
		List<ReservationCourseTicketProcessChargeDto> rctpcList = new ArrayList<ReservationCourseTicketProcessChargeDto>();
		rctpcList = reservationCourseTicketProcessChargeDao.selectCourseTicketProcessRound(companyCd, officeCd, goodsId,
				roundNo);

		return rctpcList;
	}

	/**
	 * 予約詳細により商品工程担当者を取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param reservationDetailsCd
	 * @return
	 */
	public List<ReservationCourseTicketProcessChargeDto> selectCourseTicketProcessCharge(Integer companyCd,
			Integer officeCd, String termId, Long reservationCd, Integer salesCourseTicketsNo, Integer salesRoundNo) {
		return this.reservationCourseTicketProcessChargeDao
				.selectReservationCourseTicketProcessChargeByReservationCourseTicket(companyCd, officeCd, termId,
						reservationCd, salesCourseTicketsNo, salesRoundNo);
	}

}
