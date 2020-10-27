package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 顧客LiveMembersアプリプッシュ通知処理結果DTO
 * @author shirokawa
 */
@Bean(table="kokyaku_lmapp_push_results")
public class KokyakuLmappPushResultsDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5939388732200607764L;

	/**
	 * 顧客LiveMembersアプリプッシュ通知処理結果NO
	 */
	private Long kokyakuLmappPushResultsNo;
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
	 * プッシュ通知を開くパラメータ
	 */
	private String pushOpenParam;
	/**
	 * push通知結果
	 */
	private String pushResults;
	/**
	 * push通知日時
	 */
	private Timestamp pushDate;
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
	 * @return kokyakuLmappPushResultsNo
	 */
	@Column("kokyaku_lmapp_push_results_no")
	public Long getKokyakuLmappPushResultsNo() {
		return kokyakuLmappPushResultsNo;
	}

	/**
	 * @param kokyakuLmappPushResultsNo セットする kokyakuLmappPushResultsNo
	 */
	public void setKokyakuLmappPushResultsNo(Long kokyakuLmappPushResultsNo) {
		this.kokyakuLmappPushResultsNo = kokyakuLmappPushResultsNo;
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
	 * @return pushOpenParam
	 */
	@Column("push_open_param")
	public String getPushOpenParam() {
		return pushOpenParam;
	}

	/**
	 * @param pushOpenParam セットする pushOpenParam
	 */
	public void setPushOpenParam(String pushOpenParam) {
		this.pushOpenParam = pushOpenParam;
	}

	/**
	 * @return pushResults
	 */
	@Column("push_results")
	public String getPushResults() {
		return pushResults;
	}

	/**
	 * @param pushResults セットする pushResults
	 */
	public void setPushResults(String pushResults) {
		this.pushResults = pushResults;
	}

	/**
	 * @return pushDate
	 */
	@Column("push_date")
	public Timestamp getPushDate() {
		return pushDate;
	}

	/**
	 * @param pushDate セットする pushDate
	 */
	public void setPushDate(Timestamp pushDate) {
		this.pushDate = pushDate;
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
