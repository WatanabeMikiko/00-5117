/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author s.hanzawa
 *
 */
@Bean(table="remarks_type")
public class RemarksTypeDto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3029483895676665623L;

	/**
	 * 
	 */
	private Integer companyCd;
	/**
	 * 
	 */
	private String remarksTypeCd;
	/**
	 * 
	 */
	private String remarksName;
	/**
	 * 
	 */
	private Integer dispOrder;
	/**
	 * 
	 */
	private String regUser;
	/**
	 * 
	 */
	private Timestamp regDate;
	/**
	 * 
	 */
	private String updUser;
	/**
	 * 
	 */
	private Timestamp updDate;
	/**
	 * 
	 */
	private Timestamp syncKeyDate;
	/**
	 * 
	 */
	private String syncKbn;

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
	 * @return remarksTypeCd
	 */
	@Column("remarks_type_cd")
	public String getRemarksTypeCd() {
		return remarksTypeCd;
	}

	/**
	 * @param remarksTypeCd セットする remarksTypeCd
	 */
	public void setRemarksTypeCd(String remarksTypeCd) {
		this.remarksTypeCd = remarksTypeCd;
	}

	/**
	 * @return remarksName
	 */
	@Column("remarks_name")
	public String getRemarksName() {
		return remarksName;
	}

	/**
	 * @param remarksName セットする remarksName
	 */
	public void setRemarksName(String remarksName) {
		this.remarksName = remarksName;
	}

	/**
	 * @return dispOrder
	 */
	@Column("disp_order")
	public Integer getDispOrder() {
		return dispOrder;
	}

	/**
	 * @param dispOrder セットする dispOrder
	 */
	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser セットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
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

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

	/**
	 * @return syncKeyDate
	 */
	@Column("sync_key_date")
	public Timestamp getSyncKeyDate() {
		return syncKeyDate;
	}

	/**
	 * @param syncKeyDate セットする syncKeyDate
	 */
	public void setSyncKeyDate(Timestamp syncKeyDate) {
		this.syncKeyDate = syncKeyDate;
	}

	/**
	 * @return syncKbn
	 */
	@Column("sync_kbn")
	public String getSyncKbn() {
		return syncKbn;
	}

	/**
	 * @param syncKbn セットする syncKbn
	 */
	public void setSyncKbn(String syncKbn) {
		this.syncKbn = syncKbn;
	}

}
