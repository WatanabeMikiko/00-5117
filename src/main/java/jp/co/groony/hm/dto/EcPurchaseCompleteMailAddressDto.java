/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="ec_purchase_complete_mail_address")
public class EcPurchaseCompleteMailAddressDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -4515522599705908443L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private String epcmMailAddress;
	/**
	 *
	 */
	private Timestamp regDate;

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
	 * @return epcmMailAddress
	 */
	@Column("epcm_mail_address")
	public String getEpcmMailAddress() {
		return epcmMailAddress;
	}

	/**
	 * @param epcmMailAddress セットする epcmMailAddress
	 */
	public void setEpcmMailAddress(String epcmMailAddress) {
		this.epcmMailAddress = epcmMailAddress;
	}

	/**
	 * @return regDate
	 */
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate セットする regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

}
