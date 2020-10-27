/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * ユーザグループ単位 メールアプリ参照権限TBL DTO
 * @author ootsubo
 *
 */
@Bean(table="mpa_user_group")
public class MpaUserGroupDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1297283862404799904L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	
	/**
	 * メールアカウントNo
	 */
	private Integer mpaNo;
	
	/**
	 * ユーザグループコード
	 */
	private Integer haUserGrpCd;
	
	/**
	 * 表示順序 
	 */
	private Integer dispOrder;
	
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
	 * @return mpaNo
	 */
	@Column("mpa_no")
	public Integer getMpaNo() {
		return mpaNo;
	}

	/**
	 * @param mpaNo セットする mpaNo
	 */
	public void setMpaNo(Integer mpaNo) {
		this.mpaNo = mpaNo;
	}

	/**
	 * @return haUserGrpCd
	 */
	@Column("ha_user_grp_cd")
	public Integer getHaUserGrpCd() {
		return haUserGrpCd;
	}

	/**
	 * @param haUserGrpCd セットする haUserGrpCd
	 */
	public void setHaUserGrpCd(Integer haUserGrpCd) {
		this.haUserGrpCd = haUserGrpCd;
	}

	/**
	 * @return dispOrder
	 */
	@Column("disp_order")
	public Integer getDispOrder() {
		return dispOrder;
	}

	/**
	 * @param dispOrder セットする dispOrder
	 */
	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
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

}
