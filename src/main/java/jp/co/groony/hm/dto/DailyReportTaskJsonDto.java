/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.util.GrDate;

/**
 * 日報（報告タスク単位情報） JSON形式データ DTO
 * @author ootsubo
 *
 */
public class DailyReportTaskJsonDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -8335510472063770299L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * ユーザID
	 */
	private String haUserId;

	/**
	 * 日報コード
	 */
	private BigDecimal reportCd;

	/**
	 * 日報タスクコード
	 */
	private BigDecimal reportTaskCd;

	/**
	 * 時間(hour)
	 */
	private String drtTaskTimeStrHour;

	/**
	 * 時間(minute)
	 */
	private String drtTaskTimeStrMinute;

	/**
	 * 行動区分
	 */
	private String drtActionKbn;

	/**
	 * 会う人入力区分
	 */
	private String drtMeetingPersonKbn;

	/**
	 * 会う人顧客コード
	 */
	private Integer drtMeetingKokyakuCd;

	/**
	 * 会う人フリーワード
	 */
	private String drtMeetingPerson;

	/**
	 * 作業内容
	 */
	private String drtText;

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

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/
	/**
	 * 行動区分名称
	 */
	private String drtActionKbnStr;

	/**
	 * 会う人顧客名称
	 */
	private String drtMeetingKokyakuStr;

	/**
	 * 更新日付(文字列)
	 */
	private String timestampStr;

	/**
	 * 時間（hour）リスト
	 */
	private List<FormListDto> drtTaskTimeHourInputList;

	/**
	 * 時間（minute）リスト
	 */
	private List<FormListDto> drtTaskTimeMinuteInputList;

	/**
	 * 日報情報 更新日付
	 */
	private Timestamp timestampDr;

	/**
	 * 日報情報 更新日付(文字列)
	 */
	private String timestampDrStr;

	/**
	 * @return companyCd
	 */
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return haUserId
	 */
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId 設定する haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return reportCd
	 */
	public BigDecimal getReportCd() {
		return reportCd;
	}

	/**
	 * @param reportCd 設定する reportCd
	 */
	public void setReportCd(BigDecimal reportCd) {
		this.reportCd = reportCd;
	}

	/**
	 * @return reportTaskCd
	 */
	public BigDecimal getReportTaskCd() {
		return reportTaskCd;
	}

	/**
	 * @param reportTaskCd 設定する reportTaskCd
	 */
	public void setReportTaskCd(BigDecimal reportTaskCd) {
		this.reportTaskCd = reportTaskCd;
	}

	/**
	 * @return drtTaskTimeStrHour
	 */
	public String getDrtTaskTimeStrHour() {
		return drtTaskTimeStrHour;
	}

	/**
	 * @param drtTaskTimeStrHour 設定する drtTaskTimeStrHour
	 */
	public void setDrtTaskTimeStrHour(String drtTaskTimeStrHour) {
		this.drtTaskTimeStrHour = drtTaskTimeStrHour;
	}

	/**
	 * @return drtTaskTimeStrMinute
	 */
	public String getDrtTaskTimeStrMinute() {
		return drtTaskTimeStrMinute;
	}

	/**
	 * @param drtTaskTimeStrMinute 設定する drtTaskTimeStrMinute
	 */
	public void setDrtTaskTimeStrMinute(String drtTaskTimeStrMinute) {
		this.drtTaskTimeStrMinute = drtTaskTimeStrMinute;
	}

	/**
	 * @return drtActionKbn
	 */
	public String getDrtActionKbn() {
		return drtActionKbn;
	}

	/**
	 * @param drtActionKbn 設定する drtActionKbn
	 */
	public void setDrtActionKbn(String drtActionKbn) {
		this.drtActionKbn = drtActionKbn;
	}

	/**
	 * @return drtMeetingPersonKbn
	 */
	public String getDrtMeetingPersonKbn() {
		return drtMeetingPersonKbn;
	}

	/**
	 * @param drtMeetingPersonKbn 設定する drtMeetingPersonKbn
	 */
	public void setDrtMeetingPersonKbn(String drtMeetingPersonKbn) {
		this.drtMeetingPersonKbn = drtMeetingPersonKbn;
	}

	/**
	 * @return drtMeetingKokyakuCd
	 */
	public Integer getDrtMeetingKokyakuCd() {
		return drtMeetingKokyakuCd;
	}

	/**
	 * @param drtMeetingKokyakuCd 設定する drtMeetingKokyakuCd
	 */
	public void setDrtMeetingKokyakuCd(Integer drtMeetingKokyakuCd) {
		this.drtMeetingKokyakuCd = drtMeetingKokyakuCd;
	}

	/**
	 * @return drtMeetingPerson
	 */
	public String getDrtMeetingPerson() {
		return drtMeetingPerson;
	}

	/**
	 * @param drtMeetingPerson 設定する drtMeetingPerson
	 */
	public void setDrtMeetingPerson(String drtMeetingPerson) {
		this.drtMeetingPerson = drtMeetingPerson;
	}

	/**
	 * @return drtText
	 */
	public String getDrtText() {
		return drtText;
	}

	/**
	 * @param drtText 設定する drtText
	 */
	public void setDrtText(String drtText) {
		this.drtText = drtText;
	}

	/**
	 * @return regUser
	 */
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate 設定する regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser 設定する updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return timestamp
	 */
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
	 * @return timestampStr
	 */
	public String getTimestampStr() {
		timestampStr = GrDate.timestampToStr( timestamp, "yyyy/MM/dd HH:mm:ss.SSS" );
		return timestampStr;
	}

	/**
	 * @param timestampStr 設定する timestampStr
	 */
	public void setTimestampStr(String timestampStr) {
		this.timestampStr = timestampStr;
	}

	/**
	 * @return drtActionKbnStr
	 */
	public String getDrtActionKbnStr() {
		return drtActionKbnStr;
	}

	/**
	 * @param drtActionKbnStr 設定する drtActionKbnStr
	 */
	public void setDrtActionKbnStr(String drtActionKbnStr) {
		this.drtActionKbnStr = drtActionKbnStr;
	}

	/**
	 * @return drtMeetingKokyakuStr
	 */
	public String getDrtMeetingKokyakuStr() {
		return drtMeetingKokyakuStr;
	}

	/**
	 * @param drtMeetingKokyakuStr 設定する drtMeetingKokyakuStr
	 */
	public void setDrtMeetingKokyakuStr(String drtMeetingKokyakuStr) {
		this.drtMeetingKokyakuStr = drtMeetingKokyakuStr;
	}

	/**
	 * @return drtTaskTimeHourInputList
	 */
	public List<FormListDto> getDrtTaskTimeHourInputList() {
		return drtTaskTimeHourInputList;
	}

	/**
	 * @param drtTaskTimeHourInputList 設定する drtTaskTimeHourInputList
	 */
	public void setDrtTaskTimeHourInputList(
			List<FormListDto> drtTaskTimeHourInputList) {
		this.drtTaskTimeHourInputList = drtTaskTimeHourInputList;
	}

	/**
	 * @return drtTaskTimeMinuteInputList
	 */
	public List<FormListDto> getDrtTaskTimeMinuteInputList() {
		return drtTaskTimeMinuteInputList;
	}

	/**
	 * @param drtTaskTimeMinuteInputList 設定する drtTaskTimeMinuteInputList
	 */
	public void setDrtTaskTimeMinuteInputList(
			List<FormListDto> drtTaskTimeMinuteInputList) {
		this.drtTaskTimeMinuteInputList = drtTaskTimeMinuteInputList;
	}

	/**
	 * @return timestampDr
	 */
	public Timestamp getTimestampDr() {
		return timestampDr;
	}

	/**
	 * @param timestampDr 設定する timestampDr
	 */
	public void setTimestampDr(Timestamp timestampDr) {
		this.timestampDr = timestampDr;
	}

	/**
	 * @return timestampDrStr
	 */
	public String getTimestampDrStr() {
		timestampDrStr = GrDate.timestampToStr( timestampDr, "yyyy/MM/dd HH:mm:ss.SSS" );
		return timestampDrStr;
	}

	/**
	 * @param timestampDrStr 設定する timestampDrStr
	 */
	public void setTimestampDrStr(String timestampDrStr) {
		this.timestampDrStr = timestampDrStr;
	}
}
