/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約担当選択画面で使用する担当スタッフの列データクラス
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.Serializable;

/**
 * 予約担当選択画面で使用する担当スタッフの列データクラス
 *
 * @author abe
 *
 */
public class StaffColDto  implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -725518356543288469L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * ユーザID
	 */
	private String haUserId;

	/**
	 * ユーザ名
	 */
	private String haUserName;

	/**
	 * ユーザ名 フリガナ
	 */
	private String haUserFurigana;

	/**
	 * 画像ファイル
	 */
	private String haUserImage;

	/**
	 * 公開プロフィール
	 */
	private String haUserProfile;

	/**
	 * 販促ユーザデータ格納ディレクトリ名
	 */
	private String haUserDataDir;

	/**
	 * 選択フラグ（複数スタッフ選択時に使用）
	 */
	private boolean selectFlag;

	/**
	 * @return companyCd
	 */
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
	 * @return haUserImage
	 */
	public String getHaUserImage() {
		return haUserImage;
	}

	/**
	 * @param haUserImage 設定する haUserImage
	 */
	public void setHaUserImage(String haUserImage) {
		this.haUserImage = haUserImage;
	}

	/**
	 * @return haUserProfile
	 */
	public String getHaUserProfile() {
		return haUserProfile;
	}

	/**
	 * @param haUserProfile セットする haUserProfile
	 */
	public void setHaUserProfile(String haUserProfile) {
		this.haUserProfile = haUserProfile;
	}

	/**
	 * @return haUserDataDir
	 */
	public String getHaUserDataDir() {
		return this.haUserDataDir;
	}

	/**
	 * @param haUserDataDir セットする haUserDataDir
	 */
	public void setHaUserDataDir(String haUserDataDir) {
		this.haUserDataDir = haUserDataDir;
	}

	/**
	 * 会社コード null 判定(会社コード null 時は全データなし)
	 * @return 判定結果
	 */
	public boolean isNullCompanyCd() {
		if(null == companyCd)
			return true;
		else
			return false;
	}

	/**
	 * ユーザID null 判定
	 * @return 判定結果
	 */
	public boolean isNullHaUserId() {
		if(null == haUserId)
			return true;
		else if (0 == haUserId.length())
			return true;
		else
			return false;
	}

	/**
	 * 画像ファイル null 判定
	 * @return 判定結果
	 */
	public boolean isNullHaUserImage() {
		if(null == haUserImage)
			return true;
		else if (0 == haUserImage.length())
			return true;
		else if ("".equals(haUserImage.trim()))
			return true;
		else
			return false;
	}

	/**
	 * @return haUserFurigana
	 */
	public String getHaUserFurigana() {
		return haUserFurigana;
	}

	/**
	 * @param haUserFurigana セットする haUserFurigana
	 */
	public void setHaUserFurigana(String haUserFurigana) {
		this.haUserFurigana = haUserFurigana;
	}

	/**
	 * @return selectFlag
	 */
	public boolean isSelectFlag() {
		return selectFlag;
	}

	/**
	 * @param selectFlag セットする selectFlag
	 */
	public void setSelectFlag(boolean selectFlag) {
		this.selectFlag = selectFlag;
	}


}
