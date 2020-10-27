/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author shirokawa
 *
 */
@Bean(table="rfm_group")
public class RfmGroupDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5028676716837146959L;

	/**
	 * 
	 */
	private Integer companyCd;

	/**
	 * 
	 */
	private Integer rfgCd;

	/**
	 * 
	 */
	private Integer rfgRFrom;
	
	/**
	 * 
	 */
	private Integer rfgRTo;

	/**
	 * 
	 */
	private Integer rfgFFrom;

	/**
	 * 
	 */
	private Integer rfgFTo;

	/**
	 * 
	 */
	private Integer rfvFDays;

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
	 * 
	 */
	private Integer tenpoGroupNo;
	
	/**
	 * @return tenpoGroupNo
	 */
	@Column("tenpo_group_no")
	public Integer getTenpoGroupNo() {
		return tenpoGroupNo;
	}

	/**
	 * @param tenpoGroupNo 設定する tenpoGroupNo
	 */
	public void setTenpoGroupNo(Integer tenpoGroupNo) {
		this.tenpoGroupNo = tenpoGroupNo;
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
	 * @return rfgCd
	 */
	@Column("rfg_cd")
	public Integer getRfgCd() {
		return rfgCd;
	}

	/**
	 * @param rfgCd 設定する rfgCd
	 */
	public void setRfgCd(Integer rfgCd) {
		this.rfgCd = rfgCd;
	}

	/**
	 * @return rfgRFrom
	 */
	@Column("rfg_r_from")
	public Integer getRfgRFrom() {
		return rfgRFrom;
	}

	/**
	 * @param rfgRFrom 設定する rfgRFrom
	 */
	public void setRfgRFrom(Integer rfgRFrom) {
		this.rfgRFrom = rfgRFrom;
	}

	/**
	 * @return rfgRTo
	 */
	@Column("rfg_r_to")
	public Integer getRfgRTo() {
		return rfgRTo;
	}

	/**
	 * @param rfgRTo 設定する rfgRTo
	 */
	public void setRfgRTo(Integer rfgRTo) {
		this.rfgRTo = rfgRTo;
	}
	
	/**
	 * @return rfgFFrom
	 */
	@Column("rfg_f_from")
	public Integer getRfgFFrom() {
		return rfgFFrom;
	}

	/**
	 * @param rfgFFrom 設定する rfgFFrom
	 */
	public void setRfgFFrom(Integer rfgFFrom) {
		this.rfgFFrom = rfgFFrom;
	}

	/**
	 * @return rfgFTo
	 */
	@Column("rfg_f_to")
	public Integer getRfgFTo() {
		return rfgFTo;
	}

	/**
	 * @param rfgFTo 設定する rfgFTo
	 */
	public void setRfgFTo(Integer rfgFTo) {
		this.rfgFTo = rfgFTo;
	}

	/**
	 * @return rfvFDays
	 */
	@Column("rfv_f_days")
	public Integer getRfvFDays() {
		return rfvFDays;
	}

	/**
	 * @param rfvFDays 設定する rfvFDays
	 */
	public void setRfvFDays(Integer rfvFDays) {
		this.rfvFDays = rfvFDays;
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

}
