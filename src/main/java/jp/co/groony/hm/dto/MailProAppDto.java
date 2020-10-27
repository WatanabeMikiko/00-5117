/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * メールPROアプリテーブルDTO
 * @author ootsubo
 *
 */
@Bean(table="mail_pro_app")
public class MailProAppDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6868075012671188770L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * ジョイントメールアプリ番号
	 */
	private Integer mpaNo;

	/**
	 * ジョイントメールアプリ名
	 */
	private String mpaName;

	/**
	 * メールアドレス
	 */
	private String mpaMailAddress;
	
	/**
	 * メールアカウント
	 */
	private String mpaAccount;
	
	/**
	 * メールパスワード
	 */
	private String mpaPassword;
	
	/**
	 * SMTP認証アカウント
	 */
	private String smtpAccount;
	
	/**
	 * SMTP認証パスワード
	 */
	private String smtpPassword;
	
	/**
	 * SMTPサーバ名
	 */
	private String smtpServer;
	
	/**
	 * POP3サーバ名
	 */
	private String pop3Server;
	
	/**
	 * smtp認証の有無
	 */
	private boolean smtpAuth;
	
	/**
	 * SMTPポート
	 */
	private String smtpPort;
	
	/**
	 * POP3ポート
	 */
	private String pop3Port;
	
	/**
	 * SSLによる送信フラグ
	 */
	private boolean smtpsFlg;
	
	/**
	 * SSLによる受信フラグ
	 */
	private boolean pop3sFlg;
	
	/**
	 * 受信サーバにメールを保持するかどうかの判断フラグ
	 */
	private boolean saveRecMail;
	
	/**
	 * 最終メール受信日時
	 */
	private Timestamp mpaLatestReceive;
	
	/**
	 * 指定期間経過後に
	 * 受信サーバからメール削除フラグ
	 */
	private boolean mpaTermDeleteFlg;
	
	/**
	 * 受信後にサーバから削除する期間日数
	 */
	private Integer mpaTermDeleteDays;
	
	/**
	 * ごみ箱からメールを削除した場合、
	 * メールサーバからもメールを削除するフラグ
	 */
	private boolean mpaCompleteDeleteFlg;
	
	/**
	 * 最後に受信したメールのメールBOX内のインデックス
	 */
	private Integer mpaLatestRecIdx;
	
	/**
	 * 最後に受信したメールのUID
	 */
	private String mpaLatestRecUid;
	
	/**
	 * 署名番号
	 */
	private Integer smsNo;

	/**
	 * 登録ユーザ
	 */
	private String regUser;
	
	/**
	 * 論理削除フラグ
	 */
	private boolean mpaCompDelFlg;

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
	
/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/
	/**
	 * フォルダリスト(行)
	 */
	private List<MailProFolderRowDto> mpfRowItems;
	
	/**
	 * 表示順序
	 */
	private Integer mpaDispOrder;
	
	/**
	 * アカウント名(文字数カット)
	 */
	private String mpaNameLengthCut;
	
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
	 * @return mpaName
	 */
	@Column("mpa_name")
	public String getMpaName() {
		return mpaName;
	}

	/**
	 * @param mpaName 設定する mpaName
	 */
	public void setMpaName(String mpaName) {
		this.mpaName = mpaName;
	}

	/**
	 * @return mpaMailAddress
	 */
	@Column("mpa_mail_address")
	public String getMpaMailAddress() {
		return mpaMailAddress;
	}

	/**
	 * @param mpaMailAddress 設定する mpaMailAddress
	 */
	public void setMpaMailAddress(String mpaMailAddress) {
		this.mpaMailAddress = mpaMailAddress;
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
	 * @return mpaAccount
	 */
	@Column("mpa_account")
	public String getMpaAccount() {
		return mpaAccount;
	}

	/**
	 * @param mpaAccount 設定する mpaAccount
	 */
	public void setMpaAccount(String mpaAccount) {
		this.mpaAccount = mpaAccount;
	}

	/**
	 * @return mpaPassword
	 */
	@Column("mpa_password")
	public String getMpaPassword() {
		return mpaPassword;
	}

	/**
	 * @param mpaPassword 設定する mpaPassword
	 */
	public void setMpaPassword(String mpaPassword) {
		this.mpaPassword = mpaPassword;
	}

	/**
	 * @return pop3Server
	 */
	@Column("pop3_server")
	public String getPop3Server() {
		return pop3Server;
	}

	/**
	 * @param pop3Server 設定する pop3Server
	 */
	public void setPop3Server(String pop3Server) {
		this.pop3Server = pop3Server;
	}

	/**
	 * @return smtpServer
	 */
	@Column("smtp_server")
	public String getSmtpServer() {
		return smtpServer;
	}

	/**
	 * @param smtpServer 設定する smtpServer
	 */
	public void setSmtpServer(String smtpServer) {
		this.smtpServer = smtpServer;
	}

	/**
	 * @return smtpAuth
	 */
	@Column("smtp_auth")
	public boolean isSmtpAuth() {
		return smtpAuth;
	}

	/**
	 * @param smtpAuth 設定する smtpAuth
	 */
	public void setSmtpAuth(boolean smtpAuth) {
		this.smtpAuth = smtpAuth;
	}

	/**
	 * @return smtpAccount
	 */
	@Column("smtp_account")
	public String getSmtpAccount() {
		return smtpAccount;
	}

	/**
	 * @param smtpAccount 設定する smtpAccount
	 */
	public void setSmtpAccount(String smtpAccount) {
		this.smtpAccount = smtpAccount;
	}

	/**
	 * @return smtpPassword
	 */
	@Column("smtp_password")
	public String getSmtpPassword() {
		return smtpPassword;
	}

	/**
	 * @param smtpPassword 設定する smtpPassword
	 */
	public void setSmtpPassword(String smtpPassword) {
		this.smtpPassword = smtpPassword;
	}

	/**
	 * @return saveRecMail
	 */
	public boolean isSaveRecMail() {
		return saveRecMail;
	}

	/**
	 * @param saveRecMail 設定する saveRecMail
	 */
	public void setSaveRecMail(boolean saveRecMail) {
		this.saveRecMail = saveRecMail;
	}

	/**
	 * @return mpaLatestReceive
	 */
	@Column("mpa_latest_receive")
	public Timestamp getMpaLatestReceive() {
		return mpaLatestReceive;
	}

	/**
	 * @param mpaLatestReceive 設定する mpaLatestReceive
	 */
	public void setMpaLatestReceive(Timestamp mpaLatestReceive) {
		this.mpaLatestReceive = mpaLatestReceive;
	}

	/**
	 * @return mpaTermDeleteFlg
	 */
	@Column("mpa_term_delete_flg")
	public boolean isMpaTermDeleteFlg() {
		return mpaTermDeleteFlg;
	}

	/**
	 * @param mpaTermDeleteFlg 設定する mpaTermDeleteFlg
	 */
	public void setMpaTermDeleteFlg(boolean mpaTermDeleteFlg) {
		this.mpaTermDeleteFlg = mpaTermDeleteFlg;
	}

	/**
	 * @return mpaTermDeleteDays
	 */
	@Column("mpa_term_delete_days")
	public Integer getMpaTermDeleteDays() {
		return mpaTermDeleteDays;
	}

	/**
	 * @param mpaTermDeleteDays 設定する mpaTermDeleteDays
	 */
	public void setMpaTermDeleteDays(Integer mpaTermDeleteDays) {
		this.mpaTermDeleteDays = mpaTermDeleteDays;
	}

	/**
	 * @return mpaCompleteDeleteFlg
	 */
	@Column("mpa_complete_delete_flg")
	public boolean isMpaCompleteDeleteFlg() {
		return mpaCompleteDeleteFlg;
	}

	/**
	 * @param mpaCompleteDeleteFlg 設定する mpaCompleteDeleteFlg
	 */
	public void setMpaCompleteDeleteFlg(boolean mpaCompleteDeleteFlg) {
		this.mpaCompleteDeleteFlg = mpaCompleteDeleteFlg;
	}

	/**
	 * @return mpaLatestRecIdx
	 */
	@Column("mpa_latest_rec_idx")
	public Integer getMpaLatestRecIdx() {
		return mpaLatestRecIdx;
	}

	/**
	 * @param mpaLatestRecIdx 設定する mpaLatestRecIdx
	 */
	public void setMpaLatestRecIdx(Integer mpaLatestRecIdx) {
		this.mpaLatestRecIdx = mpaLatestRecIdx;
	}

	/**
	 * @return mpaLatestRecUid
	 */
	@Column("mpa_latest_rec_uid")
	public String getMpaLatestRecUid() {
		return mpaLatestRecUid;
	}

	/**
	 * @param mpaLatestRecUid 設定する mpaLatestRecUid
	 */
	public void setMpaLatestRecUid(String mpaLatestRecUid) {
		this.mpaLatestRecUid = mpaLatestRecUid;
	}

	/**
	 * @return smsNo
	 */
	@Column("sms_no")
	public Integer getSmsNo() {
		return smsNo;
	}

	/**
	 * @param smsNo 設定する smsNo
	 */
	public void setSmsNo(Integer smsNo) {
		this.smsNo = smsNo;
	}

	/**
	 * @return pop3Port
	 */
	@Column("pop3_port")
	public String getPop3Port() {
		return pop3Port;
	}

	/**
	 * @param pop3Port 設定する pop3Port
	 */
	public void setPop3Port(String pop3Port) {
		this.pop3Port = pop3Port;
	}

	/**
	 * @return smtpPort
	 */
	@Column("smtp_port")
	public String getSmtpPort() {
		return smtpPort;
	}

	/**
	 * @param smtpPort 設定する smtpPort
	 */
	public void setSmtpPort(String smtpPort) {
		this.smtpPort = smtpPort;
	}

	/**
	 * @return smtpsFlg
	 */
	@Column("smtps_flg")
	public boolean isSmtpsFlg() {
		return smtpsFlg;
	}

	/**
	 * @param smtpsFlg 設定する smtpsFlg
	 */
	public void setSmtpsFlg(boolean smtpsFlg) {
		this.smtpsFlg = smtpsFlg;
	}

	/**
	 * @return pop3sFlg
	 */
	@Column("pop3s_flg")
	public boolean isPop3sFlg() {
		return pop3sFlg;
	}

	/**
	 * @param pop3sFlg 設定する pop3sFlg
	 */
	public void setPop3sFlg(boolean pop3sFlg) {
		this.pop3sFlg = pop3sFlg;
	}

	/**
	 * @return mpfRowItems
	 */
	public List<MailProFolderRowDto> getMpfRowItems() {
		return mpfRowItems;
	}

	/**
	 * @param mpfRowItems 設定する mpfRowItems
	 */
	public void setMpfRowItems(List<MailProFolderRowDto> mpfRowItems) {
		this.mpfRowItems = mpfRowItems;
	}

	/**
	 * @return mpaDispOrder
	 */
	public Integer getMpaDispOrder() {
		return mpaDispOrder;
	}

	/**
	 * @param mpaDispOrder 設定する mpaDispOrder
	 */
	public void setMpaDispOrder(Integer mpaDispOrder) {
		this.mpaDispOrder = mpaDispOrder;
	}

	/**
	 * @return mpaNameLengthCut
	 */
	public String getMpaNameLengthCut() {
		
		if( 14 < this.mpaName.length() ) {
			this.mpaNameLengthCut = this.mpaName.substring( 0, 14 ) + "…";
		} else {
			this.mpaNameLengthCut = this.mpaName;
		}
		
		return this.mpaNameLengthCut;
	}

	/**
	 * @param mpaNameLengthCut 設定する mpaNameLengthCut
	 */
	public void setMpaNameLengthCut(String mpaNameLengthCut) {
		this.mpaNameLengthCut = mpaNameLengthCut;
	}

	/**
	 * @return mpaCompDelFlg
	 */
	@Column("mpa_comp_del_flg")
	public boolean isMpaCompDelFlg() {
		return mpaCompDelFlg;
	}

	/**
	 * @param mpaCompDelFlg セットする mpaCompDelFlg
	 */
	public void setMpaCompDelFlg(boolean mpaCompDelFlg) {
		this.mpaCompDelFlg = mpaCompDelFlg;
	}
}
