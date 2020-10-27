/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 月別メルマガ送信数
 * @author h.ikemoto
 *
 */
@Bean(table="mgsm_send_count")
public class MgsmSendCountDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8135927903303341582L;

	/**
	 * 
	 */
	private int companyCd;

	/**
	 * 
	 */
	private String mgsmMonth;

	/**
	 * 
	 */
	private Integer mgsmCount;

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
	 * @return mgsmMonth
	 */
	@Column("mgsm_month")
	public String getMgsmMonth() {
		return mgsmMonth;
	}

	/**
	 * @param mgsmMonth 設定する mgsmMonth
	 */
	public void setMgsmMonth(String mgsmMonth) {
		this.mgsmMonth = mgsmMonth;
	}

	/**
	 * @return mgsmCount
	 */
	@Column("mgsm_count")
	public Integer getMgsmCount() {
		return mgsmCount;
	}

	/**
	 * @param mgsmCount 設定する mgsmCount
	 */
	public void setMgsmCount(Integer mgsmCount) {
		this.mgsmCount = mgsmCount;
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
