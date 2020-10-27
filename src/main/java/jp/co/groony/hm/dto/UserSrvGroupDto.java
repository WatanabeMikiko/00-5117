/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="user_srv_group")
public class UserSrvGroupDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7304571498731756355L;

	/**
	 * 
	 */
	private String haUserId;

	/**
	 * 
	 */
	private int companyCd;

	/**
	 * 
	 */
	private String srvGrpCd;

	/**
	 * 
	 */
	private Integer dispOrder;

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
	 * ユーザサービスのリスト 
	 */
	public List<UserServiceDto> userServiceItems;

	/**
	 * clone
	 */
	public UserSrvGroupDto clone() {
		UserSrvGroupDto dto = new UserSrvGroupDto();
		dto.setHaUserId(this.haUserId);
		dto.setCompanyCd(this.companyCd);
		dto.setSrvGrpCd(this.srvGrpCd);
		dto.setDispOrder(this.dispOrder);
		dto.setRegUser(this.regUser);
		dto.setRegDate(this.regDate);
		dto.setUpdUser(this.updUser);
		dto.setTimestamp(this.timestamp);
		
        //ユーザサービス
		List<UserServiceDto> srvList = new ArrayList<UserServiceDto>();
        for(UserServiceDto srvDto : (List<UserServiceDto>) this.userServiceItems)
        {
    		srvList.add(srvDto.clone());
        }
        dto.setUserServiceItems(srvList);
        
        return dto;
	}

	public int getCompanyCd() {
		return companyCd;
	}

	public void setCompanyCd(int companyCd) {
		this.companyCd = companyCd;
	}

	public Integer getDispOrder() {
		return dispOrder;
	}

	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
	}

	public String getHaUserId() {
		return haUserId;
	}

	public void setHaUserId(String userId) {
		haUserId = userId;
	}

	public Timestamp getRegDate() {
		return regDate;
	}

	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	public String getRegUser() {
		return regUser;
	}

	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	public String getSrvGrpCd() {
		return srvGrpCd;
	}

	public void setSrvGrpCd(String srvGrpCd) {
		this.srvGrpCd = srvGrpCd;
	}

	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	public String getUpdUser() {
		return updUser;
	}

	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	public List<UserServiceDto> getUserServiceItems() {
		return userServiceItems;
	}

	public void setUserServiceItems(List<UserServiceDto> userServiceItems) {
		this.userServiceItems = userServiceItems;
	}


}
