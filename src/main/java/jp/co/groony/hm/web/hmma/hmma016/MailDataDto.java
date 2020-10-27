/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.Serializable;
import java.sql.Timestamp;

import jp.co.groony.util.GrDate;


/**
 * メール情報DTO
 * @author ootsubo
 *
 */
public class MailDataDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -596338381510301203L;

/*----------------------------------------------*/
/* 受信・送信共通項目							*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * メール番号
	 */
	private Integer mdNo;

	/**
	 * 日時
	 */
	private Timestamp mdDate;
	
	/**
	 * 日時(文字列)
	 */
	private String mdDateStr;

	/**
	 * 件名
	 */
	private String subject;
	
	/**
	 * 件名(一定文字数で区切っていない)
	 */
	private String subjectFullLength;
	
	/**
	 * 件名有無フラグ
	 */
	private boolean subjectFlg;

	/**
	 * 宛先／差出人名
	 */
	private String name;

	/**
	 * 宛先／差出人アドレス
	 */
	private String address;

	/**
	 * ジョイントメールアプリ番号
	 */
	private Integer mpaNo;

	/**
	 * ユーザID
	 */
	private String haUserId;
	
	/**
	 * ユーザ名称
	 */
	private String haUserName;

	/**
	 * 添付ファイル有無フラグ
	 */
	private boolean appendFlg;

	/**
	 * コメント
	 */
	private String comment;
	
	/**
	 * コメント(表示用)
	 */
	private String commentDisp;

	/**
	 * 削除フラグ
	 */
	private boolean delFlg;
	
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
	 * 画面入力用削除フラグ
	 */
	private boolean chkFlgInput;
	
	/**
	 * 受信・送信データ判断フラグ
	 * (false：受信  true：送信)
	 */
	private boolean smdFlg;
	
	/**
	 * フォルダ名称
	 */
	private String mpfName;
	
	/**
	 * 開封確認要求フラグ
	 */
	private boolean confirmOpenFlg;
	
	/**
	 * メールデータ保存先フォルダ名
	 */
	private String storageFolderName;
	
	/**
	 * メールデータ移動先フォルダ名
	 */
	private String storageFolderNameSrc;
	
	/**
	 * ジョイントメール状態番号
	 */
	private Integer mpsNo;
	
	/**
	 * ジョイントメール状態番号カラー
	 */
	private String mpsColor;
	
	/**
	 * ジョイントメール状態名称
	 */
	private String mpsName;

	/**
	 * 更新日付（文字列）
	 */
	private String timestampStrPrevUpd;
	

/*----------------------------------------------*/
/* 受信項目										*/
/*----------------------------------------------*/
	/**
	 * ジョイントメールフォルダ番号
	 */
	private Integer mpfNo;
	
	/**
	 * 緊急フラグ
	 */
	private boolean emgFlg;
	
	/**
	 * UID
	 */
	private String uid; 
	
	/**
	 * 既読フラグ
	 */
	private boolean readedFlg;
	
	/**
	 * 開封確認要求処理ステータス
	 */
	private String confirmOpenStatus;
	
	/**
	 * 開封確認返信先アドレス
	 */
	private String confirmOpenToAddress;
	
	/**
	 * オリジナルメッセージID
	 */
	private String originalMessageId;
	
	/**
	 * モバイルでの時間or日付表示
	 * @author shimajiri;2011/02/03
	 */
	private String mobileDateTimeStr;
/*----------------------------------------------*/
/* 送信項目										*/
/*----------------------------------------------*/

	
	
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
	 * @return companyCd
	 */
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
	 * @return delFlg
	 */
	public boolean isDelFlg() {
		return delFlg;
	}

	/**
	 * @param delFlg 設定する delFlg
	 */
	public void setDelFlg(boolean delFlg) {
		this.delFlg = delFlg;
	}

	/**
	 * @return emgFlg
	 */
	public boolean isEmgFlg() {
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
	 * @return mpsNo
	 */
	public Integer getMpsNo() {
		return mpsNo;
	}

	/**
	 * @param mpsNo 設定する mpsNo
	 */
	public void setMpsNo(Integer mpsNo) {
		this.mpsNo = mpsNo;
	}

	/**
	 * @return regDate
	 */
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
	 * @return timestamp
	 */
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
	 * @return mdDate
	 */
	public Timestamp getMdDate() {
		return mdDate;
	}

	/**
	 * @param mdDate 設定する mdDate
	 */
	public void setMdDate(Timestamp mdDate) {
		this.mdDate = mdDate;
	}

	/**
	 * @param address 設定する address
	 */
	public void setAddress(String address) {
		this.address = address;
	}

	/**
	 * @param name 設定する name
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return address
	 */
	public String getAddress() {
		return address;
	}

	/**
	 * @return name
	 */
	public String getName() {
		return name;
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
	 * @return chkFlgInput
	 */
	public boolean isChkFlgInput() {
		return chkFlgInput;
	}

	/**
	 * @param delFlgInput 設定する chkFlgInput
	 */
	public void setChkFlgInput(boolean chkFlgInput) {
		this.chkFlgInput = chkFlgInput;
	}

	/**
	 * @return mpsColor
	 */
	public String getMpsColor() {
		return mpsColor;
	}

	/**
	 * @param mpsColor 設定する mpsColor
	 */
	public void setMpsColor(String mpsColor) {
		this.mpsColor = mpsColor;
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
	 * @return mdDateStr
	 */
	public String getMdDateStr() {
		this.mdDateStr = 
			GrDate.timestampToStr( this.mdDate, "yyyy/MM/dd HH:mm" );
		return this.mdDateStr;
	}

	/**
	 * @param mdDateStr 設定する mdDateStr
	 */
	public void setMdDateStr(String mdDateStr) {
		this.mdDateStr = mdDateStr;
	}

	/**
	 * @return subjectFlg
	 */
	public boolean isSubjectFlg() {
		return subjectFlg;
	}

	/**
	 * @param subjectFlg 設定する subjectFlg
	 */
	public void setSubjectFlg(boolean subjectFlg) {
		this.subjectFlg = subjectFlg;
	}

	/**
	 * @return uid
	 */
	public String getUid() {
		return uid;
	}

	/**
	 * @param uid 設定する uid
	 */
	public void setUid(String uid) {
		this.uid = uid;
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
	 * @return mpfName
	 */
	public String getMpfName() {
		return mpfName;
	}

	/**
	 * @param mpfName 設定する mpfName
	 */
	public void setMpfName(String mpfName) {
		this.mpfName = mpfName;
	}

	/**
	 * @return commentDisp
	 */
	public String getCommentDisp() {
		return commentDisp;
	}

	/**
	 * @param commentDisp 設定する commentDisp
	 */
	public void setCommentDisp(String commentDisp) {
		this.commentDisp = commentDisp;
	}

	/**
	 * @return confirmOpenFlg
	 */
	public boolean isConfirmOpenFlg() {
		return confirmOpenFlg;
	}

	/**
	 * @param confirmOpenFlg 設定する confirmOpenFlg
	 */
	public void setConfirmOpenFlg(boolean confirmOpenFlg) {
		this.confirmOpenFlg = confirmOpenFlg;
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
	 * @return confirmOpenToAddress
	 */
	public String getConfirmOpenToAddress() {
		return confirmOpenToAddress;
	}

	/**
	 * @param confirmOpenToAddress 設定する confirmOpenToAddress
	 */
	public void setConfirmOpenToAddress(String confirmOpenToAddress) {
		this.confirmOpenToAddress = confirmOpenToAddress;
	}

	/**
	 * @return originalMessageId
	 */
	public String getOriginalMessageId() {
		return originalMessageId;
	}

	/**
	 * @param originalMessageId 設定する originalMessageId
	 */
	public void setOriginalMessageId(String originalMessageId) {
		this.originalMessageId = originalMessageId;
	}

	/**
	 * @return subjectFullLength
	 */
	public String getSubjectFullLength() {
		return subjectFullLength;
	}

	/**
	 * @param subjectFullLength 設定する subjectFullLength
	 */
	public void setSubjectFullLength(String subjectFullLength) {
		this.subjectFullLength = subjectFullLength;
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
	 * @return storageFolderNameSrc
	 */
	public String getStorageFolderNameSrc() {
		return storageFolderNameSrc;
	}

	/**
	 * @param storageFolderNameSrc 設定する storageFolderNameSrc
	 */
	public void setStorageFolderNameSrc(String storageFolderNameSrc) {
		this.storageFolderNameSrc = storageFolderNameSrc;
	}

	/**
	 * @return timestampStrPrevUpd
	 */
	public String getTimestampStrPrevUpd() {
		return timestampStrPrevUpd;
	}

	/**
	 * @param timestampStrPrevUpd 設定する timestampStrPrevUpd
	 */
	public void setTimestampStrPrevUpd(String timestampStrPrevUpd) {
		this.timestampStrPrevUpd = timestampStrPrevUpd;
	}

	/**
	 * @author shimajiri;2011/02/03
	 * @return mobileDateTimeStr
	 */
	public String getMobileDateTimeStr() {
		String today = GrDate.getSysDateTimeStr("yyyy/MM/dd");
		String mdDateStr = GrDate.timestampToStr( this.mdDate, "yyyy/MM/dd HH:mm" );
		if(mdDateStr.indexOf(today) >= 0){
			this.mobileDateTimeStr = mdDateStr.substring(11);
		}else{
			this.mobileDateTimeStr = mdDateStr.substring(0,11);
		}
		return mobileDateTimeStr;
	}

	/**
	 * @author shimajiri;2011/02/03
	 * @param mobileDateTimeStr セットする mobileDateTimeStr
	 */
	public void setMobileDateTimeStr(String mobileDateTimeStr) {
		this.mobileDateTimeStr = mobileDateTimeStr;
	}
	
}
