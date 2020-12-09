package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="ha_user_tenpo_group_dsp_order")
public class HaUserTenpoGroupDspOrderDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6760629026215053553L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗グループNo
	 */
	private Integer tenpoGroupNo;
	/**
	 * ユーザID
	 */
	private String haUserId;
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
	 * ユーザ名(DB項目以外)
	 */
	private String haUserName;

	/**
	 * 予約対応可能人数(DB項目以外)
	 */
	private Integer reservationCapacity;
	/**
	 * 性別(DB項目以外)
	 */
	private String haUserSex;

	/**
	 * 職種(DB項目以外)
	 */
	private String haUserRoleName;

	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	@Column("tenpo_group_no")
	public Integer getTenpoGroupNo() {
		return tenpoGroupNo;
	}

	public void setTenpoGroupNo(Integer tenpoGroupNo) {
		this.tenpoGroupNo = tenpoGroupNo;
	}

	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	@Column("dsp_order")
	public Integer getDspOrder() {
		return dspOrder;
	}

	public void setDspOrder(Integer dspOrder) {
		this.dspOrder = dspOrder;
	}

	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return haUserName
	 */
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @param haUserName セットする haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	/**
	 * @return reservationCapacity
	 */
	public Integer getReservationCapacity() {
		return reservationCapacity;
	}

	/**
	 * @param reservationCapacity セットする reservationCapacity
	 */
	public void setReservationCapacity(Integer reservationCapacity) {
		this.reservationCapacity = reservationCapacity;
	}

	/**
	 * @return haUserSex
	 */
	public String getHaUserSex() {
		return haUserSex;
	}

	/**
	 * @param haUserSex セットする haUserSex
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
