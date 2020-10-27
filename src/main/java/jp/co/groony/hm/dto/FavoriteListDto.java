package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="favorite_list")
public class FavoriteListDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6167236628803261350L;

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
	 * お気に入りユーザID
	 */
	private String favoriteId;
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
	 * @return favoriteId
	 */
	@Column("favorite_id")
	public String getFavoriteId() {
		return favoriteId;
	}

	/**
	 * @param favoriteId セットする favoriteId
	 */
	public void setFavoriteId(String favoriteId) {
		this.favoriteId = favoriteId;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUserセットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDateセットする regDate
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
	 * @param updUserセットする updUser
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
	 * @param timestampセットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
