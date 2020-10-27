/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author shimajiri
 *
 */
@Bean(table="shift_info")
public class ShiftInfoDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1457533057968003062L;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 販促ユーザID
	 */
	private String haUserId;

	/**
	 * シフト日付
	 */
	private Integer siShiftData;

	/**
	 * 休日区分コード
	 */
	private String siHolidayKbn;

	/**
	 * 備考
	 */
	private String siNote;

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
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * シフト区分
	 */
	private String shiftKbn;
	/**
	 * シフト日付
	 */
	private Date shiftDate;
	/**
	 * 一日の全ユーザのシフトリスト
	 */
	private List<ShiftInfoDto> userShiftItems;
	/**
	 * シフト曜日
	 */
	private String shiftWeek;
	private String shiftName;
	/**
	 * @return shiftName
	 */
	public String getShiftName() {
		return shiftName;
	}

	/**
	 * @param shiftName 設定する shiftName
	 */
	public void setShiftName(String shiftName) {
		this.shiftName = shiftName;
	}

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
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
	 * @return siShiftData
	 */
	@Column("si_shift_data")
	public Integer getSiShiftData() {
		return siShiftData;
	}

	/**
	 * @param siShiftData 設定する siShiftData
	 */
	public void setSiShiftData(Integer siShiftData) {
		this.siShiftData = siShiftData;
	}

	/**
	 * @return siHolidayKbn
	 */
	@Column("si_holiday_kbn")
	public String getSiHolidayKbn() {
		return siHolidayKbn;
	}

	/**
	 * @param siHolidayKbn 設定する siHolidayKbn
	 */
	public void setSiHolidayKbn(String siHolidayKbn) {
		this.siHolidayKbn = siHolidayKbn;
	}

	/**
	 * @return siNote
	 */
	@Column("si_note")
	public String getSiNote() {
		return siNote;
	}

	/**
	 * @param siNote 設定する siNote
	 */
	public void setSiNote(String siNote) {
		this.siNote = siNote;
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
	 * @return shift
	 */
	public String getShiftKbn() {
		return shiftKbn;
	}

	/**
	 * @param shift 設定する shift
	 */
	public void setShiftKbn(String shift) {
		this.shiftKbn = shift;
	}

	/**
	 * @return shiftDate
	 */
	public Date getShiftDate() {
		return shiftDate;
	}

	/**
	 * @param shiftDate 設定する shiftDate
	 */
	public void setShiftDate(Date shiftDate) {
		this.shiftDate = shiftDate;
	}

	/**
	 * @return userShiftItems
	 */
	public List<ShiftInfoDto> getUserShiftItems() {
		return userShiftItems;
	}

	/**
	 * @param userShiftItems 設定する userShiftItems
	 */
	public void setUserShiftItems(List<ShiftInfoDto> userShiftItems) {
		this.userShiftItems = userShiftItems;
	}

	/**
	 * @return shiftWeek
	 */
	public String getShiftWeek() {
		return shiftWeek;
	}

	/**
	 * @param shiftWeek 設定する shiftWeek
	 */
	public void setShiftWeek(String shiftWeek) {
		this.shiftWeek = shiftWeek;
	}

}
