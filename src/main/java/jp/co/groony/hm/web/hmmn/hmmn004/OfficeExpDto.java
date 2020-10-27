/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn004;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Column;

/**
 * 営業所テーブル
 *
 * @author h.takahashi
 *
 */
public class OfficeExpDto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4921389705503340035L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 営業所コード
	 */
	private Integer officeCd;

	/**
	 * 営業所名
	 */
	private String officeNm;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 使用有無
	 */
	private boolean useRezeptLink;

	/**
	 * アラート表示有無
	 */
	private boolean useAlertDisp;

	/**
	 * レセコンログインID
	 */
	private String loginId;

	/**
	 * レセコンログインパスワード
	 */
	private String loginPassword;

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd 設定する officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return officeNm
	 */
	@Column("office_nm")
	public String getOfficeNm() {
		return officeNm;
	}

	/**
	 * @param officeNm 設定する officeNm
	 */
	public void setOfficeNm(String officeNm) {
		this.officeNm = officeNm;
	}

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
	 * @return useRezeptLink
	 */
	@Column("use_recept_link")
	public boolean getUseRezeptLink() {
		return useRezeptLink;
	}

	/**
	 * @param useRezeptLink 設定する useRezeptLink
	 */
	public void setUseRezeptLink(boolean useRezeptLink) {
		this.useRezeptLink = useRezeptLink;
	}

	/**
	 * @return useRezeptLink
	 */
	@Column("use_alert_disp")
	public boolean getUseAlertDisp() {
		return useAlertDisp;
	}

	/**
	 * @param useAlertDisp 設定する useAlertDisp
	 */
	public void setUseAlertDisp(boolean useAlertDisp) {
		this.useAlertDisp = useAlertDisp;
	}

	/**
	 * @return loginId
	 */
	@Column("login_id")
	public String getLoginId() {
		return loginId;
	}

	/**
	 * @param loginId 設定する loginId
	 */
	public void setLoginId(String loginId) {
		this.loginId = loginId;
	}

	/**
	 * @return loginPassword
	 */
	@Column("login_password")
	public String getLoginPassword() {
		return loginPassword;
	}

	/**
	 * @param loginPassword 設定する loginPassword
	 */
	public void setLoginPassword(String loginPassword) {
		this.loginPassword = loginPassword;
	}

}
