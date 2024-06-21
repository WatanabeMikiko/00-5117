package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 顧客LiveMembersアプリレビューログDto
 * @author shirokawa
 */
@Bean(table="kokyaku_lmapp_review_log")
public class KokyakuLmappReviewLogDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2250242189781972363L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 *
	 * レビューログコード
	 */
	private Long reviewLogCd;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;

	/**
	 * アプリパスワード
	 */
	private String appPassword;

	/**
	 * 評価星数
	 */
	private Integer ratingStar;

	/**
	 * レビューコメント
	 */
	private String reviewComment;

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
	 * @return reviewLogCd
	 */
	@Column("review_log_cd")
	public Long getReviewLogCd() {
		return reviewLogCd;
	}

	/**
	 * @param reviewLogCd セットする reviewLogCd
	 */
	public void setReviewLogCd(Long reviewLogCd) {
		this.reviewLogCd = reviewLogCd;
	}

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd セットする kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return appPassword
	 */
	@Column("app_password")
	public String getAppPassword() {
		return appPassword;
	}

	/**
	 * @param appPassword セットする appPassword
	 */
	public void setAppPassword(String appPassword) {
		this.appPassword = appPassword;
	}

	/**
	 * @return ratingStar
	 */
	@Column("rating_star")
	public Integer getRatingStar() {
		return ratingStar;
	}

	/**
	 * @param ratingStar セットする ratingStar
	 */
	public void setRatingStar(Integer ratingStar) {
		this.ratingStar = ratingStar;
	}

	/**
	 * @return reviewComment
	 */
	@Column("review_comment")
	public String getReviewComment() {
		return reviewComment;
	}

	/**
	 * @param reviewComment セットする reviewComment
	 */
	public void setReviewComment(String reviewComment) {
		this.reviewComment = reviewComment;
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
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
