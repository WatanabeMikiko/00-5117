/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * メール区分テーブルDTO
 * @author Administrator
 *
 */
@Bean(table="mail_group")
public class MailGroupDto  implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 4759655938897886354L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/

	/**
	 * メールグループコード
	 */
	public Integer mailGrpCd;

	/**
	 * 会社コード
	 */
	public Integer companyCd;

	/**
	 * メールグループ名
	 */
	public String mailGrpMai;

	/**
	 * 表示順序
	 */
	public Integer dspOrder;

	/**
	 * 登録ユーザ
	 */
	public String regUser;

	/**
	 * 登録日付
	 */
	public Timestamp regDate;

	/**
	 * 更新ユーザ
	 */
	public String updUser;

	/**
	 * 更新日付
	 */
	public Timestamp timestamp;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	
	/**
	 * キー情報設定
	 */
	public void setPkey(Integer mailGrpCd){
			
		this.mailGrpCd = mailGrpCd;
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
	 * @return dspOrder
	 */
	@Column("dsp_order")
	public Integer getDspOrder() {
		return dspOrder;
	}

	/**
	 * @param dspOrder 設定する dspOrder
	 */
	public void setDspOrder(Integer dspOrder) {
		this.dspOrder = dspOrder;
	}

	/**
	 * @return mailGrpMai
	 */
	@Column("mail_grp_mai")
	public String getMailGrpMai() {
		return mailGrpMai;
	}

	/**
	 * @param mailGrpMai 設定する mailGrpMai
	 */
	public void setMailGrpMai(String mailGrpMai) {
		this.mailGrpMai = mailGrpMai;
	}

	/**
	 * @return mailGrpCd
	 */
	@Column("mail_grp_cd")
	public Integer getMailGrpCd() {
		return mailGrpCd;
	}

	/**
	 * @param mailGrpCd 設定する mailGrpCd
	 */
	public void setMailGrpCd(Integer mailGrpCd) {
		this.mailGrpCd = mailGrpCd;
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
