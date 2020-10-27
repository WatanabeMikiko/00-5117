/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 売上消費税DTO
 * @author hyamada
 *
 */
@Bean(table="sales_tax")
public class SalesTaxDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8038159785472616015L;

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
	 * 売上No
	 */
	private Integer salesNo;

	/**
	 * 消費税[現金]
	 */
	private Integer cashConsumptionTax;

	/**
	 * 消費税[クレジット]
	 */
	private Integer creditConsumptionTax;

	/**
	 * 消費税[商品券]
	 */
	private Integer ticketConsumptionTax;

	/**
	 * 消費税[売掛金]
	 */
	private Integer receivableConsumptionTax;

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
	 * @return cashConsumptionTax
	 */
	@Column("cash_consumption_tax")
	public Integer getCashConsumptionTax() {
		return cashConsumptionTax;
	}

	/**
	 * @param cashConsumptionTax セットする cashConsumptionTax
	 */
	public void setCashConsumptionTax(Integer cashConsumptionTax) {
		this.cashConsumptionTax = cashConsumptionTax;
	}

	/**
	 * @return creditConsumptionTax
	 */
	@Column("credit_consumption_tax")
	public Integer getCreditConsumptionTax() {
		return creditConsumptionTax;
	}

	/**
	 * @param creditConsumptionTax セットする creditConsumptionTax
	 */
	public void setCreditConsumptionTax(Integer creditConsumptionTax) {
		this.creditConsumptionTax = creditConsumptionTax;
	}

	/**
	 * @return ticketConsumptionTax
	 */
	@Column("ticket_consumption_tax")
	public Integer getTicketConsumptionTax() {
		return ticketConsumptionTax;
	}

	/**
	 * @param ticketConsumptionTax セットする ticketConsumptionTax
	 */
	public void setTicketConsumptionTax(Integer ticketConsumptionTax) {
		this.ticketConsumptionTax = ticketConsumptionTax;
	}

	/**
	 * @return receivableConsumptionTax
	 */
	@Column("receivable_consumption_tax")
	public Integer getReceivableConsumptionTax() {
		return receivableConsumptionTax;
	}

	/**
	 * @param receivableConsumptionTax セットする receivableConsumptionTax
	 */
	public void setReceivableConsumptionTax(Integer receivableConsumptionTax) {
		this.receivableConsumptionTax = receivableConsumptionTax;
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
	 * 売上のキーをコピーする
	 * @param sales
	 */
	public void copyKey(SalesDto sales) {
		this.companyCd = sales.getCompanyCd();
		this.officeCd = sales.getOfficeCd();
		this.termId = sales.getSalTermId();
		this.salesNo = sales.getSalesNo();
	}
}
