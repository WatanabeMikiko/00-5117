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
 * 未送信メール情報テーブルDTO
 * @author Administrator
 *
 */
@Bean(table="save_send_mail")
public class SaveSendMailDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2517313197201788035L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * アプリ番号
	 */
	private Integer mpaNo;

	/**
	 * 未送信メール番号
	 */
	private Integer ssmNo;

	/**
	 * 件名
	 */
	private String ssmSubject;

	/**
	 * 添付ファイル有無フラグ
	 */
	private boolean ssmAppendFlg;
	
	/**
	 * 自分への送信フラグ
	 */
	private boolean selfSendFlg;
	
	/**
	 * 削除フラグ(送信済みフラグ)
	 */
	private boolean ssmDelFlg;
	
	/**
	 * 署名
	 */
	private String ssmSignature;
	
	/**
	 * 返信情報であることを示すフラグ
	 */
	private boolean reFlg;
	
	/**
	 * 送・受信データの判断フラグ
	 * false:受信 true：送信
	 */
	private boolean smdFlg;
	
	/**
	 * 返信対象のメールを[処理済み]に設定するフラグ
	 */
	private boolean reMailStatusChangeFlg;
	
	/**
	 * 返信対象メール番号
	 */
	private Integer reMdNo;
	
	/**
	 * メール形式区分
	 */
	private String ssmMailFormat;
	
	/**
	 * ファイル作成時容量計算済みフラグ
	 */
	private boolean ssmCalcAddFlg;
	
	/**
	 * ファイル削除時容量計算済みフラグ
	 */
	private boolean ssmCalcDelFlg;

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
	
/*----------------------------------------------*/
/* 表示項目										*/
/*----------------------------------------------*/
	/**
	 * 日時(文字列)
	 */
	private String regDateStr;
	
	/**
	 * 宛先名
	 */
	private String smtName;

	/**
	 * 宛先アドレス
	 */
	private String smtAddress;
	
	/**
	 * モバイルでの時間or日付表示
	 */
	private String regMobileDateStr;
	
/*----------------------------------------------*/
/* 保持項目										*/
/*----------------------------------------------*/
	/**
	 * 画面入力用削除フラグ
	 */
	private boolean chkFlgInput;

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
	 * @return ssmNo
	 */
	@Column("ssm_no")
	public Integer getSsmNo() {
		return ssmNo;
	}

	/**
	 * @param ssmNo 設定する ssmNo
	 */
	public void setSsmNo(Integer ssmNo) {
		this.ssmNo = ssmNo;
	}

	/**
	 * @return ssmSubject
	 */
	@Column("ssm_subject")
	public String getSsmSubject() {
		return ssmSubject;
	}

	/**
	 * @param ssmSubject 設定する ssmSubject
	 */
	public void setSsmSubject(String ssmSubject) {
		this.ssmSubject = ssmSubject;
	}

	/**
	 * @return ssmAppendFlg
	 */
	@Column("ssm_append_flg")
	public boolean isSsmAppendFlg() {
		return ssmAppendFlg;
	}

	/**
	 * @param ssmAppendFlg 設定する ssmAppendFlg
	 */
	public void setSsmAppendFlg(boolean ssmAppendFlg) {
		this.ssmAppendFlg = ssmAppendFlg;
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
	 * @return selfSendFlg
	 */
	@Column("self_send_flg")
	public boolean isSelfSendFlg() {
		return selfSendFlg;
	}

	/**
	 * @param selfSendFlg 設定する selfSendFlg
	 */
	public void setSelfSendFlg(boolean selfSendFlg) {
		this.selfSendFlg = selfSendFlg;
	}

	/**
	 * @return smtAddress
	 */
	public String getSmtAddress() {
		return smtAddress;
	}

	/**
	 * @param smtAddress 設定する smtAddress
	 */
	public void setSmtAddress(String smtAddress) {
		this.smtAddress = smtAddress;
	}

	/**
	 * @return smtName
	 */
	public String getSmtName() {
		return smtName;
	}

	/**
	 * @param smtName 設定する smtName
	 */
	public void setSmtName(String smtName) {
		this.smtName = smtName;
	}

	/**
	 * @return mdDateStr
	 */
	public String getRegDateStr() {
		this.regDateStr = 
			GrDate.timestampToStr( this.regDate, "yyyy/MM/dd HH:mm" );
		return this.regDateStr;
	}

	/**
	 * @param regDateStr 設定する regDateStr
	 */
	public void setRegDateStr(String regDateStr) {
		this.regDateStr = regDateStr;
	}

	/**
	 * @return chkFlgInput
	 */
	public boolean isChkFlgInput() {
		return chkFlgInput;
	}

	/**
	 * @param chkFlgInput 設定する chkFlgInput
	 */
	public void setChkFlgInput(boolean chkFlgInput) {
		this.chkFlgInput = chkFlgInput;
	}

	/**
	 * @return ssmDelFlg
	 */
	@Column("ssm_del_flg")
	public boolean isSsmDelFlg() {
		return ssmDelFlg;
	}

	/**
	 * @param ssmDelFlg 設定する ssmDelFlg
	 */
	public void setSsmDelFlg(boolean ssmDelFlg) {
		this.ssmDelFlg = ssmDelFlg;
	}

	/**
	 * @return ssmSignature
	 */
	@Column("ssm_signature")
	public String getSsmSignature() {
		return ssmSignature;
	}

	/**
	 * @param ssmSignature 設定する ssmSignature
	 */
	public void setSsmSignature(String ssmSignature) {
		this.ssmSignature = ssmSignature;
	}

	/**
	 * @return reMailStatusChangeFlg
	 */
	@Column("re_mail_status_change_flg")
	public boolean isReMailStatusChangeFlg() {
		return reMailStatusChangeFlg;
	}

	/**
	 * @param reMailStatusChangeFlg 設定する reMailStatusChangeFlg
	 */
	public void setReMailStatusChangeFlg(boolean reMailStatusChangeFlg) {
		this.reMailStatusChangeFlg = reMailStatusChangeFlg;
	}

	/**
	 * @return smdFlg
	 */
	@Column("smd_flg")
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
	 * @return reFlg
	 */
	@Column("re_flg")
	public boolean isReFlg() {
		return reFlg;
	}

	/**
	 * @param reFlg 設定する reFlg
	 */
	public void setReFlg(boolean reFlg) {
		this.reFlg = reFlg;
	}

	/**
	 * @return reMdNo
	 */
	@Column("re_md_no")
	public Integer getReMdNo() {
		return reMdNo;
	}

	/**
	 * @param reMdNo 設定する reMdNo
	 */
	public void setReMdNo(Integer reMdNo) {
		this.reMdNo = reMdNo;
	}

	/**
	 * @return ssmMailFormat
	 */
	@Column("ssm_mail_format")
	public String getSsmMailFormat() {
		return ssmMailFormat;
	}

	/**
	 * @param ssmMailFormat 設定する ssmMailFormat
	 */
	public void setSsmMailFormat(String ssmMailFormat) {
		this.ssmMailFormat = ssmMailFormat;
	}

	/**
	 * @return ssmCalcAddFlg
	 */
	@Column("ssm_calc_add_flg")
	public boolean isSsmCalcAddFlg() {
		return ssmCalcAddFlg;
	}

	/**
	 * @param ssmCalcAddFlg セットする ssmCalcAddFlg
	 */
	public void setSsmCalcAddFlg(boolean ssmCalcAddFlg) {
		this.ssmCalcAddFlg = ssmCalcAddFlg;
	}

	/**
	 * @return ssmCalcDelFlg
	 */
	@Column("ssm_calc_del_flg")
	public boolean isSsmCalcDelFlg() {
		return ssmCalcDelFlg;
	}

	/**
	 * @param ssmCalcDelFlg セットする ssmCalcDelFlg
	 */
	public void setSsmCalcDelFlg(boolean ssmCalcDelFlg) {
		this.ssmCalcDelFlg = ssmCalcDelFlg;
	}

	/**
	 * @author shimajiri;2011/02/03
	 * @return regMobileDateStr
	 */
	public String getRegMobileDateStr() {
		String today = GrDate.getSysDateTimeStr("yyyy/MM/dd");
		String mdDateStr = GrDate.timestampToStr( this.regDate, "yyyy/MM/dd HH:mm" );
		if(mdDateStr.indexOf(today) >= 0){
			this.regMobileDateStr = mdDateStr.substring(11);
		}else{
			this.regMobileDateStr = mdDateStr.substring(0,11);
		}
		return regMobileDateStr;
	}

	/**
	 * @author shimajiri;2011/02/03
	 * @param regMobileDateStr セットする regMobileDateStr
	 */
	public void setRegMobileDateStr(String regMobileDateStr) {
		this.regMobileDateStr = regMobileDateStr;
	}

}
