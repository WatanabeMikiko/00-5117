/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.List;

import jp.co.groony.util.GrStr;


/**
 * 売上実績DTO
 * @author shirokawa
 *
 */
public class SalesResultsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5553788149223600756L;

	/**
	 * 日付
	 */
	private Timestamp srOpenDate;

	/**
	 * 時間帯
	 */
	private Timestamp srTimely;

	/**
	 * 曜日コード
	 */
	private String srWeekCd;

	/**
	 * 曜日テキスト
	 */
	private String srWeekText;

	/**
	 * 営業店舗数
	 */
	private Integer srOpenTenpoCnt;

	/**
	 * 店舗数
	 */
	private Integer srTenpoCnt;

	/**
	 * 割引前売上
	 */
	private Long srSalGoodsSubtotal;

	/**
	 * 割引額
	 */
	private Integer srDiscount;

	/**
	 * 売上実績
	 */
	private Long srSalTotal;

	/**
	 * 売上実績累計
	 */
	private Long srSalTotalCumulative = 0L;

	/**
	 * チャージチケット利用
	 */
	private Long chargeTicketsUsed;

	/**
	 * 目標
	 */
	private Long srObjectivesProceeds;

	/**
	 * 達成度
	 */
	private BigDecimal srAchievement;

	/**
	 * 客数
	 */
	private Integer srHeadCount;

	/**
	 * 客数累計
	 */
	private Integer srHeadCountCumulative = 0;

	/**
	 * 組数
	 */
	private Integer srGroupCount;

	/**
	 * 新規
	 */
	private Integer srFirstHeadCount;

	/**
	 * リピート
	 */
	private Integer srRepeaterHeadCount;

	/**
	 * 客単価
	 */
	private BigDecimal srSalTotalPerHeadCnt;

	/**
	 * 組単価
	 */
	private BigDecimal srSalTotalPerGroupCnt;

	/**
	 * 部門売上リスト
	 */
	private List<Integer> srGoodsSectionSalesItems;

	/**
	 * 商品グループ売上リスト
	 */
	private List<GoodsGroupExpDto> srGoodsGroupSalesItems;

	/**
	 * 手数料
	 */
	private Long salSettlementFee;

	/**
	 * 送料
	 */
	private Long salPostage;

	/**
	 * 現金売上
	 */
	private Long salSaleProceedsCash;

	/**
	 * クレジット売上
	 */
	private Long salSaleProceedsCredit;

	/**
	 * 商品券売上
	 */
	private Long salSaleProceedsTicket;

	/**
	 * 売掛金売上
	 */
	private Long salSaleProceedsReceivable;

	/**
	 * 現金売上累計
	 */
	private Long salSaleProceedsCashCumulative = 0L;

	/**
	 * クレジット売上累計
	 */
	private Long salSaleProceedsCreditCumulative = 0L;

	/**
	 * 商品券売上累計
	 */
	private Long salSaleProceedsTicketCumulative = 0L;

	/**
	 * 売掛金売上累計
	 */
	private Long salSaleProceedsReceivableCumulative = 0L;

	/**
	 * 売掛金入金
	 */
	private Long receivablePayment;

	/**
	 * 売掛入金累計
	 */
	private Long receivablePaymentCumulative = 0L;

	/**
	 * @return srTimely
	 */
	public Timestamp getSrTimely() {
		return srTimely;
	}

	/**
	 * @param srTimely 設定する srTimely
	 */
	public void setSrTimely(Timestamp srTimely) {
		this.srTimely = srTimely;
	}

	/**
	 * @return srAchievement
	 */
	public BigDecimal getSrAchievement() {
		return srAchievement;
	}

	/**
	 * @param srAchievement 設定する srAchievement
	 */
	public void setSrAchievement(BigDecimal srAchievement) {
		this.srAchievement = srAchievement;
	}

	/**
	 * @return srDiscount
	 */
	public Integer getSrDiscount() {
		return srDiscount;
	}

	/**
	 * @param srDiscount 設定する srDiscount
	 */
	public void setSrDiscount(Integer srDiscount) {
		this.srDiscount = srDiscount;
	}

	/**
	 * @return srFirstHeadCount
	 */
	public Integer getSrFirstHeadCount() {
		return srFirstHeadCount;
	}

	/**
	 * @param srFirstHeadCount 設定する srFirstHeadCount
	 */
	public void setSrFirstHeadCount(Integer srFirstHeadCount) {
		this.srFirstHeadCount = srFirstHeadCount;
	}

	/**
	 * @return srGoodsGroupSalesItems
	 */
	public List<GoodsGroupExpDto> getSrGoodsGroupSalesItems() {
		return srGoodsGroupSalesItems;
	}

	/**
	 * @param srGoodsGroupSalesItems 設定する srGoodsGroupSalesItems
	 */
	public void setSrGoodsGroupSalesItems(List<GoodsGroupExpDto> srGoodsGroupSalesItems) {
		this.srGoodsGroupSalesItems = srGoodsGroupSalesItems;
	}

	/**
	 * @return srHeadCount
	 */
	public Integer getSrHeadCount() {
		return srHeadCount;
	}

	/**
	 * @param srHeadCount 設定する srHeadCount
	 */
	public void setSrHeadCount(Integer srHeadCount) {
		this.srHeadCount = srHeadCount;
	}

	/**
	 * @return srObjectivesProceeds
	 */
	public Long getSrObjectivesProceeds() {
		return srObjectivesProceeds;
	}

	/**
	 * @param srObjectivesProceeds 設定する srObjectivesProceeds
	 */
	public void setSrObjectivesProceeds(Long srObjectivesProceeds) {
		this.srObjectivesProceeds = srObjectivesProceeds;
	}

	/**
	 * @return srOpenDate
	 */
	public Timestamp getSrOpenDate() {
		return srOpenDate;
	}

	/**
	 * @param srOpenDate 設定する srOpenDate
	 */
	public void setSrOpenDate(Timestamp srOpenDate) {
		this.srOpenDate = srOpenDate;
	}

	/**
	 * @return srRepeaterHeadCount
	 */
	public Integer getSrRepeaterHeadCount() {
		return srRepeaterHeadCount;
	}

	/**
	 * @param srRepeaterHeadCount 設定する srRepeaterHeadCount
	 */
	public void setSrRepeaterHeadCount(Integer srRepeaterHeadCount) {
		this.srRepeaterHeadCount = srRepeaterHeadCount;
	}

	/**
	 * @return srSalTotal
	 */
	public Long getSrSalTotal() {
		return srSalTotal;
	}

	/**
	 * @param srSalTotal 設定する srSalTotal
	 */
	public void setSrSalTotal(Long srSalTotal) {
		this.srSalTotal = srSalTotal;
	}

	/**
	 * @return srSalGoodsSubtotal
	 */
	public Long getSrSalGoodsSubtotal() {
		return srSalGoodsSubtotal;
	}

	/**
	 * @param srSalGoodsSubtotal 設定する srSalSubtotal
	 */
	public void setSrSalGoodsSubtotal(Long srSalGoodsSubtotal) {
		this.srSalGoodsSubtotal = srSalGoodsSubtotal;
	}

	/**
	 * @return srSalTotalPerHeadCnt
	 */
	public BigDecimal getSrSalTotalPerHeadCnt() {
		return srSalTotalPerHeadCnt;
	}

	/**
	 * @param srSalTotalPerHeadCnt 設定する srSalTotalPerHeadCnt
	 */
	public void setSrSalTotalPerHeadCnt(BigDecimal srSalTotalPerHeadCnt) {
		this.srSalTotalPerHeadCnt = srSalTotalPerHeadCnt;
	}

	/**
	 * @return srWeekCd
	 */
	public String getSrWeekCd() {
		return srWeekCd;
	}

	/**
	 * @param srWeekCd 設定する srWeekCd
	 */
	public void setSrWeekCd(String srWeekCd) {
		this.srWeekCd = srWeekCd;
	}

	/**
	 * @return srWeekText
	 */
	public String getSrWeekText() {
		return srWeekText;
	}

	/**
	 * @param srWeekText 設定する srWeekText
	 */
	public void setSrWeekText(String srWeekText) {
		this.srWeekText = srWeekText;
	}

	/**
	 * @return srGroupCount
	 */
	public Integer getSrGroupCount() {
		return srGroupCount;
	}

	/**
	 * @param srGroupCount 設定する srGroupCount
	 */
	public void setSrGroupCount(Integer srGroupCount) {
		this.srGroupCount = srGroupCount;
	}

	/**
	 * @return srSalTotalPerGroupCnt
	 */
	public BigDecimal getSrSalTotalPerGroupCnt() {
		return srSalTotalPerGroupCnt;
	}

	/**
	 * @param srSalTotalPerGroupCnt 設定する srSalTotalPerGroupCnt
	 */
	public void setSrSalTotalPerGroupCnt(BigDecimal srSalTotalPerGroupCnt) {
		this.srSalTotalPerGroupCnt = srSalTotalPerGroupCnt;
	}

	/**
	 * @return srObjectivesProceedsDisp
	 */
	public String getSrObjectivesProceedsDisp() {
		if(this.srObjectivesProceeds != null){
			return new DecimalFormat("#,##0").format(this.srObjectivesProceeds);
		}else{
			return "-";
		}
	}

	/**
	 * @return srAchievementDisp
	 */
	public String getSrAchievementDisp() {
		if(this.srAchievement != null){
			return GrStr.fractionSpace(this.srAchievement.multiply(new BigDecimal(100)).toString(), 1, "&nbsp;", true);
		}else{
			return "-";
		}
	}

	/**
	 * @return srAchievementCsvDisp
	 */
	public String getSrAchievementCsvDisp() {
		if(this.srAchievement != null){
			return GrStr.fractionSpace(this.srAchievement.multiply(new BigDecimal(100)).toString(), 1, "", true);
		}else{
			return "-";
		}
	}

	/**
	 * @return srSalTotalPerHeadCntDisp
	 */
	public String getSrSalTotalPerHeadCntDisp() {
		if (this.srSalTotalPerHeadCnt != null) {
			return GrStr.fractionSpace(this.srSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);
		} else {
			return GrStr.fractionSpace("0", 1, "&nbsp;", true);
		}
	}

	/**
	 * @return srSalTotalPerGroupCntDisp
	 */
	public String getSrSalTotalPerGroupCntDisp() {
		if (this.srSalTotalPerGroupCnt != null) {
			return GrStr.fractionSpace(this.srSalTotalPerGroupCnt.toString(), 1, "&nbsp;", true);
		} else {
			return GrStr.fractionSpace("0", 1, "&nbsp;", true);
		}
	}

	/**
	 * @return srOpenTenpoCnt
	 */
	public Integer getSrOpenTenpoCnt() {
		return srOpenTenpoCnt;
	}

	/**
	 * @param srOpenTenpoCnt 設定する srOpenTenpoCnt
	 */
	public void setSrOpenTenpoCnt(Integer srOpenTenpoCnt) {
		this.srOpenTenpoCnt = srOpenTenpoCnt;
	}

	/**
	 * @return srTenpoCnt
	 */
	public Integer getSrTenpoCnt() {
		return srTenpoCnt;
	}

	/**
	 * @param srTenpoCnt 設定する srTenpoCnt
	 */
	public void setSrTenpoCnt(Integer srTenpoCnt) {
		this.srTenpoCnt = srTenpoCnt;
	}

	/**
	 * @return salSettlementFee
	 */
	public Long getSalSettlementFee() {
		return salSettlementFee;
	}

	/**
	 * @param salSettlementFee セットする salSettlementFee
	 */
	public void setSalSettlementFee(Long salSettlementFee) {
		this.salSettlementFee = salSettlementFee;
	}

	/**
	 * @return salPostage
	 */
	public Long getSalPostage() {
		return salPostage;
	}

	/**
	 * @param salPostage セットする salPostage
	 */
	public void setSalPostage(Long salPostage) {
		this.salPostage = salPostage;
	}

	/**
	 * @return salSaleProceedsCash
	 */
	public Long getSalSaleProceedsCash() {
		return salSaleProceedsCash;
	}

	/**
	 * @param salSaleProceedsCash セットする salSaleProceedsCash
	 */
	public void setSalSaleProceedsCash(Long salSaleProceedsCash) {
		this.salSaleProceedsCash = salSaleProceedsCash;
	}

	/**
	 * @return salSaleProceedsCredit
	 */
	public Long getSalSaleProceedsCredit() {
		return salSaleProceedsCredit;
	}

	/**
	 * @param salSaleProceedsCredit セットする salSaleProceedsCredit
	 */
	public void setSalSaleProceedsCredit(Long salSaleProceedsCredit) {
		this.salSaleProceedsCredit = salSaleProceedsCredit;
	}

	/**
	 * @return salSaleProceedsTicket
	 */
	public Long getSalSaleProceedsTicket() {
		return salSaleProceedsTicket;
	}

	/**
	 * @param salSaleProceedsTicket セットする salSaleProceedsTicket
	 */
	public void setSalSaleProceedsTicket(Long salSaleProceedsTicket) {
		this.salSaleProceedsTicket = salSaleProceedsTicket;
	}

	/**
	 * @return salSaleProceedsReceivable
	 */
	public Long getSalSaleProceedsReceivable() {
		return salSaleProceedsReceivable;
	}

	/**
	 * @param salSaleProceedsReceivable セットする salSaleProceedsReceivable
	 */
	public void setSalSaleProceedsReceivable(Long salSaleProceedsReceivable) {
		this.salSaleProceedsReceivable = salSaleProceedsReceivable;
	}

	/**
	 * @return srGoodsSectionSalesItems
	 */
	public List<Integer> getSrGoodsSectionSalesItems() {
		return srGoodsSectionSalesItems;
	}

	/**
	 * @param srGoodsSectionSalesItems セットする srGoodsSectionSalesItems
	 */
	public void setSrGoodsSectionSalesItems(List<Integer> srGoodsSectionSalesItems) {
		this.srGoodsSectionSalesItems = srGoodsSectionSalesItems;
	}

	/**
	 * @return receivablePayment
	 */
	public Long getReceivablePayment() {
		return receivablePayment;
	}

	/**
	 * @param receivablePayment セットする receivablePayment
	 */
	public void setReceivablePayment(Long receivablePayment) {
		this.receivablePayment = receivablePayment;
	}

	/**
	 * @return srSalTotalCumulative
	 */
	public Long getSrSalTotalCumulative() {
		return srSalTotalCumulative;
	}

	/**
	 * @param srSalTotalCumulative セットする srSalTotalCumulative
	 */
	public void setSrSalTotalCumulative(Long srSalTotalCumulative) {
		this.srSalTotalCumulative = srSalTotalCumulative;
	}

	/**
	 * @return srHeadCountCumulative
	 */
	public Integer getSrHeadCountCumulative() {
		return srHeadCountCumulative;
	}

	/**
	 * @param srHeadCountCumulative セットする srHeadCountCumulative
	 */
	public void setSrHeadCountCumulative(Integer srHeadCountCumulative) {
		this.srHeadCountCumulative = srHeadCountCumulative;
	}

	/**
	 * @return salSaleProceedsCashCumulative
	 */
	public Long getSalSaleProceedsCashCumulative() {
		return salSaleProceedsCashCumulative;
	}

	/**
	 * @param salSaleProceedsCashCumulative セットする salSaleProceedsCashCumulative
	 */
	public void setSalSaleProceedsCashCumulative(Long salSaleProceedsCashCumulative) {
		this.salSaleProceedsCashCumulative = salSaleProceedsCashCumulative;
	}

	/**
	 * @return salSaleProceedsCreditCumulative
	 */
	public Long getSalSaleProceedsCreditCumulative() {
		return salSaleProceedsCreditCumulative;
	}

	/**
	 * @param salSaleProceedsCreditCumulative セットする salSaleProceedsCreditCumulative
	 */
	public void setSalSaleProceedsCreditCumulative(Long salSaleProceedsCreditCumulative) {
		this.salSaleProceedsCreditCumulative = salSaleProceedsCreditCumulative;
	}

	/**
	 * @return salSaleProceedsTicketCumulative
	 */
	public Long getSalSaleProceedsTicketCumulative() {
		return salSaleProceedsTicketCumulative;
	}

	/**
	 * @param salSaleProceedsTicketCumulative セットする salSaleProceedsTicketCumulative
	 */
	public void setSalSaleProceedsTicketCumulative(Long salSaleProceedsTicketCumulative) {
		this.salSaleProceedsTicketCumulative = salSaleProceedsTicketCumulative;
	}

	/**
	 * @return salSaleProceedsReceivableCumulative
	 */
	public Long getSalSaleProceedsReceivableCumulative() {
		return salSaleProceedsReceivableCumulative;
	}

	/**
	 * @param salSaleProceedsReceivableCumulative セットする salSaleProceedsReceivableCumulative
	 */
	public void setSalSaleProceedsReceivableCumulative(Long salSaleProceedsReceivableCumulative) {
		this.salSaleProceedsReceivableCumulative = salSaleProceedsReceivableCumulative;
	}

	/**
	 * @return receivablePaymentCumulative
	 */
	public Long getReceivablePaymentCumulative() {
		return receivablePaymentCumulative;
	}

	/**
	 * @param receivablePaymentCumulative セットする receivablePaymentCumulative
	 */
	public void setReceivablePaymentCumulative(Long receivablePaymentCumulative) {
		this.receivablePaymentCumulative = receivablePaymentCumulative;
	}

	/**
	 * @return chargeTicketsUsed
	 */
	public Long getChargeTicketsUsed() {
		return chargeTicketsUsed;
	}

	/**
	 * @param chargeTicketsUsed セットする chargeTicketsUsed
	 */
	public void setChargeTicketsUsed(Long chargeTicketsUsed) {
		this.chargeTicketsUsed = chargeTicketsUsed;
	}

}