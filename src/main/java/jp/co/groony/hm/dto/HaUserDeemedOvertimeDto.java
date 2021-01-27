package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;



@Bean(table="ha_user_deemed_overtime")
public class HaUserDeemedOvertimeDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -8556416553033369507L;


	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * ユーザID
	 */
	private String haUserId;

	/**
	 *yearOfApplication
	 */
	private Integer yearOfApplication;

	/**
	 *monthOfApplication
	 */
	private Integer monthOfApplication;

	/**
	 *deemedOvertimeHours
	 */
	private Integer deemedOvertimeHours;

	/**
	 *deemedOvertimeMinutes
	 */
	private Integer deemedOvertimeMinutes;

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
	 *  更新日付
	 */
	private Timestamp timestamp;

	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 *
	 * @param companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

    /**
     *
     * @return haUserId
     */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 *
	 * @param haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 *
	 * @return yearOfApplication
	 */
	@Column("year_of_application")
	public Integer getYearOfApplication() {
		return yearOfApplication;
	}

	/**
	 *
	 * @param yearOfApplication
	 */
	public void setYearOfApplication(Integer yearOfApplication) {
		this.yearOfApplication = yearOfApplication;
	}

	/**
	 *
	 * @return monthOfApplication
	 */
	@Column("month_of_application")
	public Integer getMonthOfApplication() {
		return monthOfApplication;
	}

	/**
	 *
	 * @param monthOfApplication
	 */
	public void setMonthOfApplication(Integer monthOfApplication) {
		this.monthOfApplication = monthOfApplication;
	}

	/**
	 *
	 * @return deemedOvertimeHours
	 */
	@Column("deemed_overtime_hours")
	public Integer getDeemedOvertimeHours() {
		return deemedOvertimeHours;
	}

	/**
	 *
	 * @param deemedOvertimeHours
	 */
	public void setDeemedOvertimeHours(Integer deemedOvertimeHours) {
		this.deemedOvertimeHours = deemedOvertimeHours;
	}

	/**
	 *
	 * @return deemedOvertimeMinutes
	 */
	@Column("deemed_overtime_minutes")
	public Integer getDeemedOvertimeMinutes() {
		return deemedOvertimeMinutes;
	}

	/**
	 *
	 * @param deemedOvertimeMinutes
	 */
	public void setDeemedOvertimeMinutes(Integer deemedOvertimeMinutes) {
		this.deemedOvertimeMinutes = deemedOvertimeMinutes;
	}

	/**
	 *
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 *
	 * @param regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 *
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 *
	 * @param regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 *
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 *
	 * @param updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 *
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 *
	 * @param timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}






}
