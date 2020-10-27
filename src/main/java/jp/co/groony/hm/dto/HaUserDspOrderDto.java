/**
 * 担当スタッフ表示順 Dto
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 担当スタッフ表示順 Dto
 * @author abe
 *
 */
@Bean(table="ha_user_dsp_order")
public class HaUserDspOrderDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -9152454227068233742L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * ユーザID
	 */
	private String haUserId;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * 表示順序
	 */
	private Integer dspOrder;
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
	 * ユーザ名(DB項目ではなく画面表示用)
	 */
	private String haUserName;
	/**
	 * 予約対応可能人数(DB項目ではなく画面表示用)
	 */
	private Integer reservationCapacity;
	/**
	 * 性別(DB項目ではなく画面表示用)
	 */
	private String haUserSex;

	/**
	 * 職種(DB項目ではなく画面表示用)
	 */
	private String haUserRoleName;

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
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return dspOrder
	 */
	@Column("dsp_order")
	public Integer getDspOrder() {
		return dspOrder;
	}

	/**
	 * @param dspOrder セットする dspOrder
	 */
	public void setDspOrder(Integer dspOrder) {
		this.dspOrder = dspOrder;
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
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return haUserName(DB項目ではなく画面表示用)
	 */
	@Column("ha_user_name")
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @param haUserName 設定する haUserName(DB項目ではなく画面表示用)
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	/**
	 * @return reservationCapacity(DB項目ではなく画面表示用)
	 */
	@Column("reservation_capacity")
	public Integer getReservationCapacity() {
		return reservationCapacity;
	}

	/**
	 * @param reservationCapacity 設定する reservationCapacity(DB項目ではなく画面表示用)
	 */
	public void setReservationCapacity(Integer reservationCapacity) {
		this.reservationCapacity = reservationCapacity;
	}

	/**
	 * @return haUserSex(DB項目ではなく画面表示用)
	 */
	@Column("ha_user_sex")
	public String getHaUserSex() {
		return haUserSex;
	}

	/**
	 * @param haUserSex 設定する haUserSex(DB項目ではなく画面表示用)
	 */
	public void setHaUserSex(String haUserSex) {
		this.haUserSex = haUserSex;
	}

	/**
	 * @return haUserRoleName
	 */
	public String getHaUserRoleName() {
		return haUserRoleName;
	}

	/**
	 * @param haUserRoleName セットする haUserRoleName
	 */
	public void setHaUserRoleName(String haUserRoleName) {
		this.haUserRoleName = haUserRoleName;
	}

}
