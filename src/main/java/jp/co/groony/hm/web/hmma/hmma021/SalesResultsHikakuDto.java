/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

import jp.co.groony.util.GrStr;


/**
 * 売上実績比較表DTO
 * @author shirokawa
 *
 */
public class SalesResultsHikakuDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2988462638364921351L;

	/**
	 * 今月売上営業日
	 */
	private Timestamp srhSalOpenDate;
	
	/**
	 * 今期会計期間NO
	 */
	private Integer srhApNo;
	
	/**
	 * 今月（年）売上
	 */
	private Long srhSalTotal;
	
	/**
	 * 今月（年）入客数
	 */
	private Integer srhHeadCount;
	
	/**
	 * 今月（年）組数
	 */
	private Integer srhGroupCount;
	
	/**
	 * 今月（年）客単価
	 */
	private BigDecimal srhSalTotalPerHeadCnt;
	
	/**
	 * 今月（年）組単価
	 */
	private BigDecimal srhSalTotalPerGroupCnt;
	
	
	/**
	 * 前期会計期間NO
	 */
	private Integer srhApNoPrevious;
	
	/**
	 * 前月（年）売上営業日
	 */
	private Timestamp srhSalOpenDatePrevious;
	
	/**
	 * 前月（年）売上
	 */
	private Long srhSalTotalPrevious;
	
	/**
	 * 前月（年）入客数
	 */
	private Integer srhHeadCountPrevious;
	
	/**
	 * 前月（年）組数
	 */
	private Integer srhGroupCountPrevious;
	
	/**
	 * 前月（年）客単価
	 */
	private BigDecimal srhSalTotalPerHeadCntPrevious;
	
	/**
	 * 前月（年）組単価
	 */
	private BigDecimal srhSalTotalPerGroupCntPrevious;
	
	
	/**
	 * 前月（年）売上比
	 */
	private BigDecimal srhSalTotalPreviousPercent;
	
	/**
	 * 前月（年）入客数比
	 */
	private BigDecimal srhHeadCountPreviousPercent;
	
	/**
	 * 前月（年）組数比
	 */
	private BigDecimal srhGroupCountPreviousPercent;
	
	/**
	 * 前月（年）客単価比
	 */
	private BigDecimal srhSalTotalPerHeadCntPreviousPercent;
	
	/**
	 * 前月（年）組単価比
	 */
	private BigDecimal srhSalTotalPerGroupCntPreviousPercent;
	
	
	/**
	 * 前年同月売上営業日
	 */
	private Timestamp srhSalOpenDatePreviousYear;
	
	/**
	 * 前年同月売上
	 */
	private Long srhSalTotalPreviousYear;
	
	/**
	 * 前年同月入客数
	 */
	private Integer srhHeadCountPreviousYear;
	
	/**
	 * 前年同月組数
	 */
	private Integer srhGroupCountPreviousYear;
	
	/**
	 * 前年同月客単価
	 */
	private BigDecimal srhSalTotalPerHeadCntPreviousYear;
	
	/**
	 * 前年同月組単価
	 */
	private BigDecimal srhSalTotalPerGroupCntPreviousYear;
	
	
	/**
	 * 前年同月売上比
	 */
	private BigDecimal srhSalTotalPreviousYearPercent;
	
	/**
	 * 前年同月入客数比
	 */
	private BigDecimal srhHeadCountPreviousYearPercent;
	
	/**
	 * 前年同月組数比
	 */
	private BigDecimal srhGroupCountPreviousYearPercent;
	
	/**
	 * 前年同月客単価比
	 */
	private BigDecimal srhSalTotalPerHeadCntPreviousYearPercent;
	
	/**
	 * 前年同月組単価比
	 */
	private BigDecimal srhSalTotalPerGroupCntPreviousYearPercent;
	
	/**
	 * @return srhGroupCount
	 */
	public Integer getSrhGroupCount() {
		return srhGroupCount;
	}
	/**
	 * @param srhGroupCount 設定する srhGroupCount
	 */
	public void setSrhGroupCount(Integer srhGroupCount) {
		this.srhGroupCount = srhGroupCount;
	}
	/**
	 * @return srhGroupCountPrevious
	 */
	public Integer getSrhGroupCountPrevious() {
		return srhGroupCountPrevious;
	}
	/**
	 * @param srhGroupCountPrevious 設定する srhGroupCountPrevious
	 */
	public void setSrhGroupCountPrevious(Integer srhGroupCountPrevious) {
		this.srhGroupCountPrevious = srhGroupCountPrevious;
	}
	/**
	 * @return srhGroupCountPreviousPercent
	 */
	public BigDecimal getSrhGroupCountPreviousPercent() {
		return srhGroupCountPreviousPercent;
	}
	/**
	 * @param srhGroupCountPreviousPercent 設定する srhGroupCountPreviousPercent
	 */
	public void setSrhGroupCountPreviousPercent(
			BigDecimal srhGroupCountPreviousPercent) {
		this.srhGroupCountPreviousPercent = srhGroupCountPreviousPercent;
	}
	/**
	 * @return srhGroupCountPreviousYear
	 */
	public Integer getSrhGroupCountPreviousYear() {
		return srhGroupCountPreviousYear;
	}
	/**
	 * @param srhGroupCountPreviousYear 設定する srhGroupCountPreviousYear
	 */
	public void setSrhGroupCountPreviousYear(Integer srhGroupCountPreviousYear) {
		this.srhGroupCountPreviousYear = srhGroupCountPreviousYear;
	}
	/**
	 * @return srhGroupCountPreviousYearPercent
	 */
	public BigDecimal getSrhGroupCountPreviousYearPercent() {
		return srhGroupCountPreviousYearPercent;
	}
	/**
	 * @param srhGroupCountPreviousYearPercent 設定する srhGroupCountPreviousYearPercent
	 */
	public void setSrhGroupCountPreviousYearPercent(
			BigDecimal srhGroupCountPreviousYearPercent) {
		this.srhGroupCountPreviousYearPercent = srhGroupCountPreviousYearPercent;
	}
	/**
	 * @return srhHeadCount
	 */
	public Integer getSrhHeadCount() {
		return srhHeadCount;
	}
	/**
	 * @param srhHeadCount 設定する srhHeadCount
	 */
	public void setSrhHeadCount(Integer srhHeadCount) {
		this.srhHeadCount = srhHeadCount;
	}
	/**
	 * @return srhHeadCountPrevious
	 */
	public Integer getSrhHeadCountPrevious() {
		return srhHeadCountPrevious;
	}
	/**
	 * @param srhHeadCountPrevious 設定する srhHeadCountPrevious
	 */
	public void setSrhHeadCountPrevious(Integer srhHeadCountPrevious) {
		this.srhHeadCountPrevious = srhHeadCountPrevious;
	}
	/**
	 * @return srhHeadCountPreviousPercent
	 */
	public BigDecimal getSrhHeadCountPreviousPercent() {
		return srhHeadCountPreviousPercent;
	}
	/**
	 * @param srhHeadCountPreviousPercent 設定する srhHeadCountPreviousPercent
	 */
	public void setSrhHeadCountPreviousPercent(
			BigDecimal srhHeadCountPreviousPercent) {
		this.srhHeadCountPreviousPercent = srhHeadCountPreviousPercent;
	}
	/**
	 * @return srhHeadCountPreviousYear
	 */
	public Integer getSrhHeadCountPreviousYear() {
		return srhHeadCountPreviousYear;
	}
	/**
	 * @param srhHeadCountPreviousYear 設定する srhHeadCountPreviousYear
	 */
	public void setSrhHeadCountPreviousYear(Integer srhHeadCountPreviousYear) {
		this.srhHeadCountPreviousYear = srhHeadCountPreviousYear;
	}
	/**
	 * @return srhHeadCountPreviousYearPercent
	 */
	public BigDecimal getSrhHeadCountPreviousYearPercent() {
		return srhHeadCountPreviousYearPercent;
	}
	/**
	 * @param srhHeadCountPreviousYearPercent 設定する srhHeadCountPreviousYearPercent
	 */
	public void setSrhHeadCountPreviousYearPercent(
			BigDecimal srhHeadCountPreviousYearPercent) {
		this.srhHeadCountPreviousYearPercent = srhHeadCountPreviousYearPercent;
	}
	/**
	 * @return srhSalTotal
	 */
	public Long getSrhSalTotal() {
		return srhSalTotal;
	}
	/**
	 * @param srhSalTotal 設定する srhSalTotal
	 */
	public void setSrhSalTotal(Long srhSalTotal) {
		this.srhSalTotal = srhSalTotal;
	}
	/**
	 * @return srhSalTotalPerGroupCnt
	 */
	public BigDecimal getSrhSalTotalPerGroupCnt() {
		return srhSalTotalPerGroupCnt;
	}
	/**
	 * @param srhSalTotalPerGroupCnt 設定する srhSalTotalPerGroupCnt
	 */
	public void setSrhSalTotalPerGroupCnt(BigDecimal srhSalTotalPerGroupCnt) {
		this.srhSalTotalPerGroupCnt = srhSalTotalPerGroupCnt;
	}
	/**
	 * @return srhSalTotalPerGroupCntPrevious
	 */
	public BigDecimal getSrhSalTotalPerGroupCntPrevious() {
		return srhSalTotalPerGroupCntPrevious;
	}
	/**
	 * @param srhSalTotalPerGroupCntPrevious 設定する srhSalTotalPerGroupCntPrevious
	 */
	public void setSrhSalTotalPerGroupCntPrevious(
			BigDecimal srhSalTotalPerGroupCntPrevious) {
		this.srhSalTotalPerGroupCntPrevious = srhSalTotalPerGroupCntPrevious;
	}
	/**
	 * @return srhSalTotalPerGroupCntPreviousPercent
	 */
	public BigDecimal getSrhSalTotalPerGroupCntPreviousPercent() {
		return srhSalTotalPerGroupCntPreviousPercent;
	}
	/**
	 * @param srhSalTotalPerGroupCntPreviousPercent 設定する srhSalTotalPerGroupCntPreviousPercent
	 */
	public void setSrhSalTotalPerGroupCntPreviousPercent(
			BigDecimal srhSalTotalPerGroupCntPreviousPercent) {
		this.srhSalTotalPerGroupCntPreviousPercent = srhSalTotalPerGroupCntPreviousPercent;
	}
	/**
	 * @return srhSalTotalPerGroupCntPreviousYear
	 */
	public BigDecimal getSrhSalTotalPerGroupCntPreviousYear() {
		return srhSalTotalPerGroupCntPreviousYear;
	}
	/**
	 * @param srhSalTotalPerGroupCntPreviousYear 設定する srhSalTotalPerGroupCntPreviousYear
	 */
	public void setSrhSalTotalPerGroupCntPreviousYear(
			BigDecimal srhSalTotalPerGroupCntPreviousYear) {
		this.srhSalTotalPerGroupCntPreviousYear = srhSalTotalPerGroupCntPreviousYear;
	}
	/**
	 * @return srhSalTotalPerGroupCntPreviousYearPercent
	 */
	public BigDecimal getSrhSalTotalPerGroupCntPreviousYearPercent() {
		return srhSalTotalPerGroupCntPreviousYearPercent;
	}
	/**
	 * @param srhSalTotalPerGroupCntPreviousYearPercent 設定する srhSalTotalPerGroupCntPreviousYearPercent
	 */
	public void setSrhSalTotalPerGroupCntPreviousYearPercent(
			BigDecimal srhSalTotalPerGroupCntPreviousYearPercent) {
		this.srhSalTotalPerGroupCntPreviousYearPercent = srhSalTotalPerGroupCntPreviousYearPercent;
	}
	/**
	 * @return srhSalTotalPerHeadCnt
	 */
	public BigDecimal getSrhSalTotalPerHeadCnt() {
		return srhSalTotalPerHeadCnt;
	}
	/**
	 * @param srhSalTotalPerHeadCnt 設定する srhSalTotalPerHeadCnt
	 */
	public void setSrhSalTotalPerHeadCnt(BigDecimal srhSalTotalPerHeadCnt) {
		this.srhSalTotalPerHeadCnt = srhSalTotalPerHeadCnt;
	}
	/**
	 * @return srhSalTotalPerHeadCntPrevious
	 */
	public BigDecimal getSrhSalTotalPerHeadCntPrevious() {
		return srhSalTotalPerHeadCntPrevious;
	}
	/**
	 * @param srhSalTotalPerHeadCntPrevious 設定する srhSalTotalPerHeadCntPrevious
	 */
	public void setSrhSalTotalPerHeadCntPrevious(
			BigDecimal srhSalTotalPerHeadCntPrevious) {
		this.srhSalTotalPerHeadCntPrevious = srhSalTotalPerHeadCntPrevious;
	}
	/**
	 * @return srhSalTotalPerHeadCntPreviousPercent
	 */
	public BigDecimal getSrhSalTotalPerHeadCntPreviousPercent() {
		return srhSalTotalPerHeadCntPreviousPercent;
	}
	/**
	 * @param srhSalTotalPerHeadCntPreviousPercent 設定する srhSalTotalPerHeadCntPreviousPercent
	 */
	public void setSrhSalTotalPerHeadCntPreviousPercent(
			BigDecimal srhSalTotalPerHeadCntPreviousPercent) {
		this.srhSalTotalPerHeadCntPreviousPercent = srhSalTotalPerHeadCntPreviousPercent;
	}
	/**
	 * @return srhSalTotalPerHeadCntPreviousYear
	 */
	public BigDecimal getSrhSalTotalPerHeadCntPreviousYear() {
		return srhSalTotalPerHeadCntPreviousYear;
	}
	/**
	 * @param srhSalTotalPerHeadCntPreviousYear 設定する srhSalTotalPerHeadCntPreviousYear
	 */
	public void setSrhSalTotalPerHeadCntPreviousYear(
			BigDecimal srhSalTotalPerHeadCntPreviousYear) {
		this.srhSalTotalPerHeadCntPreviousYear = srhSalTotalPerHeadCntPreviousYear;
	}
	/**
	 * @return srhSalTotalPerHeadCntPreviousYearPercent
	 */
	public BigDecimal getSrhSalTotalPerHeadCntPreviousYearPercent() {
		return srhSalTotalPerHeadCntPreviousYearPercent;
	}
	/**
	 * @param srhSalTotalPerHeadCntPreviousYearPercent 設定する srhSalTotalPerHeadCntPreviousYearPercent
	 */
	public void setSrhSalTotalPerHeadCntPreviousYearPercent(
			BigDecimal srhSalTotalPerHeadCntPreviousYearPercent) {
		this.srhSalTotalPerHeadCntPreviousYearPercent = srhSalTotalPerHeadCntPreviousYearPercent;
	}
	/**
	 * @return srhSalTotalPrevious
	 */
	public Long getSrhSalTotalPrevious() {
		return srhSalTotalPrevious;
	}
	/**
	 * @param srhSalTotalPrevious 設定する srhSalTotalPrevious
	 */
	public void setSrhSalTotalPrevious(Long srhSalTotalPrevious) {
		this.srhSalTotalPrevious = srhSalTotalPrevious;
	}
	/**
	 * @return srhSalTotalPreviousPercent
	 */
	public BigDecimal getSrhSalTotalPreviousPercent() {
		return srhSalTotalPreviousPercent;
	}
	/**
	 * @param srhSalTotalPreviousPercent 設定する srhSalTotalPreviousPercent
	 */
	public void setSrhSalTotalPreviousPercent(BigDecimal srhSalTotalPreviousPercent) {
		this.srhSalTotalPreviousPercent = srhSalTotalPreviousPercent;
	}
	/**
	 * @return srhSalTotalPreviousYear
	 */
	public Long getSrhSalTotalPreviousYear() {
		return srhSalTotalPreviousYear;
	}
	/**
	 * @param srhSalTotalPreviousYear 設定する srhSalTotalPreviousYear
	 */
	public void setSrhSalTotalPreviousYear(Long srhSalTotalPreviousYear) {
		this.srhSalTotalPreviousYear = srhSalTotalPreviousYear;
	}
	/**
	 * @return srhSalTotalPreviousYearPercent
	 */
	public BigDecimal getSrhSalTotalPreviousYearPercent() {
		return srhSalTotalPreviousYearPercent;
	}
	/**
	 * @param srhSalTotalPreviousYearPercent 設定する srhSalTotalPreviousYearPercent
	 */
	public void setSrhSalTotalPreviousYearPercent(
			BigDecimal srhSalTotalPreviousYearPercent) {
		this.srhSalTotalPreviousYearPercent = srhSalTotalPreviousYearPercent;
	}
	/**
	 * @return srhSalOpenDate
	 */
	public Timestamp getSrhSalOpenDate() {
		return srhSalOpenDate;
	}
	/**
	 * @param srhSalOpenDate セットする srhSalOpenDate
	 */
	public void setSrhSalOpenDate(Timestamp srhSalOpenDate) {
		this.srhSalOpenDate = srhSalOpenDate;
	}
	/**
	 * @return srhSalOpenDatePrevious
	 */
	public Timestamp getSrhSalOpenDatePrevious() {
		return srhSalOpenDatePrevious;
	}
	/**
	 * @param srhSalOpenDatePrevious セットする srhSalOpenDatePrevious
	 */
	public void setSrhSalOpenDatePrevious(Timestamp srhSalOpenDatePrevious) {
		this.srhSalOpenDatePrevious = srhSalOpenDatePrevious;
	}
	/**
	 * @return srhSalOpenDatePreviousYear
	 */
	public Timestamp getSrhSalOpenDatePreviousYear() {
		return srhSalOpenDatePreviousYear;
	}
	/**
	 * @param srhSalOpenDatePreviousYear セットする srhSalOpenDatePreviousYear
	 */
	public void setSrhSalOpenDatePreviousYear(Timestamp srhSalOpenDatePreviousYear) {
		this.srhSalOpenDatePreviousYear = srhSalOpenDatePreviousYear;
	}
	/**
	 * @return srhApNo
	 */
	public Integer getSrhApNo() {
		return srhApNo;
	}
	/**
	 * @param srhApNo セットする srhApNo
	 */
	public void setSrhApNo(Integer srhApNo) {
		this.srhApNo = srhApNo;
	}
	/**
	 * @return srhApNoPrevious
	 */
	public Integer getSrhApNoPrevious() {
		return srhApNoPrevious;
	}
	/**
	 * @param srhApNoPrevious セットする srhApNoPrevious
	 */
	public void setSrhApNoPrevious(Integer srhApNoPrevious) {
		this.srhApNoPrevious = srhApNoPrevious;
	}
	
	/**
	 * @return srhSalTotalPerHeadCntDisp
	 */
	public String getSrhSalTotalPerHeadCntDisp() {
		if(this.srhSalTotalPerHeadCnt != null){
			return GrStr.fractionSpace(String.valueOf(this.srhSalTotalPerHeadCnt), 1, "&nbsp;", true);
		}else{
			return "";
		}
	}
	/**
	 * @return srhSalTotalPerGroupCntDisp
	 */
	public String getSrhSalTotalPerGroupCntDisp() {
		if(this.srhSalTotalPerGroupCnt != null){
			return GrStr.fractionSpace(String.valueOf(this.srhSalTotalPerGroupCnt), 1, "&nbsp;", true);
		}else{
			return "";
		}
	}
	/**
	 * @return srhSalTotalPerHeadCntPreviousDisp
	 */
	public String getSrhSalTotalPerHeadCntPreviousDisp() {
		if(this.srhSalTotalPerHeadCntPrevious != null){
			return GrStr.fractionSpace(String.valueOf(this.srhSalTotalPerHeadCntPrevious), 1, "&nbsp;", true);
		}else{
			return "";
		}
	}
	/**
	 * @return srhSalTotalPerGroupCntPreviousDisp
	 */
	public String getSrhSalTotalPerGroupCntPreviousDisp() {
		if(this.srhSalTotalPerGroupCntPrevious != null){
			return GrStr.fractionSpace(String.valueOf(this.srhSalTotalPerGroupCntPrevious), 1, "&nbsp;", true);
		}else{
			return "";
		}
	}
	/**
	 * @return srhSalTotalPerHeadCntPreviousYearDisp
	 */
	public String getSrhSalTotalPerHeadCntPreviousYearDisp() {
		if(this.srhSalTotalPerHeadCntPreviousYear != null){
			return GrStr.fractionSpace(String.valueOf(this.srhSalTotalPerHeadCntPreviousYear), 1, "&nbsp;", true);
		}else{
			return "";
		}
	}
	/**
	 * @return srhSalTotalPerGroupCntPreviousYearDisp
	 */
	public String getSrhSalTotalPerGroupCntPreviousYearDisp() {
		if(this.srhSalTotalPerGroupCntPreviousYear != null){
			return GrStr.fractionSpace(String.valueOf(this.srhSalTotalPerGroupCntPreviousYear), 1, "&nbsp;", true);
		}else{
			return "";
		}
	}
	
	/**
	 * @return srhSalTotalPreviousPercentDisp
	 */
	public String getSrhSalTotalPreviousPercentDisp() {
		
		if(this.srhSalTotalPreviousPercent != null){
			return GrStr.fractionSpace(this.srhSalTotalPreviousPercent.multiply(new BigDecimal(100)).toString(), 1, "&nbsp;", true);
		}else if(this.srhSalTotalPrevious != null){
			return "-";
		}else{
			return "";
		}
	}
	/**
	 * @return srhHeadCountPreviousPercentDisp
	 */
	public String getSrhHeadCountPreviousPercentDisp() {
		if(this.srhHeadCountPreviousPercent != null){
			return GrStr.fractionSpace(this.srhHeadCountPreviousPercent.multiply(new BigDecimal(100)).toString(), 1, "&nbsp;", true);
		}else if(this.srhHeadCountPrevious != null){
			return "-";
		}else{
			return "";
		}
	}
	/**
	 * @return srhGroupCountPreviousPercentDisp
	 */
	public String getSrhGroupCountPreviousPercentDisp() {
		if(this.srhGroupCountPreviousPercent != null){
			return GrStr.fractionSpace(this.srhGroupCountPreviousPercent.multiply(new BigDecimal(100)).toString(), 1, "&nbsp;", true);
		}else if(this.srhGroupCountPrevious != null){
			return "-";
		}else{
			return "";
		}
	}
	/**
	 * @return srhSalTotalPerHeadCntPreviousPercentDisp
	 */
	public String getSrhSalTotalPerHeadCntPreviousPercentDisp() {
		if(this.srhSalTotalPerHeadCntPreviousPercent != null){
			return GrStr.fractionSpace(this.srhSalTotalPerHeadCntPreviousPercent.multiply(new BigDecimal(100)).toString(), 1, "&nbsp;", true);
		}else if(this.srhSalTotalPerHeadCntPrevious != null){
			return "-";
		}else{
			return "";
		}
	}
	/**
	 * @return srhSalTotalPerGroupCntPreviousPercentDisp
	 */
	public String getSrhSalTotalPerGroupCntPreviousPercentDisp() {
		if(this.srhSalTotalPerGroupCntPreviousPercent != null){
			return GrStr.fractionSpace(this.srhSalTotalPerGroupCntPreviousPercent.multiply(new BigDecimal(100)).toString(), 1, "&nbsp;", true);
		}else if(this.srhSalTotalPerGroupCntPrevious != null){
			return "-";
		}else{
			return "";
		}
	}
	/**
	 * @return srhSalTotalPreviousYearPercentDisp
	 */
	public String getSrhSalTotalPreviousYearPercentDisp() {
		if(this.srhSalTotalPreviousYearPercent != null){
			return GrStr.fractionSpace(this.srhSalTotalPreviousYearPercent.multiply(new BigDecimal(100)).toString(), 1, "&nbsp;", true);
		}else if(this.srhSalTotalPreviousYear != null){
			return "-";
		}else{
			return "";
		}
	}
	/**
	 * @return srhHeadCountPreviousYearPercentDisp
	 */
	public String getSrhHeadCountPreviousYearPercentDisp() {
		if(this.srhHeadCountPreviousYearPercent != null){
			return GrStr.fractionSpace(this.srhHeadCountPreviousYearPercent.multiply(new BigDecimal(100)).toString(), 1, "&nbsp;", true);
		}else if(this.srhHeadCountPreviousYear != null){
			return "-";
		}else{
			return "";
		}
	}
	/**
	 * @return srhGroupCountPreviousYearPercentDisp
	 */
	public String getSrhGroupCountPreviousYearPercentDisp() {
		if(this.srhGroupCountPreviousYearPercent != null){
			return GrStr.fractionSpace(this.srhGroupCountPreviousYearPercent.multiply(new BigDecimal(100)).toString(), 1, "&nbsp;", true);
		}else if(this.srhGroupCountPreviousYear != null){
			return "-";
		}else{
			return "";
		}
	}
	/**
	 * @return srhSalTotalPerHeadCntPreviousYearPercentDisp
	 */
	public String getSrhSalTotalPerHeadCntPreviousYearPercentDisp() {
		if(this.srhSalTotalPerHeadCntPreviousYearPercent != null){
			return GrStr.fractionSpace(this.srhSalTotalPerHeadCntPreviousYearPercent.multiply(new BigDecimal(100)).toString(), 1, "&nbsp;", true);
		}else if(this.srhSalTotalPerHeadCntPreviousYear != null){
			return "-";
		}else{
			return "";
		}
	}
	/**
	 * @return srhSalTotalPerGroupCntPreviousYearPercentDisp
	 */
	public String getSrhSalTotalPerGroupCntPreviousYearPercentDisp() {
		if(this.srhSalTotalPerGroupCntPreviousYearPercent != null){
			return GrStr.fractionSpace(this.srhSalTotalPerGroupCntPreviousYearPercent.multiply(new BigDecimal(100)).toString(), 1, "&nbsp;", true);
		}else if(this.srhSalTotalPerGroupCntPreviousYear != null){
			return "-";
		}else{
			return "";
		}
	}
}