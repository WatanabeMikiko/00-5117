/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * アフターフォローメールDTO
 * @author kakuta
 *
 */
@Bean(table="after_follow_mail")
public class AfterFollowMailDto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8708694704083746678L;

	/**
	 * アフターフォローメール番号
	 */
	private Integer afmNo;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗グループNO
	 */
	private Integer tenpoGroupNo;
	/**
	 * タイトル
	 */
	private String afmTitle;
	/**
	 * 本文
	 */
	private String afmText;
	/**
	 * 署名
	 */
	private String afmSign;
	/**
	 * 送信元メールアドレス
	 */
	private String afmFromMadd;
	/**
	 * 送信者名
	 */
	private String afmFromName;
	/**
	 * 書式区分
	 */
	private String afmTextFormat;
	/**
	 * 添付ファイルフラグ
	 */
	private boolean afmFileFlag;
	/**
	 * 送信日時
	 */
	private Timestamp sendDatetime;
	/**
	 * 送信ステータス（未送信、送信済、送信エラー）
	 */
	private String sendStatus;
	/**
	 * ダイナミックタスクID
	 */
	private Integer dtaskId;
	/**
	 * 送信予定件数
	 */
	private Integer sendAllcnt;
	/**
	 * 送信済み件数
	 */
	private Integer sendCnt;
	/**
	 * 送信エラー件数
	 */
	private Integer sendErrcnt;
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
	 * 登録ユーザ名
	 */
	private String regUserName;

	/**
	 * 送信ステータス名称
	 */
	private String sendStatusName;

	/**
	 * 削除チェック
	 */
	private boolean delflg;

	/**
	 * @return afmNo
	 */
	@Column("afm_no")
	public Integer getAfmNo() {
		return afmNo;
	}

	/**
	 * @param afmNo セットする afmNo
	 */
	public void setAfmNo(Integer afmNo) {
		this.afmNo = afmNo;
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
	 * @return tenpoGroupNo
	 */
	@Column("tenpo_group_no")
	public Integer getTenpoGroupNo() {
		return tenpoGroupNo;
	}

	/**
	 * @param tenpoGroupNo セットする tenpoGroupNo
	 */
	public void setTenpoGroupNo(Integer tenpoGroupNo) {
		this.tenpoGroupNo = tenpoGroupNo;
	}

	/**
	 * @return afmTitle
	 */
	@Column("afm_title")
	public String getAfmTitle() {
		return afmTitle;
	}

	/**
	 * @param afmTitle セットする afmTitle
	 */
	public void setAfmTitle(String afmTitle) {
		this.afmTitle = afmTitle;
	}

	/**
	 * @return afmText
	 */
	@Column("afm_text")
	public String getAfmText() {
		return afmText;
	}

	/**
	 * @param afmText セットする afmText
	 */
	public void setAfmText(String afmText) {
		this.afmText = afmText;
	}

	/**
	 * @return afmSign
	 */
	@Column("afm_sign")
	public String getAfmSign() {
		return afmSign;
	}

	/**
	 * @param afmSign セットする afmSign
	 */
	public void setAfmSign(String afmSign) {
		this.afmSign = afmSign;
	}

	/**
	 * @return afmFromMadd
	 */
	@Column("afm_from_madd")
	public String getAfmFromMadd() {
		return afmFromMadd;
	}

	/**
	 * @param afmFromMadd セットする afmFromMadd
	 */
	public void setAfmFromMadd(String afmFromMadd) {
		this.afmFromMadd = afmFromMadd;
	}

	/**
	 * @return afmFromName
	 */
	@Column("afm_from_name")
	public String getAfmFromName() {
		return afmFromName;
	}

	/**
	 * @param afmFromName セットする afmFromName
	 */
	public void setAfmFromName(String afmFromName) {
		this.afmFromName = afmFromName;
	}

	/**
	 * @return afmTextFormat
	 */
	@Column("afm_text_format")
	public String getAfmTextFormat() {
		return afmTextFormat;
	}

	/**
	 * @param afmTextFormat セットする afmTextFormat
	 */
	public void setAfmTextFormat(String afmTextFormat) {
		this.afmTextFormat = afmTextFormat;
	}

	/**
	 * @return afmFileFlag
	 */
	@Column("afm_file_flag")
	public boolean isAfmFileFlag() {
		return afmFileFlag;
	}

	/**
	 * @param afmFileFlag セットする afmFileFlag
	 */
	public void setAfmFileFlag(boolean afmFileFlag) {
		this.afmFileFlag = afmFileFlag;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	public void setSendDatetime(Timestamp sendDatetime) {
		this.sendDatetime = sendDatetime;
	}

	public Timestamp getSendDatetime() {
		return sendDatetime;
	}

	public void setSendStatus(String sendStatus) {
		this.sendStatus = sendStatus;
	}

	public String getSendStatus() {
		return sendStatus;
	}

	public void setSendAllcnt(Integer sendAllcnt) {
		this.sendAllcnt = sendAllcnt;
	}

	public Integer getSendAllcnt() {
		return sendAllcnt;
	}

	public void setSendCnt(Integer sendCnt) {
		this.sendCnt = sendCnt;
	}

	public Integer getSendCnt() {
		return sendCnt;
	}

	public void setSendErrcnt(Integer sendErrcnt) {
		this.sendErrcnt = sendErrcnt;
	}

	public Integer getSendErrcnt() {
		return sendErrcnt;
	}

	public void setDtaskId(Integer dtaskId) {
		this.dtaskId = dtaskId;
	}

	public Integer getDtaskId() {
		return dtaskId;
	}

	/**
	 * @param regUserName セットする regUserName
	 */
	public void setRegUserName(String regUserName) {
		this.regUserName = regUserName;
	}

	/**
	 * @return regUserName
	 */
	public String getRegUserName() {
		return regUserName;
	}

	/**
	 * @param sendStatusName セットする sendStatusName
	 */
	public void setSendStatusName(String sendStatusName) {
		this.sendStatusName = sendStatusName;
	}

	/**
	 * @return sendStatusName
	 */
	public String getSendStatusName() {
		return sendStatusName;
	}

	/**
	 * @param delflg セットする delflg
	 */
	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	/**
	 * @return delflg
	 */
	public boolean isDelflg() {
		return delflg;
	}

}
