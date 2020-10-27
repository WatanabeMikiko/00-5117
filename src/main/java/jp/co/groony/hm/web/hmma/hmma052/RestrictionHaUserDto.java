/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma052;

import java.io.Serializable;


/**
 * @author shimajiri
 *
 */
public class RestrictionHaUserDto  implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 6237377031222350008L;

	/**
	 * 販促ユーザID
	 */
	private String haUserId;

	/**
	 * 販促ユーザ名
	 */
	private String haUserName;

	/**
	 * 拘束時間フラグ
	 */
	private boolean restrictionFlg;
	/**
	 * 候補No
	 */
	private Integer candidatureNo;

	/**
	 * 選択候補フラグ
	 */
	private boolean candidatureCheck;

	/**
	 * 候補日付
	 */
	private String candidatureDate;

	/**
	 * 候補時間
	 */
	private String candidatureTime;
	
	/**
	 * htmlタグ
	 */
	private String tags;
	
	/**
	 * メールアドレス
	 */
	private String haUserMail;	
	
	/**
	 * @return haUserMail
	 */
	public String getHaUserMail() {
		return haUserMail;
	}

	/**
	 * @param haUserMail 設定する haUserMail
	 */
	public void setHaUserMail(String haUserMail) {
		this.haUserMail = haUserMail;
	}

	/**
	 * @return haUserId
	 */
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId 設定する haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return haUserName
	 */
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @param haUserName 設定する haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	/**
	 * @return restrictionFlg
	 */
	public boolean isRestrictionFlg() {
		return restrictionFlg;
	}

	/**
	 * @param restrictionFlg 設定する restrictionFlg
	 */
	public void setRestrictionFlg(boolean restrictionFlg) {
		this.restrictionFlg = restrictionFlg;
	}

	/**
	 * @return candidatureCheck
	 */
	public boolean isCandidatureCheck() {
		return candidatureCheck;
	}

	/**
	 * @param candidatureCheck 設定する candidatureCheck
	 */
	public void setCandidatureCheck(boolean candidatureCheck) {
		this.candidatureCheck = candidatureCheck;
	}

	/**
	 * @return candidatureDate
	 */
	public String getCandidatureDate() {
		return candidatureDate;
	}

	/**
	 * @param candidatureDate 設定する candidatureDate
	 */
	public void setCandidatureDate(String candidatureDate) {
		this.candidatureDate = candidatureDate;
	}

	/**
	 * @return candidatureNo
	 */
	public Integer getCandidatureNo() {
		return candidatureNo;
	}

	/**
	 * @param candidatureNo 設定する candidatureNo
	 */
	public void setCandidatureNo(Integer candidatureNo) {
		this.candidatureNo = candidatureNo;
	}

	/**
	 * @return candidatureTime
	 */
	public String getCandidatureTime() {
		return candidatureTime;
	}

	/**
	 * @param candidatureTime 設定する candidatureTime
	 */
	public void setCandidatureTime(String candidatureTime) {
		this.candidatureTime = candidatureTime;
	}

	/**
	 * @return tags
	 */
	public String getTags() {
		return tags;
	}

	/**
	 * @param tags 設定する tags
	 */
	public void setTags(String tags) {
		this.tags = tags;
	}


}
