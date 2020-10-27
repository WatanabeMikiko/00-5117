package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日別担当別販売チケット集計DTO
 * @author kakuta
 */
@Bean(table="sales_staff_ticket_daily_summary")
public class SalesStaffTicketDailySummaryDto {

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
	 * 商品ID
	 */
	private String goodsId;
	/**
	 * 商品グループID
	 */
	private String goodsGroup;
	/**
	 * チケット名
	 */
	private String sellTicketName;
	/**
	 * チケット売上
	 */
	private Long sellTicketSales;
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
	 * @return goodsId
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId セットする goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * @return goodsGroup
	 */
	@Column("goods_group")
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroup セットする goodsGroup
	 */
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}

	/**
	 * @return sellTicketName
	 */
	@Column("sell_ticket_name")
	public String getSellTicketName() {
		return sellTicketName;
	}

	/**
	 * @param sellTicketName セットする sellTicketName
	 */
	public void setSellTicketName(String sellTicketName) {
		this.sellTicketName = sellTicketName;
	}

	/**
	 * @return sellTicketSales
	 */
	@Column("sell_ticket_sales")
	public Long getSellTicketSales() {
		return sellTicketSales;
	}

	/**
	 * @param sellTicketSales セットする sellTicketSales
	 */
	public void setSellTicketSales(Long sellTicketSales) {
		this.sellTicketSales = sellTicketSales;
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
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
