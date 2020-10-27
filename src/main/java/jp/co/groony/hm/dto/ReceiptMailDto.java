/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * メール受信設定Dto
 * @author matuda
 *
 */
@Bean(table="receipt_mail")
public class ReceiptMailDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3194598637677205107L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/	
	/**
	 * 担当営業コード
	 */
	private String taEigyoCd;

	/**
	 * メール受信アプリ
	 */
	private String recMailApp;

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

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/	
	/**
	 * メール受信アプリ名称
	 */
	private String recMailAppName;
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
	 * @return taEigyoCd
	 */
	@Column("ta_eigyo_cd")
	public String getTaEigyoCd() {
		return taEigyoCd;
	}

	/**
	 * @param taEigyoCd 設定する taEigyoCd
	 */
	public void setTaEigyoCd(String taEigyoCd) {
		this.taEigyoCd = taEigyoCd;
	}

	/**
	 * @return recMailApp
	 */
	@Column("rec_mail_app")
	public String getRecMailApp() {
		return recMailApp;
	}

	/**
	 * @param recMailApp 設定する recMailApp
	 */
	public void setRecMailApp(String recMailApp) {
		this.recMailApp = recMailApp;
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


	public String getRecMailAppName() {
		return recMailAppName;
	}


	public void setRecMailAppName(String recMailAppName) {
		this.recMailAppName = recMailAppName;
	}


}
