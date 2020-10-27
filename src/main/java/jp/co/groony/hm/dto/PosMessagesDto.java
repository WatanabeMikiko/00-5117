/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * POSメッセージTBL DTO
 * @author matsuda
 *
 */
@Bean(table="pos_messages")
public class PosMessagesDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 985094560757410675L;

	/**
	 * 
	 */
	private String posMessageCd;

	/**
	 * 
	 */
	private String posMessageBody;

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
	 * @return posMessageCd
	 */
	@Column("pos_message_cd")
	public String getPosMessageCd() {
		return posMessageCd;
	}

	/**
	 * @param posMessageCd 設定する posMessageCd
	 */
	public void setPosMessageCd(String posMessageCd) {
		this.posMessageCd = posMessageCd;
	}

	/**
	 * @return posMessageBody
	 */
	@Column("pos_message_body")
	public String getPosMessageBody() {
		return posMessageBody;
	}

	/**
	 * @param posMessageBody 設定する posMessageBody
	 */
	public void setPosMessageBody(String posMessageBody) {
		this.posMessageBody = posMessageBody;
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
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
