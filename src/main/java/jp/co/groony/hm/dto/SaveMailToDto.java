/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 未送信メール宛先(TO)テーブルDTO
 * @author ootsubo
 *
 */
@Bean(table="save_mail_to")
public class SaveMailToDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8790424135927948310L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * アプリ番号
	 */
	private Integer mpaNo;

	/**
	 * 未送信メール番号
	 */
	private Integer ssmNo;

	/**
	 * 未送信メール宛先番号
	 */
	private Integer smtNo;

	/**
	 * 宛先名
	 */
	private String smtName;

	/**
	 * 宛先アドレス
	 */
	private String smtAddress;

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
	 * @return mpaNo
	 */
	@Column("mpa_no")
	public Integer getMpaNo() {
		return mpaNo;
	}

	/**
	 * @param mpaNo 設定する mpaNo
	 */
	public void setMpaNo(Integer mpaNo) {
		this.mpaNo = mpaNo;
	}

	/**
	 * @return ssmNo
	 */
	@Column("ssm_no")
	public Integer getSsmNo() {
		return ssmNo;
	}

	/**
	 * @param ssmNo 設定する ssmNo
	 */
	public void setSsmNo(Integer ssmNo) {
		this.ssmNo = ssmNo;
	}

	/**
	 * @return smtNo
	 */
	@Column("smt_no")
	public Integer getSmtNo() {
		return smtNo;
	}

	/**
	 * @param smtNo 設定する smtNo
	 */
	public void setSmtNo(Integer smtNo) {
		this.smtNo = smtNo;
	}

	/**
	 * @return smtName
	 */
	@Column("smt_name")
	public String getSmtName() {
		return smtName;
	}

	/**
	 * @param smtName 設定する smtName
	 */
	public void setSmtName(String smtName) {
		this.smtName = smtName;
	}

	/**
	 * @return smtAddress
	 */
	@Column("smt_address")
	public String getSmtAddress() {
		return smtAddress;
	}

	/**
	 * @param smtAddress 設定する smtAddress
	 */
	public void setSmtAddress(String smtAddress) {
		this.smtAddress = smtAddress;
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

}
