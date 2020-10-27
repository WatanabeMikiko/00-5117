/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 分割払レシートDTO
 *
 * @author kyoya
 *
 */
@Bean(table="hire_purchase_receipt")
public class HirePurchaseReceiptDto  implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8226229492629139251L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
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
	 * 合計金額
	 */
	private Integer total;
	/**
	 * 預かり金（現金）
	 */
	private Integer depositCash;
	/**
	 * 預かり金（クレジット）
	 */
	private Integer depositCredit;
	/**
	 * 預かり金（金券）
	 */
	private Integer depositTicket;
	/**
	 * おつり
	 */
	private Integer change;
	/**
	 * 消費税
	 */
	private Integer consumptionTax;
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
	 * 預り金（送金）
	 */
	private Integer depositRemittance;
	/**
	 * 預り金（振込）
	 */
	private Integer depositTransfer;
	/**
	 * 預り金（振替）
	 */
	private Integer depositChange;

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
	 * @return total
	 */
	@Column("total")
	public Integer getTotal() {
		return total;
	}
	/**
	 * @param total セットする total
	 */
	public void setTotal(Integer total) {
		this.total = total;
	}
	/**
	 * @return depositCash
	 */
	@Column("deposit_cash")
	public Integer getDepositCash() {
		return depositCash;
	}
	/**
	 * @param depositCash セットする depositCash
	 */
	public void setDepositCash(Integer depositCash) {
		this.depositCash = depositCash;
	}
	/**
	 * @return depositCredit
	 */
	@Column("deposit_credit")
	public Integer getDepositCredit() {
		return depositCredit;
	}
	/**
	 * @param depositCredit セットする depositCredit
	 */
	public void setDepositCredit(Integer depositCredit) {
		this.depositCredit = depositCredit;
	}
	/**
	 * @return depositTicket
	 */
	@Column("deposit_ticket")
	public Integer getDepositTicket() {
		return depositTicket;
	}
	/**
	 * @param depositTicket セットする depositTicket
	 */
	public void setDepositTicket(Integer depositTicket) {
		this.depositTicket = depositTicket;
	}
	/**
	 * @return change
	 */
	@Column("change")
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
	 * @return consumptionTax
	 */
	@Column("consumption_tax")
	public Integer getConsumptionTax() {
		return consumptionTax;
	}
	/**
	 * @param consumptionTax セットする consumptionTax
	 */
	public void setConsumptionTax(Integer consumptionTax) {
		this.consumptionTax = consumptionTax;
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
	 * @return depositRemittance
	 */
	@Column("deposit_remittance")
	public Integer getDepositRemittance() {
		return depositRemittance;
	}
	/**
	 * @param depositRemittance セットする depositRemittance
	 */
	public void setDepositRemittance(Integer depositRemittance) {
		this.depositRemittance = depositRemittance;
	}
	/**
	 * @return depositTransfer
	 */
	@Column("deposit_transfer")
	public Integer getDepositTransfer() {
		return depositTransfer;
	}
	/**
	 * @param depositTransfer セットする depositTransfer
	 */
	public void setDepositTransfer(Integer depositTransfer) {
		this.depositTransfer = depositTransfer;
	}
	/**
	 * @return depositChange
	 */
	@Column("deposit_change")
	public Integer getDepositChange() {
		return depositChange;
	}
	/**
	 * @param depositChange セットする depositChange
	 */
	public void setDepositChange(Integer depositChange) {
		this.depositChange = depositChange;
	}
}