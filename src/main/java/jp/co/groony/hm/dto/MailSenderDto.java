/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 共通メール送信元
 *
 * @author h.ikemoto
 *
 */
@Bean(table="mail_sender")
public class MailSenderDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 5185754521281098615L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer msId;
	/**
	 *
	 */
	private String msMailAddress;
	/**
	 *
	 */
	private String msSenderName;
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
	 * @return msId
	 */
	@Column("ms_id")
	public Integer getMsId() {
		return msId;
	}

	/**
	 * @param msId セットする msId
	 */
	public void setMsId(Integer msId) {
		this.msId = msId;
	}

	/**
	 * @return msMailAddress
	 */
	@Column("ms_mail_address")
	public String getMsMailAddress() {
		return msMailAddress;
	}

	/**
	 * @param msMailAddress セットする msMailAddress
	 */
	public void setMsMailAddress(String msMailAddress) {
		this.msMailAddress = msMailAddress;
	}

	/**
	 * @return msSenderName
	 */
	@Column("ms_sender_name")
	public String getMsSenderName() {
		return msSenderName;
	}

	/**
	 * @param msSenderName セットする msSenderName
	 */
	public void setMsSenderName(String msSenderName) {
		this.msSenderName = msSenderName;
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
