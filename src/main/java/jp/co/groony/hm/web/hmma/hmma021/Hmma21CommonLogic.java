package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.RaitenDoukiMonthlySummaryDao;
import jp.co.groony.hm.dao.SalesApproachTypeDailySummaryDao;
import jp.co.groony.hm.dao.SalesCardTypeDailySummaryDao;
import jp.co.groony.hm.dao.SalesCompanyGroupDailySummaryDao;
import jp.co.groony.hm.dao.SalesDailySummaryDao;
import jp.co.groony.hm.dao.SalesDiscountTicketDailySummaryDao;
import jp.co.groony.hm.dao.SalesGroupDailySummaryDao;
import jp.co.groony.hm.dao.SalesMonthlySummaryDao;
import jp.co.groony.hm.dao.SalesReportTenpoDao;
import jp.co.groony.hm.dao.SalesSpecialDiscountDailySummaryDao;
import jp.co.groony.hm.dao.SalesTaxDailySummaryDao;
import jp.co.groony.hm.dao.SalesTicketDailySummaryDao;
import jp.co.groony.hm.dao.SalesTicketTypeDailySummaryDao;
import jp.co.groony.hm.dao.SalesTicketUsedDailySummaryDao;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.RaitenDoukiMonthlySummaryDto;
import jp.co.groony.hm.dto.SalesApproachTypeDailySummaryDto;
import jp.co.groony.hm.dto.SalesCardTypeDailySummaryDto;
import jp.co.groony.hm.dto.SalesCompanyGroupDailySummaryDto;
import jp.co.groony.hm.dto.SalesDailySummaryDto;
import jp.co.groony.hm.dto.SalesDiscountTicketDailySummaryDto;
import jp.co.groony.hm.dto.SalesGroupDailySummaryDto;
import jp.co.groony.hm.dto.SalesMonthlySummaryDto;
import jp.co.groony.hm.dto.SalesSpecialDiscountDailySummaryDto;
import jp.co.groony.hm.dto.SalesTaxDailySummaryDto;
import jp.co.groony.hm.dto.SalesTicketDailySummaryDto;
import jp.co.groony.hm.dto.SalesTicketTypeDailySummaryDto;
import jp.co.groony.hm.dto.SalesTicketUsedDailySummaryDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.logic.SalesDailySummaryLogic;
import jp.co.groony.hm.logic.SalesMonthlySummaryLogic;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.util.GrDate;

public class Hmma21CommonLogic {

	/**
	 * Dao
	 */
	public HanyouMastDao hanyouMastDao;
	public SalesDailySummaryDao salesDailySummaryDao;
	public SalesTicketDailySummaryDao salesTicketDailySummaryDao;
	public SalesCompanyGroupDailySummaryDao salesCompanyGroupDailySummaryDao;
	public SalesGroupDailySummaryDao salesGroupDailySummaryDao;
	public SalesTaxDailySummaryDao salesTaxDailySummaryDao;
	public SalesTicketUsedDailySummaryDao salesTicketUsedDailySummaryDao;
	public SalesApproachTypeDailySummaryDao salesApproachTypeDailySummaryDao;
	public SalesCardTypeDailySummaryDao salesCardTypeDailySummaryDao;
	public SalesTicketTypeDailySummaryDao salesTicketTypeDailySummaryDao;
	public SalesSpecialDiscountDailySummaryDao salesSpecialDiscountDailySummaryDao;
	public SalesDiscountTicketDailySummaryDao salesDiscountTicketDailySummaryDao;
	public GoodsGroupDao goodsGroupDao;
	public SalesMonthlySummaryDao salesMonthlySummaryDao;
	public RaitenDoukiMonthlySummaryDao raitenDoukiMonthlySummaryDao;


	/**
	 * Logic
	 */
	public transient Hmma021C1Logic hmma021C1Logic;
	public transient Hmma021C2Logic hmma021C2Logic;
	public transient HmCommonLogic hmCommonLogic;
	public transient SalesDailySummaryLogic salesDailySummaryLogic;
	public transient TenpoGroupLogic tenpoGroupLogic;

	public transient SalesMonthlySummaryLogic salesMonthlySummaryLogic;

	public Create create(Hmma21CommonDto hmma21Common, SalesDailySummaryDto salesDailySummary) {
		return new Create(hmma21Common, salesDailySummary);
	}

	public Header createHeader(Date outputDate, String outputWeekDsp, String reportUserName, Date reportDate,
			String reportWeekDsp) {
		return new Header(outputDate, outputWeekDsp, reportUserName, reportDate, reportWeekDsp);
	}

	public AgainCancel createAgainCancel(SalesDailySummaryDto salesDailySummary) {
		return new AgainCancel(salesDailySummary);
	}

	public DepositTax createDepositTax(SalesDailySummaryDto salesDailySummary) {
		return new DepositTax(salesDailySummary);
	}

	public ProceedsSummary createProceedsSummary(SalesDailySummaryDto salesDailySummary, Integer companyCd,
			Integer officeCd, Date outputDate, TicketItems ticketItems, DepositTax depositTax) {
		return new ProceedsSummary(salesDailySummary, companyCd, officeCd, outputDate, ticketItems, depositTax);
	}

	public ProceedsItems createProceedsItems(SalesDailySummaryDto salesDailySummary, TicketItems ticketItems,
			DepositTax depositTax) {
		return new ProceedsItems(salesDailySummary, ticketItems, depositTax);
	}

	public CustomerItems createCustomerItems(SalesDailySummaryDto salesDailySummary, TicketItems ticketItems,
			DepositTax depositTax) {
		return new CustomerItems(salesDailySummary, ticketItems, depositTax);
	}

	public GoodsSectionItems createGoodsSectionItemsVo(Hmma21CommonDto hmma21Common,
			SalesDailySummaryDto salesDailySummary, TicketItems ticketItems, DepositTax depositTax) {
		return new GoodsSectionItems(hmma21Common, salesDailySummary, ticketItems, depositTax);
	}

	public GoodsGroupItems createGoodsGroupItemsVo(Hmma21CommonDto hmma21Common, SalesDailySummaryDto salesDailySummary,
			TicketItems ticketItems, DepositTax depositTax) {
		return new GoodsGroupItems(hmma21Common, salesDailySummary, ticketItems, depositTax);
	}

	public TaxGroupItems createTaxGroupItemsVo(Hmma21CommonDto hmma21Common) {
		return new TaxGroupItems(hmma21Common);
	}

	public CompanySaleGoodsGroupItems createCompanySaleGoodsGroupItems(Hmma21CommonDto hmma21Common,
			SalesDailySummaryDto salesDailySummary, DepositTax depositTax, TicketItems ticketItems) {
		return new CompanySaleGoodsGroupItems(hmma21Common, salesDailySummary, depositTax, ticketItems);
	}

	public TicketItems createTicketItems(Hmma21CommonDto hmma21Common, SalesDailySummaryDto salesDailySummary,
			DepositTax depositTax, TicketUse ticketUse) {
		return new TicketItems(hmma21Common, salesDailySummary, depositTax, ticketUse);
	}

	public Denomination createDenomination(SalesDailySummaryDto salesDailySummary, TicketItems ticketItems,
			DepositTax depositTax) {
		return new Denomination(salesDailySummary, ticketItems, depositTax);
	}

	public ChargeAccountDebit createChargeAccountDebit(SalesDailySummaryDto salesDailySummary) {
		return new ChargeAccountDebit(salesDailySummary);
	}

	public TicketUse createTicketUse(Hmma21CommonDto hmma21Common) {
		return new TicketUse(hmma21Common);
	}

	public Customer createCustomer(SalesDailySummaryDto salesDailySummary, TicketItems ticketItems) {
		return new Customer(salesDailySummary, ticketItems);
	}

	public Approach createApproach(Hmma21CommonDto hmma21Common) {
		return new Approach(hmma21Common);
	}

	public CreditCompany createCreditCompany(Hmma21CommonDto hmma21Common) {
		return new CreditCompany(hmma21Common);
	}

	public TicketCertificate createTicketCertificate(Hmma21CommonDto hmma21Common) {
		return new TicketCertificate(hmma21Common);
	}

	public StayTime createStayTiem(SalesDailySummaryDto salesDailySummary) {
		return new StayTime(salesDailySummary);
	}

	public DiscountSammary createDiscountSammary(Hmma21CommonDto hmma21Common, SalesDailySummaryDto salesDailySummary) {
		return new DiscountSammary(hmma21Common, salesDailySummary);
	}

	// その場集計はやめる
	// public void createSalesDailySummary(Integer companyCd,
	// Integer officeCd,
	// String startDate,
	// String endDate,
	// String haUserId) {
	//
	// //店舗が指定されていて、1営業日の場合のみ再集計する
	// if(companyCd != null && officeCd != null && !GrStr.isBlank(startDate) &&
	// !GrStr.isBlank(endDate) && GrStr.compareString(startDate, endDate)){
	// salesDailySummaryLogic.insertSalesDailySummaryTask(companyCd, officeCd,
	// startDate, endDate, haUserId);
	// salesDailySummaryLogic.create(
	// companyCd,
	// officeCd,
	// startDate,
	// endDate,
	// haUserId);
	// }
	//
	// }

	/**
	 * 前受機能有無
	 *
	 * @param companyCd
	 * @return
	 */
	public String isMaeukeAble(Integer companyCd) {
		return this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HM_MAEUKE_SERVICE_ON);
	}

	/**
	 * 入力値に対する百分率を計算する
	 *
	 * @param denominator
	 *            分母
	 * @param numerator
	 *            分子
	 * @return 百分率
	 */
	public float calcRate(long denominator, long numerator) {
		if (denominator == 0)
			return 0f;
		return ((float) numerator) / ((float) denominator) * 100;
	}

	public CreateTankaDispVo createTankaDisp(long count, long totalSales) {

		CreateTankaDispVo vo = new CreateTankaDispVo();

		// (客数)
		vo.count = count;

		// (客単価)
		vo.unitPrice = 0;
		if (0 < vo.count && 0 < totalSales) {
			vo.unitPrice = (float) (totalSales) / (float) (vo.count);
		}

		// (客単価) 表示用
		vo.PriceDsp = hmma021C1Logic.floatRoundHalfUp(vo.unitPrice);

		return vo;
	}

	public SalesReportTenpoDao salesReportTenpoDao;

	public List<Map<String, Long>> selectSexPerCountAndSalesRange(Integer companyCd, Integer officeCd,
			Timestamp startDate, Timestamp endDate) {
		return salesReportTenpoDao.selectSexPerCountAndSalesRange(companyCd, officeCd, startDate, endDate);
	}

	public List<Map<String, Long>> selectNewOrRepeatCustomerPerCountAndSalesRange(Integer companyCd, Integer officeCd,
			Timestamp startDate, Timestamp endDate) {
		return salesReportTenpoDao.selectNewOrRepeatCustomerPerCountAndSalesRange(companyCd, officeCd, startDate,
				endDate);
	}

	public List<Map<String, Long>> selectNominatePerCountAndSalesRange(Integer companyCd, Integer officeCd,
			Timestamp startDate, Timestamp endDate) {
		return salesReportTenpoDao.selectCountAndSalesOfNominateAndFreeTechRange(companyCd, officeCd, startDate,
				endDate);
	}

	public List<SalesDailySummaryDto> salesDailySummarySelectById(Integer companyCd, Integer tenpoGroupNo,
			String openDateStart, String openDateEnd, int dispCntFrom, int dispCnt) {
		return salesDailySummaryDao.selectById(companyCd, tenpoGroupNo, openDateStart, openDateEnd, dispCntFrom,
				dispCnt);
	}

	public int salesDailySummaryCountById(Integer companyCd, Integer tenpoGroupNo, String openDateStart,
			String openDateEnd) {
		return salesDailySummaryDao.countById(companyCd, tenpoGroupNo, openDateStart, openDateEnd);
	}

	public List<SalesMonthlySummaryDto> salesMonthlySummarySelectById(Integer companyCd, Integer tenpoGroupNo,
			String openMonthStart, String openMonthEnd, int dispCntFrom, int dispCnt) {
		return salesMonthlySummaryDao.selectMonthlyBySum(companyCd, tenpoGroupNo, openMonthStart, openMonthEnd, dispCntFrom,
				dispCnt);
	}

	public List<RaitenDoukiMonthlySummaryDto> raitenDoukiMonthlySummarySelectById(Integer companyCd, Integer tenpoGroupNo,
			String openMonthStart, String openMonthEnd, int dispCntFrom, int dispCnt) {
		return raitenDoukiMonthlySummaryDao.selectRaitenDoukiMonthlyBySum(companyCd, tenpoGroupNo, openMonthStart, openMonthEnd, dispCntFrom,
				dispCnt);
	}

	/**
	 * 日別店舗実績集計表取得
	 *
	 * @param selectJisseki
	 * @param huDto
	 * @param allFlg
	 * @return
	 */
	public List<TenpoJissekiDto> selectJisseki(Hmma21CommonDto hmma21Common, SelectJissekiVo selectJisseki,
			final HansokuUserDto huDto, boolean allFlg) {

		List<TenpoJissekiDto> tjItems = new ArrayList<TenpoJissekiDto>();

		int offset = 0;
		int limit = 0;

		if (!allFlg) {
			offset = (selectJisseki.dispCntFrom - 1);
			limit = (selectJisseki.dispCntTo - selectJisseki.dispCntFrom + 1);
		}

		List<SalesDailySummaryDto> salesDailySummary = salesDailySummarySelectById(hmma21Common.companyCd,
				Integer.valueOf(selectJisseki.schTenpoGroup), hmma21Common.openDateStart, hmma21Common.openDateEnd,
				offset, limit);

		for (SalesDailySummaryDto m : salesDailySummary) {
			TenpoJissekiDto work = new TenpoJissekiDto();
			// 店舗グループ番号
			work.setThTenpoGroupNo(tenpoGroupLogic.tenpoGroupNo(m.getOfficeCd(), hmma21Common.companyCd));

			// 店舗グループ名
			work.setThTenpoGroupName(tenpoGroupLogic.getTenpoGroupDto(work.getThTenpoGroupNo()).getTenpoGroupName());

			// 総売上
			work.setThSalTotal(m.getTotalSales());

			// 総売上（客数）
			work.setThHeadCount(m.getTotalVisitorCount());

			// 技術売上（チケット込）
			work.setGijutsuUriage(m.getGijutsuUriage());

			// 技術売上（チケット込）（客数）
			work.setGijutsuKyakusu(m.getGijutsuKyakusu());

			// 店販売上（社販込）
			work.setTenpanUriage(m.getTenpanUriage());

			// 店販売上（社販込）（客数）
			work.setTenpanKyakusu(m.getTenpanKyakusu());

			// 指名技術売上
			work.setShimeiGijutsuUriage(m.getNominateTechSales());

			// 指名技術売上（客数）
			work.setShimeiGijutsuKyakusu(m.getNominateTechCount());

			// フリー技術売上
			work.setFreeGijutsuUriage(m.getFreeTechSales());

			// フリー技術売上（客数）
			work.setFreeGijutsuKyakusu(m.getFreeTechCount());

			// チケット売上
			work.setTicketUriage(m.getTicketSales());

			// チケット売上（客数）
			work.setTicketKyakusu(m.getTicketSalesCount());

			// 店販売上（社販抜）
			work.setTenpanSyahannukiUriage(m.getStoreSellSales());

			// 店販売上（社販抜）（客数）
			work.setTenpanSyahannukiKyakusu(m.getStoreSellCount());

			// 社販売上
			work.setSyahanUriage(m.getCompanySales());

			// 社販売上（客数）
			work.setSyahanKonyusyasu(m.getCompanySalesCount());

			// 指名料金売上
			work.setShimeiryoukinUriage(m.getNominateSales());

			// 入会金売上
			work.setNyukaikinUriage(m.getEntrancePriceSales());

			// 解約料売上
			work.setCancellationFee(m.getCancellationPriceSales());

			// 送料
			work.setSalPostage(m.getTotalPostage());

			// 手数料
			work.setSalSettlementFee(m.getTotalSettlementFee());
			tjItems.add(work);
		}
		for (TenpoJissekiDto dto : tjItems) {

			// 技術単価
			if (dto.getGijutsuUriage() > 0 && dto.getGijutsuKyakusu() > 0) {
				dto.setGijutsuTanka(new BigDecimal(dto.getGijutsuUriage() / dto.getGijutsuKyakusu()));
			} else {
				dto.setGijutsuTanka(BigDecimal.ZERO);
			}
			// 店販単価
			if (dto.getTenpanUriage() > 0 && dto.getTenpanKyakusu() > 0) {
				dto.setTenpanTanka(new BigDecimal(dto.getTenpanUriage() / dto.getTenpanKyakusu()));
			} else {
				dto.setTenpanTanka(BigDecimal.ZERO);
			}
			// 全体単価
			if (dto.getThSalTotal() > 0 && dto.getThHeadCount() > 0) {
				dto.setThSalTotalPerHeadCnt(new BigDecimal(dto.getThSalTotal() / dto.getThHeadCount()));
			} else {

				dto.setThSalTotalPerHeadCnt(BigDecimal.ZERO);
			}
			// 売上実績計上日
			dto.setUriageStartDate(GrDate.strToTimestamp(hmma21Common.openDateStart, "yyyyMMdd"));
			dto.setUriageEndDate(GrDate.strToTimestamp(hmma21Common.openDateEnd, "yyyyMMdd"));
		}
		return tjItems;
	}

	public interface Execute<T> {
		abstract public T execute();
	}

	/**
	 * 前受機能定数
	 *
	 * @author s.miki
	 *
	 */
	public enum Maeuke {
		NOT_MAEUKE(0, false, "off") {
			@Override
			public String getTicketTitleOfUriageMaeuke() {
				return "売上";
			}
		},
		MAEUKE(1, true, "on") {
			@Override
			public String getTicketTitleOfUriageMaeuke() {
				return "前受";
			}
		},;
		private int value;
		private boolean on;
		private String status;

		private Maeuke(int value, boolean on, String status) {
			this.value = value;
			this.on = on;
			this.status = status;
		}

		static public Maeuke getMaeukeValue(int value) {
			for (Maeuke m : values()) {
				if (m.value == value)
					return m;
			}
			return NOT_MAEUKE;
		}

		static public Maeuke getMaeukeValue(boolean on) {
			for (Maeuke m : values()) {
				if (m.on == on)
					return m;
			}
			return NOT_MAEUKE;
		}

		static public boolean getMaeukeValue(String status) {
			for (Maeuke m : values()) {
				if (m.status.equals(status))
					return m.on;
			}
			return false;
		}

		static public boolean getMaeukeOn(int value) {
			for (Maeuke m : values()) {
				if (m.value == value)
					return m.on;
			}
			return false;
		}

		abstract public String getTicketTitleOfUriageMaeuke();
	}

	public class Create implements Execute<Create> {
		private Hmma21CommonDto hmma21Common;
		private SalesDailySummaryDto salesDailySummary;

		public Header header;
		public DepositTax depositTax;
		public TicketItems ticketItems;
		public ProceedsSummary proceedsSummary;
		public ProceedsItems proceedsItems;
		public CustomerItems customerItems;
		public GoodsGroupItems goodsGroupItems;
		public CompanySaleGoodsGroupItems companySaleGoodsGroupItems;
		public Denomination denomination;
		public ChargeAccountDebit chargeAccountDebit;
		public TicketUse ticketUse;
		public DiscountSammary discountSammary;
		public Customer customer;
		public Approach approach;
		public CreditCompany creditCompany;
		public TicketCertificate ticketCertificate;
		public StayTime stayTime;
		public AgainCancel againCancel;
		public GoodsSectionItems goodsSectionItems;
		public TaxGroupItems taxGroupItems;

		public Create(Hmma21CommonDto hmma21Common, SalesDailySummaryDto salesDailySummary) {
			this.hmma21Common = hmma21Common;
			this.salesDailySummary = salesDailySummary;
		}

		@Override
		public Create execute() {

			// ----- ヘッダー内容 -----
			header = createHeader(hmma21Common.kijyunDate, GrDate.getDayOfWeek(hmma21Common.kijyunDate),
					hmma21Common.haUserName, GrDate.getSysDate(), GrDate.getDayOfWeek(GrDate.getSysDate())).execute();

			// ----- アゲイン・キャンセル数 -----
			againCancel = createAgainCancel(salesDailySummary).execute();

			// ----- 預かり消費税 -----
			depositTax = createDepositTax(salesDailySummary).execute();

			// ----- チケット利用管理 -----
			ticketUse = createTicketUse(hmma21Common).execute();

			// ----- チケット別内訳 -----
			ticketItems = createTicketItems(hmma21Common, salesDailySummary, depositTax, ticketUse).execute();

			// ----- 売上集計 -----
			proceedsSummary = createProceedsSummary(salesDailySummary, hmma21Common.companyCd, hmma21Common.officeCd,
					hmma21Common.kijyunDate, ticketItems, depositTax).execute();

			// ----- 売上項目別内訳 -----
			proceedsItems = createProceedsItems(salesDailySummary, ticketItems, depositTax).execute();

			// ----- 顧客項目別内訳 -----
			customerItems = createCustomerItems(salesDailySummary, ticketItems, depositTax).execute();

			// ----- 部門別内訳 -----
			goodsSectionItems = createGoodsSectionItemsVo(hmma21Common, salesDailySummary, ticketItems, depositTax)
					.execute();

			// ----- 商品グループ別内訳 -----
			goodsGroupItems = createGoodsGroupItemsVo(hmma21Common, salesDailySummary, ticketItems, depositTax)
					.execute();

			// ----- 税金グループ別内訳 -----
			taxGroupItems = createTaxGroupItemsVo(hmma21Common)
					.execute();

			// ----- 社販 商品グループ別内訳 -----
			companySaleGoodsGroupItems = createCompanySaleGoodsGroupItems(hmma21Common, salesDailySummary, depositTax,
					ticketItems).execute();

			// ----- 金種別内訳 -----
			denomination = createDenomination(salesDailySummary, ticketItems, depositTax).execute();

			// ----- 売掛管理 -----
			chargeAccountDebit = createChargeAccountDebit(salesDailySummary).execute();

			// ----- 割引集計 -----
			discountSammary = createDiscountSammary(hmma21Common, salesDailySummary).execute();

			// ----- 客数集計 -----
			customer = createCustomer(salesDailySummary, ticketItems).execute();

			// ----- アプローチ管理 -----
			approach = createApproach(hmma21Common).execute();

			// ----- カード会社別売上 -----
			creditCompany = createCreditCompany(hmma21Common).execute();

			// ----- 商品券別売上 -----
			ticketCertificate = createTicketCertificate(hmma21Common).execute();

			// ----- 滞在時間管理 -----
			stayTime = createStayTiem(salesDailySummary).execute();

			return this;

		}
	}

	public class Header implements Execute<Header> {
		public Date outputDate;
		public String outputWeekDsp;
		public String reportUserName;
		public Date reportDate;
		public String reportWeekDsp;

		public Header(Date outputDate, String outputWeekDsp, String reportUserName, Date reportDate,
				String reportWeekDsp) {

			// 出力対象日
			this.outputDate = outputDate;
			// 出力対象日の曜日
			this.outputWeekDsp = outputWeekDsp;
			// 報告者名
			this.reportUserName = reportUserName;
			// 作成日
			this.reportDate = reportDate;
			// 曜日取得
			this.reportWeekDsp = reportWeekDsp;
		}

		@Override
		public Header execute() {
			return this;
		}
	}

	public class DepositTax implements Execute<DepositTax> {
		private SalesDailySummaryDto salesDailySummary;
		private Float consumptionTaxRate;
		private Long consumptionTax;
		private Integer inConsumptionTax;
		private Integer exConsumptionTax;

		public DepositTax(SalesDailySummaryDto salesDailySummary) {
			this.salesDailySummary = salesDailySummary;
		}

		@Override
		public DepositTax execute() {
			// 消費税率
			consumptionTaxRate = salesDailySummary.getConsumptionTaxRate();
			if (null == consumptionTaxRate) {
				this.consumptionTaxRate = 0f;
			}

			// 内税合計
			inConsumptionTax = salesDailySummary.getInConsumptionTax();
			if (null == inConsumptionTax) {
				this.inConsumptionTax = 0;
			}

			// 外税合計
			exConsumptionTax = salesDailySummary.getOutConsumptionTax();
			if (null == exConsumptionTax) {
				this.exConsumptionTax = 0;
			}

			// 預かり消費税(金額)
			consumptionTax = salesDailySummary.getConsumptionTax();
			if (null == this.consumptionTax) {
				consumptionTax = 0L;
			}
			return this;
		}

		/**
		 * 入力値に対する消費税額を計算する
		 *
		 * @param originalValue
		 *            消費税計算額
		 * @return 消費税
		 */
		public long calcTax(Long originalValue) {
			return (long) (originalValue * consumptionTaxRate / (100 + consumptionTaxRate));
		}

		protected CreateUriageDispVo createUriageDisp(Long uriage, Long tax, Long totalSales) {
			return createUriageDisp(uriage, tax, totalSales, 0L);
		}

		protected CreateUriageDispVo createUriageDisp(Long uriage, Long tax, Long totalSales,
				Long sellGroupChargeTicketsUsed) {

			// 返却値
			CreateUriageDispVo v = new CreateUriageDispVo();

			// (売上)
			if (null == uriage) {
				v.uriage = 0L;
			} else {
				v.uriage = uriage;
			}

			// (内税)
			// v.uchizei = calcTax(v.uriage);
			if (null == tax) {
				v.uchizei = calcTax(v.uriage);
			} else {
				v.uchizei = tax;
			}

			// (売上比率)
			v.rate = 0f;
			if (0 < totalSales && 0 < v.uriage) {
				// 総売上 と 指名技術売上 が共に0より大きい場合のみ売上比率を算出する。
				v.rate = ((float) v.uriage) / ((float) totalSales) * 100;
			}
			// (比率表示用)
			v.rateDisp = hmma021C1Logic.floatRoundHalfUp(v.rate);

			v.sellGroupChargeTicketsUsed = sellGroupChargeTicketsUsed;

			return v;
		}

		/**
		 * @return consumptionTaxRate
		 */
		public Float getConsumptionTaxRate() {
			return consumptionTaxRate;
		}

		/**
		 * @param consumptionTaxRate
		 *            セットする consumptionTaxRate
		 */
		public void setConsumptionTaxRate(Float consumptionTaxRate) {
			this.consumptionTaxRate = consumptionTaxRate;
		}

		/**
		 * @return inConsumptionTax
		 */
		public Integer getInConsumptionTax() {
			return inConsumptionTax;
		}

		/**
		 * @param inConsumptionTax
		 *            セットする inConsumptionTax
		 */
		public void setInConsumptionTax(Integer inConsumptionTax) {
			this.inConsumptionTax = inConsumptionTax;
		}

		/**
		 * @return exConsumptionTax
		 */
		public Integer getExConsumptionTax() {
			return exConsumptionTax;
		}

		/**
		 * @param exConsumptionTax
		 *            セットする exConsumptionTax
		 */
		public void setOutConsumptionTax(Integer exConsumptionTax) {
			this.exConsumptionTax = exConsumptionTax;
		}

		/**
		 * @return consumptionTax
		 */
		public Long getConsumptionTax() {
			return consumptionTax;
		}

		/**
		 * @param consumptionTax
		 *            セットする consumptionTax
		 */
		public void setConsumptionTax(Long consumptionTax) {
			this.consumptionTax = consumptionTax;
		}

	}

	public class ProceedsSummary implements Execute<ProceedsSummary> {
		private SalesDailySummaryDto salesDailySummary;
		private Integer companyCd;
		private Integer officeCd;
		private Date outputDate;
		private TicketItems ticketItems;
		private DepositTax depositTax;

		public Long objectsProceeds;
		public Long objectsProceedsTax;
		public Long totalSales;
		public Long totalSalesTax;
		public Long difference;
		public Long differenceTax;
		public Long totalPostage;
		public Long totalPostageTax;
		public Float totalPostageRate;
		public String totalPostageRateDsp;
		public Long totalSettlementFee;
		public Long totalSettlementFeeTax;
		public Float totalSettlementFeeRate;
		public String totalSettlementFeeRateDsp;

		public ProceedsSummary(SalesDailySummaryDto salesDailySummary, Integer companyCd, Integer officeCd,
				Date outputDate, TicketItems ticketItems, DepositTax depositTax) {
			this.salesDailySummary = salesDailySummary;
			this.ticketItems = ticketItems;
			this.companyCd = companyCd;
			this.officeCd = officeCd;
			this.outputDate = outputDate;
			this.depositTax = depositTax;
		}

		protected Long getDailyProceeds(Integer i, Integer m, Date l) {
			return hmma021C1Logic.getDailyProceeds(i, m, l);
		}

		protected Long getMonthlyProceeds(Integer i, Integer m, Date l) {
			return hmma021C2Logic.getMonthlyProceeds(i, m, l);
		}

		private Long calcTax(Long originalValue) {
			return depositTax.calcTax(originalValue);
		}

		@Override
		public ProceedsSummary execute() {

			// 売上目標(売上)
			if (salesDailySummary.isMonthlyFlg()) {
				objectsProceeds = getMonthlyProceeds(companyCd, officeCd, outputDate);
			} else {
				objectsProceeds = getDailyProceeds(companyCd, officeCd, outputDate);
			}

			// 売上目標(内税)
			if (null == objectsProceeds) {
				objectsProceeds = 0L;
				objectsProceedsTax = 0L;
			} else {
				objectsProceedsTax = calcTax(objectsProceeds);
			}

			// 総売上(売上)
			totalSales = ticketItems.totalSalesCalcMaeuke(salesDailySummary.getTotalSales());
			// 送料(EC売上)
			totalPostage = salesDailySummary.getTotalPostage();

			// 送料(内税)
			totalPostageTax = calcTax(totalPostage);
			// 総売上(内税)
			// totalSalesTax = calcTax(totalSales);
			totalSalesTax = ticketItems.totalSalesCalcMaeukeTax(
					totalPostageTax + salesDailySummary.getInConsumptionTax() + salesDailySummary.getOutConsumptionTax());

			// 差額(売上)
			difference = (long) (totalSales - objectsProceeds);

			// 差額(内税)
			differenceTax = totalSalesTax - objectsProceedsTax;

			// 送料(売上比率)
			totalPostageRate = (float) 0;
			if (0 < totalSales && 0 < totalPostage) {
				// 総売上 と 送料 が共に0より大きい場合のみ売上比率を算出する。
				totalPostageRate = calcRate(totalSales, totalPostage);
			}

			// 送料(売上比率) 表示用
			totalPostageRateDsp = hmma021C1Logic.floatRoundHalfUp(totalPostageRate);

			// 決済手数料(EC売上)
			totalSettlementFee = salesDailySummary.getTotalSettlementFee();

			// 決済手数料(内税)
			totalSettlementFeeTax = calcTax(totalSettlementFee);

			// 決済手数料(売上比率)
			totalSettlementFeeRate = (float) 0;

			if (0 < totalSales && 0 < totalSettlementFee) {
				// 総売上 と 決済手数料 が共に0より大きい場合のみ売上比率を算出する。
				totalSettlementFeeRate = calcRate(totalSales, totalSettlementFee);
			}
			// 決済手数料(売上比率) 表示用
			totalSettlementFeeRateDsp = hmma021C1Logic.floatRoundHalfUp(totalSettlementFeeRate);

			return this;
		}

	}

	public class CreateTankaDispVo {
		public long count;
		public float unitPrice;
		public String PriceDsp;
	}

	protected class CreateUriageDispVo {
		public long uriage;
		public long uchizei;
		public float rate;
		public String rateDisp;
		public long sellGroupChargeTicketsUsed;
	}

	public class ProceedsItems implements Execute<ProceedsItems> {

		private SalesDailySummaryDto salesDailySummary;
		private TicketItems ticketItems;
		private DepositTax depositTax;

		public Long nominateTechSales;
		public Long nominateTechSalesTax;
		public Float nominateTechRate;
		public String nominateTechRateDsp;
		public Long nominateSales;
		public Long nominateSalesTax;
		public Float nominateSalesRate;
		public String nominateSalesRateDsp;
		public Long freeTechSales;
		public Long freeTechSalesTax;
		public Float freeTechSalesRate;
		public String freeTechSalesRateDsp;
		public Long entrancePriceSales;
		public Long entrancePriceSalesTax;
		public Float entrancePriceSalesRate;
		public String entrancePriceSalesRateDsp;
		public Long cancellationPriceSales;
		public Long cancellationPriceSalesTax;
		public Float cancellationPriceSalesRate;
		public String cancellationPriceSalesRateDsp;
		public Long storeSellSales;
		public Long storeSellSalesTax;
		public Float storeSellSalesRate;
		public String storeSellSalesRateDsp;
		public Long ticketSales;
		public Long ticketSalesTax;
		public Float ticketSalesRate;
		public String ticketSalesRateDsp;
		public Long companySales;
		public Long companySalesTax;
		public Float companySalesRate;
		public String companySalesRateDsp;

		public ProceedsItems(SalesDailySummaryDto salesDailySummary, TicketItems ticketItems, DepositTax depositTax) {
			this.salesDailySummary = salesDailySummary;
			this.ticketItems = ticketItems;
			this.depositTax = depositTax;
		}

		@Override
		public ProceedsItems execute() {

			CreateUriageDispVo vo;
			long totalSales = ticketItems.totalSalesCalcMaeuke(salesDailySummary.getTotalSales());

			// 指名技術売上(売上)
			vo = createUriageDisp(salesDailySummary.getNominateTechSales(), salesDailySummary.getNominateTechSalesTax(),
					totalSales);
			nominateTechSales = vo.uriage;
			nominateTechSalesTax = vo.uchizei;
			nominateTechRate = vo.rate;
			nominateTechRateDsp = vo.rateDisp;

			// 指名料金売上(売上)
			vo = createUriageDisp(salesDailySummary.getNominateSales(), salesDailySummary.getNominateSalesTax(),
					totalSales);
			nominateSales = vo.uriage;
			nominateSalesTax = vo.uchizei;
			nominateSalesRate = vo.rate;
			nominateSalesRateDsp = vo.rateDisp;

			// フリー技術売上(売上)
			vo = createUriageDisp(salesDailySummary.getFreeTechSales(), salesDailySummary.getFreeTechSalesTax(),
					totalSales);
			freeTechSales = vo.uriage;
			freeTechSalesTax = vo.uchizei;
			freeTechSalesRate = vo.rate;
			freeTechSalesRateDsp = vo.rateDisp;

			// 入会金売上(売上)
			vo = createUriageDisp(salesDailySummary.getEntrancePriceSales(),
					salesDailySummary.getEntrancePriceSalesTax(), totalSales);
			entrancePriceSales = vo.uriage;
			entrancePriceSalesTax = vo.uchizei;
			entrancePriceSalesRate = vo.rate;
			entrancePriceSalesRateDsp = vo.rateDisp;

			// 解約料売上(売上)
			vo = createUriageDisp(salesDailySummary.getCancellationPriceSales(),
					salesDailySummary.getCancellationPriceSalesTax(), totalSales);
			cancellationPriceSales = vo.uriage;
			cancellationPriceSalesTax = vo.uchizei;
			cancellationPriceSalesRate = vo.rate;
			cancellationPriceSalesRateDsp = vo.rateDisp;

			// 店販売上(売上)
			vo = createUriageDisp(salesDailySummary.getStoreSellSales(), salesDailySummary.getStoreSellSalesTax(),
					totalSales);
			storeSellSales = vo.uriage;
			storeSellSalesTax = vo.uchizei;
			storeSellSalesRate = vo.rate;
			storeSellSalesRateDsp = vo.rateDisp;

			// チケット販売売上(売上)
			vo = createUriageDisp(ticketItems.ticketSellSalesTotalCalcMaeuke(salesDailySummary.getTicketSales()),
					ticketItems.ticketSellSalesTotalCalcMaeukeTax(salesDailySummary.getTicketSalesTax()), totalSales);
			ticketSales = vo.uriage;
			ticketSalesTax = vo.uchizei;
			ticketSalesRate = vo.rate;
			ticketSalesRateDsp = vo.rateDisp;

			// 社販売上(売上)
			vo = createUriageDisp(salesDailySummary.getCompanySales(), salesDailySummary.getCompanySalesTax(),
					totalSales);
			companySales = vo.uriage;
			companySalesTax = vo.uchizei;
			companySalesRate = vo.rate;
			companySalesRateDsp = vo.rateDisp;

			return this;
		}

		private CreateUriageDispVo createUriageDisp(long itemSales, long itemSalesTax, Long totalSales) {
			return depositTax.createUriageDisp(itemSales, itemSalesTax, totalSales);
		}
	}

	public class CustomerItems implements Execute<CustomerItems> {
		private SalesDailySummaryDto salesDailySummary;
		private TicketItems ticketItems;
		private DepositTax depositTax;

		public Long newCustomertSales;
		public Long newCustomertSalesTax;
		public Float newCustomertSalesRate;
		public String newCustomertSalesRateDsp;
		public Long repeatCustomertSales;
		public Long repeatCustomertSalesTax;
		public Float repeatCustomertSalesRate;
		public String repeatCustomertSalesRateDsp;
		public Long sexFemaleCustomerSales;
		public Long sexFemaleCustomerSalesTax;
		public Float sexFemaleCustomerSalesRate;
		public String sexFemaleCustomerSalesRateDsp;
		public Long sexManCustomerSales;
		public Long sexManCustomerSalesTax;
		public Float sexManCustomerSalesRate;
		public String sexManCustomerSalesRateDsp;
		public Long sexOtherCustomerSales;
		public Long sexOtherCustomerSalesTax;
		public Float sexOtherCustomerSalesRate;
		public String sexOtherCustomerSalesRateDsp;

		public CustomerItems(SalesDailySummaryDto salesDailySummary, TicketItems ticketItems, DepositTax depositTax) {
			this.salesDailySummary = salesDailySummary;
			this.ticketItems = ticketItems;
			this.depositTax = depositTax;
		}

		@Override
		public CustomerItems execute() {

			CreateUriageDispVo vo;
			long totalSales = ticketItems.totalSalesCalcMaeuke(salesDailySummary.getTotalSales());

			// 新規顧客、リピート顧客売上（日単位）取得
			// 新規客売上(売上)
			newCustomertSales = ticketItems.newCustomertSalesTotalCalcMaeuke(salesDailySummary.getNewCustomertSales());
			newCustomertSalesTax = ticketItems
					.newCustomertSalesTotalCalcMaeuke(salesDailySummary.getNewCustomertSalesTax());
			vo = createUriageDisp(newCustomertSales, newCustomertSalesTax, totalSales);
			newCustomertSales = vo.uriage;
			newCustomertSalesTax = vo.uchizei;
			newCustomertSalesRate = vo.rate;
			newCustomertSalesRateDsp = vo.rateDisp;

			// リピート客売上(売上)
			repeatCustomertSales = ticketItems
					.repeatCustomertSalesTotalCalcMaeuke(salesDailySummary.getRepeatCustomertSales());
			repeatCustomertSalesTax = ticketItems
					.repeatCustomertSalesTotalCalcMaeukeTax(salesDailySummary.getRepeatCustomertSalesTax());
			vo = createUriageDisp(repeatCustomertSales, repeatCustomertSalesTax, totalSales);
			repeatCustomertSales = vo.uriage;
			repeatCustomertSalesTax = vo.uchizei;
			repeatCustomertSalesRate = vo.rate;
			repeatCustomertSalesRateDsp = vo.rateDisp;

			// 女性客売上(売上)
			sexFemaleCustomerSales = ticketItems
					.sexFemaleSalesTotalCalcMaeuke(salesDailySummary.getSexFemaleCustomerSales());
			sexFemaleCustomerSalesTax = ticketItems
					.sexFemaleSalesTotalCalcMaeukeTax(salesDailySummary.getSexFemaleCustomerSalesTax());
			vo = createUriageDisp(sexFemaleCustomerSales, sexFemaleCustomerSalesTax, totalSales);
			sexFemaleCustomerSales = vo.uriage;
			sexFemaleCustomerSalesTax = vo.uchizei;
			sexFemaleCustomerSalesRate = vo.rate;
			sexFemaleCustomerSalesRateDsp = vo.rateDisp;

			// 男性客売上(売上)
			sexManCustomerSales = ticketItems.sexManSalesTotalCalcMaeuke(salesDailySummary.getSexManCustomerSales());
			sexManCustomerSalesTax = ticketItems
					.sexManSalesTotalCalcMaeukeTax(salesDailySummary.getSexManCustomerSalesTax());
			vo = createUriageDisp(sexManCustomerSales, sexManCustomerSalesTax, totalSales);
			sexManCustomerSales = vo.uriage;
			sexManCustomerSalesTax = vo.uchizei;
			sexManCustomerSalesRate = vo.rate;
			sexManCustomerSalesRateDsp = vo.rateDisp;

			// 不明客売上(売上)
			sexOtherCustomerSales = ticketItems
					.sexOtherSalesTotalCalcMaeuke(salesDailySummary.getSexOtherCustomerSales());
			sexOtherCustomerSalesTax = ticketItems
					.sexOtherSalesTotalCalcMaeukeTax(salesDailySummary.getSexOtherCustomerSalesTax());
			vo = createUriageDisp(sexOtherCustomerSales, sexOtherCustomerSalesTax, totalSales);
			// 送料(EC売上)
			Long totalPostage = salesDailySummary.getTotalPostage();
			// 送料(内税)
			Long totalPostageTax = depositTax.calcTax(totalPostage);

			sexOtherCustomerSales = vo.uriage;
			sexOtherCustomerSalesTax = vo.uchizei + totalPostageTax;
			sexOtherCustomerSalesRate = vo.rate;
			sexOtherCustomerSalesRateDsp = vo.rateDisp;

			return this;
		}

		private CreateUriageDispVo createUriageDisp(long itemSales, long itemSalesTax, Long totalSales) {
			return depositTax.createUriageDisp(itemSales, itemSalesTax, totalSales);
		}
	}

	public class GoodsGroupItems implements Execute<GoodsGroupItems> {
		private Hmma21CommonDto hmma21Common;
		private SalesDailySummaryDto salesDailySummary;
		private TicketItems ticketItems;
		private DepositTax depositTax;

		public boolean existGoodsGroupItems;
		public Long sellGroupSales;
		public Long sellGroupTax;
		public Float sellGroupRate;
		public String sellGroupRateDsp;
		public List<SalesReportDataTenpoDto.GroupSalesItem> goodsGroupItems;

		public GoodsGroupItems(Hmma21CommonDto hmma21Common, SalesDailySummaryDto salesDailySummary,
				TicketItems ticketItems, DepositTax depositTax) {
			this.hmma21Common = hmma21Common;
			this.salesDailySummary = salesDailySummary;
			this.goodsGroupItems = new ArrayList<SalesReportDataTenpoDto.GroupSalesItem>();
			this.ticketItems = ticketItems;
			this.depositTax = depositTax;
		}

		protected List<SalesGroupDailySummaryDto> selectSalesGroupDailySummary() {
			return salesGroupDailySummaryDao.selectById(hmma21Common.companyCd, hmma21Common.officeCd,
					hmma21Common.openDateStart, hmma21Common.openDateEnd);
		}

		@Override
		public GoodsGroupItems execute() {

			// 商品グループ取得
			List<SalesGroupDailySummaryDto> salesGroupDailySummaryList = selectSalesGroupDailySummary();

			// 商品グループごとの売上、内税、売上比率
			existGoodsGroupItems = false;
			if (null != salesGroupDailySummaryList && 0 < salesGroupDailySummaryList.size()) {
				existGoodsGroupItems = true;
			}

			long uriage = 0L;
			long uchizei = 0L;
			long sellGroupChargeTicketsUsed = 0L;

			for (SalesGroupDailySummaryDto item : salesGroupDailySummaryList) {

				// 商品グループごと売上 取得
				SalesReportDataTenpoDto.GroupSalesItem groupSalesItem = new SalesReportDataTenpoDto().new GroupSalesItem();

				// 商品グループ名
				groupSalesItem.setSellGroupName(item.getSellGroupName());

				// 商品グループ 売上
				CreateUriageDispVo vo = createUriageDisp(
						(item.getSellGroupSales() - ticketItems.getGroupSalesCalcMaeuke(item.getGoodsGroup())),
						(item.getSellGroupSalesTax() - ticketItems.getGroupSalesCalcMaeukeTax(item.getGoodsGroup())),
						ticketItems.totalSalesCalcMaeuke(salesDailySummary.getTotalSales()),
						item.getSellGroupChargeTicketsUsed());
				groupSalesItem.setSellGroupSales(vo.uriage);
				groupSalesItem.setSellGroupTax(vo.uchizei);
				groupSalesItem.setSellGroupRate(vo.rate);
				groupSalesItem.setSellGroupRateDsp(vo.rateDisp);
				groupSalesItem.setSellGroupChargeTicketsUsed(vo.sellGroupChargeTicketsUsed);

    			//商品グループ 客数
    			groupSalesItem.setCustomersCount(item.getSellGroupCount());

    			//商品グループ 客単価
    			Long perCustomer = 0L;
    			if (groupSalesItem.getCustomersCount() != null && groupSalesItem.getCustomersCount() != 0
    					&& groupSalesItem.getSellGroupSales() != null && groupSalesItem.getSellGroupSales() != 0) {
    				//売上/客数
    				perCustomer = this.calcTanka(groupSalesItem.getSellGroupSales(), Math.abs(groupSalesItem.getCustomersCount()));
    			}
    			groupSalesItem.setPerCustomer(perCustomer);

				goodsGroupItems.add(groupSalesItem);

				uriage += vo.uriage;
				uchizei += vo.uchizei;
				sellGroupChargeTicketsUsed += vo.sellGroupChargeTicketsUsed;
			}
			// 商品グループごと売上 取得
			SalesReportDataTenpoDto.GroupSalesItem groupSalesItem = new SalesReportDataTenpoDto().new GroupSalesItem();
			// 商品グループ名
			groupSalesItem.setSellGroupName("合計");

			// 商品グループ 売上
			CreateUriageDispVo vo = createUriageDisp(uriage, uchizei,
					ticketItems.totalSalesCalcMaeuke(salesDailySummary.getTotalSales()), sellGroupChargeTicketsUsed);
			groupSalesItem.setSellGroupSales(vo.uriage);
			groupSalesItem.setSellGroupTax(vo.uchizei);
			groupSalesItem.setSellGroupRate(vo.rate);
			groupSalesItem.setSellGroupRateDsp(vo.rateDisp);
			groupSalesItem.setSellGroupChargeTicketsUsed(vo.sellGroupChargeTicketsUsed);

			goodsGroupItems.add(groupSalesItem);

			return this;
		}

		private CreateUriageDispVo createUriageDisp(long itemSales, long itemSalesTax, Long totalSales,
				Long sellGroupChargeTicketsUsed) {
			return depositTax.createUriageDisp(itemSales, itemSalesTax, totalSales, sellGroupChargeTicketsUsed);
		}

    	/**
    	 * 単価を計算する
    	 *
    	 * @param lnUriage
    	 * @param lnKyakusu
    	 * @return
    	 */
    	private Long calcTanka(Long lnUriage, Long lnKyakusu) {
    		if (null == lnUriage)
    			return null;
    		if (null == lnKyakusu)
    			return null;
    		if (0L == lnKyakusu)
    			return 0L;

    		BigDecimal bdUriage = new BigDecimal(lnUriage);
    		BigDecimal bdKyakusu = new BigDecimal(lnKyakusu);
    		BigDecimal bdTanka = bdUriage.divide(bdKyakusu, 2, BigDecimal.ROUND_HALF_DOWN);
    		return bdTanka.longValue();
    	}

	}

	public class TaxGroupItems implements Execute<TaxGroupItems> {
		private Hmma21CommonDto hmma21Common;

		public boolean existTaxGroupItems;
		public Float taxRate;
		public Long taxRateSales;
		public List<SalesReportDataTenpoDto.TaxGroupItem> taxGroupItems;

		public TaxGroupItems(Hmma21CommonDto hmma21Common) {
			this.hmma21Common = hmma21Common;
			this.taxGroupItems = new ArrayList<SalesReportDataTenpoDto.TaxGroupItem>();
		}

		protected List<SalesTaxDailySummaryDto> selectSalesTaxDailySummary() {
			return salesTaxDailySummaryDao.selectById(hmma21Common.companyCd, hmma21Common.officeCd,
					hmma21Common.openDateStart, hmma21Common.openDateEnd);
		}

		@Override
		public TaxGroupItems execute() {

			// 税金グループ取得
			List<SalesTaxDailySummaryDto> salesTaxDailySummaryList = selectSalesTaxDailySummary();

			// 税金グループごとの売上、税率
			existTaxGroupItems = false;
			if (null != salesTaxDailySummaryList && 0 < salesTaxDailySummaryList.size()) {
				existTaxGroupItems = true;
			}

			long total = 0L;

			for (SalesTaxDailySummaryDto item : salesTaxDailySummaryList) {

				// 商品グループごと売上 取得
				SalesReportDataTenpoDto.TaxGroupItem taxGroupItem = new SalesReportDataTenpoDto().new TaxGroupItem();

				// 税率グループ名
				taxGroupItem.setTaxRate(item.getTaxRate().toString());

				// 日/月別 総税込額
				taxGroupItem.setTaxRateSales(item.getTaxRateSales());

				total += item.getTaxRateSales();

				taxGroupItems.add(taxGroupItem);
			}

			return this;
		}
	}

	public class CompanySaleGoodsGroupItems implements Execute<CompanySaleGoodsGroupItems> {

		private Hmma21CommonDto hmma21Common;
		private SalesDailySummaryDto salesDailySummary;
		private TicketItems ticketItems;
		private DepositTax depositTax;
		public List<SalesReportDataTenpoDto.GroupSalesItem> companyGoodsGroupItems;

		public CompanySaleGoodsGroupItems(Hmma21CommonDto hmma21Common, SalesDailySummaryDto salesDailySummary,
				DepositTax depositTax, TicketItems ticketItems) {
			this.hmma21Common = hmma21Common;
			this.salesDailySummary = salesDailySummary;
			this.depositTax = depositTax;
			this.ticketItems = ticketItems;
		}

		protected List<SalesCompanyGroupDailySummaryDto> selectCompanyGroupDailySummaryList() {
			return salesCompanyGroupDailySummaryDao.selectById(hmma21Common.companyCd, hmma21Common.officeCd,
					hmma21Common.openDateStart, hmma21Common.openDateEnd);
		}

		@Override
		public CompanySaleGoodsGroupItems execute() {

			List<SalesCompanyGroupDailySummaryDto> salesCompanyGroupDailySummaryList = selectCompanyGroupDailySummaryList();

			// (社販)商品グループごとの売上、内税、売上比率
			List<SalesReportDataTenpoDto.GroupSalesItem> coGroupSalesItemList = new ArrayList<SalesReportDataTenpoDto.GroupSalesItem>();
			for (SalesCompanyGroupDailySummaryDto item : salesCompanyGroupDailySummaryList) {

				// 社販 商品グループごと売上 取得
				SalesReportDataTenpoDto.GroupSalesItem groupSalesItem = new SalesReportDataTenpoDto().new GroupSalesItem();

				// 商品グループ名
				groupSalesItem.setSellGroupName(item.getSellGroupName());

				// 商品グループ 社販 売上
				CreateUriageDispVo vo = createUriageDisp(item.getSellGroupSales(), item.getSellGroupSalesTax(),
						ticketItems.totalSalesCalcMaeuke(salesDailySummary.getTotalSales()));
				groupSalesItem.setSellGroupSales(vo.uriage);
				groupSalesItem.setSellGroupTax(vo.uchizei);
				groupSalesItem.setSellGroupRate(vo.rate);
				groupSalesItem.setSellGroupRateDsp(vo.rateDisp);

				coGroupSalesItemList.add(groupSalesItem);
			}
			this.companyGoodsGroupItems = coGroupSalesItemList;
			return this;
		}

		private CreateUriageDispVo createUriageDisp(long itemSales, long itemSalesTax, Long totalSales) {
			return depositTax.createUriageDisp(itemSales, itemSalesTax, totalSales);
		}
	}

	// TODO チケットUSEのオブジェクトも利用する必要がある。
	// 前受け機能有効の場合にはチケット利用で売上計上する必要があるので
	public class TicketItems implements Execute<TicketItems> {
		private Hmma21CommonDto hmma21Common;
		private SalesDailySummaryDto salesDailySummary;
		private Maeuke maeuke;
		private DepositTax depositTax;
		private TicketUse ticketUse;

		private long allTotal;
		private long cashSalesTotal;
		private long creditSalesTotal;
		private long ticketSellSalesTotal;
		private long newCustomertSalesTotal;
		private long repeatCustomertSalesTotal;
		private long sexFemaleSalesTotal;
		private long sexManSalesTotal;
		private long sexOtherSalesTotal;

		private long allTotalTax;
		private long cashSalesTotalTax;
		private long creditSalesTotalTax;
		private long ticketSellSalesTotalTax;
		private long newCustomertSalesTotalTax;
		private long repeatCustomertSalesTotalTax;
		private long sexFemaleSalesTotalTax;
		private long sexManSalesTotalTax;
		private long sexOtherSalesTotalTax;

		public boolean existTicketSellItems;
		public List<SalesReportDataTenpoDto.TicketSellItem> ticketSellItems;
		public Map<String, Long> map;
		public Map<String, Long> mapTax;

		public TicketItems() {

		}

		public TicketItems(Hmma21CommonDto hmma21Common, SalesDailySummaryDto salesDailySummary, DepositTax depositTax,
				TicketUse ticketUse) {

			this.hmma21Common = hmma21Common;
			this.salesDailySummary = salesDailySummary;
			this.maeuke = hmma21Common.maeuke;
			this.depositTax = depositTax;
			this.ticketUse = ticketUse;
		}

		protected List<SalesTicketDailySummaryDto> selectSalesTicketDailySummaryList() {
			return salesTicketDailySummaryDao.selectById(hmma21Common.companyCd, hmma21Common.officeCd,
					hmma21Common.openDateStart, hmma21Common.openDateEnd);
		}

		@Override
		public TicketItems execute() {

			List<SalesTicketDailySummaryDto> salesTicketDailySummaryList = selectSalesTicketDailySummaryList();

			// コース or チャージチケットごとの売上、内税、売上比率
			List<SalesReportDataTenpoDto.TicketSellItem> ticketSellItemList = new ArrayList<SalesReportDataTenpoDto.TicketSellItem>();

			existTicketSellItems = false;
			if (null != salesTicketDailySummaryList && 0 < salesTicketDailySummaryList.size()) {
				existTicketSellItems = true;
			}

			Map<String, Long> map = new HashMap<String, Long>();
			Map<String, Long> mapTax = new HashMap<String, Long>();
			for (SalesTicketDailySummaryDto item : salesTicketDailySummaryList) {

				// 前受け機能有効の場合の処理
				if (maeuke == Maeuke.MAEUKE) {
					allTotal = allTotal + item.getSellTicketSales();
					allTotalTax = allTotalTax + item.getSellTicketSalesTax();

					cashSalesTotal = cashSalesTotal + item.getCashSales();
					if (item.getCashSales() > 0) {
						cashSalesTotalTax = cashSalesTotalTax + item.getSellTicketSalesTax();
					}

					creditSalesTotal = creditSalesTotal + item.getCreditSales();
					if (item.getCreditSales() > 0) {
						creditSalesTotalTax = creditSalesTotalTax + item.getSellTicketSalesTax();
					}

					ticketSellSalesTotal = ticketSellSalesTotal + item.getSellTicketSales();
					ticketSellSalesTotalTax = ticketSellSalesTotalTax + item.getSellTicketSalesTax();

					newCustomertSalesTotal = newCustomertSalesTotal + item.getNewCustomertSales();
					if (item.getNewCustomertSales() > 0) {
						newCustomertSalesTotalTax = newCustomertSalesTotalTax + item.getSellTicketSalesTax();
					}

					repeatCustomertSalesTotal = repeatCustomertSalesTotal + item.getRepeatCustomertSales();
					if (item.getRepeatCustomertSales() > 0) {
						repeatCustomertSalesTotalTax = repeatCustomertSalesTotalTax + item.getSellTicketSalesTax();
					}

					sexFemaleSalesTotal = sexFemaleSalesTotal + item.getSexFemaleSales();
					if (item.getSexFemaleSales() > 0) {
						sexFemaleSalesTotalTax = sexFemaleSalesTotalTax + item.getSellTicketSalesTax();
					}

					sexManSalesTotal = sexManSalesTotal + item.getSexManSales();
					if (item.getSexManSales() > 0) {
						sexManSalesTotalTax = sexManSalesTotalTax + item.getSellTicketSalesTax();
					}

					sexOtherSalesTotal = sexOtherSalesTotal + item.getSexOtherSales();
					if (item.getSexOtherSales() > 0) {
						sexOtherSalesTotalTax = sexOtherSalesTotalTax + item.getSellTicketSalesTax();
					}
				}
				if (map.containsKey(item.getGoodsGroup())) {
					map.put(item.getGoodsGroup(),
							map.get(item.getGoodsGroup()) + item.getSellTicketSales().longValue());
				} else {
					map.put(item.getGoodsGroup(), item.getSellTicketSales());
				}
				if (mapTax.containsKey(item.getGoodsGroup())) {
					mapTax.put(item.getGoodsGroup(),
							mapTax.get(item.getGoodsGroup()) + item.getSellTicketSalesTax().longValue());
				} else {
					mapTax.put(item.getGoodsGroup(), item.getSellTicketSalesTax().longValue());
				}
			}
			for (SalesTicketDailySummaryDto item : salesTicketDailySummaryList) {

				SalesReportDataTenpoDto.TicketSellItem ticketSalesItem = new SalesReportDataTenpoDto().new TicketSellItem();

				// チケット名
				ticketSalesItem.setSellTicketName(item.getSellTicketName());

				// チケット 売上
				CreateUriageDispVo vo = createUriageDisp(item.getSellTicketSales(), item.getSellTicketSalesTax(),
						totalSalesCalcMaeuke(salesDailySummary.getTotalSales()));
				ticketSalesItem.setSellTicketSales(vo.uriage);
				ticketSalesItem.setSellTicketTax(vo.uchizei);
				ticketSalesItem.setSellTicketRate(vo.rate);
				ticketSalesItem.setSellTicketRateDsp(vo.rateDisp);
				ticketSellItemList.add(ticketSalesItem);
			}
			this.ticketSellItems = ticketSellItemList;
			if (maeuke != Maeuke.MAEUKE) {
				for (Map.Entry<String, Long> m : map.entrySet()) {
					m.setValue(0L);
				}
			}
			this.map = map;
			this.mapTax = mapTax;
			return this;
		}

		// TODO 前受け機能有効の場合には売上比率を「０．０」に設定
		private CreateUriageDispVo createUriageDisp(long itemSales, long itemSalesTax, Long totalSales) {
			CreateUriageDispVo createUriageDispVo = depositTax.createUriageDisp(itemSales, itemSalesTax, totalSales);
			if (Maeuke.MAEUKE == maeuke) {
				createUriageDispVo.rate = 0.0f;
				createUriageDispVo.rateDisp = "0.0";
			}
			return createUriageDispVo;
		}

		// TODO 前受け機能有効の場合にはチケット利用分を売上に計上する
		public long totalSalesCalcMaeuke(long l) {
			if (Maeuke.MAEUKE == maeuke)
				return l - allTotal + ticketUse.ticketUsedTotal;
			return l;
		}

		public long totalSalesCalcMaeukeTax(long l) {
			if (Maeuke.MAEUKE == maeuke)
				return l - allTotalTax;
			return l;
		}

		public long cashSalesTotalCalcMaeuke(long l) {
			if (Maeuke.MAEUKE == maeuke)
				return l - cashSalesTotal;
			return l;
		}

		public long cashSalesTotalCalcMaeukeTax(long l) {
			if (Maeuke.MAEUKE == maeuke)
				return l - cashSalesTotalTax;
			return l;
		}

		public long creditSalesTotalCalcMaeuke(long l) {
			if (Maeuke.MAEUKE == maeuke)
				return l - creditSalesTotal;
			return l;
		}

		public long ticketSellSalesTotalCalcMaeuke(long l) {
			if (Maeuke.MAEUKE == maeuke)
				return l - ticketSellSalesTotal + ticketUse.ticketUsedTotal;
			return l;
		}

		public long ticketSellSalesTotalCalcMaeukeTax(long l) {
			if (Maeuke.MAEUKE == maeuke)
				return l - ticketSellSalesTotalTax;
			return l;
		}

		public long sexOtherSalesTotalCalcMaeuke(long l) {
			if (Maeuke.MAEUKE == maeuke)
				return l - sexOtherSalesTotal;
			return l;
		}

		public long sexOtherSalesTotalCalcMaeukeTax(long l) {
			if (Maeuke.MAEUKE == maeuke)
				return l - sexOtherSalesTotalTax;
			return l;
		}

		public long sexManSalesTotalCalcMaeuke(long l) {
			if (Maeuke.MAEUKE == maeuke)
				return l - sexManSalesTotal;
			return l;
		}

		public long sexManSalesTotalCalcMaeukeTax(long l) {
			if (Maeuke.MAEUKE == maeuke)
				return l - sexManSalesTotalTax;
			return l;
		}

		public long sexFemaleSalesTotalCalcMaeuke(long l) {
			if (Maeuke.MAEUKE == maeuke)
				return l - sexFemaleSalesTotal;
			return l;
		}

		public long sexFemaleSalesTotalCalcMaeukeTax(long l) {
			if (Maeuke.MAEUKE == maeuke)
				return l - sexFemaleSalesTotalTax;
			return l;
		}

		public long repeatCustomertSalesTotalCalcMaeuke(long l) {
			if (Maeuke.MAEUKE == maeuke)
				return l - repeatCustomertSalesTotal;
			return l;
		}

		public long repeatCustomertSalesTotalCalcMaeukeTax(long l) {
			if (Maeuke.MAEUKE == maeuke)
				return l - repeatCustomertSalesTotalTax;
			return l;
		}

		public long newCustomertSalesTotalCalcMaeuke(long l) {
			if (Maeuke.MAEUKE == maeuke)
				return l - newCustomertSalesTotal;
			return l;
		}

		public long newCustomertSalesTotalCalcMaeukeTax(long l) {
			if (Maeuke.MAEUKE == maeuke)
				return l - newCustomertSalesTotalTax;
			return l;
		}

		public long getGroupSalesCalcMaeuke(String goodsGroup) {
			if (Maeuke.MAEUKE == maeuke) {
				if (map.containsKey(goodsGroup)) {
					return map.get(goodsGroup);
				}
			}
			return 0L;
		}

		public long getGroupSalesCalcMaeukeTax(String goodsGroup) {
			if (Maeuke.MAEUKE == maeuke) {
				if (mapTax.containsKey(goodsGroup)) {
					return mapTax.get(goodsGroup);
				}
			}
			return 0L;
		}
	}

	public class Denomination implements Execute<Denomination> {
		private SalesDailySummaryDto salesDailySummary;
		private TicketItems ticketItems;
		private DepositTax depositTax;
		public Long cashSales;
		public Long cashSalesTax;
		public Float cashSalesRate;
		public String cashSalesRateDsp;
		public Long creditSales;
		public Long creditSalesTax;
		public Float creditSalesRate;
		public String creditSalesRateDsp;
		public Long saleProceedsTaxfree;
		public Long ticketSellSales;
		public Long ticketSellSalesTax;
		public Float ticketSellSalesRate;
		public String ticketSellSalesRateDsp;
		public Long receivableSales;
		public Long receivableSalesTax;
		public Float receivableSalesRate;
		public String receivableSalesRateDsp;

		public Denomination(SalesDailySummaryDto salesDailySummary, TicketItems ticketItems, DepositTax depositTax) {
			this.salesDailySummary = salesDailySummary;
			this.ticketItems = ticketItems;
			this.depositTax = depositTax;
		}

		@Override
		public Denomination execute() {

			CreateUriageDispVo vo;

			// 現金売上(売上)
			vo = createUriageDisp(ticketItems.cashSalesTotalCalcMaeuke(salesDailySummary.getCashSales()),
					salesDailySummary.getCashSalesTax(), salesDailySummary.getTotalSales());
			cashSales = vo.uriage;
			cashSalesTax = vo.uchizei;
			cashSalesRate = vo.rate;
			cashSalesRateDsp = vo.rateDisp;

			// クレジット売上(売上)
			vo = createUriageDisp(ticketItems.creditSalesTotalCalcMaeuke(salesDailySummary.getCreditSales()),
					salesDailySummary.getCreditSalesTax(), salesDailySummary.getTotalSales());
			// 送料(EC売上)
			Long totalPostage = salesDailySummary.getTotalPostage();
			// 送料(内税)
			Long totalPostageTax = depositTax.calcTax(totalPostage);

			creditSales = vo.uriage;
			creditSalesTax = vo.uchizei + totalPostageTax;
			creditSalesRate = vo.rate;
			creditSalesRateDsp = vo.rateDisp;

			// 非課税商品券売上
			saleProceedsTaxfree = salesDailySummary.getSalesProceedsTaxfree();

			// 商品券売上(売上)
			vo = createUriageDisp(ticketItems.ticketSellSalesTotalCalcMaeuke(salesDailySummary.getTicketSellSales()),
					salesDailySummary.getTicketSellSalesTax(), salesDailySummary.getTotalSales());
			ticketSellSales = vo.uriage;
			ticketSellSalesTax = vo.uchizei;
			ticketSellSalesRate = vo.rate;
			ticketSellSalesRateDsp = vo.rateDisp;

			// 売掛金(売上)
			vo = createUriageDisp(ticketItems.ticketSellSalesTotalCalcMaeuke(salesDailySummary.getReceivableSales()),
					salesDailySummary.getReceivableSalesTax(), salesDailySummary.getTotalSales());
			receivableSales = vo.uriage;
			receivableSalesTax = vo.uchizei;
			receivableSalesRate = vo.rate;
			receivableSalesRateDsp = vo.rateDisp;

			return this;
		}

		private CreateUriageDispVo createUriageDisp(long itemSales, long itemSalesTax, Long totalSales) {
			return depositTax.createUriageDisp(itemSales, itemSalesTax, totalSales);
		}

	}

	public class ChargeAccountDebit implements Execute<ChargeAccountDebit> {

		public Long beforeReceivable;
		public Long paymentReceivable;
		public Long todayReceivable;
		private Long receivableSales;

		public ChargeAccountDebit(SalesDailySummaryDto salesDailySummary) {

			// 売掛金(本日入金)
			paymentReceivable = salesDailySummary.getPaymentReceivable();
			// 売掛金(本日残金)
			todayReceivable = salesDailySummary.getBeforeReceivable();
			// 売掛金売上
			receivableSales = salesDailySummary.getReceivableSales();
		}

		@Override
		public ChargeAccountDebit execute() {

			// 売掛金(前日残高)
			beforeReceivable = todayReceivable + paymentReceivable - receivableSales;

			return this;
		}
	}

	public class TicketUse implements Execute<TicketUse> {
		private Hmma21CommonDto hmma21Common;

		public boolean existTicketUsedItems;
		public Long ticketUsedTotal;
		public List<SalesReportDataTenpoDto.TicketUsedItem> ticketUsedItems;

		public TicketUse(Hmma21CommonDto hmma21Common) {
			this.hmma21Common = hmma21Common;
		}

		protected List<SalesTicketUsedDailySummaryDto> salesTicketUsedDailySummaryDao() {
			return salesTicketUsedDailySummaryDao.selectById(hmma21Common.companyCd, hmma21Common.officeCd,
					hmma21Common.openDateStart, hmma21Common.openDateEnd);
		}

		@Override
		public TicketUse execute() {

			List<SalesTicketUsedDailySummaryDto> salesTicketUsedDailySummaryList = salesTicketUsedDailySummaryDao();

			// コース or チャージチケットごとの本日利用件数、利用額、本日残高
			List<SalesReportDataTenpoDto.TicketUsedItem> ticketUsedItemList = new ArrayList<SalesReportDataTenpoDto.TicketUsedItem>();

			existTicketUsedItems = false;
			if (null != salesTicketUsedDailySummaryList && 0 < salesTicketUsedDailySummaryList.size()) {
				existTicketUsedItems = true;
			}

			// チケット利用 合計金額
			ticketUsedTotal = 0L;
			for (SalesTicketUsedDailySummaryDto item : salesTicketUsedDailySummaryList) {

				Long usedTicketCount;
				Long usedTicketPrice;
				Long usedTicketReceivable;
				SalesReportDataTenpoDto.TicketUsedItem ticketUsedItem = new SalesReportDataTenpoDto().new TicketUsedItem();

				// チケット名
				ticketUsedItem.setUsedTicketName(item.getSellTicketName());

				// チケット 利用件数
				usedTicketCount = item.getUsedTicketCount();
				ticketUsedItem.setUsedTicketCount(usedTicketCount);

				// チケット 利用額
				usedTicketPrice = item.getUsedTicketPrice();
				ticketUsedItem.setUsedTicketPrice(usedTicketPrice);

				// チケット 残高
				usedTicketReceivable = item.getUsedTicketReceivable();
				ticketUsedItem.setUsedTicketReceivable(usedTicketReceivable);

				ticketUsedItemList.add(ticketUsedItem);

				// チケット利用 合計金額 算出
				ticketUsedTotal = ticketUsedTotal + ticketUsedItem.getUsedTicketPrice();
			}
			this.ticketUsedItems = ticketUsedItemList;
			return this;
		}
	}

	public class Customer implements Execute<Customer> {
		private SalesDailySummaryDto salesDailySummary;
		private TicketItems ticketItems;

		public Long salesVisitorCount;
		public Float salesVisitorUnitPrice;
		public String salesVisitorUnitPriceDsp;
		public Long useTicketCount;
		public Float useTicketUnitPrice;
		public String useTicketUnitPriceDsp;
		public Long totalVisitorCount;
		public Long ticketSalesCount;
		public Float ticketSalesUnitPrice;
		public String ticketSalesUnitPriceDsp;
		public Float ticketSalesCountRate;
		public String ticketSalesCountRateDsp;
		public Long nominateTechCount;
		public Float nominateTechUnitPrice;
		public String nominateTechUnitPriceDsp;
		public Float nominateTechCountRate;
		public String nominateTechCountRateDsp;
		public Long freeTechCount;
		public Float freeTechUnitPrice;
		public String freeTechUnitPriceDsp;
		public Float freeTechCountRate;
		public String freeTechCountRateDsp;
		public Long storeSellCount;
		public Float storeSellUnitPrice;
		public String storeSellUnitPriceDsp;
		public Float storeSellCountRate;
		public String storeSellCountRateDsp;
		public Long companySalesCount;
		public Float companySalesUnitPrice;
		public String companySalesUnitPriceDsp;
		public Float companySalesCountRate;
		public String companySalesCountRateDsp;
		public Long newCustomertCount;
		public Float newCustomertUnitPrice;
		public String newCustomertUnitPriceDsp;
		public Float newCustomertCountRate;
		public String newCustomertCountRateDsp;
		public Long repeatCustomertCount;
		public Float repeatCustomertUnitPrice;
		public String repeatCustomertUnitPriceDsp;
		public Float repeatCustomertCountRate;
		public String repeatCustomertCountRateDsp;
		public Long sexFemaleCount;
		public Float sexFemaleUnitPrice;
		public String sexFemaleUnitPriceDsp;
		public Float sexFemaleCountRate;
		public String sexFemaleCountRateDsp;
		public Long sexManCount;
		public Float sexManUnitPrice;
		public String sexManUnitPriceDsp;
		public Float sexManCountRate;
		public String sexManCountRateDsp;
		public Long sexOtherCount;
		public Float sexOtherUnitPrice;
		public String sexOtherUnitPriceDsp;
		public Float sexOtherCountRate;
		public String sexOtherCountRateDsp;

		public Integer kokyakuRegistCountOfLm;
		public Integer kokyakuRegistSummaryOfLm;
		public Integer mailRegistCount;
		public Integer mailRegistSummary;

		public Customer(SalesDailySummaryDto salesDailySummary, TicketItems ticketItems) {
			this.salesDailySummary = salesDailySummary;
			this.ticketItems = ticketItems;
		}

		@Override
		public Customer execute() {

			CreateTankaDispVo vo;
			long totalSales = ticketItems.totalSalesCalcMaeuke(salesDailySummary.getTotalSales());
			// 売上客数(客数)
			vo = createTankaDisp(salesDailySummary.getSalesVisitorCount(), totalSales);
			salesVisitorCount = vo.count;
			salesVisitorUnitPrice = vo.unitPrice;
			salesVisitorUnitPriceDsp = vo.PriceDsp;

			// チケット利用客数(客数)
			vo = createTankaDisp(salesDailySummary.getUseTicketCount(), salesDailySummary.getUseTicket());
			useTicketCount = vo.count;
			useTicketUnitPrice = vo.unitPrice;
			useTicketUnitPriceDsp = vo.PriceDsp;

			// 総来客数(客数) 売上客数 + チケット利用客数
			totalVisitorCount = salesDailySummary.getTotalVisitorCount();

			// チケット販売客数(客数)
			vo = createTankaDisp(salesDailySummary.getTicketSalesCount(), salesDailySummary.getTicketSales());
			ticketSalesCount = vo.count;
			ticketSalesUnitPrice = vo.unitPrice;
			ticketSalesUnitPriceDsp = vo.PriceDsp;

			// チケット販売客数(比率)
			ticketSalesCountRate = calcRate(salesVisitorCount, ticketSalesCount);

			// チケット販売客数(比率) 表示用
			ticketSalesCountRateDsp = hmma021C1Logic.floatRoundHalfUp(ticketSalesCountRate);

			// 指名技術客数(客数)
			vo = createTankaDisp(salesDailySummary.getNominateTechCount(), salesDailySummary.getNominateTechSales());
			nominateTechCount = vo.count;
			nominateTechUnitPrice = vo.unitPrice;
			nominateTechUnitPriceDsp = vo.PriceDsp;

			// 指名技術客数(比率)
			nominateTechCountRate = calcRate(salesVisitorCount, nominateTechCount);

			// 指名技術客数(比率) 表示用
			nominateTechCountRateDsp = hmma021C1Logic.floatRoundHalfUp(nominateTechCountRate);

			// フリー技術客数(客数)
			vo = createTankaDisp(salesDailySummary.getFreeTechCount(), salesDailySummary.getFreeTechSales());
			freeTechCount = vo.count;
			freeTechUnitPrice = vo.unitPrice;
			freeTechUnitPriceDsp = vo.PriceDsp;

			// フリー技術客数(比率)
			freeTechCountRate = calcRate(salesVisitorCount, freeTechCount);

			// フリー技術客数(比率) 表示用
			freeTechCountRateDsp = hmma021C1Logic.floatRoundHalfUp(freeTechCountRate);

			// 店販客数(客数)
			vo = createTankaDisp(salesDailySummary.getStoreSellCount(), salesDailySummary.getStoreSellSales());
			storeSellCount = vo.count;
			storeSellUnitPrice = vo.unitPrice;
			storeSellUnitPriceDsp = vo.PriceDsp;

			// 店販客数(比率)
			storeSellCountRate = calcRate(salesVisitorCount, storeSellCount);

			// 店販客数(比率) 表示用
			storeSellCountRateDsp = hmma021C1Logic.floatRoundHalfUp(storeSellCountRate);

			// 社販客数(客数)
			vo = createTankaDisp(salesDailySummary.getCompanySalesCount(), salesDailySummary.getCompanySales());
			companySalesCount = vo.count;
			companySalesUnitPrice = vo.unitPrice;
			companySalesUnitPriceDsp = vo.PriceDsp;

			// 社販客数(比率)
			companySalesCountRate = calcRate(salesVisitorCount, companySalesCount);

			// 社販客数(比率) 表示用
			companySalesCountRateDsp = hmma021C1Logic.floatRoundHalfUp(companySalesCountRate);

			// 新規客数(客数)
			vo = createTankaDisp(salesDailySummary.getNewCustomertCount(), salesDailySummary.getNewCustomertSales());
			newCustomertCount = vo.count;
			newCustomertUnitPrice = vo.unitPrice;
			newCustomertUnitPriceDsp = vo.PriceDsp;

			// 新規客数(比率)
			newCustomertCountRate = calcRate(totalVisitorCount, newCustomertCount);

			// 新規客数(比率) 表示用
			newCustomertCountRateDsp = hmma021C1Logic.floatRoundHalfUp(newCustomertCountRate);

			// リピート客数(客数)
			vo = createTankaDisp(salesDailySummary.getRepeatCustomertCount(),
					ticketItems.repeatCustomertSalesTotalCalcMaeuke(salesDailySummary.getRepeatCustomertSales()));
			repeatCustomertCount = vo.count;
			repeatCustomertUnitPrice = vo.unitPrice;
			repeatCustomertUnitPriceDsp = vo.PriceDsp;

			// リピート客数(比率)
			repeatCustomertCountRate = calcRate(totalVisitorCount, repeatCustomertCount);

			// リピート客数(比率) 表示用
			repeatCustomertCountRateDsp = hmma021C1Logic.floatRoundHalfUp(repeatCustomertCountRate);

			// 女性客数(客数)
			vo = createTankaDisp(salesDailySummary.getSexFemaleCount(),
					ticketItems.sexFemaleSalesTotalCalcMaeuke(salesDailySummary.getSexFemaleCustomerSales()));
			sexFemaleCount = vo.count;
			sexFemaleUnitPrice = vo.unitPrice;
			sexFemaleUnitPriceDsp = vo.PriceDsp;

			// 女性客数(比率)
			sexFemaleCountRate = calcRate(totalVisitorCount, sexFemaleCount);

			// 女性客数(比率) 表示用
			sexFemaleCountRateDsp = hmma021C1Logic.floatRoundHalfUp(sexFemaleCountRate);

			// 男性客数(客数)
			vo = createTankaDisp(salesDailySummary.getSexManCount(),
					ticketItems.sexManSalesTotalCalcMaeuke(salesDailySummary.getSexManCustomerSales()));
			sexManCount = vo.count;
			sexManUnitPrice = vo.unitPrice;
			sexManUnitPriceDsp = vo.PriceDsp;

			// 男性客数(比率)
			sexManCountRate = calcRate(totalVisitorCount, sexManCount);

			// 男性客数(客単価) 表示用
			sexManCountRateDsp = hmma021C1Logic.floatRoundHalfUp(sexManCountRate);

			// 不明客数(客数)
			vo = createTankaDisp(salesDailySummary.getSexOtherCount(),
					ticketItems.sexOtherSalesTotalCalcMaeuke(salesDailySummary.getSexOtherCustomerSales()));
			sexOtherCount = vo.count;
			sexOtherUnitPrice = vo.unitPrice;
			sexOtherUnitPriceDsp = vo.PriceDsp;

			// 不明客数(比率)
			sexOtherCountRate = calcRate(totalVisitorCount, sexOtherCount);

			// 不明客数(比率) 表示用
			sexOtherCountRateDsp = hmma021C1Logic.floatRoundHalfUp(sexOtherCountRate);

			// LiveMembers登録数
			kokyakuRegistCountOfLm = salesDailySummary.getKokyakuRegistCountOfLm();

			// LiveMembers登録数
			kokyakuRegistSummaryOfLm = salesDailySummary.getKokyakuRegistSummaryOfLm();

			// メール登録数
			mailRegistCount = salesDailySummary.getMailRegistCount();

			// メール登録数
			mailRegistSummary = salesDailySummary.getMailRegistSummary();

			return this;
		}
	}

	public class Approach implements Execute<Approach> {
		private Hmma21CommonDto hmma21Common;
		public boolean existApproachItems;
		public List<SalesReportDataTenpoDto.ApproachItem> approachItems;

		public Approach(Hmma21CommonDto hmma21Common) {
			this.hmma21Common = hmma21Common;
		}

		protected List<SalesApproachTypeDailySummaryDto> selectApproachList() {
			return salesApproachTypeDailySummaryDao.selectById(hmma21Common.companyCd, hmma21Common.officeCd,
					hmma21Common.openDateStart, hmma21Common.openDateEnd);
		}

		@Override
		public Approach execute() {
			List<SalesApproachTypeDailySummaryDto> salesApproachTypeDailySummaryList = selectApproachList();

			// アプローチ商品ごとの成約件数、未成約件数、アプローチ件数
			List<SalesReportDataTenpoDto.ApproachItem> approachItemList = new ArrayList<SalesReportDataTenpoDto.ApproachItem>();

			existApproachItems = false;
			if (null != salesApproachTypeDailySummaryList && 0 < salesApproachTypeDailySummaryList.size()) {
				existApproachItems = true;
			}

			for (SalesApproachTypeDailySummaryDto item : salesApproachTypeDailySummaryList) {
				SalesReportDataTenpoDto.ApproachItem approachItem = new SalesReportDataTenpoDto().new ApproachItem();

				// 商品名
				approachItem.setApproachGoodsName(item.getGoodsName());

				// 成約件数
				approachItem.setApproachContractCount(item.getContractsCount());

				// 未成約件数
				approachItem.setApproachNocontractCount(item.getNotContractsCount());

				// アプローチ件数
				approachItem.setApproachTotalCount(item.getContractsCount() + item.getNotContractsCount());

				approachItemList.add(approachItem);
			}
			this.approachItems = approachItemList;
			return this;
		}
	}

	public class CreditCompany implements Execute<CreditCompany> {
		private Hmma21CommonDto hmma21Common;
		public boolean existCardItems;
		public List<SalesReportDataTenpoDto.CardItem> cardItems;

		public CreditCompany(Hmma21CommonDto hmma21Common) {
			this.hmma21Common = hmma21Common;
		}

		protected List<SalesCardTypeDailySummaryDto> selectSalesCardTypeDailySummaryList() {
			return salesCardTypeDailySummaryDao.selectById(hmma21Common.companyCd, hmma21Common.officeCd,
					hmma21Common.openDateStart, hmma21Common.openDateEnd);
		}

		@Override
		public CreditCompany execute() {

			List<SalesCardTypeDailySummaryDto> salesCardTypeDailySummaryList = selectSalesCardTypeDailySummaryList();

			// カード会社ごとの金額、件数
			List<SalesReportDataTenpoDto.CardItem> cardItemList = new ArrayList<SalesReportDataTenpoDto.CardItem>();

			existCardItems = false;
			if (null != salesCardTypeDailySummaryList && 0 < salesCardTypeDailySummaryList.size()) {
				existCardItems = true;
			}

			for (SalesCardTypeDailySummaryDto item : salesCardTypeDailySummaryList) {

				SalesReportDataTenpoDto.CardItem cardItem = new SalesReportDataTenpoDto().new CardItem();

				// カード名
				cardItem.setUsedCardName(item.getUsedCardName());

				// カード金額
				cardItem.setUsedCardPrice(item.getUsedCardPrice());

				// カード利用件数
				cardItem.setUsedCardCount(item.getUsedCardCount());

				cardItemList.add(cardItem);
			}
			this.cardItems = cardItemList;
			return this;
		}
	}

	public class TicketCertificate implements Execute<TicketCertificate> {
		private Hmma21CommonDto hmma21Common;
		public boolean existTicketItems;
		public List<SalesReportDataTenpoDto.TicketItem> ticketItems;

		public TicketCertificate(Hmma21CommonDto hmma21Common) {
			this.hmma21Common = hmma21Common;
		}

		protected List<SalesTicketTypeDailySummaryDto> selectSalesTicketTypeDailySummaryList() {
			return salesTicketTypeDailySummaryDao.selectById(hmma21Common.companyCd, hmma21Common.officeCd,
					hmma21Common.openDateStart, hmma21Common.openDateEnd);
		}

		@Override
		public TicketCertificate execute() {

			List<SalesTicketTypeDailySummaryDto> salesTicketTypeDailySummaryList = selectSalesTicketTypeDailySummaryList();

			// 商品券ごとの金額、件数
			List<SalesReportDataTenpoDto.TicketItem> ticketItemList = new ArrayList<SalesReportDataTenpoDto.TicketItem>();

			// 商品券名 取得
			existTicketItems = false;
			if (null != salesTicketTypeDailySummaryList && 0 < salesTicketTypeDailySummaryList.size()) {
				existTicketItems = true;
			}

			for (SalesTicketTypeDailySummaryDto item : salesTicketTypeDailySummaryList) {
				SalesReportDataTenpoDto.TicketItem ticketItem = new SalesReportDataTenpoDto().new TicketItem();
				// カード名
				ticketItem.setUsedTicketName(item.getUsedTicketName());

				// カード金額
				ticketItem.setUsedTicketPrice(item.getUsedTicketPrice());

				// カード利用件数
				ticketItem.setUsedTicketCount(item.getUsedTicketCount());

				ticketItemList.add(ticketItem);
			}
			this.ticketItems = ticketItemList;
			return this;
		}
	}

	public class StayTime implements Execute<StayTime> {
		private SalesDailySummaryDto salesDailySummary;

		public boolean existStayTimeItems;
		public String stayTimeTotal;
		public String stayTimeStandard;
		public String stayTimeDiff;

		public StayTime(SalesDailySummaryDto salesDailySummary) {
			this.salesDailySummary = salesDailySummary;
		}

		@Override
		public StayTime execute() {

			// 総時間 取得
			Integer totalStayTime = salesDailySummary.getStayTimeTotal();

			// 目安時間取得
			Integer standardStayTime = salesDailySummary.getStayTimeStandard();

			if (totalStayTime == null && standardStayTime == null) {
				existStayTimeItems = false;
			} else {
				existStayTimeItems = true;

				if (totalStayTime == null) {
					totalStayTime = 0;
				}

				if (standardStayTime == null) {
					standardStayTime = 0;
				}

				stayTimeTotal = totalStayTime.toString();
				stayTimeStandard = standardStayTime.toString();

				// 差分時間取得
				stayTimeDiff = String.valueOf(totalStayTime - standardStayTime);
			}
			return this;
		}
	}

	public class DiscountSammary implements Execute<DiscountSammary> {
		private Hmma21CommonDto hmma21Common;
		private SalesDailySummaryDto salesDailySummary;

		public List<SalesReportDataTenpoDto.TotalDiscountItem> totalDiscountItems;

		public DiscountSammary(Hmma21CommonDto hmma21Common, SalesDailySummaryDto salesDailySummary) {
			this.hmma21Common = hmma21Common;
			this.salesDailySummary = salesDailySummary;
		}

		protected List<SalesSpecialDiscountDailySummaryDto> selectSalesSpecialDiscountDailySummaryList() {
			return salesSpecialDiscountDailySummaryDao.selectById(hmma21Common.companyCd, hmma21Common.officeCd,
					hmma21Common.openDateStart, hmma21Common.openDateStart);
		}

		protected List<SalesDiscountTicketDailySummaryDto> selectSalesDiscountTicketDailySummaryList() {
			return salesDiscountTicketDailySummaryDao.selectById(hmma21Common.companyCd, hmma21Common.officeCd,
					hmma21Common.openDateStart, hmma21Common.openDateEnd);
		}

		@Override
		public DiscountSammary execute() {

			// 割引ごとの件数、割引額
			List<SalesReportDataTenpoDto.TotalDiscountItem> totalDiscountItemList = new ArrayList<SalesReportDataTenpoDto.TotalDiscountItem>();

			// 一般割引
			SalesReportDataTenpoDto.TotalDiscountItem totalDiscountItem = new SalesReportDataTenpoDto().new TotalDiscountItem();
			totalDiscountItem.setTotalDiscountName("一般割引");
			totalDiscountItem.setTotalDiscountCount(salesDailySummary.getDiscountCount());
			totalDiscountItem.setTotalDiscountPrice(salesDailySummary.getDiscount());
			totalDiscountItemList.add(totalDiscountItem);

			// POSクーポン割引
			totalDiscountItem = new SalesReportDataTenpoDto().new TotalDiscountItem();
			totalDiscountItem.setTotalDiscountName("POSクーポン割引");
			totalDiscountItem.setTotalDiscountCount(salesDailySummary.getDiscountCouponCount());
			totalDiscountItem.setTotalDiscountPrice(salesDailySummary.getDiscountCoupon());
			totalDiscountItemList.add(totalDiscountItem);

			// ポイント割引
			totalDiscountItem = new SalesReportDataTenpoDto().new TotalDiscountItem();
			totalDiscountItem.setTotalDiscountName("ポイント割引");
			totalDiscountItem.setTotalDiscountCount(salesDailySummary.getDiscountPointCount());
			totalDiscountItem.setTotalDiscountPrice(-1L * salesDailySummary.getDiscountPoint());
			totalDiscountItemList.add(totalDiscountItem);

			// 社販割引
			totalDiscountItem = new SalesReportDataTenpoDto().new TotalDiscountItem();
			totalDiscountItem.setTotalDiscountName("社販割引");
			totalDiscountItem.setTotalDiscountCount(salesDailySummary.getDiscountCompanyCount());
			totalDiscountItem.setTotalDiscountPrice(salesDailySummary.getDiscountCompany());
			totalDiscountItemList.add(totalDiscountItem);

			// マイレージ割引
			totalDiscountItem = new SalesReportDataTenpoDto().new TotalDiscountItem();
			totalDiscountItem.setTotalDiscountName("マイレージ割引");
			totalDiscountItem.setTotalDiscountCount(salesDailySummary.getDiscountKokyakuMileageCount());
			totalDiscountItem.setTotalDiscountPrice(salesDailySummary.getDiscountKokyakuMileage());
			totalDiscountItemList.add(totalDiscountItem);

			// 売上(sales) 特定名目割引(合計割引)
			List<SalesSpecialDiscountDailySummaryDto> salSpDiscountList = selectSalesSpecialDiscountDailySummaryList();

			for (SalesSpecialDiscountDailySummaryDto spdDto : salSpDiscountList) {
				totalDiscountItem = new SalesReportDataTenpoDto().new TotalDiscountItem();

				// 割引名
				totalDiscountItem.setTotalDiscountName(spdDto.getSpecialDiscountName());

				// 割引件数
				Long count = spdDto.getSpecialDiscountCount();
				totalDiscountItem.setTotalDiscountCount(count);

				// 割引額
				Long discount = spdDto.getSpecialDiscountPrice();
				totalDiscountItem.setTotalDiscountPrice(discount);

				totalDiscountItemList.add(totalDiscountItem);
			}

			// 売上(sales) 割引券割引(合計割引)
			List<SalesDiscountTicketDailySummaryDto> salDiscountTicketList = selectSalesDiscountTicketDailySummaryList();

			for (SalesDiscountTicketDailySummaryDto dtDto : salDiscountTicketList) {
				totalDiscountItem = new SalesReportDataTenpoDto().new TotalDiscountItem();

				// 割引名
				totalDiscountItem.setTotalDiscountName(dtDto.getDiscountTicketTitle());

				// 割引件数
				Long count = dtDto.getDiscountTicketCount();
				totalDiscountItem.setTotalDiscountCount(count);

				// 割引額
				Long discount = dtDto.getDiscountTicketPrice();
				totalDiscountItem.setTotalDiscountPrice(discount);

				totalDiscountItemList.add(totalDiscountItem);
			}
			this.totalDiscountItems = totalDiscountItemList;
			return this;
		}
	}

	public class SelectJissekiVo {
		public Date kijyunDateStart;
		public Date kijyunDateEnd;
		public String schTenpoGroup;
		public int dispCntFrom;
		public int dispCntTo;
		public int allDataCnt;
	}

	public class AgainCancel implements Execute<AgainCancel> {
		private SalesDailySummaryDto salesDailySummary;
		private Integer cancelCount;
		private Integer againCount;

		public AgainCancel(SalesDailySummaryDto salesDailySummary) {
			this.salesDailySummary = salesDailySummary;
		}

		@Override
		public AgainCancel execute() {
			// キャンセル数
			cancelCount = salesDailySummary.getCancelCount();
			if (null == cancelCount) {
				this.cancelCount = 0;
			}
			// アゲイン数
			againCount = salesDailySummary.getAgainCount();
			if (null == againCount) {
				this.againCount = 0;
			}

			return this;
		}

		/**
		 * @return cancelCount
		 */
		public Integer getCancelCount() {
			return cancelCount;
		}

		/**
		 * @param cancelCount
		 *            セットする cancelCount
		 */
		public void setCancelCount(Integer cancelCount) {
			this.cancelCount = cancelCount;
		}

		/**
		 * @return againCount
		 */
		public Integer getAgainCount() {
			return againCount;
		}

		/**
		 * @param againCount
		 *            セットする againCount
		 */
		public void setAgainCount(Integer againCount) {
			this.againCount = againCount;
		}

	}

	public class GoodsSectionItems implements Execute<GoodsSectionItems> {
		private Hmma21CommonDto hmma21Common;
		private SalesDailySummaryDto salesDailySummary;
		private TicketItems ticketItems;
		private DepositTax depositTax;

		public boolean existGoodsSectionItems;
		public Long goodsSectionSales;
		public Long goodsSectionTax;
		public Float goodsSectionRate;
		public String goodsSectionRateDsp;
		public List<SalesReportDataTenpoDto.GroupSectionSalesItem> goodsSectionItems;

		public GoodsSectionItems(Hmma21CommonDto hmma21Common, SalesDailySummaryDto salesDailySummary,
				TicketItems ticketItems, DepositTax depositTax) {
			this.hmma21Common = hmma21Common;
			this.salesDailySummary = salesDailySummary;
			this.goodsSectionItems = new ArrayList<SalesReportDataTenpoDto.GroupSectionSalesItem>();
			this.ticketItems = ticketItems;
			this.depositTax = depositTax;
		}

		protected List<SalesGroupDailySummaryDto> selectSalesGroupSectionDailySummary() {
			return salesGroupDailySummaryDao.selectBySection(hmma21Common.companyCd, hmma21Common.officeCd,
					hmma21Common.openDateStart, hmma21Common.openDateEnd);
		}

		@Override
		public GoodsSectionItems execute() {

			// 部門ごと売上取得
			List<SalesGroupDailySummaryDto> salesGroupSectionDailySummaryList = selectSalesGroupSectionDailySummary();

			// 部門ごとの売上、内税、売上比率
			existGoodsSectionItems = false;
			if (null != salesGroupSectionDailySummaryList && 0 < salesGroupSectionDailySummaryList.size()) {
				existGoodsSectionItems = true;
			}

			for (SalesGroupDailySummaryDto item : salesGroupSectionDailySummaryList) {

				// 部門ごと売上 取得
				SalesReportDataTenpoDto.GroupSectionSalesItem groupSectionSalesItem = new SalesReportDataTenpoDto().new GroupSectionSalesItem();

				// 部門名
				groupSectionSalesItem.setSectionName(item.getSectionName());

				// 部門に属するグループを取得する
				Long maeukeSales = 0L;
				Long maeukeSalesTax = 0L;
				List<GoodsGroupDto> lstGoodsGroup = goodsGroupDao.selectBySectionId(hmma21Common.companyCd,
						item.getSectionCd());
				for (GoodsGroupDto goodsGroup : lstGoodsGroup) {
					maeukeSales += ticketItems.getGroupSalesCalcMaeuke(goodsGroup.getGoodsGroup());
					maeukeSalesTax += ticketItems.getGroupSalesCalcMaeukeTax(goodsGroup.getGoodsGroup());
				}

				// 部門 売上
				CreateUriageDispVo vo = createUriageDisp((item.getSellGroupSales() - maeukeSales),
						(item.getSellGroupSalesTax() - maeukeSalesTax),
						ticketItems.totalSalesCalcMaeuke(salesDailySummary.getTotalSales()));
				groupSectionSalesItem.setGoodsSectionSales(vo.uriage);
				groupSectionSalesItem.setGoodsSectionTax(vo.uchizei);
				groupSectionSalesItem.setGoodsSectionRate(vo.rate);
				groupSectionSalesItem.setGoodsSectionRateDsp(vo.rateDisp);

				goodsSectionItems.add(groupSectionSalesItem);
			}
			return this;
		}

		private CreateUriageDispVo createUriageDisp(long itemSales, long itemSalesTax, Long totalSales) {
			return depositTax.createUriageDisp(itemSales, itemSalesTax, totalSales);
		}
	}

	/**
	 * 帳票からの売上集計を実行しない true
	 *
	 * @param companyCd
	 * @return
	 */
	public boolean isNoExecuteWebSalesDailySummary(Integer companyCd) {
		return salesDailySummaryLogic.isNoExecuteWebSalesDailySummary(companyCd);
	}

	/**
	 * 未処理データが存在するか？ true:存在する false:存在しない
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param haUserId
	 * @return
	 */
	public boolean isSalesUnattended(Integer companyCd, Integer officeCd, String startDate, String endDate,
			String haUserId) {
		return salesDailySummaryLogic.isSalesUnattended(companyCd, officeCd, startDate, endDate, haUserId);
	}

	/**
	 * エクスパンド用
	 * 未処理データが存在するか？ true:存在する false:存在しない
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param haUserId
	 * @return
	 */
	public boolean isSalesUnattended2(Integer companyCd, Integer officeCd, String startDate, String endDate,
			String haUserId) {
		return salesMonthlySummaryLogic.isSalesUnattended(companyCd, officeCd, startDate, endDate, haUserId);
	}

}
