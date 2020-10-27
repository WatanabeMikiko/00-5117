/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author Administrator
 *
 */
@Bean(table="user_service")
public class UserServiceDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5291066499150478484L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 
	 */
	private String haUserId;

	/**
	 * 
	 */
	private Integer companyCd;

	/**
	 * 
	 */
	private String serviceCd;

	/**
	 * 
	 */
	private String srvGrpCd;

	/**
	 * 
	 */
	private boolean active;

	/**
	 * 
	 */
	private Integer usDispOrder;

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
	 * サービス名
	 */
	private String serviceName;

	/**
	 * @return hUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param hUserId 設定する hUserId
	 */
	public void setHaUserId(String hUserId) {
		haUserId = hUserId;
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
	 * @return serviceCd
	 */
	@Column("service_cd")
	public String getServiceCd() {
		return serviceCd;
	}

	/**
	 * @param serviceCd 設定する serviceCd
	 */
	public void setServiceCd(String serviceCd) {
		this.serviceCd = serviceCd;
	}

	/**
	 * @return srvGrpCd
	 */
	@Column("srv_grp_cd")
	public String getSrvGrpCd() {
		return srvGrpCd;
	}

	/**
	 * @param srvGrpCd 設定する srvGrpCd
	 */
	public void setSrvGrpCd(String srvGrpCd) {
		this.srvGrpCd = srvGrpCd;
	}

	/**
	 * @return active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param active 設定する active
	 */
	public void setActive(boolean active) {
		this.active = active;
	}


	public Integer getUsDispOrder() {
		return usDispOrder;
	}

	public void setUsDispOrder(Integer usDispOrder) {
		this.usDispOrder = usDispOrder;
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

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	/**
	 * clone
	 */
	public UserServiceDto clone() {
		UserServiceDto dto = new UserServiceDto();
		dto.setHaUserId(this.haUserId);
		dto.setCompanyCd(this.companyCd);
		dto.setServiceCd(this.serviceCd);
		dto.setSrvGrpCd(this.srvGrpCd);
		dto.setActive(this.active);
		dto.setUsDispOrder(this.usDispOrder);
		dto.setRegUser(this.regUser);
		dto.setRegDate(this.regDate);
		dto.setUpdUser(this.updUser);
		dto.setTimestamp(this.timestamp);
		dto.setServiceName(this.serviceName);
		return dto;
	}

}
