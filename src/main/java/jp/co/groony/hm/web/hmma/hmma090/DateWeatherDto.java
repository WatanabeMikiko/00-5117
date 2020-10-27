/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.Serializable;

import org.seasar.teeda.extension.annotation.scope.PageScope;



/**
 * @author shimajiri
 *
 */
public class DateWeatherDto implements Serializable {
	
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4391310613421350129L;

	private String monday;
	
	private String mondayWeather;
	
	private String tuesday;
	
	private String tuesdayWeather;
	
	private String wednesday;
	
	private String wednesdayWeather;
	
	private String thursday;
	
	private String thursdayWeather;
	
	private String friday;
	
	private String fridayWeather;
	
	private String saturday;
	
	private String saturdayWeather;
	
	private String sunday;
	
	private String sundayWeather;


	/**
	 * 月曜天気表示フラグ
	 */
	@PageScope
	private boolean monImgFlg;

	/**
	 * 火曜天気表示フラグ
	 */
	@PageScope
	private boolean tueImgFlg;

	/**
	 * 水曜天気表示フラグ
	 */
	@PageScope
	private boolean wedImgFlg;

	/**
	 * 木曜天気表示フラグ
	 */
	@PageScope
	private boolean thuImgFlg;

	/**
	 * 金曜天気表示フラグ
	 */
	@PageScope
	private boolean friImgFlg;

	/**
	 * 土曜天気表示フラグ
	 */
	@PageScope
	private boolean satImgFlg;

	/**
	 * 日曜天気表示フラグ
	 */
	@PageScope
	private boolean sunImgFlg;

	/**
	 * @return friday
	 */
	public String getFriday() {
		return friday;
	}

	/**
	 * @param friday 設定する friday
	 */
	public void setFriday(String friday) {
		this.friday = friday;
	}

	/**
	 * @return fridayWeather
	 */
	public String getFridayWeather() {
		return fridayWeather;
	}

	/**
	 * @param fridayWeather 設定する fridayWeather
	 */
	public void setFridayWeather(String fridayWeather) {
		this.fridayWeather = fridayWeather;
	}

	/**
	 * @return monday
	 */
	public String getMonday() {
		return monday;
	}

	/**
	 * @param monday 設定する monday
	 */
	public void setMonday(String monday) {
		this.monday = monday;
	}

	/**
	 * @return monthWeather
	 */
	public String getMondayWeather() {
		return mondayWeather;
	}

	/**
	 * @param monthWeather 設定する monthWeather
	 */
	public void setMondayWeather(String monthWeather) {
		this.mondayWeather = monthWeather;
	}

	/**
	 * @return saturday
	 */
	public String getSaturday() {
		return saturday;
	}

	/**
	 * @param saturday 設定する saturday
	 */
	public void setSaturday(String saturday) {
		this.saturday = saturday;
	}

	/**
	 * @return saturdayWeather
	 */
	public String getSaturdayWeather() {
		return saturdayWeather;
	}

	/**
	 * @param saturdayWeather 設定する saturdayWeather
	 */
	public void setSaturdayWeather(String saturdayWeather) {
		this.saturdayWeather = saturdayWeather;
	}

	/**
	 * @return sunday
	 */
	public String getSunday() {
		return sunday;
	}

	/**
	 * @param sunday 設定する sunday
	 */
	public void setSunday(String sunday) {
		this.sunday = sunday;
	}

	/**
	 * @return sundayWeather
	 */
	public String getSundayWeather() {
		return sundayWeather;
	}

	/**
	 * @param sundayWeather 設定する sundayWeather
	 */
	public void setSundayWeather(String sundayWeather) {
		this.sundayWeather = sundayWeather;
	}

	/**
	 * @return thursday
	 */
	public String getThursday() {
		return thursday;
	}

	/**
	 * @param thursday 設定する thursday
	 */
	public void setThursday(String thursday) {
		this.thursday = thursday;
	}

	/**
	 * @return thursdayWeather
	 */
	public String getThursdayWeather() {
		return thursdayWeather;
	}

	/**
	 * @param thursdayWeather 設定する thursdayWeather
	 */
	public void setThursdayWeather(String thursdayWeather) {
		this.thursdayWeather = thursdayWeather;
	}

	/**
	 * @return tuesday
	 */
	public String getTuesday() {
		return tuesday;
	}

	/**
	 * @param tuesday 設定する tuesday
	 */
	public void setTuesday(String tuesday) {
		this.tuesday = tuesday;
	}

	/**
	 * @return tuesdayWeather
	 */
	public String getTuesdayWeather() {
		return tuesdayWeather;
	}

	/**
	 * @param tuesdayWeather 設定する tuesdayWeather
	 */
	public void setTuesdayWeather(String tuesdayWeather) {
		this.tuesdayWeather = tuesdayWeather;
	}

	/**
	 * @return wednesday
	 */
	public String getWednesday() {
		return wednesday;
	}

	/**
	 * @param wednesday 設定する wednesday
	 */
	public void setWednesday(String wednesday) {
		this.wednesday = wednesday;
	}

	/**
	 * @return wednesdayWeather
	 */
	public String getWednesdayWeather() {
		return wednesdayWeather;
	}

	/**
	 * @param wednesdayWeather 設定する wednesdayWeather
	 */
	public void setWednesdayWeather(String wednesdayWeather) {
		this.wednesdayWeather = wednesdayWeather;
	}

	/**
	 * @author shimajiri;2010/07/27
	 * @return friImgFlg
	 */
	public boolean isFriImgFlg() {
		return friImgFlg;
	}

	/**
	 * @author shimajiri;2010/07/27
	 * @param friImgFlg 設定する friImgFlg
	 */
	public void setFriImgFlg(boolean friImgFlg) {
		this.friImgFlg = friImgFlg;
	}

	/**
	 * @author shimajiri;2010/07/27
	 * @return monImgFlg
	 */
	public boolean isMonImgFlg() {
		return monImgFlg;
	}

	/**
	 * @author shimajiri;2010/07/27
	 * @param monImgFlg 設定する monImgFlg
	 */
	public void setMonImgFlg(boolean monImgFlg) {
		this.monImgFlg = monImgFlg;
	}

	/**
	 * @author shimajiri;2010/07/27
	 * @return satImgFlg
	 */
	public boolean isSatImgFlg() {
		return satImgFlg;
	}

	/**
	 * @author shimajiri;2010/07/27
	 * @param satImgFlg 設定する satImgFlg
	 */
	public void setSatImgFlg(boolean satImgFlg) {
		this.satImgFlg = satImgFlg;
	}

	/**
	 * @author shimajiri;2010/07/27
	 * @return sunImgFlg
	 */
	public boolean isSunImgFlg() {
		return sunImgFlg;
	}

	/**
	 * @author shimajiri;2010/07/27
	 * @param sunImgFlg 設定する sunImgFlg
	 */
	public void setSunImgFlg(boolean sunImgFlg) {
		this.sunImgFlg = sunImgFlg;
	}

	/**
	 * @author shimajiri;2010/07/27
	 * @return thuImgFlg
	 */
	public boolean isThuImgFlg() {
		return thuImgFlg;
	}

	/**
	 * @author shimajiri;2010/07/27
	 * @param thuImgFlg 設定する thuImgFlg
	 */
	public void setThuImgFlg(boolean thuImgFlg) {
		this.thuImgFlg = thuImgFlg;
	}

	/**
	 * @author shimajiri;2010/07/27
	 * @return tueImgFlg
	 */
	public boolean isTueImgFlg() {
		return tueImgFlg;
	}

	/**
	 * @author shimajiri;2010/07/27
	 * @param tueImgFlg 設定する tueImgFlg
	 */
	public void setTueImgFlg(boolean tueImgFlg) {
		this.tueImgFlg = tueImgFlg;
	}

	/**
	 * @author shimajiri;2010/07/27
	 * @return wedImgFlg
	 */
	public boolean isWedImgFlg() {
		return wedImgFlg;
	}

	/**
	 * @author shimajiri;2010/07/27
	 * @param wedImgFlg 設定する wedImgFlg
	 */
	public void setWedImgFlg(boolean wedImgFlg) {
		this.wedImgFlg = wedImgFlg;
	}
	

}
