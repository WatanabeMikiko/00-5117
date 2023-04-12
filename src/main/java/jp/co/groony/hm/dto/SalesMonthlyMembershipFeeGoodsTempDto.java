package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="sales_monthly_membership_fee_goods_temp")
public class SalesMonthlyMembershipFeeGoodsTempDto implements Serializable {

	/**
	 * Serial Version UID
	 */
	private static final long serialVersionUID = -955259489853955621L;
	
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
	private String salTermId;
	
	/**
	 * 売上一時保存No
	 */
	private Integer salSaveNo;
	
	/**
	 * 月会費一時保存No
	 */
	private Integer smmfgtNo;
	
	/**
	 * 店舗コード(予約)
	 */
	private Integer rsvOfficeCd;
	
	/**
	 * 端末ID(予約)
	 */
	private String rsvTermId;
	
	/**
	 * 予約コード
	 */
	private Integer salReservationCd;
	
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
	public Integer salesNo;
	
	/**
	 * 売上明細NO
	 */
	public Integer salesDetailsNo;
	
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
	 * 削除フラグ
	 */
	public boolean deleteFlag;
	
	/**
	 * 予約・会計判定Flg
	 */
	private Integer salResSalesFlg;

	/**
	 * @return the companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd the companyCd to set
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return the officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd the officeCd to set
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return the salTermId
	 */
	@Column("sal_term_id")
	public String getSalTermId() {
		return salTermId;
	}

	/**
	 * @param salTermId the salTermId to set
	 */
	public void setSalTermId(String salTermId) {
		this.salTermId = salTermId;
	}

	/**
	 * @return the salSaveNo
	 */
	@Column("sal_save_no")
	public Integer getSalSaveNo() {
		return salSaveNo;
	}

	/**
	 * @param salSaveNo the salSaveNo to set
	 */
	public void setSalSaveNo(Integer salSaveNo) {
		this.salSaveNo = salSaveNo;
	}

	/**
	 * @return the smmfgtNo
	 */
	@Column("smmfgt_no")
	public Integer getSmmfgtNo() {
		return smmfgtNo;
	}

	/**
	 * @param smmfgtNo the smmfgtNo to set
	 */
	public void setSmmfgtNo(Integer smmfgtNo) {
		this.smmfgtNo = smmfgtNo;
	}

	/**
	 * @return the rsvOfficeCd
	 */
	@Column("rsv_office_cd")
	public Integer getRsvOfficeCd() {
		return rsvOfficeCd;
	}

	/**
	 * @param rsvOfficeCd the rsvOfficeCd to set
	 */
	public void setRsvOfficeCd(Integer rsvOfficeCd) {
		this.rsvOfficeCd = rsvOfficeCd;
	}

	/**
	 * @return the rsvTermId
	 */
	@Column("rsv_term_id")
	public String getRsvTermId() {
		return rsvTermId;
	}

	/**
	 * @param rsvTermId the rsvTermId to set
	 */
	public void setRsvTermId(String rsvTermId) {
		this.rsvTermId = rsvTermId;
	}

	/**
	 * @return the salReservationCd
	 */
	@Column("sal_reservation_cd")
	public Integer getSalReservationCd() {
		return salReservationCd;
	}

	/**
	 * @param salReservationCd the salReservationCd to set
	 */
	public void setSalReservationCd(Integer salReservationCd) {
		this.salReservationCd = salReservationCd;
	}

	/**
	 * @return the ofName
	 */
	@Column("of_name")
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName the ofName to set
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return the goodsGroup
	 */
	@Column("goods_group")
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroup the goodsGroup to set
	 */
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}

	/**
	 * @return the goodsId
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId the goodsId to set
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * @return the goodsName
	 */
	@Column("goods_name")
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * @param goodsName the goodsName to set
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * @return the salesNo
	 */
	@Column("sales_no")
	public Integer getSalesNo() {
		return salesNo;
	}

	/**
	 * @param salesNo the salesNo to set
	 */
	public void setSalesNo(Integer salesNo) {
		this.salesNo = salesNo;
	}

	/**
	 * @return the salesDetailsNo
	 */
	@Column("sales_details_no")
	public Integer getSalesDetailsNo() {
		return salesDetailsNo;
	}

	/**
	 * @param salesDetailsNo the salesDetailsNo to set
	 */
	public void setSalesDetailsNo(Integer salesDetailsNo) {
		this.salesDetailsNo = salesDetailsNo;
	}

	/**
	 * @return the usageFrequency
	 */
	@Column("usage_frequency")
	public Integer getUsageFrequency() {
		return usageFrequency;
	}

	/**
	 * @param usageFrequency the usageFrequency to set
	 */
	public void setUsageFrequency(Integer usageFrequency) {
		this.usageFrequency = usageFrequency;
	}

	/**
	 * @return the deadline
	 */
	@Column("deadline")
	public Integer getDeadline() {
		return deadline;
	}

	/**
	 * @param deadline the deadline to set
	 */
	public void setDeadline(Integer deadline) {
		this.deadline = deadline;
	}

	/**
	 * @return the salesPostingDay
	 */
	@Column("sales_posting_day")
	public Integer getSalesPostingDay() {
		return salesPostingDay;
	}

	/**
	 * @param salesPostingDay the salesPostingDay to set
	 */
	public void setSalesPostingDay(Integer salesPostingDay) {
		this.salesPostingDay = salesPostingDay;
	}

	/**
	 * @return the contractPersonnel
	 */
	@Column("contract_personnel")
	public String getContractPersonnel() {
		return contractPersonnel;
	}

	/**
	 * @param contractPersonnel the contractPersonnel to set
	 */
	public void setContractPersonnel(String contractPersonnel) {
		this.contractPersonnel = contractPersonnel;
	}

	/**
	 * @return the kokyakuCd
	 */
	@Column("kokyaku_cd")
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd the kokyakuCd to set
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return the kyaName
	 */
	@Column("kya_name")
	public String getKyaName() {
		return kyaName;
	}

	/**
	 * @param kyaName the kyaName to set
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 * @return the saleProceeds
	 */
	@Column("sale_proceeds")
	public Integer getSaleProceeds() {
		return saleProceeds;
	}

	/**
	 * @param saleProceeds the saleProceeds to set
	 */
	public void setSaleProceeds(Integer saleProceeds) {
		this.saleProceeds = saleProceeds;
	}

	/**
	 * @return the paymentMethod
	 */
	@Column("payment_method")
	public Integer getPaymentMethod() {
		return paymentMethod;
	}

	/**
	 * @param paymentMethod the paymentMethod to set
	 */
	public void setPaymentMethod(Integer paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	
	/**
	 * @return the status
	 */
	@Column("status")
	public Integer getStatus() {
		return status;
	}

	/**
	 * @param status the status to set
	 */
	public void setStatus(Integer status) {
		this.status = status;
	}
	
	/**
	 * @return the regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser the regUser to set
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}
	
	/**
	 * @return the updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}
	
	/**
	 * 更新日付
	 */
	private Timestamp timestamp;

	/**
	 * @param updUser the updUser to set
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}
	
	/**
	 * @return the salResSalesFlg
	 */
	@Column("sal_res_sales_flg")
	public Integer getSalResSalesFlg() {
		return salResSalesFlg;
	}

	/**
	 * @param salResSalesFlg the salResSalesFlg to set
	 */
	public void setSalResSalesFlg(Integer salResSalesFlg) {
		this.salResSalesFlg = salResSalesFlg;
	}
	
	/**
	 * @return the contractDate
	 */
	@Column("contract_date")
	public Date getContractDate() {
		return contractDate;
	}

	/**
	 * @param contractDate the contractDate to set
	 */
	public void setContractDate(Date contractDate) {
		this.contractDate = contractDate;
	}
	
	/**
	 * @return the useStartDate
	 */
	@Column("use_start_date")
	public Date getUseStartDate() {
		return useStartDate;
	}

	/**
	 * @param useStartDate the useStartDate to set
	 */
	public void setUseStartDate(Date useStartDate) {
		this.useStartDate = useStartDate;
	}

	/**
	 * @return the nextSalesPostingDate
	 */
	@Column("next_sales_posting_date")
	public Date getNextSalesPostingDate() {
		return nextSalesPostingDate;
	}

	/**
	 * @param nextSalesPostingDate the nextSalesPostingDate to set
	 */
	public void setNextSalesPostingDate(Date nextSalesPostingDate) {
		this.nextSalesPostingDate = nextSalesPostingDate;
	}

	/**
	 * @return the expirationDate
	 */
	@Column("expiration_date")
	public Date getExpirationDate() {
		return expirationDate;
	}

	/**
	 * @param expirationDate the expirationDate to set
	 */
	public void setExpirationDate(Date expirationDate) {
		this.expirationDate = expirationDate;
	}

	/**
	 * @return the withdrawalDate
	 */
	@Column("withdrawal_date")
	public Date getWithdrawalDate() {
		return withdrawalDate;
	}

	/**
	 * @param withdrawalDate the withdrawalDate to set
	 */
	public void setWithdrawalDate(Date withdrawalDate) {
		this.withdrawalDate = withdrawalDate;
	}

	/**
	 * @return the regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate the regDate to set
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return the deleteFlag
	 */
	@Column("delete_flag")
	public boolean isDeleteFlag() {
		return deleteFlag;
	}

	/**
	 * @param deleteFlag the deleteFlag to set
	 */
	public void setDeleteFlag(boolean deleteFlag) {
		this.deleteFlag = deleteFlag;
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
	
}
