package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author t.mukaiyama
 *
 */
@Bean(table="sales_discount_ticket_daily_summary")
public class SalesDiscountTicketDailySummaryDto implements Serializable {

	private static final long serialVersionUID = 2724943017286685642L;
	private Integer		companyCd;
	private Integer		officeCd;
	private String		openDate;
	private Integer		discountTicketId;
	private String		discountTicketTitle;
	private String		discountTicketSyu;
	private Integer		dispOrder;
	private Long		discountTicketCount;
	private Long		discountTicketPrice;
	private String		regUser;
	private Timestamp	regDate;
	private String		updUser;
	private Timestamp	updDate;

	/**
	 * 技術割引額
	 */
	private Long discountTicketTechPrice;
	/**
	 * 店販割引額
	 */
	private Long discountTicketStoreSellPrice;
	/**
	 * チケット割引額
	 */
	private Long discountTicketTicketPrice;

	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	@Column("open_date")
	public String getOpenDate() {
		return openDate;
	}

	public void setOpenDate(String openDate) {
		this.openDate = openDate;
	}

	@Column("discount_ticket_id")
	public Integer getDiscountTicketId() {
		return discountTicketId;
	}

	public void setDiscountTicketId(Integer discountTicketId) {
		this.discountTicketId = discountTicketId;
	}

	@Column("discount_ticket_title")
	public String getDiscountTicketTitle() {
		return discountTicketTitle;
	}

	public void setDiscountTicketTitle(String discountTicketTitle) {
		this.discountTicketTitle = discountTicketTitle;
	}

	@Column("discount_ticket_syu")
	public String getDiscountTicketSyu() {
		return discountTicketSyu;
	}

	public void setDiscountTicketSyu(String discountTicketSyu) {
		this.discountTicketSyu = discountTicketSyu;
	}

	@Column("disp_order")
	public Integer getDispOrder() {
		return dispOrder;
	}

	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
	}

	@Column("discount_ticket_count")
	public Long getDiscountTicketCount() {
		return discountTicketCount;
	}

	public void setDiscountTicketCount(Long discountTicketCount) {
		this.discountTicketCount = discountTicketCount;
	}

	@Column("discount_ticket_price")
	public Long getDiscountTicketPrice() {
		return discountTicketPrice;
	}

	public void setDiscountTicketPrice(Long discountTicketPrice) {
		this.discountTicketPrice = discountTicketPrice;
	}

	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

	/**
	 * @return discountTicketTechPrice
	 */
	@Column("discount_ticket_tech_price")
	public Long getDiscountTicketTechPrice() {
		return discountTicketTechPrice;
	}

	/**
	 * @param discountTicketTechPrice セットする discountTicketTechPrice
	 */
	public void setDiscountTicketTechPrice(Long discountTicketTechPrice) {
		this.discountTicketTechPrice = discountTicketTechPrice;
	}

	/**
	 * @return discountTicketStoreSellPrice
	 */
	@Column("discount_ticket_store_sell_price")
	public Long getDiscountTicketStoreSellPrice() {
		return discountTicketStoreSellPrice;
	}

	/**
	 * @param discountTicketStoreSellPrice セットする discountTicketStoreSellPrice
	 */
	public void setDiscountTicketStoreSellPrice(Long discountTicketStoreSellPrice) {
		this.discountTicketStoreSellPrice = discountTicketStoreSellPrice;
	}

	/**
	 * @return discountTicketTicketPrice
	 */
	@Column("discount_ticket_ticket_price")
	public Long getDiscountTicketTicketPrice() {
		return discountTicketTicketPrice;
	}

	/**
	 * @param discountTicketTicketPrice セットする discountTicketTicketPrice
	 */
	public void setDiscountTicketTicketPrice(Long discountTicketTicketPrice) {
		this.discountTicketTicketPrice = discountTicketTicketPrice;
	}

}
