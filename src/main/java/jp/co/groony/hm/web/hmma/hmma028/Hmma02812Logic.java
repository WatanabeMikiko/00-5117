/**
 * 予約管理
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ConsumptionTaxRateDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.ProcessDetailsDao;
import jp.co.groony.hm.dao.ProcessRoundDao;
import jp.co.groony.hm.dao.ReservationGoodsProcessChargeDao;
import jp.co.groony.hm.dao.SalesTaxKbnDao;
import jp.co.groony.hm.dao.TreatmentTimeDao;
import jp.co.groony.hm.dao.TreatmentTimeGoodsProcessDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.ProcessDetailsDto;
import jp.co.groony.hm.dto.ProcessRoundDto;
import jp.co.groony.hm.dto.ReservationCourseTicketProcessChargeDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationGoodsProcessChargeDto;
import jp.co.groony.hm.dto.ReservationSpecificEquipmentDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.dto.TreatmentTimeCourseTicketProcessDto;
import jp.co.groony.hm.dto.TreatmentTimeDto;
import jp.co.groony.hm.dto.TreatmentTimeGoodsProcessDto;
import jp.co.groony.hm.dto.TreatmentTimeSalesCourseTicketDto;
import jp.co.groony.util.GrCalc;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 予約管理ダイアログ ご予約 サービス 選択した商品表示フレーム ロジック
 * @author abe
 *
 */
public class Hmma02812Logic extends Hmma028Logic {


	/**
	 * 商品Dao
	 */
	public GoodsDao goodsDao;

	/**
	 * 商品明細Dao
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 工程詳細DAO
	 */
	public ProcessDetailsDao processDetailsDao;

	/**
	 * 工程回目DAO
	 */
	public ProcessRoundDao processRoundDao;

	/**
	 * 商品工程施術担当者（予約時）DAO
	 */
	public ReservationGoodsProcessChargeDao reservationGoodsProcessChargeDao;

	/**
	 * 消費税率DAO
	 */
	public ConsumptionTaxRateDao consumptionTaxRateDao;

	/**
	 * 売上税区分テーブルDAO
	 */
	public SalesTaxKbnDao salesTaxKbnDao;



	/**
	 * 測定施術時間DAO
	 */
	public TreatmentTimeDao treatmentTimeDao;

	/**
	 * 商品工程測定施術時間DAO
	 */
	public TreatmentTimeGoodsProcessDao treatmentTimeGoodsProcessDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 予約詳細取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return 予約詳細 Dto リスト
	 */
	public List<ReservationDetailsDto> selectReservationDetails(Integer companyCd, Integer officeCd, String termId, Long reservationCd){
		return this.reservationDetailsDao.selectGoodsByReservation(companyCd, officeCd, termId, reservationCd, true);
	}

	/**
	 * 仮予約詳細取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return 予約詳細 Dto リスト
	 */
	public List<ReservationDetailsDto> selectTentativeReservationDetails(Integer companyCd, Integer officeCd, String termId, Long reservationCd){
		return this.reservationDetailsDao.selectGoodsByTentativeReservation(companyCd, officeCd, termId, reservationCd, true);
	}

	/**
	 * 予約したコースチケットの取得
	 *
	 * @param companyCd
	 * @param reserveOfficeCd
	 * @param reserveTermId
	 * @param reservationCd
	 * @return
	 */
	public List<SalesCourseTicketsDetailsDto> getReservatedSalesCourseTicketsDetails(Integer companyCd, Integer reserveOfficeCd, String reserveTermId, Long reservationCd) {
		return salesCourseTicketsDetailsDao.selectByreservationCd(companyCd, reserveOfficeCd, reserveTermId, reservationCd);
	}
	
	/**
	 * 予約した月会費の取得
	 *
	 * @param companyCd
	 * @param reserveOfficeCd
	 * @param reserveTermId
	 * @param reservationCd
	 * @return
	 */
	public List<SalesMonthlyMembershipFeeTicketsDto> getReservatedSalesMonthlyMembershipFeeGoodsDetails(Integer companyCd, Integer reserveOfficeCd, String reserveTermId, Long reservationCd) {
		return salesMonthlyMembershipFeeTicketsDao.selectByreservationCd(companyCd, reserveOfficeCd, reserveTermId, reservationCd);
	}

	/**
	 * 商品コードから商品工程担当者を含めた予約詳細を返す
	 * 特定機材も追加
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param tantouId
	 * @param tantouName
	 * @param reservationStartTime
	 * @param reservationEndTime
	 * @return
	 */
	public ReservationDetailsDto goodsToReservationDetail(Integer companyCd, Integer officeCd, String goodsId, String tantouId, String tantouName,
			Timestamp reservationStartTime, Timestamp reservationEndTime){

		List<ProcessDetailsDto> processDetailsDtoList = null;
		ReservationDetailsDto reservationDetailsDto = null;
		GoodsDetailsDto goodsDetailsDto = null;
		ReservationGoodsProcessChargeDto reservationGoodsProcessChargeDto = null;
		reservationDetailsDto = new ReservationDetailsDto();
		//商品情報
		goodsDetailsDto = goodsDetailsDao.selectByGoodsId(companyCd, officeCd, goodsId);
		reservationDetailsDto.setGoodsId(goodsId);
		reservationDetailsDto.setGoodsName(goodsDetailsDto.getGdsGoodsName());
		reservationDetailsDto.setGoodsGroup(goodsDetailsDto.getGdsGoodsGroup());
		if (goodsDetailsDto.getWorkingHours() != null) {
			reservationDetailsDto.setWorkingHours(goodsDetailsDto.getWorkingHours());
		} else {
			reservationDetailsDto.setWorkingHours(goodsDetailsDto.getGroupWorkingHours());
		}

    	//予約時商品金額(税込)
    	reservationDetailsDto.setReservationGoodsPrice(goodsDetailsDto.getGddGoodsPrice());
    	//価格入力フラグ（ture：価格を入力する。false：価格固定）
    	reservationDetailsDto.setReservationPriceInputFlg(goodsDetailsDto.isGddPriceInputFlg());

    	//商品担当者の初期値をメイン担当者
    	if (!GrStr.isBlank(tantouId)) {
        	reservationDetailsDto.setReservationGoodsTantouId(tantouId);
        	reservationDetailsDto.setReservationGoodsTantouName(tantouName);
    	}

    	//その他商品番号（会計時に同じ商品IDが追加されるため必要）
    	if (goodsDetailsDto.isGddPriceInputFlg()) {
    		reservationDetailsDto.setReservationOtherGoodsNo(1);
    	} else {
    		reservationDetailsDto.setReservationOtherGoodsNo(0);
    	}
		//商品工程
    	processDetailsDtoList = this.processDetailsDao.selectByGoodsId(companyCd, officeCd, goodsId);
    	for (ProcessDetailsDto processDetailsDto : processDetailsDtoList) {
    		reservationGoodsProcessChargeDto = setReservationGoodsProcessChargeDto(goodsId, processDetailsDto);
    		//商品工程測定施術時間
    		reservationGoodsProcessChargeDto.setTreatmentTimeGoodsProcessDto(new TreatmentTimeGoodsProcessDto());
    		processDetailsDto.setReservationGoodsProcessChargeDtoItems(new ArrayList<ReservationGoodsProcessChargeDto>());
    		processDetailsDto.getReservationGoodsProcessChargeDtoItems().add(reservationGoodsProcessChargeDto);

    	}
		reservationDetailsDto.setProcessDetailsDtoItems(processDetailsDtoList);

		// 消費税 設定がない場合は消費税率マスタの値を使用
		if(null == goodsDetailsDto.getGdsGoodsTaxCd()) {
			Float ctrRate = consumptionTaxRateDao.selectCtrRateByCompanyCdDate(companyCd, GrDate.getSysTimestamp());
			if(ctrRate != null) {
				goodsDetailsDto.setGddGoodsPriceTaxRate(ctrRate);
			} else {
				goodsDetailsDto.setGddGoodsPriceTaxRate(0f);
			}
		}

		// 売上税区分Tから税区分を取得する
		String taxKbn = salesTaxKbnDao.selectById(companyCd, officeCd, goodsDetailsDto.getGdsSalesKbn()).getTaxKbn();

		// 非課税の時は消費税率ゼロ
		if(HmConst.TAX_KBN_HIKAZEI.equals(taxKbn)) {
			goodsDetailsDto.setGddGoodsPriceTaxRate(0f);
		}
		// 税区分が税抜のとき売上時商品価格に消費税を加算
		if(HmConst.TAX_KBN_ZEINUKI.equals(taxKbn)
				&& 0 != goodsDetailsDto.getGddGoodsPriceTaxRate() && !goodsDetailsDto.isGddPriceInputFlg()) {
			reservationDetailsDto.setReservationGoodsPrice(GrCalc.calcTaxInPrice(reservationDetailsDto.getReservationGoodsPrice(),
					goodsDetailsDto.getGddGoodsPriceTaxRate()));

			// 商品工程の金額に消費税を加算
			Integer sumCharge = 0;
			Integer price = null;
			for(ProcessDetailsDto pdDto : reservationDetailsDto.getProcessDetailsDtoItems()) {
				for(ReservationGoodsProcessChargeDto rgpcDto : pdDto.getReservationGoodsProcessChargeDtoItems()) {
					if(null == rgpcDto.getRpcSaleProceeds() ||
							!HmConst.MONEY_DIVISION_PRICE.equals(rgpcDto.getRpcMasterMoneyDivisionKbn())) continue;
					price = GrCalc.calcTaxInPrice(rgpcDto.getRpcSaleProceeds(), goodsDetailsDto.getGddGoodsPriceTaxRate());
					rgpcDto.setRpcSaleProceeds(price);
					sumCharge += price;
				}
			}

			// 按分する
			if(0 != sumCharge) {
				Integer diff = reservationDetailsDto.getReservationGoodsPrice() - sumCharge;
				int pos = 0;
				while(diff != 0) {
					int plus = 1;
					if(diff < 0) plus = -1;
					ProcessDetailsDto pdDto = reservationDetailsDto.getProcessDetailsDtoItems().get(pos);
					ReservationGoodsProcessChargeDto rgpcDto = pdDto.getReservationGoodsProcessChargeDtoItems().get(0);
					rgpcDto.setRpcSaleProceeds(rgpcDto.getRpcSaleProceeds() + plus);
					diff -= plus;
					pos++;
					if(reservationDetailsDto.getProcessDetailsDtoItems().size() <= pos) pos = 0;
				}
			}
		}

		//数量(新規追加なので固定値1をセット)
		reservationDetailsDto.setReservationGoodsAmount(1);

		//サービスの施術時間合計を求める
		Calendar calEdTime = GrDate.cnvTimestampTime2Calendar(reservationStartTime, GrDate.timestampToTime(reservationStartTime));
		Calendar workingHours = GrDate.cnvTimestampTime2Calendar(reservationDetailsDto.getWorkingHours(),
				GrDate.timestampToTime(reservationDetailsDto.getWorkingHours()));
		//予約開始時間＋施術時間合計＝デフォルトの予約終了時間を求める
		calEdTime.add(Calendar.HOUR_OF_DAY, workingHours.get(Calendar.HOUR_OF_DAY));
		calEdTime.add(Calendar.MINUTE, workingHours.get(Calendar.MINUTE));
		calEdTime.add(Calendar.SECOND, workingHours.get(Calendar.SECOND));

    	//予約特定機材リスト
    	reservationDetailsDto.setReservationSpecificEquipmentDtoItems(
    			this.reservationSpecificEquipmentDao.selectGoodsSpecificByGoodsId(companyCd, officeCd, goodsId, 0, 0,
    			reservationStartTime, GrDate.calendarToTimestamp(calEdTime)));

    	//測定施術時間
    	reservationDetailsDto.setTreatmentTimeDto(new TreatmentTimeDto());

		return reservationDetailsDto;
	}

	/**
	 * 商品工程施術担当者(予約時)リスト取得
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @return
	 */
	public List<ReservationGoodsProcessChargeDto> getReservationGoodsProcessChargeList(Integer companyCd, Integer officeCd,
			String goodsId) {
		List<ReservationGoodsProcessChargeDto> rgpcList = new ArrayList<ReservationGoodsProcessChargeDto>();
		List<ProcessDetailsDto> pdList;
		ReservationGoodsProcessChargeDto rgpcDto;
		//商品工程
		pdList = this.processDetailsDao.selectByGoodsId(companyCd, officeCd, goodsId);
		for (ProcessDetailsDto processDetailsDto : pdList) {
			rgpcDto = setReservationGoodsProcessChargeDto(goodsId, processDetailsDto);
			rgpcList.add(rgpcDto);
		}
		return rgpcList;
	}

	/**
	 * 商品工程施術担当者(予約時)設定
	 * @author kakuta
	 *
	 * @param goodsId
	 * @param processDetailsDto
	 * @return
	 */
	public ReservationGoodsProcessChargeDto setReservationGoodsProcessChargeDto(String goodsId,
			ProcessDetailsDto processDetailsDto) {
		ReservationGoodsProcessChargeDto rgpcDto = new ReservationGoodsProcessChargeDto();
		rgpcDto.setCompanyCd(processDetailsDto.getCompanyCd());
		rgpcDto.setOfficeCd(processDetailsDto.getOfficeCd());
		rgpcDto.setGoodsId(goodsId);
		rgpcDto.setProcessId(processDetailsDto.getProcessId());
		rgpcDto.setRpcMasterDispOrder(processDetailsDto.getDispOrder());
		rgpcDto.setRpcSaleProceeds(processDetailsDto.getMoneyDivision());
		rgpcDto.setRpcMasterMoneyDivision(processDetailsDto.getMoneyDivision());
		if (processDetailsDto.getWorkPoint() != null) {
			rgpcDto.setRpcWorkPoint(processDetailsDto.getWorkPoint().floatValue());
		}
		rgpcDto.setRpcMasterWorkPoint(processDetailsDto.getWorkPoint());
		rgpcDto.setRpcMasterMoneyDivisionKbn(processDetailsDto.getMoneyDivisionKbn());
		rgpcDto.setProcessName(processDetailsDto.getProcessName());
		rgpcDto.setRpcPowerFlg(true);
		rgpcDto.setProcessHaUserId(null);
		rgpcDto.setProcessHaUserName(null);
		rgpcDto.setReservationGoodsProcessChargeNo(0);
		return rgpcDto;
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
	public List<ReservationGoodsProcessChargeDto> selectGoodsProcessCharge(Integer companyCd, Integer officeCd, String termId, Integer reservationCd, Integer reservationDetailsCd){
		return this.reservationGoodsProcessChargeDao.selectReservationGoodsProcessChargeByReservationGoods(companyCd, officeCd, termId, reservationCd, reservationDetailsCd);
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
	public List<ReservationCourseTicketProcessChargeDto> selectCourseTicketProcessCharge(Integer companyCd, Integer officeCd, String termId, Long reservationCd, Integer salesCourseTicketsNo, Integer salesRoundNo){
		return this.reservationCourseTicketProcessChargeDao.selectReservationCourseTicketProcessChargeByReservationCourseTicket(companyCd, officeCd, termId, reservationCd, salesCourseTicketsNo, salesRoundNo);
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
	 * 商品の取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public GoodsDto getGoodsDto(Integer companyCd, String goodsId) {
		return goodsDao.selectByGoodsId(companyCd, goodsId);
	}

	/**
	 * 予約詳細により特定機材を取得 （通常技術用）
	 *
	 * @param reservationDetailsDto
	 */
	public List<ReservationSpecificEquipmentDto> getReservationEquipmentByReservationGoods(ReservationDetailsDto reservationDetailsDto) {

    	return this.reservationSpecificEquipmentDao.selectReservationEquipmentByReservationGoods(reservationDetailsDto);
	}

	/**
	 * 予約詳細により特定機材を取得 （コースチケット用）
	 *
	 * @param salesCourseTicketsDetailsDto
	 */
	public List<ReservationSpecificEquipmentDto> getReservationEquipmentByReservationCourseTickets(SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto) {

    	return this.reservationSpecificEquipmentDao.selectReservationEquipmentByReservationCourseTickets(salesCourseTicketsDetailsDto);
	}
	
	/**
	 * 予約詳細により特定機材を取得 （月会費用）
	 *
	 * @param salesMonthlyMembershipFeeTicketsDto
	 */
	public List<ReservationSpecificEquipmentDto> getReservationEquipmentByReservationMonthlyTickets(SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto) {

    	return this.reservationSpecificEquipmentDao.selectReservationEquipmentByReservationMonthlyTickets(salesMonthlyMembershipFeeTicketsDto);
	}

	// 2018/9/24 追加(start)
	// 商品二重選択可否フラグ（フラグが存在する場合に二重化不可とする）
	public boolean getReservationGoodsDoubleFlg(Integer companyCd, Integer officeCd) {
		String hmReservationGoodsDoubleFlg = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_RESERVATION_GOODS_GROUP_NOT_DOUBLE);
		if(hmReservationGoodsDoubleFlg != null && !hmReservationGoodsDoubleFlg.trim().equals("")){
			if(HmConst.HM_CUSTOMIZE_ON.equals(hmReservationGoodsDoubleFlg)){
				return true;
			} else {
				String[] office_list = hmReservationGoodsDoubleFlg.split("[, :;\\.]");
				for (String s : office_list) {
					if(s.equals(officeCd.toString())){
						return true;
					}
				}
			}
		}

		return false;
	}
	// 2018/9/24 追加(end)

	/**
	 * 測定施術時間を取得
	 * @param rsvDetailsDto
	 * @return
	 */
	public TreatmentTimeDto getTreatmentTime(ReservationDetailsDto rsvDetailsDto) {
		return treatmentTimeDao.selectById(
				rsvDetailsDto.getCompanyCd(), rsvDetailsDto.getOfficeCd(), rsvDetailsDto.getTermId(), rsvDetailsDto.getReservationCd(), rsvDetailsDto.getReservationDetailsCd());
	}

	/**
	 * 商品工程測定施術時間を取得
	 */
	public TreatmentTimeGoodsProcessDto getTreatmentTimeGoodsProcess(ReservationGoodsProcessChargeDto rgpcDto) {
		return treatmentTimeGoodsProcessDao.selectById(
				rgpcDto.getCompanyCd(), rgpcDto.getOfficeCd(), rgpcDto.getTermId(), rgpcDto.getReservationCd(), rgpcDto.getReservationGoodsProcessChargeNo());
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

		// 商品工程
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
}
