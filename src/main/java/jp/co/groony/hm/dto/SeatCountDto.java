/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author shimajiri
 *
 */
@Bean(table="seat_count")
public class SeatCountDto  implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5207855514735152227L;

	/**
	 * 座席コード
	 */
	private Integer scSeatCountCd;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 登録ユーザ
	 */
	private String regUser;

	/**
	 * 登録日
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
	 * 営業日
	 */
	private Date scOpenDate;

	/**
	 * 座席数
	 */
	private Integer scSeatCount;

	/**
	 * 指名無し枠数
	 */
	private Integer scNotNominateCapacity;

	/**
	 * 
	 */
	public void setSysInfo(String regUser,Timestamp regDate,String updUser,Timestamp timestamp){
		this.setRegUser(regUser);
		this.setRegDate(regDate);
		this.setUpdUser(updUser);
		this.setTimestamp(timestamp);
		
		
	}
	/**
	 * @return scSeatCountCd
	 */
	@Column("sc_seat_count_cd")
	public Integer getScSeatCountCd() {
		return scSeatCountCd;
	}

	/**
	 * @param scSeatCountCd 設定する scSeatCountCd
	 */
	public void setScSeatCountCd(Integer scSeatCountCd) {
		this.scSeatCountCd = scSeatCountCd;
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
	 * @return scOpenDate
	 */
	@Column("sc_open_date")
	public Date getScOpenDate() {
		return scOpenDate;
	}

	/**
	 * @param scOpenDate 設定する scOpenDate
	 */
	public void setScOpenDate(Date scOpenDate) {
		this.scOpenDate = scOpenDate;
	}

	/**
	 * @return scSeatCount
	 */
	@Column("sc_seat_count")
	public Integer getScSeatCount() {
		return scSeatCount;
	}

	/**
	 * @param scSeatCount 設定する scSeatCount
	 */
	public void setScSeatCount(Integer scSeatCount) {
		this.scSeatCount = scSeatCount;
	}

	/**
	 * @return scNotNominateCapacity
	 */
	@Column("sc_not_nominate_capacity")
	public Integer getScNotNominateCapacity() {
		return scNotNominateCapacity;
	}
	/**
	 * @param scNotNominateCapacity セットする scNotNominateCapacity
	 */
	public void setScNotNominateCapacity(Integer scNotNominateCapacity) {
		this.scNotNominateCapacity = scNotNominateCapacity;
	}

}
