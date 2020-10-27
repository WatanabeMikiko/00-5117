/**
 * 
 */
package jp.co.groony.hm.dto;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="credit_settle_postage_range_area")
public class CreditSettlePostageRangeAreaDto {

	/**
	 * 
	 */
	private Integer companyCd;
	/**
	 * 
	 */
	private Integer cspraPostageCd;
	/**
	 * 
	 */
	private Integer cspraFromMoney;
	/**
	 * 
	 */
	private String cspraAddCd;
	/**
	 * 
	 */
	private Integer cspraPostage;

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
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
	 * @return cspraPostageCd
	 */
	@Column("cspra_postage_cd")
	public Integer getCspraPostageCd() {
		return cspraPostageCd;
	}

	/**
	 * @param cspraPostageCd セットする cspraPostageCd
	 */
	public void setCspraPostageCd(Integer cspraPostageCd) {
		this.cspraPostageCd = cspraPostageCd;
	}

	/**
	 * @return cspraFromMoney
	 */
	@Column("cspra_from_money")
	public Integer getCspraFromMoney() {
		return cspraFromMoney;
	}

	/**
	 * @param cspraFromMoney セットする cspraFromMoney
	 */
	public void setCspraFromMoney(Integer cspraFromMoney) {
		this.cspraFromMoney = cspraFromMoney;
	}

	/**
	 * @return cspraAddCd
	 */
	@Column("cspra_add_cd")
	public String getCspraAddCd() {
		return cspraAddCd;
	}

	/**
	 * @param cspraAddCd セットする cspraAddCd
	 */
	public void setCspraAddCd(String cspraAddCd) {
		this.cspraAddCd = cspraAddCd;
	}

	/**
	 * @return cspraPostage
	 */
	@Column("cspra_postage")
	public Integer getCspraPostage() {
		return cspraPostage;
	}

	/**
	 * @param cspraPostage セットする cspraPostage
	 */
	public void setCspraPostage(Integer cspraPostage) {
		this.cspraPostage = cspraPostage;
	}

}
