
/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.sql.Date;


/**
 * 継続率表週別 継続率DTO
 */
public class Hmma02261WeeksDto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5645926356445395069L;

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
	 * 継続来店者
	 */
	private Integer continueVisitors;

	/**
	 * 継続率
	 */
	private Float continueRate;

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

	/**
	 * @return continueRate
	 */
	public Float getContinueRate() {
		return continueRate;
	}

	/**
	 * @param continueRate セットする continueRate
	 */
	public void setContinueRate(Float continueRate) {
		this.continueRate = continueRate;
	}
}
