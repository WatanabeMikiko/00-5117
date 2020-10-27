/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * クレジット決済手数料
 *
 * @author h.ikemoto
 *
 */
@Bean(table="credit_settle_fee")
public class CreditSettleFeeDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -1495632771701445074L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private String csfMethodCd;
	/**
	 *
	 */
	private Integer csfFeeKbn;
	/**
	 *
	 */
	private Integer csfUniformlyFee;
	/**
	 *
	 */
	private Integer csfCalculationKbn;

	/**
	 * 備考表示：true
	 */
	private boolean csfExceptionFlg;

	/**
	 * 備考
	 */
	private String csfExceptionText;

	/**
	 * 決済方法名
	 */
	private String csfMethodName;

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
	 * @return csfMethodCd
	 */
	@Column("csf_method_cd")
	public String getCsfMethodCd() {
		return csfMethodCd;
	}

	/**
	 * @param csfMethodCd セットする csfMethodCd
	 */
	public void setCsfMethodCd(String csfMethodCd) {
		this.csfMethodCd = csfMethodCd;
	}

	/**
	 * @return csfFeeKbn
	 */
	@Column("csf_fee_kbn")
	public Integer getCsfFeeKbn() {
		return csfFeeKbn;
	}

	/**
	 * @param csfFeeKbn セットする csfFeeKbn
	 */
	public void setCsfFeeKbn(Integer csfFeeKbn) {
		this.csfFeeKbn = csfFeeKbn;
	}

	/**
	 * @return csfUniformlyFee
	 */
	@Column("csf_uniformly_fee")
	public Integer getCsfUniformlyFee() {
		return csfUniformlyFee;
	}

	/**
	 * @param csfUniformlyFee セットする csfUniformlyFee
	 */
	public void setCsfUniformlyFee(Integer csfUniformlyFee) {
		this.csfUniformlyFee = csfUniformlyFee;
	}

	/**
	 * @return csfCalculationKbn
	 */
	@Column("csf_calculation_kbn")
	public Integer getCsfCalculationKbn() {
		return csfCalculationKbn;
	}

	/**
	 * @param csfCalculationKbn セットする csfCalculationKbn
	 */
	public void setCsfCalculationKbn(Integer csfCalculationKbn) {
		this.csfCalculationKbn = csfCalculationKbn;
	}

	/**
	 * @return csfMethodName
	 */
	public String getCsfMethodName() {
		return csfMethodName;
	}

	/**
	 * @param csfMethodName セットする csfMethodName
	 */
	public void setCsfMethodName(String csfMethodName) {
		this.csfMethodName = csfMethodName;
	}

	/**
	 * @return csfExceptionFlg
	 */
	public boolean isCsfExceptionFlg() {
		return csfExceptionFlg;
	}

	/**
	 * @param csfExceptionFlg セットする csfExceptionFlg
	 */
	public void setCsfExceptionFlg(boolean csfExceptionFlg) {
		this.csfExceptionFlg = csfExceptionFlg;
	}

	/**
	 * @return csfExceptionText
	 */
	public String getCsfExceptionText() {
		return csfExceptionText;
	}

	/**
	 * @param csfExceptionText セットする csfExceptionText
	 */
	public void setCsfExceptionText(String csfExceptionText) {
		this.csfExceptionText = csfExceptionText;
	}

}
