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
 * @author shimajiri
 *
 */
@Bean(table="schedule")
public class ScheduleDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5246842102727476901L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 販促ユーザID
	 */
	private String haUserId;

	/**
	 * スケジュールコード
	 */
	private BigDecimal schScheduleCd;

	/**
	 * ユニティーコード
	 */
	private BigDecimal schUnityCd;

	/**
	 * 相互データ登録区分
	 */
	private String schMutualKbn;

	/**
	 * 開始日付
	 */
	private Timestamp schStartDate;

	/**
	 * 終了日付
	 */
	private Timestamp schEndDate;

	/**
	 * 開始時間
	 */
	private Time schStartTime;

	/**
	 * 終了時間
	 */
	private Time schEndTime;

	/**
	 * 内容
	 */
	private String schText;

	/**
	 * 行動区分
	 */
	private String schActionKbn;

	/**
	 * 会う人区分
	 */
	private String schMeetingPersonKbn;

	/**
	 * 会う人(顧客コード)
	 */
	private Integer schMeetingKokyakuCd;

	/**
	 * 会う人(フリー入力)
	 */
	private String schMeetingPerson;

	/**
	 * アラート区分（鳴らす・鳴らさない）
	 */
	private boolean schAlertKbn;

	/**
	 * カテゴリーコード
	 */
	private BigDecimal schCategoryCd;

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
	 * 全日フラグ
	 */
	private boolean allDayFlg;
	/*-----------------------------------*/
	/*-表示用							-*/
	/*-----------------------------------*/
	/**
	 * 開始時間(文字)
	 */
	private String schStartTimeStr;
	/**
	 * 終了時間(文字)
	 */
	private String schEndTimeStr;
	/**
	 * カテゴリー表示フラグ
	 */
	private boolean schCategoryDispFlg;
	/**
	 * カテゴリーカラー
	 */
	private String schCategoryColor;
	/**
	 * カテゴリーコード
	 */
	private Integer categoryCd;
	/**
	 * カテゴリー名
	 */
	private String categoryName;
	/**
	 * スケジュール内容
	 */
	private String scheduleText;
	/**
	 * スケジュール日付
	 */
	private Timestamp scheduleDate;
	/**
	 * 会う人（フリーワード）
	 */
	private String meetingPerson;
	/**
	 * 顧客名
	 */
	private String kyaName;

	/**
	 * 他人フラグ
	 */
	private boolean otherUserFlg;
	/**
	 * 一日のスケジュールリスト(使用はポータルのみ)
	 */
	private List<ScheduleDto> scheduleMiniItems;
	
	/**
	 * 販促ユーザメールアドレス
	 * @author shimajiri:2010/05/25
	 */
	private String haUserMail;
	
	/**
	 * 行動区分名
	 * @author shimajiri:2010/05/25
	 */
	private String actionName;
	/*-----------------------------------*/
	/*-メソッド(セッター＆ゲッター)		-*/
	/*-----------------------------------*/
	/**
	 * まとめて登録
	 */
	public void setSystems(String regUser,Timestamp regDate,String updUser,Timestamp timestamp){
		this.regUser = regUser;
		this.regDate = regDate;
		this.updUser = updUser;
		this.timestamp = timestamp;
		
	}


	/**
	 * @return categoryCd
	 */
	public Integer getCategoryCd() {
		return categoryCd;
	}


	/**
	 * @param categoryCd 設定する categoryCd
	 */
	public void setCategoryCd(Integer categoryCd) {
		this.categoryCd = categoryCd;
	}


	/**
	 * @return categoryName
	 */
	public String getCategoryName() {
		return categoryName;
	}


	/**
	 * @param categoryName 設定する categoryName
	 */
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}


	/**
	 * @return meetingPerson
	 */
	public String getMeetingPerson() {
		return meetingPerson;
	}


	/**
	 * @param meetingPerson 設定する meetingPerson
	 */
	public void setMeetingPerson(String meetingPerson) {
		this.meetingPerson = meetingPerson;
	}


	/**
	 * @return schCategoryColor
	 */
	public String getSchCategoryColor() {
		return schCategoryColor;
	}


	/**
	 * @param schCategoryColor 設定する schCategoryColor
	 */
	public void setSchCategoryColor(String schCategoryColor) {
		this.schCategoryColor = schCategoryColor;
	}


	/**
	 * @return schCategoryDispFlg
	 */
	public boolean isSchCategoryDispFlg() {
		return schCategoryDispFlg;
	}


	/**
	 * @param schCategoryDispFlg 設定する schCategoryDispFlg
	 */
	public void setSchCategoryDispFlg(boolean schCategoryDispFlg) {
		this.schCategoryDispFlg = schCategoryDispFlg;
	}


	/**
	 * @return scheduleDate
	 */
	public Timestamp getScheduleDate() {
		return scheduleDate;
	}


	/**
	 * @param scheduleDate 設定する scheduleDate
	 */
	public void setScheduleDate(Timestamp scheduleDate) {
		this.scheduleDate = scheduleDate;
	}


	/**
	 * @return scheduleText
	 */
	public String getScheduleText() {
		return scheduleText;
	}


	/**
	 * @param scheduleText 設定する scheduleText
	 */
	public void setScheduleText(String scheduleText) {
		this.scheduleText = scheduleText;
	}


	/**
	 * @return schEndTimeStr
	 */
	public String getSchEndTimeStr() {
		return schEndTimeStr;
	}


	/**
	 * @param schEndTimeStr 設定する schEndTimeStr
	 */
	public void setSchEndTimeStr(String schEndTimeStr) {
		this.schEndTimeStr = schEndTimeStr;
	}


	/**
	 * @return schStartTimeStr
	 */
	public String getSchStartTimeStr() {
		return schStartTimeStr;
	}


	/**
	 * @param schStartTimeStr 設定する schStartTimeStr
	 */
	public void setSchStartTimeStr(String schStartTimeStr) {
		this.schStartTimeStr = schStartTimeStr;
	}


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
	 * @return schScheduleCd
	 */
	@Column("sch_schedule_cd")
	public BigDecimal getSchScheduleCd() {
		return schScheduleCd;
	}

	/**
	 * @param schScheduleCd 設定する schScheduleCd
	 */
	public void setSchScheduleCd(BigDecimal schScheduleCd) {
		this.schScheduleCd = schScheduleCd;
	}

	/**
	 * @return schUnityCd
	 */
	@Column("sch_unity_cd")
	public BigDecimal getSchUnityCd() {
		return schUnityCd;
	}

	/**
	 * @param schUnityCd 設定する schUnityCd
	 */
	public void setSchUnityCd(BigDecimal schUnityCd) {
		this.schUnityCd = schUnityCd;
	}

	/**
	 * @return schMutualKbn
	 */
	@Column("sch_mutual_kbn")
	public String getSchMutualKbn() {
		return schMutualKbn;
	}

	/**
	 * @param schMutualKbn 設定する schMutualKbn
	 */
	public void setSchMutualKbn(String schMutualKbn) {
		this.schMutualKbn = schMutualKbn;
	}

	/**
	 * @return schStartDate
	 */
	@Column("sch_start_date")
	public Timestamp getSchStartDate() {
		return schStartDate;
	}

	/**
	 * @param schStartDate 設定する schStartDate
	 */
	public void setSchStartDate(Timestamp schStartDate) {
		this.schStartDate = schStartDate;
	}

	/**
	 * @return schEndDate
	 */
	@Column("sch_end_date")
	public Timestamp getSchEndDate() {
		return schEndDate;
	}

	/**
	 * @param schEndDate 設定する schEndDate
	 */
	public void setSchEndDate(Timestamp schEndDate) {
		this.schEndDate = schEndDate;
	}

	/**
	 * @return schStartTime
	 */
	@Column("sch_start_time")
	public Time getSchStartTime() {
		return schStartTime;
	}

	/**
	 * @param schStartTime 設定する schStartTime
	 */
	public void setSchStartTime(Time schStartTime) {
		this.schStartTime = schStartTime;
	}

	/**
	 * @return schEndTime
	 */
	@Column("sch_end_time")
	public Time getSchEndTime() {
		return schEndTime;
	}

	/**
	 * @param schEndTime 設定する schEndTime
	 */
	public void setSchEndTime(Time schEndTime) {
		this.schEndTime = schEndTime;
	}

	/**
	 * @return schText
	 */
	@Column("sch_text")
	public String getSchText() {
		return schText;
	}

	/**
	 * @param schText 設定する schText
	 */
	public void setSchText(String schText) {
		this.schText = schText;
	}

	/**
	 * @return schActionKbn
	 */
	@Column("sch_action_kbn")
	public String getSchActionKbn() {
		return schActionKbn;
	}

	/**
	 * @param schActionKbn 設定する schActionKbn
	 */
	public void setSchActionKbn(String schActionKbn) {
		this.schActionKbn = schActionKbn;
	}

	/**
	 * @return schMeetingPersonKbn
	 */
	@Column("sch_meeting_person_kbn")
	public String getSchMeetingPersonKbn() {
		return schMeetingPersonKbn;
	}

	/**
	 * @param schMeetingPersonKbn 設定する schMeetingPersonKbn
	 */
	public void setSchMeetingPersonKbn(String schMeetingPersonKbn) {
		this.schMeetingPersonKbn = schMeetingPersonKbn;
	}

	/**
	 * @return schMeetingKokyakuCd
	 */
	@Column("sch_meeting_kokyaku_cd")
	public Integer getSchMeetingKokyakuCd() {
		return schMeetingKokyakuCd;
	}

	/**
	 * @param schMeetingKokyakuCd 設定する schMeetingKokyakuCd
	 */
	public void setSchMeetingKokyakuCd(Integer schMeetingKokyakuCd) {
		this.schMeetingKokyakuCd = schMeetingKokyakuCd;
	}

	/**
	 * @return schMeetingPerson
	 */
	@Column("sch_meeting_person")
	public String getSchMeetingPerson() {
		return schMeetingPerson;
	}

	/**
	 * @param schMeetingPerson 設定する schMeetingPerson
	 */
	public void setSchMeetingPerson(String schMeetingPerson) {
		this.schMeetingPerson = schMeetingPerson;
	}

	/**
	 * @return schAlertKbn
	 */
	@Column("sch_alert_kbn")
	public boolean isSchAlertKbn() {
		return schAlertKbn;
	}

	/**
	 * @param schAlertKbn 設定する schAlertKbn
	 */
	public void setSchAlertKbn(boolean schAlertKbn) {
		this.schAlertKbn = schAlertKbn;
	}

	/**
	 * @return schCategoryCd
	 */
	@Column("sch_category_cd")
	public BigDecimal getSchCategoryCd() {
		return schCategoryCd;
	}

	/**
	 * @param schCategoryCd 設定する schCategoryCd
	 */
	public void setSchCategoryCd(BigDecimal schCategoryCd) {
		this.schCategoryCd = schCategoryCd;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate 設定する updDate
	 */
	public void setTimestamp(Timestamp updDate) {
		this.timestamp = updDate;
	}


	/**
	 * @return kyaName
	 */
	public String getKyaName() {
		return kyaName;
	}


	/**
	 * @param kyaName 設定する kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}


	/**
	 * @return allDayFlg
	 */
	public boolean isAllDayFlg() {
		return allDayFlg;
	}


	/**
	 * @param allDayFlg 設定する allDayFlg
	 */
	public void setAllDayFlg(boolean allDayFlg) {
		this.allDayFlg = allDayFlg;
	}


	/**
	 * @return otherUserFlg
	 */
	public boolean isOtherUserFlg() {
		return otherUserFlg;
	}


	/**
	 * @param otherUserFlg 設定する otherUserFlg
	 */
	public void setOtherUserFlg(boolean otherUserFlg) {
		this.otherUserFlg = otherUserFlg;
	}


	/**
	 * @return miniList
	 */
	public List<ScheduleDto> getScheduleMiniItems() {
		return scheduleMiniItems;
	}


	/**
	 * @param miniList 設定する miniList
	 */
	public void setScheduleMiniItems(List<ScheduleDto> miniList) {
		this.scheduleMiniItems = miniList;
	}


	public String getHaUserMail() {
		return haUserMail;
	}


	public void setHaUserMail(String haUserMail) {
		this.haUserMail = haUserMail;
	}


	public String getActionName() {
		return actionName;
	}


	public void setActionName(String actionName) {
		this.actionName = actionName;
	}

}
