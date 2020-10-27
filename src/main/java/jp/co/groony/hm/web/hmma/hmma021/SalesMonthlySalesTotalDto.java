/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;


/**
 * 営業月報DTO
 * (営業日単位)
 * @author kakuta
 */
public class SalesMonthlySalesTotalDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 4872174948191927809L;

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
	private Integer totalSales;

	/**
	 * 指名技術売上(チケット別)
	 */
	private Integer nominateTechSales;

	/**
	 * フリー技術売上(チケット別)
	 */
	private Integer freeTechSales;

	/**
	 * チケット販売売上
	 */
	private Integer ticketSales;

	/**
	 * 店販売上
	 */
	private Integer storeSellSales;

	/**
	 * 社販売上
	 */
	private Integer companySales;

	/**
	 * 指名料金売上
	 */
	private Integer nominateSales;

	/**
	 * 入会金売上
	 */
	private Integer entrancePriceSales;

	/**
	 * 解約料売上
	 */
	private Integer cancellationPriceSales;

	/**
	 * 総来店客数
	 */
	private Integer totalVisitorCount;

	/**
	 * 売上客数
	 */
	private Integer salesVisitorCount;

	/**
	 * 社販利用スタッフ数(客数)
	 */
	private Integer companySalesCount;

	/**
	 * 新規客数(客数)
	 */
	private Integer newCustomertCount;

	/**
	 * リピート客数(客数)
	 */
	private Integer repeatCustomertCount;

	/**
	 * キャンセル数
	 */
	private Integer cancelCount;

	/**
	 * アゲイン数
	 */
	private Integer againCount;

	/**
	 * @return companyCd
	 */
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
	public Integer getTotalSales() {
		return totalSales;
	}

	/**
	 * @param totalSales セットする totalSales
	 */
	public void setTotalSales(Integer totalSales) {
		this.totalSales = totalSales;
	}

	/**
	 * @return nominateTechSales
	 */
	public Integer getNominateTechSales() {
		return nominateTechSales;
	}

	/**
	 * @param nominateTechSales セットする nominateTechSales
	 */
	public void setNominateTechSales(Integer nominateTechSales) {
		this.nominateTechSales = nominateTechSales;
	}

	/**
	 * @return freeTechSales
	 */
	public Integer getFreeTechSales() {
		return freeTechSales;
	}

	/**
	 * @param freeTechSales セットする freeTechSales
	 */
	public void setFreeTechSales(Integer freeTechSales) {
		this.freeTechSales = freeTechSales;
	}

	/**
	 * @return ticketSales
	 */
	public Integer getTicketSales() {
		return ticketSales;
	}

	/**
	 * @param ticketSales セットする ticketSales
	 */
	public void setTicketSales(Integer ticketSales) {
		this.ticketSales = ticketSales;
	}

	/**
	 * @return storeSellSales
	 */
	public Integer getStoreSellSales() {
		return storeSellSales;
	}

	/**
	 * @param storeSellSales セットする storeSellSales
	 */
	public void setStoreSellSales(Integer storeSellSales) {
		this.storeSellSales = storeSellSales;
	}

	/**
	 * @return companySales
	 */
	public Integer getCompanySales() {
		return companySales;
	}

	/**
	 * @param companySales セットする companySales
	 */
	public void setCompanySales(Integer companySales) {
		this.companySales = companySales;
	}

	/**
	 * @return nominateSales
	 */
	public Integer getNominateSales() {
		return nominateSales;
	}

	/**
	 * @param nominateSales セットする nominateSales
	 */
	public void setNominateSales(Integer nominateSales) {
		this.nominateSales = nominateSales;
	}

	/**
	 * @return entrancePriceSales
	 */
	public Integer getEntrancePriceSales() {
		return entrancePriceSales;
	}

	/**
	 * @param entrancePriceSales セットする entrancePriceSales
	 */
	public void setEntrancePriceSales(Integer entrancePriceSales) {
		this.entrancePriceSales = entrancePriceSales;
	}

	/**
	 * @return cancellationPriceSales
	 */
	public Integer getCancellationPriceSales() {
		return cancellationPriceSales;
	}

	/**
	 * @param cancellationPriceSales セットする cancellationPriceSales
	 */
	public void setCancellationPriceSales(Integer cancellationPriceSales) {
		this.cancellationPriceSales = cancellationPriceSales;
	}

	/**
	 * @return totalVisitorCount
	 */
	public Integer getTotalVisitorCount() {
		return totalVisitorCount;
	}

	/**
	 * @param totalVisitorCount セットする totalVisitorCount
	 */
	public void setTotalVisitorCount(Integer totalVisitorCount) {
		this.totalVisitorCount = totalVisitorCount;
	}

	/**
	 * @return salesVisitorCount
	 */
	public Integer getSalesVisitorCount() {
		return salesVisitorCount;
	}

	/**
	 * @param salesVisitorCount セットする salesVisitorCount
	 */
	public void setSalesVisitorCount(Integer salesVisitorCount) {
		this.salesVisitorCount = salesVisitorCount;
	}

	/**
	 * @return companySalesCount
	 */
	public Integer getCompanySalesCount() {
		return companySalesCount;
	}

	/**
	 * @param companySalesCount セットする companySalesCount
	 */
	public void setCompanySalesCount(Integer companySalesCount) {
		this.companySalesCount = companySalesCount;
	}

	/**
	 * @return newCustomertCount
	 */
	public Integer getNewCustomertCount() {
		return newCustomertCount;
	}

	/**
	 * @param newCustomertCount セットする newCustomertCount
	 */
	public void setNewCustomertCount(Integer newCustomertCount) {
		this.newCustomertCount = newCustomertCount;
	}

	/**
	 * @return repeatCustomertCount
	 */
	public Integer getRepeatCustomertCount() {
		return repeatCustomertCount;
	}

	/**
	 * @param repeatCustomertCount セットする repeatCustomertCount
	 */
	public void setRepeatCustomertCount(Integer repeatCustomertCount) {
		this.repeatCustomertCount = repeatCustomertCount;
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
}
