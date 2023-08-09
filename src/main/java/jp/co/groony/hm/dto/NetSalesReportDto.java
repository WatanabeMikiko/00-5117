package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;

/**
 * 純売上集計表DTO
 * (メディカルリハ専用カスタマイズ)
 * @author y.matsuura
 *
 */
public class NetSalesReportDto implements Serializable {
	/**
	 *
	 */
	private static final long serialVersionUID = 722192074268733153L;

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
	private Date nsOpenDate;
	/**
	 * 店舗グループ番号
	 */
	private Integer tenpoGroupNo;
	/**
	 * 開始営業日
	 */
	private String startOpenDate;
	/**
	 * 終了営業日
	 */
	private String endOpenDate;
	/**
	 * 純売上
	 */
	private Long netSales;
	/**
	 * 指名技術売上
	 */
	private Long nominateTechSales;
	/**
	 * フリー技術売上
	 */
	private Long freeTechSales;
	/**
	 * 売掛金
	 */
	private Long todayReceivable;
	/**
	 * 売掛入金
	 */
	private Long paymentReceivable;
	/**
	 * 売掛残高
	 */
	private Long beforeReceivable;
//	/**
//	 * 売上合計
//	 */
//	private Long totalSales;
	/**
	 * 技術売上
	 */
	private Long techSales;
	/**
	 * チケット利用＆技術売上
	 */
	private Long usedTicketsTechSales;
	/**
	 * チケット利用残高
	 */
	private Long usedTicketReceivable;
	/**
	 * チケット利用残高
	 */
	private Long canselTicketsSales;
	/**
	 * 店舗名
	 * @return
	 */
	private String ofNameDisp;
	/**
	 * チケット利用額
	 * @return
	 */
	private Long usedTicketPriceTotal;
	/**
	 * チケット販売額
	 * @return
	 */
	private Long ticketSales;
	/**
	 * 客単価
	 * @return
	 */
	private String perCustomer;
	/**
	 * ユーザID
	 */
	private String haUserId;
	/**
	 * ユーザ名
	 */
	private String haUserName;
	/**
	 * 客数
	 */
	private Long salesVisitorCount;
	/**
	 * コースチケット利用金額
	 * @return
	 */
	private Long usedCourceTicketPrice;
	/**
	 * コースチケット利用回数
	 * @return
	 */
	private Long usedCourceTicketCount;
	/**
	 * 総売上
	 */
	private Long totalSales;
	/**
	 * 売掛金売上
	 */
	private Long receivableSales;

	public Integer getCompanyCd() {
		return companyCd;
	}
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}
	public Integer getOfficeCd() {
		return officeCd;
	}
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}
	public Integer getTenpoGroupNo() {
		return tenpoGroupNo;
	}
	public void setTenpoGroupNo(Integer tenpoGroupNo) {
		this.tenpoGroupNo = tenpoGroupNo;
	}
	public String getStartOpenDate() {
		return startOpenDate;
	}
	public void setStartOpenDate(String startOpenDate) {
		this.startOpenDate = startOpenDate;
	}
	public String getEndOpenDate() {
		return endOpenDate;
	}
	public void setEndOpenDate(String endOpenDate) {
		this.endOpenDate = endOpenDate;
	}
	public Long getNetSales() {
		return netSales;
	}
	public void setNetSales(Long netSales) {
		this.netSales = netSales;
	}
	public Long getNominateTechSales() {
		return nominateTechSales;
	}
	public void setNominateTechSales(Long nominateTechSales) {
		this.nominateTechSales = nominateTechSales;
	}
	public Long getFreeTechSales() {
		return freeTechSales;
	}
	public void setFreeTechSales(Long freeTechSales) {
		this.freeTechSales = freeTechSales;
	}
	public Long getTodayReceivable() {
		return todayReceivable;
	}
	public void setTodayReceivable(Long todayReceivable) {
		this.todayReceivable = todayReceivable;
	}
	public Long getPaymentReceivable() {
		return paymentReceivable;
	}
	public void setPaymentReceivable(Long paymentReceivable) {
		this.paymentReceivable = paymentReceivable;
	}
	public Long getBeforeReceivable() {
		return beforeReceivable;
	}
	public void setBeforeReceivable(Long beforeReceivable) {
		this.beforeReceivable = beforeReceivable;
	}
	public Long getTotalSales() {
		return totalSales;
	}
	public void setTotalSales(Long totalSales) {
		this.totalSales = totalSales;
	}
	public Long getTechSales() {
		return techSales;
	}
	public void setTechSales(Long techSales) {
		this.techSales = techSales;
	}
	public Long getUsedTicketsTechSales() {
		return usedTicketsTechSales;
	}
	public void setUsedTicketsTechSales(Long usedTicketsTechSales) {
		this.usedTicketsTechSales = usedTicketsTechSales;
	}
	public Long getUsedTicketReceivable() {
		return usedTicketReceivable;
	}
	public void setUsedTicketReceivable(Long usedTicketReceivable) {
		this.usedTicketReceivable = usedTicketReceivable;
	}
	public Long getCanselTicketsSales() {
		return canselTicketsSales;
	}
	public void setCanselTicketsSales(Long canselTicketsSales) {
		this.canselTicketsSales = canselTicketsSales;
	}
	public String getOfNameDisp() {
		return ofNameDisp;
	}
	public void setOfNameDisp(String ofNameDisp) {
		this.ofNameDisp = ofNameDisp;
	}
	public Long getUsedTicketPriceTotal() {
		return usedTicketPriceTotal;
	}
	public void setUsedTicketPriceTotal(Long usedTicketPriceTotal) {
		this.usedTicketPriceTotal = usedTicketPriceTotal;
	}
	public Date getNsOpenDate() {
		return nsOpenDate;
	}
	public void setNsOpenDate(Date nsOpenDate) {
		this.nsOpenDate = nsOpenDate;
	}
	public Long getTicketSales() {
		return ticketSales;
	}
	public void setTicketSales(Long ticketSales) {
		this.ticketSales = ticketSales;
	}
	public String getPerCustomer() {
		return perCustomer;
	}
	public void setPerCustomer(String perCustomer) {
		this.perCustomer = perCustomer;
	}
	public String getHaUserId() {
		return haUserId;
	}
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}
	public String getHaUserName() {
		return haUserName;
	}
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}
	public Long getSalesVisitorCount() {
		return salesVisitorCount;
	}
	public void setSalesVisitorCount(Long salesVisitorCount) {
		this.salesVisitorCount = salesVisitorCount;
	}
	public Long getUsedCourceTicketPrice() {
		return usedCourceTicketPrice;
	}
	public void setUsedCourceTicketPrice(Long usedCourceTicketPrice) {
		this.usedCourceTicketPrice = usedCourceTicketPrice;
	}
	public Long getUsedCourceTicketCount() {
		return usedCourceTicketCount;
	}
	public void setUsedCourceTicketCount(Long usedCourceTicketCount) {
		this.usedCourceTicketCount = usedCourceTicketCount;
	}
	/**
	 * @return receivableSales
	 */
	public Long getReceivableSales() {
		return receivableSales;
	}
	/**
	 * @param receivableSales セットする receivableSales
	 */
	public void setReceivableSales(Long receivableSales) {
		this.receivableSales = receivableSales;
	}


}
