/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * メルマガ配信顧客条件
 *
 * @author h.ikemoto
 *
 */
@Bean(table="mg_group_customer_cond")
public class MgGroupCustomerCondDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1111508504643983491L;
	
/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer mgNo;
	/**
	 *
	 */
	private String mgcCondKbn;
	/**
	 *
	 */
	private String mgcItemCd;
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
	private Timestamp timestamp;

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
	 * @return mgNo
	 */
	@Column("mg_no")
	public Integer getMgNo() {
		return mgNo;
	}

	/**
	 * @param mgNo セットする mgNo
	 */
	public void setMgNo(Integer mgNo) {
		this.mgNo = mgNo;
	}

	/**
	 * @return mgcCondKbn
	 */
	@Column("mgc_cond_kbn")
	public String getMgcCondKbn() {
		return mgcCondKbn;
	}

	/**
	 * @param mgcCondKbn セットする mgcCondKbn
	 */
	public void setMgcCondKbn(String mgcCondKbn) {
		this.mgcCondKbn = mgcCondKbn;
	}

	/**
	 * @return mgcItemCd
	 */
	@Column("mgc_item_cd")
	public String getMgcItemCd() {
		return mgcItemCd;
	}

	/**
	 * @param mgcItemCd セットする mgcItemCd
	 */
	public void setMgcItemCd(String mgcItemCd) {
		this.mgcItemCd = mgcItemCd;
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
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
