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
@Bean(table="kokyaku_group")
public class KokyakuGroupDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 7497910620396250288L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/	
	/**
	 * 
	 */
	public Integer kokyakuCd;

	/**
	 * 
	 */
	public Integer companyCd;

	/**
	 * 
	 */
	public Integer grpKokyakuCd;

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
	public void setPkey(Integer grpKokyakuCd){
			
		this.grpKokyakuCd = grpKokyakuCd;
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
	 * @return grpKokyakuCd
	 */
	@Column("grp_kokyaku_cd")
	public Integer getGrpKokyakuCd() {
		return grpKokyakuCd;
	}

	/**
	 * @param grpKokyakuCd 設定する grpKokyakuCd
	 */
	public void setGrpKokyakuCd(Integer grpKokyakuCd) {
		this.grpKokyakuCd = grpKokyakuCd;
	}

	/**
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd 設定する kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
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
	
	
}
