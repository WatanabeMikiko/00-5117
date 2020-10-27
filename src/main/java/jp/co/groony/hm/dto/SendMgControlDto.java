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
@Bean(table="send_mg_control")
public class SendMgControlDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3880824039720256645L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/	
	/**
	 * 
	 */
	private Integer smgNo;

	/**
	 * 
	 */
	private Integer kokyakuCd;

	/**
	 * 
	 */
	private Integer companyCd;

	/**
	 * 
	 */
	private String smcSendStatus;

	/**
	 * 
	 */
	private String smcMailAddress;

	/**
	 * 
	 */
	private Timestamp smcSendDatetime;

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

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/	
	/**
	 * 送信ステータス名称
	 */
	private String smcSendStatusName;

	/**
	 * 削除フラグ
	 */
	private boolean smcDelflg;

	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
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
	 * @return smgNo
	 */
	@Column("smg_no")
	public Integer getSmgNo() {
		return smgNo;
	}

	/**
	 * @param smgNo 設定する smgNo
	 */
	public void setSmgNo(Integer smgNo) {
		this.smgNo = smgNo;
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
	 * @return smcSendStatus
	 */
	@Column("smc_send_status")
	public String getSmcSendStatus() {
		return smcSendStatus;
	}

	/**
	 * @param smcSendStatus 設定する smcSendStatus
	 */
	public void setSmcSendStatus(String smcSendStatus) {
		this.smcSendStatus = smcSendStatus;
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

	public String getSmcSendStatusName() {
		return smcSendStatusName;
	}

	public void setSmcSendStatusName(String smcSendStatusName) {
		this.smcSendStatusName = smcSendStatusName;
	}

	@Column("smc_mail_address")
	public String getSmcMailAddress() {
		return smcMailAddress;
	}

	public void setSmcMailAddress(String smcMailAddress) {
		this.smcMailAddress = smcMailAddress;
	}

	@Column("smc_send_datetime")
	public Timestamp getSmcSendDatetime() {
		return smcSendDatetime;
	}

	public void setSmcSendDatetime(Timestamp smcSendDatetime) {
		this.smcSendDatetime = smcSendDatetime;
	}

	/**
	 * @return smcDelflg
	 */
	public boolean isSmcDelflg() {
		return smcDelflg;
	}

	/**
	 * @param smcDelflg 設定する smcDelflg
	 */
	public void setSmcDelflg(boolean smcDelflg) {
		this.smcDelflg = smcDelflg;
	}

}
