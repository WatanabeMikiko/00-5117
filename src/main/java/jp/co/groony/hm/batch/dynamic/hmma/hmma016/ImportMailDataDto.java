/**
 * 
 */
package jp.co.groony.hm.batch.dynamic.hmma.hmma016;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import javax.mail.internet.MimeMessage;


/**
 * インポートメール情報DTO
 * @author ootsubo
 *
 */
public class ImportMailDataDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 542392719181119662L;

	/**
	 * 日付時刻
	 */
	private Timestamp dateTime;
	
	/**
	 * 差出人アドレス
	 */
	private String fromAdd;
	
	/**
	 * 差出人名称
	 */
	private String fromName;
	
	/**
	 * 宛先(TO)アドレスリスト
	 */
	private List<String> toAddList;
	
	/**
	 * 宛先(TO)名称リスト
	 */
	private List<String> toNameList;
	
	/**
	 * 宛先(TO)情報リスト
	 */
	private List<String[]> toInfoList;
	
	/**
	 * 宛先(TO)情報リスト xml保存形式
	 */
	private List<String> toInfoXmlList;
	
	/**
	 * 宛先(CC)アドレスリスト
	 */
	private List<String> ccAddList;
	
	/**
	 * 宛先(CC)名称リスト
	 */
	private List<String> ccNameList;
	
	/**
	 * 宛先(CC)情報リスト
	 */
	private List<String[]> ccInfoList;
	
	/**
	 * 宛先(CC)情報リスト xml保存形式
	 */
	private List<String> ccInfoXmlList;
	
	/**
	 * 宛先(BCC)アドレスリスト
	 */
	private List<String> bccAddList;
	
	/**
	 * 宛先(BCC)名称リスト
	 */
	private List<String> bccNameList;
	
	/**
	 * 宛先(BCC)情報リスト
	 */
	private List<String[]> bccInfoList;
	
	/**
	 * 宛先(BCC)情報リスト xml保存形式
	 */
	private List<String> bccInfoXmlList;
	
	/**
	 * 件名
	 */
	private String subject;
	
	/**
	 * 本文(text)
	 */
	private String bodyText;
	
	/**
	 * 本文(html)
	 */
	private String bodyHtml;
	
	/**
	 * 担当者
	 */
	private String tantou;
	
	/**
	 * コメント
	 */
	private String comment;
	
	/**
	 * コンテンツタイプ(text or html)
	 */
	private String bodyContentType;
	
	/**
	 * MimeMessage
	 */
	private MimeMessage message;
	
	/**
	 * emlファイル名
	 */
	private String fileName;
	
	/**
	 * 受信/送信メール番号
	 */
	private Integer mdNo;
	
	/**
	 * メールデータ保存先フォルダ名
	 */
	private String storageFolderName;
	
	/**
	 * メールデータ保存先フォルダ内ファイル件数
	 */
	private Integer storageFolderCnt;

	/**
	 * @return bccAddList
	 */
	public List<String> getBccAddList() {
		return bccAddList;
	}

	/**
	 * @param bccAddList 設定する bccAddList
	 */
	public void setBccAddList(List<String> bccAddList) {
		this.bccAddList = bccAddList;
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

	/**
	 * @return bodyHtml
	 */
	public String getBodyHtml() {
		return bodyHtml;
	}

	/**
	 * @param bodyHtml 設定する bodyHtml
	 */
	public void setBodyHtml(String bodyHtml) {
		this.bodyHtml = bodyHtml;
	}

	/**
	 * @return bodyText
	 */
	public String getBodyText() {
		return bodyText;
	}

	/**
	 * @param bodyText 設定する bodyText
	 */
	public void setBodyText(String bodyText) {
		this.bodyText = bodyText;
	}

	/**
	 * @return ccAddList
	 */
	public List<String> getCcAddList() {
		return ccAddList;
	}

	/**
	 * @param ccAddList 設定する ccAddList
	 */
	public void setCcAddList(List<String> ccAddList) {
		this.ccAddList = ccAddList;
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
	 * @return comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * @param comment 設定する comment
	 */
	public void setComment(String comment) {
		this.comment = comment;
	}

	/**
	 * @return message
	 */
	public MimeMessage getMessage() {
		return message;
	}

	/**
	 * @param message 設定する message
	 */
	public void setMessage(MimeMessage message) {
		this.message = message;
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
	 * @return tantou
	 */
	public String getTantou() {
		return tantou;
	}

	/**
	 * @param tantou 設定する tantou
	 */
	public void setTantou(String tantou) {
		this.tantou = tantou;
	}

	/**
	 * @return toAddList
	 */
	public List<String> getToAddList() {
		return toAddList;
	}

	/**
	 * @param toAddList 設定する toAddList
	 */
	public void setToAddList(List<String> toAddList) {
		this.toAddList = toAddList;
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
	 * @return fromAdd
	 */
	public String getFromAdd() {
		return fromAdd;
	}

	/**
	 * @param fromAdd 設定する fromAdd
	 */
	public void setFromAdd(String fromAdd) {
		this.fromAdd = fromAdd;
	}

	/**
	 * @return fromName
	 */
	public String getFromName() {
		return fromName;
	}

	/**
	 * @param fromName 設定する fromName
	 */
	public void setFromName(String fromName) {
		this.fromName = fromName;
	}

	/**
	 * @return fileName
	 */
	public String getFileName() {
		return fileName;
	}

	/**
	 * @param fileName 設定する fileName
	 */
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	/**
	 * @return dateTime
	 */
	public Timestamp getDateTime() {
		return dateTime;
	}

	/**
	 * @param dateTime 設定する dateTime
	 */
	public void setDateTime(Timestamp dateTime) {
		this.dateTime = dateTime;
	}

	/**
	 * @return bccInfoList
	 */
	public List<String[]> getBccInfoList() {
		return bccInfoList;
	}

	/**
	 * @param bccInfoList 設定する bccInfoList
	 */
	public void setBccInfoList(List<String[]> bccInfoList) {
		this.bccInfoList = bccInfoList;
	}

	/**
	 * @return ccInfoList
	 */
	public List<String[]> getCcInfoList() {
		return ccInfoList;
	}

	/**
	 * @param ccInfoList 設定する ccInfoList
	 */
	public void setCcInfoList(List<String[]> ccInfoList) {
		this.ccInfoList = ccInfoList;
	}

	/**
	 * @return toInfoList
	 */
	public List<String[]> getToInfoList() {
		return toInfoList;
	}

	/**
	 * @param toInfoList 設定する toInfoList
	 */
	public void setToInfoList(List<String[]> toInfoList) {
		this.toInfoList = toInfoList;
	}

	/**
	 * @return bccInfoXmlList
	 */
	public List<String> getBccInfoXmlList() {
		return bccInfoXmlList;
	}

	/**
	 * @param bccInfoXmlList 設定する bccInfoXmlList
	 */
	public void setBccInfoXmlList(List<String> bccInfoXmlList) {
		this.bccInfoXmlList = bccInfoXmlList;
	}

	/**
	 * @return ccInfoXmlList
	 */
	public List<String> getCcInfoXmlList() {
		return ccInfoXmlList;
	}

	/**
	 * @param ccInfoXmlList 設定する ccInfoXmlList
	 */
	public void setCcInfoXmlList(List<String> ccInfoXmlList) {
		this.ccInfoXmlList = ccInfoXmlList;
	}

	/**
	 * @return toInfoXmlList
	 */
	public List<String> getToInfoXmlList() {
		return toInfoXmlList;
	}

	/**
	 * @param toInfoXmlList 設定する toInfoXmlList
	 */
	public void setToInfoXmlList(List<String> toInfoXmlList) {
		this.toInfoXmlList = toInfoXmlList;
	}

	/**
	 * @return mdNo
	 */
	public Integer getMdNo() {
		return mdNo;
	}

	/**
	 * @param mdNo 設定する mdNo
	 */
	public void setMdNo(Integer mdNo) {
		this.mdNo = mdNo;
	}

	/**
	 * @return storageFolderName
	 */
	public String getStorageFolderName() {
		return storageFolderName;
	}

	/**
	 * @param storageFolderName 設定する storageFolderName
	 */
	public void setStorageFolderName(String storageFolderName) {
		this.storageFolderName = storageFolderName;
	}

	/**
	 * @return storageFolderCnt
	 */
	public Integer getStorageFolderCnt() {
		return storageFolderCnt;
	}

	/**
	 * @param storageFolderCnt 設定する storageFolderCnt
	 */
	public void setStorageFolderCnt(Integer storageFolderCnt) {
		this.storageFolderCnt = storageFolderCnt;
	}
}
