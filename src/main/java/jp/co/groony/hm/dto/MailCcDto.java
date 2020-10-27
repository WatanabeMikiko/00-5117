/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * メール宛先(CC)テーブルDTO
 * @author ootsubo
 *
 */
@Bean(table="mail_cc")
public class MailCcDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5851959874974592482L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 送信メール番号
	 */
	private Integer smdNo;

	/**
	 * 宛先情報番号
	 */
	private Integer mcNo;

	/**
	 * 宛先名
	 */
	private String mcName;

	/**
	 * 宛先アドレス
	 */
	private String mcAddress;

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
	 * @return smdNo
	 */
	@Column("smd_no")
	public Integer getSmdNo() {
		return smdNo;
	}

	/**
	 * @param smdNo 設定する smdNo
	 */
	public void setSmdNo(Integer smdNo) {
		this.smdNo = smdNo;
	}

	/**
	 * @return mcNo
	 */
	@Column("mc_no")
	public Integer getMcNo() {
		return mcNo;
	}

	/**
	 * @param mcNo 設定する mcNo
	 */
	public void setMcNo(Integer mcNo) {
		this.mcNo = mcNo;
	}

	/**
	 * @return mcName
	 */
	@Column("mc_name")
	public String getMcName() {
		return mcName;
	}

	/**
	 * @param mcName 設定する mcName
	 */
	public void setMcName(String mcName) {
		this.mcName = mcName;
	}

	/**
	 * @return mcAddress
	 */
	@Column("mc_address")
	public String getMcAddress() {
		return mcAddress;
	}

	/**
	 * @param mcAddress 設定する mcAddress
	 */
	public void setMcAddress(String mcAddress) {
		this.mcAddress = mcAddress;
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
