
/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.sql.Date;


/**
 * 継続率表日別 継続率DTO
 */
public class Hmma02260DaysDto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5645926356445395069L;

	/**
	 * 初来店日
	 */
	private Date firstVisitDate;

	/**
	 * 継続来店日
	 */
	private Date continueVisitDate;

	/**
	 * 継続来店者
	 */
	private Integer continueVisitors;

	/**
	 * 継続率
	 */
	private Float continueRate;

	/**
	 * @return firstVisitDate
	 */
	public Date getFirstVisitDate() {
		return firstVisitDate;
	}

	/**
	 * @param firstVisitDate セットする firstVisitDate
	 */
	public void setFirstVisitDate(Date firstVisitDate) {
		this.firstVisitDate = firstVisitDate;
	}

	/**
	 * @return continueVisitDate
	 */
	public Date getContinueVisitDate() {
		return continueVisitDate;
	}

	/**
	 * @param continueVisitDate セットする continueVisitDate
	 */
	public void setContinueVisitDate(Date continueVisitDate) {
		this.continueVisitDate = continueVisitDate;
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
