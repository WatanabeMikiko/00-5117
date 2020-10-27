
/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.sql.Date;


/**
 * 継続率表週別 初来店者DTO
 */
public class Hmma02261FirstVisitorsTempDto implements Serializable {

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
	 * 初来店者
	 */
	private Integer firstVisitors;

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
}
