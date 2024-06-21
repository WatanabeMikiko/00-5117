package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 顧客LiveMembersアプリ登録情報DTO
 * @author shirokawa
 */
@Bean(table="kokyaku_lmapp_registration")
public class KokyakuLmappRegistrationDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8900621020231044472L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;

	/**
	 * アプリパスワード
	 */
	private String appPassword;

	/**
	 * アプリ状態区分（1:利用中、2:制限中、3:要認証）
	 */
	private String appStatusKbn;

	/**
	 * アプリ端末機種情報
	 */
	private String appModelInfo;

	/**
	 * Firebase Cloud Messaging トークン
	 */
	private String fcmToken;

	/**
	 * 登録日
	 */
	private Timestamp signUpDate;

	/**
	 * 最終利用日
	 */
	private Timestamp lastUseDate;

	/**
	 * 削除フラグ
	 */
	private boolean deleteFlag;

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
	 * 予約完了回数
	 */
	private Integer reservationCompletedCount;

	/**
	 * レビュー要求フラグ
	 */
	private boolean reviewRequestFlag;

	//DB外項目
	/**
	 * 店舗名
	 */
	private String ofName;

	/**
	 * アプリ端末機種情報（表示用）
	 */
	private String appModelInfoDisp;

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
	 * @return appPassword
	 */
	@Column("app_password")
	public String getAppPassword() {
		return appPassword;
	}

	/**
	 * @param appPassword セットする appPassword
	 */
	public void setAppPassword(String appPassword) {
		this.appPassword = appPassword;
	}

	/**
	 * @return appStatusKbn
	 */
	@Column("app_status_kbn")
	public String getAppStatusKbn() {
		return appStatusKbn;
	}

	/**
	 * @param appStatusKbn セットする appStatusKbn
	 */
	public void setAppStatusKbn(String appStatusKbn) {
		this.appStatusKbn = appStatusKbn;
	}

	/**
	 * @return appModelInfo
	 */
	@Column("app_model_info")
	public String getAppModelInfo() {
		return appModelInfo;
	}

	/**
	 * @param appModelInfo セットする appModelInfo
	 */
	public void setAppModelInfo(String appModelInfo) {
		this.appModelInfo = appModelInfo;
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
	 * @return signUpDate
	 */
	@Column("sign_up_date")
	public Timestamp getSignUpDate() {
		return signUpDate;
	}

	/**
	 * @param signUpDate セットする signUpDate
	 */
	public void setSignUpDate(Timestamp signUpDate) {
		this.signUpDate = signUpDate;
	}

	/**
	 * @return lastUseDate
	 */
	@Column("last_use_date")
	public Timestamp getLastUseDate() {
		return lastUseDate;
	}

	/**
	 * @param lastUseDate セットする lastUseDate
	 */
	public void setLastUseDate(Timestamp lastUseDate) {
		this.lastUseDate = lastUseDate;
	}

	/**
	 * @return deleteFlag
	 */
	@Column("delete_flag")
	public boolean isDeleteFlag() {
		return deleteFlag;
	}

	/**
	 * @param deleteFlag セットする deleteFlag
	 */
	public void setDeleteFlag(boolean deleteFlag) {
		this.deleteFlag = deleteFlag;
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
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return appModelInfoDisp
	 */
	public String getAppModelInfoDisp() {
		return appModelInfoDisp;
	}

	/**
	 * @param appModelInfoDisp セットする appModelInfoDisp
	 */
	public void setAppModelInfoDisp(String appModelInfoDisp) {
		this.appModelInfoDisp = appModelInfoDisp;
	}

	/**
	 * @return reservationCompletedCount
	 */
	@Column("reservation_completed_count")
	public Integer getReservationCompletedCount() {
		return reservationCompletedCount;
	}

	/**
	 * @param reservationCompletedCount セットする reservationCompletedCount
	 */
	public void setReservationCompletedCount(Integer reservationCompletedCount) {
		this.reservationCompletedCount = reservationCompletedCount;
	}

	/**
	 * @return reviewRequestFlag
	 */
	@Column("review_request_flag")
	public boolean isReviewRequestFlag() {
		return reviewRequestFlag;
	}

	/**
	 * @param reviewRequestFlag セットする reviewRequestFlag
	 */
	public void setReviewRequestFlag(boolean reviewRequestFlag) {
		this.reviewRequestFlag = reviewRequestFlag;
	}

}
