/**
 *
 */
package jp.co.groony.hm.web.hmme.hmme001;

import java.io.Serializable;

/**
 * ROBOTPAYMENT 決済リクエスト結果用DTO
 *
 * @author h.watanabe
 */
public class ResultRobotPaymentDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -5603124379614286556L;

	/**
	 * Payment Number
	 */
	private String paymentNumber;

	/**
	 * 処理結果コード
	 * format: "R[0CTM][0-9]."
	 */
	private String resultCode;

	/**
	 * Approval Number
	 */
	private String approvalNumber;

	/**
	 * Error Code
	 */
	private String errorCode;

	/**
	 * Order Code
	 */
	private String orderCode;

	/**
	 * Order Number
	 */
	private String orderNumber;

	/**
	 * Settlement Amount
	 */
	private String settlementAamount;

	/**
	 * Tax Amount
	 */
	private String taxAmount;

	/**
	 * Shipping
	 */
	private String shipping;

	/**
	 * TotalFee
	 */
	private String totalFee;

	/**
	 * 課金周期
	 */
	private String billingCycle;

	/**
	 * 自動課金金額
	 */
	private String autoBillingAmount;

	/**
	 * 自動課金税額
	 */
	private String autoBillingTax;

	/**
	 * 自動課金送料
	 */
	private String autoBillingShipping;

	/**
	 * 課金指定日
	 */
	private String billingDate;

	/**
	 * 課金停止回数
	 */
	private String billingStop;

	/**
	 * 課金開始日指定
	 */
	private String billingStartDate;

	/**
	 * 課金終了日指定
	 */
	private String billingEndDate;

	/**
	 * お試しタイプ
	 */
	private String trialType;

	/**
	 * お試し期間
	 */
	private String trialPeriod;

	/**
	 * お試し日数
	 */
	private String trialDays;

	/**
	 * お試し月数
	 */
	private String trialMonths;

	/**
	 * お試し金額
	 */
	private String trialAmount;

	/**
	 * お試し税額
	 */
	private String trialTax;

	/**
	 * 発行ID
	 */
	private String issueID;

	/**
	 * 発行パスワード
	 */
	private String issuePassword;

	/**
	 * その他
	 */
	private String etc;

	/**
	 * 自動課金番号
	 */
	private String autoBillingNumber;

	/**
	 * @return paymentNumber
	 */
	public String getPaymentNumber() {
		return paymentNumber;
	}

	/**
	 * @param paymentNumber セットする paymentNumber
	 */
	public void setPaymentNumber(String paymentNumber) {
		this.paymentNumber = paymentNumber;
	}

	/**
	 * @return resultCode
	 */
	public String getResultCode() {
		return resultCode;
	}

	/**
	 * @param resultCode セットする resultCode
	 */
	public void setResultCode(String resultCode) {
		this.resultCode = resultCode;
	}

	/**
	 * @return approvalNumber
	 */
	public String getApprovalNumber() {
		return approvalNumber;
	}

	/**
	 * @param approvalNumber セットする approvalNumber
	 */
	public void setApprovalNumber(String approvalNumber) {
		this.approvalNumber = approvalNumber;
	}

	/**
	 * @return errorCode
	 */
	public String getErrorCode() {
		return errorCode;
	}

	/**
	 * @param errorCode セットする errorCode
	 */
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	/**
	 * @return orderCode
	 */
	public String getOrderCode() {
		return orderCode;
	}

	/**
	 * @param orderCode セットする orderCode
	 */
	public void setOrderCode(String orderCode) {
		this.orderCode = orderCode;
	}

	/**
	 * @return orderNumber
	 */
	public String getOrderNumber() {
		return orderNumber;
	}

	/**
	 * @param orderNumber セットする orderNumber
	 */
	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}

	/**
	 * @return settlementAamount
	 */
	public String getSettlementAamount() {
		return settlementAamount;
	}

	/**
	 * @param settlementAamount セットする settlementAamount
	 */
	public void setSettlementAamount(String settlementAamount) {
		this.settlementAamount = settlementAamount;
	}

	/**
	 * @return taxAmount
	 */
	public String getTaxAmount() {
		return taxAmount;
	}

	/**
	 * @param taxAmount セットする taxAmount
	 */
	public void setTaxAmount(String taxAmount) {
		this.taxAmount = taxAmount;
	}

	/**
	 * @return shipping
	 */
	public String getShipping() {
		return shipping;
	}

	/**
	 * @param shipping セットする shipping
	 */
	public void setShipping(String shipping) {
		this.shipping = shipping;
	}

	/**
	 * @return totalFee
	 */
	public String getTotalFee() {
		return totalFee;
	}

	/**
	 * @param totalFee セットする totalFee
	 */
	public void setTotalFee(String totalFee) {
		this.totalFee = totalFee;
	}

	/**
	 * @return billingCycle
	 */
	public String getBillingCycle() {
		return billingCycle;
	}

	/**
	 * @param billingCycle セットする billingCycle
	 */
	public void setBillingCycle(String billingCycle) {
		this.billingCycle = billingCycle;
	}

	/**
	 * @return autoBillingAmount
	 */
	public String getAutoBillingAmount() {
		return autoBillingAmount;
	}

	/**
	 * @param autoBillingAmount セットする autoBillingAmount
	 */
	public void setAutoBillingAmount(String autoBillingAmount) {
		this.autoBillingAmount = autoBillingAmount;
	}

	/**
	 * @return autoBillingTax
	 */
	public String getAutoBillingTax() {
		return autoBillingTax;
	}

	/**
	 * @param autoBillingTax セットする autoBillingTax
	 */
	public void setAutoBillingTax(String autoBillingTax) {
		this.autoBillingTax = autoBillingTax;
	}


	/**	 * @return autoBillingShipping
	 */
	public String getAutoBillingShipping() {
		return autoBillingShipping;
	}

	/**
	 * @param autoBillingShipping セットする autoBillingShipping
	 */
	public void setAutoBillingShipping(String autoBillingShipping) {
		this.autoBillingShipping = autoBillingShipping;
	}

	/**
	 * @return billingDate
	 */
	public String getBillingDate() {
		return billingDate;
	}

	/**
	 * @param billingDate セットする billingDate
	 */
	public void setBillingDate(String billingDate) {
		this.billingDate = billingDate;
	}

	/**
	 * @return billingStop;
	 */
	public String getBillingStop() {
		return billingStop;
	}

	/**
	 * @param billingStop セットする billingStop
	 */
	public void setBillingStop(String billingStop) {
		this.billingStop = billingStop;
	}

	/**
	 * @return billingStartDate
	 */
	public String getBillingStartDate() {
		return billingStartDate;
	}

	/**
	 * @param billingStartDate セットする billingStartDate
	 */
	public void setBillingStartDate(String billingStartDate) {
		this.billingStartDate = billingStartDate;
	}

	/**
	 * @return billingEndDate
	 */
	public String getBillingEndDate() {
		return billingEndDate;
	}

	/**
	 * @param billingEndDate セットする billingEndDate
	 */
	public void setBillingEndDate(String billingEndDate) {
		this.billingEndDate = billingEndDate;
	}

	/**
	 * @return trialType
	 */
	public String getTrialType() {
		return trialType;
	}

	/**
	 * @param trialType セットする trialType
	 */
	public void setTrialType(String trialType) {
		this.trialType = trialType;
	}


	/**
	 * @return trialPeriod
	 */
	public String getTrialPeriod() {
		return trialPeriod;
	}

	/**
	 * @param trialPeriod セットする trialPeriod
	 */
	public void setTrialPeriod(String trialPeriod) {
		this.trialPeriod = trialPeriod;
	}

	/**
	 * @return trialDays
	 */
	public String getTrialDays() {
		return trialDays;
	}

	/**
	 * @param trialDays セットする trialDays
	 */
	public void setTrialDays(String trialDays) {
		this.trialDays = trialDays;
	}

	/**
	 * @return trialMonths
	 */
	public String getTrialMonths() {
		return trialMonths;
	}

	/**
	 * @param trialMonths セットする trialMonths
	 */
	public void setTrialMonthst(String trialMonths) {
		this.trialMonths = trialMonths;
	}


	/**
	 * @return trialMonths
	 */
	public String getTrialAmount() {
		return trialAmount;
	}


	/**
	 * @param trialAmount セットする trialAmount
	 */
	public void setTrialAmount(String trialAmount) {
		this.trialAmount = trialAmount;
	}

	/**
	 * @return trialTax
	 */
	public String getTrialTax() {
		return trialTax;
	}

	/**
	 * @param trialTax セットする trialTax
	 */
	public void setTrialTax(String trialTax) {
		this.trialTax = trialTax;
	}

	/**
	 * @return issueID
	 */
	public String getIssueID() {
		return issueID;
	}

	/**
	 * @param issueID セットする issueID
	 */
	public void setIssueID(String issueID) {
		this.issueID = issueID;
	}

	/**
	 * @return etc
	 */
	public String getEtc() {
		return etc;
	}

	/**
	 * @param etc セットする etc
	 */
	public void setEtc(String etc) {
		this.etc = etc;
	}

	/**
	 * @return autoBillingNumber
	 */
	public String getAutoBillingNumber() {
		return autoBillingNumber;
	}

	/**
	 * @param autoBillingNumber セットする autoBillingNumber
	 */
	public void setAutoBillingNumber(String autoBillingNumber) {
		this.autoBillingNumber = autoBillingNumber;
	}

	/**
	 * @return serialversionuid
	 */
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	/**
	 * @return issuePassword
	 */
	public String getIssuePassword() {
		return issuePassword;
	}

	/**
	 * @param issuePassword セットする issuePassword
	 */
	public void setIssuePassword(String issuePassword) {
		this.issuePassword = issuePassword;
	}
}
