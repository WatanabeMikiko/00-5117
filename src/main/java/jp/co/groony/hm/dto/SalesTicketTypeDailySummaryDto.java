package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 預り商品券集計DTO
 */
@Bean(table="sales_ticket_type_daily_summary")
public class SalesTicketTypeDailySummaryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1211870286051386896L;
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
	 * カード種類コード
	 */
	private String ticketTypeCd;
	/**
	 * カード名
	 */
	private String usedTicketName;
	/**
	 * 利用件数
	 */
	private Long usedTicketCount;
	/**
	 * 利用額
	 */
	private Long usedTicketPrice;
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
	 * @return ticketTypeCd
	 */
	@Column("ticket_type_cd")
	public String getTicketTypeCd() {
		return ticketTypeCd;
	}

	/**
	 * @param ticketTypeCd セットする ticketTypeCd
	 */
	public void setTicketTypeCd(String ticketTypeCd) {
		this.ticketTypeCd = ticketTypeCd;
	}

	/**
	 * @return usedTicketName
	 */
	@Column("used_ticket_name")
	public String getUsedTicketName() {
		return usedTicketName;
	}

	/**
	 * @param usedTicketName セットする usedTicketName
	 */
	public void setUsedTicketName(String usedTicketName) {
		this.usedTicketName = usedTicketName;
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
