/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="role_page_mapping")
public class RolePageMappingDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3962273490243430147L;

	/**
	 * 
	 */
	public String serviceCd;

	/**
	 * 
	 */
	public String funcCd;

	/**
	 * 
	 */
	public String pageId;

	/**
	 * 
	 */
	public String rmPageName;

	/**
	 * 
	 */
	public String regUser;

	/**
	 * 
	 */
	public Timestamp regDate;

	/**
	 * 
	 */
	public String updUser;

	/**
	 * 
	 */
	public Timestamp timestamp;

	public String getFuncCd() {
		return funcCd;
	}

	public void setFuncCd(String funcCd) {
		this.funcCd = funcCd;
	}

	public String getPageId() {
		return pageId;
	}

	public void setPageId(String pageId) {
		this.pageId = pageId;
	}

	public Timestamp getRegDate() {
		return regDate;
	}

	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	public String getRegUser() {
		return regUser;
	}

	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	public String getRmPageName() {
		return rmPageName;
	}

	public void setRmPageName(String rmPageName) {
		this.rmPageName = rmPageName;
	}

	public String getServiceCd() {
		return serviceCd;
	}

	public void setServiceCd(String serviceCd) {
		this.serviceCd = serviceCd;
	}

	public Timestamp getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	public String getUpdUser() {
		return updUser;
	}

	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

}
