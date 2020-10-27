/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;

/**
 * 店舗比較表グループDTO
 * @author hyamada
 *
 */
public class TenpoJissekiGroupDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2998869547411091945L;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 部門コード
	 */
	private Integer sectionCd;

	/**
	 * 売上
	 */
	private Integer sellGroupSales;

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
	 * @return sectionCd
	 */
	public Integer getSectionCd() {
		return sectionCd;
	}

	/**
	 * @param sectionCd セットする sectionCd
	 */
	public void setSectionCd(Integer sectionCd) {
		this.sectionCd = sectionCd;
	}

	/**
	 * @return sellGroupSales
	 */
	public Integer getSellGroupSales() {
		return sellGroupSales;
	}

	/**
	 * @param sellGroupSales セットする sellGroupSales
	 */
	public void setSellGroupSales(Integer sellGroupSales) {
		this.sellGroupSales = sellGroupSales;
	}

}
