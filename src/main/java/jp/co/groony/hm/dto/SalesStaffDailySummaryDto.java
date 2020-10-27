package jp.co.groony.hm.dto;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.FieldPosition;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日別担当別売上集計DTO
 * @author kakuta
 */
/**
 * @author s.miki
 *
 */
/**
 * @author s.miki
 *
 */
@Bean(table="sales_staff_daily_summary")
public class SalesStaffDailySummaryDto {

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
	 * 施術担当者ID
	 */
	private String haUserId;
	/**
	 * ユーザグループ
	 */
	private Integer haUserGroup;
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
	 * チャージチケット利用額
	 */
	private Long chargeTicketsUsed;
	/**
	 * コースチケット利用額
	 */
	private Long courseTicketsUsed;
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
	 * 売掛金
	 */
	private Long receivable;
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
	 * POSクーポンチケット割引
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
	 * 総来店客数
	 */
	private Long totalVisitorCount;
	/**
	 * 売上客数
	 */
	private Long salesVisitorCount;
	/**
	 * 技術売上(チケット込み)(客数)
	 */
	private Long techTicketSellCount;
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
	 * チケット販売客数(客数)
	 */
	private Long ticketSalesCount;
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
	 * 次回予約受付数
	 */
	private Long nextReserveCount;
	/**
	 * 会計済予約受付数
	 */
	private Long completedReserveCount;
	/**
	 * お客様滞在時間合計
	 */
	private Long stayTimeTotal;
	/**
	 * 施術目安時間合計
	 */
	private Long stayTimeStandard;
	/**
	 * スコア
	 */
	private Float workPointTotal;
	/**
	 * 主担当者数
	 */
	private Long mainTantouCount;
	/**
	 * 指名客数
	 */
	private Long nominateCount;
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
	 * 総売上消費税額
	 */
	private Long totalSalesTax;
	/**
	 * チケット販売売上消費税額
	 */
	private Long ticketSalesTax;
	/**
	 * 指名技術売上（チケット別）消費税額
	 */
	private Long nominateTechSalesTax;
	/**
	 * フリー技術売上（チケット別）消費税額
	 */
	private Long freeTechSalesTax;
	/**
	 * 店販売上（社販抜き）消費税額
	 */
	private Long storeSellSalesTax;
	/**
	 * 社販売上消費税額
	 */
	private Long companySalesTax;
	/**
	 * 指名料売上消費税額
	 */
	private Long nominateSalesTax;
	/**
	 * 入会金売上消費税額
	 */
	private Long entrancePriceSalesTax;
	/**
	 * 解約料売上消費税額
	 */
	private Long cancellationPriceSalesTax;

	/**
	 * 男性客売上
	 */
	private Long manSales;

	/**
	 * 男性客数
	 */
	private Long manCount;

	/**
	 * 男性客売上消費税
	 */
	private Long manSalesTax;

	/**
	 * 女性客売上
	 */
	private Long womanSales;

	/**
	 * 女性客数
	 */
	private Long womanCount;

	/**
	 * 女性客売上消費税
	 */
	private Long womanSalesTax;

	/**
	 * 性別不明客売上
	 */
	private Long otherSales;

	/**
	 * 性別不明客数
	 */
	private Long otherCount;

	/**
	 * 性別不明客売上消費税
	 */
	private Long otherSalesTax;

	/**
	 * 新規客売上
	 */
	private Long visitFirstSales;

	/**
	 * 新規客数
	 */
	private Long visitFirstCount;

	/**
	 * 新規客売上消費税
	 */
	private Long visitFirstSalesTax;

	/**
	 * 再来店客売上
	 */
	private Long visitSecondSales;

	/**
	 * 再来店客数
	 */
	private Long visitSecondCount;

	/**
	 * 再来店客売上消費税
	 */
	private Long visitSecondSalesTax;

	/**
	 * 固定客売上
	 */
	private Long visitFixSales;

	/**
	 * 固定客数
	 */
	private Long visitFixCount;

	/**
	 * 固定客売上消費税
	 */
	private Long visitFixSalesTax;

	/**
	 * ごぶさた客売上
	 */
	private Long visitSilenceSales;

	/**
	 * ごぶさた客数
	 */
	private Long visitSilenceCount;

	/**
	 * ごぶさた客売上消費税
	 */
	private Long visitSilenceSalesTax;

//	/**
//	 * 売上客数
//	 */
//	private Long pastTotalVisitorCount;
//
//	/**
//	 * 売上客数
//	 */
//	private Long pastSalesVisitorCount;
//
//	/**
//	 * 指名客数
//	 */
//	private Long pastNominateCount;

	/**
	 * フリー客数
	 */
	private Long pastFreeCount;

//	/**
//	 * 男性客数
//	 */
//	private Long pastMaleCount;
//
//	/**
//	 * 女性客数
//	 */
//	private Long pastFemaleCount;
//
//	/**
//	 * 性別不明客数
//	 */
//	private Long pastOtherCount;

	/**
	 * 実働時間（分）
	 */
	private Integer workTime;

	/**
	 * 施術時間（分）
	 */
	private Integer workingMins;

	/**
	 * 施術時間（分）
	 */
	private Integer workingCount;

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
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId セットする haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @param haUserGroup セットする haUserGroup
	 */
	public void setHaUserGroup(Integer haUserGroup) {
		this.haUserGroup = haUserGroup;
	}

	/**
	 * @return haUserGroup
	 */
	@Column("ha_user_group")
	public Integer getHaUserGroup() {
		return haUserGroup;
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
	public void setNominateTechTicketSellSales(Long nominateTechTicketSellSales) {
		this.nominateTechTicketSellSales = nominateTechTicketSellSales;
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
	 * @return receivable
	 */
	public Long getReceivable() {
		return receivable;
	}

	/**
	 * @param receivable セットする receivable
	 */
	public void setReceivable(Long receivable) {
		this.receivable = receivable;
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
	 * @return techTicketSellCount
	 */
	@Column("tech_ticket_sell_count")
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
	public void setNominateTechTicketSellCount(Long nominateTechTicketSellCount) {
		this.nominateTechTicketSellCount = nominateTechTicketSellCount;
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
	public void setCompanySalesTicketSellCount(Long companySalesTicketSellCount) {
		this.companySalesTicketSellCount = companySalesTicketSellCount;
	}

	/**
	 * @return nextReserveCount
	 */
	@Column("next_reserve_count")
	public Long getNextReserveCount() {
		return nextReserveCount;
	}

	/**
	 * @param nextReserveCount セットする nextReserveCount
	 */
	public void setNextReserveCount(Long nextReserveCount) {
		this.nextReserveCount = nextReserveCount;
	}

	/**
	 * @return staytimetotal
	 */
	@Column("stay_time_total")
	public Long getStayTimeTotal() {
		return stayTimeTotal;
	}

	/**
	 * @param stayTimeTotal セットする staytimetotal
	 */
	public void setStayTimeTotal(Long stayTimeTotal) {
		this.stayTimeTotal = stayTimeTotal;
	}

	/**
	 * @return staytimestandard
	 */
	@Column("stay_time_standard")
	public Long getStayTimeStandard() {
		return stayTimeStandard;
	}

	/**
	 * @param stayTimeStandard セットする staytimestandard
	 */
	public void setStayTimeStandard(Long stayTimeStandard) {
		this.stayTimeStandard = stayTimeStandard;
	}

	/**
	 * @return workPointTotal
	 */
	@Column("work_point_total")
	public Float getWorkPointTotal() {
		return workPointTotal;
	}

	/**
	 * @param workPointTotal セットする workPointTotal
	 */
	public void setWorkPointTotal(Float workPointTotal) {
		this.workPointTotal = workPointTotal;
	}

	/**
	 * @return mainTantouCount
	 */
	public Long getMainTantouCount() {
		return mainTantouCount;
	}

	/**
	 * @param mainTantouCount セットする mainTantouCount
	 */
	public void setMainTantouCount(Long mainTantouCount) {
		this.mainTantouCount = mainTantouCount;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @param ticketSalesCount セットする ticketSalesCount
	 */
	public void setTicketSalesCount(Long ticketSalesCount) {
		this.ticketSalesCount = ticketSalesCount;
	}

	/**
	 * @return ticketSalesCount
	 */
	public Long getTicketSalesCount() {
		return ticketSalesCount;
	}

	/**
	 * @return totalSalesTax
	 */
	@Column("total_sales_tax")
	public Long getTotalSalesTax() {
		return totalSalesTax;
	}

	/**
	 * @param totalSalesTax セットする totalSalesTax
	 */
	public void setTotalSalesTax(Long totalSalesTax) {
		this.totalSalesTax = totalSalesTax;
	}

	/**
	 * @return ticketSalesTax
	 */
	@Column("ticket_sales_tax")
	public Long getTicketSalesTax() {
		return ticketSalesTax;
	}

	/**
	 * @param ticketSalesTax セットする ticketSalesTax
	 */
	public void setTicketSalesTax(Long ticketSalesTax) {
		this.ticketSalesTax = ticketSalesTax;
	}

	/**
	 * @return nominateTechSalesTax
	 */
	@Column("nominate_tech_sales_tax")
	public Long getNominateTechSalesTax() {
		return nominateTechSalesTax;
	}

	/**
	 * @param nominateTechSalesTax セットする nominateTechSalesTax
	 */
	public void setNominateTechSalesTax(Long nominateTechSalesTax) {
		this.nominateTechSalesTax = nominateTechSalesTax;
	}

	/**
	 * @return freeTechSalesTax
	 */
	@Column("free_tech_sales_tax")
	public Long getFreeTechSalesTax() {
		return freeTechSalesTax;
	}

	/**
	 * @param freeTechSalesTax セットする freeTechSalesTax
	 */
	public void setFreeTechSalesTax(Long freeTechSalesTax) {
		this.freeTechSalesTax = freeTechSalesTax;
	}

	/**
	 * @return storeSellSalesTax
	 */
	@Column("store_sell_sales_tax")
	public Long getStoreSellSalesTax() {
		return storeSellSalesTax;
	}

	/**
	 * @param storeSellSalesTax セットする storeSellSalesTax
	 */
	public void setStoreSellSalesTax(Long storeSellSalesTax) {
		this.storeSellSalesTax = storeSellSalesTax;
	}

	/**
	 * @return companySalesTax
	 */
	@Column("company_sales_tax")
	public Long getCompanySalesTax() {
		return companySalesTax;
	}

	/**
	 * @param companySalesTax セットする companySalesTax
	 */
	public void setCompanySalesTax(Long companySalesTax) {
		this.companySalesTax = companySalesTax;
	}

	/**
	 * @return nominateSalesTax
	 */
	@Column("nominate_sales_tax")
	public Long getNominateSalesTax() {
		return nominateSalesTax;
	}

	/**
	 * @param nominateSalesTax セットする nominateSalesTax
	 */
	public void setNominateSalesTax(Long nominateSalesTax) {
		this.nominateSalesTax = nominateSalesTax;
	}

	/**
	 * @return entrancePriceSalesTax
	 */
	@Column("entrance_price_sales_tax")
	public Long getEntrancePriceSalesTax() {
		return entrancePriceSalesTax;
	}

	/**
	 * @param entrancePriceSalesTax セットする entrancePriceSalesTax
	 */
	public void setEntrancePriceSalesTax(Long entrancePriceSalesTax) {
		this.entrancePriceSalesTax = entrancePriceSalesTax;
	}

	/**
	 * @return cancellationPriceSalesTax
	 */
	@Column("cancellation_price_sales_tax")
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
	 * @return nominateCount
	 */
	public Long getNominateCount() {
		return nominateCount;
	}

	/**
	 * @param nominateCount セットする nominateCount
	 */
	public void setNominateCount(Long nominateCount) {
		this.nominateCount = nominateCount;
	}

	/**
	 * @return manSales
	 */
	@Column("man_sales")
	public Long getManSales() {
		return manSales;
	}

	/**
	 * @param manSales セットする manSales
	 */
	public void setManSales(Long manSales) {
		this.manSales = manSales;
	}

	/**
	 * @return manCount
	 */
	@Column("man_count")
	public Long getManCount() {
		return manCount;
	}

	/**
	 * @param manCount セットする manCount
	 */
	public void setManCount(Long manCount) {
		this.manCount = manCount;
	}

	/**
	 * @return manSalesTax
	 */
	@Column("man_sales_tax")
	public Long getManSalesTax() {
		return manSalesTax;
	}

	/**
	 * @param manSalesTax セットする manSalesTax
	 */
	public void setManSalesTax(Long manSalesTax) {
		this.manSalesTax = manSalesTax;
	}

	/**
	 * @return womanSales
	 */
	@Column("woman_sales")
	public Long getWomanSales() {
		return womanSales;
	}

	/**
	 * @param womanSales セットする womanSales
	 */
	public void setWomanSales(Long womanSales) {
		this.womanSales = womanSales;
	}

	/**
	 * @return womanCount
	 */
	@Column("woman_count")
	public Long getWomanCount() {
		return womanCount;
	}

	/**
	 * @param womanCount セットする womanCount
	 */
	public void setWomanCount(Long womanCount) {
		this.womanCount = womanCount;
	}

	/**
	 * @return womanSalesTax
	 */
	@Column("woman_sales_tax")
	public Long getWomanSalesTax() {
		return womanSalesTax;
	}

	/**
	 * @param womanSalesTax セットする womanSalesTax
	 */
	public void setWomanSalesTax(Long womanSalesTax) {
		this.womanSalesTax = womanSalesTax;
	}

	/**
	 * @return otherSales
	 */
	@Column("other_sales")
	public Long getOtherSales() {
		return otherSales;
	}

	/**
	 * @param otherSales セットする otherSales
	 */
	public void setOtherSales(Long otherSales) {
		this.otherSales = otherSales;
	}

	/**
	 * @return otherCount
	 */
	@Column("other_count")
	public Long getOtherCount() {
		return otherCount;
	}

	/**
	 * @param otherCount セットする otherCount
	 */
	public void setOtherCount(Long otherCount) {
		this.otherCount = otherCount;
	}

	/**
	 * @return otherSalesTax
	 */
	@Column("other_sales_tax")
	public Long getOtherSalesTax() {
		return otherSalesTax;
	}

	/**
	 * @param otherSalesTax セットする otherSalesTax
	 */
	public void setOtherSalesTax(Long otherSalesTax) {
		this.otherSalesTax = otherSalesTax;
	}

	/**
	 * @return visitFirstSales
	 */
	@Column("visit_first_sales")
	public Long getVisitFirstSales() {
		return visitFirstSales;
	}

	/**
	 * @param visitFirstSales セットする visitFirstSales
	 */
	public void setVisitFirstSales(Long visitFirstSales) {
		this.visitFirstSales = visitFirstSales;
	}

	/**
	 * @return visitFirstCount
	 */
	@Column("visit_first_count")
	public Long getVisitFirstCount() {
		return visitFirstCount;
	}

	/**
	 * @param visitFirstCount セットする visitFirstCount
	 */
	public void setVisitFirstCount(Long visitFirstCount) {
		this.visitFirstCount = visitFirstCount;
	}

	/**
	 * @return visitFirstSalesTax
	 */
	@Column("visit_first_sales_tax")
	public Long getVisitFirstSalesTax() {
		return visitFirstSalesTax;
	}

	/**
	 * @param visitFirstSalesTax セットする visitFirstSalesTax
	 */
	public void setVisitFirstSalesTax(Long visitFirstSalesTax) {
		this.visitFirstSalesTax = visitFirstSalesTax;
	}

	/**
	 * @return visitSecondSales
	 */
	@Column("visit_second_sales")
	public Long getVisitSecondSales() {
		return visitSecondSales;
	}

	/**
	 * @param visitSecondSales セットする visitSecondSales
	 */
	public void setVisitSecondSales(Long visitSecondSales) {
		this.visitSecondSales = visitSecondSales;
	}

	/**
	 * @return visitSecondCount
	 */
	@Column("visit_second_count")
	public Long getVisitSecondCount() {
		return visitSecondCount;
	}

	/**
	 * @param visitSecondCount セットする visitSecondCount
	 */
	public void setVisitSecondCount(Long visitSecondCount) {
		this.visitSecondCount = visitSecondCount;
	}

	/**
	 * @return visitSecondSalesTax
	 */
	@Column("visit_second_sales_tax")
	public Long getVisitSecondSalesTax() {
		return visitSecondSalesTax;
	}

	/**
	 * @param visitSecondSalesTax セットする visitSecondSalesTax
	 */
	public void setVisitSecondSalesTax(Long visitSecondSalesTax) {
		this.visitSecondSalesTax = visitSecondSalesTax;
	}

	/**
	 * @return visitFixSales
	 */
	@Column("visit_fix_sales")
	public Long getVisitFixSales() {
		return visitFixSales;
	}

	/**
	 * @param visitFixSales セットする visitFixSales
	 */
	public void setVisitFixSales(Long visitFixSales) {
		this.visitFixSales = visitFixSales;
	}

	/**
	 * @return visitFixCount
	 */
	@Column("visit_fix_count")
	public Long getVisitFixCount() {
		return visitFixCount;
	}

	/**
	 * @param visitFixCount セットする visitFixCount
	 */
	public void setVisitFixCount(Long visitFixCount) {
		this.visitFixCount = visitFixCount;
	}

	/**
	 * @return visitFixSalesTax
	 */
	@Column("visit_fix_sales_tax")
	public Long getVisitFixSalesTax() {
		return visitFixSalesTax;
	}

	/**
	 * @param visitFixSalesTax セットする visitFixSalesTax
	 */
	public void setVisitFixSalesTax(Long visitFixSalesTax) {
		this.visitFixSalesTax = visitFixSalesTax;
	}

	/**
	 * @return visitSilenceSales
	 */
	@Column("visit_silence_sales")
	public Long getVisitSilenceSales() {
		return visitSilenceSales;
	}

	/**
	 * @param visitSilenceSales セットする visitSilenceSales
	 */
	public void setVisitSilenceSales(Long visitSilenceSales) {
		this.visitSilenceSales = visitSilenceSales;
	}

	/**
	 * @return visitSilenceCount
	 */
	@Column("visit_silence_count")
	public Long getVisitSilenceCount() {
		return visitSilenceCount;
	}

	/**
	 * @param visitSilenceCount セットする visitSilenceCount
	 */
	public void setVisitSilenceCount(Long visitSilenceCount) {
		this.visitSilenceCount = visitSilenceCount;
	}

	/**
	 * @return visitSilenceSalesTax
	 */
	@Column("visit_silence_sales_tax")
	public Long getVisitSilenceSalesTax() {
		return visitSilenceSalesTax;
	}

	/**
	 * @param visitSilenceSalesTax セットする visitSilenceSalesTax
	 */
	public void setVisitSilenceSalesTax(Long visitSilenceSalesTax) {
		this.visitSilenceSalesTax = visitSilenceSalesTax;
	}

	/**
	 * @return completedReserveCount
	 */
	@Column("completed_reserve_count")
	public Long getCompletedReserveCount() {
		return completedReserveCount;
	}

	/**
	 * @param completedReserveCount セットする completedReserveCount
	 */
	public void setCompletedReserveCount(Long completedReserveCount) {
		this.completedReserveCount = completedReserveCount;
	}

	/**
	 * @return nextReservePercentDisp
	 */
	public String getNextReservePercentDisp() {
		if (nextReserveCount == null || completedReserveCount == null || completedReserveCount == 0) {
			return "0.0";
		}
		return roundHalfUp(String.valueOf(new BigDecimal(nextReserveCount).divide(new BigDecimal(completedReserveCount), 3, RoundingMode.HALF_UP).multiply(new BigDecimal(100)).floatValue()), 1);
	}

	/**
	 * 小数点以下の指定桁数で四捨五入し文字列変換する
	 * @param val 数値
	 * @param fraction 表示する小数点以下の桁数
	 * @return
	 */
    private String roundHalfUp(String val,int fraction){

		String pattern;

		pattern = "0.0";

		double dblVar = Double.parseDouble(val);

		StringBuffer sb = new StringBuffer();
		FieldPosition fp = new FieldPosition(DecimalFormat.INTEGER_FIELD);
		DecimalFormat df = new DecimalFormat(pattern);
		df.setMaximumFractionDigits(fraction);

		// 四捨五入
		dblVar = new BigDecimal(String.valueOf(dblVar)).setScale(fraction,BigDecimal.ROUND_HALF_UP).floatValue();

		sb = df.format(dblVar, sb, fp);

		return sb.toString();
	}

	/**
	 * @return chargeTicketsUsed
	 */
	@Column("charge_tickets_used")
	public Long getChargeTicketsUsed() {
		return chargeTicketsUsed;
	}

	/**
	 * @param chargeTicketsUsed セットする chargeTicketsUsed
	 */
	public void setChargeTicketsUsed(Long chargeTicketsUsed) {
		this.chargeTicketsUsed = chargeTicketsUsed;
	}

	/**
	 * @return courseTicketsUsed
	 */
	@Column("course_tickets_used")
	public Long getCourseTicketsUsed() {
		return courseTicketsUsed;
	}

	/**
	 * @param courseTicketsUsed セットする courseTicketsUsed
	 */
	public void setCourseTicketsUsed(Long courseTicketsUsed) {
		this.courseTicketsUsed = courseTicketsUsed;
	}

	public Long getPastTotalVisitorCount() {
		return totalVisitorCount;
	}

	public void setPastTotalVisitorCount(Long pastTotalVisitorCount) {
		this.totalVisitorCount = pastTotalVisitorCount;
	}

	public Long getPastSalesVisitorCount() {
		return salesVisitorCount;
	}

	public void setPastSalesVisitorCount(Long pastSalesVisitorCount) {
		this.salesVisitorCount = pastSalesVisitorCount;
	}

	public Long getPastNominateCount() {
		return nominateCount;
	}

	public void setPastNominateCount(Long pastNominateCount) {
		this.nominateCount = pastNominateCount;
	}

	public Long getPastFreeCount() {
		return pastFreeCount;
	}

	public void setPastFreeCount(Long pastFreeCount) {
		this.pastFreeCount = pastFreeCount;
	}

	public Long getPastMaleCount() {
		return manCount;
	}

	public void setPastMaleCount(Long pastMaleCount) {
		this.manCount = pastMaleCount;
	}

	public Long getPastFemaleCount() {
		return womanCount;
	}

	public void setPastFemaleCount(Long pastFemaleCount) {
		this.womanCount = pastFemaleCount;
	}

	public Long getPastOtherCount() {
		return otherCount;
	}

	public void setPastOtherCount(Long pastOtherCount) {
		this.otherCount = pastOtherCount;
	}

	/**
	 * @return workTime
	 */
	@Column("work_time")
	public Integer getWorkTime() {
		return workTime;
	}

	/**
	 * @param workTime セットする workTime
	 */
	public void setWorkTime(Integer workTime) {
		this.workTime = workTime;
	}

	/**
	 * @return workingMins
	 */
	@Column("working_mins")
	public Integer getWorkingMins() {
		return workingMins;
	}

	/**
	 * @param workingMins セットする workingMins
	 */
	public void setWorkingMins(Integer workingMins) {
		this.workingMins = workingMins;
	}

	/**
	 *
	 * @return workingCount
	 */
	@Column("working_count")
	public Integer getWorkingCount() {
		return workingCount;
	}

	/**
	 * @param workingCount セットする workingCount
	 */
	public void setWorkingCount(Integer workingCount) {
		this.workingCount = workingCount;
	}
}
