/**
 * 店舗、担当ごと割引帳票
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;

/**
 * 店舗、担当ごと割引帳票 割引券割引(合計割引) Dto
 *
 * @author abe
 */
public class SalesReportDiscountTicketTotalDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5028223515791020770L;

	/**
	 * 割引券ID
	 */
	private Integer discountTicketId;

	/**
	 * 割引券名称
	 */
	private String discountTicketTitle;

	/**
	 * 合計割引
	 */
	private Long discountTicketAll;

	/**
	 * 割引券 使用合計件数 [担当別売上実績比較表]
	 */
	private Integer discountTicketTotalSumCnt;

	/**
	 * 割引券 使用合計金額 [担当別売上実績比較表]
	 */
	private Long discountTicketTotalSumPrice;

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
	public void setDiscountTicketAll(Long discountTicketAll) {
		this.discountTicketAll = discountTicketAll;
	}
	public Long getDiscountTicketAll() {
		return discountTicketAll;
	}

	/**
	 * 割引券 使用合計件数
	 */
	public void setDiscountTicketTotalSumCnt(Integer discountTicketTotalSumCnt) {
		this.discountTicketTotalSumCnt = discountTicketTotalSumCnt;
	}
	public Integer getDiscountTicketTotalSumCnt() {
		return discountTicketTotalSumCnt;
	}

	/**
	 * 割引券 使用合計金額
	 */
	public void setDiscountTicketTotalSumPrice(Long discountTicketTotalSumPrice) {
		this.discountTicketTotalSumPrice = discountTicketTotalSumPrice;
	}
	public Long getDiscountTicketTotalSumPrice() {
		return discountTicketTotalSumPrice;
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

