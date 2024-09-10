package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HirePurchaseDao;
import jp.co.groony.hm.dao.HirePurchaseDetailsDao;
import jp.co.groony.hm.dao.PointAddAddDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.hm.dao.SalesDetailsTaxDao;
import jp.co.groony.hm.dao.SalesGroupDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeePaymentDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeTicketsDao;
import jp.co.groony.hm.dao.SalesStaffDao;
import jp.co.groony.hm.dao.SalesStaffTaxDao;
import jp.co.groony.hm.dao.SalesTaxDao;
import jp.co.groony.hm.dao.SequenceDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HirePurchaseDetailsDto;
import jp.co.groony.hm.dto.HirePurchaseDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PointAddAddDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesDetailsTaxDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.SalesGroupDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;
import jp.co.groony.hm.dto.SalesStaffDto;
import jp.co.groony.hm.dto.SalesStaffTaxDto;
import jp.co.groony.hm.dto.SalesTaxDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

public class Hmma024E9Logic extends Hmma024Logic {

	/**
	 * 購入済月会費商品支払TBL DAO
	 */
	public SalesMonthlyMembershipFeePaymentDao salesMonthlyMembershipFeePaymentDao;

	/**
	 * スタッフ売上 DAO
	 */
	public SalesStaffDao salesStaffDao;

	/**
	 * 売上スタッフ消費税TBL DAO
	 */
	public SalesStaffTaxDao salesStaffTaxDao;

	/**
	 * 販売済みコースチケット詳細 DAO
	 */
	public SalesMonthlyMembershipFeeTicketsDao salesMonthlyMembershipFeeTicketsDao;

	/**
	 * 売上テーブルDAO
	 */
	public SalesDao salesDao;

	/**
	 * 売上消費税DAO
	 */
	public SalesTaxDao salesTaxDao;

	/**
	 * 売上明細DAO
	 */
	public SalesDetailsDao salesDetailsDao;

	/**
	 * 売上明細消費税DAO
	 */
	public SalesDetailsTaxDao salesDetailsTaxDao;

	/**
	 * 売上グループDao
	 */
	public SalesGroupDao salesGroupDao;

	/**
	 * 分割払DAO
	 */
	public HirePurchaseDao hirePurchaseDao;
	/**
	 * 売掛金支払履歴DAO
	 */
	public HirePurchaseDetailsDao hirePurchaseDetailsDao;

	/**
	 * ポイント付与DAO
	 */
	public PointAddAddDao pointAddAddDao;

	/**
	 * シーケンスDAO
	 */
	public SequenceDao sequenceDao;

	/**
	 * 売上店舗を取得
	 * 
	 * @return
	 */
	public List<FormListDto> getSalesStoresNames(final Hmma024E9Page page) {
		List<OfficeDto> office = page.officeDao.selectByCoCd(page.getHansokuUserDto().getCompanyCd());
		ArrayList<FormListDto> ofclist = new ArrayList<FormListDto>();
		for (OfficeDto ofc : office) {
			ofclist.add(new FormListDto(ofc.getOfName(), String.valueOf(ofc.getOfficeCd())));
		}
		return ofclist;
	}

	/**
	 * count by sales
	 * 
	 * @return
	 */
	public int selectSalesMonthlyMembershipFeePaymentCnt(final Hmma024E9Page page) {
		return salesMonthlyMembershipFeePaymentDao.selCntBySales(page.getHansokuUserDto().getCompanyCd(),
				page.searchKaiinNo, page.searchKyaName, page.searchPaymentMethod024E9, page.searchSalesStores024E9,
				page.searchGoodsName024E9, page.searchSalesPostingStartDate, page.searchSalesPostingEndDate);
	}

	/**
	 * Get SalesMonthlyMembershipFeePayment List
	 * 
	 * @return
	 */
	public List<SalesMonthlyMembershipFeePaymentDto> selectSalesMonthlyMemebershipFeePayment(final Hmma024E9Page page) {
		return salesMonthlyMembershipFeePaymentDao.searchSales(page.getHansokuUserDto().getCompanyCd(),
				page.sortType024E9, page.searchKaiinNo, page.searchKyaName, page.searchPaymentMethod024E9,
				page.searchSalesStores024E9, page.searchGoodsName024E9, page.searchSalesPostingStartDate,
				page.searchSalesPostingEndDate, (page.dispCntFrom - 1), (page.dispCntTo - page.dispCntFrom + 1));
	}

	/**
	 * delete_flag メソッドを更新する
	 */
	public int updateMonthlyMembership(
			final List<SalesMonthlyMembershipFeePaymentDto> salesMonthlyMembershipFeePaymentItems, final Hmma024E9Page page) {
		int delCnt = 0;

		if (salesMonthlyMembershipFeePaymentItems != null) {
			for (SalesMonthlyMembershipFeePaymentDto salesMonthlyMembershipFeePaymentDto : salesMonthlyMembershipFeePaymentItems) {
				if (true == salesMonthlyMembershipFeePaymentDto.isDeleteFlg()) {

					SalesDto sales = new SalesDto();
					// SalesDtoにデータを挿入する
					insertSales(sales, salesMonthlyMembershipFeePaymentDto, page);

					SalesTaxDto salesTax = new SalesTaxDto();
					// SalesTaxDtoにデータを挿入する
					insertSalesTax(salesTax, salesMonthlyMembershipFeePaymentDto, page);

					SalesDetailsDto salesDetails = new SalesDetailsDto();
					// SalesDetailsDtoにデータを挿入する
					insertSalesDetails(salesDetails, salesMonthlyMembershipFeePaymentDto, page);

					SalesDetailsTaxDto salesDetailsTax = new SalesDetailsTaxDto();
					// SalesDetailsTaxDtoにデータを挿入する
					insertSalesDetailsTax(salesDetailsTax, salesMonthlyMembershipFeePaymentDto, page);

					SalesStaffDto salesStaff = new SalesStaffDto();
					// SalesStaffDtoにデータを挿入する
					insertSalesStaff(salesStaff, salesMonthlyMembershipFeePaymentDto, page);

					SalesStaffTaxDto salesStaffTax = new SalesStaffTaxDto();
					// SalesStaffTaxDtoにデータを挿入する
					insertSalesStaffTax(salesStaffTax, salesMonthlyMembershipFeePaymentDto, page);

					PointAddAddDto pointAddAdd = new PointAddAddDto();
					// PointAddAddDtoにデータを挿入する
					insertPointAddAdd(pointAddAdd, salesMonthlyMembershipFeePaymentDto, page);

					SalesGroupDto salesGroup = new SalesGroupDto();
					// SalesGroupDtoにデータを挿入する
					insertSalesGroup(salesGroup, salesMonthlyMembershipFeePaymentDto, page);

					HirePurchaseDto hirePurchase = new HirePurchaseDto();
					// HirePurchaseDtoにデータを挿入する
					insertHirePurchase(hirePurchase, salesMonthlyMembershipFeePaymentDto, page);

					// HirePurchaseDetailsDtoにデータを挿入する
					HirePurchaseDetailsDto hirePurchaseDetails = new HirePurchaseDetailsDto();
					// HirePurchaseDetailsDtoにデータを挿入する
					insertHirePurchaseDetails(hirePurchaseDetails, salesMonthlyMembershipFeePaymentDto, page);

					// データをテーブルごとに入力する
					insertInDAO(sales, salesTax, salesDetails, salesDetailsTax, salesStaff, salesStaffTax, salesGroup,
							hirePurchaseDetails, hirePurchase, pointAddAdd);

					// 月額チケットの解約時に販売された月会費チケットの累計。
					Integer smmftcount = salesMonthlyMembershipFeeTicketsDao.smmftCountSmmfp(
							salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
							salesMonthlyMembershipFeePaymentDto.getOfficeCd(),
							salesMonthlyMembershipFeePaymentDto.getTermId(),
							salesMonthlyMembershipFeePaymentDto.getSmmfgNo(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpNo(),
							salesMonthlyMembershipFeePaymentDto.getRegistKbn());
					if (smmftcount > 0) {
						// 月額会員の解約時に販売月額会員券を削除する。
						salesMonthlyMembershipFeeTicketsDao.updateDeleteFlagSmmft(
								salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
								salesMonthlyMembershipFeePaymentDto.getOfficeCd(),
								salesMonthlyMembershipFeePaymentDto.getTermId(),
								salesMonthlyMembershipFeePaymentDto.getSmmfgNo(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpNo(),
								salesMonthlyMembershipFeePaymentDto.getRegistKbn());
					}
					try {
						salesMonthlyMembershipFeePaymentDto.setDeleteFlg(true);
						salesMonthlyMembershipFeePaymentDto.setCancelProcDate(GrDate.getSysDate());
						salesMonthlyMembershipFeePaymentDto.setCancelProcOfficeCd(sales.getOfficeCd());
						salesMonthlyMembershipFeePaymentDto.setCancelProcTermId(HmConst.POS_SERVER_TERM_ID);
						salesMonthlyMembershipFeePaymentDto.setCancelProcSalesNo(sales.getSalesNo());
						this.salesMonthlyMembershipFeePaymentDao.update(salesMonthlyMembershipFeePaymentDto);
						delCnt++;
					} catch (NotSingleRowUpdatedRuntimeException e) {
						delCnt = 0; // 初期化
						List<Object> olist = new ArrayList<Object>();
						String ticket = salesMonthlyMembershipFeePaymentDto.getGoodsName();
						// 顧客名
						if (!GrStr.isBlank(salesMonthlyMembershipFeePaymentDto.getKyaName())) {
							ticket += "[顧客名=" + salesMonthlyMembershipFeePaymentDto.getKyaName() + "]";
						}
						// 売上計上日
						if (null != salesMonthlyMembershipFeePaymentDto.getSalesPostingDate()) {
							ticket += "[売上計上日=" + salesMonthlyMembershipFeePaymentDto.getSalesPostingDate() + "]";
						}
						olist.add(ticket);
						throw new SRuntimeException("Wapp0007", olist.toArray());
					}
				}
			}
		}
		return delCnt;
	}

	/**
	 * sales挿入データ
	 *
	 * @param sales
	 * @param salesMonthlyMembershipFeePaymentDto
	 * @return SalesDto
	 */
	private SalesDto insertSales(SalesDto sales,
			SalesMonthlyMembershipFeePaymentDto salesMonthlyMembershipFeePaymentDto, Hmma024E9Page page) {
		// 月額チケットを解約した場合の累計販売枚数です。
		Integer scount = salesDao.salesCountSmmfp(salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo());
		if (scount > 0) {
			SalesDto salesDto = salesDao.selectById(salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo());

			// Inserting reverse entry for sales table when cancel the Monthly ticket
			sales.setCompanyCd(salesDto.getCompanyCd());
			sales.setOfficeCd(salesDto.getOfficeCd());
			sales.setSalTermId(HmConst.POS_SERVER_TERM_ID);
			sales.setSalSalesDate(GrDate.getSysTimestamp());
			sales.setSalWeekCd(salesDto.getSalWeekCd());
			sales.setSalConsumerKbn(salesDto.getSalConsumerKbn());
			sales.setSalKaiinNo(salesDto.getSalKaiinNo());
			sales.setSalHeadCount(-salesDto.getSalHeadCount());
			sales.setSalDouki(salesDto.getSalDouki());
			sales.setSalSaleFlg(false);
			sales.setSalHaUserId(salesDto.getSalHaUserId());
			sales.setSalConsumptionTaxRate(salesDto.getSalConsumptionTaxRate());
			sales.setSalSubtotal(-salesDto.getSalSubtotal());
			sales.setSalDiscountKbn(null);
			sales.setSalDiscountPrice(0);
			sales.setSalDiscountPercent(0);
			sales.setSalDiscount(0);
			sales.setSalDiscountCoupon(0);
			sales.setSalDepositCash(-salesDto.getSalDepositCash());
			sales.setSalDepositCredit(0);
			sales.setSalDepositTicket(0);
			sales.setSalUsePoint(0);
			sales.setSalTotal(-salesDto.getSalTotal());
			sales.setSalChange(0);
			sales.setSalAccrualPoint(salesDto.getSalAccrualPoint());
			sales.setSalTotalPoint(salesDto.getSalAccrualPoint());
			sales.setSalReturnedFlg("0");
			sales.setSalReturnedOfficeCd(salesDto.getOfficeCd());
			sales.setSalReturnedTermId(salesDto.getSalTermId());
			sales.setSalReturnedResheetNo(salesDto.getSalesNo());
			sales.setSalPointActive(salesDto.getSalPointActive());
			sales.setSalPointCashKbn(salesDto.getSalPointCashKbn());
			sales.setSalPointCreditKbn(salesDto.getSalPointCreditKbn());
			sales.setSalPointTicketKbn(salesDto.getSalPointTicketKbn());
			sales.setSalPointPointKbn(salesDto.getSalPointPointKbn());
			sales.setSalPointDiscountKbn(salesDto.getSalPointDiscountKbn());
			sales.setSalPointCouponKbn(salesDto.getSalPointCouponKbn());
			sales.setSalPointTarget(salesDto.getSalPointTarget());
			sales.setSalPointCreateKbn(salesDto.getSalPointCreateKbn());
			sales.setSalPointCreatePrice(salesDto.getSalPointCreatePrice());
			sales.setSalPointCreatePercent(salesDto.getSalPointCreatePercent());
			sales.setRegUser(page.getHansokuUserDto().getHaUserId());
			sales.setRegDate(GrDate.getSysTimestamp());
			sales.setUpdUser(page.getHansokuUserDto().getHaUserId());
			sales.setTimestamp(GrDate.getSysTimestamp());
			if (salesDto.getSalGoodsDiscountSubtotal() != null) {
				sales.setSalGoodsDiscountSubtotal(-salesDto.getSalGoodsDiscountSubtotal());
			}
			sales.setSalHaUserName(salesDto.getSalHaUserName());
			sales.setSalKyaName(salesDto.getSalKyaName());
			sales.setSalKyaTantouCd(salesDto.getSalKyaTantouCd());
			sales.setSalKyaTantouName(salesDto.getSalKyaTantouName());
			sales.setSalOpenDate(salesDto.getSalOpenDate());
			// 売上データシーケンスカレント取得
			sales.setSalGroupNo(sequenceDao.getNextvalSalesSalGroupNoSeq());
			sales.setSalNominateFlg(false);
			sales.setSalGoodsSubtotal(-salesDto.getSalGoodsSubtotal());
			sales.setSalReturnedOpenDate(GrDate.getSysDate());
			sales.setSalTticketChangeKbn(salesDto.getSalTticketChangeKbn());
			sales.setSalOfficeVisitCnt(1);
			sales.setSalSalesTrendTotalFlg(false);
			sales.setSalPointVisit(salesDto.getSalPointVisit());
			sales.setSalPointConsumptionTaxKbn(false);
			sales.setSalSaleProceeds(-salesDto.getSalSaleProceeds());
			sales.setSalSaleProceedsCash(-salesDto.getSalSaleProceedsCash());
			sales.setSalSaleProceedsCredit(0);
			sales.setSalSaleProceedsTicket(0);
			sales.setSalSaleProceedsReceivable(-salesDto.getSalSaleProceedsReceivable());
			sales.setSalDiscountAll(0);
			sales.setSalDiscountGoods(0);
			sales.setSalDiscountCouponGoods(0);
			sales.setSalUseCharge(0);
			sales.setSalDiscountTicketSales(0);
			sales.setSalDiscountTicketGoods(0);
			sales.setSalCompanySalesFlag(false);
			sales.setSalReceivable(-salesDto.getSalReceivable());
			sales.setSalPointReceivableKbn(false);
			sales.setSalConsumptionTax(-salesDto.getSalConsumptionTax());
			sales.setSalPointSpecialDiscountKbn(false);
			sales.setSalMemo(null);
			sales.setSalKumikyakuPayerKaiinNo(null);
			sales.setSalSaleProceedsTaxfree(0);
			sales.setSalKmDiscountPrice(0);
			sales.setSalKmDiscountPercent(0);
			sales.setSalDiscountKm(0);
			if (salesDto.getSalInConsumptionPrice() != null) {
				sales.setSalInConsumptionPrice(-salesDto.getSalInConsumptionPrice());
			}
			if (salesDto.getSalInConsumptionTax() != null) {
				sales.setSalInConsumptionTax(-salesDto.getSalInConsumptionTax());
			}
			sales.setSalExConsumptionPrice(0);
			sales.setSalExConsumptionTax(0);
			sales.setSalPointKmKbn(true);
			sales.setSalDepositRemittance(0);
			sales.setSalDepositTransfer(0);
			sales.setSalDepositChange(0);
			sales.setMinusSalesFlg(false);
			sales.setSalesTicketsKbn(2);
			sales.setSalDiscountTicketSales(salesDto.getSalDiscountTicketSales());
			sales.setSalDiscountTicketGoods(salesDto.getSalDiscountTicketGoods());
			sales.setSalPointDiscountTicketKbn(true);
			sales.setIntroductionFlag(true);
			sales.setSalPointDenominationFlag(false);
			sales.setSalPointCreateCashPercent(salesDto.getSalPointCreateCashPercent());
			sales.setSalPointCreateCreditPercent(salesDto.getSalPointCreateCreditPercent());
			sales.setSalPointCreateTicketPercent(salesDto.getSalPointCreateTicketPercent());
			sales.setSalPointCreatePointPercent(salesDto.getSalPointCreatePointPercent());
			sales.setSalPointCreateReceivablePercent(salesDto.getSalPointCreateReceivablePercent());
			sales.setSalPointCreateCashPrice(salesDto.getSalPointCreateCashPrice());
			sales.setSalPointCreateCreditPrice(salesDto.getSalPointCreateCreditPrice());
			sales.setSalPointCreateTicketPrice(salesDto.getSalPointCreateTicketPrice());
			sales.setSalPointCreatePointPrice(salesDto.getSalPointCreatePointPrice());
			sales.setSalPointCreateReceivablePrice(salesDto.getSalPointCreateReceivablePrice());
		}
		return sales;
	}

	/**
	 * SalesDetailsDtoにデータを挿入する
	 *
	 * @param salesDetails
	 * @param salesMonthlyMembershipFeePaymentDto
	 * @return SalesDetailsDto
	 */
	private SalesDetailsDto insertSalesDetails(SalesDetailsDto salesDetails,
			SalesMonthlyMembershipFeePaymentDto salesMonthlyMembershipFeePaymentDto, final Hmma024E9Page page) {
		// 月額チケットを解約した場合の販売明細の集計です。
		Integer sdcount = salesDetailsDao.countSalesDatailsSmmfp(salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo());
		if (sdcount > 0) {
			// 月額券の解約時の販売明細の削除。
			SalesDetailsDto salesDetailsDto = salesDetailsDao.selectById(
					salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo());

			// Inserting reverse entry for salesDetails table when cancel the Monthly ticket
			salesDetails.setCompanyCd(salesDetailsDto.getCompanyCd());
			salesDetails.setOfficeCd(salesDetailsDto.getOfficeCd());
			salesDetails.setSadTermId(HmConst.POS_SERVER_TERM_ID);
			salesDetails.setSadAmount(-salesDetailsDto.getSadAmount());
			salesDetails.setSadGoodsPrice(salesDetailsDto.getSadGoodsPrice());
			salesDetails.setSadDiscountKbn(null);
			salesDetails.setSadDiscountPrice(0);
			salesDetails.setSadDiscountPercent(0);
			salesDetails.setSadDiscount(0);
			salesDetails.setSadDiscountCoupon(0);
			salesDetails.setSadDiscountCouponAmount(0);
			salesDetails.setSadPointKbn("0");
			salesDetails.setSadManualPoint(0);
			salesDetails.setRegUser(page.getHansokuUserDto().getHaUserId());
			salesDetails.setRegDate(GrDate.getSysTimestamp());
			salesDetails.setUpdUser(page.getHansokuUserDto().getHaUserId());
			salesDetails.setTimestamp(GrDate.getSysTimestamp());
			salesDetails.setSadGoodsId(salesDetailsDto.getSadGoodsId());
			if (salesDetailsDto.getSadGoodsPrice() != null) {
				salesDetails.setSadGoodsTotal(-salesDetailsDto.getSadGoodsTotal());
			}
			salesDetails.setSadGoodsName(salesDetailsDto.getSadGoodsName());
			salesDetails.setSadGoodsGroup(salesDetailsDto.getSadGoodsGroup());
			salesDetails.setSadOtherGoodsNo(salesDetailsDto.getSadOtherGoodsNo());
			salesDetails.setSadOpenDate(salesDetailsDto.getSadOpenDate());
			salesDetails.setSadSalesKbn(salesDetailsDto.getSadSalesKbn());
			salesDetails.setSadTicketKbn(salesDetailsDto.getSadTicketKbn());
			salesDetails.setSadSaleProceeds(-salesDetailsDto.getSadSaleProceeds());
			salesDetails.setSadSaleProceedsCash(-salesDetailsDto.getSadSaleProceedsCash());
			salesDetails.setSadSaleProceedsCredit(0);
			salesDetails.setSadSaleProceedsTicket(0);
			salesDetails.setSadSaleProceedsReceivable(-salesDetailsDto.getSadSaleProceedsReceivable());
			salesDetails.setSadUsePoint(0);
			salesDetails.setSadDiscountAll(0);
			salesDetails.setSadDiscountSales(0);
			salesDetails.setSadDiscountCouponSales(0);
			salesDetails.setSadUseCharge(0);
			salesDetails.setSadReceivable(-salesDetailsDto.getSadReceivable());
			salesDetails.setSadWorkingMins(null);
			salesDetails.setSalesGoodsTantouId(salesDetailsDto.getSalesGoodsTantouId());
			salesDetails.setSalesGoodsTantouName(salesDetailsDto.getSalesGoodsTantouName());
			salesDetails.setSalesPriceInputFlg(false);
			salesDetails.setReservationSalesGoodsPrice(salesDetailsDto.getReservationSalesGoodsPrice());
			salesDetails.setSadUsePremium(0);
			salesDetails.setSadDeductPremium(0);
			salesDetails.setSadDeductTaxPremium(0);
			salesDetails.setSadDiscountKm(0);
			salesDetails.setSadDiscountTicketSales(0);
			salesDetails.setSadDiscountTicketGoods(0);
			salesDetails.setTicketsMaxFlag(false);
		}
		return salesDetails;
	}

	/**
	 * SalesTaxDtoにデータを挿入する
	 *
	 * @param salesTax
	 * @return salesMonthlyMembershipFeePaymentDto
	 * @return SalesTaxDto
	 */
	private SalesTaxDto insertSalesTax(SalesTaxDto salesTax,
			SalesMonthlyMembershipFeePaymentDto salesMonthlyMembershipFeePaymentDto, final Hmma024E9Page page) {
		// 月額利用券を解約した場合の消費税の合計金額です。
		Integer stcount = salesTaxDao.salesTaxCountSmmfp(salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo());
		if (stcount > 0) {
			// 月額券の解約時の消費税の削除について。
			SalesTaxDto salesTaxDto = salesTaxDao.selectById(
					salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo());

			// Inserting reverse entry for salesTax table when cancel the Monthly ticket
			salesTax.setCompanyCd(salesTaxDto.getCompanyCd());
			salesTax.setOfficeCd(salesTaxDto.getOfficeCd());
			salesTax.setTermId(HmConst.POS_SERVER_TERM_ID);
			salesTax.setCashConsumptionTax(-salesTaxDto.getCashConsumptionTax());
			salesTax.setCreditConsumptionTax(0);
			salesTax.setTicketConsumptionTax(0);
			salesTax.setReceivableConsumptionTax(-salesTaxDto.getReceivableConsumptionTax());
			salesTax.setRegUser(page.getHansokuUserDto().getHaUserId());
			salesTax.setRegDate(GrDate.getSysTimestamp());
			salesTax.setUpdUser(page.getHansokuUserDto().getHaUserId());
			salesTax.setTimestamp(GrDate.getSysTimestamp());
		}
		return salesTax;
	}

	/**
	 * SalesDetailsTaxDtoにデータを挿入する
	 *
	 * @param salesDetailsTax
	 * @param salesMonthlyMembershipFeePaymentDto
	 * @return SalesDetailsTaxDto
	 */
	private SalesDetailsTaxDto insertSalesDetailsTax(SalesDetailsTaxDto salesDetailsTax,
			SalesMonthlyMembershipFeePaymentDto salesMonthlyMembershipFeePaymentDto, final Hmma024E9Page page) {
		// 月額チケットを解約する場合の売上明細税の合計計算。
		Integer sdtcount = salesDetailsTaxDao.countSalesDatailsTaxSmmfp(
				salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo());
		if (sdtcount > 0) {
			// 月額券の解約時の売上明細税の削除。

			SalesDetailsTaxDto salesDetailsTaxDto = salesDetailsTaxDao.selectById(
					salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo());

			// Inserting reverse entry for salesDetailsTax table when cancel the Monthly
			// ticket
			salesDetailsTax.setCompanyCd(salesDetailsTaxDto.getCompanyCd());
			salesDetailsTax.setOfficeCd(salesDetailsTaxDto.getOfficeCd());
			salesDetailsTax.setTermId(HmConst.POS_SERVER_TERM_ID);
			salesDetailsTax.setConsumptionTaxRate(salesDetailsTaxDto.getConsumptionTaxRate());
			salesDetailsTax.setConsumptionTaxPrice(-salesDetailsTaxDto.getConsumptionTaxPrice());
			salesDetailsTax.setConsumptionTax(-salesDetailsTaxDto.getConsumptionTax());
			salesDetailsTax.setConsumptionTaxKbn(salesDetailsTaxDto.getConsumptionTaxKbn());
			salesDetailsTax.setRegUser(page.getHansokuUserDto().getHaUserId());
			salesDetailsTax.setRegDate(GrDate.getSysTimestamp());
			salesDetailsTax.setUpdUser(page.getHansokuUserDto().getHaUserId());
			salesDetailsTax.setUpdDate(GrDate.getSysTimestamp());
		}
		return salesDetailsTax;
	}

	/**
	 * SalesStaffDtoにデータを挿入する
	 *
	 * @param salesStaff
	 * @param salesMonthlyMembershipFeePaymentDto
	 * @return SalesStaffDto
	 */
	private SalesStaffDto insertSalesStaff(SalesStaffDto salesStaff,
			SalesMonthlyMembershipFeePaymentDto salesMonthlyMembershipFeePaymentDto, final Hmma024E9Page page) {

		// 月額券を解約した場合の販売人員税の合算。
		Integer sscount = salesStaffDao.countSalesStaffSmmfp(salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo(),
				salesMonthlyMembershipFeePaymentDto.getRegistKbn());

		if (sscount > 0) {
			List<SalesStaffDto> salesStaffList = salesStaffDao.selectSalesStaffSmmfp(
					salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo(),
					salesMonthlyMembershipFeePaymentDto.getRegistKbn());

			if (salesStaffList != null && !salesStaffList.isEmpty()) {
				for (SalesStaffDto salesStaffDto : salesStaffList) {
					// Inserting reverse entry for salesStaff table when cancel the Monthly ticket
					salesStaff.setCompanyCd(salesStaffDto.getCompanyCd());
					salesStaff.setOfficeCd(salesStaffDto.getOfficeCd());
					salesStaff.setTermId(HmConst.POS_SERVER_TERM_ID);
					salesStaff.setSalesRoundNo(null);
					salesStaff.setHaUserId(salesStaffDto.getHaUserId());
					salesStaff.setGoodsId(salesStaffDto.getGoodsId());
					salesStaff.setUseKbn(salesStaffDto.getUseKbn());
					salesStaff.setAllotmentRate(salesStaffDto.getAllotmentRate());
					salesStaff.setSaleProceeds(-salesStaffDto.getSaleProceeds());
					salesStaff.setSaleProceedsCash(-salesStaffDto.getSaleProceedsCash());
					salesStaff.setSaleProceedsCredit(0);
					salesStaff.setSaleProceedsTicket(0);
					salesStaff.setSaleProceedsReceivable(-salesStaffDto.getSaleProceedsReceivable());
					salesStaff.setSaleProceedsCharge(0);
					salesStaff.setUsePoint(0);
					salesStaff.setDiscount(0);
					salesStaff.setDiscountSales(0);
					salesStaff.setDiscountGoods(0);
					salesStaff.setDiscountCouponSales(0);
					salesStaff.setDiscountCouponGoods(0);
					salesStaff.setAllotmentFlg(false);
					salesStaff.setRegUser(page.getHansokuUserDto().getHaUserId());
					salesStaff.setRegDate(GrDate.getSysTimestamp());
					salesStaff.setUpdUser(page.getHansokuUserDto().getHaUserId());
					salesStaff.setTimestamp(GrDate.getSysTimestamp());
					salesStaff.setRegistKbn(salesStaffDto.getRegistKbn());
					salesStaff.setWorkPoint(null);
					salesStaff.setSctOfficeCd(null);
					salesStaff.setSctTermId(null);
					salesStaff.setDiscountKm(0);
					salesStaff.setDiscountTicketSales(0);
					salesStaff.setDiscountTicketGoods(0);
					salesStaff.setWorkingMins(salesStaffDto.getWorkingMins());
				}
			}
		}
		return salesStaff;
	}

	/**
	 * SalesStaffTaxDto にデータを挿入する
	 *
	 * @param salesStaffTax
	 * @param salesMonthlyMembershipFeePaymentDto
	 * @return SalesStaffTaxDto
	 */
	private SalesStaffTaxDto insertSalesStaffTax(SalesStaffTaxDto salesStaffTax,
			SalesMonthlyMembershipFeePaymentDto salesMonthlyMembershipFeePaymentDto, final Hmma024E9Page page) {
		// 月額券を解約する際の販売員の集計。
		Integer sstcount = salesStaffTaxDao.countSalesStaffTaxSmmfp(salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo(),
				salesMonthlyMembershipFeePaymentDto.getRegistKbn());

		if (sstcount > 0) {
			// 月額券解約時の販売人員税の削除。
			List<SalesStaffTaxDto> salesStaffTaxDtoList = salesStaffTaxDao.selectSalesStaffTaxSmmfp(
					salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo(),
					salesMonthlyMembershipFeePaymentDto.getRegistKbn());

			for (SalesStaffTaxDto salesStaffTaxDto : salesStaffTaxDtoList) {
				// Inserting reverse entry for salesStaffTax table when cancel the Monthly
				// ticket
				salesStaffTax.setCompanyCd(salesStaffTaxDto.getCompanyCd());
				salesStaffTax.setOfficeCd(salesStaffTaxDto.getOfficeCd());
				salesStaffTax.setTermId(HmConst.POS_SERVER_TERM_ID);
				salesStaffTax.setRegistKbn(salesStaffTaxDto.getRegistKbn());
				salesStaffTax.setConsumptionTaxPrice(-salesStaffTaxDto.getConsumptionTaxPrice());
				salesStaffTax.setConsumptionTax(-salesStaffTaxDto.getConsumptionTax());
				salesStaffTax.setRegUser(page.getHansokuUserDto().getHaUserId());
				salesStaffTax.setRegDate(GrDate.getSysTimestamp());
				salesStaffTax.setUpdUser(page.getHansokuUserDto().getHaUserId());
				salesStaffTax.setUpdDate(GrDate.getSysTimestamp());
			}
		}
		return salesStaffTax;
	}

	/**
	 * PointAddAddDtoにデータを挿入する
	 *
	 * @param pointAddAdd
	 * @param SalesMonthlyMembershipFeePaymentDto
	 * @return PointAddAddDto
	 */
	private PointAddAddDto insertPointAddAdd(PointAddAddDto pointAddAdd,
			SalesMonthlyMembershipFeePaymentDto salesMonthlyMembershipFeePaymentDto, final Hmma024E9Page page) {
		// 月額定期券を解約した場合のポイント加算の累計です。
		Integer paacount = pointAddAddDao.selectCntBySubSalesNo(salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo());
		if (paacount > 0) {
			// 月額定期券を解約する場合のポイント加算の削除について
			PointAddAddDto pointAddAddDto = pointAddAddDao.selectPointAddAddSmmfp(
					salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo());

			// Inserting reverse entry for pointAddAdd table when cancel the Monthly ticket
			pointAddAdd.setCompanyCd(pointAddAddDto.getCompanyCd());
			pointAddAdd.setOfficeCd(pointAddAddDto.getOfficeCd());
			pointAddAdd.setTermId(HmConst.POS_SERVER_TERM_ID);
			pointAddAdd.setKokyakuCd(pointAddAddDto.getKokyakuCd());
			pointAddAdd.setKyaKaiinNo(pointAddAddDto.getKyaKaiinNo());
			pointAddAdd.setAccrualPoint(-pointAddAddDto.getAccrualPoint());
			pointAddAdd.setUsePoint(0);
			pointAddAdd.setAddFlag(false);
			pointAddAdd.setRegUser(page.getHansokuUserDto().getHaUserId());
			pointAddAdd.setRegDate(GrDate.getSysTimestamp());
			pointAddAdd.setUpdUser(page.getHansokuUserDto().getHaUserId());
			pointAddAdd.setTimestamp(GrDate.getSysTimestamp());
			pointAddAdd.setSubSalOfficeCd(null);
			pointAddAdd.setSubSalTermId(null);
			pointAddAdd.setSubSalesNo(null);
			pointAddAdd.setKaiinMailRegisterFlg(false);
		}
		return pointAddAdd;
	}

	/**
	 * SalesGroupDto にデータを挿入する
	 *
	 * @param salesGroup
	 * @param salesMonthlyMembershipFeePaymentDto
	 */
	private SalesGroupDto insertSalesGroup(SalesGroupDto salesGroup,
			SalesMonthlyMembershipFeePaymentDto salesMonthlyMembershipFeePaymentDto, final Hmma024E9Page page) {

		// 月額チケット解約時の販売商品の累計。
		Integer sgcount = salesGroupDao.countSalesGroupSmmfp(salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo());
		if (sgcount > 0) {
			// 月額チケットの解約時に販売グループを削除する。
			SalesGroupDto salesGroupDto = salesGroupDao.selectSalesGroupSmmfp(
					salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo());

			// Inserting reverse entry for salesGroup table when cancel the Monthly ticket
			salesGroup.setCompanyCd(salesGroupDto.getCompanyCd());
			salesGroup.setOfficeCd(salesGroupDto.getOfficeCd());
			salesGroup.setTermId(HmConst.POS_SERVER_TERM_ID);
			salesGroup.setGoodsGroup(salesGroupDto.getGoodsGroup());
			salesGroup.setSagGoodsGroupTotal(-salesGroupDto.getSagGoodsGroupTotal());
			salesGroup.setSagDiscountKbn(null);
			salesGroup.setSagDiscountPrice(0);
			salesGroup.setSagDiscountPercent(0);
			salesGroup.setSagDiscount(0);
			salesGroup.setRegUser(page.getHansokuUserDto().getHaUserId());
			salesGroup.setRegDate(GrDate.getSysTimestamp());
			salesGroup.setUpdUser(page.getHansokuUserDto().getHaUserId());
			salesGroup.setTimestamp(GrDate.getSysTimestamp());
			salesGroup.setSagGoodsGroupName(salesGroupDto.getSagGoodsGroupName());
			salesGroup.setSagAmount(salesGroupDto.getSagAmount());
			salesGroup.setSagGoodsGroupTotalDiscounted(-salesGroupDto.getSagGoodsGroupTotalDiscounted());
			salesGroup.setSagGoodsGroupSubtotal(-salesGroupDto.getSagGoodsGroupSubtotal());
		}
		return salesGroup;
	}

	/**
	 * HirePurchaseDtoにデータを挿入する
	 * 
	 * @param hirePurchase
	 * @param salesMonthlyMembershipFeePaymentDto
	 * @return hirePurchaseDto
	 */
	private HirePurchaseDto insertHirePurchase(HirePurchaseDto hirePurchase,
			SalesMonthlyMembershipFeePaymentDto salesMonthlyMembershipFeePaymentDto, final Hmma024E9Page page) {

		// 月額利用券解約時のハイヤー購入の累計。
		Integer hpcount = hirePurchaseDao.countHirePurchaseSmmfp(salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo());
		if (hpcount > 0) {
			// 月額利用券を解約した場合の割賦購入の削除。
			HirePurchaseDto hirePurchaseDto = hirePurchaseDao.selectById(
					salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo());

			// Inserting reverse entry for hirePurchase table when cancel the Monthly ticket
			hirePurchase.setCompanyCd(hirePurchaseDto.getCompanyCd());
			hirePurchase.setOfficeCd(hirePurchaseDto.getOfficeCd());
			hirePurchase.setTermId(HmConst.POS_SERVER_TERM_ID);
			hirePurchase.setKaiinNo(hirePurchaseDto.getKaiinNo());
			hirePurchase.setGoodsId(hirePurchaseDto.getGoodsId());
			hirePurchase.setGoodsName(hirePurchaseDto.getGoodsName());
			hirePurchase.setAmount(-hirePurchaseDto.getAmount());
			hirePurchase.setTotal(-hirePurchaseDto.getTotal());
			hirePurchase.setHandsel(-hirePurchaseDto.getHandsel());
			hirePurchase.setHandselCash(-hirePurchaseDto.getHandselCash());
			hirePurchase.setHandselCredit(-hirePurchaseDto.getHandselCredit());
			hirePurchase.setHandselTicket(-hirePurchaseDto.getHandselTicket());
			hirePurchase.setHandselPoint(-hirePurchaseDto.getHandselPoint());
			hirePurchase.setHandselDate(GrDate.dateToTimestamp(hirePurchaseDto.getHandselDate()));
			hirePurchase.setPaidCount(-hirePurchaseDto.getPaidCount());
			hirePurchase.setPaidTotal(-hirePurchaseDto.getPaidTotal());
			hirePurchase.setReceivable(-hirePurchaseDto.getReceivable());
			hirePurchase.setReceivableCash(-hirePurchaseDto.getReceivableCash());
			hirePurchase.setReceivableCredit(-hirePurchaseDto.getReceivableCredit());
			hirePurchase.setReceivableTicket(-hirePurchaseDto.getReceivableTicket());
			hirePurchase.setReceivableCompletedFlg(false);
			hirePurchase.setRegUser(page.getHansokuUserDto().getHaUserId());
			hirePurchase.setRegDate(GrDate.getSysTimestamp());
			hirePurchase.setUpdUser(page.getHansokuUserDto().getHaUserId());
			hirePurchase.setTimestamp(GrDate.getSysTimestamp());
			hirePurchase.setDeleteFlg(false);
			if (hirePurchaseDto.getReceivableRemittance() != null) {
				hirePurchase.setReceivableRemittance(-hirePurchaseDto.getReceivableRemittance());
			}
			if (hirePurchaseDto.getReceivableTransfer() != null) {
				hirePurchase.setReceivableTransfer(-hirePurchaseDto.getReceivableTransfer());
			}
			if (hirePurchaseDto.getReceivableChange() != null) {
				hirePurchase.setReceivableChange(-hirePurchaseDto.getReceivableChange());
			}
		}
		return hirePurchase;
	}

	/**
	 * HirePurchaseDetailsDto にデータを挿入する
	 * 
	 * @param hirePurchaseDetails
	 * @param SalesMonthlyMembershipFeePaymentDto
	 * @return
	 */
	private HirePurchaseDetailsDto insertHirePurchaseDetails(HirePurchaseDetailsDto hirePurchaseDetails,
			SalesMonthlyMembershipFeePaymentDto salesMonthlyMembershipFeePaymentDto, final Hmma024E9Page page) {

		// 月額利用券解約時のハイヤー購入明細の集計です。
		Integer hpdcount = hirePurchaseDetailsDao.countHirePurchaseDetailsSmmfp(
				salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
				salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo());
		if (hpdcount > 0) {
			// 月額利用券を解約する際の割賦購入明細の削除。
			HirePurchaseDetailsDto hirePurchaseDetailsDto = hirePurchaseDetailsDao.selectHirePurchaseDetailsSmmfp(
					salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
					salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo());

			// Inserting reverse entry for hirePurchaseDetails table when cancel the Monthly
			// ticket
			hirePurchaseDetails.setCompanyCd(hirePurchaseDetailsDto.getCompanyCd());
			hirePurchaseDetails.setOfficeCd(hirePurchaseDetailsDto.getOfficeCd());
			hirePurchaseDetails.setTermId(HmConst.POS_SERVER_TERM_ID);
			hirePurchaseDetails.setHpRoundNo(hirePurchaseDetailsDto.getHpRoundNo());
			hirePurchaseDetails.setReceivableOfficeCd(hirePurchaseDetailsDto.getReceivableOfficeCd());
			hirePurchaseDetails.setReceivableTermId(hirePurchaseDetailsDto.getReceivableTermId());
			hirePurchaseDetails.setReceivableSalesNo(hirePurchaseDetailsDto.getReceivableSalesNo());
			hirePurchaseDetails.setReceivableReceiptOrder(hirePurchaseDetailsDto.getReceivableReceiptOrder());
			hirePurchaseDetails.setReceivableReceiptFormat(hirePurchaseDetailsDto.getReceivableReceiptFormat());
			hirePurchaseDetails.setReceivable(-hirePurchaseDetailsDto.getReceivable());
			hirePurchaseDetails.setReceivableCash(-hirePurchaseDetailsDto.getReceivableCash());
			hirePurchaseDetails.setReceivableCredit(-hirePurchaseDetailsDto.getReceivableCredit());
			hirePurchaseDetails.setReceivableTicket(-hirePurchaseDetailsDto.getReceivableTicket());
			hirePurchaseDetails.setReceivableDate(null);
			hirePurchaseDetails.setDeleteFlg(false);
			hirePurchaseDetails.setRegUser(page.getHansokuUserDto().getHaUserId());
			hirePurchaseDetails.setRegDate(GrDate.getSysTimestamp());
			hirePurchaseDetails.setUpdUser(page.getHansokuUserDto().getHaUserId());
			hirePurchaseDetails.setTimestamp(GrDate.getSysTimestamp());
			hirePurchaseDetails.setReceivableRemittance(-hirePurchaseDetailsDto.getReceivableRemittance());
			hirePurchaseDetails.setReceivableTransfer(-hirePurchaseDetailsDto.getReceivableTransfer());
			hirePurchaseDetails.setReceivableChange(-hirePurchaseDetailsDto.getReceivableChange());
			hirePurchaseDetails.setCancelTicketFlag(false);
			hirePurchaseDetails.setCancelFromReceivableFlag(false);
			hirePurchaseDetails.setCancelToRoundNo(null);
			hirePurchaseDetails.setCancelToReceivableFlag(false);
			hirePurchaseDetails.setCancelFromRoundNo(null);
			hirePurchaseDetails.setCancelUser(null);
			hirePurchaseDetails.setCancelDate(null);
		}
		return hirePurchaseDetails;
	}

	/**
	 * データをテーブルごとに入力する
	 *
	 * @param sales
	 * @param salesTax
	 * @param salesDetails
	 * @param salesDetailsTax
	 * @param salesStaff
	 * @param salesStaffTax
	 * @param salesGroup
	 * @param hirePurchaseDetails
	 * @param hirePurchase
	 * @param pointAddAdd
	 */
	private void insertInDAO(SalesDto sales, SalesTaxDto salesTax, SalesDetailsDto salesDetails,
			SalesDetailsTaxDto salesDetailsTax, SalesStaffDto salesStaff, SalesStaffTaxDto salesStaffTax,
			SalesGroupDto salesGroup, HirePurchaseDetailsDto hirePurchaseDetails, HirePurchaseDto hirePurchase,
			PointAddAddDto pointAddAdd) {

		salesDao.insert(sales);
		// 売上データシーケンスカレント取得
		Integer salesNo = salesDao.getCurrvalSalesNoSeq();
		sales.setSalesNo(salesNo);

		salesTax.setSalesNo(salesNo);
		salesTaxDao.insert(salesTax);

		salesDetails.setSalesNo(salesNo);
		salesDetailsDao.insert(salesDetails);
		// 売上明細データシーケンス新規採番
		Integer salesDetailsNo = salesDetailsDao.getCurrvalSalesDetailsNoSeq();

		salesDetailsTax.setSalesNo(salesNo);
		salesDetailsTax.setSalesDetailsNo(salesDetailsNo);
		salesDetailsTaxDao.insert(salesDetailsTax);

		salesStaff.setSalesNo(salesNo);
		salesStaff.setSalesDetailsNo(salesDetailsNo);
		salesStaffDao.insert(salesStaff);
		Integer salesStaffNo = salesStaffDao.getCurrvalSalesStaffNoSeq();

		salesStaffTax.setSalesStaffNo(salesStaffNo);
		salesStaffTaxDao.insert(salesStaffTax);

		salesGroup.setSalesNo(salesNo);
		salesGroupDao.insert(salesGroup);

		if (hirePurchase.getCompanyCd() != null) {
			hirePurchase.setSalesNo(salesNo);
			hirePurchase.setSalesDetailsNo(salesDetailsNo);
			hirePurchaseDao.insert(hirePurchase);
		}
		if (hirePurchaseDetails.getCompanyCd() != null) {
			hirePurchaseDetails.setSalesNo(salesNo);
			hirePurchaseDetails.setSalesDetailsNo(salesDetailsNo);
			hirePurchaseDetailsDao.insert(hirePurchaseDetails);
		}
		if (pointAddAdd.getCompanyCd() != null) {
			pointAddAdd.setSalesNo(salesNo);
			pointAddAddDao.insert(pointAddAdd);
		}
	}
}
