/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日報（日単位情報）TBL DTO
 * @author ootsubo
 *
 */
@Bean(table="daily_report")
public class DailyReportDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 1375236109725471888L;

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
	private Time drAttendanceTime;

	/**
	 * 退勤時間
	 */
	private Time drGoHomeTime;

	/**
	 * 休憩時間
	 */
	private Time drRestTime;

	/**
	 * 就労時間
	 */
	private Time drWorkingTime;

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
	 * 日付(文字列)
	 */
	private String drDateStr;

	/**
	 * 日報（日単位情報）TBL DTOリスト
	 */
	private List<DailyReportDto> drDtoChildItems;

	/**
	 * ユーザ名
	 */
	private String haUserName;

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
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
	@Column("ha_user_id")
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
	@Column("report_cd")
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
	@Column("dr_date")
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
	 * @return drAttendanceTime
	 */
	@Column("dr_attendance_time")
	public Time getDrAttendanceTime() {
		return drAttendanceTime;
	}

	/**
	 * @param drAttendanceTime 設定する drAttendanceTime
	 */
	public void setDrAttendanceTime(Time drAttendanceTime) {
		this.drAttendanceTime = drAttendanceTime;
	}

	/**
	 * @return drGoHomeTime
	 */
	@Column("dr_go_home_time")
	public Time getDrGoHomeTime() {
		return drGoHomeTime;
	}

	/**
	 * @param drGoHomeTime 設定する drGoHomeTime
	 */
	public void setDrGoHomeTime(Time drGoHomeTime) {
		this.drGoHomeTime = drGoHomeTime;
	}

	/**
	 * @return drRestTime
	 */
	@Column("dr_rest_time")
	public Time getDrRestTime() {
		return drRestTime;
	}

	/**
	 * @param drRestTime 設定する drRestTime
	 */
	public void setDrRestTime(Time drRestTime) {
		this.drRestTime = drRestTime;
	}

	/**
	 * @return drWorkingTime
	 */
	@Column("dr_working_time")
	public Time getDrWorkingTime() {
		return drWorkingTime;
	}

	/**
	 * @param drWorkingTime 設定する drWorkingTime
	 */
	public void setDrWorkingTime(Time drWorkingTime) {
		this.drWorkingTime = drWorkingTime;
	}

	/**
	 * @return drAchievementRate
	 */
	@Column("dr_achievement_rate")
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
	@Column("dr_text")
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
	@Column("dr_response")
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
	@Column("dr_self_confirm_flg")
	public boolean getDrSelfConfirmFlg() {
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
	@Column("dr_boss_confirm_flg")
	public boolean getDrBossConfirmFlg() {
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
	@Column("reg_user")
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
	@Column("reg_date")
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
	@Column("upd_user")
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
	 * @return drDateStr
	 */
	public String getDrDateStr() {
		return drDateStr;
	}

	/**
	 * @param drDateStr 設定する drDateStr
	 */
	public void setDrDateStr(String drDateStr) {
		this.drDateStr = drDateStr;
	}

	/**
	 * @return drDtoChildItems
	 */
	public List<DailyReportDto> getDrDtoChildItems() {
		return drDtoChildItems;
	}

	/**
	 * @param drDtoChildItems 設定する drDtoChildItems
	 */
	public void setDrDtoChildItems(List<DailyReportDto> drDtoChildItems) {
		this.drDtoChildItems = drDtoChildItems;
	}

	/**
	 * @return haUserName
	 */
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @param haUserName 設定する haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}
}
