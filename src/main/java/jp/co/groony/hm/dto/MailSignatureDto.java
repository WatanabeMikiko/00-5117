/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 共通メール署名
 *
 * @author h.ikemoto
 *
 */
@Bean(table="mail_signature")
public class MailSignatureDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 247455212442114191L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer sigNo;
	/**
	 *
	 */
	private String sigName;
	/**
	 *
	 */
	private String sigText;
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
	 * 画面入力用削除フラグ
	 */
	private boolean chkFlgInput;

	/**
	 * 既存のデータであることを示すフラグ
	 */
	private boolean oldDataFLg;

	/**
	 * 署名内容（画面表示用）
	 */
	private String mmsTextView;


	/**
	 * @return chkFlgInput
	 */
	public boolean isChkFlgInput() {
		return chkFlgInput;
	}

	/**
	 * @param chkFlgInput セットする chkFlgInput
	 */
	public void setChkFlgInput(boolean chkFlgInput) {
		this.chkFlgInput = chkFlgInput;
	}

	/**
	 * @return oldDataFLg
	 */
	public boolean isOldDataFLg() {
		return oldDataFLg;
	}

	/**
	 * @param oldDataFLg セットする oldDataFLg
	 */
	public void setOldDataFLg(boolean oldDataFLg) {
		this.oldDataFLg = oldDataFLg;
	}

	/**
	 * @return mmsTextView
	 */
	public String getMmsTextView() {
		return mmsTextView;
	}

	/**
	 * @param mmsTextView セットする mmsTextView
	 */
	public void setMmsTextView(String mmsTextView) {
		this.mmsTextView = mmsTextView;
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
	 * @return sigNo
	 */
	@Column("sig_no")
	public Integer getSigNo() {
		return sigNo;
	}

	/**
	 * @param sigNo セットする sigNo
	 */
	public void setSigNo(Integer sigNo) {
		this.sigNo = sigNo;
	}

	/**
	 * @return sigName
	 */
	@Column("sig_name")
	public String getSigName() {
		return sigName;
	}

	/**
	 * @param sigName セットする sigName
	 */
	public void setSigName(String sigName) {
		this.sigName = sigName;
	}

	/**
	 * @return sigText
	 */
	@Column("sig_text")
	public String getSigText() {
		return sigText;
	}

	/**
	 * @param sigText セットする sigText
	 */
	public void setSigText(String sigText) {
		this.sigText = sigText;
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
