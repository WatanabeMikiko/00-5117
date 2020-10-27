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
@Bean(table="kokyaku_visit_info")
public class KokyakuVisitInfoDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 6644155299377334912L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer officeCd;
	/**
	 *
	 */
	private Integer kviVisitCount;
	/**
	 *
	 */
	private String kviKaiinNo;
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
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return kviVisitCount
	 */
	@Column("kvi_visit_count")
	public Integer getKviVisitCount() {
		return kviVisitCount;
	}

	/**
	 * @param kviVisitCount セットする kviVisitCount
	 */
	public void setKviVisitCount(Integer kviVisitCount) {
		this.kviVisitCount = kviVisitCount;
	}

	/**
	 * @return kviKaiinNo
	 */
	@Column("kvi_kaiin_no")
	public String getKviKaiinNo() {
		return kviKaiinNo;
	}

	/**
	 * @param kviKaiinNo セットする kviKaiinNo
	 */
	public void setKviKaiinNo(String kviKaiinNo) {
		this.kviKaiinNo = kviKaiinNo;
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
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
