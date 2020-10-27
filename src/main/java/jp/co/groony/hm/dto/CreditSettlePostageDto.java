/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * クレジット送料
 *
 * @author h.ikemoto
 *
 */
@Bean(table="credit_settle_postage")
public class CreditSettlePostageDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -1162570191184109914L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer cspPostageCd;
	/**
	 *
	 */
	private String cspDeliveryCompanyName;
	/**
	 *
	 */
	private Integer cspPostageKbn;
	/**
	 *
	 */
	private boolean cspExceptionFlg;
	/**
	 *
	 */
	private String cspExceptionText;

	/**
	 *
	 */
	private Integer cspUniformlyPostage;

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
	 * @return cspPostageCd
	 */
	@Column("csp_postage_cd")
	public Integer getCspPostageCd() {
		return cspPostageCd;
	}

	/**
	 * @param cspPostageCd セットする cspPostageCd
	 */
	public void setCspPostageCd(Integer cspPostageCd) {
		this.cspPostageCd = cspPostageCd;
	}

	/**
	 * @return cspDeliveryCompanyName
	 */
	@Column("csp_delivery_company_name")
	public String getCspDeliveryCompanyName() {
		return cspDeliveryCompanyName;
	}

	/**
	 * @param cspDeliveryCompanyName セットする cspDeliveryCompanyName
	 */
	public void setCspDeliveryCompanyName(String cspDeliveryCompanyName) {
		this.cspDeliveryCompanyName = cspDeliveryCompanyName;
	}

	/**
	 * @return cspPostageKbn
	 */
	@Column("csp_postage_kbn")
	public Integer getCspPostageKbn() {
		return cspPostageKbn;
	}

	/**
	 * @param cspPostageKbn セットする cspPostageKbn
	 */
	public void setCspPostageKbn(Integer cspPostageKbn) {
		this.cspPostageKbn = cspPostageKbn;
	}

	/**
	 * @return cspExceptionFlg
	 */
	@Column("csp_exception_flg")
	public boolean isCspExceptionFlg() {
		return cspExceptionFlg;
	}

	/**
	 * @param cspExceptionFlg セットする cspExceptionFlg
	 */
	public void setCspExceptionFlg(boolean cspExceptionFlg) {
		this.cspExceptionFlg = cspExceptionFlg;
	}

	/**
	 * @return cspExceptionText
	 */
	@Column("csp_exception_text")
	public String getCspExceptionText() {
		return cspExceptionText;
	}

	/**
	 * @param cspExceptionText セットする cspExceptionText
	 */
	public void setCspExceptionText(String cspExceptionText) {
		this.cspExceptionText = cspExceptionText;
	}

	/**
	 * @return cspUniformlyPostage
	 */
	public Integer getCspUniformlyPostage() {
		return cspUniformlyPostage;
	}

	/**
	 * @param cspUniformlyPostage セットする cspUniformlyPostage
	 */
	public void setCspUniformlyPostage(Integer cspUniformlyPostage) {
		this.cspUniformlyPostage = cspUniformlyPostage;
	}

}
