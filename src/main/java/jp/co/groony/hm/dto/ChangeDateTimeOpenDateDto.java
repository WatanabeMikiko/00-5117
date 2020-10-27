/**
 * 
 */
package jp.co.groony.hm.dto;

import java.sql.Time;
import java.sql.Timestamp;
import java.sql.Date;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 営業時間[日付指定]DTO
 * @author kakuta
 */
@Bean(table="change_date_time_open_date")
public class ChangeDateTimeOpenDateDto {

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 営業日
	 */
	private Date openDate;
	/**
	 * 営業開始時刻
	 */
	private Time cdtodStartTime;
	/**
	 * 営業終了時刻
	 */
	private Time cdtodEndTime;
	/**
	 * 午前午後切替時刻
	 */
	private Time amPmSwitchingTime;
	/**
	 * 予約可能開始時刻
	 */
	private Time cdtodReservationPossibleStartTime;
	/**
	 * 予約可能終了時刻
	 */
	private Time cdtodReservationPossibleEndTime;
	/**
	 * 営業日切替時刻
	 */
	private Time cdtodSwitchingTime;
	/**
	 * 稼動率
	 */
	private Float operatingRate;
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
	 * @return openDate
	 */
	@Column("open_date")
	public Date getOpenDate() {
		return openDate;
	}

	/**
	 * @param openDate セットする openDate
	 */
	public void setOpenDate(Date openDate) {
		this.openDate = openDate;
	}

	/**
	 * @return cdtodStartTime
	 */
	@Column("cdtod_start_time")
	public Time getCdtodStartTime() {
		return cdtodStartTime;
	}

	/**
	 * @param cdtodStartTime セットする cdtodStartTime
	 */
	public void setCdtodStartTime(Time cdtodStartTime) {
		this.cdtodStartTime = cdtodStartTime;
	}

	/**
	 * @return cdtodEndTime
	 */
	@Column("cdtod_end_time")
	public Time getCdtodEndTime() {
		return cdtodEndTime;
	}

	/**
	 * @param cdtodEndTime セットする cdtodEndTime
	 */
	public void setCdtodEndTime(Time cdtodEndTime) {
		this.cdtodEndTime = cdtodEndTime;
	}

	/**
	 * @return cdtodReservationPossibleStartTime
	 */
	@Column("cdtod_reservation_possible_start_time")
	public Time getCdtodReservationPossibleStartTime() {
		return cdtodReservationPossibleStartTime;
	}

	/**
	 * @param cdtodReservationPossibleStartTime セットする cdtodReservationPossibleStartTime
	 */
	public void setCdtodReservationPossibleStartTime(Time cdtodReservationPossibleStartTime) {
		this.cdtodReservationPossibleStartTime = cdtodReservationPossibleStartTime;
	}

	/**
	 * @return cdtodReservationPossibleEndTime
	 */
	@Column("cdtod_reservation_possible_end_time")
	public Time getCdtodReservationPossibleEndTime() {
		return cdtodReservationPossibleEndTime;
	}

	/**
	 * @param cdtodReservationPossibleEndTime セットする cdtodReservationPossibleEndTime
	 */
	public void setCdtodReservationPossibleEndTime(Time cdtodReservationPossibleEndTime) {
		this.cdtodReservationPossibleEndTime = cdtodReservationPossibleEndTime;
	}

	/**
	 * @return cdtodSwitchingTime
	 */
	@Column("cdtod_switching_time")
	public Time getCdtodSwitchingTime() {
		return cdtodSwitchingTime;
	}

	/**
	 * @param cdtodSwitchingTime セットする cdtodSwitchingTime
	 */
	public void setCdtodSwitchingTime(Time cdtodSwitchingTime) {
		this.cdtodSwitchingTime = cdtodSwitchingTime;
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
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return operatingRate
	 */
	public Float getOperatingRate() {
		return operatingRate;
	}

	/**
	 * @param operatingRate セットする operatingRate
	 */
	public void setOperatingRate(Float operatingRate) {
		this.operatingRate = operatingRate;
	}

	/**
	 * @return amPmSwitchingTime
	 */
	public Time getAmPmSwitchingTime() {
		return amPmSwitchingTime;
	}

	/**
	 * @param amPmSwitchingTime セットする amPmSwitchingTime
	 */
	public void setAmPmSwitchingTime(Time amPmSwitchingTime) {
		this.amPmSwitchingTime = amPmSwitchingTime;
	}

}
