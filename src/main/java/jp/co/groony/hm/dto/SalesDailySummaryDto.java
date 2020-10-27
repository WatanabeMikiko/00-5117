package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日別売上集計DTO
 */
@Bean(table="sales_daily_summary")
public class SalesDailySummaryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -612210115175339139L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 営業日
	 */
	private String openDate;
	/**
	 * 総売上
	 */
	private Long totalSales;
	/**
	 * 現金売上
	 */
	private Long cashSales;
	/**
	 * クレジット売上
	 */
	private Long creditSales;
	/**
	 * 商品券売上
	 */
	private Long ticketSellSales;
	/**
	 * 指名技術売上(チケット別)
	 */
	private Long nominateTechSales;
	/**
	 * 指名技術現金売上(チケット別)
	 */
	private Long nominateTechCashSales;
	/**
	 * 指名技術クレジット売上(チケット別)
	 */
	private Long nominateTechCreditSales;
	/**
	 * 指名技術商品券売上(チケット別)
	 */
	private Long nominateTechTicketSellSales;
	/**
	 * フリー技術売上(チケット別)
	 */
	private Long freeTechSales;
	/**
	 * フリー技術現金売上(チケット別)
	 */
	private Long freeTechCashSales;
	/**
	 * フリー技術クレジット売上(チケット別)
	 */
	private Long freeTechCreditSales;
	/**
	 * フリー技術商品券売上(チケット別)
	 */
	private Long freeTechTicketSellSales;
	/**
	 * チケット販売売上
	 */
	private Long ticketSales;
	/**
	 * チケット販売現金売上
	 */
	private Long ticketCashSales;
	/**
	 * チケット販売クレジット売上
	 */
	private Long ticketCreditSales;
	/**
	 * チケット販売商品券売上
	 */
	private Long ticketTicketSellSales;
	/**
	 * チケット利用額
	 */
	private Long useTicket;
	/**
	 * 店販売上
	 */
	private Long storeSellSales;
	/**
	 * 店販現金売上
	 */
	private Long storeSellCashSales;
	/**
	 * 店販クレジット売上
	 */
	private Long storeSellCreditSales;
	/**
	 * 店販商品券売上
	 */
	private Long storeSellTicketSellSales;
	/**
	 * 社販売上
	 */
	private Long companySales;
	/**
	 * 社販現金売上
	 */
	private Long companyCashSales;
	/**
	 * 社販クレジット売上
	 */
	private Long companyCreditSales;
	/**
	 * 社販商品券売上
	 */
	private Long companyTicketSellSales;
	/**
	 * 指名料金売上
	 */
	private Long nominateSales;
	/**
	 * 指名料金現金売上
	 */
	private Long nominateCashSales;
	/**
	 * 指名料金クレジット売上
	 */
	private Long nominateCreditSales;
	/**
	 * 指名料金商品券売上
	 */
	private Long nominateTicketSellSales;
	/**
	 * 入会金売上
	 */
	private Long entrancePriceSales;
	/**
	 * 入会金現金売上
	 */
	private Long entrancePriceCashSales;
	/**
	 * 入会金クレジット売上
	 */
	private Long entrancePriceCreditSales;
	/**
	 * 入会金商品券売上
	 */
	private Long entrancePriceTicketSellSales;
	/**
	 * 解約料売上
	 */
	private Long cancellationPriceSales;
	/**
	 * 解約料現金売上
	 */
	private Long cancellationPriceCashSales;
	/**
	 * 解約料クレジット売上
	 */
	private Long cancellationPriceCreditSales;
	/**
	 * 解約料商品券売上
	 */
	private Long cancellationPriceTicketSellSales;
	/**
	 * 送料
	 */
	private Long totalPostage;
	/**
	 * 手数料
	 */
	private Long totalSettlementFee;
	/**
	 * 新規客売上
	 */
	private Long newCustomertSales;
	/**
	 * リピート客売上
	 */
	private Long repeatCustomertSales;
	/**
	 * 女性客売上
	 */
	private Long sexFemaleCustomerSales;
	/**
	 * 男性客売上
	 */
	private Long sexManCustomerSales;
	/**
	 * 性別不明客売上
	 */
	private Long sexOtherCustomerSales;
	/**
	 * 売掛金前日残高
	 */
	private Long beforeReceivable;
	/**
	 * 売掛金本日入金
	 */
	private Long paymentReceivable;
	/**
	 * 総割引額
	 */
	private Long discountAll;
	/**
	 * 総割引客数
	 */
	private Long discountAllCount;
	/**
	 * 一般割引
	 */
	private Long discount;
	/**
	 * 一般技術割引(チケット別)
	 */
	private Long techDiscount;
	/**
	 * 一般店販割引
	 */
	private Long storeSellDiscount;
	/**
	 * 一般チケット割引
	 */
	private Long ticketDiscount;
	/**
	 * 一般割引(件数)
	 */
	private Long discountCount;
	/**
	 * POSクーポン割引
	 */
	private Long discountCoupon;
	/**
	 * POSクーポン技術割引(チケット別)
	 */
	private Long techDiscountCoupon;
	/**
	 * POSクーポン店販割引
	 */
	private Long storeSellDiscountCoupon;
	/**
	 * POSクーポン割引(件数)
	 */
	private Long ticketDiscountCoupon;
	/**
	 * POSクーポン割引(件数)
	 */
	private Long discountCouponCount;
	/**
	 * ポイント割引
	 */
	private Long discountPoint;
	/**
	 * ポイント割引(件数)
	 */
	private Long discountPointCount;
	/**
	 * 社販割引
	 */
	private Long discountCompany;
	/**
	 * 社販割引(件数)
	 */
	private Long discountCompanyCount;
	/**
	 * 預かり消費税率
	 */
	private Float consumptionTaxRate;
	/**
	 * 預かり消費税額
	 */
	private Long consumptionTax;
	/**
	 * 総来店客数
	 */
	private Long totalVisitorCount;
	/**
	 * 売上客数
	 */
	private Long salesVisitorCount;
	/**
	 * 新規客数(客数)
	 */
	private Long newCustomertCount;
	/**
	 * リピート客数(客数)
	 */
	private Long repeatCustomertCount;
	/**
	 * 女性客(客数)
	 */
	private Long sexFemaleCount;
	/**
	 * 男性客(客数)
	 */
	private Long sexManCount;
	/**
	 * 性別不明客(客数)
	 */
	private Long sexOtherCount;
	/**
	 * 指名技術客数(チケット別)(客数)
	 */
	private Long nominateTechCount;
	/**
	 * 指名技術現金客数(チケット別)(客数)
	 */
	private Long nominateTechCashCount;
	/**
	 * 指名技術クレジット客数(チケット別)(客数)
	 */
	private Long nominateTechCreditCount;
	/**
	 * 指名技術商品券客数(チケット別)(客数)
	 */
	private Long nominateTechTicketSellCount;
	/**
	 * フリー技術客数(チケット別)(客数)
	 */
	private Long freeTechCount;
	/**
	 * フリー技術現金客数(チケット別)(客数)
	 */
	private Long freeTechCashCount;
	/**
	 * フリー技術クレジット客数(チケット別)(客数)
	 */
	private Long freeTechCreditCount;
	/**
	 * フリー技術商品券客数(チケット別)(客数)
	 */
	private Long freeTechTicketSellCount;
	/**
	 * 店販客数(客数)
	 */
	private Long storeSellCount;
	/**
	 * 店販現金客数(客数)
	 */
	private Long storeSellCashCount;
	/**
	 * 店販クレジット客数(客数)
	 */
	private Long storeSellCreditCount;
	/**
	 * 店販商品券客数(客数)
	 */
	private Long storeSellTicketSellCount;
	/**
	 * 社販利用スタッフ数(客数)
	 */
	private Long companySalesCount;
	/**
	 * 社販現金利用スタッフ数(客数)
	 */
	private Long companySalesCashCount;
	/**
	 * 社販クレジット利用スタッフ数(客数)
	 */
	private Long companySalesCreditCount;
	/**
	 * 社販商品券利用スタッフ数(客数)
	 */
	private Long companySalesTicketSellCount;
	/**
	 * チケット販売客数(客数)
	 */
	private Long ticketSalesCount;
	/**
	 * チケット利用客数(客数)
	 */
	private Long useTicketCount;
	/**
	 * 非課税商品券売上
	 */
	private Long salesProceedsTaxfree;
	/**
	 * お客様滞在時間
	 */
	private Integer stayTimeTotal;
	/**
	 * 施術目安時間合計
	 */
	private Integer stayTimeStandard;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日時
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日時
	 */
	private Timestamp timestamp;
	/**
	 * 指名技術売上(チケット別)消費税
	 */
	private Integer nominateTechSalesTax;
	/**
	 * フリー技術売上(チケット別)消費税
	 */
	private Integer freeTechSalesTax;
	/**
	 * チケット販売売上消費税
	 */
	private Integer ticketSalesTax;
	/**
	 * 店販売上消費税
	 */
	private Integer storeSellSalesTax;
	/**
	 * 社販売上消費税
	 */
	private Integer companySalesTax;
	/**
	 * 指名料金売上消費税
	 */
	private Integer nominateSalesTax;
	/**
	 * 入会金売上消費税
	 */
	private Integer entrancePriceSalesTax;
	/**
	 * 解約料売上消費税
	 */
	private Integer cancellationPriceSalesTax;
	/**
	 * 新規客売上消費税
	 */
	private Integer newCustomertSalesTax;
	/**
	 * リピート客売上消費税
	 */
	private Integer repeatCustomertSalesTax;
	/**
	 * 女性客売上消費税
	 */
	private Integer sexFemaleCustomerSalesTax;
	/**
	 * 男性客売上消費税
	 */
	private Integer sexManCustomerSalesTax	;
	/**
	 * 性別不明客売上消費税
	 */
	private Integer sexOtherCustomerSalesTax;
	/**
	 * 内税額
	 */
	private Integer inConsumptionTax;
	/**
	 * 外税額
	 */
	private Integer outConsumptionTax;
	/**
	 * マイレージ割引
	 */
	private Long discountKokyakuMileage;
	/**
	 * マイレージ割引(件数)
	 */
	private Long discountKokyakuMileageCount;

	/**
	 * 技術売上(チケット込み)(客数)
	 */
	private Long techTicketSellCount;

	/**
	 * 現金売上消費税
	 */
	private Integer cashSalesTax;

	/**
	 * クレジット売上消費税
	 */
	private Integer creditSalesTax;

	/**
	 * 商品券売上消費税
	 */
	private Integer ticketSellSalesTax;

	/**
	 * 売掛金消費税
	 */
	private Integer paymentReceivableTax;
	/**
	 * 売掛金売上
	 */
	private Long receivableSales;
	/**
	 * 売掛金売上消費税
	 */
	private Integer receivableSalesTax;

	/**
	 * 月報フラグ
	 */
	private boolean monthlyFlg = false;

	/**
	 * キャンセル数
	 */
	private Integer cancelCount;

	/**
	 * アゲイン数
	 */
	private Integer againCount;

	/**
	 * LiveMembers登録数(日毎、月毎の登録数)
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

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return openDate
	 */
	@Column("open_date")
	public String getOpenDate() {
		return openDate;
	}

	/**
	 * @param openDate セットする openDate
	 */
	public void setOpenDate(String openDate) {
		this.openDate = openDate;
	}

	/**
	 * @return totalSales
	 */
	@Column("total_sales")
	public Long getTotalSales() {
		return totalSales;
	}

	/**
	 * @param totalSales セットする totalSales
	 */
	public void setTotalSales(Long totalSales) {
		this.totalSales = totalSales;
	}

	/**
	 * @return cashSales
	 */
	@Column("cash_sales")
	public Long getCashSales() {
		return cashSales;
	}

	/**
	 * @param cashSales セットする cashSales
	 */
	public void setCashSales(Long cashSales) {
		this.cashSales = cashSales;
	}

	/**
	 * @return creditSales
	 */
	@Column("credit_sales")
	public Long getCreditSales() {
		return creditSales;
	}

	/**
	 * @param creditSales セットする creditSales
	 */
	public void setCreditSales(Long creditSales) {
		this.creditSales = creditSales;
	}

	/**
	 * @return ticketSellSales
	 */
	@Column("ticket_sell_sales")
	public Long getTicketSellSales() {
		return ticketSellSales;
	}

	/**
	 * @param ticketSellSales セットする ticketSellSales
	 */
	public void setTicketSellSales(Long ticketSellSales) {
		this.ticketSellSales = ticketSellSales;
	}

	/**
	 * @return nominateTechSales
	 */
	@Column("nominate_tech_sales")
	public Long getNominateTechSales() {
		return nominateTechSales;
	}

	/**
	 * @param nominateTechSales セットする nominateTechSales
	 */
	public void setNominateTechSales(Long nominateTechSales) {
		this.nominateTechSales = nominateTechSales;
	}

	/**
	 * @return freeTechSales
	 */
	@Column("free_tech_sales")
	public Long getFreeTechSales() {
		return freeTechSales;
	}

	/**
	 * @param freeTechSales セットする freeTechSales
	 */
	public void setFreeTechSales(Long freeTechSales) {
		this.freeTechSales = freeTechSales;
	}

	/**
	 * @return ticketSales
	 */
	@Column("ticket_sales")
	public Long getTicketSales() {
		return ticketSales;
	}

	/**
	 * @param ticketSales セットする ticketSales
	 */
	public void setTicketSales(Long ticketSales) {
		this.ticketSales = ticketSales;
	}

	/**
	 * @return storeSellSales
	 */
	@Column("store_sell_sales")
	public Long getStoreSellSales() {
		return storeSellSales;
	}

	/**
	 * @param storeSellSales セットする storeSellSales
	 */
	public void setStoreSellSales(Long storeSellSales) {
		this.storeSellSales = storeSellSales;
	}

	/**
	 * @return companySales
	 */
	@Column("company_sales")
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
	 * @return nominateSales
	 */
	@Column("nominate_sales")
	public Long getNominateSales() {
		return nominateSales;
	}

	/**
	 * @param nominateSales セットする nominateSales
	 */
	public void setNominateSales(Long nominateSales) {
		this.nominateSales = nominateSales;
	}

	/**
	 * @return entrancePriceSales
	 */
	@Column("entrance_price_sales")
	public Long getEntrancePriceSales() {
		return entrancePriceSales;
	}

	/**
	 * @param entrancePriceSales セットする entrancePriceSales
	 */
	public void setEntrancePriceSales(Long entrancePriceSales) {
		this.entrancePriceSales = entrancePriceSales;
	}

	/**
	 * @return cancellationPriceSales
	 */
	@Column("cancellation_price_sales")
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
	 * @return totalPostage
	 */
	@Column("total_postage")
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
	 * @return totalSettlementFee
	 */
	@Column("total_settlement_fee")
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
	 * @return newCustomertSales
	 */
	@Column("new_customert_sales")
	public Long getNewCustomertSales() {
		return newCustomertSales;
	}

	/**
	 * @param newCustomertSales セットする newCustomertSales
	 */
	public void setNewCustomertSales(Long newCustomertSales) {
		this.newCustomertSales = newCustomertSales;
	}

	/**
	 * @return repeatCustomertSales
	 */
	@Column("repeat_customert_sales")
	public Long getRepeatCustomertSales() {
		return repeatCustomertSales;
	}

	/**
	 * @param repeatCustomertSales セットする repeatCustomertSales
	 */
	public void setRepeatCustomertSales(Long repeatCustomertSales) {
		this.repeatCustomertSales = repeatCustomertSales;
	}

	/**
	 * @return sexFemaleCustomerSales
	 */
	@Column("sex_female_customer_sales")
	public Long getSexFemaleCustomerSales() {
		return sexFemaleCustomerSales;
	}

	/**
	 * @param sexFemaleCustomerSales セットする sexFemaleCustomerSales
	 */
	public void setSexFemaleCustomerSales(Long sexFemaleCustomerSales) {
		this.sexFemaleCustomerSales = sexFemaleCustomerSales;
	}

	/**
	 * @return sexManCustomerSales
	 */
	@Column("sex_man_customer_sales")
	public Long getSexManCustomerSales() {
		return sexManCustomerSales;
	}

	/**
	 * @param sexManCustomerSales セットする sexManCustomerSales
	 */
	public void setSexManCustomerSales(Long sexManCustomerSales) {
		this.sexManCustomerSales = sexManCustomerSales;
	}

	/**
	 * @return sexOtherCustomerSales
	 */
	@Column("sex_other_customer_sales")
	public Long getSexOtherCustomerSales() {
		return sexOtherCustomerSales;
	}

	/**
	 * @param sexOtherCustomerSales セットする sexOtherCustomerSales
	 */
	public void setSexOtherCustomerSales(Long sexOtherCustomerSales) {
		this.sexOtherCustomerSales = sexOtherCustomerSales;
	}

	/**
	 * @return beforeReceivable
	 */
	@Column("before_receivable")
	public Long getBeforeReceivable() {
		return beforeReceivable;
	}

	/**
	 * @param beforeReceivable セットする beforeReceivable
	 */
	public void setBeforeReceivable(Long beforeReceivable) {
		this.beforeReceivable = beforeReceivable;
	}

	/**
	 * @return paymentReceivable
	 */
	@Column("payment_receivable")
	public Long getPaymentReceivable() {
		return paymentReceivable;
	}

	/**
	 * @param paymentReceivable セットする paymentReceivable
	 */
	public void setPaymentReceivable(Long paymentReceivable) {
		this.paymentReceivable = paymentReceivable;
	}

	/**
	 * @return discount
	 */
	public Long getDiscount() {
		return discount;
	}

	/**
	 * @param discount セットする discount
	 */
	public void setDiscount(Long discount) {
		this.discount = discount;
	}

	/**
	 * @return discountCoupon
	 */
	@Column("discount_coupon")
	public Long getDiscountCoupon() {
		return discountCoupon;
	}

	/**
	 * @param discountCoupon セットする discountCoupon
	 */
	public void setDiscountCoupon(Long discountCoupon) {
		this.discountCoupon = discountCoupon;
	}

	/**
	 * @return discountPoint
	 */
	@Column("discount_point")
	public Long getDiscountPoint() {
		return discountPoint;
	}

	/**
	 * @param discountPoint セットする discountPoint
	 */
	public void setDiscountPoint(Long discountPoint) {
		this.discountPoint = discountPoint;
	}

	/**
	 * @return discountCompany
	 */
	@Column("discount_company")
	public Long getDiscountCompany() {
		return discountCompany;
	}

	/**
	 * @param discountCompany セットする discountCompany
	 */
	public void setDiscountCompany(Long discountCompany) {
		this.discountCompany = discountCompany;
	}

	/**
	 * @return consumptionTaxRate
	 */
	@Column("consumption_tax_rate")
	public Float getConsumptionTaxRate() {
		return consumptionTaxRate;
	}

	/**
	 * @param consumptionTaxRate セットする consumptionTaxRate
	 */
	public void setConsumptionTaxRate(Float consumptionTaxRate) {
		this.consumptionTaxRate = consumptionTaxRate;
	}

	/**
	 * @return consumptionTax
	 */
	@Column("consumption_tax")
	public Long getConsumptionTax() {
		return consumptionTax;
	}

	/**
	 * @param consumptionTax セットする consumptionTax
	 */
	public void setConsumptionTax(Long consumptionTax) {
		this.consumptionTax = consumptionTax;
	}

	/**
	 * @return totalVisitorCount
	 */
	@Column("total_visitor_count")
	public Long getTotalVisitorCount() {
		return totalVisitorCount;
	}

	/**
	 * @param totalVisitorCount セットする totalVisitorCount
	 */
	public void setTotalVisitorCount(Long totalVisitorCount) {
		this.totalVisitorCount = totalVisitorCount;
	}

	/**
	 * @return salesVisitorCount
	 */
	@Column("sales_visitor_count")
	public Long getSalesVisitorCount() {
		return salesVisitorCount;
	}

	/**
	 * @param salesVisitorCount セットする salesVisitorCount
	 */
	public void setSalesVisitorCount(Long salesVisitorCount) {
		this.salesVisitorCount = salesVisitorCount;
	}

	/**
	 * @return newCustomertCount
	 */
	@Column("new_customert_count")
	public Long getNewCustomertCount() {
		return newCustomertCount;
	}

	/**
	 * @param newCustomertCount セットする newCustomertCount
	 */
	public void setNewCustomertCount(Long newCustomertCount) {
		this.newCustomertCount = newCustomertCount;
	}

	/**
	 * @return repeatCustomertCount
	 */
	@Column("repeat_customert_count")
	public Long getRepeatCustomertCount() {
		return repeatCustomertCount;
	}

	/**
	 * @param repeatCustomertCount セットする repeatCustomertCount
	 */
	public void setRepeatCustomertCount(Long repeatCustomertCount) {
		this.repeatCustomertCount = repeatCustomertCount;
	}

	/**
	 * @return sexFemaleCount
	 */
	@Column("sex_female_count")
	public Long getSexFemaleCount() {
		return sexFemaleCount;
	}

	/**
	 * @param sexFemaleCount セットする sexFemaleCount
	 */
	public void setSexFemaleCount(Long sexFemaleCount) {
		this.sexFemaleCount = sexFemaleCount;
	}

	/**
	 * @return sexManCount
	 */
	@Column("sex_man_count")
	public Long getSexManCount() {
		return sexManCount;
	}

	/**
	 * @param sexManCount セットする sexManCount
	 */
	public void setSexManCount(Long sexManCount) {
		this.sexManCount = sexManCount;
	}

	/**
	 * @return sexOtherCount
	 */
	@Column("sex_other_count")
	public Long getSexOtherCount() {
		return sexOtherCount;
	}

	/**
	 * @param sexOtherCount セットする sexOtherCount
	 */
	public void setSexOtherCount(Long sexOtherCount) {
		this.sexOtherCount = sexOtherCount;
	}

	/**
	 * @return nominateTechCount
	 */
	@Column("nominate_tech_count")
	public Long getNominateTechCount() {
		return nominateTechCount;
	}

	/**
	 * @param nominateTechCount セットする nominateTechCount
	 */
	public void setNominateTechCount(Long nominateTechCount) {
		this.nominateTechCount = nominateTechCount;
	}

	/**
	 * @return freeTechCount
	 */
	@Column("free_tech_count")
	public Long getFreeTechCount() {
		return freeTechCount;
	}

	/**
	 * @param freeTechCount セットする freeTechCount
	 */
	public void setFreeTechCount(Long freeTechCount) {
		this.freeTechCount = freeTechCount;
	}

	/**
	 * @return storeSellCount
	 */
	@Column("store_sell_count")
	public Long getStoreSellCount() {
		return storeSellCount;
	}

	/**
	 * @param storeSellCount セットする storeSellCount
	 */
	public void setStoreSellCount(Long storeSellCount) {
		this.storeSellCount = storeSellCount;
	}

	/**
	 * @return companySalesCount
	 */
	@Column("company_sales_count")
	public Long getCompanySalesCount() {
		return companySalesCount;
	}

	/**
	 * @param companySalesCount セットする companySalesCount
	 */
	public void setCompanySalesCount(Long companySalesCount) {
		this.companySalesCount = companySalesCount;
	}

	/**
	 * @return ticketSalesCount
	 */
	@Column("ticket_sales_count")
	public Long getTicketSalesCount() {
		return ticketSalesCount;
	}

	/**
	 * @param ticketSalesCount セットする ticketSalesCount
	 */
	public void setTicketSalesCount(Long ticketSalesCount) {
		this.ticketSalesCount = ticketSalesCount;
	}

	/**
	 * @return useTicketCount
	 */
	@Column("use_ticket_count")
	public Long getUseTicketCount() {
		return useTicketCount;
	}

	/**
	 * @param useTicketCount セットする useTicketCount
	 */
	public void setUseTicketCount(Long useTicketCount) {
		this.useTicketCount = useTicketCount;
	}

	/**
	 * @return salesProceedsTaxfree
	 */
	@Column("sales_proceeds_taxfree")
	public Long getSalesProceedsTaxfree() {
		return salesProceedsTaxfree;
	}

	/**
	 * @param salesProceedsTaxfree セットする salesProceedsTaxfree
	 */
	public void setSalesProceedsTaxfree(Long salesProceedsTaxfree) {
		this.salesProceedsTaxfree = salesProceedsTaxfree;
	}

	/**
	 * @return staytimetotal
	 */
	@Column("stay_time_total")
	public Integer getStayTimeTotal() {
		return stayTimeTotal;
	}

	/**
	 * @param stayTimeTotal セットする staytimetotal
	 */
	public void setStayTimeTotal(Integer stayTimeTotal) {
		this.stayTimeTotal = stayTimeTotal;
	}

	/**
	 * @return staytimestandard
	 */
	@Column("stay_time_standard")
	public Integer getStayTimeStandard() {
		return stayTimeStandard;
	}

	/**
	 * @param stayTimeStandard セットする staytimestandard
	 */
	public void setStayTimeStandard(Integer stayTimeStandard) {
		this.stayTimeStandard = stayTimeStandard;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser セットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate セットする regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return discountCount
	 */
	@Column("discount_count")
	public Long getDiscountCount() {
		return discountCount;
	}

	/**
	 * @param discountCount セットする discountCount
	 */
	public void setDiscountCount(Long discountCount) {
		this.discountCount = discountCount;
	}

	/**
	 * @return discountCouponCount
	 */
	@Column("discount_coupon_count")
	public Long getDiscountCouponCount() {
		return discountCouponCount;
	}

	/**
	 * @param discountCouponCount セットする discountCouponCount
	 */
	public void setDiscountCouponCount(Long discountCouponCount) {
		this.discountCouponCount = discountCouponCount;
	}

	/**
	 * @return discountPointCount
	 */
	@Column("discount_point_count")
	public Long getDiscountPointCount() {
		return discountPointCount;
	}

	/**
	 * @param discountPointCount セットする discountPointCount
	 */
	public void setDiscountPointCount(Long discountPointCount) {
		this.discountPointCount = discountPointCount;
	}

	/**
	 * @return discountCompanyCount
	 */
	@Column("discount_company_count")
	public Long getDiscountCompanyCount() {
		return discountCompanyCount;
	}

	/**
	 * @param discountCompanyCount セットする discountCompanyCount
	 */
	public void setDiscountCompanyCount(Long discountCompanyCount) {
		this.discountCompanyCount = discountCompanyCount;
	}

	/**
	 * @return useTicket
	 */
	@Column("use_ticket")
	public Long getUseTicket() {
		return useTicket;
	}

	/**
	 * @param useTicket セットする useTicket
	 */
	public void setUseTicket(Long useTicket) {
		this.useTicket = useTicket;
	}

	/**
	 * @return nominateTechCashSales
	 */
	@Column("nominate_tech_cash_sales")
	public Long getNominateTechCashSales() {
		return nominateTechCashSales;
	}

	/**
	 * @param nominateTechCashSales セットする nominateTechCashSales
	 */
	public void setNominateTechCashSales(Long nominateTechCashSales) {
		this.nominateTechCashSales = nominateTechCashSales;
	}

	/**
	 * @return nominateTechCreditSales
	 */
	@Column("nominate_tech_credit_sales")
	public Long getNominateTechCreditSales() {
		return nominateTechCreditSales;
	}

	/**
	 * @param nominateTechCreditSales セットする nominateTechCreditSales
	 */
	public void setNominateTechCreditSales(Long nominateTechCreditSales) {
		this.nominateTechCreditSales = nominateTechCreditSales;
	}

	/**
	 * @return nominateTechTicketSellSales
	 */
	@Column("nominate_tech_ticket_sell_sales")
	public Long getNominateTechTicketSellSales() {
		return nominateTechTicketSellSales;
	}

	/**
	 * @param nominateTechTicketSellSales セットする nominateTechTicketSellSales
	 */
	public void setNominateTechTicketSellSales(
			Long nominateTechTicketSellSales) {
		this.nominateTechTicketSellSales = nominateTechTicketSellSales;
	}

	/**
	 * @return freeTechCashSales
	 */
	@Column("free_tech_cash_sales")
	public Long getFreeTechCashSales() {
		return freeTechCashSales;
	}

	/**
	 * @param freeTechCashSales セットする freeTechCashSales
	 */
	public void setFreeTechCashSales(Long freeTechCashSales) {
		this.freeTechCashSales = freeTechCashSales;
	}

	/**
	 * @return freeTechCreditSales
	 */
	@Column("free_tech_credit_sales")
	public Long getFreeTechCreditSales() {
		return freeTechCreditSales;
	}

	/**
	 * @param freeTechCreditSales セットする freeTechCreditSales
	 */
	public void setFreeTechCreditSales(Long freeTechCreditSales) {
		this.freeTechCreditSales = freeTechCreditSales;
	}

	/**
	 * @return freeTechTicketSellSales
	 */
	@Column("free_tech_ticket_sell_sales")
	public Long getFreeTechTicketSellSales() {
		return freeTechTicketSellSales;
	}

	/**
	 * @param freeTechTicketSellSales セットする freeTechTicketSellSales
	 */
	public void setFreeTechTicketSellSales(Long freeTechTicketSellSales) {
		this.freeTechTicketSellSales = freeTechTicketSellSales;
	}

	/**
	 * @return ticketCashSales
	 */
	@Column("ticket_cash_sales")
	public Long getTicketCashSales() {
		return ticketCashSales;
	}

	/**
	 * @param ticketCashSales セットする ticketCashSales
	 */
	public void setTicketCashSales(Long ticketCashSales) {
		this.ticketCashSales = ticketCashSales;
	}

	/**
	 * @return ticketCreditSales
	 */
	@Column("ticket_credit_sales")
	public Long getTicketCreditSales() {
		return ticketCreditSales;
	}

	/**
	 * @param ticketCreditSales セットする ticketCreditSales
	 */
	public void setTicketCreditSales(Long ticketCreditSales) {
		this.ticketCreditSales = ticketCreditSales;
	}

	/**
	 * @return ticketTicketSellSales
	 */
	@Column("ticket_ticket_sell_sales")
	public Long getTicketTicketSellSales() {
		return ticketTicketSellSales;
	}

	/**
	 * @param ticketTicketSellSales セットする ticketTicketSellSales
	 */
	public void setTicketTicketSellSales(Long ticketTicketSellSales) {
		this.ticketTicketSellSales = ticketTicketSellSales;
	}

	/**
	 * @return storeSellCashSales
	 */
	@Column("store_sell_cash_sales")
	public Long getStoreSellCashSales() {
		return storeSellCashSales;
	}

	/**
	 * @param storeSellCashSales セットする storeSellCashSales
	 */
	public void setStoreSellCashSales(Long storeSellCashSales) {
		this.storeSellCashSales = storeSellCashSales;
	}

	/**
	 * @return storeSellCreditSales
	 */
	@Column("store_sell_credit_sales")
	public Long getStoreSellCreditSales() {
		return storeSellCreditSales;
	}

	/**
	 * @param storeSellCreditSales セットする storeSellCreditSales
	 */
	public void setStoreSellCreditSales(Long storeSellCreditSales) {
		this.storeSellCreditSales = storeSellCreditSales;
	}

	/**
	 * @return storeSellTicketSellSales
	 */
	@Column("store_sell_ticket_sell_sales")
	public Long getStoreSellTicketSellSales() {
		return storeSellTicketSellSales;
	}

	/**
	 * @param storeSellTicketSellSales セットする storeSellTicketSellSales
	 */
	public void setStoreSellTicketSellSales(Long storeSellTicketSellSales) {
		this.storeSellTicketSellSales = storeSellTicketSellSales;
	}

	/**
	 * @return companyCashSales
	 */
	@Column("company_cash_sales")
	public Long getCompanyCashSales() {
		return companyCashSales;
	}

	/**
	 * @param companyCashSales セットする companyCashSales
	 */
	public void setCompanyCashSales(Long companyCashSales) {
		this.companyCashSales = companyCashSales;
	}

	/**
	 * @return companyCreditSales
	 */
	@Column("company_credit_sales")
	public Long getCompanyCreditSales() {
		return companyCreditSales;
	}

	/**
	 * @param companyCreditSales セットする companyCreditSales
	 */
	public void setCompanyCreditSales(Long companyCreditSales) {
		this.companyCreditSales = companyCreditSales;
	}

	/**
	 * @return companyTicketSellSales
	 */
	@Column("company_ticket_sell_sales")
	public Long getCompanyTicketSellSales() {
		return companyTicketSellSales;
	}

	/**
	 * @param companyTicketSellSales セットする companyTicketSellSales
	 */
	public void setCompanyTicketSellSales(Long companyTicketSellSales) {
		this.companyTicketSellSales = companyTicketSellSales;
	}

	/**
	 * @return nominateCashSales
	 */
	@Column("nominate_cash_sales")
	public Long getNominateCashSales() {
		return nominateCashSales;
	}

	/**
	 * @param nominateCashSales セットする nominateCashSales
	 */
	public void setNominateCashSales(Long nominateCashSales) {
		this.nominateCashSales = nominateCashSales;
	}

	/**
	 * @return nominateCreditSales
	 */
	@Column("nominate_credit_sales")
	public Long getNominateCreditSales() {
		return nominateCreditSales;
	}

	/**
	 * @param nominateCreditSales セットする nominateCreditSales
	 */
	public void setNominateCreditSales(Long nominateCreditSales) {
		this.nominateCreditSales = nominateCreditSales;
	}

	/**
	 * @return nominateTicketSellSales
	 */
	@Column("nominate_ticket_sell_sales")
	public Long getNominateTicketSellSales() {
		return nominateTicketSellSales;
	}

	/**
	 * @param nominateTicketSellSales セットする nominateTicketSellSales
	 */
	public void setNominateTicketSellSales(Long nominateTicketSellSales) {
		this.nominateTicketSellSales = nominateTicketSellSales;
	}

	/**
	 * @return entrancePriceCashSales
	 */
	@Column("entrance_price_cash_sales")
	public Long getEntrancePriceCashSales() {
		return entrancePriceCashSales;
	}

	/**
	 * @param entrancePriceCashSales セットする entrancePriceCashSales
	 */
	public void setEntrancePriceCashSales(Long entrancePriceCashSales) {
		this.entrancePriceCashSales = entrancePriceCashSales;
	}

	/**
	 * @return entrancePriceCreditSales
	 */
	@Column("entrance_price_credit_sales")
	public Long getEntrancePriceCreditSales() {
		return entrancePriceCreditSales;
	}

	/**
	 * @param entrancePriceCreditSales セットする entrancePriceCreditSales
	 */
	public void setEntrancePriceCreditSales(Long entrancePriceCreditSales) {
		this.entrancePriceCreditSales = entrancePriceCreditSales;
	}

	/**
	 * @return entrancePriceTicketSellSales
	 */
	@Column("entrance_price_ticket_sell_sales")
	public Long getEntrancePriceTicketSellSales() {
		return entrancePriceTicketSellSales;
	}

	/**
	 * @param entrancePriceTicketSellSales セットする entrancePriceTicketSellSales
	 */
	public void setEntrancePriceTicketSellSales(
			Long entrancePriceTicketSellSales) {
		this.entrancePriceTicketSellSales = entrancePriceTicketSellSales;
	}

	/**
	 * @return cancellationPriceCashSales
	 */
	@Column("cancellation_price_cash_sales")
	public Long getCancellationPriceCashSales() {
		return cancellationPriceCashSales;
	}

	/**
	 * @param cancellationPriceCashSales セットする cancellationPriceCashSales
	 */
	public void setCancellationPriceCashSales(Long cancellationPriceCashSales) {
		this.cancellationPriceCashSales = cancellationPriceCashSales;
	}

	/**
	 * @return cancellationPriceCreditSales
	 */
	@Column("cancellation_price_credit_sales")
	public Long getCancellationPriceCreditSales() {
		return cancellationPriceCreditSales;
	}

	/**
	 * @param cancellationPriceCreditSales セットする cancellationPriceCreditSales
	 */
	public void setCancellationPriceCreditSales(
			Long cancellationPriceCreditSales) {
		this.cancellationPriceCreditSales = cancellationPriceCreditSales;
	}

	/**
	 * @return cancellationPriceTicketSellSales
	 */
	@Column("cancellation_price_ticket_sell_sales")
	public Long getCancellationPriceTicketSellSales() {
		return cancellationPriceTicketSellSales;
	}

	/**
	 * @param cancellationPriceTicketSellSales セットする cancellationPriceTicketSellSales
	 */
	public void setCancellationPriceTicketSellSales(
			Long cancellationPriceTicketSellSales) {
		this.cancellationPriceTicketSellSales = cancellationPriceTicketSellSales;
	}

	/**
	 * @return nominateTechCashCount
	 */
	@Column("nominate_tech_cash_count")
	public Long getNominateTechCashCount() {
		return nominateTechCashCount;
	}

	/**
	 * @param nominateTechCashCount セットする nominateTechCashCount
	 */
	public void setNominateTechCashCount(Long nominateTechCashCount) {
		this.nominateTechCashCount = nominateTechCashCount;
	}

	/**
	 * @return nominateTechCreditCount
	 */
	@Column("nominate_tech_credit_count")
	public Long getNominateTechCreditCount() {
		return nominateTechCreditCount;
	}

	/**
	 * @param nominateTechCreditCount セットする nominateTechCreditCount
	 */
	public void setNominateTechCreditCount(Long nominateTechCreditCount) {
		this.nominateTechCreditCount = nominateTechCreditCount;
	}

	/**
	 * @return nominateTechTicketSellCount
	 */
	@Column("nominate_tech_ticket_sell_count")
	public Long getNominateTechTicketSellCount() {
		return nominateTechTicketSellCount;
	}

	/**
	 * @param nominateTechTicketSellCount セットする nominateTechTicketSellCount
	 */
	public void setNominateTechTicketSellCount(
			Long nominateTechTicketSellCount) {
		this.nominateTechTicketSellCount = nominateTechTicketSellCount;
	}

	/**
	 * @return freeTechCashCount
	 */
	@Column("free_tech_cash_count")
	public Long getFreeTechCashCount() {
		return freeTechCashCount;
	}

	/**
	 * @param freeTechCashCount セットする freeTechCashCount
	 */
	public void setFreeTechCashCount(Long freeTechCashCount) {
		this.freeTechCashCount = freeTechCashCount;
	}

	/**
	 * @return freeTechCreditCount
	 */
	@Column("free_tech_credit_count")
	public Long getFreeTechCreditCount() {
		return freeTechCreditCount;
	}

	/**
	 * @param freeTechCreditCount セットする freeTechCreditCount
	 */
	public void setFreeTechCreditCount(Long freeTechCreditCount) {
		this.freeTechCreditCount = freeTechCreditCount;
	}

	/**
	 * @return freeTechTicketSellCount
	 */
	@Column("free_tech_ticket_sell_count")
	public Long getFreeTechTicketSellCount() {
		return freeTechTicketSellCount;
	}

	/**
	 * @param freeTechTicketSellCount セットする freeTechTicketSellCount
	 */
	public void setFreeTechTicketSellCount(Long freeTechTicketSellCount) {
		this.freeTechTicketSellCount = freeTechTicketSellCount;
	}

	/**
	 * @return storeSellCashCount
	 */
	@Column("store_sell_cash_count")
	public Long getStoreSellCashCount() {
		return storeSellCashCount;
	}

	/**
	 * @param storeSellCashCount セットする storeSellCashCount
	 */
	public void setStoreSellCashCount(Long storeSellCashCount) {
		this.storeSellCashCount = storeSellCashCount;
	}

	/**
	 * @return storeSellCreditCount
	 */
	@Column("store_sell_credit_count")
	public Long getStoreSellCreditCount() {
		return storeSellCreditCount;
	}

	/**
	 * @param storeSellCreditCount セットする storeSellCreditCount
	 */
	public void setStoreSellCreditCount(Long storeSellCreditCount) {
		this.storeSellCreditCount = storeSellCreditCount;
	}

	/**
	 * @return storeSellTicketSellCount
	 */
	@Column("store_sell_ticket_sell_count")
	public Long getStoreSellTicketSellCount() {
		return storeSellTicketSellCount;
	}

	/**
	 * @param storeSellTicketSellCount セットする storeSellTicketSellCount
	 */
	public void setStoreSellTicketSellCount(Long storeSellTicketSellCount) {
		this.storeSellTicketSellCount = storeSellTicketSellCount;
	}

	/**
	 * @return companySalesCashCount
	 */
	@Column("company_sales_cash_count")
	public Long getCompanySalesCashCount() {
		return companySalesCashCount;
	}

	/**
	 * @param companySalesCashCount セットする companySalesCashCount
	 */
	public void setCompanySalesCashCount(Long companySalesCashCount) {
		this.companySalesCashCount = companySalesCashCount;
	}

	/**
	 * @return companySalesCreditCount
	 */
	@Column("company_sales_credit_count")
	public Long getCompanySalesCreditCount() {
		return companySalesCreditCount;
	}

	/**
	 * @param companySalesCreditCount セットする companySalesCreditCount
	 */
	public void setCompanySalesCreditCount(Long companySalesCreditCount) {
		this.companySalesCreditCount = companySalesCreditCount;
	}

	/**
	 * @return companySalesTicketSellCount
	 */
	@Column("company_sales_ticket_sell_count")
	public Long getCompanySalesTicketSellCount() {
		return companySalesTicketSellCount;
	}

	/**
	 * @param companySalesTicketSellCount セットする companySalesTicketSellCount
	 */
	public void setCompanySalesTicketSellCount(
			Long companySalesTicketSellCount) {
		this.companySalesTicketSellCount = companySalesTicketSellCount;
	}

	/**
	 * @return discountAll
	 */
	@Column("discount_all")
	public Long getDiscountAll() {
		return discountAll;
	}

	/**
	 * @param discountAll セットする discountAll
	 */
	public void setDiscountAll(Long discountAll) {
		this.discountAll = discountAll;
	}

	/**
	 * @return discountAllCount
	 */
	@Column("discount_all_count")
	public Long getDiscountAllCount() {
		return discountAllCount;
	}

	/**
	 * @param discountAllCount セットする discountAllCount
	 */
	public void setDiscountAllCount(Long discountAllCount) {
		this.discountAllCount = discountAllCount;
	}

	/**
	 * @return techDiscount
	 */
	@Column("tech_discount")
	public Long getTechDiscount() {
		return techDiscount;
	}

	/**
	 * @param techDiscount セットする techDiscount
	 */
	public void setTechDiscount(Long techDiscount) {
		this.techDiscount = techDiscount;
	}

	/**
	 * @return storeSellDiscount
	 */
	@Column("store_sell_discount")
	public Long getStoreSellDiscount() {
		return storeSellDiscount;
	}

	/**
	 * @param storeSellDiscount セットする storeSellDiscount
	 */
	public void setStoreSellDiscount(Long storeSellDiscount) {
		this.storeSellDiscount = storeSellDiscount;
	}

	/**
	 * @return ticketDiscount
	 */
	@Column("ticket_discount")
	public Long getTicketDiscount() {
		return ticketDiscount;
	}

	/**
	 * @param ticketDiscount セットする ticketDiscount
	 */
	public void setTicketDiscount(Long ticketDiscount) {
		this.ticketDiscount = ticketDiscount;
	}

	/**
	 * @return techDiscountCoupon
	 */
	@Column("tech_discount_coupon")
	public Long getTechDiscountCoupon() {
		return techDiscountCoupon;
	}

	/**
	 * @param techDiscountCoupon セットする techDiscountCoupon
	 */
	public void setTechDiscountCoupon(Long techDiscountCoupon) {
		this.techDiscountCoupon = techDiscountCoupon;
	}

	/**
	 * @return storeSellDiscountCoupon
	 */
	@Column("store_sell_discount_coupon")
	public Long getStoreSellDiscountCoupon() {
		return storeSellDiscountCoupon;
	}

	/**
	 * @param storeSellDiscountCoupon セットする storeSellDiscountCoupon
	 */
	public void setStoreSellDiscountCoupon(Long storeSellDiscountCoupon) {
		this.storeSellDiscountCoupon = storeSellDiscountCoupon;
	}

	/**
	 * @return ticketDiscountCoupon
	 */
	@Column("ticket_discount_coupon")
	public Long getTicketDiscountCoupon() {
		return ticketDiscountCoupon;
	}

	/**
	 * @param ticketDiscountCoupon セットする ticketDiscountCoupon
	 */
	public void setTicketDiscountCoupon(Long ticketDiscountCoupon) {
		this.ticketDiscountCoupon = ticketDiscountCoupon;
	}

	// 店舗売上集計表値取得
	public Long getGijutsuUriage() {
		return nominateTechSales + freeTechSales + ticketSales;
	}

	public Long getGijutsuKyakusu() {
		return nominateTechCount+ freeTechCount+ ticketSalesCount;
	}

	public Long getTenpanUriage() {
		return storeSellSales+ companySales;
	}

	public Long getTenpanKyakusu() {
		return storeSellCount+ companySalesCount;
	}

	/**
	 * @return nominateTechSalesTax
	 */
	@Column("nominate_tech_sales_tax")
	public Integer getNominateTechSalesTax() {
		return nominateTechSalesTax;
	}

	/**
	 * @param nominateTechSalesTax セットする nominateTechSalesTax
	 */
	public void setNominateTechSalesTax(Integer nominateTechSalesTax) {
		this.nominateTechSalesTax = nominateTechSalesTax;
	}

	/**
	 * @return freeTechSalesTax
	 */
	@Column("free_tech_sales_tax")
	public Integer getFreeTechSalesTax() {
		return freeTechSalesTax;
	}

	/**
	 * @param freeTechSalesTax セットする freeTechSalesTax
	 */
	public void setFreeTechSalesTax(Integer freeTechSalesTax) {
		this.freeTechSalesTax = freeTechSalesTax;
	}

	/**
	 * @return ticketSalesTax
	 */
	@Column("ticket_sales_tax")
	public Integer getTicketSalesTax() {
		return ticketSalesTax;
	}

	/**
	 * @param ticketSalesTax セットする ticketSalesTax
	 */
	public void setTicketSalesTax(Integer ticketSalesTax) {
		this.ticketSalesTax = ticketSalesTax;
	}

	/**
	 * @return storeSellSalesTax
	 */
	@Column("store_sell_sales_tax")
	public Integer getStoreSellSalesTax() {
		return storeSellSalesTax;
	}

	/**
	 * @param storeSellSalesTax セットする storeSellSalesTax
	 */
	public void setStoreSellSalesTax(Integer storeSellSalesTax) {
		this.storeSellSalesTax = storeSellSalesTax;
	}

	/**
	 * @return companySalesTax
	 */
	@Column("company_sales_tax")
	public Integer getCompanySalesTax() {
		return companySalesTax;
	}

	/**
	 * @param companySalesTax セットする companySalesTax
	 */
	public void setCompanySalesTax(Integer companySalesTax) {
		this.companySalesTax = companySalesTax;
	}

	/**
	 * @return nominateSalesTax
	 */
	@Column("nominate_sales_tax")
	public Integer getNominateSalesTax() {
		return nominateSalesTax;
	}

	/**
	 * @param nominateSalesTax セットする nominateSalesTax
	 */
	public void setNominateSalesTax(Integer nominateSalesTax) {
		this.nominateSalesTax = nominateSalesTax;
	}

	/**
	 * @return entrancePriceSalesTax
	 */
	@Column("entrance_price_sales_tax")
	public Integer getEntrancePriceSalesTax() {
		return entrancePriceSalesTax;
	}

	/**
	 * @param entrancePriceSalesTax セットする entrancePriceSalesTax
	 */
	public void setEntrancePriceSalesTax(Integer entrancePriceSalesTax) {
		this.entrancePriceSalesTax = entrancePriceSalesTax;
	}

	/**
	 * @return cancellationPriceSalesTax
	 */
	@Column("cancellation_price_sales_tax")
	public Integer getCancellationPriceSalesTax() {
		return cancellationPriceSalesTax;
	}

	/**
	 * @param cancellationPriceSalesTax セットする cancellationPriceSalesTax
	 */
	public void setCancellationPriceSalesTax(Integer cancellationPriceSalesTax) {
		this.cancellationPriceSalesTax = cancellationPriceSalesTax;
	}

	/**
	 * @return newCustomertSalesTax
	 */
	@Column("new_customert_sales_tax")
	public Integer getNewCustomertSalesTax() {
		return newCustomertSalesTax;
	}

	/**
	 * @param newCustomertSalesTax セットする newCustomertSalesTax
	 */
	public void setNewCustomertSalesTax(Integer newCustomertSalesTax) {
		this.newCustomertSalesTax = newCustomertSalesTax;
	}

	/**
	 * @return repeatCustomertSalesTax
	 */
	@Column("repeat_customert_sales_tax")
	public Integer getRepeatCustomertSalesTax() {
		return repeatCustomertSalesTax;
	}

	/**
	 * @param repeatCustomertSalesTax セットする repeatCustomertSalesTax
	 */
	public void setRepeatCustomertSalesTax(Integer repeatCustomertSalesTax) {
		this.repeatCustomertSalesTax = repeatCustomertSalesTax;
	}

	/**
	 * @return sexFemaleCustomerSalesTax
	 */
	@Column("sex_female_customer_sales_tax")
	public Integer getSexFemaleCustomerSalesTax() {
		return sexFemaleCustomerSalesTax;
	}

	/**
	 * @param sexFemaleCustomerSalesTax セットする sexFemaleCustomerSalesTax
	 */
	public void setSexFemaleCustomerSalesTax(Integer sexFemaleCustomerSalesTax) {
		this.sexFemaleCustomerSalesTax = sexFemaleCustomerSalesTax;
	}

	/**
	 * @return sexManCustomerSalesTax
	 */
	@Column("sex_man_customer_sales_tax")
	public Integer getSexManCustomerSalesTax() {
		return sexManCustomerSalesTax;
	}

	/**
	 * @param sexManCustomerSalesTax セットする sexManCustomerSalesTax
	 */
	public void setSexManCustomerSalesTax(Integer sexManCustomerSalesTax) {
		this.sexManCustomerSalesTax = sexManCustomerSalesTax;
	}

	/**
	 * @return sexOtherCustomerSalesTax
	 */
	@Column("sex_other_customer_sales_tax")
	public Integer getSexOtherCustomerSalesTax() {
		return sexOtherCustomerSalesTax;
	}

	/**
	 * @param sexOtherCustomerSalesTax セットする sexOtherCustomerSalesTax
	 */
	public void setSexOtherCustomerSalesTax(Integer sexOtherCustomerSalesTax) {
		this.sexOtherCustomerSalesTax = sexOtherCustomerSalesTax;
	}

	/**
	 * @return inConsumptionTax
	 */
	@Column("in_consumption_tax")
	public Integer getInConsumptionTax() {
		return inConsumptionTax;
	}

	/**
	 * @param inConsumptionTax セットする inConsumptionTax
	 */
	public void setInConsumptionTax(Integer inConsumptionTax) {
		this.inConsumptionTax = inConsumptionTax;
	}

	/**
	 * @return outConsumptionTax
	 */
	@Column("out_consumption_tax")
	public Integer getOutConsumptionTax() {
		return outConsumptionTax;
	}

	/**
	 * @param outConsumptionTax セットする outConsumptionTax
	 */
	public void setOutConsumptionTax(Integer outConsumptionTax) {
		this.outConsumptionTax = outConsumptionTax;
	}

	/**
	 * @return discountKokyakuMileage
	 */
	@Column("discount_kokyaku_mileage")
	public Long getDiscountKokyakuMileage() {
		return discountKokyakuMileage;
	}

	/**
	 * @param discountKokyakuMileage セットする discountKokyakuMileage
	 */
	public void setDiscountKokyakuMileage(Long discountKokyakuMileage) {
		this.discountKokyakuMileage = discountKokyakuMileage;
	}

	/**
	 * @return discountKokyakuMileageCount
	 */
	@Column("discount_kokyaku_mileage_count")
	public Long getDiscountKokyakuMileageCount() {
		return discountKokyakuMileageCount;
	}

	/**
	 * @param discountKokyakuMileageCount セットする discountKokyakuMileageCount
	 */
	public void setDiscountKokyakuMileageCount(Long discountKokyakuMileageCount) {
		this.discountKokyakuMileageCount = discountKokyakuMileageCount;
	}

	/**
	 * @return techTicketSellCount
	 */
	public Long getTechTicketSellCount() {
		return techTicketSellCount;
	}

	/**
	 * @param techTicketSellCount セットする techTicketSellCount
	 */
	public void setTechTicketSellCount(Long techTicketSellCount) {
		this.techTicketSellCount = techTicketSellCount;
	}

	/**
	 * @return cashSalesTax
	 */
	@Column("cash_sales_tax")
	public Integer getCashSalesTax() {
		return cashSalesTax;
	}

	/**
	 * @param cashSalesTax セットする cashSalesTax
	 */
	public void setCashSalesTax(Integer cashSalesTax) {
		this.cashSalesTax = cashSalesTax;
	}

	/**
	 * @return creditSalesTax
	 */
	@Column("credit_sales_tax")
	public Integer getCreditSalesTax() {
		return creditSalesTax;
	}

	/**
	 * @param creditSalesTax セットする creditSalesTax
	 */
	public void setCreditSalesTax(Integer creditSalesTax) {
		this.creditSalesTax = creditSalesTax;
	}

	/**
	 * @return ticketSellSalesTax
	 */
	@Column("ticket_sell_sales_tax")
	public Integer getTicketSellSalesTax() {
		return ticketSellSalesTax;
	}

	/**
	 * @param ticketSellSalesTax セットする ticketSellSalesTax
	 */
	public void setTicketSellSalesTax(Integer ticketSellSalesTax) {
		this.ticketSellSalesTax = ticketSellSalesTax;
	}

	/**
	 * @return paymentReceivableTax
	 */
	@Column("payment_receivable_tax")
	public Integer getPaymentReceivableTax() {
		return paymentReceivableTax;
	}

	/**
	 * @param paymentReceivableTax セットする paymentReceivableTax
	 */
	public void setPaymentReceivableTax(Integer paymentReceivableTax) {
		this.paymentReceivableTax = paymentReceivableTax;
	}

	/**
	 * @return receivableSales
	 */
	@Column("receivable_sales")
	public Long getReceivableSales() {
		return receivableSales;
	}

	/**
	 * @param receivableSales セットする receivableSales
	 */
	public void setReceivableSales(Long receivableSales) {
		this.receivableSales = receivableSales;
	}

	/**
	 * @return receivableSalesTax
	 */
	@Column("receivable_sales_tax")
	public Integer getReceivableSalesTax() {
		return receivableSalesTax;
	}

	/**
	 * @param receivableSalesTax セットする receivableSalesTax
	 */
	public void setReceivableSalesTax(Integer receivableSalesTax) {
		this.receivableSalesTax = receivableSalesTax;
	}

	/**
	 * @return monthlyFlg
	 */
	public boolean isMonthlyFlg() {
		return monthlyFlg;
	}

	/**
	 * @param monthlyFlg セットする monthlyFlg
	 */
	public void setMonthlyFlg(boolean monthlyFlg) {
		this.monthlyFlg = monthlyFlg;
	}

	/**
	 * @return cancelCount
	 */
	@Column("cancel_count")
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
	 * @return againCount
	 */
	@Column("again_count")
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
	 * @return kokyakuRegistCountOfLm
	 */
	@Column("kokyaku_regist_count_of_lm")
	public Integer getKokyakuRegistCountOfLm() {
		return kokyakuRegistCountOfLm;
	}

	/**
	 * @param kokyakuRegistCountOfLm セットする kokyakuRegistCountOfLm
	 */
	public void setKokyakuRegistCountOfLm(Integer kokyakuRegistCountOfLm) {
		this.kokyakuRegistCountOfLm = kokyakuRegistCountOfLm;
	}

	/**
	 * @return mailRegistCount
	 */
	@Column("mail_regist_count")
	public Integer getMailRegistCount() {
		return mailRegistCount;
	}

	/**
	 * @param mailRegistCount セットする mailRegistCount
	 */
	public void setMailRegistCount(Integer mailRegistCount) {
		this.mailRegistCount = mailRegistCount;
	}

	/**
	 * @param kokyakuRegistSummaryOfLm セットする kokyakuRegistSummaryOfLm
	 */
	@Column("kokyaku_regist_sum_of_lm")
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
	@Column("mail_regist_summary")
	public void setMailRegistSummary(Integer mailRegistSummary) {
		this.mailRegistSummary = mailRegistSummary;
	}

	/**
	 * @return mailRegistSummary
	 */
	public Integer getMailRegistSummary() {
		return mailRegistSummary;
	}
}
