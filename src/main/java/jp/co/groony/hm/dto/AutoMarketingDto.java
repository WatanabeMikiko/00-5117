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
@Bean(table="auto_marketing")
public class AutoMarketingDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 8760393249206813602L;

	/**
	 *
	 */
	private Integer tenpoGroupNo;

	/**
	 *
	 */
	private Timestamp psmAutoMarketingPFrom;

	/**
	 *
	 */
	private Timestamp psmAutoMarketingPTo;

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
	private Integer syncNo;

	/**
	 *
	 */
	private Integer companyCd;

	/**
	 * @return companyCd
	 */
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
	 * @return psmAutoMarketingPFrom
	 */
	@Column("psm_auto_marketing_p_from")
	public Timestamp getPsmAutoMarketingPFrom() {
		return psmAutoMarketingPFrom;
	}

	/**
	 * @param psmAutoMarketingPFrom 設定する psmAutoMarketingPFrom
	 */
	public void setPsmAutoMarketingPFrom(Timestamp psmAutoMarketingPFrom) {
		this.psmAutoMarketingPFrom = psmAutoMarketingPFrom;
	}

	/**
	 * @return psmAutoMarketingPTo
	 */
	@Column("psm_auto_marketing_p_to")
	public Timestamp getPsmAutoMarketingPTo() {
		return psmAutoMarketingPTo;
	}

	/**
	 * @param psmAutoMarketingPTo 設定する psmAutoMarketingPTo
	 */
	public void setPsmAutoMarketingPTo(Timestamp psmAutoMarketingPTo) {
		this.psmAutoMarketingPTo = psmAutoMarketingPTo;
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
	 * @return syncNo
	 */
	@Column("sync_no")
	public Integer getSyncNo() {
		return syncNo;
	}

	/**
	 * @param syncNo 設定する syncNo
	 */
	public void setSyncNo(Integer syncNo) {
		this.syncNo = syncNo;
	}

}
