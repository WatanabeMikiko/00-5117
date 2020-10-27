/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="ticket_type")
public class TicketTypeDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 1197105945404273633L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer ticketTypeCd;
	/**
	 *
	 */
	private String ticketName;
	/**
	 *
	 */
	private Integer ticketPrice;
	/**
	 *
	 */
	private String ticketKbn;
	/**
	 *
	 */
	private String regUser;
	/**
	 *
	 */
	private Timestamp regDate;
	/**
	 *
	 */
	private String updUser;
	/**
	 *
	 */
	private Timestamp timestamp;
	/**
	 *
	 */
	private Integer dispOrder;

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

	/**
	 * @return ticketKbn
	 */
	@Column("ticket_kbn")
	public String getTicketKbn() {
		return ticketKbn;
	}

	/**
	 * @param ticketKbn セットする ticketKbn
	 */
	public void setTicketKbn(String ticketKbn) {
		this.ticketKbn = ticketKbn;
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
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return dispOrder
	 */
	@Column("disp_order")
	public Integer getDispOrder() {
		return dispOrder;
	}

	/**
	 * @param dispOrder セットする dispOrder
	 */
	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
	}

}
