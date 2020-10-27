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
 * 日報（日単位情報）JSON形式データ DTO
 * @author ootsubo
 *
 */
public class DailyReportJsonDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -2916824989177015607L;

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
	 * 日付
	 */
	private Timestamp drDate;

	/**
	 * 出勤時間
	 */
	private String drAttendanceTimeStr;

	/**
	 * 退勤時間
	 */
	private String drGoHomeTimeStr;

	/**
	 * 休憩時間
	 */
	private String drRestTimeStr;

	/**
	 * 就労時間
	 */
	private String drWorkingTimeStr;

	/**
	 * ToDo達成率
	 */
	private BigDecimal drAchievementRate;

	/**
	 * 報告内容
	 */
	private String drText;

	/**
	 * 返信内容
	 */
	private String drResponse;

	/**
	 * 本人確認フラグ
	 */
	private boolean drSelfConfirmFlg;

	/**
	 * 上司確認フラグ
	 */
	private boolean drBossConfirmFlg;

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
	 * 更新日付(文字列)
	 */
	private String timestampStr;

	/**
	 * 日報タスクDTO(JSON形式)リスト
	 */
	private List<DailyReportTaskJsonDto> drtJsonList;

	/**
	 * 出勤時間（hour）リスト
	 */
	private List<FormListDto> drAttendanceTimeHourInputList;

	/**
	 * 出勤時間（minute）リスト
	 */
	private List<FormListDto> drAttendanceTimeMinuteInputList;

	/**
	 * 退勤時間（hour）リスト
	 */
	private List<FormListDto> drGoHomeTimeHourInputList;

	/**
	 * 退勤時間（minute）リスト
	 */
	private List<FormListDto> drGoHomeTimeMinuteInputList;

	/**
	 * 出勤時間（時）
	 */
	private String drAttendanceTimeHourStr;

	/**
	 * 出勤時間（分）
	 */
	private String drAttendanceTimeMinuteStr;

	/**
	 * 退勤時間（時）
	 */
	private String drGoHomeTimeHourStr;

	/**
	 * 退勤時間（分）
	 */
	private String drGoHomeTimeMinuteStr;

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
	 * @return drDate
	 */
	public Timestamp getDrDate() {
		return drDate;
	}

	/**
	 * @param drDate 設定する drDate
	 */
	public void setDrDate(Timestamp drDate) {
		this.drDate = drDate;
	}

	/**
	 * @return drAchievementRate
	 */
	public BigDecimal getDrAchievementRate() {
		return drAchievementRate;
	}

	/**
	 * @param drAchievementRate 設定する drAchievementRate
	 */
	public void setDrAchievementRate(BigDecimal drAchievementRate) {
		this.drAchievementRate = drAchievementRate;
	}

	/**
	 * @return drText
	 */
	public String getDrText() {
		return drText;
	}

	/**
	 * @param drText 設定する drText
	 */
	public void setDrText(String drText) {
		this.drText = drText;
	}

	/**
	 * @return drResponse
	 */
	public String getDrResponse() {
		return drResponse;
	}

	/**
	 * @param drResponse 設定する drResponse
	 */
	public void setDrResponse(String drResponse) {
		this.drResponse = drResponse;
	}

	/**
	 * @return drSelfConfirmFlg
	 */
	public boolean isDrSelfConfirmFlg() {
		return drSelfConfirmFlg;
	}

	/**
	 * @param drSelfConfirmFlg 設定する drSelfConfirmFlg
	 */
	public void setDrSelfConfirmFlg(boolean drSelfConfirmFlg) {
		this.drSelfConfirmFlg = drSelfConfirmFlg;
	}

	/**
	 * @return drBossConfirmFlg
	 */
	public boolean isDrBossConfirmFlg() {
		return drBossConfirmFlg;
	}

	/**
	 * @param drBossConfirmFlg 設定する drBossConfirmFlg
	 */
	public void setDrBossConfirmFlg(boolean drBossConfirmFlg) {
		this.drBossConfirmFlg = drBossConfirmFlg;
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
	 * @return drtJsonList
	 */
	public List<DailyReportTaskJsonDto> getDrtJsonList() {
		return drtJsonList;
	}

	/**
	 * @param drtJsonList 設定する drtJsonList
	 */
	public void setDrtJsonList(List<DailyReportTaskJsonDto> drtJsonList) {
		this.drtJsonList = drtJsonList;
	}

	/**
	 * @return drAttendanceTimeStr
	 */
	public String getDrAttendanceTimeStr() {
		return drAttendanceTimeStr;
	}

	/**
	 * @param drAttendanceTimeStr 設定する drAttendanceTimeStr
	 */
	public void setDrAttendanceTimeStr(String drAttendanceTimeStr) {
		this.drAttendanceTimeStr = drAttendanceTimeStr;
	}

	/**
	 * @return drGoHomeTimeStr
	 */
	public String getDrGoHomeTimeStr() {
		return drGoHomeTimeStr;
	}

	/**
	 * @param drGoHomeTimeStr 設定する drGoHomeTimeStr
	 */
	public void setDrGoHomeTimeStr(String drGoHomeTimeStr) {
		this.drGoHomeTimeStr = drGoHomeTimeStr;
	}

	/**
	 * @return drRestTimeStr
	 */
	public String getDrRestTimeStr() {
		return drRestTimeStr;
	}

	/**
	 * @param drRestTimeStr 設定する drRestTimeStr
	 */
	public void setDrRestTimeStr(String drRestTimeStr) {
		this.drRestTimeStr = drRestTimeStr;
	}

	/**
	 * @return drWorkingTimeStr
	 */
	public String getDrWorkingTimeStr() {
		return drWorkingTimeStr;
	}

	/**
	 * @param drWorkingTimeStr 設定する drWorkingTimeStr
	 */
	public void setDrWorkingTimeStr(String drWorkingTimeStr) {
		this.drWorkingTimeStr = drWorkingTimeStr;
	}

	/**
	 * @return drAttendanceTimeHourInputList
	 */
	public List<FormListDto> getDrAttendanceTimeHourInputList() {
		return drAttendanceTimeHourInputList;
	}

	/**
	 * @param drAttendanceTimeHourInputList 設定する drAttendanceTimeHourInputList
	 */
	public void setDrAttendanceTimeHourInputList(
			List<FormListDto> drAttendanceTimeHourInputList) {
		this.drAttendanceTimeHourInputList = drAttendanceTimeHourInputList;
	}

	/**
	 * @return drAttendanceTimeMinuteInputList
	 */
	public List<FormListDto> getDrAttendanceTimeMinuteInputList() {
		return drAttendanceTimeMinuteInputList;
	}

	/**
	 * @param drAttendanceTimeMinuteInputList 設定する drAttendanceTimeMinuteInputList
	 */
	public void setDrAttendanceTimeMinuteInputList(
			List<FormListDto> drAttendanceTimeMinuteInputList) {
		this.drAttendanceTimeMinuteInputList = drAttendanceTimeMinuteInputList;
	}

	/**
	 * @return drGoHomeTimeHourInputList
	 */
	public List<FormListDto> getDrGoHomeTimeHourInputList() {
		return drGoHomeTimeHourInputList;
	}

	/**
	 * @param drGoHomeTimeHourInputList 設定する drGoHomeTimeHourInputList
	 */
	public void setDrGoHomeTimeHourInputList(
			List<FormListDto> drGoHomeTimeHourInputList) {
		this.drGoHomeTimeHourInputList = drGoHomeTimeHourInputList;
	}

	/**
	 * @return drGoHomeTimeMinuteInputList
	 */
	public List<FormListDto> getDrGoHomeTimeMinuteInputList() {
		return drGoHomeTimeMinuteInputList;
	}

	/**
	 * @param drGoHomeTimeMinuteInputList 設定する drGoHomeTimeMinuteInputList
	 */
	public void setDrGoHomeTimeMinuteInputList(
			List<FormListDto> drGoHomeTimeMinuteInputList) {
		this.drGoHomeTimeMinuteInputList = drGoHomeTimeMinuteInputList;
	}

	/**
	 * @return drAttendanceTimeHourStr
	 */
	public String getDrAttendanceTimeHourStr() {
		return drAttendanceTimeHourStr;
	}

	/**
	 * @param drAttendanceTimeHourStr 設定する drAttendanceTimeHourStr
	 */
	public void setDrAttendanceTimeHourStr(String drAttendanceTimeHourStr) {
		this.drAttendanceTimeHourStr = drAttendanceTimeHourStr;
	}

	/**
	 * @return drAttendanceTimeMinuteStr
	 */
	public String getDrAttendanceTimeMinuteStr() {
		return drAttendanceTimeMinuteStr;
	}

	/**
	 * @param drAttendanceTimeMinuteStr 設定する drAttendanceTimeMinuteStr
	 */
	public void setDrAttendanceTimeMinuteStr(String drAttendanceTimeMinuteStr) {
		this.drAttendanceTimeMinuteStr = drAttendanceTimeMinuteStr;
	}

	/**
	 * @return drGoHomeTimeHourStr
	 */
	public String getDrGoHomeTimeHourStr() {
		return drGoHomeTimeHourStr;
	}

	/**
	 * @param drGoHomeTimeHourStr 設定する drGoHomeTimeHourStr
	 */
	public void setDrGoHomeTimeHourStr(String drGoHomeTimeHourStr) {
		this.drGoHomeTimeHourStr = drGoHomeTimeHourStr;
	}

	/**
	 * @return drGoHomeTimeMinuteStr
	 */
	public String getDrGoHomeTimeMinuteStr() {
		return drGoHomeTimeMinuteStr;
	}

	/**
	 * @param drGoHomeTimeMinuteStr 設定する drGoHomeTimeMinuteStr
	 */
	public void setDrGoHomeTimeMinuteStr(String drGoHomeTimeMinuteStr) {
		this.drGoHomeTimeMinuteStr = drGoHomeTimeMinuteStr;
	}

}
