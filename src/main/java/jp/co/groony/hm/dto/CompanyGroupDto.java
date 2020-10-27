/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * グループ会社
 * @author matuda
 */
@Bean(table="company_group")
public class CompanyGroupDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -8067774267392002741L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/

	/**
	 *
	 */
	public Integer companyCd;

	/**
	 *
	 */
	public Integer grpCompanyCd;

	/**
	 *
	 */
	public String regUser;

	/**
	 *
	 */
	public Timestamp regDate;

	/**
	 *
	 */
	public String updUser;

	/**
	 *
	 */
	public Timestamp timestamp;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * キー情報設定
	 */
	public void setPkey(Integer grpCompanyCd){

		this.grpCompanyCd = grpCompanyCd;
	}

	/**
	 * システム設定
	 */
	public void setSysInfo(String regUser, Timestamp regDate, String updUser, Timestamp timestamp){

		//登録者
		if(null != regUser){
			this.regUser = regUser;
		}
		//登録日付
		if(null != regDate){
			this.regDate = regDate;
		}
		//更新者
		if(null != updUser){
			this.updUser = updUser;
		}
		//更新日付
		if(null != timestamp){
			this.timestamp = timestamp;
		}
	}

	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	@Column("grp_company_cd")
	public Integer getGrpCompanyCd() {
		return grpCompanyCd;
	}

	public void setGrpCompanyCd(Integer grpCompanyCd) {
		this.grpCompanyCd = grpCompanyCd;
	}

	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}




}
