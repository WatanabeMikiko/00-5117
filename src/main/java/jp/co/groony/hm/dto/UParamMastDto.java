/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author Administrator
 *
 */
@Bean(table="u_param_mast")
public class UParamMastDto implements Serializable {


	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 6791093514298286731L;

	/**
	 * 
	 */
	private Integer companyCd;

	/**
	 * 
	 */
	private String haUserId;

	/**
	 * 
	 */
	private String paramCd;

	/**
	 * 
	 */
	private String paramValue;

	/**
	 * 
	 */
	private String note;

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return paramCd
	 */
	@Column("param_cd")
	public String getParamCd() {
		return paramCd;
	}

	/**
	 * @param paramCd 設定する paramCd
	 */
	public void setParamCd(String paramCd) {
		this.paramCd = paramCd;
	}

	/**
	 * @return paramValue
	 */
	@Column("param_value")
	public String getParamValue() {
		return paramValue;
	}

	/**
	 * @param paramValue 設定する paramValue
	 */
	public void setParamValue(String paramValue) {
		this.paramValue = paramValue;
	}

	/**
	 * @return note
	 */
	public String getNote() {
		return note;
	}

	/**
	 * @param note 設定する note
	 */
	public void setNote(String note) {
		this.note = note;
	}

	/**
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId 設定する haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

}
