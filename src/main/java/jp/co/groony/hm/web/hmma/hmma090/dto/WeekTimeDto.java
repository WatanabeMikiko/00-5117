package jp.co.groony.hm.web.hmma.hmma090.dto;

import java.io.Serializable;
import java.sql.Time;

/**
 * 新規予約フォーム 曜日ごと受付時間
 *
 * @author h.ikemoto
 *
 */
public class WeekTimeDto implements Serializable {


	/**
	 *
	 */
	private static final long serialVersionUID = -4983296280993094889L;

	/**
	 * 月曜 受付開始時間
	 */
	private Time monStartTime;
	/**
	 * 月曜 受付終了時間
	 */
	private Time monEndTime;

	/**
	 * 火曜 受付開始時間
	 */
	private Time tueStartTime;
	/**
	 * 火曜 受付終了時間
	 */
	private Time tueEndTime;

	/**
	 * 水曜 受付開始時間
	 */
	private Time wedStartTime;
	/**
	 * 水曜 受付終了時間
	 */
	private Time wedEndTime;

	/**
	 * 木曜 受付開始時間
	 */
	private Time thursStartTime;
	/**
	 * 木曜 受付終了時間
	 */
	private Time thursEndTime;

	/**
	 * 金曜 受付開始時間
	 */
	private Time friStartTime;
	/**
	 * 金曜 受付終了時間
	 */
	private Time friEndTime;

	/**
	 * 土曜 受付開始時間
	 */
	private Time satStartTime;
	/**
	 * 土曜 受付終了時間
	 */
	private Time satEndTime;

	/**
	 * 日曜 受付開始時間
	 */
	private Time sunStartTime;
	/**
	 * 日曜 受付終了時間
	 */
	private Time sunEndTime;

	public Time getMonStartTime() {
		return monStartTime;
	}
	public void setMonStartTime(Time monStartTime) {
		this.monStartTime = monStartTime;
	}
	public Time getMonEndTime() {
		return monEndTime;
	}
	public void setMonEndTime(Time monEndTime) {
		this.monEndTime = monEndTime;
	}
	public Time getTueStartTime() {
		return tueStartTime;
	}
	public void setTueStartTime(Time tueStartTime) {
		this.tueStartTime = tueStartTime;
	}
	public Time getTueEndTime() {
		return tueEndTime;
	}
	public void setTueEndTime(Time tueEndTime) {
		this.tueEndTime = tueEndTime;
	}
	public Time getWedStartTime() {
		return wedStartTime;
	}
	public void setWedStartTime(Time wedStartTime) {
		this.wedStartTime = wedStartTime;
	}
	public Time getWedEndTime() {
		return wedEndTime;
	}
	public void setWedEndTime(Time wedEndTime) {
		this.wedEndTime = wedEndTime;
	}
	public Time getThursStartTime() {
		return thursStartTime;
	}
	public void setThursStartTime(Time thursStartTime) {
		this.thursStartTime = thursStartTime;
	}
	public Time getThursEndTime() {
		return thursEndTime;
	}
	public void setThursEndTime(Time thursEndTime) {
		this.thursEndTime = thursEndTime;
	}
	public Time getFriStartTime() {
		return friStartTime;
	}
	public void setFriStartTime(Time friStartTime) {
		this.friStartTime = friStartTime;
	}
	public Time getFriEndTime() {
		return friEndTime;
	}
	public void setFriEndTime(Time friEndTime) {
		this.friEndTime = friEndTime;
	}
	public Time getSatStartTime() {
		return satStartTime;
	}
	public void setSatStartTime(Time satStartTime) {
		this.satStartTime = satStartTime;
	}
	public Time getSatEndTime() {
		return satEndTime;
	}
	public void setSatEndTime(Time satEndTime) {
		this.satEndTime = satEndTime;
	}
	public Time getSunStartTime() {
		return sunStartTime;
	}
	public void setSunStartTime(Time sunStartTime) {
		this.sunStartTime = sunStartTime;
	}
	public Time getSunEndTime() {
		return sunEndTime;
	}
	public void setSunEndTime(Time sunEndTime) {
		this.sunEndTime = sunEndTime;
	}



}
