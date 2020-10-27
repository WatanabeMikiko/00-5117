/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 新規予約フォーム 店舗
 *
 * @author h.ikemoto
 *
 */
@Bean(table="new_reservation_form_office")
public class NewReservationFormOfficeDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -3778383252406698778L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer formNo;
	/**
	 *
	 */
	private Integer officeCd;
	/**
	 *
	 */
	private String cautionText;
	/**
	 *
	 */
	private String completeMailText;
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
	 * @return formNo
	 */
	@Column("form_no")
	public Integer getFormNo() {
		return formNo;
	}

	/**
	 * @param formNo セットする formNo
	 */
	public void setFormNo(Integer formNo) {
		this.formNo = formNo;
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
	 * @return cautionText
	 */
	@Column("caution_text")
	public String getCautionText() {
		return cautionText;
	}

	/**
	 * @param cautionText セットする cautionText
	 */
	public void setCautionText(String cautionText) {
		this.cautionText = cautionText;
	}

	/**
	 * @return completeMailText
	 */
	@Column("complete_mail_text")
	public String getCompleteMailText() {
		return completeMailText;
	}

	/**
	 * @param completeMailText セットする completeMailText
	 */
	public void setCompleteMailText(String completeMailText) {
		this.completeMailText = completeMailText;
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
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
