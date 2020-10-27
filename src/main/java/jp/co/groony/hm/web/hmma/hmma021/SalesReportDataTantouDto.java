/**
 * 担当者ごと報告データ
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 担当者ごと報告データ Dto
 *
 * @author abe
 */
public class SalesReportDataTantouDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 74577816050653322L;

	/**
	 * 商品グループごとの売上クラス
	 */
	public final class GroupSalesItem implements Serializable {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 8065545084529559420L;

		private String	sellGroupName;		// (社販)商品グループ名
		private Long	sellGroupSales;		// 売上額
		private Long	sellGroupTax;		// 内税
		private Float	sellGroupRate;		// 売上比率
		private String	sellGroupRateDsp;	// 売上比率 表示用
		private Long	sellGroupChargeTicketsUsed;	// 商品グループチャージチケット利用額

		/**
		 * 客数
		 */
		private Long customersCount;

		/**
		 * 客単価
		 */
		private Long perCustomer;

		// (社販)商品グループ名
		public void setSellGroupName(String sellGroupName) {
			this.sellGroupName = sellGroupName;
		}
		public String getSellGroupName() {
			return sellGroupName;
		}

		// 売上額
		public void setSellGroupSales(Long sellGroupSales) {
			this.sellGroupSales = sellGroupSales;
		}
		public Long getSellGroupSales() {
			return sellGroupSales;
		}

		// 内税
		public void setSellGroupTax(Long sellGroupTax) {
			this.sellGroupTax = sellGroupTax;
		}
		public Long getSellGroupTax() {
			return sellGroupTax;
		}

		// 売上比率
		public void setSellGroupRate(Float sellGroupRate) {
			this.sellGroupRate = sellGroupRate;
		}
		public Float getSellGroupRate() {
			return sellGroupRate;
		}

		// 売上比率 表示用
		public void setSellGroupRateDsp(String sellGroupRateDsp) {
			this.sellGroupRateDsp = sellGroupRateDsp;
		}
		public String getSellGroupRateDsp() {
			return sellGroupRateDsp;
		}
		/**
		 * @return sellGroupChargeTicketsUsed
		 */
		public Long getSellGroupChargeTicketsUsed() {
			return sellGroupChargeTicketsUsed;
		}
		/**
		 * @param sellGroupChargeTicketsUsed セットする sellGroupChargeTicketsUsed
		 */
		public void setSellGroupChargeTicketsUsed(Long sellGroupChargeTicketsUsed) {
			this.sellGroupChargeTicketsUsed = sellGroupChargeTicketsUsed;
		}
		/**
		 * @return customersCount
		 */
		public Long getCustomersCount() {
			return customersCount;
		}
		/**
		 * @param customersCount セットする customersCount
		 */
		public void setCustomersCount(Long customersCount) {
			this.customersCount = customersCount;
		}
		/**
		 * @return perCustomer
		 */
		public Long getPerCustomer() {
			return perCustomer;
		}
		/**
		 * @param perCustomer セットする perCustomer
		 */
		public void setPerCustomer(Long perCustomer) {
			this.perCustomer = perCustomer;
		}

	}

	/**
	 * アプローチ管理クラス
	 */
	public final class ApproachItem implements Serializable {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = -6940692723986687091L;

		private String approachGoodsName;		// 商品名

		private Long approachContractCount;		// 成約件数
		private Long approachNocontractCount;	// 未成約件数
		private Long approachTotalCount;		// アプローチ件数


		// 商品名
		public void setApproachGoodsName(String approachGoodsName) {
			this.approachGoodsName = approachGoodsName;
		}
		public String getApproachGoodsName() {
			return approachGoodsName;
		}

		// 成約件数
		public void setApproachContractCount(Long approachContractCount) {
			this.approachContractCount = approachContractCount;
		}
		public Long getApproachContractCount() {
			return approachContractCount;
		}

		// 未成約件数
		public void setApproachNocontractCount(Long approachNocontractCount) {
			this.approachNocontractCount = approachNocontractCount;
		}
		public Long getApproachNocontractCount() {
			return approachNocontractCount;
		}

		// アプローチ件数
		public void setApproachTotalCount(Long approachTotalCount) {
			this.approachTotalCount = approachTotalCount;
		}
		public Long getApproachTotalCount() {
			return approachTotalCount;
		}

	}

	/**
	 * ヘルプ売上管理クラス
	 */
	public final class HelpItem implements Serializable {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = -7580500902310309632L;

		private String helpDate;		// ヘルプ日
		private String helpOfficeName;	// オフィス名
		private Long helpSubTotal;		// 売上


		// ヘルプ日
		public void setHelpDate(String helpDate) {
			this.helpDate = helpDate;
		}
		public String getHelpDate() {
			return helpDate;
		}

		// オフィス名
		public void setHelpOfficeName(String helpOfficeName) {
			this.helpOfficeName = helpOfficeName;
		}
		public String getHelpOfficeName() {
			return helpOfficeName;
		}

		// ヘルプ売上
		public void setHelpSubTotal(Long helpSubTotal) {
			this.helpSubTotal = helpSubTotal;
		}
		public Long getHelpSubTotal() {
			return helpSubTotal;
		}

	}

	// ----- 売上データ -----
	private Long totalSales;				// 総売上
	private Long totalCount;				// 総客数
	private Float totalCustomerUnitPrice;	// 客単価
	private Long totalDiscount;				// 総割引
	private Long totalReceivable;			// 売掛金残

	// ----- チケット利用 -----
	private Long ticketSaleUsed;			// 総チケット利用額
	private Long ticketHeadCount;			// 総チケット利用客数
	private Float ticketUsedUnitPrice;		// 総チケット利用客単価

	// ----- 店頭販売 -----
	private Long totalSell;					// 総店販売上
	private Long totalSellCount;			// 店販客数
	private Float totalSellUnitPrice;		// 店販客単価

	/**
	 * 社販売上
	 */
	private Long companySales;

	// ----- 技術売上 -----
	private Long totalTech;					// 総技術売上
	private Long totalTechCount;			// 技術客数
	private Float totalTechUnitPrice;		// 技術客単価

	// ----- 指名技術売上 -----
	private Long totalNominate;				// 総指名技術売上
	private Long totalNominatePrice;		// 指名料金売上
	private Long totalNominateCount;		// 指名技術客数
	private Float totalNominateUnitPrice;	// 指名技術客単価

	/**
	 * 入会金
	 */
	private Long nyukaikinUriage;

	/**
	 * 解約料
	 */
	private Long cancellationFee;

	// ----- フリー売上 -----
	private Long totalFree;					// 総フリー売上
	private Long totalFreeCount;			// フリー客数
	private Float totalFreeUnitPrice;		// フリー客単価

	// ----- チケット売上 -----
	private Long totalTicket;					// 総チケット売上
	private Long totalTicketCount;				// チケット客数
	private Float totalTicketUnitPrice;		// チケット客単価

	// ----- 部門別内訳 -----
	// 部門ごとの売上、内税、売上比率
	private List<GroupSectionSalesItem>	goodsSectionItems;

	// ----- 商品グループ別内訳 -----
	// 商品グループごとの売上、内税、売上比率
	private List<GroupSalesItem>	goodsGroupItems;

	// ----- 社販 商品グループ別内訳 -----
	// 商品グループごとの売上、内税、売上比率
	private List<GroupSalesItem>	companyGoodsGroupList;

	// ----- 次回予約データ -----
	/**
	 * 次回予約受付数画面表示用
	 * @author css m.fujiwara
	 * @since 2014.05.28
	 */
	private Integer nextReserveCount;
	/**
	 * 総主担当顧客数
	 * @author css m.fujiwara
	 * @since 2014.05.28
	 */
	private BigDecimal nextReservePercent;
	/**
	 * 総主担当顧客数画面表示用
	 * @author css m.fujiwara
	 * @since 2014.05.28
	 */
	private String nextReservePercentDisp;

	// ----- 再来店率データ -----
	// 3ヶ月
	private BigDecimal visitFirst3Month;		// 新規
	private BigDecimal visitSecond3Month;		// 2回目
	private BigDecimal visitThird3Month;		// 3回目
	private BigDecimal visitFourth3Month;		// 4回目以降

	private String visitFirst3MonthDisp;		// 新規
	private String visitSecond3MonthDisp;		// 2回目
	private String visitThird3MonthDisp;		// 3回目
	private String visitFourth3MonthDisp;		// 4回目以降

	// 6ヶ月
	private BigDecimal visitFirst6Month;		// 新規
	private BigDecimal visitSecond6Month;		// 2回目
	private BigDecimal visitThird6Month;		// 3回目
	private BigDecimal visitFourth6Month;		// 4回目以降

	private String visitFirst6MonthDisp;		// 新規
	private String visitSecond6MonthDisp;		// 2回目
	private String visitThird6MonthDisp;		// 3回目
	private String visitFourth6MonthDisp;		// 4回目以降

	// ----- アプローチ商品 -----
	// アプローチ商品ごとの成約件数、未成約件数、アプローチ件数
	private List<ApproachItem>	approachItems;

	// ----- 滞在時間合計 -----
	// お客様滞在時間合計
	private String stayTimeTotal;
	// 施術目安時間合計
	private String stayTimeStandard;
	// 滞在時間合計－施術目安時間合計
	private String stayTimeDiff;

	// ----- 工程 -----
	//工程のスコア(月)
	private Float monthlyWorkPoint;

	//工程のスコア(日)
	private Float dailyWorkPoint;

	// ----- ヘルプ売上 -----
	//ヘルプ表示判定
	private boolean	isHelpDisp;

	//ヘルプ売上
	private List<HelpItem>	helpList;

	//ヘルプ売上合計
	private Long helpTotal;

	// ----- 売上データ -----
	// 総売上
	public void setTotalSales(Long totalSales) {
		this.totalSales = totalSales;
	}
	public Long getTotalSales() {
		return totalSales;
	}

	// 総客数
	public void setTotalCount(Long totalCount) {
		this.totalCount = totalCount;
	}
	public Long getTotalCount() {
		return totalCount;
	}

	// 客単価
	public void setTotalCustomerUnitPrice(Float totalCustomerUnitPrice) {
		this.totalCustomerUnitPrice = totalCustomerUnitPrice;
	}
	public Float getTotalCustomerUnitPrice() {
		return totalCustomerUnitPrice;
	}

	// 総割引
	public void setTotalDiscount(Long totalDiscount) {
		this.totalDiscount = totalDiscount;
	}
	public Long getTotalDiscount() {
		return totalDiscount;
	}

	// 売掛金残
	public void setTotalReceivable(Long totalReceivable) {
		this.totalReceivable = totalReceivable;
	}
	public Long getTotalReceivable() {
		return totalReceivable;
	}


	// ----- チケット利用 -----
	// 総チケット利用額
	public void setTicketSaleUsed(Long ticketSaleUsed) {
		this.ticketSaleUsed = ticketSaleUsed;
	}
	public Long getTicketSaleUsed() {
		return ticketSaleUsed;
	}

	// 総チケット利用客数
	public void setTicketHeadCount(Long ticketHeadCount) {
		this.ticketHeadCount = ticketHeadCount;
	}
	public Long getTicketHeadCount() {
		return ticketHeadCount;
	}

	// 総チケット利用客単価
	public void setTicketUsedUnitPrice(Float ticketUsedUnitPrice) {
		this.ticketUsedUnitPrice = ticketUsedUnitPrice;
	}
	public Float getTicketUsedUnitPrice() {
		return ticketUsedUnitPrice;
	}

	// ----- 店頭販売 -----
	// 総店販売上
	public void setTotalSell(Long totalSell) {
		this.totalSell = totalSell;
	}
	public Long getTotalSell() {
		return totalSell;
	}

	// 店販客数
	public void setTotalSellCount(Long totalSellCount) {
		this.totalSellCount = totalSellCount;
	}
	public Long getTotalSellCount() {
		return totalSellCount;
	}

	// 店販客単価
	public void setTotalSellUnitPrice(Float totalSellUnitPrice) {
		this.totalSellUnitPrice = totalSellUnitPrice;
	}
	public Float getTotalSellUnitPrice() {
		return totalSellUnitPrice;
	}

	// ----- 技術売上 -----
	// 総技術売上
	public void setTotalTech(Long totalTech) {
		this.totalTech = totalTech;
	}
	public Long getTotalTech() {
		return totalTech;
	}

	// 技術客数
	public void setTotalTechCount(Long totalTechCount) {
		this.totalTechCount = totalTechCount;
	}
	public Long getTotalTechCount() {
		return totalTechCount;
	}

	// 技術客単価
	public void setTotalTechUnitPrice(Float totalTechUnitPrice) {
		this.totalTechUnitPrice = totalTechUnitPrice;
	}
	public Float getTotalTechUnitPrice() {
		return totalTechUnitPrice;
	}

	// ----- 指名技術売上 -----
	// 総指名技術売上
	public void setTotalNominate(Long totalNominate) {
		this.totalNominate = totalNominate;
	}
	public Long getTotalNominate() {
		return totalNominate;
	}

	// 指名料金売上
	public void setTotalNominatePrice(Long totalNominatePrice) {
		this.totalNominatePrice = totalNominatePrice;
	}
	public Long getTotalNominatePrice() {
		return totalNominatePrice;
	}

	// 指名技術客数
	public void setTotalNominateCount(Long totalNominateCount) {
		this.totalNominateCount = totalNominateCount;
	}
	public Long getTotalNominateCount() {
		return totalNominateCount;
	}

	// 指名技術客単価
	public void setTotalNominateUnitPrice(Float totalNominateUnitPrice) {
		this.totalNominateUnitPrice = totalNominateUnitPrice;
	}
	public Float getTotalNominateUnitPrice() {
		return totalNominateUnitPrice;
	}

	// ----- フリー売上 -----
	// 総フリー売上
	public void setTotalFree(Long totalFree) {
		this.totalFree = totalFree;
	}
	public Long getTotalFree() {
		return totalFree;
	}

	// フリー客数
	public void setTotalFreeCount(Long totalFreeCount) {
		this.totalFreeCount = totalFreeCount;
	}
	public Long getTotalFreeCount() {
		return totalFreeCount;
	}

	// フリー客単価
	public void setTotalFreeUnitPrice(Float totalFreeUnitPrice) {
		this.totalFreeUnitPrice = totalFreeUnitPrice;
	}
	public Float getTotalFreeUnitPrice() {
		return totalFreeUnitPrice;
	}

	// ----- チケット売上 -----
	// 総チケット売上
	public void setTotalTicket(Long totalTicket) {
		this.totalTicket = totalTicket;
	}
	public Long getTotalTicket() {
		return totalTicket;
	}

	// チケット客数
	public void setTotalTicketCount(Long totalTicketCount) {
		this.totalTicketCount = totalTicketCount;
	}
	public Long getTotalTicketCount() {
		return totalTicketCount;
	}

	// チケット客単価
	public void setTotalTicketUnitPrice(Float totalTicketUnitPrice) {
		this.totalTicketUnitPrice = totalTicketUnitPrice;
	}
	public Float getTotalTicketUnitPrice() {
		return totalTicketUnitPrice;
	}

	// ----- 商品グループ別内訳 -----
	// 商品グループごとの売上
	public void setGoodsGroupItems(List<GroupSalesItem> goodsGroupList) {
		this.goodsGroupItems = goodsGroupList;
	}
	public List<GroupSalesItem> getGoodsGroupItems() {
		return goodsGroupItems;
	}

	// ----- 社販 商品グループ別内訳 -----
	// 商品グループごとの売上、内税、売上比率
	public void setCompanyGoodsGroupList(List<GroupSalesItem> companyGoodsGroupList) {
		this.companyGoodsGroupList = companyGoodsGroupList;
	}
	public List<GroupSalesItem> getCompanyGoodsGroupList() {
		return companyGoodsGroupList;
	}

	// ----- 次回予約データ -----
	/**
	 * 次回予約受付数
	 * @param Integer
	 * @auth css m.fujiwara
	 * @since 2014.05.28
	 */
	public void setNextReserveCount(Integer nextReserveCount) {
		this.nextReserveCount = nextReserveCount;
	}
	/**
	 * 次回予約受付数 画面表示用
	 * @retuen Integer
	 * @auth css m.fujiwara
	 * @since 2014.05.28
	 */
	public Integer getNextReserveCount() {
		return nextReserveCount;
	}
	/**
	 * 総主担当顧客数 画面表示用
	 * @param BigDecimal
	 * @auth css m.fujiwara
	 * @since 2014.05.28
	 */
	public void setNextReservePercent(BigDecimal nextReservePercent) {
		this.nextReservePercent = nextReservePercent;
	}
	/**
	 * 総主担当顧客数
	 * @retuen BigDecimal
	 * @auth css m.fujiwara
	 * @since 2014.05.28
	 */
	public BigDecimal getNextReservePercent() {
		return nextReservePercent;
	}
	/**
	 * 総主担当顧客数 画面表示用
	 * @param String
	 * @auth css m.fujiwara
	 * @since 2014.05.28
	 */
	public void setNextReservePercentDisp(String nextReservePercentDisp) {
		this.nextReservePercentDisp = nextReservePercentDisp;
	}
	/**
	 * 総主担当顧客数 画面表示用
	 * @retuen String
	 * @auth css m.fujiwara
	 * @since 2014.05.28
	 */
	public String getNextReservePercentDisp() {
		return nextReservePercentDisp;
	}

	// ----- 再来店率データ -----
	// 3ヶ月
	// 新規
	public void setVisitFirst3Month(BigDecimal visitFirst3Month) {
		this.visitFirst3Month = visitFirst3Month;
	}
	public BigDecimal getVisitFirst3Month() {
		return visitFirst3Month;
	}

	// 2回目
	public void setVisitSecond3Month(BigDecimal visitSecond3Month) {
		this.visitSecond3Month = visitSecond3Month;
	}
	public BigDecimal getVisitSecond3Month() {
		return visitSecond3Month;
	}

	// 3回目
	public void setVisitThird3Month(BigDecimal visitThird3Month) {
		this.visitThird3Month = visitThird3Month;
	}
	public BigDecimal getVisitThird3Month() {
		return visitThird3Month;
	}

	// 4回目以降
	public void setVisitFourth3Month(BigDecimal visitFourth3Month) {
		this.visitFourth3Month = visitFourth3Month;
	}
	public BigDecimal getVisitFourth3Month() {
		return visitFourth3Month;
	}

	// 6ヶ月
	// 新規
	public void setVisitFirst6Month(BigDecimal visitFirst6Month) {
		this.visitFirst6Month = visitFirst6Month;
	}
	public BigDecimal getVisitFirst6Month() {
		return visitFirst6Month;
	}

	// 2回目
	public void setVisitSecond6Month(BigDecimal visitSecond6Month) {
		this.visitSecond6Month = visitSecond6Month;
	}
	public BigDecimal getVisitSecond6Month() {
		return visitSecond6Month;
	}

	// 3回目
	public void setVisitThird6Month(BigDecimal visitThird6Month) {
		this.visitThird6Month = visitThird6Month;
	}
	public BigDecimal getVisitThird6Month() {
		return visitThird6Month;
	}

	// 4回目以降
	public void setVisitFourth6Month(BigDecimal visitFourth6Month) {
		this.visitFourth6Month = visitFourth6Month;
	}
	public BigDecimal getVisitFourth6Month() {
		return visitFourth6Month;
	}

	// 表示用
	// 3ヶ月
	// 新規
	public void setVisitFirst3MonthDisp(String visitFirst3MonthDisp) {
		this.visitFirst3MonthDisp = visitFirst3MonthDisp;
	}
	public String getVisitFirst3MonthDisp() {
		return visitFirst3MonthDisp;
	}

	// 2回目
	public void setVisitSecond3MonthDisp(String visitSecond3MonthDisp) {
		this.visitSecond3MonthDisp = visitSecond3MonthDisp;
	}
	public String getVisitSecond3MonthDisp() {
		return visitSecond3MonthDisp;
	}

	// 3回目
	public void setVisitThird3MonthDisp(String visitThird3MonthDisp) {
		this.visitThird3MonthDisp = visitThird3MonthDisp;
	}
	public String getVisitThird3MonthDisp() {
		return visitThird3MonthDisp;
	}

	// 4回目以降
	public void setVisitFourth3MonthDisp(String visitFourth3MonthDisp) {
		this.visitFourth3MonthDisp = visitFourth3MonthDisp;
	}
	public String getVisitFourth3MonthDisp() {
		return visitFourth3MonthDisp;
	}

	// 6ヶ月
	// 新規
	public void setVisitFirst6MonthDisp(String visitFirst6MonthDisp) {
		this.visitFirst6MonthDisp = visitFirst6MonthDisp;
	}
	public String getVisitFirst6MonthDisp() {
		return visitFirst6MonthDisp;
	}

	// 2回目
	public void setVisitSecond6MonthDisp(String visitSecond6MonthDisp) {
		this.visitSecond6MonthDisp = visitSecond6MonthDisp;
	}
	public String getVisitSecond6MonthDisp() {
		return visitSecond6MonthDisp;
	}

	// 3回目
	public void setVisitThird6MonthDisp(String visitThird6MonthDisp) {
		this.visitThird6MonthDisp = visitThird6MonthDisp;
	}
	public String getVisitThird6MonthDisp() {
		return visitThird6MonthDisp;
	}

	// 4回目以降
	public void setVisitFourth6MonthDisp(String visitFourth6MonthDisp) {
		this.visitFourth6MonthDisp = visitFourth6MonthDisp;
	}
	public String getVisitFourth6MonthDisp() {
		return visitFourth6MonthDisp;
	}

	// ----- アプローチ商品 -----
	// アプローチ商品ごとの成約件数、未成約件数、アプローチ件数
	public void setApproachItems(List<ApproachItem> approachList) {
		this.approachItems = approachList;
	}
	public List<ApproachItem> getApproachItems() {
		return approachItems;
	}
	/**
	 * @param stayTimeTotal セットする stayTimeTotal
	 */
	public void setStayTimeTotal(String stayTimeTotal) {
		this.stayTimeTotal = stayTimeTotal;
	}
	/**
	 * @return stayTimeTotal
	 */
	public String getStayTimeTotal() {
		return stayTimeTotal;
	}
	/**
	 * @param stayTimeStandard セットする stayTimeStandard
	 */
	public void setStayTimeStandard(String stayTimeStandard) {
		this.stayTimeStandard = stayTimeStandard;
	}
	/**
	 * @return stayTimeStandard
	 */
	public String getStayTimeStandard() {
		return stayTimeStandard;
	}
	/**
	 * @param stayTimeDiff セットする stayTimeDiff
	 */
	public void setStayTimeDiff(String stayTimeDiff) {
		this.stayTimeDiff = stayTimeDiff;
	}
	/**
	 * @return stayTimeDiff
	 */
	public String getStayTimeDiff() {
		return stayTimeDiff;
	}

	/**
	 * @param monthlyWorkPoint セットする monthlyWorkPoint
	 */
	public void setMonthlyWorkPoint(Float monthlyWorkPoint) {
		this.monthlyWorkPoint = monthlyWorkPoint;
	}

	/**
	 * @return monthlyWorkPoint
	 */
	public Float getMonthlyWorkPoint() {
		return monthlyWorkPoint;
	}
	/**
	 * @param dailyWorkPoint セットする dailyWorkPoint
	 */
	public void setDailyWorkPoint(Float dailyWorkPoint) {
		this.dailyWorkPoint = dailyWorkPoint;
	}
	/**
	 * @return dailyWorkPoint
	 */
	public Float getDailyWorkPoint() {
		return dailyWorkPoint;
	}
	// ----- ヘルプ売上 -----
	/**
	 * @param isHelpDisp セットする isHelpDisp
	 */
	public void setIsHelpDisp(boolean isHelpDisp) {
		this.isHelpDisp = isHelpDisp;
	}
	/**
	 * @return isHelpDisp
	 */
	public boolean getIsHelpDisp() {
		return isHelpDisp;
	}
	/**
	 * @param helpList セットする helpList
	 */
	public void setHelpList(List<HelpItem> helpList) {
		this.helpList = helpList;
	}
	/**
	 * @return helpList
	 */
	public List<HelpItem> getHelpList() {
		return helpList;
	}
	/**
	 * @param helpTotal セットする helpTotal
	 */
	public void setHelpTotal(Long helpTotal) {
		this.helpTotal = helpTotal;
	}
	/**
	 * @return helpTotal
	 */
	public Long getHelpTotal() {
		return helpTotal;
	}

	/**
	 * @return nyukaikinUriage
	 */
	public Long getNyukaikinUriage() {
		return nyukaikinUriage;
	}
	/**
	 * @param nyukaikinUriage セットする nyukaikinUriage
	 */
	public void setNyukaikinUriage(Long nyukaikinUriage) {
		this.nyukaikinUriage = nyukaikinUriage;
	}
	/**
	 * @return cancellationFee
	 */
	public Long getCancellationFee() {
		return cancellationFee;
	}
	/**
	 * @param cancellationFee セットする cancellationFee
	 */
	public void setCancellationFee(Long cancellationFee) {
		this.cancellationFee = cancellationFee;
	}
	/**
	 * @return companySales
	 */
	public Long getCompanySales() {
		return companySales;
	}
	/**
	 * @param companySales セットする companySales
	 */
	public void setCompanySales(Long companySales) {
		this.companySales = companySales;
	}

	/**
	 * 部門ごとの売上クラス
	 */
	public final class GroupSectionSalesItem implements Serializable {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 7842721368618021355L;

		private String	sectionName;		// 部門名
		private Long	goodsSectionSales;		// 売上額
		private Long	goodsSectionTax;		// 内税
		private Float	goodsSectionRate;		// 売上比率
		private String	goodsSectionRateDsp;	// 売上比率 表示用
		/**
		 * @return sectionName
		 */
		public String getSectionName() {
			return sectionName;
		}
		/**
		 * @param sectionName セットする sectionName
		 */
		public void setSectionName(String sectionName) {
			this.sectionName = sectionName;
		}
		/**
		 * @return goodsSectionSales
		 */
		public Long getGoodsSectionSales() {
			return goodsSectionSales;
		}
		/**
		 * @param goodsSectionSales セットする goodsSectionSales
		 */
		public void setGoodsSectionSales(Long goodsSectionSales) {
			this.goodsSectionSales = goodsSectionSales;
		}
		/**
		 * @return goodsSectionTax
		 */
		public Long getGoodsSectionTax() {
			return goodsSectionTax;
		}
		/**
		 * @param goodsSectionTax セットする goodsSectionTax
		 */
		public void setGoodsSectionTax(Long goodsSectionTax) {
			this.goodsSectionTax = goodsSectionTax;
		}
		/**
		 * @return goodsSectionRate
		 */
		public Float getGoodsSectionRate() {
			return goodsSectionRate;
		}
		/**
		 * @param goodsSectionRate セットする goodsSectionRate
		 */
		public void setGoodsSectionRate(Float goodsSectionRate) {
			this.goodsSectionRate = goodsSectionRate;
		}
		/**
		 * @return goodsSectionRateDsp
		 */
		public String getGoodsSectionRateDsp() {
			return goodsSectionRateDsp;
		}
		/**
		 * @param goodsSectionRateDsp セットする goodsSectionRateDsp
		 */
		public void setGoodsSectionRateDsp(String goodsSectionRateDsp) {
			this.goodsSectionRateDsp = goodsSectionRateDsp;
		}

	}

	/**
	 * @return goodsSectionItems
	 */
	public List<GroupSectionSalesItem> getGoodsSectionItems() {
		return goodsSectionItems;
	}
	/**
	 * @param goodsSectionItems セットする goodsSectionItems
	 */
	public void setGoodsSectionItems(List<GroupSectionSalesItem> goodsSectionItems) {
		this.goodsSectionItems = goodsSectionItems;
	}

	/**
	 * 総来店客数(客数)
	 */
	private Long pastTotalVisitorCount;
	/**
	 * 売上客数(客数)
	 */
	private Long pastSalesVisitorCount;
	/**
	 * 指名客数(客数)
	 */
	private Long pastNominateCount;
	/**
	 * 指名客数(比率)
	 */
	private Float pastNominateCountRate;
	/**
	 * 指名客数(比率) 表示用
	 */
	private String pastNominateCountRateDsp;

	/**
	 * フリー客数(客数)
	 */
	private Long pastFreeCount;
	/**
	 * フリー客数(比率)
	 */
	private Float pastFreeCountRate;
	/**
	 * フリー客数(比率) 表示用
	 */
	private String pastFreeCountRateDsp;

	/**
	 * 女性客数(客数)
	 */
	private Long pastFemaleCount;
	/**
	 * 女性客数(比率)
	 */
	private Float pastFemaleCountRate;
	/**
	 * 女性客数(比率) 表示用
	 */
	private String pastFemaleCountRateDsp;

	/**
	 * 男性客数(客数)
	 */
	private Long pastMaleCount;
	/**
	 * 男性客数(比率)
	 */
	private Float pastMaleCountRate;
	/**
	 * 男性客数(比率) 表示用
	 */
	private String pastMaleCountRateDsp;

	/**
	 * 不明客数(客数)
	 */
	private Long pastOtherCount;
	/**
	 * 不明客数(比率)
	 */
	private Float pastOtherCountRate;
	/**
	 * 不明客数(比率) 表示用
	 */
	private String pastOtherCountRateDsp;

	public Long getPastTotalVisitorCount() {
		return pastTotalVisitorCount;
	}
	public void setPastTotalVisitorCount(Long pastTotalVisitorCount) {
		this.pastTotalVisitorCount = pastTotalVisitorCount;
	}
	public Long getPastSalesVisitorCount() {
		return pastSalesVisitorCount;
	}
	public void setPastSalesVisitorCount(Long pastSalesVisitorCount) {
		this.pastSalesVisitorCount = pastSalesVisitorCount;
	}
	public Long getPastNominateCount() {
		return pastNominateCount;
	}
	public void setPastNominateCount(Long pastNominateCount) {
		this.pastNominateCount = pastNominateCount;
	}
	public Float getPastNominateCountRate() {
		return pastNominateCountRate;
	}
	public void setPastNominateCountRate(Float pastNominateCountRate) {
		this.pastNominateCountRate = pastNominateCountRate;
	}
	public String getPastNominateCountRateDsp() {
		return pastNominateCountRateDsp;
	}
	public void setPastNominateCountRateDsp(String pastNominateCountRateDsp) {
		this.pastNominateCountRateDsp = pastNominateCountRateDsp;
	}
	public Long getPastFreeCount() {
		return pastFreeCount;
	}
	public void setPastFreeCount(Long pastFreeCount) {
		this.pastFreeCount = pastFreeCount;
	}
	public Float getPastFreeCountRate() {
		return pastFreeCountRate;
	}
	public void setPastFreeCountRate(Float pastFreeCountRate) {
		this.pastFreeCountRate = pastFreeCountRate;
	}
	public String getPastFreeCountRateDsp() {
		return pastFreeCountRateDsp;
	}
	public void setPastFreeCountRateDsp(String pastFreeCountRateDsp) {
		this.pastFreeCountRateDsp = pastFreeCountRateDsp;
	}
	public Long getPastFemaleCount() {
		return pastFemaleCount;
	}
	public void setPastFemaleCount(Long pastFemaleCount) {
		this.pastFemaleCount = pastFemaleCount;
	}
	public Float getPastFemaleCountRate() {
		return pastFemaleCountRate;
	}
	public void setPastFemaleCountRate(Float pastFemaleCountRate) {
		this.pastFemaleCountRate = pastFemaleCountRate;
	}
	public String getPastFemaleCountRateDsp() {
		return pastFemaleCountRateDsp;
	}
	public void setPastFemaleCountRateDsp(String pastFemaleCountRateDsp) {
		this.pastFemaleCountRateDsp = pastFemaleCountRateDsp;
	}
	public Long getPastMaleCount() {
		return pastMaleCount;
	}
	public void setPastMaleCount(Long pastMaleCount) {
		this.pastMaleCount = pastMaleCount;
	}
	public Float getPastMaleCountRate() {
		return pastMaleCountRate;
	}
	public void setPastMaleCountRate(Float pastMaleCountRate) {
		this.pastMaleCountRate = pastMaleCountRate;
	}
	public String getPastMaleCountRateDsp() {
		return pastMaleCountRateDsp;
	}
	public void setPastMaleCountRateDsp(String pastMaleCountRateDsp) {
		this.pastMaleCountRateDsp = pastMaleCountRateDsp;
	}
	public Long getPastOtherCount() {
		return pastOtherCount;
	}
	public void setPastOtherCount(Long pastOtherCount) {
		this.pastOtherCount = pastOtherCount;
	}
	public Float getPastOtherCountRate() {
		return pastOtherCountRate;
	}
	public void setPastOtherCountRate(Float pastOtherCountRate) {
		this.pastOtherCountRate = pastOtherCountRate;
	}
	public String getPastOtherCountRateDsp() {
		return pastOtherCountRateDsp;
	}
	public void setPastOtherCountRateDsp(String pastOtherCountRateDsp) {
		this.pastOtherCountRateDsp = pastOtherCountRateDsp;
	}


}

