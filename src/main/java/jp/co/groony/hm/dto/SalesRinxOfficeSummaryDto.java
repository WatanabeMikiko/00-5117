package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 売上集計(店舗／RINX様専用)情報dto
 * @author k.sekihara
 *
 */
@Bean(table="sales_rinx_office_summary")
public class SalesRinxOfficeSummaryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2944109974085739604L;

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
	 * 当月売上
	 */
	private Integer currentMonthSales;
	/**
	 * 先月売上
	 */
	private Integer lastMonthSales;
	/**
	 * 月間最高売上
	 */
	private Integer maxSales;
	/**
	 * 当月月間最高新規単価
	 */
	private Float maxNewUnitPrice;
	/**
	 * 当月月間最高追加額
	 */
	private Float maxAdditionalAmount;
	/**
	 * 当月月間最高紹介人数
	 */
	private Integer maxIntroductionNumber;
	/**
	 * 先月月間最高新規単価
	 */
	private Float lmMaxNewUnitPrice;
	/**
	 * 先月月間最高追加額
	 */
	private Float lmMaxAdditionalAmount;
	/**
	 * 先月月間最高紹介人数
	 */
	private Integer lmMaxIntroductionNumber;
	/**
	 * 過去最高月間最高新規単価
	 */
	private Float rhMaxNewUnitPrice;
	/**
	 * 過去最高月間最高追加額
	 */
	private Float rhMaxAdditionalAmount;
	/**
	 * 過去最高月間最高紹介人数
	 */
	private Integer rhMaxIntroductionNumber;
	/**
	 * 以前の過去最高月間最高新規単価
	 */
	private Float prRhMaxNewUnitPrice;
	/**
	 * 以前の過去最高月間最高追加額
	 */
	private Float prRhMaxAdditionalAmount;
	/**
	 * 以前の過去最高月間最高紹介人数
	 */
	private Integer prRhMaxIntroductionNumber;
	/**
	 * 今月のイベントランキング
	 */
	private Integer eventRanking;
	/**
	 * サロンレジェンド
	 */
	private Integer salonLegend;
	/**
	 * アビリティレジェンド
	 */
	private Integer abilityLegend;
	/**
	 * 先月のイベントランキング
	 */
	private Integer lmEventRanking;
	/**
	 * 以前のサロンレジェンド
	 */
	private Integer lmSalonLegend;
	/**
	 * 以前のアビリティレジェンド
	 */
	private Integer lmAbilityLegend;
	/**
	 * 今月総お役立ち
	 */
	private Integer totalUsefulness;
	/**
	 * 先月総お役立ち
	 */
	private Integer lmTotalUsefulness;
	/**
	 * 今月新規単価
	 */
	private Float newUnitPrice;
	/**
	 * 先月新規単価
	 */
	private Float lmNewUnitPrice;
	/**
	 * 今月追加お役立ち
	 */
	private Integer additionalHelpful;
	/**
	 * 先月追加お役立ち
	 */
	private Integer lmAdditionalHelpful;
	/**
	 * 今月アビリティ単価
	 */
	private Float abilityUnitPrice;
	/**
	 * 先月アビリティ単価
	 */
	private Float lmAbilityUnitPrice;
	/**
	 * 最高総お役立ち
	 */
	private Integer rhTotalUsefulness;
	/**
	 * 以前の最高総お役立ち
	 */
	private Integer prRhTotalUsefulness;
	/**
	 * 最高新規単価
	 */
	private Float rhNewUnitPrice;
	/**
	 * 以前の最高新規単価
	 */
	private Float prRhNewUnitPrice;
	/**
	 * 最高追加お役立ち
	 */
	private Integer rhAdditionalHelpful;
	/**
	 * 以前の最高追加お役立ち
	 */
	private Integer prRhAdditionalHelpful;
	/**
	 * 最高アビリティ単価
	 */
	private Float rhAbilityUnitPrice;
	/**
	 * 以前の最高アビリティ単価
	 */
	private Float prRhAbilityUnitPrice;

	/*----------------------------------------------*/
	/* 表示項目等										*/
	/*----------------------------------------------*/
	/**
	 * 順位
	 */
	private Integer rank;
	/**
	 * 店舗名
	 */
	private String officeName;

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
	 * @return currentMonthSales
	 */
	@Column("current_month_sales")
	public Integer getCurrentMonthSales() {
		return currentMonthSales;
	}

	/**
	 * @param currentMonthSales セットする currentMonthSales
	 */
	public void setCurrentMonthSales(Integer currentMonthSales) {
		this.currentMonthSales = currentMonthSales;
	}

	/**
	 * @return lastMonthSales
	 */
	@Column("last_month_sales")
	public Integer getLastMonthSales() {
		return lastMonthSales;
	}

	/**
	 * @param lastMonthSales セットする lastMonthSales
	 */
	public void setLastMonthSales(Integer lastMonthSales) {
		this.lastMonthSales = lastMonthSales;
	}

	/**
	 * @return maxSales;
	 */
	@Column("max_sales")
	public Integer getMaxSales() {
		return maxSales;
	}

	/**
	 * @param maxSales セットする maxSales
	 */
	public void setMaxSales(Integer maxSales) {
		this.maxSales = maxSales;
	}

	/**
	 * @return maxNewUnitPrice;
	 */
	@Column("max_new_unit_price")
	public Float getMaxNewUnitPrice() {
		return maxNewUnitPrice;
	}

	/**
	 * @param maxNewUnitPrice セットする maxNewUnitPrice
	 */
	public void setMaxNewUnitPrice(Float maxNewUnitPrice) {
		this.maxNewUnitPrice = maxNewUnitPrice;
	}

	/**
	 * @return maxAdditionalAmount;
	 */
	@Column("max_additional_amount")
	public Float getMaxAdditionalAmount() {
		return maxAdditionalAmount;
	}

	/**
	 * @param maxAdditionalAmount セットするmaxAdditionalAmount
	 */
	public void setMaxAdditionalAmount(Float maxAdditionalAmount) {
		this.maxAdditionalAmount = maxAdditionalAmount;
	}

	/**
	 * @return maxIntroductionNumber;
	 */
	@Column("max_introduction_number")
	public Integer getMaxIntroductionNumber() {
		return maxIntroductionNumber;
	}

	/**
	 * @param maxIntroductionNumber セットするmaxIntroductionNumber
	 */
	public void setMaxIntroductionNumber(Integer maxIntroductionNumber) {
		this.maxIntroductionNumber = maxIntroductionNumber;
	}

	@Column("rank")
	public Integer getRank() {
		return rank;
	}

	public void setRank(Integer rank) {
		this.rank = rank;
	}

	@Column("of_name")
	public String getOfficeName() {
		return officeName;
	}

	public void setOfficeName(String officeName) {
		this.officeName = officeName;
	}

	/**
	 * @return lmMaxNewUnitPrice;
	 */
	@Column("lm_max_new_unit_price")
	public Float getLmMaxNewUnitPrice() {
		return lmMaxNewUnitPrice;
	}
	/**
	 * @param lmMaxNewUnitPrice セットするlmMaxNewUnitPrice
	 */
	public void setLmMaxNewUnitPrice(Float lmMaxNewUnitPrice) {
		this.lmMaxNewUnitPrice = lmMaxNewUnitPrice;
	}

	/**
	 * @return lmMaxAdditionalAmount;
	 */
	@Column("lm_max_additional_amount")
	public Float getLmMaxAdditionalAmount() {
		return lmMaxAdditionalAmount;
	}

	/**
	 * @param lmMaxAdditionalAmount セットするlmMaxAdditionalAmount
	 */
	public void setLmMaxAdditionalAmount(Float lmMaxAdditionalAmount) {
		this.lmMaxAdditionalAmount = lmMaxAdditionalAmount;
	}

	/**
	 * @return lmMaxIntroductionNumber;
	 */
	@Column("lm_max_introduction_number")
	public Integer getLmMaxIntroductionNumber() {
		return lmMaxIntroductionNumber;
	}

	/**
	 * @param lmMaxIntroductionNumber セットするlmMaxIntroductionNumber
	 */
	public void setLmMaxIntroductionNumber(Integer lmMaxIntroductionNumber) {
		this.lmMaxIntroductionNumber = lmMaxIntroductionNumber;
	}

	/**
	 * @return rhMaxNewUnitPrice
	 */
	@Column("rh_max_new_unit_price")
	public Float getRhMaxNewUnitPrice() {
		return rhMaxNewUnitPrice;
	}

	/**
	 * @param rhMaxNewUnitPrice セットするrhMaxNewUnitPrice
	 */
	public void setRhMaxNewUnitPrice(Float rhMaxNewUnitPrice) {
		this.rhMaxNewUnitPrice = rhMaxNewUnitPrice;
	}

	/**
	 * @return rhMaxAdditionalAmount
	 */
	@Column("rh_max_additional_amount")
	public Float getRhMaxAdditionalAmount() {
		return rhMaxAdditionalAmount;
	}

	/**
	 *
	 * @param rhMaxAdditionalAmountセットするrhMaxAdditionalAmount
	 */
	public void setRhMaxAdditionalAmount(Float rhMaxAdditionalAmount) {
		this.rhMaxAdditionalAmount = rhMaxAdditionalAmount;
	}

	/**
	 * @return rhMaxIntroductionNumber
	 */
	@Column("rh_max_introduction_number")
	public Integer getRhMaxIntroductionNumber() {
		return rhMaxIntroductionNumber;
	}

	/**
	 * @param rhMaxIntroductionNumber セットするrhMaxIntroductionNumber
	 */
	public void setRhMaxIntroductionNumber(Integer rhMaxIntroductionNumber) {
		this.rhMaxIntroductionNumber = rhMaxIntroductionNumber;
	}

	/**
	 * @return prRhMaxNewUnitPrice
	 */
	@Column("pr_rh_max_new_unit_price")
	public Float getPrRhMaxNewUnitPrice() {
		return prRhMaxNewUnitPrice;
	}

	/**
	 * @param prRhMaxNewUnitPrice セットするprRhMaxNewUnitPrice
	 */
	public void setPrRhMaxNewUnitPrice(Float prRhMaxNewUnitPrice) {
		this.prRhMaxNewUnitPrice = prRhMaxNewUnitPrice;
	}

	/**
	 * @return prRhMaxAdditionalAmount
	 */
	@Column("pr_rh_max_additional_amount")
	public Float getPrRhMaxAdditionalAmount() {
		return prRhMaxAdditionalAmount;
	}

	/**
	 * @param prRhMaxAdditionalAmount セットするprRhMaxAdditionalAmount
	 */
	public void setPrRhMaxAdditionalAmount(Float prRhMaxAdditionalAmount) {
		this.prRhMaxAdditionalAmount = prRhMaxAdditionalAmount;
	}

	/**
	 * @return  prRhMaxIntroductionNumber
	 */
	@Column("pr_rh_max_introduction_number")
	public Integer getPrRhMaxIntroductionNumber() {
		return prRhMaxIntroductionNumber;
	}

	/**
	 * @param prRhMaxIntroductionNumber セットするprRhMaxIntroductionNumber
	 */
	public void setPrRhMaxIntroductionNumber(Integer prRhMaxIntroductionNumber) {
		this.prRhMaxIntroductionNumber = prRhMaxIntroductionNumber;
	}

	@Column("salon_legend")
	public Integer getSalonLegend() {
		return salonLegend;
	}

	public void setSalonLegend(Integer salonLegend) {
		this.salonLegend = salonLegend;
	}

	@Column("ability_legend")
	public Integer getAbilityLegend() {
		return abilityLegend;
	}

	public void setAbilityLegend(Integer abilityLegend) {
		this.abilityLegend = abilityLegend;
	}

	@Column("lm_salon_legend")
	public Integer getLmSalonLegend() {
		return lmSalonLegend;
	}

	public void setLmSalonLegend(Integer lmSalonLegend) {
		this.lmSalonLegend = lmSalonLegend;
	}

	@Column("lm_ability_legend")
	public Integer getLmAbilityLegend() {
		return lmAbilityLegend;
	}

	public void setLmAbilityLegend(Integer lmAbilityLegend) {
		this.lmAbilityLegend = lmAbilityLegend;
	}

	@Column("event_ranking")
	public Integer getEventRanking() {
		return eventRanking;
	}

	public void setEventRanking(Integer eventRanking) {
		this.eventRanking = eventRanking;
	}

	@Column("lm_event_ranking")
	public Integer getLmEventRanking() {
		return lmEventRanking;
	}

	public void setLmEventRanking(Integer lmEventRanking) {
		this.lmEventRanking = lmEventRanking;
	}

	/**
	 * @return totalUsefulness
	 */
	public Integer getTotalUsefulness() {
		return totalUsefulness;
	}

	/**
	 * @param totalUsefulness セットする totalUsefulness
	 */
	public void setTotalUsefulness(Integer totalUsefulness) {
		this.totalUsefulness = totalUsefulness;
	}

	/**
	 * @return lmTotalUsefulness
	 */
	public Integer getLmTotalUsefulness() {
		return lmTotalUsefulness;
	}

	/**
	 * @param lmTotalUsefulness セットする lmTotalUsefulness
	 */
	public void setLmTotalUsefulness(Integer lmTotalUsefulness) {
		this.lmTotalUsefulness = lmTotalUsefulness;
	}

	/**
	 * @return newUnitPrice
	 */
	public Float getNewUnitPrice() {
		return newUnitPrice;
	}

	/**
	 * @param newUnitPrice セットする newUnitPrice
	 */
	public void setNewUnitPrice(Float newUnitPrice) {
		this.newUnitPrice = newUnitPrice;
	}

	/**
	 * @return lmNewUnitPrice
	 */
	public Float getLmNewUnitPrice() {
		return lmNewUnitPrice;
	}

	/**
	 * @param lmNewUnitPrice セットする lmNewUnitPrice
	 */
	public void setLmNewUnitPrice(Float lmNewUnitPrice) {
		this.lmNewUnitPrice = lmNewUnitPrice;
	}

	/**
	 * @return additionalHelpful
	 */
	public Integer getAdditionalHelpful() {
		return additionalHelpful;
	}

	/**
	 * @param additionalHelpful セットする additionalHelpful
	 */
	public void setAdditionalHelpful(Integer additionalHelpful) {
		this.additionalHelpful = additionalHelpful;
	}

	/**
	 * @return lmAdditionalHelpful
	 */
	public Integer getLmAdditionalHelpful() {
		return lmAdditionalHelpful;
	}

	/**
	 * @param lmAdditionalHelpful セットする lmAdditionalHelpful
	 */
	public void setLmAdditionalHelpful(Integer lmAdditionalHelpful) {
		this.lmAdditionalHelpful = lmAdditionalHelpful;
	}

	/**
	 * @return abilityUnitPrice
	 */
	public Float getAbilityUnitPrice() {
		return abilityUnitPrice;
	}

	/**
	 * @param abilityUnitPrice セットする abilityUnitPrice
	 */
	public void setAbilityUnitPrice(Float abilityUnitPrice) {
		this.abilityUnitPrice = abilityUnitPrice;
	}

	/**
	 * @return lmAbilityUnitPrice
	 */
	public Float getLmAbilityUnitPrice() {
		return lmAbilityUnitPrice;
	}

	/**
	 * @param lmAbilityUnitPrice セットする lmAbilityUnitPrice
	 */
	public void setLmAbilityUnitPrice(Float lmAbilityUnitPrice) {
		this.lmAbilityUnitPrice = lmAbilityUnitPrice;
	}

	/**
	 * @return rhTotalUsefulness
	 */
	public Integer getRhTotalUsefulness() {
		return rhTotalUsefulness;
	}

	/**
	 * @param rhTotalUsefulness セットする rhTotalUsefulness
	 */
	public void setRhTotalUsefulness(Integer rhTotalUsefulness) {
		this.rhTotalUsefulness = rhTotalUsefulness;
	}

	/**
	 * @return prRhTotalUsefulness
	 */
	public Integer getPrRhTotalUsefulness() {
		return prRhTotalUsefulness;
	}

	/**
	 * @param prRhTotalUsefulness セットする prRhTotalUsefulness
	 */
	public void setPrRhTotalUsefulness(Integer prRhTotalUsefulness) {
		this.prRhTotalUsefulness = prRhTotalUsefulness;
	}

	/**
	 * @return rhNewUnitPrice
	 */
	public Float getRhNewUnitPrice() {
		return rhNewUnitPrice;
	}

	/**
	 * @param rhNewUnitPrice セットする rhNewUnitPrice
	 */
	public void setRhNewUnitPrice(Float rhNewUnitPrice) {
		this.rhNewUnitPrice = rhNewUnitPrice;
	}

	/**
	 * @return prRhNewUnitPrice
	 */
	public Float getPrRhNewUnitPrice() {
		return prRhNewUnitPrice;
	}

	/**
	 * @param prRhNewUnitPrice セットする prRhNewUnitPrice
	 */
	public void setPrRhNewUnitPrice(Float prRhNewUnitPrice) {
		this.prRhNewUnitPrice = prRhNewUnitPrice;
	}

	/**
	 * @return rhAdditionalHelpful
	 */
	public Integer getRhAdditionalHelpful() {
		return rhAdditionalHelpful;
	}

	/**
	 * @param rhAdditionalHelpful セットする rhAdditionalHelpful
	 */
	public void setRhAdditionalHelpful(Integer rhAdditionalHelpful) {
		this.rhAdditionalHelpful = rhAdditionalHelpful;
	}

	/**
	 * @return prRhAdditionalHelpful
	 */
	public Integer getPrRhAdditionalHelpful() {
		return prRhAdditionalHelpful;
	}

	/**
	 * @param prRhAdditionalHelpful セットする prRhAdditionalHelpful
	 */
	public void setPrRhAdditionalHelpful(Integer prRhAdditionalHelpful) {
		this.prRhAdditionalHelpful = prRhAdditionalHelpful;
	}

	/**
	 * @return rhAbilityUnitPrice
	 */
	public Float getRhAbilityUnitPrice() {
		return rhAbilityUnitPrice;
	}

	/**
	 * @param rhAbilityUnitPrice セットする rhAbilityUnitPrice
	 */
	public void setRhAbilityUnitPrice(Float rhAbilityUnitPrice) {
		this.rhAbilityUnitPrice = rhAbilityUnitPrice;
	}

	/**
	 * @return prRhAbilityUnitPrice
	 */
	public Float getPrRhAbilityUnitPrice() {
		return prRhAbilityUnitPrice;
	}

	/**
	 * @param prRhAbilityUnitPrice セットする prRhAbilityUnitPrice
	 */
	public void setPrRhAbilityUnitPrice(Float prRhAbilityUnitPrice) {
		this.prRhAbilityUnitPrice = prRhAbilityUnitPrice;
	}
}
