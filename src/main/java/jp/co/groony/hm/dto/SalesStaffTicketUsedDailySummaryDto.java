/**
 *
 */
package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日別担当別販消化チケット集計DTO
 * @author kakuta
 */
@Bean(table="sales_staff_ticket_used_daily_summary")
public class SalesStaffTicketUsedDailySummaryDto {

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
	 * 利用件数
	 */
	private Long usedTicketCount;
	/**
	 * 利用額
	 */
	private Long usedTicketPrice;
	/**
	 * 未消化残高
	 */
	private Long usedTicketReceivable;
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
	 * @return usedTicketCount
	 */
	@Column("used_ticket_count")
	public Long getUsedTicketCount() {
		return usedTicketCount;
	}

	/**
	 * @param usedTicketCount セットする usedTicketCount
	 */
	public void setUsedTicketCount(Long usedTicketCount) {
		this.usedTicketCount = usedTicketCount;
	}

	/**
	 * @return usedTicketPrice
	 */
	@Column("used_ticket_price")
	public Long getUsedTicketPrice() {
		return usedTicketPrice;
	}

	/**
	 * @param usedTicketPrice セットする usedTicketPrice
	 */
	public void setUsedTicketPrice(Long usedTicketPrice) {
		this.usedTicketPrice = usedTicketPrice;
	}

	/**
	 * @return usedTicketReceivable
	 */
	@Column("used_ticket_receivable")
	public Long getUsedTicketReceivable() {
		return usedTicketReceivable;
	}

	/**
	 * @param usedTicketReceivable セットする usedTicketReceivable
	 */
	public void setUsedTicketReceivable(Long usedTicketReceivable) {
		this.usedTicketReceivable = usedTicketReceivable;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return this.timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
