/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * メール宛先(TO)テーブルDTO
 * @author ootsubo
 *
 */
@Bean(table="mail_to")
public class MailToDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3188751070068625650L;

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
	private Integer mtNo;

	/**
	 * 宛先名
	 */
	private String mtName;

	/**
	 * 宛先アドレス
	 */
	private String mtAddress;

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
	 * @return mtNo
	 */
	@Column("mt_no")
	public Integer getMtNo() {
		return mtNo;
	}

	/**
	 * @param mtNo 設定する mtNo
	 */
	public void setMtNo(Integer mtNo) {
		this.mtNo = mtNo;
	}

	/**
	 * @return mtName
	 */
	@Column("mt_name")
	public String getMtName() {
		return mtName;
	}

	/**
	 * @param mtName 設定する mtName
	 */
	public void setMtName(String mtName) {
		this.mtName = mtName;
	}

	/**
	 * @return mtAddress
	 */
	@Column("mt_address")
	public String getMtAddress() {
		return mtAddress;
	}

	/**
	 * @param mtAddress 設定する mtAddress
	 */
	public void setMtAddress(String mtAddress) {
		this.mtAddress = mtAddress;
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
