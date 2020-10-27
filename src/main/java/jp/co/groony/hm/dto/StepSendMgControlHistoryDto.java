/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="step_send_mg_control_history")
public class StepSendMgControlHistoryDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 4334937453605181824L;
	/**
	 *
	 */
	private Integer stmgNo;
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
	private String stmcSendStatus;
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
	 *
	 */
	private String stmcMailAddress;
	/**
	 *
	 */
	private Timestamp stmcSendDatetime;
	/**
	 *
	 */
	private String stmcMessageId;
	/**
	 *
	 */
	private Boolean stmcSendProc;
	/**
	 *
	 */
	private Timestamp stmgSendDatetime;

	//以下、DB以外の項目

	/**
	 * 配信ステータス名
	 */
	private String stmcSendStatusName;

	/**
	 * 顧客名
	 */
	private String kyaName;

	/**
	 * 顧客区分
	 */
	private String kyaKbn;

	/**
	 * パスワード
	 */
	private String kyaPass;

	/**
	 * 削除フラグ
	 */
	private boolean stmcDelflg;

	/**
	 * ステップメールタイトル（切捨て）
	 */
	private String stmgCutTitleDsp;

	/**
	 * ステップメールタイトル
	 */
	private String stmgTitle;

	/**
	 * ステップ項目
	 */
	private Integer stmgStepItemCd;


	/**
	 * 特定商品名
	 */
	private String gdsGoodsName;

	/**
	 * 顧客メールアドレス
	 */
	private String kyaMailAddress;
	/**
	 * 送信元メールアドレス
	 */
	private String mgFromMadd;
	/**
	 * 送信元表示名
	 */
	private String mgFromName;


	/**
	 * @return stmgNo
	 */
	@Column("stmg_no")
	public Integer getStmgNo() {
		return stmgNo;
	}

	/**
	 * @param stmgNo セットする stmgNo
	 */
	public void setStmgNo(Integer stmgNo) {
		this.stmgNo = stmgNo;
	}

	/**
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd セットする kokyakuCd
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
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return stmcSendStatus
	 */
	@Column("stmc_send_status")
	public String getStmcSendStatus() {
		return stmcSendStatus;
	}

	/**
	 * @param stmcSendStatus セットする stmcSendStatus
	 */
	public void setStmcSendStatus(String stmcSendStatus) {
		this.stmcSendStatus = stmcSendStatus;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser セットする regUser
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
	 * @param regDate セットする regDate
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
	 * @param updUser セットする updUser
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
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return stmcMailAddress
	 */
	@Column("stmc_mail_address")
	public String getStmcMailAddress() {
		return stmcMailAddress;
	}

	/**
	 * @param stmcMailAddress セットする stmcMailAddress
	 */
	public void setStmcMailAddress(String stmcMailAddress) {
		this.stmcMailAddress = stmcMailAddress;
	}

	/**
	 * @return stmcSendDatetime
	 */
	@Column("stmc_send_datetime")
	public Timestamp getStmcSendDatetime() {
		return stmcSendDatetime;
	}

	/**
	 * @param stmcSendDatetime セットする stmcSendDatetime
	 */
	public void setStmcSendDatetime(Timestamp stmcSendDatetime) {
		this.stmcSendDatetime = stmcSendDatetime;
	}

	/**
	 * @return stmcMessageId
	 */
	@Column("stmc_message_id")
	public String getStmcMessageId() {
		return stmcMessageId;
	}

	/**
	 * @param stmcMessageId セットする stmcMessageId
	 */
	public void setStmcMessageId(String stmcMessageId) {
		this.stmcMessageId = stmcMessageId;
	}

	/**
	 * @return stmcSendProc
	 */
	@Column("stmc_send_proc")
	public Boolean getStmcSendProc() {
		return stmcSendProc;
	}

	/**
	 * @param stmcSendProc セットする stmcSendProc
	 */
	public void setStmcSendProc(Boolean stmcSendProc) {
		this.stmcSendProc = stmcSendProc;
	}

	/**
	 * @return stmgSendDatetime
	 */
	@Column("stmg_send_datetime")
	public Timestamp getStmgSendDatetime() {
		return stmgSendDatetime;
	}

	/**
	 * @param stmgSendDatetime セットする stmgSendDatetime
	 */
	public void setStmgSendDatetime(Timestamp stmgSendDatetime) {
		this.stmgSendDatetime = stmgSendDatetime;
	}

	/**
	 * @return stmcSendStatusName
	 */
	public String getStmcSendStatusName() {
		return stmcSendStatusName;
	}

	/**
	 * @param stmcSendStatusName セットする stmcSendStatusName
	 */
	public void setStmcSendStatusName(String stmcSendStatusName) {
		this.stmcSendStatusName = stmcSendStatusName;
	}

	/**
	 * @return kyaName
	 */
	public String getKyaName() {
		return kyaName;
	}

	/**
	 * @param kyaName セットする kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 * @return kyaKbn
	 */
	public String getKyaKbn() {
		return kyaKbn;
	}

	/**
	 * @param kyaKbn セットする kyaKbn
	 */
	public void setKyaKbn(String kyaKbn) {
		this.kyaKbn = kyaKbn;
	}

	/**
	 * @return stmcDelflg
	 */
	public boolean isStmcDelflg() {
		return stmcDelflg;
	}

	/**
	 * @param stmcDelflg セットする stmcDelflg
	 */
	public void setStmcDelflg(boolean stmcDelflg) {
		this.stmcDelflg = stmcDelflg;
	}

	/**
	 * @return stmgCutTitleDsp
	 */
	public String getStmgCutTitleDsp() {
		return stmgCutTitleDsp;
	}

	/**
	 * @param stmgCutTitleDsp セットする stmgCutTitleDsp
	 */
	public void setStmgCutTitleDsp(String stmgCutTitleDsp) {
		this.stmgCutTitleDsp = stmgCutTitleDsp;
	}

	/**
	 * @return stmgTitle
	 */
	public String getStmgTitle() {
		return stmgTitle;
	}

	/**
	 * @param stmgTitle セットする stmgTitle
	 */
	public void setStmgTitle(String stmgTitle) {
		this.stmgTitle = stmgTitle;
	}

	/**
	 * @return stmgStepItemCd
	 */
	public Integer getStmgStepItemCd() {
		return stmgStepItemCd;
	}

	/**
	 * @param stmgStepItemCd セットする stmgStepItemCd
	 */
	public void setStmgStepItemCd(Integer stmgStepItemCd) {
		this.stmgStepItemCd = stmgStepItemCd;
	}

	/**
	 * @return gdsGoodsName
	 */
	public String getGdsGoodsName() {
		return gdsGoodsName;
	}

	/**
	 * @param gdsGoodsName セットする gdsGoodsName
	 */
	public void setGdsGoodsName(String gdsGoodsName) {
		this.gdsGoodsName = gdsGoodsName;
	}

	/**
	 * @return kyaMailAddress
	 */
	public String getKyaMailAddress() {
		return kyaMailAddress;
	}

	/**
	 * @param kyaMailAddress セットする kyaMailAddress
	 */
	public void setKyaMailAddress(String kyaMailAddress) {
		this.kyaMailAddress = kyaMailAddress;
	}

	/**
	 * @return mgFromMadd
	 */
	public String getMgFromMadd() {
		return mgFromMadd;
	}

	/**
	 * @param mgFromMadd セットする mgFromMadd
	 */
	public void setMgFromMadd(String mgFromMadd) {
		this.mgFromMadd = mgFromMadd;
	}

	/**
	 * @return mgFromName
	 */
	public String getMgFromName() {
		return mgFromName;
	}

	/**
	 * @param mgFromName セットする mgFromName
	 */
	public void setMgFromName(String mgFromName) {
		this.mgFromName = mgFromName;
	}

	/**
	 * @param kyaPass セットする kyaPass
	 */
	public void setKyaPass(String kyaPass) {
		this.kyaPass = kyaPass;
	}

	/**
	 * @return kyaPass
	 */
	public String getKyaPass() {
		return kyaPass;
	}

}
