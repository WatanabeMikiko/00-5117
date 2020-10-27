/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 店員休日DTO
 * 
 * @author kakuta
 */
@Bean(table="ha_user_holiday")
public class HaUserHolidayDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 7544483514644475922L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * ユーザID
	 */
	private String haUserId;
	/**
	 * 店員休日NO
	 */
	private Long haUserHolidayNo;
	/**
	 * 休日
	 */
	private Timestamp holiday;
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
	 * 同期No
	 */
	private Integer syncNo;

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
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId セットする haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return holiday
	 */
	public Timestamp getHoliday() {
		return holiday;
	}

	/**
	 * @param holiday セットする holiday
	 */
	public void setHoliday(Timestamp holiday) {
		this.holiday = holiday;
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
	public void setTimestamp(Timestamp updDate) {
		this.timestamp = updDate;
	}

	/**
	 * @return syncNo
	 */
	@Column("sync_no")
	public Integer getSyncNo() {
		return syncNo;
	}

	/**
	 * @param syncNo セットする syncNo
	 */
	public void setSyncNo(Integer syncNo) {
		this.syncNo = syncNo;
	}

	/**
	 * @return haUserHolidayNo
	 */
	@Column("ha_user_holiday_no")
	public Long getHaUserHolidayNo() {
		return haUserHolidayNo;
	}

	/**
	 * @param haUserHolidayNo セットする haUserHolidayNo
	 */
	public void setHaUserHolidayNo(Long haUserHolidayNo) {
		this.haUserHolidayNo = haUserHolidayNo;
	}
}
