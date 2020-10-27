/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author T.Anzawa
 *
 */
@Bean(table="send_enq_control")
public class SendEnqControlDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7907544331833709048L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/	
	/**
	 * 
	 */
	private Integer enqNo;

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
	private String secSendStatus;

	/**
	 * 
	 */
	private String secRepKey;

	/**
	 * 
	 */
	private String secMailAddress;

	/**
	 * 
	 */
	private Timestamp secSendDatetime;
	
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
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * 
	 */
	private String secSendStatusName;

	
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
	 * @return enqNo
	 */
	@Column("enq_no")
	public Integer getEnqNo() {
		return enqNo;
	}

	/**
	 * @param enqNo 設定する enqNo
	 */
	public void setEnqNo(Integer enqNo) {
		this.enqNo = enqNo;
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
	 * @return sendStatus
	 */
	@Column("sec_send_status")
	public String getSecSendStatus() {
		return secSendStatus;
	}

	/**
	 * @param sendStatus 設定する sendStatus
	 */
	public void setSecSendStatus(String sendStatus) {
		this.secSendStatus = sendStatus;
	}

	/**
	 * @return secRepKey
	 */
	@Column("sec_rep_key")
	public String getSecRepKey() {
		return secRepKey;
	}

	/**
	 * @param secRepKey 設定する secRepKey
	 */
	public void setSecRepKey(String secRepKey) {
		this.secRepKey = secRepKey;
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

	public String getSecSendStatusName() {
		return secSendStatusName;
	}

	public void setSecSendStatusName(String secSendStatusName) {
		this.secSendStatusName = secSendStatusName;
	}

	@Column("sec_mail_address")
	public String getSecMailAddress() {
		return secMailAddress;
	}

	public void setSecMailAddress(String secMailAddress) {
		this.secMailAddress = secMailAddress;
	}

	@Column("sec_send_datetime")
	public Timestamp getSecSendDatetime() {
		return secSendDatetime;
	}

	public void setSecSendDatetime(Timestamp secSendDatetime) {
		this.secSendDatetime = secSendDatetime;
	}

}
