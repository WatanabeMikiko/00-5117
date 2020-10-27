/**
 * 
 */
package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * アフターフォローメール配信リストDTO
 * @author kakuta
 *
 */
@Bean(table="after_follow_mail_send")
public class AfterFollowMailSendDto {

	/**
	 * アフターフォローメール番号
	 */
	private Integer afmNo;
	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 送信ステータス（未送信、送信済、送信エラー）
	 */
	private String sendStatus;
	/**
	 * 送信先メールアドレス
	 */
	private String mailAddress;
	/**
	 * 送信日時
	 */
	private Timestamp sendDatetime;
	/**
	 * メッセージID
	 */
	private String messageId;
	/**
	 * 送信処理フラグ
	 */
	private boolean sendProc;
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
	 * 顧客名
	 */
	private String kyaName;

	/**
	 * パスワード
	 */
	private String kyaPass;

	/**
	 * @return afmNo
	 */
	@Column("afm_no")
	public Integer getAfmNo() {
		return afmNo;
	}

	/**
	 * @param afmNo セットする afmNo
	 */
	public void setAfmNo(Integer afmNo) {
		this.afmNo = afmNo;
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
	 * @return sendStatus
	 */
	@Column("send_status")
	public String getSendStatus() {
		return sendStatus;
	}

	/**
	 * @param sendStatus セットする sendStatus
	 */
	public void setSendStatus(String sendStatus) {
		this.sendStatus = sendStatus;
	}

	/**
	 * @return mailAddress
	 */
	@Column("mail_address")
	public String getMailAddress() {
		return mailAddress;
	}

	/**
	 * @param mailAddress セットする mailAddress
	 */
	public void setMailAddress(String mailAddress) {
		this.mailAddress = mailAddress;
	}

	/**
	 * @return sendDatetime
	 */
	@Column("send_datetime")
	public Timestamp getSendDatetime() {
		return sendDatetime;
	}

	/**
	 * @param sendDatetime セットする sendDatetime
	 */
	public void setSendDatetime(Timestamp sendDatetime) {
		this.sendDatetime = sendDatetime;
	}

	/**
	 * @return messageId
	 */
	@Column("message_id")
	public String getMessageId() {
		return messageId;
	}

	/**
	 * @param messageId セットする messageId
	 */
	public void setMessageId(String messageId) {
		this.messageId = messageId;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @param sendProc セットする sendProc
	 */
	public void setSendProc(boolean sendProc) {
		this.sendProc = sendProc;
	}

	/**
	 * @return sendProc
	 */
	public boolean isSendProc() {
		return sendProc;
	}

	/**
	 * @param kyaName セットする kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 * @return kyaName
	 */
	public String getKyaName() {
		return kyaName;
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
