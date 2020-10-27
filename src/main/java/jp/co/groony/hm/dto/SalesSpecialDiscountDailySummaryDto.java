package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="sales_special_discount_daily_summary")
public class SalesSpecialDiscountDailySummaryDto implements Serializable {

	/**
	 * 
	 */
	private static final long	serialVersionUID	= -9056740944047088358L;
	private Integer		companyCd;
	private Integer		officeCd;
	private String		openDate;
	private Integer		specialDiscountId;
	private String		specialDiscountName;
	private String		specialDiscountRange;
	private Integer		dispOrder;
	private Long		specialDiscountCount;
	private Long		specialDiscountPrice;
	private String		regUser;
	private Timestamp	regDate;
	private String		updUser;
	private Timestamp	updDate;

	/**
	 * 技術割引額
	 */
	private Long specialDiscountTechPrice;
	/**
	 * 店販割引額
	 */
	private Long specialDiscountStoreSellPrice;
	/**
	 * チケット割引額
	 */
	private Long specialDiscountTicketPrice;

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

	@Column("special_discount_id")
	public Integer getSpecialDiscountId() {
		return specialDiscountId;
	}

	public void setSpecialDiscountId(Integer specialDiscountId) {
		this.specialDiscountId = specialDiscountId;
	}

	@Column("special_discount_name")
	public String getSpecialDiscountName() {
		return specialDiscountName;
	}

	public void setSpecialDiscountName(String specialDiscountName) {
		this.specialDiscountName = specialDiscountName;
	}

	@Column("special_discount_range")
	public String getSpecialDiscountRange() {
		return specialDiscountRange;
	}

	public void setSpecialDiscountRange(String specialDiscountRange) {
		this.specialDiscountRange = specialDiscountRange;
	}

	@Column("disp_order")
	public Integer getDispOrder() {
		return dispOrder;
	}

	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
	}

	@Column("special_discount_count")
	public Long getSpecialDiscountCount() {
		return specialDiscountCount;
	}

	public void setSpecialDiscountCount(Long specialDiscountCount) {
		this.specialDiscountCount = specialDiscountCount;
	}

	@Column("special_discount_price")
	public Long getSpecialDiscountPrice() {
		return specialDiscountPrice;
	}

	public void setSpecialDiscountPrice(Long specialDiscountPrice) {
		this.specialDiscountPrice = specialDiscountPrice;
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
	 * @return specialDiscountTechPrice
	 */
	@Column("special_discount_tech_price")
	public Long getSpecialDiscountTechPrice() {
		return specialDiscountTechPrice;
	}

	/**
	 * @param specialDiscountTechPrice セットする specialDiscountTechPrice
	 */
	public void setSpecialDiscountTechPrice(Long specialDiscountTechPrice) {
		this.specialDiscountTechPrice = specialDiscountTechPrice;
	}

	/**
	 * @return specialDiscountStoreSellPrice
	 */
	@Column("special_discount_store_sell_price")
	public Long getSpecialDiscountStoreSellPrice() {
		return specialDiscountStoreSellPrice;
	}

	/**
	 * @param specialDiscountStoreSellPrice セットする specialDiscountStoreSellPrice
	 */
	public void setSpecialDiscountStoreSellPrice(Long specialDiscountStoreSellPrice) {
		this.specialDiscountStoreSellPrice = specialDiscountStoreSellPrice;
	}

	/**
	 * @return specialDiscountTicketPrice
	 */
	@Column("special_discount_ticket_price")
	public Long getSpecialDiscountTicketPrice() {
		return specialDiscountTicketPrice;
	}

	/**
	 * @param specialDiscountTicketPrice セットする specialDiscountTicketPrice
	 */
	public void setSpecialDiscountTicketPrice(Long specialDiscountTicketPrice) {
		this.specialDiscountTicketPrice = specialDiscountTicketPrice;
	}

}
