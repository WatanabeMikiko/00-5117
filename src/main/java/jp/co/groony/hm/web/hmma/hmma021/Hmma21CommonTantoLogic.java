package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.SalesStaffApproachTypeDailySummaryDao;
import jp.co.groony.hm.dao.SalesStaffGroupDailySummaryDao;
import jp.co.groony.hm.dao.SalesStaffTicketDailySummaryDao;
import jp.co.groony.hm.dao.SalesStaffTicketUsedDailySummaryDao;
import jp.co.groony.hm.dto.SalesStaffApproachTypeDailySummaryDto;
import jp.co.groony.hm.dto.SalesStaffDailySummaryDto;
import jp.co.groony.hm.dto.SalesStaffGroupDailySummaryDto;
import jp.co.groony.hm.dto.SalesStaffTicketDailySummaryDto;
import jp.co.groony.hm.dto.SalesStaffTicketUsedDailySummaryDto;
import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonLogic.CreateTankaDispVo;
import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonLogic.Execute;
import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonLogic.Maeuke;

public class Hmma21CommonTantoLogic {

	public transient Hmma21CommonLogic				hmma21CommonLogic;
	public SalesStaffGroupDailySummaryDao			salesStaffGroupDailySummaryDao;
	public SalesStaffApproachTypeDailySummaryDao	salesStaffApproachTypeDailySummaryDao;
	public SalesStaffTicketDailySummaryDao			salesStaffTicketDailySummaryDao;
	public SalesStaffTicketUsedDailySummaryDao		salesStaffTicketUsedDailySummaryDao;

	public Create create(Hmma21CommonDto hmma21Common,
			SalesStaffDailySummaryDto salesStaffDailySummary) {
		return new Create(hmma21Common, salesStaffDailySummary);

	}

	public ProceedsSummary createProceedsSummary(SalesStaffDailySummaryDto salesStaffDailySummaryDto,
			TicketItems ticketItems) {
		return new ProceedsSummary(salesStaffDailySummaryDto, ticketItems);
	}

	public GoodsGroupItems createGoodsGroupItems(Hmma21CommonDto hmma21Common) {
		return new GoodsGroupItems(hmma21Common);
	}

	public GoodsSectionItems createGoodsSectionItems(Hmma21CommonDto hmma21Common) {
		return new GoodsSectionItems(hmma21Common);
	}

	public ApproachItems createApproachItems(Hmma21CommonDto hmma21Common) {
		return new ApproachItems(hmma21Common);
	}

	public StayTime createStayTime(SalesStaffDailySummaryDto salesStaffDailySummaryDto) {
		return new StayTime(salesStaffDailySummaryDto);
	}

	public Score createScore(SalesStaffDailySummaryDto salesStaffDailySummaryDto) {
		return new Score(salesStaffDailySummaryDto);
	}

	public TicketItems createTicketItems(Hmma21CommonDto hmma21Common,
			TicketUse ticketUse) {
		return new TicketItems(hmma21Common, ticketUse);
	}

	public TicketUse createTicketUse(Hmma21CommonDto hmma21Common) {
		return new TicketUse(hmma21Common);
	}

	public Customer createCustomer(SalesStaffDailySummaryDto salesStaffDailySummaryDto) {
		return new Customer(salesStaffDailySummaryDto);
	}

	public class Create implements Execute<Create> {

		private Hmma21CommonDto				hmma21Common;
		private SalesStaffDailySummaryDto	salesStaffDailySummary;
		private TicketItems					ticketItems;
		private TicketUse					ticketUse;
		public ProceedsSummary				proceedsSummary;
		public GoodsSectionItems			goodsSectionItems;
		public GoodsGroupItems				goodsGroupItems;
		public ApproachItems				approachItems;
		public StayTime						stayTime;
		public Score						score;
		public Customer 					customer;

		public Create(
			Hmma21CommonDto hmma21Common,
			SalesStaffDailySummaryDto salesStaffDailySummary) {
			this.hmma21Common = hmma21Common;
			this.salesStaffDailySummary = salesStaffDailySummary;
		}

		@Override
		public Create execute() {

			ticketUse = createTicketUse(hmma21Common).execute();

			ticketItems = createTicketItems(hmma21Common, ticketUse).execute();

			proceedsSummary = createProceedsSummary(
				salesStaffDailySummary,
				ticketItems).execute();

			goodsGroupItems = createGoodsGroupItems(hmma21Common).execute();

			goodsSectionItems = createGoodsSectionItems(hmma21Common).execute();

			// 客数集計
			customer = createCustomer(salesStaffDailySummary).execute();

			approachItems = createApproachItems(hmma21Common).execute();

			stayTime = createStayTime(salesStaffDailySummary).execute();

			score = createScore(salesStaffDailySummary).execute();

			return this;
		}
	}

	public class ProceedsSummary implements Execute<ProceedsSummary> {
		private SalesStaffDailySummaryDto	salesStaffDailySummaryDto;
		private TicketItems					ticketItems;
		public Long							totalSales;
		public Long							totalCount;
		public Float						totalCustomerUnitPrice;
		public String						totalCustomerUnitPriceDisp;
		public Long							totalNominate;
		public Long							totalNominateCount;
		public Float						totalNominateUnitPrice;
		public String						totalNominateUnitPriceDisp;
		public Long							totalFree;
		public Long							totalFreeCount;
		public Float						totalFreeUnitPrice;
		public String						totalFreeUnitPriceDisp;
		public Long							totalTicket;
		public Long							totalTicketCount;
		public Float						totalTicketUnitPrice;
		public String						totalTicketUnitPriceDisp;
		public Long							totalSell;
		public Long							totalSellCount;
		public Float						totalSellUnitPrice;
		public String						totalSellUnitPriceDisp;
		public Long							companySales;
		public Long							totalNominatePrice;
		public Long							nyukaikinUriage;
		public Long							cancellationFee;

		public Long							totalReceivable;
		public Long							totalDiscount;
		public boolean						existNextReserveItems	= false;
		public Long							nextReserveCount;
		public Long							completedReserveCount;
		public String						nextReservePercentDisp;

		protected ProceedsSummary(
			SalesStaffDailySummaryDto salesStaffDailySummaryDto,
			TicketItems ticketItems) {
			this.salesStaffDailySummaryDto = salesStaffDailySummaryDto;
			this.ticketItems = ticketItems;
		}

		@Override
		public ProceedsSummary execute() {

			CreateTankaDispVo createTankaDispVo;

			totalSales = ticketItems.totalSalesMaeukeCalc(salesStaffDailySummaryDto.getTotalSales());
			totalCount = salesStaffDailySummaryDto.getSalesVisitorCount();

			createTankaDispVo = hmma21CommonLogic.createTankaDisp(
				totalCount,
				totalSales);
			totalCustomerUnitPrice = createTankaDispVo.unitPrice;
			totalCustomerUnitPriceDisp = createTankaDispVo.PriceDsp;

			totalNominate = salesStaffDailySummaryDto.getNominateTechSales();
			totalNominateCount = salesStaffDailySummaryDto.getNominateTechCount();

			createTankaDispVo = hmma21CommonLogic.createTankaDisp(
				totalNominateCount,
				totalNominate);
			totalNominateUnitPrice = createTankaDispVo.unitPrice;
			totalNominateUnitPriceDisp = createTankaDispVo.PriceDsp;

			totalFree = salesStaffDailySummaryDto.getFreeTechSales();
			totalFreeCount = salesStaffDailySummaryDto.getFreeTechCount();
			createTankaDispVo = hmma21CommonLogic.createTankaDisp(
				totalFreeCount,
				totalFree);
			totalFreeUnitPrice = createTankaDispVo.unitPrice;
			totalFreeUnitPriceDisp = createTankaDispVo.PriceDsp;

			totalTicket = ticketItems.totalSalesMaeukeCalc(salesStaffDailySummaryDto.getTicketSales());
			totalTicketCount = salesStaffDailySummaryDto.getTicketSalesCount();
			createTankaDispVo = hmma21CommonLogic.createTankaDisp(
				totalTicketCount,
				totalTicket);
			totalTicketUnitPrice = createTankaDispVo.unitPrice;
			totalTicketUnitPriceDisp = createTankaDispVo.PriceDsp;

			totalSell = salesStaffDailySummaryDto.getStoreSellSales();
			totalSellCount = salesStaffDailySummaryDto.getStoreSellCount();
			createTankaDispVo = hmma21CommonLogic.createTankaDisp(
				totalSellCount,
				totalSell);
			totalSellUnitPrice = createTankaDispVo.unitPrice;
			totalSellUnitPriceDisp = createTankaDispVo.PriceDsp;

			companySales = salesStaffDailySummaryDto.getCompanySales();
			totalNominatePrice = salesStaffDailySummaryDto.getNominateSales();
			nyukaikinUriage = salesStaffDailySummaryDto.getEntrancePriceSales();
			cancellationFee = salesStaffDailySummaryDto.getCancellationPriceSales();
			totalReceivable = salesStaffDailySummaryDto.getReceivable();
			totalDiscount = salesStaffDailySummaryDto.getDiscountAll();

			nextReserveCount = salesStaffDailySummaryDto.getNextReserveCount();
			completedReserveCount = salesStaffDailySummaryDto.getCompletedReserveCount();
			nextReservePercentDisp = salesStaffDailySummaryDto.getNextReservePercentDisp();
			if (nextReserveCount != null && completedReserveCount != null) {
				existNextReserveItems = true;
			}

			return this;
		}
	}

	public class GoodsGroupItems implements Execute<GoodsGroupItems> {
		private Hmma21CommonDto									hmma21Common;
		public boolean											existGoodsGroupItems	= false;
		public List<SalesReportDataTantouDto.GroupSalesItem>	goodsGroupItems			= new ArrayList<SalesReportDataTantouDto.GroupSalesItem>();

		public GoodsGroupItems(Hmma21CommonDto hmma21Common) {
			this.hmma21Common = hmma21Common;
		}

		protected List<SalesStaffGroupDailySummaryDto> selectSalesStaffGroupDailySummaryList() {
			return salesStaffGroupDailySummaryDao.selectById(
				hmma21Common.companyCd,
				hmma21Common.officeCd,
				hmma21Common.openDateStart,
				hmma21Common.openDateEnd,
				hmma21Common.haUserId);
		}

		@Override
		public GoodsGroupItems execute() {
			List<SalesStaffGroupDailySummaryDto> list = selectSalesStaffGroupDailySummaryList();
			long uriage = 0L;
			long sellGroupChargeTicketsUsed = 0L;
			for (SalesStaffGroupDailySummaryDto m : list) {
				SalesReportDataTantouDto.GroupSalesItem item = new SalesReportDataTantouDto().new GroupSalesItem();
				existGoodsGroupItems = true;
				item.setSellGroupName(m.getSellGroupName());
				item.setSellGroupSales(m.getSellGroupSales());
				item.setSellGroupChargeTicketsUsed(m.getSellGroupChargeTicketsUsed());

				//商品グループ 客数
    			item.setCustomersCount(m.getSellGroupCount());

    			//商品グループ 客単価
    			Long perCustomer = 0L;
    			if (m.getSellGroupCount() != null && m.getSellGroupCount() != 0
    					&& m.getSellGroupSales() != null && m.getSellGroupSales() != 0) {
    				//売上/客数
    				perCustomer = this.calcTanka(m.getSellGroupSales(), Math.abs(m.getSellGroupCount()));
    			}
    			item.setPerCustomer(perCustomer);

				goodsGroupItems.add(item);

				uriage += m.getSellGroupSales();
				sellGroupChargeTicketsUsed += m.getSellGroupChargeTicketsUsed();
			}
			// 商品グループごと売上 取得
			SalesReportDataTantouDto.GroupSalesItem groupSalesItem = new SalesReportDataTantouDto().new GroupSalesItem();
			// 商品グループ名
			groupSalesItem.setSellGroupName("合計");
			// 売上額
			groupSalesItem.setSellGroupSales(uriage);
			// 商品グループチャージチケット利用額
			groupSalesItem.setSellGroupChargeTicketsUsed(sellGroupChargeTicketsUsed);
			goodsGroupItems.add(groupSalesItem);
			return this;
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

	public class GoodsSectionItems implements Execute<GoodsSectionItems> {
		private Hmma21CommonDto									hmma21Common;
		public boolean											existGoodsSectionItems	= false;
		public List<SalesReportDataTantouDto.GroupSectionSalesItem>	goodsSectionItems = new ArrayList<SalesReportDataTantouDto.GroupSectionSalesItem>();

		public GoodsSectionItems(Hmma21CommonDto hmma21Common) {
			this.hmma21Common = hmma21Common;
		}

		protected List<SalesStaffGroupDailySummaryDto> selectSalesStaffGroupDailySummaryList() {
			return salesStaffGroupDailySummaryDao.selectBySection(
				hmma21Common.companyCd,
				hmma21Common.officeCd,
				hmma21Common.openDateStart,
				hmma21Common.openDateEnd,
				hmma21Common.haUserId);
		}

		@Override
		public GoodsSectionItems execute() {
			List<SalesStaffGroupDailySummaryDto> list = selectSalesStaffGroupDailySummaryList();
			for (SalesStaffGroupDailySummaryDto m : list) {
				SalesReportDataTantouDto.GroupSectionSalesItem item =
					new SalesReportDataTantouDto().new GroupSectionSalesItem();
				existGoodsSectionItems = true;
				item.setSectionName(m.getSectionName());
				item.setGoodsSectionSales(m.getSellGroupSales());
				goodsSectionItems.add(item);
			}
			return this;
		}
	}

	public class ApproachItems implements Execute<ApproachItems> {
		private Hmma21CommonDto								hmma21Common;
		public boolean										existApproachItems	= false;
		public List<SalesReportDataTantouDto.ApproachItem>	approachItems		= new ArrayList<SalesReportDataTantouDto.ApproachItem>();

		public ApproachItems(Hmma21CommonDto hmma21Common) {
			this.hmma21Common = hmma21Common;
		}

		protected List<SalesStaffApproachTypeDailySummaryDto> selectSalesStaffApproachTypeDailySummaryList() {
			return salesStaffApproachTypeDailySummaryDao.selectById(
				hmma21Common.companyCd,
				hmma21Common.officeCd,
				hmma21Common.openDateStart,
				hmma21Common.openDateEnd,
				hmma21Common.haUserId);
		}

		@Override
		public ApproachItems execute() {
			List<SalesStaffApproachTypeDailySummaryDto> list = selectSalesStaffApproachTypeDailySummaryList();
			for (SalesStaffApproachTypeDailySummaryDto m : list) {
				existApproachItems = true;
				SalesReportDataTantouDto.ApproachItem item = new SalesReportDataTantouDto().new ApproachItem();
				item.setApproachGoodsName(m.getGoodsName());
				item.setApproachContractCount(m.getContractsCount());
				item.setApproachNocontractCount(m.getNotContractsCount());
				approachItems.add(item);
			}
			return this;
		}

	}

	public class StayTime implements Execute<StayTime> {

		private SalesStaffDailySummaryDto	salesStaffDailySummaryDto;
		public boolean						existStayTimeItems	= false;
		public String						stayTimeTotal;
		public String						stayTimeStandard;
		public String						stayTimeDiff;

		public StayTime(SalesStaffDailySummaryDto salesStaffDailySummaryDto) {
			this.salesStaffDailySummaryDto = salesStaffDailySummaryDto;
		}

		@Override
		public StayTime execute() {

			existStayTimeItems = true;
			this.stayTimeTotal = salesStaffDailySummaryDto.getStayTimeTotal().toString();
			this.stayTimeStandard = salesStaffDailySummaryDto.getStayTimeStandard().toString();
			this.stayTimeDiff = new Long(salesStaffDailySummaryDto.getStayTimeTotal()
					- salesStaffDailySummaryDto.getStayTimeStandard()).toString();

			return this;
		}

	}

	public class Score implements Execute<Score> {

		private SalesStaffDailySummaryDto	salesStaffDailySummaryDto;
		public Float						workPointTotal;

		public Score(SalesStaffDailySummaryDto salesStaffDailySummaryDto) {
			this.salesStaffDailySummaryDto = salesStaffDailySummaryDto;
		}

		@Override
		public Score execute() {
			workPointTotal = salesStaffDailySummaryDto.getWorkPointTotal();
			return this;
		}

	}

	public class TicketItems implements Execute<TicketItems> {
		private Hmma21CommonDto							hmma21Common;
		private TicketUse								ticketUse;
		private long									ticketSalesAll;
		public List<SalesStaffTicketDailySummaryDto>	salesStaffTicketDailySummaryList	= new ArrayList<SalesStaffTicketDailySummaryDto>();

		public TicketItems(Hmma21CommonDto hmma21Common, TicketUse ticketUse) {
			this.hmma21Common = hmma21Common;
			this.ticketUse = ticketUse;
		}

		protected List<SalesStaffTicketDailySummaryDto> selectSalesStaffTicketDailySummaryList() {
			return salesStaffTicketDailySummaryDao.selectById(
				hmma21Common.companyCd,
				hmma21Common.officeCd,
				hmma21Common.openDateStart,
				hmma21Common.openDateEnd,
				hmma21Common.haUserId);
		}

		@Override
		public TicketItems execute() {
			salesStaffTicketDailySummaryList = selectSalesStaffTicketDailySummaryList();
			for (SalesStaffTicketDailySummaryDto m : salesStaffTicketDailySummaryList) {
				ticketSalesAll = ticketSalesAll + m.getSellTicketSales();
			}
			return this;
		}

		public Long totalSalesMaeukeCalc(long l) {
			if (Maeuke.MAEUKE == hmma21Common.maeuke)
				return l - ticketSalesAll + ticketUse.usedTicketPriceAll;
			return l;
		}
	}

	public class TicketUse implements Execute<TicketUse> {

		private Hmma21CommonDto								hmma21Common;

		public long											usedTicketPriceAll;
		public List<SalesStaffTicketUsedDailySummaryDto>	salesStaffTicketUsedDailySummaryList	= new ArrayList<SalesStaffTicketUsedDailySummaryDto>();

		public TicketUse(Hmma21CommonDto hmma21Common) {
			this.hmma21Common = hmma21Common;
		}

		protected List<SalesStaffTicketUsedDailySummaryDto> salesStaffTicketUsedDailySummaryList() {
			return salesStaffTicketUsedDailySummaryDao.selectById(
				hmma21Common.companyCd,
				hmma21Common.officeCd,
				hmma21Common.openDateStart,
				hmma21Common.openDateEnd,
				hmma21Common.haUserId);
		}

		@Override
		public TicketUse execute() {
			salesStaffTicketUsedDailySummaryList = salesStaffTicketUsedDailySummaryList();
			for (SalesStaffTicketUsedDailySummaryDto item : salesStaffTicketUsedDailySummaryList) {
				usedTicketPriceAll += item.getUsedTicketPrice();
			}
			return this;
		}
	}

	/**
	 * 客数集計
	 * @author k.nishikawa
	 *
	 */
	public class Customer implements Execute<Customer> {
		private SalesStaffDailySummaryDto salesStaffDailySummaryDto;

		/**
		 * 総来店客数(客数)
		 */
		public Long pastTotalVisitorCount;
		/**
		 * 売上客数(客数)
		 */
		public Long pastSalesVisitorCount;

		/**
		 * 指名客数(客数)
		 */
		public Long pastNominateCount;
		/**
		 * 指名客数(比率)
		 */
		public Float pastNominateCountRate;
		/**
		 * 指名客数(比率) 表示用
		 */
		public String pastNominateCountRateDsp;

		/**
		 * フリー客数(客数)
		 */
		public Long pastFreeCount;
		/**
		 * フリー客数(比率)
		 */
		public Float pastFreeCountRate;
		/**
		 * フリー客数(比率) 表示用
		 */
		public String pastFreeCountRateDsp;

		/**
		 * 女性客数(客数)
		 */
		public Long pastFemaleCount;
		/**
		 * 女性客数(比率)
		 */
		public Float pastFemaleCountRate;
		/**
		 * 女性客数(比率) 表示用
		 */
		public String pastFemaleCountRateDsp;

		/**
		 * 男性客数(客数)
		 */
		public Long pastMaleCount;
		/**
		 * 男性客数(比率)
		 */
		public Float pastMaleCountRate;
		/**
		 * 男性客数(比率) 表示用
		 */
		public String pastMaleCountRateDsp;

		/**
		 * 不明客数(客数)
		 */
		public Long pastOtherCount;
		/**
		 * 不明客数(比率)
		 */
		public Float pastOtherCountRate;
		/**
		 * 不明客数(比率) 表示用
		 */
		public String pastOtherCountRateDsp;

		public Customer(SalesStaffDailySummaryDto salesStaffDailySummaryDto) {
			this.salesStaffDailySummaryDto = salesStaffDailySummaryDto;
		}

		@Override
		public Customer execute() {

			// 女性客数(客数)
			pastFemaleCount = salesStaffDailySummaryDto.getPastFemaleCount() == null ? 0L : salesStaffDailySummaryDto.getPastFemaleCount();
			// 男性客数(客数)
			pastMaleCount = salesStaffDailySummaryDto.getPastMaleCount() == null ? 0L : salesStaffDailySummaryDto.getPastMaleCount();
			// 不明客数(客数)
			pastOtherCount = salesStaffDailySummaryDto.getPastOtherCount() == null ? 0L : salesStaffDailySummaryDto.getPastOtherCount();

			// 総来店客数
			pastTotalVisitorCount = salesStaffDailySummaryDto.getTotalVisitorCount();
			// 売上客数(客数)
			pastSalesVisitorCount = pastFemaleCount + pastMaleCount + pastOtherCount;
			// 指名客数(客数)
			pastNominateCount = salesStaffDailySummaryDto.getNominateCount();
			// フリー客数(客数)
			pastFreeCount = pastSalesVisitorCount - pastNominateCount;

			// 指名客数(比率) 初期化
			pastNominateCountRate = 0f;
			// フリー客数(比率) 初期化
			pastFreeCountRate = 0f;

			// 女性客数(比率) 初期化
			pastFemaleCountRate = 0f;
			// 男性客数(比率) 初期化
			pastMaleCountRate = 0f;
			// 不明客数(比率) 初期化
			pastOtherCountRate = 0f;

			// 売上客数0判定(0除算回避用フラグ)
			boolean isNotZeroSalesVisitorCount = (null != pastSalesVisitorCount && 0 != pastSalesVisitorCount);

			if (isNotZeroSalesVisitorCount) {
				// 指名客数(比率)
				pastNominateCountRate = (float) pastNominateCount /
						(float) pastSalesVisitorCount * 100;
				// フリー客数(比率)
				pastFreeCountRate = (float) pastFreeCount /
						(float) pastSalesVisitorCount * 100;

				// 女性客数(比率)
				pastFemaleCountRate = (float) pastFemaleCount /
						(float) pastSalesVisitorCount * 100;
				// 男性客数(比率)
				pastMaleCountRate = (float) pastMaleCount /
						(float) pastSalesVisitorCount * 100;
				// 不明客数(比率)
				pastOtherCountRate = (float) pastOtherCount /
						(float) pastSalesVisitorCount * 100;
			}
			// 指名客数(比率) 表示用
			pastNominateCountRateDsp = hmma21CommonLogic.hmma021C1Logic.floatRoundHalfUp(pastNominateCountRate);
			// フリー客数(比率) 表示用
			pastFreeCountRateDsp = hmma21CommonLogic.hmma021C1Logic.floatRoundHalfUp(pastFreeCountRate);

			// 女性客数(比率) 表示用
			pastFemaleCountRateDsp = hmma21CommonLogic.hmma021C1Logic.floatRoundHalfUp(pastFemaleCountRate);
			// 男性客数(比率) 表示用
			pastMaleCountRateDsp = hmma21CommonLogic.hmma021C1Logic.floatRoundHalfUp(pastMaleCountRate);
			// 不明客数(比率) 表示用
			pastOtherCountRateDsp = hmma21CommonLogic.hmma021C1Logic.floatRoundHalfUp(pastOtherCountRate);

			return this;
		}
	}
}
