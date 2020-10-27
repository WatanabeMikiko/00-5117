package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 来店顧客分析情報Dto
 * @author y.matsuura
 *
 */
public class VisitCustomerAnalyzeDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7430254569648946247L;

/*	*//**
	 * 担当者名
	 *//*
	private String tantouName;*/

	/**
	 * 担当者ID
	 */
	private String tantouId;

	/**
	 * 当月来店人数
	 */
	private Integer visitCountMounth;

	/**
	 * ７日以内来店客数
	 */
	private Integer visitCount7days;

	/**
	 * ７日以内来店比率
	 */
	private String visitRate7days;

	/**
	 * １４日以内来店客数
	 */
	private Integer visitCount14days;

	/**
	 * １４日以内来店比率
	 */
	private String visitRate14days;

	/**
	 * ２１日以内来店客数
	 */
	private Integer visitCount21days;

	/**
	 * ２１日以内来店比率
	 */
	private String visitRate21days;

	/**
	 * ３０日以内来店客数
	 */
	private Integer visitCount30days;

	/**
	 * ３０日以内来店比率
	 */
	private String visitRate30days;

	/**
	 * ６０日以内来店客数
	 */
	private Integer visitCount60days;

	/**
	 * ６０日以内来店比率
	 */
	private String visitRate60days;

	/**
	 * １８０日以内来店客数
	 */
	private Integer visitCount180days;

	/**
	 * １８０日以内来店比率
	 */
	private String visitRate180days;

	public VisitCustomerAnalyzeDto() {
		this.visitCountMounth = 0;
		this.visitCount7days = 0;
		this.visitRate7days = "0.00";
		this.visitCount14days = 0;
		this.visitRate14days = "0.00";
		this.visitCount21days = 0;
		this.visitRate21days = "0.00";
		this.visitCount30days = 0;
		this.visitRate30days = "0.00";
		this.visitCount60days = 0;
		this.visitRate60days = "0.00";
		this.visitCount180days = 0;
		this.visitRate180days = "0.00";
	}

/*	public String getTantouName() {
		return tantouName;
	}

	public void setTantouName(String tantouName) {
		this.tantouName = tantouName;
	}*/

	public String getTantouId() {
		return tantouId;
	}

	public void setTantouId(String tantouId) {
		this.tantouId = tantouId;
	}

	public Integer getVisitCountMounth() {
		return visitCountMounth;
	}

	public void setVisitCountMounth(Integer visitCountMounth) {
		this.visitCountMounth = visitCountMounth;
	}

	public Integer getVisitCount7days() {
		return visitCount7days;
	}

	public void setVisitCount7days(Integer visitCount7days) {
		this.visitCount7days = visitCount7days;
	}

	public String getvisitRate7days() {
		return visitRate7days;
	}

	public void setVisitRate7days(String visitRate7days) {
		this.visitRate7days = visitRate7days;
	}

	public Integer getVisitCount14days() {
		return visitCount14days;
	}

	public void setVisitCount14days(Integer visitCount14days) {
		this.visitCount14days = visitCount14days;
	}

	public String getVisitRate14days() {
		return visitRate14days;
	}

	public void setVisitRate14days(String visitRate14days) {
		this.visitRate14days = visitRate14days;
	}

	public Integer getVisitCount21days() {
		return visitCount21days;
	}

	public void setVisitCount21days(Integer visitCount21days) {
		this.visitCount21days = visitCount21days;
	}

	public String getVisitRate21days() {
		return visitRate21days;
	}

	public void setVisitRate21days(String visitRate21days) {
		this.visitRate21days = visitRate21days;
	}

	public Integer getVisitCount30days() {
		return visitCount30days;
	}

	public void setVisitCount30days(Integer visitCount30days) {
		this.visitCount30days = visitCount30days;
	}

	public String getVisitRate30days() {
		return visitRate30days;
	}

	public void setVisitRate30days(String visitRate30days) {
		this.visitRate30days = visitRate30days;
	}

	public Integer getVisitCount60days() {
		return visitCount60days;
	}

	public void setVisitCount60days(Integer visitCount60days) {
		this.visitCount60days = visitCount60days;
	}

	public String getVisitRate60days() {
		return visitRate60days;
	}

	public void setVisitRate60days(String visitRate60days) {
		this.visitRate60days = visitRate60days;
	}

	public Integer getVisitCount180days() {
		return visitCount180days;
	}

	public void setVisitCount180days(Integer visitCount180days) {
		this.visitCount180days = visitCount180days;
	}

	public String getVisitRate180days() {
		return visitRate180days;
	}

	public void setVisitRate180days(String visitRate180days) {
		this.visitRate180days = visitRate180days;
	}



}

