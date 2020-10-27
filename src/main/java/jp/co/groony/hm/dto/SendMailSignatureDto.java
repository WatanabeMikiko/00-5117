/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 署名テーブルDTO
 * @author ootsubo
 *
 */
@Bean(table="send_mail_signature")
public class SendMailSignatureDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3120596456387519864L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 署名番号
	 */
	private Integer smsNo;

	/**
	 * 署名名称
	 */
	private String smsName;

	/**
	 * 署名内容
	 */
	private String smsText;

	/**
	 * 登録ユーザ
	 */
	private String regUser;

	/**
	 * 登録日付
	 */
	private Timestamp regDate;

	/**
	 * 更新ユーザ
	 */
	private String updUser;

	/**
	 * 更新日付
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
	 * @return smsNo
	 */
	@Column("sms_no")
	public Integer getSmsNo() {
		return smsNo;
	}

	/**
	 * @param smsNo 設定する smsNo
	 */
	public void setSmsNo(Integer smsNo) {
		this.smsNo = smsNo;
	}

	/**
	 * @return smsName
	 */
	@Column("sms_name")
	public String getSmsName() {
		return smsName;
	}

	/**
	 * @param smsName 設定する smsName
	 */
	public void setSmsName(String smsName) {
		this.smsName = smsName;
	}

	/**
	 * @return smsText
	 */
	@Column("sms_text")
	public String getSmsText() {
		return smsText;
	}

	/**
	 * @param smsText 設定する smsText
	 */
	public void setSmsText(String smsText) {
		this.smsText = smsText;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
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
	 * @param regDate 設定する regDate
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
	 * @param updUser 設定する updUser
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

	/**
	 * @return chkFlgInput
	 */
	public boolean isChkFlgInput() {
		return chkFlgInput;
	}

	/**
	 * @param chkFlgInput 設定する chkFlgInput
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
	 * @param oldDataFLg 設定する oldDataFLg
	 */
	public void setOldDataFLg(boolean oldDataFLg) {
		this.oldDataFLg = oldDataFLg;
	}

}
