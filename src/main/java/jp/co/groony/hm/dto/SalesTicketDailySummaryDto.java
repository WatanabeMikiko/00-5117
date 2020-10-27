package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日別販売チケット集計DTO
 */
@Bean(table="sales_ticket_daily_summary")
public class SalesTicketDailySummaryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1510079838519218983L;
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
	 *  クレジット売上
	 */
	private Long creditSales;
	/**
	 *  商品券売上
	 */
	private Long ticketSellSales;
	/**
	 * 新規客売上
	 */
	private Long newCustomertSales;
	/**
	 * リピート客売上
	 */
	private Long repeatCustomertSales;
	/**
	 * 女性客(売上)
	 */
	private Long sexFemaleSales;
	/**
	 * 男性客(売上)
	 */
	private Long sexManSales;
	/**
	 * 性別不明客(売上)
	 */
	private Long sexOtherSales;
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
	 * チケット売上消費税
	 */
	private Integer sellTicketSalesTax;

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
	 * @return newCustomertSales
	 */
	@Column("new_customert_sales")
	public Long getNewCustomertSales() {
		return newCustomertSales;
	}

	/**
	 * @param newCustomertSales セットする newCustomertSales
	 */
	public void setNewCustomertSales(Long newCustomertSales) {
		this.newCustomertSales = newCustomertSales;
	}

	/**
	 * @return repeatCustomertSales
	 */
	@Column("repeat_customert_sales")
	public Long getRepeatCustomertSales() {
		return repeatCustomertSales;
	}

	/**
	 * @param repeatCustomertSales セットする repeatCustomertSales
	 */
	public void setRepeatCustomertSales(Long repeatCustomertSales) {
		this.repeatCustomertSales = repeatCustomertSales;
	}

	/**
	 * @return sexFemaleSales
	 */
	@Column("sex_female_sales")
	public Long getSexFemaleSales() {
		return sexFemaleSales;
	}

	/**
	 * @param sexFemaleSales セットする sexFemaleSales
	 */
	public void setSexFemaleSales(Long sexFemaleSales) {
		this.sexFemaleSales = sexFemaleSales;
	}

	/**
	 * @return sexManSales
	 */
	@Column("sex_man_sales")
	public Long getSexManSales() {
		return sexManSales;
	}

	/**
	 * @param sexManSales セットする sexManSales
	 */
	public void setSexManSales(Long sexManSales) {
		this.sexManSales = sexManSales;
	}

	/**
	 * @return sexOtherSales
	 */
	@Column("sex_other_sales")
	public Long getSexOtherSales() {
		return sexOtherSales;
	}

	/**
	 * @param sexOtherSales セットする sexOtherSales
	 */
	public void setSexOtherSales(Long sexOtherSales) {
		this.sexOtherSales = sexOtherSales;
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

	/**
	 * @return sellTicketSalesTax
	 */
	@Column("sell_ticket_sales_tax")
	public Integer getSellTicketSalesTax() {
		return sellTicketSalesTax;
	}

	/**
	 * @param sellTicketSalesTax セットする sellTicketSalesTax
	 */
	public void setSellTicketSalesTax(Integer sellTicketSalesTax) {
		this.sellTicketSalesTax = sellTicketSalesTax;
	}
}
