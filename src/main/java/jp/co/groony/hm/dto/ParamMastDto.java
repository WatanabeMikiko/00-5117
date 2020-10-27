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
@Bean(table="param_mast")
public class ParamMastDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4142397163418749002L;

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

}
