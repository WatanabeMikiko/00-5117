/**
 * 店舗、担当ごと金種別帳票
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;


/**
 * 店舗、担当ごと金種別帳票 Dto
 *
 * @author abe
 */
public class SalesReportMoneyTypesDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8017766847215017239L;


	/**
	 * 売上営業日
	 */
	private Timestamp salOpenDate;
	/**
	 * 総売上
	 */
	private Long total_sales;
	/**
	 * 総来客数
	 */
	private Long total_head;
	/**
	 * 金種別売上
	 */
	private Long total_money;
	/**
	 * 指名技術
	 */
	private Long nominate_tech;
	/**
	 * 指名料
	 */
	private Long nominate_price;
	/**
	 * 指名客数
	 */
	private Long nominate_count;
	/**
	 * フリー技術
	 */
	private Long free_tech;
	/**
	 * フリー客数
	 */
	private Long free_count;
	/**
	 * 入会金
	 */
	private Long entrance_price;
	/**
	 * 店販金額
	 */
	private Long sell_sales;
	/**
	 * 店販客数
	 */
	private Long sell_count;
	/**
	 * 社販金額
	 */
	private Long company_sales;
	/**
	 * 社販客数
	 */
	private Long company_count;

	/**
	 * 手数料
	 */
	private Long salSettlementFee;

	/**
	 * 送料
	 */
	private Long salPostage;


	// ----- チケットごと売上 -----
	/**
	 * チケットごと売上
	 */
	private List<SalesReportMoneyTypesTicketDto>	ticketSalesItems;

	/**
	 * チケット数
	 */
	private int ticketSalesCount;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * コンストラクタ
	 */
	public SalesReportMoneyTypesDto() {
		// 売上営業日
		this.salOpenDate = null;
		// 総売上
		this.total_sales = 0L;
		// 総来客数
		this.total_head = 0L;
		// 金種別売上
		this.total_money = 0L;
		// 指名技術
		this.nominate_tech = 0L;
		// 指名料
		this.nominate_price = 0L;
		// 指名客数
		this.nominate_count = 0L;
		// フリー技術
		this.free_tech = 0L;
		// フリー客数
		this.free_count = 0L;
		// 入会金
		this.entrance_price = 0L;
		// 店販金額
		this.sell_sales = 0L;
		// 店販客数
		this.sell_count = 0L;
		// 社販金額
		this.company_sales = 0L;
		// 社販客数
		this.company_count = 0L;
		// チケットごと売上
		this.ticketSalesItems = null;
		// チケット数
		this.ticketSalesCount = 0;
		// 手数料
		this.salSettlementFee = 0L;
		// 送料
		this.salPostage = 0L;
	}

	/**
	 * @return salOpenDate
	 */
	public Timestamp getSalOpenDate() {
		return salOpenDate;
	}

	/**
	 * @param salOpenDate 設定する
	 */
	public void setSalOpenDate(Timestamp salOpenDate) {
		this.salOpenDate = salOpenDate;
	}

	/**
	 * @return total_sales
	 */
	public Long getTotal_sales() {
		return total_sales;
	}
	/**
	 * @param total_sales 設定する
	 */
	public void setTotal_sales(Long total_sales) {
		this.total_sales = total_sales;
	}

	/**
	 * @return total_head
	 */
	public Long getTotal_head() {
		return total_head;
	}
	/**
	 * @param total_head 設定する
	 */
	public void setTotal_head(Long total_head) {
		this.total_head = total_head;
	}

	/**
	 * @return total_money
	 */
	public Long getTotal_money() {
		return total_money;
	}
	/**
	 * @param total_money 設定する
	 */
	public void setTotal_money(Long total_money) {
		this.total_money = total_money;
	}

	/**
	 * @return nominate_tech
	 */
	public Long getNominate_tech() {
		return nominate_tech;
	}
	/**
	 * @param nominate_tech 設定する
	 */
	public void setNominate_tech(Long nominate_tech) {
		this.nominate_tech = nominate_tech;
	}

	/**
	 * @return nominate_price
	 */
	public Long getNominate_price() {
		return nominate_price;
	}
	/**
	 * @param nominate_tech 設定する
	 */
	public void setNominate_price(Long nominate_price) {
		this.nominate_price = nominate_price;
	}

	/**
	 * @return nominate_count
	 */
	public Long getNominate_count() {
		return nominate_count;
	}
	/**
	 * @param nominate_count 設定する
	 */
	public void setNominate_count(Long nominate_count) {
		this.nominate_count = nominate_count;
	}

	/**
	 * @return free_tech
	 */
	public Long getFree_tech() {
		return free_tech;
	}
	/**
	 * @param free_tech 設定する
	 */
	public void setFree_tech(Long free_tech) {
		this.free_tech = free_tech;
	}

	/**
	 * @return free_count
	 */
	public Long getFree_count() {
		return free_count;
	}
	/**
	 * @param free_count 設定する
	 */
	public void setFree_count(Long free_count) {
		this.free_count = free_count;
	}

	/**
	 * @return entrance_price
	 */
	public Long getEntrance_price() {
		return entrance_price;
	}
	/**
	 * @param entrance_price 設定する
	 */
	public void setEntrance_price(Long entrance_price) {
		this.entrance_price = entrance_price;
	}

	/**
	 * @return sell_sales
	 */
	public Long getSell_sales() {
		return sell_sales;
	}
	/**
	 * @param sell_sales 設定する
	 */
	public void setSell_sales(Long sell_sales) {
		this.sell_sales = sell_sales;
	}

	/**
	 * @return sell_count
	 */
	public Long getSell_count() {
		return sell_count;
	}
	/**
	 * @param sell_sales 設定する
	 */
	public void setSell_count(Long sell_count) {
		this.sell_count = sell_count;
	}

	/**
	 * @return company_sales
	 */
	public Long getCompany_sales() {
		return company_sales;
	}
	/**
	 * @param company_sales 設定する
	 */
	public void setCompany_sales(Long company_sales) {
		this.company_sales = company_sales;
	}

	/**
	 * @return company_count
	 */
	public Long getCompany_count() {
		return company_count;
	}
	/**
	 * @param company_count 設定する
	 */
	public void setCompany_count(Long company_count) {
		this.company_count = company_count;
	}


	// ----- チケットごと売上 -----
	/**
	 * @return ticketSalesItems
	 */
	public List<SalesReportMoneyTypesTicketDto> getTicketSalesItems() {
		return ticketSalesItems;
	}
	/**
	 * @param ticketSalesItems 設定する
	 */
	public void setTicketSalesItems(List<SalesReportMoneyTypesTicketDto> ticketSalesItems) {
		this.ticketSalesItems = ticketSalesItems;
	}

	/**
	 * @return ticketSalesCount
	 */
	public int getTicketSalesCount() {
		return this.ticketSalesCount;
	}
	/**
	 * @param ticketSalesCount 設定する
	 */
	public void setTicketSalesCount(int ticketSalesCount) {
		this.ticketSalesCount = ticketSalesCount;
	}

	/**
	 * @return salSettlementFee
	 */
	public Long getSalSettlementFee() {
		return salSettlementFee;
	}

	/**
	 * @param salSettlementFee セットする salSettlementFee
	 */
	public void setSalSettlementFee(Long salSettlementFee) {
		this.salSettlementFee = salSettlementFee;
	}

	/**
	 * @return salPostage
	 */
	public Long getSalPostage() {
		return salPostage;
	}

	/**
	 * @param salPostage セットする salPostage
	 */
	public void setSalPostage(Long salPostage) {
		this.salPostage = salPostage;
	}

}
