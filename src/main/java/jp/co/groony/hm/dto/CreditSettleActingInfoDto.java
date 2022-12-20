/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * クレジット決済画面への遷移情報
 *
 * @author h.ikemoto
 *
 */
@Bean(table="credit_settle_acting_info")
public class CreditSettleActingInfoDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -4595681238312724757L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private String csaiSettleUrl;
	/**
	 *
	 */
	private String csaiContractCode;
	/**
	 * 3Dセキュア利用(イプシロン)
	 */
	private Boolean csaiUse3dsecure;
	/**
	 * 3Dセキュアバージョン(イプシロン)
	 */
	private String csai3dsecureVersion;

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
	 * @return csaiSettleUrl
	 */
	@Column("csai_settle_url")
	public String getCsaiSettleUrl() {
		return csaiSettleUrl;
	}

	/**
	 * @param csaiSettleUrl セットする csaiSettleUrl
	 */
	public void setCsaiSettleUrl(String csaiSettleUrl) {
		this.csaiSettleUrl = csaiSettleUrl;
	}

	/**
	 * @return csaiContractCode
	 */
	public String getCsaiContractCode() {
		return csaiContractCode;
	}

	/**
	 * @param csaiContractCode セットする csaiContractCode
	 */
	public void setCsaiContractCode(String csaiContractCode) {
		this.csaiContractCode = csaiContractCode;
	}

	/**
	 * @return csaiUseSecure
	 */
	public Boolean getCsaiUse3dsecure() {
		return csaiUse3dsecure;
	}

	/**
	 * @param csaiUseSecure セットする csaiUseSecure
	 */
	public void setCsaiUse3dsecure(Boolean csaiUse3dsecure) {
		this.csaiUse3dsecure = csaiUse3dsecure;
	}

	/**
	 * @return csai3dsecureVersion
	 */
	public String getCsai3dsecureVersion() {
		return csai3dsecureVersion;
	}

	/**
	 * @param csai3dsecureVersion セットする csai3dsecureVersion
	 */
	public void setCsai3dsecureVersion(String csai3dsecureVersion) {
		this.csai3dsecureVersion = csai3dsecureVersion;
	}

}
