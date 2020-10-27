/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * ニュースレターDTO
 * @author shirokawa
 */
@Bean(table="news_letter")
public class NewsLetterDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8746187807798765375L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * RFMグループコード
	 */
	private Integer rfgCd;

	/**
	 * ニュースレター番号
	 */
	private Integer nlNo;

	/**
	 * 配信日時-区分
	 */
	private String nlSendKbn;

	/**
	 * 配信日時-日
	 */
	private String nlSendDay;
	
	/**
	 * 配信日時-時
	 */
	private String nlSendHour;
	
	/**
	 * 配信日時-分
	 */
	private String nlSendMin;

	/**
	 * 配信日時-基準日
	 */
	private Timestamp nlSendBasicDate;

	/**
	 * タイトル
	 */
	private String nlTitle;

	/**
	 * 本文
	 */
	private String nlText;
	
	/**
	 * 送信元メールアドレス
	 */
	private String nlFromMadd;
	
	/**
	 * 送信者名
	 */
	private String nlFromName;
	
	/**
	 * 書式区分
	 */
	private String nlTextFormat;

	/**
	 * 署名
	 */
	private String nlSign;
	
	/**
	 * 添付画像ファイル名
	 */
	private String nlImage;
	
	/**
	 * 有効
	 */
	private boolean nlActive;
	
	/**
	 * 店舗グループNO
	 */
	private Integer tenpoGroupNo;
	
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
	 * 配信日
	 */
	private Timestamp nlSendDate;

	/**
	 * 配信日区分名（表示用）
	 */
	private String nlSendKbnDsp;
	
	/**
	 * 削除チェックボックスの入力値
	 */
	private boolean delflg;
	
	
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
	 * @return rfgCd
	 */
	@Column("rfg_cd")
	public Integer getRfgCd() {
		return rfgCd;
	}

	/**
	 * @param rfgCd 設定する rfgCd
	 */
	public void setRfgCd(Integer rfgCd) {
		this.rfgCd = rfgCd;
	}

	/**
	 * @return nlNo
	 */
	@Column("nl_no")
	public Integer getNlNo() {
		return nlNo;
	}

	/**
	 * @param nlNo 設定する nlNo
	 */
	public void setNlNo(Integer nlNo) {
		this.nlNo = nlNo;
	}

	/**
	 * @return nlSendKbn
	 */
	@Column("nl_send_kbn")
	public String getNlSendKbn() {
		return nlSendKbn;
	}

	/**
	 * @param nlSendKbn 設定する nlSendKbn
	 */
	public void setNlSendKbn(String nlSendKbn) {
		this.nlSendKbn = nlSendKbn;
	}

	/**
	 * @return nlSendDay
	 */
	@Column("nl_send_day")
	public String getNlSendDay() {
		return nlSendDay;
	}

	/**
	 * @param nlSendDay 設定する nlSendDay
	 */
	public void setNlSendDay(String nlSendDay) {
		this.nlSendDay = nlSendDay;
	}

	/**
	 * @return nlSendBasicDate
	 */
	@Column("nl_send_basic_date")
	public Timestamp getNlSendBasicDate() {
		return nlSendBasicDate;
	}

	/**
	 * @param nlSendBasicDate 設定する nlSendBasicDate
	 */
	public void setNlSendBasicDate(Timestamp nlSendBasicDate) {
		this.nlSendBasicDate = nlSendBasicDate;
	}

	/**
	 * @return nlTitle
	 */
	@Column("nl_title")
	public String getNlTitle() {
		return nlTitle;
	}

	/**
	 * @param nlTitle 設定する nlTitle
	 */
	public void setNlTitle(String nlTitle) {
		this.nlTitle = nlTitle;
	}

	/**
	 * @return nlText
	 */
	@Column("nl_text")
	public String getNlText() {
		return nlText;
	}

	/**
	 * @param nlText 設定する nlText
	 */
	public void setNlText(String nlText) {
		this.nlText = nlText;
	}

	/**
	 * @return nlSign
	 */
	@Column("nl_sign")
	public String getNlSign() {
		return nlSign;
	}

	/**
	 * @param nlSign 設定する nlSign
	 */
	public void setNlSign(String nlSign) {
		this.nlSign = nlSign;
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
	 * @return nlSendKbnDsp
	 */
	public String getNlSendKbnDsp() {
		return nlSendKbnDsp;
	}
	
	/**
	 * @param nlSendKbnDsp 設定する nlSendKbnDsp
	 */
	public void setNlSendKbnDsp(String nlSendKbnDsp) {
		this.nlSendKbnDsp = nlSendKbnDsp;
	}

	/**
	 * @return delflg
	 */
	public boolean isDelflg() {
		return delflg;
	}

	/**
	 * @param delflg 設定する delflg
	 */
	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	/**
	 * @return nlSendHour
	 */
	public String getNlSendHour() {
		return nlSendHour;
	}

	/**
	 * @param nlSendHour 設定する nlSendHour
	 */
	public void setNlSendHour(String nlSendHour) {
		this.nlSendHour = nlSendHour;
	}

	/**
	 * @return nlSendMin
	 */
	public String getNlSendMin() {
		return nlSendMin;
	}

	/**
	 * @param nlSendMin 設定する nlSendMin
	 */
	public void setNlSendMin(String nlSendMin) {
		this.nlSendMin = nlSendMin;
	}

	/**
	 * @return nlFromMadd
	 */
	public String getNlFromMadd() {
		return nlFromMadd;
	}

	/**
	 * @param nlFromMadd 設定する nlFromMadd
	 */
	public void setNlFromMadd(String nlFromMadd) {
		this.nlFromMadd = nlFromMadd;
	}

	/**
	 * @return nlFromName
	 */
	public String getNlFromName() {
		return nlFromName;
	}

	/**
	 * @param nlFromName 設定する nlFromName
	 */
	public void setNlFromName(String nlFromName) {
		this.nlFromName = nlFromName;
	}

	/**
	 * @return nlTextFormat
	 */
	public String getNlTextFormat() {
		return nlTextFormat;
	}

	/**
	 * @param nlTextFormat 設定する nlTextFormat
	 */
	public void setNlTextFormat(String nlTextFormat) {
		this.nlTextFormat = nlTextFormat;
	}
	
	/**
	 * @return nlActive
	 */
	public boolean isNlActive() {
		return nlActive;
	}

	/**
	 * @param nlActive 設定する nlActive
	 */
	public void setNlActive(boolean nlActive) {
		this.nlActive = nlActive;
	}

	/**
	 * @return tenpoGroupNo
	 */
	public Integer getTenpoGroupNo() {
		return tenpoGroupNo;
	}

	/**
	 * @param tenpoGroupNo 設定する tenpoGroupNo
	 */
	public void setTenpoGroupNo(Integer tenpoGroupNo) {
		this.tenpoGroupNo = tenpoGroupNo;
	}

	/**
	 * @return nlImage
	 */
	public String getNlImage() {
		return nlImage;
	}

	/**
	 * @param nlImage 設定する nlImage
	 */
	public void setNlImage(String nlImage) {
		this.nlImage = nlImage;
	}
	
	/**
	 * @return nlSendDate
	 */
	public Timestamp getNlSendDate() {
		return nlSendDate;
	}

	/**
	 * @param nlSendDate セットする nlSendDate
	 */
	public void setNlSendDate(Timestamp nlSendDate) {
		this.nlSendDate = nlSendDate;
	}

}
