/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma030;

import java.io.Serializable;


/**
 * ポータル用売上DTO
 * @author shirokawa
 *
 */
public class SalesPortalDto implements Serializable  {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -482378479975891925L;

	/**
	 * 売上
	 */
	private Long salSaleProceeds;

	/**
	 * 入客数
	 */
	private Integer salHeadCount;

	/**
	 * 目標
	 */
	private Long objectives;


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

	/**
	 * @return objectives
	 */
	public Long getObjectives() {
		return objectives;
	}

	/**
	 * @param objectives セットする objectives
	 */
	public void setObjectives(Long objectives) {
		this.objectives = objectives;
	}

}