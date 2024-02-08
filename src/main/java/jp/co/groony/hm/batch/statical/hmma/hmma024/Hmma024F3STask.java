package jp.co.groony.hm.batch.statical.hmma.hmma024;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.transaction.Status;
import javax.transaction.UserTransaction;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.ConsumptionTaxRateDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HirePurchaseDao;
import jp.co.groony.hm.dao.HirePurchaseDetailsDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuVisitInfoDao;
import jp.co.groony.hm.dao.PointAddAddDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.hm.dao.SalesDetailsTaxDao;
import jp.co.groony.hm.dao.SalesGroupDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeGoodsDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeGoodsDetailsDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeePaymentDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeTicketsDao;
import jp.co.groony.hm.dao.SalesStaffDao;
import jp.co.groony.hm.dao.SalesStaffTaxDao;
import jp.co.groony.hm.dao.SalesTaxDao;
import jp.co.groony.hm.dao.SequenceDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HirePurchaseDetailsDto;
import jp.co.groony.hm.dto.HirePurchaseDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuVisitInfoDto;
import jp.co.groony.hm.dto.PointAddAddDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesDetailsTaxDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.SalesGroupDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.dto.SalesStaffDto;
import jp.co.groony.hm.dto.SalesStaffTaxDto;
import jp.co.groony.hm.dto.SalesTaxDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.util.GrDate;

/**
 * 月会費バッチ
 */
public class Hmma024F3STask extends HmSTask {

	private static Logger clog = Logger.getLogger(Hmma024F3STask.class);

	/**
	 * KokyakuVisitInfoDAO
	 */
	public KokyakuVisitInfoDao kokyakuVisitInfoDao;

	/**
	 * 購入済月会費商品DAO
	 */
	public SalesMonthlyMembershipFeeGoodsDao salesMonthlyMembershipFeeGoodsDao;

	/**
	 * 購入済月会費商品チケットDAO
	 */
	public SalesMonthlyMembershipFeeTicketsDao salesMonthlyMembershipFeeTicketsDao;

	/**
	 * ポイント付与DAO
	 */
	public PointAddAddDao pointAddAddDao;

	/**
	 * 購入済月会費商品支払DAO
	 */
	public SalesMonthlyMembershipFeePaymentDao salesMonthlyMembershipFeePaymentDao;

	/**
	 * 顧客マスタDAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 商品明細DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * 購入済月会費商品詳細DAO
	 */
	public SalesMonthlyMembershipFeeGoodsDetailsDao salesMonthlyMembershipFeeGoodsDetailsDao;

	/**
	 * 販促ユーザDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 商品グループDAO
	 */
	public GoodsGroupDao goodsGroupDao;

	/**
	 * 売上DAO
	 */
	public SalesDao salesDao;

	/**
	 * POS管理DAO
	 */
	public PosSystemManageDao posSystemManageDao;

	/**
	 * 売上明細消費税DAO
	 */
	public SalesDetailsDao salesDetailsDao;

	/**
	 * 売上消費税DAO
	 */
	public SalesTaxDao salesTaxDao;

	/**
	 * シーケンスDAO
	 */
	public SequenceDao sequenceDao;
	/**
	 * 売上明細消費税DAO
	 */
	public SalesDetailsTaxDao salesDetailsTaxDao;

	/**
	 * スタッフ売上DAO
	 */
	public SalesStaffDao salesStaffDao;

	/**
	 * スタッフ売上消費税DAO
	 */
	public SalesStaffTaxDao salesStaffTaxDao;

	/**
	 * 売上グループDAO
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
	 * 消費税率DAO
	 */
	public ConsumptionTaxRateDao consumptionTaxRateDao;

	/**
	 * 商品テーブルDAO
	 */
	public GoodsDao goodsDao;

	/**
	 * ユーザートランザクション
	 */
	public UserTransaction userTransaction;

	/**
	 * バッチ処理の実行
	 *
	 * @throws Exception
	 */
	public void executeTask() throws Exception {

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {
			// 月会費バッチ
			monthlyMembershipBatch();

		} catch (Exception e) {
			this.exceptionPrint(e);
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
	}

	/**
	 * 月会費バッチ
	 *
	 * @throws Exception
	 */
	private void monthlyMembershipBatch() throws Exception {

		clog.info("■■■■■月会費バッチSTART■■■■■");

		// 今日の日付を取得します
		Timestamp ts = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), GrDate.HOUR);
		SalesMonthlyMembershipFeeGoodsDto[] salesFeeGoodsDtoList;
		int allCnt = this.salesMonthlyMembershipFeeGoodsDao.getSalesMonthlyMembershipFeeGoodsDataUpToDateCount(ts, 0, 0);
		int currentCnt = 0;
		int dispCntFrom = 0;
		int dispCnt = 1000;
		int loopCnt = 0;
		do {
			salesFeeGoodsDtoList = this.salesMonthlyMembershipFeeGoodsDao.getSalesMonthlyMembershipFeeGoodsDataUpToDate(ts, dispCntFrom, dispCnt);
			if (salesFeeGoodsDtoList != null && salesFeeGoodsDtoList.length > 0) {
				for (SalesMonthlyMembershipFeeGoodsDto salesFeeGoodsDto : salesFeeGoodsDtoList) {
					try {
						// トランザクション開始前コミット
						if (Status.STATUS_ACTIVE == this.userTransaction.getStatus()) {
							this.userTransaction.commit();
						}
						this.userTransaction.begin();
						this.makeData(salesFeeGoodsDto);
						this.userTransaction.commit();
						Thread.sleep(100);
					} catch(Exception e) {
						this.userTransaction.rollback();
						this.exceptionPrint(e);
					}
				}
			}
			currentCnt += salesFeeGoodsDtoList.length;
			loopCnt++;
			dispCntFrom = dispCnt * loopCnt;
		}while(currentCnt < allCnt);
		clog.info("■■■■■月会費バッチEND■■■■■");
	}

	/**
	 * @param salesFeeGoodsDto
	 * @throws Exception
	 */
	private void makeData(SalesMonthlyMembershipFeeGoodsDto salesFeeGoodsDto) throws Exception {
		clog.info("■■■■■商品月会費バッチSTART■■■■■ goods_id:" + salesFeeGoodsDto.getGoodsId());
		// 顧客マスタ dto
		KokyakuDto kokyakuDto = kokyakuDao.selectById(salesFeeGoodsDto.getCompanyCd(),
				salesFeeGoodsDto.getKokyakuCd());
		// 販促ユーザ dto
		HansokuUserDto hansokuUserDto = hansokuUserDao.selectById(salesFeeGoodsDto.getCompanyCd(),
				salesFeeGoodsDto.getContractPersonnel());
		// 商品明細 dto
		GoodsDetailsDto goodsDetailsDto = goodsDetailsDao.selectByGoodsId(salesFeeGoodsDto.getCompanyCd(),
				salesFeeGoodsDto.getOfficeCd(), salesFeeGoodsDto.getGoodsId());
		// 商品グループ dto
		GoodsGroupDto goodsGroupDto = goodsGroupDao.selectById(salesFeeGoodsDto.getCompanyCd(),
				salesFeeGoodsDto.getGoodsGroup());

		List<SalesMonthlyMembershipFeeGoodsDetailsDto> salesFeeGoodsDetailsDtoList =
				salesMonthlyMembershipFeeGoodsDetailsDao.selectDetailsByIdgoods(
						salesFeeGoodsDto.getCompanyCd(), salesFeeGoodsDto.getOfficeCd(),
						salesFeeGoodsDto.getTermId(), salesFeeGoodsDto.getSmmfgNo());

		// POS管理 dto
		PosSystemManageDto psmDto = selectOffice(salesFeeGoodsDto.getCompanyCd(),
				salesFeeGoodsDto.getOfficeCd());

		KokyakuVisitInfoDto kokyakuVisitInfoDto = kokyakuVisitInfoDao.selectById(
				salesFeeGoodsDto.getCompanyCd(), salesFeeGoodsDto.getOfficeCd(),
				kokyakuDto.getKyaKaiinNo());

		SalesDto sales = new SalesDto();
		// salesにデータを挿入する
		insertSales(sales, salesFeeGoodsDto, kokyakuDto, psmDto, hansokuUserDto, kokyakuVisitInfoDto);
		// 売上データシーケンスカレント取得
		sales.setSalGroupNo(sequenceDao.getNextvalSalesSalGroupNoSeq());

		SalesTaxDto salesTax = new SalesTaxDto();
		// SalesTaxDtoにデータを挿入する
		insertSalesTax(salesTax, sales);

		SalesDetailsDto salesDetailsOut = new SalesDetailsDto();
		// SalesDetailsDtoにデータを挿入する
		insertSalesDetails(salesDetailsOut, sales, salesFeeGoodsDto, goodsDetailsDto, hansokuUserDto);

		SalesDetailsTaxDto salesDetailsTaxOut = new SalesDetailsTaxDto();
		salesDetailsTaxOut = createSalesDetailsTaxDto(salesFeeGoodsDto, salesDetailsTaxOut);

		// 売上時商品消費税額
		sales.setSalConsumptionTax(salesDetailsTaxOut.getConsumptionTax());
		salesTax.setCashConsumptionTax(sales.getSalConsumptionTax());

		if (sales.getSalConsumptionTax() == 0) {
			sales.setSalInConsumptionPrice(salesDetailsTaxOut.getConsumptionTaxPrice());
			sales.setSalInConsumptionTax(salesDetailsTaxOut.getConsumptionTax());
		} else if (sales.getSalConsumptionTax() == 1) {
			sales.setSalExConsumptionPrice(salesDetailsTaxOut.getConsumptionTaxPrice());
			sales.setSalExConsumptionTax(salesDetailsTaxOut.getConsumptionTax());
		}
		// SalesDetailsTaxDtoにデータを挿入する
		insertSalesDetailsTax(salesDetailsTaxOut, salesDetailsOut);

		SalesStaffDto salesStaffOut = new SalesStaffDto();
		// SalesStaffDtoにデータを挿入する
		insertSalesStaffOut(salesStaffOut, sales, salesDetailsOut);

		SalesStaffTaxDto salesStaffTaxOut = new SalesStaffTaxDto();
		// SalesStaffTaxDtoにデータを挿入する
		insertSalesStaffTaxOut(salesStaffTaxOut, salesStaffOut, salesDetailsTaxOut);

		SalesGroupDto salesGroupOut = new SalesGroupDto();
		// SalesGroupDtoにデータを挿入する
		insertSalesGroupOut(salesGroupOut, sales, salesFeeGoodsDto, goodsGroupDto);

		// HirePurchaseDtoにデータを挿入する
		HirePurchaseDto hireaPurchaseOut = new HirePurchaseDto();
		// HirePurchaseDetailsDtoにデータを挿入する
		HirePurchaseDetailsDto hirePurchaseDetailsOut = new HirePurchaseDetailsDto();

		// 購入済月会費商品のステータスが売掛のとき
		if (salesFeeGoodsDto.getStatus() == 1) {
			// HirePurchaseDtoにデータを挿入する
			insertHirePurchaseOut(sales, hireaPurchaseOut, salesDetailsOut);
			// HirePurchaseDetailsDtoにデータを挿入する
			insertHirePurchaseOut(hirePurchaseDetailsOut, hireaPurchaseOut);

			statusReceivable(sales, salesDetailsOut, salesTax ,salesStaffOut ) ;
		}

		// 購入済月会費商品支払にデータを挿入する
		SalesMonthlyMembershipFeePaymentDto feePayment = new SalesMonthlyMembershipFeePaymentDto();
		insertFeePayment(feePayment,salesFeeGoodsDto , sales) ;

		List<SalesMonthlyMembershipFeeTicketsDto> feeTicketsDtoList =
				new ArrayList<SalesMonthlyMembershipFeeTicketsDto>();
		SalesMonthlyMembershipFeeTicketsDto feeTicketsDto = new SalesMonthlyMembershipFeeTicketsDto();

		insertFeeTicketsDto(feeTicketsDto, salesFeeGoodsDetailsDtoList,
				 salesFeeGoodsDto, feePayment,feeTicketsDtoList);

		// データをテーブルごとに入力する
		insertInDAO(sales, salesTax, salesDetailsOut, salesDetailsTaxOut, salesStaffOut, salesStaffTaxOut,
				salesGroupOut, feePayment,feeTicketsDtoList, hirePurchaseDetailsOut,
				hireaPurchaseOut, salesFeeGoodsDto,kokyakuDto);

		// 次回売上計上日を更新処理
		updateNextSalesPostingDate(salesFeeGoodsDto);
		clog.info(salesFeeGoodsDto.getGoodsId() + " ■■■■■商品月会費バッチEND■■■■■ ");
	}

	/**
	 * データをテーブルごとに入力する
	 *
	 * @param sales
	 * @param salesTax
	 * @param salesDetailsOut
	 * @param salesDetailsTaxOut
	 * @param salesStaffOut
	 * @param salesStaffTaxOut
	 * @param salesGroupOut
	 * @param feePayment
	 * @param feeTicketsDto
	 * @param hirePurchaseDetailsOut
	 * @param hireaPurchaseOut
	 * @param salesFeeGoodsDto
	 * @param kokyakuDto
	 */
	private void insertInDAO(SalesDto sales, SalesTaxDto salesTax, SalesDetailsDto salesDetailsOut,
			SalesDetailsTaxDto salesDetailsTaxOut, SalesStaffDto salesStaffOut, SalesStaffTaxDto salesStaffTaxOut,
			SalesGroupDto salesGroupOut, SalesMonthlyMembershipFeePaymentDto feePayment,
			List<SalesMonthlyMembershipFeeTicketsDto> feeTicketsDtoList, HirePurchaseDetailsDto hirePurchaseDetailsOut,
			HirePurchaseDto hireaPurchaseOut, SalesMonthlyMembershipFeeGoodsDto salesFeeGoodsDto, KokyakuDto kokyakuDto) {

		salesDao.insert(sales);
		// 売上データシーケンスカレント取得
		Integer salesNo = salesDao.getCurrvalSalesNoSeq();

		salesTax.setSalesNo(salesNo);
		salesTaxDao.insert(salesTax);

		salesDetailsOut.setSalesNo(salesNo);
		salesDetailsDao.insert(salesDetailsOut);
		// 売上明細データシーケンス新規採番
		Integer salesDetailsNo = salesDetailsDao.getCurrvalSalesDetailsNoSeq();

		salesDetailsTaxOut.setSalesNo(salesNo);
		salesDetailsTaxOut.setSalesDetailsNo(salesDetailsNo);
		salesDetailsTaxDao.insert(salesDetailsTaxOut);

		salesStaffOut.setSalesNo(salesNo);
		salesStaffOut.setSalesDetailsNo(salesDetailsNo);
		salesStaffDao.insert(salesStaffOut);
		Integer salesStaffNo = salesStaffDao.getCurrvalSalesStaffNoSeq();

		salesStaffTaxOut.setSalesStaffNo(salesStaffNo);
		salesStaffTaxDao.insert(salesStaffTaxOut);

		salesGroupOut.setSalesNo(salesNo);
		salesGroupDao.insert(salesGroupOut);

		feePayment.setSmmfpSalesDetailsNo(salesDetailsNo);
		feePayment.setSmmfpSalesNo(salesNo);
		salesMonthlyMembershipFeePaymentDao.insert(feePayment);
		Integer smmfpNo = salesMonthlyMembershipFeePaymentDao.getCurrvalSmmfpNoSeq();

		for (SalesMonthlyMembershipFeeTicketsDto feeTicketsDto : feeTicketsDtoList) {
			feeTicketsDto.setSmmfpNo(smmfpNo);
			salesMonthlyMembershipFeeTicketsDao.insert(feeTicketsDto);
		}

		// 購入済月会費商品のステータスが売掛のとき
		if (salesFeeGoodsDto.getStatus() == 1) {
			hireaPurchaseOut.setSalesNo(salesNo);
			hireaPurchaseOut.setSalesDetailsNo(salesDetailsNo);
			hirePurchaseDao.insert(hireaPurchaseOut);
			hirePurchaseDetailsOut.setSalesNo(salesNo);
			hirePurchaseDetailsOut.setSalesDetailsNo(salesDetailsNo);
			hirePurchaseDetailsDao.insert(hirePurchaseDetailsOut);
		}
		// 購入済月会費商品のステータスが継続のとき
		else if (salesFeeGoodsDto.getStatus() == 0) {
			PointAddAddDto pointAddAddOut = new PointAddAddDto();
			// PointAddAddDtoにデータを挿入する
			insertPointAddAddOut(pointAddAddOut, sales, kokyakuDto);
			pointAddAddOut.setSalesNo(salesNo);
			pointAddAddDao.insert(pointAddAddOut);
		}
	}

	/**
	 * nextSalesPostingDayを更新する
	 *
	 * @param salesFeeGoodsDto
	 */
	private void updateNextSalesPostingDate(SalesMonthlyMembershipFeeGoodsDto salesFeeGoodsDto) {
		// 次回売上計上日
		salesFeeGoodsDto.setNextSalesPostingDate(GrDate.setDate(salesFeeGoodsDto.getNextSalesPostingDate(), 1));
		salesFeeGoodsDto.setNextSalesPostingDate(GrDate.addMonth(salesFeeGoodsDto.getNextSalesPostingDate(), 1));
		if (GrDate.monthEndDayByDate(salesFeeGoodsDto.getNextSalesPostingDate()) < salesFeeGoodsDto.getSalesPostingDay()) {
			salesFeeGoodsDto.setNextSalesPostingDate(GrDate.setDate(salesFeeGoodsDto.getNextSalesPostingDate(),
					GrDate.monthEndDayByDate(salesFeeGoodsDto.getNextSalesPostingDate())));
		} else {
			salesFeeGoodsDto.setNextSalesPostingDate(GrDate.setDate(salesFeeGoodsDto.getNextSalesPostingDate(),
					salesFeeGoodsDto.getSalesPostingDay()));
		}

		// 利用開始日
		salesFeeGoodsDto.setUseStartDate(GrDate.setDate(salesFeeGoodsDto.getUseStartDate(), 1));
		salesFeeGoodsDto.setUseStartDate(GrDate.addMonth(salesFeeGoodsDto.getUseStartDate(), 1));

		//有効期限
		salesFeeGoodsDto.setExpirationDate(GrDate.setDate(salesFeeGoodsDto.getExpirationDate(), 1));
		salesFeeGoodsDto.setExpirationDate(GrDate.addMonth(salesFeeGoodsDto.getExpirationDate(), 1));
		if (GrDate.monthEndDayByDate(salesFeeGoodsDto.getExpirationDate()) < salesFeeGoodsDto.getDeadline()) {
			salesFeeGoodsDto.setExpirationDate(GrDate.setDate(salesFeeGoodsDto.getExpirationDate(),
					GrDate.monthEndDayByDate(salesFeeGoodsDto.getExpirationDate())));
		} else {
			salesFeeGoodsDto.setExpirationDate(GrDate.setDate(salesFeeGoodsDto.getExpirationDate(),
					salesFeeGoodsDto.getDeadline()));
		}
		salesMonthlyMembershipFeeGoodsDao.update(salesFeeGoodsDto);
	}

	/**
	 * 会社コードとオフィスコードをキーにPOS管理DTOを取得する。
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return PosSystemManageDto
	 */
	private PosSystemManageDto selectOffice(Integer companyCd, Integer officeCd) {
		return this.posSystemManageDao.selectByCoOfId(companyCd, officeCd);
	}

	/**
	 * sales挿入データ
	 *
	 * @param sales
	 * @param salesFeeGoodsDto
	 * @param kokyakuDto
	 * @param psmDto
	 * @param hansokuUserDto
	 * @param kokyakuVisitInfoDto
	 * @return SalesDto
	 */
	private SalesDto insertSales(SalesDto sales, SalesMonthlyMembershipFeeGoodsDto salesFeeGoodsDto,
			KokyakuDto kokyakuDto, PosSystemManageDto psmDto, HansokuUserDto hansokuUserDto,
			KokyakuVisitInfoDto kokyakuVisitInfoDto) {
		sales.setCompanyCd(salesFeeGoodsDto.getCompanyCd());
		sales.setOfficeCd(salesFeeGoodsDto.getOfficeCd());
		sales.setSalTermId("0");
		sales.setSalSalesDate(GrDate.getSysTimestamp());
		sales.setSalConsumerKbn(hmCommonLogic.getConsumerKbn(kokyakuDto.getKyaNendai(), kokyakuDto.getKyaSex()));
		sales.setSalKaiinNo(kokyakuDto.getKyaKaiinNo());
		sales.setSalHeadCount(0);
		sales.setSalDouki(null);
		sales.setSalSaleFlg(false);
		sales.setSalHaUserId(salesFeeGoodsDto.getContractPersonnel());
		sales.setSalSaleProceedsCash(salesFeeGoodsDto.getSaleProceeds());
		sales.setSalOpenDate(salesFeeGoodsDto.getNextSalesPostingDate());
//		Timestamp salOpenDate = new Timestamp(sales.getSalOpenDate().getTime());
//		sales.setSalConsumptionTaxRate(
//				consumptionTaxRateDao.selectCtrRateByCompanyCdDate(salesFeeGoodsDto.getCompanyCd(), salOpenDate));
		sales.setSalConsumptionTaxRate(consumptionTaxRateDao.selectCtrRateByCompanyCdDate(
				salesFeeGoodsDto.getCompanyCd(), GrDate.dateToTimestamp(sales.getSalOpenDate())));
		sales.setSalSaleProceeds(salesFeeGoodsDto.getSaleProceeds());
		sales.setSalSubtotal(sales.getSalSaleProceeds());
		sales.setSalDiscountKbn(null);
		sales.setSalDiscountPrice(0);
		sales.setSalDiscountPercent(0);
		sales.setSalDepositCash(sales.getSalSaleProceedsCash());
		sales.setSalDepositCredit(0);
		sales.setSalDepositTicket(0);
		sales.setSalUsePoint(0);
		sales.setSalTotal(sales.getSalSaleProceeds());
		sales.setSalChange(0);
		sales.setSalAccrualPoint(
				calculateSalesAccrualPoint(salesFeeGoodsDto.getCompanyCd(), salesFeeGoodsDto.getOfficeCd(), sales));
		sales.setSalTotalPoint(
				kokyakuDao.selectKokyakuPoint(salesFeeGoodsDto.getCompanyCd(), salesFeeGoodsDto.getKokyakuCd())
						+ sales.getSalAccrualPoint());
		sales.setSalReturnedFlg("0");
		sales.setSalReturnedOfficeCd(0);
		sales.setSalReturnedTermId(null);
		sales.setSalReturnedResheetNo(0);
		sales.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		sales.setRegDate(GrDate.getSysTimestamp());
		sales.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		sales.setTimestamp(GrDate.getSysTimestamp());
		sales.setSalWeekCd(GrDate.getDayOfWeekNumber(sales.getSalOpenDate()));
		sales.setSalPointTarget(psmDto.getPsmPointTarget());
		sales.setSalPointCreatePercent(psmDto.getPsmPointCreatePercent());
		sales.setSalPointCreatePrice(psmDto.getPsmPointCreatePrice());
		sales.setSalPointCreateKbn(psmDto.getPsmPointCreateKbn());
		sales.setSalPointActive(psmDto.isPsmPointActive());
		sales.setSalPointCashKbn(psmDto.getPsmPointCashKbn());
		sales.setSalPointCreditKbn(psmDto.getPsmPointCreditKbn());
		sales.setSalPointTicketKbn(psmDto.getPsmPointTicketKbn());
		sales.setSalPointPointKbn(psmDto.getPsmPointPointKbn());
		sales.setSalPointDiscountKbn(psmDto.getPsmPointDiscountKbn());
		sales.setSalPointCouponKbn(psmDto.getPsmPointCouponKbn());
		sales.setSalDiscount(0);
		sales.setSalDiscountCoupon(0);
		sales.setSalGoodsDiscountSubtotal(sales.getSalSaleProceeds());
		sales.setSalHaUserName(hansokuUserDto.getHaUserName());
		sales.setSalKyaName(salesFeeGoodsDto.getKyaName());
		sales.setSalKyaTantouCd(kokyakuDto.getKyaTantouCd());
		sales.setSalKyaTantouName(hansokuUserDto.getHaUserName());
		sales.setSalOpenDate(salesFeeGoodsDto.getNextSalesPostingDate());
		sales.setSalNominateFlg(false);
		sales.setSalGoodsSubtotal(sales.getSalSaleProceeds());
		sales.setSalReturnedOpenDate(null);
		if(kokyakuVisitInfoDto != null) {
			sales.setSalOfficeVisitCnt(kokyakuVisitInfoDto.getKviVisitCount());
		}else {
			sales.setSalOfficeVisitCnt(0);
		}

		sales.setSalSalesTrendTotalFlg(false);
		sales.setSalPointVisit(psmDto.getPsmPointVisit());
		sales.setSalPointConsumptionTaxKbn(psmDto.getPsmPointConsumptionTaxKbn());
		sales.setSalGdPostageFreeFlg(false);
		sales.setSalCompanySalesFlag(false);
		sales.setSalReceivable(0);
		sales.setSalPointReceivableKbn(psmDto.getPsmPointReceivableKbn());
		sales.setSalSaleProceedsCredit(0);
		sales.setSalSaleProceedsTicket(0);
		sales.setSalSaleProceedsReceivable(0);
		sales.setSalDiscountAll(0);
		sales.setSalDiscountGoods(0);
		sales.setSalDiscountCouponGoods(0);
		sales.setSalUseCharge(0);
		sales.setSalMemo(null);
		sales.setSalKumikyakuPayerKaiinNo(null);
		sales.setSalSaleProceedsTaxfree(0);
		sales.setSalKmDiscountPrice(0);
		sales.setSalKmDiscountPercent(0);
		sales.setSalDiscountKm(0);
		sales.setSalPointKmKbn(psmDto.isPsmPointKmKbn());
		sales.setSalDepositRemittance(0);
		sales.setSalDepositTransfer(0);
		sales.setSalDepositChange(0);
		sales.setMinusSalesFlg(false);
		sales.setSalesTicketsKbn(0);
		sales.setIntroductionFlag(false);
		sales.setSalDiscountTicketSales(0);
		sales.setSalDiscountTicketGoods(0);
		sales.setSalPointDiscountTicketKbn(psmDto.getPsmPointDiscountKbn());
		sales.setSalPointDenominationFlag(psmDto.isPsmPointDenominationFlag());
		sales.setSalPointCreateCashPercent(psmDto.getPsmPointCreateCashPercent());
		sales.setSalPointCreateCreditPercent(psmDto.getPsmPointCreateCreditPercent());
		sales.setSalPointCreateTicketPercent(psmDto.getPsmPointCreateTicketPercent());
		sales.setSalPointCreatePointPercent(psmDto.getPsmPointCreatePointPercent());
		sales.setSalPointCreateReceivablePercent(psmDto.getPsmPointCreateReceivablePercent());
		sales.setSalPointCreateCashPrice(psmDto.getPsmPointCreateCashPrice());
		sales.setSalPointCreateCreditPrice(psmDto.getPsmPointCreateCreditPrice());
		sales.setSalPointCreateTicketPrice(psmDto.getPsmPointCreateTicketPrice());
		sales.setSalPointCreatePointPrice(psmDto.getPsmPointCreatePointPrice());
		sales.setSalPointCreateReceivablePrice(psmDto.getPsmPointCreateReceivablePrice());

		return sales;
	}

	/**
	 * SalesDetailsDtoにデータを挿入する
	 *
	 * @param salesDetailsOut
	 * @param sales
	 * @param salesFeeGoodsDto
	 * @param goodsDetailsDto
	 * @param hansokuUserDto
	 * @return SalesDetailsDto
	 */
	private SalesDetailsDto insertSalesDetails(SalesDetailsDto salesDetailsOut, SalesDto sales,
			SalesMonthlyMembershipFeeGoodsDto salesFeeGoodsDto, GoodsDetailsDto goodsDetailsDto,
			HansokuUserDto hansokuUserDto) {
		salesDetailsOut.setCompanyCd(sales.getCompanyCd());
		salesDetailsOut.setOfficeCd(sales.getOfficeCd());
		salesDetailsOut.setSadTermId(sales.getSalTermId());
		salesDetailsOut.setSadAmount(1);
		salesDetailsOut.setSadGoodsPrice(salesFeeGoodsDto.getSaleProceeds());
		salesDetailsOut.setSadDiscountKbn(null);
		salesDetailsOut.setSadDiscountPrice(0);
		salesDetailsOut.setSadDiscountPercent(0);
		salesDetailsOut.setSadDiscount(0);
		salesDetailsOut.setSadDiscountCoupon(0);
		salesDetailsOut.setSadDiscountCouponAmount(0);
		salesDetailsOut.setSadPointKbn("0");
		salesDetailsOut.setSadManualPoint(0);
		salesDetailsOut.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		salesDetailsOut.setRegDate(GrDate.getSysTimestamp());
		salesDetailsOut.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		salesDetailsOut.setTimestamp(GrDate.getSysTimestamp());
		salesDetailsOut.setSadGoodsId(salesFeeGoodsDto.getGoodsId());
		salesDetailsOut.setSadGoodsTotal(salesDetailsOut.getSadGoodsPrice());
		salesDetailsOut.setSadGoodsName(salesFeeGoodsDto.getGoodsName());
		salesDetailsOut.setSadGoodsGroup(salesFeeGoodsDto.getGoodsGroup());
		salesDetailsOut.setSadOtherGoodsNo(1);
		salesDetailsOut.setSadOpenDate(sales.getSalOpenDate());
		salesDetailsOut.setSadSalesKbn("1");
		salesDetailsOut.setSadTicketKbn("3");
		salesDetailsOut.setSadSaleProceeds(salesDetailsOut.getSadGoodsPrice());
		salesDetailsOut.setSadSaleProceedsCash(salesDetailsOut.getSadGoodsPrice());
		salesDetailsOut.setSadSaleProceedsCredit(0);
		salesDetailsOut.setSadSaleProceedsTicket(0);
		salesDetailsOut.setSadSaleProceedsReceivable(0);
		salesDetailsOut.setSadUsePoint(0);
		salesDetailsOut.setSadDiscountAll(0);
		salesDetailsOut.setSadDiscountSales(0);
		salesDetailsOut.setSadDiscountCouponSales(0);
		salesDetailsOut.setSadUseCharge(0);
		salesDetailsOut.setSadReceivable(0);
		salesDetailsOut.setSadWorkingMins(null);
		salesDetailsOut.setSalesGoodsTantouId(salesFeeGoodsDto.getContractPersonnel());
		salesDetailsOut.setSalesGoodsTantouName(hansokuUserDto.getHaUserName());
		salesDetailsOut.setSalesPriceInputFlg(goodsDetailsDto.isGddPriceInputFlg());
		salesDetailsOut.setReservationSalesGoodsPrice(salesDetailsOut.getSadGoodsPrice());
		salesDetailsOut.setSadUsePremium(0);
		salesDetailsOut.setSadDeductPremium(0);
		salesDetailsOut.setSadDeductTaxPremium(0);
		salesDetailsOut.setSadDiscountKm(0);
		salesDetailsOut.setSadDiscountTicketSales(0);
		salesDetailsOut.setSadDiscountTicketGoods(0);
		salesDetailsOut.setTicketsMaxFlag(false);
		return salesDetailsOut;
	}

	/**
	 * SalesTaxDtoにデータを挿入する
	 *
	 * @param salesTax
	 * @param sales
	 * @return SalesTaxDto
	 */
	private SalesTaxDto insertSalesTax(SalesTaxDto salesTax, SalesDto sales) {
		salesTax.setCompanyCd(sales.getCompanyCd());
		salesTax.setOfficeCd(sales.getOfficeCd());
		salesTax.setTermId(sales.getSalTermId());
		salesTax.setCreditConsumptionTax(0);
		salesTax.setTicketConsumptionTax(0);
		salesTax.setReceivableConsumptionTax(0);

		salesTax.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		salesTax.setRegDate(GrDate.getSysTimestamp());
		salesTax.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		salesTax.setTimestamp(GrDate.getSysTimestamp());
		return salesTax;
	}

	/**
	 * SalesDetailsTaxDtoにデータを挿入する
	 *
	 * @param salesDetailsTaxOut
	 * @param salesDetailsOut
	 * @return SalesDetailsTaxDto
	 */
	private SalesDetailsTaxDto insertSalesDetailsTax(SalesDetailsTaxDto salesDetailsTaxOut,
			SalesDetailsDto salesDetailsOut) {
		salesDetailsTaxOut.setCompanyCd(salesDetailsOut.getCompanyCd());
		salesDetailsTaxOut.setOfficeCd(salesDetailsOut.getOfficeCd());
		salesDetailsTaxOut.setTermId(salesDetailsOut.getSadTermId());

		salesDetailsTaxOut.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		salesDetailsTaxOut.setRegDate(GrDate.getSysTimestamp());
		salesDetailsTaxOut.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		salesDetailsTaxOut.setUpdDate(GrDate.getSysTimestamp());

		return salesDetailsTaxOut;
	}

	/**
	 * SalesStaffDtoにデータを挿入する
	 *
	 * @param salesStaffOut
	 * @param sales
	 * @param salesDetailsOut
	 * @return SalesStaffDto
	 */
	private SalesStaffDto insertSalesStaffOut(SalesStaffDto salesStaffOut, SalesDto sales,
			SalesDetailsDto salesDetailsOut) {
		salesStaffOut.setCompanyCd(sales.getCompanyCd());
		salesStaffOut.setOfficeCd(sales.getOfficeCd());
		salesStaffOut.setTermId(sales.getSalTermId());
		salesStaffOut.setSalesStaffNo(salesStaffDao.getNextvalSalesStaffNoSeq());
		salesStaffOut.setSalesRoundNo(null);
		salesStaffOut.setHaUserId(sales.getSalHaUserId());
		salesStaffOut.setGoodsId(salesDetailsOut.getSadGoodsId());
		salesStaffOut.setUseKbn("0");
		salesStaffOut.setAllotmentRate(1.0);
		salesStaffOut.setSaleProceeds(salesDetailsOut.getSadSaleProceeds());
		salesStaffOut.setSaleProceedsCash(salesDetailsOut.getSadSaleProceedsCash());
		salesStaffOut.setSaleProceedsCredit(0);
		salesStaffOut.setSaleProceedsTicket(0);
		salesStaffOut.setSaleProceedsReceivable(0);
		salesStaffOut.setSaleProceedsCharge(0);
		salesStaffOut.setUsePoint(0);
		salesStaffOut.setDiscount(0);
		salesStaffOut.setDiscountSales(0);
		salesStaffOut.setDiscountGoods(0);
		salesStaffOut.setDiscountCouponSales(0);
		salesStaffOut.setDiscountCouponGoods(0);
		salesStaffOut.setAllotmentFlg(false);
		salesStaffOut.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		salesStaffOut.setRegDate(GrDate.getSysTimestamp());
		salesStaffOut.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		salesStaffOut.setTimestamp(GrDate.getSysTimestamp());
		salesStaffOut.setRegistKbn("0");
		salesStaffOut.setWorkPoint(null);
		salesStaffOut.setSctOfficeCd(null);
		salesStaffOut.setSctTermId(null);
		salesStaffOut.setDiscountKm(0);
		salesStaffOut.setDiscountTicketSales(0);
		salesStaffOut.setDiscountTicketGoods(0);
		salesStaffOut.setWorkingMins(salesDetailsOut.getSadWorkingMins());
		return salesStaffOut;
	}

	/**
	 * SalesStaffTaxDto にデータを挿入する
	 *
	 * @param salesStaffTaxOut
	 * @param salesStaffOut
	 * @param salesDetailsTaxOut
	 * @return SalesStaffTaxDto
	 */
	private SalesStaffTaxDto insertSalesStaffTaxOut(SalesStaffTaxDto salesStaffTaxOut, SalesStaffDto salesStaffOut,
			SalesDetailsTaxDto salesDetailsTaxOut) {
		salesStaffTaxOut.setCompanyCd(salesStaffOut.getCompanyCd());
		salesStaffTaxOut.setOfficeCd(salesStaffOut.getOfficeCd());
		salesStaffTaxOut.setTermId(salesStaffOut.getTermId());
		salesStaffTaxOut.setSalesStaffNo(salesStaffOut.getSalesStaffNo());
		salesStaffTaxOut.setRegistKbn("0");
		salesStaffTaxOut.setConsumptionTaxPrice(salesDetailsTaxOut.getConsumptionTaxPrice());
		salesStaffTaxOut.setConsumptionTax(salesDetailsTaxOut.getConsumptionTax());
		salesStaffTaxOut.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		salesStaffTaxOut.setRegDate(GrDate.getSysTimestamp());
		salesStaffTaxOut.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		salesStaffTaxOut.setUpdDate(GrDate.getSysTimestamp());
		return salesStaffTaxOut;

	}

	/**
	 * PointAddAddDtoにデータを挿入する
	 *
	 * @param pointAddAddOut
	 * @param sales
	 * @param kokyakuDto
	 * @return PointAddAddDto
	 */
	private PointAddAddDto insertPointAddAddOut(PointAddAddDto pointAddAddOut, SalesDto sales, KokyakuDto kokyakuDto) {
		pointAddAddOut.setCompanyCd(sales.getCompanyCd());
		pointAddAddOut.setOfficeCd(sales.getOfficeCd());
		pointAddAddOut.setTermId(sales.getSalTermId());
		pointAddAddOut.setKokyakuCd(kokyakuDto.getKokyakuCd());
		pointAddAddOut.setKyaKaiinNo(sales.getSalKaiinNo());
		pointAddAddOut.setAccrualPoint(sales.getSalAccrualPoint());
		pointAddAddOut.setUsePoint(0);
		pointAddAddOut.setAddFlag(false);
		pointAddAddOut.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		pointAddAddOut.setRegDate(GrDate.getSysTimestamp());
		pointAddAddOut.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		pointAddAddOut.setTimestamp(GrDate.getSysTimestamp());

		pointAddAddOut.setSubSalOfficeCd(null);
		pointAddAddOut.setSubSalTermId(null);
		pointAddAddOut.setSubSalesNo(null);
		pointAddAddOut.setKaiinMailRegisterFlg(false);
		return pointAddAddOut;
	}

	/**
	 * SalesGroupDto にデータを挿入する
	 *
	 * @param salesGroupOut
	 * @param sales
	 * @param salesFeeGoodsDto
	 * @param goodsGroupDto
	 * @return SalesGroupDto
	 */
	private SalesGroupDto insertSalesGroupOut(SalesGroupDto salesGroupOut, SalesDto sales,
			SalesMonthlyMembershipFeeGoodsDto salesFeeGoodsDto, GoodsGroupDto goodsGroupDto) {
		salesGroupOut.setCompanyCd(sales.getCompanyCd());
		salesGroupOut.setOfficeCd(sales.getOfficeCd());
		salesGroupOut.setTermId(sales.getSalTermId());
		salesGroupOut.setGoodsGroup(salesFeeGoodsDto.getGoodsGroup());
		salesGroupOut.setSagGoodsGroupTotal(sales.getSalSaleProceeds());
		salesGroupOut.setSagDiscountKbn(null);
		salesGroupOut.setSagDiscountPrice(0);
		salesGroupOut.setSagDiscountPercent(0);
		salesGroupOut.setSagDiscount(0);
		salesGroupOut.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		salesGroupOut.setRegDate(GrDate.getSysTimestamp());
		salesGroupOut.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		salesGroupOut.setTimestamp(GrDate.getSysTimestamp());
		salesGroupOut.setSagGoodsGroupName(goodsGroupDto.getGoodsGroupName());
		salesGroupOut.setSagAmount(1);
		salesGroupOut.setSagGoodsGroupTotalDiscounted(sales.getSalSaleProceeds());
		salesGroupOut.setSagGoodsGroupSubtotal(sales.getSalSaleProceeds());
		return salesGroupOut;
	}

	/**
	 * HirePurchaseDtoにデータを挿入する
	 * @param sales
	 * @param hireaPurchaseOut
	 * @param salesDetailsOut
	 * @return
	 */
	private HirePurchaseDto insertHirePurchaseOut( SalesDto sales,
			 HirePurchaseDto hireaPurchaseOut,SalesDetailsDto salesDetailsOut) {
		hireaPurchaseOut.setCompanyCd(sales.getCompanyCd());
		hireaPurchaseOut.setOfficeCd(sales.getOfficeCd());
		hireaPurchaseOut.setTermId(sales.getSalTermId());
		hireaPurchaseOut.setSalesDetailsNo(salesDetailsOut.getSalesDetailsNo());
		hireaPurchaseOut.setKaiinNo(sales.getSalKaiinNo());
		hireaPurchaseOut.setGoodsId(salesDetailsOut.getSadGoodsId());
		hireaPurchaseOut.setGoodsName(salesDetailsOut.getSadGoodsName());
		hireaPurchaseOut.setAmount(1);
		hireaPurchaseOut.setTotal(salesDetailsOut.getSadSaleProceeds());
		hireaPurchaseOut.setHandsel(0);
		hireaPurchaseOut.setHandselCash(0);
		hireaPurchaseOut.setHandselCredit(0);
		hireaPurchaseOut.setHandselTicket(0);
		hireaPurchaseOut.setHandselPoint(0);
//		Timestamp setHandselDate = new Timestamp(salesDetailsOut.getSadOpenDate().getTime());
//		hireaPurchaseOut.setHandselDate(setHandselDate);
		hireaPurchaseOut.setHandselDate(GrDate.dateToTimestamp(salesDetailsOut.getSadOpenDate()));
		hireaPurchaseOut.setPaidCount(0);
		hireaPurchaseOut.setPaidTotal(0);
		hireaPurchaseOut.setReceivable(salesDetailsOut.getSadSaleProceeds());
		hireaPurchaseOut.setReceivableCash(0);
		hireaPurchaseOut.setReceivableCredit(0);
		hireaPurchaseOut.setReceivableTicket(0);
		hireaPurchaseOut.setReceivableCompletedFlg(false);
		hireaPurchaseOut.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		hireaPurchaseOut.setRegDate(GrDate.getSysTimestamp());
		hireaPurchaseOut.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		hireaPurchaseOut.setTimestamp(GrDate.getSysTimestamp());
		hireaPurchaseOut.setDeleteFlg(false);
		hireaPurchaseOut.setReceivableRemittance(0);
		hireaPurchaseOut.setReceivableTransfer(0);
		hireaPurchaseOut.setReceivableChange(0);
		return hireaPurchaseOut;
	}

	/**
	 * HirePurchaseDetailsDto にデータを挿入する
	 * @param hirePurchaseDetailsOut
	 * @param hireaPurchaseOut
	 * @return
	 */
	private HirePurchaseDetailsDto insertHirePurchaseOut(
			HirePurchaseDetailsDto hirePurchaseDetailsOut,	 HirePurchaseDto hireaPurchaseOut) {
		hirePurchaseDetailsOut.setCompanyCd(hireaPurchaseOut.getCompanyCd());
		hirePurchaseDetailsOut.setOfficeCd(hireaPurchaseOut.getOfficeCd());
		hirePurchaseDetailsOut.setTermId(hireaPurchaseOut.getTermId());
		hirePurchaseDetailsOut.setSalesDetailsNo(hireaPurchaseOut.getSalesDetailsNo());
		hirePurchaseDetailsOut.setHpRoundNo(1);
		hirePurchaseDetailsOut.setReceivableOfficeCd(0);
		hirePurchaseDetailsOut.setReceivableTermId(null);
		hirePurchaseDetailsOut.setReceivableSalesNo(0);
		hirePurchaseDetailsOut.setReceivableReceiptOrder(0);
		hirePurchaseDetailsOut.setReceivableReceiptFormat(1);
		hirePurchaseDetailsOut.setReceivable(hireaPurchaseOut.getReceivable());
		hirePurchaseDetailsOut.setReceivableCash(0);
		hirePurchaseDetailsOut.setReceivableCredit(0);
		hirePurchaseDetailsOut.setReceivableTicket(0);
		hirePurchaseDetailsOut.setReceivableDate(null);
		hirePurchaseDetailsOut.setDeleteFlg(false);
		hirePurchaseDetailsOut.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		hirePurchaseDetailsOut.setRegDate(GrDate.getSysTimestamp());
		hirePurchaseDetailsOut.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		hirePurchaseDetailsOut.setTimestamp(GrDate.getSysTimestamp());
		hirePurchaseDetailsOut.setReceivableRemittance(0);
		hirePurchaseDetailsOut.setReceivableTransfer(0);
		hirePurchaseDetailsOut.setReceivableChange(0);
		hirePurchaseDetailsOut.setCancelTicketFlag(false);
		hirePurchaseDetailsOut.setCancelFromReceivableFlag(false);
		hirePurchaseDetailsOut.setCancelToRoundNo(null);
		hirePurchaseDetailsOut.setCancelToReceivableFlag(false);
		hirePurchaseDetailsOut.setCancelFromRoundNo(null);
		hirePurchaseDetailsOut.setCancelUser(null);
		hirePurchaseDetailsOut.setCancelDate(null);
		return hirePurchaseDetailsOut;
	}
	/**
	 * SalesMonthlyMembershipFeeTicketsDto にデータを挿入する
	 * @param feeTicketsDto
	 * @param salesFeeGoodsDetailsDto
	 * @param salesFeeGoodsDto
	 * @param feePayment
	 * @return
	 */
	private List<SalesMonthlyMembershipFeeTicketsDto> insertFeeTicketsDto(	SalesMonthlyMembershipFeeTicketsDto feeTicketsDto,List<SalesMonthlyMembershipFeeGoodsDetailsDto> salesFeeGoodsDetailsDtoList,
			SalesMonthlyMembershipFeeGoodsDto salesFeeGoodsDto,SalesMonthlyMembershipFeePaymentDto feePayment,	List<SalesMonthlyMembershipFeeTicketsDto> feeTicketsDtoList) {
		for (SalesMonthlyMembershipFeeGoodsDetailsDto salesFeeGoodsDetailsDto : salesFeeGoodsDetailsDtoList) {
			feeTicketsDto = new SalesMonthlyMembershipFeeTicketsDto();
			feeTicketsDto.setCompanyCd(salesFeeGoodsDetailsDto.getCompanyCd());
			feeTicketsDto.setOfficeCd(salesFeeGoodsDetailsDto.getOfficeCd());
			feeTicketsDto.setTermId(salesFeeGoodsDetailsDto.getTermId());
			feeTicketsDto.setSmmfgNo(salesFeeGoodsDetailsDto.getSmmfgNo());
			feeTicketsDto.setRoundNo(salesFeeGoodsDetailsDto.getRoundNo());
			feeTicketsDto.setSmmfgName(salesFeeGoodsDetailsDto.getSmmfgName());
			feeTicketsDto.setWorkingMins(salesFeeGoodsDetailsDto.getWorkingMins());
			feeTicketsDto.setSaleProceeds(salesFeeGoodsDetailsDto.getSaleProceeds());
			feeTicketsDto.setAbbreviateSmmfgName(salesFeeGoodsDetailsDto.getAbbreviateSmmfgName());
			feeTicketsDto.setOrgRoundNo(salesFeeGoodsDetailsDto.getRoundNo());
			feeTicketsDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
			feeTicketsDto.setRegDate(GrDate.getSysTimestamp());
			feeTicketsDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
			feeTicketsDto.setTimestamp(GrDate.getSysTimestamp());
			feeTicketsDto.setRegistKbn("0");
			feeTicketsDto.setMedicalIntervalDays(salesFeeGoodsDetailsDto.getMedicalIntervalDays());

			feeTicketsDtoList.add(feeTicketsDto);
		}
		return feeTicketsDtoList;
	}

	/**
	 * SalesMonthlyMembershipFeePaymentDtoにデータを挿入する
	 * @param feePayment
	 * @param salesFeeGoodsDto
	 * @param sales
	 * @return
	 */
	private SalesMonthlyMembershipFeePaymentDto insertFeePayment(SalesMonthlyMembershipFeePaymentDto feePayment, SalesMonthlyMembershipFeeGoodsDto salesFeeGoodsDto,SalesDto sales) {
		feePayment.setCompanyCd(salesFeeGoodsDto.getCompanyCd());
		feePayment.setOfficeCd(salesFeeGoodsDto.getOfficeCd());
		feePayment.setTermId(salesFeeGoodsDto.getTermId());
		feePayment.setSmmfgNo(salesFeeGoodsDto.getSmmfgNo());
		feePayment.setUsageFrequency(salesFeeGoodsDto.getUsageFrequency());												//利用回数/月間
		feePayment.setSalesPostingDate(salesFeeGoodsDto.getNextSalesPostingDate());										//売上計上日
		feePayment.setPaymentMethod(salesFeeGoodsDto.getPaymentMethod());												//決済方法 (1:口座引落、2:カード決済、3:振込み)
		feePayment.setEffectiveStartDate(salesFeeGoodsDto.getUseStartDate());											//有効開始日
		feePayment.setExpirationDate(salesFeeGoodsDto.getExpirationDate());												//有効期限
		feePayment.setSaleProceeds(salesFeeGoodsDto.getSaleProceeds());
		feePayment.setStatus(salesFeeGoodsDto.getStatus());
		feePayment.setSmmfpOfficeCd(sales.getOfficeCd());
		feePayment.setSmmfpTermId(sales.getSalTermId());
		feePayment.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		feePayment.setRegDate(GrDate.getSysTimestamp());
		feePayment.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		feePayment.setTimestamp(GrDate.getSysTimestamp());
		feePayment.setRegistKbn("0");
		return feePayment;
	}

	/**
	 *  購入済月会費商品のステータスが売掛のとき
	 * @param sales
	 * @param salesDetailsOut
	 * @param salesTax
	 * @param salesStaffOut
	 */
	private void statusReceivable(	SalesDto sales, SalesDetailsDto salesDetailsOut,
			 SalesTaxDto salesTax , SalesStaffDto salesStaffOut ) {
		sales.setSalDepositCash(0);
		sales.setSalReceivable(salesDetailsOut.getSadGoodsPrice());
		sales.setSalSaleProceedsCash(0);
		sales.setSalSaleProceedsReceivable(salesDetailsOut.getSadGoodsPrice());

		salesTax.setCashConsumptionTax(0);
		salesTax.setReceivableConsumptionTax(sales.getSalConsumptionTax());

		salesDetailsOut.setSadSaleProceedsCash(0);
		salesDetailsOut.setSadSaleProceedsReceivable(salesDetailsOut.getSadGoodsPrice());
		salesDetailsOut.setSadReceivable(salesDetailsOut.getSadGoodsPrice());

		salesStaffOut.setSaleProceedsCash(0);
		salesStaffOut.setSadSaleProceeds(salesDetailsOut.getSadSaleProceeds());
	}

	/**
	 * ﾎﾟｲﾝﾄを計算する
	 *
	 * @param SalAccrualPoint
	 */
	private int calculateSalesAccrualPoint(Integer companyCd, Integer officeCd, SalesDto s) {
		Double point = 0d;
		Double price = 0d;
		if (HmConst.POINT_TARGET_ACCOUNT.equals(s.getSalPointActive())) { // 合計支払い金額
			// 割引・ｸｰﾎﾟﾝ・特定割引ともに除外する場合は「売上合計」を使用する

			if (s.getSalPointDiscountKbn() && s.getSalPointCouponKbn() && s.isSalPointDiscountTicketKbn()
					&& (s.isSalPointKmKbn())) {
				price = s.getSalTotal().doubleValue();
			} else {
				// 割引・ｸｰﾎﾟﾝ除外前金額を使用する。
				price = s.getSalGoodsSubtotal().doubleValue() - s.getSalUseCharge();

				// 割引券を除外する場合
				if (s.isSalPointDiscountTicketKbn() == true) {
					price += s.getSalDiscountTicketSales();

				}
				// 割引を除外する場合
				if (s.getSalPointDiscountKbn() == true) {
					price += s.getSalDiscount();

				}
				// ｸｰﾎﾟﾝを除外する場合
				if (s.getSalPointCouponKbn() == true) {
					price += s.getSalDiscountCoupon();

				}
				// ﾏｲﾚｰｼﾞを除外する場合
				if (s.isSalPointKmKbn() == true) {
					price += s.getSalDiscountKm();
				}
			}

			// 税抜きで計算の場合、合計金額から消費税を引く
			if (s.isSalPointConsumptionTaxKbn()) {
				price = price - s.getSalConsumptionTax();
			}

		}
		s.setSalAccrualPoint(point.intValue());
		return s.getSalAccrualPoint();
	}

	/**
	 * 売上明細消費税作成
	 *
	 * @return SalesDetailsTaxDto
	 */
	public SalesDetailsTaxDto createSalesDetailsTaxDto(SalesMonthlyMembershipFeeGoodsDto salesFeeGoodsDto,
			SalesDetailsTaxDto salesDetailsTaxDto) throws Exception {

		GoodsDetailsDto gdDto = goodsDetailsDao.selectByGoodsId(salesFeeGoodsDto.getCompanyCd(),
				salesFeeGoodsDto.getOfficeCd(), salesFeeGoodsDto.getGoodsId());

		if (gdDto == null) {
			return salesDetailsTaxDto;
		}

		if(null != gdDto.getGddGoodsPriceTaxRate()) {
			salesDetailsTaxDto.setConsumptionTaxRate(gdDto.getGddGoodsPriceTaxRate().doubleValue());
			salesDetailsTaxDto.setVatReliefFlag(gdDto.getVatReliefFlag());	//軽減税率フラグ
		} else {
			Float ctrRate = consumptionTaxRateDao.selectCtrRateByCompanyCdDate(salesFeeGoodsDto.getCompanyCd(),
					GrDate.dateToTimestamp(salesFeeGoodsDto.getNextSalesPostingDate()));
			if(null != ctrRate) {
				salesDetailsTaxDto.setConsumptionTaxRate(ctrRate.doubleValue());
			} else {
				salesDetailsTaxDto.setConsumptionTaxRate(0d);
			}
		}

		// 売上日付から消費税率を取得
		int taxRate = salesDetailsTaxDto.getConsumptionTaxRate().intValue();

		//売上時税区分(0:税込 1:税抜 2:非課税)
		salesDetailsTaxDto.setConsumptionTaxKbn(gdDto.getStkTaxKbn());

		// 商品ごとの消費税額算出
		BigDecimal detailTax = new BigDecimal(0);

		// 税率が0でない場合のみ計算
		if (taxRate != 0) {
			detailTax = new BigDecimal(salesFeeGoodsDto.getSaleProceeds() * taxRate);
			detailTax = detailTax.divide(new BigDecimal(100 + taxRate), 0, BigDecimal.ROUND_DOWN);
		} else {
			salesDetailsTaxDto.setConsumptionTaxKbn(HmConst.TAX_KBN_HIKAZEI);
		}

		salesDetailsTaxDto.setConsumptionTaxRate(new Double(taxRate));
		salesDetailsTaxDto.setConsumptionTaxPrice(salesFeeGoodsDto.getSaleProceeds() - detailTax.intValue());
		salesDetailsTaxDto.setConsumptionTax(detailTax.intValue());

		return salesDetailsTaxDto;
	}

	/**
	 * 例外ログ出力
	 */
	protected void exceptionPrint(Exception e) {
		clog.error("############################################################");
		clog.error(e);
		StackTraceElement elements[] = e.getStackTrace();
		for (int i = 0, n = elements.length; i < n; i++) {
			clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> "
					+ elements[i].getMethodName() + "()");
		}
		clog.error("############################################################");
	}
}
