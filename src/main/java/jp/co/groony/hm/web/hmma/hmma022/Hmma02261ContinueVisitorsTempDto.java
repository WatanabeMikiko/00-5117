
/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.sql.Date;


/**
 * 継続率表週別 継続来店者DTO
 */
public class Hmma02261ContinueVisitorsTempDto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -9010085462264333869L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 初来店開始日
	 */
	private Date firstVisitStartDate;
	/**
	 * 初来店終了日
	 */
	private Date firstVisitEndDate;
	/**
	 * 継続来店開始日
	 */
	private Date continueVisitStartDate;
	/**
	 * 継続来店終了日
	 */
	private Date continueVisitEndDate;
	/**
	 * 初来店者
	 */
	private Integer firstVisitors;

	/**
	 * 継続来店者
	 */
	private Integer continueVisitors;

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
	 * @return firstVisitStartDate
	 */
	public Date getFirstVisitStartDate() {
		return firstVisitStartDate;
	}

	/**
	 * @param firstVisitStartDate セットする firstVisitStartDate
	 */
	public void setFirstVisitStartDate(Date firstVisitStartDate) {
		this.firstVisitStartDate = firstVisitStartDate;
	}

	/**
	 * @return firstVisitEndDate
	 */
	public Date getFirstVisitEndDate() {
		return firstVisitEndDate;
	}

	/**
	 * @param firstVisitEndDate セットする firstVisitEndDate
	 */
	public void setFirstVisitEndDate(Date firstVisitEndDate) {
		this.firstVisitEndDate = firstVisitEndDate;
	}

	/**
	 * @return continueVisitStartDate
	 */
	public Date getContinueVisitStartDate() {
		return continueVisitStartDate;
	}

	/**
	 * @param continueVisitStartDate セットする continueVisitStartDate
	 */
	public void setContinueVisitStartDate(Date continueVisitStartDate) {
		this.continueVisitStartDate = continueVisitStartDate;
	}

	/**
	 * @return continueVisitEndDate
	 */
	public Date getContinueVisitEndDate() {
		return continueVisitEndDate;
	}

	/**
	 * @param continueVisitEndDate セットする continueVisitEndDate
	 */
	public void setContinueVisitEndDate(Date continueVisitEndDate) {
		this.continueVisitEndDate = continueVisitEndDate;
	}

	/**
	 * @return firstVisitors
	 */
	public Integer getFirstVisitors() {
		return firstVisitors;
	}

	/**
	 * @param firstVisitors セットする firstVisitors
	 */
	public void setFirstVisitors(Integer firstVisitors) {
		this.firstVisitors = firstVisitors;
	}

	/**
	 * @return continueVisitors
	 */
	public Integer getContinueVisitors() {
		return continueVisitors;
	}

	/**
	 * @param continueVisitors セットする continueVisitors
	 */
	public void setContinueVisitors(Integer continueVisitors) {
		this.continueVisitors = continueVisitors;
	}
}
