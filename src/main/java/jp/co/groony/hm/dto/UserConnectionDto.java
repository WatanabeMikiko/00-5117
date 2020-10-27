/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * PKユーザログイン履歴TBL DTO
 * @author ootsubo
 *
 */
@Bean(table="user_connection")
public class UserConnectionDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3685402618256928494L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * ログイン日時
	 */
	private Timestamp loginDate;

	/**
	 * ユーザID
	 */
	private String haUserId;

	/**
	 * userAgent
	 */
	private String userAgent;

	/**
	 * ログイン情報としてcookieに保存するランダム文字列
	 */
	private String haLoginInfoCookieStr;

/*----------------------------------------------*/
/* 表示項目										*/
/*----------------------------------------------*/
	/**
	 * ユーザID
	 */
	private String loginUserId;

	/**
	 * ユーザ名
	 */
	private String loginUserName;

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return loginDate
	 */
	@Column("login_date")
	public Timestamp getLoginDate() {
		return loginDate;
	}

	/**
	 * @param loginDate セットする loginDate
	 */
	public void setLoginDate(Timestamp loginDate) {
		this.loginDate = loginDate;
	}

	/**
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId セットする haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}


	/**
	 * @return userAgent
	 */
	@Column("user_agent")
	public String getUserAgent() {
		return userAgent;
	}

	/**
	 * @param userAgent 設定する userAgent
	 */
	public void setUserAgent(String userAgent) {
		this.userAgent = userAgent;
	}

	/**
	 * @return loginUserId
	 */
	public String getLoginUserId() {
		return loginUserId;
	}

	/**
	 * @param loginUserId セットする loginUserId
	 */
	public void setLoginUserId(String loginUserId) {
		this.loginUserId = loginUserId;
	}

	/**
	 * @return loginUserName
	 */
	public String getLoginUserName() {
		return loginUserName;
	}

	/**
	 * @param loginUserName セットする loginUserName
	 */
	public void setLoginUserName(String loginUserName) {
		this.loginUserName = loginUserName;
	}

	/**
	 * @return haLoginInfoCookieStr
	 */
	public String getHaLoginInfoCookieStr() {
		return haLoginInfoCookieStr;
	}

	/**
	 * @param haLoginInfoCookieStr セットする haLoginInfoCookieStr
	 */
	public void setHaLoginInfoCookieStr(String haLoginInfoCookieStr) {
		this.haLoginInfoCookieStr = haLoginInfoCookieStr;
	}

}
