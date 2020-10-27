
/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.sql.Date;


/**
 * 継続率表日別 継続来店者DTO
 */
public class Hmma02262ContinueVisitorsTempDto implements Serializable {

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
	 * 初来店月（1日）
	 */
	private Date firstVisitMonth;
	/**
	 * 継続来店月（1日）
	 */
	private Date continueVisitMonth;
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
