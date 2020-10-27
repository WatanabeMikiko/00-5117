/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.sql.Date;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;
import org.seasar.dao.annotation.tiger.Id;
import org.seasar.dao.annotation.tiger.IdType;

/**
 * @author s.hanzawa
 *
 */
@Bean(table="cashbook")
public class CashbookDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 4681928213235058268L;

	/**
	 * 仕訳科目:現金移動。一覧で税率0%表示する
	 */
	public final String JOURNAL_TYPE_TRANSFER = "現金移動";
	/**
	 * 仕訳科目:商品券つり銭。一覧で税率0%表示する
	 */
	public final String JOURNAL_TYPE_TICKET_CHANGE = "商品券つり銭";
	/**
	 * 仕訳科目:現金返金。一覧で税率0%表示する
	 */
	public final String JOURNAL_TYPE_CASH_REPAY = "現金返金";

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
	private String ptTermId;

	/**
	 * 出納簿コード
	 */
	@Id(value = IdType.SEQUENCE, sequenceName = "cashbook_cashbook_cd_seq")
	private Long cashbookCd;

	/**
	 * 入力日
	 */
	private Date createDate;

	/**
	 * 仕訳科目
	 */
	private String journalName;

	/**
	 * 取引先名
	 */
	private String merchantName;

	/**
	 * 摘要項目
	 */
	private String remarksName;

	/**
	 * 取引金額区分（1:入金、2:出金）
	 */
	private String amountKbn;

	/**
	 * 取引金額
	 */
	private Integer amount;

	/**
	 * 変更可能フラグ
	 */
	private Boolean editableFlag;

	/**
	 * 削除フラグ
	 */
	private Boolean deleteFlag;

	/**
	 * 備考
	 */
	private String note;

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
	private Timestamp updDate;

	/**
	 * 同期日時
	 */
	private Timestamp syncKeyDate;

	/**
	 * 同期区分（同期済:0、要インサート:1、要アップデート:2、同期処理:3）
	 */
	private String syncKbn;

	/**
	 * 店舗名
	 */
	private String officeName;

	/**
	 * 仕訳科目(貸方)
	 */
	private String creditJournalName;

	/**
	 * 仕訳科目(借方)
	 */
	private String debitJournalName;

	/**
	 * 入金額
	 */
	private Integer inputAmount;

	/**
	 * 出金額
	 */
	private Integer outputAmount;

	/**
	 * 現金残高
	 */
	private Long balanceAmount;

	/**
	 * 税率
	 */
	private Float consumptionTaxRate;

	/**
	 * 入金額
	 */
	private Integer inputAmountSummary;

	/**
	 * 出金額
	 */
	private Integer outputAmountSummary;

	/**
	 * 出金額
	 */
	private Integer totalAmountSummary;

	/**
	 * 売掛入金取消 店舗コード
	 */
	private Integer cancelHpOfficeCd;

	/**
	 * 売掛入金取消 端末ID
	 */
	private String cancelHpTermId;

	/**
	 * 売掛入金取消 レシート番号
	 */
	private Integer cancelHpSalesNo;

	/**
	 * 売掛入金取消 売上明細NO
	 */
	private Integer cancelHpSalesDetailsNo;

	/**
	 * 売掛入金取消 売掛金支払回
	 */
	private Integer cancelHpHpRoundNo;

	/**
	 * インポート売掛入金取消 店舗コード
	 */
	private Integer cancelHpImpOfficeCd;

	/**
	 * インポート売掛入金取消 インポート売掛NO
	 */
	private Integer cancelHpImpHirePurchaseImportNo;

	/**
	 * インポート売掛入金取消 売掛金支払回
	 */
	private Integer cancelHpImpHpRoundNo;

	/**
	 * 売掛入金取消 商品券釣銭 会計元 店舗コード
	 */
	private Integer cancelHpChangeOfficeCd;

	/**
	 * 売掛入金取消 商品券釣銭 会計元 端末ID
	 */
	private String cancelHpChangeTermId;

	/**
	 * 売掛入金取消 商品券釣銭 会計元 レシート番号
	 */
	private Integer cancelHpChangeSalesNo;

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
	 * @return ptTermId
	 */
	@Column("pt_term_id")
	public String getPtTermId() {
		return ptTermId;
	}

	/**
	 * @param ptTermId セットする ptTermId
	 */
	public void setPtTermId(String ptTermId) {
		this.ptTermId = ptTermId;
	}

	/**
	 * @return cashbookCd
	 */
	@Column("cashbook_cd")
	public Long getCashbookCd() {
		return cashbookCd;
	}

	/**
	 * @param cashbookCd セットする cashbookCd
	 */
	public void setCashbookCd(Long cashbookCd) {
		this.cashbookCd = cashbookCd;
	}

	/**
	 * @return createDate
	 */
	@Column("create_date")
	public Date getCreateDate() {
		return createDate;
	}

	/**
	 * @param createDate セットする createDate
	 */
	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	/**
	 * @return journalName
	 */
	@Column("journal_name")
	public String getJournalName() {
		return journalName;
	}

	/**
	 * @param journalName セットする journalName
	 */
	public void setJournalName(String journalName) {
		this.journalName = journalName;
	}

	/**
	 * @return merchantName
	 */
	@Column("merchant_name")
	public String getMerchantName() {
		return merchantName;
	}

	/**
	 * @param merchantName セットする merchantName
	 */
	public void setMerchantName(String merchantName) {
		this.merchantName = merchantName;
	}

	/**
	 * @return remarksName
	 */
	@Column("remarks_name")
	public String getRemarksName() {
		return remarksName;
	}

	/**
	 * @param remarksName セットする remarksName
	 */
	public void setRemarksName(String remarksName) {
		this.remarksName = remarksName;
	}

	/**
	 * @return amountKbn
	 */
	@Column("amount_kbn")
	public String getAmountKbn() {
		return amountKbn;
	}

	/**
	 * @param amountKbn セットする amountKbn
	 */
	public void setAmountKbn(String amountKbn) {
		this.amountKbn = amountKbn;
	}

	/**
	 * @return amount
	 */
	public Integer getAmount() {
		return amount;
	}

	/**
	 * @param amount セットする amount
	 */
	public void setAmount(Integer amount) {
		this.amount = amount;
	}

	/**
	 * @return editableFlag
	 */
	@Column("editable_flag")
	public Boolean getEditableFlag() {
		return editableFlag;
	}

	/**
	 * @param editableFlag セットする editableFlag
	 */
	public void setEditableFlag(Boolean editableFlag) {
		this.editableFlag = editableFlag;
	}

	/**
	 * @return deleteFlag
	 */
	@Column("delete_flag")
	public Boolean getDeleteFlag() {
		return deleteFlag;
	}

	/**
	 * @param deleteFlag セットする deleteFlag
	 */
	public void setDeleteFlag(Boolean deleteFlag) {
		this.deleteFlag = deleteFlag;
	}

	/**
	 * @return note
	 */
	public String getNote() {
		return note;
	}

	/**
	 * @param note セットする note
	 */
	public void setNote(String note) {
		this.note = note;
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
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

	/**
	 * @return syncKeyDate
	 */
	@Column("sync_key_date")
	public Timestamp getSyncKeyDate() {
		return syncKeyDate;
	}

	/**
	 * @param syncKeyDate セットする syncKeyDate
	 */
	public void setSyncKeyDate(Timestamp syncKeyDate) {
		this.syncKeyDate = syncKeyDate;
	}

	/**
	 * @return syncKbn
	 */
	@Column("sync_kbn")
	public String getSyncKbn() {
		return syncKbn;
	}

	/**
	 * @param syncKbn セットする syncKbn
	 */
	public void setSyncKbn(String syncKbn) {
		this.syncKbn = syncKbn;
	}

	/**
	 * @return officeName
	 */
	public String getOfficeName() {
		return officeName;
	}

	/**
	 * @param officeName セットする officeName
	 */
	public void setOfficeName(String officeName) {
		this.officeName = officeName;
	}

	/**
	 * @return creditJournalName
	 */
	public String getCreditJournalName() {
		return creditJournalName;
	}

	/**
	 * @param creditJournalName セットする creditJournalName
	 */
	public void setCreditJournalName(String creditJournalName) {
		this.creditJournalName = creditJournalName;
	}

	/**
	 * @return debitJournalName
	 */
	public String getDebitJournalName() {
		return debitJournalName;
	}

	/**
	 * @param debitJournalName セットする debitJournalName
	 */
	public void setDebitJournalName(String debitJournalName) {
		this.debitJournalName = debitJournalName;
	}

	/**
	 * @return inputAmount
	 */
	public Integer getInputAmount() {
		return inputAmount;
	}

	/**
	 * @param inputAmount セットする inputAmount
	 */
	public void setInputAmount(Integer inputAmount) {
		this.inputAmount = inputAmount;
	}

	/**
	 * @return outputAmount
	 */
	public Integer getOutputAmount() {
		return outputAmount;
	}

	/**
	 * @param outputAmount セットする outputAmount
	 */
	public void setOutputAmount(Integer outputAmount) {
		this.outputAmount = outputAmount;
	}

	/**
	 * @return balanceAmount
	 */
	public Long getBalanceAmount() {
		return balanceAmount;
	}

	/**
	 * @param balanceAmount セットする balanceAmount
	 */
	public void setBalanceAmount(Long balanceAmount) {
		this.balanceAmount = balanceAmount;
	}

	/**
	 * @return balanceAmount
	 */
	public Float getConsumptionTaxRate() {
		return consumptionTaxRate;
	}

	/**
	 * @param consumptionTaxRate セットする consumptionTaxRate
	 */
	public void setConsumptionTaxRate(Float consumptionTaxRate) {
		this.consumptionTaxRate = consumptionTaxRate;
	}

	/**
	 * @return inputAmountSummary
	 */
	public Integer getInputAmountSummary() {
		return inputAmountSummary;
	}

	/**
	 * @param inputAmountSummary セットする inputAmountSummary
	 */
	public void setInputAmountSummary(Integer inputAmountSummary) {
		this.inputAmountSummary = inputAmountSummary;
	}

	/**
	 * @return outputAmountSummary
	 */
	public Integer getOutputAmountSummary() {
		return outputAmountSummary;
	}

	/**
	 * @param outputAmountSummary セットする outputAmountSummary
	 */
	public void setOutputAmountSummary(Integer outputAmountSummary) {
		this.outputAmountSummary = outputAmountSummary;
	}

	/**
	 * @return totalAmountSummary
	 */
	public Integer getTotalAmountSummary() {
		return totalAmountSummary;
	}

	/**
	 * @param totalAmountSummary セットする totalAmountSummary
	 */
	public void setTotalAmountSummary(Integer totalAmountSummary) {
		this.totalAmountSummary = totalAmountSummary;
	}

	/**
	 * @return cancelHpOffice_cd
	 */
	@Column("cancel_hp_office_cd")
	public Integer getCancelHpOfficeCd() {
		return cancelHpOfficeCd;
	}

	/**
	 * @param cancelHpOffice_cd セットする cancelHpOffice_cd
	 */
	public void setCancelHpOfficeCd(Integer cancelHpOfficeCd) {
		this.cancelHpOfficeCd = cancelHpOfficeCd;
	}

	/**
	 * @return cancelHpTermId
	 */
	@Column("cancel_hp_term_id")
	public String getCancelHpTermId() {
		return cancelHpTermId;
	}

	/**
	 * @param cancelHpTermId セットする cancelHpTermId
	 */
	public void setCancelHpTermId(String cancelHpTermId) {
		this.cancelHpTermId = cancelHpTermId;
	}

	/**
	 * @return cancelHpSalesNo
	 */
	@Column("cancel_hp_sales_no")
	public Integer getCancelHpSalesNo() {
		return cancelHpSalesNo;
	}

	/**
	 * @param cancelHpSalesNo セットする cancelHpSalesNo
	 */
	public void setCancelHpSalesNo(Integer cancelHpSalesNo) {
		this.cancelHpSalesNo = cancelHpSalesNo;
	}

	/**
	 * @return cancelHpSalesDetailsNo
	 */
	@Column("cancel_hp_sales_details_no")
	public Integer getCancelHpSalesDetailsNo() {
		return cancelHpSalesDetailsNo;
	}

	/**
	 * @param cancelHpSalesDetailsNo セットする cancelHpSalesDetailsNo
	 */
	public void setCancelHpSalesDetailsNo(Integer cancelHpSalesDetailsNo) {
		this.cancelHpSalesDetailsNo = cancelHpSalesDetailsNo;
	}

	/**
	 * @return cancelHpHpRoundNo
	 */
	@Column("cancel_hp_hp_round_no")
	public Integer getCancelHpHpRoundNo() {
		return cancelHpHpRoundNo;
	}

	/**
	 * @param cancelHpHpRoundNo セットする cancelHpHpRoundNo
	 */
	public void setCancelHpHpRoundNo(Integer cancelHpHpRoundNo) {
		this.cancelHpHpRoundNo = cancelHpHpRoundNo;
	}

	/**
	 * @return cancelHpImpOfficeCd
	 */
	@Column("cancel_hp_imp_office_cd")
	public Integer getCancelHpImpOfficeCd() {
		return cancelHpImpOfficeCd;
	}

	/**
	 * @param cancelHpImpOfficeCd セットする cancelHpImpOfficeCd
	 */
	public void setCancelHpImpOfficeCd(Integer cancelHpImpOfficeCd) {
		this.cancelHpImpOfficeCd = cancelHpImpOfficeCd;
	}

	/**
	 * @return cancelHpImpHirePurchaseImportNo
	 */
	@Column("cancel_hp_imp_hire_purchase_import_no")
	public Integer getCancelHpImpHirePurchaseImportNo() {
		return cancelHpImpHirePurchaseImportNo;
	}

	/**
	 * @param cancelHpImpHirePurchaseImportNo セットする cancelHpImpHirePurchaseImportNo
	 */
	public void setCancelHpImpHirePurchaseImportNo(Integer cancelHpImpHirePurchaseImportNo) {
		this.cancelHpImpHirePurchaseImportNo = cancelHpImpHirePurchaseImportNo;
	}

	/**
	 * @return cancelHpImpHpRoundNo
	 */
	@Column("cancel_hp_imp_hp_round_no")
	public Integer getCancelHpImpHpRoundNo() {
		return cancelHpImpHpRoundNo;
	}

	/**
	 * @param cancelHpImpHpRoundNo セットする cancelHpImpHpRoundNo
	 */
	public void setCancelHpImpHpRoundNo(Integer cancelHpImpHpRoundNo) {
		this.cancelHpImpHpRoundNo = cancelHpImpHpRoundNo;
	}

	/**
	 * @return cancelHpChangeOfficeCd
	 */
	public Integer getCancelHpChangeOfficeCd() {
		return cancelHpChangeOfficeCd;
	}

	/**
	 * @param cancelHpChangeOfficeCd セットする cancelHpChangeOfficeCd
	 */
	public void setCancelHpChangeOfficeCd(Integer cancelHpChangeOfficeCd) {
		this.cancelHpChangeOfficeCd = cancelHpChangeOfficeCd;
	}

	/**
	 * @return cancelHpChangeTermId
	 */
	public String getCancelHpChangeTermId() {
		return cancelHpChangeTermId;
	}

	/**
	 * @param cancelHpChangeTermId セットする cancelHpChangeTermId
	 */
	public void setCancelHpChangeTermId(String cancelHpChangeTermId) {
		this.cancelHpChangeTermId = cancelHpChangeTermId;
	}

	/**
	 * @return cancelHpChangeSalesNo
	 */
	public Integer getCancelHpChangeSalesNo() {
		return cancelHpChangeSalesNo;
	}

	/**
	 * @param cancelHpChangeSalesNo セットする cancelHpChangeSalesNo
	 */
	public void setCancelHpChangeSalesNo(Integer cancelHpChangeSalesNo) {
		this.cancelHpChangeSalesNo = cancelHpChangeSalesNo;
	}
}
