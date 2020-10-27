/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma055;

import java.io.Serializable;


/**
 * 販促ユーザDto（表示＆選択用）
 * @author shimajiri;2010/06/09
 *
 */
public class HaUserMlChkDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 4128442176961196171L;

	/**
	 * 販促ユーザ名
	 * @author shimajiri;2010/06/09
	 */
	private String haUserName;

	/**
	 * 販促ユーザID
	 * @author shimajiri;2010/06/09
	 */
	private String haUserId;

	/**
	 * 販促ユーザチェック
	 * @author shimajiri;2010/06/09
	 */
	private boolean haUserCheck;

	/**
	 * 販促ユーザメールアドレス
	 * @author shimajiri;2010/06/09
	 */
	private String haUserMail;

	/**
	 * @author shimajiri;2010/06/09
	 * @return haUserMail
	 */
	public String getHaUserMail() {
		return haUserMail;
	}

	/**
	 * @author shimajiri;2010/06/09
	 * @param haUserMail 設定する haUserMail
	 */
	public void setHaUserMail(String haUserMail) {
		this.haUserMail = haUserMail;
	}

	/**
	 * @author shimajiri;2010/06/09
	 * @return haUserId
	 */
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @author shimajiri;2010/06/09
	 * @param haUserId 設定する haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @author shimajiri;2010/06/09
	 * @return mlName
	 */
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @author shimajiri;2010/06/09
	 * @param haUserName 設定する mlName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	/**
	 * @author shimajiri;2010/06/09
	 * @return haUserCheck
	 */
	public boolean isHaUserCheck() {
		return haUserCheck;
	}

	/**
	 * @author shimajiri;2010/06/09
	 * @param haUserCheck 設定する haUserCheck
	 */
	public void setHaUserCheck(boolean haUserCheck) {
		this.haUserCheck = haUserCheck;
	}

}
