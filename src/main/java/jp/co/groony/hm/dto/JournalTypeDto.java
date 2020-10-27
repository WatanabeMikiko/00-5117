package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="journal_type")
public class JournalTypeDto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6220885434211886907L;

	private Integer companyCd;
	private String journalTypeCd;
	private String journalName;
	private Integer dispOrder;
	private String debitCreditKbn;
	private String regUser;
	private Timestamp regDate;
	private String updUser;
	private Timestamp updDate;
	private Timestamp syncKeyDate;
	private String syncKbn;

	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	@Column("journal_type_cd")
	public String getJournalTypeCd() {
		return journalTypeCd;
	}

	public void setJournalTypeCd(String journalTypeCd) {
		this.journalTypeCd = journalTypeCd;
	}

	@Column("journal_name")
	public String getJournalName() {
		return journalName;
	}

	public void setJournalName(String journalName) {
		this.journalName = journalName;
	}

	@Column("disp_order")
	public Integer getDispOrder() {
		return dispOrder;
	}

	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
	}

	@Column("debit_credit_kbn")
	public String getDebitCreditKbn() {
		return debitCreditKbn;
	}

	public void setDebitCreditKbn(String debitCreditKbn) {
		this.debitCreditKbn = debitCreditKbn;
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

	@Column("sync_key_date")
	public Timestamp getSyncKeyDate() {
		return syncKeyDate;
	}

	public void setSyncKeyDate(Timestamp syncKeyDate) {
		this.syncKeyDate = syncKeyDate;
	}

	@Column("sync_kbn")
	public String getSyncKbn() {
		return syncKbn;
	}

	public void setSyncKbn(String syncKbn) {
		this.syncKbn = syncKbn;
	}

}
