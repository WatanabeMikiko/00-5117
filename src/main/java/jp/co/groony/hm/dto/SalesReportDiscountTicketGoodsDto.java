/**
 * 店舗、担当ごと割引帳票
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;

/**
 * 店舗、担当ごと割引帳票 割引券割引(商品割引) Dto
 *
 * @author abe
 */
public class SalesReportDiscountTicketGoodsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 4917752665635998742L;

	/**
	 * 割引券ID
	 */
	private Integer discountTicketId;

	/**
	 * 割引券名称
	 */
	private String discountTicketTitle;

	/**
	 * 技術割引
	 */
	private Long discountTicketTech;

	/**
	 * 店販割引
	 */
	private Long discountTicketSell;

	/**
	 * チケット割引
	 */
	private Long discountTicketTicket;

	/**
	 * 割引券 使用合計件数 [担当別売上実績比較表]
	 */
	private Integer discountTicketGoodsSumCnt;

	/**
	 * 割引券 使用合計金額 [担当別売上実績比較表]
	 */
	private Long discountTicketGoodsSumPrice;

	/**
	 * 売上営業日
	 */
	private Date	salOpenDate;

	/**
	 * 割引券ID
	 */
	public void setDiscountTicketId(Integer discountTicketId) {
		this.discountTicketId = discountTicketId;
	}
	public Integer getDiscountTicketId() {
		return discountTicketId;
	}

	/**
	 * 割引券名称
	 */
	public void setDiscountTicketTitle(String discountTicketTitle) {
		this.discountTicketTitle = discountTicketTitle;
	}
	public String getDiscountTicketTitle() {
		return discountTicketTitle;
	}

	/**
	 * 技術割引
	 */
	public void setDiscountTicketTech(Long discountTicketTech) {
		this.discountTicketTech = discountTicketTech;
	}
	public Long getDiscountTicketTech() {
		return discountTicketTech;
	}

	/**
	 * 店販割引
	 */
	public void setDiscountTicketSell(Long discountTicketSell) {
		this.discountTicketSell = discountTicketSell;
	}
	public Long getDiscountTicketSell() {
		return discountTicketSell;
	}

	/**
	 * チケット割引
	 */
	public void setDiscountTicketTicket(Long discountTicketTicket) {
		this.discountTicketTicket = discountTicketTicket;
	}
	public Long getDiscountTicketTicket() {
		return discountTicketTicket;
	}

	/**
	 * 割引券 使用合計件数
	 */
	public void setDiscountTicketGoodsSumCnt(Integer discountTicketGoodsSumCnt) {
		this.discountTicketGoodsSumCnt = discountTicketGoodsSumCnt;
	}
	public Integer getDiscountTicketGoodsSumCnt() {
		return discountTicketGoodsSumCnt;
	}

	/**
	 * 割引券 使用合計金額
	 */
	public void setDiscountTicketGoodsSumPrice(Long discountTicketGoodsSumPrice) {
		this.discountTicketGoodsSumPrice = discountTicketGoodsSumPrice;
	}
	public Long getDiscountTicketGoodsSumPrice() {
		return discountTicketGoodsSumPrice;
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
}

