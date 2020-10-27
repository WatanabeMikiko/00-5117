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
 * 営業時間TBL DTO
 * @author ootsubo
 *
 */
@Bean(table="change_date_time")
public class ChangeDateTimeDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3749696161564105195L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 曜日コード
	 */
	private String cdtWeekCd;

	/**
	 * 営業開始時刻
	 */
	private Time cdtStartTime;

	/**
	 * 営業終了時刻
	 */
	private Time cdtEndTime;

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
	 * 定休日フラグ
	 */
	private boolean teikyuFlg;

	/**
	 * 営業日切替時刻
	 */
	private Time cdtSwitchingTime;
//
//	/**
//	 * 祝日営業開始時間
//	 */
//	private Time cdtPublicHolidayStartTime;
//
//	/**
//	 * 祝日営業終了時間
//	 */
//	private Time cdtPublicHolidayEndTime;

	/**
	 * 予約可能開始時刻
	 */
	private Time cdtReservationPossibleStartTime;

	/**
	 * 予約可能終了時刻
	 */
	private Time cdtReservationPossibleEndTime;
//
//	/**
//	 * 祝日予約可能開始時間
//	 */
//	private Time cdtPublicHolidayReservationPossibleStartTime;
//
//	/**
//	 * 祝日予約可能終了時間
//	 */
//	private Time cdtPublicHolidayReservationPossibleEndTime;
//
//	/**
//	 * 予約不可開始時間
//	 */
//	private Time cdtReservationImpossibleStartTime;
//
//	/**
//	 * 予約不可終了時間
//	 */
//	private Time cdtReservationImpossibleEndTime;
//
//	/**
//	 * 祝日予約不可開始時間
//	 */
//	private Time cdtPublicHolidayReservationImpossibleStartTime;
//
//	/**
//	 * 祝日予約不可終了時間
//	 */
//	private Time cdtPublicHolidayReservationImpossibleEndTime;

	/**
	 * 定休日フラグ第1
	 */
	private boolean teikyuFirstFlg;

	/**
	 * 定休日フラグ第2
	 */
	private boolean teikyuSecondFlg;

	/**
	 * 定休日フラグ第3
	 */
	private boolean teikyuThirdFlg;

	/**
	 * 定休日フラグ第4
	 */
	private boolean teikyuFourthFlg;

	/**
	 * 定休日フラグ第5
	 */
	private boolean teikyuFifthFlg;

	/**
	 * 店舗名
	 */
	private String ofName;

	/**
	 * 営業開始日時
	 */
	private Timestamp pStartDate;

	/**
	 * 営業終了日時
	 */
	private Timestamp pEndDate;

	/**
	 * 稼動率
	 */
	private Float operatingRate;

	/**
	 * 午前午後切替時刻
	 */
	private Time amPmSwitchingTime;

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * システム設定
	 */
	public void setSysInfo(String regUser, Timestamp regDate, String updUser, Timestamp timestamp){

		//登録者
		if(null != regUser){
			this.regUser = regUser;
		}
		//登録日付
		if(null != regDate){
			this.regDate = regDate;
		}
		//更新者
		if(null != updUser){
			this.updUser = updUser;
		}
		//更新日付
		if(null != timestamp){
			this.timestamp = timestamp;
		}
	}


	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return cdtWeekCd
	 */
	@Column("cdt_week_cd")
	public String getCdtWeekCd() {
		return cdtWeekCd;
	}

	/**
	 * @param cdtWeekCd 設定する cdtWeekCd
	 */
	public void setCdtWeekCd(String cdtWeekCd) {
		this.cdtWeekCd = cdtWeekCd;
	}

	/**
	 * 営業開始時間
	 * @return cdtStartTime
	 */
	@Column("cdt_start_time")
	public Time getCdtStartTime() {
		return cdtStartTime;
	}

	/**
	 * 営業開始時間
	 * @param cdtStartTime 設定する cdtStartTime
	 */
	public void setCdtStartTime(Time cdtStartTime) {
		this.cdtStartTime = cdtStartTime;
	}

	/**
	 * 営業終了時間
	 * @return cdtEndTime
	 */
	@Column("cdt_end_time")
	public Time getCdtEndTime() {
		return cdtEndTime;
	}

	/**
	 * 営業終了時間
	 * @param cdtEndTime 設定する cdtEndTime
	 */
	public void setCdtEndTime(Time cdtEndTime) {
		this.cdtEndTime = cdtEndTime;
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
	 * @return teikyuFlg
	 */
	@Column("teikyu_flg")
	public boolean getTeikyuFlg() {
		return teikyuFlg;
	}

	/**
	 * @param teikyuFlg 設定する teikyuFlg
	 */
	public void setTeikyuFlg(boolean teikyuFlg) {
		this.teikyuFlg = teikyuFlg;
	}

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd 設定する officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return cdtSwitchingTime
	 */
	@Column("cdt_switching_time")
	public Time getCdtSwitchingTime() {
		return cdtSwitchingTime;
	}

	/**
	 * @param cdtSwitchingTime 設定する cdtSwitchingTime
	 */
	public void setCdtSwitchingTime(Time cdtSwitchingTime) {
		this.cdtSwitchingTime = cdtSwitchingTime;
	}
//
//	/**
//	 * @return cdtPublicHolidayStartTime
//	 */
//	@Column("cdt_public_holiday_start_time")
//	public Time getCdtPublicHolidayStartTime() {
//		return cdtPublicHolidayStartTime;
//	}
//
//	/**
//	 * @param cdtPublicHolidayStartTime セットする cdtPublicHolidayStartTime
//	 */
//	public void setCdtPublicHolidayStartTime(Time cdtPublicHolidayStartTime) {
//		this.cdtPublicHolidayStartTime = cdtPublicHolidayStartTime;
//	}
//
//	/**
//	 * @return cdtPublicHolidayEndTime
//	 */
//	@Column("cdt_public_holiday_end_time")
//	public Time getCdtPublicHolidayEndTime() {
//		return cdtPublicHolidayEndTime;
//	}
//
//	/**
//	 * @param cdtPublicHolidayEndTime セットする cdtPublicHolidayEndTime
//	 */
//	public void setCdtPublicHolidayEndTime(Time cdtPublicHolidayEndTime) {
//		this.cdtPublicHolidayEndTime = cdtPublicHolidayEndTime;
//	}

	/**
	 * @return cdtReservationPossibleStartTime
	 */
	@Column("cdt_reservation_possible_start_time")
	public Time getCdtReservationPossibleStartTime() {
		return cdtReservationPossibleStartTime;
	}

	/**
	 * @param cdtReservationPossibleStartTime セットする cdtReservationPossibleStartTime
	 */
	public void setCdtReservationPossibleStartTime(
			Time cdtReservationPossibleStartTime) {
		this.cdtReservationPossibleStartTime = cdtReservationPossibleStartTime;
	}

	/**
	 * @return cdtReservationPossibleEndTime
	 */
	@Column("cdt_reservation_possible_end_time")
	public Time getCdtReservationPossibleEndTime() {
		return cdtReservationPossibleEndTime;
	}

	/**
	 * @param cdtReservationPossibleEndTime セットする cdtReservationPossibleEndTime
	 */
	public void setCdtReservationPossibleEndTime(Time cdtReservationPossibleEndTime) {
		this.cdtReservationPossibleEndTime = cdtReservationPossibleEndTime;
	}
//
//	/**
//	 * @return cdtPublicHolidayReservationPossibleStartTime
//	 */
//	@Column("cdt_public_holiday_reservation_possible_start_time")
//	public Time getCdtPublicHolidayReservationPossibleStartTime() {
//		return cdtPublicHolidayReservationPossibleStartTime;
//	}
//
//	/**
//	 * @param cdtPublicHolidayReservationPossibleStartTime セットする cdtPublicHolidayReservationPossibleStartTime
//	 */
//	public void setCdtPublicHolidayReservationPossibleStartTime(
//			Time cdtPublicHolidayReservationPossibleStartTime) {
//		this.cdtPublicHolidayReservationPossibleStartTime = cdtPublicHolidayReservationPossibleStartTime;
//	}
//
//	/**
//	 * @return cdtPublicHolidayReservationPossibleEndTime
//	 */
//	@Column("cdt_public_holiday_reservation_possible_end_time")
//	public Time getCdtPublicHolidayReservationPossibleEndTime() {
//		return cdtPublicHolidayReservationPossibleEndTime;
//	}
//
//	/**
//	 * @param cdtPublicHolidayReservationPossibleEndTime セットする cdtPublicHolidayReservationPossibleEndTime
//	 */
//	public void setCdtPublicHolidayReservationPossibleEndTime(
//			Time cdtPublicHolidayReservationPossibleEndTime) {
//		this.cdtPublicHolidayReservationPossibleEndTime = cdtPublicHolidayReservationPossibleEndTime;
//	}
//
//	/**
//	 * @return cdtReservationImpossibleStartTime
//	 */
//	@Column("cdt_reservation_impossible_start_time")
//	public Time getCdtReservationImpossibleStartTime() {
//		return cdtReservationImpossibleStartTime;
//	}
//
//	/**
//	 * @param cdtReservationImpossibleStartTime セットする cdtReservationImpossibleStartTime
//	 */
//	public void setCdtReservationImpossibleStartTime(
//			Time cdtReservationImpossibleStartTime) {
//		this.cdtReservationImpossibleStartTime = cdtReservationImpossibleStartTime;
//	}
//
//	/**
//	 * @return cdtReservationImpossibleEndTime
//	 */
//	@Column("cdt_reservation_impossible_end_time")
//	public Time getCdtReservationImpossibleEndTime() {
//		return cdtReservationImpossibleEndTime;
//	}
//
//	/**
//	 * @param cdtReservationImpossibleEndTime セットする cdtReservationImpossibleEndTime
//	 */
//	public void setCdtReservationImpossibleEndTime(
//			Time cdtReservationImpossibleEndTime) {
//		this.cdtReservationImpossibleEndTime = cdtReservationImpossibleEndTime;
//	}
//
//	/**
//	 * @return cdtPublicHolidayReservationImpossibleStartTime
//	 */
//	@Column("cdt_public_holiday_reservation_impossible_start_time")
//	public Time getCdtPublicHolidayReservationImpossibleStartTime() {
//		return cdtPublicHolidayReservationImpossibleStartTime;
//	}
//
//	/**
//	 * @param cdtPublicHolidayReservationImpossibleStartTime セットする cdtPublicHolidayReservationImpossibleStartTime
//	 */
//	public void setCdtPublicHolidayReservationImpossibleStartTime(
//			Time cdtPublicHolidayReservationImpossibleStartTime) {
//		this.cdtPublicHolidayReservationImpossibleStartTime = cdtPublicHolidayReservationImpossibleStartTime;
//	}
//
//	/**
//	 * @return cdtPublicHolidayReservationImpossibleEndTime
//	 */
//	@Column("cdt_public_holiday_reservation_impossible_end_time")
//	public Time getCdtPublicHolidayReservationImpossibleEndTime() {
//		return cdtPublicHolidayReservationImpossibleEndTime;
//	}
//
//	/**
//	 * @param cdtPublicHolidayReservationImpossibleEndTime セットする cdtPublicHolidayReservationImpossibleEndTime
//	 */
//	public void setCdtPublicHolidayReservationImpossibleEndTime(
//			Time cdtPublicHolidayReservationImpossibleEndTime) {
//		this.cdtPublicHolidayReservationImpossibleEndTime = cdtPublicHolidayReservationImpossibleEndTime;
//	}

	/**
	 * @return teikyuFirstFlg
	 */
	@Column("teikyu_first_flg")
	public boolean isTeikyuFirstFlg() {
		return teikyuFirstFlg;
	}

	/**
	 * @param teikyuFirstFlg セットする teikyuFirstFlg
	 */
	public void setTeikyuFirstFlg(boolean teikyuFirstFlg) {
		this.teikyuFirstFlg = teikyuFirstFlg;
	}

	/**
	 * @return teikyuSecondFlg
	 */
	@Column("teikyu_second_flg")
	public boolean isTeikyuSecondFlg() {
		return teikyuSecondFlg;
	}

	/**
	 * @param teikyuSecondFlg セットする teikyuSecondFlg
	 */
	public void setTeikyuSecondFlg(boolean teikyuSecondFlg) {
		this.teikyuSecondFlg = teikyuSecondFlg;
	}

	/**
	 * @return teikyuThirdFlg
	 */
	@Column("teikyu_third_flg")
	public boolean isTeikyuThirdFlg() {
		return teikyuThirdFlg;
	}

	/**
	 * @param teikyuThirdFlg セットする teikyuThirdFlg
	 */
	public void setTeikyuThirdFlg(boolean teikyuThirdFlg) {
		this.teikyuThirdFlg = teikyuThirdFlg;
	}

	/**
	 * @return teikyuFourthFlg
	 */
	@Column("teikyu_fourth_flg")
	public boolean isTeikyuFourthFlg() {
		return teikyuFourthFlg;
	}

	/**
	 * @param teikyuFourthFlg セットする teikyuFourthFlg
	 */
	public void setTeikyuFourthFlg(boolean teikyuFourthFlg) {
		this.teikyuFourthFlg = teikyuFourthFlg;
	}

	/**
	 * @return teikyuFifthFlg
	 */
	@Column("teikyu_fifth_flg")
	public boolean isTeikyuFifthFlg() {
		return teikyuFifthFlg;
	}

	/**
	 * @param teikyuFifthFlg セットする teikyuFifthFlg
	 */
	public void setTeikyuFifthFlg(boolean teikyuFifthFlg) {
		this.teikyuFifthFlg = teikyuFifthFlg;
	}

	/**
	 * @return ofName
	 */
	@Column("of_name")
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return pStartDate
	 */
	public Timestamp getpStartDate() {
		return pStartDate;
	}

	/**
	 * @param pStartDate セットする pStartDate
	 */
	public void setpStartDate(Timestamp pStartDate) {
		this.pStartDate = pStartDate;
	}

	/**
	 * @return pEndDate
	 */
	public Timestamp getpEndDate() {
		return pEndDate;
	}

	/**
	 * @param pEndDate セットする pEndDate
	 */
	public void setpEndDate(Timestamp pEndDate) {
		this.pEndDate = pEndDate;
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
