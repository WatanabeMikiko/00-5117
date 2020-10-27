/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * ジョイントメールでの画面表示設定TBL DTO
 * @author ootsubo
 *
 */
@Bean(table="mail_pro_disp_settings")
public class MailProDispSettingsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 626080680121382610L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * ユーザID
	 */
	private String haUserId;

	/**
	 * 日時表示フラグ
	 */
	private Boolean dispDateFlg;

	/**
	 * 状況表示フラグ
	 */
	private Boolean dispStatFlg;

	/**
	 * 緊急表示フラグ
	 */
	private Boolean dispEmgFlg;

	/**
	 * 添付有無表示フラグ
	 */
	private Boolean dispAppendFlg;

	/**
	 * 件名表示フラグ
	 */
	private Boolean dispSubjectFlg;

	/**
	 * 宛先/差出人名表示フラグ
	 */
	private Boolean dispNameFlg;

	/**
	 * 宛先/差出人アドレス表示フラグ
	 */
	private Boolean dispAddressFlg;

	/**
	 * 担当者表示フラグ
	 */
	private Boolean dispTantouFlg;

	/**
	 * 区分表示フラグ
	 */
	private Boolean dispKbnFlg;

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
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId 設定する haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return dispDateFlg
	 */
	@Column("disp_date_flg")
	public Boolean getDispDateFlg() {
		return dispDateFlg;
	}

	/**
	 * @param dispDateFlg 設定する dispDateFlg
	 */
	public void setDispDateFlg(Boolean dispDateFlg) {
		this.dispDateFlg = dispDateFlg;
	}

	/**
	 * @return dispStatFlg
	 */
	@Column("disp_stat_flg")
	public Boolean getDispStatFlg() {
		return dispStatFlg;
	}

	/**
	 * @param dispStatFlg 設定する dispStatFlg
	 */
	public void setDispStatFlg(Boolean dispStatFlg) {
		this.dispStatFlg = dispStatFlg;
	}

	/**
	 * @return dispEmgFlg
	 */
	@Column("disp_emg_flg")
	public Boolean getDispEmgFlg() {
		return dispEmgFlg;
	}

	/**
	 * @param dispEmgFlg 設定する dispEmgFlg
	 */
	public void setDispEmgFlg(Boolean dispEmgFlg) {
		this.dispEmgFlg = dispEmgFlg;
	}

	/**
	 * @return dispAppendFlg
	 */
	@Column("disp_append_flg")
	public Boolean getDispAppendFlg() {
		return dispAppendFlg;
	}

	/**
	 * @param dispAppendFlg 設定する dispAppendFlg
	 */
	public void setDispAppendFlg(Boolean dispAppendFlg) {
		this.dispAppendFlg = dispAppendFlg;
	}

	/**
	 * @return dispSubjectFlg
	 */
	@Column("disp_subject_flg")
	public Boolean getDispSubjectFlg() {
		return dispSubjectFlg;
	}

	/**
	 * @param dispSubjectFlg 設定する dispSubjectFlg
	 */
	public void setDispSubjectFlg(Boolean dispSubjectFlg) {
		this.dispSubjectFlg = dispSubjectFlg;
	}

	/**
	 * @return dispNameFlg
	 */
	@Column("disp_name_flg")
	public Boolean getDispNameFlg() {
		return dispNameFlg;
	}

	/**
	 * @param dispNameFlg 設定する dispNameFlg
	 */
	public void setDispNameFlg(Boolean dispNameFlg) {
		this.dispNameFlg = dispNameFlg;
	}

	/**
	 * @return dispAddressFlg
	 */
	@Column("disp_address_flg")
	public Boolean getDispAddressFlg() {
		return dispAddressFlg;
	}

	/**
	 * @param dispAddressFlg 設定する dispAddressFlg
	 */
	public void setDispAddressFlg(Boolean dispAddressFlg) {
		this.dispAddressFlg = dispAddressFlg;
	}

	/**
	 * @return dispTantouFlg
	 */
	@Column("disp_tantou_flg")
	public Boolean getDispTantouFlg() {
		return dispTantouFlg;
	}

	/**
	 * @param dispTantouFlg 設定する dispTantouFlg
	 */
	public void setDispTantouFlg(Boolean dispTantouFlg) {
		this.dispTantouFlg = dispTantouFlg;
	}

	/**
	 * @return dispKbnFlg
	 */
	@Column("disp_kbn_flg")
	public Boolean getDispKbnFlg() {
		return dispKbnFlg;
	}

	/**
	 * @param dispKbnFlg 設定する dispKbnFlg
	 */
	public void setDispKbnFlg(Boolean dispKbnFlg) {
		this.dispKbnFlg = dispKbnFlg;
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

}
