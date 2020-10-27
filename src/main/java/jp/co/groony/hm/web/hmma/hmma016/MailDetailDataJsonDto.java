/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.Serializable;
import java.util.List;


/**
 * メール内容情報 JSON形式項目 DTO
 * @author ootsubo
 *
 */
public class MailDetailDataJsonDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1136406950537700249L;

/*----------------------------------------------*/
/* 受信・送信共通項目							*/
/*----------------------------------------------*/
	/**
	 * メール番号
	 */
	private Integer mdNo;
	
	/**
	 * アカウント番号
	 */
	private Integer mpaNo;
	
	/**
	 * フォルダ番号
	 */
	private Integer mpfNo;
	
	/**
	 * 件名
	 */
	private String subject;
	
	/**
	 * 本文(整形前text)
	 */
	private String bodyTextBase;
	
	/**
	 * 本文(text)
	 */
	private String bodyText;
	
	/**
	 * 本文(html)
	 */
	private String bodyHtml;
	
	/**
	 * 差出人
	 */
	private String fromName;
	
	/**
	 * 差出人アドレス
	 */
	private String fromAdd;
	
	/**
	 * 宛先（TO）
	 */
	private String toInfoDisp;
	
	/**
	 * 宛先（CC）
	 */
	private String ccInfoDisp;
	
	/**
	 * 宛先（BCC）
	 */
	private String bccInfoDisp;
	
	/**
	 * 日時(文字列)
	 */
	private String mdDateStr;
	
	/**
	 * コメント
	 */
	private String comment;
	
	/**
	 * コメント（編集前）
	 */
	private String oldComment;
	
	/**
	 * 状況番号
	 */
	private String mpsNo;
	
	/**
	 * 状況名称
	 */
	private String mpsName;
	
	/**
	 * 状況表示クラス
	 */
	private String mpsDispClass;
	
	/**
	 * 緊急フラグ
	 */
	private boolean emgFlg;
	
	/**
	 * 担当者コード
	 */
	private String haUserId;
	
	/**
	 * 担当者名
	 */
	private String haUserName;
	
	/**
	 * 受信・送信データ判断フラグ
	 * (false：受信  true：送信)
	 */
	private boolean smdFlg;
	
	/**
	 * 更新日付
	 */
	private String mailDataUpdDate;
	
	/**
	 * 既読フラグ
	 */
	private boolean readedFlg;
	
	/**
	 * 添付ファイル有無フラグ
	 */
	private boolean appendFlg;
	
	/**
	 * 最終更新者
	 */
	private String dispUpdUser;
	
	/**
	 * 最終更新日付
	 */
	private String dispUpdDate;
	
	/**
	 * 開封確認メッセージ有無
	 */
	private String confirmOpenStatus ;
	
	/**
	 * 表示メッセージ
	 */
	private String dispMessage;
	
	/**
	 * 一覧中のインデックス
	 */
	private int mailDataIdx;
	
	/**
	 * メール内容ページ直リンク用URL
	 */
	private String directAccessUrl;
	
	/**
	 * htmlメール表示フラグ
	 */
	private boolean dispHtmlMail;
	
	/**
	 * 書式区分
	 */
	private String smdTxtFormat;
	
	/**
	 * 本文部のコンテンツタイプ
	 */
	private String bodyContentType;
	
	/**
	 * 添付ファイルファイル名リスト
	 */
	private List<String> attachFileNameList;
	
	/**
	 * htmlメール出力パス
	 */
	private String htmlMailSrc;
	
	/**
	 * メールデータ保存先フォルダ名
	 */
	private String storageFolderName;
	
	/**
	 * 対象のアドレスが顧客データとして登録されているかどうか
	 * true  : 既登録
	 * false : 未登録
	 */
	private boolean realizeKokyakuFlg;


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
	 * @return smdFlg
	 */
	public boolean isSmdFlg() {
		return smdFlg;
	}


	/**
	 * @param smdFlg 設定する smdFlg
	 */
	public void setSmdFlg(boolean smdFlg) {
		this.smdFlg = smdFlg;
	}


	/**
	 * @return mpaNo
	 */
	public Integer getMpaNo() {
		return mpaNo;
	}


	/**
	 * @param mpaNo 設定する mpaNo
	 */
	public void setMpaNo(Integer mpaNo) {
		this.mpaNo = mpaNo;
	}


	/**
	 * @return mpfNo
	 */
	public Integer getMpfNo() {
		return mpfNo;
	}


	/**
	 * @param mpfNo 設定する mpfNo
	 */
	public void setMpfNo(Integer mpfNo) {
		this.mpfNo = mpfNo;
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
	 * @return bccInfoDisp
	 */
	public String getBccInfoDisp() {
		return bccInfoDisp;
	}


	/**
	 * @param bccInfoDisp 設定する bccInfoDisp
	 */
	public void setBccInfoDisp(String bccInfoDisp) {
		this.bccInfoDisp = bccInfoDisp;
	}


	/**
	 * @return ccInfoDisp
	 */
	public String getCcInfoDisp() {
		return ccInfoDisp;
	}


	/**
	 * @param ccInfoDisp 設定する ccInfoDisp
	 */
	public void setCcInfoDisp(String ccInfoDisp) {
		this.ccInfoDisp = ccInfoDisp;
	}


	/**
	 * @return toInfoDisp
	 */
	public String getToInfoDisp() {
		return toInfoDisp;
	}


	/**
	 * @param toInfoDisp 設定する toInfoDisp
	 */
	public void setToInfoDisp(String toInfoDisp) {
		this.toInfoDisp = toInfoDisp;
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
	 * @return mdDateStr
	 */
	public String getMdDateStr() {
		return mdDateStr;
	}


	/**
	 * @param mdDateStr 設定する mdDateStr
	 */
	public void setMdDateStr(String mdDateStr) {
		this.mdDateStr = mdDateStr;
	}


	/**
	 * @return emgFlg
	 */
	public boolean getEmgFlg() {
		return emgFlg;
	}


	/**
	 * @param emgFlg 設定する emgFlg
	 */
	public void setEmgFlg(boolean emgFlg) {
		this.emgFlg = emgFlg;
	}


	/**
	 * @return haUserId
	 */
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
	 * @return mailDataUpdDate
	 */
	public String getMailDataUpdDate() {
		return mailDataUpdDate;
	}


	/**
	 * @param mailDataUpdDate 設定する mailDataUpdDate
	 */
	public void setMailDataUpdDate(String mailDataUpdDate) {
		this.mailDataUpdDate = mailDataUpdDate;
	}


	/**
	 * @return readedFlg
	 */
	public boolean isReadedFlg() {
		return readedFlg;
	}


	/**
	 * @param readedFlg 設定する readedFlg
	 */
	public void setReadedFlg(boolean readedFlg) {
		this.readedFlg = readedFlg;
	}


	/**
	 * @return mpsNo
	 */
	public String getMpsNo() {
		return mpsNo;
	}


	/**
	 * @param mpsNo 設定する mpsNo
	 */
	public void setMpsNo(String mpsNo) {
		this.mpsNo = mpsNo;
	}


	/**
	 * @return appendFlg
	 */
	public boolean isAppendFlg() {
		return appendFlg;
	}


	/**
	 * @param appendFlg 設定する appendFlg
	 */
	public void setAppendFlg(boolean appendFlg) {
		this.appendFlg = appendFlg;
	}


	/**
	 * @return dispUpdDate
	 */
	public String getDispUpdDate() {
		return dispUpdDate;
	}


	/**
	 * @param dispUpdDate 設定する dispUpdDate
	 */
	public void setDispUpdDate(String dispUpdDate) {
		this.dispUpdDate = dispUpdDate;
	}


	/**
	 * @return dispUpdUser
	 */
	public String getDispUpdUser() {
		return dispUpdUser;
	}


	/**
	 * @param dispUpdUser 設定する dispUpdUser
	 */
	public void setDispUpdUser(String dispUpdUser) {
		this.dispUpdUser = dispUpdUser;
	}


	/**
	 * @return body
	 */
	public String getBodyText() {
		return bodyText;
	}


	/**
	 * @param body 設定する body
	 */
	public void setBodyText(String bodyText) {
		this.bodyText = bodyText;
	}


	/**
	 * @return confirmOpenStatus
	 */
	public String getConfirmOpenStatus() {
		return confirmOpenStatus;
	}


	/**
	 * @param confirmOpenStatus 設定する confirmOpenStatus
	 */
	public void setConfirmOpenStatus(String confirmOpenStatus) {
		this.confirmOpenStatus = confirmOpenStatus;
	}


	/**
	 * @return dispMessage
	 */
	public String getDispMessage() {
		return dispMessage;
	}


	/**
	 * @param dispMessage 設定する dispMessage
	 */
	public void setDispMessage(String dispMessage) {
		this.dispMessage = dispMessage;
	}


	/**
	 * @return mpsNoClass
	 */
	public String getMpsDispClass() {
		return mpsDispClass;
	}


	/**
	 * @param mpsNoClass 設定する mpsNoClass
	 */
	public void setMpsDispClass(String mpsDispClass) {
		this.mpsDispClass = mpsDispClass;
	}


	/**
	 * @return mailDataIdx
	 */
	public int getMailDataIdx() {
		return mailDataIdx;
	}


	/**
	 * @param mailDataIdx 設定する mailDataIdx
	 */
	public void setMailDataIdx(int mailDataIdx) {
		this.mailDataIdx = mailDataIdx;
	}


	/**
	 * @return mpsName
	 */
	public String getMpsName() {
		return mpsName;
	}


	/**
	 * @param mpsName 設定する mpsName
	 */
	public void setMpsName(String mpsName) {
		this.mpsName = mpsName;
	}


	/**
	 * @return haUserName
	 */
	public String getHaUserName() {
		return haUserName;
	}


	/**
	 * @param haUserName 設定する haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}


	/**
	 * @return oldComment
	 */
	public String getOldComment() {
		return oldComment;
	}


	/**
	 * @param oldComment 設定する oldComment
	 */
	public void setOldComment(String oldComment) {
		this.oldComment = oldComment;
	}


	/**
	 * @return directAccessUrl
	 */
	public String getDirectAccessUrl() {
		return directAccessUrl;
	}


	/**
	 * @param directAccessUrl 設定する directAccessUrl
	 */
	public void setDirectAccessUrl(String directAccessUrl) {
		this.directAccessUrl = directAccessUrl;
	}


	/**
	 * @return dispHtmlMail
	 */
	public boolean isDispHtmlMail() {
		return dispHtmlMail;
	}


	/**
	 * @param dispHtmlMail 設定する dispHtmlMail
	 */
	public void setDispHtmlMail(boolean dispHtmlMail) {
		this.dispHtmlMail = dispHtmlMail;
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
	 * @return smdTxtFormat
	 */
	public String getSmdTxtFormat() {
		return smdTxtFormat;
	}


	/**
	 * @param smdTxtFormat 設定する smdTxtFormat
	 */
	public void setSmdTxtFormat(String smdTxtFormat) {
		this.smdTxtFormat = smdTxtFormat;
	}


	/**
	 * @return attachFileNameList
	 */
	public List<String> getAttachFileNameList() {
		return attachFileNameList;
	}


	/**
	 * @param attachFileNameList 設定する attachFileNameList
	 */
	public void setAttachFileNameList(List<String> attachFileNameList) {
		this.attachFileNameList = attachFileNameList;
	}


	/**
	 * @return htmlMailSrc
	 */
	public String getHtmlMailSrc() {
		return htmlMailSrc;
	}


	/**
	 * @param htmlMailSrc 設定する htmlMailSrc
	 */
	public void setHtmlMailSrc(String htmlMailSrc) {
		this.htmlMailSrc = htmlMailSrc;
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
	 * @return bodyTextBase
	 */
	public String getBodyTextBase() {
		return bodyTextBase;
	}


	/**
	 * @param bodyTextBase 設定する bodyTextBase
	 */
	public void setBodyTextBase(String bodyTextBase) {
		this.bodyTextBase = bodyTextBase;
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
	 * @return realizeKokyakuFlg
	 */
	public boolean isRealizeKokyakuFlg() {
		return realizeKokyakuFlg;
	}


	/**
	 * @param realizeKokyakuFlg セットする realizeKokyakuFlg
	 */
	public void setRealizeKokyakuFlg(boolean realizeKokyakuFlg) {
		this.realizeKokyakuFlg = realizeKokyakuFlg;
	}
}
