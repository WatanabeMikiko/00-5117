package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * クレジット決済画面への遷移情報(ベリトランス）
 *
 * @author m.sano
 *
 */
@Bean(table="credit_settle_acting_info_veritrans")
public class CreditSettleActingInfoVeritransDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 755222317237180968L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * ベリトランス社から割り当てられた決済画面URL
	 */
	private String csaivSettleUrl;
	/**
	 * ベリトランス社から割り当てられたPOP SERVER KEY
	 */
	private String csaivPopServerKey;
	/**
	 * ベリトランス社から割り当てられたPOP CLIENT KEY
	 */
	private String csaivPopClientKey;
	/**
	 * 3Dセキュア利用
	 */
	private Boolean csaivUse3dsecure;
	/**
	 * 3Dセキュアバージョン
	 */
	private String csaiv3dsecureVersion;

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
	 * @return csaivSettleUrl
	 */
	@Column("csaiv_settle_url")
	public String getCsaivSettleUrl() {
		return csaivSettleUrl;
	}

	/**
	 * @param csaivSettleUrl セットする csaivSettleUrl
	 */
	public void setCsaivSettleUrl(String csaivSettleUrl) {
		this.csaivSettleUrl = csaivSettleUrl;
	}

	/**
	 * @return csaivPopServerKey
	 */
	@Column("csaiv_pop_server_key")
	public String getCsaivPopServerKey() {
		return csaivPopServerKey;
	}

	/**
	 * @param csaivPopServerKey セットする csaivPopServerKey
	 */
	public void setCsaivPopServerKey(String csaivPopServerKey) {
		this.csaivPopServerKey = csaivPopServerKey;
	}

	/**
	 * @return csaivPopClientKey
	 */
	@Column("csaiv_pop_client_key")
	public String getCsaivPopClientKey() {
		return csaivPopClientKey;
	}

	/**
	 * @param csaivPopClientKey セットする csaivPopClientKey
	 */
	public void setCsaivPopClientKey(String csaivPopClientKey) {
		this.csaivPopClientKey = csaivPopClientKey;
	}

	/**
	 * @return csaivUse3dsecure
	 */
	public Boolean getCsaivUse3dsecure() {
		return csaivUse3dsecure;
	}

	/**
	 * @param csaivUse3dsecure セットする csaivUse3dsecure
	 */
	public void setCsaivUse3dsecure(Boolean csaivUse3dsecure) {
		this.csaivUse3dsecure = csaivUse3dsecure;
	}

	/**
	 * @return csaiv3dsecureVersion
	 */
	public String getCsaiv3dsecureVersion() {
		return csaiv3dsecureVersion;
	}

	/**
	 * @param csaiv3dsecureVersion セットする csaiv3dsecureVersion
	 */
	public void setCsaiv3dsecureVersion(String csaiv3dsecureVersion) {
		this.csaiv3dsecureVersion = csaiv3dsecureVersion;
	}

}
