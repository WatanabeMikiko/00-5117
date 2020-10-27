/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma020;

import java.io.Serializable;
import java.util.List;

import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.dto.MailProDivideRowDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.dto.MailProStatRowDto;
import jp.co.groony.hm.web.hmma.dto.HansokuUserRowDto;

/**
 * ジョイントメールアプリ拡張DTO
 * @author ootsubo
 *
 */
public class MailProAppExpDto extends MailProAppDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2738183465449474521L;

	/**
	 * 状況一覧
	 */
	private List<MailProStatRowDto> mpsRowList;
	
	/**
	 * フォルダリスト
	 */
	private List<MailProFolderRowDto> mpfRowList;

	/**
	 * 振分リスト
	 */
	private List<MailProDivideRowDto> mpdRowList;
	
	/**
	 * 販促ユーザリスト
	 */
	private List<HansokuUserRowDto> haUserRowList;
	
	/**
	 * 新規追加フラグ
	 */
	private boolean newFlg;
	
	/**
	 * 新規追加アプリを識別するための仮のアプリ番号
	 */
	private String kariMpaNo;
	
	/**
	 * 編集前メールアドレス
	 */
	private String befMpaMailAddress;
	
	/**
	 * 参照権限保持ユーザ設定インタフェース上の
	 * すべてチェックフラグ
	 */
	private boolean allUserCheck;

	/**
	 * @return kariMpaNo
	 */
	public String getKariMpaNo() {
		return kariMpaNo;
	}

	/**
	 * @param kariMpaNo 設定する kariMpaNo
	 */
	public void setKariMpaNo(String kariMpaNo) {
		this.kariMpaNo = kariMpaNo;
	}

	/**
	 * @return mpdRowList
	 */
	public List<MailProDivideRowDto> getMpdRowList() {
		return mpdRowList;
	}

	/**
	 * @param mpdRowList 設定する mpdRowList
	 */
	public void setMpdRowList(List<MailProDivideRowDto> mpdRowList) {
		this.mpdRowList = mpdRowList;
	}

	/**
	 * @return mpfRowList
	 */
	public List<MailProFolderRowDto> getMpfRowList() {
		return mpfRowList;
	}

	/**
	 * @param mpfRowList 設定する mpfRowList
	 */
	public void setMpfRowList(List<MailProFolderRowDto> mpfRowList) {
		this.mpfRowList = mpfRowList;
	}

	/**
	 * @return mpsRowList
	 */
	public List<MailProStatRowDto> getMpsRowList() {
		return mpsRowList;
	}

	/**
	 * @param mpsRowList 設定する mpsRowList
	 */
	public void setMpsRowList(List<MailProStatRowDto> mpsRowList) {
		this.mpsRowList = mpsRowList;
	}

	/**
	 * @return newFlg
	 */
	public boolean isNewFlg() {
		return newFlg;
	}

	/**
	 * @param newFlg 設定する newFlg
	 */
	public void setNewFlg(boolean newFlg) {
		this.newFlg = newFlg;
	}

	/**
	 * @return befMpaMailAddress
	 */
	public String getBefMpaMailAddress() {
		return befMpaMailAddress;
	}

	/**
	 * @param befMpaMailAddress 設定する befMpaMailAddress
	 */
	public void setBefMpaMailAddress(String befMpaMailAddress) {
		this.befMpaMailAddress = befMpaMailAddress;
	}

	/**
	 * @return haUserRowList
	 */
	public List<HansokuUserRowDto> getHaUserRowList() {
		return haUserRowList;
	}

	/**
	 * @param haUserRowList 設定する haUserRowList
	 */
	public void setHaUserRowList(List<HansokuUserRowDto> haUserRowList) {
		this.haUserRowList = haUserRowList;
	}

	/**
	 * @return allUserCheck
	 */
	public boolean isAllUserCheck() {
		return allUserCheck;
	}

	/**
	 * @param allUserCheck 設定する allUserCheck
	 */
	public void setAllUserCheck(boolean allUserCheck) {
		this.allUserCheck = allUserCheck;
	}
}
