/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author hamada
 *
 */
@Bean(table="news_letter_sender")
public class NewsLetterSenderDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6523861654198927679L;

	/**
	 * 
	 */
	private int companyCd;

	/**
	 * 
	 */
	private Integer nlsId;

	/**
	 * 
	 */
	private String nlsMailAddress;

	/**
	 * 
	 */
	private String nlsSenderName;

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
	public int getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(int companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return nlsId
	 */
	@Column("nls_id")
	public Integer getNlsId() {
		return nlsId;
	}

	/**
	 * @param nlsId 設定する nlsId
	 */
	public void setNlsId(Integer nlsId) {
		this.nlsId = nlsId;
	}

	/**
	 * @return nlsMailAddress
	 */
	@Column("nls_mail_address")
	public String getNlsMailAddress() {
		return nlsMailAddress;
	}

	/**
	 * @param nlsMailAddress 設定する nlsMailAddress
	 */
	public void setNlsMailAddress(String nlsMailAddress) {
		this.nlsMailAddress = nlsMailAddress;
	}

	/**
	 * @return nlsSenderName
	 */
	@Column("nls_sender_name")
	public String getNlsSenderName() {
		return nlsSenderName;
	}

	/**
	 * @param nlsSenderName 設定する nlsSenderName
	 */
	public void setNlsSenderName(String nlsSenderName) {
		this.nlsSenderName = nlsSenderName;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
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
	 * @param regDate 設定する regDate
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
	 * @param updUser 設定する updUser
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
	 * @param updDate 設定する updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
