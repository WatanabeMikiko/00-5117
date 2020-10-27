/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="ec_customer_mail_body")
public class EcCustomerMailBodyDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 3034987588608235510L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private String ecmMethodCd;
	/**
	 *
	 */
	private boolean ecmSendFlg;
	/**
	 *
	 */
	private String ecmBodyText;
	/**
	 *
	 */
	private String ecmTitle;
/**
 * 以下、DB項目以外
 */
	/**
	 *
	 */
	private String ecmMethodName;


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
	 * @return ecmMethodCd
	 */
	@Column("ecm_method_cd")
	public String getEcmMethodCd() {
		return ecmMethodCd;
	}

	/**
	 * @param ecmMethodCd セットする ecmMethodCd
	 */
	public void setEcmMethodCd(String ecmMethodCd) {
		this.ecmMethodCd = ecmMethodCd;
	}

	/**
	 * @return ecmSendFlg
	 */
	public boolean isEcmSendFlg() {
		return ecmSendFlg;
	}

	/**
	 * @param ecmSendFlg セットする ecmSendFlg
	 */
	public void setEcmSendFlg(boolean ecmSendFlg) {
		this.ecmSendFlg = ecmSendFlg;
	}

	/**
	 * @return ecmBodyText
	 */
	@Column("ecm_body_text")
	public String getEcmBodyText() {
		return ecmBodyText;
	}

	/**
	 * @param ecmBodyText セットする ecmBodyText
	 */
	public void setEcmBodyText(String ecmBodyText) {
		this.ecmBodyText = ecmBodyText;
	}

	/**
	 * @return ecmTitle
	 */
	@Column("ecm_title")
	public String getEcmTitle() {
		return ecmTitle;
	}

	/**
	 * @param ecmTitle セットする ecmTitle
	 */
	public void setEcmTitle(String ecmTitle) {
		this.ecmTitle = ecmTitle;
	}

	/**
	 * @return ecmMethodName
	 */
	public String getEcmMethodName() {
		return ecmMethodName;
	}

	/**
	 * @param ecmMethodName セットする ecmMethodName
	 */
	public void setEcmMethodName(String ecmMethodName) {
		this.ecmMethodName = ecmMethodName;
	}

}
