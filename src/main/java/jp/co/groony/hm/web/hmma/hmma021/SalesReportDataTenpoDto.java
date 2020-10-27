/**
 * 店舗ごと営業日報データ
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;
import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.web.hmma.hmma021.Hmma21CommonLogic.Maeuke;

/**
 * 店舗ごと営業日報データ Dto
 *
 * @author abe
 */
public class SalesReportDataTenpoDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7824374004993208461L;

	/**
	 * 税金グループごとの売上クラス
	 */
	public final class TaxGroupItem implements Serializable {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = -8078509875853090419L;
		private String	taxRate;			// 税率
		private Long	taxRateSales;		// 税率グループ売上額

		// 税率
		public void setTaxRate(String taxRate) {
			this.taxRate = taxRate;
		}
		public String getTaxRate() {
			return taxRate;
		}

		// 税率グループ売上額
		public void setTaxRateSales(Long taxRateSales) {
			this.taxRateSales = taxRateSales;
		}
		public Long getTaxRateSales() {
			return taxRateSales;
		}

	}

	/**
	 * 商品グループごとの売上クラス
	 */
	public final class GroupSalesItem implements Serializable {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = -8721273988176626869L;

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

		// 商品グループチャージチケット利用額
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
	 * チケットごとの売上クラス
	 */
	public final class TicketSellItem implements Serializable {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = -5536104407161373060L;

		private String	sellTicketName;		// チケット名
		private Long	sellTicketSales;	// 売上額
		private Long	sellTicketTax;		// 内税
		private Float	sellTicketRate;		// 売上比率
		private String	sellTicketRateDsp;	// 売上比率	表示用
		private Long	sellTicketSalesTotal;	// 売上額 合計
		private Long	sellTicketTaxTotal;		// 内税 合計
		private Float	sellTicketRateTotal;		// 売上比率
		private String	sellTicketRateDspTotal;	// 売上比率	表示用 合計

		// チケット名
		public void setSellTicketName(String sellTicketName) {
			this.sellTicketName = sellTicketName;
		}
		public String getSellTicketName() {
			return sellTicketName;
		}

		// 売上額
		public void setSellTicketSales(Long sellTicketSales) {
			this.sellTicketSales = sellTicketSales;
		}
		public Long getSellTicketSales() {
			return sellTicketSales;
		}

		// 内税
		public void setSellTicketTax(Long sellTicketTax) {
			this.sellTicketTax = sellTicketTax;
		}
		public Long getSellTicketTax() {
			return sellTicketTax;
		}

		// 売上比率
		public void setSellTicketRate(Float sellTicketRate) {
			this.sellTicketRate = sellTicketRate;
		}
		public Float getSellTicketRate() {
			return sellTicketRate;
		}

		// 売上比率 表示用
		public void setSellTicketRateDsp(String sellTicketRateDsp) {
			this.sellTicketRateDsp = sellTicketRateDsp;
		}
		public String getSellTicketRateDsp() {
			return sellTicketRateDsp;
		}
		// 売上額合計
		public void setSellTicketSalesTotal(Long sellTicketSalesTotal) {
			this.sellTicketSalesTotal = sellTicketSalesTotal;
		}
		public Long getSellTicketSalesTotal() {
			return sellTicketSalesTotal;
		}
		// 内税合計
		public void setSellTicketTaxTotal(Long sellTicketTaxTotal) {
			this.sellTicketTaxTotal = sellTicketTaxTotal;
		}
		public Long getSellTicketTaxTotal() {
			return sellTicketTaxTotal;
		}
		// 売上比率合計
		public void setSellTicketRateTotal(Float sellTicketRateTotal) {
			this.sellTicketRateTotal = sellTicketRateTotal;
		}
		public Float getSellTicketRateTotal() {
			return sellTicketRateTotal;
		}
		// 売上比率合計 表示用
		public void setSellTicketRateDspTotal(String sellTicketRateDspTotal) {
			this.sellTicketRateDspTotal = sellTicketRateDspTotal;
		}
		public String getSellTicketRateDspTotal() {
			return sellTicketRateDspTotal;
		}

	}

	/**
	 * チケットごとの利用管理クラス
	 */
	public final class TicketUsedItem implements Serializable {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = -1098178758600377026L;

		private String	usedTicketName;			// チケット名
		private Long	usedTicketCount;		// 利用件数
		private Long	usedTicketPrice;		// 利用額
		private Long	usedTicketReceivable;	// 残高
		private Long	usedTicketCountTotal;		// 利用件数合計
		private Long	usedTicketPriceTotal;		// 利用額合計
		private Long	usedTicketReceivableTotal;	// 残高合計金額

		// チケット名
		public void setUsedTicketName(String usedTicketName) {
			this.usedTicketName = usedTicketName;
		}
		public String getUsedTicketName() {
			return usedTicketName;
		}

		// 利用件数
		public void setUsedTicketCount(Long usedTicketCount) {
			this.usedTicketCount = usedTicketCount;
		}
		public Long getUsedTicketCount() {
			return usedTicketCount;
		}

		// 利用額
		public void setUsedTicketPrice(Long usedTicketPrice) {
			this.usedTicketPrice = usedTicketPrice;
		}
		public Long getUsedTicketPrice() {
			return usedTicketPrice;
		}

		// 残高
		public void setUsedTicketReceivable(Long usedTicketReceivable) {
			this.usedTicketReceivable = usedTicketReceivable;
		}
		public Long getUsedTicketReceivable() {
			return usedTicketReceivable;
		}

		// 利用件数合計
		public void setUsedTicketCountTotal(Long usedTicketCountTotal) {
			this.usedTicketCountTotal = usedTicketCountTotal;
		}
		public Long getUsedTicketCountTotal() {
			return usedTicketCountTotal;
		}

		// 利用額合計
		public void setUsedTicketPriceTotal(Long usedTicketPriceTotal) {
			this.usedTicketPriceTotal = usedTicketPriceTotal;
		}
		public Long getUsedTicketPriceTotal() {
			return usedTicketPriceTotal;
		}

		// 残高金額合計
		public void setUsedTicketReceivableTotal(Long usedTicketReceivableTotal) {
			this.usedTicketReceivableTotal = usedTicketReceivableTotal;
		}
		public Long getUsedTicketReceivableTotal() {
			return usedTicketReceivableTotal;
		}

	}

	/**
	 * チケットごとの期限切れ管理クラス
	 */
	public final class TicketLimitItem implements Serializable {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = -1219255165154380085L;

		private String	limitTicketName;		// チケット名

		private Long	limitTicketCount;		// 期限切れ件数
		private Long	limitTicketPrice;		// 期限切れ額


		// チケット名
		public void setLimitTicketName(String limitTicketName) {
			this.limitTicketName = limitTicketName;
		}
		public String getLimitTicketName() {
			return limitTicketName;
		}

		// 期限切れ件数
		public void setLimitTicketCount(Long limitTicketCount) {
			this.limitTicketCount = limitTicketCount;
		}
		public Long getLimitTicketCount() {
			return limitTicketCount;
		}

		// 期限切れ額
		public void setLimitTicketPrice(Long limitTicketPrice) {
			this.limitTicketPrice = limitTicketPrice;
		}
		public Long getLimitTicketPrice() {
			return limitTicketPrice;
		}

	}

	/**
	 * 割引集計クラス
	 */
	public final class TotalDiscountItem implements Serializable {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 2477285088397378035L;

		private String	totalDiscountName;		// 割引名

		private Long	totalDiscountCount;		// 割引件数
		private Long	totalDiscountPrice;		// 割引額


		// 割引名
		public void setTotalDiscountName(String totalDiscountName) {
			this.totalDiscountName = totalDiscountName;
		}
		public String getTotalDiscountName() {
			return totalDiscountName;
		}

		// 割引件数
		public void setTotalDiscountCount(Long totalDiscountCount) {
			this.totalDiscountCount = totalDiscountCount;
		}
		public Long getTotalDiscountCount() {
			return totalDiscountCount;
		}

		// 期限切れ額
		public void setTotalDiscountPrice(Long totalDiscountPrice) {
			this.totalDiscountPrice = totalDiscountPrice;
		}
		public Long getTotalDiscountPrice() {
			return totalDiscountPrice;
		}

	}

	/**
	 * アプローチ管理クラス
	 */
	public final class ApproachItem implements Serializable {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 6195174506637525354L;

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
//	/**
//	 * 滞在時間 管理クラス
//	 */
//	public final class StayTimeItem implements Serializable {
//
//		/**
//		 * serialVersionUID
//		 */
//		private static final long serialVersionUID = -8288490016145109016L;

//		private Long stayTimeTotal;		// お客様滞在時間合計
//		private Long stayTimeStandard;		// 施術目安時間合計
//		private Long stayTimeDiff;	// 滞在時間合計－施術目安時間合計


//		// お客様滞在時間合計
//		public void setStayTimeTotal(Long stayTimeTotal) {
//			this.stayTimeTotal = stayTimeTotal;
//		}
//		public Long getStayTimeTotal() {
//			return stayTimeTotal;
//		}
//
//		// 施術目安時間合計
//		public void setStayTimeStandard(Long stayTimeStandard) {
//			this.stayTimeStandard = stayTimeStandard;
//		}
//		public Long getStayTimeStandard() {
//			return stayTimeStandard;
//		}
//
//		// 滞在時間合計－施術目安時間合計
//		public void setStayTimeDiff(Long stayTimeDiff) {
//			this.stayTimeDiff = stayTimeDiff;
//		}
//		public Long getStayTimeDiff() {
//			return stayTimeDiff;
//		}

//	}

	/**
	 * カード会社別売上クラス
	 */
	public final class CardItem implements Serializable {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 1754646261110887613L;

		private String usedCardName;	// カード名

		private Long usedCardPrice;		// カード金額
		private Long usedCardCount;		// カード利用件数

		// カード名
		public void setUsedCardName(String usedCardName) {
			this.usedCardName = usedCardName;
		}
		public String getUsedCardName() {
			return usedCardName;
		}

		// カード金額
		public void setUsedCardPrice(Long usedCardPrice) {
			this.usedCardPrice = usedCardPrice;
		}
		public Long getUsedCardPrice() {
			return usedCardPrice;
		}

		// カード利用件数
		public void setUsedCardCount(Long usedCardCount) {
			this.usedCardCount = usedCardCount;
		}
		public Long getUsedCardCount() {
			return usedCardCount;
		}

	}

	/**
	 * 商品券別売上クラス
	 */
	public final class TicketItem implements Serializable {


		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = -2767804728920805027L;

		private String usedTicketName;	// 商品券名

		private Long usedTicketPrice;		// 商品券金額
		private Long usedTicketCount;		// 商品券利用件数

		// カード名
		public void setUsedTicketName(String usedTicketName) {
			this.usedTicketName = usedTicketName;
		}
		public String getUsedTicketName() {
			return usedTicketName;
		}

		// カード金額
		public void setUsedTicketPrice(Long usedTicketPrice) {
			this.usedTicketPrice = usedTicketPrice;
		}
		public Long getUsedTicketPrice() {
			return usedTicketPrice;
		}

		// カード利用件数
		public void setUsedTicketCount(Long usedTicketCount) {
			this.usedTicketCount = usedTicketCount;
		}
		public Long getUsedTicketCount() {
			return usedTicketCount;
		}

	}
	// 前受機能
	private Maeuke maeuke = Maeuke.NOT_MAEUKE;

	// ----- 店舗名,日付 etc -----
	// 店舗名
	private String tenpoName;
	// 年月日
	private Date targetDate;
	// 年月日の曜日
	private String targetDateWeek;
	// 報告者
	private String reportUserName;
	// 作成日
	private Date reportDate;
	// 作成日の曜日
	private String reportWeekDsp;


	// ----- 売上集計 -----
	// 売上目標(売上)
	private Long objectsProceeds;
	// 売上目標(内税)
	private Long objectsProceedsTax;

	// 総売上(売上)
	private Long totalSales;
	// 総売上(内税)
	private Long totalSalesTax;


	// 差額(売上)
	private Long difference;
	// 差額(内税)
	private Long differenceTax;


	// ----- 売上項目別内訳 -----
	// 指名技術売上(売上)
	private Long nominateTechSales;
	// 指名技術売上(内税)
	private Long nominateTechSalesTax;
	// 指名技術売上(売上比率)
	private Float nominateTechSalesRate;

	// 指名料金売上(売上)
	private Long nominateSales;
	// 指名料金売上(内税)
	private Long nominateSalesTax;
	// 指名料金売上(売上比率)
	private Float nominateSalesRate;

	// フリー技術売上(売上)
	private Long freeTechSales;
	// フリー技術売上(内税)
	private Long freeTechSalesTax;
	// フリー技術売上(売上比率)
	private Float freeTechSalesRate;

	// 入会金売上(売上)
	private Long entrancePriceSales;
	// 入会金売上(内税)
	private Long entrancePriceSalesTax;
	// 入会金売上(売上比率)
	private Float entrancePriceSalesRate;

	// 解約料売上(売上)
	private Long cancellationPriceSales;
	// 解約料売上(内税)
	private Long cancellationPriceSalesTax;
	// 解約料売上(売上比率)
	private Float cancellationPriceSalesRate;

	// 店販売上(売上)
	private Long storeSellSales;
	// 店販売上(内税)
	private Long storeSellSalesTax;
	// 店販売上(売上比率)
	private Float storeSellSalesRate;

	// チケット販売売上(売上)
	private Long ticketSales;
	// チケット販売売上(内税)
	private Long ticketSalesTax;
	// チケット販売売上(売上比率)
	private Float ticketSalesRate;

	// 社販売上(売上)
	private Long companySales;
	// 社販売上(内税)
	private Long companySalesTax;
	// 社販売上(売上比率)
	private Float companySalesRate;


	// ----- 顧客項目別内訳 -----
	// 新規客売上(売上)
	private Long newCustomertSales;
	// 新規客売上(内税)
	private Long newCustomertSalesTax;
	// 新規客売上(売上比率)
	private Float newCustomertSalesRate;

	// リピート客売上(売上)
	private Long repeatCustomertSales;
	// リピート客売上(内税)
	private Long repeatCustomertSalesTax;
	// リピート客売上(売上比率)
	private Float repeatCustomertSalesRate;

	// 女性客売上(売上)
	private Long sexFemaleCustomerSales;
	// 女性客売上(内税)
	private Long sexFemaleCustomerSalesTax;
	// 女性客売上(売上比率)
	private Float sexFemaleCustomerSalesRate;

	// 男性客売上(売上)
	private Long sexManCustomerSales;
	// 男性客売上(内税)
	private Long sexManCustomerSalesTax;
	// 男性客売上(売上比率)
	private Float sexManCustomerSalesRate;

	// 不明客売上(売上)
	private Long sexOtherCustomerSales;
	// 不明客売上(内税)
	private Long sexOtherCustomerSalesTax;
	// 不明客売上(売上比率)
	private Float sexOtherCustomerSalesRate;

	// ----- 部門別内訳 -----
	// 部門ごとの売上、内税、売上比率
	private List<GroupSectionSalesItem>	goodsSectionItems;

	// ----- 商品グループ別内訳 -----
	// 商品グループごとの売上、内税、売上比率
	private List<GroupSalesItem>	goodsGroupItems;

	// ----- 税金グループ別内訳 -----
	// 税金グループごとの売上、税率
	private List<TaxGroupItem>	taxGroupItems;

	// ----- 社販 商品グループ別内訳 -----
	// 商品グループごとの売上、内税、売上比率
	private List<GroupSalesItem>	companyGoodsGroupItems;


	// ----- チケット別内訳 -----
	// コース or チャージチケットごとの売上、内税、売上比率
	private List<TicketSellItem>	ticketSellItems;


	// ----- 金種別内訳 -----
	// 現金売上(売上)
	private Long cashSales;
	// 現金売上(内税)
	private Long cashSalesTax;
	// 現金売上(売上比率)
	private Float cashSalesRate;

	// クレジット売上(売上)
	private Long creditSales;
	// クレジット売上(内税)
	private Long creditSalesTax;
	// クレジット売上(売上比率)
	private Float creditSalesRate;

	// 金券売上(売上)
	private Long ticketSellSales;
	// 金券売上(内税)
	private Long ticketSellSalesTax;
	// 金券売上(売上比率)
	private Float ticketSellSalesRate;

	// 売掛金売上(売上)
	private Long receivableSales;
	// 売掛金(内税)
	private Long receivableSalesTax;
	// 売掛金(売上比率)
	private Float receivableSalesRate;

	// ----- 売掛管理 -----
	// 売掛金(前日残高)
	private Long beforeReceivable;
	// 売掛金(本日入金)
	private Long paymentReceivable;
	// 売掛金(本日残金)
	private Long todayReceivable;

	// ----- 売掛金種内訳管理 -----
	// 入金金額 現金
	private Long receivableCash;
	// 入金金額 クレジット
	private Long receivableCredit;
	// 入金金額 金券
	private Long receivableTicket;
	// 入金金額 送金
	private Long receivableRemittance;
	// 入金金額 振込
	private Long receivableTransfer;
	// 入金金額 振替
	private Long receivableChange;
	// 入金金額 現金件数
	private Long totalCashCount;
	// 入金金額 クレジット件数
	private Long totalCreditCount;
	// 入金金額 金券件数
	private Long totalTicketCount;
	// 入金金額 送金件数
	private Long totalRemittanceCount;
	// 入金金額 振込件数
	private Long totalTransferCount;
	// 入金金額 振替件数
	private Long totalChangeCount;

	// ----- チケット利用管理 -----
	// コース or チャージチケットごとの本日利用件数、利用額、本日残高
	private List<TicketUsedItem>	ticketUsedItems;
	// チケット利用 合計金額(出力項目ではなくチケット利用客数(客単価)算出に使用する)
	private Long ticketUsedTotal;


	// ----- 期限切れチケット管理 -----
	// コース or チャージチケットごとの期限切れ件数、期限切れ額
	// 出力項目：チケット名、期限切れ件数、期限切れ額
	private List<TicketLimitItem>	ticketLimitList;


	// ----- 割引集計 -----
	// 割引ごとの件数、割引額
	// 出力項目：割引名、件数、割引額
	private List<TotalDiscountItem>		totalDiscountItems;

	// ---- アゲイン・キャンセル数 -----
	// アゲイン数
	private Integer againCount;
	// キャンセル数
	private Integer cancelCount;

	// ----- 預かり消費税 -----
	// 預かり消費税(税率)
	private Float consumptionTaxRate;
	// 内税
	private Integer inConsumptionTax;
	// 外税
	private Integer exConsumptionTax;
	// 預かり消費税(金額)
	private Long consumptionTax;

	// ----- ドロア内現金集計 -----
	// ドロア内現金集計の値
	private List<ChangeSalesItem> changeSalesItem;

	// ----- 客数集計 -----
	// 総来客数(客数)
	private Long totalVisitorCount;

	// 売上客数(客数)
	private Long salesVisitorCount;
	// 売上客数(客単価)
	private Float salesVisitorUnitPrice;

	/**
	 * LiveMembers登録数
	 */
	private Integer kokyakuRegistCountOfLm;
	/**
	 * LiveMembers登録数(累計)
	 */
	private Integer kokyakuRegistSummaryOfLm;
	/**
	 * メール登録数
	 */
	private Integer mailRegistCount;
	/**
	 * メール登録数(累計)
	 */
	private Integer mailRegistSummary;

	// チケット利用客数(客数)
	private Long useTicketCount;
	// チケット利用客数(客単価)
	private Float useTicketUnitPrice;

	// チケット販売客数(客数)
	private Long ticketSalesCount;
	// チケット販売客数(客単価)
	private Float ticketSalesUnitPrice;
	// チケット販売客数(比率)
	private Float ticketSalesCountRate;

	// 指名技術客数(客数)
	private Long nominateTechCount;
	// 指名技術客数(客単価)
	private Float nominateTechUnitPrice;
	// 指名技術客数(比率)
	private Float nominateTechCountRate;

	// フリー技術客数(客数)
	private Long freeTechCount;
	// フリー技術客数(客単価)
	private Float freeTechUnitPrice;
	// フリー技術客数(比率)
	private Float freeTechCountRate;

	// 店販客数(客数)
	private Long storeSellCount;
	// 店販客数(客単価)
	private Float storeSellUnitPrice;
	// 店販客数(比率)
	private Float storeSellCountRate;

	// 社販客数(客数)
	private Long companySalesCount;
	// 社販客数(客単価)
	private Float companySalesUnitPrice;
	// 社販客数(比率)
	private Float companySalesCountRate;

	// 新規客数(客数)
	private Long newCustomertCount;
	// 新規客数(客単価)
	private Float newCustomertUnitPrice;
	// 新規客数(比率)
	private Float newCustomertCountRate;

	// リピート客数(客数)
	private Long repeatCustomertCount;
	// リピート客数(客単価)
	private Float repeatCustomertUnitPrice;
	// リピート客数(比率)
	private Float repeatCustomertCountRate;

	// 女性客数(客数)
	private Long sexFemaleCount;
	// 女性客数(客単価)
	private Float sexFemaleUnitPrice;
	// 女性客数(比率)
	private Float sexFemaleCountRate;

	// 男性客数(客数)
	private Long sexManCount;
	// 男性客数(客単価)
	private Float sexManUnitPrice;
	// 男性客数(比率)
	private Float sexManCountRate;

	// 不明客数(客数)
	private Long sexOtherCount;
	// 不明客数(客単価)
	private Float sexOtherUnitPrice;
	// 不明客数(比率)
	private Float sexOtherCountRate;


	// ----- アプローチ管理 -----
	// アプローチ商品ごとの成約件数、未成約件数、アプローチ件数
	// 出力項目：商品名、成約件数、未成約件数、アプローチ件数
	private List<ApproachItem>	approachItems;

	// ----- カード会社別売上 -----
	// カード会社ごとの金額、件数
	// 出力項目：カード名、金額、件数
	private List<CardItem>	cardItems;

	// ----- 商品券別売上 -----
	// 商品券ごとの金額、件数
	// 出力項目：商品券名、金額、件数
	private List<TicketItem>	ticketList;


	// お客様滞在時間合計
	private String stayTimeTotal;
	// 施術目安時間合計
	private String stayTimeStandard;
	// 滞在時間合計－施術目安時間合計
	private String stayTimeDiff;


	// 決済手数料(EC売上)
	private Long totalSettlementFee;
	// 決済手数料(内税)
	private Long totalSettlementFeeTax;
	// 決済手数料(売上比率)
	private Float totalSettlementFeeRate;

	// 送料(EC売上)
	private Long totalPostage;
	// 送料(内税)
	private Long totalPostageTax;
	// 送料(売上比率)
	private Float totalPostageRate;


	// チケット 売上 合計
	private Long sellTicketSalesTotal;
	// チケット 内税 合計
	private Long sellTicketTaxTotal;
	// チケット売上比率 合計
	private Float sellTicketRateTotal;

	// コースチケット 利用件数合計
	private Long usedTicketCountTotal;
	// コースチケット 利用額合計
	private Long usedTicketPriceTotal;
	// コースチケット 残高合計
	private Long usedTicketReceivableTotal;

// ----------------------------
// ----- 本日予約客数集計 -----
// ----------------------------
	/**
	 * 来店予約客数
	 */
	private Long reservationVisitorCount;

//	/**
//	 * 新規客数
//	 */
//	private Long reservationNewCustomertCount;
//
//	/**
//	 * リピート客数
//	 */
//	private Long reservationRepeatCustomertCount;
//
//	/**
//	 * 女性客数
//	 */
//	private Long reservationSexFemaleCount;
//
//	/**
//	 * 男性客数
//	 */
//	private Long reservationSexManCount;
//
//	/**
//	 * 性別不明客数
//	 */
//	private Long reservationSexOtherCount;
//
//	/**
//	 * 指名技術客数
//	 */
//	private Long reservationNominateTechCount;
//
//	/**
//	 * フリー技術客数
//	 */
//	private Long reservationFreeTechCount;



	// ----- 店舗名,日付 etc -----
	// 店舗名
	public void setTenpoName(String tenpoName) {
		this.tenpoName = tenpoName;
	}
	public String getTenpoName() {
		return tenpoName;
	}

	// 年月日
	public void setTargetDate(Date targetDate) {
		this.targetDate = targetDate;
	}
	public Date getTargetDate() {
		return targetDate;
	}

	// 年月日の曜日
	public void setTargetDateWeek(String targetDateWeek) {
		this.targetDateWeek = targetDateWeek;
	}
	public String getTargetDateWeek() {
		return targetDateWeek;
	}

	// 報告者
	public void setReportUserName(String reportUserName) {
		this.reportUserName = reportUserName;
	}
	public String getReportUserName() {
		return reportUserName;
	}

	// 作成日
	public void setReportDate(Date reportDate) {
		this.reportDate = reportDate;
	}
	public Date getReportDate() {
		return reportDate;
	}
	// 作成日の曜日
	public void setReportWeekDsp(String reportWeekDsp) {
		this.reportWeekDsp = reportWeekDsp;
	}
	public String getReportWeekDsp() {
		return reportWeekDsp;
	}



	// ----- 売上集計 -----
	// 売上目標(売上)
	public void setObjectsProceeds(Long objectsProceeds2) {
		this.objectsProceeds = objectsProceeds2;
	}
	public Long getObjectsProceeds() {
		return objectsProceeds;
	}

	// 売上目標(内税)
	public void setObjectsProceedsTax(Long objectsProceedsTax) {
		this.objectsProceedsTax = objectsProceedsTax;
	}
	public Long getObjectsProceedsTax() {
		return objectsProceedsTax;
	}

	// 総売上(売上)
	public void setTotalSales(Long totalSales) {
		this.totalSales = totalSales;
	}
	public Long getTotalSales() {
		return totalSales;
	}

	// 総売上(内税)
	public void setTotalSalesTax(Long totalSalesTax) {
		this.totalSalesTax = totalSalesTax;
	}
	public Long getTotalSalesTax() {
		return totalSalesTax;
	}

	// 差額(売上)
	public void setDifference(Long difference) {
		this.difference = difference;
	}
	public Long getDifference() {
		return difference;
	}

	// 差額(内税)
	public void setDifferenceTax(Long differenceTax) {
		this.differenceTax = differenceTax;
	}
	public Long getDifferenceTax() {
		return differenceTax;
	}


	// ----- 売上項目別内訳 -----
	// 指名技術売上(売上)
	public void setNominateTechSales(Long nominateTechSales) {
		this.nominateTechSales = nominateTechSales;
	}
	public Long getNominateTechSales() {
		return nominateTechSales;
	}

	// 指名技術売上(内税)
	public void setNominateTechSalesTax(Long nominateTechSalesTax) {
		this.nominateTechSalesTax = nominateTechSalesTax;
	}
	public Long getNominateTechSalesTax() {
		return nominateTechSalesTax;
	}

	// 指名技術売上(売上比率)
	public void setNominateTechSalesRate(Float nominateTechSalesRate) {
		this.nominateTechSalesRate = nominateTechSalesRate;
	}
	public Float getNominateTechSalesRate() {
		return nominateTechSalesRate;
	}

	// 指名料金売上(売上)
	public void setNominateSales(Long nominateSales) {
		this.nominateSales = nominateSales;
	}
	public Long getNominateSales() {
		return nominateSales;
	}

	// 指名料金売上(内税)
	public void setNominateSalesTax(Long nominateSalesTax) {
		this.nominateSalesTax = nominateSalesTax;
	}
	public Long getNominateSalesTax() {
		return nominateSalesTax;
	}

	// 指名料金売上(売上比率)
	public void setNominateSalesRate(Float nominateSalesRate) {
		this.nominateSalesRate = nominateSalesRate;
	}
	public Float getNominateSalesRate() {
		return nominateSalesRate;
	}

	// フリー技術売上(売上)
	public void setFreeTechSales(Long freeTechSales) {
		this.freeTechSales = freeTechSales;
	}
	public Long getFreeTechSales() {
		return freeTechSales;
	}

	// フリー技術売上(内税)
	public void setFreeTechSalesTax(Long freeTechSalesTax) {
		this.freeTechSalesTax = freeTechSalesTax;
	}
	public Long getFreeTechSalesTax() {
		return freeTechSalesTax;
	}

	// フリー技術売上(売上比率)
	public void setFreeTechSalesRate(Float freeTechSalesRate) {
		this.freeTechSalesRate = freeTechSalesRate;
	}
	public Float getFreeTechSalesRate() {
		return freeTechSalesRate;
	}

	// 入会金売上(売上)
	public void setEntrancePriceSales(Long entrancePriceSales) {
		this.entrancePriceSales = entrancePriceSales;
	}
	public Long getEntrancePriceSales() {
		return entrancePriceSales;
	}

	// 入会金売上(内税)
	public void setEntrancePriceSalesTax(Long entrancePriceSalesTax) {
		this.entrancePriceSalesTax = entrancePriceSalesTax;
	}
	public Long getEntrancePriceSalesTax() {
		return entrancePriceSalesTax;
	}

	// 入会金売上(売上比率)
	public void setEntrancePriceSalesRate(Float entrancePriceSalesRate) {
		this.entrancePriceSalesRate = entrancePriceSalesRate;
	}
	public Float getEntrancePriceSalesRate() {
		return entrancePriceSalesRate;
	}

	// 店販売上(売上)
	public void setStoreSellSales(Long storeSellSales) {
		this.storeSellSales = storeSellSales;
	}
	public Long getStoreSellSales() {
		return storeSellSales;
	}

	// 店販売上(内税)
	public void setStoreSellSalesTax(Long storeSellSalesTax) {
		this.storeSellSalesTax = storeSellSalesTax;
	}
	public Long getStoreSellSalesTax() {
		return storeSellSalesTax;
	}

	// 店販売上(売上比率)
	public void setStoreSellSalesRate(Float storeSellSalesRate) {
		this.storeSellSalesRate = storeSellSalesRate;
	}
	public Float getStoreSellSalesRate() {
		return storeSellSalesRate;
	}

	// チケット販売売上(売上)
	public void setTicketSales(Long ticketSales) {
		this.ticketSales = ticketSales;
	}
	public Long getTicketSales() {
		return ticketSales;
	}

	// チケット販売売上(内税)
	public void setTicketSalesTax(Long ticketSalesTax) {
		this.ticketSalesTax = ticketSalesTax;
	}
	public Long getTicketSalesTax() {
		return ticketSalesTax;
	}

	// チケット販売売上(売上比率)
	public void setTicketSalesRate(Float ticketSalesRate) {
		this.ticketSalesRate = ticketSalesRate;
	}
	public Float getTicketSalesRate() {
		return ticketSalesRate;
	}

	// 社販売上(売上)
	public void setCompanySales(Long companySales) {
		this.companySales = companySales;
	}
	public Long getCompanySales() {
		return companySales;
	}

	// 社販売上(内税)
	public void setCompanySalesTax(Long companySalesTax) {
		this.companySalesTax = companySalesTax;
	}
	public Long getCompanySalesTax() {
		return companySalesTax;
	}

	// 社販売上(売上比率)
	public void setCompanySalesRate(Float companySalesRate) {
		this.companySalesRate = companySalesRate;
	}
	public Float getCompanySalesRate() {
		return companySalesRate;
	}


	// ----- 顧客項目別内訳 -----
	// 新規客売上(売上)
	public void setNewCustomertSales(Long newCustomertSales) {
		this.newCustomertSales = newCustomertSales;
	}
	public Long getNewCustomertSales() {
		return newCustomertSales;
	}

	// 新規客売上(内税)
	public void setNewCustomertSalesTax(Long newCustomertSalesTax) {
		this.newCustomertSalesTax = newCustomertSalesTax;
	}
	public Long getNewCustomertSalesTax() {
		return newCustomertSalesTax;
	}

	// 新規客売上(売上比率)
	public void setNewCustomertSalesRate(Float newCustomertSalesRate) {
		this.newCustomertSalesRate = newCustomertSalesRate;
	}
	public Float getNewCustomertSalesRate() {
		return newCustomertSalesRate;
	}

	// リピート客売上(売上)
	public void setRepeatCustomertSales(Long repeatCustomertSales) {
		this.repeatCustomertSales = repeatCustomertSales;
	}
	public Long getRepeatCustomertSales() {
		return repeatCustomertSales;
	}

	// リピート客売上(内税)
	public void setRepeatCustomertSalesTax(Long repeatCustomertSalesTax) {
		this.repeatCustomertSalesTax = repeatCustomertSalesTax;
	}
	public Long getRepeatCustomertSalesTax() {
		return repeatCustomertSalesTax;
	}

	// リピート客売上(売上比率)
	public void setRepeatCustomertSalesRate(Float repeatCustomertSalesRate) {
		this.repeatCustomertSalesRate = repeatCustomertSalesRate;
	}
	public Float getRepeatCustomertSalesRate() {
		return repeatCustomertSalesRate;
	}

	// 女性客売上(売上)
	public void setSexFemaleCustomerSales(Long sexFemaleCustomerSales) {
		this.sexFemaleCustomerSales = sexFemaleCustomerSales;
	}
	public Long getSexFemaleCustomerSales() {
		return sexFemaleCustomerSales;
	}

	// 女性客売上(内税)
	public void setSexFemaleCustomerSalesTax(Long sexFemaleCustomerSalesTax) {
		this.sexFemaleCustomerSalesTax = sexFemaleCustomerSalesTax;
	}
	public Long getSexFemaleCustomerSalesTax() {
		return sexFemaleCustomerSalesTax;
	}

	// 女性客売上(売上比率)
	public void setSexFemaleCustomerSalesRate(Float sexFemaleCustomerSalesRate) {
		this.sexFemaleCustomerSalesRate = sexFemaleCustomerSalesRate;
	}
	public Float getSexFemaleCustomerSalesRate() {
		return sexFemaleCustomerSalesRate;
	}

	// 男性客売上(売上)
	public void setSexManCustomerSales(Long sexManCustomerSales) {
		this.sexManCustomerSales = sexManCustomerSales;
	}
	public Long getSexManCustomerSales() {
		return sexManCustomerSales;
	}

	// 男性客売上(内税)
	public void setSexManCustomerSalesTax(Long sexManCustomerSalesTax) {
		this.sexManCustomerSalesTax = sexManCustomerSalesTax;
	}
	public Long getSexManCustomerSalesTax() {
		return sexManCustomerSalesTax;
	}

	// 男性客売上(売上比率)
	public void setSexManCustomerSalesRate(Float sexManCustomerSalesRate) {
		this.sexManCustomerSalesRate = sexManCustomerSalesRate;
	}
	public Float getSexManCustomerSalesRate() {
		return sexManCustomerSalesRate;
	}

	// 不明客売上(売上)
	public void setSexOtherCustomerSales(Long sexOtherCustomerSales) {
		this.sexOtherCustomerSales = sexOtherCustomerSales;
	}
	public Long getSexOtherCustomerSales() {
		return sexOtherCustomerSales;
	}

	// 不明客売上(内税)
	public void setSexOtherCustomerSalesTax(Long sexOtherCustomerSalesTax) {
		this.sexOtherCustomerSalesTax = sexOtherCustomerSalesTax;
	}
	public Long getSexOtherCustomerSalesTax() {
		return sexOtherCustomerSalesTax;
	}

	// 不明客売上(売上比率)
	public void setSexOtherCustomerSalesRate(Float sexOtherCustomerSalesRate) {
		this.sexOtherCustomerSalesRate = sexOtherCustomerSalesRate;
	}
	public Float getSexOtherCustomerSalesRate() {
		return sexOtherCustomerSalesRate;
	}


	// ----- 商品グループ別内訳 -----
	public void setGoodsGroupItems(List<GroupSalesItem> goodsGroupList) {
		this.goodsGroupItems = goodsGroupList;
	}
	public List<GroupSalesItem> getGoodsGroupItems() {
		return goodsGroupItems;
	}

	// ----- 税率グループ別内訳 -----
	public void setTaxGroupItems(List<TaxGroupItem> taxGroupList) {
		this.taxGroupItems = taxGroupList;
	}
	public List<TaxGroupItem> getTaxGroupItems() {
		return taxGroupItems;
	}

	// ----- 社販 商品グループ別内訳 -----
	public void setCompanyGoodsGroupItems(List<GroupSalesItem> companyGoodsGroupList) {
		this.companyGoodsGroupItems = companyGoodsGroupList;
	}
	public List<GroupSalesItem> getCompanyGoodsGroupItems() {
		return companyGoodsGroupItems;
	}

	// ----- チケット別内訳 -----
	public void setTicketSellItems(List<TicketSellItem> ticketSellList) {
		this.ticketSellItems = ticketSellList;
	}
	public List<TicketSellItem> getTicketSellItems() {
		return ticketSellItems;
	}


	// ----- 金種別内訳 -----
	// 現金売上(売上)
	public void setCashSales(Long cashSales) {
		this.cashSales = cashSales;
	}
	public Long getCashSales() {
		return cashSales;
	}

	// 現金売上(内税)
	public void setCashSalesTax(Long cashSalesTax) {
		this.cashSalesTax = cashSalesTax;
	}
	public Long getCashSalesTax() {
		return cashSalesTax;
	}

	// 現金売上(売上比率)
	public void setCashSalesRate(Float cashSalesRate) {
		this.cashSalesRate = cashSalesRate;
	}
	public Float getCashSalesRate() {
		return cashSalesRate;
	}

	// クレジット売上(売上)
	public void setCreditSales(Long creditSales) {
		this.creditSales = creditSales;
	}
	public Long getCreditSales() {
		return creditSales;
	}

	// クレジット売上(内税)
	public void setCreditSalesTax(Long creditSalesTax) {
		this.creditSalesTax = creditSalesTax;
	}
	public Long getCreditSalesTax() {
		return creditSalesTax;
	}

	// クレジット売上(売上比率)
	public void setCreditSalesRate(Float creditSalesRate) {
		this.creditSalesRate = creditSalesRate;
	}
	public Float getCreditSalesRate() {
		return creditSalesRate;
	}

	// 金券売上(売上)
	public void setTicketSellSales(Long ticketSellSales) {
		this.ticketSellSales = ticketSellSales;
	}
	public Long getTicketSellSales() {
		return ticketSellSales;
	}

	// 金券売上(内税)
	public void setTicketSellSalesTax(Long ticketSellSalesTax) {
		this.ticketSellSalesTax = ticketSellSalesTax;
	}
	public Long getTicketSellSalesTax() {
		return ticketSellSalesTax;
	}

	// 金券売上(売上比率)
	public void setTicketSellSalesRate(Float ticketSellSalesRate) {
		this.ticketSellSalesRate = ticketSellSalesRate;
	}
	public Float getTicketSellSalesRate() {
		return ticketSellSalesRate;
	}


	// ----- 売掛管理 -----
	// 売掛金(前日残高)
	public void setBeforeReceivable(Long beforeReceivable) {
		this.beforeReceivable = beforeReceivable;
	}
	public Long getBeforeReceivable() {
		return beforeReceivable;
	}

		// 売掛金(本日入金)
	public void setPaymentReceivable(Long paymentReceivable) {
		this.paymentReceivable = paymentReceivable;
	}
	public Long getPaymentReceivable() {
		return paymentReceivable;
	}

	// 売掛金(本日残金)
	public void setTodayReceivable(Long todayReceivable) {
		this.todayReceivable = todayReceivable;
	}
	public Long getTodayReceivable() {
		return todayReceivable;
	}

	// ----- 売掛金種内訳管理 -----
	// 入金金額 現金
	public void setReceivableCash(Long receivableCash) {
		this.receivableCash = receivableCash;
	}
	public Long getReceivableCash() {
		return receivableCash;
	}
	// 入金金額 クレジット
	public void setReceivableCredit(Long receivableCredit) {
		this.receivableCredit = receivableCredit;
	}
	public Long getReceivableCredit() {
		return receivableCredit;
	}
	// 入金金額 金券
	public void setReceivableTicket(Long receivableTicket) {
		this.receivableTicket = receivableTicket;
	}
	public Long getReceivableTicket() {
		return receivableTicket;
	}
	// 入金金額 送金
	public void setReceivableRemittance(Long receivableRemittance) {
		this.receivableRemittance = receivableRemittance;
	}
	public Long getReceivableRemittance() {
		return receivableRemittance;
	}
	// 入金金額 振込
	public void setReceivableTransfer(Long receivableTransfer) {
		this.receivableTransfer = receivableTransfer;
	}
	public Long getReceivableTransfer() {
		return receivableTransfer;
	}
	// 入金金額 振替
	public void setReceivableChange(Long receivableChange) {
		this.receivableChange = receivableChange;
	}
	public Long getReceivableChange() {
		return receivableChange;
	}
	// 入金金額 現金件数
	public void setTotalCashCount(Long totalCashCount) {
		this.totalCashCount = totalCashCount;
	}
	public Long getTotalCashCount() {
		return totalCashCount;
	}
	// 入金金額 クレジット件数
	public void setTotalCreditCount(Long totalCreditCount) {
		this.totalCreditCount = totalCreditCount;
	}
	public Long getTotalCreditCount() {
		return totalCreditCount;
	}
	// 入金金額 金券件数
	public void setTotalTicketCount(Long totalTicketCount) {
		this.totalTicketCount = totalTicketCount;
	}
	public Long getTotalTicketCount() {
		return totalTicketCount;
	}
	// 入金金額 送金件数
	public void setTotalRemittanceCount(Long totalRemittanceCount) {
		this.totalRemittanceCount = totalRemittanceCount;
	}
	public Long getTotalRemittanceCount() {
		return totalRemittanceCount;
	}
	// 入金金額 振込件数
	public void setTotalTransferCount(Long totalTransferCount) {
		this.totalTransferCount = totalTransferCount;
	}
	public Long getTotalTransferCount() {
		return totalTransferCount;
	}
	// 入金金額 振替件数
	public void setTotalChangeCount(Long totalChangeCount) {
		this.totalChangeCount = totalChangeCount;
	}
	public Long getTotalChangeCount() {
		return totalChangeCount;
	}

	// ----- チケット利用管理 -----
	public void setTicketUsedItems(List<TicketUsedItem> ticketUsedList) {
		this.ticketUsedItems = ticketUsedList;
	}
	public List<TicketUsedItem> getTicketUsedItems() {
		return ticketUsedItems;
	}

	public void setTicketUsedTotal(Long ticketUsedTotal) {
		this.ticketUsedTotal = ticketUsedTotal;
	}
	public Long getTicketUsedTotal() {
		return ticketUsedTotal;
	}



	// ----- 期限切れチケット管理 -----
	public void setTicketLimitList(List<TicketLimitItem> ticketLimitList) {
		this.ticketLimitList = ticketLimitList;
	}
	public List<TicketLimitItem> getTicketLimitList() {
		return ticketLimitList;
	}


	// ----- 割引集計 -----
	public void setTotalDiscountItems(List<TotalDiscountItem> totalDiscountList) {
		this.totalDiscountItems = totalDiscountList;
	}
	public List<TotalDiscountItem> getTotalDiscountItems() {
		return totalDiscountItems;
	}

	// ----- 預かり消費税 -----
	// 預かり消費税(税率)
	public void setConsumptionTaxRate(Float consumptionTaxRate) {
		this.consumptionTaxRate = consumptionTaxRate;
	}
	public Float getConsumptionTaxRate() {
		return consumptionTaxRate;
	}

	// 内税
	public Integer getInConsumptionTax() {
		return inConsumptionTax;
	}
	public void setInConsumptionTax(Integer inConsumptionTax) {
		this.inConsumptionTax = inConsumptionTax;
	}

	// 外税
	public Integer getExConsumptionTax() {
		return exConsumptionTax;
	}
	public void setExConsumptionTax(Integer exConsumptionTax) {
		this.exConsumptionTax = exConsumptionTax;
	}

	// 預かり消費税(金額)
	public void setConsumptionTax(Long consumptionTax) {
		this.consumptionTax = consumptionTax;
	}
	public Long getConsumptionTax() {
		return consumptionTax;
	}


	// ----- 客数集計 -----
	// 総来客数(客数)
	public void setTotalVisitorCount(Long totalVisitorCount) {
		this.totalVisitorCount = totalVisitorCount;
	}
	public Long getTotalVisitorCount() {
		return totalVisitorCount;
	}

	// 売上客数(客数)
	public void setSalesVisitorCount(Long salesVisitorCount) {
		this.salesVisitorCount = salesVisitorCount;
	}
	public Long getSalesVisitorCount() {
		return salesVisitorCount;
	}

	// 売上客数(客単価)
	public void setSalesVisitorUnitPrice(Float salesVisitorUnitPrice) {
		this.salesVisitorUnitPrice = salesVisitorUnitPrice;
	}
	public Float getSalesVisitorUnitPrice() {
		return salesVisitorUnitPrice;
	}

	// チケット利用客数(客数)
	public void setUseTicketCount(Long useTicketCount) {
		this.useTicketCount = useTicketCount;
	}
	public Long getUseTicketCount() {
		return useTicketCount;
	}

	// チケット利用客数(客単価)
	public void setUseTicketUnitPrice(Float useTicketUnitPrice) {
		this.useTicketUnitPrice = useTicketUnitPrice;
	}
	public Float getUseTicketUnitPrice() {
		return useTicketUnitPrice;
	}

	// チケット販売客数(客数)
	public void setTicketSalesCount(Long ticketSalesCount) {
		this.ticketSalesCount = ticketSalesCount;
	}
	public Long getTicketSalesCount() {
		return ticketSalesCount;
	}

	// チケット販売客数(客単価)
	public void setTicketSalesUnitPrice(Float ticketSalesUnitPrice) {
		this.ticketSalesUnitPrice = ticketSalesUnitPrice;
	}
	public Float getTicketSalesUnitPrice() {
		return ticketSalesUnitPrice;
	}

	// チケット販売客数(比率)
	public void setTicketSalesCountRate(Float ticketSalesCountRate) {
		this.ticketSalesCountRate = ticketSalesCountRate;
	}
	public Float getTicketSalesCountRate() {
		return ticketSalesCountRate;
	}

	// 指名技術客数(客数)
	public void setNominateTechCount(Long nominateTechCount) {
		this.nominateTechCount = nominateTechCount;
	}
	public Long getNominateTechCount() {
		return nominateTechCount;
	}

	// 指名技術客数(客単価)
	public void setNominateTechUnitPrice(Float nominateTechUnitPrice) {
		this.nominateTechUnitPrice = nominateTechUnitPrice;
	}
	public Float getNominateTechUnitPrice() {
		return nominateTechUnitPrice;
	}

	// 指名技術客数(比率)
	public void setNominateTechCountRate(Float nominateTechCountRate) {
		this.nominateTechCountRate = nominateTechCountRate;
	}
	public Float getNominateTechCountRate() {
		return nominateTechCountRate;
	}

	// フリー技術客数(客数)
	public void setFreeTechCount(Long freeTechCount) {
		this.freeTechCount = freeTechCount;
	}
	public Long getFreeTechCount() {
		return freeTechCount;
	}

	// フリー技術客数(客単価)
	public void setFreeTechUnitPrice(Float freeTechUnitPrice) {
		this.freeTechUnitPrice = freeTechUnitPrice;
	}
	public Float getFreeTechUnitPrice() {
		return freeTechUnitPrice;
	}

	// フリー技術客数(比率)
	public void setFreeTechCountRate(Float freeTechCountRate) {
		this.freeTechCountRate = freeTechCountRate;
	}
	public Float getFreeTechCountRate() {
		return freeTechCountRate;
	}

	// 店販客数(客数)
	public void setStoreSellCount(Long storeSellCount) {
		this.storeSellCount = storeSellCount;
	}
	public Long getStoreSellCount() {
		return storeSellCount;
	}

	// 店販客数(客単価)
	public void setStoreSellUnitPrice(Float storeSellUnitPrice) {
		this.storeSellUnitPrice = storeSellUnitPrice;
	}
	public Float getStoreSellUnitPrice() {
		return storeSellUnitPrice;
	}

	// 店販客数(比率)
	public void setStoreSellCountRate(Float storeSellCountRate) {
		this.storeSellCountRate = storeSellCountRate;
	}
	public Float getStoreSellCountRate() {
		return storeSellCountRate;
	}

	// 社販客数(客数)
	public void setCompanySalesCount(Long companySalesCount) {
		this.companySalesCount = companySalesCount;
	}
	public Long getCompanySalesCount() {
		return companySalesCount;
	}

	// 社販客数(客単価)
	public void setCompanySalesUnitPrice(Float companySalesUnitPrice) {
		this.companySalesUnitPrice = companySalesUnitPrice;
	}
	public Float getCompanySalesUnitPrice() {
		return companySalesUnitPrice;
	}

	// 社販客数(比率)
	public void setCompanySalesCountRate(Float companySalesCountRate) {
		this.companySalesCountRate = companySalesCountRate;
	}
	public Float getCompanySalesCountRate() {
		return companySalesCountRate;
	}

	// 新規客数(客数)
	public void setNewCustomertCount(Long newCustomertCount) {
		this.newCustomertCount = newCustomertCount;
	}
	public Long getNewCustomertCount() {
		return newCustomertCount;
	}

	// 新規客数(客単価)
	public void setNewCustomertUnitPrice(Float newCustomertUnitPrice) {
		this.newCustomertUnitPrice = newCustomertUnitPrice;
	}
	public Float getNewCustomertUnitPrice() {
		return newCustomertUnitPrice;
	}

	// 新規客数(比率)
	public void setNewCustomertCountRate(Float newCustomertCountRate) {
		this.newCustomertCountRate = newCustomertCountRate;
	}
	public Float getNewCustomertCountRate() {
		return newCustomertCountRate;
	}

	// リピート客数(客数)
	public void setRepeatCustomertCount(Long repeatCustomertCount) {
		this.repeatCustomertCount = repeatCustomertCount;
	}
	public Long getRepeatCustomertCount() {
		return repeatCustomertCount;
	}

	// リピート客数(客単価)
	public void setRepeatCustomertUnitPrice(Float repeatCustomertUnitPrice) {
		this.repeatCustomertUnitPrice = repeatCustomertUnitPrice;
	}
	public Float getRepeatCustomertUnitPrice() {
		return repeatCustomertUnitPrice;
	}

	// リピート客数(比率)
	public void setRepeatCustomertCountRate(Float repeatCustomertCountRate) {
		this.repeatCustomertCountRate = repeatCustomertCountRate;
	}
	public Float getRepeatCustomertCountRate() {
		return repeatCustomertCountRate;
	}

	// 女性客数(客数)
	public void setSexFemaleCount(Long sexFemaleCount) {
		this.sexFemaleCount = sexFemaleCount;
	}
	public Long getSexFemaleCount() {
		return sexFemaleCount;
	}

	// 女性客数(客単価)
	public void setSexFemaleUnitPrice(Float sexFemaleUnitPrice) {
		this.sexFemaleUnitPrice = sexFemaleUnitPrice;
	}
	public Float getSexFemaleUnitPrice() {
		return sexFemaleUnitPrice;
	}

	// 女性客数(比率)
	public void setSexFemaleCountRate(Float sexFemaleCountRate) {
		this.sexFemaleCountRate = sexFemaleCountRate;
	}
	public Float getSexFemaleCountRate() {
		return sexFemaleCountRate;
	}

	// 男性客数(客数)
	public void setSexManCount(Long sexManCount) {
		this.sexManCount = sexManCount;
	}
	public Long getSexManCount() {
		return sexManCount;
	}

	// 男性客数(客単価)
	public void setSexManUnitPrice(Float sexManUnitPrice) {
		this.sexManUnitPrice = sexManUnitPrice;
	}
	public Float getSexManUnitPrice() {
		return sexManUnitPrice;
	}

	// 男性客数(比率)
	public void setSexManCountRate(Float sexManCountRate) {
		this.sexManCountRate = sexManCountRate;
	}
	public Float getSexManCountRate() {
		return sexManCountRate;
	}

	// 不明客数(客数)
	public void setSexOtherCount(Long sexOtherCount) {
		this.sexOtherCount = sexOtherCount;
	}
	public Long getSexOtherCount() {
		return sexOtherCount;
	}

	// 不明客数(客単価)
	public void setSexOtherUnitPrice(Float sexOtherUnitPrice) {
		this.sexOtherUnitPrice = sexOtherUnitPrice;
	}
	public Float getSexOtherUnitPrice() {
		return sexOtherUnitPrice;
	}

	// 不明客数(比率)
	public void setSexOtherCountRate(Float sexOtherCountRate) {
		this.sexOtherCountRate = sexOtherCountRate;
	}
	public Float getSexOtherCountRate() {
		return sexOtherCountRate;
	}

	// ----- アプローチ管理 -----
	public void setApproachItems(List<ApproachItem> approachList) {
		this.approachItems = approachList;
	}
	public List<ApproachItem> getApproachItems() {
		return approachItems;
	}

	// ----- カード会社別売上 -----
	public void setCardItems(List<CardItem> cardList) {
		this.cardItems = cardList;
	}
	public List<CardItem> getCardItems() {
		return cardItems;
	}
	// ----- 商品券別売上 -----
	public void setTicketList(List<TicketItem> ticketList) {
		this.ticketList = ticketList;
	}
	public List<TicketItem> getTicketList() {
		return ticketList;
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
	 * @return cancellationPriceSales
	 */
	public Long getCancellationPriceSales() {
		return cancellationPriceSales;
	}
	/**
	 * @param cancellationPriceSales セットする cancellationPriceSales
	 */
	public void setCancellationPriceSales(Long cancellationPriceSales) {
		this.cancellationPriceSales = cancellationPriceSales;
	}
	/**
	 * @return cancellationPriceSalesTax
	 */
	public Long getCancellationPriceSalesTax() {
		return cancellationPriceSalesTax;
	}
	/**
	 * @param cancellationPriceSalesTax セットする cancellationPriceSalesTax
	 */
	public void setCancellationPriceSalesTax(Long cancellationPriceSalesTax) {
		this.cancellationPriceSalesTax = cancellationPriceSalesTax;
	}
	/**
	 * @return cancellationPriceSalesRate
	 */
	public Float getCancellationPriceSalesRate() {
		return cancellationPriceSalesRate;
	}
	/**
	 * @param cancellationPriceSalesRate セットする cancellationPriceSalesRate
	 */
	public void setCancellationPriceSalesRate(Float cancellationPriceSalesRate) {
		this.cancellationPriceSalesRate = cancellationPriceSalesRate;
	}
	/**
	 * @return totalSettlementFee
	 */
	public Long getTotalSettlementFee() {
		return totalSettlementFee;
	}
	/**
	 * @param totalSettlementFee セットする totalSettlementFee
	 */
	public void setTotalSettlementFee(Long totalSettlementFee) {
		this.totalSettlementFee = totalSettlementFee;
	}
	/**
	 * @return totalPostage
	 */
	public Long getTotalPostage() {
		return totalPostage;
	}
	/**
	 * @param totalPostage セットする totalPostage
	 */
	public void setTotalPostage(Long totalPostage) {
		this.totalPostage = totalPostage;
	}
	/**
	 * @return totalSettlementFeeTax
	 */
	public Long getTotalSettlementFeeTax() {
		return totalSettlementFeeTax;
	}
	/**
	 * @param totalSettlementFeeTax セットする totalSettlementFeeTax
	 */
	public void setTotalSettlementFeeTax(Long totalSettlementFeeTax) {
		this.totalSettlementFeeTax = totalSettlementFeeTax;
	}
	/**
	 * @return totalSettlementFeeRate
	 */
	public Float getTotalSettlementFeeRate() {
		return totalSettlementFeeRate;
	}
	/**
	 * @param totalSettlementFeeRate セットする totalSettlementFeeRate
	 */
	public void setTotalSettlementFeeRate(Float totalSettlementFeeRate) {
		this.totalSettlementFeeRate = totalSettlementFeeRate;
	}
	/**
	 * @return totalPostageTax
	 */
	public Long getTotalPostageTax() {
		return totalPostageTax;
	}
	/**
	 * @param totalPostageTax セットする totalPostageTax
	 */
	public void setTotalPostageTax(Long totalPostageTax) {
		this.totalPostageTax = totalPostageTax;
	}
	/**
	 * @return totalPostageRate
	 */
	public Float getTotalPostageRate() {
		return totalPostageRate;
	}
	/**
	 * @param totalPostageRate セットする totalPostageRate
	 */
	public void setTotalPostageRate(Float totalPostageRate) {
		this.totalPostageRate = totalPostageRate;
	}
	public Maeuke getMaeuke() {
		return maeuke;
	}
	public void setMaeuke(Maeuke maeuke) {
		this.maeuke = maeuke;
	}
	/**
	 * @param receivableSales セットする receivableSales
	 */
	public void setReceivableSales(Long receivableSales) {
		this.receivableSales = receivableSales;
	}
	/**
	 * @return receivableSales
	 */
	public Long getReceivableSales() {
		return receivableSales;
	}
	/**
	 * @param receivableSalesTax セットする receivableSalesTax
	 */
	public void setReceivableSalesTax(Long receivableSalesTax) {
		this.receivableSalesTax = receivableSalesTax;
	}
	/**
	 * @return receivableSalesTax
	 */
	public Long getReceivableSalesTax() {
		return receivableSalesTax;
	}
	/**
	 * @param receivableSalesRate セットする receivableSalesRate
	 */
	public void setReceivableSalesRate(Float receivableSalesRate) {
		this.receivableSalesRate = receivableSalesRate;
	}
	/**
	 * @return paymentReceivableRate
	 */
	public Float getReceivableSalesRate() {
		return receivableSalesRate;
	}
	/**
	 * @return againCount
	 */
	public Integer getAgainCount() {
		return againCount;
	}
	/**
	 * @param againCount セットする againCount
	 */
	public void setAgainCount(Integer againCount) {
		this.againCount = againCount;
	}
	/**
	 * @return cancelCount
	 */
	public Integer getCancelCount() {
		return cancelCount;
	}
	/**
	 * @param cancelCount セットする cancelCount
	 */
	public void setCancelCount(Integer cancelCount) {
		this.cancelCount = cancelCount;
	}

	/**
	 * ドロア内現金集計ごとの売上クラス
	 */
	public final class ChangeSalesItem implements Serializable {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 205770362641035382L;

		private Integer chaStartMoneyCash;    		// つり銭準備金
		private Integer totalSalesCash;    		// 現金売上
		private Integer receivableIn;    			// 売掛入金
		private Integer inMoneyCash;    			// 小口現金入金
		private Integer changeTicket;    			// 商品券つり銭
		private Integer totalReturnedCash;    		// 現金返金
		private Integer outMoneyCash;    			// 小口現金出金
		private Integer inSumChange;    			// 入金合計
		private Integer outSumChange;    			// 出金合計
		private Integer chaPreparationMoneyCash;   // ドロア在高
		private Integer chaCash10000Cnt;    		// 現金枚数(10000)
		private Integer chaCash5000Cnt;    		// 現金枚数(5000)
		private Integer chaCash2000Cnt;    		// 現金枚数(2000)
		private Integer chaCash1000Cnt;    		// 現金枚数(1000)
		private Integer chaCash500Cnt;    			// 現金枚数(500)
		private Integer chaCash100Cnt;    			// 現金枚数(100)
		private Integer chaCash50Cnt;    			// 現金枚数(50)
		private Integer chaCash10Cnt;    			// 現金枚数(10)
		private Integer chaCash5Cnt;    			// 現金枚数(5)
		private Integer chaCash1Cnt;    			// 現金枚数(1)
		private Integer chaCash10000Amount;    	// 現金金額(10000)
		private Integer chaCash5000Amount;    		// 現金金額(5000)
		private Integer chaCash2000Amount;    		// 現金金額(2000)
		private Integer chaCash1000Amount;    		// 現金金額(1000)
		private Integer chaCash500Amount;    		// 現金金額(500)
		private Integer chaCash100Amount;    		// 現金金額(100)
		private Integer chaCash50Amount;    		// 現金金額(50)
		private Integer chaCash10Amount;    		// 現金金額(10)
		private Integer chaCash5Amount;    		// 現金金額(5)
		private Integer chaCash1Amount;    		// 現金金額(1)
		private Integer chaCashTotal;    			// 合計金額
		private Integer chaCashDiffAmount;    		// ドロア在高差額
		private Integer chaOutMoneyCashClosed;    	// レジ締め後出金
		private Integer chaTommorowStartMoneyCash; // 翌日つり銭準備金
		/**
		 * @return chaStartMoneyCash
		 */
		public Integer getChaStartMoneyCash() {
			return chaStartMoneyCash;
		}
		/**
		 * @param chaStartMoneyCash セットする chaStartMoneyCash
		 */
		public void setChaStartMoneyCash(Integer chaStartMoneyCash) {
			this.chaStartMoneyCash = chaStartMoneyCash;
		}
		/**
		 * @return totalSalesCash
		 */
		public Integer getTotalSalesCash() {
			return totalSalesCash;
		}
		/**
		 * @param totalSalesCash セットする totalSalesCash
		 */
		public void setTotalSalesCash(Integer totalSalesCash) {
			this.totalSalesCash = totalSalesCash;
		}
		/**
		 * @return receivableIn
		 */
		public Integer getReceivableIn() {
			return receivableIn;
		}
		/**
		 * @param receivableIn セットする receivableIn
		 */
		public void setReceivableIn(Integer receivableIn) {
			this.receivableIn = receivableIn;
		}
		/**
		 * @return inMoneyCash
		 */
		public Integer getInMoneyCash() {
			return inMoneyCash;
		}
		/**
		 * @param inMoneyCash セットする inMoneyCash
		 */
		public void setInMoneyCash(Integer inMoneyCash) {
			this.inMoneyCash = inMoneyCash;
		}
		/**
		 * @return changeTicket
		 */
		public Integer getChangeTicket() {
			return changeTicket;
		}
		/**
		 * @param changeTicket セットする changeTicket
		 */
		public void setChangeTicket(Integer changeTicket) {
			this.changeTicket = changeTicket;
		}
		/**
		 * @return totalReturnedCash
		 */
		public Integer getTotalReturnedCash() {
			return totalReturnedCash;
		}
		/**
		 * @param totalReturnedCash セットする totalReturnedCash
		 */
		public void setTotalReturnedCash(Integer totalReturnedCash) {
			this.totalReturnedCash = totalReturnedCash;
		}
		/**
		 * @return outMoneyCash
		 */
		public Integer getOutMoneyCash() {
			return outMoneyCash;
		}
		/**
		 * @param outMoneyCash セットする outMoneyCash
		 */
		public void setOutMoneyCash(Integer outMoneyCash) {
			this.outMoneyCash = outMoneyCash;
		}
		/**
		 * @return inSumChange
		 */
		public Integer getInSumChange() {
			return inSumChange;
		}
		/**
		 * @param inSumChange セットする inSumChange
		 */
		public void setInSumChange(Integer inSumChange) {
			this.inSumChange = inSumChange;
		}
		/**
		 * @return outSumChange
		 */
		public Integer getOutSumChange() {
			return outSumChange;
		}
		/**
		 * @param outSumChange セットする outSumChange
		 */
		public void setOutSumChange(Integer outSumChange) {
			this.outSumChange = outSumChange;
		}
		/**
		 * @return chaPreparationMoneyCash
		 */
		public Integer getChaPreparationMoneyCash() {
			return chaPreparationMoneyCash;
		}
		/**
		 * @param chaPreparationMoneyCash セットする chaPreparationMoneyCash
		 */
		public void setChaPreparationMoneyCash(Integer chaPreparationMoneyCash) {
			this.chaPreparationMoneyCash = chaPreparationMoneyCash;
		}
		/**
		 * @return chaCash10000Cnt
		 */
		public Integer getChaCash10000Cnt() {
			return chaCash10000Cnt;
		}
		/**
		 * @param chaCash10000Cnt セットする chaCash10000Cnt
		 */
		public void setChaCash10000Cnt(Integer chaCash10000Cnt) {
			this.chaCash10000Cnt = chaCash10000Cnt;
		}
		/**
		 * @return chaCash5000Cnt
		 */
		public Integer getChaCash5000Cnt() {
			return chaCash5000Cnt;
		}
		/**
		 * @param chaCash5000Cnt セットする chaCash5000Cnt
		 */
		public void setChaCash5000Cnt(Integer chaCash5000Cnt) {
			this.chaCash5000Cnt = chaCash5000Cnt;
		}
		/**
		 * @return chaCash2000Cnt
		 */
		public Integer getChaCash2000Cnt() {
			return chaCash2000Cnt;
		}
		/**
		 * @param chaCash2000Cnt セットする chaCash2000Cnt
		 */
		public void setChaCash2000Cnt(Integer chaCash2000Cnt) {
			this.chaCash2000Cnt = chaCash2000Cnt;
		}
		/**
		 * @return chaCash1000Cnt
		 */
		public Integer getChaCash1000Cnt() {
			return chaCash1000Cnt;
		}
		/**
		 * @param chaCash1000Cnt セットする chaCash1000Cnt
		 */
		public void setChaCash1000Cnt(Integer chaCash1000Cnt) {
			this.chaCash1000Cnt = chaCash1000Cnt;
		}
		/**
		 * @return chaCash500Cnt
		 */
		public Integer getChaCash500Cnt() {
			return chaCash500Cnt;
		}
		/**
		 * @param chaCash500Cnt セットする chaCash500Cnt
		 */
		public void setChaCash500Cnt(Integer chaCash500Cnt) {
			this.chaCash500Cnt = chaCash500Cnt;
		}
		/**
		 * @return chaCash100Cnt
		 */
		public Integer getChaCash100Cnt() {
			return chaCash100Cnt;
		}
		/**
		 * @param chaCash100Cnt セットする chaCash100Cnt
		 */
		public void setChaCash100Cnt(Integer chaCash100Cnt) {
			this.chaCash100Cnt = chaCash100Cnt;
		}
		/**
		 * @return chaCash50Cnt
		 */
		public Integer getChaCash50Cnt() {
			return chaCash50Cnt;
		}
		/**
		 * @param chaCash50Cnt セットする chaCash50Cnt
		 */
		public void setChaCash50Cnt(Integer chaCash50Cnt) {
			this.chaCash50Cnt = chaCash50Cnt;
		}
		/**
		 * @return chaCash10Cnt
		 */
		public Integer getChaCash10Cnt() {
			return chaCash10Cnt;
		}
		/**
		 * @param chaCash10Cnt セットする chaCash10Cnt
		 */
		public void setChaCash10Cnt(Integer chaCash10Cnt) {
			this.chaCash10Cnt = chaCash10Cnt;
		}
		/**
		 * @return chaCash5Cnt
		 */
		public Integer getChaCash5Cnt() {
			return chaCash5Cnt;
		}
		/**
		 * @param chaCash5Cnt セットする chaCash5Cnt
		 */
		public void setChaCash5Cnt(Integer chaCash5Cnt) {
			this.chaCash5Cnt = chaCash5Cnt;
		}
		/**
		 * @return chaCash1Cnt
		 */
		public Integer getChaCash1Cnt() {
			return chaCash1Cnt;
		}
		/**
		 * @param chaCash1Cnt セットする chaCash1Cnt
		 */
		public void setChaCash1Cnt(Integer chaCash1Cnt) {
			this.chaCash1Cnt = chaCash1Cnt;
		}
		/**
		 * @return chaCash10000Amount
		 */
		public Integer getChaCash10000Amount() {
			return chaCash10000Amount;
		}
		/**
		 * @param chaCash10000Amount セットする chaCash10000Amount
		 */
		public void setChaCash10000Amount(Integer chaCash10000Amount) {
			this.chaCash10000Amount = chaCash10000Amount;
		}
		/**
		 * @return chaCash5000Amount
		 */
		public Integer getChaCash5000Amount() {
			return chaCash5000Amount;
		}
		/**
		 * @param chaCash5000Amount セットする chaCash5000Amount
		 */
		public void setChaCash5000Amount(Integer chaCash5000Amount) {
			this.chaCash5000Amount = chaCash5000Amount;
		}
		/**
		 * @return chaCash2000Amount
		 */
		public Integer getChaCash2000Amount() {
			return chaCash2000Amount;
		}
		/**
		 * @param chaCash2000Amount セットする chaCash2000Amount
		 */
		public void setChaCash2000Amount(Integer chaCash2000Amount) {
			this.chaCash2000Amount = chaCash2000Amount;
		}
		/**
		 * @return chaCash1000Amount
		 */
		public Integer getChaCash1000Amount() {
			return chaCash1000Amount;
		}
		/**
		 * @param chaCash1000Amount セットする chaCash1000Amount
		 */
		public void setChaCash1000Amount(Integer chaCash1000Amount) {
			this.chaCash1000Amount = chaCash1000Amount;
		}
		/**
		 * @return chaCash500Amount
		 */
		public Integer getChaCash500Amount() {
			return chaCash500Amount;
		}
		/**
		 * @param chaCash500Amount セットする chaCash500Amount
		 */
		public void setChaCash500Amount(Integer chaCash500Amount) {
			this.chaCash500Amount = chaCash500Amount;
		}
		/**
		 * @return chaCash100Amount
		 */
		public Integer getChaCash100Amount() {
			return chaCash100Amount;
		}
		/**
		 * @param chaCash100Amount セットする chaCash100Amount
		 */
		public void setChaCash100Amount(Integer chaCash100Amount) {
			this.chaCash100Amount = chaCash100Amount;
		}
		/**
		 * @return chaCash50Amount
		 */
		public Integer getChaCash50Amount() {
			return chaCash50Amount;
		}
		/**
		 * @param chaCash50Amount セットする chaCash50Amount
		 */
		public void setChaCash50Amount(Integer chaCash50Amount) {
			this.chaCash50Amount = chaCash50Amount;
		}
		/**
		 * @return chaCash10Amount
		 */
		public Integer getChaCash10Amount() {
			return chaCash10Amount;
		}
		/**
		 * @param chaCash10Amount セットする chaCash10Amount
		 */
		public void setChaCash10Amount(Integer chaCash10Amount) {
			this.chaCash10Amount = chaCash10Amount;
		}
		/**
		 * @return chaCash5Amount
		 */
		public Integer getChaCash5Amount() {
			return chaCash5Amount;
		}
		/**
		 * @param chaCash5Amount セットする chaCash5Amount
		 */
		public void setChaCash5Amount(Integer chaCash5Amount) {
			this.chaCash5Amount = chaCash5Amount;
		}
		/**
		 * @return chaCash1Amount
		 */
		public Integer getChaCash1Amount() {
			return chaCash1Amount;
		}
		/**
		 * @param chaCash1Amount セットする chaCash1Amount
		 */
		public void setChaCash1Amount(Integer chaCash1Amount) {
			this.chaCash1Amount = chaCash1Amount;
		}
		/**
		 * @return chaCashTotal
		 */
		public Integer getChaCashTotal() {
			return chaCashTotal;
		}
		/**
		 * @param chaCashTotal セットする chaCashTotal
		 */
		public void setChaCashTotal(Integer chaCashTotal) {
			this.chaCashTotal = chaCashTotal;
		}
		/**
		 * @return chaCashDiffAmount
		 */
		public Integer getChaCashDiffAmount() {
			return chaCashDiffAmount;
		}
		/**
		 * @param chaCashDiffAmount セットする chaCashDiffAmount
		 */
		public void setChaCashDiffAmount(Integer chaCashDiffAmount) {
			this.chaCashDiffAmount = chaCashDiffAmount;
		}
		/**
		 * @return chaOutMoneyCashClosed
		 */
		public Integer getChaOutMoneyCashClosed() {
			return chaOutMoneyCashClosed;
		}
		/**
		 * @param chaOutMoneyCashClosed セットする chaOutMoneyCashClosed
		 */
		public void setChaOutMoneyCashClosed(Integer chaOutMoneyCashClosed) {
			this.chaOutMoneyCashClosed = chaOutMoneyCashClosed;
		}
		/**
		 * @return chaTommorowStartMoneyCash
		 */
		public Integer getChaTommorowStartMoneyCash() {
			return chaTommorowStartMoneyCash;
		}
		/**
		 * @param chaTommorowStartMoneyCash セットする chaTommorowStartMoneyCash
		 */
		public void setChaTommorowStartMoneyCash(Integer chaTommorowStartMoneyCash) {
			this.chaTommorowStartMoneyCash = chaTommorowStartMoneyCash;
		}

	}

	/**
	 * @return changeSalesItem
	 */
	public List<ChangeSalesItem> getChangeSalesItem() {
		return changeSalesItem;
	}
	/**
	 * @param changeSalesItem セットする changeSalesItem
	 */
	public void setChangeSalesItem(List<ChangeSalesItem> changeSalesItem) {
		this.changeSalesItem = changeSalesItem;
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
	 * @param kokyakuRegistCountOfLm セットする kokyakuRegistCountOfLm
	 */
	public void setKokyakuRegistCountOfLm(Integer kokyakuRegistCountOfLm) {
		this.kokyakuRegistCountOfLm = kokyakuRegistCountOfLm;
	}
	/**
	 * @return kokyakuRegistCountOfLm
	 */
	public Integer getKokyakuRegistCountOfLm() {
		return kokyakuRegistCountOfLm;
	}
	/**
	 * @param mailRegistCount セットする mailRegistCount
	 */
	public void setMailRegistCount(Integer mailRegistCount) {
		this.mailRegistCount = mailRegistCount;
	}
	/**
	 * @return mailRegistCount
	 */
	public Integer getMailRegistCount() {
		return mailRegistCount;
	}
	/**
	 * @param kokyakuRegistSummaryOfLm セットする kokyakuRegistSummaryOfLm
	 */
	public void setKokyakuRegistSummaryOfLm(Integer kokyakuRegistSummaryOfLm) {
		this.kokyakuRegistSummaryOfLm = kokyakuRegistSummaryOfLm;
	}
	/**
	 * @return kokyakuRegistSummaryOfLm
	 */
	public Integer getKokyakuRegistSummaryOfLm() {
		return kokyakuRegistSummaryOfLm;
	}
	/**
	 * @param mailRegistSummary セットする mailRegistSummary
	 */
	public void setMailRegistSummary(Integer mailRegistSummary) {
		this.mailRegistSummary = mailRegistSummary;
	}
	/**
	 * @return mailRegistSummary
	 */
	public Integer getMailRegistSummary() {
		return mailRegistSummary;
	}



// ----------------------------
// ----- 本日予約客数集計 -----
// ----------------------------
	/**
	 * @param reservationVisitorCount セットする reservationVisitorCount
	 */
	public void setReservationVisitorCount(Long reservationVisitorCount) {
		this.reservationVisitorCount = reservationVisitorCount;
	}
	/**
	 * @return reservationVisitorCount
	 */
	public Long getReservationVisitorCount() {
		return reservationVisitorCount;
	}
//	/**
//	 * @param reservationNewCustomertCount セットする reservationNewCustomertCount
//	 */
//	public void setReservationNewCustomertCount(
//			Long reservationNewCustomertCount) {
//		this.reservationNewCustomertCount = reservationNewCustomertCount;
//	}
//	/**
//	 * @return reservationNewCustomertCount
//	 */
//	public Long getReservationNewCustomertCount() {
//		return reservationNewCustomertCount;
//	}
//	/**
//	 * @param reservationRepeatCustomertCount セットする reservationRepeatCustomertCount
//	 */
//	public void setReservationRepeatCustomertCount(
//			Long reservationRepeatCustomertCount) {
//		this.reservationRepeatCustomertCount = reservationRepeatCustomertCount;
//	}
//	/**
//	 * @return reservationRepeatCustomertCount
//	 */
//	public Long getReservationRepeatCustomertCount() {
//		return reservationRepeatCustomertCount;
//	}
//	/**
//	 * @param reservationSexFemaleCount セットする reservationSexFemaleCount
//	 */
//	public void setReservationSexFemaleCount(Long reservationSexFemaleCount) {
//		this.reservationSexFemaleCount = reservationSexFemaleCount;
//	}
//	/**
//	 * @return reservationSexFemaleCount
//	 */
//	public Long getReservationSexFemaleCount() {
//		return reservationSexFemaleCount;
//	}
//	/**
//	 * @param reservationSexManCount セットする reservationSexManCount
//	 */
//	public void setReservationSexManCount(Long reservationSexManCount) {
//		this.reservationSexManCount = reservationSexManCount;
//	}
//	/**
//	 * @return reservationSexManCount
//	 */
//	public Long getReservationSexManCount() {
//		return reservationSexManCount;
//	}
//	/**
//	 * @param reservationSexOtherCount セットする reservationSexOtherCount
//	 */
//	public void setReservationSexOtherCount(Long reservationSexOtherCount) {
//		this.reservationSexOtherCount = reservationSexOtherCount;
//	}
//	/**
//	 * @return reservationSexOtherCount
//	 */
//	public Long getReservationSexOtherCount() {
//		return reservationSexOtherCount;
//	}
//	/**
//	 * @param reservationNominateTechCount セットする reservationNominateTechCount
//	 */
//	public void setReservationNominateTechCount(
//			Long reservationNominateTechCount) {
//		this.reservationNominateTechCount = reservationNominateTechCount;
//	}
//	/**
//	 * @return reservationNominateTechCount
//	 */
//	public Long getReservationNominateTechCount() {
//		return reservationNominateTechCount;
//	}
//	/**
//	 * @param reservationFreeTechCount セットする reservationFreeTechCount
//	 */
//	public void setReservationFreeTechCount(Long reservationFreeTechCount) {
//		this.reservationFreeTechCount = reservationFreeTechCount;
//	}
//	/**
//	 * @return reservationFreeTechCount
//	 */
//	public Long getReservationFreeTechCount() {
//		return reservationFreeTechCount;
//	}
	public Long getSellTicketSalesTotal() {
		return sellTicketSalesTotal;
	}
	public void setSellTicketSalesTotal(Long sellTicketSalesTotal) {
		this.sellTicketSalesTotal = sellTicketSalesTotal;
	}
	public Long getSellTicketTaxTotal() {
		return sellTicketTaxTotal;
	}
	public void setSellTicketTaxTotal(Long sellTicketTaxTotal) {
		this.sellTicketTaxTotal = sellTicketTaxTotal;
	}
	public Float getSellTicketRateTotal() {
		return sellTicketRateTotal;
	}
	public void setSellTicketRateTotal(Float sellTicketRateTotal) {
		this.sellTicketRateTotal = sellTicketRateTotal;
	}
	public Long getUsedTicketCountTotal() {
		return usedTicketCountTotal;
	}
	public void setUsedTicketCountTotal(Long usedTicketCountTotal) {
		this.usedTicketCountTotal = usedTicketCountTotal;
	}
	public Long getUsedTicketPriceTotal() {
		return usedTicketPriceTotal;
	}
	public void setUsedTicketPriceTotal(Long usedTicketPriceTotal) {
		this.usedTicketPriceTotal = usedTicketPriceTotal;
	}
	public Long getUsedTicketReceivableTotal() {
		return usedTicketReceivableTotal;
	}
	public void setUsedTicketReceivableTotal(Long usedTicketReceivableTotal) {
		this.usedTicketReceivableTotal = usedTicketReceivableTotal;
	}


}
