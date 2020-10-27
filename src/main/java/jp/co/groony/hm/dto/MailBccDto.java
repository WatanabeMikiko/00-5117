/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * メール宛先(BCC)テーブルDTO
 * @author ootsubo
 *
 */
@Bean(table="mail_bcc")
public class MailBccDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -9192480046935700018L;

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
	private Integer mbNo;

	/**
	 * 宛先名
	 */
	private String mbName;

	/**
	 * 宛先アドレス
	 */
	private String mbAddress;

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
	 * @return mbNo
	 */
	@Column("mb_no")
	public Integer getMbNo() {
		return mbNo;
	}

	/**
	 * @param mbNo 設定する mbNo
	 */
	public void setMbNo(Integer mbNo) {
		this.mbNo = mbNo;
	}

	/**
	 * @return mbName
	 */
	@Column("mb_name")
	public String getMbName() {
		return mbName;
	}

	/**
	 * @param mbName 設定する mbName
	 */
	public void setMbName(String mbName) {
		this.mbName = mbName;
	}

	/**
	 * @return mbAddress
	 */
	@Column("mb_address")
	public String getMbAddress() {
		return mbAddress;
	}

	/**
	 * @param mbAddress 設定する mbAddress
	 */
	public void setMbAddress(String mbAddress) {
		this.mbAddress = mbAddress;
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
