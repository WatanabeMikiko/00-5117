
/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;


/**
 * 継続率表日別来客・未来客DTO
 */
public class Hmma02263CustomersDto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6303036210192829762L;

	/**
	 * 来店客 顧客コード
	 */
	private Integer visitingkokyakuCd;

	/**
	 * 来店客
	 */
	private String visitingCustomers;

	/**
	 * 未来店客 顧客コード
	 */
	private Integer nonVisitingkokyakuCd;

	/**
	 * 未来店客
	 */
	private String nonVisitingCustomers;

	/**
	 * @return visitingkokyakuCd
	 */
	public Integer getVisitingkokyakuCd() {
		return visitingkokyakuCd;
	}

	/**
	 * @param visitingkokyakuCd セットする visitingkokyakuCd
	 */
	public void setVisitingkokyakuCd(Integer visitingkokyakuCd) {
		this.visitingkokyakuCd = visitingkokyakuCd;
	}

	/**
	 * @return visitingCustomers
	 */
	public String getVisitingCustomers() {
		return visitingCustomers;
	}

	/**
	 * @param visitingCustomers セットする visitingCustomers
	 */
	public void setVisitingCustomers(String visitingCustomers) {
		this.visitingCustomers = visitingCustomers;
	}

	/**
	 * @return nonVisitingkokyakuCd
	 */
	public Integer getNonVisitingkokyakuCd() {
		return nonVisitingkokyakuCd;
	}

	/**
	 * @param nonVisitingkokyakuCd セットする nonVisitingkokyakuCd
	 */
	public void setNonVisitingkokyakuCd(Integer nonVisitingkokyakuCd) {
		this.nonVisitingkokyakuCd = nonVisitingkokyakuCd;
	}

	/**
	 * @return nonVisitingCustomers
	 */
	public String getNonVisitingCustomers() {
		return nonVisitingCustomers;
	}

	/**
	 * @param nonVisitingCustomers セットする nonVisitingCustomers
	 */
	public void setNonVisitingCustomers(String nonVisitingCustomers) {
		this.nonVisitingCustomers = nonVisitingCustomers;
	}
}
