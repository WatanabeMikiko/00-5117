/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * アンケート返答
 * @author h.ikemoto
 *
 */
@Bean(table="reply_enquete")
public class ReplyEnqueteDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 7970335741475694849L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 *
	 */
	private Integer replyNo;

	/**
	 *
	 */
	private Integer companyCd;

	/**
	 *
	 */
	private Integer enqNo;

	/**
	 *
	 */
	private Integer kokyakuCd;

	/**
	 *
	 */
	private String repName;

	/**
	 * ニックネーム
	 */
	private String repNick;

	/**
	 * 電話番号
	 */
	private String repTel;

	/**
	 * 性別
	 */
	private String repSex;

	/**
	 * 職種
	 */
	private String repJob;

	/**
	 * メールアドレス
	 */
	private String repMail;

	/**
	 * 都道府県
	 */
	private String repAddCd;

	/**
	 * 住所
	 */
	private String repAddress;

	/**
	 * 年収
	 */
	private String repNensyu;

	/**
	 * 家族構成
	 */
	private String repFamily;

	/**
	 *
	 */
	private String regUser;

	/**
	 *
	 */
	private Timestamp regDate;

	/**
	 *
	 */
	private String updUser;

	/**
	 *
	 */
	private Timestamp timestamp;

	/**
	 * 年代
	 */
	private String repAge;

	/**
	 * クーポン発行シリアルNO
	 */
	private String enqCouponSerialNo;

	/**
	 * 回答者への備考
	 */
	private String repNote;

/*----------------------------------------------*/
/* 表示項目										*/
/*----------------------------------------------*/
	/**
	 * 性別（名称）
	 */
	private String repSexName;
	/**
	 * 職種（名称）
	 */
	private String repJobName;
	/**
	 * 都道府県（名称）
	 */
	private String repAddCdName;
	/**
	 * 年収（名称）
	 */
	private String repNensyuName;
	/**
	 * 家族構成（名称）
	 */
	private String repFamilyName;
	/**
	 * 年代（名称）
	 */
	private String repAgeName;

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
	 * @return replyNo
	 */
	@Column("reply_no")
	public Integer getReplyNo() {
		return replyNo;
	}

	/**
	 * @param replyNo 設定する replyNo
	 */
	public void setReplyNo(Integer replyNo) {
		this.replyNo = replyNo;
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
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd 設定する kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return repName
	 */
	@Column("rep_name")
	public String getRepName() {
		return repName;
	}

	/**
	 * @param repName 設定する repName
	 */
	public void setRepName(String repName) {
		this.repName = repName;
	}

	/**
	 * @return repNick
	 */
	@Column("rep_nick")
	public String getRepNick() {
		return repNick;
	}

	/**
	 * @param repNick 設定する repNick
	 */
	public void setRepNick(String repNick) {
		this.repNick = repNick;
	}

	/**
	 * @return repTel
	 */
	@Column("rep_tel")
	public String getRepTel() {
		return repTel;
	}

	/**
	 * @param repTel 設定する repTel
	 */
	public void setRepTel(String repTel) {
		this.repTel = repTel;
	}

	/**
	 * @return repSex
	 */
	@Column("rep_sex")
	public String getRepSex() {
		return repSex;
	}

	/**
	 * @param repSex 設定する repSex
	 */
	public void setRepSex(String repSex) {
		this.repSex = repSex;
	}

	/**
	 * @return repJob
	 */
	@Column("rep_job")
	public String getRepJob() {
		return repJob;
	}

	/**
	 * @param repJob 設定する repJob
	 */
	public void setRepJob(String repJob) {
		this.repJob = repJob;
	}

	/**
	 * @return repMail
	 */
	@Column("rep_mail")
	public String getRepMail() {
		return repMail;
	}

	/**
	 * @param repMail 設定する repMail
	 */
	public void setRepMail(String repMail) {
		this.repMail = repMail;
	}

	/**
	 * @return repAddCd
	 */
	@Column("rep_add_cd")
	public String getRepAddCd() {
		return repAddCd;
	}

	/**
	 * @param repAddCd 設定する repAddCd
	 */
	public void setRepAddCd(String repAddCd) {
		this.repAddCd = repAddCd;
	}

	/**
	 * @return repAddress
	 */
	@Column("rep_address")
	public String getRepAddress() {
		return repAddress;
	}

	/**
	 * @param repAddress 設定する repAddress
	 */
	public void setRepAddress(String repAddress) {
		this.repAddress = repAddress;
	}

	/**
	 * @return repNensyu
	 */
	@Column("rep_nensyu")
	public String getRepNensyu() {
		return repNensyu;
	}

	/**
	 * @param repNensyu 設定する repNensyu
	 */
	public void setRepNensyu(String repNensyu) {
		this.repNensyu = repNensyu;
	}

	/**
	 * @return repFamily
	 */
	@Column("rep_family")
	public String getRepFamily() {
		return repFamily;
	}

	/**
	 * @param repFamily 設定する repFamily
	 */
	public void setRepFamily(String repFamily) {
		this.repFamily = repFamily;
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
	 * @return repAge
	 */
	@Column("rep_age")
	public String getRepAge() {
		return repAge;
	}

	/**
	 * @param repAge 設定する repAge
	 */
	public void setRepAge(String repAge) {
		this.repAge = repAge;
	}

	public String getRepAddCdName() {
		return repAddCdName;
	}

	public void setRepAddCdName(String repAddCdName) {
		this.repAddCdName = repAddCdName;
	}

	public String getRepAgeName() {
		return repAgeName;
	}

	public void setRepAgeName(String repAgeName) {
		this.repAgeName = repAgeName;
	}

	public String getRepFamilyName() {
		return repFamilyName;
	}

	public void setRepFamilyName(String repFamilyName) {
		this.repFamilyName = repFamilyName;
	}

	public String getRepJobName() {
		return repJobName;
	}

	public void setRepJobName(String repJobName) {
		this.repJobName = repJobName;
	}

	public String getRepNensyuName() {
		return repNensyuName;
	}

	public void setRepNensyuName(String repNensyuName) {
		this.repNensyuName = repNensyuName;
	}

	public String getRepSexName() {
		return repSexName;
	}

	public void setRepSexName(String repSexName) {
		this.repSexName = repSexName;
	}

	@Column("enq_coupon_serial_no")
	public String getEnqCouponSerialNo() {
		return enqCouponSerialNo;
	}

	public void setEnqCouponSerialNo(String enqCouponSerialNo) {
		this.enqCouponSerialNo = enqCouponSerialNo;
	}

	/**
	 * @return repNote
	 */
	@Column("rep_note")
	public String getRepNote() {
		return repNote;
	}

	/**
	 * @param repNote セットする repNote
	 */
	public void setRepNote(String repNote) {
		this.repNote = repNote;
	}

}
