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

}
