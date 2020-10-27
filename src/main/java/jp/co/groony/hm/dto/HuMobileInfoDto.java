/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * モバイルログインユーザ情報
 * @author shimajiri
 *
 */
@Bean(table="hu_mobile_info")
public class HuMobileInfoDto  implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4134120045959758963L;

/*-------------------------------*/
/* メンバ変数					 */
/*-------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 販促ユーザID
	 */
	private String haUserId;

	/**
	 * 端末ID
	 */
	private String hmiMobileNo;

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

/*-------------------------------*/
/* メソッド（setter・gettter）	 */
/*-------------------------------*/
	/**
	 * @author shimajiri
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @author shimajiri
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @author shimajiri
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @author shimajiri
	 * @param haUserId 設定する haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @author shimajiri
	 * @return hmiMobileNo
	 */
	@Column("hmi_mobile_no")
	public String getHmiMobileNo() {
		return hmiMobileNo;
	}

	/**
	 * @author shimajiri
	 * @param hmiMobileNo 設定する hmiMobileNo
	 */
	public void setHmiMobileNo(String hmiMobileNo) {
		this.hmiMobileNo = hmiMobileNo;
	}

	/**
	 * @author shimajiri
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @author shimajiri
	 * @param regUser 設定する regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @author shimajiri
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @author shimajiri
	 * @param regDate 設定する regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @author shimajiri
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @author shimajiri
	 * @param updUser 設定する updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @author shimajiri
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @author shimajiri
	 * @param updDate 設定する updDate
	 */
	public void setTimestamp(Timestamp updDate) {
		this.timestamp = updDate;
	}

}
