package jp.co.groony.hm.dto;

import java.io.Serializable;

/**
 * 売上レポートメールDTO
 * @author shirokawa
 */
public class SalesMailDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2761739962116791609L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * 表示用店舗名
	 * 略称有り：略称表示/略称無し：店舗名表示
	 */
	private String ofNameDisp;
	/**
	 * 本日売上
	 */
	private Long todaySales;
	/**
	 * 月売上
	 */
	private Long monthSales;
	/**
	 * 終了人数
	 */
	private Long endCnt;
	/**
	 * 来店人数
	 */
	private Long visitCnt;
	/**
	 * 予約残数
	 */
	private Long rsvRemainCnt;

	/**
	 * @return companyCd
	 */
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
	 * @return ofNameDisp
	 */
	public String getOfNameDisp() {
		return ofNameDisp;
	}
	/**
	 * @param ofNameDisp セットする ofNameDisp
	 */
	public void setOfNameDisp(String ofNameDisp) {
		this.ofNameDisp = ofNameDisp;
	}
	/**
	 * @return todaySales
	 */
	public Long getTodaySales() {
		return todaySales;
	}
	/**
	 * @param todaySales セットする todaySales
	 */
	public void setTodaySales(Long todaySales) {
		this.todaySales = todaySales;
	}
	/**
	 * @return monthSales
	 */
	public Long getMonthSales() {
		return monthSales;
	}
	/**
	 * @param monthSales セットする monthSales
	 */
	public void setMonthSales(Long monthSales) {
		this.monthSales = monthSales;
	}
	/**
	 * @return endCnt
	 */
	public Long getEndCnt() {
		return endCnt;
	}
	/**
	 * @param endCnt セットする endCnt
	 */
	public void setEndCnt(Long endCnt) {
		this.endCnt = endCnt;
	}
	/**
	 * @return visitCnt
	 */
	public Long getVisitCnt() {
		return visitCnt;
	}
	/**
	 * @param visitCnt セットする visitCnt
	 */
	public void setVisitCnt(Long visitCnt) {
		this.visitCnt = visitCnt;
	}
	/**
	 * @return rsvRemainCnt
	 */
	public Long getRsvRemainCnt() {
		return rsvRemainCnt;
	}
	/**
	 * @param rsvRemainCnt セットする rsvRemainCnt
	 */
	public void setRsvRemainCnt(Long rsvRemainCnt) {
		this.rsvRemainCnt = rsvRemainCnt;
	}
}
