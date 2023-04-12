package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="sales_monthly_membership_fee_goods_history")
public class SalesMonthlyMembershipFeeGoodsHistoryDto implements Serializable {

	/**
	 * Serial Version UID
	 */
	private static final long serialVersionUID = 2911228149974854682L;
	
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	
	/**
	 * 端末ID (0:サーバ登録)
	 */
	private String termId;
	
	/**
	 * 月会費No
	 */
	private Integer smmfgNo;
	
	/**
	 * 履歴No
	 */
	private Integer smmfghNo;
	
	/**
	 * 売上店舗名
	 */
	private String ofName;
	
	/**
	 * 商品グループ
	 */
	private String goodsGroup;
	
	/**
	 * 商品ID
	 * (店舗コード+"-"+端末ID+"-"+シーケンス)
	 */
	private String goodsId;
	
	/**
	 * 商品名
	 */
	private String goodsName;
	
	/**
	 * レシート番号
	 */
	private Integer salesNo;
	
	/**
	 * 売上明細NO
	 */
	private Integer salesDetailsNo;
	
	/**
	 * 利用回数/月間 (月会費 0:無制限)
	 */
	private Integer usageFrequency;
	
	/**
	 * 期限日 (月会費 1日～31日 ※29日以降は月によって存在しないので月末とする。)
	 */
	private Integer deadline;
	
	/**
	 * 売上計上日 (5日、10日)
	 */
	private Integer salesPostingDay;
	
	/**
	 * 契約日
	 */
	private Date contractDate;
	
	/**
	 * 契約担当者
	 */
	private String contractPersonnel;
	
	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;
	
	/**
	 * 顧客名
	 */
	private String kyaName;
	
	/**
	 * 売上金額
	 */
	private Integer saleProceeds;
	
	/**
	 * 決済方法 (1:口座引落、2:カード決済、3:振込み)
	 */
	private Integer paymentMethod;	
	
	/**
	 * 利用開始日
	 */
	private Date useStartDate;
	
	/**
	 * 次回売上計上日
	 */
	private Date nextSalesPostingDate;
	
	/**
	 * 有効期限
	 */
	private Date expirationDate;
	
	/**
	 * ステータス (0:継続、1:売掛、2:休会、3:退会、4:停止)
	 */
	private Integer status;	

	/**
	 * 退会日
	 */
	private Date withdrawalDate;
	
	/**
	 * レコード区分 (0:挿入、1:更新、2:削除)
	 */
	private Integer recordKbn;	
	
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	
	/**
	 * 決済方法 (1:口座引落、2:カード決済、3:振込み)
	 */
	private String paymentMethodName;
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
	 * 削除フラグ
	 */
	private boolean deleteFlag;
	
	/**
	 * レシート番号
	 */
	private String receiptNo;
	
	/**
	 * 計上時決済方法
	 */
	private String accountSettlementMethod;
	
	/**
	 * 計上時ステータス
	 */
	private String accountingStatus;
	
	/**
	 * 有効開始日
	 */
	private Date effectiveStartDate;
	
	/**
	 * 有効期限
	 */
	public Date dateOfExpiry;
	
	/**
	 * 売上金額
	 */
	public String salesAmount;
	
	/**
	 * 売上金額
	 */
	public String kyaPublicKaiinNo;
	
	 /**
     * 利用回数/月間
     */
    public  String numberOfUsesPerMonth;
    
    /**
	 * updUserName
	 */
	public String updUserName;
	
	/**
	 *
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 *
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd 設定する officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 *
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId 設定する termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 *
	 * @return smmfgNo
	 */
	@Column("smmfg_no")
	public Integer getSmmfgNo() {
		return smmfgNo;
	}

	/**
	 * @param smmfgNo 設定する smmfgNo
	 */
	public void setSmmfgNo(Integer smmfgNo) {
		this.smmfgNo = smmfgNo;
	}
	
	/**
	 *
	 * @return smmfghNo
	 */
	@Column("smmfgh_no")
	public Integer getSmmfghNo() {
		return smmfghNo;
	}
	
	/**
	 * @param smmfghNo 設定する smmfghNo
	 */
	public void setSmmfghNo(Integer smmfghNo) {
		this.smmfghNo = smmfghNo;
	}

	/**
	 *
	 * @return ofName
	 */
	@Column("of_name")
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName 設定する ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 *
	 * @return goodsGroup
	 */
	@Column("goods_group")
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroup 設定する goodsGroup
	 */
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}

	/**
	 *
	 * @return goodsId
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId 設定する goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 *
	 * @return goodsName
	 */
	@Column("goods_name")
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * @param goodsName 設定する goodsName
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 *
	 * @return salesNo
	 */
	@Column("sales_no")
	public Integer getSalesNo() {
		return salesNo;
	}

	/**
	 * @param salesNo 設定する salesNo
	 */
	public void setSalesNo(Integer salesNo) {
		this.salesNo = salesNo;
	}

	/**
	 *
	 * @return salesDetailsNo
	 */
	@Column("sales_details_no")
	public Integer getSalesDetailsNo() {
		return salesDetailsNo;
	}

	/**
	 * @param salesDetailsNo 設定する salesDetailsNo
	 */
	public void setSalesDetailsNo(Integer salesDetailsNo) {
		this.salesDetailsNo = salesDetailsNo;
	}
	
	/**
	 *
	 * @return usageFrequency
	 */
	@Column("usage_frequency")
	public Integer getUsageFrequency() {
		return usageFrequency;
	}

	/**
	 * @param usageFrequency 設定する usageFrequency
	 */
	public void setUsageFrequency(Integer usageFrequency) {
		this.usageFrequency = usageFrequency;
	}

	/**
	 *
	 * @return deadline
	 */
	@Column("deadline")
	public Integer getDeadline() {
		return deadline;
	}

	/**
	 * @param deadline 設定する deadline
	 */
	public void setDeadline(Integer deadline) {
		this.deadline = deadline;
	}

	/**
	 *
	 * @return salesPostingDay
	 */
	@Column("sales_posting_day")
	public Integer getSalesPostingDay() {
		return salesPostingDay;
	}

	/**
	 * @param salesPostingDay 設定する salesPostingDay
	 */
	public void setSalesPostingDay(Integer salesPostingDay) {
		this.salesPostingDay = salesPostingDay;
	}

	/**
	 *
	 * @return contractDate
	 */
	@Column("contract_date")
	public Date getContractDate() {
		return contractDate;
	}

	/**
	 * @param contractDate 設定する contractDate
	 */
	public void setContractDate(Date contractDate) {
		this.contractDate = contractDate;
	}

	/**
	 *
	 * @return contractPersonnel
	 */
	@Column("contract_personnel")
	public String getContractPersonnel() {
		return contractPersonnel;
	}

	/**
	 * @param contractPersonnel 設定する contractPersonnel
	 */
	public void setContractPersonnel(String contractPersonnel) {
		this.contractPersonnel = contractPersonnel;
	}

	/**
	 *
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd 設定する kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 *
	 * @return kyaName
	 */
	@Column("kya_name")
	public String getKyaName() {
		return kyaName;
	}

	/**
	 * @param kyaName 設定する kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 *
	 * @return saleProceeds
	 */
	@Column("sale_proceeds")
	public Integer getSaleProceeds() {
		return saleProceeds;
	}

	/**
	 * @param saleProceeds 設定する saleProceeds
	 */
	public void setSaleProceeds(Integer saleProceeds) {
		this.saleProceeds = saleProceeds;
	}

	/**
	 *
	 * @return paymentMethod
	 */
	@Column("payment_method")
	public Integer getPaymentMethod() {
		return paymentMethod;
	}

	/**
	 * @param paymentMethod 設定する paymentMethod
	 */
	public void setPaymentMethod(Integer paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	
	/**
	 *
	 * @return paymentMethod
	 */
	public String getPaymentMethodName() {
		return paymentMethodName;
	}

	/**
	 * @param paymentMethodName 設定する paymentMethodName
	 */
	public void setPaymentMethodName(String paymentMethodName) {
		this.paymentMethodName = paymentMethodName;
	}

	/**
	 *
	 * @return useStartDate
	 */
	@Column("use_start_date")
	public Date getUseStartDate() {
		return useStartDate;
	}

	/**
	 * @param useStartDate 設定する useStartDate
	 */
	public void setUseStartDate(Date useStartDate) {
		this.useStartDate = useStartDate;
	}

	/**
	 *
	 * @return nextSalesPostingDate
	 */
	@Column("next_sales_posting_date")
	public Date getNextSalesPostingDate() {
		return nextSalesPostingDate;
	}

	/**
	 * @param nextSalesPostingDate 設定する nextSalesPostingDate
	 */
	public void setNextSalesPostingDate(Date nextSalesPostingDate) {
		this.nextSalesPostingDate = nextSalesPostingDate;
	}

	/**
	 *
	 * @return expirationDate
	 */
	@Column("expiration_date")
	public Date getExpirationDate() {
		return expirationDate;
	}

	/**
	 * @param expirationDate 設定する expirationDate
	 */
	public void setExpirationDate(Date expirationDate) {
		this.expirationDate = expirationDate;
	}

	/**
	 *
	 * @return status
	 */
	@Column("status")
	public Integer getStatus() {
		return status;
	}

	/**
	 * @param status 設定する status
	 */
	public void setStatus(Integer status) {
		this.status = status;
	}

	/**
	 *
	 * @return withdrawalDate
	 */
	@Column("withdrawal_date")
	public Date getWithdrawalDate() {
		return withdrawalDate;
	}

	/**
	 * @param withdrawalDate 設定する withdrawalDate
	 */
	public void setWithdrawalDate(Date withdrawalDate) {
		this.withdrawalDate = withdrawalDate;
	}
	
	/**
	 *
	 * @return recordKbn
	 */
	@Column("record_kbn")
	public Integer getRecordKbn() {
		return recordKbn;
	}

	/**
	 * @param recordKbn 設定する recordKbn
	 */
	public void setRecordKbn(Integer recordKbn) {
		this.recordKbn = recordKbn;
	}
	
	/**
	 *
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 *
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate 設定する regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 *
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser 設定する updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 *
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
	 *
	 * @return deleteFlag
	 */
	@Column("delete_flag")
	public boolean getDeleteFlag() {
		return deleteFlag;
	}

	/**
	 * @param deleteFlag 設定する deleteFlag
	 */
	public void setDeleteFlag(boolean deleteFlag) {
		this.deleteFlag = deleteFlag;
	}
	
	/**
	 *
	 * @return receiptNo
	 */
	public String getReceiptNo() {
		return receiptNo;
	}

	/**
	 * @param receiptNo 設定する receiptNo
	 */
	public void setReceiptNo(String receiptNo) {
		this.receiptNo = receiptNo;
	}

	/**
	 *
	 * @return accountSettlementMethod
	 */
	public String getAccountSettlementMethod() {
		return accountSettlementMethod;
	}

	/**
	 * @param accountSettlementMethod 設定する accountSettlementMethod
	 */
	public void setAccountSettlementMethod(String accountSettlementMethod) {
		this.accountSettlementMethod = accountSettlementMethod;
	}

	/**
	 *
	 * @return accountingStatus
	 */
	public String getAccountingStatus() {
		return accountingStatus;
	}
	
	/**
	 * @param accountingStatus 設定する accountingStatus
	 */
	public void setAccountingStatus(String accountingStatus) {
		this.accountingStatus = accountingStatus;
	}

	/**
	 *
	 * @return effectiveStartDate
	 */
	public Date getEffectiveStartDate() {
		return effectiveStartDate;
	}

	/**
	 * @param effectiveStartDate 設定する effectiveStartDate
	 */
	public void setEffectiveStartDate(Date effectiveStartDate) {
		this.effectiveStartDate = effectiveStartDate;
	}

	/**
	 *
	 * @return dateOfExpiry
	 */
	public Date getDateOfExpiry() {
		return dateOfExpiry;
	}

	/**
	 * @param dateOfExpiry 設定する dateOfExpiry
	 */
	public void setDateOfExpiry(Date dateOfExpiry) {
		this.dateOfExpiry = dateOfExpiry;
	}

	/**
	 *
	 * @return salesAmount
	 */
	public String getSalesAmount() {
		return salesAmount;
	}

	/**
	 * @param salesAmount 設定する salesAmount
	 */
	public void setSalesAmount(String salesAmount) {
		this.salesAmount = salesAmount;
	}

	/**
	 *
	 * @return numberOfUsesPerMonth
	 */
	public String getNumberOfUsesPerMonth() {
		return numberOfUsesPerMonth;
	}

	/**
	 * @param numberOfUsesPerMonth 設定する numberOfUsesPerMonth
	 */
	public void setNumberOfUsesPerMonth(String numberOfUsesPerMonth) {
		this.numberOfUsesPerMonth = numberOfUsesPerMonth;
	}
	
	/**
	 *
	 * @return updUserName
	 */
	@Column("upd_user_name")
	public String getUpdUserName() {
		return updUserName;
	}

	public void setUpdUserName(String updUserName) {
		this.updUserName = updUserName;
	}

}
