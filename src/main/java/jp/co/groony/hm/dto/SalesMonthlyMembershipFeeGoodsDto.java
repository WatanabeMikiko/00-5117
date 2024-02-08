package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="sales_monthly_membership_fee_goods")
public class SalesMonthlyMembershipFeeGoodsDto implements Serializable {

	/**
	 * Serial Version UID
	 */
	private static final long serialVersionUID = -955259489853955608L;
	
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
	 * 月会費No (0:サーバ登録)
	 */
	private Integer smmfgNo;
	
	/**
	 * 売上店舗名
	 */
	private String ofName;
	
	/**
	 * contractPersonnelName
	 */
	private String contractPersonnelName;

	/**
	 * 会員番号
	 */
	private String kyaKaiinNo;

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
	 * 利用回数/月間 (月会費 0:無制限)
	 */
	private Integer usageFrequency;
	
	/**
	 * 期限日 (月会費
	 * 1日～31日
	 * ※29日以降は月によって存在しないので月末とする。)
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
	 * 会員番号
	 */
	private String kaiinNo;
	
	/**
	 * 計上時決済方法
	 */
	private String accountSettlementMethod;
	/**
	 *契約担当者
	 */
	private String contracter;
	
	/**
	 *決済方法
	 */
	public String paymentMethodName;

	/**
	 * 会員番号
	 */
	public String kyaPublicKaiinNo;
	
	/**
	 * レシート番号
	 */
	public Integer salesNo;
	
	/**
	 * 売上明細NO
	 */
	public Integer salesDetailsNo;
	
	/**
	 * 休会年月
	 */
	private Date recessUntilDate;
	
	/**
	 * 削除フラグ
	 */
	public boolean deleteFlag;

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
	 * @return salesNno
	 */
	@Column("sales_no")
	public Integer getSalesNo() {
		return salesNo;
	}

	/**
	 * @param salesNno 設定する salesNno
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
	 * @return recessUntilDate
	 */
	@Column("recess_until_date")
	public Date getRecessUntilDate() {
		return recessUntilDate;
	}

	/**
	 * @param recessUntilDate 設定する recessUntilDate
	 */
	public void setRecessUntilDate(Date recessUntilDate) {
		this.recessUntilDate = recessUntilDate;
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
	 * @return the paymentMethodName
	 */
	public String getPaymentMethodName() {
		return paymentMethodName;
	}

	/**
	 * @param paymentMethodName the paymentMethodName to set
	 */
	public void setPaymentMethodName(String paymentMethodName) {
		this.paymentMethodName = paymentMethodName;
	}

	/**
	 *
	 * @return kyaPublicKaiinNo
	 */
@	Column("kya_public_kaiin_no")
	public String getKyaPublicKaiinNo() {
		return kyaPublicKaiinNo;
	}

	/**
	* @param kyaPublicKaiinNo 設定する kyaPublicKaiinNo
	*/
	public void setKyaPublicKaiinNo(String kyaPublicKaiinNo) {
		this.kyaPublicKaiinNo = kyaPublicKaiinNo;
	
	}
	/**
	*
	* @return contracter
	*/
	public String getContracter() {
		return contracter;
	}
	/**
	* @param contracter 設定する contracter
	*/
	public void setContracter(String contracter) {
		this.contracter = contracter;
	}

	/**
	 * @return contractPersonnelName
	 */
	@Column("contract_personnel_name")
	public String getContractPersonnelName() {
		return contractPersonnelName;
	}

	/**
	 * @param contractPersonnelName 設定する contractPersonnelName
	 */
	public void setContractPersonnelName(String contractPersonnelName) {
		this.contractPersonnelName = contractPersonnelName;
	}

	/**
	 * @return kyaKaiinNo
	 */
	public String getKyaKaiinNo() {
		return kyaKaiinNo;
	}

	/**
	 * @param kyaKaiinNo 設定する kyaKaiinNo
	 */
	public void setKyaKaiinNo(String kyaKaiinNo) {
		this.kyaKaiinNo = kyaKaiinNo;
	}
}
