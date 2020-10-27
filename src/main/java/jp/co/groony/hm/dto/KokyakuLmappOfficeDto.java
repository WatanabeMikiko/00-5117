package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 顧客LiveMembersアプリ登録店舗Dto
 * @author shirokawa
 */
@Bean(table="kokyaku_lmapp_office")
public class KokyakuLmappOfficeDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5733217008975189460L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 表示順序
	 */
	private Integer dispOrder;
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
	 * バナー更新のpush通知結果（最後の通知結果を上書き）
	 */
	private String banerPushLastResults;

	/**
	 * バナー更新のpush通知日時（最後の通知日時を上書き）
	 */
	private Timestamp banerPushLastDate;

//DB以外
	/**
	 * Firebase Cloud Messaging トークン
	 */
	private String fcmToken;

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
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return dispOrder
	 */
	@Column("disp_order")
	public Integer getDispOrder() {
		return dispOrder;
	}

	/**
	 * @param dispOrder セットする dispOrder
	 */
	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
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
	 * @return banerPushLastResults
	 */
	public String getBanerPushLastResults() {
		return banerPushLastResults;
	}

	/**
	 * @param banerPushLastResults セットする banerPushLastResults
	 */
	public void setBanerPushLastResults(String banerPushLastResults) {
		this.banerPushLastResults = banerPushLastResults;
	}

	/**
	 * @return banerPushLastDate
	 */
	public Timestamp getBanerPushLastDate() {
		return banerPushLastDate;
	}

	/**
	 * @param banerPushLastDate セットする banerPushLastDate
	 */
	public void setBanerPushLastDate(Timestamp banerPushLastDate) {
		this.banerPushLastDate = banerPushLastDate;
	}

	/**
	 * @return fcmToken
	 */
	public String getFcmToken() {
		return fcmToken;
	}

	/**
	 * @param fcmToken セットする fcmToken
	 */
	public void setFcmToken(String fcmToken) {
		this.fcmToken = fcmToken;
	}

}
