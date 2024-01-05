/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserHelpDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ProcessRoundDto;
import jp.co.groony.hm.dto.ReservationCourseTicketProcessChargeDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationSpecificEquipmentDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.TreatmentTimeCourseTicketProcessDto;
import jp.co.groony.hm.dto.TreatmentTimeSalesCourseTicketDto;
import jp.co.groony.hm.logic.HaUserHolidayLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 予約管理-商品工程担当者
 *
 * @author ikemoto
 *
 */
public class Hmma02816aPage extends Hmma028Page {

	/**
	 * 顧客 性別 Icon スタイル名 男性
	 */
	private static final String ICO_SEX_US_MAN = "icoManUS";
	/**
	 * 顧客 性別 Icon スタイル名 女性
	 */
	private static final String ICO_SEX_US_WOMAN = "icoWomanUS";
	/**
	 * 顧客 性別 Icon スタイル名 その他
	 */
	private static final String ICO_SEX_US_OTHER = "icoOthersexUS";

	/**
	 * スタッフ 性別 Icon スタイル名 男性
	 */
	private static final String ICO_SEX_EP_MAN = "icoManEP";
	/**
	 * スタッフ 性別 Icon スタイル名 女性
	 */
	private static final String ICO_SEX_EP_WOMAN = "icoWomanEP";
	/**
	 * スタッフ 性別 Icon スタイル名 その他
	 */
	private static final String ICO_SEX_EP_OTHER = "icoOthersexEP";
	/**
	 * 商品担当者未選択のselectBoxで使用
	 *
	 * メイン担当が未設定の場合に商品担当者を必須でなくしたいので この値をselectBoxの最初に追加した
	 */
	private static final String SELECT_GOODS_TANTOU_LAVEL = "選択してください";

	/**
	 * 予約年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp reservationDate;

	/**
	 * 開始時間
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "HH:mm")
	public Timestamp reservationStartTime;

	/**
	 * 終了時間
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "HH:mm")
	public Timestamp reservationEndTime;

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * ダイアログメッセージ
	 */
	@PageScope
	public String alertMessage;

	/**
	 * 販売済コースチケット明細リスト（コースチケット商品工程担当者が入ってる）
	 */
	@SubapplicationScope
	public List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems;

	@PageScope
	public int selectedSalesCourseTicketsDetailsDtoIndex;

	/**
	 * 商品ID
	 */
	@PageScope
	public String goodsId;

	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;

	/**
	 * 予約時商品金額(税込)
	 */
	@PageScope
	@NumberConverter(pattern = "#,###")
	public Integer availablePrice;

	/**
	 * 予約時商品担当者ID
	 */
	@PageScope
	@Required
	public String salesGoodsTantouId;

	/**
	 * 予約時商品担当者IDリスト
	 */
	@PageScope
	public List<FormListDto> salesGoodsTantouIdItems;

	/**
	 * 価格入力フラグ（ture：価格を入力する。false：価格固定）
	 */
	@PageScope
	public boolean reservationPriceInputFlg;

	/**
	 * 商品工程リスト
	 */
	@PageScope
	public List<ProcessRoundDto> processRoundDtoItems;
	@PageScope
	public int processRoundDtoIndex;

	/**
	 * 分配余り付与フラグを付けたスタッフのインデックス
	 */
	@PageScope
	public Integer rpcPowerFlgIndex;

	/**
	 * 商品工程担当リスト
	 */
	@PageScope
	public List<ReservationCourseTicketProcessChargeDto> reservationCourseTicketProcessChargeDtoItems;
	@PageScope
	public int reservationCourseTicketProcessChargeDtoIndex;

	/**
	 * 工程ID
	 */
	@PageScope
	public Integer processId;
	/**
	 * 工程名称
	 */
	@PageScope
	public String processName;
	/**
	 * 施術担当者ID
	 */
	@PageScope
	public String processHaUserId;

	/**
	 * 施術担当者IDリスト
	 */
	@PageScope
	public List<FormListDto> processHaUserIdItems;

	/**
	 * 分配余り付与フラグ
	 */
	@PageScope
	public boolean rpcPowerFlg;

	/**
	 * 売上分配
	 */
	@PageScope
	@NumberConverter(pattern = "#,###")
	public Integer rpcSaleProceeds;
	/**
	 * 作業ポイント
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0.0")
	public Float rpcWorkPoint;
	/**
	 * 商品工程施術担当者連番
	 */
	@PageScope
	public Integer reservationCourseTicketProcessChargeNo;
	/**
	 * 予約登録時工程詳細の金額分配率
	 */
	@PageScope
	@NumberConverter(pattern = "#,###")
	public Integer rpcMasterMoneyDivision;
	/**
	 * 予約登録時工程詳細の作業ポイント
	 */
	@PageScope
	public Integer rpcMasterWorkPoint;
	/**
	 * 予約登録時工程詳細の金額分配率区分（1:円、2:%）
	 */
	@PageScope
	public Integer rpcMasterMoneyDivisionKbn;

	/**
	 * 測定施術時間
	 */
	@PageScope
	TreatmentTimeSalesCourseTicketDto treatmentTimeSalesCourseTicketDto;

	/**
	 * 測定施術時間商品工程
	 */
	@PageScope
	TreatmentTimeCourseTicketProcessDto treatmentTimeCourseTicketProcessDto;

	/**
	 * ストップウォッチ表示用施術時間
	 */
	@PageScope
	public String dispTreatmentTime;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * ダイアログウィンドウ閉じるフラグ
	 */
	@PageScope
	public boolean windowCloseFlg;

	/**
	 * ダイアログメッセージ表示フラグ
	 */
	@PageScope
	public boolean alertMessageFlg;

	/**
	 * submit後のスクロール位置
	 */
	@PageScope
	public Integer scrollYVal;

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	/**
	 * 担当者リスト
	 */
	@SubapplicationScope
	public List<HansokuUserExpReservationDto> tantouIdItems;

	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public String kaiinNo;

	/**
	 * 公開会員番号
	 */
	@SubapplicationScope
	public String publicKaiinNo;

	/**
	 * 顧客名
	 */
	@SubapplicationScope
	public String kyaName;

	/**
	 * 性別（表示用）
	 */
	@SubapplicationScope
	public String kyaSexDisp;

	/**
	 * 電話番号
	 */
	@SubapplicationScope
	public String kyaTel;

	/**
	 * 性別
	 */
	@SubapplicationScope
	public String kyaSex;

	/**
	 * 担当スタッフ 性別
	 */
	@SubapplicationScope
	public String haUserSex;

	/**
	 * 指名フラグ
	 */
	@SubapplicationScope
	public boolean nominateFlg;
	/**
	 * 商品ID
	 */
	@SubapplicationScope
	public List<String> goodsIdItems;

	@SubapplicationScope
	public Integer goodsIdItemsCnt;

	/**
	 * 商品グループ
	 */
	@SubapplicationScope
	public List<String> groupIdItems;

	/**
	 * 商品名
	 */
	@SubapplicationScope
	public List<String> goodsNameItems;

	/**
	 * 会計済みフラグ
	 */
	@SubapplicationScope
	public boolean completedFlag;

	/**
	 * 予約詳細リスト（商品工程担当者が入ってる）
	 */
	@SubapplicationScope
	public List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems;

	/**
	 * 予約詳細リスト（バックアップ）
	 */
	@PageScope
	public List<SalesCourseTicketsDetailsDto> bkSalesCourseTicketsDetailsDtoItems;

	/**
	 * メイン担当者ID
	 */
	@PageScope
	public String tantouId;

	/**
	 * メイン担当者名
	 */
	@PageScope
	public String tantouName;

	/**
	 * メイン担当者性別
	 */
	@PageScope
	public String tantouSex;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02816aLogic hmma02816aLogic;

	/**
	 * 担当休日判定ロジック
	 */
	public transient HaUserHolidayLogic haUserHolidayLogic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() {

		if (this.selectedSalesCourseTicketsDetailsDtoItems != null) {

			// 担当者リストをバックアップする
			this.bkSalesCourseTicketsDetailsDtoItems = new ArrayList<SalesCourseTicketsDetailsDto>();
			SalesCourseTicketsDetailsDto bkSalesCourseTicketsDetailsDto = null;
			ProcessRoundDto bkProcessRoundDto = null;
			ReservationCourseTicketProcessChargeDto bkReservationCourseTicketProcessChargeDto = null;
			TreatmentTimeSalesCourseTicketDto bkTreatmentTimeSalesCourseTicketDto = null;
			TreatmentTimeCourseTicketProcessDto bkTreatmentTimeCourseTicketProcessDto = null;
			for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {

				bkSalesCourseTicketsDetailsDto = new SalesCourseTicketsDetailsDto();
				bkSalesCourseTicketsDetailsDto.setCompanyCd(salesCourseTicketsDetailsDto.getCompanyCd());
				bkSalesCourseTicketsDetailsDto.setOfficeCd(salesCourseTicketsDetailsDto.getOfficeCd());
				bkSalesCourseTicketsDetailsDto.setTermId(salesCourseTicketsDetailsDto.getTermId());
				bkSalesCourseTicketsDetailsDto
						.setSalesCourseTicketsNo(salesCourseTicketsDetailsDto.getSalesCourseTicketsNo());
				bkSalesCourseTicketsDetailsDto.setSalesRoundNo(salesCourseTicketsDetailsDto.getSalesRoundNo());
				bkSalesCourseTicketsDetailsDto.setGoodsId(salesCourseTicketsDetailsDto.getGoodsId());
				bkSalesCourseTicketsDetailsDto.setWorkingMins(salesCourseTicketsDetailsDto.getWorkingMins());
				bkSalesCourseTicketsDetailsDto.setAvailablePrice(salesCourseTicketsDetailsDto.getAvailablePrice());
				bkSalesCourseTicketsDetailsDto.setSaleProceeds(salesCourseTicketsDetailsDto.getSaleProceeds());
				bkSalesCourseTicketsDetailsDto.setSaleProceedsCash(salesCourseTicketsDetailsDto.getSaleProceedsCash());
				bkSalesCourseTicketsDetailsDto
						.setSaleProceedsCredit(salesCourseTicketsDetailsDto.getSaleProceedsCredit());
				bkSalesCourseTicketsDetailsDto
						.setSaleProceedsTicket(salesCourseTicketsDetailsDto.getSaleProceedsTicket());
				bkSalesCourseTicketsDetailsDto
						.setSaleProceedsReceivable(salesCourseTicketsDetailsDto.getSaleProceedsReceivable());
				bkSalesCourseTicketsDetailsDto.setUsedKbn(salesCourseTicketsDetailsDto.getUsedKbn());
				bkSalesCourseTicketsDetailsDto.setUsedOfficeCd(salesCourseTicketsDetailsDto.getUsedOfficeCd());
				bkSalesCourseTicketsDetailsDto.setUsedTermId(salesCourseTicketsDetailsDto.getUsedTermId());
				bkSalesCourseTicketsDetailsDto.setUsedSalesNo(salesCourseTicketsDetailsDto.getUsedSalesNo());
				bkSalesCourseTicketsDetailsDto.setUsedKaiinNo(salesCourseTicketsDetailsDto.getUsedKaiinNo());
				bkSalesCourseTicketsDetailsDto.setRegUser(salesCourseTicketsDetailsDto.getRegUser());
				bkSalesCourseTicketsDetailsDto.setRegDate(salesCourseTicketsDetailsDto.getRegDate());
				bkSalesCourseTicketsDetailsDto.setUpdUser(salesCourseTicketsDetailsDto.getUpdUser());
				bkSalesCourseTicketsDetailsDto.setTimestamp(salesCourseTicketsDetailsDto.getTimestamp());
				bkSalesCourseTicketsDetailsDto.setReserveOfficeCd(salesCourseTicketsDetailsDto.getReserveOfficeCd());
				bkSalesCourseTicketsDetailsDto.setReserveTermId(salesCourseTicketsDetailsDto.getReserveTermId());
				bkSalesCourseTicketsDetailsDto.setReservationCd(salesCourseTicketsDetailsDto.getReservationCd());
				bkSalesCourseTicketsDetailsDto.setUsePoint(salesCourseTicketsDetailsDto.getUsePoint());
				bkSalesCourseTicketsDetailsDto.setDiscount(salesCourseTicketsDetailsDto.getDiscount());
				bkSalesCourseTicketsDetailsDto.setDiscountSales(salesCourseTicketsDetailsDto.getDiscountSales());
				bkSalesCourseTicketsDetailsDto.setDiscountGoods(salesCourseTicketsDetailsDto.getDiscountGoods());
				bkSalesCourseTicketsDetailsDto
						.setDiscountCouponSales(salesCourseTicketsDetailsDto.getDiscountCouponSales());
				bkSalesCourseTicketsDetailsDto
						.setDiscountCouponGoods(salesCourseTicketsDetailsDto.getDiscountCouponGoods());
				bkSalesCourseTicketsDetailsDto
						.setSpecialDiscountSales(salesCourseTicketsDetailsDto.getSpecialDiscountSales());
				bkSalesCourseTicketsDetailsDto
						.setSpecialDiscountGoods(salesCourseTicketsDetailsDto.getSpecialDiscountGoods());
				bkSalesCourseTicketsDetailsDto
						.setDiscountTicketSales(salesCourseTicketsDetailsDto.getDiscountTicketSales());
				bkSalesCourseTicketsDetailsDto
						.setDiscountTicketGoods(salesCourseTicketsDetailsDto.getDiscountTicketGoods());
				bkSalesCourseTicketsDetailsDto.setUsedDate(salesCourseTicketsDetailsDto.getUsedDate());
				bkSalesCourseTicketsDetailsDto.setCtdName(salesCourseTicketsDetailsDto.getCtdName());
				bkSalesCourseTicketsDetailsDto
						.setAbbreviateCtdName(salesCourseTicketsDetailsDto.getAbbreviateCtdName());
				bkSalesCourseTicketsDetailsDto.setDiscountKm(salesCourseTicketsDetailsDto.getDiscountKm());
				bkSalesCourseTicketsDetailsDto
						.setSaleProceedsRemittance(salesCourseTicketsDetailsDto.getSaleProceedsRemittance());
				bkSalesCourseTicketsDetailsDto
						.setSaleProceedsTransfer(salesCourseTicketsDetailsDto.getSaleProceedsTransfer());
				bkSalesCourseTicketsDetailsDto
						.setSaleProceedsChange(salesCourseTicketsDetailsDto.getSaleProceedsChange());
				bkSalesCourseTicketsDetailsDto
						.setMedicalIntervalDays(salesCourseTicketsDetailsDto.getMedicalIntervalDays());
				bkSalesCourseTicketsDetailsDto.setGoodsName(salesCourseTicketsDetailsDto.getGoodsName());
				bkSalesCourseTicketsDetailsDto.setUsedOfficeName(salesCourseTicketsDetailsDto.getUsedOfficeName());
				bkSalesCourseTicketsDetailsDto
						.setUsedOfficeNameDisp(salesCourseTicketsDetailsDto.getUsedOfficeNameDisp());
				bkSalesCourseTicketsDetailsDto.setGoodsGroup(salesCourseTicketsDetailsDto.getGoodsGroup());
				bkSalesCourseTicketsDetailsDto.setGoodsGroupName(salesCourseTicketsDetailsDto.getGoodsGroupName());
				bkSalesCourseTicketsDetailsDto.setDspOrder(salesCourseTicketsDetailsDto.getDspOrder());
				bkSalesCourseTicketsDetailsDto
						.setAbbreviateGoodsName(salesCourseTicketsDetailsDto.getAbbreviateGoodsName());
				bkSalesCourseTicketsDetailsDto.setUsedReceiptNo(salesCourseTicketsDetailsDto.getUsedReceiptNo());
				bkSalesCourseTicketsDetailsDto
						.setReservationStartTime(salesCourseTicketsDetailsDto.getReservationStartTime());
				bkSalesCourseTicketsDetailsDto.setCompletedFlag(salesCourseTicketsDetailsDto.isCompletedFlag());
				bkSalesCourseTicketsDetailsDto.setSalesNo(salesCourseTicketsDetailsDto.getSalesNo());
				bkSalesCourseTicketsDetailsDto.setSalesDetailsNo(salesCourseTicketsDetailsDto.getSalesDetailsNo());
				bkSalesCourseTicketsDetailsDto.setTicketsNoRemarks(salesCourseTicketsDetailsDto.getTicketsNoRemarks());
				bkSalesCourseTicketsDetailsDto.setTotalWorkingMins(salesCourseTicketsDetailsDto.getTotalWorkingMins());
				bkSalesCourseTicketsDetailsDto.setOpenDate(salesCourseTicketsDetailsDto.getOpenDate());
				bkSalesCourseTicketsDetailsDto.setCancelDate(salesCourseTicketsDetailsDto.getCancelDate());
				bkSalesCourseTicketsDetailsDto.setCancelDateDisp(salesCourseTicketsDetailsDto.getCancelDateDisp());
				bkSalesCourseTicketsDetailsDto.setServiceIdx(salesCourseTicketsDetailsDto.getServiceIdx());
				bkSalesCourseTicketsDetailsDto
						.setUsedAvailablePrice(salesCourseTicketsDetailsDto.getUsedAvailablePrice());
				bkSalesCourseTicketsDetailsDto.setRestCnt(salesCourseTicketsDetailsDto.getRestCnt());
				bkSalesCourseTicketsDetailsDto.setSalSalesDate(salesCourseTicketsDetailsDto.getSalSalesDate());
				bkSalesCourseTicketsDetailsDto
						.setFirstDigestionDate(salesCourseTicketsDetailsDto.getFirstDigestionDate());
				bkSalesCourseTicketsDetailsDto.setCancelOfficeCd(salesCourseTicketsDetailsDto.getCancelOfficeCd());
				bkSalesCourseTicketsDetailsDto.setCancelTermId(salesCourseTicketsDetailsDto.getCancelTermId());
				bkSalesCourseTicketsDetailsDto.setCancelSalesNo(salesCourseTicketsDetailsDto.getCancelSalesNo());
				bkSalesCourseTicketsDetailsDto.setCancelPrice(salesCourseTicketsDetailsDto.getCancelPrice());
				bkSalesCourseTicketsDetailsDto.setCancelPriceSum(salesCourseTicketsDetailsDto.getCancelPriceSum());
				bkSalesCourseTicketsDetailsDto.setReturnPrice(salesCourseTicketsDetailsDto.getReturnPrice());
				bkSalesCourseTicketsDetailsDto
						.setSalReturnedOpenDate(salesCourseTicketsDetailsDto.getSalReturnedOpenDate());
				bkSalesCourseTicketsDetailsDto.setRetOfficeCd(salesCourseTicketsDetailsDto.getRetOfficeCd());
				bkSalesCourseTicketsDetailsDto.setRetTermId(salesCourseTicketsDetailsDto.getRetTermId());
				bkSalesCourseTicketsDetailsDto.setRetSalesNo(salesCourseTicketsDetailsDto.getRetSalesNo());
				bkSalesCourseTicketsDetailsDto.setChangeCompanyCd(salesCourseTicketsDetailsDto.getChangeCompanyCd());
				bkSalesCourseTicketsDetailsDto.setChangeOfficeCd(salesCourseTicketsDetailsDto.getChangeOfficeCd());
				bkSalesCourseTicketsDetailsDto.setChangeTermId(salesCourseTicketsDetailsDto.getChangeTermId());
				bkSalesCourseTicketsDetailsDto
						.setChangeSalesDetailsNo(salesCourseTicketsDetailsDto.getChangeSalesDetailsNo());
				bkSalesCourseTicketsDetailsDto.setChangeGoodsName(salesCourseTicketsDetailsDto.getChangeGoodsName());
				bkSalesCourseTicketsDetailsDto
						.setChangeSaleProceeds(salesCourseTicketsDetailsDto.getChangeSaleProceeds());
				bkSalesCourseTicketsDetailsDto.setChangeSalesKbn(salesCourseTicketsDetailsDto.getChangeSalesKbn());
				bkSalesCourseTicketsDetailsDto.setChangeTicketsKbn(salesCourseTicketsDetailsDto.getChangeTicketsKbn());
				bkSalesCourseTicketsDetailsDto.setReturnSaPrice(salesCourseTicketsDetailsDto.getReturnSaPrice());
				bkSalesCourseTicketsDetailsDto.setMinusSalesFlg(salesCourseTicketsDetailsDto.getMinusSalesFlg());
				bkSalesCourseTicketsDetailsDto.setMinusPrice(salesCourseTicketsDetailsDto.getMinusPrice());
				bkSalesCourseTicketsDetailsDto.setSadGoodsName(salesCourseTicketsDetailsDto.getSadGoodsName());
				bkSalesCourseTicketsDetailsDto.setSadGoodsId(salesCourseTicketsDetailsDto.getSadGoodsId());
				bkSalesCourseTicketsDetailsDto.setGoodsImage(salesCourseTicketsDetailsDto.getGoodsImage());
				bkSalesCourseTicketsDetailsDto.setCancelFlg(salesCourseTicketsDetailsDto.getCancelFlg());
				bkSalesCourseTicketsDetailsDto.setTotalRound(salesCourseTicketsDetailsDto.getTotalRound());
				bkSalesCourseTicketsDetailsDto.setSalesTicketsKbn(salesCourseTicketsDetailsDto.getSalesTicketsKbn());
				bkSalesCourseTicketsDetailsDto.setRecKbn(salesCourseTicketsDetailsDto.getRecKbn());
				bkSalesCourseTicketsDetailsDto.setLimitDate(salesCourseTicketsDetailsDto.getLimitDate());
				bkSalesCourseTicketsDetailsDto.setOfName(salesCourseTicketsDetailsDto.getOfName());
				bkSalesCourseTicketsDetailsDto
						.setServicesRemainder(salesCourseTicketsDetailsDto.getServicesRemainder());
				bkSalesCourseTicketsDetailsDto.setActualDate(salesCourseTicketsDetailsDto.getActualDate());
				bkSalesCourseTicketsDetailsDto.setUsedKbnBackup(salesCourseTicketsDetailsDto.getUsedKbnBackup());
				bkSalesCourseTicketsDetailsDto.setUsedDateBackup(salesCourseTicketsDetailsDto.getUsedDateBackup());
				bkSalesCourseTicketsDetailsDto.setRoundBanner(salesCourseTicketsDetailsDto.getRoundBanner());
				bkSalesCourseTicketsDetailsDto
						.setSalesGoodsTantouId(salesCourseTicketsDetailsDto.getSalesGoodsTantouId());
				bkSalesCourseTicketsDetailsDto
						.setSalesGoodsTantouName(salesCourseTicketsDetailsDto.getSalesGoodsTantouName());
				bkSalesCourseTicketsDetailsDto
						.setSalesGoodsTantouSex(salesCourseTicketsDetailsDto.getSalesGoodsTantouSex());
				bkSalesCourseTicketsDetailsDto.setStaffIncharge(salesCourseTicketsDetailsDto.getStaffIncharge());
				bkSalesCourseTicketsDetailsDto
						.setDispTreatmentTime(salesCourseTicketsDetailsDto.getDispTreatmentTime());
				bkSalesCourseTicketsDetailsDto
						.setExistsProcessTantouFlg(salesCourseTicketsDetailsDto.isExistsProcessTantouFlg());
				bkSalesCourseTicketsDetailsDto.setAdjustmentTime(salesCourseTicketsDetailsDto.getAdjustmentTime());
				bkSalesCourseTicketsDetailsDto.setWorkingHours(salesCourseTicketsDetailsDto.getWorkingHours());

				if (salesCourseTicketsDetailsDto.getTreatmentTimeSalesCourseTicketDto() != null) {
					TreatmentTimeSalesCourseTicketDto tTSCTDto = salesCourseTicketsDetailsDto
							.getTreatmentTimeSalesCourseTicketDto();
					bkTreatmentTimeSalesCourseTicketDto = new TreatmentTimeSalesCourseTicketDto();

					bkTreatmentTimeSalesCourseTicketDto.setCompanyCd(tTSCTDto.getCompanyCd());
					bkTreatmentTimeSalesCourseTicketDto.setOfficeCd(tTSCTDto.getOfficeCd());
					bkTreatmentTimeSalesCourseTicketDto.setTermId(tTSCTDto.getTermId());
					bkTreatmentTimeSalesCourseTicketDto.setHaUserId(tTSCTDto.getHaUserId());
					bkTreatmentTimeSalesCourseTicketDto.setReservationCd(tTSCTDto.getReservationCd());
					bkTreatmentTimeSalesCourseTicketDto.setSalesCourseTicketsNo(tTSCTDto.getSalesCourseTicketsNo());
					bkTreatmentTimeSalesCourseTicketDto.setSalesRoundNo(tTSCTDto.getSalesRoundNo());
					bkTreatmentTimeSalesCourseTicketDto.setTreatmentTime(tTSCTDto.getTreatmentTime());
					bkTreatmentTimeSalesCourseTicketDto.setTreatmentStartTime(tTSCTDto.getTreatmentStartTime());
					bkTreatmentTimeSalesCourseTicketDto.setZikkouFlag(tTSCTDto.isZikkouFlag());
					bkTreatmentTimeSalesCourseTicketDto.setDeleteFlag(tTSCTDto.isDeleteFlag());
					bkTreatmentTimeSalesCourseTicketDto.setRegUser(tTSCTDto.getRegUser());
					bkTreatmentTimeSalesCourseTicketDto.setRegDate(tTSCTDto.getRegDate());
					bkTreatmentTimeSalesCourseTicketDto.setUpdUser(tTSCTDto.getUpdUser());
					bkTreatmentTimeSalesCourseTicketDto.setUpdDate(tTSCTDto.getUpdDate());
					bkTreatmentTimeSalesCourseTicketDto.setDispTreatmentTime(tTSCTDto.getDispTreatmentTime());

					bkSalesCourseTicketsDetailsDto
							.setTreatmentTimeSalesCourseTicketDto(bkTreatmentTimeSalesCourseTicketDto);
				}

				if (salesCourseTicketsDetailsDto.getReservationSpecificEquipmentDtoItems() != null) {
					List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoList = new ArrayList<ReservationSpecificEquipmentDto>();
					for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : salesCourseTicketsDetailsDto
							.getReservationSpecificEquipmentDtoItems()) {
						reservationSpecificEquipmentDtoList.add(reservationSpecificEquipmentDto.clone());
					}
					bkSalesCourseTicketsDetailsDto
							.setReservationSpecificEquipmentDtoItems(reservationSpecificEquipmentDtoList);
				}

				if (salesCourseTicketsDetailsDto.getProcessRoundDtoItems() != null) {
					bkSalesCourseTicketsDetailsDto.setProcessRoundDtoItems(new ArrayList<ProcessRoundDto>());

					for (ProcessRoundDto processRoundDto : salesCourseTicketsDetailsDto.getProcessRoundDtoItems()) {
						bkProcessRoundDto = new ProcessRoundDto();
						bkProcessRoundDto.setCompanyCd(processRoundDto.getCompanyCd());
						bkProcessRoundDto.setOfficeCd(processRoundDto.getOfficeCd());
						bkProcessRoundDto.setPrcGoodsId(processRoundDto.getPrcGoodsId());
						bkProcessRoundDto.setPrcRoundNo(processRoundDto.getPrcRoundNo());
						bkProcessRoundDto.setProcessId(processRoundDto.getProcessId());
						bkProcessRoundDto.setDispOrder(processRoundDto.getDispOrder());
						bkProcessRoundDto.setMoneyDivision(processRoundDto.getMoneyDivision());
						bkProcessRoundDto.setMoneyDivisionKbn(processRoundDto.getMoneyDivisionKbn());
						bkProcessRoundDto.setWorkPoint(processRoundDto.getWorkPoint());
						bkProcessRoundDto.setDeleteFlg(processRoundDto.isDeleteFlg());
						bkProcessRoundDto.setProcessSetFlg(processRoundDto.getProcessSetFlg());
						bkProcessRoundDto.setRegUser(processRoundDto.getRegUser());
						bkProcessRoundDto.setRegDate(processRoundDto.getRegDate());
						bkProcessRoundDto.setUpdUser(processRoundDto.getUpdUser());
						bkProcessRoundDto.setTimestamp(processRoundDto.getTimestamp());
						bkProcessRoundDto.setProcessName(processRoundDto.getProcessName());
						bkProcessRoundDto.setMoney(processRoundDto.getMoney());
						bkProcessRoundDto.setDivision(processRoundDto.getDivision());

						bkSalesCourseTicketsDetailsDto.getProcessRoundDtoItems().add(bkProcessRoundDto);
						if (processRoundDto.getReservationCourseTicketProcessChargeDtoItems() != null) {
							bkProcessRoundDto.setReservationCourseTicketProcessChargeDtoItems(
									new ArrayList<ReservationCourseTicketProcessChargeDto>());

							for (ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto : processRoundDto
									.getReservationCourseTicketProcessChargeDtoItems()) {
								bkReservationCourseTicketProcessChargeDto = new ReservationCourseTicketProcessChargeDto();

								bkReservationCourseTicketProcessChargeDto
										.setCompanyCd(reservationCourseTicketProcessChargeDto.getCompanyCd());
								bkReservationCourseTicketProcessChargeDto
										.setOfficeCd(reservationCourseTicketProcessChargeDto.getOfficeCd());
								bkReservationCourseTicketProcessChargeDto
										.setTermId(reservationCourseTicketProcessChargeDto.getTermId());
								bkReservationCourseTicketProcessChargeDto
										.setReservationCd(reservationCourseTicketProcessChargeDto.getReservationCd());
								bkReservationCourseTicketProcessChargeDto.setSalesCourseTicketsNo(
										reservationCourseTicketProcessChargeDto.getSalesCourseTicketsNo());
								bkReservationCourseTicketProcessChargeDto
										.setSalesRoundNo(reservationCourseTicketProcessChargeDto.getSalesRoundNo());
								bkReservationCourseTicketProcessChargeDto.setSalesCourseTicketsOfficeCd(
										reservationCourseTicketProcessChargeDto.getSalesCourseTicketsOfficeCd());
								bkReservationCourseTicketProcessChargeDto.setSalesCourseTicketsTermId(
										reservationCourseTicketProcessChargeDto.getSalesCourseTicketsTermId());
								bkReservationCourseTicketProcessChargeDto
										.setGoodsId(reservationCourseTicketProcessChargeDto.getGoodsId());
								bkReservationCourseTicketProcessChargeDto
										.setProcessId(reservationCourseTicketProcessChargeDto.getProcessId());
								bkReservationCourseTicketProcessChargeDto
										.setProcessName(reservationCourseTicketProcessChargeDto.getProcessName());
								bkReservationCourseTicketProcessChargeDto.setProcessHaUserId(
										reservationCourseTicketProcessChargeDto.getProcessHaUserId());
								bkReservationCourseTicketProcessChargeDto.setProcessHaUserName(
										reservationCourseTicketProcessChargeDto.getProcessHaUserName());
								bkReservationCourseTicketProcessChargeDto
										.setRpcPowerFlg(reservationCourseTicketProcessChargeDto.isRpcPowerFlg());
								bkReservationCourseTicketProcessChargeDto.setRpcSaleProceeds(
										reservationCourseTicketProcessChargeDto.getRpcSaleProceeds());
								bkReservationCourseTicketProcessChargeDto
										.setRpcWorkPoint(reservationCourseTicketProcessChargeDto.getRpcWorkPoint());
								bkReservationCourseTicketProcessChargeDto
										.setRpcDeleteFlg(reservationCourseTicketProcessChargeDto.isRpcDeleteFlg());
								bkReservationCourseTicketProcessChargeDto
										.setRegUser(reservationCourseTicketProcessChargeDto.getRegUser());
								bkReservationCourseTicketProcessChargeDto
										.setRegDate(reservationCourseTicketProcessChargeDto.getRegDate());
								bkReservationCourseTicketProcessChargeDto
										.setUpdUser(reservationCourseTicketProcessChargeDto.getUpdUser());
								bkReservationCourseTicketProcessChargeDto
										.setTimestamp(reservationCourseTicketProcessChargeDto.getTimestamp());
								bkReservationCourseTicketProcessChargeDto.setReservationDetailsCd(
										reservationCourseTicketProcessChargeDto.getReservationDetailsCd());
								bkReservationCourseTicketProcessChargeDto.setReservationCourseTicketProcessChargeNo(
										reservationCourseTicketProcessChargeDto
												.getReservationCourseTicketProcessChargeNo());
								bkReservationCourseTicketProcessChargeDto.setRpcMasterDispOrder(
										reservationCourseTicketProcessChargeDto.getRpcMasterDispOrder());
								bkReservationCourseTicketProcessChargeDto.setRpcMasterMoneyDivision(
										reservationCourseTicketProcessChargeDto.getRpcMasterMoneyDivision());
								bkReservationCourseTicketProcessChargeDto.setRpcMasterWorkPoint(
										reservationCourseTicketProcessChargeDto.getRpcMasterWorkPoint());
								bkReservationCourseTicketProcessChargeDto.setRpcMasterMoneyDivisionKbn(
										reservationCourseTicketProcessChargeDto.getRpcMasterMoneyDivisionKbn());
								bkReservationCourseTicketProcessChargeDto.setDispTreatmentTime(
										reservationCourseTicketProcessChargeDto.getDispTreatmentTime());

								if (reservationCourseTicketProcessChargeDto
										.getTreatmentTimeCourseTicketProcessDto() != null) {
									TreatmentTimeCourseTicketProcessDto treatmentTimeCourseTicketProcessDto = reservationCourseTicketProcessChargeDto
											.getTreatmentTimeCourseTicketProcessDto();
									bkTreatmentTimeCourseTicketProcessDto = new TreatmentTimeCourseTicketProcessDto();

									bkTreatmentTimeCourseTicketProcessDto
											.setCompanyCd(treatmentTimeCourseTicketProcessDto.getCompanyCd());
									bkTreatmentTimeCourseTicketProcessDto
											.setOfficeCd(treatmentTimeCourseTicketProcessDto.getOfficeCd());
									bkTreatmentTimeCourseTicketProcessDto
											.setTermId(treatmentTimeCourseTicketProcessDto.getTermId());
									bkTreatmentTimeCourseTicketProcessDto
											.setHaUserId(treatmentTimeCourseTicketProcessDto.getHaUserId());
									bkTreatmentTimeCourseTicketProcessDto
											.setReservationCd(treatmentTimeCourseTicketProcessDto.getReservationCd());
									bkTreatmentTimeCourseTicketProcessDto.setSalesCourseTicketsNo(
											treatmentTimeCourseTicketProcessDto.getSalesCourseTicketsNo());
									bkTreatmentTimeCourseTicketProcessDto
											.setSalesRoundNo(treatmentTimeCourseTicketProcessDto.getSalesRoundNo());
									bkTreatmentTimeCourseTicketProcessDto
											.setTreatmentTime(treatmentTimeCourseTicketProcessDto.getTreatmentTime());
									bkTreatmentTimeCourseTicketProcessDto.setTreatmentStartTime(
											treatmentTimeCourseTicketProcessDto.getTreatmentStartTime());
									bkTreatmentTimeCourseTicketProcessDto
											.setZikkouFlag(treatmentTimeCourseTicketProcessDto.isZikkouFlag());
									bkTreatmentTimeCourseTicketProcessDto.setReservationCourseTicketProcessChargeNo(
											treatmentTimeCourseTicketProcessDto
													.getReservationCourseTicketProcessChargeNo());
									bkTreatmentTimeCourseTicketProcessDto
											.setDeleteFlag(treatmentTimeCourseTicketProcessDto.isDeleteFlag());
									bkTreatmentTimeCourseTicketProcessDto
											.setRegUser(treatmentTimeCourseTicketProcessDto.getRegUser());
									bkTreatmentTimeCourseTicketProcessDto
											.setRegDate(treatmentTimeCourseTicketProcessDto.getRegDate());
									bkTreatmentTimeCourseTicketProcessDto
											.setUpdUser(treatmentTimeCourseTicketProcessDto.getUpdUser());
									bkTreatmentTimeCourseTicketProcessDto
											.setUpdDate(treatmentTimeCourseTicketProcessDto.getUpdDate());
									bkTreatmentTimeCourseTicketProcessDto.setDispTreatmentTime(
											treatmentTimeCourseTicketProcessDto.getDispTreatmentTime());

									bkReservationCourseTicketProcessChargeDto.setTreatmentTimeCourseTicketProcessDto(
											bkTreatmentTimeCourseTicketProcessDto);
								}

								bkProcessRoundDto.getReservationCourseTicketProcessChargeDtoItems()
										.add(bkReservationCourseTicketProcessChargeDto);
							}
						}
					}
				}
				this.bkSalesCourseTicketsDetailsDtoItems.add(bkSalesCourseTicketsDetailsDto);
			}
		}

		// スタッフのselect用リスト作成
		this.salesGoodsTantouIdItems = new ArrayList<FormListDto>();
		this.processHaUserIdItems = new ArrayList<FormListDto>();
		if (this.tantouIdItems != null) {
			FormListDto formListDto = null;
			boolean mainTantouFlg = false;
			for (HansokuUserExpReservationDto hansokuUserExpReservationDto : tantouIdItems) {
				// 予約可能時間外のヘルプスタッフはリストに入れない
				int nExistOffice = this.hmma02816aLogic.existByHaUserIdOfficeCd(this.getHansokuUserDto().getCompanyCd(),
						officeCd, hansokuUserExpReservationDto.getHaUserId());
				boolean isHelpUser = nExistOffice == 0 ? true : false;
				boolean isAddUser = true;
				if (isHelpUser) {
					// 自店舗ヘルプ担当者を取得する
					List<HaUserHelpDto> lstHelpUser = this.hmma02816aLogic.selectListByHelpUser(
							this.getHansokuUserDto().getCompanyCd(), officeCd,
							hansokuUserExpReservationDto.getHaUserId(), reservationDate);

					for (HaUserHelpDto helpUserDto : lstHelpUser) {
						// ヘルプ担当者である場合、担当時間をチェックする
						if (!this.haUserHolidayLogic.isTimeScope(helpUserDto.getHelpStartTime(),
								helpUserDto.getHelpEndTime(), this.reservationStartTime, this.reservationEndTime,
								reservationDate)) {
							isAddUser = false;
						}
					}
				}

				// 自店舗スタッフ、および、ヘルプスタッフでヘルプ時間内の場合、スタッフのselect用リストに追加
				if (isAddUser) {
					formListDto = new FormListDto(hansokuUserExpReservationDto.getHaUserName(),
							hansokuUserExpReservationDto.getHaUserId());
					this.salesGoodsTantouIdItems.add(formListDto);
					this.processHaUserIdItems.add(formListDto);
				}
				if (hansokuUserExpReservationDto.isSelectedPowerFlg()) {
					mainTantouFlg = true;
					// メイン担当を保持
					this.tantouId = hansokuUserExpReservationDto.getHaUserId();
					this.tantouName = hansokuUserExpReservationDto.getHaUserName();
					this.tantouSex = hansokuUserExpReservationDto.getHaUserSex();
				}
			}
			// メイン担当がいなければ商品担当は必須にしない（「選択してください」をselectの先頭に追加）
			if (!mainTantouFlg) {
				this.salesGoodsTantouIdItems.add(0,
						new FormListDto(SELECT_GOODS_TANTOU_LAVEL, SELECT_GOODS_TANTOU_LAVEL));
			}
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		// ストップウォッチの表示時間を設定
		if (this.selectedSalesCourseTicketsDetailsDtoItems != null) {
			for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
				TreatmentTimeSalesCourseTicketDto ttsctDto = salesCourseTicketsDetailsDto
						.getTreatmentTimeSalesCourseTicketDto();
				// 商品のストップウォッチの表示時間取得
				String ttDispTime = this.hmma02816aLogic.stopWatchSetDispTime(ttsctDto.getTreatmentStartTime(),
						ttsctDto.getTreatmentTime(), salesCourseTicketsDetailsDto.getDispTreatmentTime(),
						ttsctDto.isZikkouFlag());
				salesCourseTicketsDetailsDto.setDispTreatmentTime(ttDispTime);
				if (salesCourseTicketsDetailsDto.getProcessRoundDtoItems() != null) {
					for (ProcessRoundDto processRoundDto : salesCourseTicketsDetailsDto.getProcessRoundDtoItems()) {
						if (processRoundDto.getReservationCourseTicketProcessChargeDtoItems() != null) {
							for (ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto : processRoundDto
									.getReservationCourseTicketProcessChargeDtoItems()) {
								if (reservationCourseTicketProcessChargeDto
										.getTreatmentTimeCourseTicketProcessDto() != null) {
									TreatmentTimeCourseTicketProcessDto ttgpDto = reservationCourseTicketProcessChargeDto
											.getTreatmentTimeCourseTicketProcessDto();
									// 商品工程のストップウォッチの表示時
									String ttgpDispTime = this.hmma02816aLogic.stopWatchSetDispTime(
											ttgpDto.getTreatmentStartTime(), ttgpDto.getTreatmentTime(),
											reservationCourseTicketProcessChargeDto.getDispTreatmentTime(),
											ttgpDto.isZikkouFlag());
									reservationCourseTicketProcessChargeDto.setDispTreatmentTime(ttgpDispTime);
								}

							}

						}

					}
				}

			}
		}

		return null;
	}

	/**
	 * 商品工程の担当者行を追加
	 *
	 * @return
	 */
	public Class<?> doAddProcessTantou() {

		ProcessRoundDto processRoundDto = this.selectedSalesCourseTicketsDetailsDtoItems
				.get(this.selectedSalesCourseTicketsDetailsDtoIndex).getProcessRoundDtoItems()
				.get(this.processRoundDtoIndex);

		ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto = processRoundDto
				.getReservationCourseTicketProcessChargeDtoItems()
				.get(this.reservationCourseTicketProcessChargeDtoIndex);

		ReservationCourseTicketProcessChargeDto addReservationCourseTicketProcessChargeDto = new ReservationCourseTicketProcessChargeDto();

		addReservationCourseTicketProcessChargeDto.setCompanyCd(reservationCourseTicketProcessChargeDto.getCompanyCd());
		addReservationCourseTicketProcessChargeDto.setOfficeCd(reservationCourseTicketProcessChargeDto.getOfficeCd());
		addReservationCourseTicketProcessChargeDto.setSalesCourseTicketsNo(reservationCourseTicketProcessChargeDto.getSalesCourseTicketsNo());
		addReservationCourseTicketProcessChargeDto.setSalesRoundNo(reservationCourseTicketProcessChargeDto.getSalesRoundNo());
		addReservationCourseTicketProcessChargeDto.setSalesCourseTicketsOfficeCd(reservationCourseTicketProcessChargeDto.getSalesCourseTicketsOfficeCd());
		addReservationCourseTicketProcessChargeDto.setSalesCourseTicketsTermId(reservationCourseTicketProcessChargeDto.getSalesCourseTicketsTermId());
		addReservationCourseTicketProcessChargeDto.setGoodsId(reservationCourseTicketProcessChargeDto.getGoodsId());
		addReservationCourseTicketProcessChargeDto.setProcessId(reservationCourseTicketProcessChargeDto.getProcessId());
		addReservationCourseTicketProcessChargeDto
				.setRpcMasterDispOrder(reservationCourseTicketProcessChargeDto.getRpcMasterDispOrder());
		addReservationCourseTicketProcessChargeDto
				.setRpcSaleProceeds(reservationCourseTicketProcessChargeDto.getRpcSaleProceeds());
		addReservationCourseTicketProcessChargeDto
				.setRpcMasterMoneyDivision(reservationCourseTicketProcessChargeDto.getRpcMasterMoneyDivision());
		addReservationCourseTicketProcessChargeDto
				.setRpcWorkPoint(reservationCourseTicketProcessChargeDto.getRpcWorkPoint());
		addReservationCourseTicketProcessChargeDto
				.setRpcMasterWorkPoint(reservationCourseTicketProcessChargeDto.getRpcMasterWorkPoint());
		addReservationCourseTicketProcessChargeDto
				.setRpcMasterMoneyDivisionKbn(reservationCourseTicketProcessChargeDto.getRpcMasterMoneyDivisionKbn());
		addReservationCourseTicketProcessChargeDto
				.setProcessName(reservationCourseTicketProcessChargeDto.getProcessName());
		addReservationCourseTicketProcessChargeDto
				.setRpcPowerFlg(reservationCourseTicketProcessChargeDto.isRpcPowerFlg());
		addReservationCourseTicketProcessChargeDto.setProcessHaUserId(null);
		addReservationCourseTicketProcessChargeDto.setProcessHaUserName(null);
		addReservationCourseTicketProcessChargeDto.setRpcPowerFlg(false);
		addReservationCourseTicketProcessChargeDto.setReservationCourseTicketProcessChargeNo(0);
		addReservationCourseTicketProcessChargeDto
				.setTreatmentTimeCourseTicketProcessDto(new TreatmentTimeCourseTicketProcessDto());

		this.selectedSalesCourseTicketsDetailsDtoItems.get(this.selectedSalesCourseTicketsDetailsDtoIndex)
				.getProcessRoundDtoItems().get(this.processRoundDtoIndex)
				.getReservationCourseTicketProcessChargeDtoItems().add(addReservationCourseTicketProcessChargeDto);

		// 工程の分配率を再計算
		hmma02816aLogic.setProcessCourseTicketDivision(
				processRoundDto.getReservationCourseTicketProcessChargeDtoItems(), processRoundDto.getProcessId(),
				processRoundDto.getMoneyDivision(), processRoundDto.getWorkPoint());

		return null;
	}

	/**
	 * 商品工程の担当者行を削除
	 *
	 * @return
	 */
	public Class<?> doSubProcessTantou() {

		ProcessRoundDto processRoundDto = this.selectedSalesCourseTicketsDetailsDtoItems
				.get(this.selectedSalesCourseTicketsDetailsDtoIndex).getProcessRoundDtoItems()
				.get(this.processRoundDtoIndex);

		// 分配余り付与スタッフならば最初の人に付ける
		if (processRoundDto.getReservationCourseTicketProcessChargeDtoItems()
				.get(this.reservationCourseTicketProcessChargeDtoIndex).isRpcPowerFlg()) {
			processRoundDto.getReservationCourseTicketProcessChargeDtoItems().get(0).setRpcPowerFlg(true);
		}
		processRoundDto.getReservationCourseTicketProcessChargeDtoItems()
				.remove(this.reservationCourseTicketProcessChargeDtoIndex);

		// 工程の分配率を再計算
		hmma02816aLogic.setProcessCourseTicketDivision(
				processRoundDto.getReservationCourseTicketProcessChargeDtoItems(), processRoundDto.getProcessId(),
				processRoundDto.getMoneyDivision(), processRoundDto.getWorkPoint());

		return null;
	}

	/**
	 * 分配余り付与するスタッフの変更
	 *
	 * @return
	 */
	public Class<?> doChangePowerFlg() {

		ProcessRoundDto processRoundDto = this.selectedSalesCourseTicketsDetailsDtoItems
				.get(this.selectedSalesCourseTicketsDetailsDtoIndex).getProcessRoundDtoItems()
				.get(this.processRoundDtoIndex);

		List<ReservationCourseTicketProcessChargeDto> reservationCourseTicketProcessChargeDtoList = processRoundDto
				.getReservationCourseTicketProcessChargeDtoItems();
		// 工程の担当者が一人しかいない場合は終了
		if (reservationCourseTicketProcessChargeDtoList.size() == 1) {
			reservationCourseTicketProcessChargeDtoList.get(this.reservationCourseTicketProcessChargeDtoIndex)
					.setRpcPowerFlg(true);
			return null;
		}

		// 工程内全員の分配余り付与をOFF
		for (ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto : reservationCourseTicketProcessChargeDtoList) {
			reservationCourseTicketProcessChargeDto.setRpcPowerFlg(false);

		}
		// チェックされたスタッフの分配余り付与をON
		reservationCourseTicketProcessChargeDtoList.get(this.reservationCourseTicketProcessChargeDtoIndex)
				.setRpcPowerFlg(true);

		// 工程の分配率を再計算
		hmma02816aLogic.setProcessCourseTicketDivision(
				processRoundDto.getReservationCourseTicketProcessChargeDtoItems(), processRoundDto.getProcessId(),
				processRoundDto.getMoneyDivision(), processRoundDto.getWorkPoint());

		return null;
	}

	/**
	 * 保存
	 *
	 * @return
	 */
	public Class<?> doUpdate02816a() {

		// ユーザIDが無ければ未選択にする
		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
			// 商品担当
			if (GrStr.isBlank(salesCourseTicketsDetailsDto.getSalesGoodsTantouId())) {
				salesCourseTicketsDetailsDto.setSalesGoodsTantouName(null);

				// メイン担当がいない場合にselectBoxの「選択してください」を選んだ
			} else if (SELECT_GOODS_TANTOU_LAVEL.equals(salesCourseTicketsDetailsDto.getSalesGoodsTantouId())) {
				salesCourseTicketsDetailsDto.setSalesGoodsTantouName(null);
				salesCourseTicketsDetailsDto.setSalesGoodsTantouId(null);
			}

			for (ProcessRoundDto processRoundDto : salesCourseTicketsDetailsDto.getProcessRoundDtoItems()) {
				for (ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto : processRoundDto
						.getReservationCourseTicketProcessChargeDtoItems()) {
					// 商品工程担当
					if (GrStr.isBlank(reservationCourseTicketProcessChargeDto.getProcessHaUserId())) {
						reservationCourseTicketProcessChargeDto.setProcessHaUserName(null);
						reservationCourseTicketProcessChargeDto.setRpcPowerFlg(false);
						reservationCourseTicketProcessChargeDto.setReservationCourseTicketProcessChargeNo(0);
					}
				}
			}
		}

		// 商品工程の担当者未設定チェック
		this.alertMessage = hmma02816aLogic
				.checkCourseTicketProcessTantou(this.selectedSalesCourseTicketsDetailsDtoItems);
		if (!GrStr.isBlank(this.alertMessage)) {
			this.alertMessageFlg = true;
			return null;
		}

		// メイン担当者が抜ける場合があるので補完
		if (GrStr.isBlank(this.tantouId) && !GrStr.isBlank(this.haUserId) && this.tantouIdItems != null
				&& this.tantouIdItems.size() > 0) {
			this.tantouId = this.haUserId;
			HansokuUserDto hansokuUserDto = hansokuUserDao.selectById(this.tantouIdItems.get(0).getCompanyCd(),
					this.tantouId);
			if (hansokuUserDto != null && !GrStr.isBlank(hansokuUserDto.getHaUserName())) {
				this.tantouName = hansokuUserDto.getHaUserName();
			}
		}

		// メイン担当者が商品担当者に設定されていない
		if (!GrStr.isBlank(this.tantouId)) {
			boolean mainExistsFlg = false;
			for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
				if (this.tantouId.equals(salesCourseTicketsDetailsDto.getSalesGoodsTantouId())) {
					mainExistsFlg = true;
					break;
				}
			}
			if (this.selectedSalesCourseTicketsDetailsDtoItems.size() > 0 && !mainExistsFlg) {
				this.alertMessage = "メイン担当者(" + this.tantouName
						+ ")が商品担当者として設定されていません。\n\nメイン担当者が1つ以上の商品を担当するように変更してください。";
				this.alertMessageFlg = true;
				return null;
			}
			// 商品の担当をメイン担当者に限定する対応
			if (GrStr.compareString(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null,
					"responsible.main.only"), HmConst.PARAM_ON)) {
				mainExistsFlg = false;
				for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
					if (!this.tantouId.equals(salesCourseTicketsDetailsDto.getSalesGoodsTantouId())) {
						mainExistsFlg = true;
						break;
					}
					for (ProcessRoundDto processRoundDto : salesCourseTicketsDetailsDto.getProcessRoundDtoItems()) {
						for (ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChardeDto : processRoundDto
								.getReservationCourseTicketProcessChargeDtoItems()) {
							if (reservationCourseTicketProcessChardeDto != null
									&& reservationCourseTicketProcessChardeDto.getProcessHaUserId() != null) {
								if (!this.tantouId
										.equals(reservationCourseTicketProcessChardeDto.getProcessHaUserId())) {
									mainExistsFlg = true;
									break;
								}
							}
						}
					}
				}
				if (this.selectedSalesCourseTicketsDetailsDtoItems.size() > 0 && mainExistsFlg) {
					this.alertMessage = "メイン担当者(" + this.tantouName
							+ ")以外の商品担当者が設定されています。\n\nメイン担当者のみが商品を担当するように変更してください。";
					this.alertMessageFlg = true;
					return null;
				}
			}
		}

		// 商品担当者の名前保存
		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
			if (salesCourseTicketsDetailsDto.getSalesGoodsTantouId() == null) {
				continue;
			}
			for (FormListDto formListDto : this.salesGoodsTantouIdItems) {
				if (formListDto.getValue() != null
						&& formListDto.getValue().equals(salesCourseTicketsDetailsDto.getSalesGoodsTantouId())) {
					salesCourseTicketsDetailsDto.setSalesGoodsTantouName(formListDto.getLabel());
					break;
				}
			}
		}

		// 商品工程担当者の名前保存
		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
			for (ProcessRoundDto processRoundDto : salesCourseTicketsDetailsDto.getProcessRoundDtoItems()) {
				for (ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto : processRoundDto
						.getReservationCourseTicketProcessChargeDtoItems()) {
					if (reservationCourseTicketProcessChargeDto.getProcessHaUserId() == null) {
						continue;
					}
					for (FormListDto formListDto : this.salesGoodsTantouIdItems) {
						if (formListDto.getValue()
								.equals(reservationCourseTicketProcessChargeDto.getProcessHaUserId())) {
							reservationCourseTicketProcessChargeDto.setProcessHaUserName(formListDto.getLabel());
							break;
						}
					}
				}
			}
		}

		// スタッフ毎の施術目安時間調整を設定
		this.hmma02816aLogic.setAdjustmentTimeTicket(this.selectedSalesCourseTicketsDetailsDtoItems,
				this.getHansokuUserDto().getCompanyCd());

		// 施術目安時間を取得
		Integer totalWorkingMinutes = 0;
		Calendar cal = null;
		Integer goodsWorkingHours;
		for (SalesCourseTicketsDetailsDto sctdDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
			cal = GrDate.cnvTimestamp2Calendar(sctdDto.getWorkingHours());
			goodsWorkingHours = ((cal.get(Calendar.HOUR_OF_DAY) * 60) + cal.get(Calendar.MINUTE))
					+ sctdDto.getAdjustmentTime();
			if (goodsWorkingHours < 0)
				goodsWorkingHours = 0;
			totalWorkingMinutes += goodsWorkingHours;
		}

		// サービスの施術時間合計を求める（コースチケット）
		if (this.selectedSalesCourseTicketsDetailsDtoItems != null) {
			for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
				if (salesCourseTicketsDetailsDto.getWorkingMins() != null) {
					totalWorkingMinutes += GrDate.TimestampToMinute(salesCourseTicketsDetailsDto.getWorkingMins());
				}
			}
		}

		if (totalWorkingMinutes > 0) {
			this.reservationEndTime = GrDate.addMinuteTimestamp(this.reservationStartTime, totalWorkingMinutes);
		}

//		//スタッフ毎の施術目安時間調整を設定、合計を取得
//		Integer adjustmentTimeTotal =
//			this.hmma02816aLogic.setAdjustmentTime(this.selectedSalesCourseTicketsDetailsDtoItems, this.getHansokuUserDto().getCompanyCd());
//		this.reservationEndTime = GrDate.addMinuteTimestamp(this.reservationEndTime, adjustmentTimeTotal);
//
//		if(this.reservationStartTime.compareTo(this.reservationEndTime) >= 0){
//			this.reservationEndTime = GrDate.addMinuteTimestamp(this.reservationStartTime, this.getResevationDefaultMinute());
//		}

		this.bkSalesCourseTicketsDetailsDtoItems = null;

		if (this.tentativeFlg) {
			// 仮予約
			return Hmma02817Page.class;
		} else {
			return Hmma02804Page.class;
		}
	}

	/**
	 * 戻る
	 *
	 * @return
	 */
	public Class<?> doBack() {
		// 担当者リストをバックアップから戻す
		this.selectedSalesCourseTicketsDetailsDtoItems = null;
		this.selectedSalesCourseTicketsDetailsDtoItems = this.bkSalesCourseTicketsDetailsDtoItems;
		if (this.tentativeFlg) {
			// 仮予約
			return Hmma02817Page.class;
		} else {
			return Hmma02804Page.class;
		}
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * スタッフ追加ボタンオンクリックイベント
	 * 
	 * @return
	 */
	public String getdoAddProcessTantouLinkOnclick() {
		return "scrollSaveSubmit('hmma02816aForm:selectedSalesCourseTicketsDetailsDtoItems:"
				+ this.selectedSalesCourseTicketsDetailsDtoIndex + ":processRoundDtoItems:" + this.processRoundDtoIndex
				+ ":reservationCourseTicketProcessChargeDtoItems:" + this.reservationCourseTicketProcessChargeDtoIndex
				+ ":doAddProcessTantou');";
	}

	/**
	 * スタッフ削除ボタンオンクリックイベント
	 * 
	 * @return
	 */
	public String getdoSubProcessTantouLinkOnclick() {
		return "scrollSaveSubmit('hmma02816aForm:selectedSalesCourseTicketsDetailsDtoItems:"
				+ this.selectedSalesCourseTicketsDetailsDtoIndex + ":processRoundDtoItems:" + this.processRoundDtoIndex
				+ ":reservationCourseTicketProcessChargeDtoItems:" + this.reservationCourseTicketProcessChargeDtoIndex
				+ ":doSubProcessTantou');";
	}

	/**
	 * 分配余り付与フラグオンクリックイベント
	 * 
	 * @return
	 */
	public String getRpcPowerFlgOnclick() {
		return "scrollSaveSubmit('hmma02816aForm:selectedSalesCourseTicketsDetailsDtoItems:"
				+ this.selectedSalesCourseTicketsDetailsDtoIndex + ":processRoundDtoItems:" + this.processRoundDtoIndex
				+ ":reservationCourseTicketProcessChargeDtoItems:" + this.reservationCourseTicketProcessChargeDtoIndex
				+ ":doChangePowerFlg');";
	}

	/**
	 * 工程名の表示切替
	 *
	 * @return
	 */
	public boolean isProcess() {

		if (this.reservationCourseTicketProcessChargeDtoIndex == 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 工程名のRowspan
	 * 
	 * @return
	 */
	public String getProcessRowspan() {

		List<ProcessRoundDto> processRoundDtoList = this.selectedSalesCourseTicketsDetailsDtoItems
				.get(this.selectedSalesCourseTicketsDetailsDtoIndex).getProcessRoundDtoItems();
		if (processRoundDtoList == null || processRoundDtoList.size() == 0) {
			return "1";
		}
		return String.valueOf(this.selectedSalesCourseTicketsDetailsDtoItems
				.get(this.selectedSalesCourseTicketsDetailsDtoIndex).getProcessRoundDtoItems()
				.get(this.processRoundDtoIndex).getReservationCourseTicketProcessChargeDtoItems().size());
	}

	/**
	 * 売上分配未登録
	 *
	 * @return
	 */
	public boolean isNullRpcSaleProceeds() {

		List<ProcessRoundDto> processRoundDtoList = this.selectedSalesCourseTicketsDetailsDtoItems
				.get(this.selectedSalesCourseTicketsDetailsDtoIndex).getProcessRoundDtoItems();
		if (processRoundDtoList == null || processRoundDtoList.size() == 0) {
			return true;
		}

		if (this.selectedSalesCourseTicketsDetailsDtoItems.get(this.selectedSalesCourseTicketsDetailsDtoIndex)
				.getProcessRoundDtoItems().get(this.processRoundDtoIndex)
				.getReservationCourseTicketProcessChargeDtoItems().get(reservationCourseTicketProcessChargeDtoIndex)
				.getRpcSaleProceeds() == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 作業ポイント未登録
	 *
	 * @return
	 */
	public boolean isNullRpcWorkPoint() {

		List<ProcessRoundDto> processRoundDtoList = this.selectedSalesCourseTicketsDetailsDtoItems
				.get(this.selectedSalesCourseTicketsDetailsDtoIndex).getProcessRoundDtoItems();
		if (processRoundDtoList == null || processRoundDtoList.size() == 0) {
			return true;
		}

		if (this.selectedSalesCourseTicketsDetailsDtoItems.get(this.selectedSalesCourseTicketsDetailsDtoIndex)
				.getProcessRoundDtoItems().get(this.processRoundDtoIndex)
				.getReservationCourseTicketProcessChargeDtoItems().get(reservationCourseTicketProcessChargeDtoIndex)
				.getRpcWorkPoint() == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 分配単位が円
	 *
	 * @return
	 */
	public boolean isDivisionYen() {

		List<ProcessRoundDto> processRoundDtoList = this.selectedSalesCourseTicketsDetailsDtoItems
				.get(this.selectedSalesCourseTicketsDetailsDtoIndex).getProcessRoundDtoItems();
		if (processRoundDtoList == null || processRoundDtoList.size() == 0) {
			return true;
		}

		if (this.selectedSalesCourseTicketsDetailsDtoItems.get(this.selectedSalesCourseTicketsDetailsDtoIndex)
				.getProcessRoundDtoItems().get(this.processRoundDtoIndex)
				.getReservationCourseTicketProcessChargeDtoItems().get(reservationCourseTicketProcessChargeDtoIndex)
				.getRpcMasterMoneyDivisionKbn() == 1) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 工程の最初
	 *
	 * @return
	 */
	public boolean isProcessIndex0() {

		if (this.reservationCourseTicketProcessChargeDtoIndex == 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 分配余り付与フラグの表示切替 スタッフが工程に一人なら非表示
	 *
	 * @return
	 */
	public boolean isDspPowerFlg() {

		ProcessRoundDto processRoundDto = this.selectedSalesCourseTicketsDetailsDtoItems
				.get(this.selectedSalesCourseTicketsDetailsDtoIndex).getProcessRoundDtoItems()
				.get(this.processRoundDtoIndex);

		if (processRoundDto.getReservationCourseTicketProcessChargeDtoItems().size() == 1) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 顧客 Icon スタイルクラス
	 * 
	 * @return クラス名
	 */
	public String geticoSexUSStyleClass() {
		// 性別判定
		if (GrStr.isBlank(this.kyaSex))
			return ICO_SEX_US_OTHER;
		else if (this.kyaSex.equals(HmConst.SEX_MAN))
			return ICO_SEX_US_MAN;
		else if (this.kyaSex.equals(HmConst.SEX_WOMAN))
			return ICO_SEX_US_WOMAN;

		return ICO_SEX_US_OTHER;
	}

	/**
	 * スタッフ Icon スタイルクラス
	 * 
	 * @return クラス名
	 */
	public String geticoSexEPStyleClass() {
		// 性別判定
		if (GrStr.isBlank(this.haUserSex))
			return ICO_SEX_EP_OTHER;
		else if (this.haUserSex.equals(HmConst.SEX_MAN))
			return ICO_SEX_EP_MAN;
		else if (this.haUserSex.equals(HmConst.SEX_WOMAN))
			return ICO_SEX_EP_WOMAN;

		return ICO_SEX_EP_OTHER;
	}

	/**
	 * ストップウォッチ スタイル
	 */
	public String getGchargeWdtMTModeStyle() {
		if (isMeasureTimeMode() == true) {
			return "width:235px; text-align:right;";
		} else {
			return "";
		}
	}

	/**
	 * ストップウォッチ スタイル
	 */
	public String getGnameWdtMTModeStyle() {
		if (isMeasureTimeMode() == true) {
			return "width:230px;";
		} else {
			return "";
		}
	}

	/**
	 * ストップウォッチが実行中かどうか
	 * 
	 * @return
	 */
	public boolean isTimerZikkou() {
		TreatmentTimeSalesCourseTicketDto treatmentTimeSalesCourseTicketDto = this.selectedSalesCourseTicketsDetailsDtoItems
				.get(this.selectedSalesCourseTicketsDetailsDtoIndex).getTreatmentTimeSalesCourseTicketDto();
		if (treatmentTimeSalesCourseTicketDto.isZikkouFlag()) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ストップウォッチが実行中かどうか(商品工程)
	 * 
	 * @return
	 */
	public boolean isGdsPrcTimerZikkou() {
		TreatmentTimeCourseTicketProcessDto treatmentTimeCourseTicketProcessDto = this.selectedSalesCourseTicketsDetailsDtoItems
				.get(this.selectedSalesCourseTicketsDetailsDtoIndex).getProcessRoundDtoItems()
				.get(this.processRoundDtoIndex).getReservationCourseTicketProcessChargeDtoItems()
				.get(reservationCourseTicketProcessChargeDtoIndex).getTreatmentTimeCourseTicketProcessDto();
		if (treatmentTimeCourseTicketProcessDto.isZikkouFlag()) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ストップウォッチスタート時の処理
	 * 
	 * @return
	 */
	public Class<?> doStopWatchStart() {
		TreatmentTimeSalesCourseTicketDto treatmentTimeSalesCourseTicketDto = this.selectedSalesCourseTicketsDetailsDtoItems
				.get(this.selectedSalesCourseTicketsDetailsDtoIndex).getTreatmentTimeSalesCourseTicketDto();
		// タイマーの実行フラグを切替え(スタート)
		treatmentTimeSalesCourseTicketDto.setZikkouFlag(true);
		// タイマーの開始時刻として現在時刻を設定(ミリ秒以下切り捨て)
		treatmentTimeSalesCourseTicketDto
				.setTreatmentStartTime(GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "MILLISECOND"));

		return null;
	}

	/**
	 * ストップウォッチストップ時の処理
	 * 
	 * @return
	 */
	public Class<?> doStopWatchStop() {
		TreatmentTimeSalesCourseTicketDto treatmentTimeSalesCourseTicketDto = this.selectedSalesCourseTicketsDetailsDtoItems
				.get(this.selectedSalesCourseTicketsDetailsDtoIndex).getTreatmentTimeSalesCourseTicketDto();
		treatmentTimeSalesCourseTicketDto.setZikkouFlag(false);

		// スタート時刻を取得
		Timestamp startTime = treatmentTimeSalesCourseTicketDto.getTreatmentStartTime();
		// 現在時間の設定(ミリ秒以下切り捨て)
		Timestamp nowTime = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "MILLISECOND");
		// 差の計算のためにミリ秒へ変換
		long startTimeMs = startTime.getTime();
		long nowTimeMs = nowTime.getTime();
		long treatmentTimeMs = 0;
		// 測定施術時間の登録があればミリ秒で取得する
		if (treatmentTimeSalesCourseTicketDto.getTreatmentTime() != null) {
			treatmentTimeMs = treatmentTimeSalesCourseTicketDto.getTreatmentTime().getTime();
		}
		// 経過時間を秒数として設定
		int timeDiff = (int) ((nowTimeMs - startTimeMs + treatmentTimeMs) / (1000));
		// Timestamp(0)を起点として測定時間として設定
		treatmentTimeSalesCourseTicketDto.setTreatmentTime(GrDate.addSecondTimestamp(new Timestamp(0), timeDiff));

		return null;
	}

	/**
	 * ストップウォッチリセット時の処理
	 * 
	 * @return
	 */
	public Class<?> doStopWatchReset() {
		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = this.selectedSalesCourseTicketsDetailsDtoItems
				.get(this.selectedSalesCourseTicketsDetailsDtoIndex);
		TreatmentTimeSalesCourseTicketDto treatmentTimeSalesCourseTicketDto = salesCourseTicketsDetailsDto
				.getTreatmentTimeSalesCourseTicketDto();
		// 一部を初期化
		treatmentTimeSalesCourseTicketDto.setTreatmentTime(null);
		treatmentTimeSalesCourseTicketDto.setTreatmentStartTime(null);
		salesCourseTicketsDetailsDto.setDispTreatmentTime(null);
		treatmentTimeSalesCourseTicketDto.setZikkouFlag(false);
		return null;
	}

	/**
	 * ストップウォッチスタート時の処理(商品工程)
	 * 
	 * @return
	 */
	public Class<?> doGdsPrcStopWatchStart() {
		TreatmentTimeCourseTicketProcessDto treatmentTimeCourseTicketProcessDto = this.selectedSalesCourseTicketsDetailsDtoItems
				.get(this.selectedSalesCourseTicketsDetailsDtoIndex).getProcessRoundDtoItems()
				.get(this.processRoundDtoIndex).getReservationCourseTicketProcessChargeDtoItems()
				.get(reservationCourseTicketProcessChargeDtoIndex).getTreatmentTimeCourseTicketProcessDto();
		// タイマーの実行フラグを切替え(スタート)
		treatmentTimeCourseTicketProcessDto.setZikkouFlag(true);
		// タイマーの開始時刻として現在時刻を設定(ミリ秒以下切り捨て)
		treatmentTimeCourseTicketProcessDto
				.setTreatmentStartTime(GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "MILLISECOND"));

		return null;
	}

	/**
	 * ストップウォッチストップ時の処理(商品工程)
	 * 
	 * @return
	 */
	public Class<?> doGdsPrcStopWatchStop() {
		TreatmentTimeCourseTicketProcessDto treatmentTimeCourseTicketProcessDto = this.selectedSalesCourseTicketsDetailsDtoItems
				.get(this.selectedSalesCourseTicketsDetailsDtoIndex).getProcessRoundDtoItems()
				.get(this.processRoundDtoIndex).getReservationCourseTicketProcessChargeDtoItems()
				.get(reservationCourseTicketProcessChargeDtoIndex).getTreatmentTimeCourseTicketProcessDto();
		treatmentTimeCourseTicketProcessDto.setZikkouFlag(false);

		// スタート時刻を取得
		Timestamp startTime = treatmentTimeCourseTicketProcessDto.getTreatmentStartTime();
		// 現在時間の設定(ミリ秒以下切り捨て)
		Timestamp nowTime = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "MILLISECOND");
		// 差の計算のためにミリ秒へ変換
		long startTimeMs = startTime.getTime();
		long nowTimeMs = nowTime.getTime();
		long treatmentTimeMs = 0;
		// 測定施術時間の登録があればミリ秒で取得する
		if (treatmentTimeCourseTicketProcessDto.getTreatmentTime() != null) {
			treatmentTimeMs = treatmentTimeCourseTicketProcessDto.getTreatmentTime().getTime();
		}
		// 経過時間を秒数として設定
		int timeDiff = (int) ((nowTimeMs - startTimeMs + treatmentTimeMs) / (1000));
		// Timestamp(0)を起点として測定時間として設定
		treatmentTimeCourseTicketProcessDto.setTreatmentTime(GrDate.addSecondTimestamp(new Timestamp(0), timeDiff));

		return null;
	}

	/**
	 * ストップウォッチリセット時の処理(商品工程)
	 * 
	 * @return
	 */
	public Class<?> doGdsPrcStopWatchReset() {
		ReservationCourseTicketProcessChargeDto reservationCourseTicketProcessChargeDto = this.selectedSalesCourseTicketsDetailsDtoItems
				.get(this.selectedSalesCourseTicketsDetailsDtoIndex).getProcessRoundDtoItems()
				.get(this.processRoundDtoIndex).getReservationCourseTicketProcessChargeDtoItems()
				.get(reservationCourseTicketProcessChargeDtoIndex);
		TreatmentTimeCourseTicketProcessDto treatmentTimeCourseTicketProcessDto = reservationCourseTicketProcessChargeDto
				.getTreatmentTimeCourseTicketProcessDto();
		// 一部を初期化
		treatmentTimeCourseTicketProcessDto.setTreatmentTime(null);
		treatmentTimeCourseTicketProcessDto.setTreatmentStartTime(null);
		reservationCourseTicketProcessChargeDto.setDispTreatmentTime(null);
		treatmentTimeCourseTicketProcessDto.setZikkouFlag(false);
		return null;
	}

	/**
	 * ストップウォッチスタートクリックイベント
	 * 
	 * @return
	 */
	public String getdoStopWatchStartLinkOnclick() {
		return "scrollSaveSubmit('hmma02816aForm:selectedSalesCourseTicketsDetailsDtoItems:"
				+ this.selectedSalesCourseTicketsDetailsDtoIndex + ":doStopWatchStart');";
	}

	/**
	 * ストップウォッチストップクリックイベント
	 * 
	 * @return
	 */
	public String getdoStopWatchStopLinkOnclick() {
		return "scrollSaveSubmit('hmma02816aForm:selectedSalesCourseTicketsDetailsDtoItems:"
				+ this.selectedSalesCourseTicketsDetailsDtoIndex + ":doStopWatchStop');";
	}

	/**
	 * ストップウォッチリセットクリックイベント
	 * 
	 * @return
	 */
	public String getdoStopWatchResetLinkOnclick() {
		return "scrollSaveSubmit('hmma02816aForm:selectedSalesCourseTicketsDetailsDtoItems:"
				+ this.selectedSalesCourseTicketsDetailsDtoIndex + ":doStopWatchReset');";
	}

	/**
	 * ストップウォッチスタートクリックイベント(商品工程)
	 * 
	 * @return
	 */
	public String getdoGdsPrcStopWatchStartLinkOnclick() {
		return "scrollSaveSubmit('hmma02816aForm:selectedSalesCourseTicketsDetailsDtoItems:"
				+ this.selectedSalesCourseTicketsDetailsDtoIndex + ":processRoundDtoItems:" + this.processRoundDtoIndex
				+ ":reservationCourseTicketProcessChargeDtoItems:" + this.reservationCourseTicketProcessChargeDtoIndex
				+ ":doGdsPrcStopWatchStart');";
	}

	/**
	 * ストップウォッチストップクリックイベント(商品工程)
	 * 
	 * @return
	 */
	public String getdoGdsPrcStopWatchStopLinkOnclick() {
		return "scrollSaveSubmit('hmma02816aForm:selectedSalesCourseTicketsDetailsDtoItems:"
				+ this.selectedSalesCourseTicketsDetailsDtoIndex + ":processRoundDtoItems:" + this.processRoundDtoIndex
				+ ":reservationCourseTicketProcessChargeDtoItems:" + this.reservationCourseTicketProcessChargeDtoIndex
				+ ":doGdsPrcStopWatchStop');";
	}

	/**
	 * ストップウォッチリセットクリックイベント(商品工程)
	 * 
	 * @return
	 */
	public String getdoGdsPrcStopWatchResetLinkOnclick() {
		return "scrollSaveSubmit('hmma02816aForm:selectedSalesCourseTicketsDetailsDtoItems:"
				+ this.selectedSalesCourseTicketsDetailsDtoIndex + ":processRoundDtoItems:" + this.processRoundDtoIndex
				+ ":reservationCourseTicketProcessChargeDtoItems:" + this.reservationCourseTicketProcessChargeDtoIndex
				+ ":doGdsPrcStopWatchReset');";
	}

	/**
	 * リセットボタンの表示切替え
	 * 
	 * @return
	 */
	public boolean isResetActivity() {
		TreatmentTimeSalesCourseTicketDto treatmentTimeSalesCourseTicketDto = this.selectedSalesCourseTicketsDetailsDtoItems
				.get(this.selectedSalesCourseTicketsDetailsDtoIndex).getTreatmentTimeSalesCourseTicketDto();
		if (treatmentTimeSalesCourseTicketDto.getTreatmentStartTime() != null
				|| treatmentTimeSalesCourseTicketDto.getTreatmentTime() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * リセットボタンの表示切替え
	 * 
	 * @return
	 */
	public boolean isGdsPrcResetActivity() {
		TreatmentTimeCourseTicketProcessDto treatmentTimeCourseTicketProcessDto = this.selectedSalesCourseTicketsDetailsDtoItems
				.get(this.selectedSalesCourseTicketsDetailsDtoIndex).getProcessRoundDtoItems()
				.get(this.processRoundDtoIndex).getReservationCourseTicketProcessChargeDtoItems()
				.get(reservationCourseTicketProcessChargeDtoIndex).getTreatmentTimeCourseTicketProcessDto();
		if (treatmentTimeCourseTicketProcessDto.getTreatmentStartTime() != null
				|| treatmentTimeCourseTicketProcessDto.getTreatmentTime() != null) {
			return true;
		} else {
			return false;
		}
	}
}