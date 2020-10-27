/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb052;

import java.io.Serializable;

/**
 * 販促ユーザDTO(モバイル用)
 * @author shimajiri
 *
 */
public class HaUserMobDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7686062008424533594L;
	
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 販促ユーザID
	 */
	private String haUserId;
	/**
	 * 販促ユーザ名
	 */
	private String haUserName;
	/**
	 * 販促ユーザグループ
	 */
	private String haUserGroup;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @author shimajiri;2010/04/28
	 * @return haUserGroup
	 */
	public String getHaUserGroup() {
		return haUserGroup;
	}

	/**
	 * @author shimajiri;2010/04/28
	 * @param haUserGroup 設定する haUserGroup
	 */
	public void setHaUserGroup(String haUserGroup) {
		this.haUserGroup = haUserGroup;
	}

	/**
	 * @author shimajiri;2010/04/28
	 * @return haUserId
	 */
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @author shimajiri;2010/04/28
	 * @param haUserId 設定する haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @author shimajiri;2010/04/28
	 * @return haUserName
	 */
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @author shimajiri;2010/04/28
	 * @param haUserName 設定する haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	
}
