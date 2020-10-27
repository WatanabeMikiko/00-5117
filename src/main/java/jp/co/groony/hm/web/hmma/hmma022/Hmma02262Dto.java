
/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.sql.Date;
import java.util.List;


/**
 * 継続率表月別DTO
 */
public class Hmma02262Dto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5645926356445395069L;

	/**
	 * 期間（何ヶ月目）
	 */
	private Integer months;

	/**
	 * 初来店月（1日）
	 */
	private Date firstVisitMonth;

	/**
	 * 初来店者
	 */
	private Integer firstVisitors;

	/**
	 * 継続率リスト
	 */
	private List<Hmma02262MonthsDto> continueRateItems;

	/**
	 * @return months
	 */
	public Integer getMonths() {
		return months;
	}

	/**
	 * @param months セットする months
	 */
	public void setMonths(Integer months) {
		this.months = months;
	}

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
	public List<Hmma02262MonthsDto> getContinueRateItems() {
		return continueRateItems;
	}

	/**
	 * @param continueRateItems セットする continueRateItems
	 */
	public void setContinueRateItems(List<Hmma02262MonthsDto> continueRateItems) {
		this.continueRateItems = continueRateItems;
	}
}
