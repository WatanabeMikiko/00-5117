/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * クレジット決済手数料範囲指定
 *
 * @author h.ikemoto
 *
 */
@Bean(table="credit_settle_fee_range")
public class CreditSettleFeeRangeDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -3619168054931470659L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private String csfrMethodCd;
	/**
	 *
	 */
	private Integer csfrFromMoney;
	/**
	 *
	 */
	private Integer csfrToMoney;
	/**
	 *
	 */
	private Integer csfrFee;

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
	 * @return csfrMethodCd
	 */
	@Column("csfr_method_cd")
	public String getCsfrMethodCd() {
		return csfrMethodCd;
	}

	/**
	 * @param csfrMethodCd セットする csfrMethodCd
	 */
	public void setCsfrMethodCd(String csfrMethodCd) {
		this.csfrMethodCd = csfrMethodCd;
	}

	/**
	 * @return csfrFromMoney
	 */
	@Column("csfr_from_money")
	public Integer getCsfrFromMoney() {
		return csfrFromMoney;
	}

	/**
	 * @param csfrFromMoney セットする csfrFromMoney
	 */
	public void setCsfrFromMoney(Integer csfrFromMoney) {
		this.csfrFromMoney = csfrFromMoney;
	}

	/**
	 * @return csfrToMoney
	 */
	@Column("csfr_to_money")
	public Integer getCsfrToMoney() {
		return csfrToMoney;
	}

	/**
	 * @param csfrToMoney セットする csfrToMoney
	 */
	public void setCsfrToMoney(Integer csfrToMoney) {
		this.csfrToMoney = csfrToMoney;
	}

	/**
	 * @return csfrFee
	 */
	@Column("csfr_fee")
	public Integer getCsfrFee() {
		return csfrFee;
	}

	/**
	 * @param csfrFee セットする csfrFee
	 */
	public void setCsfrFee(Integer csfrFee) {
		this.csfrFee = csfrFee;
	}

}
