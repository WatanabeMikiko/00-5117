/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;
import java.sql.Date;


/**
 * 割引集計表DTO
 * @author kakuta
 *
 */
public class DiscountSummaryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7085647110171110774L;

	/**
	 * 来店店舗
	 */
	private String ofName;

	/**
	 * 来店日
	 */
	private Date salOpenDate;

	/**
	 * 会員番号
	 */
	private String kyaPublicKaiinNo;

	/**
	 * 顧客名
	 */
	private String kyaName;

	/**
	 * 新規
	 */
	private String first;

	/**
	 * 特定クーポン
	 */
	private String discountTicketTitle;

	/**
	 * 金額
	 */
	private Long salTotal;

	/**
	 * 割引
	 */
	private Long discountTicketAll;

	/**
	 * 計
	 */
	private Long salSaleProceeds;

	/**
	 * 担当者
	 */
	private String haUserName;

	/**
	 * 指名
	 */
	private String nominate;

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return salOpenDate
	 */
	public Date getSalOpenDate() {
		return salOpenDate;
	}

	/**
	 * @param salOpenDate セットする salOpenDate
	 */
	public void setSalOpenDate(Date salOpenDate) {
		this.salOpenDate = salOpenDate;
	}

	/**
	 * @return kyaPublicKaiinNo
	 */
	public String getKyaPublicKaiinNo() {
		return kyaPublicKaiinNo;
	}

	/**
	 * @param kyaPublicKaiinNo セットする kyaPublicKaiinNo
	 */
	public void setKyaPublicKaiinNo(String kyaPublicKaiinNo) {
		this.kyaPublicKaiinNo = kyaPublicKaiinNo;
	}

	/**
	 * @return kyaName
	 */
	public String getKyaName() {
		return kyaName;
	}

	/**
	 * @param kyaName セットする kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 * @return first
	 */
	public String getFirst() {
		return first;
	}

	/**
	 * @param first セットする first
	 */
	public void setFirst(String first) {
		this.first = first;
	}

	/**
	 * @return discountTicketTitle
	 */
	public String getDiscountTicketTitle() {
		return discountTicketTitle;
	}

	/**
	 * @param discountTicketTitle セットする discountTicketTitle
	 */
	public void setDiscountTicketTitle(String discountTicketTitle) {
		this.discountTicketTitle = discountTicketTitle;
	}

	/**
	 * @return salTotal
	 */
	public Long getSalTotal() {
		return salTotal;
	}

	/**
	 * @param salTotal セットする salTotal
	 */
	public void setSalTotal(Long salTotal) {
		this.salTotal = salTotal;
	}

	/**
	 * @return discountTicketAll
	 */
	public Long getDiscountTicketAll() {
		return discountTicketAll;
	}

	/**
	 * @param discountTicketAll セットする discountTicketAll
	 */
	public void setDiscountTicketAll(Long discountTicketAll) {
		this.discountTicketAll = discountTicketAll;
	}

	/**
	 * @return salSaleProceeds
	 */
	public Long getSalSaleProceeds() {
		return salSaleProceeds;
	}

	/**
	 * @param salSaleProceeds セットする salSaleProceeds
	 */
	public void setSalSaleProceeds(Long salSaleProceeds) {
		this.salSaleProceeds = salSaleProceeds;
	}

	/**
	 * @return haUserName
	 */
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @param haUserName セットする haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	/**
	 * @return nominate
	 */
	public String getNominate() {
		return nominate;
	}

	/**
	 * @param nominate セットする nominate
	 */
	public void setNominate(String nominate) {
		this.nominate = nominate;
	}
}
