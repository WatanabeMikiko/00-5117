/**
 * 
 */
package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * メール送信履歴DTO
 * 
 * @author kakuta
 *
 */
@Bean(table="send_mail_history")
public class SendMailHistoryDto {

	/**
	 * メール送信履歴番号
	 */
	private Integer smhNo;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 件名
	 */
	private String subject;
	/**
	 * 内容
	 */
	private String body;
	/**
	 * 宛先(TO)
	 */
	private String sendToList;
	/**
	 * 宛先(CC)
	 */
	private String sendCcList;
	/**
	 * 宛先(BCC)
	 */
	private String sendBccList;
	/**
	 * 送信者アドレス
	 */
	private String sendFrom;
	/**
	 * 送信者名
	 */
	private String sendName;
	/**
	 * 添付ファイルパスリスト
	 */
	private String attachFileList;
	/**
	 * envelope-from アドレス
	 */
	private String envelopeFrom;
	/**
	 * クラス名
	 */
	private String className;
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
	 * @return smhNo
	 */
	@Column("smh_no")
	public Integer getSmhNo() {
		return smhNo;
	}

	/**
	 * @param smhNo セットする smhNo
	 */
	public void setSmhNo(Integer smhNo) {
		this.smhNo = smhNo;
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
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return subject
	 */
	public String getSubject() {
		return subject;
	}

	/**
	 * @param subject セットする subject
	 */
	public void setSubject(String subject) {
		this.subject = subject;
	}

	/**
	 * @return body
	 */
	public String getBody() {
		return body;
	}

	/**
	 * @param body セットする body
	 */
	public void setBody(String body) {
		this.body = body;
	}

	/**
	 * @return sendToList
	 */
	@Column("send_to_list")
	public String getSendToList() {
		return sendToList;
	}

	/**
	 * @param sendToList セットする sendToList
	 */
	public void setSendToList(String sendToList) {
		this.sendToList = sendToList;
	}

	/**
	 * @return sendCcList
	 */
	@Column("send_cc_list")
	public String getSendCcList() {
		return sendCcList;
	}

	/**
	 * @param sendCcList セットする sendCcList
	 */
	public void setSendCcList(String sendCcList) {
		this.sendCcList = sendCcList;
	}

	/**
	 * @return sendBccList
	 */
	@Column("send_bcc_list")
	public String getSendBccList() {
		return sendBccList;
	}

	/**
	 * @param sendBccList セットする sendBccList
	 */
	public void setSendBccList(String sendBccList) {
		this.sendBccList = sendBccList;
	}

	/**
	 * @return sendFrom
	 */
	@Column("send_from")
	public String getSendFrom() {
		return sendFrom;
	}

	/**
	 * @param sendFrom セットする sendFrom
	 */
	public void setSendFrom(String sendFrom) {
		this.sendFrom = sendFrom;
	}

	/**
	 * @return sendName
	 */
	@Column("send_name")
	public String getSendName() {
		return sendName;
	}

	/**
	 * @param sendName セットする sendName
	 */
	public void setSendName(String sendName) {
		this.sendName = sendName;
	}

	/**
	 * @return attachFileList
	 */
	@Column("attach_file_list")
	public String getAttachFileList() {
		return attachFileList;
	}

	/**
	 * @param attachFileList セットする attachFileList
	 */
	public void setAttachFileList(String attachFileList) {
		this.attachFileList = attachFileList;
	}

	/**
	 * @return envelopeFrom
	 */
	@Column("envelope_from")
	public String getEnvelopeFrom() {
		return envelopeFrom;
	}

	/**
	 * @param envelopeFrom セットする envelopeFrom
	 */
	public void setEnvelopeFrom(String envelopeFrom) {
		this.envelopeFrom = envelopeFrom;
	}

	/**
	 * @return className
	 */
	@Column("class_name")
	public String getClassName() {
		return className;
	}

	/**
	 * @param className セットする className
	 */
	public void setClassName(String className) {
		this.className = className;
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

}
