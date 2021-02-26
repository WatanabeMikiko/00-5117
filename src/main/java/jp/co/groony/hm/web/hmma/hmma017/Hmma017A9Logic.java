package jp.co.groony.hm.web.hmma.hmma017;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ConsumptionTaxRateDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.HirePurchaseDao;
import jp.co.groony.hm.dao.HirePurchaseDetailsDao;
import jp.co.groony.hm.dao.HirePurchaseImportDao;
import jp.co.groony.hm.dao.HirePurchaseImportDetailsDao;
import jp.co.groony.hm.dao.HirePurchaseReceiptDao;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dao.SalesChargeTicketsHistoryDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dao.SalesTaxDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HirePurchaseDepositSearchDto;
import jp.co.groony.hm.dto.HirePurchaseDetailsDto;
import jp.co.groony.hm.dto.HirePurchaseDto;
import jp.co.groony.hm.dto.HirePurchaseImportDetailsDto;
import jp.co.groony.hm.dto.HirePurchaseImportDto;
import jp.co.groony.hm.dto.HirePurchaseReceiptDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.hm.dto.SalesChargeTicketsHistoryDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.SalesTaxDto;
import jp.co.groony.util.GrDate;

/**
 * 売掛入金ロジック
 *
 * @author hyamada
 *
 */
public class Hmma017A9Logic extends Hmma017Logic {

	/**
	 * 分割払Dao
	 */
	public HirePurchaseDao hirePurchaseDao;

	/**
	 * POS管理（会社単位）DAO
	 */
	public PosSystemManageCompanyDao posSystemManageCompanyDao;

	/**
	 * 消費税率DAO
	 */
	public ConsumptionTaxRateDao consumptionTaxRateDao;

	/**
	 * 売上消費税DAO
	 */
	public SalesTaxDao salesTaxDao;

	/**
	 * 分割払レシートDAO
	 */
	public HirePurchaseReceiptDao hirePurchaseReceiptDao;

	/**
	 * 売掛金支払履歴DAO
	 */
	public HirePurchaseDetailsDao hirePurchaseDetailsDao;

	/**
	 * 販売済チャージチケット履歴DAO
	 */
	public SalesChargeTicketsHistoryDao salesChargeTicketsHistoryDao;

	/**
	 * 販売済コースチケットDAO
	 */
	public SalesCourseTicketsDao salesCourseTicketsDao;

	/**
	 * 商品明細DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * インポート売掛金DAO
	 */
	public HirePurchaseImportDao hirePurchaseImportDao;

	/**
	 * インポート売掛金支払履歴DAO
	 */
	public HirePurchaseImportDetailsDao hirePurchaseImportDetailsDao;

	/**
	 * 売掛金未入金の全件数取得
	 * @param companyCd
	 * @return
	 */
	public int getHirePurchaseCnt(HirePurchaseDepositSearchDto params) {

		Integer cnt = 0;
		cnt = hirePurchaseDao.countRecievaleDeposit(params);
		return cnt;
	}

	/**
	 * 売掛金未入金のリストを取得
	 * @param
	 * @return
	 */
	public List<RecievableDepositDto> selectListHirePurchase(
			HirePurchaseDepositSearchDto params,
			String sortType017A0,
			int dcf,
			int dct) {

		List<HirePurchaseDto> lstHirePurDto =
			hirePurchaseDao.selectListRecievaleDeposit(params, sortType017A0, (dcf - 1), (dct - dcf + 1));

		java.util.Date d = new java.util.Date();
		Calendar cal = Calendar.getInstance();
		cal.setTime(d);
		cal.set(Calendar.HOUR_OF_DAY, 0);
		cal.set(Calendar.MINUTE, 0);
		cal.set(Calendar.SECOND, 0);
		cal.set(Calendar.MILLISECOND, 0);
		java.sql.Date nowDate = new java.sql.Date(cal.getTimeInMillis());

		List<RecievableDepositDto> lstDepsit = new ArrayList<RecievableDepositDto>();
		for (HirePurchaseDto dto : lstHirePurDto) {
			RecievableDepositDto dtoDep = new RecievableDepositDto();
			dtoDep.setCompanyCd(dto.getCompanyCd());
			dtoDep.setOfficeCd(dto.getOfficeCd());
			dtoDep.setTermId(dto.getTermId());
			dtoDep.setSalesNo(dto.getSalesNo());
			dtoDep.setSalesDetailsNo(dto.getSalesDetailsNo());
			dtoDep.setOfName(dto.getOfName());
			dtoDep.setKokyakuCd(dto.getKokyakuCd());
			dtoDep.setKaiinNo(dto.getKaiinNo());
			dtoDep.setKyaName(dto.getKyaName());
			dtoDep.setKyaKbn(dto.getKyaKbn());
			dtoDep.setGdsPublicGoodsCd(dto.getGdsPublicGoodsCd());
			dtoDep.setGoodsId(dto.getGoodsId());
			dtoDep.setGoodsName(dto.getGoodsName());
			dtoDep.setOpenDate(dto.getOpenDate());
			dtoDep.setHandselDate(dto.getHandselDate());
			dtoDep.setHandsel(dto.getHandsel());
			dtoDep.setTotal(dto.getTotal());
			dtoDep.setPaidTotal(dto.getPaidTotal());
			dtoDep.setHaUserName(dto.getHaUserName());
			dtoDep.setReceivable(dto.getReceivable());
			dtoDep.setReceivableLastUpdate(dto.getReceivableLastUpdate());
			dtoDep.setProcessDate(nowDate);

			lstDepsit.add(dtoDep);
		}

		return lstDepsit;

	}

	/**
	 * クレジットカード消込使用状態取得
	 * @param companyCd 会社コード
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
	 * 店舗リストを取得する
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> selectListFormOffice(Integer companyCd) {
		List<FormListDto> lstForm = new ArrayList<FormListDto>();

		List<OfficeDto> lstOffice = officeDao.selectByCoCd(companyCd);

		FormListDto dtoForm = null;
		for (OfficeDto dto : lstOffice) {
			dtoForm = new FormListDto(dto.getOfName(), dto.getOfficeCd().toString());
			lstForm.add(dtoForm);
		}

		return lstForm;
	}

	/**
	 * 契約担当リストを取得する
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> selectListFormHaUser(Integer companyCd) {
		List<FormListDto> lstForm = new ArrayList<FormListDto>();

		FormListDto dtoForm = null;
		List<SalesDto> lstSales = salesDao.selectListByHirePurchase(companyCd);

		for (SalesDto dto : lstSales) {
			dtoForm = new FormListDto(dto.getSalHaUserName(), dto.getSalHaUserId());
			lstForm.add(dtoForm);
		}
		return lstForm;
	}

	/**
	 * 入金処理
	 * @param page
	 * @return
	 */
	public boolean submitDeposit(Hmma017A9Page page) {

		List<RecievableDepositDto> hirePurchaseItems = page.hirePurchaseItems;

		// チェック
		if (hirePurchaseItems == null) {

			FacesMessageUtil.addInfoMessage("Eapp117j");

			return false;
		}

		int cnt = 0;
		List<String> errorIdList = new ArrayList<String>();
		Date dtNow = GrDate.getSysDate();
		for (RecievableDepositDto item : hirePurchaseItems) {

			if (item.isChkTarget()) {

				// 処理対象で金額入力がされていないものがある場合エラー
				if (item.getDeposit() == null) {
					if (!errorIdList.contains("Eapp117k")) {
						errorIdList.add("Eapp117k");
					}
				}
				// 処理対象で金額入力が売掛金残より多いものがある場合エラー
				else if (item.getDeposit() > item.getReceivable()) {
					if (!errorIdList.contains("Eapp117l")) {
						errorIdList.add("Eapp117l");
					}
				}
				// 処理対象で処理日が入力されていないものがある場合エラー
				if (item.getProcessDate() == null) {
					if (!errorIdList.contains("Eapp117m")) {
						errorIdList.add("Eapp117m");
					}
				} else {
					// 処理対象で処理日が未来日のものがある場合エラー
					if (GrDate.dateToStr(item.getProcessDate(), "yyyyMMdd").compareTo(GrDate.dateToStr(dtNow, "yyyyMMdd")) > 0) {
						if (!errorIdList.contains("Eapp117n")) {
							errorIdList.add("Eapp117n");
						}
					}

					// 処理対象で処理日が売掛金発生日より過去
					if(null != item.getOpenDate()) {
						if (GrDate.dateToStr(item.getProcessDate(), "yyyyMMdd").compareTo(GrDate.dateToStr(item.getOpenDate(), "yyyyMMdd")) < 0) {
							if (!errorIdList.contains("Eapp117o")) {
								errorIdList.add("Eapp117o");
							}
						}
					}
				}

				cnt++;
			}
		}

		// エラーがある場合は処理を中断
		if (errorIdList.size() > 0) {

			for (String errorId : errorIdList) {
				FacesMessageUtil.addInfoMessage(errorId);
			}

			return false;
		}
		if (cnt <= 0) {

			FacesMessageUtil.addInfoMessage("Eapp117j");

			return false;
		}

		// 入金処理
		for (RecievableDepositDto item : hirePurchaseItems) {

			if (item.isChkTarget()) {

				if(0 == item.getSalesNo()) {
					// インポート売掛金
					updateHirePurchaseImport(page, item);
				} else {
					// POSからの売掛金
					updateHirePurchase(page, item);
				}
			}
		}

		return true;
	}

	/**
	 * 通常売掛処理
	 * @param page
	 * @param item
	 */
	private void updateHirePurchase(Hmma017A9Page page, RecievableDepositDto item) {
		Timestamp now = GrDate.getSysTimestamp();

		int remittance = HmConst.HCD_DEPOSIT_KIND_REMITTANCE.equals(item.getDepositKind()) ? item.getDeposit() : 0;
		int transfer = HmConst.HCD_DEPOSIT_KIND_TRANSFER.equals(item.getDepositKind()) ? item.getDeposit() : 0;
		int change = HmConst.HCD_DEPOSIT_KIND_CHANGE.equals(item.getDepositKind()) ? item.getDeposit() : 0;

		Float taxRate = consumptionTaxRateDao.selectCtrRate(item.getCompanyCd());

		SalesDto s = salesDao.selectById(
				item.getCompanyCd(),
				item.getOfficeCd(),
				item.getTermId(),
				item.getSalesNo());

		SalesDetailsDto sd = salesDetailsDao.selectById(
				item.getCompanyCd(),
				item.getOfficeCd(),
				item.getTermId(),
				item.getSalesNo(),
				item.getSalesDetailsNo());

		HirePurchaseDto hp = hirePurchaseDao.selectById(
				item.getCompanyCd(),
				item.getOfficeCd(),
				item.getTermId(),
				item.getSalesNo(),
				item.getSalesDetailsNo());

		HirePurchaseDetailsDto hpd = hirePurchaseDetailsDao.selectById(
				item.getCompanyCd(),
				item.getOfficeCd(),
				item.getTermId(),
				item.getSalesNo(),
				item.getSalesDetailsNo(),
				hp.getPaidCount() + 1);

		////////売上/////////
		{
			SalesDto e = new SalesDto();

			e.setCompanyCd(item.getCompanyCd());
			e.setOfficeCd(item.getOfficeCd());
			e.setSalTermId("0");
			//e.setSalesNo(salesNo);
			e.setSalSalesDate(now);
			e.setSalKaiinNo(hp.getKaiinNo());
			e.setSalHeadCount(0);
			e.setSalSaleFlg(false);
			e.setSalHaUserId(page.getHansokuUserDto().getHaUserId());
			e.setSalConsumptionTaxRate(taxRate);
			e.setSalSubtotal(0);
			e.setSalDiscountPrice(0);
			e.setSalDiscountPercent(0);
			e.setSalDepositCash(0);
			e.setSalDepositCredit(0);
			e.setSalDepositTicket(0);
			e.setSalUsePoint(0);
			e.setSalTotal(0);
			e.setSalChange(0);
			e.setSalAccrualPoint(0);
			e.setSalTotalPoint(0);
			e.setSalReturnedFlg("0");
			e.setSalReturnedResheetNo(0);
			e.setRegUser(page.getHansokuUserDto().getHaUserId());
			e.setRegDate(now);
			e.setUpdUser(page.getHansokuUserDto().getHaUserId());
			e.setTimestamp(now);
			e.setSalWeekCd(GrDate.getDayOfWeekNumber(now));
			e.setSalReturnedOfficeCd(0);
			e.setSalDiscount(0);
			e.setSalDiscountCoupon(0);
			e.setSalGoodsDiscountSubtotal(0);
			e.setSalKyaName(item.getKyaName());
			e.setSalOpenDate(item.getProcessDate());
			e.setSalGroupNo(0);
			e.setSalNominateFlg(false);
			e.setSalGoodsSubtotal(0);
			e.setSalTticketChangeKbn(false);
			e.setSalOfficeVisitCnt(0);
			e.setSalPointVisit(0);
			e.setSalPointConsumptionTaxKbn(false);
			e.setSalCompanySalesFlag(false);
			e.setSalReceivable(0);
			e.setSalPointReceivableKbn(false);
			e.setSalSpecialDiscountId(0);
			e.setSalSpecialDiscountPrice(0);
			e.setSalSpecialDiscountPercent(0);
			e.setSalSaleProceeds(0);
			e.setSalSaleProceedsCash(0);
			e.setSalSaleProceedsCredit(0);
			e.setSalSaleProceedsTicket(0);
			e.setSalSaleProceedsReceivable(0);
			e.setSalDiscountAll(0);
			e.setSalDiscountGoods(0);
			e.setSalDiscountCouponGoods(0);
			e.setSalConsumptionTax(0);
			e.setSalUseCharge(0);
			e.setSalSpecialDiscountSales(0);
			e.setSalSpecialDiscountGoods(0);
			e.setSalPointSpecialDiscountKbn(false);
			e.setSalSaleProceedsTaxfree(0);
			e.setSalKmDiscountPrice(0);
			e.setSalKmDiscountPercent(0);
			e.setSalDiscountKm(0);
			e.setSalInConsumptionPrice(0);
			e.setSalInConsumptionTax(0);
			e.setSalExConsumptionPrice(0);
			e.setSalExConsumptionTax(0);
			e.setSalPointKmKbn(false);
			e.setSalPointDiscountTicketKbn(false);

			salesDao.insert(e);
		}

		// 登録売上番号
		Integer regSalesNo = salesDao.getCurrvalSalesNoSeq();

		////////売上消費税/////////
		{
			SalesTaxDto e = new SalesTaxDto();

			e.setCompanyCd(item.getCompanyCd());
			e.setOfficeCd(item.getOfficeCd());
			e.setTermId("0");
			e.setSalesNo(regSalesNo);
			e.setCashConsumptionTax(0);
			e.setCreditConsumptionTax(0);
			e.setTicketConsumptionTax(0);
			e.setReceivableConsumptionTax(0);
			e.setRegUser(page.getHansokuUserDto().getHaUserId());
			e.setRegDate(now);
			e.setUpdUser(page.getHansokuUserDto().getHaUserId());
			e.setTimestamp(now);

			salesTaxDao.insert(e);
		}

		////////分割払レシート/////////
		{
			HirePurchaseReceiptDto e = new HirePurchaseReceiptDto();

			e.setCompanyCd(item.getCompanyCd());
			e.setOfficeCd(item.getOfficeCd());
			e.setTermId("0");
			e.setSalesNo(regSalesNo);
			e.setTotal(item.getDeposit());
			e.setDepositCash(0);
			e.setDepositCredit(0);
			e.setDepositTicket(0);
			e.setChange(0);
			e.setConsumptionTax(0);
			e.setRegUser(page.getHansokuUserDto().getHaUserId());
			e.setRegDate(now);
			e.setUpdUser(page.getHansokuUserDto().getHaUserId());
			e.setTimestamp(now);
			e.setDepositRemittance(remittance);
			e.setDepositTransfer(transfer);
			e.setDepositChange(change);

			hirePurchaseReceiptDao.insert(e);
		}

		// 対象商品の売掛金合計金額 <> 支払済合計金額の時のみ登録する
		if (!item.getDeposit().equals(item.getReceivable())) {

			////////売掛金支払履歴/////////
			HirePurchaseDetailsDto e = new HirePurchaseDetailsDto();

			e.setCompanyCd(item.getCompanyCd());
			e.setOfficeCd(item.getOfficeCd());
			e.setTermId(item.getTermId());
			e.setSalesNo(item.getSalesNo());
			e.setSalesDetailsNo(item.getSalesDetailsNo());
			e.setHpRoundNo(hpd.getHpRoundNo() + 1);
			e.setReceivableOfficeCd(0);
			e.setReceivableTermId(null);
			e.setReceivableSalesNo(0);
			e.setReceivableReceiptOrder(0);
			e.setReceivableReceiptFormat(1);
			e.setReceivable(item.getReceivable() - item.getDeposit());
			e.setReceivableCash(0);
			e.setReceivableCredit(0);
			e.setReceivableTicket(0);
			e.setReceivableDate(null);
			e.setDeleteFlg(false);
			e.setRegUser(page.getHansokuUserDto().getHaUserId());
			e.setRegDate(now);
			e.setUpdUser(page.getHansokuUserDto().getHaUserId());
			e.setTimestamp(now);

			hirePurchaseDetailsDao.insert(e);
		}

		// 対象商品がチャージチケットの場合登録する
		if (HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(sd.getSadTicketKbn())) {

			////////販売済チャージチケット履歴/////////
			SalesChargeTicketsHistoryDto scth = salesChargeTicketsHistoryDao.selectById(
				item.getCompanyCd(),
				item.getOfficeCd(),
				item.getTermId(),
				item.getSalesNo(),
				item.getSalesDetailsNo());

			SalesChargeTicketsHistoryDto e = new SalesChargeTicketsHistoryDto();

			e.setCompanyCd(item.getCompanyCd());
			e.setOfficeCd(item.getOfficeCd());
			e.setTermId("0");
			e.setSalesNo(regSalesNo);
			e.setSalesDetailsNo(1);
			e.setSctOfficeCd(scth.getSctOfficeCd());
			e.setSctTermId(scth.getSctTermId());
			e.setSalesChargeTicketsNo(scth.getSalesChargeTicketsNo());
			e.setKaiinNo(scth.getKaiinNo());
			e.setGoodsGroup(sd.getSadGoodsGroup());
			e.setGoodsId(item.getGoodsId());
			e.setGoodsName(item.getGoodsName());
			e.setChargeDate(scth.getChargeDate());
			e.setPurchasePrice(0);
			e.setPurchasePriceCash(0);
			e.setPurchasePriceCredit(0);
			e.setPurchasePriceTicket(0);
			e.setPurchasePriceReceivable(item.getReceivable() - item.getDeposit());
			e.setAvailablePrice(0);
			e.setRegUser(page.getHansokuUserDto().getHaUserId());
			e.setRegDate(now);
			e.setUpdUser(page.getHansokuUserDto().getHaUserId());
			e.setTimestamp(now);
			e.setUsePoint(0);
			e.setDiscount(0);
			e.setDiscountSales(0);
			e.setDiscountGoods(0);
			e.setDiscountCouponSales(0);
			e.setDiscountCouponGoods(0);
			e.setSpecialDiscountSales(0);
			e.setSpecialDiscountGoods(0);
			e.setProcessedFlg(false);
			e.setDiscountKm(0);
			e.setPurchasePriceRemittance(remittance);
			e.setPurchasePriceTransfer(transfer);
			e.setPurchasePriceChange(change);
			e.setDiscountTicketSales(0);
			e.setDiscountTicketGoods(0);

			salesChargeTicketsHistoryDao.insert(e);
		}

		////////売上/////////
		{
			s.setSalReceivable(s.getSalReceivable() - item.getDeposit());
			s.setSalDepositRemittance(s.getSalDepositRemittance() + remittance);
			s.setSalDepositTransfer(s.getSalDepositTransfer() + transfer);
			s.setSalDepositChange(s.getSalDepositChange() + change);
			s.setUpdUser(page.getHansokuUserDto().getHaUserId());

			salesDao.update(s);
		}

		////////売上明細/////////
		{
			sd.setSadReceivable(sd.getSadReceivable() - item.getDeposit());
			sd.setUpdUser(page.getHansokuUserDto().getHaUserId());

			salesDetailsDao.update(sd);
		}

		////////分割払/////////
		{
			hp.setPaidCount(hp.getPaidCount() + 1);
			hp.setPaidTotal(hp.getPaidTotal() + item.getDeposit());
			hp.setReceivable(hp.getReceivable() - item.getDeposit());
			hp.setReceivableRemittance(hp.getReceivableRemittance() + remittance);
			hp.setReceivableTransfer(hp.getReceivableTransfer() + transfer);
			hp.setReceivableChange(hp.getReceivableChange() + change);
			hp.setReceivableLastUpdate(GrDate.dateToTimestamp(item.getProcessDate()));
			hp.setUpdUser(page.getHansokuUserDto().getHaUserId());
			if (hp.getReceivable() == 0) {
				hp.setReceivableCompletedDate(GrDate.dateToTimestamp(item.getProcessDate()));
				hp.setReceivableCompletedFlg(true);
			}

			hirePurchaseDao.update(hp);
		}

		////////売掛金支払履歴/////////
		{
			hpd.setReceivableOfficeCd(item.getOfficeCd());
			hpd.setReceivableTermId("0");
			hpd.setReceivableSalesNo(regSalesNo);
			hpd.setReceivableReceiptOrder(1);
			hpd.setReceivableReceiptFormat(1);
			//hpd.setReceivable(hpd.getReceivable() - item.getDeposit());
			hpd.setReceivableRemittance(hpd.getReceivableRemittance() + remittance);
			hpd.setReceivableTransfer(hpd.getReceivableTransfer() + transfer);
			hpd.setReceivableChange(hpd.getReceivableChange() + change);
			hpd.setReceivableDate(GrDate.dateToTimestamp(item.getProcessDate()));
			hpd.setUpdUser(page.getHansokuUserDto().getHaUserId());

			hirePurchaseDetailsDao.update(hpd);
		}

//----------------------------------------
//売上金額は更新しない。
//----------------------------------------
//		// 対象商品がコースチケットの場合更新する
//		if (HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(sd.getSadTicketKbn())) {
//
//			////////販売済コースチケット/////////
//			Integer salesCourseTicketsNo;
//
//			SalesCourseTicketsDto sct = salesCourseTicketsDao.selectBySales(
//					item.getCompanyCd(),
//					item.getOfficeCd(),
//					item.getTermId(),
//					item.getSalesNo(),
//					item.getSalesDetailsNo());
//			{
//				sct.setSaleProceedsRemittance(remittance);
//				sct.setSaleProceedsTransfer(transfer);
//				sct.setSaleProceedsChange(change);
//				sct.setSaleProceedsReceivable(sct.getSaleProceedsReceivable() - remittance - transfer - change);
//				sct.setUpdUser(page.getHansokuUserDto().getHaUserId());
//
//				salesCourseTicketsDao.update(sct);
//
//				salesCourseTicketsNo = sct.getSalesCourseTicketsNo();
//			}
//
//			////////販売済コースチケット明細/////////
//			{
//				List<SalesCourseTicketsDetailsDto> list = salesCourseTicketsDetailsDao.selectBySalesCourseTicketsNo(
//								item.getCompanyCd(),
//								item.getOfficeCd(),
//								item.getTermId(),
//								salesCourseTicketsNo);
//
//				BigDecimal bdSctSalesProceeds = new BigDecimal(sct.getSaleProceeds());
//				BigDecimal bdRemittance = new BigDecimal(remittance);
//				BigDecimal bdTransfer = new BigDecimal(transfer);
//				BigDecimal bdChange = new BigDecimal(change);
//				for (SalesCourseTicketsDetailsDto e : list) {
//					BigDecimal bdSalesProceeds = new BigDecimal(e.getSaleProceeds());
//					BigDecimal bdDivide = bdSalesProceeds.divide(bdSctSalesProceeds, 2, BigDecimal.ROUND_HALF_DOWN);
//
//					Long sctdRemittance = Math.round((bdRemittance.multiply(bdDivide)).doubleValue());
//					Long sctdTransfer = Math.round((bdTransfer.multiply(bdDivide)).doubleValue());
//					Long sctdChange = Math.round((bdChange.multiply(bdDivide)).doubleValue());
//					e.setSaleProceedsRemittance(e.getSaleProceedsRemittance() +  sctdRemittance.intValue());
//					e.setSaleProceedsTransfer(e.getSaleProceedsTransfer() + sctdTransfer.intValue());
//					e.setSaleProceedsChange(e.getSaleProceedsChange() + sctdChange.intValue());
//					e.setSaleProceedsReceivable(
//							e.getSaleProceedsReceivable()
//							- sctdRemittance.intValue()
//							- sctdTransfer.intValue()
//							- sctdChange.intValue());
//					e.setUpdUser(page.getHansokuUserDto().getHaUserId());
//
//					salesCourseTicketsDetailsDao.update(e);
//				}
//			}
//		}
	}

	/**
	 * インポート売掛金処理
	 * @param page
	 * @param item
	 */
	private void updateHirePurchaseImport(Hmma017A9Page page, RecievableDepositDto item) {

		Timestamp now = GrDate.getSysTimestamp();

		int remittance = HmConst.HCD_DEPOSIT_KIND_REMITTANCE.equals(item.getDepositKind()) ? item.getDeposit() : 0;
		int transfer = HmConst.HCD_DEPOSIT_KIND_TRANSFER.equals(item.getDepositKind()) ? item.getDeposit() : 0;
		int change = HmConst.HCD_DEPOSIT_KIND_CHANGE.equals(item.getDepositKind()) ? item.getDeposit() : 0;

		HirePurchaseImportDto hp = hirePurchaseImportDao.selectById(
				item.getCompanyCd(),
				item.getOfficeCd(),
				item.getSalesDetailsNo());

		HirePurchaseImportDetailsDto hpd = hirePurchaseImportDetailsDao.selectById(
				item.getCompanyCd(),
				item.getOfficeCd(),
				item.getSalesDetailsNo(),
				hp.getPaidCount() + 1);

		// 登録売上番号
		Integer regSalesNo = salesDao.getNextvalSalesNoSeq();

		////////分割払レシート/////////
		{
			HirePurchaseReceiptDto e = new HirePurchaseReceiptDto();

			e.setCompanyCd(item.getCompanyCd());
			e.setOfficeCd(item.getOfficeCd());
			e.setTermId("0");
			e.setSalesNo(regSalesNo);
			e.setTotal(item.getDeposit());
			e.setDepositCash(0);
			e.setDepositCredit(0);
			e.setDepositTicket(0);
			e.setChange(0);
			e.setConsumptionTax(0);
			e.setRegUser(page.getHansokuUserDto().getHaUserId());
			e.setRegDate(now);
			e.setUpdUser(page.getHansokuUserDto().getHaUserId());
			e.setTimestamp(now);
			e.setDepositRemittance(remittance);
			e.setDepositTransfer(transfer);
			e.setDepositChange(change);

			hirePurchaseReceiptDao.insert(e);
		}

		// 対象商品の売掛金合計金額 <> 支払済合計金額の時のみ登録する
		if (!item.getDeposit().equals(item.getReceivable())) {

			////////売掛金支払履歴/////////
			HirePurchaseImportDetailsDto e = new HirePurchaseImportDetailsDto();

			e.setCompanyCd(item.getCompanyCd());
			e.setOfficeCd(item.getOfficeCd());
			e.setHirePurchaseImportNo(item.getSalesDetailsNo());
			e.setHpRoundNo(hpd.getHpRoundNo() + 1);
			e.setReceivableOfficeCd(0);
			e.setReceivableTermId(null);
			e.setReceivableSalesNo(0);
			e.setReceivableReceiptOrder(0);
			e.setReceivableReceiptFormat(1);
			e.setReceivable(item.getReceivable() - item.getDeposit());
			e.setReceivableCash(0);
			e.setReceivableCredit(0);
			e.setReceivableTicket(0);
			e.setReceivableDate(null);
			e.setDeleteFlg(false);
			e.setRegUser(page.getHansokuUserDto().getHaUserId());
			e.setRegDate(now);
			e.setUpdUser(page.getHansokuUserDto().getHaUserId());
			e.setTimestamp(now);

			hirePurchaseImportDetailsDao.insert(e);
		}

		////////分割払/////////
		{
			hp.setPaidCount(hp.getPaidCount() + 1);
			hp.setPaidTotal(hp.getPaidTotal() + item.getDeposit());
			hp.setReceivable(hp.getReceivable() - item.getDeposit());
			hp.setReceivableRemittance(hp.getReceivableRemittance() + remittance);
			hp.setReceivableTransfer(hp.getReceivableTransfer() + transfer);
			hp.setReceivableChange(hp.getReceivableChange() + change);
			hp.setReceivableLastUpdate(GrDate.dateToTimestamp(item.getProcessDate()));
			hp.setUpdUser(page.getHansokuUserDto().getHaUserId());
			if (hp.getReceivable() == 0) {
				hp.setReceivableCompletedDate(GrDate.dateToTimestamp(item.getProcessDate()));
				hp.setReceivableCompletedFlg(true);
			}

			hirePurchaseImportDao.update(hp);
		}

		////////売掛金支払履歴/////////
		{
			hpd.setReceivableOfficeCd(item.getOfficeCd());
			hpd.setReceivableTermId("0");
			hpd.setReceivableSalesNo(regSalesNo);
			hpd.setReceivableReceiptOrder(1);
			hpd.setReceivableReceiptFormat(1);
			//hpd.setReceivable(hpd.getReceivable() - item.getDeposit());
			hpd.setReceivableRemittance(hpd.getReceivableRemittance() + remittance);
			hpd.setReceivableTransfer(hpd.getReceivableTransfer() + transfer);
			hpd.setReceivableChange(hpd.getReceivableChange() + change);
			hpd.setReceivableDate(GrDate.dateToTimestamp(item.getProcessDate()));
			hpd.setUpdUser(page.getHansokuUserDto().getHaUserId());
			hpd.setReceivableAccountingDate(now);

			hirePurchaseImportDetailsDao.update(hpd);
		}
	}
}
