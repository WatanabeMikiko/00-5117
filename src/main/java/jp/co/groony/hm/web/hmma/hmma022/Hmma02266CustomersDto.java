
/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;


/**
 * 継続率表日別初来店者DTO
 */
public class Hmma02266CustomersDto implements Serializable {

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
}
