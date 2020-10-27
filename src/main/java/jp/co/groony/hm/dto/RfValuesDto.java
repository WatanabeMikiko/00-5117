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
@Bean(table="rf_values")
public class RfValuesDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4299978424586279475L;

	/**
	 * 
	 */
	private Integer companyCd;

	/**
	 * 
	 */
	private Integer rfvR3;

	/**
	 * 
	 */
	private Integer rfvR2;

	/**
	 * 
	 */
	private Integer rfvR1;

	/**
	 * 
	 */
	private Integer rfvF3From;

	/**
	 * 
	 */
	private Integer rfvF3To;

	/**
	 * 
	 */
	private Integer rfvF2From;

	/**
	 * 
	 */
	private Integer rfvF2To;

	/**
	 * 
	 */
	private Integer rfvF1From;

	/**
	 * 
	 */
	private Integer rfvF1To;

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
	 * @return rfvR3
	 */
	@Column("rfv_r3")
	public Integer getRfvR3() {
		return rfvR3;
	}

	/**
	 * @param rfvR3 設定する rfvR3
	 */
	public void setRfvR3(Integer rfvR3) {
		this.rfvR3 = rfvR3;
	}

	/**
	 * @return rfvR2
	 */
	@Column("rfv_r2")
	public Integer getRfvR2() {
		return rfvR2;
	}

	/**
	 * @param rfvR2 設定する rfvR2
	 */
	public void setRfvR2(Integer rfvR2) {
		this.rfvR2 = rfvR2;
	}

	/**
	 * @return rfvR1
	 */
	@Column("rfv_r1")
	public Integer getRfvR1() {
		return rfvR1;
	}

	/**
	 * @param rfvR1 設定する rfvR1
	 */
	public void setRfvR1(Integer rfvR1) {
		this.rfvR1 = rfvR1;
	}

	/**
	 * @return rfvF3From
	 */
	@Column("rfv_f3_from")
	public Integer getRfvF3From() {
		return rfvF3From;
	}

	/**
	 * @param rfvF3From 設定する rfvF3From
	 */
	public void setRfvF3From(Integer rfvF3From) {
		this.rfvF3From = rfvF3From;
	}

	/**
	 * @return rfvF3To
	 */
	@Column("rfv_f3_to")
	public Integer getRfvF3To() {
		return rfvF3To;
	}

	/**
	 * @param rfvF3To 設定する rfvF3To
	 */
	public void setRfvF3To(Integer rfvF3To) {
		this.rfvF3To = rfvF3To;
	}

	/**
	 * @return rfvF2From
	 */
	@Column("rfv_f2_from")
	public Integer getRfvF2From() {
		return rfvF2From;
	}

	/**
	 * @param rfvF2From 設定する rfvF2From
	 */
	public void setRfvF2From(Integer rfvF2From) {
		this.rfvF2From = rfvF2From;
	}

	/**
	 * @return rfvF2To
	 */
	@Column("rfv_f2_to")
	public Integer getRfvF2To() {
		return rfvF2To;
	}

	/**
	 * @param rfvF2To 設定する rfvF2To
	 */
	public void setRfvF2To(Integer rfvF2To) {
		this.rfvF2To = rfvF2To;
	}

	/**
	 * @return rfvF1From
	 */
	@Column("rfv_f1_from")
	public Integer getRfvF1From() {
		return rfvF1From;
	}

	/**
	 * @param rfvF1From 設定する rfvF1From
	 */
	public void setRfvF1From(Integer rfvF1From) {
		this.rfvF1From = rfvF1From;
	}

	/**
	 * @return rfvF1To
	 */
	@Column("rfv_f1_to")
	public Integer getRfvF1To() {
		return rfvF1To;
	}

	/**
	 * @param rfvF1To 設定する rfvF1To
	 */
	public void setRfvF1To(Integer rfvF1To) {
		this.rfvF1To = rfvF1To;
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
	 * @return updDate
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
