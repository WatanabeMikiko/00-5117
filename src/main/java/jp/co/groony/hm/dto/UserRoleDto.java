/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="user_role")
public class UserRoleDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -721834572095034801L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer userRoleCd;
	/**
	 *
	 */
	private String userRoleName;
	/**
	 *
	 */
	private Boolean reservationDisp;
	/**
	 *
	 */
	private String regUser;
	/**
	 *
	 */
	private Timestamp regDate;
	/**
	 *
	 */
	private String updUser;
	/**
	 *
	 */
	private Timestamp timestamp;

	/**
	 * true 選択
	 */
	private boolean selectedFlg;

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
	 * @return userRoleCd
	 */
	@Column("user_role_cd")
	public Integer getUserRoleCd() {
		return userRoleCd;
	}

	/**
	 * @param userRoleCd セットする userRoleCd
	 */
	public void setUserRoleCd(Integer userRoleCd) {
		this.userRoleCd = userRoleCd;
	}

	/**
	 * @return userRoleName
	 */
	@Column("user_role_name")
	public String getUserRoleName() {
		return userRoleName;
	}

	/**
	 * @param userRoleName セットする userRoleName
	 */
	public void setUserRoleName(String userRoleName) {
		this.userRoleName = userRoleName;
	}

	/**
	 * @return reservationDisp
	 */
	@Column("reservation_disp")
	public Boolean isReservationDisp() {
		return reservationDisp;
	}

	/**
	 * @param reservationDisp セットする reservationDisp
	 */
	public void setReservationDisp(Boolean reservationDisp) {
		this.reservationDisp = reservationDisp;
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
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	public boolean isSelectedFlg() {
		return selectedFlg;
	}

	public void setSelectedFlg(boolean selectedFlg) {
		this.selectedFlg = selectedFlg;
	}


}
