package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="seikyu_toukei_monthly_summary_receipt")
public class SeikyuToukeiMonthlySummaryReceiptDto {

	private Integer companyCd;
	private Integer officeCd;
	private String openDate;
	private String primaryItemKbn;
	private Integer receiptKindId;
	private String receiptKindName;
	private Integer karteCount;
	private Integer visitCount;
	private Integer totalInjuredCount;
	private Integer onePart;
	private Integer twoPart;
	private Integer threePart;
	private Integer fourPart;
	private Integer fiveOrMorePart;
	private Integer copaymentAmount;
	private Integer billingAmount;
	private Integer totalAmount;
	private String regUser;
	private Timestamp regDate;
	private String updUser;
	private Timestamp updDate;
	private Float karteOfVisitCountRate;
	private Float karteOfInjuredCountRate;
	private Float karteOfTotalAmountRate;
	private String karteOfVisitCountRateDsp;
	private String karteOfInjuredCountRateDsp;
	private String karteOfTotalAmountRateDsp;

	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	@Column("open_date")
	public String getOpenDate() {
		return openDate;
	}

	public void setOpenDate(String openDate) {
		this.openDate = openDate;
	}

	@Column("receipt_kind_id")
	public Integer getReceiptKindId() {
		return receiptKindId;
	}

	public void setReceiptKindId(Integer receiptKindId) {
		this.receiptKindId = receiptKindId;
	}

	@Column("receipt_kind_name")
	public String getReceiptKindName() {
		return receiptKindName;
	}

	public void setReceiptKindName(String receiptKindName) {
		this.receiptKindName = receiptKindName;
	}

	@Column("primary_item_kbn")
	public String getPrimaryItemKbn() {
		return primaryItemKbn;
	}

	public void setPrimaryItemKbn(String primaryItemKbn) {
		this.primaryItemKbn = primaryItemKbn;
	}

	@Column("karte_count")
	public Integer getKarteCount() {
		return karteCount;
	}

	public void setKarteCount(Integer karteCount) {
		this.karteCount = karteCount;
	}

	@Column("visit_count")
	public Integer getVisitCount() {
		return visitCount;
	}

	public void setVisitCount(Integer visitCount) {
		this.visitCount = visitCount;
	}

	@Column("total_injured_count")
	public Integer getTotalInjuredCount() {
		return totalInjuredCount;
	}

	public void setTotalInjuredCount(Integer totalInjuredCount) {
		this.totalInjuredCount = totalInjuredCount;
	}

	@Column("one_part")
	public Integer getOnePart() {
		return onePart;
	}

	public void setOnePart(Integer onePart) {
		this.onePart = onePart;
	}

	@Column("two_part")
	public Integer getTwoPart() {
		return twoPart;
	}

	public void setTwoPart(Integer twoPart) {
		this.twoPart = twoPart;
	}

	@Column("three_part")
	public Integer getThreePart() {
		return threePart;
	}

	public void setThreePart(Integer threePart) {
		this.threePart = threePart;
	}

	@Column("four_part")
	public Integer getFourPart() {
		return fourPart;
	}

	public void setFourPart(Integer fourPart) {
		this.fourPart = fourPart;
	}

	@Column("five_or_more_part")
	public Integer getFiveOrMorePart() {
		return fiveOrMorePart;
	}

	public void setFiveOrMorePart(Integer fiveOrMorePart) {
		this.fiveOrMorePart = fiveOrMorePart;
	}

	@Column("copayment_amount")
	public Integer getCopaymentAmount() {
		return copaymentAmount;
	}

	public void setCopaymentAmount(Integer copaymentAmount) {
		this.copaymentAmount = copaymentAmount;
	}

	@Column("billing_amount")
	public Integer getBillingAmount() {
		return billingAmount;
	}

	public void setBillingAmount(Integer billingAmount) {
		this.billingAmount = billingAmount;
	}

	@Column("total_amount")
	public Integer getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Integer totalAmount) {
		this.totalAmount = totalAmount;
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

	public Float getKarteOfVisitCountRate() {
		return karteOfVisitCountRate;
	}

	public void setKarteOfVisitCountRate(Float karteOfVisitCountRate) {
		this.karteOfVisitCountRate = karteOfVisitCountRate;
	}

	public Float getKarteOfInjuredCountRate() {
		return karteOfInjuredCountRate;
	}

	public void setKarteOfInjuredCountRate(Float karteOfInjuredCountRate) {
		this.karteOfInjuredCountRate = karteOfInjuredCountRate;
	}

	public Float getKarteOfTotalAmountRate() {
		return karteOfTotalAmountRate;
	}

	public void setKarteOfTotalAmountRate(Float karteOfTotalAmountRate) {
		this.karteOfTotalAmountRate = karteOfTotalAmountRate;
	}

	public String getKarteOfVisitCountRateDsp() {
		return karteOfVisitCountRateDsp;
	}

	public void setKarteOfVisitCountRateDsp(String karteOfVisitCountRateDsp) {
		this.karteOfVisitCountRateDsp = karteOfVisitCountRateDsp;
	}

	public String getKarteOfInjuredCountRateDsp() {
		return karteOfInjuredCountRateDsp;
	}

	public void setKarteOfInjuredCountRateDsp(String karteOfInjuredCountRateDsp) {
		this.karteOfInjuredCountRateDsp = karteOfInjuredCountRateDsp;
	}

	public String getKarteOfTotalAmountRateDsp() {
		return karteOfTotalAmountRateDsp;
	}

	public void setKarteOfTotalAmountRateDsp(String karteOfTotalAmountRateDsp) {
		this.karteOfTotalAmountRateDsp = karteOfTotalAmountRateDsp;
	}

}
