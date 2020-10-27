/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.Serializable;
import java.util.List;


/**
 * 蓄積メール情報DTO
 * @author ootsubo
 *
 */
public class MailInfoDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3235981329905233392L;

/*----------------------------------------------*/
/* 受信・送信共通項目							*/
/*----------------------------------------------*/
	/**
	 * 送受信日時 
	 */
	private String date;

	/**
	 * 宛先(TO)名
	 */
	private List<String> toNameList;
	
	/**
	 * 宛先(TO)アドレス
	 */
	private List<String> toAddressList;
	
	/**
	 * 宛先(TO)情報
	 */
	private List<String> toInfoList;
	
	/**
	 * 宛先(CC)名
	 */
	private List<String> ccNameList;
	
	/**
	 * 宛先(CC)アドレス
	 */
	private List<String> ccAddressList;
	
	/**
	 * 宛先(CC)情報
	 */
	private List<String> ccInfoList;
	
	/**
	 * 宛先(BCC)名
	 */
	private List<String> bccNameList;
	
	/**
	 * 宛先(BCC)アドレス
	 */
	private List<String> bccAddressList;
	
	/**
	 * 宛先(BCC)情報
	 */
	private List<String> bccInfoList;
	
	/**
	 * 差出人名
	 */
	private String sendName;
	
	/**
	 * 差出人アドレス
	 */
	private String sendAddress;
	
	/**
	 * 件名
	 */
	private String subject;
	
	/**
	 * 本文
	 */
	private String body;
	
	/**
	 * 本文部のコンテンツタイプ
	 */
	private String bodyContentType;
	
	/**
	 * 入力した宛先(TO)内容
	 */
	private String saveMailTo;
	
	/**
	 * 入力した宛先(CC)内容
	 */
	private String saveMailCc;
	
	/**
	 * 入力した宛先(BCC)内容
	 */
	private String saveMailBcc;
	
	/**
	 * コンストラクタ
	 *
	 */
	public MailInfoDto(){}
	
	/**
	 * コンストラクタ
	 * @param date
	 * @param toNameList
	 * @param sendName
	 * @param subject
	 * @param body
	 */
	public MailInfoDto
	( String date, 
			List<String> toInfoList, List<String> toAddressList, 
			List<String> ccInfoList, List<String> ccAddressList,
			List<String> bccInfoList, List<String> bccAddressList,
			String sendName, String sendAddress, String subject, String body, String bodyContentType ) {
		
		this.date = date;								// 日時
		this.toInfoList = toInfoList;					// 宛先(TO)情報リスト
		this.toAddressList = toAddressList;				// 宛先(TO)アドレスリスト
		this.ccInfoList = ccInfoList;					// 宛先(CC)情報リスト
		this.ccAddressList = ccAddressList;				// 宛先(CC)アドレスリスト
		this.bccInfoList = bccInfoList;					// 宛先(BCC)情報リスト
		this.bccAddressList = bccAddressList;			// 宛先(BCC)アドレスリスト
		this.sendName = sendName;						// 差出人名
		this.sendAddress = sendAddress;					// 差出人アドレス
		this.subject = subject;							// 件名
		this.body = body;								// 本文
		this.bodyContentType = bodyContentType;			// 本文部のコンテンツタイプ
	}
	
	/**
	 * コンストラクタ
	 * @param date
	 * @param toNameList
	 * @param sendName
	 * @param subject
	 * @param body
	 */
	public MailInfoDto
	( String date, 
			List<String> toInfoList, List<String> toAddressList, 
			List<String> ccInfoList, List<String> ccAddressList,
			List<String> bccInfoList, List<String> bccAddressList,
			String sendName, String sendAddress, String subject, String body, String bodyContentType,
			String saveMailTo, String saveMailCc, String saveMailBcc) {
		
		this.date = date;								// 日時
		this.toInfoList = toInfoList;					// 宛先(TO)情報リスト
		this.toAddressList = toAddressList;				// 宛先(TO)アドレスリスト
		this.ccInfoList = ccInfoList;					// 宛先(CC)情報リスト
		this.ccAddressList = ccAddressList;				// 宛先(CC)アドレスリスト
		this.bccInfoList = bccInfoList;					// 宛先(BCC)情報リスト
		this.bccAddressList = bccAddressList;			// 宛先(BCC)アドレスリスト
		this.sendName = sendName;						// 差出人名
		this.sendAddress = sendAddress;					// 差出人アドレス
		this.subject = subject;							// 件名
		this.body = body;								// 本文
		this.bodyContentType = bodyContentType;			// 本文部のコンテンツタイプ
		this.saveMailTo = saveMailTo;					// 保存メール情報の宛先(TO)
		this.saveMailCc = saveMailCc;					// 保存メール情報の宛先(CC)
		this.saveMailBcc = saveMailBcc;					// 保存メール情報の宛先(BCC)
	}

	/**
	 * @return body
	 */
	public String getBody() {
		return body;
	}

	/**
	 * @param body 設定する body
	 */
	public void setBody(String body) {
		this.body = body;
	}

	/**
	 * @return date
	 */
	public String getDate() {
		return date;
	}

	/**
	 * @param date 設定する date
	 */
	public void setDate(String date) {
		this.date = date;
	}

	/**
	 * @return sendName
	 */
	public String getSendName() {
		return sendName;
	}

	/**
	 * @param sendName 設定する sendName
	 */
	public void setSendName(String sendName) {
		this.sendName = sendName;
	}

	/**
	 * @return subject
	 */
	public String getSubject() {
		return subject;
	}

	/**
	 * @param subject 設定する subject
	 */
	public void setSubject(String subject) {
		this.subject = subject;
	}

	/**
	 * @return sendAddress
	 */
	public String getSendAddress() {
		return sendAddress;
	}

	/**
	 * @param sendAddress 設定する sendAddress
	 */
	public void setSendAddress(String sendAddress) {
		this.sendAddress = sendAddress;
	}

	/**
	 * @return toAddressList
	 */
	public List<String> getToAddressList() {
		return toAddressList;
	}

	/**
	 * @param toAddressList 設定する toAddressList
	 */
	public void setToAddressList(List<String> toAddressList) {
		this.toAddressList = toAddressList;
	}

	/**
	 * @return toInfoList
	 */
	public List<String> getToInfoList() {
		return toInfoList;
	}

	/**
	 * @param toInfoList 設定する toInfoList
	 */
	public void setToInfoList(List<String> toInfoList) {
		this.toInfoList = toInfoList;
	}

	/**
	 * @return toNameList
	 */
	public List<String> getToNameList() {
		return toNameList;
	}

	/**
	 * @param toNameList 設定する toNameList
	 */
	public void setToNameList(List<String> toNameList) {
		this.toNameList = toNameList;
	}

	/**
	 * @return bccAddressList
	 */
	public List<String> getBccAddressList() {
		return bccAddressList;
	}

	/**
	 * @param bccAddressList 設定する bccAddressList
	 */
	public void setBccAddressList(List<String> bccAddressList) {
		this.bccAddressList = bccAddressList;
	}

	/**
	 * @return bccInfoList
	 */
	public List<String> getBccInfoList() {
		return bccInfoList;
	}

	/**
	 * @param bccInfoList 設定する bccInfoList
	 */
	public void setBccInfoList(List<String> bccInfoList) {
		this.bccInfoList = bccInfoList;
	}

	/**
	 * @return bccNameList
	 */
	public List<String> getBccNameList() {
		return bccNameList;
	}

	/**
	 * @param bccNameList 設定する bccNameList
	 */
	public void setBccNameList(List<String> bccNameList) {
		this.bccNameList = bccNameList;
	}

	/**
	 * @return ccAddressList
	 */
	public List<String> getCcAddressList() {
		return ccAddressList;
	}

	/**
	 * @param ccAddressList 設定する ccAddressList
	 */
	public void setCcAddressList(List<String> ccAddressList) {
		this.ccAddressList = ccAddressList;
	}

	/**
	 * @return ccInfoList
	 */
	public List<String> getCcInfoList() {
		return ccInfoList;
	}

	/**
	 * @param ccInfoList 設定する ccInfoList
	 */
	public void setCcInfoList(List<String> ccInfoList) {
		this.ccInfoList = ccInfoList;
	}

	/**
	 * @return ccNameList
	 */
	public List<String> getCcNameList() {
		return ccNameList;
	}

	/**
	 * @param ccNameList 設定する ccNameList
	 */
	public void setCcNameList(List<String> ccNameList) {
		this.ccNameList = ccNameList;
	}

	/**
	 * @return saveMailBcc
	 */
	public String getSaveMailBcc() {
		return saveMailBcc;
	}

	/**
	 * @param saveMailBcc 設定する saveMailBcc
	 */
	public void setSaveMailBcc(String saveMailBcc) {
		this.saveMailBcc = saveMailBcc;
	}

	/**
	 * @return saveMailCc
	 */
	public String getSaveMailCc() {
		return saveMailCc;
	}

	/**
	 * @param saveMailCc 設定する saveMailCc
	 */
	public void setSaveMailCc(String saveMailCc) {
		this.saveMailCc = saveMailCc;
	}

	/**
	 * @return saveMailTo
	 */
	public String getSaveMailTo() {
		return saveMailTo;
	}

	/**
	 * @param saveMailTo 設定する saveMailTo
	 */
	public void setSaveMailTo(String saveMailTo) {
		this.saveMailTo = saveMailTo;
	}

	/**
	 * @return bodyContentType
	 */
	public String getBodyContentType() {
		return bodyContentType;
	}

	/**
	 * @param bodyContentType 設定する bodyContentType
	 */
	public void setBodyContentType(String bodyContentType) {
		this.bodyContentType = bodyContentType;
	}
}
