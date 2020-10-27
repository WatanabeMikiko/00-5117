package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;
/**
 * 拡張プロフィールテーブルDTO
 * @author sekihara
 *
 */
@Bean(table="extended_profile")
public class ExtendedProfileDto implements Serializable{

	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -325254552804930163L;
	
	/*----------------------------------------------*/
	/* DB項目										*/
	/*----------------------------------------------*/

	/**
	 * 会社コード
	 */
	private Integer companyCd;	
	/**
	 * ユーザID
	 */
	private String haUserId;
	/**
	 * 拡張ID
	 */
	private String extendedId;
	/**
	 * 拡張内容
	 */
	private String extendedValue;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日時
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日時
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
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId セットする haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return extendedId
	 */
	@Column("extended_id")
	public String getExtendedId() {
		return extendedId;
	}

	/**
	 * @param extendedId セットする extendedId
	 */
	public void setExtendedId(String extendedId) {
		this.extendedId = extendedId;
	}

	/**
	 * @return extendedValue
	 */
	@Column("extended_value")
	public String getExtendedValue() {
		return extendedValue;
	}

	/**
	 * @param extendedValue セットする extendedValue
	 */
	public void setExtendedValue(String extendedValue) {
		this.extendedValue = extendedValue;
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
