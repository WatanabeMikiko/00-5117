/**
 * 支払い商品券
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 支払い商品券 Dto
 *
 * @author kubota
 *
 */
@Bean(table="sales_ticket")
public class SalesTicketDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6851202877519539512L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * 端末ID
	 */
	private String termId;
	/**
	 * レシート番号
	 */
	private Integer salesNo;
	/**
	 * 商品券名
	 */
	private String ticketName;
	/**
	 * 商品券金額
	 */
	private Integer ticketPrice;
	/**
	 * 商品券種類コード
	 */
	private Integer ticketTypeCd;
	/**
	 * 預かり金
	 */
	private Integer deposit;
	/**
	 * つり銭
	 */
	private Integer change;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日付
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日付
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
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId セットする termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return salesNo
	 */
	@Column("sales_no")
	public Integer getSalesNo() {
		return salesNo;
	}

	/**
	 * @param salesNo セットする salesNo
	 */
	public void setSalesNo(Integer salesNo) {
		this.salesNo = salesNo;
	}

	/**
	 * @return ticketTypeCd
	 */
	@Column("ticket_type_cd")
	public Integer getTicketTypeCd() {
		return ticketTypeCd;
	}

	/**
	 * @param ticketTypeCd セットする ticketTypeCd
	 */
	public void setTicketTypeCd(Integer ticketTypeCd) {
		this.ticketTypeCd = ticketTypeCd;
	}

	/**
	 * @return deposit
	 */
	public Integer getDeposit() {
		return deposit;
	}

	/**
	 * @param deposit セットする deposit
	 */
	public void setDeposit(Integer deposit) {
		this.deposit = deposit;
	}

	/**
	 * @return change
	 */
	public Integer getChange() {
		return change;
	}

	/**
	 * @param change セットする change
	 */
	public void setChange(Integer change) {
		this.change = change;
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
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return ticketName
	 */
	@Column("ticket_name")
	public String getTicketName() {
		return ticketName;
	}

	/**
	 * @param ticketName セットする ticketName
	 */
	public void setTicketName(String ticketName) {
		this.ticketName = ticketName;
	}

	/**
	 * @return ticketPrice
	 */
	@Column("ticket_price")
	public Integer getTicketPrice() {
		return ticketPrice;
	}

	/**
	 * @param ticketPrice セットする ticketPrice
	 */
	public void setTicketPrice(Integer ticketPrice) {
		this.ticketPrice = ticketPrice;
	}

}
