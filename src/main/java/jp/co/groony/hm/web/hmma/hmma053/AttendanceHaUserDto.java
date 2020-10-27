/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma053;

import java.io.Serializable;


/**
 * @author shimajiri
 *
 */
public class AttendanceHaUserDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4987533703209216074L;

	/*---------------------------------------*/
	/*-メンバ変数							-*/
	/*---------------------------------------*/
	/**
	 * 販促ユーザID
	 */
	private String haUserChkId;

	/**
	 * 販促ユーザ名
	 */
	private String haUserChkName;

	/**
	 * ダイアログで選択チェック
	 */
	private boolean haUserChk;
	/**
	 * 改行タグ
	 */
	private String tags;

	/*---------------------------------------*/
	/*-メソッド								-*/
	/*---------------------------------------*/
	/**
	 * @return haUserChk
	 */
	public boolean isHaUserChk() {
		return haUserChk;
	}

	/**
	 * @param haUserChk 設定する haUserChk
	 */
	public void setHaUserChk(boolean haUserChk) {
		this.haUserChk = haUserChk;
	}

	/**
	 * @return haUserId
	 */
	public String getHaUserChkId() {
		return haUserChkId;
	}

	/**
	 * @param haUserId 設定する haUserId
	 */
	public void setHaUserChkId(String haUserId) {
		this.haUserChkId = haUserId;
	}

	/**
	 * @return haUserName
	 */
	public String getHaUserChkName() {
		return haUserChkName;
	}

	/**
	 * @param haUserName 設定する haUserName
	 */
	public void setHaUserChkName(String haUserName) {
		this.haUserChkName = haUserName;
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
