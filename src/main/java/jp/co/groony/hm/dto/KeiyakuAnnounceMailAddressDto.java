/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 契約情報通知メール送信先TBL DTO
 * @author ootsubo
 *
 */
@Bean(table="keiyaku_announce_mail_address")
public class KeiyakuAnnounceMailAddressDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 7492289102434415524L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	
	/**
	 * 送信先メールアドレス
	 */
	private String kamaMailAddress;
	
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
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return kamaMailAddress
	 */
	@Column("kama_mail_address")
	public String getKamaMailAddress() {
		return kamaMailAddress;
	}

	/**
	 * @param kamaMailAddress セットする kamaMailAddress
	 */
	public void setKamaMailAddress(String kamaMailAddress) {
		this.kamaMailAddress = kamaMailAddress;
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
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
