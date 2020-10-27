/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma030;

import java.io.Serializable;
import java.sql.Timestamp;


/**
 * 売上グラフ用売上DTO
 * @author shirokawa
 *
 */
public class SalesGraphDto implements Serializable  {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3534795182006301692L;

	/**
	 * 営業日
	 */
	private Timestamp openDate;

	/**
	 * 売上
	 */
	private Long salSaleProceeds;

	/**
	 * 入客数
	 */
	private Integer salHeadCount;

	/**
	 * @return openDate
	 */
	public Timestamp getOpenDate() {
		return openDate;
	}

	/**
	 * @param openDate セットする openDate
	 */
	public void setOpenDate(Timestamp openDate) {
		this.openDate = openDate;
	}


	/**
	 * @return salSaleProceeds
	 */
	public Long getSalSaleProceeds() {
		return salSaleProceeds;
	}

	/**
	 * @param salSaleProceeds セットする salSaleProceeds
	 */
	public void setSalSaleProceeds(Long salSaleProceeds) {
		this.salSaleProceeds = salSaleProceeds;
	}

	/**
	 * @return salHeadCount
	 */
	public Integer getSalHeadCount() {
		return salHeadCount;
	}

	/**
	 * @param salHeadCount セットする salHeadCount
	 */
	public void setSalHeadCount(Integer salHeadCount) {
		this.salHeadCount = salHeadCount;
	}

}