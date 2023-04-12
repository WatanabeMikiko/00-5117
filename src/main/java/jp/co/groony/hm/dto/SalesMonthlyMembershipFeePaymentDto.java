package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="sales_monthly_membership_fee_payment")
public class SalesMonthlyMembershipFeePaymentDto implements Serializable {

	/**
	 * Serial Version UID
	 */
	private static final long serialVersionUID = -1774293831926531417L;
	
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
	 * 月会費支払No
	 */
	private Integer smmfpNo;
	
	/**
	 * 利用回数/月間 (月会費 0:無制限)
	 */
	private Integer usageFrequency;
	
	/**
	 * 売上計上日
	 */
	private Date salesPostingDate;
	
	/**
	 * 決済方法 (1:口座引落、2:カード決済、3:振込み)
	 */
	private Integer paymentMethod;	
	
	/**
	 * 有効開始日
	 */
	private Date effectiveStartDate;
	
	/**
	 * 有効期限
	 */
	private Date expirationDate;
	
	/**
	 * 売上金額
	 */
	private Integer saleProceeds;
	
	/**
	 * 計上時ステータス (0:継続、1:売掛、2:休会、3:退会、4:停止)
	 */
	private Integer status;	
	
	/**
	 * 売上計上店舗コード
	 */
	private Integer smmfpOfficeCd;	
	
	/**
	 * 売上計上端末ID
	 */
	private Integer smmfpTermId;
	
	/**
	 * 売上計上レシート番号
	 */
	private Integer smmfpSalesNo;
	
	/**
	 * 売上計上売上明細NO (分割払テーブル(売掛)と紐付けるのに使用)
	 */
	private Integer smmfpSalesDetailsNo;
	
	/**
	 * 取消処理日
	 */
	private Date cancelProcDate;
	
	/**
	 * 取消処理店舗コード
	 */
	private Integer cancelProcOfficeCd;
	
	/**
	 * 取消処理端末ID
	 */
	private String cancelProcTermId;
	
	/**
	 * 取消処理レシート番号
	 */
	private Integer cancelProcSalesNo;
	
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
	 * 削除フラグ true:削除済、false:未削除
	 */
	private boolean deleteFlg;
	
	/**
	 * 登録区分 0:サーバー、1:POSレジ
	 */
	private String registKbn;
	
	/**
	 * レシート番号
	 */
	private String receiptNo;
	
	/**
	 * 計上時ステータス
	 */
	private String accountingStatus;
	
	/**
	 * 利用開始日
	 */
	private Date useStartDate;
	
	/**
	 * 売上金額
	 */
	public String salesAmount;
	
	/**
	 * 有効期限
	 */
	public Date dateOfExpiry;
	
	 /**
     * 利用回数/月間
     */
    public  String numberOfUsesPerMonth;
    
    /**
	 * 商品名
	 */
	private String goodsName;
	
	/**
	 * 商品グループ
	 */
	private String goodsGroup;
	
	/**
	 * goodsId
	 */
	private String goodsId;
	
	/**
	 * roundNo
	 */	
	private Integer roundNo;
	
    /**
	 * kyaName
	 */
	private String kyaName;
	
	/**
	 * kaainNo
	 */	
	private String kaiinNo;
	
	/**
	 * ofName
	 */
	private String ofName;
	
	/**
	 * paymentMethodName
	 */
	private String paymentMethodName;
	
	/**
	 * 計上時決済方法
	 */
	private String accountSettlementMethod;
	
	/**
	 * SD物販商品説明文
	 */
	private String gdsSdGoodsText;

	/**
	 * 使用済予約済フラグ true:使用済、false:未使用
	 */
	private boolean useRsvFlg;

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
	 * @return smmfpNo
	 */
	@Column("smmfp_no")
	public Integer getSmmfpNo() {
		return smmfpNo;
	}

	/**
	 * @param smmfpNo 設定する smmfpNo
	 */
	public void setSmmfpNo(Integer smmfpNo) {
		this.smmfpNo = smmfpNo;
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
	 * @return salesPostingDate
	 */
	@Column("sales_posting_date")
	public Date getSalesPostingDate() {
		return salesPostingDate;
	}

	/**
	 * @param salesPostingDate 設定する salesPostingDate
	 */
	public void setSalesPostingDate(Date salesPostingDate) {
		this.salesPostingDate = salesPostingDate;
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
	 * @return effectiveStartDate
	 */
	@Column("effective_start_date")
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
	 * @return smmfpOfficeCd
	 */
	@Column("smmfp_office_cd")
	public Integer getSmmfpOfficeCd() {
		return smmfpOfficeCd;
	}

	/**
	 * @param smmfpOfficeCd 設定する smmfpOfficeCd
	 */
	public void setSmmfpOfficeCd(Integer smmfpOfficeCd) {
		this.smmfpOfficeCd = smmfpOfficeCd;
	}

	/**
	 *
	 * @return smmfpTermId
	 */
	@Column("smmfp_term_id")
	public Integer getSmmfpTermId() {
		return smmfpTermId;
	}

	/**
	 * @param smmfpTermId 設定する smmfpTermId
	 */
	public void setSmmfpTermId(Integer smmfpTermId) {
		this.smmfpTermId = smmfpTermId;
	}

	/**
	 *
	 * @return smmfpSalesNo
	 */
	@Column("smmfp_sales_no")
	public Integer getSmmfpSalesNo() {
		return smmfpSalesNo;
	}

	/**
	 * @param smmfpSalesNo 設定する smmfpSalesNo
	 */
	public void setSmmfpSalesNo(Integer smmfpSalesNo) {
		this.smmfpSalesNo = smmfpSalesNo;
	}
	
	/**
	 *
	 * @return smmfpSalesDetailsNo
	 */
	@Column("smmfp_sales_details_no")
	public Integer getSmmfpSalesDetailsNo() {
		return smmfpSalesDetailsNo;
	}

	/**
	 * @param smmfpSalesDetailsNo 設定する smmfpSalesDetailsNo
	 */
	public void setSmmfpSalesDetailsNo(Integer smmfpSalesDetailsNo) {
		this.smmfpSalesDetailsNo = smmfpSalesDetailsNo;
	}

	/**
	 *
	 * @return cancelProcDate
	 */
	@Column("cancel_proc_date")
	public Date getCancelProcDate() {
		return cancelProcDate;
	}

	/**
	 * @param cancelProcDate 設定する cancelProcDate
	 */
	public void setCancelProcDate(Date cancelProcDate) {
		this.cancelProcDate = cancelProcDate;
	}

	/**
	 *
	 * @return cancelProcOfficeCd
	 */
	@Column("cancel_proc_office_cd")
	public Integer getCancelProcOfficeCd() {
		return cancelProcOfficeCd;
	}

	/**
	 * @param cancelProcOfficeCd 設定する cancelProcOfficeCd
	 */
	public void setCancelProcOfficeCd(Integer cancelProcOfficeCd) {
		this.cancelProcOfficeCd = cancelProcOfficeCd;
	}

	/**
	 *
	 * @return cancelProcTermId
	 */
	@Column("cancel_proc_term_id")
	public String getCancelProcTermId() {
		return cancelProcTermId;
	}

	/**
	 * @param cancelProcTermId 設定する cancelProcTermId
	 */
	public void setCancelProcTermId(String cancelProcTermId) {
		this.cancelProcTermId = cancelProcTermId;
	}

	/**
	 *
	 * @return cancelProcSalesNo
	 */
	@Column("cancel_proc_sales_no")
	public Integer getCancelProcSalesNo() {
		return cancelProcSalesNo;
	}

	/**
	 * @param cancelProcSalesNo 設定する cancelProcSalesNo
	 */
	public void setCancelProcSalesNo(Integer cancelProcSalesNo) {
		this.cancelProcSalesNo = cancelProcSalesNo;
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
	 * @return deleteFlg
	 */
	@Column("delete_flag")
	public boolean isDeleteFlg() {
		return deleteFlg;
	}

	/**
	 * @param deleteFlg 設定する deleteFlg
	 */
	public void setDeleteFlg(boolean deleteFlg) {
		this.deleteFlg = deleteFlg;
	}

	/**
	 *
	 * @return registKbn
	 */
	@Column("regist_kbn")
	public String getRegistKbn() {
		return registKbn;
	}

	/**
	 * @param registKbn 設定する registKbn
	 */
	public void setRegistKbn(String registKbn) {
		this.registKbn = registKbn;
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
	 * @return useStartDate
	 */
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
	 * @return goodsName
	 */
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
	 * @return goodsGroup
	 */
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
	 * @return goodsId
	 */
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId 設定する goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	public Integer getRoundNo() {
		return roundNo;
	}

	public void setRoundNo(Integer roundNo) {
		this.roundNo = roundNo;
	}
	
	/**
	 *
	 * @return kyaName
	 */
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
	 * @return kaiinNo
	 */
	public String getKaiinNo() {
		return kaiinNo;
	}
	
	/**
	 * @param kaiinNo 設定する kaiinNo
	 */
	public void setKaiinNo(String kaiinNo) {
		this.kaiinNo = kaiinNo;
	}

	/**
	 *
	 * @return ofName
	 */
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
	 * @return paymentMethodName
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
	 * 販売済み月会費詳細 DTOリスト
	 */
	private List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsDtoItems;
	public List<SalesMonthlyMembershipFeeTicketsDto> getSalesMonthlyMembershipFeeTicketsDtoItems() {
		return salesMonthlyMembershipFeeTicketsDtoItems;
	}
	public void setSalesMonthlyMembershipFeeTicketsDtoItems( List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsDtoItems) {
		this.salesMonthlyMembershipFeeTicketsDtoItems = salesMonthlyMembershipFeeTicketsDtoItems;
	}
	
	/**
	 * @return gdsSdGoodsText
	 */
	public String getGdsSdGoodsText() {
		return gdsSdGoodsText;
	}
	/**
	 * @param gdsSdGoodsText セットする gdsSdGoodsText
	 */
	public void setGdsSdGoodsText(String gdsSdGoodsText) {
		this.gdsSdGoodsText = gdsSdGoodsText;
	}

	/**
	 *
	 * @return useRsvFlg
	 */
	@Column("use_rsv_flg")
	public boolean isUseRsvFlg() {
		return useRsvFlg;
	}

	/**
	 * @param useRsvFlg 設定する useRsvFlg
	 */
	public void setUseRsvFlg(boolean useRsvFlg) {
		this.useRsvFlg = useRsvFlg;
	}
}
