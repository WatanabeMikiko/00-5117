/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.util.GrStr;


/**
 * 店舗実績集計表DTO
 * @author t.yasojima
 *
 */
public class TenpoJissekiDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 4143105613062834586L;


	/**
	 * 順位
	 */
	private Integer rankingNo;

	/**
	 * オフィスコード
	 */
	private Integer thOfficeCd;

	/**
	 * 店舗グループ番号
	 */
	private Integer thTenpoGroupNo;

	/**
	 * 店舗グループ名
	 */
	private String thTenpoGroupName;

	/**
	 * 店舗グループ区分（全店：0、単独：1）
	 */
	private String thTenpoGroupKbn;

	/**
	 * 総売上
	 */
	private Long thSalTotal;

	/**
	 * 総客数
	 */
	private Long thHeadCount;

	/**
	 * 客単価(全体単価）
	 */
	private BigDecimal thSalTotalPerHeadCnt;

	/**
	 * 技術売上（チケット込み）
	 */
	private Long gijutsuUriage;

	/**
	 * 技術客数（チケット込み）
	 */
	private Long gijutsuKyakusu;

	/**
	 * 店販売上(社販込み）
	 */
	private Long tenpanUriage;

	/**
	 * 店販客数（社販込み）
	 */
	private Long tenpanKyakusu;

	/**
	 * 指名技術売上
	 */
	private Long shimeiGijutsuUriage;

	/**
	 * 指名技術客数
	 */
	private Long shimeiGijutsuKyakusu;

	/**
	 * フリー技術売上
	 */
	private Long freeGijutsuUriage;

	/**
	 * フリー技術客数
	 */
	private Long freeGijutsuKyakusu;

	/**
	 * チケット販売売上
	 */
	private Long ticketUriage;

	/**
	 * チケット販売客数
	 */
	private Long ticketKyakusu;

	/**
	 * 店販売上(社販抜き）
	 */
	private Long tenpanSyahannukiUriage;

	/**
	 * 店販客数(社販抜き）
	 */
	private Long tenpanSyahannukiKyakusu;

	/**
	 * 社販売上
	 */
	private Long syahanUriage;

	/**
	 * 指名料金売上
	 */
	private Long shimeiryoukinUriage;

	/**
	 * 入会金売上
	 */
	private Long nyukaikinUriage;

	/**
	 * 解約料
	 */
	private Long cancellationFee;

	/**
	 * 社販購入者数
	 */
	private Long syahanKonyusyasu;

	/**
	 * 客単価（技術単価）
	 */
	private BigDecimal gijutsuTanka;

	/**
	 * 客単価（店販単価）
	 */
	private BigDecimal tenpanTanka;


	/**
	 * 売上実績開始日
	 */
	private Timestamp uriageStartDate;

	/**
	 * 客単価（店販単価）
	 */
	private Timestamp uriageEndDate;

	/**
	 * 手数料
	 */
	private Long salSettlementFee;

	/**
	 * 送料
	 */
	private Long salPostage;

	/**
	 * 店舗略称
	 */
	private String ofShortName;

	/**
	 * アゲイン数
	 */
	private Long againCount;

	/**
	 * キャンセル数
	 */
	private Long cancelCount;

	/**
	 * 女性客売上
	 */
	private Long sexFemaleCustomerSales;
	/**
	 * 男性客売上
	 */
	private Long sexManCustomerSales;
	/**
	 * 性別不明客売上
	 */
	private Long sexOtherCustomerSales;
	/**
	 * 女性客(客数)
	 */
	private Long sexFemaleCount;
	/**
	 * 男性客(客数)
	 */
	private Long sexManCount;
	/**
	 * 性別不明客(客数)
	 */
	private Long sexOtherCount;
	/**
	 *  新規客再来率
	 */
	private String visitFirst3MonthDisp;
	/**
	 * 2回目客再来率
	 */
	private String visitSecond3MonthDisp;
	/**
	 * 3回目客再来率
	 */
	private String visitThird3MonthDisp;
	/**
	 * 固定客再来率
	 */
	private String visitFourth3MonthDisp;
	/**
	 * 総再来率
	 */
	private String visitTotal3MonthDisp;

	/**
	 * 部門別売上
	 */
	private List<Integer> goodsSectionSalesItems;

	/**
	 * 技術売上(チケット抜き）
	 */
	private Long gijutsuTicketnukiUriage;

	/**
	 * 技術客数(チケット抜き）
	 */
	private Long gijutsuTicketnukiKyakusu;

	/**
	 * チケット利用額
	 */
	private Long ticketUsed;

	/**
	 * 金種別 現金売上
	 */
	private Long salesCash;

	/**
	 * 金種別 現金客数
	 */
	private Long salesCashKyakusu;

	/**
	 * 金種別 クレジット売上
	 */
	private Long salesCredit;

	/**
	 * 金種別 クレジット客数
	 */
	private Long salesCreditKyakusu;

	/**
	 * 金種別 金券売上
	 */
	private Long salesTicket;

	/**
	 * 金種別 金券客数
	 */
	private Long salesTicketKyakusu;

	/**
	 * @return rankingNo
	 */
	public Integer getRankingNo() {
		return rankingNo;
	}

	/**
	 * @param rankingNo セットする rankingNo
	 */
	public void setRankingNo(Integer rankingNo) {
		this.rankingNo = rankingNo;
	}

	/**
	 * @return thHeadCount
	 */
	public Long getThHeadCount() {
		return thHeadCount;
	}

	/**
	 * @param thHeadCount 設定する thHeadCount
	 */
	public void setThHeadCount(Long thHeadCount) {
		this.thHeadCount = thHeadCount;
	}

	/**
	 * @return thSalTotal
	 */
	public Long getThSalTotal() {
		return thSalTotal;
	}

	/**
	 * @param thSalTotal 設定する thSalTotal
	 */
	public void setThSalTotal(Long thSalTotal) {
		this.thSalTotal = thSalTotal;
	}

	/**
	 * @return thSalTotalPerHeadCnt
	 */
	public BigDecimal getThSalTotalPerHeadCnt() {
		return thSalTotalPerHeadCnt;
	}

	/**
	 * @param thSalTotalPerHeadCnt 設定する thSalTotalPerHeadCnt
	 */
	public void setThSalTotalPerHeadCnt(BigDecimal thSalTotalPerHeadCnt) {
		this.thSalTotalPerHeadCnt = thSalTotalPerHeadCnt;
	}

	/**
	 * @return thTenpoGroupKbn
	 */
	public String getThTenpoGroupKbn() {
		return thTenpoGroupKbn;
	}

	/**
	 * @param thTenpoGroupKbn 設定する thTenpoGroupKbn
	 */
	public void setThTenpoGroupKbn(String thTenpoGroupKbn) {
		this.thTenpoGroupKbn = thTenpoGroupKbn;
	}

	/**
	 * @return thTenpoGroupName
	 */
	public String getThTenpoGroupName() {
		return thTenpoGroupName;
	}

	/**
	 * @param thTenpoGroupName 設定する thTenpoGroupName
	 */
	public void setThTenpoGroupName(String thTenpoGroupName) {
		this.thTenpoGroupName = thTenpoGroupName;
	}


	/**
	 * @return thSalTotalPerHeadCntDisp
	 */
	public String getThSalTotalPerHeadCntDisp() {
		if (thSalTotalPerHeadCnt != null) {
			return GrStr.fractionSpace(String.valueOf(this.thSalTotalPerHeadCnt.floatValue()), 1, "&nbsp;", true);
		}
		return null;
	}

	/**
	 * @return gijutsuTanka
	 */
	public String getGijutsuTankaDisp() {
		if (gijutsuTanka != null) {
			return GrStr.fractionSpace(String.valueOf(this.gijutsuTanka.floatValue()), 1, "&nbsp;", true);
		}
		return null;
	}

	/**
	 * @return tenpanTanka
	 */
	public String getTenpanTankaDisp() {
		if (tenpanTanka != null) {
			return GrStr.fractionSpace(String.valueOf(this.tenpanTanka.floatValue()), 1, "&nbsp;", true);
		}
		return null;
	}

	/**
	 * @return thOfficeCd
	 */
	public Integer getThOfficeCd() {
		return thOfficeCd;
	}

	/**
	 * @param thOfficeCd セットする thOfficeCd
	 */
	public void setThOfficeCd(Integer thOfficeCd) {
		this.thOfficeCd = thOfficeCd;
	}

	/**
	 * @return thTenpoGroupNo
	 */
	public Integer getThTenpoGroupNo() {
		return thTenpoGroupNo;
	}

	/**
	 * @param thTenpoGroupNo セットする thTenpoGroupNo
	 */
	public void setThTenpoGroupNo(Integer thTenpoGroupNo) {
		this.thTenpoGroupNo = thTenpoGroupNo;
	}

	/**
	 * @return gijutsuUriage
	 */
	public Long getGijutsuUriage() {
		return gijutsuUriage;
	}

	/**
	 * @param gijutsuUriage セットする gijutsuUriage
	 */
	public void setGijutsuUriage(Long gijutsuUriage) {
		this.gijutsuUriage = gijutsuUriage;
	}

	/**
	 * @return gijutsuKyakusu
	 */
	public Long getGijutsuKyakusu() {
		return gijutsuKyakusu;
	}

	/**
	 * @param gijutsuKyakusu セットする gijutsuKyakusu
	 */
	public void setGijutsuKyakusu(Long gijutsuKyakusu) {
		this.gijutsuKyakusu = gijutsuKyakusu;
	}

	/**
	 * @return tenpanUriage
	 */
	public Long getTenpanUriage() {
		return tenpanUriage;
	}

	/**
	 * @param tenpanUriage セットする tenpanUriage
	 */
	public void setTenpanUriage(Long tenpanUriage) {
		this.tenpanUriage = tenpanUriage;
	}

	/**
	 * @return tenpanKyakusu
	 */
	public Long getTenpanKyakusu() {
		return tenpanKyakusu;
	}

	/**
	 * @param tenpanKyakusu セットする tenpanKyakusu
	 */
	public void setTenpanKyakusu(Long tenpanKyakusu) {
		this.tenpanKyakusu = tenpanKyakusu;
	}

	/**
	 * @return shimeiGijutsuUriage
	 */
	public Long getShimeiGijutsuUriage() {
		return shimeiGijutsuUriage;
	}

	/**
	 * @param shimeiGijutsuUriage セットする shimeiGijutsuUriage
	 */
	public void setShimeiGijutsuUriage(Long shimeiGijutsuUriage) {
		this.shimeiGijutsuUriage = shimeiGijutsuUriage;
	}

	/**
	 * @return shimeiGijutsuKyakusu
	 */
	public Long getShimeiGijutsuKyakusu() {
		return shimeiGijutsuKyakusu;
	}

	/**
	 * @param shimeiGijutsuKyakusu セットする shimeiGijutsuKyakusu
	 */
	public void setShimeiGijutsuKyakusu(Long shimeiGijutsuKyakusu) {
		this.shimeiGijutsuKyakusu = shimeiGijutsuKyakusu;
	}

	/**
	 * @return freeGijutsuUriage
	 */
	public Long getFreeGijutsuUriage() {
		return freeGijutsuUriage;
	}

	/**
	 * @param freeGijutsuUriage セットする freeGijutsuUriage
	 */
	public void setFreeGijutsuUriage(Long freeGijutsuUriage) {
		this.freeGijutsuUriage = freeGijutsuUriage;
	}

	/**
	 * @return freeGijutsuKyakusu
	 */
	public Long getFreeGijutsuKyakusu() {
		return freeGijutsuKyakusu;
	}

	/**
	 * @param freeGijutsuKyakusu セットする freeGijutsuKyakusu
	 */
	public void setFreeGijutsuKyakusu(Long freeGijutsuKyakusu) {
		this.freeGijutsuKyakusu = freeGijutsuKyakusu;
	}

	/**
	 * @return ticketUriage
	 */
	public Long getTicketUriage() {
		return ticketUriage;
	}

	/**
	 * @param ticketUriage セットする ticketUriage
	 */
	public void setTicketUriage(Long ticketUriage) {
		this.ticketUriage = ticketUriage;
	}

	/**
	 * @return ticketKyakusu
	 */
	public Long getTicketKyakusu() {
		return ticketKyakusu;
	}

	/**
	 * @param ticketKyakusu セットする ticketKyakusu
	 */
	public void setTicketKyakusu(Long ticketKyakusu) {
		this.ticketKyakusu = ticketKyakusu;
	}

	/**
	 * @return tenpanSyahannukiUriage
	 */
	public Long getTenpanSyahannukiUriage() {
		return tenpanSyahannukiUriage;
	}

	/**
	 * @param tenpanSyahannukiUriage セットする tenpanSyahannukiUriage
	 */
	public void setTenpanSyahannukiUriage(Long tenpanSyahannukiUriage) {
		this.tenpanSyahannukiUriage = tenpanSyahannukiUriage;
	}

	/**
	 * @return tenpanSyahannukiKyakusu
	 */
	public Long getTenpanSyahannukiKyakusu() {
		return tenpanSyahannukiKyakusu;
	}

	/**
	 * @param tenpanSyahannukiKyakusu セットする tenpanSyahannukiKyakusu
	 */
	public void setTenpanSyahannukiKyakusu(Long tenpanSyahannukiKyakusu) {
		this.tenpanSyahannukiKyakusu = tenpanSyahannukiKyakusu;
	}

	/**
	 * @return syahanUriage
	 */
	public Long getSyahanUriage() {
		return syahanUriage;
	}

	/**
	 * @param syahanUriage セットする syahanUriage
	 */
	public void setSyahanUriage(Long syahanUriage) {
		this.syahanUriage = syahanUriage;
	}

	/**
	 * @return shimeiryoukinUriage
	 */
	public Long getShimeiryoukinUriage() {
		return shimeiryoukinUriage;
	}

	/**
	 * @param shimeiryoukinUriage セットする simeiryoukinUriage
	 */
	public void setShimeiryoukinUriage(Long shimeiryoukinUriage) {
		this.shimeiryoukinUriage = shimeiryoukinUriage;
	}

	/**
	 * @return nyukaikinUriage
	 */
	public Long getNyukaikinUriage() {
		return nyukaikinUriage;
	}

	/**
	 * @param nyukaikinUriage セットする nyukaikinUriage
	 */
	public void setNyukaikinUriage(Long nyukaikinUriage) {
		this.nyukaikinUriage = nyukaikinUriage;
	}

	/**
	 * @return syahanKonyusyasu
	 */
	public Long getSyahanKonyusyasu() {
		return syahanKonyusyasu;
	}

	/**
	 * @param syahanKonyusyasu セットする syahanKonyusyasu
	 */
	public void setSyahanKonyusyasu(Long syahanKonyusyasu) {
		this.syahanKonyusyasu = syahanKonyusyasu;
	}

	/**
	 * @return gijutsuTanka
	 */
	public BigDecimal getGijutsuTanka() {
		return gijutsuTanka;
	}

	/**
	 * @param gijutsuTanka セットする gijutsuTanka
	 */
	public void setGijutsuTanka(BigDecimal gijutsuTanka) {
		this.gijutsuTanka = gijutsuTanka;
	}

	/**
	 * @return tenpanTanka
	 */
	public BigDecimal getTenpanTanka() {
		return tenpanTanka;
	}

	/**
	 * @param tenpanTanka セットする tenpanTanka
	 */
	public void setTenpanTanka(BigDecimal tenpanTanka) {
		this.tenpanTanka = tenpanTanka;
	}

	/**
	 * @return uriageStartDate
	 */
	public Timestamp getUriageStartDate() {
		return uriageStartDate;
	}

	/**
	 * @param uriageStartDate セットする uriageStartDate
	 */
	public void setUriageStartDate(Timestamp uriageStartDate) {
		this.uriageStartDate = uriageStartDate;
	}

	/**
	 * @return uriageEndDate
	 */
	public Timestamp getUriageEndDate() {
		return uriageEndDate;
	}

	/**
	 * @param uriageEndDate セットする uriageEndDate
	 */
	public void setUriageEndDate(Timestamp uriageEndDate) {
		this.uriageEndDate = uriageEndDate;
	}

	/**
	 * @return cancellationFee
	 */
	public Long getCancellationFee() {
		return cancellationFee;
	}

	/**
	 * @param cancellationFee セットする cancellationFee
	 */
	public void setCancellationFee(Long cancellationFee) {
		this.cancellationFee = cancellationFee;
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
	 * @return ofShortName
	 */
	public String getOfShortName() {
		return ofShortName;
	}

	/**
	 * @param ofShortName セットする ofShortName
	 */
	public void setOfShortName(String ofShortName) {
		this.ofShortName = ofShortName;
	}

	/**
	 * @return sexFemaleCustomerSales
	 */
	public Long getSexFemaleCustomerSales() {
		return sexFemaleCustomerSales;
	}

	/**
	 * @param sexFemaleCustomerSales セットする sexFemaleCustomerSales
	 */
	public void setSexFemaleCustomerSales(Long sexFemaleCustomerSales) {
		this.sexFemaleCustomerSales = sexFemaleCustomerSales;
	}

	/**
	 * @return sexManCustomerSales
	 */
	public Long getSexManCustomerSales() {
		return sexManCustomerSales;
	}

	/**
	 * @param sexManCustomerSales セットする sexManCustomerSales
	 */
	public void setSexManCustomerSales(Long sexManCustomerSales) {
		this.sexManCustomerSales = sexManCustomerSales;
	}

	/**
	 * @return sexOtherCustomerSales
	 */
	public Long getSexOtherCustomerSales() {
		return sexOtherCustomerSales;
	}

	/**
	 * @param sexOtherCustomerSales セットする sexOtherCustomerSales
	 */
	public void setSexOtherCustomerSales(Long sexOtherCustomerSales) {
		this.sexOtherCustomerSales = sexOtherCustomerSales;
	}

	/**
	 * @return sexFemaleCount
	 */
	public Long getSexFemaleCount() {
		return sexFemaleCount;
	}

	/**
	 * @param sexFemaleCount セットする sexFemaleCount
	 */
	public void setSexFemaleCount(Long sexFemaleCount) {
		this.sexFemaleCount = sexFemaleCount;
	}

	/**
	 * @return sexManCount
	 */
	public Long getSexManCount() {
		return sexManCount;
	}

	/**
	 * @param sexManCount セットする sexManCount
	 */
	public void setSexManCount(Long sexManCount) {
		this.sexManCount = sexManCount;
	}

	/**
	 * @return sexOtherCount
	 */
	public Long getSexOtherCount() {
		return sexOtherCount;
	}

	/**
	 * @param sexOtherCount セットする sexOtherCount
	 */
	public void setSexOtherCount(Long sexOtherCount) {
		this.sexOtherCount = sexOtherCount;
	}

	/**
	 * @return visitFirst3MonthDisp
	 */
	public String getVisitFirst3MonthDisp() {
		return visitFirst3MonthDisp;
	}

	/**
	 * @param visitFirst3MonthDisp セットする visitFirst3MonthDisp
	 */
	public void setVisitFirst3MonthDisp(String visitFirst3MonthDisp) {
		this.visitFirst3MonthDisp = visitFirst3MonthDisp;
	}

	/**
	 * @return visitSecond3MonthDisp
	 */
	public String getVisitSecond3MonthDisp() {
		return visitSecond3MonthDisp;
	}

	/**
	 * @param visitSecond3MonthDisp セットする visitSecond3MonthDisp
	 */
	public void setVisitSecond3MonthDisp(String visitSecond3MonthDisp) {
		this.visitSecond3MonthDisp = visitSecond3MonthDisp;
	}

	/**
	 * @return visitThird3MonthDisp
	 */
	public String getVisitThird3MonthDisp() {
		return visitThird3MonthDisp;
	}

	/**
	 * @param visitThird3MonthDisp セットする visitThird3MonthDisp
	 */
	public void setVisitThird3MonthDisp(String visitThird3MonthDisp) {
		this.visitThird3MonthDisp = visitThird3MonthDisp;
	}

	/**
	 * @return visitFourth3MonthDisp
	 */
	public String getVisitFourth3MonthDisp() {
		return visitFourth3MonthDisp;
	}

	/**
	 * @param visitFourth3MonthDisp セットする visitFourth3MonthDisp
	 */
	public void setVisitFourth3MonthDisp(String visitFourth3MonthDisp) {
		this.visitFourth3MonthDisp = visitFourth3MonthDisp;
	}

	/**
	 * @return visitTotal3MonthDisp
	 */
	public String getVisitTotal3MonthDisp() {
		return visitTotal3MonthDisp;
	}

	/**
	 * @param visitTotal3MonthDisp セットする visitTotal3MonthDisp
	 */
	public void setVisitTotal3MonthDisp(String visitTotal3MonthDisp) {
		this.visitTotal3MonthDisp = visitTotal3MonthDisp;
	}

	/**
	 * @return againCount
	 */
	public Long getAgainCount() {
		return againCount;
	}

	/**
	 * @param againCount セットする againCount
	 */
	public void setAgainCount(Long againCount) {
		this.againCount = againCount;
	}

	/**
	 * @return cancelCount
	 */
	public Long getCancelCount() {
		return cancelCount;
	}

	/**
	 * @param cancelCount セットする cancelCount
	 */
	public void setCancelCount(Long cancelCount) {
		this.cancelCount = cancelCount;
	}

	/**
	 * @return goodsSectionSalesItems
	 */
	public List<Integer> getGoodsSectionSalesItems() {
		return goodsSectionSalesItems;
	}

	/**
	 * @param goodsSectionSalesItems セットする goodsSectionSalesItems
	 */
	public void setGoodsSectionSalesItems(List<Integer> goodsSectionSalesItems) {
		this.goodsSectionSalesItems = goodsSectionSalesItems;
	}

	/**
	 * @return gijutsuTicketnukiUriage
	 */
	public Long getGijutsuTicketnukiUriage() {
		return gijutsuTicketnukiUriage;
	}

	/**
	 * @param gijutsuTicketnukiUriage セットする gijutsuTicketnukiUriage
	 */
	public void setGijutsuTicketnukiUriage(Long gijutsuTicketnukiUriage) {
		this.gijutsuTicketnukiUriage = gijutsuTicketnukiUriage;
	}

	/**
	 * @return gijutsuTicketnukiKyakusu
	 */
	public Long getGijutsuTicketnukiKyakusu() {
		return gijutsuTicketnukiKyakusu;
	}

	/**
	 * @param gijutsuTicketnukiKyakusu セットする gijutsuTicketnukiKyakusu
	 */
	public void setGijutsuTicketnukiKyakusu(Long gijutsuTicketnukiKyakusu) {
		this.gijutsuTicketnukiKyakusu = gijutsuTicketnukiKyakusu;
	}

	/**
	 * @return ticketUsed
	 */
	public Long getTicketUsed() {
		return ticketUsed;
	}

	/**
	 * @param ticketUsed セットする ticketUsed
	 */
	public void setTicketUsed(Long ticketUsed) {
		this.ticketUsed = ticketUsed;
	}

	/**
	 * @return salesCash
	 */
	public Long getSalesCash() {
		return salesCash;
	}

	/**
	 * @param salesCash セットする salesCash
	 */
	public void setSalesCash(Long salesCash) {
		this.salesCash = salesCash;
	}

	/**
	 * @return salesCashKyakusu
	 */
	public Long getSalesCashKyakusu() {
		return salesCashKyakusu;
	}

	/**
	 * @param salesCashKyakusu セットする salesCashKyakusu
	 */
	public void setSalesCashKyakusu(Long salesCashKyakusu) {
		this.salesCashKyakusu = salesCashKyakusu;
	}

	/**
	 * @return salesCredit
	 */
	public Long getSalesCredit() {
		return salesCredit;
	}

	/**
	 * @param salesCredit セットする salesCredit
	 */
	public void setSalesCredit(Long salesCredit) {
		this.salesCredit = salesCredit;
	}

	/**
	 * @return salesCreditKyakusu
	 */
	public Long getSalesCreditKyakusu() {
		return salesCreditKyakusu;
	}

	/**
	 * @param salesCreditKyakusu セットする salesCreditKyakusu
	 */
	public void setSalesCreditKyakusu(Long salesCreditKyakusu) {
		this.salesCreditKyakusu = salesCreditKyakusu;
	}

	/**
	 * @return salesTicket
	 */
	public Long getSalesTicket() {
		return salesTicket;
	}

	/**
	 * @param salesTicket セットする salesTicket
	 */
	public void setSalesTicket(Long salesTicket) {
		this.salesTicket = salesTicket;
	}

	/**
	 * @return salesTicketKyakusu
	 */
	public Long getSalesTicketKyakusu() {
		return salesTicketKyakusu;
	}

	/**
	 * @param salesTicketKyakusu セットする salesTicketKyakusu
	 */
	public void setSalesTicketKyakusu(Long salesTicketKyakusu) {
		this.salesTicketKyakusu = salesTicketKyakusu;
	}
}