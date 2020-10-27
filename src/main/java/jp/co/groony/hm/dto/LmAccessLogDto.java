/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * ライブメンバーズアクセスログDTO
 * @author kakuta
 *
 */
@Bean(table="lm_access_log")
public class LmAccessLogDto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5749758600287310653L;
	/**
	 * LMアクセスログNO
	 */
	private Integer lmAccessLogNo;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * LM種別(1:PC、2:Mobile、3:アプリ)
	 */
	private Integer lmType;
	/**
	 * セッションID
	 */
	private String sessionId;
	/**
	 * ユーザエージェント
	 */
	private String userAgent;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日時
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日時
	 */
	private Timestamp timestamp;

	/**
	 * @return lmAccessLogNo
	 */
	@Column("lm_access_log_no")
	public Integer getLmAccessLogNo() {
		return lmAccessLogNo;
	}

	/**
	 * @param lmAccessLogNo セットする lmAccessLogNo
	 */
	public void setLmAccessLogNo(Integer lmAccessLogNo) {
		this.lmAccessLogNo = lmAccessLogNo;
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
	 * @return lmType
	 */
	@Column("lm_type")
	public Integer getLmType() {
		return lmType;
	}

	/**
	 * @param lmType セットする lmType
	 */
	public void setLmType(Integer lmType) {
		this.lmType = lmType;
	}

	/**
	 * @return sessionId
	 */
	@Column("session_id")
	public String getSessionId() {
		return sessionId;
	}

	/**
	 * @param sessionId セットする sessionId
	 */
	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}

	/**
	 * @return userAgent
	 */
	@Column("user_agent")
	public String getUserAgent() {
		return userAgent;
	}

	/**
	 * @param userAgent セットする userAgent
	 */
	public void setUserAgent(String userAgent) {
		this.userAgent = userAgent;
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
	public void setTimestamp(Timestamp updDate) {
		this.timestamp = updDate;
	}

}
