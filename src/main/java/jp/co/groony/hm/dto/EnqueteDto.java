/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * アンケートテーブルDAO
 * @author ootsubo
 *
 */
@Bean(table="enquete")
public class EnqueteDto implements Serializable {


	/**
	 *
	 */
	private static final long serialVersionUID = -8290443829702880080L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * アンケート番号
	 */
	private Integer enqNo;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * アンケート名
	 */
	private String enqName;

	/**
	 * アンケート公開開始日時
	 */
	private Timestamp enqOpenDatetime;

	/**
	 * アンケート公開終了日時
	 */
	private Timestamp enqCloseDatetime;

	/**
	 * 基本設問フラグ（氏名）
	 */
	private boolean enqQnameFlg;

	/**
	 * 基本設問フラグ（ニックネーム）
	 */
	private boolean enqQnickFlg;

	/**
	 * 基本設問フラグ（電話番号）
	 */
	private boolean enqQtelFlg;

	/**
	 * 基本設問フラグ（年齢）
	 */
	private boolean enqQageFlg;

	/**
	 * 基本設問フラグ（性別）
	 */
	private boolean enqQsexFlg;

	/**
	 * 基本設問フラグ（職業）
	 */
	private boolean enqQjobFlg;

	/**
	 * 基本設問フラグ（メールアドレス）
	 */
	private boolean enqQmailFlg;

	/**
	 * 基本設問フラグ（都道府県コード）
	 */
	private boolean enqQaddFlg;

	/**
	 * 基本設問フラグ（住所）
	 */
	private boolean enqQaddressFlg;

	/**
	 * 基本設問フラグ（年収）
	 */
	private boolean enqQincomeFlg;

	/**
	 * 基本設問フラグ（家族構成）
	 */
	private boolean enqQfamilyFlg;

	/**
	 * アンケート最終集計日時
	 */
	private Timestamp enqTotalingDatetime;

	/**
	 * 集計ステータス
	 */
	private String enqTotalingStatus;

	/**
	 * 削除指示フラグ
	 */
	private boolean enqDelflg;

	/**
	 * 備考
	 */
	private String enqNote;

	/**
	 * アンケート公開タイプ
	 */
	private String enqOpenType;

	/**
	 * アンケート送信対象クライアント
	 */
	private String enqSendClient;

	/**
	 * クーポン適応
	 */
	private boolean enqCouponUse;

	/**
	 * クーポン利用無期限
	 */
	private boolean enqCouponNoLimit;

	/**
	 * クーポン利用期間（from)
	 */
	private Timestamp enqCouponLimitDateFrom;

	/**
	 * クーポン利用期間（to)
	 */
	private Timestamp enqCouponLimitDateTo;

	/**
	 * クーポンHTML
	 */
	private String enqCouponHtml;

	/**
	 * 公開期間無期限フラグ
	 */
	private boolean enqNoTermLimit;

	/**
	 * アンケートフォーム背景色
	 */
	private String enqBackGroundColor;

	/**
	 * アンケートフォーム文字色
	 */
	private String enqCharColor;

	/**
	 * アンケートフォームボーダー色
	 */
	private String enqBoderColor;

	/**
	 * アンケートフォームリンクテキスト
	 */
	private String enqLinkText;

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
/* 表示項目等									*/
/*----------------------------------------------*/
	/**
	 * 公開ステータス
	 * ※公開開始・終了日時から判定
	 */
	private String enqOpenSts;
	/**
	 * 公開ステータス名称
	 */
	private String enqOpenStsName;
	/**
	 * 集計ステータス名称
	 */
	private String enqTotalingStatusName;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * システム設定
	 */
	public void setSysInfo(String regUser, Timestamp regDate, String updUser, Timestamp timestamp){

		//登録者
		if(null != regUser){
			this.regUser = regUser;
		}
		//登録日付
		if(null != regDate){
			this.regDate = regDate;
		}
		//更新者
		if(null != updUser){
			this.updUser = updUser;
		}
		//更新日付
		if(null != timestamp){
			this.timestamp = timestamp;
		}
	}

	/**
	 * @return enqNo
	 */
	@Column("enq_no")
	public Integer getEnqNo() {
		return enqNo;
	}

	/**
	 * @param enqNo 設定する enqNo
	 */
	public void setEnqNo(Integer enqNo) {
		this.enqNo = enqNo;
	}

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
	 * @return enqName
	 */
	@Column("enq_name")
	public String getEnqName() {
		return enqName;
	}

	/**
	 * @param enqName 設定する enqName
	 */
	public void setEnqName(String enqName) {
		this.enqName = enqName;
	}

	/**
	 * @return enqOpenDatetime
	 */
	@Column("enq_open_datetime")
	public Timestamp getEnqOpenDatetime() {
		return enqOpenDatetime;
	}

	/**
	 * @param enqOpenDatetime 設定する enqOpenDatetime
	 */
	public void setEnqOpenDatetime(Timestamp enqOpenDatetime) {
		this.enqOpenDatetime = enqOpenDatetime;
	}

	/**
	 * @return enqCloseDatetime
	 */
	@Column("enq_close_datetime")
	public Timestamp getEnqCloseDatetime() {
		return enqCloseDatetime;
	}

	/**
	 * @param enqCloseDatetime 設定する enqCloseDatetime
	 */
	public void setEnqCloseDatetime(Timestamp enqCloseDatetime) {
		this.enqCloseDatetime = enqCloseDatetime;
	}

	/**
	 * @return enqQnameFlg
	 */
	@Column("enq_qname_flg")
	public boolean isEnqQnameFlg() {
		return enqQnameFlg;
	}

	/**
	 * @param enqQnameFlg 設定する enqQnameFlg
	 */
	public void setEnqQnameFlg(boolean enqQnameFlg) {
		this.enqQnameFlg = enqQnameFlg;
	}

	/**
	 * @return enqQnickFlg
	 */
	@Column("enq_qnick_flg")
	public boolean isEnqQnickFlg() {
		return enqQnickFlg;
	}

	/**
	 * @param enqQnickFlg 設定する enqQnickFlg
	 */
	public void setEnqQnickFlg(boolean enqQnickFlg) {
		this.enqQnickFlg = enqQnickFlg;
	}

	/**
	 * @return enqQtelFlg
	 */
	@Column("enq_qtel_flg")
	public boolean isEnqQtelFlg() {
		return enqQtelFlg;
	}

	/**
	 * @param enqQtelFlg 設定する enqQtelFlg
	 */
	public void setEnqQtelFlg(boolean enqQtelFlg) {
		this.enqQtelFlg = enqQtelFlg;
	}

	/**
	 * @return enqQageFlg
	 */
	@Column("enq_qage_flg")
	public boolean isEnqQageFlg() {
		return enqQageFlg;
	}

	/**
	 * @param enqQageFlg 設定する enqQageFlg
	 */
	public void setEnqQageFlg(boolean enqQageFlg) {
		this.enqQageFlg = enqQageFlg;
	}

	/**
	 * @return enqQsexFlg
	 */
	@Column("enq_qsex_flg")
	public boolean isEnqQsexFlg() {
		return enqQsexFlg;
	}

	/**
	 * @param enqQsexFlg 設定する enqQsexFlg
	 */
	public void setEnqQsexFlg(boolean enqQsexFlg) {
		this.enqQsexFlg = enqQsexFlg;
	}

	/**
	 * @return enqQjobFlg
	 */
	@Column("enq_qjob_flg")
	public boolean isEnqQjobFlg() {
		return enqQjobFlg;
	}

	/**
	 * @param enqQjobFlg 設定する enqQjobFlg
	 */
	public void setEnqQjobFlg(boolean enqQjobFlg) {
		this.enqQjobFlg = enqQjobFlg;
	}

	/**
	 * @return enqQmailFlg
	 */
	@Column("enq_qmail_flg")
	public boolean isEnqQmailFlg() {
		return enqQmailFlg;
	}

	/**
	 * @param enqQmailFlg 設定する enqQmailFlg
	 */
	public void setEnqQmailFlg(boolean enqQmailFlg) {
		this.enqQmailFlg = enqQmailFlg;
	}

	/**
	 * @return enqQaddFlg
	 */
	@Column("enq_qadd_flg")
	public boolean isEnqQaddFlg() {
		return enqQaddFlg;
	}

	/**
	 * @param enqQaddFlg 設定する enqQaddFlg
	 */
	public void setEnqQaddFlg(boolean enqQaddFlg) {
		this.enqQaddFlg = enqQaddFlg;
	}

	/**
	 * @return enqQaddressFlg
	 */
	@Column("enq_qaddress_flg")
	public boolean isEnqQaddressFlg() {
		return enqQaddressFlg;
	}

	/**
	 * @param enqQaddressFlg 設定する enqQaddressFlg
	 */
	public void setEnqQaddressFlg(boolean enqQaddressFlg) {
		this.enqQaddressFlg = enqQaddressFlg;
	}

	/**
	 * @return enqQincomeFlg
	 */
	@Column("enq_qincome_flg")
	public boolean isEnqQincomeFlg() {
		return enqQincomeFlg;
	}

	/**
	 * @param enqQincomeFlg 設定する enqQincomeFlg
	 */
	public void setEnqQincomeFlg(boolean enqQincomeFlg) {
		this.enqQincomeFlg = enqQincomeFlg;
	}

	/**
	 * @return enqQfamilyFlg
	 */
	@Column("enq_qfamily_flg")
	public boolean isEnqQfamilyFlg() {
		return enqQfamilyFlg;
	}

	/**
	 * @param enqQfamilyFlg 設定する enqQfamilyFlg
	 */
	public void setEnqQfamilyFlg(boolean enqQfamilyFlg) {
		this.enqQfamilyFlg = enqQfamilyFlg;
	}

	/**
	 * @return enqTotalingDatetime
	 */
	@Column("enq_totaling_datetime")
	public Timestamp getEnqTotalingDatetime() {
		return enqTotalingDatetime;
	}

	/**
	 * @param enqTotalingDatetime 設定する enqTotalingDatetime
	 */
	public void setEnqTotalingDatetime(Timestamp enqTotalingDatetime) {
		this.enqTotalingDatetime = enqTotalingDatetime;
	}

	/**
	 * @return enqTotalingStatus
	 */
	@Column("enq_totaling_status")
	public String getEnqTotalingStatus() {
		return enqTotalingStatus;
	}

	/**
	 * @param enqTotalingStatus 設定する enqTptalingStatus
	 */
	public void setEnqTotalingStatus(String enqTotalingStatus) {
		this.enqTotalingStatus = enqTotalingStatus;
	}

	/**
	 * @return enqDelflg
	 */
	@Column("enq_delflg")
	public boolean isEnqDelflg() {
		return enqDelflg;
	}

	/**
	 * @param enqDelflg 設定する enqDelflg
	 */
	public void setEnqDelflg(boolean enqDelflg) {
		this.enqDelflg = enqDelflg;
	}

	/**
	 * @return note
	 */
	@Column("enq_note")
	public String getEnqNote() {
		return enqNote;
	}

	/**
	 * @param note 設定する note
	 */
	public void setEnqNote(String enqNote) {
		this.enqNote = enqNote;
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

	public String getEnqOpenSts() {
		return enqOpenSts;
	}

	public void setEnqOpenSts(String enqOpenSts) {
		this.enqOpenSts = enqOpenSts;
	}

	public String getEnqOpenStsName() {
		return enqOpenStsName;
	}

	public void setEnqOpenStsName(String enqOpenStsName) {
		this.enqOpenStsName = enqOpenStsName;
	}

	public String getEnqTotalingStatusName() {
		return enqTotalingStatusName;
	}

	public void setEnqTotalingStatusName(String enqTotalingStatusName) {
		this.enqTotalingStatusName = enqTotalingStatusName;
	}

	/**
	 * @return enqOpenType
	 */
	@Column("enq_open_type")
	public String getEnqOpenType() {
		return enqOpenType;
	}

	/**
	 * @param enqOpenType 設定する enqOpenType
	 */
	public void setEnqOpenType(String enqOpenType) {
		this.enqOpenType = enqOpenType;
	}

	/**
	 * @return enqSnedClient
	 */
	@Column("enq_send_client")
	public String getEnqSendClient() {
		return enqSendClient;
	}

	/**
	 * @param enqSendClient 設定する enqSnedClient
	 */
	public void setEnqSendClient(String enqSendClient) {
		this.enqSendClient = enqSendClient;
	}

	@Column("enq_coupon_html")
	public String getEnqCouponHtml() {
		return enqCouponHtml;
	}

	public void setEnqCouponHtml(String enqCouponHtml) {
		this.enqCouponHtml = enqCouponHtml;
	}

	@Column("enq_coupon_limit_date_from")
	public Timestamp getEnqCouponLimitDateFrom() {
		return enqCouponLimitDateFrom;
	}

	public void setEnqCouponLimitDateFrom(Timestamp enqCouponLimitDateFrom) {
		this.enqCouponLimitDateFrom = enqCouponLimitDateFrom;
	}

	@Column("enq_coupon_limit_date_to")
	public Timestamp getEnqCouponLimitDateTo() {
		return enqCouponLimitDateTo;
	}

	public void setEnqCouponLimitDateTo(Timestamp enqCouponLimitDateTo) {
		this.enqCouponLimitDateTo = enqCouponLimitDateTo;
	}

	@Column("enq_coupon_no_limit")
	public boolean isEnqCouponNoLimit() {
		return enqCouponNoLimit;
	}

	public void setEnqCouponNoLimit(boolean enqCouponNoLimit) {
		this.enqCouponNoLimit = enqCouponNoLimit;
	}

	@Column("enq_coupon_use")
	public boolean isEnqCouponUse() {
		return enqCouponUse;
	}

	public void setEnqCouponUse(boolean enqCouponUse) {
		this.enqCouponUse = enqCouponUse;
	}

	/**
	 * @return enqNoTermLimit
	 */
	@Column("enq_no_term_limit")
	public boolean isEnqNoTermLimit() {
		return enqNoTermLimit;
	}

	/**
	 * @param enqNoTermLimit 設定する enqNoTermLimit
	 */
	public void setEnqNoTermLimit(boolean enqNoTermLimit) {
		this.enqNoTermLimit = enqNoTermLimit;
	}

	/**
	 * @return enqBackGroundColor
	 */
	public String getEnqBackGroundColor() {
		return enqBackGroundColor;
	}

	/**
	 * @param enqBackGroundColor 設定する enqBackGroundColor
	 */
	public void setEnqBackGroundColor(String enqBackGroundColor) {
		this.enqBackGroundColor = enqBackGroundColor;
	}

	/**
	 * @return enqBoderColor
	 */
	public String getEnqBoderColor() {
		return enqBoderColor;
	}

	/**
	 * @param enqBoderColor 設定する enqBoderColor
	 */
	public void setEnqBoderColor(String enqBoderColor) {
		this.enqBoderColor = enqBoderColor;
	}

	/**
	 * @return enqCharColor
	 */
	public String getEnqCharColor() {
		return enqCharColor;
	}

	/**
	 * @param enqCharColor 設定する enqCharColor
	 */
	public void setEnqCharColor(String enqCharColor) {
		this.enqCharColor = enqCharColor;
	}

	/**
	 * @return enqLinkText
	 */
	public String getEnqLinkText() {
		return enqLinkText;
	}

	/**
	 * @param enqLinkText 設定する enqLinkText
	 */
	public void setEnqLinkText(String enqLinkText) {
		this.enqLinkText = enqLinkText;
	}

}
