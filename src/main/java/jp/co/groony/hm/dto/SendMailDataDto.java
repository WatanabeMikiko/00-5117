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
 * 送信メールデータテーブルDAO
 * @author ootsubo
 *
 */
@Bean(table="send_mail_data")
public class SendMailDataDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 6678671495393271826L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * メール番号
	 */
	private Integer smdNo;

	/**
	 * 送信日付
	 */
	private Timestamp smdSendDate;

	/**
	 * 件名
	 */
	private String smdSubject;
	
	/**
	 * 件名(一定文字数で区切っていない)
	 */
	private String subjectFullLength;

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
	private boolean smdAppendFlg;

	/**
	 * コメント
	 */
	private String smdComment;
	
	/**
	 * コメント(表示用)
	 */
	private String smdCommentDisp;

	/**
	 * 削除フラグ
	 */
	private boolean smdDelFlg;
	
	/**
	 * 物理削除予定フラグ
	 */
	private boolean smdCompDelFlg;
	
	/**
	 * 開封確認要求フラグ
	 */
	private boolean smdConfirmOpenFlg;
	
	/**
	 * 送信メールデータ保存先フォルダ名
	 */
	private String smdStorageSendName;
	
	/**
	 * ファイル作成時容量計算済みフラグ
	 */
	private boolean smdCalcAddFlg;
	
	/**
	 * ファイル削除時容量計算済みフラグ
	 */
	private boolean smdCalcDelFlg;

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
	private String smdSendDateStr;
	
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
	 * 宛先アドレス
	 */
	private String smdAdd;
	
	/**
	 * 宛先名
	 */
	private String smdName;
	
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
	 * @return smdNo
	 */
	@Column("smd_no")
	public Integer getSmdNo() {
		return smdNo;
	}

	/**
	 * @param smdNo 設定する smdNo
	 */
	public void setSmdNo(Integer smdNo) {
		this.smdNo = smdNo;
	}

	/**
	 * @return smdSendDate
	 */
	@Column("smd_send_date")
	public Timestamp getSmdSendDate() {
		return smdSendDate;
	}

	/**
	 * @param smdSendDate 設定する smdSendDate
	 */
	public void setSmdSendDate(Timestamp smdSendDate) {
		this.smdSendDate = smdSendDate;
	}

	/**
	 * @return smdSubject
	 */
	@Column("smd_subject")
	public String getSmdSubject() {
		return smdSubject;
	}

	/**
	 * @param smdSubject 設定する smdSubject
	 */
	public void setSmdSubject(String smdSubject) {
		this.smdSubject = smdSubject;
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
	 * @return smdAppendFlg
	 */
	@Column("smd_append_flg")
	public boolean isSmdAppendFlg() {
		return smdAppendFlg;
	}

	/**
	 * @param smdAppendFlg 設定する smdAppendFlg
	 */
	public void setSmdAppendFlg(boolean smdAppendFlg) {
		this.smdAppendFlg = smdAppendFlg;
	}

	/**
	 * @return smdComment
	 */
	@Column("smd_comment")
	public String getSmdComment() {
		return smdComment;
	}

	/**
	 * @param smdComment 設定する smdComment
	 */
	public void setSmdComment(String smdComment) {
		this.smdComment = smdComment;
	}

	/**
	 * @return smdDelFlg
	 */
	@Column("smd_del_flg")
	public boolean isSmdDelFlg() {
		return smdDelFlg;
	}

	/**
	 * @param smdDelFlg 設定する smdDelFlg
	 */
	public void setSmdDelFlg(boolean smdDelFlg) {
		this.smdDelFlg = smdDelFlg;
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
	 * @return smdSendDateStr
	 */
	public String getSmdSendDateStr() {
		this.smdSendDateStr = 
			GrDate.timestampToStr( this.smdSendDate, "yyyy/MM/dd HH:mm" );
		return this.smdSendDateStr;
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
	 * @return smdAdd
	 */
	public String getSmdAdd() {
		return smdAdd;
	}

	/**
	 * @param smdAdd 設定する smdAdd
	 */
	public void setSmdAdd(String smdAdd) {
		this.smdAdd = smdAdd;
	}

	/**
	 * @return smdName
	 */
	public String getSmdName() {
		return smdName;
	}

	/**
	 * @param smdName 設定する smdName
	 */
	public void setSmdName(String smdName) {
		this.smdName = smdName;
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
	 * @return smdCompDelFlg
	 */
	@Column("smd_comp_del_flg")
	public boolean isSmdCompDelFlg() {
		return smdCompDelFlg;
	}

	/**
	 * @param smdCompDelFlg 設定する smdCompDelFlg
	 */
	public void setSmdCompDelFlg(boolean smdCompDelFlg) {
		this.smdCompDelFlg = smdCompDelFlg;
	}

	/**
	 * @return smdCommentDisp
	 */
	public String getSmdCommentDisp() {
		return smdCommentDisp;
	}

	/**
	 * @param smdCommentDisp 設定する smdCommentDisp
	 */
	public void setSmdCommentDisp(String smdCommentDisp) {
		this.smdCommentDisp = smdCommentDisp;
	}

	/**
	 * @return smdConfirmOpenFlg
	 */
	@Column("smd_confirm_open_flg")
	public boolean isSmdConfirmOpenFlg() {
		return smdConfirmOpenFlg;
	}

	/**
	 * @param smdConfirmOpenFlg 設定する smdConfirmOpenFlg
	 */
	public void setSmdConfirmOpenFlg(boolean smdConfirmOpenFlg) {
		this.smdConfirmOpenFlg = smdConfirmOpenFlg;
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
	 * @return smdStorageRecvName
	 */
	@Column("smd_storage_send_name")
	public String getSmdStorageSendName() {
		return smdStorageSendName;
	}

	/**
	 * @param smdStorageRecvName 設定する smdStorageRecvName
	 */
	public void setSmdStorageSendName(String smdStorageSendName) {
		this.smdStorageSendName = smdStorageSendName;
	}

	/**
	 * @return smdCalcAddFlg
	 */
	@Column("smd_calc_add_flg")
	public boolean isSmdCalcAddFlg() {
		return smdCalcAddFlg;
	}

	/**
	 * @param smdCalcAddFlg セットする smdCalcAddFlg
	 */
	public void setSmdCalcAddFlg(boolean smdCalcAddFlg) {
		this.smdCalcAddFlg = smdCalcAddFlg;
	}

	/**
	 * @return smdCalcDelFlg
	 */
	@Column("smd_calc_del_flg")
	public boolean isSmdCalcDelFlg() {
		return smdCalcDelFlg;
	}

	/**
	 * @param smdCalcDelFlg セットする smdCalcDelFlg
	 */
	public void setSmdCalcDelFlg(boolean smdCalcDelFlg) {
		this.smdCalcDelFlg = smdCalcDelFlg;
	}
}
