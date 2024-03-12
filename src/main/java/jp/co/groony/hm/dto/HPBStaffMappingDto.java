/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * HPBスタッフマッピングテーブルDTO
 * 
 * @author amit
 *
 */
@Bean(table = "hpb_staff_mapping")
public class HPBStaffMappingDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4833298056533380096L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * ユーザID
	 */
	private String haUserId;

	/**
	 * HPBユーザID
	 */
	private String hpbStaffId;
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

	@Override
	public HPBStaffMappingDto clone() {

		HPBStaffMappingDto cloneDto = new HPBStaffMappingDto();
		cloneDto.companyCd = this.companyCd;
		cloneDto.officeCd = this.officeCd;
		cloneDto.haUserId = this.haUserId;
		cloneDto.hpbStaffId = this.hpbStaffId;
		cloneDto.regUser = this.regUser;
		cloneDto.regDate = this.regDate;
		cloneDto.updUser = this.updUser;
		cloneDto.timestamp = this.timestamp;
		return cloneDto;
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
	 * @param companyCd 設定する companyCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return companyCd
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return companyCd
	 */
	@Column("hpb_staff_id")
	public String getHpbStaffId() {
		return this.hpbStaffId;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setHpbStaffId(String hpbStaffId) {
		this.hpbStaffId = hpbStaffId;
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
