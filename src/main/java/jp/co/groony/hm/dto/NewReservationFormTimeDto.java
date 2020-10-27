/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Time;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 新規予約フォーム 予約受付時間
 *
 * @author h.ikemoto
 *
 */
@Bean(table="new_reservation_form_time")
public class NewReservationFormTimeDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -1289487475271336340L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer formNo;
	/**
	 *
	 */
	private Integer officeCd;
	/**
	 *
	 */
	private Time startTime;
	/**
	 *
	 */
	private Time endTime;
	/**
	 *
	 */
	private boolean sunFlg;
	/**
	 *
	 */
	private boolean monFlg;
	/**
	 *
	 */
	private boolean tueFlg;
	/**
	 *
	 */
	private boolean wedFlg;
	/**
	 *
	 */
	private boolean thursFlg;
	/**
	 *
	 */
	private boolean friFlg;
	/**
	 *
	 */
	private boolean satFlg;
	/**
	 *
	 */
	private String regUser;
	/**
	 *
	 */
	private Timestamp regDate;
	/**
	 *
	 */
	private String updUser;
	/**
	 *
	 */
	private Timestamp timestamp;

	/**
	 *
	 */
	private Integer formTimeCd;

	//以下DB以外

	/**
	 * 開始時刻(時)
	 */
	private String startHour;
	/**
	 * 開始時刻(分)（5分単位）
	 */
	private String startMinute;
	/**
	 * 終了時刻(時)
	 */
	private String endHour;
	/**
	 * 終了時刻(分)（5分単位）
	 */
	private String endMinute;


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
	 * @return formNo
	 */
	@Column("form_no")
	public Integer getFormNo() {
		return formNo;
	}

	/**
	 * @param formNo セットする formNo
	 */
	public void setFormNo(Integer formNo) {
		this.formNo = formNo;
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
	 * @return startTime
	 */
	@Column("start_time")
	public Time getStartTime() {
		return startTime;
	}

	/**
	 * @param startTime セットする startTime
	 */
	public void setStartTime(Time startTime) {
		this.startTime = startTime;
	}

	/**
	 * @return endTime
	 */
	@Column("end_time")
	public Time getEndTime() {
		return endTime;
	}

	/**
	 * @param endTime セットする endTime
	 */
	public void setEndTime(Time endTime) {
		this.endTime = endTime;
	}

	/**
	 * @return sunFlg
	 */
	@Column("sun_flg")
	public boolean isSunFlg() {
		return sunFlg;
	}

	/**
	 * @param sunFlg セットする sunFlg
	 */
	public void setSunFlg(boolean sunFlg) {
		this.sunFlg = sunFlg;
	}

	/**
	 * @return monFlg
	 */
	@Column("mon_flg")
	public boolean isMonFlg() {
		return monFlg;
	}

	/**
	 * @param monFlg セットする monFlg
	 */
	public void setMonFlg(boolean monFlg) {
		this.monFlg = monFlg;
	}

	/**
	 * @return tueFlg
	 */
	@Column("tue_flg")
	public boolean isTueFlg() {
		return tueFlg;
	}

	/**
	 * @param tueFlg セットする tueFlg
	 */
	public void setTueFlg(boolean tueFlg) {
		this.tueFlg = tueFlg;
	}

	/**
	 * @return wedFlg
	 */
	@Column("wed_flg")
	public boolean isWedFlg() {
		return wedFlg;
	}

	/**
	 * @param wedFlg セットする wedFlg
	 */
	public void setWedFlg(boolean wedFlg) {
		this.wedFlg = wedFlg;
	}

	/**
	 * @return thursFlg
	 */
	@Column("thurs_flg")
	public boolean isThursFlg() {
		return thursFlg;
	}

	/**
	 * @param thursFlg セットする thursFlg
	 */
	public void setThursFlg(boolean thursFlg) {
		this.thursFlg = thursFlg;
	}

	/**
	 * @return friFlg
	 */
	@Column("fri_flg")
	public boolean isFriFlg() {
		return friFlg;
	}

	/**
	 * @param friFlg セットする friFlg
	 */
	public void setFriFlg(boolean friFlg) {
		this.friFlg = friFlg;
	}

	/**
	 * @return satFlg
	 */
	@Column("sat_flg")
	public boolean isSatFlg() {
		return satFlg;
	}

	/**
	 * @param satFlg セットする satFlg
	 */
	public void setSatFlg(boolean satFlg) {
		this.satFlg = satFlg;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	public String getStartHour() {
		return startHour;
	}

	public void setStartHour(String startHour) {
		this.startHour = startHour;
	}

	public String getStartMinute() {
		return startMinute;
	}

	public void setStartMinute(String startMinute) {
		this.startMinute = startMinute;
	}

	public String getEndHour() {
		return endHour;
	}

	public void setEndHour(String endHour) {
		this.endHour = endHour;
	}

	public String getEndMinute() {
		return endMinute;
	}

	public void setEndMinute(String endMinute) {
		this.endMinute = endMinute;
	}

	public Integer getFormTimeCd() {
		return formTimeCd;
	}

	public void setFormTimeCd(Integer formTimeCd) {
		this.formTimeCd = formTimeCd;
	}


}
