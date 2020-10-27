/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 手動設定クーポン対象者消費者種別TBL DTO
 * @author matsuda
 */
@Bean(table="coupon_target_consumer")
public class CouponTargetConsumerDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -2973088637684085806L;

	/**
	 *
	 */
	private int companyCd;

	/**
	 *
	 */
	private int mcCouponMastNo;

	/**
	 *
	 */
	private String ctcConsumerKbn;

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
	 * @return companyCd
	 */
	@Column("company_cd")
	public int getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(int companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return mcCouponMastNo
	 */
	@Column("mc_coupon_mast_no")
	public int getMcCouponMastNo() {
		return mcCouponMastNo;
	}

	/**
	 * @param mcCouponMastNo 設定する mcCouponMastNo
	 */
	public void setMcCouponMastNo(int mcCouponMastNo) {
		this.mcCouponMastNo = mcCouponMastNo;
	}

	/**
	 * @return ctcConsumerKbn
	 */
	@Column("ctc_consumer_kbn")
	public String getCtcConsumerKbn() {
		return ctcConsumerKbn;
	}

	/**
	 * @param ctcConsumerKbn 設定する ctcConsumerKbn
	 */
	public void setCtcConsumerKbn(String ctcConsumerKbn) {
		this.ctcConsumerKbn = ctcConsumerKbn;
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
