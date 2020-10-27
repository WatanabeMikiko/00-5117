
/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.sql.Date;
import java.util.List;


/**
 * 継続率表週別DTO
 */
public class Hmma02261Dto implements Serializable {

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
	 * 初来店者
	 */
	private Integer firstVisitors;

	/**
	 * 継続率リスト
	 */
	private List<Hmma02261WeeksDto> continueRateItems;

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
	public List<Hmma02261WeeksDto> getContinueRateItems() {
		return continueRateItems;
	}

	/**
	 * @param continueRateItems セットする continueRateItems
	 */
	public void setContinueRateItems(List<Hmma02261WeeksDto> continueRateItems) {
		this.continueRateItems = continueRateItems;
	}
}
