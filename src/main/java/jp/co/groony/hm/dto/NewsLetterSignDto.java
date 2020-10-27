/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author shirokawa
 *
 */
@Bean(table="news_letter_sign")
public class NewsLetterSignDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4686235225255812059L;

	/**
	 * 
	 */
	private Integer companyCd;

	/**
	 * 
	 */
	private Integer nlsNo;

	/**
	 * 
	 */
	private String nlsName;

	/**
	 * 
	 */
	private String nlsText;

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
	 * 署名内容（画面表示用）
	 */
	private String nlsTextView;
	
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
	 * @return nlsNo
	 */
	@Column("nls_no")
	public Integer getNlsNo() {
		return nlsNo;
	}

	/**
	 * @param nlsNo 設定する nlsNo
	 */
	public void setNlsNo(Integer nlsNo) {
		this.nlsNo = nlsNo;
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
	 * @return nlsName
	 */
	public String getNlsName() {
		return nlsName;
	}

	/**
	 * @param nlsName 設定する nlsName
	 */
	public void setNlsName(String nlsName) {
		this.nlsName = nlsName;
	}

	/**
	 * @return nlsText
	 */
	public String getNlsText() {
		return nlsText;
	}

	/**
	 * @param nlsText 設定する nlsText
	 */
	public void setNlsText(String nlsText) {
		this.nlsText = nlsText;
	}

	/**
	 * @return nlsTextView
	 */
	public String getNlsTextView() {
		return nlsTextView;
	}

	/**
	 * @param nlsTextView 設定する nlsTextView
	 */
	public void setNlsTextView(String nlsTextView) {
		this.nlsTextView = nlsTextView;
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
