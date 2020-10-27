
/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.sql.Date;


/**
 * 継続率表月別 継続率DTO
 */
public class Hmma02262MonthsDto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5645926356445395069L;

	/**
	 * 初来店月（1日）
	 */
	private Date firstVisitMonth;

	/**
	 * 継続来店月（1日）
	 */
	private Date continueVisitMonth;

	/**
	 * 継続来店者
	 */
	private Integer continueVisitors;

	/**
	 * 継続率
	 */
	private Float continueRate;

	/**
	 * @return firstVisitMonth
	 */
	public Date getFirstVisitMonth() {
		return firstVisitMonth;
	}

	/**
	 * @param firstVisitMonth セットする firstVisitMonth
	 */
	public void setFirstVisitMonth(Date firstVisitMonth) {
		this.firstVisitMonth = firstVisitMonth;
	}

	/**
	 * @return continueVisitMonth
	 */
	public Date getContinueVisitMonth() {
		return continueVisitMonth;
	}

	/**
	 * @param continueVisitMonth セットする continueVisitMonth
	 */
	public void setContinueVisitMonth(Date continueVisitMonth) {
		this.continueVisitMonth = continueVisitMonth;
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
