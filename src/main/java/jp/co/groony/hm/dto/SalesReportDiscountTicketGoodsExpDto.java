/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;

/**
 * @author m.sano
 *
 */
public class SalesReportDiscountTicketGoodsExpDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 6659121950037496343L;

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
	 * スタッフ名
	 * SalesResultsTantouHikakuDao.selectDiscountTicketGoodsCountAndPrice() の戻り値でのみ使用
	 */
	private String srdtgHaUserId;

	/**
	 * @return discountTicketId
	 */
	public Integer getDiscountTicketId() {
		return discountTicketId;
	}

	/**
	 * @param discountTicketId セットする discountTicketId
	 */
	public void setDiscountTicketId(Integer discountTicketId) {
		this.discountTicketId = discountTicketId;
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
	 * @return discountTicketTech
	 */
	public Long getDiscountTicketTech() {
		return discountTicketTech;
	}

	/**
	 * @param discountTicketTech セットする discountTicketTech
	 */
	public void setDiscountTicketTech(Long discountTicketTech) {
		this.discountTicketTech = discountTicketTech;
	}

	/**
	 * @return discountTicketSell
	 */
	public Long getDiscountTicketSell() {
		return discountTicketSell;
	}

	/**
	 * @param discountTicketSell セットする discountTicketSell
	 */
	public void setDiscountTicketSell(Long discountTicketSell) {
		this.discountTicketSell = discountTicketSell;
	}

	/**
	 * @return discountTicketTicket
	 */
	public Long getDiscountTicketTicket() {
		return discountTicketTicket;
	}

	/**
	 * @param discountTicketTicket セットする discountTicketTicket
	 */
	public void setDiscountTicketTicket(Long discountTicketTicket) {
		this.discountTicketTicket = discountTicketTicket;
	}

	/**
	 * @return discountTicketGoodsSumCnt
	 */
	public Integer getDiscountTicketGoodsSumCnt() {
		return discountTicketGoodsSumCnt;
	}

	/**
	 * @param discountTicketGoodsSumCnt セットする discountTicketGoodsSumCnt
	 */
	public void setDiscountTicketGoodsSumCnt(Integer discountTicketGoodsSumCnt) {
		this.discountTicketGoodsSumCnt = discountTicketGoodsSumCnt;
	}

	/**
	 * @return discountTicketGoodsSumPrice
	 */
	public Long getDiscountTicketGoodsSumPrice() {
		return discountTicketGoodsSumPrice;
	}

	/**
	 * @param discountTicketGoodsSumPrice セットする discountTicketGoodsSumPrice
	 */
	public void setDiscountTicketGoodsSumPrice(Long discountTicketGoodsSumPrice) {
		this.discountTicketGoodsSumPrice = discountTicketGoodsSumPrice;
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
	 * @return srdtgHaUserId
	 */
	public String getSrdtgHaUserId() {
		return srdtgHaUserId;
	}

	/**
	 * @param srdtgHaUserId セットする srdtgHaUserId
	 */
	public void setSrdtgHaUserId(String srdtgHaUserId) {
		this.srdtgHaUserId = srdtgHaUserId;
	}

	/**
	 * SalesReportDiscountTicketGoodsDtoのインスタンスを返す
	 * @return SalesReportDiscountTicketGoodsDto
	 */
	public SalesReportDiscountTicketGoodsDto getSalesReportDiscountTicketGoodsDto() {
		SalesReportDiscountTicketGoodsDto dto = new SalesReportDiscountTicketGoodsDto();
		dto.setDiscountTicketGoodsSumCnt(discountTicketGoodsSumCnt);
		dto.setDiscountTicketGoodsSumPrice(discountTicketGoodsSumPrice);
		dto.setDiscountTicketId(discountTicketId);
		dto.setDiscountTicketSell(discountTicketSell);
		dto.setDiscountTicketTech(discountTicketTech);
		dto.setDiscountTicketTicket(discountTicketTicket);
		dto.setDiscountTicketTitle(discountTicketTitle);
		dto.setSalOpenDate(salOpenDate);
		return dto;
	}
}
