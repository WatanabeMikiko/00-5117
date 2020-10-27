/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 配信メールエラー情報DTO
 * @author kakuta
 *
 */
@Bean(table="send_mail_error_info")
public class SendMailErrorInfoDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5831225114226193501L;
	
	/**
	 * 配信メールエラー情報番号
	 */
	private Integer smeiNo;
	/**
	 * 送信先メールアドレス
	 */
	private String mailAddress;
	/**
	 * メッセージID
	 */
	private String messageId;
	/**
	 * 配信ステータス情報
	 */
	private String deliveryStatusInfo;
	/**
	 * 配信サービス区分 0：その他のメール 1：メルマガ 2：アンケート 3:アフターフォローメール
	 */
	private String serviceKbn;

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
	 * @return smeiNo
	 */
	@Column("smei_no")
	public Integer getSmeiNo() {
		return smeiNo;
	}

	/**
	 * @param smeiNo セットする smeiNo
	 */
	public void setSmeiNo(Integer smeiNo) {
		this.smeiNo = smeiNo;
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
	 * @return deliveryStatusInfo
	 */
	@Column("delivery_status_info")
	public String getDeliveryStatusInfo() {
		return deliveryStatusInfo;
	}

	/**
	 * @param deliveryStatusInfo セットする deliveryStatusInfo
	 */
	public void setDeliveryStatusInfo(String deliveryStatusInfo) {
		this.deliveryStatusInfo = deliveryStatusInfo;
	}

	/**
	 * @return serviceKbn
	 */
	@Column("service_kbn")
	public String getServiceKbn() {
		return serviceKbn;
	}

	/**
	 * @param serviceKbn セットする serviceKbn
	 */
	public void setServiceKbn(String serviceKbn) {
		this.serviceKbn = serviceKbn;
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

