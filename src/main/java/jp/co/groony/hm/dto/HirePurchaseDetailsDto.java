/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 分割払DTO
 *
 * @author kakuta
 *
 */
@Bean(table="hire_purchase_details")
public class HirePurchaseDetailsDto  implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8528302873785029785L;

	/*----------------------------------------------*/
	/* DB項目										*/
	/*----------------------------------------------*/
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
	 * 売上明細NO
	 */
	private Integer salesDetailsNo;
	/**
	 * 売掛金支払回
	 */
	private Integer hpRoundNo;
	/**
	 * 売掛金支払店舗コード
	 */
	private Integer receivableOfficeCd;
	/**
	 * 売掛金支払端末ID
	 */
	private String receivableTermId;
	/**
	 * 売掛金支払レシート番号
	 */
	private Integer receivableSalesNo;
	/**
	 * 売掛金支払レシート順序
	 */
	private Integer receivableReceiptOrder;
	/**
	 * レシートフォーマット
	 */
	private Integer receivableReceiptFormat;
	/**
	 * 売掛金
	 */
	private Integer receivable;
	/**
	 * 売掛金支払[現金]
	 */
	private Integer receivableCash;
	/**
	 * 売掛金支払[クレジット]
	 */
	private Integer receivableCredit;
	/**
	 * 売掛金支払[金券]
	 */
	private Integer receivableTicket;
	/**
	 * 売掛金支払[送金]
	 */
	private Integer receivableRemittance;
	/**
	 * 売掛金支払[振込]
	 */
	private Integer receivableTransfer;
	/**
	 * 売掛金支払[振替]
	 */
	private Integer receivableChange;
	/**
	 * 売掛金支払日
	 */
	private Timestamp receivableDate;
	/**
	 * 削除フラグ
	 */
	private boolean deleteFlg;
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
	 * チケット解約フラグ
	 */
	private boolean cancelTicketFlag;
	/**
	 * 売掛入金取消元フラグ
	 */
	private boolean cancelFromReceivableFlag;
	/**
	 * 売掛入金取消先支払回
	 */
	private Integer cancelToRoundNo;
	/**
	 * 売掛入金取消先フラグ
	 */
	private boolean cancelToReceivableFlag;
	/**
	 * 売掛入金取消元支払回
	 */
	private Integer cancelFromRoundNo;
	/**
	 * 売掛入金取消ユーザ
	 */
	private String cancelUser;
	/**
	 * 売掛入金取消日時
	 */
	private Timestamp cancelDate;
	
	//以下DB以外の項目
	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;
	/**
	 * 支払金額
	 */
	private Integer paymentAmount;
	/**
	 * 支払金額
	 */
	private Integer accountsReceivableBalance;
	/**
	 * 担当者
	 */
	private String shopOperator;
	/**
	 * 売掛インポートNO
	 */
	private Integer hirePurchaseImportNo;
	/**
	 * 担当コード
	 */
	private String salUserId;
	/**
	 * 売掛入金取消ユーザ名
	 */
	private String cancelOperator;
	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}
	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}
	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}
	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}
	/**
	 * @param termId セットする termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}
	/**
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}
	/**
	 * @param salesNo セットする salesNo
	 */
	public void setSalesNo(Integer salesNo) {
		this.salesNo = salesNo;
	}
	/**
	 * @return salesNo
	 */
	@Column("sales_no")
	public Integer getSalesNo() {
		return salesNo;
	}
	/**
	 * @param salesDetailsNo セットする salesDetailsNo
	 */
	public void setSalesDetailsNo(Integer salesDetailsNo) {
		this.salesDetailsNo = salesDetailsNo;
	}
	/**
	 * @return salesDetailsNo
	 */
	@Column("sales_details_no")
	public Integer getSalesDetailsNo() {
		return salesDetailsNo;
	}
	/**
	 * @param hpRoundNo セットする hpRoundNo
	 */
	public void setHpRoundNo(Integer hpRoundNo) {
		this.hpRoundNo = hpRoundNo;
	}
	/**
	 * @return hpRoundNo
	 */
	@Column("hp_round_no")
	public Integer getHpRoundNo() {
		return hpRoundNo;
	}
	/**
	 * @param receivableOfficeCd セットする receivableOfficeCd
	 */
	public void setReceivableOfficeCd(Integer receivableOfficeCd) {
		this.receivableOfficeCd = receivableOfficeCd;
	}
	/**
	 * @return receivableOfficeCd
	 */
	@Column("receivable_office_cd")
	public Integer getReceivableOfficeCd() {
		return receivableOfficeCd;
	}
	/**
	 * @param receivableTermId セットする receivableTermId
	 */
	public void setReceivableTermId(String receivableTermId) {
		this.receivableTermId = receivableTermId;
	}
	/**
	 * @return receivableTermId
	 */
	@Column("receivable_term_id")
	public String getReceivableTermId() {
		return receivableTermId;
	}
	/**
	 * @param receivableSalesNo セットする receivableSalesNo
	 */
	public void setReceivableSalesNo(Integer receivableSalesNo) {
		this.receivableSalesNo = receivableSalesNo;
	}
	/**
	 * @return receivableSalesNo
	 */
	@Column("receivable_sales_no")
	public Integer getReceivableSalesNo() {
		return receivableSalesNo;
	}
	/**
	 * @param receivableReceiptOrder セットする receivableReceiptOrder
	 */
	public void setReceivableReceiptOrder(Integer receivableReceiptOrder) {
		this.receivableReceiptOrder = receivableReceiptOrder;
	}
	/**
	 * @return receivableReceiptOrder
	 */
	@Column("receivable_receipt_order")
	public Integer getReceivableReceiptOrder() {
		return receivableReceiptOrder;
	}
	/**
	 * @param receivableReceiptFormat セットする receivableReceiptFormat
	 */
	public void setReceivableReceiptFormat(Integer receivableReceiptFormat) {
		this.receivableReceiptFormat = receivableReceiptFormat;
	}
	/**
	 * @return receivableReceiptFormat
	 */
	@Column("receivable_receipt_format")
	public Integer getReceivableReceiptFormat() {
		return receivableReceiptFormat;
	}
	/**
	 * @param receivable セットする receivable
	 */
	public void setReceivable(Integer receivable) {
		this.receivable = receivable;
	}
	/**
	 * @return receivable
	 */
	@Column("receivable")
	public Integer getReceivable() {
		return receivable;
	}
	/**
	 * @param receivableCash セットする receivableCash
	 */
	public void setReceivableCash(Integer receivableCash) {
		this.receivableCash = receivableCash;
	}
	/**
	 * @return receivableCash
	 */
	@Column("receivable_cash")
	public Integer getReceivableCash() {
		return receivableCash;
	}
	/**
	 * @param receivableCredit セットする receivableCredit
	 */
	public void setReceivableCredit(Integer receivableCredit) {
		this.receivableCredit = receivableCredit;
	}
	/**
	 * @return receivableCredit
	 */
	@Column("receivable_credit")
	public Integer getReceivableCredit() {
		return receivableCredit;
	}
	/**
	 * @param receivableTicket セットする receivableTicket
	 */
	public void setReceivableTicket(Integer receivableTicket) {
		this.receivableTicket = receivableTicket;
	}
	/**
	 * @return receivableTicket
	 */
	@Column("receivable_ticket")
	public Integer getReceivableTicket() {
		return receivableTicket;
	}
	/**
	 * @param receivableDate セットする receivableDate
	 */
	public void setReceivableDate(Timestamp receivableDate) {
		this.receivableDate = receivableDate;
	}
	/**
	 * @return receivableDate
	 */
	@Column("receivable_date")
	public Timestamp getReceivableDate() {
		return receivableDate;
	}
	/**
	 * @param deleteFlg セットする deleteFlg
	 */
	public void setDeleteFlg(boolean deleteFlg) {
		this.deleteFlg = deleteFlg;
	}
	/**
	 * @return deleteFlg
	 */
	@Column("delete_flg")
	public boolean isDeleteFlg() {
		return deleteFlg;
	}
	/**
	 * @param regUser セットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}
	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}
	/**
	 * @param regDate セットする regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}
	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}
	/**
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}
	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}
	/**
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}
	/**
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}
	/**
	 * @param kokyakuCd セットする kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}
	/**
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}
	/**
	 * @param paymentAmount セットする paymentAmount
	 */
	public void setPaymentAmount(Integer paymentAmount) {
		this.paymentAmount = paymentAmount;
	}
	/**
	 * @return paymentAmount
	 */
	@Column("payment_amount")
	public Integer getPaymentAmount() {
		return paymentAmount;
	}
	/**
	 * @param accountsReceivableBalance セットする accountsReceivableBalance
	 */
	public void setAccountsReceivableBalance(Integer accountsReceivableBalance) {
		this.accountsReceivableBalance = accountsReceivableBalance;
	}
	/**
	 * @return accountsReceivableBalance
	 */
	@Column("accounts_receivable_balance")
	public Integer getAccountsReceivableBalance() {
		return accountsReceivableBalance;
	}
	/**
	 * @param shopOperator セットする shopOperator
	 */
	public void setShopOperator(String shopOperator) {
		this.shopOperator = shopOperator;
	}
	/**
	 * @return shopOperator
	 */
	@Column("shop_operator")
	public String getShopOperator() {
		return shopOperator;
	}
	/**
	 * @return receivableRemittance
	 */
	@Column("receivable_remittance")
	public Integer getReceivableRemittance() {
		return receivableRemittance;
	}
	/**
	 * @param receivableRemittance セットする receivableRemittance
	 */
	public void setReceivableRemittance(Integer receivableRemittance) {
		this.receivableRemittance = receivableRemittance;
	}
	/**
	 * @return receivableTransfer
	 */
	@Column("receivable_transfer")
	public Integer getReceivableTransfer() {
		return receivableTransfer;
	}
	/**
	 * @param receivableTransfer セットする receivableTransfer
	 */
	public void setReceivableTransfer(Integer receivableTransfer) {
		this.receivableTransfer = receivableTransfer;
	}
	/**
	 * @return receivableChange
	 */
	@Column("receivable_change")
	public Integer getReceivableChange() {
		return receivableChange;
	}
	/**
	 * @param receivableChange セットする receivableChange
	 */
	public void setReceivableChange(Integer receivableChange) {
		this.receivableChange = receivableChange;
	}
	/**
	 * @return cancelTicketFlag
	 */
	public boolean isCancelTicketFlag() {
		return cancelTicketFlag;
	}
	/**
	 * @param cancelTicketFlag セットする cancelTicketFlag
	 */
	public void setCancelTicketFlag(boolean cancelTicketFlag) {
		this.cancelTicketFlag = cancelTicketFlag;
	}
	/**
	 * @return cancelFromReceivableFlag
	 */
	public boolean isCancelFromReceivableFlag() {
		return cancelFromReceivableFlag;
	}
	/**
	 * @param cancelFromReceivableFlag セットする cancelFromReceivableFlag
	 */
	public void setCancelFromReceivableFlag(boolean cancelFromReceivableFlag) {
		this.cancelFromReceivableFlag = cancelFromReceivableFlag;
	}
	/**
	 * @return cancelToRoundNo
	 */
	public Integer getCancelToRoundNo() {
		return cancelToRoundNo;
	}
	/**
	 * @param cancelToRoundNo セットする cancelToRoundNo
	 */
	public void setCancelToRoundNo(Integer cancelToRoundNo) {
		this.cancelToRoundNo = cancelToRoundNo;
	}
	/**
	 * @return cancelToReceivableFlag
	 */
	public boolean isCancelToReceivableFlag() {
		return cancelToReceivableFlag;
	}
	/**
	 * @param cancelToReceivableFlag セットする cancelToReceivableFlag
	 */
	public void setCancelToReceivableFlag(boolean cancelToReceivableFlag) {
		this.cancelToReceivableFlag = cancelToReceivableFlag;
	}
	/**
	 * @return cancelFromRoundNo
	 */
	public Integer getCancelFromRoundNo() {
		return cancelFromRoundNo;
	}
	/**
	 * @param cancelFromRoundNo セットする cancelFromRoundNo
	 */
	public void setCancelFromRoundNo(Integer cancelFromRoundNo) {
		this.cancelFromRoundNo = cancelFromRoundNo;
	}
	/**
	 * @return cancelUser
	 */
	public String getCancelUser() {
		return cancelUser;
	}
	/**
	 * @param cancelUser セットする cancelUser
	 */
	public void setCancelUser(String cancelUser) {
		this.cancelUser = cancelUser;
	}
	/**
	 * @return cancelDate
	 */
	public Timestamp getCancelDate() {
		return cancelDate;
	}
	/**
	 * @param cancelDate セットする cancelDate
	 */
	public void setCancelDate(Timestamp cancelDate) {
		this.cancelDate = cancelDate;
	}
	/**
	 * @return hirePurchaseImportNo
	 */
	public Integer getHirePurchaseImportNo() {
		return hirePurchaseImportNo;
	}
	/**
	 * @param hirePurchaseImportNo セットする hirePurchaseImportNo
	 */
	public void setHirePurchaseImportNo(Integer hirePurchaseImportNo) {
		this.hirePurchaseImportNo = hirePurchaseImportNo;
	}
	/**
	 * @return salUserId
	 */
	public String getSalUserId() {
		return salUserId;
	}
	/**
	 * @param salUserId セットする salUserId
	 */
	public void setSalUserId(String salUserId) {
		this.salUserId = salUserId;
	}
	/**
	 * @return cancelOperator
	 */
	public String getCancelOperator() {
		return cancelOperator;
	}
	/**
	 * @param cancelOperator セットする cancelOperator
	 */
	public void setCancelOperator(String cancelOperator) {
		this.cancelOperator = cancelOperator;
	}
}