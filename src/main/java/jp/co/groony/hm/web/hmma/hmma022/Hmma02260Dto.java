
/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.sql.Date;
import java.util.List;


/**
 * 継続率表日別DTO
 */
public class Hmma02260Dto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5645926356445395069L;

	/**
	 * 期間（何日目）
	 */
	private Integer days;

	/**
	 * 初来店日
	 */
	private Date firstVisitDate;

	/**
	 * 初来店者
	 */
	private Integer firstVisitors;

	/**
	 * 継続率リスト
	 */
	private List<Hmma02260DaysDto> continueRateItems;

	/**
	 * @return days
	 */
	public Integer getDays() {
		return days;
	}

	/**
	 * @param days セットする days
	 */
	public void setDays(Integer days) {
		this.days = days;
	}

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
	 * @return continueRateItems
	 */
	public List<Hmma02260DaysDto> getContinueRateItems() {
		return continueRateItems;
	}

	/**
	 * @param continueRateItems セットする continueRateItems
	 */
	public void setContinueRateItems(List<Hmma02260DaysDto> continueRateItems) {
		this.continueRateItems = continueRateItems;
	}
}
