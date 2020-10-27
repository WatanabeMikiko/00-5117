package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 顧客LiveMembersアプリ追加項目Dto
 * @author shirokawa
 */
@Bean(table="kokyaku_lmapp")
public class KokyakuLmappDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5415448100027203244L;

	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * Firebase Cloud Messaging トークン
	 */
	private String fcmToken;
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
	 * マルチログイン移行フラグ
	 */
	private boolean multiLoginMigrationFlag;

	/**
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd セットする kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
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
	 * @return fcmToken
	 */
	@Column("fcm_token")
	public String getFcmToken() {
		return fcmToken;
	}

	/**
	 * @param fcmToken セットする fcmToken
	 */
	public void setFcmToken(String fcmToken) {
		this.fcmToken = fcmToken;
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

	/**
	 * @return multiLoginMigrationFlag
	 */
	@Column("multi_login_migration_flag")
	public boolean isMultiLoginMigrationFlag() {
		return multiLoginMigrationFlag;
	}

	/**
	 * @param multiLoginMigrationFlag セットする multiLoginMigrationFlag
	 */
	public void setMultiLoginMigrationFlag(boolean multiLoginMigrationFlag) {
		this.multiLoginMigrationFlag = multiLoginMigrationFlag;
	}

}
