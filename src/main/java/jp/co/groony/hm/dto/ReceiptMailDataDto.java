/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import jp.co.groony.util.GrDate;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 受信メールデータテーブルDTO
 * @author ootsubo
 *
 */
@Bean(table="receipt_mail_data")
public class ReceiptMailDataDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1025222219424789824L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * メール番号
	 */
	private Integer rmdNo;

	/**
	 * 受信日付
	 */
	private Timestamp rmdReceptDate;

	/**
	 * 件名
	 */
	private String rmdSubject;
	
	/**
	 * 件名(一定文字数で区切っていない)
	 */
	private String subjectFullLength;

	/**
	 * 差出人名
	 */
	private String rmdFromName;

	/**
	 * 差出人アドレス
	 */
	private String rmdFromAdd;

	/**
	 * ジョイントメールアプリ番号
	 */
	private Integer mpaNo;

	/**
	 * ジョイントメール状況番号
	 */
	private Integer mpsNo;

	/**
	 * ジョイントメールフォルダ番号
	 */
	private Integer mpfNo;

	/**
	 * ユーザID
	 */
	private String haUserId;

	/**
	 * 添付ファイル有無フラグ
	 */
	private boolean rmdAppendFlg;

	/**
	 * コメント
	 */
	private String rmdComment;
	
	/**
	 * コメント(表示用)
	 */
	private String rmdCommentDisp;

	/**
	 * 削除フラグ
	 */
	private boolean rmdDelFlg;

	/**
	 * 緊急フラグ
	 */
	private boolean rmdEmgFlg;
	
	/**
	 * メール情報を一意に識別するID
	 */
	private String rmdUid;
	
	/**
	 * 既読フラグ
	 */
	private boolean rmdReadedFlg;
	
	/**
	 * 物理削除予定フラグ
	 */
	private boolean rmdCompDelFlg;
	
	/**
	 * 開封確認要求フラグ
	 */
	private boolean rmdConfirmOpenFlg;
	
	/**
	 * 開封確認要求処理ステータス
	 */
	private String rmdConfirmOpenStatus;
	
	/**
	 * 開封確認返信先アドレス
	 */
	private String rmdConfirmOpenToAddress;
	
	/**
	 * オリジナルメッセージID
	 */
	private String rmdOriginalMessageId;
	
	/**
	 * 受信メールデータ保存先フォルダ名
	 */
	private String rmdStorageRecvName;
	
	/**
	 * ファイル作成時容量計算済みフラグ
	 */
	private boolean rmdCalcAddFlg;
	
	/**
	 * ファイル削除時容量計算済みフラグ
	 */
	private boolean rmdCalcDelFlg;
	
	/**
	 * ごみ箱から削除済みを示すフラグ
	 */
	private boolean rmdClearedFlg;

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
	
	// DB項目以外↓
	/**
	 * 日時(文字列)
	 */
	private String rmdReceptDateStr;
	
	/**
	 * 担当者名
	 */
	public String haUserName;
	
	/**
	 * 状況名称
	 */
	public String mpsName;
	
	/**
	 * ジョイントメール状況番号カラー
	 */
	private String mpsColor;
	
	/**
	 * 件名有無フラグ
	 */
	private boolean subjectFlg;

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
	 * @return rmdNo
	 */
	@Column("rmd_no")
	public Integer getRmdNo() {
		return rmdNo;
	}

	/**
	 * @param rmdNo 設定する rmdNo
	 */
	public void setRmdNo(Integer rmdNo) {
		this.rmdNo = rmdNo;
	}

	/**
	 * @return rmdReceptDate
	 */
	@Column("rmd_recept_date")
	public Timestamp getRmdReceptDate() {
		return rmdReceptDate;
	}

	/**
	 * @param rmdReceptDate 設定する rmdReceptDate
	 */
	public void setRmdReceptDate(Timestamp rmdReceptDate) {
		this.rmdReceptDate = rmdReceptDate;
	}

	/**
	 * @return rmdSubject
	 */
	@Column("rmd_subject")
	public String getRmdSubject() {
		return rmdSubject;
	}

	/**
	 * @param rmdSubject 設定する rmdSubject
	 */
	public void setRmdSubject(String rmdSubject) {
		this.rmdSubject = rmdSubject;
	}

	/**
	 * @return rmdFromName
	 */
	@Column("rmd_from_name")
	public String getRmdFromName() {
		return rmdFromName;
	}

	/**
	 * @param rmdFromName 設定する rmdFromName
	 */
	public void setRmdFromName(String rmdFromName) {
		this.rmdFromName = rmdFromName;
	}

	/**
	 * @return rmdFromAdd
	 */
	@Column("rmd_from_add")
	public String getRmdFromAdd() {
		return rmdFromAdd;
	}

	/**
	 * @param rmdFromAdd 設定する rmdFromAdd
	 */
	public void setRmdFromAdd(String rmdFromAdd) {
		this.rmdFromAdd = rmdFromAdd;
	}

	/**
	 * @return mpaNo
	 */
	@Column("mpa_no")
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
	 * @return mpsNo
	 */
	@Column("mps_no")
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
	 * @return mpfNo
	 */
	@Column("mpf_no")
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
	 * @return rmdAppendFlg
	 */
	@Column("rmd_append_flg")
	public boolean isRmdAppendFlg() {
		return rmdAppendFlg;
	}

	/**
	 * @param rmdAppendFlg 設定する rmdAppendFlg
	 */
	public void setRmdAppendFlg(boolean rmdAppendFlg) {
		this.rmdAppendFlg = rmdAppendFlg;
	}

	/**
	 * @return rmdComment
	 */
	@Column("rmd_comment")
	public String getRmdComment() {
		return rmdComment;
	}

	/**
	 * @param rmdComment 設定する rmdComment
	 */
	public void setRmdComment(String rmdComment) {
		this.rmdComment = rmdComment;
	}

	/**
	 * @return rmdDelFlg
	 */
	@Column("rmd_del_flg")
	public boolean isRmdDelFlg() {
		return rmdDelFlg;
	}

	/**
	 * @param rmdDelFlg 設定する rmdDelFlg
	 */
	public void setRmdDelFlg(boolean rmdDelFlg) {
		this.rmdDelFlg = rmdDelFlg;
	}

	/**
	 * @return rmdEmgFlg
	 */
	@Column("rmd_emg_flg")
	public boolean isRmdEmgFlg() {
		return rmdEmgFlg;
	}

	/**
	 * @param rmdEmgFlg 設定する rmdEmgFlg
	 */
	public void setRmdEmgFlg(boolean rmdEmgFlg) {
		this.rmdEmgFlg = rmdEmgFlg;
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
	 * @return rmdReceptDateStr
	 */
	public String getRmdReceptDateStr() {
		this.rmdReceptDateStr = 
			GrDate.timestampToStr( this.rmdReceptDate, "yyyy/MM/dd HH:mm" );
		return this.rmdReceptDateStr;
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
	 * @return rmdUid
	 */
	@Column("rmd_uid")
	public String getRmdUid() {
		return rmdUid;
	}

	/**
	 * @param rmdUid 設定する rmdUid
	 */
	public void setRmdUid(String rmdUid) {
		this.rmdUid = rmdUid;
	}

	/**
	 * @return rmdReadedFlg
	 */
	@Column("rmd_readed_flg")
	public boolean isRmdReadedFlg() {
		return rmdReadedFlg;
	}

	/**
	 * @param rmdReadedFlg 設定する rmdReadedFlg
	 */
	public void setRmdReadedFlg(boolean rmdReadedFlg) {
		this.rmdReadedFlg = rmdReadedFlg;
	}

	/**
	 * @return rmdCompDelFlg
	 */
	@Column("rmd_comp_del_flg")
	public boolean isRmdCompDelFlg() {
		return rmdCompDelFlg;
	}

	/**
	 * @param rmdCompDelFlg 設定する rmdCompDelFlg
	 */
	public void setRmdCompDelFlg(boolean rmdCompDelFlg) {
		this.rmdCompDelFlg = rmdCompDelFlg;
	}

	/**
	 * @return rmdCommentDisp
	 */
	public String getRmdCommentDisp() {
		return rmdCommentDisp;
	}

	/**
	 * @param rmdCommentDisp 設定する rmdCommentDisp
	 */
	public void setRmdCommentDisp(String rmdCommentDisp) {
		this.rmdCommentDisp = rmdCommentDisp;
	}

	/**
	 * @return rmdConfirmOpenFlg
	 */
	@Column("rmd_confirm_open_flg")
	public boolean isRmdConfirmOpenFlg() {
		return rmdConfirmOpenFlg;
	}

	/**
	 * @param rmdConfirmOpenFlg 設定する rmdConfirmOpenFlg
	 */
	public void setRmdConfirmOpenFlg(boolean rmdConfirmOpenFlg) {
		this.rmdConfirmOpenFlg = rmdConfirmOpenFlg;
	}

	/**
	 * @return rmdConfirmOpenStatus
	 */
	@Column("rmd_confirm_open_status")
	public String getRmdConfirmOpenStatus() {
		return rmdConfirmOpenStatus;
	}

	/**
	 * @param rmdConfirmOpenStatus 設定する rmdConfirmOpenStatus
	 */
	public void setRmdConfirmOpenStatus(String rmdConfirmOpenStatus) {
		this.rmdConfirmOpenStatus = rmdConfirmOpenStatus;
	}

	/**
	 * @return rmdConfirmOpenToAddress
	 */
	@Column("rmd_confirm_open_to_address")
	public String getRmdConfirmOpenToAddress() {
		return rmdConfirmOpenToAddress;
	}

	/**
	 * @param rmdConfirmOpenToAddress 設定する rmdConfirmOpenToAddress
	 */
	public void setRmdConfirmOpenToAddress(String rmdConfirmOpenToAddress) {
		this.rmdConfirmOpenToAddress = rmdConfirmOpenToAddress;
	}

	/**
	 * @return rmdOriginalMessageId
	 */
	@Column("rmd_original_message_id")
	public String getRmdOriginalMessageId() {
		return rmdOriginalMessageId;
	}

	/**
	 * @param rmdOriginalMessageId 設定する rmdOriginalMessageId
	 */
	public void setRmdOriginalMessageId(String rmdOriginalMessageId) {
		this.rmdOriginalMessageId = rmdOriginalMessageId;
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
	 * @return rmdStorageRecvName
	 */
	@Column("rmd_storage_recv_name")
	public String getRmdStorageRecvName() {
		return rmdStorageRecvName;
	}

	/**
	 * @param rmdStorageRecvName 設定する rmdStorageRecvName
	 */
	public void setRmdStorageRecvName(String rmdStorageRecvName) {
		this.rmdStorageRecvName = rmdStorageRecvName;
	}

	/**
	 * @return rmdCalcAddFlg
	 */
	@Column("rmd_calc_add_flg")
	public boolean isRmdCalcAddFlg() {
		return rmdCalcAddFlg;
	}

	/**
	 * @param rmdCalcAddFlg セットする rmdCalcAddFlg
	 */
	public void setRmdCalcAddFlg(boolean rmdCalcAddFlg) {
		this.rmdCalcAddFlg = rmdCalcAddFlg;
	}

	/**
	 * @return rmdCalcDelFlg
	 */
	@Column("rmd_calc_del_flg")
	public boolean isRmdCalcDelFlg() {
		return rmdCalcDelFlg;
	}

	/**
	 * @param rmdCalcDelFlg セットする rmdCalcDelFlg
	 */
	public void setRmdCalcDelFlg(boolean rmdCalcDelFlg) {
		this.rmdCalcDelFlg = rmdCalcDelFlg;
	}

	/**
	 * @return rmdClearedFlg
	 */
	@Column("rmd_cleared_flg")
	public boolean isRmdClearedFlg() {
		return rmdClearedFlg;
	}

	/**
	 * @param rmdClearedFlg セットする rmdClearedFlg
	 */
	public void setRmdClearedFlg(boolean rmdClearedFlg) {
		this.rmdClearedFlg = rmdClearedFlg;
	}
}
