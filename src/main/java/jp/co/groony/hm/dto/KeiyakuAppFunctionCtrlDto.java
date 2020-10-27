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
@Bean(table="keiyaku_app_function_ctrl")
public class KeiyakuAppFunctionCtrlDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 6781705957134989134L;
	/**
	 *
	 */
	private Integer khCd;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private String appFunctionCd;

	/**
	 *
	 */
	private Timestamp regDate;

	/**
	 * @return khCd
	 */
	@Column("kh_cd")
	public Integer getKhCd() {
		return khCd;
	}

	/**
	 * @param khCd セットする khCd
	 */
	public void setKhCd(Integer khCd) {
		this.khCd = khCd;
	}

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
	 * @return appFunctionCd
	 */
	@Column("app_function_cd")
	public String getAppFunctionCd() {
		return appFunctionCd;
	}

	/**
	 * @param appFunctionCd セットする appFunctionCd
	 */
	public void setAppFunctionCd(String appFunctionCd) {
		this.appFunctionCd = appFunctionCd;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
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
