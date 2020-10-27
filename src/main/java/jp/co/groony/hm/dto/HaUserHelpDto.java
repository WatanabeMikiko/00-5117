/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 販促ユーザヘルプテーブルDTO
 * @author seo
 *
 */
@Bean(table="ha_user_help")
public class HaUserHelpDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 7419400518139661948L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * ヘルプ日
	 */
	private Timestamp helpDate;

	/**
	 * ヘルプ店舗コード
	 */
	private Integer helpOfficeCd;

	/**
	 * 販促ユーザID
	 */
	private String haUserId;

	/**
	 * 同日ヘルプ番号
	 */
	private Integer helpNo;

	/**
	 * ヘルプ開始時刻
	 */
	private Timestamp helpStartTime;

	/**
	 * ヘルプ終了時刻
	 */
	private Timestamp helpEndTime;

	/**
	 * 移動時間(分)
	 */
	private Integer transitMinutes;

	/**
	 * 同期日時
	 */
	private Timestamp syncKeyDate;

	/**
	 * 同期区分（同期済:0、要インサート:1、要アップデート:2、同期処理:3）
	 */
	private String syncKbn;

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

	/*-------------------------------------------*/
	/*-画面表示用								-*/
	/*-------------------------------------------*/

	/**
	 * オフィス名
	 */
	private String ofName;

	/**
	 * 表示用オフィス名
	 */
	private String ofNameDisp;

	/*-------------------------------------------*/
	/*-メソッド									-*/
	/*-------------------------------------------*/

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
	 * @return helpDate
	 */
	@Column("help_date")
	public Timestamp getHelpDate() {
		return helpDate;
	}

	/**
	 * @param helpDate 設定する helpDate
	 */
	public void setHelpDate(Timestamp helpDate) {
		this.helpDate = helpDate;
	}

	/**
	 * @return helpOfficeCd
	 */
	@Column("help_office_cd")
	public Integer getHelpOfficeCd() {
		return helpOfficeCd;
	}

	/**
	 * @param helpOfficeCd 設定する helpOfficeCd
	 */
	public void setHelpOfficeCd(Integer helpOfficeCd) {
		this.helpOfficeCd = helpOfficeCd;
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
	 * @return helpNo
	 */
	public Integer getHelpNo() {
		return helpNo;
	}

	/**
	 * @param helpNo 設定する helpNo
	 */
	public void setHelpNo(Integer helpNo) {
		this.helpNo = helpNo;
	}

	/**
	 * @return helpStartTime
	 */
	public Timestamp getHelpStartTime() {
		return helpStartTime;
	}

	/**
	 * @param helpStartTime 設定する helpStartTime
	 */
	public void setHelpStartTime(Timestamp helpStartTime) {
		this.helpStartTime = helpStartTime;
	}

	/**
	 * @return helpEndTime
	 */
	public Timestamp getHelpEndTime() {
		return helpEndTime;
	}

	/**
	 * @param helpEndTime 設定する helpEndTime
	 */
	public void setHelpEndTime(Timestamp helpEndTime) {
		this.helpEndTime = helpEndTime;
	}

	/**
	 * @return syncKeyDate
	 */
	@Column("sync_key_date")
	public Timestamp getSyncKeyDate() {
		return syncKeyDate;
	}

	/**
	 * @param syncKeyDate 設定する syncKeyDate
	 */
	public void setSyncKeyDate(Timestamp syncKeyDate) {
		this.syncKeyDate = syncKeyDate;
	}

	/**
	 * @return syncKbn
	 */
	@Column("sync_kbn")
	public String getSyncKbn() {
		return syncKbn;
	}

	/**
	 * @param syncKbn 設定する syncKbn
	 */
	public void setSyncKbn(String syncKbn) {
		this.syncKbn = syncKbn;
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

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName 設定する ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return ofNameDisp
	 */
	public String getOfNameDisp() {
		return ofNameDisp;
	}

	/**
	 * @param ofNameDisp 設定する ofNameDisp
	 */
	public void setOfNameDisp(String ofNameDisp) {
		this.ofNameDisp = ofNameDisp;
	}

	/**
	 * @return transitMinutes
	 */
	@Column("transit_minutes")
	public Integer getTransitMinutes() {
		return transitMinutes;
	}

	/**
	 * @param transitMinutes セットする transitMinutes
	 */
	public void setTransitMinutes(Integer transitMinutes) {
		this.transitMinutes = transitMinutes;
	}

}
